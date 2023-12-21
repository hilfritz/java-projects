// GlideLinkPlanDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideLinkPlanDlg.h"
#include "GlideHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideLinkPlanDlg dialog


CGlideLinkPlanDlg::CGlideLinkPlanDlg(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideLinkPlanDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideLinkPlanDlg)
	m_LinkPlanTimeLock = _T("");
	//}}AFX_DATA_INIT
}


void CGlideLinkPlanDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideLinkPlanDlg)
	DDX_Control(pDX, IDC_GLIDE_LNKPL_PLANID, m_LinkPlanID);
	DDX_Text(pDX, IDC_GLIDE_LNKPL_LOCKDURATION, m_LinkPlanTimeLock);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideLinkPlanDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideLinkPlanDlg)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_APPLY, OnGlideLinkPlanApply)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_CANCEL, OnGlideLinkPlanCancel)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_SELPLANCHK, OnGlideLinkPlanSelPlanCheck)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_LOCK, OnGlideLinkPlanLock)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_UNLOCK, OnGlideLinkPlanUnlock)
	ON_EN_CHANGE(IDC_GLIDE_LNKPL_LOCKDURATION, OnChangeGlideLinkPlanLockDuration)
	ON_CBN_SELCHANGE(IDC_GLIDE_LNKPL_PLANID, OnSelchangeGlideLinkPlanID)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_ADAPTIVE, OnGlideLinkPlanAdaptive)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_LOWCL, OnGlideLinkPlanLowCL)
	ON_BN_CLICKED(IDC_GLIDE_LNKPL_HIGHCL, OnGlideLinkPlanHighCL)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideLinkPlanDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions of the Link Plan Dialog
// ------------------------------------------------------------------------- //
BOOL CGlideLinkPlanDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// Initialization of member variables
	m_bLock		= TRUE;
	m_iCurPlan	= 0;
	m_iCurMode	= 0;
	m_iLockTime	= 0;
	m_iMaxLock	= 60;
	m_strSiteID.Format("");

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CGlideLinkPlanDlg::m_InitPlan()
{
	CString strPlanID;
	int i;
	long	SiteID;
	// Initialize Plan ID entry
	SiteID = atol(m_strSiteID);
	if (m_GlideOIInterface.m_GetConfigLinkPlan(SiteID, m_LinkPlanDetails) == 0) {
		m_LinkPlanID.ResetContent();
		for (i=0; i<m_LinkPlanDetails.NumOfPlans; i++) {
			strPlanID.Format("%d", m_LinkPlanDetails.PlanID[i]);
			m_LinkPlanID.AddString(strPlanID);
		}
	}
	else {
		m_LinkPlanID.ResetContent();
	}
	// Initialize Maximum Lock Time
	short	iLockTime;
	if (m_GlideOIInterface.m_GetConfigLockDuration(iLockTime) == 0)
		m_iMaxLock = iLockTime;
}

