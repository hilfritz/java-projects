package itransport.oim.oie.db.ope;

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
 * @author Wang Dong Yun
 * @version 1.0
 */
//import itransport.IR_Accident;
//import itransport.IR_Main;
//import itransport.IR_Miscellaneous;
//import itransport.IR_Obstacle;
//import itransport.IR_RoadWork;
//import itransport.IR_SlowTraffic;
//import itransport.IR_UnattendedVehicle;
//import itransport.IR_VehicleBreakdown;
//import itransport.IR_Weather;
//import itransport.Reading_Alarm_PMCS;
//import itransport.Tech_Alarm_EMAS;
//import itransport.Tech_Alarm_GLIDE;
//import itransport.Tech_Alarm_TTDThreshold;
//import itransport.utils.DB_Connection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.text.DecimalFormat;
//import java.util.Hashtable;
//import java.util.LinkedList;
//import java.util.List;
//
//import org.apache.log4j.Logger;
@Deprecated
public class DB_Fallback {
//	private static Logger log = Logger.getLogger(DB_Fallback.class);
//
//	// store the relationship between temporary ir id and real ir id
//	// key is the temporary ir id and value is the real ir id
//	protected static Hashtable<Integer, Integer> fopeTable = null;
//	private static DecimalFormat _dataFormat2 = new DecimalFormat("00");
//
//	public static void buildIDMapping() {
//		log.debug("DB_Fallback.buildIDMapping() Begines");
//		Connection FBcon = null, OPEcon = null;
//		PreparedStatement FBps = null;
//		ResultSet FBrs = null;
//		int oldID = 0, newID = 0, elsID = 0;
//		try {
//			fopeTable = new Hashtable<Integer, Integer>();
//			FBcon = DB_Connection.getFallbackConnection();
//			OPEcon = DB_Connection.getOperationConnection();
//
//			FBps = FBcon
//					.prepareStatement("select IR_ID,ELS_ID1 from dbo.IR order by START_TIME");
//			FBrs = FBps.executeQuery();
//			while (FBrs.next()) {
//				oldID = FBrs.getInt(1);
//				elsID = FBrs.getInt(2);
//				if (!isPCM(OPEcon, elsID)) { // this IR created in FCM, need to
//												// get a new IR ID
//					log.debug("DB_Fallback.buildIDMapping(), Created in FCM (Need New IR ID), IR ID="
//							+ oldID + ", ELS ID=" + elsID);
//					newID = getNewID(OPEcon);
//				} else { // this IR created in PCM, need to get back the
//							// original IR ID
//					log.debug("DB_Fallback.buildIDMapping(), Copied From PCM (To Get Back Old IR ID), IR ID="
//							+ oldID + ", ELS ID=" + elsID);
//					newID = getOldID(OPEcon, elsID);
//				}
//				fopeTable.put(new Integer(oldID), new Integer(newID));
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
//	public static void processIR() throws SQLException {
//		log.debug("DB_Fallback.processIR() Begines");
//		Connection FBcon = null, OPEcon = null;
//		PreparedStatement FBps = null;
//		ResultSet FBrs = null;
//		int oldID = 0, newID = 0, elsID = 0;
//		boolean isPCM = false;
//		IR_Main irmain = null;
//		IR_Ex irex = null;
//		IR_Accident iraccident = null;
//		IR_Obstacle irobstacle = null;
//		IR_RoadWork irrdwk = null;
//		IR_SlowTraffic irslow = null;
//		IR_UnattendedVehicle irunattend = null;
//		IR_VehicleBreakdown irvehicle = null;
//		IR_Weather irweather = null;
//
//		IR_Miscellaneous ir_mi = null;
//
//		Integer tempID = null;
//		try {
//			FBcon = DB_Connection.getFallbackConnection(false);
//			OPEcon = DB_Connection.getOperationConnection(false);
//			FBps = FBcon
//					.prepareStatement("select IR_ID,ELS_ID1 from dbo.IR order by START_TIME");
//			FBrs = FBps.executeQuery();
//			while (FBrs.next()) {
//				oldID = FBrs.getInt(1);
//				elsID = FBrs.getInt(2);
//
//				log.debug("DB_Fallback.processIR() To Get IR Main With IR ID="
//						+ oldID + ", ELS ID=" + elsID);
//				irmain = DB_IR.getIRMain(FBcon, oldID);
//				irex = DB_IR.getIREx(FBcon, oldID);
//				if (!isPCM(OPEcon, elsID)) {
//					// created in FBM
//					log.debug("DB_Fallback.processIR(),  IR Created in FCM, IR ID="
//							+ oldID + ", ELS ID=" + elsID);
//					isPCM = false;
//				} else {
//					// created in PCM
//					log.debug("DB_Fallback.processIR(),  IR Copied From PCM, IR ID="
//							+ oldID + ", ELS ID=" + elsID);
//					isPCM = true;
//				}
//				tempID = (Integer) fopeTable.get(new Integer(oldID));
//				if (tempID == null) {
//					log.debug("DB_Fallback.processIR(), IR ID (FCM)=" + oldID
//							+ " Cannot Match a IR ID in PCM, Ignored");
//					continue;
//				}
//				newID = tempID.intValue();
//				log.debug("DB_Fallback.processIR(), IR ID (FCM)=" + oldID
//						+ " Should Change To IR ID (PCM)=" + newID
//						+ ", ELS ID=" + elsID);
//
//				irmain.IR_ID = newID;
//				if (irmain.CAUSE != IR_Item.INVALIDE_IR_ID) {
//					tempID = (Integer) fopeTable.get(new Integer(irmain.CAUSE));
//					if (tempID == null) {
//						tempID = (Integer) DB_His_Fallback.fhisTable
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
//				if (isPCM) {
//					deleteIR(OPEcon, newID);
//				}
//
//				log.debug("DB_Fallback.processIR(), to save IR For Old IR ID (FCM)="
//						+ oldID
//						+ ", New IR ID (PCM)="
//						+ newID
//						+ ", ELS ID="
//						+ elsID);
//
//				switch (irmain.TYPE) {
//				case IR_Type_Base.TYPE_Accident:
//					iraccident = DB_IR.getIR_Accident(FBcon, oldID);
//					iraccident.IR_ID = newID;
//					for (int i = 0; i < iraccident.irtow.length; i++) {
//						iraccident.irtow[i].IR_ID = newID;
//					}
//
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, iraccident);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_Obstacle:
//					irobstacle = DB_IR.getIR_Obstacle(FBcon, oldID);
//					irobstacle.IR_ID = newID;
//					for (int i = 0; i < irobstacle.irtow.length; i++) {
//						irobstacle.irtow[i].IR_ID = newID;
//					}
//
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, irobstacle);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_RoadWork:
//					irrdwk = DB_IR.getIR_RoadWork(FBcon, oldID);
//					irrdwk.IR_ID = newID;
//					// dy
//					for (int i = 0; i < irrdwk.irtow.length; i++) {
//						irrdwk.irtow[i].IR_ID = newID;
//					}
//
//					// dy
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, irrdwk);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_SlowTraffic:
//					irslow = DB_IR.getIR_SlowTraffic(FBcon, oldID);
//					irslow.IR_ID = newID;
//
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, irslow);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_UnattendedVehicle:
//					irunattend = DB_IR.getIR_UnattendedVehicle(FBcon, oldID);
//					irunattend.IR_ID = newID;
//					for (int i = 0; i < irunattend.irtow.length; i++) {
//						irunattend.irtow[i].IR_ID = newID;
//					}
//
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, irunattend);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_VehicleBreakdown:
//					irvehicle = DB_IR.getIR_VehicleBreakdown(FBcon, oldID);
//					irvehicle.IR_ID = newID;
//					for (int i = 0; i < irvehicle.irtow.length; i++) {
//						irvehicle.irtow[i].IR_ID = newID;
//					}
//
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, irvehicle);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				case IR_Type_Base.TYPE_Weather:
//					irweather = DB_IR.getIR_Weather(FBcon, oldID);
//					irweather.IR_ID = newID;
//
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, irweather);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//
//				case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
//
//					// dy
//					ir_mi = DB_IR.getIR_Miscellaneous(FBcon, oldID);
//					for (int i = 0; i < ir_mi.irtow.length; i++) {
//						ir_mi.irtow[i].IR_ID = newID;
//					}
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//						DB_IR.save(OPEcon, ir_mi);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//				// dy
//				// dy: 0) read misc 1) save irmain, 2) save Miscellaneous 3)
//				// berak
//
//				case IR_Type_Base.TYPE_Diversion: // no special data for it
//				case IR_Type_Base.TYPE_RoadBlock: // no special data for it
//					try {
//						DB_IR.save(OPEcon, irmain, irex);
//					} catch (Exception e) {
//						ErrorHandling.DB_ModeSwitchError(e);
//					}
//					break;
//
//				default:
//					log.debug("DB_Fallback.processIR(), Invalid IR Type Found, IR Main="
//							+ irmain.toString());
//				}
//			} // while
//
//			DB_Connection.commit(FBcon);
//			DB_Connection.commit(OPEcon);
//
//			FBps.close();
//			try {
//				log.debug("DB_Fallback.processIR() to delete Fallback IR");
//				FBps = FBcon.prepareStatement("delete from dbo.IR");
//				FBps.executeUpdate();
//				DB_Connection.commit(FBcon);
//			} catch (Exception e) {
//				DB_Connection.rollback(FBcon);
//				ErrorHandling.DBError_FB(e);
//			} finally {
//				DB_Connection.setAutoCommit(FBcon, true);
//				FBps.close();
//			}
//
//			// try {
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_ACC");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch (Exception e) {
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally {
//			// FBps.close();
//			// }
//			//
//			// try {
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_BREAKDOWN");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch (Exception e) {
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally {
//			// FBps.close();
//			// }
//			//
//			// try {
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_OBSTACLE");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch (Exception e) {
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally {
//			// FBps.close();
//			// }
//			//
//			// try{
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_RDWK");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch(Exception e){
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally{
//			// FBps.close();
//			// }
//			//
//			// try{
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_SLOWTRAF");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch(Exception e){
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally{
//			// FBps.close();
//			// }
//			//
//			// try{
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_UNATTEND_VEH");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch(Exception e){
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally{
//			// FBps.close();
//			// }
//			//
//			// try{
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_WEATHER");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch(Exception e){
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally{
//			// FBps.close();
//			// }
//			//
//			// try{
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_PARTNER");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch(Exception e){
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally{
//			// FBps.close();
//			// }
//			//
//			// try{
//			// FBps = FBcon.prepareStatement("delete from dbo.IR_TOW");
//			// FBps.executeUpdate();
//			// DB_Connection.commit(FBcon);
//			// }
//			// catch(Exception e){
//			// ErrorHandling.DBError_FB(e);
//			// }
//			// finally{
//			// FBps.close();
//			// }
//
//			FBcon.commit();
//			OPEcon.commit();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(FBrs);
//			DB_Connection.close(FBps);
//
//			DB_Connection.setAutoCommit(FBcon, true);
//			DB_Connection.close(FBcon);
//			DB_Connection.setAutoCommit(OPEcon, true);
//			DB_Connection.close(OPEcon);
//		}
//		log.debug("DB_Fallback.processIR() Ends");
//	}
//
//	public static Tech_Alarm_EMAS[] getEMASAlarm() throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		ResultSet rs = null;
//		List<Tech_Alarm_EMAS> temp = new LinkedList<Tech_Alarm_EMAS>();
//		Tech_Alarm_EMAS fault = null;
//
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn
//					.prepareStatement("select * from dbo.TECHNICAL_ALARM where ORIGIN=?");
//			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_EMAS);
//			rs = pstmt.executeQuery();
//			while (rs.next()) {
//				fault = new Tech_Alarm_EMAS();
//
//				fault.alarm_id = GlobalVars
//						.ChangeNull(rs.getString("ALARM_ID"));
//				fault.zoneId = rs.getByte("ZONE_ID");
//				fault.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("START_TIME")).getTime();
//
//				fault.ackDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				fault.clearDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("END_TIME")).getTime();
//				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
//
//				fault.equipmentId = GlobalVars.ChangeNull(rs
//						.getString("EQUIP_ID"));
//				fault.alarmCode = GlobalVars.ChangeNull(rs
//						.getString("ALARM_TYPE"));
//				fault.freeText = GlobalVars.ChangeNull(rs
//						.getString("Free_Text"));
//				if (fault.freeText == null) {
//					fault.freeText = "";
//				}
//
//				// added by Wang Dongyun on 20050124 for UMH
//				fault.UMH_send_flag = "N";
//				fault.report_time = 0l;
//				fault.work_order_priority = 0;
//
//				fault.reported_failure_class = "";
//				fault.remarks = "";
//				fault.reported_by = "";
//				//
//				temp.add(fault);
//			}
//			return (Tech_Alarm_EMAS[]) temp.toArray(new Tech_Alarm_EMAS[0]);
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static void deleteEMASAlarm() throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn
//					.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
//			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_EMAS);
//			pstmt.execute();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static Tech_Alarm_GLIDE[] getGLIDEAlarm() throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		ResultSet rs = null;
//		List<Tech_Alarm_GLIDE> temp = new LinkedList<Tech_Alarm_GLIDE>();
//		Tech_Alarm_GLIDE fault = null;
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn
//					.prepareStatement("select * from dbo.TECHNICAL_ALARM where ORIGIN=?");
//			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_GLIDE);
//			rs = pstmt.executeQuery();
//			while (rs.next()) {
//				fault = new Tech_Alarm_GLIDE();
//
//				fault.alarm_id = GlobalVars
//						.ChangeNull(rs.getString("ALARM_ID"));
//				fault.source_id = rs.getInt("GLIDE_SOURCE_ID");
//				String alarmType = GlobalVars.ChangeNull(rs
//						.getString("ALARM_TYPE"));
//
//				fault.alarm_type = Integer.parseInt(alarmType);
//				fault.frn = GlobalVars.ChangeNull(rs.getString("FRN"));
//				fault.zoneId = rs.getByte("ZONE_ID");
//
//				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
//				fault.ackDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				fault.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("START_TIME")).getTime();
//
//				fault.clearDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("END_TIME")).getTime();
//				fault.count = rs.getShort("COUNT");
//				fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
//
//				fault.glid_userid = rs.getByte("GLIDE_user_id");
//				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));
//
//				try {
//					fault.raw_alarm_id = Integer.parseInt(fault.source_id
//							+ _dataFormat2.format(fault.alarm_type));
//				} catch (Exception e) {
//					ErrorHandling.MiscError(
//							"Raw Glide Alarm ID Cannot Be restored, Set as 0",
//							e);
//					fault.raw_alarm_id = 0;
//				}
//
//				// added by Wang Dongyun on 20050124
//				fault.UMH_send_flag = "N";
//				fault.report_time = 0l;
//				fault.work_order_priority = 0;
//
//				fault.reported_failure_class = "";
//				fault.UMH_remarks = "";
//				fault.reported_by = "";
//				//
//				temp.add(fault);
//			}
//			return (Tech_Alarm_GLIDE[]) temp.toArray(new Tech_Alarm_GLIDE[0]);
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static void deleteGLIDEAlarm() throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn
//					.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
//			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_GLIDE);
//			pstmt.execute();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static Tech_Alarm_TTDThreshold[] getTTDThresholdAlarm()
//			throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		ResultSet rs = null;
//		List<Tech_Alarm_TTDThreshold> temp = new LinkedList<Tech_Alarm_TTDThreshold>();
//		Tech_Alarm_TTDThreshold fault = null;
//
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn
//					.prepareStatement("select * from dbo.TECHNICAL_ALARM where ORIGIN=?");
//			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_THRESHOLD);
//			rs = pstmt.executeQuery();
//			while (rs.next()) {
//				fault = new Tech_Alarm_TTDThreshold();
//
//				fault.alarm_id = GlobalVars
//						.ChangeNull(rs.getString("ALARM_ID"));
//				fault.zoneId = rs.getByte("ZONE_ID");
//				fault.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("START_TIME")).getTime();
//
//				fault.ackTime = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				fault.clearDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("END_TIME")).getTime();
//				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
//
//				fault.equipmentId = GlobalVars.ChangeNull(rs
//						.getString("EQUIP_ID"));
//
//				// important, threshold fields special
//				fault.travelTime = rs.getInt("COUNT");
//				fault.thresholdTime = rs.getInt("GLIDE_SOURCE_ID");
//				fault.destination = GlobalVars.ChangeNull(rs
//						.getString("ALARM_DESCRIPTION"));
//
//				temp.add(fault);
//			}
//			return (Tech_Alarm_TTDThreshold[]) temp
//					.toArray(new Tech_Alarm_TTDThreshold[0]);
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static void deleteTTDThresholdAlarm() throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn
//					.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
//			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_THRESHOLD);
//			pstmt.execute();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
//		}
//	}
//
//	public static Reading_Alarm_PMCS[] getReadingAlarm() throws SQLException {
//		Connection FBcon = null;
//		PreparedStatement st = null;
//		ResultSet rs = null;
//		List<Reading_Alarm_PMCS> list = new LinkedList<Reading_Alarm_PMCS>();
//		Reading_Alarm_PMCS data = null;
//		try {
//			FBcon = DB_Connection.getFallbackConnection();
//			st = FBcon.prepareStatement("select * from dbo.READING_ALARM");
//			rs = st.executeQuery();
//			while (rs.next()) {
//				data = new Reading_Alarm_PMCS();
//
//				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
//				data.equipmentId = GlobalVars.ChangeNull(rs
//						.getString("EQUIP_ID"));
//				data.detectDate = GlobalVars.ChangeNull(
//						rs.getTimestamp("DATE_TIME")).getTime();
//
//				data.ackTime = GlobalVars.ChangeNull(
//						rs.getTimestamp("ACK_TIME")).getTime();
//				data.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
//				data.alarmCode = GlobalVars.ChangeNull(rs
//						.getString("ALARM_CODE"));
//
//				data.freeText = GlobalVars
//						.ChangeNull(rs.getString("Free_Text"));
//				data.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
//				data.clearTime = GlobalVars.ChangeNull(
//						rs.getTimestamp("END_TIME")).getTime();
//
//				data.alarm_description = GlobalVars.ChangeNull(rs
//						.getString("Alarm_Description"));
//
//				data.zoneId = rs.getByte("ZONE_ID");
//
//				list.add(data);
//			}
//			return (Reading_Alarm_PMCS[]) list
//					.toArray(new Reading_Alarm_PMCS[0]);
//		} // try
//		catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(rs);
//			DB_Connection.close(st);
//			DB_Connection.close(FBcon);
//		}
//	}
//
//	public static void deleteReadingAlarm() throws SQLException {
//		Connection FBconn = null;
//		PreparedStatement pstmt = null;
//		try {
//			FBconn = DB_Connection.getFallbackConnection();
//			pstmt = FBconn.prepareStatement("DELETE from dbo.READING_ALARM");
//			pstmt.execute();
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(pstmt);
//			DB_Connection.close(FBconn);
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
//				// created in PCM
//				return true;
//			} else {
//				// created in FBM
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
//		log.debug("DB_Fallback.deleteIR() Start For ID ID=" + irID);
//		PreparedStatement ps = null;
//		try {
//			ps = OPEcon.prepareStatement("delete from dbo.IR where IR_ID=?");
//			ps.setInt(1, irID);
//			ps.executeUpdate();
//			DB_Connection.commit(OPEcon);
//		} catch (SQLException e) {
//			throw e;
//		} finally {
//			DB_Connection.close(ps);
//		}
//		log.debug("DB_Fallback.deleteIR() End For ID ID=" + irID);
//	}
}
