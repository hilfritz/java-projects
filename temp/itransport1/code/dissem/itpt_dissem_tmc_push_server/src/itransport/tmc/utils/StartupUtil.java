package itransport.tmc.utils;

import itransport.tmc.db.TmcDB;
import itransport.tmc.housekeep.XmlHousekeepTimer;
import itransport.tmc.logic.SocketListeningServer;

/**
 * This class is to handle all the logic or spawning of new threads during
 * application startup.
 * 
 * @author kokkuan.ang
 * 
 */
public class StartupUtil {

	/**
	 * This method will start all the initialization
	 */
	public static void initAll() {
		initDB();
		startXmlHousekeepTimer();
	}
	
	/**
	 * This method will initialize the DB
	 */
	private static void initDB() {
		TmcDB.init();
	}

	/**
	 * This method will start the timer that will housekeep the TMC xml files
	 */
	private static void startXmlHousekeepTimer() {
		new XmlHousekeepTimer().startHousekeepTimer();
	}
	
	/**
	 * This method will start the socket listen server
	 * @throws Exception
	 * 
	 * @author Wang Da
	 */
	public static void startSocketListener() throws Exception{
		TmcDB.init();
		SocketListeningServer.init();
		SocketListeningServer.startListening();
		startXmlHousekeepTimer();
	}
}
