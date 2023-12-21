// MiscHandling.cpp: implementation of the MiscHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "MiscHandling.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define TIME_OUT_DEM   2*60*1000 // 2 min delay in the prompting message
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

MiscHandling::MiscHandling()
{
	m_chkDEMThread = NULL;

	pApp =(CIWApp *) AfxGetApp();
	pFrame	= (CMainFrame *)(pApp->m_pMainWnd);
}

MiscHandling::~MiscHandling()
{
}

long MiscHandling::EquipmentTagged(short Tagged)
{
	pFrame->PostMessage(WM_EQUIPMENT_TAGGED, Tagged,0);
	return 1;
}

long MiscHandling::EMAS_System_Problem(itransport::EmasSystemProblemStruct sysProblem)
{
	if (pFrame == NULL)
		return -1;

	EmasSystemProblemStruct sys_prob;

	sys_prob.equipment_id = sysProblem.equipment_id;

	if (pApp->nCurrentWorkMode == FALLBACK_MODE)

	{
		if (sys_prob.equipment_id.CompareNoCase("ccapp_sdscctap") == 0)
		{
			/* Work under fallback mode */
			if (sysProblem.STATUS == 0)
			{
				//ToDo
			//	pFrame->
			}
			else
			{
			}
		}
	}

	// notify GIS to refresh.
	GisProtocol::SendGisSystemRefresh stSendGisSystemRefresh;

	stSendGisSystemRefresh.sEqtID = sysProblem.equipment_id;
	stSendGisSystemRefresh.sNode.Format("%d",sysProblem.NODE_CONN);
	stSendGisSystemRefresh.sType = "EMS";
#if FALSE
	#ifdef ENABLE_LOG
		log.InsertGisCommandLog("Equipment ID:", stSendGisSystemRefresh.sEqtID);
		log.InsertGisCommandLog("Node:", stSendGisSystemRefresh.sNode);
		log.InsertGisCommandLog("Type:", stSendGisSystemRefresh.sType);
	#endif
#endif
	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisSystemRefresh);

	return 1;
}

