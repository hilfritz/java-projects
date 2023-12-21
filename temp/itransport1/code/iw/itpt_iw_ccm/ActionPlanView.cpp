// ActionPlanView.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ActionPlanView.cpp
//
// Objective: This class implements the Predefined Plan (Configuration and
//			  Implementation) Dialog
// Author	: Zhou Liang
// Created	: May 2003
// Modified : Chen Yinghe	- August 2003
//			  Leong HC		- 11/09/2003
//			  Dinh Khac Thanh 29/10/2010
//			  Wang Da		- 04/10/2011
//
// Remarks	: Note that Frequency Type for "Once" is now using Type 3 and 9
//			  interchangeably. Do not need to alter till Type 9 is defined
//			  for something else
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "ActionPlanView.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "ZoneManager.h"
#include "EquipIdParser.h"
#include "VmsHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

enum { PP_EMAS, PP_GLIDE, PP_FCT, PP_MIXED, PP_EA, PP_PGS};	
enum { PPCMD_DELAY, PPCMD_EMAS, PPCMD_GLIDE, PPCMD_FCT, PPCMD_EA, PPCMD_PGS};	
static char* its[] = { "EMAS", "GLIDE", "Short Tunnels", "EA", "PGS" };     //Zhenbiao modified for SGT version    

/////////////////////////////////////////////////////////////////////////////
// CActionPlan
const int REPLY_CODE_LOCATION = 5;
IMPLEMENT_DYNCREATE(CActionPlanView, CFormView)

class ActionPlanViewImpl
{
	public:
		ActionPlanViewImpl(CActionPlanView* pActionPlanView):p(pActionPlanView) { }

		void GetCommand(int nItem, CString& cmdType, CString& equipment,
				CString& command, CString& equipType)
		{
			ASSERT(p != NULL);
			CReportCtrl *pCmdList = &(p->m_PlanDetailDlg.m_DetailList);
			cmdType = pCmdList->GetItemText(nItem, 2);
			equipment = pCmdList->GetItemText(nItem, 3);
			command = pCmdList->GetItemText(nItem, 4);
			equipType = equipment.Left(4);
			equipType.MakeUpper();
		}

		void GetEACommand(int nItem, CString& cmdType, CString& equipment,
				CString& command, CString& equipType)
		{
			GetCommand(nItem, cmdType, equipment, command, equipType);
		}

		void GetPGSCommand(int nItem, CString& cmdType, CString& equipment,
				CString& command, CString& equipType)
		{
			GetCommand(nItem, cmdType, equipment, command, equipType);
		}

	private:
		CActionPlanView* p;
};

CActionPlanView::CActionPlanView()
: CFormView(CActionPlanView::IDD)
{
	//{{AFX_DATA_INIT(CActionPlanView)
	m_PPDescription = _T("");
	m_TotalRecords = _T("");
	m_PPID = _T("");
	//}}AFX_DATA_INIT
	m_bInit = FALSE;

	// default setting, ActionPlan is not triggered from GIS
	bGISTrigger = false;

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	pImpl = new ActionPlanViewImpl(this);
	m_PlanDetailDlg.SetActionPlanViewParent(this);

	//Set GIS Path
	m_ConfigFile.SetConfigFile(CGlobeVar::CCM_PATH + "Setting.cfg");
	_bstr_t sGisPath;
	if (!m_ConfigFile.GetTagValue("[GIS VMS path]", sGisPath))
		m_gisPath = CGlobeVar::CCM_PATH + "\\VMS\\";
	else
		m_gisPath = (char *)sGisPath;
}

CActionPlanView::~CActionPlanView()
{
	pFrame->m_NumOfActivePP--;
	pFrame->m_pActionPlanView[m_iWindowID] = NULL;
	if (pFrame->m_NumOfActivePP == 0) {
		pFrame->m_MaxActivePP = 0;
	}
	delete pImpl;
}

void CActionPlanView::DoDataExchange(CDataExchange* pDX)
{
	CFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CActionPlanView)
	DDX_Control(pDX, IDC_PP_ZONE, m_PPZone);
	DDX_Control(pDX, IDC_PP_IMP_REL_STATUS, m_ImplementStatus);
	DDX_Control(pDX, IDC_PP_SAVE_PLAN, m_SavePlan);
	DDX_Control(pDX, IDC_PP_SIMULATION, m_SimulationPlan);
	DDX_Control(pDX, IDC_PP_DELETE_COMMAND, m_DeleteCommand);
	DDX_Control(pDX, IDC_PP_EDIT_COMMAND, m_EditCommand);
	DDX_Control(pDX, IDC_PP_ADD_COMMAND, m_AddCommand);
	DDX_Control(pDX, IDC_PP_DELETE_PLAN, m_DeletePlan);
	DDX_Control(pDX, IDC_PP_DUPLICATE_PLAN, m_DuplicatePlan);
	DDX_Control(pDX, IDC_PP_MODIFY_PLAN, m_ModifyPlan);
	DDX_Control(pDX, IDC_PP_RELEASE_PLAN, m_ReleasePlan);
	DDX_Control(pDX, IDC_PP_IMPLEMENT, m_ImplementPlan);
	DDX_Control(pDX, IDC_PP_SEARCH_PLAN, m_SearchPlan);
	DDX_Control(pDX, IDC_PP_CREATE_PLAN, m_CreatePlan);
	DDX_Control(pDX, IDC_PP_COMMAND_ITEM, m_CommandItem);
	DDX_Control(pDX, IDC_PP_TYPE, m_PPType);
	DDX_Control(pDX, IDC_PP_FIREZONE, m_FireZone);
	DDX_Control(pDX, IDC_TAB_CTL, m_TabCtl);
	DDX_Control(pDX, IDC_ACTION_PLAN_LIST, m_ActionPlanList);
	DDX_Text(pDX, IDC_PP_DESCRIPTION, m_PPDescription);
	DDV_MaxChars(pDX, m_PPDescription, 64);
	DDX_Text(pDX, IDC_PP_TOTAL_RECORDS, m_TotalRecords);
	DDX_Text(pDX, IDC_PP_ID, m_PPID);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CActionPlanView, CFormView)
	//{{AFX_MSG_MAP(CActionPlanView)
	ON_WM_CREATE()
	ON_BN_CLICKED(IDC_PP_CREATE_PLAN, OnPPCreatePlan)
	ON_BN_CLICKED(IDC_PP_SEARCH_PLAN, OnPPSearchPlan)
	ON_BN_CLICKED(IDC_PP_IMPLEMENT, OnPPImplementPlan)
	ON_BN_CLICKED(IDC_PP_DUPLICATE_PLAN, OnPPDuplicatePlan)
	ON_BN_CLICKED(IDC_PP_DELETE_PLAN, OnPPDeletePlan)
	ON_BN_CLICKED(IDC_PP_MODIFY_PLAN, OnPPModifyPlan)
	ON_BN_CLICKED(IDC_PP_ADD_COMMAND, OnPPAddCommand)
	ON_BN_CLICKED(IDC_PP_DELETE_COMMAND, OnPPDeleteCommand)
	ON_BN_CLICKED(IDC_PP_SIMULATION, OnPPSimulation)
	ON_BN_CLICKED(IDC_PP_SAVE_PLAN, OnPPSavePlan)
	ON_BN_CLICKED(IDC_PP_CLOSE, OnPPCloseWindow)
	ON_BN_CLICKED(IDC_PP_EDIT_COMMAND, OnPPEditCommand)
	ON_BN_CLICKED(IDC_PP_RELEASE_PLAN, OnPPReleasePlan)
	ON_BN_CLICKED(IDC_PP_FIREMODE_YES, OnPPFireModeYes)
	ON_BN_CLICKED(IDC_PP_FIREMODE_NO, OnPPFireModeNo)
	ON_NOTIFY(NM_CLICK, IDC_TAB_CTL, OnClickTabCtl)
	ON_EN_CHANGE(IDC_PP_DESCRIPTION, OnChangePPDescription)
	ON_BN_CLICKED(IDC_PP_ACTIVATION_YES, OnPPActivationYes)
	ON_BN_CLICKED(IDC_PP_ACTIVATION_NO, OnPPActivationNo)
	ON_BN_CLICKED(IDC_PP_INHIBITION_YES, OnPPInhibitionYes)
	ON_BN_CLICKED(IDC_PP_INHIBITION_NO, OnPPInhibitionNo)
	ON_CBN_SELCHANGE(IDC_PP_TYPE, OnSelchangePPType)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_ACTION_PLAN_LIST, OnItemchangedActionPlanList)
	ON_NOTIFY(NM_CLICK, IDC_ACTION_PLAN_LIST, OnClickActionPlanList)
	ON_COMMAND(ID_HELP, OnHelp)
ON_CBN_SELCHANGE(IDC_PP_ZONE, OnSelchangePpZone)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CActionPlan diagnostics

#ifdef _DEBUG
void CActionPlanView::AssertValid() const
{
	CFormView::AssertValid();
}

