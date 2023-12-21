package itransport.tmc.logic;

import itransport.tmc.dataobject.FileWrapper;
import itransport.tmc.dataobject.TmcUserDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.utils.TmcConstants;
import java.util.HashMap;
import java.util.List;
import java.io.*;
import javax.activation.FileDataSource;

import org.apache.log4j.Logger;

/**
 * This class will handle the triggering of TMC Push
 * 
 * @author kokkuan.ang
 * 
 */
public class TriggerTmcPushHandler {
	private static final Logger	log	= Logger.getLogger(TriggerTmcPushHandler.class);

	/**
	 * This method will handle the triggering of TMC Push
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	public static void handleTriggerTmcPush(String tmcType) throws Exception {
			if (TmcConstants.TMC_TYPE_INCIDENT.equals(tmcType)) {
				handleTmcIncident(tmcType);
			} else if (TmcConstants.TMC_TYPE_PGS.equals(tmcType)) {
				handleTmcPgs(tmcType);
			} else if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)) {
				handleTmcTechAlarm(tmcType);
			} else if (TmcConstants.TMC_TYPE_TRAFFIC_SPEED.equals(tmcType)) {
				handleTmcTrafficSpeed(tmcType);
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME.equals(tmcType)) {
				handleTmcTravelTime(tmcType);
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME_EA.equals(tmcType)) {
				handleTmcTravelTimeEA(tmcType);
			}else if (TmcConstants.TMC_TYPE_LOCATION_TABLE.equals(tmcType)) {
				handleTmcLocationTable(tmcType);
			} else {
				// Unsupported TMC type
				throw new Exception("Error in triggerTmcPush: tmcType=" + tmcType + " is not supported TMC Type!");
			}
	}

	/**
	 * @throws Exception 
	 * Handle TMC Location Table
	 * 
	 * @param tmcType
	 * @throws  
	 */
	public static void handleTmcLocationTable(String tmcType) throws Exception {
		triggerPushToWebServer(tmcType);
	}

	/**
	 * Handle TMC Incident
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	private static void handleTmcIncident(String tmcType) throws Exception {
		TmcIncidentXmlGenerator.generateTmcIncidentXml();
		triggerPushToWebServer(tmcType);
	}

	/**
	 * Handle TMC Technical Alarm
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	private static void handleTmcTechAlarm(String tmcType) throws Exception {
		boolean isEmptyTechAlarm = TmcTechAlarmXmlGenerator.generateTmcTechAlarmXml();
		triggerPushToWebServer(tmcType,isEmptyTechAlarm);
	}

	/**
	 * Handle TMC Traffic Speed
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	private static void handleTmcTrafficSpeed(String tmcType) throws Exception {
		TmcTrafficSpeedXmlGenerator.generateTmcTrafficSpeedXml();
		triggerPushToWebServer(tmcType);
	}

	/**
	 * Handle TMC Travel Time
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	private static void handleTmcTravelTime(String tmcType) throws Exception {
		TmcTravelTimeXmlGenerator.generateTmcTravelTimeXml();
		triggerPushToWebServer(tmcType);
	}
	
	/**
	 * Handle TMC EA Travel Time 
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	private static void handleTmcTravelTimeEA(String tmcType) throws Exception {
		TmcTravelTimeXmlGenerator.generateTmcEATravelTimeXml();
		triggerPushToWebServer(tmcType);
	}

	/**
	 * Handle TMC PGS
	 * 
	 * @param tmcType
	 * @throws Exception
	 */
	private static void handleTmcPgs(String tmcType) throws Exception {
		TmcPgsXmlGenerator.generateTmcPgsXml();
		triggerPushToWebServer(tmcType);
	}
	
