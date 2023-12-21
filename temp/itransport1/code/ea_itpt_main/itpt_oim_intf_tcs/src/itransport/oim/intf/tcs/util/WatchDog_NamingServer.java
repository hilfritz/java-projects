package itransport.oim.intf.tcs.util;

import org.apache.log4j.Logger;

public class WatchDog_NamingServer {
	private static Logger log = Logger.getLogger(WatchDog_NamingServer.class);
	private static boolean _ready = false;

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		Thread d = new Thread("WatchDog") {
			int sleepTime = Configs.getNameServerCheckingPeriod();

			public void run() {
				log.info("WatchDog_NamingServer starts");
				while (!GlobalVars.exit) {
					try {
						sleep(sleepTime * 1000);
					} catch (InterruptedException ex) {
					}
					pingNamingService();
				}
				log.info("WatchDog_NamingServer ends");
			}
		};
		d.start();
	}

	private static void pingNamingService() {
		// when _ready==true (which will be set in GlobalVars.init())
		if (!GlobalVars.exit && _ready) {
			try {
				org.omg.CORBA.Object obj = GlobalVars.orb
						.resolve_initial_references("NameService");
				org.omg.CosNaming.NamingContextExtHelper.narrow(obj);
				
				log.info("pingNamingService success");
			} catch (Exception e) {
				_ready = false;
				log.error(
						"Name Service Failed, Corba Server and Corba Client Need Re-initialized",
						e);
			}
		}
	}

	private WatchDog_NamingServer() {
	}

}
