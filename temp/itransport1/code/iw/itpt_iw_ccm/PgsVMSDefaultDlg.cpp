// PgsVMSDefaultDlg.cpp: implementation of the CPgsVMSDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PgsVMSDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"
#include "SetTimeDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CPgsVMSDefaultDlg::CPgsVMSDefaultDlg(UINT nIdTemplate, CWnd* pParent /*= NULL*/)
	: CControllableDialog(nIdTemplate, pParent), sMode(_T("")),
	bSelected(FALSE), bToggled(FALSE)
{
}

CPgsVMSDefaultDlg::~CPgsVMSDefaultDlg()
{
}

void CPgsVMSDefaultDlg::InitDialog()
{
	sMode = "Init";
	InitTL();
	InitTR();
	InitBL();
	InitBR();
	InitPageToggleCtrl();
	InitPalette();
	InitMessageModeCombo();
	InitDisplayModeCombo();
	InitDimModeCombo();
	InitBrightLvlCombo();

	EnableCurrentPanel(TRUE);
	EnableProposedPanel(FALSE);
	EnableConfirmCancelClear(FALSE);
}

void CPgsVMSDefaultDlg::InitTL()
{
	try {
		m_vmsCtrlTL.setContentFromString(GetDefaultVms());
		m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTL.setCurrentPage(1);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateTL();
}

void CPgsVMSDefaultDlg::InitTR()
{
	try {
		m_vmsCtrlTR.setContentFromString(GetDefaultVms());
		m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTR.setCurrentPage(2);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateTR();
}

void CPgsVMSDefaultDlg::InitBL()
{
	try {
		m_vmsCtrlBL.setContentFromString(GetDefaultVms());
		m_vmsCtrlBL.setModeAll(VMS_BLANK);
		m_vmsCtrlBL.setCurrentPage(1);
		m_vmsCtrlBL.setEnableAll(FALSE);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateBL();
}

void CPgsVMSDefaultDlg::InitBR()
{
	try {
		m_vmsCtrlBR.setContentFromString(GetDefaultVms());
		m_vmsCtrlBR.setModeAll(VMS_BLANK);
		m_vmsCtrlBR.setCurrentPage(2);
		m_vmsCtrlBR.setEnableAll(FALSE);
	}
	catch (VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	UpdateBR();
}

void CPgsVMSDefaultDlg::InitPageToggleCtrl()
{
	SetButtonUnToggled();
	bToggled = FALSE;
}

void CPgsVMSDefaultDlg::InitMessageModeCombo()
{
	m_newMsgMode.ResetContent();
	m_newMsgMode.AddString(vms::getPgsMsgMode(0));
	m_newMsgMode.AddString(vms::getPgsMsgMode(1));
	m_newMsgMode.AddString(vms::getPgsMsgMode(2));
	m_newMsgMode.SetCurSel(1);
}

void CPgsVMSDefaultDlg::InitDisplayModeCombo()
{
	m_newDisplayMode.ResetContent();
	m_newDisplayMode.AddString(vms::getPgsDisplayMode(0));
	m_newDisplayMode.AddString(vms::getPgsDisplayMode(1));
	m_newDisplayMode.AddString(vms::getPgsDisplayMode(2));
	m_newDisplayMode.SetCurSel(0);
}

void CPgsVMSDefaultDlg::InitDimModeCombo()
{
	m_newDimMode.ResetContent();
	m_newDimMode.AddString(vms::getPgsDimModeName(0));
	m_newDimMode.AddString(vms::getPgsDimModeName(1));
	m_newDimMode.AddString(vms::getPgsDimModeName(2));
	m_newDimMode.AddString(vms::getPgsDimModeName(3));
	m_newDimMode.AddString(vms::getPgsDimModeName(4));
	m_newDimMode.SetCurSel(0);
}

void CPgsVMSDefaultDlg::InitBrightLvlCombo()
{
	m_newBrightLvl.ResetContent();
	for (int i = 0; i < 8; ++i) {
		CString brightLvl;
		brightLvl.Format("Level %d", i);
		m_newBrightLvl.AddString(brightLvl);
	}
	m_newBrightLvl.SetCurSel(0);
}

void CPgsVMSDefaultDlg::InitPalette()
{
	vms::initPgsVmsPalette(m_vmsCtrlTL);
	vms::initPgsVmsPalette(m_vmsCtrlTR);
	vms::initPgsVmsPalette(m_vmsCtrlBL);
	vms::initPgsVmsPalette(m_vmsCtrlBR);
}

void CPgsVMSDefaultDlg::DoAction(CString sType, CString sCommand)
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

CString CPgsVMSDefaultDlg::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

void CPgsVMSDefaultDlg::EnableConfirmCancelClear(BOOL bEnable)
{
	m_Confirm.EnableWindow(bEnable);
	m_Cancel.EnableWindow(bEnable);
	m_Clear.EnableWindow(bEnable);
}

void CPgsVMSDefaultDlg::ShowWindowTL()
{
	if (m_vmsCtrlTL.isCurrentPageEnabled())
		m_vmsCtrlTL.ShowWindow(TRUE);
	else
		m_vmsCtrlTL.ShowWindow(FALSE);
	m_pageTL.ShowWindow(TRUE);
}

void CPgsVMSDefaultDlg::ShowWindowTR()
{
	if (!bToggled) {
		if (m_vmsCtrlTR.isCurrentPageEnabled()) {
			m_vmsCtrlTR.ShowWindow(TRUE);
		}
		else {
			m_vmsCtrlTR.ShowWindow(FALSE);
		}
		m_pageTR.ShowWindow(TRUE);
	}
	else {
		m_vmsCtrlTR.ShowWindow(FALSE);
		m_pageTR.ShowWindow(FALSE);
	}
}

void CPgsVMSDefaultDlg::ShowWindowBL()
{
	if (m_vmsCtrlBL.isCurrentPageEnabled())
		m_vmsCtrlBL.ShowWindow(TRUE);
	else
		m_vmsCtrlBL.ShowWindow(FALSE);
	m_pageBL.ShowWindow(TRUE);
}

void CPgsVMSDefaultDlg::ShowWindowBR()
{
	if (!bToggled) {
		if (m_vmsCtrlBR.isCurrentPageEnabled())
			m_vmsCtrlBR.ShowWindow(TRUE);
		else
			m_vmsCtrlBR.ShowWindow(FALSE);
		m_pageBR.ShowWindow(TRUE);
	}
	else {
		m_vmsCtrlBR.ShowWindow(FALSE);
		m_pageBR.ShowWindow(FALSE);
	}
}

void CPgsVMSDefaultDlg::UpdateTL()
{
	if (!bToggled) {
		m_vmsCtrlTL.setCurrentPage(1);
		m_pageTL.SetWindowText(MapPageNo(1));
	}
	else {
		m_vmsCtrlTL.setCurrentPage(3);
		m_pageTL.SetWindowText(MapPageNo(3));
	}
	ShowWindowTL();

	m_vmsCtrlTL.Invalidate();
	m_vmsCtrlTL.UpdateWindow();
}

void CPgsVMSDefaultDlg::UpdateTR()
{
	if (bToggled) {
	}
	else {
		m_vmsCtrlTR.setCurrentPage(2);
		m_pageTR.SetWindowText(MapPageNo(2));
	}

	ShowWindowTR();
	m_vmsCtrlTR.Invalidate();
	m_vmsCtrlTR.UpdateWindow();
}

void CPgsVMSDefaultDlg::UpdateBL()
{
	if (!bToggled) {
		m_vmsCtrlBL.setCurrentPage(1);
		m_pageBL.SetWindowText(MapPageNo(1));
	}
	else {
		m_vmsCtrlBL.setCurrentPage(3);
		m_pageBL.SetWindowText(MapPageNo(3));
	}

	ShowWindowBL();
	m_vmsCtrlBL.Invalidate();
	m_vmsCtrlBL.UpdateWindow();
}

void CPgsVMSDefaultDlg::UpdateBR()
{
	if (bToggled) {
	}
	else {
		m_vmsCtrlBR.setCurrentPage(2);
		m_pageBR.SetWindowText(MapPageNo(2));
	}

	ShowWindowBR();
	m_vmsCtrlBR.Invalidate();
	m_vmsCtrlBR.UpdateWindow();
}

void CPgsVMSDefaultDlg::SetCurrentPanel(const CString& encodedStr)
{
	m_vmsCtrlTL.setContentFromString(encodedStr);
	UpdateTL();

	m_vmsCtrlTR.setContentFromString(encodedStr);
	UpdateTR();
}

void CPgsVMSDefaultDlg::SetProposedPanel(const CString& encodedStr)
{
	m_vmsCtrlBL.setContentFromString(encodedStr);
	UpdateBL();

	m_vmsCtrlBR.setContentFromString(encodedStr);
	UpdateBR();
}

void CPgsVMSDefaultDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
}

void CPgsVMSDefaultDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
}

void CPgsVMSDefaultDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_vmsCtrlTL.EnableWindow(bEnable);
	m_vmsCtrlTR.EnableWindow(bEnable);
}

void CPgsVMSDefaultDlg::EnableProposedPanel(BOOL bEnable)
{
	m_newMsgMode.EnableWindow(bEnable);
	m_newDisplayMode.EnableWindow(bEnable);
	m_newToggleTime.EnableWindow(bEnable);
	m_newScrollTime.EnableWindow(bEnable);
	m_newDimMode.EnableWindow(bEnable);
	m_newBrightLvl.EnableWindow(bEnable);

	m_vmsCtrlBL.EnableWindow(bEnable);
	m_vmsCtrlBR.EnableWindow(bEnable);
}

void CPgsVMSDefaultDlg::ResetProposedVms(int mode)
{
	m_vmsCtrlBL.reset();
	m_vmsCtrlBL.setModeAll(mode);
	UpdateTL();

	m_vmsCtrlBR.reset();
	m_vmsCtrlBR.setModeAll(mode);
	UpdateTR();
}

void CPgsVMSDefaultDlg::ShowCurrentStatus(CString encodedStr)
{
	CGlobeVar::ST_PGSVMS stTemp = m_stCurrPgsVms;
	m_stCurrPgsVms.Reset();
	try
	{
		//Extract dim mode
		int nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrDimMode(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid dim mode");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract bright level
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrBrightLvl(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid bright level");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract message mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrMessageMode(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid message mode");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract display mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrDisplayMode(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid display mode");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract toggle time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrToggleTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid toggle time");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract scrolling time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrScrollTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid scroll time");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract schedule flag
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			if (encodedStr.Left(nPos) == "T")
				SetCurrSchedule(true);
			if (encodedStr.Left(nPos) == "F")
				SetCurrSchedule(false);
		}
		else
			throw VmsException("Invalid schedule flag: " + encodedStr.Left(nPos) + " of " + encodedStr);
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract start time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrStartTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid start time");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract end time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetCurrEndTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid end time");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract Page content
		vms::fromString(m_stCurrPgsVms, encodedStr);
		m_vmsCtrlTL.EnableWindow(TRUE);
		m_vmsCtrlTR.EnableWindow(TRUE);
		SetCurrentPanel(encodedStr);
		ResetProposedVms(VMS_BLANK);
		SetCurrDimMode();
		SetCurrBrightLvl();
		SetCurrMessageMode();
		SetCurrDisplayMode();
		SetCurrToggleTime();
		SetCurrScrollTime();
		SetCurrSchedule();
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		m_stCurrPgsVms = stTemp;
		return;
	}
}

