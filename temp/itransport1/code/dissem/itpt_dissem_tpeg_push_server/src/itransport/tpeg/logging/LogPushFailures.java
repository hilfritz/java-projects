package itransport.tpeg.logging;

import org.apache.log4j.Logger;

/*
 * All push failures are to be written in a new log file tpegpushfailures.log
 */
public class LogPushFailures {
	private static final Logger	log	= Logger.getLogger(LogPushFailures.class);

	/**
	 * Log Access denied to web services calls
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tpegType
	 */
	public static void logAccessDeniedForWebServices(String ipAddr, String username, String tpegType) {
		log.error("Access denied for ip=" + ipAddr + ", username=" + username + ", tpegType=" + tpegType);
	}

	/**
	 * Log Access denied to trigger TPEG push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tpegType
	 */
	public static void logAccessDeniedForTriggerTpegPush(String ipAddr, String username, String tpegType) {
		log.error("TPEG Push denied for ip=" + ipAddr + ", username=" + username + ", tpegType=" + tpegType);
	}

	/**
	 * Log Access denied to keep alive
	 * 
	 * @param ipAddr
	 * @param username
	 */
	public static void logAccessDeniedForKeepAlive(String ipAddr, String username) {
		log.error("Keep Alive denied for ip=" + ipAddr + ", username=" + username);
	}

	/**
	 * Log failed login attempt
	 * 
	 * @param username
	 * @param ipAddress
	 */
	public static void logLoginFailed(String username, String ipAddress) {
		log.warn("Login failed for username=" + username + ", ip=" + ipAddress);
	}

	/**
	 * Log failed login attempt due to user account is deactivated
	 * 
	 * @param username
	 * @param ipAddress
	 */
	public static void logLoginFailedDueToDeactivated(String username, String ipAddress) {
		log.warn("Login failed for inactive user username=" + username + ", ip=" + ipAddress);
	}

	/**
	 * Log failed to push to client
	 * 
	 * @param tries
	 * @param data
	 * @param userIp
	 * @param username
	 * @param ex
	 */
	public static void logFailToPushToClient(int tries, String data, String userIp, String username, Exception ex) {
		log.error("Try " + tries + ", data=" + data + ", username=" + username + ", IP=" + userIp
					+ " - Fail to push to Client: " + ex.getMessage());
	}

	/**
	 * Log failed to connect to client
	 * 
	 * @param tries
	 * @param username
	 * @param tpegType
	 * @param urlString
	 * @param ex
	 */
	public static void logFailToConnectToClient(int tries, String username, String tpegType, String urlString,
												Exception ex) {
		log.error("Try - " + tries + ", TpegType: " + tpegType + " : Unable to connect to client (" + urlString + "): "
					+ ex.getMessage());
	}
}
