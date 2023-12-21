// VMS2ControlDlg.cpp: implementation of the VMS2ControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VMS2ControlDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VMS2ControlDlg::VMS2ControlDlg(CWnd* pParent /*=NULL*/)
	: CPgsVMSControlDlg(VMS2ControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CRVMSControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

VMS2ControlDlg::~VMS2ControlDlg()
{

}

CString VMS2ControlDlg::GetDefaultVms()
{
	return vms::getDefaultVMS2();
}

void VMS2ControlDlg::DoAction(CString sType, CString sCommand)
{
	CPgsVMSControlDlg::DoAction(sType, sCommand);
}

void VMS2ControlDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CPgsVMSControlDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(VMS2ControlDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(VMS2ControlDlg, CPgsVMSControlDlg)
	//{{AFX_MSG_MAP(VMS2ControlDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL VMS2ControlDlg::OnInitDialog()
{
	CPgsVMSControlDlg::OnInitDialog();
	return TRUE;
}

void VMS2ControlDlg::OnVmsLib()
{
	if (m_focusedCtrl != NONE) {
		CVmsLibDlg vmsLibDlg;
		vmsLibDlg.DoAction("Init", "VMS2");

		if (vmsLibDlg.DoModal() == IDOK) {
			if (m_focusedCtrl == LEFT_CTRL) {
				int currentBlPage = m_vmsCtrlBL.getCurrentPageNo();
				m_vmsCtrlBL.setPageFromString(currentBlPage,
						vmsLibDlg.m_VMS2LibDlg.GetCurrentMessage());
				m_vmsCtrlBL.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setCurrentPageEnable(TRUE);

				m_vmsCtrlBR.setPageFromString(currentBlPage,
						vmsLibDlg.m_VMS2LibDlg.GetCurrentMessage());
				m_vmsCtrlBR.setMode(currentBlPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setEnable(currentBlPage, TRUE);

				vms::fromString(m_stNewPgsVms, m_vmsCtrlBL.exportToString());
				UpdateBL();
				UpdateBR();
			}
			else if (m_focusedCtrl == RIGHT_CTRL) {
				int currentBrPage = m_vmsCtrlBR.getCurrentPageNo();
				m_vmsCtrlBR.setPageFromString(currentBrPage,
						vmsLibDlg.m_VMS2LibDlg.GetCurrentMessage());
				m_vmsCtrlBR.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setCurrentPageEnable(TRUE);

				m_vmsCtrlBL.setPageFromString(currentBrPage,
						vmsLibDlg.m_VMS2LibDlg.GetCurrentMessage());
				m_vmsCtrlBL.setMode(currentBrPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setEnable(currentBrPage, TRUE);

				vms::fromString(m_stNewPgsVms, m_vmsCtrlBR.exportToString());
				UpdateBL();
				UpdateBR();
			}
		}
	}
	else
		AfxMessageBox("Please click on a page first");
}

