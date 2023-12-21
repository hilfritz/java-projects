// EAVMSControlDlg.cpp: implementation of the CEAVMSControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EAVMSControlDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"
#include "StringUtil.h"
#include "EquipIdParser.h"
#include "EquipmentControlUtil.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static const int TIMER_REFRESH_CURRENT_STATUS = 0;

static CIWErrorLog Log;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CEAVMSControlDlg::CEAVMSControlDlg(UINT nIdTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIdTemplate, pParent), m_EquipId(""), bMutipleEqt(false), bImplementMultiDefault(false), m_MultipleEqt(""),
	bToggled(false)
{
	//{{AFX_DATA_INIT(CEAVMSControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CEAVMSControlDlg::~CEAVMSControlDlg()
{
	KillTimer(TIMER_REFRESH_CURRENT_STATUS);
}

void CEAVMSControlDlg::InitDialog()
{
	Log.TraceFormat("CEAVMSControlDlg::InitDialog()", "Start. Behavior - [%d]", nApplyBehavior);

	m_focusedCtrl = NONE;
	m_Apply.EnableWindow(FALSE);
	m_VmsLib.ShowWindow(FALSE);
	InitDimCtrl();
	InitFlashCtrl();
	InitToggleCtrl();
	InitPageToggleCtrl();
	InitPalette();
	SetCurrDim();
	SetCurrToggleMode();
	SetCurrTravelTime();
	InitTL(GetDefaultVms());
	InitTR(GetDefaultVms());
	InitBL(GetDefaultVms());
	InitBR(GetDefaultVms());
	SetNewTravelTime();

	m_Apply.SetWindowText("Apply");

	if (nApplyBehavior == SINGLE_SELECT_PP) {
	}
	if (nApplyBehavior == SINGLE_SELECT_NOPP) {
	}
	else if (nApplyBehavior == SINGLE_SELECT_FROM_GIS) {
		log.Trace("CEAVMSControlDlg::InitDialog()", "SINGLE_SELECT_FROM_GIS, eqtId = " + m_EquipId);
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		ShowNewStatus();
		m_Apply.EnableWindow(TRUE);
		m_Apply.SetWindowText("Apply");
		EnableButtons();
	}
	else if (nApplyBehavior == VIEW_EDIT_PP_MSG) {
		ShowDimCtrl(FALSE);
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		ShowNewStatus();
		m_Apply.EnableWindow(TRUE);
	}
	else if (nApplyBehavior == VIEW_PP_MSG_ONLY) {
		ShowDimCtrl(FALSE);
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		ShowNewStatus();
		m_Apply.EnableWindow(FALSE);
	}
	else if (nApplyBehavior == VIEW_EDIT_PP_DIM) {
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		SetNewDim();

		//Hide message content
		ShowWindowTL(FALSE);
		ShowWindowTR(FALSE);
		ShowWindowBL(FALSE);
		ShowWindowBR(FALSE);
		m_currPageTggl.ShowWindow(FALSE);
		m_newPageTggl.ShowWindow(FALSE);
		m_opeStatus.ShowWindow(FALSE);
		m_ctlStatus.ShowWindow(FALSE);
		ShowTravelToggleCtrl(FALSE);
		ShowButtons(FALSE);

		ShowDimCtrl(TRUE);
		m_Apply.EnableWindow(TRUE);
	}
	else if (nApplyBehavior == VIEW_PP_DIM_ONLY) {
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		SetNewDim();

		//Hide message content
		ShowWindowTL(FALSE);
		ShowWindowTR(FALSE);
		ShowWindowBL(FALSE);
		ShowWindowBR(FALSE);
		m_currPageTggl.ShowWindow(FALSE);
		m_newPageTggl.ShowWindow(FALSE);
		m_opeStatus.ShowWindow(FALSE);
		m_ctlStatus.ShowWindow(FALSE);
		ShowButtons(FALSE);
		m_Apply.EnableWindow(FALSE);
		ShowTravelToggleCtrl(FALSE);

		ShowDimCtrl(TRUE);
	}

	Log.Trace("CEAVMSControlDlg::InitDialog()", "end.");
}

void CEAVMSControlDlg::InitTL(CString encodedStr)
{
	try {
		m_vmsCtrlTL.setITS("EA");
		m_vmsCtrlTL.setEqtType("VMS");
		m_vmsCtrlTL.setContentFromString(encodedStr);
		m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTL.setCurrentPage(1);
		UpdateTL();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::InitTL()" + ex.getMessage());
	}
}

void CEAVMSControlDlg::InitTR(CString encodedStr)
{
	try {
		m_vmsCtrlTR.setITS("EA");
		m_vmsCtrlTR.setEqtType("VMS");
		m_vmsCtrlTR.setContentFromString(encodedStr);
		m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTR.setCurrentPage(2);
		UpdateTR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::InitTR()" + ex.getMessage());
	}
}

void CEAVMSControlDlg::InitBL(CString encodedStr)
{
	try {
		m_vmsCtrlBL.setITS("EA");
		m_vmsCtrlBL.setEqtType("VMS");
		m_vmsCtrlBL.setContentFromString(encodedStr);
		m_vmsCtrlBL.setModeAll(VMS_BLANK);
		m_vmsCtrlBL.setCurrentPage(1);
		m_vmsCtrlBL.setEnableAll(FALSE);
		UpdateBL();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::InitBL()" + ex.getMessage());
	}
}

void CEAVMSControlDlg::InitBR(CString encodedStr)
{
	try {
		m_vmsCtrlBR.setITS("EA");
		m_vmsCtrlBR.setEqtType("VMS");
		m_vmsCtrlBR.setContentFromString(encodedStr);
		m_vmsCtrlBR.setModeAll(VMS_BLANK);
		m_vmsCtrlBR.setCurrentPage(2);
		m_vmsCtrlBR.setEnableAll(FALSE);
		UpdateBR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::InitBR()" + ex.getMessage());
	}
}

void CEAVMSControlDlg::InitDimCtrl()
{
	CString dimLvl;
	m_newDimLvl.ResetContent();
	for (int i = 1; i <= 12; ++i) {
		dimLvl.Format("Level %d", i);
		m_newDimLvl.AddString(dimLvl);
	}
	dimLvl.Format("Level %d", GetCurrDimLvl());
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));

	CString dimMode;
	m_newDimMode.ResetContent();
	m_newDimMode.AddString("Manual");
	m_newDimMode.AddString("Automatic");
	m_newDimMode.AddString("Timetable");
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0, vms::getEaDimModeName(GetCurrDimMode())));

	SetNewDim();
}

void CEAVMSControlDlg::InitFlashCtrl()
{
	m_flashBL.ResetContent();
	m_flashBR.ResetContent();
	for (int i = 0; i < 4; ++i)
	{
		m_flashBL.AddString(vms::getFlashName(i));
		m_flashBR.AddString(vms::getFlashName(i));
	}
}

void CEAVMSControlDlg::InitPageToggleCtrl()
{
	SetButtonUnToggled();
	bToggled = false;
}

void CEAVMSControlDlg::InitToggleCtrl()
{
	m_newToggle.ResetContent();
	m_newToggle.AddString("No toggle");
	m_newToggle.AddString("Toggle");
	m_newToggle.AddString("Scroll up");
	m_newToggle.SetCurSel(1);
	m_newToggle.SetCurSel(m_newToggle.FindString(0, vms::getEaToggleModeName(GetNewToggleMode())));
}

void CEAVMSControlDlg::InitPalette()
{
	vms::initEaVmsPalette(m_vmsCtrlTL);
	vms::initEaVmsPalette(m_vmsCtrlTR);
	vms::initEaVmsPalette(m_vmsCtrlBL);
	vms::initEaVmsPalette(m_vmsCtrlBR);
}

/**
 * @brief Update each vmscontrol's related ui controls
 * @brief Call this method after corresponding vmscontrol is modified
 */
