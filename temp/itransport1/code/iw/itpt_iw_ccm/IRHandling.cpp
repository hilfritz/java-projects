/******************************************************************************************/
/* 								IRHandling.cpp											  */
/*----------------------------------------------------------------------------------------*/
/*			This class is to implement IR Handling functions							  */
/*----------------------------------------------------------------------------------------*/
/* Authors : Yinghe
/* Created :
/* Midified time: 23/8/2003, 15:30														  */
/******************************************************************************************/
// IRHandling.cpp: implementation of the CIRHandling class.
//
// Modified by Yang xiaobo December 2005
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "IRHandling.h"
#include "Mainfrm.h"
#include "ElsListView.h"
#include "IRLabelCfg.h" // Leong HC - 30/10
#include "SvrConnectedSock.h"
#include "IRHis.h"
#include "IWErrorLog.h"
#include "Els3JunctionDlg.h"
#include "ElsAllView.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

CRITICAL_SECTION CIRHandling::CriticalSection;

const int TYPE_Accident = 0;
const int TYPE_RoadWork = 1;
// TYPE_Demonstration = 2; //removed
const int TYPE_VehicleBreakdown = 3;
const int TYPE_Weather = 4;
const int TYPE_Obstacle = 5;
//public static final int TYPE_StrayAnimal = 6; //removed
const int TYPE_RoadBlock = 7;
const int TYPE_SlowTraffic = 8;
const int TYPE_Miscellaneous = 9;
//public static final int TYPE_Undefined = 10; //removed
const int TYPE_Diversion = 11;
//public static final int TYPE_Deviation = 12; //removed
//public static final int TYPE_Convoy = 13; //removed
const int TYPE_UnattendedVehicle = 14;

///////////for KPE IR by yxb 01/10/2005

const int TYPE_Fire = 15;
const int TYPE_PlantFailure = 16;
const int TYPE_ReverseFlow = 17;

/////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////////////////////////////////

const long TIMEOUT_INTERVAL = 300000;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CIRHandling::CIRHandling()
	:nCurrentIRID(-1)
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	active_ip_list.RemoveAll();
	active_ir_array.RemoveAll();

	InitializeCriticalSection(&CriticalSection);
}

CIRHandling::~CIRHandling()
{
	IrTypeBuffer.RemoveAll();
	IrDirBuffer.RemoveAll();
	IrLocTypeBuffer.RemoveAll();
	IrLocCodeBuffer.RemoveAll();
	IrEntBuffer.RemoveAll();
	IrExitBuffer.RemoveAll();
	IrVeriStateBuffer.RemoveAll();
	IrLaneBlkBuffer.RemoveAll();
	IrSourceBuffer.RemoveAll();
	IrAccTypeBuffer.RemoveAll();
	IrRoadStateBuffer.RemoveAll();
	IrTowingTypeBuffer.RemoveAll();
	IrDangerTypeBuffer.RemoveAll();
	IrPartnerTypeBuffer.RemoveAll();
	IrRdwkTypeBuffer.RemoveAll();
	IrTpClearanceBuffer.RemoveAll();
	IrObstacleTypeBuffer.RemoveAll();
	IrTrafficStateBuffer.RemoveAll();
	IrBrkdnTypeBuffer.RemoveAll();
	IrVisibilityBuffer.RemoveAll();
	IrOpinionBuffer.RemoveAll();
	IrWeatherEventBuffer.RemoveAll();
	IrWeatherDetailBuffer.RemoveAll();
	IrTemApStatusBuffer.RemoveAll();
	IrVehCatBuffer.RemoveAll();

	IrExtEntranceBuffer.RemoveAll();

	IrPlantFailureBuffer.RemoveAll();
	IrMiscSituationBuffer.RemoveAll();			//WangDa added for MCE version
	active_ip_list.RemoveAll();
	tempIPBuffer.RemoveAll();
	active_ir_array.RemoveAll();

	DeleteCriticalSection(&CriticalSection);  // yxb 20/08/2005 memory leak
}

void CIRHandling::GetIRLabelData()
{
	GetAccidentTypeData();
	GetBreakDownData();
	GetDangerData();
	GetDirData();
	GetEntranceData();
	GetExitData();
	GetIfmApStatus();
	GetIRTypeData();
	GetLaneBLKData();
	GetLocCodeData();
	GetLocTypeData();
	GetObstacleData();
	GetOpinionData();
	GetPartenerData();
	GetRoadStatusData();
	GetRoadWorkData();
	GetSourceData();
	GetTowingData();
	GetTPClearanceData();
	GetTrafficStateData();
	GetVehCateData();
	GetVeriStatusData();
	GetVisibilityData();
	GetWeatherDetailData();
	GetWeatherEventData();
	GetExtEntranceData();

	GetPlantFailureData();
	GetSituationData();			//WangDa added for MCE version
}

void CIRHandling::GetSituationData()		//WangDa added for MCE version
{
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	itransport::IrMiscSituationStructSeq _IrSituationval;
	irLabel = itransport::ir_misc_situation;
	BOOL bResult(FALSE);
	
	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _IrSituationval);
				StoreToBuffer(_IrSituationval);
			}
			
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Situation data.");
				return;
			}
		}
	}
	
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Situation data.");
		return;
	}
}

void CIRHandling::GetIRTypeData()
{
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::IrTypeStructSeq _IrTypeval;
	irLabel = itransport::ir_type;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _IrTypeval);
				StoreToBuffer(_IrTypeval);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading IR Type data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading IR Type data.");
		return;
	}
}

void CIRHandling::GetDirData()
{
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::IrDirStructSeq _IrDirval;
	irLabel = itransport::ir_dir;
	BOOL bResult(FALSE);
	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _IrDirval);

				StoreToBuffer(_IrDirval);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Direction data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Direction data.");
		return;
	}
}

void CIRHandling::GetLocTypeData()
{
	itransport::IrLocTypeStructSeq _IrLocTypeval;
	irLabel = itransport::ir_loc_type;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _IrLocTypeval);
				StoreToBuffer(_IrLocTypeval);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Location Type data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Location Type data.");
		return;
	}
}

void CIRHandling::GetLocCodeData()
{
	itransport::IrLocCodeStructSeq _IrLocCodeval;
	irLabel = itransport::ir_loc_code;
	BOOL bResult(FALSE);

	try
	{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _IrLocCodeval);
				StoreToBuffer(_IrLocCodeval);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Location Code data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Location Code data.");
		return;
	}
}

void CIRHandling::GetEntranceData()
{
	itransport::IrEntranceStructSeq _val;
	irLabel = itransport::ir_ent;
	BOOL bResult(FALSE);
	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);

				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Entrance data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Entrance data.");
		return;
	}
}

void CIRHandling::GetExitData()
{
	itransport::IrExitStructSeq _val;
	irLabel = itransport:: ir_exit;
	BOOL bResult(FALSE);
	try {
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);

				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Exit data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Exit data.");
		return;
	}
}

void CIRHandling::GetVeriStatusData()
{
	itransport::IrVeriStateStructSeq _val;
	irLabel = itransport::ir_veri_state;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Veri Status  data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Veri Status  data.");
		return;
	}
}

void CIRHandling::GetLaneBLKData()
{
	itransport::IrLaneBlkStructSeq _val;
	irLabel = itransport::ir_lane_blk;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Lane BLK data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Danger data.");
		return;
	}
}

void CIRHandling::GetSourceData()
{
	itransport::IrSourceStructSeq _val;

	irLabel = itransport::ir_source;
	BOOL bResult(FALSE);
	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);

				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Source data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Source data.");
		return;
	}
}

void CIRHandling::GetAccidentTypeData()
{
	itransport::IrAccidentTypeStructSeq _Accidentval;
	irLabel = itransport::ir_acc_type;

	BOOL bResult(FALSE);

	try
	{
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		try{
			if (bResult)
			{
				itransport::_extract_from_any(LabelData, _Accidentval);

				StoreToBuffer(_Accidentval);
			}
		}

		catch(...){
			log.InsertExceptionError(_T(""), "Failed in loading Accident Type data.");
			return;
		}
	}

	catch(...){
		log.InsertExceptionError(_T(""), "Failed in loading Accident Type data.");

		return;
	}
}

void CIRHandling::GetRoadStatusData()
{
	itransport::IrRoadStateStructSeq _val;
	irLabel = itransport::ir_road_state;

	BOOL bResult(FALSE);
	try
	{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...){
				log.InsertExceptionError(_T(""), "Failed in loading  Road  Status  data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading  Road  Status  data.");
		return;
	}
}

void CIRHandling::GetTowingData()
{
	itransport::IrTowingTypeStructSeq _val;
	irLabel = itransport::ir_towing_type;
	BOOL bResult(FALSE);
	try
	{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Towing data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Towing data.");
		return;
	}
}

void CIRHandling::GetDangerData()
{
	itransport::IrDangerTypeStructSeq _val;
	irLabel = itransport::ir_danger_type;
	BOOL bResult(FALSE);

	try {
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try	{
				itransport::_extract_from_any(LabelData, _val);

				StoreToBuffer(_val);
			}

			catch(...){
				log.InsertExceptionError(_T(""), "Failed in loading Danger data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Danger data.");
		return;
	}
}

void CIRHandling::GetPartenerData()
{
	itransport::IrPartnerTypeStructSeq _val;
	irLabel = itransport::ir_partner_type;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Partner data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Partner data.");
		return;
	}
}

void CIRHandling::GetRoadWorkData()
{
	itransport::IrRdwkTypeStructSeq _val;
	irLabel = itransport::ir_rdwk_type;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading  Road  Work  data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading  Road  Work  data.");
		return;
	}
}

void CIRHandling::GetTPClearanceData()
{
	itransport::IrTpClearanceStructSeq _val;
	irLabel = itransport::ir_tp_clearance;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading  TP Clearance  data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading TP Clearance data.");
		return;
	}
}

void CIRHandling::GetObstacleData()
{
	itransport::IrObstacleTypeStructSeq _val;
	irLabel = itransport::ir_obstacle_type;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Obstacle data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Obstacle data.");
		return;
	}
}

void CIRHandling::GetPlantFailureData()
{
	itransport::IrPlantFailureStructSeq _val;
	irLabel = itransport::ir_plant_failure;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Plant Failure data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Plant Failure data.");
		return;
	}
}

void CIRHandling::GetTrafficStateData()
{
	itransport::IrTrafficStateStructSeq _val;
	irLabel = itransport:: ir_traffic_state;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}

			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading  Traffic State data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Traffic State  data.");
		return;
	}
}

void CIRHandling::GetBreakDownData()
{
	itransport::IrBrkdnTypeStructSeq _val;
	irLabel = itransport::ir_brkdn_type;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);

				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in Vehicle breakdown data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in Vehicle breakdown data.");
		return;
	}
}

void CIRHandling::GetVisibilityData()
{
	///////--------Visibility --------///////////////////////
	itransport::IrVisibilityStructSeq _val;
	irLabel = itransport::ir_visibility;
	BOOL bResult(FALSE);
	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Visibility data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Visibility data.");
		return;
	}
}

void CIRHandling::GetOpinionData()
{
	itransport::IrOpinionStructSeq _val;
	irLabel = itransport::ir_opinion;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Opinion data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Opinion data.");
		return;
	}
}

void CIRHandling::GetWeatherEventData()
{
	itransport::IrWeatherEventStructSeq _val;
	irLabel = itransport::ir_weather_event;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);
		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Weather Event data.");
				return;
			}
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Weather Event data.");
		return;
	}
}

void CIRHandling::GetWeatherDetailData()
{
	itransport::IrWeatherDetailStructSeq _val;
	irLabel = itransport::ir_weather_detail;
	BOOL bResult(FALSE);
	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Weather Detail data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Weather Detail Status data.");
		return;
	}
}

void CIRHandling::GetIfmApStatus()
{
	itransport::IrTemApStatusStructSeq _val;
	irLabel = itransport::ir_tem_ap_status;
	BOOL bResult(FALSE);

	try
	{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try
			{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""),
					   	"Failed in loading IfmAp Status data.");
				return;
			}
		}
		else
		{
			log.Error("CIRHandling::GetIfmApStatus()",
				   	"Failed to load ir_tem_ap_status");
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading IfmAp Status data.");
		return;
	}
}

