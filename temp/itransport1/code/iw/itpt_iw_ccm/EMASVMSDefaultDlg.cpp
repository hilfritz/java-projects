// EMASVMSDefaultDlg.cpp: implementation of the CEMASVMSDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EMASVMSDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"
#include "VmsTemplateLoader.h"
#include "IWErrorLog.h"
#include "EquipmentControlUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static CIWErrorLog log;

const CString MSG_CTL_TYPE_CODE = "cdd";
const CString DIM_CTL_TYPE_CODE = "cdl";
const int DEFAULT_MSG_PRIORITY = 0;
const int NORMAL_MSGPRIORITY = 1;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CEMASVMSDefaultDlg::CEMASVMSDefaultDlg(UINT nIdTemplate, CWnd* pParent /*= NULL*/)
	: CControllableDialog(nIdTemplate, pParent), sMode(_T("")),
	bSelected(FALSE), m_EquipId(""),
	m_dimMode("0"), m_dimLvl("0"),
	m_displayMode("2"), m_toggleMode("0"),
	bToggled(FALSE)
{
}

CEMASVMSDefaultDlg::~CEMASVMSDefaultDlg()
{
}

/*virtual*/
void CEMASVMSDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEMASVMSDefaultDlg)
	DDX_Control(pDX, IDC_TOGGLE_COMBO, m_newToggle);
	DDX_Control(pDX, IDC_TRAVEL_TIME2, m_newTravelTime);
	DDX_Control(pDX, IDC_TRAVEL_TIME_PAGE2, m_newTravelTimePage);
	DDX_Control(pDX, IDC_DIMLV_COMBO, m_newDimLvl);
	DDX_Control(pDX, IDC_DIMMD_COMBO, m_newDimMode);
	DDX_Control(pDX, IDC_CUR_DIMLV, m_currDimLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_currDimMode);
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_TRAVEL_TIME, m_currTravelTime);
	DDX_Control(pDX, IDC_TRAVEL_TIME_PAGE, m_currTravelTimePage);
	DDX_Control(pDX, IDC_NEW_RFLASH, m_flashBR);
	DDX_Control(pDX, IDC_NEW_LFLASH, m_flashBL);
	DDX_Control(pDX, IDC_COMBO3, m_templateBR);
	DDX_Control(pDX, IDC_COMBO1, m_templateBL);
	DDX_Control(pDX, IDC_TEMPLT_LABEL_TR, m_templateLabelTR);
	DDX_Control(pDX, IDC_TEMPLT_LABEL_BR, m_templateLabelBR);
	DDX_Control(pDX, IDC_PAGEBR, m_pageBR);
	DDX_Control(pDX, IDC_PAGEBL, m_pageBL);
	DDX_Control(pDX, IDC_PAGETR, m_pageTR);
	DDX_Control(pDX, IDC_PAGETL, m_pageTL);
	DDX_Control(pDX, IDC_FLASH_LABEL_TR, m_flashLabelTR);
	DDX_Control(pDX, IDC_FLASH_LABEL_TL, m_flashLabelTL);
	DDX_Control(pDX, IDC_FLASH_LABEL_BR, m_flashLabelBR);
	DDX_Control(pDX, IDC_FLASH_LABEL_BL, m_flashLableBL);
	DDX_Control(pDX, IDC_ENABLE_TR, m_enableTR);
	DDX_Control(pDX, IDC_ENABLE_TL, m_enableTL);
	DDX_Control(pDX, IDC_ENABLE_BR, m_enableBR);
	DDX_Control(pDX, IDC_ENABLE_BL, m_enableBL);
	DDX_Control(pDX, IDC_CURR_RTMPL, m_templateTR);
	DDX_Control(pDX, IDC_CURR_LTMPL, m_templateTL);
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL, m_newPageTggl);
	DDX_Control(pDX, IDC_CURR_RFLASH, m_flashTR);
	DDX_Control(pDX, IDC_CURR_LFLASH, m_flashTL);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL, m_currPageTggl);
	DDX_Control(pDX, IDC_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_VMSVIEWER_TL, m_vmsCtrlTL);
	DDX_Control(pDX, IDC_VMSVIEWER_TR, m_vmsCtrlTR);
	DDX_Control(pDX, IDC_VMSVIEWER_BL, m_vmsCtrlBL);
	DDX_Control(pDX, IDC_VMSVIEWER_BR, m_vmsCtrlBR);
	//}}AFX_DATA_MAP
}

