// GlideOIInterface.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: GlideOIInterface.cpp
//
// Objective: This class is to implement PP interface with OI Engine
// Authors : Leong HC
// Created : 13 September 2003
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "Mainfrm.h"
#include "ActionPlanOIInterface.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif


// ------------------------------------------------------------------------- //
//	Constructors/Destructors
// ------------------------------------------------------------------------- //
CPPOIInterface::CPPOIInterface()
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pCorbaClient = NULL;
}

CPPOIInterface::~CPPOIInterface()
{

}

// ------------------------------------------------------------------------- //
//	Functions to get PP configuration details through CorbaIWClient
// ------------------------------------------------------------------------- //
/*ver 6.36 new pp zone*/
int	CPPOIInterface::m_GetPrdPlanList(short PPType, short PPZone, short FireMode, short ActivateFlag)
{
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int	nResult(-1);
	::itransport::PrdPlanHeaderStructSeq_var	PP_List;

	nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
	// Call function successful
	if (nResult == 0) {
		PPHeaderBuffer.RemoveAll();
		for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
			PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
			PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
			PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
			PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
			PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
			PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
			PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
			PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

			PPHeaderBuffer.Add(PPHeaderTempHolder);
		}
	}
	return nResult;
}

/* ver 6.36 new pp zone*/
int	CPPOIInterface::m_GetFBPrdPlanList(short PPType, short PPZone, short FireMode, short ActivateFlag)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	CIWErrorLog log;
	int	nResult(-1);
	::itransport::PrdPlanHeaderStructSeq_var	PP_List;

	// Nine different combinations to retrieve Plan List
	// (FM, AF): (0,0),(0,1),(1,0),(1,1),(0,2),(2,0),(1,2),(2,1),(2,2)

	// For cases (0,0), (0,1), (1,0), (1,1), same actions as in platform mode
	if (((int)FireMode < 2) && ((int)ActivateFlag < 2)) {
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			PPHeaderBuffer.RemoveAll();
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID;

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		return nResult;
	}
	// For cases (2,0), (2,1)
	else if (((int)FireMode == 2) && ((int)ActivateFlag < 2)) {
		FireMode = 0;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			PPHeaderBuffer.RemoveAll();
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		Sleep(200);
		FireMode = 1;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		return nResult;
	}
	// For cases (0,2), (1,2)
	else if (((int)FireMode < 2) && ((int)ActivateFlag == 2)) {
		ActivateFlag = 0;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			PPHeaderBuffer.RemoveAll();
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		Sleep(200);
		ActivateFlag = 1;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				//PPHeaderTempHolder.Firezone			= PP_List[i].FIRE_ZONE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		return nResult;
	}
	// For case (2,2)
	else {
		FireMode = 0;
		ActivateFlag = 0;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			PPHeaderBuffer.RemoveAll();
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				//PPHeaderTempHolder.Firezone			= PP_List[i].FIRE_ZONE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		Sleep(200);
		FireMode = 0;
		ActivateFlag = 1;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				//PPHeaderTempHolder.Firezone			= PP_List[i].FIRE_ZONE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		Sleep(200);
		FireMode = 1;
		ActivateFlag = 0;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				//PPHeaderTempHolder.Firezone			= PP_List[i].FIRE_ZONE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		Sleep(200);
		FireMode = 1;
		ActivateFlag = 1;
		nResult = pCorbaClient->GetPrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List.out());
		// Call function successful
		if (nResult == 0) {
			for (::CORBA::ULong i=0; i<PP_List->length(); i++) {
				PPHeaderTempHolder.PP_ID			= PP_List[i].PP_ID;
				PPHeaderTempHolder.PPDescription	= PP_List[i].PP;
				PPHeaderTempHolder.PP_Type			= PP_List[i].PP_TYPE;
				PPHeaderTempHolder.External_ID		= PP_List[i].EXTERNAL_ID;
				PPHeaderTempHolder.InhibitFlag		= PP_List[i].INHIBITION;
				PPHeaderTempHolder.Firemode			= PP_List[i].FIRE_MODE;
				//PPHeaderTempHolder.Firezone			= PP_List[i].FIRE_ZONE;
				PPHeaderTempHolder.ActivateFlag		= PP_List[i].DEACTIVATION;
				PPHeaderTempHolder.Zone_ID			= PP_List[i].ZONE_ID; /*ver 6.36*/

				PPHeaderBuffer.Add(PPHeaderTempHolder);
			}
		}
		else {
			PPHeaderBuffer.RemoveAll();
			return -1;
		}

		return nResult;
	}
}

int	CPPOIInterface::m_GetFireAreaList()
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int	nResult(-1);
	::itransport::StringList_var	FA_List;

	nResult = pCorbaClient->GetFireAreaList(FA_List.out());
	// Call function successful
	if (nResult == 0) {
		CString	szFireList;
		for (::CORBA::ULong i=0; i<FA_List->length(); i++) {
			szFireList.Format(FA_List[i]);
			PPFireAreaBuffer.Add(szFireList);
		}
	}
	return nResult;
}

