// IRHandling.h: interface for the CIRHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_IRHANDLING_H__22BB6DD6_BB10_4323_9BF0_ECE18CE2FD2E__INCLUDED_)
#define AFX_IRHANDLING_H__22BB6DD6_BB10_4323_9BF0_ECE18CE2FD2E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxtempl.h>
#include "CorbaIwClient.h"
#include "IWErrorLog.h"

enum IW_IR_TYPE
{
	EXPRESSWAY=0,
	TUNNEL,
	ARTERIAL,
	EMAS_ARTERIAL
};

enum JunctionType;
class CIRDataBase;
class CIRDataAccident;
class CIRDataUnattendedVehicle;
class CIRDataDiversion;
class CIRDataMiscellaneous;
class CIRDataSlowTraffic;
class CIRDataRoadBlock;
class CIRDataObstacle;
class CIRDataWeather;
class CIRDataVehicleBreakdown;
class CIRDataRoadWork;
class CIRDataFire;
class CIRDataPlantFailure;
class CIRDataReverseFlow;
class CIWApp;
class CElsAllView;
class CElsListView;
class CIRHandling
{
	public:
		static void WriteToLogFile(CIRDataBase *pIrIncident);
		CString sRoadName;
		bool IsKPEIR(CString strRoadName);

		void UpdateIROpen(long  ir_id);

		void SetAutoRelatedIR(CString IR_ID,CString Type);

		bool IsIROpened(long ir_id);
		static CString GetEntranceExitDesc(CString obj_id);
		BOOL Get_Hist_IP_List(long nIR_ID);
		void IPWithGlideCmd(itransport::IP_WithGlideCmd ip_with_glide);
		CString GetVeriStateDesc(unsigned short state_id);

		CString GetIRTypeDesc(unsigned short ir_type_id);

		bool IsDigit(const char * can_char);
		CString GetExpresswayLocationCode(int nCode);
		int GetSourceID(CString sSource);
		CString GetLocationCode(int nCode);
		CString GetEALocationCode(int nCode);
		CString GetJunctionLocationCode(int nCode);
		int GetVeriID(CString sDesc);
		CString GetVeriDesc(int nID);
		CString GetEntranceDesc(CString sName);
		CString GetExitDesc(CString sExit);
		CString GetSourceDesc(int nID);
		CString GetDirDesc(CString sDir, CString sEway);
		void UpdateELS_AP(CElsAllView * elsAllView,
				long ir_id,
				long els_id,
				long ap_id,
				const itransport::APCmdList & _cmd_list,
				int nAP);

		BOOL IP_Manual(long ir_id, bool bStopIP);

		BOOL Get_IPCmdList(LPVOID pEls4,long ir_id, long ip_id);

		BOOL Get_APCmdList(LPVOID pEls4, long ir_id, long ap_id1, long ap_id2);

		void AddIrWindow(HANDLE);
		UINT GetNoOpenIrWindow();
		BOOL Activate_AP(long ir_id,
				long ap_id1,
				long ap_id2
				);

		BOOL Activate_IP(long ir_id,
				long ip_id
				);

		BOOL Reload_IP(LPVOID pEls4,
				long ir_id,
				long ip_id
				);

		BOOL Reload_AP(LPVOID pEls4,
				long ir_id,
				long ap_id1,
				long ap_id2
				);

		void UpdateIP(long ir_id, long ip_id,const itransport::IPCmdList& _cmd_list,long glide_flag);
		void UpdateAP(long ir_id,
				long els_id1, long ap_id1, const itransport::APCmdList & _cmd_list1,
				long els_id2, long ap_id2, const itransport::APCmdList & _cmd_list2);
		long ViewIR(const char *user_id, long IR_ID, const char * monitor_ID);
		void ReloadIRList();

		static BOOL IsIrExpressway(int elsType);
		static BOOL IsIrTunnel(int elsType);
		static BOOL IsIrArterial(int elsType);
		static BOOL IsIrEA(int elsType);
		static BOOL IsRoadShoulderEnabled(CString elsRoadName);
		static BOOL IsIrJunction(int elsType);
		static BOOL IsIrAccident(int elsType);
		static BOOL IsIrRoadworks(int elsType);
		static BOOL IsIrUnattendedVeh(int elsType);
		static BOOL IsIrVehBreakdown(int elsType);
		static BOOL IsIrObstacles(int elsType);
		static BOOL IsIrSlowTraffic(int elsType);
		static BOOL IsIrWeather(int elsType);
		static BOOL IsIrRoadBlock(int elsType);
		static BOOL IsIrDiversion(int elsType);
		static BOOL IsIrMiscellaneous(int elsType);
		static BOOL IsIrPlantFailure(int elsType);
		static BOOL IsIrFire(int elsType);
		static BOOL IsIrReverseFlow(int elsType);

