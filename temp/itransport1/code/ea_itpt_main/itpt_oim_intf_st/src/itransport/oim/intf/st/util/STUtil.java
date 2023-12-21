package itransport.oim.intf.st.util;

import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: STUtil
 * </p>
 * <p>
 * Description: ST Interface utility class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public final class STUtil {
	private static Logger log = Logger.getLogger(STUtil.class);

	private static boolean _STtoIT_Link_Status = false;
	private static boolean _ST_NameServer_Status = false;

	private static Boolean _ST_Link_Status_In_OIE = true;

	private static long _dateSTLastPing = 0L;
	private static Date _dateLinkDownDetection = new Date();

	public static synchronized void setSTtoIT_Link_Status(boolean success) {
		if (success) {
			_dateSTLastPing = System.currentTimeMillis();
		}
		_STtoIT_Link_Status = success;
	}

	public static synchronized void setST_NameServer_Status(boolean success) {
		_ST_NameServer_Status = success;
	}

	public static boolean isST_NameServer_Status() {
		return _ST_NameServer_Status;
	}

	public static boolean isSTLinkUp() {
		if (!_STtoIT_Link_Status) {
			log.info("ST to IT link is disconnected");
			return false;
		} else if (!BeanFactory.getSTITClient().isConnected()) {
			log.info("IT to ST link is disconnected");
			return false;
		} else if (!_ST_NameServer_Status) {
			log.info("ST nameserver is disconnected");
			return false;
		} else if (isSTPingTimeout()) {
			log.info("ST ping timeout");
			return false;
		}
		return true;
	}

	public static boolean isSTPingTimeout() {
		long timeout = STProperties.getSTPingTimeout();
		if ((System.currentTimeMillis() - _dateSTLastPing) > timeout)
			return true;
		else
			return false;
	}

	public static void updateSTStatusInOie() {

		if (log.isDebugEnabled()) {
			log.debug("ST_IT_Link_Status:" + _STtoIT_Link_Status + ",IT_ST_Link_Status:"
					+ BeanFactory.getSTITClient().isConnected() + ",ST_NameServer_Status:" + _ST_NameServer_Status
					+ ",isSTPingTimeout():" + isSTPingTimeout());
		}

		// If ST link is available ...
		if (isSTLinkUp()) {

			// If OIE thinks it is not up
			if (!Boolean.TRUE.equals(_ST_Link_Status_In_OIE)) {
				log.info("ST_IT_Link_Status:" + _STtoIT_Link_Status + ",IT_ST_Link_Status:"
						+ BeanFactory.getSTITClient().isConnected() + ",ST_NameServer_Status:" + _ST_NameServer_Status
						+ ",isSTPingTimeout():" + isSTPingTimeout() + " ==> Notify OIE that the link with ST is up");
				if (Constant.SUCCESS == BeanFactory.getOIEITClient().send_LinkUp()) {
					_ST_Link_Status_In_OIE = Boolean.TRUE;
				}
			}
			// If ST link is unavailable ...
		} else {

			// Set the link down detection date
			if (_dateLinkDownDetection == null)
				_dateLinkDownDetection = new Date();

			// If OIE thinks it is up
			if (Boolean.TRUE.equals(_ST_Link_Status_In_OIE)) {
				log.info("ST_IT_Link_Status:" + _STtoIT_Link_Status + ",IT_ST_Link_Status:"
						+ BeanFactory.getSTITClient().isConnected() + ",ST_NameServer_Status:" + _ST_NameServer_Status
						+ " ==> Notify OIE that the link with ST is down");
				if (Constant.SUCCESS == BeanFactory.getOIEITClient().send_LinkDown()) {
					_ST_Link_Status_In_OIE = Boolean.FALSE;
				}
			}
		}
	}

	/**
	 * If OI_IT_LINK is down then deny any invocation from ST Interface
	 */
	public static void STAccessDenied() {
		if (!BeanFactory.getOIEITClient().isConnected())
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
	}

	/**
	 * If ST_IT_LINK is down then deny any invocation from OIE
	 */

	public static void OIAccessDenied() {
		if (!BeanFactory.getSTITClient().isConnected()) {
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
		}
	}

	/**
	 * Log and print out the error message during the system running
	 * 
	 * @param _result
	 *            Error code
	 * @param className
	 *            The fault class
	 * @param action
	 *            The action or the method cause error ocurring
	 */

	public static int convertReply2OIE(final int result) {
		if (result == Constant.SUCCESS) {
			return result;
		} else {
			return Constant.FAILURE;
		}
	}

	public static int convertReply2ST(final int result) {
		if (result == Constant.SUCCESS) {
			return result;
		} else {
			return Constant.FAILURE_SYSTEM;
		}
	}

	public static String convert2PLCValue(final int num, final String format) {

		if (format.startsWith("BIT")) {
			short length = Short.parseShort(format.substring(3));

			final String val = Integer.toBinaryString(num);
			final int len = length - val.length();
			final StringBuffer buffer = new StringBuffer();
			for (int i = 0; i < len; i++) {
				buffer.append("0");
			}
			buffer.append(val);
			return buffer.toString();
		} else {
			return Integer.toString(num);
		}
	}

	public static Date get_Start_Date() {
		final Calendar cal = Calendar.getInstance();

		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH); // 0 - 11
		int day = cal.get(Calendar.DAY_OF_MONTH);
		int hour = cal.get(Calendar.HOUR_OF_DAY);
		int min = cal.get(Calendar.MINUTE);
		int sec = cal.get(Calendar.SECOND);

		if ((min >= 0) && (min < 55)) { // 00 - 54
			final int min_delay = 5 - min % 5;
			cal.set(year, month, day, hour, min + min_delay, 0);
		} else { // 55 - 60
			sec = 0;
			min = 0;
			if (hour == 23) {
				hour = 0;
				if (day < 28) {
					day++;
				} else {
					if ((month == 3) || (month == 5) || (month == 8)) { // 30 days
						if (day == 30) {
							month++;
							day = 1;
						} else {
							day++;
						}
					} else if (month == 11) { // 31 days change year
						if (day == 31) {
							year++;
							month = 0;
							day = 1;
						} else {
							day++;
						}
					} else if (month == 1) { // feb
						if ((year == 2008) || (year == 2012) || (year == 2016)) { // leap year
							if (day == 29) {
								month++;
								day = 1;
							} else {
								day++;
							}
						} else {
							if (day == 28) {
								month++;
								day = 1;
							} else {
								day++;
							}
						}
					} else { // 31 days
						if (day == 31) {
							month++;
							day = 1;
						} else {
							day++;
						}
					}
				}
				cal.set(year, month, day, hour, min, sec);
			} else {
				hour++;
				cal.set(year, month, day, hour, min, sec);
			}
		}
		return cal.getTime();

	}

	public static Calendar get_Start_Date(final Date temp_date) {
		final Calendar cal = Calendar.getInstance();
		cal.setTime(temp_date);
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH); // 0 - 11
		int day = cal.get(Calendar.DAY_OF_MONTH);
		int hour = cal.get(Calendar.HOUR_OF_DAY);
		int min = cal.get(Calendar.MINUTE);
		int sec = cal.get(Calendar.SECOND);

		if ((min >= 0) && (min < 55)) { // 00 - 54
			final int min_delay = 5 - min % 5;
			cal.set(year, month, day, hour, min + min_delay, 0);
		} else { // 55 - 60
			sec = 0;
			min = 0;
			if (hour == 23) {
				hour = 0;
				if (day < 28) {
					day++;
				} else {
					if ((month == 3) || (month == 5) || (month == 8)) { // 30 days
						if (day == 30) {
							month++;
							day = 1;
						} else {
							day++;
						}
					} else if (month == 11) { // 31 days change year
						if (day == 31) {
							year++;
							month = 0;
							day = 1;
						} else {
							day++;
						}
					} else if (month == 1) { // feb
						if ((year == 2008) || (year == 2012) || (year == 2016)) { // leap year
							if (day == 29) {
								month++;
								day = 1;
							} else {
								day++;
							}
						} else {
							if (day == 28) {
								month++;
								day = 1;
							} else {
								day++;
							}
						}
					} else { // 31 days
						if (day == 31) {
							month++;
							day = 1;
						} else {
							day++;
						}
					}
				}
				cal.set(year, month, day, hour, min, sec);
			} else {
				hour++;
				cal.set(year, month, day, hour, min, sec);
			}
		}
		return cal;

	}

	public static String formatTime(final long time) {
		try {
			final Calendar cal = Calendar.getInstance();
			final Date date = new Date(time);
			cal.setTime(date);
			return cal.getTime().toString();

		} catch (final Exception e) {
			log.debug("[STUtil] formatTime() Exception caught, using long value! ");
			return time + "";
		}
	}

	public static Date getDateLinkDownDetection() {
		return _dateLinkDownDetection;
	}

	public static void clearDateLinkDownDetection() {
		_dateLinkDownDetection = null;
	}

}
