// GlobeVar.h :
//
// ------------------------------------------------------------------------- //
// File: GlobeVar.h
//
// Objective: interface for the CGlobeVar class.
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : Yang xiaobo 01/10/2005
//
// Remarks	:
// ------------------------------------------------------------------------- //

#if !defined(AFX_GLOBEVAR_H__D0756058_3361_402C_9ED6_F21E056BF4D4__INCLUDED_)
#define AFX_GLOBEVAR_H__D0756058_3361_402C_9ED6_F21E056BF4D4__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "GisProtocol.h"
#include <vector>
#include "afxtempl.h"	//*YL*
#include "StringUtil.h"
#include "MappingBuffer.h"

#define	 PICTOGRAM_MAX_ITEM_EMAS  100
#define	 PICTOGRAM_MAX_ITEM_EE  2000
#define	 PICTOGRAM_MAX_ITEM_EA 1000
#define	 PICTOGRAM_MAX_ITEM_ST  189

#define	 TTD_MAX_ITEM	9
#define	 FUNCTION_LIST_MAX_ITEM	500

#define	 LOC_DB_CCM "DSN=TT_LocDB_CCM;UID=Admin;PWD=tt0103"
#define	 LOC_DB_GIS "DSN=TT_LocDB_GIS;UID=Admin;PWD=tt0103"
#define	 LOC_DB_CCM_NAME "ODBC;DSN=TT_LocDB_CCM"
#define	 LOC_DB_GIS_NAME "ODBC;DSN=TT_LocDB_GIS"

#define LANE_NUMBER_EXP		11 // Lane Number on Express Way
#define LANE_NUMBER_ART		10 // Lane Number on Arterial Road
const    int MAXIMUM_IR_WINDOW = 10;

const    int SVMS_MAX_PAGE = 10;
const    int BVMS_MAX_PAGE = 10;
const	 int EVMS_MAX_PAGE = 10;                  //WangDa
//     GUI Windows init Position
////////////////// 01/06/2006 //////////////////////
///////// left, top, right ,bottom
const RECT LeftTop = {0,0,1000,460};

const RECT RightTop = {640,0,640,460};

const RECT LeftBottom ={0,460,640,460 };

const RECT RightBottom ={640,460,640,460};
///////////////////////////////////////////////////////////////////////
enum ELS_TYPE               // Declare enum type
{
	ELS_Accident,
	ELS_Roadworks,
	ELS_UnattendedVeh,
	ELS_VehBreakdown ,
	ELS_Obstacles,
	ELS_RoadBlock,
	ELS_Diversion,
	ELS_Miscellaneous,
	ELS_SlowTraffic,
	ELS_Weather,
	ELS_Fire,        // KPE IR 01/10/2005
	ELS_PlantFailure,
	ELS_ReverseFlow,

	ELS_Art_Accident,
	ELS_Art_Roadworks,
	ELS_Art_UnattendedVeh,
	ELS_Art_VehBreakdown,
	ELS_Art_Obstacles,
	ELS_Art_RoadBlock,
	ELS_Art_Diversion,
	ELS_Art_Miscellaneous,
	ELS_Art_SlowTraffic,
	ELS_Art_Weather,

	ELS_Tunnel_Accident,
	ELS_Tunnel_Roadworks,
	ELS_Tunnel_UnattendedVeh,
	ELS_Tunnel_VehBreakdown,
	ELS_Tunnel_Obstacles,
	ELS_Tunnel_RoadBlock,
	ELS_Tunnel_Diversion,
	ELS_Tunnel_Miscellaneous,
	ELS_Tunnel_SlowTraffic,
	ELS_Tunnel_Weather,
	ELS_Tunnel_Fire,        // KPE IR 01/10/2005
	ELS_Tunnel_PlantFailure,
	ELS_Tunnel_ReverseFlow,

	ELS_EA_Accident,
	ELS_EA_Roadworks,
	ELS_EA_UnattendedVeh,
	ELS_EA_VehBreakdown ,
	ELS_EA_Obstacles,
	ELS_EA_RoadBlock,
	ELS_EA_Diversion,
	ELS_EA_Miscellaneous,
	ELS_EA_SlowTraffic,
	ELS_EA_Weather,

	ELS_Junction_Accident,
	ELS_Junction_Roadworks,
	ELS_Junction_UnattendedVeh,
	ELS_Junction_VehBreakdown ,
	ELS_Junction_Obstacles,
	ELS_Junction_RoadBlock,
	ELS_Junction_Diversion,
	ELS_Junction_Miscellaneous,
	ELS_Junction_SlowTraffic,
	ELS_Junction_Weather
};

//#ifndef EQUIP_CONTROL_TYPE_DEF
enum EQUIP_CTL_TYPE               // Declare enum type Days
{
	EQUIP_CTL_BLANK,
	EQUIP_CTL_CAMERA,
	EQUIP_CTL_TID,
	EQUIP_CTL_TMD,
	EQUIP_CTL_TED,
	EQUIP_CTL_TTD,
	EQUIP_CTL_TSD,
	EQUIP_CTL_LUS,
	EQUIP_CTL_TS,

	EQUIP_CTL_AIR_CON,

	EQUIP_CTL_VEN_JET_FAN,
	EQUIP_CTL_VEN_LEVEL,
	EQUIP_CTL_VEN_VIS_METER,

	EQUIP_CTL_LIGHT_PHOTOMETER,
	EQUIP_CTL_LIGHT_BOOST,
	EQUIP_CTL_LIGHT_LINE_NTUNNEL,
	EQUIP_CTL_LIGHT_LINE_STUNNEL,
	EQUIP_CTL_LIGHT_LINE_LSWITCH,

	EQUIP_CTL_DRAINAGE_TUNNEL_MPUMP,
	EQUIP_CTL_DRAINAGE_TUNNEL_SPUMP,
	EQUIP_CTL_DRAINAGE_DWPUMP,
	EQUIP_CTL_DRAINAGE_DWSUMP,
	EQUIP_CTL_DRAINAGE_CPUMP,
	EQUIP_CTL_DRAINAGE_CSPUMP,

	EQUIP_CTL_DnS_VDOOR,
	EQUIP_CTL_DnS_PDOOR,
	EQUIP_CTL_DnS_PRESS_FAN,
	EQUIP_CTL_DnS_ES_FAN,

	EQUIP_CTL_POWER_MDB,
	EQUIP_CTL_POWER_DIESEL
};

