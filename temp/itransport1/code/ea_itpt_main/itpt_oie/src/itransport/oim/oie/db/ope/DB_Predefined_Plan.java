package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.PPCmdStruct;
import itransport.PrdPlanHeaderStruct;
import itransport.PrdPlanStruct;
import itransport.ResponsePrdPlanStruct;
import itransport.SchedulePrdPlanStruct;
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
 * @author not attributable
 * @version 1.0, 10 Jun 2003
 */

public class DB_Predefined_Plan {
	private static Logger log = Logger.getLogger(DB_Predefined_Plan.class);

	private static final String PLAN_TYPE_PREDEFINED = "PREDEFINED_PLAN";
	private static final String PLAN_TYPE_SCHEDULED = "SCHEDULED_PLAN";
	private static final String PLAN_TYPE_RESPONSE = "RESPONSE_PLAN";

	/**
	 * Saves a Predefined Plan to database. Will issue a new ID and return it.
	 * 
	 * @param plan Predefined Plan
	 * @return New PlanID if successful. 0 otherwis3
	 * @throws SQLException
	 */
	public static int savePrdPlan(PrdPlanStruct plan) throws SQLException {
		log.debug("DB_Predefined_Plan.savePrdPlan() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		// Create a new ID from the database and set as the plan's ID.
		// the value of planID as passed in (from IW) has not been assigned.

		int newID = getNextPlanID(PLAN_TYPE_PREDEFINED);
		plan.PP_HEADER.PP_ID = newID;

		try {
			conn = DB_Connection.getOperationConnection(false);

			// save main part of the plan
			pstmt = conn.prepareStatement("insert into DBO.PREDEF_PLAN (PP_ID, PP, PP_TYPE,"
					+ "EXTERNAL_ID,INHIBITION, FIRE_MODE, " + "DEACTIVATION" + ",ZONE_ID)" + /* ver 6.28 */
					"values (?,?,?, ?,?,?, ? ,?)");

			pstmt.setInt(1, plan.PP_HEADER.PP_ID);
			pstmt.setString(2, plan.PP_HEADER.PP);
			pstmt.setShort(3, plan.PP_HEADER.PP_TYPE);

			pstmt.setInt(4, plan.PP_HEADER.EXTERNAL_ID);
			pstmt.setShort(5, plan.PP_HEADER.INHIBITION);
			pstmt.setShort(6, plan.PP_HEADER.FIRE_MODE);

			pstmt.setShort(7, plan.PP_HEADER.DEACTIVATION);

			pstmt.setShort(8, plan.PP_HEADER.ZONE_ID); /* ver 6.28 */

			pstmt.executeUpdate();

			// then the detail
			saveDetails(conn, plan.PP_HEADER.PP_ID, plan.PP_CMD_LIST);
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
		return newID;
	} // end savePrdPlan()

	/**
	 * Deletes the Predefined plan from DB where PPID matches
	 * 
	 * @param plan The plan to be deleted (match bases on PPID)
	 * @return Number of rows affected
	 * @throws SQLException
	 */
	public static int deletePrdPlan(PrdPlanStruct plan) throws SQLException {
		log.debug("DB_Predefined_Plan.deletePrdPlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.PREDEF_PLAN where PP_ID = ?";

			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, plan.PP_HEADER.PP_ID);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.deletePrdPlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // deletePrdPlan

	public static int deleteAllPrdPlan() throws SQLException {
		log.debug("DB_Predefined_Plan.deleteAllPrdPlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.PREDEF_PLAN";

			pstmt = conn.prepareStatement(update);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.deleteAllPrdPlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // deleteAllPrdPlan

	/* ver 6.28 - new pp zone */
	public static PrdPlanHeaderStruct[] getPrdPlanList(short pp_type, short pp_zone, short newFireMode,
			short newActivationFlag) throws SQLException {
		log.debug("DB_Predefined_Plan.getPrdPlanList() START");
		final short ALL_REQUIRED = 2;

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PrdPlanHeaderStruct[] returnStruct = null;
		String query = null;

		try {
			conn = DB_Connection.getOperationConnection();

			if ((newFireMode != ALL_REQUIRED) && (newActivationFlag != ALL_REQUIRED)) {
				if (pp_zone < 0) /* ver 6.28 - choose all zones */
				{
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN "
							+ "where PP_TYPE=? and FIRE_MODE = ? and deactivation = ? ";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, newFireMode);
					pstmt.setShort(3, newActivationFlag);
				} else {
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN "
							+ "where PP_TYPE=? and FIRE_MODE = ? and deactivation = ? and ZONE_ID = ?";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, newFireMode);
					pstmt.setShort(3, newActivationFlag);
					pstmt.setShort(4, pp_zone);
				}

			} else if ((newFireMode == ALL_REQUIRED) && (newActivationFlag == ALL_REQUIRED)) {
				if (pp_zone < 0) /* ver 6.28 - choose all zones */
				{
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN where PP_TYPE=?";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
				} else {
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN where PP_TYPE=? and ZONE_ID = ?";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, pp_zone);
				}
			} else if ((newFireMode != ALL_REQUIRED) && (newActivationFlag == ALL_REQUIRED)) {
				if (pp_zone < 0) /* ver 6.28 - choose all zones */
				{
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN "
							+ "where PP_TYPE=? and FIRE_MODE = ? ";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, newFireMode);
				} else {
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN "
							+ "where PP_TYPE=? and FIRE_MODE = ? and ZONE_ID= ?";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, newFireMode);
					pstmt.setShort(3, pp_zone);
				}
			} else if ((newFireMode == ALL_REQUIRED) && (newActivationFlag != ALL_REQUIRED)) {
				if (pp_zone < 0) /* ver 6.28 - choose all zones */
				{
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN "
							+ "where PP_TYPE=? and deactivation = ? ";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, newActivationFlag);
				} else {
					query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
							+ "FIRE_MODE, DEACTIVATION, ZONE_ID from DBO.PREDEF_PLAN "
							+ "where PP_TYPE=? and deactivation = ? and ZONE_ID = ?";
					pstmt = conn.prepareStatement(query);
					pstmt.setShort(1, pp_type);
					pstmt.setShort(2, newActivationFlag);
					pstmt.setShort(3, pp_zone);
				}
			} else {
				// will not reach here. All four conditions are listed above.
				throw new SQLException("Unhandled situation for getPrdPlanList()");
			}
			log.debug("SQL = [" + query + "] Firemode[" + newFireMode + "] Activation[" + newActivationFlag + "]");

			rs = pstmt.executeQuery();
			LinkedList<PrdPlanHeaderStruct> vtr = new LinkedList<PrdPlanHeaderStruct>();
			short ppType, inhibition, fireMode, deactivation;
			int ppID, extID;
			short zoneid;
			/***** ver 6.28 ********/
			String pp;
			while (rs.next()) {
				ppID = rs.getInt("PP_ID");
				pp = GlobalVars.ChangeNull(rs.getString("PP"));

				ppType = rs.getShort("PP_TYPE");
				extID = rs.getInt("EXTERNAL_ID");
				inhibition = rs.getShort("INHIBITION");
				fireMode = rs.getShort("FIRE_MODE");
				deactivation = rs.getShort("DEACTIVATION");
				zoneid = rs.getShort("ZONE_ID");
				/***** ver 6.28 ********/

				// PrdPlanHeaderStruct planHeader = new
				// PrdPlanHeaderStruct(ppID, pp, ppType, extID, inhibition,
				// fireMode, deactivation);/*****ver 6.28 ********/
				PrdPlanHeaderStruct planHeader = new PrdPlanHeaderStruct(ppID, pp, ppType, extID, inhibition, fireMode,
						deactivation, zoneid);
				/***** ver 6.28 ********/
				vtr.add(planHeader);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new PrdPlanHeaderStruct[0]);
			} else {
				returnStruct = new PrdPlanHeaderStruct[0];
			}
			log.debug("DB_Predefined_Plan.getPrdPlanList() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getPrdPlanList()

	public static PrdPlanStruct getPrdPlan(int plan_id) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		PrdPlanStruct returnStruct = new PrdPlanStruct();
		PrdPlanHeaderStruct planHeader = new PrdPlanHeaderStruct();
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, " + "FIRE_MODE, DEACTIVATION"
					+ ",ZONE_ID " + /* ver 6.28 */
					"from DBO.PREDEF_PLAN where PP_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, plan_id);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				planHeader.PP_ID = rs.getInt("PP_ID");
				planHeader.PP = GlobalVars.ChangeNull(rs.getString("PP"));
				planHeader.PP_TYPE = rs.getShort("PP_TYPE");
				planHeader.EXTERNAL_ID = rs.getInt("EXTERNAL_ID");
				planHeader.INHIBITION = rs.getShort("INHIBITION");
				planHeader.FIRE_MODE = rs.getShort("FIRE_MODE");
				planHeader.DEACTIVATION = rs.getShort("DEACTIVATION");
				planHeader.ZONE_ID = rs.getShort("ZONE_ID");/* ver 6.28 */

				PPCmdStruct[] detail = getDetails(conn, plan_id);
				returnStruct = new PrdPlanStruct(planHeader, sortCmdList(detail));
			} // rs.next()
			else {
				throw new SQLException("Unable to find Plan ID [" + plan_id + "] in table DBO.PREDEF_PLAN");
			}
		} catch (SQLException e) {
			throw e;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getPrdPlan()

	// sort the cmd list by its cmd id
	private static PPCmdStruct[] sortCmdList(PPCmdStruct[] cmdList) {
		Map<Integer, PPCmdStruct> map = new TreeMap<Integer, PPCmdStruct>();
		for (int i = 0; i < cmdList.length; i++) {
			map.put(new Integer(cmdList[i].CMD_ID), cmdList[i]);
		}
		return map.values().toArray(new PPCmdStruct[0]);
	}

	public static String getPrdPlanDesc(int ppID) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		String returnStruct = null;

		log.debug("DB_Predefined_Plan.getPrdPlanDesc() START for plan id=" + ppID);

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PP from DBO.PREDEF_PLAN where PP_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, ppID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnStruct = GlobalVars.ChangeNull(rs.getString("PP"));
			} // rs.next()
			log.debug("DB_Predefined_Plan.getPrdPlanDesc() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getPrdPlanDesc()

	public static PrdPlanStruct[] getAllPrdPlan() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		PrdPlanStruct[] returnStruct;
		PrdPlanStruct ppStruct;

		List<PrdPlanStruct> list = new LinkedList<PrdPlanStruct>();

		log.debug("DB_Predefined_Plan.getAllPrdPlan() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
					+ "FIRE_MODE, DEACTIVATION from DBO.PREDEF_PLAN order by PP_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {

				PrdPlanHeaderStruct planHeader = new PrdPlanHeaderStruct();
				planHeader.PP_ID = rs.getInt("PP_ID");
				planHeader.PP = GlobalVars.ChangeNull(rs.getString("PP"));

				planHeader.PP_TYPE = rs.getShort("PP_TYPE");
				planHeader.EXTERNAL_ID = rs.getInt("EXTERNAL_ID");
				planHeader.INHIBITION = rs.getShort("INHIBITION");

				planHeader.FIRE_MODE = rs.getShort("FIRE_MODE");
				planHeader.DEACTIVATION = rs.getShort("DEACTIVATION");

				PPCmdStruct[] detail = getDetails(conn, planHeader.PP_ID);
				ppStruct = new PrdPlanStruct(planHeader, detail);

				list.add(ppStruct);
			} // while
			returnStruct = list.toArray(new PrdPlanStruct[0]);
			return returnStruct;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getAllPrdPlan()

	/**
	 * Updates predefined plan based on PPID
	 * 
	 * @param plan The new plan
	 * @return number of rows affected
	 * @throws SQLException
	 */
	public static int updatePrdPlan(PrdPlanStruct plan) throws SQLException {
		log.debug("DB_Predefined_Plan.updatePrdPlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection(false);
			// delete the detail of the plan
			deleteDetails(conn, plan.PP_HEADER.PP_ID);

			// then update main part
			update = "update DBO.PREDEF_PLAN set PP = ?, PP_TYPE = ?, EXTERNAL_ID = ?, "
					+ "INHIBITION = ?, FIRE_MODE = ?, DEACTIVATION = ?" + ",ZONE_ID = ? " + /* ver 6.28 */
					"where PP_ID = ?";

			PPCmdStruct[] detail = plan.PP_CMD_LIST;

			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, plan.PP_HEADER.PP);
			pstmt.setShort(2, plan.PP_HEADER.PP_TYPE);
			pstmt.setInt(3, plan.PP_HEADER.EXTERNAL_ID);
			pstmt.setShort(4, plan.PP_HEADER.INHIBITION);
			pstmt.setShort(5, plan.PP_HEADER.FIRE_MODE);
			pstmt.setShort(6, plan.PP_HEADER.DEACTIVATION);
			pstmt.setInt(7, plan.PP_HEADER.ZONE_ID);/* ver 6.28 */
			pstmt.setInt(8, plan.PP_HEADER.PP_ID);

			count = pstmt.executeUpdate();

			// then save detail
			saveDetails(conn, plan.PP_HEADER.PP_ID, detail);
			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
		log.debug("DB_Predefined_Plan.updatePrdPlan() END");
		return count;
	} // end updatePlan()

	public static void updateExternalID(PrdPlanStruct plan, int ext_id) throws SQLException {
		// update the external id in table PREDEF_PLAN

		log.debug("DB_Predefined_Plan.updateExternalID() planID=" + plan.PP_HEADER.PP_ID + ", ext_id=" + ext_id);

		String sql = "UPDATE dbo.PREDEF_PLAN SET EXTERNAL_ID=? WHERE PP_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setInt(i++, ext_id);
			st.setInt(i++, plan.PP_HEADER.PP_ID);
			int ret = st.executeUpdate();
			log.debug("DB_Predefined_Plan.updateExternalID() ret=" + ret);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	/**
	 * Saves a scheduled plan to the database. Issues a new ID and returns it
	 * 
	 * @param scheduled_plan The Scheduled Plan to be added
	 * @return The new ID, or 0 if not successful
	 * @throws SQLException
	 */
	public static int saveScheduledPlan(SchedulePrdPlanStruct scheduled_plan) throws SQLException {
		log.debug("DB_Predefined_Plan.saveScheduledPlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		// Create a new ID from the database and set as the plan's ID.
		// the value of planID as passed in (from IW) has not been assigned.
		int count = 0;
		int newID = getNextPlanID(PLAN_TYPE_SCHEDULED);
		scheduled_plan.SCHEDULE_ID = newID;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.SCHEDULE_PREDEF_PLAN (SCHEDULE_ID, PP_ID, "
					+ "SCHEDULE_DATE, FREQUENCY_TYPE, FREQUENCY) " + "values (?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, scheduled_plan.SCHEDULE_ID);
			pstmt.setInt(2, scheduled_plan.PP_ID);
			pstmt.setTimestamp(3, new java.sql.Timestamp(scheduled_plan.SCHEDULE_DATE));
			pstmt.setShort(4, scheduled_plan.FREQUENCY_TYPE);
			pstmt.setInt(5, scheduled_plan.FREQUENCY);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.saveScheduledPlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		if (count <= 0) {
			return 0; // unable to insert to database
		}
		return newID;
	} // end saveScheduledPlan()

	public static int modifyScheduledPlan(SchedulePrdPlanStruct scheduled_plan) throws SQLException {
		log.debug("DB_Predefined_Plan.modifyScheduledPlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "update DBO.SCHEDULE_PREDEF_PLAN set PP_ID = ?, "
					+ "SCHEDULE_DATE = ?, FREQUENCY_TYPE = ?, FREQUENCY = ? " + "where SCHEDULE_ID = ?";

			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, scheduled_plan.PP_ID);
			pstmt.setTimestamp(2, new java.sql.Timestamp(scheduled_plan.SCHEDULE_DATE));
			pstmt.setShort(3, scheduled_plan.FREQUENCY_TYPE);
			pstmt.setInt(4, scheduled_plan.FREQUENCY);
			pstmt.setInt(5, scheduled_plan.SCHEDULE_ID);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.modifyScheduledPlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end modifyScheduledPlan()

	public static int deleteScheduledPlan(int schedule_id) throws SQLException {
		log.debug("DB_Predefined_Plan.deleteScheduledPlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.SCHEDULE_PREDEF_PLAN where SCHEDULE_ID = ?";

			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, schedule_id);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.deleteScheduledPlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end deleteScheduledPlan()

	/**
	 * Gets a list of scheduled plans based on associated ppID
	 * 
	 * @param ppID PP ID
	 * @return a list of scheduled Plans
	 * @throws SQLException
	 */
	public static SchedulePrdPlanStruct[] getScheduledPlanList(int ppID) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		SchedulePrdPlanStruct[] returnStruct = null;

		log.debug("DB_Predefined_Plan.getScheduledPlanList() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select SCHEDULE_ID, SCHEDULE_DATE, FREQUENCY_TYPE, FREQUENCY "
					+ "from DBO.SCHEDULE_PREDEF_PLAN where PP_ID = ? order by SCHEDULE_ID";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, ppID);
			rs = pstmt.executeQuery();
			int scheduleID;
			long date;
			java.sql.Timestamp dateObj;
			short frequencyType;
			int frequency;
			Vector<SchedulePrdPlanStruct> vtr = new Vector<SchedulePrdPlanStruct>();
			while (rs.next()) {
				scheduleID = rs.getInt("SCHEDULE_ID");
				dateObj = rs.getTimestamp("SCHEDULE_DATE");
				if (dateObj == null) {
					date = 0;
				} else {
					date = dateObj.getTime();
				}
				frequencyType = rs.getShort("FREQUENCY_TYPE");
				frequency = rs.getInt("FREQUENCY");
				SchedulePrdPlanStruct scheduledPlan = new SchedulePrdPlanStruct(scheduleID, ppID, date, frequencyType,
						frequency);
				vtr.add(scheduledPlan);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new SchedulePrdPlanStruct[0]);
			} else {
				returnStruct = new SchedulePrdPlanStruct[0];
			}
			log.debug("DB_Predefined_Plan.getScheduledPlanList() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getScheduledPlanList()

	public static SchedulePrdPlanStruct getScheduledPlan(int schID) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		SchedulePrdPlanStruct returnStruct = null;

		log.debug("DB_Predefined_Plan.getScheduledPlan() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PP_ID, SCHEDULE_DATE, FREQUENCY_TYPE, FREQUENCY "
					+ "from DBO.SCHEDULE_PREDEF_PLAN where SCHEDULE_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, schID);
			rs = pstmt.executeQuery();
			int ppID;
			long date;
			java.sql.Timestamp timeObj;
			short frequencyType;
			int frequency;
			if (rs.next()) {
				ppID = rs.getInt("PP_ID");
				timeObj = rs.getTimestamp("SCHEDULE_DATE");
				if (timeObj == null) {
					date = 0;
				} else {
					date = timeObj.getTime();
				}
				frequencyType = rs.getShort("FREQUENCY_TYPE");
				frequency = rs.getInt("FREQUENCY");
				returnStruct = new SchedulePrdPlanStruct(schID, ppID, date, frequencyType, frequency);
			} else {
				throw new SQLException("Unable to find scheduled plan with ID = " + schID);
			}
			log.debug("DB_Predefined_Plan.getScheduledPlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getScheduledPlan()

	public static SchedulePrdPlanStruct[] getSchedulePlanList() throws SQLException {
		log.debug("DB_Predefined_Plan.getSchedulePlanList() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		SchedulePrdPlanStruct[] returnStruct = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select SCHEDULE_ID, PP_ID, SCHEDULE_DATE, "
					+ "FREQUENCY_TYPE, FREQUENCY from DBO.SCHEDULE_PREDEF_PLAN order by SCHEDULE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<SchedulePrdPlanStruct> vtr = new LinkedList<SchedulePrdPlanStruct>();
			short freqType, freq;
			int scheduleID, ppID;
			java.sql.Timestamp dateObj;
			long date;
			while (rs.next()) {
				scheduleID = rs.getInt("SCHEDULE_ID");
				ppID = rs.getInt("PP_ID");
				dateObj = rs.getTimestamp("SCHEDULE_DATE");
				if (dateObj == null) {
					date = 0;
				} else {
					date = dateObj.getTime();
				}
				freqType = rs.getShort("FREQUENCY_TYPE");
				freq = rs.getShort("FREQUENCY");
				SchedulePrdPlanStruct planHeader = new SchedulePrdPlanStruct(scheduleID, ppID, date, freqType, freq);
				vtr.add(planHeader);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new SchedulePrdPlanStruct[0]);
			} else {
				returnStruct = new SchedulePrdPlanStruct[0];
			}
			log.debug("DB_Predefined_Plan.getSchedulePlanList() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getSchedulePlanList()

	/**
	 * Saves the response plan to database. Issues a new ID and returns it.
	 * 
	 * @param responsePlan The Response Plan
	 * @return The New plan ID. 0 if not successful.
	 * @throws SQLException
	 */
	public static int saveResponsePlan(ResponsePrdPlanStruct responsePlan) throws SQLException {
		log.debug("DB_Predefined_Plan.saveResponsePlan() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		// Create a new ID from the database and set as the plan's ID.
		// the value of planID as passed in (from IW) has not been assigned.
		int count = 0;
		int newID = getNextPlanID(PLAN_TYPE_RESPONSE);
		responsePlan.RES_ID = newID;

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("insert into DBO.RESPONSE_PREDEF_PLAN (RES_ID, PP_ID, EQUIP_ID, "
					+ "ATTR_NAME, ATTR_VALUE) values (?,?,?,?,?)");
			pstmt.setInt(1, responsePlan.RES_ID);
			pstmt.setInt(2, responsePlan.PP_ID);
			pstmt.setString(3, responsePlan.EQT_ID);
			pstmt.setString(4, responsePlan.ATTR_NAME);
			pstmt.setString(5, responsePlan.ATTR_VALUE);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.saveResponsePlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		if (count <= 0) {
			return 0; // unable to insert to database
		}
		return newID;
	} // end saveResponsePlan()

	public static int modifyResponsePlan(ResponsePrdPlanStruct responsePlan) throws SQLException {
		log.debug("DB_Predefined_Plan.modifyResponsePlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "update DBO.RESPONSE_PREDEF_PLAN set EQUIP_ID = ?, " + "ATTR_NAME = ?, ATTR_VALUE = ?, PP_ID = ? "
					+ "where RES_ID = ?";

			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, responsePlan.EQT_ID);
			pstmt.setString(2, responsePlan.ATTR_NAME);
			pstmt.setString(3, responsePlan.ATTR_VALUE);
			pstmt.setInt(4, responsePlan.PP_ID);
			pstmt.setInt(5, responsePlan.RES_ID);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.modifyResponsePlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end modifyResponsePlan()

	public static int deleteResponsePlan(ResponsePrdPlanStruct responsePlan) throws SQLException {
		log.debug("DB_Predefined_Plan.deleteResponsePlan() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.RESPONSE_PREDEF_PLAN where RES_ID = ?";

			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, responsePlan.RES_ID);
			count = pstmt.executeUpdate();

			log.debug("DB_Predefined_Plan.deleteResponsePlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end deleteResponsePlan()

	/**
	 * Gets a list of response plans based on ppID
	 * 
	 * @param ppID PPID
	 * @return a list of response plans
	 * @throws SQLException
	 */
	public static ResponsePrdPlanStruct[] getResponsePlanList(int ppID) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		ResponsePrdPlanStruct[] returnStruct = null;

		log.debug("DB_Predefined_Plan.getResponsePlanList() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select RES_ID, EQUIP_ID, ATTR_NAME, ATTR_VALUE  "
					+ "from DBO.RESPONSE_PREDEF_PLAN where PP_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, ppID);
			rs = pstmt.executeQuery();
			int resID;
			String eqtID, attrName, attrValue;
			Vector<ResponsePrdPlanStruct> vtr = new Vector<ResponsePrdPlanStruct>();
			while (rs.next()) {
				resID = rs.getInt("RES_ID");
				eqtID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				attrName = GlobalVars.ChangeNull(rs.getString("ATTR_NAME"));
				attrValue = GlobalVars.ChangeNull(rs.getString("ATTR_VALUE"));
				ResponsePrdPlanStruct responsePlan = new ResponsePrdPlanStruct(resID, ppID, eqtID, attrName, attrValue);
				vtr.add(responsePlan);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new ResponsePrdPlanStruct[0]);
			} else {
				returnStruct = new ResponsePrdPlanStruct[0];
			}
			log.debug("DB_Predefined_Plan.getResponsePlanList() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getResponsePlanList()

	/**
	 * Gets response plan based on response plan ID
	 * 
	 * @param resID response plan ID
	 * @return response plan
	 * @throws SQLException
	 */
	public static ResponsePrdPlanStruct getResponsePlan(int resID) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		ResponsePrdPlanStruct returnStruct = null;

		log.debug("DB_Predefined_Plan.getResponsePlan() START, response plan id=" + resID);

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PP_ID, EQUIP_ID, ATTR_NAME, ATTR_VALUE  "
					+ "from DBO.RESPONSE_PREDEF_PLAN where RES_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, resID);
			rs = pstmt.executeQuery();
			int ppID;
			String eqtID, attrName, attrValue;
			if (rs.next()) {
				ppID = rs.getInt("PP_ID");
				eqtID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				attrName = GlobalVars.ChangeNull(rs.getString("ATTR_NAME"));
				attrValue = GlobalVars.ChangeNull(rs.getString("ATTR_VALUE"));
				returnStruct = new ResponsePrdPlanStruct(resID, ppID, eqtID, attrName, attrValue);
			} else {
				throw new SQLException("Unable to find response plan with ID " + resID);
			}
			log.debug("DB_Predefined_Plan.getResponsePlan() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getResponsePlan()

	public static ResponsePrdPlanStruct[] getAllResponsePlan() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		List<ResponsePrdPlanStruct> ll = new LinkedList<ResponsePrdPlanStruct>();

		log.info("DB_Predefined_Plan.getAllResponsePlan() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select RES_ID, EQUIP_ID, ATTR_NAME, ATTR_VALUE, PP_ID "
					+ "from DBO.RESPONSE_PREDEF_PLAN";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ResponsePrdPlanStruct returnStruct = new ResponsePrdPlanStruct();
				returnStruct.RES_ID = rs.getInt("RES_ID");
				returnStruct.EQT_ID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				returnStruct.ATTR_NAME = GlobalVars.ChangeNull(rs.getString("ATTR_NAME"));
				returnStruct.ATTR_VALUE = GlobalVars.ChangeNull(rs.getString("ATTR_VALUE"));
				returnStruct.PP_ID = rs.getInt("PP_ID");
				ll.add(returnStruct);
			} // rs.next()
			log.info("DB_Predefined_Plan.getAllResponsePlan() END");
			return ll.toArray(new ResponsePrdPlanStruct[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getResponsePlan()

	private static int getNextPlanID(String planType) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		String query = null;
		int id = 0;

		if (planType.equals(PLAN_TYPE_PREDEFINED)) {
			query = "select dbo.PP_ID_SEQ.NEXTVAL from dual";
		} else if (planType.equals(PLAN_TYPE_SCHEDULED)) {
			query = "select dbo.SCHEDULE_ID_SEQ.NEXTVAL from dual";
		} else if (planType.equals(PLAN_TYPE_RESPONSE)) {
			query = "select dbo.RES_ID_SEQ.NEXTVAL from dual";
		}

		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				id = rs.getInt(1);
			}
		} catch (SQLException e) {
			throw new SQLException("Unable to get next ID for [" + planType + "]");
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("ID obtained from DB=[" + id + "]");
		// return 1000; // for testing
		return id;
	} // end getNextPlanID

	public static PrdPlanStruct getPrdPlanByPP(String pp) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;

		PrdPlanStruct returnStruct = new PrdPlanStruct();
		PrdPlanHeaderStruct planHeader = new PrdPlanHeaderStruct();
		log.debug("DB_Predefined_Plan.getPrdPlanByPP() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PP_ID, PP, PP_TYPE, EXTERNAL_ID, INHIBITION, "
					+ "FIRE_MODE, DEACTIVATION from DBO.PREDEF_PLAN where PP = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, pp);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				planHeader.PP_ID = rs.getInt("PP_ID");
				planHeader.PP = pp;
				planHeader.PP_TYPE = rs.getShort("PP_TYPE");
				planHeader.EXTERNAL_ID = rs.getInt("EXTERNAL_ID");
				planHeader.INHIBITION = rs.getShort("INHIBITION");
				planHeader.FIRE_MODE = rs.getShort("FIRE_MODE");
				planHeader.DEACTIVATION = rs.getShort("DEACTIVATION");

				PPCmdStruct[] detail = getDetails(conn, planHeader.PP_ID);
				returnStruct = new PrdPlanStruct(planHeader, detail);
			} // rs.next()
			else {
				throw new SQLException("Unable to find Plan for pp=" + pp + "] in table DBO.PREDEF_PLAN");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getPrdPlan()

	private static void saveDetails(Connection con, int pp_id, PPCmdStruct[] data) throws SQLException {
		final String sql = "INSERT INTO dbo.PREDEF_PLAN_DETAIL(PP_ID,CMD_NO,SYS_ID,CTRL_TYPE,EQUIP_SITE_ID,CMD_PARA,CONFIRM,Ack) VALUES (?,?,?, ?,?,?, ?,?)";
		PreparedStatement st = null;

		try {
			st = con.prepareStatement(sql);
			for (int i = 0; i < data.length; i++) {
				if (data[i].CTRL_TYPE.equalsIgnoreCase("AL") || data[i].CTRL_TYPE.equalsIgnoreCase("CAL")) {

				}
				st.setInt(1, pp_id);
				st.setInt(2, data[i].CMD_ID);
				st.setString(3, data[i].SYS_ID);

				st.setString(4, data[i].CTRL_TYPE);
				st.setString(5, data[i].EQT_SITE_ID);
				st.setString(6, data[i].CMD_PARA);

				st.setShort(7, data[i].CONFIRM);
				st.setInt(8, data[i].ack);
				st.addBatch();
			}
			st.executeBatch(); // .executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
		}
	}

	private static PPCmdStruct[] getDetails(Connection con, int pp_id) throws SQLException {
		final String sql = "SELECT PP_ID,CMD_NO,SYS_ID,CTRL_TYPE,EQUIP_SITE_ID,CMD_PARA,CONFIRM, Ack FROM dbo.PREDEF_PLAN_DETAIL WHERE PP_ID=?";

		List<PPCmdStruct> list = new LinkedList<PPCmdStruct>();
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = con.prepareStatement(sql);
			st.setInt(1, pp_id);
			rs = st.executeQuery();
			while (rs.next()) {
				PPCmdStruct ret = new PPCmdStruct();
				ret.CMD_ID = rs.getInt("CMD_NO");
				ret.SYS_ID = GlobalVars.ChangeNull(rs.getString("SYS_ID"));
				ret.CTRL_TYPE = GlobalVars.ChangeNull(rs.getString("CTRL_TYPE"));

				ret.EQT_SITE_ID = GlobalVars.ChangeNull(rs.getString("EQUIP_SITE_ID"));
				ret.CMD_PARA = GlobalVars.ChangeNull(rs.getString("CMD_PARA"));
				ret.CONFIRM = rs.getShort("CONFIRM");

				ret.ack = rs.getInt("Ack");
				list.add(ret);
			} // while(rs.next())
			return list.toArray(new PPCmdStruct[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
		}
	}

	private static void deleteDetails(Connection con, int pp_id) throws SQLException {
		final String sql = "DELETE FROM dbo.PREDEF_PLAN_DETAIL WHERE PP_ID=?";

		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = con.prepareStatement(sql);
			st.setInt(1, pp_id);
			rs = st.executeQuery();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
		}
	}

	public static void updateDetails(int pp_id, PPCmdStruct[] data) throws SQLException {
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			deleteDetails(conn, pp_id);
			saveDetails(conn, pp_id, data);
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	/*************************** ver 6.25 - GAL ******************************/
	/*-----------------to add a new Glide PP type, action list--------------*/
	public static String[] getActionList(String regID) throws SQLException {
		final String sql = "SELECT ACTION_LIST_ID FROM dbo.GLIDE_ACTION_LIST WHERE REGION_NAME=?";

		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<String> list = new LinkedList<String>();

		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);

			st.setString(1, regID);
			rs = st.executeQuery();
			while (rs.next()) {
				list.add(rs.getString("ACTION_LIST_ID"));
			} // while(rs.next())
			return list.toArray(new String[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	/*************************** ver 6.25 - GAL ******************************/
	/*-----------------to add a new Glide PP type, action list--------------*/
	public static String getCommandList(String actionList) throws SQLException {
		final String sql = "SELECT COMMAND_LIST FROM dbo.GLIDE_ACTION_LIST WHERE ACTION_LIST_ID=?";

		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
//		List list = new LinkedList<Object>();
		String commandList = "";
		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);

			st.setString(1, actionList);
			rs = st.executeQuery();

			while (rs.next()) {
				commandList = rs.getString("COMMAND_LIST");
			} // while(rs.next())
			return commandList;
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	// public static void resetAckFields(int pp_id) throws SQLException {
	// String sql="UPDATE dbo.PREDEF_PLAN_DETAIL SET PreAck=? WHERE PP_ID=?";
	// Connection conn = null;
	// PreparedStatement st = null;
	// try {
	// conn = DB_Connection.getOperationConnection();
	// st=conn.prepareStatement(sql);
	// st.setInt(1,EMAS_RC_Base.ACK_NOVALUE);
	// st.setInt(2,pp_id);
	// st.executeUpdate();
	// }
	// catch (SQLException e) {
	// throw e;
	// }
	// finally {
	// DB_Connection.close(st);
	// DB_Connection.closeOpe(conn);
	// }
	// }

}
