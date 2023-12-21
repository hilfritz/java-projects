package itransport.oim.oie.corba.server;

import java.sql.SQLException;
import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.LongSeqHolder;
import itransport.RegionSADSStruct;
import itransport.SitePlanStatusStructSeqHolder;
import itransport.oim.oie.alarm.InitAlarm;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_GLIDE_Item;
import itransport.oim.oie.alert.InitAlert;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.alert.Traffic_Alert_GLIDE_Item;
import itransport.oim.oie.corba.GLIDE_OIE;
import itransport.oim.oie.corba.GLIDE_OIEHelper;
import itransport.oim.oie.corba.GLIDE_OIEPOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.db.gis.DB_GIS_Glide_Site;
import itransport.oim.oie.db.ope.DB_GLIDE_SMD_SA;
import itransport.oim.oie.db.ope.DB_LinkID_Glide;
import itransport.oim.oie.db.ope.DB_NodeID_Glide;
import itransport.oim.oie.db.ope.DB_Region;
import itransport.oim.oie.db.ope.DB_Site_Plan_Status;
import itransport.oim.oie.db.ope.DB_ZoneSite;
import itransport.oim.oie.intf.ea.EA_GLIDE_DetCountHandler;
import itransport.oim.oie.intf.ea.EA_GLIDE_SitePlan_Set;
import itransport.oim.oie.intf.glide.DetectorCountEventHandling;
import itransport.oim.oie.intf.glide.Glide_DetectNoDataTask;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.site.Site_Plan_Status_Buffer;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of glide_oi CORBA server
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

public class CorbaServerGLIDE extends GLIDE_OIEPOA {

	private static Logger log = Logger.getLogger(CorbaServerGLIDE.class);

	/**
	 * Call this function to initialize CORBA server for GLIDE
	 * 
	 * @param splitPlanStructList
	 * @throws Exception
	 * @return boolean
	 */