enum OPE_STATUS {
	OPE_STATE_NO_CONNECTION,
	OPE_STATE_SEVERE_ERROR,
	OPE_STATE_OPERATIONAL,
	OPE_STATE_LOCAL_CONTROL,
	OPE_STATE_OPERATIONAL2,
	OPE_STATE_UNKNOWN
};

class CGlobeVar
{
	public:
		//Equipment status structs
		struct ST_TED
		{
			CString Eqt_Id;
			CString Status;
			CString Type;
			long iBrightness;
			long Ds1;
			long Ds2;
			long Ds3;
			CString sLine1;
			CString sLine1a;
			CString sLine2;
			CString sLine2a;
			CString sLine3;
			CString sLine3a;

			long cdl_ack;
			long cdd_ack;
		};

		struct ST_TID
		{
			CString Eqt_Id;
			CString Status;
			CString sGraphicCode;
			long iBrightness;
			long iFlashMode;
			CString Type;
			long Dsp;
			long Ds1;
			long Ds2;
			CString sLine1;
			CString sLine1a;
			CString sLine2;
			CString sLine2a;

			long cdl_ack;
			long cdd_ack;
		};

		struct ST_TMD
		{
			CString Eqt_Id;
			CString Status;
			CString sGraphicCode;
			long iBrightness;
			long iFlashMode;
			CString Type;
			long Dsp;
			long Ds1;
			long Ds2;
			CString sLine1;
			CString sLine1a;
			CString sLine2;
			CString sLine2a;

			long cdl_ack;
			long cdd_ack;
		};

		struct ST_TSD
		{
			CString Eqt_Id;
			CString Status;
			CString sGraphicCode;
			long iBrightness;
			long iFlashMode;
			CString Type;
			long Dsp;

			long cdl_ack;
			long cdd_ack;
		};

		struct ST_TTD
		{
			CString Eqt_Id;
			CString Status;
			CString sGraphicCode;
			long iBrightness;
			long iFlashMode;
			CString Type;
			long Dsp;
			long Ds1;
			long Ds2;
			CString sLine1;
			CString sLine1a;
			CString sLine2a;
			CString sDest1;
			CString sDest1a;
			CString sDest2;
			CString sDest2a;
			CString sDest3;
			CString sDest3a;
			CString sTime1;
			CString sTime1a;
			CString sTime2;
			CString sTime2a;
			CString sTime3;
			CString sTime3a;
			long cdl_ack;
			long cdb_ack;
		};

		struct  ST_COLORVMS_PAGE
		{
			CString Eqt_Id;
			CString Status;
			CString Type;
			long iBrightness;
			CString sPage_Flag;
			CString sPage_Msg;
			CString sFlash_Mode;
			long iTemplateId;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLineColor1;
			CString sLineColor2;
			CString sLineColor3;
			long iPicCode;
		};

		struct ST_EMASVMS_Page {
			bool enabled;
			int iPageMode;
			int iTemplateId;
			short iToggleDuration;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine4;
			CString sLine5;
			CString sLine6;
			CString sLineColor1;
			CString sLineColor2;
			CString sLineColor3;
			CString sLineColor4;
			CString sLineColor5;
			CString sLineColor6;
			unsigned int iPicCode1;
			unsigned int iPicCode2;
			unsigned int iPicCode3;
			unsigned int iPicCode4;
			unsigned int iPicCode5;
			ST_EMASVMS_Page() :
			enabled(false),
				iPageMode(0),
				iTemplateId(0),
				iToggleDuration(0),
				sLine1(""),
				sLine2(""),
				sLine3(""),
				sLine4(""),
				sLine5(""),
				sLine6(""),
				sLineColor1(""),
				sLineColor2(""),
				sLineColor3(""),
				sLineColor4(""),
				sLineColor5(""),
				sLineColor6(""),
				iPicCode1(0),
				iPicCode2(0),
				iPicCode3(0),
				iPicCode4(0),
				iPicCode5(0)
			{}
			void Reset()
			{
				enabled = false;
				iPageMode = 0;
				iTemplateId = 0;
				iToggleDuration;
				sLine1 = "";
				sLine2 = "";
				sLine3 = "";
				sLine4 = "";
				sLine5 = "";
				sLine6 = "";
				sLineColor1 = "";
				sLineColor2 = "";
				sLineColor3 = "";
				sLineColor4 = "";
				sLineColor5 = "";
				sLineColor6 = "";
				iPicCode1 = 0;
				iPicCode2 = 0;
				iPicCode3 = 0;
				iPicCode4 = 0;
				iPicCode5 = 0;
			}
		};

		struct ST_COLORVMS {
			CString eqt_id;
			CString defaultColor;
			CString alarm;
			CString type;
			CString flash_mode;
			CString dim_level;
			CString dim_mode;
			CString page_flag;
			CString page_msg;
			short tagging;
			CString comments;
		};

		struct ST_EMASVMS {
			CString Eqt_Id;
			int iVmsStat;
			unsigned int iDimMode;
			unsigned int iDimLvl;
			unsigned int iDisplayMode;
			unsigned int iToggleMode;
			unsigned int iMsgPriority;
			ST_EMASVMS_Page pages[3];
			ST_EMASVMS() :
			Eqt_Id(""),
				iVmsStat(2),
				iDimMode(1),
				iDimLvl(1),
				iDisplayMode(2),
				iToggleMode(1)
			{}
			void Reset()
			{
				iVmsStat = 2;
				iDimMode = 1;
				iDimLvl = 1;
				iDisplayMode = 2;
				iToggleMode = 1;
				for (int i = 0; i < 3; ++i) {
					pages[i].Reset();
				}
			}
			void ResetPages()
			{
				for (int i = 0; i < 3; ++i) {
					pages[i].Reset();
				}
			}
		};

		struct ST_EMASVMS_Ctrl : public ST_EMASVMS {
			long cdl_ack;
			long cdd_ack;
			ST_EMASVMS_Ctrl() :
			cdl_ack(0),
			cdd_ack(0)
			{}
			void Reset()
			{
				cdl_ack = 0;
				cdd_ack = 0;
				ST_EMASVMS::Reset();
			}
		};


		struct ST_TIP : public ST_EMASVMS_Ctrl {
		};

		struct ST_TEP : public ST_EMASVMS_Ctrl {
		};

		struct ST_TTP : public ST_EMASVMS_Ctrl {
		};

		struct ST_TSP : public ST_EMASVMS_Ctrl {
		};

		struct ST_TIC : public ST_EMASVMS_Ctrl {
		};

		struct ST_EA_EQT {
			short status;
		};