void CActionPlanView::Dump(CDumpContext& dc) const
{
	CFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CActionPlanView message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions of the Predefined Plan Dialog
// ------------------------------------------------------------------------- //
int CActionPlanView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame = (CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CActionPlanView::OnInitialUpdate()
{
	CFormView::OnInitialUpdate();

	// Initialization of member variables
	m_iWindowID = 0;
	m_iLastPPSel= -1;
	m_lExternalID = 0;
	m_iThreadRetVal = 0;

	m_lThreadRetPPID = 0;
	m_lThreadRetExternalID = -1;

	m_lThreadSendPPID = 0;

	m_bCreateInProgress		= FALSE;
	m_bModifyInProgress		= FALSE;
	m_bDuplicateInProgress	= FALSE;
	m_bCommandModified		= FALSE;
	m_bScheduleModified		= FALSE;

	m_FireModeDisplay[0].Format("No");
	m_FireModeDisplay[1].Format("Yes");
	m_ActivationDisplay[0].Format("Activation");
	m_ActivationDisplay[1].Format("Deactivation");
	m_InhibitionDisplay[0].Format("No");
	m_InhibitionDisplay[1].Format("Yes");

	m_SchFreqTypeDisplay[0].Format("Min");
	m_SchFreqTypeDisplay[1].Format("Hr");
	m_SchFreqTypeDisplay[2].Format("Day");
	m_SchFreqTypeDisplay[3].Format("Once");
	/*ver 6.36 new freq types*/
	m_SchFreqTypeDisplay[4].Format("Weekday");
	m_SchFreqTypeDisplay[5].Format("Sat");
	m_SchFreqTypeDisplay[6].Format("Sun");

	m_TotalRecords.Format("0");
	ResetPPTypeCombo();

	ResetPPZoneCombo();

	m_ActivePPList.RemoveAll();
	m_ReleasePPList.RemoveAll();

	// Display Settings for the Generic Predefined Plan Dialog
	RECT	rc;
	rc.left		= 0;
	rc.top		= 0;
	rc.right	= 1000;
	rc.bottom	= 800;
	pParentFrame->SetWindowPos(NULL, rc.left, rc.top, rc.right, rc.bottom, SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Predefined Plan Configuration");

	// Display Settings for PP Implementation Dialog
	if (pFrame->m_Globe.bImplementPlan == TRUE) {
		pParentFrame->SetWindowText("Predefined Plan Implementation");

		m_CreatePlan.ShowWindow(SW_HIDE);
		m_ImplementPlan.ShowWindow(SW_SHOWNORMAL);
		m_ReleasePlan.ShowWindow(SW_SHOWNORMAL);
		m_ModifyPlan.ShowWindow(SW_HIDE);
		m_DuplicatePlan.ShowWindow(SW_HIDE);
		m_DeletePlan.ShowWindow(SW_HIDE);
		m_SimulationPlan.ShowWindow(SW_HIDE);
		m_SavePlan.ShowWindow(SW_HIDE);
		m_EditCommand.SetWindowText("View");
		m_ImplementStatus.ShowWindow(SW_SHOWNORMAL);	// Leong HC - 20/02/04

		m_PlanDetailDlg.IsConfiguration(false); // yinghe -=18/08/2004
		m_iWorkMode = 1;
	}

	// Display Settings for PP Configuration Dialog
	else {
		m_CreatePlan.ShowWindow(SW_SHOWNORMAL);
		m_ImplementPlan.ShowWindow(SW_HIDE);
		m_ReleasePlan.ShowWindow(SW_HIDE);
		m_ModifyPlan.ShowWindow(SW_SHOWNORMAL);
		m_DuplicatePlan.ShowWindow(SW_SHOWNORMAL);
		m_DeletePlan.ShowWindow(SW_SHOWNORMAL);
		m_SimulationPlan.ShowWindow(SW_SHOWNORMAL);
		m_SavePlan.ShowWindow(SW_SHOWNORMAL);
		m_EditCommand.SetWindowText("Edit/View");
		m_ImplementStatus.ShowWindow(SW_HIDE);			// Leong HC - 20/02/04

		m_ModifyPlan.EnableWindow(FALSE);
		m_DuplicatePlan.EnableWindow(FALSE);
		m_DeletePlan.EnableWindow(FALSE);

		m_PlanDetailDlg.IsConfiguration(true);  // yinghe --18/08/2004

		m_iWorkMode = 0;
	}

	// Leong HC - 14/10
	m_iWindowID = pFrame->m_NumOfActivePP++;
	pFrame->m_MaxActivePP++;
	pFrame->m_pActionPlanView[m_iWindowID] = this;

	// Initialization of Controls - Disable controls by default
	DisablePlanEdit();
	DisableCommandControl();

	// Initialization for List and Tabs
	InitList();
	InitTab();

	if (pFrame->m_Globe.bPPActivateByTimer == TRUE) {
		pFrame->m_Globe.bPPActivateByTimer = FALSE;
		LoadPlanByTimer(pFrame->m_Globe.m_PPID_ByTimer);
	}
	m_bInit = TRUE;
}

void CActionPlanView::ResetPPZoneCombo()
{
	m_PPZone.ResetContent();
	m_PPZone.AddString("All Zones");
	m_PPZone.AddString("ZONE 1");
	m_PPZone.AddString("ZONE 2");
	m_PPZone.AddString("ZONE 3");
	m_PPZone.AddString("ZONE 4");
	m_PPZone.AddString("ZONE 5");
	m_PPZone.AddString("ZONE 6");
	m_PPZone.AddString("FCT");
	m_PPZone.AddString("WVT");
	m_PPZone.AddString("SGT");
	m_PPZone.AddString("CTE Tunnel");
	m_PPZone.AddString("EAC 50");
	m_PPZone.AddString("EAC 51");
	m_PPZone.AddString("EAC 52");
	m_PPZone.AddString("EAC 53");
	m_PPZone.AddString("EAC 54");
	m_PPZone.AddString("EAC 55");
	m_PPZone.AddString("EAC 56");
	m_PPZone.AddString("EAC 57");
	m_PPZone.AddString("EAC 58");
	m_PPZone.AddString("EAC 59");
	m_PPZone.SetCurSel(0);
}

void CActionPlanView::ResetPPTypeCombo()
{
	m_PPType.ResetContent();
	m_PPType.AddString("EMAS");
	m_PPType.AddString("GLIDE");
	m_PPType.AddString("Short Tunnels");              //WangDa mnodified for WVT version//Zhenbiao added for SGT version
	m_PPType.AddString("MIXED");
	m_PPType.AddString("EA/PGS");
	m_PPType.SetCurSel(0);
}

void CActionPlanView::InitList()
{
	CReportCtrl *pList = &m_ActionPlanList;
	pList->SetGridLines(TRUE);

	if (pApp->nCurrentWorkMode == FALLBACK_MODE)  {
		pList->SetHeadings(_T("PP ID, 80; Description, 320; Fire Mode, 80;\
					Activation, 90; Inhibition, 80"));
	}
	else {
		pList->SetHeadings(_T("PP ID, 80; Description, 320; Fire Mode, 80;\
					Activation, 90; Inhibition, 80; External ID, 80"));
	}

	// Initialization of PP List when activated by GIS Fire Alarm
	if (pFrame->m_Globe.stGisPpFir.bReceived == TRUE) {
		// Do not allow editing of plan since it is invoked by GIS
		DisablePlanEdit();

		// The PP Type can only be EMAS if invoked by GIS
		m_PPType.SetCurSel(PP_EMAS);
		m_PPZone.SetCurSel(0);

		// Load PPID and its contents for display
		IWErrorMsgDlg	ErrMsgDlg;
		short	iFireZone = atoi(pFrame->m_Globe.stGisPpFir.sFireZone);
		short	iActivate;
		CString strPPID, strPPDesc, strExternalID;

		if (pFrame->m_Globe.stGisPpFir.bDeactivated == FALSE) {
			iActivate = 0;
		}
		else {
			iActivate = 1;
		}

		if (m_PPOIInterface.m_GetFirePlan(iFireZone, iActivate) == 0) {
			pList->DeleteAllItems();
			for (int i=0; i<m_PPOIInterface.PPHeaderBuffer.GetSize(); i++) {
				strPPID.Format("%d", m_PPOIInterface.PPHeaderBuffer[i].PP_ID);
				strPPDesc.Format(m_PPOIInterface.PPHeaderBuffer[i].PPDescription);
				// version  6.26
				strExternalID.Format("%d", m_PPOIInterface.PPHeaderBuffer[i].External_ID);
				pList->InsertItem(i, strPPID, strPPDesc,
						m_FireModeDisplay[m_PPOIInterface.PPHeaderBuffer[i].Firemode],
						m_ActivationDisplay[m_PPOIInterface.PPHeaderBuffer[i].ActivateFlag],
						m_InhibitionDisplay[m_PPOIInterface.PPHeaderBuffer[i].InhibitFlag],
						strExternalID);

				m_PPType.SetCurSel(m_PPOIInterface.PPHeaderBuffer[i].PP_Type);

				short zoneID = m_PPOIInterface.PPHeaderBuffer[i].Zone_ID;
				short iZone = zoneID;
				if(zoneID == TUNNEL_ZONE)
					iZone = 10;
				if(zoneID < 0)
					iZone = 0;
				m_PPZone.SetCurSel(iZone);
			}
			pList->Sort("PP ID", true);
			m_TotalRecords.Format("%d", m_PPOIInterface.PPHeaderBuffer.GetSize());
			UpdateData(FALSE);
		}
		else {
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Failure to retrieve Fire Plan!");
			ErrMsgDlg.DoModal();
		}

		// This window is triggered from GIS,
		// added by Yinghe 2004/07/29
		bGISTrigger = true;

		// Load Activation Plan by GIS Fire Alarm
		if ((pFrame->m_Globe.stGisPpFir.bDeactivated) == FALSE) {
			CheckRadioButton(IDC_PP_FIREMODE_YES, IDC_PP_FIREMODE_NO, IDC_PP_FIREMODE_YES);
			CheckRadioButton(IDC_PP_INHIBITION_YES, IDC_PP_INHIBITION_NO, IDC_PP_INHIBITION_NO);
			CheckRadioButton(IDC_PP_ACTIVATION_YES, IDC_PP_ACTIVATION_NO, IDC_PP_ACTIVATION_YES);
		}
		// Load De-Activation Plan by GIS Fire Alarm
		else {
			CheckRadioButton(IDC_PP_FIREMODE_YES, IDC_PP_FIREMODE_NO, IDC_PP_FIREMODE_YES);
			CheckRadioButton(IDC_PP_INHIBITION_YES, IDC_PP_INHIBITION_NO, IDC_PP_INHIBITION_NO);
			CheckRadioButton(IDC_PP_ACTIVATION_YES, IDC_PP_ACTIVATION_NO, IDC_PP_ACTIVATION_NO);
		}
		// Reset bReceived flag to wait for next GIS prompt
		pFrame->m_Globe.stGisPpFir.bReceived = FALSE;
	}
	UpdateData(FALSE);
}

void CActionPlanView::InitTab()
{
	CPoint point;
	RECT rc;
	int nPageID = 0;
	
	m_TabCtl.GetWindowRect(&rc);
	point.x = rc.left - 5;
	point.y = rc.top - 80;
	m_TabCtl.SetTopLeftCorner(point);

	// Command List View
	if (pFrame->m_Globe.bImplementPlan == TRUE) {
		m_PlanDetailDlg.Create(IDD_DLG_ACTION_PLAN_DETAIL, this);
		m_PlanDetailDlg.m_InitImplementList();
		m_TabCtl.AddTab(&m_PlanDetailDlg, _T(" Command List "), nPageID++);
	}
	else {
		m_PlanDetailDlg.Create(IDD_DLG_ACTION_PLAN_DETAIL, this);
		m_PlanDetailDlg.m_InitConfigureList();
		m_TabCtl.AddTab(&m_PlanDetailDlg, _T(" Command List "), nPageID++);
	}

	// Schedule List View
	m_PlanScheduleDlg.Create(IDD_DLG_ACTION_PLAN_SCHEDULE, this);
	m_PlanScheduleDlg.m_InitList();
	m_TabCtl.AddTab(&m_PlanScheduleDlg, _T(" Schedule "), nPageID++);

	m_TabCtl.SetSelectedColor(RGB(0, 0, 255));
	m_TabCtl.SetMouseOverColor(RGB(255,80, 80));
	m_TabCtl.SelectTab(0);
}

void CActionPlanView::OnActivateView(BOOL bActivate, CView* pActivateView,
		CView* pDeactiveView)
{
	if (bActivate == TRUE) {
		if (m_bInit) {
			m_PlanDetailDlg.Invalidate(TRUE);
			m_PlanScheduleDlg.Invalidate(TRUE);
		}
	}
	CFormView::OnActivateView(bActivate, pActivateView, pDeactiveView);
}

// ------------------------------------------------------------------------- //
//       Functions for Implementation Plan Control Selection
// ------------------------------------------------------------------------- //
void CActionPlanView::OnPPImplementPlan()
{
	int	iPPType, iFireMode, iInhibition, iActivation;
	CReportCtrl *pList = &m_ActionPlanList;

	nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;

	CString strPPID, strExecID;
	strExecID.Format("");
	strPPID = pList->GetItemText(nSelected, 0);
	long lPP_ID = atol(strPPID);

	UpdateData(TRUE);
	iPPType		= m_PPType.GetCurSel();
	if (IsDlgButtonChecked(IDC_PP_FIREMODE_YES) == 1)		iFireMode = 1;
	else if (IsDlgButtonChecked(IDC_PP_FIREMODE_NO) == 1)	iFireMode = 0;

	if (IsDlgButtonChecked(IDC_PP_INHIBITION_YES) == 1)		iInhibition = 1;
	else if (IsDlgButtonChecked(IDC_PP_INHIBITION_NO) == 1)	iInhibition = 0;

	if (IsDlgButtonChecked(IDC_PP_ACTIVATION_YES) == 1)		iActivation = 0;
	else if (IsDlgButtonChecked(IDC_PP_ACTIVATION_NO) == 1)	iActivation = 1;

	IWErrorMsgDlg	QnsMsgDlg;
	IWErrorMsgDlg	ErrMsgDlg;
	QnsMsgDlg.nType = 2;
	QnsMsgDlg.m_sTitle.Format("Confirm Implement");
	QnsMsgDlg.m_sMsg.Format("Are you sure you want to activate the selected Plan?");
	QnsMsgDlg.DoModal();
	if (QnsMsgDlg.m_iReturn == IDYES){
		::itransport::PrdPlanHeaderStruct m_PP_ActivatePlan;
		m_PP_ActivatePlan.PP_ID			= lPP_ID;
		m_PP_ActivatePlan.PP			= m_PPDescription;
		m_PP_ActivatePlan.PP_TYPE		= iPPType;
		m_PP_ActivatePlan.EXTERNAL_ID	= m_lExternalID;
		m_PP_ActivatePlan.INHIBITION	= iInhibition;
		m_PP_ActivatePlan.FIRE_MODE		= iFireMode;
		m_PP_ActivatePlan.DEACTIVATION	= iActivation;

		long fireAreaID(-1);

		// determine if the window is triggered from GIS
		if (IsTriggeredFromGIS() == true)
		{
			fireAreaID = atol(pFrame->m_Globe.stGisPpFir.sFireZone);
		}

		if (m_PPOIInterface.m_ActivatePrdPlan(m_PP_ActivatePlan, strExecID,
					fireAreaID) == 0) {
			// Clear any "released plan" status display
			m_ReleasePPList.RemoveAll();
			RefreshCmdListInfo();
			RefreshSchListInfo();

			// Add the implemented commands into an active list
			PPActiveListStruct	ActivePPList;
			m_ActivePPList.RemoveAll();
			for (int i=0; i<m_PPCmdLocalBuffer.GetSize(); i++) {
				ActivePPList.bReturned = FALSE;
				ActivePPList.PP_ID = lPP_ID;
				ActivePPList.Exec_ID = strExecID;
				ActivePPList.Cmd_ID = m_PPCmdLocalBuffer[i].Cmd_ID;
				ActivePPList.ReplyCode = 0;
				m_ActivePPList.Add(ActivePPList);
			}

			CString sFireMode, sActivation;
			sFireMode = pList->GetItemText(nSelected, 2);
			sActivation = pList->GetItemText(nSelected,3);

			ErrMsgDlg.nType = SUCCESS_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Success");
			ErrMsgDlg.m_sMsg.Format("Predefined Plan %d activated!", lPP_ID);
			ErrMsgDlg.DoModal();

			m_ImplementStatus.SetWindowText("Plan Activated");
		}
		else {
			ErrMsgDlg.nType = ERROR_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Activation failed!");
			ErrMsgDlg.DoModal();
		}
	}
}

void CActionPlanView::OnPPReleasePlan()
{
	int	iPPType, iFireMode, iInhibition, iActivation;
	CReportCtrl *pList = &m_ActionPlanList;

	nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;

	CString strPPID, strExecID;
	strExecID.Format("");
	strPPID = pList->GetItemText(nSelected, 0);
	long lPP_ID = atol(strPPID);

	UpdateData(TRUE);
	iPPType = m_PPType.GetCurSel();
	if (iPPType != PP_EMAS && iPPType != PP_FCT) {		
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = ERROR_DIALOG;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("You can only release a EMAS or ST plan!");
		ErrMsgDlg.DoModal();
		return;
	}

	if (IsDlgButtonChecked(IDC_PP_FIREMODE_YES) == 1)		iFireMode = 1;
	else if (IsDlgButtonChecked(IDC_PP_FIREMODE_NO) == 1)	iFireMode = 0;

	if (IsDlgButtonChecked(IDC_PP_INHIBITION_YES) == 1)		iInhibition = 1;
	else if (IsDlgButtonChecked(IDC_PP_INHIBITION_NO) == 1)	iInhibition = 0;

	if (IsDlgButtonChecked(IDC_PP_ACTIVATION_YES) == 1)		iActivation = 0;
	else if (IsDlgButtonChecked(IDC_PP_ACTIVATION_NO) == 1)	iActivation = 1;

	IWErrorMsgDlg	QnsMsgDlg;
	IWErrorMsgDlg	ErrMsgDlg;
	QnsMsgDlg.nType = QUESTION_DIALOG;
	QnsMsgDlg.m_sTitle.Format("Confirm Release");
	QnsMsgDlg.m_sMsg.Format("Are you sure you want to release the selected Plan?");
	QnsMsgDlg.DoModal();
	if (QnsMsgDlg.m_iReturn == IDYES){
		::itransport::PrdPlanHeaderStruct m_PP_ReleasePlan;
		m_PP_ReleasePlan.PP_ID			= lPP_ID;
		m_PP_ReleasePlan.PP				= m_PPDescription;
		m_PP_ReleasePlan.PP_TYPE		= iPPType;
		m_PP_ReleasePlan.EXTERNAL_ID	= m_lExternalID;
		m_PP_ReleasePlan.INHIBITION		= iInhibition;
		m_PP_ReleasePlan.FIRE_MODE		= iFireMode;
		m_PP_ReleasePlan.DEACTIVATION	= iActivation;

		if (m_PPOIInterface.m_ReleasePrdPlan(m_PP_ReleasePlan, strExecID) == 0) {
			// Clear any "implemented plan" status display
			m_ActivePPList.RemoveAll();
			RefreshCmdListInfo();
			RefreshSchListInfo();
			// Add the released commands into an active list
			PPActiveListStruct	ReleasePPList;
			m_ReleasePPList.RemoveAll();
			for (int i=0; i<m_PPCmdLocalBuffer.GetSize(); i++) {
				ReleasePPList.bReturned = FALSE;
				ReleasePPList.PP_ID = lPP_ID;
				ReleasePPList.Exec_ID = strExecID;
				ReleasePPList.Cmd_ID = m_PPCmdLocalBuffer[i].Cmd_ID;
				ReleasePPList.ReplyCode = 0;
				m_ReleasePPList.Add(ReleasePPList);
			}

			ErrMsgDlg.nType = SUCCESS_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Success");
			ErrMsgDlg.m_sMsg.Format("Traffic equipment in Predefined Plan %d released!", lPP_ID);
			ErrMsgDlg.DoModal();

			m_ImplementStatus.SetWindowText("Plan Released");
		}
		else {
			ErrMsgDlg.nType = ERROR_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Release failed!");
			ErrMsgDlg.DoModal();
		}
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Configuration Plan Control Selection
// ------------------------------------------------------------------------- //
void CActionPlanView::OnPPSearchPlan()
{
	CReportCtrl *pList = &m_ActionPlanList;
	CString strPPID, strPPDesc, strExternalID;

	CActionPlanSearchDlg	searchdlg;
	if (searchdlg.DoModal() == IDOK) {
		if (pApp->nCurrentWorkMode == PLATFORM_MODE) {
			/* ver 6.36 new pp zone*/
			if (m_PPOIInterface.m_GetPrdPlanList(searchdlg.m_iPPType,
						searchdlg.m_iPPZone, searchdlg.m_iFireMode,
						searchdlg.m_iActivation) == 0) {
				pList->SetRedraw(FALSE);
				pList->DeleteAllItems();
				for (int i=0; i<m_PPOIInterface.PPHeaderBuffer.GetSize(); i++) {
					strPPID.Format("%d", m_PPOIInterface.PPHeaderBuffer[i].PP_ID);
					strPPDesc = m_PPOIInterface.PPHeaderBuffer[i].PPDescription;
					strExternalID.Format("%d",
							m_PPOIInterface.PPHeaderBuffer[i].External_ID);

					pList->InsertItem(i, strPPID, strPPDesc,
							m_FireModeDisplay[m_PPOIInterface.PPHeaderBuffer[i].Firemode],
							m_ActivationDisplay[m_PPOIInterface.PPHeaderBuffer[i].ActivateFlag],
							m_InhibitionDisplay[m_PPOIInterface.PPHeaderBuffer[i].InhibitFlag],
							strExternalID);
				}
				pList->Sort("PP ID", true);
				m_TotalRecords.Format("%d", m_PPOIInterface.PPHeaderBuffer.GetSize());
				UpdateData(FALSE);
				pList->SetRedraw(TRUE);

				m_PPType.SetCurSel(m_PPOIInterface.PPHeaderTempHolder.PP_Type);

				short zoneID = m_PPOIInterface.PPHeaderTempHolder.Zone_ID;
				short iZone = 0;
				if(zoneID == TUNNEL_ZONE)
					iZone = 10;
				if(zoneID < 0)
					iZone = 0;
				m_PPZone.SetCurSel(iZone);

				m_iLastPPSel = -1;
			}
			else {
				IWErrorMsgDlg	ErrMsgDlg;
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failure to retrieve PP Information!");
				ErrMsgDlg.DoModal();
			}
		}
		if (pApp->nCurrentWorkMode == FALLBACK_MODE) {
			if (m_PPOIInterface.m_GetFBPrdPlanList(searchdlg.m_iPPType,
						searchdlg.m_iPPZone, searchdlg.m_iFireMode,
						searchdlg.m_iActivation) == 0) {
				pList->SetRedraw(FALSE);
				pList->DeleteAllItems();
				for (int i=0; i<m_PPOIInterface.PPHeaderBuffer.GetSize(); i++) {
					strPPID.Format("%d", m_PPOIInterface.PPHeaderBuffer[i].PP_ID);
					strPPDesc = m_PPOIInterface.PPHeaderBuffer[i].PPDescription;

					pList->InsertItem(i, strPPID, strPPDesc,
							m_FireModeDisplay[m_PPOIInterface.PPHeaderBuffer[i].Firemode],
							m_ActivationDisplay[m_PPOIInterface.PPHeaderBuffer[i].ActivateFlag],
							m_InhibitionDisplay[m_PPOIInterface.PPHeaderBuffer[i].InhibitFlag]);
				}
				pList->Sort("PP ID", true);
				m_TotalRecords.Format("%d", m_PPOIInterface.PPHeaderBuffer.GetSize());

				m_PPType.SetCurSel(m_PPOIInterface.PPHeaderTempHolder.PP_Type);

				short zoneID = m_PPOIInterface.PPHeaderTempHolder.Zone_ID;
				short iZone = 0;
				if(zoneID == TUNNEL_ZONE)
					iZone = 10;
				if(zoneID < 0)
					iZone = 0;
				m_PPZone.SetCurSel(iZone);

				UpdateData(FALSE);
				pList->SetRedraw(TRUE);
				m_iLastPPSel = -1;
			}
			else {
				IWErrorMsgDlg	ErrMsgDlg;
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failure to retrieve PP Information!");
				ErrMsgDlg.DoModal();
			}
		}
	}
}

void CActionPlanView::OnPPCreatePlan()
{
	m_bCreateInProgress = !m_bCreateInProgress;

	if (m_bCreateInProgress) {
		ResetPPHeaderField();
		EnablePlanEdit();
		m_CreatePlan.SetWindowText("Cancel Create");
		m_ModifyPlan.EnableWindow(FALSE);
		m_DuplicatePlan.EnableWindow(FALSE);
		m_DeletePlan.EnableWindow(FALSE);
		m_SearchPlan.EnableWindow(FALSE);
		m_SimulationPlan.EnableWindow(FALSE);

		m_PlanDetailDlg.EnableOrderButton(TRUE);

		if (m_TabCtl.GetCurSel() == 0)
			EnableCommandControl();
		else
			DisableCommandControl();
	}
	else {
		ResetPPHeaderField();
		DisablePlanEdit();
		DisableCommandControl();
		m_CreatePlan.SetWindowText("Create Plan");
		RestorePPView();
		m_SearchPlan.EnableWindow(TRUE);
		m_SimulationPlan.EnableWindow(TRUE);
		if (m_PPDescription.Compare("") != 0) {
			m_ModifyPlan.EnableWindow(TRUE);
			m_DuplicatePlan.EnableWindow(TRUE);
			m_DeletePlan.EnableWindow(TRUE);
		}

		m_bCommandModified = FALSE;

		m_PlanDetailDlg.EnableOrderButton(FALSE);
	}
}

void CActionPlanView::OnPPModifyPlan()
{
	if (m_PPDescription.Compare("") == 0)
		return;

	m_bModifyInProgress = !m_bModifyInProgress;

	if (m_bModifyInProgress) {
		EnablePlanEdit();
		EnableCommandControl();
		m_ModifyPlan.SetWindowText("Cancel Modify");
		m_CreatePlan.EnableWindow(FALSE);
		m_DuplicatePlan.EnableWindow(FALSE);
		m_DeletePlan.EnableWindow(FALSE);
		m_SearchPlan.EnableWindow(FALSE);
		m_SimulationPlan.EnableWindow(FALSE);

		m_PlanDetailDlg.EnableOrderButton(TRUE);
	}
	else {
		DisablePlanEdit();
		DisableCommandControl();
		m_ModifyPlan.SetWindowText("Modify Plan");
		m_CreatePlan.EnableWindow(TRUE);
		m_DuplicatePlan.EnableWindow(TRUE);
		m_DeletePlan.EnableWindow(TRUE);
		m_SearchPlan.EnableWindow(TRUE);
		m_SimulationPlan.EnableWindow(TRUE);
		RestorePPView();

		m_bCommandModified = FALSE;
		m_bScheduleModified = FALSE;

		m_PlanDetailDlg.EnableOrderButton(FALSE);
	}
}

void CActionPlanView::OnPPDuplicatePlan()
{
	if (m_PPDescription.Compare("") == 0)
		return;

	m_bDuplicateInProgress = !m_bDuplicateInProgress;

	if (m_bDuplicateInProgress) {
		ResetPPSchList();
		EnablePlanEdit();
		m_DuplicatePlan.SetWindowText("Cancel Duplicate");
		m_CreatePlan.EnableWindow(FALSE);
		m_ModifyPlan.EnableWindow(FALSE);
		m_DeletePlan.EnableWindow(FALSE);
		m_SearchPlan.EnableWindow(FALSE);
		m_SimulationPlan.EnableWindow(FALSE);
		if (m_TabCtl.GetCurSel() == 0)
			EnableCommandControl();
		else
			DisableCommandControl();
		m_PPID.Format("");
		UpdateData(FALSE);
	}
	else {
		DisablePlanEdit();
		DisableCommandControl();
		m_DuplicatePlan.SetWindowText("Duplicate Plan");
		m_CreatePlan.EnableWindow(TRUE);
		m_ModifyPlan.EnableWindow(TRUE);
		m_DeletePlan.EnableWindow(TRUE);
		m_SearchPlan.EnableWindow(TRUE);
		m_SimulationPlan.EnableWindow(TRUE);
		RestorePPView();

		m_bCommandModified = FALSE;
	}
}

void CActionPlanView::OnPPDeletePlan()
{
	CReportCtrl *pList = &m_ActionPlanList;
	IWErrorMsgDlg	QnsMsgDlg;

	nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;
	if (m_PPDescription.Compare("") == 0)
		return;

	m_lThreadSendPPID = atol(pList->GetItemText(nSelected, 0));

	int	nSchSize = m_PPSchLocalBuffer.GetSize();
	if (nSchSize > 0) {
		QnsMsgDlg.nType = ERROR_DIALOG;
		QnsMsgDlg.m_sTitle.Format("Delete Error");
		QnsMsgDlg.m_sMsg.Format("You have one or more schedules for this Plan. Please remove the schedules before deleting this Plan.");
		QnsMsgDlg.DoModal();
		return;
	}

	QnsMsgDlg.nType = QUESTION_DIALOG;
	QnsMsgDlg.m_sTitle.Format("Confirm Delete");
	QnsMsgDlg.m_sMsg.Format("Do you want to delete the selected Plan?");
	QnsMsgDlg.DoModal();
	if (QnsMsgDlg.m_iReturn == IDYES) {
		IWErrorMsgDlg	ErrMsgDlg;
		CWinThread		*tDeletePPThread;

		m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();

		tDeletePPThread = AfxBeginThread(m_PPOIInterface.m_DeletePrdPlan, this);
		if (tDeletePPThread == NULL) {
			ErrMsgDlg.nType = ERROR_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Failed to create thread to delete plan.");
			ErrMsgDlg.DoModal();
			return;
		}
		DWORD rt = WaitForSingleObject(tDeletePPThread->m_hThread, PP_TIMEOUT_INTERVAL);
		if (rt == WAIT_TIMEOUT) {
			ErrMsgDlg.nType = ERROR_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Time out in deleting plan.");
			ErrMsgDlg.DoModal();
		}

		if (m_iThreadRetVal == 1) {
			pList->DeleteAllSelectedItems();
			ResetPPHeaderField();
			RestorePPView();
		}
		else {
			ErrMsgDlg.nType = ERROR_DIALOG;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Delete failed!");
			ErrMsgDlg.DoModal();
		}
	}
}

void CActionPlanView::OnPPSimulation()
{	
	if (pFrame->m_pConnectedSock == NULL)
		return;

	std::vector<CString> eqtIdVector;
	CString fileNameSimulation;
	int fileIndex = 1;
	eqtIdVector.clear();

	CReportCtrl *pList = &m_ActionPlanList;
	nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;
	if (m_PPDescription.Compare("") == 0)
		return;
	if (m_bCreateInProgress || m_bModifyInProgress || m_bDuplicateInProgress)
		return;
	int	iPPType = m_PPType.GetCurSel();
	if (iPPType != PP_EMAS && iPPType != PP_FCT ) {		//WangDa modified for WVT version
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = ERROR_DIALOG;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("You can only perform simulation for EMAS or ST plan!");
		ErrMsgDlg.DoModal();
		return;
	}
	// Format Command String into the GIS Command Buffer
	GisProtocol::SendGisSimulation stSendGisSimulation;
	CString		strEqtType;

	int	i, iItemforSIM;
	int	iItemInPP = m_PPCmdLocalBuffer.GetSize();
	iItemforSIM = 0;

	/////// Simulate EMAS PP
	if (iPPType == PP_EMAS ) {
		//Remove all files in PPSIM folder
		RemoveAllFiles(m_gisPath + "\\PPSIM\\");

		for (i=0; i<iItemInPP; i++) {
			strEqtType = m_PPCmdLocalBuffer[i].Eqt_SiteID.Mid(2, 3);
			strEqtType.MakeUpper();
			if ((strEqtType.Compare("TED") == 0) ||
					(strEqtType.Compare("TMD") == 0) ||
					(strEqtType.Compare("TTD") == 0) ||
					(strEqtType.Compare("LUS") == 0)) {
				stSendGisSimulation.sEqtID[iItemforSIM] = m_PPCmdLocalBuffer[i].Eqt_SiteID;
				stSendGisSimulation.sEqtCmd[iItemforSIM]= m_PPCmdLocalBuffer[i].Cmd_String;
				iItemforSIM++;
			}

			if ((strEqtType.Compare("TIP") == 0) ||
				(strEqtType.Compare("TEP") == 0) ||
				(strEqtType.Compare("TTP") == 0) ||
				(strEqtType.Compare("TSP") == 0) ||
				(strEqtType.Compare("TIC") == 0)) {
			
				itransport::EMAS_VMS_Detail detailTemp;

				int nPos = m_PPCmdLocalBuffer[i].Cmd_String.Find(vms::getTokenDelimiter());
				if(nPos != -1)
				{
					fileIndex = 1;

					for(int index=0;index<eqtIdVector.size();index++)
					{
						if(eqtIdVector[index]==m_PPCmdLocalBuffer[i].Eqt_SiteID)
							fileIndex++;
					}


					eqtIdVector.push_back(m_PPCmdLocalBuffer[i].Eqt_SiteID);

					CString fileNameTemp;
		
					fileNameTemp.Format("%s_%d", m_PPCmdLocalBuffer[i].Eqt_SiteID, fileIndex);
					//fileNameTemp.Format("%s", m_PPCmdLocalBuffer[i].Eqt_SiteID);
					fileNameTemp += ".emf";
					fileNameSimulation = m_gisPath + "\\PPSIM\\" + fileNameTemp;

					pApp->pVmsHandling->UpdateEmasPPSimulation(m_PPCmdLocalBuffer[i].Cmd_String, m_PPCmdLocalBuffer[i].Eqt_SiteID, fileNameSimulation);
					
					CString sMsg;
					sMsg.Format("File created: %s",fileNameTemp);
					log.Message("CActionPlanView::OnPPSimulation", sMsg);

					stSendGisSimulation.sEqtID[iItemforSIM] = m_PPCmdLocalBuffer[i].Eqt_SiteID;
					stSendGisSimulation.sEqtCmd[iItemforSIM]= fileNameTemp;
				}
				else
				{
					stSendGisSimulation.sEqtID[iItemforSIM] = m_PPCmdLocalBuffer[i].Eqt_SiteID;
					stSendGisSimulation.sEqtCmd[iItemforSIM]= m_PPCmdLocalBuffer[i].Cmd_String;
				}

				iItemforSIM++;
			}

			if (m_PPCmdLocalBuffer[i].Eqt_SiteID.Compare("DL") == 0) {
				stSendGisSimulation.sEqtID[iItemforSIM].Format("delay");
				stSendGisSimulation.sEqtCmd[iItemforSIM]= m_PPCmdLocalBuffer[i].Cmd_String;
				iItemforSIM++;
			}
		}
		stSendGisSimulation.iTotalItems = iItemforSIM;
		// --------------------------------------------------------------------- /
		// Send the GIS Command
		pFrame->m_pConnectedSock->SendRequestSimulation("SIM", stSendGisSimulation);
	}

	/////// Simulate FCT PP
	if (iPPType == PP_FCT ) {
		try
		{
			int iPos;
			CString tunnel ;
			for (i=0; i<iItemInPP; i++) {
				log.InsertLog("OnSimulatePP()","Equipment/Site ID",m_PPCmdLocalBuffer[i].Eqt_SiteID);
				if(m_PPCmdLocalBuffer[i].Eqt_SiteID != "DL"){
					if (m_PPCmdLocalBuffer[i].Eqt_SiteID.Find("_02_") != -1) //Zhenbiao added for SGT version
					{
						tunnel = "SGT";
					}
					if (m_PPCmdLocalBuffer[i].Eqt_SiteID.Find("_01_") != -1)
					{
						tunnel = "WVT";
					}
					else
					{
						tunnel = "FCT";
					}
				}

				iPos = m_PPCmdLocalBuffer[i].Eqt_SiteID.Find("_",0);
				strEqtType = m_PPCmdLocalBuffer[i].Eqt_SiteID.Left(iPos);
				strEqtType.MakeUpper();
				if ((strEqtType.Compare("TMD") == 0) ||
					(strEqtType.Compare("AVMS") == 0) ||
					(strEqtType.Compare("NES") == 0) ||
					(strEqtType.Compare("NLTS") == 0) ||
					(strEqtType.Compare("EVMS") == 0) ||
					(strEqtType.Compare("LUS") == 0) ||
					(strEqtType.Compare("TS") == 0)) {
					stSendGisSimulation.sEqtID[iItemforSIM] = m_PPCmdLocalBuffer[i].Eqt_SiteID;
					stSendGisSimulation.sEqtCmd[iItemforSIM]= m_PPCmdLocalBuffer[i].Cmd_String;
					iItemforSIM++;
				}
				
				if (m_PPCmdLocalBuffer[i].Eqt_SiteID.Compare("DL") == 0) {
					stSendGisSimulation.sEqtID[iItemforSIM].Format("delay");
					stSendGisSimulation.sEqtCmd[iItemforSIM]= m_PPCmdLocalBuffer[i].Cmd_String;
					iItemforSIM++;
				}
			}

			stSendGisSimulation.iTotalItems = iItemforSIM;
			// --------------------------------------------------------------------- /
			// Send the GIS Command
			pFrame->m_pConnectedSock->SendRequestSimulation(tunnel, stSendGisSimulation);
		}
		catch (CMemoryException* e)
		{
			
		}
		catch (CFileException* e)
		{
		}
		catch (CException* e)
		{
		}
		catch(...)
		{
			AfxMessageBox("Simulation Failed");
			return;
		}
	}

}

//version  6.26 , add the external ID to list
void CActionPlanView::OnPPSavePlan()
{
	int	iPPType, iFireMode, iInhibition, iActivation, iDescription;
	int zoneID, iZone; /*ver 6.36*/
	CString strExternalID;
	bool bOrderChanged(false);

	bOrderChanged = m_PlanDetailDlg.IsOrderChanged();

	if (bOrderChanged == true)
	{
		m_bCommandModified = TRUE;
	}

	CReportCtrl *pList = &m_ActionPlanList;
	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
	IWErrorMsgDlg	ErrMsgDlg;

	if (m_bCreateInProgress || m_bModifyInProgress ||m_bDuplicateInProgress) {
		//	continue;
	}
	else {
		return;
	}

	UpdateData(TRUE);
	iPPType		= m_PPType.GetCurSel();

	/*ver 6.36 */
	iZone = m_PPZone.GetCurSel();
	//zoneID = iZone;
	if(iZone == 0)
		zoneID = -1; //blank, possible for AP from EMAS and FCT
	else if(iZone == 7)
		zoneID = FCT_ZONE;
	else if(iZone == 8)
		zoneID = WVT_ZONE;
	else if(iZone == 9)
		zoneID = SGT_ZONE;
	else if(iZone == 10)
		zoneID = TUNNEL_ZONE;
	else if(iZone == 11)
		zoneID = EAC_50;
	else if(iZone == 12)
		zoneID = EAC_51;
	else if(iZone == 13)
		zoneID = EAC_52;
	else if(iZone == 14)
		zoneID = EAC_53;
	else if(iZone == 15)
		zoneID = EAC_54;
	else if(iZone == 16)
		zoneID = EAC_55;
	else if(iZone == 17)
		zoneID = EAC_56;
	else if(iZone == 18)
		zoneID = EAC_57;
	else if(iZone == 19)
		zoneID = EAC_58;
	else if(iZone == 20)
		zoneID = EAC_59;

	// ----------- Set the FM, Inhibit & Activation options for GLIDE ------ //
	if (iPPType == PP_GLIDE) {
		CheckRadioButton(IDC_PP_FIREMODE_YES, IDC_PP_FIREMODE_NO, IDC_PP_FIREMODE_NO);
		CheckRadioButton(IDC_PP_ACTIVATION_YES, IDC_PP_ACTIVATION_NO, IDC_PP_ACTIVATION_YES);
		UpdateData(TRUE);
	}

	// ----------- Check for validity of input data ------------------------ //
	// Check if Fire Mode is selected
	if (IsDlgButtonChecked(IDC_PP_FIREMODE_YES) == 1)		iFireMode = 1;
	else if (IsDlgButtonChecked(IDC_PP_FIREMODE_NO) == 1)	iFireMode = 0;
	else													iFireMode = 2;
	// Check if Inhibition is selected
	if (IsDlgButtonChecked(IDC_PP_INHIBITION_YES) == 1)		iInhibition = 1;
	else if (IsDlgButtonChecked(IDC_PP_INHIBITION_NO) == 1)	iInhibition = 0;
	else													iInhibition = 2;
	// Check if Activation is selected
	if (IsDlgButtonChecked(IDC_PP_ACTIVATION_YES) == 1)		iActivation = 0;
	else if (IsDlgButtonChecked(IDC_PP_ACTIVATION_NO) == 1)	iActivation = 1;
	else													iActivation = 2;
	// Check if Description is entered
	if (m_PPDescription.Compare("") == 0)					iDescription = 2;
	else													iDescription = 0;

	// Prompt error if any of the above is not selected
	if ((iFireMode == 2) || (iInhibition == 2) || (iActivation == 2) || (iDescription == 2)) {
		ErrMsgDlg.nType = ERROR_DIALOG;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("One or more options are not correctly configured! Please check again.");
		ErrMsgDlg.DoModal();
		return;
	}

	// -- Check for correctness of data (e.g. GLIDE control in EMAS plan) -- //
	CString	strSysType;
	int		iList;

	if (iPPType != PP_GLIDE && iPPType != PP_MIXED) {
		for (iList=0; iList<pCmdList->GetItemCount(); iList++) {
			strSysType = pCmdList->GetItemText(iList, 1);
			if (strSysType.Compare("GL") == 0) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("You have selected some GLIDE controls for others plan. Please revise accordingly.");
				ErrMsgDlg.DoModal();
				return;
			}
		}
	}
	else if (iPPType != PP_EMAS && iPPType != PP_MIXED) {
		for (iList=0; iList<pCmdList->GetItemCount(); iList++) {
			strSysType = pCmdList->GetItemText(iList, 1);
			if (strSysType.Compare("EM") == 0) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("You have selected some EMAS controls for others plan. Please revise accordingly.");
				ErrMsgDlg.DoModal();
				return;
			}
		}
	}
	else if (iPPType != PP_EA && iPPType != PP_MIXED) {
		for (iList=0; iList<pCmdList->GetItemCount(); iList++) {
			strSysType = pCmdList->GetItemText(iList, 1);
			if (strSysType.Compare("EA") == 0) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("You have selected some EA controls for others plan. Please revise accordingly.");
				ErrMsgDlg.DoModal();
				return;
			}
		}
	}
	else if (iPPType != PP_FCT && iPPType != PP_MIXED) {
		for (iList=0; iList<pCmdList->GetItemCount(); iList++) {
			strSysType = pCmdList->GetItemText(iList, 1);
			if (strSysType.Compare("ST") == 0) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("You have selected some Short Tunnel controls for others plan. Please revise accordingly.");
				ErrMsgDlg.DoModal();
				return;
			}
		}
	}
	// ----------- Save a New Plan ----------------------------------------- //
	if (m_bCreateInProgress) {
		if (m_bCommandModified) {
			m_PP_NewPlan.PP_HEADER.PP_ID		= atol(m_PPID);
			m_PP_NewPlan.PP_HEADER.PP			= m_PPDescription;
			m_PP_NewPlan.PP_HEADER.PP_TYPE		= iPPType;
			m_PP_NewPlan.PP_HEADER.EXTERNAL_ID	= -1;
			m_PP_NewPlan.PP_HEADER.INHIBITION	= iInhibition;
			m_PP_NewPlan.PP_HEADER.FIRE_MODE	= iFireMode;
			m_PP_NewPlan.PP_HEADER.DEACTIVATION	= iActivation;
			m_PP_NewPlan.PP_HEADER.ZONE_ID		= zoneID; /*ver 6.36*/

			CString	strTemp1;
			::CORBA::ULong i;
			m_PP_NewPlan.PP_CMD_LIST.length(pCmdList->GetItemCount());
			for (i=0; i<pCmdList->GetItemCount(); i++) {
				strTemp1 = pCmdList->GetItemText(i, 0);
				m_PP_NewPlan.PP_CMD_LIST[i].CMD_ID		= i+1;
				strTemp1 = pCmdList->GetItemText(i, 1);
				m_PP_NewPlan.PP_CMD_LIST[i].SYS_ID		= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 2);
				m_PP_NewPlan.PP_CMD_LIST[i].CTRL_TYPE	= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 3);
				m_PP_NewPlan.PP_CMD_LIST[i].EQT_SITE_ID	= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 4);
				m_PP_NewPlan.PP_CMD_LIST[i].CMD_PARA	= strTemp1;
				m_PP_NewPlan.PP_CMD_LIST[i].CONFIRM		= 0;
				m_PP_NewPlan.PP_CMD_LIST[i].ack        = -1;
			}

// 			log.TraceFormat("CActionPlanView::OnPPSavePlan", "CmdId:%d, SysId:%s",
// 				m_PP_NewPlan.PP_CMD_LIST[0].CMD_ID, m_PP_NewPlan.PP_CMD_LIST[0].SYS_ID);

			log.TraceFormat("CActionPlanView::OnPPSavePlan", "Start");

			CWinThread *tAddPPThread;
			m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();

			tAddPPThread = AfxBeginThread(m_PPOIInterface.m_AddPrdPlan, this);
			if (tAddPPThread == NULL) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failed to create thread to save new plan.");
				ErrMsgDlg.DoModal();
				return;
			}

			DWORD rt = WaitForSingleObject(tAddPPThread->m_hThread, PP_TIMEOUT_INTERVAL);
			if (rt == WAIT_TIMEOUT) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Time out in saving new plan.");
				ErrMsgDlg.DoModal();
			}
			if (m_iThreadRetVal == 1) {
				m_PPID.Format("%d", m_lThreadRetPPID);

				strExternalID.Format("%d", m_lThreadRetExternalID);

				pList->InsertItem(0, m_PPID, m_PPDescription, m_FireModeDisplay[iFireMode],
						m_ActivationDisplay[iActivation], m_InhibitionDisplay[iInhibition], strExternalID);
				UpdateData(FALSE);
				pList->SetFocus();
				pList->UnSelectAllItems();
				pList->SelectItem(0, FALSE);
				pList->EnsureVisible(0, TRUE);

				ErrMsgDlg.nType = SUCCESS_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Success");
				ErrMsgDlg.m_sMsg.Format("New Plan %d saved successfully!", m_lThreadRetPPID);
				ErrMsgDlg.DoModal();
			}
			else {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Error in saving New Predefined Plan! Please try again.");
				ErrMsgDlg.DoModal();
				return;
			}
			m_bCommandModified = FALSE;
		}
		Sleep(500);
	}
	// ----------- Save a Modified Plan ------------------------------------ //
	if (m_bModifyInProgress) {
		if (m_bCommandModified) {
			m_PP_NewPlan.PP_HEADER.PP_ID		= atol(m_PPID);
			m_PP_NewPlan.PP_HEADER.PP			= m_PPDescription;
			m_PP_NewPlan.PP_HEADER.PP_TYPE		= iPPType;
			m_PP_NewPlan.PP_HEADER.EXTERNAL_ID	= m_lExternalID;
			m_PP_NewPlan.PP_HEADER.INHIBITION	= iInhibition;
			m_PP_NewPlan.PP_HEADER.FIRE_MODE	= iFireMode;
			m_PP_NewPlan.PP_HEADER.DEACTIVATION	= iActivation;
			m_PP_NewPlan.PP_HEADER.ZONE_ID		= zoneID; /*ver 6.36*/

			CString	strTemp1;
			::CORBA::ULong i;
			m_PP_NewPlan.PP_CMD_LIST.length(pCmdList->GetItemCount());
			for (i=0; i<pCmdList->GetItemCount(); i++) {
				strTemp1 = pCmdList->GetItemText(i, 0);
				m_PP_NewPlan.PP_CMD_LIST[i].CMD_ID		= i+1;
				strTemp1 = pCmdList->GetItemText(i, 1);
				m_PP_NewPlan.PP_CMD_LIST[i].SYS_ID		= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 2);
				m_PP_NewPlan.PP_CMD_LIST[i].CTRL_TYPE	= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 3);
				m_PP_NewPlan.PP_CMD_LIST[i].EQT_SITE_ID	= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 4);
				m_PP_NewPlan.PP_CMD_LIST[i].CMD_PARA	= strTemp1;
				m_PP_NewPlan.PP_CMD_LIST[i].CONFIRM		= 0;
				m_PP_NewPlan.PP_CMD_LIST[i].ack        = -1;
			}

			CWinThread *tModifyPPThread;

			m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();

			tModifyPPThread = AfxBeginThread(m_PPOIInterface.m_ModifyPrdPlan, this);
			if (tModifyPPThread == NULL) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failed to create thread to save modified plan.");
				ErrMsgDlg.DoModal();
				return;
			}
			DWORD rt = WaitForSingleObject(tModifyPPThread->m_hThread, PP_TIMEOUT_INTERVAL);
			if (rt == WAIT_TIMEOUT) {
				ErrMsgDlg.nType = ERROR_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Time out in saving modified plan.");
				ErrMsgDlg.DoModal();
			}

			if (m_iThreadRetVal == 1) {
				int nNewPos = pList->GetFirstSelectedItem(-1);
				pList->DeleteItem(nNewPos, FALSE, NULL);

				strExternalID.Format("%d", m_lExternalID);

				pList->InsertItem(nNewPos, m_PPID, m_PPDescription, m_FireModeDisplay[iFireMode],
						m_ActivationDisplay[iActivation], m_InhibitionDisplay[iInhibition],strExternalID);

				pList->SelectItem(nNewPos, FALSE);
				pList->EnsureVisible(nNewPos, TRUE);

				ErrMsgDlg.nType = SUCCESS_DIALOG;
				ErrMsgDlg.m_sTitle.Format("Success");
				ErrMsgDlg.m_sMsg.Format("Modified Plan %s saved successfully!", m_PPID);
				ErrMsgDlg.DoModal();
			}
			else {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Error in saving Modified Plan %s! Please try again.", m_PPID);
				ErrMsgDlg.DoModal();
				return;
			}
			m_bCommandModified = FALSE;
		}
		Sleep(500);
	}
	// ----------- Save a Duplicated Plan ---------------------------------- //
	if (m_bDuplicateInProgress) {
		if (m_bCommandModified) {
			m_PP_NewPlan.PP_HEADER.PP_ID		= atol(m_PPID);
			m_PP_NewPlan.PP_HEADER.PP			= m_PPDescription;
			m_PP_NewPlan.PP_HEADER.PP_TYPE		= iPPType;
			m_PP_NewPlan.PP_HEADER.EXTERNAL_ID	= m_lExternalID;
			m_PP_NewPlan.PP_HEADER.INHIBITION	= iInhibition;
			m_PP_NewPlan.PP_HEADER.FIRE_MODE	= iFireMode;
			m_PP_NewPlan.PP_HEADER.DEACTIVATION	= iActivation;
			m_PP_NewPlan.PP_HEADER.ZONE_ID		= zoneID; /*ver 6.36*/

			CString	strTemp1;
			::CORBA::ULong i;
			m_PP_NewPlan.PP_CMD_LIST.length(pCmdList->GetItemCount());
			for (i=0; i<pCmdList->GetItemCount(); i++) {
				strTemp1 = pCmdList->GetItemText(i, 0);
				m_PP_NewPlan.PP_CMD_LIST[i].CMD_ID		= i+1;
				strTemp1 = pCmdList->GetItemText(i, 1);
				m_PP_NewPlan.PP_CMD_LIST[i].SYS_ID		= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 2);
				m_PP_NewPlan.PP_CMD_LIST[i].CTRL_TYPE	= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 3);
				m_PP_NewPlan.PP_CMD_LIST[i].EQT_SITE_ID	= strTemp1;
				strTemp1 = pCmdList->GetItemText(i, 4);
				m_PP_NewPlan.PP_CMD_LIST[i].CMD_PARA	= strTemp1;
				m_PP_NewPlan.PP_CMD_LIST[i].CONFIRM		= 0;
				m_PP_NewPlan.PP_CMD_LIST[i].ack        = -1;
			}

			CWinThread *tAddPPThread;
			m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();

			tAddPPThread = AfxBeginThread(m_PPOIInterface.m_AddPrdPlan, this);
			if (tAddPPThread == NULL) {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failed to create thread to save new plan.");
				ErrMsgDlg.DoModal();
				return;
			}
			DWORD rt = WaitForSingleObject(tAddPPThread->m_hThread, PP_TIMEOUT_INTERVAL);
			if (rt == WAIT_TIMEOUT) {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Time out in saving new plan.");
				ErrMsgDlg.DoModal();
			}
			if (m_iThreadRetVal == 1) {
				m_PPID.Format("%d", m_lThreadRetPPID);

				strExternalID.Format("%d", m_lThreadRetExternalID);

				pList->InsertItem(0, m_PPID, m_PPDescription, m_FireModeDisplay[iFireMode],
						m_ActivationDisplay[iActivation], m_InhibitionDisplay[iInhibition],strExternalID);

				UpdateData(FALSE);
				pList->SetFocus();
				pList->UnSelectAllItems();
				pList->SelectItem(0, FALSE);
				pList->EnsureVisible(0, TRUE);

				ErrMsgDlg.nType = 3;
				ErrMsgDlg.m_sTitle.Format("Success");
				ErrMsgDlg.m_sMsg.Format("New Plan %d saved successfully!", m_lThreadRetPPID);
				ErrMsgDlg.DoModal();
			}
			else {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Error in saving New Predefined Plan! Please try again.");
				ErrMsgDlg.DoModal();
				return;
			}
			m_bCommandModified = FALSE;
		}
		Sleep(500);
	}
	// ----------- Save a Modified Schedule -------------------------------- //
	if (m_bScheduleModified) {
		int		i, j;
		BOOL	bItemInNewSchList;
		CTime	tm_CurrentTime;
		::itransport::SchedulePrdPlanStruct	PP_NewSch;
		CArray<int, int> ToAddSchList;
		CArray<int, int> ToDeleteSchList;
		CArray<int, int> ToModifySchList;

		long	lSch_ID = 0;

		ToAddSchList.RemoveAll();
		ToModifySchList.RemoveAll();
		ToDeleteSchList.RemoveAll();
		// Extract the Position of the Schedule in Add, Modify and Delete List
		for (i=0; i<m_PPSchOriginal.GetSize(); i++) {
			bItemInNewSchList = FALSE;
			for (j=0; j<m_PPSchLocalBuffer.GetSize(); j++) {
				if (m_PPSchLocalBuffer[j].Sch_ID == m_PPSchOriginal[i].Sch_ID) {
					bItemInNewSchList = TRUE;
					if (m_PPSchLocalBuffer[j].bModified)
						ToModifySchList.Add(j);
				}
			}
			if (!bItemInNewSchList)
				ToDeleteSchList.Add(i);
		}
		for (j=0; j<m_PPSchLocalBuffer.GetSize(); j++)
			if (m_PPSchLocalBuffer[j].Sch_ID == 0)
				ToAddSchList.Add(j);

		// Save a new Schedule
		for (i=0; i<ToAddSchList.GetSize(); i++) {
			PP_NewSch.SCHEDULE_ID	= m_PPSchLocalBuffer[ToAddSchList[i]].Sch_ID;
			PP_NewSch.PP_ID			= m_PPSchLocalBuffer[ToAddSchList[i]].PP_ID;
			PP_NewSch.SCHEDULE_DATE	= m_PPSchLocalBuffer[ToAddSchList[i]].Sch_Date;
			PP_NewSch.SCHEDULE_DATE	= PP_NewSch.SCHEDULE_DATE*1000;
			PP_NewSch.FREQUENCY_TYPE= m_PPSchLocalBuffer[ToAddSchList[i]].Frequency_type;
			PP_NewSch.FREQUENCY		= m_PPSchLocalBuffer[ToAddSchList[i]].Frequency;
			if (m_PPOIInterface.m_AddSchedulePrdPlan(PP_NewSch, lSch_ID) == 0) {
				ErrMsgDlg.nType = 3;
				ErrMsgDlg.m_sTitle.Format("Success");
				ErrMsgDlg.m_sMsg.Format("New Schedule %d saved successfully!", lSch_ID);
				ErrMsgDlg.DoModal();
			}
			else {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failure to save new Schedule!\nPlease try again.");
				ErrMsgDlg.DoModal();
			}
			Sleep(1000);
		}
		// Save a modified Schedule
		for (i=0; i<ToModifySchList.GetSize(); i++) {
			PP_NewSch.SCHEDULE_ID	= m_PPSchLocalBuffer[ToModifySchList[i]].Sch_ID;
			PP_NewSch.PP_ID			= m_PPSchLocalBuffer[ToModifySchList[i]].PP_ID;
			PP_NewSch.SCHEDULE_DATE	= m_PPSchLocalBuffer[ToModifySchList[i]].Sch_Date;
			PP_NewSch.SCHEDULE_DATE	= PP_NewSch.SCHEDULE_DATE*1000;
			PP_NewSch.FREQUENCY_TYPE= m_PPSchLocalBuffer[ToModifySchList[i]].Frequency_type;
			PP_NewSch.FREQUENCY		= m_PPSchLocalBuffer[ToModifySchList[i]].Frequency;
			if (m_PPOIInterface.m_ModifySchedulePrdPlan(PP_NewSch) == 0) {
				ErrMsgDlg.nType = 3;
				ErrMsgDlg.m_sTitle.Format("Success");
				ErrMsgDlg.m_sMsg.Format("Modified Schedule %d saved successfully!", PP_NewSch.SCHEDULE_ID);
				ErrMsgDlg.DoModal();
			}
			else {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failure to save modified Schedule %d!\nPlease try again", PP_NewSch.SCHEDULE_ID);
				ErrMsgDlg.DoModal();
			}
			Sleep(1000);
		}
		// Delete unwanted Schedule
		for (i=0; i<ToDeleteSchList.GetSize(); i++) {
			lSch_ID = m_PPSchOriginal[ToDeleteSchList[i]].Sch_ID;
			if (m_PPOIInterface.m_DeleteSchedulePrdPlan(lSch_ID) != 0) {
				ErrMsgDlg.nType = 1;
				ErrMsgDlg.m_sTitle.Format("Error");
				ErrMsgDlg.m_sMsg.Format("Failure to remove Schedule %d from Schedule List!\nPlease try again", lSch_ID);
				ErrMsgDlg.DoModal();
			}
			Sleep(1000);
		}
		m_PPSchOriginal.RemoveAll();
		m_PPSchLocalBuffer.RemoveAll();
		m_bScheduleModified = FALSE;
	}

	if (m_bCreateInProgress)	OnPPCreatePlan();
	if (m_bModifyInProgress)	OnPPModifyPlan();
	if (m_bDuplicateInProgress)	OnPPDuplicatePlan();
}

