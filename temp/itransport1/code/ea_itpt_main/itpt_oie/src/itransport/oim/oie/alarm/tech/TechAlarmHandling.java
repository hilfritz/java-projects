package itransport.oim.oie.alarm.tech;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_ERS;
import itransport.Tech_Alarm_GLIDE;
import itransport.Tech_Alarm_Itpt;
import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_ST;
import itransport.Tech_Alarm_TTDThreshold;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Tech_Alarm;
import itransport.oim.oie.db.his.umh.DB_Hist_UMH_Callin_Tech_Alarm;
import itransport.oim.oie.db.ope.DB_EAC_Sys_Health_Mapping;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The entry point of technical alarm handling
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 * 
 */

public class TechAlarmHandling {
	private static Logger log = Logger.getLogger(TechAlarmHandling.class);
	private static Tech_Alarm_Buffer _buffer = Tech_Alarm_Buffer.getInstance();

	/**
	 * 8.3.5.1 OIE receives a EA technical alarm
	 * 
	 * @param alarm Tech_Alarm_EA_Item
	 * @return int
	 */
	public static int handleNew(Tech_Alarm_EA_Item alarm) {
		log.info("TechAlarmHandling.handleNew() Start, EA Alarm=" + alarm.toString().replace("\n", ""));
		int ret;

		if (!alarm.passFilter()) {
			log.debug("Alarm Filtered for Alarm ID=" + alarm.getID());
			return GlobalVars.RETURN_SUCCESS;
		}

		Tech_Alarm_Base old = _buffer.get(alarm.getID());
		if (old != null) { // found in buffer
			_buffer.delete(alarm.getID());
			old.deleteFromDB();
		}

		ret = handleNewReal(alarm);

		log.info("TechAlarmHandling.handleNew() End, EA Alarm ID=" + alarm.getID());
		return ret;
	}

	public static int handleEAAckAlarm(Tech_Alarm_EA_Item alarm) {
		log.info("TechAlarmHandling.handleEAAckAlarm() Start, EA Alarm=" + alarm.toString().replace("\n", ""));

		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return GlobalVars.RETURN_SUCCESS;
		}

