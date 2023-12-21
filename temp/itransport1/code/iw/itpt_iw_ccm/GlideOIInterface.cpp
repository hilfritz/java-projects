// GlideOIInterface.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: GlideOIInterface.cpp
//
// Objective: This class is to implement Glide interface with OI Engine
// Authors : Leong HC
// Created : September 2003
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "Mainfrm.h"
#include "GlideOIInterface.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif


// ------------------------------------------------------------------------- //
//	Constructors/Destructors
// ------------------------------------------------------------------------- //
CGlideOIInterface::CGlideOIInterface()
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

}

CGlideOIInterface::~CGlideOIInterface()
{

}

// ------------------------------------------------------------------------- //
//	Functions to get GLIDE configuration details through CorbaIWClient
// ------------------------------------------------------------------------- //
int CGlideOIInterface::m_GetRegionDetails(int &iNumOfRegions, GlideRegionStruct RegionDetails[MAX_REGION])
{
	

	int	nResult(-1);
	iNumOfRegions = 0;
	
	itransport::RegionStructSeq_var  RegionList;
	nResult = pCorbaClient->GetRegionDetails(RegionList.out());

	// Call function successful
	if (nResult == 0) {

		int		i, j;
		BOOL	bNewEntry;
		::CORBA::ULong k;
		CString	tempReg[MAX_REGION];

		// Initialization
		for (i=0; i<MAX_REGION; i++) {
			tempReg[i].Format("0");
			RegionDetails[i].NumOfSites = 0;
			RegionDetails[i].RegionID.Format("0");
			for (j=0; j<MAX_SITE; j++) {
				RegionDetails[i].SiteID[j] = 0;
				RegionDetails[i].SSID[j] = 0;
			}
		}
		// Determine number of regions and insert their respective names into an array
		for (k=0; k<RegionList->length(); k++) {
			for (i=0; i<MAX_REGION; i++) {
				if (tempReg[i].Compare(RegionList[k].REGION_NAME) == 0) {
					bNewEntry = FALSE;
					break;
				}
				else
					bNewEntry = TRUE;
			}
			if (bNewEntry) {
				tempReg[iNumOfRegions].Format(RegionList[k].REGION_NAME);
				iNumOfRegions++;
			}
		}

		CString sTemp;
		// Fill in the region names into the GlideRegionStruct
		for (i=0; i<iNumOfRegions; i++) 
			RegionDetails[i].RegionID.Format(tempReg[i]);
		
		int iRLSize = RegionList->length();
		// Fill in the SS ID and Site ID into each region in the GlideRegionStruct
		for (k=0; k<iRLSize; k++) {
			i = 0;
				// Condition put in to prevent looping in program //version 6.26
			//if (k > MAX_SITE)	continue;

			while (i<iNumOfRegions) {
                 
				// Condition put in to prevent looping in program //version 6.26.2
				//if (RegionDetails[i].RegionID == (RegionList[k].REGION_NAME))
				if (RegionDetails[i].RegionID == (RegionList[k].REGION_NAME) && (RegionDetails[i].NumOfSites < MAX_SITE )  ) {
					RegionDetails[i].SSID[RegionDetails[i].NumOfSites] = RegionList[k].SS_NO;
					RegionDetails[i].SiteID[RegionDetails[i].NumOfSites] = RegionList[k].SITE_ID;
					RegionDetails[i].NumOfSites++;
					break;
				}
				else	i++;
				// Condition put in to prevent looping in program //version 6.24
					if (i > MAX_REGION)	break;

			}
		
		}
	}
	
	return nResult;
}

int CGlideOIInterface::m_GetSiteLineNum(long SiteID, CString &TelLineNum)
{
	int	nResult(-1);
	::CORBA::String_var	TelLineRef;

	nResult = pCorbaClient->GetSiteInventory(SiteID, TelLineRef);

	// Call function successful
	if (nResult == 0) {
		TelLineNum = TelLineRef;
	}
	
	return nResult;
}