void CIRHandling::GetVehCateData()
{
	itransport::IrVehCateStructSeq _val;
	irLabel = itransport::ir_veh_cate;
	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->GetLabelData(irLabel, LabelData);

		if (bResult)
		{
			try
			{
				itransport::_extract_from_any(LabelData, _val);
				StoreToBuffer(_val);
			}
			catch(...)
			{
				log.InsertExceptionError(_T(""), "Failed in loading Veh Cat  data.");
				return;
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Veh Cat data.");
		return;
	}
}

int CIRHandling::SendIR(CString UserId, CIRDataBase *pIrIncident, bool bCloseIR)
{
	itransport::Itpt_IR tmpIR;
	ConvertIRStructure(pIrIncident, tmpIR);

	int nIR_ID = pCorbaClient->CreateIR(UserId, tmpIR, pIrIncident->bCreateIR, bCloseIR);

	return nIR_ID;
}


int CIRHandling::SendJunctionIR(JunctionType junctionType,
		CString UserId, CIRDataBase *pIrIncident1,
		CIRDataBase *pIrIncident2, CIRDataBase *pIrIncident3,
		CIRDataBase *pIrIncident4, bool bCloseIR)
{
	itransport::Itpt_IR tmpIR1, tmpIR2, tmpIR3, tmpIR4;
	itransport::Itpt_IR_Seq_var ir_seq = new itransport::Itpt_IR_Seq;
	ir_seq->length(junctionType);
	switch (junctionType)
	{
		case CROSS_JUNCTION:
			ConvertIRStructure(pIrIncident4, (*ir_seq)[3]);
		case T_JUNCTION:
			ConvertIRStructure(pIrIncident3, (*ir_seq)[2]);
		case T_JUNCTION_SPECIAL:
			ConvertIRStructure(pIrIncident2, (*ir_seq)[1]);
		default:
			ConvertIRStructure(pIrIncident1, (*ir_seq)[0]);
	}

	int nIR_ID = pCorbaClient->SendJunctionIR(UserId, ir_seq, pIrIncident1->bCreateIR, bCloseIR);
	return nIR_ID;
}

long CIRHandling::GetCurrentIRList(CElsListView* view)
{
	log.Trace("CIRHandling::GetCurrentIRList()", "starts");
	long nIRCount(-1);
	long nIRSpeedCount(-1);
	int hiddenCnt = 0;
	CString strCount;

	try
	{
		if (pFrame->m_pIRListView == NULL)
			return -1;

		itransport::Itpt_IR_Seq_var IR_List;
		CCorbaIwClient *pCorbaClient;
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		BOOL bResult(FALSE);

		// for IR Speed List
		itransport::IRSpeedSeq_var IR_Speed_List;
		bResult = pCorbaClient->GetCurrentIRSpeedList(IR_Speed_List.out());
		if (bResult == TRUE)
		{
			IRSpeedListData ir_speed_item;
			nIRSpeedCount = IR_Speed_List->length();
			for (::CORBA::ULong i = 0; i <nIRSpeedCount; i++)
			{
				ir_speed_item.irId = IR_Speed_List[i].irId;
				ir_speed_item.speed = IR_Speed_List[i].speed;
				ir_speed_item.colorType = IR_Speed_List[i].colorType;
				
				view->UpdateIRSpeedBuffer(ir_speed_item);
			}
		}

		strCount.Format("%d", nIRSpeedCount);
		log.Message("CIRHandling::GetCurrentIRList()-speedCount", strCount);

		bResult = pCorbaClient->GetCurrentIRList(IR_List.out());
		// Call function successful
		if (bResult == TRUE)
		{
			IRListData ir_item;
			nIRCount = IR_List->length();
			for (::CORBA::ULong i = 0; i <nIRCount; i++)
			{
				ir_item.IR_ID = IR_List[i].irmain.IR_ID;
				ir_item.ELS_ID = IR_List[i].irmain.ELS_ID1;
				ir_item.Road_Name = IR_List[i].irmain.ROAD_NAME;
				ir_item.DIR = IR_List[i].irmain.DIR;
				ir_item.Important = IR_List[i].important;
				ir_item.Simulated = IR_List[i].irmain.simulated;
				ir_item.Start_Time = IR_List[i].irmain.START_TIME/1000;
				ir_item.End_Time = IR_List[i].irmain.END_TIME/1000;
				ir_item.State = IR_List[i].irmain.VERI_STATE;
				ir_item.Zone = IR_List[i].irmain.ZONE_ID;
				ir_item.IP_Status = IR_List[i].irmain.TEM_AP_STATUS;
				ir_item.DP_KM_MARK = IR_List[i].irmain.DN_POINT;

				ir_item.ELS_ID2 = IR_List[i].irmain.ELS_ID2;  /// for KPE 01/10/2005

				// data type is byte, stored in the database includes negative value
				if (ir_item.IP_Status > 128)
					ir_item.IP_Status = ir_item.IP_Status - 256;

				ir_item.Type = IR_List[i].irmain.TYPE;
				ir_item.LOC_CODE = IR_List[i].irmain.LOC_CODE;
				ir_item.LOC_TYPE = IR_List[i].irmain.LOC_TYPE;
				ir_item.LANE_BLOCKAGE = IR_List[i].irmain.LANE_BLOCKAGE;
				ir_item.displayIrId = IR_List[i].displayIrId;


				// 157 = 256 - 99
				// 246 = 256 - 10
				if ((ir_item.Zone >= 157) && (ir_item.Zone <= 246))
				{
					// For IR on CN between two EACs
					// The zone id will be like -89 (58-59)
					// So, choose login zone id which either 58 or 59

					vms::getConnectingEACZone(ir_item.Zone);
				}
				
				view->UpdateIRBuffer(ir_item);
				if (!view->FilterIRItem(ir_item))
					hiddenCnt++;

				pFrame->PostMessage(WM_UPDATE_ELS4D_IP_STATUS, ir_item.IR_ID, ir_item.IP_Status);

// 				CString sMsg;
// 				sMsg.Format("Index: %d, IR ID: %d, ITS IR ID1: %d, Road Name: %s, Zone ID: %d, IP Status: %d",
// 						i, ir_item.IR_ID, ir_item.ELS_ID, ir_item.Road_Name,
// 						ir_item.Zone, ir_item.IP_Status);
			}
		}

		strCount.Format("%d", nIRCount);
		log.Message("CIRHandling::GetCurrentIRList()-IRCount", strCount);
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::GetCurrentIRList(CElsListView* view)"), _T(""));
	}

	log.Trace("CIRHandling::GetCurrentIRList()", "ends");
	return nIRCount - hiddenCnt;
}

BOOL CIRHandling::GetIRSpeed(long ir_id, double &ir_speed, CString&ir_type)
{
	log.Trace("CIRHandling::GetIRSpeed()", "starts");
	BOOL bResult(FALSE);

	try
	{
		CCorbaIwClient *pCorbaClient;
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

		// for IR Speed List
		itransport::IRSpeed_var IR_Speed;
		bResult = pCorbaClient->GetCurrentIRSpeed(ir_id, IR_Speed.out());
		if (bResult == TRUE)
		{
			ir_speed = IR_Speed->speed;
			ir_type = IR_Speed->colorType;
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::GetIRSpeed(CElsListView* view)"), _T(""));
	}

	log.Trace("CIRHandling::GetIRSpeed()", "ends");
	return bResult;
}

BOOL CIRHandling::GetHistIRList(long start_date, long end_date, itransport::Itpt_IR_Seq_var &pDataList)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetHistIRList(start_date, end_date, pDataList.out()) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CIRHandling::GetHistIR(CString sUserID, long lIRID, itransport::Itpt_IR_var &pData)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetHistIR(sUserID, lIRID, pData.out()) == TRUE) {
		pData->irmain.VERI_STATE = 4;
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CIRHandling::GetHistJunctionIR(CString sUserID, long lIRID, itransport::Itpt_IR_Seq_var &pData)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetHistJunctionIR(sUserID, lIRID, pData.out()) == TRUE) {
		for (::CORBA::ULong i = 0; i < pData->length(); ++i)
			pData[i].irmain.VERI_STATE = 4;
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CIRHandling::UpdateHistIRComment(itransport::HistIRCommentsStruct hist_ir_comment)
{
	long ir_id = hist_ir_comment.ir_id;
	CString sComments = hist_ir_comment.comments;

	try
	{
		if (pFrame->m_pIRHis == NULL)
			return FALSE;

		CIRHis *pView = (CIRHis*) (pFrame->m_pIRHis)->GetActiveView();

		if (pView != NULL)
			pView->UpdateHistIRComments(ir_id, sComments);	//*YL*
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("ir id: %d ", ir_id);
		log.InsertExceptionError(_T("CIRHandling::UpdateHistIRComment"), sMsg + sComments);
	}
	return TRUE;
}

BOOL CIRHandling::GetIR_His(itransport::Itpt_IR ret_IR, short bEditable)
{
	CString sUserID;
	sUserID = pFrame->m_Globe.sCurrentUserID;
	if ((ret_IR.irmain.LOC_TYPE == EMAS_ARTERIAL)
			&& (ret_IR.irmain.LOC_CODE == 3)//EA Junction
	   )
	{
		itransport::Itpt_IR_Seq_var IR_List;
		BOOL bResult = pCorbaClient->GetHistJunctionIR(sUserID, ret_IR.irmain.IR_ID, IR_List.out());

		if (bResult == FALSE)
		{
			return FALSE;
		}
		else
		{
			if (!GetJunctionIR(IR_List, bEditable, "History"))
				return FALSE;
		}
		return TRUE;
	}
	else //Normal IR
	{
		CIRDataBase *pIrIncident = new CIRDataBase();

		itransport::Itpt_IR_var pIR = &ret_IR;

		GetMainIR(pIrIncident, pIR, bEditable);

		UpdateUIContents(_T("History"), pIrIncident, pIR);
		pIR._retn();
		delete pIrIncident;
		return 1;
	}
}

BOOL CIRHandling::CO_Get_IR(long nIR_ID)
{
	CIWErrorLog log;
	log.Message("CIRHandling::CO_Get_IR()", "Starts");
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	itransport::Itpt_IR_var ret_IR;
	itransport::Itpt_IR_Seq_var IR_List;

	BOOL bResult(FALSE);
	unsigned char bEditable;

	// determine if the ir window is opened or not.
	bool opened = IsIROpened(nIR_ID);
	if (opened == true)
		return TRUE;

	CString sUserID;
	sUserID = pFrame->m_Globe.sCurrentUserID;

	bResult = pCorbaClient->GetIR(sUserID, nIR_ID, ret_IR.out(), bEditable);
	//Failed to retrieve IR
	if (bResult == FALSE)
	{
		AfxMessageBox("Failed to retrieve IR");
		log.Message("CIRHandling::CO_Get_IR()", "Failed to retrieve IR");
		return FALSE;
	}
	else
	{
		if ((ret_IR->irmain.LOC_TYPE == EMAS_ARTERIAL)
				&& (ret_IR->irmain.LOC_CODE == 3)//EA Junction
		   )
		{
			bResult = pCorbaClient->GetJunctionIR(sUserID, nIR_ID, IR_List.out(), bEditable);
			if (bResult == FALSE)
			{
				AfxMessageBox("Failed to retrieve junction IR!");
				return FALSE;
			}
			else
			{
				if (!GetJunctionIR(IR_List, bEditable, "Current"))
					return FALSE;
			}
		}
		else
		{
			GetIR(ret_IR, bEditable);
		}
	}

	log.Message("CIRHandling::CO_Get_IR()", "Ends");
	return TRUE;
}

BOOL CIRHandling::GetAPList(long nIR_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	itransport::AP_Struct_List_var ap_list1, ap_list2;

	BOOL bResult(FALSE);
	CString sUserID;

	sUserID = pFrame->m_Globe.sCurrentUserID;

	bResult = pCorbaClient->GetAPList(sUserID, nIR_ID, ap_list1.out(), ap_list2.out());

	if (bResult == FALSE) // Failed in retrieving the IR
	{
		return FALSE;
	}

	else
	{
		Fill_AP_List(ap_list1, ap_list2);
	}

	return TRUE;
}

BOOL CIRHandling::Get_IP_List(long nIR_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	itransport::IP_Struct_List_var ip_list;

	BOOL bResult(FALSE);
	CString sUserID;
	sUserID = pFrame->m_Globe.sCurrentUserID;

	bResult = pCorbaClient->GetIPList(sUserID, nIR_ID, ip_list.out());

	if (bResult == FALSE) // Failed in retrieving the IR
	{
		return FALSE;
	}

	else
	{
		Fill_IP_List(ip_list);
	}

	return TRUE;
}

BOOL CIRHandling::Get_Hist_IP_List(long nIR_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	itransport::IP_Struct_List_var ip_list;

	BOOL bResult(FALSE);
	CString sUserID;
	sUserID = pFrame->m_Globe.sCurrentUserID;

	bResult = pCorbaClient->GetHistIPList(sUserID, nIR_ID, ip_list.out());

	if (bResult == FALSE) // Failed in retrieving the IR
	{
		return FALSE;
	}

	else
	{
		Fill_IP_List(ip_list);
	}

	return TRUE;
}

BOOL CIRHandling::GetIR(itransport::Itpt_IR_var  ret_IR, short bEditable)
{
	CIWErrorLog log;
	log.Trace("CIRHandling::GetIR()", "Starts");
	log.Trace("IR ID = " + StringUtil::toString(ret_IR->irmain.IR_ID), "");
	log.Trace("Nb of veh  = " + StringUtil::toString(ret_IR->nbOfVeh), "");
	CIRDataBase *pIrIncident = new CIRDataBase();

	GetMainIR(pIrIncident, ret_IR, bEditable);
	UpdateUIContents(_T("Current"), pIrIncident, ret_IR);
	delete pIrIncident;
	log.Trace("CIRHandling::GetIR()", "Ends");
	return 1;
}

static bool JunctionIrLengthValid(int length)
{
	return ((length <= 4) && (length >= 1));
}

BOOL CIRHandling::GetJunctionIR(itransport::Itpt_IR_Seq_var&  ret_IR_list,  short bEditable, CString type)
{
	CIWErrorLog log;
	log.Trace("CIRHandling::GetJunctionIR()", "Starts");
	CIRDataBase irIncident;
	itransport::Itpt_IR ir_main, ir_sub_1, ir_sub_2, ir_sub_3;
	try {
		int length = ret_IR_list->length();
		if (!JunctionIrLengthValid(length))
		{
			CIWErrorLog log;
			log.Error("CIRHandling::GetJunctionIR()", "ret_IR_list's length = " + StringUtil::toString(length) + " is invalid");
			AfxMessageBox("Invalid junction IR. Length = " + StringUtil::toString(length));
			return FALSE;
		}
		ir_main = (*ret_IR_list)[0];

		for (int i = 1; i <= length; ++i) {
			log.Trace("" ,"IR ID " + StringUtil::toString(i) +" = " + StringUtil::toString((*ret_IR_list)[i-1].irmain.IR_ID)
					+ "; display ir id = " + StringUtil::toString((*ret_IR_list)[i-1].displayIrId)
					+ "; congestion end pt = " + StringUtil::toString((*ret_IR_list)[i-1].irmain.Q_END_POINT));
		}

		GetMainIR(&irIncident, ir_main, bEditable);
		UpdateUIContentsJunctionIr(type, &irIncident, ret_IR_list);
		log.Trace("CIRHandling::GetJunctionIR()", "Ends");
		return TRUE;
	}
	catch (...)
	{
		log.InsertExceptionError("CIRHandling::GetJunctionIR()", "Failed to retrieve junction IR");
		log.Trace("CIRHandling::GetJunctionIR()", "Ends");
		return FALSE;
	}
}

void CIRHandling::UpdateIROpen(long  ir_id)
{
	try
	{
		if (pFrame == NULL)
			return;

		if (pFrame->IsMainFrameVisible() == false)
			return;

		if (pFrame->m_pIRListView == NULL)
			return;

		CElsListView *pView = (CElsListView*)(pFrame->m_pIRListView)->GetActiveView();
		if(pView!=NULL)
		{
			pView->UpdateIRItemColor(ir_id);
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::UpdateIROpen"), "Failed in UpdateIROpen");
		return;
	}
}

void CIRHandling::UpdateIRSpeed(itransport::IRSpeedSeq irSpeedList)
{
	CIWErrorLog log;
	IRSpeedListData  IrSpeedListData;
	CString strMsg;
	int i, nSize = irSpeedList.length();

	if (pFrame == NULL)
		return;
	
	if (pFrame->IsMainFrameVisible() == false)
		return;
	
	if (pFrame->m_pIRListView == NULL)
		return;
	
	CElsListView *pView = (CElsListView*)(pFrame->m_pIRListView)->GetActiveView();
	if(pView!=NULL)
	{
		for (i=0;i<nSize;i++)
		{
			IrSpeedListData.irId = irSpeedList[i].irId;
			IrSpeedListData.speed = irSpeedList[i].speed;
			IrSpeedListData.colorType = irSpeedList[i].colorType;

			pView->UpdateIRSpeedBuffer(IrSpeedListData);

		}	
	}
}

void CIRHandling::InsertIRKey(itransport::IRKeyStruct irKey)
{
	try
	{
		IRListData  IrListData;
		IrListData.IR_ID = irKey.IR_ID;
		IrListData.ELS_ID = irKey.els_id1;
		IrListData.ELS_ID2 = irKey.els_id2;   //01/10/2005 for KPE interface. by yxb
		IrListData.Road_Name = irKey.ROAD_NAME;
		IrListData.DIR = irKey.DIR;
		IrListData.Simulated = irKey.SIMULATED;
		IrListData.Important = irKey.IMPORTANT;
		IrListData.State = irKey.STATE;
		IrListData.Type = irKey.TYPE;
		IrListData.IP_Status = irKey.IP_STATUS;
		IrListData.Zone      = irKey.ZONE_ID;
		IrListData.DP_KM_MARK = irKey.DP_KM_MARK;
		IrListData.Start_Time = irKey.START_TIME/1000;
		IrListData.LOC_CODE   = irKey.LOC_CODE;
		IrListData.LOC_TYPE   = irKey.LOC_TYPE;
		IrListData.LANE_BLOCKAGE = irKey.LANE_BLOCKAGE;
		IrListData.displayIrId = irKey.displayIrId;
		IrListData.congEndLocation = irKey.congEndLocation;		//WangDa added for MCE version

		// 157 = 256 - 99
		// 246 = 256 - 10
		if ((IrListData.Zone >= 157) && (IrListData.Zone <= 246))
		{
			// For IR on CN between two EACs
			// The zone id will be like -89 (58-59)
			// So, choose login zone id which either 58 or 59

			vms::getConnectingEACZone(IrListData.Zone);
		}
		
		//////////////////////////////////////////////////////////////////////////
		// Write log File
		//////////////////////////////////////////////////////////////////////////

		CString sMsg;
		sMsg.Format("IR ID: %d, ITS IR ID1: %d, Road Name: %s, Zone ID: %d, Important = %s, DisplayIrId = %d", 
				IrListData.IR_ID, IrListData.ELS_ID, IrListData.Road_Name,
				IrListData.Zone, IrListData.Important?"true":"false", 
				IrListData.displayIrId);
		log.InsertLog(_T("IR"), _T("Insert IR Key from oie--> "), sMsg);

		//	IrListData.End_Time   = irKey.END_

		if (pFrame == NULL)
			return;

		if (pFrame->IsMainFrameVisible() == false)
			return;

		pFrame->PostMessage(WM_UPDATE_ELS4D_IP_STATUS, IrListData.IR_ID, IrListData.IP_Status);

		if (pFrame->m_pIRListView == NULL)
			return;

		CElsListView *pView = (CElsListView*)(pFrame->m_pIRListView)->GetActiveView();
		if(pView!=NULL)
		{
			CIWErrorLog log;
			pView->UpdateIRBuffer(IrListData);

			// Update the IR List
			pView->FilterIRItem(IrListData);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::InsertIRKey"), "Failed in Insert IR Key");
		return;
	}
}

void CIRHandling::ReleaseIR(const char * user_id, long ir_id)
{
	try {
		CCorbaIwClient *pCorbaClient;
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

		pCorbaClient->ReleaseIR(user_id, ir_id);
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::ReleaseIR"), "Faileded ");
		return;
	}
}

//////////////////ver 6.30 COR////////////////////
BOOL CIRHandling::GetCurrentIRUser(CString current_userid, int irID, LPVOID pData_userid, LPVOID pData_iwid)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	//pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	//::CORBA::String_var def_msg;
	::CORBA::String_var user_id;
	::CORBA::String_var iw_id;

	if (pCorbaClient->GetCurrentIRUser(current_userid, irID, user_id, iw_id) == TRUE) {
		CString *sTmp_user;
		sTmp_user = (CString *)pData_userid;
		*sTmp_user = user_id;

		CString *sTmp_iw;
		sTmp_iw = (CString *)pData_iwid;
		*sTmp_iw = iw_id;
		return TRUE;
	}
	else {
		return FALSE;
	}
}

void CIRHandling::ClosureIR(itransport::IRKeyStruct irKey)
{
	try
	{
		IRListData  IrListData;
		IrListData.IR_ID = irKey.IR_ID;
		IrListData.ELS_ID = irKey.els_id1;
		IrListData.ELS_ID2 = irKey.els_id2;   //01/10/2005 for KPE interface. by yxb
		IrListData.Road_Name = irKey.ROAD_NAME;
		IrListData.Simulated = irKey.SIMULATED;
		IrListData.State = irKey.STATE;
		IrListData.Type = irKey.TYPE;
		IrListData.IP_Status = irKey.IP_STATUS;
		IrListData.Zone      = irKey.ZONE_ID;
		IrListData.DP_KM_MARK = irKey.DP_KM_MARK;
		IrListData.Start_Time = irKey.START_TIME/1000;
		IrListData.LOC_CODE   = irKey.LOC_CODE;
		IrListData.LOC_TYPE   = irKey.LOC_TYPE;
		IrListData.LANE_BLOCKAGE = irKey.LANE_BLOCKAGE;
		IrListData.displayIrId = irKey.displayIrId;
		IrListData.DIR = irKey.DIR;			//WangDa added to fix bug

		// ITPT ToDo: wait for confirm if End Time is  required. 2003/11/03
		//////////////////////////////////////////////////////////////////////////
		// Write log File
		//////////////////////////////////////////////////////////////////////////

		CString sMsg;
		sMsg.Format("IR ID: %d, ITS IR ID1: %d, Road Name: %s, Zone ID: %d, State: %d",
				IrListData.IR_ID, IrListData.ELS_ID, IrListData.Road_Name,
				IrListData.Zone, IrListData.State);
		log.InsertLog(_T("IR"), _T("Insert IR ClosureIR from oie--> "), sMsg);

		//	IrListData.End_Time   = irKey.END_

		if (pFrame == NULL)
			return;

		if (pFrame->IsMainFrameVisible() == false)
			return;

		// Update the Els4Dlg Status field, bug fixed version 6.14
		pFrame->PostMessage(WM_UPDATE_ELS4D_IP_STATUS, IrListData.IR_ID, IrListData.IP_Status);

		if (pFrame->m_pIRListView == NULL)
			return;

		CElsListView *pView = (CElsListView*)(pFrame->m_pIRListView)->GetActiveView();
		if(pView!=NULL)
		{
			pView->UpdateIRBuffer(IrListData);

			// Update the IR List
			pView->FilterIRItem(IrListData);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::ClosureIR"), "Failed in Insert IR ClosureIR ");
		return;
	}
}

void CIRHandling::ReloadIRLabelBuffer(itransport::IrLabelGeneralStruct ir_gen)
{
	itransport::IrTypeStructSeq _IrTypeval;
	itransport::IrDirStructSeq _IrDirval;
	itransport::IrAccidentTypeStructSeq _Accidentval;
	itransport::IrBrkdnTypeStructSeq _Brkdnval;
	itransport::IrDangerTypeStructSeq _Dangerval;
	itransport::IrEntranceStructSeq _Entranceval;
	itransport::IrExitStructSeq _Exitval;
	itransport::IrTemApStatusStructSeq _Ifmval;
	itransport::IrLaneBlkStructSeq _LaneBlkval;
	itransport::IrLocCodeStructSeq _IrLocCodeval;
	itransport::IrLocTypeStructSeq _IrLocTypeval;
	itransport::IrObstacleTypeStructSeq _IrObsval;
	itransport::IrOpinionStructSeq _Opinionval;
	itransport::IrPartnerTypeStructSeq _Partnerval;
	itransport::IrRoadStateStructSeq _RoadStatusval;
	itransport::IrRdwkTypeStructSeq _Rdwkval;
	itransport::IrSourceStructSeq _Sourceval;
	itransport::IrTowingTypeStructSeq _Towingval;
	itransport::IrTpClearanceStructSeq _TpClearnanceval;
	itransport::IrTrafficStateStructSeq _TrafficStateval;
	itransport::IrVehCateStructSeq _VehCateval;
	itransport::IrVeriStateStructSeq _VeriStateval;
	itransport::IrVisibilityStructSeq _Visival;
	itransport::IrWeatherDetailStructSeq _WeatherDetailval;
	itransport::IrWeatherEventStructSeq _WeatherEventval;

	//for KPE Plant Faiure IR
	itransport::IrPlantFailureStructSeq _IrPlantFailureval;
	itransport::IrMiscSituationStructSeq _IrMiscSituationval;	//WangDa adde for MCE version

	switch(ir_gen.LABEL_TYPE)
	{
		case itransport::ir_type:
			itransport::_extract_from_any(ir_gen.LABELS, _IrTypeval);
			StoreToBuffer(_IrTypeval);
			break;
		case itransport::ir_dir:
			itransport::_extract_from_any(ir_gen.LABELS, _IrDirval);
			StoreToBuffer(_IrDirval);
			break;
		case itransport::ir_loc_type:
			itransport::_extract_from_any(ir_gen.LABELS, _IrLocTypeval);
			StoreToBuffer(_IrLocTypeval);
			break;
		case itransport::ir_loc_code:
			itransport::_extract_from_any(ir_gen.LABELS, _IrLocCodeval);
			StoreToBuffer(_IrLocCodeval);
			break;
		case itransport::ir_ent:
			itransport::_extract_from_any(ir_gen.LABELS, _Entranceval);
			StoreToBuffer(_Entranceval);
			break;
		case itransport::ir_exit:
			itransport::_extract_from_any(ir_gen.LABELS, _Exitval);
			StoreToBuffer(_Exitval);
			break;
		case itransport::ir_veri_state:
			itransport::_extract_from_any(ir_gen.LABELS, _VeriStateval);
			StoreToBuffer(_VeriStateval);
			break;
		case itransport::ir_lane_blk:
			itransport::_extract_from_any(ir_gen.LABELS, _LaneBlkval);
			StoreToBuffer(_LaneBlkval);
			break;
		case itransport::ir_source:
			itransport::_extract_from_any(ir_gen.LABELS, _Sourceval);
			StoreToBuffer(_Sourceval);
			break;
		case itransport::ir_acc_type:
			itransport::_extract_from_any(ir_gen.LABELS, _Accidentval);
			StoreToBuffer(_Accidentval);
			break;
		case itransport::ir_road_state:
			itransport::_extract_from_any(ir_gen.LABELS, _RoadStatusval);
			StoreToBuffer(_RoadStatusval);
			break;
		case itransport::ir_towing_type:
			itransport::_extract_from_any(ir_gen.LABELS, _Towingval);
			StoreToBuffer(_Towingval);
			break;
		case itransport::ir_danger_type:
			itransport::_extract_from_any(ir_gen.LABELS, _Dangerval);
			StoreToBuffer(_Dangerval);
			break;
		case itransport::ir_partner_type:
			itransport::_extract_from_any(ir_gen.LABELS, _Partnerval);
			StoreToBuffer(_Partnerval);
			break;
		case itransport::ir_rdwk_type:
			itransport::_extract_from_any(ir_gen.LABELS, _Rdwkval);
			StoreToBuffer(_Rdwkval);
			break;
		case itransport::ir_tp_clearance:
			itransport::_extract_from_any(ir_gen.LABELS, _TpClearnanceval);
			StoreToBuffer(_TpClearnanceval);
			break;
		case itransport::ir_obstacle_type:
			itransport::_extract_from_any(ir_gen.LABELS, _IrObsval);
			StoreToBuffer(_IrObsval);
			break;
		case itransport::ir_traffic_state:
			itransport::_extract_from_any(ir_gen.LABELS, _TrafficStateval);
			StoreToBuffer(_TrafficStateval);
			break;
		case itransport::ir_brkdn_type:
			itransport::_extract_from_any(ir_gen.LABELS, _Brkdnval);
			StoreToBuffer(_Brkdnval);
			break;
		case itransport::ir_visibility:
			itransport::_extract_from_any(ir_gen.LABELS, _Visival);
			StoreToBuffer(_Visival);
			break;
		case itransport::ir_opinion:
			itransport::_extract_from_any(ir_gen.LABELS, _Opinionval);
			StoreToBuffer(_Opinionval);
			break;
		case itransport::ir_weather_event:
			itransport::_extract_from_any(ir_gen.LABELS, _WeatherEventval);
			StoreToBuffer(_WeatherEventval);
			break;
		case itransport::ir_weather_detail:
			itransport::_extract_from_any(ir_gen.LABELS, _WeatherDetailval);
			StoreToBuffer(_WeatherDetailval);
			break;
		case itransport::ir_tem_ap_status:
			itransport::_extract_from_any(ir_gen.LABELS, _Ifmval);
			StoreToBuffer(_Ifmval);
			break;
		case itransport::ir_veh_cate:
			itransport::_extract_from_any(ir_gen.LABELS, _VehCateval);
			StoreToBuffer(_VehCateval);
			break;
		case itransport::ir_plant_failure:
			itransport::_extract_from_any(ir_gen.LABELS, _IrPlantFailureval);
			StoreToBuffer(_IrPlantFailureval);   //for KPE Plant Failure IR 01/10/2005
			break;
		case itransport::ir_misc_situation:			//WangDa added for MCE version
			itransport::_extract_from_any(ir_gen.LABELS, _IrMiscSituationval);
			StoreToBuffer(_IrMiscSituationval);  
			break;
	}
}

void CIRHandling::AnticipatedTimer(itransport::IRKeyStruct irKey)
{
	// if user has not login yet, just skip this message.
	if (pApp->GetLoginStatus() == false)
		return;

	// either zone matched or user is DO,
	if (IsZoneMatched(irKey.ZONE_ID) || IsUserDO())
	{
		IRListData  IrListData;
		IrListData.IR_ID = irKey.IR_ID;
		IrListData.Road_Name = irKey.ROAD_NAME;
		IrListData.Simulated = irKey.SIMULATED;
		IrListData.State = irKey.STATE;
		IrListData.Type = irKey.TYPE;
		IrListData.IP_Status = irKey.IP_STATUS;

		IrListData.Start_Time = irKey.START_TIME/1000;

		pFrame->PostMessage(WM_IR_TIME_UP, IrListData.IR_ID, IrListData.Start_Time);
	}
}

UINT CIRHandling::WriteSourceType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrSourceStructSeq _Sourceval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Sourceval.length(pThis->m_IrSourceBuffer.GetSize());
	for (int i=0; i<pThis->m_IrSourceBuffer.GetSize(); i++)
	{
		_Sourceval[i].SOURCE_DESC = pThis->m_IrSourceBuffer[i].SOURCE_DESC;
		_Sourceval[i].SOURCE_ID = pThis->m_IrSourceBuffer[i].SOURCE_ID;
		_Sourceval[i].DISP_SEQ = pThis->m_IrSourceBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Sourceval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteAccidentType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrAccidentTypeStructSeq _Accidentval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_Accidentval.length(pThis->m_IrAccTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrAccTypeBuffer.GetSize(); i++)
	{
		_Accidentval[i].ACC_TYPE_DESC = pThis->m_IrAccTypeBuffer[i].ACC_TYPE_DESC;
		_Accidentval[i].ACC_TYPE_ID = pThis->m_IrAccTypeBuffer[i].ACC_TYPE_ID;
		_Accidentval[i].DISP_SEQ = pThis->m_IrAccTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Accidentval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteRoadStateType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrRoadStateStructSeq _RoadStateval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_RoadStateval.length(pThis->m_IrRoadStateBuffer.GetSize());
	for (int i=0; i<pThis->m_IrRoadStateBuffer.GetSize(); i++)
	{
		_RoadStateval[i].ROAD_STATE_DESC = pThis->m_IrRoadStateBuffer[i].ROAD_STATE_DESC;
		_RoadStateval[i].ROAD_STATE_ID = pThis->m_IrRoadStateBuffer[i].ROAD_STATE_ID;
		_RoadStateval[i].DISP_SEQ = pThis->m_IrRoadStateBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _RoadStateval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteTowingType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrTowingTypeStructSeq _Towingval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_Towingval.length(pThis->m_IrTowingTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrTowingTypeBuffer.GetSize(); i++)
	{
		_Towingval[i].TOWING_TYPE_DESC = pThis->m_IrTowingTypeBuffer[i].TOWING_TYPE_DESC;
		_Towingval[i].TOWING_TYPE_ID = pThis->m_IrTowingTypeBuffer[i].TOWING_TYPE_ID;
		_Towingval[i].DISP_SEQ = pThis->m_IrTowingTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Towingval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteDangerType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrDangerTypeStructSeq _Dangerval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_Dangerval.length(pThis->m_IrDangerTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrDangerTypeBuffer.GetSize(); i++)
	{
		_Dangerval[i].DANGER_TYPE_DESC = pThis->m_IrDangerTypeBuffer[i].DANGER_TYPE_DESC;
		_Dangerval[i].DANGER_TYPE_ID = pThis->m_IrDangerTypeBuffer[i].DANGER_TYPE_ID;
		_Dangerval[i].DISP_SEQ = pThis->m_IrDangerTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Dangerval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WritePartnerType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrPartnerTypeStructSeq _Partnerval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_Partnerval.length(pThis->m_IrPartnerTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrPartnerTypeBuffer.GetSize(); i++)
	{
		_Partnerval[i].PARTNER_TYPE_DESC = pThis->m_IrPartnerTypeBuffer[i].PARTNER_TYPE_DESC;
		_Partnerval[i].PARTNER_TYPE_ID = pThis->m_IrPartnerTypeBuffer[i].PARTNER_TYPE_ID;
		_Partnerval[i].DISP_SEQ = pThis->m_IrPartnerTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Partnerval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteRoadWorkType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrRdwkTypeStructSeq _RdWkval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_RdWkval.length(pThis->m_IrRdwkTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrRdwkTypeBuffer.GetSize(); i++)
	{
		_RdWkval[i].RDWK_TYPE_DESC = pThis->m_IrRdwkTypeBuffer[i].RDWK_TYPE_DESC;
		_RdWkval[i].RDWK_TYPE_ID = pThis->m_IrRdwkTypeBuffer[i].RDWK_TYPE_ID;
		_RdWkval[i].DISP_SEQ = pThis->m_IrRdwkTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _RdWkval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteObstacleType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrObstacleTypeStructSeq _Obstacleval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_Obstacleval.length(pThis->m_IrObstacleTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrObstacleTypeBuffer.GetSize(); i++)
	{
		_Obstacleval[i].OBSTACLE_TYPE_DESC = pThis->m_IrObstacleTypeBuffer[i].OBSTACLE_TYPE_DESC;
		_Obstacleval[i].OBSTACLE_TYPE_ID = pThis->m_IrObstacleTypeBuffer[i].OBSTACLE_TYPE_ID;
		_Obstacleval[i].DISP_SEQ = pThis->m_IrObstacleTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Obstacleval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteTrafficStateType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrTrafficStateStructSeq _TrafficStateval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	_TrafficStateval.length(pThis->m_IrTrafficStateBuffer.GetSize());
	for (int i=0; i<pThis->m_IrTrafficStateBuffer.GetSize(); i++)
	{
		_TrafficStateval[i].TRAFFIC_STATE_DESC = pThis->m_IrTrafficStateBuffer[i].TRAFFIC_STATE_DESC;
		_TrafficStateval[i].TRAFFIC_STATE_ID = pThis->m_IrTrafficStateBuffer[i].TRAFFIC_STATE_ID;
		_TrafficStateval[i].DISP_SEQ = pThis->m_IrTrafficStateBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _TrafficStateval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteBreakdnType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrBrkdnTypeStructSeq _Breakdnval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Breakdnval.length(pThis->m_IrBrkdnTypeBuffer.GetSize());
	for (int i=0; i<pThis->m_IrBrkdnTypeBuffer.GetSize(); i++)
	{
		_Breakdnval[i].BREAKDOWN_TYPE_DESC = pThis->m_IrBrkdnTypeBuffer[i].BREAKDOWN_TYPE_DESC;
		_Breakdnval[i].BREAKDOWN_TYPE_ID = pThis->m_IrBrkdnTypeBuffer[i].BREAKDOWN_TYPE_ID;
		_Breakdnval[i].DISP_SEQ = pThis->m_IrBrkdnTypeBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Breakdnval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteVisibilityType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrVisibilityStructSeq  _Visibilityval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Visibilityval.length(pThis->m_IrVisibilityBuffer.GetSize());
	for (int i=0; i<pThis->m_IrVisibilityBuffer.GetSize(); i++)
	{
		_Visibilityval[i].VISIBILITY_DESC = pThis->m_IrVisibilityBuffer[i].VISIBILITY_DESC;
		_Visibilityval[i].VISIBILITY_ID = pThis->m_IrVisibilityBuffer[i].VISIBILITY_ID;
		_Visibilityval[i].DISP_SEQ = pThis->m_IrVisibilityBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Visibilityval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteOpinionType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrOpinionStructSeq _Opinionval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Opinionval.length(pThis->m_IrOpinionBuffer.GetSize());
	for (int i=0; i<pThis->m_IrOpinionBuffer.GetSize(); i++)
	{
		_Opinionval[i].OPINION_DESC = pThis->m_IrOpinionBuffer[i].OPINION_DESC;
		_Opinionval[i].OPINION_ID = pThis->m_IrOpinionBuffer[i].OPINION_ID;
		_Opinionval[i].DISP_SEQ = pThis->m_IrOpinionBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Opinionval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteWeatherEventType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrWeatherEventStructSeq  _Weathereventval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Weathereventval.length(pThis->m_IrWeatherEventBuffer.GetSize());
	for (int i=0; i<pThis->m_IrWeatherEventBuffer.GetSize(); i++)
	{
		_Weathereventval[i].WEATHER_EVENT_DESC = pThis->m_IrWeatherEventBuffer[i].WEATHER_EVENT_DESC;
		_Weathereventval[i].WEATHER_EVENT_ID = pThis->m_IrWeatherEventBuffer[i].WEATHER_EVENT_ID;
		_Weathereventval[i].DISP_SEQ = pThis->m_IrWeatherEventBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Weathereventval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteWeatherDetailType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrWeatherDetailStructSeq _Weatherdetailval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Weatherdetailval.length(pThis->m_IrWeatherDetailBuffer.GetSize());
	for (int i=0; i<pThis->m_IrWeatherDetailBuffer.GetSize(); i++)
	{
		_Weatherdetailval[i].WEATHER_DETAIL_DESC = pThis->m_IrWeatherDetailBuffer[i].WEATHER_DETAIL_DESC;
		_Weatherdetailval[i].WEATHER_DETAIL_ID = pThis->m_IrWeatherDetailBuffer[i].WEATHER_DETAIL_ID;
		_Weatherdetailval[i].WEATHER_EVENT_ID = pThis->m_IrWeatherDetailBuffer[i].WEATHER_EVENT_ID;
		_Weatherdetailval[i].DISP_SEQ = pThis->m_IrWeatherDetailBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Weatherdetailval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}

UINT CIRHandling::WriteVehCategoryType(LPVOID	pParam)
{
	CIRLabelCfg	*pThis = (CIRLabelCfg*) pParam;
	pThis->m_iThreadRetVal = 0;

	BOOL bResult(FALSE);
	itransport::IrVehCateStructSeq _Vehcateval;
	::CORBA::Any AnyType;
	::CORBA::Any_var AnyVarType;

	CString sUserID;

	sUserID = pThis->pApp->sUserID;

	_Vehcateval.length(pThis->m_IrVehCatBuffer.GetSize());
	for (int i=0; i<pThis->m_IrVehCatBuffer.GetSize(); i++)
	{
		_Vehcateval[i].VEH_CATE_DESC = pThis->m_IrVehCatBuffer[i].VEH_CATE_DESC;
		_Vehcateval[i].VEH_CATE_ID = pThis->m_IrVehCatBuffer[i].VEH_CATE_ID;
		_Vehcateval[i].TOW_FLAG = pThis->m_IrVehCatBuffer[i].TOW_FLAG;
		_Vehcateval[i].DISP_SEQ = pThis->m_IrVehCatBuffer[i].DISP_SEQ;
	}
	itransport::_insert_into_any(AnyType, _Vehcateval);
	bResult = pThis->m_pCorbaClient->UpdateList_IrLabelData(sUserID, pThis->m_irLabel, AnyType);

	if (bResult)	pThis->m_iThreadRetVal = 1;
	else			pThis->m_iThreadRetVal = 0;

	return	pThis->m_iThreadRetVal;
}
// ------------------------------------------------------------------------- //
// Send IR Finish from IR List to OIE
void CIRHandling::IR_Finish(long ir_id)
{
	CString sUserID;
	char *user_id;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	sUserID = pFrame->m_Globe.sCurrentUserID;
	user_id = strdup((LPCSTR) sUserID);

	long lResult (-1);

	lResult = pCorbaClient->IR_Finish(user_id, ir_id);

	if (lResult == -1)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed in Finishing the selected IR";
		Dlg.nType = 1;
		Dlg.DoModal();
		free(user_id);
		return;
	}

	if (lResult == -2)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "The IR is currently opened by other operators, please close the IR window first.";
		Dlg.nType = 1;
		Dlg.DoModal();
		free(user_id);
		return;
	}

	/*
	IWErrorMsgDlg Dlg;

	switch (lResult)
	{
	case -1:
			  Dlg.m_sMsg = "Failed in Finishing the selected IR: Fail to save historical IR.";
			  break;
	case -2:
			  Dlg.m_sMsg = "The IR is currently opened by other operators, please close the IR window first.";
			  break;
	case -3: 
			  Dlg.m_sMsg = "Failed in Finishing the selected IR: IR Without ELS ID.";
			  break;
	case -4:
			  Dlg.m_sMsg = "Failed in Finishing the selected IR: IR not Found in Buffer.";
			  break;
	default:
		break;
	}

	Dlg.nType = 1;
	Dlg.DoModal();
	free(user_id);
	return;
	*/
}

// Clear the finished IR from IR List
void CIRHandling::ClearIR_FromList(itransport::IRKeyStruct irKey)
{
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	IRListData  IrListData;
	IrListData.IR_ID = irKey.IR_ID;
	IrListData.DP_X  = irKey.DP_X;
	IrListData.DP_Y  = irKey.DP_Y;
	IrListData.TUNNEL_X = irKey.tunnel_x;
	IrListData.TUNNEL_Y = irKey.tunnel_y;

	CString sMsg;
	sMsg.Format("IR ID: %d", irKey.IR_ID);

	try{
		if (pFrame->m_pIRListView !=NULL)
		{
			((CElsListView*)((pFrame->m_pIRListView)->GetActiveView()))
				->DeleteRecord(IrListData.IR_ID);
			pFrame->PostMessage(WM_CLOSE_ACTIVE_IR_WINDOW, IrListData.IR_ID, NULL);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("Delete Record Failed"), sMsg);
	}

	log.InsertLog(_T("IR"), _T("IR Finish from oie--> "), sMsg);

	GisProtocol::SendGisIrRefresh stSendGisRefresh;
	stSendGisRefresh.sIrID.Format("%d", IrListData.IR_ID);
	stSendGisRefresh.sIR_X.Format("%3.2f", IrListData.DP_X);
	stSendGisRefresh.sIR_Y.Format("%3.2f", IrListData.DP_Y);
	stSendGisRefresh.TUNNEL_X.Format("%3.2f", IrListData.TUNNEL_X);
	stSendGisRefresh.TUNNEL_Y.Format("%3.2f", IrListData.TUNNEL_Y);
	stSendGisRefresh.iTotalItems = 5;

	if ( pFrame->m_pConnectedSock != NULL)
		pFrame->m_pConnectedSock->SendIrRefresh(stSendGisRefresh);
}

void CIRHandling::StoreToBuffer(itransport::IrAccidentTypeStructSeq _Accidentval)
{
	IrAccidentStruct tmpStruct;
	IrAccTypeBuffer.RemoveAll();
	//log.Message("CIRHandling::StoreToBuffer()",
			   //"IrAccidentTypeStructSeq's size = " +
			   //StringUtil::toString(_Accidentval.length()));
	for (::CORBA::ULong i=0; i<_Accidentval.length(); i++)
	{
		tmpStruct.ACC_TYPE_DESC = _Accidentval[i].ACC_TYPE_DESC;
		tmpStruct.ACC_TYPE_ID  = _Accidentval[i].ACC_TYPE_ID;
		tmpStruct.DISP_SEQ = _Accidentval[i].DISP_SEQ;
		IrAccTypeBuffer.Add(tmpStruct);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrBrkdnTypeStructSeq _val)
{
	IrBrkdnTypeBuffer.RemoveAll();
	IrBrkdnTypeStruct tmpType;

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.BREAKDOWN_TYPE_DESC = _val[i].BREAKDOWN_TYPE_DESC;
		tmpType.BREAKDOWN_TYPE_ID  = _val[i].BREAKDOWN_TYPE_ID;
		IrBrkdnTypeBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrDangerTypeStructSeq _val)
{
	IrDangerTypeStruct tmpType;
	IrDangerTypeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.DANGER_TYPE_DESC = _val[i].DANGER_TYPE_DESC;
		tmpType.DANGER_TYPE_ID  = _val[i].DANGER_TYPE_ID;
		IrDangerTypeBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrDirStructSeq _IrDirval)
{
	IrDirStruct tmpIrDirType;

	IrDirBuffer.RemoveAll();
	for (::CORBA::ULong i=0; i<_IrDirval.length(); i++)
	{
		tmpIrDirType.DIR_DESC = _IrDirval[i].DIR_DESC;
		tmpIrDirType.DIR_ID  = _IrDirval[i].DIR_ID;
		tmpIrDirType.EWAY_NAME  = _IrDirval[i].EWAY_NAME;
		IrDirBuffer.Add(tmpIrDirType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrEntranceStructSeq _val)
{
	IrEntranceStruct tmpType;
	IrEntBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DIR = _val[i].DIR;
		//			tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.KM_MARK = _val[i].KM_MARK;				//*YL*
		tmpType.ENTRANCE_CODE = _val[i].ENTRANCE_CODE;
		tmpType.ENTRANCE_NAME  = _val[i].ENTRANCE_NAME;
		tmpType.EWAY_LAB  = _val[i].EWAY_LAB;
		IrEntBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrExitStructSeq _val)
{
	IrExitStruct tmpType;
	IrExitBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DIR = _val[i].DIR;
		//			tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.KM_MARK = _val[i].KM_MARK;		//*YL*
		tmpType.EXIT_CODE = _val[i].EXIT_CODE;
		tmpType.EXIT_NAME  = _val[i].EXIT_NAME;
		tmpType.EWAY_LAB  = _val[i].EWAY_LAB;
		IrExitBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrTemApStatusStructSeq _val)
{
	IrTemApStatusStruct tmpType;
	IrTemApStatusBuffer.RemoveAll();
	//log.Message("CIRHandling::StoreToBuffer()",
			   //"IrTemApStatusStructSeq's size = " +
			   //StringUtil::toString(_val.length()));
	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.TEM_AP_STATUS_ID = _val[i].TEM_AP_STATUS_ID;
		tmpType.TEM_AP_STATUS_DESC = _val[i].TEM_AP_STATUS_DESC;
		IrTemApStatusBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrTypeStructSeq _IrTypeval)
{
	IrTypeStruct tmpIrType;
	IrTypeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_IrTypeval.length(); i++)
	{
		tmpIrType.TYPE_DESC = _IrTypeval[i].TYPE_DESC;
		tmpIrType.TYPE_ID  = _IrTypeval[i].TYPE_ID;
		IrTypeBuffer.Add(tmpIrType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrLaneBlkStructSeq _val)
{
	IrLaneBlkStruct tmpType;
	IrLaneBlkBuffer.RemoveAll();
	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.LANE_BLOCKAGE_DESC = _val[i].LANE_BLOCKAGE_DESC;
		tmpType.LANE_BLOCKAGE_ID = _val[i].LANE_BLOCKAGE_ID;
		IrLaneBlkBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrLocCodeStructSeq _IrLocCodeval)
{
	IrLocCodeStruct tmpType;
	IrLocCodeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_IrLocCodeval.length(); i++)
	{
		tmpType.LOC_CODE_DESC = _IrLocCodeval[i].LOC_CODE_DESC;
		tmpType.LOC_CODE_ID  = _IrLocCodeval[i].LOC_CODE_ID;
		tmpType.LOC_TYPE_ID  = _IrLocCodeval[i].LOC_TYPE_ID;
		IrLocCodeBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrLocTypeStructSeq _IrLocTypeval)
{
	IrLocTypeStruct tmpIrLocType;
	IrLocTypeBuffer.RemoveAll();
	for (::CORBA::ULong i=0; i<_IrLocTypeval.length(); i++)
	{
		tmpIrLocType.LOC_TYPE_DESC = _IrLocTypeval[i].LOC_TYPE_DESC;
		tmpIrLocType.LOC_TYPE_ID  = _IrLocTypeval[i].LOC_TYPE_ID;
		IrLocTypeBuffer.Add(tmpIrLocType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrObstacleTypeStructSeq _val)
{
	IrObstacleTypeStruct tmpType;
	IrObstacleTypeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.OBSTACLE_TYPE_DESC = _val[i].OBSTACLE_TYPE_DESC;
		tmpType.OBSTACLE_TYPE_ID  = _val[i].OBSTACLE_TYPE_ID;
		IrObstacleTypeBuffer.Add(tmpType);
	}
}

//for KPE Plant Failure IR
void CIRHandling::StoreToBuffer(itransport::IrPlantFailureStructSeq _val)
{
	IrPlantFailureStruct tmpType;
	IrPlantFailureBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.TYPE_DESC = _val[i].TYPE_DESC;
		tmpType.Failure_TYPE_ID  = _val[i].Failure_TYPE_ID;
		IrPlantFailureBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrOpinionStructSeq _val)
{
	IrOpinionStruct tmpType;
	IrOpinionBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.OPINION_DESC = _val[i].OPINION_DESC;
		tmpType.OPINION_ID  = _val[i].OPINION_ID;
		IrOpinionBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrPartnerTypeStructSeq _val)
{
	IrPartnerTypeStruct tmpType;
	IrPartnerTypeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.PARTNER_TYPE_DESC = _val[i].PARTNER_TYPE_DESC;
		tmpType.PARTNER_TYPE_ID  = _val[i].PARTNER_TYPE_ID;
		IrPartnerTypeBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrRoadStateStructSeq _val)
{
	IrRoadStateStruct tmpType;
	IrRoadStateBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.ROAD_STATE_DESC = _val[i].ROAD_STATE_DESC;
		tmpType.ROAD_STATE_ID  = _val[i].ROAD_STATE_ID;
		IrRoadStateBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrRdwkTypeStructSeq _val)
{
	IrRdwkTypeStruct tmpType;
	IrRdwkTypeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.RDWK_TYPE_DESC = _val[i].RDWK_TYPE_DESC;
		tmpType.RDWK_TYPE_ID  = _val[i].RDWK_TYPE_ID;
		IrRdwkTypeBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrSourceStructSeq _val)
{
	IrSourceStruct tmpType;
	IrSourceBuffer.RemoveAll();
	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.SOURCE_DESC = _val[i].SOURCE_DESC;
		tmpType.SOURCE_ID  = _val[i].SOURCE_ID;
		IrSourceBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrTowingTypeStructSeq _val)
{
	IrTowingTypeStruct tmpType;
	IrTowingTypeBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.TOWING_TYPE_DESC = _val[i].TOWING_TYPE_DESC;
		tmpType.TOWING_TYPE_ID  = _val[i].TOWING_TYPE_ID;
		IrTowingTypeBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrTpClearanceStructSeq _val)
{
	IrTpClearanceStruct tmpType;
	IrTpClearanceBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.TP_CLEARANCE_DESC = _val[i].TP_CLEARANCE_DESC;
		tmpType.TP_CLEARANCE_ID  = _val[i].TP_CLEARANCE_ID;
		IrTpClearanceBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrTrafficStateStructSeq _val)
{
	IrTrafficStateStruct tmpType;
	IrTrafficStateBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.TRAFFIC_STATE_DESC = _val[i].TRAFFIC_STATE_DESC;
		tmpType.TRAFFIC_STATE_ID  = _val[i].TRAFFIC_STATE_ID;
		IrTrafficStateBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrVehCateStructSeq _val)
{
	IrVehCateStruct tmpType;
	IrVehCatBuffer.RemoveAll();
	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.TOW_FLAG = _val[i].TOW_FLAG;
		tmpType.VEH_CATE_DESC = _val[i].VEH_CATE_DESC;
		tmpType.VEH_CATE_ID = _val[i].VEH_CATE_ID;
		IrVehCatBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrVeriStateStructSeq _val)
{
	IrVeriStateStruct tmpType;
	IrVeriStateBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.VERI_STATE_DESC = _val[i].VERI_STATE_DESC;
		tmpType.VERI_STATE_ID = _val[i].VERI_STATE_ID;
		IrVeriStateBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrVisibilityStructSeq _val)
{
	IrVisibilityStruct tmpType;
	IrVisibilityBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.VISIBILITY_DESC = _val[i].VISIBILITY_DESC;
		tmpType.VISIBILITY_ID  = _val[i].VISIBILITY_ID;
		IrVisibilityBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrWeatherDetailStructSeq _val)
{
	IrWeatherDetailStruct tmpType;
	IrWeatherDetailBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.WEATHER_DETAIL_DESC = _val[i].WEATHER_DETAIL_DESC;
		tmpType.WEATHER_DETAIL_ID  = _val[i].WEATHER_DETAIL_ID;
		tmpType.WEATHER_EVENT_ID = _val[i].WEATHER_EVENT_ID;
		IrWeatherDetailBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrWeatherEventStructSeq _val)
{
	IrWeatherEventStruct tmpType;
	IrWeatherEventBuffer.RemoveAll();

	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.WEATHER_EVENT_DESC = _val[i].WEATHER_EVENT_DESC;
		tmpType.WEATHER_EVENT_ID  = _val[i].WEATHER_EVENT_ID;
		IrWeatherEventBuffer.Add(tmpType);
	}
}

void CIRHandling::StoreToBuffer(itransport::IrMiscSituationStructSeq _val)			//WangDa added for MCE version
{
	IrMiscSituationStruct tmpType;
	IrMiscSituationBuffer.RemoveAll();
	
	for (::CORBA::ULong i=0; i<_val.length(); i++)
	{
		tmpType.DISP_SEQ = _val[i].DISP_SEQ;
		tmpType.SOURCE_DESC = _val[i].MISC_SITUATION_DESC;
		tmpType.SOURCE_ID  = _val[i].MISC_SITUATION_ID;
		IrMiscSituationBuffer.Add(tmpType);
	}
}

void CIRHandling::ReloadIRList()
{
	try{
		CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
		if (pFrame->m_pIRListView !=NULL)
		{
			((CElsListView*)((pFrame->m_pIRListView)->GetActiveView()))
				->ReloadIRList();
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::ReloadIRList()"), _T(""));
	}
}

long CIRHandling::ViewIR(const char *user_id, long IR_ID, const char *monitor_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	long lRes;
	if (pCorbaClient == NULL)
		return FALSE;

	lRes = pCorbaClient->ViewIR(user_id, IR_ID, monitor_ID);
	if (lRes  == TRUE) {
		return TRUE;
	}
	else
	{
		return lRes;
	}
}

////////////////////////////////////////////////////////////////////////////////
//  Fill AP List
//
//////////////////////////////////////////////////////////////////////////

void CIRHandling::Fill_AP_List(itransport::AP_Struct_List_var ap_list1, itransport::AP_Struct_List_var ap_list2)
{
	if (pFrame == NULL)
		return;

	CMDIChildWnd *mdiChildWnd=pFrame->MDIGetActive(NULL);

	if (mdiChildWnd == NULL)
		return;

	CView *currentView=mdiChildWnd->GetActiveView();

	if(currentView!=NULL)
	{
		try
		{
			int nSize1  = ap_list1->length();
			int nSize2  = ap_list2->length();

			if(currentView->IsKindOf( RUNTIME_CLASS( CElsAllView )) )
			{
				CElsAllView * elsAllView=((CElsAllView *)currentView);

				long els_id1 = atol(elsAllView->GetELS_ID1());
				long els_id2 = atol(elsAllView->GetELS_ID2());
				for (CORBA::ULong i=0; i<nSize1; i++)
				{
					if (ap_list1[i].els_id == els_id1)
					{
						try
						{
							// do one time only
							//	if (i== 0)
							{
								elsAllView->m_pElsDlg4.DisablePreIP();
								elsAllView->m_pElsDlg4.SetCtlBtnStatus(TRUE);
							}

							FillSingleAP(elsAllView, ap_list1[i], 1);
						}

						catch(...)
						{
							CString str;
							str.Format("els_id1: %d", els_id1);
							log.InsertExceptionError(_T("Fill_AP_List"), str);
						}
					}
				}

				for (i=0; i<nSize2; i++)
				{
					if (ap_list2[i].els_id == els_id2)
					{
						try
						{
							//elsAllView->m_pElsDlg4.SetCtlBtnStatus(TRUE);
							FillSingleAP(elsAllView, ap_list2[i], 2);
						}

						catch(...)
						{
							CString str;
							str.Format("els_id2: %d", els_id2);
							log.InsertExceptionError(_T("Fill_AP_List"), str);
						}
					}
				}

				elsAllView->Invalidate(FALSE);
				elsAllView->UpdateWindow();
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}
}

//////////////////////////////////////////////////////////////////////////////
//         Fill IP List
//
//////////////////////////////////////////////////////////////////////////////
void CIRHandling::Fill_IP_List(itransport::IP_Struct_List_var ip_list)
{
	if (pFrame == NULL)
		return;

	CMDIChildWnd *mdiChildWnd=pFrame->MDIGetActive(NULL);

	if (mdiChildWnd == NULL)
		return;

	CView *currentView=mdiChildWnd->GetActiveView();

	if(currentView!=NULL)
	{
		try
		{
			int nSize  = ip_list->length();

			if(currentView->IsKindOf( RUNTIME_CLASS( CElsAllView )) )
			{
				CElsAllView * elsAllView=((CElsAllView *)currentView);

				long IR_ID = elsAllView->GetIRID();
				elsAllView->m_pElsDlg4.SetCtlBtnStatus(TRUE);	
				for (CORBA::ULong i=0; i<nSize; i++)
				{
					try
					{
						if (ip_list[i].ir_id == IR_ID)
						{
							elsAllView->m_pElsDlg4.DisablePreIP();
							elsAllView->m_pElsDlg4.SetCtlBtnStatus(TRUE);

							FillSingleIP(elsAllView, ip_list[i]);
						}
					}

					catch(...)
					{
						CString str;
						str.Format("IR_ID: %d", IR_ID);
						log.InsertExceptionError(_T("Fill_IP_List"), str);
					}
				}

				elsAllView->UpdateIPAction();  //  01/01/2006
				elsAllView->Invalidate(FALSE);
				elsAllView->UpdateWindow();
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}
}

void CIRHandling::FillSingleAP(CElsAllView *elsAllView, itransport::AP_Struct aAP, int nAP)
{
	long ap_id = aAP.ap_id;

	if (nAP == 1)
		elsAllView->m_pElsDlg4.SetAPID1(ap_id);
	if (nAP == 2)
		elsAllView->m_pElsDlg4.SetAPID2(ap_id);

	int nSize = aAP.cmd_list.length();

	CCM_structAPCmd ap_cmd;

	for (CORBA::ULong i=0; i<nSize; i++)
	{
		ap_cmd.nAP		            =           nAP;
		ap_cmd.cmd_id				=			aAP.cmd_list[i].cmd_id;
		ap_cmd.req_id               =           aAP.cmd_list[i].req_id;
		ap_cmd.sys_id				=			aAP.cmd_list[i].sys_id;
		ap_cmd.eqt_ctrl_type		=			aAP.cmd_list[i].eqt_ctrl_type;
		ap_cmd.eqt_site_id			=			aAP.cmd_list[i].eqt_site_id;
		ap_cmd.cmd_parameter_list	=			aAP.cmd_list[i].cmd_parameter_list;
		ap_cmd.eqt_ope_status		=			aAP.cmd_list[i].eqt_ope_status;
		ap_cmd.eqt_tagging_status	=			aAP.cmd_list[i].eqt_tagging_status;
		ap_cmd.cmd_status			=			aAP.cmd_list[i].cmd_status;

		elsAllView->m_pElsDlg4.FillAPContents(ap_id, ap_cmd);
	}
}

BOOL CIRHandling::Get_APCmdList(LPVOID pEls4, long ir_id, long ap_id1, long ap_id2)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString user_id = pApp->sUserID;
	itransport::APCmdList_var cmd_list1, cmd_list2;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CElsAllView *pAllView = (CElsAllView*)((CEls4Dlg*)pEls4)->GetParent();

	if (pAllView == NULL)
		return FALSE;

	BOOL bRes = pCorbaClient->Get_APCmdList(
			user_id,
			ir_id,
			ap_id1,
			cmd_list1,
			ap_id2,
			cmd_list2);

	if (bRes == TRUE)
	{
		UpdateAP(ir_id,
				atoi(pAllView->GetELS_ID1()),
				ap_id1,
				cmd_list1,
				atoi(pAllView->GetELS_ID2()),
				ap_id2,
				cmd_list2);
	}

	return bRes;
}

void CIRHandling::FillSingleIP(CElsAllView * elsAllView, itransport::IP_Struct aIP)
{
	long IP_ID = aIP.ip_id;

	elsAllView->m_pElsDlg4.SetActiveIPID(IP_ID);

	int nSize = aIP.cmd_list.length();

	CString sSys;
	CCM_structIPCmd ip_cmd;

	long glide_flag(0);

	pApp->pIRHandling->tempIPBuffer.RemoveAll();

	for (CORBA::ULong i=0; i<nSize; i++)
	{
		ip_cmd.cmd_id = aIP.cmd_list[i].cmd_id;
		ip_cmd.sys_id = aIP.cmd_list[i].sys_id;

		ip_cmd.eqt_ctrl_type = aIP.cmd_list[i].eqt_ctrl_type;
		ip_cmd.eqt_site_id = aIP.cmd_list[i].eqt_site_id;

		ip_cmd.cmd_parameter_list = aIP.cmd_list[i].cmd_parameter_list;
		ip_cmd.eqt_ope_status = aIP.cmd_list[i].eqt_ope_status;

		ip_cmd.eqt_tagging_status = aIP.cmd_list[i].eqt_tagging_status;
		ip_cmd.cmd_status = aIP.cmd_list[i].cmd_status;

		ip_cmd.ack 	 = aIP.cmd_list[i].ack;

		pApp->pIRHandling->tempIPBuffer.Add(ip_cmd);
	}

	/*ver 6.35 - to reduce flow of IP loading*/
	glide_flag = aIP.glideRelatedIPFlag;
	elsAllView->PostMessage(WM_SET_MANUAL_BUTTON, glide_flag, NULL);
	////////////////////////////////////////////////////////////////

	elsAllView->m_pElsDlg4.FillIPBuffer(IP_ID);
}

BOOL CIRHandling::Get_IPCmdList(LPVOID pEls4, long ir_id, long ip_id)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString user_id = pApp->sUserID;
	itransport::IPCmdList_var cmd_list;
	CCM_structIPCmd ip_cmd;

	tempIPBuffer.RemoveAll();

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	BOOL bRes = pCorbaClient->Get_IPCmdList(user_id, ir_id, ip_id, cmd_list);

	if (bRes == TRUE)
	{
		int nSize = cmd_list->length();

		for (CORBA::ULong i=0; i<nSize; i++)
		{
			ip_cmd.cmd_id = cmd_list[i].cmd_id;
			ip_cmd.sys_id = cmd_list[i].sys_id;
			ip_cmd.eqt_ctrl_type = cmd_list[i].eqt_ctrl_type;
			ip_cmd.eqt_site_id = cmd_list[i].eqt_site_id;
			ip_cmd.cmd_parameter_list = cmd_list[i].cmd_parameter_list;
			ip_cmd.eqt_ope_status = cmd_list[i].eqt_ope_status;
			ip_cmd.eqt_tagging_status = cmd_list[i].eqt_tagging_status;
			ip_cmd.cmd_status = cmd_list[i].cmd_status;

			ip_cmd.ack   = cmd_list[i].ack;	 // IP persistency

			tempIPBuffer.Add(ip_cmd);
		}

		((CEls4Dlg*)pEls4)->FillIPBuffer(ip_id);
	}
	return bRes;
}

void CIRHandling::UpdateIP(long ir_id, long ip_id, const itransport::IPCmdList& _cmd_list, long glide_flag)
{
	CElsAllView * elsAllView= NULL;
	int nSize = _cmd_list.length();

	CString sMsg;

	sMsg.Format("ir id: %d, ip_id: %d, cmd size: %d",
			ir_id, ip_id, nSize);

	log.InsertIPLog(_T("CIRHandling::UpdateIP"), sMsg);

	try
	{
		elsAllView = FindIRWindow(ir_id);

		if (elsAllView == NULL)
			return;

		if ( ip_id > 0)
		{
			elsAllView->PostMessage(WM_DISABLE_PRE_IP, 0, 0);
			elsAllView->PostMessage(WM_SET_ACTIVE_IP_ID, ip_id, 0);
		}

		elsAllView->PostMessage(WM_SET_MANUAL_BUTTON, glide_flag, NULL);

		CCM_IP_CONTENT *ptr = new CCM_IP_CONTENT;

		ptr->_cmd_list = _cmd_list;
		elsAllView->PostMessage(WM_FILL_IN_IP_CONTENT, ip_id,
				reinterpret_cast<LPARAM>(ptr));
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::UpdateIP"), sMsg);
	}
}

BOOL CIRHandling::Activate_IP(long ir_id,
		long ip_id
		)
{
	itransport::IPCmdList _cmd_list;

	CString sExec_ID = pFrame->CreateTimeStamp();
	CString user_id = pApp->sUserID;;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int nSize = active_ip_list.GetSize();
	_cmd_list.length(nSize);

	for (CORBA::ULong i=0; i<nSize; i++)
	{
		_cmd_list[i].cmd_id =active_ip_list.ElementAt(i).cmd_id;
		_cmd_list[i].sys_id =active_ip_list.ElementAt(i).sys_id;
		_cmd_list[i].eqt_ctrl_type =active_ip_list.ElementAt(i).eqt_ctrl_type;
		_cmd_list[i].eqt_site_id = active_ip_list.ElementAt(i).eqt_site_id;
		_cmd_list[i].cmd_parameter_list = active_ip_list.ElementAt(i).cmd_parameter_list;
		_cmd_list[i].eqt_ope_status = active_ip_list.ElementAt(i).eqt_ope_status;
		_cmd_list[i].eqt_tagging_status = active_ip_list.ElementAt(i).eqt_tagging_status;
		_cmd_list[i].cmd_status = active_ip_list.ElementAt(i).cmd_status;

		_cmd_list[i].ack   = active_ip_list.ElementAt(i).ack; // persistency.
	}

	BOOL bRes = pCorbaClient->IP_Activate(user_id,
			ir_id,
			ip_id,
			sExec_ID,
			_cmd_list);

	return bRes;
}

//////////////////////////////////////////////////////////////////////////
// Reload IP Contents
//////////////////////////////////////////////////////////////////////////
BOOL CIRHandling::Reload_IP(LPVOID pEls4,
		long ir_id,
		long ip_id
		)
{
	itransport::IPCmdList_var _cmd_list;
	_cmd_list = new itransport::IPCmdList;

	CCM_structIPCmd ip_cmd;
	tempIPBuffer.RemoveAll();

	CString sExec_ID = pFrame->CreateTimeStamp();
	CString user_id = pApp->sUserID;;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CORBA::ULong nSize = active_ip_list.GetSize();
	_cmd_list->length(nSize);

	for (CORBA::ULong i=0; i<nSize; i++)
	{
		_cmd_list[i].cmd_id =active_ip_list.ElementAt(i).cmd_id;
		_cmd_list[i].sys_id =active_ip_list.ElementAt(i).sys_id;
		_cmd_list[i].eqt_ctrl_type =active_ip_list.ElementAt(i).eqt_ctrl_type;
		_cmd_list[i].eqt_site_id = active_ip_list.ElementAt(i).eqt_site_id;
		_cmd_list[i].cmd_parameter_list = active_ip_list.ElementAt(i).cmd_parameter_list;
		_cmd_list[i].eqt_ope_status = active_ip_list.ElementAt(i).eqt_ope_status;
		_cmd_list[i].eqt_tagging_status = active_ip_list.ElementAt(i).eqt_tagging_status;
		_cmd_list[i].cmd_status = active_ip_list.ElementAt(i).cmd_status;
		_cmd_list[i].ack = active_ip_list.ElementAt(i).ack;
	}

	BOOL bRes = pCorbaClient->IPCmdStatusRefresh(user_id,
			ir_id,
			ip_id,
			_cmd_list);

	if (bRes == TRUE)
	{
		int nSize = _cmd_list->length();

		for (CORBA::ULong i=0; i<nSize; i++)
		{
			ip_cmd.cmd_id = _cmd_list[i].cmd_id;
			ip_cmd.sys_id = _cmd_list[i].sys_id;
			ip_cmd.eqt_ctrl_type = _cmd_list[i].eqt_ctrl_type;
			ip_cmd.eqt_site_id = _cmd_list[i].eqt_site_id;
			ip_cmd.cmd_parameter_list = _cmd_list[i].cmd_parameter_list;
			ip_cmd.eqt_ope_status = _cmd_list[i].eqt_ope_status;
			ip_cmd.eqt_tagging_status = _cmd_list[i].eqt_tagging_status;
			ip_cmd.cmd_status = _cmd_list[i].cmd_status;
			ip_cmd.ack = _cmd_list[i].ack;
			tempIPBuffer.Add(ip_cmd);
		}

		((CEls4Dlg*)pEls4)->FillIPBuffer(ip_id);
	}

	return bRes;
}

//////////////////////////////////////////////////////////////////////////
// Reload AP
//////////////////////////////////////////////////////////////////////////

BOOL CIRHandling::Reload_AP(LPVOID pEls4,
		long ir_id,
		long ap_id1,
		long ap_id2
		)
{
	itransport::APCmdList_var _cmd_list1, _cmd_list2;

	_cmd_list1 = new itransport::APCmdList;
	_cmd_list2 = new itransport::APCmdList;

	CElsAllView *pAllView = (CElsAllView*)((CEls4Dlg*)pEls4)->GetParent();

	CString sExec_ID = pFrame->CreateTimeStamp();
	CString user_id = pApp->sUserID;;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int nSize1 = active_ap_list1.GetSize();
	int nSize2 = active_ap_list2.GetSize();

	_cmd_list1->length(nSize1);
	_cmd_list2->length(nSize2);

	for (CORBA::ULong i=0; i<nSize1; i++)
	{
		_cmd_list1[i].cmd_id				=	active_ap_list1.ElementAt(i).cmd_id;
		_cmd_list1[i].sys_id				=	active_ap_list1.ElementAt(i).sys_id;
		_cmd_list1[i].eqt_ctrl_type			=	active_ap_list1.ElementAt(i).eqt_ctrl_type;
		_cmd_list1[i].eqt_site_id			=	active_ap_list1.ElementAt(i).eqt_site_id;
		_cmd_list1[i].cmd_parameter_list	=	active_ap_list1.ElementAt(i).cmd_parameter_list;
		_cmd_list1[i].eqt_ope_status		=	active_ap_list1.ElementAt(i).eqt_ope_status;
		_cmd_list1[i].eqt_tagging_status	=	active_ap_list1.ElementAt(i).eqt_tagging_status;
		_cmd_list1[i].cmd_status			=	active_ap_list1.ElementAt(i).cmd_status;
		_cmd_list1[i].req_id                =   active_ap_list1.ElementAt(i).req_id;
	}

	for (i=0; i<nSize2; i++)
	{
		_cmd_list2[i].cmd_id				=	active_ap_list2.ElementAt(i).cmd_id;
		_cmd_list2[i].sys_id				=	active_ap_list2.ElementAt(i).sys_id;
		_cmd_list2[i].eqt_ctrl_type			=	active_ap_list2.ElementAt(i).eqt_ctrl_type;
		_cmd_list2[i].eqt_site_id			=	active_ap_list2.ElementAt(i).eqt_site_id;
		_cmd_list2[i].cmd_parameter_list	=	active_ap_list2.ElementAt(i).cmd_parameter_list;
		_cmd_list2[i].eqt_ope_status		=	active_ap_list2.ElementAt(i).eqt_ope_status;
		_cmd_list2[i].eqt_tagging_status	=	active_ap_list2.ElementAt(i).eqt_tagging_status;
		_cmd_list2[i].cmd_status			=	active_ap_list2.ElementAt(i).cmd_status;
		_cmd_list2[i].req_id                =   active_ap_list2.ElementAt(i).req_id;
	}

	BOOL bRes = pCorbaClient->APCmdStatusRefresh(user_id,
			ir_id,
			ap_id1,
			_cmd_list1,
			ap_id2,
			_cmd_list2);

	if (bRes == TRUE)
	{
		UpdateAP(ir_id,
				atoi(pAllView->GetELS_ID1()),
				ap_id1,
				_cmd_list1,
				atoi(pAllView->GetELS_ID2()),
				ap_id2,
				_cmd_list2);
	}

	return bRes;
}

BOOL CIRHandling::Activate_AP(long ir_id,
		long ap_id1,
		long ap_id2)
{
	itransport::APCmdList _cmd_list1, _cmd_list2;

	CString sExec_ID = pFrame->CreateTimeStamp();
	CString user_id = pApp->sUserID;;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int nSize1 = active_ap_list1.GetSize();
	int nSize2 = active_ap_list2.GetSize();

	_cmd_list1.length(nSize1);
	_cmd_list2.length(nSize2);

	for (CORBA::ULong i=0; i<nSize1; i++)
	{
		_cmd_list1[i].cmd_id				=	active_ap_list1.ElementAt(i).cmd_id;
		_cmd_list1[i].sys_id				=	active_ap_list1.ElementAt(i).sys_id;
		_cmd_list1[i].eqt_ctrl_type			=	active_ap_list1.ElementAt(i).eqt_ctrl_type;
		_cmd_list1[i].eqt_site_id			=	active_ap_list1.ElementAt(i).eqt_site_id;
		_cmd_list1[i].cmd_parameter_list	=	active_ap_list1.ElementAt(i).cmd_parameter_list;
		_cmd_list1[i].eqt_ope_status		=	active_ap_list1.ElementAt(i).eqt_ope_status;
		_cmd_list1[i].eqt_tagging_status	=	active_ap_list1.ElementAt(i).eqt_tagging_status;
		_cmd_list1[i].cmd_status			=	active_ap_list1.ElementAt(i).cmd_status;
		_cmd_list1[i].req_id                =   active_ap_list1.ElementAt(i).req_id;
	}

	for (i=0; i<nSize2; i++)
	{
		_cmd_list2[i].cmd_id				=	active_ap_list2.ElementAt(i).cmd_id;
		_cmd_list2[i].sys_id				=	active_ap_list2.ElementAt(i).sys_id;
		_cmd_list2[i].eqt_ctrl_type			=	active_ap_list2.ElementAt(i).eqt_ctrl_type;
		_cmd_list2[i].eqt_site_id			=	active_ap_list2.ElementAt(i).eqt_site_id;
		_cmd_list2[i].cmd_parameter_list	=	active_ap_list2.ElementAt(i).cmd_parameter_list;
		_cmd_list2[i].eqt_ope_status		=	active_ap_list2.ElementAt(i).eqt_ope_status;
		_cmd_list2[i].eqt_tagging_status	=	active_ap_list2.ElementAt(i).eqt_tagging_status;
		_cmd_list2[i].cmd_status			=	active_ap_list2.ElementAt(i).cmd_status;
		_cmd_list2[i].req_id                =   active_ap_list2.ElementAt(i).req_id;
	}

	BOOL bRes = pCorbaClient->AP_Activate(user_id,
			ir_id,
			sExec_ID,
			ap_id1,
			_cmd_list1,
			ap_id2,
			_cmd_list2
			);

	return bRes;
}

void CIRHandling::UpdateAP(long ir_id,
		long els_id1, long ap_id1, const itransport::APCmdList & _cmd_list1,
		long els_id2, long ap_id2, const itransport::APCmdList & _cmd_list2)
{
	CElsAllView * elsAllView= NULL;

	try
	{
		elsAllView = FindIRWindow(ir_id);

		if (elsAllView == NULL)
			return;

		// disable the previous AP if the new AP comes,
		// if ap return null, ignore it
		int nLen(-1);

		nLen = _cmd_list1.length();
		if (nLen >0 )
		{
			elsAllView->m_pElsDlg4.DisablePreIP();
			elsAllView->m_pElsDlg4.SetCtlBtnStatus(TRUE);
			elsAllView->PostMessage(WM_SET_ACTIVE_AP_ID1, ap_id1, 0);

			UpdateELS_AP(elsAllView, ir_id, els_id1, ap_id1, _cmd_list1, 1);
		}

		nLen = _cmd_list2.length();

		if (nLen >0)
		{
			elsAllView->PostMessage(WM_SET_ACTIVE_AP_ID2, ap_id2, 0);

			UpdateELS_AP(elsAllView, ir_id, els_id2, ap_id2, _cmd_list2, 2);
		}
	}

	catch(...)
	{
		CString str;
		str.Format("IR_ID: %d, els_id1: %d, ap_id1: %d", ir_id, els_id1, ap_id1);
		log.InsertExceptionError(_T("UpdateAP"), str);
	}
}

void CIRHandling::UpdateELS_AP(CElsAllView * elsAllView, long ir_id, long els_id, long ap_id, const itransport::APCmdList & _cmd_list, int nAP)
{
	CCM_AP_CONTENT *ptr = new CCM_AP_CONTENT;

	ptr->_cmd_list = _cmd_list;
	ptr->nAP = nAP;

	elsAllView->PostMessage(WM_FILL_IN_AP_CONTENT, ap_id, reinterpret_cast<LPARAM>(ptr));
}

BOOL CIRHandling::IP_Manual(long ir_id, bool bStopIP)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString user_id = pApp->sUserID;;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	BOOL bRes = pCorbaClient->IP_Manual(user_id, ir_id, bStopIP);

	return bRes;
}

CString CIRHandling::GetDirDesc(CString sDir, CString sEway)
{
	CString tDirDesc;
	// Cater for Tunnel case
	if (sEway.CompareNoCase("CTE Tunnel") == 0)
	{
		sEway = "CTE";
	}
	for (int i=0; i<pApp->pIRHandling->IrDirBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrDirBuffer[i].DIR_ID == atoi(sDir) &&
				pApp->pIRHandling->IrDirBuffer[i].EWAY_NAME == sEway)
		{
			tDirDesc = pApp->pIRHandling->IrDirBuffer[i].DIR_DESC;
			break;
		}
	}

	return tDirDesc;
}

CString CIRHandling::GetSourceDesc(int nID)
{
	CString sDesc;

	int nSize = pApp->pIRHandling->IrSourceBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrSourceBuffer[i].SOURCE_ID ==  nID)
		{
			sDesc = pApp->pIRHandling->IrSourceBuffer[i].SOURCE_DESC;
			break;
		}
	}

	return sDesc;
}

CString CIRHandling::GetExitDesc(CString sExit)
{
	CString tName;
	for (int i=0; i<pApp->pIRHandling->IrExitBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrExitBuffer[i].EXIT_CODE == sExit)
		{
			tName = pApp->pIRHandling->IrExitBuffer[i].EXIT_NAME;
			break;
		}
	}

	return tName;
}

CString CIRHandling::GetEntranceDesc(CString sName)
{
	CString tName;
	for (int i=0; i<pApp->pIRHandling->IrEntBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrEntBuffer[i].ENTRANCE_CODE == sName)
		{
			tName = pApp->pIRHandling->IrEntBuffer[i].ENTRANCE_NAME;
			break;
		}
	}

	return tName;
}

CString CIRHandling::GetVeriDesc(int nID)
{
	CString sDesc;

	for (int i=0; i<(pApp->pIRHandling->IrVeriStateBuffer.GetSize());i++)
	{
		if (pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC;
			break;
		}
	}

	return sDesc;
}

int CIRHandling::GetVeriID(CString sDesc)
{
	int nVeriID;

	for (int i=0; i<(pApp->pIRHandling->IrVeriStateBuffer.GetSize());i++)
	{
		if (pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC == sDesc)
		{
			nVeriID = pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_ID;
			break;
		}
	}

	return nVeriID;
}

CString CIRHandling::GetLocationCode(int nCode)
{
	CString sLocCode;
	for (int i=0; i<(pApp->pIRHandling->IrLocCodeBuffer.GetSize());i++)
	{
		if (pApp->pIRHandling->IrLocCodeBuffer[i].LOC_TYPE_ID == 2) // Arterial Road
		{
			if (pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_ID == nCode)
			{
				sLocCode = pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_DESC;
				break;
			}
		}
	}

	return sLocCode;
}

CString CIRHandling::GetEALocationCode(int nCode)
{
	CString sLocCode = "Loc code not found";
	log.Message("IRHandling::GetEALocationCode()", "code =  " + StringUtil::toString(nCode));
	for (int i=0; i<(pApp->pIRHandling->IrLocCodeBuffer.GetSize());i++)
	{
		int loc_type = pApp->pIRHandling->IrLocCodeBuffer[i].LOC_TYPE_ID;
		int loc_code = pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_ID;
		CString loc_desc = pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_DESC;
		//log.Message("IRHandling::GetEALocationCode()", "loc_type = " + StringUtil::toString(loc_type) + "loc_code = " + StringUtil::toString(loc_code) + "loc_desc = " + loc_desc);
		if (pApp->pIRHandling->IrLocCodeBuffer[i].LOC_TYPE_ID == 3) // EMAS Arterial Road
		{
			if (pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_ID == nCode)
			{
				sLocCode = pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_DESC;
				break;
			}
		}
	}

	return sLocCode;
}

CString CIRHandling::GetJunctionLocationCode(int nCode)
{
	return GetEALocationCode(nCode);
}

int CIRHandling::GetSourceID(CString sSource)
{
	int nSize = pApp->pIRHandling->IrSourceBuffer.GetSize();
	int nSel(-1);
	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrSourceBuffer[i].SOURCE_DESC.CompareNoCase(sSource) == 0)
		{
			nSel = pApp->pIRHandling->IrSourceBuffer[i].SOURCE_ID;
			break;
		}
	}

	return nSel;
}

CString CIRHandling::GetExpresswayLocationCode(int nCode)
{
	CString sLocCode = "Loc code not found";
	for (int i=0; i<(pApp->pIRHandling->IrLocCodeBuffer.GetSize());i++)
	{
		if (pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_ID == nCode)
		{
			if (pApp->pIRHandling->IrLocCodeBuffer[i].LOC_TYPE_ID == 0)
			{
				sLocCode = pApp->pIRHandling->IrLocCodeBuffer[i].LOC_CODE_DESC;
				break;
			}
		}
	}

	return sLocCode;
}

bool CIRHandling::IsDigit(const char *can_char)
{
	int nSize = strlen(can_char);

	for (int i=0; i<nSize; i++)
	{
		if (!isdigit(can_char[i]))
			return false;
	}
	return true;
}

CString CIRHandling::GetIRTypeDesc(unsigned short ir_type_id)
{
	CString  sIRTypeDesc;
	for (int i=0; i<(pApp->pIRHandling->IrTypeBuffer.GetSize());i++)
	{
		if (pApp->pIRHandling->IrTypeBuffer[i].TYPE_ID == ir_type_id)
		{
			sIRTypeDesc = pApp->pIRHandling->IrTypeBuffer[i].TYPE_DESC;
			break;
		}
	}

	////////////////// version 6.23 /////////////2007-09 by H.B.
	if ( sIRTypeDesc == "Heavy Traffic") sIRTypeDesc = "Slow Traffic";
	///////////////////////////

	return sIRTypeDesc;
}

CString CIRHandling::GetVeriStateDesc(unsigned short state_id)
{
	CString  sStateDesc;
	for (int i=0; i<(pApp->pIRHandling->IrVeriStateBuffer.GetSize());i++)
	{
		if (pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_ID == state_id)
		{
			sStateDesc = ((CIWApp*)AfxGetApp())->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC;
			break;
		}
	}

	return sStateDesc;
}

void CIRHandling::GetMainIR(CIRDataBase *pIrIncident,
		itransport::Itpt_IR_var&  ret_IR, short bEditable)
{
	GetMainIR(pIrIncident, *ret_IR, bEditable);
}

void CIRHandling::GetMainIR(CIRDataBase *pIrIncident,
		itransport::Itpt_IR&  ret_IR, short bEditable)
{
	// if bEditable
	if (bEditable == 1)
	{
		pIrIncident->bIrSaveButton = true;
		// Enable the Save Button
	}
	else
	{
		pIrIncident->bIrSaveButton = false;
		// Disable the Save Button
	}

	/////////////Type Conversion, from CORBA data type to MFC type
	// Get the waiting els flag from OIE,
	pIrIncident->waiting_els = ret_IR.irmain.waiting_els;
	pIrIncident->IR_ID = ret_IR.irmain.IR_ID ;
	pIrIncident->ELS_ID1 = ret_IR.irmain.ELS_ID1;
	pIrIncident->ELS_ID2 = ret_IR.irmain.ELS_ID2 ;
	pIrIncident->TEM_AP_STATUS =ret_IR.irmain.TEM_AP_STATUS;
	pIrIncident->ZONE_ID = ret_IR.irmain.ZONE_ID;
	pIrIncident->TYPE = ret_IR.irmain.TYPE;
	pIrIncident->START_TIME = ret_IR.irmain.START_TIME/1000;

	pIrIncident->ROAD_NAME = ret_IR.irmain.ROAD_NAME;
	pIrIncident->UP_POINT = ret_IR.irmain.UP_POINT;
	pIrIncident->DN_POINT = ret_IR.irmain.DN_POINT;
	pIrIncident->UP_LINK_ID = ret_IR.irmain.UP_LINK_ID;
	pIrIncident->DN_LINK_ID = ret_IR.irmain.DN_LINK_ID;
	pIrIncident->DIST_TO_LINK_UPNODE = ret_IR.irmain.DIST_TO_LINK_UPNODE;

	pIrIncident->START_X_COOR = ret_IR.irmain.START_X_COOR;
	pIrIncident->START_Y_COOR = ret_IR.irmain.START_Y_COOR;
	pIrIncident->END_X_COOR = ret_IR.irmain.END_X_COOR;
	pIrIncident->END_Y_COOR = ret_IR.irmain.END_Y_COOR;
	pIrIncident->LOC_TYPE = ret_IR.irmain.LOC_TYPE;
	pIrIncident->LOC_CODE = ret_IR.irmain.LOC_CODE;
	pIrIncident->VERI_STATE = ret_IR.irmain.VERI_STATE;
	pIrIncident->LANE_BLOCKAGE = ret_IR.irmain.LANE_BLOCKAGE;
	pIrIncident->CAM_ID = ret_IR.irmain.CAM_ID;
	pIrIncident->SOURCE = ret_IR.irmain.SOURCE;
	pIrIncident->SOURCE_OTH = ret_IR.irmain.SOURCE_OTH;

	pIrIncident->COMMENTS = ret_IR.irmain.COMMENTS;
	pIrIncident->END_TIME = ret_IR.irmain.END_TIME/1000;
	pIrIncident->DIR = ret_IR.irmain.DIR;
	pIrIncident->CAUSE = ret_IR.irmain.CAUSE;
	pIrIncident->LOC_DETAIL = ret_IR.irmain.LOC_DETAIL;

	pIrIncident->UP_NODE_ID = ret_IR.irmain.UP_NODE_ID;
	pIrIncident->DN_NODE_ID = ret_IR.irmain.DN_NODE_ID;
	pIrIncident->UP_NODE_DESC = ret_IR.irmain.UP_NODE_DESC;
	pIrIncident->DN_NODE_DESC = ret_IR.irmain.DN_NODE_DESC;
	pIrIncident->UP_NODE_SITE_ID = ret_IR.irmain.UP_NODE_SITE_ID;
	pIrIncident->DN_NODE_SITE_ID = ret_IR.irmain.DN_NODE_SITE_ID;
	pIrIncident->DIST_TO_UPNODE = ret_IR.irmain.DIST_TO_UPNODE;
	pIrIncident->CONGT_STATUS = ret_IR.irmain.CONGT_STATUS;
	pIrIncident->CONGT_START_TIME = ret_IR.irmain.CONGT_START_TIME/1000;
	pIrIncident->CONGT_END_TIME = ret_IR.irmain.CONGT_END_TIME/1000;
	pIrIncident->Q_END_POINT = ret_IR.irmain.Q_END_POINT;
	pIrIncident->Q_END_X_COOR = ret_IR.irmain.Q_END_X_COOR;
	pIrIncident->Q_END_Y_COOR = ret_IR.irmain.Q_END_Y_COOR;
	pIrIncident->simulated = ret_IR.irmain.simulated;
	pIrIncident->important = ret_IR.important;
	pIrIncident->TUNNEL_X_COOR = ret_IR.irmain.tunnel_x;
	pIrIncident->TUNNEL_Y_COOR = ret_IR.irmain.tunnel_y;

	pIrIncident->FAX_COMMENTS = ret_IR.irmain.FAX_COMMENTS;

	pIrIncident->DISPATCHED_VRS = ret_IR.irmain.DISPATCHED_VRS;
	pIrIncident->DISPATCHED_LTM = ret_IR.irmain.DISPATCHED_LTM;
	pIrIncident->DISPATCH_VRS_TIME  = ret_IR.irmain.DISPATCH_VRS_TIME/1000;
	pIrIncident->DISPATCH_LTM_TIME  = ret_IR.irmain.DISPATCH_LTM_TIME/1000;

	pIrIncident->CONG_END_LOCATION = ret_IR.irmain.congEndLocation;			//WangDa added for MCE version

	// Insert the Partner Datatype
	int nSize = ret_IR.irmain.Partner.length();
	if (nSize >0)
	{
		// Convert  Corba Seq to CArray
		pIrIncident->Partner.SetSize(nSize);
		for (CORBA::ULong i = 0; i<nSize;i++)
		{
			pIrIncident->Partner[i].IR_ID = ret_IR.irmain.Partner[i].IR_ID;
			pIrIncident->Partner[i].NOTIFY_DATE = ret_IR.irmain.Partner[i].NOTIFY_DATE/1000;
			pIrIncident->Partner[i].ARRI_DATE = ret_IR.irmain.Partner[i].ARRI_DATE/1000;
			pIrIncident->Partner[i].DEPART_DATE = ret_IR.irmain.Partner[i].DEPART_DATE/1000;
			pIrIncident->Partner[i].OFFICER_NAME = ret_IR.irmain.Partner[i].OFFICER_NAME;
			pIrIncident->Partner[i].VEH_NUM = ret_IR.irmain.Partner[i].VEH_NUM;
			pIrIncident->Partner[i].TYPE = ret_IR.irmain.Partner[i].TYPE;
		}
	}
	WriteToLogFile(pIrIncident);
}

void CIRHandling::GetAccident(CIRDataBase *pIrIncident, CIRDataAccident *pAccident, itransport::Itpt_IR_var  ret_IR)
{
	GetAccident(pIrIncident, pAccident, *ret_IR);
}

void CIRHandling::GetAccident(CIRDataBase *pIrIncident, CIRDataAccident *pAccident, itransport::Itpt_IR&  ret_IR)
{
	int nLength(-1);

	itransport::IR_Accident  _accidentval;
	itransport::_extract_from_any(ret_IR.irtype, _accidentval);
	pAccident->ACC_TYPE = _accidentval.ACC_TYPE;
	pAccident->ACC_TYPE_OTH = _accidentval.ACC_TYPE_OTH;
	pAccident->DAMAGE = _accidentval.DAMAGE;
	pAccident->DANGER_TYPE = _accidentval.DANGER_TYPE;
	pAccident->DANGER_TYPE_OTH = _accidentval.DANGER_TYPE_OTH;
	pAccident->FATAL_NO = _accidentval.FATAL_NO;
	pAccident->IR_ID = _accidentval.IR_ID;
	pAccident->ROAD_STATE = _accidentval.ROAD_STATE;
	pAccident->SERIOUS_NO = _accidentval.SERIOUS_NO;
	pAccident->SLIGHT_NO = _accidentval.SLIGHT_NO;
	pAccident->START_TIME = _accidentval.START_TIME/1000;
	pAccident->TIME_OF_REMOVAL = _accidentval.TIME_OF_REMOVAL/1000;
	pAccident->COMMENTS  = pIrIncident->COMMENTS;
	pAccident->NO_OF_VEH = ret_IR.nbOfVeh;
	CIWErrorLog log;
	log.Message("CIRHandling::GetAccident()", "comments = " + pAccident->COMMENTS+ "; No of Veh = " + StringUtil::toString(pAccident->NO_OF_VEH));
	//	pAccident->VEHICLE_NO = _accidentval.VEHICLE_NO; // add 2007-09-07 MJR-62 by H.B.
	nLength = _accidentval.irtow.length();

	// if there is more than one tow info
	if (nLength >0)
	{
		pAccident->irtow.SetSize(nLength);
		for (int i =0; i<nLength;i++)
		{
			pAccident->irtow[i].ARRI_DATE = _accidentval.irtow[i].ARRI_DATE/1000;
			pAccident->irtow[i].CAR_PARK_NO = _accidentval.irtow[i].CAR_PARK_NO;
			pAccident->irtow[i].DEPART_DATE = _accidentval.irtow[i].DEPART_DATE/1000;
			pAccident->irtow[i].IR_ID= _accidentval.irtow[i].IR_ID;
			pAccident->irtow[i].NOTIFY_DATE = _accidentval.irtow[i].NOTIFY_DATE/1000;
			pAccident->irtow[i].OFFICER_NAME = _accidentval.irtow[i].OFFICER_NAME;
			pAccident->irtow[i].TC_REPORT_NO = _accidentval.irtow[i].TC_REPORT_NO;
			pAccident->irtow[i].TOWED_VEH_CAT = _accidentval.irtow[i].TOWED_VEH_CAT;
			pAccident->irtow[i].TOWED_VEH_NO = _accidentval.irtow[i].TOWED_VEH_NO;
			pAccident->irtow[i].TOWING_COMPANY = _accidentval.irtow[i].TOWING_COMPANY;
			pAccident->irtow[i].TOWING_TYPE = _accidentval.irtow[i].TOWING_TYPE;
			pAccident->irtow[i].TOWING_VEH_CAT = _accidentval.irtow[i].TOWING_VEH_CAT;
			pAccident->irtow[i].TOWING_VEH_NO = _accidentval.irtow[i].TOWING_VEH_NO;
		}
	}

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Accident);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Accident);
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_Accident);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_Accident);
			else
				pApp->LaunchElsAllView(ELS_Junction_Accident);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetRoadWork(CIRDataBase *pIrIncident, CIRDataRoadWork *pRoadwork, itransport::Itpt_IR_var  ret_IR)
{
	GetRoadWork(pIrIncident, pRoadwork, *ret_IR);
}

void CIRHandling::GetRoadWork(CIRDataBase *pIrIncident, CIRDataRoadWork *pRoadwork, itransport::Itpt_IR&  ret_IR)
{
	itransport::IR_RoadWork  _roadworkval;

	itransport::_extract_from_any(ret_IR.irtype, _roadworkval);

	pRoadwork->CONTRACT_COMPANY = _roadworkval.CONTRACT_COMPANY;
	pRoadwork->IR_ID =  _roadworkval.IR_ID;
	pRoadwork->RD_WK_TYPE =  _roadworkval.RD_WK_TYPE;
	pRoadwork->RD_WK_TYPE_DESC =  _roadworkval.RD_WK_TYPE_DESC;
	pRoadwork->SITE_SUPER_NAME =  _roadworkval.SITE_SUPER_NAME;
	pRoadwork->SITE_SUPER_NO =  _roadworkval.SITE_SUPER_NO;
	pRoadwork->START_TIME =  _roadworkval.START_TIME/1000;
	pRoadwork->WK_PERMIT_NO =  _roadworkval.WK_PERMIT_NO;
	pRoadwork->COMMENTS  = pIrIncident->COMMENTS;

	int nLength(-1);
	nLength = _roadworkval.irtow.length();

	// if there is more than one tow info
	if (nLength >0)
	{
		pRoadwork->irtow.SetSize(nLength);
		for (int i =0; i<nLength;i++)
		{
			pRoadwork->irtow[i].ARRI_DATE = _roadworkval.irtow[i].ARRI_DATE/1000;
			pRoadwork->irtow[i].CAR_PARK_NO = _roadworkval.irtow[i].CAR_PARK_NO;
			pRoadwork->irtow[i].DEPART_DATE = _roadworkval.irtow[i].DEPART_DATE/1000;
			pRoadwork->irtow[i].IR_ID= _roadworkval.irtow[i].IR_ID;
			pRoadwork->irtow[i].NOTIFY_DATE = _roadworkval.irtow[i].NOTIFY_DATE/1000;
			pRoadwork->irtow[i].OFFICER_NAME = _roadworkval.irtow[i].OFFICER_NAME;
			pRoadwork->irtow[i].TC_REPORT_NO = _roadworkval.irtow[i].TC_REPORT_NO;
			pRoadwork->irtow[i].TOWED_VEH_CAT = _roadworkval.irtow[i].TOWED_VEH_CAT;
			pRoadwork->irtow[i].TOWED_VEH_NO = _roadworkval.irtow[i].TOWED_VEH_NO;
			pRoadwork->irtow[i].TOWING_COMPANY = _roadworkval.irtow[i].TOWING_COMPANY;
			pRoadwork->irtow[i].TOWING_TYPE = _roadworkval.irtow[i].TOWING_TYPE;
			pRoadwork->irtow[i].TOWING_VEH_CAT = _roadworkval.irtow[i].TOWING_VEH_CAT;
			pRoadwork->irtow[i].TOWING_VEH_NO = _roadworkval.irtow[i].TOWING_VEH_NO;
		}
	}

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Roadworks);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Roadworks);
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_Roadworks);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_Roadworks);
			else
				pApp->LaunchElsAllView(ELS_Junction_Roadworks);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetVehicleBreakdown(CIRDataBase *pIrIncident, CIRDataVehicleBreakdown *pBreakdown, itransport::Itpt_IR_var  ret_IR)
{
	GetVehicleBreakdown(pIrIncident, pBreakdown, *ret_IR);
}

void CIRHandling::GetVehicleBreakdown(CIRDataBase *pIrIncident, CIRDataVehicleBreakdown *pBreakdown, itransport::Itpt_IR&  ret_IR)
{
	itransport::IR_VehicleBreakdown _vehval;

	int nLength(-1);

	itransport::_extract_from_any(ret_IR.irtype, _vehval);
	pBreakdown->BREAKDOWN_TYPE =  _vehval.BREAKDOWN_TYPE;
	pBreakdown->BREAKDOWN_TYPE_OTH =  _vehval.BREAKDOWN_TYPE_OTH;
	pBreakdown->DAMAGE =  _vehval.DAMAGE;
	pBreakdown->DANGER_TYPE =  _vehval.DANGER_TYPE;
	pBreakdown->DANGER_TYPE_OTH =  _vehval.DANGER_TYPE_OTH;
	pBreakdown->IR_ID =  _vehval.IR_ID;
	pBreakdown->START_TIME =  _vehval.START_TIME/1000;
	pBreakdown->TIME_OF_REMOVAL = _vehval.TIME_OF_REMOVAL/1000;
	pBreakdown->COMMENTS  = pIrIncident->COMMENTS;

	nLength = _vehval.irtow.length();

	// if there is more than one tow info
	if (nLength >0)
	{
		pBreakdown->irtow.SetSize(nLength);

		for (int i =0; i<nLength;i++)
		{
			pBreakdown->irtow[i].ARRI_DATE = _vehval.irtow[i].ARRI_DATE/1000;
			pBreakdown->irtow[i].CAR_PARK_NO = _vehval.irtow[i].CAR_PARK_NO;
			pBreakdown->irtow[i].DEPART_DATE = _vehval.irtow[i].DEPART_DATE/1000;
			pBreakdown->irtow[i].IR_ID= _vehval.irtow[i].IR_ID;
			pBreakdown->irtow[i].NOTIFY_DATE = _vehval.irtow[i].NOTIFY_DATE/1000;
			pBreakdown->irtow[i].OFFICER_NAME = _vehval.irtow[i].OFFICER_NAME;
			pBreakdown->irtow[i].TC_REPORT_NO = _vehval.irtow[i].TC_REPORT_NO;
			pBreakdown->irtow[i].TOWED_VEH_CAT = _vehval.irtow[i].TOWED_VEH_CAT;
			pBreakdown->irtow[i].TOWED_VEH_NO = _vehval.irtow[i].TOWED_VEH_NO;
			pBreakdown->irtow[i].TOWING_COMPANY = _vehval.irtow[i].TOWING_COMPANY;
			pBreakdown->irtow[i].TOWING_TYPE = _vehval.irtow[i].TOWING_TYPE;
			pBreakdown->irtow[i].TOWING_VEH_CAT = _vehval.irtow[i].TOWING_VEH_CAT;
			pBreakdown->irtow[i].TOWING_VEH_NO = _vehval.irtow[i].TOWING_VEH_NO;
		}
	}

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_VehBreakdown);
			break;
		case 1:
			//Tunnel, not implemented yet.
			pApp->LaunchElsAllView(ELS_Tunnel_VehBreakdown);
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_VehBreakdown);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_VehBreakdown);
			else
				pApp->LaunchElsAllView(ELS_Junction_VehBreakdown);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetWeather(CIRDataBase *pIrIncident, CIRDataWeather *pWeather, itransport::Itpt_IR_var  ret_IR)
{
	GetWeather(pIrIncident, pWeather, *ret_IR);
}

void CIRHandling::GetWeather(CIRDataBase *pIrIncident, CIRDataWeather *pWeather, itransport::Itpt_IR&  ret_IR)
{
	itransport::IR_Weather   _weatherval;
	itransport::_extract_from_any(ret_IR.irtype, _weatherval);
	pWeather->IR_ID = _weatherval.IR_ID;
	pWeather->OPINION = _weatherval.OPINION;
	pWeather->START_TIME = _weatherval.START_TIME/1000;
	pWeather->VISIBILITY = _weatherval.VISIBILITY;
	pWeather->WEATHER_DETAIL = _weatherval.WEATHER_DETAIL;
	pWeather->WEATHER_EVENT =  _weatherval.WEATHER_EVENT;
	pWeather->COMMENTS  = pIrIncident->COMMENTS;

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Weather);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Weather);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_Weather);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_Weather);
			else
				pApp->LaunchElsAllView(ELS_Junction_Weather);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetObstacle(CIRDataBase *pIrIncident, CIRDataObstacle *pObstacle, itransport::Itpt_IR_var  ret_IR)
{
	GetObstacle(pIrIncident, pObstacle, *ret_IR);
}

void CIRHandling::GetObstacle(CIRDataBase *pIrIncident, CIRDataObstacle *pObstacle, itransport::Itpt_IR&  ret_IR)
{
	int nLength(-1);
	itransport::IR_Obstacle  _obstval;
	itransport::_extract_from_any(ret_IR.irtype, _obstval);
	pObstacle->IR_ID  = _obstval.IR_ID;
	pObstacle->OBSTACLE_TYPE = _obstval.OBSTACLE_TYPE;
	pObstacle->OBSTACLE_TYPE_OTH = _obstval.OBSTACLE_TYPE_OTH;
	pObstacle->START_TIME = _obstval.START_TIME/1000;
	pObstacle->TIME_OF_REMOVAL = _obstval.TIME_OF_REMOVAL/1000;
	pObstacle->COMMENTS  = pIrIncident->COMMENTS;
	nLength = _obstval.irtow.length();

	// if there is more than one tow info
	if (nLength >0)
	{
		pObstacle->irtow.SetSize(nLength);
		for (int i =0; i<nLength;i++)
		{
			pObstacle->irtow[i].ARRI_DATE = _obstval.irtow[i].ARRI_DATE/1000;
			pObstacle->irtow[i].CAR_PARK_NO = _obstval.irtow[i].CAR_PARK_NO;
			pObstacle->irtow[i].DEPART_DATE = _obstval.irtow[i].DEPART_DATE/1000;
			pObstacle->irtow[i].IR_ID= _obstval.irtow[i].IR_ID;
			pObstacle->irtow[i].NOTIFY_DATE = _obstval.irtow[i].NOTIFY_DATE/1000;
			pObstacle->irtow[i].OFFICER_NAME = _obstval.irtow[i].OFFICER_NAME;
			pObstacle->irtow[i].TC_REPORT_NO = _obstval.irtow[i].TC_REPORT_NO;
			pObstacle->irtow[i].TOWED_VEH_CAT = _obstval.irtow[i].TOWED_VEH_CAT;
			pObstacle->irtow[i].TOWED_VEH_NO = _obstval.irtow[i].TOWED_VEH_NO;
			pObstacle->irtow[i].TOWING_COMPANY = _obstval.irtow[i].TOWING_COMPANY;
			pObstacle->irtow[i].TOWING_TYPE = _obstval.irtow[i].TOWING_TYPE;
			pObstacle->irtow[i].TOWING_VEH_CAT = _obstval.irtow[i].TOWING_VEH_CAT;
			pObstacle->irtow[i].TOWING_VEH_NO = _obstval.irtow[i].TOWING_VEH_NO;
		}
	}
	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Obstacles);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Obstacles);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_Obstacles);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_Obstacles);
			else
				pApp->LaunchElsAllView(ELS_Junction_Obstacles);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetRoadBlock(CIRDataBase *pIrIncident, CIRDataRoadBlock *pRoadBlock, itransport::Itpt_IR_var  ret_IR)
{
	GetRoadBlock(pIrIncident, pRoadBlock, *ret_IR);
}

