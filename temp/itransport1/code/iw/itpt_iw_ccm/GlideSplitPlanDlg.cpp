// GlideSplitPlanDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideSplitPlanDlg.h"
#include "GlideHandling.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideSplitPlanDlg dialog


CGlideSplitPlanDlg::CGlideSplitPlanDlg(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideSplitPlanDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideSplitPlanDlg)
	m_SplitPlanLockTime = _T("");
	//}}AFX_DATA_INIT
}


void CGlideSplitPlanDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideSplitPlanDlg)
	DDX_Control(pDX, IDC_GLIDE_SPLITPL_PLANID, m_SplitPlanID);
	DDX_Text(pDX, IDC_GLIDE_SPLITPL_LOCKDURATION, m_SplitPlanLockTime);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideSplitPlanDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideSplitPlanDlg)
	ON_BN_CLICKED(IDC_GLIDE_SPLITPL_APPLY, OnGlideSplitPlanApply)
	ON_BN_CLICKED(IDC_GLIDE_SPLITPL_CANCEL, OnGlideSplitPlanCancel)
	ON_BN_CLICKED(IDC_GLIDE_SPLITPL_SELPLANCHK, OnGlideSplitPlanSelPlanCheck)
	ON_BN_CLICKED(IDC_GLIDE_SPLITPL_LOCK, OnGlideSplitPlanLock)
	ON_BN_CLICKED(IDC_GLIDE_SPLITPL_UNLOCK, OnGlideSplitPlanUnlock)
	ON_EN_CHANGE(IDC_GLIDE_SPLITPL_LOCKDURATION, OnChangeGlideSplitPlanLockDuration)
	ON_CBN_SELCHANGE(IDC_GLIDE_SPLITPL_PLANID, OnSelchangeGlideSplitPlanID)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideSplitPlanDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions of the Split Plan Dialog
// ------------------------------------------------------------------------- //
BOOL CGlideSplitPlanDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// Initialization of member variables
	m_bLock		= TRUE;
	m_iCurPlan	= 0;
	m_iLockTime	= 0;
	m_iMaxLock	= 60;
	m_strSiteID.Format("");

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CGlideSplitPlanDlg::m_InitPlan()
{
	//AfxMessageBox("m_InitPlan() starts");
	CString strPlanID;
	long	SiteID;
	// Initialize Plan ID entry
	SiteID = atol(m_strSiteID);
	if (m_GlideOIInterface.m_GetConfigSplitPlan(SiteID, m_SpPlanDetails) == 0) {
		m_SplitPlanID.ResetContent();
		for (int i=0; i<m_SpPlanDetails.NumOfPlans; i++) {
			strPlanID.Format("%d", m_SpPlanDetails.PlanID[i]);
			m_SplitPlanID.AddString(strPlanID);
		}
	}
	else {
		m_SplitPlanID.ResetContent();
	}
	// Initialize Maximum Lock Time
	short	iLockTime;
	if (m_GlideOIInterface.m_GetConfigLockDuration(iLockTime) == 0)
		m_iMaxLock = iLockTime;
	//AfxMessageBox("m_InitPlan() ends");
}

void CGlideSplitPlanDlg::m_InitSelection()
{
	CheckRadioButton(IDC_GLIDE_SPLITPL_LOCK, IDC_GLIDE_SPLITPL_UNLOCK, IDC_GLIDE_SPLITPL_LOCK);
	CheckDlgButton(IDC_GLIDE_SPLITPL_SELPLANCHK, BST_UNCHECKED);

	GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_HIDE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->SetWindowText("Active Split Plan");
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
}

void CGlideSplitPlanDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan based on m_iCmdIndex
	// Load information from CIWApp
	int		i = 0, j = 0, k = 0, iSelect = 0;
	char	szItem[20], szTemp[20];

	// Set Plan ID (if any) and Lock Time
	CString sTemp = pApp->m_PPCmdDetail[m_iCmdIndex].Cmd_String;
	if (GetIPStatus() == true)
	{
		sTemp.Replace("|", ",");
	}
	sprintf(szTemp, "%s", sTemp);

	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	for (k=0; k<m_SpPlanDetails.NumOfPlans; k++) {
		if (m_SpPlanDetails.PlanID[k] == atoi(szItem))	iSelect = k;
	}
	if (iSelect > 0) {
		CheckDlgButton(IDC_GLIDE_SPLITPL_SELPLANCHK, BST_CHECKED);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_HIDE);
		m_SplitPlanID.SetCurSel(iSelect);
	}
	else if (iSelect == 0) {
		CheckDlgButton(IDC_GLIDE_SPLITPL_SELPLANCHK, BST_UNCHECKED);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->SetWindowText("Active Split Plan");
	}

	i++;	j = 0;
	while (szTemp[i] != '\0')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_SplitPlanLockTime.Format(szItem);

	UpdateData(FALSE);

	// Enable / Disable controls according to Lock / Unlock selection
	if (pApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("SP") == 0) {
		CheckRadioButton(IDC_GLIDE_SPLITPL_LOCK, IDC_GLIDE_SPLITPL_UNLOCK, IDC_GLIDE_SPLITPL_LOCK);
		GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(TRUE);
	}
	else if (pApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("CSP") == 0) {
		CheckRadioButton(IDC_GLIDE_SPLITPL_LOCK, IDC_GLIDE_SPLITPL_UNLOCK, IDC_GLIDE_SPLITPL_UNLOCK);
		GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->EnableWindow(FALSE);
	}
	// Enable / Disable controls according to Work Mode
	if (m_iWorkMode == 2) {
		GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
	}
	else if (m_iWorkMode == 3) {
		GetDlgItem(IDC_GLIDE_SPLITPL_LOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_UNLOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(FALSE);
	}
	GetDlgItem(IDC_GLIDE_SPLITPL_CANCEL)->ShowWindow(SW_HIDE);
}

void CGlideSplitPlanDlg::m_DisableAllControl() 
{
	GetDlgItem(IDC_GLIDE_SPLITPL_LOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_UNLOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_CANCEL)->EnableWindow(FALSE);
}

// ------------------------------------------------------------------------- //
//       Implementation Functions for User Actions
// ------------------------------------------------------------------------- //
void CGlideSplitPlanDlg::OnGlideSplitPlanLock() 
{
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(TRUE);
	if (IsDlgButtonChecked(IDC_GLIDE_SPLITPL_SELPLANCHK)) {
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_HIDE);
	}
	else {
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->SetWindowText("Active Split Plan");
	}
}

void CGlideSplitPlanDlg::OnGlideSplitPlanUnlock() 
{
	m_SplitPlanLockTime.Format("");
	m_SplitPlanID.SetCurSel(0);
	CheckDlgButton(IDC_GLIDE_SPLITPL_SELPLANCHK, BST_UNCHECKED);
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_SPLITPL_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_SELPLANCHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_HIDE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->SetWindowText("");
}

void CGlideSplitPlanDlg::OnChangeGlideSplitPlanLockDuration() 
{
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
}

void CGlideSplitPlanDlg::OnSelchangeGlideSplitPlanID() 
{
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
}

void CGlideSplitPlanDlg::OnGlideSplitPlanSelPlanCheck() 
{
	if (IsDlgButtonChecked(IDC_GLIDE_SPLITPL_SELPLANCHK)) {
		UpdateData(TRUE);
		m_SplitPlanID.SetCurSel(0);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_HIDE);
	}
	else {
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_GLIDE_SPLITPL_PLAN_DESC)->SetWindowText("Active Split Plan");
	}
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(TRUE);
}

