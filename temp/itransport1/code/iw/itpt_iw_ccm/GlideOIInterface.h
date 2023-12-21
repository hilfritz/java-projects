// GlideOIInterface.h : header file
//

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxtempl.h>
#include "CorbaIwClient.h"
#include "ActionPlanOIInterface.h"
#include "IWErrorMsgDlg.h"

#define	PLAN_TYPE	8 /*ver 6.31 - Glide PP : a new Glide Predefined Plan type - Action list*/
#define	MAX_REGION	50
#define	MAX_SITE	256					//WangDa modified for Change Request
#define	MAX_PLAN	16
#define	MAX_PHASE	7

struct GlideRegionStruct
{
	CString	RegionID;
	int		NumOfSites;
	short	SSID[MAX_SITE];
	long	SiteID[MAX_SITE];
};

struct GlideCycTimeStruct
{
	long	SiteID;
	int		NumOfPlans;
	short	PlanID[MAX_PLAN];
	short	CycleLength[MAX_PLAN];
};
	
struct GlideSplitPlanStruct
{
	long	SiteID;
	int		NumOfPlans;
	short	PlanID[MAX_PLAN];
	int		NumOfPhasePerPlan[MAX_PLAN];
	char	PhaseID[MAX_PLAN][MAX_PHASE];
	short	SplitVal[MAX_PLAN][MAX_PHASE];
	short	ValType[MAX_PLAN][MAX_PHASE];
};

struct GlideOffsetPlanStruct
{
	long	SiteID;
	int		NumOfPlans;
	short	PlanID[MAX_PLAN];
};

struct GlideLinkPlanStruct
{
	long	SiteID;
	int		NumOfPlans;
	short	PlanID[MAX_PLAN];
};

class CIWApp;
class CGlideOIInterface
{
public:

	CGlideOIInterface();
	virtual ~CGlideOIInterface();

	// Configuration Details
	int	m_GetRegionDetails(int &, GlideRegionStruct[]);
	int	m_GetSiteLineNum(long, CString &);
	int	m_GetConfigCyclePlan(long, GlideCycTimeStruct &);
	int	m_GetConfigSplitPlan(long, GlideSplitPlanStruct &);
	int	m_GetConfigOffsetPlan(long, GlideOffsetPlanStruct &);
	int	m_GetConfigLinkPlan(long, GlideLinkPlanStruct &);
	int	m_GetAPSChangeLimit(short &);
	int	m_GetConfigLockDuration(short &);
	int	m_GetSitePhaseTime(long, int &, int []);

	CIWApp *pApp;
	CMainFrame *pFrame;
	CCorbaIwClient *pCorbaClient;
	// Operation Functions
	int	m_SetCycleTime(long SiteID, short CycTime, short LockTime);
	int	m_ClearCycleTimeLock(long SiteID);
	int	m_SetSplitPlan(long SiteID, short SplitPlan, short LockTime);
	int	m_ClearSplitPlanLock(long SiteID);
	int	m_SetOffsetPlan(long SiteID, short OffsetPlan, short LockTime);
	int	m_ClearOffsetPlanLock(long SiteID);
	int	m_SetLinkPlan(long SiteID, short LinkPlan, short LockTime, short Offset);
	int	m_ClearLinkPlanLock(long SiteID);
	int	m_SetActivePhaseSplit(long SiteID, short LockTime, char PhaseID, short SplitChange, short ChangeType);
	int	m_ClearActivePhaseSplitLock(long SiteID);
	int	m_SetMDPlan(long SiteID, short MDSelect, short LockTime);
	int	m_ClearMDPlanLock(long SiteID);

public:
//	const CCorbaIwClient *pCorbaClient;

private:

};