void CActionPlanView::OnPPCloseWindow()
{
	bool bOrderChanged(false);

	bOrderChanged = m_PlanDetailDlg.IsOrderChanged();

	if (bOrderChanged == true)
	{
		//	m_bModifyInProgress = TRUE;
	}

	if (m_bCreateInProgress || m_bModifyInProgress || m_bDuplicateInProgress) {
		IWErrorMsgDlg	QnsMsgDlg;
		QnsMsgDlg.nType = 2;
		QnsMsgDlg.m_sTitle.Format("Prompt Save");
		QnsMsgDlg.m_sMsg.Format("You have an unsaved plan!\nPress YES to return and continue.\nPress NO to discard and quit.");
		QnsMsgDlg.DoModal();
		if (QnsMsgDlg.m_iReturn == IDYES)
			return;
	}

	if (m_bScheduleModified) {
		IWErrorMsgDlg	QnsMsgDlg;
		QnsMsgDlg.nType = 2;
		QnsMsgDlg.m_sTitle.Format("Prompt Save");
		QnsMsgDlg.m_sMsg.Format("You have an unsaved schedule!\nPress YES to return and continue.\nPress NO to discard and quit.");
		QnsMsgDlg.DoModal();
		if (QnsMsgDlg.m_iReturn == IDYES)
			return;
	}
	// --------------------------------------------------------------------- //
	// Added by Chen Yinghe 20/05 - To solve slow closing problem
	m_PPCmdLocalBuffer.RemoveAll();
	m_EMASCmdBuffer.RemoveAll();
	m_PPSchOriginal.RemoveAll();
	m_PPSchLocalBuffer.RemoveAll();
	m_ActivePPList.RemoveAll();
	m_ReleasePPList.RemoveAll();

	CReportCtrl *pList = &m_ActionPlanList;
	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();
	pList->SetRedraw(TRUE);
	// --------------------------------------------------------------------- //

	CMDIFrameWnd *pFrame = (CMDIFrameWnd*)(pApp->m_pMainWnd);
	CMDIChildWnd *pChild = (CMDIChildWnd*) pFrame->GetActiveFrame();
	pChild->DestroyWindow();
}

