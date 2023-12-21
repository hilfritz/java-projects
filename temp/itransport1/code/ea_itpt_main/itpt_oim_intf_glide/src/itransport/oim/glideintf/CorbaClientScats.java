package itransport.oim.glideintf;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NamingContextExtHelper;

import SCATS.SCATSUserPrivilegesDTOHolder;
import SCATS.SCATS_6_CORBA_InterfaceHelper;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: GlideInterface Connects to Scats as a Client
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

public class CorbaClientScats {
	static SCATS.SCATS_6_CORBA_Interface glideImpl;

	private static boolean _ready;
	private static Logger _log = Logger.getLogger(CorbaClientScats.class);

	public CorbaClientScats() {
	}

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean init) {
		_ready = init;
	}

	public static void init() {
		connectToScats();
		if (_ready) {
			// wait for 30 seconds before informing oie, required by RTA
			try {
				Thread.sleep(Configs.getScatsLinkUpToOIE() * 1000);
			} catch (Exception e) {
			}
			informOIE();
		}
	}

	/**
	 * Connecting to Scats
	 */
	public static void connectToScats() {
		try {
			// ---------- Find the Root Naming Context ---------------------------//
			_log.info("GI Resolving Scats Naming Service");
			org.omg.CORBA.Object obj = GlobalVars.getORBForSCATS().resolve_initial_references("NameService");

			org.omg.CosNaming.NamingContextExt ctx = NamingContextExtHelper.narrow(obj);
			_log.info("Resolving ScatsServer Object Reference");
			// -- Resolve the SCATS server object reference in the Name Service --//
			glideImpl = SCATS_6_CORBA_InterfaceHelper.narrow(ctx.resolve_str(Configs.getScatsContextName()));
			_log.info("Obtained a handle on Scats Naming Server ");

			if (validateUser(Configs.getScatsUserId(), Configs.getScatsPassword()) != GlobalVars.FAILED) {
				_ready = true;
			} else {
				_ready = false;
			}
		} catch (Exception e) {
			_log.error("Error in connectToScats", e);
			releaseResources();
		}
	}

	/**
	 * Informs OIEngine once Connection with Scats is established
	 */
	public static void informOIE() {

		int _linkDownDuration = 0;
		// set the status first and then inform the oiengine that the link is up
		GlideInterfaceLinksMonitor.setCurrentLinkStatus(true);
		long downTime = GlideInterfaceLinksMonitor.getLinkDownTime();
		if (downTime > 0) {
			_linkDownDuration = (int) (System.currentTimeMillis() - downTime) / 1000;
		}
		_log.info("Informing OIE: GlideScats LinkUp");
		short result = CorbaClientOIE.GO_GLIDELinkUp(_linkDownDuration);
		if (result == GlobalVars.SUCCESS) {
			_log.info("GlideScats LinkUp Message to OIEngine Success");
		} else {
			_log.error("GlideScats LinkUp Message to OIEngine Failed");
		}
	}

	// Functions to be invoked from OIEngine/InterfaceGUI/Weekly Routine Calls

	public SCATS.SCATS_6_CORBA_Interface getCorbaInterface() {
		return glideImpl;
	}

	public void setCorbaInterface(SCATS.SCATS_6_CORBA_Interface intf) {
		glideImpl = intf;
	}

	public static short validateUser(short userId, String password) {
		try {
			SCATSUserPrivilegesDTOHolder h = new SCATSUserPrivilegesDTOHolder();
			short result = glideImpl.validateUser(userId, password, h);

			_log.info("Glide returned result for validateUser: " + result);
			if (result >= 0 && result <= 7) {
				result = GlobalVars.SUCCESS;
			} else {
				result = GlobalVars.FAILED;
			}
			return result;
		} catch (org.omg.CORBA.TIMEOUT out) {
			// if license validation timeout, then reinitialise
			_log.error("validateUser():RequestTimeOut..." + out.toString());
			releaseResources();
			return GlobalVars.FAILED;
		} catch (Exception e) {
			_log.error("validateUser():Exception...", e);
			releaseResources();
			return GlobalVars.FAILED;
		}
	}

	public static short setCycleTimeLock(int siteId, short cycleTime, short lockTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("setCycleTimeLock", "siteId:" + siteId + "cycleTime:" + cycleTime + "lockTime:" + lockTime);
		short _result = -1;
		try {
			_result = glideImpl.setCycleTimeLock(siteId, cycleTime, lockTime);
			printSuccess("setCycleTimeLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setCycleTimeLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearCycleTimeLock(int siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearCycleTimeLock", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearCycleTimeLock(siteId);
			printSuccess("clearCycleTimeLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearCycleTimeLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short setSplitPlanLock(int siteId, short splitPlan, short lockTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("setSplitPlanLock", "SiteId: " + siteId + " splitPlan:" + splitPlan + " lockTime:" + lockTime);
		short _result = -1;
		try {
			_result = glideImpl.setSplitPlanLock(siteId, splitPlan, lockTime);
			printSuccess("setSplitPlanLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setSplitPlanLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearSplitPlanLock(int siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearSplitPlanLock", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearSplitPlanLock(siteId);
			printSuccess("clearSplitPlanLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearSplitPlanLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short setLinkPlanLock(int siteId, short linkPlan, short offset, short lockTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("setLinkPlanLock",
				"SiteId:" + siteId + " linkPlan:" + linkPlan + " offset:" + offset + " lockTime:" + lockTime);
		short _result = -1;
		try {
			_result = glideImpl.setLinkPlanLock(siteId, linkPlan, offset, lockTime);
			printSuccess("setLinkPlanLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setLinkPlanLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearLinkPlanLock(int siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearLinkPlanLock", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearLinkPlanLock(siteId);
			printSuccess("clearLinkPlanLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearLinkPlanLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short setMarriageDivorceLock(int siteId, short select, short lockTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("setMarriageDivorceLock", "SiteId: " + siteId + " select:" + select + " lockTime:" + lockTime);
		short _result = -1;
		try {
			_result = glideImpl.setMarriageDivorceLock(siteId, select, lockTime);
			printSuccess("setMarriageDivorceLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setMarriageDivorceLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearMarriageDivorceLock(int siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearMarriageDivorceLock", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearMarriageDivorceLock(siteId);
			printSuccess("OG_clearMarriageDivorceLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearMarriageDivorceLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short setActivePhaseSplitLock(int siteId, char phaseId, short splitChange, short changeType,
			short lockTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		short phaseState = 0;
		short adjustMethod = 0;
		printInvoke("setActivePhaseSplitLock",
				"SiteId:" + siteId + " phaseId:" + phaseId + " splitChange:" + splitChange + " changeType: "
						+ changeType + " lockTime:" + lockTime + " phaseState:" + phaseState + " adjustMethod:"
						+ adjustMethod);
		short _result = -1;
		try {
			_result = glideImpl.setActivePhaseSplitLock(siteId, phaseId, splitChange, changeType, lockTime, phaseState,
					adjustMethod);
			printSuccess("setActivePhaseSplitLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setActivePhaseSplitLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearActivePhaseSplitLock(int siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearActivePhaseSplitLock", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearActivePhaseSplitLock(siteId);
			printSuccess("clearActivePhaseSplitLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearActivePhaseSplitLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short setOffsetPlanLock(int siteId, short offsetPlan, short lockTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("setOffsetPlanLock", "SiteId: " + siteId + " offsetPlan:" + offsetPlan + " lockTime:" + lockTime);
		short _result = -1;
		try {
			_result = glideImpl.setOffsetPlanLock(siteId, offsetPlan, lockTime);
			printSuccess("setOffsetPlanLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setOffsetPlanLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearOffsetPlanLock(int siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearOffsetPlanLock", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearOffsetPlanLock(siteId);
			printSuccess("clearOffsetPlanLock", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearOffsetPlanLock():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short sendTextMsgToEventLog(short flags, short alarmId, short extAlarmId, String text) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("sendTextMsgToEventLog",
				"Flags: " + flags + ", AlarmId: " + alarmId + ", ExtAlarmId: " + extAlarmId + ", Text: " + text);

		short _result = -1;
		try {
			_result = glideImpl.sendTextMsgToEventLog(flags, alarmId, extAlarmId, text);
			printSuccess("sendTextMsgToEventLog", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("sendTextMsgToEventLog():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getRegionList(SCATS.StringSeqHolder regionNames) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getRegionList");
		short _result = -1;
		try {
			_result = glideImpl.getRegionList(regionNames);
			printSuccess("getRegionList", _result, "regionNames.length: " + regionNames.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getRegionList():TimeOut.." + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getRegionDetails(String regionName, org.omg.CORBA.ShortHolder regionNo,
			org.omg.CORBA.ShortHolder scatsVersion, org.omg.CORBA.ShortHolder licenseOptions,
			org.omg.CORBA.StringHolder ipAddress, org.omg.CORBA.IntHolder ipPort,
			SCATS.SiteSSStructSeqHolder regionSites) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getRegionDetails", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getRegionDetails(regionName, regionNo, scatsVersion, licenseOptions, ipAddress, ipPort,
					regionSites);
			printSuccess("getRegionDetails", _result,
					"regionNo: " + regionNo.value + " scatsVersion: " + scatsVersion.value + " licenseOptions: "
							+ licenseOptions.value + " ipAddress: " + ipAddress.value + " ipPort: " + ipPort.value
							+ " regionSites.length: " + regionSites.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getRegionDetails():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getRegionActionLists(String regionName, SCATS.WordSeqHolder actionListNos) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getRegionActionLists", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getRegionActionLists(regionName, actionListNos);
			printSuccess("getRegionActionLists", _result, "actionListNos.length: " + actionListNos.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getRegionActionLists():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getActionList(String regionName, short actionListNo, SCATS.StringSeqHolder commands) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getActionList", "RegionName: " + regionName + ", ActionListNo: " + actionListNo);
		short _result = -1;
		try {
			_result = glideImpl.getActionList(regionName, actionListNo, commands);
			printSuccess("getActionList", _result, "commands: " + commands.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getActionList():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short setActionList(String regionName, short actionListNo, short newFlag, String[] commands) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("setActionList", "RegionName: " + regionName + ", ActionListNo: " + actionListNo + ", NewFlag: "
				+ newFlag + ", Commands: " + commands.toString());
		short _result = -1;
		try {
			_result = glideImpl.setActionList(regionName, actionListNo, newFlag, commands);
			printSuccess("setActionList", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("setActionList():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short implementActionList(String regionName, short actionListNo) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("implementActionList", "RegionName:" + regionName + " ActionListNo: " + actionListNo);
		short _result = -1;
		try {
			_result = glideImpl.implementActionList(regionName, actionListNo);
			printSuccess("implementActionList", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("implementActionList():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short deleteActionList(String regionName, short actionListNo) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("deleteActionList", "RegionName: " + regionName + ", ActionListNo: " + actionListNo);
		short _result = -1;
		try {
			_result = glideImpl.deleteActionList(regionName, actionListNo);
			printSuccess("deleteActionList", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("deleteActionList():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short scheduleActionList(String regionName, short actionListNo, int triggerTime, byte dayMask) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("scheduleActionList", "RegionName: " + regionName + ",ActionListNo:" + actionListNo
				+ ",TriggerTime:" + triggerTime + ", DayMask:" + dayMask);
		short _result = -1;
		try {
			_result = glideImpl.scheduleActionList(regionName, actionListNo, triggerTime, dayMask);
			printSuccess("scheduleActionList", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("scheduleActionList():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short requestGreenWindow(SCATS.GreenWindowReqStruct[] requests) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("requestGreenWindow", "requests.length: " + requests.length);
		short _result = -1;
		try {
			_result = glideImpl.requestGreenWindow(requests);
			printSuccess("requestGreenWindow", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("requestGreenWindow():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short requestSiteDwell(short siteId, short preferredPhase, short altPhaseMask, short dwellTime) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("requestSiteDwell", "SiteId: " + siteId + ", PrefPhase:" + preferredPhase + ", AltPhaseMask: "
				+ altPhaseMask + ", DwellTime: " + dwellTime);
		short _result = -1;
		try {
			_result = glideImpl.requestSiteDwell(siteId, preferredPhase, altPhaseMask, dwellTime);
			printSuccess("requestSiteDwell", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("requestSiteDwell():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearSiteDwell(short siteId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearSiteDwell", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.clearSiteDwell(siteId);
			printSuccess("clearSiteDwell", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearSiteDwell():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getAlarms(SCATS.AlarmMgrAlarmStructSeqHolder alarms) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getAlarms");
		short _result = -1;
		try {
			_result = glideImpl.getAlarms(alarms);
			printSuccess("getAlarms", _result, "alarms.length: " + alarms.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getAlarms():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getAlarmAreaNames(org.omg.CORBA.StringHolder names) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getAlarmAreaNames");
		short _result = -1;
		try {
			_result = glideImpl.getAlarmAreaNames(names);
			printSuccess("getAlarmAreaNames", _result, "names: " + names.value);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getAlarmAreaNames():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short ackAlarm(int alarmId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("ackAlarm", "AlarmId: " + alarmId);
		short _result = -1;
		try {
			_result = glideImpl.ackAlarm(alarmId);
			printSuccess("ackAlarm", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("ackAlarm():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short hideAlarm(int alarmId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("hideAlarm", "AlarmId: " + alarmId);
		short _result = -1;
		try {
			_result = glideImpl.hideAlarm(alarmId);
			printSuccess("hideAlarm", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("hideAlarm():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short unhideAlarm(int alarmId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("unhideAlarm", "AlarmId: " + alarmId);
		short _result = -1;
		try {
			_result = glideImpl.unhideAlarm(alarmId);
			printSuccess("unhideAlarm", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("unhideAlarm():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short clearAlarm(int alarmId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("clearAlarm", "AlarmId: " + alarmId);
		short _result = -1;
		try {
			_result = glideImpl.clearAlarm(alarmId);
			printSuccess("clearAlarm", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("clearAlarm():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short deleteAlarm(int alarmId) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("deleteAlarm", "AlarmId: " + alarmId);
		short _result = -1;
		try {
			_result = glideImpl.deleteAlarm(alarmId);
			printSuccess("deleteAlarm", _result);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("deleteAlarm():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSACongestionIndex(String regionName, SCATS.SACongestionStructSeqHolder values) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSACongestionIndex", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getSACongestionIndex(regionName, values);
			printSuccess("getSACongestionIndex", _result, "values.length: " + values.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSACongestionIndex():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getStrategicMonitorData(String regionName, short ssNo, SCATS.SMStructHolder sm) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getStrategicMonitorData", "RegionName: " + regionName + " ssNo: " + ssNo);
		short _result = -1;
		try {
			_result = glideImpl.getStrategicMonitorData(regionName, ssNo, sm);
			printSuccess("getStrategicMonitorData", _result, "sm: " + sm.value.toString().replace("\n", ""));
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getStrategicMonitorData():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteFullStatus(int[] siteIds, SCATS.SiteFullStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteFullStatus", "SiteIds: " + siteIds.toString());
		short _result = -1;
		try {
			_result = glideImpl.getSiteFullStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSiteFullStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteFullStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteSummaryStatus(int[] siteIds, SCATS.SiteSummaryStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteSummaryStatus", "SiteIds: " + siteIds.toString());
		short _result = -1;
		try {
			_result = glideImpl.getSiteSummaryStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSiteSummaryStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteSummaryStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}

		return _result;
	}

	public static short getSiteAlarmStatus(int[] siteIds, SCATS.SiteAlarmStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteAlarmStatus", "SiteIds: " + siteIds.toString());
		short _result = -1;
		try {
			_result = glideImpl.getSiteAlarmStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSiteAlarmStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteAlarmStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSitePhaseStatus(int[] siteIds, SCATS.SitePhaseStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSitePhaseStatus", "SiteIds: " + siteIds.toString());
		short _result = -1;
		try {
			_result = glideImpl.getSitePhaseStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSitePhaseStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSitePhaseStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSitePlanStatus(int[] siteIds, SCATS.SitePlanStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSitePlanStatus");
		short _result = -1;
		try {
			_result = glideImpl.getSitePlanStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSitePlanStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSitePlanStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteFlagsStatus(int[] siteIds, SCATS.SiteFlagsStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteFlagsStatus", "SiteIds: " + siteIds.toString());
		short _result = -1;
		try {
			_result = glideImpl.getSiteFlagsStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSiteFlagsStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteFlagsStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteSignalGroupStatus(int[] siteIds, SCATS.SiteSignalGroupStatusStructSeqHolder siteStatus,
			SCATS.SiteIdentifierSeqHolder missingSiteIds) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteSignalGroupStatus", "SiteIds: " + siteIds.toString());
		short _result = -1;
		try {
			_result = glideImpl.getSiteSignalGroupStatus(siteIds, siteStatus, missingSiteIds);
			printSuccess("getSiteSignalGroupStatus", _result, "siteStatus.length: " + siteStatus.value.length
					+ " missingSiteIds: " + missingSiteIds.value.toString());
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteSignalGroupStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteCycleTimeStatus(int siteId, org.omg.CORBA.ShortHolder nomCl,
			org.omg.CORBA.ShortHolder reqCl) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteCycleTimeStatus", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteCycleTimeStatus(siteId, nomCl, reqCl);
			printSuccess("getSiteCycleTimeStatus", _result, "nomCl: " + nomCl.value + " reqCl: " + reqCl.value);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteCycleTimeStatus():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutLocation(short siteId, SCATS.SiteLayoutLocationStructHolder location) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutLocation", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutLocation(siteId, location);
			printSuccess("getSiteLayoutLocation", _result, "location: " + location.value.toString().replace("\n", ""));
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutLocation():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutCoordinates(int siteId, SCATS.SiteLayoutCoordinatesStructHolder coordinates) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutCoordinates", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutCoordinates(siteId, coordinates);
			printSuccess("getSiteLayoutCoordinates", _result,
					"coordinates: " + coordinates.value.toString().replace("\n", ""));
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutCoordinates():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutArms(int siteId, SCATS.SiteLayoutArmStructSeqHolder arms) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutArms", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutArms(siteId, arms);
			printSuccess("getSiteLayoutArms", _result, "arms.length: " + arms.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutArms():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutSignalGroups(int siteId, SCATS.SiteLayoutSigGrpStructSeqHolder sigGrps) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutSignalGroups", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutSignalGroups(siteId, sigGrps);
			printSuccess("getSiteLayoutSignalGroups", _result, "sigGrps.length: " + sigGrps.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutSignalGroups():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutPhases(int siteId, SCATS.SiteLayoutPhaseStructSeqHolder phases) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutPhases", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutPhases(siteId, phases);
			printSuccess("getSiteLayoutPhases", _result, "phases.length: " + phases.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutPhases():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutStreets(int siteId, SCATS.SiteLayoutStreetStructSeqHolder streets) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutStreets", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutStreets(siteId, streets);
			printSuccess("getSiteLayoutStreets", _result, "streets.length: " + streets.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutStreets():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteLayoutDetector(int siteId, SCATS.SiteLayoutDetectorStructSeqHolder detectors) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteLayoutDetector", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteLayoutDetector(siteId, detectors);
			printSuccess("getSiteLayoutDetector", _result, "detectors.length: " + detectors.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteLayoutDetector():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short readScatsEventLogFile(String dateStr, int offset, short length, SCATS.OctetSeqHolder data,
			org.omg.CORBA.IntHolder osErrorCode) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("readScatsEventLogFile", " Date: " + dateStr + ", Offset: " + offset + ", Length: " + length);
		short _result = -1;
		try {
			_result = glideImpl.readScatsEventLogFile(dateStr, offset, length, data, osErrorCode);
			printSuccess("readScatsEventLogFile", _result,
					"data.length: " + data.value.length + " osErrorCode: " + osErrorCode.value);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("readScatsEventLogFile():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short readScatsHistoryFile(String regionName, String dateStr, int offset, short length,
			SCATS.OctetSeqHolder data, org.omg.CORBA.IntHolder osErrorCode) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("readScatsHistoryFile",
				"RegionName: " + regionName + ", Date: " + dateStr + ", Offset: " + offset + ", Length: " + length);
		short _result = -1;
		try {
			_result = glideImpl.readScatsHistoryFile(regionName, dateStr, offset, length, data, osErrorCode);
			printSuccess("readScatsHistoryFile", _result,
					"data.length: " + data.value.length + " osErrorCode: " + osErrorCode.value);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("readScatsHistoryFile():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short readScatsSMFile(String regionName, String dateStr, int offset, short length,
			SCATS.OctetSeqHolder data, org.omg.CORBA.IntHolder osErrorCode) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("readScatsSMFile",
				"RegionName: " + regionName + ", Date: " + dateStr + ", Offset: " + offset + ", Length: " + length);
		short _result = -1;
		try {
			_result = glideImpl.readScatsSMFile(regionName, dateStr, offset, length, data, osErrorCode);
			printSuccess("readScatsSMFile", _result,
					"data.length: " + data.value.length + " osErrorCode: " + osErrorCode.value);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("readScatsSMFile():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short readScatsVSFile(String regionName, String dateStr, int offset, short length,
			SCATS.OctetSeqHolder data, org.omg.CORBA.IntHolder osErrorCode) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("readScatsVSFile",
				"RegionName: " + regionName + ", Date: " + dateStr + ", Offset: " + offset + ", Length: " + length);
		short _result = -1;
		try {
			_result = glideImpl.readScatsVSFile(regionName, dateStr, offset, length, data, osErrorCode);
			printSuccess("readScatsVSFile", _result,
					"data.length: " + data.value.length + " osErrorCode: " + osErrorCode.value);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("readScatsVSFile():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteSplitPlans(int siteId, SCATS.SiteSplitPlanStructHolder plan) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteSplitPlans", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteSplitPlans(siteId, plan);
			printSuccess("getSiteSplitPlans", _result, "plan: " + plan.value.toString().replace("\n", ""));
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteSplitPlans():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSSLinkPlans(String regionName, short ssNo, SCATS.LinkPlanStructSeqHolder plans) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSSLinkPlans", "RegionName: " + regionName + " ssNo: " + ssNo);
		short _result = -1;
		try {
			_result = glideImpl.getSSLinkPlans(regionName, ssNo, plans);
			printSuccess("getSSLinkPlans", _result, "plans.length: " + plans.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSSLinkPlans():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSSOffsetPlans(String regionName, short ssNo, SCATS.SSOffsetPlanStructSeqHolder plans) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSSOffsetPlans", "RegionName: " + regionName + " ssNo: " + ssNo);
		short _result = -1;
		try {
			_result = glideImpl.getSSOffsetPlans(regionName, ssNo, plans);
			printSuccess("getSSOffsetPlans", _result, "plans.length: " + plans.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSSOffsetPlans():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSSCyclePlans(String regionName, short ssNo, SCATS.SSCyclePlanStructHolder plans) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSSCyclePlans", "RegionName: " + regionName + " ssNo: " + ssNo);
		short _result = -1;
		try {
			_result = glideImpl.getSSCyclePlans(regionName, ssNo, plans);
			printSuccess("getSSCyclePlans", _result, "plans: " + plans.value.toString().replace("\n", ""));
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSSCyclePlans():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteOffsetPlans(int siteId, SCATS.SiteOffsetPlanStructSeqHolder plans) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteOffsetPlans", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteOffsetPlans(siteId, plans);
			printSuccess("getSiteOffsetPlans", _result, "plans.length: " + plans.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteOffsetPlans():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getRegionSIs(String regionName, SCATS.SIDetStructSeqHolder siDefs) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getRegionSIs", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getRegionSIs(regionName, siDefs);
			printSuccess("getRegionSIs", _result, "siDefs.length: " + siDefs.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getRegionSIs():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getRegionSAs(String regionName, SCATS.SASIStructSeqHolder saDefs) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getRegionSAs", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getRegionSAs(regionName, saDefs);
			printSuccess("getRegionSAs", _result, "saDefs.length: " + saDefs.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getRegionSAs():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getRegionLKs(String regionName, SCATS.LKSIStructSeqHolder lkDefs) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getRegionLKs", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getRegionLKs(regionName, lkDefs);
			printSuccess("getRegionLKs", _result, "lkDefs.length: " + lkDefs.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getRegionLKs():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getUnusualCongestion(String regionName, SCATS.UCDStructSeqHolder ucdData) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getUnusualCongestion", "RegionName: " + regionName);
		short _result = -1;
		try {
			_result = glideImpl.getUnusualCongestion(regionName, ucdData);
			printSuccess("getUnusualCongestion", _result, "ucdData.length: " + ucdData.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getUnusualCongestion():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteInventoryData(int siteId, SCATS.SiteInventStructHolder data) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteInventoryData", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteInventoryData(siteId, data);
			printSuccess("getSiteInventoryData", _result, "data: " + data.value.toString().replace("\n", ""));
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteInventoryData():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;
	}

	public static short getSiteInterGreenTime(int siteId, SCATS.InterGreenPhaseStructSeqHolder siteStatus) {
		if (!_ready) {
			_log.warn("GlideScats Connection not Ready...");
			return GlobalVars.FAILED;
		}

		printInvoke("getSiteInterGreenTime", "SiteId: " + siteId);
		short _result = -1;
		try {
			_result = glideImpl.getSiteInterGreenTime(siteId, siteStatus);
			printSuccess("getSiteInterGreenTime", _result, "siteStatus.length: " + siteStatus.value.length);
		} catch (org.omg.CORBA.TIMEOUT out) {
			_log.warn("getSiteInterGreenTime():RequestTimeOut: " + out.toString());
			return GlobalVars.FAILED;
		} catch (Exception e) {
			handleException(e);
			return GlobalVars.FAILED;
		}
		return _result;

	}

	/**
	 * Handles if any of the function call is failed
	 * 
	 * @param e
	 */
	private static void handleException(Exception e) {
		// set the status of the link first and link down time
		_log.error("Exception in Invoking Function: ", e);
		GlideInterfaceLinksMonitor.setLinkDownTime(System.currentTimeMillis());
		GlideInterfaceLinksMonitor.setCurrentLinkStatus(false);
		CorbaClientOIE.GO_GLIDELinkDown();
		releaseResources();
	}

	/**
	 * Releases All Resources Hold
	 */
	private static void releaseResources() {
		_ready = false;
	}

	private static void printSuccess(String function, int result) {
		GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
		_log.info("Scats Send Reply To GI For " + function + ": " + result);
	}

	private static void printSuccess(String function, int result, String msg) {
		GlideInterfaceLinksMonitor.setLatestMessageTime(System.currentTimeMillis());
		_log.info("Scats Send Reply To GI For " + function + ": " + result + " " + msg);
	}

	private static void printInvoke(String fun, String par) {
		_log.info("GI Invoked " + fun + " on Scats with " + par);
	}

	private static void printInvoke(String fun) {
		_log.info("GI Invoked " + fun + " on Scats");
	}

}
