package itransport.oim.oie.db.his.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Reading_Alarm_ST;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.iw.UserProfile;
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
 * @author not attributable
 * @version 1.0
 */

public class DB_Hist_UMH_Reading_Alarm {

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void save(Reading_Alarm_Fire data, UserProfile user_profile) throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_READING_ALARM(ALARM_ID,EQUIP_ID,DATE_TIME,ACK_TIME,USER_ID,ALARM_CODE,FREE_TEXT,CLOSE_TIME,USER_PROF,IW_ID,REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "ALARM_DESCRIPTION,CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,ORIGIN, ZONE_ID, CALLER_ORIGIN) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, data.alarm_id);
			st.setString(i++, data.equipmentId);
			st.setTimestamp(i++, new Timestamp(data.detectDate));

			st.setTimestamp(i++, new Timestamp(data.ackTime));
			st.setString(i++, data.userId);
			st.setString(i++, data.alarmCode);

			st.setString(i++, data.freeText);
			st.setTimestamp(i++, new Timestamp(data.clearTime));
			st.setString(i++, user_profile.getProfileID());

			st.setString(i++, user_profile.getIwID());
			st.setTimestamp(i++, new Timestamp(data.report_time));
			st.setLong(i++, data.work_order_priority);

			st.setString(i++, data.reported_failure_class);
			st.setString(i++, data.remarks);
			st.setString(i++, data.reported_by);

			st.setString(i++, data.alarm_description);
			st.setString(i++, data.caller_name);
			st.setString(i++, data.caller_contact_no);

			st.setTimestamp(i++, new Timestamp(data.caller_time));
			st.setString(i++, data.cso_name);
			st.setString(i++, Reading_Alarm_Base.ORIGIN_FIRE_CALLIN);

			st.setByte(i++, data.zoneId);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, data.caller_Origin);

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

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void save(Reading_Alarm_PMCS data, UserProfile user_profile) throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_READING_ALARM(ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,USER_ID,ALARM_CODE," + "FREE_TEXT,CLOSE_TIME,USER_PROF,"
				+ "IW_ID,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "ALARM_DESCRIPTION,CALLER_NAME,CALLER_CONTACT_NO," + "CALLER_TIME,CSO_NAME,ORIGIN, "
				+ "ZONE_ID, CALLER_ORIGIN) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, data.alarm_id);
			st.setString(i++, data.equipmentId);
			st.setTimestamp(i++, new Timestamp(data.detectDate));

			st.setTimestamp(i++, new Timestamp(data.ackTime));
			st.setString(i++, data.userId);
			st.setString(i++, data.alarmCode);

			st.setString(i++, data.freeText);
			st.setTimestamp(i++, new Timestamp(data.clearTime));
			st.setString(i++, user_profile.getProfileID());

			st.setString(i++, user_profile.getIwID());
			st.setTimestamp(i++, new Timestamp(data.report_time));
			st.setLong(i++, data.work_order_priority);

			st.setString(i++, data.reported_failure_class);
			st.setString(i++, data.remarks);
			st.setString(i++, data.reported_by);

			st.setString(i++, data.alarm_description);
			st.setString(i++, data.caller_name);
			st.setString(i++, data.caller_contact_no);

			st.setTimestamp(i++, new Timestamp(data.caller_time));
			st.setString(i++, data.cso_name);
			st.setString(i++, Reading_Alarm_Base.ORIGIN_PMCS_CALLIN);

			st.setByte(i++, data.zoneId);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, data.caller_Origin);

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

