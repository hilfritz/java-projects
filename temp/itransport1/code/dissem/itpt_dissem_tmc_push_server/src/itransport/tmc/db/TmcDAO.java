package itransport.tmc.db;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcPgsDO;
import itransport.tmc.dataobject.TmcTechAlarmDO;
import itransport.tmc.dataobject.TmcTrafficSpeedStartEndPointDO;
import itransport.tmc.dataobject.TmcTravelTimeDO;
import itransport.tmc.dataobject.TmcUserDO;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

public class TmcDAO {
	private static final Logger	log	= Logger.getLogger(TmcDAO.class);

	/**
	 * Set last connection failure date for TMC User if the date have not been
	 * set before.
	 * 
	 * @param userId
	 */
	public static void setTmcUserLastConnFailure(int userId) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TMC_USER SET LAST_CONN_FAILURE = NOW() WHERE USER_ID = ? AND LAST_CONN_FAILURE IS NULL");
			psmt.setInt(1, userId);
			psmt.executeUpdate();
		} catch (Exception ex) {
			log.error("Error in setLastConnFailure: userId=" + userId, ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}
	}

	/**
	 * Clear last connection failure date for TMC User
	 * 
	 * @param userId
	 * @param object
	 */
	public static void clearTmcUserLastConnFailure(int userId) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TMC_USER SET LAST_CONN_FAILURE = ? WHERE USER_ID = ?");
			psmt.setTimestamp(1, null);
			psmt.setInt(2, userId);

			psmt.executeUpdate();
		} catch (Exception ex) {
			log.error("Error in setTmcUserLastConnFailure: userId=" + userId, ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}

	}

	/**
	 * Set last login date for TMC User
	 * 
	 * @param date
	 */
	private static void setTmcUserLastLogin(int userId, Date date) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TMC_USER SET LAST_LOGIN = ? WHERE USER_ID = ?");
			psmt.setTimestamp(1, date == null ? null : new Timestamp(date.getTime()));
			psmt.setInt(2, userId);

			psmt.executeUpdate();
		} catch (Exception ex) {
			log.error("Error in setTmcUserLastLogin: userId=" + userId + ",date=" + date, ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}

	}

	/**
	 * Login for TMC user
	 * 
	 * @param username
	 * @param password
	 * @param userIp
	 * @return
	 */
	public static TmcUserDO tmcUserLogin(String username, String password, String userIp) {
		TmcUserDO userAccount = null;
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT USER_ID, USER_NAME, USER_IP, PORT_NO, IS_ACTIVE, LAST_LOGIN, TRIGGER_TMC_PUSH, TRIGGER_LOCATION_TABLE_PUSH, LAST_CONN_FAILURE"
											+ " FROM TMC_USER WHERE USER_NAME = ? AND PASSWORD = ? AND USER_IP = ?");
			psmt.setString(1, username);
			psmt.setString(2, password);
			psmt.setString(3, userIp);
			rs = psmt.executeQuery();

			if (rs.next()) {
				userAccount = new TmcUserDO();
				userAccount.setUserId(rs.getInt("USER_ID"));
				userAccount.setUserName(rs.getString("USER_NAME"));
				userAccount.setIpAddress(rs.getString("USER_IP"));
				userAccount.setPortNo(rs.getInt("PORT_NO"));
				userAccount.setActive(rs.getBoolean("IS_ACTIVE"));
				userAccount.setLastLogin(rs.getTimestamp("LAST_LOGIN"));
				userAccount.setLastConnFailure(rs.getTimestamp("LAST_CONN_FAILURE"));
				userAccount.setTriggerTmcPush(rs.getBoolean("TRIGGER_TMC_PUSH"));
				userAccount.setTriggerLocationTablePush(rs.getBoolean("TRIGGER_LOCATION_TABLE_PUSH"));

				// If account is active,
				// set login date and clear the connection failure date
				if (userAccount.isActive()) {
					setTmcUserLastLogin(userAccount.getUserId(), new Date());
					clearTmcUserLastConnFailure(userAccount.getUserId());
				}
			}
		} catch (Exception ex) {
			log.error("Error in tmcUserLogin: username=" + username + ",password=" + password + ",userIp=" + userIp, ex);
			userAccount = null;
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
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
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT TMC_TYPE FROM TMC_USER_CONFIG WHERE USER_ID = ?");
			psmt.setInt(1, userId);

			rs = psmt.executeQuery();

			while (rs.next()) {
				services.add(rs.getString("TMC_TYPE"));
			}
		} catch (Exception e) {
			log.error("Error occurs in getUserSubscribedServices: userId=" + userId, e);
			services.clear();
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return services;
	}

	/**
	 * Check whether is user allowed to download the specified TMC type
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @param tmcType
	 * @return
	 */
	public static boolean isAllowedToDownload(String ipAddr, String username, String password, String tmcType) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			TmcUserDO user = tmcUserLogin(username, password, ipAddr);

			if (user != null && user.isActive()) {

				conn = TmcDB.getDBConnection();

				stmt = conn.prepareStatement("SELECT TMC_TYPE FROM TMC_USER_CONFIG"
												+ " WHERE USER_ID = ? AND TMC_TYPE = ?;");
				stmt.setInt(1, user.getUserId());
				stmt.setString(2, tmcType);
				rs = stmt.executeQuery();

				// User is subscribed to TMC type
				if (rs.next()) {
					return true;
				}
			}
		} catch (Exception ex) {
			log.error("Error occurs in isAllowedToDownload: ipAddr=" + ipAddr + ", username=" + username
						+ ", password=" + password + ", tmcType=" + tmcType, ex);
		} finally {
			TmcDB.freeDBResources(conn, stmt, rs);
		}

		// User not allowed to download TMC type
		return false;
	}

	/**
	 * Check whether is user allowed to trigger TMC Push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean isAllowedToTriggerTmcPush(String ipAddr, String username, String password) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = TmcDB.getDBConnection();

			stmt = conn.prepareStatement("SELECT USER_ID FROM TMC_USER"
											+ " WHERE USER_IP = ? AND USER_NAME = ? AND PASSWORD = ? AND TRIGGER_TMC_PUSH = 1");
			stmt.setString(1, ipAddr);
			stmt.setString(2, username);
			stmt.setString(3, password);
			rs = stmt.executeQuery();

			// Condition is fulfilled to trigger TMC Push
			if (rs.next()) {
				return true;
			}

		} catch (Exception ex) {
			log.error("Error occurs in isAllowedToTriggerTmcPush: ipAddr=" + ipAddr + ", username=" + username
						+ ", password=" + password, ex);
		} finally {
			TmcDB.freeDBResources(conn, stmt, rs);
		}

		// User not allowed to trigger TMC Push
		return false;
	}

	/**
	 * Check whether is user allowed to trigger Location Table Push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean isAllowedToTriggerLocationTablePush(String ipAddr, String username, String password) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = TmcDB.getDBConnection();

			stmt = conn.prepareStatement("SELECT USER_ID FROM TMC_USER"
											+ " WHERE USER_IP = ? AND USER_NAME = ? AND PASSWORD = ? AND TRIGGER_LOCATION_TABLE_PUSH = 1");
			stmt.setString(1, ipAddr);
			stmt.setString(2, username);
			stmt.setString(3, password);
			rs = stmt.executeQuery();

			// Condition is fulfilled to trigger Location Table Push
			if (rs.next()) {
				return true;
			}

		} catch (Exception ex) {
			log.error("Error occurs in isAllowedToTriggerLocationTablePush: ipAddr=" + ipAddr + ", username="
						+ username + ", password=" + password, ex);
		} finally {
			TmcDB.freeDBResources(conn, stmt, rs);
		}

		// User not allowed to trigger Location Table Push
		return false;
	}

	/**
	 * Get active subscribed users for the tmcType
	 * 
	 * @param tmcType
	 * @return
	 */
	public static List<TmcUserDO> getActiveSubscribedUsersForTmcType(String tmcType) {
		List<TmcUserDO> users = new ArrayList<TmcUserDO>();
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT U.USER_ID, U.USER_NAME, U.USER_IP, U.PORT_NO, U.LAST_CONN_FAILURE"
											+ " FROM TMC_USER U, TMC_USER_CONFIG C"
											+ " WHERE U.USER_ID = C.USER_ID AND U.IS_ACTIVE = 1 AND U.LAST_LOGIN IS NOT NULL AND TMC_TYPE = ?");
			psmt.setString(1, tmcType);
			rs = psmt.executeQuery();

			while (rs.next()) {
				// Only process active user
				if (TmcUtil.isUserStillActive(rs.getTimestamp("LAST_CONN_FAILURE"))) {
					TmcUserDO user = new TmcUserDO();
					user.setUserId(rs.getInt("USER_ID"));
					user.setUserName(rs.getString("USER_NAME"));
					user.setIpAddress(rs.getString("USER_IP"));
					user.setPortNo(rs.getInt("PORT_NO"));

					users.add(user);
				}
			}
		} catch (Exception e) {
			log.error("Error occurs in getSubscribedUsersForTmcType: tmcType=" + tmcType);
			users.clear();
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return users;
	}

	/**
	 * Get TMC Event Code and TMC Update Class and Cancellation based on IR Type
	 * and Sub Type.<br>
	 * Return null if cannot find.
	 * 
	 * @param irType
	 * @param irSubType
	 * @return
	 */
	public static TmcIrTypeMapping retrieveIrTypeMapping(int irType, int irSubType) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		TmcIrTypeMapping result = null;

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the mapping
			psmt = conn.prepareStatement("SELECT IR_TYPE, IR_SUB_TYPE, TMC_EVENT_CODE, TMC_UPDATE_CLASS, TMC_EVENT_CODE_CANCEL, TMC_UPDATE_CLASS_CANCEL"
											+ " FROM TMC_IR_MAPPING WHERE IR_TYPE = ? AND IR_SUB_TYPE = ?");
			psmt.setInt(1, irType);
			psmt.setInt(2, irSubType);
			rs = psmt.executeQuery();

			if (rs.next()) {
				result = new TmcIrTypeMapping();
				result.setIrType(rs.getInt("IR_TYPE"));
				result.setIrSubType(rs.getInt("IR_SUB_TYPE"));
				result.setTmcEventCode(rs.getInt("TMC_EVENT_CODE"));
				result.setTmcUpdateClass(rs.getInt("TMC_UPDATE_CLASS"));
				result.setTmcEventCodeCancel(rs.getInt("TMC_EVENT_CODE_CANCEL"));
				result.setTmcUpdateClassCancel(rs.getInt("TMC_UPDATE_CLASS_CANCEL"));
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveIrTypeMapping!", e);
			result = null;
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return result;
	}

	/**
	 * Retrieve list of Incident from database
	 * 
	 * @return
	 */
	public static List<TmcIncidentDO> retrieveIncidents() {
		Connection conn = null;
		ResultSet rs = null;
		List<TmcIncidentDO> results = new ArrayList<TmcIncidentDO>();

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the list of incidents
			rs = conn.createStatement()
						.executeQuery("SELECT IR_ID, TYPE, START_DATE, END_DATE, DIR, TYPE_DETAIL, DN_LINK_ID, UP_LINK_ID, LOC_TYPE, LANE_BLOCKAGE, TMC_END, NB_OF_VEH FROM INCIDENT");

			while (rs.next()) {
				TmcIncidentDO incident = new TmcIncidentDO();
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
				incident.setTmcEnded(rs.getBoolean("TMC_END"));
				incident.setNumOfVeh(rs.getInt("NB_OF_VEH"));

				results.add(incident);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveIncidents!", e);
			results.clear();
		} finally {
			TmcDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Retrieve list of Technical Alarms from database
	 * 
	 * @return
	 */
	public static List<TmcTechAlarmDO> retrieveTechnicalAlarms() {
		Connection conn = null;
		ResultSet rs = null;
		List<TmcTechAlarmDO> results = new ArrayList<TmcTechAlarmDO>();

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the list of technical alarms
			rs = conn.createStatement()
						.executeQuery("SELECT ALARM_ID, NODE_ID, JUNCTION_NAME, START_TIME, END_TIME, TYPE, MSG, TMC_END, TMC_SENT FROM TECHNICAL_ALARM");

			while (rs.next()) {
				TmcTechAlarmDO alarm = new TmcTechAlarmDO();
				alarm.setAlarmId(rs.getString("ALARM_ID"));
				alarm.setNodeId(rs.getInt("NODE_ID"));
				alarm.setJunctionName(rs.getString("JUNCTION_NAME"));
				alarm.setStartTime(rs.getTimestamp("START_TIME"));
				alarm.setEndTime(rs.getTimestamp("END_TIME"));
				alarm.setType(rs.getInt("TYPE"));
				alarm.setMessage(rs.getString("MSG"));
				alarm.setTmcEnded(rs.getBoolean("TMC_END"));
				alarm.setTmcSent(rs.getBoolean("TMC_SENT"));

				results.add(alarm);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveTechnicalAlarms!", e);
			results.clear();
		} finally {
			TmcDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Set the TMC_END field inside TECHNICAL_ALARM for the node id
	 * 
	 * @param nodeId
	 * @param isEnd
	 */
	public static void setTmcTechnicalAlarmEnd(int nodeId, boolean isEnd) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TECHNICAL_ALARM SET TMC_END = ? WHERE NODE_ID = ?");
			psmt.setBoolean(1, isEnd);
			psmt.setInt(2, nodeId);
			psmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error occurs in setTmcTechnicalAlarmEnd!", ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}
	}

	/**
	 * Set the TMC_END field inside TECHNICAL_ALARM for the node id
	 * 
	 * @param nodeId
	 * @param isEnd
	 */
	public static void setTmcTechnicalAlarmSent(int nodeId, boolean isSent) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE TECHNICAL_ALARM SET TMC_SENT = ? WHERE NODE_ID = ?");
			psmt.setBoolean(1, isSent);
			psmt.setInt(2, nodeId);
			psmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error occurs in setTmcTechnicalAlarmSent!", ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}
	}

	/**
	 * Retrieve list of PGS from database
	 * 
	 * @return
	 */
	public static List<TmcPgsDO> retrievePGS() {
		Connection conn = null;
		ResultSet rs = null;
		List<TmcPgsDO> results = new ArrayList<TmcPgsDO>();

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the list of PGS
			rs = conn.createStatement()
						.executeQuery("SELECT CMS_ID, CAPACITY, AVAILABILITY, LAST_UPDATE, TMC_END FROM PGS");

			while (rs.next()) {
				TmcPgsDO pgs = new TmcPgsDO();
				pgs.setCmsId(rs.getInt("CMS_ID"));
				pgs.setCapacity(rs.getInt("CAPACITY"));
				pgs.setAvailability(rs.getInt("AVAILABILITY"));
				pgs.setLastUpdate(rs.getTimestamp("LAST_UPDATE"));
				pgs.setTmcEnded(rs.getBoolean("TMC_END"));

				results.add(pgs);
			}
		} catch (Exception e) {
			log.error("Error occurs in retrievePGS!", e);
			results.clear();
		} finally {
			TmcDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Set the TMC_END field inside PGS for the cms id
	 * 
	 * @param cmsId
	 * @param isEnd
	 */
	public static void setTmcPgsEnd(Integer cmsId, boolean isEnd) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE PGS SET TMC_END = ? WHERE CMS_ID = ?");
			psmt.setBoolean(1, isEnd);
			psmt.setInt(2, cmsId);
			psmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error occurs in setTmcPgsEnd!", ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}
	}

	/**
	 * Query the database for the TMC location code for CMS ID.<br>
	 * Return null if cannot find.
	 * 
	 * @param cmsId
	 * @return
	 */
	public static String getPgsLocationCode(int cmsId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		String locationCode = null;
		try {
			conn = TmcDB.getDBConnection();

			// TCD=5 is for carpark
			psmt = conn.prepareStatement("SELECT LCD FROM TMC_POINTS POINTS WHERE POINTS.TCD = 5 and POINTS.CMS_ID = ?");
			psmt.setInt(1, cmsId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				locationCode = rs.getString("LCD");
			}
		} catch (Exception ex) {
			log.error("Error occurs in getPgsLocationCode!", ex);
			locationCode = null;
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return locationCode;
	}

	/**
	 * Retrieve list of Traffic Speed from database that are heavy traffic.<br>
	 * Expressway: LINK_TYPE=0 and SPEED <40km/h<br>
	 * Arterial Road: LINK_TYPE=1,3 and SPEED <20km/h<br>
	 * 
	 * @return
	 */
	public static HashMap<TmcTrafficSpeedStartEndPointDO, Integer> retrieveTrafficSpeed() {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		HashMap<TmcTrafficSpeedStartEndPointDO, Integer> results = new HashMap<TmcTrafficSpeedStartEndPointDO, Integer>();

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the list of Traffic Speed
			psmt = conn.prepareStatement("SELECT TMC_LINK.START_POINT, TMC_LINK.END_POINT, AVG(TD.SPEED) AS SPEED, MAX(TD.DATE_TIME) AS DATE_TIME FROM TRAFFIC_DATA TD, TMC_LINK TMC_LINK"
											+ " WHERE ((TD.LINK_TYPE = 0 AND TD.SPEED BETWEEN 0 AND 998) OR (TD.LINK_TYPE IN (1,3) AND TD.SPEED BETWEEN 0 AND 998)) AND"
											+ " TD.LINK_ID = TMC_LINK.LINK_ID AND"
											+ " ((TD.DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3) AND TD.LINK_TYPE = 3) OR"
											+ " (TD.DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3) AND TD.LINK_TYPE != 3))"
											+ " GROUP BY TMC_LINK.START_POINT, TMC_LINK.END_POINT"
											+ " HAVING (MAX(TD.LINK_TYPE) = 0 AND AVG(TD.SPEED) < ?) OR (MAX(TD.LINK_TYPE) IN (1,3) AND AVG(TD.SPEED) < ?)");
			psmt.setInt(1, TmcPushConfigs.getHeavyTrafficEwayThreshold());
			psmt.setInt(2, TmcPushConfigs.getHeavyTrafficArterialThreshold());
			rs = psmt.executeQuery();

			while (rs.next()) {
				TmcTrafficSpeedStartEndPointDO startEndPoint = new TmcTrafficSpeedStartEndPointDO();
				startEndPoint.setStartPoint(rs.getInt("START_POINT"));
				startEndPoint.setEndPoint(rs.getInt("End_POINT"));
				startEndPoint.setLastUpdate(rs.getTimestamp("DATE_TIME"));

				results.put(startEndPoint, rs.getInt("SPEED"));
			}
		} catch (Exception e) {
			log.error("Error occurs in retrieveTrafficSpeed!", e);
			results.clear();
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return results;
	}

	/**
	 * Retrieve list of Travel Time from database.<br>
	 * 
	 * @return
	 */
	public static List<TmcTravelTimeDO> retrieveTravelTime() {
		Connection conn = null;
		ResultSet rs = null;
		List<TmcTravelTimeDO> results = new ArrayList<TmcTravelTimeDO>();

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the list of Travel Time
			rs = conn.createStatement()
						.executeQuery("SELECT START_LINK_ID, END_LINK_ID, TRAVEL_TIME FROM TRAVEL_TIME WHERE TRAVEL_TIME >= 0");

			while (rs.next()) {
				TmcTravelTimeDO trafficSpeed = new TmcTravelTimeDO();
				trafficSpeed.setStartLinkId(rs.getInt("START_LINK_ID"));
				trafficSpeed.setEndLinkId(rs.getInt("END_LINK_ID"));
				trafficSpeed.setTravelTime(rs.getInt("TRAVEL_TIME"));
				trafficSpeed.setType(TmcConstants.TRAVEL_TIME_TYPE);

				results.add(trafficSpeed);
			}
			rs.close();
		} catch (Exception e) {
			log.error("Error occurs in retrieveTravelTime!", e);
			results.clear();
		} finally {
			TmcDB.freeDBResources(conn, null, rs);
		}

		return results;
	}
	
	/**
	 * Retrieve list of EA Travel Time from database.<br>
	 * 
	 * @return
	 */
	public static List<TmcTravelTimeDO> retrieveEATravelTime() {
		Connection conn = null;
		ResultSet rs = null;
		List<TmcTravelTimeDO> results = new ArrayList<TmcTravelTimeDO>();

		try {
			conn = TmcDB.getDBConnection();

			// Query the database for the list of EA Travel Time
			rs = conn.createStatement()
						.executeQuery("SELECT START_LINK_ID, END_LINK_ID, TRAVEL_TIME FROM TRAVEL_TIME_EA WHERE TRAVEL_TIME >= 0");

			while (rs.next()) {
				TmcTravelTimeDO trafficSpeed = new TmcTravelTimeDO();
				trafficSpeed.setStartLinkId(rs.getInt("START_LINK_ID"));
				trafficSpeed.setEndLinkId(rs.getInt("END_LINK_ID"));
				trafficSpeed.setTravelTime(rs.getInt("TRAVEL_TIME"));
				trafficSpeed.setType(TmcConstants.EA_TRAVEL_TIME_TYPE);

				results.add(trafficSpeed);
			}

		} catch (Exception e) {
			log.error("Error occurs in retrieveTravelTime!", e);
			results.clear();
		} finally {
			TmcDB.freeDBResources(conn, null, rs);
		}

		return results;
	}

	/**
	 * Set the TMC_END field inside INCIDENT for the ir id
	 * 
	 * @param irId
	 * @param isEnd
	 */
	public static void setTmcIncidentEnd(Integer irId, boolean isEnd) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("UPDATE INCIDENT SET TMC_END = ? WHERE IR_ID = ?");
			psmt.setBoolean(1, isEnd);
			psmt.setInt(2, irId);
			psmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error occurs in setTmcIncidentEnd!", ex);
		} finally {
			TmcDB.freeDBResources(conn, psmt, null);
		}
	}

	/**
	 * Query the database for the TMC location code for Technical Alarm Node ID.<br>
	 * Return null if cannot find.
	 * 
	 * @param origin
	 * @return
	 */
	public static String getTechnicalAlarmLocationCode(int nodeId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		String locationCode = null;
		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT LCD FROM TMC_POINTS WHERE NODE_ID = ?");
			psmt.setInt(1, nodeId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				locationCode = rs.getString("LCD");
			}
		} catch (Exception ex) {
			log.error("Error occurs in getTechnicalAlarmLocationCode!", ex);
			locationCode = null;
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return locationCode;
	}

	/**
	 * Return the start and end TMC LCD for the Link ID.<br>
	 * 
	 * @param linkId
	 * @return
	 */
	public static Integer[] getLinkIdLocationCodes(int linkId) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		Integer[] locationCodes = new Integer[2];
		try {
			conn = TmcDB.getDBConnection();

			psmt = conn.prepareStatement("SELECT START_POINT, END_POINT FROM TMC_LINK WHERE LINK_ID = ?");
			psmt.setInt(1, linkId);
			rs = psmt.executeQuery();

			if (rs.next()) {
				locationCodes[0] = rs.getInt("START_POINT");
				locationCodes[1] = rs.getInt("END_POINT");
			}
		} catch (Exception ex) {
			log.error("Error occurs in getLinkIdLocationCodes!", ex);
			locationCodes = new Integer[2];
		} finally {
			TmcDB.freeDBResources(conn, psmt, rs);
		}

		return locationCodes;
	}

	/**
	 * This method will return a list of location codes starting from
	 * startLocationCode til endLocationCode
	 * 
	 * @param startLocationCode
	 * @param endLocationCode
	 * @return
	 */
	public static ArrayList<Integer> getStartTilEndLocationCodes(Integer startLocationCode, Integer endLocationCode) {
		Connection conn = null;
		PreparedStatement positivePsmt = null;
		PreparedStatement negativePsmt = null;
		ResultSet rs = null;
		ArrayList<Integer> locationCodes = new ArrayList<Integer>();

		try {
			// Only process if start location code is available
			if (startLocationCode != null) {
				locationCodes.add(startLocationCode);

				// Only process if end location code is available
				if (endLocationCode != null) {

					conn = TmcDB.getDBConnection();
					positivePsmt = conn.prepareStatement("SELECT POS_OFF_LCD AS OFFSET_LCD FROM TMC_POINT_OFFSET WHERE POS_OFF_LCD IS NOT NULL AND LCD = ?");
					negativePsmt = conn.prepareStatement("SELECT NEG_OFF_LCD AS OFFSET_LCD FROM TMC_POINT_OFFSET WHERE NEG_OFF_LCD IS NOT NULL AND LCD = ?");

					Integer currentLocationCode = startLocationCode;
					boolean isPositiveDirection = (endLocationCode - startLocationCode) > 0;

					// Keep processing until no more location code to process
					while (currentLocationCode != null) {
						// Search in positive direction
						if (isPositiveDirection) {
							log.debug("Search in positive direction");
							positivePsmt.setInt(1, currentLocationCode);
							rs = positivePsmt.executeQuery();
						} else {
							// Search in negative direction
							log.debug("Search in negative direction");
							negativePsmt.setInt(1, currentLocationCode);
							rs = negativePsmt.executeQuery();
						}

						// If able to retrieve next location code
						if (rs.next()) {
							currentLocationCode = rs.getInt("OFFSET_LCD");
							locationCodes.add(currentLocationCode);
							log.debug("Next offset LCD found: " + currentLocationCode);

							// Manage to process til end location code, stop
							// processing.
							if (currentLocationCode.intValue() == endLocationCode.intValue()) {
								log.debug("Ending LCD found");
								currentLocationCode = null;
							}
						} else {
							// No more location code, stop processing
							log.debug("No more next offset LCD");
							currentLocationCode = null;
						}

						// Free db resource
						rs.close();
						rs = null;
					}

					// if the last location code in the list is not the end
					// location code, not able to get the full list of location
					// codes from start til end.
					// Empty the list and only add in the start location code
					if (locationCodes.get(locationCodes.size() - 1).intValue() != endLocationCode.intValue()) {
						log.debug("Not able to get full path from start to end location code: " + startLocationCode
									+ " - " + endLocationCode);
						locationCodes.clear();
						locationCodes.add(startLocationCode);
					}
				}
			}
		} catch (Exception ex) {
			log.error("Error occurs in getStartTilEndLocationCodes!", ex);
			locationCodes.clear();
		} finally {
			TmcDB.freeDBResultSet(rs);
			TmcDB.freeDBStatement(positivePsmt);
			TmcDB.freeDBStatement(negativePsmt);
			TmcDB.freeDBConnection(conn);
		}

		return locationCodes;
	}
}
