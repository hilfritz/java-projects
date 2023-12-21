// PushView_RT.cpp: implementation of the PushView_RT class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "MiscHandling.h"
#include "ITSEquipCtrl.h"
#include "PushView_RT.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
SYSTEMTIME PushView_RT::currentChecktingTime;
SYSTEMTIME PushView_RT::previousCheckingTime;
CString PushView_RT::previousEqtID = "";
CString PushView_RT::currentEqtID = "";
int PushView_RT::numOfEqtsReceived = 0;
bool PushView_RT::hasInitChecking = false;
bool PushView_RT::hasThreadGISUpdate = false;

PushView_RT::PushView_RT()
{

	setChannelName("oi_iw_rt");
	setClassName("PushView_RT");
	setPOAName("event_service_poa_rt");

}

PushView_RT::~PushView_RT()
{

}



void PushView_RT::DispatchMessageQue(itransport::OIEventObject _val)
{
	
	// refresh  GIS 
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::RTATTRIBUTE_INFO_PCM){
		char * eqt_id;
		_val.Detail >>=eqt_id;

// 		CString sMsg;
// 		sMsg.Format("Update %s", eqt_id);
// 		log.Message("PushView_RT::DispatchMessageQue", sMsg);
		
		CString sEqtID = CString(eqt_id);

		log.Message("PushView_RT received: ", sEqtID);
		currentEqtID = sEqtID;
		
// 		CString sEqtType = sEqtID.Mid(2,3);
// 		CGlobeVar::ST_EMASVMS_Ctrl stEmasVms;
// 		
// 		if ((sEqtType.CompareNoCase("TIP") == 0
// 			|| sEqtType.CompareNoCase("TEP") == 0
// 			|| sEqtType.CompareNoCase("TTP") == 0
// 			|| sEqtType.CompareNoCase("TSP") ==0
// 			|| sEqtType.CompareNoCase("TIC") ==0))
// 		{
// 			bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(sEqtID, (void *)(&stEmasVms), false);
// 		}
		
		if (!hasInitChecking) {
			GetSystemTime(&currentChecktingTime);
			previousCheckingTime = currentChecktingTime;
			previousEqtID = sEqtID;
			currentEqtID = sEqtID;
			AfxBeginThread(UpdateGISThread, NULL);
			log.Message("GIS update triggering thread start","");

			hasInitChecking = true;
		} 

		if (hasThreadGISUpdate)
		{
			// if just got GIS update triggered by thread
			previousEqtID = sEqtID;
			currentEqtID = sEqtID;
			//GetSystemTime(&currentChecktingTime);
			//previousCheckingTime = currentChecktingTime;

			hasThreadGISUpdate = false;
		}
		
		if (currentEqtID.Mid(2,3).CompareNoCase(previousEqtID.Mid(2,3)) == 0)
		{
			// if the type of equipments
			// count ++

			numOfEqtsReceived++;
		} else {
			// if type is new
			// send previous equipment to GIS to update
			GetSystemTime(&currentChecktingTime);
			int period = GetTimeDifference(currentChecktingTime, previousCheckingTime);

			CString sMsg = "";
			sMsg.Format("%s|%d|%d", previousEqtID, numOfEqtsReceived, period);

			log.Message("PushView_RT update GIS: ", sMsg);
			pApp->pMiscHandling->UpdateEqtInfoGIS(previousEqtID,"RT");

			previousEqtID = currentEqtID;
			numOfEqtsReceived = 1;
			previousCheckingTime = currentChecktingTime;
		}
		
		return;
	}		
}

int PushView_RT::GetTimeDifference(const SYSTEMTIME &t1, const SYSTEMTIME &t2){
	int diff = 0;
	
	if (t1.wMinute < t2.wMinute) {
		diff = ((t1.wMinute + 60) * 60* 1000 + t1.wSecond * 1000 + t1.wMilliseconds) - (t2.wMinute * 60* 1000 + t2.wSecond * 1000 + t2.wMilliseconds);
	} else {
		diff = (t1.wMinute * 60* 1000 + t1.wSecond * 1000 + t1.wMilliseconds) - (t2.wMinute * 60* 1000 + t2.wSecond * 1000 + t2.wMilliseconds);
	}

	return diff;
}

UINT PushView_RT::UpdateGISThread(LPVOID pParam)
{
	CIWErrorLog log;
	SYSTEMTIME currentTime;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	while (true)
	{
		try
		{
			GetSystemTime(&currentTime);
			int tPeriod = GetTimeDifference(currentTime, previousCheckingTime);

			if (tPeriod > 10000)
			{
				// 10 secs

// 				if (currentEqtID.CompareNoCase(previousEqtID) != 0) 
// 				{
					CString sMsg = "";
					sMsg.Format("%s|%d|%d", currentEqtID, numOfEqtsReceived, tPeriod);

					log.Message("PushView_RT::UpdateGISThread","GIS update triggered by thread");
					log.Message("PushView_RT update GIS - thread: ", sMsg);
					pApp->pMiscHandling->UpdateEqtInfoGIS(currentEqtID,"RT");

					numOfEqtsReceived = 0;
					previousCheckingTime = currentTime;
					previousEqtID = currentEqtID;
					hasThreadGISUpdate = true;
// 				} 
// 				else
// 				{
// 					log.Message("PushView_RT::UpdateGISThread", "No equipment to update on GIS");
// 				}
			} 
			
			Sleep(100);
		}
		catch(...)
		{
			CIWErrorLog log;
			log.InsertExceptionError("PushView_RT::UpdateGISThread", "UpdateGISThread error");
			Sleep(5000);
		}
	}
	
	return 0;
}

