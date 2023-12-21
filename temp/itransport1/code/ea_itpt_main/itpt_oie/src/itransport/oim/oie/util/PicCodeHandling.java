package itransport.oim.oie.util;

import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import itransport.ITSPicCodeStruct;
import itransport.PicCodeStruct;
import itransport.ST_VMS_Type;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_PicCode;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: PicCodeHandling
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

public class PicCodeHandling {
	private static Logger log = Logger.getLogger(PicCodeHandling.class);

	private static final int MAX_PIC_CODE_ID = 2000;
	private static final int MAX_PIC_CODE_ID_ST = 1000;

	/**
	 * Returns all entries from DB_PicCode
	 * 
	 * @return A structure containing all entries
	 */
	public static PicCodeStruct[] getConfig() {
		log.debug("PicCodeHandling.getConfig() START");
		PicCodeStruct[] returnStruct = null;
		try {
			returnStruct = DB_PicCode.retrieveAll(Configs.getPIC_CODE_FILE_PATH());
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PicCodeHandling.getConfig() END");

		return returnStruct;
	} // end getConfig()

	/**
	 * Returns all entries from DB_PicCode
	 * 
	 * @return A structure containing all entries
	 */
	public static ITSPicCodeStruct[] getConfigITS(String its_id, String pic_type) {
		log.debug("PicCodeHandling.getConfigITS() START");
		ITSPicCodeStruct[] returnStruct = null;
		try {
			returnStruct = DB_PicCode.retrieveITS(Configs.getPIC_CODE_FILE_PATH(), its_id, pic_type);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PicCodeHandling.getConfig() END");

		return returnStruct;
	} // end getConfig()

	/**
	 * inserts a Pic Code
	 * 
	 * @param userID  The user making the transaction
	 * @param picCode Structure holding the piccode
	 * @return Number of rows inserted
	 */
	public static int insertPicCode(String userID, PicCodeStruct picCode) {
		log.debug("PicCodeHandling.insertPicCode() START");
		int count = 0;
		if (picCode.CODE_ID <= MAX_PIC_CODE_ID) {
			try {
				count = DB_PicCode.insertPicCode(picCode, Configs.getPIC_CODE_FILE_PATH());
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		} else {
			log.debug("Attempted to insert pic Code with ID[" + picCode.CODE_ID + "] larger than max(" + MAX_PIC_CODE_ID
					+ ").");
			// do nothing. count=0 will be returned.
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_PicCodeInsert(picCode);

			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(picCode);
				DB_His_Log.logOPECmd(config, "PICT_A", "" + picCode.CODE_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PicCodeHandling.insertPicCode() END");

		return count;
	} // end insertPicCode

	/**
	 * inserts a Pic Code
	 * 
	 * @param userID  The user making the transaction
	 * @param picCode Structure holding the piccode
	 * @return Number of rows inserted
	 */
	public static int insertPicCodeITS(String userID, ITSPicCodeStruct picCode) {
		log.debug("PicCodeHandling.insertPicCode() START");
		int count = 0;
		int maxPic = 64;

		if (picCode.ITS_ID.equalsIgnoreCase("ST")) {
			maxPic = MAX_PIC_CODE_ID_ST;
		}

		if (picCode.ITS_ID.equalsIgnoreCase("EMAS"))
			maxPic = MAX_PIC_CODE_ID;

		if (picCode.ITS_ID.equalsIgnoreCase("EA"))
			maxPic = MAX_PIC_CODE_ID;

		if (picCode.CODE_ID <= maxPic) {
			try {
				count = DB_PicCode.insertPicCodeITS(picCode, Configs.getPIC_CODE_FILE_PATH());
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		} else {
			log.debug("Attempted to insert pic Code with ID[" + picCode.CODE_ID + "] larger than max(" + maxPic + ").");
			// do nothing. count=0 will be returned.
		}

		if (picCode.ITS_ID.equalsIgnoreCase("ST")) {
			if (picCode.PIC_TYPE.equalsIgnoreCase(ST_VMS_Type.ST_AVMS.toString())) {
				CorbaClientST.OS_LoadBitMap(ST_VMS_Type.ST_AVMS, picCode.CODE_ID, picCode.BITMAP);
			} else if (picCode.PIC_TYPE.equalsIgnoreCase(ST_VMS_Type.ST_EVMS.toString())) {
				CorbaClientST.OS_LoadBitMap(ST_VMS_Type.ST_EVMS, picCode.CODE_ID, picCode.BITMAP);
			} else if (picCode.PIC_TYPE.equalsIgnoreCase(ST_VMS_Type.ST_TMD.toString())) {
				CorbaClientST.OS_LoadBitMap(ST_VMS_Type.ST_TMD, picCode.CODE_ID, picCode.BITMAP);
			} else {
				log.warn("PIC_TYPE " + picCode.PIC_TYPE + "is invalid !!!");
			}
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_PicCodeInsert(picCode);

			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(picCode);
				DB_His_Log.logOPECmd(config, "PICT_A", "" + picCode.CODE_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PicCodeHandling.insertPicCode() END");

		return count;
	} // end insertPicCode

	/**
	 * Modifies pic code
	 * 
	 * @param userID  User making the transcation
	 * @param picCode The pic code to modify
	 * @return Number of rows modified.
	 */
	public static int modifyPicCode(String userID, PicCodeStruct picCode) {
		log.debug("PicCodeHandling.modifyPicCode() START");
		int count = 0;

		if (picCode.CODE_ID <= MAX_PIC_CODE_ID) {
			try {
				count = DB_PicCode.updatePicCode(picCode, Configs.getPIC_CODE_FILE_PATH());
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_PicCodeUpdate(picCode);
			// inform other IWs of the new bitmap
			// picCode.BITMAP

			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(picCode);
				DB_His_Log.logOPECmd(config, "PICT_M", "" + picCode.CODE_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PicCodeHandling.modifyPicCode() END");

		return count;
	} // end modifyPicCode()

	/**
	 * Modifies pic code
	 * 
	 * @param userID  User making the transcation
	 * @param picCode The pic code to modify
	 * @return Number of rows modified.
	 */
	public static int modifyPicCodeITS(String userID, ITSPicCodeStruct picCode) {
		log.debug("PicCodeHandling.modifyPicCode() START");
		int count = 0;

		int maxPic = 64;

		if (picCode.ITS_ID.equalsIgnoreCase("EMAS"))
			maxPic = MAX_PIC_CODE_ID;

		if (picCode.CODE_ID <= maxPic) {

			if (picCode.ITS_ID.equalsIgnoreCase("ST")) {
				maxPic = MAX_PIC_CODE_ID_ST;
				if (picCode.PIC_TYPE.equalsIgnoreCase("AVMS")) {
					count = CorbaClientST.OS_LoadBitMap(ST_VMS_Type.ST_AVMS, picCode.CODE_ID, picCode.BITMAP);
				} else if (picCode.PIC_TYPE.equalsIgnoreCase("EVMS")) {
					count = CorbaClientST.OS_LoadBitMap(ST_VMS_Type.ST_EVMS, picCode.CODE_ID, picCode.BITMAP);
				} else if (picCode.PIC_TYPE.equalsIgnoreCase("TMD")) {
					count = CorbaClientST.OS_LoadBitMap(ST_VMS_Type.ST_TMD, picCode.CODE_ID, picCode.BITMAP);
				} else {
					log.warn("PIC_TYPE " + picCode.PIC_TYPE + " is invalid");
					return GlobalVars.RETURN_FAILED;
				}
				if (count != GlobalVars.RETURN_SUCCESS) {
					return GlobalVars.RETURN_FAILED;
				}
			}

			try {
				count = DB_PicCode.updatePicCodeITS(picCode, Configs.getPIC_CODE_FILE_PATH());
			} catch (Exception e) {
				ErrorHandling.DBError(e);
				return GlobalVars.RETURN_FAILED;
			}
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_PicCodeUpdate(picCode);
			// inform other IWs of the new bitmap
			// picCode.BITMAP

			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = LogString.toString(picCode);
				DB_His_Log.logOPECmd(config, "PICT_M", "" + picCode.CODE_ID, logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PicCodeHandling.modifyPicCode() END");

		return count;
	} // end modifyPicCode()

	/**
	 * Deletes piccode
	 * 
	 * @param userID User making the transaction
	 * @param codeID Code to be deleted
	 * @return number of rows deleted
	 */
	public static int deletePicCode(String userID, short codeID) {
		log.debug("PicCodeHandling.deletePicCode() START");
		int count = 0;
		try {
			count = DB_PicCode.removePicCode(codeID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_PicCodeDelete(codeID);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "PICT_D", "" + codeID, "");
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PicCodeHandling.deletePicCode() END");
		return count;
	} // end deletePicCode

	/**
	 * Deletes piccode
	 * 
	 * @param userID User making the transaction
	 * @param codeID Code to be deleted
	 * @return number of rows deleted
	 */
	public static int deletePicCodeITS(String userID, ITSPicCodeStruct picCode) {
		log.debug("PicCodeHandling.deletePicCodeITS() START");
		int count = 0;
		try {
			count = DB_PicCode.removePicCodeITS(picCode.CODE_ID, picCode.ITS_ID, picCode.PIC_TYPE);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_PicCodeDelete(picCode);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "PICT_D", "" + picCode.CODE_ID, picCode.ITS_ID + picCode.PIC_TYPE);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("PicCodeHandling.deletePicCode() END");
		return count;
	} // end deletePicCodeITS

	/**
	 * Update pic code slot status
	 * 
	 * @param userID  User making the transcation
	 * @param picCode The pic code to modify
	 * @return Number of rows modified.
	 */
	public static int updatePicSlotStatusITS(short codeID, String itsID, String picTYPE, short ack_code) {
		log.debug("PicCodeHandling.updatePicSlotStatusITS() START");
		int count = 0;

		try {
			count = DB_PicCode.updateSlotStatusITS(codeID, itsID, picTYPE, ack_code);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) {
			// Signal other CCMs
			ITSPicCodeStruct[] picCode = null;

			picCode = getPICCodeITS(itsID, picTYPE, codeID);

			CorbaEventChannel.sendToAllCCM_PicCodeUpdate(picCode[0]);
			// inform other IWs of the new status

		}
		log.debug("PicCodeHandling.updatePicSlotStatusITS() END");

		return count;
	} // end updatePicSlotStatusITS()

	// cmd id created by IW,=="STAVMS/STTMD" + "_" + "CodeID" + <time value>
	public static boolean isVMSPICSlotCommand(String cmd_id) {
		return cmd_id.startsWith(ST_VMS_Type.ST_AVMS.toString()) || cmd_id.startsWith(ST_VMS_Type.ST_EVMS.toString())
				|| cmd_id.startsWith(ST_VMS_Type.ST_TMD.toString());
	}

	/**
	 * when get an ack from ST for a cmd (this cmd must be part of an PIC code slot
	 * deploy)
	 * 
	 * @param cmd_id   String
	 * @param ack_code int
	 * @return int
	 */
	public static int handleSTAck(String cmd_id, int ack_code) {
		log.debug("PicCodeHandling.handleSTAck() Start, CMD ID=" + cmd_id + ", Ack Code=" + ack_code);
		String vms, codeID;

		StringTokenizer st = new StringTokenizer(cmd_id, "_");
		if (st.countTokens() < 3)
			return GlobalVars.RETURN_FAILED;
		else {
			vms = st.nextToken();
			codeID = st.nextToken();
		}

		String picType = "";
		if (vms.startsWith(ST_VMS_Type.ST_AVMS.toString())) {
			picType = ST_VMS_Type.ST_AVMS.toString();

		} else if (vms.startsWith(ST_VMS_Type.ST_EVMS.toString())) {
			picType = ST_VMS_Type.ST_EVMS.toString();

		} else if (vms.startsWith(ST_VMS_Type.ST_TMD.toString())) {
			picType = ST_VMS_Type.ST_TMD.toString();
		}
		short iCodeID = Short.parseShort(codeID.trim());

		log.debug("PicCodeHandling.handleSTAck(), PIC Type =" + picType + ", PIC Code = " + iCodeID + ", Ack Code="
				+ ack_code);

		updatePicSlotStatusITS(iCodeID, "ST", picType, (short) ack_code);

		log.debug("PicCodeHandling.handleSTAck() End, CMD ID=" + cmd_id + ", Ack Code=" + ack_code);

		return GlobalVars.RETURN_SUCCESS;

	}

	/**
	 * Returns one pic vms from DB_PicCode
	 * 
	 * @return A structure containing one entries
	 */
	public static ITSPicCodeStruct[] getPICCodeITS(String its_id, String pic_type, short codeID) {
		log.debug("PicCodeHandling.getPICCodeITS() START");
		ITSPicCodeStruct[] returnStruct = null;
		try {
			returnStruct = DB_PicCode.retrievePicCodeITS(Configs.getPIC_CODE_FILE_PATH(), its_id, pic_type, codeID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("PicCodeHandling.getPICCodeITS() END");

		return returnStruct;
	} // end getPICCodeITS()

}
