// GlideCycTimeDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideCycTimeDlg.h"
#include "GlideHandling.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideCycTimeDlg dialog


CGlideCycTimeDlg::CGlideCycTimeDlg(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideCycTimeDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideCycTimeDlg)
	m_CycTimeLockTime = _T("");
	m_CycTimeCycLength = _T("");
	//}}AFX_DATA_INIT
}


void CGlideCycTimeDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideCycTimeDlg)
	DDX_Control(pDX, IDC_GLIDE_CYCT_PLANID, m_CycTimePlanID);
	DDX_Text(pDX, IDC_GLIDE_CYCT_LOCKDURATION, m_CycTimeLockTime);
	DDX_Text(pDX, IDC_GLIDE_CYCT_CYCLENGTH, m_CycTimeCycLength);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideCycTimeDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideCycTimeDlg)
	ON_BN_CLICKED(IDC_GLIDE_CYCT_APPLY, OnGlideCycTimeApply)
	ON_BN_CLICKED(IDC_GLIDE_CYCT_CANCEL, OnGlideCycTimeCancel)
	ON_CBN_SELCHANGE(IDC_GLIDE_CYCT_PLANID, OnSelchangeGlideCLPlanID)
	ON_BN_CLICKED(IDC_GLIDE_CYCT_SELPLANCHK, OnGlideCycTimeSelPlanCheck)
	ON_BN_CLICKED(IDC_GLIDE_CYCT_LOCK, OnGlideCycTimeLock)
	ON_BN_CLICKED(IDC_GLIDE_CYCT_UNLOCK, OnGlideCycTimeUnlock)
	ON_EN_CHANGE(IDC_GLIDE_CYCT_LOCKDURATION, OnChangeGlideCycTimeLockDuration)
	ON_EN_CHANGE(IDC_GLIDE_CYCT_CYCLENGTH, OnChangeGlideCycTimeCycLength)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideCycTimeDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions of the Cycle Time Plan Dialog
// ------------------------------------------------------------------------- //
BOOL CGlideCycTimeDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// Initialization of member variables
	m_bLock		= TRUE;
	m_iCurPlan	= 0;
	m_iCycTime	= 0;
	m_iLockTime	= 0;
	m_iMaxLock	= 60;
	m_strSiteID.Format("");

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CGlideCycTimeDlg::m_InitPlan()
{
	CString strPlanID;
	long	SiteID;
	// Initialize Plan ID entry
	SiteID = atol(m_strSiteID);
	if (m_GlideOIInterface.m_GetConfigCyclePlan(SiteID, m_CycPlanDetails) == 0) {
		m_CycTimePlanID.ResetContent();
		for (int i=0; i<m_CycPlanDetails.NumOfPlans; i++) {
			strPlanID.Format("%d", m_CycPlanDetails.PlanID[i]);
			m_CycTimePlanID.AddString(strPlanID);
		}
	}
	else {
		m_CycTimePlanID.ResetContent();
	}
	// Initialize Maximum Lock Time
	short	iLockTime;
	if (m_GlideOIInterface.m_GetConfigLockDuration(iLockTime) == 0)
		m_iMaxLock = iLockTime;
}

void CGlideCycTimeDlg::m_InitSelection()
{
	CheckRadioButton(IDC_GLIDE_CYCT_LOCK, IDC_GLIDE_CYCT_UNLOCK, IDC_GLIDE_CYCT_LOCK);
	CheckDlgButton(IDC_GLIDE_CYCT_SELPLANCHK, BST_UNCHECKED);

	GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);
}

void CGlideCycTimeDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan based on m_iCmdIndex
	// Load information from CIWApp

	// Load Cycle Length and Lock Time
	int		i = 0, j = 0, k = 0, iSelect, iSelPos = 0;
	char	szItem[20], szTemp[20];

	CString sTemp = pApp->m_PPCmdDetail[m_iCmdIndex].Cmd_String;
	if (GetIPStatus() == true)
	{
		sTemp.Replace("|", ",");
	}
	sprintf(szTemp, "%s", sTemp);

	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	iSelect = atoi(szItem);
	if ((iSelect > 0) && (iSelect < 17)) {
		CheckDlgButton(IDC_GLIDE_CYCT_SELPLANCHK, BST_CHECKED);
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);

		for (k=0; k<m_CycPlanDetails.NumOfPlans; k++) {
			if (m_CycPlanDetails.PlanID[k] == iSelect)	iSelPos = k;
		}
		m_CycTimePlanID.SetCurSel(iSelPos);
	}
	else {
		CheckDlgButton(IDC_GLIDE_CYCT_SELPLANCHK, BST_UNCHECKED);
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(TRUE);
		m_CycTimeCycLength.Format(szItem);
	}

	i++;	j = 0;
	while (szTemp[i] != '\0')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_CycTimeLockTime.Format(szItem);

	UpdateData(FALSE);

	// Enable / Disable controls according to Lock / Unlock selection
	if (pApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("CL") == 0) {
		CheckRadioButton(IDC_GLIDE_CYCT_LOCK, IDC_GLIDE_CYCT_UNLOCK, IDC_GLIDE_CYCT_LOCK);
		GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(TRUE);
	}
	else if (pApp->m_PPCmdDetail[m_iCmdIndex].Ctrl_Type.Compare("CCL") == 0) {
		CheckRadioButton(IDC_GLIDE_CYCT_LOCK, IDC_GLIDE_CYCT_UNLOCK, IDC_GLIDE_CYCT_UNLOCK);
		GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);
	}
	// Enable / Disable controls according to Work Mode
	if (m_iWorkMode == 2) {
		GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);
	}
	if (m_iWorkMode == 3) {
		GetDlgItem(IDC_GLIDE_CYCT_LOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_UNLOCK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(FALSE);
	}

	GetDlgItem(IDC_GLIDE_CYCT_CANCEL)->ShowWindow(SW_HIDE);
}

void CGlideCycTimeDlg::m_DisableAllControl() 
{
	GetDlgItem(IDC_GLIDE_CYCT_LOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_UNLOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);
	CheckDlgButton(IDC_GLIDE_CYCT_SELPLANCHK, BST_UNCHECKED);
	GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_CANCEL)->EnableWindow(FALSE);
}

// ------------------------------------------------------------------------- //
//       Implementation Functions for User Actions
// ------------------------------------------------------------------------- //
void CGlideCycTimeDlg::OnGlideCycTimeLock()
{
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(TRUE);
	if (IsDlgButtonChecked(IDC_GLIDE_CYCT_SELPLANCHK)) {
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);
	}
	else {
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(TRUE);
	}
}

void CGlideCycTimeDlg::OnGlideCycTimeUnlock()
{
	m_CycTimeLockTime.Format("");
	m_CycTimePlanID.SetCurSel(0);
	m_CycTimeCycLength.Format("");
	CheckDlgButton(IDC_GLIDE_CYCT_SELPLANCHK, BST_UNCHECKED);
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);	
	GetDlgItem(IDC_GLIDE_CYCT_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_SELPLANCHK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);
}

void CGlideCycTimeDlg::OnChangeGlideCycTimeLockDuration() 
{
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);	
}

void CGlideCycTimeDlg::OnChangeGlideCycTimeCycLength() 
{
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);
}

void CGlideCycTimeDlg::OnGlideCycTimeSelPlanCheck() 
{
	if (IsDlgButtonChecked(IDC_GLIDE_CYCT_SELPLANCHK)) {
		UpdateData(TRUE);
		m_CycTimePlanID.SetCurSel(0);
		m_CycTimeCycLength.Format("");
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(TRUE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(FALSE);
	}
	else {
		GetDlgItem(IDC_GLIDE_CYCT_PLANID)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_CYCT_CYCLENGTH)->EnableWindow(TRUE);
	}
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);
}

void CGlideCycTimeDlg::OnSelchangeGlideCLPlanID() 
{
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(TRUE);
}

