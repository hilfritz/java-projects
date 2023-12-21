package itransport.oim.glideintf;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm Systems) Pte Ltd
 * </p>
 * 
 * @author Yang xiaobo 01/05/2006
 * @version 1.0
 */

public class GlideDailyScheduler {

	private static boolean _init;
	protected static Timer schedulor = new Timer();
	private static Calendar calendar = Calendar.getInstance();

	private static Logger _log = Logger.getLogger(GlideDailyScheduler.class);

	public GlideDailyScheduler() {
	}

	public static boolean isInit() {
		return _init;
	}

	/**
	 * return the length of repeat period in milliseconds
	 * 
	 * @return long
	 */
	public long period() {
		return Configs.getParkedAlarmFileCheckingInterval() * 1000L;
	}

	/**
	 * return the time when the task should be started
	 *
	 * @return Date }
	 */

	public Date startTime() {
		int fixedPeriod = (int) (period() / 1000L);
		long current = System.currentTimeMillis();
		calendar.setTime(new Date(current));
		// int minutes = calendar.get(Calendar.MINUTE);
		// int seconds = calendar.get(Calendar.SECOND);
		// int startSeconds = seconds + fixedPeriod; // (seconds/fixedPeriod + 1) *
		// fixedPeriod;
		long startTime = current + fixedPeriod;
		return new Date(startTime);
	}

	/**
	 * if the task's startTime is null or before current time then need to
	 * <p>
	 * start the task immediately
	 *
	 * @param task PeriodTask
	 * @return boolean
	 */
	private boolean startImmediate() {
		Date start = startTime();
		if (start == null)
			return true;
		if (start.before(new Date()))
			return true;
		return false;
	}

	/**
	 * Starts the Scheduler
	 * 
	 * @param
	 */
	public void startScheduler() {

		try {
			if (startImmediate())
				schedulor.schedule(new GlideParkedAlarmLoad(), 0, period());
			else
				schedulor.schedule(new GlideParkedAlarmLoad(), startTime(), period());

		} catch (Exception e) {
			_log.error(e);
			_init = false;
		}
		_init = true;

	}

	/**
	 * <p>
	 * Title: GlideInterface
	 * </p>
	 * <p>
	 * Description: TimerTask for scheduling Parked Alarm Filter list operations
	 * </p>
	 */
	class GlideParkedAlarmLoad extends TimerTask {

		public GlideParkedAlarmLoad() {
		}

		@Override
		public void run() {
			load();
		}

		/**
		 * Load Data from file for Park Site Alarm
		 */
		public void load() {

			try {

				_log.info("Parked alarm filter file loading scheduler start");

				// Update the PKFilter, as some sites might have been unparked
				Configs.loadParkedAlarmFilters();
				_log.info("Parked alarm filter file loading scheduler end, Schedule parked site alarm filter list: ");

				// iterate through all entries
				/*
				 * for (Map.Entry <String, ScheduleParkSite_Wrapper> entry :
				 * CorbaServerOIE._pkFilterSchedule.entrySet()) { String key = entry.getKey();
				 * ScheduleParkSite_Wrapper value = entry.getValue(); //
				 * System.out.println("key=" + key + ", value=" + value); }
				 */

				////////////////////////////////////////////////////////////////////////
				Iterator<Entry<String, ScheduleParkSite_Wrapper>> it = CorbaServerOIE._pkFilterSchedule.entrySet()
						.iterator();
				while (it.hasNext()) {
					Map.Entry<String, ScheduleParkSite_Wrapper> entry = it.next();

					String key = entry.getKey();
					ScheduleParkSite_Wrapper value = entry.getValue();
					// System.out.println("key=" + key + ", Start Time=" + value.startTime );
					_log.info("ParkSite: " + key + " Start Time =" + value.startTime + " End Time=" + value.endTime);

				}
				////////////////////////////////////
			} catch (Exception e) {
				_log.error(e);

			}
		}
	}

}