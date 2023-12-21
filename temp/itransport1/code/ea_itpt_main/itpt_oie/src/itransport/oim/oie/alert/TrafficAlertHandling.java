package itransport.oim.oie.alert;

import java.util.HashMap;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.Traffic_Alert;
import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_GLIDE;
import itransport.Traffic_Alert_Inference;
import itransport.Traffic_Alert_ST;
import itransport.byteSeqHolder;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.his.DB_His_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.intf.emas.EMAS_SFTP_Traffic_Alert;
import itransport.oim.oie.intf.glide.Glide_DetectNoDataTask;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransportEA.AlertSnapshotData;
import itransportEA.Traffic_Alert_EA;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The implementation of traffic handling logic
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003 Update: Now any duplicated alert (same ID found in
 *          buffer, no matter in what status) will be ignored. ----Chen Gang
 *          Dec. 4, 2003
 */

public class TrafficAlertHandling {
	private static Logger log = Logger.getLogger(TrafficAlertHandling.class);
	private static Traffic_Alert_Buffer _buffer = Traffic_Alert_Buffer.getInstance();
	private static java.util.Map<String, Vector<Traffic_Alert_SnapShot_Item>> _snap_shot_req_buffer = new HashMap<String, Vector<Traffic_Alert_SnapShot_Item>>();