// ------------------------------------------------------------------------- //
//       Functions for List Box and Tab Selection
// ------------------------------------------------------------------------- //
void CActionPlanView::OnItemchangedActionPlanList(NMHDR* pNMHDR, LRESULT* pResult)
{
	*pResult = 0;
	CReportCtrl *pList = &m_ActionPlanList;
	int	nItem = pList->GetFirstSelectedItem(-1);
	if (!m_bCreateInProgress && !m_bModifyInProgress && !m_bDuplicateInProgress) {
		if ((nItem > -1) && (nItem != m_iLastPPSel)) {
			UpdatePPView();
		}
	}
}

void CActionPlanView::OnClickActionPlanList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_ActionPlanList;
	int	nItem = pList->GetFirstSelectedItem(-1);
	if (m_bCreateInProgress || m_bModifyInProgress || m_bDuplicateInProgress) {		
		if ((nItem > -1) && (nItem != m_iLastPPSel)) {
			UpdatePPView();
		}
	}
	if (nItem == m_iLastPPSel) {
		if (m_PPDescription.Compare("") == 0)
			UpdatePPView();
		else
			return;
	}
	*pResult = 0;
}

void CActionPlanView::OnDblClickDetailList()
{
	if (m_EditCommand.IsWindowEnabled())
		OnPPEditCommand();
}

void CActionPlanView::OnClickTabCtl(NMHDR* pNMHDR, LRESULT* pResult)
{
	*pResult = 0;

	CReportCtrl *pList = &m_ActionPlanList;
	nSelected = pList->GetFirstSelectedItem(-1);

	if (m_bCreateInProgress) {
		m_CreatePlan.EnableWindow(TRUE);
		m_ModifyPlan.EnableWindow(FALSE);
		m_DuplicatePlan.EnableWindow(FALSE);
		m_DeletePlan.EnableWindow(FALSE);
		if (m_TabCtl.GetCurSel() == 0)
			EnableCommandControl();
		else if (m_TabCtl.GetCurSel() == 1)
			DisableCommandControl();
		return;
	}

	if (nSelected != -1) {
		m_CreatePlan.EnableWindow(TRUE);
		m_ModifyPlan.EnableWindow(TRUE);
		m_DuplicatePlan.EnableWindow(TRUE);
		m_DeletePlan.EnableWindow(TRUE);
		if (m_bModifyInProgress) {
			m_CreatePlan.EnableWindow(FALSE);
			m_ModifyPlan.EnableWindow(TRUE);
			m_DuplicatePlan.EnableWindow(FALSE);
			m_DeletePlan.EnableWindow(FALSE);
			EnableCommandControl();
		}
		if (m_bDuplicateInProgress) {
			m_CreatePlan.EnableWindow(FALSE);
			m_ModifyPlan.EnableWindow(FALSE);
			m_DuplicatePlan.EnableWindow(TRUE);
			m_DeletePlan.EnableWindow(FALSE);
			if (m_TabCtl.GetCurSel() == 0)
				EnableCommandControl();
			else if (m_TabCtl.GetCurSel() == 1)
				DisableCommandControl();
		}
	}
	else {
		DisableCommandControl();
	}
}

