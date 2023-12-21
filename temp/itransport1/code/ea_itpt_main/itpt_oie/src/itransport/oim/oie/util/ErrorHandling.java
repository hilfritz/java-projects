package itransport.oim.oie.util;

import java.util.Calendar;
import java.util.GregorianCalendar;

import org.apache.log4j.Logger;
import org.omg.CORBA.BAD_PARAM;

import itransport.oim.oie.alarm.InitAlarm;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alert.InitAlert;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.pmcs.PMCSMeasure;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is the central point of error handling. In case of
 * error of any CORBA exception of a interface, it will set corresponding system
 * ID status to BAD and do required logic flow
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 * @see SystemStatusHandling
 */

public class ErrorHandling {
	private static Logger log = Logger.getLogger(ErrorHandling.class);

	/** handle all corba init exception */
	public static void CorbaClientInitError(String system_id, String msg) {
		// 1 print error msg, 2 notify all iw
		SystemStatusHandling.statusChangedToBad(system_id, msg);
	}

	/** handle all database exception */
	public static void DBError(Exception e) {
		log.error("Database Error", e);
	}

	public static void DBError(String comment, Exception e) {
		log.warn(comment, e);
	}

	/** handle all database exception */
	public static void DBError_FB(Exception e) {
		log.warn("FB Database Error", e);
	}

	public static void DB_ModeSwitchError(Exception e) {
		log.warn(e.getMessage(), e);
	}

	public static void EMASCorbaReady() {
		SystemStatusHandling.EMASInterfaceReady();
	}

	/** handle all Corba exception for emas */
	public static void EMASCorbaError(Exception e) {
		log.warn("EMAS error", e);
		SystemStatusHandling.EMASInterfaceError(e.getMessage());
	}

	public static void EMASCorbaError(String comment, Exception e) {
		SystemStatusHandling.EMASInterfaceError(comment + "," + e.getMessage());
		log.error(comment, e);
	}

	public static void EMASCorbaException(Exception e) {
		log.warn("EMAS exception", e);
	}

	public static void EMAS2CorbaReady() {
		log.debug("ErrorHandling.EMAS2CorbaReady() Start");
		SystemStatusHandling.EMASInterface2Ready();

//		if (GlobalVars.isFallbackMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_PLATFORM
//				&& !InitIR.gotIRSuccessFromEMAS2()) {
//			// when switch from platform to fallback
//			log.debug("ErrorHandling.EMAS2CorbaReady(), To Get IR From EMAS2");
//			IRHandling.initCurrentIRBufferFromEMAS2();
//		}

		if (InitAlarm.needInitEMASAlarm()) {
			log.debug("ErrorHandling.EMAS2CorbaReady(), To Get EMAS Alarm From EMAS2");
			if (InitAlarm.iniEMASAlarmFromEMAS2()) {
				log.debug("ErrorHandling.EMAS2CorbaReady(), Get EMAS Alarm Successed");
				InitAlarm.setNeedInitEMASAlarm(false);
			} else {
				log.error("ErrorHandling.EMAS2CorbaReady(), Get EMAS Alarm Failed");
				InitAlarm.setNeedInitEMASAlarm(true);
			}
		}

		if (InitAlert.needInitEMASAlert()) {
			log.debug("ErrorHandling.EMAS2CorbaReady(), To Get EMAS Alert From EMAS2");
			if (InitAlert.initFromEMAS2()) {
				log.debug("ErrorHandling.EMAS2CorbaReady(), Get EMAS Alert Successed");
				InitAlert.setNeedInitEMASAlert(false);
			} else {
				log.error("ErrorHandling.EMAS2CorbaReady(), Get EMAS Alert Failed");
				InitAlert.setNeedInitEMASAlert(true);
			}
		}

		// added Oct. 18, 2004--CG, To fill the gap of PMCS and Trffic Measure
		// only for platform
		if (GlobalVars.isPlatformMode()) {
			if (PMCSMeasure.needReadFromEMAS2()) { // PMCS
				log.debug("ErrorHandling.EMAS2CorbaReady(), To Read PMCS From EMAS2");
				if (GlobalVars.RETURN_SUCCESS == PMCSMeasure.readPMCSFromEMAS2()) {
					log.debug("ErrorHandling.EMAS2CorbaReady(), Read PMCS Success");
				} else {
					log.error("ErrorHandling.EMAS2CorbaReady(), Read PMCS Failed");
				}
			}

			// //////////////// Obsolete version 6.11
			// ///////////////////////////
			/*
			 * if (TrafficMeasure_GapFiller.needReadFromEMAS2()) { //Traffic Measure
			 * log.debug(
			 * "ErrorHandling.EMAS2CorbaReady(), To Read Traffic Measure From EMAS2" ); if
			 * (GlobalVars.RETURN_SUCCESS ==
			 * TrafficMeasure_GapFiller.readTrafficMeasureFromEMAS2()) { log.debug
			 * ("ErrorHandling.EMAS2CorbaReady(), Read Traffic Measure Success" ); } else {
			 * log.error( "ErrorHandling.EMAS2CorbaReady(), Read Traffic Measure Failed"); }
			 * }
			 */
			// ///////////////////////////////////////////////////////////////////

		}
		// added Oct. 18, 2004--end
		log.debug("ErrorHandling.EMAS2CorbaReady() End");
	}