void CGlideCycTimeDlg::OnGlideCycTimeApply() 
{
	if (IsDlgButtonChecked(IDC_GLIDE_CYCT_LOCK) == 1)
		m_bLock = TRUE;
	else if (IsDlgButtonChecked(IDC_GLIDE_CYCT_UNLOCK) == 1)
		m_bLock = FALSE;

	// Load in the selected items
	UpdateData(TRUE);
	long lSiteID	= atol(m_strSiteID);

	CString	strPlanSel;
	int nRes(-1);
	m_CycTimePlanID.GetWindowText(strPlanSel);
	m_iCurPlan		= atoi(strPlanSel);
	if (IsDlgButtonChecked(IDC_GLIDE_CYCT_SELPLANCHK))
		m_iCycTime	= m_iCurPlan;
	else
		m_iCycTime	= atoi(m_CycTimeCycLength);
	m_iLockTime		= atoi(m_CycTimeLockTime);

	if (m_bLock) {
		if (m_CheckUserInput()) {
			if (m_iWorkMode == 0) {		// Call OI to set Plan
				// Validation of Operator's privilege
				if (!m_ValidateUser()) {
					return;
				}

				nRes = m_GlideOIInterface.m_SetCycleTime(lSiteID, (short)m_iCycTime, (short)m_iLockTime);
				if ( nRes != 0) {

					ShowErrorMsg(nRes);
				}
			}
			else if (m_iWorkMode == 1) {// Add to PP
				m_PPCmdString.Cmd_ID = 0;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("CL");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%d,%d", m_iCycTime, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				m_AddPPCmdToBuffer(m_PPCmdString);
			}
			else if (m_iWorkMode == 2) {// Modify contents in PP
				m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
				m_PPCmdString.Sys_ID.Format("GL");
				m_PPCmdString.Ctrl_Type.Format("CL");
				m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
				m_PPCmdString.Cmd_String.Format("%d,%d", m_iCycTime, m_iLockTime);
				m_PPCmdString.Confirm = 0;
				pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
			}
		}
		else {
			return;
		}
	}
	else {
		if (m_iWorkMode == 0) {			// Call OI to set Plan
			// Validation of Operator's privilege
			if (!m_ValidateUser()) {
				return;
			}
			
			nRes = m_GlideOIInterface.m_ClearCycleTimeLock(lSiteID);
			if (nRes != 0) {
				ShowErrorMsg(nRes);
			}
		}
		else if (m_iWorkMode == 1) {	// Add to PP
			m_PPCmdString.Cmd_ID = 0;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CCL");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%d,%d", 0, 0);
			m_PPCmdString.Confirm = 0;
			m_AddPPCmdToBuffer(m_PPCmdString);
		}
		else if (m_iWorkMode == 2) {	// Modify contents in PP
			m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("CCL");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);
			m_PPCmdString.Cmd_String.Format("%d,%d", 0, 0);
			m_PPCmdString.Confirm = 0;
			pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
		}
	}
	GetDlgItem(IDC_GLIDE_CYCT_APPLY)->EnableWindow(FALSE);
}

void CGlideCycTimeDlg::OnGlideCycTimeCancel() 
{
	m_InitSelection();
	m_CycTimeCycLength.Format("");
	m_CycTimeLockTime.Format("");
	UpdateData(FALSE);
}

// ------------------------------------------------------------------------- //
//       Generic Functions of the Cycle Time Plan Dialog
// ------------------------------------------------------------------------- //
void CGlideCycTimeDlg::DoAction(CString sType, CString sCommand)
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

BOOL CGlideCycTimeDlg::m_CheckUserInput()
{
	int	iInput;
	IWErrorMsgDlg	ErrMsgDlg;
	
	UpdateData(TRUE);

	iInput = atoi(m_CycTimeLockTime);
	if (iInput < 1 || iInput > m_iMaxLock) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Lock Duration");
		ErrMsgDlg.m_sMsg.Format("Range for Lock Duration: 1 ~ %d.", m_iMaxLock);
		ErrMsgDlg.DoModal();
		return FALSE;
	}

	if (IsDlgButtonChecked(IDC_GLIDE_CYCT_SELPLANCHK)) {
		iInput = m_CycTimePlanID.GetCurSel();
		if (iInput == -1) {
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error in Cycle Plan");
			ErrMsgDlg.m_sMsg.Format("Please select a Plan ID.");
			ErrMsgDlg.DoModal();
			return FALSE;
		}
	}
	else {
		iInput = atoi(m_CycTimeCycLength);
		if (iInput < 20 || iInput > 240) {
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error in Cycle Length");
			ErrMsgDlg.m_sMsg.Format("Range for Cycle Length: 20 ~ 240.");
			ErrMsgDlg.DoModal();
			return FALSE;
		}
	}
	return	TRUE;
}

BOOL CGlideCycTimeDlg::m_ValidateUser()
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

void CGlideCycTimeDlg::m_AddPPCmdToBuffer(PPCommandStruct PPNewCmdString)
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
void CGlideCycTimeDlg::ShowErrorMsg(int nRes)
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
			sMsgStr = "Invalid cycle time";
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