void CEAVMSControlDlg::UpdateTL()
{
	int pageNo = m_vmsCtrlTL.getCurrentPageNo();
	m_pageTL.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlTL.isCurrentPageEnabled()) {
		m_enableTL.SetCheck(BST_CHECKED);
		m_flashTL.SetWindowText(vms::getFlashName(m_stCurrEaVms.pages[pageNo-1].iPageMode));
		m_templateTL.SetWindowText(vms::getTemplateName(m_vmsCtrlTL.getCurrentTemplateId()));
		m_vmsCtrlTL.ShowWindow(TRUE);
	}
	else {
		m_enableTL.SetCheck(BST_UNCHECKED);
		m_flashTL.SetWindowText("");
		m_templateTL.SetWindowText("");
		m_vmsCtrlTL.ShowWindow(FALSE);
	}
	m_vmsCtrlTL.Invalidate();
	m_vmsCtrlTL.UpdateWindow();
}

/**
 * @brief Update each vmscontrol's related ui controls
 * @brief Call this method after corresponding vmscontrol is modified
 */
void CEAVMSControlDlg::UpdateTR()
{
	int pageNo = m_vmsCtrlTR.getCurrentPageNo();
	m_pageTR.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlTR.isCurrentPageEnabled() && !bToggled) {
		m_enableTR.SetCheck(BST_CHECKED);
		m_flashTR.SetWindowText(vms::getFlashName(m_stCurrEaVms.pages[pageNo-1].iPageMode));
		m_templateTR.SetWindowText(vms::getTemplateName(m_vmsCtrlTR.getCurrentTemplateId()));
		m_vmsCtrlTR.ShowWindow(TRUE);
	}
	else {
		m_enableTR.SetCheck(BST_UNCHECKED);
		m_flashTR.SetWindowText("");
		m_templateTR.SetWindowText("");
		m_vmsCtrlTR.ShowWindow(FALSE);
	}
	m_vmsCtrlTR.Invalidate();
	m_vmsCtrlTR.UpdateWindow();
}

/**
 * @brief Update each vmscontrol's related ui controls
 * @brief Call this method after corresponding vmscontrol is modified
 */
void CEAVMSControlDlg::UpdateBL()
{
	int pageNo = m_vmsCtrlBL.getCurrentPageNo();
	m_pageBL.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlBL.isCurrentPageEnabled()) {
		m_enableBL.SetCheck(BST_CHECKED);
		m_flashBL.EnableWindow(TRUE);
		m_flashBL.SetCurSel(m_flashBL.FindString(0, vms::getFlashName(m_stNewEaVms.pages[pageNo-1].iPageMode)));
		log.TraceFormat("CEAVMSControlDlg::UpdateBL()", "Template Id - [%s].", m_vmsCtrlBL.getCurrentTemplateId());
		m_templateBL.SetWindowText(vms::getTemplateName(m_vmsCtrlBL.getCurrentTemplateId()));
		m_vmsCtrlBL.ShowWindow(TRUE);
	}
	else {
		m_enableBL.SetCheck(BST_UNCHECKED);
		m_flashBL.SetWindowText("");
		m_flashBL.EnableWindow(FALSE);
		m_templateBL.SetWindowText("");
		m_vmsCtrlBL.ShowWindow(FALSE);
	}

	if (GetNewDisplayMode() == 1) //Show travel time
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
		m_enableBL.EnableWindow(TRUE);
	m_vmsCtrlBL.Invalidate();
	m_vmsCtrlBL.UpdateWindow();
}

/**
 * @brief Update each vmscontrol's related ui controls
 * @brief Call this method after corresponding vmscontrol is modified
 */
void CEAVMSControlDlg::UpdateBR()
{
	if (!bToggled) {
		ShowWindowBR(TRUE);
	}
	else {
		ShowWindowBR(FALSE);
	}
	int pageNo = m_vmsCtrlBR.getCurrentPageNo();
	m_pageBR.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlBR.isCurrentPageEnabled()) {
		m_enableBR.SetCheck(BST_CHECKED);
		m_flashBR.EnableWindow(TRUE);
		m_flashBR.SetCurSel(m_flashBR.FindString(0, vms::getFlashName(m_stNewEaVms.pages[pageNo-1].iPageMode)));
		m_templateBR.SetWindowText(vms::getTemplateName(m_vmsCtrlBR.getCurrentTemplateId()));
	}
	else {
		m_enableBR.SetCheck(BST_UNCHECKED);
		m_flashBR.SetWindowText("");
		m_flashBR.EnableWindow(FALSE);
		m_templateBR.SetWindowText("");
	}
	m_vmsCtrlBR.Invalidate();
	m_vmsCtrlBR.UpdateWindow();
}

void CEAVMSControlDlg::ShowCurrentStatus()
{
	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CEAVMSControlDlg::ShowCurrentStatus ",_T("Lock Failed."));
	}

	SetOpeStatus(vms::getEaOpeStatusString(m_stCurrEaVms.iVmsStat));
	SetCurrToggleMode();
	SetCurrTravelTime();
	SetCurrDim();

	try {
		CString encodedStr = vms::toString(m_stCurrEaVms);
		m_vmsCtrlTL.setContentFromString(encodedStr);
		m_vmsCtrlTR.setContentFromString(encodedStr);

		m_vmsCtrlTL.Invalidate();
		m_vmsCtrlTL.UpdateWindow();
		m_vmsCtrlTR.Invalidate();
		m_vmsCtrlTR.UpdateWindow();

		UpdateTL();
		UpdateTR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::ShowCurrentStatus() " + ex.getMessage());
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CEAVMSControlDlg::ShowCurrentStatus ",_T("UnLock Failed."));
	}
}

void CEAVMSControlDlg::ShowNewStatus()
{
	try {
		CString encodedStr = vms::toString(m_stNewEaVms);
		m_vmsCtrlBL.setContentFromString(encodedStr);
		m_vmsCtrlBR.setContentFromString(encodedStr);
		m_vmsCtrlBL.setModeAll(VMS_SOFT_READ_ONLY);
		m_vmsCtrlBR.setModeAll(VMS_SOFT_READ_ONLY);

		m_vmsCtrlBL.Invalidate();
		m_vmsCtrlBL.UpdateWindow();
		m_vmsCtrlBR.Invalidate();
		m_vmsCtrlBR.UpdateWindow();

		UpdateBL();
		UpdateBR();
		SetNewToggleMode();
		SetNewTravelTime();
		SetNewDim();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::ShowNewStatus() " + ex.getMessage());
	}

	m_focusedCtrl = NONE;
}

void CEAVMSControlDlg::ShowCurrentNoStatus()
{
	SetOpeStatus("Unknown");
	m_currDimMode.SetWindowText("");
	m_currDimLvl.SetWindowText("");
	m_currToggle.SetWindowText("");
	m_vmsCtrlTL.setContentFromString(GetDefaultVms());
	m_vmsCtrlTL.setModeAll(VMS_BLANK);
	m_vmsCtrlTL.setCurrentPage(1);
	m_vmsCtrlTL.setEnableAll(FALSE);
	m_vmsCtrlTR.setContentFromString(GetDefaultVms());
	m_vmsCtrlTR.setModeAll(VMS_BLANK);
	m_vmsCtrlTR.setCurrentPage(2);
	m_vmsCtrlTR.setEnableAll(FALSE);
	UpdateTL();
	UpdateTR();

	InitBL(GetDefaultVms());
	InitBR(GetDefaultVms());
}

bool CEAVMSControlDlg::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CEAVMSControlDlg::GetCurrentStatus(bool showMsgbox)
{
	if (m_EquipId == "")
	{
		return false;
	}

	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EA(m_EquipId, (void *)(&m_stCurrEaVms), showMsgbox);
	return res;
}