bool CPgsVMSDefaultDlg::IsValidToggleTime()
{
	CString toggleTime;
	m_newToggleTime.GetWindowText(toggleTime);
	int iToggleTime = strtol(toggleTime, NULL, 10);
	if (iToggleTime == 0)
		return false;
	else {
		if ((iToggleTime < 1) || (iToggleTime > 999))
			return false;
		else
			return true;
	}
}

bool CPgsVMSDefaultDlg::IsValidScrollTime()
{
	CString scrollTime;
	m_newScrollTime.GetWindowText(scrollTime);
	int iScrollTime = strtol(scrollTime, NULL, 10);
	if (iScrollTime == 0)
		return false;
	else {
		if ((iScrollTime < 1) || (iScrollTime > 999))
			return false;
		else
			return true;
	}
}

void CPgsVMSDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPgsVMSDefaultDlg)
	DDX_Control(pDX, IDC_VMSVIEWER_TL, m_vmsCtrlTL);
	DDX_Control(pDX, IDC_VMSVIEWER_TR, m_vmsCtrlTR);
	DDX_Control(pDX, IDC_VMSVIEWER_BL, m_vmsCtrlBL);
	DDX_Control(pDX, IDC_VMSVIEWER_BR, m_vmsCtrlBR);
	DDX_Control(pDX, IDC_CUR_MSG_MODE, m_currMsgMode);
	DDX_Control(pDX, IDC_CUR_DISPLAY_MODE, m_currDisplayMode);
	DDX_Control(pDX, IDC_CUR_TOGGLETM_LBL, m_currToggleTimeLbl);
	DDX_Control(pDX, IDC_CUR_SCROLLTM_LBL, m_currScrollTimeLbl);
	DDX_Control(pDX, IDC_CUR_TOGGLE_TIME, m_currToggleTime);
	DDX_Control(pDX, IDC_CUR_SCROLL_TIME, m_currScrollTime);
	DDX_Control(pDX, IDC_CUR_DIM_MODE, m_currDimMode);
	DDX_Control(pDX, IDC_CUR_BRIGHT_LVL, m_currBrightLvl);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL, m_currPageTggl);
	DDX_Control(pDX, IDC_CUR_SCHEDULE, m_currSchedule);
	DDX_Control(pDX, IDC_CUR_START_TIME, m_currStartTime);
	DDX_Control(pDX, IDC_CUR_END_TIME, m_currEndTime);
	DDX_Control(pDX, IDC_NEW_MSG_MODE, m_newMsgMode);
	DDX_Control(pDX, IDC_NEW_DISPLAY_MODE, m_newDisplayMode);
	DDX_Control(pDX, IDC_NEW_DIM_MODE, m_newDimMode);
	DDX_Control(pDX, IDC_NEW_BRIGHT_LVL, m_newBrightLvl);
	DDX_Control(pDX, IDC_NEW_TOGGLE_TIME, m_newToggleTime);
	DDX_Control(pDX, IDC_NEW_SCROLL_TIME, m_newScrollTime);
	DDX_Control(pDX, IDC_NEW_TOGGLETM_LBL, m_newToggleTimeLbl);
	DDX_Control(pDX, IDC_NEW_SCROLLTM_LBL, m_newScrollTimeLbl);
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL, m_newPageTggl);
	DDX_Control(pDX, IDC_NEW_SCHEDULE, m_newSchedule);
	DDX_Control(pDX, IDC_NEW_START_TIME, m_newStartTime);
	DDX_Control(pDX, IDC_NEW_END_TIME, m_newEndTime);
	DDX_Control(pDX, IDC_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_PAGEBR, m_pageBR);
	DDX_Control(pDX, IDC_PAGEBL, m_pageBL);
	DDX_Control(pDX, IDC_PAGETR, m_pageTR);
	DDX_Control(pDX, IDC_PAGETL, m_pageTL);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CPgsVMSDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CPgsVMSDefaultDlg)
	ON_BN_CLICKED(IDC_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_NEW_SCHEDULE, OnNewSchedule)
	ON_BN_CLICKED(IDC_NEW_START_TIME, OnNewStartTime)
	ON_BN_CLICKED(IDC_NEW_END_TIME, OnNewEndTime)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL, OnCurPageTggl)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL, OnNewPageTggl)
	ON_CBN_SELCHANGE(IDC_NEW_MSG_MODE, OnSelchangeMsgMode)
	ON_CBN_SELCHANGE(IDC_NEW_DISPLAY_MODE, OnSelchangeDisplayMode)
	ON_CBN_SELCHANGE(IDC_NEW_DIM_MODE, OnSelchangeDimMode)
	ON_CBN_SELCHANGE(IDC_NEW_BRIGHT_LVL, OnSelchangeBrightLvl)
	ON_CONTROL(VMS_CHANGED, IDC_VMSVIEWER_BL, OnBLOk)
	ON_CONTROL(VMS_CHANGED, IDC_VMSVIEWER_BR, OnBROk)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/*virtual*/