void CActionPlanView::LoadCmdListInfo()
{
	long	lCurrPPID;
	CString	strTemp;

	CReportCtrl *pList = &m_ActionPlanList;
	nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;

	m_ImplementStatus.SetWindowText("");

	lCurrPPID = atol(pList->GetItemText(nSelected, 0));
	if (m_PPOIInterface.m_GetPrdPlan(lCurrPPID) == 0) {
		// Set Display of PP Header
		m_PPID.Format("%d", m_PPOIInterface.PPHeaderTempHolder.PP_ID);
		m_lExternalID = m_PPOIInterface.PPHeaderTempHolder.External_ID;
		m_PPDescription = m_PPOIInterface.PPHeaderTempHolder.PPDescription;
		m_PPType.SetCurSel(m_PPOIInterface.PPHeaderTempHolder.PP_Type);

		/*ver 6.36*/
		short zoneID = m_PPOIInterface.PPHeaderTempHolder.Zone_ID;
		short iZone = zoneID;
		if(zoneID < 0)
			iZone = 0;
		if (zoneID == TUNNEL_ZONE)
			iZone = 10;
		m_PPZone.SetCurSel(iZone);

		if (m_PPOIInterface.PPHeaderTempHolder.Firemode == 0)
			CheckRadioButton(IDC_PP_FIREMODE_YES, IDC_PP_FIREMODE_NO, IDC_PP_FIREMODE_NO);
		else if (m_PPOIInterface.PPHeaderTempHolder.Firemode == 1)
			CheckRadioButton(IDC_PP_FIREMODE_YES, IDC_PP_FIREMODE_NO, IDC_PP_FIREMODE_YES);
		if (m_PPOIInterface.PPHeaderTempHolder.InhibitFlag == 0) {
			CheckRadioButton(IDC_PP_INHIBITION_YES, IDC_PP_INHIBITION_NO,
					IDC_PP_INHIBITION_NO);
			m_ImplementPlan.EnableWindow(TRUE);
			m_ReleasePlan.EnableWindow(TRUE);
		}
		else if (m_PPOIInterface.PPHeaderTempHolder.InhibitFlag == 1) {
			CheckRadioButton(IDC_PP_INHIBITION_YES, IDC_PP_INHIBITION_NO,
					IDC_PP_INHIBITION_YES);
			m_ImplementPlan.EnableWindow(FALSE);
			m_ReleasePlan.EnableWindow(FALSE);
		}
		if (m_PPOIInterface.PPHeaderTempHolder.ActivateFlag == 1)
			CheckRadioButton(IDC_PP_ACTIVATION_YES, IDC_PP_ACTIVATION_NO,
					IDC_PP_ACTIVATION_NO);
		else if (m_PPOIInterface.PPHeaderTempHolder.ActivateFlag == 0)
			CheckRadioButton(IDC_PP_ACTIVATION_YES, IDC_PP_ACTIVATION_NO,
					IDC_PP_ACTIVATION_YES);

		// Set Display of PP Command List
		CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
		pCmdList->SetRedraw(FALSE);
		pCmdList->DeleteAllItems();
		m_PPCmdLocalBuffer.RemoveAll();
		for (int i=0; i<m_PPOIInterface.PPCmdBuffer.GetSize(); i++) {
			m_PPCmdLocalBuffer.Add(m_PPOIInterface.PPCmdBuffer[i]);
			strTemp.Format("%d", m_PPCmdLocalBuffer[i].Cmd_ID);
			pCmdList->InsertItem(i, strTemp, m_PPCmdLocalBuffer[i].Sys_ID,
					m_PPCmdLocalBuffer[i].Ctrl_Type,
					m_PPCmdLocalBuffer[i].Eqt_SiteID,
					m_PPCmdLocalBuffer[i].Cmd_String,
					GetReplyCodeDesc(TranslateToDisplayCode(m_PPCmdLocalBuffer[i].ack)));
		}
		UpdateData(FALSE);
		pCmdList->SetRedraw(TRUE);
	}
	else {
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("Failure to retrieve PP information!");
		ErrMsgDlg.DoModal();
		ResetPPHeaderField();
		ResetPPCmdList();
	}
}

void CActionPlanView::LoadSchListInfo()
{
	long	lCurrPPID;

	CReportCtrl *pList = &m_ActionPlanList;
	IWErrorMsgDlg	ErrMsgDlg;
	CReportCtrl *pSchList = &(m_PlanScheduleDlg.m_PlanSchedule);

	nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;
	// if no valid PP header is displayed
	if (m_PPID.Compare("") == 0)
		return;

	m_ImplementStatus.SetWindowText("");

	lCurrPPID = atol(pList->GetItemText(nSelected, 0));
	if (m_PPOIInterface.m_GetSchPrdPlan(lCurrPPID) == 0) {
		// Set Display of PP Schedule List
		int			iFreqSelected;
		CString		strTemp1, strTemp2, strTemp3, strTemp4;
		CTime		myTime;

		pSchList->SetRedraw(FALSE);
		pSchList->DeleteAllItems();
		m_PPSchOriginal.RemoveAll();
		m_PPSchLocalBuffer.RemoveAll();
		for (int i=0; i<m_PPOIInterface.PPSchBuffer.GetSize(); i++) {
			m_PPSchOriginal.Add(m_PPOIInterface.PPSchBuffer[i]);
			m_PPSchLocalBuffer.Add(m_PPOIInterface.PPSchBuffer[i]);

			strTemp1.Format("%d", m_PPOIInterface.PPSchBuffer[i].Sch_ID);
			myTime = m_PPOIInterface.PPSchBuffer[i].Sch_Date;
			strTemp2.Format("%s", CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
			strTemp3.Format("%d", m_PPOIInterface.PPSchBuffer[i].Frequency);
			iFreqSelected = m_PPOIInterface.PPSchBuffer[i].Frequency_type;
			if (iFreqSelected == 9)
				iFreqSelected = 3;		// Match the Frequency Type 9 to Type 3 "Once"
			strTemp4.Format("%s", m_SchFreqTypeDisplay[iFreqSelected]);

			pSchList->InsertItem(i, strTemp1, strTemp2, strTemp3, strTemp4);
		}
	}
	else {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("Failure to retrieve Schedule List!");
		ErrMsgDlg.DoModal();
		ResetPPHeaderField();
		ResetPPSchList();
	}

	UpdateData(FALSE);
	pSchList->SetRedraw(TRUE);
}

void CActionPlanView::RefreshCmdListInfo()
{
	int		i;
	CString	strTemp;

	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
	pCmdList->SetRedraw(FALSE);
	pCmdList->DeleteAllItems();
	for (i=0; i<m_PPCmdLocalBuffer.GetSize(); i++) {
		strTemp.Format("%d", m_PPCmdLocalBuffer[i].Cmd_ID);
		pCmdList->InsertItem(i, strTemp, m_PPCmdLocalBuffer[i].Sys_ID,
				m_PPCmdLocalBuffer[i].Ctrl_Type,
				m_PPCmdLocalBuffer[i].Eqt_SiteID, m_PPCmdLocalBuffer[i].Cmd_String, "");
	}

	pCmdList->SetRedraw(TRUE);
}

void CActionPlanView::RefreshSchListInfo()
{
	int		i;

	int			iFreqSelected;
	CString		strTemp1, strTemp2, strTemp3, strTemp4;
	CTime		myTime;

	CReportCtrl *pSchList = &(m_PlanScheduleDlg.m_PlanSchedule);
	pSchList->SetRedraw(FALSE);
	pSchList->DeleteAllItems();
	for (i=0; i<m_PPSchLocalBuffer.GetSize(); i++) {
		strTemp1.Format("%d", m_PPSchLocalBuffer[i].Sch_ID);
		myTime = m_PPSchLocalBuffer[i].Sch_Date;
		strTemp2.Format("%s", CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		strTemp3.Format("%d", m_PPSchLocalBuffer[i].Frequency);
		iFreqSelected = m_PPSchLocalBuffer[i].Frequency_type;
		if (iFreqSelected == 9)
			iFreqSelected = 3;		// Match the Frequency Type 9 to Type 3 "Once"
		strTemp4.Format("%s", m_SchFreqTypeDisplay[iFreqSelected]);

		pSchList->InsertItem(i, strTemp1, strTemp2, strTemp3, strTemp4);
	}

	pSchList->SetRedraw(TRUE);
	//	UpdateData(FALSE);
}

// ------------------------------------------------------------------------- //
//       Functions for Command List & Schedule List Selection
// ------------------------------------------------------------------------- //
void CActionPlanView::OnPPAddCommand()
{
	int		i, iCmdSelected;
	CString	szCmdSelected;
	CString	strCmdID;

	CReportCtrl *pList = &m_ActionPlanList;
	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
	CReportCtrl *pSchList = &(m_PlanScheduleDlg.m_PlanSchedule);

	nSelected = pList->GetFirstSelectedItem(-1);
	// Do not do anything if it is not in Create Mode and selected an invalid item
	if (!m_bCreateInProgress)
		if (nSelected == -1)
			return;

	iCmdSelected = pCmdList->GetFirstSelectedItem(-1);
	if (iCmdSelected == -1)
		iCmdSelected = pCmdList->GetItemCount();
	szCmdSelected.Format("%d", iCmdSelected);

	// ----------- Command List Selection ---------------------------------- //
	if (m_TabCtl.GetCurSel() == 0) {
		CActionPlanDelayDlg	delayDlg;
		CJunctionCtrlDlg	junctionCtrlDlg;

		// Load Command List into the Global holder
		pApp->m_PPCmdDetail.RemoveAll();
		for (i=0; i<m_PPCmdLocalBuffer.GetSize(); i++)
			pApp->m_PPCmdDetail.Add(m_PPCmdLocalBuffer[i]);

		int curSel = m_CommandItem.GetCurSel();
		switch (curSel) {
			// Select DELAY
			case PPCMD_DELAY:
				delayDlg.DoAction("PPAddEdit", szCmdSelected);
				if (delayDlg.DoModal() == IDOK) { //new delay command is added to global holder
					m_bCommandModified = TRUE;
					pCmdList->DeleteAllItems();
					m_PPCmdLocalBuffer.RemoveAll();
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
						strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
						pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
								pApp->m_PPCmdDetail[i].Ctrl_Type, pApp->m_PPCmdDetail[i].Eqt_SiteID,
								pApp->m_PPCmdDetail[i].Cmd_String, "");
					}
				}
				break;
				// Select EMAS CONTROL
			case PPCMD_EMAS:
				if (!IsValidControlType(PP_EMAS))
					return;
				if (pFrame->OnAddEquipmentControl(this, "EMAS") == true) {
					m_bCommandModified = TRUE;
					// The following procedure is to add the EMAS Control command
					// into the correct location of the Global holder
					// This is only done for EMAS Control. For Delay and GLIDE Control,
					// this procedure is performed in individual equipment dialog functions
					int iOriginalSize, iNewSize;

					// Load in New Command Details from CEquipCtrlSubDlg
					int iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
					for (i=0; i<iNewCmdSize; i++) {
						DecodeEMASCommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID,
								CEquipCtrlSubDlg::ppCmdList[i].sCmd);
						for (int j=0; j<m_EMASCmdBuffer.GetSize(); j++) {
							PPCmdTemp.Cmd_ID	= 0;
							PPCmdTemp.Sys_ID.Format("EM");
							PPCmdTemp.Ctrl_Type.Format(m_EMASCmdBuffer[j].szCtrlType);
							PPCmdTemp.Eqt_SiteID.Format(m_EMASCmdBuffer[j].szEqptID);
							PPCmdTemp.Cmd_String = m_EMASCmdBuffer[j].szCtrlCmd;
							PPCmdTemp.Confirm = 0;
							PPNewCmdString.Add(PPCmdTemp);
						}
					}
					m_EMASCmdBuffer.RemoveAll();
					CEquipCtrlSubDlg::ppCmdList.RemoveAll();
					iNewSize = PPNewCmdString.GetSize(); //= i*j ?

					// Load in Command Details from Global
					iOriginalSize	= pApp->m_PPCmdDetail.GetSize();
					for (i=0; i<iOriginalSize; i++)
						PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);

					// Insert old commands till the selected command position
					pApp->m_PPCmdDetail.RemoveAll();
					for (i=0; i<iCmdSelected; i++)
						pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);
					// Insert new commands at the selected command position in the list
					for (i=0; i<iNewSize; i++)
						pApp->m_PPCmdDetail.Add(PPNewCmdString[i]);
					// Insert the rest
					for (i=iCmdSelected; i<iOriginalSize; i++)
						pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);

					// Re-number the Command ID
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
						pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

					// Clean up the local buffer
					PPExchangeBuffer.RemoveAll();
					PPNewCmdString.RemoveAll();

					// Display the new Command List
					// Data retrieved from global holder
					pCmdList->DeleteAllItems();
					m_PPCmdLocalBuffer.RemoveAll();

					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
						strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
						pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
								pApp->m_PPCmdDetail[i].Ctrl_Type,
								pApp->m_PPCmdDetail[i].Eqt_SiteID,
								pApp->m_PPCmdDetail[i].Cmd_String,"");
					}
				}
				break;
				// Select GLIDE CONTROL
			case PPCMD_GLIDE:
				if (!IsValidControlType(PP_GLIDE))
					return;
				junctionCtrlDlg.DoAction("PPAddEdit", szCmdSelected);
				if (junctionCtrlDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;
					pCmdList->DeleteAllItems();
					m_PPCmdLocalBuffer.RemoveAll();
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
						strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
						pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
								pApp->m_PPCmdDetail[i].Ctrl_Type, pApp->m_PPCmdDetail[i].Eqt_SiteID,
								pApp->m_PPCmdDetail[i].Cmd_String, "");
					}
				}
				break;

				// Select FCT CONTROL
			case PPCMD_FCT:
				if (!IsValidControlType(PP_FCT))
					return;
				if (pFrame->OnAddEquipmentControl(this, "ST") == true) {
					m_bCommandModified = TRUE;
					int iOriginalSize, iNewCmdSize, iNewSize;

					// Load in New Command Details from CEquipCtrlSubDlg
					iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
					for (i=0; i<iNewCmdSize; i++) {
						DecodeSTCommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID, CEquipCtrlSubDlg::ppCmdList[i].sCmd);
						for (int j=0; j<m_EMASCmdBuffer.GetSize(); j++) {
							PPCmdTemp.Cmd_ID	= 0;
							PPCmdTemp.Sys_ID.Format("ST");
							PPCmdTemp.Ctrl_Type.Format(m_EMASCmdBuffer[j].szCtrlType);
							PPCmdTemp.Eqt_SiteID.Format(m_EMASCmdBuffer[j].szEqptID);
							//	PPCmdTemp.Cmd_String.Format(m_EMASCmdBuffer[j].szCtrlCmd);
							PPCmdTemp.Cmd_String = m_EMASCmdBuffer[j].szCtrlCmd;
							PPCmdTemp.Confirm = 0;
							PPNewCmdString.Add(PPCmdTemp);
						}
					}
					m_EMASCmdBuffer.RemoveAll();
					CEquipCtrlSubDlg::ppCmdList.RemoveAll();
					iNewSize = PPNewCmdString.GetSize();

					// Load in Command Details from Global
					iOriginalSize	= pApp->m_PPCmdDetail.GetSize();
					for (i=0; i<iOriginalSize; i++)
						PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);
					// Load New Details into Global buffer
					pApp->m_PPCmdDetail.RemoveAll();
					for (i=0; i<iCmdSelected; i++)
						pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);
					for (i=0; i<iNewSize; i++)
						pApp->m_PPCmdDetail.Add(PPNewCmdString[i]);
					for (i=iCmdSelected; i<iOriginalSize; i++)
						pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);

					// Re-number the Command ID
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
						pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

					// Clean up the local buffer
					PPExchangeBuffer.RemoveAll();
					PPNewCmdString.RemoveAll();

					// Display the new Command List
					pCmdList->DeleteAllItems();
					m_PPCmdLocalBuffer.RemoveAll();

					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
						strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
						pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
								pApp->m_PPCmdDetail[i].Ctrl_Type, pApp->m_PPCmdDetail[i].Eqt_SiteID,
								pApp->m_PPCmdDetail[i].Cmd_String,"");
					}
				}
				break;
			case PPCMD_EA:
				if (!IsValidControlType(PP_EA))
					return;
				if (pFrame->OnAddEquipmentControl(this, "EA") == true) {
					m_bCommandModified = TRUE;
					LoadNewCommandList(PPCMD_EA);
					InsertNewCommands(iCmdSelected, false);
					UpdateCommandList();
				}
				break;
			case PPCMD_PGS:
				if (!IsValidControlType(PP_EA))
					return;
				if (pFrame->OnAddEquipmentControl(this, "PGS") == true) {
					m_bCommandModified = TRUE;
					LoadNewCommandList(PPCMD_PGS);
					InsertNewCommands(iCmdSelected, false);
					UpdateCommandList();
				}
				break;
		}
	}
	// ----------- Schedule List Selection --------------------------------- //
	if (m_TabCtl.GetCurSel() == 1) {
		if (m_PPID.Compare("") == 0) {
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Please select a Predefined Plan!");
			ErrMsgDlg.DoModal();
		}
		else {
			CActionPlanScheduleDetailDlg	ScheduleDetailDlg;

			CTime				tm_CurrentTime, myTime;
			CString				strInput, strTemp1, strTemp2, strTemp3, strTemp4;
			PPScheduleStruct	PPSchTempBuffer;
			long	lCurrPPID = atol(pList->GetItemText(nSelected, 0));

			strInput.Format("%d|%d|%d|", 0, 1, tm_CurrentTime.GetCurrentTime().GetTime());
			ScheduleDetailDlg.DoAction("PPAddEdit", strInput);
			ScheduleDetailDlg.m_strDesc = pList->GetItemText(nSelected, 1);
			if (ScheduleDetailDlg.DoModal()== IDOK) {
				m_bScheduleModified = TRUE;
				// Add details to the local buffer
				PPSchTempBuffer.Sch_ID			= 0;
				PPSchTempBuffer.PP_ID			= lCurrPPID;
				PPSchTempBuffer.Sch_Date		= ScheduleDetailDlg.m_tmStartTime;
				PPSchTempBuffer.Frequency_type	= ScheduleDetailDlg.m_iTypeSelect;
				PPSchTempBuffer.Frequency		= ScheduleDetailDlg.m_iFrequency;
				PPSchTempBuffer.bModified		= TRUE;
				m_PPSchLocalBuffer.Add(PPSchTempBuffer);
				// Set Display of the Schedule List
				pSchList->DeleteAllItems();
				for (i=0; i<m_PPSchLocalBuffer.GetSize(); i++) {
					strTemp1.Format("%d", m_PPSchLocalBuffer[i].Sch_ID);
					if (strTemp1.Compare("0") == 0)
						strTemp1.Format("");
					myTime = m_PPSchLocalBuffer[i].Sch_Date;
					strTemp2.Format("%s",
							CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
					strTemp3.Format("%d", m_PPSchLocalBuffer[i].Frequency);
					int iFreqSelected = m_PPSchLocalBuffer[i].Frequency_type;
					if (iFreqSelected == 9)
						iFreqSelected = 3;		// Match the Frequency Type 9 to Type 3 "Once"
					strTemp4.Format("%s", m_SchFreqTypeDisplay[iFreqSelected]);
					pSchList->InsertItem(i, strTemp1, strTemp2, strTemp3, strTemp4);
				}
			}
		}
	}
}