long MiscHandling::System_Problem(itransport::SystemProblemStruct sysProblem)
{
	SystemProblemStruct sys_prob;
	sys_prob.error_msg = sysProblem.error_msg;
	sys_prob.STATUS    = sysProblem.STATUS;
	sys_prob.SYS_ID    = sysProblem.SYS_ID;
	sys_prob.bad_sys_cnt = sysProblem.bad_sys_cnt;
#if FALSE
	#ifdef ENABLE_LOG
		CString sStatus;
		CString sMsg;
		sStatus = _T("");
		sStatus.Format("status: %d", sys_prob.STATUS);
		sMsg.Format("MiscHandling::System_Problem-->\r\n %s\t", sys_prob.SYS_ID);
		log.InsertExceptionError(sMsg,sStatus);
	#endif
#endif

	if (sys_prob.SYS_ID.CompareNoCase("emas") == 0)
	{
		cur_emas = sys_prob.STATUS;
		if (sys_prob.STATUS == 0) // emas good
		{
			pFrame->bCurrentEmas_Status = true;
		}
	}

	if (sys_prob.SYS_ID.CompareNoCase("emasi") == 0)
	{
		cur_emas_i = sys_prob.STATUS;
	}

	if (cur_emas_i == 0 && cur_emas == 0)
		pFrame->bCurrentEmas_Status = true;
	else
		pFrame->bCurrentEmas_Status = false;
		//pFrame->bCurrentEmas_Status = true;

	//EA
	if (sys_prob.SYS_ID.CompareNoCase("ea") == 0)
	{
		cur_ea = sys_prob.STATUS;
		if (sys_prob.STATUS == 0) // ea good
		{
			pFrame->bCurrentEA_Status = true;
		}
	}

	if (sys_prob.SYS_ID.CompareNoCase("eai") == 0)
	{
		cur_ea_i = sys_prob.STATUS;
	}

	//if (cur_ea_i == 0 && cur_ea == 0)
		//pFrame->bCurrentEA_Status = true;
	//else
		//pFrame->bCurrentEA_Status = false;
		pFrame->bCurrentEA_Status = true;

	//GLIDE
	if (sys_prob.SYS_ID.CompareNoCase("glide") == 0)
	{
		cur_glide = sys_prob.STATUS;
		if (sys_prob.STATUS == 0) // glide good
		{
			pFrame->bCurrentGlide_Status = true;
		}
	}

	if (sys_prob.SYS_ID.CompareNoCase("glidei") == 0)
	{
		cur_glide_i = sys_prob.STATUS;
	}

	if (cur_glide_i == 0 && cur_glide == 0)
		pFrame->bCurrentGlide_Status = true;
	else
		pFrame->bCurrentGlide_Status = false;

	if (sys_prob.SYS_ID.CompareNoCase("tim") == 0) // TI-Hub msg
	{
		if (sys_prob.STATUS == 1) // TI-Hub is down
		{
			// wait for around 15 secs, then try to get the current dem status
			// if still down, then prompt the mode switching dialog box

			log.InsertExceptionError(_T("Started the DEM retry Thread"), _T(""));
			m_chkDEMThread = AfxBeginThread(WaitToGetDEMStatus, this);

		//	DWORD rt = WaitForSingleObject(m_chkDEMThread->m_hThread, INFINITE);
		//	if (rt == WAIT_TIMEOUT) {
		//		if (m_chkDEMThread != NULL) {
		//			TerminateThread(m_chkDEMThread->m_hThread, 0);
		//			CloseHandle(m_chkDEMThread->m_hThread);
		//		}
		//	}
		}

		if (sys_prob.STATUS == 0) // TI-Hub is up
		{
				if (m_chkDEMThread != NULL)
				{
					TerminateThread(m_chkDEMThread->m_hThread, 0);
					CloseHandle(m_chkDEMThread->m_hThread);
					m_chkDEMThread = NULL;
				}
		}
	}

	if (sys_prob.SYS_ID.CompareNoCase("oie_db") == 0) // OIE DB msg
	{
		if (sys_prob.STATUS == 1) // OIE-DB is down
		{
			pFrame->PostMessage(WM_MODE_SWITCHING,2,0);
		}
	}

	// IFM System status changed
	if (sys_prob.SYS_ID.CompareNoCase("IFM") == 0)
	{
		pFrame->PostMessage(WM_IFM_STATUS, sys_prob.STATUS, 0);
	}

	if (sys_prob.SYS_ID.CompareNoCase("POWER") == 0)
	{
		if (sys_prob.STATUS == 1) // AC MODE
		{
			pFrame->PostMessage(WM_POWER_AC_MODE, NULL, NULL);
			log.InsertLog(_T("UMH"), _T("Power"), _T("AC Mode"));
		}
		if (sys_prob.STATUS == 2)
		{
			pFrame->PostMessage(WM_POWER_UPS_MODE, NULL, NULL);
			log.InsertLog(_T("UMH"), _T("Power"), _T("UPS Mode"));
		}
		if (sys_prob.STATUS == 3)
		{
			pFrame->PostMessage(WM_POWER_BATTERY_LOW, NULL, NULL);
			log.InsertLog(_T("UMH"), _T("Power"), _T("Battery Low"));
		}
	}

	// UMH interface or UMH module is down  version 6.18

	if(
		(sys_prob.SYS_ID.CompareNoCase("UMHI") == 0)
		||
		(sys_prob.SYS_ID.CompareNoCase("UMH") == 0)
		)
	{
		if (sys_prob.STATUS == 0) // umh good
		{
			pFrame->bCurrentUMH_Status = true;
		}
		else
		{
			pFrame->bCurrentUMH_Status = false;
		}

		//pFrame->PostMessage(WM_UMH_HEALTH_STATUS, NULL, NULL);
	}

	UpdateSystemStatusOnStatusBar();

	// notify GIS to refresh.
	GisProtocol::SendGisSystemRefresh stSendGisSystemRefresh;

	stSendGisSystemRefresh.sEqtID = sys_prob.SYS_ID;
	stSendGisSystemRefresh.sNode.Format("%d",1);
	stSendGisSystemRefresh.sType = "SYS";

	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisSystemRefresh);

	return 1;
}

