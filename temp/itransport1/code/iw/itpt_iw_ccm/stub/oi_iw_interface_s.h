/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __oi_iw_interface_idl___server
#define __oi_iw_interface_idl___server
#include "vpre.h"

#include "oi_iw_interface_c.h"
#ifndef __oi_emas2_data_idl___server
# include "oi_emas2_data_s.h"
#endif
#ifndef __oi_iw_data_idl___server
# include "oi_iw_data_s.h"
#endif
#ifndef __oi_glide_data_idl___server
# include "oi_glide_data_s.h"
#endif
#ifndef __oi_umh_data_idl___server
# include "oi_umh_data_s.h"
#endif
#ifndef __oi_kpe_data_idl___server
# include "oi_kpe_data_s.h"
#endif
#ifndef __oi_je3_data_idl___server
# include "oi_je3_data_s.h"
#endif
#ifndef __oi_st_data_idl___server
# include "oi_st_data_s.h"
#endif
#ifndef __oi_ers_data_idl___server
# include "oi_ers_data_s.h"
#endif
#ifndef __itransportIDL_ea_idl___server
# include "itransportIDL_ea_s.h"
#endif
namespace POA_itransport {
}
namespace POA_itransport {
  namespace oim {
    namespace corba {

      class  IWOI_Constants : public itransport::oim::corba::IWOI_Constants_ops ,public virtual PortableServer_ServantBase {
      protected:
        IWOI_Constants();

        virtual ~IWOI_Constants();

       public:
        static const ::CORBA::TypeInfo _skel_info;
        virtual const ::CORBA::TypeInfo *_type_info() const;

        itransport::oim::corba::IWOI_Constants_ptr _this();

        virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

        static IWOI_Constants * _narrow(PortableServer_ServantBase *_obj);

        // The following operations need to be implemented
        // Skeleton Operations implemented automatically
        virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
          if (_info == *::itransport::oim::corba::IWOI_Constants_ops::_desc())
            return (void*)(::itransport::oim::corba::IWOI_Constants_ops*)this;
          return (void*)NULL;
        }

      };

      class  OIE_IW_Event : public itransport::oim::corba::OIE_IW_Event_ops ,public virtual PortableServer_ServantBase {
      protected:
        OIE_IW_Event();

        virtual ~OIE_IW_Event();

       public:
        static const ::CORBA::TypeInfo _skel_info;
        virtual const ::CORBA::TypeInfo *_type_info() const;

        itransport::oim::corba::OIE_IW_Event_ptr _this();

        virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

        static OIE_IW_Event * _narrow(PortableServer_ServantBase *_obj);