void CActionPlanView::OnPPDeleteCommand()
{
	CString		strCmdID;
	CReportCtrl *pList = &m_ActionPlanList;
	CReportCtrl *pSchList = &(m_PlanScheduleDlg.m_PlanSchedule);

	nSelected = pList->GetFirstSelectedItem(-1);

	// ----------- Command List Selection ---------------------------------- //
	if (m_TabCtl.GetCurSel() == 0) {
		DeletePPCommandFromList();
	}
	// ----------- Schedule List Selection --------------------------------- //
	if (m_TabCtl.GetCurSel() == 1) {
		// Do not do anything if selected an invalid item
		if (nSelected == -1)
			return;

		if (m_PPID.Compare("") == 0) {
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Please select a Predefined Plan!");
			ErrMsgDlg.DoModal();
			return;
		}

		int		nSchSelected, iFreqSelected, iDeleteItemNum = 0;
		CTime	myTime;
		CString	strTemp1, strTemp2, strTemp3, strTemp4;
		CArray<PPScheduleStruct, PPScheduleStruct>	m_PPSchTempHolder;
		CArray<int, int>	iSelectedItemPos;

		int iTotalSelected = pSchList->GetSelectedItemCount();
		if (iTotalSelected > 0) {
			IWErrorMsgDlg	PromptDlg;
			PromptDlg.nType = 2;
			PromptDlg.m_sTitle.Format("Confirm Delete");
			PromptDlg.m_sMsg.Format("Do you want to delete the selected schedules?");
			PromptDlg.DoModal();
			if (PromptDlg.m_iReturn == IDNO)
				return;
		}

		POSITION pos = pSchList->GetFirstSelectedItemPosition();
		for (int j=0; j<iTotalSelected; j++)
			iSelectedItemPos.Add(pSchList->GetNextSelectedItem(pos));

		for (j=0; j<iTotalSelected; j++) {
			nSchSelected = iSelectedItemPos[j] - iDeleteItemNum;

			m_PPSchTempHolder.RemoveAll();
			for (int i=0; i<m_PPSchLocalBuffer.GetSize(); i++)
				m_PPSchTempHolder.Add(m_PPSchLocalBuffer[i]);

			m_PPSchLocalBuffer.RemoveAll();
			for (i=0; i<nSchSelected; i++)
				m_PPSchLocalBuffer.Add(m_PPSchTempHolder[i]);
			for (i=(nSchSelected+1); i<m_PPSchTempHolder.GetSize(); i++)
				m_PPSchLocalBuffer.Add(m_PPSchTempHolder[i]);
			m_PPSchTempHolder.RemoveAll();
			iDeleteItemNum++;
		}
		pSchList->DeleteAllItems();
		for (int i=0; i<m_PPSchLocalBuffer.GetSize(); i++) {
			strTemp1.Format("%d", m_PPSchLocalBuffer[i].Sch_ID);
			if (strTemp1.Compare("0") == 0)
				strTemp1.Format("");
			myTime = m_PPSchLocalBuffer[i].Sch_Date;
			strTemp2.Format("%s", CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
			strTemp3.Format("%d", m_PPSchLocalBuffer[i].Frequency);
			iFreqSelected = m_PPSchLocalBuffer[i].Frequency_type;
			if (iFreqSelected == 9)
				iFreqSelected = 3;		// Match the Frequency Type 9 to Type 3 "Once"
			strTemp4.Format("%s", m_SchFreqTypeDisplay[iFreqSelected]);
			pSchList->InsertItem(i, strTemp1, strTemp2, strTemp3, strTemp4);
		}
		iSelectedItemPos.RemoveAll();
		m_bScheduleModified = TRUE;
	}
}

void CActionPlanView::OnPPEditCommand()
{
	int		i(0), j, nItem(-1);
	BOOL	bAbleToEdit = FALSE;
	CString	strCmdID;
	CReportCtrl *pList = &m_ActionPlanList;

	// PP List Selection
	nSelected = pList->GetFirstSelectedItem(-1);
	// Determine whether to set view to PPEditView or ImplementView in Configuration Mode
	if (m_bCreateInProgress || m_bModifyInProgress || m_bDuplicateInProgress)
		bAbleToEdit = TRUE;
	
	// ----------- Command List Selection ---------------------------------- //
	if (m_TabCtl.GetCurSel() == 0) {
		CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
		nItem = pCmdList->GetFirstSelectedItem(-1);
		if (nItem < 0)
			return;

		// Load Command List into the Global holder
		pApp->m_PPCmdDetail.RemoveAll();
		for (i=0; i<m_PPCmdLocalBuffer.GetSize(); i++)
			pApp->m_PPCmdDetail.Add(m_PPCmdLocalBuffer[i]);

		CString	szCmdSelected;
		CString	szSelection;
		szCmdSelected.Format("%d", nItem);
		szSelection.Format(pCmdList->GetItemText(nItem, 1));
		szSelection.TrimLeft();
		szSelection.TrimRight();

		CString strCmdType = pCmdList->GetItemText(nItem, 2);
		log.TraceFormat("CActionPlanView::OnPPEditCommand", "CmdSelected:%s, Selection:%s, CmdType:%s", szCmdSelected, szSelection, strCmdType);
		// Selected DELAY
		if (szSelection.Compare("DL") == 0 || (szSelection.Compare("ST") == 0
					&& strCmdType.Compare("SET_DLY") == 0) ) {
			CActionPlanDelayDlg	delayDlg;
			if (m_iWorkMode == 0) {
				if (bAbleToEdit)	delayDlg.DoAction("PPViewEdit", szCmdSelected);
				else				delayDlg.DoAction("ImplementView", szCmdSelected);
				if (delayDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;
					pCmdList->DeleteAllItems();
					m_PPCmdLocalBuffer.RemoveAll();
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
						strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
						pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
								pApp->m_PPCmdDetail[i].Ctrl_Type,
								pApp->m_PPCmdDetail[i].Eqt_SiteID,
								pApp->m_PPCmdDetail[i].Cmd_String, "");
					}
				}
			}
			else if (m_iWorkMode == 1) {
				delayDlg.DoAction("ImplementView", szCmdSelected);
				delayDlg.DoModal();
			}
		}
		// Selected EMAS
		else if (szSelection.Compare("EM") == 0) {
			CEquipEditCtrlDlg	equipEditDlg;
			CEquipCtrlSubDlg	equipCtrlSubDlg;

			// modified by Yinghe 03/10/2003
			CString strEqType, strEq, strEqCmd, strEqCmdType, strCombined;
			strEqCmdType = pCmdList->GetItemText(nItem, 2);
			strEq		= pCmdList->GetItemText(nItem, 3);
			strEqCmd	= pCmdList->GetItemText(nItem, 4);
			strEqType	= strEq.Mid(2,3);
			strEqType.MakeUpper();

			for (i=0; i<(equipCtrlSubDlg.iTotalEquipmentCtl); i++) {
				if (strEqType.Compare(equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName) == 0) {
					equipEditDlg.sEqtType =  equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName;
					break;
				}
			}

			strCombined = equipEditDlg.sEqtType + "|" + strEq + "|" + strEqCmdType + "~" + strEqCmd;
			log.TraceFormat("CActionPlanView::OnPPEditCommand", "Command - [%s]", strCombined);
			if (m_iWorkMode == 0) {
				equipEditDlg.DoAction("PPViewEdit", strCombined);
				equipEditDlg.sEqtID = strEq;
				if (equipEditDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;

					int iNewCmdSize;

					// Load in New Command Details from CEquipCtrlSubDlg
					iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
					if (iNewCmdSize > 0) {
						for (i=0; i<iNewCmdSize; i++) {
							DecodeEMASCommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID,
									CEquipCtrlSubDlg::ppCmdList[i].sCmd);
							for (j=0; j<m_EMASCmdBuffer.GetSize(); j++) {
								PPCmdTemp.Cmd_ID	= 0;
								PPCmdTemp.Sys_ID.Format("EM");
								PPCmdTemp.Ctrl_Type.Format(m_EMASCmdBuffer[j].szCtrlType);
								PPCmdTemp.Eqt_SiteID.Format(m_EMASCmdBuffer[j].szEqptID);
								PPCmdTemp.Cmd_String.Format(m_EMASCmdBuffer[j].szCtrlCmd);
								PPCmdTemp.Confirm = 0;
								PPNewCmdString.Add(PPCmdTemp);
							}
						}
						m_EMASCmdBuffer.RemoveAll();
						CEquipCtrlSubDlg::ppCmdList.RemoveAll();
						int iNewSize = PPNewCmdString.GetSize();

						// Load in Command Details from Global
						int iOriginalSize	= pApp->m_PPCmdDetail.GetSize();
						for (i=0; i<iOriginalSize; i++)
							PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);
						// Load New Details into Global buffer
						pApp->m_PPCmdDetail.RemoveAll();
						for (i=0; i<nItem; i++)
							pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);
						for (i=0; i<iNewSize; i++)
							pApp->m_PPCmdDetail.Add(PPNewCmdString[i]);
						for (i=(nItem+1); i<iOriginalSize; i++)
							pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);

						// Re-number the Command ID
						for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
							pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

						// Clean up the local buffer
						PPExchangeBuffer.RemoveAll();
						PPNewCmdString.RemoveAll();

						// Display the new Command List
						pCmdList->DeleteAllItems();
						m_PPCmdLocalBuffer.RemoveAll();

						for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
							m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
							strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
							pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
									pApp->m_PPCmdDetail[i].Ctrl_Type,
									pApp->m_PPCmdDetail[i].Eqt_SiteID,
									pApp->m_PPCmdDetail[i].Cmd_String,"");
						}
					}
				}
			}
			else if (m_iWorkMode == 1) {
				equipEditDlg.DoAction("ImplementViewOnly", strCombined);
				equipEditDlg.sEqtID = strEq;
				equipEditDlg.DoModal();
			}
		}
		// Selected GLIDE
		else if (szSelection.Compare("GL") == 0) {
			CJunctionCtrlDlg	junctionCtrlDlg;
			if (m_iWorkMode == 0) {
				CString strSiteIDArray[20]; /*ver 6.31 -> Glide PP*/
				if (bAbleToEdit){
					/*ver 6.31 -> Glide PP*/
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						strSiteIDArray[i] = m_PPCmdLocalBuffer.GetAt(i).Eqt_SiteID;
					}

					junctionCtrlDlg.DoAction("PPViewEdit", szCmdSelected);
				}
				else{
					junctionCtrlDlg.DoAction("ImplementView", szCmdSelected);
				}

				if (junctionCtrlDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;
					pCmdList->DeleteAllItems();
					m_PPCmdLocalBuffer.RemoveAll();
					for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
						m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
						strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);

						/*ver 6.31 -> Glide PP*/
						pApp->m_PPCmdDetail[i].Eqt_SiteID = strSiteIDArray[i];

						pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
								pApp->m_PPCmdDetail[i].Ctrl_Type,
								pApp->m_PPCmdDetail[i].Eqt_SiteID,
								pApp->m_PPCmdDetail[i].Cmd_String, "");
					}//end for
				}//end if
			}//end if -> m_iWorkMode == 0

			else if (m_iWorkMode == 1) {
				junctionCtrlDlg.DoAction("ImplementView", szCmdSelected);
				junctionCtrlDlg.DoModal();
			}
		}

		// Selected FCT or WVT
		else if (szSelection.Compare("ST") == 0) {
			CEquipEditCtrlDlg	equipEditDlg;
			CEquipCtrlSubDlg	equipCtrlSubDlg;

			CString strEqType, strEq, strEqCmd, strEqCmdType, strCombined;
			strEqCmdType = pCmdList->GetItemText(nItem, 2);
			strEq		= pCmdList->GetItemText(nItem, 3);
			strEqCmd	= pCmdList->GetItemText(nItem, 4);

			int iIdx = strEq.Find("_",0);
			int tunnelFCT = strEq.Find("_00_",0);
			int tunnelWVT = strEq.Find("_01_",0);
			int tunnelSGT = strEq.Find("_02_",0);

			if (iIdx !=-1 && tunnelFCT != -1)		//Modified by WangDa for WVT version
				strEqType	= "FCT" + strEq.Left(iIdx);
			if (iIdx !=-1 && tunnelWVT != -1)	//Added by WangDa for WVT version //Modified by Zhenbiao for SGT version
				strEqType	= "WVT" + strEq.Left(iIdx);
			if (iIdx !=-1 && tunnelSGT != -1)	//Added by Zhenbiao for SGT version
				strEqType	= "SGT" + strEq.Left(iIdx);

			strEqType.MakeUpper();

			for (i=0; i<(equipCtrlSubDlg.iTotalEquipmentCtl); i++) {
				if (strEqType.Compare(equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName) == 0 && strEqType != "WVTERBG" && strEqType != "SGTERBG") {  //modified by Zhenbiao for SGT version
					equipEditDlg.sEqtType =  equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName ;
					break;
				}
			}

			strCombined = equipEditDlg.sEqtType + "|" + strEq + "|" +
				strEqCmdType + "~" + strEqCmd;

			if (m_iWorkMode == 0) {
				equipEditDlg.DoAction("PPViewEdit", strCombined);
				equipEditDlg.sEqtID = strEq;
				if (equipEditDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;

					int iOriginalSize, iNewCmdSize, iNewSize;

					// Load in New Command Details from CEquipCtrlSubDlg
					iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
					if (iNewCmdSize > 0) {
						for (i=0; i<iNewCmdSize; i++) {
							DecodeSTCommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID,
									CEquipCtrlSubDlg::ppCmdList[i].sCmd);
							for (j=0; j<m_EMASCmdBuffer.GetSize(); j++) {
								PPCmdTemp.Cmd_ID	= 0;
								PPCmdTemp.Sys_ID.Format("ST");
								PPCmdTemp.Ctrl_Type.Format(m_EMASCmdBuffer[j].szCtrlType);
								PPCmdTemp.Eqt_SiteID.Format(m_EMASCmdBuffer[j].szEqptID);
								//PPCmdTemp.Cmd_String.Format(m_EMASCmdBuffer[j].szCtrlCmd);
								PPCmdTemp.Cmd_String = m_EMASCmdBuffer[j].szCtrlCmd;
								PPCmdTemp.Confirm = 0;
								PPNewCmdString.Add(PPCmdTemp);
							}
						}
						m_EMASCmdBuffer.RemoveAll();
						CEquipCtrlSubDlg::ppCmdList.RemoveAll();
						iNewSize = PPNewCmdString.GetSize();

						// Load in Command Details from Global
						iOriginalSize	= pApp->m_PPCmdDetail.GetSize();
						for (i=0; i<iOriginalSize; i++)
							PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);
						// Load New Details into Global buffer
						pApp->m_PPCmdDetail.RemoveAll();
						for (i=0; i<nItem; i++)
							pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);
						for (i=0; i<iNewSize; i++)
							pApp->m_PPCmdDetail.Add(PPNewCmdString[i]);
						for (i=(nItem+1); i<iOriginalSize; i++)
							pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);

						// Re-number the Command ID
						for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
							pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

						// Clean up the local buffer
						PPExchangeBuffer.RemoveAll();
						PPNewCmdString.RemoveAll();

						// Display the new Command List
						pCmdList->DeleteAllItems();
						m_PPCmdLocalBuffer.RemoveAll();

						for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
							m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
							strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
							pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
									pApp->m_PPCmdDetail[i].Ctrl_Type,
									pApp->m_PPCmdDetail[i].Eqt_SiteID,
									pApp->m_PPCmdDetail[i].Cmd_String,"");
						}
					}
				}
			}
			else if (m_iWorkMode == 1) {
				equipEditDlg.DoAction("ImplementViewOnly", strCombined);
				equipEditDlg.sEqtID = strEq;
				equipEditDlg.DoModal();
			}
		} //End ST

		//EA
		else if (szSelection.Compare("EA") == 0) {
			CString strEqCmdType, strEq, strEqCmd, strEqType;
			pImpl->GetEACommand(nItem, strEqCmdType, strEq, strEqCmd, strEqType);

			CEquipEditCtrlDlg equipEditDlg;
			CEquipCtrlSubDlg equipCtrlSubDlg;
			for (i=0; i<(equipCtrlSubDlg.iTotalEquipmentCtl); i++) {
				if (strEqType.Compare(equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName) == 0) {
					equipEditDlg.sEqtType = equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName;
					break;
				}
			}

			CString strCombined = equipEditDlg.sEqtType + "|" + strEq + "|" +
				strEqCmdType + "~" + strEqCmd;
			log.TraceFormat("CActionPlanView::OnPPEditCommand", "Equipment:%s, WorkMode:%d", strCombined, m_iWorkMode);
			if (m_iWorkMode == 0) {
				equipEditDlg.DoAction("PPViewEdit", strCombined);
				equipEditDlg.sEqtID = strEq;
				if (equipEditDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;
					LoadNewCommandList(PPCMD_EA);
					InsertNewCommands(nItem, true);
					UpdateCommandList();
				}
			}
			else if (m_iWorkMode == 1) {
				equipEditDlg.DoAction("ImplementViewOnly", strCombined);
				equipEditDlg.sEqtID = strEq;
				equipEditDlg.DoModal();
			}
		} //End EA
		else if (szSelection.Compare("PG") == 0) {
			CString strEqCmdType, strEq, strEqCmd, strEqType;
			pImpl->GetPGSCommand(nItem, strEqCmdType, strEq, strEqCmd, strEqType);
			log.Trace("ActionPlanView::OnPPEditCommand()", "cmdType = " + strEqCmdType
					+ "; eq = " + strEq + "; eqCmd = " + strEqCmd + "; EqType = " + strEqType);

			CEquipEditCtrlDlg equipEditDlg;
			CEquipCtrlSubDlg equipCtrlSubDlg;
			for (i=0; i<(equipCtrlSubDlg.iTotalEquipmentCtl); i++) {
				if (strEqType.Compare(equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName) == 0) {
					equipEditDlg.sEqtType = equipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName;
					break;
				}
			}

			CString strCombined = equipEditDlg.sEqtType + "|" + strEq + "|" +
				strEqCmdType + "~" + strEqCmd;
			if (m_iWorkMode == 0) {
				equipEditDlg.DoAction("PPViewEdit", strCombined);
				equipEditDlg.sEqtID = strEq;
				if (equipEditDlg.DoModal() == IDOK) {
					m_bCommandModified = TRUE;
					LoadNewCommandList(PPCMD_PGS);
					InsertNewCommands(nItem, true);
					UpdateCommandList();
				}
			}
			else if (m_iWorkMode == 1) {
				equipEditDlg.DoAction("ImplementViewOnly", strCombined);
				equipEditDlg.sEqtID = strEq;
				equipEditDlg.DoModal();
			}
		} //End PGS
	}

	// ----------- Schedule List Selection --------------------------------- //
	if (m_TabCtl.GetCurSel() == 1) {
		// Do not do anything if selected an invalid item
		if (nSelected == -1)
			return;

		if (m_PPID.Compare("") == 0) {
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Please select a Predefined Plan!");
			ErrMsgDlg.DoModal();
			return;
		}

		CActionPlanScheduleDetailDlg ScheduleDetailDlg;
		CReportCtrl *pSchList = &(m_PlanScheduleDlg.m_PlanSchedule);
		int nSchSelected = pSchList->GetFirstSelectedItem(-1);
		if (nSchSelected < 0)
			return;

		int			iFreqSelected;
		long		lSch_ID, lCurrPPID;
		CTime		myTime;
		CString		strTemp, strTemp1, strTemp2, strTemp3, strTemp4;
		lSch_ID = m_PPSchLocalBuffer[nSchSelected].Sch_ID;
		lCurrPPID = m_PPSchLocalBuffer[nSchSelected].PP_ID;
		strTemp.Format("%d|%d|%d|", m_PPSchLocalBuffer[nSchSelected].Frequency_type,
				m_PPSchLocalBuffer[nSchSelected].Frequency,
				m_PPSchLocalBuffer[nSchSelected].Sch_Date);

		if (m_iWorkMode == 0)		ScheduleDetailDlg.DoAction("PPViewEdit", strTemp);
		else if (m_iWorkMode == 1)	ScheduleDetailDlg.DoAction("ImplementView", strTemp);
		ScheduleDetailDlg.m_strDesc.Format(pList->GetItemText(nSelected, 1));
		if (ScheduleDetailDlg.DoModal()== IDOK) {
			m_bScheduleModified = TRUE;
			// Add details to the local buffer
			m_PPSchLocalBuffer[nSchSelected].Sch_ID			= lSch_ID;
			m_PPSchLocalBuffer[nSchSelected].PP_ID			= lCurrPPID;
			m_PPSchLocalBuffer[nSchSelected].Sch_Date		=
				ScheduleDetailDlg.m_tmStartTime;
			m_PPSchLocalBuffer[nSchSelected].Frequency_type	=
				ScheduleDetailDlg.m_iTypeSelect;
			m_PPSchLocalBuffer[nSchSelected].Frequency		=
				ScheduleDetailDlg.m_iFrequency;
			m_PPSchLocalBuffer[nSchSelected].bModified		= TRUE;
			// Set Display of the Schedule List
			pSchList->DeleteAllItems();
			for (i=0; i<m_PPSchLocalBuffer.GetSize(); i++) {
				strTemp1.Format("%d", m_PPSchLocalBuffer[i].Sch_ID);
				if (strTemp1.Compare("0") == 0)
					strTemp1.Format("");
				myTime = m_PPSchLocalBuffer[i].Sch_Date;
				strTemp2.Format("%s", CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
				strTemp3.Format("%d", m_PPSchLocalBuffer[i].Frequency);
				iFreqSelected = m_PPSchLocalBuffer[i].Frequency_type;
				if (iFreqSelected == 9)
					iFreqSelected = 3;		// Match the Frequency Type 9 to Type 3 "Once"
				strTemp4.Format("%s", m_SchFreqTypeDisplay[iFreqSelected]);
				pSchList->InsertItem(i, strTemp1, strTemp2, strTemp3, strTemp4);
			}
		}
	}
}