		// Added by SY, modified by Leong on 30/10
		static UINT WriteVehCategoryType(LPVOID	pParam);
		static UINT WriteWeatherDetailType(LPVOID	pParam);
		static UINT WriteWeatherEventType(LPVOID	pParam);
		static UINT WriteOpinionType(LPVOID	pParam);
		static UINT WriteVisibilityType(LPVOID	pParam);
		static UINT WriteBreakdnType(LPVOID	pParam);
		static UINT WriteTrafficStateType(LPVOID	pParam);
		static UINT WriteObstacleType(LPVOID	pParam);
		static UINT WriteRoadWorkType(LPVOID	pParam);
		static UINT WritePartnerType(LPVOID	pParam);
		static UINT WriteDangerType(LPVOID	pParam);
		static UINT WriteTowingType(LPVOID	pParam);
		static UINT WriteRoadStateType(LPVOID	pParam);
		static UINT	WriteAccidentType(LPVOID	pParam);
		static UINT WriteSourceType(LPVOID	pParam);
		// Added by SY

		void InsertIRKey(itransport::IRKeyStruct irKey);
		void UpdateIRSpeed(itransport::IRSpeedSeq irSpeedList);
		BOOL GetIR(itransport::Itpt_IR_var  ret_IR,  short bEditable);
		BOOL GetJunctionIR(itransport::Itpt_IR_Seq_var&  ret_IR_list,  short bEditable, CString type);
		BOOL CO_Get_IR(long nIR_ID);
		BOOL Get_IP_List(long nIR_ID);
		BOOL GetAPList(long nIR_ID);

		BOOL GetCurrentIRUser(CString current_userid,int irID, LPVOID pData_userid, LPVOID pData_iwid);
		void AnticipatedTimer(itransport::IRKeyStruct irKey);
		void ReloadIRLabelBuffer(itransport::IrLabelGeneralStruct ir_gen);
		long GetCurrentIRList(CElsListView* view);
		BOOL GetIRSpeed(long ir_id, double &ir_speed, CString&ir_type);
		void ClosureIR(itransport::IRKeyStruct irKey);

		BOOL GetHistIRList(long start_date, long end_date, itransport::Itpt_IR_Seq_var &pDataList);
		BOOL GetHistIR(CString sUserID, long lIRID, itransport::Itpt_IR_var &pData);
		BOOL GetHistJunctionIR(CString sUserID, long lIRID, itransport::Itpt_IR_Seq_var &pData);

		BOOL GetIR_His(itransport::Itpt_IR ret_IR, short bEditable);
		BOOL UpdateHistIRComment(itransport::HistIRCommentsStruct hist_ir_comment);
		BOOL UpdateHistIR(CString UserId, CIRDataBase *pIrIncident);
		BOOL UpdateHistJunctionIR(JunctionType junctionType, CString UserId, CIRDataBase *pIrIncident1, CIRDataBase *pIrIncident2, CIRDataBase *pIrIncident3, CIRDataBase *pIrIncident4);

		void GetSplitStrArray(CStringArray &array, CString sData,CString sSplitFlag); // ver 6.33
		void GetCommentsArray(CStringArray &array, CString sData); // ver 6.36

		int SendIR(CString UserId,CIRDataBase *pIrIncident,bool bCloseIR);
		int SendJunctionIR(JunctionType junctionType,
				CString UserId, CIRDataBase *pIrIncident1,
				CIRDataBase *pIrIncident2, CIRDataBase *pIrIncident3,
				CIRDataBase *pIrIncident4, bool bCloseIR);

		void ClearIR_FromList(itransport::IRKeyStruct irKey);
		void ReleaseIR(const char * user_id, long ir_id);
		void IR_Finish(long ir_id);

		void IR_RemoveFromWeb(long ir_id);
		void IR_Delete(long ir_id);

		void GetIRLabelData();

		CElsAllView * FindIRWindow(long ir_id);

		CIRHandling();
		virtual ~CIRHandling();

		CCorbaIwClient *pCorbaClient;

		struct IrAccidentStruct
		{
			short ACC_TYPE_ID;
			CString ACC_TYPE_DESC;
			short DISP_SEQ;
		};

