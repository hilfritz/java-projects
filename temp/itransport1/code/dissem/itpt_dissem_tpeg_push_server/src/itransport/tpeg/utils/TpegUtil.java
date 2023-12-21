package itransport.tpeg.utils;

import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.housekeep.MatchingFilenameFilter;
import itransport.tpeg.logging.LogPushFailures;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;

import org.apache.axis2.context.MessageContext;

public class TpegUtil {
	private static final SimpleDateFormat	DATE_FORMATTER		= new SimpleDateFormat("yyyyMMddHHmmss");
	private static final SimpleDateFormat	TPEG_DATE_FORMATTER	= new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'+8'");

	/**
	 * Return new HashMap<String, String> that have items in insertion order.
	 * 
	 * @return
	 */
	public static HashMap<String, String> getNewLinkedHashMap() {
		return new LinkedHashMap<String, String>();
	}

	/**
	 * This method will return timestamp in String format
	 * 
	 * @param date
	 * @return
	 */
	public static String getTimeStamp(Date date) {
		return DATE_FORMATTER.format(date);
	}

	/**
	 * This method will return TPEG timestamp in String format.<br>
	 * If date is null, return empty String.
	 * 
	 * @param date
	 * @return
	 */
	public static String getTpegTimeStamp(Date date) {
		if (date != null) {
			return TPEG_DATE_FORMATTER.format(date);
		} else {
			return "";
		}
	}

	/**
	 * Generate the filename that contains the timestamp and ends with the xml
	 * file extension
	 * 
	 * @param filename
	 *            Filename prefix
	 * @param timestamp
	 *            The timestamp to be used
	 * @return
	 */
	public static String generateXmlFilenameWithTimeStamp(String filenamePrefix, String timestamp) {
		return filenamePrefix + timestamp + TpegConstants.TPEG_XML_FILE_EXTENSION;
	}

	/**
	 * Generate the filename that contains the timestamp and ends with the tmp
	 * file extension
	 * 
	 * @param filename
	 *            Filename prefix
	 * @param timestamp
	 *            The timestamp to be used
	 * @return
	 */
	public static String generateTmpFilenameWithTimeStamp(String filenamePrefix, String timestamp) {
		return filenamePrefix + timestamp + TpegConstants.TPEG_TMP_FILE_EXTENSION;
	}

	/**
	 * This method will generate the Date for tomorrow at 00:00:00
	 * 
	 * @return
	 */
	public static Date getTomorrowDate() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, 1);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.clear(Calendar.MINUTE);
		cal.clear(Calendar.SECOND);
		cal.clear(Calendar.MILLISECOND);

		return cal.getTime();
	}

	/**
	 * Calculate the earliest date to perform the housekeeping.
	 * 
	 * @return
	 */
	public static Date getEarliestHousekeepDate() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, (TpegPushConfigs.getHousekeepDays() - 1) * -1);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.clear(Calendar.MINUTE);
		cal.clear(Calendar.SECOND);
		cal.clear(Calendar.MILLISECOND);

		return cal.getTime();
	}

	/**
	 * Generate the full folder path
	 * 
	 * @param mainLocation
	 * @param subFolder
	 * @return
	 */
	public static String generateFolderPath(String mainLocation, String subFolder) {
		return mainLocation + subFolder;
	}

	/**
	 * This method will return a list of files that matching the parameters.
	 * 
	 * @param location
	 * @param fileNameStartWith
	 * @param fileExtension
	 * @return
	 */
	public static File[] getMatchingFiles(String location, String fileNameStartWith, String fileExtension) {
		return new File(location).listFiles(new MatchingFilenameFilter(fileNameStartWith, fileExtension));
	}

	/**
	 * Get the client ip address accessing the web service
	 * 
	 * @return
	 */
	public static String getClientIpAddress() {
		MessageContext inMessageContext = MessageContext.getCurrentMessageContext();
		String ip = (String) inMessageContext.getProperty("REMOTE_ADDR");
		return ip;
	}

	/**
	 * Check if user is allowed to access the web service
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @param tpegType
	 * @return
	 */
	public static boolean isAllowedToAccessWebService(String ipAddr, String username, String password, String tpegType) {

		if (TpegDAO.isAllowedToDownload(ipAddr, username, password, tpegType)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForWebServices(ipAddr, username, tpegType);
			return false;
		}

	}

	/**
	 * Check if user is allowed to trigger TPEG Push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @param tpegType
	 * @return
	 */
	public static boolean isAllowedToTriggerTpegPush(String ipAddr, String username, String password, String tpegType) {

		if (TpegDAO.isAllowedToTriggerTpegPush(ipAddr, username, password)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForTriggerTpegPush(ipAddr, username, tpegType);
			return false;
		}

	}

	/**
	 * Generate the date based on the number of hours supplied.<br>
	 * numberOfHours = 2 -> Current Date + 2 hour<br>
	 * numberOfHours = -5 -> Current Date - 5 hour
	 * 
	 * @param numberOfHours
	 * @return
	 */
	public static Date generateDateByHourDifference(int numberOfHours) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.HOUR_OF_DAY, numberOfHours);
		return cal.getTime();
	}

	/**
	 * Determine if user is active.<br>
	 * User is active if last connection failure date is within the threshold.
	 * 
	 * @param lastFailureDate
	 * @return
	 */
	public static boolean isUserStillActive(Date lastFailureDate) {
		// If no last failure date, user is still active
		if (lastFailureDate == null) {
			return true;
		} else if ((new Date().getTime() - lastFailureDate.getTime()) <= (TpegPushConfigs.getPushConnectionFailureThreshold() * 60 * 1000)) {
			// If last failure date is within the threshold, user is still
			// active
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Return a NumberFormat object that is configured with the minNumOfDigits
	 * 
	 * @param minNumOfDigits
	 * @return
	 */
	public static NumberFormat getNumberFormatter(int minNumOfDigits) {
		NumberFormat nf = NumberFormat.getIntegerInstance();
		nf.setMinimumIntegerDigits(minNumOfDigits);
		nf.setGroupingUsed(false);
		return nf;
	}

	/**
	 * Remove the remaining decimal places until numOfDecimalPlaces
	 * 
	 * @param numOfDecimalPlaces
	 * @return
	 */
	public static String stripDecimalPlaces(double number, int numOfDecimalPlaces) {
		NumberFormat nf = NumberFormat.getNumberInstance();
		nf.setMaximumFractionDigits(numOfDecimalPlaces);
		nf.setGroupingUsed(false);
		return nf.format(number);
	}

	/**
	 * Return a new ByteArrayOutputStream
	 * 
	 * @return
	 */
	public static ByteArrayOutputStream getNewByteArrayOutputStream() {
		return new ByteArrayOutputStream(TpegConstants.XML_MEMORY_BUFFER_INITIAL_SIZE);
	}
}
