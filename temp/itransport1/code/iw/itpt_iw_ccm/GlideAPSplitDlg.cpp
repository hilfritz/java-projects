// GlideAPSplitDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideAPSplitDlg.h"
#include "GlideHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideAPSplitDlg dialog

CGlideAPSplitDlg::CGlideAPSplitDlg(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideAPSplitDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideAPSplitDlg)
	m_APSplitLockTime = _T("");
	m_sPhaseInfo = _T("");
	m_sPhaseTimeUnit = _T("%");
	//}}AFX_DATA_INIT
}

void CGlideAPSplitDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideAPSplitDlg)
	DDX_Control(pDX, IDC_GLIDE_APSPL_PHASEID, m_APSplitPhaseID);
	DDX_Control(pDX, IDC_GLIDE_APSPL_VALTYPE, m_APSplitvalueType);
	DDX_Control(pDX, IDC_GLIDE_APSPL_CHANGEVAL, m_APSplitChangeVal);
	DDX_Control(pDX, IDC_GLIDE_APSPL_CHANGETYPE, m_APSplitChangeType);
	DDX_Text(pDX, IDC_GLIDE_APSPL_LOCKDURATION, m_APSplitLockTime);
	DDX_Text(pDX, IDC_INFO_LABEL, m_sPhaseInfo);
	DDX_Text(pDX, IDC_UNIT_LABEL, m_sPhaseTimeUnit);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CGlideAPSplitDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideAPSplitDlg)
	ON_BN_CLICKED(IDC_GLIDE_APSPL_APPLY, OnGlideAPSplitApply)
	ON_BN_CLICKED(IDC_GLIDE_APSPL_CANCEL, OnGlideAPSplitCancel)
	ON_BN_CLICKED(IDC_GLIDE_APSPL_SKIPPHASECHK, OnGlideAPSPlanSkipPhaseCheck)
	ON_CBN_SELCHANGE(IDC_GLIDE_APSPL_VALTYPE, OnSelchangeGlideAPSPlanValueType)
	ON_CBN_SELCHANGE(IDC_GLIDE_APSPL_PHASEID, OnSelchangeGlideAPSPlanPhaseID)
	ON_BN_CLICKED(IDC_GLIDE_APSPL_LOCK, OnGlideAPSPlanLock)
	ON_BN_CLICKED(IDC_GLIDE_APSPL_UNLOCK, OnGlideAPSPlanUnlock)
	ON_EN_CHANGE(IDC_GLIDE_APSPL_LOCKDURATION, OnChangeGlideAPSPlanLockDuration)
	ON_CBN_SELCHANGE(IDC_GLIDE_APSPL_CHANGEVAL, OnSelchangeGlideAPSPlanChangeValue)
	ON_LBN_SELCHANGE(IDC_GLIDE_APSPL_CHANGETYPE, OnSelchangeGlideAPSPlanChangeType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideAPSplitDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions of the Active Phase Split Plan Dialog
// ------------------------------------------------------------------------- //
BOOL CGlideAPSplitDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	// Initialization of member variables
	m_bLock		= TRUE;
	m_iCurPhase	= 0;
	m_iLockTime	= 0;
	m_strSiteID.Format("");

	m_iMaxPctChangeLimit = 5;
	m_iMinPctChangeLimit = 3;

	m_iIPPhase			 = 65;
	m_iIPVal			 = m_iMinPctChangeLimit;
	m_iIPLock            = 0;
	for (int i=0; i<MAX_PHASE; i++) {
		m_PhaseID[i]			= 65+i;
		m_iCurPhaseTime[i]		= 0;
		m_iSelectedVal[i]		= 0;
		m_iSelectedChangeType[i]= 0;
		m_iSelectedValType[i]	= 0;
		m_iSelectedSkipPhase[i]	= 0;
		m_iMaxSecChangeLimit[i] = 5;
	}

	bOP = m_FunctionControl.IsFunctionValid("CTRL_GLIDE_SKIP_PHASE");	//*YL*

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CGlideAPSplitDlg::m_InitPlan()
{
	CString strPhaseID, strChangeVal;
	int		i, iNumOfPhase(7);
	short	iChangeVal;
	long	SiteID;

	SiteID = atol(m_strSiteID);

	// Get the Phase ID
	if (m_GlideOIInterface.m_GetSitePhaseTime(SiteID, iNumOfPhase, m_iCurPhaseTime) == 0) {
		m_APSplitPhaseID.ResetContent();
		for (i=0; i<iNumOfPhase; i++) {
			strPhaseID.Format("%c", m_PhaseID[i]);
			m_APSplitPhaseID.AddString(strPhaseID);
		}
	}
	else {
		m_APSplitPhaseID.ResetContent();
	}
	// Set Change Type
	m_APSplitChangeType.ResetContent();
	m_APSplitChangeType.AddString("Increase");
	m_APSplitChangeType.AddString("Decrease");

	//initialize change value combobox
	for (i=m_iMinPctChangeLimit; i<(m_iMaxPctChangeLimit+1); i++) 
	{
		strChangeVal.Format("%d", i);
		m_APSplitChangeVal.AddString(strChangeVal);
	}
	// Set Value Type
	m_APSplitvalueType.ResetContent();
	m_APSplitvalueType.AddString("%");
//	m_APSplitvalueType.AddString("Sec");
	// Get maximum range for varying values in percentage
// 	m_GlideOIInterface.m_GetAPSChangeLimit(iChangeVal); //maximum change value fixed - zhenbiao
// 	if (iChangeVal > 0)
// 		m_iMaxPctChangeLimit = iChangeVal;

	// Get maximum range for varying values in seconds
	for (i=0; i<iNumOfPhase; i++)
		m_iMaxSecChangeLimit[i] = (int)(m_iMaxPctChangeLimit * m_iCurPhaseTime[i] / 100);
	// Get maximum range for Lock Duration
	short	iLockTime;
	if (m_GlideOIInterface.m_GetConfigLockDuration(iLockTime) == 0)
		m_iMaxLock = iLockTime;
	else
		m_iMaxLock = 60;

//	CheckStretchPhase(m_iCurPhaseTime[0]);
}

void CGlideAPSplitDlg::m_InitSelection()
{
	CheckRadioButton(IDC_GLIDE_APSPL_LOCK, IDC_GLIDE_APSPL_UNLOCK, IDC_GLIDE_APSPL_LOCK);
	CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_UNCHECKED);
	GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(bOP);	//*YL*
	GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);

	GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(TRUE);		//*YL*
	GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(TRUE);		//*YL*
	GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(TRUE);		//*YL*

	m_APSplitPhaseID.SetCurSel(0);
	m_APSplitChangeType.SetCurSel(0);
	m_APSplitChangeVal.SetCurSel(0);
	m_APSplitvalueType.SetCurSel(0);
}

void CGlideAPSplitDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan based on m_iCmdIndex
	// Load information from CIWApp
	GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(bOP);	//*YL*

	if (pApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("APS") == 0) {
		CheckRadioButton(IDC_GLIDE_APSPL_LOCK, IDC_GLIDE_APSPL_UNLOCK, IDC_GLIDE_APSPL_LOCK);
		GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(TRUE);
	}
	else if (pApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("CAPS") == 0) {
		CheckRadioButton(IDC_GLIDE_APSPL_LOCK, IDC_GLIDE_APSPL_UNLOCK, IDC_GLIDE_APSPL_UNLOCK);
		GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(FALSE);
	}

	// ----------- Load Parameters for Predefined Plan --------------------- //
	int		i = 0, j = 0, nPhaseSelected = 0;
	int		iSplitVal, iType, iLockTime;
	char	szItem[20], szTemp[20];

	// Load Phase ID
	CString sTemp = pApp->m_PPCmdDetail[m_iCmdIndex].Cmd_String;
	if (GetIPStatus() == true)
	{
		sTemp.Replace("|", ",");
	}
	sprintf(szTemp, "%s", sTemp);

	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	if (strcmp(szItem, "A") == 0)	m_iCurPhase = 0;
	else if (strcmp(szItem, "A") == 0)	m_iCurPhase = 0;
	else if (strcmp(szItem, "B") == 0)	m_iCurPhase = 1;
	else if (strcmp(szItem, "C") == 0)	m_iCurPhase = 2;
	else if (strcmp(szItem, "D") == 0)	m_iCurPhase = 3;
	else if (strcmp(szItem, "E") == 0)	m_iCurPhase = 4;
	else if (strcmp(szItem, "F") == 0)	m_iCurPhase = 5;
	else if (strcmp(szItem, "G") == 0)	m_iCurPhase = 6;
	else	m_iCurPhase = 0;
	m_iIPPhase = m_iCurPhase;
	m_APSplitPhaseID.SetCurSel(m_iCurPhase);

	// Load SplitChange