void CEAVMSControlDlg::GetMultiEquipID(CString sEquipID)
{
	m_MultiEquip.clear();
	
	//Get all IDs of selected equipments and store them to a temp vector
	std::vector<CString> vTemp;
	char *pTemp, *pSource;
	pSource = (LPSTR)(LPCSTR)sEquipID;
	
	pTemp = strtok(pSource, "+");
	while (pTemp!=NULL)
	{
		vTemp.push_back(pTemp);
		pTemp = strtok (NULL, "+");
	}
	
	std::vector<CString>::const_iterator it;
	for(it = vTemp.begin(); it != vTemp.end(); ++ it)
	{
		try{
			m_MultiEquip.push_back(*it);
		}
		catch (...)
		{
			log.Error("CEMASVMSControlDlg::GetMultiEquipID", "Error occurred");
		}
		
	}
}

void CEAVMSControlDlg::ParsePPViewEditCommand(CString sCommand,
		CString& cmdType)
{
	int nPos = sCommand.Find("~");
	CString header = sCommand.Left(nPos);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	nPos = header.Find("|");
	m_stNewEaVms.Eqt_Id = header.Left(nPos);
	m_EquipId = m_stNewEaVms.Eqt_Id;
	cmdType = header.Right(header.GetLength()-nPos-1);

	if (cmdType == "DISP_TXT_MSG") {
		//Extract display mode
		nPos = sCommand.Find(vms::getTokenDelimiter());
		SetNewDisplayMode(atoi(sCommand.Left(nPos))) ;
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract toggle mode
		nPos = sCommand.Find(vms::getTokenDelimiter());
		SetNewToggleMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract Page mode (aka flash mode)
		nPos = sCommand.Find(vms::getTokenDelimiter());
		vms::applyFlash(m_stNewEaVms, sCommand.Left(nPos));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract page content
		vms::fromString(m_stNewEaVms, sCommand);
	}
	else if (cmdType == "SET_DIM_LVL") {
		//Extract dim mode
		nPos = sCommand.Find(vms::getTokenDelimiter());
		SetNewDimMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract dim level
		SetNewDimLvl(atoi(sCommand));
	}
}

void CEAVMSControlDlg::ShowWindowTL(BOOL bShow)
{
	if (bShow && m_vmsCtrlTL.isCurrentPageEnabled())
		m_vmsCtrlTL.ShowWindow(TRUE);
	else
		m_vmsCtrlTL.ShowWindow(FALSE);
	m_flashTL.ShowWindow(bShow);
	m_templateTL.ShowWindow(bShow);
	m_pageTL.ShowWindow(bShow);
	m_templateLabelTL.ShowWindow(bShow);
	m_flashLabelTL.ShowWindow(bShow);
	m_enableTL.ShowWindow(bShow);
}

void CEAVMSControlDlg::ShowWindowTR(BOOL bShow)
{
	if (bShow && m_vmsCtrlTR.isCurrentPageEnabled())
		m_vmsCtrlTR.ShowWindow(TRUE);
	else
		m_vmsCtrlTR.ShowWindow(FALSE);
	m_flashTR.ShowWindow(bShow);
	m_templateTR.ShowWindow(bShow);
	m_pageTR.ShowWindow(bShow);
	m_templateLabelTR.ShowWindow(bShow);
	m_flashLabelTR.ShowWindow(bShow);
	m_enableTR.ShowWindow(bShow);
}

void CEAVMSControlDlg::ShowWindowBL(BOOL bShow)
{
	if (bShow && m_vmsCtrlBL.isCurrentPageEnabled())
		m_vmsCtrlBL.ShowWindow(TRUE);
	else
		m_vmsCtrlBL.ShowWindow(FALSE);
	m_flashBL.ShowWindow(bShow);
	m_templateBL.ShowWindow(bShow);
	m_pageBL.ShowWindow(bShow);
	m_templateLabelBL.ShowWindow(bShow);
	m_flashLabelBL.ShowWindow(bShow);
	m_enableBL.ShowWindow(bShow);
}

void CEAVMSControlDlg::ShowWindowBR(BOOL bShow)
{
	if (bShow && m_vmsCtrlBR.isCurrentPageEnabled())
		m_vmsCtrlBR.ShowWindow(TRUE);
	else
		m_vmsCtrlBR.ShowWindow(FALSE);
	m_flashBR.ShowWindow(bShow);
	m_templateBR.ShowWindow(bShow);
	m_pageBR.ShowWindow(bShow);
	m_templateLabelBR.ShowWindow(bShow);
	m_flashLabelBR.ShowWindow(bShow);
	m_enableBR.ShowWindow(bShow);
}

void CEAVMSControlDlg::ShowDimCtrl(BOOL bShow)
{
	m_currDimModeLbl.ShowWindow(bShow);
	m_currDimLvlLbl.ShowWindow(bShow);
	m_currDimMode.ShowWindow(bShow);
	m_currDimLvl.ShowWindow(bShow);

	m_newDimLvlLbl.ShowWindow(bShow);
	m_newDimModeLbl.ShowWindow(bShow);
	m_newDimMode.ShowWindow(bShow);
	m_newDimLvl.ShowWindow(bShow);
}

void CEAVMSControlDlg::ShowTravelToggleCtrl(BOOL bShow)
{
	m_currTravelTime.ShowWindow(bShow);
	m_currToggle.ShowWindow(bShow);
	m_currToggleLbl.ShowWindow(bShow);

	m_newTravelTime.ShowWindow(bShow);
	m_newToggle.ShowWindow(bShow);
	m_newToggleLbl.ShowWindow(bShow);
}

void CEAVMSControlDlg::ShowButtons(BOOL bShow)
{
	m_Clear.ShowWindow(bShow);
	m_VmsLib.ShowWindow(bShow);
	m_Default.ShowWindow(bShow);
	m_ViewGis.ShowWindow(bShow);
}

void CEAVMSControlDlg::EnableWindowMutipleSelection(BOOL bShow)
{
	m_newTravelTime.EnableWindow(bShow);
	m_flashBL.EnableWindow(bShow);
	m_flashBR.EnableWindow(bShow);
	m_newToggle.EnableWindow(bShow);
	m_newDimMode.EnableWindow(bShow);
	m_newDimLvl.EnableWindow(bShow);
	m_enableBL.EnableWindow(bShow);
	m_enableBR.EnableWindow(bShow);
	m_vmsCtrlBL.EnableWindow(bShow);
	m_vmsCtrlBR.EnableWindow(bShow);
}

void CEAVMSControlDlg::ToggleTL(BOOL page3)
{
	if (page3) {
		m_vmsCtrlTL.setCurrentPage(3);
		UpdateTL();
	}
	else {
		m_vmsCtrlTL.setCurrentPage(1);
		UpdateTL();
	}
}

void CEAVMSControlDlg::ToggleTR(BOOL page3)
{
	if (page3) {
		ShowWindowTR(FALSE);
	}
	else {
		m_vmsCtrlTR.setCurrentPage(2);
		UpdateTR();
		ShowWindowTR(TRUE);
	}
}

void CEAVMSControlDlg::ToggleBL(BOOL page3)
{
	if (page3) {
		m_vmsCtrlBL.setCurrentPage(3);
		UpdateBL();
	}
	else {
		m_vmsCtrlBL.setCurrentPage(1);
		UpdateBL();
	}
}

void CEAVMSControlDlg::ToggleBR(BOOL page3)
{
	if (page3) {
		ShowWindowBR(FALSE);
	}
	else {
		m_vmsCtrlBR.setCurrentPage(2);
		UpdateBR();
		ShowWindowBR(TRUE);
	}
}

void CEAVMSControlDlg::SetCurrDim()
{
	m_currDimMode.SetWindowText(vms::getEaDimModeName(GetCurrDimMode()));

	CString dimLvl;
	dimLvl.Format("Level %d", GetCurrDimLvl());
	m_currDimLvl.SetWindowText(dimLvl);
}

void CEAVMSControlDlg::SetCurrToggleMode()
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