void CIRHandling::GetRoadBlock(CIRDataBase *pIrIncident, CIRDataRoadBlock *pRoadBlock, itransport::Itpt_IR& ret_IR)
{
	itransport::IR_RoadBlock _rdblkval;
	itransport::_extract_from_any(ret_IR.irtype, _rdblkval);
	pRoadBlock->COMMENTS = pIrIncident->COMMENTS;
	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_RoadBlock);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_RoadBlock);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_RoadBlock);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_RoadBlock);
			else
				pApp->LaunchElsAllView(ELS_Junction_RoadBlock);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetSlowTraffic(CIRDataBase *pIrIncident, CIRDataSlowTraffic *pSlowTraffic, itransport::Itpt_IR_var  ret_IR)
{
	GetSlowTraffic(pIrIncident, pSlowTraffic, *ret_IR);
}

void CIRHandling::GetSlowTraffic(CIRDataBase *pIrIncident, CIRDataSlowTraffic *pSlowTraffic, itransport::Itpt_IR& ret_IR)
{
	itransport::IR_SlowTraffic _slowtraffval;
	itransport::_extract_from_any(ret_IR.irtype, _slowtraffval);
	pSlowTraffic->IR_ID = _slowtraffval.IR_ID;
	pSlowTraffic->START_TIME = _slowtraffval.START_TIME/1000;
	pSlowTraffic->TRAFFIC_STATE = _slowtraffval.TRAFFIC_STATE;
	pSlowTraffic->COMMENTS = pIrIncident->COMMENTS;
	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_SlowTraffic);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_SlowTraffic);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_SlowTraffic);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_SlowTraffic);
			else
				pApp->LaunchElsAllView(ELS_Junction_SlowTraffic);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetMiscellaneous(CIRDataBase *pIrIncident, CIRDataMiscellaneous *pMisc, itransport::Itpt_IR_var  ret_IR)
{
	GetMiscellaneous(pIrIncident, pMisc, *ret_IR);
}

