package itransport.oim.oie.util;

import java.io.IOException;
import java.util.Calendar;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientUMH;
import itransport.oim.oie.snmp.SNMPHelper_UPS;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;

public class UPSMonitor extends SchedJob {
	private static Logger log = Logger.getLogger(UPSMonitor.class);

	private static final String CONST_KEY_UPS_ADDRESS = "UPSMonitor.ups.address";
	private static final String CONST_KEY_UPS_OID = "UPSMonitor.ups.OID";
	private static final String CONST_KEY_UPS_COMMUNITY = "UPSMonitor.ups.community";
	private static final String CONST_KEY_UPS_ACTIVATE_RELATIONSHIP = "UPSMonitor.ups.OID.activate.relationship";
	private static final String CONST_KEY_UPS_ACTIVATE_RELATIONSHIP_REFERENCE_VALUE = "UPSMonitor.ups.OID.activate.relationship.reference.value";
	private static final String CONST_KEY_UPS_OLD_RECORD_EXPIRE_TIME = "UPSMonitor.ups.old.record.expire.time";
	private static final String CONST_KEY_UPS_MAX_ACTIVATION_TIME = "UPSMonitor.ups.max.activation.time";
	private static final String CONST_KEY_UPS_ACTIVATION_CONSIDE_DURATION = "UPSMonitor.ups.activation.conside.duration";
	private static final String CONST_KEY_SHUT_DOWN_SH_COMMAND = "UPSMonitor.shut.down.sh.command";
	private static final String CONST_KEY_UPS_SHUTDOWN_EXTERNAL_SYSTEM = "UPSMonitor.shut.down.external";

	private static SNMPHelper_UPS snmpHelper = null;

	private static UPSActivatedRecord currentActivatedInfo = null;
	private static ConcurrentLinkedQueue<UPSActivatedRecord> UPSActivationBuffer = new ConcurrentLinkedQueue<UPSActivatedRecord>();

	private static String UPS_address = null;
	private static String UPS_OID = null;
	private static String UPS_Community = null;
	private static String UPS_ActivateRelationship = null;
	private static String UPS_ActivateReferenceValue = null;
	private static String UPS_OldRecordExpireTime = null;
	private static String UPS_MaxUPSActivationTime = null;
	private static String UPS_MaxUPSActivationConsideDuration = null;
	private static String UPS_ShutDownSHCommand = null;
	private static String UPS_ShutDownExternalSys = null;

	@Override
	public synchronized void exec() {
		try {

			if (!ensureSNMP()) {
				log.warn("UPSMonitor : Failed to initialize SNMP service. Skip.");
				return;
			}

			if (!refreshParameters()) {
				log.warn("UPSMonitor : Failed to refresh parameters. Skip.");
				return;
			}

			if (!cleanBuffer(UPS_OldRecordExpireTime)) {
				log.warn("UPSMonitor : Failed to clean buffer. Skip.");
				return;
			}

			String result = queryUPSStatus(UPS_address, UPS_OID, UPS_Community);
			if (result == null) {
				log.warn("UPSMonitor : Failed to get UPS Status. Skip.");
				return;
			}

			if (!updateUPSStatus(result, UPS_ActivateReferenceValue, UPS_ActivateRelationship)) {
				log.warn("UPSMonitor : Failed to update UPS Status to Buffer. Skip.");
				return;
			}

			Integer maxUPSActivationTime = Integer.parseInt(UPS_MaxUPSActivationTime);
			Integer UPSConsideActivationDuration = Integer.parseInt(UPS_MaxUPSActivationConsideDuration);
			if (shouldShutDown(maxUPSActivationTime, UPSConsideActivationDuration)) {
				log.info("UPSMonitor : Should Shut Down Detected. Proceeding to Shut Down Procedure.");

				if (shutDownExternalSystems(UPS_ShutDownExternalSys.compareToIgnoreCase("YES") == 0)) {
					log.warn("UPSMonitor : Failed to shut down external Systems. Skip.");
					return;
				}

				if (shutDownITPTServers(UPS_ShutDownSHCommand)) {
					log.warn("UPSMonitor : Failed to shut down Internal Servers. Skip.");
					return;
				}
			} else {
				log.info("UPSMonitor : Healthy.");
			}
		} catch (Throwable e) {
			log.error("UPSMonitor : Error when executing UPSMonitor Periodic Task", e);
		}
	}

