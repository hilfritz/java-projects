package itransport.oim.oie.util.logging;

import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.HistCmdLogForViewing;
import itransport.HistEqpCmdLogStruct;
import itransport.HistIrCmdLogStruct;
import itransport.HistOpeCmdLogStruct;
import itransport.HistPPCmdLogStruct;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: LogHandling
 * </p>
 * <p>
 * Description: Handles General Logging functions requested
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */

public class LogHandling {
	private static Logger log = Logger.getLogger(LogHandling.class);

	public static final String TYPE_MANUAL = "MANUAL_CTRL";
	public static final String TYPE_MISCELLANEOUS = "MISC";
	public static final String TYPE_IRHANDLING = "HANDLE_IR";
	public static final String TYPE_ACTIVATEIP = "ACTIVATE_IP";
	public static final String TYPE_PPCONFIG = "CONFIG_PP";
	public static final String TYPE_ACTIVATEPP = "ACTIVATE_PP";
	public static final String TYPE_RELEASEPP = "RELEASE_PP";

	public static final String DELIMETER = ",";

	/**
	 * Requests for all logs done by userID, within a date range, and with the
	 * filter types. Note that filter type is a string concat of filtertypes, and
	 * thus, will need to be checked for each one, adding to a vector
	 * 
	 * @param startDate  Start Date
	 * @param endDate    End Date
	 * @param userID     userID of logs to be retrieved. If "", requests for all
	 *                   users
	 * @param filterType a string concat of the types of logs to be returned.
	 * @return A structure array of the viewing logs
	 */
	public static HistCmdLogForViewing[] getLogs(long startDate, long endDate, String userID, String filterType) {
		HistCmdLogForViewing[] returnStruct = null;
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

		if (filterType.indexOf(TYPE_MANUAL) != -1) { // occurs in filterType
			vtr.addAll(vtr.size(), getManualLogs(startDate, endDate, userID));

		}
		if (filterType.indexOf(TYPE_MISCELLANEOUS) != -1) { // occurs in
															// filterType
			vtr.addAll(vtr.size(), getMiscLogs(startDate, endDate, userID));

		}
		if (filterType.indexOf(TYPE_IRHANDLING) != -1) { // occurs in filterType
			vtr.addAll(vtr.size(), getIRHandlingLogs(startDate, endDate, userID));

		}
		if (filterType.indexOf(TYPE_ACTIVATEIP) != -1) { // occurs in filterType
			vtr.addAll(vtr.size(), getActivateIPLogs(startDate, endDate, userID));

		}
		if (filterType.indexOf(TYPE_PPCONFIG) != -1) { // occurs in filterType
			vtr.addAll(vtr.size(), getPPConfigLogs(startDate, endDate, userID));

		}
		if (filterType.indexOf(TYPE_ACTIVATEPP) != -1) { // occurs in filterType
			vtr.addAll(vtr.size(), getActivatePPLogs(startDate, endDate, userID));
		}
		if (filterType.indexOf(TYPE_RELEASEPP) != -1) { // occurs in filterType
			vtr.addAll(vtr.size(), getReleasePPLogs(startDate, endDate, userID));
		}

		// convert consolidated vector into the required array
		if (vtr.size() != 0) {
			returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
		} else {
			returnStruct = new HistCmdLogForViewing[0];
		}
		return returnStruct;
	} // end getLogs()

	private static Vector<HistCmdLogForViewing> getManualLogs(long startDate, long endDate, String userID) {

		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getManualLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getManualLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	} // end getManualLogs()

	private static Vector<HistCmdLogForViewing> getMiscLogs(long startDate, long endDate, String userID) {

		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getMiscLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getMiscLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	} // end getMiscLogs()

	private static Vector<HistCmdLogForViewing> getIRHandlingLogs(long startDate, long endDate, String userID) {
		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getIRHandlingLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getIRHandlingLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	} // end getIRHandlingLogs()

	private static Vector<HistCmdLogForViewing> getActivateIPLogs(long startDate, long endDate, String userID) {
		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getActivateIPLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getActivateIPLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	} // end getActivateIPLogs()

	private static Vector<HistCmdLogForViewing> getPPConfigLogs(long startDate, long endDate, String userID) {
		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getPPConfigLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getPPConfigLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	} // end getPPConfigLogs()

	private static Vector<HistCmdLogForViewing> getActivatePPLogs(long startDate, long endDate, String userID) {
		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getActivatePPLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getActivatePPLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	} // end getActivatePPLogs()

	private static Vector<HistCmdLogForViewing> getReleasePPLogs(long startDate, long endDate, String userID) {
		HistCmdLogForViewing[] structList = null;
		try {
			if (userID.equals("")) {
				structList = DB_His_Log.getReleasePPLogs(startDate, endDate);
			} else {
				structList = DB_His_Log.getReleasePPLogs(startDate, endDate, userID);
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		// return as a vector of HistCmdLogForViewing
		Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
		if (structList != null) {
			for (int i = 0; i < structList.length; i++) {
				vtr.add(structList[i]);
			}
		}
		return vtr;
	}

	/**
	 * Logs operator command
	 * 
	 * @param userID        User IF
	 * @param commandType   Type of command
	 * @param commandDetail Detail description
	 * @return true if successful
	 */
	public static boolean logOprCmd(String userID, String commandType, String commandDetail) {
		log.debug("LogHandling.logOprCmd() START");
		UserProfile config = UserLogHandling.retrieveUserProfile(userID);
		if (config != null) {
			DB_His_Log.logOPECmd(config, commandType, "", commandDetail);
		} else {
			log.debug("Unable to get user configuration.");
			return false;
		}
		log.debug("LogHandling.logOprCmd() END");
		return true;
	} // end logOprCmd()

	public static boolean logOprCmd(HistOpeCmdLogStruct[] list) {
		if (list.length == DB_His_Log.logOPECmd(list)) {
			return true;
		} else {
			return false;
		}
	} // end logOprCmd()

	public static boolean logEqtCmd(HistEqpCmdLogStruct[] list) {
		if (list.length == DB_His_Log.logEqpCmd(list)) {
			return true;
		} else {
			return false;
		}
	} // end logEqtCmd()

	public static boolean logIRCmd(HistIrCmdLogStruct[] list) {
		if (list.length == DB_His_Log.logIRCmd(list)) {
			return true;
		} else {
			return false;
		}
	} // end logIRCmd()

	public static boolean logPPCmd(HistPPCmdLogStruct[] list) {
		if (list.length == DB_His_Log.logPPCmd(list)) {
			return true;
		} else {
			return false;
		}
	} // end logPPCmd()

	public LogHandling() {
	}

}
