package itransport.oim.oie.corba.client;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CORBA.StringHolder;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.SMStructSeqHolder;
import itransport.oim.glideintf.corba.OIE_GLIDE;
import itransport.oim.glideintf.corba.OIE_GLIDEHelper;
import itransport.oim.oie.db.ope.DB_Site_Plan_Status;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of oie_glide interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class CorbaClientGLIDE {
	private static OIE_GLIDE _intf = null;
	private static boolean _ready = false; // will be set to false if any
											// function call failed

	private static Logger log = Logger.getLogger(CorbaClientGLIDE.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {
		String fullname = null;
		try {
			fullname = Configs.getProjectContextName() + "/" + Configs.getGLIDEContextName() + "/"
					+ Configs.getOI_GLIDEInterfaceName();
			log.info("Init CorbaClientGLIDE, fullname=" + fullname);

			NamingContextExt context = GlobalVars.getNamingContext();
			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OIE_GLIDEHelper.narrow(obj);
			_intf.OG_Ping();
			_ready = true; // if init success
			log.info("Init CorbaClientGLIDE success:" + fullname);
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(System_ID.GLIDE_INTERFACE, "CorbaClientGLIDE Init Failed, Try Again");
		}
		return _ready;
	}

	public static short OG_setCycleTimeLock(int site_id, short cycleTime, short lockTime) {
		log.info("CorbaClientGLIDE.OG_setCycleTimeLock() Start, Site ID=" + site_id + ", cycleTime=" + cycleTime
				+ ", lockTime=" + lockTime);
		if (!_ready) {
			log.warn("OG_setCycleTimeLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			short ret = _intf.OG_setCycleTimeLock((short) site_id, cycleTime, lockTime);
			log.info("CorbaClientGLIDE.OG_setCycleTimeLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_clearCycleTimeLock(int site_id) {
		log.info("CorbaClientGLIDE.OG_clearCycleTimeLock() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_clearCycleTimeLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			short ret = _intf.OG_clearCycleTimeLock((short) site_id);
			log.info("CorbaClientGLIDE.OG_clearCycleTimeLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_setSplitPlanLock(int site_id, short splitPlan, short lockTime) {
		log.info("CorbaClientGLIDE.OG_setSplitPlanLock() Start, Site ID=" + site_id + ", splitPlan=" + splitPlan
				+ ", lockTime=" + lockTime);
		if (!_ready) {
			log.warn("OG_setSplitPlanLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_setSplitPlanLock((short) site_id, splitPlan, lockTime);
			log.info("CorbaClientGLIDE.OG_setSplitPlanLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_clearSplitPlanLock(int site_id) {
		log.info("CorbaClientGLIDE.OG_clearSplitPlanLock() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_clearSplitPlanLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_clearSplitPlanLock((short) site_id);
			log.info("CorbaClientGLIDE.OG_clearSplitPlanLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_setLinkPlanLock(int site_id, short linkPlan, short offset, short lockTime) {
		log.info("CorbaClientGLIDE.OG_setLinkPlanLock() Start, Site ID=" + site_id + ", linkPlan=" + linkPlan
				+ ", offset=" + offset + ", lockTime" + lockTime);
		if (!_ready) {
			log.warn("OG_setLinkPlanLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_setLinkPlanLock((short) site_id, linkPlan, offset, lockTime);
			log.info("CorbaClientGLIDE.OG_setLinkPlanLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_clearLinkPlanLock(int site_id) {
		log.info("CorbaClientGLIDE.OG_clearLinkPlanLock() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_clearLinkPlanLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_clearLinkPlanLock((short) site_id);
			log.info("CorbaClientGLIDE.OG_clearLinkPlanLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_setMarriageDivorceLock(int site_id, short select, short lockTime) {
		log.info("CorbaClientGLIDE.OG_setMarriageDivorceLock() Start, Site ID=" + site_id + ", select=" + select
				+ ", lockTime=" + lockTime);
		if (!_ready) {
			log.warn("OG_setMarriageDivorceLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_setMarriageDivorceLock((short) site_id, select, lockTime);
			log.info("CorbaClientGLIDE.OG_setMarriageDivorceLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_clearMarriageDivorceLock(int site_id) {
		log.info("CorbaClientGLIDE.OG_clearMarriageDivorceLock() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_clearMarriageDivorceLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_clearMarriageDivorceLock((short) site_id);
			log.info("CorbaClientGLIDE.OG_clearMarriageDivorceLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_setActivePhaseSplitLock(int site_id, char phaseId, short splitChange, short changeType,
			short lockTime) {
		log.info("CorbaClientGLIDE.OG_setActivePhaseSplitLock() Start, Site ID=" + site_id + ", splitChange="
				+ splitChange + ", changeType=" + changeType + ", lockTime" + lockTime);
		short ret = 0;

		if (!_ready) {
			log.warn("OG_setActivePhaseSplitLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			// check split plan no. in SITE_PLAN_STATUS. if 0, no event will be
			// sent back to Update DB. Need to make explict call to get phase
			// time
			// for site and update to DB after call to GLIDE to set
			// ActivePhaseSplit.

			boolean isSPZero = DB_Site_Plan_Status.isSplitPlanZero(site_id);
			ret = _intf.OG_setActivePhaseSplitLock((short) site_id, phaseId, splitChange, changeType, lockTime);
			log.info("CorbaClientGLIDE.OG_setActivePhaseSplitLock() End, ret=" + ret);
			if (isSPZero) {
				// log.info("OG_setActivePhaseSplitLock(), Need To Update DB");
				if (ret == GlobalVars.RETURN_SUCCESS) {
					// get phase time for site and update to DB.
					itransport.StringListHolder phase_ids = new itransport.StringListHolder();
					itransport.LongListHolder phase_times = new itransport.LongListHolder();

					// get phase times and phase times of a site id then update
					// to database
					log.info("CorbaClientGLIDE.OG_setActivePhaseSplitLock(), To Call OG_getSitePhaseTime()");
					int ret2 = OG_getSitePhaseTime((short) site_id, phase_ids, phase_times);
					log.info("CorbaClientGLIDE.OG_setActivePhaseSplitLock(), ret=" + ret2);

					if (GlobalVars.RETURN_SUCCESS == ret2) {
						DB_Site_Plan_Status.updatePhaseTime(site_id, phase_ids.value, phase_times.value);
					} else {
						log.warn("OG_setActivePhaseSplitLock(), Call OG_getSitePhaseTime() Failed, ret=" + ret);
					}
				} else {
					log.warn("OG_setActivePhaseSplitLock(), Call OG_setActivePhaseSplitLock() Failed, ret=" + ret);
				}
			}
			// else
			// log.info("OG_setActivePhaseSplitLock(), Do Not Need To Update DB");
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
		return ret;
	}

	public static short OG_clearActivePhaseSplitLock(int site_id) {
		log.info("CorbaClientGLIDE.OG_clearActivePhaseSplitLock() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_clearActivePhaseSplitLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_clearActivePhaseSplitLock((short) site_id);
			log.info("CorbaClientGLIDE.OG_clearActivePhaseSplitLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_setOffsetPlanLock(int site_id, short offsetPlan, short lockTime) {
		log.info("CorbaClientGLIDE.OG_setOffsetPlanLock() Start, Site ID=" + site_id + ", offsetPlan=" + offsetPlan
				+ ", lockTime=" + lockTime);
		if (!_ready) {
			log.warn("OG_setOffsetPlanLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_setOffsetPlanLock((short) site_id, offsetPlan, lockTime);
			log.info("CorbaClientGLIDE.OG_setOffsetPlanLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_clearOffsetPlanLock(int site_id) {
		log.info("CorbaClientGLIDE.OG_clearOffsetPlanLock() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_clearOffsetPlanLock(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_clearOffsetPlanLock((short) site_id);
			log.info("CorbaClientGLIDE.OG_clearOffsetPlanLock() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_implementActionList(java.lang.String regionName, short actionListNo) {
		log.info("CorbaClientGLIDE.OG_implementActionList() Start, regionName=" + regionName + ", actionListNo="
				+ actionListNo);
		if (!_ready) {
			log.warn("OG_implementActionList(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_implementActionList(regionName, actionListNo);
			log.info("CorbaClientGLIDE.OG_implementActionList() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_requestGreenWindow(itransport.GreenWindowReqStruct[] requests) {
		log.info("CorbaClientGLIDE.OG_requestGreenWindow() Start, requests.length=" + requests.length);
		if (!_ready) {
			log.warn("OG_requestGreenWindow(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_requestGreenWindow(requests);
			log.info("CorbaClientGLIDE.OG_requestGreenWindow() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getAlarms(itransport.Tech_Alarm_GLIDE_SeqHolder alarms) {
		log.info("CorbaClientGLIDE.OG_getAlarms() Start");
		if (!_ready) {
			log.warn("OG_getAlarms(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getAlarms(alarms);
			log.info("CorbaClientGLIDE.OG_getAlarms() End, ret=" + ret + ", alarms.length=" + alarms.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_ackAlarm(int alarmId) {
		log.info("CorbaClientGLIDE.OG_ackAlarm() Start, alarmId=" + alarmId);
		if (!_ready) {
			log.warn("OG_ackAlarm(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_ackAlarm(alarmId);
			log.info("CorbaClientGLIDE.OG_ackAlarm() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_clearAlarm(int alarmId) {
		log.info("CorbaClientGLIDE.OG_clearAlarm() Start, alarmId=" + alarmId);
		if (!_ready) {
			log.warn("OG_clearAlarm(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_clearAlarm(alarmId);
			log.info("CorbaClientGLIDE.OG_clearAlarm() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_deleteAlarm(int alarmId) {
		log.info("CorbaClientGLIDE.OG_deleteAlarm() Start, alarmId=" + alarmId);
		if (!_ready) {
			log.warn("OG_deleteAlarm(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_deleteAlarm(alarmId);
			log.info("CorbaClientGLIDE.OG_deleteAlarm() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSiteFullStatus(int site_id, itransport.SiteFullStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSiteFullStatus() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_getSiteFullStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSiteFullStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSiteFullStatus() End, ret=" + ret + ", siteStatus=" + siteStatus.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSiteSummaryStatus(int site_id, itransport.SiteSummaryStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSiteSummaryStatus() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_getSiteSummaryStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			short ret = _intf.OG_getSiteSummaryStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSiteSummaryStatus() End, ret=" + ret + ", siteStatus=" + siteStatus.value);
			return ret;
		} catch (Exception e) {

			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSiteAlarmStatus(int site_id, itransport.SiteAlarmStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSiteAlarmStatus() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_getSiteAlarmStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSiteAlarmStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSiteAlarmStatus() End, ret=" + ret + ", siteStatus=" + siteStatus.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSitePhaseStatus(int site_id, itransport.SitePhaseStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSitePhaseStatus() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_getSitePhaseStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSitePhaseStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSitePhaseStatus() End, ret=" + ret + ", phaseData="
					+ siteStatus.value.phaseData + ", phaseTimes=" + siteStatus.value.phaseTimes + ", phaseSts="
					+ siteStatus.value.phaseSts);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSitePlanStatus(int site_id, itransport.SitePlanStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSitePlanStatus() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_getSitePlanStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSitePlanStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSitePlanStatus() End, ret=" + ret + ", planNos=" + siteStatus.value.planNos
					+ ", specialFacilities=" + siteStatus.value.specialFacilities + ", locks="
					+ siteStatus.value.locks);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getAllSitePlanStatus(int[] siteIDs, itransport.SitePlanStatusStructSeqHolder siteStatus,
			itransport.LongSeqHolder missed_siteIDs) {
		log.info("CorbaClientGLIDE.OG_getAllSitePlanStatus() Start, siteIDs.length=" + siteIDs.length);
		if (!_ready) {
			log.warn("OG_getAllSitePlanStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getAllSitePlanStatus(siteIDs, siteStatus, missed_siteIDs);
			log.info("CorbaClientGLIDE.OG_getAllSitePlanStatus() End, ret=" + ret + ", siteStatus.length="
					+ siteStatus.value.length + ", missed_siteIDs.length=" + missed_siteIDs.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSiteFlagsStatus(int site_id, itransport.SiteFlagsStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSiteFlagsStatus() Start, Site ID" + site_id);
		if (!_ready) {
			log.warn("OG_getSiteFlagsStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSiteFlagsStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSiteFlagsStatus() End, ret=" + ret + ", xsfFlags="
					+ siteStatus.value.xsfFlags + ", mssFlags=" + siteStatus.value.mssFlags + ", rsfFlags="
					+ siteStatus.value.rsfFlags + ", zFlags=" + siteStatus.value.zFlags);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSiteSignalGroupStatus(int site_id,
			itransport.SiteSignalGroupStatusStructHolder siteStatus) {
		log.info("CorbaClientGLIDE.OG_getSiteSignalGroupStatus() Start, Site ID" + site_id);
		if (!_ready) {
			log.warn("OG_getSiteSignalGroupStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSiteSignalGroupStatus((short) site_id, siteStatus);
			log.info("CorbaClientGLIDE.OG_getSiteSignalGroupStatus() End, ret=" + ret + ", signalGroupData="
					+ siteStatus.value.signalGroupData + ", phaseDemands=" + siteStatus.value.phaseDemands);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSiteCycleTimeStatus(int site_id, org.omg.CORBA.ShortHolder nomCl,
			org.omg.CORBA.ShortHolder reqCl) {
		log.info("CorbaClientGLIDE.OG_getSiteCycleTimeStatus() Start, Site ID" + site_id);
		if (!_ready) {
			log.warn("OG_getSiteCycleTimeStatus(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getSiteCycleTimeStatus((short) site_id, nomCl, reqCl);
			log.info("CorbaClientGLIDE.OG_getSiteCycleTimeStatus() End, ret=" + ret + ", nomCl=" + nomCl.value
					+ ", reqCl=" + reqCl.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getUnusualCongestion(itransport.Traffic_Alert_GLIDE_SeqHolder alerts) {
		log.info("CorbaClientGLIDE.OG_getUnusualCongestion() Start");
		if (!_ready) {
			log.warn("OG_getUnusualCongestion(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_getUnusualCongestion(alerts);
			log.info("CorbaClientGLIDE.OG_getUnusualCongestion() End, ret=" + ret + ", alerts.length="
					+ alerts.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_Ping() {
		log.debug("CorbaClientGLIDE.OG_Ping() Start");
		if (!_ready) {
			log.warn("OG_Ping(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			int ret = _intf.OG_Ping();
			if (ret == GlobalVars.STATUS_GLIDE_OK) { // glide status is ok
				log.debug("CorbaClientGLIDE.OG_Ping() End, ret=" + ret);
				SystemStatusHandling.GLIDE_Ready();
			} else if (ret == GlobalVars.STATUS_GLIDE_BAD) {
				log.warn("CorbaClientGLIDE.OG_Ping() End, ret=" + ret);
				SystemStatusHandling.GLIDE_Linkdown();
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void OG_Shutdown() {
		log.info("CorbaClientGLIDE.OG_Shutdown() Start");
		try {
			_intf.OG_Shutdown();
			log.info("CorbaClientGLIDE.OG_Shutdown() End");
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
		}
	}

	public static short OG_Get_CyclePlans(java.lang.String region, short ss_no,
			itransport.CyclePlanStructSeqHolder cp_lst) {
		log.info("CorbaClientGLIDE.OG_Get_CyclePlans() Start, Region=" + region + ", SS_No=" + ss_no);
		if (!_ready) {
			log.warn("OG_Get_CyclePlans(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_Get_CyclePlans(region, ss_no, cp_lst);
			log.info(
					"CorbaClientGLIDE.OG_Get_CyclePlans() End, ret=" + ret + ", cp_list.length=" + cp_lst.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_Get_SplitPlans(short site_id, itransport.SiteSplitPlanStructHolder sp_lst) {
		log.info("CorbaClientGLIDE.OG_Get_SplitPlans() Start, Site ID" + site_id);
		if (!_ready) {
			log.warn("OG_Get_SplitPlans(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_Get_SplitPlans(site_id, sp_lst);
			log.info("CorbaClientGLIDE.OG_Get_SplitPlans() End, ret=" + ret + ", dcl=" + sp_lst.value.dcl
					+ ", allowLateDemands=" + sp_lst.value.allowLateDemands + ", lateDemandThreshold="
					+ sp_lst.value.lateDemandThreshold);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_Get_LinkPlans(java.lang.String region, short ss_no,
			itransport.LinkPlanStructSeqHolder lp_lst) {
		log.info("CorbaClientGLIDE.OG_Get_LinkPlans() Start, Region=" + region + ", SS_No=" + ss_no);
		if (!_ready) {
			log.warn("OG_Get_LinkPlans(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_Get_LinkPlans(region, ss_no, lp_lst);
			log.info("CorbaClientGLIDE.OG_Get_LinkPlans() End, ret=" + ret + ", lp_lst.length=" + lp_lst.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_Get_SiteOffsetPlans(short site_id, itransport.SiteOffsetPlanStructSeqHolder site_op_lst) {
		log.info("CorbaClientGLIDE.OG_Get_SiteOffsetPlans()() Start, Site ID" + site_id);
		if (!_ready) {
			log.warn("OG_Get_SiteOffsetPlans(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_Get_SiteOffsetPlans(site_id, site_op_lst);
			log.info("CorbaClientGLIDE.OG_Get_SiteOffsetPlans() End, ret=" + ret + ", site_op_lst.length="
					+ site_op_lst.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_Get_SSOffsetPlans(java.lang.String region, short ss_no,
			itransport.SSOffsetPlanStructSeqHolder ss_op_lst) {
		log.info("CorbaClientGLIDE.OG_Get_SSOffsetPlans() Start, Region=" + region + ", SS_No=" + ss_no);
		if (!_ready) {
			log.warn("OG_Get_SSOffsetPlans(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_Get_SSOffsetPlans(region, ss_no, ss_op_lst);
			log.info("CorbaClientGLIDE.OG_Get_SSOffsetPlans() End, ret=" + ret + ", ss_op_lst.length="
					+ ss_op_lst.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_Get_SiteInventory(short siteID, StringHolder telLineRef) {
		log.info("CorbaClientGLIDE.OG_Get_SiteInventory() Start, Site ID=" + siteID);
		if (!_ready) {
			log.warn("OG_Get_SiteInventory(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}
		try {
			short ret = _intf.OG_Get_SiteInventoryData(siteID, telLineRef);
			log.info("CorbaClientGLIDE.OG_Get_SiteInventory() End, ret=" + ret + ", telLineRef=" + telLineRef.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static short OG_getSitePhaseTime(int site_id, itransport.StringListHolder phaseId_lst,
			itransport.LongListHolder phase_time) {
		log.info("CorbaClientGLIDE.OG_getSitePhaseTime() Start, Site ID=" + site_id);
		if (!_ready) {
			log.warn("OG_getSitePhaseTime(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		Date startDate = new Date();
		try {
			short ret = _intf.OG_getSitePhaseTime(site_id, phaseId_lst, phase_time);
			log.info("CorbaClientGLIDE.OG_getSitePhaseTime() End, ret=" + ret + ", phaseId_lst.length="
					+ phaseId_lst.value.length + ", phase_time.length=" + phase_time.value.length);
			return ret;
		} catch (Exception e) {
			Date endDate = new Date();
			log.error("OG_getSitePhaseTime Error, startDate=" + startDate + ", endDate=" + endDate);

			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// **********************************

	/* ver 6.28 - to retrieve glide region name */
	public static short OG_Get_RegionName(short region_no, org.omg.CORBA.StringHolder region_name) {
		log.info("OG_Get_RegionName() Start, region_no=" + region_no);
		if (!_ready) {
			log.warn("OG_Get_RegionName(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			short ret = _intf.OG_Get_RegionName(region_no, region_name);
			log.info("OG_Get_RegionName() End, ret=" + ret + ", region_name=" + region_name.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	// For EA
	public static short OG_EA_CycleTime_Set(int[] site_id_list, SMStructSeqHolder smStructList) {
		log.info("OG_EA_CycleTime_Set() Start, site_id_list.length=" + site_id_list.length);
		if (!_ready) {
			log.warn("OG_EA_CycleTime_Set(), CorbaClientGLIDE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			short ret = _intf.OG_EA_CycleTime_Set(site_id_list, smStructList);
			log.info("OG_EA_CycleTime_Set() End, ret=" + ret + ", smStructList.length=" + smStructList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.GLIDECorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

}