	public static class UPSMonitorSignalSimulation extends SchedJob {
		@Override
		public void exec() {
			log.info("UPSMonitorSignalSimulation : Started UPS Monitor Signal Simulation.");
			try {
				refreshParameters();
			} catch (Exception e) {
				log.error("Error when refreshing parameter. Skip.", e);
				return;
			}

			try {
				shutDownExternalSystems(UPS_ShutDownExternalSys.compareToIgnoreCase("YES") == 0);
			} catch (Exception e) {
				log.error("UPSMonitor Signal Simulation : shutDownExternalSystems() failed.");
			}

			try {
				shutDownITPTServers(UPS_ShutDownSHCommand);
			} catch (Exception e) {
				log.error("UPSMonitor Signal Simulation : shutDownITPTServers() failed.");
			}
			log.info("UPSMonitorSignalSimulation : Ended UPS Monitor Signal Simulation.");
		}
	}

	private static boolean refreshParameters() {
		log.info("UPSMonitor : Refreshing UPS monitoring parameters.");
		UPS_address = getStringProperty(CONST_KEY_UPS_ADDRESS);
		UPS_OID = getStringProperty(CONST_KEY_UPS_OID);
		UPS_Community = getStringProperty(CONST_KEY_UPS_COMMUNITY);
		UPS_ActivateRelationship = getStringProperty(CONST_KEY_UPS_ACTIVATE_RELATIONSHIP);
		UPS_ActivateReferenceValue = getStringProperty(CONST_KEY_UPS_ACTIVATE_RELATIONSHIP_REFERENCE_VALUE);
		UPS_OldRecordExpireTime = getStringProperty(CONST_KEY_UPS_OLD_RECORD_EXPIRE_TIME);
		UPS_MaxUPSActivationTime = getStringProperty(CONST_KEY_UPS_MAX_ACTIVATION_TIME);
		UPS_MaxUPSActivationConsideDuration = getStringProperty(CONST_KEY_UPS_ACTIVATION_CONSIDE_DURATION);
		UPS_ShutDownSHCommand = getStringProperty(CONST_KEY_SHUT_DOWN_SH_COMMAND);
		UPS_ShutDownExternalSys = getStringProperty(CONST_KEY_UPS_SHUTDOWN_EXTERNAL_SYSTEM);

		boolean invalidConfiguration = UPS_address == null || UPS_OID == null || UPS_ActivateRelationship == null
				|| UPS_Community == null || UPS_ActivateReferenceValue == null || UPS_OldRecordExpireTime == null
				|| UPS_MaxUPSActivationTime == null || UPS_MaxUPSActivationConsideDuration == null
				|| UPS_ShutDownSHCommand == null || UPS_ShutDownExternalSys == null;
		if (invalidConfiguration) {
			log.info("UPSMonitor : Missing mandatory. [" + CONST_KEY_UPS_ADDRESS + "],[" + CONST_KEY_UPS_OID + "],["
					+ CONST_KEY_UPS_ACTIVATE_RELATIONSHIP + "], [" + CONST_KEY_UPS_ACTIVATE_RELATIONSHIP + "], ["
					+ CONST_KEY_UPS_ACTIVATE_RELATIONSHIP_REFERENCE_VALUE + "], ["
					+ CONST_KEY_UPS_OLD_RECORD_EXPIRE_TIME + "], [" + CONST_KEY_UPS_MAX_ACTIVATION_TIME + "], ["
					+ CONST_KEY_UPS_ACTIVATION_CONSIDE_DURATION + "], [" + CONST_KEY_SHUT_DOWN_SH_COMMAND + "], ["
					+ CONST_KEY_UPS_SHUTDOWN_EXTERNAL_SYSTEM + "] configuration MUST be provided. SKIP.");
			return false;
		}
		return true;
	}

	private boolean ensureSNMP() {
		if (snmpHelper == null) {
			if (!initSNMP()) {
				log.info("UPSMonitor : SNMP cannot be initialized, Skipping this round.");
				return false;
			}
		}
		return true;
	}

	private boolean updateUPSStatus(String UPSStatus, String statusReferenceValue, String referenceRelationship) {
		try {
			CheckType checkingType = CheckType.getCheckType(referenceRelationship);
			if (checkingType == null) {
				log.warn("UPSMonitor : [" + referenceRelationship + "] cannot be recognized as a checkType. Skip.");
				return false;
			}

			boolean isUPSActivated = checkingType.conditionFulfilled(UPSStatus, statusReferenceValue);
			if (isUPSActivated) {
				log.info("UPSMonitor : The UPS SNMP condition is ACTIVATED.");
				if (currentActivatedInfo == null) {
					// Previously is not Activated
					// Create new Activation record
					currentActivatedInfo = new UPSActivatedRecord(Calendar.getInstance());
					UPSActivationBuffer.add(currentActivatedInfo);
				} else {
					// Previously is already Activated.
					// Update the end time again as this event haven't end.
					currentActivatedInfo.setEndTime(Calendar.getInstance());
				}
			} else {
				log.info("UPSMonitor : The UPS SNMP condition is NOT activated.");
				// Reset current Activated Info
				currentActivatedInfo = null;
			}
			return true;
		} catch (Exception e) {
			log.error("UPSMonitor : Error when analysing the SNMP result.");
			return false;
		}
	}

