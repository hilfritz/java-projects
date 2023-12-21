package itransport.oim.intf.tcs;

import itransport.oim.intf.tcs.corba.CorbaClientOI;
import itransport.oim.intf.tcs.schedule.TcsSocketConnect;
import itransport.oim.intf.tcs.schedule.TcsSocketTimeout;
import itransport.oim.intf.tcs.socket.SocketClientTCS;
import itransport.oim.intf.tcs.util.Configs;
import itransport.oim.intf.tcs.util.GlobalVars;
import itransport.oim.intf.tcs.util.WatchDog_NamingServer;

import org.apache.log4j.Logger;

public class TCSInterface {
	private static Logger log = Logger.getLogger(TCSInterface.class);

	public static void main(String[] args) {
		if (args.length != 1) {
			log.error("Usage: itransport.oim.intf.tcs.TCSInterface properties_file_name");
			System.exit(0);
		}

		try {
			Configs.init(args[0]);
			GlobalVars.initORB();

			TcsSocketTimeout.init();
			TcsSocketConnect.init();
			SocketClientTCS.init();

			// init watch dog to monitor if name server is dowon
			WatchDog_NamingServer.init();

			while (!GlobalVars.exit) {
				if (!WatchDog_NamingServer.isReady()) {
					GlobalVars.resetORB();
					GlobalVars.tcsLinkDown();
					GlobalVars.initORB();
				}

				// init corba client
				if (!CorbaClientOI.isReady()) {
					GlobalVars.tcsLinkDown();
					CorbaClientOI.init();
					if (CorbaClientOI.isReady())
						log.info("Main(), CorbaClientOI Init Successed");
					else {
						log.info("Main(), CorbaClientOI Init Failed, Try Again");
						waitaWhile();
						continue;
					}
				} else { // keep calling TCO_Ping() in case OI shutdown
					try {
						CorbaClientOI.TCO_Ping();
					} catch (Exception e) {
						log.warn("Main(), TCO_Ping() Failed, To Shutdown Socket and Init CorbaClientOI Again.");
						GlobalVars.tcsLinkDown();
						continue;
					}
				}

				if (!SocketClientTCS.isSocketConnected()) {
					GlobalVars.tcsLinkDown();
				}

				// sleep for a while
				waitaWhile();
			}
		} catch (Exception ex) {
			log.error("Fatal error, Program Init Failed, exit.", ex);
			System.exit(0);
		}

		log.info("Main(), Main Thread Ends");
		System.exit(0);
	}

	private static void waitaWhile() {
		int temp = Configs.getMainThreadSleepTime();
		try {
			// main thread should check more frequently than other threads
			Thread.sleep(temp * 1000);
		} catch (InterruptedException e) {
		}
	}

}
