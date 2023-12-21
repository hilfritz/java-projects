// EmasVmsStatus.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EmasVmsStatus.h"
#include "VmsUtil.h"
#include "MainFrm.h"
#include "ITSEquipCtrl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEmasVmsStatus dialog

CEmasVmsStatus::CEmasVmsStatus(UINT nIdTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIdTemplate, pParent)
{
	//{{AFX_DATA_INIT(CEmasVmsStatus)
	//}}AFX_DATA_INIT
}

CEmasVmsStatus::~CEmasVmsStatus()
{

}

void CEmasVmsStatus::InitDialog()
{
	InitPalette();
	SetButtonToggleUp();
	SetButtonToggleDown();
	SetButtonToggle();
}

void CEmasVmsStatus::InitPalette()
{
	vms::initEmasVmsPalette(m_vmsCtrl);
}

void CEmasVmsStatus::DoAction(CString sType, CString sCommand)
{
	try
	{
		log.TraceFormat("CEmasVmsStatus::DoAction", "Type - [%s], Command - [%s]", sType, sCommand);

		if (sType == "EquipSingleSelection") {
			m_EquipId = sCommand;
			if (GetCurrentStatus())
				ShowCurrentStatus();
			else
				ShowCurrentNoStatus();
		}

		log.Trace("CEmasVmsStatus::DoAction", "end.");
	}
	catch (...)
	{
		log.Error("CEmasVmsStatus::DoAction", "Error occurred");
	}
}
bool CEmasVmsStatus::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CEmasVmsStatus::GetCurrentStatus(bool showMsgbox)
{
	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(m_EquipId, (void *)(&m_stEmasVms), showMsgbox);
	return res;
}

void CEmasVmsStatus::ShowCurrDim()
{
	m_currDimMode.SetWindowText(vms::getEmasDimModeName(GetCurrDimMode()));

	CString dimLvl;
	dimLvl.Format("Level %d", GetCurrDimLvl());
	m_currDimLvl.SetWindowText(dimLvl);
}

void CEmasVmsStatus::ShowCurrToggleMode()
{
	if (GetCurrToggleMode() == 0) {
		m_currToggle.SetWindowText("No toggle");
	}
	else if (GetCurrToggleMode() == 1) {
		m_currToggle.SetWindowText("Toggle");
	}
	else if (GetCurrToggleMode() == 2) {
		m_currToggle.SetWindowText("Scroll up");
	}
}

void CEmasVmsStatus::ShowCurrTravelTime()
{
	if (GetCurrDisplayMode() == 1) {
		m_currTravelTime.SetCheck(BST_CHECKED);
		m_currTravelTimePage.SetCheck(BST_UNCHECKED);
	}
	else if (GetCurrDisplayMode() == 2) {
		m_currTravelTime.SetCheck(BST_UNCHECKED);
		m_currTravelTimePage.SetCheck(BST_UNCHECKED);
	}
	else if (GetCurrDisplayMode() == 3) {
		m_currTravelTime.SetCheck(BST_CHECKED);
		m_currTravelTimePage.SetCheck(BST_CHECKED);
	}
}

void CEmasVmsStatus::UpdateVmsCtrl()
{
	CString encodedStr = vms::toString(m_stEmasVms);
	m_vmsCtrl.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());

	int pageNo = m_vmsCtrl.getCurrentPageNo();
	m_page.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrl.isCurrentPageEnabled()) {
		m_enable.SetCheck(BST_CHECKED);
		m_flash.SetWindowText(vms::getFlashName(m_stEmasVms.pages[pageNo-1].iPageMode));
		m_template.SetWindowText(vms::getTemplateName(m_vmsCtrl.getCurrentTemplateId()));
		m_vmsCtrl.ShowWindow(TRUE);
	}
	else {
		m_enable.SetCheck(BST_UNCHECKED);
		m_flash.SetWindowText("");
		m_template.SetWindowText("");
		m_vmsCtrl.ShowWindow(FALSE);
	}

	m_vmsCtrl.Invalidate();
	m_vmsCtrl.UpdateWindow();

}