		Tech_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) { // not found in buffer
			log.info("TechAlarmHandling.handleEAAckAlarm() alarmID =" + alarm.getID());
			alarm.setAckTime(alarm.getDetectionTime());
			alarm.setGISFlag();
			_buffer.add(alarm);

			if (!alarm.saveToDB()) {
				log.warn("TechAlarmHandling.handleEAAckAlarm saveToDBFails. alarmID =" + alarm.getID());
				return GlobalVars.RETURN_FAILED;
			}

			if (!alarm.sendToAllCCMs()) {
				log.warn("TechAlarmHandling.handleEAAckAlarm send to CCM fails. alarmID =" + alarm.getID());
			}

		} else {
			alarm.setGISFlag();
		}
		log.info("TechAlarmHandling.handleEAAckAlarm() End, EA Alarm ID=" + alarm.getID());
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * 8.3.5.1 OIE receives a EMAS technical alarm
	 * 
	 * @param alarm Tech_Alarm_EMAS_Item
	 * @return int
	 */
	public static int handleNew(Tech_Alarm_EMAS_Item alarm) {
		log.info("TechAlarmHandling.handleNew() Start, EMAS Alarm=" + alarm.toString().replace("\n", ""));
		int ret;

		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return GlobalVars.RETURN_SUCCESS;
		}

		Tech_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) { // not found in buffer
			ret = handleNewReal(alarm);
		} else {
			ret = handleNewDuplicate(old, alarm);
		}
		log.info("TechAlarmHandling.handleNew() End, Alarm ID=" + alarm.getID());
		return ret;
	}

	// Version 6.11
	// Save New Open Jeye Alarm
	private static int handleNewReal(Tech_Alarm_Base alarm) {
		// a new alarm comes
		log.info("TechAlarmHandling.handleNewReal alarmID=" + alarm.getID() + ", alarmType=" + alarm.getAlarmType());

		alarm.setStatusToOpen();
		_buffer.add(alarm);

		if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_JEye) {
			((Tech_Alarm_JEye_Item) alarm).setGISFlag();
			((Tech_Alarm_JEye_Item) alarm).saveToDB();
		}

		if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
			((Tech_Alarm_ST_Item) alarm).setGISFlag();
			((Tech_Alarm_ST_Item) alarm).saveToDB();
		}

		if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ERS) {
			((Tech_Alarm_ERS_Item) alarm).setGISFlag();
			((Tech_Alarm_ERS_Item) alarm).saveToDB();
		}

		if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EA) {
			((Tech_Alarm_EA_Item) alarm).setGISFlag();
			((Tech_Alarm_EA_Item) alarm).saveToDB();
		}

		if (!alarm.sendToAllCCMs()) {
			log.error("TechAlarmHandling.handleNewReal send to CCM fails. alarmID=" + alarm.getID());
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewDuplicate(Tech_Alarm_Base oldAlarm, Tech_Alarm_Base newAlarm) {
		// a new alarm comes but an alarm with same id found in buffer
		if (oldAlarm.isClosed()) {
			return handleNewDupClosed(oldAlarm, newAlarm);
		} else if (oldAlarm.isAcknowledged()) {
			return handleNewDupAck(oldAlarm, newAlarm);
		} else {
			return handleNewDupOpen(oldAlarm, newAlarm);
		}
	}

	private static int handleNewDupAck(Tech_Alarm_Base oldAlarm, Tech_Alarm_Base newAlarm) {
		// a new alarm comes but an acked alarm found in the buffer, new alarm
		// should be ignored
		log.info("TechAlarmHandling.handleNewDupAck(), An Acked Alarm Found in Buffer, New Alarm Ignored, Alarm ID="
				+ newAlarm.getID());
		if (oldAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
			((Tech_Alarm_EMAS_Item) newAlarm).sendAckToEMAS();
		} else if (oldAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
			((Tech_Alarm_GLIDE_Item) newAlarm).sendAckToGLIDE();
		}

		else if (oldAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
			((Tech_Alarm_ST_Item) newAlarm).sendAckToST();
		}

		/* 1. ver ERS - new function for ERS */
		/* 2. ver 6.26 - do not need to send dup ack to ERS - 16/04/2008 */
		// else if (oldAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ERS) {
		// ((Tech_Alarm_ERS_Item) newAlarm).sendAckToERS();
		// }
		// ///////////////////////////////////////////////////////////

		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewDupClosed(Tech_Alarm_Base oldAlarm, Tech_Alarm_Base newAlarm) {
		// a new alarm comes and an old closed alarm found in buffer, replace
		// the old one.
		// Nodified for UMH, Feb. 16, 2005--Chen Gang
		// if the old one
		// 1) Close|N or Close|S, replace old,
		// 2) Close|E or Close|W, the status change to Acked|E or Acked|W
		log.info(
				"TechAlarmHandling.handleNewDupClosed(), An Closed Alarm Found in Buffer, Replaced With The New One, Alarm ID="
						+ newAlarm.getID());

		// ////////////////////ver ERS////////////////////////////
		if (newAlarm instanceof Tech_Alarm_ERS_Item) {
			((Tech_Alarm_ERS_Item) newAlarm).setGISFlag();
			return GlobalVars.RETURN_SUCCESS;
		}
		// ////////////////////////////////////////////////////////

		if (oldAlarm.isUMHFlag_New() || oldAlarm.isUMHFlag_Sent()) { // 1)replace
																		// old
																		// alarm
			_buffer.add(newAlarm);
			oldAlarm.deleteFromDB();
			newAlarm.saveToDB();
			newAlarm.sendToAllCCMsReplace();
		} else { // 2)update old alarm
					// 2010-MTAN oldAlarm.setStatusToAcknowledged();
			oldAlarm.setStatusToOpen();
			oldAlarm.setAckTime(0);
			// 2010-MTAN oldAlarm.setStatusToAcknowledged();

			oldAlarm.setClearTime(0);
			oldAlarm.deleteFromDB();
			oldAlarm.saveToDB();
			oldAlarm.sendToAllCCMsReplace();
		}

		if (newAlarm instanceof Tech_Alarm_JEye_Item) {
			((Tech_Alarm_JEye_Item) newAlarm).setGISFlag();
		}

		if (newAlarm instanceof Tech_Alarm_ST_Item) {
			((Tech_Alarm_ST_Item) newAlarm).setGISFlag();
		}

		if (newAlarm instanceof Tech_Alarm_GLIDE_Item) {
			((Tech_Alarm_GLIDE_Item) newAlarm).setGISFlag();
		}

		if (newAlarm instanceof Tech_Alarm_EA_Item) {
			((Tech_Alarm_EA_Item) newAlarm).setGISFlag();
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewDupOpen(Tech_Alarm_Base oldAlarm, Tech_Alarm_Base newAlarm) {
		// a new alarm comes and an old one found in buffer, which is still open
		log.debug("TechAlarmHandling.handleNewDupOpen()");
		if (oldAlarm.getClearTime() != 0) { // this alarm is cleared without ack
			oldAlarm.setClearTime(0);
			oldAlarm.updateClearToDB();
			if (newAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
				((Tech_Alarm_EMAS_Item) newAlarm).sendAckToEMAS();
			}

			if (newAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
				((Tech_Alarm_ST_Item) newAlarm).sendAckToST();
			}

			oldAlarm.sendToAllCCMsReplace(); // let IW to reset the clear time
		} else {
			// Dec. 4, 2003. SaoJun: The ignored alarm still need an ack to its
			// origin
			log.info(
					"TechAlarmHandling.handleNewDupOpen(), An Alarm With Status Open Found, Ignore the New Alarm, Alarm ID="
							+ newAlarm.getID());
			if (newAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
				((Tech_Alarm_EMAS_Item) newAlarm).sendAckToEMAS();
			}

			if (newAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
				((Tech_Alarm_ST_Item) newAlarm).sendAckToST();
			}

			// 2011-Feb-21 OIE will ignore the duplicate Alarm from EA
			// if (newAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EA) {
			// ((Tech_Alarm_EA_Item) newAlarm).sendAckToEA();
			// }

			// ///////////////////////////////ver ERS//////////////////////
			// if (newAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ERS) {
			// ((Tech_Alarm_ERS_Item) newAlarm).sendAckToERS();
			// }
			// ////////////////////////////////////////////////////////////

			// else
			// if(newAlarm.getAlarmType()==Tech_Alarm_Base.TECH_ALARM_GLIDE)
			// ((Tech_Alarm_GLIDE_Item)newAlarm).sendAckToGLIDE();

		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * OIE receives a TTDThreshold alarm from EMAS
	 * 
	 * @param alarm Tech_Alarm_TTDThreshold_Item
	 * @return int
	 */
	public static int handleNew(Tech_Alarm_TTDThreshold_Item alarm) {
		log.info("TechAlarmHandling.handleNew(), TTD Threshold Alarm=" + alarm.toString().replace("\n", ""));

		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return GlobalVars.RETURN_SUCCESS;
		}

		Tech_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) { // not found in buffer so this really is a new alarm
			return handleNewReal(alarm);
		} else {
			return handleNewDuplicate(old, alarm);
		}
	}

	/**
	 * OIE receives a new GLIDE alarm from GLIDE interface
	 * 
	 * @param alarm Tech_Alarm_GLIDE_Item
	 */
	public static void handleNewFromGlide(Tech_Alarm_GLIDE_Item alarm) {
		log.info("TechAlarmHandling.handleNewFromGlide(), GLIDE Alarm=" + alarm.toString().replace("\n", ""));

		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return;
		}
		Tech_Alarm_Base old = _buffer.get(alarm.getID());

		if (old == null) { // a real new alarm comes from glide
			handleNewFromGlideReal(alarm);
		} else { // the NEW alarm already exists in buffer (maybe we miss the
					// clear msg)
			handleNewDuplicate(old, alarm);
		}
	}

	private static void handleNewFromGlideReal(Tech_Alarm_GLIDE_Item alarm) {
		alarm.setStatusToOpen();
		_buffer.add(alarm);

		alarm.setGISFlag(); // Special for GLIDE, set some bit of status field
							// in table GIS_Glide_Site to 1
		alarm.sendToAllCCMs();
	}

	/**
	 * OIE receives a new J-Eyes III alarm
	 * 
	 * @param alarm Tech_Alarm_JEye_Item
	 */
	public static void handleNew(Tech_Alarm_JEye_Item alarm) {
		log.info("TechAlarmHandling.handleNew(), JEye Alarm=" + alarm.toString().replace("\n", ""));
		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return;
		}

		Tech_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) {
			handleNewReal(alarm);
		} else { // the NEW alarm already exists in buffer (maybe we miss the
					// clear msg)
			handleNewDuplicate(old, alarm);
		}
	}

	public static void handleClearanceFromJEye(Tech_Alarm_JEye_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromJEye(), JEyes Alarm=" + alarm.getID());

		Tech_Alarm_Base old_alarm = _buffer.get(alarm.getID());

		if (old_alarm != null && old_alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_JEye) {
			if (old_alarm.isAcknowledged()) { // this alarm is acked by jeye, so
												// we can now really close it
				handleClearanceFromJEyeAck((Tech_Alarm_JEye_Item) old_alarm, alarm);
			} else {
				if (old_alarm.getClearTime() == 0) {
					handleClearanceFromJEyeOpen((Tech_Alarm_JEye_Item) old_alarm, alarm);
				} else {
					handleClearanceFromJEyeDup((Tech_Alarm_JEye_Item) old_alarm, alarm);
				}
			}
		} else {
			log.error("TechAlarmHandling.handleClearanceFromJEye(), Alarm ID not Found in Buffer, Alarm ID="
					+ alarm.getID());
		}
	}

	/**
	 * handleClearanceFromJEyeDup
	 * 
	 * @param old_alarm Tech_Alarm_JEye_Item
	 * @param alarm     Tech_Alarm_JEye_Item
	 */
	private static void handleClearanceFromJEyeDup(Tech_Alarm_JEye_Item old_alarm, Tech_Alarm_JEye_Item newAlarm) {
		log.info("TechAlarmHandling.handleClearanceFromJEyeDup(), Duplicate Clearance Got From JEye, Ignored, Alarm ID="
				+ newAlarm.getID());
	}

	/**
	 * handleClearanceFromJEyeOpen
	 * 
	 * @param old_alarm Tech_Alarm_JEye_Item
	 * @param alarm     Tech_Alarm_JEye_Item
	 */
	private static void handleClearanceFromJEyeOpen(Tech_Alarm_JEye_Item oldAlarm, Tech_Alarm_JEye_Item newAlarm) {
		log.info("TechAlarmHandling.handleClearanceFromJEyeOpen(), Alarm ID=" + newAlarm.getID());
		if (newAlarm.getClearTime() != 0) {
			oldAlarm.setClearTime(newAlarm.getClearTime());
			oldAlarm.sendToAllCCMsCloseWithoutAck();
			oldAlarm.updateClearToDB();
		} else {
			log.info("JEye Clear Time Not Set, Default As System Time, Alarm ID=" + newAlarm.getID());
			oldAlarm.setClearTime(System.currentTimeMillis());
			oldAlarm.sendToAllCCMsCloseWithoutAck();
			oldAlarm.updateClearToDB();
		}
	}

	/**
	 * handleClearanceFromJEyeAck
	 * 
	 * @param old_alarm Tech_Alarm_JEye_Item
	 * @param alarm     Tech_Alarm_JEye_Item
	 */
	private static void handleClearanceFromJEyeAck(Tech_Alarm_JEye_Item oldAlarm, Tech_Alarm_JEye_Item newAlarm) {
		log.info("TechAlarmHandling.handleClearanceFromJEyeAck(), Alarm ID=" + newAlarm.getID());
		// get clearance from glide and the alarm is acked, so it should be
		// closed
		oldAlarm.setStatusToClose(); // set status to close and also set the
										// clear date
		oldAlarm.setClearTime(newAlarm.getClearTime());
		oldAlarm.sendToAllCCMsClose();

		// //special for JEye alarm close
		// if(oldAlarm.isLinkFailure()){
		// String alarm_id=oldAlarm.getID();
		// //if there is an open alarm found in send buffer, remove it and do
		// not send close to umh
		// UMHSend_Base sendItem=UMHSendHandling.removeOpen_UMH2(alarm_id);
		// if(sendItem!=null){
		// log.debug("TechAlarmHandling.handleClearanceFromJEyeAck(), Open Alarm Found
		// In Send Buffer, Removed");
		// sendItem.deleteFromDB();
		// }
		// else{
		// log.debug("TechAlarmHandling.handleClearanceFromJEyeAck(), Link Failure");
		// if (SystemStatusHandling.isSendJEyeExtLink())
		// UMHSendHandling.sendClose_UMH2(oldAlarm.getID(),
		// oldAlarm.getClearTime());
		// }
		// }
		// else{
		// }

		if (oldAlarm.isLinkFailure()) {
			if (SystemStatusHandling.isSendJEyeExtLink())
				UMHSendHandling.sendClose_UMH2(oldAlarm.getID(), oldAlarm.getClearTime());
		} else {
			UMHSendHandling.sendClose_UMH2(oldAlarm.getID(), oldAlarm.getClearTime());
		}

		oldAlarm.deleteFromDB();
		oldAlarm.saveToHisDB();

	}

	/**
	 * an IW operator send an ack to OIE
	 * 
	 * @param user_profile UserProfile
	 * @param alarm_id     String
	 * @return int
	 */
	public static int handleAckFromIW(UserProfile user_profile, String alarm_id) {
		log.info("TechAlarmHandling.handleAckFromIW(), Alarm ID=" + alarm_id + "User=" + user_profile.toString());

		Tech_Alarm_Base alarm = _buffer.get(alarm_id);

		if (alarm != null) {
			log.info("TechAlarmHandling.handleAckFromIW(), alarm type =" + alarm.getAlarmType() + ", clear time"
					+ alarm.getClearTime());
			alarm.setUser(user_profile);
			if (alarm.getClearTime() != 0) { // then this alarm must be closed
												// by interface before IW user
												// ack it
				switch (alarm.getAlarmType()) {
				case Tech_Alarm_Base.TECH_ALARM_GLIDE:
					return handleAckFromIWClosedGlide((Tech_Alarm_GLIDE_Item) alarm);
				case Tech_Alarm_Base.TECH_ALARM_JEye:
					return handleAckFromIWClosedJEye((Tech_Alarm_JEye_Item) alarm);
				case Tech_Alarm_Base.TECH_ALARM_ST:
					return handleAckFromIWClosedST((Tech_Alarm_ST_Item) alarm);
				case Tech_Alarm_Base.TECH_ALARM_ERS: // ver ERS
					return handleAckFromIWClosedERS((Tech_Alarm_ERS_Item) alarm);
				case Tech_Alarm_Base.TECH_ALARM_EA:
					return handleAckFromIWClosedEA((Tech_Alarm_EA_Item) alarm);
				default:
					return handleAckFromIWClosedOther(alarm);
				}
			} else { // the alarm is not cleared by interface
				switch (alarm.getAlarmType()) {
				case Tech_Alarm_Base.TECH_ALARM_EMAS:
					return handleAckFromIWOpenEMAS((Tech_Alarm_EMAS_Item) alarm);

				case Tech_Alarm_Base.TECH_ALARM_THRESHOLD:
					return handleAckFromIWOpenTTD((Tech_Alarm_TTDThreshold_Item) alarm);

				case Tech_Alarm_Base.TECH_ALARM_GLIDE:
					return handleAckFromIWOpenGLIDE((Tech_Alarm_GLIDE_Item) alarm);

				case Tech_Alarm_Base.TECH_ALARM_JEye:
					return handleAckFromIWOpenJEye((Tech_Alarm_JEye_Item) alarm);

				case Tech_Alarm_Base.TECH_ALARM_ST:
					return handleAckFromIWOpenST((Tech_Alarm_ST_Item) alarm);

				case Tech_Alarm_Base.TECH_ALARM_ERS: // ver ERS
					return handleAckFromIWOpenERS((Tech_Alarm_ERS_Item) alarm);

				case Tech_Alarm_Base.TECH_ALARM_EA:
					return handleAckFromIWOpenEA((Tech_Alarm_EA_Item) alarm);

				default:
					Exception e = new Exception("Wrong Tech Alarm Type for alarm=" + alarm.toString());
					ErrorHandling.MiscError(e);
					return GlobalVars.RETURN_FAILED;
				}
			}
		} else {
			log.error("TechAlarmHandling.handleAckFromIW(), Alarm not Found in Buffer for Alarm ID=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * handleAckFromIWClosedJEye
	 * 
	 * @param alarm Tech_Alarm_JEye_Item
	 * @return int
	 */
	private static int handleAckFromIWClosedJEye(Tech_Alarm_JEye_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWClosedJEye(), Jeye Alarm=" + alarm.getID());

		alarm.setStatusToClose();

		if (alarm.getAckTime() == 0) {
			alarm.setAckTime(System.currentTimeMillis());
		}

		// special for JEye alarm close
		if (alarm.isLinkFailure()) {
			if (SystemStatusHandling.isSendJEyeExtLink())
				UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
		} else {
			UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
		}

		// tell all IWs that is alarm is closed
		alarm.sendToAllCCMsClose();
		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWClosedGlide(Tech_Alarm_GLIDE_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWClosedGlide(), GLIDE Alarm=" + alarm.getID());

		// Feb. 9, 2004. A cleared glide alarm still need to send ack to glide
		// (by Shao Jun)
		alarm.sendAckToGLIDE();
		alarm.setStatusToClose();

		if (alarm.getAckTime() == 0) {
			alarm.setAckTime(System.currentTimeMillis()); // Bug fixed, May 12,
															// 2004, set ack
															// time
			// and inform DEM
		}
		if (alarm.isFlashYellow() || alarm.isBlackOut()) {
			alarm.sendToDEM();
			// tell all IWs that is alarm is closed
		}

		// special for GLIDE alarm close
		UMHSendHandling.sendClose_GLIDE(alarm);

		alarm.sendToAllCCMsClose();
		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWClosedOther(Tech_Alarm_Base alarm) {
		log.info("TechAlarmHandling.handleAckFromIWClosedOther(), Alarm=" + alarm.getID());
		// the alarm has been cleared by interface and now being acked by iw
		// user
		long oldClearTime = alarm.getClearTime(); // keep the original clear
													// time and ack time
		long oldAckTime = alarm.getAckTime();

		alarm.setStatusToAcknowledged();
		alarm.setStatusToClose();

		if (oldClearTime != 0) {
			alarm.setClearTime(oldClearTime);
		}
		if (oldAckTime != 0) {
			alarm.setAckTime(oldAckTime);
		}

		// special for GLIDE alarm close
		if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
			Tech_Alarm_GLIDE_Item glide = (Tech_Alarm_GLIDE_Item) alarm;
			UMHSendHandling.sendClose_GLIDE(glide);
		}

		alarm.sendToAllCCMsClose(); // bacause it is cleared first by eams, so
									// the ack should be treated as close
		alarm.deleteFromDB();
		alarm.saveToHisDB();
		if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
			((Tech_Alarm_EMAS_Item) alarm).sendAckToEMAS();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWOpenEMAS(Tech_Alarm_EMAS_Item alarm) {
		// Operator acknowledges a EMAS technical alarm
		log.info("TechAlarmHandling.handleAckFromIWOpenEMAS(), EMAS Alarm=" + alarm.getID());
		// After getting ack from IW, save alarm to current DB
		alarm.setStatusToAcknowledged();
		alarm.saveToDB();
		alarm.sendToAllCCMsAck();

		// Send acknowledgement message back to EMAS
		alarm.sendAckToEMAS();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWOpenTTD(Tech_Alarm_TTDThreshold_Item alarm) {
		// Operator acknowledges a EMAS technical alarm
		log.info("TechAlarmHandling.handleAckFromIWOpenTTD(), TTD Threshold Alarm=" + alarm.getID());
		// After getting ack from IW, save alarm to current DB
		alarm.setStatusToAcknowledged();
		alarm.saveToDB();
		alarm.sendToAllCCMsAck();
		// Do NOT Send acknowledgement message to EMAS for TTD Threshold
		// so here do nothing
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWOpenGLIDE(Tech_Alarm_GLIDE_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWOpenGLIDE(), GLIDE Alarm=" + alarm.getID());

		alarm.sendAckToGLIDE();
		alarm.setStatusToAcknowledged();
		alarm.sendToAllCCMsAck();

		if (alarm.isFlashYellow() || alarm.isBlackOut()) {
			alarm.sendToDEM();

		}
		alarm.saveToDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWOpenJEye(Tech_Alarm_JEye_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWOpenJEye(), JEye Alarm=" + alarm.getID());
		// After getting ack from IW, save alarm to current DB
		alarm.setStatusToAcknowledged();
		alarm.saveToDB();
		alarm.sendToAllCCMsAck();
		// no special action for jeyes iii
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * Operator clears a technical alarm
	 * 
	 * @param user_profile UserProfile
	 * @param alarm_id     String
	 * @return int
	 */
	public static int handleClearanceFromIW(UserProfile user_profile, String alarm_id) {
		log.info("TechAlarmHandling.handleClearanceFromIW(), Alarm ID=" + alarm_id + ", User="
				+ user_profile.toString());

		Tech_Alarm_Base alarm = _buffer.get(alarm_id);

		if (alarm == null) {
			log.error("Alarm not Found in Buffer for Alarm ID=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}

		// log.debug("TechAlarmHandling.handleClearanceFromIW(), Alarm" +
		// alarm.toString());

		if (alarm.getUserProfile() == null) {
			alarm.setUser(user_profile);
		}

		if (alarm.isAcknowledged()) { // and is ackowledged
			alarm.setStatusToClose();
			alarm.deleteFromDB();
			alarm.saveToHisDB();

			if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
				// special for GLIDE alarm close
				Tech_Alarm_GLIDE_Item glide = (Tech_Alarm_GLIDE_Item) alarm;
				UMHSendHandling.sendClose_GLIDE(glide);

				// June 10, 2004, resetGISFlag() has been called in
				// setStatusToClose(), Chen Gang
				// commented June 10, 2004, ((Tech_Alarm_GLIDE_Item)
				// alarm).resetGISFlag(); //set status field in table
				// GIS_Glide_Site to 0

				// if a glide need manual clearnce, send a clear msg to
				// glide--Feb. 09, 2004
				if (((Tech_Alarm_GLIDE_Item) alarm).needManualClear()) {
					((Tech_Alarm_GLIDE_Item) alarm).sendClearToGLIDE();
				}
				// special for glide, send to DEM if flash yellow or blackout
				if (glide.isFlashYellow() || glide.isBlackOut()) {
					glide.sendToDEM();
				}
			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
				// special for emas, to clear alarm field in rt attribute table
				Tech_Alarm_EMAS_Item emas = (Tech_Alarm_EMAS_Item) alarm;
				emas.clearRTAttributeTable();
				emas.updateGISDB(); // added, Dec. 5, 2003
				CorbaEventChannel.RTAttibuteArrived(emas.equipmentID()); // added
																			// Jan.
																			// 30,
																			// 2004
				if (alarm.needSendCloseToUMH())
					UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_JEye) {
				// special for JEye alarm close
				if (((Tech_Alarm_JEye_Item) alarm).isLinkFailure()) {
					if (SystemStatusHandling.isSendJEyeExtLink()) {
						UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
					}
				} else {
					UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
				}
			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
				UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());

			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EA) {

				log.info("TechAlarmHandling.handleClearanceFromIW(), TECH_ALARM_EA.sendClose_UMH2");

				// special for ea
				Tech_Alarm_EA_Item ea = (Tech_Alarm_EA_Item) alarm;
				ea.setGISFlag();

				checkEASubSystemsLinkHealthStatus();

				if (alarm.needSendCloseToUMH())
					UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EAMS_CALLIN
					|| alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST_CALLIN
					|| alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE_CALLIN
					|| alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_JEye_CALLIN
					|| alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EA_CALLIN) {
				// these call-in types do not send to umh
				log.info("TechAlarmHandling.handleClearanceFromIW(), Callin Alarm Close Do Not Send To UMH, Alarm ID="
						+ alarm_id);
			} else { // all other alarm
				if (alarm.needSendCloseToUMH())
					UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());
			}
			alarm.sendToAllCCMsClose();
			return GlobalVars.RETURN_SUCCESS;
		} else if (alarm.isClosed()) {
			Exception e = new Exception("Alarm Already Closed");
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		} else { // alarm is not allowed to be closed if not acked
			Exception e = new Exception("Alarm not Acknowledged Cannot be Closed");
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * IW operator false a technical alarm
	 * 
	 * @param user_profile UserProfile
	 * @param alarm_id     String
	 * @return int
	 */
	public static int handleFalseFromIW(UserProfile user_profile, java.lang.String alarm_id) {
		log.info("TechAlarmHandling.handleFalseFromIW(), Alarm ID=" + alarm_id + ", User=" + user_profile.toString());

		Tech_Alarm_Base alarm = _buffer.get(alarm_id);
		if (alarm != null) {
			if (alarm.getUserProfile() == null) {
				alarm.setUser(user_profile);
			}
			alarm.sendToAllCCMsDelete();
			_buffer.delete(alarm_id);

			alarm.setStatusToClose();
			alarm.setClearTime(0);

			// special for GLIDE alarm close
			// Jul. 22, 2005. Bug fixed. Do not send to UMH when False--Chen
			// Gang
			// if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
			// Tech_Alarm_GLIDE_Item glide = (Tech_Alarm_GLIDE_Item) alarm;
			// UMHSendHandling.sendGLIDEClose(glide);
			// `}
			// Jul. 22, 2005. Bug fixed. End

			// delete from current db
			alarm.deleteFromDB();
			// save the alarm to historical database table, leaving clearance
			// time empty
			alarm.saveToHisDB();
			// DB_His_Log.logOPECmd(user_profile,
			// DB_His_Log.CMD_TYPE_ALARM_DELETE, "", alarm.toString());

			if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
				Tech_Alarm_GLIDE_Item glide_alarm = (Tech_Alarm_GLIDE_Item) alarm;
				// Special for GLIDE, set status field in table GIS_Glide_Site
				// to 0
				glide_alarm.resetGISFlag();
				// and inform DEM
				if (glide_alarm.isFlashYellow() || glide_alarm.isBlackOut()) {
					glide_alarm.sendToDEM();
				}
			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
				// Special for EMAS, set status field in table GIS_XXX_Attri to
				// 0
				Tech_Alarm_EMAS_Item emas = (Tech_Alarm_EMAS_Item) alarm;
				emas.clearRTAttributeTable(); // adde Mar. 30, 2004
				emas.updateGISDB(); // added Dec. 5, 2003
			} else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EA) {
				// Special for EA, set status field in table GIS_XXX_Attri to 0
				Tech_Alarm_EA_Item ea = (Tech_Alarm_EA_Item) alarm;

				ea.setGISFlag();
				checkEASubSystemsLinkHealthStatus();
			}
			// else if (alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
			// Tech_Alarm_ST_Item st_alarm = (Tech_Alarm_ST_Item) alarm;
			// st_alarm.resetGISFlag();
			// version 6.34
			// }

			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error("TechAlarmHandling.handleFalseFromIW(), Alarm not Found in Buffer for Alarm ID=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static Tech_Alarm[] getCurrentAlarms() {
		return _buffer.getCurrentAlarms();
	}

	public static Tech_Alarm_Base getAlarmItem(String alarm_id) {
		return _buffer.get(alarm_id);
	}

	/**
	 * an ack comes from GLIDE
	 * 
	 * @param glide_alarm Tech_Alarm_GLIDE_Item
	 */
	public static void handleAckFromGlide(Tech_Alarm_GLIDE_Item glide_alarm) {
		log.info("TechAlarmHandling.handleAckFromGlide() Start, Alarm ID=" + glide_alarm.getID());
		Tech_Alarm_Base oldAlarm = _buffer.get(glide_alarm.getID());
		if (oldAlarm != null && oldAlarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
			if (oldAlarm.isAcknowledged()) { // this alarm is already acked
				handleAckFromGlideDup((Tech_Alarm_GLIDE_Item) oldAlarm, glide_alarm);
			} else {
				if (oldAlarm.getClearTime() == 0) { // this alarm is still open
					handleAckFromGlideOpen((Tech_Alarm_GLIDE_Item) oldAlarm, glide_alarm);
				} else { // this alarm is closed but not acked
					log.info(
							"TechAlarmHandling.handleAckFromGlide() with Clear Time not Equal To 0 Should not Happend, Ignored");
					// handleAckFromGlideClosed((Tech_Alarm_GLIDE_Item)
					// oldAlarm, glide_alarm);
				}
			}
		} else {
			log.error("Glide Alarm not Found in Buffer for ID=" + glide_alarm.getID());
		}
		log.info("TechAlarmHandling.handleAckFromGlide() End, Alarm ID=" + glide_alarm.getID());
	}

	private static void handleAckFromGlideDup(Tech_Alarm_GLIDE_Item oldAlarm, Tech_Alarm_GLIDE_Item newAlarm) {
		// a glide alarm is acked by glide but another ack comes, ignore it
		log.info("TechAlarmHandling.handleAckFromGlideDup(), Duplicate Ignored, Alarm ID=" + newAlarm.getID());
	}

	private static void handleAckFromGlideOpen(Tech_Alarm_GLIDE_Item oldAlarm, Tech_Alarm_GLIDE_Item newAlarm) {
		log.info("TechAlarmHandling.handleAckFromGlideOpen() Start, Alarm ID=" + newAlarm.getID());
		// a glide alarm is not acked nor cleared
		// oldAlarm.setStatusToAcknowledged();

		// only 3 fields meybe changed: glide user id, con and ack time
		oldAlarm.setGlideUserID(newAlarm.getGlideUserID());
		oldAlarm.setGlideCount(newAlarm.getGlideCount());
		oldAlarm.updateGlideUserToDB();
		// oldAlarm.setAckTime(newAlarm.getAckTime()); //ack time will be sent
		// from gilde

		// oldAlarm.sendToAllCCMsAck();
		// oldAlarm.saveToDB(); //and save the updated one
		log.info("TechAlarmHandling.handleAckFromGlideOpen() End, Alarm ID=" + newAlarm.getID());
	}

	// private static void handleAckFromGlideClosed(Tech_Alarm_GLIDE_Item
	// oldAlarm,
	// Tech_Alarm_GLIDE_Item newAlarm) {
	// a glide alarm in buffer is already closed but not acked, so this ack will
	// closed it
	// long temp = oldAlarm.getClearTime();
	// oldAlarm.setStatusToClose();
	// oldAlarm.setClearTime(temp); //keep the old clear time
	//
	// //only 3 fields meybe changed: glide user id, con and ack time
	// oldAlarm.setGlideUserID(newAlarm.getGlideUserID());
	// oldAlarm.setGlideCount(newAlarm.getGlideCount());
	// oldAlarm.setAckTime(newAlarm.getAckTime()); //ack time will be sent from
	// gilde
	//
	// //Special for GLIDE, set status field in table GIS_Glide_Site to 0
	// oldAlarm.resetGISFlag();
	// //and inform DEM
	// if (oldAlarm.isFlashYellow() || oldAlarm.isBlackOut()) {
	// oldAlarm.setStatusToClose();
	// oldAlarm.sendToDEM();
	// }
	//
	// //tell all IWs that is alarm is closed
	// oldAlarm.sendToAllCCMsClose();
	//
	// oldAlarm.deleteFromDB();
	// oldAlarm.saveToHisDB();
	// }

	/**
	 * a clearance comes from RTAttribute msg
	 * 
	 * @param alarm_id String
	 * @return int
	 */
	public static int handleClearanceFromEMAS(String alarm_id) {
		log.info("TechAlarmHandling.handleClearanceFromEMAS(), Alarm ID=" + alarm_id);
		Tech_Alarm_Base old = _buffer.get(alarm_id);
		if (old != null && old.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EMAS) {
			Tech_Alarm_EMAS_Item alarm = (Tech_Alarm_EMAS_Item) old;
			if (alarm.isAcknowledged()) {
				return handleClearanceFromEMAS_Acked(alarm);
			} else {
				return handleClearanceFromEMAS_Open(alarm);
			}
		} else {
			log.error(
					"TechAlarmHandling.handleClearanceFromEMAS(), Alarm ID not Found in Buffer, alarm_id=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int handleClearanceFromEMAS_Acked(Tech_Alarm_EMAS_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromEMAS_Acked(), Alarm ID=" + alarm.getID());
		alarm.setStatusToClose();
		alarm.sendToAllCCMsClose();

		// modified ver 6.23 by H.B.
		// if (alarm.needSendCloseToUMH())
		UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());

		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleClearanceFromEMAS_Open(Tech_Alarm_EMAS_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromEMAS_Open(), Alarm ID=" + alarm.getID());
		if (alarm.getClearTime() == 0) {
			alarm.setClearTime(System.currentTimeMillis());
			alarm.sendToAllCCMsCloseWithoutAck();
			alarm.updateClearToDB();
		}
		// special for emas, to clear alarm field in rt attribute table
		// alarm.clearRTAttributeTable();//Jan. 13, 2004. JaoJun said rt
		// attribute already cleared
		// when rt attribute comes, so not need here
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * a clear from glide, just the same as being clear by iw
	 * 
	 * @param glide_alarm Tech_Alarm_GLIDE_Item
	 */
	public static void handleClearanceFromGlide(Tech_Alarm_GLIDE_Item glide_alarm) {
		log.info("TechAlarmHandling.handleClearanceFromGlide(), Alarm=" + glide_alarm.getID());

		Tech_Alarm_Base alarm = _buffer.get(glide_alarm.getID());
		if (alarm != null && alarm.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_GLIDE) {
			if (alarm.isAcknowledged()) { // this alarm is acked by glide, so we
											// can not really close it
				handleClearanceFromGlideAck((Tech_Alarm_GLIDE_Item) alarm, glide_alarm);
			} else {
				if (alarm.getClearTime() == 0) {
					handleClearanceFromGlideOpen((Tech_Alarm_GLIDE_Item) alarm, glide_alarm);
				} else {
					handleClearanceFromGlideDup((Tech_Alarm_GLIDE_Item) alarm, glide_alarm);
				}
			}
		} else {
			log.error("TechAlarmHandling.handleClearanceFromGlide(), Alarm ID not Found in Buffer, Alarm ID="
					+ glide_alarm.getID());
		}
	}

	private static void handleClearanceFromGlideAck(Tech_Alarm_GLIDE_Item oldAlarm, Tech_Alarm_GLIDE_Item newAlarm) {
		log.info("TechAlarmHandling.handleClearanceFromGlideAck(), Alarm ID=" + newAlarm.getID());
		// get clearance from glide and the alarm is acked, so it should be
		// closed
		oldAlarm.setStatusToClose(); // set status to close and also set the
										// clear date
		oldAlarm.setClearTime(newAlarm.getClearTime());
		oldAlarm.sendToAllCCMsClose();

		// special for GLIDE alarm close
		UMHSendHandling.sendClose_GLIDE(oldAlarm);

		oldAlarm.deleteFromDB();
		oldAlarm.saveToHisDB();

		// Special for GLIDE, set status field in table GIS_Glide_Site to 0
		if (oldAlarm.isFlashYellow() || oldAlarm.isBlackOut()) {
			oldAlarm.sendToDEM();
		}
	}

	private static void handleClearanceFromGlideOpen(Tech_Alarm_GLIDE_Item oldAlarm, Tech_Alarm_GLIDE_Item newAlarm) {
		log.info("TechAlarmHandling.handleClearanceFromGlideOpen(), Alarm ID=" + newAlarm.getID());
		// the alarm is still open and now a clearance comes from glide, it is
		// in status of 'closed without ack'
		oldAlarm.setClearTime(newAlarm.getClearTime());
		oldAlarm.sendToAllCCMsCloseWithoutAck();
		oldAlarm._saved = true;
		oldAlarm.saveToDB();

		// if (oldAlarm.isFlashYellow() || oldAlarm.isBlackOut())
		// oldAlarm.sendToDEM();
	}

	private static void handleClearanceFromGlideDup(Tech_Alarm_GLIDE_Item oldAlarm, Tech_Alarm_GLIDE_Item newAlarm) {
		// the alarm is cleared before and not acked, ingore the new clearnce
		log.info(
				"TechAlarmHandling.handleClearanceFromGlideDup(), Duplicate Clearance Got From Glide, Ignored, Alarm ID="
						+ newAlarm.getID());
	}

	public static void initBufferFromDB_EA(itransportEA.Tech_Alarm_EA[] ea) {
		log.info("TechAlarmHandling.initBufferFromDB_EA() Start, Data Len=" + ea.length);
		int j = 0;
		for (int i = 0; i < ea.length; i++) {
			String tempid = ea[i].alarm_id;
			Tech_Alarm_EA_Item item = new Tech_Alarm_EA_Item(ea[i]);
			item.setAlarmID(tempid);
			if (item.isClosed()) {
				// Save to Historical DB if alarm is ACK and CLOSED
				item.deleteFromDB();
				item.saveToHisDB();
			} else {
				log.info("TechAlarmHandling.initBufferFromDB_EA() Add to Buffer for CCM: " + item.getID());
				_buffer.add(item);
				j++;
			}
		}
		log.info("TechAlarmHandling.initBufferFromDB_EA() End, number=" + j);
	}

	public static void initBufferFromDB_EMAS(Tech_Alarm_EMAS[] emas) {
		log.info("TechAlarmHandling.initBufferFromDB_EMAS() Start, Data Len=" + emas.length);
		for (int i = 0; i < emas.length; i++) {
			String tempid = emas[i].alarm_id;
			Tech_Alarm_EMAS_Item item = new Tech_Alarm_EMAS_Item(emas[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_EMAS() End");
	}

	public static void initBufferFromDB_EMAS_Callin(Tech_Alarm_EMAS[] emas) {
		log.info("TechAlarmHandling.initBufferFromDB_EMAS_Callin() Start, Data Len=" + emas.length);
		for (int i = 0; i < emas.length; i++) {
			String tempid = emas[i].alarm_id;
			Tech_Alarm_EMASCallin_Item item = new Tech_Alarm_EMASCallin_Item(UserProfile.getNullUserProfile(), emas[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_EMAS_Callin() End");
	}

	public static void initBufferFromDB_TTDThreshold(Tech_Alarm_TTDThreshold[] threshold) {
		log.info("TechAlarmHandling.initBufferFromDB_TTDThreshold() Start, Data Len=" + threshold.length);
		for (int i = 0; i < threshold.length; i++) {
			String tempid = threshold[i].alarm_id;
			Tech_Alarm_TTDThreshold_Item item = new Tech_Alarm_TTDThreshold_Item(threshold[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_TTDThreshold() End");
	}

	public static void initBufferFromDB_TTDThresholdCallin(Tech_Alarm_TTDThreshold[] threshold) {
		log.info("TechAlarmHandling.initBufferFromDB_TTDThresholdCallin() Start, Data Len=" + threshold.length);
		for (int i = 0; i < threshold.length; i++) {
			String tempid = threshold[i].alarm_id;
			Tech_Alarm_TTDThresholdCallin_Item item = new Tech_Alarm_TTDThresholdCallin_Item(
					UserProfile.getNullUserProfile(), threshold[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_TTDThresholdCallin() End");
	}

	public static void initBufferFromDB_GLIDE(Tech_Alarm_GLIDE[] glide) {
		log.info("TechAlarmHandling.initBufferFromDB_GLIDE() Start, Data Len=" + glide.length);
		for (int i = 0; i < glide.length; i++) {
			String tempid = glide[i].alarm_id;
			Tech_Alarm_GLIDE_Item item = new Tech_Alarm_GLIDE_Item(glide[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_GLIDE() End");
	}

	public static void initBufferFromDB_GLIDE_CallIn(Tech_Alarm_GLIDE[] glide) {
		log.info("TechAlarmHandling.initBufferFromDB_GLIDE_CallIn() Start, Data Len=" + glide.length);
		for (int i = 0; i < glide.length; i++) {
			String tempid = glide[i].alarm_id;
			Tech_Alarm_GLIDECallin_Item item = new Tech_Alarm_GLIDECallin_Item(UserProfile.getNullUserProfile(),
					glide[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_GLIDE_CallIn() End");
	}

	public static void initBufferFromDB_JEYE(Tech_Alarm_JEYE[] jeye) {
		log.info("TechAlarmHandling.initBufferFromDB_JEYE() Start, Data Len=" + jeye.length);
		for (int i = 0; i < jeye.length; i++) {
			String tempid = jeye[i].alarm_id;
			Tech_Alarm_JEye_Item item = new Tech_Alarm_JEye_Item(jeye[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_JEYE() End");
	}

	public static void initBufferFromDB_JEYECallin(Tech_Alarm_JEYE[] jeye) {
		log.info("TechAlarmHandling.initBufferFromDB_JEYECallin() Start, Data Len=" + jeye.length);
		for (int i = 0; i < jeye.length; i++) {
			String tempid = jeye[i].alarm_id;
			Tech_Alarm_JEyeCallin_Item item = new Tech_Alarm_JEyeCallin_Item(UserProfile.getNullUserProfile(), jeye[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_JEYECallin() End");
	}

	public static boolean initBufferFromEMAS2(Tech_Alarm_EMAS_Item[] alarms) {
		log.info("TechAlarmHandling.initBufferFromEMAS2() Start, Data len=" + alarms.length);
		// only get tech alarm from passed in parameter, exclude reading and
		// fire alarm
		_buffer.add(alarms);
		log.info("TechAlarmHandling.initBufferFromEMAS2() End");
		return true;
	}

	public static boolean initBufferFromGlide(Tech_Alarm_GLIDE_Item[] alarms) {
		log.info("TechAlarmHandling.initBufferFromGlide() Start, Data len=" + alarms.length);
		// Once the GLIDE link is established, OI engine will use
		// get GLIDE technical alarms to update Technical_Alarm_Buffe
		_buffer.add(alarms);
		log.info("TechAlarmHandling.initBufferFromGlide() End");
		return true;
	}

	public static boolean initBufferFromJEyeIII() {
		// todo-pending
		return true;
	}

	public static boolean initBufferFromEA(Tech_Alarm_EA_Item[] alarms) {
		log.info("TechAlarmHandling.initBufferFromEA() Start, Data len=" + alarms.length);
		// Once the EA link is established, OI engine will use
		// get EA technical alarms to update Technical_Alarm_Buffe
		_buffer.add(alarms);
		log.info("TechAlarmHandling.initBufferFromEA() End");
		return true;
	}

	public static boolean initBufferFromST(Tech_Alarm_ST_Item[] alarms) {
		log.info("TechAlarmHandling.initBufferFromST() Start, Data len=" + alarms.length);
		// Once the ST link is established, OI engine will use
		// get ST technical alarms to update Technical_Alarm_Buffe
		_buffer.add(alarms);
		log.info("TechAlarmHandling.initBufferFromST() End");
		return true;
	}

	public static Tech_Alarm[] getHisTechAlarms(String alarmSource, long startDate, long endDate) {
		Tech_Alarm[] returnVal = null;
		try {
			if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_EMAS)) {
				returnVal = getHisAlarms_EMAS(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_THRESHOLD)) {
				returnVal = getHisAlarms_TTDThreshold(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_GLIDE)) {
				returnVal = getHisAlarms_GLIDE(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_JEYE)) {
				returnVal = getHisAlarms_JEYE(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_JEYE_CALLIN)) {
				returnVal = getHisAlarms_JEYECallin(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_ST)) {
				returnVal = getHisAlarms_ST(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_ST_CALLIN)) {
				returnVal = getHisAlarms_STCallin(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_ERS)) {
				returnVal = getHisAlarms_ERS(startDate, endDate);
			} else if (-1 != alarmSource.indexOf(Tech_Alarm_Base.ORIGIN_EA)) {
				returnVal = getHisAlarms_EA(startDate, endDate);
			} else {
				Exception e = new Exception("Wrong Alarm Source=" + alarmSource);
				ErrorHandling.MiscError(e);
			}

			log.info("getHistTechnicalAlarm(), END result=" + returnVal.length);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return returnVal;
	} // end getHistTechAlarms()

	private static Tech_Alarm[] getHisAlarms_JEYECallin(long startDate, long endDate) {
		// get JEye Callin
		try {
			Tech_Alarm[] ret = DB_Hist_UMH_Callin_Tech_Alarm.getJEyeCallinAlarms(startDate, endDate);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}
	}

	/**
	 * getHisAlarms_JEYE
	 * 
	 * @param startDate long
	 * @param endDate   long
	 * @return Tech_Alarm[]
	 */
	private static Tech_Alarm[] getHisAlarms_JEYE(long startDate, long endDate) {
		// get JEye
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmJEYE(startDate, endDate);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}
	}

	/**
	 * this function return Tech Alarm EMAS, EMAS Callin, Ope, App and Tac, Feb. 03,
	 * 2005, Chen Gang
	 * 
	 * @param startDate long
	 * @param endDate   long
	 * @return Tech_Alarm[]
	 */
	private static Tech_Alarm[] getHisAlarms_EMAS(long startDate, long endDate) {
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		// get EMAS Alarm
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmEMAS(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// get EMAS Callin
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmEMASCallIn(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// get EMAS Ope
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmEMASOPE(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// get EMAS App
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmEMASAPP(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// get EMAS Tac
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmEMASTAC(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		return list.toArray(new Tech_Alarm[0]);
	}

	private static Tech_Alarm[] getHisAlarms_TTDThreshold(long startDate, long endDate) {
		// get EMAS TTD threshold--added April 2005, Chen Gang
		try {
			return DB_His_Tech_Alarm.getHistTechAlarmTTDThreshold(startDate, endDate);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}
	}

	/**
	 * modified, now for GLIDE, this function return Tech Alarm GLIDE, GLIDE Callin
	 * 
	 * @param startDate long
	 * @param endDate   long
	 * @return Tech_Alarm[]
	 */
	private static Tech_Alarm[] getHisAlarms_GLIDE(long startDate, long endDate) {
		List<Tech_Alarm> list = new LinkedList<Tech_Alarm>();
		// get GLIDE alarm
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmGLIDE(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// get GLIDE Callin alarm
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmGLIDECallIn(startDate, endDate);
			List<Tech_Alarm> temp = Arrays.asList(ret);
			list.addAll(temp);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		return list.toArray(new Tech_Alarm[0]);
	}

	/**
	 * IW wants to know if an alarm exists on an equipment
	 * 
	 * @param eqt_id String
	 * @return boolean
	 */
	public static boolean hasEMASAlarm(String eqt_id) {
		return _buffer.hasEMASAlarm(eqt_id);
	}

	public static boolean hasEAAlarm(String eqt_id) {
		return _buffer.hasEAAlarm(eqt_id);
	}

	/**
	 * IW wants to know if an alarm exists on an equipment
	 * 
	 * @param eqt_id String
	 * @return boolean
	 */
	public static boolean hasSTAlarm(String eqt_id) {
		return _buffer.hasSTAlarm(eqt_id);
	}

	/**
	 * IW wants to know if an alarm exists on a site
	 * 
	 * @param site_id int
	 * @return boolean
	 */
	public static boolean hasGlideEquipFailure(int site_id) {
		return _buffer.hasGlideEquipFailure(site_id);
	}

	/**
	 * IW operator choose to send OPE status to UMH
	 * 
	 * @param user_profile UserProfile
	 * @param data         ITPT_UMH_ITSAlarmOpen
	 * @return int
	 */
	public static int sendEMASOpeAlarmToUMH(UserProfile user_profile, ITPT_UMH_ITSAlarmOpen data) {
		log.info("TechAlarmHandling.sendEMASOpeAlarmToUMH() Start, Data=" + data.Alarm_ID);
		Tech_Alarm_EMASOpe_Item item = new Tech_Alarm_EMASOpe_Item(user_profile, data);

		// EMAS Ope alarm not save to current buffer and current db, so it
		// should not appear in
		// current alarm list, and also no status change

		// /////// Yang xiaobo April 2006 //////////////////
		Tech_Alarm_Base old = _buffer.get(item.getID());
		if (old == null) { // a new one
			_buffer.add(item);
			// item.saveToDB();
			// item.sendToAllCCMs();
		} else { // a updated one
			old.deleteFromDB();
			_buffer.add(item);
			// item.saveToDB();
			// item.sendToAllCCMsReplace();
		}
		// //////////////////////////////////////

		UMHSendHandling.sendOpe(item);
		item.logUMHSend(user_profile);
		log.info("TechAlarmHandling.sendEMASOpeAlarmToUMH() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * IW operator choose to send an EMAS alarm to UMH
	 * 
	 * @param user_profile UserProfile
	 * @param data         Tech_Alarm_EMAS
	 * @return int
	 */
	public static int sendEMASAlarmToUMH(UserProfile user_profile, Tech_Alarm_EMAS data) {
		log.info("TechAlarmHandling.sendEMASAlarmToUMH(), Data =" + data.alarm_id);
		Tech_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Tech_Alarm_EMAS_Item item = new Tech_Alarm_EMAS_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save the alarm into buffer and db after sending (the send flag
			// maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);
		}
		log.info("TechAlarmHandling.sendEMASAlarmToUMH() End");
		return ret;
	}

	/**
	 * IW operator choose a GLIDE alarm to send to UMH
	 * 
	 * @param user_profile UserProfile
	 * @param data         Tech_Alarm_GLIDE
	 * @return int
	 */
	public static int sendGLIDEAlarmToUMH(UserProfile user_profile, Tech_Alarm_GLIDE data) {
		log.info("TechAlarmHandling.sendGLIDEAlarmToUMH(), Data =" + data.alarm_id);
		Tech_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Tech_Alarm_GLIDE_Item item = new Tech_Alarm_GLIDE_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);

		}
		log.info("TechAlarmHandling.sendGLIDEAlarmToUMH() End");
		return ret;
	}

	/**
	 * IW operator create a call-in alarm of EMAS
	 * 
	 * @param user_profile UserProfile
	 * @param data         Tech_Alarm_EMAS
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_EMAS(UserProfile user_profile, Tech_Alarm_EMAS data, boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_EMAS() Start, Data =" + data.toString().replace("\n", ""));
		int ret;
		Tech_Alarm_EMASCallin_Item item = new Tech_Alarm_EMASCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_EMAS() End");
		return ret;
	}

	/**
	 * CallinAlarm_New_TTDThreshold
	 * 
	 * @param item Tech_Alarm_TTDThreshold_Item
	 * @param send boolean
	 * @return int
	 */
	public static int CallinAlarm_New_TTDThreshold(UserProfile user_profile, Tech_Alarm_TTDThreshold data,
			boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_TTDThreshold() Start, Data =" + data.toString().replace("\n", ""));
		int ret;
		Tech_Alarm_TTDThresholdCallin_Item item = new Tech_Alarm_TTDThresholdCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_TTDThreshold() End, alarm ID=" + data.alarm_id);
		return ret;
	}

	/**
	 * IW operator create a call-in alarm of GLIDE
	 * 
	 * @param user_profile UserProfile
	 * @param data         Tech_Alarm_EMAS
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_GLIDE(UserProfile user_profile, Tech_Alarm_GLIDE data, boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_GLIDE() Start, Data =" + data.toString());
		int ret;
		Tech_Alarm_GLIDECallin_Item item = new Tech_Alarm_GLIDECallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_GLIDE() End");
		return ret;
	}

	private static int CallinAlarm_New_Send(Tech_Alarm_Base item) {
		Tech_Alarm_Base old = _buffer.get(item.getID());
		if (old == null) { // a new one
			return CallinAlarm_New_Send_New(item);
		} else {
			return CallinAlarm_New_Send_Update(old, item);
		}
	}

	// a new callin alarm comes with send flag=true (send to UMH instantly)
	private static int CallinAlarm_New_Send_New(Tech_Alarm_Base item) {
		int ret;

		log.debug("TechAlarmHandling.CallinAlarm_New_Send_New(),item=" + item);

		ret = UMHSendHandling.send(item);

		_buffer.add(item);
		item.saveToDB();
		item.sendToAllCCMs();
		return ret;
	}

	// a update callin alarm comes with send flag=true (send to UMH instantly)
	private static int CallinAlarm_New_Send_Update(Tech_Alarm_Base old, Tech_Alarm_Base item) {
		int ret;
		ret = UMHSendHandling.send(item);

		old.deleteFromDB();
		_buffer.add(item);
		item.saveToDB();

		item.sendToAllCCMsReplace();
		return ret;
	}

	private static int CallinAlarm_New_Save(Tech_Alarm_Base item) {
		Tech_Alarm_Base old = _buffer.get(item.getID());
		if (old == null) { // a new one
			_buffer.add(item);
			item.saveToDB();
			item.sendToAllCCMs();
		} else { // a updated one
			old.deleteFromDB();
			_buffer.add(item);
			item.saveToDB();
			item.sendToAllCCMsReplace();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * IW operator cancel a call-in alarm
	 * 
	 * @param user_profile UserProfile
	 * @param alarm_id     String
	 * @return int
	 */
	public static int CallinAlarm_False(UserProfile user_profile, String alarm_id) {
		Tech_Alarm_Base item = _buffer.get(alarm_id);
		if (item == null) {
			log.error("TechAlarmHandling.CallinAlarm_False(), Alarm Not Found For ID=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}

		if (item.getAlarmType() != Tech_Alarm_Base.TECH_ALARM_EAMS_CALLIN
				|| item.getAlarmType() != Tech_Alarm_Base.TECH_ALARM_GLIDE_CALLIN) {
			log.error("TechAlarmHandling.CallinAlarm_False(), Alarm Type Wrong (Not A Callin Alarm)");
			return GlobalVars.RETURN_FAILED;
		}

		if (item.isUMHFlag_New() || item.isUMHFlag_Error()) {
			_buffer.delete(alarm_id);
			item.deleteFromDB();
			item.sendToAllCCMsDelete();
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error("TechAlarmHandling.CallinAlarm_False(), False Not Allowed For Alarm Wait|Sent To UMH");
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * IW operator close a call-in alarm
	 * 
	 * @param user_profile UserProfile
	 * @param alarm_id     String
	 * @return int
	 */
	public static int CallinAlarm_Close(UserProfile user_profile, String alarm_id) {
		Tech_Alarm_Base item = _buffer.get(alarm_id);
		if (item == null) {
			log.error("TechAlarmHandling.CallinAlarm_Close(), Alarm Not Found For ID=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}

		if (item.getAlarmType() != Tech_Alarm_Base.TECH_ALARM_EAMS_CALLIN
				|| item.getAlarmType() != Tech_Alarm_Base.TECH_ALARM_GLIDE_CALLIN) {
			log.error("TechAlarmHandling.CallinAlarm_Close(), Alarm Type Wrong (Not A Callin Alarm)");
			return GlobalVars.RETURN_FAILED;
		}

		if (item.isUMHFlag_New() || item.isUMHFlag_Sent()) {
			item.deleteFromDB();
			item.saveToHisDB();

			item.setStatusToClose();
			item.sendToAllCCMsClose();
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error("TechAlarmHandling.CallinAlarm_Close(), Alarm Already Send To UMH");
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * IW operator cancel sending alarm to UMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm_id     String
	 * @return int
	 */
	public static int cancelSending(UserProfile user_profile, Tech_Alarm_Base item) {
		if (!item.isUMHFlag_Error()) { // callin alarm can be deleted only when
										// send flag is error
			log.error("TechAlarmHandling.CancelSending(), Failed For the Flag is Not 'E', Alarm ID=" + item.getID());
			return GlobalVars.RETURN_FAILED;
		}

		int ret = UMHSendHandling.cancelSend(item.getID());
		if (ret == GlobalVars.RETURN_SUCCESS) {
			item.setUMHFlag_New();
			item.updateUMHRelatedFields();
			item.sendToAllCCMsReplace();
		} else {
			log.error("TechAlarmHandling.CancelSending(), Cancel Failed");
		}
		item.logUMHCancelSend(user_profile);
		return ret;
	}

	/**
	 * set alarm flag (send to UMH) from Error to Wait when UMH link up
	 */
	public static void setAllFlagsToWait() {
		_buffer.setAllFlagsToWait();
	}

	/**
	 * set alarm flag (send to UMH) to Error when UMH link down
	 */
	public static void setAllFlagsToError() {
		_buffer.setAllFlagsToError();
	}

	/**
	 * UMH interface will tell OIE when alarms sent to UMH successfully; OIE then
	 * sets flags (send to UMH) to Success
	 */
	public static void setFlagsToSuccess(List<String> alarm_ids) {
		Iterator<String> it = alarm_ids.iterator();
		while (it.hasNext()) {
			String id = it.next();
			Tech_Alarm_Base alarm = _buffer.get(id);
			if (alarm != null) {
				it.remove();
				alarm.setUMHFlag_Sent();
				alarm.notifyUMHSendSuccess();
				alarm.updateUMHRelatedFields();
			}
		}
	}

	/**
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Tech_Alarm_JEYE
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_JEye(UserProfile user_profile, Tech_Alarm_JEYE data, boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_JEye() Start, Alarm ID =" + data.alarm_id);
		int ret;
		Tech_Alarm_JEyeCallin_Item item = new Tech_Alarm_JEyeCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_JEye() End");
		return ret;
	}

	/**
	 * getAllJEysAlarms
	 * 
	 * @return Tech_Alarm_JEYE[]
	 */
	public static Tech_Alarm_JEYE[] getAllJEysAlarms() {
		return _buffer.getAllJEysAlarms();
	}

	/**
	 * sendThresholdAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Tech_Alarm_TTDThreshold
	 * @return int
	 */
	public static int sendThresholdAlarmToUMH(UserProfile user_profile, Tech_Alarm_TTDThreshold data) {
		log.info("TechAlarmHandling.sendThresholdAlarmToUMH(), Alarm ID =" + data.alarm_id);
		Tech_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Tech_Alarm_TTDThreshold_Item item = new Tech_Alarm_TTDThreshold_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);
		}
		log.info("TechAlarmHandling.sendThresholdAlarmToUMH() End");
		return ret;
	}

	/**
	 * sendJEyeAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Tech_Alarm_JEYE
	 * @return int
	 */
	public static int sendJEyeAlarmToUMH(UserProfile user_profile, Tech_Alarm_JEYE data) {
		log.info("TechAlarmHandling.sendJEyeAlarmToUMH(), Alarm ID =" + data.alarm_id);
		Tech_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Tech_Alarm_JEye_Item item = new Tech_Alarm_JEye_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);

		}
		log.info("TechAlarmHandling.sendJEyeAlarmToUMH() End");
		return ret;
	}

	/**
	 * sendEAAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Tech_Alarm_EA
	 * @return int
	 */
	public static int sendEAAlarmToUMH(UserProfile user_profile, itransport.Tech_Alarm_EA data) {
		log.info("TechAlarmHandling.sendEAAlarmToUMH(), Alarm ID =" + data.alarmID);
		Tech_Alarm_Base old = _buffer.get(data.alarmID);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarmID);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Tech_Alarm_EA_Item item = new Tech_Alarm_EA_Item(data);

			log.debug("TechAlarmHandling.sendEAAlarmToUMH(),item=" + item);

			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);

		}
		log.info("TechAlarmHandling.sendEAAlarmToUMH() End");
		return ret;
	}

	/**
	 * sendSTAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Tech_Alarm_ST
	 * @return int
	 */
	public static int sendSTAlarmToUMH(UserProfile user_profile, Tech_Alarm_ST data) {
		log.info("TechAlarmHandling.sendSTAlarmToUMH(), Alarm ID =" + data.alarm_id);
		Tech_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Tech_Alarm_ST_Item item = new Tech_Alarm_ST_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);

		}
		log.info("TechAlarmHandling.sendSTAlarmToUMH() End");
		return ret;
	}

	/**
	 * 
	 * @param alarm_id_partial
	 */
	public static void removeOpeAlarm(String alarm_id_partial) {
		_buffer.removeByPartialAlarmID(alarm_id_partial);
	}

	/**
	 * CallinAlarm_New_ST
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Tech_Alarm_ST
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_ST(UserProfile user_profile, Tech_Alarm_ST data, boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_ST() Start, Alarm ID =" + data.alarm_id);
		int ret;
		Tech_Alarm_STCallin_Item item = new Tech_Alarm_STCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_ST() End");
		return ret;
	}

	/**
	 * OIE receives a new ST alarm from ST interface
	 * 
	 * @param alarm Tech_Alarm_ST_Item
	 */
	public static void handleNew(Tech_Alarm_ST_Item alarm) {
		log.info("TechAlarmHandling.handleNew(), ST Alarm=" + alarm.toString().replace("\n", ""));

		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return;
		}
		Tech_Alarm_Base old = _buffer.get(alarm.getID());

		if (old == null) { // a real new alarm comes from ST
			handleNewReal(alarm);
		} else { // the NEW alarm already exists in buffer (maybe we miss the
					// clear msg)
			handleNewDuplicate(old, alarm);
		}
	}

	private static int handleAckFromIWOpenST(Tech_Alarm_ST_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWOpenST(), ST Alarm=" + alarm.getID());
		// After getting ack from IW, save alarm to current DB
		alarm.sendAckToST();
		alarm.setStatusToAcknowledged();
		alarm.saveToDB();
		alarm.sendToAllCCMsAck();

		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * handleAckFromIWClosedST
	 * 
	 * @param alarm Tech_Alarm_ST_Item
	 * @return int
	 */
	private static int handleAckFromIWClosedST(Tech_Alarm_ST_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWClosedST(), ST Alarm=" + alarm.getID());

		alarm.sendAckToST();
		alarm.setStatusToClose();

		if (alarm.getAckTime() == 0) {
			alarm.setAckTime(System.currentTimeMillis());
		}

		UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());

		// tell all IWs that is alarm is closed
		alarm.sendToAllCCMsClose();
		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * a clear from EA, just the same as being clear by iw
	 * 
	 * @param EA_alarm Tech_Alarm_EA_Item
	 */
	public static int handleClearanceFromEA(Tech_Alarm_EA_Item _alarm) {

		log.info("TechAlarmHandling.handleClearanceFromEA(), Alarm =" + _alarm.getID());
		Tech_Alarm_Base old = _buffer.get(_alarm.getID());
		if (old != null && old.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_EA) {
			Tech_Alarm_EA_Item alarm = (Tech_Alarm_EA_Item) old;

			alarm.setClearTime(_alarm.getDetectionTime());

			if (alarm.isAcknowledged()) {
				return handleClearanceFromEA_Acked(alarm);
			} else {
				return handleClearanceFromEA_Open(alarm);
			}

		} else {
			log.error("TechAlarmHandling.handleClearanceFromEA(), Alarm ID not Found in Buffer, alarm_id="
					+ _alarm.getID());
			return GlobalVars.RETURN_FAILED;
		}

	}

	/**
	 * a clear from ST, just the same as being clear by iw
	 * 
	 * @param ST_alarm Tech_Alarm_ST_Item
	 */
	public static int handleClearanceFromST(Tech_Alarm_ST_Item _alarm) {

		log.info("TechAlarmHandling.handleClearanceFromST(), Alarm =" + _alarm.getID());
		Tech_Alarm_Base old = _buffer.get(_alarm.getID());
		if (old != null && old.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ST) {
			Tech_Alarm_ST_Item alarm = (Tech_Alarm_ST_Item) old;
			if (alarm.isAcknowledged()) {
				return handleClearanceFromST_Acked(alarm);
			} else {
				return handleClearanceFromST_Open(alarm);
			}
		} else {
			log.error("TechAlarmHandling.handleClearanceFromST(), Alarm ID not Found in Buffer, alarm_id="
					+ _alarm.getID());
			return GlobalVars.RETURN_FAILED;
		}

	}

	private static int handleClearanceFromEA_Acked(Tech_Alarm_EA_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromEA_Acked(), Alarm ID=" + alarm.getID());
		alarm.setStatusToClose();
		alarm.sendToAllCCMsClose();

		if (alarm.needSendCloseToUMH())
			UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());

		alarm.deleteFromDB();
		alarm.saveToHisDB();
		alarm.setGISFlag();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleClearanceFromEA_Open(Tech_Alarm_EA_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromEA_Open(), Alarm ID=" + alarm.getID() + ", clearTime="
				+ alarm.getClearTime());
		if (alarm.getClearTime() == 0) {
			alarm.setClearTime(System.currentTimeMillis());
		}
		alarm.sendToAllCCMsCloseWithoutAck();
		alarm.updateClearToDB();
		alarm.setGISFlag();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleClearanceFromST_Acked(Tech_Alarm_ST_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromST_Acked(), Alarm ID=" + alarm.getID());
		alarm.setStatusToClose();
		alarm.sendToAllCCMsClose();

		if (alarm.needSendCloseToUMH())
			UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());

		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleClearanceFromST_Open(Tech_Alarm_ST_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromST_Open(), Alarm ID=" + alarm.getID());
		if (alarm.getClearTime() == 0) {
			alarm.setClearTime(System.currentTimeMillis());
			alarm.sendToAllCCMsCloseWithoutAck();
			alarm.updateClearToDB();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static void initBufferFromDB_ST(Tech_Alarm_ST[] st) {
		log.info("TechAlarmHandling.initBufferFromDB_ST() Start, Data Len=" + st.length);
		for (int i = 0; i < st.length; i++) {
			String tempid = st[i].alarm_id;
			Tech_Alarm_ST_Item item = new Tech_Alarm_ST_Item(st[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_ST() End");
	}

	public static void initBufferFromDB_STCallin(Tech_Alarm_ST[] st) {
		log.info("TechAlarmHandling.initBufferFromDB_STCallin() Start, Data Len=" + st.length);
		for (int i = 0; i < st.length; i++) {
			String tempid = st[i].alarm_id;
			Tech_Alarm_STCallin_Item item = new Tech_Alarm_STCallin_Item(UserProfile.getNullUserProfile(), st[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_STCallin() End");
	}

	public static void initBufferFromDB_ItptCallin(Tech_Alarm_Itpt[] itpt) {
		log.info("TechAlarmHandling.initBufferFromDB_ItptCallin() Start, Data Len=" + itpt.length);
		for (int i = 0; i < itpt.length; i++) {
			String tempid = itpt[i].alarmID;
			Tech_Alarm_ItptCallin_Item item = new Tech_Alarm_ItptCallin_Item(UserProfile.getNullUserProfile(), itpt[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.info("TechAlarmHandling.initBufferFromDB_ItptCallin() End");
	}

	private static Tech_Alarm[] getHisAlarms_ST(long startDate, long endDate) {
		// get ST
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmST(startDate, endDate);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}
	}

	private static Tech_Alarm[] getHisAlarms_STCallin(long startDate, long endDate) {
		// get ST Callin
		try {
			Tech_Alarm[] ret = DB_Hist_UMH_Callin_Tech_Alarm.getSTCallinAlarms(startDate, endDate);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}
	}

	// //////////////////////////////////ver ERS
	// ///////////////////////////////////////
	public static void handleNew(Tech_Alarm_ERS_Item alarm) {
		log.info("TechAlarmHandling.handleNew(), ERS Alarm=" + alarm.toString().replace("\n", ""));

		if (!alarm.passFilter()) {
			log.info("Alarm Filtered for Alarm ID=" + alarm.getID());
			return;
		}

		Tech_Alarm_Base old = _buffer.get(alarm.getID());

		if (old == null) { // a real new alarm comes from ERS
			handleNewReal(alarm);
		} else { // the NEW alarm already exists in buffer (maybe we miss the
					// clear msg)
			handleNewDuplicate(old, alarm);
		}
	}

	private static int handleAckFromIWOpenERS(Tech_Alarm_ERS_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWOpenERS(), ERS Alarm=" + alarm.getID());
		// After getting ack from IW, save alarm to current DB
		alarm.sendAckToERS();
		alarm.setStatusToAcknowledged();
		alarm.saveToDB();
		alarm.sendToAllCCMsAck();

		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWOpenEA(Tech_Alarm_EA_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWOpenEA(), EA Alarm=" + alarm.getID());
		// After getting ack from IW, save alarm to current DB
		alarm.sendAckToEA();
		alarm.setStatusToAcknowledged();
		alarm._saved = true;
		alarm.saveToDB();
		alarm.sendToAllCCMsAck();

		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWClosedERS(Tech_Alarm_ERS_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWClosedERS(), ERS Alarm=" + alarm.getID());

		alarm.sendAckToERS();
		alarm.setStatusToClose();

		if (alarm.getAckTime() == 0) {
			alarm.setAckTime(System.currentTimeMillis());
		}

		// tell all IWs that is alarm is closed
		alarm.sendToAllCCMsClose();
		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleAckFromIWClosedEA(Tech_Alarm_EA_Item alarm) {
		log.info("TechAlarmHandling.handleAckFromIWClosedEA(), EA Alarm=" + alarm.getID());

		int result = GlobalVars.RETURN_FAILED;
		result = alarm.sendAckToEA();

		log.info("TechAlarmHandling.handleAckFromIWClosedEA(), send to EA =" + result);
		if (result == GlobalVars.RETURN_SUCCESS) {
			log.debug("TechAlarmHandling.handleAckFromIWClosedEA() 1");
			alarm.setStatusToClose();
			if (alarm.getAckTime() == 0) {
				alarm.setAckTime(System.currentTimeMillis());
			}

			// special for EA alarm close
			// if (alarm.isLinkFailure()) {
			// if (SystemStatusHandling.isSendSTExtLink())
			// UMHSendHandling.sendClose_UMH2(alarm.getID(),
			// alarm.getClearTime());
			// }
			// else {
			// UMHSendHandling.sendClose_UMH2(alarm.getID(),
			// alarm.getClearTime());
			// }

			// tell all IWs that is alarm is closed
			alarm.sendToAllCCMsClose();
			alarm.deleteFromDB();
			alarm.saveToHisDB();
			log.debug("TechAlarmHandling.handleAckFromIWClosedEA() 2");
		}
		return result;
	}

	/**
	 * a clear from ERS, just the same as being clear by iw
	 * 
	 * @param ERS_alarm Tech_Alarm_ERS_Item
	 */
	public static int handleClearanceFromERS(Tech_Alarm_ERS_Item _alarm) {

		log.info("TechAlarmHandling.handleClearanceFromERS() ERS Alarm=" + _alarm.getID());
		Tech_Alarm_Base old = _buffer.get(_alarm.getID());
		if (old != null && old.getAlarmType() == Tech_Alarm_Base.TECH_ALARM_ERS) {
			Tech_Alarm_ERS_Item alarm = (Tech_Alarm_ERS_Item) old;
			if (alarm.isAcknowledged()) {
				return handleClearanceFromERS_Acked(alarm);
			} else {
				return handleClearanceFromERS_Open(alarm);
			}
		} else {
			log.error("TechAlarmHandling.handleClearanceFromERS(), Alarm ID not Found in Buffer, alarm_id="
					+ _alarm.getID());
			return GlobalVars.RETURN_FAILED;
		}

	}

	private static int handleClearanceFromERS_Acked(Tech_Alarm_ERS_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromERS_Acked(), Alarm ID=" + alarm.getID());
		alarm.setStatusToClose();
		alarm.sendToAllCCMsClose();

		alarm.deleteFromDB();
		alarm.saveToHisDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleClearanceFromERS_Open(Tech_Alarm_ERS_Item alarm) {
		log.info("TechAlarmHandling.handleClearanceFromERS_Open(), Alarm ID=" + alarm.getID());
		if (alarm.getClearTime() == 0) {
			alarm.setClearTime(System.currentTimeMillis());

		}
		alarm.sendToAllCCMsCloseWithoutAck();
		alarm.updateClearToDB();
		return GlobalVars.RETURN_SUCCESS;
	}

	public static void initBufferFromDB_ERS(Tech_Alarm_ERS[] ers) {
		log.info("TechAlarmHandling.initBufferFromDB_ERS() Start, Data Len=" + ers.length);
		for (int i = 0; i < ers.length; i++) {
			String tempid = ers[i].alarm_id;
			Tech_Alarm_ERS_Item item = new Tech_Alarm_ERS_Item(ers[i]);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
		log.debug("TechAlarmHandling.initBufferFromDB_ERS() End");
	}

	private static Tech_Alarm[] getHisAlarms_ERS(long startDate, long endDate) {
		try {
			Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmERS(startDate, endDate);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}
	}

	private static itransport.Tech_Alarm[] getHisAlarms_EA(long startDate, long endDate) {

		try {
			itransport.Tech_Alarm[] ret = DB_His_Tech_Alarm.getHistTechAlarmEA(startDate, endDate);
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm[0];
		}

	}

	// /////////////////////////////////////end
	// ERS/////////////////////////////////////

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static String[] getCallerOrigin() {
		try {
			String[] ret = DB_Tech_Alarm.getCallerOrigin();
			return ret;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new String[0];
		}

	}

	public static int CallinAlarm_New_EA(UserProfile user_profile, itransport.Tech_Alarm_EA data, boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_EA() Start, Alarm ID =" + data.alarmID);
		int ret;
		Tech_Alarm_EACallin_Item item = new Tech_Alarm_EACallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_ST() End");
		return ret;
	}

	public static int CallinAlarm_New_Itpt(UserProfile user_profile, itransport.Tech_Alarm_Itpt data, boolean send) {
		log.info("TechAlarmHandling.CallinAlarm_New_Itpt() Start, Alarm =" + data.toString().replace("\n", ""));
		int ret;
		Tech_Alarm_ItptCallin_Item item = new Tech_Alarm_ItptCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("TechAlarmHandling.CallinAlarm_New_Itpt() End");
		return ret;
	}

	public static void checkEASubSystemsLinkHealthStatus() {
		Tech_Alarm_EA_Item[] alarmList = _buffer.getAllEAAlarms();

		// Check sub systems down/up dates
		Map<String, Date> ssDown = new HashMap<String, Date>();
		Map<String, Date> ssUp = new HashMap<String, Date>();
		Set<String> conn_ids = new HashSet<String>();

		for (Tech_Alarm_EA_Item alarm : alarmList) {

			String conn_id = DB_EAC_Sys_Health_Mapping.getConnId(alarm.getData().equipID);

			if (conn_id != null) {

				log.info("checkEASubSystemsLinkHealthStatus - alarmID:" + alarm.getData().alarmID + " - equipID:"
						+ alarm.getData().equipID + " - status:" + alarm.getData().status + " => conn_id:" + conn_id);

				if (alarm.getData().clearDate == 0) {
					// If the alarm is open

					Date openDate = new Date(alarm.getData().detTime);
					if (!ssDown.containsKey(conn_id) || openDate.before(ssDown.get(conn_id))) {
						// we try to determine the date of the oldest open alarm
						ssDown.put(conn_id, openDate);
						conn_ids.add(conn_id);
					}
				} else {
					// If the alarm is closed
					Date clearDate = new Date(alarm.getData().clearDate);
					if (!ssUp.containsKey(conn_id) || clearDate.after(ssUp.get(conn_id))) {
						// We try to determine the date of the latest closed
						// alarm
						ssUp.put(conn_id, clearDate);
						conn_ids.add(conn_id);
					}
				}
			}
		}

		// remove all the end dates for conn_id where an alarm is still open
		for (String conn_id : ssDown.keySet()) {
			ssUp.remove(conn_id);
		}

		// check if conn is up or down
		for (String conn_id : conn_ids) {
			Date downDate = ssDown.get(conn_id);
			Date upDate = ssUp.get(conn_id);

			log.info("checkEASubSystemsLinkHealthStatus - conn_id:" + conn_id + " => downDate:" + downDate
					+ " - upDate:" + upDate);

			if (downDate == null) {
				SystemStatusHandling.EA_SubSystem_Linkup(conn_id, upDate);
			} else if (upDate == null) {
				SystemStatusHandling.EA_SubSystem_LinkDown(conn_id, downDate);
			} else if (upDate.after(downDate)) {
				SystemStatusHandling.EA_SubSystem_Linkup(conn_id, upDate);
			} else {
				SystemStatusHandling.EA_SubSystem_LinkDown(conn_id, downDate);
			}
		}
	}
}
