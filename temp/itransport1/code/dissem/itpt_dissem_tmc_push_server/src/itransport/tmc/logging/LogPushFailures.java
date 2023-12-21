package itransport.tmc.logging;

import org.apache.log4j.Logger;

/*
 * All push failures are to be written in a new log file tmcpushfailures.log
 */
public class LogPushFailures {
	private static final Logger	log	= Logger.getLogger(LogPushFailures.class);

	/**
	 * Log Access denied to web services calls
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tmcType
	 */
	public static void logAccessDeniedForWebServices(String ipAddr, String username, String tmcType) {
		log.error("Access denied for ip=" + ipAddr + ", username=" + username + ", tmcType=" + tmcType);
	}

	/**
	 * Log Access denied to trigger TMC push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param tmcType
	 */
	public static void logAccessDeniedForTriggerTmcPush(String ipAddr, String username, String tmcType) {
		log.error("TMC Push denied for ip=" + ipAddr + ", username=" + username + ", tmcType=" + tmcType);
	}

	/**
	 * Log Access denied to trigger Location Table push
	 * 
	 * @param ipAddr
	 * @param username
	 */
	public static void logAccessDeniedForTriggerLocationTablePush(String ipAddr, String username) {
		log.error("Location Table Push denied for ip=" + ipAddr + ", username=" + username);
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
	 * @param tmcType
	 * @param urlString
	 * @param ex
	 */
	public static void logFailToConnectToClient(int tries, String username, String tmcType, String urlString,
												Exception ex) {
		log.error("Try - " + tries + ", TmcType: " + tmcType + " : Unable to connect to client (" + urlString + "): "
					+ ex.getMessage());
	}
}