void CEMASVMSDefaultDlg::DoAction(CString sType, CString sCommand)
{
	try
	{
		if (sType == "EquipSingleSelection") {
			ShowCurrentStatus(sCommand);
			bSelected = TRUE;
		}
		if (sType == "EquipNoSelection") {
			bSelected = FALSE;
			EnableCurrentPanel(FALSE);
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::DoAction", "Error occurred");
	}
}

CString CEMASVMSDefaultDlg::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

void CEMASVMSDefaultDlg::InitDialog()
{
	sMode = "Init";
	InitTL();
	InitTR();
	InitBL();
	InitBR();
	InitToggleCtrl();
	InitFlashCtrl();
	//SetCurrToggleMode();
	InitDimCtrl();
	InitPageToggleCtrl();
	EnableCurrentPanel(TRUE);
	EnableProposedPanel(FALSE);
	EnableConfirmCancelClear(FALSE);
	InitPalette();
}

void CEMASVMSDefaultDlg::InitPageToggleCtrl()
{
	SetButtonUnToggled();
	bToggled = FALSE;
}

void CEMASVMSDefaultDlg::InitPalette()
{
	vms::initEmasVmsPalette(m_vmsCtrlTL);
	vms::initEmasVmsPalette(m_vmsCtrlTR);
	vms::initEmasVmsPalette(m_vmsCtrlBL);
	vms::initEmasVmsPalette(m_vmsCtrlBR);
}

void CEMASVMSDefaultDlg::InitToggleCtrl()
{
	m_newToggle.ResetContent();
	m_newToggle.AddString("No toggle");
	m_newToggle.AddString("Toggle");
	m_newToggle.AddString("Scroll up");
	m_newToggle.SetCurSel(-1);
}

void CEMASVMSDefaultDlg::InitFlashCtrl()
{
	m_flashBL.ResetContent();
	m_flashBL.AddString("Normal");
	m_flashBL.AddString("Flash All");
	m_flashBL.AddString("Flash Text only");
	m_flashBL.AddString("Flash Graphic only");
	m_flashBL.SetCurSel(-1);

	m_flashBR.ResetContent();
	m_flashBR.AddString("Normal");
	m_flashBR.AddString("Flash All");
	m_flashBR.AddString("Flash Text only");
	m_flashBR.AddString("Flash Graphic only");
	m_flashBR.SetCurSel(-1);
}

void CEMASVMSDefaultDlg::InitDimCtrl()
{
	CString dimLvl;
	m_newDimLvl.ResetContent();
	for (int i = 1; i < 12; ++i) {
		dimLvl.Format("Level %d", i);
		m_newDimLvl.AddString(dimLvl);
	}
	dimLvl.Format("Level %d", GetCurrDimLvl());
	m_newDimLvl.SetCurSel(-1);

	CString dimMode;
	m_newDimMode.ResetContent();
	m_newDimMode.AddString("Manual");
	m_newDimMode.AddString("Automatic");
	m_newDimMode.AddString("Timetable");
	m_newDimMode.SetCurSel(-1);
}

void CEMASVMSDefaultDlg::InitTL()
{
	try {
		m_vmsCtrlTL.setITS("EMAS");
		m_vmsCtrlTL.setEqtType("FGVMS");
		m_vmsCtrlTL.setContentFromStringEmas(GetDefaultVms(), GetDefaultVmsPage());
		m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTL.setCurrentPage(1);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateTL();
}

void CEMASVMSDefaultDlg::InitTR()
{
	try {
		m_vmsCtrlTR.setITS("EMAS");
		m_vmsCtrlTR.setEqtType("FGVMS");
		m_vmsCtrlTR.setContentFromStringEmas(GetDefaultVms(), GetDefaultVmsPage());
		m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTR.setCurrentPage(2);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateTR();
}

void CEMASVMSDefaultDlg::InitBL()
{
	try {
		m_vmsCtrlBL.setITS("EMAS");
		m_vmsCtrlBL.setEqtType("FGVMS");
		m_vmsCtrlBL.setContentFromStringEmas(GetDefaultVms(), GetDefaultVmsPage());
		m_vmsCtrlBL.setModeAll(VMS_BLANK);
		m_vmsCtrlBL.setCurrentPage(1);
		m_vmsCtrlBL.setEnableAll(FALSE);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateBL();
}

void CEMASVMSDefaultDlg::InitBR()
{
	try {
		m_vmsCtrlBR.setITS("EMAS");
		m_vmsCtrlBR.setEqtType("FGVMS");
		m_vmsCtrlBR.setContentFromStringEmas(GetDefaultVms(), GetDefaultVmsPage());
		m_vmsCtrlBR.setModeAll(VMS_BLANK);
		m_vmsCtrlBR.setCurrentPage(2);
		m_vmsCtrlBR.setEnableAll(FALSE);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateBR();
}

void CEMASVMSDefaultDlg::UpdateTL()
{
	if (!bToggled) {
		m_vmsCtrlTL.setCurrentPage(1);
		m_pageTL.SetWindowText(MapPageNo(1));
	}
	else {
		m_vmsCtrlTL.setCurrentPage(3);
		m_pageTL.SetWindowText(MapPageNo(3));
	}

	if (m_vmsCtrlTL.isCurrentPageEnabled()) {
		m_enableTL.SetCheck(BST_CHECKED);
		int pageNo = m_vmsCtrlTL.getCurrentPageNo();
		m_flashTL.SetWindowText(vms::getFlashName(m_stCurrEmasVms.pages[pageNo-1].iPageMode));
		m_templateTL.SetWindowText(vms::getTemplateName(m_vmsCtrlTL.getCurrentTemplateId()));
		ShowWindowTL();
	}
	else {
		m_enableTL.SetCheck(BST_UNCHECKED);
		m_flashTL.SetWindowText("");
		m_templateTL.SetWindowText("");
		ShowWindowTL();
	}
	m_vmsCtrlTL.Invalidate();
	m_vmsCtrlTL.UpdateWindow();
}

void CEMASVMSDefaultDlg::UpdateTR()
{
	if (bToggled)
		ShowWindowTR();
	else {
		m_vmsCtrlTR.setCurrentPage(2);
		m_pageTR.SetWindowText(MapPageNo(2));

		if (m_vmsCtrlTR.isCurrentPageEnabled()) {
			m_enableTR.SetCheck(BST_CHECKED);
			int pageNo = m_vmsCtrlTR.getCurrentPageNo();
			m_flashTR.SetWindowText(vms::getFlashName(m_stCurrEmasVms.pages[pageNo-1].iPageMode));
			m_templateTR.SetWindowText(vms::getTemplateName(m_vmsCtrlTR.getCurrentTemplateId()));
			ShowWindowTR();
		}
		else {
			m_enableTR.SetCheck(BST_UNCHECKED);
			m_flashTR.SetWindowText("");
			m_templateTR.SetWindowText("");
			ShowWindowTR();
		}
	}
	m_vmsCtrlTR.Invalidate();
	m_vmsCtrlTR.UpdateWindow();
}

static void DeleteBlankTemplate(CComboBox& combo)
{
	for(int i = 0; i < combo.GetCount(); ++i)
	{
		CString label;
		combo.GetLBText(i, label);
		if (StringUtil::IsMatch("blank", label))
		{
			combo.DeleteString(i);
		}
	}
}

void CEMASVMSDefaultDlg::UpdateBL()
{
	if (!bToggled) {
		m_vmsCtrlBL.setCurrentPage(1);
		m_pageBL.SetWindowText(MapPageNo(1));
		DeleteBlankTemplate(m_templateBL);
		m_templateBL.InsertString(0, GetBlankTemplateName());
	}
	else {
		m_vmsCtrlBL.setCurrentPage(3);
		m_pageBL.SetWindowText(MapPageNo(3));
		DeleteBlankTemplate(m_templateBL);
	}

	if (m_vmsCtrlBL.isCurrentPageEnabled()) {
		m_enableBL.SetCheck(BST_CHECKED);
		int pageNo = m_vmsCtrlBL.getCurrentPageNo();
		m_flashBL.SetCurSel(m_flashBL.FindString(0, vms::getFlashName(m_stNewEmasVms.pages[pageNo-1].iPageMode)));
		m_templateBL.SelectString(-1, vms::getTemplateName(m_vmsCtrlBL.getCurrentTemplateId()));
		m_flashBL.EnableWindow(TRUE);
		m_templateBL.EnableWindow(TRUE);
	}
	else {
		m_enableBL.SetCheck(BST_UNCHECKED);
		m_flashBL.SetCurSel(-1);
		m_templateBL.SetCurSel(-1);
		m_flashBL.EnableWindow(FALSE);
		m_templateBL.EnableWindow(FALSE);
	}

	if (StringUtil::IsMatch(sMode, "Add") || StringUtil::IsMatch(sMode, "Modify"))
	{
		if (GetNewDisplayMode() == 1 || GetNewDisplayMode() == 3) // Show travel time
		{
			if (bToggled)
			{
				m_enableBL.EnableWindow(FALSE);
			}
			else
			{
				m_enableBL.EnableWindow(TRUE);
			}
		}
		else
		{
			m_enableBL.EnableWindow(TRUE);
		}
	}

	ShowWindowBL();
	m_vmsCtrlBL.Invalidate();
	m_vmsCtrlBL.UpdateWindow();
}

void CEMASVMSDefaultDlg::UpdateBR()
{
	DeleteBlankTemplate(m_templateBR);

	if (bToggled) {
		ShowWindowBR();
	}
	else {
		m_vmsCtrlBR.setCurrentPage(2);
		m_pageBR.SetWindowText(MapPageNo(2));

		if (m_vmsCtrlBR.isCurrentPageEnabled()) {
			m_enableBR.SetCheck(BST_CHECKED);
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			m_flashBR.SetCurSel(m_flashBR.FindString(0,
				vms::getFlashName(m_stNewEmasVms.pages[pageNo-1].iPageMode)));
			m_templateBR.SelectString(-1,
				vms::getTemplateName(m_vmsCtrlBR.getCurrentTemplateId()));
			m_flashBR.EnableWindow(TRUE);
			m_templateBR.EnableWindow(TRUE);
		}
		else {
			m_enableBR.SetCheck(BST_UNCHECKED);
			m_flashBR.SetCurSel(-1);
			m_templateBR.SetCurSel(-1);
			m_flashBR.EnableWindow(FALSE);
			m_templateBR.EnableWindow(FALSE);
		}
		ShowWindowBR();
	}

	m_vmsCtrlBR.Invalidate();
	m_vmsCtrlBR.UpdateWindow();
}

int CEMASVMSDefaultDlg::GetTemplateType()
{
	for (int i = 1; i <= NoOfPage; ++i)
	{
		if (m_vmsCtrlBL.isPageEnabled(i))
		{
			CString templateId = m_vmsCtrlBL.getTemplateId(i);
			log.TraceFormat("CEMASVMSDefaultDlg::GetTemplateTypeBL", "Page:%d, template:%s", i, templateId);
			if(IsBlankTemplate(templateId))
			{
				continue;
			}
			else if (IsHybridTravelTimeTemplate(templateId))
			{
				return 2;
			}
			else
			{
				return 1;
			}
		}
	}

	for (int j = 1; j <= NoOfPage; ++j)
	{
		if (m_vmsCtrlBR.isPageEnabled(j))
		{
			CString templateId = m_vmsCtrlBR.getTemplateId(j);
			log.TraceFormat("CEMASVMSDefaultDlg::GetTemplateTypeBR", "Page:%d, template:%s", j, templateId);
			if(IsBlankTemplate(templateId))
			{
				continue;
			}
			else if (IsHybridTravelTimeTemplate(templateId))
			{
				return 2;
			}
			else
			{
				return 1;
			}
		}
	}

	return 0;
}

void CEMASVMSDefaultDlg::UpdateDisplayModeControls()
{
	log.Trace("CEMASVMSDefaultDlg::UpdateDisplayModeControls", "start.");
	int templateType = this->GetTemplateType(); // 0: Undefined or Blank, 1: Non-hybrid, 2: Hybrid
	switch(templateType)
	{
		case 0:
			{
				m_newTravelTime.EnableWindow(TRUE);
				if (m_newTravelTime.GetCheck() == BST_CHECKED)
				{
					if (SupportHybrid())
					{
						m_newTravelTimePage.EnableWindow(TRUE);
					}
				}
				else
				{
					m_newTravelTimePage.EnableWindow(FALSE);
				}
			}
			break;
		case 1:
			{
				m_newTravelTime.EnableWindow(TRUE);
				m_newTravelTimePage.EnableWindow(FALSE);
				m_newTravelTimePage.SetCheck(BST_UNCHECKED);
			}
			break;
		case 2:
			{
				m_newTravelTime.EnableWindow(FALSE);
				m_newTravelTime.SetCheck(BST_CHECKED);
				if (SupportHybrid())
				{
					m_newTravelTimePage.EnableWindow(FALSE);
					m_newTravelTimePage.SetCheck(BST_CHECKED);
				}
			}
			break;
	}

	log.Trace("CEMASVMSDefaultDlg::UpdateDisplayModeControls", "end.");
}

void CEMASVMSDefaultDlg::ShowWindowTL()
{
	if (m_vmsCtrlTL.isCurrentPageEnabled())
		m_vmsCtrlTL.ShowWindow(TRUE);
	else
		m_vmsCtrlTL.ShowWindow(FALSE);
	m_flashTL.ShowWindow(TRUE);
	m_templateTL.ShowWindow(TRUE);
	m_pageTL.ShowWindow(TRUE);
}

void CEMASVMSDefaultDlg::ShowWindowTR()
{
	if (!bToggled) {
		if (m_vmsCtrlTR.isCurrentPageEnabled())
			m_vmsCtrlTR.ShowWindow(TRUE);
		else
			m_vmsCtrlTR.ShowWindow(FALSE);
		m_flashTR.ShowWindow(TRUE);
		m_templateTR.ShowWindow(TRUE);
		m_pageTR.ShowWindow(TRUE);
		m_templateLabelTR.ShowWindow(TRUE);
		m_flashLabelTR.ShowWindow(TRUE);
		m_enableTR.ShowWindow(TRUE);
	}
	else {
		m_vmsCtrlTR.ShowWindow(FALSE);
		m_flashTR.ShowWindow(FALSE);
		m_templateTR.ShowWindow(FALSE);
		m_pageTR.ShowWindow(FALSE);
		m_templateLabelTR.ShowWindow(FALSE);
		m_flashLabelTR.ShowWindow(FALSE);
		m_enableTR.ShowWindow(FALSE);
	}
}

void CEMASVMSDefaultDlg::ShowWindowBL()
{
	if (m_vmsCtrlBL.isCurrentPageEnabled())
		m_vmsCtrlBL.ShowWindow(TRUE);
	else
		m_vmsCtrlBL.ShowWindow(FALSE);
	m_flashBL.ShowWindow(TRUE);
	m_templateBL.ShowWindow(TRUE);
	m_pageBL.ShowWindow(TRUE);
}

void CEMASVMSDefaultDlg::ShowWindowBR()
{
	if (!bToggled) {
		if (m_vmsCtrlBR.isCurrentPageEnabled())
			m_vmsCtrlBR.ShowWindow(TRUE);
		else
			m_vmsCtrlBR.ShowWindow(FALSE);
		m_flashBR.ShowWindow(TRUE);
		m_templateBR.ShowWindow(TRUE);
		m_pageBR.ShowWindow(TRUE);
		m_templateLabelBR.ShowWindow(TRUE);
		m_flashLabelBR.ShowWindow(TRUE);
		m_enableBR.ShowWindow(TRUE);
	}
	else {
		m_vmsCtrlBR.ShowWindow(FALSE);
		m_flashBR.ShowWindow(FALSE);
		m_templateBR.ShowWindow(FALSE);
		m_pageBR.ShowWindow(FALSE);
		m_templateLabelBR.ShowWindow(FALSE);
		m_flashLabelBR.ShowWindow(FALSE);
		m_enableBR.ShowWindow(FALSE);
	}
}

void CEMASVMSDefaultDlg::SetCurrDim()
{
	m_currDimMode.SetWindowText(vms::getEmasDimModeName(GetCurrDimMode()));

	CString dimLvl;
	dimLvl.Format("Level %d", GetCurrDimLvl());
	m_currDimLvl.SetWindowText(dimLvl);
}

void CEMASVMSDefaultDlg::SetCurrToggleMode()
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

void CEMASVMSDefaultDlg::SetCurrTravelTime()
{
	if (GetCurrDisplayMode() == 1) {
		m_currTravelTime.SetCheck(BST_CHECKED);
		m_currTravelTimePage.SetCheck(BST_UNCHECKED);
	}
	if (GetCurrDisplayMode() == 2) {
		m_currTravelTime.SetCheck(BST_UNCHECKED);
		m_currTravelTimePage.SetCheck(BST_UNCHECKED);
	}
	if (GetCurrDisplayMode() == 3) {
		m_currTravelTime.SetCheck(BST_CHECKED);
		m_currTravelTimePage.SetCheck(BST_CHECKED);
	}
}

void CEMASVMSDefaultDlg::SetNewDim()
{
	m_newDimMode.SetCurSel(m_newDimMode.FindString(-1, vms::getEmasDimModeName(GetNewDimMode())));

	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));
}

void CEMASVMSDefaultDlg::SetNewToggleMode()
{
	if (GetNewToggleMode() == 0) {
		m_newToggle.SetCurSel(0);
	}
	if (GetNewToggleMode() == 1) {
		m_newToggle.SetCurSel(1);
	}
	if (GetNewToggleMode() == 2) {
		m_newToggle.SetCurSel(2);
	}
}

void CEMASVMSDefaultDlg::SetNewTravelTime()
{
	log.Trace("CEMASVMSDefaultDlg::SetNewTravelTime", "start.");
	if (GetNewDisplayMode() == 1) {
		m_newTravelTime.SetCheck(BST_CHECKED);
		if (SupportHybrid())
		{
			m_newTravelTimePage.EnableWindow(TRUE);
			m_newTravelTimePage.SetCheck(BST_UNCHECKED);
		}
	}
	if (GetNewDisplayMode() == 2) {
		m_newTravelTime.SetCheck(BST_UNCHECKED);
		m_newTravelTimePage.EnableWindow(FALSE);
		m_newTravelTimePage.SetCheck(BST_UNCHECKED);
	}
	if (GetNewDisplayMode() == 3) {
		m_newTravelTime.SetCheck(BST_CHECKED);
		if (SupportHybrid())
		{
			m_newTravelTimePage.EnableWindow(TRUE);
			m_newTravelTimePage.SetCheck(BST_CHECKED);
		}
	}

	UpdatePageFromTravelTime(TRUE);
	log.Trace("CEMASVMSDefaultDlg::SetNewTravelTime", "end.");
}

void CEMASVMSDefaultDlg::ResetNewDim()
{
	m_newDimMode.SetCurSel(-1);
	m_newDimLvl.SetCurSel(-1);
}

void CEMASVMSDefaultDlg::ResetNewToggleMode()
{
	m_newToggle.SetCurSel(-1);
}

void CEMASVMSDefaultDlg::ResetNewTravelTime()
{
	m_newTravelTime.SetCheck(BST_UNCHECKED);
	m_newTravelTimePage.SetCheck(BST_UNCHECKED);
}

void CEMASVMSDefaultDlg::SetCurrentPanel(const CString& encodedStr)
{
	m_vmsCtrlTL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
	UpdateTL();

	m_vmsCtrlTR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
	UpdateTR();
}

void CEMASVMSDefaultDlg::SetProposedPanel(const CString& encodedStr)
{
	log.Trace("CEMASVMSDefaultDlg::SetProposedPanel", "start.");
	m_vmsCtrlBL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
	UpdateBL();

	m_vmsCtrlBR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
	UpdateBR();
	log.Trace("CEMASVMSDefaultDlg::SetProposedPanel", "end.");
}

void CEMASVMSDefaultDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_vmsCtrlTL.EnableWindow(bEnable);
	m_vmsCtrlTR.EnableWindow(bEnable);
}

void CEMASVMSDefaultDlg::EnableProposedPanel(BOOL bEnable)
{
	m_vmsCtrlBL.EnableWindow(bEnable);
	m_flashBL.EnableWindow(bEnable);
	m_templateBL.EnableWindow(bEnable);
	m_enableBL.EnableWindow(bEnable);

	m_vmsCtrlBR.EnableWindow(bEnable);
	m_flashBR.EnableWindow(bEnable);
	m_templateBR.EnableWindow(bEnable);
	m_enableBR.EnableWindow(bEnable);

	m_newTravelTime.EnableWindow(bEnable);
	if (SupportHybrid())
	{
		m_newTravelTimePage.EnableWindow(bEnable);
	}

	m_newToggle.EnableWindow(bEnable);
	m_newDimMode.EnableWindow(bEnable);
	m_newDimLvl.EnableWindow(bEnable);

	for(int i = 1; i <= NoOfPage; i++)
	{
		m_vmsCtrlBL.setEnable(i, bEnable);
		m_vmsCtrlBR.setEnable(i, bEnable);
	}

	UpdateBL();
	UpdateBR();
}

void CEMASVMSDefaultDlg::EnableConfirmCancelClear(BOOL bEnable)
{
	m_Confirm.EnableWindow(bEnable);
	m_Cancel.EnableWindow(bEnable);
	m_Clear.EnableWindow(bEnable);
}

void CEMASVMSDefaultDlg::ShowCurrentStatus(CString encodedStr)
{
	CGlobeVar::ST_EMASVMS stTemp = m_stCurrEmasVms;
	m_stCurrEmasVms.Reset();
	try {
		//Extract dim mode
		int nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrDimMode(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract dim level
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrDimLvl(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract display mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrDisplayMode(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract toggle mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrToggleMode(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract message priority
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrMessagePriority(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract Page mode (aka flash mode)
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			vms::applyFlash(m_stCurrEmasVms, encodedStr.Left(nPos));
		}
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract Page content
		//log.Trace("ShowCurrentStatus()", encodedStr);
		vms::fromString(m_stCurrEmasVms, encodedStr);
		m_vmsCtrlTL.EnableWindow(TRUE);
		m_vmsCtrlTR.EnableWindow(TRUE);
		SetCurrentPanel(encodedStr);
		ResetProposedVms(VMS_BLANK);
		SetCurrDim();
		SetCurrToggleMode();
		SetCurrTravelTime();

		return;
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		m_stCurrEmasVms = stTemp;
		return;
	}
}

void CEMASVMSDefaultDlg::ShowNewStatus()
{
	try {
		SetNewToggleMode();
		SetNewTravelTime();
		SetNewDim();

		CString encodedStr = vms::toString(m_stNewEmasVms);
		m_vmsCtrlBL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlBR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlBL.setModeAll(VMS_ALL_EDITABLE);
		m_vmsCtrlBR.setModeAll(VMS_ALL_EDITABLE);

		m_vmsCtrlBL.Invalidate();
		m_vmsCtrlBL.UpdateWindow();
		m_vmsCtrlBR.Invalidate();
		m_vmsCtrlBR.UpdateWindow();

		UpdateDisplayModeControls();
		UpdateBL();
		UpdateBR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEMASVMSDefaultDlg::ShowNewStatus() " + ex.getMessage());
	}
}

void CEMASVMSDefaultDlg::ResetCurrentVms()
{
	m_vmsCtrlTL.reset();
	m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);	//Always not editable
	UpdateTL();

	m_vmsCtrlTR.reset();
	m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);	//Always not editable
	UpdateTR();
}

void CEMASVMSDefaultDlg::ResetProposedVms(int mode)
{
	m_vmsCtrlBL.reset();
	m_vmsCtrlBL.setModeAll(mode);
	UpdateTL();

	m_vmsCtrlBR.reset();
	m_vmsCtrlBR.setModeAll(mode);
	UpdateTR();
}

BOOL CEMASVMSDefaultDlg::IsReadyToEnable(int pageNo)
{
	for (int i = 1; i < pageNo; ++i)
		if ((!m_vmsCtrlBL.isPageEnabled(i)) ||
			   (m_vmsCtrlBL.getModeByPage(i) == VMS_BLANK))
			return FALSE;
	return TRUE;
}

BOOL CEMASVMSDefaultDlg::IsReadyToDisable(int pageNo)
{
	for (int i = NoOfPage; i > pageNo; --i)
		if (m_vmsCtrlBL.isPageEnabled(i))
			return FALSE;
	return TRUE;
}

void CEMASVMSDefaultDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
}

void CEMASVMSDefaultDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
}

BEGIN_MESSAGE_MAP(CEMASVMSDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CEMASVMSDefaultDlg)
	ON_BN_CLICKED(IDC_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_ENABLE_BL, OnEnableBL)
	ON_BN_CLICKED(IDC_ENABLE_BR, OnEnableBR)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL, OnCurPageTggl)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL, OnNewPageTggl)
	ON_CONTROL(VMS_CHANGED, IDC_VMSVIEWER_BL, OnBLOk)
	ON_CONTROL(VMS_CHANGED, IDC_VMSVIEWER_BR, OnBROk)
	ON_CBN_SELCHANGE(IDC_COMBO1, OnSelchangeTemplateBL)
	ON_CBN_SELCHANGE(IDC_COMBO3, OnSelchangeTemplateBR)
	ON_CBN_SELCHANGE(IDC_DIMMD_COMBO, OnSelchangeDimMode)
	ON_CBN_SELCHANGE(IDC_DIMLV_COMBO, OnSelchangeDimLvl)
	ON_CBN_SELCHANGE(IDC_TOGGLE_COMBO, OnSelchangeToggleCombo)
	ON_CBN_SELCHANGE(IDC_NEW_LFLASH, OnSelchangeFlashBL)
	ON_CBN_SELCHANGE(IDC_NEW_RFLASH, OnSelchangeFlashBR)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_TRAVEL_TIME2, OnNewTravelTimeChkBox)
	ON_BN_CLICKED(IDC_TRAVEL_TIME_PAGE2, OnNewTravelTimePageChkBox)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/*virtual*/ BOOL CEMASVMSDefaultDlg::OnInitDialog()
{
	try
	{
		CDialog::OnInitDialog();
		InitDialog();

		return TRUE; // return TRUE unless you set the focus to a control
		// EXCEPTION: OCX Property Pages should return FALSE
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CEMASVMSDefaultDlg::OnSelchangeTemplateBL()
{
	try
	{
		CString templateName = "";
		m_templateBL.GetLBText(m_templateBL.GetCurSel(), templateName);
		log.TraceFormat("CEMASVMSDefaultDlg::OnSelchangeTemplateBL", "templateName:%s", templateName);
		m_vmsCtrlBL.setTemplateIdCurrentPage(getTemplateId(templateName));
		m_vmsCtrlBL.setCurrentPageEnable(TRUE);
		m_vmsCtrlBL.setModeCurrentPage(VMS_ALL_EDITABLE);

		int pageNo = m_vmsCtrlBL.getCurrentPageNo();
		m_vmsCtrlBR.setTemplateId(pageNo, getTemplateId(templateName));
		m_vmsCtrlBR.setEnable(pageNo, TRUE);
		m_vmsCtrlBR.setMode(pageNo, VMS_ALL_EDITABLE);

		UpdateDisplayModeControls();
		UpdateBL();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeTemplateBL", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnSelchangeTemplateBR()
{
	try
	{
		CString templateName = "";
		m_templateBR.GetLBText(m_templateBR.GetCurSel(), templateName);
		log.TraceFormat("CEMASVMSDefaultDlg::OnSelchangeTemplateBR", "templateName:%s", templateName);
		m_vmsCtrlBR.setTemplateIdCurrentPage(getTemplateId(templateName));
		m_vmsCtrlBR.setCurrentPageEnable(TRUE);
		m_vmsCtrlBR.setModeCurrentPage(VMS_ALL_EDITABLE);

		int pageNo = m_vmsCtrlBR.getCurrentPageNo();
		m_vmsCtrlBL.setTemplateId(pageNo, getTemplateId(templateName));
		m_vmsCtrlBL.setEnable(pageNo, TRUE);
		m_vmsCtrlBL.setMode(pageNo, VMS_ALL_EDITABLE);

		UpdateDisplayModeControls();
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeTemplateBR", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnSelchangeFlashBL()
{
	try
	{
		CString flashName = "";
		m_flashBL.GetLBText(m_flashBL.GetCurSel(), flashName);
		int pageNo = m_vmsCtrlBL.getCurrentPageNo();
		m_stNewEmasVms.pages[pageNo-1].iPageMode = vms::getFlashCode(flashName);
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeFlashBL", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnSelchangeFlashBR()
{
	try
	{
		CString flashName = "";
		m_flashBR.GetLBText(m_flashBR.GetCurSel(), flashName);
		int pageNo = m_vmsCtrlBR.getCurrentPageNo();
		m_stNewEmasVms.pages[pageNo-1].iPageMode = vms::getFlashCode(flashName);
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeFlashBR", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnSelchangeDimMode()
{
	try
	{
		CString dimModeStr;
		m_newDimMode.GetLBText(m_newDimMode.GetCurSel(), dimModeStr);
		SetNewDimMode(vms::getEmasDimModeCode(dimModeStr));
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeDimMode", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnSelchangeDimLvl()
{
	try
	{
		CString dimLvlStr;
		m_newDimLvl.GetLBText(m_newDimLvl.GetCurSel(), dimLvlStr);
		CString dimLvl = dimLvlStr.Right(2);
		dimLvl.TrimLeft();
		dimLvl.TrimRight();
		SetNewDimLvl(atoi(dimLvl));
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeDimLvl", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnSelchangeToggleCombo()
{
	try
	{
		int curSel = m_newToggle.GetCurSel();
		SetNewToggleMode(curSel);
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnSelchangeToggleCombo", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnNewTravelTimeChkBox()
{
	try
	{
		if (m_newTravelTime.GetCheck() == BST_CHECKED) {
			int templateType = this->GetTemplateType();
			if (templateType == 0 && SupportHybrid())
			{
				m_newTravelTimePage.EnableWindow(TRUE);
				m_newTravelTimePage.SetCheck(BST_UNCHECKED);
			}

			SetNewDisplayMode(1);
			UpdatePageFromTravelTime(FALSE);
		}
		else {
			m_newTravelTimePage.EnableWindow(FALSE);
			m_newTravelTimePage.SetCheck(BST_UNCHECKED);
			SetNewDisplayMode(2);
			UpdatePageFromTravelTime(TRUE);
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnNewTravelTimeChkBox", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::UpdatePageFromTravelTime(BOOL reloadTemplateList)
{
	if (GetNewDisplayMode() == 1) {
		m_vmsCtrlBR.setEnable(3, FALSE);
		m_vmsCtrlBL.setEnable(3, FALSE);
	}
	else {
		m_newTravelTimePage.EnableWindow(FALSE);
		if (IsReadyToEnable(3)) {
			m_vmsCtrlBR.setEnable(3, TRUE);
			m_vmsCtrlBL.setEnable(3, TRUE);
		}
	}

	if (reloadTemplateList)
	{
		InitTemplateList(m_templateBL);
		InitTemplateList(m_templateBR);
	}

	UpdateBL();
	UpdateBR();
}

void CEMASVMSDefaultDlg::OnNewTravelTimePageChkBox()
{
	try
	{
		if(m_newTravelTimePage.GetCheck() == BST_CHECKED)
		{
			SetNewDisplayMode(3);
		}
		else
		{
			SetNewDisplayMode(1);
		}

		InitTemplateList(m_templateBL);
		InitTemplateList(m_templateBR);
		UpdateBL();
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnNewTravelTimePageChkBox", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnModify()
{
	try
	{
		log.Trace("CEMASVMSDefaultDlg::OnModify", "start.");
		ASSERT(sMode == "Init");
		if (bSelected)
		{
			sMode = "Modify";

			CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
			pParentWnd->DoAction("Lock", "");

			m_stNewEmasVms = m_stCurrEmasVms;
			log.TraceFormat("CEMASVMSDefaultDlg::OnModify", "Display mode:%d, Dim level:%d", GetNewDisplayMode(), m_stNewEmasVms.iDimLvl);

			//EnableCurrentPanel(FALSE);
			EnableProposedPanel(TRUE);
			SetNewTravelTime();
			SetNewToggleMode();
			SetNewDim();
			SetProposedPanel(m_vmsCtrlTL.exportToString(GetToggleDuration()));
			UpdateDisplayModeControls();

			m_vmsCtrlBL.setModeAll(VMS_ALL_EDITABLE);
			m_vmsCtrlBR.setModeAll(VMS_ALL_EDITABLE);
			UpdateBL();
			UpdateBR();

			m_Modify.EnableWindow(FALSE);
			EnableConfirmCancelClear(TRUE);
		}
		else
		{
			AfxMessageBox("Please select an item first");
		}

		log.Trace("CEMASVMSDefaultDlg::OnModify", "end.");
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnModify", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnConfirm()
{
	try
	{
		CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
		SetNewMessagePriority(DEFAULT_MSG_PRIORITY);
		CString newEncodedStr = FormMsgDefault(
			GetNewDimMode(),
			GetNewDimLvl(),
			GetNewDisplayMode(),
			GetNewToggleMode(),
			GetNewMessagePriority(),
			vms::extractFlash(m_stNewEmasVms),
			m_vmsCtrlBL.exportToString(GetToggleDuration()));

		pParentWnd->DoAction("Edit", newEncodedStr);
		SetCurrentPanel(m_vmsCtrlBL.exportToString(GetToggleDuration()));
		m_stCurrEmasVms = m_stNewEmasVms;

		m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);
		ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
		sMode = "Init";

		EnableCurrentPanel(TRUE);
		SetCurrTravelTime();
		SetCurrToggleMode();
		SetCurrDim();

		EnableProposedPanel(FALSE);
		ResetNewTravelTime();
		ResetNewToggleMode();
		ResetNewDim();

		m_Modify.EnableWindow(TRUE);
		pParentWnd->DoAction("Unlock", "");
		EnableConfirmCancelClear(FALSE);
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnConfirm", "Error occurred");
	}
}

CString CEMASVMSDefaultDlg::FormMsgDefault(int dimMode, int dimLevel, int displayMode, int toggleMode, int msgPriority, CString flashing, CString message)
{
	CString result;
	CStringArray controlTokens;
	controlTokens.Add(StringUtil::toString(dimMode));
	controlTokens.Add(StringUtil::toString(dimLevel));
	controlTokens.Add(StringUtil::toString(displayMode));
	controlTokens.Add(StringUtil::toString(toggleMode));
	controlTokens.Add(StringUtil::toString(msgPriority));
	controlTokens.Add(flashing);
	controlTokens.Add(message);
	StringUtil::Join(result, vms::getEMASMsgDelimiter(), controlTokens);
	log.TraceFormat("CEMASVMSControlDlg::FormMsgControl", "Result string - [%s]", result);
	return result;
}

void CEMASVMSDefaultDlg::OnCancel()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
		sMode = "Init";

		EnableCurrentPanel(TRUE);
		EnableProposedPanel(FALSE);
		ResetNewTravelTime();
		ResetNewToggleMode();
		ResetNewDim();

		CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
		pParentWnd->DoAction("Unlock", "");
		m_Modify.EnableWindow(TRUE);
		EnableConfirmCancelClear(FALSE);
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnCancel", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnClear()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		m_stNewEmasVms.Reset();
		vms::fromString(m_stNewEmasVms, GetDefaultVms());
		vms::applyFlash(m_stNewEmasVms, CString("0") + vms::getPageDelimiter() + "0"  + vms::getPageDelimiter() + "0");
		ShowNewStatus();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnClear", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnEnableBL()
{
	try
	{
		if (m_enableBL.GetCheck() == BST_CHECKED) {
			int pageNo = m_vmsCtrlBL.getCurrentPageNo();
			if (IsReadyToEnable(pageNo)) {
				m_vmsCtrlBL.setEnable(pageNo, TRUE);
				m_vmsCtrlBR.setEnable(pageNo, TRUE); //Also update BR
				m_stNewEmasVms.pages[pageNo-1].enabled = true;
			}
			else {
				AfxMessageBox("This page is not ready to be enabled. Enable and set content for previous page(s) first");
				m_enableBL.SetCheck(BST_UNCHECKED);
			}
		}
		else {
			int pageNo = m_vmsCtrlBL.getCurrentPageNo();
			if (IsReadyToDisable(pageNo)) {
				m_vmsCtrlBL.setEnable(pageNo, FALSE);
				m_vmsCtrlBR.setEnable(pageNo, FALSE); //Also update BR
				m_stNewEmasVms.pages[pageNo-1].enabled = false;
			}
			else {
				AfxMessageBox("This page is not ready to be disabled. Disable pages after this first");
				m_enableBL.SetCheck(BST_CHECKED);
			}
		}

		UpdateDisplayModeControls();
		UpdateBL();
		//log.Trace("OnEnableBL()", vms::extractFlash(m_stNewEmasVms));
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnEnableBL", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnEnableBR()
{
	try
	{
		if (m_enableBR.GetCheck() == BST_CHECKED)  {
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			if (IsReadyToEnable(pageNo)) {
				m_vmsCtrlBR.setEnable(pageNo, TRUE);
				m_vmsCtrlBL.setEnable(pageNo, TRUE); //Also update BL
				m_stNewEmasVms.pages[pageNo-1].enabled = true;
			}
			else {
				AfxMessageBox("This page is not ready to be enabled.\n Enable and set content for previous page(s) first");
				m_enableBR.SetCheck(BST_UNCHECKED);
			}
		}
		else {
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			if (IsReadyToDisable(pageNo)) {
				m_vmsCtrlBR.setEnable(pageNo, FALSE);
				m_vmsCtrlBL.setEnable(pageNo, FALSE); //Also update BL
				m_stNewEmasVms.pages[pageNo-1].enabled = false;
			}
			else {
				AfxMessageBox("This page is not ready to be disabled. Disable pages after this first");
				m_enableBR.SetCheck(BST_CHECKED);
			}
		}

		UpdateDisplayModeControls();
		UpdateBR();
		//log.Trace("OnEnableBR()", vms::extractFlash(m_stNewEmasVms));
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnEnableBR", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnCurPageTggl()
{
	try
	{
		OnPageToggle();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnCurPageTggl", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnNewPageTggl()
{
	try
	{
		OnPageToggle();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnNewPageTggl", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnPageToggle()
{
	try
	{
		if (!bToggled) {
			SetButtonToggled();
			bToggled = TRUE;
		}
		else {
			SetButtonUnToggled();
			bToggled = FALSE;
		}

		UpdateTL();
		UpdateTR();
		UpdateBL();
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnPageToggle", "Error occurred");
	}
}

//Synchronization between two controls
void CEMASVMSDefaultDlg::OnBLOk()
{
	try
	{
		m_vmsCtrlBR.setContentFromStringEmas(m_vmsCtrlBL.exportToString(GetToggleDuration()), GetDefaultVmsPage());
		m_vmsCtrlBR.setModeAll(VMS_ALL_EDITABLE);
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnBLOk", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::OnBROk()
{
	try
	{
		m_vmsCtrlBL.setContentFromStringEmas(m_vmsCtrlBR.exportToString(GetToggleDuration()), GetDefaultVmsPage());
		m_vmsCtrlBL.setModeAll(VMS_ALL_EDITABLE);
		UpdateBL();
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::OnBROk", "Error occurred");
	}
}

void CEMASVMSDefaultDlg::InitTemplateList(CComboBox& combo)
{
	log.Trace("CEMASVMSDefaultDlg::InitTemplateList", "start.");
	CStringArray idList;
	this->GetTemplateIdList(idList);
	std::vector<CString> templateIdList;
	if(this->GetNewDisplayMode() == 3)
	{
		templateIdList.push_back(blankTemplate);
		for (int i = 0; i < idList.GetSize(); ++i)
		{
			if (!IsHybridTravelTimeTemplate(idList.GetAt(i))) {
				continue;
			}

			templateIdList.push_back(idList.GetAt(i));
		}
	}
	else
	{
		for (int i = 0; i < idList.GetSize(); ++i)
		{
			if (IsHybridTravelTimeTemplate(idList.GetAt(i))) {
				continue;
			}

			templateIdList.push_back(idList.GetAt(i));
		}
	}

	CStringArray alist;
	this->GetTemplateList(templateIdList, alist);
	log.TraceFormat("CEMASVMSDefaultDlg::InitTemplateList", "Template list count:%d", alist.GetSize());
	InitTemplateId(templateIdList);
	combo.ResetContent();
	for (int i = 0; i < alist.GetSize(); ++i)
	{
		combo.AddString(alist.GetAt(i));
	}

	log.Trace("CEMASVMSDefaultDlg::InitTemplateList", "end.");
}

void CEMASVMSDefaultDlg::InitTemplateId(std::vector<CString> templateIdList)
{
	for (int i = 1; i <= NoOfPage; ++i)
	{
		CString templateId = m_vmsCtrlBL.getTemplateId(i);
		log.TraceFormat("CEMASVMSDefaultDlg::GetTemplateTypeBL", "Page:%d, template:%s", i, templateId);
		if (StringUtil::Contains(templateIdList, templateId))
		{
			continue;
		}
		else
		{
			if (i == 1)
			{
				m_vmsCtrlBR.setTemplateId(i, blankTemplate);
				m_vmsCtrlBL.setTemplateId(i, blankTemplate);
			}
			else if (this->GetNewDisplayMode() == 3)
			{
				m_vmsCtrlBR.setTemplateId(i, GetDefaultTemplateId(true));
				m_vmsCtrlBL.setTemplateId(i, GetDefaultTemplateId(true));
			}
			else
			{
				m_vmsCtrlBR.setTemplateId(i, GetDefaultTemplateId(false));
				m_vmsCtrlBL.setTemplateId(i, GetDefaultTemplateId(false));
			}
		}
	}

	for (int j = 1; j <= NoOfPage; ++j)
	{
		CString templateId = m_vmsCtrlBR.getTemplateId(j);
		log.TraceFormat("CEMASVMSDefaultDlg::GetTemplateTypeBR", "Page:%d, template:%s", j, templateId);
		if (StringUtil::Contains(templateIdList, templateId))
		{
			continue;
		}
		else
		{
			if (i == 1)
			{
				m_vmsCtrlBR.setTemplateId(j, blankTemplate);
				m_vmsCtrlBL.setTemplateId(j, blankTemplate);
			}
			else if (this->GetNewDisplayMode() == 3)
			{
				m_vmsCtrlBR.setTemplateId(j, GetDefaultTemplateId(true));
				m_vmsCtrlBL.setTemplateId(j, GetDefaultTemplateId(true));
			}
			else
			{
				m_vmsCtrlBR.setTemplateId(j, GetDefaultTemplateId(false));
				m_vmsCtrlBL.setTemplateId(j, GetDefaultTemplateId(false));
			}
		}
	}
}

bool CEMASVMSDefaultDlg::IsBlankTemplate(CString templateId)
{
	log.TraceFormat("CEMASVMSDefaultDlg::IsBlankTemplate", "Template id:%s", templateId);
	if(templateId.IsEmpty())
	{
		return false;
	}

	if(templateId.CompareNoCase(blankTemplate) == 0)
	{
		return true;
	}

	return false;
}

bool CEMASVMSDefaultDlg::IsHybridTravelTimeTemplate(CString templateId)
{
	if(templateId.IsEmpty())
	{
		return false;
	}

	std::vector<CString>::const_iterator it;
	for(it = hybridTravelTimeTemplate.begin(); it != hybridTravelTimeTemplate.end(); ++ it)
	{
		if(templateId.CompareNoCase(*it) == 0)
		{
			return true;
		}
	}

	return false;
}

short CEMASVMSDefaultDlg::GetToggleDurationByType(CString equipType)
{
	short duration = EquipmentControlUtil::GetToggleDuration(equipType);
	log.TraceFormat("CEMASVMSDefaultDlg::GetToggleDurationByType", "Toggle duration %d", duration);
	return duration;
}