		struct ST_EAVMS_Page {
			bool enabled;
			int iPageMode;
			int iTemplateId;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine4;
			CString sLine5;
			CString sLine6;
			CString sLineColor1;
			CString sLineColor2;
			CString sLineColor3;
			CString sLineColor4;
			CString sLineColor5;
			CString sLineColor6;
			unsigned int iPicCode1;
			unsigned int iPicCode2;
			unsigned int iPicCode3;
			unsigned int iPicCode4;
			unsigned int iPicCode5;
			ST_EAVMS_Page() :
				enabled(false),
				iPageMode(0),
				iTemplateId(0),
				sLine1(""),
				sLine2(""),
				sLine3(""),
				sLine4(""),
				sLine5(""),
				sLine6(""),
				sLineColor1(""),
				sLineColor2(""),
				sLineColor3(""),
				sLineColor4(""),
				sLineColor5(""),
				sLineColor6(""),
				iPicCode1(0),
				iPicCode2(0),
				iPicCode3(0),
				iPicCode4(0),
				iPicCode5(0)
			{}
			void Reset()
			{
				enabled = false;
				iPageMode = 0;
				iTemplateId = 0;
				sLine1 = "";
				sLine2 = "";
				sLine3 = "";
				sLine4 = "";
				sLine5 = "";
				sLine6 = "";
				sLineColor1 = "";
				sLineColor2 = "";
				sLineColor3 = "";
				sLineColor4 = "";
				sLineColor5 = "";
				sLineColor6 = "";
				iPicCode1 = 0;
				iPicCode2 = 0;
				iPicCode3 = 0;
				iPicCode4 = 0;
				iPicCode5 = 0;
			}
		};

		struct ST_EAVMS {
			CString Eqt_Id;
			int iVmsStat;
			unsigned int iDimMode;
			unsigned int iDimLvl;
			unsigned int iDisplayMode;
			unsigned int iToggleMode;
			ST_EAVMS_Page pages[3];
			ST_EAVMS() :
				Eqt_Id(""),
				iVmsStat(2),
				iDimMode(1),
				iDimLvl(1),
				iDisplayMode(2),
				iToggleMode(1)
			{}
			void Reset()
			{
				iVmsStat = 2;
				iDimMode = 1;
				iDimLvl = 1;
				iDisplayMode = 2;
				iToggleMode = 1;
				for (int i = 0; i < 3; ++i) {
					pages[i].Reset();
				}
			}
		};

		struct ST_RVMS : public ST_EAVMS {
		};

		struct ST_CVMS : public ST_EAVMS {
		};

		struct ST_PGSVMS_Page {
			bool enabled;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine4;
			CString sLine5;
			CString sLine6;
			ST_PGSVMS_Page() :
				enabled(false),
				sLine1(""),
				sLine2(""),
				sLine3(""),
				sLine4(""),
				sLine5(""),
				sLine6("")
			{}
			void Reset() {
				enabled = false;
				sLine1 = "";
				sLine2 = "";
				sLine3 = "";
				sLine4 = "";
				sLine5 = "";
				sLine6 = "";
			}
		};

		struct ST_PGSVMS {
			CString Eqt_Id;
			int iVmsStat;
			unsigned int iDimMode;
			unsigned int iBrightLvl;
			unsigned int iMessageMode;
			unsigned int iDisplayMode;
			unsigned int iToggleTime;
			unsigned int iScrollingTime;
			bool bSchedule;
			long lStartTime;
			long lEndTime;
			ST_PGSVMS_Page pages[3];
			ST_PGSVMS() :
				Eqt_Id(""),
				iVmsStat(0),
				iDimMode(1),
				iBrightLvl(1),
				iMessageMode(0),
				iDisplayMode(0),
				iToggleTime(4),
				iScrollingTime(0),
				bSchedule(false),
				lStartTime(-1),
				lEndTime(-1)
			{}
			void Reset()
			{
				iVmsStat = 0;
				iDimMode = 1;
				iBrightLvl = 1;
				iMessageMode = 0;
				iDisplayMode = 0;
				iToggleTime = 4;
				iScrollingTime = 0;
				bSchedule = false;
				lStartTime = -1;
				lEndTime = -1;
				for (int i = 0; i < 3; ++i)
					pages[i].Reset();
			}
		};

		struct ST_VMS1 : public ST_PGSVMS {
		};

		struct ST_VMS2 : public ST_PGSVMS {
		};

		struct ST_CTRL_EA_DIM_LVL {
			int dimLevel;
			int dimMode;
		};

		struct  JEyeCamInfoStruct {
			CString EQT_ID;
			CString EQT_NAME;
			CString LOC_DESC;
			CString ATC_ID;
		};

		struct  KPECamInfoStruct {
			CString EQT_ID;
			CString LOC_DESC;
			CString  ADDRESS;
		};

		CString strAppPath;

		struct ST_PwdPolicy {
			long lPasswordExpiryDays;
			long lPasswordExpiryDaysW;
			long lLoginRetryLimitation;
		};

		struct ST_IWUserConfig {
			CString sUSER_ID;
			CString sUSER_NAME;
			CString sPASSWORD;
			CString sUSER_DESC;
			CString sPROFILE_ID;
			long lLAST_PWD_DATE;
			short rBlocked;
		};

		struct ST_IWFuncConfig {
			CString sFUNC_ID;
			CString sFUNC_DESC;
		};

		struct ST_IWUserProfileConfig {
			CString sPROFILE_ID;
			CString sPROFILE_DESC;
			short rZONE_BASED;
			short rTRAINING_FLAG;
			CString sCONTROL_MODE;
			int iItemCount;
			ST_IWFuncConfig aFUNC_LIST[FUNCTION_LIST_MAX_ITEM];
		};

		struct ST_TTThresholdStruct {
			CString sDESTINATION;
			short rTHRESHOLD;
		};

		struct ST_TTDThresholdStruct {
			BOOL bModified;
			CString sEQT_ID;
			CString sLOC_DESC;
			int iItemCount;
			ST_TTThresholdStruct aTTT_LIST[TTD_MAX_ITEM];
		};

		struct ST_T_TID {
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sLine1;
			CString sLine2;
			CString sLine1a;
			CString sLine2a;
			unsigned short rGraphicCode;
			unsigned short rFlashing;
			CString toString()
			{
				CString sSlash = "";
				if ((sLine1a.GetLength() > 0) || (sLine2a.GetLength() > 0))
					sSlash = "/";
				return sLine1 + sSlash + sLine1a + "," + sLine2 + sSlash + sLine2a;
			}
		};

