package itransport.oim.oie.db.his.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_ITPT_WO;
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

public class DB_His_UMH_Work_Order {
	public static void delete(UMH_ITPT_WO wo) throws SQLException {
		final String sql = "DELETE FROM dbo.HIST_WORK_ORDER WHERE WO_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, wo.Work_Order_ID);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static void save(UMH_ITPT_WO wo) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_WORK_ORDER(WO_ID,PARENT_WO_ID,WO_HIERARCHY,"
				+ "WO_STATUS,STATUS_TIME,EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,"
				+ "RPT_PROBLEM_CODE,FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, wo.Work_Order_ID);
			st.setString(i++, wo.Parent_Work_Order_ID);
			st.setShort(i++, wo.Work_Order_Hierarchy);
			st.setString(i++, wo.Status);
			st.setTimestamp(i++, new Timestamp(wo.Status_Time));
			st.setString(i++, wo.Equipment_Code);
			st.setString(i++, wo.Location_Code);
			st.setString(i++, wo.Reported_Failure_Class);
			st.setString(i++, wo.Reported_Problem_Code);
			st.setString(i++, wo.Failure_Class);
			st.setString(i++, wo.Problem_Code);
			st.setString(i++, wo.WO_Description);
			st.setString(i++, wo.Alarm_ID);
			st.setString(i++, wo.Remarks);
			st.setTimestamp(i++, new Timestamp(wo.Problem_Occurred_Time));
			st.setString(i++, wo.Contractor_ID);
			st.setShort(i++, wo.Work_Order_Priority);
			st.setInt(i++, wo.Fault_Onsite_Indicator);
			st.setString(i++, wo.Caller_Name);
			st.setString(i++, wo.Caller_Contact_No);
			st.setTimestamp(i++, new Timestamp(wo.Caller_Time));
			st.setString(i++, wo.CSO_Name);
			st.setTimestamp(i++, new Timestamp(wo.Alarm_Close_Time));
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	/*
	 * version 6.29 , bug fixed for table name wrong spell
	 */

	public static UMH_ITPT_WO getOne(String wo_id) throws SQLException {
		final String sql = "select WO_ID,PARENT_WO_ID,WO_HIERARCHY,WO_STATUS,STATUS_TIME,"
				+ "EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,RPT_PROBLEM_CODE,"
				+ "FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME from dbo.HIST_WORK_ORDER where WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, wo_id);
			rs = st.executeQuery();
			if (rs.next()) {
				UMH_ITPT_WO wo = new UMH_ITPT_WO();
				wo.Work_Order_ID = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				wo.Parent_Work_Order_ID = GlobalVars.ChangeNull(rs.getString("PARENT_WO_ID"));
				wo.Work_Order_Hierarchy = rs.getShort("WO_HIERARCHY");
				wo.Status = GlobalVars.ChangeNull(rs.getString("WO_STATUS"));
				wo.Status_Time = rs.getTimestamp("STATUS_TIME").getTime();
				wo.Equipment_Code = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_CODE"));
				wo.Location_Code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				wo.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("RPT_FAILURE_CLASS"));
				wo.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("RPT_PROBLEM_CODE"));
				wo.Failure_Class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				wo.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				wo.WO_Description = GlobalVars.ChangeNull(rs.getString("WO_DESCRIPTION"));
				wo.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				wo.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				wo.Problem_Occurred_Time = rs.getTimestamp("PROBLEM_OCCUR_TIME").getTime();
				wo.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
				wo.Work_Order_Priority = rs.getShort("WO_PRIORITY");
				wo.Fault_Onsite_Indicator = rs.getInt("FAULT_ON_SITE");
				wo.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				wo.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				wo.Caller_Time = rs.getTimestamp("CALLER_TIME").getTime();
				wo.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				wo.Alarm_Close_Time = rs.getTimestamp("ALARM_CLOSE_TIME").getTime();
				return wo;
			} else {
				throw new SQLException("Work Order Not Found For WO ID=" + wo_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	/**
	 * get all work order which closed within 72hr
	 * 
	 * @param milli long
	 * @throws SQLException
	 * @return UMH_ITPT_WO[]
	 */
	public static UMH_ITPT_WO[] get(long milli) throws SQLException {
		final String sql = "select WO_ID,PARENT_WO_ID,WO_HIERARCHY,WO_STATUS,STATUS_TIME,"
				+ "EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,RPT_PROBLEM_CODE,"
				+ "FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME from dbo.HIST_WORK_ORDER where STATUS_TIME>=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		UMH_ITPT_WO wo = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setTimestamp(1, new Timestamp(System.currentTimeMillis() - milli));
			rs = st.executeQuery();
			while (rs.next()) {
				wo = new UMH_ITPT_WO();
				wo.Work_Order_ID = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				wo.Parent_Work_Order_ID = GlobalVars.ChangeNull(rs.getString("PARENT_WO_ID"));
				wo.Work_Order_Hierarchy = rs.getShort("WO_HIERARCHY");
				wo.Status = GlobalVars.ChangeNull(rs.getString("WO_STATUS"));
				wo.Status_Time = rs.getTimestamp("STATUS_TIME").getTime();
				wo.Equipment_Code = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_CODE"));
				wo.Location_Code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				wo.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("RPT_FAILURE_CLASS"));
				wo.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("RPT_PROBLEM_CODE"));
				wo.Failure_Class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				wo.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				wo.WO_Description = GlobalVars.ChangeNull(rs.getString("WO_DESCRIPTION"));
				wo.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				wo.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				wo.Problem_Occurred_Time = rs.getTimestamp("PROBLEM_OCCUR_TIME").getTime();
				wo.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
				wo.Work_Order_Priority = rs.getShort("WO_PRIORITY");
				wo.Fault_Onsite_Indicator = rs.getInt("FAULT_ON_SITE");
				wo.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				wo.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				wo.Caller_Time = rs.getTimestamp("CALLER_TIME").getTime();
				wo.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				wo.Alarm_Close_Time = rs.getTimestamp("ALARM_CLOSE_TIME").getTime();
				list.add(wo);
			}
			return list.toArray(new UMH_ITPT_WO[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static UMH_ITPT_WO[] get(long start_time, long end_time) throws SQLException {
		final String sql = "SELECT WO_ID,PARENT_WO_ID,WO_HIERARCHY,WO_STATUS,STATUS_TIME,"
				+ "EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,RPT_PROBLEM_CODE,"
				+ "FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME from dbo.HIST_WORK_ORDER where STATUS_TIME>=? and STATUS_TIME<=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		UMH_ITPT_WO wo = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setTimestamp(1, new Timestamp(start_time));
			st.setTimestamp(2, new Timestamp(end_time));
			rs = st.executeQuery();
			while (rs.next()) {
				wo = new UMH_ITPT_WO();
				wo.Work_Order_ID = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				wo.Parent_Work_Order_ID = GlobalVars.ChangeNull(rs.getString("PARENT_WO_ID"));
				wo.Work_Order_Hierarchy = rs.getShort("WO_HIERARCHY");
				wo.Status = GlobalVars.ChangeNull(rs.getString("WO_STATUS"));
				wo.Status_Time = rs.getTimestamp("STATUS_TIME").getTime();
				wo.Equipment_Code = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_CODE"));
				wo.Location_Code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				wo.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("RPT_FAILURE_CLASS"));
				wo.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("RPT_PROBLEM_CODE"));
				wo.Failure_Class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				wo.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				wo.WO_Description = GlobalVars.ChangeNull(rs.getString("WO_DESCRIPTION"));
				wo.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				wo.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				wo.Problem_Occurred_Time = rs.getTimestamp("PROBLEM_OCCUR_TIME").getTime();
				wo.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
				wo.Work_Order_Priority = rs.getShort("WO_PRIORITY");
				wo.Fault_Onsite_Indicator = rs.getInt("FAULT_ON_SITE");
				wo.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				wo.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				wo.Caller_Time = rs.getTimestamp("CALLER_TIME").getTime();
				wo.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				wo.Alarm_Close_Time = rs.getTimestamp("ALARM_CLOSE_TIME").getTime();
				list.add(wo);
			}
			return list.toArray(new UMH_ITPT_WO[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static UMH_ITPT_WO[] getChildrenOf(String parentID) throws SQLException {
		final String sql = "select WO_ID,PARENT_WO_ID,WO_HIERARCHY,WO_STATUS,STATUS_TIME,"
				+ "EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,RPT_PROBLEM_CODE,"
				+ "FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME from dbo.HIST_WORK_ORDER WHERE PARENT_WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		UMH_ITPT_WO wo = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, parentID);
			rs = st.executeQuery();
			while (rs.next()) {
				wo = new UMH_ITPT_WO();
				wo.Work_Order_ID = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				wo.Parent_Work_Order_ID = GlobalVars.ChangeNull(rs.getString("PARENT_WO_ID"));
				wo.Work_Order_Hierarchy = rs.getShort("WO_HIERARCHY");
				wo.Status = GlobalVars.ChangeNull(rs.getString("WO_STATUS"));
				wo.Status_Time = rs.getTimestamp("STATUS_TIME").getTime();
				wo.Equipment_Code = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_CODE"));
				wo.Location_Code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				wo.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("RPT_FAILURE_CLASS"));
				wo.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("RPT_PROBLEM_CODE"));
				wo.Failure_Class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				wo.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				wo.WO_Description = GlobalVars.ChangeNull(rs.getString("WO_DESCRIPTION"));
				wo.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				wo.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				wo.Problem_Occurred_Time = rs.getTimestamp("PROBLEM_OCCUR_TIME").getTime();
				wo.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
				wo.Work_Order_Priority = rs.getShort("WO_PRIORITY");
				wo.Fault_Onsite_Indicator = rs.getInt("FAULT_ON_SITE");
				wo.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				wo.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				wo.Caller_Time = rs.getTimestamp("CALLER_TIME").getTime();
				wo.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				wo.Alarm_Close_Time = rs.getTimestamp("ALARM_CLOSE_TIME").getTime();
				list.add(wo);
			}
			return list.toArray(new UMH_ITPT_WO[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static boolean hasParent(String wo_parent_id) throws SQLException {
		final String sql = "select WO_ID from dbo.HIST_WORK_ORDER where WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, wo_parent_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

//	public static void main(String[] args) throws Exception {
//		String propertiesFile = args[0];
//
//		if (!Configs.loadProperties(propertiesFile)) { // properties must be
//														// loaded before doing
//														// anything
//			System.out.println("Load properties file " + propertiesFile
//					+ " failed");
//			System.exit(0);
//		}
//		Properties p = System.getProperties();
//		p.list(System.out);
//
//		// init database connection before any database operation
//		GlobalVars.initDBPools();
//
//		Connection conn = null;
//		try {
//			conn = DB_Connection.getOperationConnection();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		} finally {
//			DB_Connection.close(conn);
//		}
//
//		java.util.Date end = new java.util.Date();
//		java.util.Date start = new java.util.Date();
//		long t = 48 * 60 * 60 * 1000;
//		start.setTime(start.getTime() - t);
//		try {
//			UMH_ITPT_WO[] ret = DB_His_UMH_Work_Order.get(start.getTime(),
//					end.getTime());
//			for (int i = 0; i < ret.length; i++) {
//				System.out.println(ret[i].toString());
//			}
//		} catch (SQLException ex) {
//		}
//	}

}
