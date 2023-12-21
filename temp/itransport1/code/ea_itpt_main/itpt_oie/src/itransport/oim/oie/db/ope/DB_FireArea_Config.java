package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import org.apache.log4j.Logger;

import itransport.FireAreaPlanMapping;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_FireArea_Config {

	private static Logger log = Logger.getLogger(DB_FireArea_Config.class);

	// Find predefined plan for fire in a specific area
	public static DB_FireArea_Config_Item getOne(int area_id) throws SQLException {
		final String sql = "SELECT FIREAREA_ID,FIRE_PLANT_PLAN,TRAFFIC_FIRE_PLAN,DEACT_VD_PLAN,DEACT_PD_PLAN,DEACT_EME_PLAN,DEACT_VENT_PLAN FROM dbo.FIREAREA_PLAN_CONFIG WHERE FIREAREA_ID=?";

		DB_FireArea_Config_Item ret = null;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, area_id);
			rs = st.executeQuery();

			if (rs.next()) {
				ret = new DB_FireArea_Config_Item();
				ret._firearea_id = rs.getInt("FIREAREA_ID");
				ret._fire_plant_plan = GlobalVars.ChangeNull(rs.getString("FIRE_PLANT_PLAN"));
				ret._traffic_fire_plan = GlobalVars.ChangeNull(rs.getString("TRAFFIC_FIRE_PLAN"));

				ret._deact_vd_plan = GlobalVars.ChangeNull(rs.getString("DEACT_VD_PLAN"));
				ret._deact_pd_plan = GlobalVars.ChangeNull(rs.getString("DEACT_PD_PLAN"));
				ret._deact_emd_plan = GlobalVars.ChangeNull(rs.getString("DEACT_EME_PLAN"));

				ret._deact_vent_plan = GlobalVars.ChangeNull(rs.getString("DEACT_VENT_PLAN"));
			} // if(rs.next())
			else {
				throw new SQLException("Fire Area Config not Found for Area ID=" + area_id);
			}
			return ret;
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	// next function added by Chan Siew Keong
	public static String[] getFireAreaList() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		String[] returnStruct = null;

		short iAreaID;
		String sAreaID;

		log.debug("DB_FireArea_Config.getFireAreaList() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select distinct FIREAREA_ID from DBO.FIREAREA_PLAN_CONFIG";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<String> vtr = new LinkedList<String>();
			while (rs.next()) {
				iAreaID = rs.getShort("FIREAREA_ID");
				sAreaID = "" + iAreaID;
				vtr.add(sAreaID);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new String[0]);
			} else {
				returnStruct = new String[0];
			}
			log.debug("DB_FireArea_Config.getFireAreaList() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getFireAreaList()

	public static FireAreaPlanMapping[] getFireAreaPlanMapping() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		FireAreaPlanMapping[] returnStruct = null;

		short iFireAreaID;
		String deactEmePlan, deactPdPlan, deactVdPlan, deactVentPlan, deactPlantPlan, trafficFirePlan;

		log.debug("DB_FireArea_Config.getFireAreaPlanMapping() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select * from DBO.FIREAREA_PLAN_CONFIG";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<FireAreaPlanMapping> vtr = new LinkedList<FireAreaPlanMapping>();
			while (rs.next()) {
				iFireAreaID = rs.getShort("FIREAREA_ID");
				deactEmePlan = GlobalVars.ChangeNull(rs.getString("DEACT_EME_PLAN"));
				deactPdPlan = GlobalVars.ChangeNull(rs.getString("DEACT_PD_PLAN"));

				deactVdPlan = GlobalVars.ChangeNull(rs.getString("DEACT_VD_PLAN"));
				deactVentPlan = GlobalVars.ChangeNull(rs.getString("DEACT_VENT_PLAN"));
				deactPlantPlan = GlobalVars.ChangeNull(rs.getString("FIRE_PLANT_PLAN"));

				trafficFirePlan = GlobalVars.ChangeNull(rs.getString("TRAFFIC_FIRE_PLAN"));

				FireAreaPlanMapping plan = new FireAreaPlanMapping(iFireAreaID, deactPlantPlan, trafficFirePlan,
						deactVdPlan, deactPdPlan, deactEmePlan, deactVentPlan);
				vtr.add(plan);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new FireAreaPlanMapping[0]);
			} else {
				returnStruct = new FireAreaPlanMapping[0];
			}
			log.debug("DB_FireArea_Config.getFireAreaPlanMapping() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getFireAreaPlanMapping()

	/**
	 * Updates the fireplan in the FIREAREA_PLAN_CONFIG when there is a change
	 * 
	 * @param oldPlan  old plan
	 * @param newPlan  new plan
	 * @param activate Whether the plan is of activation status
	 * @return number of rows updated
	 * @throws SQLException
	 */
	public static int updateFireAreaPlan(String oldPlan, String newPlan, boolean activate) throws SQLException {
		int count = 0;
		log.debug("DB_FireArea_Config.updateFireAreaPlan() START");

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updateFireAreaPlan(oldPlan, newPlan, activate, false);
//				try {
//					_updateFireAreaPlan(oldPlan, newPlan, activate, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_FireArea_Config.updateFireAreaPlan() END");
		return count;
	} // end updateFireAreaPlan()

	/**
	 * Updates the fireplan in the FIREAREA_PLAN_CONFIG when there is a change
	 * 
	 * @param oldPlan      old plan
	 * @param newPlan      new plan
	 * @param activate     Whether the plan is of activation status
	 * @param isFallbackDB Updated to FB-DB?
	 * @return number of rows updated
	 * @throws SQLException
	 * @author Wang Shao Jun
	 */
	private static int _updateFireAreaPlan(String oldPlan, String newPlan, boolean activate, boolean isFallbackDB)
			throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		String update = "";
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			if (activate) {
				update = "update DBO.FIREAREA_PLAN_CONFIG set FIRE_PLANT_PLAN = ? where FIRE_PLANT_PLAN = ?";
				pstmt = conn.prepareStatement(update);
				pstmt.setString(1, newPlan);
				pstmt.setString(2, oldPlan);
				count += pstmt.executeUpdate();
				pstmt.close();

				update = "update DBO.FIREAREA_PLAN_CONFIG set TRAFFIC_FIRE_PLAN = ? where TRAFFIC_FIRE_PLAN = ?";
				pstmt = conn.prepareStatement(update);
				pstmt.setString(1, newPlan);
				pstmt.setString(2, oldPlan);
				count += pstmt.executeUpdate();
				pstmt.close();
			} else {
				update = "update DBO.FIREAREA_PLAN_CONFIG set DEACT_VD_PLAN = ? where DEACT_VD_PLAN = ?";
				pstmt = conn.prepareStatement(update);
				pstmt.setString(1, newPlan);
				pstmt.setString(2, oldPlan);
				count += pstmt.executeUpdate();
				pstmt.close();

				update = "update DBO.FIREAREA_PLAN_CONFIG set DEACT_PD_PLAN = ? where DEACT_PD_PLAN = ?";
				pstmt = conn.prepareStatement(update);
				pstmt.setString(1, newPlan);
				pstmt.setString(2, oldPlan);
				count += pstmt.executeUpdate();
				pstmt.close();

				update = "update DBO.FIREAREA_PLAN_CONFIG set DEACT_EME_PLAN = ? where DEACT_EME_PLAN = ?";
				pstmt = conn.prepareStatement(update);
				pstmt.setString(1, newPlan);
				pstmt.setString(2, oldPlan);
				count += pstmt.executeUpdate();
				pstmt.close();

				update = "update DBO.FIREAREA_PLAN_CONFIG set DEACT_VENT_PLAN = ? where DEACT_VENT_PLAN = ?";
				pstmt = conn.prepareStatement(update);
				pstmt.setString(1, newPlan);
				pstmt.setString(2, oldPlan);
				count += pstmt.executeUpdate();
				pstmt.close();
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _updateFireAreaPlan()

}
