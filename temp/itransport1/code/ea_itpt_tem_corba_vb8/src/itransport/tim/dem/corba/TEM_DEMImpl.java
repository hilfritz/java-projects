package itransport.tim.dem.corba;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import oracle.jdbc.OraclePreparedStatement;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.CharacterSet;
import oracle.sql.NUMBER;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;
import oracle.sql.TIMESTAMP;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.COMM_FAILURE;
import org.omg.CORBA.SystemException;

import itransport.structAIDTrafficAlert;
import itransport.structIPCmd;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMEngine;
import itransport.tem.utils.TEMPpty;

public class TEM_DEMImpl extends TEM_DEMPOA {

	private static final Log LOG = LogFactory.getLog(TEM_DEMImpl.class);

	public TEM_DEMImpl() {
	}

	public boolean ID_AID_Traffic_Alert(structAIDTrafficAlert alert_list[]) {
		try {
			LOG.debug("Received from TEM: ID_AID_Traffic_Alert(), ready to send traffic alert to OIE");
			displayTrafficAlert(alert_list);
		} catch (COMM_FAILURE cf) {
			LOG.debug("Com failure in ID_AID_Traffic_Alert(), cannot receive Traffic Alert");
			System.err.println(cf.getMessage());
		} catch (SystemException se) {
			LOG.debug("System exception in ID_AID_Traffic_Alert(), cannot receive Traffic Alert");
			System.err.println(se.getMessage());
		} catch (Exception e) {
			LOG.debug("Unexpected exception in ID_AID_Traffic_Alert(), cannot receive Traffic Alert");
			System.err.println(e.getMessage());
		}
		return true;
	}

	public boolean ID_IP(int irId, int ipId, long genDate, structIPCmd ipList[], int glideRelatedIPFlag) {
		try {
			LOG.debug("Received from TEM: ID_IP(), ready to send IP to OIE...");
			displayTEMPlan(irId, ipId, ipList);
			insertProposedIPToHistDB(irId, ipId, genDate, ipList);
		} catch (COMM_FAILURE cf) {
			LOG.debug("Com failure in ID_IP(), cannot receive Inference Plan");
			System.err.println(cf.getMessage());
		} catch (SystemException se) {
			LOG.debug("System exception in ID_IP(), cannot receive Inference Plan");
			System.err.println(se.getMessage());
		} catch (Exception e) {
			LOG.debug("Unexpected exception in ID_IP(), cannot receive Inference Plan");
			System.err.println(e.getMessage());
		}
		return true;
	}

	public boolean ID_AID_Status(boolean ewayFlag, int status) {
		try {
			String modeltype = "";
			StringBuffer strBuff = new StringBuffer();

			if (ewayFlag)
				modeltype = "EAID";
			else
				modeltype = "AAID";
			if (status == 0) {
				strBuff.append("Received from TEM: ID_AID_Status(): ");
				strBuff.append(modeltype);
				strBuff.append(" STATUS_ON");
				LOG.debug(String.valueOf(strBuff));
			} else if (status == 1) {
				strBuff.append("Received from TEM: ID_AID_Status(): ");
				strBuff.append(modeltype);
				strBuff.append(" STATUS_OFF");
				LOG.debug(String.valueOf(strBuff));
			} else {
				strBuff.append("Received from TEM: ID_AID_Status(): ");
				strBuff.append(modeltype);
				strBuff.append(" AID_AUTO_FALSE");
				LOG.debug(String.valueOf(strBuff));
			}
		} catch (COMM_FAILURE cf) {
			LOG.debug("Com failure in ID_AID_Status(), cannot receive AID Status");
			System.err.println(cf.getMessage());

		} catch (SystemException se) {
			LOG.debug("System exception in ID_AID_Status(), cannot receive AID Status");
			System.err.println(se.getMessage());
		} catch (Exception e) {
			LOG.debug("Unexpected exception in ID_AID_Status(), cannot receive AID Status");
			System.err.println(e.getMessage());
		}
		return true;
	}

	public static void displayTEMPlan(int IRID, int IPID, structIPCmd planArray[]) {
		StringBuffer strBuff = new StringBuffer();
		LOG.debug("******************************* Action Plan *******************************");

		strBuff.append("IR ID=");
		strBuff.append(IRID);
		strBuff.append("  IP ID=");
		strBuff.append(IPID);

		if (IPID == TEMEngine.getStatusNoUpdate()) {
			strBuff.append("  No Updated IP");
		} else if (IPID == TEMEngine.getStatusNoPlan()) {
			strBuff.append("  No IP Available");
		} else if (IPID == TEMEngine.getStatusUndefined()) {
			strBuff.append("  Undefined within KB");
		} else if (IPID == TEMEngine.getStatusWrongRequest()) {
			strBuff.append("  Wrong IR Request");
		}

		for (int i = 0; i < planArray.length; i++) {
			strBuff.append("    ");
			strBuff.append(planArray[i].cmd_id);
			strBuff.append(" : ");
			strBuff.append(planArray[i].sys_id);
			strBuff.append(" : ");
			strBuff.append(planArray[i].eqt_ctrl_type);
			strBuff.append(" : ");
			strBuff.append(planArray[i].eqt_site_id);
			strBuff.append(" : ");
			strBuff.append(planArray[i].cmd_parameter_list);
			strBuff.append(" : ");
			strBuff.append(planArray[i].cmd_status);
			strBuff.append(" : ");
			strBuff.append(planArray[i].ack);

			LOG.debug("TEM_DEMImpl Plan = " + String.valueOf(strBuff));
		}

		LOG.debug("**************************************************************");
	}