		struct ST_T_VMS_BASE
		{
			long lTemplateId;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine4;
			CString sLine5;
			CString sLine6;
			CString sLineColor1;
			CString sLineColor2;
			CString sLineColor3;
			CString sLineColor4;
			CString sLineColor5;
			CString sLineColor6;
			unsigned short rPicCode1;
			unsigned short rPicCode2;
			unsigned short rPicCode3;
			unsigned short rPicCode4;
			unsigned short rPicCode5;

			ST_T_VMS_BASE() :
				lTemplateId(0),
				sLine1(""),
				sLine2(""),
				sLine3(""),
				sLine4(""),
				sLine5(""),
				sLine6(""),

				sLineColor1(""),
				sLineColor2(""),
				sLineColor3(""),
				sLineColor4(""),
				sLineColor5(""),
				sLineColor6(""),

				rPicCode1(0),
				rPicCode2(0),
				rPicCode3(0),
				rPicCode4(0),
				rPicCode5(0)
			{}
		};

		struct ST_T_VMS_EMAS_BASE
		{
			long lTemplateId;
			short sToggleDuration;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine4;
			CString sLine5;
			CString sLine6;
			CString sLineColor1;
			CString sLineColor2;
			CString sLineColor3;
			CString sLineColor4;
			CString sLineColor5;
			CString sLineColor6;
			unsigned short rPicCode1;
			unsigned short rPicCode2;
			unsigned short rPicCode3;
			unsigned short rPicCode4;
			unsigned short rPicCode5;

			ST_T_VMS_EMAS_BASE() :
				lTemplateId(0),
				sToggleDuration(2),
				sLine1(""),
				sLine2(""),
				sLine3(""),
				sLine4(""),
				sLine5(""),
				sLine6(""),

				sLineColor1(""),
				sLineColor2(""),
				sLineColor3(""),
				sLineColor4(""),
				sLineColor5(""),
				sLineColor6(""),

				rPicCode1(0),
				rPicCode2(0),
				rPicCode3(0),
				rPicCode4(0),
				rPicCode5(0)
			{}
		};

		struct ST_T_TIP : public ST_T_VMS_EMAS_BASE
		{
			long lEacCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			unsigned short rFlashing;
			short DisplayMode;
			short ToggleMode;
		};

