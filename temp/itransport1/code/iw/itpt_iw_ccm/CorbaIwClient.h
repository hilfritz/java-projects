// CorbaIwClient.h: interface for the CCorbaIwClient class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CORBAIWCLIENT_H__07181F8C_94D7_427E_A8BD_427A24CE90B7__INCLUDED_)
#define AFX_CORBAIWCLIENT_H__07181F8C_94D7_427E_A8BD_427A24CE90B7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "vpre.h"
#include "corba.h"
#include "CosNaming_c.hh"
#include "IWErrorLog.h"

class CCorbaIwClient
{
	public:
		void Shutdown();

		BOOL Get_Eway_Ent_Ext_Desc(const char * user_id,
				itransport::Eway_Ent_Ext_Desc_Seq_out eway_ent_ext_desc_seq
				);

		/* Define functions */
		static int nRetry_Times; /* How many time to retry to connect to OIE*/
		BOOL ReleaseIR(const char * user_id, long ir_id);

		BOOL Login(CString UserID,
				CString IWID,
				unsigned short * zoneCheck,
				int zoneNo,
				CString profile,
				CString profile_desc,
				short training_flag);
		BOOL Logout(CString UserID, CString IWID);

		BOOL GetLabelData(itransport::IR_Label Type, ::CORBA::Any_var &LabelData);

		BOOL GetPicBuffer();

		CCorbaIwClient();
		virtual ~CCorbaIwClient();
		BOOL Start();


		///-----------Equipment Control --------------------------------
		//-------EMAS-----------------
		BOOL EMASRemoteControl(CString  User_ID, CString CmdID, CString
				EquipID, CString CtrlTypeCode, CString NewValue);
		BOOL EMASDefaultRemoteControl(CString User_ID, CString CmdID, CString
				EquipID, CString CtrlTypeCode);
		BOOL EMAS_Remote_Ctrl_Tagging(CString  User_ID, CString CmdID, CString
				EquipID, CString CtrlTypeCode, short NewValue, CString
				Comments);
		BOOL GetEquipStatus(CString EquipID, LPVOID pStatus, ::CORBA::Any_var
				&Cur_Status, itransport::Equip_AckStatus_Seq_var &ack_seq);
		BOOL GetEquipStatus(CString EquipID, LPVOID pStatus, ::CORBA::Any_var
				&Cur_Status, itransport::Equip_AckStatus_Seq_var &ack_seq, bool showMsgbox);
		BOOL EMAS_Strategy_Ctrl(CString User_ID, CString EquipID, CString
				CtrlTypeCode, CString NewValue);
		BOOL Get_EmasToggleDuration(CString equipmentType, ::CORBA::Short &duration, bool suppressErrDlg);
		BOOL Set_EmasToggleDuration(CString userId, CString equipmentType, short duration);

		//-------EMAS Full Graphic---
		BOOL EMASRemoteControl(CString  User_ID, CString Cmd_ID,
				itransport::RemoteControl_var& remoteCtrlData);

		//-------ST-----------------
		BOOL STRemoteControl(CString  User_ID, CString CmdID, CString EquipID,
				CString CtrlTypeCode, CString NewValue);
		BOOL STDefaultRemoteControl(CString User_ID, CString CmdID, CString
				EquipID, CString CtrlTypeCode);
		BOOL ST_Remote_Ctrl_Tagging(CString  User_ID, CString CmdID, CString
				EquipID, CString CtrlTypeCode, short NewValue, CString
				Comments);

		BOOL GetEquipStatus_ST(CString EquipID, LPVOID pStatus,
				::CORBA::Any_var &Cur_Status); // persistency

		//--------EA-----------------
		BOOL EARemoteControl(CString  User_ID, CString Cmd_ID,
				itransport::EARemoteCtrlData_var& remoteCtrlData);
		BOOL EA_Remote_Ctrl_Tagging(CString userId, CString equipId, short
				mode);
		BOOL GetEquipStatus_EA(CString EquipID, LPVOID pStatus,
				::CORBA::Any_var &Cur_Status,
				itransport::Equip_AckStatus_Seq_var &ack_seq); // persistency

		//--------PGS-----------------
		BOOL PGSRemoteControl(CString  User_ID, CString Cmd_ID,
				itransport::EARemoteCtrlData_var& remoteCtrlData);
		BOOL PGSDefaultRemoteControl(CString User_ID, CString CmdID, CString
				EquipID, CString CtrlTypeCode);
		BOOL PGs_Remote_Ctrl_Tagging(CString userId, CString equipId, short
				mode);
		BOOL GetEquipStatus_PGS(CString EquipID, LPVOID pStatus,
				::CORBA::Any_var &Cur_Status,
				itransport::Equip_AckStatus_Seq_var &ack_seq); // persistency


