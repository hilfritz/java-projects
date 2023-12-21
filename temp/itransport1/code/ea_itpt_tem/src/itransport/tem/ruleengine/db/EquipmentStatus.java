package itransport.tem.ruleengine.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.TEMPlan;
import itransport.tem.common.emas.FullGraphicSign;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.emas.TEPSign;
import itransport.tem.common.emas.TIDSign;
import itransport.tem.common.emas.TIPSign;
import itransport.tem.common.emas.TMDSign;
import itransport.tem.common.emas.TSDSign;
import itransport.tem.common.emas.TSPSign;
import itransport.tem.common.emas.TTDSign;
import itransport.tem.common.emas.TTPSign;
import itransport.tem.common.glide.CLLock;
import itransport.tem.common.glide.LPLock;
import itransport.tem.common.glide.OPLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.common.tunnel.FISSign;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.constants.EquipmentType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationType;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.emasarterial.AVMSSign;
import itransport.tem.ruleengine.emasarterial.CVMSDetail;
import itransport.tem.ruleengine.emasarterial.RVMSDetail;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;
import itransport.utils.StringUtil;

public class EquipmentStatus {

	private static final Log LOG = LogFactory.getLog(EquipmentStatus.class);
	private static String PAGE_DELIMITER = "/";

	public static void initEqtStatusBefIPInDB(DBConnect dbconnectLive) {
		ResultSet resultSet = null;
		PreparedStatement prepareStmt = null;
		String sqlQuery = "";
		String sqlUpdate = "";
		String delimiter = "%";
		int count = 0;
		String irIDInBuffer = "";
		Vector vtrIRIDNotInBuffer = new Vector();
		String eqt_id = "";
		String sysid = "";
		String eqt_ctrtype = "";
		String def_attr = "";
		String last_attr = "";
		int lastOp = 0;
		int lastLp = 0;
		int lastSp = 0;
		int lastCl = 0;
		Timestamp earliestExeTime = null;
		Timestamp otherEarliestExetime = null;
		int otherEarliestIrId = 0;

		try {
			LOG.debug(" initEqtStatusBefIPInDB() ");
			Enumeration enumIR = TEMEngine.getLiveIRTable().keys();
			while (enumIR.hasMoreElements()) {
				irIDInBuffer = irIDInBuffer + (String) enumIR.nextElement() + ",";
			}

			if(irIDInBuffer.length()==0){
				sqlQuery = "SELECT DISTINCT(IR_ID) FROM DBO.EQT_STATUS_BEF_IP WHERE IR_ID NOT IN()";
			}else{
				irIDInBuffer = irIDInBuffer.substring(0, irIDInBuffer.length() - 1);
				sqlQuery = "SELECT DISTINCT(IR_ID) FROM DBO.EQT_STATUS_BEF_IP WHERE IR_ID NOT IN(" + irIDInBuffer + ")";
			}

			String strIRID;

			resultSet = dbconnectLive.executeQuery(sqlQuery);

			while (resultSet.next()) {
				strIRID = String.valueOf(resultSet.getInt("IR_ID"));
				vtrIRIDNotInBuffer.addElement(strIRID);
				LOG.trace(new StringBuffer("1 IRID=").append(strIRID).append(
						" not in IR buffer for persistency. IR should be over."));
			}

			if (resultSet != null) {
				resultSet.close();
			}

			/*for (int i = 0; i < vtrIRIDNotInBuffer.size(); i++) {
				int curIrId = Integer.parseInt((String) vtrIRIDNotInBuffer.elementAt(i));
				
				//if theVERI_STATE=4, Current IR's minimum time record of EQT_STATUS_BEF_IP has been copied over 
				//to minimum time of next immediate IR record (see assignCmdStatusForOverIR)
				//this cause issue (IT/16/10000436) as this current ir and copy to another ir are not always be next immediate ir.
				//It's overwrite the correct (before current message).
				//removed by Su 
				Hashtable earliestEqtList = new Hashtable();
				StringBuffer strBuff = new StringBuffer("SELECT * FROM DBO.EQT_STATUS_BEF_IP maintbl WHERE IR_ID=");
				strBuff.append(curIrId);
				strBuff.append(" AND EXECUTE_TIME=(");
				strBuff.append(" SELECT MIN(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP maintbl2  WHERE IR_ID=");
				strBuff.append(curIrId);
				strBuff.append(" AND ");
				strBuff.append("maintbl.EQUIP_ID=maintbl2.EQUIP_ID)");

				sqlQuery = String.valueOf(strBuff);

				resultSet = dbconnectLive.executeQuery(sqlQuery);

				while (resultSet.next()) {
					try {
						eqt_id = resultSet.getString("EQUIP_ID");
						earliestExeTime = resultSet.getTimestamp("EXECUTE_TIME");
						int tmpipid = resultSet.getInt("IP_ID");
						last_attr = resultSet.getString("LAST_ATTR_VALUE").trim();
						lastCl = resultSet.getInt("LAST_CL");
						lastSp = resultSet.getInt("LAST_SP");
						lastLp = resultSet.getInt("LAST_LP");
						lastOp = resultSet.getInt("LAST_OP");
						String str = String.valueOf((new StringBuffer(last_attr).append(delimiter).append(lastCl)
								.append(delimiter).append(lastSp).append(delimiter).append(lastLp).append(delimiter)
								.append(lastOp).append(delimiter).append(earliestExeTime.toString())));
						earliestEqtList.put(eqt_id, str);
						LOG.trace(new StringBuffer("Retrieve eqtid=").append(eqt_id).append(" CurIR=").append(curIrId)
								.append(" EARLIEST Ipid=").append(tmpipid).append(", last_attr=").append(last_attr)
								.append(", time=").append(earliestExeTime.toString()));
					} catch (Exception e) {
						LOG.warn(new StringBuffer("No attr for eqt=").append(eqt_id).append(" for OVER IR=")
								.append(curIrId).append(". Not copying any msg for revert to other IR"));
					}
				}

				if (resultSet != null) {
					resultSet.close();
				}

				Enumeration en_Earliest = earliestEqtList.keys();
				while (en_Earliest.hasMoreElements()) {
					eqt_id = (String) en_Earliest.nextElement();
					StringTokenizer token = new StringTokenizer((String) earliestEqtList.get(eqt_id), delimiter);
					last_attr = token.nextToken();
					lastCl = Integer.parseInt(token.nextToken());
					lastSp = Integer.parseInt(token.nextToken());
					lastLp = Integer.parseInt(token.nextToken());
					lastOp = Integer.parseInt(token.nextToken());
					earliestExeTime = Timestamp.valueOf(token.nextToken());

					StringBuffer strBuff2 = new StringBuffer(
							" SELECT IR_ID,IP_ID, EXECUTE_TIME FROM DBO.EQT_STATUS_BEF_IP  WHERE EQUIP_ID='");
					strBuff2.append(eqt_id);
					strBuff2.append("' AND IR_ID!=");
					strBuff2.append(curIrId);
					strBuff2.append(" AND EXECUTE_TIME=(");
					strBuff2.append(" SELECT MIN(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP  WHERE EQUIP_ID='");
					strBuff2.append(eqt_id);
					strBuff2.append("' AND IR_ID!=");
					strBuff2.append(curIrId);
					strBuff2.append(" AND EXECUTE_TIME>?)");

					int othr_earliestIpId = -1;
					sqlQuery = String.valueOf(strBuff2);
					if (prepareStmt != null) {
						prepareStmt.close();
					}

					prepareStmt = dbconnectLive.prepareStatement(sqlQuery);
					prepareStmt.setTimestamp(1, earliestExeTime);
					for (resultSet = dbconnectLive.executeQueryPStmt(prepareStmt); resultSet.next();) {
						otherEarliestIrId = resultSet.getInt("IR_ID");
						othr_earliestIpId = resultSet.getInt("IP_ID");
						otherEarliestExetime = resultSet.getTimestamp("EXECUTE_TIME");
					}

					if (resultSet != null) {
						resultSet.close();
					}

					if (otherEarliestIrId > 0 && earliestExeTime.before(otherEarliestExetime)) {

						StringBuffer strBuffUpd = new StringBuffer(
								"UPDATE DBO.EQT_STATUS_BEF_IP SET LAST_ATTR_VALUE=?,LAST_CL=?,LAST_SP=?,LAST_LP=?,LAST_OP=?  WHERE EQUIP_ID='");
						strBuffUpd.append(eqt_id);
						strBuffUpd.append("' AND IR_ID=");
						strBuffUpd.append(otherEarliestIrId);
						strBuffUpd.append(" AND EXECUTE_TIME=?");
						sqlUpdate = String.valueOf(strBuffUpd);

						prepareStmt = dbconnectLive.prepareStatement(sqlUpdate);
						prepareStmt.setString(1, last_attr);
						prepareStmt.setInt(2, lastCl);
						prepareStmt.setInt(3, lastSp);
						prepareStmt.setInt(4, lastLp);
						prepareStmt.setInt(5, lastOp);
						prepareStmt.setTimestamp(6, otherEarliestExetime);
						prepareStmt.executeUpdate();
						LOG.debug(new StringBuffer("  2.3 Copy EqtId=").append(eqt_id).append(" to IR=")
								.append(otherEarliestIrId).append(" (NEXT EARLIEST IR) at Ipid=")
								.append(othr_earliestIpId).append(" time=").append(otherEarliestExetime)
								.append(" last_attr=").append(last_attr));

					}
					otherEarliestIrId = TEMPpty.notAppIrId;
					otherEarliestExetime = null;
				}

				deleteEqtStatusBefIPFromDB(dbconnectLive, curIrId);
			}*/

			Enumeration enumIP = TEMEngine.getActivatedIPTable().elements();

			while (enumIP.hasMoreElements()) {
				TEMPlan actIP = (TEMPlan) enumIP.nextElement();
				int IRID = actIP.getIRID();
				int IPID = actIP.getIPID();
				Timestamp ip_exetime = new Timestamp(actIP.getIpTime());
				Hashtable tblAcceptedEqt = actIP.getAllAcceptedEqtFromIP();
				Enumeration en_Eqt = tblAcceptedEqt.elements();
				while (en_Eqt.hasMoreElements()) {
					Action aobj = (Action) en_Eqt.nextElement();
					eqt_id = aobj.getEqtSiteID();
					sysid = aobj.getSysID();
					eqt_ctrtype = aobj.getEqtCtrlType();
					StringBuffer strBuff = new StringBuffer(
							"SELECT COUNT(1) FROM DBO.EQT_STATUS_BEF_IP WHERE EQUIP_ID='");
					strBuff.append(eqt_id);
					strBuff.append("' AND IR_ID=");
					strBuff.append(IRID);
					strBuff.append(" AND IP_ID=");
					strBuff.append(IPID);
					sqlQuery = String.valueOf(strBuff);

					resultSet = dbconnectLive.executeQuery(sqlQuery);

					while (resultSet.next()) {
						count = resultSet.getInt("COUNT(1)");
					}

					if (resultSet != null) {
						resultSet.close();
					}

					if (count <= 0) {
						if (sysid.equals("EMAS") || sysid.equals("ST")) {
							def_attr = getDefaultEqtStatusFromDB(dbconnectLive, eqt_id, eqt_ctrtype);
						}

						if (def_attr.length() > 0) {

							StringBuffer strBuffUpd = new StringBuffer("INSERT INTO DBO.EQT_STATUS_BEF_IP (");
							strBuffUpd
									.append(" LAST_ATTR_VALUE, LAST_CL, LAST_SP, LAST_LP, LAST_OP, EXECUTE_TIME, EQUIP_ID, IR_ID, IP_ID");
							strBuffUpd.append(") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
							sqlUpdate = String.valueOf(strBuffUpd);

							prepareStmt = dbconnectLive.prepareStatement(sqlUpdate);

							if (sysid.equals("EMAS")) {
								prepareStmt.setString(1, def_attr);
							} else {
								prepareStmt.setString(1, " ");
							}

							if (eqt_ctrtype.equals("CL")) {
								prepareStmt.setInt(2, Integer.parseInt(def_attr));
							} else {
								prepareStmt.setInt(2, 0);
							}

							if (eqt_ctrtype.equals("SP")) {
								prepareStmt.setInt(3, Integer.parseInt(def_attr));
							} else {
								prepareStmt.setInt(3, 0);
							}

							if (eqt_ctrtype.equals("LP")) {
								prepareStmt.setInt(4, Integer.parseInt(def_attr));
							} else {
								prepareStmt.setInt(4, 0);
							}

							if (eqt_ctrtype.equals("OP")) {
								prepareStmt.setInt(5, Integer.parseInt(def_attr));
							} else {
								prepareStmt.setInt(5, 0);
							}

							prepareStmt.setTimestamp(6, ip_exetime);
							prepareStmt.setString(7, eqt_id);
							prepareStmt.setInt(8, IRID);
							prepareStmt.setInt(9, IPID);

							LOG.debug(new StringBuffer("  3.3 Insert eqt=").append(eqt_id).append(" to IR=")
									.append(IRID).append(" IP=").append(IPID).append(" ip_exetime time=")
									.append(ip_exetime).append(" DefaultAttr=").append(def_attr));
							prepareStmt.execute();
							prepareStmt.close();
						}

					} else {
						LOG.trace(new StringBuffer("  3.4 Found Eqt=").append(eqt_id).append(" for IR=").append(IRID)
								.append(" and IP=").append(IPID).append(". No need to insert for this eqt."));
					}
					count = 0;
					def_attr = "";
				}
			}

			LOG.debug("End initEqtStatusBefIPInDB()");
		} catch (Exception sqle) {
			LOG.error("Error in initEqtStatusBefIPInDB():" + sqle.getMessage(), sqle);
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				if (prepareStmt != null) {
					prepareStmt.close();
				}

			} catch (Exception sqle) {

				LOG.error("Exception in  initEqtStatusBefIPInDB():" + sqle.getMessage(), sqle);
			}
		}

	}

