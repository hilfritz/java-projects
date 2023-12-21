package itransport.oim.oie.iw;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.corba.server.CorbaServerIW;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;

public class VisiNotifyWatcher {
	private static Logger log = Logger.getLogger(VisiNotifyWatcher.class);

	private static final VisiNotifyWatcher instance = new VisiNotifyWatcher();

	private static final String CONST_KEY_MIN_PERCENTAGE_OF_IW = "VisiNotifyWatcher.min.percentage.IW";
	private static final String CONST_KEY_MAX_UNABLE_LOGIN_OF_IW = "VisiNotifyWatcher.max.unable.login.IW";
	private static final String CONST_KEY_MAX_LOGIN_ISSUE_TIME = "VisiNotifyWatcher.max.IW.login.issue.time";
	private static final String CONST_KEY_NUMBER_OF_MINUTE = "VisiNotifyWatcher.number.minutes";
	private static final String CONST_KEY_MIN_NUMBER_OF_EVENT = "VisiNotifyWatcher.min.number.Event";
	private static final String CONST_KEY_ENABLE_AUTO_VISINOTIFY_RESTART = "VisiNotifyWatcher.enable.auto.visinotify.restart";
	private static final String CONST_KEY_SLEEP_TIME_BEFORE_INFORMING_IWS_SEC = "VisiNotifyWatcher.sleep.time.before.informing.IWs.seconds";
	private static final String CONST_KEY_NO_RESTART_TIME_AFTER_REINIT_SEC = "VisiNotifyWatcher.no.restart.sec.after.reinit";

	private static final String CONST_VALUE_ENABLE_AUTO_VISINOTIFY_RESTART = "YES";
	private static final String CONST_VALUE_DISABLE_AUTO_VISINOTIFY_RESTART = "NO";
	public static final String CONST_VALUE_OIM_USER_ID = "OIE_Main";

	private static final int CONST_DEFAULT_NUMBER_OF_MINUTE = 5;
	private static final int CONST_DEFAULT_MIN_PERCENTAGE_OF_IW = 80;
	private static final int CONST_DEFAULT_MAX_UNABLE_LOGIN_OF_IW = 2;
	private static final int CONST_DEFAULT_MAX_LOGIN_ISSUE_TIME = 2;
	private static final int CONST_DEFAULT_MIN_NUMBER_OF_EVENT = 0;
	private static final int CONST_DEFAULT_SLEEP_TIME_BEFORE_INFORMING_IWS_SEC = 5;
	private static final int CONST_DEFAULT_NO_RESTART_TIME_AFTER_REINIT_SEC = 600;
	private static final String CONST_DEFAULT_ENABLE_AUTO_VISINOTIFY_RESTART = CONST_VALUE_DISABLE_AUTO_VISINOTIFY_RESTART;

	private static final ConcurrentHashMap<String, ConcurrentLinkedQueue<VisiNotifyCount>> _countingBuffer = new ConcurrentHashMap<String, ConcurrentLinkedQueue<VisiNotifyCount>>();
	private static final ConcurrentHashMap<String, ConcurrentLinkedQueue<LoginIssueRecord>> _loginIssueBuffer = new ConcurrentHashMap<String, ConcurrentLinkedQueue<LoginIssueRecord>>();
	private static long lastReinitTime = 0;

	private VisiNotifyWatcher() {

	}

	public static VisiNotifyWatcher getInstance() {
		return instance;
	}

	public void IWCheckInVisiNotifyEvents(String iw_id, int num_event) {
		ConcurrentLinkedQueue<VisiNotifyCount> currentRecords = _countingBuffer.get(iw_id);
		if (currentRecords == null) {
			currentRecords = new ConcurrentLinkedQueue<VisiNotifyCount>();
		}
		currentRecords.add(new VisiNotifyCount(num_event));
		_countingBuffer.put(iw_id, currentRecords);
	}

	public void reportIWLoginIssue(String iw_id) {
		ConcurrentLinkedQueue<LoginIssueRecord> loginIssues = _loginIssueBuffer.get(iw_id);
		if (loginIssues == null) {
			loginIssues = new ConcurrentLinkedQueue<LoginIssueRecord>();
		}
		loginIssues.add(new LoginIssueRecord(iw_id, Calendar.getInstance()));
		_loginIssueBuffer.put(iw_id, loginIssues);
	}

