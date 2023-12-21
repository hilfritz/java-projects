package itransport.diss.logic;

import org.apache.log4j.Logger;

/*
 * All push details are to be written in a new log file pushservices.log
 */
public class LogPushServices {
	private static final Logger	log	= Logger.getLogger(LogPushServices.class);

	// Log Access to web service
	public static void logAccessToWebService(String ipAddr, String username, String trafficData) {
		log.info("Client is accessing web service: ip=" + ipAddr + ", username=" + username + ", trafficData="
					+ trafficData);
	}

	// Log Access to trigger push
	public static void logAccessToTriggerPush(String ipAddr, String username, String trafficData) {
		log.info("Trigger of push is detected: ip=" + ipAddr + ", username=" + username + ", trafficData="
					+ trafficData);
	}

	// Log Access to client login
	public static void logAccessForClientLogin(String ipAddr, String username) {
		log.info("Client login to server: ip=" + ipAddr + ", username=" + username);
	}

	// Log Push event to client
	public static void logPushEventToClient(String ipAddr, int portNo, String username, String trafficData) {
		log.info("Push Event to client: ip=" + ipAddr + ", port=" + portNo + ", username=" + username
					+ ", trafficData=" + trafficData);
	}
	
	public static void logDelayForFtpToComplete(String filename, long sleep, String ipAddr, String username) {
		log.info("Delay for " + sleep + "ms, ip=" + ipAddr + ", username=" + username + ", filename=" + filename);
	}

}
