// IWErrorMsgDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "IWErrorMsgDlg.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// IWErrorMsgDlg dialog


IWErrorMsgDlg::IWErrorMsgDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(IWErrorMsgDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(IWErrorMsgDlg)
	m_sMsg = _T("");
	m_sTitle = "IW Error ";
	nType = ERROR_DIALOG;
	//}}AFX_DATA_INIT
}

IWErrorMsgDlg::IWErrorMsgDlg(CString title, CString message, int type)
	:CControllableDialog(IWErrorMsgDlg::IDD, NULL)
{
	m_sMsg = message;
	m_sTitle = title;
	nType = type;
}

void IWErrorMsgDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(IWErrorMsgDlg)
	DDX_Control(pDX, IDC_ICON_EXCLAIM, m_ExclaimIcon);
	DDX_Control(pDX, IDC_IW_SUCCESS, m_IWSuccess);
	DDX_Control(pDX, IDC_ICON_QUESTION, m_QuestionIcon);
	DDX_Control(pDX, IDOK, m_CtrlOK);
	DDX_Control(pDX, IDYES, m_CtrlYes);
	DDX_Control(pDX, IDNO, m_CtrlNo);
	DDX_Control(pDX, IDC_IW_ICON, m_IWIcon);
	DDX_Text(pDX, IDC_MESSAGE, m_sMsg);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(IWErrorMsgDlg, CDialog)
	//{{AFX_MSG_MAP(IWErrorMsgDlg)
	ON_BN_CLICKED(IDYES, OnYes)
	ON_BN_CLICKED(IDNO, OnNo)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// IWErrorMsgDlg message handlers

BOOL IWErrorMsgDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();	//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL, (FRAME_DEFAULT_X-rc.right+rc.left)/2,
			(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left,
			rc.bottom-rc.top, SWP_SHOWWINDOW);
	SetWindowText(m_sTitle);

	if (nType == ERROR_DIALOG) // Error Msg Box
	{
		m_sTitle  = "IW Error";
		m_CtrlNo.ShowWindow(SW_HIDE);
		m_CtrlYes.ShowWindow(SW_HIDE);
		m_CtrlOK.ShowWindow(SW_SHOW);
		m_IWIcon.ShowWindow(SW_SHOW);
		m_QuestionIcon.ShowWindow(SW_HIDE);
		m_IWSuccess.ShowWindow(SW_HIDE);
		m_ExclaimIcon.ShowWindow(SW_HIDE);
//		m_IW_Icon1.SetIcon( ::LoadIcon(NULL, IDI_ERROR) );
	}
	if (nType == QUESTION_DIALOG) // Question Msg Box
	{
		m_sTitle  = "IW Question";
		m_CtrlNo.ShowWindow(SW_SHOW);
		m_CtrlYes.ShowWindow(SW_SHOW);
		m_CtrlOK.ShowWindow(SW_HIDE);
		m_IWIcon.ShowWindow(SW_HIDE);
		m_QuestionIcon.ShowWindow(SW_SHOW);
		m_IWSuccess.ShowWindow(SW_HIDE);
		m_ExclaimIcon.ShowWindow(SW_HIDE);
//		m_IW_Icon1.SetIcon( ::LoadIcon(NULL, IDI_QUESTION) );
	}
	if (nType == SUCCESS_DIALOG) // Success Msg Box
	{
		m_sTitle  = "IW Info";
		m_CtrlNo.ShowWindow(SW_HIDE);
		m_CtrlYes.ShowWindow(SW_HIDE);
		m_CtrlOK.ShowWindow(SW_SHOW);
		m_IWIcon.ShowWindow(SW_HIDE);
		m_QuestionIcon.ShowWindow(SW_HIDE);
		m_IWSuccess.ShowWindow(SW_SHOW);
		m_ExclaimIcon.ShowWindow(SW_HIDE);
	}
	if (nType == PROMPT_YESNO_DIALOG) // Prompt Msg Box
	{
		m_sTitle  = "IW Prompt";
		m_CtrlNo.ShowWindow(SW_SHOW);
		m_CtrlYes.ShowWindow(SW_SHOW);
		m_CtrlOK.ShowWindow(SW_HIDE);
		m_IWIcon.ShowWindow(SW_HIDE);
		m_QuestionIcon.ShowWindow(SW_HIDE);
		m_IWSuccess.ShowWindow(SW_HIDE);
		m_ExclaimIcon.ShowWindow(SW_SHOW);
	}

	if (nType == PROMPT_OK_DIALOG) // Prompt Msg Box
	{
		m_sTitle  = "IW Prompt";
		m_CtrlNo.ShowWindow(SW_HIDE);
		m_CtrlYes.ShowWindow(SW_HIDE);
		m_CtrlOK.ShowWindow(SW_SHOW);
		m_IWIcon.ShowWindow(SW_HIDE);
		m_QuestionIcon.ShowWindow(SW_HIDE);
		m_IWSuccess.ShowWindow(SW_HIDE);
		m_ExclaimIcon.ShowWindow(SW_SHOW);
	}

	m_iReturn = IDCANCEL;

	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void IWErrorMsgDlg::OnYes() 
{
	m_iReturn = IDYES;
	//CDialog::OnOK();		//*YL*
	EndDialog(m_iReturn);	//*YL*
}

void IWErrorMsgDlg::OnNo() 
{
	m_iReturn = IDNO;
	//CDialog::OnOK();		//*YL*
	EndDialog(m_iReturn);	//*YL*
}

void IWErrorMsgDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);			//*YL*
}

void IWErrorMsgDlg::OnOK() 
{	
	CDialog::OnOK();		//*YL*
}