BOOL CPgsVMSDefaultDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	InitDialog();
	return TRUE;
}

/*virtual*/
void CPgsVMSDefaultDlg::OnModify()
{
	ASSERT(sMode == "Init");
	if (bSelected) {
		sMode = "Modify";

		CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", "");

		m_stNewPgsVms = m_stCurrPgsVms;
		SetNewDimMode();
		SetNewBrightLvl();
		SetNewMessageMode();
		SetNewDisplayMode();
		SetNewToggleTime();
		SetNewScrollTime();
		SetNewSchedule();
		SetProposedPanel(m_vmsCtrlTL.exportToString());
		m_vmsCtrlBL.setModeAll(VMS_NORMAL_EDITABLE);
		m_vmsCtrlBR.setModeAll(VMS_NORMAL_EDITABLE);
		EnableCurrentPanel(FALSE);
		EnableProposedPanel(TRUE);
		m_Modify.EnableWindow(FALSE);
		EnableConfirmCancelClear(TRUE);
	}
	else
		AfxMessageBox("Please select an item first");
}

void CPgsVMSDefaultDlg::OnConfirm()
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	CString newEncodedStr;
	newEncodedStr.Format("%d^%d^%d^%d^%d^%d^%s^%ld^%ld^%s",
			GetNewDimMode(),
			GetNewBrightLvl(),
			GetNewMessageMode(),
			GetNewDisplayMode(),
			GetNewToggleTime(),
			GetNewScrollTime(),
			IsNewSchedule()?"T":"F",
			GetNewStartTime(),
			GetNewEndTime(),
			m_vmsCtrlBL.exportToString());
	pParentWnd->DoAction("Edit", newEncodedStr);
	SetCurrentPanel(m_vmsCtrlBL.exportToString());
	m_stCurrPgsVms = m_stNewPgsVms;
	m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
	m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);

	UpdateTL();
	UpdateTR();
	SetCurrDimMode();
	SetCurrBrightLvl();
	SetCurrMessageMode();
	SetCurrDisplayMode();
	SetCurrToggleTime();
	SetCurrScrollTime();
	SetCurrSchedule();

	EnableCurrentPanel(TRUE);
	EnableProposedPanel(FALSE);
	pParentWnd->DoAction("Unlock", "");
	m_Modify.EnableWindow(TRUE);
	EnableConfirmCancelClear(FALSE);
}

