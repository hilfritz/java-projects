// CVMSControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "CVMSControlDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCVMSControlDlg dialog

CCVMSControlDlg::CCVMSControlDlg(CWnd* pParent /*=NULL*/)
	: CEAVMSControlDlg(CCVMSControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCVMSControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CString CCVMSControlDlg::GetDefaultVms()
{
	return vms::getDefaultCVMS();
}

void CCVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEAVMSControlDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCVMSControlDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CCVMSControlDlg, CEAVMSControlDlg)
	//{{AFX_MSG_MAP(CCVMSControlDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CCVMSControlDlg message handlers

BOOL CCVMSControlDlg::OnInitDialog() 
{
	CEAVMSControlDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}


void CCVMSControlDlg::DoAction(CString sType, CString sCommand)
{
	CEAVMSControlDlg::DoAction(sType, sCommand);
}

void CCVMSControlDlg::OnVmsLib() 
{
	if (m_focusedCtrl != NONE) {
		CVmsLibDlg vmsLibDlg;
		vmsLibDlg.DoAction("Init", "CVMS");

		if (vmsLibDlg.DoModal() == IDOK) {
			if (m_focusedCtrl == LEFT_CTRL) {
				int currentBlPage = m_vmsCtrlBL.getCurrentPageNo();
				m_vmsCtrlBL.setPageFromString(currentBlPage,
						vmsLibDlg.m_CVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBL.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setCurrentPageEnable(TRUE);

				m_vmsCtrlBR.setPageFromString(currentBlPage,
						vmsLibDlg.m_CVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBR.setMode(currentBlPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setEnable(currentBlPage, TRUE);
				UpdateBL();
				UpdateBR();
			}
			else if (m_focusedCtrl == RIGHT_CTRL) {
				int currentBrPage = m_vmsCtrlBR.getCurrentPageNo();
				m_vmsCtrlBR.setPageFromString(currentBrPage,
						vmsLibDlg.m_CVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBR.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setCurrentPageEnable(TRUE);

				m_vmsCtrlBL.setPageFromString(currentBrPage,
						vmsLibDlg.m_CVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBL.setMode(currentBrPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setEnable(currentBrPage, TRUE);
				UpdateBL();
				UpdateBR();
			}
		}
	}
	else
		AfxMessageBox("Please click on a page first");
}

void CCVMSControlDlg::SetButtonToggled()
{

	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CCVMSControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

