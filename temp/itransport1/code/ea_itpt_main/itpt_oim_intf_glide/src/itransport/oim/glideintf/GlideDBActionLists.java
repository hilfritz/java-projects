package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Enumeration;
import java.util.Hashtable;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Receives Action Lists From Scats and Saves in to Database
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 */

public class GlideDBActionLists {

	private static String insert = "insert into DBO.GLIDE_ACTION_LIST (REGION_NAME,ACTIVATION_TIME,"
			+ "FREQUENCY_TYPE,FREQUENCY,ACTION_LIST_ID,COMMAND_LIST) VALUES (?,?,?,?,?,?)";

	/*
	 * private static String update =
	 * "update DBO.GLIDE_ACTION_LIST set ACTIVATION_TIME = ?, " +
	 * "FREQUENCY_TYPE = ?,FREQUENCY=?,COMMAND_LIST=?  where REGION_NAME = ? AND ACTION_LIST_ID=?"
	 * ;
	 */
	private static String delete = "delete from DBO.GLIDE_ACTION_LIST where REGION_NAME = ?";

	private static long activation_time;
	private static short frequency_type;
	private static short frequency;

	// private static Hashtable _regionDetails;--cg
	private static Logger _log = Logger.getLogger(GlideDBActionLists.class);

	public GlideDBActionLists() {
	}

	/**
	 * Initialising GlideDBActionLists class
	 * 
	 * @throws Exception
	 */
	public static void init() throws Exception {

		Connection _conn = null;
		try {
			_conn = DB_Connection.getOperationConnection(false);
			updateActionLists(_conn);
			DB_Connection.commit(_conn);
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(_conn);
		}
	}

	/**
	 * ActionLists update for all regions
	 */
	public static void updateActionLists(Connection _conn) {

		Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails = GlideDBRegionDetails.getRegionDetails();
		Enumeration<String> enume = _regionDetails.keys();
		while (enume.hasMoreElements()) {
			String region = enume.nextElement();
			handleRegionActionLists(_conn, region);
		}
	}

	/**
	 * Handles action lists of specific region
	 * 
	 * @param region
	 */
	public static void handleRegionActionLists(Connection _conn, String region) {

		SCATS.WordSeqHolder actionListNos = new SCATS.WordSeqHolder();
		short list = CorbaClientScats.getRegionActionLists(region, actionListNos);
		if (list == GlobalVars.SUCCESS) {

			// (version 6.8)
			deleteActionLists(_conn, region);

			// for each region with each actionList, get Action List Commnads
			for (int i = 0; i < actionListNos.value.length; i++) {
				SCATS.StringSeqHolder commands = new SCATS.StringSeqHolder();
				short actionLists = CorbaClientScats.getActionList(region, actionListNos.value[i], commands);
				// delete all action lists for this region before inserting new list
				if (actionLists == GlobalVars.SUCCESS) {
					saveActionLists(_conn, region, actionListNos.value[i], commands);
				}
			}
		}
	}

	/**
	 * Saves commands of each actionlist with spcace(" ") between each command
	 * 
	 * @param region
	 * @param actionListNo
	 * @param commands
	 */
	public static void saveActionLists(Connection _conn, String region, short actionListNo,
			SCATS.StringSeqHolder commands) {

		String command = "";

		PreparedStatement pstmt = null;
		try {
			command = "";
			for (int j = 0; j < commands.value.length; j++) {
				command = command + '\n' + commands.value[j].toString();

			}
			if (command.length() > 1) {
				pstmt = _conn.prepareStatement(insert);
				pstmt.setString(1, region);
				pstmt.setDate(2, new java.sql.Date(activation_time));
				pstmt.setShort(3, frequency_type);
				pstmt.setShort(4, frequency);
				pstmt.setShort(5, actionListNo);
				pstmt.setString(6, command);
				pstmt.executeUpdate();
			}
			_log.info("Inserted Region: " + region + ",ActLists:" + actionListNo + ", Commands: " + command
					+ " into DBO.GLIDE_ACTION_LIST");
		} catch (Exception ee) {
			_log.error("Save Failed For Region: " + region + ",frequency_type:" + frequency_type + "frequency:"
					+ frequency + "actionListNo:" + actionListNo + ",command:" + command, ee);
		} finally {
			DB_Connection.close(pstmt);
		}

		// (version 6.8)
		// }

	}

	/**
	 * Deletes all actionlists of specific region
	 * 
	 * @param region
	 * @return
	 */
	public static boolean deleteActionLists(Connection _conn, String region) {

		boolean deleted = false;
		PreparedStatement pstmt = null;
		try {
			pstmt = _conn.prepareStatement(delete);
			pstmt.setString(1, region);
			pstmt.executeUpdate();
			deleted = true;
		} catch (Exception e) {
			_log.error(e);
			return false;
		} finally {
			DB_Connection.close(pstmt);
		}
		return deleted;
	}
}
