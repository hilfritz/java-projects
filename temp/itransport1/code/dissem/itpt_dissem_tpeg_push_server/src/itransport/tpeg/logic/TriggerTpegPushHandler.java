package itransport.tpeg.logic;

import itransport.tpeg.dataobject.FileWrapper;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.dataobject.TpegUserDO;
import itransport.tpeg.db.TpegDAO;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/**
 * This class will handle the triggering of TPEG Push
 * 
 * @author kokkuan.ang
 * 
 */
public class TriggerTpegPushHandler {

	/**
	 * This method will handle the triggering of TPEG Push
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	public static void handleTriggerTpegPush(String tpegType) throws Exception {
		if (TpegConstants.TPEG_TYPE_INCIDENT.equals(tpegType)) {
			handleTpegIncident(tpegType);
		} else if (TpegConstants.TPEG_TYPE_TECH_ALARM.equals(tpegType)) {
			handleTpegTechAlarm(tpegType);
		} else if (TpegConstants.TPEG_TYPE_TRAFFIC_SPEED.equals(tpegType)) {
			handleTpegTrafficSpeed(tpegType);
		} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME.equals(tpegType)) {
			handleTpegTravelTime(tpegType);
		} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA.equals(tpegType)) {
			handleTpegTravelTimeEA(tpegType);
		} else if (TpegConstants.TPEG_TYPE_ROADWORK.equals(tpegType)) {
			handleTpegRoadwork(tpegType);
		} else if (TpegConstants.TPEG_TYPE_PLANNED_ROADWORK.equals(tpegType)) {
			handleTpegPlannedRoadwork(tpegType);
		} else {
			// Unsupported TPEG type
			throw new Exception("Error in handleTriggerTpegPush: tpegType=" + tpegType + " is not supported TPEG Type!");
		}
	}

	/**
	 * Handle TPEG Incident
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegIncident(String tpegType) throws Exception {
		TpegIncidentXmlGenerator.generateTpegIncidentXml();
		triggerPushToWebServer(tpegType);
	}

	/**
	 * Handle TPEG Technical Alarm
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegTechAlarm(String tpegType) throws Exception {
		TpegTechAlarmXmlGenerator.generateTpegTechAlarmXml();
		triggerPushToWebServer(tpegType);
	}

	/**
	 * Handle TPEG Traffic Speed
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegTrafficSpeed(String tpegType) throws Exception {
		TpegTrafficSpeedXmlGenerator.generateTpegTrafficSpeedXml();
		triggerPushToWebServer(tpegType);
	}

	/**
	 * Handle TPEG Travel Time
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegTravelTime(String tpegType) throws Exception {
		TpegTravelTimeXmlGenerator.generateTpegTravelTimeXml();
		triggerPushToWebServer(tpegType);
	}
	
	/**
	 * Handle TPEG EA Travel Time
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegTravelTimeEA(String tpegType) throws Exception {
		TpegTravelTimeXmlGenerator.generateTpegEATravelTimeXml();
		triggerPushToWebServer(tpegType);
	}

	/**
	 * Handle TPEG Roadwork
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegRoadwork(String tpegType) throws Exception {
		TpegRoadworkXmlGenerator.generateTpegRoadworkXml();
		triggerPushToWebServer(tpegType);
	}

	/**
	 * Handle TPEG Planned Roadwork
	 * 
	 * @param tpegType
	 * @throws Exception
	 */
	private static void handleTpegPlannedRoadwork(String tpegType) throws Exception {
		TpegPlannedRoadworkXmlGenerator.generateTpegPlannedRoadworkXml();
		triggerPushToWebServer(tpegType);
	}
	
	/**
	 * this method will send push event to the web server
	 * 
	 * @param tpegType
	 * @throws IOException
	 * @author Wang Da
	 */
	private static void triggerPushToWebServer (String tpegType) throws IOException{
		HashMap<String, Object> pushHashMap = new HashMap<String, Object>();
		List<TpegUserDO> users = TpegDAO.getActiveSubscribedUsersForTpegType(tpegType);
		pushHashMap.put("TPEG_TYPE", tpegType);
		pushHashMap.put("TPEG_USER", users);
		
		FileWrapper fileWrapper = retrieveFile(tpegType);
		byte[] pushArray = retrieveFileBytes(fileWrapper, tpegType);
		pushHashMap.put("FILE", pushArray);
		pushHashMap.put("FILENAME", fileWrapper.getFilename());
		new TpegPushToWebServerThread(pushHashMap).push();
	}

	/**
	 * This method will retrieve the correct file to be push to web server
	 * 
	 * @param tpegType
	 * @return
	 * @author Wang Da
	 */
	private static FileWrapper retrieveFile(String tpegType) {
		try {
			if (TpegConstants.TPEG_TYPE_INCIDENT.equals(tpegType)) {
				return TpegXmlHandler.getIncidentTpegXml();
			} else if (TpegConstants.TPEG_TYPE_ROADWORK.equals(tpegType)) {
				return TpegXmlHandler.getRoadworkTpegXml();
			} else if (TpegConstants.TPEG_TYPE_TECH_ALARM.equals(tpegType)) {
				return TpegXmlHandler.getTechAlarmTpegXml();
			} else if (TpegConstants.TPEG_TYPE_TRAFFIC_SPEED.equals(tpegType)) {
				return TpegXmlHandler.getTrafficSpeedTpegXml();
			} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME.equals(tpegType)) {
				return TpegXmlHandler.getTravelTimeTpegXml();
			} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA.equals(tpegType)) {
				return TpegXmlHandler.getEATravelTimeTpegXml();
			} else if (TpegConstants.TPEG_TYPE_PLANNED_ROADWORK.equals(tpegType)) {
				return TpegXmlHandler.getPlannedRoadworkTpegXml();
			}else {
				throw new Exception("Error in retrieveFileBytes: tpegType="
						+ tpegType + " is not supported TPEG Type!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * Retrieve the byte array from file
	 * @author Wang Da
	 * @param filewrapper
	 * @param tpegType
	 * @return
	 */
	private static byte[] retrieveFileBytes(FileWrapper filewrapper,
			String tpegType) {
		try {
			if (TpegConstants.TPEG_TYPE_INCIDENT.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TpegConstants.TPEG_TYPE_ROADWORK.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TpegConstants.TPEG_TYPE_TECH_ALARM.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TpegConstants.TPEG_TYPE_TRAFFIC_SPEED.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TpegConstants.TPEG_TYPE_PLANNED_ROADWORK.equals(tpegType)) {
				return (byte[]) filewrapper.getFile().getContent();
			}else {
				throw new Exception("Error in retrieveFileBytes: tpegType="
						+ tpegType + " is not supported TPEG Type!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
