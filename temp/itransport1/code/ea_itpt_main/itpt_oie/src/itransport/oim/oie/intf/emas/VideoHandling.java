package itransport.oim.oie.intf.emas;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.VideoMonitorInfoStruct;
import itransport.oim.oie.alert.TrafficAlertCamInfo;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: VideoHandling
 * </p>
 * <p>
 * Description: Handles camera switching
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

public class VideoHandling {
	private static Logger log = Logger.getLogger(VideoHandling.class);

	private static VideoCMDBuffer _mon_ctrl_buffer = VideoCMDBuffer.createInstance();
	private static VideoCMDBuffer _cam_ctrl_buffer = VideoCMDBuffer.createInstance();

	public static VideoMonitorInfoStruct[] getVideoMonitorList() {
		log.debug("VideoHandling.getVideoMonitorList() START");
		VideoMonitorInfoStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getVideoMonitorList();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VideoHandling.getVideoMonitorList() END");
		return returnStruct;
	} // end getVideoMonitorList()

	public static boolean setCameraToMonitor(UserProfile user_profile, TrafficAlertCamInfo cameraInfo, String monID) {
		log.debug("VideoHandling.setCameraToMonitor() START");

		// unable to proceed if either camera info or Monitor info not available
		if (cameraInfo == null || monID == null) {
			return false;
		}

		GregorianCalendar calendar = new GregorianCalendar();
		int sec = calendar.get(Calendar.SECOND);
		int msec = calendar.get(Calendar.MILLISECOND);

		int returnVal;
		// 1) link camera to Monitor
		EMAS_RC_MonControl_Item monItem = new EMAS_RC_MonControl_Item(user_profile, monID, cameraInfo.getCameraID());
		monItem.setCommandID(sec, msec);
		returnVal = monItem.sendToEMAS();
		_mon_ctrl_buffer.add(monItem.getID(), monItem);
		if (returnVal == GlobalVars.RETURN_FAILED) { // the return value only
														// check against corba
														// call failure.
			log.debug("VideoHandling.setCameraToMonitor() Failed");
			return false;
		}
		// monItem.log(); // no need to log monitor switching

		// 2) preset camera
		EMAS_RC_CamControl_Item camItem = new EMAS_RC_CamControl_Item(user_profile, cameraInfo.getCameraID(),
				"" + cameraInfo.getPresetID());
		camItem.setCommandID(sec, msec + 1); // +1 to ensure different ID from
												// above.
		returnVal = camItem.sendToEMAS();
		_cam_ctrl_buffer.add(camItem.getID(), camItem);
		if (returnVal == GlobalVars.RETURN_FAILED) { // the return value only
														// check against corba
														// call failure.
			log.debug("VideoHandling.setCameraToMonitor() Failed");
			return false;
		}
		// camItem.log(); // no need to log camera setting

		log.debug("VideoHandling.setCameraToMonitor() END");

		return true;
	} // end setCameraToMonitor()

	public static boolean isMonitorControl(String cmdID) {
		return _mon_ctrl_buffer.exist(cmdID);
	}

	public static boolean isCameraControl(String cmdID) {
		return _cam_ctrl_buffer.exist(cmdID);
	}

	public static void handleMonCCSAck(String cmdID, int ackCode) {
		EMAS_RC_MonControl_Item item = (EMAS_RC_MonControl_Item) _mon_ctrl_buffer.get(cmdID);
		if (item == null) { // not found
			return;
		}
		item.setCCSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_mon_ctrl_buffer.remove(cmdID);
		}
	}

	public static void handleMonFELSAck(String cmdID, int ackCode) {
		EMAS_RC_MonControl_Item item = (EMAS_RC_MonControl_Item) _mon_ctrl_buffer.get(cmdID);
		if (item == null) { // not found
			return;
		}
		item.setFELSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_mon_ctrl_buffer.remove(cmdID);
		}
	}

	public static void handleCamCCSAck(String cmdID, int ackCode) {
		EMAS_RC_CamControl_Item item = (EMAS_RC_CamControl_Item) _cam_ctrl_buffer.get(cmdID);
		if (item == null) { // not found
			return;
		}
		item.setCCSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_cam_ctrl_buffer.remove(cmdID);
		}
	}

	public static void handleCamFELSAck(String cmdID, int ackCode) {
		EMAS_RC_CamControl_Item item = (EMAS_RC_CamControl_Item) _cam_ctrl_buffer.get(cmdID);
		if (item == null) { // not found
			return;
		}
		item.setFELSAckCode(ackCode);
		if (item.isAcknowledged()) {
			item.saveAckStatus();
			_cam_ctrl_buffer.remove(cmdID);
		}
	}

	public VideoHandling() {
	}

	public static class JobMon extends SchedJob {
		@Override
		public void exec() {
			_mon_ctrl_buffer.checkTimeout();
		}
	}

	public static class JobCam extends SchedJob {
		@Override
		public void exec() {
			_cam_ctrl_buffer.checkTimeout();
		}
	}

}

/**
 * 
 * <p>
 * Title: Buffer
 * </p>
 * <p>
 * Description: This is implements a hashtable to record the EMAS commands so
 * that when the ack comes, the commands can be tallied. A thread is runned to
 * remove items that have been in memory for quite some time, but not
 * acknowledged. This buffer will work only on EMAS_RC_Base objects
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
class VideoCMDBuffer {
	private final Map<String, Object> _buffer = new HashMap<String, Object>();

	// private final int CCS_ACK_TIMEOUT;
	// private final int FELS_ACK_TIMEOUT;

	public synchronized void checkTimeout() {
		Iterator<String> it = _buffer.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next();
			EMAS_RC_Base item = (EMAS_RC_Base) _buffer.get(key);
			if (item.checkTimeOut(Configs.getEMAS_RC_CCS_ACK_TIMEOUT(), Configs.getEMAS_RC_FELS_ACK_TIMEOUT())) {
				item.saveAckStatus();
				it.remove(); // _buffer.remove(key);
			}
		}
	}

	public synchronized static VideoCMDBuffer createInstance() {
		return new VideoCMDBuffer();
	}

	public synchronized void add(String key, Object item) {
		_buffer.put(key, item);
	}

	public synchronized Object get(String key) {
		return _buffer.get(key);
	}

	public synchronized boolean exist(String key) {
		return _buffer.containsKey(key);
	}

	public synchronized boolean remove(String key) {
		Object item = _buffer.remove(key);
		if (item == null) {
			return false;
		}
		return true;
	}

}