void CEAVMSControlDlg::SetCurrTravelTime()
{
	if (GetCurrDisplayMode() == 1) {
		m_currTravelTime.SetCheck(BST_CHECKED);
	}
	if (GetCurrDisplayMode() == 2) {
		m_currTravelTime.SetCheck(BST_UNCHECKED);
	}
}

void CEAVMSControlDlg::SetNewDim()
{
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0,
				vms::getEaDimModeName(GetNewDimMode())));

	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));
	OnSelchangeDimMode();
}

void CEAVMSControlDlg::SetNewToggleMode()
{
	m_newToggle.SetCurSel(GetNewToggleMode());
}

void CEAVMSControlDlg::SetNewTravelTime()
{
	if (GetNewDisplayMode() == 1) {
		m_newTravelTime.SetCheck(BST_CHECKED);
	}
	if (GetNewDisplayMode() == 2) {
		m_newTravelTime.SetCheck(BST_UNCHECKED);
	}
	OnNewTravelTime();
}

CString CEAVMSControlDlg::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

BOOL CEAVMSControlDlg::IsReadyToEnable(int pageNo)
{
	try {
		for (int i = 1; i < pageNo; ++i)
		{
			if ((!m_vmsCtrlBL.isPageEnabled(i)) ||
					(m_vmsCtrlBL.getModeByPage(i) == VMS_BLANK))
				return FALSE;
		}
		return TRUE;
	}
	catch (VmsException& ex)
	{
		return FALSE;
	}
}

BOOL CEAVMSControlDlg::IsReadyToDisable(int pageNo)
{
	for (int i = NoOfPage; i > pageNo; --i)
		if (m_vmsCtrlBL.isPageEnabled(i))
			return FALSE;
	return TRUE;
}

void CEAVMSControlDlg::SendCmdMsg()
{
	DisableButtons();

	CITSEquipCtrl::ST_EA_REMOTE_CTRL eaRemoteCtrl;
	eaRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	eaRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	eaRemoteCtrl.EquipID = m_EquipId;
	eaRemoteCtrl.CtrlTypeCode = "DISP_TXT_MSG";
	eaRemoteCtrl.NewValue.Format("%d^%d^%s^%s", GetNewDisplayMode(),
			GetNewToggleMode(), vms::extractFlash(m_stNewEaVms),
			m_vmsCtrlBL.exportToString()
			);

	//Add to reply command list
	CEquipCtrlSubDlg::CmdReplyList tReply;
	tReply.sControlType = eaRemoteCtrl.CtrlTypeCode;
	tReply.sCommandID = eaRemoteCtrl.CmdID;
	tReply.sEqtID = m_EquipId;
	tReply.sAbbreveName = EquipIdParser::GetEaEquipType(m_EquipId);
	CEquipCtrlSubDlg::cmdReplyList.Add(tReply);

	if (!pApp->pITSEquipCtrl->SendRemoteControl_EA(eaRemoteCtrl))
	{
		//AfxMessageBox("Failed to send remote control to EA");
		log.Message("CEAVMSControlDlg::SendCmdMsg() failed", "Command ="+ eaRemoteCtrl.NewValue);
		m_ctlStatus.SetWindowText("Failed to send");
		EnableButtons();
	}
	else
	{
		//AfxMessageBox("Successfully sent remote control to EA. Reply pending");
		log.Message("CEAVMSControlDlg::SendCmdMsg() succeeded", "");
		m_ctlStatus.SetWindowText(" Pending reply...");
	}
}

//If multiple equipment are selected, default vms will be sent out one by one - zhenbiao
void CEAVMSControlDlg::SendMultiCmdMsg()
{
	log.Message("CEAVMSControlDlg::SendMultiCmdMsg() starts", "");
	DisableButtons();
	
	CITSEquipCtrl::ST_EA_REMOTE_CTRL eaRemoteCtrl;
	CEquipCtrlSubDlg::CmdReplyList tReply;
	CString sMsg;
	
	if(bImplementMultiDefault) {
		log.Message("CEAVMSControlDlg::SendMultiCmdMsg", "Default Message");

		std::vector<EAMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			eaRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			eaRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			eaRemoteCtrl.EquipID = it->eqtid;
			eaRemoteCtrl.CtrlTypeCode = "DISP_TXT_MSG";
			eaRemoteCtrl.NewValue.Format("%d^%d^%s^%s", it->eavms.iDisplayMode,
				it->eavms.iToggleMode, vms::extractFlash(it->eavms),
				it->eStr);
			
	// 		//Add to reply command list
	// 		CEquipCtrlSubDlg::CmdReplyList tReply;
	// 		tReply.sControlType = eaRemoteCtrl.CtrlTypeCode;
	// 		tReply.sCommandID = eaRemoteCtrl.CmdID;
	// 		tReply.sEqtID = it->eqtid;
	// 		tReply.sAbbreveName = EquipIdParser::GetEaEquipType(it->eqtid);
	// 		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EA(eaRemoteCtrl))
			{
				//AfxMessageBox("Failed to send remote control to EA");
				log.Message("CEAVMSControlDlg::SendMultiCmdMsg() failed", "Command ="+ eaRemoteCtrl.NewValue);
				FailedEqt.push_back(it->eqtid);
			}
			else
			{
				//AfxMessageBox("Successfully sent remote control to EA. Reply pending");
				log.Message("CEAVMSControlDlg::SendMultiCmdMsg() succeeded", it->eqtid);
			}
		}
	}
	else {
		log.Message("CEAVMSControlDlg::SendMultiCmdMsg", "New VMS Message");
		
		std::vector<CString>::iterator it;
		for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
		{
			eaRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			eaRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			eaRemoteCtrl.EquipID = m_EquipId;
			eaRemoteCtrl.CtrlTypeCode = "DISP_TXT_MSG";
			eaRemoteCtrl.NewValue.Format("%d^%d^%s^%s", GetNewDisplayMode(),
				GetNewToggleMode(), vms::extractFlash(m_stNewEaVms),
				m_vmsCtrlBL.exportToString()
				);
			
// 			//Add to reply command list
// 			tReply.sControlType = eaRemoteCtrl.CtrlTypeCode;
// 			tReply.sCommandID = eaRemoteCtrl.CmdID;
// 			tReply.sEqtID = m_EquipId;
// 			tReply.sAbbreveName = EquipIdParser::GetEaEquipType(m_EquipId);
// 			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EA(eaRemoteCtrl))
			{
				log.Message("CEAVMSControlDlg::SendCmdMsg() failed", *it);
			}
			else
			{
				log.Message("CEAVMSControlDlg::SendCmdMsg() succeeded", *it);
			}
		}
	}

	EnableButtons();
	log.Message("CEAVMSControlDlg::SendMultiCmdMsg() ends", "");
}

void CEAVMSControlDlg::SendCmdDim()
{
	//if ((GetNewDimMode() == GetCurrDimMode()) &&
			//(GetNewDimLvl() == GetCurrDimLvl()))
			//return;
	DisableButtons();

	CITSEquipCtrl::ST_EA_REMOTE_CTRL eaRemoteCtrl;
	eaRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	eaRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	eaRemoteCtrl.EquipID = m_EquipId;
	eaRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
	eaRemoteCtrl.NewValue.Format("%d^%d", GetNewDimMode(), GetNewDimLvl());

// 	//Add to reply command list
// 	CEquipCtrlSubDlg::CmdReplyList tReply;
// 	tReply.sControlType = eaRemoteCtrl.CtrlTypeCode;
// 	tReply.sCommandID = eaRemoteCtrl.CmdID;
// 	tReply.sEqtID = m_EquipId;
// 	tReply.sAbbreveName = EquipIdParser::GetEaEquipType(m_EquipId);
// 	CEquipCtrlSubDlg::cmdReplyList.Add(tReply);

	if (!pApp->pITSEquipCtrl->SendRemoteControl_EA(eaRemoteCtrl))
	{
		//AfxMessageBox("Failed to send remote control to EA");
		log.Message("CEAVMSControlDlg::SendCmdDim() failed",  "Command = " + eaRemoteCtrl.NewValue);
		m_ctlStatus.SetWindowText("Failed to send");
		EnableButtons();
	}
	else
	{
		//AfxMessageBox("Successfully sent remote control to EA. Reply pending");
		log.Message("CEAVMSControlDlg::SendCmdDim() succeeded", "");
		m_ctlStatus.SetWindowText("Succeeded. Pending reply...");
	}
}