		///------------IR ---------------------------------------------
		int  CreateIR(CString UserId, itransport::Itpt_IR &pIR, bool bCreateIR,
				bool bCloseIR);
		int  SendJunctionIR(CString UserId, itransport::Itpt_IR_Seq_var &ir_seq, bool
				bCreateIR, bool bCloseIR);
		BOOL GetIR(const char * user_id, long IR_ID, itransport::Itpt_IR_out
				ir_list, unsigned char &bEditable);
		BOOL GetJunctionIR(const char * user_id, long IR_ID, itransport::Itpt_IR_Seq_out ir_list, unsigned char &bEditable);
		BOOL GetCurrentIRList(itransport::Itpt_IR_Seq_out ir_list);
		BOOL GetCurrentIRSpeedList(itransport::IRSpeedSeq_out ir_speed_list);
		BOOL GetCurrentIRSpeed(long ir_id,itransport::IRSpeed_out ir_speed);

		long IR_Finish(const char * user_id, long ir_id);
		BOOL GetCurrentIRUser(CString current_userid,
				int irID,
				::CORBA::String_var &old_userid,
				::CORBA::String_var &iwID);

		BOOL GetHistIRList(long start_date, long end_date,
				::itransport::Itpt_IR_Seq_out ir_list);
		BOOL GetHistIRListByPlatNum(CString sVehNumber, long start_date, long
				end_date, ::itransport::Itpt_IR_Seq_out ir_list);

		BOOL GetHistIR(CString sUserID, long lIRID, ::itransport::Itpt_IR_out ir);
		BOOL GetHistJunctionIR(CString sUserID, long lIRID, ::itransport::Itpt_IR_Seq_out ir);
		long IPRequest(const char * userid, long ir_id);

		///------------Technical Alarm --------------------------------
		BOOL GetCurrentTechAlarm(itransport::Tech_Alarm_Seq_out Alarm_Lst);
		BOOL AckTechAlarm(const char *userid, const char *alarmID);
		BOOL ClearTechAlarm(const char *userid, const char *alarmID);
		BOOL GetHisTechAlarm(CString AlarmSource, ::CORBA::LongLong startTime,
				::CORBA::LongLong endTime, itransport::Tech_Alarm_Seq_out
				Alarm_Lst);

		BOOL TechAlarm_False(const char *userid, const char *alarmID);

		BOOL GetConfig_GlideSite(itransport::GlideSiteStructSeq_out glide_site_list);

		///-----------ReadingView Alarm --------------------------------
		BOOL GetCurrentReadingAlarm(itransport::Reading_Alarm_Seq_out Alarm_Lst);
		BOOL GetHistReadingAlarm(CORBA::LongLong start_time, CORBA::LongLong
				end_time, itransport::Reading_Alarm_Seq_out Alarm_Lst);
		BOOL Reading_Alarm_Ack(const char *userid, const char *alarmID);
		BOOL ClearReadingAlarm(const char *userid, const char *alarmID);

		////----------Miscellaneous ------------------------------------------------
		BOOL ReloadOIEPropertyFile(const char * user_id);
		BOOL Switch_IFM(const char* user_id, short onoff);

		BOOL Cmd_Log(CString UserID, CString CmdType, CString CmdDetail);

		//	BOOL Ping_OIE(const char* iw_id) const;//, const char * userid);
		BOOL GetIWUSerInfo(::itransport:: ZoneIwUserInfoStructSeq_out _UserInfo);
		BOOL Force_User_Logout(CString superuser_id, CString user_id); // in case user cannot logout due to IW crash
		BOOL UpdateList_IrLabelData(CString UserID, itransport::IR_Label Type,
				::CORBA::Any &LabelData);


		// Configuration: IW User (IW to store the data to non-geo database)
		BOOL GetConfig_IWUser(::itransport::IWUserConfigStructSeq_var &iw_user_lst);
		BOOL GetConfig_IWFunc(::itransport::IWFuncConfigStructSeq_var &iw_func_lst);
		BOOL GetConfig_IWUserProfile(::itransport::IWUserProfileConfigStructSeq_var &profile_lst);
		BOOL Add_IWUser(CString userid, ::itransport::IWUserConfigStruct_var
				&iw_user_info);
		BOOL Modify_IWUser(CString userid, ::itransport::IWUserConfigStruct_var
				&iw_user_info);
		BOOL Delete_IWUser(CString userid, CString iw_user_id);
		BOOL Add_IWUserProfile(CString userid,
				::itransport::IWUserProfileConfigStruct_var &profile_info);
		BOOL Modify_IWUserProfile(CString userid,
				::itransport::IWUserProfileConfigStruct_var &profile_info);
		BOOL Delete_IWUserProfile(CString userid, CString profile_id);
		BOOL GetIWPwdPolicy(::CORBA::Long_out lExpiry_period, ::CORBA::Long_out
				lGrace_period, ::CORBA::Long_out lRetry_count);
		BOOL WriteIWPwdPolicy(CString userid, ::CORBA::Long_out lExpiry_period,
				::CORBA::Long_out lGrace_period, ::CORBA::Long_out
				lRetry_count);