// 	i++;	j = 0;
// 	while (szTemp[i] != ',')
// 		szItem[j++] = szTemp[i++];
// 	szItem[j] = '\0';
// 	iSplitVal = atoi(szItem);
// 	if (iSplitVal < 0) {
// 		CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_UNCHECKED);
// 		m_APSplitChangeVal.SetCurSel(0);
// 		m_APSplitvalueType.SetCurSel(0);
// 	}
// 	else if ((iSplitVal == 1) && (bOP)) {							//*YL*
// 		CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_CHECKED);
// 		m_APSplitChangeVal.SetCurSel(0);
// 		m_APSplitvalueType.SetCurSel(0);
// 		OnGlideAPSPlanSkipPhaseCheck();
// 	}
// 	else {
// 		CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_UNCHECKED);
// 		m_APSplitChangeVal.SetCurSel(0);
// 		m_APSplitvalueType.SetCurSel(0);
// 	}
	
	// Load Change Valve - added by Zhenbiao
	i++;	j = 0;
	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	iSplitVal = atoi(szItem);
	m_iIPVal  = iSplitVal;
	SetChangeVal(iSplitVal, m_iCurPhase);

	// Load ChangeType
	i++;	j = 0;
	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	iType = atoi(szItem);
// 	if (iType == 2)	m_APSplitChangeType.SetCurSel(1);
// 	else			m_APSplitChangeType.SetCurSel(0);

	// Load LockTime
	i++;	j = 0;
	while (szTemp[i] != '\0')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	iLockTime = atoi(szItem);
	m_iIPLock = iLockTime;
	m_APSplitLockTime.Format("%d", iLockTime);

	UpdateData(FALSE);

	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);

	if (m_iWorkMode == 2) {
		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->ShowWindow(SW_HIDE);
	}
	else if (m_iWorkMode == 3) {
		GetDlgItem(IDC_GLIDE_APSPL_LOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_UNLOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_PHASEID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->ShowWindow(SW_HIDE);
	}

	//disable all the button for site with stretch phase
	if (m_iCurPhaseTime[m_iCurPhase] == 0)
	{
		GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(FALSE);
		//Newly added by Zhenbiao 
		//Operator is not supposed to change anything if stretch phase is "View/Edit"
		GetDlgItem(IDC_GLIDE_APSPL_PHASEID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_LOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_UNLOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(FALSE);
	}
}

void CGlideAPSplitDlg::m_DisableAllControl()
{
	GetDlgItem(IDC_GLIDE_APSPL_LOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_UNLOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_PHASEID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(FALSE);
}

// ------------------------------------------------------------------------- //
//       Implementation Functions for User Actions
// ------------------------------------------------------------------------- //
void CGlideAPSplitDlg::OnGlideAPSPlanLock()
{
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_PHASEID)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(bOP);	//*YL*
	if (IsDlgButtonChecked(IDC_GLIDE_APSPL_SKIPPHASECHK)) {
		GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
	}
	else {
		GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(TRUE);
	}

	m_APSplitLockTime.Format("%d", m_iIPLock);
	UpdateData(FALSE);
}

void CGlideAPSplitDlg::OnGlideAPSPlanUnlock()
{
	m_APSplitLockTime.Format("");
	CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_UNCHECKED);
	m_APSplitChangeVal.SetCurSel(0);
	m_APSplitvalueType.SetCurSel(0);
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_PHASEID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_SKIPPHASECHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(FALSE);
}

void CGlideAPSplitDlg::OnChangeGlideAPSPlanLockDuration()
{
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
}

void CGlideAPSplitDlg::OnSelchangeGlideAPSPlanChangeValue()
{
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
}

void CGlideAPSplitDlg::OnSelchangeGlideAPSPlanChangeType()
{
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
}