	private void insertProposedIPToHistDB(int irId, int ipId, long genDate, structIPCmd ipList[]) throws Exception {
		String sqlcount = "";
		String sqlPrepared = "";
		OraclePreparedStatement ps = null;
		CharacterSet characterSet = CharacterSet.make(1);
		Connection conn = null;
		int columnCount = 0;
		DBConnect dbconnectHist = null;

		try {
			LOG.trace("insertProposedIPToHistDB(): Establish Hist Connection");

			dbconnectHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);

			// Build the DELETE statement string
			StringBuffer strBuff = new StringBuffer("DELETE FROM DBO.HIST_TEM_PLAN WHERE IR_ID=");
			strBuff.append(irId);
			strBuff.append(" AND IP_ID=");
			strBuff.append(ipId);
			// Delete the previous stored plan from Hist table
			sqlPrepared = String.valueOf(strBuff);

			dbconnectHist.executeUpdate(sqlPrepared);

			strBuff = new StringBuffer(
					"INSERT INTO DBO.HIST_TEM_PLAN ( GEN_DATE, CONFIDENCE_INDEX, TEM_PLAN, IR_ID, IP_ID) VALUES(? ,? ,? ,? ,? )");
			sqlPrepared = String.valueOf(strBuff);

			LOG.debug(new StringBuffer("Simulate DEM: Insert to DBO.HIST_TEM_PLAN irId=").append(irId).append(" ipid=")
					.append(ipId));

			conn = dbconnectHist.getConnection();

			ps = (OraclePreparedStatement) conn.prepareStatement(sqlPrepared);

			ps.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(genDate)));
			ps.setNUMBER(++columnCount, new NUMBER(1.0D));

			Object actionObjArray[] = new Object[ipList.length];

			for (int i = 0; i < ipList.length; i++) {
				Object actionAttribs[] = new Object[5];
				actionAttribs[0] = String.valueOf(ipList[i].cmd_id);
				actionAttribs[1] = ipList[i].sys_id;
				actionAttribs[2] = ipList[i].eqt_ctrl_type;
				actionAttribs[3] = ipList[i].eqt_site_id;
				actionAttribs[4] = ipList[i].cmd_parameter_list;
				StructDescriptor sd = StructDescriptor.createDescriptor("DBO.PLAN_OBJ", conn);
				STRUCT actionStruct = new STRUCT(sd, conn, actionAttribs);
				actionObjArray[i] = actionStruct;
			}

			ARRAY actionARRAY = null;
			ArrayDescriptor actionDescriptor = ArrayDescriptor.createDescriptor("DBO.PLAN_TBL", conn);
			actionARRAY = new ARRAY(actionDescriptor, conn, ((java.lang.Object) (actionObjArray)));
			ps.setARRAY(++columnCount, actionARRAY);
			ps.setNUMBER(++columnCount, new NUMBER(irId));
			ps.setNUMBER(++columnCount, new NUMBER(ipId));
			ps.execute();
			ps.close();

		} catch (SQLException sqle) {
			throw new Exception("Error connecting to database:" + sqle.getMessage());
		} finally {
			if (dbconnectHist != null) {
				dbconnectHist.dbClose();
			}
			dbconnectHist = null;
		}
	}

	public static void displayTrafficAlert(structAIDTrafficAlert AIDAlertList[]) {
		StringBuffer strBuff = new StringBuffer();
		LOG.debug("******************************* AID Traffic Alerts *******************************");
		for (int i = 0; i < AIDAlertList.length; i++) {
			strBuff.append("SegID=");
			strBuff.append(AIDAlertList[i].aid_segment_id);
			strBuff.append("  Time=");
			strBuff.append(AIDAlertList[i].det_time);
			strBuff.append("  Duration=");
			strBuff.append(AIDAlertList[i].duration);
			strBuff.append("  Road=");
			strBuff.append(AIDAlertList[i].road_name);
			strBuff.append("  Direction=");
			strBuff.append(AIDAlertList[i].eway_dir);
			strBuff.append("  EwayFlag=");
			strBuff.append(AIDAlertList[i].eway_flag);
			strBuff.append("  StartKm=");
			strBuff.append(AIDAlertList[i].start_km);
			strBuff.append("  EndKm=");
			strBuff.append(AIDAlertList[i].end_km);
			strBuff.append("  StartPt=");
			strBuff.append(AIDAlertList[i].start_point);
			strBuff.append("  EndPt=");
			strBuff.append(AIDAlertList[i].end_point);
			LOG.debug("Traffic Alert " + String.valueOf(strBuff));
		}

		LOG.debug("**************************************************************");
	}

}