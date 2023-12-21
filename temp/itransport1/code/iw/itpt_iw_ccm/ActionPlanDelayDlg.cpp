// ActionPlanDelayDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ActionPlanDelayDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// CActionPlanDelayDlg dialog


CActionPlanDelayDlg::CActionPlanDelayDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CActionPlanDelayDlg::IDD, pParent), m_iWorkMode(0),
	m_iCmdIndex(0), m_iDelay(0)
{
	//{{AFX_DATA_INIT(CActionPlanDelayDlg)
	m_Delay = _T("");
	m_bFCT = FALSE;
	//}}AFX_DATA_INIT
	

	m_iPlanID = 0;
	pApp = (CIWApp*) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
}


void CActionPlanDelayDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CActionPlanDelayDlg)
	DDX_Text(pDX, IDC_PP_COMMAND_DELAY, m_Delay);
	DDV_MaxChars(pDX, m_Delay, 3);
	DDX_Check(pDX, IDC_CHK_DELAY_FCT, m_bFCT);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CActionPlanDelayDlg, CDialog)
	//{{AFX_MSG_MAP(CActionPlanDelayDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CActionPlanDelayDlg message handlers

BOOL CActionPlanDelayDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	switch(m_iWorkMode)
	{
	case 0:
	case 10:// Add to PP or IP
		m_iDelay = 3;
		m_Delay.Format("%d", 3);
		break;
	case 1:// Modify contents in PP 
		m_LoadSelection();
		break;
	case 2:// View Only
		m_LoadSelection();
		GetDlgItem(IDC_PP_COMMAND_DELAY)->EnableWindow(FALSE);
		GetDlgItem(IDOK)->EnableWindow(FALSE);
		break;

	case 11: // Modify contents in IP
		m_Delay.Format("%d",m_iDelay);
		break;
	}

	
	UpdateData(FALSE);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CActionPlanDelayDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan based on m_iCmdIndex
	// Load information from CIWApp


	// Load Delay Time
	int iDelay = atoi(pApp->m_PPCmdDetail[m_iCmdIndex].Cmd_String);
	m_Delay.Format("%d", iDelay);
}

void CActionPlanDelayDlg::OnOK() 
{
	UpdateData(TRUE);
	m_iDelay = atoi(m_Delay);

   CString sSys_ID, sCtrl_Type, sEqt_SiteID;

   if (m_bFCT) {
         sSys_ID = "ST";
         sCtrl_Type ="SET_DLY";
		 sEqt_SiteID ="DLY";
   }
   else
   {
	    sSys_ID = "DL";
         sCtrl_Type ="DL";
		 sEqt_SiteID ="DL";

   }

	if (m_CheckUserInput()) {

		switch(m_iWorkMode)
		{
		case 0:	// Add to PP
			m_PPCmdString.Cmd_ID = 0;
			m_PPCmdString.Sys_ID.Format(sSys_ID);
			m_PPCmdString.Ctrl_Type.Format(sCtrl_Type);
			m_PPCmdString.Eqt_SiteID.Format(sEqt_SiteID);
			m_PPCmdString.Cmd_String.Format("%d", m_iDelay);
			m_PPCmdString.Confirm = 0;
			m_AddPPCmdToBuffer(m_PPCmdString);
			break;

		case 1:	// Modify contents in PP
			m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
			m_PPCmdString.Sys_ID.Format(sSys_ID);
			m_PPCmdString.Ctrl_Type.Format(sCtrl_Type);
			m_PPCmdString.Eqt_SiteID.Format(sEqt_SiteID);
			m_PPCmdString.Cmd_String.Format("%d", m_iDelay);
			m_PPCmdString.Confirm = 0;
			pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
			break;

		case 10: // Add to IP
			m_IPCmdString.Plan_ID = m_iPlanID;
			m_IPCmdString.Cmd_ID = 0;
			m_IPCmdString.Sys_ID.Format(sSys_ID);
			m_IPCmdString.Ctrl_Type.Format(sCtrl_Type);
			m_IPCmdString.Eqt_SiteID.Format(sEqt_SiteID);
			m_IPCmdString.Cmd_String.Format("%d", m_iDelay);
			m_IPCmdString.Confirm = 0;
			break;
		case 11:// Modify contents in IP
			m_IPCmdString.Plan_ID = m_iPlanID;
			m_IPCmdString.Cmd_ID = 0;
			m_IPCmdString.Sys_ID.Format(sSys_ID);
			m_IPCmdString.Ctrl_Type.Format(sCtrl_Type);
			m_IPCmdString.Eqt_SiteID.Format(sEqt_SiteID);
			m_IPCmdString.Cmd_String.Format("%d", m_iDelay);
			m_IPCmdString.Confirm = 0;

			break;
		}
		
		CDialog::OnOK();
	}

}

// ------------------------------------------------------------------------- //
//       Other Functions of the Action Plan Delay Dialog
// ------------------------------------------------------------------------- //
void CActionPlanDelayDlg::DoAction(CString sType, CString sCommand)
{
	if (sType.Compare("Close Window") == 0) {
	}
	else if (sType.Compare("PPAddEdit") == 0)
		m_iWorkMode = 0;
	else if (sType.Compare("PPViewEdit") == 0)
		m_iWorkMode = 1;
	else if (sType.Compare("ImplementView") == 0)
		m_iWorkMode = 2;
	else if (sType.Compare("IPAddEdit") == 0 )
		m_iWorkMode = 10;
	else if (sType.Compare("IPViewEdit") == 0)
		m_iWorkMode = 11;
	
	m_iCmdIndex = atoi(sCommand);

}

BOOL CActionPlanDelayDlg::m_CheckUserInput()
{
	int	iInput;
	IWErrorMsgDlg	ErrMsgDlg;
	
	UpdateData(TRUE);
	iInput = atoi(m_Delay);
	if (iInput < 1 || iInput > 999) {
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error in Delay Input");
		ErrMsgDlg.m_sMsg.Format("Range for Delay: 1 ~ 999.");
		ErrMsgDlg.DoModal();
		return FALSE;
	}
	return TRUE;
}

void CActionPlanDelayDlg::m_AddPPCmdToBuffer(PPCommandStruct PPNewCmdString)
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

void CActionPlanDelayDlg::OnCancel() 
{
	CDialog::OnCancel();
}

void CActionPlanDelayDlg::SetDelayVal(int nDelay)
{
	m_iDelay = nDelay;
}