		struct IrTypeStruct
		{
			short TYPE_ID;
			CString TYPE_DESC;
		};

		struct  IrDirStruct
		{
			short DIR_ID;
			CString EWAY_NAME;
			CString DIR_DESC;
		};

		struct  IrLocTypeStruct
		{

			short LOC_TYPE_ID;
			CString LOC_TYPE_DESC;
		};

		struct  IrLocCodeStruct
		{
			short LOC_CODE_ID;
			short LOC_TYPE_ID;
			CString LOC_CODE_DESC;
		};

		struct  IrEntranceStruct
		{
			CString ENTRANCE_CODE;
			CString ENTRANCE_NAME;
			CString EWAY_LAB;
			short DIR;
			//short DISP_SEQ;	//*YL*
			float	KM_MARK;	//*YL*
		};

		struct  IrExitStruct
		{
			CString EXIT_CODE;
			CString EXIT_NAME;
			CString EWAY_LAB;
			short DIR;
			//short DISP_SEQ;	//*YL*
			float	KM_MARK;	//*YL*
			//	private:
			//		void GetVeriStatusData();
		};

		struct  IrVeriStateStruct
		{
			short VERI_STATE_ID;
			CString VERI_STATE_DESC;
		};

		struct  IrLaneBlkStruct
		{
			short LANE_BLOCKAGE_ID;
			CString LANE_BLOCKAGE_DESC;
		};

		struct  IrSourceStruct
		{
			short SOURCE_ID;
			CString SOURCE_DESC;
			short DISP_SEQ;
		};

		struct  IrRoadStateStruct
		{
			short ROAD_STATE_ID;
			CString ROAD_STATE_DESC;
			short DISP_SEQ;
		};

		struct  IrTowingTypeStruct
		{

			short TOWING_TYPE_ID;
			CString TOWING_TYPE_DESC;
			short DISP_SEQ;
		};

		struct  IrDangerTypeStruct
		{
			short DANGER_TYPE_ID;
			CString DANGER_TYPE_DESC;
			short DISP_SEQ;
		};

		struct  IrPartnerTypeStruct
		{
			short PARTNER_TYPE_ID;
			CString PARTNER_TYPE_DESC;
			short DISP_SEQ;
		};

		struct  IrRdwkTypeStruct
		{
			short RDWK_TYPE_ID;
			CString RDWK_TYPE_DESC;
			short DISP_SEQ;
		};

		struct  IrTpClearanceStruct
		{
			short TP_CLEARANCE_ID;
			CString TP_CLEARANCE_DESC;
			short DISP_SEQ;
		};

		struct  IrPlantFailureStruct
		{
			short Failure_TYPE_ID;
			CString TYPE_DESC;
		};

		struct  IrObstacleTypeStruct
		{
			short OBSTACLE_TYPE_ID;
			CString OBSTACLE_TYPE_DESC;
			short DISP_SEQ;
		};

		struct  IrTrafficStateStruct
		{
			short TRAFFIC_STATE_ID;
			CString TRAFFIC_STATE_DESC;
			short DISP_SEQ;
		};

		struct  IrBrkdnTypeStruct
		{
			short BREAKDOWN_TYPE_ID;
			CString BREAKDOWN_TYPE_DESC;
			short DISP_SEQ;
		};

		struct  IrVisibilityStruct
		{
			short VISIBILITY_ID;
			CString VISIBILITY_DESC;
			short DISP_SEQ;
		};

		struct  IrOpinionStruct
		{
			short OPINION_ID;
			CString OPINION_DESC;
			short DISP_SEQ;
		};

		struct  IrWeatherEventStruct
		{
			short WEATHER_EVENT_ID;
			CString WEATHER_EVENT_DESC;
			short DISP_SEQ;
		};

		struct  IrWeatherDetailStruct
		{
			short WEATHER_DETAIL_ID;
			short WEATHER_EVENT_ID;
			CString WEATHER_DETAIL_DESC;
			short DISP_SEQ;
		};

		struct  IrTemApStatusStruct
		{
			short TEM_AP_STATUS_ID;
			CString TEM_AP_STATUS_DESC;
		};

		struct  IrVehCateStruct
		{
			short VEH_CATE_ID;
			CString VEH_CATE_DESC;
			short TOW_FLAG;
			short DISP_SEQ;
		};

		struct IrMiscSituationStruct		//WangDa added for MCE version
		{
			short SOURCE_ID;
			CString SOURCE_DESC;
			short DISP_SEQ;
		};