void CPgsVMSDefaultDlg::OnCancel()
{
	ASSERT((sMode == "Add") || (sMode == "Modify"));
	ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
	sMode = "Init";

	EnableCurrentPanel(TRUE);
	EnableProposedPanel(FALSE);

	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", "");
	m_Modify.EnableWindow(TRUE);
	EnableConfirmCancelClear(FALSE);
}

void CPgsVMSDefaultDlg::OnClear()
{
	ASSERT((sMode == "Add") || (sMode == "Modify"));
	ResetProposedVms(VMS_NORMAL_EDITABLE);
}

void CPgsVMSDefaultDlg::OnCurPageTggl()
{
	OnPageToggle();
}

void CPgsVMSDefaultDlg::OnNewPageTggl()
{
	OnPageToggle();
}

void CPgsVMSDefaultDlg::OnPageToggle()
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

void CPgsVMSDefaultDlg::OnBLOk()
{
	m_vmsCtrlBR.setContentFromString(m_vmsCtrlBL.exportToString());
	m_vmsCtrlBR.setModeAll(VMS_NORMAL_EDITABLE);
	UpdateBR();
}

void CPgsVMSDefaultDlg::OnBROk()
{
	m_vmsCtrlBL.setContentFromString(m_vmsCtrlBR.exportToString());
	m_vmsCtrlBL.setModeAll(VMS_NORMAL_EDITABLE);
	UpdateBL();
}