        // The following operations need to be implemented
        // Skeleton Operations implemented automatically
        virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
          if (_info == *::itransport::oim::corba::OIE_IW_Event_ops::_desc())
            return (void*)(::itransport::oim::corba::OIE_IW_Event_ops*)this;
          return (void*)NULL;
        }

      };

    }
    namespace oie {
      namespace corba {

        class  IW_OIE_Interface : public itransport::oim::oie::corba::IW_OIE_Interface_ops ,public virtual PortableServer_ServantBase {
        protected:
          IW_OIE_Interface();

          virtual ~IW_OIE_Interface();

         public:
          static const ::CORBA::TypeInfo _skel_info;
          virtual const ::CORBA::TypeInfo *_type_info() const;

          itransport::oim::oie::corba::IW_OIE_Interface_ptr _this();

          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

          static IW_OIE_Interface * _narrow(PortableServer_ServantBase *_obj);

          // The following operations need to be implemented
          virtual ::CORBA::Long CO_GetConfig_IWUser(::itransport::IWUserConfigStructSeq_out _iw_user_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_IWFunc(::itransport::IWFuncConfigStructSeq_out _iw_func_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_IWUserProfile(::itransport::IWUserProfileConfigStructSeq_out _profile_lst) = 0;

          virtual ::CORBA::Long CO_Add_IWUser(const char* _userid,
                                              const ::itransport::IWUserConfigStruct& _iw_user_info) = 0;

          virtual ::CORBA::Long CO_Modify_IWUser(const char* _userid,
                                                 const ::itransport::IWUserConfigStruct& _iw_user_info) = 0;

          virtual ::CORBA::Long CO_Delete_IWUser(const char* _userid,
                                                 const char* _iw_user_id) = 0;

          virtual ::CORBA::Long CO_Add_IWUserProfile(const char* _userid,
                                                     const ::itransport::IWUserProfileConfigStruct& _profile_info) = 0;

          virtual ::CORBA::Long CO_Modify_IWUserProfile(const char* _userid,
                                                        const ::itransport::IWUserProfileConfigStruct& _profile_info) = 0;

          virtual ::CORBA::Long CO_Delete_IWUserProfile(const char* _userid,
                                                        const char* _profile_id) = 0;

          virtual ::CORBA::Long CO_GetConfig_TTDThreshold(::itransport::TTDThresholdStructSeq_out _thrd_lst) = 0;

          virtual ::CORBA::Long CO_Get_TTDThreshold(const char* _eqt_id,
                                                    ::itransport::TTDThresholdStruct_out _thrd_lst) = 0;

          virtual ::CORBA::Long CO_Modify_TTDThreshold(const char* _userid,
                                                       const char* _eqt_id,
                                                       const ::itransport::TTDThresholdStruct& _thrd) = 0;

          virtual ::CORBA::Long CO_GetFactor_TTDThreshold(::CORBA::Float_out _max_factor,
                                                          ::CORBA::Float_out _min_factor) = 0;

          virtual ::CORBA::Long CO_Get_VMSDefMsg(const char* _eqt_id,
                                                 ::CORBA::String_out _def_msg) = 0;

          virtual ::CORBA::Long CO_Get_VMSDefMsg_By_Eway(const char* _vms_type,
                                                         ::CORBA::Short _eway_code,
                                                         ::itransport::StringList_out _eqt_id_lst,
                                                         ::itransport::StringList_out _def_msg_lst) = 0;

          virtual ::CORBA::Long CO_Modify_VMSDefMsg(const char* _userid,
                                                    const char* _eqt_id,
                                                    const char* _def_msg) = 0;

          virtual ::CORBA::Long CO_GetConfig_Recipients(::itransport::RecipientStructSeq_out _recp_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_RecipientGroups(::itransport::RecipientGroupStructSeq_out _grp_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_RGMappings(::itransport::RGMappingStructSeq_out _rg_lst) = 0;

          virtual ::CORBA::Long CO_Add_Recipient(const char* _userid,
                                                 const ::itransport::RecipientStruct& _recp) = 0;

          virtual ::CORBA::Long CO_Modify_Recipient(const char* _userid,
                                                    const ::itransport::RecipientStruct& _recp) = 0;

          virtual ::CORBA::Long CO_Delete_Recipient(const char* _userid,
                                                    const char* _recp_name) = 0;

          virtual ::CORBA::Long CO_Add_RecipientGroup(const char* _userid,
                                                      const ::itransport::RecipientGroupStruct& _rg) = 0;

          virtual ::CORBA::Long CO_Delete_RecipientGroup(const char* _userid,
                                                         const char* _grp_id) = 0;

          virtual ::CORBA::Long CO_UpdateList_RGMapping(const char* _userid,
                                                        const ::itransport::RGMappingStructSeq& _rg_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_PicCode(::itransport::PicCodeStructSeq_out _picc_lst) = 0;

          virtual ::CORBA::Long CO_Add_PicCode(const char* _userid,
                                               const ::itransport::PicCodeStruct& _picc) = 0;

          virtual ::CORBA::Long CO_Modify_PicCode(const char* _userid,
                                                  const ::itransport::PicCodeStruct& _picc) = 0;

          virtual ::CORBA::Long CO_Delete_PicCode(const char* _userid,
                                                  ::CORBA::Short _code_id) = 0;

          virtual ::CORBA::Long CO_GetConfig_VmsMsgCate(::itransport::VMSMsgCateStructSeq_out _cate_lst) = 0;

          virtual ::CORBA::Long CO_Get_TIDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_TID_Seq_out _tidseq) = 0;

          virtual ::CORBA::Long CO_Get_TMDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_TMD_Seq_out _tmdseq) = 0;

          virtual ::CORBA::Long CO_Get_TEDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_TED_Seq_out _tedseq) = 0;

          virtual ::CORBA::Long CO_Get_TTDLibrary(::CORBA::Short _eway_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_TTD_Seq_out _ttdseq) = 0;

          virtual ::CORBA::Long CO_Add_VMSCategory(const char* _userid,
                                                   const char* _cate_name,
                                                   ::CORBA::Long_out _cate_lbl) = 0;

          virtual ::CORBA::Long CO_Rename_VMSCategory(const char* _userid,
                                                      ::CORBA::Long _cate_lbl,
                                                      const char* _cate_name) = 0;

          virtual ::CORBA::Long CO_Delete_VMSCategory(const char* _userid,
                                                      ::CORBA::Long _cate_lbl) = 0;

          virtual ::CORBA::Long CO_UpdateList_TIDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_TID_Seq& _tidseq) = 0;

          virtual ::CORBA::Long CO_UpdateList_TMDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_TMD_Seq& _tmdseq) = 0;

          virtual ::CORBA::Long CO_UpdateList_TEDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_TED_Seq& _tedseq) = 0;

          virtual ::CORBA::Long CO_UpdateList_TTDLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_TTD_Seq& _ttdseq) = 0;

          virtual ::CORBA::Long CO_Import_VMSLibrary(const char* _userid,
                                                     const ::itransport::StringSeq& _msg_lst) = 0;

          virtual ::CORBA::Long CO_Export_VMSLibrary(const char* _userid,
                                                     ::itransport::StringSeq_out _msg_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_Eway(::itransport::EWayConfigStructSeq_out _eway_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_GlideRegion(::itransport::RegionStructSeq_out _reg_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_GlideSite(::itransport::GlideSiteStructSeq_out _site_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_EmasEquipMapping(::itransport::EmasEqtLinkMappingStructSeq_out _wcs_link_lst) = 0;

          virtual ::CORBA::Long CO_Get_GlideDetLinkMapping(::CORBA::Long _site_id,
                                                           ::CORBA::Short _det_id,
                                                           ::CORBA::Long_out _link_id) = 0;

          virtual ::CORBA::Long CO_GetConfig_SaDetMapping(::itransport::GlideSaDetMappingStructSeq_out _sa_det_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_Zone(::itransport::ZoneStructSeq_out _zone_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_ZoneCoverage(::itransport::ZoneCoverageSeq_out _zone_coverage_lst) = 0;

          virtual ::CORBA::Long CO_Get_EqtZone(const char* _eqt_id,
                                               ::CORBA::Octet_out _zone_id) = 0;

          virtual ::CORBA::Long CO_Get_NodeZone(::CORBA::Long _node_id,
                                                ::CORBA::Octet_out _zone_id) = 0;

          virtual ::CORBA::Long CO_GetConfig_FireAreaList(::itransport::StringList_out _fire_area_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_FireAreaPlanMapping(::itransport::FireAreaPlanMappingSeq_out _fire_area_plan_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_IrLabelData(::itransport::IR_Label _lbl_type,
                                                         ::CORBA::Any_out _lbl_lst) = 0;

          virtual ::CORBA::Long CO_UpdateList_IrLabelData(const char* _userid,
                                                          ::itransport::IR_Label _lbl_type,
                                                          const ::CORBA::Any& _lbl_lst) = 0;

          virtual ::CORBA::Long CO_Get_FaxTempl(const char* _templ_type,
                                                ::itransport::FaxIrItemStructSeq_out _fax_itm_lst) = 0;

          virtual ::CORBA::Long CO_Update_FaxTempl(const char* _userid,
                                                   const char* _templ_type,
                                                   const ::itransport::FaxIrItemStructSeq& _fax_itm_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_PTZLockStatus(::itransport::StringSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_Set_PTZLockStatus(const char* _userid,
                                                     const char* _eqt_id,
                                                     ::CORBA::Short _lock_stat) = 0;

          virtual ::CORBA::Long CO_GetConfig_CyclePlans(const char* _region,
                                                        ::CORBA::UShort _ss_no,
                                                        ::itransport::CyclePlanStructSeq_out _cp_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_SplitPlans(::CORBA::UShort _site_id,
                                                        ::itransport::SiteSplitPlanStruct_out _sp_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_LinkPlans(const char* _region,
                                                       ::CORBA::UShort _ss_no,
                                                       ::itransport::LinkPlanStructSeq_out _lp_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_SiteOffsetPlans(::CORBA::UShort _site_id,
                                                             ::itransport::SiteOffsetPlanStructSeq_out _site_op_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_SSOffsetPlans(const char* _region,
                                                           ::CORBA::UShort _ss_no,
                                                           ::itransport::SSOffsetPlanStructSeq_out _ss_op_lst) = 0;

          virtual ::CORBA::Long CO_Get_JEyeCamList(::itransport::JEyeCamInfoStructSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_Get_EqtStatus(const char* _eqt_id,
                                                 ::CORBA::Any_out _status,
                                                 ::itransport::Equip_AckStatus_Seq_out _ackSeq) = 0;

          virtual ::CORBA::Long CO_Get_VideoMonitorList(::itransport::VideoMonitorInfoStructSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_Get_TaggedEqtList(::itransport::EMASEqtInfoStructSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_Get_EqtTaggingStatus(const char* _eqt_id,
                                                        ::itransport::Equip_Tagging_out _tagging_status) = 0;

          virtual ::CORBA::Long CO_Get_SitePlanStatus(::CORBA::Long _siteId,
                                                      ::itransport::SitePlan_Status_out _planStatus) = 0;

          virtual ::CORBA::Long CO_Get_SiteInventory(::CORBA::Long _siteId,
                                                     ::CORBA::String_out _tel_line_ref) = 0;

          virtual ::CORBA::Long CO_Get_SitePhaseTime(::CORBA::Long _siteId,
                                                     ::itransport::StringList_out _phaseId_lst,
                                                     ::itransport::LongList_out _phase_time) = 0;

          virtual ::CORBA::Long CO_EMAS_Remote_Ctrl(const char* _User_ID,
                                                    const char* _Command_Id,
                                                    const char* _EquipmentId,
                                                    const char* _ControlTypeCode,
                                                    const char* _NewValue) = 0;

          virtual ::CORBA::Long CO_EMAS_Remote_Ctrl_Tagging(const char* _User_ID,
                                                            const char* _Command_Id,
                                                            const char* _EquipmentId,
                                                            const char* _ControlTypeCode,
                                                            ::CORBA::Short _NewValue,
                                                            const char* _Comments) = 0;

          virtual ::CORBA::Long CO_EMAS_Default_Remote_Ctrl(const char* _User_ID,
                                                            const char* _Command_Id,
                                                            const char* _EquipmentId,
                                                            const char* _ControlTypeCode) = 0;

          virtual ::CORBA::Long CO_EMAS_Strategy_Ctrl(const char* _User_ID,
                                                      const char* _EquipmentId,
                                                      const char* _ControlTypeCode,
                                                      const char* _NewValue) = 0;

          virtual ::CORBA::Long CO_EMAS_Avalanche_Filter(const char* _User_Id,
                                                         const char* _Command_Id,
                                                         const ::itransport::AvalanchFilterStruct& _filter) = 0;

          virtual ::CORBA::Long CO_Get_AvalancheFilter(::itransport::AvalanchFilterStruct_out _filter) = 0;

          virtual ::CORBA::UShort CO_GLIDE_SetCycleTime(const char* _userid,
                                                        ::CORBA::Long _siteId,
                                                        ::CORBA::UShort _cycleTime,
                                                        ::CORBA::UShort _lockTime) = 0;

          virtual ::CORBA::UShort CO_GLIDE_ClearCycleTimeLock(const char* _userid,
                                                              ::CORBA::Long _siteId) = 0;

          virtual ::CORBA::UShort CO_GLIDE_SetSplitPlan(const char* _userid,
                                                        ::CORBA::Long _siteId,
                                                        ::CORBA::UShort _splitPlan,
                                                        ::CORBA::UShort _lockTime) = 0;

          virtual ::CORBA::UShort CO_GLIDE_ClearSplitPlanLock(const char* _userid,
                                                              ::CORBA::Long _siteId) = 0;

          virtual ::CORBA::UShort CO_GLIDE_SetLinkPlan(const char* _userid,
                                                       ::CORBA::Long _siteId,
                                                       ::CORBA::UShort _linkPlan,
                                                       ::CORBA::UShort _offset,
                                                       ::CORBA::UShort _lockTime) = 0;

          virtual ::CORBA::UShort CO_GLIDE_ClearLinkPlanLock(const char* _userid,
                                                             ::CORBA::Long _siteId) = 0;

          virtual ::CORBA::UShort CO_GLIDE_SetMD(const char* _userid,
                                                 ::CORBA::Long _siteId,
                                                 ::CORBA::UShort _select,
                                                 ::CORBA::UShort _lockTime) = 0;

          virtual ::CORBA::UShort CO_GLIDE_ClearMDLock(const char* _userid,
                                                       ::CORBA::Long _siteId) = 0;

          virtual ::CORBA::UShort CO_GLIDE_SetActivePhaseSplit(const char* _userid,
                                                               ::CORBA::Long _siteId,
                                                               ::CORBA::Char _phaseId,
                                                               ::CORBA::Short _splitChange,
                                                               ::CORBA::UShort _changeType,
                                                               ::CORBA::UShort _lockTime) = 0;

          virtual ::CORBA::UShort CO_GLIDE_ClearActivePhaseSplitLock(const char* _userid,
                                                                     ::CORBA::Long _siteId) = 0;

          virtual ::CORBA::UShort CO_GLIDE_SetOffsetPlan(const char* _userid,
                                                         ::CORBA::Long _siteId,
                                                         ::CORBA::UShort _offsetPlan,
                                                         ::CORBA::UShort _lockTime) = 0;

          virtual ::CORBA::UShort CO_GLIDE_ClearOffsetPlanLock(const char* _userid,
                                                               ::CORBA::Long _siteId) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSiteFullStatus(const char* _userid,
                                                             ::CORBA::Long _siteId,
                                                             ::itransport::SiteFullStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSiteSummaryStatus(const char* _userid,
                                                                ::CORBA::Long _siteId,
                                                                ::itransport::SiteSummaryStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSiteAlarmStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              ::itransport::SiteAlarmStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSitePhaseStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              ::itransport::SitePhaseStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSitePlanStatus(const char* _userid,
                                                             ::CORBA::Long _siteId,
                                                             ::itransport::SitePlanStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSiteFlagsStatus(const char* _userid,
                                                              ::CORBA::Long _siteId,
                                                              ::itransport::SiteFlagsStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSiteSignalGroupStatus(const char* _userid,
                                                                    ::CORBA::Long _siteId,
                                                                    ::itransport::SiteSignalGroupStatusStruct_out _siteStatus) = 0;

          virtual ::CORBA::UShort CO_GLIDE_GetSiteCycleTimeStatus(const char* _userid,
                                                                  ::CORBA::Long _siteId,
                                                                  ::CORBA::UShort_out _nomCl,
                                                                  ::CORBA::UShort_out _reqCl) = 0;

          virtual ::CORBA::Long CO_Get_APS_Change_Limit(::CORBA::Short_out _limit) = 0;

          virtual ::CORBA::Long CO_Get_Lock_Duration(::CORBA::Short_out _minutes) = 0;

          virtual ::CORBA::Long CO_Get_Action_List(const char* _userid,
                                                   const char* _regionID,
                                                   ::itransport::StringSeq_out _act_list) = 0;

          virtual ::CORBA::Long CO_Get_Command_List(const char* _userid,
                                                    const char* _actionID,
                                                    ::itransport::StringSeq_out _cmd_list) = 0;

          virtual ::CORBA::Long CO_GetCurrentTechAlarms(::itransport::Tech_Alarm_Seq_out _alarm_lst) = 0;

          virtual ::CORBA::Long CO_TechAlarm_Ack(const char* _userid,
                                                 const char* _alarmID) = 0;

          virtual ::CORBA::Long CO_TechAlarm_Clear(const char* _userid,
                                                   const char* _alarmID) = 0;

          virtual ::CORBA::Long CO_ReadingAlarm_Clear(const char* _userid,
                                                      const char* _alarmID) = 0;

          virtual ::CORBA::Long CO_TechAlarm_False(const char* _userid,
                                                   const char* _alarmID) = 0;

          virtual ::CORBA::Long CO_GetCurrentReadingAlarms(::itransport::Reading_Alarm_Seq_out _alarm_lst) = 0;

          virtual ::CORBA::Long CO_Reading_Alarm_Ack(const char* _userid,
                                                     const char* _alarmID) = 0;

          virtual ::CORBA::Long CO_GetHistTechAlarms(const char* _AlarmSource,
                                                     ::CORBA::LongLong _StartDate,
                                                     ::CORBA::LongLong _EndDate,
                                                     ::itransport::Tech_Alarm_Seq_out _alarm_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_EmasTechAlarmDesc(::itransport::EmasTechAlarmDescStructSeq_out _eta_desc_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_GlideTechAlarmDesc(::itransport::GlideTechAlarmDescStructSeq_out _eta_desc_lst) = 0;

          virtual ::CORBA::Long CO_GetCurrentTrafficAlerts(::itransport::Traffic_Alert_Seq_out _alert_lst) = 0;

          virtual ::CORBA::Long CO_TrafficAlert_Ack(const char* _userid,
                                                    const char* _alertID,
                                                    ::CORBA::Char _qualif) = 0;

          virtual ::CORBA::Long CO_GetHistTrafficAlerts(const char* _AlertSource,
                                                        ::CORBA::LongLong _StartDate,
                                                        ::CORBA::LongLong _EndDate,
                                                        ::itransport::Traffic_Alert_Seq_out _alert_lst) = 0;

          virtual ::CORBA::Long CO_ViewTrafficAlert(const char* _userid,
                                                    const char* _alertID,
                                                    const char* _monID) = 0;

          virtual ::CORBA::Long CO_IR_New(const char* _userid,
                                          const ::itransport::Itpt_IR& _ir) = 0;

          virtual ::CORBA::Long CO_IR_Hist_Update(const char* _userid,
                                                  const ::itransport::Itpt_IR& _ir) = 0;

          virtual ::CORBA::Long CO_IR_Update(const char* _userid,
                                             const ::itransport::Itpt_IR& _ir,
                                             ::CORBA::Short _changed_part) = 0;

          virtual ::CORBA::Long CO_IR_Closure(const char* _userid,
                                              const ::itransport::Itpt_IR& _ir,
                                              ::CORBA::Short _changed_part) = 0;

          virtual ::CORBA::Long CO_IR_Finish(const char* _userid,
                                             ::CORBA::Long _irID) = 0;

          virtual ::CORBA::Long CO_IR_Delete(const char* _userid,
                                             ::CORBA::Long _irID) = 0;

          virtual ::CORBA::Long CO_IR_RemoveFromWeb(const char* _userid,
                                                    ::CORBA::Long _irID) = 0;

          virtual ::CORBA::Long CO_IP_Activate(const char* _userid,
                                               ::CORBA::Long _irID,
                                               ::CORBA::Long _ipID,
                                               const char* _execID,
                                               const ::itransport::IPCmdList& _cmd_list) = 0;

          virtual ::CORBA::Long CO_GetIR(const char* _userid,
                                         ::CORBA::Long _irID,
                                         ::itransport::Itpt_IR_out _ir,
                                         ::CORBA::Boolean_out _edit_flag) = 0;

          virtual ::CORBA::Long CO_ReleaseIR(const char* _userid,
                                             ::CORBA::Long _irID) = 0;

          virtual ::CORBA::Long CO_GetCurrentIRList(::itransport::Itpt_IR_Seq_out _ir_list) = 0;

          virtual ::CORBA::Long CO_GetCurrentIRUser(const char* _current_userid,
                                                    ::CORBA::Long _irID,
                                                    ::CORBA::String_out _old_userid,
                                                    ::CORBA::String_out _iwID) = 0;

          virtual ::CORBA::Long CO_GetHistIRList(::CORBA::LongLong _start_date,
                                                 ::CORBA::LongLong _end_date,
                                                 ::itransport::Itpt_IR_Seq_out _ir_list) = 0;

          virtual ::CORBA::Long CO_GetHistIRListByPlatNum(const char* _plat_num,
                                                          ::CORBA::LongLong _start_date,
                                                          ::CORBA::LongLong _end_date,
                                                          ::itransport::Itpt_IR_Seq_out _ir_list) = 0;

          virtual ::CORBA::Long CO_GetHistIR(const char* _userid,
                                             ::CORBA::Long _irID,
                                             ::itransport::Itpt_IR_out _ir) = 0;

          virtual ::CORBA::Long CO_GetHistJunctionIR(const char* _userid,
                                                     ::CORBA::Long _irID,
                                                     ::itransport::Itpt_IR_Seq_out _ir) = 0;

          virtual ::CORBA::Long CO_Get_HistIPList(const char* _userid,
                                                  ::CORBA::Long _ir_id,
                                                  ::itransport::IP_Struct_List_out _ip_list) = 0;

          virtual ::CORBA::Long CO_GetIRIDByELSID(const char* _userid,
                                                  ::CORBA::Long _els_id) = 0;

          virtual ::CORBA::Long CO_ViewIR(const char* _userid,
                                          ::CORBA::Long _IRID,
                                          const char* _monID) = 0;

          virtual ::CORBA::Long CO_GetConfig_PrdPlanList(::CORBA::Short _pp_type,
                                                         ::CORBA::Short _pp_zone,
                                                         ::CORBA::Short _fire_mode,
                                                         ::CORBA::Short _activation_flag,
                                                         ::itransport::PrdPlanHeaderStructSeq_out _pp_lst) = 0;

          virtual ::CORBA::Long CO_Get_PrdPlan(::CORBA::Long _PPId,
                                               ::itransport::PrdPlanStruct_out _pp) = 0;

          virtual ::CORBA::Long CO_Get_JetFanList(::itransport::EMJetFanListSeq_out _jflist) = 0;

          virtual ::CORBA::Long CO_GetConfig_SchPrdPlanList(::itransport::SchedulePrdPlanStructSeq_out _sch_pp_lst) = 0;

          virtual ::CORBA::Long CO_Get_SchPrdPlan(::CORBA::Long _PPId,
                                                  ::itransport::SchedulePrdPlanStructSeq_out _sch_pp_lst) = 0;

          virtual ::CORBA::Long CO_Get_ResPrdPlan(::CORBA::Long _PPId,
                                                  ::itransport::ResponsePrdPlanStructSeq_out _res_pp_lst) = 0;

          virtual ::CORBA::Long CO_Add_PrdPlan(const char* _userid,
                                               const ::itransport::PrdPlanStruct& _pp,
                                               ::CORBA::Long_out _pp_id,
                                               ::CORBA::Long_out _external_id) = 0;

          virtual ::CORBA::Long CO_Modify_PrdPlan(const char* _userid,
                                                  const ::itransport::PrdPlanStruct& _pp) = 0;

          virtual ::CORBA::Long CO_Delete_PrdPlan(const char* _userid,
                                                  ::CORBA::Long _PP_ID) = 0;

          virtual ::CORBA::Long CO_Add_SchedulePrdPlan(const char* _userid,
                                                       const ::itransport::SchedulePrdPlanStruct& _sch_pp,
                                                       ::CORBA::Long_out _sch_id) = 0;

          virtual ::CORBA::Long CO_Modify_SchedulePrdPlan(const char* _userid,
                                                          const ::itransport::SchedulePrdPlanStruct& _sch_pp) = 0;

          virtual ::CORBA::Long CO_Delete_SchedulePrdPlan(const char* _userid,
                                                          ::CORBA::Long _ScheduleID) = 0;

          virtual ::CORBA::Long CO_Add_ResponsePrdPlan(const char* _userid,
                                                       const ::itransport::ResponsePrdPlanStruct& _res_pp,
                                                       ::CORBA::Long_out _res_id) = 0;

          virtual ::CORBA::Long CO_Modify_ResponsePrdPlan(const char* _userid,
                                                          const ::itransport::ResponsePrdPlanStruct& _res_pp) = 0;

          virtual ::CORBA::Long CO_Delete_ResponsePrdPlan(const char* _userid,
                                                          ::CORBA::Long _ResponseID) = 0;

          virtual ::CORBA::Long CO_PrdPlan_Activate(const char* _userid,
                                                    const ::itransport::PrdPlanHeaderStruct& _plan,
                                                    const char* _execID,
                                                    ::CORBA::Long _fireAreaID) = 0;

          virtual ::CORBA::Long CO_PrdPlan_Release(const char* _userid,
                                                   const ::itransport::PrdPlanHeaderStruct& _plan,
                                                   const char* _execID) = 0;

          virtual ::CORBA::Long CO_Get_FirePlans(::CORBA::Short _fire_area_id,
                                                 ::CORBA::Short _activation_flag,
                                                 ::itransport::PrdPlanStructSeq_out _pp_lst) = 0;

          virtual ::CORBA::Long CO_Put_LockList(const char* _iwID,
                                                const ::itransport::LockListStructSeq& _lock_list) = 0;

          virtual ::CORBA::Long CO_View_Cmd_Log(::CORBA::LongLong _start_date,
                                                ::CORBA::LongLong _end_date,
                                                const char* _user_id,
                                                const char* _type,
                                                ::itransport::HistCmdLogForViewingSeq_out _cmd_log) = 0;

          virtual ::CORBA::Long CO_Upload_Ope_Cmd_Log(const ::itransport::HistOpeCmdLogStructSeq& _cmd_log) = 0;

          virtual ::CORBA::Long CO_Upload_Eqp_Cmd_Log(const ::itransport::HistEqpCmdLogStructSeq& _cmd_log) = 0;

          virtual ::CORBA::Long CO_Upload_Ir_Cmd_Log(const ::itransport::HistIrCmdLogStructSeq& _cmd_log) = 0;

          virtual ::CORBA::Long CO_Upload_PP_Cmd_Log(const ::itransport::HistPPCmdLogStructSeq& _cmd_log) = 0;

          virtual ::CORBA::Long CO_User_Login(const char* _iw_id,
                                              const char* _user_id,
                                              const ::itransport::OctetList& _zone_id,
                                              const char* _profile_id,
                                              const char* _profile_desc,
                                              ::CORBA::Short _training_flag) = 0;

          virtual ::CORBA::Long CO_User_Logout(const char* _iw_id,
                                               const char* _user_id) = 0;

          virtual ::CORBA::Long CO_Get_CurrentZoneIwUserInfo(::itransport::ZoneIwUserInfoStructSeq_out _cur_ziu_lst) = 0;

          virtual ::CORBA::Long CO_Force_User_Logout(const char* _superuser_id,
                                                     const char* _user_id) = 0;

          virtual ::CORBA::Long CO_Switch_TEM(const char* _user_id,
                                              ::CORBA::Short _onoff) = 0;

          virtual ::CORBA::Long CO_Switch_IW_GIS(const char* _user_id,
                                                 ::CORBA::Short _onoff) = 0;

          virtual ::CORBA::Long CO_Switch_to_PCM(const char* _user_id) = 0;

          virtual ::CORBA::Long CO_Shutdown_OIM(const char* _userid) = 0;

          virtual ::CORBA::Long CO_Cmd_Log(const char* _userid,
                                           const char* _cmd_type,
                                           const char* _cmd_detail) = 0;

          virtual ::CORBA::Long CO_Reload_OIE_Prop(const char* _userid) = 0;

          virtual ::CORBA::Long CO_DEM_Status(const char* _userid) = 0;

          virtual ::CORBA::Long CO_System_Status(const char* _iw_id,
                                                 ::itransport::System_Status_out _system_status) = 0;

          virtual ::CORBA::Long CO_Generate_FaxNo(const char* _userid) = 0;

          virtual ::CORBA::Long CO_StartT3(const char* _userid,
                                           ::CORBA::Boolean _start) = 0;

          virtual ::CORBA::Long CO_Get_AID_Status(const char* _userid,
                                                  ::CORBA::Boolean _ewayFlag) = 0;

          virtual ::CORBA::Long CO_Set_AID_Status(const char* _userid,
                                                  ::CORBA::Boolean _ewayFlag,
                                                  ::CORBA::Boolean _status) = 0;

          virtual ::CORBA::Long CO_Get_Hist_EquipmentStatus(const char* _userid,
                                                            ::CORBA::LongLong _startTime,
                                                            ::CORBA::LongLong _endTime,
                                                            ::itransport::His_Equip_Status_Seq_out _status) = 0;

          virtual ::CORBA::Long CO_Get_IPList(const char* _userid,
                                              ::CORBA::Long _ir_id,
                                              ::itransport::IP_Struct_List_out _ip_list) = 0;

          virtual ::CORBA::Long CO_Get_IPCmdList(const char* _userid,
                                                 ::CORBA::Long _ir_id,
                                                 ::CORBA::Long _ip_id,
                                                 ::itransport::IPCmdList_out _cmd_list) = 0;

          virtual ::CORBA::Long CO_IPCmdStatusRefresh(const char* _userid,
                                                      ::CORBA::Long _ir_id,
                                                      ::CORBA::Long _ip_id,
                                                      ::itransport::IPCmdList& _cmd_list) = 0;

          virtual ::CORBA::Long CO_Get_APList(const char* _userid,
                                              ::CORBA::Long _ir_id,
                                              ::itransport::AP_Struct_List_out _ap_list1,
                                              ::itransport::AP_Struct_List_out _ap_list2) = 0;

          virtual ::CORBA::Long CO_Get_APCmdList(const char* _userid,
                                                 ::CORBA::Long _ir_id,
                                                 ::CORBA::Long _ap_id1,
                                                 ::itransport::APCmdList_out _cmd_list1,
                                                 ::CORBA::Long _ap_id2,
                                                 ::itransport::APCmdList_out _cmd_list2) = 0;

          virtual ::CORBA::Long CO_APCmdStatusRefresh(const char* _userid,
                                                      ::CORBA::Long _ir_id,
                                                      ::CORBA::Long _ap_id1,
                                                      ::itransport::APCmdList& _cmd_list1,
                                                      ::CORBA::Long _ap_id2,
                                                      ::itransport::APCmdList& _cmd_list2) = 0;

          virtual ::CORBA::Long CO_AP_Activate(const char* _userid,
                                               ::CORBA::Long _ir_id,
                                               const char* _exec_id,
                                               ::CORBA::Long _ap_id1,
                                               const ::itransport::APCmdList& _cmd_list1,
                                               ::CORBA::Long _ap_id2,
                                               const ::itransport::APCmdList& _cmd_list2) = 0;

          virtual ::CORBA::Long CO_IP_Manual(const char* _userid,
                                             ::CORBA::Long _ir_id,
                                             ::CORBA::Boolean _manul) = 0;

          virtual ::CORBA::Long CO_GetHistReadingAlarms(::CORBA::LongLong _StartDate,
                                                        ::CORBA::LongLong _EndDate,
                                                        ::itransport::Reading_Alarm_Seq_out _alarm_lst) = 0;

          virtual ::CORBA::Long CO_GetIWPwdPolicy(::CORBA::Long_out _expiry_period,
                                                  ::CORBA::Long_out _grace_period,
                                                  ::CORBA::Long_out _retry_count) = 0;

          virtual ::CORBA::Long CO_WriteIWPwdPolicy(const char* _userid,
                                                    ::CORBA::Long _expiry_period,
                                                    ::CORBA::Long _grace_period,
                                                    ::CORBA::Long _retry_count) = 0;

          virtual ::CORBA::Long CO_GetEway_Config_VMS_Lib(const char* _userid,
                                                          ::itransport::Eway_Config_VMS_Lib_Seq_out _config_list) = 0;

          virtual ::CORBA::Long CO_IW_MSG(const char* _iwid, const char* _msg) = 0;

          virtual ::CORBA::Long CO_GetLandmark(const char* _user_id,
                                               const ::itransport::Itpt_IR& _ir,
                                               ::itransport::StringList_out _landMarks) = 0;

          virtual ::CORBA::Long CO_UMH_SendEMASAlarm(const char* _user_id,
                                                     const ::itransport::Tech_Alarm_EMAS& _alarm) = 0;

          virtual ::CORBA::Long CO_UMH_SendGLIDEAlarm(const char* _user_id,
                                                      const ::itransport::Tech_Alarm_GLIDE& _alarm) = 0;

          virtual ::CORBA::Long CO_UMH_SendOPEAlarm(const char* _user_id,
                                                    const ::itransport::ITPT_UMH_ITSAlarmOpen& _alarm) = 0;

          virtual ::CORBA::Long CO_UMH_CancelSending(const char* _user_id,
                                                     const char* _alarm_id) = 0;

          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_EMAS(const char* _user_id,
                                                            const ::itransport::Tech_Alarm_EMAS& _alarm,
                                                            ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_GLIDE(const char* _user_id,
                                                             const ::itransport::Tech_Alarm_GLIDE& _alarm,
                                                             ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_UMH_CallinAlarm_False(const char* _user_id,
                                                         const char* _alarm_id) = 0;

          virtual ::CORBA::Long CO_UMH_CallinAlarm_Close(const char* _user_id,
                                                         const char* _alarm_id) = 0;

          virtual ::CORBA::Long CO_UMH_CurrentWorkOrder(const char* _user_id,
                                                        ::itransport::UMH_ITPT_WO_List_out _wo_list) = 0;

          virtual ::CORBA::Long CO_UMH_WorkOrderChildren(const char* _user_id,
                                                         const char* _wo_id,
                                                         ::itransport::UMH_ITPT_WO_List_out _children) = 0;

          virtual ::CORBA::Long CO_UMH_HistWorkOrder72hr(const char* _user_id,
                                                         ::itransport::UMH_ITPT_WO_List_out _wo_list) = 0;

          virtual ::CORBA::Long CO_UMH_AnyWorkOrder(const char* _user_id,
                                                    const char* _wo_id,
                                                    ::itransport::UMH_ITPT_WO_out _wo) = 0;

          virtual ::CORBA::Long CO_UMH_HistWorkOrder(const char* _user_id,
                                                     ::CORBA::LongLong _startTime,
                                                     ::CORBA::LongLong _endTime,
                                                     ::itransport::UMH_ITPT_WO_List_out _wo_list) = 0;

          virtual ::CORBA::Long CO_UMH_CurrentOPEStatus(const char* _user_id,
                                                        ::itransport::OPE_Status_List_out _ope_list) = 0;

          virtual ::CORBA::Long CO_UMH_Get_FailureClass(const char* _iw_id,
                                                        ::itransport::UMH_FailureClass_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_Get_ProblemCode(const char* _iw_id,
                                                       ::itransport::UMH_ProblemCode_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_Get_SignalInv(const char* _iw_id,
                                                     ::itransport::UMH_SignalInv_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_Get_LaborCode(const char* _iw_id,
                                                     ::itransport::UMH_LaborCode_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_Get_Contractor(const char* _iw_id,
                                                      ::itransport::UMH_Contractor_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_Get_WO_Status(const char* _iw_id,
                                                     ::itransport::UMH_WO_Status_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_WO_Priority(const char* _iw_id,
                                                   ::itransport::UMH_WO_Priority_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_UMH_WO_Hierarchy(const char* _iw_id,
                                                    ::itransport::UMH_WO_Hierarchy_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_Get_CallerOrigin(const char* _iw_id,
                                                                ::itransport::StringSeq_out _origin_lst) = 0;

          virtual ::CORBA::Long CO_Get_Eway_Ent_Ext_Desc(const char* _iw_id,
                                                         ::itransport::Eway_Ent_Ext_Desc_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_Get_GLIDE_Tech_Alarm_Desc(const char* _iw_id,
                                                             ::itransport::GLIDE_Tech_Alarm_Desc_Seq_out _list) = 0;

          virtual ::CORBA::Long CO_ConfirmDuplicate_Alarm(const char* _user_id,
                                                          ::CORBA::Long _unique_id,
                                                          ::CORBA::Boolean _confirm) = 0;

          virtual ::CORBA::Long CO_GetDuplicate_Alarms(const char* _user_id,
                                                       ::itransport::UMH_Dup_Alarm_List_out _dup_alarm_list) = 0;

          virtual ::CORBA::Long CO_GetKPEEqtStatus(::itransport::KPEEqtStatusSeq_out _statusList) = 0;

          virtual ::CORBA::Long CO_Get_KPECamList(::itransport::KPECamInfoStructSeq_out _list) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_New_JEye(const char* _user_id,
                                                        const ::itransport::Tech_Alarm_JEYE& _alarm,
                                                        ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_Update_PMCS(const char* _user_id,
                                                           const ::itransport::Reading_Alarm_PMCS& _alarm,
                                                           ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_Update_Fire(const char* _user_id,
                                                           const ::itransport::Reading_Alarm_Fire& _alarm,
                                                           ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_Update_Threshold(const char* _user_id,
                                                                const ::itransport::Tech_Alarm_TTDThreshold& _alarm,
                                                                ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_UMH_SendJEyeAlarm(const char* _user_id,
                                                     const ::itransport::Tech_Alarm_JEYE& _alarm) = 0;

          virtual ::CORBA::Long CO_UMH_SendPMCSAlarm(const char* _user_id,
                                                     const ::itransport::Reading_Alarm_PMCS& _alarm) = 0;

          virtual ::CORBA::Long CO_UMH_SendFireAlarm(const char* _user_id,
                                                     const ::itransport::Reading_Alarm_Fire& _alarm) = 0;

          virtual ::CORBA::Long CO_UMH_SendThresholdAlarm(const char* _user_id,
                                                          const ::itransport::Tech_Alarm_TTDThreshold& _alarm) = 0;

          virtual ::CORBA::Long CO_Config_SendExtLink(const char* _user_id,
                                                      const ::itransport::Interface_Status& _info) = 0;

          virtual ::CORBA::Long CO_Get_SendExtLink(const char* _user_id,
                                                   ::itransport::Interface_Status_Seq_out _infos) = 0;

          virtual ::CORBA::Long CO_GetJEyeEquipmentList(const char* _user_id,
                                                        ::itransport::JEyeEquipment_Seq_out _eqts) = 0;

          virtual ::CORBA::Long CO_GetIRIDByELSID_KPE(const char* _userid,
                                                      ::CORBA::Long _els_id) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_New_ST(const char* _user_id,
                                                      const ::itransport::Tech_Alarm_ST& _alarm,
                                                      ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_UMH_SendSTAlarm(const char* _user_id,
                                                   const ::itransport::Tech_Alarm_ST& _alarm) = 0;

          virtual ::CORBA::Long CO_CallinAlarm_Update_ST(const char* _user_id,
                                                         const ::itransport::Reading_Alarm_ST& _alarm,
                                                         ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_UMH_SendSTReadingAlarm(const char* _user_id,
                                                          const ::itransport::Reading_Alarm_ST& _alarm) = 0;

          virtual ::CORBA::Long CO_GetEMASTunnelVMSEqtList(::itransport::StringSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_ITSPicCode(const char* _its_id,
                                                        const char* _pic_type,
                                                        ::itransport::ITSPicCodeStructSeq_out _picc_lst) = 0;

          virtual ::CORBA::Long CO_Add_ITSPicCode(const char* _userid,
                                                  const ::itransport::ITSPicCodeStruct& _picc) = 0;

          virtual ::CORBA::Long CO_Modify_ITSPicCode(const char* _userid,
                                                     const ::itransport::ITSPicCodeStruct& _picc) = 0;

          virtual ::CORBA::Long CO_Delete_ITSPicCode(const char* _userid,
                                                     const ::itransport::ITSPicCodeStruct& _picc) = 0;

          virtual ::CORBA::Long CO_Get_EquipmentList(const char* _eqt_type,
                                                     const char* _its_id,
                                                     ::itransport::EMASEqtInfoStructSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_Get_EqtStatus_ST(const char* _eqt_id,
                                                    ::CORBA::Any_out _status) = 0;

          virtual ::CORBA::Long CO_Get_ST_Default_VMS_Color(::itransport::ST_VMS_Type _vmsType,
                                                            ::CORBA::String_out _value) = 0;

          virtual ::CORBA::Long CO_Get_VMSLibrary_ST(::itransport::ST_VMS_Type _vmsType,
                                                     ::CORBA::Short _eway_code,
                                                     ::CORBA::Long _cate,
                                                     ::itransport::T_ST_VMS_Seq_out _vmsSeq) = 0;

          virtual ::CORBA::Long CO_UpdateList_VMSLibrary_ST(::itransport::ST_VMS_Type _vmsType,
                                                            const char* _userid,
                                                            ::CORBA::Short _eway_code,
                                                            ::CORBA::Long _cate,
                                                            const ::itransport::T_ST_VMS_Seq& _vmsSeq) = 0;

          virtual ::CORBA::Long CO_Get_TaggedEqtList_ST(::itransport::EMASEqtInfoStructSeq_out _eqt_lst) = 0;

          virtual ::CORBA::Long CO_Get_RBBIMessageList_ST(::CORBA::Short _zone_id,
                                                          ::itransport::RBBI_Message_StructSeq_out _rbbi_lst) = 0;

          virtual ::CORBA::Long CO_IR_ClearFirePlan(const char* _userid) = 0;

          virtual ::CORBA::Long CO_ST_Remote_Ctrl(const char* _User_ID,
                                                  const char* _Command_Id,
                                                  const char* _EquipmentId,
                                                  const char* _ControlTypeCode,
                                                  const char* _NewValue) = 0;

          virtual ::CORBA::Long CO_ST_Remote_Ctrl_Tagging(const char* _User_ID,
                                                          const char* _Command_Id,
                                                          const char* _EquipmentId,
                                                          const char* _ControlTypeCode,
                                                          ::CORBA::Short _NewValue,
                                                          const char* _Comments) = 0;

          virtual ::CORBA::Long CO_ST_Default_Remote_Ctrl(const char* _User_ID,
                                                          const char* _Command_Id,
                                                          const char* _EquipmentId,
                                                          const char* _ControlTypeCode) = 0;

          virtual ::CORBA::Long CO_GetConfig_EwayVmsCate(::CORBA::Short _eway_code,
                                                         ::itransport::VMSLibGeneralStructSeq_out _cate_list) = 0;

          virtual ::CORBA::Long CO_Get_FirePlans_ST(::CORBA::Short _fire_area_id,
                                                    ::CORBA::Short _activation_flag,
                                                    ::itransport::PrdPlanStructSeq_out _pp_lst) = 0;

          virtual ::CORBA::Long CO_GetEMASNoRTStatus(::itransport::EMAS_NoRT_StructSeq_out _noRTList) = 0;

          virtual ::CORBA::Long CO_EMASNoRTAck(const char* _EquipmentId,
                                               const char* _attrCode) = 0;

          virtual ::CORBA::Long CO_JunctionIR_New(const char* _userid,
                                                  const ::itransport::Itpt_IR_Seq& _junction_ir) = 0;

          virtual ::CORBA::Long CO_JunctionIR_Update(const char* _userid,
                                                     const ::itransport::Itpt_IR_Seq& _junction_ir) = 0;

          virtual ::CORBA::Long CO_JunctionIR_Closure(const char* _userid,
                                                      const ::itransport::Itpt_IR_Seq& _junction_ir) = 0;

          virtual ::CORBA::Long CO_JunctionIR_Hist_Update(const char* _userid,
                                                          const ::itransport::Itpt_IR_Seq& _junction_ir) = 0;

          virtual ::CORBA::Long CO_JunctionIR_Get(const char* _userid,
                                                  ::CORBA::Long _irID,
                                                  ::itransport::Itpt_IR_Seq_out _ir,
                                                  ::CORBA::Boolean_out _edit_flag) = 0;

          virtual ::CORBA::Long CO_GetVMSTemplateList(const char* _system,
                                                      const char* _equipmentType,
                                                      ::itransport::StringSeq_out _templateName,
                                                      ::itransport::StringSeq_out _content) = 0;

          virtual ::CORBA::Long CO_GetEac_Config_VMS_Lib(const char* _userid,
                                                         ::itransport::Eac_Config_VMS_Lib_Seq_out _config_list) = 0;

          virtual ::CORBA::Long CO_GetPgs_Config_VMS_Lib(const char* _userid,
                                                         ::itransport::Pgs_Config_VMS_Lib_Seq_out _config_list) = 0;

          virtual ::CORBA::Long CO_GetVMS1Library(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_VMS1_Seq_out _vms1seq) = 0;

          virtual ::CORBA::Long CO_GetVMS2Library(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_VMS2_Seq_out _vms2seq) = 0;

          virtual ::CORBA::Long CO_GetCVMSLibrary(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_CVMS_Seq_out _cvmsseq) = 0;

          virtual ::CORBA::Long CO_GetRVMSLibrary(::CORBA::Short _eac_code,
                                                  ::CORBA::Long _cate,
                                                  ::itransport::T_RVMS_Seq_out _rvmsseq) = 0;

          virtual ::CORBA::Long CO_UpdateListVMS1Library(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_VMS1_Seq& _vms1seq) = 0;

          virtual ::CORBA::Long CO_UpdateListVMS2Library(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_VMS2_Seq& _vms2seq) = 0;

          virtual ::CORBA::Long CO_UpdateListCVMSLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_CVMS_Seq& _cvmsseq) = 0;

          virtual ::CORBA::Long CO_UpdateListRVMSLibrary(const char* _userid,
                                                         ::CORBA::Short _eway_code,
                                                         ::CORBA::Long _cate,
                                                         const ::itransport::T_RVMS_Seq& _rvmsseq) = 0;

          virtual ::CORBA::Long CO_Get_VMSDefMsg_By_RoadCode(const char* _vms_type,
                                                             ::CORBA::Short _road_code,
                                                             ::itransport::StringList_out _eqt_id_lst,
                                                             ::itransport::StringList_out _def_msg_lst) = 0;

          virtual ::CORBA::Long CO_GetEAEquipmentList(const char* _equipmentType,
                                                      ::itransport::EAEqtInfoStructSeq_out _eaEquipList) = 0;

          virtual ::CORBA::Long CO_GetPGSEquipmentList(const char* _equipmentType,
                                                       ::itransport::PGSEqtInfoStructSeq_out _eaEquipList) = 0;

          virtual ::CORBA::Long CO_GetConfigEAEquipMapping(::itransport::EaEqtLinkMappingStructSeq_out _wcs_link_lst) = 0;

          virtual ::CORBA::Long CO_GetEAEqtStatus(::itransport::EAEqt_Status_Seq_out _opeStatusSeq) = 0;

          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_EA(const char* _user_id,
                                                          const ::itransport::Tech_Alarm_EA& _alarm,
                                                          ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_UMH_SendEAAlarm(const char* _user_id,
                                                   const ::itransport::Tech_Alarm_EA& _alarm) = 0;

          virtual ::CORBA::Long CO_EA_Remote_Ctrl(const char* _User_ID,
                                                  const char* _Command_ID,
                                                  const ::itransport::EARemoteCtrlData& _remoteCtrl) = 0;

          virtual ::CORBA::Long CO_EA_Remote_Ctrl_Tagging(const char* _User_ID,
                                                          const char* _equipmentId,
                                                          ::CORBA::Short _mode) = 0;

          virtual ::CORBA::Long CO_GetAlertSnapshot(const char* _userID,
                                                    const char* _alertID) = 0;

          virtual ::CORBA::Long CO_GetEndPointCorridorID(const char* _road_name,
                                                         ::CORBA::Float _km_mark,
                                                         ::CORBA::Short _dir,
                                                         ::CORBA::Long_out _eac_id) = 0;

          virtual ::CORBA::Long CO_EA_Default_VMSMSG_Set(const char* _EquipmentId,
                                                         const char* _cmd) = 0;

          virtual ::CORBA::Long CO_GetItptEquipmentList(const char* _equipmentType,
                                                        ::itransport::ItptEqtInfoStructSeq_out _itptEquipList) = 0;

          virtual ::CORBA::Long CO_UMH_CallinAlarm_New_Itpt(const char* _user_id,
                                                            const ::itransport::Tech_Alarm_Itpt& _alarm,
                                                            ::CORBA::Boolean _send) = 0;

          virtual ::CORBA::Long CO_Messenger_GetOnlineUserList(::itransport::StringSeq_out _userList) = 0;

          virtual ::CORBA::Long CO_Messenger_SendMessage(const char* _userId,
                                                         const ::itransport::StringSeq& _userList,
                                                         const char* _message) = 0;

          virtual ::CORBA::Long CO_Messenger_GetLog(const char* _userId,
                                                    ::CORBA::LongLong _startTime,
                                                    ::CORBA::LongLong _endTime,
                                                    ::itransport::MessengerLogItemSeq_out _log) = 0;

          virtual ::CORBA::Long CO_GetVmsTemplateConfig(::itransport::VmsTemplateSeq_out _templateList) = 0;

          virtual ::CORBA::Long CO_Restart_Visinotify(const char* _userid) = 0;

          virtual ::CORBA::Long CO_GetEmasImageSnapshot(const char* _userid,
                                                        const char* _alertId,
                                                        ::itransport::byteSeq_out _snapshotFile) = 0;

          virtual ::CORBA::Long CO_GetTIPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 ::itransport::T_TIP_Seq_out _tipSeq) = 0;

          virtual ::CORBA::Long CO_GetTEPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 ::itransport::T_TEP_Seq_out _tepSeq) = 0;

          virtual ::CORBA::Long CO_GetTTPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 ::itransport::T_TTP_Seq_out _ttpSeq) = 0;

          virtual ::CORBA::Long CO_GetTSPLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 ::itransport::T_TSP_Seq_out _tspSeq) = 0;

          virtual ::CORBA::Long CO_GetTICLibrary(::CORBA::Short _eway_code,
                                                 ::CORBA::Long _cate,
                                                 ::itransport::T_TIC_Seq_out _ticSeq) = 0;

          virtual ::CORBA::Long CO_UpdateListTIPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const ::itransport::T_TIP_Seq& _tipSeq) = 0;

          virtual ::CORBA::Long CO_UpdateListTEPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const ::itransport::T_TEP_Seq& _tepSeq) = 0;

          virtual ::CORBA::Long CO_UpdateListTTPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const ::itransport::T_TTP_Seq& _ttpSeq) = 0;

          virtual ::CORBA::Long CO_UpdateListTSPLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const ::itransport::T_TSP_Seq& _tspSeq) = 0;

          virtual ::CORBA::Long CO_UpdateListTICLibrary(const char* _userid,
                                                        ::CORBA::Short _eway_code,
                                                        ::CORBA::Long _cate,
                                                        const ::itransport::T_TIC_Seq& _ticSeq) = 0;

          virtual ::CORBA::Long CO_GetEmasToggleDuration(const char* _equipmentType,
                                                         ::CORBA::Short_out _duration) = 0;

          virtual ::CORBA::Long CO_SetEmasToggleDuration(const char* _userid,
                                                         const char* _equipmentType,
                                                         ::CORBA::Short _duration) = 0;

          virtual ::CORBA::Long CO_EMAS_Full_Graphic_Remote_Ctrl(const char* _User_ID,
                                                                 const char* _Command_ID,
                                                                 const ::itransport::RemoteControl& _remoteCtrl) = 0;

          virtual ::CORBA::Long CO_Update_Event_Count(const char* _iw_id,
                                                      ::CORBA::Long _num_event) = 0;

          virtual ::CORBA::Long CO_Inform_Issue_Login(const char* _iw_id) = 0;

          virtual ::CORBA::Long CO_GetConfig_IRSpeedBand(::itransport::IRSpeedBandListSeq_out _speed_band_lst) = 0;

          virtual ::CORBA::Long CO_GetConfig_IRSpeedPicCode(::itransport::IRSpeedPicCodeListSeq_out _ir_speed_pic_lst) = 0;

          virtual ::CORBA::Long CO_Get_IRSpeed(::CORBA::Long _ir_id,
                                               ::itransport::IRSpeed_out _ir_speed) = 0;

          virtual ::CORBA::Long CO_Get_AllIRSpeed(::itransport::IRSpeedSeq_out _all_ir_speed) = 0;

          // Skeleton Operations implemented automatically
          virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
            if (_info == *::itransport::oim::oie::corba::IW_OIE_Interface_ops::_desc())
              return (void*)(::itransport::oim::oie::corba::IW_OIE_Interface_ops*)this;
            return (void*)NULL;
          }

          static void _CO_GetConfig_IWUser(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetConfig_IWFunc(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetConfig_IWUserProfile(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_Add_IWUser(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_Modify_IWUser(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Delete_IWUser(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Add_IWUserProfile(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Modify_IWUserProfile(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Delete_IWUserProfile(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetConfig_TTDThreshold(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Get_TTDThreshold(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_Modify_TTDThreshold(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GetFactor_TTDThreshold(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Get_VMSDefMsg(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Get_VMSDefMsg_By_Eway(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Modify_VMSDefMsg(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetConfig_Recipients(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetConfig_RecipientGroups(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_GetConfig_RGMappings(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Add_Recipient(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Modify_Recipient(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_Delete_Recipient(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_Add_RecipientGroup(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Delete_RecipientGroup(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateList_RGMapping(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetConfig_PicCode(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Add_PicCode(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_Modify_PicCode(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Delete_PicCode(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetConfig_VmsMsgCate(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Get_TIDLibrary(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Get_TMDLibrary(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Get_TEDLibrary(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Get_TTDLibrary(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Add_VMSCategory(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_Rename_VMSCategory(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Delete_VMSCategory(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_UpdateList_TIDLibrary(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateList_TMDLibrary(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateList_TEDLibrary(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateList_TTDLibrary(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Import_VMSLibrary(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Export_VMSLibrary(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_GetConfig_Eway(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetConfig_GlideRegion(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_GetConfig_GlideSite(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GetConfig_EmasEquipMapping(void *_obj,
                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                     const char *_oper,
                                                     VISReplyHandler& handler);

          static void _CO_Get_GlideDetLinkMapping(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_GetConfig_SaDetMapping(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetConfig_Zone(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetConfig_ZoneCoverage(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Get_EqtZone(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_Get_NodeZone(void *_obj,
                                       ::CORBA::MarshalInBuffer &_istrm,
                                       const char *_oper,
                                       VISReplyHandler& handler);

          static void _CO_GetConfig_FireAreaList(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetConfig_FireAreaPlanMapping(void *_obj,
                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                        const char *_oper,
                                                        VISReplyHandler& handler);

          static void _CO_GetConfig_IrLabelData(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateList_IrLabelData(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Get_FaxTempl(void *_obj,
                                       ::CORBA::MarshalInBuffer &_istrm,
                                       const char *_oper,
                                       VISReplyHandler& handler);

          static void _CO_Update_FaxTempl(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_GetConfig_PTZLockStatus(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_Set_PTZLockStatus(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_GetConfig_CyclePlans(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetConfig_SplitPlans(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetConfig_LinkPlans(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GetConfig_SiteOffsetPlans(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_GetConfig_SSOffsetPlans(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_Get_JEyeCamList(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_Get_EqtStatus(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Get_VideoMonitorList(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Get_TaggedEqtList(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Get_EqtTaggingStatus(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Get_SitePlanStatus(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Get_SiteInventory(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Get_SitePhaseTime(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_EMAS_Remote_Ctrl(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_EMAS_Remote_Ctrl_Tagging(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_EMAS_Default_Remote_Ctrl(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_EMAS_Strategy_Ctrl(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_EMAS_Avalanche_Filter(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Get_AvalancheFilter(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GLIDE_SetCycleTime(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_GLIDE_ClearCycleTimeLock(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_GLIDE_SetSplitPlan(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_GLIDE_ClearSplitPlanLock(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_GLIDE_SetLinkPlan(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_GLIDE_ClearLinkPlanLock(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_GLIDE_SetMD(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_GLIDE_ClearMDLock(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_GLIDE_SetActivePhaseSplit(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_GLIDE_ClearActivePhaseSplitLock(void *_obj,
                                                          ::CORBA::MarshalInBuffer &_istrm,
                                                          const char *_oper,
                                                          VISReplyHandler& handler);

          static void _CO_GLIDE_SetOffsetPlan(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GLIDE_ClearOffsetPlanLock(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_GLIDE_GetSiteFullStatus(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_GLIDE_GetSiteSummaryStatus(void *_obj,
                                                     ::CORBA::MarshalInBuffer &_istrm,
                                                     const char *_oper,
                                                     VISReplyHandler& handler);

          static void _CO_GLIDE_GetSiteAlarmStatus(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_GLIDE_GetSitePhaseStatus(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_GLIDE_GetSitePlanStatus(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_GLIDE_GetSiteFlagsStatus(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_GLIDE_GetSiteSignalGroupStatus(void *_obj,
                                                         ::CORBA::MarshalInBuffer &_istrm,
                                                         const char *_oper,
                                                         VISReplyHandler& handler);

          static void _CO_GLIDE_GetSiteCycleTimeStatus(void *_obj,
                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                       const char *_oper,
                                                       VISReplyHandler& handler);

          static void _CO_Get_APS_Change_Limit(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Get_Lock_Duration(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Get_Action_List(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_Get_Command_List(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetCurrentTechAlarms(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_TechAlarm_Ack(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_TechAlarm_Clear(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_ReadingAlarm_Clear(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_TechAlarm_False(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_GetCurrentReadingAlarms(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_Reading_Alarm_Ack(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_GetHistTechAlarms(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_GetConfig_EmasTechAlarmDesc(void *_obj,
                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                      const char *_oper,
                                                      VISReplyHandler& handler);

          static void _CO_GetConfig_GlideTechAlarmDesc(void *_obj,
                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                       const char *_oper,
                                                       VISReplyHandler& handler);

          static void _CO_GetCurrentTrafficAlerts(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_TrafficAlert_Ack(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetHistTrafficAlerts(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_ViewTrafficAlert(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_IR_New(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                                 const char *_oper, VISReplyHandler& handler);

          static void _CO_IR_Hist_Update(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_IR_Update(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _CO_IR_Closure(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_IR_Finish(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _CO_IR_Delete(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _CO_IR_RemoveFromWeb(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_IP_Activate(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_GetIR(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                                const char *_oper, VISReplyHandler& handler);

          static void _CO_ReleaseIR(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _CO_GetCurrentIRList(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetCurrentIRUser(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetHistIRList(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_GetHistIRListByPlatNum(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetHistIR(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _CO_GetHistJunctionIR(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Get_HistIPList(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetIRIDByELSID(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_ViewIR(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                                 const char *_oper, VISReplyHandler& handler);

          static void _CO_GetConfig_PrdPlanList(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Get_PrdPlan(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_Get_JetFanList(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetConfig_SchPrdPlanList(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_Get_SchPrdPlan(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Get_ResPrdPlan(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Add_PrdPlan(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_Modify_PrdPlan(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Delete_PrdPlan(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Add_SchedulePrdPlan(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_Modify_SchedulePrdPlan(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Delete_SchedulePrdPlan(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Add_ResponsePrdPlan(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_Modify_ResponsePrdPlan(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Delete_ResponsePrdPlan(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_PrdPlan_Activate(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_PrdPlan_Release(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_Get_FirePlans(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Put_LockList(void *_obj,
                                       ::CORBA::MarshalInBuffer &_istrm,
                                       const char *_oper,
                                       VISReplyHandler& handler);

          static void _CO_View_Cmd_Log(void *_obj,
                                       ::CORBA::MarshalInBuffer &_istrm,
                                       const char *_oper,
                                       VISReplyHandler& handler);

          static void _CO_Upload_Ope_Cmd_Log(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Upload_Eqp_Cmd_Log(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Upload_Ir_Cmd_Log(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Upload_PP_Cmd_Log(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_User_Login(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_User_Logout(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_Get_CurrentZoneIwUserInfo(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_Force_User_Logout(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Switch_TEM(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_Switch_IW_GIS(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Switch_to_PCM(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Shutdown_OIM(void *_obj,
                                       ::CORBA::MarshalInBuffer &_istrm,
                                       const char *_oper,
                                       VISReplyHandler& handler);

          static void _CO_Cmd_Log(void *_obj,
                                  ::CORBA::MarshalInBuffer &_istrm,
                                  const char *_oper, VISReplyHandler& handler);

          static void _CO_Reload_OIE_Prop(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_DEM_Status(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_System_Status(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_Generate_FaxNo(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_StartT3(void *_obj,
                                  ::CORBA::MarshalInBuffer &_istrm,
                                  const char *_oper, VISReplyHandler& handler);

          static void _CO_Get_AID_Status(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Set_AID_Status(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Get_Hist_EquipmentStatus(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_Get_IPList(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_Get_IPCmdList(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_IPCmdStatusRefresh(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Get_APList(void *_obj,
                                     ::CORBA::MarshalInBuffer &_istrm,
                                     const char *_oper,
                                     VISReplyHandler& handler);

          static void _CO_Get_APCmdList(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_APCmdStatusRefresh(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_AP_Activate(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_IP_Manual(void *_obj,
                                    ::CORBA::MarshalInBuffer &_istrm,
                                    const char *_oper,
                                    VISReplyHandler& handler);

          static void _CO_GetHistReadingAlarms(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetIWPwdPolicy(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_WriteIWPwdPolicy(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetEway_Config_VMS_Lib(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_IW_MSG(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                                 const char *_oper, VISReplyHandler& handler);

          static void _CO_GetLandmark(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_UMH_SendEMASAlarm(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_SendGLIDEAlarm(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_UMH_SendOPEAlarm(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_UMH_CancelSending(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_CallinAlarm_New_EMAS(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_UMH_CallinAlarm_New_GLIDE(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_UMH_CallinAlarm_False(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UMH_CallinAlarm_Close(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UMH_CurrentWorkOrder(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UMH_WorkOrderChildren(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UMH_HistWorkOrder72hr(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UMH_AnyWorkOrder(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_UMH_HistWorkOrder(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_CurrentOPEStatus(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UMH_Get_FailureClass(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UMH_Get_ProblemCode(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_UMH_Get_SignalInv(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_Get_LaborCode(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_Get_Contractor(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_UMH_Get_WO_Status(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_WO_Priority(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_UMH_WO_Hierarchy(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_CallinAlarm_Get_CallerOrigin(void *_obj,
                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                       const char *_oper,
                                                       VISReplyHandler& handler);

          static void _CO_Get_Eway_Ent_Ext_Desc(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Get_GLIDE_Tech_Alarm_Desc(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_ConfirmDuplicate_Alarm(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetDuplicate_Alarms(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GetKPEEqtStatus(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_Get_KPECamList(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_CallinAlarm_New_JEye(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_CallinAlarm_Update_PMCS(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_CallinAlarm_Update_Fire(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_CallinAlarm_Update_Threshold(void *_obj,
                                                       ::CORBA::MarshalInBuffer &_istrm,
                                                       const char *_oper,
                                                       VISReplyHandler& handler);

          static void _CO_UMH_SendJEyeAlarm(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_SendPMCSAlarm(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_SendFireAlarm(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UMH_SendThresholdAlarm(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_Config_SendExtLink(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Get_SendExtLink(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_GetJEyeEquipmentList(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetIRIDByELSID_KPE(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_CallinAlarm_New_ST(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_UMH_SendSTAlarm(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_CallinAlarm_Update_ST(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UMH_SendSTReadingAlarm(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetEMASTunnelVMSEqtList(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_GetConfig_ITSPicCode(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Add_ITSPicCode(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_Modify_ITSPicCode(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Delete_ITSPicCode(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Get_EquipmentList(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_Get_EqtStatus_ST(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_Get_ST_Default_VMS_Color(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_Get_VMSLibrary_ST(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_UpdateList_VMSLibrary_ST(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_Get_TaggedEqtList_ST(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Get_RBBIMessageList_ST(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_IR_ClearFirePlan(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_ST_Remote_Ctrl(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_ST_Remote_Ctrl_Tagging(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_ST_Default_Remote_Ctrl(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetConfig_EwayVmsCate(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Get_FirePlans_ST(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetEMASNoRTStatus(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_EMASNoRTAck(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_JunctionIR_New(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_JunctionIR_Update(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _CO_JunctionIR_Closure(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_JunctionIR_Hist_Update(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_JunctionIR_Get(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetVMSTemplateList(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_GetEac_Config_VMS_Lib(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_GetPgs_Config_VMS_Lib(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_GetVMS1Library(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetVMS2Library(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetCVMSLibrary(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_GetRVMSLibrary(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_UpdateListVMS1Library(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateListVMS2Library(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateListCVMSLibrary(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_UpdateListRVMSLibrary(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Get_VMSDefMsg_By_RoadCode(void *_obj,
                                                    ::CORBA::MarshalInBuffer &_istrm,
                                                    const char *_oper,
                                                    VISReplyHandler& handler);

          static void _CO_GetEAEquipmentList(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_GetPGSEquipmentList(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _CO_GetConfigEAEquipMapping(void *_obj,
                                                  ::CORBA::MarshalInBuffer &_istrm,
                                                  const char *_oper,
                                                  VISReplyHandler& handler);

          static void _CO_GetEAEqtStatus(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_UMH_CallinAlarm_New_EA(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_UMH_SendEAAlarm(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _CO_EA_Remote_Ctrl(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

          static void _CO_EA_Remote_Ctrl_Tagging(void *_obj,
                                                 ::CORBA::MarshalInBuffer &_istrm,
                                                 const char *_oper,
                                                 VISReplyHandler& handler);

          static void _CO_GetAlertSnapshot(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetEndPointCorridorID(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_EA_Default_VMSMSG_Set(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_GetItptEquipmentList(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UMH_CallinAlarm_New_Itpt(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_Messenger_GetOnlineUserList(void *_obj,
                                                      ::CORBA::MarshalInBuffer &_istrm,
                                                      const char *_oper,
                                                      VISReplyHandler& handler);

          static void _CO_Messenger_SendMessage(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_Messenger_GetLog(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _CO_GetVmsTemplateConfig(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_Restart_Visinotify(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_GetEmasImageSnapshot(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetTIPLibrary(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_GetTEPLibrary(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_GetTTPLibrary(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_GetTSPLibrary(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_GetTICLibrary(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _CO_UpdateListTIPLibrary(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UpdateListTEPLibrary(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UpdateListTTPLibrary(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UpdateListTSPLibrary(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_UpdateListTICLibrary(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _CO_GetEmasToggleDuration(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_SetEmasToggleDuration(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_EMAS_Full_Graphic_Remote_Ctrl(void *_obj,
                                                        ::CORBA::MarshalInBuffer &_istrm,
                                                        const char *_oper,
                                                        VISReplyHandler& handler);

          static void _CO_Update_Event_Count(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_Inform_Issue_Login(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _CO_GetConfig_IRSpeedBand(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _CO_GetConfig_IRSpeedPicCode(void *_obj,
                                                   ::CORBA::MarshalInBuffer &_istrm,
                                                   const char *_oper,
                                                   VISReplyHandler& handler);

          static void _CO_Get_IRSpeed(void *_obj,
                                      ::CORBA::MarshalInBuffer &_istrm,
                                      const char *_oper,
                                      VISReplyHandler& handler);

          static void _CO_Get_AllIRSpeed(void *_obj,
                                         ::CORBA::MarshalInBuffer &_istrm,
                                         const char *_oper,
                                         VISReplyHandler& handler);

        };

      }
    }
    namespace iw {
      namespace corba {

        class  OIE_IW_Interface : public itransport::oim::iw::corba::OIE_IW_Interface_ops ,public virtual PortableServer_ServantBase {
        protected:
          OIE_IW_Interface();

          virtual ~OIE_IW_Interface();

         public:
          static const ::CORBA::TypeInfo _skel_info;
          virtual const ::CORBA::TypeInfo *_type_info() const;

          itransport::oim::iw::corba::OIE_IW_Interface_ptr _this();

          virtual void *_safe_narrow(const ::CORBA::TypeInfo& ) const;

          static OIE_IW_Interface * _narrow(PortableServer_ServantBase *_obj);

          // The following operations need to be implemented
          virtual ::CORBA::Long OC_EMAS_Reply_Command(const char* _command_id,
                                                      ::CORBA::Long _replyCode) = 0;

          virtual ::CORBA::Long OC_Reply_AP_Command(::CORBA::Long _els_id,
                                                    ::CORBA::Long _ap_id,
                                                    const char* _exec_id,
                                                    const char* _cmd_id,
                                                    ::CORBA::Long _replyCode) = 0;

          virtual ::CORBA::Long OC_Reply_IP_Command(::CORBA::Long _ir_id,
                                                    ::CORBA::Long _ip_id,
                                                    const char* _exec_id,
                                                    ::CORBA::Long _cmd_id,
                                                    ::CORBA::Long _replyCode) = 0;

          virtual ::CORBA::Long OC_Reply_PP_Command(::CORBA::Long _pp_id,
                                                    const char* _exec_id,
                                                    ::CORBA::Long _cmd_id,
                                                    ::CORBA::Long _replyCode) = 0;

          virtual ::CORBA::Long OC_IP(::CORBA::LongLong _ir_id,
                                      ::CORBA::Long _ip_id,
                                      const ::itransport::IPCmdList& _cmd_list,
                                      ::CORBA::Long _glideRelatedIPFlag) = 0;

          virtual ::CORBA::Long OC_AP(::CORBA::LongLong _ir_id,
                                      ::CORBA::Long _els_id1,
                                      ::CORBA::Long _ap_id1,
                                      const ::itransport::APCmdList& _cmd_list1,
                                      ::CORBA::Long _els_id2,
                                      ::CORBA::Long _ap_id2,
                                      const ::itransport::APCmdList& _cmd_list2) = 0;

          virtual ::CORBA::Long OC_Duplicate_Alarm(const ::itransport::UMH_Dup_Alarm& _dup_alarm) = 0;

          virtual ::CORBA::Boolean OC_Reload_Property_File() = 0;

          virtual ::CORBA::Boolean OC_Get_Property_File(::itransport::OctetList_out _propertyFile) = 0;

          virtual ::CORBA::Boolean OC_Property_File(const ::itransport::OctetList& _propertyFile) = 0;

          virtual ::CORBA::Boolean OC_Get_System_Info(::itransport::structSystemInfo_out _sysInfo) = 0;

          virtual ::CORBA::Long OC_ReturnImageSnapshot(const char* _alertId,
                                                       const ::itransport::byteSeq& _snapshotFile) = 0;

          virtual ::CORBA::Long OC_Messenger_SendMessage(const char* _fromUser,
                                                         const char* _message) = 0;

          virtual ::CORBA::Boolean OC_Reinit_Event_Channel() = 0;

          // Skeleton Operations implemented automatically
          virtual void* _safe_downcast_ops(const VISOps_Info& _info) {
            if (_info == *::itransport::oim::iw::corba::OIE_IW_Interface_ops::_desc())
              return (void*)(::itransport::oim::iw::corba::OIE_IW_Interface_ops*)this;
            return (void*)NULL;
          }

          static void _OC_EMAS_Reply_Command(void *_obj,
                                             ::CORBA::MarshalInBuffer &_istrm,
                                             const char *_oper,
                                             VISReplyHandler& handler);

          static void _OC_Reply_AP_Command(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _OC_Reply_IP_Command(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _OC_Reply_PP_Command(void *_obj,
                                           ::CORBA::MarshalInBuffer &_istrm,
                                           const char *_oper,
                                           VISReplyHandler& handler);

          static void _OC_IP(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                             const char *_oper, VISReplyHandler& handler);

          static void _OC_AP(void *_obj, ::CORBA::MarshalInBuffer &_istrm,
                             const char *_oper, VISReplyHandler& handler);

          static void _OC_Duplicate_Alarm(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _OC_Reload_Property_File(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

          static void _OC_Get_Property_File(void *_obj,
                                            ::CORBA::MarshalInBuffer &_istrm,
                                            const char *_oper,
                                            VISReplyHandler& handler);

          static void _OC_Property_File(void *_obj,
                                        ::CORBA::MarshalInBuffer &_istrm,
                                        const char *_oper,
                                        VISReplyHandler& handler);

          static void _OC_Get_System_Info(void *_obj,
                                          ::CORBA::MarshalInBuffer &_istrm,
                                          const char *_oper,
                                          VISReplyHandler& handler);

          static void _OC_ReturnImageSnapshot(void *_obj,
                                              ::CORBA::MarshalInBuffer &_istrm,
                                              const char *_oper,
                                              VISReplyHandler& handler);

          static void _OC_Messenger_SendMessage(void *_obj,
                                                ::CORBA::MarshalInBuffer &_istrm,
                                                const char *_oper,
                                                VISReplyHandler& handler);

          static void _OC_Reinit_Event_Channel(void *_obj,
                                               ::CORBA::MarshalInBuffer &_istrm,
                                               const char *_oper,
                                               VISReplyHandler& handler);

        };

      }
    }
  }
}

template <class T> class POA_itransport_oim_corba_IWOI_Constants_tie : public ::POA_itransport::oim::corba::IWOI_Constants {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_oim_corba_IWOI_Constants_tie(const POA_itransport_oim_corba_IWOI_Constants_tie <T>&) {}
   void operator=(const POA_itransport_oim_corba_IWOI_Constants_tie <T>&) {}

  public:
   POA_itransport_oim_corba_IWOI_Constants_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_corba_IWOI_Constants_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_corba_IWOI_Constants_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_oim_corba_IWOI_Constants_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_oim_corba_IWOI_Constants_tie() {
   ::CORBA::release(_poa);
     if (_rel) {
     delete _ptr;
       }
     }

 T* _tied_object() { return _ptr; }
   void _tied_object(T& t) {
   if (_rel) {
     delete _ptr;
       }
     _ptr = &t;
     _rel = 0;
     }
   void _tied_object(T *p, ::CORBA::Boolean release=1) {
      if (_rel) { 
        delete _ptr;
      }
      _ptr = p;
      _rel = release;
       }

 ::CORBA::Boolean _is_owner() { return _rel; }
   void _is_owner(::CORBA::Boolean b) { _rel = b; }

  PortableServer::POA_ptr _default_POA() {
    if ( !::CORBA::is_nil(_poa) ) {
      return _poa;
    } else {
      return PortableServer_ServantBase::_default_POA();
    }
  }

};

template <class T> class POA_itransport_oim_corba_OIE_IW_Event_tie : public ::POA_itransport::oim::corba::OIE_IW_Event {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_oim_corba_OIE_IW_Event_tie(const POA_itransport_oim_corba_OIE_IW_Event_tie <T>&) {}
   void operator=(const POA_itransport_oim_corba_OIE_IW_Event_tie <T>&) {}

  public:
   POA_itransport_oim_corba_OIE_IW_Event_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_corba_OIE_IW_Event_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_corba_OIE_IW_Event_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_oim_corba_OIE_IW_Event_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_oim_corba_OIE_IW_Event_tie() {
   ::CORBA::release(_poa);
     if (_rel) {
     delete _ptr;
       }
     }

 T* _tied_object() { return _ptr; }
   void _tied_object(T& t) {
   if (_rel) {
     delete _ptr;
       }
     _ptr = &t;
     _rel = 0;
     }
   void _tied_object(T *p, ::CORBA::Boolean release=1) {
      if (_rel) { 
        delete _ptr;
      }
      _ptr = p;
      _rel = release;
       }

 ::CORBA::Boolean _is_owner() { return _rel; }
   void _is_owner(::CORBA::Boolean b) { _rel = b; }

  PortableServer::POA_ptr _default_POA() {
    if ( !::CORBA::is_nil(_poa) ) {
      return _poa;
    } else {
      return PortableServer_ServantBase::_default_POA();
    }
  }

};

template <class T> class POA_itransport_oim_oie_corba_IW_OIE_Interface_tie : public ::POA_itransport::oim::oie::corba::IW_OIE_Interface {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_oim_oie_corba_IW_OIE_Interface_tie(const POA_itransport_oim_oie_corba_IW_OIE_Interface_tie <T>&) {}
   void operator=(const POA_itransport_oim_oie_corba_IW_OIE_Interface_tie <T>&) {}

  public:
   POA_itransport_oim_oie_corba_IW_OIE_Interface_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_oie_corba_IW_OIE_Interface_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_oie_corba_IW_OIE_Interface_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_oim_oie_corba_IW_OIE_Interface_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_oim_oie_corba_IW_OIE_Interface_tie() {
   ::CORBA::release(_poa);
     if (_rel) {
     delete _ptr;
       }
     }

 T* _tied_object() { return _ptr; }
   void _tied_object(T& t) {
   if (_rel) {
     delete _ptr;
       }
     _ptr = &t;
     _rel = 0;
     }
   void _tied_object(T *p, ::CORBA::Boolean release=1) {
      if (_rel) { 
        delete _ptr;
      }
      _ptr = p;
      _rel = release;
       }

 ::CORBA::Boolean _is_owner() { return _rel; }
   void _is_owner(::CORBA::Boolean b) { _rel = b; }

  ::CORBA::Long CO_GetConfig_IWUser(::itransport::IWUserConfigStructSeq_out _iw_user_lst) {
  return _ptr->CO_GetConfig_IWUser(_iw_user_lst);
  }
  ::CORBA::Long CO_GetConfig_IWFunc(::itransport::IWFuncConfigStructSeq_out _iw_func_lst) {
  return _ptr->CO_GetConfig_IWFunc(_iw_func_lst);
  }
  ::CORBA::Long CO_GetConfig_IWUserProfile(::itransport::IWUserProfileConfigStructSeq_out _profile_lst) {
  return _ptr->CO_GetConfig_IWUserProfile(_profile_lst);
  }
  ::CORBA::Long CO_Add_IWUser(const char* _userid,
                              const ::itransport::IWUserConfigStruct& _iw_user_info) {
  return _ptr->CO_Add_IWUser(_userid, _iw_user_info);
  }
  ::CORBA::Long CO_Modify_IWUser(const char* _userid,
                                 const ::itransport::IWUserConfigStruct& _iw_user_info) {
  return _ptr->CO_Modify_IWUser(_userid, _iw_user_info);
  }
  ::CORBA::Long CO_Delete_IWUser(const char* _userid, const char* _iw_user_id) {
  return _ptr->CO_Delete_IWUser(_userid, _iw_user_id);
  }
  ::CORBA::Long CO_Add_IWUserProfile(const char* _userid,
                                     const ::itransport::IWUserProfileConfigStruct& _profile_info) {
  return _ptr->CO_Add_IWUserProfile(_userid, _profile_info);
  }
  ::CORBA::Long CO_Modify_IWUserProfile(const char* _userid,
                                        const ::itransport::IWUserProfileConfigStruct& _profile_info) {
  return _ptr->CO_Modify_IWUserProfile(_userid, _profile_info);
  }
  ::CORBA::Long CO_Delete_IWUserProfile(const char* _userid,
                                        const char* _profile_id) {
  return _ptr->CO_Delete_IWUserProfile(_userid, _profile_id);
  }
  ::CORBA::Long CO_GetConfig_TTDThreshold(::itransport::TTDThresholdStructSeq_out _thrd_lst) {
  return _ptr->CO_GetConfig_TTDThreshold(_thrd_lst);
  }
  ::CORBA::Long CO_Get_TTDThreshold(const char* _eqt_id,
                                    ::itransport::TTDThresholdStruct_out _thrd_lst) {
  return _ptr->CO_Get_TTDThreshold(_eqt_id, _thrd_lst);
  }
  ::CORBA::Long CO_Modify_TTDThreshold(const char* _userid,
                                       const char* _eqt_id,
                                       const ::itransport::TTDThresholdStruct& _thrd) {
  return _ptr->CO_Modify_TTDThreshold(_userid, _eqt_id, _thrd);
  }
  ::CORBA::Long CO_GetFactor_TTDThreshold(::CORBA::Float_out _max_factor,
                                          ::CORBA::Float_out _min_factor) {
  return _ptr->CO_GetFactor_TTDThreshold(_max_factor, _min_factor);
  }
  ::CORBA::Long CO_Get_VMSDefMsg(const char* _eqt_id,
                                 ::CORBA::String_out _def_msg) {
  return _ptr->CO_Get_VMSDefMsg(_eqt_id, _def_msg);
  }
  ::CORBA::Long CO_Get_VMSDefMsg_By_Eway(const char* _vms_type,
                                         ::CORBA::Short _eway_code,
                                         ::itransport::StringList_out _eqt_id_lst,
                                         ::itransport::StringList_out _def_msg_lst) {
  return _ptr->CO_Get_VMSDefMsg_By_Eway(_vms_type, _eway_code, _eqt_id_lst, _def_msg_lst);
  }
  ::CORBA::Long CO_Modify_VMSDefMsg(const char* _userid, const char* _eqt_id,
                                    const char* _def_msg) {
  return _ptr->CO_Modify_VMSDefMsg(_userid, _eqt_id, _def_msg);
  }
  ::CORBA::Long CO_GetConfig_Recipients(::itransport::RecipientStructSeq_out _recp_lst) {
  return _ptr->CO_GetConfig_Recipients(_recp_lst);
  }
  ::CORBA::Long CO_GetConfig_RecipientGroups(::itransport::RecipientGroupStructSeq_out _grp_lst) {
  return _ptr->CO_GetConfig_RecipientGroups(_grp_lst);
  }
  ::CORBA::Long CO_GetConfig_RGMappings(::itransport::RGMappingStructSeq_out _rg_lst) {
  return _ptr->CO_GetConfig_RGMappings(_rg_lst);
  }
  ::CORBA::Long CO_Add_Recipient(const char* _userid,
                                 const ::itransport::RecipientStruct& _recp) {
  return _ptr->CO_Add_Recipient(_userid, _recp);
  }
  ::CORBA::Long CO_Modify_Recipient(const char* _userid,
                                    const ::itransport::RecipientStruct& _recp) {
  return _ptr->CO_Modify_Recipient(_userid, _recp);
  }
  ::CORBA::Long CO_Delete_Recipient(const char* _userid,
                                    const char* _recp_name) {
  return _ptr->CO_Delete_Recipient(_userid, _recp_name);
  }
  ::CORBA::Long CO_Add_RecipientGroup(const char* _userid,
                                      const ::itransport::RecipientGroupStruct& _rg) {
  return _ptr->CO_Add_RecipientGroup(_userid, _rg);
  }
  ::CORBA::Long CO_Delete_RecipientGroup(const char* _userid,
                                         const char* _grp_id) {
  return _ptr->CO_Delete_RecipientGroup(_userid, _grp_id);
  }
  ::CORBA::Long CO_UpdateList_RGMapping(const char* _userid,
                                        const ::itransport::RGMappingStructSeq& _rg_lst) {
  return _ptr->CO_UpdateList_RGMapping(_userid, _rg_lst);
  }
  ::CORBA::Long CO_GetConfig_PicCode(::itransport::PicCodeStructSeq_out _picc_lst) {
  return _ptr->CO_GetConfig_PicCode(_picc_lst);
  }
  ::CORBA::Long CO_Add_PicCode(const char* _userid,
                               const ::itransport::PicCodeStruct& _picc) {
  return _ptr->CO_Add_PicCode(_userid, _picc);
  }
  ::CORBA::Long CO_Modify_PicCode(const char* _userid,
                                  const ::itransport::PicCodeStruct& _picc) {
  return _ptr->CO_Modify_PicCode(_userid, _picc);
  }
  ::CORBA::Long CO_Delete_PicCode(const char* _userid,
                                  ::CORBA::Short _code_id) {
  return _ptr->CO_Delete_PicCode(_userid, _code_id);
  }
  ::CORBA::Long CO_GetConfig_VmsMsgCate(::itransport::VMSMsgCateStructSeq_out _cate_lst) {
  return _ptr->CO_GetConfig_VmsMsgCate(_cate_lst);
  }
  ::CORBA::Long CO_Get_TIDLibrary(::CORBA::Short _eway_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_TID_Seq_out _tidseq) {
  return _ptr->CO_Get_TIDLibrary(_eway_code, _cate, _tidseq);
  }
  ::CORBA::Long CO_Get_TMDLibrary(::CORBA::Short _eway_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_TMD_Seq_out _tmdseq) {
  return _ptr->CO_Get_TMDLibrary(_eway_code, _cate, _tmdseq);
  }
  ::CORBA::Long CO_Get_TEDLibrary(::CORBA::Short _eway_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_TED_Seq_out _tedseq) {
  return _ptr->CO_Get_TEDLibrary(_eway_code, _cate, _tedseq);
  }
  ::CORBA::Long CO_Get_TTDLibrary(::CORBA::Short _eway_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_TTD_Seq_out _ttdseq) {
  return _ptr->CO_Get_TTDLibrary(_eway_code, _cate, _ttdseq);
  }
  ::CORBA::Long CO_Add_VMSCategory(const char* _userid,
                                   const char* _cate_name,
                                   ::CORBA::Long_out _cate_lbl) {
  return _ptr->CO_Add_VMSCategory(_userid, _cate_name, _cate_lbl);
  }
  ::CORBA::Long CO_Rename_VMSCategory(const char* _userid,
                                      ::CORBA::Long _cate_lbl,
                                      const char* _cate_name) {
  return _ptr->CO_Rename_VMSCategory(_userid, _cate_lbl, _cate_name);
  }
  ::CORBA::Long CO_Delete_VMSCategory(const char* _userid,
                                      ::CORBA::Long _cate_lbl) {
  return _ptr->CO_Delete_VMSCategory(_userid, _cate_lbl);
  }
  ::CORBA::Long CO_UpdateList_TIDLibrary(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_TID_Seq& _tidseq) {
  return _ptr->CO_UpdateList_TIDLibrary(_userid, _eway_code, _cate, _tidseq);
  }
  ::CORBA::Long CO_UpdateList_TMDLibrary(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_TMD_Seq& _tmdseq) {
  return _ptr->CO_UpdateList_TMDLibrary(_userid, _eway_code, _cate, _tmdseq);
  }
  ::CORBA::Long CO_UpdateList_TEDLibrary(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_TED_Seq& _tedseq) {
  return _ptr->CO_UpdateList_TEDLibrary(_userid, _eway_code, _cate, _tedseq);
  }
  ::CORBA::Long CO_UpdateList_TTDLibrary(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_TTD_Seq& _ttdseq) {
  return _ptr->CO_UpdateList_TTDLibrary(_userid, _eway_code, _cate, _ttdseq);
  }
  ::CORBA::Long CO_Import_VMSLibrary(const char* _userid,
                                     const ::itransport::StringSeq& _msg_lst) {
  return _ptr->CO_Import_VMSLibrary(_userid, _msg_lst);
  }
  ::CORBA::Long CO_Export_VMSLibrary(const char* _userid,
                                     ::itransport::StringSeq_out _msg_lst) {
  return _ptr->CO_Export_VMSLibrary(_userid, _msg_lst);
  }
  ::CORBA::Long CO_GetConfig_Eway(::itransport::EWayConfigStructSeq_out _eway_lst) {
  return _ptr->CO_GetConfig_Eway(_eway_lst);
  }
  ::CORBA::Long CO_GetConfig_GlideRegion(::itransport::RegionStructSeq_out _reg_lst) {
  return _ptr->CO_GetConfig_GlideRegion(_reg_lst);
  }
  ::CORBA::Long CO_GetConfig_GlideSite(::itransport::GlideSiteStructSeq_out _site_lst) {
  return _ptr->CO_GetConfig_GlideSite(_site_lst);
  }
  ::CORBA::Long CO_GetConfig_EmasEquipMapping(::itransport::EmasEqtLinkMappingStructSeq_out _wcs_link_lst) {
  return _ptr->CO_GetConfig_EmasEquipMapping(_wcs_link_lst);
  }
  ::CORBA::Long CO_Get_GlideDetLinkMapping(::CORBA::Long _site_id,
                                           ::CORBA::Short _det_id,
                                           ::CORBA::Long_out _link_id) {
  return _ptr->CO_Get_GlideDetLinkMapping(_site_id, _det_id, _link_id);
  }
  ::CORBA::Long CO_GetConfig_SaDetMapping(::itransport::GlideSaDetMappingStructSeq_out _sa_det_lst) {
  return _ptr->CO_GetConfig_SaDetMapping(_sa_det_lst);
  }
  ::CORBA::Long CO_GetConfig_Zone(::itransport::ZoneStructSeq_out _zone_lst) {
  return _ptr->CO_GetConfig_Zone(_zone_lst);
  }
  ::CORBA::Long CO_GetConfig_ZoneCoverage(::itransport::ZoneCoverageSeq_out _zone_coverage_lst) {
  return _ptr->CO_GetConfig_ZoneCoverage(_zone_coverage_lst);
  }
  ::CORBA::Long CO_Get_EqtZone(const char* _eqt_id,
                               ::CORBA::Octet_out _zone_id) {
  return _ptr->CO_Get_EqtZone(_eqt_id, _zone_id);
  }
  ::CORBA::Long CO_Get_NodeZone(::CORBA::Long _node_id,
                                ::CORBA::Octet_out _zone_id) {
  return _ptr->CO_Get_NodeZone(_node_id, _zone_id);
  }
  ::CORBA::Long CO_GetConfig_FireAreaList(::itransport::StringList_out _fire_area_lst) {
  return _ptr->CO_GetConfig_FireAreaList(_fire_area_lst);
  }
  ::CORBA::Long CO_GetConfig_FireAreaPlanMapping(::itransport::FireAreaPlanMappingSeq_out _fire_area_plan_lst) {
  return _ptr->CO_GetConfig_FireAreaPlanMapping(_fire_area_plan_lst);
  }
  ::CORBA::Long CO_GetConfig_IrLabelData(::itransport::IR_Label _lbl_type,
                                         ::CORBA::Any_out _lbl_lst) {
  return _ptr->CO_GetConfig_IrLabelData(_lbl_type, _lbl_lst);
  }
  ::CORBA::Long CO_UpdateList_IrLabelData(const char* _userid,
                                          ::itransport::IR_Label _lbl_type,
                                          const ::CORBA::Any& _lbl_lst) {
  return _ptr->CO_UpdateList_IrLabelData(_userid, _lbl_type, _lbl_lst);
  }
  ::CORBA::Long CO_Get_FaxTempl(const char* _templ_type,
                                ::itransport::FaxIrItemStructSeq_out _fax_itm_lst) {
  return _ptr->CO_Get_FaxTempl(_templ_type, _fax_itm_lst);
  }
  ::CORBA::Long CO_Update_FaxTempl(const char* _userid,
                                   const char* _templ_type,
                                   const ::itransport::FaxIrItemStructSeq& _fax_itm_lst) {
  return _ptr->CO_Update_FaxTempl(_userid, _templ_type, _fax_itm_lst);
  }
  ::CORBA::Long CO_GetConfig_PTZLockStatus(::itransport::StringSeq_out _eqt_lst) {
  return _ptr->CO_GetConfig_PTZLockStatus(_eqt_lst);
  }
  ::CORBA::Long CO_Set_PTZLockStatus(const char* _userid, const char* _eqt_id,
                                     ::CORBA::Short _lock_stat) {
  return _ptr->CO_Set_PTZLockStatus(_userid, _eqt_id, _lock_stat);
  }
  ::CORBA::Long CO_GetConfig_CyclePlans(const char* _region,
                                        ::CORBA::UShort _ss_no,
                                        ::itransport::CyclePlanStructSeq_out _cp_lst) {
  return _ptr->CO_GetConfig_CyclePlans(_region, _ss_no, _cp_lst);
  }
  ::CORBA::Long CO_GetConfig_SplitPlans(::CORBA::UShort _site_id,
                                        ::itransport::SiteSplitPlanStruct_out _sp_lst) {
  return _ptr->CO_GetConfig_SplitPlans(_site_id, _sp_lst);
  }
  ::CORBA::Long CO_GetConfig_LinkPlans(const char* _region,
                                       ::CORBA::UShort _ss_no,
                                       ::itransport::LinkPlanStructSeq_out _lp_lst) {
  return _ptr->CO_GetConfig_LinkPlans(_region, _ss_no, _lp_lst);
  }
  ::CORBA::Long CO_GetConfig_SiteOffsetPlans(::CORBA::UShort _site_id,
                                             ::itransport::SiteOffsetPlanStructSeq_out _site_op_lst) {
  return _ptr->CO_GetConfig_SiteOffsetPlans(_site_id, _site_op_lst);
  }
  ::CORBA::Long CO_GetConfig_SSOffsetPlans(const char* _region,
                                           ::CORBA::UShort _ss_no,
                                           ::itransport::SSOffsetPlanStructSeq_out _ss_op_lst) {
  return _ptr->CO_GetConfig_SSOffsetPlans(_region, _ss_no, _ss_op_lst);
  }
  ::CORBA::Long CO_Get_JEyeCamList(::itransport::JEyeCamInfoStructSeq_out _eqt_lst) {
  return _ptr->CO_Get_JEyeCamList(_eqt_lst);
  }
  ::CORBA::Long CO_Get_EqtStatus(const char* _eqt_id,
                                 ::CORBA::Any_out _status,
                                 ::itransport::Equip_AckStatus_Seq_out _ackSeq) {
  return _ptr->CO_Get_EqtStatus(_eqt_id, _status, _ackSeq);
  }
  ::CORBA::Long CO_Get_VideoMonitorList(::itransport::VideoMonitorInfoStructSeq_out _eqt_lst) {
  return _ptr->CO_Get_VideoMonitorList(_eqt_lst);
  }
  ::CORBA::Long CO_Get_TaggedEqtList(::itransport::EMASEqtInfoStructSeq_out _eqt_lst) {
  return _ptr->CO_Get_TaggedEqtList(_eqt_lst);
  }
  ::CORBA::Long CO_Get_EqtTaggingStatus(const char* _eqt_id,
                                        ::itransport::Equip_Tagging_out _tagging_status) {
  return _ptr->CO_Get_EqtTaggingStatus(_eqt_id, _tagging_status);
  }
  ::CORBA::Long CO_Get_SitePlanStatus(::CORBA::Long _siteId,
                                      ::itransport::SitePlan_Status_out _planStatus) {
  return _ptr->CO_Get_SitePlanStatus(_siteId, _planStatus);
  }
  ::CORBA::Long CO_Get_SiteInventory(::CORBA::Long _siteId,
                                     ::CORBA::String_out _tel_line_ref) {
  return _ptr->CO_Get_SiteInventory(_siteId, _tel_line_ref);
  }
  ::CORBA::Long CO_Get_SitePhaseTime(::CORBA::Long _siteId,
                                     ::itransport::StringList_out _phaseId_lst,
                                     ::itransport::LongList_out _phase_time) {
  return _ptr->CO_Get_SitePhaseTime(_siteId, _phaseId_lst, _phase_time);
  }
  ::CORBA::Long CO_EMAS_Remote_Ctrl(const char* _User_ID,
                                    const char* _Command_Id,
                                    const char* _EquipmentId,
                                    const char* _ControlTypeCode,
                                    const char* _NewValue) {
  return _ptr->CO_EMAS_Remote_Ctrl(_User_ID, _Command_Id, _EquipmentId, _ControlTypeCode, 
                                   _NewValue);
  }
  ::CORBA::Long CO_EMAS_Remote_Ctrl_Tagging(const char* _User_ID,
                                            const char* _Command_Id,
                                            const char* _EquipmentId,
                                            const char* _ControlTypeCode,
                                            ::CORBA::Short _NewValue,
                                            const char* _Comments) {
  return _ptr->CO_EMAS_Remote_Ctrl_Tagging(_User_ID, _Command_Id, _EquipmentId, 
                                           _ControlTypeCode, _NewValue, _Comments);
  }
  ::CORBA::Long CO_EMAS_Default_Remote_Ctrl(const char* _User_ID,
                                            const char* _Command_Id,
                                            const char* _EquipmentId,
                                            const char* _ControlTypeCode) {
  return _ptr->CO_EMAS_Default_Remote_Ctrl(_User_ID, _Command_Id, _EquipmentId, 
                                           _ControlTypeCode);
  }
  ::CORBA::Long CO_EMAS_Strategy_Ctrl(const char* _User_ID,
                                      const char* _EquipmentId,
                                      const char* _ControlTypeCode,
                                      const char* _NewValue) {
  return _ptr->CO_EMAS_Strategy_Ctrl(_User_ID, _EquipmentId, _ControlTypeCode, 
                                     _NewValue);
  }
  ::CORBA::Long CO_EMAS_Avalanche_Filter(const char* _User_Id,
                                         const char* _Command_Id,
                                         const ::itransport::AvalanchFilterStruct& _filter) {
  return _ptr->CO_EMAS_Avalanche_Filter(_User_Id, _Command_Id, _filter);
  }
  ::CORBA::Long CO_Get_AvalancheFilter(::itransport::AvalanchFilterStruct_out _filter) {
  return _ptr->CO_Get_AvalancheFilter(_filter);
  }
  ::CORBA::UShort CO_GLIDE_SetCycleTime(const char* _userid,
                                        ::CORBA::Long _siteId,
                                        ::CORBA::UShort _cycleTime,
                                        ::CORBA::UShort _lockTime) {
  return _ptr->CO_GLIDE_SetCycleTime(_userid, _siteId, _cycleTime, _lockTime);
  }
  ::CORBA::UShort CO_GLIDE_ClearCycleTimeLock(const char* _userid,
                                              ::CORBA::Long _siteId) {
  return _ptr->CO_GLIDE_ClearCycleTimeLock(_userid, _siteId);
  }
  ::CORBA::UShort CO_GLIDE_SetSplitPlan(const char* _userid,
                                        ::CORBA::Long _siteId,
                                        ::CORBA::UShort _splitPlan,
                                        ::CORBA::UShort _lockTime) {
  return _ptr->CO_GLIDE_SetSplitPlan(_userid, _siteId, _splitPlan, _lockTime);
  }
  ::CORBA::UShort CO_GLIDE_ClearSplitPlanLock(const char* _userid,
                                              ::CORBA::Long _siteId) {
  return _ptr->CO_GLIDE_ClearSplitPlanLock(_userid, _siteId);
  }
  ::CORBA::UShort CO_GLIDE_SetLinkPlan(const char* _userid,
                                       ::CORBA::Long _siteId,
                                       ::CORBA::UShort _linkPlan,
                                       ::CORBA::UShort _offset,
                                       ::CORBA::UShort _lockTime) {
  return _ptr->CO_GLIDE_SetLinkPlan(_userid, _siteId, _linkPlan, _offset, _lockTime);
  }
  ::CORBA::UShort CO_GLIDE_ClearLinkPlanLock(const char* _userid,
                                             ::CORBA::Long _siteId) {
  return _ptr->CO_GLIDE_ClearLinkPlanLock(_userid, _siteId);
  }
  ::CORBA::UShort CO_GLIDE_SetMD(const char* _userid, ::CORBA::Long _siteId,
                                 ::CORBA::UShort _select,
                                 ::CORBA::UShort _lockTime) {
  return _ptr->CO_GLIDE_SetMD(_userid, _siteId, _select, _lockTime);
  }
  ::CORBA::UShort CO_GLIDE_ClearMDLock(const char* _userid,
                                       ::CORBA::Long _siteId) {
  return _ptr->CO_GLIDE_ClearMDLock(_userid, _siteId);
  }
  ::CORBA::UShort CO_GLIDE_SetActivePhaseSplit(const char* _userid,
                                               ::CORBA::Long _siteId,
                                               ::CORBA::Char _phaseId,
                                               ::CORBA::Short _splitChange,
                                               ::CORBA::UShort _changeType,
                                               ::CORBA::UShort _lockTime) {
  return _ptr->CO_GLIDE_SetActivePhaseSplit(_userid, _siteId, _phaseId, _splitChange, 
                                            _changeType, _lockTime);
  }
  ::CORBA::UShort CO_GLIDE_ClearActivePhaseSplitLock(const char* _userid,
                                                     ::CORBA::Long _siteId) {
  return _ptr->CO_GLIDE_ClearActivePhaseSplitLock(_userid, _siteId);
  }
  ::CORBA::UShort CO_GLIDE_SetOffsetPlan(const char* _userid,
                                         ::CORBA::Long _siteId,
                                         ::CORBA::UShort _offsetPlan,
                                         ::CORBA::UShort _lockTime) {
  return _ptr->CO_GLIDE_SetOffsetPlan(_userid, _siteId, _offsetPlan, _lockTime);
  }
  ::CORBA::UShort CO_GLIDE_ClearOffsetPlanLock(const char* _userid,
                                               ::CORBA::Long _siteId) {
  return _ptr->CO_GLIDE_ClearOffsetPlanLock(_userid, _siteId);
  }
  ::CORBA::UShort CO_GLIDE_GetSiteFullStatus(const char* _userid,
                                             ::CORBA::Long _siteId,
                                             ::itransport::SiteFullStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSiteFullStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSiteSummaryStatus(const char* _userid,
                                                ::CORBA::Long _siteId,
                                                ::itransport::SiteSummaryStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSiteSummaryStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSiteAlarmStatus(const char* _userid,
                                              ::CORBA::Long _siteId,
                                              ::itransport::SiteAlarmStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSiteAlarmStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSitePhaseStatus(const char* _userid,
                                              ::CORBA::Long _siteId,
                                              ::itransport::SitePhaseStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSitePhaseStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSitePlanStatus(const char* _userid,
                                             ::CORBA::Long _siteId,
                                             ::itransport::SitePlanStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSitePlanStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSiteFlagsStatus(const char* _userid,
                                              ::CORBA::Long _siteId,
                                              ::itransport::SiteFlagsStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSiteFlagsStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSiteSignalGroupStatus(const char* _userid,
                                                    ::CORBA::Long _siteId,
                                                    ::itransport::SiteSignalGroupStatusStruct_out _siteStatus) {
  return _ptr->CO_GLIDE_GetSiteSignalGroupStatus(_userid, _siteId, _siteStatus);
  }
  ::CORBA::UShort CO_GLIDE_GetSiteCycleTimeStatus(const char* _userid,
                                                  ::CORBA::Long _siteId,
                                                  ::CORBA::UShort_out _nomCl,
                                                  ::CORBA::UShort_out _reqCl) {
  return _ptr->CO_GLIDE_GetSiteCycleTimeStatus(_userid, _siteId, _nomCl, _reqCl);
  }
  ::CORBA::Long CO_Get_APS_Change_Limit(::CORBA::Short_out _limit) {
  return _ptr->CO_Get_APS_Change_Limit(_limit);
  }
  ::CORBA::Long CO_Get_Lock_Duration(::CORBA::Short_out _minutes) {
  return _ptr->CO_Get_Lock_Duration(_minutes);
  }
  ::CORBA::Long CO_Get_Action_List(const char* _userid, const char* _regionID,
                                   ::itransport::StringSeq_out _act_list) {
  return _ptr->CO_Get_Action_List(_userid, _regionID, _act_list);
  }
  ::CORBA::Long CO_Get_Command_List(const char* _userid,
                                    const char* _actionID,
                                    ::itransport::StringSeq_out _cmd_list) {
  return _ptr->CO_Get_Command_List(_userid, _actionID, _cmd_list);
  }
  ::CORBA::Long CO_GetCurrentTechAlarms(::itransport::Tech_Alarm_Seq_out _alarm_lst) {
  return _ptr->CO_GetCurrentTechAlarms(_alarm_lst);
  }
  ::CORBA::Long CO_TechAlarm_Ack(const char* _userid, const char* _alarmID) {
  return _ptr->CO_TechAlarm_Ack(_userid, _alarmID);
  }
  ::CORBA::Long CO_TechAlarm_Clear(const char* _userid, const char* _alarmID) {
  return _ptr->CO_TechAlarm_Clear(_userid, _alarmID);
  }
  ::CORBA::Long CO_ReadingAlarm_Clear(const char* _userid,
                                      const char* _alarmID) {
  return _ptr->CO_ReadingAlarm_Clear(_userid, _alarmID);
  }
  ::CORBA::Long CO_TechAlarm_False(const char* _userid, const char* _alarmID) {
  return _ptr->CO_TechAlarm_False(_userid, _alarmID);
  }
  ::CORBA::Long CO_GetCurrentReadingAlarms(::itransport::Reading_Alarm_Seq_out _alarm_lst) {
  return _ptr->CO_GetCurrentReadingAlarms(_alarm_lst);
  }
  ::CORBA::Long CO_Reading_Alarm_Ack(const char* _userid,
                                     const char* _alarmID) {
  return _ptr->CO_Reading_Alarm_Ack(_userid, _alarmID);
  }
  ::CORBA::Long CO_GetHistTechAlarms(const char* _AlarmSource,
                                     ::CORBA::LongLong _StartDate,
                                     ::CORBA::LongLong _EndDate,
                                     ::itransport::Tech_Alarm_Seq_out _alarm_lst) {
  return _ptr->CO_GetHistTechAlarms(_AlarmSource, _StartDate, _EndDate, _alarm_lst);
  }
  ::CORBA::Long CO_GetConfig_EmasTechAlarmDesc(::itransport::EmasTechAlarmDescStructSeq_out _eta_desc_lst) {
  return _ptr->CO_GetConfig_EmasTechAlarmDesc(_eta_desc_lst);
  }
  ::CORBA::Long CO_GetConfig_GlideTechAlarmDesc(::itransport::GlideTechAlarmDescStructSeq_out _eta_desc_lst) {
  return _ptr->CO_GetConfig_GlideTechAlarmDesc(_eta_desc_lst);
  }
  ::CORBA::Long CO_GetCurrentTrafficAlerts(::itransport::Traffic_Alert_Seq_out _alert_lst) {
  return _ptr->CO_GetCurrentTrafficAlerts(_alert_lst);
  }
  ::CORBA::Long CO_TrafficAlert_Ack(const char* _userid, const char* _alertID,
                                    ::CORBA::Char _qualif) {
  return _ptr->CO_TrafficAlert_Ack(_userid, _alertID, _qualif);
  }
  ::CORBA::Long CO_GetHistTrafficAlerts(const char* _AlertSource,
                                        ::CORBA::LongLong _StartDate,
                                        ::CORBA::LongLong _EndDate,
                                        ::itransport::Traffic_Alert_Seq_out _alert_lst) {
  return _ptr->CO_GetHistTrafficAlerts(_AlertSource, _StartDate, _EndDate, _alert_lst);
  }
  ::CORBA::Long CO_ViewTrafficAlert(const char* _userid, const char* _alertID,
                                    const char* _monID) {
  return _ptr->CO_ViewTrafficAlert(_userid, _alertID, _monID);
  }
  ::CORBA::Long CO_IR_New(const char* _userid,
                          const ::itransport::Itpt_IR& _ir) {
  return _ptr->CO_IR_New(_userid, _ir);
  }
  ::CORBA::Long CO_IR_Hist_Update(const char* _userid,
                                  const ::itransport::Itpt_IR& _ir) {
  return _ptr->CO_IR_Hist_Update(_userid, _ir);
  }
  ::CORBA::Long CO_IR_Update(const char* _userid,
                             const ::itransport::Itpt_IR& _ir,
                             ::CORBA::Short _changed_part) {
  return _ptr->CO_IR_Update(_userid, _ir, _changed_part);
  }
  ::CORBA::Long CO_IR_Closure(const char* _userid,
                              const ::itransport::Itpt_IR& _ir,
                              ::CORBA::Short _changed_part) {
  return _ptr->CO_IR_Closure(_userid, _ir, _changed_part);
  }
  ::CORBA::Long CO_IR_Finish(const char* _userid, ::CORBA::Long _irID) {
  return _ptr->CO_IR_Finish(_userid, _irID);
  }
  ::CORBA::Long CO_IR_Delete(const char* _userid, ::CORBA::Long _irID) {
  return _ptr->CO_IR_Delete(_userid, _irID);
  }
  ::CORBA::Long CO_IR_RemoveFromWeb(const char* _userid, ::CORBA::Long _irID) {
  return _ptr->CO_IR_RemoveFromWeb(_userid, _irID);
  }
  ::CORBA::Long CO_IP_Activate(const char* _userid, ::CORBA::Long _irID,
                               ::CORBA::Long _ipID, const char* _execID,
                               const ::itransport::IPCmdList& _cmd_list) {
  return _ptr->CO_IP_Activate(_userid, _irID, _ipID, _execID, _cmd_list);
  }
  ::CORBA::Long CO_GetIR(const char* _userid, ::CORBA::Long _irID,
                         ::itransport::Itpt_IR_out _ir,
                         ::CORBA::Boolean_out _edit_flag) {
  return _ptr->CO_GetIR(_userid, _irID, _ir, _edit_flag);
  }
  ::CORBA::Long CO_ReleaseIR(const char* _userid, ::CORBA::Long _irID) {
  return _ptr->CO_ReleaseIR(_userid, _irID);
  }
  ::CORBA::Long CO_GetCurrentIRList(::itransport::Itpt_IR_Seq_out _ir_list) {
  return _ptr->CO_GetCurrentIRList(_ir_list);
  }
  ::CORBA::Long CO_GetCurrentIRUser(const char* _current_userid,
                                    ::CORBA::Long _irID,
                                    ::CORBA::String_out _old_userid,
                                    ::CORBA::String_out _iwID) {
  return _ptr->CO_GetCurrentIRUser(_current_userid, _irID, _old_userid, _iwID);
  }
  ::CORBA::Long CO_GetHistIRList(::CORBA::LongLong _start_date,
                                 ::CORBA::LongLong _end_date,
                                 ::itransport::Itpt_IR_Seq_out _ir_list) {
  return _ptr->CO_GetHistIRList(_start_date, _end_date, _ir_list);
  }
  ::CORBA::Long CO_GetHistIRListByPlatNum(const char* _plat_num,
                                          ::CORBA::LongLong _start_date,
                                          ::CORBA::LongLong _end_date,
                                          ::itransport::Itpt_IR_Seq_out _ir_list) {
  return _ptr->CO_GetHistIRListByPlatNum(_plat_num, _start_date, _end_date, _ir_list);
  }
  ::CORBA::Long CO_GetHistIR(const char* _userid, ::CORBA::Long _irID,
                             ::itransport::Itpt_IR_out _ir) {
  return _ptr->CO_GetHistIR(_userid, _irID, _ir);
  }
  ::CORBA::Long CO_GetHistJunctionIR(const char* _userid, ::CORBA::Long _irID,
                                     ::itransport::Itpt_IR_Seq_out _ir) {
  return _ptr->CO_GetHistJunctionIR(_userid, _irID, _ir);
  }
  ::CORBA::Long CO_Get_HistIPList(const char* _userid, ::CORBA::Long _ir_id,
                                  ::itransport::IP_Struct_List_out _ip_list) {
  return _ptr->CO_Get_HistIPList(_userid, _ir_id, _ip_list);
  }
  ::CORBA::Long CO_GetIRIDByELSID(const char* _userid, ::CORBA::Long _els_id) {
  return _ptr->CO_GetIRIDByELSID(_userid, _els_id);
  }
  ::CORBA::Long CO_ViewIR(const char* _userid, ::CORBA::Long _IRID,
                          const char* _monID) {
  return _ptr->CO_ViewIR(_userid, _IRID, _monID);
  }
  ::CORBA::Long CO_GetConfig_PrdPlanList(::CORBA::Short _pp_type,
                                         ::CORBA::Short _pp_zone,
                                         ::CORBA::Short _fire_mode,
                                         ::CORBA::Short _activation_flag,
                                         ::itransport::PrdPlanHeaderStructSeq_out _pp_lst) {
  return _ptr->CO_GetConfig_PrdPlanList(_pp_type, _pp_zone, _fire_mode, _activation_flag, 
                                        _pp_lst);
  }
  ::CORBA::Long CO_Get_PrdPlan(::CORBA::Long _PPId,
                               ::itransport::PrdPlanStruct_out _pp) {
  return _ptr->CO_Get_PrdPlan(_PPId, _pp);
  }
  ::CORBA::Long CO_Get_JetFanList(::itransport::EMJetFanListSeq_out _jflist) {
  return _ptr->CO_Get_JetFanList(_jflist);
  }
  ::CORBA::Long CO_GetConfig_SchPrdPlanList(::itransport::SchedulePrdPlanStructSeq_out _sch_pp_lst) {
  return _ptr->CO_GetConfig_SchPrdPlanList(_sch_pp_lst);
  }
  ::CORBA::Long CO_Get_SchPrdPlan(::CORBA::Long _PPId,
                                  ::itransport::SchedulePrdPlanStructSeq_out _sch_pp_lst) {
  return _ptr->CO_Get_SchPrdPlan(_PPId, _sch_pp_lst);
  }
  ::CORBA::Long CO_Get_ResPrdPlan(::CORBA::Long _PPId,
                                  ::itransport::ResponsePrdPlanStructSeq_out _res_pp_lst) {
  return _ptr->CO_Get_ResPrdPlan(_PPId, _res_pp_lst);
  }
  ::CORBA::Long CO_Add_PrdPlan(const char* _userid,
                               const ::itransport::PrdPlanStruct& _pp,
                               ::CORBA::Long_out _pp_id,
                               ::CORBA::Long_out _external_id) {
  return _ptr->CO_Add_PrdPlan(_userid, _pp, _pp_id, _external_id);
  }
  ::CORBA::Long CO_Modify_PrdPlan(const char* _userid,
                                  const ::itransport::PrdPlanStruct& _pp) {
  return _ptr->CO_Modify_PrdPlan(_userid, _pp);
  }
  ::CORBA::Long CO_Delete_PrdPlan(const char* _userid, ::CORBA::Long _PP_ID) {
  return _ptr->CO_Delete_PrdPlan(_userid, _PP_ID);
  }
  ::CORBA::Long CO_Add_SchedulePrdPlan(const char* _userid,
                                       const ::itransport::SchedulePrdPlanStruct& _sch_pp,
                                       ::CORBA::Long_out _sch_id) {
  return _ptr->CO_Add_SchedulePrdPlan(_userid, _sch_pp, _sch_id);
  }
  ::CORBA::Long CO_Modify_SchedulePrdPlan(const char* _userid,
                                          const ::itransport::SchedulePrdPlanStruct& _sch_pp) {
  return _ptr->CO_Modify_SchedulePrdPlan(_userid, _sch_pp);
  }
  ::CORBA::Long CO_Delete_SchedulePrdPlan(const char* _userid,
                                          ::CORBA::Long _ScheduleID) {
  return _ptr->CO_Delete_SchedulePrdPlan(_userid, _ScheduleID);
  }
  ::CORBA::Long CO_Add_ResponsePrdPlan(const char* _userid,
                                       const ::itransport::ResponsePrdPlanStruct& _res_pp,
                                       ::CORBA::Long_out _res_id) {
  return _ptr->CO_Add_ResponsePrdPlan(_userid, _res_pp, _res_id);
  }
  ::CORBA::Long CO_Modify_ResponsePrdPlan(const char* _userid,
                                          const ::itransport::ResponsePrdPlanStruct& _res_pp) {
  return _ptr->CO_Modify_ResponsePrdPlan(_userid, _res_pp);
  }
  ::CORBA::Long CO_Delete_ResponsePrdPlan(const char* _userid,
                                          ::CORBA::Long _ResponseID) {
  return _ptr->CO_Delete_ResponsePrdPlan(_userid, _ResponseID);
  }
  ::CORBA::Long CO_PrdPlan_Activate(const char* _userid,
                                    const ::itransport::PrdPlanHeaderStruct& _plan,
                                    const char* _execID,
                                    ::CORBA::Long _fireAreaID) {
  return _ptr->CO_PrdPlan_Activate(_userid, _plan, _execID, _fireAreaID);
  }
  ::CORBA::Long CO_PrdPlan_Release(const char* _userid,
                                   const ::itransport::PrdPlanHeaderStruct& _plan,
                                   const char* _execID) {
  return _ptr->CO_PrdPlan_Release(_userid, _plan, _execID);
  }
  ::CORBA::Long CO_Get_FirePlans(::CORBA::Short _fire_area_id,
                                 ::CORBA::Short _activation_flag,
                                 ::itransport::PrdPlanStructSeq_out _pp_lst) {
  return _ptr->CO_Get_FirePlans(_fire_area_id, _activation_flag, _pp_lst);
  }
  ::CORBA::Long CO_Put_LockList(const char* _iwID,
                                const ::itransport::LockListStructSeq& _lock_list) {
  return _ptr->CO_Put_LockList(_iwID, _lock_list);
  }
  ::CORBA::Long CO_View_Cmd_Log(::CORBA::LongLong _start_date,
                                ::CORBA::LongLong _end_date,
                                const char* _user_id, const char* _type,
                                ::itransport::HistCmdLogForViewingSeq_out _cmd_log) {
  return _ptr->CO_View_Cmd_Log(_start_date, _end_date, _user_id, _type, _cmd_log);
  }
  ::CORBA::Long CO_Upload_Ope_Cmd_Log(const ::itransport::HistOpeCmdLogStructSeq& _cmd_log) {
  return _ptr->CO_Upload_Ope_Cmd_Log(_cmd_log);
  }
  ::CORBA::Long CO_Upload_Eqp_Cmd_Log(const ::itransport::HistEqpCmdLogStructSeq& _cmd_log) {
  return _ptr->CO_Upload_Eqp_Cmd_Log(_cmd_log);
  }
  ::CORBA::Long CO_Upload_Ir_Cmd_Log(const ::itransport::HistIrCmdLogStructSeq& _cmd_log) {
  return _ptr->CO_Upload_Ir_Cmd_Log(_cmd_log);
  }
  ::CORBA::Long CO_Upload_PP_Cmd_Log(const ::itransport::HistPPCmdLogStructSeq& _cmd_log) {
  return _ptr->CO_Upload_PP_Cmd_Log(_cmd_log);
  }
  ::CORBA::Long CO_User_Login(const char* _iw_id, const char* _user_id,
                              const ::itransport::OctetList& _zone_id,
                              const char* _profile_id,
                              const char* _profile_desc,
                              ::CORBA::Short _training_flag) {
  return _ptr->CO_User_Login(_iw_id, _user_id, _zone_id, _profile_id, _profile_desc, 
                             _training_flag);
  }
  ::CORBA::Long CO_User_Logout(const char* _iw_id, const char* _user_id) {
  return _ptr->CO_User_Logout(_iw_id, _user_id);
  }
  ::CORBA::Long CO_Get_CurrentZoneIwUserInfo(::itransport::ZoneIwUserInfoStructSeq_out _cur_ziu_lst) {
  return _ptr->CO_Get_CurrentZoneIwUserInfo(_cur_ziu_lst);
  }
  ::CORBA::Long CO_Force_User_Logout(const char* _superuser_id,
                                     const char* _user_id) {
  return _ptr->CO_Force_User_Logout(_superuser_id, _user_id);
  }
  ::CORBA::Long CO_Switch_TEM(const char* _user_id, ::CORBA::Short _onoff) {
  return _ptr->CO_Switch_TEM(_user_id, _onoff);
  }
  ::CORBA::Long CO_Switch_IW_GIS(const char* _user_id, ::CORBA::Short _onoff) {
  return _ptr->CO_Switch_IW_GIS(_user_id, _onoff);
  }
  ::CORBA::Long CO_Switch_to_PCM(const char* _user_id) {
  return _ptr->CO_Switch_to_PCM(_user_id);
  }
  ::CORBA::Long CO_Shutdown_OIM(const char* _userid) {
  return _ptr->CO_Shutdown_OIM(_userid);
  }
  ::CORBA::Long CO_Cmd_Log(const char* _userid, const char* _cmd_type,
                           const char* _cmd_detail) {
  return _ptr->CO_Cmd_Log(_userid, _cmd_type, _cmd_detail);
  }
  ::CORBA::Long CO_Reload_OIE_Prop(const char* _userid) {
  return _ptr->CO_Reload_OIE_Prop(_userid);
  }
  ::CORBA::Long CO_DEM_Status(const char* _userid) {
  return _ptr->CO_DEM_Status(_userid);
  }
  ::CORBA::Long CO_System_Status(const char* _iw_id,
                                 ::itransport::System_Status_out _system_status) {
  return _ptr->CO_System_Status(_iw_id, _system_status);
  }
  ::CORBA::Long CO_Generate_FaxNo(const char* _userid) {
  return _ptr->CO_Generate_FaxNo(_userid);
  }
  ::CORBA::Long CO_StartT3(const char* _userid, ::CORBA::Boolean _start) {
  return _ptr->CO_StartT3(_userid, _start);
  }
  ::CORBA::Long CO_Get_AID_Status(const char* _userid,
                                  ::CORBA::Boolean _ewayFlag) {
  return _ptr->CO_Get_AID_Status(_userid, _ewayFlag);
  }
  ::CORBA::Long CO_Set_AID_Status(const char* _userid,
                                  ::CORBA::Boolean _ewayFlag,
                                  ::CORBA::Boolean _status) {
  return _ptr->CO_Set_AID_Status(_userid, _ewayFlag, _status);
  }
  ::CORBA::Long CO_Get_Hist_EquipmentStatus(const char* _userid,
                                            ::CORBA::LongLong _startTime,
                                            ::CORBA::LongLong _endTime,
                                            ::itransport::His_Equip_Status_Seq_out _status) {
  return _ptr->CO_Get_Hist_EquipmentStatus(_userid, _startTime, _endTime, _status);
  }
  ::CORBA::Long CO_Get_IPList(const char* _userid, ::CORBA::Long _ir_id,
                              ::itransport::IP_Struct_List_out _ip_list) {
  return _ptr->CO_Get_IPList(_userid, _ir_id, _ip_list);
  }
  ::CORBA::Long CO_Get_IPCmdList(const char* _userid, ::CORBA::Long _ir_id,
                                 ::CORBA::Long _ip_id,
                                 ::itransport::IPCmdList_out _cmd_list) {
  return _ptr->CO_Get_IPCmdList(_userid, _ir_id, _ip_id, _cmd_list);
  }
  ::CORBA::Long CO_IPCmdStatusRefresh(const char* _userid,
                                      ::CORBA::Long _ir_id,
                                      ::CORBA::Long _ip_id,
                                      ::itransport::IPCmdList& _cmd_list) {
  return _ptr->CO_IPCmdStatusRefresh(_userid, _ir_id, _ip_id, _cmd_list);
  }
  ::CORBA::Long CO_Get_APList(const char* _userid, ::CORBA::Long _ir_id,
                              ::itransport::AP_Struct_List_out _ap_list1,
                              ::itransport::AP_Struct_List_out _ap_list2) {
  return _ptr->CO_Get_APList(_userid, _ir_id, _ap_list1, _ap_list2);
  }
  ::CORBA::Long CO_Get_APCmdList(const char* _userid, ::CORBA::Long _ir_id,
                                 ::CORBA::Long _ap_id1,
                                 ::itransport::APCmdList_out _cmd_list1,
                                 ::CORBA::Long _ap_id2,
                                 ::itransport::APCmdList_out _cmd_list2) {
  return _ptr->CO_Get_APCmdList(_userid, _ir_id, _ap_id1, _cmd_list1, _ap_id2, 
                                _cmd_list2);
  }
  ::CORBA::Long CO_APCmdStatusRefresh(const char* _userid,
                                      ::CORBA::Long _ir_id,
                                      ::CORBA::Long _ap_id1,
                                      ::itransport::APCmdList& _cmd_list1,
                                      ::CORBA::Long _ap_id2,
                                      ::itransport::APCmdList& _cmd_list2) {
  return _ptr->CO_APCmdStatusRefresh(_userid, _ir_id, _ap_id1, _cmd_list1, _ap_id2, 
                                     _cmd_list2);
  }
  ::CORBA::Long CO_AP_Activate(const char* _userid, ::CORBA::Long _ir_id,
                               const char* _exec_id, ::CORBA::Long _ap_id1,
                               const ::itransport::APCmdList& _cmd_list1,
                               ::CORBA::Long _ap_id2,
                               const ::itransport::APCmdList& _cmd_list2) {
  return _ptr->CO_AP_Activate(_userid, _ir_id, _exec_id, _ap_id1, _cmd_list1, _ap_id2, 
                              _cmd_list2);
  }
  ::CORBA::Long CO_IP_Manual(const char* _userid, ::CORBA::Long _ir_id,
                             ::CORBA::Boolean _manul) {
  return _ptr->CO_IP_Manual(_userid, _ir_id, _manul);
  }
  ::CORBA::Long CO_GetHistReadingAlarms(::CORBA::LongLong _StartDate,
                                        ::CORBA::LongLong _EndDate,
                                        ::itransport::Reading_Alarm_Seq_out _alarm_lst) {
  return _ptr->CO_GetHistReadingAlarms(_StartDate, _EndDate, _alarm_lst);
  }
  ::CORBA::Long CO_GetIWPwdPolicy(::CORBA::Long_out _expiry_period,
                                  ::CORBA::Long_out _grace_period,
                                  ::CORBA::Long_out _retry_count) {
  return _ptr->CO_GetIWPwdPolicy(_expiry_period, _grace_period, _retry_count);
  }
  ::CORBA::Long CO_WriteIWPwdPolicy(const char* _userid,
                                    ::CORBA::Long _expiry_period,
                                    ::CORBA::Long _grace_period,
                                    ::CORBA::Long _retry_count) {
  return _ptr->CO_WriteIWPwdPolicy(_userid, _expiry_period, _grace_period, _retry_count);
  }
  ::CORBA::Long CO_GetEway_Config_VMS_Lib(const char* _userid,
                                          ::itransport::Eway_Config_VMS_Lib_Seq_out _config_list) {
  return _ptr->CO_GetEway_Config_VMS_Lib(_userid, _config_list);
  }
  ::CORBA::Long CO_IW_MSG(const char* _iwid, const char* _msg) {
  return _ptr->CO_IW_MSG(_iwid, _msg);
  }
  ::CORBA::Long CO_GetLandmark(const char* _user_id,
                               const ::itransport::Itpt_IR& _ir,
                               ::itransport::StringList_out _landMarks) {
  return _ptr->CO_GetLandmark(_user_id, _ir, _landMarks);
  }
  ::CORBA::Long CO_UMH_SendEMASAlarm(const char* _user_id,
                                     const ::itransport::Tech_Alarm_EMAS& _alarm) {
  return _ptr->CO_UMH_SendEMASAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_UMH_SendGLIDEAlarm(const char* _user_id,
                                      const ::itransport::Tech_Alarm_GLIDE& _alarm) {
  return _ptr->CO_UMH_SendGLIDEAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_UMH_SendOPEAlarm(const char* _user_id,
                                    const ::itransport::ITPT_UMH_ITSAlarmOpen& _alarm) {
  return _ptr->CO_UMH_SendOPEAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_UMH_CancelSending(const char* _user_id,
                                     const char* _alarm_id) {
  return _ptr->CO_UMH_CancelSending(_user_id, _alarm_id);
  }
  ::CORBA::Long CO_UMH_CallinAlarm_New_EMAS(const char* _user_id,
                                            const ::itransport::Tech_Alarm_EMAS& _alarm,
                                            ::CORBA::Boolean _send) {
  return _ptr->CO_UMH_CallinAlarm_New_EMAS(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_UMH_CallinAlarm_New_GLIDE(const char* _user_id,
                                             const ::itransport::Tech_Alarm_GLIDE& _alarm,
                                             ::CORBA::Boolean _send) {
  return _ptr->CO_UMH_CallinAlarm_New_GLIDE(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_UMH_CallinAlarm_False(const char* _user_id,
                                         const char* _alarm_id) {
  return _ptr->CO_UMH_CallinAlarm_False(_user_id, _alarm_id);
  }
  ::CORBA::Long CO_UMH_CallinAlarm_Close(const char* _user_id,
                                         const char* _alarm_id) {
  return _ptr->CO_UMH_CallinAlarm_Close(_user_id, _alarm_id);
  }
  ::CORBA::Long CO_UMH_CurrentWorkOrder(const char* _user_id,
                                        ::itransport::UMH_ITPT_WO_List_out _wo_list) {
  return _ptr->CO_UMH_CurrentWorkOrder(_user_id, _wo_list);
  }
  ::CORBA::Long CO_UMH_WorkOrderChildren(const char* _user_id,
                                         const char* _wo_id,
                                         ::itransport::UMH_ITPT_WO_List_out _children) {
  return _ptr->CO_UMH_WorkOrderChildren(_user_id, _wo_id, _children);
  }
  ::CORBA::Long CO_UMH_HistWorkOrder72hr(const char* _user_id,
                                         ::itransport::UMH_ITPT_WO_List_out _wo_list) {
  return _ptr->CO_UMH_HistWorkOrder72hr(_user_id, _wo_list);
  }
  ::CORBA::Long CO_UMH_AnyWorkOrder(const char* _user_id, const char* _wo_id,
                                    ::itransport::UMH_ITPT_WO_out _wo) {
  return _ptr->CO_UMH_AnyWorkOrder(_user_id, _wo_id, _wo);
  }
  ::CORBA::Long CO_UMH_HistWorkOrder(const char* _user_id,
                                     ::CORBA::LongLong _startTime,
                                     ::CORBA::LongLong _endTime,
                                     ::itransport::UMH_ITPT_WO_List_out _wo_list) {
  return _ptr->CO_UMH_HistWorkOrder(_user_id, _startTime, _endTime, _wo_list);
  }
  ::CORBA::Long CO_UMH_CurrentOPEStatus(const char* _user_id,
                                        ::itransport::OPE_Status_List_out _ope_list) {
  return _ptr->CO_UMH_CurrentOPEStatus(_user_id, _ope_list);
  }
  ::CORBA::Long CO_UMH_Get_FailureClass(const char* _iw_id,
                                        ::itransport::UMH_FailureClass_Seq_out _list) {
  return _ptr->CO_UMH_Get_FailureClass(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_Get_ProblemCode(const char* _iw_id,
                                       ::itransport::UMH_ProblemCode_Seq_out _list) {
  return _ptr->CO_UMH_Get_ProblemCode(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_Get_SignalInv(const char* _iw_id,
                                     ::itransport::UMH_SignalInv_Seq_out _list) {
  return _ptr->CO_UMH_Get_SignalInv(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_Get_LaborCode(const char* _iw_id,
                                     ::itransport::UMH_LaborCode_Seq_out _list) {
  return _ptr->CO_UMH_Get_LaborCode(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_Get_Contractor(const char* _iw_id,
                                      ::itransport::UMH_Contractor_Seq_out _list) {
  return _ptr->CO_UMH_Get_Contractor(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_Get_WO_Status(const char* _iw_id,
                                     ::itransport::UMH_WO_Status_Seq_out _list) {
  return _ptr->CO_UMH_Get_WO_Status(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_WO_Priority(const char* _iw_id,
                                   ::itransport::UMH_WO_Priority_Seq_out _list) {
  return _ptr->CO_UMH_WO_Priority(_iw_id, _list);
  }
  ::CORBA::Long CO_UMH_WO_Hierarchy(const char* _iw_id,
                                    ::itransport::UMH_WO_Hierarchy_Seq_out _list) {
  return _ptr->CO_UMH_WO_Hierarchy(_iw_id, _list);
  }
  ::CORBA::Long CO_CallinAlarm_Get_CallerOrigin(const char* _iw_id,
                                                ::itransport::StringSeq_out _origin_lst) {
  return _ptr->CO_CallinAlarm_Get_CallerOrigin(_iw_id, _origin_lst);
  }
  ::CORBA::Long CO_Get_Eway_Ent_Ext_Desc(const char* _iw_id,
                                         ::itransport::Eway_Ent_Ext_Desc_Seq_out _list) {
  return _ptr->CO_Get_Eway_Ent_Ext_Desc(_iw_id, _list);
  }
  ::CORBA::Long CO_Get_GLIDE_Tech_Alarm_Desc(const char* _iw_id,
                                             ::itransport::GLIDE_Tech_Alarm_Desc_Seq_out _list) {
  return _ptr->CO_Get_GLIDE_Tech_Alarm_Desc(_iw_id, _list);
  }
  ::CORBA::Long CO_ConfirmDuplicate_Alarm(const char* _user_id,
                                          ::CORBA::Long _unique_id,
                                          ::CORBA::Boolean _confirm) {
  return _ptr->CO_ConfirmDuplicate_Alarm(_user_id, _unique_id, _confirm);
  }
  ::CORBA::Long CO_GetDuplicate_Alarms(const char* _user_id,
                                       ::itransport::UMH_Dup_Alarm_List_out _dup_alarm_list) {
  return _ptr->CO_GetDuplicate_Alarms(_user_id, _dup_alarm_list);
  }
  ::CORBA::Long CO_GetKPEEqtStatus(::itransport::KPEEqtStatusSeq_out _statusList) {
  return _ptr->CO_GetKPEEqtStatus(_statusList);
  }
  ::CORBA::Long CO_Get_KPECamList(::itransport::KPECamInfoStructSeq_out _list) {
  return _ptr->CO_Get_KPECamList(_list);
  }
  ::CORBA::Long CO_CallinAlarm_New_JEye(const char* _user_id,
                                        const ::itransport::Tech_Alarm_JEYE& _alarm,
                                        ::CORBA::Boolean _send) {
  return _ptr->CO_CallinAlarm_New_JEye(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_CallinAlarm_Update_PMCS(const char* _user_id,
                                           const ::itransport::Reading_Alarm_PMCS& _alarm,
                                           ::CORBA::Boolean _send) {
  return _ptr->CO_CallinAlarm_Update_PMCS(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_CallinAlarm_Update_Fire(const char* _user_id,
                                           const ::itransport::Reading_Alarm_Fire& _alarm,
                                           ::CORBA::Boolean _send) {
  return _ptr->CO_CallinAlarm_Update_Fire(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_CallinAlarm_Update_Threshold(const char* _user_id,
                                                const ::itransport::Tech_Alarm_TTDThreshold& _alarm,
                                                ::CORBA::Boolean _send) {
  return _ptr->CO_CallinAlarm_Update_Threshold(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_UMH_SendJEyeAlarm(const char* _user_id,
                                     const ::itransport::Tech_Alarm_JEYE& _alarm) {
  return _ptr->CO_UMH_SendJEyeAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_UMH_SendPMCSAlarm(const char* _user_id,
                                     const ::itransport::Reading_Alarm_PMCS& _alarm) {
  return _ptr->CO_UMH_SendPMCSAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_UMH_SendFireAlarm(const char* _user_id,
                                     const ::itransport::Reading_Alarm_Fire& _alarm) {
  return _ptr->CO_UMH_SendFireAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_UMH_SendThresholdAlarm(const char* _user_id,
                                          const ::itransport::Tech_Alarm_TTDThreshold& _alarm) {
  return _ptr->CO_UMH_SendThresholdAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_Config_SendExtLink(const char* _user_id,
                                      const ::itransport::Interface_Status& _info) {
  return _ptr->CO_Config_SendExtLink(_user_id, _info);
  }
  ::CORBA::Long CO_Get_SendExtLink(const char* _user_id,
                                   ::itransport::Interface_Status_Seq_out _infos) {
  return _ptr->CO_Get_SendExtLink(_user_id, _infos);
  }
  ::CORBA::Long CO_GetJEyeEquipmentList(const char* _user_id,
                                        ::itransport::JEyeEquipment_Seq_out _eqts) {
  return _ptr->CO_GetJEyeEquipmentList(_user_id, _eqts);
  }
  ::CORBA::Long CO_GetIRIDByELSID_KPE(const char* _userid,
                                      ::CORBA::Long _els_id) {
  return _ptr->CO_GetIRIDByELSID_KPE(_userid, _els_id);
  }
  ::CORBA::Long CO_CallinAlarm_New_ST(const char* _user_id,
                                      const ::itransport::Tech_Alarm_ST& _alarm,
                                      ::CORBA::Boolean _send) {
  return _ptr->CO_CallinAlarm_New_ST(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_UMH_SendSTAlarm(const char* _user_id,
                                   const ::itransport::Tech_Alarm_ST& _alarm) {
  return _ptr->CO_UMH_SendSTAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_CallinAlarm_Update_ST(const char* _user_id,
                                         const ::itransport::Reading_Alarm_ST& _alarm,
                                         ::CORBA::Boolean _send) {
  return _ptr->CO_CallinAlarm_Update_ST(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_UMH_SendSTReadingAlarm(const char* _user_id,
                                          const ::itransport::Reading_Alarm_ST& _alarm) {
  return _ptr->CO_UMH_SendSTReadingAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_GetEMASTunnelVMSEqtList(::itransport::StringSeq_out _eqt_lst) {
  return _ptr->CO_GetEMASTunnelVMSEqtList(_eqt_lst);
  }
  ::CORBA::Long CO_GetConfig_ITSPicCode(const char* _its_id,
                                        const char* _pic_type,
                                        ::itransport::ITSPicCodeStructSeq_out _picc_lst) {
  return _ptr->CO_GetConfig_ITSPicCode(_its_id, _pic_type, _picc_lst);
  }
  ::CORBA::Long CO_Add_ITSPicCode(const char* _userid,
                                  const ::itransport::ITSPicCodeStruct& _picc) {
  return _ptr->CO_Add_ITSPicCode(_userid, _picc);
  }
  ::CORBA::Long CO_Modify_ITSPicCode(const char* _userid,
                                     const ::itransport::ITSPicCodeStruct& _picc) {
  return _ptr->CO_Modify_ITSPicCode(_userid, _picc);
  }
  ::CORBA::Long CO_Delete_ITSPicCode(const char* _userid,
                                     const ::itransport::ITSPicCodeStruct& _picc) {
  return _ptr->CO_Delete_ITSPicCode(_userid, _picc);
  }
  ::CORBA::Long CO_Get_EquipmentList(const char* _eqt_type,
                                     const char* _its_id,
                                     ::itransport::EMASEqtInfoStructSeq_out _eqt_lst) {
  return _ptr->CO_Get_EquipmentList(_eqt_type, _its_id, _eqt_lst);
  }
  ::CORBA::Long CO_Get_EqtStatus_ST(const char* _eqt_id,
                                    ::CORBA::Any_out _status) {
  return _ptr->CO_Get_EqtStatus_ST(_eqt_id, _status);
  }
  ::CORBA::Long CO_Get_ST_Default_VMS_Color(::itransport::ST_VMS_Type _vmsType,
                                            ::CORBA::String_out _value) {
  return _ptr->CO_Get_ST_Default_VMS_Color(_vmsType, _value);
  }
  ::CORBA::Long CO_Get_VMSLibrary_ST(::itransport::ST_VMS_Type _vmsType,
                                     ::CORBA::Short _eway_code,
                                     ::CORBA::Long _cate,
                                     ::itransport::T_ST_VMS_Seq_out _vmsSeq) {
  return _ptr->CO_Get_VMSLibrary_ST(_vmsType, _eway_code, _cate, _vmsSeq);
  }
  ::CORBA::Long CO_UpdateList_VMSLibrary_ST(::itransport::ST_VMS_Type _vmsType,
                                            const char* _userid,
                                            ::CORBA::Short _eway_code,
                                            ::CORBA::Long _cate,
                                            const ::itransport::T_ST_VMS_Seq& _vmsSeq) {
  return _ptr->CO_UpdateList_VMSLibrary_ST(_vmsType, _userid, _eway_code, _cate, 
                                           _vmsSeq);
  }
  ::CORBA::Long CO_Get_TaggedEqtList_ST(::itransport::EMASEqtInfoStructSeq_out _eqt_lst) {
  return _ptr->CO_Get_TaggedEqtList_ST(_eqt_lst);
  }
  ::CORBA::Long CO_Get_RBBIMessageList_ST(::CORBA::Short _zone_id,
                                          ::itransport::RBBI_Message_StructSeq_out _rbbi_lst) {
  return _ptr->CO_Get_RBBIMessageList_ST(_zone_id, _rbbi_lst);
  }
  ::CORBA::Long CO_IR_ClearFirePlan(const char* _userid) {
  return _ptr->CO_IR_ClearFirePlan(_userid);
  }
  ::CORBA::Long CO_ST_Remote_Ctrl(const char* _User_ID,
                                  const char* _Command_Id,
                                  const char* _EquipmentId,
                                  const char* _ControlTypeCode,
                                  const char* _NewValue) {
  return _ptr->CO_ST_Remote_Ctrl(_User_ID, _Command_Id, _EquipmentId, _ControlTypeCode, 
                                 _NewValue);
  }
  ::CORBA::Long CO_ST_Remote_Ctrl_Tagging(const char* _User_ID,
                                          const char* _Command_Id,
                                          const char* _EquipmentId,
                                          const char* _ControlTypeCode,
                                          ::CORBA::Short _NewValue,
                                          const char* _Comments) {
  return _ptr->CO_ST_Remote_Ctrl_Tagging(_User_ID, _Command_Id, _EquipmentId, _ControlTypeCode, 
                                         _NewValue, _Comments);
  }
  ::CORBA::Long CO_ST_Default_Remote_Ctrl(const char* _User_ID,
                                          const char* _Command_Id,
                                          const char* _EquipmentId,
                                          const char* _ControlTypeCode) {
  return _ptr->CO_ST_Default_Remote_Ctrl(_User_ID, _Command_Id, _EquipmentId, _ControlTypeCode);
  }
  ::CORBA::Long CO_GetConfig_EwayVmsCate(::CORBA::Short _eway_code,
                                         ::itransport::VMSLibGeneralStructSeq_out _cate_list) {
  return _ptr->CO_GetConfig_EwayVmsCate(_eway_code, _cate_list);
  }
  ::CORBA::Long CO_Get_FirePlans_ST(::CORBA::Short _fire_area_id,
                                    ::CORBA::Short _activation_flag,
                                    ::itransport::PrdPlanStructSeq_out _pp_lst) {
  return _ptr->CO_Get_FirePlans_ST(_fire_area_id, _activation_flag, _pp_lst);
  }
  ::CORBA::Long CO_GetEMASNoRTStatus(::itransport::EMAS_NoRT_StructSeq_out _noRTList) {
  return _ptr->CO_GetEMASNoRTStatus(_noRTList);
  }
  ::CORBA::Long CO_EMASNoRTAck(const char* _EquipmentId,
                               const char* _attrCode) {
  return _ptr->CO_EMASNoRTAck(_EquipmentId, _attrCode);
  }
  ::CORBA::Long CO_JunctionIR_New(const char* _userid,
                                  const ::itransport::Itpt_IR_Seq& _junction_ir) {
  return _ptr->CO_JunctionIR_New(_userid, _junction_ir);
  }
  ::CORBA::Long CO_JunctionIR_Update(const char* _userid,
                                     const ::itransport::Itpt_IR_Seq& _junction_ir) {
  return _ptr->CO_JunctionIR_Update(_userid, _junction_ir);
  }
  ::CORBA::Long CO_JunctionIR_Closure(const char* _userid,
                                      const ::itransport::Itpt_IR_Seq& _junction_ir) {
  return _ptr->CO_JunctionIR_Closure(_userid, _junction_ir);
  }
  ::CORBA::Long CO_JunctionIR_Hist_Update(const char* _userid,
                                          const ::itransport::Itpt_IR_Seq& _junction_ir) {
  return _ptr->CO_JunctionIR_Hist_Update(_userid, _junction_ir);
  }
  ::CORBA::Long CO_JunctionIR_Get(const char* _userid, ::CORBA::Long _irID,
                                  ::itransport::Itpt_IR_Seq_out _ir,
                                  ::CORBA::Boolean_out _edit_flag) {
  return _ptr->CO_JunctionIR_Get(_userid, _irID, _ir, _edit_flag);
  }
  ::CORBA::Long CO_GetVMSTemplateList(const char* _system,
                                      const char* _equipmentType,
                                      ::itransport::StringSeq_out _templateName,
                                      ::itransport::StringSeq_out _content) {
  return _ptr->CO_GetVMSTemplateList(_system, _equipmentType, _templateName, _content);
  }
  ::CORBA::Long CO_GetEac_Config_VMS_Lib(const char* _userid,
                                         ::itransport::Eac_Config_VMS_Lib_Seq_out _config_list) {
  return _ptr->CO_GetEac_Config_VMS_Lib(_userid, _config_list);
  }
  ::CORBA::Long CO_GetPgs_Config_VMS_Lib(const char* _userid,
                                         ::itransport::Pgs_Config_VMS_Lib_Seq_out _config_list) {
  return _ptr->CO_GetPgs_Config_VMS_Lib(_userid, _config_list);
  }
  ::CORBA::Long CO_GetVMS1Library(::CORBA::Short _eac_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_VMS1_Seq_out _vms1seq) {
  return _ptr->CO_GetVMS1Library(_eac_code, _cate, _vms1seq);
  }
  ::CORBA::Long CO_GetVMS2Library(::CORBA::Short _eac_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_VMS2_Seq_out _vms2seq) {
  return _ptr->CO_GetVMS2Library(_eac_code, _cate, _vms2seq);
  }
  ::CORBA::Long CO_GetCVMSLibrary(::CORBA::Short _eac_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_CVMS_Seq_out _cvmsseq) {
  return _ptr->CO_GetCVMSLibrary(_eac_code, _cate, _cvmsseq);
  }
  ::CORBA::Long CO_GetRVMSLibrary(::CORBA::Short _eac_code,
                                  ::CORBA::Long _cate,
                                  ::itransport::T_RVMS_Seq_out _rvmsseq) {
  return _ptr->CO_GetRVMSLibrary(_eac_code, _cate, _rvmsseq);
  }
  ::CORBA::Long CO_UpdateListVMS1Library(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_VMS1_Seq& _vms1seq) {
  return _ptr->CO_UpdateListVMS1Library(_userid, _eway_code, _cate, _vms1seq);
  }
  ::CORBA::Long CO_UpdateListVMS2Library(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_VMS2_Seq& _vms2seq) {
  return _ptr->CO_UpdateListVMS2Library(_userid, _eway_code, _cate, _vms2seq);
  }
  ::CORBA::Long CO_UpdateListCVMSLibrary(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_CVMS_Seq& _cvmsseq) {
  return _ptr->CO_UpdateListCVMSLibrary(_userid, _eway_code, _cate, _cvmsseq);
  }
  ::CORBA::Long CO_UpdateListRVMSLibrary(const char* _userid,
                                         ::CORBA::Short _eway_code,
                                         ::CORBA::Long _cate,
                                         const ::itransport::T_RVMS_Seq& _rvmsseq) {
  return _ptr->CO_UpdateListRVMSLibrary(_userid, _eway_code, _cate, _rvmsseq);
  }
  ::CORBA::Long CO_Get_VMSDefMsg_By_RoadCode(const char* _vms_type,
                                             ::CORBA::Short _road_code,
                                             ::itransport::StringList_out _eqt_id_lst,
                                             ::itransport::StringList_out _def_msg_lst) {
  return _ptr->CO_Get_VMSDefMsg_By_RoadCode(_vms_type, _road_code, _eqt_id_lst, 
                                            _def_msg_lst);
  }
  ::CORBA::Long CO_GetEAEquipmentList(const char* _equipmentType,
                                      ::itransport::EAEqtInfoStructSeq_out _eaEquipList) {
  return _ptr->CO_GetEAEquipmentList(_equipmentType, _eaEquipList);
  }
  ::CORBA::Long CO_GetPGSEquipmentList(const char* _equipmentType,
                                       ::itransport::PGSEqtInfoStructSeq_out _eaEquipList) {
  return _ptr->CO_GetPGSEquipmentList(_equipmentType, _eaEquipList);
  }
  ::CORBA::Long CO_GetConfigEAEquipMapping(::itransport::EaEqtLinkMappingStructSeq_out _wcs_link_lst) {
  return _ptr->CO_GetConfigEAEquipMapping(_wcs_link_lst);
  }
  ::CORBA::Long CO_GetEAEqtStatus(::itransport::EAEqt_Status_Seq_out _opeStatusSeq) {
  return _ptr->CO_GetEAEqtStatus(_opeStatusSeq);
  }
  ::CORBA::Long CO_UMH_CallinAlarm_New_EA(const char* _user_id,
                                          const ::itransport::Tech_Alarm_EA& _alarm,
                                          ::CORBA::Boolean _send) {
  return _ptr->CO_UMH_CallinAlarm_New_EA(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_UMH_SendEAAlarm(const char* _user_id,
                                   const ::itransport::Tech_Alarm_EA& _alarm) {
  return _ptr->CO_UMH_SendEAAlarm(_user_id, _alarm);
  }
  ::CORBA::Long CO_EA_Remote_Ctrl(const char* _User_ID,
                                  const char* _Command_ID,
                                  const ::itransport::EARemoteCtrlData& _remoteCtrl) {
  return _ptr->CO_EA_Remote_Ctrl(_User_ID, _Command_ID, _remoteCtrl);
  }
  ::CORBA::Long CO_EA_Remote_Ctrl_Tagging(const char* _User_ID,
                                          const char* _equipmentId,
                                          ::CORBA::Short _mode) {
  return _ptr->CO_EA_Remote_Ctrl_Tagging(_User_ID, _equipmentId, _mode);
  }
  ::CORBA::Long CO_GetAlertSnapshot(const char* _userID, const char* _alertID) {
  return _ptr->CO_GetAlertSnapshot(_userID, _alertID);
  }
  ::CORBA::Long CO_GetEndPointCorridorID(const char* _road_name,
                                         ::CORBA::Float _km_mark,
                                         ::CORBA::Short _dir,
                                         ::CORBA::Long_out _eac_id) {
  return _ptr->CO_GetEndPointCorridorID(_road_name, _km_mark, _dir, _eac_id);
  }
  ::CORBA::Long CO_EA_Default_VMSMSG_Set(const char* _EquipmentId,
                                         const char* _cmd) {
  return _ptr->CO_EA_Default_VMSMSG_Set(_EquipmentId, _cmd);
  }
  ::CORBA::Long CO_GetItptEquipmentList(const char* _equipmentType,
                                        ::itransport::ItptEqtInfoStructSeq_out _itptEquipList) {
  return _ptr->CO_GetItptEquipmentList(_equipmentType, _itptEquipList);
  }
  ::CORBA::Long CO_UMH_CallinAlarm_New_Itpt(const char* _user_id,
                                            const ::itransport::Tech_Alarm_Itpt& _alarm,
                                            ::CORBA::Boolean _send) {
  return _ptr->CO_UMH_CallinAlarm_New_Itpt(_user_id, _alarm, _send);
  }
  ::CORBA::Long CO_Messenger_GetOnlineUserList(::itransport::StringSeq_out _userList) {
  return _ptr->CO_Messenger_GetOnlineUserList(_userList);
  }
  ::CORBA::Long CO_Messenger_SendMessage(const char* _userId,
                                         const ::itransport::StringSeq& _userList,
                                         const char* _message) {
  return _ptr->CO_Messenger_SendMessage(_userId, _userList, _message);
  }
  ::CORBA::Long CO_Messenger_GetLog(const char* _userId,
                                    ::CORBA::LongLong _startTime,
                                    ::CORBA::LongLong _endTime,
                                    ::itransport::MessengerLogItemSeq_out _log) {
  return _ptr->CO_Messenger_GetLog(_userId, _startTime, _endTime, _log);
  }
  ::CORBA::Long CO_GetVmsTemplateConfig(::itransport::VmsTemplateSeq_out _templateList) {
  return _ptr->CO_GetVmsTemplateConfig(_templateList);
  }
  ::CORBA::Long CO_Restart_Visinotify(const char* _userid) {
  return _ptr->CO_Restart_Visinotify(_userid);
  }
  ::CORBA::Long CO_GetEmasImageSnapshot(const char* _userid,
                                        const char* _alertId,
                                        ::itransport::byteSeq_out _snapshotFile) {
  return _ptr->CO_GetEmasImageSnapshot(_userid, _alertId, _snapshotFile);
  }
  ::CORBA::Long CO_GetTIPLibrary(::CORBA::Short _eway_code,
                                 ::CORBA::Long _cate,
                                 ::itransport::T_TIP_Seq_out _tipSeq) {
  return _ptr->CO_GetTIPLibrary(_eway_code, _cate, _tipSeq);
  }
  ::CORBA::Long CO_GetTEPLibrary(::CORBA::Short _eway_code,
                                 ::CORBA::Long _cate,
                                 ::itransport::T_TEP_Seq_out _tepSeq) {
  return _ptr->CO_GetTEPLibrary(_eway_code, _cate, _tepSeq);
  }
  ::CORBA::Long CO_GetTTPLibrary(::CORBA::Short _eway_code,
                                 ::CORBA::Long _cate,
                                 ::itransport::T_TTP_Seq_out _ttpSeq) {
  return _ptr->CO_GetTTPLibrary(_eway_code, _cate, _ttpSeq);
  }
  ::CORBA::Long CO_GetTSPLibrary(::CORBA::Short _eway_code,
                                 ::CORBA::Long _cate,
                                 ::itransport::T_TSP_Seq_out _tspSeq) {
  return _ptr->CO_GetTSPLibrary(_eway_code, _cate, _tspSeq);
  }
  ::CORBA::Long CO_GetTICLibrary(::CORBA::Short _eway_code,
                                 ::CORBA::Long _cate,
                                 ::itransport::T_TIC_Seq_out _ticSeq) {
  return _ptr->CO_GetTICLibrary(_eway_code, _cate, _ticSeq);
  }
  ::CORBA::Long CO_UpdateListTIPLibrary(const char* _userid,
                                        ::CORBA::Short _eway_code,
                                        ::CORBA::Long _cate,
                                        const ::itransport::T_TIP_Seq& _tipSeq) {
  return _ptr->CO_UpdateListTIPLibrary(_userid, _eway_code, _cate, _tipSeq);
  }
  ::CORBA::Long CO_UpdateListTEPLibrary(const char* _userid,
                                        ::CORBA::Short _eway_code,
                                        ::CORBA::Long _cate,
                                        const ::itransport::T_TEP_Seq& _tepSeq) {
  return _ptr->CO_UpdateListTEPLibrary(_userid, _eway_code, _cate, _tepSeq);
  }
  ::CORBA::Long CO_UpdateListTTPLibrary(const char* _userid,
                                        ::CORBA::Short _eway_code,
                                        ::CORBA::Long _cate,
                                        const ::itransport::T_TTP_Seq& _ttpSeq) {
  return _ptr->CO_UpdateListTTPLibrary(_userid, _eway_code, _cate, _ttpSeq);
  }
  ::CORBA::Long CO_UpdateListTSPLibrary(const char* _userid,
                                        ::CORBA::Short _eway_code,
                                        ::CORBA::Long _cate,
                                        const ::itransport::T_TSP_Seq& _tspSeq) {
  return _ptr->CO_UpdateListTSPLibrary(_userid, _eway_code, _cate, _tspSeq);
  }
  ::CORBA::Long CO_UpdateListTICLibrary(const char* _userid,
                                        ::CORBA::Short _eway_code,
                                        ::CORBA::Long _cate,
                                        const ::itransport::T_TIC_Seq& _ticSeq) {
  return _ptr->CO_UpdateListTICLibrary(_userid, _eway_code, _cate, _ticSeq);
  }
  ::CORBA::Long CO_GetEmasToggleDuration(const char* _equipmentType,
                                         ::CORBA::Short_out _duration) {
  return _ptr->CO_GetEmasToggleDuration(_equipmentType, _duration);
  }
  ::CORBA::Long CO_SetEmasToggleDuration(const char* _userid,
                                         const char* _equipmentType,
                                         ::CORBA::Short _duration) {
  return _ptr->CO_SetEmasToggleDuration(_userid, _equipmentType, _duration);
  }
  ::CORBA::Long CO_EMAS_Full_Graphic_Remote_Ctrl(const char* _User_ID,
                                                 const char* _Command_ID,
                                                 const ::itransport::RemoteControl& _remoteCtrl) {
  return _ptr->CO_EMAS_Full_Graphic_Remote_Ctrl(_User_ID, _Command_ID, _remoteCtrl);
  }
  ::CORBA::Long CO_Update_Event_Count(const char* _iw_id,
                                      ::CORBA::Long _num_event) {
  return _ptr->CO_Update_Event_Count(_iw_id, _num_event);
  }
  ::CORBA::Long CO_Inform_Issue_Login(const char* _iw_id) {
  return _ptr->CO_Inform_Issue_Login(_iw_id);
  }
  ::CORBA::Long CO_GetConfig_IRSpeedBand(::itransport::IRSpeedBandListSeq_out _speed_band_lst) {
  return _ptr->CO_GetConfig_IRSpeedBand(_speed_band_lst);
  }
  ::CORBA::Long CO_GetConfig_IRSpeedPicCode(::itransport::IRSpeedPicCodeListSeq_out _ir_speed_pic_lst) {
  return _ptr->CO_GetConfig_IRSpeedPicCode(_ir_speed_pic_lst);
  }
  ::CORBA::Long CO_Get_IRSpeed(::CORBA::Long _ir_id,
                               ::itransport::IRSpeed_out _ir_speed) {
  return _ptr->CO_Get_IRSpeed(_ir_id, _ir_speed);
  }
  ::CORBA::Long CO_Get_AllIRSpeed(::itransport::IRSpeedSeq_out _all_ir_speed) {
  return _ptr->CO_Get_AllIRSpeed(_all_ir_speed);
  }
  PortableServer::POA_ptr _default_POA() {
    if ( !::CORBA::is_nil(_poa) ) {
      return _poa;
    } else {
      return PortableServer_ServantBase::_default_POA();
    }
  }

};

template <class T> class POA_itransport_oim_iw_corba_OIE_IW_Interface_tie : public ::POA_itransport::oim::iw::corba::OIE_IW_Interface {
  private:
   ::CORBA::Boolean _rel;
   PortableServer::POA_ptr _poa;
   T *_ptr;
   POA_itransport_oim_iw_corba_OIE_IW_Interface_tie(const POA_itransport_oim_iw_corba_OIE_IW_Interface_tie <T>&) {}
   void operator=(const POA_itransport_oim_iw_corba_OIE_IW_Interface_tie <T>&) {}

  public:
   POA_itransport_oim_iw_corba_OIE_IW_Interface_tie (T& t): _ptr(&t), _poa(NULL), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_iw_corba_OIE_IW_Interface_tie (T& t, PortableServer::POA_ptr poa): _ptr(&t), 
   _poa(PortableServer_POA::_duplicate(poa)), _rel((::CORBA::Boolean)0) {}

 POA_itransport_oim_iw_corba_OIE_IW_Interface_tie (T *p, ::CORBA::Boolean release= 1) : _ptr(p), _poa(NULL), _rel(release) {}

 POA_itransport_oim_iw_corba_OIE_IW_Interface_tie (T *p, PortableServer::POA_ptr poa, ::CORBA::Boolean release =1)
   : _ptr(p), _poa(PortableServer_POA::_duplicate(poa)), _rel(release) {}

 virtual ~POA_itransport_oim_iw_corba_OIE_IW_Interface_tie() {
   ::CORBA::release(_poa);
     if (_rel) {
     delete _ptr;
       }
     }

 T* _tied_object() { return _ptr; }
   void _tied_object(T& t) {
   if (_rel) {
     delete _ptr;
       }
     _ptr = &t;
     _rel = 0;
     }
   void _tied_object(T *p, ::CORBA::Boolean release=1) {
      if (_rel) { 
        delete _ptr;
      }
      _ptr = p;
      _rel = release;
       }

 ::CORBA::Boolean _is_owner() { return _rel; }
   void _is_owner(::CORBA::Boolean b) { _rel = b; }

  ::CORBA::Long OC_EMAS_Reply_Command(const char* _command_id,
                                      ::CORBA::Long _replyCode) {
  return _ptr->OC_EMAS_Reply_Command(_command_id, _replyCode);
  }
  ::CORBA::Long OC_Reply_AP_Command(::CORBA::Long _els_id,
                                    ::CORBA::Long _ap_id,
                                    const char* _exec_id, const char* _cmd_id,
                                    ::CORBA::Long _replyCode) {
  return _ptr->OC_Reply_AP_Command(_els_id, _ap_id, _exec_id, _cmd_id, _replyCode);
  }
  ::CORBA::Long OC_Reply_IP_Command(::CORBA::Long _ir_id,
                                    ::CORBA::Long _ip_id,
                                    const char* _exec_id,
                                    ::CORBA::Long _cmd_id,
                                    ::CORBA::Long _replyCode) {
  return _ptr->OC_Reply_IP_Command(_ir_id, _ip_id, _exec_id, _cmd_id, _replyCode);
  }
  ::CORBA::Long OC_Reply_PP_Command(::CORBA::Long _pp_id,
                                    const char* _exec_id,
                                    ::CORBA::Long _cmd_id,
                                    ::CORBA::Long _replyCode) {
  return _ptr->OC_Reply_PP_Command(_pp_id, _exec_id, _cmd_id, _replyCode);
  }
  ::CORBA::Long OC_IP(::CORBA::LongLong _ir_id, ::CORBA::Long _ip_id,
                      const ::itransport::IPCmdList& _cmd_list,
                      ::CORBA::Long _glideRelatedIPFlag) {
  return _ptr->OC_IP(_ir_id, _ip_id, _cmd_list, _glideRelatedIPFlag);
  }
  ::CORBA::Long OC_AP(::CORBA::LongLong _ir_id, ::CORBA::Long _els_id1,
                      ::CORBA::Long _ap_id1,
                      const ::itransport::APCmdList& _cmd_list1,
                      ::CORBA::Long _els_id2, ::CORBA::Long _ap_id2,
                      const ::itransport::APCmdList& _cmd_list2) {
  return _ptr->OC_AP(_ir_id, _els_id1, _ap_id1, _cmd_list1, _els_id2, _ap_id2, 
                     _cmd_list2);
  }
  ::CORBA::Long OC_Duplicate_Alarm(const ::itransport::UMH_Dup_Alarm& _dup_alarm) {
  return _ptr->OC_Duplicate_Alarm(_dup_alarm);
  }
  ::CORBA::Boolean OC_Reload_Property_File() {
  return _ptr->OC_Reload_Property_File();
  }
  ::CORBA::Boolean OC_Get_Property_File(::itransport::OctetList_out _propertyFile) {
  return _ptr->OC_Get_Property_File(_propertyFile);
  }
  ::CORBA::Boolean OC_Property_File(const ::itransport::OctetList& _propertyFile) {
  return _ptr->OC_Property_File(_propertyFile);
  }
  ::CORBA::Boolean OC_Get_System_Info(::itransport::structSystemInfo_out _sysInfo) {
  return _ptr->OC_Get_System_Info(_sysInfo);
  }
  ::CORBA::Long OC_ReturnImageSnapshot(const char* _alertId,
                                       const ::itransport::byteSeq& _snapshotFile) {
  return _ptr->OC_ReturnImageSnapshot(_alertId, _snapshotFile);
  }
  ::CORBA::Long OC_Messenger_SendMessage(const char* _fromUser,
                                         const char* _message) {
  return _ptr->OC_Messenger_SendMessage(_fromUser, _message);
  }
  ::CORBA::Boolean OC_Reinit_Event_Channel() {
  return _ptr->OC_Reinit_Event_Channel();
  }
  PortableServer::POA_ptr _default_POA() {
    if ( !::CORBA::is_nil(_poa) ) {
      return _poa;
    } else {
      return PortableServer_ServantBase::_default_POA();
    }
  }

};

namespace POA_itransport {
}
namespace POA_itransport {
  namespace oim {
    namespace corba {
    }
    namespace oie {
      namespace corba {
      }
    }
    namespace iw {
      namespace corba {
      }
    }
  }
}
namespace _vis_std {
}

#include "vpost.h"
#endif  // __oi_iw_interface_idl___server
