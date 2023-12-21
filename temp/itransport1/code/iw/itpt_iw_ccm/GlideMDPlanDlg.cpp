// GlideMDPlanDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideMDPlanDlg.h"
#include "GlideHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideMDPlanDlg dialog


CGlideMDPlanDlg::CGlideMDPlanDlg(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideMDPlanDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideMDPlanDlg)
	m_MDLockTime = _T("");
	//}}AFX_DATA_INIT
}


void CGlideMDPlanDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideMDPlanDlg)
	DDX_Text(pDX, IDC_GLIDE_MDPLAN_LOCKDURATION, m_MDLockTime);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideMDPlanDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideMDPlanDlg)
	ON_BN_CLICKED(IDC_GLIDE_MDPLAN_APPLY, OnGlideMDPlanApply)
	ON_BN_CLICKED(IDC_GLIDE_MDPLAN_CANCEL, OnGlideMDPlanCancel)
	ON_BN_CLICKED(IDC_GLIDE_MDPLAN_LOCK, OnGlideMDPlanLock)
	ON_BN_CLICKED(IDC_GLIDE_MDPLAN_UNLOCK, OnGlideMDPlanUnlock)
	ON_EN_CHANGE(IDC_GLIDE_MDPLAN_LOCKDURATION, OnChangeGlideMDPlanLockDuration)
	ON_BN_CLICKED(IDC_GLIDE_MDPLAN_MARRIAGE, OnGlideMDPlanMarriage)
	ON_BN_CLICKED(IDC_GLIDE_MDPLAN_DIVORCE, OnGlideMDPlanDivorce)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideMDPlanDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions of the Marriage-Divorce Plan Dialog
// ------------------------------------------------------------------------- //
BOOL CGlideMDPlanDlg::OnInitDialog() 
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

void CGlideMDPlanDlg::m_InitSelection()
{
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);

	CheckRadioButton(IDC_GLIDE_MDPLAN_LOCK, IDC_GLIDE_MDPLAN_UNLOCK, IDC_GLIDE_MDPLAN_LOCK);
	CheckRadioButton(IDC_GLIDE_MDPLAN_MARRIAGE, IDC_GLIDE_MDPLAN_DIVORCE, IDC_GLIDE_MDPLAN_MARRIAGE);
	GetDlgItem(IDC_GLIDE_MDPLAN_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_MARRIAGE)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_DIVORCE)->EnableWindow(TRUE);

	// To check for configurable lock duration limit
	short	iLockTime;
	if (m_GlideOIInterface.m_GetConfigLockDuration(iLockTime) == 0)
		m_iMaxLock = iLockTime;
}

void CGlideMDPlanDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan
	// Not included since MD Plan is not defined in PP
}

void CGlideMDPlanDlg::m_DisableAllControl() 
{
	GetDlgItem(IDC_GLIDE_MDPLAN_LOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_UNLOCK)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_MARRIAGE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_DIVORCE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_CANCEL)->EnableWindow(TRUE);
}

// ------------------------------------------------------------------------- //
//       Implementation Functions for User Actions
// ------------------------------------------------------------------------- //
void CGlideMDPlanDlg::OnGlideMDPlanLock() 
{
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_LOCKDURATION)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_MARRIAGE)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_DIVORCE)->EnableWindow(TRUE);
}

void CGlideMDPlanDlg::OnGlideMDPlanUnlock() 
{
	m_MDLockTime.Format("");
	UpdateData(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_MDPLAN_LOCKDURATION)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_MARRIAGE)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_MDPLAN_DIVORCE)->EnableWindow(FALSE);
}

void CGlideMDPlanDlg::OnChangeGlideMDPlanLockDuration() 
{
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);
}

void CGlideMDPlanDlg::OnGlideMDPlanMarriage() 
{
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);
}

void CGlideMDPlanDlg::OnGlideMDPlanDivorce() 
{
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(TRUE);
}

void CGlideMDPlanDlg::OnGlideMDPlanApply() 
{
	int nRes(-1);
	
	if (IsDlgButtonChecked(IDC_GLIDE_MDPLAN_LOCK) == 1)
		m_bLock = TRUE;
	else if (IsDlgButtonChecked(IDC_GLIDE_MDPLAN_UNLOCK) == 1)
		m_bLock = FALSE;

	// Load in the selected items
	UpdateData(TRUE);
	long lSiteID	= atol(m_strSiteID);
	m_iLockTime		= atoi(m_MDLockTime);

	if (m_bLock) {
		if (m_CheckUserInput()) {
			if (IsDlgButtonChecked(IDC_GLIDE_MDPLAN_MARRIAGE) == 1)
				m_iCurPlan = 1;
			else if (IsDlgButtonChecked(IDC_GLIDE_MDPLAN_DIVORCE) == 1)
				m_iCurPlan = 2;

			if (m_iWorkMode == 0) {		// call OI to set Plan
				// Validation of Operator's privilege
				if (!m_ValidateUser()) {
					return;
				}

				nRes = m_GlideOIInterface.m_SetMDPlan(lSiteID, (short)m_iCurPlan, (short)m_iLockTime);
				
				if (nRes != 0) {
					ShowErrorMsg(nRes);
				}
			}
			else if (m_iWorkMode == 1) {// call OI to save to PP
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

			nRes = m_GlideOIInterface.m_ClearMDPlanLock(lSiteID);
			if ( nRes != 0) {
				ShowErrorMsg(nRes);
			}
		}
		else if (m_iWorkMode == 1) {	// call OI to save to PP
		}
	}
	GetDlgItem(IDC_GLIDE_MDPLAN_APPLY)->EnableWindow(FALSE);
}

void CGlideMDPlanDlg::OnGlideMDPlanCancel() 
{
	m_InitSelection();
	m_MDLockTime.Format("");
	UpdateData(FALSE);
}

// ------------------------------------------------------------------------- //
//       Generic Functions of the Marriage-Divorce Plan Dialog
// ------------------------------------------------------------------------- //
void CGlideMDPlanDlg::DoAction(CString sType, CString sCommand)
{
	// Load SiteID and Command List Index from sCommand
	int		i = 0, j = 0;
	char	szItem[20], szTemp[20];

	sprintf(szTemp, "%s", sCommand);
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_strSiteID.Format(szItem);

	// Load Work Mode from sType
	if (sType.Compare("PPAddEdit") == 0) {
		m_iWorkMode = 1;
		m_InitSelection();
	}
	if (sType.Compare("PPViewEdit") == 0) {
		m_iWorkMode = 2;
		m_LoadSelection();
	}
	else if (sType.Compare("ImplementView") == 0) {
		m_iWorkMode = 3;
		m_LoadSelection();
	}
	else if (sType.Compare("OffLine") == 0) {
		m_iWorkMode = 4;
		m_DisableAllControl();
	}
	else {
		m_iWorkMode = 0;
		m_InitSelection();
	}
}

BOOL CGlideMDPlanDlg::m_CheckUserInput()
{
	int	iInput;
	IWErrorMsgDlg	ErrMsgDlg;
	
	UpdateData(TRUE);

	iInput = atoi(m_MDLockTime);
	if (iInput < 1 || iInput > m_iMaxLock) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Lock Duration");
		ErrMsgDlg.m_sMsg.Format("Range for Lock Duration: 1 ~ %d.", m_iMaxLock);
		ErrMsgDlg.DoModal();
		return FALSE;
	}

	return	TRUE;
}

BOOL CGlideMDPlanDlg::m_ValidateUser()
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

/*
void CGlideMDPlanDlg::ShowErrorMsg(int nRes)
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
			sMsgStr = "Invalid select value";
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
