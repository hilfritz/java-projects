package itransport.tpeg.db;

import itransport.tpeg.dataobject.TpegCoordinates;
import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.dataobject.TpegRoadworkDO;
import itransport.tpeg.dataobject.TpegTechAlarmDO;
import itransport.tpeg.dataobject.TpegTrafficSpeedDO;
import itransport.tpeg.dataobject.TpegTravelTimeDO;
import itransport.tpeg.dataobject.TpegUserDO;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

public class TpegDAO {
	private static final Logger	log	= Logger.getLogger(TpegDAO.class);

	/**
	 * Set last connection failure date for TPEG User if the date have not been
	 * set before.
	 * 
	 * @param userId
	 */
	public static void setTpegUserLastConnFailure(int userId) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TpegDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TPEG_USER SET LAST_CONN_FAILURE = NOW() WHERE USER_ID = ? AND LAST_CONN_FAILURE IS NULL");
			psmt.setInt(1, userId);
			psmt.executeUpdate();
		} catch (Exception ex) {
			log.error("Error in setTpegUserLastConnFailure: userId=" + userId, ex);
		} finally {
			TpegDB.freeDBResources(conn, psmt, null);
		}
	}

	/**
	 * Clear last connection failure date for TPEG User
	 * 
	 * @param userId
	 * @param object
	 */
	public static void clearTpegUserLastConnFailure(int userId) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TpegDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TPEG_USER SET LAST_CONN_FAILURE = ? WHERE USER_ID = ?");
			psmt.setTimestamp(1, null);
			psmt.setInt(2, userId);

			psmt.executeUpdate();
		} catch (Exception ex) {
			log.error("Error in clearTpegUserLastConnFailure: userId=" + userId, ex);
		} finally {
			TpegDB.freeDBResources(conn, psmt, null);
		}

	}

	/**
	 * Set last login date for TPEG User
	 * 
	 * @param date
	 */
	private static void setTpegUserLastLogin(int userId, Date date) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TpegDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TPEG_USER SET LAST_LOGIN = ? WHERE USER_ID = ?");
			psmt.setTimestamp(1, date == null ? null : new Timestamp(date.getTime()));
			psmt.setInt(2, userId);

			psmt.executeUpdate();
		} catch (Exception ex) {
			log.error("Error in setTpegUserLastLogin: userId=" + userId + ",date=" + date, ex);
		} finally {
			TpegDB.freeDBResources(conn, psmt, null);
		}

	}

	/**
	 * Login for TPEG user
	 * 
	 * @param username
	 * @param password
	 * @param userIp
	 * @return
	 */
	public static TpegUserDO tpegUserLogin(String username, String password, String userIp) {
		TpegUserDO userAccount = null;
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TpegDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT USER_ID, USER_NAME, USER_IP, PORT_NO, IS_ACTIVE, LAST_LOGIN, TRIGGER_TPEG_PUSH, LAST_CONN_FAILURE"
											+ " FROM TPEG_USER WHERE USER_NAME = ? AND PASSWORD = ? AND USER_IP = ?");
			psmt.setString(1, username);
			psmt.setString(2, password);
			psmt.setString(3, userIp);
			rs = psmt.executeQuery();

			if (rs.next()) {
				userAccount = new TpegUserDO();
				userAccount.setUserId(rs.getInt("USER_ID"));
				userAccount.setUserName(rs.getString("USER_NAME"));
				userAccount.setIpAddress(rs.getString("USER_IP"));
				userAccount.setPortNo(rs.getInt("PORT_NO"));
				userAccount.setActive(rs.getBoolean("IS_ACTIVE"));
				userAccount.setLastLogin(rs.getTimestamp("LAST_LOGIN"));
				userAccount.setLastConnFailure(rs.getTimestamp("LAST_CONN_FAILURE"));
				userAccount.setTriggerTpegPush(rs.getBoolean("TRIGGER_TPEG_PUSH"));

				// If account is active,
				// set login date and clear the connection failure date
				if (userAccount.isActive()) {
					setTpegUserLastLogin(userAccount.getUserId(), new Date());
					clearTpegUserLastConnFailure(userAccount.getUserId());
				}
			}
		} catch (Exception ex) {
			log.error("Error in tpegUserLogin: username=" + username + ",password=" + password + ",userIp=" + userIp,
					ex);
			userAccount = null;
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return userAccount;
	}

	/**
	 * Get the subscribed services for the user
	 * 
	 * @param userId
	 * @return
	 */
	public static List<String> getUserSubscribedServices(int userId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		List<String> services = new ArrayList<String>();
		try {
			conn = TpegDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT TPEG_TYPE FROM TPEG_USER_CONFIG WHERE USER_ID = ?");
			psmt.setInt(1, userId);

			rs = psmt.executeQuery();

			while (rs.next()) {
				services.add(rs.getString("TPEG_TYPE"));
			}
		} catch (Exception e) {
			log.error("Error occurs in getUserSubscribedServices: userId=" + userId, e);
			services.clear();
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return services;
	}

	/**
	 * Check whether is user allowed to download the specified TPEG type
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @param tpegType
	 * @return
	 */
	public static boolean isAllowedToDownload(String ipAddr, String username, String password, String tpegType) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			TpegUserDO user = tpegUserLogin(username, password, ipAddr);

			if (user != null && user.isActive()) {

				conn = TpegDB.getDBConnection();

				stmt = conn.prepareStatement("SELECT TPEG_TYPE FROM TPEG_USER_CONFIG"
												+ " WHERE USER_ID = ? AND TPEG_TYPE = ?;");
				stmt.setInt(1, user.getUserId());
				stmt.setString(2, tpegType);
				rs = stmt.executeQuery();

				// User is subscribed to TPEG type
				if (rs.next()) {
					return true;
				}
			}
		} catch (Exception ex) {
			log.error("Error occurs in isAllowedToDownload: ipAddr=" + ipAddr + ", username=" + username
						+ ", password=" + password + ", tpegType=" + tpegType, ex);
		} finally {
			TpegDB.freeDBResources(conn, stmt, rs);
		}

		// User not allowed to download TPEG type
		return false;
	}

	/**
	 * Check whether is user allowed to trigger TPEG Push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean isAllowedToTriggerTpegPush(String ipAddr, String username, String password) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = TpegDB.getDBConnection();

			stmt = conn.prepareStatement("SELECT USER_ID FROM TPEG_USER"
											+ " WHERE USER_IP = ? AND USER_NAME = ? AND PASSWORD = ? AND TRIGGER_TPEG_PUSH = 1");
			stmt.setString(1, ipAddr);
			stmt.setString(2, username);
			stmt.setString(3, password);
			rs = stmt.executeQuery();

			// Condition is fulfilled to trigger TPEG Push
			if (rs.next()) {
				return true;
			}

		} catch (Exception ex) {
			log.error("Error occurs in isAllowedToTriggerTpegPush: ipAddr=" + ipAddr + ", username=" + username
						+ ", password=" + password, ex);
		} finally {
			TpegDB.freeDBResources(conn, stmt, rs);
		}

		// User not allowed to trigger TPEG Push
		return false;
	}

	/**
	 * Get active subscribed users for the tpegType
	 * 
	 * @param tpegType
	 * @return
	 */
	public static List<TpegUserDO> getActiveSubscribedUsersForTpegType(String tpegType) {
		List<TpegUserDO> users = new ArrayList<TpegUserDO>();
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TpegDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT U.USER_ID, U.USER_NAME, U.USER_IP, U.PORT_NO, U.LAST_CONN_FAILURE"
											+ " FROM TPEG_USER U, TPEG_USER_CONFIG C"
											+ " WHERE U.USER_ID = C.USER_ID AND U.IS_ACTIVE = 1 AND U.LAST_LOGIN IS NOT NULL AND TPEG_TYPE = ?");
			psmt.setString(1, tpegType);
			rs = psmt.executeQuery();

			while (rs.next()) {
				// Only process active user
				if (TpegUtil.isUserStillActive(rs.getTimestamp("LAST_CONN_FAILURE"))) {
					TpegUserDO user = new TpegUserDO();
					user.setUserId(rs.getInt("USER_ID"));
					user.setUserName(rs.getString("USER_NAME"));
					user.setIpAddress(rs.getString("USER_IP"));
					user.setPortNo(rs.getInt("PORT_NO"));

					users.add(user);
				}
			}
		} catch (Exception e) {
			log.error("Error occurs in getActiveSubscribedUsersForTpegType: tpegType=" + tpegType);
			users.clear();
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return users;
	}

	/**
	 * Get TPEG IR Mapping based on IR Type and Sub Type.<br>
	 * Return null if cannot find.
	 * 
	 * @param irType
	 * @param irSubType
	 * @return
	 */
	public static TpegIrTypeMapping retrieveIrTypeMapping(int irType, int irSubType) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		TpegIrTypeMapping result = null;

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the mapping
			psmt = conn.prepareStatement("SELECT IR_TYPE, IR_SUB_TYPE, ACC_TAG, OBS_TAG, VIS_TAG, CON_TAG, NET_CON_TAG, NET_PER_TAG, WEA_TAG"
											+ " FROM TPEG_IR_MAPPING WHERE IR_TYPE = ? AND IR_SUB_TYPE = ?");
			psmt.setInt(1, irType);
			psmt.setInt(2, irSubType);
			rs = psmt.executeQuery();

			if (rs.next()) {
				result = new TpegIrTypeMapping();
				result.setIrType(rs.getInt("IR_TYPE"));
				result.setIrSubType(rs.getInt("IR_SUB_TYPE"));
				result.setAccidentTag(rs.getBoolean("ACC_TAG"));
				result.setObstructionTag(rs.getBoolean("OBS_TAG"));
				result.setVisibilityTag(rs.getBoolean("VIS_TAG"));
				result.setRoadConditionTag(rs.getBoolean("CON_TAG"));
				result.setNetworkConditionTag(rs.getBoolean("NET_CON_TAG"));
				result.setNetworkPerformanceTag(rs.getBoolean("NET_PER_TAG"));
				result.setWeatherTag(rs.getBoolean("WEA_TAG"));
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveIrTypeMapping!", e);
			result = null;
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return result;
	}

	/**
	 * Retrieve list of Incident from database
	 * 
	 * @return
	 */
	public static List<TpegIncidentDO> retrieveIncidents() {
		Connection conn = null;
		ResultSet rs = null;
		List<TpegIncidentDO> results = new ArrayList<TpegIncidentDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of incidents
			rs = conn.createStatement()
						.executeQuery("SELECT IR_ID, TYPE, START_DATE, END_DATE, DIR, TYPE_DETAIL, DN_LINK_ID, UP_LINK_ID, LOC_TYPE, LANE_BLOCKAGE, NB_OF_VEH, MSG, ROADNAME, TPEG_VERSION FROM INCIDENT");

			while (rs.next()) {
				TpegIncidentDO incident = new TpegIncidentDO();
				incident.setIrId(rs.getInt("IR_ID"));
				incident.setType(rs.getInt("TYPE"));
				incident.setStartDate(rs.getTimestamp("START_DATE"));
				incident.setEndDate(rs.getTimestamp("END_DATE"));
				incident.setDirection(rs.getInt("DIR"));
				incident.setSubType(rs.getInt("TYPE_DETAIL"));
				incident.setStartLinkId(rs.getInt("DN_LINK_ID"));
				incident.setEndLinkId(rs.getInt("UP_LINK_ID"));
				incident.setLocType(rs.getInt("LOC_TYPE"));
				incident.setLaneBlockage(rs.getString("LANE_BLOCKAGE"));
				incident.setNumOfVeh(rs.getInt("NB_OF_VEH"));
				incident.setMessage(rs.getString("MSG"));
				incident.setRoadName(rs.getString("ROADNAME"));
				incident.setTpegVersion(rs.getInt("TPEG_VERSION"));

				results.add(incident);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveIncidents!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Retrieve list of Technical Alarms from database
	 * 
	 * @return
	 */
	public static List<TpegTechAlarmDO> retrieveTechnicalAlarms() {
		Connection conn = null;
		ResultSet rs = null;
		List<TpegTechAlarmDO> results = new ArrayList<TpegTechAlarmDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of technical alarms
			rs = conn.createStatement()
						.executeQuery("SELECT ALARM_ID, NODE_ID, JUNCTION_NAME, START_TIME, END_TIME, TYPE, MSG, TPEG_VERSION FROM TECHNICAL_ALARM");

			while (rs.next()) {
				TpegTechAlarmDO alarm = new TpegTechAlarmDO();
				alarm.setAlarmId(rs.getString("ALARM_ID"));
				alarm.setNodeId(rs.getInt("NODE_ID"));
				alarm.setJunctionName(rs.getString("JUNCTION_NAME"));
				alarm.setStartTime(rs.getTimestamp("START_TIME"));
				alarm.setEndTime(rs.getTimestamp("END_TIME"));
				alarm.setType(rs.getInt("TYPE"));
				alarm.setMessage(rs.getString("MSG"));
				alarm.setTpegVersion(rs.getInt("TPEG_VERSION"));

				results.add(alarm);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveTechnicalAlarms!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Retrieve list of Traffic Speed from database that are heavy traffic.<br>
	 * Expressway: LINK_TYPE=0 and SPEED <40km/h<br>
	 * Arterial Road: LINK_TYPE=1,3 and SPEED <20km/h<br>
	 * 
	 * @return
	 */
	public static List<TpegTrafficSpeedDO> retrieveTrafficSpeed() {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		List<TpegTrafficSpeedDO> results = new ArrayList<TpegTrafficSpeedDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of Traffic Speed
			psmt = conn.prepareStatement("SELECT LINK_ID, SPEED, LINK_TYPE, DATE_TIME FROM TRAFFIC_DATA"
											+ " WHERE ((LINK_TYPE = 0 AND SPEED BETWEEN 0 AND ?) OR (LINK_TYPE IN (1,3) AND SPEED BETWEEN 0 AND ?)) AND"
											+ " ((DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3) AND LINK_TYPE = 3) OR"
											+ " (DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3) AND LINK_TYPE != 3))");
			psmt.setInt(1, TpegPushConfigs.getHeavyTrafficEwayThreshold());
			psmt.setInt(2, TpegPushConfigs.getHeavyTrafficArterialThreshold());
			rs = psmt.executeQuery();

			while (rs.next()) {
				TpegTrafficSpeedDO trafficSpeed = new TpegTrafficSpeedDO();
				trafficSpeed.setLinkId(rs.getInt("LINK_ID"));
				trafficSpeed.setSpeed(rs.getInt("SPEED"));
				trafficSpeed.setType(rs.getInt("LINK_TYPE"));
				trafficSpeed.setLastUpdate(rs.getTimestamp("DATE_TIME"));

				results.add(trafficSpeed);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveTrafficSpeed!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return results;
	}

	/**
	 * Retrieve list of Travel Time from database.<br>
	 * 
	 * @return
	 */
	public static List<TpegTravelTimeDO> retrieveTravelTime() {
		Connection conn = null;
		ResultSet rs = null;
		List<TpegTravelTimeDO> results = new ArrayList<TpegTravelTimeDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of Travel Time
			rs = conn.createStatement()
						.executeQuery("SELECT START_LINK_ID, END_LINK_ID, STARTPT, ENDPT, TRAVEL_TIME FROM TRAVEL_TIME WHERE TRAVEL_TIME >= 0");

			while (rs.next()) {
				TpegTravelTimeDO travelTime = new TpegTravelTimeDO();
				travelTime.setStartLinkId(rs.getInt("START_LINK_ID"));
				travelTime.setEndLinkId(rs.getInt("END_LINK_ID"));
				travelTime.setStartName(rs.getString("STARTPT"));
				travelTime.setEndName(rs.getString("ENDPT"));
				travelTime.setTravelTime(rs.getInt("TRAVEL_TIME"));
				travelTime.setType(TpegConstants.TRAVEL_TIME_TYPE);

				results.add(travelTime);
			}
			rs.close();

		} catch (Exception e) {
			log.error("Error occurs in retrieveTravelTime!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, null, rs);
		}

		return results;
	}
	
	/**
	 * Retrieve list of EA Travel Time from database.<br>
	 * 
	 * @return
	 */
	public static List<TpegTravelTimeDO> retrieveEATravelTime() {
		Connection conn = null;
		ResultSet rs = null;
		List<TpegTravelTimeDO> results = new ArrayList<TpegTravelTimeDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of EA Travel Time
			rs = conn.createStatement()
						.executeQuery("SELECT ORIGIN, DESTINATION, TRAVEL_TIME, START_LINK_ID, END_LINK_ID FROM TRAVEL_TIME_EA"
										+ " WHERE TRAVEL_TIME >= 0");

			while (rs.next()) {
				TpegTravelTimeDO travelTime = new TpegTravelTimeDO();
				travelTime.setStartLinkId(rs.getInt("START_LINK_ID"));
				travelTime.setEndLinkId(rs.getInt("END_LINK_ID"));
				travelTime.setStartName(rs.getString("ORIGIN"));
				travelTime.setEndName(rs.getString("DESTINATION"));
				travelTime.setTravelTime(rs.getInt("TRAVEL_TIME"));
				travelTime.setType(TpegConstants.EA_TRAVEL_TIME_TYPE);

				results.add(travelTime);
			}

		} catch (Exception e) {
			log.error("Error occurs in retrieveTravelTime!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Return the next available message id from database
	 * 
	 * @return
	 */
	public static int getNextMessageId() {
		Connection conn = null;
		Statement lockstmt = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			conn = TpegDB.getDBConnection();
			lockstmt = conn.createStatement();

			// If able to lock the table
			if (TpegDB.lockTable(lockstmt, "TPEG_MESSAGE_ID")) {
				stmt = conn.createStatement();
				stmt.executeUpdate("UPDATE TPEG_MESSAGE_ID SET MESSAGE_ID = MESSAGE_ID + 1");
				rs = stmt.executeQuery("SELECT MESSAGE_ID FROM TPEG_MESSAGE_ID");

				if (rs.next()) {
					return rs.getInt("MESSAGE_ID");
				}
			} else {
				throw new SQLException("Failed to lock table for TPEG_MESSAGE_ID!");
			}
		} catch (Exception e) {
			log.error("Error occurs in getNextMessageId!", e);
		} finally {
			TpegDB.unlockTable(lockstmt);
			TpegDB.freeDBStatement(lockstmt);
			TpegDB.freeDBResources(conn, stmt, rs);
		}

		// Return -1 if failed
		return -1;
	}

	/**
	 * Retrieve list of Roadworks from database
	 * 
	 * @return
	 */
	public static List<TpegRoadworkDO> retrieveRoadworks() {
		Connection conn = null;
		ResultSet rs = null;
		List<TpegRoadworkDO> results = new ArrayList<TpegRoadworkDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of roadworks
			rs = conn.createStatement().executeQuery("SELECT ID, ROAD_NAME, START_DATE, END_DATE FROM ROAD_OPENING");

			while (rs.next()) {
				TpegRoadworkDO roadwork = new TpegRoadworkDO();
				roadwork.setId(rs.getString("ID"));
				roadwork.setRoadName(rs.getString("ROAD_NAME"));
				roadwork.setStartDate(rs.getTimestamp("START_DATE"));
				roadwork.setEndDate(rs.getTimestamp("END_DATE"));

				results.add(roadwork);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveRoadworks!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Retrieve list of Planned Roadworks from database
	 * 
	 * @return
	 */
	public static List<TpegRoadworkDO> retrievePlannedRoadworks() {
		Connection conn = null;
		ResultSet rs = null;
		List<TpegRoadworkDO> results = new ArrayList<TpegRoadworkDO>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the list of planned roadworks
			rs = conn.createStatement()
						.executeQuery("SELECT ID, ROAD_NAME, START_DATE, END_DATE FROM PLANNED_ROAD_OPENING");

			while (rs.next()) {
				TpegRoadworkDO roadwork = new TpegRoadworkDO();
				roadwork.setId(rs.getString("ID"));
				roadwork.setRoadName(rs.getString("ROAD_NAME"));
				roadwork.setStartDate(rs.getTimestamp("START_DATE"));
				roadwork.setEndDate(rs.getTimestamp("END_DATE"));

				results.add(roadwork);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrievePlannedRoadworks!", e);
			results.clear();
		} finally {
			TpegDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Return TPEG coordinates by Node ID.<br>
	 * Return null if cannot find
	 * 
	 * @param nodeId
	 * @return
	 */
	public static TpegCoordinates retrieveCoordinatesByNodeId(int nodeId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		TpegCoordinates coordinate = null;

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the TPEG coordinates
			psmt = conn.prepareStatement("SELECT LATITUDE, LONGITUDE FROM TPEG_NODE WHERE NODE_ID = ?");
			psmt.setInt(1, nodeId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				coordinate = new TpegCoordinates();
				coordinate.setLatitude(rs.getString("LATITUDE"));
				coordinate.setLongitude(rs.getString("LONGITUDE"));
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveCoordinatesByNodeId!", e);
			coordinate = null;
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return coordinate;
	}

	/**
	 * Return a pair TPEG coordinates by Link ID.<br>
	 * Return empty list if cannot find
	 * 
	 * @param nodeId
	 * @return
	 */
	public static List<TpegCoordinates> retrieveCoordinatesByLinkId(int linkId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		List<TpegCoordinates> coordinates = new ArrayList<TpegCoordinates>();

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the TPEG coordinates
			psmt = conn.prepareStatement("SELECT LINK.NAME, START.LATITUDE AS START_LAT, START.LONGITUDE AS START_LON, END.LATITUDE AS END_LAT, END.LONGITUDE AS END_LON FROM TPEG_LINK LINK, TPEG_NODE START, TPEG_NODE END"
											+ " WHERE LINK.START_NODE_ID = START.NODE_ID AND LINK.END_NODE_ID = END.NODE_ID AND LINK.LINK_ID = ?");
			psmt.setInt(1, linkId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				TpegCoordinates startCoordinate = new TpegCoordinates();
				startCoordinate.setLatitude(rs.getString("START_LAT"));
				startCoordinate.setLongitude(rs.getString("START_LON"));
				startCoordinate.setName(rs.getString("NAME"));
				coordinates.add(startCoordinate);

				TpegCoordinates endCoordinate = new TpegCoordinates();
				endCoordinate.setLatitude(rs.getString("END_LAT"));
				endCoordinate.setLongitude(rs.getString("END_LON"));
				endCoordinate.setName(rs.getString("NAME"));
				coordinates.add(endCoordinate);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveCoordinatesByLinkId!", e);
			coordinates.clear();
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return coordinates;
	}

	/**
	 * Return the direction value for TPEG.<br>
	 * Return null if cannot find.
	 * 
	 * @param expresswayName
	 * @param direction
	 * @return
	 */
	public static String retrieveTpegDirectionValueByExpresswayDir(String expresswayName, int direction) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TpegDB.getDBConnection();

			// Query the database for the value for direction
			psmt = conn.prepareStatement("SELECT VALUE FROM TPEG_DIR WHERE EWAY_NAME = ? AND DIRECTION = ?");
			psmt.setString(1, expresswayName);
			psmt.setInt(2, direction);
			rs = psmt.executeQuery();

			if (rs.next()) {
				return rs.getString("VALUE");
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveTpegDirectionValueByExpresswayDir!", e);
		} finally {
			TpegDB.freeDBResources(conn, psmt, rs);
		}

		return null;
	}
}