		struct  CCM_structIPCmd
		{
			long cmd_id;
			CString sys_id;
			CString eqt_ctrl_type;
			CString eqt_site_id;
			CString cmd_parameter_list;
			CString eqt_ope_status;
			CString eqt_tagging_status;
			CString cmd_status;
			char    First_Char;
			char    Second_Char;

			long  ack; // added for persistency
		};

		struct  CCM_structAPCmd
		{
			CString cmd_id;
			CString req_id; // special for emas
			CString sys_id;
			CString eqt_ctrl_type;
			CString eqt_site_id;
			CString cmd_parameter_list;
			CString eqt_ope_status;
			CString eqt_tagging_status;
			CString cmd_status;
			char    First_Char;
			char    Second_Char;
			int     nAP; //whether belong to AP1 or AP2
		};

		CArray<CCM_structIPCmd, CCM_structIPCmd> active_ip_list;

		CArray<CCM_structAPCmd, CCM_structAPCmd> active_ap_list1;
		CArray<CCM_structAPCmd, CCM_structAPCmd> active_ap_list2;

		// Label Buffer
		CArray<itransport::Eway_Ent_Ext_Desc, itransport::Eway_Ent_Ext_Desc> IrExtEntranceBuffer;
		CArray<IrTypeStruct, IrTypeStruct> IrTypeBuffer;
		CArray<IrDirStruct, IrDirStruct> IrDirBuffer;
		CArray<IrLocTypeStruct, IrLocTypeStruct> IrLocTypeBuffer;
		CArray<IrLocCodeStruct, IrLocCodeStruct> IrLocCodeBuffer;
		CArray<IrEntranceStruct, IrEntranceStruct> IrEntBuffer;
		CArray<IrExitStruct, IrExitStruct> IrExitBuffer;
		CArray<IrVeriStateStruct, IrVeriStateStruct> IrVeriStateBuffer;
		CArray<IrLaneBlkStruct, IrLaneBlkStruct> IrLaneBlkBuffer;
		CArray<IrSourceStruct, IrSourceStruct> IrSourceBuffer;
		CArray<IrAccidentStruct, IrAccidentStruct> IrAccTypeBuffer;
		CArray<IrRoadStateStruct, IrRoadStateStruct> IrRoadStateBuffer;
		CArray<IrTowingTypeStruct, IrTowingTypeStruct> IrTowingTypeBuffer;
		CArray<IrDangerTypeStruct, IrDangerTypeStruct> IrDangerTypeBuffer;
		CArray<IrPartnerTypeStruct, IrPartnerTypeStruct> IrPartnerTypeBuffer;
		CArray<IrRdwkTypeStruct, IrRdwkTypeStruct> IrRdwkTypeBuffer;
		CArray<IrTpClearanceStruct, IrTpClearanceStruct> IrTpClearanceBuffer;
		CArray<IrObstacleTypeStruct, IrObstacleTypeStruct> IrObstacleTypeBuffer;
		CArray<IrTrafficStateStruct, IrTrafficStateStruct> IrTrafficStateBuffer;
		CArray<IrBrkdnTypeStruct, IrBrkdnTypeStruct> IrBrkdnTypeBuffer;
		CArray<IrVisibilityStruct, IrVisibilityStruct> IrVisibilityBuffer;
		CArray<IrOpinionStruct, IrOpinionStruct> IrOpinionBuffer;
		CArray<IrWeatherEventStruct, IrWeatherEventStruct> IrWeatherEventBuffer;
		CArray<IrWeatherDetailStruct, IrWeatherDetailStruct> IrWeatherDetailBuffer;
		CArray<IrTemApStatusStruct, IrTemApStatusStruct> IrTemApStatusBuffer;
		CArray<IrVehCateStruct, IrVehCateStruct> IrVehCatBuffer;
		CArray<IrMiscSituationStruct, IrMiscSituationStruct> IrMiscSituationBuffer;			//WangDa added for MCE version

		CArray<IrPlantFailureStruct, IrPlantFailureStruct> IrPlantFailureBuffer;
		// for KPE IR Plant Failure Label buffer 01/10/2005

		CArray<CCM_structIPCmd, CCM_structIPCmd> tempIPBuffer;

