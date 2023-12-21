package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies</p>
 * @author Wang Dongyun
 * @version 1.0
 */

import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.Vector;

import org.apache.log4j.Logger;

public class Converter {
	private static Logger log = Logger.getLogger(Converter.class);

	/**
	 * synchronize start_delay minutes later with the time stamp (time_stamp), eg. if current time is 10:43:38, base is
	 * 5 minutes and start_dealy is one minute, then the return value is the time elapsed from 10:43:38 to 10:46:00. If
	 * the start_delay is changed to 4 minutes, then the return value is the time elapsed from 10:43:38 to 10:49:00.
	 * 
	 * @param int base the time interval
	 * @param int start_delay the initial delay after time interval
	 */
	public static int synchro(int base, int start_delay) {
		int min;
		int second;
		int wait_milli_sec;

		Calendar cal = Calendar.getInstance();
		min = cal.get(Calendar.MINUTE);
		second = cal.get(Calendar.SECOND);
		if ((min % base) == 0) {
			if (start_delay != 0) {
				wait_milli_sec = (start_delay * 60 - second) * 1000;
			} else {
				wait_milli_sec = (base * 60 - second) * 1000;
			}
		} else {
			wait_milli_sec = (((base + start_delay) - (min % base)) * 60 - second) * 1000;
		}
		cal = null;
		return wait_milli_sec;
	}

	/**
	 * change the Date parameter into the format YYYYMMDD HH24MISS,
	 * 
	 * @param Date
	 *            adate a date to be converted to string
	 */
	public static String getDateString(Date adate) {
		String tempTime;

		Calendar cal = Calendar.getInstance();
		cal.setTime(adate);
		tempTime = "" + cal.get(Calendar.YEAR) + intToString(cal.get(Calendar.MONTH) + 1)
				+ intToString(cal.get(Calendar.DAY_OF_MONTH)) + " " + intToString(cal.get(Calendar.HOUR_OF_DAY))
				+ intToString(cal.get(Calendar.MINUTE)) + intToString(cal.get(Calendar.SECOND));
		return tempTime;
	}

	/**
	 * change integer into string keeping the leading zero, eg. 6 to '06'
	 * 
	 * @param int val integer to be converted to string
	 */
	public static String intToString(int val) {
		String temp_str;

		if (val < 10) {
			temp_str = "0" + val;
		} else {
			temp_str = Integer.toString(val);
		}
		return temp_str;
	}

	/**
	 * display the results (in vector) on screen
	 * 
	 * @param Vector
	 *            rec the vector of results
	 */
	public static void display(Vector<?> rec) {
		try {
			if (rec.isEmpty()) {
				log.debug("There is no data received from the system this time");
				log.debug("");
			} else {
				Enumeration<?> enume = rec.elements();
				while (enume.hasMoreElements()) {
					log.debug((enume.nextElement()).toString());
				}
				log.debug("");
			}
		} catch (Exception e) {
			log.error(e);
		}
	}
}