package itransport.tem.ruleengine.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.TEMPlan;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.emas.TEPSign;
import itransport.tem.common.emas.TIDSign;
import itransport.tem.common.emas.TIPSign;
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
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.emas.TMDSignDetail;
import itransport.tem.ruleengine.emasarterial.CVMSDetail;
import itransport.tem.ruleengine.emasarterial.RVMSDetail;
import itransport.tem.utils.TEMPpty;

public class Plan {
	private static final Log LOG = LogFactory.getLog(Plan.class);
	private static String dbLink = "@opelink1";

	public static synchronized void revertIP(final TEMPlan newPlan, final Vector vtrRevertEqtID) {
		dbLink = TEMPpty.dbLink;

		OracleResultSet resultSet = null;
		OracleResultSet rs1 = null;
		String sqlQuery = "";
		PreparedStatement pstmt = null;
		String eqtId = null;
		String eqtCtrlType = null;
		String sysId = null;
		int relStatus = 7;
		Vector vLiveSubIRRemain = new Vector();
		Vector vRelatedIRID = new Vector();
		String curAndRelatedIRID = "";
		int currIrId = newPlan.getIRID();
		String lastAttr = null;
		int lastCl = 0;
		int lastSp = 0;
		int lastLp = 0;
		int lastOp = 0;
		Timestamp earliestExeTime = null;

		boolean useOthrCmd = false;
		int othrLatestIrId = 0;
		int othrLatestIpId = 0;

		String othrLastAttr = null;

		DBConnect dbconnectLive = null;
		DBConnect dbconnectHist = null;

		boolean isRevertSucess = true;

		try {
			LOG.debug("==== RevertIP() =====");
			dbconnectLive = establishLiveConnection();
			dbconnectHist = establishHistConnection();
			TEMEvent oldevent = TEMEngine.getIRFromLiveTable(newPlan.getIRID());
			if (oldevent != null) {
				relStatus = TEMEngine.detIRRelationAndStatus(oldevent, vLiveSubIRRemain);
			}

			curAndRelatedIRID = String.valueOf(currIrId).concat(",");
			// if status not "SUB_LIVE_MAIN_OVER" and not "SUB_OVER_MAIN_OVER"
			if (relStatus != 6 && relStatus != 4) {
				for (int m = 0; m < vLiveSubIRRemain.size(); m++) {
					TEMEvent subIr = (TEMEvent) vLiveSubIRRemain.elementAt(m);
					String subIrid = String.valueOf(subIr.getIrId());
					if (!vRelatedIRID.contains(subIrid)) {
						vRelatedIRID.addElement(subIrid);
						curAndRelatedIRID = curAndRelatedIRID + String.valueOf(subIrid) + ",";
					}
				}
			}

			// if status is "SUB_OVER_MAIN_LIVE" or "SUB_LIVE_MAIN_LIVE"
			if (relStatus == 3 || relStatus == 5) {
				final String mainIRID = String.valueOf(oldevent.getLinkIRID());
				if (!vRelatedIRID.contains(mainIRID)) {
					vRelatedIRID.addElement(mainIRID);
					curAndRelatedIRID = curAndRelatedIRID + String.valueOf(mainIRID) + ",";
				}
			}

			curAndRelatedIRID = curAndRelatedIRID.substring(0, curAndRelatedIRID.length() - 1);
			// curAndRelatedIRID = curAndRelatedIRID.substring(0);
			
			//when OIE to TEM link is down, scenario that ir is over,  
			//there can be data might not consistent in between of ir table and eqt_status_bef_ip table
			if (relStatus == 1 || relStatus == 4 || relStatus == 8 || relStatus == 3) {				
				EquipmentStatus.removeNolongerLiveIR(dbconnectLive);				
			}

			final Hashtable new_eqt_list = newPlan.getAllEqtFromIP();

			// get the affct eqt list from eqt_status_bef_ip and historical plan (HIST_ACTIVATED_IP)
			sqlQuery = getAffectedEqtMinTimeQuery(curAndRelatedIRID);
			LOG.debug("++++ getAffectedEqtMinTimeQuery = " + sqlQuery);

			for (resultSet = dbconnectHist.executeQuery(sqlQuery); resultSet.next();) {
				try{
					eqtId = resultSet.getString("EQUIP_ID");
					eqtCtrlType = resultSet.getString("EQT_CTRL_TYPE");
					// check if this eqt is shared between this IR and other IRs, or not.
					if (!new_eqt_list.containsKey(String.valueOf(new StringBuffer(eqtId).append("|").append(eqtCtrlType)))) {
						try {
							earliestExeTime = resultSet.getTimestamp("EXECUTE_TIME");
							lastAttr = resultSet.getString("LAST_ATTR_VALUE");
							lastCl = resultSet.getInt("LAST_CL");
							lastSp = resultSet.getInt("LAST_SP");
							lastLp = resultSet.getInt("LAST_LP");
							lastOp = resultSet.getInt("LAST_OP");
							sysId = resultSet.getString("SYS_ID");
						} catch (Exception e) {
							LOG.warn(new StringBuffer("Attributes for eqt=").append(eqtId).append(" not found in ")
									.append("DBO.EQT_STATUS_BEF_IP").append(". Using Default instead"));
							DBConnect dbConnLive2 = establishLiveConnection();
	
							// ST 21/07/2010: add EA
	
							if (sysId.equals("EMAS") || sysId.equals("EM") || sysId.equals("ST") || sysId.equals("EA")) {
								LOG.trace("sysId= " + sysId);
	
								if (sysId.equals("EA")) {
									lastAttr = EquipmentStatus.getDefaultEqtStatusFromDB(dbConnLive2, eqtId, eqtCtrlType);
								} else if (sysId.equals("EMAS") || sysId.equals("EM") || sysId.equals("ST")) {
									lastAttr = EquipmentStatus.getDefaultEqtStatusFromDB(dbConnLive2, eqtId, eqtCtrlType);
								} else if (sysId.equals("GL")) {
									lastAttr = " ";
								}
	
								endLiveConnection(dbConnLive2);
							}
						}
	
						// max exe time of eqt with eqtId whose IR is not currIR and it's not
						sqlQuery = getAffectedEqtMaxTimeQuery(curAndRelatedIRID, eqtId);
						LOG.debug("++++ getAffectedEqtMaxTimeQuery = " + sqlQuery);
	
						pstmt = dbconnectLive.getConnection().prepareStatement(sqlQuery);
						pstmt.setTimestamp(1, earliestExeTime);
						for (rs1 = dbconnectLive.executeQueryPStmt(pstmt); rs1.next();) {
							try {
								othrLastAttr = rs1.getString("LAST_ATTR_VALUE").trim();
								othrLatestIrId = rs1.getInt("IR_ID");
								othrLatestIpId = rs1.getInt("IP_ID");
								useOthrCmd = true;
								LOG.debug(new StringBuffer("Found EqtId=").append(eqtId).append(" in ")
										.append("DBO.EQT_STATUS_BEF_IP").append(" for IRID=").append(othrLatestIrId)
										.append(" (LATEST Unrelated IRs). IPID=").append(othrLatestIpId)
										.append(", last_attr=").append(othrLastAttr).append(" for revert."));
							} catch (Exception e) {
								useOthrCmd = false;
								LOG.warn(new StringBuffer("Attributes for ").append(eqtId).append(" not found in ")
										.append("DBO.EQT_STATUS_BEF_IP")
										.append(" from unrelated IRs. Using Current IR's msg for revert"));
							}
						}
	
						if (useOthrCmd) {
							if (relStatus == 1 || relStatus == 4 || relStatus == 3) {
								// with link IR or sub IRs (sub IR is term used for EA/junction IRs; for eg. when junction
								// IR is created, the main IR's display_IR_ID = null. Since it's a junction, the roads
								// associated with the junction will be raised as sub IR with display_IR_ID linked to main
								// IR
								sqlQuery = getOtherCmdQuery(curAndRelatedIRID, eqtId);
								LOG.debug("++++ getOtherCmdQuery = " + sqlQuery);
							} else { // includes single_over (8)
								sqlQuery = getOtherLatestCmdQuery(othrLatestIrId, othrLatestIpId, eqtId);
								LOG.debug("++++ getOtherLatestCmdQuery = " + sqlQuery);
							}
	
							for (rs1 = dbconnectHist.executeQuery(sqlQuery); rs1.next();) {
								try {
									String cmdList = rs1.getString("CMD_LIST");
									LOG.debug("[CMD for " + eqtId + "]: " + cmdList);
	
									// ST 21/07/2010: add EA
									if (sysId.equals("EMAS") || sysId.equals("EM") || sysId.equals("ST")
											|| sysId.equals("EA")) {
										lastAttr = cmdList;
									} else {
										StringTokenizer tok = new StringTokenizer(cmdList, "|");
										if (eqtCtrlType.equals("CL")) {
											lastCl = Integer.parseInt(tok.nextToken());
										} else if (eqtCtrlType.equals("SP")) {
											lastSp = Integer.parseInt(tok.nextToken());
										} else if (eqtCtrlType.equals("LP")) {
											lastLp = Integer.parseInt(tok.nextToken());
										} else if (eqtCtrlType.equals("OP")) {
											lastOp = Integer.parseInt(tok.nextToken());
										}
									}
	
									LOG.debug(new StringBuffer(" Found EqtId=").append(eqtId).append(" in ")
											.append("DBO.HIST_ACTIVATED_IP").append(" for IRID=").append(othrLatestIrId)
											.append(" (LATEST unrelated IRs). IPID=").append(othrLatestIpId)
											.append(", cmdList=").append(cmdList));
								} catch (Exception e) {
									LOG.error("Error in getting other IR activated plan: " + e.getMessage(), e);
								}
							}
						}
						// end of processing for shared equipments
	
						isRevertSucess = true;
						LOG.debug("Last attr for equipment ".concat(eqtId).concat("(").concat(eqtCtrlType).concat(") is ")
								.concat(lastAttr==null?"":lastAttr));
	
						if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(eqtCtrlType) && lastAttr.length() > 0) {
							final TIDSign tid = new TIDSign(eqtId);
							tid.setCommandListNoDelay(lastAttr);
							tid.setDelay(0);
							tid.setRevertStatus(true);
	
							newPlan.addTIDSign(tid);
						} else if (EquipmentType.TIP.equals(eqtCtrlType) && lastAttr.length() > 0) {
							final TIPSign tip = new TIPSign(eqtId);
							tip.setCommandListNoDelay(lastAttr);
							tip.setDelay(0);
							tip.setRevertStatus(true);
	
							newPlan.addTIDSign(tip);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(eqtCtrlType)
								&& lastAttr.length() > 0) {
							final TSDSign tsd = new TSDSign(eqtId);
							tsd.setCommandListNoDelay(lastAttr);
							tsd.setDelay(0);
							tsd.setRevertStatus(true);
	
							newPlan.addTSDSign(tsd);
						} else if (EquipmentType.TSP.equals(eqtCtrlType) && lastAttr.length() > 0) {
							final TSPSign tsp = new TSPSign(eqtId);
							tsp.setCommandListNoDelay(lastAttr);
							tsp.setDelay(0);
							tsp.setRevertStatus(true);
	
							newPlan.addTSDSign(tsp);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(eqtCtrlType)
								&& lastAttr.length() > 0) {
							final TTDSign ttd = new TTDSign(eqtId);
							ttd.setCommandListNoDelay(lastAttr);
							ttd.setDelay(0);
							ttd.setRevertStatus(true);
	
							newPlan.addTTDSign(ttd);
						} else if (EquipmentType.TTP.equals(eqtCtrlType) && lastAttr.length() > 0) {
							final TTPSign ttp = new TTPSign(eqtId);
							ttp.setCommandListNoDelay(lastAttr);
							ttp.setDelay(0);
							ttp.setRevertStatus(true);
	
							newPlan.addTTDSign(ttp);
						} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(eqtCtrlType)
								&& lastAttr.length() > 0) {
							final TEDSign ted = new TEDSign(eqtId);
							ted.setCommandListNoDelay(lastAttr);
							ted.setDelay(0);
							ted.setRevertStatus(true);
	
							newPlan.addTEDSign(ted);
						} else if (EquipmentType.TEP.equals(eqtCtrlType) && lastAttr.length() > 0) {
							final TEPSign tep = new TEPSign(eqtId);
							tep.setCommandListNoDelay(lastAttr);
							tep.setDelay(0);
							tep.setRevertStatus(true);
	
							newPlan.addTEDSign(tep);
						} else if (EquipmentType.TMD.equals(eqtCtrlType) && (sysId.equals("EMAS") || sysId.equals("EM"))
								&& lastAttr.length() > 0) {
							final TMDSignDetail tmd = new TMDSignDetail(eqtId);
							tmd.setCommandListNoDelay(lastAttr);
							tmd.setDelay(0);
							tmd.setRevertStatus(true);
	
							newPlan.addTMDSign(tmd);
						} else if ((EquipmentType.AVMS.equals(eqtCtrlType) || EquipmentType.EVMS.equals(eqtCtrlType) || EquipmentType.TMD.equals(eqtCtrlType))
								&& sysId.equals("ST") && lastAttr.length() > 0) {
							final FMSSign fms = new FMSSign(eqtId, eqtCtrlType);
							fms.setCommandListNoDelay(lastAttr);
							fms.setDelay(0);
							fms.setRevertStatus(true);
	
							newPlan.addFMSSign(fms);
						} else if ((EquipmentType.NES.equals(eqtCtrlType) || EquipmentType.NLTS.equals(eqtCtrlType))
								&& lastAttr.length() > 0) {
							final FISSign fis = new FISSign(eqtId, eqtCtrlType);
							fis.setCommandListNoDelay(lastAttr);
							fis.setDelay(0);
							fis.setRevertStatus(true);
	
							newPlan.addFISSign(fis);
						} else if (EquipmentType.LUS.equals(eqtCtrlType) && lastAttr.length() > 0) {
							final LUSSign lus = new LUSSign(eqtId, sysId);
							lus.setCommandListNoDelay(lastAttr);
							lus.setDelay(0);
							lus.setRevertStatus(true);
	
							newPlan.addLUSSign(lus);
						} else if (EquipmentType.CL.equals(eqtCtrlType)) {
							final CLLock clLock = new CLLock(eqtId, lastCl, 65535, 0);
							clLock.setRevertStatus(true);
	
							newPlan.addCLLock(clLock);
						} else if (EquipmentType.SP.equals(eqtCtrlType)) {
							final SPLock spLock = new SPLock(eqtId, lastSp, 65535, 0);
							spLock.setRevertStatus(true);
	
							newPlan.addSPLock(spLock);
						} else if (EquipmentType.LP.equals(eqtCtrlType)) {
							final LPLock lpLock = new LPLock(eqtId, lastLp, 0, 65535, 0);
							lpLock.setRevertStatus(true);
	
							newPlan.addLPLock(lpLock);
						} else if (EquipmentType.OP.equals(eqtCtrlType)) {
							final OPLock opLock = new OPLock(eqtId, lastOp, 65535, 0);
							opLock.setRevertStatus(true);
	
							newPlan.addOPLock(opLock);
						} else if (EquipmentType.RVMS.equals(eqtCtrlType)) {
							// ST 21/07/2010: add RVMS for EA
							final RVMSDetail rvms = new RVMSDetail(eqtId);
							rvms.setCommandListNoDelay(lastAttr);
							rvms.setDelay(0);
							rvms.setRevertStatus(true);
	
							newPlan.addAVMSSign(rvms);
						} else if (EquipmentType.CVMS.equals(eqtCtrlType)) {
							// ST 21/07/2010: add CVMS for EA
							final CVMSDetail cvms = new CVMSDetail(eqtId);
							cvms.setCommandListNoDelay(lastAttr);
							cvms.setDelay(0);
							cvms.setRevertStatus(true);
	
							newPlan.addAVMSSign(cvms);
						}
	
						// YL 24/11/2011: for EAC affects WVT
						// else if (eqtCtrlType.equals("EVMS")||eqtCtrlType.equals("AVMS")) {
						// final FMSSign fms = new FMSSign(eqtId, eqtCtrlType);
						// fms.setCommandListNoDelay(lastAttr);
						// fms.setDelay(0);
						// fms.setRevertStatus(true);
						// newPlan.addFMSSign(fms);
						// }
	
						else {
							isRevertSucess = false;
							LOG.debug(new StringBuffer("   5 Unknown revert logic for eqt id=").append(eqtId)
									.append(" type=").append(eqtCtrlType));
						}
	
						if (isRevertSucess) {
							vtrRevertEqtID.addElement(eqtId);
							LOG.debug(new StringBuffer("Need Reverted EqtId=").append(eqtId).append(" revertmsg=")
									.append(lastAttr));
						}
					}
					// reset variables for next use
					useOthrCmd = false;
	
					earliestExeTime = null;
					othrLatestIrId = TEMPpty.notAppIrId;
					othrLatestIpId = TEMPpty.notAppIrId;
				}catch(Exception ex){
					LOG.error("Error when preparing the revert plan for "+eqtId+"["+eqtCtrlType+"]::", ex);
				}
			}
			// end of for loop

