package itransport.oim.glideintf;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Formats Date and TSMFault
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

public class GlideAlarmFormat {

	private static Logger _log = Logger.getLogger(GlideAlarmFormat.class);

	/**
	 * Returns formated date in long value
	 * 
	 * @param alarm_date
	 * @param alarm_time
	 * @return
	 */
	public static long getFormatedDate(int alarm_date, int alarm_time) {

		long formatedDate = 0;
		String hour = "";
		String min = "";
		String sec = "";
		try {
			if (alarm_date != 0) {
				int year = getValue(alarm_date, 16, 9);
				year = year + 1970;
				String month = String.valueOf(getValue(alarm_date, 9, 5));
				if (month.length() < 2) {
					month = "0" + month;
				}
				String day = String.valueOf(getValue(alarm_date, 5, 0));
				if (day.length() < 2) {
					day = "0" + day;
				}
				sec = String.valueOf(2 * getValue(alarm_time, 5, 0));
				if (alarm_time != 0) {
					if (sec.length() < 2) {
						sec = "0" + sec;
					}
					min = String.valueOf(getValue(alarm_time, 11, 5));
					if (min.length() < 2) {
						min = "0" + min;
					}
					hour = String.valueOf(getValue(alarm_time, 16, 11));
					if (hour.length() < 2) {
						hour = "0" + hour;
					}
				} else {
					sec = "00";
					min = "00";
					hour = "00";
				}
				String formatString = day + month + year + hour + min + sec;
				formatedDate = getDateTime(formatString);
			}
		} catch (Exception e) {
			_log.error(e);
		}
		return formatedDate;
	}

	/**
	 * Converts Date from String to long
	 * 
	 * @param rptDate
	 * @return
	 */
	public static long getDateTime(String rptDate) { // ddmmyyyyhhmmss
		SimpleDateFormat df = new SimpleDateFormat("ddMMyyyyHHmmss");
		try {
			return df.parse(rptDate).getTime();
		} catch (ParseException e) {
			_log.error(e);
			return 0L;
		}
	}

	/**
	 * Calculates bit value and returns its value in int
	 * 
	 * @param alarm_date
	 * @param origin
	 * @param end
	 * @return
	 */
	public static int getValue(int alarm_date, int origin, int end) {

		int result = 0;
		String alarm = Integer.toBinaryString(alarm_date);
		if (alarm.length() > origin) {
			result = Integer.parseInt((alarm.substring(alarm.length() - origin, alarm.length() - end)), 2);
		} else if (alarm.length() > end) {
			result = Integer.parseInt((alarm.substring(0, alarm.length() - end)), 2);
		}
		return result;
	}

	/**
	 * Returns Date Representaion in long format
	 * 
	 * @param actual_date
	 * @return
	 * @throws Exception
	 */
	public static long getLongFormat(String actual_date) throws Exception {
		DateFormat format = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG);
		java.util.Date date = format.parse(actual_date);
		return date.getTime();
	}

	/**
	 * Returns formated Time in long value millisecond
	 * 
	 * @param alarm_time Yang xiaobo 01/05/2006
	 * @return
	 */
	public static long getFormatedTime(int alarm_time) {
		int hour = 0;
		int min = 0;
		int sec = 0;
		long formatedTime = 0;
		try {

			sec = 2 * getValue(alarm_time, 5, 0);

			if (alarm_time != 0) {

				min = getValue(alarm_time, 11, 5);

				hour = getValue(alarm_time, 16, 11);

			} else {
				sec = 0;
				min = 0;
				hour = 0;
			}

			formatedTime = (hour * 60 * 60 + min * 60 + sec) * 1000L;

		} catch (Exception e) {
			_log.error(e);
		}
		return formatedTime;
	}

	/**
	 * Creates and Returns TSMFault
	 * 
	 * @return UMH2 to abolish this TSMFault class, which will be taken away from
	 *         Glide Alarm structure March 2006 Yang xiaobo / /*
	 * 
	 *         public static TSMFault getTSMFault() {
	 * 
	 *         // for fault] String sno = ""; String tsm_fault_alarm_id = ""; String
	 *         tsm_fault_frn = ""; byte frn_type = 0; short submit = 0; String
	 *         sgnl_id = ""; String rpt_pty_name = ""; String remark = ""; long
	 *         clear_date = 0; long rpt_date = 0; String tsm_fault_status = "";
	 *         String status_tsm = ""; String user_id = ""; byte zone_id = 0; //
	 *         fault Detail structure variables String compnt_type = ""; String
	 *         fault_type = ""; String contr_id = ""; long contr_notify_date = 0;
	 *         String wrk_status = ""; String fault_on_site = ""; long
	 *         wrk_start_date = 0; long wrk_end_date = 0; String action = ""; byte
	 *         eqp_fault_ind = 0; long ack_date = 0; long det_date = 0;
	 * 
	 *         TSMFault_Detail[] _faultDet = new TSMFault_Detail[1];
	 * 
	 *         // construct the TSMFaultDetail object, _faultDet[0] = new
	 *         TSMFault_Detail(compnt_type, fault_type, contr_id, contr_notify_date,
	 *         wrk_status, fault_on_site, wrk_start_date, wrk_end_date, action,
	 *         eqp_fault_ind); // Construct TSMFault Structure TSMFault _tsmFault =
	 *         new TSMFault(tsm_fault_alarm_id, tsm_fault_frn, frn_type, submit,
	 *         sgnl_id, rpt_pty_name, remark, clear_date, rpt_date,
	 *         tsm_fault_status, status_tsm, user_id, zone_id, _faultDet); // return
	 *         tsm fault instead of null return _tsmFault; }
	 */

}