void CEAVMSControlDlg::SendMultiCmdDim()
{
	log.Message("CEAVMSControlDlg::SendMultiCmdDim() starts", "");
	DisableButtons();
	
	CITSEquipCtrl::ST_EA_REMOTE_CTRL eaRemoteCtrl;
	CEquipCtrlSubDlg::CmdReplyList tReply;
	CString sMsg;

	if(bImplementMultiDefault) {
		log.Message("CEAVMSControlDlg::SendMultiCmdDim", "Default Message");

		std::vector<EAMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			eaRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			eaRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			eaRemoteCtrl.EquipID = it->eqtid;
			eaRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
			eaRemoteCtrl.NewValue.Format("%d^%d", it->eavms.iDimMode, it->eavms.iDimLvl);
			
	// 		//Add to reply command list
	// 		CEquipCtrlSubDlg::CmdReplyList tReply;
	// 		tReply.sControlType = eaRemoteCtrl.CtrlTypeCode;
	// 		tReply.sCommandID = eaRemoteCtrl.CmdID;
	// 		tReply.sEqtID = it->eqtid;
	// 		tReply.sAbbreveName = EquipIdParser::GetEaEquipType(it->eqtid);
	// 		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EA(eaRemoteCtrl))
			{
				//AfxMessageBox("Failed to send remote control to EA");
				log.Message("CEAVMSControlDlg::SendMultiCmdDim() failed",  "Command = " + eaRemoteCtrl.NewValue);
				
				//Store new equipid into vector FailedEqt
				std::vector<CString>::iterator tIt;
				bool tExist = false;
				
				for(tIt = FailedEqt.begin(); tIt != FailedEqt.end(); ++ tIt)
				{
					if(it->eqtid.Compare(*tIt) == 0)
						tExist = true;
				}
				
				if(!tExist)
					FailedEqt.push_back(it->eqtid);
				
			}
			else
			{
				//AfxMessageBox("Successfully sent remote control to EA. Reply pending");
				log.Message("CEAVMSControlDlg::SendMultiCmdDim() succeeded", it->eqtid);
			}
		}

		//Pop up dialog to inform the result to user
		if(FailedEqt.size()==0)
		{
			sMsg.Format("The default VMS of %d selected equipments have been implemented successfully", m_MultiDefault.size());
			AfxMessageBox(sMsg, MB_ICONINFORMATION|MB_OK);
		}
		else
		{
			//sMsg.Format("The default VMS of %d selected equipments haven't been implemented successfully\n", FailedEqt.size());
			sMsg.Format("Failed to implement default VMS for equipment (total %d):\n", FailedEqt.size());
			std::vector<CString>::iterator it;
			for(it = FailedEqt.begin(); it != FailedEqt.end(); ++ it)
			{
				sMsg+=*it;
				sMsg+=_T("\n");
			}
			log.Message("CEAVMSControlDlg::SendMultiCmdDim()", sMsg);
			AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
		}
	}
	else {
		log.Message("CEAVMSControlDlg::SendMultiCmdDim", "New VMS Message");
		
		std::vector<CString>::iterator it;
		for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
		{
			eaRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			eaRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			eaRemoteCtrl.EquipID = m_EquipId;
			eaRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
			eaRemoteCtrl.NewValue.Format("%d^%d", GetNewDimMode(), GetNewDimLvl());
			
// 			//Add to reply command list
// 			tReply.sControlType = eaRemoteCtrl.CtrlTypeCode;
// 			tReply.sCommandID = eaRemoteCtrl.CmdID;
// 			tReply.sEqtID = m_EquipId;
// 			tReply.sAbbreveName = EquipIdParser::GetEaEquipType(m_EquipId);
// 			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EA(eaRemoteCtrl))
			{
				log.Message("CEAVMSControlDlg::SendCmdDim() failed",  *it);
			}
			else
			{
				log.Message("CEAVMSControlDlg::SendCmdDim() succeeded", *it);
			}
		}
	}
	
	EnableButtons();	
	log.Message("CEAVMSControlDlg::SendMultiCmdDim() ends", "");
}

void CEAVMSControlDlg::AddCmdMsg()
{
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("DISP_TXT_MSG^%d^%d^%s^%s", GetNewDisplayMode(),
		   	GetNewToggleMode(), vms::extractFlash(m_stNewEaVms),
			m_vmsCtrlBL.exportToString()
			);
	cmdListItem.ope_status = m_stCurrEaVms.iVmsStat;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CEAVMSControlDlg::AddMultipleCmdMsg()
{
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	//cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("DISP_TXT_MSG^%d^%d^%s^%s", GetNewDisplayMode(),
		GetNewToggleMode(), vms::extractFlash(m_stNewEaVms),
		m_vmsCtrlBL.exportToString()
		);
	cmdListItem.ope_status = m_stCurrEaVms.iVmsStat;

	std::vector<CString>::iterator it;
	for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
	{
		cmdListItem.sEqtID = *it;
		CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
	}
}

