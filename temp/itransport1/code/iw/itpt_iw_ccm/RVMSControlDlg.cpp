// RVMSControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "RVMSControlDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif
static CIWErrorLog Log;

////////////////////////////////////////////////////////////////
// CRVMSControlDlg dialog

CRVMSControlDlg::CRVMSControlDlg(CWnd* pParent /*=NULL*/)
	: CEAVMSControlDlg(CRVMSControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CRVMSControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CString CRVMSControlDlg::GetDefaultVms()
{
	return vms::getDefaultRVMS();
}

void CRVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEAVMSControlDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CRVMSControlDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CRVMSControlDlg, CEAVMSControlDlg)
	//{{AFX_MSG_MAP(CRVMSControlDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CRVMSControlDlg message handlers

BOOL CRVMSControlDlg::OnInitDialog() 
{
	CEAVMSControlDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}


void CRVMSControlDlg::DoAction(CString sType, CString sCommand)
{
	CEAVMSControlDlg::DoAction(sType, sCommand);
}

void CRVMSControlDlg::OnVmsLib() 
{
	if (m_focusedCtrl != NONE) {
		CVmsLibDlg vmsLibDlg;
		vmsLibDlg.DoAction("Init", "RVMS");

		if (vmsLibDlg.DoModal() == IDOK) {
			if (m_focusedCtrl == LEFT_CTRL) {
				int currentBlPage = m_vmsCtrlBL.getCurrentPageNo();
				m_vmsCtrlBL.setPageFromString(currentBlPage,
						vmsLibDlg.m_RVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBL.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setCurrentPageEnable(TRUE);

				m_vmsCtrlBR.setPageFromString(currentBlPage,
						vmsLibDlg.m_RVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBR.setMode(currentBlPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setEnable(currentBlPage, TRUE);

				//Update m_stNewEaVms
				Log.Trace("CRVMSControlDlg::OnVmsLib", vmsLibDlg.m_RVMSLibDlg.GetCurrentMessage());
				vms::fromString(m_stNewEaVms, m_vmsCtrlBL.exportToString());
				UpdateBL();
				UpdateBR();
			}
			else if (m_focusedCtrl == RIGHT_CTRL) {
				int currentBrPage = m_vmsCtrlBR.getCurrentPageNo();
				m_vmsCtrlBR.setPageFromString(currentBrPage,
						vmsLibDlg.m_RVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBR.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setCurrentPageEnable(TRUE);

				m_vmsCtrlBL.setPageFromString(currentBrPage,
						vmsLibDlg.m_RVMSLibDlg.GetCurrentMessage());
				m_vmsCtrlBL.setMode(currentBrPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setEnable(currentBrPage, TRUE);

				//Update m_stNewEaVms
				vms::fromString(m_stNewEaVms, m_vmsCtrlBR.exportToString());
				UpdateBL();
				UpdateBR();
			}
		}
	}
	else
		AfxMessageBox("Please click on a page first");
}