void CIRHandling::GetMiscellaneous(CIRDataBase *pIrIncident, CIRDataMiscellaneous *pMisc, itransport::Itpt_IR& ret_IR)
{
	itransport::IR_Miscellaneous _miscval;
	itransport::_extract_from_any(ret_IR.irtype, _miscval);
	pMisc->COMMENTS = pIrIncident->COMMENTS;
	pMisc->SITUATION = _miscval.SITUATION_TYPE;			//WangDa added for MCE version

	int nLength(-1);
	nLength = _miscval.irtow.length();

	// if there is more than one tow info
	if (nLength >0)
	{
		pMisc->irtow.SetSize(nLength);
		for (int i =0; i<nLength;i++)
		{
			pMisc->irtow[i].ARRI_DATE = _miscval.irtow[i].ARRI_DATE/1000;
			pMisc->irtow[i].CAR_PARK_NO = _miscval.irtow[i].CAR_PARK_NO;
			pMisc->irtow[i].DEPART_DATE = _miscval.irtow[i].DEPART_DATE/1000;
			pMisc->irtow[i].IR_ID= _miscval.irtow[i].IR_ID;
			pMisc->irtow[i].NOTIFY_DATE = _miscval.irtow[i].NOTIFY_DATE/1000;
			pMisc->irtow[i].OFFICER_NAME = _miscval.irtow[i].OFFICER_NAME;
			pMisc->irtow[i].TC_REPORT_NO = _miscval.irtow[i].TC_REPORT_NO;
			pMisc->irtow[i].TOWED_VEH_CAT = _miscval.irtow[i].TOWED_VEH_CAT;
			pMisc->irtow[i].TOWED_VEH_NO = _miscval.irtow[i].TOWED_VEH_NO;
			pMisc->irtow[i].TOWING_COMPANY = _miscval.irtow[i].TOWING_COMPANY;
			pMisc->irtow[i].TOWING_TYPE = _miscval.irtow[i].TOWING_TYPE;
			pMisc->irtow[i].TOWING_VEH_CAT = _miscval.irtow[i].TOWING_VEH_CAT;
			pMisc->irtow[i].TOWING_VEH_NO = _miscval.irtow[i].TOWING_VEH_NO;
		}
	}

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Miscellaneous);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Miscellaneous);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_Miscellaneous);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_Miscellaneous);
			else
				pApp->LaunchElsAllView(ELS_Junction_Miscellaneous);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetDiversion(CIRDataBase *pIrIncident, CIRDataDiversion *pDiversion, itransport::Itpt_IR_var  ret_IR)
{
	GetDiversion(pIrIncident, pDiversion, *ret_IR);
}