// 11/09/2005 added a parameter for identify which channel message use.
long MiscHandling::UpdateEqtInfoGIS(const char *eqt_id,const CString sChannel)
{
	GisProtocol::SendGisEqtRefresh stSendGisEqtRefresh;

	stSendGisEqtRefresh.sEqtID = eqt_id;

	if (pApp->GetSendMsgToGIS() == false) // do not send to GIS
		return 0;

	try
	{
	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisEqtRefresh,sChannel);
	}

	catch(...){
		log.InsertExceptionError(_T("MiscHandling::UpdateEqtInfoGIS"), eqt_id);
	}

	if(
		(stSendGisEqtRefresh.sEqtID.CompareNoCase("ccstg_ven") == 0)
		||

		(stSendGisEqtRefresh.sEqtID.CompareNoCase("ccstg_ve1") == 0)
		||
		(stSendGisEqtRefresh.sEqtID.CompareNoCase("ccstg_ve2") == 0)
		||
		(stSendGisEqtRefresh.sEqtID.CompareNoCase("ccstg_ve3") == 0)
		||
		(stSendGisEqtRefresh.sEqtID.CompareNoCase("ccstg_ve4") == 0)
		)
	{
		pFrame->PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString(stSendGisEqtRefresh.sEqtID)), 0);
	}

	return 1;
}

/* TI Hub notify OIE-->IW-->GIS */
long MiscHandling::RefreshMapSpeed()
{
	if (pApp->GetSendMsgToGIS() == false)
		return 0;

	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendSpeedLosRefresh();
	return 1;
}
long MiscHandling::PTZ_LOCK(const char *eqt_id, short lock_flag)
{
	// store this event to local mdb database
	if (lock_flag == 0)  // eqt not locked
	{
	}

	if (lock_flag == 1) // eqt is locked
	{
	}
	return 1;
}

long MiscHandling::LoadUserList()
{
	CCorbaIwClient * pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
    ::CORBA::ULong nSize(0);
	//  User Info
	itransport:: ZoneIwUserInfoStructSeq_var _UserInfo;
	BOOL bResult(FALSE);
    ZoneIwUserInfoStruct tmpUserInfo;
	bResult = pCorbaClient->GetIWUSerInfo(_UserInfo.out());

	if (bResult)
	{
		ZoneIwUserInfoBuffer.RemoveAll();

		for (::CORBA::ULong i=0; i<_UserInfo->length(); i++)
		{
			tmpUserInfo.IW_ID = _UserInfo[i].IW_ID;
			tmpUserInfo.USER_ID  = _UserInfo[i].USER_ID;

			nSize = _UserInfo[i].ZONE_ID.length();
			tmpUserInfo.Zone.length(nSize);

			for (::CORBA::ULong j=0; j<nSize; j++)
			{
				tmpUserInfo.Zone[j] = _UserInfo[i].ZONE_ID[j];
			}

			ZoneIwUserInfoBuffer.Add(tmpUserInfo);
		}
	}

	return 1;
}

long MiscHandling::ForceLogout(CString super_id, CString user_id)
{
	CCorbaIwClient * pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	BOOL bResult(FALSE);
    bResult = pCorbaClient->Force_User_Logout(super_id, user_id);

	if (bResult == TRUE)
		return 1;
	else
		return -1;
}