	public static boolean init() throws Exception {
		// init corba server, return true if success, else false;
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerGLIDE servant = new CorbaServerGLIDE();

		byte[] ap_id = my_poa.activate_object(servant);
		GLIDE_OIE ap = GLIDE_OIEHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		// start----for faster speed, we bind object in one step
		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getGLIDE_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public short GO_AlarmNew(itransport.Tech_Alarm_GLIDE alarm) {
		log.info("GO_AlarmNew() Start, alarm_id=" + alarm.alarm_id);

		Tech_Alarm_GLIDE_Item item = new Tech_Alarm_GLIDE_Item(alarm);
		TechAlarmHandling.handleNewFromGlide(item);
		log.info("GO_AlarmNew() End, Alarm ID=" + item.getID());
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short GO_AlarmAck(itransport.Tech_Alarm_GLIDE alarm) {
		log.info("GO_AlarmAck() Start, alarm_id=" + alarm.toString());

		// an ack from glide is different from ack from IW, only when to set
		// status
		// to "acked" (ack by GLIDE is a real ack)
		Tech_Alarm_GLIDE_Item item = new Tech_Alarm_GLIDE_Item(alarm);
		TechAlarmHandling.handleAckFromGlide(item);
		log.info("GO_AlarmAck() End, Alarm ID=" + item.getID());
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short GO_AlarmClear(itransport.Tech_Alarm_GLIDE alarm) {
		log.info("GO_AlarmClear() Start, alarm_id=" + alarm.toString());

		Tech_Alarm_GLIDE_Item item = new Tech_Alarm_GLIDE_Item(alarm);
		TechAlarmHandling.handleClearanceFromGlide(item);
		log.info("GO_AlarmClear() End, Alarm ID=" + item.getID());
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * Get Site Detector count from Glide iinterface Get the Link Volume Get Dtector
	 * Counts Send to DEM Yan xiaobo modified 01/05/2006 IDL changed
	 * 
	 * @param detCounts
	 * @return
	 */
	@Override
	public short GO_DetectorCountEvent(itransport.SiteDetectorCountStruct detCounts) {
		log.info("GO_DetectorCountEvent() Start, detCounts.siteId=" + detCounts.siteId + ", detCounts.detCounts.length="
				+ detCounts.detCounts.length);

		boolean ret_result_dem = false;

		long time = System.currentTimeMillis();

		Date startDate = new Date();

		// send datas to EA if applies
		int ret_result_ea = EA_GLIDE_DetCountHandler.process(time, detCounts.siteId, detCounts.detCounts);

		if (GlobalVars.RETURN_FAILED == ret_result_ea) {
			Date endDate = new Date();
			log.error("GO_DetectorCountEvent Error, startDate=" + startDate + ", endDate=" + endDate);
		}

		if (GlobalVars.isPlatformMode()) {

			// version 6.34 filter Detector Counts
			itransport.DetectorCountStruct[] filteredDetectorCounts = DetectorCountEventHandling
					.filterDetectorCounts(detCounts.detCounts);

			// mapping and sum of Link volums
			// SiteVolStruct
			itransport.SiteVolStruct[] ret = DetectorCountEventHandling.handle(detCounts);

			if (GlobalVars.GLIDEDetectCountIntervalAdjust()) {
				if (System.currentTimeMillis() % (1000 * 60 * 5) == 0) {
					long five_min = System.currentTimeMillis() / (1000 * 60 * 5);
					time = 1000 * 60 * 5 * (five_min - 1);
				} else {
					long five_min = System.currentTimeMillis() / (1000 * 60 * 5);
					time = 1000 * 60 * 5 * five_min;
				}
			}

			// then OI engine simply passes the data to DEM after
			if (ret.length > 0) {

				ret_result_dem = CorbaClientDEM.OD_GLIDE_DETECTOR_COUNT(time, detCounts.siteId, ret,
						filteredDetectorCounts);
				log.info("GO_DetectorCountEvent() Send to DEM result=" + ret_result_dem);

			} else {
				log.info("GO_DetectorCountEvent() End, Data Len=0, Do Not Call OD Function");
				ret_result_dem = true;
			}

			// Raise alarm for no detector
			Glide_DetectNoDataTask.setLatestDETCount(time);

			if (ret_result_dem && ret_result_ea == GlobalVars.RETURN_SUCCESS) {
				return GlobalVars.RETURN_SUCCESS;
			} else {
				return GlobalVars.RETURN_FAILED;
			}
		} else { // fallback, no such event
			log.info("GO_DetectorCountEvent() Can Only To Be Called in Platform Mode");
			return GlobalVars.RETURN_SUCCESS;
		}

	}

	@Override
	public short GO_StrategicMonitorEvent(itransport.RegionSMDStruct sm) {
		log.info("GO_StrategicMonitorEvent() Start, sm.RegionName=" + sm.RegionName + ", sm.SS_SMD_List.length"
				+ sm.SS_SMD_List.length);
		// this event only comes during platform mode
		if (GlobalVars.isPlatformMode()) {
			if (Filter_Setting.filterSMD()) {
				// the data passed into this function is too much. for easy
				// debugging, skip this function.
				log.info("GO_StrategicMonitorEvent() End, Filtered");
				return GlobalVars.RETURN_SUCCESS;
			}

			// pass the data to dem and update cycle time and link plan no into
			// table Site_Plan_Status
			String region_name = sm.RegionName;
			// under this region name, for each ss_no, find corresponding site
			// ids (more than 1)
			for (int i = 0; i < sm.SS_SMD_List.length; i++) {
				byte ss_no = sm.SS_SMD_List[i].ssNo;
				short cycle_time = sm.SS_SMD_List[i].cycleTime;
				byte link_plan_no = sm.SS_SMD_List[i].lpNo;

				Integer[] site_ids = DB_Region.getSite_IDs(region_name, ss_no);
				// then update link plan number and cycle time of table
				// Site_Plan_Status for each site_id
				for (int j = 0; j < site_ids.length; j++) {
					try {
						if (Site_Plan_Status_Buffer.needUpdate(site_ids[j], link_plan_no, cycle_time)) {
							DB_Site_Plan_Status.update(site_ids[j].intValue(), link_plan_no, cycle_time);
						}
					} catch (SQLException e) {
						ErrorHandling.DBError(e);
					}
				} // for j

				try {
					DB_GLIDE_SMD_SA.insertSA(sm.SMDDate, sm.RegionName, sm.SS_SMD_List[i].linksaInfo); // save to
					// HIST_GLIDE_SA_DATA
				} catch (SQLException e) {
					ErrorHandling.DBError(e);
				}
				RegionSADSStruct ds_info = new RegionSADSStruct(region_name, sm.SS_SMD_List[i].sadsInfo);
				CorbaClientDEM.OD_GLIDE_DS(ds_info);
			} // for i
		} // if platform mode
		else {
			log.error("GO_StrategicMonitorEvent() Only To Be Called in Platform Mode");
		}
		log.info("GO_StrategicMonitorEvent() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short GO_SitePlanStatusEvent(itransport.SitePlanStatusStruct spss) {
		log.info("GO_SitePlanStatusEvent() Start, spss.siteId=" + spss.siteId);
		try {
			Date startDate = new Date();

			if ((spss.planNos & 0x1f) > 0) {
				// log.debug("(spss.planNos & 0x1f) > 0, to Call updateSitePlanStatus()");
				DB_Site_Plan_Status.updateSitePlanStatus(spss);
			} else {
				// log.debug("(spss.planNos & 0x1f) <=0, to Call updateSitePlanStatus() and
				// OG_getSitePhaseTime()");
				DB_Site_Plan_Status.updateSitePlanStatus(spss);

				itransport.StringListHolder phase_ids = new itransport.StringListHolder();
				itransport.LongListHolder phase_times = new itransport.LongListHolder();

				// get phase times and phase times of a site id then update to
				// database
				int ret = CorbaClientGLIDE.OG_getSitePhaseTime(spss.siteId, phase_ids, phase_times);
				if (GlobalVars.RETURN_SUCCESS == ret) {
					log.info(
							"GO_SitePlanStatusEvent() Call CorbaClientGLIDE.OG_getSitePhaseTime() Successed, Return Value is:"
									+ ret);
					DB_Site_Plan_Status.updatePhaseTime(spss.siteId, phase_ids.value, phase_times.value);
				} else {
					Date endDate = new Date();
					log.error("GO_SitePlanStatusEvent Error, startDate=" + startDate + ", endDate=" + endDate);

					log.info(
							"GO_SitePlanStatusEvent() Failed to Call CorbaClientGLIDE.OG_getSitePhaseTime(), Return Value is:"
									+ ret);
				}
			}
			log.info("GO_SitePlanStatusEvent() End");
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public short GO_UnusualCongestionEvent(itransport.Traffic_Alert_GLIDE[] alerts) {
		// here is the place where GLIDE traffic alerts come from
		log.info("GO_UnusualCongestionEvent() Start, Alerts Len=" + alerts.length);
		for (int i = 0; i < alerts.length; i++) {
			// log.debug(alerts[i].toString());
			Traffic_Alert_GLIDE_Item glide_alert = new Traffic_Alert_GLIDE_Item(alerts[i]);
			TrafficAlertHandling.handleNew(glide_alert);
		}
		log.info("GO_UnusualCongestionEvent() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short GO_Ping() {
		// do nothing here
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short GO_GLIDELinkDown() {
		log.warn("GO_GLIDELinkDown");
		SystemStatusHandling.GLIDE_Linkdown();
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public short GO_GLIDELinkUp(int duration) {
		log.info("GO_GLIDELinkUp() Start, duration=" + duration);
		SystemStatusHandling.GLIDE_Linkup(duration);

		// update GLIDE technical alarms inside Technical_Alarm_Buffer
		if (InitAlarm.initFromGlide()) {
			log.info("LinkHandling.GLIDE_Linkup(), Init Alarm From Glide Successed");
			InitAlarm.setNeedInitGlideAlarm(false);
		} else {
			log.warn("LinkHandling.GLIDE_Linkup(), Init Alarm From Glide Failed");
			InitAlarm.setNeedInitGlideAlarm(true);
		}
		// read current alerts from GLIDE to buffer
		if (InitAlert.initFromGlide()) {
			log.info("LinkHandling.GLIDE_Linkup(), Init Alert From Glide Successed");
			InitAlert.setNeedInitGlideAlert(false);
		} else {
			log.warn("LinkHandling.GLIDE_Linkup(), Init Alarm From Glide Failed");
			InitAlert.setNeedInitGlideAlert(true);
		}

		// a)read all site_id from gis_glide_site in an array.
		try {
			int[] site_ids = DB_GIS_Glide_Site.getAllSiteID();

			// b)call OG_getAllSitePlanStatus, it get status for each id in the
			// array
			SitePlanStatusStructSeqHolder site_status = new SitePlanStatusStructSeqHolder();
			LongSeqHolder missed_siteIDs = new LongSeqHolder();

			// log.debug("GO_GLIDELinkUp() Begins to OG_getAllSitePlanStatus() and Update
			// All Site Status");
			int ret = CorbaClientGLIDE.OG_getAllSitePlanStatus(site_ids, site_status, missed_siteIDs);

			// c)then for each structure in returned sequence, call
			// GO_SitePlanStatusEvent to update database
			if (ret == GlobalVars.RETURN_SUCCESS) {
				for (int i = 0; i < site_status.value.length; i++) {
					GO_SitePlanStatusEvent(site_status.value[i]);
				}
				log.info("GO_GLIDELinkUp() End");
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.error(
						"GO_GLIDELinkUp() End, Call CorbaClientGLIDE.OG_getAllSitePlanStatus() Failed, Return Value is:"
								+ ret);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public short GO_MapMatchingDone() {
		// refresh (site_id, det_id) mapping to link_id, and (region,ss_no) to
		// site id
		log.info("GO_MapMatchingDone() Start");

		// this event only comes in platform mode
		if (GlobalVars.isPlatformMode()) {
			log.info("GO_MapMatchingDone() To Call DB_GIS_Glide_Site.init()");
			DB_GIS_Glide_Site.init();

			log.info("GO_MapMatchingDone() To Call DB_NodeID_Glide.init()");
			DB_NodeID_Glide.init();

			log.info("GO_MapMatchingDone() To Call DB_ZoneSite.init()");
			DB_ZoneSite.init();

			log.info("GO_MapMatchingDone() To Call DB_LinkID_Glide.init()");
			DB_LinkID_Glide.init();

			log.info("GO_MapMatchingDone() To Call DB_Region.init()");
			DB_Region.init();
			log.info("GO_MapMatchingDone() End");
			return GlobalVars.RETURN_SUCCESS;
		} else { // fallback mode, no such event
			log.info("GO_MapMatchingDone() End");
			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public short GO_SiteSplitPlansUpdated() {
		log.info("GO_SiteSplitPlansUpdated()");
		EA_GLIDE_SitePlan_Set.sendSitePlanSet();
		return GlobalVars.RETURN_SUCCESS;
	}
}