int	CPPOIInterface::m_GetPrdPlan(long PP_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int	nResult(-1);
	::itransport::PrdPlanStruct_var	PP_CmdList;

	nResult = pCorbaClient->GetPrdPlan(PP_ID, PP_CmdList.out());
	// Call function successful
	if (nResult == 0) {
		PPHeaderTempHolder.PP_ID			= PP_CmdList->PP_HEADER.PP_ID;
		PPHeaderTempHolder.PPDescription	= PP_CmdList->PP_HEADER.PP;
		PPHeaderTempHolder.PP_Type			= PP_CmdList->PP_HEADER.PP_TYPE;
		PPHeaderTempHolder.External_ID		= PP_CmdList->PP_HEADER.EXTERNAL_ID;
		PPHeaderTempHolder.InhibitFlag		= PP_CmdList->PP_HEADER.INHIBITION;
		PPHeaderTempHolder.Firemode			= PP_CmdList->PP_HEADER.FIRE_MODE;
		//		PPHeaderTempHolder.Firezone			= PP_CmdList->PP_HEADER.FIRE_ZONE;
		PPHeaderTempHolder.ActivateFlag		= PP_CmdList->PP_HEADER.DEACTIVATION;
		PPHeaderTempHolder.Zone_ID			= PP_CmdList->PP_HEADER.ZONE_ID; /*ver 6.36*/

		PPCmdBuffer.RemoveAll();
		for (::CORBA::ULong i=0; i<PP_CmdList->PP_CMD_LIST.length(); i++) {
			PPCmdTempHolder.Cmd_ID		= PP_CmdList->PP_CMD_LIST[i].CMD_ID;
			PPCmdTempHolder.Sys_ID		= PP_CmdList->PP_CMD_LIST[i].SYS_ID;
			PPCmdTempHolder.Ctrl_Type	= PP_CmdList->PP_CMD_LIST[i].CTRL_TYPE;
			PPCmdTempHolder.Eqt_SiteID	= PP_CmdList->PP_CMD_LIST[i].EQT_SITE_ID;
			PPCmdTempHolder.Cmd_String	= PP_CmdList->PP_CMD_LIST[i].CMD_PARA;
			PPCmdTempHolder.Confirm		= PP_CmdList->PP_CMD_LIST[i].CONFIRM;
			PPCmdTempHolder.ack         = PP_CmdList->PP_CMD_LIST[i].ack;

			PPCmdBuffer.Add(PPCmdTempHolder);
		}
	}
	return nResult;
}

int	CPPOIInterface::m_GetSchPrdPlan(long PP_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int	nResult(-1);
	::itransport::SchedulePrdPlanStructSeq_var	PP_SchList;

	nResult = pCorbaClient->GetSchPrdPlan(PP_ID, PP_SchList.out());
	// Call function successful
	if (nResult == 0) {
		PPSchBuffer.RemoveAll();
		for (::CORBA::ULong i=0; i<PP_SchList->length(); i++) {
			PPSchTempHolder.Sch_ID		= PP_SchList[i].SCHEDULE_ID;
			PPSchTempHolder.PP_ID		= PP_SchList[i].PP_ID;
			PPSchTempHolder.Sch_Date	= PP_SchList[i].SCHEDULE_DATE/1000;
			PPSchTempHolder.Frequency	= PP_SchList[i].FREQUENCY;
			PPSchTempHolder.Frequency_type	= PP_SchList[i].FREQUENCY_TYPE;
			PPSchTempHolder.bModified	= FALSE;

			PPSchBuffer.Add(PPSchTempHolder);
		}
	}
	return nResult;
}

