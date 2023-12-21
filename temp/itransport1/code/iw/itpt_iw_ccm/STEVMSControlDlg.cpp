// EVMSControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STEVMSControlDlg.h"
#include "VmsException.h"
#include <map>
#include "VmsUtil.h"
#include "VmsLibDlg.h"
#include "IWErrorLog.h"
#include "EquipCtrlSubDlg.h"
using namespace std;

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#pragma warning(disable: 4786)

static CIWErrorLog log;
/////////////////////////////////////////////////////////////////////////////
// CEVMSControlDlg dialog
static map<CString, CString> msgTypeMap;

CEVMSControlDlg::CEVMSControlDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEVMSControlDlg::IDD, pParent)
{
	msgTypeMap.insert(pair<CString,CString>("G", "Full Graphics"));
	msgTypeMap.insert(pair<CString,CString>("C", "Combined Text and Graphic"));
	msgTypeMap.insert(pair<CString,CString>("T", "Full Text"));
	//{{AFX_DATA_INIT(CEVMSControlDlg)
	//}}AFX_DATA_INIT
	
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CEVMSControlDlg::~CEVMSControlDlg()
{

}

void CEVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEVMSControlDlg)
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL_UP, m_newTgglUp);
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL_DN, m_newTgglDn);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL_UP, m_curTgglUp);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL_DN, m_curTgglDn);
	DDX_Control(pDX, IDC_NEW_DURATION, m_newDuration);
	DDX_Control(pDX, IDC_CURR_DURATION, m_curDuration);
	DDX_Control(pDX, IDC_OPE_STATUS, m_opeStatus);
	DDX_Control(pDX, IDC_CTRL_STATUS, m_ctrlStatus);
	DDX_Control(pDX, IDC_CUR_VMS, m_curVmsBorder);
	DDX_Control(pDX, IDC_NEW_VMS, m_newVmsBorder);
	DDX_Control(pDX, IDC_CUR_VMSVIEWER, m_curVmsCtrl);
	DDX_Control(pDX, IDC_NEW_VMSVIEWER, m_newVmsCtrl);
	DDX_Control(pDX, IDC_VIEW_GIS, m_viewGis);
	DDX_Control(pDX, IDC_NEW_MODE, m_newMode);
	DDX_Control(pDX, IDC_NEW_FLASH, m_newFlash);
	DDX_Control(pDX, IDC_NEW_DIMMD_COMBO, m_newDimMode);
	DDX_Control(pDX, IDC_NEW_DIMLV_COMBO, m_newDimLvl);
	DDX_Control(pDX, IDC_CURR_MODE, m_curMode);
	DDX_Control(pDX, IDC_CURR_FLASH, m_curFlash);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_curDimMode);
	DDX_Control(pDX, IDC_CUR_DIMLV, m_curDimLvl);
	DDX_Control(pDX, IDC_CLEAR, m_clear);
	DDX_Control(pDX, IDC_APPLY, m_apply);
	//}}AFX_DATA_MAP
}

/** 
 * @brief Get current status and store to m_stCurrEvms
 * 
 * @return 
 */
bool CEVMSControlDlg::GetCurrentStatus()
{
	WSV::EVMSPage page;
	page.msgType = "T";
	page.graphicsCode = 0;
	page.line1 = "Hello";
	page.line2 = "World";
	page.line3 = "ABC";
	page.flashing = 0;
	page.duration = 3;
	m_stCurrEvms.pages.clear();
	m_stCurrEvms.pages.push_back(page);
	m_stCurrEvms.dimMode = 1;
	m_stCurrEvms.dimLvl = 1;
	m_stCurrEvms.alarm = "0";

	return true;
}

/** 
 * @brief Apply data from m_stCurrEvms to GUI controls
 */
void CEVMSControlDlg::ShowCurrentStatus()
{
	try {
		m_curDimMode.SetWindowText(vms::getEaDimModeName(m_stCurrEvms.dimMode));
		m_curDimLvl.SetWindowText("Level " + StringUtil::toString(m_stCurrEvms.dimLvl));

		m_opeStatus.SetWindowText(WSV::getStOpeStatusString(m_stCurrEvms.alarm));

		m_curVmsCtrl.setContentFromString(m_stCurrEvms.toString(), false/*don't add empty pages*/);
		m_curVmsCtrl.setModeAll(VMS_HARD_READ_ONLY);

		m_curVmsCtrl.Invalidate();
		m_curVmsCtrl.UpdateWindow();

		UpdateCurrentPage();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEVMSControlDlg::ShowCurrentStatus() " + ex.getMessage());
	}
}

/** 
 * @brief Apply data from m_stNewEvms to GUI controls
 */
void CEVMSControlDlg::ShowNewStatus()
{
	m_newDimMode.SetCurSel(m_stNewEvms.dimMode);
	m_newDimLvl.SetCurSel(m_stNewEvms.dimLvl);

	m_newVmsCtrl.setContentFromString(m_stNewEvms.toString(), false);
	m_newVmsCtrl.Invalidate();
	m_newVmsCtrl.UpdateWindow();

	UpdateNewPage();
}