	public static void removeOldRecords() {
		int numberOfMinutes = getIntegerProperties(CONST_KEY_NUMBER_OF_MINUTE, CONST_DEFAULT_NUMBER_OF_MINUTE);
		Calendar cutoffTime = Calendar.getInstance();
		cutoffTime.add(Calendar.MINUTE, (0 - numberOfMinutes));

		// Remove Old Event buffer count...
		for (String currentIW : _countingBuffer.keySet()) {
			ConcurrentLinkedQueue<VisiNotifyCount> recordsQueue = _countingBuffer.get(currentIW);

			// Remove records with older time than the configured cut off time.
			while (recordsQueue != null && recordsQueue.peek() != null
					&& recordsQueue.peek().getReportTime().before(cutoffTime)) {
				recordsQueue.poll();
			}

			// Remove it from buffer if there is no more records for this IW.
			if (recordsQueue == null || recordsQueue.isEmpty()) {
				_countingBuffer.remove(currentIW);
			}
		}

		// Remove Old login Issue
		for (String currentIW : _loginIssueBuffer.keySet()) {
			ConcurrentLinkedQueue<LoginIssueRecord> recordsQueue = _loginIssueBuffer.get(currentIW);

			// Remove records with older time than the configured cut off time.
			while (recordsQueue != null && recordsQueue.peek() != null
					&& recordsQueue.peek().getReportTime().before(cutoffTime)) {
				recordsQueue.poll();
			}

			// Remove it from buffer if there is no more records for this IW.
			if (recordsQueue == null || recordsQueue.isEmpty()) {
				_loginIssueBuffer.remove(currentIW);
			}
		}
	}

	private static List<String> getNumberOfIWWithFullEventRecord() {
		int numberOfMinutes = getIntegerProperties(CONST_KEY_NUMBER_OF_MINUTE, CONST_DEFAULT_NUMBER_OF_MINUTE);

		List<String> result = new LinkedList<String>();
		HashSet<String> logonIWs = new HashSet<String>(Arrays.asList(UserLogHandling.getAllIWs()));
		Iterator<String> iwIter = _countingBuffer.keySet().iterator();
		while (iwIter.hasNext()) {
			String currentIW = iwIter.next();
			boolean haveFullRecords = _countingBuffer.get(currentIW).size() == numberOfMinutes;
			if (!logonIWs.contains(currentIW)) {
				log.info("VisiNotifyWatcher - IW[" + currentIW + "] detected in login page. Ignore it from checking. ");
			} else if (haveFullRecords) {
				result.add(currentIW);
			} else {
				log.debug("The IW [" + currentIW + "] do not have enough records...");
			}
		}
		return result;
	}

	public static void printAllIWStatus() {
		log.info("VisiNotifyWatcher - Printing IW VisiNotify Status...");

		for (String currentIW : _countingBuffer.keySet()) {
			ConcurrentLinkedQueue<VisiNotifyCount> recordsQueue = _countingBuffer.get(currentIW);
			log.info("VisiNotifyWatcher - " + currentIW);
			for (VisiNotifyCount count : recordsQueue) {
				log.info("VisiNotifyWatcher -      " + count.toString());
			}
		}

		log.info("VisiNotifyWatcher - Printing Login Issue Status");

		for (String currentIW : _loginIssueBuffer.keySet()) {
			ConcurrentLinkedQueue<LoginIssueRecord> loginIssues = _loginIssueBuffer.get(currentIW);
			if (loginIssues != null && !loginIssues.isEmpty()) {
				log.info(currentIW + " has login issue.");
			}
		}
	}

	private static int getIntegerProperties(String key, int defaultValue) {
		try {
			return Integer.parseInt(PropertiesUtil.getApplicationProperties().getProperty(key));
		} catch (Exception e) {
			log.error(e);
			log.info("VisiNotifyWatcher - Failed to retrieve \"" + key + "\", using default value=" + defaultValue);
			return defaultValue;
		}
	}

