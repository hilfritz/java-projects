// TTPControlDlg1.cpp: implementation of the CTTPControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TTPControlDlg.h"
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
// CTTPControlDlg dialog

CTTPControlDlg::CTTPControlDlg(CWnd* pParent /*=NULL*/)
: CEMASVMSControlDlg(CTTPControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTPControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CString CTTPControlDlg::GetDefaultVms()
{
	return vms::getDefaultTTP();
}

CString CTTPControlDlg::GetDefaultVmsPage()
{
	if (GetNewDisplayMode() == 3)
	{
		return vms::getDefaultTTPHybridPage();
	}
	else
	{
		return vms::getDefaultTTPPage();
	}
}

CString CTTPControlDlg::GetFirstVmsPage()
{
	return vms::getBlankTTPPage();
}

void CTTPControlDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEMASVMSControlDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTTPControlDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTTPControlDlg, CEMASVMSControlDlg)
//{{AFX_MSG_MAP(CTTPControlDlg)
//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTTPControlDlg message handlers

BOOL CTTPControlDlg::OnInitDialog() 
{
	blankTemplate = "100";
	hybridTravelTimeTemplate.clear();
	hybridTravelTimeTemplate.push_back("102");

	CEMASVMSControlDlg::OnInitDialog();
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}


void CTTPControlDlg::DoAction(CString sType, CString sCommand)
{
	CEMASVMSControlDlg::DoAction(sType, sCommand);
}

void CTTPControlDlg::OnVmsLib() 
{
	log.Trace("CTTPControlDlg::OnVmsLib", "start.");
	if (m_focusedCtrl != NONE) {
		CString sLibMsg;
		CVmsLibDlg vmsLibDlg;
		vmsLibDlg.DoAction("Init", "TTP");
		vmsLibDlg.validTemplateIdList = this->GetTemplateIdList(&vmsLibDlg);
		if (vmsLibDlg.DoModal() == IDOK) {
			sLibMsg = vmsLibDlg.m_TTPLibDlg.GetCurrentMessage();
			if (m_focusedCtrl == LEFT_CTRL) {
				int currentBlPage = m_vmsCtrlBL.getCurrentPageNo();
				m_vmsCtrlBL.setPageFromStringEmas(currentBlPage, sLibMsg);
				m_vmsCtrlBL.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setCurrentPageEnable(TRUE);
				
				m_vmsCtrlBR.setPageFromStringEmas(currentBlPage, sLibMsg);
				m_vmsCtrlBR.setMode(currentBlPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setEnable(currentBlPage, TRUE);
				
				//Update m_stNewEaVms
				m_stNewEmasVms.ResetPages();
				vms::fromString(m_stNewEmasVms, m_vmsCtrlBL.exportToString(GetToggleDuration(false)));
				UpdateBL();
				UpdateBR();
			}
			else if (m_focusedCtrl == RIGHT_CTRL) {
				int currentBrPage = m_vmsCtrlBR.getCurrentPageNo();
				m_vmsCtrlBR.setPageFromStringEmas(currentBrPage, sLibMsg);
				m_vmsCtrlBR.setModeCurrentPage(VMS_SOFT_READ_ONLY);
				m_vmsCtrlBR.setCurrentPageEnable(TRUE);
				
				m_vmsCtrlBL.setPageFromStringEmas(currentBrPage, sLibMsg);
				m_vmsCtrlBL.setMode(currentBrPage, VMS_SOFT_READ_ONLY);
				m_vmsCtrlBL.setEnable(currentBrPage, TRUE);
				
				//Update m_stNewEaVms
				m_stNewEmasVms.ResetPages();
				vms::fromString(m_stNewEmasVms, m_vmsCtrlBL.exportToString(GetToggleDuration(false)));
				UpdateBL();
				UpdateBR();
			}
		}

		log.TraceFormat("CTTPControlDlg::OnVmsLib", "end. focused panel - [%d], message - [%s]", m_focusedCtrl, sLibMsg);
	}
	else
		AfxMessageBox("Please click on a page first");
}

short CTTPControlDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TTP", true);
}

short CTTPControlDlg::GetToggleDuration(bool showMsgbox)
{
	return GetToggleDurationByType("TTP", showMsgbox);
}

CString CTTPControlDlg::GetEqtType()
{
	return _T("TTP");
}

bool CTTPControlDlg::SupportHybrid()
{
	return true;
}