			if (relStatus == 1 || relStatus == 4 || relStatus == 8 || relStatus == 3) {
				// Revert to default msg
				// EquipmentStatus.assignCmdStatusForOverIRDefault(dbconnectLive, newPlan, vtrRevertEqtID, relStatus);			
				LOG.debug("Assign cmd status for over IR");
				EquipmentStatus.assignCmdStatusForOverIR(dbconnectLive, newPlan, vtrRevertEqtID, relStatus);
			} else {
				LOG.debug("Assign cmd status for non-over IR");
				TEMEngine.assignCmdStatus(dbconnectLive, newPlan, vtrRevertEqtID);
			}
			LOG.debug(" End revertIP() ");
		} catch (Exception e) {
			LOG.error("Error with revertIP():" + e.getMessage(), e);
		} finally {
			try {
				if (rs1 != null) {
					rs1.close();
				}
				if (resultSet != null) {
					resultSet.close();
				}
				if (pstmt != null) {
					pstmt.close();
				}

				endLiveConnection(dbconnectLive);
				endHistConnection(dbconnectHist);
				dbconnectLive = null;
				dbconnectHist = null;
				// endHistConnection(dbconnectHist1);
			} catch (SQLException fe) {
				LOG.error("Error with End DB Connection at revertIP(): " + fe.getMessage(), fe);

			}
		}
	}

	private static DBConnect establishHistConnection() throws SQLException {
		DBConnect dbconnectHist = null;
		try {
			LOG.trace("establishHistConnection");
			dbconnectHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);
		} catch (SQLException e) {

			LOG.error("Exception in establishing connection to Hist database", e);
			throw e;
		}
		return dbconnectHist;
	}

	private static void endHistConnection(DBConnect dbconnectHist) throws SQLException {
		try {
			if (dbconnectHist != null)
				dbconnectHist.dbClose();
		} catch (SQLException e) {
			LOG.error("Exception in ending connection to Hist database", e);
			throw e;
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
		} catch (SQLException exc) {
			LOG.error("Exception in ending connection to live database", exc);
			throw exc;
		}
	}

	private static String getAffectedEqtMaxTimeQuery(final String irIds, final String eqtId) {

		StringBuffer strBuf = new StringBuffer(" SELECT tab1.ir_id, tab1.ip_id, tab1.equip_id, tab1.last_attr_value,");
		strBuf.append("tab1.last_cl,tab1.last_sp,tab1.last_lp,tab1.last_op ");
		strBuf.append("FROM DBO.EQT_STATUS_BEF_IP tab1, (SELECT equip_id, MAX(execute_time) max_exe_time ");
		strBuf.append("FROM DBO.EQT_STATUS_BEF_IP WHERE IR_ID NOT IN (");
		strBuf.append(irIds);
		strBuf.append(") GROUP BY equip_id) tab2 ");
		strBuf.append("where tab1.equip_id=tab2.equip_id and tab1.equip_id='");
		strBuf.append(eqtId);
		strBuf.append("' and tab1.execute_time>? and tab1.execute_time=tab2.max_exe_time ");
		strBuf.append("and tab1.ir_id in (select ir_id from DBO.IR where veri_state<>4) ");

		return String.valueOf(strBuf);
	}

	private static String getAffectedEqtMinTimeQuery(final String irIds) {

		StringBuffer strBuf = new StringBuffer(" SELECT tab1.equip_id, tab1.execute_time, tab1.last_attr_value,");
		strBuf.append("tab1.last_cl,tab1.last_sp,tab1.last_lp,tab1.last_op,tab3.sys_id,tab3.eqt_ctrl_type ");
		strBuf.append("FROM DBO.EQT_STATUS_BEF_IP");
		strBuf.append(dbLink);
		strBuf.append(" tab1, (SELECT equip_id, MIN(execute_time) min_exe_time ");
		strBuf.append("FROM DBO.EQT_STATUS_BEF_IP");
		strBuf.append(dbLink);

		strBuf.append(" WHERE IR_ID IN (");
		// strBuf.append(" WHERE IR_ID =");
		strBuf.append(irIds);
		strBuf.append(") GROUP BY equip_id) tab2,");
		strBuf.append("(SELECT DISTINCT B.SYS_ID,B.EQT_CTRL_TYPE,B.EQT_SITE_ID from DBO.HIST_ACTIVATED_IP a, table(a.activated_ip) b ");
		strBuf.append("where a.ir_id in (");
		strBuf.append(irIds);
		strBuf.append(") and b.sys_id<>'KP' and b.cmd_status like '%A' ) tab3 ");
		strBuf.append("where tab1.equip_id=tab2.equip_id and tab1.execute_time=tab2.min_exe_time and tab1.equip_id=tab3.eqt_site_id");

		return String.valueOf(strBuf);
	}

	private static String getOtherCmdQuery(final String irIds, final String eqtId) {
		StringBuffer strBuf = new StringBuffer("");

		strBuf.append("SELECT tab1.ir_id, tab1.ip_id, tab2.cmd_list from ");
		strBuf.append("DBO.HIST_ACTIVATED_IP tab1, table(tab1.activated_ip) tab2, ");
		strBuf.append("(select max(nt1.activated_date) max_date from ");
		strBuf.append("DBO.HIST_ACTIVATED_IP nt1, table(nt1.activated_ip) nt2 where nt1.ir_id not in (");
		strBuf.append(irIds);
		strBuf.append(") and nt2.eqt_site_id='");
		strBuf.append(eqtId);
		strBuf.append("') tab3 ");
		strBuf.append("WHERE tab1.ir_id not in (");
		strBuf.append(irIds);
		strBuf.append(") and tab2.EQT_SITE_ID='");
		strBuf.append(eqtId);
		strBuf.append("' and tab1.activated_date=tab3.max_date");

		return String.valueOf(strBuf);
	}

	private static String getOtherLatestCmdQuery(final int irId, final int ipId, final String eqtId) {
		StringBuffer strBuf = new StringBuffer("");

		strBuf.append("SELECT tab1.ir_id, tab1.ip_id, tab2.cmd_list from ");
		strBuf.append("DBO.HIST_ACTIVATED_IP tab1, table(tab1.activated_ip) tab2, ");
		strBuf.append("(select max(nt1.activated_date) max_date from ");
		strBuf.append("DBO.HIST_ACTIVATED_IP nt1, table(nt1.activated_ip) nt2 where nt1.ir_id=");
		strBuf.append(irId);
		strBuf.append(" and nt1.ip_id=");
		strBuf.append(ipId);
		strBuf.append(" and nt2.eqt_site_id='");
		strBuf.append(eqtId);
		strBuf.append("') tab3 ");
		strBuf.append("WHERE tab1.ir_id=");
		strBuf.append(irId);
		strBuf.append(" AND tab1.ip_id=");
		strBuf.append(ipId);
		strBuf.append(" and tab2.EQT_SITE_ID='");
		strBuf.append(eqtId);
		strBuf.append("' and tab1.activated_date=tab3.max_date");

		return String.valueOf(strBuf);
	}

	public static void insertIntoTEMTable(final TEMPlan plan, final Vector listEqt, final int glideRelatedIPFlag)
			throws SQLException {
		DBConnect dbConnectTest = null;
		PreparedStatement prepStmt = null;
		Connection conn1 = null;

		try {

			dbConnectTest = DBConnect.getLiveConnection();
			conn1 = dbConnectTest.getConnection();

			// int lastIpId = getLastIpId(plan.getIRID(), conn1);

			StringBuffer insertQuery = new StringBuffer("INSERT INTO IP_TEM (");
			insertQuery.append("IR_ID,");
			insertQuery.append("IP_ID,");
			insertQuery.append("CMD_ID,");
			insertQuery.append("SYS_ID,");
			insertQuery.append("EQT_CTRL_TYPE,");
			insertQuery.append("EQT_SITE_ID,");
			insertQuery.append("CMD_LIST,");
			insertQuery.append("CMD_STATUS,");
			insertQuery.append("ACK,");
			insertQuery.append("ACTIVATED_DATE,");
			insertQuery.append("GLIDERELATEDIPFLAG) VALUES (");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("?,");
			insertQuery.append("CURRENT_DATE,");
			insertQuery.append("?)");

			prepStmt = conn1.prepareStatement(String.valueOf(insertQuery));

			Action eqt = null;

			for (int j = 0; j < listEqt.size(); j++) {
				eqt = (Action) listEqt.get(j);
				prepStmt.setInt(1, plan.getIRID());
				prepStmt.setInt(2, plan.getIPID());
				prepStmt.setInt(3, Integer.parseInt(eqt.getCmdID()));
				prepStmt.setString(4, eqt.getSysID());
				prepStmt.setString(5, eqt.getEqtCtrlType());
				prepStmt.setString(6, eqt.getEqtSiteID());
				prepStmt.setString(7, eqt.getCommandListNoDelay());
				prepStmt.setString(8, eqt.getCmdStatus());
				prepStmt.setInt(9, -1);
				prepStmt.setInt(10, glideRelatedIPFlag);

				prepStmt.executeUpdate();
			}
		} catch (SQLException sqlEx) {
			throw sqlEx;

		} finally {
			if (prepStmt != null) {
				prepStmt.close();
			}

			if (conn1 != null) {
				conn1.close();
			}

			LOG.debug(" Closing cx ");
			if (dbConnectTest != null) {
				dbConnectTest.dbClose();
				dbConnectTest = null;
			}
		}
	}

	public static String getDbLink() {
		return dbLink;
	}

	public static void setDbLink(String dbLink) {
		Plan.dbLink = dbLink;
	}
}