void CGlideLinkPlanDlg::m_InitSelection()
{

	CheckRadioButton(IDC_GLIDE_LNKPL_LOCK, IDC_GLIDE_LNKPL_UNLOCK, IDC_GLIDE_LNKPL_LOCK);
	CheckDlgButton(IDC_GLIDE_LNKPL_SELPLANCHK, BST_UNCHECKED);
	CheckRadioButton(IDC_GLIDE_LNKPL_ADAPTIVE, IDC_GLIDE_LNKPL_HIGHCL, IDC_GLIDE_LNKPL_ADAPTIVE);

	GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_HIDE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->SetWindowText("Active Link Plan");
	GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan based on m_iCmdIndex
	// Load information from CIWApp
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	int		i = 0, j = 0, k = 0, iSelect = 0, iModeSelect;
	char	szItem[20], szTemp[20];

	// Set Plan ID (if any), Mode and Lock Time
	// if this is a AP, do some type conversion here

	CString sTemp = pIWApp->m_PPCmdDetail[m_iCmdIndex].Cmd_String;
	if (GetIPStatus() == true)
	{
		sTemp.Replace("|", ",");
	}
	sprintf(szTemp, "%s", sTemp);
	
	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	for (k=0; k<m_LinkPlanDetails.NumOfPlans; k++) {
		if (m_LinkPlanDetails.PlanID[k] == atoi(szItem))	iSelect = k;
	}
	if (iSelect > 0) {
		CheckDlgButton(IDC_GLIDE_LNKPL_SELPLANCHK, BST_CHECKED);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_HIDE);
		m_LinkPlanID.SetCurSel(iSelect);
	}
	else if (iSelect == 0) {
		CheckDlgButton(IDC_GLIDE_OFFPL_SELPLANCHK, BST_UNCHECKED);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->SetWindowText("Active Link Plan");
	}

	i++;	j = 0;
	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	iModeSelect = atoi(szItem);
	if (iModeSelect == 0)
		CheckRadioButton(IDC_GLIDE_LNKPL_ADAPTIVE, IDC_GLIDE_LNKPL_HIGHCL, IDC_GLIDE_LNKPL_ADAPTIVE);
	else if (iModeSelect == 1)
		CheckRadioButton(IDC_GLIDE_LNKPL_ADAPTIVE, IDC_GLIDE_LNKPL_HIGHCL, IDC_GLIDE_LNKPL_LOWCL);
	else if (iModeSelect == 2)
		CheckRadioButton(IDC_GLIDE_LNKPL_ADAPTIVE, IDC_GLIDE_LNKPL_HIGHCL, IDC_GLIDE_LNKPL_HIGHCL);

	i++;	j = 0;
	while (szTemp[i] != '\0')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_LinkPlanTimeLock.Format(szItem);

	UpdateData(FALSE);

	// Enable / Disable controls according to Lock / Unlock selection
	if (pIWApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("LP") == 0) {
		CheckRadioButton(IDC_GLIDE_LNKPL_LOCK, IDC_GLIDE_LNKPL_UNLOCK, IDC_GLIDE_LNKPL_LOCK);
		GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(TRUE);
	}
	else if (pIWApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("CLP") == 0) {
		CheckRadioButton(IDC_GLIDE_LNKPL_LOCK, IDC_GLIDE_LNKPL_UNLOCK, IDC_GLIDE_LNKPL_UNLOCK);
		GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(FALSE);
	}
	// Enable / Disable controls according to Work Mode
	if (m_iWorkMode == 2) {
		GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
	}
	else if (m_iWorkMode == 3) {
		GetDlgItem(IDC_GLIDE_LNKPL_LOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_UNLOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(FALSE);
	}
	GetDlgItem(IDC_GLIDE_LNKPL_CANCEL)->ShowWindow(SW_HIDE);
}

void CGlideLinkPlanDlg::m_DisableAllControl() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_LOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_UNLOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_CANCEL)->EnableWindow(FALSE);
}

// ------------------------------------------------------------------------- //
//       Implementation Functions for User Actions
// ------------------------------------------------------------------------- //
void CGlideLinkPlanDlg::OnGlideLinkPlanLock() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(TRUE);
	if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_SELPLANCHK)) {
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_HIDE);
	}
	else {
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->SetWindowText("Active Link Plan");
	}
}

void CGlideLinkPlanDlg::OnGlideLinkPlanUnlock() 
{
	m_LinkPlanTimeLock.Format("");
	m_LinkPlanID.SetCurSel(0);
	CheckDlgButton(IDC_GLIDE_LNKPL_SELPLANCHK, BST_UNCHECKED);
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_SELPLANCHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_HIDE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->SetWindowText("");
	GetDlgItem(IDC_GLIDE_LNKPL_ADAPTIVE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_HIGHCL)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_LOWCL)->EnableWindow(FALSE);
}