void CEAVMSControlDlg::AddCmdDim()
{
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("SET_DIM_LVL^%d^%d", GetNewDimMode(), GetNewDimLvl());
	cmdListItem.ope_status = m_stCurrEaVms.iVmsStat;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CEAVMSControlDlg::AddMultipleCmdDim()
{
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	//cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("SET_DIM_LVL^%d^%d", GetNewDimMode(), GetNewDimLvl());
	cmdListItem.ope_status = m_stCurrEaVms.iVmsStat;

	std::vector<CString>::iterator it;
	for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
	{
		cmdListItem.sEqtID = *it;
		CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
	}
}

void CEAVMSControlDlg::AddToCmdList(AddCmdType cmdType)
{
	if (cmdType == ADD_CMD_ALL) {
		AddCmdMsg();
		AddCmdDim();
	}
	else if (cmdType == ADD_CMD_MSG) {
		AddCmdMsg();
	}
	else if (cmdType == ADD_CMD_DIM) {
		AddCmdDim();
	}
}

void CEAVMSControlDlg::AddToMultipleCmdList(AddCmdType cmdType)
{
	if (cmdType == ADD_CMD_ALL) {
		AddMultipleCmdMsg();
		AddMultipleCmdDim();
	}
	else if (cmdType == ADD_CMD_MSG) {
		AddMultipleCmdMsg();
	}
	else if (cmdType == ADD_CMD_DIM) {
		AddMultipleCmdDim();
	}
}

void CEAVMSControlDlg::SetOpeStatus(CString opeStatus)
{
	m_opeStatus.SetWindowText(opeStatus);
}

void CEAVMSControlDlg::DoAction(CString sType, CString sCommand)
{
	bMutipleEqt = false;
	bImplementMultiDefault = false;
	EnableWindowMutipleSelection(true);
	try
	{
		if (sType == "GIS_EC") {
			m_EquipId = sCommand;
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			nApplyBehavior = SINGLE_SELECT_FROM_GIS;
		}

		if (sType == "EquipSingleSelection") {
			//clear new status
			m_stNewEaVms.Reset();
			ShowNewStatus();

			m_EquipId = sCommand;
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			if (GetCurrentStatus())
				ShowCurrentStatus();
			else
				ShowCurrentNoStatus();

			if (bAddEquipPPlan) {
				nApplyBehavior = SINGLE_SELECT_PP;
				m_Apply.SetWindowText("Add");
			}
			else {
				CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
				nApplyBehavior = SINGLE_SELECT_NOPP;
				m_Apply.SetWindowText("Apply");
			}
			EnableButtons();

			if(IsEqtInMultiDefaultList(sCommand))
			{
				EnableWindowMutipleSelection(true);
				SetNewEADefaultVMS(sCommand);
				ShowNewStatus();
				bImplementMultiDefault = true;
				nApplyBehavior = MULTIPLE_SELECT_NOPP;
			}
			else
				m_MultiDefault.clear();
		}

		if (sType == "EquipMultiSelections") {
			m_MultipleEqt = sCommand;
			bMutipleEqt = true;
			EnableButtons();
			GetMultiEquipID(m_MultipleEqt);

			if (bAddEquipPPlan) {
				nApplyBehavior = MULTIPLE_SELECT_PP;
				m_Apply.SetWindowText("Add");
			}
			else {
				nApplyBehavior = MULTIPLE_SELECT_NOPP;
				m_Apply.SetWindowText("Apply");
			}
		}

		if (sType == "PPViewEdit") {
			CEquipCtrlSubDlg::ppCmdList.RemoveAll();
			CString cmdType = "";
			ParsePPViewEditCommand(sCommand, cmdType);

			if (cmdType == "DISP_TXT_MSG") {
				nApplyBehavior = VIEW_EDIT_PP_MSG;
			}
			else if (cmdType == "SET_DIM_LVL") {
				nApplyBehavior = VIEW_EDIT_PP_DIM;
			}
		}

		if (sType == "ImplementViewOnly") {
			CString cmdType = "";
			ParsePPViewEditCommand(sCommand, cmdType);

			if (cmdType == "DISP_TXT_MSG") {
				nApplyBehavior = VIEW_PP_MSG_ONLY;
			}
			else if (cmdType == "SET_DIM_LVL") {
				nApplyBehavior = VIEW_PP_DIM_ONLY;
			}
		}

		if (sType == "Command Reply")
		{
			CString sEquipId, sControlType;
			int iReplyCode;
			EquipmentControlUtil::ParseCommandReply(sCommand, sEquipId, sControlType, iReplyCode);

			log.Message("CEAVMSControlDlg::DoAction(\"Command Reply\"). EquipId= ", sEquipId + " Command type = " + sControlType + " Reply status= " + vms::getEaReplyStatusString(iReplyCode));
			m_ctlStatus.SetWindowText(sControlType + " " + vms::getEaReplyStatusString(iReplyCode));
			if (GetCurrentStatus())
				ShowCurrentStatus();
			//else
				//ShowCurrentNoStatus();
			EnableButtons();
		}

		if (sType == "EquipNoSelection")
		{
			m_EquipId = "";
		}

		if (sType == "HideNewStatus")
		{
			m_newGroupBox.ShowWindow(FALSE);
			m_newConfigBox.ShowWindow(FALSE);
			m_newTravelTime.ShowWindow(FALSE);
			m_newToggle.ShowWindow(FALSE);
			m_newToggleLbl.ShowWindow(FALSE);
			m_newDimLvlLbl.ShowWindow(FALSE);
			m_newDimModeLbl.ShowWindow(FALSE);
			m_newDimMode.ShowWindow(FALSE);
			m_newDimLvl.ShowWindow(FALSE);
			ShowWindowBL(FALSE);
			ShowWindowBR(FALSE);
			ShowButtons(FALSE);
		}
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::DoAction", "Error occurred");
	}
}

void CEAVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEAVMSControlDlg)
	DDX_Control(pDX, IDC_NEW_DIMLV_COMBO, m_newDimLvl);
	DDX_Control(pDX, IDC_NEW_DIMMD_COMBO, m_newDimMode);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGis);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_NEW_TOGGLE_COMBO, m_newToggle);
	DDX_Control(pDX, IDC_NEW_TOGGLE_LABEL, m_newToggleLbl);
	DDX_Control(pDX, IDC_NEW_TRAVEL_TIME, m_newTravelTime);
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_CUR_TOGGLE_LABEL, m_currToggleLbl);
	DDX_Control(pDX, IDC_CUR_TRAVEL_TIME, m_currTravelTime);
	DDX_Control(pDX, IDC_NEW_DIMLV_LABEL, m_newDimLvlLbl);
	DDX_Control(pDX, IDC_NEW_DIMMD_LABEL, m_newDimModeLbl);
	DDX_Control(pDX, IDC_CUR_DIMLV_LABEL, m_currDimLvlLbl);
	DDX_Control(pDX, IDC_CUR_DIMMD_LABEL, m_currDimModeLbl);
	DDX_Control(pDX, IDC_CUR_DIMLV, m_currDimLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_currDimMode);
	DDX_Control(pDX, IDC_FLASH_LABEL_TL, m_flashLabelTL);
	DDX_Control(pDX, IDC_TEMPLT_LABEL_TL, m_templateLabelTL);
	DDX_Control(pDX, IDC_TEMPLT_LABEL_BL, m_templateLabelBL);
	DDX_Control(pDX, IDC_OPE_STATUS, m_opeStatus);
	DDX_Control(pDX, IDC_CTRL_STATUS, m_ctlStatus);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	DDX_Control(pDX, IDC_NEW_RTMPL, m_templateBR);
	DDX_Control(pDX, IDC_NEW_RFLASH, m_flashBR);
	DDX_Control(pDX, IDC_NEW_LTMPL, m_templateBL);
	DDX_Control(pDX, IDC_NEW_LFLASH, m_flashBL);
	DDX_Control(pDX, IDC_ENABLE_BR, m_enableBR);
	DDX_Control(pDX, IDC_ENABLE_BL, m_enableBL);
	DDX_Control(pDX, IDC_FLASH_LABEL_BL, m_flashLabelBL);
	DDX_Control(pDX, IDC_ENABLE_TR, m_enableTR);
	DDX_Control(pDX, IDC_ENABLE_TL, m_enableTL);
	DDX_Control(pDX, IDC_FLASH_LABEL_TR, m_flashLabelTR);
	DDX_Control(pDX, IDC_FLASH_LABEL_BR, m_flashLabelBR);
	DDX_Control(pDX, IDC_TEMPLT_LABEL_TR, m_templateLabelTR);
	DDX_Control(pDX, IDC_TEMPLT_LABEL_BR, m_templateLabelBR);
	DDX_Control(pDX, IDC_CURR_RTMPL, m_templateTR);
	DDX_Control(pDX, IDC_CURR_LTMPL, m_templateTL);
	DDX_Control(pDX, IDC_CURR_RFLASH, m_flashTR);
	DDX_Control(pDX, IDC_CURR_LFLASH, m_flashTL);
	DDX_Control(pDX, IDC_PAGEBR, m_pageBR);
	DDX_Control(pDX, IDC_PAGEBL, m_pageBL);
	DDX_Control(pDX, IDC_PAGETR, m_pageTR);
	DDX_Control(pDX, IDC_PAGETL, m_pageTL);
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL, m_newPageTggl);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL, m_currPageTggl);
	DDX_Control(pDX, IDC_VMSVIEWER_TL, m_vmsCtrlTL);
	DDX_Control(pDX, IDC_VMSVIEWER_TR, m_vmsCtrlTR);
	DDX_Control(pDX, IDC_VMSVIEWER_BL, m_vmsCtrlBL);
	DDX_Control(pDX, IDC_VMSVIEWER_BR, m_vmsCtrlBR);
	DDX_Control(pDX, IDC_STATIC_NEW, m_newGroupBox);
	DDX_Control(pDX, IDC_STATIC_CONFIG2, m_newConfigBox);
	//}}AFX_DATA_MAP
}

void CEAVMSControlDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
}

void CEAVMSControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
}

