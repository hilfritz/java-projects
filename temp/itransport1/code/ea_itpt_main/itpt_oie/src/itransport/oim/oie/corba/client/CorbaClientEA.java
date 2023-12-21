package itransport.oim.oie.corba.client;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import itransport.oim.eaintf.corba.OI_EA_Interface;
import itransport.oim.eaintf.corba.OI_EA_InterfaceHelper;
import itransport.oim.oie.db.ope.DB_Glide_Site_Arm_Det_EA;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransportEA.IncidentDataSeqHolder;
import itransportEA.LabelData;
import itransportEA.SMSALKDataStruct;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of oie_ea interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: Steria
 * </p>
 * 
 * @author ST
 * @version 1.0, October 2010
 */

public class CorbaClientEA {
	private static OI_EA_Interface _intf = null;

	private static Logger log = Logger.getLogger(CorbaClientEA.class);

	private static boolean isReady() {
		return SystemStatusHandling.isEAStatusGood();
	}

	public static boolean init() {
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			// we can also resolve the name in one step:
			fullname = Configs.getProjectContextName() + "/" + Configs.getEAContextName() + "/"
					+ Configs.getOI_EAInterfaceName();
			log.info("Init CorbaClientEA, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_EA_InterfaceHelper.narrow(obj);

			return true;
		} catch (Exception e) {
			ErrorHandling.CorbaClientInitError(System_ID.EA_INTERFACE, "Init CorbaClientEA Failed, Try Again");
		}
		log.error("Init CorbaClientEA failed:" + fullname);
		return false;
	}

	/**
	 * Checks for Corba Connection between OI and EA. Makes use of EA corba call to
	 * obtain IR type 0 (accident). Assumes type 0 exists. EA database.
	 * 
	 * @return true if connection is ok. Else false.
	 */
	public static boolean isConnectionOK() {
		// Hard-coding an Accident label for successful ping to EA
		LabelData[] lData = new LabelData[1];
		short labelId = 0;
		short displaySequence = 0;
		lData[0] = new LabelData(labelId, "Accident", displaySequence);

		itransportEA.LabelDataSeqHolder holder = new itransportEA.LabelDataSeqHolder(lData);

		try {
			int ret = _intf.OI_EA_IR_Label_Update((short) 1, holder.value);
			log.info("CorbaClientEA.isConnectionOK, ret=" + ret);
			if (ret == GlobalVars.RETURN_SUCCESS) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			ErrorHandling.EACorbaError(e);
			return false;
		}
	} // end isConnectionOK()

