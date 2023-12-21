// ModeSwitchDialog.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ModeSwitchDialog.h"
#include "IWErrorLog.h"
#include "FunctionControl.h"	//*YL*
#include "UserCheckDlg.h"		//*YL*
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CModeSwitchDialog dialog

CModeSwitchDialog::CModeSwitchDialog(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CModeSwitchDialog::IDD, pParent)
{
	//{{AFX_DATA_INIT(CModeSwitchDialog)
	m_nType = -1;
	m_nMode = PLATFORM_MODE;
	m_bStartService = FALSE;
	m_nPreMode = PLATFORM_MODE;
	//}}AFX_DATA_INIT
}

void CModeSwitchDialog::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CModeSwitchDialog)
	DDX_Control(pDX, IDC_SERVICE, m_cStartService);
	DDX_Radio(pDX, IDC_EMAS, m_nType);
	DDX_Radio(pDX, IDC_PLATFORM, m_nMode);
	DDX_Check(pDX, IDC_SERVICE, m_bStartService);
	DDX_Radio(pDX, IDC_PRE_MODE, m_nPreMode);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CModeSwitchDialog, CDialog)
	//{{AFX_MSG_MAP(CModeSwitchDialog)
	ON_BN_CLICKED(IDC_PLATFORM, OnPlatform)
	ON_BN_CLICKED(IDC_FALLBACK, OnFallback)
	ON_BN_CLICKED(IDC_SERVICE, OnService)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CModeSwitchDialog message handlers

BOOL CModeSwitchDialog::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	m_nMode = PLATFORM_MODE;
	OnPlatform();

	GetDlgItem(IDC_PRE_MODE)->EnableWindow(FALSE);
	GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);

	// TODO: Add extra initialization here

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CModeSwitchDialog::OnPlatform()
{
	m_nMode = PLATFORM_MODE;
	m_bStartService = FALSE;
	GetDlgItem(IDC_EMAS)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE)->EnableWindow(FALSE);
	GetDlgItem(IDC_SERVICE)->EnableWindow(FALSE);
	GetDlgItem(IDC_PRE_MODE)->EnableWindow(FALSE);
	GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);
}

void CModeSwitchDialog::OnFallback()
{
	GetDlgItem(IDC_EMAS)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE)->EnableWindow(TRUE);
	GetDlgItem(IDC_SERVICE)->EnableWindow(TRUE);

	m_nMode = FALLBACK_MODE;
	m_nType = 0;

	UpdateData(FALSE);
}

void CModeSwitchDialog::OnOK()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	UpdateData(TRUE);
	char *cur_user;

	CString modes[2];
	modes[0] = "Platform";
	modes[1] = "Fallback";
	CIWErrorLog log;
	log.Trace("CModeSwitchDialog::OnOK()", "Mode = " + modes[m_nMode] + " Start servive flag = " + StringUtil::toString(m_bStartService));

	if (m_nMode == FALLBACK_MODE)
	{
		if (m_bStartService == TRUE) {
			CIWApp *pIWApp = (CIWApp*) AfxGetApp();

			CLocDbHandler m_LocDbHandler;
			m_LocDbHandler.Db_Read_IWUser(&pIWApp->aUserList);
			m_LocDbHandler.Db_Read_IWFunc(&pIWApp->aFunctionList);
			m_LocDbHandler.Db_Read_IWUserProfile(&pIWApp->aProfileList);

			CUserCheckDlg m_UserCheckDlg;
			m_UserCheckDlg.SetMode(USER_CHECK);
			int iRet = m_UserCheckDlg.DoModal();
			if (iRet != IDOK) return;

			CString sUserID = m_UserCheckDlg.sLoginID;
			CString sPassword = m_UserCheckDlg.sPassword;

			CFunctionControl m_FunctionControl;
			m_FunctionControl.iDataSource = 1;
			m_FunctionControl.sUserID = sUserID;
			if (m_FunctionControl.IsPasswordMatched(sUserID, sPassword) != TRUE) 
			{
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Mode Switching";
				ErrorDlg.m_sMsg = "User password is not correct !";
				ErrorDlg.DoModal();
				return;
			}

			if (m_FunctionControl.IsFunctionValid("START_FCS") != TRUE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Mode Switching";
				ErrorDlg.m_sMsg = "Current user can not start control service !";
				ErrorDlg.DoModal();
				return;
			}
		}
	}
	CDialog::OnOK();
}

void CModeSwitchDialog::OnService()
{
	GetDlgItem(IDC_PRE_MODE)->EnableWindow(m_cStartService.GetCheck());
	GetDlgItem(IDC_RADIO2)->EnableWindow(m_cStartService.GetCheck());
}

void CModeSwitchDialog::OnCancel()
{
	CDialog::OnCancel();
}

void CModeSwitchDialog::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