long MiscHandling::UpdateELS_ID(long ir_id, long els_id1, long els_id2)
{
	pFrame->UpdateELS_ID(ir_id, els_id1, els_id2);

	return 1L;
}

long MiscHandling::FireProcessEnd(itransport::FireProcessStruct fire_process)
{
	/* More details added later,*/
	pFrame->PostMessage(WM_FIRE_PROCESS, 2, NULL); /* 2 to End */
//	pFrame->ShowActivationPlanStatus(2);
	return 1L;
}

long MiscHandling::FireProcessStart(itransport::FireProcessStruct fire_process)
{
	/* More details added later,*/

	long zone_id = fire_process.fire_zone;

	pFrame->PostMessage(WM_FIRE_PROCESS, 1, zone_id); /* 1 to start */
//	pFrame->ShowActivationPlanStatus(1);
	return 1L;
}

long MiscHandling::SwitchIFM(bool bOn)
{
	CCorbaIwClient * pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	BOOL bResult(FALSE);

	short onoff(0);

	if (bOn == true)
	{
		onoff = 1;
	}

	else
	{
		onoff = 0;
	}

    const char *user_id = pFrame->m_Globe.sCurrentUserID;

	bResult = pCorbaClient->Switch_IFM(user_id, onoff);

	if (bResult == TRUE)
		return 1;
	else
		return -1;
}
void MiscHandling::UpdateSystemStatusOnStatusBar()
{
	//emas status change
	pFrame->PostMessage(WM_EMAS_HEALTH_STATUS, NULL,NULL);
	//ea status change
	pFrame->PostMessage(WM_EMAS_HEALTH_STATUS, NULL,NULL);
	//glide status change
	pFrame->PostMessage(WM_GLIDE_HEALTH_STATUS, NULL,NULL);
	//UMH status change
	pFrame->PostMessage(WM_UMH_HEALTH_STATUS, NULL, NULL);

	pFrame->PostMessage(WM_KPE_HEALTH_STATUS, NULL, NULL);

	pFrame->PostMessage(WM_ST_HEALTH_STATUS, NULL, NULL);
}

void MiscHandling::Switch_IW_Gis(short rOnOff,bool bFromEventChannel)
{
	if (pApp->sLaunchGIS.CompareNoCase("Yes") == 0) {
		if (rOnOff == 0) {
			// notify GIS to switch off
			if (bFromEventChannel == true){
				pFrame->PostMessage(WM_GIS_DOWN_MSG, NULL, NULL);
			}

			if (pFrame->m_pConnectedSock != NULL) {
				pFrame->m_pConnectedSock->SendGisExit();

				pFrame->bSocketConnected = false;
				log.InsertLog("Socket", "MiscHandling::Switch_IW_Gis", "reset socket connection status");
			}
		}
		if (rOnOff == 1) {
			// switch on GIS
			pApp->LaunchGIS();
		}
	}
}

void MiscHandling::Switch_IW_Gis_Dem(short rOnOff)
{
	if (pApp->sLaunchGIS.CompareNoCase("Yes") == 0) {
		if (rOnOff == 0) {
			// notify GIS to switch off
			pFrame->PostMessage(WM_GIS_DOWN_MSG, NULL, NULL);
			if (pFrame->m_pConnectedSock != NULL) {
				pFrame->m_pConnectedSock->SendGisExit();
				pFrame->bSocketConnected = false;
				log.InsertLog("Socket", "MiscHandling::Switch_IW_Gis_Dem", "reset socket connection status");
			}
		}
		if (rOnOff == 1) {
			// switch on GIS
			pApp->LaunchGIS();
		}
	}
}

void MiscHandling::ShutdownOIM(const char *user_id)
{
	pApp->pCorbaIW->GetIwCorbaClient()->corbaClient->CO_Shutdown_OIM(user_id);
}

void MiscHandling::RefreshGIS()
{
	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendRefreshGIS();
}

