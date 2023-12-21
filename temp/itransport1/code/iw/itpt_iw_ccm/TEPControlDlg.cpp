// TEPControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TEPControlDlg.h"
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
// CTEPControlDlg dialog

CTEPControlDlg::CTEPControlDlg(CWnd* pParent /*=NULL*/)
	: CEMASVMSControlDlg(CTEPControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTEPControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CString CTEPControlDlg::GetDefaultVms()
{
	return vms::getDefaultTEP();
}

CString CTEPControlDlg::GetDefaultVmsPage()
{
	return vms::getDefaultTEPPage();
}

CString CTEPControlDlg::GetFirstVmsPage()
{
	return vms::getBlankTEPPage();
	//return vms::getDefaultTEPPage();
}

void CTEPControlDlg::DoDataExchange(CDataExchange* pDX)
{
	//CDialog::DoDataExchange(pDX);
	CEMASVMSControlDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTEPControlDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTEPControlDlg, CEMASVMSControlDlg)
	//{{AFX_MSG_MAP(CTEPControlDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CTEPControlDlg message handlers

BOOL CTEPControlDlg::OnInitDialog() 
{
	blankTemplate = "800";
	hybridTravelTimeTemplate.clear();

	CEMASVMSControlDlg::OnInitDialog();
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}


void CTEPControlDlg::DoAction(CString sType, CString sCommand)
{
	CEMASVMSControlDlg::DoAction(sType, sCommand);
}

void CTEPControlDlg::OnVmsLib() 
{
	log.Trace("CTEPControlDlg::OnVmsLib", "start.");
	if (m_focusedCtrl != NONE) {
		CString sLibMsg;
		CVmsLibDlg vmsLibDlg;
		vmsLibDlg.DoAction("Init", "TEP");
		vmsLibDlg.validTemplateIdList = this->GetTemplateIdList(&vmsLibDlg);
		if (vmsLibDlg.DoModal() == IDOK) {
			sLibMsg = vmsLibDlg.m_TEPLibDlg.GetCurrentMessage();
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

		log.TraceFormat("CTEPControlDlg::OnVmsLib", "end. focused panel - [%d], message - [%s]", m_focusedCtrl, sLibMsg);
	}
	else
		AfxMessageBox("Please click on a page first");
}

void CTEPControlDlg::SetButtonToggled()
{

	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CTEPControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

short CTEPControlDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TEP", true);
}

short CTEPControlDlg::GetToggleDuration(bool showMsgbox)
{
	return GetToggleDurationByType("TEP", showMsgbox);
}

CString CTEPControlDlg::GetEqtType()
{
	return _T("TEP");
}

bool CTEPControlDlg::SupportHybrid()
{
	return false;
}
