package itransport.oim.glideintf;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Schedules Database operations at the time of initialisation and
 * weeekly on every monday 2 am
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

public class GlideWeeklyScheduler {

	private Timer _timer;
	private static boolean _init;
	private static Logger _log = Logger.getLogger(GlideWeeklyScheduler.class);
	private static int _schedule;
	private static boolean _fortnight;

	public GlideWeeklyScheduler() {
	}

	public static boolean isInit() {
		return _init;
	}

	/**
	 * Initialises Weekly Scheduler if GlideInterface is Connected to Scats
	 */
	public void init() {
		// start the scheduler if Glide Connected to Scats
		_log.info("Initialsing WeeklyScheduler.....");
		_schedule = Configs.getConfigDataInterval();
		Calendar cal = Calendar.getInstance();
		long now = cal.getTime().getTime();
		cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
		cal.set(Calendar.HOUR_OF_DAY, 2);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		long next = cal.getTime().getTime();
		long delay = next - now;
		if (delay < 0) {
			delay = _schedule + delay;
		}
		_init = true;
		startScheduler(delay);
	}

	/**
	 * Starts the Scheduler
	 * 
	 * @param delay
	 */
	public void startScheduler(long delay) {
		_timer = new Timer();
		// Scheduling should be 1.Starting of GlideInterface 2.After a delay to run on
		// monday 2.00 am and 3.Fixed interval from then (every monday 2.00 am)
		// just start after initial delay of 10 seconds
		try {
			_timer.schedule(new GlideDBOperations(), 10000);
		} catch (Exception e) {
			_log.error(e);
		}
		// coming monday 2.00 am after delay and at fixed intevals from then
		_log.info("Next Weekly Update Will be After: " + delay / ((float) (60 * 60 * 1000)) + " Hours");
		try {
			_timer.scheduleAtFixedRate(new GlideDBOperations(), delay, _schedule);
		} catch (Exception e) {
			_log.error(e);
		}
	}

	/**
	 * <p>
	 * Title: GlideInterface
	 * </p>
	 * <p>
	 * Description: TimerTask for scheduling Database operations
	 * </p>
	 */
	class GlideDBOperations extends TimerTask {

		public GlideDBOperations() {
		}

		@Override
		public void run() {
			initDBOperations();
		}

		/**
		 * Initialising Database Operations
		 */
		public void initDBOperations() {

			try {
				_fortnight = false;
				_log.info("Weekly Scheduler invoked, calling GlideDBRegionDetails.init()");
				GlideDBRegionDetails.init();
				_log.info("RegionDetails config data retrieval completed");
				if (Configs.getRunningMode() == GlobalVars.PLATFORM_MODE) {
					// Every 2nd week, update fb database with stored plans in pf mode (REMOVED)
					// Fallback DB does not exist
//          if (_numWeek % 2 == 0) {
//            _fortnight = true;
//          }
				}

				_log.info("Calling GlideDBStoredPlan.init()");
				GlideDBStoredPlan.init(_fortnight);
				_log.info("StoredPlans Config Data Retrieval Completed");

				if (Configs.getRunningMode() == GlobalVars.PLATFORM_MODE) {

					_log.info("Calling GlideDBSiteLayout.init()");
					GlideDBSiteLayout.init();
					_log.info("SiteLayout Config Data Retrieval Completed");

					_log.info("Calling GlideMapMatching.init()");
					GlideMapMatching.init();

					// once mapmatching is finished then call SASI
					_log.info("Calling GlideDBSASI.init()");
					GlideDBSASI.init();
					_log.info("SASI Config Data Retrieval Completed");

					// once SASI_DET_MAPPING updated inform oiengine
					try {
						_log.info("MapMatching Done: Informing OIEngine");
						short result = CorbaClientOIE.GO_MapMatchingDone();
						if (result == GlobalVars.SUCCESS) {
							_log.info("MapMatching: Informing OIEngine Success");
						}
					} catch (Exception e) {
						_log.error(e);
					}

					// once SASI updated then update the buffer
					_log.info("GlideInterfaceBuffer.init()..");
					GlideInterfaceBuffer.init();
					_log.info("GlideInterfaceBuffer.init() completed");

					_log.info("Calling GlideDBActionLists.init()");
					GlideDBActionLists.init();
					_log.info("ActionLists config data retrieval completed");

				}

				_log.info("Calling GlideDBSiteInventory.init()");
				GlideDBSiteInventory.init();
				_log.info("SiteInventory config data retrieval completed");

				_log.info("Calling GlideDBHistoryFiles.init()");
				GlideDBHistoryFiles.init();
				_log.info("SystemStatus config data retrieval completed. Weekly configuration data retreival finished");

			} catch (Exception e) {
				_log.error(e);

			}
		}
	}

}