void CPgsVMSDefaultDlg::ToggleMessageMode(BOOL enable)
{
	m_newDisplayMode.EnableWindow(enable);
	m_newToggleTime.EnableWindow(enable);
	m_newScrollTime.EnableWindow(enable);
	m_newDimMode.EnableWindow(enable);
	m_newBrightLvl.EnableWindow(enable);
	m_newSchedule.EnableWindow(enable);
	m_newStartTime.EnableWindow(enable);
	m_newEndTime.EnableWindow(enable);
	m_newPageTggl.EnableWindow(enable);
}

void CPgsVMSDefaultDlg::OnSelchangeMsgMode()
{
	CString msgMode;
	m_newMsgMode.GetLBText(m_newMsgMode.GetCurSel(), msgMode);
	SetNewMessageMode(m_newMsgMode.GetCurSel());

	if (m_newMsgMode.GetCurSel() == MSG_MODE_REVERT)
	{
		m_vmsCtrlBL.setEnableAll(FALSE);
		m_vmsCtrlBR.setEnableAll(FALSE);

		ToggleMessageMode(FALSE);
	}
	if (m_newMsgMode.GetCurSel() == MSG_MODE_3_PAGES)
	{
		m_vmsCtrlBL.setEnableAll(TRUE);
		m_vmsCtrlBR.setEnableAll(TRUE);

		ToggleMessageMode(TRUE);
	}
	else if (m_newMsgMode.GetCurSel() == MSG_MODE_1_PAGE)
	{
		m_vmsCtrlBL.setEnableAll(FALSE);
		m_vmsCtrlBR.setEnableAll(FALSE);
		m_vmsCtrlBL.setEnable(1, TRUE);
		m_vmsCtrlBR.setEnable(1, TRUE);

		ToggleMessageMode(TRUE);
	}
	ShowWindowBL();
	ShowWindowBR();
	m_vmsCtrlBL.Invalidate();
	m_vmsCtrlBL.UpdateWindow();
	m_vmsCtrlBR.Invalidate();
	m_vmsCtrlBR.UpdateWindow();
}