// ------------------------------------------------------------------------- //
//	Functions to add, modify and delete Predefined Plan
// ------------------------------------------------------------------------- //
UINT CPPOIInterface::m_AddPrdPlan(LPVOID pParam)
{
	try {
		CActionPlanView	*pThis = (CActionPlanView*) pParam;
		pThis->m_iThreadRetVal = 0;

		CString	UserID = pThis->pApp->sUserID;

		int		nResult(-1);
		long	PP_ID, External_ID;
		nResult = pThis->m_pCorbaClient->Add_PrdPlan(UserID, pThis->m_PP_NewPlan, PP_ID, External_ID);
		if (nResult == 0) {
			pThis->m_lThreadRetPPID	= PP_ID;
			pThis->m_iThreadRetVal	= 1;
			pThis->m_lThreadRetExternalID = External_ID;
		}
		else {
			pThis->m_lThreadRetPPID	= 0;
			pThis->m_iThreadRetVal	= 0;
			pThis->m_lThreadRetExternalID = -1;

		}
		return pThis->m_iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT CPPOIInterface::m_ModifyPrdPlan(LPVOID pParam)
{
	try {
		CActionPlanView	*pThis = (CActionPlanView*) pParam;
		pThis->m_iThreadRetVal = 0;

		CString	UserID = pThis->pApp->sUserID;

		int	nResult(-1);
		nResult = pThis->m_pCorbaClient->Modify_PrdPlan(UserID, pThis->m_PP_NewPlan);
		if (nResult == 0)
			pThis->m_iThreadRetVal	= 1;
		else
			pThis->m_iThreadRetVal	= 0;

		return pThis->m_iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT CPPOIInterface::m_DeletePrdPlan(LPVOID pParam)
{
	try {	
		CActionPlanView	*pThis = (CActionPlanView*) pParam;
		pThis->m_iThreadRetVal = 0;

		CString	UserID = pThis->pApp->sUserID;

		int	nResult(-1);
		nResult = pThis->m_pCorbaClient->Delete_PrdPlan(UserID, pThis->m_lThreadSendPPID);
		if (nResult == 0)
			pThis->m_iThreadRetVal	= 1;
		else
			pThis->m_iThreadRetVal	= 0;

		return pThis->m_iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

int	CPPOIInterface::m_ActivatePrdPlan(::itransport::PrdPlanHeaderStruct PP_ActivatePlan, CString	&strExecID, long fireAreaID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	CTime	myTime = CTime::GetCurrentTime().GetTime();
	strExecID.Format("%4d%02d%02d_%02d%02d%02d", myTime.GetYear(), myTime.GetMonth(),
			myTime.GetDay(), myTime.GetHour(), myTime.GetMinute(), myTime.GetSecond());

	int	nResult(-1);
	nResult = pCorbaClient->Activate_PrdPlan(UserID, PP_ActivatePlan, strExecID,fireAreaID);
	return nResult;
}

int	CPPOIInterface::m_ReleasePrdPlan(::itransport::PrdPlanHeaderStruct PP_ReleasePlan, CString &strExecID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	CTime	myTime = CTime::GetCurrentTime().GetTime();
	strExecID.Format("%4d%02d%02d_%02d%02d%02d", myTime.GetYear(), myTime.GetMonth(),
			myTime.GetDay(), myTime.GetHour(), myTime.GetMinute(), myTime.GetSecond());

	int	nResult(-1);
	nResult = pCorbaClient->Release_PrdPlan(UserID, PP_ReleasePlan, strExecID);
	return nResult;
}

// ------------------------------------------------------------------------- //
//	Functions to add, modify and delete Scheduled Plan
// ------------------------------------------------------------------------- //
int	CPPOIInterface::m_AddSchedulePrdPlan(::itransport::SchedulePrdPlanStruct& PP_NewSch, ::CORBA::Long &Sch_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->AddSchedulePrdPlan(UserID, PP_NewSch, Sch_ID);
	return nResult;
}

int	CPPOIInterface::m_ModifySchedulePrdPlan(::itransport::SchedulePrdPlanStruct& PP_NewSch)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ModifySchedulePrdPlan(UserID, PP_NewSch);
	return nResult;
}

int	CPPOIInterface::m_DeleteSchedulePrdPlan(::CORBA::Long Sch_ID)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->DeleteSchedulePrdPlan(UserID, Sch_ID);
	return nResult;
}

// ------------------------------------------------------------------------- //
//	Functions to retrieve Fire Plans
// ------------------------------------------------------------------------- //
int	CPPOIInterface::m_GetFirePlan(short FireZone, short ActivateFlag)
{
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	int	nResult(-1);
	::itransport::PrdPlanStructSeq_var	FP_List;

	if (FireZone < 500) {
		nResult = pCorbaClient->GetFirePlans(FireZone, ActivateFlag, FP_List.out());
	}
	else {
		nResult = pCorbaClient->GetFirePlans_ST(FireZone, ActivateFlag, FP_List.out());
	}

	// Call function successful
	if (nResult == 0) {
		PPHeaderBuffer.RemoveAll();
		for (::CORBA::ULong i=0; i<FP_List->length(); i++) {
			PPHeaderTempHolder.PP_ID			= FP_List[i].PP_HEADER.PP_ID;
			PPHeaderTempHolder.PPDescription	= FP_List[i].PP_HEADER.PP;
			PPHeaderTempHolder.PP_Type			= FP_List[i].PP_HEADER.PP_TYPE;
			PPHeaderTempHolder.External_ID		= FP_List[i].PP_HEADER.EXTERNAL_ID;
			PPHeaderTempHolder.InhibitFlag		= FP_List[i].PP_HEADER.INHIBITION;
			PPHeaderTempHolder.Firemode			= FP_List[i].PP_HEADER.FIRE_MODE;
			//PPHeaderTempHolder.Firezone			= PP_List[i].FIRE_ZONE;
			PPHeaderTempHolder.ActivateFlag		= FP_List[i].PP_HEADER.DEACTIVATION;
			PPHeaderTempHolder.Zone_ID			= FP_List[i].PP_HEADER.ZONE_ID; /*ver 6.36*/

			PPHeaderBuffer.Add(PPHeaderTempHolder);
		}
	}
	return nResult;
}