/** 
 * @brief Load data from GUI to m_stNewEvms
 */
void CEVMSControlDlg::SetNewStatus()
{
	OnSelchangeNewDimMode();
	OnSelchangeNewDimLvl();
	//Other info are already synchronized: mode/flash/duration/message
}

void CEVMSControlDlg::SendCmdMsg()
{
	AfxMessageBox("Send command message: " + m_stNewEvms.toString());
}

void CEVMSControlDlg::SendCmdDim()
{
	AfxMessageBox("Send command dim: \r\nDim mode = " + 
			StringUtil::toString(m_stNewEvms.dimMode) +
			"\r\nDim level = " +
			StringUtil::toString(m_stNewEvms.dimLvl));
}

void CEVMSControlDlg::DoAction(CString sType, CString sCommand)
{
	if (sType == "EquipSingleSelection") {
		m_EquipId = sCommand;
		if (GetCurrentStatus())
			ShowCurrentStatus();

		if (bAddEquipPPlan) {
			nApplyBehavior = SINGLE_SELECT_PP;
			m_apply.SetWindowText("Add");
		}
		else {
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			nApplyBehavior = SINGLE_SELECT_NOPP;
			m_apply.SetWindowText("Apply");
		}
	}
}

BEGIN_MESSAGE_MAP(CEVMSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CEVMSControlDlg)
	ON_NOTIFY(NM_CLICK, IDC_NEW_VMSVIEWER, OnPageClick)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_CBN_SELCHANGE(IDC_NEW_FLASH, OnSelchangeNewFlash)
	ON_CBN_SELCHANGE(IDC_NEW_DIMMD_COMBO, OnSelchangeNewDimMode)
	ON_CBN_SELCHANGE(IDC_NEW_DIMLV_COMBO, OnSelchangeNewDimLvl)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL_UP, OnCurPageTgglUp)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL_DN, OnCurPageTgglDn)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL_UP, OnNewPageTgglUp)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL_DN, OnNewPageTgglDn)
	ON_EN_KILLFOCUS(IDC_NEW_DURATION, OnKillfocusNewDuration)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEVMSControlDlg message handlers

void CEVMSControlDlg::OnApply() 
{
	if (!(m_stNewEvms.AssertValid()))
	{
		AfxMessageBox("The new vms message is not valid: " + m_stNewEvms.toString()); 
		return;
	}

	switch (nApplyBehavior) {
		case CEVMSControlDlg::SINGLE_SELECT_FROM_GIS:
		case CEVMSControlDlg::SINGLE_SELECT_NOPP:
			m_ctrlStatus.SetWindowText("Sending command...");
			m_ctrlStatus.Invalidate();
			m_ctrlStatus.UpdateWindow();
			Sleep(1);
			SendCmdMsg();
			SendCmdDim();
			break;
	}
}

void CEVMSControlDlg::OnClear() 
{
	m_stNewEvms.Reset();
	ShowNewStatus();
}

void CEVMSControlDlg::OnViewGis() 
{
// 	CIWApp *pApp = (CIWApp *) AfxGetApp();
// 	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
// 
// 	if (pFrame->bSocketConnected)//if GIS is ready
// 	{
// 	}
// 	else
// 		AfxMessageBox("GIS is not ready!");	
	
}

void CEVMSControlDlg::OnDefault() 
{
	CString encodedStr = "";

	if (!pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(m_EquipId, (void *) (&encodedStr)))
	{
		log.Message("CEAVMSControlDlg::OnDefault() failed. Str = ", encodedStr);
		AfxMessageBox("Failed to retrieve default message for " + m_EquipId);
		return;
	}

	m_stNewEvms.fromString(encodedStr);
	ShowNewStatus();
}

void CEVMSControlDlg::OnVmsLib()
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", "ST_EVMS");
}

BOOL CEVMSControlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	InitToggleBtns();
	InitDimCtrls();
	InitFlashCtrls();
	InitVmsCtrls();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CEVMSControlDlg::OnSelchangeNewFlash() 
{
	int curSel = m_newFlash.GetCurSel();
	int pageNo = m_newVmsCtrl.getCurrentPageNo();
	m_stNewEvms.pages[pageNo-1].flashing = curSel;
}