		CArray<HANDLE, HANDLE> active_ir_array;
	private:
		CIWApp *pApp;
		CMainFrame *pFrame;
		void GetExtEntranceData();
		long nCurrentIRID;
		CWinThread * pLoadIPListThread;
		static UINT LoadIPListThread(LPVOID pParam);
		// convert from pIrIncident --> tmpIR type
		void ConvertIRStructure(CIRDataBase *pIrIncident,itransport::Itpt_IR &tmpIR);
		void ConvertBackIRStructure(itransport::Itpt_IR &tmpIR, CIRDataBase *pIrIncident);
		void UpdateUIContents(CString sIR_Type,CIRDataBase *pIrIncident,itransport::Itpt_IR_var& ret_IR);
		void UpdateUIContentsJunctionIr(CString sIR_Type,CIRDataBase *pIrIncident,itransport::Itpt_IR_Seq_var& ret_IR);

		void GetUnattendedVehicle(CIRDataBase *pIrIncident, CIRDataUnattendedVehicle *pUnattended,itransport::Itpt_IR_var  ret_IR);
		void GetDiversion(CIRDataBase *pIrIncident, CIRDataDiversion *pDiversion,itransport::Itpt_IR_var  ret_IR);
		void GetMiscellaneous(CIRDataBase *pIrIncident, CIRDataMiscellaneous *pMisc,itransport::Itpt_IR_var  ret_IR);
		void GetSlowTraffic(CIRDataBase *pIrIncident, CIRDataSlowTraffic *pSlowTraffic,itransport::Itpt_IR_var  ret_IR);
		void GetRoadBlock(CIRDataBase *pIrIncident, CIRDataRoadBlock *pRoadBlock,itransport::Itpt_IR_var  ret_IR);
		void GetObstacle(CIRDataBase *pIrIncident, CIRDataObstacle *pObstacle,itransport::Itpt_IR_var  ret_IR);
		void GetWeather(CIRDataBase *pIrIncident, CIRDataWeather *pWeather,itransport::Itpt_IR_var  ret_IR);
		void GetVehicleBreakdown(CIRDataBase *pIrIncident, CIRDataVehicleBreakdown *pBreakdown,itransport::Itpt_IR_var  ret_IR);
		void GetRoadWork(CIRDataBase *pIrIncident, CIRDataRoadWork *pRoadwork,itransport::Itpt_IR_var  ret_IR);
		void GetAccident(CIRDataBase *pIrIncident, CIRDataAccident *pAccident,itransport::Itpt_IR_var  ret_IR);

		//For KPE IR 01/10/2005
		void GetFire(CIRDataBase *pIrIncident, CIRDataFire *pFire,itransport::Itpt_IR_var  ret_IR);
		void GetPlantFailure(CIRDataBase *pIrIncident, CIRDataPlantFailure *pPlantFailure,itransport::Itpt_IR_var  ret_IR);
		void GetReverseFlow(CIRDataBase *pIrIncident, CIRDataReverseFlow *pReverseFlow,itransport::Itpt_IR_var  ret_IR);

		//Overloaded methods
		void GetUnattendedVehicle(CIRDataBase *pIrIncident, CIRDataUnattendedVehicle *pUnattended,itransport::Itpt_IR&  ret_IR);
		void GetDiversion(CIRDataBase *pIrIncident, CIRDataDiversion *pDiversion,itransport::Itpt_IR&  ret_IR);
		void GetMiscellaneous(CIRDataBase *pIrIncident, CIRDataMiscellaneous *pMisc,itransport::Itpt_IR&  ret_IR);
		void GetSlowTraffic(CIRDataBase *pIrIncident, CIRDataSlowTraffic *pSlowTraffic,itransport::Itpt_IR&  ret_IR);
		void GetRoadBlock(CIRDataBase *pIrIncident, CIRDataRoadBlock *pRoadBlock,itransport::Itpt_IR&  ret_IR);
		void GetObstacle(CIRDataBase *pIrIncident, CIRDataObstacle *pObstacle,itransport::Itpt_IR&  ret_IR);
		void GetWeather(CIRDataBase *pIrIncident, CIRDataWeather *pWeather,itransport::Itpt_IR&  ret_IR);
		void GetVehicleBreakdown(CIRDataBase *pIrIncident, CIRDataVehicleBreakdown *pBreakdown,itransport::Itpt_IR&  ret_IR);
		void GetRoadWork(CIRDataBase *pIrIncident, CIRDataRoadWork *pRoadwork,itransport::Itpt_IR&  ret_IR);
		void GetAccident(CIRDataBase *pIrIncident, CIRDataAccident *pAccident,itransport::Itpt_IR&  ret_IR);
		void GetFire(CIRDataBase *pIrIncident, CIRDataFire *pFire,itransport::Itpt_IR&  ret_IR);
		void GetPlantFailure(CIRDataBase *pIrIncident, CIRDataPlantFailure *pPlantFailure,itransport::Itpt_IR&  ret_IR);
		void GetReverseFlow(CIRDataBase *pIrIncident, CIRDataReverseFlow *pReverseFlow,itransport::Itpt_IR&  ret_IR);