	/** handle all Corba exception for emas2 */
	public static void EMAS2CorbaError(Exception e) {
		SystemStatusHandling.EMASInterface2Error("EMAS Interface2 Corba Error " + e.getMessage());
		log.error("EMAS2CorbaError", e);
	}

	public static void EMAS2CorbaError(String comment, Exception e) {
		SystemStatusHandling.EMASInterface2Error("EMAS Interface2 Corba Error " + comment + "," + e.getMessage());
		log.error("EMAS2CorbaError", e);
	}

	/**
	 * handle all Corba exception for EA RP147 EA Interface 14/12/2010 Steria MTAN
	 */
	public static void EACorbaError(Exception e) {
		SystemStatusHandling.EA_Interface_Error("EA Interface Corba Error " + e.getMessage());
		log.error("EACorbaError", e);
	}

	public static void EACorbaException(Exception e) {
		log.error("EACorbaException", e);
	}

	public static void GLIDECorbaReady() {
		SystemStatusHandling.GLIDEInterfaceReady();

		if (InitAlarm.needInitGlideAlarm()) {
			log.debug("ErrorHandling.GLIDECorbaReady(), To Get GLIDE Alarm");
			if (InitAlarm.initFromGlide()) {
				log.debug("ErrorHandling.GLIDECorbaReady(), Get Glide Alarm Successed");
				InitAlarm.setNeedInitGlideAlarm(false);
			} else {
				log.debug("ErrorHandling.GLIDECorbaReady(), Get Glide Alarm Failed");
				InitAlarm.setNeedInitGlideAlarm(true);
			}
		}

		if (InitAlert.needInitGlideAlert()) {
			log.debug("ErrorHandling.GLIDECorbaReady(), To Get Glide Alert");
			if (InitAlert.initFromGlide()) {
				log.debug("ErrorHandling.GLIDECorbaReady(), Get Glide Alert Successed");
				InitAlert.setNeedInitGlideAlert(false);
			} else {
				log.debug("ErrorHandling.GLIDECorbaReady(), Get Glide Alert Failed");
				InitAlert.setNeedInitGlideAlert(true);
			}
		}
	}

	/** handle all Corba error for glide */
	public static void GLIDECorbaError(Exception e) {
		SystemStatusHandling.GLIDEInterfaceError(e.getMessage());
		log.error("GLIDECorbaError", e);
	}

	public static void GLIDECorbaError(String comment, Exception e) {
		SystemStatusHandling.GLIDEInterfaceError(comment + "," + e.getMessage());
		log.error("GLIDECorbaError:" + comment, e);
	}

	public static void GLIDECorbaException(Exception e) {
		log.error("GLIDECorbaException", e);
	}

