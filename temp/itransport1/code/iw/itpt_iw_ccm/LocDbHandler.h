// LocDbHandler.h: interface for the CLocDbHandler class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_LOCDBHANDLER_H__47B27CF6_DE6F_4273_9EA7_7FB8A5F344CC__INCLUDED_)
#define AFX_LOCDBHANDLER_H__47B27CF6_DE6F_4273_9EA7_7FB8A5F344CC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "afxdb.h"

#include "LocDbRsIWUser.h"
#include "LocDbRsIWFunc.h"
#include "LocDbRsIWProfile.h"
#include "LocDbRsIWProfileFuncMap.h"
#include "LocDbRsPictogram.h"
#include "LocDbRsVmsCate.h"
#include "LocDbRsEmasEptMap.h"
#include "LocDbRsEwayCfg.h"
#include "LocDbRsPtzCameraLock.h"
#include "LocDbRsZone.h"
#include "LocDbRsZoneCoverage.h"
#include "LocDbRsRecipient.h"
#include "LocDbRsRecipientGrp.h"
#include "LocDbRsRecipientGrpMap.h"
#include "LocDbRsRegion.h"
#include "LocDbRsSasiDetMap.h"
#include "LocDbRsFireareaPlanCfg.h"
#include "LocDbRsFaxTempl.h"

#include "LocDbRsIRAccType.h"
#include "LocDbRsIRBreakdownType.h"
#include "LocDbRsIRDangerType.h"
#include "LocDbRsIRLocType.h"
#include "LocDbRsIRObstacleType.h"
#include "LocDbRsIRPartnerType.h"
#include "LocDbRsIRRoadworkType.h"
#include "LocDbRsIRTowingType.h"
#include "LocDbRsIRType.h"

#include "LocDbRsIRDir.h"
#include "LocDbRsIREntrance.h"
#include "LocDbRsIRExit.h"
#include "LocDbRsIRIfmApStatus.h"
#include "LocDbRsIRLaneBlockage.h"
#include "LocDbRsIRLocCode.h"
#include "LocDbRsIROpinion.h"
#include "LocDbRsIRRoadState.h"
#include "LocDbRsIRSource.h"
#include "LocDbRsIRTpClearance.h"
#include "LocDbRsIRTrafficState.h"
#include "LocDbRsIRVehCat.h"
#include "LocDbRsIRVeriState.h"
#include "LocDbRsIRVisibility.h"
#include "LocDbRsIRWeatherDetail.h"
#include "LocDbRsIRWeatherEvent.h"

#include "IRHandling.h"

class CLocDbHandler  
{
public:
	CLocDbHandler();
	virtual ~CLocDbHandler();

	CDatabase m_db;

	BOOL Db_Add_IWUser(CGlobeVar::ST_IWUserConfig stIWUserConfig);
	BOOL Db_Modify_IWUser(CGlobeVar::ST_IWUserConfig stIWUserConfig);
	BOOL Db_Delete_IWUser(CString sUserID);
	BOOL Db_Add_IWUserProfile(CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig);
	BOOL Db_Modify_IWUserProfile(CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig);
	BOOL Db_Delete_IWUserProfile(CString sProfileID);
	BOOL Db_Add_IWFunc(CGlobeVar::ST_IWFuncConfig stIWFuncConfig);
	BOOL Db_Clr_IWUser_Table();
	BOOL Db_Clr_IWProfile_Table();
	BOOL Db_Clr_IWFunc_Table();
	BOOL Db_Clr_IWProfile_Func_Map_Table();
	BOOL Db_ReloadAllUserInfoTable();
	BOOL Db_Reload_All_IWUser();
	BOOL Db_Reload_All_IWFunc();
	BOOL Db_Reload_All_IWUserProfile();
	BOOL Db_Read_IWUser(CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> *aUserList);
	BOOL Db_Read_IWUserProfile(CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> *aProfileList);
	BOOL Db_Read_IWFunc(CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> *aFunctionList);
	
	BOOL Db_Add_Pictogram(CGlobeVar::ST_PICTOGRAM stPICTOGRAM); 
	BOOL Db_Modify_Pictogram(CGlobeVar::ST_PICTOGRAM stPICTOGRAM);
	BOOL Db_Delete_Pictogram(short rId);
	BOOL Db_ReloadPictogram_Table();

	BOOL Db_Reload_VMS_MSG_CATEGORY();

	BOOL Db_Reload_EMAS_EQUIP_MAPPING(CArray <CGlobeVar::ST_EmasEqtLinkMapping, CGlobeVar::ST_EmasEqtLinkMapping> *aList);
	BOOL Db_Reload_EWAY_CONFIG(CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> *aList);
	BOOL Db_Reload_REGION(CArray <CGlobeVar::ST_Region, CGlobeVar::ST_Region> *aList);

	BOOL Db_Reload_PTZ_CAMERA_LOCKING(CArray <CString, CString> *aList);

	BOOL Db_Reload_ZONE(CArray <CGlobeVar::ST_Zone, CGlobeVar::ST_Zone> *aList);	
	BOOL Db_Reload_ZONE_COVERAGE(CArray <CGlobeVar::ST_ZoneCoverage, CGlobeVar::ST_ZoneCoverage> *aList);