		void GetMainIR(CIRDataBase *pIrIncident,itransport::Itpt_IR_var&  ret_IR,  short bEditable);
		void GetMainIR(CIRDataBase *pIrIncident,itransport::Itpt_IR&  ret_IR,  short bEditable);
		void FillSingleIP(CElsAllView * elsAllView, itransport::IP_Struct aIP);
		void FillSingleAP(CElsAllView * elsAllView, itransport::AP_Struct aAP,int nAP);
		void Fill_IP_List(itransport::IP_Struct_List_var ip_list);
		void Fill_AP_List(itransport::AP_Struct_List_var ap_list1,itransport::AP_Struct_List_var ap_list2);

		void StoreToBuffer(itransport::IrWeatherEventStructSeq _val);
		void StoreToBuffer(itransport::IrWeatherDetailStructSeq _val);
		void StoreToBuffer(itransport::IrVisibilityStructSeq);
		void StoreToBuffer(itransport::IrVeriStateStructSeq);
		void StoreToBuffer(itransport::IrVehCateStructSeq);
		void StoreToBuffer(itransport::IrTrafficStateStructSeq);
		void StoreToBuffer(itransport::IrTpClearanceStructSeq);
		void StoreToBuffer(itransport::IrTowingTypeStructSeq);
		void StoreToBuffer(itransport::IrSourceStructSeq);
		void StoreToBuffer(itransport::IrRdwkTypeStructSeq);
		void StoreToBuffer(itransport::IrRoadStateStructSeq);
		void StoreToBuffer(itransport::IrPartnerTypeStructSeq);
		void StoreToBuffer(itransport::IrOpinionStructSeq);
		void StoreToBuffer(itransport::IrObstacleTypeStructSeq);

		void StoreToBuffer(itransport::IrPlantFailureStructSeq);

		void StoreToBuffer(itransport::IrLocTypeStructSeq);
		void StoreToBuffer(itransport::IrLocCodeStructSeq);
		void StoreToBuffer(itransport::IrLaneBlkStructSeq);
		void StoreToBuffer(itransport::IrTypeStructSeq);
		void StoreToBuffer(itransport::IrTemApStatusStructSeq);
		void StoreToBuffer(itransport::IrExitStructSeq);
		void StoreToBuffer(itransport::IrEntranceStructSeq);
		void StoreToBuffer(itransport::IrDirStructSeq);
		void StoreToBuffer(itransport::IrDangerTypeStructSeq);
		void StoreToBuffer(itransport::IrBrkdnTypeStructSeq);
		void StoreToBuffer(itransport::IrAccidentTypeStructSeq);
		void StoreToBuffer(itransport::IrMiscSituationStructSeq);			//WangDa added for MCE version
		void GetVehCateData();
		void GetIfmApStatus();
		void GetWeatherDetailData();
		void GetWeatherEventData();
		void GetOpinionData();
		void GetVisibilityData();
		void GetBreakDownData();
		void GetTrafficStateData();
		void GetObstacleData();

		void GetPlantFailureData();

		void GetTPClearanceData();
		void GetRoadWorkData();
		void GetPartenerData();
		void GetDangerData();
		void GetTowingData();
		void GetRoadStatusData();
		void GetAccidentTypeData();
		void GetSourceData();
		void GetLaneBLKData();
		void GetExitData();
		void GetEntranceData();
		void GetLocCodeData();
		void GetLocTypeData();
		void GetDirData();
		void GetIRTypeData();
		void GetVeriStatusData();
		void GetSituationData();		//WangDa added for MCE version

		::CORBA::Any_var LabelData;
		enum itransport::IR_Label irLabel;

	private:
		bool IsUserDO();
		bool IsZoneMatched(short zone_id);
		CIWErrorLog log;
		static CRITICAL_SECTION CriticalSection;
};

#endif // !defined(AFX_IRHANDLING_H__22BB6DD6_BB10_4323_9BF0_ECE18CE2FD2E__INCLUDED_)