BEGIN_MESSAGE_MAP(CEAVMSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CEAVMSControlDlg)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL, OnCurPageTggl)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL, OnNewPageTggl)
	ON_NOTIFY(NM_CLICK, IDC_VMSVIEWER_BL, OnLPageClick)
	ON_NOTIFY(NM_CLICK, IDC_VMSVIEWER_BR, OnRPageClick)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_ENABLE_BL, OnEnableBL)
	ON_BN_CLICKED(IDC_ENABLE_BR, OnEnableBR)
	ON_BN_CLICKED(IDC_NEW_TRAVEL_TIME, OnNewTravelTime)
	ON_CBN_SELCHANGE(IDC_NEW_DIMMD_COMBO, OnSelchangeDimMode)
	ON_CBN_SELCHANGE(IDC_NEW_DIMLV_COMBO, OnSelchangeDimLvl)
	ON_CBN_SELCHANGE(IDC_NEW_TOGGLE_COMBO, OnSelchangeToggle)
	ON_CBN_SELCHANGE(IDC_NEW_LFLASH, OnSelchangeLFlash)
	ON_CBN_SELCHANGE(IDC_NEW_RFLASH, OnSelchangeRFlash)
	ON_WM_TIMER()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CEAVMSControlDlg::OnInitDialog()
{
	try
	{
		CDialog::OnInitDialog();
		SetTimer(TIMER_REFRESH_CURRENT_STATUS, 2000, NULL);
		InitDialog();
		return TRUE;  // return TRUE unless you set the focus to a control
		// EXCEPTION: OCX Property Pages should return FALSE
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CEAVMSControlDlg::OnApply()
{
	try
	{
		if (!IsFlashValid())
		{
			AfxMessageBox("Flash mode is not valid. For \"Scroll up\" toggle mode, only flash mode \"Normal\" is allowed");
			return;
		}

		if (!IsDisplayModeValid())
		{
			AfxMessageBox("Travel time is set but page 3 is still enabled. Disable page 3 first.");
			return;
		}

		if (!IsBlankTemplateValid())
		{
			AfxMessageBox("Blank page is only allowed for page 1. Please change to another template for page 2 and/or page 3.");
			return;
		}

		switch (nApplyBehavior) {
		case CEAVMSControlDlg::SINGLE_SELECT_FROM_GIS:
		case CEAVMSControlDlg::SINGLE_SELECT_NOPP:
			m_ctlStatus.SetWindowText("Sending command...");
			m_ctlStatus.Invalidate();
			m_ctlStatus.UpdateWindow();
			Sleep(1);
			SendCmdMsg();
			SendCmdDim();
			break;
		case CEAVMSControlDlg::MULTIPLE_SELECT_NOPP:
			Sleep(1);
			FailedEqt.clear();
			SendMultiCmdMsg();
			SendMultiCmdDim();
			EnableWindowMutipleSelection(false);
			m_MultiDefault.clear();
			break;
		case CEAVMSControlDlg::SINGLE_SELECT_PP:
			AddToCmdList(ADD_CMD_ALL);
			m_Apply.EnableWindow(FALSE);
			break;
		case CEAVMSControlDlg::MULTIPLE_SELECT_PP:
			AddToMultipleCmdList(ADD_CMD_ALL);
			m_Apply.EnableWindow(FALSE);
			break;
		case CEAVMSControlDlg::VIEW_EDIT_PP_MSG:
			AddToCmdList(ADD_CMD_MSG);
			m_Apply.EnableWindow(FALSE);
			break;
		case CEAVMSControlDlg::VIEW_EDIT_PP_DIM:
			AddToCmdList(ADD_CMD_DIM);
			m_Apply.EnableWindow(FALSE);
			break;
		}
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnApply", "Error occurred");
	}
}

void CEAVMSControlDlg::OnViewGis()
{
	try
	{
		if (pFrame->bSocketConnected)//if GIS is ready
		{
			GisProtocol::SendGisTAlarmPos stSendGisTAPos;
			if (m_EquipId != "")
			{
				stSendGisTAPos.sEqtID = m_EquipId;
				if (pFrame->m_pConnectedSock != NULL)
					pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EA",
					stSendGisTAPos);
			}
		}
		else
		{
			AfxMessageBox("GIS is not ready!");
		}
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnViewGis", "Error occurred");
	}
}

void CEAVMSControlDlg::OnClear()
{
	try
		{
		m_stNewEaVms.Reset();
		//vms::fromString(m_stNewEaVms, GetDefaultVms());
		//vms::applyFlash(m_stNewEaVms, CString("0") + vms::getPageDelimiter() + "0"  + vms::getPageDelimiter() + "0");
		ShowNewStatus();
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnClear", "Error occurred");
	}
}

void CEAVMSControlDlg::OnDefault()
{
	if(!bMutipleEqt){
		try
		{
			EnableWindowMutipleSelection(true);
			CString strTemp = SetNewEADefaultVMS(m_EquipId);
			ShowNewStatus();
		}
		catch (...)
		{
			log.Error("CEAVMSControlDlg::OnDefault", "Error occurred");
		}
	}
	else
	{
		m_MultiDefault.clear();

		
		CString m_sMsg = _T("Are you sure to implement multiple default VMS?");
		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			EnableWindowMutipleSelection(false);
			bImplementMultiDefault = true;
			
			EAMultiDefault stTemp;
			CString strTemp;
			std::vector<CString>::const_iterator it;
			for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
			{
				try{
					strTemp = SetNewEADefaultVMS(*it);
					stTemp.eqtid = *it;
					stTemp.eavms = m_stNewEaVms;
					stTemp.eStr = strTemp;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CEAVMSControlDlg::OnDefault", "Error occurred");
				}
				
			}
			
		}
		
	}
}

CString CEAVMSControlDlg::SetNewEADefaultVMS(CString EquipmentID)
{
	bool pageEnabled = true;

	CString encodedStr = "";
	
	if (!pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(EquipmentID, (void *) (&encodedStr)))
	{
		log.MessageFormat("CEAVMSControlDlg::OnDefault() failed.", "Str - [%s]", encodedStr);
		AfxMessageBox("Failed to retrieve default message for " + EquipmentID);
		return _T("");
	}
	else
		log.MessageFormat("CEAVMSControlDlg::OnDefault() succeeded.", "Str = [%s]", encodedStr);
	
	CGlobeVar::ST_EAVMS stTemp = m_stNewEaVms;
	
	try {
		//Thought: sscanf would be perfect for this job
		
		//Extract dim mode
		int nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewDimMode(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract dim level
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewDimLvl(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract display mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewDisplayMode(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract toggle mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewToggleMode(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract Page mode (aka flash mode)
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			if (encodedStr.Left(nPos)!="")
				vms::applyFlash(m_stNewEaVms, encodedStr.Left(nPos));
		}
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//check if got content
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			if (encodedStr.Left(nPos)=="")
			{
				pageEnabled = false;
			}
		}
		else
			throw VmsException("Invalid default message");
		
		//if page is not enabled
		if (!pageEnabled)
		{
			m_enableBL.SetCheck(BST_UNCHECKED);
			ShowNewStatus();
		}
		else
		{
			//Extract Page content
			vms::fromString(m_stNewEaVms, encodedStr);
			
			CStringArray fieldTokens;
			StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
			if(fieldTokens.GetSize()==4)
				ShowNewStatus();
		}
		
		return encodedStr;
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		m_stNewEaVms = stTemp;
		return _T("");
	}
}

void CEAVMSControlDlg::OnEnableBL()
{
	try
	{
		if (m_enableBL.GetCheck() == BST_CHECKED) {
			int pageNo = m_vmsCtrlBL.getCurrentPageNo();
			if (IsReadyToEnable(pageNo)) {
				m_vmsCtrlBL.setEnable(pageNo, TRUE);
				m_vmsCtrlBR.setEnable(pageNo, TRUE); //Also update BR
				m_stNewEaVms.pages[pageNo-1].enabled = true;
			}
			else
			{
				AfxMessageBox("This page is not ready to be enabled.\n Enable and set content for previous page(s) first");
			}
		}
		else {
			int pageNo = m_vmsCtrlBL.getCurrentPageNo();
			if (IsReadyToDisable(pageNo)) {
				m_vmsCtrlBL.setEnable(pageNo, FALSE);
				m_vmsCtrlBR.setEnable(pageNo, FALSE); //Also update BR
				m_stNewEaVms.pages[pageNo-1].enabled = false;
			}
			else
			{
				AfxMessageBox("This page is not ready to be disabled. Disable pages after this first");
			}
		}
		UpdateBL();
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnEnableBL", "Error occurred");
	}
}

void CEAVMSControlDlg::OnEnableBR()
{
	try
	{
		if (m_enableBR.GetCheck() == BST_CHECKED)  {
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			if (IsReadyToEnable(pageNo)) {
				m_vmsCtrlBR.setEnable(pageNo, TRUE);
				m_vmsCtrlBL.setEnable(pageNo, TRUE); //Also update BL
				m_stNewEaVms.pages[pageNo-1].enabled = true;
			}
			else
			{
				AfxMessageBox("This page is not ready to be enabled.\n Enable and set content for previous page(s) first");
			}
		}
		else {
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			if (IsReadyToDisable(pageNo)) {
				m_vmsCtrlBR.setEnable(pageNo, FALSE);
				m_vmsCtrlBL.setEnable(pageNo, FALSE); //Also update BL
				m_stNewEaVms.pages[pageNo-1].enabled = false;
			}
			else
			{
				AfxMessageBox("This page is not ready to be disabled. Disable pages after this first");
			}
		}
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnEnableBR", "Error occurred");
	}
}

void CEAVMSControlDlg::OnLPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		m_focusedCtrl = LEFT_CTRL;
		OnVmsLib();
		*pResult = 0;
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnLPageClick", "Error occurred");
	}
}