	public static Reading_Alarm_Fire[] getFires(long startTime, long endTime) throws SQLException {
		String sql = "SELECT * FROM dbo.HIST_UMH_READING_ALARM WHERE ORIGIN=? AND DATE_TIME>=? AND DATE_TIME<=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_Fire> list = new LinkedList<Reading_Alarm_Fire>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, Reading_Alarm_Base.ORIGIN_FIRE_CALLIN);

			st.setTimestamp(2, new java.sql.Timestamp(startTime));
			st.setTimestamp(3, new java.sql.Timestamp(endTime));

			rs = st.executeQuery();
			while (rs.next()) {
				Reading_Alarm_Fire ret = new Reading_Alarm_Fire();
				ret.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				ret.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				ret.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				ret.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				ret.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				ret.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				ret.freeText = GlobalVars.ChangeNull(rs.getString("FREE_TEXT"));
				ret.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("CLOSE_TIME")).getTime();
				// ._user_prof = rs.getString("USER_PROF");

				// ._iw_id = rs.getString("IW_ID");
				ret.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				ret.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				ret.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				ret.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				ret.alarm_description = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));
				ret.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				ret.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));

				ret.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				ret.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				ret.status = Reading_Alarm_Base.STATUS_CLOSED;

				ret.zoneId = rs.getByte("ZONE_ID");

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				ret.caller_Origin = rs.getShort("CALLER_ORIGIN");
				list.add(ret);
			} // while(rs.next())
			return list.toArray(new Reading_Alarm_Fire[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static Reading_Alarm_PMCS[] getPMCS(long startTime, long endTime) throws SQLException {
		String sql = "SELECT * FROM dbo.HIST_UMH_READING_ALARM WHERE ORIGIN=? AND DATE_TIME>=? AND DATE_TIME<=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_PMCS> list = new LinkedList<Reading_Alarm_PMCS>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, Reading_Alarm_Base.ORIGIN_PMCS_CALLIN);

			st.setTimestamp(2, new java.sql.Timestamp(startTime));
			st.setTimestamp(3, new java.sql.Timestamp(endTime));

			rs = st.executeQuery();
			while (rs.next()) {
				Reading_Alarm_PMCS ret = new Reading_Alarm_PMCS();
				ret.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				ret.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				ret.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				ret.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				ret.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				ret.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				ret.freeText = GlobalVars.ChangeNull(rs.getString("FREE_TEXT"));
				ret.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("CLOSE_TIME")).getTime();
				// ._user_prof = rs.getString("USER_PROF");

				// ._iw_id = rs.getString("IW_ID");
				ret.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				ret.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				ret.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				ret.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				ret.alarm_description = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));
				ret.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				ret.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));

				ret.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				ret.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				ret.status = Reading_Alarm_Base.STATUS_CLOSED;

				ret.zoneId = rs.getByte("ZONE_ID");

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				ret.caller_Origin = rs.getShort("CALLER_ORIGIN");

				list.add(ret);
			} // while(rs.next())
			return list.toArray(new Reading_Alarm_PMCS[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static void save(Reading_Alarm_ST data, UserProfile user_profile) throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_READING_ALARM(ALARM_ID,EQUIP_ID,DATE_TIME,ACK_TIME,USER_ID,ALARM_CODE,FREE_TEXT,CLOSE_TIME,USER_PROF,IW_ID,REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,ALARM_DESCRIPTION,CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,ORIGIN,ZONE_ID,CALLER_ORIGIN) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, data.alarm_id);
			st.setString(i++, data.equipmentId);
			st.setTimestamp(i++, new Timestamp(data.detectDate));

			st.setTimestamp(i++, new Timestamp(data.ackTime));
			st.setString(i++, data.userId);
			st.setString(i++, data.alarmCode);

			st.setString(i++, data.freeText);
			st.setTimestamp(i++, new Timestamp(data.clearTime));
			st.setString(i++, user_profile.getProfileID());

			st.setString(i++, user_profile.getIwID());
			st.setTimestamp(i++, new Timestamp(data.report_time));
			st.setLong(i++, data.work_order_priority);

			st.setString(i++, data.reported_failure_class);
			st.setString(i++, data.remarks);
			st.setString(i++, data.reported_by);

			st.setString(i++, data.alarm_description);
			st.setString(i++, data.caller_name);
			st.setString(i++, data.caller_contact_no);

			st.setTimestamp(i++, new Timestamp(data.caller_time));
			st.setString(i++, data.cso_name);
			st.setString(i++, Reading_Alarm_Base.ORIGIN_ST_CALLIN);

			st.setByte(i++, data.zoneId);

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, data.caller_Origin);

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

}
