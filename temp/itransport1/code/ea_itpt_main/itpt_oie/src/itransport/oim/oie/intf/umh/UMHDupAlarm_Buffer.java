package itransport.oim.oie.intf.umh;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import itransport.UMH_Dup_Alarm;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.run.Sched;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer to hold all duplicated alarms comes from UMH
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class UMHDupAlarm_Buffer extends SchedJob {
	private static Logger log = Logger.getLogger(UMHDupAlarm_Buffer.class);
	private final Map<Integer, UMHDupAlarm_Item> _buffer = new HashMap<Integer, UMHDupAlarm_Item>(); // hold all dup
																										// alarms comes
																										// from UMH

	// interface, unique id the key

	public synchronized void put(UMHDupAlarm_Item item) {
		_buffer.put(new Integer(item.getUniqueID()), item);
	}

	public synchronized UMHDupAlarm_Item get(int unique_id) {
		return _buffer.get(new Integer(unique_id));
	}

	public synchronized void delete(int unique_id) {
		_buffer.remove(new Integer(unique_id));
	}

	private static UMHDupAlarm_Buffer instance = null;

	private UMHDupAlarm_Buffer() {
	}

	public synchronized static UMHDupAlarm_Buffer getInstance() {
		if (instance == null) {
			instance = new UMHDupAlarm_Buffer();
			long next = instance.getSleepTime();
			Sched.getInstance().schedule(instance, next);
		}
		return instance;
	}

	public synchronized UMH_Dup_Alarm[] getDupAlarmOfIW(String iw_id) {
		List<UMH_Dup_Alarm> list = new LinkedList<UMH_Dup_Alarm>();
		for (UMHDupAlarm_Item item : _buffer.values()) {
			if (iw_id.equalsIgnoreCase(item.getIWID())) {
				list.add(item.getData());
			}
		} // while
		return list.toArray(new UMH_Dup_Alarm[0]);
	}

	@Override
	public void exec() {
		// Schedule the next run
		long next = getSleepTime();
		Sched.getInstance().schedule(this, next);

		// and remove outdated dup alarms
		log.debug("UMHDupAlarm_Buffer, To Check Timeout Dup Alarm");
		removeOldDupAlarm();
	}

	/**
	 * get how long the thread need to sleep in order to wake up at the point of
	 * check time to remove out-dated dup alarm
	 * 
	 * @return long
	 */
	private long getSleepTime() {
		// get time difference from now to dup alarm check time (default
		// 23:00:00)
		long checkTime = getCheckTime();// the time to wake up
		long currentTime = System.currentTimeMillis();

		if (checkTime > currentTime) {// check time in the future
			return checkTime - currentTime;
		} else {// already past check time now, wait to the check time next day
			return checkTime + 24L * 60L * 60L * 1000L - currentTime;
		}
	}

	/**
	 * check time will be in the format of "hh24:mm:ss", default value is "23:00:00"
	 * every day
	 * 
	 * @return long
	 */
	private long getCheckTime() {
		String checkTime = Configs.getDupAlarmCheckTime();
		StringTokenizer st = new StringTokenizer(checkTime, ":");
		int hh24 = 23, mm = 0, ss = 0;

		try {
			hh24 = Integer.parseInt(st.nextToken());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}

		try {
			mm = Integer.parseInt(st.nextToken());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}

		try {
			ss = Integer.parseInt(st.nextToken());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}

		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, hh24);
		cal.set(Calendar.MINUTE, mm);
		cal.set(Calendar.SECOND, ss);
		return cal.getTime().getTime();
	}

	private void removeOldDupAlarm() {
		long _72hr = 72L * 60L * 60L * 1000L;
		long curTime = System.currentTimeMillis();

		synchronized (this) {
			Iterator<UMHDupAlarm_Item> it = _buffer.values().iterator();
			while (it.hasNext()) {
				UMHDupAlarm_Item item = it.next();
				long startTime = item.getStartTime();
				if (curTime - startTime > _72hr) {
					log.error("UMHDupAlarm_Buffer, To Remove Timeout Dup Alarm=" + item.toString());
					item.deleteFromDB();
					it.remove();
				}
			}
		}
	}
}