void CPgsVMSDefaultDlg::OnSelchangeDisplayMode()
{
	SetNewDisplayMode(m_newDisplayMode.GetCurSel());
	SetNewDisplayMode();
}

void CPgsVMSDefaultDlg::OnSelchangeDimMode()
{
	CString dimMode;
	m_newDimMode.GetLBText(m_newDimMode.GetCurSel(), dimMode);
	SetNewDimMode(m_newDimMode.GetCurSel());
}

void CPgsVMSDefaultDlg::OnSelchangeBrightLvl()
{
	CString brightLvl;
	m_newBrightLvl.GetLBText(m_newBrightLvl.GetCurSel(), brightLvl);
	SetNewBrightLvl(m_newBrightLvl.GetCurSel());
}

void CPgsVMSDefaultDlg::SetCurrDimMode()
{
	m_currDimMode.SetWindowText(vms::getPgsDimModeName(GetCurrDimMode()));
}

void CPgsVMSDefaultDlg::SetCurrBrightLvl()
{
	CString brightLvl;
	brightLvl.Format("Level %d", GetCurrBrightLvl());
	m_currBrightLvl.SetWindowText(brightLvl);
}

void CPgsVMSDefaultDlg::SetCurrMessageMode()
{
	m_currMsgMode.SetWindowText(vms::getPgsMsgMode(GetCurrMessageMode()));
}

void CPgsVMSDefaultDlg::SetCurrDisplayMode()
{
	int currDisplayMode = GetCurrDisplayMode();
	m_currDisplayMode.SetWindowText(vms::getPgsDisplayMode(currDisplayMode));
	switch (currDisplayMode)
	{
		case 0:
			m_currToggleTime.ShowWindow(TRUE);
			m_currScrollTime.ShowWindow(FALSE);
			m_currToggleTimeLbl.ShowWindow(TRUE);
			m_currScrollTimeLbl.ShowWindow(FALSE);
			break;
		case 1:
			m_currToggleTime.ShowWindow(FALSE);
			m_currScrollTime.ShowWindow(TRUE);
			m_currToggleTimeLbl.ShowWindow(FALSE);
			m_currScrollTimeLbl.ShowWindow(TRUE);
			break;
		case 2:
			m_currToggleTime.ShowWindow(FALSE);
			m_currScrollTime.ShowWindow(FALSE);
			m_currToggleTimeLbl.ShowWindow(FALSE);
			m_currScrollTimeLbl.ShowWindow(FALSE);
			break;
	}
}

void CPgsVMSDefaultDlg::SetCurrToggleTime()
{
	m_currToggleTime.SetWindowText(StringUtil::toString(GetCurrToggleTime()));
}

void CPgsVMSDefaultDlg::SetCurrScrollTime()
{
	m_currScrollTime.SetWindowText(StringUtil::toString(GetCurrScrollTime()));
}

void CPgsVMSDefaultDlg::SetCurrSchedule()
{
	if (IsCurrSchedule())
	{
		m_currSchedule.SetCheck(BST_CHECKED);
		CString sTime = CMappingBuffer::ConvertTimeToString(GetCurrStartTime());
		m_currStartTime.SetWindowText(sTime);
		sTime = CMappingBuffer::ConvertTimeToString(GetCurrEndTime());
		m_currEndTime.SetWindowText(sTime);
	}
	else
	{
		m_currSchedule.SetCheck(BST_UNCHECKED);
		m_currStartTime.SetWindowText("");
		m_currEndTime.SetWindowText("");
	}
}

