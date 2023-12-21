// EaVmsStatus.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EaVmsStatus.h"
#include "VmsUtil.h"
#include "ITSEquipCtrl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEaVmsStatus dialog


CEaVmsStatus::CEaVmsStatus(UINT nIdTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIdTemplate, pParent)
{
	//{{AFX_DATA_INIT(CEaVmsStatus)
	//}}AFX_DATA_INIT
}

CEaVmsStatus::~CEaVmsStatus()
{

}

void CEaVmsStatus::InitDialog()
{
	InitPalette();
	SetButtonToggleUp();
	SetButtonToggleDown();
}

void CEaVmsStatus::InitPalette()
{
	vms::initEaVmsPalette(m_vmsCtrl);
}

void CEaVmsStatus::DoAction(CString sType, CString sCommand)
{
	if (sType == "EquipSingleSelection") {
		m_EquipId = sCommand;
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
	}
}

bool CEaVmsStatus::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CEaVmsStatus::GetCurrentStatus(bool showMsgbox)
{
	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EA(m_EquipId, (void *)(&m_stEaVms), showMsgbox);
	return res;
}

void CEaVmsStatus::ShowCurrDim()
{
	m_currDimMode.SetWindowText(vms::getEaDimModeName(GetCurrDimMode()));

	CString dimLvl;
	dimLvl.Format("Level %d", GetCurrDimLvl());
	m_currDimLvl.SetWindowText(dimLvl);
}

void CEaVmsStatus::ShowCurrToggleMode()
{
	if (GetCurrToggleMode() == 0) {
		m_currToggle.SetWindowText("No toggle");
	}
	if (GetCurrToggleMode() == 1) {
		m_currToggle.SetWindowText("Toggle");
	}
	if (GetCurrToggleMode() == 2) {
		m_currToggle.SetWindowText("Scroll up");
	}
}

void CEaVmsStatus::ShowCurrTravelTime()
{
	if (GetCurrDisplayMode() == 1) {
		m_currTravelTime.SetCheck(BST_CHECKED);
	}
	if (GetCurrDisplayMode() == 2) {
		m_currTravelTime.SetCheck(BST_UNCHECKED);
	}
}

void CEaVmsStatus::UpdateVmsCtrl()
{
	CString encodedStr = vms::toString(m_stEaVms);
	m_vmsCtrl.setContentFromString(encodedStr);

	int pageNo = m_vmsCtrl.getCurrentPageNo();
	m_page.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrl.isCurrentPageEnabled()) {
		m_enable.SetCheck(BST_CHECKED);
		m_flash.SetWindowText(vms::getFlashName(m_stEaVms.pages[pageNo-1].iPageMode));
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

void CEaVmsStatus::ShowCurrentStatus()
{
	m_opeStatus.SetWindowText(vms::getEaOpeStatusString(m_stEaVms.iVmsStat));
	ShowCurrToggleMode();
	ShowCurrTravelTime();
	ShowCurrDim();
	UpdateVmsCtrl();
}

void CEaVmsStatus::ShowCurrentNoStatus()
{
	m_currToggle.SetWindowText("");
	m_currDimLvl.SetWindowText("");
	m_currDimMode.SetWindowText("");

	m_vmsCtrl.ShowWindow(FALSE);
	m_vmsCtrl.Invalidate();
	m_vmsCtrl.UpdateWindow();
}

void CEaVmsStatus::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEaVmsStatus)
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_CUR_TRAVEL_TIME, m_currTravelTime);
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

CString CEaVmsStatus::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

BEGIN_MESSAGE_MAP(CEaVmsStatus, CDialog)
	//{{AFX_MSG_MAP(CEaVmsStatus)
	ON_BN_CLICKED(IDC_TGGL_UP, OnPageTgglUp)
	ON_BN_CLICKED(IDC_TGGL_DOWN, OnPageTgglDown)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CEaVmsStatus::OnInitDialog() 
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
		log.Error("CEaVmsStatus::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CEaVmsStatus::OnPageTgglUp()
{
	try
	{
		int pageNo = m_vmsCtrl.getCurrentPageNo();
		if (pageNo > 1)
		{
			m_vmsCtrl.setCurrentPage(pageNo-1);
			UpdateVmsCtrl();
		}
	}
	catch (...)
	{
		log.Error("CEaVmsStatus::OnPageTgglUp", "Error occurred");
	}
}

void CEaVmsStatus::OnPageTgglDown()
{
	try
	{
		int pageNo = m_vmsCtrl.getCurrentPageNo();
		if (pageNo < 3)
		{
			m_vmsCtrl.setCurrentPage(pageNo+1);
			UpdateVmsCtrl();
		}
	}
	catch (...)
	{
		log.Error("CEaVmsStatus::OnPageTgglDown", "Error occurred");
	}
}

//Overrides
CString CEaVmsStatus::GetDefaultVms()
{
	return vms::getDefaultRVMS();
}

void CEaVmsStatus::SetButtonToggleUp()
{
	m_toggleUp.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CEaVmsStatus::SetButtonToggleDown()
{
	m_toggleDown.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

/////////////////////////////////////////////////////////////////////////////
// CEaVmsStatus message handlers