void CIRHandling::GetDiversion(CIRDataBase *pIrIncident, CIRDataDiversion *pDiversion, itransport::Itpt_IR& ret_IR)
{
	itransport::IR_Diversion _diversionval;
	itransport::_extract_from_any(ret_IR.irtype, _diversionval);
	pDiversion->COMMENTS = pIrIncident->COMMENTS;
	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Diversion);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Diversion);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_Diversion);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_Diversion);
			else
				pApp->LaunchElsAllView(ELS_Junction_Diversion);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetUnattendedVehicle(CIRDataBase *pIrIncident, CIRDataUnattendedVehicle *pUnattended, itransport::Itpt_IR_var  ret_IR)
{
	GetUnattendedVehicle(pIrIncident, pUnattended, *ret_IR);
}

void CIRHandling::GetUnattendedVehicle(CIRDataBase *pIrIncident, CIRDataUnattendedVehicle *pUnattended, itransport::Itpt_IR& ret_IR)
{
	int nLength(-1);
	itransport::IR_UnattendedVehicle _unattendval;

	itransport::_extract_from_any(ret_IR.irtype, _unattendval);
	pUnattended->CL_BY_TP = _unattendval.CL_BY_TP;
	pUnattended->CL_TP_OFFICER = _unattendval.CL_TP_OFFICER;
	pUnattended->DAMAGE = _unattendval.DAMAGE;
	pUnattended->DANGER_TYPE = _unattendval.DANGER_TYPE;
	pUnattended->DANGER_TYPE_OTH = _unattendval.DANGER_TYPE_OTH;
	pUnattended->IR_ID = _unattendval.IR_ID;
	pUnattended->OTH = _unattendval.OTH;
	pUnattended->START_TIME = _unattendval.START_TIME/1000;
	pUnattended->TIME_OF_REMOVAL = _unattendval.TIME_OF_REMOVAL/1000;
	pUnattended->VALUABLE = _unattendval.VALUABLE;
	pUnattended->COMMENTS = pIrIncident->COMMENTS;
	nLength = _unattendval.irtow.length();

	// if there is more than one tow info
	if (nLength >0)
	{
		pUnattended->irtow.SetSize(nLength);
		for (int i =0; i<nLength;i++)
		{
			pUnattended->irtow[i].ARRI_DATE = _unattendval.irtow[i].ARRI_DATE/1000;
			pUnattended->irtow[i].CAR_PARK_NO = _unattendval.irtow[i].CAR_PARK_NO;
			pUnattended->irtow[i].DEPART_DATE = _unattendval.irtow[i].DEPART_DATE/1000;
			pUnattended->irtow[i].IR_ID= _unattendval.irtow[i].IR_ID;
			pUnattended->irtow[i].NOTIFY_DATE = _unattendval.irtow[i].NOTIFY_DATE/1000;
			pUnattended->irtow[i].OFFICER_NAME = _unattendval.irtow[i].OFFICER_NAME;
			pUnattended->irtow[i].TC_REPORT_NO = _unattendval.irtow[i].TC_REPORT_NO;
			pUnattended->irtow[i].TOWED_VEH_CAT = _unattendval.irtow[i].TOWED_VEH_CAT;
			pUnattended->irtow[i].TOWED_VEH_NO = _unattendval.irtow[i].TOWED_VEH_NO;
			pUnattended->irtow[i].TOWING_COMPANY = _unattendval.irtow[i].TOWING_COMPANY;
			pUnattended->irtow[i].TOWING_TYPE = _unattendval.irtow[i].TOWING_TYPE;
			pUnattended->irtow[i].TOWING_VEH_CAT = _unattendval.irtow[i].TOWING_VEH_CAT;
			pUnattended->irtow[i].TOWING_VEH_NO = _unattendval.irtow[i].TOWING_VEH_NO;
		}
	}

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_UnattendedVeh);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_UnattendedVeh);
			//Tunnel, not implemented yet.
			break;
		case 2:
			pApp->LaunchElsAllView(ELS_Art_UnattendedVeh);
			break;
		case 3:
			if (pIrIncident->LOC_CODE != 3)
				pApp->LaunchElsAllView(ELS_EA_UnattendedVeh);
			else
				pApp->LaunchElsAllView(ELS_Junction_UnattendedVeh);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
	}
}

void CIRHandling::GetFire(CIRDataBase *pIrIncident, CIRDataFire *pFire, itransport::Itpt_IR_var  ret_IR)
{
	GetFire(pIrIncident, pFire, *ret_IR);
}

void CIRHandling::GetFire(CIRDataBase *pIrIncident, CIRDataFire *pFire, itransport::Itpt_IR& ret_IR)
{
	itransport::IR_Fire _fireval;
	itransport::_extract_from_any(ret_IR.irtype, _fireval);
	pFire->COMMENTS = pIrIncident->COMMENTS;

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_Fire);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_Fire);
			break;
			//	case 2:
			//		pApp->LaunchElsAllView(ELS_Art_Fire);
			//		break;
	}
}

void CIRHandling::GetPlantFailure(CIRDataBase *pIrIncident, CIRDataPlantFailure *pPlantFailure, itransport::Itpt_IR_var  ret_IR)
{
	GetPlantFailure(pIrIncident, pPlantFailure, *ret_IR);
}

void CIRHandling::GetPlantFailure(CIRDataBase *pIrIncident, CIRDataPlantFailure *pPlantFailure, itransport::Itpt_IR&  ret_IR)
{
	itransport::IR_PlantFailure _PlantFailureval;
	itransport::_extract_from_any(ret_IR.irtype, _PlantFailureval);
	pPlantFailure->COMMENTS = pIrIncident->COMMENTS;

	pPlantFailure->IR_ID =  _PlantFailureval.IR_ID ;
	pPlantFailure->START_TIME =_PlantFailureval.START_TIME /1000 ;
	pPlantFailure->failure_type =_PlantFailureval.failure_type ;

	// Expressway
	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_PlantFailure);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_PlantFailure);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
			//	case 2:
			//		pApp->LaunchElsAllView(ELS_Art_PlantFailure);
			//		break;
	}
}

void CIRHandling::GetReverseFlow(CIRDataBase *pIrIncident, CIRDataReverseFlow *pReverseFlow, itransport::Itpt_IR_var  ret_IR)
{
	GetReverseFlow(pIrIncident, pReverseFlow, *ret_IR);
}

void CIRHandling::GetReverseFlow(CIRDataBase *pIrIncident, CIRDataReverseFlow *pReverseFlow, itransport::Itpt_IR&  ret_IR)
{
	itransport::IR_ReverseFlow _ReverseFlowval;
	itransport::_extract_from_any(ret_IR.irtype, _ReverseFlowval);
	pReverseFlow->COMMENTS = pIrIncident->COMMENTS;
	// Expressway

	switch(pIrIncident->LOC_TYPE)
	{
		case 0:
			pApp->LaunchElsAllView(ELS_ReverseFlow);
			break;
		case 1:
			pApp->LaunchElsAllView(ELS_Tunnel_ReverseFlow);
			break;
		default:
			AfxMessageBox("Invalid location type: " + StringUtil::toString(pIrIncident->LOC_TYPE));
			//	case 2:
			//		pApp->LaunchElsAllView(ELS_Art_ReverseFlow);
			//		break;
	}
}

BOOL CIRHandling::UpdateHistIR(CString UserId, CIRDataBase *pIrIncident)		//*YL*
{
	itransport::Itpt_IR tmpIR;
	ConvertIRStructure(pIrIncident, tmpIR);

	BOOL bRet = pCorbaClient->UpdateHistIR(UserId, tmpIR);

	return bRet;
}

BOOL CIRHandling::UpdateHistJunctionIR(JunctionType junctionType,
	   	CString UserId, CIRDataBase *pIrIncident1,
		CIRDataBase *pIrIncident2,
		CIRDataBase *pIrIncident3,
		CIRDataBase *pIrIncident4)
{
	itransport::Itpt_IR tmpIR1, tmpIR2, tmpIR3, tmpIR4;
	ConvertIRStructure(pIrIncident1, tmpIR1);
	ConvertIRStructure(pIrIncident2, tmpIR2);
	ConvertIRStructure(pIrIncident3, tmpIR3);
	ConvertIRStructure(pIrIncident4, tmpIR4);
	itransport::Itpt_IR_Seq_var ir_seq = new itransport::Itpt_IR_Seq;
	ir_seq->length(junctionType);

	switch(junctionType)
	{
		case CROSS_JUNCTION:
			(*ir_seq)[3] = tmpIR4;
		case T_JUNCTION:
			(*ir_seq)[2] = tmpIR3;
		case T_JUNCTION_SPECIAL:
			(*ir_seq)[1] = tmpIR2;
		default:
			(*ir_seq)[0] = tmpIR1;
	}

	BOOL bRet = pCorbaClient->UpdateHistJunctionIR(UserId, ir_seq);

	return bRet;
}

CElsAllView * CIRHandling::FindIRWindow(long ir_id)
{
	CElsAllView *elsAllView = NULL;

	try{
		EnterCriticalSection(&CriticalSection);

		int nSize = active_ir_array.GetSize();

		for (int i=0; i<nSize; i++)
		{
			elsAllView = (CElsAllView*)(active_ir_array.ElementAt(i));
			//log.Trace("CIRHandling::FindIRWindow()", "IR ID = " + StringUtil::toString(ir_id)
					//+ "; current window's ir id = " + StringUtil::toString(elsAllView->GetIRID()));

			if (ir_id == elsAllView->GetIRID())
				break;
			else
				elsAllView = NULL;
		}

		LeaveCriticalSection(&CriticalSection);
	}

	catch(...)
	{
		LeaveCriticalSection(&CriticalSection);

		CString sMsg;
		sMsg.Format("ir id is: %d", ir_id);
		log.InsertExceptionError(_T("CIRHandling::FindIRWindow"), sMsg);
	}

	return elsAllView;
}