void CEAVMSControlDlg::OnRPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		m_focusedCtrl = RIGHT_CTRL;
		OnVmsLib();
		*pResult = 0;
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnRPageClick", "Error occurred");
	}
}

void CEAVMSControlDlg::OnCurPageTggl()
{
	try
	{
		OnPageToggle();
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnCurPageTggl", "Error occurred");
	}
}

void CEAVMSControlDlg::OnNewPageTggl()
{
	try
	{
		OnPageToggle();
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnNewPageTggl", "Error occurred");
	}
}

void CEAVMSControlDlg::OnPageToggle()
{
	try
	{
		if (!bToggled) {
			bToggled = true;
			SetButtonToggled();
			ToggleTL(TRUE);
			ToggleTR(TRUE);
			ToggleBL(TRUE);
			ToggleBR(TRUE);
		}
		else {
			bToggled = false;
			SetButtonUnToggled();
			ToggleTL(FALSE);
			ToggleTR(FALSE);
			ToggleBL(FALSE);
			ToggleBR(FALSE);
		}
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnPageToggle", "Error occurred");
	}
}

void CEAVMSControlDlg::EnableButtons()
{
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);
	m_Clear.EnableWindow(TRUE);
	m_Apply.EnableWindow(TRUE);
	m_ViewGis.EnableWindow(TRUE);
}

void CEAVMSControlDlg::DisableButtons()
{
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
	m_Clear.EnableWindow(FALSE);
	m_Apply.EnableWindow(FALSE);
	m_ViewGis.EnableWindow(FALSE);
}

void CEAVMSControlDlg::OnNewTravelTime()
{
	try
	{
		if (m_newTravelTime.GetCheck() == BST_CHECKED) {
			SetNewDisplayMode(1);
			m_vmsCtrlBR.setEnable(3, FALSE);
			m_vmsCtrlBL.setEnable(3, FALSE);
			m_stNewEaVms.pages[2].enabled = false;
		}
		else {
			SetNewDisplayMode(2);
			if (IsReadyToEnable(3)) {
				m_vmsCtrlBR.setEnable(3, TRUE);
				m_vmsCtrlBL.setEnable(3, TRUE);
				m_stNewEaVms.pages[2].enabled = true;
			}
		}
		UpdateBL();
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnNewTravelTime", "Error occurred");
	}
}

void CEAVMSControlDlg::OnSelchangeDimMode()
{
	try
	{
		CString dimModeStr;
		m_newDimMode.GetLBText(m_newDimMode.GetCurSel(), dimModeStr);
		SetNewDimMode(vms::getEaDimModeCode(dimModeStr));
		if (vms::getEaDimModeCode(dimModeStr) !=  0)
		{
			m_newDimLvl.EnableWindow(FALSE);
		}
		else
		{
			m_newDimLvl.EnableWindow(TRUE);
		}
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnSelchangeDimMode", "Error occurred");
	}
}

void CEAVMSControlDlg::OnSelchangeDimLvl()
{
	try
	{
		CString dimLvlStr;
		int n = m_newDimLvl.GetLBTextLen(m_newDimLvl.GetCurSel());
		m_newDimLvl.GetLBText(m_newDimLvl.GetCurSel(), dimLvlStr.GetBuffer(n));
		dimLvlStr.ReleaseBuffer();
		CString dimLvl = dimLvlStr.Right(2);
		dimLvl.TrimLeft();
		dimLvl.TrimRight();
		SetNewDimLvl(atoi(dimLvl));
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnSelchangeDimLvl", "Error occurred");
	}
}

void CEAVMSControlDlg::OnSelchangeToggle()
{
	try
	{
		int curSel = m_newToggle.GetCurSel();
		SetNewToggleMode(curSel);
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnSelchangeToggle", "Error occurred");
	}
}

void CEAVMSControlDlg::OnSelchangeLFlash()
{
	try
	{
		int curSel = m_flashBL.GetCurSel();
		int pageNo = m_vmsCtrlBL.getCurrentPageNo();
		m_stNewEaVms.pages[pageNo-1].iPageMode = curSel;
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnSelchangeLFlash", "Error occurred");
	}
}

void CEAVMSControlDlg::OnSelchangeRFlash()
{
	try
	{
		int curSel = m_flashBR.GetCurSel();
		int pageNo = m_vmsCtrlBR.getCurrentPageNo();
		m_stNewEaVms.pages[pageNo-1].iPageMode = curSel;
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnSelchangeRFlash", "Error occurred");
	}
}

bool CEAVMSControlDlg::IsFlashValid() const
{
	if (GetNewToggleMode() == 2) //Scroll up
	{
		for (int i = 0; i < NoOfPage; ++i)
			if ((m_stNewEaVms.pages[i].enabled) 
					&& (m_stNewEaVms.pages[i].iPageMode != 0)) //Normal
				return false;
	}
	return true;
}

bool CEAVMSControlDlg::IsDisplayModeValid() const
{
	if (GetNewDisplayMode() == 1) //travel time enable
		if (m_stNewEaVms.pages[2].enabled == true) //page 3 should not be enabled
			return false;
	return true;
}

bool CEAVMSControlDlg::IsBlankTemplateValid() const
{
	//Only first page is allowed to be set to blank page
	if ((StringUtil::IsMatch("blank", 
				vms::getTemplateName(StringUtil::toString(m_stNewEaVms.pages[2].iTemplateId)))) 
			&& (m_stNewEaVms.pages[2].enabled))
		return false;
	if ((StringUtil::IsMatch("blank", 
				vms::getTemplateName(StringUtil::toString(m_stNewEaVms.pages[3].iTemplateId)))) 
			&& (m_stNewEaVms.pages[3].enabled))
		return false;
	return true;
}

void CEAVMSControlDlg::OnTimer(UINT nIDEvent)
{
	try
	{
		if (GetCurrentStatus())
		{
			ShowCurrentStatus();
		}

		CDialog::OnTimer(nIDEvent);
	}
	catch (...)
	{
		log.Error("CEAVMSControlDlg::OnTimer", "Error occurred");
	}
}

bool CEAVMSControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<EAMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}