void CGlideAPSplitDlg::OnGlideAPSplitApply()
{
	int nRes(-1);
	UpdateData(TRUE);
	long lSiteID = atol(m_strSiteID);

	if (IsDlgButtonChecked(IDC_GLIDE_APSPL_LOCK) == 1)
		m_bLock = TRUE;
	else if (IsDlgButtonChecked(IDC_GLIDE_APSPL_UNLOCK) == 1)
		m_bLock = FALSE;

	if (m_bLock) {
		if (m_CheckUserInput()) {
			// Formulate all data from dialog controls
			short	SplitChange = 0, ValType = 0;
			CString	szTemp;

			m_iLockTime = atoi(m_APSplitLockTime);
			m_iCurPhase = m_APSplitPhaseID.GetCurSel();

			// Save setting to local variables
			if (IsDlgButtonChecked(IDC_GLIDE_APSPL_SKIPPHASECHK))
				m_iSelectedSkipPhase[m_iCurPhase] = 1;
			else
				m_iSelectedSkipPhase[m_iCurPhase] = 0;
			m_iSelectedVal[m_iCurPhase] = m_APSplitChangeVal.GetCurSel();
			m_iSelectedChangeType[m_iCurPhase] = m_APSplitChangeType.GetCurSel();
			m_iSelectedValType[m_iCurPhase] = m_APSplitvalueType.GetCurSel();

			if (m_iSelectedSkipPhase[m_iCurPhase] == 1) {		// Skip Phase
				SplitChange = 1;
			}
			else {
				m_APSplitChangeVal.GetLBText(m_iSelectedVal[m_iCurPhase], szTemp);
				if (m_iSelectedChangeType[m_iCurPhase] == 1) {	// Decrease Phase Time
					SplitChange = atoi(szTemp) * -1;
				}
				else {											// Increase Phase Time
					m_APSplitChangeVal.GetWindowText(szTemp);
					SplitChange = atoi(szTemp);
				}
			}
			ValType = m_iSelectedValType[m_iCurPhase] + 1;

			if (m_iWorkMode == 0) {		// call OI to set Plan
				// Validation of Operator's privilege
				if (!m_ValidateUser()) {
					return;
				}

				ValType = GetCurrentPhaseTime();

				nRes = m_GlideOIInterface.m_SetActivePhaseSplit(lSiteID, (short)m_iLockTime, m_PhaseID[m_iCurPhase],
					(short)SplitChange, (short)ValType); // ValType 1 stands for percentage, 2 stands for seconds
				if (nRes != 0) {
					ShowErrorMsg(nRes);
				}
			}
			else if (m_iWorkMode == 1) {// Add to PP
				m_PPCmdString.Cmd_ID = 0;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("APS");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%c,%d", m_PhaseID[m_iCurPhase], m_iLockTime);
				m_PPCmdString.Confirm = 0;
				m_AddPPCmdToBuffer(m_PPCmdString);
			}
			else if (m_iWorkMode == 2) {// Modify contents in PP
				ValType = 1;			//always 1 as only change in percentage.
				m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("APS");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%c,%d,%d,%d", m_PhaseID[m_iCurPhase], (short)SplitChange, (short)ValType, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
			}
		}
		else {
			return;
		}
	}
	else {
		if (m_iWorkMode == 0) {		// call OI to set Plan
			// Validation of Operator's privilege
			if (!m_ValidateUser()) {
				return;
			}

			nRes = m_GlideOIInterface.m_ClearActivePhaseSplitLock(lSiteID);
			if ( nRes != 0) {
				ShowErrorMsg(nRes);
			}
		}
		else if (m_iWorkMode == 1) {// Add to PP
			m_PPCmdString.Cmd_ID = 0;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CAPS");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%c,%d", 65, 0);
			m_PPCmdString.Confirm = 0;
			m_AddPPCmdToBuffer(m_PPCmdString);
		}
		else if (m_iWorkMode == 2) {// Modify contents in PP
// 			m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
// 			m_PPCmdString.Sys_ID.Format("GL");
// 			m_PPCmdString.Ctrl_Type.Format("CAPS");
// 			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
// 			m_PPCmdString.Cmd_String.Format("%c,%d,%d,%d", 65,1,1,0);
// 			m_PPCmdString.Confirm = 0;
// 			pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;

			//Zhenbiao
			//contents not modified and clear active phase split for current selected phase
			if (!m_ValidateUser()) {
				return;
			}
			
			nRes = m_GlideOIInterface.m_ClearActivePhaseSplitLock(lSiteID);
			if ( nRes != 0) {
				ShowErrorMsg(nRes);
			}
		}
	}
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(FALSE);
}

