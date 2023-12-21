package itransport.twitter.dataobject;

import java.util.Calendar;
import java.util.Date;

public class ExclusionTime {
	private int	hour	= -1;
	private int	minutes	= -1;

	public int getHour() {
		return hour;
	}

	public void setHour(int hour) {
		this.hour = hour;
	}

	public int getMinutes() {
		return minutes;
	}

	public void setMinutes(int minutes) {
		this.minutes = minutes;
	}

	/**
	 * Generate the Exclusion Start Time if available
	 * 
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	public static Date generateStartTime(ExclusionTime startTime, ExclusionTime endTime) {
		if (!isExclusionTurnOn(startTime, endTime)) {
			return null;
		} else {
			Calendar cal = Calendar.getInstance();
			cal.set(Calendar.HOUR_OF_DAY, startTime.hour);
			cal.set(Calendar.MINUTE, startTime.minutes);
			cal.clear(Calendar.SECOND);
			cal.clear(Calendar.MILLISECOND);

			return cal.getTime();
		}
	}

	/**
	 * Generate the Exclusion End Time if available.<br>
	 * If end time is earlier than start time, rollover to next day
	 * 
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	public static Date generateEndTime(ExclusionTime startTime, ExclusionTime endTime) {
		if (!isExclusionTurnOn(startTime, endTime)) {
			return null;
		} else {
			boolean rollOverToNextDay = false;

			int startTimeInt = startTime.hour * 100 + startTime.minutes;
			int endTimeInt = endTime.hour * 100 + endTime.minutes;

			if (endTimeInt < startTimeInt) {
				rollOverToNextDay = true;
			}

			Calendar cal = Calendar.getInstance();

			if (rollOverToNextDay) {
				cal.add(Calendar.DAY_OF_MONTH, 1);
			}

			cal.set(Calendar.HOUR_OF_DAY, endTime.hour);
			cal.set(Calendar.MINUTE, endTime.minutes);
			cal.clear(Calendar.SECOND);
			cal.clear(Calendar.MILLISECOND);

			return cal.getTime();
		}
	}

	/**
	 * Determine whether Exclusion Time is turn on
	 * 
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	public static boolean isExclusionTurnOn(ExclusionTime startTime, ExclusionTime endTime) {
		if (startTime.hour == -1 || startTime.minutes == -1 || endTime.hour == -1 || endTime.minutes == -1) {
			return false;
		} else {
			return true;
		}
	}
}
