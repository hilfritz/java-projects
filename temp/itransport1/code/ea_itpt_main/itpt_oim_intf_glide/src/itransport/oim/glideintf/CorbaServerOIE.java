package itransport.oim.glideintf;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import itransport.SMStructSeqHolder;
import itransport.oim.glideintf.corba.OIE_GLIDE;
import itransport.oim.glideintf.corba.OIE_GLIDEHelper;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Acts as Server to OIEngine, sends requests from OIEngine to
 * Scats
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

public class CorbaServerOIE extends itransport.oim.glideintf.corba.OIE_GLIDEPOA {

	String _name = "OIE_GLIDE_Interface";
	private static Hashtable<Integer, Integer> _linkIdAngleTable;

	// ///////////////////////
	public static Set<String> _pkFilterRealTime;

	// ////////////////////////////////////
	public static Map<String, ScheduleParkSite_Wrapper> _pkFilterSchedule = null;

	// ///////////////////////

	private static boolean _ready;
	private static Logger _log = Logger.getLogger(CorbaServerOIE.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void init() {
		try {
			_log.info("Resolving OIEngine NamingService...");
			POA poaRoot = POAHelper.narrow(GlobalVars.getORBForOIE().resolve_initial_references("RootPOA"));
			org.omg.CORBA.Object objRef = GlobalVars.getORBForOIE().resolve_initial_references("NameService");
			org.omg.CosNaming.NamingContextExt ctx = NamingContextExtHelper.narrow(objRef);

			// Create servant and register it with the ORB
			CorbaServerOIE oiglideimpl = new CorbaServerOIE();

			// Activate the servant
			byte[] ap_id = poaRoot.activate_object(oiglideimpl);
			OIE_GLIDE ap = OIE_GLIDEHelper.narrow(poaRoot.id_to_reference(ap_id));

			String fullName = Configs.getProjectContextName() + "/" + Configs.getGlideContextName() + "/"
					+ Configs.getOIEGlideContextName();

			NameComponent[] ns_name = ctx.to_name(fullName);
			GlobalVars.bindObject(ctx, ns_name, ap);

			// activate servant
			poaRoot.the_POAManager().activate();
			// if no exception set _init to true
			_ready = true;
			_log.info("OIEGlideServer Initialised");
			// run orb
			runORB();
		} catch (Exception e) {
			_log.error("OIEGlideServer Failed to Initialise... ...Retrying", e);
			_ready = false;
		}
	}

	private static void runORB() {
		GlobalVars.runORBForOIE();
	}

	public static void releaseResources() {
		GlobalVars.shutdownORBForOIE();
		_ready = false;
	}

	public CorbaServerOIE() {
		_pkFilterRealTime = new HashSet<String>();
		_pkFilterSchedule = new HashMap<String, ScheduleParkSite_Wrapper>();

	}

	@Override
	public short OG_setCycleTimeLock(int siteId, short cycleTime, short lockTime) {
		_log.info("OG_setCycleTimeLock(), siteId:" + siteId + "cycleTime:" + cycleTime + "lockTime:" + lockTime);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.setCycleTimeLock(siteId, cycleTime, lockTime);
			_log.info("OG_setCycleTimeLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_setCycleTimeLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_clearCycleTimeLock(int siteId) {
		_log.info("OG_clearCycleTimeLock(), SiteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearCycleTimeLock(siteId);
			_log.info("OG_clearCycleTimeLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearCycleTimeLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_setSplitPlanLock(int siteId, short splitPlan, short lockTime) {
		_log.info("OG_setSplitPlanLock(), SiteId: " + siteId + " splitPlan:" + splitPlan + " lockTime:" + lockTime);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.setSplitPlanLock(siteId, splitPlan, lockTime);
			_log.info("OG_setSplitPlanLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_setSplitPlanLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_clearSplitPlanLock(int siteId) {
		_log.info("OG_clearSplitPlanLock(), SiteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearSplitPlanLock(siteId);
			_log.info("OG_clearSplitPlanLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearSplitPlanLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_setLinkPlanLock(int siteId, short linkPlan, short offset, short lockTime) {
		_log.info("OG_setLinkPlanLock(), SiteId:" + siteId + " linkPlan:" + linkPlan + " offset:" + offset
				+ " lockTime:" + lockTime);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.setLinkPlanLock(siteId, linkPlan, offset, lockTime);
			_log.info("OG_setLinkPlanLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_setLinkPlanLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_clearLinkPlanLock(int siteId) {
		_log.info("OG_clearLinkPlanLock(), SiteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearLinkPlanLock(siteId);
			_log.info("OG_clearLinkPlanLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearLinkPlanLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_setMarriageDivorceLock(int siteId, short select, short lockTime) {
		_log.info("OG_setMarriageDivorceLock(), SiteId: " + siteId + " select:" + select + " lockTime:" + lockTime);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.setMarriageDivorceLock(siteId, select, lockTime);
			_log.info("OG_setMarriageDivorceLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_setMarriageDivorceLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_clearMarriageDivorceLock(int siteId) {
		_log.info("OG_clearMarriageDivorceLock(), SiteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearMarriageDivorceLock(siteId);
			_log.info("OG_clearMarriageDivorceLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearMarriageDivorceLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_setActivePhaseSplitLock(int siteId, char phaseId, short splitChange, short changeType,
			short lockTime) {
		_log.info("OG_setActivePhaseSplitLock(), SiteId:" + siteId + " phaseId:" + phaseId + " splitChange:"
				+ splitChange + " changeType: " + changeType + " lockTime:" + lockTime);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.setActivePhaseSplitLock(siteId, phaseId, splitChange,
					changeType, lockTime);
			_log.info("OG_setActivePhaseSplitLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_setActivePhaseSplitLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;

	}

	@Override
	public short OG_clearActivePhaseSplitLock(int siteId) {
		_log.info("OG_clearActivePhaseSplitLock(), SiteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearActivePhaseSplitLock(siteId);
			_log.info("OG_clearActivePhaseSplitLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearActivePhaseSplitLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_setOffsetPlanLock(int siteId, short offsetPlan, short lockTime) {
		_log.info("OG_setOffsetPlanLock(), SiteId: " + siteId + " offsetPlan:" + offsetPlan + " lockTime:" + lockTime);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.setOffsetPlanLock(siteId, offsetPlan, lockTime);
			_log.info("OG_setOffsetPlanLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_setOffsetPlanLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_clearOffsetPlanLock(int siteId) {
		_log.info("OG_clearOffsetPlanLock(), SiteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearOffsetPlanLock(siteId);
			_log.info("OG_clearOffsetPlanLock() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearOffsetPlanLock() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_implementActionList(String regionName, short actionListNo) {
		_log.info("OG_implementActionList(), RegionName:" + regionName + " ActionListNo: " + actionListNo);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.implementActionList(regionName, actionListNo);
			_log.info("OG_implementActionList() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_implementActionList() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_requestGreenWindow(itransport.GreenWindowReqStruct[] requests) {
		_log.info("OG_requestGreenWindow()");
		SCATS.GreenWindowReqStruct[] glide_requests = new SCATS.GreenWindowReqStruct[requests.length];
		for (int i = 0; i < requests.length; i++) {
			glide_requests[i] = new SCATS.GreenWindowReqStruct(requests[i].siteId, requests[i].startTime,
					requests[i].duration, requests[i].phaseMask);
		}
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.requestGreenWindow(glide_requests);
			_log.info("OG_requestGreenWindow() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_requestGreenWindow() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	/**
	 * This Function will be called by OIEngine every time GlideScats Link is UP
	 * modified by Yang xiaobo 01/05/20006 Mechanism of handling Parked Site Alarm
	 * changed
	 * 
	 * @param it_alarms
	 * @return
	 */
	@Override
	public short OG_getAlarms(itransport.Tech_Alarm_GLIDE_SeqHolder it_alarms) {

		_log.info("OG_getAlarms() Start");
		// Tech Glide Alarm Variables
		String alarm_id = "";
		long clear_date = 0;
		String user_id = "";
		byte zone_id = 0;
		long ack_date = 0;
		long det_date = 0;
		short count = 0;
		int source_id = 0;
		int node_id = 0;
		int alarm_type = 0;
		String frn = "";
		String status = "";
		byte glide_userId = 0;
		int raw_alarm_id = 0;
		String remarks = "";
		String desc = "";
		Set<String> filter = null;

		SCATS.AlarmMgrAlarmStructSeqHolder glide_alarms = new SCATS.AlarmMgrAlarmStructSeqHolder();

		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getAlarms(glide_alarms);
			if (result == GlobalVars.SUCCESS) {
				// get the alarms filter
				filter = Configs.getAlarmFilters();
				// filter out all alarms belongs to the PK alarm site...required by LTA 27/04/04
				updateRealTimeParkedAlarmFilterList(glide_alarms);
				// decide actual size to be send to oie, as there is filteration
				_log.info("TotalAlarms From Scats: " + glide_alarms.value.length);
				int size = getFilteredAlarms(glide_alarms, filter, _pkFilterRealTime);
				_log.info("TotalAlarms Sending to OIE After Filter: " + size);
				it_alarms.value = new itransport.Tech_Alarm_GLIDE[size];
				int j = 0;
				for (int i = 0; i < glide_alarms.value.length; i++) {
					raw_alarm_id = glide_alarms.value[i].alarmId;
					source_id = raw_alarm_id / 100;
					if (source_id < 65000) {
						alarm_type = raw_alarm_id % 100;
						if (filter.contains(String.valueOf(alarm_type))) {
							// Filter out Hidden Alarm New Requirement by LTA(Augustine) (31/03/04)
							if (!isAlarmHidden(glide_alarms.value[i].state)) {
								// filter out all alarms belongs to the PK alarm site

								if (passPKFilter(String.valueOf(source_id), glide_alarms.value[i].alarmDate,
										glide_alarms.value[i].alarmTime)) {
									glide_userId = (byte) glide_alarms.value[i].userId;
									count = glide_alarms.value[i].count;
									remarks = glide_alarms.value[i].remarks;

									if (glide_alarms.value[i].ackDate != 0) {
										ack_date = GlideAlarmFormat.getFormatedDate(glide_alarms.value[i].ackDate,
												glide_alarms.value[i].ackTime);
									} else {
										ack_date = 0;
									}
									if (glide_alarms.value[i].alarmDate != 0) {
										det_date = GlideAlarmFormat.getFormatedDate(glide_alarms.value[i].alarmDate,
												glide_alarms.value[i].alarmTime);
									}
									if (glide_alarms.value[i].state == 2) {
										// for unack alarms
										clear_date = System.currentTimeMillis();
									} else {
										clear_date = 0;
									}
									it_alarms.value[j] = new itransport.Tech_Alarm_GLIDE(alarm_id, source_id, node_id,
											alarm_type, frn,
											// _tsmFault,
											zone_id, status, ack_date, det_date, clear_date, count, user_id,
											glide_userId, raw_alarm_id, remarks, desc, "", // UMH_send_flag;
											0L, // report_time;
											(byte) 0, // work_order_priority;

											"", // reported_failure_class;
											"", // UMH_remarks;
											"", // reported_by;

											"", // caller_name;
											"", // caller_contact_no;
											0L, // caller_time;
											"", // cso_name;
											false, // dup
											(short) 1); // (version 6.9) - new field "Caller_Origin"
									j = j + 1;
								} // filterout all alarms belongs to pk
							} // filtering hidden alarms
						} // filtered
					} // junction alarms only
				} // for
			} // if (result)
			_log.info("OG_getAlarms() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getAlarms() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_ackAlarm(int alarmId) {
		_log.info("OG_ackAlarm(), AlarmId: " + alarmId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.ackAlarm(alarmId);
			_log.info("OG_ackAlarm() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_ackAlarm() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_clearAlarm(int alarmId) {
		_log.info("OG_clearAlarm(), AlarmId: " + alarmId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.clearAlarm(alarmId);
			_log.info("OG_clearAlarm() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_clearAlarm() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_deleteAlarm(int alarmId) {
		_log.info("OG_deleteAlarm(), AlarmId: " + alarmId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.deleteAlarm(alarmId);
			_log.info("OG_deleteAlarm() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_deleteAlarm() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSiteFullStatus(int siteId, itransport.SiteFullStatusStructHolder siteStatus) {
		_log.info("OG_getSiteFullStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SiteFullStatusStruct());

		int[] intArray = new int[1];
		intArray[0] = siteId;

		SCATS.SiteFullStatusStructSeqHolder fullStatus = new SCATS.SiteFullStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteFullStatus(intArray, fullStatus, missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < fullStatus.value.length; i++) {
					buf.append(fullStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SiteFullStatus From Scats: " + buf.toString());
				for (int i = 0; i < fullStatus.value.length; i++) {
					siteStatus.value.almFlags = fullStatus.value[i].almFlags;
					siteStatus.value.detAlmFlags = fullStatus.value[i].detAlmFlags;
					siteStatus.value.locks = fullStatus.value[i].locks;
					siteStatus.value.mssFlags = fullStatus.value[i].mssFlags;
					siteStatus.value.phaseData = fullStatus.value[i].phaseData;
					siteStatus.value.phaseDemands = fullStatus.value[i].phaseDemands;
					siteStatus.value.phaseSts = fullStatus.value[i].phaseSts;
					siteStatus.value.phaseTimes = fullStatus.value[i].phaseTimes;
					siteStatus.value.planNos = fullStatus.value[i].planNos;
					siteStatus.value.rsfFlags = fullStatus.value[i].rsfFlags;
					siteStatus.value.signalGroupData = fullStatus.value[i].signalGroupData;
					siteStatus.value.siteId = fullStatus.value[i].siteId;
					siteStatus.value.siteSts = fullStatus.value[i].siteSts;
					siteStatus.value.specialFacilities = fullStatus.value[i].specialFacilities;
					siteStatus.value.xsfFlags = fullStatus.value[i].xsfFlags;
					siteStatus.value.zFlags = fullStatus.value[i].zFlags;
				}
			}
			_log.info("OG_getSiteFullStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSiteFullStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSiteSummaryStatus(int siteId, itransport.SiteSummaryStatusStructHolder siteStatus) {
		_log.info("OG_getSiteSummaryStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SiteSummaryStatusStruct());
		int[] intArray = new int[1];
		intArray[0] = siteId;

		SCATS.SiteSummaryStatusStructSeqHolder glide_summaryStatus = new SCATS.SiteSummaryStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteSummaryStatus(intArray, glide_summaryStatus,
					missingSiteIds);

			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < glide_summaryStatus.value.length; i++) {
					buf.append(glide_summaryStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SiteSummaryStatus From Scats: " + buf.toString());
				for (int i = 0; i < glide_summaryStatus.value.length; i++) {
					siteStatus.value.siteId = glide_summaryStatus.value[i].siteId;
					siteStatus.value.siteSts = glide_summaryStatus.value[i].siteSts;
				}
			}
			_log.info("OG_getSiteSummaryStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSiteSummaryStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSiteAlarmStatus(int siteId, itransport.SiteAlarmStatusStructHolder siteStatus) {
		_log.info("OG_getSiteAlarmStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SiteAlarmStatusStruct());

		int[] siteArray = new int[1];
		siteArray[0] = siteId;

		SCATS.SiteAlarmStatusStructSeqHolder glide_alarmStatus = new SCATS.SiteAlarmStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();

		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteAlarmStatus(siteArray, glide_alarmStatus,
					missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < glide_alarmStatus.value.length; i++) {
					buf.append(glide_alarmStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SiteAlarmStatus From Scats: " + buf.toString());
				for (int i = 0; i < glide_alarmStatus.value.length; i++) {
					siteStatus.value.siteId = glide_alarmStatus.value[i].siteId;
					siteStatus.value.almFlags = glide_alarmStatus.value[i].almFlags;
					siteStatus.value.detAlmFlags = glide_alarmStatus.value[i].detAlmFlags;
				}

			}
			_log.info("OG_getSiteAlarmStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSiteAlarmStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSitePhaseStatus(int siteId, itransport.SitePhaseStatusStructHolder siteStatus) {
		_log.info("OG_getSitePhaseStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SitePhaseStatusStruct());
		int[] siteArray = new int[1];
		siteArray[0] = siteId;

		SCATS.SitePhaseStatusStructSeqHolder sitePhaseStatus = new SCATS.SitePhaseStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();

		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSitePhaseStatus(siteArray, sitePhaseStatus,
					missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < sitePhaseStatus.value.length; i++) {
					buf.append(sitePhaseStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SitePhaseStatus From Scats:" + buf.toString().replace("\n", ""));
				for (int i = 0; i < sitePhaseStatus.value.length; i++) {
					siteStatus.value.phaseData = sitePhaseStatus.value[i].phaseData;
					siteStatus.value.phaseSts = sitePhaseStatus.value[i].phaseSts;
					siteStatus.value.phaseTimes = sitePhaseStatus.value[i].phaseTimes;
					siteStatus.value.siteId = sitePhaseStatus.value[i].siteId;
				}
			}
			_log.info("OG_getSitePhaseStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSitePhaseStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;

	}

	@Override
	public short OG_getSitePlanStatus(int siteId, itransport.SitePlanStatusStructHolder siteStatus) {
		_log.info("OG_getSitePlanStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SitePlanStatusStruct());
		int[] siteArray = new int[1];
		siteArray[0] = siteId;

		SCATS.SitePlanStatusStructSeqHolder sitePlanStatus = new SCATS.SitePlanStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSitePlanStatus(siteArray, sitePlanStatus,
					missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < sitePlanStatus.value.length; i++) {
					buf.append(sitePlanStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SitePlanStatus From Scats: " + buf.toString());
				for (int i = 0; i < sitePlanStatus.value.length; i++) {
					siteStatus.value.locks = sitePlanStatus.value[i].locks;
					siteStatus.value.planNos = sitePlanStatus.value[i].planNos;
					siteStatus.value.siteId = sitePlanStatus.value[i].siteId;
					siteStatus.value.specialFacilities = sitePlanStatus.value[i].specialFacilities;
				}
			}
			_log.info("OG_getSitePlanStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSitePlanStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSiteFlagsStatus(int siteId, itransport.SiteFlagsStatusStructHolder siteStatus) {
		_log.info("OG_getSiteFlagsStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SiteFlagsStatusStruct());
		int[] siteArray = new int[1];
		siteArray[0] = siteId;

		SCATS.SiteFlagsStatusStructSeqHolder siteFlagStatus = new SCATS.SiteFlagsStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();

		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteFlagsStatus(siteArray, siteFlagStatus,
					missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < siteFlagStatus.value.length; i++) {
					buf.append(siteFlagStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SiteFlagsStatus From Scats: " + buf.toString());
				for (int i = 0; i < siteFlagStatus.value.length; i++) {
					siteStatus.value.mssFlags = siteFlagStatus.value[i].mssFlags;
					siteStatus.value.rsfFlags = siteFlagStatus.value[i].rsfFlags;
					siteStatus.value.siteId = siteFlagStatus.value[i].siteId;
					siteStatus.value.xsfFlags = siteFlagStatus.value[i].xsfFlags;
					siteStatus.value.zFlags = siteFlagStatus.value[i].zFlags;
				}
			}
			_log.info("OG_getSiteFlagsStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSiteFlagsStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSiteSignalGroupStatus(int siteId, itransport.SiteSignalGroupStatusStructHolder siteStatus) {
		_log.info("OG_getSiteSignalGroupStatus(), siteId: " + siteId);
		siteStatus.value = (new itransport.SiteSignalGroupStatusStruct());
		int[] siteArray = new int[1];
		siteArray[0] = siteId;

		SCATS.SiteSignalGroupStatusStructSeqHolder siteSGStatus = new SCATS.SiteSignalGroupStatusStructSeqHolder();
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteSignalGroupStatus(siteArray, siteSGStatus,
					missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < siteSGStatus.value.length; i++) {
					buf.append(siteSGStatus.value[i]);
					buf.append(" ");
				}
				_log.info("SiteSignalGroupStatus From Scats: " + buf.toString());
				for (int i = 0; i < siteSGStatus.value.length; i++) {
					siteStatus.value.phaseDemands = siteSGStatus.value[i].phaseDemands;
					siteStatus.value.signalGroupData = siteSGStatus.value[i].signalGroupData;
					siteStatus.value.siteId = siteSGStatus.value[i].siteId;
				}
			}
			_log.info("OG_getSiteSignalGroupStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSiteSignalGroupStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSiteCycleTimeStatus(int siteId, org.omg.CORBA.ShortHolder nomCl,
			org.omg.CORBA.ShortHolder reqCl) {
		_log.info("OG_getSiteCycleTimeStatus(), siteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteCycleTimeStatus(siteId, nomCl, reqCl);
			if (result == GlobalVars.SUCCESS) {
				_log.info("GI Sending SiteCycleTimeStatus to OIE as, NomCl: " + nomCl.value + " ,ReqCl:" + reqCl.value);
			}
			_log.info("OG_getSiteCycleTimeStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSiteCycleTimeStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;

	}

	@Override
	public short OG_getUnusualCongestion(itransport.Traffic_Alert_GLIDE_SeqHolder ucdData) {
		_log.info("OG_getUnusualCongestion()");
		// this function is no more called by oiengine
		short result = GlobalVars.FAILED;
		ucdData.value = new itransport.Traffic_Alert_GLIDE[0];
		_log.info("OG_getUnusualCongestion() End, ret=" + result);
		return result;
	}

	// process for link_id;
	public int getLinkId(String region, byte sa, char dir) {
		int link_id = 0;
		_linkIdAngleTable = GlideInterfaceBuffer.getLinkIdAngleTable();
		Integer[] link_ids = GlideInterfaceBuffer.getLinkIds(region, sa);
		int matched_link_id = 0;
		for (int j = 0; j < link_ids.length; j++) {
			link_id = link_ids[j].intValue();
			// get the angle for this link_id, to check with direction
			// int angle = Integer.parseInt((String)_linkIdAngleTable.get(new
			// Integer(link_id)));
			Integer integerAngle = new Integer(0);
			if (_linkIdAngleTable.containsKey(new Integer(link_id))) {
				integerAngle = _linkIdAngleTable.get(new Integer(link_id));
			}
			int angle = integerAngle.intValue();
			if (dir == 'S') {
				if ((angle >= 45) && (angle <= 135)) {
					matched_link_id = link_id;
				}
			}
			if (dir == 'W') {
				if ((angle >= 135) && (angle <= 225)) {
					matched_link_id = link_id;
				}
			}
			if (dir == 'N') {
				if ((angle >= 225) && (angle <= 315)) {
					matched_link_id = link_id;
				}
			}
			if (dir == 'E') {
				if ((angle >= 315) || (angle <= 45)) {
					matched_link_id = link_id;
				}
			}
		} // for
		return matched_link_id;
	}

	@Override
	public short OG_Get_CyclePlans(String region, short ss_no, itransport.CyclePlanStructSeqHolder cp_lst) {
		_log.info("OG_Get_CyclePlans(), Region:" + region + " SubSysNo: " + ss_no);
		SCATS.SSCyclePlanStructHolder plans = new SCATS.SSCyclePlanStructHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSSCyclePlans(region, ss_no, plans);
			if (result == GlobalVars.SUCCESS) {
				// as the structure at scats (it is only structure) and oi engine
				// (it is a sequence) save plans in to vector (fixed plans from scats)
				// short ctime = (short)Integer.parseInt((String)cycle_plans.elementAt(i));
				Vector<String> cycle_plans = new Vector<String>();
				cycle_plans.addElement(String.valueOf(plans.value.plan1CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan2CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan3CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan4CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan5CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan6CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan7CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan8CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan9CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan10CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan11CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan12CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan13CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan14CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan15CT));
				cycle_plans.addElement(String.valueOf(plans.value.plan16CT));
				cp_lst.value = new itransport.CyclePlanStruct[16];
				short plan_no = 0;
				for (int i = 0; i < cp_lst.value.length; i++) {
					++plan_no;
					cp_lst.value[i] = new itransport.CyclePlanStruct();
					cp_lst.value[i].planNo = plan_no;
					cp_lst.value[i].cl = (short) Integer.parseInt(cycle_plans.elementAt(i));
				}
			} else {
				cp_lst.value = new itransport.CyclePlanStruct[0];
			}
			_log.info("OG_Get_CyclePlans() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_Get_CyclePlans() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_Get_SplitPlans(int site_id, itransport.SiteSplitPlanStructHolder sp_lst) {
		_log.info("OG_Get_SplitPlans(), site_id:" + site_id);
		SCATS.SiteSplitPlanStructHolder plan = new SCATS.SiteSplitPlanStructHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteSplitPlans(site_id, plan);
			if (result == GlobalVars.SUCCESS) {
				// for printing the result only
				_log.info("SplitPlans From Scats For getSiteSplitPlans Invoked: SiteNo: " + plan.value.siteId + " dcl: "
						+ plan.value.dcl + " allowLateDemands: " + plan.value.allowLateDemands
						+ " lateDemandThreshold: " + plan.value.lateDemandThreshold);

				for (int i = 0; i < plan.value.planSeq.length; i++) {
					_log.info("PlanNo: " + plan.value.planSeq[i].planNo + " Flags: " + plan.value.planSeq[i].flags);

					for (int j = 0; j < plan.value.planSeq[i].phaseSeq.length; j++) {
						_log.info("PhaseId: " + plan.value.planSeq[i].phaseSeq[j].phaseId + " SplitVal: "
								+ plan.value.planSeq[i].phaseSeq[j].splitVal + " Features: "
								+ plan.value.planSeq[i].phaseSeq[j].features + " NextPhase: "
								+ plan.value.planSeq[i].phaseSeq[j].nextPhase);
					}
				}
				sp_lst.value = (new itransport.SiteSplitPlanStruct());
				sp_lst.value.allowLateDemands = plan.value.allowLateDemands;
				sp_lst.value.dcl = plan.value.dcl;
				sp_lst.value.lateDemandThreshold = plan.value.lateDemandThreshold;
				sp_lst.value.siteNo = plan.value.siteId;

				sp_lst.value.planSeq = new itransport.SplitPlanStruct[plan.value.planSeq.length];
				for (int i = 0; i < plan.value.planSeq.length; i++) {
					sp_lst.value.planSeq[i] = new itransport.SplitPlanStruct();
					sp_lst.value.planSeq[i].flags = plan.value.planSeq[i].flags;
					sp_lst.value.planSeq[i].planNo = plan.value.planSeq[i].planNo;

					sp_lst.value.planSeq[i].phaseSeq = new itransport.PhaseSplitDetailStruct[plan.value.planSeq[i].phaseSeq.length];
					for (int j = 0; j < plan.value.planSeq[i].phaseSeq.length; j++) {
						sp_lst.value.planSeq[i].phaseSeq[j] = new itransport.PhaseSplitDetailStruct();
						sp_lst.value.planSeq[i].phaseSeq[j].features = plan.value.planSeq[i].phaseSeq[j].features;
						sp_lst.value.planSeq[i].phaseSeq[j].nextPhase = plan.value.planSeq[i].phaseSeq[j].nextPhase;
						sp_lst.value.planSeq[i].phaseSeq[j].phaseId = plan.value.planSeq[i].phaseSeq[j].phaseId;
						sp_lst.value.planSeq[i].phaseSeq[j].splitVal = plan.value.planSeq[i].phaseSeq[j].splitVal;
					}
				}
			}
			_log.info("OG_Get_SplitPlans() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_Get_SplitPlans() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_Get_LinkPlans(String region, short ss_no, itransport.LinkPlanStructSeqHolder lp_lst) {
		_log.info("OG_Get_LinkPlans(), region:" + region + ", ss_no" + ss_no);
		SCATS.LinkPlanStructSeqHolder plans = new SCATS.LinkPlanStructSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSSLinkPlans(region, ss_no, plans);
			if (result == GlobalVars.SUCCESS) {
				_log.info("LinkPlans From Scats For getSSLinkPlans Invoked: ");
				for (int i = 0; i < plans.value.length; i++) {
					_log.info("PlanNo: " + plans.value[i].PlanNo);
					_log.info("lcl: " + plans.value[i].lcl);
					_log.info("hcl: " + plans.value[i].hcl);
					_log.info("siteId: " + plans.value[i].siteId);
					_log.info("phaseId: " + plans.value[i].phaseId);
				}
				lp_lst.value = new itransport.LinkPlanStruct[plans.value.length];
				for (int i = 0; i < plans.value.length; i++) {
					lp_lst.value[i] = new itransport.LinkPlanStruct();
					lp_lst.value[i].hcl = plans.value[i].hcl;
					lp_lst.value[i].lcl = plans.value[i].lcl;
					lp_lst.value[i].phaseId = plans.value[i].phaseId;
					lp_lst.value[i].PlanNo = plans.value[i].PlanNo;
					lp_lst.value[i].siteId = plans.value[i].siteId;
				}
			}
			_log.info("OG_Get_LinkPlans() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_Get_LinkPlans() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_Get_SiteOffsetPlans(int site_id, itransport.SiteOffsetPlanStructSeqHolder site_op_lst) {
		_log.info("OG_Get_SiteOffsetPlans(), site_id:" + site_id);
		SCATS.SiteOffsetPlanStructSeqHolder plans = new SCATS.SiteOffsetPlanStructSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteOffsetPlans(site_id, plans);
			if (result == GlobalVars.SUCCESS) {
				_log.info("SiteOffsetPlans From Scats For getSiteOffsetPlansInvoked: ");
				for (int i = 0; i < plans.value.length; i++) {
					_log.info("planNo: " + plans.value[i].planNo);
					_log.info("lclOffset: " + plans.value[i].lclOffset);
					_log.info("hclOffset: " + plans.value[i].hclOffset);
					_log.info("slaveIntersection: " + plans.value[i].slaveIntersection);
					_log.info("coordinatedPhase: " + plans.value[i].coordinatedPhase);
					_log.info("masterIntresult: " + plans.value[i].masterSiteId);
					_log.info("slaveOffset: " + plans.value[i].slaveOffset);
					_log.info("masterPhase: " + plans.value[i].masterPhase);
				}
				site_op_lst.value = new itransport.SiteOffsetPlanStruct[plans.value.length];

				for (int i = 0; i < plans.value.length; i++) {
					site_op_lst.value[i] = new itransport.SiteOffsetPlanStruct();
					site_op_lst.value[i].coordinatedPhase = plans.value[i].coordinatedPhase;
					site_op_lst.value[i].hclOffset = plans.value[i].hclOffset;
					site_op_lst.value[i].lclOffset = plans.value[i].lclOffset;
					site_op_lst.value[i].masterSiteId = plans.value[i].masterSiteId;
					site_op_lst.value[i].masterPhase = plans.value[i].masterPhase;
					site_op_lst.value[i].planNo = plans.value[i].planNo;
					site_op_lst.value[i].slaveIntersection = plans.value[i].slaveIntersection;
					site_op_lst.value[i].slaveOffset = plans.value[i].slaveOffset;
				}
			}
			_log.info("OG_Get_SiteOffsetPlans() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_Get_SiteOffsetPlans() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_Get_SSOffsetPlans(String region, short ss_no, itransport.SSOffsetPlanStructSeqHolder ss_op_lst) {
		_log.info("OG_Get_SSOffsetPlans(), region:" + region + ",ss_no:" + ss_no);
		SCATS.SSOffsetPlanStructSeqHolder plans = new SCATS.SSOffsetPlanStructSeqHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSSOffsetPlans(region, ss_no, plans);
			if (result == GlobalVars.SUCCESS) {
				_log.info("SSOffsetPlans From Scats For getSSOffsetPlans Invoked: ");
				StringBuffer buf = new StringBuffer();
				for (int i = 0; i < plans.value.length; i++) {
					buf.append(plans.value[i]);
					buf.append(" ");
				}
				_log.info("SSOffsetPlans: " + buf.toString());

				ss_op_lst.value = new itransport.SSOffsetPlanStruct[plans.value.length];
				for (int i = 0; i < plans.value.length; i++) {
					ss_op_lst.value[i] = new itransport.SSOffsetPlanStruct();
					ss_op_lst.value[i].hclOffset = plans.value[i].hclOffset;
					ss_op_lst.value[i].interpolate = plans.value[i].interpolate;
					ss_op_lst.value[i].lclOffset = plans.value[i].lclOffset;
					ss_op_lst.value[i].planNo = plans.value[i].planNo;
				}
			}
			_log.info("OG_Get_SSOffsetPlans() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_Get_SSOffsetPlans() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_Get_SiteInventoryData(int site_id, org.omg.CORBA.StringHolder tel_line_ref) {
		_log.info("OG_Get_SiteInventoryData(), site_id:" + site_id);
		SCATS.SiteInventStructHolder data = new SCATS.SiteInventStructHolder();
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteInventoryData(site_id, data);
			if (result == GlobalVars.SUCCESS) {
				_log.info("SiteInventoryData From Scats For getSiteInventoryData Invoked: ");
				_log.info("SiteId: " + data.value.siteId);
				_log.info("Map Ref: " + data.value.mapRef);
				_log.info("Line Id: " + data.value.lineId);
				_log.info("Controller Type: " + data.value.controllerType);

				tel_line_ref.value = data.value.lineId;
			} else {
				tel_line_ref.value = "";
			}
			_log.info("OG_Get_SiteInventoryData() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_Get_SiteInventoryData() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getAllSitePlanStatus(int[] siteIDs, itransport.SitePlanStatusStructSeqHolder siteStatus,
			itransport.LongSeqHolder missed_siteIDs) {
		_log.info("OG_getAllSitePlanStatus()");

		SCATS.SitePlanStatusStructSeqHolder sitePlanStatus = new SCATS.SitePlanStatusStructSeqHolder();
		int[] siteArray = new int[siteIDs.length];
		short index;
		for (index = 0; index < siteArray.length; index++) {
			siteArray[index] = siteIDs[index];
		}
		SCATS.SiteIdentifierSeqHolder missingSiteIds = new SCATS.SiteIdentifierSeqHolder();

		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSitePlanStatus(siteArray, sitePlanStatus,
					missingSiteIds);
			if (result == GlobalVars.SUCCESS) {
				siteStatus.value = new itransport.SitePlanStatusStruct[sitePlanStatus.value.length];
				missed_siteIDs.value = missingSiteIds.value;
				for (int i = 0; i < sitePlanStatus.value.length; i++) {
					siteStatus.value[i] = new itransport.SitePlanStatusStruct();
					siteStatus.value[i].locks = sitePlanStatus.value[i].locks;
					siteStatus.value[i].planNos = sitePlanStatus.value[i].planNos;
					siteStatus.value[i].siteId = sitePlanStatus.value[i].siteId;
					siteStatus.value[i].specialFacilities = sitePlanStatus.value[i].specialFacilities;
				}
			}
			_log.info("OG_getAllSitePlanStatus() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getAllSitePlanStatus() Failed", e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	@Override
	public short OG_getSitePhaseTime(int siteId, itransport.StringListHolder phaseId_lst,
			itransport.LongListHolder phase_time) {

		SCATS.SiteSplitPlanStructHolder plan = new SCATS.SiteSplitPlanStructHolder();
		_log.info("OG_getSitePhaseTime(), siteId: " + siteId);
		short result = GlobalVars.FAILED;
		try {
			result = itransport.oim.glideintf.CorbaClientScats.getSiteSplitPlans(siteId, plan);
			if (result == GlobalVars.SUCCESS) {
				for (int i = 0; i < plan.value.planSeq.length; i++) {
					if (plan.value.planSeq[i].planNo == 0) {
						phaseId_lst.value = new String[plan.value.planSeq[i].phaseSeq.length];
						phase_time.value = new long[plan.value.planSeq[i].phaseSeq.length];
						for (int j = 0; j < plan.value.planSeq[i].phaseSeq.length; j++) {
							// set PhaseId for oiengine
							String phase_id = String.valueOf(plan.value.planSeq[i].phaseSeq[j].phaseId);
							_log.info("PhaseId:" + phase_id);
							phaseId_lst.value[j] = phase_id;
							// set PhaseTime for oiengine
							short phase_value = plan.value.planSeq[i].phaseSeq[j].splitVal;
							_log.info("Phase Times: " + phase_value);
							phase_time.value[j] = phase_value;
						}
					}
				}
			} // success
			else {
				phaseId_lst.value = new String[0];
				phase_time.value = new long[0];
			}
			_log.info("OG_getSitePhaseTime() End, ret=" + result);
		} catch (Exception e) {
			_log.error("OG_getSitePhaseTime() Failed", e);
			_log.error(e);
			result = GlobalVars.FAILED;
		}
		return result;
	}

	/**
	 * Function will be called by OIEngine, when mode shifting takes place
	 */
	@Override
	public void OG_Shutdown() {
		// shutting down glide interface, request from oie
		_log.info("OG_Shutdown()");
		GlideInterface.shutDown();
		_log.info("OG_Shutdown() End");
	}

	// Also return the link status of Glide & Scats (100 For Up and 99 For Down,
	// suggested by SJ on 05/04/04
	/**
	 * Retrurns 100 if GlideScats Link is Up and 99 if GlideScats Link is Down
	 * 
	 * @return
	 */
	@Override
	public short OG_Ping() {
		if (CorbaClientScats.isReady()) {
			return 100;
		} else {
			return 99;
		}
	}

	@Override
	public short OG_Ctrl_Mode(short mode) {
		_log.info("OG_Ctrl_Mode()");
		short result = GlobalVars.FAILED;
		_log.info("OG_Ctrl_Mode() End, ret=" + result);
		return result;

	}

	/**
	 * Returns true if the Alarm is Hiddent Alarm
	 * 
	 * @param state
	 * @return
	 */
	public static boolean isAlarmHidden(byte state) {
		boolean hidden = false;
		String mask = "";
		mask = Integer.toBinaryString(state);
		int length = mask.length();
		if (length > 3) {
			if (mask.substring(length - 4, length - 3).equals("1")) {
				hidden = true;
			}
		}
		return hidden;
	}

	/**
	 * Returns Vector containing siteId's for which all alarms to be filtered Yang
	 * Xiaobo Modified 01/05/2006 Real Time parked alarm
	 * 
	 * @param alarms
	 * @return
	 */
	public static void updateRealTimeParkedAlarmFilterList(SCATS.AlarmMgrAlarmStructSeqHolder alarms) {
		// alarms may come while doing operations on pkfilter
		synchronized (_pkFilterRealTime) {
			// remove the existing buffer if any

			_pkFilterRealTime.clear();

			for (int i = 0; i < alarms.value.length; i++) {
				int raw_alarm_id = alarms.value[i].alarmId;
				int site_id = raw_alarm_id / 100;
				if (site_id < 65000) {
					int alarm_type = raw_alarm_id % 100;
					if (alarm_type == 7) {
						// _log.info("ParkedAlarmSiteId: " + site_id);
						// _pkFilterRealTime.add(String.valueOf(site_id));
						updateRealTimeParkedAlarmFilter(alarms.value[i]);
					}
				}
			}

			_log.info("Real Time Parked Site Alarm Filter List: " + CorbaServerOIE._pkFilterRealTime.toString());
		}
	}

	/**
	 * Update Real Time filter list if Parked Alarm Yang xiaobo 01/05/2006
	 * 
	 * @param alarms
	 * @return
	 */
	public static void updateRealTimeParkedAlarmFilter(SCATS.AlarmMgrAlarmStruct alarm) {
		// alarms may come while doing operations on pkfilter
		synchronized (_pkFilterRealTime) {
			int raw_alarm_id = alarm.alarmId;
			int site_id = raw_alarm_id / 100;
			if (site_id < 65000) {
				int alarm_type = raw_alarm_id % 100;
				if (alarm_type == 7) {

					if (alarm.state <= 3) {

						if ((alarm.state == 3) && (alarm.userId == 0) && (alarm.count > 0)) {
							// NewAlarm Parked Aalrm
							_log.info("To Add New Real Time Parked Alarm to Filter List: " + site_id);
							_pkFilterRealTime.add(String.valueOf(site_id));
						} else if ((alarm.state == 2) && (alarm.count > 0)) {
							// UnAck ClearAlarm
							_log.info("To Remove Real Time Parked Alarm from Filter List: " + site_id);
							_pkFilterRealTime.remove(String.valueOf(site_id));
						} else if ((alarm.state == 1) && (alarm.userId > 0) && (alarm.count > 0)) {
							// AckAlarm // version 6.4
							_log.info("To Add Acked Real Time Parked Alarm to Filter List: " + site_id);
							_pkFilterRealTime.add(String.valueOf(site_id));
						} else if ((alarm.state == 0) && (alarm.userId == 0) && (alarm.count == 0)) {
							// ClearAlarm
							_log.info("To Remove Real Time Parked Alarm from Filter List: " + site_id);
							_pkFilterRealTime.remove(String.valueOf(site_id));
						}
					}
				}
			}

		}
	}

	/**
	 * Parked Site Alarm filtering function Yang xiaobo 01/05/2006
	 * 
	 * @param String siteID,int detTime
	 * @return
	 */
	public static boolean passPKFilter(String siteID, int detDate, int detTime) {

		if (passRealTimePKFilter(siteID)) {

			// /////////// Make sure the Park site info is current data /////////////
			// Date current = new Date();
			// / Calendar calToday = Calendar.getInstance();
			// / calToday.setTime(current);

			// /////////////////////////////////////////////////////////////////////////////

			if (passSchedulePKFilter(siteID, GlideAlarmFormat.getFormatedDate(detDate, detTime),
					GlideAlarmFormat.getFormatedTime(detTime)))
				return true;
			else
				_log.info("CorbaServerOIE, Schdule Parked Site Alarm Discared:" + siteID);
		} else
			_log.info("CorbaServerOIE, Real Time Parked Site Alarm Discared:" + siteID);

		return false;
	}

	/**
	 * Real Time Parked Site Alarm filtering function Yang xiaobo 01/05/2006
	 * 
	 * @param String siteID
	 * @return
	 */
	public static boolean passRealTimePKFilter(String siteID) {
		synchronized (_pkFilterRealTime) {
			return (!_pkFilterRealTime.contains(siteID));
		}
	}

	/**
	 * Shcedule Parked Site Alarm filtering function Yang xiaobo 01/05/2006
	 * 
	 * @param String siteID
	 * @return
	 */
	public static boolean passSchedulePKFilter(String siteID, long detDate, long detTime) {
		synchronized (_pkFilterSchedule) {

			String sKey;

			Date dDetDate = new Date();
			dDetDate.setTime(detDate);

			Calendar calDet = Calendar.getInstance();
			calDet.setTime(dDetDate);

			sKey = getPKKey(calDet.get(Calendar.DAY_OF_WEEK), siteID);

			if (_pkFilterSchedule.containsKey(sKey)) {

				ScheduleParkSite_Wrapper pkSite = _pkFilterSchedule.get(sKey);

				int pos1 = pkSite.startTime.indexOf("|");
				int pos2 = pkSite.endTime.indexOf("|");

				if (pos1 == -1) {
					// Only one time range for this site
					if (detTime >= Integer.parseInt(pkSite.startTime) && detTime <= Integer.parseInt(pkSite.endTime)) {

						return false;
					}
				} else {

					String temp1 = pkSite.startTime.substring(0, pos1);
					String temp2 = pkSite.endTime.substring(0, pos2);

					if (detTime >= Integer.parseInt(temp1) && detTime <= Integer.parseInt(temp2)) {
						return false;
					}

					int posS, posE;
					String tempStart, tempEnd;

					posS = pkSite.startTime.indexOf("|", pos1 + 1);
					posE = pkSite.endTime.indexOf("|", pos2 + 1);

					while (posS != -1) {

						tempStart = pkSite.startTime.substring(pos1 + 1, posS);
						tempEnd = pkSite.endTime.substring(pos2 + 1, posE);

						if (detTime >= Integer.parseInt(tempStart) && detTime <= Integer.parseInt(tempEnd)) {
							return false;
						}
						pos1 = posS;
						pos2 = posE;
						posS = pkSite.startTime.indexOf("|", pos1 + 1);
						posE = pkSite.endTime.indexOf("|", pos2 + 1);
					}

					if (posS == -1) {
						tempStart = pkSite.startTime.substring(pos1 + 1);
						tempEnd = pkSite.endTime.substring(pos2 + 1);

						if (detTime >= Integer.parseInt(tempStart) && detTime <= Integer.parseInt(tempEnd)) {
							return false;
						}
					}

				}

			}
			return true;
		}

	}

	/**
	 * Returns number of alarms to be send to oiegine after filtering Yang xiaobo
	 * Modified 01/05/2006
	 * 
	 * @param alarms
	 * @param filter
	 * @param pkFilter
	 * @return
	 */
	public static int getFilteredAlarms(SCATS.AlarmMgrAlarmStructSeqHolder alarms, Set<String> filter,
			Set<String> pkFilter) {
		int filteredAlarms = 0;
		for (int i = 0; i < alarms.value.length; i++) {
			int raw_alarm_id = alarms.value[i].alarmId;
			int site_id = raw_alarm_id / 100;
			if (site_id < 65000) {
				int alarm_type = raw_alarm_id % 100;
				if (filter.contains(String.valueOf(alarm_type))) {
					if (!isAlarmHidden(alarms.value[i].state)) {
						// if (!pkFilter.contains(String.valueOf(site_id))) {
						if (passPKFilter(String.valueOf(site_id), alarms.value[i].alarmDate,
								alarms.value[i].alarmTime)) {
							filteredAlarms = filteredAlarms + 1;
						}
					}
				}
			}
		}
		return filteredAlarms;
	}

	public static String getPKKey(int dayofWeek, String sID) {

		String sDayofWeek;
		switch (dayofWeek) {

		case Calendar.MONDAY:
			sDayofWeek = "MONDAY";
			break;
		case Calendar.TUESDAY:
			sDayofWeek = "TUESDAY";
			break;
		case Calendar.WEDNESDAY:
			sDayofWeek = "WEDNESDAY";
			break;
		case Calendar.THURSDAY:
			sDayofWeek = "THURSDAY";
			break;
		case Calendar.FRIDAY:
			sDayofWeek = "FRIDAY";
			break;
		case Calendar.SATURDAY:
			sDayofWeek = "SATURDAY";
			break;
		case Calendar.SUNDAY:
			sDayofWeek = "SUNDAY";
			break;
		default:
			sDayofWeek = "";
			break;

		}

		return (sID + "_" + sDayofWeek);

	}

	/* ver 6.10 */
	@Override
	public short OG_Get_RegionName(short region_no, org.omg.CORBA.StringHolder region_name) {
		_log.info("OG_Get_RegionName() Start, region_no: " + region_no);
		String _regionName = "";
		Short reg_no = new Short(region_no);
		Hashtable<String, String> _regionMap = GlideDBRegionDetails.getRegionMap();
		_regionName = _regionMap.get(reg_no.toString());
		region_name.value = _regionName;

		_log.info("OG_Get_RegionName() End, region_no: " + region_no + ", region_name: " + _regionName);
		return GlobalVars.SUCCESS;
	}

	@Override
	public short OG_EA_CycleTime_Set(int[] site_id_list, SMStructSeqHolder smStructList) {

		_log.info("OG_EA_CycleTime_Set() Start, site_id_list=" + site_id_list.toString());
		Vector<itransport.SMStruct> vtr = new Vector<itransport.SMStruct>();
		Vector<String> vtrKey = new Vector<String>();

		try {

			for (int i = 0; i < site_id_list.length; i++) {
				String[] regionDetails = GlideDBRegionDetails.getRegionNameSSNo(site_id_list[i]);
				if (regionDetails.length > 0) {
					String key = regionDetails[0] + "_" + regionDetails[1];
					if (!vtrKey.contains(key)) {
						vtrKey.add(key);

						_log.info("OG_EA_CycleTime_Set,Query : region=" + regionDetails[0] + ",site_id= "
								+ regionDetails[1]);

						// remove duplicates
						SCATS.SMStructHolder sm = new SCATS.SMStructHolder();
						int ret = CorbaClientScats.getStrategicMonitorData(regionDetails[0],
								Short.parseShort(regionDetails[1]), sm);

						SCATS.SMStruct received = sm.value;
						SCATS.SMHeaderStruct rheader = received.header;

						itransport.SMStruct send = new itransport.SMStruct();

						send.regionName = received.regionName;

						send.header = new itransport.SMHeaderStruct();
						send.header.actCL = rheader.actCL;
						send.header.byte1 = rheader.byte1;
						send.header.byte10 = rheader.byte10;
						send.header.byte3 = rheader.byte3;
						send.header.byte4 = rheader.byte4;
						send.header.byte5 = rheader.byte5;
						send.header.byte6 = rheader.byte6;
						send.header.byte7 = rheader.byte7;
						send.header.byte8 = rheader.byte8;
						send.header.byte9 = rheader.byte9;
						send.header.ds = rheader.ds;
						send.header.nomCL = rheader.nomCL;
						send.header.repSA = rheader.repSA;
						send.header.rl = rheader.rl;
						send.header.ssNo = rheader.ssNo;

						send.plan0 = new itransport.SMPlan0DataStruct();
						send.plan0.phaseTimes = received.plan0.phaseTimes;

						send.salkData = new itransport.SMSALKDataStruct[received.salkData.length];

						for (int z = 0; z < received.salkData.length; z++) {
							send.salkData[z] = new itransport.SMSALKDataStruct();
							send.salkData[z].byte1 = received.salkData[z].byte1;
							send.salkData[z].byte6 = received.salkData[z].byte6;
							send.salkData[z].byte7 = received.salkData[z].byte7;
							send.salkData[z].siteID = received.salkData[z].siteId;
							send.salkData[z].salkNo = received.salkData[z].salkNo;
							send.salkData[z].phaseTime = received.salkData[z].phaseTime;
							send.salkData[z].voteValue = received.salkData[z].voteValue;

							send.salkData[z].laneData = new itransport.SMLaneDataStruct[received.salkData[z].laneData.length];

							for (int k = 0; k < received.salkData[z].laneData.length; k++) {
								send.salkData[z].laneData[k] = new itransport.SMLaneDataStruct();
								send.salkData[z].laneData[k].ds = received.salkData[z].laneData[k].ds;
								send.salkData[z].laneData[k].volume = received.salkData[z].laneData[k].volume;
							}
						}

						if (ret == GlobalVars.SUCCESS) {
							vtr.add(send);
						} else {
							_log.warn("OG_EA_CycleTime_Set(), Failed to get return from SCATS. ret=" + ret);
						}

					}
				} else {
					_log.warn("OG_EA_CycleTime_Set(), Failed to get region details for site_id=" + site_id_list[i]);
				}

			}

			smStructList.value = vtr.toArray(new itransport.SMStruct[0]);
			_log.info("OG_EA_CycleTime_Set() End, ret=" + smStructList.value.length);
			return 0;

		} catch (Exception e) {
			_log.error("OG_EA_CycleTime_Set(), Failed", e);
			smStructList.value = vtr.toArray(new itransport.SMStruct[0]);
			return -1;
		}
	}
}
