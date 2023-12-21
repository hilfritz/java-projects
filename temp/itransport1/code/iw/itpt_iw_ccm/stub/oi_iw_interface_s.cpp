/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#include "oi_iw_interface_s.h"

POA_itransport::oim::corba::IWOI_Constants::IWOI_Constants() {}
POA_itransport::oim::corba::IWOI_Constants::~IWOI_Constants() {}

const ::CORBA::TypeInfo POA_itransport::oim::corba::IWOI_Constants::_skel_info(
 "itransport::oim::corba::IWOI_Constants", NULL, (::CORBA::ULong) 0,
 (::CORBA::MethodDescription *)NULL         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::oim::corba::IWOI_Constants::_type_info() const {
  return &_skel_info;
}

itransport::oim::corba::IWOI_Constants_ptr POA_itransport::oim::corba::IWOI_Constants::_this() {
  return (itransport::oim::corba::IWOI_Constants *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::oim::corba::IWOI_Constants::_desc()));
}

void *POA_itransport::oim::corba::IWOI_Constants::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::oim::corba::IWOI_Constants * POA_itransport::oim::corba::IWOI_Constants::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::oim::corba::IWOI_Constants*)NULL;
  } else {
    return (IWOI_Constants*)_obj->_safe_narrow(_skel_info);
  }
}

POA_itransport::oim::corba::OIE_IW_Event::OIE_IW_Event() {}
POA_itransport::oim::corba::OIE_IW_Event::~OIE_IW_Event() {}

const ::CORBA::TypeInfo POA_itransport::oim::corba::OIE_IW_Event::_skel_info(
 "itransport::oim::corba::OIE_IW_Event", NULL, (::CORBA::ULong) 0,
 (::CORBA::MethodDescription *)NULL         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::oim::corba::OIE_IW_Event::_type_info() const {
  return &_skel_info;
}

itransport::oim::corba::OIE_IW_Event_ptr POA_itransport::oim::corba::OIE_IW_Event::_this() {
  return (itransport::oim::corba::OIE_IW_Event *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::oim::corba::OIE_IW_Event::_desc()));
}

void *POA_itransport::oim::corba::OIE_IW_Event::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::oim::corba::OIE_IW_Event * POA_itransport::oim::corba::OIE_IW_Event::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::oim::corba::OIE_IW_Event*)NULL;
  } else {
    return (OIE_IW_Event*)_obj->_safe_narrow(_skel_info);
  }
}