void CIRHandling::UpdateUIContents(CString sIR_Type,
		CIRDataBase *pIrIncident, itransport::Itpt_IR_var& ret_IR)
{
	CIWErrorLog log;
	log.Trace("CIRHandling::UpdateUIContents()", "Starts");
	CIRDataAccident *pAccident = new CIRDataAccident();
	CIRDataDiversion *pDiversion = new CIRDataDiversion();
	CIRDataMiscellaneous *pMisc = new CIRDataMiscellaneous();
	CIRDataObstacle *pObstacle = new CIRDataObstacle();
	CIRDataRoadBlock *pRoadBlock = new CIRDataRoadBlock();
	CIRDataUnattendedVehicle *pUnattended = new CIRDataUnattendedVehicle();
	CIRDataVehicleBreakdown *pBreakdown = new CIRDataVehicleBreakdown();
	CIRDataRoadWork			*pRoadwork = new CIRDataRoadWork();
	CIRDataSlowTraffic		*pSlowTraffic = new CIRDataSlowTraffic();
	CIRDataWeather			*pWeather = new CIRDataWeather();

	sRoadName= pIrIncident->ROAD_NAME;

	//KPE type
	CIRDataFire			   *pFire = new CIRDataFire();
	CIRDataPlantFailure	   *pPlantFailure = new CIRDataPlantFailure();
	CIRDataReverseFlow	   *pReverseFlow = new CIRDataReverseFlow();

	switch(ret_IR->irmain.TYPE)
	{
		case TYPE_Accident:
			GetAccident(pIrIncident, pAccident, ret_IR);
			break;
		case TYPE_RoadWork:
			GetRoadWork(pIrIncident, pRoadwork, ret_IR);
			break;
		case TYPE_VehicleBreakdown:
			GetVehicleBreakdown(pIrIncident, pBreakdown, ret_IR);
			break;
		case TYPE_Weather:
			GetWeather(pIrIncident, pWeather, ret_IR);
			break;
		case  TYPE_Obstacle:
			GetObstacle(pIrIncident, pObstacle, ret_IR);
			break;
		case TYPE_RoadBlock:
			GetRoadBlock(pIrIncident, pRoadBlock, ret_IR);
			break;
		case TYPE_SlowTraffic:
			GetSlowTraffic(pIrIncident, pSlowTraffic, ret_IR);
			break;
		case TYPE_Miscellaneous:
			GetMiscellaneous(pIrIncident, pMisc, ret_IR);
			break;
		case TYPE_Diversion:
			GetDiversion(pIrIncident, pDiversion, ret_IR);
			break;
		case TYPE_UnattendedVehicle:
			GetUnattendedVehicle(pIrIncident, pUnattended, ret_IR);
			break;
		case TYPE_Fire:
			GetFire(pIrIncident, pFire, ret_IR);
			break;
		case TYPE_PlantFailure:
			GetPlantFailure(pIrIncident, pPlantFailure, ret_IR);
			break;
		case TYPE_ReverseFlow:
			GetReverseFlow(pIrIncident, pReverseFlow, ret_IR);
			break;
	}

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView=mdiChildWnd->GetActiveView();

	if(currentView!=NULL)
	{
		try
		{
			if(currentView->IsKindOf( RUNTIME_CLASS( CElsAllView )) )
			{
				CElsAllView * elsAllView=((CElsAllView *)currentView);
				elsAllView->sCurrentIRType = sIR_Type;

				elsAllView->SetIRID(pIrIncident->IR_ID);
				if (sIR_Type.CompareNoCase(_T("History")) == 0)
				{
					elsAllView->m_pElsDlg4.LockButton(true);
				}

				if (pIrIncident->bIrSaveButton)
					elsAllView->bEditEnable = true;   // Enable Save Button
				else
					elsAllView->bEditEnable = false; //  Disable Save Button

				if (pIrIncident->LOC_TYPE == EMAS_ARTERIAL)
				{
					//Adding data for hidden fields that are not shown on UI
					elsAllView->m_ElsExpressBaseDlg.stIrRec.UP_NODE_ID      =
						pIrIncident->UP_NODE_ID;
					elsAllView->m_ElsExpressBaseDlg.stIrRec.DN_NODE_ID
						= pIrIncident->DN_NODE_ID;
					elsAllView->m_ElsExpressBaseDlg.stIrRec.UP_NODE_DESC
						= pIrIncident->UP_NODE_DESC;
					elsAllView->m_ElsExpressBaseDlg.stIrRec.DN_NODE_DESC
						= pIrIncident->DN_NODE_DESC;
					elsAllView->m_ElsExpressBaseDlg.stIrRec.UP_NODE_SITE_ID
						= pIrIncident->UP_NODE_SITE_ID;
					elsAllView->m_ElsExpressBaseDlg.stIrRec.DN_NODE_SITE_ID
						= pIrIncident->DN_NODE_SITE_ID;
					elsAllView->m_ElsExpressBaseDlg.stIrRec.DIST_TO_UPNODE
						= pIrIncident->DIST_TO_UPNODE;
				}
				switch(pIrIncident->LOC_TYPE)
				{
					case EXPRESSWAY: // Expressway
					case TUNNEL: // Tunnel
					case EMAS_ARTERIAL:
						elsAllView->m_ElsExpressBaseDlg.SetTextField(pIrIncident);
						elsAllView->m_pElsDlg2.InsertPartnerRecord(pIrIncident);
						elsAllView->m_pElsDlg3.SetTextField(pIrIncident);
						switch(elsAllView->m_ElsExpressBaseDlg.eElsType)
						{
							case ELS_Accident:
							case ELS_EA_Accident:
							case ELS_Tunnel_Accident:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Accident.SetTextField(pAccident);
								elsAllView->m_pElsDlg2.InsertTowRecord(pAccident);
								elsAllView->m_pElsDlg3.SetRemovalTime(pAccident);
								break;
							case ELS_Roadworks:
							case ELS_EA_Roadworks:
							case ELS_Tunnel_Roadworks:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Roadworks.SetTextField(pRoadwork);
								elsAllView->m_pElsDlg2.InsertTowRecord(pRoadwork);
								break;
							case ELS_UnattendedVeh:
							case ELS_EA_UnattendedVeh:
							case ELS_Tunnel_UnattendedVeh:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1UnattendVeh.SetTextField(pUnattended);
								elsAllView->m_pElsDlg2.InsertTowRecord(pUnattended);
								elsAllView->m_pElsDlg3.SetRemovalTime(pUnattended);
								break;

							case ELS_VehBreakdown:
							case ELS_EA_VehBreakdown:
							case ELS_Tunnel_VehBreakdown:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1VehBreakdown.SetTextField(pBreakdown);
								elsAllView->m_pElsDlg2.InsertTowRecord(pBreakdown);
								elsAllView->m_pElsDlg3.SetRemovalTime(pBreakdown);
								break;
							case ELS_Obstacles:
							case ELS_EA_Obstacles:
							case ELS_Tunnel_Obstacles:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Obstacle.SetTextField(pObstacle);
								elsAllView->m_pElsDlg2.InsertTowRecord(pObstacle);
								elsAllView->m_pElsDlg3.SetRemovalTime(pObstacle);
								break;
							case ELS_RoadBlock:
							case ELS_EA_RoadBlock:
							case ELS_Tunnel_RoadBlock:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Roadblock.SetTextField(pRoadBlock);
								break;
							case ELS_Diversion:
							case ELS_EA_Diversion:
							case ELS_Tunnel_Diversion:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Diversion.SetTextField(pDiversion);
								break;
							case ELS_Miscellaneous:
							case ELS_EA_Miscellaneous:
							case ELS_Tunnel_Miscellaneous:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Miscellance.SetTextField(pMisc);
								elsAllView->m_pElsDlg2.InsertTowRecord(pMisc);
								break;
							case ELS_SlowTraffic:
							case ELS_EA_SlowTraffic:
							case ELS_Tunnel_SlowTraffic:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1SlowTraffic.SetTextField(pSlowTraffic);
								break;
							case ELS_Weather:
							case ELS_EA_Weather:
							case ELS_Tunnel_Weather:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Weather.SetTextField(pWeather);
								break;

								//for KPE by yxb  01/10/2005
							case ELS_Fire:
							case ELS_Tunnel_Fire:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Fire.SetTextField(pFire);
								elsAllView->m_pElsDlg2.InsertTowRecord(pFire);
								break;
							case ELS_PlantFailure:
							case ELS_Tunnel_PlantFailure:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1PlantFailure.SetTextField(pPlantFailure);
								elsAllView->m_pElsDlg2.InsertTowRecord(pPlantFailure);
								break;
							case ELS_ReverseFlow:
							case ELS_Tunnel_ReverseFlow:
								elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1ReverseFlow.SetTextField(pReverseFlow);
								elsAllView->m_pElsDlg2.InsertTowRecord(pReverseFlow);
								break;
						}
						break;

					case ARTERIAL:
						elsAllView->m_ElsArterialBaseDlg.SetTextField(pIrIncident);
						elsAllView->m_pElsDlg2.InsertPartnerRecord(pIrIncident);
						elsAllView->m_pElsDlg3.SetTextField(pIrIncident);
						switch(elsAllView->m_ElsArterialBaseDlg.eElsType)
						{
							case ELS_Art_Accident:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Accident.SetTextField(pAccident);
								elsAllView->m_pElsDlg2.InsertTowRecord(pAccident);
								elsAllView->m_pElsDlg3.SetRemovalTime(pAccident);
								break;
							case ELS_Art_Roadworks:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Roadworks.SetTextField(pRoadwork);
								elsAllView->m_pElsDlg2.InsertTowRecord(pRoadwork);
								break;
							case ELS_Art_UnattendedVeh:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1UnattendVeh.SetTextField(pUnattended);
								elsAllView->m_pElsDlg2.InsertTowRecord(pUnattended);
								elsAllView->m_pElsDlg3.SetRemovalTime(pUnattended);
								break;

							case ELS_Art_VehBreakdown:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1VehBreakdown.SetTextField(pBreakdown);
								elsAllView->m_pElsDlg2.InsertTowRecord(pBreakdown);
								elsAllView->m_pElsDlg3.SetRemovalTime(pBreakdown);

								break;
							case ELS_Art_Obstacles:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Obstacle.SetTextField(pObstacle);
								elsAllView->m_pElsDlg2.InsertTowRecord(pObstacle);
								elsAllView->m_pElsDlg3.SetRemovalTime(pObstacle);
								break;
							case ELS_Art_RoadBlock:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Roadblock.SetTextField(pRoadBlock);
								break;
							case ELS_Art_Diversion:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Diversion.SetTextField(pDiversion);
								break;
							case ELS_Art_Miscellaneous:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Miscellance.SetTextField(pMisc);
								elsAllView->m_pElsDlg2.InsertTowRecord(pMisc);
								break;
							case ELS_Art_SlowTraffic:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1SlowTraffic.SetTextField(pSlowTraffic);
								break;
							case ELS_Art_Weather:
								elsAllView->m_ElsArterialBaseDlg.m_pElsDlg1Weather.SetTextField(pWeather);
								break;
						}

						break;
				}

				// for KPE IR should have different UI by yxb 01/10/2005
				if (IsKPEIR(sRoadName) && (pIrIncident->LOC_TYPE == EXPRESSWAY || pIrIncident->LOC_TYPE == TUNNEL)) {
					elsAllView->m_ElsExpressBaseDlg.DisableEditFields(FALSE);
					elsAllView->m_ElsExpressBaseDlg.DisableEditFieldsForKPEIR(false);
					elsAllView->m_pElsDlg2.DisableEditFields(false);
					elsAllView->m_pElsDlg3.DisableEditFields(false);
					elsAllView->m_pElsDlg4.DisableSimulateIP(false);

					elsAllView->GetDlgItem(ID_SAVE)->SetWindowText(_T("Validate"));
					elsAllView->m_ElsExpressBaseDlg.GetDlgItem(IDC_STATIC_ELS1)->SetWindowText(_T("KPE/MCE ID"));		//WangDa modified for MCE version
					elsAllView->m_ElsExpressBaseDlg.GetDlgItem(IDC_STATIC_ELS2)->ShowWindow(SW_HIDE);
					elsAllView->m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID2)->ShowWindow(SW_HIDE);
				}

				elsAllView->m_pElsDlg4.SetIPStatus(pIrIncident->TEM_AP_STATUS);

				elsAllView->Invalidate(FALSE);
				elsAllView->UpdateWindow();
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	//	delete pIrIncident;
	delete pAccident;
	delete pDiversion;
	delete pMisc;
	delete pObstacle;
	delete pRoadBlock;
	delete pUnattended;
	delete pBreakdown;
	delete pRoadwork;
	delete pSlowTraffic;
	delete pWeather;

	delete pFire;
	delete pPlantFailure;
	delete pReverseFlow;
	log.Trace("CIRHandling::UpdateUIContents()", "Ends");
}

void CIRHandling::UpdateUIContentsJunctionIr(CString sIR_Type, CIRDataBase *pIrIncident, itransport::Itpt_IR_Seq_var& ret_IR_list)
{
	int length = ret_IR_list->length();  
	if (!JunctionIrLengthValid(length))
	{
		AfxMessageBox("Invalid junction IR. Length = " + StringUtil::toString(length));
		return;
	}
	CIRDataBase irMain, irSub1, irSub2, irSub3;
	itransport::Itpt_IR ir_main, ir_sub_1, ir_sub_2, ir_sub_3;
	ir_main = (*ret_IR_list)[0];
	ConvertBackIRStructure(ir_main, &irMain);
	if (length >= 2)
		ir_sub_1 = (*ret_IR_list)[1];
		ConvertBackIRStructure(ir_sub_1, &irSub1);
	if (length >= 3)
	{
		ir_sub_2 = (*ret_IR_list)[2];
		ConvertBackIRStructure(ir_sub_2, &irSub2);
	}
	if (length == 4)
	{
		ir_sub_3 = (*ret_IR_list)[3];
		ConvertBackIRStructure(ir_sub_3, &irSub3);
	}

	CIRDataAccident *pAccident            = new CIRDataAccident();
	CIRDataDiversion *pDiversion          = new CIRDataDiversion();
	CIRDataMiscellaneous *pMisc           = new CIRDataMiscellaneous();
	CIRDataObstacle *pObstacle            = new CIRDataObstacle();
	CIRDataRoadBlock *pRoadBlock          = new CIRDataRoadBlock();
	CIRDataUnattendedVehicle *pUnattended = new CIRDataUnattendedVehicle();
	CIRDataVehicleBreakdown *pBreakdown   = new CIRDataVehicleBreakdown();
	CIRDataRoadWork	*pRoadwork            = new CIRDataRoadWork();
	CIRDataSlowTraffic *pSlowTraffic      = new CIRDataSlowTraffic();
	CIRDataWeather *pWeather              = new CIRDataWeather();

	sRoadName= pIrIncident->ROAD_NAME;

	switch(ir_main.irmain.TYPE)
	{
		case TYPE_Accident:
			GetAccident(pIrIncident, pAccident, ir_main);
			break;
		case TYPE_RoadWork:
			GetRoadWork(pIrIncident, pRoadwork, ir_main);
			break;
		case TYPE_VehicleBreakdown:
			GetVehicleBreakdown(pIrIncident, pBreakdown, ir_main);
			break;
		case TYPE_Weather:
			GetWeather(pIrIncident, pWeather, ir_main);
			break;
		case  TYPE_Obstacle:
			GetObstacle(pIrIncident, pObstacle, ir_main);
			break;
		case TYPE_RoadBlock:
			GetRoadBlock(pIrIncident, pRoadBlock, ir_main);
			break;
		case TYPE_SlowTraffic:
			GetSlowTraffic(pIrIncident, pSlowTraffic, ir_main);
			break;
		case TYPE_Miscellaneous:
			GetMiscellaneous(pIrIncident, pMisc, ir_main);
			break;
		case TYPE_Diversion:
			GetDiversion(pIrIncident, pDiversion, ir_main);
			break;
		case TYPE_UnattendedVehicle:
			GetUnattendedVehicle(pIrIncident, pUnattended, ir_main);
			break;
	}

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView=mdiChildWnd->GetActiveView();

	if(currentView!=NULL)
	{
		try
		{
			if(currentView->IsKindOf( RUNTIME_CLASS( CElsAllView )) )
			{
				CElsAllView * elsAllView=((CElsAllView *)currentView);
				elsAllView->sCurrentIRType = sIR_Type;

				elsAllView->SetIRID(pIrIncident->IR_ID);
				if (sIR_Type.CompareNoCase(_T("History")) == 0)
				{
					elsAllView->m_pElsDlg4.LockButton(true);
				}

				if (pIrIncident->bIrSaveButton)
					elsAllView->bEditEnable = true;   // Enable Save Button
				else
					elsAllView->bEditEnable = false; //  Disable Save Button

				//Adding data for hidden fields that are not shown on UI
				elsAllView->m_ElsExpressBaseDlg.stIrRec.UP_NODE_ID      =
					pIrIncident->UP_NODE_ID;
				elsAllView->m_ElsExpressBaseDlg.stIrRec.DN_NODE_ID
					= pIrIncident->DN_NODE_ID;
				elsAllView->m_ElsExpressBaseDlg.stIrRec.UP_NODE_DESC
					= pIrIncident->UP_NODE_DESC;
				elsAllView->m_ElsExpressBaseDlg.stIrRec.DN_NODE_DESC
					= pIrIncident->DN_NODE_DESC;
				elsAllView->m_ElsExpressBaseDlg.stIrRec.UP_NODE_SITE_ID
					= pIrIncident->UP_NODE_SITE_ID;
				elsAllView->m_ElsExpressBaseDlg.stIrRec.DN_NODE_SITE_ID
					= pIrIncident->DN_NODE_SITE_ID;
				elsAllView->m_ElsExpressBaseDlg.stIrRec.DIST_TO_UPNODE
					= pIrIncident->DIST_TO_UPNODE;


				elsAllView->m_pElsJunctionDlg3.newJunctionIr = false;
				elsAllView->m_pElsJunctionDlg3.SetJunctionType((JunctionType)length);
				switch (length)
				{
					case 4:
						elsAllView->m_pElsJunctionDlg3.SetTextField4(&irSub3);
						elsAllView->m_pElsJunctionDlg3.SetIrSubIncident3(&irSub3);
					case 3:
						elsAllView->m_pElsJunctionDlg3.SetTextField3(&irSub2);
						elsAllView->m_pElsJunctionDlg3.SetIrSubIncident2(&irSub2);
					case 2:
						elsAllView->m_pElsJunctionDlg3.SetTextField2(&irSub1);
						elsAllView->m_pElsJunctionDlg3.SetIrSubIncident1(&irSub1);
					default:
						elsAllView->m_ElsExpressBaseDlg.SetTextField(pIrIncident);
						elsAllView->m_pElsDlg2.InsertPartnerRecord(pIrIncident);
						elsAllView->m_pElsJunctionDlg3.SetTextField1(&irMain);
				}

				switch(elsAllView->m_ElsExpressBaseDlg.eElsType)
				{
					case ELS_Junction_Accident:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Accident.SetTextField(pAccident);
						elsAllView->m_pElsDlg2.InsertTowRecord(pAccident);
						elsAllView->m_pElsJunctionDlg3.SetRemovalTime(pAccident);
						break;
					case ELS_Junction_Roadworks:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Roadworks.SetTextField(pRoadwork);
						elsAllView->m_pElsDlg2.InsertTowRecord(pRoadwork);
						break;
					case ELS_Junction_UnattendedVeh:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1UnattendVeh.SetTextField(pUnattended);
						elsAllView->m_pElsDlg2.InsertTowRecord(pUnattended);
						elsAllView->m_pElsJunctionDlg3.SetRemovalTime(pUnattended);
						break;
					case ELS_Junction_VehBreakdown:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1VehBreakdown.SetTextField(pBreakdown);
						elsAllView->m_pElsDlg2.InsertTowRecord(pBreakdown);
						elsAllView->m_pElsJunctionDlg3.SetRemovalTime(pBreakdown);
						break;
					case ELS_Junction_Obstacles:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Obstacle.SetTextField(pObstacle);
						elsAllView->m_pElsDlg2.InsertTowRecord(pObstacle);
						elsAllView->m_pElsJunctionDlg3.SetRemovalTime(pObstacle);
						break;
					case ELS_Junction_RoadBlock:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Roadblock.SetTextField(pRoadBlock);
						break;
					case ELS_Junction_Diversion:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Diversion.SetTextField(pDiversion);
						break;
					case ELS_Junction_Miscellaneous:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Miscellance.SetTextField(pMisc);
						elsAllView->m_pElsDlg2.InsertTowRecord(pMisc);
						break;
					case ELS_Junction_SlowTraffic:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1SlowTraffic.SetTextField(pSlowTraffic);
						break;
					case ELS_Junction_Weather:
						elsAllView->m_ElsExpressBaseDlg.m_pElsDlg1Weather.SetTextField(pWeather);
						break;

				}

				elsAllView->m_pElsDlg4.SetIPStatus(pIrIncident->TEM_AP_STATUS);
				elsAllView->Invalidate(FALSE);
				elsAllView->UpdateWindow();
			}
		}
		catch (CException* ex)
		{
			ex->ReportError();
			ex->Delete();
		}
	}
	delete pAccident;
	delete pDiversion;
	delete pMisc;
	delete pObstacle;
	delete pRoadBlock;
	delete pUnattended;
	delete pBreakdown;
	delete pRoadwork;
	delete pSlowTraffic;
	delete pWeather;
}

void CIRHandling::IPWithGlideCmd(itransport::IP_WithGlideCmd ip_with_glide)
{
	if (pFrame == NULL)
		return;

	if (pFrame->IsMainFrameVisible() == false)
		return;

	if (pFrame->m_pIRListView == NULL)
		return;

	CElsListView *pView = (CElsListView*)(pFrame->m_pIRListView)->GetActiveView();
	if(pView == NULL)
		return;

	try
	{
		long ir_id = ip_with_glide.ir_id;
		long glide_flag = ip_with_glide.glideRelatedIPFlag;
		pView->IPwithGlideCmd(ir_id, glide_flag);
	}

	catch (...)
	{
		log.InsertExceptionError(_T("CIRHandling::IPWithGlideCmd\t"), _T(""));
		return;
	}
}

//---------- Merge the SendIR and UpdateHisIR data type conversion -----
//-----------Fixed the bug of Updating Historical Miscellaneous IR and Road work Tow info

void CIRHandling::ConvertIRStructure(CIRDataBase *pIrIncident, itransport::Itpt_IR &tmpIR)
{
	itransport::IR_Accident tmpAcc;
	itransport::IR_Diversion tmpDiversion;
	itransport::IR_Miscellaneous tmpMisc;
	itransport::IR_Obstacle tmpObs;
	itransport::IR_RoadBlock tmpRoadBlock;
	itransport::IR_UnattendedVehicle tmpUnatted;
	itransport::IR_VehicleBreakdown  tmpBreakdown;
	itransport::IR_RoadWork  tmpRoadwork;
	itransport::IR_SlowTraffic tmpSlowTraffic;
	itransport::IR_Weather tmpWeather;

	itransport::IR_Partner tmpPartner;

	CIRDataAccident *pAccident;
	CIRDataDiversion *pDiversion;
	CIRDataMiscellaneous *pMisc;
	CIRDataObstacle *pObstacle;
	CIRDataRoadBlock *pRoadBlock;
	CIRDataUnattendedVehicle *pUnattended;
	CIRDataVehicleBreakdown *pBreakdown;
	CIRDataRoadWork			*pRoadwork;
	CIRDataSlowTraffic		*pSlowTraffic;
	CIRDataWeather			*pWeather;

	//KPE IR 01/10/2005
	itransport::IR_Fire tmpFire;
	itransport::IR_PlantFailure tmpPlantFailure;
	itransport::IR_ReverseFlow tmpReverseFlow;
	/////////////////////////////////////
	CIRDataFire *pFire;
	CIRDataPlantFailure *pPlantFailure;
	CIRDataReverseFlow *pReverseFlow;
	/////////////////////////////////////

	/////////////Type Conversion, from MFC data type to CORBA type
	tmpIR.irmain.waiting_els = pIrIncident->waiting_els;
	tmpIR.irmain.manual = false;
	tmpIR.irmain.IR_ID = pIrIncident->IR_ID;
	tmpIR.irmain.ELS_ID1 = pIrIncident->ELS_ID1;
	tmpIR.irmain.ELS_ID2 = pIrIncident->ELS_ID2;
	tmpIR.irmain.TEM_AP_STATUS= pIrIncident->TEM_AP_STATUS;
	tmpIR.irmain.ZONE_ID= pIrIncident->ZONE_ID;
	tmpIR.irmain.TYPE= pIrIncident->TYPE;
	tmpIR.irmain.START_TIME= pIrIncident->START_TIME;
	tmpIR.irmain.START_TIME = tmpIR.irmain.START_TIME*1000;
	tmpIR.irmain.ROAD_NAME= pIrIncident->ROAD_NAME;
	tmpIR.irmain.UP_POINT= pIrIncident->UP_POINT;
	tmpIR.irmain.DN_POINT= pIrIncident->DN_POINT;
	tmpIR.irmain.UP_LINK_ID= pIrIncident->UP_LINK_ID;
	tmpIR.irmain.DN_LINK_ID= pIrIncident->DN_LINK_ID;
	tmpIR.irmain.DIST_TO_LINK_UPNODE= pIrIncident->DIST_TO_LINK_UPNODE;
	tmpIR.irmain.START_X_COOR= pIrIncident->START_X_COOR;
	tmpIR.irmain.START_Y_COOR= pIrIncident->START_Y_COOR;
	tmpIR.irmain.END_X_COOR= pIrIncident->END_X_COOR;
	tmpIR.irmain.END_Y_COOR= pIrIncident->END_Y_COOR;
	tmpIR.irmain.LOC_TYPE= pIrIncident->LOC_TYPE;
	tmpIR.irmain.LOC_CODE= pIrIncident->LOC_CODE;
	tmpIR.irmain.VERI_STATE= pIrIncident->VERI_STATE;
	tmpIR.irmain.LANE_BLOCKAGE= pIrIncident->LANE_BLOCKAGE;
	tmpIR.irmain.CAM_ID= pIrIncident->CAM_ID;
	tmpIR.irmain.SOURCE= pIrIncident->SOURCE;
	tmpIR.irmain.SOURCE_OTH= pIrIncident->SOURCE_OTH;
	tmpIR.irmain.COMMENTS= pIrIncident->COMMENTS;
	tmpIR.irmain.END_TIME= pIrIncident->END_TIME;
	tmpIR.irmain.END_TIME = tmpIR.irmain.END_TIME*1000;
	tmpIR.irmain.DIR= pIrIncident->DIR;
	tmpIR.irmain.CAUSE= pIrIncident->CAUSE;
	tmpIR.displayIrId = pIrIncident->DISPLAY_IR_ID;
	tmpIR.irmain.LOC_DETAIL= pIrIncident->LOC_DETAIL;
	tmpIR.nbOfVeh = 0;

	tmpIR.irmain.UP_NODE_ID= pIrIncident->UP_NODE_ID;
	tmpIR.irmain.DN_NODE_ID= pIrIncident->DN_NODE_ID;
	tmpIR.irmain.UP_NODE_DESC= pIrIncident->UP_NODE_DESC;
	tmpIR.irmain.DN_NODE_DESC= pIrIncident->DN_NODE_DESC;
	tmpIR.irmain.UP_NODE_SITE_ID= pIrIncident->UP_NODE_SITE_ID;
	tmpIR.irmain.DN_NODE_SITE_ID= pIrIncident->DN_NODE_SITE_ID;
	tmpIR.irmain.DIST_TO_UPNODE= pIrIncident->DIST_TO_UPNODE;
	tmpIR.irmain.CONGT_STATUS= pIrIncident->CONGT_STATUS;
	tmpIR.irmain.CONGT_START_TIME= pIrIncident->CONGT_START_TIME;
	tmpIR.irmain.CONGT_START_TIME = tmpIR.irmain.CONGT_START_TIME*1000;
	tmpIR.irmain.CONGT_END_TIME= pIrIncident->CONGT_END_TIME;
	tmpIR.irmain.CONGT_END_TIME = tmpIR.irmain.CONGT_END_TIME*1000;
	tmpIR.irmain.Q_END_POINT= pIrIncident->Q_END_POINT;
	tmpIR.irmain.Q_END_X_COOR= pIrIncident->Q_END_X_COOR;
	tmpIR.irmain.Q_END_Y_COOR= pIrIncident->Q_END_Y_COOR;
	tmpIR.irmain.simulated= pIrIncident->simulated;
	tmpIR.important = pIrIncident->important;
	tmpIR.irmain.tunnel_x = pIrIncident->TUNNEL_X_COOR;
	tmpIR.irmain.tunnel_y = pIrIncident->TUNNEL_Y_COOR;

	tmpIR.irmain.FAX_COMMENTS= pIrIncident->FAX_COMMENTS;

	tmpIR.irmain.DISPATCHED_VRS = pIrIncident->DISPATCHED_VRS ;
	tmpIR.irmain.DISPATCHED_LTM = pIrIncident->DISPATCHED_LTM ;

	tmpIR.irmain.DISPATCH_VRS_TIME= pIrIncident->DISPATCH_VRS_TIME;
	tmpIR.irmain.DISPATCH_VRS_TIME = tmpIR.irmain.DISPATCH_VRS_TIME*1000;

	tmpIR.irmain.DISPATCH_LTM_TIME= pIrIncident->DISPATCH_LTM_TIME;
	tmpIR.irmain.DISPATCH_LTM_TIME = tmpIR.irmain.DISPATCH_LTM_TIME*1000;

	// Insert the Partner Datatype
	int nSize = pIrIncident->Partner.GetSize();
	tmpIR.irmain.Partner.length(nSize);
	if (nSize >0)
	{
		// Convert CArray to Corba Seq
		for (CORBA::ULong i = 0; i<nSize;i++)
		{
			tmpPartner.IR_ID = pIrIncident->Partner[i].IR_ID;
			tmpPartner.NOTIFY_DATE = pIrIncident->Partner[i].NOTIFY_DATE;
			tmpPartner.NOTIFY_DATE = tmpPartner.NOTIFY_DATE*1000;
			tmpPartner.ARRI_DATE = pIrIncident->Partner[i].ARRI_DATE;
			tmpPartner.ARRI_DATE = tmpPartner.ARRI_DATE*1000;
			tmpPartner.DEPART_DATE = pIrIncident->Partner[i].DEPART_DATE;
			tmpPartner.DEPART_DATE = tmpPartner.DEPART_DATE*1000;
			tmpPartner.OFFICER_NAME = pIrIncident->Partner[i].OFFICER_NAME;
			tmpPartner.VEH_NUM = pIrIncident->Partner[i].VEH_NUM;
			tmpPartner.TYPE = pIrIncident->Partner[i].TYPE;
			tmpIR.irmain.Partner[i] = tmpPartner;
		}
	}

	////////		Accident	///////////////////////////////////
	if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
	{
		log.Trace("CIRHandling::ConvertIRStructure()", "Ir accident, IRID = " + StringUtil::toString(pAccident->IR_ID));

		tmpAcc.IR_ID = pAccident->IR_ID;
		tmpAcc.START_TIME = pAccident->START_TIME;
		tmpAcc.START_TIME = tmpAcc.START_TIME*1000;
		tmpAcc.TIME_OF_REMOVAL = pAccident->TIME_OF_REMOVAL;
		tmpAcc.TIME_OF_REMOVAL = tmpAcc.TIME_OF_REMOVAL*1000;

		// Accident Type
		tmpAcc.ACC_TYPE = pAccident->ACC_TYPE;
		tmpAcc.ACC_TYPE_OTH = pAccident->ACC_TYPE_OTH;
		tmpAcc.ROAD_STATE = pAccident->ROAD_STATE;
		tmpAcc.FATAL_NO = pAccident->FATAL_NO;
		tmpAcc.SERIOUS_NO = pAccident->SERIOUS_NO;
		tmpAcc.SLIGHT_NO = pAccident->SLIGHT_NO;
		tmpAcc.DAMAGE = pAccident->DAMAGE;
		tmpAcc.DANGER_TYPE = pAccident->DANGER_TYPE;
		tmpAcc.DANGER_TYPE_OTH = pAccident->DANGER_TYPE_OTH;
		tmpIR.nbOfVeh = pAccident->NO_OF_VEH; //Add to the main struct instead of the sub-struct tmpAcc

		nSize = pAccident->irtow.GetSize();

		if (nSize > 0)
		{
			// Alloc buffer for the Sequence
			tmpAcc.irtow.length(nSize);
			for (int i = 0; i<nSize; i++)
			{
				tmpAcc.irtow[i].ARRI_DATE = pAccident->irtow[i].ARRI_DATE;
				tmpAcc.irtow[i].ARRI_DATE  = tmpAcc.irtow[i].ARRI_DATE*1000;
				tmpAcc.irtow[i].CAR_PARK_NO= pAccident->irtow[i].CAR_PARK_NO;
				tmpAcc.irtow[i].DEPART_DATE = pAccident->irtow[i].DEPART_DATE;
				tmpAcc.irtow[i].DEPART_DATE = tmpAcc.irtow[i].DEPART_DATE*1000;
				tmpAcc.irtow[i].IR_ID = pAccident->irtow[i].IR_ID;

				tmpAcc.irtow[i].NOTIFY_DATE = pAccident->irtow[i].NOTIFY_DATE;
				tmpAcc.irtow[i].NOTIFY_DATE = tmpAcc.irtow[i].NOTIFY_DATE*1000;
				tmpAcc.irtow[i].OFFICER_NAME =	pAccident->irtow[i].OFFICER_NAME;
				tmpAcc.irtow[i].TC_REPORT_NO =	pAccident->irtow[i].TC_REPORT_NO;
				tmpAcc.irtow[i].TOWED_VEH_CAT = pAccident->irtow[i].TOWED_VEH_CAT;
				tmpAcc.irtow[i].TOWED_VEH_NO =	pAccident->irtow[i].TOWED_VEH_NO;
				tmpAcc.irtow[i].TOWING_COMPANY = pAccident->irtow[i].TOWING_COMPANY;
				tmpAcc.irtow[i].TOWING_TYPE =	pAccident->irtow[i].TOWING_TYPE;
				tmpAcc.irtow[i].TOWING_VEH_CAT =pAccident->irtow[i].TOWING_VEH_CAT;
				tmpAcc.irtow[i].TOWING_VEH_NO =pAccident->irtow[i].TOWING_VEH_NO;
			}
		}

		itransport::_insert_into_any(tmpIR.irtype, tmpAcc);
		itransport::IR_Accident tmpAcc2;
		itransport::_extract_from_any(tmpIR.irtype, tmpAcc2);
		int accType = tmpAcc2.ACC_TYPE;

		log.Trace("CIRHandling::ConvertIRStructure()", "Ir accident type = " +StringUtil::toString(accType) + "done.");
	}

	//////////		End of Accident		/////////////////////////////////////

	/////////		Diversion			////////////////////////////////////
	if (pDiversion = dynamic_cast<CIRDataDiversion *>(pIrIncident))
	{
		itransport::_insert_into_any(tmpIR.irtype, tmpDiversion);
	}
	///////////		End of Diversion	////////////////////////////////////

	/////////		Miscellanenous		///////////////////////////////////
	if (pMisc = dynamic_cast <CIRDataMiscellaneous *> (pIrIncident))
	{
		tmpMisc.SITUATION_TYPE  = pIrIncident->SITUATION;
		nSize = pMisc->irtow.GetSize();

		if (nSize > 0)
		{
			// Alloc buffer for the Sequence
			tmpMisc.irtow.length(nSize);
			for (int i = 0; i<nSize; i++)
			{
				tmpMisc.irtow[i].ARRI_DATE = pMisc->irtow[i].ARRI_DATE;
				tmpMisc.irtow[i].ARRI_DATE  = tmpMisc.irtow[i].ARRI_DATE*1000;
				tmpMisc.irtow[i].CAR_PARK_NO= pMisc->irtow[i].CAR_PARK_NO;
				tmpMisc.irtow[i].DEPART_DATE = pMisc->irtow[i].DEPART_DATE;
				tmpMisc.irtow[i].DEPART_DATE = tmpMisc.irtow[i].DEPART_DATE*1000;
				tmpMisc.irtow[i].IR_ID = pMisc->irtow[i].IR_ID;

				tmpMisc.irtow[i].NOTIFY_DATE = pMisc->irtow[i].NOTIFY_DATE;
				tmpMisc.irtow[i].NOTIFY_DATE = tmpMisc.irtow[i].NOTIFY_DATE*1000;

				tmpMisc.irtow[i].OFFICER_NAME =	pMisc->irtow[i].OFFICER_NAME;
				tmpMisc.irtow[i].TC_REPORT_NO =	pMisc->irtow[i].TC_REPORT_NO;
				tmpMisc.irtow[i].TOWED_VEH_CAT = pMisc->irtow[i].TOWED_VEH_CAT;
				tmpMisc.irtow[i].TOWED_VEH_NO =	pMisc->irtow[i].TOWED_VEH_NO;
				tmpMisc.irtow[i].TOWING_COMPANY = pMisc->irtow[i].TOWING_COMPANY;
				tmpMisc.irtow[i].TOWING_TYPE =	pMisc->irtow[i].TOWING_TYPE;
				tmpMisc.irtow[i].TOWING_VEH_CAT =pMisc->irtow[i].TOWING_VEH_CAT;
				tmpMisc.irtow[i].TOWING_VEH_NO =pMisc->irtow[i].TOWING_VEH_NO;
			}
		}
		itransport::_insert_into_any(tmpIR.irtype, tmpMisc);
	}

	////////		End of Miscellaneous  /////////////////////////////////

	////////		RoadBlock			 /////////////////////////////////
	if (pRoadBlock = dynamic_cast<CIRDataRoadBlock *> (pIrIncident))
	{
		itransport::_insert_into_any(tmpIR.irtype, tmpRoadBlock);
	}
	///////			End of RoadBlock	///////////////////////////////////

	/////////		Obstacle			////////////////////////////////////
	if(pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
	{
		tmpObs.IR_ID = pObstacle->IR_ID;
		tmpObs.OBSTACLE_TYPE = pObstacle->OBSTACLE_TYPE;
		tmpObs.OBSTACLE_TYPE_OTH = pObstacle->OBSTACLE_TYPE_OTH;
		tmpObs.START_TIME = pObstacle->START_TIME;
		tmpObs.START_TIME = tmpObs.START_TIME * 1000;

		tmpObs.TIME_OF_REMOVAL = pObstacle->TIME_OF_REMOVAL;
		tmpObs.TIME_OF_REMOVAL = tmpObs.TIME_OF_REMOVAL*1000;

		nSize = pObstacle->irtow.GetSize();

		if (nSize > 0)
		{
			// Alloc buffer for the Sequence
			tmpObs.irtow.length(nSize);
			for (int i = 0; i<nSize; i++)
			{
				tmpObs.irtow[i].ARRI_DATE = pObstacle->irtow[i].ARRI_DATE;
				tmpObs.irtow[i].ARRI_DATE  = tmpObs.irtow[i].ARRI_DATE*1000;
				tmpObs.irtow[i].CAR_PARK_NO= pObstacle->irtow[i].CAR_PARK_NO;
				tmpObs.irtow[i].DEPART_DATE = pObstacle->irtow[i].DEPART_DATE;
				tmpObs.irtow[i].DEPART_DATE = tmpObs.irtow[i].DEPART_DATE*1000;
				tmpObs.irtow[i].IR_ID = pObstacle->irtow[i].IR_ID;

				tmpObs.irtow[i].NOTIFY_DATE = pObstacle->irtow[i].NOTIFY_DATE;
				tmpObs.irtow[i].NOTIFY_DATE = tmpObs.irtow[i].NOTIFY_DATE*1000;

				tmpObs.irtow[i].OFFICER_NAME =	pObstacle->irtow[i].OFFICER_NAME;
				tmpObs.irtow[i].TC_REPORT_NO =	pObstacle->irtow[i].TC_REPORT_NO;
				tmpObs.irtow[i].TOWED_VEH_CAT = pObstacle->irtow[i].TOWED_VEH_CAT;
				tmpObs.irtow[i].TOWED_VEH_NO =	pObstacle->irtow[i].TOWED_VEH_NO;
				tmpObs.irtow[i].TOWING_COMPANY = pObstacle->irtow[i].TOWING_COMPANY;
				tmpObs.irtow[i].TOWING_TYPE =	pObstacle->irtow[i].TOWING_TYPE;
				tmpObs.irtow[i].TOWING_VEH_CAT =pObstacle->irtow[i].TOWING_VEH_CAT;
				tmpObs.irtow[i].TOWING_VEH_NO =pObstacle->irtow[i].TOWING_VEH_NO;
			}
		}

		itransport::_insert_into_any(tmpIR.irtype, tmpObs);
	}
	/////////		End of Obstacle			////////////////////////////////////

	/////////		Unattended Vehicle		////////////////////////////////////
	if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
	{
		tmpUnatted.CL_BY_TP = pUnattended->CL_BY_TP;
		tmpUnatted.CL_TP_OFFICER = pUnattended->CL_TP_OFFICER;
		tmpUnatted.DAMAGE = pUnattended->DAMAGE;
		tmpUnatted.DANGER_TYPE = pUnattended->DANGER_TYPE;
		tmpUnatted.DANGER_TYPE_OTH = pUnattended->DANGER_TYPE_OTH;
		tmpUnatted.IR_ID = pUnattended->IR_ID;
		tmpUnatted.OTH = pUnattended->OTH;
		tmpUnatted.START_TIME = pUnattended->START_TIME;
		tmpUnatted.START_TIME = tmpUnatted.START_TIME*1000;

		tmpUnatted.TIME_OF_REMOVAL = pUnattended->TIME_OF_REMOVAL;
		tmpUnatted.TIME_OF_REMOVAL = tmpUnatted.TIME_OF_REMOVAL*1000;

		tmpUnatted.VALUABLE = pUnattended->VALUABLE;

		nSize = pUnattended->irtow.GetSize();

		if (nSize > 0)
		{
			// Alloc buffer for the Sequence
			tmpUnatted.irtow.length(nSize);
			for (int i = 0; i<nSize; i++)
			{
				tmpUnatted.irtow[i].ARRI_DATE = pUnattended->irtow[i].ARRI_DATE;
				tmpUnatted.irtow[i].ARRI_DATE  = tmpUnatted.irtow[i].ARRI_DATE*1000;
				tmpUnatted.irtow[i].CAR_PARK_NO= pUnattended->irtow[i].CAR_PARK_NO;
				tmpUnatted.irtow[i].DEPART_DATE = pUnattended->irtow[i].DEPART_DATE;
				tmpUnatted.irtow[i].DEPART_DATE = tmpUnatted.irtow[i].DEPART_DATE*1000;
				tmpUnatted.irtow[i].IR_ID = pUnattended->irtow[i].IR_ID;

				tmpUnatted.irtow[i].NOTIFY_DATE = pUnattended->irtow[i].NOTIFY_DATE;
				tmpUnatted.irtow[i].NOTIFY_DATE = tmpUnatted.irtow[i].NOTIFY_DATE*1000;

				tmpUnatted.irtow[i].OFFICER_NAME =	pUnattended->irtow[i].OFFICER_NAME;
				tmpUnatted.irtow[i].TC_REPORT_NO =	pUnattended->irtow[i].TC_REPORT_NO;
				tmpUnatted.irtow[i].TOWED_VEH_CAT = pUnattended->irtow[i].TOWED_VEH_CAT;
				tmpUnatted.irtow[i].TOWED_VEH_NO =	pUnattended->irtow[i].TOWED_VEH_NO;
				tmpUnatted.irtow[i].TOWING_COMPANY = pUnattended->irtow[i].TOWING_COMPANY;
				tmpUnatted.irtow[i].TOWING_TYPE =	pUnattended->irtow[i].TOWING_TYPE;
				tmpUnatted.irtow[i].TOWING_VEH_CAT =pUnattended->irtow[i].TOWING_VEH_CAT;
				tmpUnatted.irtow[i].TOWING_VEH_NO =pUnattended->irtow[i].TOWING_VEH_NO;
			}
		}

		itransport::_insert_into_any(tmpIR.irtype, tmpUnatted);
	}
	/////////		End of 	Unattended Vehicle////////////////////////////////////

	/////////		Vehicle Break down		////////////////////////////////////
	if(pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
	{
		tmpBreakdown.BREAKDOWN_TYPE = pBreakdown->BREAKDOWN_TYPE;
		tmpBreakdown.BREAKDOWN_TYPE_OTH = pBreakdown->BREAKDOWN_TYPE_OTH;
		tmpBreakdown.DAMAGE = pBreakdown->DAMAGE;
		tmpBreakdown.DANGER_TYPE = pBreakdown->DANGER_TYPE;
		tmpBreakdown.DANGER_TYPE_OTH = pBreakdown->DANGER_TYPE_OTH;
		tmpBreakdown.IR_ID = pBreakdown->IR_ID;
		tmpBreakdown.START_TIME = pBreakdown->START_TIME;
		tmpBreakdown.START_TIME = tmpBreakdown.START_TIME*1000;
		tmpBreakdown.TIME_OF_REMOVAL = pBreakdown->TIME_OF_REMOVAL;
		tmpBreakdown.TIME_OF_REMOVAL = tmpBreakdown.TIME_OF_REMOVAL *1000;

		nSize = pBreakdown->irtow.GetSize();

		if (nSize > 0)
		{
			// Alloc buffer for the Sequence
			tmpBreakdown.irtow.length(nSize);
			for (int i = 0; i<nSize; i++)
			{
				tmpBreakdown.irtow[i].ARRI_DATE = pBreakdown->irtow[i].ARRI_DATE;
				tmpBreakdown.irtow[i].ARRI_DATE  = tmpBreakdown.irtow[i].ARRI_DATE*1000;
				tmpBreakdown.irtow[i].CAR_PARK_NO= pBreakdown->irtow[i].CAR_PARK_NO;
				tmpBreakdown.irtow[i].DEPART_DATE = pBreakdown->irtow[i].DEPART_DATE;
				tmpBreakdown.irtow[i].DEPART_DATE = tmpBreakdown.irtow[i].DEPART_DATE*1000;
				tmpBreakdown.irtow[i].IR_ID = pBreakdown->irtow[i].IR_ID;

				tmpBreakdown.irtow[i].NOTIFY_DATE = pBreakdown->irtow[i].NOTIFY_DATE;
				tmpBreakdown.irtow[i].NOTIFY_DATE = tmpBreakdown.irtow[i].NOTIFY_DATE*1000;

				tmpBreakdown.irtow[i].OFFICER_NAME =	pBreakdown->irtow[i].OFFICER_NAME;
				tmpBreakdown.irtow[i].TC_REPORT_NO =	pBreakdown->irtow[i].TC_REPORT_NO;
				tmpBreakdown.irtow[i].TOWED_VEH_CAT = pBreakdown->irtow[i].TOWED_VEH_CAT;
				tmpBreakdown.irtow[i].TOWED_VEH_NO =	pBreakdown->irtow[i].TOWED_VEH_NO;
				tmpBreakdown.irtow[i].TOWING_COMPANY = pBreakdown->irtow[i].TOWING_COMPANY;
				tmpBreakdown.irtow[i].TOWING_TYPE =	pBreakdown->irtow[i].TOWING_TYPE;
				tmpBreakdown.irtow[i].TOWING_VEH_CAT =pBreakdown->irtow[i].TOWING_VEH_CAT;
				tmpBreakdown.irtow[i].TOWING_VEH_NO =pBreakdown->irtow[i].TOWING_VEH_NO;
			}
		}

		itransport::_insert_into_any(tmpIR.irtype, tmpBreakdown);
	}
	/////////		End of Vehicle Break down////////////////////////////////////

	/////////		Road work			/////////////////////////////////////////
	if (pRoadwork = dynamic_cast<CIRDataRoadWork*>(pIrIncident) )
	{
		tmpRoadwork.CONTRACT_COMPANY = pRoadwork->CONTRACT_COMPANY;
		tmpRoadwork.RD_WK_TYPE = pRoadwork->RD_WK_TYPE;
		tmpRoadwork.RD_WK_TYPE_DESC = pRoadwork->RD_WK_TYPE_DESC;
		tmpRoadwork.SITE_SUPER_NAME = pRoadwork->SITE_SUPER_NAME;
		tmpRoadwork.SITE_SUPER_NO = pRoadwork->SITE_SUPER_NO;
		tmpRoadwork.START_TIME = pRoadwork->START_TIME ;
		tmpRoadwork.START_TIME = tmpRoadwork.START_TIME*1000;
		tmpRoadwork.WK_PERMIT_NO = pRoadwork->WK_PERMIT_NO;

		//////////////////////////////////////////////////////////////////////////
		nSize = pRoadwork->irtow.GetSize();

		if (nSize > 0)
		{
			// Alloc buffer for the Sequence
			tmpRoadwork.irtow.length(nSize);
			for (int i = 0; i<nSize; i++)
			{
				tmpRoadwork.irtow[i].ARRI_DATE = pRoadwork->irtow[i].ARRI_DATE;
				tmpRoadwork.irtow[i].ARRI_DATE  = tmpRoadwork.irtow[i].ARRI_DATE*1000;
				tmpRoadwork.irtow[i].CAR_PARK_NO= pRoadwork->irtow[i].CAR_PARK_NO;
				tmpRoadwork.irtow[i].DEPART_DATE = pRoadwork->irtow[i].DEPART_DATE;
				tmpRoadwork.irtow[i].DEPART_DATE = tmpRoadwork.irtow[i].DEPART_DATE*1000;
				tmpRoadwork.irtow[i].IR_ID = pRoadwork->irtow[i].IR_ID;

				tmpRoadwork.irtow[i].NOTIFY_DATE = pRoadwork->irtow[i].NOTIFY_DATE;
				tmpRoadwork.irtow[i].NOTIFY_DATE = tmpRoadwork.irtow[i].NOTIFY_DATE*1000;

				tmpRoadwork.irtow[i].OFFICER_NAME =	pRoadwork->irtow[i].OFFICER_NAME;
				tmpRoadwork.irtow[i].TC_REPORT_NO =	pRoadwork->irtow[i].TC_REPORT_NO;
				tmpRoadwork.irtow[i].TOWED_VEH_CAT = pRoadwork->irtow[i].TOWED_VEH_CAT;
				tmpRoadwork.irtow[i].TOWED_VEH_NO =	pRoadwork->irtow[i].TOWED_VEH_NO;
				tmpRoadwork.irtow[i].TOWING_COMPANY = pRoadwork->irtow[i].TOWING_COMPANY;
				tmpRoadwork.irtow[i].TOWING_TYPE =	pRoadwork->irtow[i].TOWING_TYPE;
				tmpRoadwork.irtow[i].TOWING_VEH_CAT =pRoadwork->irtow[i].TOWING_VEH_CAT;
				tmpRoadwork.irtow[i].TOWING_VEH_NO =pRoadwork->irtow[i].TOWING_VEH_NO;
			}
		}
		//////////////////////////////////////////////////////////////////////////

		itransport::_insert_into_any(tmpIR.irtype, tmpRoadwork);
	}

	/////////		end of Road work   //////////////////////////////////////////

	//////////		Slow Traffic	/////////////////////////////////////////////
	if (pSlowTraffic = dynamic_cast<CIRDataSlowTraffic*> (pIrIncident))
	{
		tmpSlowTraffic.IR_ID = pSlowTraffic->IR_ID;
		tmpSlowTraffic.CUMU_CONGT = pSlowTraffic->CUMU_CONGT;
		tmpSlowTraffic.START_TIME = pSlowTraffic->START_TIME;
		tmpSlowTraffic.START_TIME = tmpSlowTraffic.START_TIME *1000;
		tmpSlowTraffic.TRAFFIC_STATE = pSlowTraffic->TRAFFIC_STATE;
		itransport::_insert_into_any(tmpIR.irtype, tmpSlowTraffic);
	}

	///////////	   end of Slow Traffic	//////////////////////////////////

	if (pWeather = dynamic_cast<CIRDataWeather*> (pIrIncident))
	{
		tmpWeather.IR_ID = pWeather->IR_ID;
		tmpWeather.OPINION = pWeather->OPINION;
		tmpWeather.START_TIME = pWeather->START_TIME;
		tmpWeather.START_TIME = tmpWeather.START_TIME*1000;

		tmpWeather.VISIBILITY = pWeather->VISIBILITY;
		tmpWeather.WEATHER_DETAIL = pWeather->WEATHER_DETAIL;
		tmpWeather.WEATHER_EVENT  = pWeather->WEATHER_EVENT;

		itransport::_insert_into_any(tmpIR.irtype, tmpWeather);
	}

	//////////////////////////KPE IR 10/10/2005 ///////////////////////////
	///////////		Fire			////////////////////////////////////
	if (pFire = dynamic_cast<CIRDataFire *>(pIrIncident))
	{
		itransport::_insert_into_any(tmpIR.irtype, tmpFire);
	}
	///////////		End of Fire	/////////////////////////////////

	///////////		Reverse Flow			////////////////////////////////////
	if (pReverseFlow = dynamic_cast<CIRDataReverseFlow *>(pIrIncident))
	{
		itransport::_insert_into_any(tmpIR.irtype, tmpReverseFlow);
	}
	///////////		End of Reverse Flow	////////////////////////////////////

	/////////		Plant Failure			////////////////////////////////////
	if(pPlantFailure = dynamic_cast<CIRDataPlantFailure*>(pIrIncident))
	{
		tmpPlantFailure.IR_ID = pPlantFailure->IR_ID;
		tmpPlantFailure.failure_type = pPlantFailure->failure_type;

		tmpPlantFailure.START_TIME =  pPlantFailure->START_TIME;
		tmpPlantFailure.START_TIME = tmpPlantFailure.START_TIME * 1000;

		itransport::_insert_into_any(tmpIR.irtype, tmpPlantFailure);
	}
	/////////		End of Plant Failure			////////////////////////////////////
}

UINT CIRHandling::LoadIPListThread(LPVOID pParam)
{
	CIRHandling *pThis = (CIRHandling *) pParam;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();
	itransport::IP_Struct_List_var ip_list;

	BOOL bResult(FALSE);
	CString sUserID;
	sUserID = pThis->pApp->sUserID;

	bResult = pCorbaClient->GetIPList(sUserID, pThis->nCurrentIRID, ip_list.out());

	if (bResult == FALSE) // Failed in retrieving the IR
	{
		return FALSE;
	}

	else
	{
		pThis->Fill_IP_List(ip_list);
	}

	return TRUE;
}

// Get the buffer of expressway entrance and exit descriptioni
void CIRHandling::GetExtEntranceData()
{
	IrExtEntranceBuffer.RemoveAll();

	itransport::Eway_Ent_Ext_Desc_Seq_var _IrLocCodeval;

	BOOL bResult(FALSE);

	try{
		bResult = pCorbaClient->Get_Eway_Ent_Ext_Desc(pApp->wKStnId, _IrLocCodeval.out());

		if (bResult)
		{
			int nSize = _IrLocCodeval->length();

			for (CORBA::ULong i=0; i<nSize; i++)
			{
				IrExtEntranceBuffer.Add(_IrLocCodeval[i]);
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading Location Code data.");
		return;
	}
}

// return the exit entrance description
CString CIRHandling::GetEntranceExitDesc(CString obj_id)
{
	CString tName;
	CString temp_id;
	CIWApp *pApp = (CIWApp*)AfxGetApp();

	for (int i=0; i<pApp->pIRHandling->IrExtEntranceBuffer.GetSize(); i++)
	{
		temp_id = pApp->pIRHandling->IrExtEntranceBuffer.ElementAt(i).obj_id;
		if ( temp_id == obj_id)
		{
			tName = pApp->pIRHandling->IrExtEntranceBuffer.ElementAt(i).obj_desc;
			break;
		}
	}

	return tName;
}

bool CIRHandling::IsIROpened(long ir_id)
{
	if (pFrame == NULL)
		return false;

	CView *pElsAllView = NULL;

	bool bRes(true);

	pElsAllView = FindIRWindow(ir_id);

	if (pElsAllView == NULL)
		bRes = false;

	if (bRes == true)
	{
		try
		{
			CMDIChildWnd *pElsAllViewParentFrame =(CMDIChildWnd *)(((CElsAllView*)pElsAllView)->GetParentFrame());
			pFrame->MDIActivate(pElsAllViewParentFrame);
			pElsAllViewParentFrame->ShowWindow(SW_RESTORE);
		}
		catch(...)
		{
			log.InsertExceptionError(_T("CElsListView::IsIROpened"), _T("bRes == true"));
			return true;
		}
	}

	return bRes;
}

bool CIRHandling::IsZoneMatched(short zone_id)
{
	CFunctionControl m_FunctionControl;

	if (m_FunctionControl.IsZoneMatched(zone_id) == TRUE)
		return true;
	else
		return false;
}

bool CIRHandling::IsUserDO()
{
	CFunctionControl m_FunctionControl;
	if (m_FunctionControl.GetUserTitle() == "DO")
		return true;
	else
		return false;
}

// for Relate IR of KPE IR  01/10/2005
void CIRHandling::SetAutoRelatedIR(CString IR_ID, CString Type)
{
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView=mdiChildWnd->GetActiveView();

	if(currentView!=NULL)
	{
		if(currentView->IsKindOf( RUNTIME_CLASS( CElsAllView )) )
		{
			CElsAllView * elsAllView=((CElsAllView *)currentView);
			if (Type == "EXPRESSWAY")
				elsAllView->m_ElsExpressBaseDlg.GetDlgItem(IDC_RELATED_ELS)->SetWindowText(IR_ID);
			if (Type == "ARTERIAL")
				elsAllView->m_ElsArterialBaseDlg.GetDlgItem(IDC_RELATED_ELS)->SetWindowText(IR_ID);
		}
	}
}

bool CIRHandling::IsKPEIR(CString strRoadName)
{
	if (strRoadName.CompareNoCase("KPE")==0 )
		return true;
	else if (strRoadName.CompareNoCase("MCE")==0)		//WangDa added for MCE version
		return true;
	else
		return false;
}

//version 6.17
void CIRHandling::IR_RemoveFromWeb(long ir_id)
{
	CString sUserID;
	char *user_id;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	sUserID = pFrame->m_Globe.sCurrentUserID;
	user_id = strdup((LPCSTR) sUserID);

	long lResult (-1);

	lResult = pCorbaClient->IR_RemoveFromWeb(user_id, ir_id);

	if (lResult == -1)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Failed in removing selected IR from web";
		Dlg.nType = 1;
		Dlg.DoModal();
		free(user_id);
		return;
	}
}

// ver 6.33 - IR Printing

void CIRHandling::GetSplitStrArray(CStringArray &array, CString sData, CString sSplitFlag)
{
	if (sData.Right(1) != sSplitFlag) sData +=sSplitFlag;

	CString sTemp;
	int pos =-1;
	while ((pos=sData.Find(sSplitFlag, 0)) != -1)
	{
		sTemp = sData.Left(pos);
		array.Add(sTemp);

		sData = sData.Right(sData.GetLength() - pos - 1);
	}
}

/*ver 6.36 make comments next line in printing*/
void CIRHandling::GetCommentsArray(CStringArray &array, CString sData)
{
	//if (sData.Right(1) != sSplitFlag) sData +=sSplitFlag;
	int len = sData.GetLength();
	int noOfLines = (len / 100) + 1;
	CString sTemp;

	if(noOfLines == 1) // len <= 100
		array.Add(sData);
	else if(noOfLines == 2)// len > 100 && <=200
	{
		array.Add(sData.Left(100));
		array.Add(sData.Right(len - 100));
	}
	else if(noOfLines == 3)// len > 200 && <=255
	{
		array.Add(sData.Left(100));
		sTemp = sData.Left(2 * 100);
		array.Add(sTemp.Right(100));
		array.Add(sData.Right(len - sTemp.GetLength()));
	}
	else if(noOfLines == 4)// len > 255 && <= 340
	{
		array.Add(sData.Left(100));
		sTemp = sData.Left(2 * 100);
		array.Add(sTemp.Right(100));
		sTemp = sData.Left(3 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 2 * 100));
		array.Add(sData.Right(len - sTemp.GetLength()));
	}
	else if(noOfLines == 5)// len > 340 && <= 425
	{
		array.Add(sData.Left(100));
		sTemp = sData.Left(2 * 100);
		array.Add(sTemp.Right(100));
		sTemp = sData.Left(3 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 2 * 100));
		sTemp = sData.Left(4 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 3 * 100));
		array.Add(sData.Right(len - sTemp.GetLength()));
	}
	else if(noOfLines == 6)// len > 425 && <= 510
	{
		array.Add(sData.Left(100));
		sTemp = sData.Left(2 * 100);
		array.Add(sTemp.Right(100));
		sTemp = sData.Left(3 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 2 * 100));
		sTemp = sData.Left(4 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 3 * 100));
		sTemp = sData.Left(5 * 85);
		array.Add(sTemp.Right(sTemp.GetLength() - 4 * 100));
		array.Add(sData.Right(len - sTemp.GetLength()));
	}
	else if(noOfLines == 7)// len > 510 && <= 595
	{
		array.Add(sData.Left(100));
		sTemp = sData.Left(2 * 100);
		array.Add(sTemp.Right(100));
		sTemp = sData.Left(3 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 2 * 100));
		sTemp = sData.Left(4 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 3 * 100));
		sTemp = sData.Left(5 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 4 * 100));
		sTemp = sData.Left(6 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 5 * 100));
		array.Add(sData.Right(len - sTemp.GetLength()));
	}
	else if(noOfLines == 8)// len > 595 && <= 680
	{
		array.Add(sData.Left(100));
		sTemp = sData.Left(2 * 100);
		array.Add(sTemp.Right(100));
		sTemp = sData.Left(3 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 2 * 100));
		sTemp = sData.Left(4 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 3 * 100));
		sTemp = sData.Left(5 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 4 * 100));
		sTemp = sData.Left(6 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 5 * 100));
		sTemp = sData.Left(7 * 100);
		array.Add(sTemp.Right(sTemp.GetLength() - 6 * 100));
		array.Add(sData.Right(len - sTemp.GetLength()));
	}
}

