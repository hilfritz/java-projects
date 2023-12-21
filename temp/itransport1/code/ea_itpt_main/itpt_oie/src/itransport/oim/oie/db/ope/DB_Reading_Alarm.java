package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Reading_Alarm_ST;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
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
 * @author Chen Gang
 * @version 1.0
 */

public class DB_Reading_Alarm {
	private static Logger log = Logger.getLogger(DB_Reading_Alarm.class);

	public static void saveFire(Reading_Alarm_Fire data) throws SQLException {
		saveFire_internal(data, Reading_Alarm_Base.ORIGIN_FIRE);
	}

	public static void saveFireCallin(Reading_Alarm_Fire data) throws SQLException {
		saveFire_internal(data, Reading_Alarm_Base.ORIGIN_FIRE_CALLIN);
	}

	public static void savePMCSCallin(Reading_Alarm_PMCS data) throws SQLException {
		savePMCS_internal(data, Reading_Alarm_Base.ORIGIN_PMCS_CALLIN);
	}

	public static void savePMCS(Reading_Alarm_PMCS data) throws SQLException {
		savePMCS_internal(data, Reading_Alarm_Base.ORIGIN_PMCS);
	}

	public static void saveSTCallin(Reading_Alarm_ST data) throws SQLException {
		saveST_internal(data, Reading_Alarm_Base.ORIGIN_ST_CALLIN);
	}

	public static void saveST(Reading_Alarm_ST data) throws SQLException {
		saveST_internal(data, Reading_Alarm_Base.ORIGIN_ST);
	}