int	CGlideOIInterface::m_GetConfigCyclePlan(long SiteID, GlideCycTimeStruct &SiteCycTimePlanDetails)
{
	int		i, j, nResult;
	BOOL	bSiteMatch;
	CString	RegionID;
	short	SSID;

	i = 0;
	nResult = -1;
	bSiteMatch = FALSE;

	// Retrieve RegionID and SSID from RegionDetails using SiteID
	while (!bSiteMatch) {
		for (j=0; j<pFrame->m_RegionDetails[i].NumOfSites; j++) {
			if (pFrame->m_RegionDetails[i].SiteID[j] == SiteID) {
				RegionID.Format(pFrame->m_RegionDetails[i].RegionID);
				SSID = pFrame->m_RegionDetails[i].SSID[j];
				bSiteMatch = TRUE;
			}
		}
		i++;
		// Condition put in to prevent looping in program
		if (i > MAX_REGION)	break;
	}

	itransport::CyclePlanStructSeq_var	CyclePlanList;
	nResult = pCorbaClient->GetConfigCyclePlan(RegionID, SSID, CyclePlanList.out());

	// Call function successful
	if (nResult == 0) {
		// Determine number of Cycle Plans and insert their respective names into the Struct
		SiteCycTimePlanDetails.SiteID		= SiteID;
		SiteCycTimePlanDetails.NumOfPlans	= CyclePlanList->length();

		if (SiteCycTimePlanDetails.NumOfPlans > MAX_PLAN)
			SiteCycTimePlanDetails.NumOfPlans = MAX_PLAN;
		for (::CORBA::ULong k=0; k<SiteCycTimePlanDetails.NumOfPlans; k++) {
			SiteCycTimePlanDetails.PlanID[k] = CyclePlanList[k].planNo;
			SiteCycTimePlanDetails.CycleLength[k] = CyclePlanList[k].cl;
		}
	}
	
	return nResult;
}

int	CGlideOIInterface::m_GetConfigSplitPlan(long SiteID, GlideSplitPlanStruct &SiteSplitPlanDetails)
{
	//AfxMessageBox("m_GetConfigSplitPlan() starts");
	int	nResult(-1);
	itransport::SiteSplitPlanStruct_var	SpPlanList;

	nResult = pCorbaClient->GetConfigSplitPlan(SiteID, SpPlanList.out());
	// Call function successful
	if (nResult == 0) {
		// Determine number of Split Plans and insert their respective names into the Struct
		SiteSplitPlanDetails.SiteID		= SiteID;
		SiteSplitPlanDetails.NumOfPlans = SpPlanList->planSeq.length();

		if (SiteSplitPlanDetails.NumOfPlans > MAX_PLAN)
			SiteSplitPlanDetails.NumOfPlans = MAX_PLAN;
		for (::CORBA::ULong k=0; k<SiteSplitPlanDetails.NumOfPlans; k++)
			SiteSplitPlanDetails.PlanID[k] = SpPlanList->planSeq[k].planNo;
	}
	
	//AfxMessageBox("m_GetConfigSplitPlan() ends");
	return nResult;
}

int	CGlideOIInterface::m_GetConfigOffsetPlan(long SiteID, GlideOffsetPlanStruct &SiteOffsetPlanDetails)
{
	int	nResult(-1);
	
	itransport::SiteOffsetPlanStructSeq_var	OffPlanList;
	nResult = pCorbaClient->GetConfigOffsetPlan(SiteID, OffPlanList.out());

	// Call function successful
	if (nResult == 0) {
		// Determine number of Offset Plans and insert their respective names into the Struct
		SiteOffsetPlanDetails.SiteID	= SiteID;
		SiteOffsetPlanDetails.NumOfPlans= OffPlanList->length();

		if (SiteOffsetPlanDetails.NumOfPlans > MAX_PLAN)
			SiteOffsetPlanDetails.NumOfPlans = MAX_PLAN;
		for (::CORBA::ULong k=0; k<SiteOffsetPlanDetails.NumOfPlans; k++)
			SiteOffsetPlanDetails.PlanID[k] = OffPlanList[k].planNo;
	}
	
	return nResult;
}

int	CGlideOIInterface::m_GetConfigLinkPlan(long SiteID, GlideLinkPlanStruct &SiteLinkPlanDetails)
{

	int		i, j, nResult;
	BOOL	bSiteMatch;
	CString	RegionID;
	short	SSID;

	i = 0;
	nResult = -1;
	bSiteMatch = FALSE;

	// Retrieve RegionID and SSID from RegionDetails using SiteID
	while (!bSiteMatch) {
		for (j=0; j<pFrame->m_RegionDetails[i].NumOfSites; j++) {
			if (pFrame->m_RegionDetails[i].SiteID[j] == SiteID) {
				RegionID.Format(pFrame->m_RegionDetails[i].RegionID);
				SSID = pFrame->m_RegionDetails[i].SSID[j];
				bSiteMatch = TRUE;
			}
		}
		i++;
		// Condition put in to prevent looping in program
		if (i > MAX_REGION)	break;
	}

	itransport::LinkPlanStructSeq_var	LinkPlanList;
	nResult = pCorbaClient->GetConfigLinkPlan(RegionID, SSID, LinkPlanList.out());

	// Call function successful
	if (nResult == 0) {
		// Determine number of Offset Plans and insert their respective names into the Struct
		SiteLinkPlanDetails.SiteID	= SiteID;
		SiteLinkPlanDetails.NumOfPlans= LinkPlanList->length();

		if (SiteLinkPlanDetails.NumOfPlans > MAX_PLAN)
			SiteLinkPlanDetails.NumOfPlans = MAX_PLAN;
		for (::CORBA::ULong k=0; k<SiteLinkPlanDetails.NumOfPlans; k++)
			SiteLinkPlanDetails.PlanID[k] = LinkPlanList[k].PlanNo;
	}
	
	return nResult;
}