BOOL CIRHandling::IsIrExpressway(int elsType)
{
	if (elsType>= ELS_Accident && elsType<=ELS_ReverseFlow)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrTunnel(int elsType)
{
	if (elsType>= ELS_Tunnel_Accident && elsType<=ELS_Tunnel_ReverseFlow)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrArterial(int elsType)
{
	if (elsType>= ELS_Art_Accident && elsType<=ELS_Art_Weather)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrEA(int elsType)
{
	if (elsType>= ELS_EA_Accident && elsType <= ELS_EA_Weather)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsRoadShoulderEnabled(CString elsRoadName)
{
	CIWApp *ppApp = (CIWApp *) AfxGetApp();

	for (int i=0;i<ppApp->vRoadsForShoulder.size();i++)
	{
		if (elsRoadName.CompareNoCase(ppApp->vRoadsForShoulder[i]) == 0)
		{
			return TRUE;
		}
	}
	
	return FALSE;
}

BOOL CIRHandling::IsIrJunction(int elsType)
{
	if (elsType>= ELS_Junction_Accident && elsType <= ELS_Junction_Weather)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrAccident(int elsType)
{
	if (elsType == ELS_Accident||
			elsType == ELS_Art_Accident ||
			elsType == ELS_Tunnel_Accident||
			elsType == ELS_EA_Accident||
			elsType == ELS_Junction_Accident)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrRoadworks(int elsType)
{
	if (elsType == ELS_Roadworks||
			elsType == ELS_Art_Roadworks ||
			elsType == ELS_Tunnel_Roadworks||
			elsType == ELS_EA_Roadworks||
			elsType == ELS_Junction_Roadworks)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrUnattendedVeh(int elsType)
{
	if (elsType == ELS_UnattendedVeh||
			elsType == ELS_Art_UnattendedVeh ||
			elsType == ELS_Tunnel_UnattendedVeh||
			elsType == ELS_EA_UnattendedVeh||
			elsType == ELS_Junction_UnattendedVeh)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrVehBreakdown(int elsType)
{
	if (elsType == ELS_VehBreakdown||
			elsType == ELS_Art_VehBreakdown ||
			elsType == ELS_Tunnel_VehBreakdown||
			elsType == ELS_EA_VehBreakdown||
			elsType == ELS_Junction_VehBreakdown)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrObstacles(int elsType)
{
	if (elsType == ELS_Obstacles||
			elsType == ELS_Art_Obstacles ||
			elsType == ELS_Tunnel_Obstacles||
			elsType == ELS_EA_Obstacles||
			elsType == ELS_Junction_Obstacles)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrSlowTraffic(int elsType)
{
	if (elsType == ELS_SlowTraffic ||
			elsType == ELS_Art_SlowTraffic ||
			elsType == ELS_EA_SlowTraffic||
			elsType == ELS_Tunnel_SlowTraffic||
			elsType == ELS_Junction_SlowTraffic)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrWeather(int elsType)
{
	if (elsType == ELS_Weather||
			elsType == ELS_Art_Weather ||
			elsType == ELS_Tunnel_Weather||
			elsType == ELS_EA_Weather||
			elsType == ELS_Junction_Weather)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrRoadBlock(int elsType)
{
	if (elsType == ELS_RoadBlock||
			elsType == ELS_Art_RoadBlock ||
			elsType == ELS_Tunnel_RoadBlock||
			elsType == ELS_EA_RoadBlock||
			elsType == ELS_Junction_RoadBlock)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrDiversion(int elsType)
{
	if (elsType == ELS_Diversion||
			elsType == ELS_Art_Diversion ||
			elsType == ELS_Tunnel_Diversion||
			elsType == ELS_EA_Diversion||
			elsType == ELS_Junction_Diversion)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrMiscellaneous(int elsType)
{
	if (elsType == ELS_Miscellaneous||
			elsType == ELS_Art_Miscellaneous ||
			elsType == ELS_Tunnel_Miscellaneous||
			elsType == ELS_EA_Miscellaneous||
			elsType == ELS_Junction_Miscellaneous)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrPlantFailure(int elsType)
{
	if (elsType == ELS_PlantFailure||
			elsType == ELS_Tunnel_PlantFailure)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrFire(int elsType)
{
	if (elsType == ELS_Fire||
			elsType == ELS_Tunnel_Fire)
		return TRUE;
	else
		return FALSE;
}

BOOL CIRHandling::IsIrReverseFlow(int elsType)
{
	if (elsType == ELS_ReverseFlow||
			elsType == ELS_Tunnel_ReverseFlow)
		return TRUE;
	else
		return FALSE;
}

void CIRHandling::IR_Delete(long ir_id)
{
	CString sUserID;
	char *user_id;

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	sUserID = pFrame->m_Globe.sCurrentUserID;
	user_id = strdup((LPCSTR) sUserID);

	long lResult (-1);

	// Corba client method for deleting IR here
	lResult = pCorbaClient->IR_Delete(user_id, ir_id);

	if (lResult == -1)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg.Format("Failed to delete IR %d", ir_id);
		Dlg.nType = 1;
		Dlg.DoModal();
		free(user_id);
		return;
		}else{
			AfxMessageBox("Delete Successful!");
			return;
	}
}

void CIRHandling::ConvertBackIRStructure(itransport::Itpt_IR &tmpIR, CIRDataBase *pIrIncident)
{
	pIrIncident->waiting_els = tmpIR.irmain.waiting_els;
	pIrIncident->IR_ID = tmpIR.irmain.IR_ID ;
	pIrIncident->ELS_ID1 = tmpIR.irmain.ELS_ID1;
	pIrIncident->ELS_ID2 = tmpIR.irmain.ELS_ID2 ;
	pIrIncident->TEM_AP_STATUS =tmpIR.irmain.TEM_AP_STATUS;
	pIrIncident->ZONE_ID = tmpIR.irmain.ZONE_ID;
	pIrIncident->TYPE = tmpIR.irmain.TYPE;
	pIrIncident->START_TIME = tmpIR.irmain.START_TIME/1000;

	pIrIncident->ROAD_NAME = tmpIR.irmain.ROAD_NAME;
	pIrIncident->UP_POINT = tmpIR.irmain.UP_POINT;
	pIrIncident->DN_POINT = tmpIR.irmain.DN_POINT;
	pIrIncident->UP_LINK_ID = tmpIR.irmain.UP_LINK_ID;
	pIrIncident->DN_LINK_ID = tmpIR.irmain.DN_LINK_ID;
	pIrIncident->DIST_TO_LINK_UPNODE = tmpIR.irmain.DIST_TO_LINK_UPNODE;

	pIrIncident->START_X_COOR = tmpIR.irmain.START_X_COOR;
	pIrIncident->START_Y_COOR = tmpIR.irmain.START_Y_COOR;
	pIrIncident->END_X_COOR = tmpIR.irmain.END_X_COOR;
	pIrIncident->END_Y_COOR = tmpIR.irmain.END_Y_COOR;
	pIrIncident->LOC_TYPE = tmpIR.irmain.LOC_TYPE;
	pIrIncident->LOC_CODE = tmpIR.irmain.LOC_CODE;
	pIrIncident->VERI_STATE = tmpIR.irmain.VERI_STATE;
	pIrIncident->LANE_BLOCKAGE = tmpIR.irmain.LANE_BLOCKAGE;
	pIrIncident->CAM_ID = tmpIR.irmain.CAM_ID;
	pIrIncident->SOURCE = tmpIR.irmain.SOURCE;
	pIrIncident->SOURCE_OTH = tmpIR.irmain.SOURCE_OTH;

	pIrIncident->COMMENTS = tmpIR.irmain.COMMENTS;
	pIrIncident->END_TIME = tmpIR.irmain.END_TIME/1000;
	pIrIncident->DIR = tmpIR.irmain.DIR;
	pIrIncident->CAUSE = tmpIR.irmain.CAUSE;
	pIrIncident->LOC_DETAIL = tmpIR.irmain.LOC_DETAIL;

	pIrIncident->UP_NODE_ID = tmpIR.irmain.UP_NODE_ID;
	pIrIncident->DN_NODE_ID = tmpIR.irmain.DN_NODE_ID;
	pIrIncident->UP_NODE_DESC = tmpIR.irmain.UP_NODE_DESC;
	pIrIncident->DN_NODE_DESC = tmpIR.irmain.DN_NODE_DESC;
	pIrIncident->UP_NODE_SITE_ID = tmpIR.irmain.UP_NODE_SITE_ID;
	pIrIncident->DN_NODE_SITE_ID = tmpIR.irmain.DN_NODE_SITE_ID;
	pIrIncident->DIST_TO_UPNODE = tmpIR.irmain.DIST_TO_UPNODE;
	pIrIncident->CONGT_STATUS = tmpIR.irmain.CONGT_STATUS;
	pIrIncident->CONGT_START_TIME = tmpIR.irmain.CONGT_START_TIME/1000;
	pIrIncident->CONGT_END_TIME = tmpIR.irmain.CONGT_END_TIME/1000;
	pIrIncident->Q_END_POINT = tmpIR.irmain.Q_END_POINT;
	pIrIncident->Q_END_X_COOR = tmpIR.irmain.Q_END_X_COOR;
	pIrIncident->Q_END_Y_COOR = tmpIR.irmain.Q_END_Y_COOR;
	pIrIncident->simulated = tmpIR.irmain.simulated;
	pIrIncident->important = tmpIR.important;
	pIrIncident->TUNNEL_X_COOR = tmpIR.irmain.tunnel_x;
	pIrIncident->TUNNEL_Y_COOR = tmpIR.irmain.tunnel_y;

	pIrIncident->FAX_COMMENTS = tmpIR.irmain.FAX_COMMENTS;

	pIrIncident->DISPATCHED_VRS = tmpIR.irmain.DISPATCHED_VRS;
	pIrIncident->DISPATCHED_LTM = tmpIR.irmain.DISPATCHED_LTM;
	pIrIncident->DISPATCH_VRS_TIME  = tmpIR.irmain.DISPATCH_VRS_TIME/1000;
	pIrIncident->DISPATCH_LTM_TIME  = tmpIR.irmain.DISPATCH_LTM_TIME/1000;
	pIrIncident->DISPLAY_IR_ID = tmpIR.displayIrId;
	WriteToLogFile(pIrIncident);
}

void CIRHandling::WriteToLogFile(CIRDataBase* pIrIncident)
{
	CIWErrorLog Log;
	CString temp, sMsg;

	temp.Format("IR_ID:\t\t%d\n", pIrIncident->IR_ID);

	sMsg += temp;

	temp.Format("Type:\t\t%d\n", pIrIncident->TYPE);
	sMsg += temp;

	temp.Format("ELS_ID1:\t\t%d\n", pIrIncident->ELS_ID1);
	sMsg += temp;

	temp.Format("ELS_ID2:\t\t%d\n", pIrIncident->ELS_ID2);
	sMsg += temp;

	temp.Format("Loc type: \t\t%d\n", pIrIncident->LOC_TYPE);
	sMsg += temp;

	temp.Format("Road name: \t\t%s\n", pIrIncident->ROAD_NAME);
	sMsg += temp;

	temp.Format("Start time: \t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->START_TIME));
	sMsg += temp;

	temp.Format("End time: \t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->END_TIME));
	sMsg += temp;

	temp.Format("Zone ID:\t\t%d\n", pIrIncident->ZONE_ID);
	sMsg += temp;

	if (pIrIncident->simulated)
		temp = "Simulated: \t\ttrue\n";
	else
		temp = "Simulated: \t\tfalse\n";
	sMsg += temp;

	if (pIrIncident->important)
		temp = "Important: \t\ttrue\n";
	else
		temp = "Important: \t\tfalse\n";
	sMsg += temp;

	temp.Format("Direction: \t\t%d\n", pIrIncident->DIR);
	sMsg += temp;

	temp.Format("Loc code: \t\t%d\n", pIrIncident->LOC_CODE);
	sMsg += temp;

	temp.Format("Loc details: \t\t%s\n", pIrIncident->LOC_DETAIL);
	sMsg += temp;

	temp.Format("Up Node Site ID:\t%d\n", pIrIncident->UP_NODE_SITE_ID);
	sMsg += temp;

	temp.Format("Down Node Site ID:\t%d\n", pIrIncident->DN_NODE_SITE_ID);
	sMsg += temp;

	temp.Format("Up Link ID:\t\t%d\n", pIrIncident->UP_LINK_ID);
	sMsg += temp;

	temp.Format("Down Link ID:\t\t%d\n", pIrIncident->DN_LINK_ID);
	sMsg += temp;

	temp.Format("Down Node Description:\t\t%s\n",pIrIncident->DN_NODE_DESC);
	sMsg += temp;

	temp.Format("Up Node Description:\t\t%s\n",pIrIncident->UP_NODE_DESC);
	sMsg += temp;

	temp.Format("Distance to upnode:\t\t%d\n", pIrIncident->DIST_TO_UPNODE);
	sMsg += temp;

	temp.Format("Distance to link upnode:\t\t%3.2f\n", pIrIncident->DIST_TO_LINK_UPNODE);
	sMsg += temp;

	temp.Format("Start X:\t\t%3.2f\n", pIrIncident->START_X_COOR);
	sMsg += temp;

	temp.Format("Start Y:\t\t%3.2f\n", pIrIncident->START_Y_COOR);
	sMsg += temp;

	temp.Format("Start KM:\t\t%3.2f\n", pIrIncident->DN_POINT);
	sMsg += temp;

	temp.Format("END X:\t\t%3.2f\n", pIrIncident->END_X_COOR);
	sMsg += temp;

	temp.Format("END Y:\t\t%3.2f\n", pIrIncident->END_Y_COOR);
	sMsg += temp;

	temp.Format("END KM:\t\t%3.2f\n", pIrIncident->UP_POINT);
	sMsg += temp;

	temp.Format("Congestion Status:\t\t%d\n", pIrIncident->CONGT_STATUS);
	sMsg += temp;

	temp.Format("Congestion start time: \t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->CONGT_START_TIME));
	sMsg += temp;

	temp.Format("Congestion end time: \t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->CONGT_END_TIME));
	sMsg += temp;

	temp.Format("Congestion X:\t\t%3.2f\n", pIrIncident->Q_END_X_COOR);
	sMsg += temp;

	temp.Format("Congestion Y:\t\t%3.2f\n", pIrIncident->Q_END_Y_COOR);
	sMsg += temp;

	temp.Format("Congestion KM:\t\t%3.2f\n", pIrIncident->Q_END_POINT);
	sMsg += temp;

	temp.Format("Lane Blockage:\t\t%s\n", pIrIncident->LANE_BLOCKAGE);
	sMsg += temp;

	temp.Format("Comments = \t\t%s\n", pIrIncident->COMMENTS);
	sMsg += temp;

	temp.Format("Display Ir ID = \t\t%s\n", StringUtil::toString(pIrIncident->DISPLAY_IR_ID));
	sMsg += temp;

	for(int i= 0; i<pIrIncident->Partner.GetSize(); i++) {
		temp.Format("Partner::IR_ID:\t\t%d\n", pIrIncident->Partner[i].IR_ID);
		sMsg += temp;

		temp.Format("Partner::TYPE:\t\t%d\n", pIrIncident->Partner[i].TYPE);
		sMsg += temp;

		temp.Format("Partner::ARRI_DATE:\t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->Partner[i].ARRI_DATE));
		sMsg += temp;

		temp.Format("Partner::DEPART_DATE:\t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->Partner[i].DEPART_DATE));
		sMsg += temp;

		temp.Format("Partner::NOTIFY_DATE:\t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->Partner[i].NOTIFY_DATE));
		sMsg += temp;

		temp.Format("Partner::OFFICER_NAME:\t\t%s\n", pIrIncident->Partner[i].OFFICER_NAME);
		sMsg += temp;

		temp.Format("Partner::VEH_NUM:\t\t%s\n", pIrIncident->Partner[i].VEH_NUM);
		sMsg += temp;
	}

	CString strLTM, strVRS;

	if(pIrIncident->DISPATCH_LTM_TIME == NULL) 
	{
		temp.Format("long DISPATCH_LTM_TIME is null:\t\t%s\n", "");
		sMsg += temp;
	} else {	
		temp.Format("long DISPATCH_LTM_TIME:\t\t%d\n", pIrIncident->DISPATCH_LTM_TIME);
		sMsg += temp;
	}

	temp.Format("DISPATCH_LTM_TIME:\t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->DISPATCH_LTM_TIME));
	sMsg += temp;

	if(pIrIncident->DISPATCH_VRS_TIME == NULL) 
	{
		temp.Format("long DISPATCH_VRS_TIME is null:\t\t%s\n", "");
		sMsg += temp;
	}else {
		temp.Format("long DISPATCH_VRS_TIME:\t\t%d\n", pIrIncident->DISPATCH_VRS_TIME);
		sMsg += temp;
	}
	temp.Format("DISPATCH_VRS_TIME:\t\t%s\n", CMappingBuffer::ConvertTimeToString(pIrIncident->DISPATCH_VRS_TIME));
	sMsg += temp;

	Log.Message(_T("IRHandling::WriteToLogFile()"), sMsg);
}

void CIRHandling::AddIrWindow(HANDLE h)
{
	active_ir_array.Add(h);
}

UINT CIRHandling::GetNoOpenIrWindow()
{
	return active_ir_array.GetSize();
}