	private static String getStringProperties(final String key, final String defaultValue) {
		try {
			String value = PropertiesUtil.getApplicationProperties().getProperty(key);
			if (value == null) {
				return defaultValue;
			} else {
				return value;
			}
		} catch (Exception e) {
			log.error(e);
			log.info("VisiNotifyWatcher - Failed to retrieve \"" + key + "\", using default value=" + defaultValue);
			return defaultValue;
		}
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			log.info("VisiNotifyWatcher - Checking Start...");

			boolean enableAutoVisiNotifyRestart = getStringProperties(CONST_KEY_ENABLE_AUTO_VISINOTIFY_RESTART,
					CONST_DEFAULT_ENABLE_AUTO_VISINOTIFY_RESTART)
							.equalsIgnoreCase(CONST_VALUE_ENABLE_AUTO_VISINOTIFY_RESTART);
			int sleepTimeBeforeInformingIWsSec = getIntegerProperties(CONST_KEY_SLEEP_TIME_BEFORE_INFORMING_IWS_SEC,
					CONST_DEFAULT_SLEEP_TIME_BEFORE_INFORMING_IWS_SEC);
			int noRestartTimeAfterReinit = getIntegerProperties(CONST_KEY_NO_RESTART_TIME_AFTER_REINIT_SEC,
					CONST_DEFAULT_NO_RESTART_TIME_AFTER_REINIT_SEC);

			removeOldRecords();
			printAllIWStatus();
			List<String> checkingIWs = getNumberOfIWWithFullEventRecord();
			if (hasVisiNotifyCountIssue(checkingIWs) || hasVisiNotifyLoginIssue()) {
				log.info("VisiNotifyWatcher - Should Restart Visinotify & Auto-Restart is \""
						+ (enableAutoVisiNotifyRestart ? "Enabled" : "Disable") + "\"");
				if (enableAutoVisiNotifyRestart) {
					boolean outsideNoRestartPeriod = (lastReinitTime + noRestartTimeAfterReinit * 1000) < Calendar
							.getInstance().getTime().getTime();
					if (outsideNoRestartPeriod) {
						try {
							log.info("VisiNotifyWatcher - Restarting Visinotify");
							CorbaServerIW.restartVisiNotifyLogic(CONST_VALUE_OIM_USER_ID);
						} catch (Exception e) {
							log.error("VisiNotifyWatcher - Error when restarting Visinotify... ", e);
						}
						try {
							Thread.sleep(sleepTimeBeforeInformingIWsSec * 1000);
							log.info("VisiNotifyWatcher - Informing all IW to reset VisiNotify...");
							CorbaClientIWs.informVisiNofifyRestarted();
						} catch (Exception e) {
							log.error("VisiNotifyWatcher - Error when informing all IW to reset VS connection... ", e);
						}
						lastReinitTime = Calendar.getInstance().getTime().getTime();
					} else {
						log.info("VisiNotifyWatcher - The visinotify is restarted within " + noRestartTimeAfterReinit
								+ " sec. Skip this time. ");
					}
				}
			} else {
				log.info("VisiNotifyWatcher - Healthy");
			}
			log.info("VisiNotifyWatcher - Checking End...");
		}