int	CGlideOIInterface::m_GetAPSChangeLimit(short &Limit)
{
	int		nResult(-1);
	short	change_limit;

	nResult = pCorbaClient->GetASPChangeLimit(change_limit);
	// Call function successful
	if (nResult == 0) {
		Limit = change_limit;
	}
	
	return nResult;
}

int	CGlideOIInterface::m_GetConfigLockDuration(short &Duration)
{
	int		nResult(-1);
	short	lock_limit;

	nResult = pCorbaClient->GetLockTimeDuration(lock_limit);
	// Call function successful
	if (nResult == 0) {
		Duration = lock_limit;
	}
	
	return nResult;
}

int	CGlideOIInterface::m_GetSitePhaseTime(long SiteID, int &NumOfPhase, int PhaseTime[MAX_PHASE])
{
	int		nResult(-1);
	itransport::StringList_var	Phase_list;
	itransport::LongList_var	Time_list;

	nResult = pCorbaClient->GetSitePhaseTime(SiteID, Phase_list.out(), Time_list.out());
	// Call function successful
	if (nResult == 0) {
		NumOfPhase = Phase_list->length();
		if (NumOfPhase > MAX_PHASE)	NumOfPhase = MAX_PHASE;
		for (::CORBA::ULong i=0; i<NumOfPhase; i++) 
			PhaseTime[i] = Time_list[i];
	}
	
	return nResult;
}

// ------------------------------------------------------------------------- //
//	Functions to set/clear GLIDE Plan through CorbaIWClient
// ------------------------------------------------------------------------- //
int	CGlideOIInterface::m_SetCycleTime(long SiteID, short CycTime, short LockTime)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->SetGlidePlan("CYCLETIME", UserID, SiteID, LockTime, CycTime, 0);

	return nResult;
}

int	CGlideOIInterface::m_ClearCycleTimeLock(long SiteID)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ClearGlidePlan("CYCLETIME", UserID, SiteID);

	return nResult;
}

int	CGlideOIInterface::m_SetSplitPlan(long SiteID, short SplitPlan, short LockTime)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->SetGlidePlan("SPLITPLAN", UserID, SiteID, LockTime, SplitPlan, 0);

	return nResult;
}

int	CGlideOIInterface::m_ClearSplitPlanLock(long SiteID)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ClearGlidePlan("SPLITPLAN", UserID, SiteID);

	return nResult;
}

int	CGlideOIInterface::m_SetOffsetPlan(long SiteID, short OffsetPlan, short LockTime)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->SetGlidePlan("OFFSETPLAN", UserID, SiteID, LockTime, OffsetPlan, 0);

	return nResult;
}

int	CGlideOIInterface::m_ClearOffsetPlanLock(long SiteID)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ClearGlidePlan("OFFSETPLAN", UserID, SiteID);

	return nResult;
}

int	CGlideOIInterface::m_SetLinkPlan(long SiteID, short LinkPlan, short LockTime, short Offset)
{

	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->SetGlidePlan("LINKPLAN", UserID, SiteID, LockTime, LinkPlan, Offset);

	return nResult;
}

int	CGlideOIInterface::m_ClearLinkPlanLock(long SiteID)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ClearGlidePlan("LINKPLAN", UserID, SiteID);

	return nResult;
}

int	CGlideOIInterface::m_SetActivePhaseSplit(long SiteID, short LockTime, char PhaseID, short SplitChange, short ChangeType)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->SetActiveSplitPlan(UserID, SiteID, LockTime, PhaseID, SplitChange, ChangeType);

	return nResult;
}

int	CGlideOIInterface::m_ClearActivePhaseSplitLock(long SiteID)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ClearGlidePlan("APSPLAN", UserID, SiteID);

	return nResult;
}

int	CGlideOIInterface::m_SetMDPlan(long SiteID, short MDSelect, short LockTime)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->SetGlidePlan("MDPLAN", UserID, SiteID, LockTime, MDSelect, 0);

	return nResult;
}

int	CGlideOIInterface::m_ClearMDPlanLock(long SiteID)
{
	CString	UserID;
	UserID.Format(pFrame->m_Globe.sCurrentUserID);

	int	nResult(-1);
	nResult = pCorbaClient->ClearGlidePlan("MDPLAN", UserID, SiteID);

	return nResult;
}