		// Configuration: TTD Threshold (IW to store the data to non-geo database)
		BOOL GetConfig_TTDThreshold(::itransport::TTDThresholdStructSeq_var &seqvar);
		BOOL Get_TTDThreshold(CString eqt_id, ::itransport::TTDThresholdStruct_var &var);
		BOOL Modify_TTDThreshold(CString userid, CString eqt_id,
				::itransport::TTDThresholdStruct_var &var);
		BOOL GetFactor_TTDThreshold(::CORBA::Float_out _max_factor,
				::CORBA::Float_out _min_factor); //added ver 6.29 by H.B.

		// Configuration: Pictogram (IW to store the data to non-geo database)
		BOOL GetConfig_PicCode(::itransport::PicCodeStructSeq_var &seqvar);
		BOOL Add_PicCode(CString userid, ::itransport::PicCodeStruct_var &var);
		BOOL Modify_PicCode(CString userid, ::itransport::PicCodeStruct_var &var);
		BOOL Delete_PicCode(CString userid, short code_id);


		// Configuration: Pictogram new fucntion
		BOOL GetConfig_ITSPicCode(CString its_id, CString pic_code,
				::itransport::ITSPicCodeStructSeq_var &seqvar);
		BOOL GetConfig_IRSpeedPicCode(::itransport::IRSpeedPicCodeListSeq_var &seqvar);
		BOOL GetConfig_IRSpeedBand(::itransport::IRSpeedBandListSeq_var &seqvar);
		BOOL Add_ITSPicCode(CString userid, ::itransport::ITSPicCodeStruct_var &var);
		BOOL Modify_ITSPicCode(CString userid, ::itransport::ITSPicCodeStruct_var &var);
		BOOL Delete_ITSPicCode(CString userid, ::itransport::ITSPicCodeStruct_var &var);

		BOOL Get_FCTRBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst);
		BOOL Get_WSVRBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst);     //WangDa added for WVT version
		BOOL Get_SGTRBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst);     //Zhenbiao added for SGT version
		BOOL Get_RBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst);

		// Configuration: VMS Default Messages
		BOOL Get_VMSDefMsg(CString eqt_id, ::CORBA::String_var &def_msg);	//tested
		BOOL Get_VMSDefMsg_By_Eway(CString vms_type, short eway_code,
				::itransport::StringList_var &eqt_id_lst,
				::itransport::StringList_var &def_msg_lst);
		BOOL Modify_VMSDefMsg(CString userid, CString eqt_id, CString def_msg);

		// Configuration: VMS Message Library
		BOOL GetEway_Config_VMS_Lib(CString sUserID,
				::itransport::Eway_Config_VMS_Lib_Seq_var &seqvar);
		BOOL GetEac_Config_VMS_Lib(CString sUserID,
				::itransport::Eac_Config_VMS_Lib_Seq_var &seqvar);
		BOOL GetPgs_Config_VMS_Lib(CString sUserID,
				::itransport::Pgs_Config_VMS_Lib_Seq_var &seqvar);
		BOOL GetConfig_Eway(::itransport::EWayConfigStructSeq_var &seqvar);

		BOOL GetConfig_VmsMsgCate(::itransport::VMSMsgCateStructSeq_var &seqvar);

		BOOL GetConfig_EwayVmsCate(short eway_code,
				::itransport::VMSLibGeneralStructSeq_var &seqvar);

		BOOL Add_VMSCategory(CString sCurrentUserID, CString sCategory_Name,
				::CORBA::Long_out cate_lbl);
		BOOL Delete_VMSCategory(CString sCurrentUserID, long lCatagory_Label);
		BOOL Rename_VMSCategory(CString userid, long cate_lbl, CString cate_name);

		BOOL Get_TIDLibrary(short eway_code, long cate,
				::itransport::T_TID_Seq_var &seqvar);
		BOOL Get_TMDLibrary(short eway_code, long cate,
				::itransport::T_TMD_Seq_var &seqvar);
		BOOL Get_TEDLibrary(short eway_code, long cate,
				::itransport::T_TED_Seq_var &seqvar);
		BOOL Get_TTDLibrary(short eway_code, long cate,
				::itransport::T_TTD_Seq_var &seqvar);


		BOOL Get_AVMSLibrary(short eway_code, long cate,
				::itransport::T_ST_VMS_Seq_var &seqvar);
		BOOL Get_STTMDLibrary(short eway_code, long cate,
				::itransport::T_ST_VMS_Seq_var &seqvar);
		BOOL Get_EVMSLibrary(short eway_code, long cate,     //WangDa added for WVT version
			::itransport::T_ST_VMS_Seq_var &seqvar);
