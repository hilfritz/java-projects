/***************************************************************************************/
/*					MySqlSvc                                                           */
/*-------------------------------------------------------------------------------------*/
/* Provide SQL service for Dissemination Push Service                                  */
/*-------------------------------------------------------------------------------------*/
/***************************************************************************************/

package itransport.diss.intf.db;

import itransport.diss.data.ERPRate;
import itransport.diss.data.ERPTimeRange;
import itransport.diss.data.ERPZone;
import itransport.diss.data.EaTravelTime;
import itransport.diss.data.EwaySegTravelTime;
import itransport.diss.data.EwayTravelTime;
import itransport.diss.data.FullGraphicVMSMsg;
import itransport.diss.data.Incident;
import itransport.diss.data.Pgs;
import itransport.diss.data.RoadOpening;
import itransport.diss.data.TechnicalAlarm;
import itransport.diss.data.TrafficData;
import itransport.diss.data.TrafficDataSpd;
import itransport.diss.data.TrafficDataSpdBand;
import itransport.diss.data.TrafficDataTime;
import itransport.diss.data.TrafficDataVol;
import itransport.diss.data.TrafficSpeedBandConfig;
import itransport.diss.data.User;
import itransport.diss.data.VMSMsg;
import itransport.diss.util.ConfigReader;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

public class MySqlDAO implements Serializable {

	private static final long serialVersionUID = -4614108045305604816L;
	private static Logger log = Logger.getLogger(MySqlDAO.class);

	public static boolean isAllowedToDownload(String username, String password,
			String trafficData) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = MySqlConn.getConnection();
			
			User user = verifyLoginDetails(username, password, conn);

			if (user != null && user.isUserActive()
					&& user.getLastLogin() != null) {

				stmt = conn
						.prepareStatement("SELECT TRAFFIC_INFO_TYPE FROM USER_WS_CONFIG WHERE USER = ?"
								+ " AND TRAFFIC_INFO_TYPE = ?;");
				stmt.setInt(1, user.getUserId());
				stmt.setString(2, trafficData);
				rs = stmt.executeQuery();

				// User is subscribed to trafficData
				if (rs.next()) {
					return true;
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		// User not allowed to download traffic information
		return false;
	}

	public static boolean isAllowedToPush(String username, String password,
			String ipAddr, String trafficData) {
		try {
			User user = verifyLoginDetails(username, password);

			if (user != null && user.isUserActive()) {

				// If trigger push for xml and ip address match
				if ((trafficData.startsWith("XML_") || trafficData.startsWith("FG_VM_"))
						&& user.getUserIp().equals(ipAddr)
						&& user.isTriggerXmlPush()) {
					return true;
				}

				// Push static files
				if (trafficData.startsWith("STATIC_")
						&& user.isTriggerStaticFilePush()) {
					return true;
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}

		// User not allowed to push
		return false;
	}

	public static boolean isAllowedToLogin(String username) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = MySqlConn.getConnection();

			stmt = conn.prepareStatement("SELECT * FROM USER_WS WHERE USER_NAME = ?;");
			stmt.setString(1, username);
			rs = stmt.executeQuery();

			if (rs.next())
				return true;

		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return false;
	}

	public static List<User> getNormalDataUsersIp() {
		Connection conn = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		List<User> userList = new ArrayList<User>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt1 = conn.prepareStatement("SELECT * FROM USER_WS WHERE IS_ACTIVE = 1 AND LAST_LOGIN IS NOT NULL;");
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				final User user = new User();
				user.setUserName(rset1.getString("USER_NAME"));
				user.setUserIp(rset1.getString("USER_IP"));
				user.setPortNo(rset1.getInt("PORT_NO"));

				userList.add(user);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, rset1);
		}
		return userList;
	}

	public static User verifyLoginDetails(final String userName, final String password) {
		return verifyLoginDetails(userName, password, null);
	}
	