void CActionPlanView::DecodeEMASCommand(CString EquipID, CString EMASCommand)
{
	CArray <CString, CString> szAllItem;
	PPEMASCtrlStruct EMASCtrlString;

	int i = 0;
	int idx = 0;
	int	nItem = 0;
	CString str = "";

	szAllItem.RemoveAll();
	nItem = szAllItem.GetSize();

	while (idx != -1) {
		idx = EMASCommand.Find('|');
		if (idx != -1) {
			str = EMASCommand.Left(idx);
		}
		else {
			str = EMASCommand;
		}

		if (str.GetLength() > 0) {
			szAllItem.Add(str);
		}

		EMASCommand = EMASCommand.Mid(idx + 1);
	}

	nItem = szAllItem.GetSize();
	m_EMASCmdBuffer.RemoveAll();
	for (i=0; i<nItem; i++) {
		EMASCtrlString.szEqptID = EquipID;
		EMASCtrlString.szCtrlType = szAllItem[i].Left(3);
		EMASCtrlString.szCtrlCmd = szAllItem[i].Mid(3);

		m_EMASCmdBuffer.Add(EMASCtrlString);
	}
	szAllItem.RemoveAll();
}

/**
 * @brief Decode EA command and add to m_EACmdBuffer
 *
 * @param equipID
 * @param eaCommand
 */
void CActionPlanView::DecodeEACommand(CString equipID, CString eaCommand)
{
	PPEACtrlStruct eaCtrlStruct;
	eaCtrlStruct.equipID = equipID;
	eaCtrlStruct.equipType = EquipIdParser::GetEaEquipType(equipID);

	CString temp = eaCommand;

	m_EACmdBuffer.RemoveAll();
	int idx = eaCommand.Find('^');
	if (idx != -1) {
		eaCtrlStruct.cmdCode = temp.Left(idx);
		eaCtrlStruct.cmdValue = temp.Mid(idx+1);
	}
	else
		return;

	m_EACmdBuffer.Add(eaCtrlStruct);
}

void CActionPlanView::DecodePGSCommand(CString equipID, CString pgsCommand)
{
	PPPGSCtrlStruct pgsCtrlStruct;
	pgsCtrlStruct.equipID = equipID;
	pgsCtrlStruct.equipType = EquipIdParser::GetPgsEquipType(equipID);
	pgsCtrlStruct.equipType = "VMS1";

	CString temp = pgsCommand;

	m_PGSCmdBuffer.RemoveAll();
	int idx = pgsCommand.Find('^');
	if (idx != -1) {
		pgsCtrlStruct.cmdCode = temp.Left(idx);
		pgsCtrlStruct.cmdValue = temp.Mid(idx+1);
	}
	else
		return;

	m_PGSCmdBuffer.Add(pgsCtrlStruct);
}

void CActionPlanView::DecodeSTCommand(CString EquipID, CString STCommand)
{
	CArray <CString, CString> szAllItem;
	PPEMASCtrlStruct CtrlString;

	int i = 0;
	int idx = 0;
	int	nItem = 0;
	CString str = "";

	szAllItem.RemoveAll();
	nItem = szAllItem.GetSize();

	while (idx != -1) {
		idx = STCommand.Find('^');
		if (idx != -1) {
			str = STCommand.Left(idx);
		}
		else {
			str = STCommand;
		}

		if (str.GetLength() > 0) {
			szAllItem.Add(str);
		}

		STCommand = STCommand.Mid(idx + 1);
	}

	int iCtrlTypeIndex=0;

	nItem = szAllItem.GetSize();
	m_EMASCmdBuffer.RemoveAll();
	for (i=0; i<nItem; i++) {
		CtrlString.szEqptID = EquipID;
		iCtrlTypeIndex = szAllItem[i].Find('~');

		if (iCtrlTypeIndex !=-1)
			CtrlString.szCtrlType = szAllItem[i].Left(iCtrlTypeIndex);

		CtrlString.szCtrlCmd = szAllItem[i].Mid(iCtrlTypeIndex+1);

		m_EMASCmdBuffer.Add(CtrlString);
	}
	szAllItem.RemoveAll();
}

// ------------------------------------------------------------------------- //
//       Functions for Toggling of Controls
// ------------------------------------------------------------------------- //
void CActionPlanView::DisablePlanEdit()
{
	m_PPType.EnableWindow(FALSE);
	m_PPZone.EnableWindow(FALSE);/*ver 6.36*/
	m_FireZone.EnableWindow(FALSE);
	GetDlgItem(IDC_PP_DESCRIPTION)->EnableWindow(FALSE);
	GetDlgItem(IDC_PP_FIREMODE_YES)->EnableWindow(FALSE);
	GetDlgItem(IDC_PP_FIREMODE_NO)->EnableWindow(FALSE);
	GetDlgItem(IDC_PP_INHIBITION_YES)->EnableWindow(FALSE);
	GetDlgItem(IDC_PP_INHIBITION_NO)->EnableWindow(FALSE);
	GetDlgItem(IDC_PP_ACTIVATION_YES)->EnableWindow(FALSE);
	GetDlgItem(IDC_PP_ACTIVATION_NO)->EnableWindow(FALSE);
}

void CActionPlanView::EnablePlanEdit()
{
	m_PPType.EnableWindow(TRUE);
	m_PPZone.EnableWindow(TRUE);/*ver 6.36*/
	if (m_PPType.GetCurSel() == PP_GLIDE) {
		GetDlgItem(IDC_PP_DESCRIPTION)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_FIREMODE_YES)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_FIREMODE_NO)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_INHIBITION_YES)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_INHIBITION_NO)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_ACTIVATION_YES)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_ACTIVATION_NO)->EnableWindow(FALSE);
	}
	else {
		GetDlgItem(IDC_PP_DESCRIPTION)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_FIREMODE_YES)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_FIREMODE_NO)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_INHIBITION_YES)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_INHIBITION_NO)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_ACTIVATION_YES)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_ACTIVATION_NO)->EnableWindow(TRUE);
	}
}

void CActionPlanView::DisableCommandControl()
{
	m_CommandItem.EnableWindow(FALSE);
	m_AddCommand.EnableWindow(FALSE);
	m_DeleteCommand.EnableWindow(FALSE);
	if (m_iWorkMode == 0)
		m_EditCommand.EnableWindow(FALSE);
	else if (m_iWorkMode == 1)
		m_EditCommand.EnableWindow(TRUE);
}

void CActionPlanView::EnableCommandControl()
{
	if (m_TabCtl.GetCurSel() == 0) {
		m_CommandItem.EnableWindow(TRUE);
		m_CommandItem.ResetContent();
		m_CommandItem.AddString("DELAY");
		m_CommandItem.AddString("EMAS CONTROL");
		m_CommandItem.AddString("GLIDE CONTROL");
		m_CommandItem.AddString("Short Tunnels CONTROL"); //Modified by Zhenbiao for SGT version
		m_CommandItem.AddString("EA CONTROL");
		m_CommandItem.AddString("PGS CONTROL");

		m_CommandItem.SetCurSel(0);
		m_CommandItem.EnableWindow(TRUE);
	}
	else if (m_TabCtl.GetCurSel() == 1) {
		m_CommandItem.EnableWindow(FALSE);
	}

	m_AddCommand.EnableWindow(TRUE);
	m_EditCommand.EnableWindow(TRUE);
	m_DeleteCommand.EnableWindow(TRUE);
	if (m_iWorkMode == 0)
		m_EditCommand.SetWindowText("Edit/View");
	else if (m_iWorkMode == 1)
		m_EditCommand.SetWindowText("View");
}

void CActionPlanView::OnChangePPDescription()
{
	m_bCommandModified = TRUE;
}

void CActionPlanView::OnPPFireModeYes()
{
	m_bCommandModified = TRUE;
}

void CActionPlanView::OnPPFireModeNo()
{
	m_bCommandModified = TRUE;
}

void CActionPlanView::OnSelchangePPType()
{
	m_bCommandModified = TRUE;
	if (m_PPType.GetCurSel() == PP_GLIDE) {
		GetDlgItem(IDC_PP_FIREMODE_YES)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_FIREMODE_NO)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_ACTIVATION_YES)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_ACTIVATION_NO)->EnableWindow(FALSE);
	}
	else {
		GetDlgItem(IDC_PP_FIREMODE_YES)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_FIREMODE_NO)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_ACTIVATION_YES)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_ACTIVATION_NO)->EnableWindow(TRUE);
	}
}

void CActionPlanView::OnPPInhibitionYes()
{
	m_bCommandModified = TRUE;
}

void CActionPlanView::OnPPInhibitionNo()
{
	m_bCommandModified = TRUE;
}

void CActionPlanView::OnPPActivationYes()
{
	m_bCommandModified = TRUE;
}

void CActionPlanView::OnPPActivationNo()
{
	m_bCommandModified = TRUE;
}

// ------------------------------------------------------------------------- //
//       Functions to Refresh PP Header and Command/Schedule List Views
// ------------------------------------------------------------------------- //
void CActionPlanView::ResetPPHeaderField()
{
	m_PPID.Format("");
	m_PPDescription.Format("");
	m_PPType.SetCurSel(0);
	m_PPZone.SetCurSel(0);/*ver 6.36*/
	CheckDlgButton(IDC_PP_FIREMODE_YES, BST_UNCHECKED);
	CheckDlgButton(IDC_PP_FIREMODE_NO, BST_UNCHECKED);
	CheckDlgButton(IDC_PP_INHIBITION_YES, BST_UNCHECKED);
	CheckDlgButton(IDC_PP_INHIBITION_NO, BST_UNCHECKED);
	CheckDlgButton(IDC_PP_ACTIVATION_YES, BST_UNCHECKED);
	CheckDlgButton(IDC_PP_ACTIVATION_NO, BST_UNCHECKED);

	ResetPPCmdList();
	ResetPPSchList();

	UpdateData(FALSE);
}
void CActionPlanView::ResetPPCmdList()
{
	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
	m_PPCmdLocalBuffer.RemoveAll();
	pCmdList->DeleteAllItems();
}

void CActionPlanView::ResetPPSchList()
{
	CReportCtrl *pSchList = &(m_PlanScheduleDlg.m_PlanSchedule);
	m_PPSchLocalBuffer.RemoveAll();
	pSchList->DeleteAllItems();
}

