package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.UMH_Dup_Alarm;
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

public class DB_UMH_DuplicateAlarm {
	private static String seq_name = "RECV_DUP_ALARM_ID_SEQ";

	private static int getID() throws SQLException {
		final String sql = "SELECT dbo." + seq_name + ".nextval FROM dual";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				throw new SQLException("Error When Create ID From Sequence=" + seq_name);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static int save(UMH_Dup_Alarm dup_alarm) throws SQLException {
		final String sql = "INSERT INTO dbo.UMH_RECV_BUFFER_DUP_ALARM(ID,REPORT_TIME,ALARM_START_TIME,"
				+ "ASSET_CODE,REPORTED_FAILURE_CLASS,REPORTED_PROBLEM_CODE," + "ALARM_ID,WO_DESC,REMARKS,"
				+ "REPORTED_BY,ORIGIN,CALLER_NAME," + "CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,"
				+ "CONFIRM_FLAG,WORK_ORDER_PRIORITY) VALUES (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?)";
		Connection con = null;
		PreparedStatement st = null;
		try {
			int unique_ID = getID();
			con = DB_Connection.getOperationConnection(false);
			st = con.prepareStatement(sql);
			int i = 1;
			st.setLong(i++, unique_ID);
			st.setTimestamp(i++, new Timestamp(dup_alarm.alarm.Report_time));
			st.setTimestamp(i++, new Timestamp(dup_alarm.alarm.Alarm_Start_Time));

			st.setString(i++, dup_alarm.alarm.Asset_Code);
			st.setString(i++, dup_alarm.alarm.Reported_Failure_Class);
			st.setString(i++, dup_alarm.alarm.Reported_Problem_Code);

			st.setString(i++, dup_alarm.alarm.Alarm_ID);
			st.setString(i++, dup_alarm.alarm.WO_Desc);
			st.setString(i++, dup_alarm.alarm.Remarks);

			st.setString(i++, dup_alarm.alarm.Reported_By);
			st.setShort(i++, dup_alarm.alarm.Origin);
			st.setString(i++, dup_alarm.alarm.Caller_Name);

			st.setString(i++, dup_alarm.alarm.Caller_Contact_No);
			st.setTimestamp(i++, new Timestamp(dup_alarm.alarm.Caller_Time));
			st.setString(i++, dup_alarm.alarm.CSO_Name);

			st.setBoolean(i++, dup_alarm.alarm.Confirm_Flag);
			st.setShort(i++, dup_alarm.alarm.Work_Order_Priority);
			st.executeUpdate();

			insertWOID(con, unique_ID, dup_alarm.wo_list);
			con.commit();
			return unique_ID;
		} // try
		catch (SQLException e) {
			DB_Connection.rollback(con);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(con, true);
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	private static void insertWOID(Connection con, int unique_id, String[] wo_id) throws SQLException {
		final String sql = "INSERT INTO dbo.UMH_RECV_BUFFER_DUP_ALARM_WO (DUP_ALARM_LIST_ID,WO_ID) values (?,?)";
		PreparedStatement st = null;
		try {
			st = con.prepareStatement(sql);
			for (int i = 0; i < wo_id.length; i++) {
				st.setInt(1, unique_id);
				st.setString(2, wo_id[i]);
				st.addBatch();
			}
			st.executeBatch();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
		}

	}

	public static UMH_Dup_Alarm[] getAll() throws SQLException {
		final String sql = "select ID,REPORT_TIME,ALARM_START_TIME,"
				+ "ASSET_CODE,REPORTED_FAILURE_CLASS,REPORTED_PROBLEM_CODE," + "ALARM_ID,WO_DESC,REMARKS,"
				+ "REPORTED_BY,ORIGIN,CALLER_NAME," + "CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,"
				+ "CONFIRM_FLAG,WORK_ORDER_PRIORITY from dbo.UMH_RECV_BUFFER_DUP_ALARM";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_Dup_Alarm> alarm_list = new LinkedList<UMH_Dup_Alarm>();

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				ITPT_UMH_ITSAlarmOpen alarm = new ITPT_UMH_ITSAlarmOpen();
				alarm.unique_id = rs.getInt("ID");
				alarm.Report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				alarm.Alarm_Start_Time = GlobalVars.ChangeNull(rs.getTimestamp("ALARM_START_TIME")).getTime();

				alarm.Asset_Code = GlobalVars.ChangeNull(rs.getString("ASSET_CODE"));
				alarm.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				alarm.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("REPORTED_PROBLEM_CODE"));

				alarm.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				alarm.WO_Desc = GlobalVars.ChangeNull(rs.getString("WO_DESC"));
				alarm.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));

				alarm.Reported_By = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				alarm.Origin = rs.getShort("ORIGIN");
				alarm.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));

				alarm.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				alarm.Caller_Time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				alarm.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_Name"));

				alarm.Confirm_Flag = rs.getBoolean("CONFIRM_FLAG");
				alarm.Work_Order_Priority = rs.getShort("WORK_ORDER_PRIORITY");

				String[] wo_id = getChildWOID(con, alarm.unique_id);
				UMH_Dup_Alarm temp = new UMH_Dup_Alarm(alarm, wo_id);
				alarm_list.add(temp);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
		return alarm_list.toArray(new UMH_Dup_Alarm[0]);
	}

	private static String[] getChildWOID(Connection con, int unique_id) throws SQLException {
		final String sql = "select WO_ID from dbo.UMH_RECV_BUFFER_DUP_ALARM_WO where DUP_ALARM_LIST_ID=?";
		List<String> id_list = new LinkedList<String>();
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = con.prepareStatement(sql);
			st.setInt(1, unique_id);
			rs = st.executeQuery();
			while (rs.next()) {
				id_list.add(GlobalVars.ChangeNull(rs.getString("WO_ID")));
			}
			return id_list.toArray(new String[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static void delete(int unique_id) throws SQLException {
		final String sql = "DELETE from dbo.UMH_RECV_BUFFER_DUP_ALARM where ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, unique_id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}
}