	private String queryUPSStatus(String UPS_address, String UPS_OID, String UPS_Community) {
		String result = null;
		try {
			result = snmpHelper.get(UPS_address, UPS_OID, UPS_Community);
			log.info("UPSMonitor : SNMP Result is = " + result);
		} catch (Exception e) {
			log.error("UPSMonitor : Error when querying the SNMP status.", e);
			return null;
		}
		return result;
	}

	private boolean cleanBuffer(String UPS_OldRecordExpireTime) {
		try {
			Calendar cutOffTime = Calendar.getInstance();
			cutOffTime.add(Calendar.SECOND, -(Integer.parseInt(UPS_OldRecordExpireTime)));
			cleanBufferOldRecords(cutOffTime);
			return true;
		} catch (Exception e) {
			log.error("UPSMonitor : Error, Failed to clean Buffer Old Activation Records.", e);
			return false;
		}
	}

	private static String getStringProperty(String key) {
		try {
			String value = PropertiesUtil.getApplicationProperties().getProperty(key);
			return value;
		} catch (Exception e) {
			log.error("UPSMonitor : Failed to retrieve \"" + key + "\"", e);
			return null;
		}
	}

	private boolean initSNMP() {
		try {
			snmpHelper = new SNMPHelper_UPS();
			return true;
		} catch (IOException e) {
			log.error("UPSMonitor : Error encoutered when initializing SNMP client.", e);
			releaseSNMP();
			return false;
		}
	}

	private void releaseSNMP() {
		try {
			if (snmpHelper != null) {
				snmpHelper.close();
			}
		} catch (IOException e) {
			log.error("UPSMonitor : SNMP client error when closing.", e);
		} finally {
			snmpHelper = null;
		}
	}

	private void cleanBufferOldRecords(Calendar cutOffTime) {
		log.info("UPSMonitor : Clean Buffer Old Records Cut-off Time is = " + cutOffTime.getTime());
		while (!UPSActivationBuffer.isEmpty() && UPSActivationBuffer.peek().isAfterStart(cutOffTime)) {
			if (UPSActivationBuffer.peek().isBetween(cutOffTime)) {
				UPSActivatedRecord record = UPSActivationBuffer.peek();
				log.info("UPSMonitor : Updating Records Start Time to CutOff Time " + record.toString());
				record.setStartTime(cutOffTime);
			}

			log.info("UPSMonitor : Removed Records After CutOff Time " + UPSActivationBuffer.poll().toString());
		}
	}

	private boolean shouldShutDown(int maxUPSActivationTime, int consideDuration) {
		Calendar cutOffTime = Calendar.getInstance();
		cutOffTime.add(Calendar.SECOND, -consideDuration);
		int totalActivatedTime = 0;
		for (UPSActivatedRecord record : UPSActivationBuffer) {
			if (record.isBeforeEnd(cutOffTime)) {
				if (record.isBefore(cutOffTime)) {
					totalActivatedTime += record.getDuration() / 1000;
				} else {
					totalActivatedTime += (cutOffTime.getTimeInMillis() - record.getEndTime().getTimeInMillis()) / 1000;
				}
			}
		}
		return totalActivatedTime >= maxUPSActivationTime;
	}

	private static boolean shutDownITPTServers(String shutDownCommand) {
		// Create shut Down File for RP147 servers to monitor and shut down.
		try {
			log.info("UPSMonitor : Executing Shut Down command for ITPT signal. Command=[" + shutDownCommand + "]");
			Runtime.getRuntime().exec(shutDownCommand);
			return true;
		} catch (Exception e) {
			log.error("UPSMonitor : Error when creating shut down file for RP147 servers.");
			return false;
		}
	}

	private static boolean shutDownExternalSystems(boolean allowed) {
		if (!allowed) {
			log.info("UPSMonitor : Shutting down external systems is configured to be not allowed.");
			return false;
		}

		// Inform EA.
		try {
			log.info("UPSMonitor : Sending Shut Down signal to EA.");
			CorbaClientEA.OI_EA_Shutdown_Signal(0, (short) 0);
		} catch (Exception e) {
			log.error("UPSMonitor : Error when sending Shut Down Signal to EA.");
			return false;
		}

		// Inform UMH.
		try {
			log.info("UPSMonitor : Sending Shut Down signal to UMH.");
			CorbaClientUMH.OU_Shutdown_UMH();
		} catch (Exception e) {
			log.error("UPSMonitor : Error when sending Shut Down Signal to UMH.");
			return false;
		}
		return true;
	}

