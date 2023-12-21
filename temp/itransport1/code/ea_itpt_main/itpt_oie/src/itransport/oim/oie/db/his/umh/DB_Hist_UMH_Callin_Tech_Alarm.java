package itransport.oim.oie.db.his.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.Tech_Alarm;
import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_JEYEHelper;
import itransport.Tech_Alarm_ST;
import itransport.Tech_Alarm_STHelper;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: To save history call-in alarms include call-in J-Eyes technical
 * alarm and call-in S technical alarm.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_Hist_UMH_Callin_Tech_Alarm {

	public static void saveJEyeCallin(Tech_Alarm_JEYE jeye, UserProfile user_profile) throws SQLException {
		saveJEye_common(jeye, user_profile, Tech_Alarm_Base.ORIGIN_JEYE_CALLIN);
	}

	public static void saveSTCallin(Tech_Alarm_ST stAlarm, UserProfile user_profile) throws SQLException {
		saveST_common(stAlarm, user_profile, Tech_Alarm_Base.ORIGIN_ST_CALLIN);
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	private static void saveST_common(Tech_Alarm_ST alarm_st, UserProfile user_profile, String origin)
			throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_CALLIN_TECH_ALARM(ALARM_ID,ZONE_ID,ORIGIN,"
				+ "EQUIP_ID,DATE_TIME,PROBLEM_CODE," + "USER_ID,USER_PROF,IW_ID,"
				+ "ALARM_DESCRIPTION,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,"
				+ "CSO_NAME,END_TIME, CALLER_ORIGIN) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, alarm_st.alarm_id);
			st.setByte(i++, alarm_st.zoneId);
			st.setString(i++, origin);

			st.setString(i++, alarm_st.equipmentId);
			st.setTimestamp(i++, new Timestamp(alarm_st.detectDate));
			st.setString(i++, alarm_st.problem_code);

			st.setString(i++, alarm_st.userId);
			st.setString(i++, user_profile.getProfileID());
			st.setString(i++, user_profile.getIwID());

			st.setString(i++, alarm_st.desc);
			st.setTimestamp(i++, new Timestamp(alarm_st.report_time));
			st.setLong(i++, alarm_st.work_order_priority);

			st.setString(i++, alarm_st.reported_failure_class);
			st.setString(i++, alarm_st.remarks);
			st.setString(i++, alarm_st.reported_by);

			st.setString(i++, alarm_st.caller_name);
			st.setString(i++, alarm_st.caller_contact_no);
			st.setTimestamp(i++, new Timestamp(alarm_st.caller_time));

			st.setString(i++, alarm_st.cso_name);
			st.setTimestamp(i++, new Timestamp(alarm_st.clearDate));

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, alarm_st.caller_Origin);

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

	public static void saveItptCallin(itransport.Tech_Alarm_Itpt itptAlarm, UserProfile user_profile)
			throws SQLException {
		saveItpt_common(itptAlarm, user_profile, Tech_Alarm_Base.ORIGIN_ITPT_CALLIN);
	}

	public static void saveEACallin(itransport.Tech_Alarm_EA eaAlarm, UserProfile user_profile) throws SQLException {

		if (EquipmentClassifier.isEAEquipment(eaAlarm.failureClass))
			saveEA_common(eaAlarm, user_profile, Tech_Alarm_Base.ORIGIN_EA_CALLIN);
		else
			saveEA_common(eaAlarm, user_profile, Tech_Alarm_Base.ORIGIN_PGS_CALLIN);
	}

	private static void saveItpt_common(itransport.Tech_Alarm_Itpt itpt, UserProfile user_profile, String origin)
			throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_CALLIN_TECH_ALARM(ALARM_ID,ZONE_ID,ORIGIN,"
				+ "EQUIP_ID,DATE_TIME,PROBLEM_CODE," + "USER_ID,USER_PROF,IW_ID,"
				+ "ALARM_DESCRIPTION,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,"
				+ "CSO_NAME,END_TIME, CALLER_ORIGIN) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, itpt.alarmID);
			st.setByte(i++, itpt.zoneId);
			st.setString(i++, origin);

			st.setString(i++, itpt.equipID);
			st.setTimestamp(i++, new Timestamp(itpt.detTime));
			st.setString(i++, GlobalVars.ChangeNull(itpt.problem_code));

			st.setString(i++, itpt.userId);
			st.setString(i++, user_profile.getProfileID());
			st.setString(i++, user_profile.getIwID());

			st.setString(i++, itpt.desc);
			st.setTimestamp(i++, new Timestamp(itpt.report_time));
			st.setLong(i++, itpt.work_order_priority);

			st.setString(i++, itpt.reported_failure_class);
			st.setString(i++, itpt.remarks);
			st.setString(i++, itpt.reported_by);

			st.setString(i++, itpt.caller_name);
			st.setString(i++, itpt.caller_contact_no);
			st.setTimestamp(i++, new Timestamp(itpt.caller_time));

			st.setString(i++, itpt.cso_name);
			st.setTimestamp(i++, new Timestamp(itpt.clearDate));

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, itpt.caller_Origin);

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
	private static void saveEA_common(itransport.Tech_Alarm_EA ea, UserProfile user_profile, String origin)
			throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_CALLIN_TECH_ALARM(ALARM_ID,ZONE_ID,ORIGIN,"
				+ "EQUIP_ID,DATE_TIME,PROBLEM_CODE," + "USER_ID,USER_PROF,IW_ID,"
				+ "ALARM_DESCRIPTION,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,"
				+ "CSO_NAME,END_TIME, CALLER_ORIGIN) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, ea.alarmID);
			st.setByte(i++, ea.zoneId);
			st.setString(i++, origin);

			st.setString(i++, ea.equipID);
			st.setTimestamp(i++, new Timestamp(ea.detTime));
			st.setString(i++, GlobalVars.ChangeNull(ea.problem_code));

			st.setString(i++, ea.userId);
			st.setString(i++, user_profile.getProfileID());
			st.setString(i++, user_profile.getIwID());

			st.setString(i++, ea.desc);
			st.setTimestamp(i++, new Timestamp(ea.report_time));
			st.setLong(i++, ea.work_order_priority);

			st.setString(i++, ea.reported_failure_class);
			st.setString(i++, ea.remarks);
			st.setString(i++, ea.reported_by);

			st.setString(i++, ea.caller_name);
			st.setString(i++, ea.caller_contact_no);
			st.setTimestamp(i++, new Timestamp(ea.caller_time));

			st.setString(i++, ea.cso_name);
			st.setTimestamp(i++, new Timestamp(ea.clearDate));

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, ea.caller_Origin);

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
	private static void saveJEye_common(Tech_Alarm_JEYE jeye, UserProfile user_profile, String origin)
			throws SQLException {
		String sql = "INSERT INTO dbo.HIST_UMH_CALLIN_TECH_ALARM(ALARM_ID,ZONE_ID,ORIGIN,"
				+ "EQUIP_ID,DATE_TIME,PROBLEM_CODE," + "USER_ID,USER_PROF,IW_ID,"
				+ "ALARM_DESCRIPTION,REPORT_TIME,WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS,REPORTED_BY,"
				+ "CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,"
				+ "CSO_NAME,END_TIME, CALLER_ORIGIN) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?)";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, jeye.alarm_id);
			st.setByte(i++, jeye.zoneId);
			st.setString(i++, origin);

			st.setString(i++, jeye.equipment_code);
			st.setTimestamp(i++, new Timestamp(jeye.detectDate));
			st.setString(i++, jeye.problem_code);

			st.setString(i++, jeye.userId);
			st.setString(i++, user_profile.getProfileID());
			st.setString(i++, user_profile.getIwID());

			st.setString(i++, jeye.desc);
			st.setTimestamp(i++, new Timestamp(jeye.report_time));
			st.setLong(i++, jeye.work_order_priority);

			st.setString(i++, jeye.reported_failure_class);
			st.setString(i++, jeye.remarks);
			st.setString(i++, jeye.reported_by);

			st.setString(i++, jeye.caller_name);
			st.setString(i++, jeye.caller_contact_no);
			st.setTimestamp(i++, new Timestamp(jeye.caller_time));

			st.setString(i++, jeye.cso_name);
			st.setTimestamp(i++, new Timestamp(jeye.clearDate));

			/* ver 6.26 - MJR94 - new "Caller_Origin" field */
			st.setInt(i++, jeye.caller_Origin);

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

	public static Tech_Alarm[] getJEyeCallinAlarms(long startDate, long endDate) throws SQLException {
		return getJEyeAlarms_common(Tech_Alarm_Base.ORIGIN_JEYE_CALLIN, Tech_Alarm_Base.TECH_ALARM_JEye_CALLIN,
				startDate, endDate);
	}

	private static Tech_Alarm[] getJEyeAlarms_common(String origin, int class_id, long startDate, long endDate)
			throws SQLException {
		String sql = "SELECT * FROM dbo.HIST_UMH_CALLIN_TECH_ALARM WHERE ORIGIN=? AND DATE_TIME >= ? and DATE_TIME <= ?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, origin);
			st.setTimestamp(2, new Timestamp(startDate));
			st.setTimestamp(3, new Timestamp(endDate));

			rs = st.executeQuery();
			while (rs.next()) {
				Tech_Alarm_JEYE ret = new Tech_Alarm_JEYE();

				ret.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				ret.zoneId = rs.getByte("ZONE_ID");
				ret.equipment_code = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				ret.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				ret.problem_code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				ret.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));

				ret.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));
				ret.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				ret.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				ret.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				ret.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				ret.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				ret.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				ret.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				ret.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				ret.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				ret.status = Tech_Alarm_Base.STATUS_CLOSED;

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				ret.caller_Origin = rs.getShort("CALLER_ORIGIN");

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = class_id;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_JEYEHelper.insert(alarm.tech_alarm_value, ret);
				list.add(alarm);
			} // while(rs.next())
			return list.toArray(new Tech_Alarm[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static Tech_Alarm[] getSTCallinAlarms(long startDate, long endDate) throws SQLException {
		return getSTAlarms_common(Tech_Alarm_Base.ORIGIN_ST_CALLIN, Tech_Alarm_Base.TECH_ALARM_ST_CALLIN, startDate,
				endDate);
	}

	private static Tech_Alarm[] getSTAlarms_common(String origin, int class_id, long startDate, long endDate)
			throws SQLException {
		String sql = "SELECT * FROM dbo.HIST_UMH_CALLIN_TECH_ALARM WHERE ORIGIN=? AND DATE_TIME >= ? and DATE_TIME <= ?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, origin);
			st.setTimestamp(2, new Timestamp(startDate));
			st.setTimestamp(3, new Timestamp(endDate));

			rs = st.executeQuery();
			while (rs.next()) {
				Tech_Alarm_ST ret = new Tech_Alarm_ST();

				ret.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				ret.zoneId = rs.getByte("ZONE_ID");
				ret.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));

				ret.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				ret.problem_code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				ret.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));

				ret.desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));
				ret.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				ret.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				ret.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				ret.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));

				ret.caller_name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				ret.caller_contact_no = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				ret.caller_time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				ret.cso_name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				ret.clearDate = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();

				ret.status = Tech_Alarm_Base.STATUS_CLOSED;

				/* ver 6.26 - MJR94 - new "Caller_Origin" field */
				ret.caller_Origin = rs.getShort("CALLER_ORIGIN");

				Tech_Alarm alarm = new Tech_Alarm();
				alarm.class_id = class_id;
				alarm.tech_alarm_value = GlobalVars.createCorbaAny();
				Tech_Alarm_STHelper.insert(alarm.tech_alarm_value, ret);
				list.add(alarm);
			} // while(rs.next())
			return list.toArray(new Tech_Alarm[0]);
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
