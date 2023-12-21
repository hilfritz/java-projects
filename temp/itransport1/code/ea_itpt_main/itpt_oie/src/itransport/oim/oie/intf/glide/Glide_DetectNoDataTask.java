package itransport.oim.oie.intf.glide;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.db.ope.DB_Holiday;
import itransport.oim.oie.intf.umh.UMHSend_GLIDE_Item;
import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

public class Glide_DetectNoDataTask {
	private static Logger log = Logger.getLogger(Glide_DetectNoDataTask.class);

	public static long latestUCDTrafficAlertTime = System.currentTimeMillis();

	public static long getLatestUCDTrafficAlertTime() {
		return latestUCDTrafficAlertTime;
	}

	public static long getLatestDetectorCountTime() {
		return latestDetectorCountTime;
	}

	public static long latestDetectorCountTime = System.currentTimeMillis();

	public static long sentDetTime = 0;
	public static long sentUCDTime = 0;

	public void checkGlideNoData() {
		// isUCDOK to prevent repeated alarm being sent to UMH
		if (inPeakHour(System.currentTimeMillis())) {

			setLastDataTimeAsPeakHourStartTime();
			log.debug("latest Data : UCD = " + new Date(getLatestUCDTrafficAlertTime()) + ", Detector ="
					+ new Date(getLatestDetectorCountTime()));

			log.debug("^^ UCD = " + getLatestUCDTrafficAlertTime() + ", isLastUCDTrafficAlertExceedsDuration() = "
					+ isLastUCDTrafficAlertExceedsDuration() + ", sentUCDTime = " + sentUCDTime);

			if (isLastUCDTrafficAlertExceedsDuration() && (sentUCDTime != latestUCDTrafficAlertTime)) {
				log.debug("--- send NDU Alarm to UMH");
				sendAlarmToUMH("NDU");
				sentUCDTime = latestUCDTrafficAlertTime;
			}

			log.debug("^^  Detector =" + getLatestDetectorCountTime() + ", isLastUCDTrafficAlertExceedsDuration() = "
					+ isLastDetectorCountExceedsDuration() + ", sentDetTime = " + sentDetTime);

			// isDETOK to prevent repeated alarm being sent to UMH
			if (isLastDetectorCountExceedsDuration() && (sentDetTime != latestDetectorCountTime)) {
				log.debug("---- send NDD Alarm to UMH");
				// raise technical alarm
				sendAlarmToUMH("NDD");
				sentDetTime = latestDetectorCountTime;
			}

		} else {
			log.debug("Not in peak hour");

		}

	}

	public void sendAlarmToUMH(String problemCode) {
		try {
			ITPT_UMH_ITSAlarmOpen alarm = new ITPT_UMH_ITSAlarmOpen();

			String failureClass = "CORBASERVER";

			alarm.Alarm_ID = failureClass;
			alarm.Alarm_Start_Time = System.currentTimeMillis();
			alarm.Reported_Failure_Class = failureClass;
			alarm.Reported_Problem_Code = problemCode;
			alarm.Confirm_Flag = true;
			alarm.Asset_Code = "CORBASERVER";

			UMHSend_GLIDE_Item item = new UMHSend_GLIDE_Item(alarm);
			log.debug("Send Alarm to UMH=" + alarm.toString());
			item.saveToDB();
			item.send();
		} catch (Exception e) {
			log.error("sendAlarmToUMH error" + e);
		}

	}

	public static void setLatestUCDTrafficAlert(long time) {
		latestUCDTrafficAlertTime = time;
	}

	public static void setLatestDETCount(long time) {
		latestDetectorCountTime = time;
	}

	private static Glide_DetectNoDataTask instance = null;

	private Glide_DetectNoDataTask() {
	}

	public synchronized static Glide_DetectNoDataTask getInstance() {
		if (instance == null) {
			instance = new Glide_DetectNoDataTask();
		}
		return instance;
	}

