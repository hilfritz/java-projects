package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import itransport.Tech_Alarm;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_EMASHelper;
import itransport.Tech_Alarm_ERS;
import itransport.Tech_Alarm_ERSHelper;
import itransport.Tech_Alarm_GLIDE;
import itransport.Tech_Alarm_GLIDEHelper;
import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_JEYEHelper;
import itransport.Tech_Alarm_ST;
import itransport.Tech_Alarm_STHelper;
import itransport.Tech_Alarm_TTDThreshold;
import itransport.Tech_Alarm_TTDThresholdHelper;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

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
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

public class DB_His_Tech_Alarm {
	private static Logger log = Logger.getLogger(DB_His_Tech_Alarm.class);
	private static DecimalFormat _dataFormat2 = new DecimalFormat("00");

	// store to historical database (HIST_EMAS_TECHNICAL_ALARM)
	public static void save(itransport.Tech_Alarm_EA eaAlarm, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EAC_TECHNICAL_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,END_TIME," + "USER_ID,ALARM_TYPE," +
				// ",Free_Text," +
				"USER_PROF,IW_ID," + "REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,"
				+ "REMARKS,REPORTED_BY, FAILURE_CLASS) " + " VALUES (?,?,?, ?,?,?, ?,?,  ?,?, ?,?,?,?,?,  ?)";
		// ", ?,?,?, ?,?)";
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, eaAlarm.alarmID);
			pstmt.setInt(i++, eaAlarm.zoneId);
			pstmt.setString(i++, eaAlarm.equipID);

			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.detTime));
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.ackDate));
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.clearDate));

			pstmt.setString(i++, eaAlarm.userId);
			pstmt.setString(i++, String.valueOf(eaAlarm.alarmCode));
			// pstmt.setString(i++, eaAlarm.);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID().substring(0, 3));
			} else {
				pstmt.setString(i++, "Unknown");
				pstmt.setString(i++, "");
			}

			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.report_time));
			pstmt.setShort(i++, eaAlarm.work_order_priority);
			pstmt.setString(i++, eaAlarm.reported_failure_class);

			pstmt.setString(i++, eaAlarm.remarks);
			pstmt.setString(i++, eaAlarm.reported_by);

			pstmt.setString(i++,
					eaAlarm.failureClass.length() > 0 ? eaAlarm.failureClass : eaAlarm.reported_failure_class);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// store to historical database (HIST_EMAS_TECHNICAL_ALARM)
	public static void save(Tech_Alarm_EMAS emasAlarm, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EMAS_TECHNICAL_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,END_TIME," + "USER_ID,ALARM_TYPE,Free_Text," + "USER_PROF,IW_ID,"
				+ "REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,"
				+ "REMARKS,REPORTED_BY) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?)";
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, emasAlarm.alarm_id);
			pstmt.setInt(i++, emasAlarm.zoneId);
			pstmt.setString(i++, emasAlarm.equipmentId);

			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.ackDate));
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.clearDate));

			pstmt.setString(i++, emasAlarm.userId);
			pstmt.setString(i++, emasAlarm.alarmCode);
			pstmt.setString(i++, emasAlarm.freeText);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "Unknown");
				pstmt.setString(i++, "");
			}

			// added by Wang Dongyun on 20050124 for UMH
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.report_time));
			pstmt.setShort(i++, emasAlarm.work_order_priority);
			pstmt.setString(i++, emasAlarm.reported_failure_class);

			pstmt.setString(i++, emasAlarm.remarks);
			pstmt.setString(i++, emasAlarm.reported_by);
			//

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// ////////////////ver ERS by H.B.///////////////////////////////////
	public static void save(Tech_Alarm_ERS ers, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_ERS_TECHNICAL_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,END_TIME," + "USER_ID,ALARM_TYPE,FREE_TEXT," + "USER_PROF,IW_ID"
				+ ") VALUES (?,?,?, ?,?,?, ?,?,?, ?,?)";

		Connection conn = null;
		try {
			String user_prof;
			String iw_id;
			if (user_profile != null) {
				user_prof = user_profile.getProfileID();
				iw_id = user_profile.getIwID();
			} else {
				user_prof = "Unknown";
				iw_id = "";
			}

			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;
			pstmt.setString(i++, ers.alarm_id);
			pstmt.setInt(i++, ers.zoneId);
			pstmt.setString(i++, ers.equipmentId);

			pstmt.setTimestamp(i++, new Timestamp(ers.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(ers.ackDate));
			pstmt.setTimestamp(i++, new Timestamp(ers.clearDate));

			pstmt.setString(i++, ers.userId);
			pstmt.setString(i++, ers.alarmCode);
			pstmt.setString(i++, ers.desc);

			pstmt.setString(i++, user_prof);
			pstmt.setString(i++, iw_id);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// /////////////////////////////////////////////////////////////////

	// added by Wang Dongyun on 20050125 for UMH
	// store to historical database (HIST_UMH_EMAS_TECH_ALARM)
	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void saveCallIn(Tech_Alarm_EMAS emasAlarm, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_UMH_EMAS_TECH_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,END_TIME," + "USER_ID,ALARM_TYPE,Free_Text," + "USER_PROF,IW_ID,"
				+ "REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS," + "REMARKS,REPORTED_BY,CALLER_NAME,"
				+ "CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,"
				+ "ALARM_DESCRIPTION,CALLER_ORIGIN) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?)";
		Connection conn = null;

		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, emasAlarm.alarm_id);
			pstmt.setInt(i++, emasAlarm.zoneId);
			pstmt.setString(i++, emasAlarm.equipmentId);

			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.ackDate));
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.clearDate));

			pstmt.setString(i++, emasAlarm.userId);
			pstmt.setString(i++, emasAlarm.alarmCode);
			pstmt.setString(i++, emasAlarm.freeText);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "Unknown");
				pstmt.setString(i++, "");
			}

			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.report_time));
			pstmt.setShort(i++, emasAlarm.work_order_priority);
			pstmt.setString(i++, emasAlarm.reported_failure_class);

			pstmt.setString(i++, emasAlarm.remarks);
			pstmt.setString(i++, emasAlarm.reported_by);
			pstmt.setString(i++, emasAlarm.caller_name);

			pstmt.setString(i++, emasAlarm.caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.caller_time));
			pstmt.setString(i++, emasAlarm.cso_name);
			pstmt.setString(i++, emasAlarm.desc);

			pstmt.setInt(i++, emasAlarm.caller_Origin);/*
														 * ver 6.26 - MJR94 - new "Caller_Origin" field
														 */

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	//

	// //store to historical database (HIST_EMAS_TECHNICAL_ALARM)
	// public static void save(Tech_Alarm_EMAS_Equip emasEqtAlarm, UserProfile
	// user_profile) throws SQLException {
	// final String sql = "INSERT INTO dbo.HIST_EMAS_TECHNICAL_ALARM(" +
	// "ALARM_ID,ZONE_ID,EQUIP_ID," +
	// "DATE_TIME,ACK_TIME,END_TIME," +
	// "USER_ID,ALARM_TYPE,Free_Text," +
	// "USER_PROF,IW_ID) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?)";
	//
	// //ALARM_ID,ZONE_ID,EQUIP_ID,DATE_TIME,ACK_TIME,END_TIME,user_id,ALARM_TYPE,Free_Text
	// Connection conn = null;
	// try {
	// conn = DB_Connection.getHistoryConnection();
	// conn.setAutoCommit(false);
	// PreparedStatement pstmt = conn.prepareStatement(sql);
	// int i = 1;
	//
	// pstmt.setString(i++, emasEqtAlarm.alarm_id);
	// pstmt.setInt(i++, emasEqtAlarm.zoneId);
	// pstmt.setString(i++, emasEqtAlarm.equipmentId);
	//
	// pstmt.setTimestamp(i++, new Timestamp(emasEqtAlarm.detectDate));
	// pstmt.setTimestamp(i++, new Timestamp(emasEqtAlarm.ackDate));
	// pstmt.setTimestamp(i++, new Timestamp(emasEqtAlarm.clearDate));
	//
	// pstmt.setString(i++, emasEqtAlarm.userId);
	// pstmt.setString(i++, emasEqtAlarm.attributeType);
	// pstmt.setString(i++, emasEqtAlarm.attributeValue);
	//
	// if (user_profile != null) {
	// pstmt.setString(i++, user_profile.getProfileID());
	// pstmt.setString(i++, user_profile.getIwID());
	// }
	// else {
	// pstmt.setString(i++, "Unknown");
	// pstmt.setString(i++, "");
	// }
	//
	// pstmt.executeUpdate();
	// conn.commit();
	// pstmt.close();
	// }
	// catch (SQLException e) {
	// DB_Connection.rollback(conn);
	// throw e;
	// }
	// finally {
	// DB_Connection.setAutoCommit(conn, true);
	// DB_Connection.closeHist(conn);
	// }
	// }

	// store to historical database (HIST_GLIDE_TECHNICAL_ALARM)
	public static void save(Tech_Alarm_GLIDE glideAlarm, UserProfile user_profile) throws SQLException {
		final String glide_tech_alarm_query = "insert into dbo.HIST_GLIDE_TECHNICAL_ALARM ("
				+ "ALARM_ID,ZONE_ID,GLIDE_SOURCE_ID," + "START_TIME,ACK_TIME,END_TIME," + "ALARM_TYPE,COUNT,user_id,"
				+ "USER_PROF,IW_ID," + "REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,"
				+ "REMARKS,REPORTED_BY) " + "values (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?)";

		// ALARM_ID,ZONE_ID,GLIDE_SOURCE_ID,START_TIME,ACK_TIME,END_TIME,ALARM_TYPE,COUNT,user_id
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(glide_tech_alarm_query);
			int i = 1;

			pstmt.setString(i++, glideAlarm.alarm_id);
			pstmt.setByte(i++, glideAlarm.zoneId);
			pstmt.setInt(i++, glideAlarm.source_id);

			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.ackDate));
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.clearDate));

			pstmt.setInt(i++, glideAlarm.alarm_type);
			pstmt.setShort(i++, glideAlarm.count);
			pstmt.setString(i++, glideAlarm.userId);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "Unknown");
				pstmt.setString(i++, "");
			}

			// added by Wang Dongyun on 20050124 for UMH
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.report_time));
			pstmt.setShort(i++, glideAlarm.work_order_priority);
			pstmt.setString(i++, glideAlarm.reported_failure_class);

			pstmt.setString(i++, glideAlarm.UMH_remarks);
			pstmt.setString(i++, glideAlarm.reported_by);
			//

			pstmt.executeUpdate();

			// commented by Wang Dongyun on 20050125 for UMH
			/*
			 * //then save tsm fault if(glideAlarm.frn.length()>1 &&
			 * glideAlarm.tsm_fault!=null){ save(conn, glideAlarm.tsm_fault,user_profile); }
			 */conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	// store to historical database (HIST_UMH_GLIDE_TECH_ALARM)
	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void saveCallIn(Tech_Alarm_GLIDE glideAlarm, UserProfile user_profile) throws SQLException {
		final String glide_tech_alarm_query = "insert into dbo.HIST_UMH_GLIDE_TECH_ALARM ("
				+ "ALARM_ID,ZONE_ID,GLIDE_SOURCE_ID," + "START_TIME,ACK_TIME,END_TIME," + "ALARM_TYPE,COUNT,user_id,"
				+ "USER_PROF,IW_ID," + "REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,"
				+ "REMARKS,REPORTED_BY,CALLER_NAME," + "CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,"
				+ "ALARM_DESCRIPTION, CALLER_ORIGIN) values (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?)";

		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(glide_tech_alarm_query);
			int i = 1;

			pstmt.setString(i++, glideAlarm.alarm_id);
			pstmt.setByte(i++, glideAlarm.zoneId);
			pstmt.setInt(i++, glideAlarm.source_id);

			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.ackDate));
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.clearDate));

			pstmt.setInt(i++, glideAlarm.alarm_type);
			pstmt.setShort(i++, glideAlarm.count);
			pstmt.setString(i++, glideAlarm.userId);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "Unknown");
				pstmt.setString(i++, "");
			}

			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.report_time));
			pstmt.setShort(i++, glideAlarm.work_order_priority);
			pstmt.setString(i++, glideAlarm.reported_failure_class);

			pstmt.setString(i++, glideAlarm.UMH_remarks);
			pstmt.setString(i++, glideAlarm.reported_by);
			pstmt.setString(i++, glideAlarm.caller_name);

			pstmt.setString(i++, glideAlarm.caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.caller_time));
			pstmt.setString(i++, glideAlarm.cso_name);
			pstmt.setString(i++, glideAlarm.desc);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			pstmt.setInt(i++, glideAlarm.caller_Origin);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// store to historical database (HIST_JEYE_TECHNICAL_ALARM)
	/* ver 6.26 - MJR94 - new "CALLER_ORIGIN" field */
	/*
	 * ver 6.29 - there is no caller_origin field in the database, caller_origin
	 * should be removed
	 */
	public static void save(Tech_Alarm_JEYE jeyeAlarm, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_JEYES_TECHNICAL_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "START_TIME,ACK_TIME,USER_ID," + "PROBLEM_CODE,END_TIME,USER_PROF," + "IW_ID,REPORT_TIME,"
				+ "WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,REMARKS,"
				+ "REPORTED_BY) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?)";

		Connection conn = null;
		try {
			String user_prof;
			String iw_id;
			if (user_profile != null) {
				user_prof = user_profile.getProfileID();
				iw_id = user_profile.getIwID();
			} else {
				user_prof = "Unknown";
				iw_id = "";
			}

			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;
			pstmt.setString(i++, jeyeAlarm.alarm_id);
			pstmt.setInt(i++, jeyeAlarm.zoneId);
			pstmt.setString(i++, jeyeAlarm.equipment_code);

			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.ackDate));
			pstmt.setString(i++, jeyeAlarm.userId);

			pstmt.setString(i++, jeyeAlarm.problem_code);
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.clearDate));
			pstmt.setString(i++, user_prof);

			pstmt.setString(i++, iw_id);
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.report_time));

			pstmt.setShort(i++, jeyeAlarm.work_order_priority);
			pstmt.setString(i++, jeyeAlarm.failure_class);
			pstmt.setString(i++, jeyeAlarm.remarks);

			pstmt.setString(i++, jeyeAlarm.reported_by);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			// pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_JEYE);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	public static void save(Tech_Alarm_ST st, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_ST_TECHNICAL_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "START_TIME,ACK_TIME,USER_ID," + "ALARM_CODE,ALARM_DESCRIPTION,"
				+ "FAILURE_CLASS, END_TIME,USER_PROF," + "IW_ID,REPORT_TIME,"
				+ "WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,REMARKS,"
				+ "REPORTED_BY) VALUES (?,?,?, ?,?,?, ?,?, ?,?,?, ?,?, ?,?,?, ?)";

		Connection conn = null;
		try {
			String user_prof;
			String iw_id;
			if (user_profile != null) {
				user_prof = user_profile.getProfileID();
				iw_id = user_profile.getIwID();
			} else {
				user_prof = "Unknown";
				iw_id = "";
			}

			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;
			pstmt.setString(i++, st.alarm_id);
			pstmt.setInt(i++, st.zoneId);
			pstmt.setString(i++, st.equipmentId);

			pstmt.setTimestamp(i++, new Timestamp(st.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(st.ackDate));
			pstmt.setString(i++, st.userId);

			pstmt.setString(i++, st.alarmCode);
			pstmt.setString(i++, st.desc);

			pstmt.setString(i++, st.failure_class);
			pstmt.setTimestamp(i++, new Timestamp(st.clearDate));
			pstmt.setString(i++, user_prof);

			pstmt.setString(i++, iw_id);
			pstmt.setTimestamp(i++, new Timestamp(st.report_time));

			pstmt.setShort(i++, st.work_order_priority);
			pstmt.setString(i++, st.reported_failure_class);
			pstmt.setString(i++, st.remarks);

			pstmt.setString(i++, st.reported_by);

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	public static void save(Tech_Alarm_TTDThreshold data, UserProfile user_profile) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_EMAS_TECHNICAL_ALARM(" + "ALARM_ID,ZONE_ID,EQUIP_ID,"
				+ "DATE_TIME,ACK_TIME,END_TIME," + "USER_ID,ALARM_TYPE,Free_Text,"
				+ "USER_PROF,IW_ID) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?)";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, data.alarm_id);
			st.setLong(i++, data.zoneId);
			st.setString(i++, data.equipmentId);

			st.setTimestamp(i++, new java.sql.Timestamp(data.detectDate));
			st.setTimestamp(i++, new java.sql.Timestamp(data.ackTime));
			st.setTimestamp(i++, new java.sql.Timestamp(data.clearDate));

			st.setString(i++, data.userId);
			st.setString(i++, ""); // alarm_type);
			// special for threshold
			st.setString(i++, data.destination + "|" + data.travelTime + "|" + data.thresholdTime); // Free_Text

			if (user_profile != null) {
				st.setString(i++, user_profile.getProfileID());
				st.setString(i++, user_profile.getIwID());
			} else {
				st.setString(i++, "Unknown");
				st.setString(i++, "");
			}

			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static Tech_Alarm[] getHistTechAlarmEMAS(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMAS() START");
		final String query = "select * from dbo.HIST_EMAS_TECHNICAL_ALARM "
				+ "where DATE_TIME >= ? and DATE_TIME <= ? and substr(ALARM_ID,0,2)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.ORIGIN_EMAS);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_EMAS data = new Tech_Alarm_EMAS();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				// append alarm description
				data.desc = DB_Alarm_Desc.getDesc(data);

				// added by Wang Dongyun on 200501024 for UMH
				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				//
				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_EMAS;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_EMASHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMAS() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMAS()

	public static itransport.Tech_Alarm[] getHistTechAlarmEA(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		java.util.Date start = new java.util.Date(startDate);
		java.util.Date end = new java.util.Date(endDate);

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEA() START");
		final String query = "select * from dbo.HIST_EAC_TECHNICAL_ALARM " + "where DATE_TIME >= ? and DATE_TIME <= ?";

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEA() START. start=" + start + ", end=" + end);

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));

			rs = pstmt.executeQuery();
			while (rs.next()) {
				itransport.Tech_Alarm_EA data = new itransport.Tech_Alarm_EA();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarmCode = rs.getInt("ALARM_TYPE");

				data.alarmID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detTime = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.status = Tech_Alarm_Base.EA_STATUS_CLEARED; // all
																	// historical
																	// should
																	// have been
																	// closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				// append alarm description
				data.desc = GlobalVars.ChangeNull(DB_Alarm_Desc.getDesc(data.equipID, data.alarmCode));

				// added by Wang Dongyun on 200501024 for UMH
				// data.UMH_send_flag = "N"; //not used for display
				// data.report_time =
				// GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				// data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");
				//
				// data.reported_failure_class =
				// GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				// data.remarks =
				// GlobalVars.ChangeNull(rs.getString("REMARKS"));
				// data.reported_by =
				// GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				// //
				// /* ver 6.26 - MJR94 - new "Caller_Origin" field*/
				// data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EA;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_EA;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				itransport.Tech_Alarm_EAHelper.insert(alarm.tech_alarm_value, data);
				log.debug("hist_alarm_ea=" + alarm + ", data=" + data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmEA() END. list =" + list.size());
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMAS()

	// added by Wang Dongyun on 20050125 for UMH
	public static Tech_Alarm[] getHistTechAlarmEMASCallIn(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASCallIn() START");
		final String query = "select * from dbo.HIST_UMH_EMAS_TECH_ALARM "
				+ "where DATE_TIME >= ? and DATE_TIME <= ? and substr(ALARM_ID,0,2)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.ORIGIN_CALLIN);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_EMAS data = new Tech_Alarm_EMAS();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.desc = DB_Alarm_Desc.getDesc(data);

				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				data.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = rs.getShort("CALLER_ORIGIN");

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_EAMS_CALLIN;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_EMASHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASCallIn() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMASCallIn()

	//

	// added by Wang Dongyun on 20050126 for UMH
	public static Tech_Alarm[] getHistTechAlarmEMASOPE(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASCallIn() START");
		final String query = "select * from dbo.HIST_UMH_EMAS_TECH_ALARM "
				+ "where DATE_TIME >= ? and DATE_TIME <= ? and upper(ALARM_ID) like ?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, "%" + Tech_Alarm_Base.TECH_ALARM_EMAS_TYPE_OPE + "%");

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_EMAS data = new Tech_Alarm_EMAS();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.desc = DB_Alarm_Desc.getDesc(data);

				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_EAMS_OPE;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_EMASHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASOPE() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMASOPE()

	//

	// added by Wang Dongyun on 20050126 for UMH
	public static Tech_Alarm[] getHistTechAlarmEMASAPP(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASCallIn() START");
		final String query = "select * from dbo.HIST_UMH_EMAS_TECH_ALARM "
				+ "where DATE_TIME >= ? and DATE_TIME <= ? and upper(REPORTED_FAILURE_CLASS)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.TECH_ALARM_EMAS_TYPE_APP);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_EMAS data = new Tech_Alarm_EMAS();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.desc = DB_Alarm_Desc.getDesc(data);

				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_EAMS_APP;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_EMASHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASAPP() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMASAPP()

	//

	// added by Wang Dongyun on 20050126 for UMH
	public static Tech_Alarm[] getHistTechAlarmEMASTAC(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASCallIn() START");
		final String query = "select * from dbo.HIST_UMH_EMAS_TECH_ALARM "
				+ "where DATE_TIME > ? and DATE_TIME < ? and upper(REPORTED_FAILURE_CLASS)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.TECH_ALARM_EMAS_TYPE_TAC);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_EMAS data = new Tech_Alarm_EMAS();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.desc = DB_Alarm_Desc.getDesc(data);

				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_EAMS_TAC;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_EMASHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmEMASOPE() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMASOPE()

	//

	public static Tech_Alarm[] getHistTechAlarmGLIDE(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		Connection opeConn = null; // added by wangdy on 20040903
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		log.debug("DB_His_Tech_Alarm.getHistTechAlarmGLIDE() START");

		final String queryGlide = "select * from dbo.HIST_GLIDE_TECHNICAL_ALARM "
				+ "where START_TIME >= ? and START_TIME <= ? ";

		try {
			conn = DB_Connection.getHistoryConnection();
			// modified by wangdy on 20040903, this should use operational DB
			// glideAlarm.node_id=getNodeID(conn,glideAlarm);
			opeConn = DB_Connection.getOperationConnection();

			pstmt = conn.prepareStatement(queryGlide);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_GLIDE glideAlarm = new Tech_Alarm_GLIDE();
				glideAlarm.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				glideAlarm.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				glideAlarm.alarm_type = rs.getInt("ALARM_TYPE");

				glideAlarm.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				glideAlarm.count = rs.getShort("COUNT");
				glideAlarm.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();

				glideAlarm.glid_userid = (byte) 0; // set empty
				glideAlarm.remarks = ""; // set empty
				glideAlarm.source_id = rs.getInt("GLIDE_SOURCE_ID");

				try {
					glideAlarm.raw_alarm_id = Integer
							.parseInt(glideAlarm.source_id + _dataFormat2.format(glideAlarm.alarm_type));
				} catch (Exception e) {
					ErrorHandling.MiscError("Raw Glide Alarm ID Cannot Be restored, Set as 0", e);
					glideAlarm.raw_alarm_id = 0;
				}

				glideAlarm.status = Tech_Alarm_Base.STATUS_CLOSED; // all
																	// historical
																	// should
																	// have been
																	// closed
				glideAlarm.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				glideAlarm.zoneId = rs.getByte("ZONE_ID");

				// inner search to get node ID into glideAlarm.node_id
				// ----------------------------
				glideAlarm.node_id = getNodeID(opeConn, glideAlarm);

				// append alarm description
				glideAlarm.desc = DB_Alarm_Desc.getDesc(glideAlarm);

				// added by Wang Dongyun on 20050124 for UMH
				glideAlarm.UMH_send_flag = "N"; // not used for display
				glideAlarm.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				glideAlarm.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");// WORD_ORDER_PRIORITY");

				glideAlarm.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				glideAlarm.UMH_remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				glideAlarm.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				//

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				glideAlarm.caller_Origin = Tech_Alarm_Base.TECH_ALARM_GLIDE;

				// convert into Tech_Alarm to send out.
				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_GLIDE;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_GLIDEHelper.insert(alarm.tech_alarm_value, glideAlarm);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmGLIDE() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
			DB_Connection.close(opeConn); // added by wangdy on 20040903
		}
	} // end getHistTechAlarmGLIDE()

	// added by Wang Dongyun on 20050125 for UMH
	public static Tech_Alarm[] getHistTechAlarmGLIDECallIn(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		Connection opeConn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		log.debug("DB_His_Tech_Alarm.getHistTechAlarmGLIDECallIn() START");

		final String queryGlide = "select * from dbo.HIST_UMH_GLIDE_TECH_ALARM "
				+ "where START_TIME >= ? and START_TIME <= ? and substr(ALARM_ID,0,2)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			opeConn = DB_Connection.getOperationConnection();

			pstmt = conn.prepareStatement(queryGlide);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.ORIGIN_CALLIN);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_GLIDE glideAlarm = new Tech_Alarm_GLIDE();
				glideAlarm.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				glideAlarm.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				glideAlarm.alarm_type = rs.getInt("ALARM_TYPE");

				glideAlarm.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				glideAlarm.count = rs.getShort("COUNT");
				glideAlarm.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();

				glideAlarm.glid_userid = (byte) 0; // set empty
				glideAlarm.remarks = ""; // set empty
				glideAlarm.source_id = rs.getInt("GLIDE_SOURCE_ID");

				try {
					glideAlarm.raw_alarm_id = Integer
							.parseInt(glideAlarm.source_id + _dataFormat2.format(glideAlarm.alarm_type));
				} catch (Exception e) {
					ErrorHandling.MiscError("Raw Glide Alarm ID Cannot Be restored, Set as 0", e);
					glideAlarm.raw_alarm_id = 0;
				}

				glideAlarm.status = Tech_Alarm_Base.STATUS_CLOSED; // all
																	// historical
																	// should
																	// have been
																	// closed
				glideAlarm.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				glideAlarm.zoneId = rs.getByte("ZONE_ID");

				// inner search to get node ID into glideAlarm.node_id
				// ----------------------------
				glideAlarm.node_id = getNodeID(opeConn, glideAlarm);

				// append alarm description
				glideAlarm.desc = DB_Alarm_Desc.getDesc(glideAlarm);

				glideAlarm.UMH_send_flag = "N"; // not used for display
				glideAlarm.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				glideAlarm.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");// WORD_ORDER_PRIORITY");

				glideAlarm.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				glideAlarm.UMH_remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				glideAlarm.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				glideAlarm.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				glideAlarm.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				glideAlarm.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				glideAlarm.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				glideAlarm.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				glideAlarm.caller_Origin = rs.getShort("CALLER_ORIGIN");

				// convert into Tech_Alarm to send out.
				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_GLIDE_CALLIN;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_GLIDEHelper.insert(alarm.tech_alarm_value, glideAlarm);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmGLIDECallIn() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
			DB_Connection.close(opeConn);
		}
	} // end getHistTechAlarmGLIDECallIn()

	//

	private static int getNodeID(Connection conn, Tech_Alarm_GLIDE glideAlarm) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		final String querySite = "select NODE_ID from gisdbo.GIS_GLIDE_SITE where SITE_ID = ? ";

		try {
			String siteID = String.valueOf(glideAlarm.source_id);// Tech_Alarm_GLIDE_Item.getSiteID(glideAlarm.source_id);
			ps = conn.prepareStatement(querySite);
			ps.setString(1, siteID);
			rs = ps.executeQuery();
			if (rs.next()) {
				return rs.getInt("NODE_ID");
			} else {
				// if nothing found from querySite
				log.warn("DB_His_Tech_Alarm.getNodeID(), No Node ID Found For Site ID=" + siteID);
				return 0;
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return 0;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static Tech_Alarm[] getHistTechAlarmJEYE(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		log.debug("DB_His_Tech_Alarm.getHistTechAlarmJEYE() START");
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		final String query = "SELECT * from dbo.HIST_JEYES_TECHNICAL_ALARM "
				+ "where START_TIME > ? and START_TIME < ? and substr(ALARM_ID,0,2)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.ORIGIN_JEYE);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_JEYE data = new Tech_Alarm_JEYE();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.equipment_code = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				//

				data.reported_failure_class = data.failure_class;
				data.problem_code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));

				// append alarm description
				try {
					data.desc = DB_UMH_ProblemCode.getDesc_JEye(data.failure_class, data.problem_code);
				} catch (Exception e) {
					log.warn(e.getMessage());
					data.desc = "Unknown";
				}

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_JEYE;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_JEye;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_JEYEHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmJEYE() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmJEYE()

	public static Tech_Alarm[] getHistTechAlarmTTDThreshold(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		log.debug("DB_His_Tech_Alarm.getHistTechAlarmTTDThreshold() START");
		final String query = "select * from dbo.HIST_EMAS_TECHNICAL_ALARM "
				+ "where DATE_TIME >= ? and DATE_TIME <= ? and substr(ALARM_ID,0,2)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.ORIGIN_THRESHOLD);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_TTDThreshold data = new Tech_Alarm_TTDThreshold();

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.zoneId = rs.getByte("ZONE_ID");
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				data.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));

				// free text format is:
				// data.destination+"|"+data.travelTime+"|"+data.thresholdTime);
				// //Free_Text
				String temp = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				retrieveFreetext(data, temp);

				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_THRESHOLD;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_TTDThresholdHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmTTDThreshold() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmEMASCallIn()

	public static void retrieveFreetext(Tech_Alarm_TTDThreshold data, String text) {
		try {
			StringTokenizer st = new StringTokenizer(text, "|");
			data.destination = st.nextToken();
			data.travelTime = Integer.parseInt(st.nextToken());
			data.thresholdTime = Integer.parseInt(st.nextToken());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

//	public static void main(String[] args) {
	// String propertiesFile = args[0];
	// try {
	// if (!Configs.loadProperties(propertiesFile)) { //properties must be
	// loaded before doing anything
	// System.out.println("Load properties file " + propertiesFile +
	// " failed");
	// System.exit(0);
	// }
	// //init database connection before any database operation
	// DB_Connection.init(15, 5);
	// //DB_His_Tech_Alarm.save(new
	// Tech_Alarm_EMAS("1","WDY",0,System.currentTimeMillis(),System.currentTimeMillis(),System.currentTimeMillis(),"0","eqp-1","0","test"));
	// //DB_His_Tech_Alarm.save(new
	// Tech_Alarm_EMAS_Equip("2","WDY",0,System.currentTimeMillis(),System.currentTimeMillis(),System.currentTimeMillis(),"0","eqp-2","0","3.5"));
	// Tech_Alarm_GLIDE glideAlarm = new Tech_Alarm_GLIDE();
	// glideAlarm.alarm_id = "Gl_3272_13";
	// glideAlarm.source_id = 3272;
	// glideAlarm.alarm_type = 13;
	// glideAlarm.frn = "";
	//
	// TSMFault fault = new TSMFault();
	// fault.alarm_id = "3";
	// fault.frn = "f";
	// fault.frn_type = (byte) 0;
	// fault.Submit = (short) 0;
	// fault.traffic_sgnl_id = "123";
	// fault.rpt_Party = "WDY";
	// fault.remark = "test";
	// fault.rpt_time = System.currentTimeMillis();
	// fault.clearDate = System.currentTimeMillis();
	// fault.status = "0";
	//
	// TSMFault_Detail[] d = new TSMFault_Detail[1];
	// d[0] = new TSMFault_Detail("test", "11", "con id",
	// System.currentTimeMillis(), "wk status", "site",
	// System.currentTimeMillis(), //start date
	// System.currentTimeMillis(), "action", (byte) 0); //actin taken
	// fault.detail = d;
	// Tech_Alarm_TSMFault_Callin_Item callin = new
	// Tech_Alarm_TSMFault_Callin_Item(fault);
	// callin.saveToHisDB();
	//
	//
	// glideAlarm.tsm_fault = fault;
	// glideAlarm.zoneId = 1;
	// glideAlarm.status = "CLOSED";
	// glideAlarm.ackDate = 0;
	// glideAlarm.detectDate = System.currentTimeMillis();
	// glideAlarm.clearDate = System.currentTimeMillis();
	// glideAlarm.count = (short) 1;
	// glideAlarm.userId = "IW4";
	// glideAlarm.glid_userid = (byte) 0;
	// glideAlarm.remarks = "";
	// //DB_His_Tech_Alarm.save(fault);
	//
	// DB_ZoneSite.init();
	// Tech_Alarm_GLIDE_Item item = new Tech_Alarm_GLIDE_Item(glideAlarm);
	// item.saveToHisDB();
	// //DB_His_Tech_Alarm.save(new
	// Tech_Alarm_JEYE("4","WDY",0,System.currentTimeMillis(),System.currentTimeMillis(),System.currentTimeMillis(),"0","123"));
	// }
	// catch (Exception e) {
	// e.printStackTrace();
	// }
//	}

	/**
	 * getHistTechAlarmST
	 * 
	 * @param startDate long
	 * @param endDate   long
	 * @return Tech_Alarm[]
	 */
	public static Tech_Alarm[] getHistTechAlarmST(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		log.debug("DB_His_Tech_Alarm.getHistTechAlarmST() START");
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		final String query = "SELECT * from dbo.HIST_ST_TECHNICAL_ALARM " + "where START_TIME > ? and START_TIME < ?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_ST data = new Tech_Alarm_ST();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.UMH_send_flag = "N"; // not used for display
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				//
				data.failure_class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));

				// alarm code is problem code
				data.problem_code = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				// append alarm description
				try {
					if ("LINKFAIL".equals(data.alarmCode))
						data.desc = "Link Failure";
					else
						data.desc = DB_UMH_ProblemCode.getDesc_ST(data.failure_class, data.problem_code);
				} catch (Exception e) {
					log.warn(e.getMessage());
					data.desc = "Unknown";
				}

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_ST;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_STHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmST() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmST()

	// //////////////////////////// ver ERS /////////////////////
	public static Tech_Alarm[] getHistTechAlarmERS(long startDate, long endDate) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		log.debug("DB_His_Tech_Alarm.getHistTechAlarmERS() START");
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();

		final String query = "SELECT * from dbo.HIST_ERS_TECHNICAL_ALARM "
				+ "where DATE_TIME > ? and DATE_TIME < ? and substr(ALARM_ID,0,3)=?";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, Tech_Alarm_Base.ORIGIN_ERS);

			rs = pstmt.executeQuery();
			while (rs.next()) {
				Tech_Alarm_ERS data = new Tech_Alarm_ERS();
				data.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				data.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				data.status = Tech_Alarm_Base.STATUS_CLOSED; // all historical
																// should have
																// been closed

				data.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				data.zoneId = rs.getByte("ZONE_ID");

				data.problem_code = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("FREE_TEXT"));

				data.UMH_send_flag = "N"; // not used for display
				/*
				 * data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME"
				 * )).getTime(); data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");
				 * data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				 * data.failure_class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				 * data.reported_failure_class = GlobalVars.ChangeNull(rs.getString
				 * ("REPORTED_FAILURE_CLASS"));
				 */

				try {
					if (data.equipmentId.equalsIgnoreCase("ERS_IT_CLNK"))
						data.desc = "Link Failure";
					else
						data.desc = DB_Alarm_Desc.getDesc(data);
				} catch (Exception e) {
					log.warn(e.getMessage());
					data.desc = "Unknown";
				}

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = Tech_Alarm_Base.TECH_ALARM_ERS;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_ERSHelper.insert(alarm.tech_alarm_value, data);
				list.add(alarm);
			}
			log.debug("DB_His_Tech_Alarm.getHistTechAlarmERS() END");
			return list.toArray(new Tech_Alarm[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getHistTechAlarmERS()

	// store to historical database (HIST_TCS_TECHNICAL_ALARM)
	public static void save(itransport.Tech_Alarm_TCS alarm) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_TCS_TECHNICAL_ALARM(ALARM_ID,EQUIP_ID,ALARM_CODE,ALARM_TIME,CLEAR_TIME) "
				+ " VALUES (?,?,?,?,?)";
		// ", ?,?,?, ?,?)";
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, alarm.alarmId);
			pstmt.setString(i++, alarm.equipId);
			pstmt.setString(i++, alarm.alarmCode);

			pstmt.setTimestamp(i++, new Timestamp(alarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(alarm.clearDate));

			pstmt.executeUpdate();
			conn.commit();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}
}