void CEmasVmsStatus::ShowCurrentStatus()
{
	m_opeStatus.SetWindowText(pFrame->m_Globe.OPE_STATE[m_stEmasVms.iVmsStat]);
	ShowCurrToggleMode();
	ShowCurrTravelTime();
	ShowCurrDim();
	UpdateVmsCtrl();
}

void CEmasVmsStatus::ShowCurrentNoStatus()
{
	m_currToggle.SetWindowText("");
	m_currDimLvl.SetWindowText("");
	m_currDimMode.SetWindowText("");

	m_vmsCtrl.ShowWindow(FALSE);
	m_vmsCtrl.Invalidate();
	m_vmsCtrl.UpdateWindow();
}

void CEmasVmsStatus::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEmasVmsStatus)
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_CUR_TRAVEL_TIME, m_currTravelTime);
	DDX_Control(pDX, IDC_CUR_TRAVEL_TIME_PAGE, m_currTravelTimePage);
	DDX_Control(pDX, IDC_CUR_DIMLV, m_currDimLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_currDimMode);
	DDX_Control(pDX, IDC_OPE_STATUS, m_opeStatus);
	DDX_Control(pDX, IDC_PAGE, m_page);
	DDX_Control(pDX, IDC_ENABLE, m_enable);
	DDX_Control(pDX, IDC_CUR_TMPL, m_template);
	DDX_Control(pDX, IDC_CUR_FLASH, m_flash);
	DDX_Control(pDX, IDC_TGGL_UP, m_toggleUp);
	DDX_Control(pDX, IDC_TGGL_DOWN, m_toggleDown);
	DDX_Control(pDX, IDC_VMSVIEWER, m_vmsCtrl);
	//}}AFX_DATA_MAP
}

CString CEmasVmsStatus::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

BEGIN_MESSAGE_MAP(CEmasVmsStatus, CDialog)
	//{{AFX_MSG_MAP(CEmasVmsStatus)
	ON_BN_CLICKED(IDC_TGGL_UP, OnPageTgglUp)
	ON_BN_CLICKED(IDC_TGGL_DOWN, OnPageTgglDown)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CEmasVmsStatus::OnInitDialog() 
{
	try
	{
		CDialog::OnInitDialog();
		InitDialog();
		return TRUE;  // return TRUE unless you set the focus to a control
		// EXCEPTION: OCX Property Pages should return FALSE
	}
	catch (...)
	{
		log.Error("CEmasVmsStatus::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CEmasVmsStatus::OnPageTgglUp()
{
	try
	{
		int pageNo = m_vmsCtrl.getCurrentPageNo();
		if (pageNo > 1)
		{
			m_vmsCtrl.setCurrentPage(pageNo-1);
			UpdateVmsCtrl();
		}

		SetButtonToggle();
	}
	catch (...)
	{
		log.Error("CEmasVmsStatus::OnPageTgglUp", "Error occurred");
	}
}

void CEmasVmsStatus::OnPageTgglDown()
{
	try
	{
		int pageNo = m_vmsCtrl.getCurrentPageNo();
		if (pageNo < 3)
		{
			m_vmsCtrl.setCurrentPage(pageNo+1);
			UpdateVmsCtrl();
		}

		SetButtonToggle();
	}
	catch (...)
	{
		log.Error("CEmasVmsStatus::OnPageTgglDown", "Error occurred");
	}
}

//Overrides
void CEmasVmsStatus::SetButtonToggleUp()
{
	m_toggleUp.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CEmasVmsStatus::SetButtonToggleDown()
{
	m_toggleDown.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

void CEmasVmsStatus::SetButtonToggle()
{
	int pageNo = m_vmsCtrl.getCurrentPageNo();
	if (pageNo <= 1)
	{
		m_toggleUp.EnableWindow(FALSE);
		m_toggleDown.EnableWindow(TRUE);
	}
	else if (pageNo >= 3)
	{
		m_toggleUp.EnableWindow(TRUE);
		m_toggleDown.EnableWindow(FALSE);
	}
	else
	{
		m_toggleUp.EnableWindow(TRUE);
		m_toggleDown.EnableWindow(TRUE);
	}
}

/////////////////////////////////////////////////////////////////////////////
// CEmasVmsStatus message handlers