	/**
	 * The last data time is always the peak hour start time so that no technical
	 * alarm is sent to UMH at the beginning of the Peak Hour
	 */
	public static void setLastDataTimeAsPeakHourStartTime() {
		Calendar calendar = new GregorianCalendar();
		if (calendar.get(Calendar.AM_PM) == 0) {
			log.debug("AM: setLastDataTimeAsPeakHourStartTime = " + Configs.getAm_peak_start_time());
			int shour = Integer.parseInt(Configs.getAm_peak_start_time().substring(0, 2));
			int smin = Integer.parseInt(Configs.getAm_peak_start_time().substring(3, 5));

			calendar.set(Calendar.HOUR, shour);
			calendar.set(Calendar.AM_PM, Calendar.AM);
			calendar.set(Calendar.MINUTE, smin);
			calendar.set(Calendar.SECOND, 0);

		} else {
			log.debug("PM: setLastDataTimeAsPeakHourStartTime = " + Configs.getPm_peak_start_time());
			int shour = Integer.parseInt(Configs.getPm_peak_start_time().substring(0, 2));
			int smin = Integer.parseInt(Configs.getPm_peak_start_time().substring(3, 5));

			calendar.set(Calendar.HOUR, shour);
			calendar.set(Calendar.AM_PM, Calendar.PM);
			calendar.set(Calendar.MINUTE, smin);
			calendar.set(Calendar.SECOND, 0);

			log.debug("PM: shour = " + shour + ", minute = " + smin);

		}

		// peak hour start time is after current time
		if (getLatestDetectorCountTime() == 0)
			setLatestDETCount(calendar.getTimeInMillis());
		if (getLatestUCDTrafficAlertTime() == 0)
			setLatestUCDTrafficAlert(calendar.getTimeInMillis());

	}

	public static boolean isLastUCDTrafficAlertExceedsDuration() {
		boolean ret = false;

		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.MILLISECOND, 0);

		log.debug("&&& difference=" + (cal1.getTimeInMillis() - latestUCDTrafficAlertTime));

		if ((cal1.getTimeInMillis() - latestUCDTrafficAlertTime) > Configs.getNo_ucd_count_duration() * 1000)
			ret = true;

		return ret;
	}

	public static boolean isLastDetectorCountExceedsDuration() {
		boolean ret = false;

		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.MILLISECOND, 0);

		log.debug("&&&& difference=" + (cal1.getTimeInMillis() - latestDetectorCountTime));

		if ((cal1.getTimeInMillis() - latestDetectorCountTime) > Configs.getNo_det_count_duration() * 1000)
			ret = true;

		return ret;
	}

	public static boolean inPeakHour(long time_in_mil) {

		Calendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(time_in_mil);
		String am_pm;
		int hour = calendar.get(Calendar.HOUR);
		int minute = calendar.get(Calendar.MINUTE);
		// int second = calendar.get(Calendar.SECOND);
		if (calendar.get(Calendar.AM_PM) == 0)
			am_pm = "AM";
		else
			am_pm = "PM";
		String time = "Current Time : " + hour + ":" + minute + " " + am_pm;
		log.debug(time);

		int day = calendar.get(Calendar.DAY_OF_WEEK);
		// check if it is a Saturday or Sunday
		if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) {
			// print the day - but you could add them to a list or whatever
			log.debug("This is weekend. " + calendar.get(Calendar.DAY_OF_MONTH));
			return false;
		}

		if (DB_Holiday.isPublicHoliday(calendar))
			return false;

		if (calendar.get(Calendar.AM_PM) == 0) {
			am_pm = "AM";
			int shour = Integer.parseInt(Configs.getAm_peak_start_time().substring(0, 2));
			int smin = Integer.parseInt(Configs.getAm_peak_start_time().substring(3, 5));
			int ehour = Integer.parseInt(Configs.getAm_peak_end_time().substring(0, 2));
			int emin = Integer.parseInt(Configs.getAm_peak_end_time().substring(3, 5));

			int currentTime = hour * 100 + minute;
			int startTime = shour * 100 + smin;
			int endTime = ehour * 100 + emin;
			if (currentTime > startTime && currentTime < endTime) {
				log.debug("In AM Peak Hour");
				return true;
			} else {
				log.debug("NOT In AM Peak Hour");
				return false;
			}
		} else {
			am_pm = "PM";
			int shour = Integer.parseInt(Configs.getPm_peak_start_time().substring(0, 2));
			int smin = Integer.parseInt(Configs.getPm_peak_start_time().substring(3, 5));
			int ehour = Integer.parseInt(Configs.getPm_peak_end_time().substring(0, 2));
			int emin = Integer.parseInt(Configs.getPm_peak_end_time().substring(3, 5));

			int currentTime = hour * 100 + minute;
			int startTime = shour * 100 + smin;
			int endTime = ehour * 100 + emin;

			if (currentTime > startTime && currentTime < endTime) {
				log.debug("In PM Peak Hour");
				return true;
			} else {
				log.debug("NOT In PM Peak Hour");
				return false;
			}
		}

	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			try {
				log.debug("Glide_No_Data Sleep task starts");
				getInstance().checkGlideNoData();

			} catch (Exception e) {
				log.error("GlideNoData", e);
			}
		}
	}

}
