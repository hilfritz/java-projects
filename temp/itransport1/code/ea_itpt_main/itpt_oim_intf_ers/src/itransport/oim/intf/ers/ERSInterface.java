package itransport.oim.intf.ers;

import itransport.utils.DB_Connection;

import org.apache.log4j.Logger;
/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class ERSInterface {

	private static Logger log = Logger.getLogger(ERSInterface.class);

	public ERSInterface() {
	}

	private static void waitaWhile() {
		int temp = Configs.getMain_Thread_Sleep_Time();
		try {
			//main thread should check more frequently than other threads
			Thread.sleep(temp * 1000);
		}
		catch (InterruptedException e) {
		}
	}

	public static void main(String[] args) {
		if (args.length != 1) {
			log.error(
					"Usage: itransport.oim.ersintf.Main properties_file_name");
			System.exit(0);
		}

		try {
			//1. load properties file
			Configs.loadProperties(args[0]);

			DB_Connection.initPool(DB_Connection.CONN.OPE, Configs.getOpeDBURL(), Configs.getOpeDBUserName(),Configs.getOpeDBPassword(), 5);
			DB_Connection.initPool(DB_Connection.CONN.HIST, Configs.getHistoryDBURL(), Configs.getHistoryDBUserName(), Configs.getHistoryDBPassword(), 5);

			//2. init orb object
			GlobalVars.initORB();

			//3. init corba server
			CorbaServerOI.init(); //begin corba server
			if (CorbaServerOI.isReady())
				log.info("Main(), Corba Server Init Successed");
			else {
				log.info("Main(), Fatal Error, Init CorbaServer Failed, Program Exit");
				System.exit(0);
			}


			//4. init socket server
			//  new ERSSocketServer();
		}
		catch (Exception e) {
			log.info("Main(), Fatal error, Program Init Failed, exit.");
			log.info(e);
			System.exit(0);
		}

		//5. init watch dog to monitor if name server and connection to OIE are down
		WatchDog_NamingServer.init();
		WatchDog_OIConnection.init();
		WatchDog_ERSConnection.init();
		//ERSServer.getInstance().startServerSocket(Configs.getServerPort());

		//6. init monitoring loop
		while (!GlobalVars.exit) {
			//7. Corba server monitoring
			if (!WatchDog_NamingServer.isReady()) {
				GlobalVars.resetORB();
				GlobalVars.ersLinkDown("Main(), Name Service Checking");
				GlobalVars.initORB();
				CorbaServerOI.init();
				if (CorbaServerOI.isReady()) {
					log.info("Main(), Re-Init CorbaServer Success");
				}
				else {
					log.info("Main(), Re-Init CorbaServer Failed, Try Again");
					waitaWhile();
					continue;
				}
			}

			//8. init corba client
			if (!CorbaClientOI.isReady()) {
				log.info("Main(), CorbaClientOI Checking");

				///////////////close socket////////////
				ERSSocketServer._isReady = false;

				CorbaClientOI.init();
				if (CorbaClientOI.isReady()){
					log.info("Main(), CorbaClientOI Init Successed");
				}
				else {
					log.info("Main(), CorbaClientOI Init Failed, Try Again");
					waitaWhile();
					continue;
				}
			}

			//9. init ERS socket server
			if(CorbaClientOI.isReady() && !ERSSocketServer._isReady){
				log.info("Main(), ERSSocketServer Checking");
				Runnable runnable = new ERSSocketServer();
				Thread thread = new Thread(runnable);
				thread.start();
				ERSSocketServer._isReady = true;
				GlobalVars._hasInformDownStatus = false;// inform oie init ERS status
				GlobalVars._hasInformUpStatus = false;
				log.info("Main(), ERSSocketServer Init Successed");
			}

			if (!GlobalVars._incomingData && !GlobalVars._hasInformDownStatus) {
				CorbaClientOI.ERS_OI_Link_Status(false);
				CorbaClientOI.ERS_OI_Alarm(Processer.getERSLinkAlarm(false));
				GlobalVars._hasInformDownStatus = true;
			}

			if (GlobalVars._incomingData && !GlobalVars._hasInformUpStatus) {
				CorbaClientOI.ERS_OI_Link_Status(true);
				CorbaClientOI.ERS_OI_Alarm(Processer.getERSLinkAlarm(true));
				GlobalVars._hasInformUpStatus = true;
			}

			/*
        if(!GUI._ready){
          GUI ui = new GUI();
          ui.setVisible(true);
        }
			 */
			/******************************************************************/
			//sleep for a while
			waitaWhile();
		} //while

		//shut down socket
		GlobalVars.ersLinkDown("Main(), Main Thread Exit");

		//shut down orb

		GlobalVars.resetORB();

		log.info("Main(), Main Thread Ends");
		System.exit(0);
	}

}