	BOOL Db_Reload_RECIPIENTS(CArray <CGlobeVar::ST_Recipient, CGlobeVar::ST_Recipient> *aList);
	BOOL Db_Reload_RECIPIENT_GROUPS(CArray <CGlobeVar::ST_RecipientGroup, CGlobeVar::ST_RecipientGroup> *aList);
	BOOL Db_Reload_RECIPIENT_GROUP_MAPPING(CArray <CGlobeVar::ST_RGMapping, CGlobeVar::ST_RGMapping> *aList);
	BOOL Db_Reload_SASI_DET_MAPPING(CArray <CGlobeVar::ST_GlideSaDetMapping, CGlobeVar::ST_GlideSaDetMapping> *aList);
	BOOL Db_Reload_FIREAREA_PLAN_CONFIG(CArray <CGlobeVar::ST_FireAreaPlanMapping, CGlobeVar::ST_FireAreaPlanMapping> *aList);

	BOOL Db_Reload_FAX_TEMPLATE(CArray <CGlobeVar::ST_FaxIrItem, CGlobeVar::ST_FaxIrItem> *aList);

	//IR 
	BOOL Db_Reload_IR_ACCIDENT_TYPE(CArray<CIRHandling::IrAccidentStruct, CIRHandling::IrAccidentStruct> *aList);
	BOOL Db_Reload_IR_BREAKDOWN_TYPE(CArray<CIRHandling::IrBrkdnTypeStruct, CIRHandling::IrBrkdnTypeStruct> *aList);
	BOOL Db_Reload_IR_DANGER_TYPE(CArray<CIRHandling::IrDangerTypeStruct, CIRHandling::IrDangerTypeStruct> *aList);
	BOOL Db_Reload_IR_LOC_TYPE(CArray<CIRHandling::IrLocTypeStruct, CIRHandling::IrLocTypeStruct> *aList);
	BOOL Db_Reload_IR_OBSTACLE_TYPE(CArray<CIRHandling::IrObstacleTypeStruct, CIRHandling::IrObstacleTypeStruct> *aList);
	BOOL Db_Reload_IR_PARTNER_TYPE(CArray<CIRHandling::IrPartnerTypeStruct, CIRHandling::IrPartnerTypeStruct> *aList);
	BOOL Db_Reload_IR_RDWK_TYPE(CArray<CIRHandling::IrRdwkTypeStruct, CIRHandling::IrRdwkTypeStruct> *aList);
	BOOL Db_Reload_IR_TOWING_TYPE(CArray<CIRHandling::IrTowingTypeStruct, CIRHandling::IrTowingTypeStruct> *aList);
	BOOL Db_Reload_IR_TYPE(CArray<CIRHandling::IrTypeStruct, CIRHandling::IrTypeStruct> *aList);
	
	BOOL Db_Reload_IR_DIR(CArray<CIRHandling::IrDirStruct, CIRHandling::IrDirStruct> *aList);
	BOOL Db_Reload_IR_ENTRANCE(CArray<CIRHandling::IrEntranceStruct, CIRHandling::IrEntranceStruct> *aList);
	BOOL Db_Reload_IR_EXIT(CArray<CIRHandling::IrExitStruct, CIRHandling::IrExitStruct> *aList);
	BOOL Db_Reload_IR_TEM_AP_STATUS(CArray<CIRHandling::IrTemApStatusStruct, CIRHandling::IrTemApStatusStruct> *aList);
	BOOL Db_Reload_IR_LANE_BLOCKAGE(CArray<CIRHandling::IrLaneBlkStruct, CIRHandling::IrLaneBlkStruct> *aList);
	BOOL Db_Reload_IR_LOC_CODE(CArray<CIRHandling::IrLocCodeStruct, CIRHandling::IrLocCodeStruct> *aList);
	BOOL Db_Reload_IR_OPINION(CArray<CIRHandling::IrOpinionStruct, CIRHandling::IrOpinionStruct> *aList);
	BOOL Db_Reload_IR_ROAD_STATE(CArray<CIRHandling::IrRoadStateStruct, CIRHandling::IrRoadStateStruct> *aList);
	BOOL Db_Reload_IR_SOURCE(CArray<CIRHandling::IrSourceStruct, CIRHandling::IrSourceStruct> *aList);
	BOOL Db_Reload_IR_TP_CLEARANCE(CArray<CIRHandling::IrTpClearanceStruct, CIRHandling::IrTpClearanceStruct> *aList);
	BOOL Db_Reload_IR_TRAFFIC_STATE(CArray<CIRHandling::IrTrafficStateStruct, CIRHandling::IrTrafficStateStruct> *aList);
	BOOL Db_Reload_IR_VEH_CAT(CArray<CIRHandling::IrVehCateStruct, CIRHandling::IrVehCateStruct> *aList);
	BOOL Db_Reload_IR_VERI_STATE(CArray<CIRHandling::IrVeriStateStruct, CIRHandling::IrVeriStateStruct> *aList);
	BOOL Db_Reload_IR_VISIBILITY(CArray<CIRHandling::IrVisibilityStruct, CIRHandling::IrVisibilityStruct> *aList);
	BOOL Db_Reload_IR_WEATHER_DETAIL(CArray<CIRHandling::IrWeatherDetailStruct, CIRHandling::IrWeatherDetailStruct> *aList);
	BOOL Db_Reload_IR_WEATHER_EVENT(CArray<CIRHandling::IrWeatherEventStruct, CIRHandling::IrWeatherEventStruct> *aList);	
};

#endif // !defined(AFX_LOCDBHANDLER_H__47B27CF6_DE6F_4273_9EA7_7FB8A5F344CC__INCLUDED_)
