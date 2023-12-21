package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.IrAccidentTypeStruct;
import itransport.IrBrkdnTypeStruct;
import itransport.IrDangerTypeStruct;
import itransport.IrDirStruct;
import itransport.IrEntranceStruct;
import itransport.IrExitStruct;
import itransport.IrLaneBlkStruct;
import itransport.IrLocCodeStruct;
import itransport.IrLocTypeStruct;
import itransport.IrMiscSituationStruct;
import itransport.IrObstacleTypeStruct;
import itransport.IrOpinionStruct;
import itransport.IrPartnerTypeStruct;
import itransport.IrPlantFailureStruct;
import itransport.IrRdwkTypeStruct;
import itransport.IrRoadStateStruct;
import itransport.IrSourceStruct;
import itransport.IrTemApStatusStruct;
import itransport.IrTowingTypeStruct;
import itransport.IrTpClearanceStruct;
import itransport.IrTrafficStateStruct;
import itransport.IrTypeStruct;
import itransport.IrVehCateStruct;
import itransport.IrVeriStateStruct;
import itransport.IrVisibilityStruct;
import itransport.IrWeatherDetailStruct;
import itransport.IrWeatherEventStruct;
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
 * @version 1.0
 */

public class DB_IR_Label {
	private static Logger log = Logger.getLogger(DB_IR_Label.class);