void CGlideSplitPlanDlg::OnGlideSplitPlanApply() 
{
	int nRes(-1);
	if (IsDlgButtonChecked(IDC_GLIDE_SPLITPL_LOCK) == 1)
		m_bLock = TRUE;
	else if (IsDlgButtonChecked(IDC_GLIDE_SPLITPL_UNLOCK) == 1)
		m_bLock = FALSE;

	// Load in the selected items
	UpdateData(TRUE);
	long lSiteID	= atol(m_strSiteID);
	int	iPlanSelected = 0;
	if (IsDlgButtonChecked(IDC_GLIDE_SPLITPL_SELPLANCHK)) {
		iPlanSelected = m_SplitPlanID.GetCurSel();
		if (iPlanSelected > -1)	m_iCurPlan = m_SpPlanDetails.PlanID[iPlanSelected];
		else					m_iCurPlan = 0;
	}
	else
		m_iCurPlan	= 0;
	m_iLockTime		= atoi(m_SplitPlanLockTime);

	if (m_bLock) {
		if (m_CheckUserInput()) {
			if (m_iWorkMode == 0) {		// call OI to set Plan
				// Validation of Operator's privilege
				if (!m_ValidateUser()) {
					return;
				}

				nRes = m_GlideOIInterface.m_SetSplitPlan(lSiteID, (short)m_iCurPlan, (short)m_iLockTime);
				
				if (nRes != 0) {

					ShowErrorMsg(nRes);
				}
			}
			else if (m_iWorkMode == 1) {// Add to PP
				m_PPCmdString.Cmd_ID = 0;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("SP");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%d,%d", m_iCurPlan, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				m_AddPPCmdToBuffer(m_PPCmdString);
			}
			else if (m_iWorkMode == 2) {// Modify contents in PP
				m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("SP");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%d,%d", m_iCurPlan, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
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

			nRes = m_GlideOIInterface.m_ClearSplitPlanLock(lSiteID);
			if (nRes != 0) {
				ShowErrorMsg(nRes);
			}
		}
		else if (m_iWorkMode == 1) {	// Add to PP
			m_PPCmdString.Cmd_ID = 0;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CSP");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%d,%d", 0, 0);
			m_PPCmdString.Confirm = 0;
			m_AddPPCmdToBuffer(m_PPCmdString);
		}
		else if (m_iWorkMode == 2) {	// Modify contents in PP
			m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CSP");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%d,%d", 0, 0);
			m_PPCmdString.Confirm = 0;
			pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
		}
	}
	GetDlgItem(IDC_GLIDE_SPLITPL_APPLY)->EnableWindow(FALSE);
}

void CGlideSplitPlanDlg::OnGlideSplitPlanCancel() 
{
	m_InitSelection();
	m_SplitPlanLockTime.Format("");
	UpdateData(FALSE);
}

// ------------------------------------------------------------------------- //
//       Generic Functions of the Split Plan Dialog
// ------------------------------------------------------------------------- //
void CGlideSplitPlanDlg::DoAction(CString sType, CString sCommand)
{
	//AfxMessageBox("CGlideSplitPlanDlg::DoAction() starts. sType = " + sType + " sCommand = " + sCommand);
	// Load SiteID and Command List Index from sCommand
	CString sTemp = sCommand;

	int nPos = sTemp.Find("|");
	if (nPos == -1)
	{
		AfxMessageBox("CGlideSplitPlanDlg::DoAction() - Invalid command: " + sCommand);
		return;
	}
	m_strSiteID  = sTemp.Left(nPos);
	sTemp = sTemp.Right(sTemp.GetLength()-nPos-1);

	nPos = sTemp.Find("|");
	if (nPos == -1)
	{
		AfxMessageBox("CGlideSplitPlanDlg::DoAction() - Invalid command: " + sCommand);
		return;
	}
	m_iCmdIndex = atoi(sTemp.Left(nPos));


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
	//AfxMessageBox("CGlideSplitPlanDlg::DoAction() ends");
}

BOOL CGlideSplitPlanDlg::m_CheckUserInput()
{
	int	iInput;
	IWErrorMsgDlg	ErrMsgDlg;
	
	UpdateData(TRUE);

	iInput = atoi(m_SplitPlanLockTime);
	if (iInput < 1 || iInput > m_iMaxLock) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Lock Duration");
		ErrMsgDlg.m_sMsg.Format("Range for Lock Duration: 1 ~ %d.", m_iMaxLock);
		ErrMsgDlg.DoModal();
		return FALSE;
	}

	if (IsDlgButtonChecked(IDC_GLIDE_SPLITPL_SELPLANCHK)) {
		iInput = m_SplitPlanID.GetCurSel();
		if (iInput == -1) {
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error in Split Plan");
			ErrMsgDlg.m_sMsg.Format("Please select a Plan ID.");
			ErrMsgDlg.DoModal();
			return FALSE;
		}
	}

	return	TRUE;
}

BOOL CGlideSplitPlanDlg::m_ValidateUser()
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

void CGlideSplitPlanDlg::m_AddPPCmdToBuffer(PPCommandStruct PPNewCmdString)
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

/*
void CGlideSplitPlanDlg::ShowErrorMsg(int nRes)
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
			sMsgStr = "Invalid split plan";
			break;
		case 6:
			sMsgStr = "Invalid lock time";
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