void CGlideAPSplitDlg::OnGlideAPSplitCancel()
{
	m_InitSelection();
	m_APSplitLockTime.Format("");
	CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_UNCHECKED);
	GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(TRUE);
	m_APSplitChangeVal.SetCurSel(0);
	m_APSplitvalueType.SetCurSel(0);
	UpdateData(FALSE);
}

void CGlideAPSplitDlg::OnGlideAPSPlanSkipPhaseCheck()
{
	if (IsDlgButtonChecked(IDC_GLIDE_APSPL_SKIPPHASECHK)) {
		GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
	}
	else {
		GetDlgItem(IDC_GLIDE_APSPL_VALTYPE)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(TRUE);
	}
}

void CGlideAPSplitDlg::OnSelchangeGlideAPSPlanPhaseID()
{
	m_iCurPhase = m_APSplitPhaseID.GetCurSel();

	if (m_iCurPhase == m_iIPPhase)
		SetChangeVal(m_iIPVal, m_iCurPhase);
	else
		CheckStretchPhase(m_iCurPhaseTime[m_iCurPhase]);

	return;

//parse the phase time here.
/*

	if (m_iSelectedSkipPhase[m_iCurPhase] == 0)
		CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_UNCHECKED);
	else if (m_iSelectedSkipPhase[m_iCurPhase] == 1)
		CheckDlgButton(IDC_GLIDE_APSPL_SKIPPHASECHK, BST_CHECKED);
	OnGlideAPSPlanSkipPhaseCheck();

	if (m_iSelectedValType[m_iCurPhase] == 0) {
		m_APSplitChangeVal.ResetContent();
		for (i=2; i<(m_iMaxPctChangeLimit+1); i++) {
			strChangeVal.Format("%d", i);
			m_APSplitChangeVal.AddString(strChangeVal);
		}
	}
	else if (m_iSelectedValType[m_iCurPhase] == 1) {
		m_APSplitChangeVal.ResetContent();
		for (i=2; i<(m_iMaxSecChangeLimit[m_iCurPhase]+1); i++) {
			strChangeVal.Format("%d", i);
			m_APSplitChangeVal.AddString(strChangeVal);
		}
	}

	m_APSplitChangeType.SetCurSel(m_iSelectedChangeType[m_iCurPhase]);
	m_APSplitChangeVal.SetCurSel(m_iSelectedVal[m_iCurPhase]);
	m_APSplitvalueType.SetCurSel(m_iSelectedValType[m_iCurPhase]);

	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
*/
}

void CGlideAPSplitDlg::OnSelchangeGlideAPSPlanValueType()
{
	int		i;
	CString	strChangeVal;

	if (m_APSplitvalueType.GetCurSel() == 0) {
		m_APSplitChangeVal.ResetContent();
		for (i=2; i<(m_iMaxPctChangeLimit+1); i++) {
			strChangeVal.Format("%d", i);
			m_APSplitChangeVal.AddString(strChangeVal);
		}
	}
	else if (m_APSplitvalueType.GetCurSel() == 1) {
		m_APSplitChangeVal.ResetContent();
		for (i=2; i<(m_iMaxSecChangeLimit[m_iCurPhase]+1); i++) {
			strChangeVal.Format("%d", i);
			m_APSplitChangeVal.AddString(strChangeVal);
		}
	}
	m_APSplitChangeVal.SetCurSel(m_iSelectedVal[m_iCurPhase]);

	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
}
// ------------------------------------------------------------------------- //
//       Generic Functions of the Active Phase Split Plan Dialog
// ------------------------------------------------------------------------- //
void CGlideAPSplitDlg::DoAction(CString sType, CString sCommand)
{
	// Load SiteID and Command List Index from sCommand
	int		i = 0, j = 0;

	char	szItem[20], szTemp[20];

	sprintf(szTemp, "%s", sCommand);
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_strSiteID.Format(szItem);

	i++;	j = 0;
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_iCmdIndex = atoi(szItem);

	// Load Work Mode from sType
	if (sType.Compare("PPAddEdit") == 0) {
		m_iWorkMode = 1;
		m_InitPlan();
		m_InitSelection();
	}
	else if (sType.Compare("PPViewEdit") == 0) {
		m_iWorkMode = 2;
		m_InitPlan();
		m_LoadSelection();
	}
	else if (sType.Compare("ImplementView") == 0) {
		m_iWorkMode = 3;
		m_InitPlan();
		m_LoadSelection();
	}
	else if (sType.Compare("OffLine") == 0) {
		m_iWorkMode = 4;
		m_DisableAllControl();
	}
	else {
		m_iWorkMode = 0;
		m_InitPlan();
		m_InitSelection();

		CheckStretchPhase(m_iCurPhaseTime[0]);
	}
}