	public static User verifyLoginDetails(final String userName, final String password, Connection conn) {
		boolean isLocalConnection = conn == null;
		
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		User user = null;

		try {
			if (isLocalConnection) {
				conn = MySqlConn.getConnection();
			}

			stmt1 = conn.prepareStatement("SELECT * FROM USER_WS WHERE USER_NAME = ? AND PASSWORD = ?;");
			stmt1.setString(1, userName);
			stmt1.setString(2, password);
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				user = new User();
				user.setUserId(rset1.getInt("USER_ID"));
				user.setUserName(rset1.getString("USER_NAME"));
				user.setPassword(rset1.getString("PASSWORD"));
				user.setUserIp(rset1.getString("USER_IP"));
				user.setPortNo(rset1.getInt("PORT_NO"));
				user.setUserActive(rset1.getBoolean("IS_ACTIVE"));
				user.setLastLogin(rset1.getTimestamp("LAST_LOGIN"));
				user.setTriggerXmlPush(rset1.getBoolean("TRIGGER_XML_PUSH"));
				user.setTriggerStaticFilePush(rset1.getBoolean("TRIGGER_STATIC_FILE_PUSH"));

				// Clear last failure since user is able to connect
				clearLastFailure(userName, conn);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			if(isLocalConnection) {
				MySqlConn.cleanDbResources(conn, stmt1, rset1);
			} else {
				MySqlConn.cleanDbResources(null, stmt1, rset1);
			}
			
		}
		return user;
	}