//		BOOL Get_TSDLibrary(short eway_code, long cate,     //WangDa added for WVT version
//			::itransport::T_ST_VMS_Seq_var &seqvar);
		BOOL Get_TIPLibrary(short eway_code, long cate,
				::itransport::T_TIP_Seq_var &seqvar);
		BOOL Get_TEPLibrary(short eway_code, long cate,
				::itransport::T_TEP_Seq_var &seqvar);
		BOOL Get_TTPLibrary(short eway_code, long cate,
				::itransport::T_TTP_Seq_var &seqvar);

		BOOL Get_RVMSLibrary(short eway_code, long cate,
				::itransport::T_RVMS_Seq_var &seqvar);
		BOOL Get_CVMSLibrary(short eway_code, long cate,
				::itransport::T_CVMS_Seq_var &seqvar);
		BOOL Get_VMS1Library(short eway_code, long cate,
				::itransport::T_VMS1_Seq_var &seqvar);
		BOOL Get_VMS2Library(short eway_code, long cate,
				::itransport::T_VMS2_Seq_var &seqvar);

		BOOL Get_ST_Default_AVMS_Color(::CORBA::String_var &colorStr);
		BOOL Get_ST_Default_EVMS_Color(::CORBA::String_var &colorStr);

		BOOL UpdateList_TIDLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TID_Seq_var &seqvar);
		BOOL UpdateList_TMDLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TMD_Seq_var &seqvar);
		BOOL UpdateList_TEDLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TED_Seq_var &seqvar);
		BOOL UpdateList_TTDLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TTD_Seq_var &seqvar);

		BOOL UpdateList_AVMSLibrary(CString userid, short eway_code, long cate,
				::itransport::T_ST_VMS_Seq_var &seqvar);
		BOOL UpdateList_STTMDLibrary(CString userid, short eway_code, long cate,
				::itransport::T_ST_VMS_Seq_var &seqvar);
		BOOL UpdateList_EVMSLibrary(CString userid, short eway_code, long cate,                 //WangDa added for WVT version
				::itransport::T_ST_VMS_Seq_var &seqvar);
//		BOOL UpdateList_TSDLibrary(CString userid, short eway_code, long cate,                 //WangDa added for WVT version
//				::itransport::T_ST_VMS_Seq_var &seqvar);
		BOOL UpdateList_TIPLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TIP_Seq_var &seqvar);
		BOOL UpdateList_TEPLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TEP_Seq_var &seqvar);
		BOOL UpdateList_TTPLibrary(CString userid, short eway_code, long cate,
				::itransport::T_TTP_Seq_var &seqvar);

		BOOL UpdateList_RVMSLibrary(CString userid, short eway_code, long cate,
				::itransport::T_RVMS_Seq_var &seqvar);
		BOOL UpdateList_CVMSLibrary(CString userid, short eway_code, long cate,
				::itransport::T_CVMS_Seq_var &seqvar);
		BOOL UpdateList_VMS1Library(CString userid, short eway_code, long cate,
				::itransport::T_VMS1_Seq_var &seqvar);
		BOOL UpdateList_VMS2Library(CString userid, short eway_code, long cate,
				::itransport::T_VMS2_Seq_var &seqvar);

		BOOL Import_VMSLibrary(CString userid, const ::itransport::StringSeq& msg_lst);
		BOOL Export_VMSLibrary(CString userid, ::itransport::StringSeq_var &msg_lst);

		// Configuration: Map (IW to store the non-geo data to non-geo database)
		BOOL GetConfig_EmasEquipMapping(::itransport::EmasEqtLinkMappingStructSeq_var &seqvar);
		BOOL GetConfig_Zone(::itransport::ZoneStructSeq_var &seqvar);
		BOOL GetConfig_ZoneCoverage(::itransport::ZoneCoverageSeq_var &seqvar);
		BOOL GetConfig_GlideRegion(::itransport::RegionStructSeq_var &seqvar);
		BOOL GetConfig_SaDetMapping(::itransport::GlideSaDetMappingStructSeq_var &seqvar);
		BOOL GetConfig_FireAreaPlanMapping(::itransport::FireAreaPlanMappingSeq_var &seqvar);

		// Configuration: PTZ Camera Locking
		BOOL GetConfig_PTZLockStatus(::itransport::StringSeq_var &seqvar);
		BOOL Set_PTZLockStatus(CString userid, CString eqt_id, short
				lock_stat); //1- lock, 0-unlock

		//Configuration: EMAS Avalanche Filter
		BOOL EMAS_Avalanche_Filter(CString User_Id,
				CString Command_Id,
				::itransport::AvalanchFilterStruct _arg_filter);
		BOOL Get_AvalancheFilter(::itransport::AvalanchFilterStruct& _arg_filter);


		// Equipment & Site Status
		BOOL Get_EqtListITS(CString EqtType, CString its_id,
				::itransport::EMASEqtInfoStructSeq_var &seqvar);
		BOOL Get_EqtListEA(CString equipType,
				::itransport::EAEqtInfoStructSeq_var &seqvar);
		BOOL Get_EqtListPGS(CString equipType,
				::itransport::PGSEqtInfoStructSeq_var &seqvar);
		BOOL Get_EqtListItpt(CString equipType,
				::itransport::ItptEqtInfoStructSeq_var &seqvar);

	//	BOOL Get_EqtList(CString EqtID, ::itransport::EMASEqtInfoStructSeq_var
	//			&seqvar);


		BOOL Get_TaggedEqtList(::itransport::EMASEqtInfoStructSeq_var &seqvar);
		BOOL Get_Hist_EquipmentStatus(CString sUserID,
				::CORBA::LongLong StartDate,
				::CORBA::LongLong EndDate,
				::itransport::His_Equip_Status_Seq_out Equip_Status_List);
		//BOOL Get_EqtTaggingStatus(CString EqtID, ::CORBA::Short_out tagging_status);
		BOOL Get_VideoMonitorList(::itransport::VideoMonitorInfoStructSeq_var
				&eqt_lst);
		BOOL Get_JEYECameraList(::itransport::JEyeCamInfoStructSeq_var
				&eqt_lst);


		BOOL Get_KPECameraList(::itransport::KPECamInfoStructSeq_var &eqt_lst);



		BOOL Get_JEyeEquipmentList(const char*
				user_id, ::itransport::JEyeEquipment_Seq_var &eqt_lst);
