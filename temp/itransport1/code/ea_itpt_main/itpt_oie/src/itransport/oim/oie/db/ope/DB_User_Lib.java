package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.IWFuncConfigStruct;
import itransport.IWUserConfigStruct;
import itransport.IWUserProfileConfigStruct;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: DB_User_Lib
 * </p>
 * <p>
 * Description: Handles user related database queries
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class DB_User_Lib {
	private static Logger log = Logger.getLogger(DB_User_Lib.class);

	/**
	 * Retrieves IW user configuration
	 * 
	 * @return Structure containing IW user configuration
	 * @throws SQLException
	 */
	public static IWUserConfigStruct[] retrieveIWUserConfig() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IWUserConfigStruct> list = new LinkedList<IWUserConfigStruct>();
		IWUserConfigStruct[] returnStruct = null;

		log.debug("DB_User_Lib.retrieveIWUserConfig() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT blocked,user_id,USER_NAME,PASS_WORD "
					+ ", USER_DESC, PROFILE_ID, LAST_PWD_DATE " + "FROM DBO.IWUSER_CONFIG";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				short blocked = rs.getShort("blocked");
				String userID = GlobalVars.ChangeNull(rs.getString("user_id"));
				String userName = GlobalVars.ChangeNull(rs.getString("USER_NAME"));
				String password = GlobalVars.ChangeNull(rs.getString("PASS_WORD"));
				String userDesc = GlobalVars.ChangeNull(rs.getString("USER_DESC"));
				String profileID = GlobalVars.ChangeNull(rs.getString("PROFILE_ID"));

				java.sql.Timestamp d = rs.getTimestamp("LAST_PWD_DATE");
				long time;
				if (d == null) {
					time = 0;
				} else {
					time = d.getTime();

				}
				IWUserConfigStruct iwUser = new IWUserConfigStruct(userID, userName, password, userDesc, profileID,
						time, blocked);
				list.add(iwUser);
			}
			returnStruct = list.toArray(new IWUserConfigStruct[0]);
			log.debug("DB_User_Lib.retrieveIWUserConfig() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveIWUserConfig()

	/**
	 * Retrieves IW function configuation
	 * 
	 * @return Structure containing IW function configuration
	 * @throws SQLException
	 */
	public static IWFuncConfigStruct[] retrieveIWFuncConfig() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<IWFuncConfigStruct> vtr = new LinkedList<IWFuncConfigStruct>();

		log.debug("DB_User_Lib.retrieveIWFuncConfig() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select FUNC_ID,FUNC_DESC " + "from DBO.IWFUNC_CONFIG";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			String funcID, funcDesc;
			while (rs.next()) {
				funcID = GlobalVars.ChangeNull(rs.getString("FUNC_ID"));
				funcDesc = GlobalVars.ChangeNull(rs.getString("FUNC_DESC"));
				IWFuncConfigStruct iwFunc = new IWFuncConfigStruct(funcID, funcDesc);
				vtr.add(iwFunc);
			}
			return vtr.toArray(new IWFuncConfigStruct[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end retrieveIWFuncConfig()

	/**
	 * Retrieves IW user Profile Configurations
	 * 
	 * @return Structure containing IW user configuration
	 */
	public static IWUserProfileConfigStruct[] retrieveIWUserProfileConfig() {
		final String sql = "select PROFILE_ID, PROFILE_DESC , ZONE_BASED,TRAINING_FLAG, CONTROL_MODE "
				+ "from DBO.IWUSER_PROFILE_CONFIG";
		PreparedStatement pstmtMain = null;
		ResultSet rsMain = null;
		Connection conn = null;
		IWUserProfileConfigStruct[] returnStruct = null;

		log.debug("DB_User_Lib.retrieveIWUserProfileConfig() START");

		try {
			conn = DB_Connection.getOperationConnection();
			pstmtMain = conn.prepareStatement(sql);
			rsMain = pstmtMain.executeQuery();

			IWUserProfileConfigStruct iwProfile = null;

			String profile;
			String description;
			short trainingFlag;
			String controlMode;
			short zone_based;

			Vector<IWUserProfileConfigStruct> vtrMain = new Vector<IWUserProfileConfigStruct>();

			// main loop - for table IWUSER_PROFILE_CONFIG
			while (rsMain.next()) {
				profile = rsMain.getString("PROFILE_ID");
				if (profile == null) {
					profile = "";
				}
				description = rsMain.getString("PROFILE_DESC");
				if (description == null) {
					description = "";
				}
				trainingFlag = rsMain.getShort("TRAINING_FLAG");
				zone_based = rsMain.getShort("ZONE_BASED");
				controlMode = rsMain.getString("CONTROL_MODE");
				if (controlMode == null) {
					controlMode = "";
				}

				IWFuncConfigStruct[] funcConfigList = getFuncList(conn, profile);
				iwProfile = new IWUserProfileConfigStruct(profile, description, trainingFlag, controlMode, zone_based,
						funcConfigList);

				vtrMain.add(iwProfile);
			} // end main loop

			returnStruct = vtrMain.toArray(new IWUserProfileConfigStruct[0]);
			log.debug("DB_User_Lib.retrieveIWUserProfileConfig() END");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rsMain);
			DB_Connection.close(pstmtMain);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveIWUserProfileConfig()

	private static IWFuncConfigStruct[] getFuncList(Connection conn, String profile) {
		final String sql = "select B.FUNC_ID, B.FUNC_DESC from DBO.IWUSER_PROFILE_FUNC_MAPPING A, "
				+ " DBO.IWFUNC_CONFIG B where A.PROFILE_ID = ? and (A.FUNC_ID = B.FUNC_ID)";
		PreparedStatement pstmtMapping = null;
		ResultSet rsMapping = null;

		try {
			pstmtMapping = conn.prepareStatement(sql);
			pstmtMapping.setString(1, profile);
			rsMapping = pstmtMapping.executeQuery();
			Vector<IWFuncConfigStruct> vtrMapping = new Vector<IWFuncConfigStruct>();

			while (rsMapping.next()) {
				String funcID = rsMapping.getString("FUNC_ID");
				if (funcID == null) {
					funcID = "";
				}
				String funcDesc = rsMapping.getString("FUNC_DESC");
				if (funcDesc == null) {
					funcDesc = "";
				}
				IWFuncConfigStruct configStruct = new IWFuncConfigStruct(funcID, funcDesc);
				vtrMapping.add(configStruct);
			}
			return vtrMapping.toArray(new IWFuncConfigStruct[0]);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new IWFuncConfigStruct[0];
		} finally {
			DB_Connection.close(rsMapping);
			DB_Connection.close(pstmtMapping);
		}
	}

	/**
	 * Inserts a new IW user into database
	 * 
	 * @param userInfo User information
	 * @return Number of rows added
	 * @throws SQLException
	 */
	public static int insertIWUser(itransport.IWUserConfigStruct userInfo) throws SQLException {
		log.debug("DB_User_Lib.insertIWUser() START");

		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertIWUser(userInfo, false);
//				try {
//					_insertIWUser(userInfo, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_User_Lib.insertIWUser() END");
		return count;
	} // end insertIWUser

	/**
	 * Inserts a new IW user into the database as specified in parameter
	 * 
	 * @param userInfo     User information
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows added
	 * @throws SQLException
	 * @author Wang Shao Jun
	 */
	private static int _insertIWUser(itransport.IWUserConfigStruct userInfo, boolean isFallbackDB) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "insert into DBO.IWUSER_CONFIG (user_id, USER_NAME, PASS_WORD, "
					+ "USER_DESC, PROFILE_ID, LAST_PWD_DATE, blocked) VALUES( ?,?,?, ?,?,?, ? )";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, userInfo.USER_ID);
			pstmt.setString(2, userInfo.USER_NAME);
			// String temp=String.valueOf(userInfo.PASSWORD);
			// pstmt.setString(3, temp);
			pstmt.setString(3, userInfo.PASSWORD);

			pstmt.setString(4, userInfo.USER_DESC);
			pstmt.setString(5, userInfo.PROFILE_ID);
			pstmt.setTimestamp(6, new java.sql.Timestamp(System.currentTimeMillis()));

			pstmt.setShort(7, userInfo.blocked);
			count = pstmt.executeUpdate();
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
	} // end _insertIWUser

	/**
	 * Updates IW User
	 * 
	 * @param userInfo User Info to be updates
	 * @return Number of rows affected
	 * @throws SQLException
	 */
	public static int updateIWUser(itransport.IWUserConfigStruct userInfo) throws SQLException {
		log.debug("DB_User_Lib.updateIWUser() START");

		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updateIWUser(userInfo, false);
//				try {
//					_updateIWUser(userInfo, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_User_Lib.updateIWUser() END");
		return count;
	} // end updateIWUser

	/**
	 * Updates IW User in DB as specified in parameter
	 * 
	 * @param userInfo     User Info to be updates
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Shao Jun
	 */
	private static int _updateIWUser(itransport.IWUserConfigStruct userInfo, boolean isFallbackDB) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "update DBO.IWUSER_CONFIG set USER_NAME = ?, "
					+ "PASS_WORD = ?, USER_DESC = ?, PROFILE_ID = ?,LAST_PWD_DATE = ? ,blocked=? where user_id = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, userInfo.USER_NAME);
			// String temp=String.valueOf(userInfo.PASSWORD);
			// pstmt.setString(2, temp);
			pstmt.setString(2, userInfo.PASSWORD);
			pstmt.setString(3, userInfo.USER_DESC);

			pstmt.setString(4, userInfo.PROFILE_ID);
			pstmt.setTimestamp(5, new java.sql.Timestamp(userInfo.LAST_PWD_DATE));
			pstmt.setShort(6, userInfo.blocked);

			pstmt.setString(7, userInfo.USER_ID);

			count = pstmt.executeUpdate();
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
	} // end _updateIWUser

	/**
	 * Deletes IW User
	 * 
	 * @param userID user to be deleted
	 * @return Number of rows affected
	 * @throws SQLException
	 */
	public static int deleteIWUser(String userID) throws SQLException {
		log.debug("DB_User_Lib.deleteIWUser() START");

		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _deleteIWUser(userID, false);
//				try {
//					_deleteIWUser(userID, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_User_Lib.deleteIWUser() END");
		return count;
	} // end deleteIWUser()

	/**
	 * Deletes IW User from the DB as specified in parameter
	 * 
	 * @param userID       user to be deleted
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Shao Jun
	 */
	private static int _deleteIWUser(String userID, boolean isFallbackDB) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "delete from DBO.IWUSER_CONFIG where user_id = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, userID);
			count = pstmt.executeUpdate();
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
	} // end _deleteIWUser()

	/**
	 * Deletes all from IWFUNC_CONFIG
	 * 
	 * @return number of rows affected
	 * @throws SQLException
	 */
	public static int deleteAllIWFunc() throws SQLException {
		log.debug("DB_User_Lib.deleteAllIWFunc() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			final String update = "delete from DBO.IWFUNC_CONFIG";
			pstmt = conn.prepareStatement(update);
			count = pstmt.executeUpdate();
			log.debug("DB_User_Lib.deleteAllIWFunc() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return count;
	} // end deleteAllIWFunc()

	/**
	 * Checks if the given user has a zone based profile
	 * 
	 * @param userID The user ID
	 * @return true if zone based, else false
	 * @throws SQLException
	 */
	public static boolean isUserZoneBased(String profile_id) throws SQLException {
		final String query = "select ZONE_BASED from DBO.IWUSER_PROFILE_CONFIG where PROFILE_ID=?";

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;

		int zoneBased = 1; // assume true first
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, profile_id);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				zoneBased = rs.getInt("ZONE_BASED");

			}
			if (zoneBased == 1) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end isUserZoneBased()

	/**
	 * Returns the function listing of the user
	 * 
	 * @param userID The user to be checked
	 * @return a String array of the functions he is able to perform
	 */
	// public static String[] getUserFuncs(String userID) throws SQLException {
	// log.debug("DB_User_Lib.getUserFuncs(" + userID + ") START");
	// String[] returnStruct = null;
	// PreparedStatement pstmt = null;
	// ResultSet rs = null;
	// Connection conn = null;
	// LinkedList vtr = new LinkedList();
	// try {
	// conn = DB_Connection.getOperationConnection();
	// String query = "select B.FUNC_ID from DBO.IWUSER_CONFIG A, " +
	// "DBO.IWUSER_PROFILE_FUNC_MAPPING B where " +
	// "A.USER_ID = ? and (A.PROFILE_ID = B.PROFILE_ID)";
	// pstmt = conn.prepareStatement(query);
	// pstmt.setString(1, userID);
	// rs = pstmt.executeQuery();
	// String funcDesc;
	// while (rs.next()) {
	// funcDesc = GlobalVars.ChangeNull(rs.getString("FUNC_ID");
	// if (funcDesc == null) {
	// funcDesc = "";
	// }
	// vtr.add(funcDesc);
	// }
	// if (vtr.size() != 0) {
	// returnStruct = (String[]) vtr.toArray(new String[0]);
	// }
	// else {
	// returnStruct = new String[0];
	// }
	// log.debug("DB_User_Lib.getUserFuncs(" + userID + ") END");
	// }
	// catch (SQLException e) {
	// throw e;
	// }
	// finally {
	// DB_Connection.close(rs);
	// DB_Connection.close(pstmt);
	// DB_Connection.closeOpe(conn);
	// }
	// return returnStruct;
	// } //getUserFuncs()

	/**
	 * Inserts a list of IW functions into database
	 * 
	 * @param iw_func_lst The list of IW Functions
	 * @return number of rows inserted
	 * @throws SQLException
	 */
	public static int insertIWFuncs(itransport.IWFuncConfigStruct[] iw_func_lst) throws SQLException {
		log.debug("DB_User_Lib.insertIWFuncs() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.IWFUNC_CONFIG (FUNC_ID, FUNC_DESC) values (?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < iw_func_lst.length; i++) {
				pstmt.setString(1, iw_func_lst[i].FUNC_ID);
				pstmt.setString(2, iw_func_lst[i].FUNC_DESC);
				count += pstmt.executeUpdate();
			}
			log.debug("DB_User_Lib.insertIWFuncs() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end insertIWFuncs()

	/**
	 * Deletes the existing list of IW Functions, and inserts the new list.
	 * 
	 * @param iw_func_lst The new IW function list
	 * @return number of rows deleted and inserted
	 * @throws SQLException
	 */
	public static int replaceIWFuncs(itransport.IWFuncConfigStruct[] iw_func_lst) throws SQLException {
		log.debug("DB_User_Lib.replaceIWFuncs() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);

			final String delete = "delete from DBO.IWFUNC_CONFIG";
			final String update = "insert into DBO.IWFUNC_CONFIG (FUNC_ID, FUNC_DESC) values (?,?)";

			pstmt = conn.prepareStatement(delete);
			deleteCount = pstmt.executeUpdate();
			pstmt.close();

			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < iw_func_lst.length; i++) {
				pstmt.setString(1, iw_func_lst[i].FUNC_ID);
				pstmt.setString(2, iw_func_lst[i].FUNC_DESC);
				insertCount += pstmt.executeUpdate();
			}

			DB_Connection.commit(conn);
			log.debug("DB_User_Lib.replaceIWFuncs() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return (deleteCount + insertCount);
	} // end replaceIWFuncs()

	/**
	 * Inserts a IW User profile into database
	 * 
	 * @param profile_info The IW user profile
	 * @return number of rows inserted
	 * @throws SQLException
	 */
	public static int insertIWUserProfile(itransport.IWUserProfileConfigStruct profile_info) throws SQLException {
		log.debug("DB_User_Lib.insertIWUserProfile() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertIWUserProfile(profile_info, false);
//				try {
//					_insertIWUserProfile(profile_info, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_User_Lib.insertIWUserProfile() END");
		return count;
	} // insertIWUserProfile()

	/**
	 * Inserts a IW User profile into database as specified in parameter
	 * 
	 * @param profile_info The IW user profile
	 * @param isFallbackDB Updated to FB-DB?
	 * @return number of rows inserted
	 * @throws SQLException
	 * @author Wang Shao Jun
	 */
	private static int _insertIWUserProfile(itransport.IWUserProfileConfigStruct profile_info, boolean isFallbackDB)
			throws SQLException {

		final String insertMain = "insert into DBO.IWUSER_PROFILE_CONFIG "
				+ "(PROFILE_ID, PROFILE_DESC, CONTROL_MODE,ZONE_BASED, TRAINING_FLAG) values (?,?,?, ?,?)";
		final String insertMapping = "insert into DBO.IWUSER_PROFILE_FUNC_MAPPING "
				+ "(PROFILE_ID, FUNC_ID) values (?,?)";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		IWFuncConfigStruct[] funcConfigStructList = profile_info.FUNC_LIST;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			DB_Connection.setAutoCommit(conn, false);
			// Write into the main table IWUSER_PROFILE_CONFIG.
			pstmt = conn.prepareStatement(insertMain);
			pstmt.setString(1, profile_info.PROFILE_ID);
			pstmt.setString(2, profile_info.PROFILE_DESC);
			pstmt.setString(3, profile_info.CONTROL_MODE);

			pstmt.setShort(4, profile_info.ZONE_BASED);
			pstmt.setShort(5, profile_info.TRAINING_FLAG);
			count = pstmt.executeUpdate();
			pstmt.close();

			if (count == 0) {
				throw new SQLException("Unable to write profile to table IWUSER_PROFILE_CONFIG.");
			}

			// Write into mapping table IWUSER_PROFILE_FUNC_MAPPING
			pstmt = conn.prepareStatement(insertMapping);
			for (int j = 0; j < funcConfigStructList.length; j++) {
				pstmt.setString(1, profile_info.PROFILE_ID);
				pstmt.setString(2, funcConfigStructList[j].FUNC_ID);
				pstmt.executeUpdate();
			}

			// No writing to table IWFUNC_CONFIG is needed. Assumed all
			// Functions
			// are defined and not added via addition of IWUserProfiles. Thus,
			// FUNC_DESC field of funcConfigStructList[j] is ignored.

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
		return count;
	} // _insertIWUserProfile()

	/**
	 * Counts the number of occurrences that profileID in IWUSER_CONFIG table. For
	 * the purpose that if there exist a usr that has this profileID, do not delete
	 * away this profileID
	 * 
	 * @param profileID Profile ID to be counted
	 * @return Number of profile ID in the IWUSER_CONFIG table.
	 * @throws SQLException
	 */
	public static int countExisingProfiles(String profileID) throws SQLException {
		log.debug("DB_User_Lib.countExisingProfiles() START");

		final String sql = "select count(*) from DBO.IWUSER_CONFIG where PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		Connection conn = null;
		int count = -1;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, profileID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}
			log.debug("DB_User_Lib.countExisingProfiles() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end countExisingProfiles()

	/**
	 * Deletes a IW user profile from the database table
	 * 
	 * @param profileID The Profile to be removed
	 * @return Number of rows affected
	 * @throws SQLException
	 */
	public static int deleteIWUserProfile(String profileID) throws SQLException {
		log.debug("DB_User_Lib.deleteIWUserProfile() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _deleteIWUserProfile(profileID, false);
//				try {
//					_deleteIWUserProfile(profileID, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_User_Lib.deleteIWUserProfile() END");
		return count;
	} // end deleteIWUserProfile

	/**
	 * Deletes a IW user profile from the database as specified in parameter
	 * 
	 * @param profileID    The Profile to be removed
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Shao Jun
	 */
	private static int _deleteIWUserProfile(String profileID, boolean isFallbackDB) throws SQLException {
		final String sql = "delete from DBO.IWUSER_PROFILE_CONFIG where PROFILE_ID=?";
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, profileID);
			count = pstmt.executeUpdate();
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
	} // end _deleteIWUserProfile

	public static int updateIWUserProfile(itransport.IWUserProfileConfigStruct profile_info) throws SQLException {
		log.debug("DB_User_Lib.updateIWUserProfile() START");

		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updateIWUserProfile(profile_info, false);
//				try {
//					_updateIWUserProfile(profile_info, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}
		log.debug("DB_User_Lib.updateIWUserProfile() END");
		return count;
	} // end updateIWUserProfile()

	private static int _updateIWUserProfile(itransport.IWUserProfileConfigStruct profile_info, boolean isFallbackDB)
			throws SQLException {

		final String updateMain = "update DBO.IWUSER_PROFILE_CONFIG set PROFILE_DESC = ?, "
				+ "CONTROL_MODE = ?, ZONE_BASED = ?, TRAINING_FLAG = ? where PROFILE_ID = ?";
		final String deleteMapping = "delete from DBO.IWUSER_PROFILE_FUNC_MAPPING " + "where PROFILE_ID = ?";
		final String insertMapping = "insert into DBO.IWUSER_PROFILE_FUNC_MAPPING "
				+ "(PROFILE_ID, FUNC_ID) values (?,?)";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		IWFuncConfigStruct[] funcConfigStructList = profile_info.FUNC_LIST;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			DB_Connection.setAutoCommit(conn, false);

			pstmt = conn.prepareStatement(updateMain);
			pstmt.setString(1, profile_info.PROFILE_DESC);
			pstmt.setString(2, profile_info.CONTROL_MODE);
			pstmt.setShort(3, profile_info.ZONE_BASED);
			pstmt.setShort(4, profile_info.TRAINING_FLAG);
			pstmt.setString(5, profile_info.PROFILE_ID);
			count = pstmt.executeUpdate();
			DB_Connection.close(pstmt);

			if (count > 0) {
				// update IWUSER_PROFILE_FUNC_MAPPING

				// delete away old list of mappings
				pstmt = conn.prepareStatement(deleteMapping);
				pstmt.setString(1, profile_info.PROFILE_ID);
				pstmt.executeUpdate();
				DB_Connection.close(pstmt);

				// insert in new list of mappings
				pstmt = conn.prepareStatement(insertMapping);
				for (int i = 0; i < funcConfigStructList.length; i++) {
					pstmt.setString(1, profile_info.PROFILE_ID);
					pstmt.setString(2, funcConfigStructList[i].FUNC_ID);
					pstmt.executeUpdate();
				}
				DB_Connection.close(pstmt);
			}

			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.setAutoCommit(conn, true);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _updateIWUserProfile()

	/**
	 * canManageIR
	 * 
	 * @param user_profile UserProfile
	 * @throws SQLException
	 * @return boolean: return if this user can manage IR, false if not
	 */
	public static boolean canManageIR(UserProfile user_profile) throws SQLException {
		final String sql = "SELECT count(*) FROM DBO.IWUSER_PROFILE_FUNC_MAPPING where FUNC_ID=? and PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "MANAGE_IR");
			pstmt.setString(2, user_profile.getProfileID());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static boolean canViewOPE(UserProfile user_profile) throws SQLException {
		final String sql = "SELECT count(*) FROM DBO.IWUSER_PROFILE_FUNC_MAPPING where FUNC_ID=? and PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "VIEW_OPE_STATUS");
			pstmt.setString(2, user_profile.getProfileID());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static boolean canViewWO(UserProfile user_profile) throws SQLException {
		final String sql = "SELECT count(*) FROM DBO.IWUSER_PROFILE_FUNC_MAPPING where FUNC_ID=? and PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "VIEW_WO");
			pstmt.setString(2, user_profile.getProfileID());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static boolean canViewWO72hr(UserProfile user_profile) throws SQLException {
		final String sql = "SELECT count(*) FROM DBO.IWUSER_PROFILE_FUNC_MAPPING where FUNC_ID=? and PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "VIEW_72HR_LIST");
			pstmt.setString(2, user_profile.getProfileID());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static boolean canViewHistWO(UserProfile user_profile) throws SQLException {
		final String sql = "SELECT count(*) FROM DBO.IWUSER_PROFILE_FUNC_MAPPING where FUNC_ID=? and PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "VIEW_HIST_WO");
			pstmt.setString(2, user_profile.getProfileID());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static boolean canManageTechAlarm(UserProfile user_profile) throws SQLException {
		final String sql = "SELECT count(*) FROM DBO.IWUSER_PROFILE_FUNC_MAPPING where FUNC_ID=? and PROFILE_ID=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "MANAGE_TECH_ALARM");
			pstmt.setString(2, user_profile.getProfileID());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			} else {
				return false;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// For testing purpose
//	public static void main(String[] args) {
//
//		if (!Configs.loadProperties(args[0])) { // properties must be loaded
//												// before doing anything
//			System.out.println("Load properties file " + args[0] + " failed");
//			System.exit(0);
//		}
//
//		if (!GlobalVars.init()) {
//			System.out.println("Init global variables failed");
//			System.exit(0);
//		}
//
//		// -ADD A DUMMY DATA
//		// IWFuncConfigStruct[] function = new IWFuncConfigStruct[2];
//		// function[0] = new IWFuncConfigStruct("ID1","Desc1");
//		// function[1] = new IWFuncConfigStruct("ID2","Desc2");
//		// IWUserProfileConfigStruct profile = new
//		// IWUserProfileConfigStruct("me","myDesc",function);
//		// try{
//		// insertIWUserProfile(profile);
//		// }catch (SQLException e){
//		// e.printStackTrace();
//		// }
//
//		System.exit(0);
//	} // end main()
}