void CGlideLinkPlanDlg::OnChangeGlideLinkPlanLockDuration() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::OnSelchangeGlideLinkPlanID() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::OnGlideLinkPlanAdaptive() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::OnGlideLinkPlanLowCL() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::OnGlideLinkPlanHighCL() 
{
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::OnGlideLinkPlanSelPlanCheck() 
{
	if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_SELPLANCHK)) {
		UpdateData(TRUE);
		m_LinkPlanID.SetCurSel(0);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_HIDE);
	}
	else {
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_LNKPL_PLAN_DESC)->SetWindowText("Active Link Plan");
	}
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(TRUE);
}

void CGlideLinkPlanDlg::OnGlideLinkPlanApply() 
{
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	int nRes(-1);

	if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_LOCK) == 1)
		m_bLock = TRUE;
	else if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_UNLOCK) == 1)
		m_bLock = FALSE;

	// Load in the selected items
	UpdateData(TRUE);
	long lSiteID	= atol(m_strSiteID);

	int	iPlanSelected = 0;
	if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_SELPLANCHK)) {
		iPlanSelected = m_LinkPlanID.GetCurSel();
		if (iPlanSelected > -1)	m_iCurPlan = m_LinkPlanDetails.PlanID[iPlanSelected];
		else					m_iCurPlan = 0;
	}
	else
		m_iCurPlan	= 0;
	m_iLockTime		= atoi(m_LinkPlanTimeLock);

	if (m_bLock) {
		if (m_CheckUserInput()) {
			if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_ADAPTIVE) == 1)
				m_iCurMode = 0;
			else if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_LOWCL) == 1)
				m_iCurMode = 1;
			else if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_HIGHCL) == 1)
				m_iCurMode = 2;

			if (m_iWorkMode == 0) {		// call OI to set Plan
				// Validation of Operator's privilege
				if (!m_ValidateUser()) {
					return;
				}

				nRes = m_GlideOIInterface.m_SetLinkPlan(lSiteID, (short)m_iCurPlan, (short)m_iLockTime, (short)m_iCurMode);
				if ( nRes != 0) {
					ShowErrorMsg(nRes);
				}
			}
			else if (m_iWorkMode == 1) {// Add to PP
				m_PPCmdString.Cmd_ID = 0;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("LP");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%d,%d,%d", m_iCurPlan, m_iCurMode, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				m_AddPPCmdToBuffer(m_PPCmdString);
			}
			else if (m_iWorkMode == 2) {// Modify contents in PP
				m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("LP");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%d,%d,%d", m_iCurPlan, m_iCurMode, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				pIWApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
			}
		}
		else {
			return;
		}
	}
	else {
		if (m_iWorkMode == 0) {			// call OI to set Plan
			// Validation of Operator's privilege
			if (!m_ValidateUser()) {
				return;
			}

			nRes = m_GlideOIInterface.m_ClearLinkPlanLock(lSiteID);
			if (nRes != 0) {
				ShowErrorMsg(nRes);
			}
		}
		else if (m_iWorkMode == 1) {	// Add to PP
			m_PPCmdString.Cmd_ID = 0;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CLP");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%d,%d,%d", 0, 0, 0);
			m_PPCmdString.Confirm = 0;
			m_AddPPCmdToBuffer(m_PPCmdString);
		}
		else if (m_iWorkMode == 2) {	// Modify contents in PP
			m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CLP");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%d,%d,%d", 0, 0, 0);
			m_PPCmdString.Confirm = 0;
			pIWApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
		}
	}
	GetDlgItem(IDC_GLIDE_LNKPL_APPLY)->EnableWindow(FALSE);
}

void CGlideLinkPlanDlg::OnGlideLinkPlanCancel() 
{
	m_InitSelection();
	m_LinkPlanTimeLock.Format("");
	UpdateData(FALSE);
}

// ------------------------------------------------------------------------- //
//       Generic Functions of the Link Plan Dialog
// ------------------------------------------------------------------------- //
void CGlideLinkPlanDlg::DoAction(CString sType, CString sCommand)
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
	}
}

