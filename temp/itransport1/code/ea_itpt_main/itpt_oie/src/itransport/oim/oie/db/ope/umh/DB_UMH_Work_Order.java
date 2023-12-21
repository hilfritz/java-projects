package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.UMH_ITPT_WO;
import itransport.oim.oie.db.ope.DB_EA_LINK_RECOVERY;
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

public class DB_UMH_Work_Order {
	private static Logger log = Logger.getLogger(DB_UMH_Work_Order.class);
	public DB_UMH_Work_Order() {
	}

	public static void save(UMH_ITPT_WO wo) throws SQLException {
		final String sql = "INSERT INTO dbo.WORK_ORDER(WO_ID,PARENT_WO_ID,WO_HIERARCHY,"
				+ "WO_STATUS,STATUS_TIME,EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,"
				+ "RPT_PROBLEM_CODE,FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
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

	public static UMH_ITPT_WO[] getAll() throws SQLException {
		final String sql = "SELECT WO_ID,PARENT_WO_ID,WO_HIERARCHY,WO_STATUS,STATUS_TIME,"
				+ "EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,RPT_PROBLEM_CODE,"
				+ "FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME from dbo.WORK_ORDER";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		UMH_ITPT_WO wo = null;
		try {
			log.info("Retrieve data from DB table: dbo.WORK_ORDER");
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				wo = new UMH_ITPT_WO();
				wo.Work_Order_ID = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				wo.Parent_Work_Order_ID = GlobalVars.ChangeNull(rs.getString("PARENT_WO_ID"));
				wo.Work_Order_Hierarchy = rs.getShort("WO_HIERARCHY");

				wo.Status = GlobalVars.ChangeNull(rs.getString("WO_STATUS"));
				wo.Status_Time = GlobalVars.ChangeNull(rs.getTimestamp("STATUS_TIME")).getTime();
				wo.Equipment_Code = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_CODE"));

				wo.Location_Code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				wo.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("RPT_FAILURE_CLASS"));
				wo.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("RPT_PROBLEM_CODE"));

				wo.Failure_Class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				wo.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				wo.WO_Description = GlobalVars.ChangeNull(rs.getString("WO_DESCRIPTION"));

				wo.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));
				wo.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				wo.Problem_Occurred_Time = GlobalVars.ChangeNull(rs.getTimestamp("PROBLEM_OCCUR_TIME")).getTime();

				wo.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
				wo.Work_Order_Priority = rs.getShort("WO_PRIORITY");
				wo.Fault_Onsite_Indicator = rs.getInt("FAULT_ON_SITE");

				wo.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));
				wo.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				wo.Caller_Time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();

				wo.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));
				wo.Alarm_Close_Time = GlobalVars.ChangeNull(rs.getTimestamp("ALARM_CLOSE_TIME")).getTime();
				list.add(wo);
			}
			log.info("Successfully retrieve data from DB table: dbo.WORK_ORDER");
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
		final String sql = "SELECT WO_ID,PARENT_WO_ID,WO_HIERARCHY,WO_STATUS,STATUS_TIME,"
				+ "EQUIPMENT_CODE,LOCATION_CODE,RPT_FAILURE_CLASS,RPT_PROBLEM_CODE,"
				+ "FAILURE_CLASS,PROBLEM_CODE,WO_DESCRIPTION,ALARM_ID,REMARKS,PROBLEM_OCCUR_TIME,"
				+ "CONTRACTOR_ID,WO_PRIORITY,FAULT_ON_SITE,CALLER_NAME,CALLER_CONTACT_NO,"
				+ "CALLER_TIME,CSO_NAME,ALARM_CLOSE_TIME from dbo.WORK_ORDER WHERE PARENT_WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		UMH_ITPT_WO wo = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, parentID);
			rs = st.executeQuery();
			while (rs.next()) {
				wo = new UMH_ITPT_WO();
				wo.Work_Order_ID = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				wo.Parent_Work_Order_ID = GlobalVars.ChangeNull(rs.getString("PARENT_WO_ID"));
				wo.Work_Order_Hierarchy = rs.getShort("WO_HIERARCHY");
				wo.Status = GlobalVars.ChangeNull(rs.getString("WO_STATUS"));

				wo.Status_Time = GlobalVars.ChangeNull(rs.getTimestamp("STATUS_TIME")).getTime();
				wo.Equipment_Code = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_CODE"));
				wo.Location_Code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));

				wo.Reported_Failure_Class = GlobalVars.ChangeNull(rs.getString("RPT_FAILURE_CLASS"));
				wo.Reported_Problem_Code = GlobalVars.ChangeNull(rs.getString("RPT_PROBLEM_CODE"));
				wo.Failure_Class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));

				wo.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				wo.WO_Description = GlobalVars.ChangeNull(rs.getString("WO_DESCRIPTION"));
				wo.Alarm_ID = GlobalVars.ChangeNull(rs.getString("ALARM_ID"));

				wo.Remarks = GlobalVars.ChangeNull(rs.getString("REMARKS"));
				wo.Problem_Occurred_Time = GlobalVars.ChangeNull(rs.getTimestamp("PROBLEM_OCCUR_TIME")).getTime();
				wo.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));

				wo.Work_Order_Priority = rs.getShort("WO_PRIORITY");
				wo.Fault_Onsite_Indicator = rs.getInt("FAULT_ON_SITE");
				wo.Caller_Name = GlobalVars.ChangeNull(rs.getString("CALLER_NAME"));

				wo.Caller_Contact_No = GlobalVars.ChangeNull(rs.getString("CALLER_CONTACT_NO"));
				wo.Caller_Time = GlobalVars.ChangeNull(rs.getTimestamp("CALLER_TIME")).getTime();
				wo.CSO_Name = GlobalVars.ChangeNull(rs.getString("CSO_NAME"));

				wo.Alarm_Close_Time = GlobalVars.ChangeNull(rs.getTimestamp("ALARM_CLOSE_TIME")).getTime();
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

	public static void delete(String wo_id) throws SQLException {
		final String sql = "DELETE FROM dbo.WORK_ORDER WHERE WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, wo_id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static boolean isExist(String wo_id) throws SQLException {
		final String sql = "SELECT * FROM dbo.WORK_ORDER WHERE WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, wo_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(con);
			DB_Connection.close(st);
		}

	}
}
