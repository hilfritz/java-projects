package itransport.oim.oie.db.his;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author: Wang Dongyun
 * @version 1.0
 */

//import itransport.HistEqpCmdLogStruct;
//import itransport.HistIrCmdLogStruct;
//import itransport.HistOpeCmdLogStruct;
//import itransport.HistPPCmdLogStruct;
//import itransport.IR_Accident;
//import itransport.IR_Main;
//import itransport.IR_Miscellaneous;
//import itransport.IR_Obstacle;
//import itransport.IR_RoadWork;
//import itransport.IR_SlowTraffic;
//import itransport.IR_UnattendedVehicle;
//import itransport.IR_VehicleBreakdown;
//import itransport.IR_Weather;
//import itransport.Reading_Alarm_Fire;
//import itransport.Tech_Alarm_EMAS;
//import itransport.Tech_Alarm_GLIDE;
//import itransport.utils.DB_Connection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.util.Hashtable;
//import java.util.LinkedList;
//import java.util.Vector;
//
//import org.apache.log4j.Logger;
@Deprecated
public class DB_His_Fallback {
//	private static Logger log = Logger.getLogger(DB_His_Fallback.class);
//	protected static Hashtable<Integer, Integer> fhisTable = null;
//
//	public DB_His_Fallback() {
//	}
//
//	public static void buildIDMapping() {
//		log.debug("DB_HisFallback.buildIDMapping() Begines");
//		Connection FBcon = null, OPEcon = null;
//		PreparedStatement FBps = null;
//		ResultSet FBrs = null;
//		int oldID = 0, newID = 0, elsID = 0;
//		try {
//			fhisTable = new Hashtable<Integer, Integer>();
//
//			FBcon = DB_Connection.getFallbackConnection();
//			OPEcon = DB_Connection.getOperationConnection();
//
//			FBps = FBcon
//					.prepareStatement("select IR_ID,ELS_ID1 from dbo.HIST_IR order by START_TIME");
//			FBrs = FBps.executeQuery();
//			while (FBrs.next()) {
//				oldID = FBrs.getInt(1);
//				elsID = FBrs.getInt(2);
//				if (!isPCM(OPEcon, elsID)) { // this IR created in FCM, need to
//												// get a new IR ID
//					newID = getNewID(OPEcon);
//					log.debug("DB_HisFallback.buildIDMapping(), IR Created in FCM (Need New IR ID), IR ID="
//							+ oldID
//							+ ", ELS ID="
//							+ elsID
//							+ ", New IR ID="
//							+ newID);
//				} else { // this IR created in PCM, need to get back the
//							// original IR ID
//					newID = getOldID(OPEcon, elsID);
//					log.debug("DB_HisFallback.buildIDMapping(), IR Copied From PCM (To Get Back Old IR ID), IR ID="
//							+ oldID
//							+ ", ELS ID="
//							+ elsID
//							+ ", Old IR ID="
//							+ newID);
//				}
//				fhisTable.put(new Integer(oldID), new Integer(newID));
//			}
//		} catch (Exception e) {
//			ErrorHandling.DBError_FB(e);
//		} finally {
//			DB_Connection.close(FBrs);
//			DB_Connection.close(FBps);
//
//			DB_Connection.close(FBcon);
//			DB_Connection.close(OPEcon);
//		}
//	}
//
//	public static void processHisIR() throws SQLException {
//		log.debug("DB_His_Fallback.processHisIR()");
//		Connection OPEcon = null, HIScon = null, FBcon = null;
//		PreparedStatement ps = null;
//		ResultSet rs = null;
//		int oldID = 0, newID = 0, elsID = 0;
//		boolean isPCM = false;
//		IR_Main irmain = null;
//		IR_Ex irex = null;
//		IR_Accident iraccident = null;
//		IR_Obstacle irobstacle = null;
//		IR_RoadWork irrdwk = null;
//		IR_SlowTraffic irslow = null;
//		IR_UnattendedVehicle irunattend = null;
//		IR_VehicleBreakdown irbreak = null;
//		IR_Weather irweather = null;
//		// dy
//		IR_Miscellaneous ir_mi = null;
//		// dy
//		Integer tempID = null;
//		try {
//			OPEcon = DB_Connection.getOperationConnection(false);
//			HIScon = DB_Connection.getHistoryConnection(false);
//			FBcon = DB_Connection.getFallbackConnection(false);
//			ps = FBcon
//					.prepareStatement("select IR_ID,ELS_ID1 from dbo.HIST_IR order by START_TIME");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				oldID = rs.getInt(1);
//				elsID = rs.getInt(2);
//				log.debug("DB_His_Fallback.processHisIR(), Processing Fallback IR ID="
//						+ oldID + ", ELS ID=" + elsID);
//				irmain = DB_His_IR.getIRMain(FBcon, oldID);
//				irex = DB_His_IR.getIREx(FBcon, oldID);
//				if (!isPCM(OPEcon, elsID)) {
//					// created in FBM
//					log.debug("DB_His_Fallback.processHisIR(), IR Created In FCM, IR ID="
//							+ oldID + ", ELS ID=" + elsID);
//					isPCM = false;
//				} else {
//					// this ir is created in Platform mode
//					log.debug("DB_His_Fallback.processHisIR(), IR Copied From PCM, IR ID="
//							+ oldID + ", ELS ID=" + elsID);
//					isPCM = true;
//				}
//				// get real IR ID
//				tempID = (Integer) fhisTable.get(new Integer(oldID));
//				if (tempID == null) {
//					log.debug("DB_His_Fallback.processHisIR(), IR ID (FCM)="
//							+ oldID + " Cannot Match a IR ID in PCM, Ignored");
//					continue;
//				}
//				newID = tempID.intValue();
//				log.debug("DB_His_Fallback.processHisIR(), IR ID (FCM)="
//						+ oldID + " Should Change To IR ID (PCM)=" + newID
//						+ ", ELS ID=" + elsID);
//
//				irmain.IR_ID = newID;
//				// get real cause IR ID
//				if (irmain.CAUSE != IR_Item.INVALIDE_IR_ID) {
//					tempID = (Integer) fhisTable.get(new Integer(irmain.CAUSE));
//					if (tempID == null) {
//						tempID = (Integer) DB_Fallback.fopeTable
//								.get(new Integer(irmain.CAUSE));
//					}
//					if (tempID == null) {
//						irmain.CAUSE = IR_Item.INVALIDE_IR_ID;
//					} else {
//						irmain.CAUSE = tempID.intValue();
//					}
//				}
//				for (int i = 0; i < irmain.Partner.length; i++) {
//					irmain.Partner[i].IR_ID = newID;
//				}
//
//				log.debug("DB_His_Fallback.processHisIR(), to save IR For Old IR ID (FCM)="
//						+ oldID
//						+ ", New IR ID (PCM)="
//						+ newID
//						+ ", ELS ID="
//						+ elsID);
//
//				switch (irmain.TYPE) {
//				case IR_Type_Base.TYPE_Accident:
//					iraccident = DB_His_IR.getIR_Accident(FBcon, oldID);
//					iraccident.IR_ID = newID;
//					for (int i = 0; i < iraccident.irtow.length; i++) {
//						iraccident.irtow[i].IR_ID = newID;
//					}
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, iraccident);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_Obstacle:
//					irobstacle = DB_His_IR.getIR_Obstacle(FBcon, oldID);
//					irobstacle.IR_ID = newID;
//					for (int i = 0; i < irobstacle.irtow.length; i++) {
//						irobstacle.irtow[i].IR_ID = newID;
//					}
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, irobstacle);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_RoadWork:
//					irrdwk = DB_His_IR.getIR_RoadWork(FBcon, oldID);
//					irrdwk.IR_ID = newID;
//					// dy
//					for (int i = 0; i < irrdwk.irtow.length; i++) {
//						irrdwk.irtow[i].IR_ID = newID;
//					}
//
//					// dy
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, irrdwk);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_SlowTraffic:
//					irslow = DB_His_IR.getIR_SlowTraffic(FBcon, oldID);
//					irslow.IR_ID = newID;
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, irslow);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_UnattendedVehicle:
//					irunattend = DB_His_IR
//							.getIR_UnattendedVehicle(FBcon, oldID);
//					irunattend.IR_ID = newID;
//					for (int i = 0; i < irunattend.irtow.length; i++) {
//						irunattend.irtow[i].IR_ID = newID;
//					}
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, irunattend);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_VehicleBreakdown:
//					irbreak = DB_His_IR.getIR_VehicleBreakdown(FBcon, oldID);
//					irbreak.IR_ID = newID;
//					for (int i = 0; i < irbreak.irtow.length; i++) {
//						irbreak.irtow[i].IR_ID = newID;
//					}
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, irbreak);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_Weather:
//					irweather = DB_His_IR.getIR_Weather(FBcon, oldID);
//					irweather.IR_ID = newID;
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, irweather);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//
//				case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
//
//					// dy: 0) read misc 1) save irmain, 2) save Miscellaneous 3)
//					// berak
//					// dy
//					ir_mi = DB_His_IR.getIR_Miscellaneous(FBcon, oldID);
//					for (int i = 0; i < ir_mi.irtow.length; i++) {
//						ir_mi.irtow[i].IR_ID = newID;
//					}
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//						DB_His_IR.save(HIScon, ir_mi);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				// dy
//				case IR_Type_Base.TYPE_Diversion: // no special data for it
//				case IR_Type_Base.TYPE_RoadBlock: // no special data for it
//					try {
//						DB_His_IR.save(HIScon, irmain, irex);
//					} catch (SQLException e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//
//				default:
//					log.debug("DB_His_Fallback.processHisIR(), Invalid IR Type Found, IR Main="
//							+ irmain.toString());
//					break;
//				}
//
//				if (isPCM) {
//					// The IR created in PCM, but now in hist db of FCM (so
//					// moved to hist db of PCM) and
//					// it should be deleted from the PCM OPE DB
//					deleteIR(OPEcon, newID);
//				}
//				DB_Connection.commit(HIScon);
//				DB_Connection.commit(OPEcon);
//				DB_Connection.commit(FBcon);
//			} // while
//
//			DB_Connection.close(ps);
//			log.debug("DB_His_Fallback.processHisIR(), To Delete History IR");
//			ps = FBcon.prepareStatement("delete dbo.HIST_IR");
//			ps.executeUpdate();
//			DB_Connection.close(ps);
//
//			// ps = FBcon.prepareStatement("truncate table dbo.HIST_IR");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps = FBcon.prepareStatement("truncate table dbo.HIST_IR_ACC");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps =
//			// FBcon.prepareStatement("truncate table dbo.HIST_IR_BREAKDOWN");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps =
//			// FBcon.prepareStatement("truncate table dbo.HIST_IR_OBSTACLE");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps = FBcon.prepareStatement("truncate table dbo.HIST_IR_RDWK");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps =
//			// FBcon.prepareStatement("truncate table dbo.HIST_IR_SLOWTRAF");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps =
//			// FBcon.prepareStatement("truncate table dbo.HIST_IR_UNATTEND_VEH");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps =
//			// FBcon.prepareStatement("truncate table dbo.HIST_IR_WEATHER");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps = FBcon.prepareStatement("truncate table dbo.HIST_PARTNER");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			// ps = FBcon.prepareStatement("truncate table dbo.HIST_TOW");
//			// ps.executeUpdate();
//			// DB_Connection.close(ps);
//			HIScon.commit();
//			FBcon.commit();
//			OPEcon.commit();
//		} catch (SQLException se) {
//			throw se;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(ps);
//
//			DB_Connection.setAutoCommit(OPEcon, true);
//			DB_Connection.close(OPEcon);
//
//			DB_Connection.setAutoCommit(HIScon, true);
//			DB_Connection.close(HIScon);
//
//			DB_Connection.setAutoCommit(FBcon, true);
//			DB_Connection.close(FBcon);
//		}
//		log.debug("DB_His_Fallback.processHisIR() Ends");
//	}
//
//	public static String[] getAllHisAlarmID() {
//		log.debug("DB_His_Fallback.getAllHisAlarmID()");
//		String sql_emas = "SELECT ALARM_ID FROM dbo.HIST_EMAS_TECHNICAL_ALARM";
//		String sql_glide = "SELECT ALARM_ID FROM dbo.HIST_GLIDE_TECHNICAL_ALARM";
//		// String sql_jeye="SELECT ALARM_ID FROM dbo.HIST_JEYE_TECHNICAL_ALARM";
//		// String sql_tsm="SELECT ALARM_ID FROM dbo.HIST_TSM_FAULT";
//		String sql_reading = "SELECT ALARM_ID FROM dbo.HIST_READING_ALARM";
//
//		LinkedList<String> emas_id = getAlarmID(sql_emas);
//		LinkedList<String> glide_id = getAlarmID(sql_glide);
//		// LinkedList jeye_id=getAlarmID(sql_jeye);
//		// LinkedList tsm_id=getAlarmID(sql_tsm);
//		LinkedList<String> reading_id = getAlarmID(sql_reading);
//
//		LinkedList<String> ret = new LinkedList<String>();
//		ret.addAll(emas_id);
//		ret.addAll(glide_id);
//		// ret.addAll(jeye_id);
//		// ret.addAll(tsm_id);
//		ret.addAll(reading_id);
//
//		return (String[]) ret.toArray(new String[0]);
//	}
//
//	private static LinkedList<String> getAlarmID(String sql) {
//		Connection FBconn = null;
//		Statement st = null;
//		LinkedList<String> ret = new LinkedList<String>();
//		ResultSet rs = null;
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			st = FBconn.createStatement();
//			rs = st.executeQuery(sql);
//			while (rs.next()) {
//				String temp = GlobalVars.ChangeNull(rs.getString(1));
//				if (temp != null) {
//					ret.add(temp);
//				}
//			}
//			return ret;
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//			return ret;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(st);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static void processHisTechAlarm() throws SQLException {
//		log.debug("DB_His_Fallback.processHisTechAlarm()");
//		Connection FBcon = null; // , HIScon = null;
//		PreparedStatement ps = null;
//		ResultSet rs = null;
//		UserProfile user = UserProfile.getNullUserProfile();
//		try {
//			FBcon = DB_Connection.getFallbackConnection(false);
//			// process EMAS technical alarms
//			ps = FBcon
//					.prepareStatement("select * from dbo.HIST_EMAS_TECHNICAL_ALARM");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				Tech_Alarm_EMAS emasAlarm = new Tech_Alarm_EMAS();
//				emasAlarm.ackDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				emasAlarm.alarmCode = GlobalVars.ChangeNull(rs
//						.getString("ALARM_TYPE"));
//
//				emasAlarm.alarm_id = GlobalVars.ChangeNull(rs
//						.getString("ALARM_ID"));
//				emasAlarm.clearDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("END_TIME")).getTime();
//				emasAlarm.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("DATE_TIME")).getTime();
//
//				emasAlarm.equipmentId = GlobalVars.ChangeNull(rs
//						.getString("EQUIP_ID"));
//				emasAlarm.freeText = GlobalVars.ChangeNull(rs
//						.getString("Free_Text"));
//				emasAlarm.userId = GlobalVars.ChangeNull(rs
//						.getString("user_id"));
//
//				emasAlarm.zoneId = rs.getByte("ZONE_ID");
//				user.setIwID(rs.getString("IW_ID"));
//				user.setProfielID(rs.getString("USER_PROF"));
//
//				// added by Wang Dongyun on 20050124 for KPE
//				emasAlarm.report_time = GlobalVars.ChangeNull(
//						rs.getTimestamp("REPORT_TIME")).getTime();
//				emasAlarm.work_order_priority = rs
//						.getByte("WORK_ORDER_PRIORITY");
//
//				emasAlarm.reported_failure_class = GlobalVars.ChangeNull(rs
//						.getString("REPORTED_FAILURE_CLASS"));
//				emasAlarm.remarks = GlobalVars.ChangeNull(rs
//						.getString("REMARKS"));
//				emasAlarm.reported_by = GlobalVars.ChangeNull(rs
//						.getString("REPORTED_BY"));
//				//
//
//				DB_His_Tech_Alarm.save(emasAlarm, user);
//			}
//			DB_Connection.close(rs);
//			DB_Connection.close(ps);
//
//			// process GLIDE technical alarms
//			ps = FBcon
//					.prepareStatement("select * from dbo.HIST_GLIDE_TECHNICAL_ALARM");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				Tech_Alarm_GLIDE glideAlarm = new Tech_Alarm_GLIDE();
//				glideAlarm.alarm_id = GlobalVars.ChangeNull(rs
//						.getString("ALARM_ID"));
//				glideAlarm.zoneId = rs.getByte("ZONE_ID");
//				glideAlarm.source_id = rs.getInt("GLIDE_SOURCE_ID");
//
//				glideAlarm.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("START_TIME")).getTime();
//				glideAlarm.ackDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				glideAlarm.clearDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("END_TIME")).getTime();
//
//				glideAlarm.alarm_type = rs.getInt("ALARM_TYPE");
//				glideAlarm.count = rs.getShort("COUNT");
//				glideAlarm.userId = GlobalVars.ChangeNull(rs
//						.getString("USER_ID"));
//
//				user.setProfielID(rs.getString("USER_PROF"));
//				user.setIwID(rs.getString("IW_ID"));
//
//				// added by Wang Dongyun on 20050124 for UMH
//				glideAlarm.report_time = GlobalVars.ChangeNull(
//						rs.getTimestamp("REPORT_TIME")).getTime();
//				glideAlarm.work_order_priority = rs
//						.getByte("WORK_ORDER_PRIORITY");
//				glideAlarm.reported_failure_class = GlobalVars.ChangeNull(rs
//						.getString("REPORTED_FAILURE_CLASS"));
//
//				glideAlarm.UMH_remarks = GlobalVars.ChangeNull(rs
//						.getString("REMARKS"));
//				glideAlarm.reported_by = GlobalVars.ChangeNull(rs
//						.getString("REPORTED_BY"));
//				//
//				DB_His_Tech_Alarm.save(glideAlarm, user);
//			}
//			DB_Connection.close(rs);
//			DB_Connection.close(ps);
//
//			// process EMAS reading alarms
//			ps = FBcon.prepareStatement("select * from dbo.HIST_READING_ALARM");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				Reading_Alarm_Fire readingAlarm = new Reading_Alarm_Fire();
//				readingAlarm.alarm_id = GlobalVars.ChangeNull(rs
//						.getString("ALARM_ID"));
//				readingAlarm.equipmentId = GlobalVars.ChangeNull(rs
//						.getString("EQUIP_ID"));
//				readingAlarm.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("DATE_TIME")).getTime();
//
//				readingAlarm.ackTime = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				readingAlarm.userId = GlobalVars.ChangeNull(rs
//						.getString("USER_ID"));
//				readingAlarm.alarmCode = GlobalVars.ChangeNull(rs
//						.getString("ALARM_CODE"));
//
//				readingAlarm.freeText = GlobalVars.ChangeNull(rs
//						.getString("Free_Text"));
//				readingAlarm.clearTime = GlobalVars.ChangeNull(
//						rs.getTimestamp("CLOSE_TIME")).getTime();
//
//				user.setProfielID(rs.getString("USER_PROF"));
//				user.setIwID(rs.getString("IW_ID"));
//
//				readingAlarm.zoneId = rs.getByte("ZONE_ID");
//
//				DB_His_Reading_Alarm.save(readingAlarm, user);
//			}
//			DB_Connection.close(ps);
//			ps = FBcon
//					.prepareStatement("truncate table dbo.HIST_EMAS_TECHNICAL_ALARM");
//			ps.executeUpdate();
//			DB_Connection.close(ps);
//			ps = FBcon
//					.prepareStatement("truncate table dbo.HIST_GLIDE_TECHNICAL_ALARM");
//			ps.executeUpdate();
//			DB_Connection.close(ps);
//			ps = FBcon
//					.prepareStatement("truncate table dbo.HIST_READING_ALARM");
//			ps.executeUpdate();
//			// HIScon.commit();
//			FBcon.commit();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(ps);
//			// DB_Connection.closeHist(HIScon);
//			DB_Connection.setAutoCommit(FBcon, true);
//			DB_Connection.close(FBcon);
//		}
//	}
//
//	public static void processHisLog() throws SQLException {
//		Connection FBcon = null, HIScon = null;
//		PreparedStatement ps = null;
//		ResultSet rs = null;
//		try {
//			FBcon = DB_Connection.getFallbackConnection(false);
//			HIScon = DB_Connection.getHistoryConnection(false);
//			// process EQT_CMD
//			Vector<HistEqpCmdLogStruct> vec1 = new Vector<HistEqpCmdLogStruct>();
//			ps = FBcon.prepareStatement("select * from dbo.HIST_EQP_CMD_LOG");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				HistEqpCmdLogStruct cmdLog = new HistEqpCmdLogStruct();
//				cmdLog.DATE_TIME = rs.getTimestamp("DATE_TIME").getTime();
//				cmdLog.USER_ID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
//				cmdLog.IW_ID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
//				cmdLog.USER_PROF = GlobalVars.ChangeNull(rs
//						.getString("USER_PROF"));
//				cmdLog.SYS_ID = GlobalVars.ChangeNull(rs.getString("SYS_ID"));
//				cmdLog.EQUIP_SITE_ID = GlobalVars.ChangeNull(rs
//						.getString("EQUIP_SITE_ID"));
//				cmdLog.CTRL_TYPE = GlobalVars.ChangeNull(rs
//						.getString("CTRL_TYPE"));
//				cmdLog.PARA = GlobalVars.ChangeNull(rs.getString("PARA"));
//				vec1.add(cmdLog);
//			}
//			DB_His_Log.logEqpCmd((HistEqpCmdLogStruct[]) vec1
//					.toArray(new HistEqpCmdLogStruct[0]));
//			rs.close();
//			ps.close();
//
//			// process IR_CMD
//			Vector<HistIrCmdLogStruct> vec2 = new Vector<HistIrCmdLogStruct>();
//			ps = FBcon.prepareStatement("select * from dbo.HIST_IR_CMD_LOG");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				HistIrCmdLogStruct irLog = new HistIrCmdLogStruct();
//				irLog.DATE_TIME = rs.getTimestamp("DATE_TIME").getTime();
//				irLog.USER_ID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
//				irLog.IW_ID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
//				irLog.USER_PROF = GlobalVars.ChangeNull(rs
//						.getString("USER_PROF"));
//				irLog.CMD_TYPE = GlobalVars
//						.ChangeNull(rs.getString("CMD_TYPE"));
//				irLog.IR_ID = "" + rs.getInt("IR_ID");
//				irLog.ELS_ID = "" + rs.getInt("ELS_ID");
//				irLog.IR_LOC_TYPE = "" + rs.getInt("IR_LOC_TYPE");
//				irLog.IP_ID = "" + rs.getInt("IP_ID");
//				vec2.add(irLog);
//			}
//			DB_His_Log.logIRCmd((HistIrCmdLogStruct[]) vec2
//					.toArray(new HistIrCmdLogStruct[0]));
//			rs.close();
//			ps.close();
//
//			// process OPE_CMD
//			Vector<HistOpeCmdLogStruct> vec3 = new Vector<HistOpeCmdLogStruct>();
//			ps = FBcon.prepareStatement("select * from dbo.HIST_OPE_CMD_LOG");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				HistOpeCmdLogStruct opeLog = new HistOpeCmdLogStruct();
//				opeLog.DATE_TIME = rs.getTimestamp("DATE_TIME").getTime();
//				opeLog.USER_ID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
//				opeLog.IW_ID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
//				opeLog.USER_PROF = GlobalVars.ChangeNull(rs
//						.getString("USER_PROF"));
//				opeLog.CMD_TYPE = GlobalVars.ChangeNull(rs
//						.getString("CMD_TYPE"));
//				opeLog.CMD_KEY = GlobalVars.ChangeNull(rs.getString("CMD_KEY"));
//				opeLog.CMD_PARA = GlobalVars.ChangeNull(rs
//						.getString("CMD_PARA"));
//				vec3.add(opeLog);
//			}
//			DB_His_Log.logOPECmd((HistOpeCmdLogStruct[]) vec3
//					.toArray(new HistOpeCmdLogStruct[0]));
//			rs.close();
//			ps.close();
//
//			// process PP_CMD
//			Vector<HistPPCmdLogStruct> vec4 = new Vector<HistPPCmdLogStruct>();
//			ps = FBcon
//					.prepareStatement("select DATE_TIME,USER_ID,IW_ID,USER_PROF,CMD_TYPE,PP_ID,PP_TYPE from dbo.HIST_PP_CMD_LOG");
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				HistPPCmdLogStruct ppLog = new HistPPCmdLogStruct();
//				ppLog.DATE_TIME = rs.getTimestamp(1).getTime();
//				ppLog.USER_ID = GlobalVars.ChangeNull(rs.getString(2));
//				ppLog.IW_ID = GlobalVars.ChangeNull(rs.getString(3));
//				ppLog.USER_PROF = GlobalVars.ChangeNull(rs.getString(4));
//				ppLog.CMD_TYPE = GlobalVars.ChangeNull(rs.getString(5));
//				ppLog.PP_ID = "" + rs.getInt(6);
//				ppLog.PP_TYPE = "" + rs.getInt(7);
//				vec4.add(ppLog);
//			}
//			DB_His_Log.logPPCmd((HistPPCmdLogStruct[]) vec4
//					.toArray(new HistPPCmdLogStruct[0]));
//			ps.close();
//
//			ps = FBcon.prepareStatement("truncate table dbo.HIST_EQP_CMD_LOG");
//			ps.executeUpdate();
//			ps.close();
//			ps = FBcon.prepareStatement("truncate table dbo.HIST_IR_CMD_LOG");
//			ps.executeUpdate();
//			ps.close();
//			ps = FBcon.prepareStatement("truncate table dbo.HIST_OPE_CMD_LOG");
//			ps.executeUpdate();
//			ps.close();
//			ps = FBcon.prepareStatement("truncate table dbo.HIST_PP_CMD_LOG");
//			ps.executeUpdate();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(ps);
//
//			DB_Connection.setAutoCommit(HIScon, true);
//			DB_Connection.close(HIScon);
//			DB_Connection.setAutoCommit(FBcon, true);
//			DB_Connection.close(FBcon);
//		}
//	}
//
//	private static boolean isPCM(Connection OPEcon, int elsID)
//			throws SQLException {
//		PreparedStatement ps = null;
//		ResultSet rs = null;
//		try {
//			ps = OPEcon
//					.prepareStatement("select ELS_ID1 from dbo.IR where ELS_ID1=?");
//			ps.setInt(1, elsID);
//			rs = ps.executeQuery();
//			if (rs.next()) {
//				// in PCM
//				return true;
//			} else {
//				// not in PCM
//				return false;
//			}
//		} catch (SQLException se) {
//			throw se;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(ps);
//		}
//	}
//
//	private static int getNewID(Connection OPEcon) throws SQLException {
//		PreparedStatement ps = null;
//		ResultSet rs = null;
//		try {
//			ps = OPEcon
//					.prepareStatement("select dbo.IR_ID_SEQ.nextval from dual");
//			rs = ps.executeQuery();
//			rs.next();
//			return rs.getInt(1);
//		} catch (SQLException se) {
//			throw se;
//		} finally {
//			DB_Connection.close(ps);
//			DB_Connection.close(rs);
//		}
//	}
//
//	private static int getOldID(Connection OPEcon, int elsID)
//			throws SQLException {
//		PreparedStatement ps = null;
//		ResultSet rs = null;
//		try {
//			ps = OPEcon
//					.prepareStatement("select IR_ID from dbo.IR where ELS_ID1=?");
//			ps.setInt(1, elsID);
//			rs = ps.executeQuery();
//			rs.next();
//			return rs.getInt(1);
//		} catch (SQLException se) {
//			throw se;
//		} finally {
//			DB_Connection.close(ps);
//			DB_Connection.close(rs);
//		}
//	}
//
//	private static void deleteIR(Connection OPEcon, int irID)
//			throws SQLException {
//		PreparedStatement ps = null;
//		try {
//			ps = OPEcon.prepareStatement("delete from dbo.IR where IR_ID=?");
//			ps.setInt(1, irID);
//			ps.executeUpdate();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(ps);
//		}
//	}
}
