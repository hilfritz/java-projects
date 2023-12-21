package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class is used to save memory buffer to DB or get all from
 * DB and store them in memory buffer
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

public class DB_UMH_SendBuffer_GlideAlarm {
	private static String seq_name = "SEND_GLIDE_ALARM_ID_SEQ";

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

	public static int save(ITPT_UMH_ITSAlarmOpen item) throws SQLException {
		final String sql = "INSERT INTO dbo.UMH_SEND_BUFFER_GLIDE_ALARM(ID,REPORT_TIME,ALARM_START_TIME,ASSET_CODE,REPORTED_FAILURE_CLASS,REPORTED_PROBLEM_CODE,ALARM_ID,WO_DESC,REMARKS,REPORTED_BY,ORIGIN,CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,CONFIRM_FLAG,WORK_ORDER_PRIORITY) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

		Connection con = null;
		PreparedStatement st = null;
		int id = 0;

		try {
			id = getID();
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setLong(i++, id);
			st.setTimestamp(i++, new Timestamp(item.Report_time));
			st.setTimestamp(i++, new Timestamp(item.Alarm_Start_Time));

			st.setString(i++, item.Asset_Code);
			st.setString(i++, item.Reported_Failure_Class);
			st.setString(i++, item.Reported_Problem_Code);

			st.setString(i++, item.Alarm_ID);
			st.setString(i++, item.WO_Desc);
			st.setString(i++, item.Remarks);

			st.setString(i++, item.Reported_By);
			st.setLong(i++, item.Origin);
			st.setString(i++, item.Caller_Name);

			st.setString(i++, item.Caller_Contact_No);
			st.setTimestamp(i++, new Timestamp(item.Caller_Time));
			st.setString(i++, item.CSO_Name);

			st.setBoolean(i++, item.Confirm_Flag);
			st.setShort(i++, item.Work_Order_Priority);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
		return id;
	}

	public static ITPT_UMH_ITSAlarmOpen[] getAll() throws SQLException {
		final String sql = "select ID,REPORT_TIME,ALARM_START_TIME,ASSET_CODE,REPORTED_FAILURE_CLASS,REPORTED_PROBLEM_CODE,ALARM_ID,WO_DESC,REMARKS,REPORTED_BY,ORIGIN,CALLER_NAME,CALLER_CONTACT_NO,CALLER_TIME,CSO_NAME,CONFIRM_FLAG,WORK_ORDER_PRIORITY FROM dbo.UMH_SEND_BUFFER_GLIDE_ALARM";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		ITPT_UMH_ITSAlarmOpen item = null;
		List<ITPT_UMH_ITSAlarmOpen> list = new LinkedList<ITPT_UMH_ITSAlarmOpen>();

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				item = new ITPT_UMH_ITSAlarmOpen();
				item.unique_id = rs.getInt("ID");
				item.Report_time = GlobalVars.ChangeNull(rs.getTimestamp("REPORT_TIME")).getTime();
				item.Alarm_Start_Time = GlobalVars.ChangeNull(rs.getTimestamp("ALARM_START_TIME")).getTime();

				item.Asset_Code = GlobalVars.ChangeNull(rs.getString("ASSET_CODE"));
				item.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("REPORTED_FAILURE_CLASS"));
				item.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("REPORTED_PROBLEM_CODE"));

				item.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				item.WO_Desc = GlobalVars.ChangeNull(rs.getString("WO_DESC"));
				item.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));

				item.Reported_By = GlobalVars.ChangeNull(rs.getString("REPORTED_BY"));
				item.Origin = rs.getShort("ORIGIN");
				item.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));

				item.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				item.Caller_Time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				item.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				item.Confirm_Flag = rs.getBoolean("CONFIRM_FLAG");
				item.Work_Order_Priority = rs.getShort("WORK_ORDER_PRIORITY");
				list.add(item);
			}
			return list.toArray(new ITPT_UMH_ITSAlarmOpen[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static void delete(int id) throws SQLException {
		final String sql = "delete FROM dbo.UMH_SEND_BUFFER_GLIDE_ALARM where ID=?";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}
}
