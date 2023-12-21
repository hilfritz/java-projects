package itransport.tmc.utils;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.housekeep.MatchingFilenameFilter;
import itransport.tmc.logging.LogPushFailures;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

import org.apache.axis2.context.MessageContext;

public class TmcUtil {
	private static final SimpleDateFormat	DATE_FORMATTER	= new SimpleDateFormat("yyyyMMddHHmmss");

	/**
	 * This method will return current timestamp in String format
	 * 
	 * @return
	 */
	public static String getCurrentTimeStamp() {
		return DATE_FORMATTER.format(new Date());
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
		return filenamePrefix + timestamp + TmcConstants.TMC_XML_FILE_EXTENSION;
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
		return filenamePrefix + timestamp + TmcConstants.TMC_TMP_FILE_EXTENSION;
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
		cal.add(Calendar.DAY_OF_MONTH, (TmcPushConfigs.getHousekeepDays() - 1) * -1);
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
	 * @param tmcType
	 * @return
	 */
	public static boolean isAllowedToAccessWebService(String ipAddr, String username, String password, String tmcType) {

		if (TmcDAO.isAllowedToDownload(ipAddr, username, password, tmcType)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForWebServices(ipAddr, username, tmcType);
			return false;
		}

	}

	/**
	 * Check if user is allowed to trigger TMC Push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @param tmcType
	 * @return
	 */
	public static boolean isAllowedToTriggerTmcPush(String ipAddr, String username, String password, String tmcType) {

		if (TmcDAO.isAllowedToTriggerTmcPush(ipAddr, username, password)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForTriggerTmcPush(ipAddr, username, tmcType);
			return false;
		}

	}

	/**
	 * Check if user is allowed to trigger Location Table Push
	 * 
	 * @param ipAddr
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean isAllowedToTriggerLocationTablePush(String ipAddr, String username, String password) {

		if (TmcDAO.isAllowedToTriggerLocationTablePush(ipAddr, username, password)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForTriggerLocationTablePush(ipAddr, username);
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
		} else if ((new Date().getTime() - lastFailureDate.getTime()) <= (TmcPushConfigs.getPushConnectionFailureThreshold() * 60 * 1000)) {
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
	 * Return a new ByteArrayOutputStream
	 * 
	 * @return
	 */
	public static ByteArrayOutputStream getNewByteArrayOutputStream() {
		return new ByteArrayOutputStream(TmcConstants.XML_MEMORY_BUFFER_INITIAL_SIZE);
	}

	/**
	 * Generate a list of lane blockage tmc events for incident, if available.<br>
	 * HashMap&lt;TMC Event Code, Quantifier&gt;<br>
	 * Only for Expressway and EA
	 * 
	 * @param incident
	 * @return
	 */
	public static HashMap<String, String> generateLaneBlockageTmcEvents(TmcIncidentDO incident) {
		HashMap<String, String> results = new HashMap<String, String>();

		// Lane info must be length of 11 characters
		if (incident.getLaneBlockage() != null && incident.getLaneBlockage().length() == 11) {

			// Only generate lane blockage for Expressway, Arterial and EA
			if (incident.getLocType() == TmcConstants.IR_LOC_TYPE_EWAY
				|| incident.getLocType() == TmcConstants.IR_LOC_TYPE_ARTERIAL
				|| incident.getLocType() == TmcConstants.IR_LOC_TYPE_EA) {

				int numberOfLanesToStrip = 0;

				// Arterial lane blockage needs special handling
				if (incident.getLocType() == TmcConstants.IR_LOC_TYPE_ARTERIAL) {

					// Loop index 1,2,3,4 for turning lane, index 0 is not used
					for (int i = 1; i < 5; i++) {

						// If either 2 left or 2 right lane is not normal or not
						// in use
						if (incident.getLaneBlockage().charAt(i) != TmcConstants.IR_LANE_NORMAL
							&& incident.getLaneBlockage().charAt(i) != TmcConstants.IR_LANE_NOT_IN_USE) {
							// Turning lane is closed
							results.put(TmcConstants.TMC_EVENT_CODE_TURNING_LANE_BLOCKED, "");
							break;
						}
					}
					numberOfLanesToStrip = 5;

				} else {
					// If road shoulder is not normal or not in use
					if (incident.getLaneBlockage().charAt(0) != TmcConstants.IR_LANE_NORMAL
						&& incident.getLaneBlockage().charAt(0) != TmcConstants.IR_LANE_NOT_IN_USE) {
						// Road shoulder is closed
						results.put(TmcConstants.TMC_EVENT_CODE_ROAD_SHOULDER_LANE_BLOCKED, "");
					}
					numberOfLanesToStrip = 1;
				}

				// Strip away the road shoulder and the left most lanes
				String lanes = incident.getLaneBlockage();
				lanes = lanes.substring(numberOfLanesToStrip, lanes.length());

				// Strip away lanes that are not in use
				lanes = lanes.replaceAll("" + TmcConstants.IR_LANE_NOT_IN_USE, "");

				// The length will determin how many lanes are there for the
				// road
				int numberOfLanes = lanes.length();
				int numberOfLanesBlocked = 0;

				// Process if there are lanes
				if (numberOfLanes > 0) {
					boolean[] lanesBlocked = new boolean[numberOfLanes];
					for (int i = 0; i < lanesBlocked.length; i++) {
						// If the lane is not normal status, means lane is
						// blocked
						if (lanes.charAt(i) != TmcConstants.IR_LANE_NORMAL) {
							lanesBlocked[i] = true;
							numberOfLanesBlocked++;
						} else {
							lanesBlocked[i] = false;
						}
					}

					// All lanes are blocked
					if (numberOfLanesBlocked == numberOfLanes) {
						results.put(TmcConstants.TMC_EVENT_CODE_LANES_BLOCKED, "" + numberOfLanesBlocked);
					} else if (numberOfLanesBlocked > 0) {
						// There are some lanes being blocked

						// Check left lanes being blocked, process from left
						int numberOfLeftLanesBlocked = 0;
						for (int i = 0; i < lanesBlocked.length; i++) {
							if (lanesBlocked[i] == true) {
								numberOfLeftLanesBlocked++;
							} else {
								// Not blocked, stop checking from left
								break;
							}
						}
						if (numberOfLeftLanesBlocked > 0) {
							results.put(TmcConstants.TMC_EVENT_CODE_LEFT_LANES_BLOCKED, "" + numberOfLeftLanesBlocked);
						}

						// Check right lanes being blocked, process from right
						int numberOfRightLanesBlocked = 0;
						for (int i = lanesBlocked.length - 1; i >= 0; i--) {
							if (lanesBlocked[i] == true) {
								numberOfRightLanesBlocked++;
							} else {
								// Not blocked, stop checking from right
								break;
							}
						}
						if (numberOfRightLanesBlocked > 0) {
							results.put(TmcConstants.TMC_EVENT_CODE_RIGHT_LANES_BLOCKED, "" + numberOfRightLanesBlocked);
						}

						// Check centre lanes being blocked, set up the
						// left/right boundary to check
						int leftIndexToCheck = numberOfLeftLanesBlocked;
						int rightIndexToCheck = numberOfLanes - numberOfRightLanesBlocked;

						int numberOfCentreLanesBlocked = 0;
						// Check through the boundary
						for (int i = leftIndexToCheck; i < rightIndexToCheck; i++) {
							if (lanesBlocked[i] == true) {
								numberOfCentreLanesBlocked++;
							}
						}
						if (numberOfCentreLanesBlocked > 0) {
							results.put(TmcConstants.TMC_EVENT_CODE_CENTRE_LANES_BLOCKED,
									"" + numberOfCentreLanesBlocked);
						}

					} else {
						// Don't need to process if there are no lanes being
						// blocked
					}

				}
			}
		}

		return results;
	}

	/**
	 * Determine the TMC Direction.<br>
	 * If only have 1 location code, return 0
	 * 
	 * @param locationCodes
	 * @return
	 */
	public static int determineTmcDirection(ArrayList<Integer> locationCodes) {
		if (locationCodes != null && locationCodes.size() > 1) {

			int startLocationCode = locationCodes.get(0);
			int endLocationCode = locationCodes.get(locationCodes.size() - 1);

			// Positive
			if (startLocationCode < endLocationCode) {
				return 0;
			} else { // Negative
				return 1;
			}
		} else {
			return 0;
		}
	}
}