void CEVMSControlDlg::InitToggleBtns()
{
	m_curTgglUp.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_curTgglDn.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newTgglUp.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newTgglDn.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

void CEVMSControlDlg::InitDimCtrls()
{
	m_curDimMode.SetWindowText("Manual");
	m_curDimLvl.SetWindowText("Force to Day");

	m_newDimMode.ResetContent();
	m_newDimMode.AddString("Manual");
	m_newDimMode.AddString("Automatic");
	m_newDimMode.SetCurSel(0);

	m_newDimLvl.ResetContent();
	m_newDimLvl.AddString("Force to Day");
	m_newDimLvl.AddString("Force to Night");
	m_newDimLvl.SetCurSel(0);
}

void CEVMSControlDlg::InitFlashCtrls()
{
	m_newFlash.ResetContent();
	m_newFlash.AddString("Not flashing");
	m_newFlash.AddString("Flashing");
	m_newFlash.SetCurSel(0);
}

void CEVMSControlDlg::InitVmsCtrls()
{
	try {
		m_stCurrEvms.fromString(WSV::getDefaultEVMS());
		ShowCurrentStatus();

		m_stNewEvms.fromString(WSV::getDefaultEVMS());
		m_newVmsCtrl.setContentFromString(WSV::getDefaultEVMS());
		m_newVmsCtrl.setModeAll(VMS_BLANK);
		m_curVmsCtrl.setCurrentPage(1);
		m_newVmsBorder.SetWindowText("Page " + StringUtil::toString(m_curVmsCtrl.getCurrentPageNo()));
		m_newVmsCtrl.Invalidate();
		m_newVmsCtrl.UpdateWindow();
		UpdateNewPage();
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
	}
}

void CEVMSControlDlg::UpdateCurrentPage()
{
	int curPage = m_curVmsCtrl.getCurrentPageNo();
	m_curFlash.SetWindowText(WSV::getEvmsFlashName(m_stCurrEvms.pages[curPage-1].flashing));
	m_curDuration.SetWindowText(StringUtil::toString(m_stCurrEvms.pages[curPage-1].duration));
	m_curMode.SetWindowText(msgTypeMap[m_stCurrEvms.pages[curPage-1].msgType]);
	m_curVmsBorder.SetWindowText("Page " + StringUtil::toString(curPage) + "/" + StringUtil::toString(m_curVmsCtrl.getNoOfPage()));
	m_curVmsCtrl.Invalidate();
	m_curVmsCtrl.UpdateWindow();
}

void CEVMSControlDlg::UpdateNewPage()
{
	int curPage = m_newVmsCtrl.getCurrentPageNo();
	m_newFlash.SetWindowText(StringUtil::toString(m_stNewEvms.pages[curPage-1].flashing));
	m_newDuration.SetWindowText(StringUtil::toString(m_stNewEvms.pages[curPage-1].duration));
	m_newMode.SetWindowText(msgTypeMap[m_stNewEvms.pages[curPage-1].msgType]);
	m_newVmsBorder.SetWindowText("Page " + StringUtil::toString(curPage) + "/" + StringUtil::toString(m_newVmsCtrl.getNoOfPage()));
	m_newVmsCtrl.Invalidate();
	m_newVmsCtrl.UpdateWindow();
}

void CEVMSControlDlg::OnPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", "ST_EVMS");
	vmsLibDlg.DoModal();
}

void CEVMSControlDlg::OnSelchangeNewDimMode() 
{
	int curSel = m_newDimMode.GetCurSel();
	m_stNewEvms.dimMode = curSel;
}

void CEVMSControlDlg::OnSelchangeNewDimLvl() 
{
	int curSel = m_newDimLvl.GetCurSel();
	m_stNewEvms.dimLvl = curSel;
}

void CEVMSControlDlg::OnCurPageTgglUp() 
{
	int curPage = m_curVmsCtrl.getCurrentPageNo();
	if (curPage == 1)
		return;
	m_curVmsCtrl.setCurrentPage(curPage-1);
	UpdateCurrentPage();
}

void CEVMSControlDlg::OnCurPageTgglDn() 
{
	int curPage = m_curVmsCtrl.getCurrentPageNo();
	if (curPage == m_curVmsCtrl.getNoOfPage())
		return;
	m_curVmsCtrl.setCurrentPage(curPage+1);
	UpdateCurrentPage();
}

void CEVMSControlDlg::OnNewPageTgglUp() 
{
	int curPage = m_newVmsCtrl.getCurrentPageNo();
	if (curPage == 1)
		return;
	m_newVmsCtrl.setCurrentPage(curPage-1);
	UpdateNewPage();
}

void CEVMSControlDlg::OnNewPageTgglDn() 
{
	int curPage = m_newVmsCtrl.getCurrentPageNo();
	if (curPage == m_newVmsCtrl.getNoOfPage())
		return;
	m_newVmsCtrl.setCurrentPage(curPage+1);
	UpdateNewPage();
}

void CEVMSControlDlg::OnKillfocusNewDuration() 
{
	int curPage = m_newVmsCtrl.getCurrentPageNo();
	CString sDuration;
	m_newDuration.GetWindowText(sDuration);
	m_stNewEvms.pages[curPage-1].duration = atoi(sDuration);
}
/////////////////////////////////////////////////////////////////////////////
// CSTEVMSControlDlg dialog


CSTEVMSControlDlg::CSTEVMSControlDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CSTEVMSControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTEVMSControlDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CSTEVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTEVMSControlDlg)
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTEVMSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CSTEVMSControlDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTEVMSControlDlg message handlers