BOOL CGlideAPSplitDlg::m_CheckUserInput()
{
	int	iInput;
	IWErrorMsgDlg	ErrMsgDlg;

	UpdateData(TRUE);

	iInput = atoi(m_APSplitLockTime);
	if (iInput < 1 || iInput > m_iMaxLock) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Lock Duration");
		ErrMsgDlg.m_sMsg.Format("Range for Lock Duration: 1 ~ %d.", m_iMaxLock);
		ErrMsgDlg.DoModal();
		return FALSE;
	}

	iInput = m_APSplitPhaseID.GetCurSel();
	if (iInput == -1) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Phase ID");
		ErrMsgDlg.m_sMsg.Format("Please select a valid Phase.");
		ErrMsgDlg.DoModal();
		return FALSE;
	}

	if (!IsDlgButtonChecked(IDC_GLIDE_APSPL_SKIPPHASECHK)) {
		iInput = m_APSplitChangeVal.GetCurSel();
		if (iInput == -1) {
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error in Change Value");
			ErrMsgDlg.m_sMsg.Format("Please select a valid Change Value.");
			ErrMsgDlg.DoModal();
			return FALSE;
		}
	}

	return	TRUE;
}

BOOL CGlideAPSplitDlg::m_ValidateUser()
{
	return TRUE;		//*YL*

	CFunctionControl	m_FunctionControl;
	CString				m_EqtZoneID;

	m_EqtZoneID = pApp->pGlideHandling->GetZoneIDBySiteID(atol(m_strSiteID));
	if (m_FunctionControl.IsZoneMatched(atoi(m_EqtZoneID)))
		return	TRUE;
	else {
		IWErrorMsgDlg	ErrMsgDlg;

		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("You do not have the permission to perform the selected operations!");
		ErrMsgDlg.DoModal();
		return	FALSE;
	}
}

void CGlideAPSplitDlg::m_AddPPCmdToBuffer(PPCommandStruct PPNewCmdString)
{
	// Re-arrangement of command sequence in buffer
	int i, iOriginalSize;
	CArray<PPCommandStruct, PPCommandStruct>	m_PPExchangeBuffer;

	// Load Details into Local buffer
	iOriginalSize = pApp->m_PPCmdDetail.GetSize();
	for (i=0; i<iOriginalSize; i++)
		m_PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);

	// Load New Details into Global buffer
	pApp->m_PPCmdDetail.RemoveAll();
	for (i=0; i<m_iCmdIndex; i++)
		pApp->m_PPCmdDetail.Add(m_PPExchangeBuffer[i]);
	pApp->m_PPCmdDetail.Add(PPNewCmdString);
	for (i=m_iCmdIndex; i<iOriginalSize; i++)
		pApp->m_PPCmdDetail.Add(m_PPExchangeBuffer[i]);

	// Re-number the Command ID
	for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
		pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

	// Clean up the local buffer
	m_PPExchangeBuffer.RemoveAll();
}