	public enum CheckType {
		INTEGER_EQUAL("INTEGER_EQUAL"), INTEGER_NOT_EQUAL("INTEGER_NOT_EQUAL"), INTEGER_SMALLER("INTEGER_SMALLER"),
		INTEGER_SMALLER_EQUAL("INTEGER_SMALLER_EQUAL"), INTEGER_BIGGER("INTEGER_BIGGER"),
		INTEGER_BIGGER_EQUAL("INTEGER_BIGGER_EQUAL"), STRING_EXACT("STRING_EXACT"),
		STRING_EXACT_IGNORE_CASE("STRING_EXACT_IGNORE_CASE"), STRING_START_WITH("STRING_START_WITH"),
		STRING_END_WITH("STRING_END_WITH");
		private String type;

		private CheckType(String typeStr) {
			this.type = typeStr;
		}

		public static CheckType getCheckType(String typeString) {
			for (CheckType type : values()) {
				if (type.type.equalsIgnoreCase(typeString)) {
					return type;
				}
			}
			return null;
		}

		public boolean conditionFulfilled(String checkValue, String checkingReference) {
			switch (this) {
			case INTEGER_EQUAL: {
				int checkValueInt = Integer.parseInt(checkValue);
				int checkingRefInt = Integer.parseInt(checkingReference);
				return checkValueInt == checkingRefInt;
			}
			case INTEGER_NOT_EQUAL: {
				int checkValueInt = Integer.parseInt(checkValue);
				int checkingRefInt = Integer.parseInt(checkingReference);
				return checkValueInt != checkingRefInt;
			}
			case INTEGER_SMALLER: {
				int checkValueInt = Integer.parseInt(checkValue);
				int checkingRefInt = Integer.parseInt(checkingReference);
				return checkValueInt < checkingRefInt;
			}
			case INTEGER_SMALLER_EQUAL: {
				int checkValueInt = Integer.parseInt(checkValue);
				int checkingRefInt = Integer.parseInt(checkingReference);
				return checkValueInt <= checkingRefInt;
			}
			case INTEGER_BIGGER: {
				int checkValueInt = Integer.parseInt(checkValue);
				int checkingRefInt = Integer.parseInt(checkingReference);
				return checkValueInt > checkingRefInt;
			}
			case INTEGER_BIGGER_EQUAL: {
				int checkValueInt = Integer.parseInt(checkValue);
				int checkingRefInt = Integer.parseInt(checkingReference);
				return checkValueInt >= checkingRefInt;
			}
			case STRING_EXACT:
				return checkValue.equals(checkingReference);
			case STRING_EXACT_IGNORE_CASE:
				return checkValue.equalsIgnoreCase(checkingReference);
			case STRING_START_WITH:
				return checkValue.startsWith(checkingReference);
			case STRING_END_WITH:
				return checkValue.endsWith(checkingReference);
			default:
				throw new IllegalStateException("Some of the Type in [CheckType] is not developed properly.");
			}
		}
	}

	public class UPSActivatedRecord implements Comparable<UPSActivatedRecord> {
		private Calendar startTime;
		private Calendar endTime;

		public UPSActivatedRecord(Calendar startTime) {
			this.setStartTime(startTime);
			this.setEndTime(startTime);
		}

		public Calendar getStartTime() {
			return startTime;
		}

		public void setStartTime(Calendar startTime) {
			this.startTime = startTime;
		}

		public Calendar getEndTime() {
			return endTime;
		}

		public void setEndTime(Calendar endTime) {
			if (endTime.after(this.getStartTime())) {
				this.endTime = endTime;
			}
		}

		public long getDuration() {
			return endTime.getTimeInMillis() - startTime.getTimeInMillis();
		}

		public boolean isAfterStart(Calendar compareTime) {
			return compareTime.after(this.getStartTime());
		}

		public boolean isAfter(Calendar compareTime) {
			return compareTime.after(this.getStartTime()) && compareTime.after(this.getEndTime());
		}

		public boolean isBetween(Calendar compareTime) {
			return compareTime.after(this.getStartTime()) && compareTime.before(this.getEndTime());
		}

		public boolean isBeforeEnd(Calendar compareTime) {
			return compareTime.before(this.getEndTime());
		}

		public boolean isBefore(Calendar compareTime) {
			return compareTime.before(this.getEndTime()) && compareTime.before(startTime);
		}

		@Override
		public int compareTo(UPSActivatedRecord o) {
			int startTimeCompare = this.getStartTime().compareTo(o.getStartTime());
			if (startTimeCompare == 0) {
				return this.getEndTime().compareTo(o.getEndTime());
			}
			return startTimeCompare;
		}

		@Override
		public String toString() {
			return "UPSActivatedRecord [startTime=" + startTime.getTime() + ", endTime=" + endTime.getTime() + "]";
		}

	}
}