//		BOOL Get_STEquipmentList(const char*
//				user_id, ::itransport::STEquipment_Seq_var &eqt_lst);


		// Traffic Alert
		BOOL GetCurrentTrafficAlerts(itransport::Traffic_Alert_Seq_out _alert_lst);
		BOOL TrafficAlert_Ack(CString user_id, CString alert_id, char cAckType);
		BOOL GetHistTrafficAlerts(CString AlertSource, ::CORBA::LongLong
				StartDate, ::CORBA::LongLong EndDate,
				::itransport::Traffic_Alert_Seq_out Alert_Lst);
		long ViewTrafficAlert(CString userID, CString alertID, CString monitorID);
		long GetAlertSnapshot(CString userID, CString alertId);
		long GetEmasAlertSnapshot(CString userID, CString alertId, ::itransport::byteSeq_out snapshotFile);

		// Added by Leong HC for Glide Control - 01 Sep 2003 - Begin
		int GetRegionDetails(::itransport::RegionStructSeq_out Reg_list);
		int GetSiteInventory(::CORBA::Long SiteID, ::CORBA::String_var &TelLineNum);
		int GetConfigCyclePlan(const char* RegionID, ::CORBA::UShort SSID,
				::itransport::CyclePlanStructSeq_out CycPlan_List);
		int GetConfigSplitPlan(::CORBA::UShort SiteID,
				::itransport::SiteSplitPlanStruct_out SpPlan_List);
		int GetConfigOffsetPlan(::CORBA::UShort SiteID,
				::itransport::SiteOffsetPlanStructSeq_out OffPlan_List);
		int GetConfigLinkPlan(const char* RegionID, ::CORBA::UShort SSID,
				::itransport::LinkPlanStructSeq_out LinkPlan_List);
		int GetASPChangeLimit(::CORBA::Short &Limit);
		int GetLockTimeDuration(::CORBA::Short &Duration); // Leong HC 08/10
		int	GetSitePhaseTime(::CORBA::Long SiteID, ::itransport::StringList_out
				PhaseID_List, ::itransport::LongList_out PhaseTime_List);
		int SetGlidePlan(CString PlanType, CString UserID, ::CORBA::Long
				SiteID, ::CORBA::UShort LockTime, ::CORBA::UShort PlanID,
				::CORBA::UShort Offset);
		int SetActiveSplitPlan(CString UserID, ::CORBA::Long SiteID,
				::CORBA::UShort LockTime, ::CORBA::Char PhaseID, ::CORBA::Short
				SplitChange, ::CORBA::UShort ChangeType);
		int ClearGlidePlan(CString PlanType, CString UserID, ::CORBA::Long SiteID);
		// Added by Leong HC for Glide Control - 01 Sep 2003 - End

		// Added by Leong HC for Predefined Plan Control - 13 Sep 2003 - Begin
		/*ver 6.36 new pp zone*/
		int GetPrdPlanList(::CORBA::Short PPType, ::CORBA::Short PPZone,
				::CORBA::Short FireMode, ::CORBA::Short ActivateFlag,
				::itransport::PrdPlanHeaderStructSeq_out PP_List);
		int GetFireAreaList(::itransport::StringList_out FireArea_List);
		int GetPrdPlan(::CORBA::Long PP_ID, ::itransport::PrdPlanStruct_out PP_CmdList);
		int GetJetFanList(::itransport::EMJetFanListSeq_out JETFAN_List);
		int GetSchPrdPlan(::CORBA::Long PP_ID,
				::itransport::SchedulePrdPlanStructSeq_out PP_SchList);
		int Activate_PrdPlan(const char* UserID,
				::itransport::PrdPlanHeaderStruct PP_ActivatePlan, const char*
				ExecID, long fireAreaID);

		int Release_PrdPlan(const char* UserID,
				::itransport::PrdPlanHeaderStruct PP_ReleasePlan, const char*
				ExecID);

		//int	Add_PrdPlan(const char* UserID, ::itransport::PrdPlanStruct& PP_NewPlan, ::CORBA::Long &PP_ID);
		//version  6.26
		int	Add_PrdPlan(const char* UserID, ::itransport::PrdPlanStruct&
				PP_NewPlan, ::CORBA::Long &PP_ID, ::CORBA::Long &External_ID);

		int Modify_PrdPlan(const char* UserID, ::itransport::PrdPlanStruct& PP_NewPlan);
		int Delete_PrdPlan(const char* UserID, ::CORBA::Long PP_ID);
		int AddSchedulePrdPlan(const char* UserID,
				::itransport::SchedulePrdPlanStruct& PP_NewSch, ::CORBA::Long
				&Sch_ID);
		int ModifySchedulePrdPlan(const char* UserID,
				::itransport::SchedulePrdPlanStruct& PP_NewSch);
		int DeleteSchedulePrdPlan(const char* UserID, ::CORBA::Long Sch_ID);
		int GetFirePlans(::CORBA::Short FireZone, ::CORBA::Short ActivateFlag,
				::itransport::PrdPlanStructSeq_out FP_List); // Leong HC 08/10

		int GetFirePlans_ST(::CORBA::Short FireZone, ::CORBA::Short
				ActivateFlag, ::itransport::PrdPlanStructSeq_out FP_List);

		// Add by kokwee
		// Configuration: FAX Template
		BOOL	Get_FaxTempl(CString TemplateType,
				::itransport::FaxIrItemStructSeq_out FaxIRList);
		BOOL	Update_FaxTempl(CString UserID, CString TemplateType,
				::itransport::FaxIrItemStructSeq &FaxIRList);

		// Add by kokwee
		// Configuration: Address book
		BOOL GetConfig_Recipients(::itransport::RecipientStructSeq_out RecpList);
		BOOL GetConfig_RecipientGroups(::itransport::RecipientGroupStructSeq_out GroupList);
		BOOL GetConfig_RGMappings(::itransport::RGMappingStructSeq_out RecGrpMapList);
		BOOL Add_Recipient(CString UserID, ::itransport::RecipientStruct &Recp);
		BOOL Modify_Recipient(CString UserID, ::itransport::RecipientStruct &Recp);
		BOOL Delete_Recipient(CString UserID, CString RecpName);
		BOOL Add_RecipientGroup(CString UserID, ::itransport::RecipientGroupStruct &Group);
		BOOL Delete_RecipientGroup(CString UserID, CString GroupID);
		BOOL UpdateList_RGMapping(CString UserID,
				::itransport::RGMappingStructSeq &RecGrpMapList);

		BOOL View_Cmd_Log(long StartDate, long EndDate, CString UserID, CString
				Type, ::itransport::HistCmdLogForViewingSeq_out CmdLog);

		BOOL UpdateEventCount(CString iwid, long num);
		BOOL InformLogInIssue(CString iwid);

	public:
		BOOL GetSystemStatus(CString sIW_ID, itransport::System_Status_out);
		//----------------------------------------------------------------------------------------------
		//	UMH function
		BOOL GetDuplicate_Alarms(CString sUserID,
				itransport::UMH_Dup_Alarm_List_out _val);

		long ConfirmDuplicate_Alarm(const char *user_id,
				long unique_id,
				bool confirm
				);

		long UMH_WorkOrderChildren(const char *user_id,
				const char *wo_id,
				itransport::UMH_ITPT_WO_List_out _val
				);


		long UMH_AnyWorkOrder(const char *user_id,
				const char *wo_id,
				itransport::UMH_ITPT_WO_out wk_order
				);

		//	bool GetUMHStatus(const char *user_id);
		long Get_GLIDE_Tech_Alarm_Desc(const char *iw_id,
				itransport::GLIDE_Tech_Alarm_Desc_Seq_out _val
				);

		long UMH_CallinAlarm_New_EMAS(const char *user_id,
				itransport::Tech_Alarm_EMAS_var _alarm,
				//itransport::ITPT_UMH_ITSAlarmOpen _alarm,
				bool bSend);//bSend true, really send
		//bSend false, save the Alarm

		long UMH_CallinAlarm_New_EA(const char *user_id,
				itransport::Tech_Alarm_EA_var _alarm,
				//itransport::ITPT_UMH_ITSAlarmOpen _alarm,
				bool bSend);//bSend true, really send
		//bSend false, save the Alarm
		
		long UMH_CallinAlarm_New_Itpt(const char *user_id,
				itransport::Tech_Alarm_Itpt_var _alarm,
				bool bSend);//bSend true, really send

		long UMH_CallinAlarm_New_GLIDE(const char *user_id,
				//	  itransport::ITPT_UMH_ITSAlarmOpen _alarm,
				itransport::Tech_Alarm_GLIDE_var _alarm,
				bool bSend);//bSend true, really send
		//bSend false, save the Alarm


		long UMH_CallinAlarm_New_JEYE(const char *user_id,
				itransport::Tech_Alarm_JEYE_var _alarm,
				bool bSend);//bSend true, really send
		//bSend false, save the Alarm

		long UMH_SendJEYEAlarm(const char
				*user_id, itransport::Tech_Alarm_JEYE_var _val);

		BOOL GetLinkSendStatus(const char *user_id,
				itransport::Interface_Status_Seq_out _val);
		BOOL ConfigLinkSendStatus(const char *user_id,
				itransport::Interface_Status_var _val);

		BOOL CO_IR_ClearFirePlan(const char *user_id);

		long UMH_CallinAlarm_New_ST(const char *user_id,
				itransport::Tech_Alarm_ST_var _alarm,
				bool bSend);//bSend true, really send

		long UMH_SendSTAlarm(const char *user_id, itransport::Tech_Alarm_ST_var _val);

		//bSend false, save the Alarm
		long UMH_SendFireReadingAlarm(const char
				*user_id, itransport::Reading_Alarm_Fire_var _val);
		long UMH_SendPMCSReadingAlarm(const char
				*user_id, itransport::Reading_Alarm_PMCS_var  _val);
		long UMH_SendSTReadingAlarm(const char
				*user_id, itransport::Reading_Alarm_ST_var  _val);
		long UMH_SendTTDThresholdAlarm(const char
				*user_id, itransport::Tech_Alarm_TTDThreshold_var  _val);


		long UMH_CallinAlarm_Update_PMCS(const char *user_id,
				itransport::Reading_Alarm_PMCS_var _alarm,
				bool bSend);
		long UMH_CallinAlarm_Update_Fire(const char *user_id,
				itransport::Reading_Alarm_Fire_var _alarm,
				bool bSend);

		long UMH_CallinAlarm_Update_ST(const char *user_id,
				itransport::Reading_Alarm_ST_var _alarm,
				bool bSend);

		long UMH_CallinAlarm_Update_TTD_THRESHOLD(const char *user_id,
				itransport::Tech_Alarm_TTDThreshold_var _alarm,
				bool bSend);



		long UMH_Get_FailureClass(const char
				*user_id, itransport::UMH_FailureClass_Seq_out _val);
		long UMH_Get_SignalInv(const char
				*user_id, itransport::UMH_SignalInv_Seq_out _val);
		long UMH_Get_ProblemCode(const char
				*user_id, itransport::UMH_ProblemCode_Seq_out _val);

		long UMH_WO_Priority(const char
				*iw_id, itransport::UMH_WO_Priority_Seq_out _val);
		long UMH_WO_Hierarchy(const char
				*iw_id, itransport::UMH_WO_Hierarchy_Seq_out _val);

		long UMH_Get_LaborCode(const char
				*user_id, itransport::UMH_LaborCode_Seq_out _val);
		long UMH_Get_Contractor(const char
				*user_id, itransport::UMH_Contractor_Seq_out _val);
		long UMH_Get_WO_Status(const char
				*user_id, itransport::UMH_WO_Status_Seq_out _val);
		long UMH_HistWorkOrder(const char *user_id, long start_date, long
				end_date, itransport::UMH_ITPT_WO_List_out _val);
		long UMH_CancelSending(const char *user_id, const char * alarm_id);
		long UMH_SendOPEAlarm(const char
				*user_id, itransport::ITPT_UMH_ITSAlarmOpen_var _val);
		long UMH_SendGLIDEAlarm(const char
				*user_id, itransport::Tech_Alarm_GLIDE_var
				_val);//, itransport::ITPT_UMH_ITSAlarmOpen_var _val);
		long UMH_SendEMASAlarm(const char
				*user_id, itransport::Tech_Alarm_EMAS_var
				_val);//itransport::ITPT_UMH_ITSAlarmOpen_var _val);
		long UMH_SendEAAlarm(const char
				*user_id, itransport::Tech_Alarm_EA_var
				_val);//itransport::ITPT_UMH_ITSAlarmOpen_var _val);
		//long UMH_SendItptAlarm(const char
				//*user_id, itransport::Tech_Alarm_Itpt_var
				//_val);
		long UMH_72HourWorkOrder(const char
				*user_id, itransport::UMH_ITPT_WO_List_out _val);
		long UMH_CurrentWorkOrder(const char *user_id,
				itransport::UMH_ITPT_WO_List_out _val);
		long UMH_CurrentOPEStatus(const char * user_id,
				itransport::OPE_Status_List_out _val);

		long EA_CurrentOPEStatus(const char *user_id,
				itransport::EAEqt_Status_Seq_out _val);

		long KPE_CO_GetKPEEqtStatus(itransport::KPEEqtStatusSeq_out _val);

		/*ver 6.37 - RT Monitoring */
		long GetEMASNoRTStatus(itransport::EMAS_NoRT_StructSeq_out _val);
		BOOL EMASNoRTAck(CString eqt_id, CString attrCode);
		///////////////////////////////////////////////////////////////////

		BOOL GetLandmark(const char * user_id, itransport::Itpt_IR_var ir,
				itransport::StringList_out landmark_list);
		BOOL GetHistIPList(const char *user_id, long ir_id,
				itransport::IP_Struct_List_out ip_lst);
		void NotifyOIE(CString iw_id, CString msg);
		BOOL IP_Manual(const char * user_id,
				long ir_id,
				bool bStopIP
				);

		BOOL Get_IPCmdList(const char * user_id,
				long ir_id,
				long ip_id,
				itransport::IPCmdList_var& cmd_list);

		BOOL IPCmdStatusRefresh(const char * user_id,
				long ir_id,
				long ip_id,
				itransport::IPCmdList_var& cmd_list);


		BOOL APCmdStatusRefresh(const char * user_id,
				long ir_id,
				long ap_id1,
				itransport::APCmdList_var& cmd_list1,
				long ap_id2,
				itransport::APCmdList_var& cmd_list2
				);

		BOOL Get_APCmdList(const char * user_id,
				long ir_id,
				long ap_id1,
				itransport::APCmdList_var& cmd_list1,
				long ap_id2,
				itransport::APCmdList_var& cmd_list2
				);



		BOOL IP_Activate(const char * user_id,
				long ir_id,
				long ip_id,
				const char * exec_id,
				const itransport::IPCmdList& cmd_list
				);

		BOOL AP_Activate(const char * user_id,
				long ir_id,
				const char * exec_id,
				long ap_id1,
				const itransport::APCmdList& cmd_list1,
				long ap_id2,
				const itransport::APCmdList &cmd_list2);

		BOOL GetIPList(const char * user_id, long ir_id,
				itransport::IP_Struct_List_out ip_lst);

		BOOL GetAPList(const char *user_id, long ir_id,
				itransport::AP_Struct_List_out ap_lst1,
				itransport::AP_Struct_List_out ap_lst2
				);

		long Get_AID_Status(const char *user_id, bool eway_flag);
		BOOL Need_AID(const char *user_id, bool bStart);

		//return value: 0, success; 1, status equal; 2, cannot change; 3, IFM down
		//ewayFlag: true, expressway; false, arterial road
		//status: true, on; false, off

		BOOL Set_AID(const char * user_id, bool eway_flag, bool bStatus);

		BOOL StartT3(const char * user_id, bool bStart);
		//	bool GetGLIDEStatus(const char *user_id);
		long Get_SitePlanStatus(long site_id, itransport::SitePlan_Status_var&
				site_plan_status);

		//	bool GetEMASStatus(const char * user_id);
		bool GetDEMStatus(const char *user_id);
		//	bool GetFireProgressStatus(const char *user_id, long &zone_id);

		long ViewIR(const char * user_id, long IR_ID, const char *monitor_ID);
		long GenerateFaxNo(const char * user_id);
		BOOL UpdateHistIR(const char *user_id, itransport::Itpt_IR &pIR);
		BOOL UpdateHistJunctionIR(const char *user_id, itransport::Itpt_IR_Seq_var &ir_seq);
		long GetIRIDbyElsID(const char * user_id, long els_id);
		long GetIRIDbyKPEIRID(const char * user_id, long kpeir_id);
		long GetIRIDbyEAIRID(const char * user_id, long kpeir_id);

		itransport::oim::oie::corba::IW_OIE_Interface_var corbaClient;

		BOOL GetEMASTunnelVMSEqtList(::itransport::StringSeq_var &seqvar);
		long IR_RemoveFromWeb(const char * user_id, long ir_id);
		long IR_Delete(const char * user_id, long ir_id);

		/*ver 6.31 - Glide PP : a new Glide Predefined Plan - Action list*/
		BOOL Get_Glide_Action_List(CString userid, CString strRegName,
				::itransport::StringSeq_var &seqvar);
		/*ver 6.31 - Glide PP : a new Glide Predefined Plan - commnad list*/
		BOOL Get_Glide_Command_List(CString userid, CString strActionID,
				::itransport::StringSeq_var &seqvar);

		/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		BOOL Get_Caller_Origin(CString userid, ::itransport::StringSeq_var &seqvar);
		BOOL GetCorridorID(const char * road_name, ::CORBA::Float km_mark, ::CORBA::Short direction, ::CORBA::Long_out eac_id);

		bool GetCurrentOnlineUserList(::itransport::StringSeq_var& seqvar);
		bool SendMessage(const char* userId, const ::itransport::StringSeq& userList, const char* message);
		bool GetMessengerLog(const char* userId, ::CORBA::LongLong startTime, ::CORBA::LongLong endTime, ::itransport::MessengerLogItemSeq_var& seqvar);

		bool GetVmsTemplateConfig(::itransport::VmsTemplateSeq_var& seqvar);
		//WangDa added to restart visinotify in IW
		bool CCorbaIwClient::RestartVisinotify(const char* userid);

	private:
		void CanViewDuplicateAlarm(CString UserID);
		CORBA::ORB_var orb;
		CosNaming::NamingContext_var rootContext;

		CIWErrorLog log;
};

#endif // !defined(AFX_CORBAIWCLIENT_H__07181F8C_94D7_427E_A8BD_427A24CE90B7__INCLUDED_)
