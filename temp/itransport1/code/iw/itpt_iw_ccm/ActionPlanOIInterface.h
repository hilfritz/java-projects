// ActionPlanOIInterface.h : header file
//

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

//#include <afxtempl.h>
#include "CorbaIwClient.h"

#define	MAX_FIRE_AREA		100
#define	PP_TIMEOUT_INTERVAL	300000//30000		//*YL*

// ---------- Definition of structures used for PP Corba Handling ---------- //
struct	PPHeaderStruct
{
	long	PP_ID;
	CString	PPDescription;
	short	PP_Type;
	long	External_ID;
	short	InhibitFlag;
	short	Firemode;
	short	Firezone;
	short	ActivateFlag;
	short   Zone_ID; /*ver 6.36*/
};

struct	PPCommandStruct
{
	long    Plan_ID;
	long	Cmd_ID; // for IP
	CString sCmd_ID; // for AP
	CString req_id;  // for EMAS
	CString	Sys_ID;
	CString	Ctrl_Type;
	CString	Eqt_SiteID;
	CString	Cmd_String;
	short	Confirm;

	int  ope_status;
	int  tagging;

	CString cmd_status;
	char First_Char;
	char Second_Char;

	int nAP; // AP belong to els id 1 or els id 2
	long ack; // for persistency.
	PPCommandStruct() :
	ack(-1)
	{}
};

struct	PPScheduleStruct
{
	long	Sch_ID;
	long	PP_ID;
	long	Sch_Date;
	short	Frequency_type;
	long	Frequency;
	BOOL	bModified;
};

struct	PPActiveListStruct
{
	BOOL	bReturned;
	long	PP_ID;
	CString	Exec_ID;
	long	Cmd_ID;
	long	ReplyCode;
};

struct	PPEMASCtrlStruct
{
	CString		szEqptID;
	CString		szCtrlType;
	CString		szCtrlCmd;
};

struct	PPEACtrlStruct
{
	CString	equipType;
	CString	equipID;
	CString	cmdCode;  //"DISP_TXT_MSG" or "SET_DIM_LVL"
	CString cmdValue;   // "dimLvl,dimMode" or "displayMode, toggleMode , pageData[]"
};

struct	PPPGSCtrlStruct
{
	CString	equipType;
	CString	equipID;
	CString	cmdCode;  //"DISP_TXT_MSG" or "SET_DIM_LVL"
	CString cmdValue;   // "dimLvl,dimMode" or "displayMode, toggleMode , pageData[]"
};

class CIWApp;
// ---------- Definition of class used for PP Corba Handling --------------- //
class CPPOIInterface
{
public:

	CPPOIInterface();
	virtual ~CPPOIInterface();

	PPHeaderStruct	PPHeaderTempHolder;
	PPCommandStruct	PPCmdTempHolder;
	PPScheduleStruct	PPSchTempHolder;

	CArray<CString, CString>	PPFireAreaBuffer;
	CArray<PPHeaderStruct, PPHeaderStruct> PPHeaderBuffer;
	CArray<PPCommandStruct, PPCommandStruct> PPCmdBuffer;
	CArray<PPScheduleStruct, PPScheduleStruct> PPSchBuffer;

	// Configuration Details
	/*ver 6.36 new pp zone*/
	int	m_GetPrdPlanList(short PPType, short PPZone, short FireMode, short ActivateFlag);
	/*ver 6.36 new pp zone*/
	int	m_GetFBPrdPlanList(short PPType, short PPZone, short FireMode, short ActivateFlag);
	int	m_GetFireAreaList();
	int	m_GetPrdPlan(long PP_ID);
	int	m_GetSchPrdPlan(long PP_ID);
	int	m_GetFirePlan(short FireZone, short ActivateFlag);

	// Operation Functions
	static UINT	m_AddPrdPlan(LPVOID	pParam);
	static UINT	m_ModifyPrdPlan(LPVOID	pParam);
	static UINT	m_DeletePrdPlan(LPVOID	pParam);
	int	m_ActivatePrdPlan(::itransport::PrdPlanHeaderStruct PP_ActivatePlan, CString &strExecID, long fireAreaID);
	int	m_ReleasePrdPlan(::itransport::PrdPlanHeaderStruct PP_ReleasePlan, CString &strExecID);
	int	m_AddSchedulePrdPlan(::itransport::SchedulePrdPlanStruct& PP_NewSch, ::CORBA::Long &Sch_ID);
	int	m_ModifySchedulePrdPlan(::itransport::SchedulePrdPlanStruct& PP_NewSch);
	int m_DeleteSchedulePrdPlan(::CORBA::Long Sch_ID);

public:
	const CCorbaIwClient *pCorbaClient;

	CIWApp *pApp;
	CMainFrame *pFrame; 
private:

};
