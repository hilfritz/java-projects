package itransport.oim.intf.emas2;

import org.apache.log4j.Logger;

public class Emas2Interface {
	private static Logger log = Logger.getLogger(Emas2Interface.class);

	public static void main(String[] args) {
		if (args.length < 1) {
			log.error("Usage: itransport.oim.intf.emas2.Emas2Interface properties_file_name");
			System.exit(0);
		}
		
		if(!Configs.loadProperties(args[0])) {
			log.error("Fatal Error, Can not Read Properties File");
			System.exit(0);
		}
		
		// Init DB
		try {
			DB_Connection.init(Configs.getEmasJDBCURL(), Configs.getEmasDBUser(), Configs.getEmasDBPassword(),
					Configs.getConnectionPoolSizeEmas());
		} catch (Exception e) {
			log.error("Fatal error, DB connection failed, exit.", e);
			System.exit(0);
		}

		try {
			// Init Orb
			GlobalVars.initORB();

			// Init Corba server
			CorbaServerOI.init();
			if (CorbaServerOI.isReady())
				log.info("Main(), Corba Server Init Successed");
			else {
				log.error("Main(), Fatal Error, Init CorbaServer Failed, Program Exit");
				System.exit(0);
			}

		} catch (Exception e) {
			log.error("Fatal error, Program Init Failed, exit.", e);
			System.exit(0);
		}

		// Init watch dog to monitor if name server is down
		WatchDog_NamingServer.init();

		while (!GlobalVars.exit) {
			if (!WatchDog_NamingServer.isReady()) {
				GlobalVars.resetORB();
				GlobalVars.initORB();
				CorbaServerOI.init();
				if (CorbaServerOI.isReady()) {
					log.info("Main(), Re-Init CorbaServer Success");
				} else {
					log.warn("Main(), Re-Init CorbaServer Failed, Try Again");
					sleep();
					continue;
				}
			}

			sleep();
		}

		// Shutdown Orb
		GlobalVars.resetORB();
		log.info("Main(), Main Thread Ends");
		System.exit(0);
	}

	private static void sleep() {
		int temp = Configs.getMainThreadSleepTime();
		try {
			// main thread should check more frequently than other threads
			Thread.sleep(temp * 1000);
		} catch (InterruptedException e) {
		}
	}
}