static ::CORBA::MethodDescription _sk_itransport_oim_oie_corba_IW_OIE_Interface_methods[] = {
  {"CO_GetConfig_IWUser", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IWUser},
  {"CO_GetConfig_IWFunc", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IWFunc},
  {"CO_GetConfig_IWUserProfile", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IWUserProfile},
  {"CO_Add_IWUser", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_IWUser},
  {"CO_Modify_IWUser", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_IWUser},
  {"CO_Delete_IWUser", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_IWUser},
  {"CO_Add_IWUserProfile", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_IWUserProfile},
  {"CO_Modify_IWUserProfile", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_IWUserProfile},
  {"CO_Delete_IWUserProfile", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_IWUserProfile},
  {"CO_GetConfig_TTDThreshold", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_TTDThreshold},
  {"CO_Get_TTDThreshold", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TTDThreshold},
  {"CO_Modify_TTDThreshold", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_TTDThreshold},
  {"CO_GetFactor_TTDThreshold", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetFactor_TTDThreshold},
  {"CO_Get_VMSDefMsg", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSDefMsg},
  {"CO_Get_VMSDefMsg_By_Eway", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSDefMsg_By_Eway},
  {"CO_Modify_VMSDefMsg", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_VMSDefMsg},
  {"CO_GetConfig_Recipients", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_Recipients},
  {"CO_GetConfig_RecipientGroups", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_RecipientGroups},
  {"CO_GetConfig_RGMappings", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_RGMappings},
  {"CO_Add_Recipient", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_Recipient},
  {"CO_Modify_Recipient", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_Recipient},
  {"CO_Delete_Recipient", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_Recipient},
  {"CO_Add_RecipientGroup", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_RecipientGroup},
  {"CO_Delete_RecipientGroup", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_RecipientGroup},
  {"CO_UpdateList_RGMapping", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_RGMapping},
  {"CO_GetConfig_PicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_PicCode},
  {"CO_Add_PicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_PicCode},
  {"CO_Modify_PicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_PicCode},
  {"CO_Delete_PicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_PicCode},
  {"CO_GetConfig_VmsMsgCate", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_VmsMsgCate},
  {"CO_Get_TIDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TIDLibrary},
  {"CO_Get_TMDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TMDLibrary},
  {"CO_Get_TEDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TEDLibrary},
  {"CO_Get_TTDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TTDLibrary},
  {"CO_Add_VMSCategory", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_VMSCategory},
  {"CO_Rename_VMSCategory", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Rename_VMSCategory},
  {"CO_Delete_VMSCategory", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_VMSCategory},
  {"CO_UpdateList_TIDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TIDLibrary},
  {"CO_UpdateList_TMDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TMDLibrary},
  {"CO_UpdateList_TEDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TEDLibrary},
  {"CO_UpdateList_TTDLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TTDLibrary},
  {"CO_Import_VMSLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Import_VMSLibrary},
  {"CO_Export_VMSLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Export_VMSLibrary},
  {"CO_GetConfig_Eway", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_Eway},
  {"CO_GetConfig_GlideRegion", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_GlideRegion},
  {"CO_GetConfig_GlideSite", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_GlideSite},
  {"CO_GetConfig_EmasEquipMapping", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_EmasEquipMapping},
  {"CO_Get_GlideDetLinkMapping", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_GlideDetLinkMapping},
  {"CO_GetConfig_SaDetMapping", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SaDetMapping},
  {"CO_GetConfig_Zone", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_Zone},
  {"CO_GetConfig_ZoneCoverage", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_ZoneCoverage},
  {"CO_Get_EqtZone", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtZone},
  {"CO_Get_NodeZone", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_NodeZone},
  {"CO_GetConfig_FireAreaList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_FireAreaList},
  {"CO_GetConfig_FireAreaPlanMapping", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_FireAreaPlanMapping},
  {"CO_GetConfig_IrLabelData", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IrLabelData},
  {"CO_UpdateList_IrLabelData", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_IrLabelData},
  {"CO_Get_FaxTempl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_FaxTempl},
  {"CO_Update_FaxTempl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Update_FaxTempl},
  {"CO_GetConfig_PTZLockStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_PTZLockStatus},
  {"CO_Set_PTZLockStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Set_PTZLockStatus},
  {"CO_GetConfig_CyclePlans", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_CyclePlans},
  {"CO_GetConfig_SplitPlans", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SplitPlans},
  {"CO_GetConfig_LinkPlans", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_LinkPlans},
  {"CO_GetConfig_SiteOffsetPlans", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SiteOffsetPlans},
  {"CO_GetConfig_SSOffsetPlans", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SSOffsetPlans},
  {"CO_Get_JEyeCamList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_JEyeCamList},
  {"CO_Get_EqtStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtStatus},
  {"CO_Get_VideoMonitorList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VideoMonitorList},
  {"CO_Get_TaggedEqtList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TaggedEqtList},
  {"CO_Get_EqtTaggingStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtTaggingStatus},
  {"CO_Get_SitePlanStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SitePlanStatus},
  {"CO_Get_SiteInventory", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SiteInventory},
  {"CO_Get_SitePhaseTime", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SitePhaseTime},
  {"CO_EMAS_Remote_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Remote_Ctrl},
  {"CO_EMAS_Remote_Ctrl_Tagging", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Remote_Ctrl_Tagging},
  {"CO_EMAS_Default_Remote_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Default_Remote_Ctrl},
  {"CO_EMAS_Strategy_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Strategy_Ctrl},
  {"CO_EMAS_Avalanche_Filter", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Avalanche_Filter},
  {"CO_Get_AvalancheFilter", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_AvalancheFilter},
  {"CO_GLIDE_SetCycleTime", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetCycleTime},
  {"CO_GLIDE_ClearCycleTimeLock", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearCycleTimeLock},
  {"CO_GLIDE_SetSplitPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetSplitPlan},
  {"CO_GLIDE_ClearSplitPlanLock", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearSplitPlanLock},
  {"CO_GLIDE_SetLinkPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetLinkPlan},
  {"CO_GLIDE_ClearLinkPlanLock", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearLinkPlanLock},
  {"CO_GLIDE_SetMD", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetMD},
  {"CO_GLIDE_ClearMDLock", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearMDLock},
  {"CO_GLIDE_SetActivePhaseSplit", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetActivePhaseSplit},
  {"CO_GLIDE_ClearActivePhaseSplitLock", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearActivePhaseSplitLock},
  {"CO_GLIDE_SetOffsetPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetOffsetPlan},
  {"CO_GLIDE_ClearOffsetPlanLock", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearOffsetPlanLock},
  {"CO_GLIDE_GetSiteFullStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteFullStatus},
  {"CO_GLIDE_GetSiteSummaryStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteSummaryStatus},
  {"CO_GLIDE_GetSiteAlarmStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteAlarmStatus},
  {"CO_GLIDE_GetSitePhaseStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSitePhaseStatus},
  {"CO_GLIDE_GetSitePlanStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSitePlanStatus},
  {"CO_GLIDE_GetSiteFlagsStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteFlagsStatus},
  {"CO_GLIDE_GetSiteSignalGroupStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteSignalGroupStatus},
  {"CO_GLIDE_GetSiteCycleTimeStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteCycleTimeStatus},
  {"CO_Get_APS_Change_Limit", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_APS_Change_Limit},
  {"CO_Get_Lock_Duration", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Lock_Duration},
  {"CO_Get_Action_List", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Action_List},
  {"CO_Get_Command_List", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Command_List},
  {"CO_GetCurrentTechAlarms", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentTechAlarms},
  {"CO_TechAlarm_Ack", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TechAlarm_Ack},
  {"CO_TechAlarm_Clear", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TechAlarm_Clear},
  {"CO_ReadingAlarm_Clear", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ReadingAlarm_Clear},
  {"CO_TechAlarm_False", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TechAlarm_False},
  {"CO_GetCurrentReadingAlarms", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentReadingAlarms},
  {"CO_Reading_Alarm_Ack", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Reading_Alarm_Ack},
  {"CO_GetHistTechAlarms", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistTechAlarms},
  {"CO_GetConfig_EmasTechAlarmDesc", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_EmasTechAlarmDesc},
  {"CO_GetConfig_GlideTechAlarmDesc", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_GlideTechAlarmDesc},
  {"CO_GetCurrentTrafficAlerts", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentTrafficAlerts},
  {"CO_TrafficAlert_Ack", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TrafficAlert_Ack},
  {"CO_GetHistTrafficAlerts", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistTrafficAlerts},
  {"CO_ViewTrafficAlert", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ViewTrafficAlert},
  {"CO_IR_New", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_New},
  {"CO_IR_Hist_Update", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Hist_Update},
  {"CO_IR_Update", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Update},
  {"CO_IR_Closure", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Closure},
  {"CO_IR_Finish", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Finish},
  {"CO_IR_Delete", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Delete},
  {"CO_IR_RemoveFromWeb", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_RemoveFromWeb},
  {"CO_IP_Activate", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IP_Activate},
  {"CO_GetIR", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIR},
  {"CO_ReleaseIR", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ReleaseIR},
  {"CO_GetCurrentIRList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentIRList},
  {"CO_GetCurrentIRUser", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentIRUser},
  {"CO_GetHistIRList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistIRList},
  {"CO_GetHistIRListByPlatNum", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistIRListByPlatNum},
  {"CO_GetHistIR", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistIR},
  {"CO_GetHistJunctionIR", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistJunctionIR},
  {"CO_Get_HistIPList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_HistIPList},
  {"CO_GetIRIDByELSID", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIRIDByELSID},
  {"CO_ViewIR", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ViewIR},
  {"CO_GetConfig_PrdPlanList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_PrdPlanList},
  {"CO_Get_PrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_PrdPlan},
  {"CO_Get_JetFanList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_JetFanList},
  {"CO_GetConfig_SchPrdPlanList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SchPrdPlanList},
  {"CO_Get_SchPrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SchPrdPlan},
  {"CO_Get_ResPrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_ResPrdPlan},
  {"CO_Add_PrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_PrdPlan},
  {"CO_Modify_PrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_PrdPlan},
  {"CO_Delete_PrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_PrdPlan},
  {"CO_Add_SchedulePrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_SchedulePrdPlan},
  {"CO_Modify_SchedulePrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_SchedulePrdPlan},
  {"CO_Delete_SchedulePrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_SchedulePrdPlan},
  {"CO_Add_ResponsePrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_ResponsePrdPlan},
  {"CO_Modify_ResponsePrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_ResponsePrdPlan},
  {"CO_Delete_ResponsePrdPlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_ResponsePrdPlan},
  {"CO_PrdPlan_Activate", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_PrdPlan_Activate},
  {"CO_PrdPlan_Release", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_PrdPlan_Release},
  {"CO_Get_FirePlans", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_FirePlans},
  {"CO_Put_LockList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Put_LockList},
  {"CO_View_Cmd_Log", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_View_Cmd_Log},
  {"CO_Upload_Ope_Cmd_Log", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_Ope_Cmd_Log},
  {"CO_Upload_Eqp_Cmd_Log", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_Eqp_Cmd_Log},
  {"CO_Upload_Ir_Cmd_Log", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_Ir_Cmd_Log},
  {"CO_Upload_PP_Cmd_Log", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_PP_Cmd_Log},
  {"CO_User_Login", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_User_Login},
  {"CO_User_Logout", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_User_Logout},
  {"CO_Get_CurrentZoneIwUserInfo", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_CurrentZoneIwUserInfo},
  {"CO_Force_User_Logout", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Force_User_Logout},
  {"CO_Switch_TEM", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Switch_TEM},
  {"CO_Switch_IW_GIS", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Switch_IW_GIS},
  {"CO_Switch_to_PCM", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Switch_to_PCM},
  {"CO_Shutdown_OIM", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Shutdown_OIM},
  {"CO_Cmd_Log", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Cmd_Log},
  {"CO_Reload_OIE_Prop", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Reload_OIE_Prop},
  {"CO_DEM_Status", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_DEM_Status},
  {"CO_System_Status", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_System_Status},
  {"CO_Generate_FaxNo", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Generate_FaxNo},
  {"CO_StartT3", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_StartT3},
  {"CO_Get_AID_Status", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_AID_Status},
  {"CO_Set_AID_Status", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Set_AID_Status},
  {"CO_Get_Hist_EquipmentStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Hist_EquipmentStatus},
  {"CO_Get_IPList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_IPList},
  {"CO_Get_IPCmdList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_IPCmdList},
  {"CO_IPCmdStatusRefresh", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IPCmdStatusRefresh},
  {"CO_Get_APList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_APList},
  {"CO_Get_APCmdList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_APCmdList},
  {"CO_APCmdStatusRefresh", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_APCmdStatusRefresh},
  {"CO_AP_Activate", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_AP_Activate},
  {"CO_IP_Manual", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IP_Manual},
  {"CO_GetHistReadingAlarms", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistReadingAlarms},
  {"CO_GetIWPwdPolicy", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIWPwdPolicy},
  {"CO_WriteIWPwdPolicy", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_WriteIWPwdPolicy},
  {"CO_GetEway_Config_VMS_Lib", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEway_Config_VMS_Lib},
  {"CO_IW_MSG", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IW_MSG},
  {"CO_GetLandmark", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetLandmark},
  {"CO_UMH_SendEMASAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendEMASAlarm},
  {"CO_UMH_SendGLIDEAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendGLIDEAlarm},
  {"CO_UMH_SendOPEAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendOPEAlarm},
  {"CO_UMH_CancelSending", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CancelSending},
  {"CO_UMH_CallinAlarm_New_EMAS", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_EMAS},
  {"CO_UMH_CallinAlarm_New_GLIDE", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_GLIDE},
  {"CO_UMH_CallinAlarm_False", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_False},
  {"CO_UMH_CallinAlarm_Close", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_Close},
  {"CO_UMH_CurrentWorkOrder", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CurrentWorkOrder},
  {"CO_UMH_WorkOrderChildren", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_WorkOrderChildren},
  {"CO_UMH_HistWorkOrder72hr", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_HistWorkOrder72hr},
  {"CO_UMH_AnyWorkOrder", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_AnyWorkOrder},
  {"CO_UMH_HistWorkOrder", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_HistWorkOrder},
  {"CO_UMH_CurrentOPEStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CurrentOPEStatus},
  {"CO_UMH_Get_FailureClass", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_FailureClass},
  {"CO_UMH_Get_ProblemCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_ProblemCode},
  {"CO_UMH_Get_SignalInv", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_SignalInv},
  {"CO_UMH_Get_LaborCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_LaborCode},
  {"CO_UMH_Get_Contractor", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_Contractor},
  {"CO_UMH_Get_WO_Status", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_WO_Status},
  {"CO_UMH_WO_Priority", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_WO_Priority},
  {"CO_UMH_WO_Hierarchy", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_WO_Hierarchy},
  {"CO_CallinAlarm_Get_CallerOrigin", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Get_CallerOrigin},
  {"CO_Get_Eway_Ent_Ext_Desc", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Eway_Ent_Ext_Desc},
  {"CO_Get_GLIDE_Tech_Alarm_Desc", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_GLIDE_Tech_Alarm_Desc},
  {"CO_ConfirmDuplicate_Alarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ConfirmDuplicate_Alarm},
  {"CO_GetDuplicate_Alarms", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetDuplicate_Alarms},
  {"CO_GetKPEEqtStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetKPEEqtStatus},
  {"CO_Get_KPECamList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_KPECamList},
  {"CO_CallinAlarm_New_JEye", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_New_JEye},
  {"CO_CallinAlarm_Update_PMCS", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_PMCS},
  {"CO_CallinAlarm_Update_Fire", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_Fire},
  {"CO_CallinAlarm_Update_Threshold", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_Threshold},
  {"CO_UMH_SendJEyeAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendJEyeAlarm},
  {"CO_UMH_SendPMCSAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendPMCSAlarm},
  {"CO_UMH_SendFireAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendFireAlarm},
  {"CO_UMH_SendThresholdAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendThresholdAlarm},
  {"CO_Config_SendExtLink", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Config_SendExtLink},
  {"CO_Get_SendExtLink", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SendExtLink},
  {"CO_GetJEyeEquipmentList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetJEyeEquipmentList},
  {"CO_GetIRIDByELSID_KPE", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIRIDByELSID_KPE},
  {"CO_CallinAlarm_New_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_New_ST},
  {"CO_UMH_SendSTAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendSTAlarm},
  {"CO_CallinAlarm_Update_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_ST},
  {"CO_UMH_SendSTReadingAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendSTReadingAlarm},
  {"CO_GetEMASTunnelVMSEqtList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEMASTunnelVMSEqtList},
  {"CO_GetConfig_ITSPicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_ITSPicCode},
  {"CO_Add_ITSPicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_ITSPicCode},
  {"CO_Modify_ITSPicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_ITSPicCode},
  {"CO_Delete_ITSPicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_ITSPicCode},
  {"CO_Get_EquipmentList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EquipmentList},
  {"CO_Get_EqtStatus_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtStatus_ST},
  {"CO_Get_ST_Default_VMS_Color", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_ST_Default_VMS_Color},
  {"CO_Get_VMSLibrary_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSLibrary_ST},
  {"CO_UpdateList_VMSLibrary_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_VMSLibrary_ST},
  {"CO_Get_TaggedEqtList_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TaggedEqtList_ST},
  {"CO_Get_RBBIMessageList_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_RBBIMessageList_ST},
  {"CO_IR_ClearFirePlan", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_ClearFirePlan},
  {"CO_ST_Remote_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ST_Remote_Ctrl},
  {"CO_ST_Remote_Ctrl_Tagging", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ST_Remote_Ctrl_Tagging},
  {"CO_ST_Default_Remote_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ST_Default_Remote_Ctrl},
  {"CO_GetConfig_EwayVmsCate", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_EwayVmsCate},
  {"CO_Get_FirePlans_ST", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_FirePlans_ST},
  {"CO_GetEMASNoRTStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEMASNoRTStatus},
  {"CO_EMASNoRTAck", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMASNoRTAck},
  {"CO_JunctionIR_New", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_New},
  {"CO_JunctionIR_Update", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Update},
  {"CO_JunctionIR_Closure", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Closure},
  {"CO_JunctionIR_Hist_Update", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Hist_Update},
  {"CO_JunctionIR_Get", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Get},
  {"CO_GetVMSTemplateList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVMSTemplateList},
  {"CO_GetEac_Config_VMS_Lib", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEac_Config_VMS_Lib},
  {"CO_GetPgs_Config_VMS_Lib", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetPgs_Config_VMS_Lib},
  {"CO_GetVMS1Library", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVMS1Library},
  {"CO_GetVMS2Library", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVMS2Library},
  {"CO_GetCVMSLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCVMSLibrary},
  {"CO_GetRVMSLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetRVMSLibrary},
  {"CO_UpdateListVMS1Library", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListVMS1Library},
  {"CO_UpdateListVMS2Library", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListVMS2Library},
  {"CO_UpdateListCVMSLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListCVMSLibrary},
  {"CO_UpdateListRVMSLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListRVMSLibrary},
  {"CO_Get_VMSDefMsg_By_RoadCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSDefMsg_By_RoadCode},
  {"CO_GetEAEquipmentList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEAEquipmentList},
  {"CO_GetPGSEquipmentList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetPGSEquipmentList},
  {"CO_GetConfigEAEquipMapping", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfigEAEquipMapping},
  {"CO_GetEAEqtStatus", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEAEqtStatus},
  {"CO_UMH_CallinAlarm_New_EA", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_EA},
  {"CO_UMH_SendEAAlarm", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendEAAlarm},
  {"CO_EA_Remote_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EA_Remote_Ctrl},
  {"CO_EA_Remote_Ctrl_Tagging", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EA_Remote_Ctrl_Tagging},
  {"CO_GetAlertSnapshot", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetAlertSnapshot},
  {"CO_GetEndPointCorridorID", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEndPointCorridorID},
  {"CO_EA_Default_VMSMSG_Set", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EA_Default_VMSMSG_Set},
  {"CO_GetItptEquipmentList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetItptEquipmentList},
  {"CO_UMH_CallinAlarm_New_Itpt", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_Itpt},
  {"CO_Messenger_GetOnlineUserList", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Messenger_GetOnlineUserList},
  {"CO_Messenger_SendMessage", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Messenger_SendMessage},
  {"CO_Messenger_GetLog", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Messenger_GetLog},
  {"CO_GetVmsTemplateConfig", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVmsTemplateConfig},
  {"CO_Restart_Visinotify", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Restart_Visinotify},
  {"CO_GetEmasImageSnapshot", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEmasImageSnapshot},
  {"CO_GetTIPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTIPLibrary},
  {"CO_GetTEPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTEPLibrary},
  {"CO_GetTTPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTTPLibrary},
  {"CO_GetTSPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTSPLibrary},
  {"CO_GetTICLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTICLibrary},
  {"CO_UpdateListTIPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTIPLibrary},
  {"CO_UpdateListTEPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTEPLibrary},
  {"CO_UpdateListTTPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTTPLibrary},
  {"CO_UpdateListTSPLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTSPLibrary},
  {"CO_UpdateListTICLibrary", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTICLibrary},
  {"CO_GetEmasToggleDuration", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEmasToggleDuration},
  {"CO_SetEmasToggleDuration", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_SetEmasToggleDuration},
  {"CO_EMAS_Full_Graphic_Remote_Ctrl", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Full_Graphic_Remote_Ctrl},
  {"CO_Update_Event_Count", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Update_Event_Count},
  {"CO_Inform_Issue_Login", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Inform_Issue_Login},
  {"CO_GetConfig_IRSpeedBand", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IRSpeedBand},
  {"CO_GetConfig_IRSpeedPicCode", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IRSpeedPicCode},
  {"CO_Get_IRSpeed", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_IRSpeed},
  {"CO_Get_AllIRSpeed", POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_AllIRSpeed}
};

POA_itransport::oim::oie::corba::IW_OIE_Interface::IW_OIE_Interface() {}
POA_itransport::oim::oie::corba::IW_OIE_Interface::~IW_OIE_Interface() {}

const ::CORBA::TypeInfo POA_itransport::oim::oie::corba::IW_OIE_Interface::_skel_info(
 "itransport::oim::oie::corba::IW_OIE_Interface", NULL, (::CORBA::ULong) 312,
 _sk_itransport_oim_oie_corba_IW_OIE_Interface_methods         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::oim::oie::corba::IW_OIE_Interface::_type_info() const {
  return &_skel_info;
}

itransport::oim::oie::corba::IW_OIE_Interface_ptr POA_itransport::oim::oie::corba::IW_OIE_Interface::_this() {
  return (itransport::oim::oie::corba::IW_OIE_Interface *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::oim::oie::corba::IW_OIE_Interface::_desc()));
}

void *POA_itransport::oim::oie::corba::IW_OIE_Interface::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::oim::oie::corba::IW_OIE_Interface * POA_itransport::oim::oie::corba::IW_OIE_Interface::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::oim::oie::corba::IW_OIE_Interface*)NULL;
  } else {
    return (IW_OIE_Interface*)_obj->_safe_narrow(_skel_info);
  }
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IWUser (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IWUserConfigStructSeq_var _local_iw_user_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_IWUser( _local_iw_user_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_iw_user_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IWFunc (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IWFuncConfigStructSeq_var _local_iw_func_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_IWFunc( _local_iw_func_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_iw_func_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IWUserProfile (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IWUserProfileConfigStructSeq_var _local_profile_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_IWUserProfile( _local_profile_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_profile_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_IWUser (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::IWUserConfigStruct_var _local_iw_user_info;
    _vistrm >> _local_userid;

  _vistrm >> _local_iw_user_info;
::CORBA::Long _ret = _impl->CO_Add_IWUser( _local_userid.in(),  _local_iw_user_info);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_IWUser (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::IWUserConfigStruct_var _local_iw_user_info;
    _vistrm >> _local_userid;

  _vistrm >> _local_iw_user_info;
::CORBA::Long _ret = _impl->CO_Modify_IWUser( _local_userid.in(),  _local_iw_user_info);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_IWUser (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_iw_user_id;
    _vistrm >> _local_userid;

    _vistrm >> _local_iw_user_id;

::CORBA::Long _ret = _impl->CO_Delete_IWUser( _local_userid.in(),  _local_iw_user_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_IWUserProfile (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::IWUserProfileConfigStruct_var _local_profile_info;
    _vistrm >> _local_userid;

  _vistrm >> _local_profile_info;
::CORBA::Long _ret = _impl->CO_Add_IWUserProfile( _local_userid.in(),  _local_profile_info);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_IWUserProfile (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::IWUserProfileConfigStruct_var _local_profile_info;
    _vistrm >> _local_userid;

  _vistrm >> _local_profile_info;
::CORBA::Long _ret = _impl->CO_Modify_IWUserProfile( _local_userid.in(),  _local_profile_info);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_IWUserProfile (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_profile_id;
    _vistrm >> _local_userid;

    _vistrm >> _local_profile_id;

::CORBA::Long _ret = _impl->CO_Delete_IWUserProfile( _local_userid.in(),  _local_profile_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_TTDThreshold (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::TTDThresholdStructSeq_var _local_thrd_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_TTDThreshold( _local_thrd_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_thrd_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TTDThreshold (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_id;
  ::itransport::TTDThresholdStruct_var _local_thrd_lst;
    _vistrm >> _local_eqt_id;

::CORBA::Long _ret = _impl->CO_Get_TTDThreshold( _local_eqt_id.in(),  _local_thrd_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_thrd_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_TTDThreshold (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_eqt_id;
  ::itransport::TTDThresholdStruct_var _local_thrd;
    _vistrm >> _local_userid;

    _vistrm >> _local_eqt_id;

  _vistrm >> _local_thrd;
::CORBA::Long _ret = _impl->CO_Modify_TTDThreshold( _local_userid.in(),  _local_eqt_id.in(), 
                                                    _local_thrd);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetFactor_TTDThreshold (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Float _local_max_factor;
  ::CORBA::Float _local_min_factor;

::CORBA::Long _ret = _impl->CO_GetFactor_TTDThreshold( _local_max_factor,  _local_min_factor);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_max_factor;
  _ostrm << _local_min_factor;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSDefMsg (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_id;
  ::CORBA::String_var _local_def_msg;
    _vistrm >> _local_eqt_id;

::CORBA::Long _ret = _impl->CO_Get_VMSDefMsg( _local_eqt_id.in(),  _local_def_msg.out());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_def_msg;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSDefMsg_By_Eway (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_vms_type;
  ::CORBA::Short _local_eway_code;
  ::itransport::StringList_var _local_eqt_id_lst;
  ::itransport::StringList_var _local_def_msg_lst;
    _vistrm >> _local_vms_type;

    _vistrm >> _local_eway_code;

::CORBA::Long _ret = _impl->CO_Get_VMSDefMsg_By_Eway( _local_vms_type.in(),  _local_eway_code, 
                                                      _local_eqt_id_lst,  _local_def_msg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_id_lst;
  _ostrm << _local_def_msg_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_VMSDefMsg (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_eqt_id;
  ::CORBA::String_var _local_def_msg;
    _vistrm >> _local_userid;

    _vistrm >> _local_eqt_id;

    _vistrm >> _local_def_msg;

::CORBA::Long _ret = _impl->CO_Modify_VMSDefMsg( _local_userid.in(),  _local_eqt_id.in(), 
                                                 _local_def_msg.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_Recipients (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::RecipientStructSeq_var _local_recp_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_Recipients( _local_recp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_recp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_RecipientGroups (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::RecipientGroupStructSeq_var _local_grp_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_RecipientGroups( _local_grp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_grp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_RGMappings (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::RGMappingStructSeq_var _local_rg_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_RGMappings( _local_rg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_rg_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_Recipient (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::RecipientStruct_var _local_recp;
    _vistrm >> _local_userid;

  _vistrm >> _local_recp;
::CORBA::Long _ret = _impl->CO_Add_Recipient( _local_userid.in(),  _local_recp);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_Recipient (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::RecipientStruct_var _local_recp;
    _vistrm >> _local_userid;

  _vistrm >> _local_recp;
::CORBA::Long _ret = _impl->CO_Modify_Recipient( _local_userid.in(),  _local_recp);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_Recipient (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_recp_name;
    _vistrm >> _local_userid;

    _vistrm >> _local_recp_name;

::CORBA::Long _ret = _impl->CO_Delete_Recipient( _local_userid.in(),  _local_recp_name.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_RecipientGroup (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::RecipientGroupStruct_var _local_rg;
    _vistrm >> _local_userid;

  _vistrm >> _local_rg;
::CORBA::Long _ret = _impl->CO_Add_RecipientGroup( _local_userid.in(),  _local_rg);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_RecipientGroup (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_grp_id;
    _vistrm >> _local_userid;

    _vistrm >> _local_grp_id;

::CORBA::Long _ret = _impl->CO_Delete_RecipientGroup( _local_userid.in(),  _local_grp_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_RGMapping (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::RGMappingStructSeq_var _local_rg_lst;
    _vistrm >> _local_userid;

  _vistrm >> _local_rg_lst;

::CORBA::Long _ret = _impl->CO_UpdateList_RGMapping( _local_userid.in(),  _local_rg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_PicCode (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::PicCodeStructSeq_var _local_picc_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_PicCode( _local_picc_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_picc_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_PicCode (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::PicCodeStruct_var _local_picc;
    _vistrm >> _local_userid;

  _vistrm >> _local_picc;
::CORBA::Long _ret = _impl->CO_Add_PicCode( _local_userid.in(),  _local_picc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_PicCode (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::PicCodeStruct_var _local_picc;
    _vistrm >> _local_userid;

  _vistrm >> _local_picc;
::CORBA::Long _ret = _impl->CO_Modify_PicCode( _local_userid.in(),  _local_picc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_PicCode (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_code_id;
    _vistrm >> _local_userid;

    _vistrm >> _local_code_id;

::CORBA::Long _ret = _impl->CO_Delete_PicCode( _local_userid.in(),  _local_code_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_VmsMsgCate (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::VMSMsgCateStructSeq_var _local_cate_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_VmsMsgCate( _local_cate_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cate_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TIDLibrary (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TID_Seq_var _local_tidseq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_Get_TIDLibrary( _local_eway_code,  _local_cate, 
                                               _local_tidseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tidseq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TMDLibrary (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TMD_Seq_var _local_tmdseq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_Get_TMDLibrary( _local_eway_code,  _local_cate, 
                                               _local_tmdseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tmdseq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TEDLibrary (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TED_Seq_var _local_tedseq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_Get_TEDLibrary( _local_eway_code,  _local_cate, 
                                               _local_tedseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tedseq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TTDLibrary (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TTD_Seq_var _local_ttdseq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_Get_TTDLibrary( _local_eway_code,  _local_cate, 
                                               _local_ttdseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ttdseq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_VMSCategory (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_cate_name;
  ::CORBA::Long _local_cate_lbl;
    _vistrm >> _local_userid;

    _vistrm >> _local_cate_name;

::CORBA::Long _ret = _impl->CO_Add_VMSCategory( _local_userid.in(),  _local_cate_name.in(), 
                                                _local_cate_lbl);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cate_lbl;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Rename_VMSCategory (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_cate_lbl;
  ::CORBA::String_var _local_cate_name;
    _vistrm >> _local_userid;

    _vistrm >> _local_cate_lbl;

    _vistrm >> _local_cate_name;

::CORBA::Long _ret = _impl->CO_Rename_VMSCategory( _local_userid.in(),  _local_cate_lbl, 
                                                   _local_cate_name.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_VMSCategory (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_cate_lbl;
    _vistrm >> _local_userid;

    _vistrm >> _local_cate_lbl;

::CORBA::Long _ret = _impl->CO_Delete_VMSCategory( _local_userid.in(),  _local_cate_lbl);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TIDLibrary (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TID_Seq_var _local_tidseq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_tidseq;

::CORBA::Long _ret = _impl->CO_UpdateList_TIDLibrary( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_tidseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TMDLibrary (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TMD_Seq_var _local_tmdseq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_tmdseq;

::CORBA::Long _ret = _impl->CO_UpdateList_TMDLibrary( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_tmdseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TEDLibrary (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TED_Seq_var _local_tedseq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_tedseq;

::CORBA::Long _ret = _impl->CO_UpdateList_TEDLibrary( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_tedseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_TTDLibrary (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TTD_Seq_var _local_ttdseq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_ttdseq;

::CORBA::Long _ret = _impl->CO_UpdateList_TTDLibrary( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_ttdseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Import_VMSLibrary (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::StringSeq_var _local_msg_lst;
    _vistrm >> _local_userid;

  _vistrm >> _local_msg_lst;

::CORBA::Long _ret = _impl->CO_Import_VMSLibrary( _local_userid.in(),  _local_msg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Export_VMSLibrary (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::StringSeq_var _local_msg_lst;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_Export_VMSLibrary( _local_userid.in(),  _local_msg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_msg_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_Eway (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EWayConfigStructSeq_var _local_eway_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_Eway( _local_eway_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eway_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_GlideRegion (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::RegionStructSeq_var _local_reg_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_GlideRegion( _local_reg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_reg_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_GlideSite (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::GlideSiteStructSeq_var _local_site_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_GlideSite( _local_site_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_site_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_EmasEquipMapping (void *_obj,
                                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                                        const char *_oper,
                                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EmasEqtLinkMappingStructSeq_var _local_wcs_link_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_EmasEquipMapping( _local_wcs_link_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_wcs_link_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_GlideDetLinkMapping (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_site_id;
  ::CORBA::Short _local_det_id;
  ::CORBA::Long _local_link_id;
    _vistrm >> _local_site_id;

    _vistrm >> _local_det_id;

::CORBA::Long _ret = _impl->CO_Get_GlideDetLinkMapping( _local_site_id,  _local_det_id, 
                                                        _local_link_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_link_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SaDetMapping (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::GlideSaDetMappingStructSeq_var _local_sa_det_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_SaDetMapping( _local_sa_det_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_sa_det_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_Zone (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::ZoneStructSeq_var _local_zone_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_Zone( _local_zone_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_zone_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_ZoneCoverage (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::ZoneCoverageSeq_var _local_zone_coverage_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_ZoneCoverage( _local_zone_coverage_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_zone_coverage_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtZone (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_id;
  ::CORBA::Octet _local_zone_id;
    _vistrm >> _local_eqt_id;

::CORBA::Long _ret = _impl->CO_Get_EqtZone( _local_eqt_id.in(),  _local_zone_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_zone_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_NodeZone (void *_obj,
                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                          const char *_oper,
                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_node_id;
  ::CORBA::Octet _local_zone_id;
    _vistrm >> _local_node_id;

::CORBA::Long _ret = _impl->CO_Get_NodeZone( _local_node_id,  _local_zone_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_zone_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_FireAreaList (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::StringList_var _local_fire_area_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_FireAreaList( _local_fire_area_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_fire_area_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_FireAreaPlanMapping (void *_obj,
                                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                                           const char *_oper,
                                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::FireAreaPlanMappingSeq_var _local_fire_area_plan_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_FireAreaPlanMapping( _local_fire_area_plan_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_fire_area_plan_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IrLabelData (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IR_Label _local_lbl_type;
  ::CORBA::Any_var _local_lbl_lst;
  {CORBA::ULong _temp; _vistrm >> _temp; _local_lbl_type = (::itransport::IR_Label)_temp;};

::CORBA::Long _ret = _impl->CO_GetConfig_IrLabelData( _local_lbl_type,  _local_lbl_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_lbl_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_IrLabelData (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::IR_Label _local_lbl_type;
  ::CORBA::Any_var _local_lbl_lst;
    _vistrm >> _local_userid;

  {CORBA::ULong _temp; _vistrm >> _temp; _local_lbl_type = (::itransport::IR_Label)_temp;};
    _vistrm >> _local_lbl_lst;

::CORBA::Long _ret = _impl->CO_UpdateList_IrLabelData( _local_userid.in(),  _local_lbl_type, 
                                                       _local_lbl_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_FaxTempl (void *_obj,
                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                          const char *_oper,
                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_templ_type;
  ::itransport::FaxIrItemStructSeq_var _local_fax_itm_lst;
    _vistrm >> _local_templ_type;

::CORBA::Long _ret = _impl->CO_Get_FaxTempl( _local_templ_type.in(),  _local_fax_itm_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_fax_itm_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Update_FaxTempl (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_templ_type;
  ::itransport::FaxIrItemStructSeq_var _local_fax_itm_lst;
    _vistrm >> _local_userid;

    _vistrm >> _local_templ_type;

  _vistrm >> _local_fax_itm_lst;

::CORBA::Long _ret = _impl->CO_Update_FaxTempl( _local_userid.in(),  _local_templ_type.in(), 
                                                _local_fax_itm_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_PTZLockStatus (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::StringSeq_var _local_eqt_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_PTZLockStatus( _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Set_PTZLockStatus (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_eqt_id;
  ::CORBA::Short _local_lock_stat;
    _vistrm >> _local_userid;

    _vistrm >> _local_eqt_id;

    _vistrm >> _local_lock_stat;

::CORBA::Long _ret = _impl->CO_Set_PTZLockStatus( _local_userid.in(),  _local_eqt_id.in(), 
                                                  _local_lock_stat);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_CyclePlans (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_region;
  ::CORBA::UShort _local_ss_no;
  ::itransport::CyclePlanStructSeq_var _local_cp_lst;
    _vistrm >> _local_region;

    _vistrm >> _local_ss_no;

::CORBA::Long _ret = _impl->CO_GetConfig_CyclePlans( _local_region.in(),  _local_ss_no, 
                                                     _local_cp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SplitPlans (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::UShort _local_site_id;
  ::itransport::SiteSplitPlanStruct_var _local_sp_lst;
    _vistrm >> _local_site_id;

::CORBA::Long _ret = _impl->CO_GetConfig_SplitPlans( _local_site_id,  _local_sp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_sp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_LinkPlans (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_region;
  ::CORBA::UShort _local_ss_no;
  ::itransport::LinkPlanStructSeq_var _local_lp_lst;
    _vistrm >> _local_region;

    _vistrm >> _local_ss_no;

::CORBA::Long _ret = _impl->CO_GetConfig_LinkPlans( _local_region.in(),  _local_ss_no, 
                                                    _local_lp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_lp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SiteOffsetPlans (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::UShort _local_site_id;
  ::itransport::SiteOffsetPlanStructSeq_var _local_site_op_lst;
    _vistrm >> _local_site_id;

::CORBA::Long _ret = _impl->CO_GetConfig_SiteOffsetPlans( _local_site_id,  _local_site_op_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_site_op_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SSOffsetPlans (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_region;
  ::CORBA::UShort _local_ss_no;
  ::itransport::SSOffsetPlanStructSeq_var _local_ss_op_lst;
    _vistrm >> _local_region;

    _vistrm >> _local_ss_no;

::CORBA::Long _ret = _impl->CO_GetConfig_SSOffsetPlans( _local_region.in(),  _local_ss_no, 
                                                        _local_ss_op_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ss_op_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_JEyeCamList (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::JEyeCamInfoStructSeq_var _local_eqt_lst;

::CORBA::Long _ret = _impl->CO_Get_JEyeCamList( _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtStatus (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_id;
  ::CORBA::Any_var _local_status;
  ::itransport::Equip_AckStatus_Seq_var _local_ackSeq;
    _vistrm >> _local_eqt_id;

::CORBA::Long _ret = _impl->CO_Get_EqtStatus( _local_eqt_id.in(),  _local_status, 
                                              _local_ackSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_status;
  _ostrm << _local_ackSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VideoMonitorList (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::VideoMonitorInfoStructSeq_var _local_eqt_lst;

::CORBA::Long _ret = _impl->CO_Get_VideoMonitorList( _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TaggedEqtList (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EMASEqtInfoStructSeq_var _local_eqt_lst;

::CORBA::Long _ret = _impl->CO_Get_TaggedEqtList( _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtTaggingStatus (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_id;
  ::itransport::Equip_Tagging_var _local_tagging_status;
    _vistrm >> _local_eqt_id;

::CORBA::Long _ret = _impl->CO_Get_EqtTaggingStatus( _local_eqt_id.in(),  _local_tagging_status);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tagging_status;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SitePlanStatus (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_siteId;
  ::itransport::SitePlan_Status _local_planStatus;
    _vistrm >> _local_siteId;

::CORBA::Long _ret = _impl->CO_Get_SitePlanStatus( _local_siteId,  _local_planStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_planStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SiteInventory (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_siteId;
  ::CORBA::String_var _local_tel_line_ref;
    _vistrm >> _local_siteId;

::CORBA::Long _ret = _impl->CO_Get_SiteInventory( _local_siteId,  _local_tel_line_ref.out());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tel_line_ref;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SitePhaseTime (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_siteId;
  ::itransport::StringList_var _local_phaseId_lst;
  ::itransport::LongList_var _local_phase_time;
    _vistrm >> _local_siteId;

::CORBA::Long _ret = _impl->CO_Get_SitePhaseTime( _local_siteId,  _local_phaseId_lst, 
                                                  _local_phase_time);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_phaseId_lst;
  _ostrm << _local_phase_time;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Remote_Ctrl (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_Id;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
  ::CORBA::String_var _local_NewValue;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_Id;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

    _vistrm >> _local_NewValue;

::CORBA::Long _ret = _impl->CO_EMAS_Remote_Ctrl( _local_User_ID.in(),  _local_Command_Id.in(), 
                                                 _local_EquipmentId.in(),  _local_ControlTypeCode.in(), 
                                                 _local_NewValue.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Remote_Ctrl_Tagging (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_Id;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
  ::CORBA::Short _local_NewValue;
  ::CORBA::String_var _local_Comments;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_Id;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

    _vistrm >> _local_NewValue;

    _vistrm >> _local_Comments;

::CORBA::Long _ret = _impl->CO_EMAS_Remote_Ctrl_Tagging( _local_User_ID.in(),  _local_Command_Id.in(), 
                                                         _local_EquipmentId.in(), 
                                                         _local_ControlTypeCode.in(), 
                                                         _local_NewValue,  _local_Comments.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Default_Remote_Ctrl (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_Id;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_Id;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

::CORBA::Long _ret = _impl->CO_EMAS_Default_Remote_Ctrl( _local_User_ID.in(),  _local_Command_Id.in(), 
                                                         _local_EquipmentId.in(), 
                                                         _local_ControlTypeCode.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Strategy_Ctrl (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
  ::CORBA::String_var _local_NewValue;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

    _vistrm >> _local_NewValue;

::CORBA::Long _ret = _impl->CO_EMAS_Strategy_Ctrl( _local_User_ID.in(),  _local_EquipmentId.in(), 
                                                   _local_ControlTypeCode.in(), 
                                                   _local_NewValue.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Avalanche_Filter (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_Id;
  ::CORBA::String_var _local_Command_Id;
  ::itransport::AvalanchFilterStruct _local_filter;
    _vistrm >> _local_User_Id;

    _vistrm >> _local_Command_Id;

  _vistrm >> _local_filter;
::CORBA::Long _ret = _impl->CO_EMAS_Avalanche_Filter( _local_User_Id.in(),  _local_Command_Id.in(), 
                                                      _local_filter);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_AvalancheFilter (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::AvalanchFilterStruct _local_filter;
::CORBA::Long _ret = _impl->CO_Get_AvalancheFilter( _local_filter);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_filter;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetCycleTime (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::UShort _local_cycleTime;
  ::CORBA::UShort _local_lockTime;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

    _vistrm >> _local_cycleTime;

    _vistrm >> _local_lockTime;

::CORBA::UShort _ret = _impl->CO_GLIDE_SetCycleTime( _local_userid.in(),  _local_siteId, 
                                                     _local_cycleTime,  _local_lockTime);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearCycleTimeLock (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_ClearCycleTimeLock( _local_userid.in(), 
                                                           _local_siteId);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetSplitPlan (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::UShort _local_splitPlan;
  ::CORBA::UShort _local_lockTime;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

    _vistrm >> _local_splitPlan;

    _vistrm >> _local_lockTime;

::CORBA::UShort _ret = _impl->CO_GLIDE_SetSplitPlan( _local_userid.in(),  _local_siteId, 
                                                     _local_splitPlan,  _local_lockTime);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearSplitPlanLock (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_ClearSplitPlanLock( _local_userid.in(), 
                                                           _local_siteId);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetLinkPlan (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::UShort _local_linkPlan;
  ::CORBA::UShort _local_offset;
  ::CORBA::UShort _local_lockTime;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

    _vistrm >> _local_linkPlan;

    _vistrm >> _local_offset;

    _vistrm >> _local_lockTime;

::CORBA::UShort _ret = _impl->CO_GLIDE_SetLinkPlan( _local_userid.in(),  _local_siteId, 
                                                    _local_linkPlan,  _local_offset, 
                                                    _local_lockTime);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearLinkPlanLock (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_ClearLinkPlanLock( _local_userid.in(),  _local_siteId);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetMD (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::UShort _local_select;
  ::CORBA::UShort _local_lockTime;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

    _vistrm >> _local_select;

    _vistrm >> _local_lockTime;

::CORBA::UShort _ret = _impl->CO_GLIDE_SetMD( _local_userid.in(),  _local_siteId, 
                                              _local_select,  _local_lockTime);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearMDLock (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_ClearMDLock( _local_userid.in(),  _local_siteId);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetActivePhaseSplit (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::Char _local_phaseId;
  ::CORBA::Short _local_splitChange;
  ::CORBA::UShort _local_changeType;
  ::CORBA::UShort _local_lockTime;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

    _vistrm >> _local_phaseId;

    _vistrm >> _local_splitChange;

    _vistrm >> _local_changeType;

    _vistrm >> _local_lockTime;

::CORBA::UShort _ret = _impl->CO_GLIDE_SetActivePhaseSplit( _local_userid.in(), 
                                                            _local_siteId,  _local_phaseId, 
                                                            _local_splitChange, 
                                                            _local_changeType, 
                                                            _local_lockTime);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearActivePhaseSplitLock (void *_obj,
                                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                                             const char *_oper,
                                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_ClearActivePhaseSplitLock( _local_userid.in(), 
                                                                  _local_siteId);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_SetOffsetPlan (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::UShort _local_offsetPlan;
  ::CORBA::UShort _local_lockTime;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

    _vistrm >> _local_offsetPlan;

    _vistrm >> _local_lockTime;

::CORBA::UShort _ret = _impl->CO_GLIDE_SetOffsetPlan( _local_userid.in(),  _local_siteId, 
                                                      _local_offsetPlan,  _local_lockTime);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_ClearOffsetPlanLock (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_ClearOffsetPlanLock( _local_userid.in(), 
                                                            _local_siteId);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteFullStatus (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SiteFullStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSiteFullStatus( _local_userid.in(),  _local_siteId, 
                                                          _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteSummaryStatus (void *_obj,
                                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                                        const char *_oper,
                                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SiteSummaryStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSiteSummaryStatus( _local_userid.in(), 
                                                             _local_siteId,  _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteAlarmStatus (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SiteAlarmStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSiteAlarmStatus( _local_userid.in(), 
                                                           _local_siteId,  _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSitePhaseStatus (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SitePhaseStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSitePhaseStatus( _local_userid.in(), 
                                                           _local_siteId,  _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSitePlanStatus (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SitePlanStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSitePlanStatus( _local_userid.in(),  _local_siteId, 
                                                          _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteFlagsStatus (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SiteFlagsStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSiteFlagsStatus( _local_userid.in(), 
                                                           _local_siteId,  _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteSignalGroupStatus (void *_obj,
                                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                                            const char *_oper,
                                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::itransport::SiteSignalGroupStatusStruct _local_siteStatus;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSiteSignalGroupStatus( _local_userid.in(), 
                                                                 _local_siteId, 
                                                                 _local_siteStatus);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_siteStatus;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GLIDE_GetSiteCycleTimeStatus (void *_obj,
                                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                                          const char *_oper,
                                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_siteId;
  ::CORBA::UShort _local_nomCl;
  ::CORBA::UShort _local_reqCl;
    _vistrm >> _local_userid;

    _vistrm >> _local_siteId;

::CORBA::UShort _ret = _impl->CO_GLIDE_GetSiteCycleTimeStatus( _local_userid.in(), 
                                                               _local_siteId,  _local_nomCl, 
                                                               _local_reqCl);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_nomCl;
  _ostrm << _local_reqCl;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_APS_Change_Limit (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_limit;

::CORBA::Long _ret = _impl->CO_Get_APS_Change_Limit( _local_limit);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_limit;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Lock_Duration (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_minutes;

::CORBA::Long _ret = _impl->CO_Get_Lock_Duration( _local_minutes);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_minutes;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Action_List (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_regionID;
  ::itransport::StringSeq_var _local_act_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_regionID;

::CORBA::Long _ret = _impl->CO_Get_Action_List( _local_userid.in(),  _local_regionID.in(), 
                                                _local_act_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_act_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Command_List (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_actionID;
  ::itransport::StringSeq_var _local_cmd_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_actionID;

::CORBA::Long _ret = _impl->CO_Get_Command_List( _local_userid.in(),  _local_actionID.in(), 
                                                 _local_cmd_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cmd_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentTechAlarms (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::Tech_Alarm_Seq_var _local_alarm_lst;

::CORBA::Long _ret = _impl->CO_GetCurrentTechAlarms( _local_alarm_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_alarm_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TechAlarm_Ack (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alarmID;
    _vistrm >> _local_userid;

    _vistrm >> _local_alarmID;

::CORBA::Long _ret = _impl->CO_TechAlarm_Ack( _local_userid.in(),  _local_alarmID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TechAlarm_Clear (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alarmID;
    _vistrm >> _local_userid;

    _vistrm >> _local_alarmID;

::CORBA::Long _ret = _impl->CO_TechAlarm_Clear( _local_userid.in(),  _local_alarmID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ReadingAlarm_Clear (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alarmID;
    _vistrm >> _local_userid;

    _vistrm >> _local_alarmID;

::CORBA::Long _ret = _impl->CO_ReadingAlarm_Clear( _local_userid.in(),  _local_alarmID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TechAlarm_False (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alarmID;
    _vistrm >> _local_userid;

    _vistrm >> _local_alarmID;

::CORBA::Long _ret = _impl->CO_TechAlarm_False( _local_userid.in(),  _local_alarmID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentReadingAlarms (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::Reading_Alarm_Seq_var _local_alarm_lst;

::CORBA::Long _ret = _impl->CO_GetCurrentReadingAlarms( _local_alarm_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_alarm_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Reading_Alarm_Ack (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alarmID;
    _vistrm >> _local_userid;

    _vistrm >> _local_alarmID;

::CORBA::Long _ret = _impl->CO_Reading_Alarm_Ack( _local_userid.in(),  _local_alarmID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistTechAlarms (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_AlarmSource;
  ::CORBA::LongLong _local_StartDate;
  ::CORBA::LongLong _local_EndDate;
  ::itransport::Tech_Alarm_Seq_var _local_alarm_lst;
    _vistrm >> _local_AlarmSource;

    _vistrm >> _local_StartDate;

    _vistrm >> _local_EndDate;

::CORBA::Long _ret = _impl->CO_GetHistTechAlarms( _local_AlarmSource.in(),  _local_StartDate, 
                                                  _local_EndDate,  _local_alarm_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_alarm_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_EmasTechAlarmDesc (void *_obj,
                                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                                         const char *_oper,
                                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EmasTechAlarmDescStructSeq_var _local_eta_desc_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_EmasTechAlarmDesc( _local_eta_desc_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eta_desc_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_GlideTechAlarmDesc (void *_obj,
                                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                                          const char *_oper,
                                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::GlideTechAlarmDescStructSeq_var _local_eta_desc_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_GlideTechAlarmDesc( _local_eta_desc_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eta_desc_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentTrafficAlerts (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::Traffic_Alert_Seq_var _local_alert_lst;

::CORBA::Long _ret = _impl->CO_GetCurrentTrafficAlerts( _local_alert_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_alert_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_TrafficAlert_Ack (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alertID;
  ::CORBA::Char _local_qualif;
    _vistrm >> _local_userid;

    _vistrm >> _local_alertID;

    _vistrm >> _local_qualif;

::CORBA::Long _ret = _impl->CO_TrafficAlert_Ack( _local_userid.in(),  _local_alertID.in(), 
                                                 _local_qualif);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistTrafficAlerts (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_AlertSource;
  ::CORBA::LongLong _local_StartDate;
  ::CORBA::LongLong _local_EndDate;
  ::itransport::Traffic_Alert_Seq_var _local_alert_lst;
    _vistrm >> _local_AlertSource;

    _vistrm >> _local_StartDate;

    _vistrm >> _local_EndDate;

::CORBA::Long _ret = _impl->CO_GetHistTrafficAlerts( _local_AlertSource.in(),  _local_StartDate, 
                                                     _local_EndDate,  _local_alert_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_alert_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ViewTrafficAlert (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alertID;
  ::CORBA::String_var _local_monID;
    _vistrm >> _local_userid;

    _vistrm >> _local_alertID;

    _vistrm >> _local_monID;

::CORBA::Long _ret = _impl->CO_ViewTrafficAlert( _local_userid.in(),  _local_alertID.in(), 
                                                 _local_monID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_New (void *_obj,
                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                    const char *_oper,
                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_var _local_ir;
    _vistrm >> _local_userid;

  _vistrm >> _local_ir;
::CORBA::Long _ret = _impl->CO_IR_New( _local_userid.in(),  _local_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Hist_Update (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_var _local_ir;
    _vistrm >> _local_userid;

  _vistrm >> _local_ir;
::CORBA::Long _ret = _impl->CO_IR_Hist_Update( _local_userid.in(),  _local_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Update (void *_obj,
                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                       const char *_oper,
                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_var _local_ir;
  ::CORBA::Short _local_changed_part;
    _vistrm >> _local_userid;

  _vistrm >> _local_ir;
    _vistrm >> _local_changed_part;

::CORBA::Long _ret = _impl->CO_IR_Update( _local_userid.in(),  _local_ir,  _local_changed_part);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Closure (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_var _local_ir;
  ::CORBA::Short _local_changed_part;
    _vistrm >> _local_userid;

  _vistrm >> _local_ir;
    _vistrm >> _local_changed_part;

::CORBA::Long _ret = _impl->CO_IR_Closure( _local_userid.in(),  _local_ir,  _local_changed_part);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Finish (void *_obj,
                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                       const char *_oper,
                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_IR_Finish( _local_userid.in(),  _local_irID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_Delete (void *_obj,
                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                       const char *_oper,
                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_IR_Delete( _local_userid.in(),  _local_irID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_RemoveFromWeb (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_IR_RemoveFromWeb( _local_userid.in(),  _local_irID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IP_Activate (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
  ::CORBA::Long _local_ipID;
  ::CORBA::String_var _local_execID;
  ::itransport::IPCmdList_var _local_cmd_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

    _vistrm >> _local_ipID;

    _vistrm >> _local_execID;

  _vistrm >> _local_cmd_list;

::CORBA::Long _ret = _impl->CO_IP_Activate( _local_userid.in(),  _local_irID,  _local_ipID, 
                                            _local_execID.in(),  _local_cmd_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIR (void *_obj,
                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                   const char *_oper,
                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
  ::itransport::Itpt_IR_var _local_ir;
  ::CORBA::Boolean _local_edit_flag;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_GetIR( _local_userid.in(),  _local_irID,  _local_ir, 
                                      _local_edit_flag);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir;
  _ostrm << _local_edit_flag;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ReleaseIR (void *_obj,
                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                       const char *_oper,
                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_ReleaseIR( _local_userid.in(),  _local_irID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentIRList (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::Itpt_IR_Seq_var _local_ir_list;

::CORBA::Long _ret = _impl->CO_GetCurrentIRList( _local_ir_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCurrentIRUser (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_current_userid;
  ::CORBA::Long _local_irID;
  ::CORBA::String_var _local_old_userid;
  ::CORBA::String_var _local_iwID;
    _vistrm >> _local_current_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_GetCurrentIRUser( _local_current_userid.in(),  _local_irID, 
                                                 _local_old_userid.out(),  _local_iwID.out());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_old_userid;
  _ostrm << _local_iwID;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistIRList (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::LongLong _local_start_date;
  ::CORBA::LongLong _local_end_date;
  ::itransport::Itpt_IR_Seq_var _local_ir_list;
    _vistrm >> _local_start_date;

    _vistrm >> _local_end_date;

::CORBA::Long _ret = _impl->CO_GetHistIRList( _local_start_date,  _local_end_date, 
                                              _local_ir_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistIRListByPlatNum (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_plat_num;
  ::CORBA::LongLong _local_start_date;
  ::CORBA::LongLong _local_end_date;
  ::itransport::Itpt_IR_Seq_var _local_ir_list;
    _vistrm >> _local_plat_num;

    _vistrm >> _local_start_date;

    _vistrm >> _local_end_date;

::CORBA::Long _ret = _impl->CO_GetHistIRListByPlatNum( _local_plat_num.in(),  _local_start_date, 
                                                       _local_end_date,  _local_ir_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistIR (void *_obj,
                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                       const char *_oper,
                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
  ::itransport::Itpt_IR_var _local_ir;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_GetHistIR( _local_userid.in(),  _local_irID,  _local_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistJunctionIR (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
  ::itransport::Itpt_IR_Seq_var _local_ir;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_GetHistJunctionIR( _local_userid.in(),  _local_irID, 
                                                  _local_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_HistIPList (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::itransport::IP_Struct_List_var _local_ip_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

::CORBA::Long _ret = _impl->CO_Get_HistIPList( _local_userid.in(),  _local_ir_id, 
                                               _local_ip_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ip_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIRIDByELSID (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_els_id;
    _vistrm >> _local_userid;

    _vistrm >> _local_els_id;

::CORBA::Long _ret = _impl->CO_GetIRIDByELSID( _local_userid.in(),  _local_els_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ViewIR (void *_obj,
                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                    const char *_oper,
                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_IRID;
  ::CORBA::String_var _local_monID;
    _vistrm >> _local_userid;

    _vistrm >> _local_IRID;

    _vistrm >> _local_monID;

::CORBA::Long _ret = _impl->CO_ViewIR( _local_userid.in(),  _local_IRID,  _local_monID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_PrdPlanList (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_pp_type;
  ::CORBA::Short _local_pp_zone;
  ::CORBA::Short _local_fire_mode;
  ::CORBA::Short _local_activation_flag;
  ::itransport::PrdPlanHeaderStructSeq_var _local_pp_lst;
    _vistrm >> _local_pp_type;

    _vistrm >> _local_pp_zone;

    _vistrm >> _local_fire_mode;

    _vistrm >> _local_activation_flag;

::CORBA::Long _ret = _impl->CO_GetConfig_PrdPlanList( _local_pp_type,  _local_pp_zone, 
                                                      _local_fire_mode,  _local_activation_flag, 
                                                      _local_pp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_pp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_PrdPlan (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_PPId;
  ::itransport::PrdPlanStruct_var _local_pp;
    _vistrm >> _local_PPId;

::CORBA::Long _ret = _impl->CO_Get_PrdPlan( _local_PPId,  _local_pp);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_pp;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_JetFanList (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EMJetFanListSeq_var _local_jflist;

::CORBA::Long _ret = _impl->CO_Get_JetFanList( _local_jflist);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_jflist;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_SchPrdPlanList (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::SchedulePrdPlanStructSeq_var _local_sch_pp_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_SchPrdPlanList( _local_sch_pp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_sch_pp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SchPrdPlan (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_PPId;
  ::itransport::SchedulePrdPlanStructSeq_var _local_sch_pp_lst;
    _vistrm >> _local_PPId;

::CORBA::Long _ret = _impl->CO_Get_SchPrdPlan( _local_PPId,  _local_sch_pp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_sch_pp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_ResPrdPlan (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_PPId;
  ::itransport::ResponsePrdPlanStructSeq_var _local_res_pp_lst;
    _vistrm >> _local_PPId;

::CORBA::Long _ret = _impl->CO_Get_ResPrdPlan( _local_PPId,  _local_res_pp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_res_pp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_PrdPlan (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::PrdPlanStruct_var _local_pp;
  ::CORBA::Long _local_pp_id;
  ::CORBA::Long _local_external_id;
    _vistrm >> _local_userid;

  _vistrm >> _local_pp;

::CORBA::Long _ret = _impl->CO_Add_PrdPlan( _local_userid.in(),  _local_pp,  _local_pp_id, 
                                            _local_external_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_pp_id;
  _ostrm << _local_external_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_PrdPlan (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::PrdPlanStruct_var _local_pp;
    _vistrm >> _local_userid;

  _vistrm >> _local_pp;
::CORBA::Long _ret = _impl->CO_Modify_PrdPlan( _local_userid.in(),  _local_pp);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_PrdPlan (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_PP_ID;
    _vistrm >> _local_userid;

    _vistrm >> _local_PP_ID;

::CORBA::Long _ret = _impl->CO_Delete_PrdPlan( _local_userid.in(),  _local_PP_ID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_SchedulePrdPlan (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::SchedulePrdPlanStruct _local_sch_pp;
  ::CORBA::Long _local_sch_id;
    _vistrm >> _local_userid;

  _vistrm >> _local_sch_pp;

::CORBA::Long _ret = _impl->CO_Add_SchedulePrdPlan( _local_userid.in(),  _local_sch_pp, 
                                                    _local_sch_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_sch_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_SchedulePrdPlan (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::SchedulePrdPlanStruct _local_sch_pp;
    _vistrm >> _local_userid;

  _vistrm >> _local_sch_pp;
::CORBA::Long _ret = _impl->CO_Modify_SchedulePrdPlan( _local_userid.in(),  _local_sch_pp);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_SchedulePrdPlan (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ScheduleID;
    _vistrm >> _local_userid;

    _vistrm >> _local_ScheduleID;

::CORBA::Long _ret = _impl->CO_Delete_SchedulePrdPlan( _local_userid.in(),  _local_ScheduleID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_ResponsePrdPlan (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::ResponsePrdPlanStruct_var _local_res_pp;
  ::CORBA::Long _local_res_id;
    _vistrm >> _local_userid;

  _vistrm >> _local_res_pp;

::CORBA::Long _ret = _impl->CO_Add_ResponsePrdPlan( _local_userid.in(),  _local_res_pp, 
                                                    _local_res_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_res_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_ResponsePrdPlan (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::ResponsePrdPlanStruct_var _local_res_pp;
    _vistrm >> _local_userid;

  _vistrm >> _local_res_pp;
::CORBA::Long _ret = _impl->CO_Modify_ResponsePrdPlan( _local_userid.in(),  _local_res_pp);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_ResponsePrdPlan (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ResponseID;
    _vistrm >> _local_userid;

    _vistrm >> _local_ResponseID;

::CORBA::Long _ret = _impl->CO_Delete_ResponsePrdPlan( _local_userid.in(),  _local_ResponseID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_PrdPlan_Activate (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::PrdPlanHeaderStruct_var _local_plan;
  ::CORBA::String_var _local_execID;
  ::CORBA::Long _local_fireAreaID;
    _vistrm >> _local_userid;

  _vistrm >> _local_plan;
    _vistrm >> _local_execID;

    _vistrm >> _local_fireAreaID;

::CORBA::Long _ret = _impl->CO_PrdPlan_Activate( _local_userid.in(),  _local_plan, 
                                                 _local_execID.in(),  _local_fireAreaID);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_PrdPlan_Release (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::PrdPlanHeaderStruct_var _local_plan;
  ::CORBA::String_var _local_execID;
    _vistrm >> _local_userid;

  _vistrm >> _local_plan;
    _vistrm >> _local_execID;

::CORBA::Long _ret = _impl->CO_PrdPlan_Release( _local_userid.in(),  _local_plan, 
                                                _local_execID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_FirePlans (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_fire_area_id;
  ::CORBA::Short _local_activation_flag;
  ::itransport::PrdPlanStructSeq_var _local_pp_lst;
    _vistrm >> _local_fire_area_id;

    _vistrm >> _local_activation_flag;

::CORBA::Long _ret = _impl->CO_Get_FirePlans( _local_fire_area_id,  _local_activation_flag, 
                                              _local_pp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_pp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Put_LockList (void *_obj,
                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                          const char *_oper,
                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iwID;
  ::itransport::LockListStructSeq_var _local_lock_list;
    _vistrm >> _local_iwID;

  _vistrm >> _local_lock_list;

::CORBA::Long _ret = _impl->CO_Put_LockList( _local_iwID.in(),  _local_lock_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_View_Cmd_Log (void *_obj,
                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                          const char *_oper,
                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::LongLong _local_start_date;
  ::CORBA::LongLong _local_end_date;
  ::CORBA::String_var _local_user_id;
  ::CORBA::String_var _local_type;
  ::itransport::HistCmdLogForViewingSeq_var _local_cmd_log;
    _vistrm >> _local_start_date;

    _vistrm >> _local_end_date;

    _vistrm >> _local_user_id;

    _vistrm >> _local_type;

::CORBA::Long _ret = _impl->CO_View_Cmd_Log( _local_start_date,  _local_end_date, 
                                             _local_user_id.in(),  _local_type.in(), 
                                             _local_cmd_log);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cmd_log;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_Ope_Cmd_Log (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::HistOpeCmdLogStructSeq_var _local_cmd_log;
  _vistrm >> _local_cmd_log;

::CORBA::Long _ret = _impl->CO_Upload_Ope_Cmd_Log( _local_cmd_log);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_Eqp_Cmd_Log (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::HistEqpCmdLogStructSeq_var _local_cmd_log;
  _vistrm >> _local_cmd_log;

::CORBA::Long _ret = _impl->CO_Upload_Eqp_Cmd_Log( _local_cmd_log);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_Ir_Cmd_Log (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::HistIrCmdLogStructSeq_var _local_cmd_log;
  _vistrm >> _local_cmd_log;

::CORBA::Long _ret = _impl->CO_Upload_Ir_Cmd_Log( _local_cmd_log);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Upload_PP_Cmd_Log (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::HistPPCmdLogStructSeq_var _local_cmd_log;
  _vistrm >> _local_cmd_log;

::CORBA::Long _ret = _impl->CO_Upload_PP_Cmd_Log( _local_cmd_log);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_User_Login (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::CORBA::String_var _local_user_id;
  ::itransport::OctetList_var _local_zone_id;
  ::CORBA::String_var _local_profile_id;
  ::CORBA::String_var _local_profile_desc;
  ::CORBA::Short _local_training_flag;
    _vistrm >> _local_iw_id;

    _vistrm >> _local_user_id;

  _vistrm >> _local_zone_id;

    _vistrm >> _local_profile_id;

    _vistrm >> _local_profile_desc;

    _vistrm >> _local_training_flag;

::CORBA::Long _ret = _impl->CO_User_Login( _local_iw_id.in(),  _local_user_id.in(), 
                                           _local_zone_id,  _local_profile_id.in(), 
                                           _local_profile_desc.in(),  _local_training_flag);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_User_Logout (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::CORBA::String_var _local_user_id;
    _vistrm >> _local_iw_id;

    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_User_Logout( _local_iw_id.in(),  _local_user_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_CurrentZoneIwUserInfo (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::ZoneIwUserInfoStructSeq_var _local_cur_ziu_lst;

::CORBA::Long _ret = _impl->CO_Get_CurrentZoneIwUserInfo( _local_cur_ziu_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cur_ziu_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Force_User_Logout (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_superuser_id;
  ::CORBA::String_var _local_user_id;
    _vistrm >> _local_superuser_id;

    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_Force_User_Logout( _local_superuser_id.in(),  _local_user_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Switch_TEM (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::Short _local_onoff;
    _vistrm >> _local_user_id;

    _vistrm >> _local_onoff;

::CORBA::Long _ret = _impl->CO_Switch_TEM( _local_user_id.in(),  _local_onoff);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Switch_IW_GIS (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::Short _local_onoff;
    _vistrm >> _local_user_id;

    _vistrm >> _local_onoff;

::CORBA::Long _ret = _impl->CO_Switch_IW_GIS( _local_user_id.in(),  _local_onoff);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Switch_to_PCM (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_Switch_to_PCM( _local_user_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Shutdown_OIM (void *_obj,
                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                          const char *_oper,
                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_Shutdown_OIM( _local_userid.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Cmd_Log (void *_obj,
                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                     const char *_oper,
                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_cmd_type;
  ::CORBA::String_var _local_cmd_detail;
    _vistrm >> _local_userid;

    _vistrm >> _local_cmd_type;

    _vistrm >> _local_cmd_detail;

::CORBA::Long _ret = _impl->CO_Cmd_Log( _local_userid.in(),  _local_cmd_type.in(), 
                                        _local_cmd_detail.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Reload_OIE_Prop (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_Reload_OIE_Prop( _local_userid.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_DEM_Status (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_DEM_Status( _local_userid.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_System_Status (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::System_Status_var _local_system_status;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_System_Status( _local_iw_id.in(),  _local_system_status);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_system_status;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Generate_FaxNo (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_Generate_FaxNo( _local_userid.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_StartT3 (void *_obj,
                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                     const char *_oper,
                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Boolean _local_start;
    _vistrm >> _local_userid;

    _vistrm >> _local_start;

::CORBA::Long _ret = _impl->CO_StartT3( _local_userid.in(),  _local_start);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_AID_Status (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Boolean _local_ewayFlag;
    _vistrm >> _local_userid;

    _vistrm >> _local_ewayFlag;

::CORBA::Long _ret = _impl->CO_Get_AID_Status( _local_userid.in(),  _local_ewayFlag);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Set_AID_Status (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Boolean _local_ewayFlag;
  ::CORBA::Boolean _local_status;
    _vistrm >> _local_userid;

    _vistrm >> _local_ewayFlag;

    _vistrm >> _local_status;

::CORBA::Long _ret = _impl->CO_Set_AID_Status( _local_userid.in(),  _local_ewayFlag, 
                                               _local_status);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Hist_EquipmentStatus (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::LongLong _local_startTime;
  ::CORBA::LongLong _local_endTime;
  ::itransport::His_Equip_Status_Seq_var _local_status;
    _vistrm >> _local_userid;

    _vistrm >> _local_startTime;

    _vistrm >> _local_endTime;

::CORBA::Long _ret = _impl->CO_Get_Hist_EquipmentStatus( _local_userid.in(),  _local_startTime, 
                                                         _local_endTime,  _local_status);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_status;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_IPList (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::itransport::IP_Struct_List_var _local_ip_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

::CORBA::Long _ret = _impl->CO_Get_IPList( _local_userid.in(),  _local_ir_id,  _local_ip_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ip_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_IPCmdList (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Long _local_ip_id;
  ::itransport::IPCmdList_var _local_cmd_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

    _vistrm >> _local_ip_id;

::CORBA::Long _ret = _impl->CO_Get_IPCmdList( _local_userid.in(),  _local_ir_id, 
                                              _local_ip_id,  _local_cmd_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cmd_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IPCmdStatusRefresh (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Long _local_ip_id;
  ::itransport::IPCmdList_var _local_cmd_list;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

    _vistrm >> _local_ip_id;

  _vistrm >> _local_cmd_list;

::CORBA::Long _ret = _impl->CO_IPCmdStatusRefresh( _local_userid.in(),  _local_ir_id, 
                                                   _local_ip_id,  _local_cmd_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cmd_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_APList (void *_obj,
                                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                                        const char *_oper,
                                                                        VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::itransport::AP_Struct_List_var _local_ap_list1;
  ::itransport::AP_Struct_List_var _local_ap_list2;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

::CORBA::Long _ret = _impl->CO_Get_APList( _local_userid.in(),  _local_ir_id,  _local_ap_list1, 
                                           _local_ap_list2);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ap_list1;
  _ostrm << _local_ap_list2;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_APCmdList (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Long _local_ap_id1;
  ::itransport::APCmdList_var _local_cmd_list1;
  ::CORBA::Long _local_ap_id2;
  ::itransport::APCmdList_var _local_cmd_list2;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

    _vistrm >> _local_ap_id1;

    _vistrm >> _local_ap_id2;

::CORBA::Long _ret = _impl->CO_Get_APCmdList( _local_userid.in(),  _local_ir_id, 
                                              _local_ap_id1,  _local_cmd_list1, 
                                              _local_ap_id2,  _local_cmd_list2);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cmd_list1;
  _ostrm << _local_cmd_list2;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_APCmdStatusRefresh (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Long _local_ap_id1;
  ::itransport::APCmdList_var _local_cmd_list1;
  ::CORBA::Long _local_ap_id2;
  ::itransport::APCmdList_var _local_cmd_list2;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

    _vistrm >> _local_ap_id1;

  _vistrm >> _local_cmd_list1;

    _vistrm >> _local_ap_id2;

  _vistrm >> _local_cmd_list2;

::CORBA::Long _ret = _impl->CO_APCmdStatusRefresh( _local_userid.in(),  _local_ir_id, 
                                                   _local_ap_id1,  _local_cmd_list1, 
                                                   _local_ap_id2,  _local_cmd_list2);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cmd_list1;
  _ostrm << _local_cmd_list2;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_AP_Activate (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::CORBA::String_var _local_exec_id;
  ::CORBA::Long _local_ap_id1;
  ::itransport::APCmdList_var _local_cmd_list1;
  ::CORBA::Long _local_ap_id2;
  ::itransport::APCmdList_var _local_cmd_list2;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

    _vistrm >> _local_exec_id;

    _vistrm >> _local_ap_id1;

  _vistrm >> _local_cmd_list1;

    _vistrm >> _local_ap_id2;

  _vistrm >> _local_cmd_list2;

::CORBA::Long _ret = _impl->CO_AP_Activate( _local_userid.in(),  _local_ir_id, 
                                            _local_exec_id.in(),  _local_ap_id1, 
                                            _local_cmd_list1,  _local_ap_id2,  _local_cmd_list2);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IP_Manual (void *_obj,
                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                       const char *_oper,
                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Boolean _local_manul;
    _vistrm >> _local_userid;

    _vistrm >> _local_ir_id;

    _vistrm >> _local_manul;

::CORBA::Long _ret = _impl->CO_IP_Manual( _local_userid.in(),  _local_ir_id,  _local_manul);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetHistReadingAlarms (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::LongLong _local_StartDate;
  ::CORBA::LongLong _local_EndDate;
  ::itransport::Reading_Alarm_Seq_var _local_alarm_lst;
    _vistrm >> _local_StartDate;

    _vistrm >> _local_EndDate;

::CORBA::Long _ret = _impl->CO_GetHistReadingAlarms( _local_StartDate,  _local_EndDate, 
                                                     _local_alarm_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_alarm_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIWPwdPolicy (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_expiry_period;
  ::CORBA::Long _local_grace_period;
  ::CORBA::Long _local_retry_count;

::CORBA::Long _ret = _impl->CO_GetIWPwdPolicy( _local_expiry_period,  _local_grace_period, 
                                               _local_retry_count);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_expiry_period;
  _ostrm << _local_grace_period;
  _ostrm << _local_retry_count;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_WriteIWPwdPolicy (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_expiry_period;
  ::CORBA::Long _local_grace_period;
  ::CORBA::Long _local_retry_count;
    _vistrm >> _local_userid;

    _vistrm >> _local_expiry_period;

    _vistrm >> _local_grace_period;

    _vistrm >> _local_retry_count;

::CORBA::Long _ret = _impl->CO_WriteIWPwdPolicy( _local_userid.in(),  _local_expiry_period, 
                                                 _local_grace_period,  _local_retry_count);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEway_Config_VMS_Lib (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Eway_Config_VMS_Lib_Seq_var _local_config_list;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_GetEway_Config_VMS_Lib( _local_userid.in(),  _local_config_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_config_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IW_MSG (void *_obj,
                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                    const char *_oper,
                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iwid;
  ::CORBA::String_var _local_msg;
    _vistrm >> _local_iwid;

    _vistrm >> _local_msg;

::CORBA::Long _ret = _impl->CO_IW_MSG( _local_iwid.in(),  _local_msg.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetLandmark (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Itpt_IR_var _local_ir;
  ::itransport::StringList_var _local_landMarks;
    _vistrm >> _local_user_id;

  _vistrm >> _local_ir;

::CORBA::Long _ret = _impl->CO_GetLandmark( _local_user_id.in(),  _local_ir,  _local_landMarks);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_landMarks;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendEMASAlarm (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_EMAS_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendEMASAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendGLIDEAlarm (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_GLIDE_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendGLIDEAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendOPEAlarm (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::ITPT_UMH_ITSAlarmOpen_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendOPEAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CancelSending (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::String_var _local_alarm_id;
    _vistrm >> _local_user_id;

    _vistrm >> _local_alarm_id;

::CORBA::Long _ret = _impl->CO_UMH_CancelSending( _local_user_id.in(),  _local_alarm_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_EMAS (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_EMAS_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_UMH_CallinAlarm_New_EMAS( _local_user_id.in(),  _local_alarm, 
                                                         _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_GLIDE (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_GLIDE_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_UMH_CallinAlarm_New_GLIDE( _local_user_id.in(), 
                                                          _local_alarm,  _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_False (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::String_var _local_alarm_id;
    _vistrm >> _local_user_id;

    _vistrm >> _local_alarm_id;

::CORBA::Long _ret = _impl->CO_UMH_CallinAlarm_False( _local_user_id.in(),  _local_alarm_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_Close (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::String_var _local_alarm_id;
    _vistrm >> _local_user_id;

    _vistrm >> _local_alarm_id;

::CORBA::Long _ret = _impl->CO_UMH_CallinAlarm_Close( _local_user_id.in(),  _local_alarm_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CurrentWorkOrder (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::UMH_ITPT_WO_List_var _local_wo_list;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_UMH_CurrentWorkOrder( _local_user_id.in(),  _local_wo_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_wo_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_WorkOrderChildren (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::String_var _local_wo_id;
  ::itransport::UMH_ITPT_WO_List_var _local_children;
    _vistrm >> _local_user_id;

    _vistrm >> _local_wo_id;

::CORBA::Long _ret = _impl->CO_UMH_WorkOrderChildren( _local_user_id.in(),  _local_wo_id.in(), 
                                                      _local_children);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_children;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_HistWorkOrder72hr (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::UMH_ITPT_WO_List_var _local_wo_list;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_UMH_HistWorkOrder72hr( _local_user_id.in(),  _local_wo_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_wo_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_AnyWorkOrder (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::String_var _local_wo_id;
  ::itransport::UMH_ITPT_WO_var _local_wo;
    _vistrm >> _local_user_id;

    _vistrm >> _local_wo_id;

::CORBA::Long _ret = _impl->CO_UMH_AnyWorkOrder( _local_user_id.in(),  _local_wo_id.in(), 
                                                 _local_wo);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_wo;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_HistWorkOrder (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::LongLong _local_startTime;
  ::CORBA::LongLong _local_endTime;
  ::itransport::UMH_ITPT_WO_List_var _local_wo_list;
    _vistrm >> _local_user_id;

    _vistrm >> _local_startTime;

    _vistrm >> _local_endTime;

::CORBA::Long _ret = _impl->CO_UMH_HistWorkOrder( _local_user_id.in(),  _local_startTime, 
                                                  _local_endTime,  _local_wo_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_wo_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CurrentOPEStatus (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::OPE_Status_List_var _local_ope_list;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_UMH_CurrentOPEStatus( _local_user_id.in(),  _local_ope_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ope_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_FailureClass (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_FailureClass_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_Get_FailureClass( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_ProblemCode (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_ProblemCode_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_Get_ProblemCode( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_SignalInv (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_SignalInv_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_Get_SignalInv( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_LaborCode (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_LaborCode_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_Get_LaborCode( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_Contractor (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_Contractor_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_Get_Contractor( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_Get_WO_Status (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_WO_Status_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_Get_WO_Status( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_WO_Priority (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_WO_Priority_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_WO_Priority( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_WO_Hierarchy (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::UMH_WO_Hierarchy_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_UMH_WO_Hierarchy( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Get_CallerOrigin (void *_obj,
                                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                                          const char *_oper,
                                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::StringSeq_var _local_origin_lst;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_CallinAlarm_Get_CallerOrigin( _local_iw_id.in(), 
                                                             _local_origin_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_origin_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_Eway_Ent_Ext_Desc (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::Eway_Ent_Ext_Desc_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_Get_Eway_Ent_Ext_Desc( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_GLIDE_Tech_Alarm_Desc (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::itransport::GLIDE_Tech_Alarm_Desc_Seq_var _local_list;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_Get_GLIDE_Tech_Alarm_Desc( _local_iw_id.in(),  _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ConfirmDuplicate_Alarm (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::CORBA::Long _local_unique_id;
  ::CORBA::Boolean _local_confirm;
    _vistrm >> _local_user_id;

    _vistrm >> _local_unique_id;

    _vistrm >> _local_confirm;

::CORBA::Long _ret = _impl->CO_ConfirmDuplicate_Alarm( _local_user_id.in(),  _local_unique_id, 
                                                       _local_confirm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetDuplicate_Alarms (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::UMH_Dup_Alarm_List_var _local_dup_alarm_list;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_GetDuplicate_Alarms( _local_user_id.in(),  _local_dup_alarm_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_dup_alarm_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetKPEEqtStatus (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::KPEEqtStatusSeq_var _local_statusList;

::CORBA::Long _ret = _impl->CO_GetKPEEqtStatus( _local_statusList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_statusList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_KPECamList (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::KPECamInfoStructSeq_var _local_list;

::CORBA::Long _ret = _impl->CO_Get_KPECamList( _local_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_New_JEye (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_JEYE_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_CallinAlarm_New_JEye( _local_user_id.in(),  _local_alarm, 
                                                     _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_PMCS (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Reading_Alarm_PMCS_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_CallinAlarm_Update_PMCS( _local_user_id.in(),  _local_alarm, 
                                                        _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_Fire (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Reading_Alarm_Fire_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_CallinAlarm_Update_Fire( _local_user_id.in(),  _local_alarm, 
                                                        _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_Threshold (void *_obj,
                                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                                          const char *_oper,
                                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_TTDThreshold_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_CallinAlarm_Update_Threshold( _local_user_id.in(), 
                                                             _local_alarm,  _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendJEyeAlarm (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_JEYE_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendJEyeAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendPMCSAlarm (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Reading_Alarm_PMCS_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendPMCSAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendFireAlarm (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Reading_Alarm_Fire_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendFireAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendThresholdAlarm (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_TTDThreshold_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendThresholdAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Config_SendExtLink (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Interface_Status_var _local_info;
    _vistrm >> _local_user_id;

  _vistrm >> _local_info;
::CORBA::Long _ret = _impl->CO_Config_SendExtLink( _local_user_id.in(),  _local_info);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_SendExtLink (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Interface_Status_Seq_var _local_infos;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_Get_SendExtLink( _local_user_id.in(),  _local_infos);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_infos;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetJEyeEquipmentList (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::JEyeEquipment_Seq_var _local_eqts;
    _vistrm >> _local_user_id;

::CORBA::Long _ret = _impl->CO_GetJEyeEquipmentList( _local_user_id.in(),  _local_eqts);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqts;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetIRIDByELSID_KPE (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_els_id;
    _vistrm >> _local_userid;

    _vistrm >> _local_els_id;

::CORBA::Long _ret = _impl->CO_GetIRIDByELSID_KPE( _local_userid.in(),  _local_els_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_New_ST (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_ST_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_CallinAlarm_New_ST( _local_user_id.in(),  _local_alarm, 
                                                   _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendSTAlarm (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_ST_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendSTAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_CallinAlarm_Update_ST (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Reading_Alarm_ST_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_CallinAlarm_Update_ST( _local_user_id.in(),  _local_alarm, 
                                                      _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendSTReadingAlarm (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Reading_Alarm_ST_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendSTReadingAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEMASTunnelVMSEqtList (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::StringSeq_var _local_eqt_lst;

::CORBA::Long _ret = _impl->CO_GetEMASTunnelVMSEqtList( _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_ITSPicCode (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_its_id;
  ::CORBA::String_var _local_pic_type;
  ::itransport::ITSPicCodeStructSeq_var _local_picc_lst;
    _vistrm >> _local_its_id;

    _vistrm >> _local_pic_type;

::CORBA::Long _ret = _impl->CO_GetConfig_ITSPicCode( _local_its_id.in(),  _local_pic_type.in(), 
                                                     _local_picc_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_picc_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Add_ITSPicCode (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::ITSPicCodeStruct_var _local_picc;
    _vistrm >> _local_userid;

  _vistrm >> _local_picc;
::CORBA::Long _ret = _impl->CO_Add_ITSPicCode( _local_userid.in(),  _local_picc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Modify_ITSPicCode (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::ITSPicCodeStruct_var _local_picc;
    _vistrm >> _local_userid;

  _vistrm >> _local_picc;
::CORBA::Long _ret = _impl->CO_Modify_ITSPicCode( _local_userid.in(),  _local_picc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Delete_ITSPicCode (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::ITSPicCodeStruct_var _local_picc;
    _vistrm >> _local_userid;

  _vistrm >> _local_picc;
::CORBA::Long _ret = _impl->CO_Delete_ITSPicCode( _local_userid.in(),  _local_picc);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EquipmentList (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_type;
  ::CORBA::String_var _local_its_id;
  ::itransport::EMASEqtInfoStructSeq_var _local_eqt_lst;
    _vistrm >> _local_eqt_type;

    _vistrm >> _local_its_id;

::CORBA::Long _ret = _impl->CO_Get_EquipmentList( _local_eqt_type.in(),  _local_its_id.in(), 
                                                  _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_EqtStatus_ST (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_eqt_id;
  ::CORBA::Any_var _local_status;
    _vistrm >> _local_eqt_id;

::CORBA::Long _ret = _impl->CO_Get_EqtStatus_ST( _local_eqt_id.in(),  _local_status);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_status;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_ST_Default_VMS_Color (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::ST_VMS_Type _local_vmsType;
  ::CORBA::String_var _local_value;
  {CORBA::ULong _temp; _vistrm >> _temp; _local_vmsType = (::itransport::ST_VMS_Type)_temp;};

::CORBA::Long _ret = _impl->CO_Get_ST_Default_VMS_Color( _local_vmsType,  _local_value.out());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_value;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSLibrary_ST (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::ST_VMS_Type _local_vmsType;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_ST_VMS_Seq_var _local_vmsSeq;
  {CORBA::ULong _temp; _vistrm >> _temp; _local_vmsType = (::itransport::ST_VMS_Type)_temp;};
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_Get_VMSLibrary_ST( _local_vmsType,  _local_eway_code, 
                                                  _local_cate,  _local_vmsSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_vmsSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateList_VMSLibrary_ST (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::ST_VMS_Type _local_vmsType;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_ST_VMS_Seq_var _local_vmsSeq;
  {CORBA::ULong _temp; _vistrm >> _temp; _local_vmsType = (::itransport::ST_VMS_Type)_temp;};
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_vmsSeq;

::CORBA::Long _ret = _impl->CO_UpdateList_VMSLibrary_ST( _local_vmsType,  _local_userid.in(), 
                                                         _local_eway_code,  _local_cate, 
                                                         _local_vmsSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_TaggedEqtList_ST (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EMASEqtInfoStructSeq_var _local_eqt_lst;

::CORBA::Long _ret = _impl->CO_Get_TaggedEqtList_ST( _local_eqt_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_RBBIMessageList_ST (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_zone_id;
  ::itransport::RBBI_Message_StructSeq_var _local_rbbi_lst;
    _vistrm >> _local_zone_id;

::CORBA::Long _ret = _impl->CO_Get_RBBIMessageList_ST( _local_zone_id,  _local_rbbi_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_rbbi_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_IR_ClearFirePlan (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_IR_ClearFirePlan( _local_userid.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ST_Remote_Ctrl (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_Id;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
  ::CORBA::String_var _local_NewValue;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_Id;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

    _vistrm >> _local_NewValue;

::CORBA::Long _ret = _impl->CO_ST_Remote_Ctrl( _local_User_ID.in(),  _local_Command_Id.in(), 
                                               _local_EquipmentId.in(),  _local_ControlTypeCode.in(), 
                                               _local_NewValue.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ST_Remote_Ctrl_Tagging (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_Id;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
  ::CORBA::Short _local_NewValue;
  ::CORBA::String_var _local_Comments;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_Id;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

    _vistrm >> _local_NewValue;

    _vistrm >> _local_Comments;

::CORBA::Long _ret = _impl->CO_ST_Remote_Ctrl_Tagging( _local_User_ID.in(),  _local_Command_Id.in(), 
                                                       _local_EquipmentId.in(), 
                                                       _local_ControlTypeCode.in(), 
                                                       _local_NewValue,  _local_Comments.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_ST_Default_Remote_Ctrl (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_Id;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_ControlTypeCode;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_Id;

    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_ControlTypeCode;

::CORBA::Long _ret = _impl->CO_ST_Default_Remote_Ctrl( _local_User_ID.in(),  _local_Command_Id.in(), 
                                                       _local_EquipmentId.in(), 
                                                       _local_ControlTypeCode.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_EwayVmsCate (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::itransport::VMSLibGeneralStructSeq_var _local_cate_list;
    _vistrm >> _local_eway_code;

::CORBA::Long _ret = _impl->CO_GetConfig_EwayVmsCate( _local_eway_code,  _local_cate_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cate_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_FirePlans_ST (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_fire_area_id;
  ::CORBA::Short _local_activation_flag;
  ::itransport::PrdPlanStructSeq_var _local_pp_lst;
    _vistrm >> _local_fire_area_id;

    _vistrm >> _local_activation_flag;

::CORBA::Long _ret = _impl->CO_Get_FirePlans_ST( _local_fire_area_id,  _local_activation_flag, 
                                                 _local_pp_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_pp_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEMASNoRTStatus (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EMAS_NoRT_StructSeq_var _local_noRTList;

::CORBA::Long _ret = _impl->CO_GetEMASNoRTStatus( _local_noRTList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_noRTList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMASNoRTAck (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_attrCode;
    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_attrCode;

::CORBA::Long _ret = _impl->CO_EMASNoRTAck( _local_EquipmentId.in(),  _local_attrCode.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_New (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_Seq_var _local_junction_ir;
    _vistrm >> _local_userid;

  _vistrm >> _local_junction_ir;

::CORBA::Long _ret = _impl->CO_JunctionIR_New( _local_userid.in(),  _local_junction_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Update (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_Seq_var _local_junction_ir;
    _vistrm >> _local_userid;

  _vistrm >> _local_junction_ir;

::CORBA::Long _ret = _impl->CO_JunctionIR_Update( _local_userid.in(),  _local_junction_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Closure (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_Seq_var _local_junction_ir;
    _vistrm >> _local_userid;

  _vistrm >> _local_junction_ir;

::CORBA::Long _ret = _impl->CO_JunctionIR_Closure( _local_userid.in(),  _local_junction_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Hist_Update (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Itpt_IR_Seq_var _local_junction_ir;
    _vistrm >> _local_userid;

  _vistrm >> _local_junction_ir;

::CORBA::Long _ret = _impl->CO_JunctionIR_Hist_Update( _local_userid.in(),  _local_junction_ir);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_JunctionIR_Get (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Long _local_irID;
  ::itransport::Itpt_IR_Seq_var _local_ir;
  ::CORBA::Boolean _local_edit_flag;
    _vistrm >> _local_userid;

    _vistrm >> _local_irID;

::CORBA::Long _ret = _impl->CO_JunctionIR_Get( _local_userid.in(),  _local_irID, 
                                               _local_ir,  _local_edit_flag);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir;
  _ostrm << _local_edit_flag;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVMSTemplateList (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_system;
  ::CORBA::String_var _local_equipmentType;
  ::itransport::StringSeq_var _local_templateName;
  ::itransport::StringSeq_var _local_content;
    _vistrm >> _local_system;

    _vistrm >> _local_equipmentType;

::CORBA::Long _ret = _impl->CO_GetVMSTemplateList( _local_system.in(),  _local_equipmentType.in(), 
                                                   _local_templateName,  _local_content);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_templateName;
  _ostrm << _local_content;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEac_Config_VMS_Lib (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Eac_Config_VMS_Lib_Seq_var _local_config_list;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_GetEac_Config_VMS_Lib( _local_userid.in(),  _local_config_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_config_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetPgs_Config_VMS_Lib (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::itransport::Pgs_Config_VMS_Lib_Seq_var _local_config_list;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_GetPgs_Config_VMS_Lib( _local_userid.in(),  _local_config_list);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_config_list;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVMS1Library (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eac_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_VMS1_Seq_var _local_vms1seq;
    _vistrm >> _local_eac_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetVMS1Library( _local_eac_code,  _local_cate,  _local_vms1seq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_vms1seq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVMS2Library (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eac_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_VMS2_Seq_var _local_vms2seq;
    _vistrm >> _local_eac_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetVMS2Library( _local_eac_code,  _local_cate,  _local_vms2seq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_vms2seq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetCVMSLibrary (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eac_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_CVMS_Seq_var _local_cvmsseq;
    _vistrm >> _local_eac_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetCVMSLibrary( _local_eac_code,  _local_cate,  _local_cvmsseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_cvmsseq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetRVMSLibrary (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eac_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_RVMS_Seq_var _local_rvmsseq;
    _vistrm >> _local_eac_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetRVMSLibrary( _local_eac_code,  _local_cate,  _local_rvmsseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_rvmsseq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListVMS1Library (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_VMS1_Seq_var _local_vms1seq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_vms1seq;

::CORBA::Long _ret = _impl->CO_UpdateListVMS1Library( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_vms1seq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListVMS2Library (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_VMS2_Seq_var _local_vms2seq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_vms2seq;

::CORBA::Long _ret = _impl->CO_UpdateListVMS2Library( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_vms2seq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListCVMSLibrary (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_CVMS_Seq_var _local_cvmsseq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_cvmsseq;

::CORBA::Long _ret = _impl->CO_UpdateListCVMSLibrary( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_cvmsseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListRVMSLibrary (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_RVMS_Seq_var _local_rvmsseq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_rvmsseq;

::CORBA::Long _ret = _impl->CO_UpdateListRVMSLibrary( _local_userid.in(),  _local_eway_code, 
                                                      _local_cate,  _local_rvmsseq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_VMSDefMsg_By_RoadCode (void *_obj,
                                                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                                                       const char *_oper,
                                                                                       VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_vms_type;
  ::CORBA::Short _local_road_code;
  ::itransport::StringList_var _local_eqt_id_lst;
  ::itransport::StringList_var _local_def_msg_lst;
    _vistrm >> _local_vms_type;

    _vistrm >> _local_road_code;

::CORBA::Long _ret = _impl->CO_Get_VMSDefMsg_By_RoadCode( _local_vms_type.in(), 
                                                          _local_road_code,  _local_eqt_id_lst, 
                                                          _local_def_msg_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eqt_id_lst;
  _ostrm << _local_def_msg_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEAEquipmentList (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_equipmentType;
  ::itransport::EAEqtInfoStructSeq_var _local_eaEquipList;
    _vistrm >> _local_equipmentType;

::CORBA::Long _ret = _impl->CO_GetEAEquipmentList( _local_equipmentType.in(),  _local_eaEquipList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eaEquipList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetPGSEquipmentList (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_equipmentType;
  ::itransport::PGSEqtInfoStructSeq_var _local_eaEquipList;
    _vistrm >> _local_equipmentType;

::CORBA::Long _ret = _impl->CO_GetPGSEquipmentList( _local_equipmentType.in(), 
                                                    _local_eaEquipList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eaEquipList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfigEAEquipMapping (void *_obj,
                                                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                                                     const char *_oper,
                                                                                     VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EaEqtLinkMappingStructSeq_var _local_wcs_link_lst;

::CORBA::Long _ret = _impl->CO_GetConfigEAEquipMapping( _local_wcs_link_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_wcs_link_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEAEqtStatus (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::EAEqt_Status_Seq_var _local_opeStatusSeq;

::CORBA::Long _ret = _impl->CO_GetEAEqtStatus( _local_opeStatusSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_opeStatusSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_EA (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_EA_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_UMH_CallinAlarm_New_EA( _local_user_id.in(),  _local_alarm, 
                                                       _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_SendEAAlarm (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_EA_var _local_alarm;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
::CORBA::Long _ret = _impl->CO_UMH_SendEAAlarm( _local_user_id.in(),  _local_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EA_Remote_Ctrl (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_ID;
  ::itransport::EARemoteCtrlData_var _local_remoteCtrl;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_ID;

  _vistrm >> _local_remoteCtrl;
::CORBA::Long _ret = _impl->CO_EA_Remote_Ctrl( _local_User_ID.in(),  _local_Command_ID.in(), 
                                               _local_remoteCtrl);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EA_Remote_Ctrl_Tagging (void *_obj,
                                                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                                                    const char *_oper,
                                                                                    VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_equipmentId;
  ::CORBA::Short _local_mode;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_equipmentId;

    _vistrm >> _local_mode;

::CORBA::Long _ret = _impl->CO_EA_Remote_Ctrl_Tagging( _local_User_ID.in(),  _local_equipmentId.in(), 
                                                       _local_mode);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetAlertSnapshot (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userID;
  ::CORBA::String_var _local_alertID;
    _vistrm >> _local_userID;

    _vistrm >> _local_alertID;

::CORBA::Long _ret = _impl->CO_GetAlertSnapshot( _local_userID.in(),  _local_alertID.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEndPointCorridorID (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_road_name;
  ::CORBA::Float _local_km_mark;
  ::CORBA::Short _local_dir;
  ::CORBA::Long _local_eac_id;
    _vistrm >> _local_road_name;

    _vistrm >> _local_km_mark;

    _vistrm >> _local_dir;

::CORBA::Long _ret = _impl->CO_GetEndPointCorridorID( _local_road_name.in(),  _local_km_mark, 
                                                      _local_dir,  _local_eac_id);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_eac_id;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EA_Default_VMSMSG_Set (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_EquipmentId;
  ::CORBA::String_var _local_cmd;
    _vistrm >> _local_EquipmentId;

    _vistrm >> _local_cmd;

::CORBA::Long _ret = _impl->CO_EA_Default_VMSMSG_Set( _local_EquipmentId.in(), 
                                                      _local_cmd.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetItptEquipmentList (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_equipmentType;
  ::itransport::ItptEqtInfoStructSeq_var _local_itptEquipList;
    _vistrm >> _local_equipmentType;

::CORBA::Long _ret = _impl->CO_GetItptEquipmentList( _local_equipmentType.in(), 
                                                     _local_itptEquipList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_itptEquipList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UMH_CallinAlarm_New_Itpt (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_user_id;
  ::itransport::Tech_Alarm_Itpt_var _local_alarm;
  ::CORBA::Boolean _local_send;
    _vistrm >> _local_user_id;

  _vistrm >> _local_alarm;
    _vistrm >> _local_send;

::CORBA::Long _ret = _impl->CO_UMH_CallinAlarm_New_Itpt( _local_user_id.in(),  _local_alarm, 
                                                         _local_send);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Messenger_GetOnlineUserList (void *_obj,
                                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                                         const char *_oper,
                                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::StringSeq_var _local_userList;

::CORBA::Long _ret = _impl->CO_Messenger_GetOnlineUserList( _local_userList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_userList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Messenger_SendMessage (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userId;
  ::itransport::StringSeq_var _local_userList;
  ::CORBA::String_var _local_message;
    _vistrm >> _local_userId;

  _vistrm >> _local_userList;

    _vistrm >> _local_message;

::CORBA::Long _ret = _impl->CO_Messenger_SendMessage( _local_userId.in(),  _local_userList, 
                                                      _local_message.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Messenger_GetLog (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userId;
  ::CORBA::LongLong _local_startTime;
  ::CORBA::LongLong _local_endTime;
  ::itransport::MessengerLogItemSeq_var _local_log;
    _vistrm >> _local_userId;

    _vistrm >> _local_startTime;

    _vistrm >> _local_endTime;

::CORBA::Long _ret = _impl->CO_Messenger_GetLog( _local_userId.in(),  _local_startTime, 
                                                 _local_endTime,  _local_log);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_log;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetVmsTemplateConfig (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::VmsTemplateSeq_var _local_templateList;

::CORBA::Long _ret = _impl->CO_GetVmsTemplateConfig( _local_templateList);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_templateList;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Restart_Visinotify (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
    _vistrm >> _local_userid;

::CORBA::Long _ret = _impl->CO_Restart_Visinotify( _local_userid.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEmasImageSnapshot (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_alertId;
  ::itransport::byteSeq_var _local_snapshotFile;
    _vistrm >> _local_userid;

    _vistrm >> _local_alertId;

::CORBA::Long _ret = _impl->CO_GetEmasImageSnapshot( _local_userid.in(),  _local_alertId.in(), 
                                                     _local_snapshotFile);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_snapshotFile;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTIPLibrary (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TIP_Seq_var _local_tipSeq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetTIPLibrary( _local_eway_code,  _local_cate,  _local_tipSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tipSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTEPLibrary (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TEP_Seq_var _local_tepSeq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetTEPLibrary( _local_eway_code,  _local_cate,  _local_tepSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tepSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTTPLibrary (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TTP_Seq_var _local_ttpSeq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetTTPLibrary( _local_eway_code,  _local_cate,  _local_ttpSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ttpSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTSPLibrary (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TSP_Seq_var _local_tspSeq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetTSPLibrary( _local_eway_code,  _local_cate,  _local_tspSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_tspSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetTICLibrary (void *_obj,
                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                           const char *_oper,
                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TIC_Seq_var _local_ticSeq;
    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

::CORBA::Long _ret = _impl->CO_GetTICLibrary( _local_eway_code,  _local_cate,  _local_ticSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ticSeq;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTIPLibrary (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TIP_Seq_var _local_tipSeq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_tipSeq;

::CORBA::Long _ret = _impl->CO_UpdateListTIPLibrary( _local_userid.in(),  _local_eway_code, 
                                                     _local_cate,  _local_tipSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTEPLibrary (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TEP_Seq_var _local_tepSeq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_tepSeq;

::CORBA::Long _ret = _impl->CO_UpdateListTEPLibrary( _local_userid.in(),  _local_eway_code, 
                                                     _local_cate,  _local_tepSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTTPLibrary (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TTP_Seq_var _local_ttpSeq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_ttpSeq;

::CORBA::Long _ret = _impl->CO_UpdateListTTPLibrary( _local_userid.in(),  _local_eway_code, 
                                                     _local_cate,  _local_ttpSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTSPLibrary (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TSP_Seq_var _local_tspSeq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_tspSeq;

::CORBA::Long _ret = _impl->CO_UpdateListTSPLibrary( _local_userid.in(),  _local_eway_code, 
                                                     _local_cate,  _local_tspSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_UpdateListTICLibrary (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::Short _local_eway_code;
  ::CORBA::Long _local_cate;
  ::itransport::T_TIC_Seq_var _local_ticSeq;
    _vistrm >> _local_userid;

    _vistrm >> _local_eway_code;

    _vistrm >> _local_cate;

  _vistrm >> _local_ticSeq;

::CORBA::Long _ret = _impl->CO_UpdateListTICLibrary( _local_userid.in(),  _local_eway_code, 
                                                     _local_cate,  _local_ticSeq);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetEmasToggleDuration (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_equipmentType;
  ::CORBA::Short _local_duration;
    _vistrm >> _local_equipmentType;

::CORBA::Long _ret = _impl->CO_GetEmasToggleDuration( _local_equipmentType.in(), 
                                                      _local_duration);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_duration;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_SetEmasToggleDuration (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_userid;
  ::CORBA::String_var _local_equipmentType;
  ::CORBA::Short _local_duration;
    _vistrm >> _local_userid;

    _vistrm >> _local_equipmentType;

    _vistrm >> _local_duration;

::CORBA::Long _ret = _impl->CO_SetEmasToggleDuration( _local_userid.in(),  _local_equipmentType.in(), 
                                                      _local_duration);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_EMAS_Full_Graphic_Remote_Ctrl (void *_obj,
                                                                                           ::CORBA::MarshalInBuffer &_istrm,
                                                                                           const char *_oper,
                                                                                           VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_User_ID;
  ::CORBA::String_var _local_Command_ID;
  ::itransport::RemoteControl_var _local_remoteCtrl;
    _vistrm >> _local_User_ID;

    _vistrm >> _local_Command_ID;

  _vistrm >> _local_remoteCtrl;
::CORBA::Long _ret = _impl->CO_EMAS_Full_Graphic_Remote_Ctrl( _local_User_ID.in(), 
                                                              _local_Command_ID.in(), 
                                                              _local_remoteCtrl);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Update_Event_Count (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
  ::CORBA::Long _local_num_event;
    _vistrm >> _local_iw_id;

    _vistrm >> _local_num_event;

::CORBA::Long _ret = _impl->CO_Update_Event_Count( _local_iw_id.in(),  _local_num_event);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Inform_Issue_Login (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::String_var _local_iw_id;
    _vistrm >> _local_iw_id;

::CORBA::Long _ret = _impl->CO_Inform_Issue_Login( _local_iw_id.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IRSpeedBand (void *_obj,
                                                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                                                   const char *_oper,
                                                                                   VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IRSpeedBandListSeq_var _local_speed_band_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_IRSpeedBand( _local_speed_band_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_speed_band_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_GetConfig_IRSpeedPicCode (void *_obj,
                                                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                                                      const char *_oper,
                                                                                      VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IRSpeedPicCodeListSeq_var _local_ir_speed_pic_lst;

::CORBA::Long _ret = _impl->CO_GetConfig_IRSpeedPicCode( _local_ir_speed_pic_lst);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir_speed_pic_lst;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_IRSpeed (void *_obj,
                                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                                         const char *_oper,
                                                                         VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::CORBA::Long _local_ir_id;
  ::itransport::IRSpeed_var _local_ir_speed;
    _vistrm >> _local_ir_id;

::CORBA::Long _ret = _impl->CO_Get_IRSpeed( _local_ir_id,  _local_ir_speed);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_ir_speed;
}

void POA_itransport::oim::oie::corba::IW_OIE_Interface::_CO_Get_AllIRSpeed (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::oie::corba::IW_OIE_Interface *_impl = (POA_itransport::oim::oie::corba::IW_OIE_Interface*)_obj;
  ::itransport::IRSpeedSeq_var _local_all_ir_speed;

::CORBA::Long _ret = _impl->CO_Get_AllIRSpeed( _local_all_ir_speed);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_all_ir_speed;
}

static ::CORBA::MethodDescription _sk_itransport_oim_iw_corba_OIE_IW_Interface_methods[] = {
  {"OC_EMAS_Reply_Command", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_EMAS_Reply_Command},
  {"OC_Reply_AP_Command", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reply_AP_Command},
  {"OC_Reply_IP_Command", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reply_IP_Command},
  {"OC_Reply_PP_Command", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reply_PP_Command},
  {"OC_IP", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_IP},
  {"OC_AP", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_AP},
  {"OC_Duplicate_Alarm", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Duplicate_Alarm},
  {"OC_Reload_Property_File", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reload_Property_File},
  {"OC_Get_Property_File", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Get_Property_File},
  {"OC_Property_File", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Property_File},
  {"OC_Get_System_Info", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Get_System_Info},
  {"OC_ReturnImageSnapshot", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_ReturnImageSnapshot},
  {"OC_Messenger_SendMessage", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Messenger_SendMessage},
  {"OC_Reinit_Event_Channel", POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reinit_Event_Channel}
};

POA_itransport::oim::iw::corba::OIE_IW_Interface::OIE_IW_Interface() {}
POA_itransport::oim::iw::corba::OIE_IW_Interface::~OIE_IW_Interface() {}

const ::CORBA::TypeInfo POA_itransport::oim::iw::corba::OIE_IW_Interface::_skel_info(
 "itransport::oim::iw::corba::OIE_IW_Interface", NULL, (::CORBA::ULong) 14,
 _sk_itransport_oim_iw_corba_OIE_IW_Interface_methods         , NULL, 0, NULL);
         
const ::CORBA::TypeInfo *POA_itransport::oim::iw::corba::OIE_IW_Interface::_type_info() const {
  return &_skel_info;
}

itransport::oim::iw::corba::OIE_IW_Interface_ptr POA_itransport::oim::iw::corba::OIE_IW_Interface::_this() {
  return (itransport::oim::iw::corba::OIE_IW_Interface *)(PortableServer_ServantBase::_this()->_safe_narrow(*itransport::oim::iw::corba::OIE_IW_Interface::_desc()));
}

void *POA_itransport::oim::iw::corba::OIE_IW_Interface::_safe_narrow(const ::CORBA::TypeInfo& _info) const {
  if (_info == _skel_info) {
    return (void *)this;
  }

  if (_info == PortableServer_ServantBase::_skel_info) {
    return (void *)(PortableServer_ServantBase *)this;
  }
  return 0;
}

POA_itransport::oim::iw::corba::OIE_IW_Interface * POA_itransport::oim::iw::corba::OIE_IW_Interface::_narrow(PortableServer::ServantBase *_obj) {
  if (!_obj) {
    return (POA_itransport::oim::iw::corba::OIE_IW_Interface*)NULL;
  } else {
    return (OIE_IW_Interface*)_obj->_safe_narrow(_skel_info);
  }
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_EMAS_Reply_Command (void *_obj,
                                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                                               const char *_oper,
                                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::String_var _local_command_id;
  ::CORBA::Long _local_replyCode;
    _vistrm >> _local_command_id;

    _vistrm >> _local_replyCode;

::CORBA::Long _ret = _impl->OC_EMAS_Reply_Command( _local_command_id.in(),  _local_replyCode);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reply_AP_Command (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::Long _local_els_id;
  ::CORBA::Long _local_ap_id;
  ::CORBA::String_var _local_exec_id;
  ::CORBA::String_var _local_cmd_id;
  ::CORBA::Long _local_replyCode;
    _vistrm >> _local_els_id;

    _vistrm >> _local_ap_id;

    _vistrm >> _local_exec_id;

    _vistrm >> _local_cmd_id;

    _vistrm >> _local_replyCode;

::CORBA::Long _ret = _impl->OC_Reply_AP_Command( _local_els_id,  _local_ap_id, 
                                                 _local_exec_id.in(),  _local_cmd_id.in(), 
                                                 _local_replyCode);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reply_IP_Command (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::Long _local_ir_id;
  ::CORBA::Long _local_ip_id;
  ::CORBA::String_var _local_exec_id;
  ::CORBA::Long _local_cmd_id;
  ::CORBA::Long _local_replyCode;
    _vistrm >> _local_ir_id;

    _vistrm >> _local_ip_id;

    _vistrm >> _local_exec_id;

    _vistrm >> _local_cmd_id;

    _vistrm >> _local_replyCode;

::CORBA::Long _ret = _impl->OC_Reply_IP_Command( _local_ir_id,  _local_ip_id,  _local_exec_id.in(), 
                                                 _local_cmd_id,  _local_replyCode);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reply_PP_Command (void *_obj,
                                                                             ::CORBA::MarshalInBuffer &_istrm,
                                                                             const char *_oper,
                                                                             VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::Long _local_pp_id;
  ::CORBA::String_var _local_exec_id;
  ::CORBA::Long _local_cmd_id;
  ::CORBA::Long _local_replyCode;
    _vistrm >> _local_pp_id;

    _vistrm >> _local_exec_id;

    _vistrm >> _local_cmd_id;

    _vistrm >> _local_replyCode;

::CORBA::Long _ret = _impl->OC_Reply_PP_Command( _local_pp_id,  _local_exec_id.in(), 
                                                 _local_cmd_id,  _local_replyCode);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_IP (void *_obj,
                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                               const char *_oper,
                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::LongLong _local_ir_id;
  ::CORBA::Long _local_ip_id;
  ::itransport::IPCmdList_var _local_cmd_list;
  ::CORBA::Long _local_glideRelatedIPFlag;
    _vistrm >> _local_ir_id;

    _vistrm >> _local_ip_id;

  _vistrm >> _local_cmd_list;

    _vistrm >> _local_glideRelatedIPFlag;

::CORBA::Long _ret = _impl->OC_IP( _local_ir_id,  _local_ip_id,  _local_cmd_list, 
                                   _local_glideRelatedIPFlag);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_AP (void *_obj,
                                                               ::CORBA::MarshalInBuffer &_istrm,
                                                               const char *_oper,
                                                               VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::LongLong _local_ir_id;
  ::CORBA::Long _local_els_id1;
  ::CORBA::Long _local_ap_id1;
  ::itransport::APCmdList_var _local_cmd_list1;
  ::CORBA::Long _local_els_id2;
  ::CORBA::Long _local_ap_id2;
  ::itransport::APCmdList_var _local_cmd_list2;
    _vistrm >> _local_ir_id;

    _vistrm >> _local_els_id1;

    _vistrm >> _local_ap_id1;

  _vistrm >> _local_cmd_list1;

    _vistrm >> _local_els_id2;

    _vistrm >> _local_ap_id2;

  _vistrm >> _local_cmd_list2;

::CORBA::Long _ret = _impl->OC_AP( _local_ir_id,  _local_els_id1,  _local_ap_id1, 
                                   _local_cmd_list1,  _local_els_id2,  _local_ap_id2, 
                                   _local_cmd_list2);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Duplicate_Alarm (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::itransport::UMH_Dup_Alarm_var _local_dup_alarm;
  _vistrm >> _local_dup_alarm;
::CORBA::Long _ret = _impl->OC_Duplicate_Alarm( _local_dup_alarm);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reload_Property_File (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
::CORBA::Boolean _ret = _impl->OC_Reload_Property_File();
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Get_Property_File (void *_obj,
                                                                              ::CORBA::MarshalInBuffer &_istrm,
                                                                              const char *_oper,
                                                                              VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::itransport::OctetList_var _local_propertyFile;

::CORBA::Boolean _ret = _impl->OC_Get_Property_File( _local_propertyFile);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_propertyFile;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Property_File (void *_obj,
                                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                                          const char *_oper,
                                                                          VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::itransport::OctetList_var _local_propertyFile;
  _vistrm >> _local_propertyFile;

::CORBA::Boolean _ret = _impl->OC_Property_File( _local_propertyFile);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Get_System_Info (void *_obj,
                                                                            ::CORBA::MarshalInBuffer &_istrm,
                                                                            const char *_oper,
                                                                            VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::itransport::structSystemInfo_var _local_sysInfo;
::CORBA::Boolean _ret = _impl->OC_Get_System_Info( _local_sysInfo);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
  _ostrm << _local_sysInfo;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_ReturnImageSnapshot (void *_obj,
                                                                                ::CORBA::MarshalInBuffer &_istrm,
                                                                                const char *_oper,
                                                                                VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::String_var _local_alertId;
  ::itransport::byteSeq_var _local_snapshotFile;
    _vistrm >> _local_alertId;

  _vistrm >> _local_snapshotFile;

::CORBA::Long _ret = _impl->OC_ReturnImageSnapshot( _local_alertId.in(),  _local_snapshotFile);
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Messenger_SendMessage (void *_obj,
                                                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                                                  const char *_oper,
                                                                                  VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
  ::CORBA::String_var _local_fromUser;
  ::CORBA::String_var _local_message;
    _vistrm >> _local_fromUser;

    _vistrm >> _local_message;

::CORBA::Long _ret = _impl->OC_Messenger_SendMessage( _local_fromUser.in(),  _local_message.in());
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

void POA_itransport::oim::iw::corba::OIE_IW_Interface::_OC_Reinit_Event_Channel (void *_obj,
                                                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                                                 const char *_oper,
                                                                                 VISReplyHandler& _handler) {
  VISCLEAR_EXCEP
  VISistream& _vistrm = _istrm;
  POA_itransport::oim::iw::corba::OIE_IW_Interface *_impl = (POA_itransport::oim::iw::corba::OIE_IW_Interface*)_obj;
::CORBA::Boolean _ret = _impl->OC_Reinit_Event_Channel();
  ::CORBA::MarshalOutBuffer_var _obuf = _handler.create_reply();
  VISostream& _ostrm = *VISostream::_downcast(_obuf);
  VISIF_EXCEP(return;)
  _ostrm << _ret;
}