		private boolean hasVisiNotifyCountIssue(List<String> iws) {
			// Check Input
			boolean invalidInput = iws == null || iws.isEmpty();
			if (invalidInput) {
				log.info("VisiNotifyWatcher - No IWs to Check...");
				return false;
			}

			// Get System Settings
			int noHealthyPercentage = getIntegerProperties(CONST_KEY_MIN_PERCENTAGE_OF_IW,
					CONST_DEFAULT_MIN_PERCENTAGE_OF_IW);
			int minNumberEvent = getIntegerProperties(CONST_KEY_MIN_NUMBER_OF_EVENT, CONST_DEFAULT_MIN_NUMBER_OF_EVENT);

			if (noHealthyPercentage > 100) {
				noHealthyPercentage = 100;
				log.info("VisiNotifyWatcher - noHealthyPercentage higher than 100%, reset to 100%.");
			}
			if (noHealthyPercentage < 0) {
				noHealthyPercentage = 0;
				log.info("VisiNotifyWatcher - noHealthyPercentage lower than 0%, reset to 0%.");
			}

			// Calculate maximum number of allow problem IW
			int numberOfMaxProblemIW = (iws.size() * noHealthyPercentage) / 100;

			// If minimum of problem IW cannot be zero, no IW having issue
			// should not restart VisiNotify.
			numberOfMaxProblemIW = numberOfMaxProblemIW == 0 ? 1 : numberOfMaxProblemIW;

			log.info("VisiNotifyWatcher - checking IWs [" + iws.size() + "]; max. Unhealthy [" + noHealthyPercentage
					+ "% --> " + numberOfMaxProblemIW + "IWs]; min. Event[" + minNumberEvent + "];");

			HashSet<String> logonIWs = new HashSet<String>(Arrays.asList(UserLogHandling.getAllIWs()));

			// Check one by one... (because all the old records already been
			// removed before this function call, so we can straight away
			// count.)
			Iterator<String> iter = iws.iterator();
			int numFailedIW = 0;
			while (iter.hasNext()) {
				String currIW = iter.next();
				Iterator<VisiNotifyCount> recordsIter = _countingBuffer.get(currIW).iterator();
				int currentTotalCount = 0;
				while (recordsIter.hasNext()) {
					currentTotalCount += recordsIter.next().getCount();
				}

				boolean belowMinCount = currentTotalCount <= minNumberEvent;
				if (!logonIWs.contains(currIW)) {
					log.info(
							"VisiNotifyWatcher - IW[" + currIW + "] detected in login page. Ignore it from checking. ");
				} else if (belowMinCount) {
					numFailedIW++;
					log.info("VisiNotifyWatcher - IW[" + currIW + "] have count below min Event count.");
				}
			}
			boolean hasVisiNotifyIssue = (numFailedIW >= numberOfMaxProblemIW);
			return hasVisiNotifyIssue;
		}

		private boolean hasVisiNotifyLoginIssue() {
			boolean hasVisiNotifyLoginIssue = false;

			// Get System Settings
			int maxIWLoginIssue = getIntegerProperties(CONST_KEY_MAX_UNABLE_LOGIN_OF_IW,
					CONST_DEFAULT_MAX_UNABLE_LOGIN_OF_IW);
			int maxLoginIssueTime = getIntegerProperties(CONST_KEY_MAX_LOGIN_ISSUE_TIME,
					CONST_DEFAULT_MAX_LOGIN_ISSUE_TIME);
			Calendar cutoffTime = Calendar.getInstance();
			cutoffTime.add(Calendar.MINUTE, -maxLoginIssueTime);

			int problemCount = 0;
			for (String iwID : _loginIssueBuffer.keySet()) {
				for (LoginIssueRecord loginIssue : _loginIssueBuffer.get(iwID)) {
					if (loginIssue.getReportTime().after(cutoffTime)) {
						log.info("IW[" + iwID + "] have login issue...");
						problemCount++;
						break;
					}
				}
			}
			hasVisiNotifyLoginIssue = problemCount >= maxIWLoginIssue;
			return hasVisiNotifyLoginIssue;
		}
	}

	public static class VisiNotifyCount {
		private int count;
		private Calendar reportTime;
		private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

		public VisiNotifyCount(int inputCount) {
			this.count = inputCount;
			this.reportTime = Calendar.getInstance();
		}

		public int getCount() {
			return count;
		}

		public Calendar getReportTime() {
			return reportTime;
		}

		@Override
		public String toString() {
			return "EventCount - [reportTime=" + dateFormat.format(this.reportTime.getTime()) + ", count=" + this.count
					+ "]";
		}
	}

	public static class LoginIssueRecord {
		private String CCM_ID;
		private Calendar reportTime;
		private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

		public LoginIssueRecord(String cCM_ID, Calendar reportTime) {
			super();
			CCM_ID = cCM_ID;
			this.reportTime = reportTime;
		}

		public String getCCM_ID() {
			return CCM_ID;
		}

		public void setCCM_ID(String cCM_ID) {
			CCM_ID = cCM_ID;
		}

		public Calendar getReportTime() {
			return reportTime;
		}

		public void setReportTime(Calendar reportTime) {
			this.reportTime = reportTime;
		}

		@Override
		public String toString() {
			return "LoginIssueRecord [CCM_ID=" + CCM_ID + ", reportTime=" + dateFormat.format(this.reportTime.getTime())
					+ "]";
		}
	}
}
