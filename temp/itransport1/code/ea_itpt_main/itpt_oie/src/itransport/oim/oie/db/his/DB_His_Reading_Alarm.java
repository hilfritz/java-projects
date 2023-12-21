package itransport.oim.oie.db.his;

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
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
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

public class DB_His_Reading_Alarm {

	public static void save(Reading_Alarm_Fire data, UserProfile user_profile) throws SQLException {
		final String sql = "insert into dbo.HIST_READING_ALARM (" + "ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,CLOSE_TIME,user_id," + "ALARM_CODE,Free_Text,USER_PROF," + "IW_ID,"
				+ "REPORT_TIME, WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS, REPORTED_BY,ZONE_ID) values "
				+ "(?,?,?, ?,?,?, ?,?,?, ?, ?,?, ?,?,?,?)";
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, data.alarm_id);
			pstmt.setString(i++, data.equipmentId);
			pstmt.setTimestamp(i++, new Timestamp(data.detectDate));

			pstmt.setTimestamp(i++, new Timestamp(data.ackTime));
			pstmt.setTimestamp(i++, new Timestamp(data.clearTime));
			pstmt.setString(i++, data.userId);

			pstmt.setString(i++, data.alarmCode);
			pstmt.setString(i++, data.alarm_description);// .freeText);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "UnKnown");
				pstmt.setString(i++, "");
			}

			pstmt.setTimestamp(i++, new Timestamp(data.report_time));
			pstmt.setByte(i++, data.work_order_priority);

			pstmt.setString(i++, data.reported_failure_class);
			pstmt.setString(i++, data.remarks);
			pstmt.setString(i++, data.reported_by);
			pstmt.setByte(i++, data.zoneId);

			pstmt.executeUpdate();
			pstmt.close();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(conn);
		}
	}

	public static void save(Reading_Alarm_PMCS data, UserProfile user_profile) throws SQLException {
		final String sql = "insert into dbo.HIST_READING_ALARM (" + "ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,CLOSE_TIME,user_id," + "ALARM_CODE,Free_Text,USER_PROF," + "IW_ID,"
				+ "REPORT_TIME, WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS, REPORTED_BY,ZONE_ID) values "
				+ "(?,?,?, ?,?,?, ?,?,?, ?, ?,?, ?,?,?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, data.alarm_id);
			pstmt.setString(i++, data.equipmentId);
			pstmt.setTimestamp(i++, new Timestamp(data.detectDate));

			pstmt.setTimestamp(i++, new Timestamp(data.ackTime));
			pstmt.setTimestamp(i++, new Timestamp(data.clearTime));
			pstmt.setString(i++, data.userId);

			pstmt.setString(i++, data.alarmCode);
			pstmt.setString(i++, data.alarm_description);// .freeText);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "UnKnown");
				pstmt.setString(i++, "");
			}

			pstmt.setTimestamp(i++, new Timestamp(data.report_time));
			pstmt.setByte(i++, data.work_order_priority);

			pstmt.setString(i++, data.reported_failure_class);
			pstmt.setString(i++, data.remarks);
			pstmt.setString(i++, data.reported_by);
			pstmt.setByte(i++, data.zoneId);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(conn);
			DB_Connection.close(pstmt);
		}
	}

	public static Reading_Alarm_PMCS[] getPMCS(long startTime, long endTime) throws SQLException {
		List<Reading_Alarm_PMCS> ret = new LinkedList<Reading_Alarm_PMCS>();
		List<Reading_Alarm_PMCS> pmcs = getAll_Internal(startTime, endTime);
		while (pmcs.size() > 0) {
			Reading_Alarm_PMCS data = pmcs.remove(0);
			String class_id = GlobalVars.getClassID(data.equipmentId);
			if (Reading_Alarm_Base.isPMCSReadingAlarm(class_id, data.alarmCode)) {
				ret.add(data);
			}
		} // while
		return ret.toArray(new Reading_Alarm_PMCS[0]);
	}

	public static Reading_Alarm_ST[] getST(long startTime, long endTime) throws SQLException {
		List<Reading_Alarm_ST> ret = new LinkedList<Reading_Alarm_ST>();
		List<Reading_Alarm_ST> st = getAll_Internal_ST(startTime, endTime);
		while (st.size() > 0) {
			Reading_Alarm_ST data = st.remove(0);
			String class_id = GlobalVars.getClassID_ST(data.equipmentId);
			if (!Reading_Alarm_Base.isPMCSReadingAlarm(class_id, data.alarmCode)) {
				if (!Reading_Alarm_Base.isFireReadingAlarm(class_id, data.alarmCode))
					ret.add(data);
			}
		} // while
		return ret.toArray(new Reading_Alarm_ST[0]);
	}

	public static Reading_Alarm_Fire[] getFires(long startTime, long endTime) throws SQLException {
		List<Reading_Alarm_Fire> fires = new LinkedList<Reading_Alarm_Fire>();
		List<Reading_Alarm_PMCS> pmcs = getAll_Internal(startTime, endTime);
		while (pmcs.size() > 0) {
			Reading_Alarm_PMCS data = pmcs.remove(0);
			String class_id = GlobalVars.getClassID(data.equipmentId);
			if (Reading_Alarm_Base.isFireReadingAlarm(class_id, data.alarmCode)) {
				Reading_Alarm_Fire fire = new Reading_Alarm_Fire();
				fire.alarm_id = data.alarm_id;
				fire.detectDate = data.detectDate;
				fire.ackTime = data.ackTime;
				fire.clearTime = data.clearTime;
				fire.userId = data.userId;
				fire.equipmentId = data.equipmentId;
				fire.alarmCode = data.alarmCode;
				fire.freeText = data.freeText;
				fire.status = data.status;
				fire.alarm_description = data.alarm_description;
				fire.UMH_send_flag = data.UMH_send_flag;
				fire.report_time = data.report_time;
				fire.work_order_priority = data.work_order_priority;
				fire.reported_failure_class = data.reported_failure_class;
				fire.remarks = data.remarks;
				fire.reported_by = data.reported_by;
				fire.caller_name = data.caller_name;
				fire.caller_contact_no = data.caller_contact_no;
				fire.caller_time = data.caller_time;
				fire.cso_name = data.cso_name;
				fire.dup = data.dup;
				fire.zoneId = data.zoneId;

				fires.add(fire);
			}
		} // while
		return fires.toArray(new Reading_Alarm_Fire[0]);
	}

	private static List<Reading_Alarm_PMCS> getAll_Internal(long startTime, long endTime) throws SQLException {
		final String sql = "SELECT * FROM dbo.HIST_READING_ALARM Where DATE_TIME>=? And DATE_TIME<=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_PMCS> list = new LinkedList<Reading_Alarm_PMCS>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setTimestamp(i++, new java.sql.Timestamp(startTime));
			st.setTimestamp(i++, new java.sql.Timestamp(endTime));

			rs = st.executeQuery();
			while (rs.next()) {
				Reading_Alarm_PMCS ret = new Reading_Alarm_PMCS();
				ret.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				ret.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				ret.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				ret.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				ret.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				ret.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				ret.freeText = "";// GlobalVars.ChangeNull(rs.getString("Free_Text"));
				ret.alarm_description = GlobalVars.ChangeNull(rs.getString("Free_Text"));
				ret.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("CLOSE_TIME")).getTime();
				ret.status = Tech_Alarm_Base.STATUS_CLOSED;
				// no user prfile

				// no iw id
				ret.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				ret.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				ret.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				ret.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("ZONE_ID"));

				list.add(ret);
			} // while(rs.next())
			return list;
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	private static List<Reading_Alarm_ST> getAll_Internal_ST(long startTime, long endTime) throws SQLException {
		final String sql = "SELECT * FROM dbo.HIST_ST_READING_ALARM Where DATE_TIME>=? And DATE_TIME<=?";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Reading_Alarm_ST> list = new LinkedList<Reading_Alarm_ST>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setTimestamp(i++, new java.sql.Timestamp(startTime));
			st.setTimestamp(i++, new java.sql.Timestamp(endTime));

			rs = st.executeQuery();
			while (rs.next()) {
				Reading_Alarm_ST ret = new Reading_Alarm_ST();
				ret.alarm_id = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				ret.equipmentId = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				ret.detectDate = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();

				ret.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				ret.userId = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				ret.alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));

				ret.freeText = "";// GlobalVars.ChangeNull(rs.getString("Free_Text"));
				ret.alarm_description = GlobalVars.ChangeNull(rs.getString("ALARM_DESCRIPTION"));
				ret.clearTime = GlobalVars.ChangeNull(rs.getTimestamp("CLOSE_TIME")).getTime();
				ret.status = Tech_Alarm_Base.STATUS_CLOSED;
				// no user prfile

				// no iw id
				ret.report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				ret.work_order_priority = rs.getByte("WORK_ORDER_PRIORITY");

				ret.reported_failure_class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				ret.remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				ret.reported_by = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				ret.zoneId = rs.getByte("ZONE_ID");

				list.add(ret);
			} // while(rs.next())
			return list;
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	// public static void save(Tech_Alarm_TTDThreshold data) throws SQLException
	// {
	// Connection conn = null;
	// try {
	// conn = DB_Connection.getHistoryConnection();
	// PreparedStatement pstmt = conn.prepareStatement(reading_alarm_query);
	// int i = 1;
	// pstmt.setString(i++, data.alarm_id);
	// pstmt.setString(i++, data.equipmentId);
	// pstmt.setTimestamp(i++, new Timestamp(data.detectDate));
	// pstmt.setTimestamp(i++, new Timestamp(data.ackTime));
	// pstmt.setString(i++, data.userId);
	// pstmt.setString(i++, "TTT");
	// pstmt.setString(i++, data.destination + data.travelTime);
	// pstmt.executeUpdate();
	// pstmt.close();
	// }
	// catch (SQLException e) {
	// DB_Connection.rollback(conn);
	// throw e;
	// }
	// finally {
	// DB_Connection.closeHist(conn);
	// }
	// }

	private DB_His_Reading_Alarm() {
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
	// DB_Connection.init(15,5);
	// DB_His_Reading_Alarm.save(new Reading_Alarm_Fire("test1",
	// System.currentTimeMillis(), System.currentTimeMillis(), "WDY",
	// "eqp-1", "e", "test",""));
	// DB_His_Reading_Alarm.save(new Reading_Alarm_PMCS("test2",
	// System.currentTimeMillis(), System.currentTimeMillis(), "WDY",
	// "eqt-2", "0", "test",""));
	// DB_His_Reading_Alarm.save(new Tech_Alarm_TTDThreshold("test3",
	// System.currentTimeMillis(), System.currentTimeMillis(), "WDY",
	// "eqt-3", "no", 11, 12,""));
	// }
	// catch (SQLException e) {
	// e.printStackTrace();
	// }
//	}

	public static void save(Reading_Alarm_ST data, UserProfile user_profile) throws SQLException {
		final String sql = "insert into dbo.HIST_ST_READING_ALARM (" + "ALARM_ID,EQUIP_ID,DATE_TIME,"
				+ "ACK_TIME,CLOSE_TIME,user_id," + "ALARM_CODE,ALARM_DESCRIPTION,FAILURE_CLASS,USER_PROF," + "IW_ID,"
				+ "REPORT_TIME, WORK_ORDER_PRIORITY," + "REPORTED_FAILURE_CLASS,REMARKS, REPORTED_BY, ZONE_ID) values "
				+ "(?,?,?, ?,?,?, ?,?,?,?, ?, ?,?, ?,?,?,?)";

		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(sql);
			int i = 1;

			pstmt.setString(i++, data.alarm_id);
			pstmt.setString(i++, data.equipmentId);
			pstmt.setTimestamp(i++, new Timestamp(data.detectDate));

			pstmt.setTimestamp(i++, new Timestamp(data.ackTime));
			pstmt.setTimestamp(i++, new Timestamp(data.clearTime));
			pstmt.setString(i++, data.userId);

			pstmt.setString(i++, data.alarmCode);
			pstmt.setString(i++, data.alarm_description);
			pstmt.setString(i++, data.reported_failure_class);

			if (user_profile != null) {
				pstmt.setString(i++, user_profile.getProfileID());
				pstmt.setString(i++, user_profile.getIwID());
			} else {
				pstmt.setString(i++, "UnKnown");
				pstmt.setString(i++, "");
			}

			pstmt.setTimestamp(i++, new Timestamp(data.report_time));
			pstmt.setByte(i++, data.work_order_priority);

			pstmt.setString(i++, data.reported_failure_class);
			pstmt.setString(i++, data.remarks);
			pstmt.setString(i++, data.reported_by);
			pstmt.setByte(i++, data.zoneId);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(conn);
			DB_Connection.close(pstmt);
		}
	}

}