void CPgsVMSDefaultDlg::SetNewDimMode()
{
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0, vms::getPgsDimModeName(GetNewDimMode())));
}

void CPgsVMSDefaultDlg::SetNewBrightLvl()
{
	CString brightLvl;
	brightLvl.Format("Level %d", GetNewBrightLvl());
	m_newBrightLvl.SetCurSel(m_newBrightLvl.FindString(0, brightLvl));
}

void CPgsVMSDefaultDlg::SetNewMessageMode()
{
	m_newMsgMode.SetCurSel(m_newMsgMode.FindString(0, vms::getPgsMsgMode(GetNewMessageMode())));
}

void CPgsVMSDefaultDlg::SetNewDisplayMode()
{
	int newDisplayMode = GetNewDisplayMode();
	m_newDisplayMode.SetCurSel(m_newDisplayMode.FindString(0, vms::getPgsDisplayMode(newDisplayMode)));
	switch (newDisplayMode)
	{
		case 0:
			m_newToggleTimeLbl.ShowWindow(TRUE);
			m_newToggleTime.ShowWindow(TRUE);
			m_newScrollTime.ShowWindow(FALSE);
			m_newScrollTimeLbl.ShowWindow(FALSE);
			break;
		case 1:
			m_newScrollTime.ShowWindow(TRUE);
			m_newScrollTimeLbl.ShowWindow(TRUE);
			m_newToggleTimeLbl.ShowWindow(FALSE);
			m_newToggleTime.ShowWindow(FALSE);
			break;
		case 2:
			m_newScrollTime.ShowWindow(FALSE);
			m_newScrollTimeLbl.ShowWindow(FALSE);
			m_newToggleTimeLbl.ShowWindow(FALSE);
			m_newToggleTime.ShowWindow(FALSE);
			break;
	}
}

void CPgsVMSDefaultDlg::SetNewToggleTime()
{
	m_newToggleTime.SetWindowText(StringUtil::toString(GetNewToggleTime()));
}

void CPgsVMSDefaultDlg::SetNewScrollTime()
{
	m_newScrollTime.SetWindowText(StringUtil::toString(GetNewScrollTime()));
}

void CPgsVMSDefaultDlg::SetNewSchedule()
{
	if (IsNewSchedule())
	{
		m_newSchedule.SetCheck(BST_CHECKED);
		CString sTime = CMappingBuffer::ConvertTimeToString(GetNewStartTime());
		m_newStartTime.SetWindowText(sTime);
		sTime = CMappingBuffer::ConvertTimeToString(GetNewEndTime());
		m_newEndTime.SetWindowText(sTime);
	}
	else
	{
		m_newSchedule.SetCheck(BST_UNCHECKED);
		m_newStartTime.SetWindowText("");
		m_newEndTime.SetWindowText("");
	}
}

void CPgsVMSDefaultDlg::OnNewSchedule()
{
	if (m_newSchedule.GetCheck() == BST_CHECKED)
	{
		m_newStartTime.EnableWindow(TRUE);
		m_newEndTime.EnableWindow(TRUE);
		SetNewSchedule(true);
	}
	else
	{
		m_newStartTime.EnableWindow(FALSE);
		m_newEndTime.EnableWindow(FALSE);
		SetNewSchedule(false);
	}
}

void CPgsVMSDefaultDlg::OnNewStartTime()
{
	CSetTimeDlg setTimeDlg;
	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		SetNewStartTime(setTimeDlg.curTime.GetTime());
		CString strDate;
		if (setTimeDlg.curTime.GetTime() > 0)
			strDate = CMappingBuffer::
				ConvertTimeToString(setTimeDlg.curTime.GetTime());
		else
			strDate = _T("");
		m_newStartTime.SetWindowText(strDate);
	}
}

void CPgsVMSDefaultDlg::OnNewEndTime()
{
	CSetTimeDlg setTimeDlg;
	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		SetNewEndTime(setTimeDlg.curTime.GetTime());
		CString strDate;
		if (setTimeDlg.curTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(setTimeDlg.curTime.GetTime());
		else
			strDate = _T("");
		m_newEndTime.SetWindowText(strDate);
	}
}