	public static boolean authenticateAccount(final String userName, final String password) {
		Connection conn = null;
		PreparedStatement stmt1 = null;

		boolean isAccountAuthenticated = false;

		try {
			conn = MySqlConn.getConnection();

			stmt1 = conn.prepareStatement("UPDATE USER_WS SET LAST_LOGIN = NOW() WHERE USER_NAME = ? AND PASSWORD = ?;");
			stmt1.setString(1, userName);
			stmt1.setString(2, password);
			stmt1.execute();

			isAccountAuthenticated = true;
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, null);
		}
		return isAccountAuthenticated;
	}

	private static List<User> isUserActiveAuthenticated(final List<String> usersList, Connection conn) {
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		List<User> resultUsersList = new ArrayList<User>();

		try {
			stmt1 = conn.prepareStatement("SELECT * FROM USER_WS WHERE USER_ID = ? AND IS_ACTIVE = 1 AND LAST_LOGIN IS NOT NULL;");

			for (int i = 0; i < usersList.size(); i++) {
				stmt1.setInt(1, Integer.parseInt((String) usersList.get(i)));
				rset1 = stmt1.executeQuery();

				while (rset1.next()) {
					User user = new User();
					user.setUserId(rset1.getInt("USER_ID"));
					user.setUserName(rset1.getString("USER_NAME"));
					user.setPassword(rset1.getString("PASSWORD"));
					user.setUserIp(rset1.getString("USER_IP"));
					user.setPortNo(rset1.getInt("PORT_NO"));
					user.setUserActive(rset1.getBoolean("IS_ACTIVE"));
					user.setLastLogin(rset1.getTimestamp("LAST_LOGIN"));
					user.setSubscribed1MinsTD(rset1.getBoolean("ONE_MINS_TD"));
					resultUsersList.add(user);
				}
				MySqlConn.cleanDbResources(null, null, rset1);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(null, stmt1, rset1);
		}
		log.debug("activeAuthenticatedUsersList" + resultUsersList.toString());
		return resultUsersList;
	}

	// is1MinsEaTrafficData will determine whether the current trafficData is
	// 1mins Traffic Data
	public static List<User> getAllActiveAuthenticatedUsers(String trafficData, boolean is1MinsTrafficData) {
		Connection conn = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		List<String> allUsersList = new ArrayList<String>();
		List<User> activeUsersList = new ArrayList<User>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt1 = conn.prepareStatement("SELECT USER FROM USER_WS_CONFIG WHERE TRAFFIC_INFO_TYPE = ?;");
			stmt1.setString(1, trafficData);
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				allUsersList.add(rset1.getString("USER"));
			}
			log.debug("allUsersList" + allUsersList.toString());
			
			activeUsersList = isUserActiveAuthenticated(allUsersList, conn);

			// If the current trafficData is 1mins Traffic Data
			if (is1MinsTrafficData) {

				Iterator<User> it = activeUsersList.iterator();
				while (it.hasNext()) {
					User user = (User) it.next();

					// Exclude those User that are not subscribed to 1mins Traffic
					// Data
					if (!user.isSubscribed1MinsTD()) {
						it.remove();
					}
				}
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, rset1);
		}
		
		return activeUsersList;
	}

	public static List<String> getAllSubscribedTrafficData(int userId) {
		Connection conn = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		List<String> trafficDataList = new ArrayList<String>();

		try {
			conn = MySqlConn.getConnection();

			stmt1 = conn.prepareStatement("SELECT TRAFFIC_INFO_TYPE FROM USER_WS_CONFIG WHERE USER = ?;");
			stmt1.setInt(1, userId);
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				if (rset1.getString("TRAFFIC_INFO_TYPE").equals("FG_VM")){
					getAllFullGraphicEquipmentID(trafficDataList, conn);
				}else{
					trafficDataList.add(rset1.getString("TRAFFIC_INFO_TYPE"));
				}
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, rset1);
		}
		return trafficDataList;
	}

	/**
	 * Get the list of full graphic VMS equipment IDs from the database
	 * @author WangDa
	 * @param trafficDataList
	 */
	private static void getAllFullGraphicEquipmentID(List<String> trafficDataList, Connection conn) {
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;
		
		String query = "SELECT EQUIP_ID FROM FG_VMS_MSG;";
		
		try {
			stmt1 = conn.prepareStatement(query);
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				trafficDataList.add("FG_VM_"+rset1.getString("EQUIP_ID"));
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(null, stmt1, rset1);
		}
		
	}

	public static List<String> initiateConnection(final String userName, final String password) {
		List<String> list = Collections.synchronizedList(new ArrayList<String>());

		// Verify login details
		final User user = verifyLoginDetails(userName, password);
		if (user == null || !user.isUserActive()) {
			return null;
		}

		// Authenticate user account
		if (!authenticateAccount(userName, password)) {
			return null;
		}

		list.add("true");

		// Get subscribed traffic data
		list.addAll(getAllSubscribedTrafficData(user.getUserId()));
		return list;
	}

	public static List<Incident> getIncidents() {
		Connection conn = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		String query = "SELECT TYPE, MSG, START_X_COOR, START_Y_COOR, END_X_COOR, END_Y_COOR, Q_END_X_COOR, Q_END_Y_COOR, CONGT_STATUS, DN_LINK_ID, UP_LINK_ID, ROADNAME"
				+ " FROM INCIDENT WHERE TYPE != 9 AND"
				+ " ((START_DATE >= ? AND START_DATE<= ? AND END_DATE IS NULL) OR"
				+ "  (END_DATE >= ? AND START_DATE >= ? AND START_DATE <= ?))"
				+ " ORDER BY START_DATE DESC;";

		List<Incident> incidentList = new ArrayList<Incident>();

		try {
			conn = MySqlConn.getConnection();

			Calendar currentTime = Calendar.getInstance();
			Timestamp eDate = new Timestamp(currentTime.getTime().getTime());
			currentTime.set(Calendar.HOUR_OF_DAY,
					currentTime.get(Calendar.HOUR_OF_DAY) - 8);
			Timestamp sDate = new Timestamp(currentTime.getTime().getTime());

			Calendar currentCal = Calendar.getInstance();
			Timestamp currentTime2 = new Timestamp(currentCal.getTime()
					.getTime());
			Calendar tempTime = Calendar.getInstance();
			tempTime.set(6, tempTime.get(6) - 2);
			Timestamp validDateRange = new Timestamp(tempTime.getTime()
					.getTime());
			tempTime = Calendar.getInstance();
			tempTime.set(12, tempTime.get(12) - 15);
			Timestamp UpperTimeLimit = new Timestamp(tempTime.getTime()
					.getTime());

			stmt1 = conn.prepareStatement(query);
			stmt1.setTimestamp(1, sDate);
			stmt1.setTimestamp(2, eDate);
			stmt1.setTimestamp(3, currentTime2);
			stmt1.setTimestamp(4, validDateRange);
			stmt1.setTimestamp(5, UpperTimeLimit);
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				Incident ic = new Incident(rset1.getDouble("START_X_COOR"),
						rset1.getDouble("START_Y_COOR"), rset1.getInt("TYPE"),
						rset1.getString("MSG"), rset1.getDouble("END_X_COOR"),
						rset1.getDouble("END_Y_COOR"),
						rset1.getInt("DN_LINK_ID"), rset1.getInt("UP_LINK_ID"),
						rset1.getString("ROADNAME"));

				// If there is congestion, xy should be read from q end xy
				if (rset1.getBoolean("CONGT_STATUS") == true) {
					ic.setEndXCoor(rset1.getDouble("Q_END_X_COOR"));
					ic.setEndYCoor(rset1.getDouble("Q_END_Y_COOR"));
				}

				incidentList.add(ic);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, rset1);
		}

		return incidentList;
	}

	public static List<TrafficData> getTrafficData() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		// Retrieve the latest EA and Non EA Traffic Data
		String query = "SELECT DATE_TIME, LINK_ID, SPEED, VOL FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3)"
				+ " AND LINK_TYPE = 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))"
				+ " UNION ALL"
				+ " SELECT DATE_TIME, LINK_ID, SPEED, VOL FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3)"
				+ " AND LINK_TYPE != 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))";

		List<TrafficData> trafficDataList = new ArrayList<TrafficData>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);

			rs = stmt.executeQuery();
			while (rs.next()) {
				TrafficData td = new TrafficData();
				td.setLinkID(rs.getInt("LINK_ID"));
				td.setDate(rs.getTimestamp("DATE_TIME"));

				if (rs.getInt("SPEED") > 0 && rs.getInt("SPEED") != 999) {
					td.setSpeed(rs.getString("SPEED"));
				} else {
					td.setSpeed("");
				}

				if (rs.getInt("VOL") > 0 && rs.getInt("VOL") != 99999) {
					td.setVolume(rs.getString("VOL"));
				} else {
					td.setVolume("");
				}

				trafficDataList.add(td);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}
		return trafficDataList;
	}

	public static TrafficDataTime getTrafficDataTime() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		TrafficDataTime td = null;

		String query = "SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3)"
				+ " OR DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3)";

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);

			rs = stmt.executeQuery();
			if (rs.next()) {
				td = new TrafficDataTime(rs.getTimestamp(1));
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}
		return td;
	}

	public static List<TrafficDataSpd> getTrafficDataSpd() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT LINK_ID, SPEED FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3)"
				+ " AND LINK_TYPE = 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))"
				+ " UNION ALL"
				+ " SELECT LINK_ID, SPEED FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3)"
				+ " AND LINK_TYPE != 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))";

		List<TrafficDataSpd> trafficDataSpdList = new ArrayList<TrafficDataSpd>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);

			rs = stmt.executeQuery();
			while (rs.next()) {
				TrafficDataSpd td = new TrafficDataSpd();
				td.setLinkID(rs.getInt("LINK_ID"));

				if (rs.getInt("SPEED") > 0 && rs.getInt("SPEED") != 999) {
					td.setSpeed(rs.getString("SPEED"));
					trafficDataSpdList.add(td);
				}
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}
		return trafficDataSpdList;
	}

	public static List<TrafficDataVol> getTrafficDataVol() {
		Connection conn = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		String query = "SELECT LINK_ID, VOL FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3)"
				+ " AND LINK_TYPE = 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))"
				+ " UNION ALL"
				+ " SELECT LINK_ID, VOL FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3)"
				+ " AND LINK_TYPE != 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))";

		List<TrafficDataVol> trafficDataVolList = new ArrayList<TrafficDataVol>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt1 = conn.prepareStatement(query);

			rset1 = stmt1.executeQuery();
			while (rset1.next()) {
				TrafficDataVol td = new TrafficDataVol();
				td.setLinkID(rset1.getInt("LINK_ID"));

				if (rset1.getInt("VOL") > 0 && rset1.getInt("VOL") != 99999) {
					td.setVolume(rset1.getString("VOL"));
					trafficDataVolList.add(td);
				} else {
					td.setVolume("");
				}
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, rset1);
		}
		return trafficDataVolList;
	}

	public static List<TechnicalAlarm> getTechnicalAlarms() {
		Connection conn = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;

		String query = "SELECT ALARM_ID, NODE_ID, START_TIME, END_TIME, TYPE, MSG, JUNCTION_NAME, X_COOR, Y_COOR FROM TECHNICAL_ALARM"
				+ " WHERE NODE_ID != -1 AND"
				+ " ((START_TIME >= ? AND START_TIME <= ? AND END_TIME IS NULL) OR"
				+ " (END_TIME >= ? AND START_TIME >= ?))"
				+ "ORDER BY START_TIME DESC;";

		List<TechnicalAlarm> taList = new ArrayList<TechnicalAlarm>();

		try {
			conn = MySqlConn.getConnection();
			
			Calendar currentTime = Calendar.getInstance();
			Timestamp eDate = new Timestamp(currentTime.getTime().getTime());
			currentTime.set(Calendar.HOUR_OF_DAY,
					currentTime.get(Calendar.HOUR_OF_DAY) - 1);
			Timestamp sDate = new Timestamp(currentTime.getTime().getTime());

			Calendar currentCal = Calendar.getInstance();
			Timestamp currentTime2 = new Timestamp(currentCal.getTime()
					.getTime());
			Calendar tempTime = Calendar.getInstance();
			tempTime.set(6, tempTime.get(6) - 2);
			Timestamp validDateRange = new Timestamp(tempTime.getTime()
					.getTime());

			stmt1 = conn.prepareStatement(query);
			stmt1.setTimestamp(1, sDate);
			stmt1.setTimestamp(2, eDate);
			stmt1.setTimestamp(3, currentTime2);
			stmt1.setTimestamp(4, validDateRange);
			rset1 = stmt1.executeQuery();

			while (rset1.next()) {
				TechnicalAlarm ta = new TechnicalAlarm(
						rset1.getString("ALARM_ID"), rset1.getInt("NODE_ID"),
						rset1.getTimestamp("START_TIME"),
						rset1.getTimestamp("END_TIME"), rset1.getInt("TYPE"),
						rset1.getString("MSG"),
						rset1.getString("JUNCTION_NAME"),
						rset1.getDouble("X_COOR"), rset1.getDouble("Y_COOR"));
				taList.add(ta);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt1, rset1);
		}

		return taList;
	}

	public static List<VMSMsg> getVMSMsgs() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT DATE_TIME, EQUIP_ID, ATTR, MSG, LINK_ID FROM VMS_MSG"
				+ " WHERE DATE_TIME >= ? AND DATE_TIME <= ?"
				+ " ORDER BY DATE_TIME DESC;";

		List<VMSMsg> vmsList = new ArrayList<VMSMsg>();

		try {
			conn = MySqlConn.getConnection();
			
			Calendar currentTime = Calendar.getInstance();
			Timestamp eDate = new Timestamp(currentTime.getTime().getTime());
			currentTime.set(Calendar.HOUR_OF_DAY,
					currentTime.get(Calendar.HOUR_OF_DAY) - 1);
			Timestamp sDate = new Timestamp(currentTime.getTime().getTime());

			stmt = conn.prepareStatement(query);
			stmt.setTimestamp(1, sDate);
			stmt.setTimestamp(2, eDate);
			rs = stmt.executeQuery();

			while (rs.next()) {
				VMSMsg vms = new VMSMsg(
						rs.getTimestamp("DATE_TIME").toString(),
						rs.getString("EQUIP_ID"), rs.getString("ATTR"),
						rs.getString("MSG"), rs.getInt("LINK_ID"));
				vms.cleanMsg();
				vmsList.add(vms);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return vmsList;
	}

	public static FullGraphicVMSMsg getFullGrahpicVMSMsgs(String eqtid) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		FullGraphicVMSMsg vms = new FullGraphicVMSMsg();
		
		String query = "SELECT DATE_TIME, MSG FROM FG_VMS_MSG"
				+ " WHERE EQUIP_ID = ?";

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			stmt.setString(1, eqtid);
			rs = stmt.executeQuery();

			while (rs.next()) {
					vms.setDate(rs.getTimestamp("DATE_TIME"));
					vms.setEquipID(eqtid);
					vms.setMsg(rs.getBytes("MSG"));
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return vms;
	}

	public static List<EwayTravelTime> getTravelTimes() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT EWAYNAME, FAR_ENDPT, DIR, STARTPT, ENDPT, TRAVEL_TIME FROM TRAVEL_TIME"
				+ " ORDER BY EWAYNAME, DIR, SEQ_NO;";

		List<EwayTravelTime> travelTimeList = new ArrayList<EwayTravelTime>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();

			EwayTravelTime currentTravelTime = null;
			int currentDir = -1;
			String currentEwayName = null;
			String currentFarEndPoint = null;
			List<EwaySegTravelTime> currentTravelTimes = new ArrayList<EwaySegTravelTime>();

			while (rs.next()) {
				// Different group
				if (!rs.getString("EWAYNAME").equals(currentEwayName)
						|| !rs.getString("FAR_ENDPT")
								.equals(currentFarEndPoint)
						|| rs.getInt("DIR") != currentDir) {

					if (currentTravelTime != null) {
						currentTravelTime
								.setSegTravelTimeList(currentTravelTimes
										.toArray(new EwaySegTravelTime[0]));
					}
					currentTravelTimes = new ArrayList<EwaySegTravelTime>();

					currentDir = rs.getInt("DIR");
					currentEwayName = rs.getString("EWAYNAME");
					currentFarEndPoint = rs.getString("FAR_ENDPT");
					currentTravelTime = new EwayTravelTime(currentDir,
							currentEwayName, currentFarEndPoint);
					travelTimeList.add(currentTravelTime);
				}

				EwaySegTravelTime segTravelTime = new EwaySegTravelTime(
						rs.getInt("TRAVEL_TIME"), rs.getString("STARTPT"),
						rs.getString("ENDPT"));
				currentTravelTimes.add(segTravelTime);
			}

			if (currentTravelTime != null) {
				currentTravelTime.setSegTravelTimeList(currentTravelTimes
						.toArray(new EwaySegTravelTime[0]));
			}

		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return travelTimeList;
	}

	public static List<EaTravelTime> getEaTravelTimes() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT ORIGIN, DESTINATION, TRAVEL_TIME FROM TRAVEL_TIME_EA ORDER BY SEQ_NO;";

		List<EaTravelTime> eaTravelTimeList = new ArrayList<EaTravelTime>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();

			while (rs.next()) {
				EaTravelTime eaTravelTime = new EaTravelTime(
						rs.getString("ORIGIN"), rs.getString("DESTINATION"),
						rs.getInt("TRAVEL_TIME"));
				eaTravelTimeList.add(eaTravelTime);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return eaTravelTimeList;
	}

	public static List<RoadOpening> getRoadOpenings() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT ID, TYPE, START_DATE, END_DATE, SVC_DEPT_NAME, ROAD_NAME, LANE_CLOSURE, OTHER"
				+ " FROM ROAD_OPENING ORDER BY ROAD_NAME, START_DATE DESC";

		List<RoadOpening> roadOpeningList = new ArrayList<RoadOpening>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();

			while (rs.next()) {
				RoadOpening roadOpening = new RoadOpening(rs.getString("ID"),
						rs.getString("TYPE"), rs.getDate("START_DATE"),
						rs.getDate("END_DATE"), rs.getString("SVC_DEPT_NAME"),
						rs.getString("ROAD_NAME"),
						rs.getString("LANE_CLOSURE"), rs.getString("OTHER"));
				roadOpeningList.add(roadOpening);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return roadOpeningList;
	}

	public static List<RoadOpening> getPlannedRoadOpenings() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT ID, TYPE, START_DATE, END_DATE, SVC_DEPT_NAME, ROAD_NAME, LANE_CLOSURE, OTHER"
				+ " FROM PLANNED_ROAD_OPENING ORDER BY ROAD_NAME, START_DATE DESC";

		List<RoadOpening> plannedRoadOpeningList = new ArrayList<RoadOpening>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();

			while (rs.next()) {
				RoadOpening roadOpening = new RoadOpening(rs.getString("ID"),
						rs.getString("TYPE"), rs.getDate("START_DATE"),
						rs.getDate("END_DATE"), rs.getString("SVC_DEPT_NAME"),
						rs.getString("ROAD_NAME"),
						rs.getString("LANE_CLOSURE"), rs.getString("OTHER"));
				plannedRoadOpeningList.add(roadOpening);
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return plannedRoadOpeningList;
	}

	public static List<ERPRate> getERPRates() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT vcc_type.VCC_DESC, day_type.DAY_TYPE_DESC, rate.EFF_START_DATE, rate.START_TIME, rate.END_TIME, rate.ZONE, rate.CHRG_AMT"
				+ " FROM ERP_RATE rate, ERP_VCC_TYPE vcc_type, ERP_DAY_TYPE day_type"
				+ " WHERE rate.VCC = vcc_type.VCC AND rate.DAY_TYPE_ID = day_type.DAY_TYPE_ID"
				+ " ORDER BY rate.VCC, rate.DAY_TYPE_ID, rate.START_TIME, rate.END_TIME, rate.ZONE;";

		List<ERPRate> erpRateList = new ArrayList<ERPRate>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();

			ERPRate currentERPRate = null;
			ERPTimeRange currentERPTimeRange = null;
			String currentVccType = null;
			String currentDayType = null;
			Time currentStartTime = null;
			Time currentEndTime = null;

			List<ERPTimeRange> currentTimeRangeList = new ArrayList<ERPTimeRange>();
			List<ERPZone> currentZoneList = new ArrayList<ERPZone>();

			while (rs.next()) {
				// Different ERPRate
				if (!rs.getString("VCC_DESC").equals(currentVccType)
						|| !rs.getString("DAY_TYPE_DESC")
								.equals(currentDayType)) {

					if (currentERPRate != null) {
						currentERPRate.setErpTimeRanges(currentTimeRangeList
								.toArray(new ERPTimeRange[0]));
						currentERPTimeRange.setErpZones(currentZoneList
								.toArray(new ERPZone[0]));

						currentTimeRangeList = new ArrayList<ERPTimeRange>();
						currentZoneList = new ArrayList<ERPZone>();
					}

					currentVccType = rs.getString("VCC_DESC");
					currentDayType = rs.getString("DAY_TYPE_DESC");
					currentERPRate = new ERPRate(currentVccType,
							currentDayType, rs.getDate("EFF_START_DATE")
									.toString());
					erpRateList.add(currentERPRate);

					// Reset for new ERPRate
					currentStartTime = null;
					currentEndTime = null;
					currentERPTimeRange = null;
				}

				// Different ERPTimeRange
				if (!rs.getTime("START_TIME").equals(currentStartTime)
						|| !rs.getTime("END_TIME").equals(currentEndTime)) {

					if (currentERPTimeRange != null) {
						currentERPTimeRange.setErpZones(currentZoneList
								.toArray(new ERPZone[0]));
						currentZoneList = new ArrayList<ERPZone>();
					}

					currentStartTime = rs.getTime("START_TIME");
					currentEndTime = rs.getTime("END_TIME");

					currentERPTimeRange = new ERPTimeRange(currentStartTime,
							currentEndTime);

					currentTimeRangeList.add(currentERPTimeRange);
				}

				ERPZone erpZone = new ERPZone(rs.getString("ZONE"),
						rs.getFloat("CHRG_AMT"));
				currentZoneList.add(erpZone);
			}

			if (currentERPRate != null) {
				currentERPRate.setErpTimeRanges(currentTimeRangeList
						.toArray(new ERPTimeRange[0]));
				currentERPTimeRange.setErpZones(currentZoneList
						.toArray(new ERPZone[0]));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return erpRateList;
	}

	public static List<Pgs> getPgs(String username) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "select pgs.* from PGS pgs, PGS_USER pgs_user where pgs.CMS_ID = pgs_user.CMS_ID and pgs_user.user_id = ?";

		List<Pgs> pgsList = new ArrayList<Pgs>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			stmt.setString(1, username);
			rs = stmt.executeQuery();

			while (rs.next()) {
				Pgs pgs = new Pgs(rs.getString("AREA_NAME"),
						rs.getInt("CMS_ID"), rs.getString("CP_NAME"),
						rs.getInt("AVAILABILITY"),
						getAppFormatDateTime(rs.getTimestamp("LAST_UPDATE")));
				pgsList.add(pgs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return pgsList;
	}

	public static List<TrafficDataSpdBand> getTrafficDataSpdBand() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String query = "SELECT LINK_ID, SPEED FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE = 3)"
				+ " AND LINK_TYPE = 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))"
				+ " UNION ALL"
				+ " SELECT LINK_ID, SPEED FROM TRAFFIC_DATA"
				+ " WHERE DATE_TIME = (SELECT MAX(DATE_TIME) FROM TRAFFIC_DATA WHERE LINK_TYPE != 3)"
				+ " AND LINK_TYPE != 3"
				+ " AND NOT ((SPEED < 0 || SPEED = 999) && (VOL < 0 || VOL = 99999))";

		List<TrafficDataSpdBand> trafficDataSpdBandList = new ArrayList<TrafficDataSpdBand>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();

			ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs = getTrafficSpeedBandConfigConfigs();

			while (rs.next()) {
				if (rs.getInt("SPEED") > 0 && rs.getInt("SPEED") != 999) {
					int band = generateTrafficSpeedBand(rs.getInt("SPEED"),
							trafficSpeedBandConfigs);

					if (band != -1) {
						TrafficDataSpdBand td = new TrafficDataSpdBand();
						td.setLinkID(rs.getInt("LINK_ID"));
						td.setBand(band);
						trafficDataSpdBandList.add(td);
					}
				}
			}
		} catch (final Exception e) {
			e.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}
		return trafficDataSpdBandList;
	}

	/*-------------WangDa modified to include SpeedBand Configuration in the XML file--------------*/
	public static ArrayList<TrafficSpeedBandConfig> getTrafficSpeedBandConfigConfigs() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs = new ArrayList<TrafficSpeedBandConfig>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement("select BAND, SPEED_LOWER_BOUND, SPEED_UPPER_BOUND from TRAFFIC_SPEED_BAND_CONFIG ORDER BY BAND DESC;");
			rs = stmt.executeQuery();

			while (rs.next()) {
				trafficSpeedBandConfigs.add(new TrafficSpeedBandConfig(rs
						.getInt("BAND"), rs.getInt("SPEED_LOWER_BOUND"), rs
						.getInt("SPEED_UPPER_BOUND")));
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			trafficSpeedBandConfigs.clear();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return trafficSpeedBandConfigs;
	}

	/**
	 * Generate the Traffic Speed Band based on the speed.<br>
	 * If not able to generate the band, return -1
	 */
	private static int generateTrafficSpeedBand(int speed,
			ArrayList<TrafficSpeedBandConfig> trafficSpeedBandConfigs) {
		for (TrafficSpeedBandConfig trafficSpeedBandConfig : trafficSpeedBandConfigs) {
			if (speed >= trafficSpeedBandConfig.getSpeedLowerBound()) {
				return trafficSpeedBandConfig.getBand();
			}
		}

		return -1;
	}

	public static void clearLastFailure(String username) {
		clearLastFailure(username, null);
	}
	
	public static void clearLastFailure(String username, Connection conn) {
		boolean isLocalConnection = conn == null;
		PreparedStatement stmt = null;

		try {
			if(isLocalConnection) {
				conn = MySqlConn.getConnection();
			}
			
			stmt = conn.prepareStatement("UPDATE USER_WS SET LAST_CONN_FAILURE = NULL WHERE USER_NAME = ?;");
			stmt.setString(1, username);
			stmt.execute();
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			if (isLocalConnection) {
				MySqlConn.cleanDbResources(conn, stmt, null);
			} else {
				MySqlConn.cleanDbResources(null, stmt, null);
			}
			
		}
	}

	public static void setLastFailure(String username) {
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn
					.prepareStatement("UPDATE USER_WS SET LAST_CONN_FAILURE = NOW() WHERE USER_NAME = ? AND LAST_CONN_FAILURE IS NULL;");
			stmt.setString(1, username);
			stmt.execute();
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, null);
		}
	}

	public static boolean isOkToConnect(String username) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn
					.prepareStatement("SELECT LAST_CONN_FAILURE FROM USER_WS WHERE USER_NAME = ?;");
			stmt.setString(1, username);
			rs = stmt.executeQuery();

			if (rs.next()) {
				Timestamp lastConnFailure = rs
						.getTimestamp("LAST_CONN_FAILURE");
				if (lastConnFailure != null) {
					long differenceInTimeSinceLastFailure = new Date()
							.getTime() - lastConnFailure.getTime();

					// If the last failure is more than 30 mins ago
					if (differenceInTimeSinceLastFailure > ConfigReader
							.getConnFailureThreshold() * 60 * 1000) {
						return false;
					}
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return true;
	}

	/*
	 * This method will return timestamp in String format
	 */
	public static String getAppFormatDateTime(Timestamp timestamp) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		return dateFormat.format(timestamp);
	}
	
	/**
	 * Returns a Hash Map of all the KPE/MCE image IDs
	 * Created for TT187 enhancement
	 * 
	 * @author WangDa
	 * @return
	 */
	public static HashMap<String, String> initKpeImages(){
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		
		HashMap<String, String>kpeImages = new HashMap<String, String>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn
					.prepareStatement("select CAMERA_ID from KPE_IMAGES;");
			rs = stmt.executeQuery();

			while (rs.next()) {
				String temp = rs.getString("CAMERA_ID");
				kpeImages.put(temp,temp);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			kpeImages.clear();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return kpeImages;
	}
	
	/**
	 * Returns a Hash Map of Static Image Files Mapping
	 * Created for TT187 enhancement
	 * 
	 * @author WangDa
	 * @return
	 */
	public static HashMap<String, String> initStaticImageFilesMapping(){
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		
		HashMap<String, String>staticImageFilesMapping = new HashMap<String, String>();

		try {
			conn = MySqlConn.getConnection();
			
			stmt = conn.prepareStatement("select IMAGE_FILE_NAME, PATH from STATIC_IMAGE_FILES_MAPPING;");
			rs = stmt.executeQuery();

			while (rs.next()) {
				staticImageFilesMapping.put(rs.getString("IMAGE_FILE_NAME"), rs.getString("PATH"));
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			staticImageFilesMapping.clear();
		} finally {
			MySqlConn.cleanDbResources(conn, stmt, rs);
		}

		return staticImageFilesMapping;
	}
}
