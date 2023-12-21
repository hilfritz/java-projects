// TIPControlDlg.cpp: implementation of the CTIPControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TIPControlDlg.h"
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
// CTIPControlDlg dialog

CTIPControlDlg::CTIPControlDlg(CWnd* pParent /*=NULL*/)
	: CEMASVMSControlDlg(CTIPControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIPControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CString CTIPControlDlg::GetDefaultVms()
{
	return vms::getDefaultTIP();
}

CString CTIPControlDlg::GetDefaultVmsPage()
{
	return vms::getDefaultTIPPage();
}

CString CTIPControlDlg::GetFirstVmsPage()
{
	return vms::getBlankTIPPage();
	//return vms::getDefaultTIPPage();
}

void CTIPControlDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEMASVMSControlDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTIPControlDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTIPControlDlg, CEMASVMSControlDlg)
	//{{AFX_MSG_MAP(CTIPControlDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CTIPControlDlg message handlers

BOOL CTIPControlDlg::OnInitDialog() 
{
	blankTemplate = "600";
	hybridTravelTimeTemplate.clear();

	CEMASVMSControlDlg::OnInitDialog();
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}


void CTIPControlDlg::DoAction(CString sType, CString sCommand)
{
	CEMASVMSControlDlg::DoAction(sType, sCommand);
}

void CTIPControlDlg::OnVmsLib()
{
	log.Trace("CTIPControlDlg::OnVmsLib", "start.");
	if (m_focusedCtrl != NONE) {
		CString sLibMsg;
		CVmsLibDlg vmsLibDlg;
		vmsLibDlg.DoAction("Init", "TIP");
		vmsLibDlg.validTemplateIdList = this->GetTemplateIdList(&vmsLibDlg);		
		if (vmsLibDlg.DoModal() == IDOK) {
			sLibMsg = vmsLibDlg.m_TIPLibDlg.GetCurrentMessage();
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

		log.TraceFormat("CTIPControlDlg::OnVmsLib", "end. focused panel - [%d], message - [%s]", m_focusedCtrl, sLibMsg);
	}
	else
		AfxMessageBox("Please click on a page first");
}

void CTIPControlDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CTIPControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

short CTIPControlDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TIP", true);
}

short CTIPControlDlg::GetToggleDuration(bool showMsgbox)
{
	return GetToggleDurationByType("TIP", showMsgbox);
}

CString CTIPControlDlg::GetEqtType()
{
	return _T("TIP");
}

bool CTIPControlDlg::SupportHybrid()
{
	return false;
}
