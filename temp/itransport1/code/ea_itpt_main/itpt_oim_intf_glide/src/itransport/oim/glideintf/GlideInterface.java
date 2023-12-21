package itransport.oim.glideintf;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: GlideInterface Application Main Thread, Flow Begins here
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 */

public class GlideInterface {
	private static boolean _shutdown = false;
	private static Logger _log = Logger.getLogger(GlideInterface.class);

	public static void GlideInterfaceTest(String propertiesFile) throws Exception {
		// Load Interface properties
		try {
			Configs.loadProperties(propertiesFile);
		} catch (Exception e) {
			_log.error("Error occured, Exiting!!!!", e);
			System.exit(0);
		}

	}

	public GlideInterface(String propertiesFile) throws Exception {

		// Load Interface properties
		try {
			Configs.loadProperties(propertiesFile);
		} catch (Exception e) {
			_log.error("Error occured, Exiting!!!!", e);
			System.exit(0);
		}
		// Initialise the GlideVariables
		try {
			GlobalVars.init();
		} catch (Exception e) {
			_log.error(e);
		}

		// Initialise DB Connections
		try {
			DB_Connection.initPool(DB_Connection.CONN.OPE, Configs.getOPEDBURL(), Configs.getOPEDBUserName(),
					Configs.getOPEDBPassword(), 10);

			DB_Connection.initPool(DB_Connection.CONN.HIST, Configs.getHISTDBURL(), Configs.getHISTDBUserName(),
					Configs.getHISTDBPassword(), 5);

//			DB_Connection.initPool(DB_Connection.CONN.FB, Configs.getFBDBURL(), Configs.getFBDBUserName(),
//					Configs.getFBDBPassword(), 5);

		} catch (Exception e) {
			_log.error("Fatal Error, DB connection init failed, exit program", e);
			System.exit(0);
		}

		// Load the Initial Buffer to Interface
		try {
			GlideInterfaceBuffer.init();
		} catch (Exception e) {
			_log.error(e);
		}

		CorbaServerOIE.init();
		WatchDog_NameServer.init();
	}

	public void run() {
		// main loop to check and re-initialise if any of them is down
		while (!_shutdown) {
			if (!WatchDog_NameServer.isNameServerOK()) {
				WatchDog_NameServer.waitTillNameServiceOK();
				CorbaServerOIE.releaseResources();
				ManualMapMatching.releaseResources();
				CorbaServerOIE.init();
				CorbaClientOIE.init();
				ManualMapMatching.init();
			} else {
				if (!CorbaServerOIE.isReady()) {
					_log.warn("GLIDEInterface Main Loop, OIE not ready, to init");
					CorbaServerOIE.init();
				}
				if (!CorbaClientOIE.isReady()) {
					_log.warn("GLIDEInterface Main Loop, OIE Client not ready, to init");
					CorbaClientOIE.init();
				}
			}

			if (CorbaClientOIE.isReady() && !ManualMapMatching.isReady()) {
				_log.warn("GLIDEInterface Main Loop, Map Matching not ready, to init");
				ManualMapMatching.init();
			}

			// //////////// Starting Parked Alarm Daily Scheduler Yang xiaobo 01/5/2006
			if (CorbaClientOIE.isReady() && !GlideDailyScheduler.isInit()) {
				_log.warn("GLIDEInterface Main Loop, To init Glide Parked Alarm daily Schedule");
				new GlideDailyScheduler().startScheduler();
			}
			// //////////////////////////////////////////////////////

			// Starting Client to Scats
			if (ManualMapMatching.isReady() && !CorbaClientScats.isReady()) {
				_log.warn("GLIDEInterface Main Loop, Client of scats not ready, to init");
				CorbaClientScats.init();
			}

			// start the link Monitor
			if (CorbaClientScats.isReady() && !GlideInterfaceLinksMonitor.isInit()) {
				_log.warn("GLIDEInterface Main Loop, Monitor not ready, to init");
				GlideInterfaceLinksMonitor.init();
			}

			// to init event channels
			if (CorbaClientScats.isReady()) {
				if (!Glide_UCMChannel.isReady()) {
					_log.warn("GLIDEInterface Main Loop, Initialising Unusual Congestion Manager Channel");
					Glide_UCMChannel.init();
				}

				if (!Glide_SPSChannel.isReady()) {
					_log.warn("GLIDEInterface Main Loop, Initialising Site Plan Status Channel");
					Glide_SPSChannel.init();
				}

				if (!Glide_AlarmChannel.isReady()) {
					_log.warn("GLIDEInterface Main Loop, Initialising Alarm Manager Channel");
					Glide_AlarmChannel.init();
				}

				// only in platform mode
				if (Configs.getRunningMode() == GlobalVars.PLATFORM_MODE) {
					if (!Glide_SMChannel.isReady()) {
						_log.warn("GLIDEInterface Main Loop, Initialising Strategic Monitor Channel");
						Glide_SMChannel.init();
					}
					if (!Glide_DCChannel.isReady()) {
						_log.warn("GLIDEInterface Main Loop, Initialising Detector Count Channel");
						Glide_DCChannel.init();
					}
				}
			}

			// Starting Weekly Scheduler
			if (CorbaClientScats.isReady() && !GlideWeeklyScheduler.isInit()) {
				_log.warn("GLIDEInterface Main Loop, To init Glide Weekly Schedule");
				new GlideWeeklyScheduler().init();
			}

			// continue the loop after main thread sleep time
			try {
				Thread.sleep(Configs.getMainThreadSleepTime() * 1000);
			} catch (InterruptedException e) {
				_log.error(e);
			}
		} // while

	}

	/**
	 * GlideInterface Application shuts down
	 */
	public static void shutDown() {
		_log.info("GlideInterface Shutting Down");
		// GlideInterfaceLog.writeGlideStartEndTime(Configs.GlideEndTimeFileName());
		// GlideInterfaceLog.endLog(); //*YL* 041022
		_shutdown = true;
		// kill all currently running threads and exit.
		System.exit(0);
	}

	// Main method, Program flow begins here
	public static void main(String args[]) {

		if (args.length != 1) {
			_log.error("Invalid Arguments...");
			return;
		}
		try {
			GlideInterface glide = new GlideInterface(args[0]);
			glide.run();
		} catch (Exception ex) {
			_log.error(ex);
			System.exit(0);
		}
	}

}