UINT  MiscHandling::WaitToGetDEMStatus(LPVOID pParam)
{
	MiscHandling *pThis = (MiscHandling *) pParam;
	long nInterval = 60*1000*2;
	DWORD dwStart = GetTickCount();

	while( GetTickCount() - dwStart < nInterval )
    {
		Sleep(40);
	}

	pThis->log.InsertExceptionError(_T("Waited for 2 Minutes already, now ready to show the Dialog Box"), _T(""));

	pThis->DisplayDEMInfo();
	return 1L;
}

void MiscHandling::DisplayDEMInfo()
{
	// 2. Get the DEM status
	bool bDemRes = pApp->pCorbaIW->GetIwCorbaClient()->GetDEMStatus(pApp->sUserID);

	CString strTemp;
	strTemp.Format("%d", bDemRes);
	log.InsertExceptionError(_T("The current DEM status retreived is "), strTemp);

	// 3. determine if call the show dem status
	if (!bDemRes)
		pFrame->PostMessage(WM_MODE_SWITCHING,1,0);

	// 1. Kill the thread first
	if (m_chkDEMThread != NULL){
//		m_chkDEMThread->SuspendThread();
		TerminateThread(m_chkDEMThread->m_hThread, 0);
		CloseHandle(m_chkDEMThread->m_hThread);

		m_chkDEMThread = NULL;
	}
}

long MiscHandling::UpdateSiteLOCK(itransport::LockChangeStruct lock)
{
	if (pFrame == NULL)
		return -1;

	if (pFrame->bMainFrameVisible == FALSE)
		return 0L;

	IWErrorMsgDlg	MsgDlg;
	CString Site_ID,User_ID,IW_ID;

	Site_ID.Format("%d",lock.SITE_ID);
	User_ID.Format("%s",lock.USER_ID);
	IW_ID.Format("%s",lock.IW_ID);

	CFunctionControl m_FunctionControl;
	CString sUserTitle = m_FunctionControl.GetUserTitle();

	if (sUserTitle == "DO")
	{
		if (lock.CYCLE_TIME_LOCKED >0)
		{
			MsgDlg.nType = 3;
			MsgDlg.m_sTitle.Format("Junction Control");
			MsgDlg.m_sMsg.Format("Junction Control Command Sent Out! \n Type: Cycle Time Lock \n Site ID: " + Site_ID + "\n User ID: " + User_ID + "      IW ID: "  + IW_ID );
			MsgDlg.m_sMsg = MsgDlg.m_sMsg;
			MsgDlg.DoModal();
		}

		if (lock.MD_LOCKED >0)
		{
			MsgDlg.nType = 3;
			MsgDlg.m_sTitle.Format("Junction Control");
			MsgDlg.m_sMsg.Format("Jucntion Control Command Sent Out! \n Type: Marriage/Divorce \n Site ID: " + Site_ID + "\n User ID: " + User_ID + "      IW ID: "  + IW_ID );
			MsgDlg.m_sMsg = MsgDlg.m_sMsg;
			MsgDlg.DoModal();
		}
	}

	return 1;
}

// versoin 6.16
long MiscHandling::LoadEMASTunnelVMSEqtList()
{
	log.Message("MiscHandling::LoadEMASTunnelVMSEqtList", "start.");
	CCorbaIwClient * pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
    ::CORBA::ULong nSize(0);

	BOOL bResult(FALSE);
     ::itransport::StringSeq_var seqvar;
	bResult = pCorbaClient-> GetEMASTunnelVMSEqtList(seqvar);

	if (bResult)
	{
		CString str;
        EMASTunnelVMSEqtList.RemoveAll();
		for (int i = 0; i < seqvar->length(); i++) {
			str = (*seqvar)[i];
			EMASTunnelVMSEqtList.Add(str);
		}
	}

	log.Message("MiscHandling::LoadEMASTunnelVMSEqtList", "end.");
	return 1;
}