	/** handle all Corba error for IW */
	public static void IWCorbaError(Exception e, String iw_id) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.statusChangedToBad(iw_id, e.getMessage());
		log.error("IWCorbaError, id=" + iw_id, e);
	}

	public static void IWCorbaError(String comment, Exception e, String iw_id) {
		// 1 print comment+error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.statusChangedToBad(iw_id, comment + "," + e.getMessage());
		log.error("IWCorbaError, id=" + iw_id + ", comment=" + comment, e);
	}

	public static void DEMCorbaReady() {
		SystemStatusHandling.statusChangedToGood(System_ID.DEM, "DEM Corba Ready");
	}

	public static void UMHInterfaceCorbaReady() {
		SystemStatusHandling.statusChangedToGood(System_ID.UMH_INTERFACE, "UMH Interface Corba Ready");
		if (SystemStatusHandling.isUMHStatusGood()) {
			TechAlarmHandling.setAllFlagsToWait();
		}
	}

	/** handle all Corba error for DEM */
	public static void DEMCorbaError(Exception e) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.statusChangedToBad(System_ID.DEM, e.getMessage());
		// so the simulate and inference module
		SystemStatusHandling.statusChangedToBad(System_ID.SIMULATE,
				"Simulate Module Supposed Down Due To DEM CorbaError");
		SystemStatusHandling.statusChangedToBad(System_ID.TEM, "TEM Module Supposed Down Due To DEM CorbaError");
		log.error("DEMCorbaError", e);
	}

	public static void DEMCorbaError(String comment, Exception e) {
		// 1 print comment+error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.statusChangedToBad(System_ID.DEM, comment + "," + e.getMessage());
		// so the simulate and inference module
		SystemStatusHandling.statusChangedToBad(System_ID.SIMULATE,
				"Simulate Module Supposed Down Due To DEM CorbaError");
		SystemStatusHandling.statusChangedToBad(System_ID.TEM, "TEM Module Supposed Down Due To DEM CorbaError");
		log.error("DEMCorbaError", e);
	}

	/** handle all Corba event exception */
	public static void CorbaEventError(Exception e) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		log.warn(e.getMessage(), e);
	}

	/** handle all error return from EMAS interface2 */
	public static void OracleServiceError(int errCode) {
		log.error("Oracle Error Code:" + errCode);
	}

	public static void MiscError(Exception e) {
		log.error(e.getMessage(), e);
	}

	public static void MiscError(String comment, Exception e) {
		log.error(comment, e);
	}

	/**
	 * Obtains the error log file for EMAS DB Sync. note that this file changes
	 * monthly.
	 * 
	 * @return File name for EMAS DB Sync Error Log
	 */
	public static String getEMASDBSyncErrorFile() {
		GregorianCalendar calendar = new GregorianCalendar();
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1; // month Jan starts from
														// 0.
		// create file name
		String sPath = Configs.getEMAS_ERROR_FILE_PATH();
		String sPrefix = Configs.getEMAS_ERROR_FILE_PREFIX();
		String sYear = Utilities.convertToString(year, 4);
		String sMonth = Utilities.convertToString(month, 2);
		String sExt = Configs.getEMAS_ERROR_FILE_EXTENSION();

		String fileName = sPath + sPrefix + "_" + sYear + "_" + sMonth + "_" + sExt;
		return fileName;
	} // end getEMASDBSyncErrorFile()

	/**
	 * Obtains the error log file for EMAS DB Sync. note that this file changes
	 * monthly.
	 * 
	 * @return File name for EMAS DB Sync Error Log
	 */
	public static String getEADBSyncErrorFile() {
		GregorianCalendar calendar = new GregorianCalendar();
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1; // month Jan starts from
														// 0.
		// create file name
		String sPath = Configs.getEA_ERROR_FILE_PATH();
		String sPrefix = Configs.getEA_ERROR_FILE_PREFIX();
		String sYear = Utilities.convertToString(year, 4);
		String sMonth = Utilities.convertToString(month, 2);
		String sExt = Configs.getEA_ERROR_FILE_EXTENSION();

		String fileName = sPath + sPrefix + "_" + sYear + "_" + sMonth + "_" + sExt;
		return fileName;
	} // end getEMASDBSyncErrorFile()

	/**
	 * Failure log for EMAS database synchronisation. This will be logged to a file
	 * that is changed monthly. Each log record will be timestamped.
	 * 
	 * @param userProfile User profile of user making the transaction
	 * @param operation   The operation that was attempted. Will be according to ICD
	 * @param message     Any other details
	 */
	public static void EMAS_DBSync_Error(UserProfile userProfile, String operation, String message) {
		GregorianCalendar calendar = new GregorianCalendar();
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1; // month Jan starts from
														// 0.
		int day = calendar.get(Calendar.DATE);
		String fileName = getEMASDBSyncErrorFile();

		StringBuffer sb = new StringBuffer();

		sb.append("[" + Utilities.convertToString(year, 4) + "/" + Utilities.convertToString(month, 2) + "/"
				+ Utilities.convertToString(day, 2) + " "
				+ Utilities.convertToString(calendar.get(Calendar.HOUR_OF_DAY), 2) + ":"
				+ Utilities.convertToString(calendar.get(Calendar.MINUTE), 2) + ":"
				+ Utilities.convertToString(calendar.get(Calendar.SECOND), 2) + "] ");
		// write user info
		if (userProfile != null) {
			StringBuffer sbZone = new StringBuffer();
			byte[] zoneID = userProfile.getZoneID();
			for (int i = 0; i < zoneID.length; i++) {
				sbZone.append("[" + zoneID[i] + "]");
			}
			sb.append("< UserID=" + userProfile.getUserID() + " ZoneID=" + sbZone.toString() + " IWID="
					+ userProfile.getIwID() + " >");
		} else {
			sb.append("<No user info available>");
		}
		// write operation and message
		sb.append("Failed operation=<" + operation + "> Message=<" + message + ">");
		String[] list = new String[1];
		list[0] = sb.toString();
		Utilities.logToFile(fileName, true, list);
	} // end EMASDBError()

	/**
	 * Failure log for EA database synchronisation. This will be logged to a file
	 * that is changed monthly. Each log record will be timestamped.
	 * 
	 * @param userProfile User profile of user making the transaction
	 * @param operation   The operation that was attempted. Will be according to ICD
	 * @param message     Any other details
	 */
	public static void EA_DBSync_Error(UserProfile userProfile, String operation, String message) {
		GregorianCalendar calendar = new GregorianCalendar();
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1; // month Jan starts from
														// 0.
		int day = calendar.get(Calendar.DATE);
		String fileName = getEADBSyncErrorFile();

		StringBuffer sb = new StringBuffer();

		sb.append("[" + Utilities.convertToString(year, 4) + "/" + Utilities.convertToString(month, 2) + "/"
				+ Utilities.convertToString(day, 2) + " "
				+ Utilities.convertToString(calendar.get(Calendar.HOUR_OF_DAY), 2) + ":"
				+ Utilities.convertToString(calendar.get(Calendar.MINUTE), 2) + ":"
				+ Utilities.convertToString(calendar.get(Calendar.SECOND), 2) + "] ");
		// write user info
		if (userProfile != null) {
			StringBuffer sbZone = new StringBuffer();
			byte[] zoneID = userProfile.getZoneID();
			for (int i = 0; i < zoneID.length; i++) {
				sbZone.append("[" + zoneID[i] + "]");
			}
			sb.append("< UserID=" + userProfile.getUserID() + " ZoneID=" + sbZone.toString() + " IWID="
					+ userProfile.getIwID() + " >");
		} else {
			sb.append("<No user info available>");
		}
		// write operation and message
		sb.append("Failed operation=<" + operation + "> Message=<" + message + ">");
		String[] list = new String[1];
		list[0] = sb.toString();
		Utilities.logToFile(fileName, true, list);
	} // end EADBError()

	public static void UMHCorbaError(Exception e) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.UMHInterfaceError("UMH Interface1 Corba Error " + e.getMessage());
		TechAlarmHandling.setAllFlagsToError();
		ReadingAlarmHandling.setAllFlagsToError();
	}

	public static void UMHCorbaError(String comment, Exception e) {
		SystemStatusHandling.UMHInterfaceError(comment + e.getMessage());
		TechAlarmHandling.setAllFlagsToError();
		ReadingAlarmHandling.setAllFlagsToError();
	}

	// added by Wang Dongyun on 01/03/2005
	public static void KPECorbaError(Exception e) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.KPEInterfaceError("KPE Interface1 Corba Error " + e.getMessage());
	}

	//
	public static void KPEInterfaceCorbaReady() {
		SystemStatusHandling.KPEInterfaceReady("KPE Interface1 Corba Ready");
	}

	// added by August 2006 Yang xiaobo
	public static void STCorbaError(Exception e) {
		log.error("ST Interface Error :", e);
		if (e instanceof BAD_PARAM) {
			return;
		}
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		SystemStatusHandling.STInterfaceError("ST Interface1 Corba Error " + e.getMessage());
	}

	public static void STCorbaException(Exception e) {
		log.error("ST Interface Exception :", e);
	}

	//
	public static void STInterfaceCorbaReady() {
		SystemStatusHandling.STInterfaceReady("ST Interface1 Corba Ready Start");

		// when switch from platform to fallback
//		if (GlobalVars.isFallbackMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_PLATFORM
//				&& !InitIR.gotIRSuccessFromST()) {
//			log.debug("STInterfaceCorbaReady(), To Get IR From Short Tunnel");
//			IRHandling.initCurrentIRBufferFromST();
//		}

		if (/*
			 * (GlobalVars.isFallbackMode() && GlobalVars.getPreviousRunningMode() ==
			 * GlobalVars.MODE_FALLBACK) ||
			 */(GlobalVars.isPlatformMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_PLATFORM)) {
			log.debug("STInterfaceCorbaReady(), To Send out All Open ST IR");
			IRHandling.sendAllSTIRToST();
		}

		// if we switch mode from fallback to platform (F2P) we need restore
		// some data from FB database
		if (GlobalVars.isPlatformMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_FALLBACK) {
			log.debug("ErrorHandling.STInterfaceCorbaReady(), To Inform ST Interface get VMS Message from ST");
			CorbaClientST.OS_VMSlibrary_GetUpdate_F2P();

		}

		SystemStatusHandling.STInterfaceReady("ST Interface1 Corba Ready End");

	}

	/**
	 * Failure log for ST database synchronisation. This will be logged to a file
	 * that is changed monthly. Each log record will be timestamped.
	 * 
	 * @param userProfile User profile of user making the transaction
	 * @param operation   The operation that was attempted. Will be according to ICD
	 * @param message     Any other details
	 */
	public static void ST_DBSync_Error(UserProfile userProfile, String operation, String message) {
		GregorianCalendar calendar = new GregorianCalendar();
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1; // month Jan starts from
														// 0.
		int day = calendar.get(Calendar.DATE);
		String fileName = getSTDBSyncErrorFile();

		StringBuffer sb = new StringBuffer();

		sb.append("[" + Utilities.convertToString(year, 4) + "/" + Utilities.convertToString(month, 2) + "/"
				+ Utilities.convertToString(day, 2) + " "
				+ Utilities.convertToString(calendar.get(Calendar.HOUR_OF_DAY), 2) + ":"
				+ Utilities.convertToString(calendar.get(Calendar.MINUTE), 2) + ":"
				+ Utilities.convertToString(calendar.get(Calendar.SECOND), 2) + "] ");
		// write user info
		if (userProfile != null) {
			StringBuffer sbZone = new StringBuffer();
			byte[] zoneID = userProfile.getZoneID();
			for (int i = 0; i < zoneID.length; i++) {
				sbZone.append("[" + zoneID[i] + "]");
			}
			sb.append("< UserID=" + userProfile.getUserID() + " ZoneID=" + sbZone.toString() + " IWID="
					+ userProfile.getIwID() + " >");
		} else {
			sb.append("<No user info available>");
		}
		// write operation and message
		sb.append("Failed operation=<" + operation + "> Message=<" + message + ">");
		String[] list = new String[1];
		list[0] = sb.toString();
		Utilities.logToFile(fileName, true, list);
	} // end STDBError()

	/**
	 * Obtains the error log file for ST DB Sync. note that this file changes
	 * monthly.
	 * 
	 * @return File name for ST DB Sync Error Log
	 */
	public static String getSTDBSyncErrorFile() {
		GregorianCalendar calendar = new GregorianCalendar();
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1; // month Jan starts from
														// 0.

		// create file name
		String sPath = Configs.getST_ERROR_FILE_PATH();
		String sPrefix = Configs.getST_ERROR_FILE_PREFIX();
		String sYear = Utilities.convertToString(year, 4);
		String sMonth = Utilities.convertToString(month, 2);
		String sExt = Configs.getST_ERROR_FILE_EXTENSION();

		String fileName = sPath + sPrefix + "_" + sYear + "_" + sMonth + "_" + sExt;
		return fileName;
	} // end getSTDBSyncErrorFile()

	// //////////////////////////////ver ERS -> Error Handling//////////////////
	public static void ERSCorbaError(Exception e) {
		SystemStatusHandling.ERSInterfaceError("ERS Interface1 Corba Error " + e.getMessage());
	}

	public static void ERSInterfaceCorbaReady() {
		SystemStatusHandling.ERSInterfaceReady("ERS Interface1 Corba Ready");
	}

	// //////////////////////////////end ERS ///////////////////////////////////

	public static void EAInterfaceCorbaReady() {
		log.debug("EAInterfaceCorbaReady() START. Assume EA Link is up");
		SystemStatusHandling.EA_Interface_Ready();
		log.debug("EAInterfaceCorbaReady() END");
	}

}