		struct ST_T_COLORVMS
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sPage_Flag;
			CString sPage_Msg;
			CString sFlash_Mode;
		};

		struct ST_T_COLORVMS_PAGE
		{
			long lTemplateId;
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sPage_Flag;
			CString sPage_Msg;
			CString sFlash_Mode;

			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLineColor1;
			CString sLineColor2;
			CString sLineColor3;
			long rPicCode1;
		};
		
		struct ST_T_TEP : public ST_T_VMS_EMAS_BASE
		{
			long lEacCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			unsigned short rFlashing;
			short DisplayMode;
			short ToggleMode;
		};

		struct ST_T_TTP : public ST_T_VMS_EMAS_BASE
		{
			long lEacCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			unsigned short rFlashing;
			short DisplayMode;
			short ToggleMode;
		};

		struct ST_T_RVMS : public ST_T_VMS_BASE
		{
			long lEacCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			unsigned short rFlashing;
			short DisplayMode;
			short ToggleMode;
		};

		struct ST_T_CVMS : public ST_T_VMS_BASE
		{
			long lEacCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			unsigned short rFlashing;
			short DisplayMode;
			short ToggleMode;
			CString toString()
			{
				CString sContent;
				sContent.Format("%d^%d", lTemplateId, rPicCode1);
				return sContent;
			}		CString sContent;
		};

		struct ST_T_VMS1 {
			long lAreaCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			long lTemplateId;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine4;
			CString sLine5;
			CString sLine6;
		};

		struct ST_T_VMS2 {
			long lAreaCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			long lTemplateId;
			CString sLine1;
			CString sLine2;
			CString sLine3;
		};

		struct ST_T_TMD
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sLine1;
			CString sLine2;
			CString sLine1a;
			CString sLine2a;
			unsigned short rGraphicCode;
			unsigned short rFlashing;
		};

		struct ST_T_TED {
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			CString sLine1a;
			CString sLine2a;
			CString sLine3a;
		};

		struct ST_T_TTD {
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sLine1;
			CString sLine1a;
			CString sLine1b;
		};

		struct ST_EWayConfigStruct {
			short EWAY_CODE;
			CString sEWAY_LAB;
			float fEWAY_SRP;
			float fEWAY_ERP;
			CString sEWAY_DUP;
			CString sEWAY_DDO;
			short EWAY_IST;
			CString sEWAY_NAME;
		};

		struct ST_Eway_Config_VMS_Lib {
			long lEWAY_CODE;
			CString sEWAY_LAB;
		};

		struct ST_Eac_Config_VMS_Lib {
			long lEAC_CODE;
			CString sEAC_DESC;
		};

		struct ST_Pgs_Area_Config_VMS_Lib {
			long lPGS_AREA_CODE;
			CString sPGS_AREA_NAME;
		};

		struct ST_VMSMsgCateStruct {
			long lCATEGORY_LABEL;
			CString sCATEGORY_NAME;
		};

		struct ST_VMSLibGeneralStruct {
			long lEWAY_CODE;
			CString sVMS_TYPE;
			long lCATEGORY_LABEL;
		};

		struct ST_PICTOGRAM {
			unsigned short rID;
			CString sDescription;
			CString sFileName;
			CString	sPath;
			CString sDimension;
			short rSlotStatus;
			CString toString()
			{
				return "ID = " + StringUtil::toString(rID) +
					"\nDesc = " + sDescription +
					"\nFile name = " + sFileName +
					"\nPath = " + sPath +
					"\nDimension = " + sDimension +
					"\nSlot status = " + StringUtil::toString(rSlotStatus);
			}
		};

		struct IR_PICTOGRAM {
			CString sID;
			CString sDescription;
			CString sFileName;
			CString	sPath;
			CString sDimension;
			short rSlotStatus;
			CString toString()
			{
				return "ID = " + sID +
					"\nDesc = " + sDescription +
					"\nFile name = " + sFileName +
					"\nPath = " + sPath +
					"\nDimension = " + sDimension +
					"\nSlot status = " + StringUtil::toString(rSlotStatus);
			}
		};

		struct IR_SPEEDBAND {
			CString colourCode;
			long lowerSpeed;
			long upperSpeed;
			CString colorType;

			CString toString()
			{
				return "ID = " + colourCode +
					"\nLowerSpeed = " + StringUtil::toString(lowerSpeed) +
					"\nUpperSpeed = " + StringUtil::toString(upperSpeed) +
					"\nType = " + colorType;
			}
		};

		struct ST_EMASEqtInfoStruct {
			CString sEQT_ID;
			CString sEQT_Name;
			unsigned short rTagging;
			CString sComment;
			unsigned short rEWAY_CODE;
			unsigned short rDIR;
			float fKM_MARK;
			unsigned short rZONE_ID;
		};

		struct ST_EAEqtInfoStruct {
			CString eqpt_code;
			CString eqpt_typ;
			CString eqpt_desc;
			CString loc_code;
			CString loc_desc;
			CString disable;
			CString site;
			CString failure_class;
			short tagging;
			float km_mark;
			short eac_code;
			CString road_name;
		};

		struct ST_PGSEqtInfoStruct {
			CString sEqtId;
			CString sEqtType;
			CString sEqtDesc;
			short rTagging;
			CString sLocCode;
			CString sLocDesc;
			CString sDisable;
			CString sSite;
			CString sFailureClass;
			CString sAreaId;
			long lLinkId;
		};

		struct ST_ItptEqtInfoStruct {
			CString eqpt_code;
			CString eqpt_type;
			CString eqpt_desc;
			CString loc_desc;
			CString failure_class;
		};

		struct ST_JEYEEqtInfoStruct {
			CString sEQT_Code;
			CString sEQT_Desc;
			CString sEQT_Type;
			CString sLOC_Code;
			CString sLOC_Desc;
		};

		struct ST_STEqtInfoStruct {
			CString eqt_id;
			CString sEQT_Code_display;
			CString sEQT_Desc;
			CString sEQT_Type;
			CString sLOC_Code;
			CString sLOC_Desc;
			short	sZone_Id;
			CString sFailure_Class;
		};

		struct ST_TrafficAlertData
		{
			CString sDateTime;
			CString sAlertID;
			CString sSource;
			CString sZone;
			CString sStatus;
			long	lAckDate;
			CString sDescription;
			CString sRoadname;
			CString sFrom;
			CString sTo;
			CString sEqtID;		//EMAS and EA only
			CString sImageFileName; // EMAS only
			CString sSegmentID;	//AID only
			CString sLinkID;	//Glide only
			short laneAffected; //EA only
			char	cQualif;
			ST_TrafficAlertData() :
				sDateTime(""),
				sAlertID(""),
				sSource(""),
				sZone(""),
				sStatus(""),
				lAckDate(0),
				sDescription(""),
				sRoadname(""),
				sFrom(""),
				sTo(""),
				sEqtID(""),		//EMAS only
				sImageFileName(""), // EMAS only
				sSegmentID(""),	//AID only
				sLinkID(""),	//Glide only
				laneAffected(0), //EA only
				cQualif(' ')
			{}
			CString toString()
			{
				return "EquipId = " + sEqtID +
					"\nImageFileName = " + sImageFileName +
					"\nAlertID = " + sAlertID +
					"\nSource = " + sSource +
					"\nZone = " + sZone +
					"\nStatus = " + sStatus +
					"\nAck Date = " + CMappingBuffer::ConvertTimeToString(lAckDate/1000);
			}
		};

		struct ST_VideoMonitorInfoStruct {
			CString sEQT_ID;
			CString sEQT_NAME;
			CString sLOC_DESC;
		};

		struct ST_EmasEqtLinkMapping {
			CString sEQT_ID;
			long lLINK_ID;
		};

		//struct ST_EmasTechAlarmDesc {

		//};

		//struct ST_GlideTechAlarmDesc {

		//};

		struct ST_Zone {
			unsigned short rZONE_ID;
			CString sZONE_DESC;
		};

		struct ST_ZoneCoverage {
			unsigned short rCOVERING_ZONE;
			unsigned short rCOVERED_ZONE;
		};

		struct ST_Recipient {
			CString sNAME;
			CString sSALUTATION;
			CString sORGANIZATION;
			CString sPGR_NO;
			CString sFAX_NO;
			CString sPHONE_NO;
			CString sHANDPHONE;
			CString sDESIGNATION;
		};

		struct ST_RecipientGroup {
			CString sGROUP_ID;
			CString sGROUP_DESC;
		};

		struct ST_RGMapping {
			CString sRECIPIENT_NAME;
			CString sGROUP_ID;
		};

		struct ST_Region {
			long lSITE_ID;
			short rSS_NO;
			CString sREGION_NAME;
		};

		struct ST_GlideSaDetMapping {
			CString sREGION;
			long lSITE_ID;
			short rDET_ID;
			short rSA;
			long lLINK_ID;
		};

		struct ST_FireAreaPlanMapping {
			short rFIREAREA_ID;
			CString sFIRE_PLANT_PLAN;
			CString sTRAFFIC_FIRE_PLAN;
			CString sDEACT_VD_PLAN;
			CString sDEACT_PD_PLAN;
			CString sDEACT_EME_PLAN;
			CString sDEACT_VENT_PLAN;
		};

		struct ST_FaxIrItem {
			CString sIR_FIELD;           // Name of the field
			short rDISP_SEQ;
			CString sFIELD_DESC;         // Label of the field
			CString sTEMPL_TYPE;
		};

		struct ST_AllEquipmentType		//for Tech Alarm Filtering
		{
			CString sName;
			CString sAbbrev;
			CString sCat;
			CString sSubCat;
			unsigned int nStatus;
			CString sSrc; // newly added for enhanced tech alarm filtering
			CString sSubSrc;
		};

		struct ST_COT
		{
			CString stat;
			long Dsm;
			short Tagging;
			CString comments;
		};

		struct ST_COE
		{
			CString stat;
			long Dsm;
			short Tagging;
			CString comments;
		};

		struct ST_FPP
		{
			CString stat;
			long Eqt_On;
			short Tagging;
			CString comments;
		};

		struct ST_FPE
		{
			CString stat;
			long Dsp;
			short Tagging;
			CString comments;
		};

		struct ST_RTP
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_LPA
		{
			CString stat;
			long Eqt_On;
			short Tagging;
			CString comments;
		};

		struct ST_BRE
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_STA
		{
			CString stat;
			long Tun_Door_Open;
			long ST_Door_Open;
			short Tagging;
			CString comments;
		};

		struct ST_HIV
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_HIC
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_HIP
		{
			CString stat;
			long Dst;
			long Dsb;
			long Dsc;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_HVB
		{
			CString stat;
			long Dsc;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_HVO
		{
			CString stat;
			long Dst;
			long Dsc;
			long Dsb;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_HVF
		{
			CString stat;
			long Dst;
			long Dsc;
			long Dsb;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_HIO
		{
			CString stat;
			long Dst;
			long Dsc;
			long Dsb;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_HVM
		{
			CString stat;
			long Dsh;
			long Dsv;
			short Tagging;
			CString comments;
		};

		struct ST_HVP
		{
			CString stat;
			long Dsc;
			long Dsv;
			short Tagging;
			CString comments;
		};

		struct ST_LMI
		{
			CString stat;
			long Dst;
			long Dsc;
			long Dsb;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_UVR
		{
			CString stat;
			long Dsu;
			short Tagging;
			CString comments;
		};

		struct ST_DCP
		{
			CString stat;
			long Dsc;
			short Tagging;
			CString comments;
		};

		struct ST_ATS
		{
			CString stat;
			long DSc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_MTS
		{
			CString stat;
			long DSc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_MTT
		{
			CString stat;
			long DSc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_ATT
		{
			CString stat;
			long DSc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_HBC
		{
			CString stat;
			long DSc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_HBD
		{
			CString stat;
			long DSc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_EPO
		{
			CString stat;
			long Dsc;
			long Dsb;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_UPS
		{
			CString stat;
			long Dst;
			long Dsc;
			long Dss;
			long Ups_Op;
			long Ups_Main_Op;
			short Tagging;
			CString comments;
		};

		struct ST_UNB
		{
			CString stat;
			long Dsc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_UMB
		{
			CString stat;
			long Dsc;
			long Cir_Brk;
			short Tagging;
			CString comments;
		};

		struct ST_UPV
		{
			CString stat;
			long Dsv;
			short Tagging;
			CString comments;
		};

		struct ST_ANN
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_EPU
		{
			CString stat;
			long Dsv;
			short Tagging;
			CString comments;
		};

		struct ST_BCP
		{
			CString stat;
			long Dsc;
			long Cir_Brk;
			long Key_Switch;
			short Tagging;
			CString comments;
		};

		struct ST_FIR
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_COM
		{
			CString stat;
			short Tagging;
			CString comments;
		};

		struct ST_EquipStatusHisData
		{
			CString equipID;
			CString attrType;
			CString attrValue;
			long    Time;
		};

		struct ST_LUS
		{
			CString stat;
			int iGraphicCode;

			long cdd_ack;
		};

		struct ST_SCHEDULEPLAN
		{
			CString UserId;
			CString ConfigurationType;
			long ScheduleNumber;
			long PredefinedPlanNumber;
			short PlanType;
			long dateTime;
			CString FrequencyType;
			long Frequency;
		};

		struct ST_ANE
		{
			CString eqt_id;
			CString stat;
			long Start_Dir;
			short Tagging;
			CString comments;
		};

		struct ST_JFA
		{
			CString eqt_id;
			CString stat;
			long Dst;
			long Dso;
			long Dsc;
			long Dsb;
			long Dsr;
			long Eqt_On;
			long Stn;    //if Eqt_On==5 then Stn=0;
			short tagging;
			CString comments;

			long cds_ack;
			long cdr_ack;
		};

		struct ST_TSF
		{
			CString eqt_id;
			CString stat;
			long Dss;
			long Vlevel;
			short tagging;
			CString comments;

			long cdv_ack;
		};

		struct ST_AIR
		{
			CString eqt_id;
			CString stat;
			long Dsf;
			long Dst;
			long Eqt_On;
			long Running;
			short tagging;
			CString comments;

			long cds_ack;
			long cdr_ack;
		};

		struct ST_PHO
		{
			CString eqt_id;
			CString stat;
			long Dsg;
			long Dsl;
			CString WW_Indicator;
			CString Lighting_Status;
			short tagging;
			CString comments;

			long cdw_ack;
		};

		struct ST_BSW
		{
			CString eqt_id;
			CString stat;
			long Dsc;
			long Dsp;
			CString Lighting_Status;
			short tagging;
			CString comments;

			long cdl_ack;
			long cde_ack;
		};
		struct ST_LLN
		{
			CString eqt_id;
			CString stat;
			long Dim_Enable;
			short tagging;
			CString comments;

			long cdl_ack;
		};

		struct ST_LLS
		{
			CString eqt_id;
			CString stat;
			long Dim_Enable;
			short tagging;
			CString comments;

			long cdl_ack;
		};

		struct ST_LSW
		{
			CString eqt_id;
			CString stat;
			long Dim_Enable;
			long Dim_Level;
			short tagging;
			CString comments;

			long cdd_ack;
			long cdl_ack;
		};

		struct ST_TMP
		{
			CString eqt_id;
			CString stat;
			long Dsf;
			long Dst;
			long Eqt_On;
			short tagging;
			CString comments;

			long cds_ack;
			long cdr_ack;
		};

		struct ST_TMS
		{
			CString eqt_id;
			CString stat;
			long Dsp;
			long Dss;
			long Dsc;
			long Eqt_On;
			long Wlevel;
			long Clevel;
			long Running_Mode;
			short tagging;
			CString comments;

			long cdd_ack;
		};

		struct ST_DWP
		{
			CString eqt_id;
			CString stat;
			long Dsf;
			long Dst;
			long Eqt_On;
			short tagging;
			CString comments;

			long cdr_ack;
		};

		struct ST_DWS
		{
			CString eqt_id;
			CString stat;
			long Eqt_On;
			long Running_Mode;
			short tagging;
			CString comments;

			long cde_ack;
		};

		struct ST_CLP
		{
			CString eqt_id;
			CString stat;
			long Dsf;
			long Dst;
			long Eqt_On;
			short tagging;
			CString comments;

			long cdr_ack;
		};

		struct ST_CLS
		{
			CString eqt_id;
			CString stat;
			long Wlevel;
			long Running_Mode;
			short tagging;
			CString comments;

			long cde_ack;
		};

		struct ST_VDO
		{
			CString eqt_id;
			CString stat;
			long Tun_Door_Open;
			short tagging;
			CString comments;

			long cdd_ack;
		};

		struct ST_PDO
		{
			CString eqt_id;
			CString stat;
			long Tun_Door_Open;
			long East_Exit_Light;
			long West_Exit_Light;
			short tagging;
			CString comments;

			long cde_ack;
			long cdw_ack;
		};

		struct ST_PFA
		{
			CString eqt_id;
			CString stat;
			long Dsc;
			long Dsp;
			long Running;
			short tagging;
			CString comments;

			long cds_ack;
			long cdr_ack;
		};

		struct ST_NFA
		{
			CString eqt_id;
			CString stat;
			long Dst;
			long Running;
			short tagging;
			CString comments;

			long cdr_ack;
		};

		struct ST_LMO
		{
			CString eqt_id;
			CString stat;
			long Dst;
			long Dsc;
			long Dsb;
			long Dsf;
			long Cir_Brk;
			long Key_Switch;
			short tagging;
			CString comments;

			long cdc_ack;
		};

		struct ST_GEN
		{
			CString eqt_id;
			CString stat;
			long Dst;
			long Dsu;
			long Dsg;
			long Dsc;
			long Cir_Brk;
			long Gen_Mode;
			long Gen_Running;
			short tagging;
			CString comments;

			long cdr_ack;
		};

		struct ST_VIS
		{
			CString eqt_id;
			CString stat;
			long Dsm;
			short tagging;
			CString comments;

			long cdt_ack;
		};

		//get strobe lights current status
		struct ST_SLS
		{
			CString eqt_id;
			CString stat;
			long Panel_Power;
			short tagging;
		};

		struct ST_CLASSIFY
		{
			CString strCategory;
			CString strClassID;
		};

		struct ST_EMAS_REMOTE_CTRL
		{
			CString UserID;
			CString CmdID;
			CString EquipID;
			CString CtrlTypeCode;
			CString NewValue;
		};

		/////////////// Short Tunnel /////////////
		struct ACM_ST
		{
			CString eqt_id;
			CString alarm;
			CString state;
			short tagging;
			CString comments;
		};

		struct FAF_ST
		{
			CString eqt_id;
			CString alarm;
			CString ac_state;
			CString fan_state;
			CString runnable_control;
			short tagging;
			CString comments;
		};
		
		struct FOP_ST							//WangDa created for WVT version
		{
			CString eqt_id;
			CString alarm;
			CString state;
			CString MRH;
			CString CRH;
			short tagging;
			CString comments;
		};

		struct MVF_ST							//WangDa created for WVT version
		{
			CString eqt_id;
			CString alarm;
			CString state;
			CString power_state;
			CString CRH;
			CString MRH;
			short tagging;
			CString comments;
		};

		struct DOR_ST							//WangDa created for WVT version
		{
			CString eqt_id;
			CString alarm;
			CString state;
			short tagging;
			CString comments;
		};

		struct EDR_ST							//Zhenbiao created for SGT version
		{
			CString eqt_id;
			CString alarm;
			CString state;
			CString lockstatus;
			short tagging;
			CString comments;
		};

		struct NES_ST
		{
			CString eqt_id;
			CString alarm;
			CString state;
			short tagging;
			CString comments;
		};

		struct NLT_ST
		{
			CString eqt_id;
			CString alarm;
			CString state;
			short tagging;
			CString comments;
		};

		struct PTZ_ST
		{
			CString eqt_id;
			short Locked; // 1 - Locked, 0 - not locked
		};

		struct LUS_ST
		{

			CString eqt_id;
			CString alarm;
			CString no_lane;
			CString dim_level;
			CString dim_mode;
			CString disp_status;
			short tagging;
			CString comments;
		};

		struct JFN_ST						//WangDa modified for WVT version //Zhenbiao modified for SGT version
		{

			CString eqt_id;
			CString alarm;
			CString fan_mode;
			CString dir_status;
			CString local_mode;
			CString maint_mode;
			CString curr_mode;
			CString cont_hr;
			CString maint_hr;
			CString freq_start;
			CString freq_stop;
			CString	status;
			short tagging;
			CString comments;
		};


		struct LSC_ST{						//WangDa added for WVT version
			CString eqt_id;
			CString alarm;
			short tagging;
			CString request;
			CString local_mode;
			CString current_ven_mode;
			CString sugg_ven_mode;
			CString current_mode;
			CString control_mode;
			CString comments;

		};

		struct TS_ST{
			CString eqt_id;
			CString alarm;
			CString dim_level;
			CString dim_mode;
			short tagging;
			CString mode;
			CString state;
			CString comments;

		};

		struct DSV_ST						//WangDa added for WVT version
		{	
			CString eqt_id;
			CString state;
			CString alarm;
			short tagging;
			CString comments;
		};

		struct BEA_ST
		{

			CString eqt_id;
			CString state;
			short tagging;
			CString comments;
		};

		struct STE_ST						//Zhenbiao added for SGT version
		{
			
			CString eqt_id;
			CString topstatus;
			CString bottomstatus;
			short tagging;
			CString comments;
		};

		struct TLS_ST
		{
			CString eqt_id;
			CString alarm;
			CString override_mode;
			CString switch_stage;
			CString light_reading;
			short tagging;
			CString comments;
		};

		struct TLC_ST           //WangDa added for WVT version	//Zhenbio modified for SGT version	
		{
			CString eqt_id;
			CString alarm;
			CString mode;
			CString state;
			CString local_status;
			short tagging;
			CString comments;

		};

		struct RBBI_ST
		{

			CString eqt_id;
			CString alarm;
			CString msg_id1;
			CString msg_id2;
			CString msg_id3;
			CString msg_id4;
			CString channel_id1;
			CString channel_id2;
			CString channel_id3;
			CString channel_id4;
			short tagging;
			CString comments;
		};

		struct RBBIMsgStruct_ST
		{
			CString sMsg_ID;
			CString sMsg_Title;
			CString sMsg_Text;
			CString sMsg_Zone;
			CString sMsg_Filename;
		};

		struct GEN_ST
		{

			CString eqt_id;
			CString alarm;
			CString state;
			CString cont_hr;
			CString maint_hr;
			short tagging;
			CString comments;
		};

		struct CB_ST
		{

			CString eqt_id;
			CString alarm;
			CString state;
			short tagging;
			CString comments;
		};

		struct SVMS_ST{
			CString eqt_id;
			CString alarm;
			CString type;
			CString flash_mode;
			CString dim_level;
			CString dim_mode;
			CString page_flag;
			CString page_msg;
			short tagging;
			CString comments;
		};

		struct SVMS_PAGE
		{
			CString Eqt_Id;
			CString Status;
			CString Type;
			long iBrightness;
			CString sGraphicCode;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			long iFlashMode;
			CString sPage_Flag;
		};

		struct ST_T_SVMS
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sPage_Flag;
			CString sPage_Msg;
			CString sFlash_Mode;		
		};

		struct ST_T_SVMS_PAGE
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sGraphicCode;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			long iFlashMode;
			CString sPage_Flag;
		};

		struct BVMS_ST{
			CString eqt_id;
			CString alarm;
			CString type;
			CString flash_mode;
			CString dim_level;
			CString dim_mode;
			CString page_flag;
			CString page_msg;
			short tagging;
			CString comments;
		};
		
		struct EVMS_ST
		{                         //WangDa added for WVT version
			CString eqt_id;
			CString alarm;
			CString type;
			CString flash_mode;
			CString dim_level;
			CString	dim_mode;
			CString page_flag;
			CString page_msg;
			short tagging;
			CString comments;
		};

		struct BVMS_PAGE
		{
			CString Eqt_Id;
			CString Status;
			CString Type;
			long iBrightness;
			CString sGraphicCode;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			long iFlashMode;
			CString sPage_Flag;
		};
		
		struct EVMS_PAGE		//WangDa added for WVT version
		{
			CString Eqt_Id;
			CString Status;
			CString Type;
			long iBrightness;
			CString sGraphicCode;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			long iFlashMode;
			CString sPage_Flag;
		};

		struct ST_T_BVMS
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sPage_Flag;
			CString sPage_Msg;
			CString sFlash_Mode;			
		};

		struct ST_T_EVMS		//WangDa added for WVT version
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sPage_Flag;
			CString sPage_Msg;
			CString sFlash_Mode;			
		};

		struct ST_T_BVMS_PAGE
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sGraphicCode;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			long iFlashMode;
			CString sPage_Flag;
		};
		
		struct ST_T_EVMS_PAGE    //WangDa added for WVT version
		{
			long lExpwayCode;
			long lCategoryLabel;
			long lInhibition;
			long lSeq_No;
			CString sGraphicCode;
			CString sLine1;
			CString sLine2;
			CString sLine3;
			long iFlashMode;
			CString sPage_Flag;
		};

		struct OTHERS_ST
		{

			CString eqt_id;
			CString alarm; 
			short tagging;
			CString comments;
		};

		struct CAL_ST			//Zhenbiao added for SGT version
		{
			CString eqt_id;
			CString calstate;
			short tagging;
			CString comments;
		};

		struct WWCP_ST			//Zhenbiao added for SGT version
		{
			CString eqt_id;
			CString alarm;
			CString mode;
			CString controlstatus;
			short tagging;
			CString comments;
		};

		CGlobeVar();
		virtual ~CGlobeVar();
		static const CString CCM_PATH;
		static const CString CCM_HELP_FILE_PATH;
		CString OPE_STATE[6];

		unsigned int trafficAlertFilterCode_Cur;
		unsigned int trafficAlertFilterCode_His;

		bool readingCode;
		int initUserZone;
		CString wKStnId;
		CString sCurrentUserID;

		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aPictogramData;
		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aPictogramFGData;
		CArray <ST_IWUserConfig, ST_IWUserConfig> aUserList;
		CArray <ST_IWFuncConfig, ST_IWFuncConfig> aFunctionList;
		CArray <ST_IWUserProfileConfig, ST_IWUserProfileConfig> aProfileList;
		CArray <ST_VMSMsgCateStruct, ST_VMSMsgCateStruct> aCateList;
		CArray <ST_ZoneCoverage, ST_ZoneCoverage> aZoneCoverageList;

		CArray <IR_PICTOGRAM, IR_PICTOGRAM> aIRSpeedPicData;
		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aSTPicSVMSData;
		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aSTPicBVMSData;
		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aSTPicEVMSData;     //WangDa added for WVT version
//		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aSTPicTSDData;		//WangDa TSD removed from WVT
		CArray <ST_PICTOGRAM, ST_PICTOGRAM> aEAPicVMSData;
		CArray <IR_SPEEDBAND, IR_SPEEDBAND> aIRSpeedBandData;
		CArray <ST_PICTOGRAM, ST_PICTOGRAM>* RetrievePictogramData(CString
				itsName, CString eqtType);
		CArray <IR_PICTOGRAM, IR_PICTOGRAM>* RetrieveIRPictogramData();
		CArray <IR_SPEEDBAND, IR_SPEEDBAND>* RetrieveIRSpeedBandData();
		void CopyPictogramData(CString itsName, CString eqtType, CArray
				<ST_PICTOGRAM, ST_PICTOGRAM>& aPictogramData);
		ST_CLASSIFY RetrieveCategory(CString strEquipID);
		ST_CLASSIFY stClassify;

		CString VMS_Brightness[3];
		CString VMS_FlashMode[4];

		BOOL bAddPrePlan;
		BOOL bImplementPlan;
		BOOL bPPActivateByTimer;
		long m_PPID_ByTimer;

		void SetSnapshotStatus(bool status) { bTASnapshotReceived = status; }
		bool IsSnapshotReceived() const { return bTASnapshotReceived; }

		GisProtocol::RecGisIrEcr	stGisIrEcr;
		GisProtocol::RecGisIrEsp	stGisIrEsp;
		GisProtocol::RecGisIrEep	stGisIrEep;
		GisProtocol::RecGisIrEce	stGisIrEce;
		GisProtocol::RecGisIrAcr	stGisIrAcr;
		GisProtocol::RecGisIrAsp	stGisIrAsp;
		GisProtocol::RecGisIrAep	stGisIrAep;
		GisProtocol::RecGisIrAce	stGisIrAce;
		GisProtocol::RecGisIrTcr	stGisIrTcr;
		GisProtocol::RecGisIrTsp	stGisIrTsp;
		GisProtocol::RecGisIrTep	stGisIrTep;
		GisProtocol::RecGisIrTce	stGisIrTce;
		GisProtocol::RecGisIrCcr	stGisIrCcr;
		GisProtocol::RecGisIrCsp	stGisIrCsp;
		GisProtocol::RecGisIrCep	stGisIrCep;
		GisProtocol::RecGisIrCce	stGisIrCce;
		GisProtocol::RecGisIrJcr	stGisIrJcr;
		GisProtocol::RecGisIrJce	stGisIrJce;
		GisProtocol::RecGisEqtCtrl	stGisEqtCtrl;
		GisProtocol::RecGisPpFir	stGisPpFir;
		GisProtocol::RecGisPpLus	stGisPpLus;

		GisProtocol::SendGisInitial	stInitZone;

	private:
		bool IsDigit(const char * sEqtID);
		bool bTASnapshotReceived;
};

#endif // !defined(AFX_GLOBEVAR_H__D0756058_3361_402C_9ED6_F21E056BF4D4__INCLUDED_)