// version 6.16
bool MiscHandling::isEMASTunnelVMSEqt(CString eqt_id)
{
	bool bResult(false);
	CString sTemp;

	try{
		int nArrayCount = EMASTunnelVMSEqtList.GetSize();
		for (int i = 0; i < nArrayCount; i++) {
			sTemp = EMASTunnelVMSEqtList[i] ;
			if (eqt_id.CompareNoCase(sTemp) == 0) {
				bResult = true;
				break;
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("MiscHandling::isEMASTunnelVMSEqt"), eqt_id);
	}

	return bResult;
}

//for KPE Interface 01/10/2005 by yxb . Refresh KPE Equipment in GIS
void MiscHandling::RefreshGISEqt_KPE(CString sEqtID)
{
	sEqtID.TrimRight();

	try {
		if (sEqtID.GetLength() == 0) // No Eqt ID
		{
			return;
		}

		GisProtocol::SendGisEqtRefresh stSendGisRefresh;
		stSendGisRefresh.sEqtID = sEqtID;
		if ( pFrame->m_pConnectedSock != NULL)
		{
			log.Trace("Equipment Status Refresh for ",sEqtID);
			pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"KPE_Channel");
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(" MiscHandling::RefreshGISEqt_KPE\t"), sEqtID);
	}
}

void MiscHandling::RefreshGISEqt_FCT(CString sEqtID)
{
	sEqtID.TrimRight();

	try {
		if (sEqtID.GetLength() == 0) // No Eqt ID
		{
			return;
		}

		if(sEqtID.CompareNoCase("JFNG_00_00001") == 0)
		{
			pFrame->PostMessage(WM_REFRESH_TOOLBAR, (WPARAM)(new CString("FCT")), 0);
		}

		GisProtocol::SendGisEqtRefresh stSendGisRefresh;
		stSendGisRefresh.sEqtID = sEqtID;
		if ( pFrame->m_pConnectedSock != NULL)
		{
			// 6.41
			///log.InsertEventChannel(_T(" MiscHandling::RefreshGISEqt_FCT :  ") +  sEqtID);
			//
			pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"FCT_Channel");
		}
	} ///// Try
	catch(...)
	{
		log.InsertExceptionError(_T(" MiscHandling::RefreshGISEqt_FCT\t"), sEqtID);
	}
}

/* ver ERS */
void MiscHandling::RefreshGISEqt_ERS(CString sEqtID)
{
	sEqtID.TrimRight();

	try {
		if (sEqtID.GetLength() == 0) // No Eqt ID
		{
			return;
		}

		GisProtocol::SendGisEqtRefresh stSendGisRefresh;
		stSendGisRefresh.sEqtID = sEqtID;
		if ( pFrame->m_pConnectedSock != NULL)
		{
			log.InsertEventChannel(_T(" MiscHandling::RefreshGISEqt_ERS :  ") +  sEqtID);
			pFrame->m_pConnectedSock->SendRequestEqtRefresh(stSendGisRefresh,"ERS_Channel");
		}
	} ///// Try
	catch(...)
	{
		log.InsertExceptionError(_T(" MiscHandling::RefreshGISEqt_ERS\t"), sEqtID);
	}
}

long MiscHandling::GetEndPointEACId(const char * road_name, float km_mark, short direction)
{
	::CORBA::Long ret = -1;
	CIWApp *pApp =(CIWApp *) AfxGetApp(); 
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	if (!pCorbaClient->GetCorridorID(road_name, km_mark, direction, ret))
		return -1;
	else
	{
		return ret;
	}
}

//WangDa added for Restart Visinotify in IW
long MiscHandling::RestartVisinotify(CString user_id)
{
	CCorbaIwClient * pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	BOOL bResult(FALSE);
    bResult = pCorbaClient->RestartVisinotify(user_id);
	
	if (bResult == TRUE)
		return 1;
	else
		return -1;
}