	public static int handleSnapShotReply(String alertID, AlertSnapshotData snapshot) {
		log.debug("TrafficAlertHandling.handleSnapShotReply START");
		if (_snap_shot_req_buffer.containsKey(alertID)) {
			Vector<Traffic_Alert_SnapShot_Item> vtr = _snap_shot_req_buffer.get(alertID);

			// FIFO
			Traffic_Alert_SnapShot_Item item = vtr.get(0);

			itransport.byteSeqHolder byteSeq = new itransport.byteSeqHolder();
			vtr.remove(0);
			log.debug("TrafficAlertHandling.handleSnapShotReply Retrieve user profile = " + item.userID);
			UserProfile profile = UserLogHandling.retrieveUserProfile(item.userID);

			log.debug("TrafficAlertHandling.handleSnapShotReply : byteSeqSize =" + snapshot.snapshotFile.length);

			byte[] return_byte = new byte[snapshot.snapshotFile.length];

			for (int i = 0; i < snapshot.snapshotFile.length; i++) {
				return_byte[i] = snapshot.snapshotFile[i];
			}

			// return_byte = new byte[3];
			// return_byte[0] = 1;
			// return_byte[1] = 2;
			// return_byte[2] = 3;

			byteSeq.value = return_byte;

			if (profile != null) {
				log.debug("TrafficAlertHandling.handleSnapShotReply : Returning snapshot item to userID = "
						+ item.userID + ", IW ID = " + profile.getIwID() + ". alertID =" + alertID + ", byteSeq.value ="
						+ byteSeq.value.length);
				return CorbaClientIWs.OC_ReturnImageSnapshot(profile.getIwID(), alertID, return_byte);
			} else {
				log.debug("TrafficAlertHandling.handleSnapShotReply Fail to find profile = " + item.userID
						+ ". alertID =" + alertID);
				return GlobalVars.RETURN_FAILED;
			}

		} else {
			log.debug(
					"TrafficAlertHandling.handleSnapShotReply END : Error: No existing unreplied snapshot request can be found!");
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	public static void handleSnapShotRequest(String userID, String alertID) {
		log.debug("TrafficAlertHandling.handleSnapShotRequest START : userID =" + userID + ", alertID =" + alertID);
		if (_snap_shot_req_buffer.containsKey(alertID)) {
			log.debug("TrafficAlertHandling.handleSnapShotRequest 1 ");
			java.util.Vector<Traffic_Alert_SnapShot_Item> userID_List = _snap_shot_req_buffer.get(alertID);
			Traffic_Alert_SnapShot_Item item = new Traffic_Alert_SnapShot_Item(userID, alertID);
			userID_List.add(item);

		} else {
			log.debug("TrafficAlertHandling.handleSnapShotRequest 2 ");
			java.util.Vector<Traffic_Alert_SnapShot_Item> vtr = new Vector<Traffic_Alert_SnapShot_Item>();
			Traffic_Alert_SnapShot_Item item = new Traffic_Alert_SnapShot_Item(userID, alertID);
			vtr.add(item);
			_snap_shot_req_buffer.put(alertID, vtr);

		}
		log.debug("TrafficAlertHandling.handleSnapShotRequest END ");
	}

	public static Traffic_Alert_Base getAlert(String alertID) {
		return _buffer.get(alertID);
	}

	public static int handleNew(Traffic_Alert_Base alert) {
		if (!alert.passFilter()) {
			log.debug("TrafficAlertHandling.handleNew(), To Be Filtered, alert=" + alert.toString());
			return GlobalVars.RETURN_SUCCESS;
		}

		Traffic_Alert_Base old = null;
		if (alert instanceof Traffic_Alert_EA_Item) {
			old = _buffer.get(alert.getAlertOrigin());
		} else {
			if (alert instanceof Traffic_Alert_EMAS_Item) {
				old = _buffer.get(alert.getID().substring(0, alert.getID().lastIndexOf("_")));
			} else {
				old = _buffer.get(alert.getID());
			}
		}

		/**
		 * Record the last UCD Traffic Alert so that OIE will raise NDU technical alarm
		 * to UMH where there is prolonged period of no UCD Traffic Alert
		 */
		if (alert.getID().contains("UCD")) {
			Glide_DetectNoDataTask.setLatestUCDTrafficAlert(alert.getDetectTime());
		}

		if (old == null) { // it is really a new one
			log.debug("TrafficAlertHandling.handleNew() handleNewReal alertID =" + alert.getID());
			return handleNewReal(alert);
		} else { // it's an existing traffic alert
			log.debug("TrafficAlertHandling.handleNew() handleNewDuplicate alertID =" + alert.getID());

			if (alert instanceof Traffic_Alert_EA_Item) {
				return handleNewEaDuplicate(alert, old);
			} else {
				if (alert instanceof Traffic_Alert_EMAS_Item) {
					return handleNewEmasDuplicate(alert, old);
				} else {
					return handleNewDuplicate(alert, old);
				}
			}
		}
	}

	public static boolean isAlertInBuffer(String alertID) {
		return !_buffer.isNew(alertID);
	}

	private static int handleNewReal(Traffic_Alert_Base alert) {
		log.debug("TrafficAlertHandling.handleNewReal(), alert value is:\n" + alert.toString());

		if (alert instanceof Traffic_Alert_EA_Item) {
			_buffer.add(alert.getAlertOrigin(), alert);
		} else {
			if (alert instanceof Traffic_Alert_EMAS_Item) {
				_buffer.add(alert.getID().substring(0, alert.getID().lastIndexOf("_")), alert);
			} else {
				_buffer.add(alert.getID(), alert);
			}
		}

		if (!alert.sendToAllCCMs()) {
			log.debug("TrafficAlertHandling.handleNewReal() send to CCM Fails");
		} else {
			log.debug("TrafficAlertHandling.handleNewReal() send to CCM Success");
		}

		// save to database as soon as the alert arrived

		if (!alert.saveToDB()) {
			log.debug("TrafficAlertHandling.handleNewReal() saveToDB Fails");
		} else {
			log.debug("TrafficAlertHandling.handleNewReal() saveToDB Success");
		}
		log.debug("TrafficAlertHandling.handleNewReal() END");
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewDuplicate(Traffic_Alert_Base alert, Traffic_Alert_Base old) {
		log.debug("TrafficAlertHandling.handleNewDuplicate(), Acked Alert Found in Buffer, To Ignore, Alert="
				+ alert.toString());
		/*
		 * 
		 * // The duplicated behaviour is changed for CR on 2016/08/29. New Traffic
		 * Alert will be automatic marked as "Duplicate" instead.
		 * 
		 * alert.sendAckToOrg(); // send ack back to origin even if the alert is //
		 * ignored
		 * 
		 */
		if (old.isAcknowledged()) {
			handleAck(null, alert, Traffic_Alert_Base.QALIF_DUPLICATED);
		} else {
			alert.sendAckToOrg();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewEaDuplicate(Traffic_Alert_Base alert, Traffic_Alert_Base old) {
		/*
		 * 
		 * // The duplicated behaviour is changed for CR on 2016/08/29. New Traffic
		 * Alert will be automatic marked as "Duplicate" instead.
		 * 
		 * // Ack old traffic alert if(!old.isAcknowledged()) { handleAck(null,
		 * old.getAlertOrigin(), Traffic_Alert_Base.QALIF_UNVERIFIED); }
		 * 
		 * // Handle the new alert handleNewReal(alert);
		 */
		if (old.isAcknowledged()) {
			handleAck(null, alert, Traffic_Alert_Base.QALIF_DUPLICATED);
		} else {
			handleAck(null, old.getID(), Traffic_Alert_Base.QALIF_UNVERIFIED);
			handleNewReal(alert);
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewEmasDuplicate(Traffic_Alert_Base alert, Traffic_Alert_Base old) {
		/*
		 * 
		 * // The duplicated behaviour is changed for CR on 2016/08/29. New Traffic
		 * Alert will be automatic marked as "Duplicate" instead.
		 * 
		 * // Ack old traffic alert if(!old.isAcknowledged()) { handleAck(null,
		 * old.getID(), Traffic_Alert_Base.QALIF_UNVERIFIED); }
		 * 
		 * // Handle the new alert handleNewReal(alert);
		 */
		if (old.isAcknowledged()) {
			handleAck(null, alert, Traffic_Alert_Base.QALIF_DUPLICATED);
		} else {
			handleAck(null, old.getID(), Traffic_Alert_Base.QALIF_UNVERIFIED);
			handleNewReal(alert);
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	public static int handleAck(UserProfile user_profile, String alert_id, char qualif) {
		// 8.4.4.3 Operator acknowledges an alert
		log.debug("TrafficAlertHandling.handleAck(), User_profile=" + user_profile + ", Alert_id=" + alert_id
				+ ", Qualif=" + qualif);
		Traffic_Alert_Base alert = _buffer.get(alert_id);

		if (alert == null) {
			int index = alert_id.lastIndexOf("_");
			if (index != -1) {
				alert = _buffer.get(alert_id.substring(0, index));
			}

			if (alert == null) {
				log.error("Alert ID not found in buffer for alert id=" + alert_id);
				return GlobalVars.RETURN_FAILED;
			}
		}

		return handleAck(user_profile, alert, qualif);
	}

	private static int handleAck(UserProfile user_profile, Traffic_Alert_Base alert, char qualif) {
		if (alert == null) {
			log.error("Error: Alert is null ");
			return GlobalVars.RETURN_FAILED;
		}

		alert.setUser(user_profile);
		switch (qualif) {
		case Traffic_Alert_Base.QALIF_TRUE:
		case Traffic_Alert_Base.QALIF_FALSE:
		case Traffic_Alert_Base.QALIF_UNVERIFIED:
			alert.setQualif(qualif);
			alert.setAcknowledged();
			alert.sendAckToOrg(); // this only for emas/st/ea alerts, for other
									// alerts, this function will do nothing
			alert.sendToAllCCMsAck();
			alert.deleteFromDB();
			alert.saveToHisDB();
			return GlobalVars.RETURN_SUCCESS;
		case Traffic_Alert_Base.QALIF_DUPLICATED:
			alert.setQualif(qualif);
			alert.setAcknowledged();
			alert.sendAckToOrg(); // this only for emas/st/ea alerts, for other
									// alerts, this function will do nothing
			// Duplicate is not saved in DB & CCM; therefore, no send to DB and CCM
			// alert.sendToAllCCMsAck();
			// alert.deleteFromDB();
			alert.saveToHisDB();
			return GlobalVars.RETURN_SUCCESS;
		default:
			Exception e = new Exception("Wrong Qualification Type=" + qualif + " For Alert ID=" + alert.getID());
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int handleNew(itransport.structAIDTrafficAlert[] alert_list) {
		log.debug("TrafficAlertHandling.handleNew(), IFM alert from DEM");
		// The IFM traffic alert come from DEM
		int ret = GlobalVars.RETURN_SUCCESS;
		for (int i = 0; i < alert_list.length; i++) {
			itransport.structAIDTrafficAlert aid = alert_list[i];
			Traffic_Alert_Inference alert_data = new Traffic_Alert_Inference("", "", aid.det_time, (byte) 0, 0,
					aid.start_point, aid.end_point, // ack date
					aid.eway_flag, aid.duration, aid.road_name, aid.aid_segment_id, ' ', aid.start_km, aid.end_km, "",
					"", aid.eway_dir); // end point desc

			Traffic_Alert_DEM_Item alert = new Traffic_Alert_DEM_Item(alert_data);

			if (handleNew(alert) == GlobalVars.RETURN_FAILED) {
				ret = GlobalVars.RETURN_FAILED;
			}
		}
		// return GlobalVars.RETURN_FAILED if any one in the alert list failed
		return ret;
	}

	public static itransport.Traffic_Alert[] getCurrentAlerts() {
		log.debug("TrafficAlertHandling.GetCurrentAlerts()");
		return _buffer.getCurrentAlerts();
	}

	public static void initBufferFromEMAS2(Traffic_Alert_EMAS[] alert) {
		// init buffer from emas
		_buffer.add(alert);
	}

	public static void initBufferFromGlide(Traffic_Alert_GLIDE[] alert_glide) {
		// init buffer from glide
		_buffer.add(alert_glide);
	}

	public static void initBufferFromST(Traffic_Alert_ST[] alert) {

		log.debug("TrafficAlertHandling.initBufferFromST() Start, Data len=" + alert.length);
		// Once the ST link is established, OI engine will use
		// get ST traffic alert to update Traffic_Alert_Buffe
		_buffer.add(alert);
		log.debug("TrafficAlertHandling.initBufferFromST() End");

	}

	public static void initBufferFromEA(Traffic_Alert_EA[] alert) {

		log.debug("TrafficAlertHandling.initBufferFromEA() Start, Data len=" + alert.length);
		// Once the EA link is established, OI engine will use
		// get EA traffic alert to update Traffic_Alert_Buffe
		_buffer.add(alert);
		log.debug("TrafficAlertHandling.initBufferFromEA() End");

	}

	public static void initBufferForAID() {
		log.debug("TrafficAlertHandling.initBufferForAID() Start");
		try {
			Traffic_Alert_Inference[] alerts = DB_Traffic_Alert.getAllAID();
			_buffer.add(alerts);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("TrafficAlertHandling.initBufferForAID() End");
	}

	public static Traffic_Alert[] getHistTrafficAlerts(String alertSource, long startDate, long endDate) {
		Traffic_Alert[] returnVal = null;
		log.debug("getHistTrafficAlerts(), alertSource=" + alertSource + ",startDate="
				+ new java.util.Date(startDate).toString() + ",endDate=" + new java.util.Date(endDate).toString());
		try {
			if ((alertSource.equals(Traffic_Alert_Base.ORIGIN_EMAS_SOS))
					|| (alertSource.equals(Traffic_Alert_Base.ORIGIN_EMAS_DET))
					|| alertSource.equals(Traffic_Alert_Base.ORIGIN_EMAS_CLAID)) {
				returnVal = DB_His_Traffic_Alert.getHistTrafficAlertEMAS(alertSource, startDate, endDate);
			} else if (alertSource.equals(Traffic_Alert_Base.ORIGIN_GLIDE)) {
				returnVal = DB_His_Traffic_Alert.getHistTrafficAlertGLIDE(startDate, endDate);
			} else if (alertSource.equals(Traffic_Alert_Base.ORIGIN_INFERENCE)) {
				returnVal = DB_His_Traffic_Alert.getHistTrafficAlertInference(startDate, endDate);
			} else if (alertSource.equals(Traffic_Alert_Base.ORIGIN_ST_DET)) {
				returnVal = DB_His_Traffic_Alert.getHistTrafficAlertST(alertSource, startDate, endDate);
			} else if ((alertSource.equals(Traffic_Alert_Base.ORIGIN_MHA))
					|| (alertSource.equals(Traffic_Alert_Base.ORIGIN_FAX))) {
				log.debug("TrafficAlertHandling.getHistTrafficAlerts() source not handled - " + alertSource);
			} else if (alertSource.equals(Traffic_Alert_Base.ORIGIN_EA_DET)) {
				returnVal = DB_His_Traffic_Alert.getHistTrafficAlertEA(startDate, endDate);
			} else {
				log.debug("TrafficAlertHandling.getHistTrafficAlerts() source not handled - " + alertSource);
			}

			log.debug("getHistTrafficAlerts(), END result=" + returnVal.length);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		return returnVal;
	} // end getHistTrafficAlerts

	public static TrafficAlertCamInfo getCameraInfo(String alertID) {
		log.debug("TrafficAlertHandling.getCameraInfo(" + alertID + ") START");

		TrafficAlertCamInfo cameraInfo = null;
		try {

			Traffic_Alert_Base alert = TrafficAlertHandling.getAlert(alertID);
			if (alert != null) { // protect against not found
				switch (alert.getAlertType()) {
				case Traffic_Alert_Base.ALERT_TYPE_EMAS:
					log.debug("Alert [" + alertID + "] is of EMAS type.");
					Traffic_Alert_EMAS_Item emasAlert = (Traffic_Alert_EMAS_Item) alert;
					if (emasAlert.getAlertOrigin().equals(Traffic_Alert_Base.ORIGIN_EMAS_SOS)) {
						// *SOS
						log.debug("Alert [" + alertID + "] is of SOS origin.");
						cameraInfo = DB_Equipment.getCameraInfoForSOS(emasAlert);
					} else if (emasAlert.getAlertOrigin().equals(Traffic_Alert_Base.ORIGIN_EMAS_DET)) {
						log.debug("Alert [" + alertID + "] is of DET origin.");
						// *DET
						cameraInfo = DB_Equipment.getCameraInfoForDET(emasAlert);
					} else {
						// No other EMAS alert types to be handled. No action
						// required
						log.debug("Alert [" + alertID + "] is of unknown origin (non SOS & non DET)");
					}
					break;
				case Traffic_Alert_Base.ALERT_TYPE_GLIDE:
					log.debug("Alert [" + alertID + "] is of GLIDE type.");
					Traffic_Alert_GLIDE_Item glideAlert = (Traffic_Alert_GLIDE_Item) alert;
					// *UCD
					log.debug("Alert [" + alertID + "] is of UCD origin.");
					cameraInfo = DB_Equipment.getCameraInfoForUCD(glideAlert);
					break;
				case Traffic_Alert_Base.ALERT_TYPE_Inference:
					log.debug("Alert [" + alertID + "] is of INFERENCE type.");
					Traffic_Alert_DEM_Item aidAlert = (Traffic_Alert_DEM_Item) alert;
					if (aidAlert.isOnExpWay()) {
						// *AID - Eway
						log.debug("Alert [" + alertID + "] is of on Eway.");
						cameraInfo = DB_Equipment.getCameraInfoForAIDEway(aidAlert);
					} else {
						// *AID - Arterial
						log.debug("Alert [" + alertID + "] is of on Arterial.");
						cameraInfo = DB_Equipment.getCameraInfoForAIDArterial(aidAlert);
					}
					break;
				case Traffic_Alert_Base.ALERT_TYPE_ST:
					log.debug("Alert [" + alertID + "] is of ST type.");
					Traffic_Alert_ST_Item stAlert = (Traffic_Alert_ST_Item) alert;
					if (stAlert.getAlertOrigin().equals(Traffic_Alert_Base.ORIGIN_ST_SOS)) {
						// *SOS
						log.debug("Alert [" + alertID + "] is of SOS origin.");
						cameraInfo = DB_Equipment.getCameraInfoForSOS(stAlert);
					} else if (stAlert.getAlertOrigin().equals(Traffic_Alert_Base.ORIGIN_ST_DET)) {
						log.debug("Alert [" + alertID + "] is of DET origin.");
						// *DET
						cameraInfo = DB_Equipment.getCameraInfoForDET(stAlert);
					} else {
						// No other ST alert types to be handled. No action
						// required
						log.debug("Alert [" + alertID + "] is of unknown origin (non SOS & non DET)");
					}
					break;
				default:

					// No other Alert Types to be handled. No action required
					log.debug("Alert [" + alertID + "] is of unknown origin!!");
					break;
				} // end switch
			}

		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("TrafficAlertHandling.getCameraInfo() END");

		return cameraInfo;
	} // end getCameraInfo()

	public static int getEmasImageSnapshot(String alertId, byteSeqHolder snapshotFile) {
		int status = GlobalVars.RETURN_FAILED;

		try {
			Traffic_Alert_Base alert = _buffer.get(alertId.substring(0, alertId.lastIndexOf("_")));
			if (alert != null) {
				if (alert instanceof Traffic_Alert_EMAS_Item) {
					Traffic_Alert_EMAS_Item data = (Traffic_Alert_EMAS_Item) alert;
					String imageFilename = data.getImageFilename();
					status = EMAS_SFTP_Traffic_Alert.retrieveEmasTrafficAlertImage(imageFilename, snapshotFile);
				} else {
					log.warn("alertId=" + alertId + " is not a EMAS Traffic Alert!");
					status = GlobalVars.RETURN_FAILED;
				}
			} else {
				log.warn("Cannot find alertId=" + alertId + " in EMAS Traffic Alert Buffer!");
				status = GlobalVars.RETURN_FAILED;
			}
		} catch (Exception ex) {
			log.error("Error in getEmasImageSnapshot", ex);
			status = GlobalVars.RETURN_FAILED;
		}

		if (status == GlobalVars.RETURN_FAILED) {
			snapshotFile.value = new byte[0];
		}
		return status;
	}

}