void CActionPlanView::UpdatePPView()
{
	CReportCtrl *pList = &m_ActionPlanList;
	IWErrorMsgDlg	QnsMsgDlg;
	BOOL	bEndEdit = FALSE;

	// ----------- Configuration Mode -------------------------------------- //
	if (m_iWorkMode == 0) {
		// Check if the user is in the process of duplicating a Predefined Plan
		// Do not allow user to change selection if duplication is in progress
		if (m_bDuplicateInProgress) {
			QnsMsgDlg.nType = 2;
			QnsMsgDlg.m_sTitle.Format("Confirm End");
			QnsMsgDlg.m_sMsg.Format("Do you want to end duplication?\nPress YES to confirm.\nPress NO to continue.");
			QnsMsgDlg.DoModal();
			if (QnsMsgDlg.m_iReturn == IDYES) {
				bEndEdit = TRUE;
			}
			else if (QnsMsgDlg.m_iReturn == IDNO) {
				m_PPType.SetFocus();
				return;
			}
		}
		// Check if user is in the process of creating a new Predefined Plan
		// Prompt user to save new plan before selection
		if (m_bCreateInProgress) {
			QnsMsgDlg.nType = 2;
			QnsMsgDlg.m_sTitle.Format("Confirm End");
			QnsMsgDlg.m_sMsg.Format("You have unsaved new plan!\nPress YES to return and continue.\nPress NO to discard.");
			QnsMsgDlg.DoModal();
			if (QnsMsgDlg.m_iReturn == IDYES) {
				m_PPType.SetFocus();
				return;
			}
			else if (QnsMsgDlg.m_iReturn == IDNO)
				bEndEdit = TRUE;
		}
		// Check if the user is in the process of modifying a Predefined Plan
		// Prompt user to save modified plan before selection
		if (m_bModifyInProgress) {
			QnsMsgDlg.nType = 2;
			QnsMsgDlg.m_sTitle.Format("Confirm End");
			QnsMsgDlg.m_sMsg.Format("You have unsaved modified plan!\nPress YES to return and continue.\nPress NO to discard.");
			QnsMsgDlg.DoModal();
			if (QnsMsgDlg.m_iReturn == IDYES) {
				pList->SetFocus();
				pList->UnSelectAllItems();
				pList->SelectItem(m_iLastPPSel, FALSE);
				return;
			}
			else if (QnsMsgDlg.m_iReturn == IDNO)
				bEndEdit = TRUE;
			// Check if the user had added any unsaved schedule plan
			// Prompt user to save modified schedule plan before selection
			if (m_bScheduleModified) {
				QnsMsgDlg.nType = 2;
				QnsMsgDlg.m_sTitle.Format("Confirm End");
				QnsMsgDlg.m_sMsg.Format("You have unsaved modified Schedule!\nPress YES to return and continue.\nPress NO to discard.");
				QnsMsgDlg.DoModal();
				if (QnsMsgDlg.m_iReturn == IDYES) {
					return;
				}
				else if (QnsMsgDlg.m_iReturn == IDNO) {
					m_PPSchOriginal.RemoveAll();
					m_PPSchLocalBuffer.RemoveAll();
					m_bScheduleModified = FALSE;
				}
			}
		}
		if (bEndEdit) {
			if (m_bCreateInProgress)	OnPPCreatePlan();
			if (m_bModifyInProgress)	OnPPModifyPlan();
			if (m_bDuplicateInProgress)	{
				m_PPDescription.Format("Cancel");
				OnPPDuplicatePlan();
			}
		}

		// Load in Command / Schedule List information for the selected PPID
		m_ModifyPlan.EnableWindow(TRUE);
		m_DuplicatePlan.EnableWindow(TRUE);
		m_DeletePlan.EnableWindow(TRUE);
		LoadCmdListInfo();
		LoadSchListInfo();
	}
	// ----------- Implementation Mode ------------------------------------- //
	else if (m_iWorkMode == 1) {
		// Do not do anything if the selected PPID is the same
		if (m_iLastPPSel == pList->GetFirstSelectedItem(-1))
			return;
		// Load in Command List / Schedule List information for the selected PPID
		LoadCmdListInfo();
		LoadSchListInfo();
	}
	m_iLastPPSel = nSelected;
}

void CActionPlanView::RestorePPView()
{
	LoadCmdListInfo();
	LoadSchListInfo();
}

void CActionPlanView::RefreshActivePPView(long PPID, CString ExecID, long
		CmdID, long ReplyCode)
{
	// If the current view is Implementation View, refresh
	// the Command List to reflect current status of each command
	if (m_iWorkMode == 1) {
		// Command List Selection
		if (m_TabCtl.GetCurSel() == 0) {
			// ------------- Reply for Implementation Commands ------------- //
			if (m_ActivePPList.GetSize() > 0) {
				CReportCtrl *pList = &m_ActionPlanList;
				CString	strTemp;

				int		iPPIndex = pList->GetFirstSelectedItem(-1);
				long	lCurrPPID = atol(pList->GetItemText(iPPIndex, 0));

				// Check the corresponding ExecID (need only to check the first
				// item in List since all Exec_ID should be the same)
				BOOL	bThisPlan = FALSE;
				if (m_ActivePPList[0].Exec_ID == ExecID) bThisPlan = TRUE;
				if (!bThisPlan)
					return;

				// Only consider displaying status of activated PP
				if (PPID == lCurrPPID) {
					for (int i=0; i<m_ActivePPList.GetSize(); i++) {
						if (m_ActivePPList[i].Cmd_ID == CmdID) {
							m_ActivePPList[i].bReturned = TRUE;
							m_ActivePPList[i].ReplyCode = ReplyCode;
							int display = TranslateToDisplayCode(ReplyCode);
							UpdateLocalBuffer(i, display);
							break;
						}
					}

					UpdateData(FALSE);
				}
			}
			// ------------- Reply for Release Commands ------------- //
			if (m_ReleasePPList.GetSize() > 0) {
				CReportCtrl *pList = &m_ActionPlanList;
				CString	strTemp;

				int		iPPIndex = pList->GetFirstSelectedItem(-1);
				long	lCurrPPID = atol(pList->GetItemText(iPPIndex, 0));

				// Check the corresponding ExecID (need only to check the first
				// item in List since all Exec_ID should be the same)
				BOOL	bThisPlan = FALSE;
				if (m_ReleasePPList[0].Exec_ID == ExecID) bThisPlan = TRUE;
				if (!bThisPlan)
					return;

				// Only consider displaying status of released PP
				if (PPID == lCurrPPID) {
					for (int i=0; i<m_ReleasePPList.GetSize(); i++) {
						if (m_ReleasePPList[i].Cmd_ID == CmdID) {
							m_ReleasePPList[i].bReturned = TRUE;
							m_ReleasePPList[i].ReplyCode = ReplyCode;
							int display = TranslateToDisplayCode(ReplyCode);
							UpdateLocalBuffer(i, display);
							break;
						}
					}

					UpdateData(FALSE);
				}
			}
		}
	}
}

// --------------- Reply Function by CORBA after PP Implementation --------- //
void CActionPlanView::HandleImplementReply(CString strReply)
{
	if (m_iWorkMode == 1) {
		int		i = 0, j = 0, iLen = 0, nItem = 0;
		char	szCmdDetail[50], szTemp[50];
		long	PPID, CmdID, ReplyCode;
		CString	szItem, ExecID;
		CArray<CString, CString>	szAllItem;

		iLen = strReply.GetLength();
		sprintf(szCmdDetail, "%s", strReply);
		for (i=0; i<iLen; i++) {
			if (szCmdDetail[i] != '|') {
				szTemp[j++] = szCmdDetail[i];
			}
			else {
				szTemp[j] = '\0';
				szItem.Format("%s", szTemp);
				if (szItem.Compare("") != 0) {
					szAllItem.Add(szItem);
				}
				j = 0;
			}
		}
		nItem = szAllItem.GetSize();
		for (i=0; i<nItem; i++) {
			if (i == 0)			PPID = atol(szAllItem[i]);
			else if (i == 1)	ExecID.Format(szAllItem[i]);
			else if (i == 2)	CmdID = atol(szAllItem[i]);
			else if (i == 3)	ReplyCode = atol(szAllItem[i]);
		}
		szAllItem.RemoveAll();

		RefreshActivePPView(PPID, ExecID, CmdID, ReplyCode);
	}
}

void CActionPlanView::LoadPlanByTimer(long PPID)
{
	CReportCtrl *pList = &m_ActionPlanList;
	CString strPPID, strPPDesc;

	if (m_PPOIInterface.m_GetPrdPlan(PPID) == 0) {
		m_PPOIInterface.PPHeaderBuffer.RemoveAll();
		m_PPOIInterface.PPHeaderBuffer.Add(m_PPOIInterface.PPHeaderTempHolder);

		pList->DeleteAllItems();
		for (int i=0; i<m_PPOIInterface.PPHeaderBuffer.GetSize(); i++) {
			strPPID.Format("%d", m_PPOIInterface.PPHeaderBuffer[i].PP_ID);
			strPPDesc = m_PPOIInterface.PPHeaderBuffer[i].PPDescription;
			pList->InsertItem(i, strPPID, strPPDesc,
					m_FireModeDisplay[m_PPOIInterface.PPHeaderBuffer[i].Firemode],
					m_ActivationDisplay[m_PPOIInterface.PPHeaderBuffer[i].ActivateFlag],
					m_InhibitionDisplay[m_PPOIInterface.PPHeaderBuffer[i].InhibitFlag]);
		}
		pList->Sort("PP ID", true);
		m_TotalRecords.Format("%d", m_PPOIInterface.PPHeaderBuffer.GetSize());
		UpdateData(FALSE);
		pList->SetFocus();
		pList->SelectItem(0, FALSE);
		LoadCmdListInfo();
		LoadSchListInfo();
	}
	else {
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("Failure to retrieve information of Plan %d!", PPID);
		ErrMsgDlg.DoModal();
	}
}

void CActionPlanView::UpdateLocalBuffer(int index, int iReplyCode)
{
	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
	CString	strTemp;

	strTemp = GetReplyCodeDesc(iReplyCode);
	pCmdList->SetItemText(index, REPLY_CODE_LOCATION, strTemp);
}

CString CActionPlanView::GetReplyCodeDesc(int iDisplayStatus)
{
	CString str;
	switch(iDisplayStatus)
	{
		case 0:
			str =  _T("");
			break;
		case 1:
			str = _T("OK");
			break;
		case 2:
			str =  _T("Timeout");
			break;
		case 3:
			str =  _T("Failed");
			break;
		case 4:
			str =  _T("Tagged Eqt");
			break;
		case 5:
			str = _T("Non-operational");
			break;
		case 7:
			str = _T(""); // no action
		default:
			str = _T("");
			break;
	}

	return str;
}

int CActionPlanView::TranslateToDisplayCode(int ReplyCode)
{
	if (ReplyCode == 0)
		return 1;
	else if (ReplyCode == 99)
		return 2;
	else if (ReplyCode == 88)
		return 4;
	else if (ReplyCode == 89)
		return 5;
	else if (ReplyCode == 87)
		return 7; // No Action
	else
		return 3;
}

bool CActionPlanView::IsTriggeredFromGIS()
{
	return bGISTrigger;
}

void CActionPlanView::DeletePPCommandFromList()
{
	CString strCmdID;
	int iTotalSelected(-1);
	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);

	CArray<int, int>	iSelectedItemPos;

	iTotalSelected = pCmdList->GetSelectedItemCount();
	if (iTotalSelected > 0) {
		IWErrorMsgDlg	PromptDlg;
		PromptDlg.nType = 2;
		PromptDlg.m_sTitle.Format("Confirm Delete");
		PromptDlg.m_sMsg.Format("Do you want to delete the selected commands?");
		PromptDlg.DoModal();
		if (PromptDlg.m_iReturn == IDNO)
			return;
	}

	pCmdList->DeleteAllSelectedItems();
	// reset the index
	int nNewSize = pCmdList->GetItemCount();
	CString sIdx;
	for (int k=0; k<nNewSize; k++)
	{
		sIdx.Format("%d", k+1);
		pCmdList->SetItemText(k, 0, sIdx);
	}

	// update the buffer
	m_PPCmdLocalBuffer.RemoveAll();
	PPCommandStruct tempStruct;

	for (k =0; k<nNewSize; k++)
	{
		tempStruct.Cmd_ID = atol(pCmdList->GetItemText(k, 0));
		tempStruct.Sys_ID = pCmdList->GetItemText(k, 1);
		tempStruct.Ctrl_Type = pCmdList->GetItemText(k,2);
		tempStruct.Eqt_SiteID = pCmdList->GetItemText(k,3);
		tempStruct.Cmd_String = pCmdList->GetItemText(k,4);

		m_PPCmdLocalBuffer.Add(tempStruct);
	}

	m_bCommandModified = TRUE;
}

void CActionPlanView::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	// Current View is to implement the pp
	if (pFrame->m_Globe.bImplementPlan == TRUE)
	{
		hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/Implement PP/Implement Plan.htm",
					HH_DISPLAY_TOPIC,
					NULL) ;
	}

	// Current View is to configure the PP
	else
	{
		hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/Predefined plan/Predefined plan.htm",
					HH_DISPLAY_TOPIC,
					NULL) ;
	}
}

void CActionPlanView::OnSelchangePpZone()
{
	m_bCommandModified = TRUE;
}

bool CActionPlanView::IsValidControlType(int controlType)
{
	if (m_PPType.GetCurSel() != controlType && m_PPType.GetCurSel() != PP_MIXED)
	{
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("You selected a %s control to another system \
				plan!", its[controlType]);
		ErrMsgDlg.DoModal();
		return false;
	}
	return true;
}

/**
 * @brief Load new command list from CEquipCtrlSubDlg::ppCmdList to PPNewCmdString \
 * 		  and empty CEquipCtrlSubDlg::ppCmdList
 *
 * @param cmdType
 */
void CActionPlanView::LoadNewCommandList(int cmdType)
{
	int iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
	//CString out;
	//out.Format("Cmd type = %d, size = %d", cmdType, iNewCmdSize);
	//AfxMessageBox(out);
	if (iNewCmdSize > 0)
	{
		int i = 0, j = 0;
		switch (cmdType) {
			case PPCMD_EMAS:
				for (i=0; i<iNewCmdSize; i++) {
					//m_EMASCmdBuffer will store the new commands
					DecodeEMASCommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID,
							CEquipCtrlSubDlg::ppCmdList[i].sCmd);
					for (j=0; j<m_EMASCmdBuffer.GetSize(); j++) {
						PPCmdTemp.Cmd_ID	= 0;
						PPCmdTemp.Sys_ID.Format("EM");
						PPCmdTemp.Ctrl_Type.Format(m_EMASCmdBuffer[j].szCtrlType);
						PPCmdTemp.Eqt_SiteID.Format(m_EMASCmdBuffer[j].szEqptID);
						PPCmdTemp.Cmd_String = m_EMASCmdBuffer[j].szCtrlCmd;
						PPCmdTemp.Confirm = 0;
						PPNewCmdString.Add(PPCmdTemp);
					}
				}
				m_EMASCmdBuffer.RemoveAll();
				break;

			case PPCMD_EA:
				for (i=0; i<iNewCmdSize; i++) {
					//m_EACmdBuffer will store the new commands
					DecodeEACommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID,
							CEquipCtrlSubDlg::ppCmdList[i].sCmd);
					for (j=0; j<m_EACmdBuffer.GetSize(); j++) {
						PPCmdTemp.Cmd_ID	= 0;
						PPCmdTemp.Sys_ID.Format("EA");
						PPCmdTemp.Ctrl_Type.Format(m_EACmdBuffer[j].cmdCode);
						PPCmdTemp.Eqt_SiteID.Format(m_EACmdBuffer[j].equipID);
						PPCmdTemp.Cmd_String = m_EACmdBuffer[j].cmdValue;
						PPCmdTemp.Confirm = 0;
						PPNewCmdString.Add(PPCmdTemp);
					}
				}
				m_EACmdBuffer.RemoveAll();
				break;

			case PPCMD_PGS:
				for (i=0; i<iNewCmdSize; i++) {
					//m_PGSCmdBuffer will store the new commands
					DecodePGSCommand(CEquipCtrlSubDlg::ppCmdList[i].sEqtID,
							CEquipCtrlSubDlg::ppCmdList[i].sCmd);
					for (j=0; j<m_PGSCmdBuffer.GetSize(); j++) {
						PPCmdTemp.Cmd_ID	= 0;
						PPCmdTemp.Sys_ID.Format("PG");
						PPCmdTemp.Ctrl_Type.Format(m_PGSCmdBuffer[j].cmdCode);
						PPCmdTemp.Eqt_SiteID.Format(m_PGSCmdBuffer[j].equipID);
						PPCmdTemp.Cmd_String = m_PGSCmdBuffer[j].cmdValue;
						PPCmdTemp.Confirm = 0;
						PPNewCmdString.Add(PPCmdTemp);
					}
				}
				m_PGSCmdBuffer.RemoveAll();
				break;
		}
		CEquipCtrlSubDlg::ppCmdList.RemoveAll();
	}
}

/**
 * @brief Insert new commands from PPNewCmdString to global holder
 * 		  pApp->m_PPCmdDetail at position pos
 *
 * @param pos position to be inserted
 */
void CActionPlanView::InsertNewCommands(int pos, bool replace = false)
{
	int iNewSize = PPNewCmdString.GetSize();
	if (iNewSize > 0)
	{
		//Create a temporary copy of global holder in PPExchangeBuffer
		int iOriginalSize	= pApp->m_PPCmdDetail.GetSize();
		int i = 0;
		for (i=0; i<iOriginalSize; i++)
			PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);

		pApp->m_PPCmdDetail.RemoveAll();
		// Insert old commands till the selected command position
		for (i=0; i<pos; i++)
			pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);

		// Insert new commands at the selected command position in the list
		for (i=0; i<iNewSize; i++)
			pApp->m_PPCmdDetail.Add(PPNewCmdString[i]);

		//If replace, skip current item
		if (replace)
			pos++;

		// Insert the rest
		for (i=pos; i<iOriginalSize; i++)
			pApp->m_PPCmdDetail.Add(PPExchangeBuffer[i]);

		// Re-number the Command ID
		for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
			pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

		// Clean up the local buffer
		PPExchangeBuffer.RemoveAll();
		PPNewCmdString.RemoveAll();
	}
}

/**
 * @brief Update the new Command List, data from global holder pApp->m_PPCmdDetail
 */
void CActionPlanView::UpdateCommandList()
{
	CReportCtrl *pCmdList = &(m_PlanDetailDlg.m_DetailList);
	pCmdList->DeleteAllItems();
	m_PPCmdLocalBuffer.RemoveAll();

	for (int i=0; i<pApp->m_PPCmdDetail.GetSize(); i++) {
		m_PPCmdLocalBuffer.Add(pApp->m_PPCmdDetail[i]);
		CString strCmdID;
		strCmdID.Format("%d", pApp->m_PPCmdDetail[i].Cmd_ID);
		pCmdList->InsertItem(i, strCmdID, pApp->m_PPCmdDetail[i].Sys_ID,
				pApp->m_PPCmdDetail[i].Ctrl_Type,
				pApp->m_PPCmdDetail[i].Eqt_SiteID,
				pApp->m_PPCmdDetail[i].Cmd_String,"");
	}
}

void CActionPlanView::RemoveAllFiles(CString forlderPath)
{
	CFileFind ff;
	CString sMsg;
	CString path = forlderPath;
	
	if(path.Right(1) != "\\")
		path += "\\";
	
	path += "*.*";
	
	BOOL res = ff.FindFile(path);
	
	while(res)
	{
		res = ff.FindNextFile();
		try
		{
			if (!ff.IsDots() && !ff.IsDirectory())
			{
				DeleteFile(ff.GetFilePath());
				sMsg.Format("File deleted: %s",ff.GetFileName());
				log.Message("CActionPlanView::RemoveAllFiles", sMsg);
			}
			
		}
		catch (CFileException* e)
		{
			sMsg.Format("can not delete file: %s",ff.GetFilePath());
			log.InsertExceptionError(_T("CActionPlanView::RemoveAllFiles"), sMsg);
		}
	}
}