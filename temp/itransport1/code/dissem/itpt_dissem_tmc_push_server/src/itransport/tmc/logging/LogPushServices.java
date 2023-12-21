package itransport.tmc.logging;

import org.apache.log4j.Logger;

/**
 * All push details are to be written in a new log file tmcpushservices.log
 * 
 * @author kokkuan.ang
 * 
 */
public class LogPushServices {
	private static final Logger	log	= Logger.getLogger(LogPushServices.class);

	/**
	 * Log Access to web service
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tmcType
	 */
	public static void logAccessToWebService(String ipAddr, String username, String tmcType) {
		log.info("Client is accessing web service: ip=" + ipAddr + ", username=" + username + ", tmcType=" + tmcType);
	}

	/**
	 * Log Access to trigger push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tmcType
	 */
	public static void logAccessToTriggerPush(String ipAddr, String username, String tmcType) {
		log.info("Trigger of push is detected: ip=" + ipAddr + ", username=" + username + ", tmcType=" + tmcType);
	}

	/**
	 * Log Access to trigger Location Table push
	 * 
	 * @param ipAddr
	 * @param username
	 */
	public static void logAccessToTriggerLocationTablePush(String ipAddr, String username) {
		log.info("Trigger of location table push is detected: ip=" + ipAddr + ", username=" + username);
	}

	/**
	 * Log Access to client login
	 * 
	 * @param ipAddr
	 * @param username
	 */
	public static void logAccessForClientLogin(String ipAddr, String username) {
		log.info("Client login to server: ip=" + ipAddr + ", username=" + username);
	}

	/**
	 * Log Access to client keep alive
	 * 
	 * @param ipAddr
	 * @param username
	 */
	public static void logAccessForClientKeepAlive(String ipAddr, String username) {
		log.info("Client keep alive: ip=" + ipAddr + ", username=" + username);
	}

	/**
	 * Log Push event to client
	 * 
	 * @param ipAddr
	 * @param portNo
	 * @param username
	 * @param tmcType
	 */
	public static void logPushEventToClient(String ipAddr, int portNo, String username, String tmcType) {
		log.info("Push Event to client: ip=" + ipAddr + ", port=" + portNo + ", username=" + username + ", tmcType="
					+ tmcType);
	}

	/**
	 * Log xml filename send to client
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tmcType
	 * @param filename
	 */
	public static void logXmlToClient(String ipAddr, String username, String tmcType, String filename) {
		log.info("Return Xml file to client: ip=" + ipAddr + ", username=" + username + ", tmcType=" + tmcType
					+ ", filename=" + filename);
	}

	/**
	 * Log location table filename send to client
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tmcType
	 * @param filename
	 */
	public static void logLocationTableToClient(String ipAddr, String username, String filename) {
		log.info("Return Location Table file to client: ip=" + ipAddr + ", username=" + username + ", filename="
					+ filename);
	}

}
