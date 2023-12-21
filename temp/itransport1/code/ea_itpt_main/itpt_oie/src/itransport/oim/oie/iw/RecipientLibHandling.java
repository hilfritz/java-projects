package itransport.oim.oie.iw;

import org.apache.log4j.Logger;

import itransport.RGMappingStruct;
import itransport.RecipientGroupStruct;
import itransport.RecipientStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Recipient_Lib;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: RecipientLibHandling
 * </p>
 * <p>
 * Description: Handles all recipient related functions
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

public class RecipientLibHandling {
	private static Logger log = Logger.getLogger(RecipientLibHandling.class);

	/**
	 * Get Recipients configurations
	 * 
	 * @return a structure of recipient configurations
	 */
	public static RecipientStruct[] getConfigRecipients() {
		log.debug("RecipientLibHandling.getConfigRecipients() START");
		RecipientStruct[] returnStruct = null;
		try {
			returnStruct = DB_Recipient_Lib.retrieveConfigRecipients();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("RecipientLibHandling.getConfigRecipients() END");
		return returnStruct;
	} // end getConfigRecipients()

	/**
	 * Get Recipient group configuration
	 * 
	 * @return a structure of recipient group configurations
	 */
	public static RecipientGroupStruct[] getConfigRecipientGroups() {
		log.debug("RecipientLibHandling.getConfigRecipientGroups() START");
		RecipientGroupStruct[] returnStruct = null;
		try {
			returnStruct = DB_Recipient_Lib.retrieveConfigRecipientGroups();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("RecipientLibHandling.getConfigRecipientGroups() END");
		return returnStruct;
	} // end getConfigRecipientGroups

	/**
	 * Get Recipient-Group mapping configuration
	 * 
	 * @return a structure of recipient-group mapping configurations
	 */
	public static RGMappingStruct[] getConfigRGMappings() {
		log.debug("RecipientLibHandling.getConfigRGMappings() START");
		RGMappingStruct[] returnStruct = null;
		try {
			returnStruct = DB_Recipient_Lib.retrieveConfigRGMappings();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("RecipientLibHandling.getConfigRGMappings() END");
		return returnStruct;
	} // end getConfigRGMappings()

	/**
	 * Inserts a new recipient
	 * 
	 * @param userID    The user initiating the action
	 * @param recipient The structure holding recipient information
	 * @return Number of recipients inserted
	 */
	public static int insertRecipient(String userID, itransport.RecipientStruct recipient) {
		log.debug("RecipientLibHandling.insertRecipient() START");
		int count = 0;
		try {
			count = DB_Recipient_Lib.insertRecipient(recipient);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_RecipientInsert(recipient);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(recipient);
				DB_His_Log.logOPECmd(config, "RECP_A", recipient.NAME, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("RecipientLibHandling.insertRecipient() END");

		return count;
	} // end insertRecipient()

	/**
	 * Updates a recipient information based on the name
	 * 
	 * @param userID    The user initiating the action
	 * @param recipient The structure holding recipient information
	 * @return Number of recipients updated
	 */
	public static int updateRecipient(String userID, itransport.RecipientStruct recipient) {
		log.debug("RecipientLibHandling.updateRecipient() START");
		int count = 0;
		try {
			count = DB_Recipient_Lib.updateRecipient(recipient);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_RecipientUpdate(recipient);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(recipient);
				DB_His_Log.logOPECmd(config, "RECP_M", recipient.NAME, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("RecipientLibHandling.updateRecipient() END");

		return count;
	} // end updateRecipient()

	/**
	 * Deletes a recipient
	 * 
	 * @param userID        The user making the transaction
	 * @param recipientName name of recipient to be deleted
	 * @return number of rows deleted
	 */
	public static int deleteRecipient(String userID, String recipientName) {
		log.debug("RecipientLibHandling.deleteRecipient() START");
		int count = 0;
		try {
			count = DB_Recipient_Lib.removeRecipient(recipientName);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_RecipientDelete(recipientName);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "RECP_D", recipientName, "");
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("RecipientLibHandling.deleteRecipient() END");
		return count;
	} // end deleteRecipient

	/**
	 * Inserts a recipient group
	 * 
	 * @param userID         The user initiating the change
	 * @param recipientGroup Recipient group to be added.
	 * @return Number of rows added
	 */
	public static int insertRecipientGroup(String userID, itransport.RecipientGroupStruct recipientGroup) {
		log.debug("RecipientLibHandling.insertRecipientGroup() START");
		int count = 0;
		try {
			count = DB_Recipient_Lib.insertRecipientGroup(recipientGroup);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_RecipientGroupInsert(recipientGroup);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(recipientGroup);
				DB_His_Log.logOPECmd(config, "RGRP_A", recipientGroup.GROUP_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("RecipientLibHandling.insertRecipientGroup() END");

		return count;
	} // end insertRecipientGroup()

	/**
	 * Deletes a recipient group
	 * 
	 * @param userID  User making the transaction
	 * @param groupID The groupID to be deleted.
	 * @return Number of recipients deleted
	 */
	public static int deleteRecipientGroup(String userID, String groupID) {
		log.debug("RecipientLibHandling.deleteRecipientGroup() START");
		int count = 0;
		try {
			count = DB_Recipient_Lib.removeRecipientGroup(groupID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_RecipientGroupDelete(groupID);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "RGRP_D", groupID, "");
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("RecipientLibHandling.deleteRecipientGroup() END");
		return count;
	} // end deleteRecipientGroup

	/**
	 * Removes existing Recipient-group mapping and inserts the list.
	 * 
	 * @param userID user making the transaction
	 * @param rg_lst Structure holding the recipient-group mapping
	 * @return the number of inserted rows
	 */
	public static int updateRecipientGroupMapping(String userID, itransport.RGMappingStruct[] rg_lst) {
		log.debug("RecipientLibHandling.updateRecipientGroupMapping() START");
		int count = 0;

		try {
			count = DB_Recipient_Lib.replaceRecipientGroupMapping(rg_lst);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_RecipientGroupMappingUpdate(rg_lst);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = "";
				for (int i = 0; i < rg_lst.length; i++) {
					logString += LogString.toString(rg_lst[i]);
				}
				DB_His_Log.logOPECmd(config, "GMAPP_U", "", logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("RecipientLibHandling.updateRecipientGroupMapping() END");
		return count;
	} // end updateRecipientGroupMapping()

	public RecipientLibHandling() {
	}

}