	/**
	 * This method will send push event to the web server
	 * 
	 * @param tmcType
	 * @throws IOException 
	 * @author Wang Da
	 * @param isEmptyTechAlarm 
	 */
	private static void triggerPushToWebServer(String tmcType, boolean isEmptyTechAlarm) throws IOException{
		HashMap<String, Object> pushHashMap = new HashMap<String, Object>();
		List<TmcUserDO> users = TmcDAO.getActiveSubscribedUsersForTmcType(tmcType);
		pushHashMap.put("EMPTY_TECH_ALARM", isEmptyTechAlarm);
		pushHashMap.put("TMC_TYPE", tmcType);
		pushHashMap.put("TMC_USER", users);
		
		FileWrapper fileWrapper = retrieveFile(tmcType);
		byte[] pushArray = retrieveFileBytes(fileWrapper, tmcType);
		pushHashMap.put("FILE",pushArray);
		pushHashMap.put("FILENAME",fileWrapper.getFilename());
		new TmcPushToWebServerThread(pushHashMap).push();
	}
	
	private static void triggerPushToWebServer(String tmcType) throws IOException{
		triggerPushToWebServer(tmcType, true);
	}
	
	/**
	 * This method will change the file content into a byte array
	 * 
	 * @param file
	 * @return ByteArray
	 * @throws IOException
	 * @author Wang Da
	 */
	public static byte[] getFileBytes(File file) throws IOException {
	    ByteArrayOutputStream ous = null;
	    InputStream ios = null;
	    try {
			log.info("Getting File Bytes from file=" + file);
	    	
	        byte[] buffer = new byte[1024];
	        ous = new ByteArrayOutputStream();
	        ios = new FileInputStream(file);
	        
	        int read = 0;
	        while ((read = ios.read(buffer)) != -1)
	            ous.write(buffer, 0, read);
	    } finally {
	        try {
	            if (ous != null)
	                ous.close();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        try {
	            if (ios != null)
	                ios.close();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    return ous.toByteArray();
	}

	
	/**
	 * This method will retrieve the correct file to be push to web server
	 * 
	 * @param tmcType
	 * @author Wang Da
	 */
	private static FileWrapper retrieveFile(String tmcType) {
		try {
			if (TmcConstants.TMC_TYPE_INCIDENT.equals(tmcType)) {
				return TmcXmlHandler.getIncidentTmcXml();
			} else if (TmcConstants.TMC_TYPE_PGS.equals(tmcType)) {
				return TmcXmlHandler.getPgsTmcXml();
			} else if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)) {
				return TmcXmlHandler.getTechAlarmTmcXml();
			} else if (TmcConstants.TMC_TYPE_TRAFFIC_SPEED.equals(tmcType)) {
				return TmcXmlHandler.getTrafficSpeedTmcXml();
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME.equals(tmcType)) {
				return TmcXmlHandler.getTravelTimeTmcXml();
			}else if (TmcConstants.TMC_TYPE_TRAVEL_TIME_EA.equals(tmcType)) {
				return TmcXmlHandler.getEATravelTimeTmcXml();
			} else if (TmcConstants.TMC_TYPE_LOCATION_TABLE.equals(tmcType)) {
				return TmcLocationTableHandler.getLocationTableZipFile();
			} else {
				throw new Exception("Error in retrieveFile: tmcType=" + tmcType
						+ " is not supported TMC Type!");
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
	 * @param tmcType
	 * @return
	 */
	private static byte[] retrieveFileBytes(FileWrapper filewrapper,
			String tmcType) {
		try {
			if (TmcConstants.TMC_TYPE_INCIDENT.equals(tmcType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TmcConstants.TMC_TYPE_PGS.equals(tmcType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TmcConstants.TMC_TYPE_TRAFFIC_SPEED.equals(tmcType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME.equals(tmcType)) {
				return (byte[]) filewrapper.getFile().getContent();
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME_EA.equals(tmcType)) {
				return (byte[]) filewrapper.getFile().getContent();
			}else if (TmcConstants.TMC_TYPE_LOCATION_TABLE.equals(tmcType)) {
				return getFileBytes(((FileDataSource) filewrapper.getFile()
						.getDataSource()).getFile());
			} else {
				throw new Exception("Error in retrieveFileBytes: tmcType="
						+ tmcType + " is not supported TMC Type!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
