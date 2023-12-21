package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import org.apache.log4j.Logger;

import itransport.RGMappingStruct;
import itransport.RecipientGroupStruct;
import itransport.RecipientStruct;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:DB_Recipient_Lib
 * </p>
 * <p>
 * Description: handles database access to Recipient related tables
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

public class DB_Recipient_Lib {
	private static Logger log = Logger.getLogger(DB_Recipient_Lib.class);

	/**
	 * Retrieves all Recipients configuration
	 * 
	 * @return A structure containing all recipients configuration
	 * @throws SQLException
	 */
	public static RecipientStruct[] retrieveConfigRecipients() throws SQLException {

		log.debug("DB_Recipient_Lib.retrieveConfigRecipients() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		RecipientStruct[] returnStruct = null;
		String name, salutation, organization, pagerNo, faxNo, phoneNo, handPhone, designation;

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select NAME, SALUTATION, ORGANIZATION, PGR_NO, FAX_NO, PHONE_NO,HANDPHONE,DESIGNATION from DBO.RECIPIENTS";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<RecipientStruct> vtr = new LinkedList<RecipientStruct>();

			while (rs.next()) {
				name = GlobalVars.ChangeNull(rs.getString("NAME"));
				salutation = GlobalVars.ChangeNull(rs.getString("SALUTATION"));
				organization = GlobalVars.ChangeNull(rs.getString("ORGANIZATION"));
				pagerNo = rs.getInt("PGR_NO") + "";
				faxNo = rs.getInt("FAX_NO") + "";
				phoneNo = GlobalVars.ChangeNull(rs.getString("PHONE_NO"));
				// two new fields added, Oct 31, 2003
				handPhone = GlobalVars.ChangeNull(rs.getString("HANDPHONE"));
				designation = GlobalVars.ChangeNull(rs.getString("DESIGNATION"));
				RecipientStruct recipients = new RecipientStruct(name, salutation, organization, pagerNo, faxNo,
						phoneNo, handPhone, designation);
				vtr.add(recipients);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new RecipientStruct[0]);
			} else {
				returnStruct = new RecipientStruct[0];
			}
			log.debug("DB_Recipient_Lib.retrieveConfigRecipients() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveConfigRecipients()

	/**
	 * Retrieves all Recipient groups configuration
	 * 
	 * @return A structure containing all recipient groups configuration
	 * @throws SQLException
	 */
	public static RecipientGroupStruct[] retrieveConfigRecipientGroups() throws SQLException {
		log.debug("DB_Recipient_Lib.retrieveConfigRecipientGroups() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		RecipientGroupStruct[] returnStruct = null;
		String groupID, groupDesc;

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select GROUP_ID, GROUP_DESC from DBO.RECIPIENT_GROUPS";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<RecipientGroupStruct> vtr = new LinkedList<RecipientGroupStruct>();
			while (rs.next()) {
				groupID = GlobalVars.ChangeNull(rs.getString("GROUP_ID"));
				groupDesc = GlobalVars.ChangeNull(rs.getString("GROUP_DESC"));
				RecipientGroupStruct recipientGroup = new RecipientGroupStruct(groupID, groupDesc);
				vtr.add(recipientGroup);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new RecipientGroupStruct[0]);
			} else {
				returnStruct = new RecipientGroupStruct[0];
			}
			log.debug("DB_Recipient_Lib.retrieveConfigRecipientGroups() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveConfigRecipientGroups

	/**
	 * Retrieves the recipient-group mappings
	 * 
	 * @return a structure containing the recipient-group mappings
	 * @throws SQLException
	 */
	public static RGMappingStruct[] retrieveConfigRGMappings() throws SQLException {
		log.debug("DB_Recipient_Lib.retrieveConfigRGMappings() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		RGMappingStruct[] returnStruct = null;
		String groupID, recipientName;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select GROUP_ID, RECIPIENT_NAME from DBO.RECIPIENT_GROUP_MAPPING";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<RGMappingStruct> vtr = new LinkedList<RGMappingStruct>();
			while (rs.next()) {
				groupID = GlobalVars.ChangeNull(rs.getString("GROUP_ID"));
				if (groupID == null) {
					groupID = "";
				}
				recipientName = GlobalVars.ChangeNull(rs.getString("RECIPIENT_NAME"));
				if (recipientName == null) {
					recipientName = "";
				}
				RGMappingStruct rgMapping = new RGMappingStruct(recipientName, groupID);
				// note. the sequence is reversed due to the constructor of
				// RGMappingStruct. (Name, ID)
				vtr.add(rgMapping);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new RGMappingStruct[0]);
			} else {
				returnStruct = new RGMappingStruct[0];
			}
			log.debug("DB_Recipient_Lib.retrieveConfigRGMappings() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveConfigRGMappings()

	/**
	 * Inserts a recipient into the database
	 * 
	 * @param recp The structure containing the recipient
	 * @return The number of rows added
	 * @throws SQLException
	 */
	public static int insertRecipient(itransport.RecipientStruct recp) throws SQLException {
		log.debug("DB_User_Lib.insertRecipient() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertRecipient(recp, false);
//				try {
//					_insertRecipient(recp, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.insertRecipient() END");
		return count;
	} // end insertRecipient()

	/**
	 * Inserts recipient to the DB as specified in parameter
	 * 
	 * @param recp         recipient to be inserted
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _insertRecipient(itransport.RecipientStruct recp, boolean isFallbackDB) throws SQLException {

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
			int number;
			final String update = "insert into DBO.RECIPIENTS (NAME, SALUTATION, ORGANIZATION, PGR_NO, "
					+ "FAX_NO, PHONE_NO, HANDPHONE, DESIGNATION) values (?,?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, recp.NAME);
			pstmt.setString(2, recp.SALUTATION);
			pstmt.setString(3, recp.ORGANIZATION);
			number = Integer.parseInt(recp.PGR_NO);
			pstmt.setInt(4, number);
			number = Integer.parseInt(recp.FAX_NO);
			pstmt.setInt(5, number);
			pstmt.setString(6, recp.PHONE_NO);
			pstmt.setString(7, recp.HANDPHONE);
			pstmt.setString(8, recp.DESIGNATION);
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
	} // end _insertRecipient()

	/**
	 * Updates a recipient to database where the name is the same
	 * 
	 * @param recp The structure holding the new recipient information
	 * @return Number of rows updated
	 * @throws SQLException
	 */
	public static int updateRecipient(itransport.RecipientStruct recp) throws SQLException {
		log.debug("DB_User_Lib.updateRecipient() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updateRecipient(recp, false);
//				try {
//					_updateRecipient(recp, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.updateRecipient() END");
		return count;
	} // end updateRecipient()

	public static int _updateRecipient(itransport.RecipientStruct recp, boolean isFallbackDB) throws SQLException {
		log.debug("DB_Recipient_Lib.updateRecipient() START");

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
			int number;
			final String update = "update DBO.RECIPIENTS set SALUTATION = ?, ORGANIZATION = ?, "
					+ "PGR_NO = ?, FAX_NO = ?, PHONE_NO = ?, HANDPHONE = ?, DESIGNATION = ? where NAME = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, recp.SALUTATION);
			pstmt.setString(2, recp.ORGANIZATION);
			number = Integer.parseInt(recp.PGR_NO);
			pstmt.setInt(3, number);
			number = Integer.parseInt(recp.FAX_NO);
			pstmt.setInt(4, number);
			pstmt.setString(5, recp.PHONE_NO);
			pstmt.setString(6, recp.HANDPHONE);
			pstmt.setString(7, recp.DESIGNATION);
			pstmt.setString(8, recp.NAME);
			count = pstmt.executeUpdate();
			log.debug("DB_Recipient_Lib.updateRecipient() END");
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
	} // end updateRecipient()

	/**
	 * Removes a recipient from database
	 * 
	 * @param recipientName Name of the recipient to be removed
	 * @return Number of rows removed
	 * @throws SQLException
	 */
	public static int removeRecipient(String recipientName) throws SQLException {
		log.debug("DB_Recipient_Lib.removeRecipient() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _removeRecipient(recipientName, false);
//				try {
//					_removeRecipient(recipientName, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.removeRecipient() END");
		return count;
	} // end removeRecipient()

	/**
	 * Removes the recipient from the DB as specified in parameter
	 * 
	 * @param recipientName the name of the recipient
	 * @param isFallbackDB  Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _removeRecipient(String recipientName, boolean isFallbackDB) throws SQLException {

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
			final String update = "delete from DBO.RECIPIENTS where NAME = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, recipientName);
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
	} // end _removeRecipient()

	/**
	 * Inserts a recipient group into database
	 * 
	 * @param recipientGroup The structure holding the new recipient group
	 * @return Number of rows added
	 * @throws SQLException
	 */
	public static int insertRecipientGroup(itransport.RecipientGroupStruct recipientGroup) throws SQLException {
		log.debug("DB_Recipient_Lib.insertRecipientGroup() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertRecipientGroup(recipientGroup, false);
//				try {
//					_insertRecipientGroup(recipientGroup, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.insertRecipientGroup() END");
		return count;
	} // end insertRecipientGroup()

	/**
	 * Inserts recipient group to the DB as specified in parameter
	 * 
	 * @param recipientGroup recipient group to be inserted
	 * @param isFallbackDB   Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _insertRecipientGroup(itransport.RecipientGroupStruct recipientGroup, boolean isFallbackDB)
			throws SQLException {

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
			final String update = "insert into DBO.RECIPIENT_GROUPS (GROUP_ID, GROUP_DESC) values (?, ?) ";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, recipientGroup.GROUP_ID);
			pstmt.setString(2, recipientGroup.GROUP_DESC);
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
	} // end _insertRecipientGroup()

	/**
	 * Deletes a recipient group from database
	 * 
	 * @param groupID Group ID to be deleted
	 * @return Number of rows deleted
	 * @throws SQLException
	 */
	public static int removeRecipientGroup(String groupID) throws SQLException {
		log.debug("DB_Recipient_Lib.removeRecipientGroup() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _removeRecipientGroup(groupID, false);
//				try {
//					_removeRecipientGroup(groupID, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.removeRecipientGroup() END");
		return count;
	} // end removeRecipientGroup()

	/**
	 * Removes the recipient group from the DB as specified in parameter
	 * 
	 * @param groupID      the ID of the recipient group
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _removeRecipientGroup(String groupID, boolean isFallbackDB) throws SQLException {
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
			final String update = "delete from DBO.RECIPIENT_GROUPS where GROUP_ID = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, groupID);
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
	} // end _removeRecipientGroup()

	/**
	 * Deletes all entries of RecipientGroup mappings from database
	 * 
	 * @return Number of rows deleted
	 * @throws SQLException
	 */
	public static int removeAllRecipientGroupMapping() throws SQLException {
		log.debug("DB_Recipient_Lib.removeAllRecipientGroupMapping() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _removeAllRecipientGroupMapping(false);
//				try {
//					_removeAllRecipientGroupMapping(true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.removeAllRecipientGroupMapping() END");
		return count;
	} // end removeAllRecipientGroupMapping()

	/**
	 * Removes all the recipient group mapping to the DB as specified in parameter
	 * 
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _removeAllRecipientGroupMapping(boolean isFallbackDB) throws SQLException {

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
			final String update = "delete from DBO.RECIPIENT_GROUP_MAPPING ";
			pstmt = conn.prepareStatement(update);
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
	} // end _removeAllRecipientGroupMapping()

	/**
	 * Inserts the a list of Recipient Group mapping into the database table
	 * 
	 * @param recipientGroupMappingList The list of Recipient Group mapping
	 * @return The number of rows inserted
	 * @throws SQLException
	 */
	public static int insertRecipientGroupMapping(itransport.RGMappingStruct[] recipientGroupMappingList)
			throws SQLException {
		log.debug("DB_Recipient_Lib.insertRecipientGroupMapping() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertRecipientGroupMapping(recipientGroupMappingList, false);
//				try {
//					_insertRecipientGroupMapping(recipientGroupMappingList,
//							true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.insertRecipientGroupMapping() END");
		return count;
	} // end insertRecipientGroupMapping()

	/**
	 * Inserts recipient group mapping to the DB as specified in parameter
	 * 
	 * @param recipientGroupMappingList a list of recipient group mapping to be
	 *                                  inserted
	 * @param isFallbackDB              Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _insertRecipientGroupMapping(itransport.RGMappingStruct[] recipientGroupMappingList,
			boolean isFallbackDB) throws SQLException {

		String update;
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
			update = "insert into DBO.RECIPIENT_GROUP_MAPPING (GROUP_ID, RECIPIENT_NAME) values (?, ?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < recipientGroupMappingList.length; i++) {
				pstmt.setString(1, recipientGroupMappingList[i].GROUP_ID);
				pstmt.setString(2, recipientGroupMappingList[i].RECIPIENT_NAME);
				count += pstmt.executeUpdate();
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
	} // end _insertRecipientGroupMapping()

	/**
	 * Replaces the entire recipient group mapping in the database
	 * 
	 * @param recipientGroupMappingList The recipient group mapping list
	 * @return Number of rows deleted and inserted
	 * @throws SQLException
	 */
	public static int replaceRecipientGroupMapping(itransport.RGMappingStruct[] recipientGroupMappingList)
			throws SQLException {
		log.debug("DB_Recipient_Lib.replaceRecipientGroupMapping() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _replaceRecipientGroupMapping(recipientGroupMappingList, false);
//				try {
//					_replaceRecipientGroupMapping(recipientGroupMappingList,
//							true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Recipient_Lib.replaceRecipientGroupMapping() END");
		return count;
	} // end replaceRecipientGroupMapping()

	/**
	 * Removes the recipient group mapping list from the DB as specified in
	 * parameter
	 * 
	 * @param recipientGroupMappingList the list of the recipient group mapping
	 * @param isFallbackDB              Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _replaceRecipientGroupMapping(itransport.RGMappingStruct[] recipientGroupMappingList,
			boolean isFallbackDB) throws SQLException {
		final String update = "insert into DBO.RECIPIENT_GROUP_MAPPING (GROUP_ID, RECIPIENT_NAME) values (?, ?)";
		final String delete = "delete from DBO.RECIPIENT_GROUP_MAPPING ";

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
			DB_Connection.setAutoCommit(conn, false);

			pstmt = conn.prepareStatement(delete);
			count += pstmt.executeUpdate();
			pstmt.close();

			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < recipientGroupMappingList.length; i++) {
				pstmt.setString(1, recipientGroupMappingList[i].GROUP_ID);
				pstmt.setString(2, recipientGroupMappingList[i].RECIPIENT_NAME);
				count += pstmt.executeUpdate();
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
		return count;
	} // end _replaceRecipientGroupMapping()

//	public static void main(String[] args) {
//		String propertiesFile = args[0];
//		try {
//			if (!Configs.loadProperties(propertiesFile)) { // properties must be
//															// loaded before
//															// doing anything
//				System.out.println("Load properties file " + propertiesFile
//						+ " failed");
//				System.exit(0);
//			}
//			// init database connection before any database operation
//			GlobalVars.initDBPools();
//
//			RecipientGroupStruct[] data = retrieveConfigRecipientGroups();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

}