	public static void updateCommFields(Reading_Alarm_Fire data) throws SQLException {
		updateCommFields_internal(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	public static void updateCommFields(Reading_Alarm_PMCS data) throws SQLException {
		updateCommFields_internal(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	public static void updateCommFields(Reading_Alarm_ST data) throws SQLException {
		updateCommFields_internal(data.alarm_id, data.UMH_send_flag, data.report_time, data.work_order_priority,
				data.reported_failure_class, data.remarks, data.reported_by, data.caller_name, data.caller_contact_no,
				data.caller_time, data.cso_name);
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	private static void saveFire_internal(Reading_Alarm_Fire data, String origin) throws SQLException {
		final String sql = "INSERT INTO dbo.READING_ALARM(" + "ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,USER_ID,ALARM_CODE," + "Free_Text,STATUS,END_TIME," + "Alarm_Description,ORIGIN,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, ZONE_ID, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?, ?)";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;

			st.setString(i++, data.alarm_id);
			st.setString(i++, data.equipmentId);
			st.setTimestamp(i++, new java.sql.Timestamp(data.detectDate));

			st.setTimestamp(i++, new java.sql.Timestamp(data.ackTime));
			st.setString(i++, data.userId);
			st.setString(i++, data.alarmCode);

			st.setString(i++, data.freeText);
			st.setString(i++, data.status);
			st.setTimestamp(i++, new java.sql.Timestamp(data.clearTime));

			st.setString(i++, data.alarm_description);
			st.setString(i++, origin);

			// added for UMH2, Dec. 15, 2005, CG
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

			st.setByte(i++, data.zoneId);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (origin.equalsIgnoreCase(Reading_Alarm_Base.ORIGIN_FIRE_CALLIN))
				st.setInt(i++, data.caller_Origin);
			else
				st.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_EMAS);
			// //////////////////////////////////////////////////////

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

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	private static void savePMCS_internal(Reading_Alarm_PMCS data, String origin) throws SQLException {
		final String sql = "INSERT INTO dbo.READING_ALARM(" + "ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,USER_ID,ALARM_CODE," + "Free_Text,STATUS,END_TIME," + "Alarm_Description,ORIGIN,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, ZONE_ID, CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?, ?)";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;

			st.setString(i++, data.alarm_id);
			st.setString(i++, data.equipmentId);
			st.setTimestamp(i++, new java.sql.Timestamp(data.detectDate));

			st.setTimestamp(i++, new java.sql.Timestamp(data.ackTime));
			st.setString(i++, data.userId);
			st.setString(i++, data.alarmCode);

			st.setString(i++, data.freeText);
			st.setString(i++, data.status);
			st.setTimestamp(i++, new java.sql.Timestamp(data.clearTime));

			st.setString(i++, data.alarm_description);
			st.setString(i++, origin);

			// added for UMH2, Dec. 15, 2005, CG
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

			st.setByte(i++, data.zoneId);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (origin.equalsIgnoreCase(Reading_Alarm_Base.ORIGIN_PMCS_CALLIN))
				st.setInt(i++, data.caller_Origin);
			else
				st.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_EMAS);
			// //////////////////////////////////////////////////////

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

	private static void saveST_internal(Reading_Alarm_ST data, String origin) throws SQLException {
		final String sql = "INSERT INTO dbo.READING_ALARM(" + "ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,USER_ID,ALARM_CODE," + "Free_Text,STATUS,END_TIME," + "Alarm_Description,ORIGIN,"
				+ "UMH_SEND_FLAG,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME," + "CSO_NAME, ZONE_ID,CALLER_ORIGIN) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;

			st.setString(i++, data.alarm_id);
			st.setString(i++, data.equipmentId);
			st.setTimestamp(i++, new java.sql.Timestamp(data.detectDate));

			st.setTimestamp(i++, new java.sql.Timestamp(data.ackTime));
			st.setString(i++, data.userId);
			st.setString(i++, data.alarmCode);

			st.setString(i++, data.freeText);
			st.setString(i++, data.status);
			st.setTimestamp(i++, new java.sql.Timestamp(data.clearTime));

			st.setString(i++, data.alarm_description);
			st.setString(i++, origin);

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

			st.setByte(i++, data.zoneId);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			if (origin.equalsIgnoreCase(Reading_Alarm_Base.ORIGIN_ST_CALLIN))
				st.setInt(i++, data.caller_Origin);
			else
				st.setInt(i++, Tech_Alarm_Base.UMH_ORIGIN_ST);
			//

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

	public static void updateClearTime(Reading_Alarm_PMCS data) throws SQLException {
		updateClearTime(data.alarm_id, data.clearTime);
	}

	public static void updateClearTime(Reading_Alarm_ST data) throws SQLException {
		updateClearTime(data.alarm_id, data.clearTime);
	}

	public static void updateClearTime(Reading_Alarm_Fire data) throws SQLException {
		updateClearTime(data.alarm_id, data.clearTime);
	}

	private static void updateClearTime(String alarm_id, long clear_time) throws SQLException {
		final String sql = "UPDATE dbo.READING_ALARM SET END_TIME=? WHERE ALARM_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;

			st.setTimestamp(i++, new java.sql.Timestamp(clear_time));
			st.setString(i++, alarm_id);

			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static void delete(String alarm_id) throws SQLException {
		final String sql = "DELETE FROM dbo.READING_ALARM WHERE ALARM_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, alarm_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	private static void updateCommFields_internal(String alarm_id, String send_flag, long report_time,
			byte work_order_priority, String reported_failure_class, String remarks, String reported_by,
			String caller_name, String caller_contact_no, long caller_time, String cso_name) throws SQLException {
		final String query = "UPDATE dbo.READING_ALARM SET UMH_SEND_FLAG=?, REPORT_TIME=?,WORK_ORDER_PRIORITY=?,"
				+ "REPORTED_FAILURE_CLASS=?, REMARKS=?, REPORTED_BY=?,"
				+ "CALLER_NAME=?, CALLER_CONTACT_NO=?, CALLER_TIME=?," + "CSO_NAME=? WHERE ALARM_ID=?";

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getOperationConnection();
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

	public static Reading_Alarm_PMCS[] getAll_PMCS() throws SQLException {
		return getAllPMCS_Internal(Reading_Alarm_Base.ORIGIN_PMCS);
	}

	public static Reading_Alarm_PMCS[] getAll_PMCSCallin() throws SQLException {
		return getAllPMCS_Internal(Reading_Alarm_Base.ORIGIN_PMCS_CALLIN);
	}

	public static Reading_Alarm_ST[] getAll_ST() throws SQLException {
		return getAllST_Internal(Reading_Alarm_Base.ORIGIN_ST);
	}

	public static Reading_Alarm_ST[] getAll_STCallin() throws SQLException {
		return getAllST_Internal(Reading_Alarm_Base.ORIGIN_ST_CALLIN);
	}

	public static Reading_Alarm_Fire[] getAll_Fire() throws SQLException {
		return getAllFire_Internal(Reading_Alarm_Base.ORIGIN_FIRE);
	}

	public static Reading_Alarm_Fire[] getAll_FireCallin() throws SQLException {
		return getAllFire_Internal(Reading_Alarm_Base.ORIGIN_FIRE_CALLIN);
	}

	// getAll return PMCS alarm and also the FireAlarm, remember to change fire
	// alarms back to
	// correct type
	private static Reading_Alarm_PMCS[] getAllPMCS_Internal(String origin) throws SQLException {
		final String sql = "SELECT * From dbo.READING_ALARM WHERE ORIGIN=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_PMCS> list = new LinkedList<Reading_Alarm_PMCS>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setString(i, origin);
			rs = st.executeQuery();

			while (rs.next()) {
				Reading_Alarm_PMCS data = new Reading_Alarm_PMCS();

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				data.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				data.alarm_description = GlobalVars.ChangeNull(rs.getString("Alarm_Description"));

				data.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				data.zoneId = rs.getByte("ZONE_ID");

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				if (origin.equalsIgnoreCase(Reading_Alarm_Base.ORIGIN_PMCS_CALLIN))
					data.caller_Origin = rs.getShort("CALLER_ORIGIN");
				else
					data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;
				// /////////////////////////////////////////////////////

				list.add(data);
			}
			return list.toArray(new Reading_Alarm_PMCS[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	private static Reading_Alarm_ST[] getAllST_Internal(String origin) throws SQLException {
		final String sql = "SELECT * From dbo.READING_ALARM WHERE ORIGIN=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_ST> list = new LinkedList<Reading_Alarm_ST>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setString(i, origin);
			rs = st.executeQuery();

			while (rs.next()) {
				Reading_Alarm_ST data = new Reading_Alarm_ST();

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				data.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				data.alarm_description = GlobalVars.ChangeNull(rs.getString("Alarm_Description"));

				data.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				data.zoneId = rs.getByte("ZONE_ID");

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				if (origin.equalsIgnoreCase(Reading_Alarm_Base.ORIGIN_ST))
					data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_ST;
				else
					data.caller_Origin = rs.getShort("CALLER_ORIGIN");

				list.add(data);
			}
			log.debug("getAllST_Internal origin=" + origin + " list.size=" + list.size());
			return list.toArray(new Reading_Alarm_ST[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	private static Reading_Alarm_Fire[] getAllFire_Internal(String origin) throws SQLException {
		final String sql = "SELECT * From dbo.READING_ALARM WHERE ORIGIN=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_Fire> list = new LinkedList<Reading_Alarm_Fire>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setString(i, origin);
			rs = st.executeQuery();

			while (rs.next()) {
				Reading_Alarm_Fire data = new Reading_Alarm_Fire();

				data.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				data.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				data.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				data.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				data.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				data.freeText = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				data.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				data.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				data.alarm_description = GlobalVars.ChangeNull(rs.getString("Alarm_Description"));

				data.UMH_send_flag = GlobalVars.ChangeNull(rs.getString("UMH_SEND_FLAG"));
				data.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				data.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				data.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				data.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				data.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				data.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				data.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				data.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				data.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				data.zoneId = rs.getByte("ZONE_ID");

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				if (origin.equalsIgnoreCase(Reading_Alarm_Base.ORIGIN_FIRE_CALLIN))
					data.caller_Origin = rs.getShort("CALLER_ORIGIN");
				else
					data.caller_Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;
				// /////////////////////////////////////////////////////

				list.add(data);
			}
			return list.toArray(new Reading_Alarm_Fire[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static void updateClear(Reading_Alarm_ST data) throws SQLException {
		updateClear(data.status, data.clearTime, data.alarm_id);
	}

	public static void updateClear(Reading_Alarm_Fire data) throws SQLException {
		updateClear(data.status, data.clearTime, data.alarm_id);
	}

	public static void updateClear(Reading_Alarm_PMCS data) throws SQLException {
		updateClear(data.status, data.clearTime, data.alarm_id);
	}

	private static void updateClear(String status, long clear_time, String alarm_id) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "update dbo.READING_ALARM set END_TIME=?,STATUS=? where ALARM_ID=?";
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

}
