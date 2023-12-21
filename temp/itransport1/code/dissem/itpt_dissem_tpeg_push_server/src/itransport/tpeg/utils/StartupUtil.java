package itransport.tpeg.utils;

import itransport.tpeg.db.TpegDB;
import itransport.tpeg.housekeep.XmlHousekeepTimer;
import itransport.tpeg.logic.SocketListeningServer;

/**
 * This class is to handle all the logic or spawning of new threads during
 * application startup.
 * 
 * @author kokkuan.ang
 * 
 */
public class StartupUtil {

	/**
	 * This method will start all the initialisation
	 */
	public static void initAll() {
		initDB();
		startXmlHousekeepTimer();
	}

	/**
	 * This method will initialise the DB
	 */
	private static void initDB() {
		TpegDB.init();
	}

	/**
	 * This method will start the timer that will itransport.tpeg.housekeep the TPEG xml files
	 */
	private static void startXmlHousekeepTimer() {
		new XmlHousekeepTimer().startHousekeepTimer();
	}
	
	/**
	 * This method will start the socket listen server
	 * @throws Exception
	 * @author Wang Da
	 */
	public static void startSocketListener () throws Exception{
		TpegDB.init();
		SocketListeningServer.init();
		SocketListeningServer.startListening();
		startXmlHousekeepTimer();
	}
}
