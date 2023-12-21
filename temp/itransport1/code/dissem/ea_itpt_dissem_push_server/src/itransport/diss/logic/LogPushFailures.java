package itransport.diss.logic;

import org.apache.log4j.Logger;

/*
 * All push failures are to be written in a new log file pushfailures.log
 */
public class LogPushFailures {
	private static final Logger	log	= Logger.getLogger(LogPushFailures.class);

	// Log Access denied to web services calls
	public static void logAccessDeniedForWebServices(String ipAddr, String username, String trafficData) {
		log.error("Access denied for ip=" + ipAddr + ", username=" + username + ", trafficData=" + trafficData);
	}

	// Log Access denied to trigger push
	public static void logAccessDeniedForTriggerPush(String ipAddr, String username, String trafficData) {
		log.error("Push denied for ip=" + ipAddr + ", username=" + username + ", trafficData=" + trafficData);
	}
	
	// Log Access denied to login
	public static void logAccessDeniedForLogin(String ipAddr, String username) {
		log.error("Login denied for ip=" + ipAddr + ", username=" + username);
	}
	
	// Log Access denied to keep alive
	public static void logAccessDeniedForKeepAlive(String ipAddr, String username) {
		log.error("Keep Alive denied for ip=" + ipAddr + ", username=" + username);
	}

	// Log failed login attempt
	public static void logLoginFailed(String username, String ipAddress) {
		log.warn("Login failed for username=" + username + ", ip=" + ipAddress);
	}

	// Log failed login attempt due to user account is deactivated
	public static void logLoginFailedDueToDeactivated(String username, String ipAddress) {
		log.warn("Login failed for inactive user username=" + username + ", ip=" + ipAddress);
	}

	// Log failed to push to client
	public static void logFailToPushToClient(int tries, String argsS, String userIp, String username, Exception ex) {
		log.error("Try " + tries + ", data=" + argsS + ", username=" + username + ", IP=" + userIp + " - Fail to push to EA: " + ex.getMessage());
	}

	// Log failed to connect to client
	public static void logFailToConnectToClient(int tries, String username, String trafficData, String urlString, Exception ex) {
		log.error("Try - " + tries + ", Service: " + trafficData + " : Unable to connect to EA (" + urlString + "): "
					+ ex.getMessage());
	}
}
