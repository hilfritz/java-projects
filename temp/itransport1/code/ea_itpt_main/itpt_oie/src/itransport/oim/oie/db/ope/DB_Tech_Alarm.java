package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to store technical alarm in the operational
 * database table TECHNICAL_ALARM.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_ERS;
import itransport.Tech_Alarm_GLIDE;
import itransport.Tech_Alarm_Itpt;
import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_ST;
import itransport.Tech_Alarm_TTDThreshold;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.utils.DB_Connection;
import itransportEA.Tech_Alarm_EA;

public class DB_Tech_Alarm {
	private static Logger log = Logger.getLogger(DB_Tech_Alarm.class);
	private static DecimalFormat _dataFormat2 = new DecimalFormat("00");

	public static void updateStatusAndRemark(String alarm_id, String status_tsm, String remark) throws SQLException {
		final String sql = "UPDATE dbo.TECHNICAL_ALARM SET STATUS_TSM=?,REMARK=? WHERE ALARM_ID=?";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, status_tsm);
			pstmt.setString(2, remark);
			pstmt.setString(3, alarm_id);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	// store to operational database (TECHNICAL_ALARM)
	public static void save(itransport.Tech_Alarm_EA eaAlarm) throws SQLException {
		// ALARM_ID,ZONE_ID,EQUIP_ID,DATE_TIME,ACK_TIME,END_TIME,user_id,ALARM_TYPE,Free_Text
		Connection conn = null;
		PreparedStatement pstmt = null;

		final String iQuery = "insert into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME)" +
				// "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," +
				// "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY," +
				// "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,"+
				// "CALLER_ORIGIN) " +
				"values (?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, eaAlarm.alarmID);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_EA);
			pstmt.setByte(i++, eaAlarm.zoneId);

			pstmt.setString(i++, eaAlarm.equipID);
			pstmt.setInt(i++, 0); // glide_source_id
			pstmt.setString(i++, String.valueOf(eaAlarm.alarmCode));

			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.detTime));
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // COUNT
			pstmt.setString(i++, String.valueOf(eaAlarm.status));

			pstmt.setString(i++, eaAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, ""); // remark

			pstmt.setByte(i++, (byte) 0);
			pstmt.setString(i++, eaAlarm.desc); // desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.clearDate)); // END_TIME

			// added by Wang Dongyun on 20050120 for UMH
			// pstmt.setString(i++, eaAlarm.UMH_send_flag);
			// pstmt.setTimestamp(i++, new Timestamp(eaAlarm.report_time));
			// pstmt.setShort(i++, eaAlarm.work_order_priority);
			//
			// pstmt.setString(i++, eaAlarm.reported_failure_class);
			// pstmt.setString(i++, eaAlarm.remarks);
			// pstmt.setString(i++, eaAlarm.reported_by);
			//
			// pstmt.setString(i++, eaAlarm.caller_name);
			// pstmt.setString(i++, eaAlarm.caller_contact_no);
			// pstmt.setTimestamp(i++, new Timestamp(eaAlarm.caller_time));
			//
			// pstmt.setString(i++, eaAlarm.cso_name);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			// pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_EMAS);

			pstmt.executeUpdate();
			conn.commit();
			log.debug("DB_Tech_Alarm.save = " + pstmt.toString());
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	// store to operational database (TECHNICAL_ALARM)
	public static void save(Tech_Alarm_EMAS emasAlarm) throws SQLException {
		// ALARM_ID,ZONE_ID,EQUIP_ID,DATE_TIME,ACK_TIME,END_TIME,user_id,ALARM_TYPE,Free_Text
		Connection conn = null;
		PreparedStatement pstmt = null;

		final String iQuery = "insert into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME," + "CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, ?,?,?, ?,?,?, ?,?,?,?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, emasAlarm.alarm_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_EMAS);
			pstmt.setByte(i++, emasAlarm.zoneId);

			pstmt.setString(i++, emasAlarm.equipmentId);
			pstmt.setInt(i++, 0); // glide_source_id
			pstmt.setString(i++, emasAlarm.alarmCode);

			pstmt.setString(i++, emasAlarm.freeText);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // COUNT
			pstmt.setString(i++, emasAlarm.status);

			pstmt.setString(i++, emasAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, ""); // remark

			pstmt.setByte(i++, (byte) 0);
			pstmt.setString(i++, emasAlarm.desc); // desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.clearDate)); // END_TIME

			// added by Wang Dongyun on 20050120 for UMH
			pstmt.setString(i++, emasAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.report_time));
			pstmt.setShort(i++, emasAlarm.work_order_priority);

			pstmt.setString(i++, emasAlarm.reported_failure_class);
			pstmt.setString(i++, emasAlarm.remarks);
			pstmt.setString(i++, emasAlarm.reported_by);

			pstmt.setString(i++, emasAlarm.caller_name);
			pstmt.setString(i++, emasAlarm.caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.caller_time));

			pstmt.setString(i++, emasAlarm.cso_name);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_EMAS);

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	// store to operational database (TECHNICAL_ALARM)
	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void saveEMASCallIn(Tech_Alarm_EMAS emasAlarm) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;

		final String iQuery = "insert into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, ?,?,?, ?,?,?, ?,?,?,?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, emasAlarm.alarm_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_EMAS_CALLIN);
			pstmt.setByte(i++, emasAlarm.zoneId);

			pstmt.setString(i++, emasAlarm.equipmentId);
			pstmt.setInt(i++, 0); // glide_source_id
			pstmt.setString(i++, emasAlarm.alarmCode);

			pstmt.setString(i++, emasAlarm.freeText);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // COUNT
			pstmt.setString(i++, emasAlarm.status);

			pstmt.setString(i++, emasAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, ""); // remark

			pstmt.setByte(i++, (byte) 0);
			pstmt.setString(i++, emasAlarm.desc); // desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, emasAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.report_time));
			pstmt.setShort(i++, emasAlarm.work_order_priority);

			pstmt.setString(i++, emasAlarm.reported_failure_class);
			pstmt.setString(i++, emasAlarm.remarks);
			pstmt.setString(i++, emasAlarm.reported_by);

			pstmt.setString(i++, emasAlarm.caller_name);
			pstmt.setString(i++, emasAlarm.caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(emasAlarm.caller_time));

			pstmt.setString(i++, emasAlarm.cso_name);

			pstmt.setInt(i++, emasAlarm.caller_Origin); /*
														 * ver 6.26 - MJR94 - new "Caller_Origin" field
														 */

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	//

	// store to operational database (TECHNICAL_ALARM)
	public static void updateAck(Tech_Alarm_EMAS data) throws SQLException {
		// ALARM_ID,ZONE_ID,EQUIP_ID,DATE_TIME,ACK_TIME,END_TIME,user_id,ALARM_TYPE,Free_Text
		updateAck(data.status, data.ackDate, data.alarm_id);
	}

	public static void updateCommFields(Tech_Alarm_Itpt data) throws SQLException {
		updateCommFields(data.alarmID, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	public static void updateCommFields(Tech_Alarm_TTDThreshold data) throws SQLException {
		updateCommFields(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	// added by Wang Dongyun on 20050120 fro UMH
	public static void updateCommFields(Tech_Alarm_EMAS data) throws SQLException {
		updateCommFields(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	//

	public static void updateCommFields(Tech_Alarm_JEYE data) throws SQLException {
		updateCommFields(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	public static void updateCommFields(Tech_Alarm_ST data) throws SQLException {
		updateCommFields(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	public static void updateCommFields(itransport.Tech_Alarm_EA data) throws SQLException {
		updateCommFields(data.alarmID, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	public static void delete(String alarmID) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement("delete from dbo.TECHNICAL_ALARM where ALARM_ID=?");
			int i = 1;
			pstmt.setString(i++, alarmID);
			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteAll() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.TECHNICAL_ALARM");
			pstmt.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteEMASAlarm() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_EMAS);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteGLIDEAlarm() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_GLIDE);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteSTAlarm() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_ST);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// update to operational database (TECHNICAL_ALARM)
	private static void updateAck(String status, long ack_time, String alarm_id) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "UPDATE dbo.TECHNICAL_ALARM SET ACK_TIME=?,STATUS=? WHERE ALARM_ID=?";
			pstmt = conn.prepareStatement(query);
			int i = 1;

			pstmt.setTimestamp(i++, new Timestamp(ack_time));
			pstmt.setString(i++, status);
			pstmt.setString(i++, alarm_id);

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// added by Wang Dongyun on 20050120 for UMH
	private static void updateCommFields(String alarm_id, String send_flag, long report_time, byte work_order_priority,
			String reported_failure_class, String remarks, String reported_by, String caller_name,
			String caller_contact_no, long caller_time, String cso_name) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "UPDATE dbo.TECHNICAL_ALARM SET UMH_SEND_FLAG=?, REPORT_TIME=?,WORK_ORDER_PRIORITY=?,"
					+ "REPORTED_FAILURE_CLASS=?, REMARKS=?, REPORTED_BY=?,"
					+ "CALLER_NAME=?, CALLER_CONTACT_NO=?, CALLER_TIME=?," + "CSO_NAME=? WHERE ALARM_ID=?";
			pstmt = conn.prepareStatement(query);
			int i = 1;
			pstmt.setString(i++, send_flag);
			pstmt.setTimestamp(i++, new Timestamp(report_time));
			pstmt.setByte(i++, work_order_priority);

			pstmt.setString(i++, reported_failure_class);
			pstmt.setString(i++, remarks);
			pstmt.setString(i++, reported_by);

			pstmt.setString(i++, caller_name);
			pstmt.setString(i++, caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(caller_time));

			pstmt.setString(i++, cso_name);
			pstmt.setString(i++, alarm_id);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void updateClear(Tech_Alarm_EMAS data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarm_id);
	}

	public static void updateClear(Tech_Alarm_GLIDE data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarm_id);
	}

	public static void updateClear(Tech_Alarm_JEYE data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarm_id);
	}

	public static void updateClear(Tech_Alarm_ST data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarm_id);

	}

	public static void updateClear(Tech_Alarm_Itpt data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarmID);
	}

	// //////////////////////////////////////ver ERS///////////////////////////
	public static void updateClear(Tech_Alarm_ERS data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarm_id);
	}

	// /////////////////////////////////////////////////////////////////////////

	// //////////////////////////////////////ver EA///////////////////////////
	public static void updateClear(itransport.Tech_Alarm_EA data) throws SQLException {
		updateClear(String.valueOf(data.status), data.clearDate, data.alarmID);
	}

	// /////////////////////////////////////////////////////////////////////////

	public static void updateClear(Tech_Alarm_TTDThreshold data) throws SQLException {
		updateClear(data.status, data.clearDate, data.alarm_id);
	}

	private static void updateClear(String status, long clear_time, String alarm_id) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "update dbo.TECHNICAL_ALARM set END_TIME=?,STATUS=? where ALARM_ID=?";
			pstmt = conn.prepareStatement(query);
			int i = 1;

			pstmt.setTimestamp(i++, new Timestamp(clear_time));
			pstmt.setString(i++, status);
			pstmt.setString(i++, alarm_id);

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	// store to operational database (TECHNICAL_ALARM)
	public static void save(Tech_Alarm_GLIDE glideAlarm) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;

		final String iQuery = "insert into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, ?,?,?, ?,?,?, ?,?,?,?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);

			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, glideAlarm.alarm_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_GLIDE); // "GL");
			pstmt.setByte(i++, glideAlarm.zoneId);

			pstmt.setString(i++, ""); // equip_id
			pstmt.setInt(i++, glideAlarm.source_id);
			pstmt.setString(i++, "" + glideAlarm.alarm_type);

			pstmt.setString(i++, ""); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.ackDate));

			pstmt.setString(i++, glideAlarm.frn);
			pstmt.setShort(i++, glideAlarm.count);
			pstmt.setString(i++, glideAlarm.status);

			pstmt.setString(i++, glideAlarm.userId);

			// //////////////////////////////////////////
			// save tsm fault field
			// if (glideAlarm.tsm_fault != null) {
			// pstmt.setByte(i++, glideAlarm.tsm_fault.frn_type); //frn_type
			// pstmt.setString(i++, glideAlarm.tsm_fault.traffic_sgnl_id);
			// //sgnl_id

			// pstmt.setString(i++, glideAlarm.tsm_fault.rpt_Party);
			// //rpt_pty_name
			// pstmt.setTimestamp(i++, new
			// Timestamp(glideAlarm.tsm_fault.rpt_time)); //rpt_date
			// pstmt.setString(i++, glideAlarm.tsm_fault.remark); //remark
			// }
			// else {
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0)); // rpt_date
			pstmt.setString(i++, ""); // remark
			// }

			// ///////////////// Yang xiaobo add 01/05/2006///////////////

			pstmt.setByte(i++, glideAlarm.glid_userid);
			pstmt.setString(i++, glideAlarm.desc); // desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.clearDate)); // END_TIME

			// added by Wang Dongyun on 20050120 for UMH
			pstmt.setString(i++, glideAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.report_time));
			pstmt.setShort(i++, glideAlarm.work_order_priority);

			pstmt.setString(i++, glideAlarm.reported_failure_class);
			pstmt.setString(i++, glideAlarm.remarks);
			pstmt.setString(i++, glideAlarm.reported_by);

			pstmt.setString(i++, glideAlarm.caller_name);
			pstmt.setString(i++, glideAlarm.caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.caller_time));

			pstmt.setString(i++, glideAlarm.cso_name);
			//
			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_GLIDE);

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	// store to operational database (TECHNICAL_ALARM)
	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void saveGLIDECallin(Tech_Alarm_GLIDE glideAlarm) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;

		final String iQuery = "INSERT into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME," + "CALLER_ORIGIN) "
				+ /*
					 * ver 6.26 - MJR94 - new "Caller_Origin" field
					 */
				"values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, ?,?,?, ?,?,?, ?,?,?,?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);

			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, glideAlarm.alarm_id);
			pstmt.setString(i++, Tech_Alarm_Base.ORIGIN_GLIDE_CALLIN);
			pstmt.setByte(i++, glideAlarm.zoneId);

			pstmt.setString(i++, ""); // equip_id
			pstmt.setInt(i++, glideAlarm.source_id);
			pstmt.setString(i++, "" + glideAlarm.alarm_type);

			pstmt.setString(i++, ""); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.ackDate));

			pstmt.setString(i++, glideAlarm.frn);
			pstmt.setShort(i++, glideAlarm.count);
			pstmt.setString(i++, glideAlarm.status);

			pstmt.setString(i++, glideAlarm.userId);

			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0)); // rpt_date
			pstmt.setString(i++, ""); // remark

			pstmt.setByte(i++, glideAlarm.glid_userid);
			pstmt.setString(i++, glideAlarm.desc); // desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, glideAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.report_time));
			pstmt.setShort(i++, glideAlarm.work_order_priority);

			pstmt.setString(i++, glideAlarm.reported_failure_class);
			pstmt.setString(i++, glideAlarm.UMH_remarks);
			pstmt.setString(i++, glideAlarm.reported_by);

			pstmt.setString(i++, glideAlarm.caller_name);
			pstmt.setString(i++, glideAlarm.caller_contact_no);
			pstmt.setTimestamp(i++, new Timestamp(glideAlarm.caller_time));
			pstmt.setString(i++, glideAlarm.cso_name);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			pstmt.setInt(i++, glideAlarm.caller_Origin);

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	// update to operational database (TECHNICAL_ALARM)
	public static void updateAck(Tech_Alarm_GLIDE data) throws SQLException {
		updateAck(data.status, data.ackDate, data.alarm_id);
	}

	// added by Wang Dongyun on 20050120 for UMH
	public static void updateCommFields(Tech_Alarm_GLIDE data) throws SQLException {
		updateCommFields(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.UMH_remarks, data.reported_by, data.caller_name,
				data.caller_contact_no, data.caller_time, data.cso_name);
	}

	//

	public static void updateGlideUser(Tech_Alarm_GLIDE data) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "UPDATE dbo.TECHNICAL_ALARM SET glide_user_id=? WHERE ALARM_ID=?";
			pstmt = conn.prepareStatement(query);

			pstmt.setByte(1, data.glid_userid);
			pstmt.setString(2, data.alarm_id);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void saveTTDCallin(Tech_Alarm_TTDThreshold data) throws SQLException {
		final String sql = "INSERT INTO dbo.TECHNICAL_ALARM(" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "START_TIME,ACK_TIME,END_TIME," + "STATUS,EQUIP_ID,COUNT," + "GLIDE_SOURCE_ID,ALARM_DESCRIPTION, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME" + ",CALLER_ORIGIN) "
				+ "VALUES (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ? ,?)";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;

			st.setString(i++, data.alarm_id);
			st.setString(i++, Tech_Alarm_Base.ORIGIN_THRESHOLD_CALLIN);
			st.setByte(i++, data.zoneId);

			st.setTimestamp(i++, new java.sql.Timestamp(data.detectDate));
			st.setTimestamp(i++, new java.sql.Timestamp(data.ackTime));
			st.setTimestamp(i++, new Timestamp(data.clearDate)); // END_TIME

			st.setString(i++, data.status);
			st.setString(i++, data.equipmentId);

			// important, threshold fields special
			st.setInt(i++, data.travelTime); // COUNT
			st.setInt(i++, data.thresholdTime); // GLIDE_SOURCE_ID
			st.setString(i++, data.destination); // ALARM_DESCRIPTION

			// data.destination+","+data.travelTime+","+data.thresholdTime;

			st.setString(i++, data.UMH_send_flag);
			st.setTimestamp(i++, new Timestamp(data.report_time));
			st.setShort(i++, data.work_order_priority);

			st.setString(i++, data.reported_failure_class);
			st.setString(i++, data.remarks);
			st.setString(i++, data.reported_by);

			st.setString(i++, data.caller_name);
			st.setString(i++, data.caller_contact_no);
			st.setTimestamp(i++, new Timestamp(data.caller_time));

			st.setString(i++, data.cso_name);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, data.caller_Origin);

			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static void save(Tech_Alarm_JEYE jeyeAlarm) throws SQLException {
		saveJEye_internal(jeyeAlarm, Tech_Alarm_Base.ORIGIN_JEYE);
	}

	public static void saveJEyeCallin(Tech_Alarm_JEYE jeyeAlarm) throws SQLException {
		saveJEye_internal(jeyeAlarm, Tech_Alarm_Base.ORIGIN_JEYE_CALLIN);
	}

	// /////// Short Tunnel ///////////////
	public static void saveST(Tech_Alarm_ST stAlarm) throws SQLException {
		saveST_internal(stAlarm, Tech_Alarm_Base.ORIGIN_ST);
	}

	public static void saveSTCallin(Tech_Alarm_ST stAlarm) throws SQLException {
		saveST_internal(stAlarm, Tech_Alarm_Base.ORIGIN_ST_CALLIN);
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	private static void saveST_internal(Tech_Alarm_ST stAlarm, String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String iQuery = "INSERT into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, " + "?,?,?, ?,?,?, ?,?,?, ?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, stAlarm.alarm_id);
			pstmt.setString(i++, origin); // "ST");
			pstmt.setByte(i++, stAlarm.zoneId);

			pstmt.setString(i++, stAlarm.equipmentId);
			pstmt.setInt(i++, 0); // source ID
			pstmt.setString(i++, stAlarm.alarmCode); // alarm_type

			pstmt.setString(i++, stAlarm.freeText); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(stAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(stAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // count
			pstmt.setString(i++, stAlarm.status);

			pstmt.setString(i++, stAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, stAlarm.remarks); // remark

			pstmt.setByte(i++, (byte) 0); // glide_user_id
			pstmt.setString(i++, stAlarm.desc); // alarm_desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(stAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, stAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(stAlarm.report_time));
			pstmt.setShort(i++, stAlarm.work_order_priority);

			pstmt.setString(i++, stAlarm.reported_failure_class);
			pstmt.setString(i++, stAlarm.remarks);
			pstmt.setString(i++, stAlarm.reported_by);

			pstmt.setString(i++, stAlarm.caller_name); // CALLER_NAME
			pstmt.setString(i++, stAlarm.caller_contact_no); // CALLER_CONTACT_NO
			pstmt.setTimestamp(i++, new Timestamp(stAlarm.caller_time)); // CALLER_TIME

			pstmt.setString(i++, stAlarm.cso_name); // CSO_NAME
			//
			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (stAlarm.alarm_id.substring(0, 2).equalsIgnoreCase("CI"))
				pstmt.setInt(i++, stAlarm.caller_Origin);
			else
				pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_ST);
			// ////////////////////////////////////////////////////

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void saveItptCallin(itransport.Tech_Alarm_Itpt itptAlarm) throws SQLException {
		saveItpt_internal(itptAlarm, Tech_Alarm_Base.ORIGIN_ITPT_CALLIN);
	}

	private static void saveItpt_internal(itransport.Tech_Alarm_Itpt itptAlarm, String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String iQuery = "INSERT into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, " + "?,?,?, ?,?,?, ?,?,?, ?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, itptAlarm.alarmID);
			pstmt.setString(i++, origin);
			pstmt.setByte(i++, itptAlarm.zoneId);

			pstmt.setString(i++, itptAlarm.equipID);
			pstmt.setInt(i++, 0); // source ID
			pstmt.setString(i++, String.valueOf(itptAlarm.problem_code));

			pstmt.setString(i++, itptAlarm.remarks); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(itptAlarm.detTime));
			pstmt.setTimestamp(i++, new Timestamp(itptAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // count
			pstmt.setString(i++, itptAlarm.status);

			pstmt.setString(i++, itptAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, itptAlarm.remarks); // remark

			pstmt.setByte(i++, (byte) 0); // glide_user_id
			pstmt.setString(i++, itptAlarm.desc); // alarm_desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(itptAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, itptAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(itptAlarm.report_time));
			pstmt.setShort(i++, itptAlarm.work_order_priority);

			pstmt.setString(i++, itptAlarm.reported_failure_class);
			pstmt.setString(i++, itptAlarm.remarks);
			pstmt.setString(i++, itptAlarm.reported_by);

			pstmt.setString(i++, itptAlarm.caller_name); // CALLER_NAME
			pstmt.setString(i++, itptAlarm.caller_contact_no); // CALLER_CONTACT_NO
			pstmt.setTimestamp(i++, new Timestamp(itptAlarm.caller_time)); // CALLER_TIME

			pstmt.setString(i++, itptAlarm.cso_name); // CSO_NAME
			//
			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (itptAlarm.alarmID.substring(0, 2).equalsIgnoreCase("CI"))
				pstmt.setInt(i++, itptAlarm.caller_Origin);
			else
				pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_ITRANSPORT);
			// ////////////////////////////////////////////////////

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void saveEACallin(itransport.Tech_Alarm_EA eaAlarm) throws SQLException {
		if (EquipmentClassifier.isEAEquipment(eaAlarm.failureClass))
			saveEA_internal(eaAlarm, Tech_Alarm_Base.ORIGIN_EA_CALLIN);
		else
			saveEA_internal(eaAlarm, Tech_Alarm_Base.ORIGIN_PGS_CALLIN);
	}

	private static void saveEA_internal(itransport.Tech_Alarm_EA eaAlarm, String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String iQuery = "INSERT into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, " + "?,?,?, ?,?,?, ?,?,?, ?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, eaAlarm.alarmID);
			pstmt.setString(i++, origin); // "EA");
			pstmt.setByte(i++, eaAlarm.zoneId);

			pstmt.setString(i++, eaAlarm.equipID);
			pstmt.setInt(i++, 0); // source ID
			pstmt.setString(i++, String.valueOf(eaAlarm.alarmCode)); // alarm_type

			pstmt.setString(i++, eaAlarm.remarks); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.detTime));
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // count
			pstmt.setString(i++, String.valueOf(eaAlarm.status));

			pstmt.setString(i++, eaAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, eaAlarm.remarks); // remark

			pstmt.setByte(i++, (byte) 0); // glide_user_id
			pstmt.setString(i++, eaAlarm.desc); // alarm_desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, eaAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.report_time));
			pstmt.setShort(i++, eaAlarm.work_order_priority);

			pstmt.setString(i++, eaAlarm.reported_failure_class);
			pstmt.setString(i++, eaAlarm.remarks);
			pstmt.setString(i++, eaAlarm.reported_by);

			pstmt.setString(i++, eaAlarm.caller_name); // CALLER_NAME
			pstmt.setString(i++, eaAlarm.caller_contact_no); // CALLER_CONTACT_NO
			pstmt.setTimestamp(i++, new Timestamp(eaAlarm.caller_time)); // CALLER_TIME

			pstmt.setString(i++, eaAlarm.cso_name); // CSO_NAME
			//
			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (eaAlarm.alarmID.substring(0, 2).equalsIgnoreCase("CI"))
				pstmt.setInt(i++, eaAlarm.caller_Origin);
			else
				pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_EA);
			// ////////////////////////////////////////////////////

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// ///////////////////////////////////////////////ver
	// ERS///////////////////////////////////
	public static void saveERS(Tech_Alarm_ERS ersAlarm) throws SQLException {
		saveERS_internal(ersAlarm, Tech_Alarm_Base.ORIGIN_ERS);
	}

	private static void saveERS_internal(Tech_Alarm_ERS ersAlarm, String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String iQuery = "INSERT into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, " + "?,?,?, ?,?,?, ?,?,?, ?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, ersAlarm.alarm_id);
			pstmt.setString(i++, origin); // "ERS");
			pstmt.setByte(i++, ersAlarm.zoneId);

			pstmt.setString(i++, ersAlarm.equipmentId);
			pstmt.setInt(i++, 0); // source ID
			pstmt.setString(i++, ersAlarm.alarmCode); // alarm_type

			pstmt.setString(i++, ersAlarm.freeText); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(ersAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(ersAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // count
			pstmt.setString(i++, ersAlarm.status);

			pstmt.setString(i++, ersAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, ersAlarm.remarks); // remark

			pstmt.setByte(i++, (byte) 0); // glide_user_id
			pstmt.setString(i++, ersAlarm.desc); // alarm_desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(ersAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, ersAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(ersAlarm.report_time));
			pstmt.setShort(i++, ersAlarm.work_order_priority);

			pstmt.setString(i++, ersAlarm.reported_failure_class);
			pstmt.setString(i++, ersAlarm.remarks);
			pstmt.setString(i++, ersAlarm.reported_by);

			pstmt.setString(i++, ersAlarm.caller_name); // CALLER_NAME
			pstmt.setString(i++, ersAlarm.caller_contact_no); // CALLER_CONTACT_NO
			pstmt.setTimestamp(i++, new Timestamp(ersAlarm.caller_time)); // CALLER_TIME

			pstmt.setString(i++, ersAlarm.cso_name); // CSO_NAME
			//

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// /////////////////////////////////////End ERS///////////////////////////

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	private static void saveJEye_internal(Tech_Alarm_JEYE jeyeAlarm, String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String iQuery = "INSERT into dbo.TECHNICAL_ALARM (" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "EQUIP_ID,GLIDE_SOURCE_ID,ALARM_TYPE," + "Free_Text,START_TIME,ACK_TIME," + "FRN,COUNT,STATUS,"
				+ "user_id,FRN_TYPE,SGNL_ID," + "RPT_PTY_NAME,RPT_DATE,REMARK,"
				+ "GLIDE_user_id,ALARM_DESCRIPTION,STATUS_TSM," + "END_TIME, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?, " + "?,?,?, ?,?,?, ?,?,?, ?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			conn.setAutoCommit(false);
			pstmt = conn.prepareStatement(iQuery);
			int i = 1;

			pstmt.setString(i++, jeyeAlarm.alarm_id);
			pstmt.setString(i++, origin);
			pstmt.setByte(i++, jeyeAlarm.zoneId);

			pstmt.setString(i++, jeyeAlarm.equipment_code);
			pstmt.setInt(i++, 0); // glide source ID
			pstmt.setString(i++, jeyeAlarm.problem_code); // alarm_type

			pstmt.setString(i++, jeyeAlarm.failure_class); // Free_Text
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.detectDate));
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.ackDate));

			pstmt.setString(i++, ""); // FRN
			pstmt.setInt(i++, 0); // count
			pstmt.setString(i++, jeyeAlarm.status);

			pstmt.setString(i++, jeyeAlarm.userId);
			pstmt.setByte(i++, (byte) 0); // frn_type
			pstmt.setString(i++, ""); // sgnl_id

			pstmt.setString(i++, ""); // rpt_pty_name
			pstmt.setTimestamp(i++, new Timestamp(0l)); // rpt_date
			pstmt.setString(i++, jeyeAlarm.remarks); // remark

			pstmt.setByte(i++, (byte) 0); // glide_user_id
			pstmt.setString(i++, jeyeAlarm.desc); // alarm_desc
			pstmt.setString(i++, ""); // status_tsm

			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.clearDate)); // END_TIME

			pstmt.setString(i++, jeyeAlarm.UMH_send_flag);
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.report_time));
			pstmt.setShort(i++, jeyeAlarm.work_order_priority);

			pstmt.setString(i++, jeyeAlarm.reported_failure_class);
			pstmt.setString(i++, jeyeAlarm.remarks);
			pstmt.setString(i++, jeyeAlarm.reported_by);

			pstmt.setString(i++, jeyeAlarm.caller_name); // CALLER_NAME
			pstmt.setString(i++, jeyeAlarm.caller_contact_no); // CALLER_CONTACT_NO
			pstmt.setTimestamp(i++, new Timestamp(jeyeAlarm.caller_time)); // CALLER_TIME

			pstmt.setString(i++, jeyeAlarm.cso_name); // CSO_NAME
			//
			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (jeyeAlarm.alarm_id.substring(0, 2).equalsIgnoreCase("CI"))
				pstmt.setInt(i++, jeyeAlarm.caller_Origin);
			else
				pstmt.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_JEYE);
			// ///////////////////////////////////////////////////////////

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// update to operational database (TECHNICAL_ALARM)
	public static void updateAck(Tech_Alarm_JEYE data) throws SQLException {
		updateAck(data.status, data.ackDate, data.alarm_id);
	}

	public static void updateAck(Tech_Alarm_ST data) throws SQLException {
		updateAck(data.status, data.ackDate, data.alarm_id);
	}

	// public static TSMFault[] getTSMFault() throws SQLException {
	// Connection conn = null;
	// PreparedStatement pstmt = null;
	// ResultSet rs = null;
	// List temp = new LinkedList();
	// TSMFault fault = new TSMFault();
	//
	// String tsmCallin = Tech_Alarm_Base.ORIGIN_TSM_FAULT_ITRANSPORT;
	// String tsmRIMS = Tech_Alarm_Base.ORIGIN_TSM_FAULT_RIMS_TLMTP;
	//
	// final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN='" +
	// tsmCallin + "'" + " or ORIGIN='" + tsmRIMS + "'";
	// try {
	// conn = DB_Connection.getOperationConnection();
	// pstmt = conn.prepareStatement(sql);
	// rs = pstmt.executeQuery();
	//
	// while (rs.next()) {
	// fault = new TSMFault();
	// fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
	// fault.frn = GlobalVars.ChangeNull(rs.getString("FRN"));
	// fault.frn_type = rs.getByte("FRN_TYPE");
	//
	// fault.Submit = 0;
	// fault.traffic_sgnl_id = GlobalVars.ChangeNull(rs.getString("SGNL_ID"));
	// fault.rpt_Party = GlobalVars.ChangeNull(rs.getString("RPT_PTY_NAME"));
	//
	// fault.remark = GlobalVars.ChangeNull(rs.getString("REMARK"));
	// fault.clearDate =
	// GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
	// fault.rpt_time =
	// GlobalVars.ChangeNull(rs.getTimestamp("RPT_DATE")).getTime();
	//
	// fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
	// fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
	// fault.status_tsm = GlobalVars.ChangeNull(rs.getString("STATUS_TSM"));
	//
	// fault.zoneId = rs.getByte("ZONE_ID");
	//
	// fault.detail = getTSMFaultDetail(conn, fault.alarm_id);
	// temp.add(fault);
	// }
	// return (TSMFault[]) temp.toArray(new TSMFault[0]);
	// }
	// catch (SQLException e) {
	// throw e;
	// }
	// finally {
	// DB_Connection.close(rs);
	// DB_Connection.close(pstmt);
	// DB_Connection.closeOpe(conn);
	// }
	// }

	public static itransport.Tech_Alarm_Itpt[] getTechAlarmItptCallin() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_Itpt> temp = new LinkedList<Tech_Alarm_Itpt>();
		itransport.Tech_Alarm_Itpt fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_ITPT_CALLIN);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new itransport.Tech_Alarm_Itpt();
				fault.alarmID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.detTime = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				// added by Wang Dongyun on 20050124 for UMH
				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_ITRANSPORT;

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_Itpt[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static itransportEA.Tech_Alarm_EA[] getTechAlarmEA() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_EA> temp = new LinkedList<Tech_Alarm_EA>();
		itransportEA.Tech_Alarm_EA fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_EA);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new itransportEA.Tech_Alarm_EA();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				fault.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				// added by Wang Dongyun on 20050124 for UMH
				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EA;

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_EA[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static Tech_Alarm_EMAS[] getTechAlarmEMAS() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_EMAS> temp = new LinkedList<Tech_Alarm_EMAS>();
		Tech_Alarm_EMAS fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_EMAS);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new Tech_Alarm_EMAS();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				fault.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				// added by Wang Dongyun on 20050124 for UMH
				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_EMAS[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	public static Tech_Alarm_EMAS[] getTechAlarmEMASCallIn() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_EMAS> temp = new LinkedList<Tech_Alarm_EMAS>();
		Tech_Alarm_EMAS fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_EMAS_CALLIN);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new Tech_Alarm_EMAS();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));

				fault.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = rs.getShort("CALLER_ORIGIN");

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_EMAS[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	//

	public static Tech_Alarm_TTDThreshold[] getTechAlarmTTDThreshold() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_TTDThreshold> temp = new LinkedList<Tech_Alarm_TTDThreshold>();
		Tech_Alarm_TTDThreshold fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_THRESHOLD);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new Tech_Alarm_TTDThreshold();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();

				fault.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));

				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				// important, threshold fields special
				fault.travelTime = rs.getInt("COUNT");
				fault.thresholdTime = rs.getInt("GLIDE_SOURCE_ID");
				fault.destination = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_TTDThreshold[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static Tech_Alarm_TTDThreshold[] getTechAlarmTTDThresholdCallin() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_TTDThreshold> temp = new LinkedList<Tech_Alarm_TTDThreshold>();
		Tech_Alarm_TTDThreshold fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_THRESHOLD_CALLIN);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new Tech_Alarm_TTDThreshold();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();

				fault.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));

				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				// important, threshold fields special
				fault.travelTime = rs.getInt("COUNT");
				fault.thresholdTime = rs.getInt("GLIDE_SOURCE_ID");
				fault.destination = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = rs.getShort("CALLER_ORIGIN");

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_TTDThreshold[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static Tech_Alarm_GLIDE[] getTechAlarmGLIDE() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_GLIDE> list = new LinkedList<Tech_Alarm_GLIDE>();

		Tech_Alarm_GLIDE fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_GLIDE);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new Tech_Alarm_GLIDE();

				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.source_id = rs.getInt("GLIDE_SOURCE_ID");
				String alarmType = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				fault.alarm_type = Integer.parseInt(alarmType);

				try {
					fault.raw_alarm_id = Integer.parseInt(fault.source_id + _dataFormat2.format(fault.alarm_type));
				} catch (Exception e) {
					ErrorHandling.DBError(
							"Raw Glide Alarm ID Cannot Be Restored For Alarm ID=" + fault.alarm_id + ", Set as 0", e);
					fault.raw_alarm_id = 0;
				}

				fault.frn = GlobalVars.ChangeNull(rs.getString("FRN"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));

				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.count = rs.getShort("COUNT");
				fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				fault.glid_userid = rs.getByte("GLIDE_user_id");

				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				// added by Wang Dongyun on 20040124 for UMH
				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.UMH_remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_GLIDE;
				//
				list.add(fault);
			}
			return list.toArray(new Tech_Alarm_GLIDE[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	public static Tech_Alarm_GLIDE[] getTechAlarmGLIDECallIn() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_GLIDE> list = new LinkedList<Tech_Alarm_GLIDE>();

		Tech_Alarm_GLIDE fault = null;
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_GLIDE_CALLIN);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				fault = new Tech_Alarm_GLIDE();

				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.source_id = rs.getInt("GLIDE_SOURCE_ID");
				String alarmType = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				fault.alarm_type = Integer.parseInt(alarmType);

				fault.raw_alarm_id = 0;

				fault.frn = GlobalVars.ChangeNull(rs.getString("FRN"));
				fault.zoneId = rs.getByte("ZONE_ID");
				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));

				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.count = rs.getShort("COUNT");
				fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				fault.glid_userid = rs.getByte("GLIDE_user_id");

				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.UMH_remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				fault.caller_Origin = rs.getShort("CALLER_ORIGIN");

				list.add(fault);
			}
			return list.toArray(new Tech_Alarm_GLIDE[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static Tech_Alarm_JEYE[] getTechAlarmJEYE() throws SQLException {
		return getTechAlarmJEYE_internal(Tech_Alarm_Base.ORIGIN_JEYE);
	}

	public static Tech_Alarm_JEYE[] getTechAlarmJEYECallin() throws SQLException {
		return getTechAlarmJEYE_internal(Tech_Alarm_Base.ORIGIN_JEYE_CALLIN);
	}

	public static Tech_Alarm_ST[] getTechAlarmST() throws SQLException {
		return getTechAlarmST_internal(Tech_Alarm_Base.ORIGIN_ST);
	}

	public static Tech_Alarm_ST[] getTechAlarmSTCallin() throws SQLException {
		return getTechAlarmST_internal(Tech_Alarm_Base.ORIGIN_ST_CALLIN);
	}

	private static Tech_Alarm_ST[] getTechAlarmST_internal(String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_ST> temp = new LinkedList<Tech_Alarm_ST>();
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, origin);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Tech_Alarm_ST fault = new Tech_Alarm_ST();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				fault.zoneId = rs.getByte("ZONE_ID");

				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				fault.problem_code = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				fault.failure_class = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				if (origin.equalsIgnoreCase(Tech_Alarm_Base.ORIGIN_ST))
					fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_ST;
				else
					fault.caller_Origin = rs.getShort("CALLER_ORIGIN");

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_ST[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static Tech_Alarm_JEYE[] getTechAlarmJEYE_internal(String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_JEYE> temp = new LinkedList<Tech_Alarm_JEYE>();
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, origin);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Tech_Alarm_JEYE fault = new Tech_Alarm_JEYE();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				fault.zoneId = rs.getByte("ZONE_ID");

				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipment_code = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				fault.problem_code = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				fault.failure_class = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				if (origin.equalsIgnoreCase(Tech_Alarm_Base.ORIGIN_JEYE))
					fault.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_JEYE;
				else
					fault.caller_Origin = rs.getShort("CALLER_ORIGIN");

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_JEYE[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void save(Tech_Alarm_TTDThreshold data) throws SQLException {
		final String sql = "INSERT INTO dbo.TECHNICAL_ALARM(" + "ALARM_ID,ORIGIN,ZONE_ID,"
				+ "START_TIME,ACK_TIME,END_TIME," + "STATUS,EQUIP_ID,COUNT," + "GLIDE_SOURCE_ID,ALARM_DESCRIPTION, "
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, CALLER_ORIGIN) "
				+ "VALUES (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?)";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;

			st.setString(i++, data.alarm_id);
			st.setString(i++, Tech_Alarm_Base.ORIGIN_THRESHOLD);
			st.setByte(i++, data.zoneId);

			st.setTimestamp(i++, new java.sql.Timestamp(data.detectDate));
			st.setTimestamp(i++, new java.sql.Timestamp(data.ackTime));
			st.setTimestamp(i++, new Timestamp(data.clearDate)); // END_TIME

			st.setString(i++, data.status);
			st.setString(i++, data.equipmentId);

			// important, threshold fields special
			st.setInt(i++, data.travelTime); // COUNT
			st.setInt(i++, data.thresholdTime); // GLIDE_SOURCE_ID
			st.setString(i++, data.destination); // ALARM_DESCRIPTION

			// data.destination+","+data.travelTime+","+data.thresholdTime;

			st.setString(i++, data.UMH_send_flag);
			st.setTimestamp(i++, new Timestamp(data.report_time));
			st.setShort(i++, data.work_order_priority);

			st.setString(i++, data.reported_failure_class);
			st.setString(i++, data.remarks);
			st.setString(i++, data.reported_by);

			st.setString(i++, data.caller_name);
			st.setString(i++, data.caller_contact_no);
			st.setTimestamp(i++, new Timestamp(data.caller_time));

			st.setString(i++, data.cso_name);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_EMAS);

			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	// //////////////////////////////////////ver ERS////////////////////////////
	public static Tech_Alarm_ERS[] getTechAlarmERS() throws SQLException {
		return getTechAlarmERS_internal(Tech_Alarm_Base.ORIGIN_ERS);
	}

	private static Tech_Alarm_ERS[] getTechAlarmERS_internal(String origin) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Tech_Alarm_ERS> temp = new LinkedList<Tech_Alarm_ERS>();
		final String sql = "SELECT * from dbo.TECHNICAL_ALARM where ORIGIN=?";

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, origin);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Tech_Alarm_ERS fault = new Tech_Alarm_ERS();
				fault.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				fault.userId = GlobalVars.ChangeNull(rs.getString("user_id"));
				fault.zoneId = rs.getByte("ZONE_ID");

				fault.ackDate = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				fault.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				fault.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				fault.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				fault.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				fault.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));

				fault.problem_code = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				fault.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_TYPE"));
				fault.failure_class = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARK"));

				fault.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				fault.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				fault.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				fault.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				fault.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				fault.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				fault.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				fault.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				fault.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				fault.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				temp.add(fault);
			}
			return temp.toArray(new Tech_Alarm_ERS[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void deleteERSAlarm() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("DELETE from dbo.TECHNICAL_ALARM where ORIGIN=?");
			pstmt.setString(1, Tech_Alarm_Base.ORIGIN_ERS);
			pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// /////////////////////////////////end ERS
	// Module///////////////////////////////////////

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static String[] getCallerOrigin() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		String[] returnStruct = null;
		String origin_desc;
		int origin_id;

		log.debug("DB_Tech_Alarm.getCallerOrigin() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select ORIGIN_ID, ORIGIN_DESC from DBO.ALARM_CALLER_ORIGIN ORDER BY ORIGIN_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<String> ori = new LinkedList<String>();
			while (rs.next()) {
				origin_id = rs.getInt("ORIGIN_ID");
				origin_desc = GlobalVars.ChangeNull(rs.getString("ORIGIN_DESC"));

				ori.add(origin_id + " - " + origin_desc);
			}
			if (ori.size() != 0) {
				returnStruct = ori.toArray(new String[0]);
			} else {
				returnStruct = new String[0];
			}
			log.debug("DB_Tech_Alarm.getCallerOrigin() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getCallerOrigin()

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static int getOrigin_ID(String origin) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT ORIGIN_ID FROM DBO.ALARM_CALLER_ORIGIN WHERE ORIGIN_DESC=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, origin);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int temp = rs.getInt("ORIGIN_ID");
				log.debug("getOrigin_ID=" + temp + ", ORIGIN_DESC=" + origin);
				return temp;
			} else {
				throw new SQLException("No REF_POINT Found For ORIGIN_DESC=" + origin);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static String getOrigin_Desc(int origin_id) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT ORIGIN_DESC FROM DBO.ALARM_CALLER_ORIGIN WHERE ORIGIN_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, origin_id);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				String temp = rs.getString("ORIGIN_DESC");
				log.debug("getOrigin_Desc=" + temp + ", ORIGIN_ID=" + origin_id);
				return temp;
			} else {
				throw new SQLException("No REF_POINT Found For ORIGIN_ID=" + origin_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// public static void main(String[] args) throws Exception {
	// String propertiesFile = args[0];
	// try {
	// if (!Configs.loadProperties(propertiesFile)) { // properties must be
	// // loaded before
	// // doing anything
	// System.out.println("Load properties file " + propertiesFile
	// + " failed");
	// System.exit(0);
	// }
	// // init database connection before any database operation
	// GlobalVars.initDBPools();
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// java.util.Calendar cal = java.util.Calendar.getInstance();
	// java.util.Date date = cal.getTime();
	// long end = date.getTime();
	//
	// cal.add(cal.DAY_OF_MONTH, -10);
	// date = cal.getTime();
	// long start = date.getTime();
	//
	// Reading_Alarm[] ret = ReadingAlarmHandling.getHisRreadingAlarmList(
	// start, end);
	// for (int i = 0; i < ret.length; i++)
	// System.out.println(ret[i].toString());
	// // Tech_Alarm_EMAS fault = new
	// //
	// Tech_Alarm_EMAS("1","wdy",(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),0l,"S","eqt_1","A","test");
	// // DB_Tech_Alarm.save(fault);
	// // DB_Tech_Alarm.updateAck(fault);
	// // Tech_Alarm_EMAS_Equip fault = new
	// //
	// Tech_Alarm_EMAS_Equip("2","wdy",(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),0l,"a","eqt_2","T","test");
	// // DB_Tech_Alarm.save(fault);
	// // DB_Tech_Alarm.updateAck(fault);
	// // Tech_Alarm_GLIDE fault = new Tech_Alarm_GLIDE(
	// // "no use1", 1, 1,
	// // 1, "", new TSMFault(),
	// // (byte) 1, "a", System.currentTimeMillis(),
	// // System.currentTimeMillis(), 0l, (short) 0,
	// // "wdy", (byte) 0, (short) 0,
	// // "test", "status");
	// // DB_Tech_Alarm.save(fault);
	// // DB_Tech_Alarm.getTechAlarmTTDThreshold();
	// // DB_Tech_Alarm.updateAck(fault);
	//
	// // TSMFault_Detail[] dfault = new TSMFault_Detail[1];
	// // dfault[0] = new TSMFault_Detail();
	// // dfault[0].action_taken = "test";
	// // dfault[0].component_type = "test";
	// // dfault[0].control_id = "11";
	// // dfault[0].control_notify_date = System.currentTimeMillis();
	// // dfault[0].eqt_fault_ind = (byte) 0;
	// // dfault[0].fault_one_site = "test";
	// // TSMFault tsmfault = new TSMFault("nouse2", "frn no use", (byte)
	// // 1, (short) 0, "11", "rpt party", "remark", 0l,
	// // System.currentTimeMillis(),
	// // "status", "tsm", "user id", (byte) 0, dfault);
	// // DB_Tech_Alarm.save(tsmfault,
	// // Tech_Alarm_Base.ORIGIN_TSM_FAULT_ITRANSPORT);
	//
	// // Tech_Alarm_JEYE fault = new Tech_Alarm_JEYE("id5",
	// // "wdy",
	// // (byte) 0,
	// // System.currentTimeMillis(),
	// // System.currentTimeMillis(),
	// // System.currentTimeMillis(),
	// // "status",
	// // "eqt code0l",
	// // "fc 01",
	// // "pcode 01",
	// // "eqt_attr01",
	// // "desc",
	// // "UMH_send_flag",
	// // System.currentTimeMillis(),//long report_time;
	// // (byte)01,//work_order_priority
	// // "report fc",
	// // "remarks",
	// // "reported_by",
	// // "caller_name",
	// // "caller_contact_no",
	// // System.currentTimeMillis(),//caller_time
	// // "cso_name",
	// // false//dup
	// // );
	// // DB_Tech_Alarm.save(fault);
	// // DB_Tech_Alarm.updateAck(fault);
	// } catch (Exception e) {
	// e.printStackTrace();
	// } finally {
	// }
	// }

}