void CGlideAPSplitDlg::CheckStretchPhase(int iVal)
{
	// if = 0, does not allow change values
	if (iVal == 0)
	{
		m_sPhaseInfo = _T("stretch phase");
		m_sPhaseTimeUnit = _T("");
		m_APSplitChangeVal.SetCurSel(0);
		UpdateData(FALSE);

		//disable the buttons
		m_APSplitChangeType.EnableWindow(FALSE);
		m_APSplitChangeVal.EnableWindow(FALSE);

		GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(FALSE);
// 		//Newly added by Zhenbiao 
// 		//Operator is not supposed to change anything if stretch phase is "View/Edit"
// 		GetDlgItem(IDC_GLIDE_APSPL_PHASEID)->EnableWindow(FALSE);
// 		GetDlgItem(IDC_GLIDE_APSPL_LOCKDURATION)->EnableWindow(FALSE);
// 		GetDlgItem(IDC_GLIDE_APSPL_CHANGETYPE)->EnableWindow(FALSE);
// 		GetDlgItem(IDC_GLIDE_APSPL_CHANGEVAL)->EnableWindow(FALSE);
// 		GetDlgItem(IDC_GLIDE_APSPL_LOCK)->EnableWindow(FALSE);
// 		GetDlgItem(IDC_GLIDE_APSPL_UNLOCK)->EnableWindow(FALSE);

		return;
	}

	else if (iVal == 1)
	{
		m_sPhaseInfo = _T("skipped phase");
		m_sPhaseTimeUnit = _T("");
		UpdateData(FALSE);

		//disable the buttons
		m_APSplitChangeType.EnableWindow(FALSE);
		m_APSplitChangeVal.EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(FALSE);
		return;
	}

	//percentage.
	// if > 0, the value stands for the percentage.
	else //if (iVal > 0)
	{
		m_sPhaseInfo = _T("");
		m_sPhaseTimeUnit = _T("%");
		UpdateData(FALSE);

		CString strChangeVal;
		//enable the buttons
		m_APSplitChangeVal.ResetContent();
		m_APSplitChangeType.EnableWindow(TRUE);
		m_APSplitChangeVal.EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(TRUE);

		SetCurrentPhaseTime(Percentage);
		for (int i=m_iMinPctChangeLimit; i<(m_iMaxPctChangeLimit+1); i++) 
		{
			strChangeVal.Format("%d", i);
			m_APSplitChangeVal.AddString(strChangeVal);
		}

		m_APSplitChangeVal.SetCurSel(0);
	}

// 	else // if < 0, seconds,
// 	{
// 		m_sPhaseTimeUnit = _T("sec");
// 		m_sPhaseInfo = _T("");
// 		UpdateData(FALSE);
// 
// 		//enable the buttons
// 		m_APSplitChangeType.EnableWindow(TRUE);
// 		m_APSplitChangeVal.ResetContent();
// 		m_APSplitChangeVal.EnableWindow(TRUE);
// 		GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
// 		GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(TRUE);
// 
// 		SetCurrentPhaseTime(Second);
// 		//fill in the drop down list, 2~47 seconds.
// 		CString sTemp;
// 		for (int i=2; i<= 47; i++)
// 		{
// 			sTemp.Format("%d", i);
// 			m_APSplitChangeVal.AddString(sTemp);
// 		}
// 
// 		m_APSplitChangeVal.SetCurSel(0);
// 	}
}

void CGlideAPSplitDlg::SetCurrentPhaseTime(ASPhaseTime iVal)
{
	iCurVal = iVal;
}

ASPhaseTime CGlideAPSplitDlg::GetCurrentPhaseTime() const
{
	return iCurVal;
}

void CGlideAPSplitDlg::SetChangeVal(int iVal, int iPhase)
{
	int vTemp = 0;
	
	m_sPhaseInfo = _T("");
	m_sPhaseTimeUnit = _T("%");
	UpdateData(FALSE);
	
	//enable the buttons
	m_APSplitChangeType.EnableWindow(TRUE);
	m_APSplitChangeVal.EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_APSPL_CANCEL)->EnableWindow(TRUE);
	
	if (iVal<0)
		vTemp = iVal * (-1);
	else
		vTemp = iVal;
	
	//value expected from 2 to 4
	if ((!(vTemp<m_iMinPctChangeLimit))&&(!(vTemp>m_iMaxPctChangeLimit)))
		m_APSplitChangeVal.SetCurSel(vTemp-m_iMinPctChangeLimit);
	else
		m_APSplitChangeVal.SetCurSel(0);
	
	if (iVal<0)	
		m_APSplitChangeType.SetCurSel(1); //2 for decrease which is 1 for the combobox
	else		
		m_APSplitChangeType.SetCurSel(0); //1 for increase which is 0 for the combobox
}