	public static void removeNolongerLiveIR(DBConnect dbconnectLive) {
		ResultSet resultSet = null;		
		ResultSet resultSet1 = null;
		PreparedStatement prepareStmt1 = null;		
		String sqlQuery = "";
		String sqlUpdate = "";		
		String irIDInBuffer = "";
		Vector vtrIRIDNotInBuffer = new Vector();
		String eqt_id = "";		
		String last_attr = "";
		int lastOp = 0;
		int lastLp = 0;
		int lastSp = 0;
		int lastCl = 0;
		Timestamp earliestExeTime = null;
		Timestamp otherEarliestExetime = null;
		int otherEarliestIrId = 0;
		int othr_earliestIpId = -1;
		int tmpipid = -1;
		
		try {
			LOG.debug(" removeNolongerLiveIR() ");				
			//can't check with VERI_STATE = 4, 
			//bec data are not deleted straight away from EQT_STATUS_BEF_IP table once status is over
			//these equip_id records must be implemented, then those implemented equip records are removed.
			sqlQuery = "select distinct ir_id from (select  ir_id from DBO.EQT_STATUS_BEF_IP minus select  ir_id from DBO.IR ) order by ir_id desc";
			
			String strIRID;

			resultSet = dbconnectLive.executeQuery(sqlQuery);

			while (resultSet.next()) {
				strIRID = String.valueOf(resultSet.getInt("IR_ID"));
				vtrIRIDNotInBuffer.addElement(strIRID);
				LOG.trace(new StringBuffer("1 IRID=").append(strIRID)
						.append(" not in IR buffer for persistency. IR should be over."));
			}

			if (resultSet != null) {
				resultSet.close();
			}

			for (int i = 0; i < vtrIRIDNotInBuffer.size(); i++) {
				int curIrId = Integer.parseInt((String) vtrIRIDNotInBuffer.elementAt(i));

				StringBuffer strBuff = new StringBuffer("SELECT * FROM DBO.EQT_STATUS_BEF_IP maintbl WHERE IR_ID=");
				strBuff.append(curIrId);
				strBuff.append(" AND EXECUTE_TIME=(");
				strBuff.append(" SELECT MIN(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP maintbl2  WHERE IR_ID=");
				strBuff.append(curIrId);
				strBuff.append(" AND ");
				strBuff.append("maintbl.EQUIP_ID=maintbl2.EQUIP_ID)");

				sqlQuery = String.valueOf(strBuff);
				
				resultSet = dbconnectLive.executeQuery(sqlQuery);

				while (resultSet.next()) {
					try {
						
						eqt_id = resultSet.getString("EQUIP_ID");
						earliestExeTime = resultSet.getTimestamp("EXECUTE_TIME");
						tmpipid = resultSet.getInt("IP_ID");
						last_attr = resultSet.getString("LAST_ATTR_VALUE").trim();
						lastCl = resultSet.getInt("LAST_CL");
						lastSp = resultSet.getInt("LAST_SP");
						lastLp = resultSet.getInt("LAST_LP");
						lastOp = resultSet.getInt("LAST_OP");
						
						LOG.trace(new StringBuffer("Retrieve eqtid=").append(eqt_id).append(" CurIR=").append(curIrId)
								.append(" EARLIEST Ipid=").append(tmpipid).append(", last_attr=").append(last_attr)
								.append(", time=").append(earliestExeTime.toString()));
						
						StringBuffer strBuff2 = new StringBuffer(
							" SELECT IR_ID,IP_ID, EXECUTE_TIME FROM DBO.EQT_STATUS_BEF_IP  WHERE EQUIP_ID='");
						strBuff2.append(eqt_id);
						strBuff2.append("' AND IR_ID!=");
						strBuff2.append(curIrId);
						strBuff2.append(" AND EXECUTE_TIME=(");
						strBuff2.append(" SELECT MIN(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP  WHERE EQUIP_ID='");
						strBuff2.append(eqt_id);
						strBuff2.append("' AND IR_ID!=");
						strBuff2.append(curIrId);
						strBuff2.append(" AND EXECUTE_TIME>?)");
						
						sqlQuery = String.valueOf(strBuff2);
						
						prepareStmt1 = dbconnectLive.prepareStatement(sqlQuery);
						prepareStmt1.setTimestamp(1, earliestExeTime);						
						
						for (resultSet1 = dbconnectLive.executeQueryPStmt(prepareStmt1); resultSet1.next();) {
							otherEarliestIrId = resultSet1.getInt("IR_ID");
							othr_earliestIpId = resultSet1.getInt("IP_ID");
							otherEarliestExetime = resultSet1.getTimestamp("EXECUTE_TIME");
						}
						
						if (resultSet1 != null) {
							resultSet1.close();
						}
						if (prepareStmt1 != null) {
							prepareStmt1.close();
						}

						if (otherEarliestIrId > 0 && earliestExeTime.before(otherEarliestExetime)) {

							StringBuffer strBuffUpd = new StringBuffer(
									"UPDATE DBO.EQT_STATUS_BEF_IP SET LAST_ATTR_VALUE=?,LAST_CL=?,LAST_SP=?,LAST_LP=?,LAST_OP=?  WHERE EQUIP_ID='");
							strBuffUpd.append(eqt_id);
							strBuffUpd.append("' AND IR_ID=");
							strBuffUpd.append(otherEarliestIrId);
							strBuffUpd.append(" AND EXECUTE_TIME=?");
							
							sqlUpdate = String.valueOf(strBuffUpd);

							prepareStmt1 = dbconnectLive.prepareStatement(sqlUpdate);
							prepareStmt1.setString(1, last_attr);
							prepareStmt1.setInt(2, lastCl);
							prepareStmt1.setInt(3, lastSp);
							prepareStmt1.setInt(4, lastLp);
							prepareStmt1.setInt(5, lastOp);
							prepareStmt1.setTimestamp(6, otherEarliestExetime);
							
							prepareStmt1.executeUpdate();	
							
							LOG.debug(new StringBuffer("  2.3 Copy EqtId=").append(eqt_id).append(" to IR=")
									.append(otherEarliestIrId).append(" (NEXT EARLIEST IR) at Ipid=")
									.append(othr_earliestIpId).append(" time=").append(otherEarliestExetime)
									.append(" last_attr=").append(last_attr));

						}			
						
						otherEarliestIrId = TEMPpty.notAppIrId;
						otherEarliestExetime = null;
						othr_earliestIpId = -1;		
						tmpipid = -1;
												
					} catch (Exception e) {						
						LOG.warn(new StringBuffer("No attr for eqt=").append(eqt_id).append(" for OVER IR=")
								.append(curIrId).append(". Not copying any msg for revert to other IR"));
					}
				}
				if (resultSet != null) {
					resultSet.close();
				}	
				
				deleteEqtStatusBefIPFromDB(dbconnectLive, curIrId);	

			}

			LOG.debug("End removeNolongerLiveIR()");
		} catch (Exception sqle) {
			LOG.error("Error in removeNolongerLiveIR():" + sqle.getMessage(), sqle);
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				
				if (resultSet1 != null) {
					resultSet1.close();
				}
				if (prepareStmt1 != null) {
					prepareStmt1.close();
				}

			} catch (Exception sqle) {

				LOG.error("Exception in  removeNolongerLiveIR():" + sqle.getMessage(), sqle);
			}
		}

	}
	public static void deleteEqtStatusBefIPFromDB(DBConnect dbconnect, int curIrId) {
		String sqlUpdate = "";

		try {
			sqlUpdate = "DELETE FROM DBO.EQT_STATUS_BEF_IP WHERE";
			sqlUpdate = sqlUpdate + " IR_ID=" + String.valueOf(curIrId);

			dbconnect.executeUpdate(sqlUpdate);

			LOG.debug("deleteEqtStatusBefIPFromDB(): from DBO.EQT_STATUS_BEF_IP as status=over for IRID="
					+ String.valueOf(curIrId));
		} catch (Exception sqle) {

			LOG.error("Error with deleteEqtStatusBefIPFromDB():" + sqle.getMessage(), sqle);
		}
	}

	public static String getDefaultEqtStatusFromDB(DBConnect dbconnectLive, String eqtId, String eqtCtrType) {
		OracleResultSet result = null;
		String sqlQuery = "";
		String classID = "";
		String defMsgInDB = null;
		String formatObjMsg = "";
		String cmdListWithoutDelay = "";
		String eqtRoadName = "";
		try {
			eqtRoadName = DataConfig.getDataConfig().getEqtRoadName(eqtId);

			if (eqtCtrType.equals(EquipmentType.LUS)) {
				LUSSign lussign = new LUSSign(eqtId);
				if ((eqtRoadName.equals(ExpresswayName.FCT)) || (eqtRoadName.equals(ExpresswayName.WVT))) // YL added
																											// for WVT
					lussign.setPicCode(6);

				else
					lussign.setPicCode(0);
				cmdListWithoutDelay = lussign.getCommandListNoDelay();
			} else {
				sqlQuery = String.valueOf(new StringBuffer(
						"SELECT DEFAULT_MSG FROM DBO.VMS_DEFAULT_MSG WHERE EQUIP_ID='").append(eqtId).append("'"));
				result = dbconnectLive.executeQuery(sqlQuery);
				try {
					while (result.next())
						defMsgInDB = result.getString("DEFAULT_MSG").trim();
					if (result != null)
						result.close();
				} catch (SQLException sqle) {

					LOG.warn(
							new StringBuffer("Default msg for eqt=").append(eqtId).append(" not found in ")
									.append("DBO.VMS_DEFAULT_MSG").append(". Get from ")
									.append("DBO.VMS_DEFAULT_MSG_BY_CLASS"), sqle);
					defMsgInDB = null;
				}

				if (defMsgInDB == null) {
					if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equalsIgnoreCase(eqtCtrType)
							|| EquipmentType.TIP.equalsIgnoreCase(eqtCtrType)) {
						classID = "vms";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equalsIgnoreCase(eqtCtrType)) {
						classID = "ttd";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTP.equalsIgnoreCase(eqtCtrType)) {
						// TODO: SHN 25/1/2103: what is the class name ?
						classID = "ttp";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equalsIgnoreCase(eqtCtrType)) {
						classID = "asi";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSP.equalsIgnoreCase(eqtCtrType)) {
						// TODO: SHN 25/1/2103: what is the class name ?
						classID = "tsp";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equalsIgnoreCase(eqtCtrType)) {
						classID = "tmd";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equalsIgnoreCase(eqtCtrType)) {
						classID = "ted";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TEP.equalsIgnoreCase(eqtCtrType)) {
						// TODO: SHN 25/1/2103: what is the class name ?
						classID = "tep";
					}
					// ST 08/07/2010: for EA
					else if (eqtCtrType.equals(EquipmentType.RVMS) || eqtCtrType.equals(EquipmentType.CVMS)) {
						classID = "eavms";
					}

					// YL 24/11/2011: for EAC affects WVT
					// else if (eqtCtrType.equals("EVMS") || eqtCtrType.equals("AVMS"))
					// classID = "eafms";

					sqlQuery = String.valueOf(new StringBuffer(
							"SELECT DEFAULT_MSG FROM DBO.VMS_DEFAULT_MSG_BY_CLASS WHERE CLASS_ID='").append(classID)
							.append("'"));
					for (result = dbconnectLive.executeQuery(sqlQuery); result.next();) {
						defMsgInDB = result.getString("DEFAULT_MSG").trim();
					}

					if (result != null) {
						result.close();
					}
				}

				// TODO: SHN 25/01/2013 shouldn't it be '|' not ','
				StringTokenizer strTok = new StringTokenizer(defMsgInDB, ",");

				// Handling EMAS Full Graphic
				if (EquipmentType.TIP.equalsIgnoreCase(eqtCtrType)) {
					TIPSign tipsign = new TIPSign(eqtId);
					if (strTok.countTokens() >= FullGraphicSign.FULLGRAPHIC_TOKENS_LENGTH - 1) {
						tipsign.setCommandListNoDelay(defMsgInDB);
					}

					cmdListWithoutDelay = tipsign.getCommandListNoDelay();
				} else if (EquipmentType.TTP.equalsIgnoreCase(eqtCtrType)) {
					TTPSign ttpsign = new TTPSign(eqtId);
					if (strTok.countTokens() >= FullGraphicSign.FULLGRAPHIC_TOKENS_LENGTH - 1) {
						ttpsign.setCommandListNoDelay(defMsgInDB);
					}

					cmdListWithoutDelay = ttpsign.getCommandListNoDelay();
				} else if (EquipmentType.TSP.equalsIgnoreCase(eqtCtrType)) {
					TSPSign tspsign = new TSPSign(eqtId);
					if (strTok.countTokens() >= FullGraphicSign.FULLGRAPHIC_TOKENS_LENGTH - 1) {
						tspsign.setCommandListNoDelay(defMsgInDB);
					}

					cmdListWithoutDelay = tspsign.getCommandListNoDelay();
				} else if (EquipmentType.TEP.equalsIgnoreCase(eqtCtrType)) {
					TEPSign tepsign = new TEPSign(eqtId);
					if (strTok.countTokens() >= FullGraphicSign.FULLGRAPHIC_TOKENS_LENGTH - 1) {
						tepsign.setCommandListNoDelay(defMsgInDB);
					}

					cmdListWithoutDelay = tepsign.getCommandListNoDelay();
				} else {
					if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equalsIgnoreCase(eqtCtrType)) {
						TIDSign tidsign = new TIDSign(eqtId);
						if (strTok.countTokens() >= 3) {
							tidsign.setPicCode(Integer.parseInt(strTok.nextToken()));
							tidsign.setFlashCode(Integer.parseInt(strTok.nextToken()));
							while (strTok.hasMoreTokens()) {
								formatObjMsg = formatObjMsg + strTok.nextToken() + ",";
							}
							tidsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
						}

						cmdListWithoutDelay = tidsign.getCommandListNoDelay();
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equalsIgnoreCase(eqtCtrType)) {
						TEDSign tedsign = new TEDSign(eqtId);

						if (strTok.countTokens() >= 1) {
							while (strTok.hasMoreTokens()) {
								formatObjMsg = formatObjMsg + strTok.nextToken() + ",";
							}
							tedsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
						}

						cmdListWithoutDelay = tedsign.getCommandListNoDelay();
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equalsIgnoreCase(eqtCtrType)
							&& !eqtRoadName.equals(ExpresswayName.FCT)) {

						TMDSign tmdsign = new TMDSign(eqtId);

						if (strTok.countTokens() >= 3) {
							tmdsign.setPicCode(Integer.parseInt(strTok.nextToken()));
							tmdsign.setFlashCode(Integer.parseInt(strTok.nextToken()));

							while (strTok.hasMoreTokens()) {
								formatObjMsg = formatObjMsg + strTok.nextToken() + ",";
							}

							tmdsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
						}

						cmdListWithoutDelay = tmdsign.getCommandListNoDelay();
					} else if (ExpresswayName.FCT.equals(eqtRoadName)) {
						cmdListWithoutDelay = defMsgInDB;
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equalsIgnoreCase(eqtCtrType)) {
						TTDSign ttdsign = new TTDSign(eqtId);

						if (strTok.countTokens() >= 2) {
							ttdsign.setFlashCode(Integer.parseInt(strTok.nextToken()));
							while (strTok.hasMoreTokens()) {
								formatObjMsg = formatObjMsg + strTok.nextToken() + ",";
							}

							ttdsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
						}
						cmdListWithoutDelay = ttdsign.getCommandListNoDelay();
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equalsIgnoreCase(eqtCtrType)) {
						TSDSign tsdsign = new TSDSign(eqtId);
						if (strTok.countTokens() >= 2) {
							tsdsign.setPicCode(Integer.parseInt(strTok.nextToken()));
							tsdsign.setFlashCode(Integer.parseInt(strTok.nextToken()));
						}

						cmdListWithoutDelay = tsdsign.getCommandListNoDelay();
					} // ST 08/07/2010: for EA
					else if (eqtCtrType.equals(EquipmentType.RVMS) || eqtCtrType.equals(EquipmentType.CVMS)) {

						AVMSSign avmsSign = new AVMSSign(eqtId);
						LOG.debug("avmsSign= " + avmsSign);

						if (strTok.countTokens() >= 2) {
							LOG.debug("strTok.countTokens() >= 2:");

							avmsSign.setTemplateId(strTok.nextToken());
							LOG.debug("strTok.countTokens() >= 2: Step 1");
							LOG.debug("getTemplateId= " + avmsSign.getTemplateId());

							avmsSign.setPicCode(strTok.nextToken());
							LOG.debug("strTok.countTokens() >= 2: Step 2");
							LOG.debug("getPicCode= " + avmsSign.getPicCode());

							avmsSign.setFlashCode(strTok.nextToken());
							LOG.debug("strTok.countTokens() >= 2: Step 3");
							LOG.debug("getFlashCode= " + avmsSign.getFlashCode());
						}

						cmdListWithoutDelay = avmsSign.getCommandListNoDelay();
						LOG.debug("cmdListWithoutDelay= " + cmdListWithoutDelay);
					}

					// YL 24/11/2011: for EAC affects WVT
					// else if (eqtCtrType.equals("EVMS") || eqtCtrType.equals("AVMS")) {
					//
					// FMSSign fmsSign = new FMSSign(eqtId, eqtCtrType);
					// cmdListWithoutDelay = fmsSign.getCommandListNoDelay();
					// }

					else {
						LOG.error(new StringBuffer("Undefined equipment control type=").append(eqtCtrType).append(
								", please amend codes for getDefaultEqtStatusFromDB()"));
					}
				}
			}
		} catch (Exception exc) {
			LOG.error("Error getDefaultEqtStatusFromDB(): " + exc.getMessage(), exc);
		} finally {
			try {
				if (result != null)
					result.close();
			} catch (Exception exc) {

				LOG.error("Error getDefaultEqtStatusFromDB(): " + exc.getMessage(), exc);
			}
		}
		LOG.debug(new StringBuffer("getDefaultEqtStatusFromDB(): EqtId=").append(eqtId)
				.append(", Unformatted DefaultMsg=").append(defMsgInDB).append(", Formatted DefaultMsg=")
				.append(cmdListWithoutDelay));

		return cmdListWithoutDelay;
	}

	public static boolean checkLinkedIRNumTIDBetween(TEMEvent subIR, TEMEvent mainIR) {
		boolean isHandled = true;
		String sqlString = "";
		OracleResultSet resultSet = null;
		float subIRDnPt = 0.0F;
		float mainIRDnPt = 0.0F;
		int count = 0;
		DBConnect dbconnect = null;

		try {
			// STAN: 27/05/2010 add test for EA

			if (subIR.getLocType() != DataConfig.LOC_TYPE_ARTERIAL
					&& mainIR.getLocType() != DataConfig.LOC_TYPE_ARTERIAL
					&& subIR.getLocType() != DataConfig.LOC_TYPE_EA && mainIR.getLocType() != DataConfig.LOC_TYPE_EA) {

				subIRDnPt = subIR.getDnPointKm();
				mainIRDnPt = mainIR.getDnPointKm();

				sqlString = "SELECT COUNT(1) FROM DBO.EWAY_LAYOUT WHERE (OBJ_TYPE='" + EquipmentType.TID
						+ "' OR OBJ_TYPE='" + EquipmentType.TIP + "')";

				if (mainIRDnPt <= subIRDnPt) {
					sqlString = String.valueOf(new StringBuffer(sqlString).append(" AND (REF_POINT BETWEEN ")
							.append(mainIRDnPt).append(" AND ").append(subIRDnPt).append(")"));
				} else {
					sqlString = String.valueOf(new StringBuffer(sqlString).append(" AND (REF_POINT BETWEEN ")
							.append(subIRDnPt).append(" AND ").append(mainIRDnPt).append(")"));
				}

				if (mainIR.getRoadName().equals(subIR.getRoadName())) {
					sqlString = String.valueOf(new StringBuffer(sqlString).append(" AND DIR=").append(mainIR.getDir())
							.append(" AND ROAD_NAME='").append(mainIR.getRoadName()).append("'"));
					dbconnect = establishLiveConnection();
				} else if (mainIR.getRoadName().equals(ExpresswayName.TUN)
						|| subIR.getRoadName().equals(ExpresswayName.TUN)) {
					sqlString = String.valueOf(new StringBuffer(sqlString).append(" AND DIR=").append(mainIR.getDir())
							.append(" AND (ROAD_NAME='").append(mainIR.getRoadName()).append("' OR ")
							.append(" ROAD_NAME='").append(subIR.getRoadName()).append("')"));
					dbconnect = establishLiveConnection();
				} else {
					isHandled = true;
					LOG.debug("  Diff Rdname, no need check number of TIDs between Linked IRs, handled by TEM");
					boolean flag = isHandled;
					return flag;
				}

				if (dbconnect != null) {
					resultSet = dbconnect.executeQuery(sqlString);
					while (resultSet.next()) {
						count = resultSet.getNUMBER("COUNT(1)").intValue();
					}

					if (resultSet != null) {
						resultSet.close();
					}
					endLiveConnection(dbconnect);
				}
			}
		} catch (SQLException sqle) {
			LOG.error("Unable to retrieve TIDs for checkLinkedIRNumTIDBetween():" + sqle.getMessage(), sqle);
		}

		if (count > TEMPpty.linkedIrMaxTidChk) {
			isHandled = false;
			LOG.debug(new StringBuffer("  Checked Linked IRs have ").append(count).append(
					" TIDs between them, not handled by TEM"));
			return isHandled;
		} else {
			LOG.debug(new StringBuffer("  Checked Linked IRs have ").append(TEMPpty.linkedIrMaxTidChk).append(
					" number of TIDs between them, handled by TEM"));
			return isHandled;
		}
	}

	private static DBConnect establishLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.trace("establishLiveConnection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
		} catch (SQLException e) {
			LOG.error("Exception in establishing connection to live database", e);
			throw e;
		}
		return dbconnectLive;
	}

	private static void endLiveConnection(DBConnect dbconnectLive) throws SQLException {
		try {
			if (dbconnectLive != null)
				dbconnectLive.dbClose();
		} catch (SQLException e) {
			LOG.error("Exception in ending connection to live database", e);
			throw e;
		}
	}

	public static int checkUpDnRelation(TEMEvent subIR, TEMEvent mainIR) {
		int ret = -1;
		int subDir = subIR.getDir();
		int mainDir = mainIR.getDir();
		String subRoadName = subIR.getRoadName();
		String mainRoadName = mainIR.getRoadName();
		float subIRDnPt = subIR.getDnPointKm();
		float mainIRDnPt = mainIR.getDnPointKm();
		int subLocCode = subIR.getLocCode();
		int mainLocCode = mainIR.getLocCode();
		String subLocDetail = subIR.getLocDetail();
		String mainLocDetail = mainIR.getLocDetail();
		float intersection_point = -1F;
		float mainPoint = mainIR.getDnPointKm();
		int step = 0;
		DBConnect dbconnect = null;
		String ewayLayout = "DBO.EWAY_LAYOUT";
		OracleResultSet resultSet = null;
		// STAN: added a test on EA
		if (subIR.getLocType() == LocationType.ARTERIAL_ROAD
				&& (mainIR.getLocType() != LocationType.ARTERIAL_ROAD && mainIR.getLocType() != LocationType.EMAS_ARTERIAL)
				|| (subIR.getLocType() != LocationType.ARTERIAL_ROAD && subIR.getLocType() != LocationType.EMAS_ARTERIAL)
				&& mainIR.getLocType() == LocationType.ARTERIAL_ROAD) {
			return -1;
		}

		if (subRoadName.equals(mainRoadName)) {
			if (subDir != mainDir) {
				return -1;
			}
			if (!subLocDetail.equals(mainLocDetail) && subLocCode != 0 && mainLocCode != 0) {
				return -1;
			}
			if (subIRDnPt * (subDir * 2 - 3) < mainIRDnPt * (mainDir * 2 - 3)) {
				return 1;
			}
			if (subIRDnPt * (subDir * 2 - 3) > mainIRDnPt * (mainDir * 2 - 3)) {
				return 0;
			}
			if (subIRDnPt == mainIRDnPt) {
				return subIR.getUpPointKm() * (subDir * 2 - 3) >= mainIR.getUpPointKm() * (subDir * 2 - 3) ? 0 : 1;
			} else {
				return -1;
			}
		}

		if (subRoadName.equals(ExpresswayName.AYE) && mainRoadName.equals(ExpresswayName.ECP)) {
			if (subDir != mainDir) {
				return -1;
			} else {
				return 2 - subDir;
			}
		}

		if (subRoadName.equals(ExpresswayName.ECP) && mainRoadName.equals(ExpresswayName.AYE)) {
			if (subDir != mainDir) {
				return -1;
			} else {
				return subDir - 1;
			}
		}

		// The value is 1 can be misleading, if exit and exit yes you might blocked it
		// but how about connecting road and exit ?
		if (subLocCode == 1 && mainLocCode == 1 || subLocCode == 2 && mainLocCode == 2) {
			if (mainLocCode == 1 && mainIR.getLocType() == LocationType.EMAS_ARTERIAL) {
				// must not return -1
				return 0;
			} else {
				return -1;
			}
		}

		try {
			dbconnect = establishLiveConnection();
			if (mainLocCode != 0) {
				String sqlString = String.valueOf(new StringBuffer("SELECT distinct ref_point main_point from ")
						.append(ewayLayout).append(" WHERE road_name='").append(mainRoadName).append("' and dir=")
						.append(mainDir).append(" and obj_id='").append(mainIR.getLocDetail()).append("'"));

				resultSet = dbconnect.executeQuery(sqlString);
				while (resultSet.next()) {
					mainPoint = resultSet.getFloat("main_point");
				}

			}

			if (subLocCode == 1) {
				String sqlSt = String.valueOf(new StringBuffer("SELECT distinct a.ref_point intersection_point from ")
						.append(ewayLayout).append(" a,").append(ewayLayout).append(" b WHERE a.road_name='")
						.append(mainRoadName).append("' and a.dir=").append(mainDir)
						.append(" and dbo.getKMFrmString(a.asso_eway, '").append(subRoadName).append("/")
						.append(subDir).append("')=b.ref_point ").append(" and b.obj_id='")
						.append(subIR.getLocDetail()).append("' and b.road_name='").append(subRoadName)
						.append("' and b.dir=").append(subDir));
				resultSet = dbconnect.executeQuery(sqlSt);

				if (resultSet.next()) {
					intersection_point = resultSet.getFloat("intersection_point");
					step = 1;
				}
			} else if (subLocCode == 2) {
				String sqlStr = String.valueOf(new StringBuffer("SELECT distinct a.ref_point intersection_point from ")
						.append(ewayLayout).append(" a,").append(ewayLayout).append(" b  WHERE a.road_name='")
						.append(mainRoadName).append("' and a.dir=").append(mainDir).append(" and a.obj_type='EXI' ")
						.append(" and b.obj_id='").append(subIR.getLocDetail()).append("' and b.road_name='")
						.append(subRoadName).append("' and b.dir=").append(subDir)
						.append(" and dbo.getKMFrmString(b.asso_eway, '").append(mainRoadName).append("/")
						.append(mainDir).append("')=a.ref_point"));
				resultSet = dbconnect.executeQuery(sqlStr);

				if (resultSet.next()) {
					intersection_point = resultSet.getFloat("intersection_point");
					step = 2;
				}
			} else {
				String compare;
				if (subDir == 1) {
					compare = "<=";
				} else {
					compare = ">=";
				}

				String sqlString = String.valueOf(new StringBuffer(
						"SELECT distinct a.ref_point intersection_point from ").append(ewayLayout).append(" a,")
						.append(ewayLayout).append(" b WHERE a.road_name='").append(mainRoadName)
						.append("' and a.dir=").append(mainDir).append(" and a.obj_type='EXI' ")
						.append(" and b.road_name='").append(subRoadName).append("' and b.dir=").append(subDir)
						.append(" and b.ref_point").append(compare).append(subIRDnPt)
						.append(" and dbo.getKMFrmString(b.asso_eway, '").append(mainRoadName).append("/")
						.append(mainDir).append("')=a.ref_point"));
				resultSet = dbconnect.executeQuery(sqlString);

				if (resultSet.next()) {
					intersection_point = resultSet.getFloat("intersection_point");
					step = 2;
				}

				if (intersection_point == -1) {
					if (subDir == 1) {
						compare = ">=";
					} else {
						compare = "<=";
					}

					sqlString = String.valueOf(new StringBuffer("SELECT distinct a.ref_point intersection_point from ")
							.append(ewayLayout).append(" a,").append(ewayLayout).append(" b WHERE a.road_name='")
							.append(mainRoadName).append("' and a.dir=").append(mainDir)
							.append(" and a.obj_type='ENT' ").append(" and dbo.getKMFrmString(a.asso_eway, '")
							.append(subRoadName).append("/").append(subDir).append("')=b.ref_point ")
							.append(" and b.road_name='").append(subRoadName).append("' and b.dir=").append(subDir)
							.append(" and b.ref_point").append(compare).append(subIRDnPt));

					resultSet = dbconnect.executeQuery(sqlString);
					if (resultSet.next()) {
						intersection_point = resultSet.getFloat("intersection_point");
						step = 1;
					}
				}
			}
		} catch (SQLException sqle) {
			LOG.error("Unable to retrieve data from " + sqle.getMessage(), sqle);

		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnect);
			} catch (Exception cbre) {
				LOG.error("TEMEngine(): " + cbre.getMessage(), cbre);

			}
		}

		if (intersection_point == -1) {
			return -1;
		}

		if (mainDir == 1) {
			if (intersection_point == mainPoint && (mainLocCode == 2 || step == 1) || intersection_point < mainPoint) {
				return 0;
			}
			if (intersection_point == mainPoint && (mainLocCode == 1 || step == 2) || intersection_point > mainPoint) {
				return 1;
			}
		} else if (mainDir == 2) {
			if (intersection_point == mainPoint && (mainLocCode == 2 || step == 1) || intersection_point > mainPoint) {
				return 0;
			}
			if (intersection_point == mainPoint && (mainLocCode == 1 || step == 2) || intersection_point < mainPoint) {
				return 1;
			}
		}

		return ret;
	}

	public static boolean isKPEExitOrEntrance(TEMEvent event) {
		String ewayLayout = "DBO.EWAY_LAYOUT";
		DBConnect dbconnect = null;
		OracleResultSet result = null;
		int count = -1;

		if (event.getRoadName().equals("KPE") && event.getLocCode() != 0)
			return true;

		if (event.getLocCode() == 0)
			return false;

		String sqlString;
		if (event.getLocCode() == 2) {
			sqlString = String.valueOf(new StringBuffer("select count(*) COUNT from ").append(ewayLayout)
					.append(" where instr(asso_eway,'KPE')>0 and obj_id='").append(event.getLocDetail()).append("'"));
		} else {
			sqlString = String.valueOf(new StringBuffer("select count(*) COUNT from ").append(ewayLayout).append(" a,")
					.append(ewayLayout).append(" b where b.road_name='KPE' and b.asso_eway like '%")
					.append(event.getRoadName()).append("/").append(event.getDir())
					.append("/'||a.ref_point||'%' and a.obj_id='").append(event.getLocDetail()).append("'"));
		}

		try {
			dbconnect = establishLiveConnection();
			if (dbconnect != null) {
				result = dbconnect.executeQuery(sqlString);
			}

			while (result.next()) {
				count = result.getNUMBER("COUNT").intValue();
			}

			if (result != null) {
				result.close();
			}
			endLiveConnection(dbconnect);
		} catch (SQLException sqle) {
			LOG.error("Unable to retrieve Eway Layout data in checkIntKPEPlan:" + sqle.getMessage(), sqle);
		}
		return count == 1;
	}

	/**
	 * Check whether the is MCE exit or entrance
	 * 
	 * @author WangDa
	 * @param event
	 * @return
	 */
	public static boolean isMCEExitOrEntrance(TEMEvent event) {
		String ewayLayout = "DBO.EWAY_LAYOUT";
		DBConnect dbconnect = null;
		OracleResultSet result = null;
		int count = -1;

		if (event.getRoadName().equals(ExpresswayName.MCE) && event.getLocCode() != 0) {
			return true;
		}

		if (event.getLocCode() == 0) {
			return false;
		}

		String sqlString;
		if (event.getLocCode() == 2) {
			sqlString = String.valueOf(new StringBuffer("select count(*) COUNT from ").append(ewayLayout)
					.append(" where instr(asso_eway,'MCE')>0 and obj_id='").append(event.getLocDetail()).append("'"));
		} else {
			sqlString = String.valueOf(new StringBuffer("select count(*) COUNT from ").append(ewayLayout).append(" a,")
					.append(ewayLayout).append(" b where b.road_name='MCE' and b.asso_eway like '%")
					.append(event.getRoadName()).append("/").append(event.getDir())
					.append("/'||a.ref_point||'%' and a.obj_id='").append(event.getLocDetail()).append("'"));
		}

		try {
			dbconnect = establishLiveConnection();
			if (dbconnect != null) {
				result = dbconnect.executeQuery(sqlString);
			}

			while (result.next()) {
				count = result.getNUMBER("COUNT").intValue();
			}

			if (result != null) {
				result.close();
			}

			endLiveConnection(dbconnect);
		} catch (SQLException sqle) {
			LOG.error("Unable to retrieve Eway Layout data in checkIntMCEPlan:" + sqle.getMessage(), sqle);
		}
		return count == 1;
	}

	public static String getCurrentEqtStatusFromDB(DBConnect dbconnect, String eqtId, String eqtCtrType, String sysId) {
		OracleResultSet result = null;
		String sqlQuery = "";
		int flashmode = 0;
		int piccode = 0;
		String line1 = "";
		String line1A = "";
		String line1B = "";
		String line2 = "";
		String line2A = "";
		String line3 = "";
		String line3A = "";
		String line4 = "";
		String line4A = "";
		String line5 = "";
		String line5A = "";
		String line6 = "";
		String line6A = "";
		int displayMode = 0;
		String cmdListWithoutDelay = "";

		int templateId = 0;
		int toggleMode = 0;
		int msgPriority = 0;
		StringBuffer toggleDurationSb = new StringBuffer();
		StringBuffer templateSb = new StringBuffer();
		StringBuffer lineSb = new StringBuffer();
		StringBuffer pictoSb = new StringBuffer();

		StringBuffer concatenatedColor = new StringBuffer();

		// >>>>>>>>>> TO BE MODIFIED FOR EA <<<<<<<<<<<
		// >>>>>>>>>> Needs the table name from GIS <<<<<<<<<<<<<<<
		try {
			if (eqtCtrType.equals(EquipmentType.LUS) && (sysId.equals("EMAS") || sysId.equals("EM"))) {
				sqlQuery = String.valueOf(new StringBuffer(
						"SELECT GRAPHIC_CODE FROM GISDBO.GIS_TUN_LUS_ATTR WHERE EQT_ID='").append(eqtId).append("'"));
				result = dbconnect.executeQuery(sqlQuery);

				while (result.next()) {
					piccode = result.getInt("GRAPHIC_CODE");
				}

			} else if (eqtCtrType.equals(EquipmentType.LUS) && sysId.equals("ST")) {
				sqlQuery = String.valueOf(new StringBuffer(
						"SELECT DISP_STATUS FROM GISDBO.GIS_ST_TUN_LUS WHERE EQT_ID='").append(eqtId).append("'"));
				// YL - change table name from GISDBO.GIS_ST_FCTUN_LUS to GISDBO.GIS_ST_TUN_LUS because the database
				// table name changed
				result = dbconnect.executeQuery(sqlQuery);
				while (result.next()) {
					piccode = result.getInt("DISP_STATUS");
				}

			} else if ((eqtCtrType.equals(EquipmentType.AVMS) || eqtCtrType.equals(EquipmentType.TMD))
					&& sysId.equals("ST")) {
				sqlQuery = String.valueOf(new StringBuffer(
						"SELECT FLASH_MODE,PAGE_FLAG,PAGE_MSG FROM GISDBO.GIS_ST_TUN_VMS WHERE EQT_ID='").append(eqtId)
						.append("'"));

				// YL - Change table name from GISDBO.GIS_ST_FCTUN_VMS to GISDBO.GIS_ST_TUN_VMS

				result = dbconnect.executeQuery(sqlQuery);
				while (result.next()) {
					line1 = String.valueOf(new StringBuffer(result.getString("PAGE_FLAG")).append(",")
							.append(result.getString("PAGE_MSG")).append(",").append(result.getString("FLASH_MODE")));
				}

			} else if (eqtCtrType.equals(EquipmentType.NES) || eqtCtrType.equals(EquipmentType.NLTS)) {

				// YL change GISDBO.GIS_ST_FCTUN_VMS to GISDBO.GIS_ST_TUN_VMS because the table name changed
				sqlQuery = String.valueOf(new StringBuffer("SELECT STATUS FROM GISDBO.GIS_ST_TUN_VMS WHERE EQT_ID='")
						.append(eqtId).append("'"));

				// YL - Change table name from GISDBO.GIS_ST_FCTUN_VMS to GISDBO.GIS_ST_TUN_VMS
				result = dbconnect.executeQuery(sqlQuery);
				while (result.next()) {
					piccode = result.getInt("STATUS");
				}
			} else {
				boolean isExistingEqpt = false;
				if (EquipmentType.TIP.equalsIgnoreCase(eqtCtrType) || EquipmentType.TTP.equalsIgnoreCase(eqtCtrType)
						|| EquipmentType.TEP.equalsIgnoreCase(eqtCtrType)
						|| EquipmentType.TSP.equalsIgnoreCase(eqtCtrType)) {
					sqlQuery = String
							.valueOf(new StringBuffer(
									"select DISPLAYMODE, TOGGLEMODE, MSGPRIORITY, PAGEMODE, TEMPLATE, TOGGLETIME, LINE1, LINE2, LINE3, LINE4, LINE5, LINE6, COLOR1, COLOR2, COLOR3, COLOR4, COLOR5, COLOR6, PICCODE1, PICCODE2, PICCODE3, PICCODE4, PICCODE5 from dbo.EMAS_VMS_MESSAGE where eqt_id = '")
									.append(eqtId).append("'"));
				} else {
					sqlQuery = String
							.valueOf(new StringBuffer(
									"SELECT FLASHING_MODE,GRAPHIC_CODE,LINE1,LINE1A,LINE1B,LINE2,LINE2A,LINE3,LINE3A FROM GISDBO.GIS_VMS_ATTR WHERE EQT_ID='")
									.append(eqtId).append("'"));

					isExistingEqpt = true;
				}

				result = dbconnect.executeQuery(sqlQuery);
				while (result.next()) {
					if (isExistingEqpt) {
						flashmode = result.getInt("FLASHING_MODE");
						piccode = result.getInt("GRAPHIC_CODE");
						line1 = StringUtil.defaultStringValue(result.getString("LINE1")).trim();
						line1A = StringUtil.defaultStringValue(result.getString("LINE1A")).trim();
						line1B = StringUtil.defaultStringValue(result.getString("LINE1B")).trim();
						line2 = StringUtil.defaultStringValue(result.getString("LINE2")).trim();
						line2A = StringUtil.defaultStringValue(result.getString("LINE2A")).trim();
						line3 = StringUtil.defaultStringValue(result.getString("LINE3")).trim();
						line3A = StringUtil.defaultStringValue(result.getString("LINE3A")).trim();
					} else {
						// EMAS Enhancement
						displayMode = result.getInt("DISPLAYMODE");
						toggleMode = result.getInt("TOGGLEMODE");
						msgPriority = result.getInt("MSGPRIORITY");

						String templateLine = StringUtil.defaultStringValue(result.getString("TEMPLATE"));
						String[] templateArray = (templateLine != null) ? templateLine.trim().split(PAGE_DELIMITER, -1)
								: null;
						for (int i = 0; i < templateArray.length; i++) {
							if (i > 0) {
								templateSb.append(TEMPpty.msgPageDelimiter);
							}
							templateSb.append(templateArray[i]);
						}

						String toggleDuration = StringUtil.defaultStringValue(result.getString("TOGGLETIME"));

						String[] toggleDurationArray = (toggleDuration != null) ? toggleDuration.trim().split(
								PAGE_DELIMITER, -1) : null;
						for (int i = 0; i < toggleDurationArray.length; i++) {
							if (i > 0) {
								toggleDurationSb.append(TEMPpty.msgPageDelimiter);
							}
							toggleDurationSb.append(toggleDurationArray[i]);
						}

						toggleDurationSb = new StringBuffer();
						templateSb = new StringBuffer();
						lineSb = new StringBuffer();
						pictoSb = new StringBuffer();

						// According to the message structure defined in OIE (EMAS_VMS_Handling.java)
						// the page delimiter used in EMAS_VMS_MESSAGE is "/"
						line1 = StringUtil.defaultStringValue(result.getString("LINE1"));
						line2 = StringUtil.defaultStringValue(result.getString("LINE2"));
						line3 = StringUtil.defaultStringValue(result.getString("LINE3"));
						line4 = StringUtil.defaultStringValue(result.getString("LINE4"));
						line5 = StringUtil.defaultStringValue(result.getString("LINE5"));
						line6 = StringUtil.defaultStringValue(result.getString("LINE6"));

						// Retrieve Lines
						lineSb.append(getEEMessageFrAttributes(line1, line2, line3, line4, line5, line6));

						// Retrieve Picto Codes
						String picLine1 = StringUtil.defaultStringValue(result.getString("PICCODE1"));
						String picLine2 = StringUtil.defaultStringValue(result.getString("PICCODE2"));
						String picLine3 = StringUtil.defaultStringValue(result.getString("PICCODE3"));
						String picLine4 = StringUtil.defaultStringValue(result.getString("PICCODE4"));
						String picLine5 = StringUtil.defaultStringValue(result.getString("PICCODE5"));

						pictoSb.append(getEEMessageFrAttributes(picLine1, picLine2, picLine3, picLine4, picLine5, null));

						String color1 = StringUtil.defaultStringValue(result.getString("COLOR1"));
						String color2 = StringUtil.defaultStringValue(result.getString("COLOR2"));
						String color3 = StringUtil.defaultStringValue(result.getString("COLOR3"));
						String color4 = StringUtil.defaultStringValue(result.getString("COLOR4"));
						String color5 = StringUtil.defaultStringValue(result.getString("COLOR5"));
						String color6 = StringUtil.defaultStringValue(result.getString("COLOR6"));

						concatenatedColor.append(getEEMessageFrAttributes(color1, color2, color3, color4, color5,
								color6));
					}
				}
			}

			if (EquipmentType.TIP.equalsIgnoreCase(eqtCtrType)) {
				TIPSign tipSign = new TIPSign(eqtId);
				tipSign.setFlashCode(flashmode);
				tipSign.setDisplayMode(String.valueOf(displayMode));
				tipSign.setToggleMode(String.valueOf(toggleMode));
				tipSign.setMsgPriority(msgPriority);
				tipSign.setTemplates(templateSb.toString().trim());
				tipSign.setToggleDuration(toggleDurationSb.toString().trim());
				tipSign.setMessage(lineSb.toString().trim());
				tipSign.setPicCodes(pictoSb.toString().trim());
				tipSign.setColorCodes(concatenatedColor.toString());

				cmdListWithoutDelay = tipSign.getCommandListNoDelay();
			} else if (EquipmentType.TTP.equalsIgnoreCase(eqtCtrType)) {
				TTPSign ttpSign = new TTPSign(eqtId);
				ttpSign.setFlashCode(flashmode);
				ttpSign.setDisplayMode(String.valueOf(displayMode));
				ttpSign.setToggleMode(String.valueOf(toggleMode));
				ttpSign.setMsgPriority(msgPriority);
				ttpSign.setTemplates(templateSb.toString().trim());
				ttpSign.setToggleDuration(toggleDurationSb.toString().trim());
				ttpSign.setMessage(lineSb.toString().trim());
				ttpSign.setPicCodes(pictoSb.toString().trim());
				ttpSign.setColorCodes(concatenatedColor.toString());

				cmdListWithoutDelay = ttpSign.getCommandListNoDelay();
			} else if (EquipmentType.TEP.equalsIgnoreCase(eqtCtrType)) {
				TEPSign tepSign = new TEPSign(eqtId);
				tepSign.setFlashCode(flashmode);
				tepSign.setDisplayMode(String.valueOf(displayMode));
				tepSign.setToggleMode(String.valueOf(toggleMode));
				tepSign.setMsgPriority(msgPriority);
				tepSign.setTemplates(templateSb.toString().trim());
				tepSign.setToggleDuration(toggleDurationSb.toString().trim());
				tepSign.setMessage(lineSb.toString().trim());
				tepSign.setPicCodes(pictoSb.toString().trim());
				tepSign.setColorCodes(concatenatedColor.toString());

				cmdListWithoutDelay = tepSign.getCommandListNoDelay();
			} else if (EquipmentType.TSP.equalsIgnoreCase(eqtCtrType)) {
				TSPSign tspSign = new TSPSign(eqtId);
				tspSign.setTemplateId(String.valueOf(templateId));
				tspSign.setPicCode(piccode);
				tspSign.setFlashCode(flashmode);
				tspSign.setToggleMode(String.valueOf(toggleMode));
				tspSign.setDisplayMode(String.valueOf(displayMode));
				tspSign.setColorCodes(concatenatedColor.toString());

				cmdListWithoutDelay = tspSign.getCommandListNoDelay();
			} else if (EquipmentType.TID.equalsIgnoreCase(eqtCtrType)) {
				TIDSign tidsign = new TIDSign(eqtId);
				tidsign.setPicCode(piccode);
				tidsign.setFlashCode(flashmode);
				tidsign.setMsgByLine(line1, line1A, line2, line2A);
				cmdListWithoutDelay = tidsign.getCommandListNoDelay();
			} else if (EquipmentType.TED.equalsIgnoreCase(eqtCtrType)) {
				TEDSign tedsign = new TEDSign(eqtId);
				tedsign.setMsgByLine(line1, line1A, line2, line2A, line3, line3A);
				cmdListWithoutDelay = tedsign.getCommandListNoDelay();
			} else if (EquipmentType.TMD.equalsIgnoreCase(eqtCtrType) && (sysId.equals("EMAS") || sysId.equals("EM"))) {
				TMDSign tmdsign = new TMDSign(eqtId);
				tmdsign.setPicCode(piccode);
				tmdsign.setFlashCode(flashmode);
				tmdsign.setMsgByLine(line1, line1A, line2, line2A);
				cmdListWithoutDelay = tmdsign.getCommandListNoDelay();
			} else if (EquipmentType.TTD.equalsIgnoreCase(eqtCtrType)) {
				TTDSign ttdsign = new TTDSign(eqtId);
				ttdsign.setFlashCode(flashmode);
				ttdsign.setMsgByLine(line1, line1A, line1B);
				cmdListWithoutDelay = ttdsign.getCommandListNoDelay();
			} else if (EquipmentType.TSD.equalsIgnoreCase(eqtCtrType)) {
				TSDSign tsdsign = new TSDSign(eqtId);
				tsdsign.setPicCode(piccode);
				tsdsign.setFlashCode(flashmode);
				cmdListWithoutDelay = tsdsign.getCommandListNoDelay();
			} else if (EquipmentType.LUS.equalsIgnoreCase(eqtCtrType)) {
				LUSSign lussign = new LUSSign(eqtId);
				lussign.setPicCode(piccode);
				cmdListWithoutDelay = lussign.getCommandListNoDelay();
			}

			// YL
			// else if ((eqtCtrType.equals("TMD") || eqtCtrType.equals("AVMS")) && sysId.equals("ST")) {
			// cmdListWithoutDelay = line1;
			// }

			else if ((EquipmentType.TMD.equals(eqtCtrType) || EquipmentType.AVMS.equals(eqtCtrType) || EquipmentType.EVMS
					.equals(eqtCtrType)) && sysId.equals("ST")) {
				cmdListWithoutDelay = line1;
			} else if (EquipmentType.NES.equals(eqtCtrType) || EquipmentType.NLTS.equals(eqtCtrType)) {
				cmdListWithoutDelay = String.valueOf(piccode);
			} else if (EquipmentType.RVMS.equals(eqtCtrType) || EquipmentType.CVMS.equals(eqtCtrType)) {
				AVMSSign avmsSg = new AVMSSign(eqtId);
				avmsSg.setPicCode(String.valueOf(piccode));
				avmsSg.setFlashCode(Integer.toString(flashmode));

				cmdListWithoutDelay = avmsSg.getCommandListNoDelay();
			}

			// YL 24/11/2011: for EAC affects WVT
			// else if (eqtCtrType.equals("EVMS") || eqtCtrType.equals("AVMS")) {
			// FMSSign fmsSg = new FMSSign(eqtId, eqtCtrType);
			// cmdListWithoutDelay = line1;
			// }

			else {
				LOG.error(new StringBuffer("Undefined Equipment type=").append(eqtCtrType).append(
						", please amend codes for getCurrentEqtStatusFromDB()"));
			}
		} catch (Exception e) {
			LOG.error("Error getCurrentEqtStatusFromDB(): " + e.getMessage(), e);
		} finally {
			try {
				if (result != null)
					result.close();
			} catch (Exception e) {
				LOG.error("Error getCurrentEqtStatusFromDB(): " + e.getMessage(), e);
			}
		}
		LOG.trace(new StringBuffer("=== Current Eqt Status From DB: EqtId=").append(eqtId).append(" CurMsg=")
				.append(cmdListWithoutDelay));
		return cmdListWithoutDelay;

	}

	public static Hashtable initEventMsgCodesFromDatabase(DBConnect dbconnect) throws SQLException {
		OracleResultSet rs = null;
		String desc = "";
		String code = "";
		Hashtable eventMsgCode = new Hashtable();

		try {
			eventMsgCode.clear();
			String sql_string = "SELECT * FROM DBO.EVENT_MSG_CODE";
			rs = dbconnect.executeQuery(sql_string);

			while (rs.next()) {
				code = rs.getNUMBER("MSG_CODE").stringValue();
				desc = rs.getCHAR("MSG").stringValue();
				eventMsgCode.put(code, desc);
			}
		} catch (SQLException exc) {
			LOG.error("Error in initEventMsgCodesFromDatabase(). " + exc.getMessage(), exc);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException exc) {
				LOG.error("Error in initEventMsgCodesFromDatabase(). " + exc.getMessage(), exc);
			}
		}

		return eventMsgCode;
	}

	public static boolean assignCmdStatusForOverIR(DBConnect dbconnect, TEMPlan temPlan, Vector vtrRevertEqtID,
			int relStatus) {
		boolean isAllCMDStatusOD = false;
		int ctrOD = 0;
		int ctrAllCmds = 0;
		ResultSet rs = null;
		ResultSet rs1 = null;
		PreparedStatement ps = null;
		String sqlQuery = "";
		String othSqlQuery = "";
		String sqlUpdate = "";
		String dm = "%";
		String eqtId = "";
		String sysid = "";
		String eqtCtrlType = "";
		String lastAttr = "";
		int lastOp = 0;
		int lastLp = 0;
		int lastSp = 0;
		int lastCl = 0;
		Timestamp earliestExetime = null;
		// int earliestIpid = 0;
		Timestamp othrEarliestExetime = null;
		int othrEarliestIrId = 0;
		int count = 0;
		boolean checkForRevert = false;
		int curIrId = temPlan.getIRID();
		boolean isFCTIR = false;
		DataConfig dataConfig = DataConfig.getDataConfig();

		// ST 08/07/2010: revert IP for other IR affected eqt
		String lastEqtId = "";
		// Timestamp lastExetime = null;
		// int lastIpid = 0;
		String lastLastAttr = "";
		int lastLastCl = 0;
		int lastLastSp = 0;
		int lastLastLp = 0;
		int lastLastOp = 0;
		String lastEqtCtrType = "";

		if (temPlan.getFmsSignList().size() > 0) {
			isFCTIR = true;
		}

		try {
			LOG.debug("Assign Cmd Status For Over IR()");
			Hashtable eqtListInIP = temPlan.getAllEqtFromIP();
			temPlan.clearActionVectors();
			Hashtable earliestEqtList = new Hashtable();
			sqlQuery = String.valueOf(new StringBuffer("SELECT * FROM DBO.EQT_STATUS_BEF_IP maintbl WHERE IR_ID=")
					.append(curIrId).append(" AND EXECUTE_TIME=(")
					.append(" SELECT MIN(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP maintbl2 WHERE IR_ID=")
					.append(curIrId).append(" AND ").append("maintbl.EQUIP_ID=maintbl2.EQUIP_ID)"));
			rs = dbconnect.executeQuery(sqlQuery);

			while (rs.next()) {
				try {
					eqtId = rs.getString("EQUIP_ID");
					earliestExetime = rs.getTimestamp("EXECUTE_TIME");
					// earliestIpid = rs.getInt("IP_ID");
					lastAttr = rs.getString("LAST_ATTR_VALUE");
					lastCl = rs.getInt("LAST_CL");
					lastSp = rs.getInt("LAST_SP");
					lastLp = rs.getInt("LAST_LP");
					lastOp = rs.getInt("LAST_OP");
				} catch (Exception e) {
					LOG.warn(new StringBuffer("Attributes for eqt=").append(eqtId).append(" not found in ")
							.append("DBO.EQT_STATUS_BEF_IP").append(". Using Default instead"));

					eqtCtrlType = dataConfig.getEMASEqtCtrType(eqtId);
					DBConnect dbConnLive2 = establishLiveConnection();

					// ST 21/07/2010: if eqtCtrlType isn't an EMAS eqt, check if it's an EA eqt
					if (eqtCtrlType == null || eqtCtrlType.equals("")) {
						String query = "SELECT OBJ_TYPE FROM EAC_OBJECT_LAYOUT WHERE OBJ_ID = '" + eqtId + "'";
						Statement stmt = dbConnLive2.getConnection().createStatement();
						ResultSet result = stmt.executeQuery(query);
						// Fetch each row from the resultset
						while (result.next()) {
							// Get the data from the row using the column index
							eqtCtrlType = result.getString("OBJ_TYPE");
						}

						if (result != null) {
							result.close();
						}

						if (stmt != null) {
							stmt.close();
						}
					}

					if (!eqtCtrlType.equals("")) {
						lastAttr = EquipmentStatus.getDefaultEqtStatusFromDB(dbConnLive2, eqtId, eqtCtrlType);
					} else {
						lastAttr = " ";
					}
					endLiveConnection(dbConnLive2);
				}
				
				try {
					String str = String.valueOf(new StringBuffer(lastAttr).append(dm).append(lastCl).append(dm)
							.append(lastSp).append(dm).append(lastLp).append(dm).append(lastOp).append(dm)
							.append(earliestExetime.toString()));
					earliestEqtList.put(eqtId, str);
					LOG.debug("[add to earliestEqtList: " + eqtId + " details: " + str);
				} catch(Exception e) {
					LOG.error("ERROR Equipment!!! EQT ID = eqtId",e );
				}
			}

			if (rs != null) {
				rs.close();
			}
			// all earliest eqt under the IR
			Enumeration enumEarliest = earliestEqtList.keys();

			// all oldest equipment in IR; doesnt matter the IP
			while (enumEarliest.hasMoreElements()) {
				eqtId = (String) enumEarliest.nextElement();
				StringTokenizer tk = new StringTokenizer((String) earliestEqtList.get(eqtId), dm);
				lastAttr = tk.nextToken();
				lastCl = Integer.parseInt(tk.nextToken());
				lastSp = Integer.parseInt(tk.nextToken());
				lastLp = Integer.parseInt(tk.nextToken());
				lastOp = Integer.parseInt(tk.nextToken());
				earliestExetime = Timestamp.valueOf(tk.nextToken());
				LOG.debug("lastAttr="+lastAttr+"|(END OF CMD)");

				// YIJIA: check if equipment is a shared equipment
				boolean isSharedEqt = false;

				eqtCtrlType = dataConfig.getEMASEqtCtrType(eqtId);

				// ST 21/07/2010: add EA
				if (eqtCtrlType.equals("")) {
					eqtCtrlType = dataConfig.getEaEqtCtrType(eqtId);
				}

				String key = String.valueOf(new StringBuffer(eqtId).append("|").append(eqtCtrlType));
				if (!eqtListInIP.containsKey(key)) {
					if (!eqtCtrlType.equals("") && TEMPpty.revertEmas && lastAttr.length() > 0) {
						checkForRevert = true;
					} else if (TEMPpty.revertGlide) {
						checkForRevert = true;
					}

					if (checkForRevert) {
						sqlQuery = "SELECT COUNT(IR_ID) FROM DBO.EQT_STATUS_BEF_IP";
						sqlQuery = sqlQuery
								+ String.valueOf(new StringBuffer(" WHERE IR_ID!=").append(curIrId)
										.append(" AND EQUIP_ID='").append(eqtId).append("'"));
						rs = dbconnect.executeQuery(sqlQuery);
						while (rs.next()) {
							count = rs.getInt("COUNT(IR_ID)");
						}

						if (rs != null) {
							rs.close();
						}

						LOG.debug("Count of eqt: " + count);
						if (count == 0) {
							Action revertobj = null;
							if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(eqtCtrlType)) {
								revertobj = new TIDSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.TIP.equals(eqtCtrlType)) {
								revertobj = new TIPSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.CVMS.equals(eqtCtrlType)) {
								// ST 21/07/2010: add for EA
								revertobj = new CVMSDetail(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.RVMS.equals(eqtCtrlType)) {
								revertobj = new RVMSDetail(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.EVMS.equals(eqtCtrlType) || EquipmentType.AVMS.equals(eqtCtrlType)) {
								if (isFCTIR) {
									// isFCTIR reverted in other statement, here no need to revert
									// otherwise will cause duplicated TEM plan command
								} else {
									// YL 20111209: add for EAC affects WVT equipment
									// revertobj = new FMSSign(eqtId, eqtCtrlType);
									// revertobj.setCommandListNoDelay(lastAttr);
									
									// modified by Tian He (20140911),
									// 		Previous: revertobj is not assigned with any object 
									//					which will cause error when this portion of code triggered because of null pointer.
									// 		Solution: Create FMSSign(EVMS & AVMS use this eqt type), however, it is removed previously. 
									// 					Therefore, further investigation might be required. Impact to system is unknown at this moment.
									
									revertobj = new FMSSign(eqtId, eqtCtrlType);
									
									revertobj.setSysID("ST");
									revertobj.setCommandListNoDelay(lastAttr);
								}
							} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(eqtCtrlType)) {
								revertobj = new TEDSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.TEP.equals(eqtCtrlType)) {
								revertobj = new TEPSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
//							} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equals(eqtCtrlType)
//									&& !isFCTIR) {
//								revertobj = new TMDSign(eqtId);
//								revertobj.setCommandListNoDelay(lastAttr);
							} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(eqtCtrlType)) {
								revertobj = new TTDSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.TTP.equals(eqtCtrlType)) {
								revertobj = new TTPSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(eqtCtrlType)) {
								revertobj = new TSDSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.TSP.equals(eqtCtrlType)) {
								revertobj = new TSPSign(eqtId);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.LUS.equals(eqtCtrlType)) {
								revertobj = new LUSSign(eqtId);
								if (isFCTIR)
									revertobj.setSysID("ST");
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.AVMS.equals(eqtCtrlType) || EquipmentType.TMD.equals(eqtCtrlType)
//									&& isFCTIR) {
									) {
								revertobj = new FMSSign(eqtId, eqtCtrlType);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (EquipmentType.NES.equals(eqtCtrlType) || EquipmentType.NLTS.equals(eqtCtrlType)) {
								revertobj = new FISSign(eqtId, eqtCtrlType);
								revertobj.setCommandListNoDelay(lastAttr);
							} else if (lastCl > 0) {
								revertobj = new CLLock(eqtId, lastCl, 65535, 0);
							} else if (lastSp > 0) {
								revertobj = new SPLock(eqtId, lastSp, 65535, 0);
							} else if (lastLp > 0) {
								revertobj = new LPLock(eqtId, lastLp, 0, 65535, 0);
							} else if (lastOp > 0) {
								revertobj = new OPLock(eqtId, lastOp, 65535, 0);
							} else {
								LOG.warn("Unknown eqt type stored in EQT_STATUS_BEF_IP, cannot revert");
							}

							if (revertobj != null) {
								vtrRevertEqtID.addElement(eqtId);
								revertobj.setDelay(0);
								revertobj.setRevertStatus(true);
								eqtListInIP.put(key, revertobj);
								LOG.debug(new StringBuffer("  3.1.2 Revert Eqt=").append(eqtId).append(" Attr=")
										.append(lastAttr)
										.append(" as no other IR using this eqt, last chance to revert"));
							}
						} else {
							// end not shared
							isSharedEqt = true;
						}
					}// check for revert
				}// not in activatedEqtListinIR

				// query to find the immediate next IR and IP which has a newer execution time than the current
				// to-be-reverted IR
				sqlQuery = String.valueOf(new StringBuffer(
						" SELECT IR_ID,IP_ID, EXECUTE_TIME FROM DBO.EQT_STATUS_BEF_IP WHERE EQUIP_ID='").append(eqtId)
						.append("' AND IR_ID!=").append(curIrId).append(" AND EXECUTE_TIME=(")
						.append(" SELECT MIN(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP WHERE EQUIP_ID='").append(eqtId)
						.append("' AND IR_ID!=").append(curIrId).append(" AND EXECUTE_TIME>?)"));

				int othrEarliestIpId = -1;
				ps = dbconnect.prepareStatement(sqlQuery);
				ps.setTimestamp(1, earliestExetime);
				rs = dbconnect.executeQueryPStmt(ps);
				while (rs.next()) {
					othrEarliestIrId = rs.getInt("IR_ID");
					othrEarliestIpId = rs.getInt("IP_ID");
					othrEarliestExetime = rs.getTimestamp("EXECUTE_TIME");
				}

				if (rs != null) {
					rs.close();
				}

				if (othrEarliestIrId > 0 && earliestExetime.before(othrEarliestExetime)) {

					// -----------------------------------------------------------------------------------------
					// ST 08/07/2010: the equipments used by another IR should also appear in the revert plan.
					// ST 20/07/2010: except when main IR is over in linked IR since the latest linked plan shouldn't
					// appear anymore
					// -----------------------------------------------------------------------------------------
					if (relStatus != 1) {
						// othSqlQuery = String
						// .valueOf(new StringBuffer(
						// "SELECT * FROM DBO.EQT_STATUS_BEF_IP maintbl WHERE EQUIP_ID='")
						// .append(eqtId)
						// .append("' AND EXECUTE_TIME=(")
						// .append(" SELECT MAX(EXECUTE_TIME) FROM DBO.EQT_STATUS_BEF_IP maintbl2 WHERE maintbl.EQUIP_ID=maintbl2.EQUIP_ID AND IR_ID != ")
						// .append(curIrId).append(")"));
						//
						// rs1 = dbconnect.executeQuery(othSqlQuery);
						// while (rs1.next()) {
						// lastEqtId = rs1.getString("EQUIP_ID");
						// // lastExetime = rs1.getTimestamp("EXECUTE_TIME");
						// // lastIpid = rs1.getInt("IP_ID");
						// lastLastAttr = rs1.getString("LAST_ATTR_VALUE").trim();
						// lastLastCl = rs1.getInt("LAST_CL");
						// lastLastSp = rs1.getInt("LAST_SP");
						// lastLastLp = rs1.getInt("LAST_LP");
						// lastLastOp = rs1.getInt("LAST_OP");
						// lastEqtCtrType = dataConfig.getEMASEqtCtrType(lastEqtId);

						Action revertobj = null;

						if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(eqtCtrlType)) {
							revertobj = new TIDSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.TIP.equals(eqtCtrlType)) {
							revertobj = new TIPSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.CVMS.equals(eqtCtrlType)) {
							// ST 21/07/2010: add for EA
							revertobj = new CVMSDetail(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.RVMS.equals(eqtCtrlType)) {
							revertobj = new RVMSDetail(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.EVMS.equals(eqtCtrlType) || EquipmentType.AVMS.equals(eqtCtrlType)) {
							// YL 24/11/2011: add for EAC affects WVT
							revertobj = new FMSSign(eqtId, eqtCtrlType);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(eqtCtrlType)) {
							revertobj = new TEDSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.TEP.equals(eqtCtrlType)) {
							revertobj = new TEPSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equals(eqtCtrlType) && !isFCTIR) {
							revertobj = new TMDSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(eqtCtrlType)) {
							revertobj = new TTDSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.TTP.equals(eqtCtrlType)) {
							revertobj = new TTPSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(eqtCtrlType)) {
							revertobj = new TSDSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.TSP.equals(eqtCtrlType)) {
							revertobj = new TSPSign(eqtId);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.LUS.equals(eqtCtrlType)) {
							revertobj = new LUSSign(eqtId);
							if (isFCTIR) {
								revertobj.setSysID("ST");
							}
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.AVMS.equals(eqtCtrlType) || EquipmentType.TMD.equals(eqtCtrlType)
								&& isFCTIR) {
							revertobj = new FMSSign(eqtId, eqtCtrlType);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (EquipmentType.NES.equals(eqtCtrlType) || EquipmentType.NLTS.equals(eqtCtrlType)) {
							revertobj = new FISSign(eqtId, eqtCtrlType);
							revertobj.setCommandListNoDelay(lastAttr);
						} else if (lastCl > 0) {
							revertobj = new CLLock(eqtId, lastCl, 65535, 0);
						} else if (lastSp > 0) {
							revertobj = new SPLock(eqtId, lastSp, 65535, 0);
						} else if (lastLp > 0) {
							revertobj = new LPLock(eqtId, lastLp, 0, 65535, 0);
						} else if (lastOp > 0) {
							revertobj = new OPLock(eqtId, lastOp, 65535, 0);
						} else {
							LOG.warn("Unknown eqt type stored in EQT_STATUS_BEF_IP, cannot revert");
						}

						if (revertobj != null) {
							vtrRevertEqtID.addElement(eqtId);
							revertobj.setDelay(0);
							revertobj.setRevertStatus(true);

							// set cmd status to reject as shared eqt with exe time before others
							// should be proposed but not be allowed to be implemented by default.
							revertobj.setCmdStatus(TEMPpty.cmdStatusReject);

							eqtListInIP.put(key, revertobj);
							LOG.debug(new StringBuffer("  3.2.0 Revert Eqt=")
									.append(lastEqtId)
									.append(" Attr displayed =")
									.append(lastLastAttr)
									.append(". Used by another IR but need to insert the eqt in the revert plan anyway"));
						}
						// }

						// rs1.close();
					}

					// ------------------------------------------
					// -- END adding other IR affected equipments
					// ------------------------------------------

					sqlUpdate = String
							.valueOf(new StringBuffer(
									"UPDATE DBO.EQT_STATUS_BEF_IP SET LAST_ATTR_VALUE=?,LAST_CL=?,LAST_SP=?,LAST_LP=?,LAST_OP=? WHERE EQUIP_ID='")
									.append(eqtId).append("' AND IR_ID=").append(othrEarliestIrId)
									.append(" AND EXECUTE_TIME=?"));

					ps = dbconnect.prepareStatement(sqlUpdate);
					ps.setString(1, lastAttr);
					ps.setInt(2, lastCl);
					ps.setInt(3, lastSp);
					ps.setInt(4, lastLp);
					ps.setInt(5, lastOp);
					ps.setTimestamp(6, othrEarliestExetime);
					ps.executeUpdate();
					ps.close();
					LOG.trace(new StringBuffer("    3.2 For future revert, Copy EqtId=").append(eqtId)
							.append(" to IR=").append(othrEarliestIrId).append(" (NEXT EARLIEST IR) at Ipid=")
							.append(othrEarliestIpId).append(" time=").append(othrEarliestExetime)
							.append(" last_attr=").append(lastAttr));

				} else if (othrEarliestIrId <= 0 && isSharedEqt) {
					// for shared equipments that has the maximum exe time
					Action revertobj = null;
					if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(eqtCtrlType)) {
						revertobj = new TIDSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.TIP.equals(eqtCtrlType)) {
						revertobj = new TIPSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.CVMS.equals(eqtCtrlType)) {
						// ST 21/07/2010: add for EA
						revertobj = new CVMSDetail(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.RVMS.equals(eqtCtrlType)) {
						revertobj = new RVMSDetail(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.EVMS.equals(eqtCtrlType) || EquipmentType.AVMS.equals(eqtCtrlType)) {
						// add for EAC affects WVT
						revertobj = new FMSSign(eqtId, eqtCtrlType);
						// revertobj.setSysID("ST");
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(eqtCtrlType)) {
						revertobj = new TEDSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.TEP.equals(eqtCtrlType)) {
						revertobj = new TEPSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equals(eqtCtrlType) && !isFCTIR) {
						revertobj = new TMDSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(eqtCtrlType)) {
						revertobj = new TTDSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.TTP.equals(eqtCtrlType)) {
						revertobj = new TTPSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(eqtCtrlType)) {
						revertobj = new TSDSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.TSP.equals(eqtCtrlType)) {
						revertobj = new TSPSign(eqtId);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.LUS.equals(eqtCtrlType)) {
						revertobj = new LUSSign(eqtId);
						if (isFCTIR) {
							revertobj.setSysID("ST");
						}
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.AVMS.equals(eqtCtrlType) || EquipmentType.TMD.equals(eqtCtrlType)
							&& isFCTIR) {
						revertobj = new FMSSign(eqtId, eqtCtrlType);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (EquipmentType.NES.equals(eqtCtrlType) || EquipmentType.NLTS.equals(eqtCtrlType)) {
						revertobj = new FISSign(eqtId, eqtCtrlType);
						revertobj.setCommandListNoDelay(lastAttr);
					} else if (lastCl > 0) {
						revertobj = new CLLock(eqtId, lastCl, 65535, 0);
					} else if (lastSp > 0) {
						revertobj = new SPLock(eqtId, lastSp, 65535, 0);
					} else if (lastLp > 0) {
						revertobj = new LPLock(eqtId, lastLp, 0, 65535, 0);
					} else if (lastOp > 0) {
						revertobj = new OPLock(eqtId, lastOp, 65535, 0);
					} else {
						LOG.warn("Unknown eqt type stored in EQT_STATUS_BEF_IP, cannot revert");
					}

					if (revertobj != null) {
						vtrRevertEqtID.addElement(eqtId);
						revertobj.setDelay(0);
						revertobj.setRevertStatus(true);
						eqtListInIP.put(key, revertobj);
						LOG.debug(new StringBuffer("  Revert Eqt=").append(eqtId).append(" Attr=").append(lastAttr)
								.append(" for shared equipments that has maximum exe time."));
					}
				}
				count = 0;
				checkForRevert = false;
				othrEarliestIrId = TEMPpty.notAppIrId;
			}

			Action act;
			Enumeration en_CurIP = eqtListInIP.elements();
			while (en_CurIP.hasMoreElements()) {
				act = (Action) en_CurIP.nextElement();
				eqtId = act.getEqtSiteID();
				eqtCtrlType = act.getEqtCtrlType();
				sysid = act.getSysID();
				if (act.getCmdStatus() != null) {
					act.setCmdStatus(TEMPpty.ipCmdStatusDef);
				}

				// ST 21/07/2010: add EA
				if (sysid.equals("EMAS") || sysid.equals("EM") || sysid.equals("ST") || sysid.equals("EA")) {
					lastAttr = EquipmentStatus.getCurrentEqtStatusFromDB(dbconnect, eqtId, eqtCtrlType, sysid);
					ctrAllCmds++;
					if (act.getCommandListNoDelay().equals(lastAttr)) {
						ctrOD++;
						act.setCmdStatus(TEMPlan.getDuplicateCmdStatus());
					}
				} else if (sysid.equals("GL")) {
					ctrAllCmds++;
				}

				temPlan.addActionObj(act);
			}

			if (ctrOD == ctrAllCmds) {
				isAllCMDStatusOD = true;
			} else {
				// Sending IP to DEM
				isAllCMDStatusOD = false;
			}

		} catch (Exception sqle) {

			LOG.error("Error with assignCmdStatusForOverIR():" + sqle.getMessage(), sqle);
		}
		return isAllCMDStatusOD;
	}

	public static String getEMASDefaultEqtStatusFromDB(final DBConnect dbconnectLive, final String eqtId,
			final String eqtCtrType) {
		OracleResultSet resultS = null;
		String sqlQuery = "";
		String classID = "";
		String defMsgInDB = null;
		String formatObjMsg = "";
		String cmdListWithoutDelay = "";

		try {
			if (EquipmentType.LUS.equals(eqtCtrType)) {
				final LUSSign lussign = new LUSSign(eqtId);
				lussign.setPicCode(0);
				cmdListWithoutDelay = lussign.getCommandListNoDelay();
			} else {
				sqlQuery = String.valueOf(new StringBuffer(
						"SELECT DEFAULT_MSG FROM DBO.VMS_DEFAULT_MSG WHERE EQUIP_ID='").append(eqtId).append("'"));
				resultS = dbconnectLive.executeQuery(sqlQuery);

				try {
					while (resultS.next()) {
						defMsgInDB = resultS.getString("DEFAULT_MSG").trim();
					}

					if (resultS != null) {
						resultS.close();
					}
				} catch (final SQLException sqle) {
					LOG.warn("Default msg for eqt=" + eqtId + " not found in DBO.VMS_DEFAULT_MSG. "
							+ "Get from DBO.VMS_DEFAULT_MSG_BY_CLASS", sqle);
					defMsgInDB = null;
				}

				if (defMsgInDB == null) {
					if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(eqtCtrType)
							|| EquipmentType.TIP.equals(eqtCtrType)) {
						classID = "vms";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(eqtCtrType)) {
						classID = "ttd";
					} else if (EquipmentType.TTP.equals(eqtCtrType)) {
						classID = "ttp";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(eqtCtrType)) {
						classID = "asi";
					} else if (EquipmentType.TSP.equals(eqtCtrType)) {
						classID = "tsp";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equals(eqtCtrType)) {
						classID = "tmd";
					} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(eqtCtrType)) {
						classID = "ted";
					} else if (EquipmentType.TEP.equals(eqtCtrType)) {
						classID = "tep";
					}

					sqlQuery = new StringBuffer("SELECT DEFAULT_MSG FROM DBO.VMS_DEFAULT_MSG_BY_CLASS ")
							.append(" WHERE CLASS_ID='").append(classID).append("'").toString();
					resultS = dbconnectLive.executeQuery(sqlQuery);
					while (resultS.next()) {
						defMsgInDB = resultS.getString("DEFAULT_MSG").trim();
					}

					if (resultS != null) {
						resultS.close();
					}
				}

				final StringTokenizer tok = new StringTokenizer(defMsgInDB, ",");
				if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(eqtCtrType)) {
					final TIDSign tidsign = new TIDSign(eqtId);
					if (tok.countTokens() >= 3) {
						tidsign.setPicCode(Integer.parseInt(tok.nextToken()));
						tidsign.setFlashCode(Integer.parseInt(tok.nextToken()));

						while (tok.hasMoreTokens()) {
							formatObjMsg = String.valueOf(new StringBuffer(formatObjMsg).append(tok.nextToken())
									.append(","));
						}
						tidsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
					}

					cmdListWithoutDelay = tidsign.getCommandListNoDelay();
				} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(eqtCtrType)) {
					final TEDSign tedsign = new TEDSign(eqtId);
					if (tok.countTokens() >= 1) {
						while (tok.hasMoreTokens()) {
							formatObjMsg = String.valueOf(new StringBuffer(formatObjMsg).append(tok.nextToken())
									.append(","));
						}
						tedsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
					}

					cmdListWithoutDelay = tedsign.getCommandListNoDelay();
				} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equals(eqtCtrType)) {
					final TMDSign tmdsign = new TMDSign(eqtId);
					if (tok.countTokens() >= 3) {
						tmdsign.setPicCode(Integer.parseInt(tok.nextToken()));
						tmdsign.setFlashCode(Integer.parseInt(tok.nextToken()));

						while (tok.hasMoreTokens()) {
							formatObjMsg = String.valueOf(new StringBuffer(formatObjMsg).append(tok.nextToken())
									.append(","));
						}
						tmdsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
					}

					cmdListWithoutDelay = tmdsign.getCommandListNoDelay();
				} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(eqtCtrType)) {
					final TTDSign ttdsign = new TTDSign(eqtId);
					if (tok.countTokens() >= 2) {
						ttdsign.setFlashCode(Integer.parseInt(tok.nextToken()));

						while (tok.hasMoreTokens()) {
							formatObjMsg = String.valueOf(new StringBuffer(formatObjMsg).append(tok.nextToken())
									.append(","));
						}
						ttdsign.setMsg(formatObjMsg.substring(0, formatObjMsg.length() - 1));
					}

					cmdListWithoutDelay = ttdsign.getCommandListNoDelay();
				} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(eqtCtrType)) {
					final TSDSign tsdsign = new TSDSign(eqtId);

					if (tok.countTokens() >= 2) {
						tsdsign.setPicCode(Integer.parseInt(tok.nextToken()));
						tsdsign.setFlashCode(Integer.parseInt(tok.nextToken()));
					}

					cmdListWithoutDelay = tsdsign.getCommandListNoDelay();
				} else if (EquipmentType.TIP.equals(eqtCtrType) || EquipmentType.TTP.equals(eqtCtrType)
						|| EquipmentType.TSP.equals(eqtCtrType) || EquipmentType.TEP.equals(eqtCtrType)) {

					FullGraphicSign fullgraphicSign = null;
					if (EquipmentType.TIP.equals(eqtCtrType)) {
						fullgraphicSign = new TIPSign(eqtId);
					} else if (EquipmentType.TTP.equals(eqtCtrType)) {
						fullgraphicSign = new TTPSign(eqtId);
					} else if (EquipmentType.TSP.equals(eqtCtrType)) {
						fullgraphicSign = new TSPSign(eqtId);
					} else if (EquipmentType.TEP.equals(eqtCtrType)) {
						fullgraphicSign = new TEPSign(eqtId);
					}

					if (tok.countTokens() >= 8) {
						fullgraphicSign.setDisplayMode(tok.nextToken());
						fullgraphicSign.setToggleMode(tok.nextToken());
						fullgraphicSign.setTemplateId(tok.nextToken());

						int index = 0;
						final String picCodes = StringUtil.defaultStringValue(tok.nextToken());
						StringTokenizer st = new StringTokenizer(picCodes, Action.SPLIT_DELIMETER);
						while (st.hasMoreTokens()) {
							switch (index) {
								case 1:
									fullgraphicSign.setPicCode(StringUtil.defaultStringValue(st.nextToken()));
								break;
								case 2:
									fullgraphicSign.setPicCode2(StringUtil.defaultStringValue(st.nextToken()));
								break;
								case 3:
									fullgraphicSign.setPicCode3(StringUtil.defaultStringValue(st.nextToken()));
								break;
								case 4:
									fullgraphicSign.setPicCode4(StringUtil.defaultStringValue(st.nextToken()));
								break;
								case 5:
									fullgraphicSign.setPicCode5(StringUtil.defaultStringValue(st.nextToken()));
								break;
							}
							index++;
						}

						fullgraphicSign.setFlashCode(StringUtil.defaultIntValue(tok.nextToken()));
						fullgraphicSign.setColorCodes(StringUtil.defaultStringValue(tok.nextToken()));
						fullgraphicSign.setMsg(StringUtil.defaultStringValue(tok.nextToken()));
					}
					cmdListWithoutDelay = fullgraphicSign.getCommandListNoDelay();
				} else {
					LOG.error("Undefined EMAS type=" + eqtCtrType
							+ ", please amend codes for getEMASDefaultEqtStatusFromDB()");
				}
			}
		} catch (final Exception e) {
			LOG.error("Error getEMASDefaultEqtStatusFromDB(): " + e.getMessage(), e);
		} finally {
			try {
				if (resultS != null) {
					resultS.close();
				}
			} catch (final Exception e) {
				LOG.error("Error getEMASCurrentEqtStatusFromDB(): " + e.getMessage(), e);
			}
		}
		LOG.debug("getEMASDefaultEqtStatusFromDB(): EqtId=" + eqtId + ", Unformatted DefaultMsg=" + defMsgInDB
				+ ", Formatted DefaultMsg=" + cmdListWithoutDelay);
		return cmdListWithoutDelay;
	}

	private static String getEEMessageFrAttributes(String attr1, String attr2, String attr3, String attr4,
			String attr5, String attr6) {

		StringBuffer sb = new StringBuffer();
		String[] array1 = new String[0];
		String[] array2 = new String[0];
		String[] array3 = new String[0];
		String[] array4 = new String[0];
		String[] array5 = new String[0];
		String[] array6 = new String[0];

		if (attr1 != null) {
			array1 = attr1.trim().split(PAGE_DELIMITER, -1);
		}
		if (attr2 != null) {
			array2 = attr2.trim().split(PAGE_DELIMITER, -1);
		}
		if (attr3 != null) {
			array3 = attr3.trim().split(PAGE_DELIMITER, -1);
		}
		if (attr4 != null) {
			array4 = attr4.trim().split(PAGE_DELIMITER, -1);
		}
		if (attr5 != null) {
			array5 = attr5.trim().split(PAGE_DELIMITER, -1);
		}
		if (attr6 != null) {
			array6 = attr6.trim().split(PAGE_DELIMITER, -1);
		}

		int totalPage = Math.max(
				array1.length,
				Math.max(array2.length,
						Math.max(array3.length, Math.max(array4.length, Math.max(array5.length, array6.length)))));

		for (int i = 0; i < totalPage; i++) {
			if (i > 0 && sb.toString().trim().length() > 0) {
				sb.append(TEMPpty.msgPageDelimiter);
			}

			if (array1.length > i) {
				sb.append(array1[i]);
			}

			if (array2.length > i) {
				if (sb.toString().trim().length() > 0) {
					sb.append(TEMPpty.msgLineDelimiter);
				}
				sb.append(array2[i]);
			}

			if (array3.length > i) {
				if (sb.toString().trim().length() > 0) {
					sb.append(TEMPpty.msgLineDelimiter);
				}
				sb.append(array3[i]);
			}

			if (array4.length > i) {
				if (sb.toString().trim().length() > 0) {
					sb.append(TEMPpty.msgLineDelimiter);
				}
				sb.append(array4[i]);
			}

			if (array5.length > i) {
				if (sb.toString().trim().length() > 0) {
					sb.append(TEMPpty.msgLineDelimiter);
				}
				sb.append(array5[i]);
			}

			if (array6.length > i) {
				if (sb.toString().trim().length() > 0) {
					sb.append(TEMPpty.msgLineDelimiter);
				}
				sb.append(array6[i]);
			}
		}

		return sb.toString();
	}
}