	public static int OI_EA_Shutdown_Signal(long shutdowndateTime, short status) {
		log.info(
				"OI_EA_Shutdown_Signal() Start, shutdowndateTime=" + new Date(shutdowndateTime) + ", status=" + status);
		if (!isReady()) {
			log.warn("OI_EA_Shutdown_Signal(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_Shutdown_Signal(shutdowndateTime, status);
			log.info("OI_EA_Shutdown_Signal() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_DefaultVMSMessage(java.lang.String equipmentID, itransportEA.VMSMsgData msg) {
		log.info("OI_EA_DefaultVMSMessage() Start, equipmentID=" + equipmentID + "VMSMsgData=" + msg);
		if (!isReady()) {
			log.warn("OI_EA_DefaultVMSMessage(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_DefaultVMSMessage(equipmentID, msg);
			log.info("OI_EA_DefaultVMSMessage() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OI_EA_PastTrafficAlert_Get(long startTime, long endTime,
			itransportEA.TrafficAlertDataSeqHolder alertList) {
		log.info("OI_EA_PastTrafficAlert_Get() Start, startTime=" + new Date(startTime) + "endTime="
				+ new Date(endTime));
		if (!isReady()) {
			log.warn("OI_EA_PastTrafficAlert_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PastTrafficAlert_Get(startTime, endTime, alertList);
			log.info("OI_EA_PastTrafficAlert_Get() End, ret=" + ret + ", alertList.length=" + alertList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PastTechAlarm_Get(java.lang.String systemID, long startTime, long endTime,
			itransportEA.TechAlarmDataSeqHolder alarmList) {
		log.info("OI_EA_PastTechAlarm_Get() Start, systemID=" + systemID + "startTime=" + new Date(startTime)
				+ "endTime=" + new Date(endTime));
		if (!isReady()) {
			log.warn("OI_EA_PastTechAlarm_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PastTechAlarm_Get(systemID, startTime, endTime, alarmList);
			log.info("OI_EA_PastTechAlarm_Get() End, ret=" + ret + ", alarmList.length=" + alarmList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_GLIDEDet_Volume_Set(itransportEA.GLIDEDetVolumeData[] glideDetVolumeDataList) {
		log.info("OI_EA_GLIDEDet_Volume_Set() Start, glideDetVolumeDataList.length=" + glideDetVolumeDataList.length);
		if (!isReady()) {
			log.warn("OI_EA_GLIDEDet_Volume_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		Date startDate = new Date();
		try {
			itransportEA.GLIDEDetVolumeData[] filter_list = filter_glide_volume(glideDetVolumeDataList);
			int ret = _intf.OI_EA_GLIDEDet_Volume_Set(filter_list);
			log.info("OI_EA_GLIDEDet_Volume_Set() End. sent=" + filter_list.length + ", ret=" + ret);
			return ret;
		} catch (Exception e) {
			Date endDate = new Date();
			log.error("OI_EA_GLIDEArm_Volume_Set Error, startDate=" + startDate + ", endDate=" + endDate);

			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static itransportEA.GLIDEDetVolumeData[] filter_glide_volume(
			itransportEA.GLIDEDetVolumeData[] glideDetVolumeDataList) {
		itransportEA.GLIDEDetVolumeData[] filter_list;

		List<itransportEA.GLIDEDetVolumeData> vtr = new ArrayList<itransportEA.GLIDEDetVolumeData>();
		for (itransportEA.GLIDEDetVolumeData item : glideDetVolumeDataList) {

			if (DB_Glide_Site_Arm_Det_EA.siteID_ArmId_Exits(item.siteID, item.armNo)) {
				vtr.add(item);
			}

		}

		if (vtr.size() > 0) {
			filter_list = vtr.toArray(new itransportEA.GLIDEDetVolumeData[0]);
		} else {
			filter_list = new itransportEA.GLIDEDetVolumeData[0];
		}

		return filter_list;
	}

	public static int OI_EA_CycleTime_Set(itransportEA.SMStruct[] smStructList) {
		log.info("OI_EA_CycleTime_Set() Start, smStructList.length=" + smStructList.length);
		if (!isReady()) {
			log.warn("OI_EA_CycleTime_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			itransportEA.SMStruct[] filter_main_list = filter_cycleTime(smStructList);
			int ret = _intf.OI_EA_CycleTime_Set(filter_main_list);
			log.info("OI_EA_CycleTime_Set() End. sent=" + filter_main_list.length + ", ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static itransportEA.SMStruct[] filter_cycleTime(itransportEA.SMStruct[] smStructList) {

		itransportEA.SMStruct[] filter_main_list;
		List<itransportEA.SMSALKDataStruct> vtr = new ArrayList<itransportEA.SMSALKDataStruct>();
		List<itransportEA.SMStruct> vtr_main = new ArrayList<itransportEA.SMStruct>();

		for (itransportEA.SMStruct item : smStructList) {
			SMSALKDataStruct[] smsalkData_list = item.salkData;
			itransportEA.SMSALKDataStruct[] filter_list;
			for (itransportEA.SMSALKDataStruct smsalkData_item : smsalkData_list) {
				if (DB_Glide_Site_Arm_Det_EA.siteIDExits(smsalkData_item.siteID)) {
					vtr.add(smsalkData_item);
				}
			}

			log.debug("filter_cycleTime() 2");
			if (vtr.size() > 0) {
				log.debug("filter_cycleTime() vtr.size()=" + vtr.size());
				filter_list = vtr.toArray(new itransportEA.SMSALKDataStruct[0]);
				item.salkData = filter_list;
				vtr_main.add(item);
			}

		}

		if (vtr_main.size() > 0) {
			log.debug("filter_cycleTime() 5");
			filter_main_list = vtr_main.toArray(new itransportEA.SMStruct[0]);
		} else {
			log.debug("filter_cycleTime() 6");
			filter_main_list = new itransportEA.SMStruct[0];
		}

		return filter_main_list;
	}

	public static int OI_EA_PhaseTime_Changes(itransportEA.SitePhaseStatusStruct[] sitePhaseStatusStructList) {
		log.info("OI_EA_PhaseTime_Changes() Start, sitePhaseStatusStructList.length="
				+ sitePhaseStatusStructList.length);
		if (!isReady()) {
			log.warn("OI_EA_PhaseTime_Changes(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			itransportEA.SitePhaseStatusStruct[] filter_list = filter_PhaseTime(sitePhaseStatusStructList);
			int ret = _intf.OI_EA_PhaseTime_Changes(filter_list);
			// int ret = EA_GlideDataHandling.setSitePhaseStatus(siteId,
			// siteStatus);
			log.info("OI_EA_PhaseTime_Changes() End. sent=" + filter_list.length + ", ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static itransportEA.SitePhaseStatusStruct[] filter_PhaseTime(
			itransportEA.SitePhaseStatusStruct[] sitePhaseStatusStructList) {
		itransportEA.SitePhaseStatusStruct[] list;
		List<itransportEA.SitePhaseStatusStruct> vtr = new ArrayList<itransportEA.SitePhaseStatusStruct>();

		for (itransportEA.SitePhaseStatusStruct item : sitePhaseStatusStructList) {
			if (DB_Glide_Site_Arm_Det_EA.siteIDExits(item.siteId)) {
				vtr.add(item);
			}
		}

		if (vtr.size() > 0) {
			list = vtr.toArray(new itransportEA.SitePhaseStatusStruct[0]);
		} else {
			list = new itransportEA.SitePhaseStatusStruct[0];
		}

		return list;
	}

	public static int OI_EA_SitePlan_Change(itransportEA.SitePlanStatusStruct[] sitePlanStatusStructList) {
		log.info("OI_EA_SitePlan_Change() Start, sitePlanStatusStructList.length=" + sitePlanStatusStructList.length);
		if (!isReady()) {
			log.warn("OI_EA_SitePlan_Change(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			itransportEA.SitePlanStatusStruct[] filter_list = filter_SitePlan(sitePlanStatusStructList);
			int ret = _intf.OI_EA_SitePlan_Change(filter_list);
			log.info("OI_EA_SitePlan_Change() End. sent=" + filter_list.length + ", ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static itransportEA.SitePlanStatusStruct[] filter_SitePlan(
			itransportEA.SitePlanStatusStruct[] sitePlanStatusStructList) {
		itransportEA.SitePlanStatusStruct[] list;
		List<itransportEA.SitePlanStatusStruct> vtr = new ArrayList<itransportEA.SitePlanStatusStruct>();

		for (itransportEA.SitePlanStatusStruct item : sitePlanStatusStructList) {
			if (DB_Glide_Site_Arm_Det_EA.siteIDExits(item.siteId)) {
				vtr.add(item);
			}
		}

		if (vtr.size() > 0) {
			list = vtr.toArray(new itransportEA.SitePlanStatusStruct[0]);
		} else {
			list = new itransportEA.SitePlanStatusStruct[0];
		}

		return list;
	}

	public static int OI_EA_SitePlan_Set(itransportEA.SplitPlanStruct[] splitPlanStructList) {
		log.info("OI_EA_SitePlan_Set() Start, splitPlanStructList.length=" + splitPlanStructList.length);
		if (!isReady()) {
			log.warn("OI_EA_SitePlan_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {

			// itransportEA.SplitPlanStruct[] splitPlan=
			// filter_SiteSplitPlan(splitPlanStructList);
			int ret = _intf.OI_EA_SitePlan_Set(splitPlanStructList);
			// int ret = EA_GlideDataHandling.setSitePlanData();
			log.info("OI_EA_SitePlan_Set() End. sent=" + splitPlanStructList.length + ", ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PGSPastCarparkData_Get(long startTime, long endTime) {
		log.info("OI_EA_PGSPastCarparkData_Get() Start, startTime=" + new Date(startTime) + "endTime="
				+ new Date(endTime));
		if (!isReady()) {
			log.warn("OI_EA_PGSPastCarparkData_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PGSPastCarparkData_Get(startTime, endTime);
			log.info("OI_EA_PGSPastCarparkData_Get() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PGSCarparkData_Get(java.lang.String carparkID, itransportEA.CMSInfoDataHolder carparkInfo) {
		log.info("OI_EA_PGSCarparkData_Get() Start, carparkID=" + carparkID);
		if (!isReady()) {
			log.warn("OI_EA_PGSCarparkData_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PGSCarparkData_Get(carparkID, carparkInfo);
			log.info("OI_EA_PGSCarparkData_Get() End, ret=" + ret + ", carparkInfo.cmsID=" + carparkInfo.value.cmsID);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_SystemSettings_Get(java.lang.String configParamName,
			org.omg.CORBA.StringHolder configParamValue) {

		log.info("OI_EA_SystemSettings_Get() Start, configParamName=" + configParamName);
		if (!isReady()) {
			log.warn("OI_EA_SystemSettings_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_SystemSettings_Get(configParamName, configParamValue);
			log.info("OI_EA_SystemSettings_Get() End, ret=" + ret + ", configParamValue=" + configParamValue.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_SystemSettings_Set(java.lang.String configParamName, java.lang.String configParamValue) {
		log.info("OI_EA_SystemSettings_Set() Start, configParamName=" + configParamName + ", configParamValue= "
				+ configParamValue);
		if (!isReady()) {
			log.warn("OI_EA_SystemSettings_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_SystemSettings_Set(configParamName, configParamValue);
			log.info("OI_EA_SystemSettings_Set() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PastTravelTime_Get(long startTime, long endTime,
			itransportEA.TravelTimeDataSeqHolder ttList) {
		log.info("OI_EA_PastTravelTime_Get() Start, startTime=" + new Date(startTime) + ", endTime="
				+ new Date(endTime));
		if (!isReady()) {
			log.warn("OI_EA_PastTravelTime_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PastTravelTime_Get(startTime, endTime, ttList);
			log.info("OI_EA_PastTravelTime_Get() End, ret=" + ret + ", ttList.length=" + ttList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PastTrafficMeasure_Get(long startTime, long endTime) {
		log.info("OI_EA_PastTrafficMeasure_Get() Start, startTime=" + new java.util.Date(startTime) + ", endTime="
				+ new java.util.Date(endTime));
		if (!isReady()) {
			log.warn("OI_EA_PastTrafficMeasure_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PastTrafficMeasure_Get(startTime, endTime);
			log.info("OI_EA_PastTrafficMeasure_Get() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_VMSMessage_Get(java.lang.String equipType, java.lang.String equipmentID,
			itransportEA.VMSMsgDataHolder msg) {
		log.info("OI_EA_VMSMessage_Get() Start, equipType=" + equipType + ", equipmentID= " + equipmentID);
		if (!isReady()) {
			log.warn("OI_EA_VMSMessage_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSMessage_Get(equipType, equipmentID, msg);
			log.info("OI_EA_VMSMessage_Get() End, ret=" + ret + ", msg.categoryID=" + msg.value.categoryID);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_VMSCate_Delete(short categoryID) {
		log.info("OI_EA_VMSCate_Delete() Start, categoryID=" + categoryID);
		if (!isReady()) {
			log.warn("OI_EA_VMSCate_Delete(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSCate_Delete(categoryID);
			log.info("OI_EA_VMSCate_Delete() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_VMSCate_Update(short categoryID, java.lang.String categoryName) {
		log.info("OI_EA_VMSCate_Update() Start, categoryID=" + categoryID + ", categoryName=" + categoryName);
		if (!isReady()) {
			log.warn("OI_EA_VMSCate_Update(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSCate_Update(categoryID, categoryName);
			log.info("OI_EA_VMSCate_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_VMSCate_Insert(short categoryID, java.lang.String categoryName) {
		log.info("OI_EA_VMSCate_Insert() Start, categoryID=" + categoryID + ", categoryName=" + categoryName);
		if (!isReady()) {
			log.warn("OI_EA_VMSCate_Insert(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSCate_Insert(categoryID, categoryName);
			log.info("OI_EA_VMSCate_Insert() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_Equip_StatusAll_Poll(java.lang.String systemID,
			itransportEA.EquipStatusDataSeqHolder statusList) {
		log.info("OI_EA_Equip_StatusAll_Poll() Start, systemID=" + systemID);
		if (!isReady()) {
			log.warn("OI_EA_Equip_StatusAll_Poll(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_Equip_StatusAll_Poll(systemID, statusList);
			log.info("OI_EA_Equip_StatusAll_Poll() End, ret=" + ret + ", statusList.length=" + statusList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_FusedLinkSpeed_Set(itransportEA.FusedLinkSpeedData[] fusedLinkSpeedDataList) {
		log.info("OI_EA_FusedLinkSpeed_Set() Start, fusedLinkSpeedDataList.length=" + fusedLinkSpeedDataList.length);
		if (!isReady()) {
			log.warn("OI_EA_FusedLinkSpeed_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_FusedLinkSpeed_Set(fusedLinkSpeedDataList);
			log.info("OI_EA_FusedLinkSpeed_Set() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_Tagging(java.lang.String equipmentID, short mode) {
		log.info("OI_EA_Tagging() Start, equipmentID=" + equipmentID + ", mode=" + mode);
		if (!isReady()) {
			log.warn("OI_EA_Tagging(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_Tagging(equipmentID, mode);
			log.info("OI_EA_Tagging() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_RemoteControl(java.lang.String systemID, java.lang.String execID, java.lang.String cmdID,
			itransportEA.RemoteCtrlData ctrlDetail) {
		try {
			log.info("OI_EA_RemoteControl() Start, systemID=" + systemID + ", execID= " + execID + ", cmdID=" + cmdID
					+ ", ctrlDetail=" + ctrlDetail);
			if (!isReady()) {
				log.warn("OE_Remote_Control(), CorbaClientEA is NOT Ready");
				return GlobalVars.RETURN_FAILED;
			}

			if (execID.length() > 25) {
				log.warn("execID exceeds limit of 25-" + execID + ", len=" + execID.length());
			}
			if (cmdID.length() > 25) {
				log.warn("cmdID exceeds limit of 25-" + cmdID + ", len=" + cmdID.length());
			}

			log.info("OI_EA_RemoteControl(), Sending OI_EA_RemoteControl START");

			int ret = _intf.OI_EA_RemoteControl(systemID, execID, cmdID, ctrlDetail);
			log.info("OI_EA_RemoteControl() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			log.error("CorbaClientEA.OI_EA_RemoteControl", e);
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OI_EA_PP_GetList(itransportEA.PredefPlanDataSeqHolder ppList) {
		log.info("OI_EA_PP_GetList() Start");
		if (!isReady()) {
			log.warn("OI_EA_PP_GetList(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PP_GetList(ppList);
			log.info("OI_EA_PP_GetList() End, ret=" + ret + ", size=" + ppList.value.length);
			return ret;
		} catch (Exception e) {
			log.warn("OI_EA_PP_GetList(), Sending Corba Exception");
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PP_Delete(int eaPlanID) {
		log.info("OI_EA_PP_Delete() Start, eaPlanID=" + eaPlanID);
		if (!isReady()) {
			log.warn("OI_EA_PP_Delete(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PP_Delete(eaPlanID);
			log.info("OI_EA_PP_Delete() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PP_Update(itransportEA.PredefPlanData pp) {
		log.info("OI_EA_PP_Update() Start, PredefPlanData=" + pp);
		if (!isReady()) {
			log.warn("OI_EA_PP_Update(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PP_Update(pp);
			log.info("OI_EA_PP_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_PP_Insert(itransportEA.PredefPlanData pp, org.omg.CORBA.IntHolder eaPlanID) {
		log.info("OI_EA_PP_Insert() Start, PredefPlanData=" + pp);
		if (!isReady()) {
			log.warn("OI_EA_PP_Insert(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_PP_Insert(pp, eaPlanID);
			log.info("OI_EA_PP_Insert() End, ret=" + ret + ", eaPlanID=" + eaPlanID.value);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_IR_Label_Update(short labelCategory, itransportEA.LabelData[] labelDataList) {
		log.info("OI_EA_IR_Label_Update() Start, labelCategory=" + labelCategory + ", labelDataList.length="
				+ labelDataList.length);
		if (!isReady()) {
			log.warn("OI_EA_IR_Label_Update(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_IR_Label_Update(labelCategory, labelDataList);
			log.info("OI_EA_IR_Label_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_TravelTime_Update(itransportEA.TravelTimeData[] ttList) {
		log.info("OI_EA_TravelTime_Update() Start, TravelTimeData.length=" + ttList.length);
		if (!isReady()) {
			log.warn("OI_EA_TravelTime_Update(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_TravelTime_Update(ttList);
			log.info("OI_EA_TravelTime_Update() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_AlertSnapshot_Get(java.lang.String alertID) {
		log.info("OI_EA_AlertSnapshot_Get() Start, alertID=" + alertID);
		if (!isReady()) {
			log.warn("OI_EA_AlertSnapshot_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_AlertSnapshot_Get(alertID);
			log.info("OI_EA_AlertSnapshot_Get() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_CVMSLibrary_Set(java.lang.String corridorCode, short categoryID,
			itransport.T_CVMS[] msgList) {
//		log.info("OI_EA_CVMSLibrary_Set() Start, corridorCode=" + corridorCode + ", categoryID=" + categoryID +
//				", msgList.length=" + msgList.length);
		if (!isReady()) {
			log.warn("OI_EA_CVMSLibrary_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			// int ret = _intf.OI_EA_CVMSLibrary_Set(corridorCode, categoryID,
			// msgList);
			// log.info("OI_EA_CVMSLibrary_Set() End, Corridor Code="
			// +corridorCode);
			return 0;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_VMSLibrary_GetUpdate(java.lang.String equipType, long startTime, long endTime,
			itransportEA.VMSMsgDataSeqHolder msgList) {
		log.info("OI_EA_VMSLibrary_GetUpdate() Start, equipType=" + equipType + ", startTime=" + new Date(startTime)
				+ ", endTime=" + new Date(endTime));
		if (!isReady()) {
			log.warn("OI_EA_VMSLibrary_GetUpdate(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSLibrary_GetUpdate(equipType, startTime, endTime, msgList);
			log.info("OI_EA_VMSLibrary_GetUpdate() End, ret=" + ret + ", msgList.length=" + msgList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_VMSLibrary_Set(short categoryID, java.lang.String equipType, java.lang.String corridorCode,
			itransportEA.VMSMsgData[] msgList) {
		log.info("OI_EA_VMSLibrary_Set() Start, categoryID=" + categoryID + ", equipType=" + equipType
				+ ", corridorCode=" + corridorCode + ", msgList.length=" + msgList.length);
		if (!isReady()) {
			log.warn("OI_EA_VMSLibrary_Set(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSLibrary_Set(categoryID, equipType, corridorCode, msgList);
			log.info("OI_EA_VMSLibrary_Set() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int OI_EA_VMSLibrary_Get(short categoryID, java.lang.String equipType, java.lang.String corridorCode,
			itransportEA.VMSMsgDataSeqHolder msgList) {
		log.info("OI_EA_VMSLibrary_Get() Start, categoryID=" + categoryID + ", equipType=" + equipType
				+ ", corridorCode=" + corridorCode);
		if (!isReady()) {
			log.warn("OI_EA_VMSLibrary_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_VMSLibrary_Get(categoryID, equipType, corridorCode, msgList);
			log.info("OI_EA_VMSLibrary_Get() End, ret=" + ret + ", msgList.length=" + msgList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_Traffic_Alert_Ack(java.lang.String alertID, short status) {
		log.info("OI_EA_Traffic_Alert_Ack() Start, alertID=" + alertID + ", status=" + status);
		if (!isReady()) {
			log.warn("OI_EA_Traffic_Alert_Ack(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_Traffic_Alert_Ack(alertID, status);
			log.info("OI_EA_Traffic_Alert_Ack() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_Tech_Alarm_Ack(java.lang.String systemID, java.lang.String alarmID) {
		log.info("OI_EA_Tech_Alarm_Ack() Start, systemID=" + systemID + ", alarmID=" + alarmID);
		if (!isReady()) {
			log.warn("OI_EA_Tech_Alarm_Ack(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_Tech_Alarm_Ack(systemID, alarmID);
			log.info("OI_EA_Tech_Alarm_Ack() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_IR_GetList(IncidentDataSeqHolder incidentDataList) {
		log.info("OI_EA_IR_GetList() Start");
		if (!isReady()) {
			log.warn("OI_EA_IR_GetList(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {

			int ret = _intf.OI_EA_IR_GetList(incidentDataList);
			log.info("OI_EA_IR_GetList() End, ret=" + ret + ", incidentDataList.length="
					+ incidentDataList.value.length);
			return ret;
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_IR_Finished(int eaIncidentID) {
		log.info("OI_EA_IR_Finished() Start, eaIncidentID=" + eaIncidentID);
		if (!isReady()) {
			log.warn("OI_EA_IR_Finished(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_IR_Finished(eaIncidentID);
			log.info("OI_EA_IR_Finished() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_IR(itransportEA.IncidentDataHolder incidentRecord) {
		log.info("OI_EA_IR() Start, id=" + incidentRecord.value.incidentID);
		if (!isReady()) {
			log.warn("OI_EA_IR(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_IR(incidentRecord);
			log.info("OI_EA_IR() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			log.error(e);
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_Ping() {
		try {
			int ret = _intf.OI_EA_Ping();
			log.debug("OI_EA_Ping(), CorbaClientEA Ready. ret=" + ret);
			if (ret == GlobalVars.STATUS_EA_OK) { // EA intf link is ok & EA
													// link is ok
				SystemStatusHandling.EA_Interface_Ready();
				SystemStatusHandling.EA_Linkup();
				return GlobalVars.RETURN_SUCCESS;

			} else if (ret == GlobalVars.STATUS_EA_BAD) { // EA intf link is ok
															// & EA link is ko
				log.warn("OI_EA_Ping(), ret=" + ret);
				SystemStatusHandling.EA_Linkdown();
				SystemStatusHandling.EA_Interface_Ready();

			} else { // EA intf link is ko
				log.error("OI_EA_Ping(), ret=" + ret);
				SystemStatusHandling.EA_Interface_Error("EA Interface ping error");
			}
		} catch (Exception e) {
			ErrorHandling.EACorbaError(e);
		}
		return GlobalVars.RETURN_FAILED;
	}

	public static int OI_EA_TravelTime_Get(itransportEA.TravelTimeDataSeqHolder ttList) {
		log.info("OI_EA_TravelTime_Get() Start");
		if (!isReady()) {
			log.warn("OI_EA_TravelTime_Get(), CorbaClientEA not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OI_EA_TravelTime_Get(ttList);
			log.info("OI_EA_TravelTime_Get() End, ret=" + ret + ", ttList.length=" + ttList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OI_EA_Shutdown() {
		log.info("OI_EA_Shutdown() Start");

		try {
			int ret = _intf.OI_EA_Shutdown();
			log.info("OI_EA_Shutdown() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.EACorbaException(e);
			return GlobalVars.RETURN_FAILED;
		}
	}
}