BOOL CGlideLinkPlanDlg::m_CheckUserInput()
{
	int	iInput;
	IWErrorMsgDlg	ErrMsgDlg;
	
	UpdateData(TRUE);

	iInput = atoi(m_LinkPlanTimeLock);
	if (iInput < 1 || iInput > m_iMaxLock) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Lock Duration");
		ErrMsgDlg.m_sMsg.Format("Range for Lock Duration: 1 ~ %d.", m_iMaxLock);
		ErrMsgDlg.DoModal();
		return FALSE;
	}

	if (IsDlgButtonChecked(IDC_GLIDE_LNKPL_SELPLANCHK)) {
		iInput = m_LinkPlanID.GetCurSel();
		if (iInput == -1) {
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error in Link Plan");
			ErrMsgDlg.m_sMsg.Format("Please select a Plan ID.");
			ErrMsgDlg.DoModal();
			return FALSE;
		}
	}

	return	TRUE;
}

BOOL CGlideLinkPlanDlg::m_ValidateUser()
{
	return TRUE;		//*YL*

	CFunctionControl	m_FunctionControl;
	CString				m_EqtZoneID;
	CIWApp				*pIWApp = (CIWApp*) AfxGetApp();

	m_EqtZoneID = pIWApp->pGlideHandling->GetZoneIDBySiteID(atol(m_strSiteID));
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

void CGlideLinkPlanDlg::m_AddPPCmdToBuffer(PPCommandStruct PPNewCmdString)
{
	// Re-arrangement of command sequence in buffer
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	int i, iOriginalSize;
	CArray<PPCommandStruct, PPCommandStruct>	m_PPExchangeBuffer;

	// Load Details into Local buffer
	iOriginalSize = pIWApp->m_PPCmdDetail.GetSize();
	for (i=0; i<iOriginalSize; i++)
		m_PPExchangeBuffer.Add(pIWApp->m_PPCmdDetail[i]);

	// Load New Details into Global buffer
	pIWApp->m_PPCmdDetail.RemoveAll();
	for (i=0; i<m_iCmdIndex; i++)
		pIWApp->m_PPCmdDetail.Add(m_PPExchangeBuffer[i]);
	pIWApp->m_PPCmdDetail.Add(PPNewCmdString);
	for (i=m_iCmdIndex; i<iOriginalSize; i++)
		pIWApp->m_PPCmdDetail.Add(m_PPExchangeBuffer[i]);

	// Re-number the Command ID
	for (i=0; i<pIWApp->m_PPCmdDetail.GetSize(); i++)
		pIWApp->m_PPCmdDetail[i].Cmd_ID = i+1;

	// Clean up the local buffer
	m_PPExchangeBuffer.RemoveAll();
}

/*
void CGlideLinkPlanDlg::ShowErrorMsg(int nRes)
{
	CString sMsgStr;
	switch(nRes)
	{
		case 0:
			sMsgStr = "Success";
			break;
		case 3:
			sMsgStr = "Site ID not found";
			break;
		case 4:
			sMsgStr = "Insufficient user privilege";
			break;
		case 5:
			sMsgStr = "Invalid link plan";
			break;
		case 6:
			sMsgStr = "Invalid lock time";
			break;

		case 7:
			sMsgStr = "Invalid offset";
			break;
		case 9:
			sMsgStr = "Undefined error";
			break;

		case 32764:
			sMsgStr = "Time out";
			break;
	}
	
	IWErrorMsgDlg	ErrMsgDlg;
	ErrMsgDlg.nType = 1;
	ErrMsgDlg.m_sTitle.Format("Error");
	ErrMsgDlg.m_sMsg.Format(",error in sending GLIDE command!");
	ErrMsgDlg.m_sMsg = sMsgStr +ErrMsgDlg.m_sMsg;
	ErrMsgDlg.DoModal();
}
*/