	public static IrVehCateStruct[] getConfigIRVehCate() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrVehCateStruct> vtr = new LinkedList<IrVehCateStruct>();
		IrVehCateStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRVehCate() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select VEH_CAT_ID, VEH_CAT_DESC, TOW_FLAG, DISP_SEQ from DBO.IR_VEH_CAT where DISP_SEQ >=0 order by DISP_SEQ"; // ver
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq, tow;
			String desc;
			while (rs.next()) {
				id = rs.getShort("VEH_CAT_ID");
				desc = GlobalVars.ChangeNull(rs.getString("VEH_CAT_DESC"));
				tow = rs.getShort("TOW_FLAG");
				seq = rs.getShort("DISP_SEQ");
				IrVehCateStruct struct = new IrVehCateStruct(id, desc, tow, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrVehCateStruct[0]);
			} else {
				returnStruct = new IrVehCateStruct[0];
			}
			log.debug("DB_IR.getConfigIRVehCate() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRVehCate

	public static IrTemApStatusStruct[] getConfigIRTEMAPStatus() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		List<IrTemApStatusStruct> vtr = new LinkedList<IrTemApStatusStruct>();
		IrTemApStatusStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRTEMAPStatus() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select TEM_AP_STATUS_ID, TEM_AP_STATUS_DESC from DBO.IR_TEM_AP_STATUS order by TEM_AP_STATUS_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id;
			String desc;
			while (rs.next()) {
				id = rs.getShort(1); // "TEM_AP_STATUS_ID");
				desc = GlobalVars.ChangeNull(rs.getString(2)); // "TEM_AP_STATUS_DESC");
				IrTemApStatusStruct struct = new IrTemApStatusStruct(id, desc);
				vtr.add(struct);
			}

			log.debug("DB_IR.getConfigIRTEMAPStatus() VTR: size = " + vtr.size());
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrTemApStatusStruct[0]);

			} else {
				returnStruct = new IrTemApStatusStruct[0];
			}
			log.debug("DB_IR.getConfigIRTEMAPStatus() END.");
			vtr.clear();
			vtr = null;
			return returnStruct;
		} catch (SQLException e) {
			log.debug("*DB_IR.getConfigIRTEMAPStatus() Encountering SQLException: " + e.getMessage()); // test
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end getConfigIRTEMAPStatus

	public static IrWeatherDetailStruct[] getConfigIRWeatherDetail() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrWeatherDetailStruct> vtr = new LinkedList<IrWeatherDetailStruct>();
		IrWeatherDetailStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRWeatherDetail() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select WEATHER_DETAIL_ID, WEATHER_DETAIL_DESC, DISP_SEQ, WEATHER_EVENT_ID from DBO.IR_WEATHER_DETAIL where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																												// 6.24
																																												// "where
																																												// DISP_SEQ
																																												// >=0"
																																												// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq, eventID;
			String desc;
			while (rs.next()) {
				id = rs.getShort("WEATHER_DETAIL_ID");
				desc = GlobalVars.ChangeNull(rs.getString("WEATHER_DETAIL_DESC"));
				eventID = rs.getShort("WEATHER_EVENT_ID");
				seq = rs.getShort("DISP_SEQ");
				IrWeatherDetailStruct struct = new IrWeatherDetailStruct(id, eventID, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrWeatherDetailStruct[0]);
			} else {
				returnStruct = new IrWeatherDetailStruct[0];
			}
			log.debug("DB_IR.getConfigIRWeatherDetail() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRWeatherDetail

	public static IrWeatherEventStruct[] getConfigIRWeatherEvent() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrWeatherEventStruct> vtr = new LinkedList<IrWeatherEventStruct>();
		IrWeatherEventStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRWeatherEvent() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select WEATHER_EVENT_ID, WEATHER_EVENT_DESC, DISP_SEQ from DBO.IR_WEATHER_EVENT where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																							// 6.24
																																							// "where
																																							// DISP_SEQ
																																							// >=0"
																																							// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("WEATHER_EVENT_ID");
				desc = GlobalVars.ChangeNull(rs.getString("WEATHER_EVENT_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrWeatherEventStruct struct = new IrWeatherEventStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrWeatherEventStruct[0]);
			} else {
				returnStruct = new IrWeatherEventStruct[0];
			}
			log.debug("DB_IR.getConfigIRWeatherEvent() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRWeatherEvent

	public static IrOpinionStruct[] getConfigIROpinion() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrOpinionStruct> vtr = new LinkedList<IrOpinionStruct>();
		IrOpinionStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIROpinion() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select OPINION_ID, OPINION_DESC, DISP_SEQ from DBO.IR_OPINION where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																		// 6.24
																																		// "where
																																		// DISP_SEQ
																																		// >=0"
																																		// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("OPINION_ID");
				desc = GlobalVars.ChangeNull(rs.getString("OPINION_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrOpinionStruct struct = new IrOpinionStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrOpinionStruct[0]);
			} else {
				returnStruct = new IrOpinionStruct[0];
			}
			log.debug("DB_IR.getConfigIROpinion() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIROpinion

	public static IrVisibilityStruct[] getConfigIRVisibility() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrVisibilityStruct> vtr = new LinkedList<IrVisibilityStruct>();
		IrVisibilityStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRVisibility() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select VISIBILITY_ID, VISIBILITY_DESC, DISP_SEQ from DBO.IR_VISIBILITY where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																				// 6.24
																																				// "where
																																				// DISP_SEQ
																																				// >=0"
																																				// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("VISIBILITY_ID");
				desc = GlobalVars.ChangeNull(rs.getString("VISIBILITY_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrVisibilityStruct struct = new IrVisibilityStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrVisibilityStruct[0]);
			} else {
				returnStruct = new IrVisibilityStruct[0];
			}
			log.debug("DB_IR.getConfigIRVisibility() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRVisibility

	public static IrBrkdnTypeStruct[] getConfigIRBrkdnType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrBrkdnTypeStruct> vtr = new LinkedList<IrBrkdnTypeStruct>();
		IrBrkdnTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRBrkdnType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select BREAKDOWN_TYPE_ID, BREAKDOWN_TYPE_DESC, DISP_SEQ from DBO.IR_BREAKDOWN_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																							// 6.24
																																							// "where
																																							// DISP_SEQ
																																							// >=0"
																																							// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("BREAKDOWN_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("BREAKDOWN_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrBrkdnTypeStruct struct = new IrBrkdnTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrBrkdnTypeStruct[0]);
			} else {
				returnStruct = new IrBrkdnTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRBrkdnType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRBrkdnType

	public static IrTrafficStateStruct[] getConfigIRTrafficState() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrTrafficStateStruct> vtr = new LinkedList<IrTrafficStateStruct>();
		IrTrafficStateStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRTrafficState() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select TRAFFIC_STATE_ID, TRAFFIC_STATE_DESC, DISP_SEQ from DBO.IR_TRAFFIC_STATE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																							// 6.24
																																							// "where
																																							// DISP_SEQ
																																							// >=0"
																																							// added
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("TRAFFIC_STATE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("TRAFFIC_STATE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrTrafficStateStruct struct = new IrTrafficStateStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrTrafficStateStruct[0]);
			} else {
				returnStruct = new IrTrafficStateStruct[0];
			}
			log.debug("DB_IR.getConfigIRTrafficState() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRTrafficState

	public static IrObstacleTypeStruct[] getConfigIRObstacleType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrObstacleTypeStruct> vtr = new LinkedList<IrObstacleTypeStruct>();
		IrObstacleTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRObstacleType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select OBSTACLE_TYPE_ID, OBSTACLE_TYPE_DESC, DISP_SEQ from DBO.IR_OBSTACLE_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																							// 6.24
																																							// "where
																																							// DISP_SEQ
																																							// >=0"
																																							// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("OBSTACLE_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("OBSTACLE_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrObstacleTypeStruct struct = new IrObstacleTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrObstacleTypeStruct[0]);
			} else {
				returnStruct = new IrObstacleTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRObstacleType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRObstacleType

	public static IrTpClearanceStruct[] getConfigIRTPClearance() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrTpClearanceStruct> vtr = new LinkedList<IrTpClearanceStruct>();
		IrTpClearanceStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRTPClearance() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select TP_CLEARANCE_ID, TP_CLEARANCE_DESC from DBO.IR_TP_CLEARANCE ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			short count = 0;
			while (rs.next()) {
				id = rs.getShort("TP_CLEARANCE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("TP_CLEARANCE_DESC"));
				seq = count++; // no sequence in DB. increament counter on every
								// record read.
				IrTpClearanceStruct struct = new IrTpClearanceStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrTpClearanceStruct[0]);
			} else {
				returnStruct = new IrTpClearanceStruct[0];
			}
			log.debug("DB_IR.getConfigIRTPClearance() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRTPClearance

	public static IrRdwkTypeStruct[] getConfigIRRdwkType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrRdwkTypeStruct> vtr = new LinkedList<IrRdwkTypeStruct>();
		IrRdwkTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRRdwkType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select RDWK_TYPE_ID, RDWK_TYPE_DESC, DISP_SEQ from DBO.IR_RDWK_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																				// 6.24
																																				// "where
																																				// DISP_SEQ
																																				// >=0"
																																				// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("RDWK_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("RDWK_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrRdwkTypeStruct struct = new IrRdwkTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrRdwkTypeStruct[0]);
			} else {
				returnStruct = new IrRdwkTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRRdwkType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRRdwkType

	public static IrPartnerTypeStruct[] getConfigIRPartnerType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrPartnerTypeStruct> vtr = new LinkedList<IrPartnerTypeStruct>();
		IrPartnerTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRPartnerType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select PARTNER_TYPE_ID, PARTNER_TYPE_DESC, DISP_SEQ from DBO.IR_PARTNER_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																						// 6.24
																																						// "where
																																						// DISP_SEQ
																																						// >=0"
																																						// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("PARTNER_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("PARTNER_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrPartnerTypeStruct struct = new IrPartnerTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrPartnerTypeStruct[0]);
			} else {
				returnStruct = new IrPartnerTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRPartnerType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRPartnerType

	public static IrDangerTypeStruct[] getConfigIRDangerType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrDangerTypeStruct> vtr = new LinkedList<IrDangerTypeStruct>();
		IrDangerTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRDangerType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select DANGER_TYPE_ID, DANGER_TYPE_DESC, DISP_SEQ from DBO.IR_DANGER_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																					// 6.24
																																					// "where
																																					// DISP_SEQ
																																					// >=0"
																																					// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("DANGER_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("DANGER_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrDangerTypeStruct struct = new IrDangerTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrDangerTypeStruct[0]);
			} else {
				returnStruct = new IrDangerTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRDangerType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRDangerType

	public static IrTowingTypeStruct[] getConfigIRTowingType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrTowingTypeStruct> vtr = new LinkedList<IrTowingTypeStruct>();
		IrTowingTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRTowingType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select TOWING_TYPE_ID, TOWING_TYPE_DESC, DISP_SEQ from DBO.IR_TOWING_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																					// 6.24
																																					// "where
																																					// DISP_SEQ
																																					// >=0"
																																					// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("TOWING_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("TOWING_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrTowingTypeStruct struct = new IrTowingTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrTowingTypeStruct[0]);
			} else {
				returnStruct = new IrTowingTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRTowingType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRTowingType

	public static IrAccidentTypeStruct[] getConfigIRAccidentType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrAccidentTypeStruct> vtr = new LinkedList<IrAccidentTypeStruct>();
		IrAccidentTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRAccidentType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select ACC_TYPE_ID, ACC_TYPE_DESC, DISP_SEQ from DBO.IR_ACCIDENT_TYPE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																				// 6.24
																																				// "where
																																				// DISP_SEQ
																																				// >=0"
																																				// added
																																				// ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("ACC_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("ACC_TYPE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrAccidentTypeStruct struct = new IrAccidentTypeStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrAccidentTypeStruct[0]);
			} else {
				returnStruct = new IrAccidentTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRAccidentType() END");
		} catch (SQLException e) {
			log.debug("DB_IR.getConfigIRAccidentType() SQLException");
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRAccidentType

	public static IrSourceStruct[] getConfigIRSource() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrSourceStruct> vtr = new LinkedList<IrSourceStruct>();
		IrSourceStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRSource() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select SOURCE_ID, SOURCE_DESC, DISP_SEQ from DBO.IR_SOURCE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																	// 6.24
																																	// "where
																																	// DISP_SEQ
																																	// >=0"
																																	// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("SOURCE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("SOURCE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrSourceStruct struct = new IrSourceStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrSourceStruct[0]);
			} else {
				returnStruct = new IrSourceStruct[0];
			}
			log.debug("DB_IR.getConfigIRSource() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRSource

	public static IrLaneBlkStruct[] getConfigIRLaneBlk() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrLaneBlkStruct> vtr = new LinkedList<IrLaneBlkStruct>();
		IrLaneBlkStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRLaneBlk() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select LANE_BLOCKAGE_ID, LANE_BLOCKAGE_DESC from DBO.IR_LANE_BLOCKAGE order by LANE_BLOCKAGE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id;
			String desc;
			while (rs.next()) {
				id = rs.getShort("LANE_BLOCKAGE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("LANE_BLOCKAGE_DESC"));
				IrLaneBlkStruct struct = new IrLaneBlkStruct(id, desc);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrLaneBlkStruct[0]);
			} else {
				returnStruct = new IrLaneBlkStruct[0];
			}
			log.debug("DB_IR.getConfigIRLaneBlk() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRLaneBlk

	public static IrVeriStateStruct[] getConfigIRVeriState() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrVeriStateStruct> vtr = new LinkedList<IrVeriStateStruct>();
		IrVeriStateStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRVeriState() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select VERI_STATE_ID, VERI_STATE_DESC from DBO.IR_VERI_STATE order by VERI_STATE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id;
			String desc;
			while (rs.next()) {
				id = rs.getShort("VERI_STATE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("VERI_STATE_DESC"));
				IrVeriStateStruct struct = new IrVeriStateStruct(id, desc);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrVeriStateStruct[0]);
			} else {
				returnStruct = new IrVeriStateStruct[0];
			}
			log.debug("DB_IR.getConfigIRVeriState() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRVeriState

	public static IrLocCodeStruct[] getConfigIRLocCode() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrLocCodeStruct> vtr = new LinkedList<IrLocCodeStruct>();
		IrLocCodeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRLocCode() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select LOC_CODE_ID, LOC_TYPE_ID, LOC_CODE_DESC from DBO.IR_LOC_CODE order by LOC_TYPE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short locCodeID, locTypeID;
			String desc;
			while (rs.next()) {
				locCodeID = rs.getShort("LOC_CODE_ID");
				locTypeID = rs.getShort("LOC_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("LOC_CODE_DESC"));
				IrLocCodeStruct struct = new IrLocCodeStruct(locCodeID, locTypeID, desc);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrLocCodeStruct[0]);
			} else {
				returnStruct = new IrLocCodeStruct[0];
			}

			log.debug("DB_IR.getConfigIRLocCode() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRLocCode

	public static IrLocTypeStruct[] getConfigIRLocType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrLocTypeStruct> vtr = new LinkedList<IrLocTypeStruct>();
		IrLocTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRLocType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select LOC_TYPE_ID, LOC_TYPE_DESC from DBO.IR_LOC_TYPE order by LOC_TYPE_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id;
			String desc;
			while (rs.next()) {
				id = rs.getShort("LOC_TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("LOC_TYPE_DESC"));
				IrLocTypeStruct struct = new IrLocTypeStruct(id, desc);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrLocTypeStruct[0]);
			} else {
				returnStruct = new IrLocTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRLocType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRLocType

	public static IrDirStruct[] getConfigIRDir() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrDirStruct> vtr = new LinkedList<IrDirStruct>();
		IrDirStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRDir() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select DIR_ID, EWAY_NAME, DIR_DESC from DBO.IR_DIR";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id;
			String desc;
			String eway;
			while (rs.next()) {
				id = rs.getShort("DIR_ID");
				desc = GlobalVars.ChangeNull(rs.getString("DIR_DESC"));
				eway = GlobalVars.ChangeNull(rs.getString("EWAY_NAME"));
				IrDirStruct struct = new IrDirStruct(id, eway, desc);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrDirStruct[0]);
			} else {
				returnStruct = new IrDirStruct[0];
			}
			log.debug("DB_IR.getConfigIRDir() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRDir

	public static IrTypeStruct[] getConfigIRType() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrTypeStruct> vtr = new LinkedList<IrTypeStruct>();
		IrTypeStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRType() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select TYPE_ID,TYPE_DESC from DBO.IR_TYPE ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id;
			String desc;
			while (rs.next()) {
				id = rs.getShort("TYPE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("TYPE_DESC"));
				if (desc == null) {
					desc = "";
				}
				IrTypeStruct struct = new IrTypeStruct(id, desc);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrTypeStruct[0]);
			} else {
				returnStruct = new IrTypeStruct[0];
			}
			log.debug("DB_IR.getConfigIRType() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRType()

	public static IrEntranceStruct[] getConfigIREntrance() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrEntranceStruct> vtr = new LinkedList<IrEntranceStruct>();
		IrEntranceStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIREntrance() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select OBJ_ID, ROAD_NAME, REF_POINT, DIR, "
					+ "SLIP_DESC from DBO.EWAY_LAYOUT where OBJ_TYPE = ? order by OBJ_ID";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, "ENT"); // for entrance only
			rs = pstmt.executeQuery();
			short dir;
			String entCode, entName, ewayLab;
			float kmMark;
			while (rs.next()) {
				dir = rs.getShort("DIR");
				entCode = GlobalVars.ChangeNull(rs.getString("OBJ_ID"));
				if (entCode == null) {
					entCode = "";
				}
				entName = GlobalVars.ChangeNull(rs.getString("SLIP_DESC"));
				if (entName == null) {
					entName = "";
				}
				ewayLab = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				if (ewayLab == null) {
					ewayLab = "";
				}
				kmMark = rs.getFloat("REF_POINT");
				IrEntranceStruct struct = new IrEntranceStruct(entCode, entName, ewayLab, dir, kmMark);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrEntranceStruct[0]);
			} else {
				returnStruct = new IrEntranceStruct[0];
			}
			log.debug("DB_IR.getConfigIREntrance() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIREntrance()

	public static IrExitStruct[] getConfigIRExit() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrExitStruct> vtr = new LinkedList<IrExitStruct>();
		IrExitStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRExit() START");

		try {
			conn = DB_Connection.getOperationConnection();

			final String query = "select OBJ_ID, ROAD_NAME, REF_POINT, DIR, "
					+ "SLIP_DESC from DBO.EWAY_LAYOUT where OBJ_TYPE = ? order by OBJ_ID";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, "EXI"); // for exit only
			rs = pstmt.executeQuery();
			short dir;
			String extCode, extName, ewayLab;
			float kmMark;
			while (rs.next()) {
				dir = rs.getShort("DIR");
				extCode = GlobalVars.ChangeNull(rs.getString("OBJ_ID"));
				if (extCode == null) {
					extCode = "";
				}
				extName = GlobalVars.ChangeNull(rs.getString("SLIP_DESC"));
				if (extName == null) {
					extName = "";
				}
				ewayLab = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				if (ewayLab == null) {
					ewayLab = "";
				}
				kmMark = rs.getFloat("REF_POINT");
				IrExitStruct struct = new IrExitStruct(extCode, extName, ewayLab, dir, kmMark);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrExitStruct[0]);
			} else {
				returnStruct = new IrExitStruct[0];
			}
			log.debug("DB_IR.getConfigIRExit() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRExit()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRType(IrTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRType() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_TYPE (TYPE_ID, TYPE_DESC) " + " values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].TYPE_ID);
				pstmt.setString(2, structList[i].TYPE_DESC);
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRType() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRDir(IrDirStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRDir() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_DIR";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_DIR (DIR_ID, DIR_DESC, EWAY_NAME) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].DIR_ID);
				pstmt.setString(2, structList[i].DIR_DESC);
				pstmt.setString(3, structList[i].EWAY_NAME);
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRDir() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRDir()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRLocType(IrLocTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRLocType() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_LOC_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_LOC_TYPE (LOC_TYPE_ID, LOC_TYPE_DESC) " + " values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].LOC_TYPE_ID);
				pstmt.setString(2, structList[i].LOC_TYPE_DESC);
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRLocType() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRLocType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRLocCode(IrLocCodeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRLocCode() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_LOC_CODE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_LOC_CODE (LOC_CODE_ID, LOC_TYPE_ID, " + "LOC_CODE_DESC) values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].LOC_CODE_ID);
				pstmt.setShort(2, structList[i].LOC_TYPE_ID);
				pstmt.setString(3, structList[i].LOC_CODE_DESC);
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRLocCode() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRLocCode()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRVeriState(IrVeriStateStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRVeriState() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_VERI_STATE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_VERI_STATE (VERI_STATE_ID, VERI_STATE_DESC) " + " values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].VERI_STATE_ID);
				pstmt.setString(2, structList[i].VERI_STATE_DESC);
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRVeriState() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRVeriState()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRLaneBlk(IrLaneBlkStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRLaneBlk() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_LANE_BLOCKAGE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_LANE_BLOCKAGE (LANE_BLOCKAGE_ID, LANE_BLOCKAGE_DESC) " + "values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].LANE_BLOCKAGE_ID);
				pstmt.setString(2, structList[i].LANE_BLOCKAGE_DESC);
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRLaneBlk() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRLaneBlk()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRSource(IrSourceStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRSource() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRSource(structList, false);
//				try {
//					_setConfigIRSource(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRSource() END");
		return count;
	} // end setConfigIRSource()

	/**
	 * Re-config the IR source in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR source configuration
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRSource(IrSourceStruct[] structList, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_SOURCE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_SOURCE (SOURCE_ID, SOURCE_DESC, " + "DISP_SEQ) values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].SOURCE_ID);
				pstmt.setString(2, structList[i].SOURCE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRSource()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRAccidentType(IrAccidentTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRAccidentType() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRAccidentType(structList, false);
//				try {
//					_setConfigIRAccidentType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRAccidentType() END");
		return count;
	} // end setConfigIRAccidentType()

	/**
	 * Re-configure the IR accident type in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR accident type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRAccidentType(IrAccidentTypeStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_ACCIDENT_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_ACCIDENT_TYPE (ACC_TYPE_ID, ACC_TYPE_DESC, " + "DISP_SEQ) values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].ACC_TYPE_ID);
				pstmt.setString(2, structList[i].ACC_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRAccidentType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRRoadState(IrRoadStateStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRRoadState() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRRoadState(structList, false);
//				try {
//					_setConfigIRRoadState(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRRoadState() END");
		return count;
	} // end setConfigIRRoadState()

	/**
	 * Re-configure the IR road state in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR road state
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRRoadState(IrRoadStateStruct[] structList, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_ROAD_STATE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_ROAD_STATE (ROAD_STATE_ID, ROAD_STATE_DESC, DISP_SEQ) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].ROAD_STATE_ID);
				pstmt.setString(2, structList[i].ROAD_STATE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRRoadState()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRTowingType(IrTowingTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRTowingType() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRTowingType(structList, false);
//				try {
//					_setConfigIRTowingType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRTowingType() END");
		return count;
	} // end setConfigIRTowingType()

	/**
	 * Re-configure the IR towing type in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR towing type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRTowingType(IrTowingTypeStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_TOWING_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_TOWING_TYPE (TOWING_TYPE_ID, TOWING_TYPE_DESC, DISP_SEQ) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].TOWING_TYPE_ID);
				pstmt.setString(2, structList[i].TOWING_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRTowingType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRDangerType(IrDangerTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRDangerType() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRDangerType(structList, false);
//				try {
//					_setConfigIRDangerType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRDangerType() END");
		return count;
	} // end setConfigIRDangerType()

	/**
	 * Re-config the IR danger type in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR danger type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRDangerType(IrDangerTypeStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_DANGER_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_DANGER_TYPE (DANGER_TYPE_ID, DANGER_TYPE_DESC, DISP_SEQ) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].DANGER_TYPE_ID);
				pstmt.setString(2, structList[i].DANGER_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRDangerType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRPartnerType(IrPartnerTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRPartnerType() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRPartnerType(structList, false);
//				try {
//					_setConfigIRPartnerType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRPartnerType() START");
		return count;
	} // end setConfigIRPartnerType()

	/**
	 * Re-config the IR partner type in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR partner type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRPartnerType(IrPartnerTypeStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_PARTNER_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_PARTNER_TYPE (PARTNER_TYPE_ID, PARTNER_TYPE_DESC, DISP_SEQ) "
					+ " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].PARTNER_TYPE_ID);
				pstmt.setString(2, structList[i].PARTNER_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRPartnerType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRRdwkType(IrRdwkTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRRdwkType() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRRdwkType(structList, false);
//				try {
//					_setConfigIRRdwkType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRRdwkType() END");
		return count;
	} // end setConfigIRRdwkType()

	/**
	 * Re-config the IR road work type in the DB as specified in parameter
	 * 
	 * @param strcutList   the list of the IR road work type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRRdwkType(IrRdwkTypeStruct[] structList, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_RDWK_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_RDWK_TYPE (RDWK_TYPE_ID, RDWK_TYPE_DESC, DISP_SEQ) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].RDWK_TYPE_ID);
				pstmt.setString(2, structList[i].RDWK_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
				DB_Connection.commit(conn);

			}
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRRdwkType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRTPClearance(IrTpClearanceStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRTPClearance() START");

		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.IR_TP_CLEARANCE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_TP_CLEARANCE (TP_CLEARANCE_ID, TP_CLEARANCE_DESC) " + " values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].TP_CLEARANCE_ID);
				pstmt.setString(2, structList[i].TP_CLEARANCE_DESC);
				// structList[i].DISP_SEQ unused - no field in database
				insertCount += pstmt.executeUpdate();
			}
			log.debug("DB_IR.setConfigIRTPClearance() END");
			DB_Connection.commit(conn);

		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return (deleteCount + insertCount);
	} // end setConfigIRTPClearance()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRObstacleType(IrObstacleTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRObstacleType() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRObstacleType(structList, false);
//				try {
//					_setConfigIRObstacleType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRObstacleType() END");
		return count;
	} // end setConfigIRObstacleType()

	/**
	 * Re-config the IR obstacle type in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR obstacle type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRObstacleType(IrObstacleTypeStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_OBSTACLE_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_OBSTACLE_TYPE (OBSTACLE_TYPE_ID, OBSTACLE_TYPE_DESC, DISP_SEQ) "
					+ " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].OBSTACLE_TYPE_ID);
				pstmt.setString(2, structList[i].OBSTACLE_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRObstacleType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRTrafficState(IrTrafficStateStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRTrafficState() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRTrafficState(structList, false);
//				try {
//					_setConfigIRTrafficState(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRTrafficState() END");
		return count;
	} // end setConfigIRTrafficState()

	/**
	 * Re-cofigure the IR traffic state in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR traffic state
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRTrafficState(IrTrafficStateStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_TRAFFIC_STATE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_TRAFFIC_STATE (TRAFFIC_STATE_ID, TRAFFIC_STATE_DESC, DISP_SEQ) "
					+ " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].TRAFFIC_STATE_ID);
				pstmt.setString(2, structList[i].TRAFFIC_STATE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRTrafficState()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRBrkdnType(IrBrkdnTypeStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRBrkdnType() START");

		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRBrkdnType(structList, false);
//				try {
//					_setConfigIRBrkdnType(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_IR.setConfigIRBrkdnType() END");
		return count;
	} // end setConfigIRBrkdnType()

	/**
	 * Re-configure the IR break down type in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR break down type
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRBrkdnType(IrBrkdnTypeStruct[] structList, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_BREAKDOWN_TYPE";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_BREAKDOWN_TYPE (BREAKDOWN_TYPE_ID, BREAKDOWN_TYPE_DESC, DISP_SEQ) "
					+ " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].BREAKDOWN_TYPE_ID);
				pstmt.setString(2, structList[i].BREAKDOWN_TYPE_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRBrkdnType()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRVisibility(IrVisibilityStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRVisibility() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRVisibility(structList, false);
//				try {
//					_setConfigIRVisibility(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_IR.setConfigIRVisibility() END");
		return count;
	} // end setConfigIRVisibility()

	/**
	 * Re-configure the IR visibility in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR visibility
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRVisibility(IrVisibilityStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_VISIBILITY";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_VISIBILITY (VISIBILITY_ID, VISIBILITY_DESC, DISP_SEQ) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].VISIBILITY_ID);
				pstmt.setString(2, structList[i].VISIBILITY_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRVisibility()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIROpinion(IrOpinionStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIROpinion() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIROpinion(structList, false);
//				try {
//					_setConfigIROpinion(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_IR.setConfigIROpinion() END");
		return count;
	} // end setConfigIROpinion()

	/**
	 * Re-configure the IR opiniion in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR opinion
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIROpinion(IrOpinionStruct[] structList, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_OPINION";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_OPINION (OPINION_ID, OPINION_DESC, DISP_SEQ) " + " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].OPINION_ID);
				pstmt.setString(2, structList[i].OPINION_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIROpinion()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRWeatherEvent(IrWeatherEventStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRWeatherEvent() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRWeatherEvent(structList, false);
//				try {
//					_setConfigIRWeatherEvent(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_IR.setConfigIRWeatherEvent() END");
		return count;
	} // end setConfigIRWeatherEvent()

	/**
	 * Re-configure the IR weather event in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR weather event
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRWeatherEvent(IrWeatherEventStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_WEATHER_EVENT";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_WEATHER_EVENT (WEATHER_EVENT_ID, WEATHER_EVENT_DESC, DISP_SEQ) "
					+ " values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].WEATHER_EVENT_ID);
				pstmt.setString(2, structList[i].WEATHER_EVENT_DESC);
				pstmt.setShort(3, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRWeatherEvent()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRWeatherDetail(IrWeatherDetailStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRWeatherDetail() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRWeatherDetail(structList, false);
//				try {
//					_setConfigIRWeatherDetail(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_IR.setConfigIRWeatherDetail() END");
		return count;
	} // end setConfigIRWeatherDetail()

	/**
	 * Re-configure the IR weather detail in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR weather detail
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRWeatherDetail(IrWeatherDetailStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_WEATHER_DETAIL";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_WEATHER_DETAIL (WEATHER_DETAIL_ID, "
					+ "WEATHER_EVENT_ID, WEATHER_DETAIL_DESC, DISP_SEQ) " + " values (?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].WEATHER_DETAIL_ID);
				pstmt.setShort(2, structList[i].WEATHER_EVENT_ID);
				pstmt.setString(3, structList[i].WEATHER_DETAIL_DESC);
				pstmt.setShort(4, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRWeatherDetail()

	/**
	 * Removes the database table and refreshes with a new list.
	 * 
	 * @param structList An array of data items to be added
	 * @return Total number of rows deleted and newly added
	 * @throws SQLException
	 */
	public static int setConfigIRVehCate(IrVehCateStruct[] structList) throws SQLException {
		log.debug("DB_IR.setConfigIRVehCate() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRVehCate(structList, false);
//				try {
//					_setConfigIRVehCate(structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_IR.setConfigIRVehCate() END");
		return count;
	} // end setConfigIRVehCate()

	/**
	 * Re-cinfigure the IR vehicle category in the DB as specified in parameter
	 * 
	 * @param structList   the list of the IR vehicle category
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	private static int _setConfigIRVehCate(IrVehCateStruct[] structList, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_VEH_CAT";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_VEH_CAT (VEH_CAT_ID, VEH_CAT_DESC, " + "TOW_FLAG, DISP_SEQ)"
					+ " values (?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setShort(1, structList[i].VEH_CATE_ID);
				pstmt.setString(2, structList[i].VEH_CATE_DESC);
				pstmt.setShort(3, structList[i].TOW_FLAG);
				pstmt.setShort(4, structList[i].DISP_SEQ);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _setConfigIRVehCate()

	public static IrRoadStateStruct[] getConfigIRRoadState() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrRoadStateStruct> vtr = new LinkedList<IrRoadStateStruct>();
		IrRoadStateStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRRoadState() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select ROAD_STATE_ID, ROAD_STATE_DESC, DISP_SEQ from DBO.IR_ROAD_STATE where DISP_SEQ >=0 order by DISP_SEQ"; // ver
																																				// 6.24
																																				// "where
																																				// DISP_SEQ
																																				// >=0"
																																				// added";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short id, seq;
			String desc;
			while (rs.next()) {
				id = rs.getShort("ROAD_STATE_ID");
				desc = GlobalVars.ChangeNull(rs.getString("ROAD_STATE_DESC"));
				seq = rs.getShort("DISP_SEQ");
				IrRoadStateStruct struct = new IrRoadStateStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrRoadStateStruct[0]);
			} else {
				returnStruct = new IrRoadStateStruct[0];
			}
			log.debug("DB_IR.getConfigIRRoadState() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigIRRoadState

	// added for KPE, Sep. 06, 2005, Chen Gang
	public static int setConfigIRPlantFailure(IrPlantFailureStruct[] seq) throws SQLException {
		log.debug("DB_IR.setConfigIRPlantFailure() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setConfigIRPlantFailure(seq, false);
//				try {
//					_setConfigIRPlantFailure(seq, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_IR.setConfigIRPlantFailure() END");
		return count;
	}

	private static int _setConfigIRPlantFailure(IrPlantFailureStruct[] seq, boolean isFallbackDB) throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);
			delete = "delete from DBO.IR_Plant_Failure_Type";
			pstmt = conn.prepareStatement(delete);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.IR_Plant_Failure_Type (FAILURE_TYPE_ID, FAILURE_TYPE_DESC) values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < seq.length; i++) {
				pstmt.setShort(1, seq[i].Failure_TYPE_ID);
				pstmt.setString(2, seq[i].TYPE_DESC);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	}

	public static IrPlantFailureStruct[] getConfigIRPlantFailure() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrPlantFailureStruct> vtr = new LinkedList<IrPlantFailureStruct>();
		IrPlantFailureStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRPlantFailure() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select FAILURE_TYPE_ID, FAILURE_TYPE_DESC from DBO.IR_Plant_Failure_Type";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				IrPlantFailureStruct struct = new IrPlantFailureStruct();
				struct.Failure_TYPE_ID = rs.getShort("FAILURE_TYPE_ID");
				struct.TYPE_DESC = GlobalVars.ChangeNull(rs.getString("FAILURE_TYPE_DESC"));
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrPlantFailureStruct[0]);
			} else {
				returnStruct = new IrPlantFailureStruct[0];
			}
			log.debug("DB_IR.getConfigIRPlantFailure() END");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static IrMiscSituationStruct[] getConfigIRMiscSituation() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IrMiscSituationStruct> vtr = new LinkedList<IrMiscSituationStruct>();
		IrMiscSituationStruct[] returnStruct = null;

		log.debug("DB_IR.getConfigIRMiscSituation() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select MISC_TYPE_ID, MISC_TYPE_DESC, DISP_SEQ from DBO.IR_MISC_TYPE";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				short id = rs.getShort("MISC_TYPE_ID");
				String desc = GlobalVars.ChangeNull(rs.getString("MISC_TYPE_DESC"));
				short seq = rs.getShort("DISP_SEQ");
				IrMiscSituationStruct struct = new IrMiscSituationStruct(id, desc, seq);
				vtr.add(struct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new IrMiscSituationStruct[0]);
			} else {
				returnStruct = new IrMiscSituationStruct[0];
			}
			log.debug("DB_IR.getConfigIRMiscSituation() END");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

}
