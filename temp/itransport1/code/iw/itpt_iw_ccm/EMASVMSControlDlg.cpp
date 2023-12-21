// EMASVMSControlDlg.cpp: implementation of the EMASVMSControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EMASVMSControlDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"
#include "StringUtil.h"
#include "EquipIdParser.h"
#include "EquipmentControlUtil.h"
#include "SvrConnectedSock.h"
#include "MiscHandling.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static const int TIMER_REFRESH_CURRENT_STATUS = 0;

const CString MSG_CTL_TYPE_CODE = "cdd";
const CString DIM_CTL_TYPE_CODE = "cdl";
const int DEFAULT_MSG_PRIORITY = 0;
const int NORMAL_MSGPRIORITY = 1;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CEMASVMSControlDlg::CEMASVMSControlDlg(UINT nIdTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIdTemplate, pParent), m_EquipId(""), bMutipleEqt(false), bImplementMultiDefault(false), m_MultipleEqt(""),
	bToggled(false)
{
	//{{AFX_DATA_INIT(CEMASVMSControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CEMASVMSControlDlg::~CEMASVMSControlDlg()
{
	KillTimer(TIMER_REFRESH_CURRENT_STATUS);
}

void CEMASVMSControlDlg::InitDialog()
{
	log.TraceFormat("CEMASVMSControlDlg::InitDialog()", "Start. Behavior - [%d]", nApplyBehavior);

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
		m_stNewEmasVms.Reset();
	}
	if (nApplyBehavior == SINGLE_SELECT_NOPP) {
		m_stNewEmasVms.Reset();
	}
	else if (nApplyBehavior == SINGLE_SELECT_FROM_GIS) {
		log.Trace("CEMASVMSControlDlg::InitDialog()", "SINGLE_SELECT_FROM_GIS, eqtId = " + m_EquipId);
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		ShowNewStatus();
		m_Apply.EnableWindow(TRUE);
		m_Apply.SetWindowText("Apply");
		EnableButtons();
		if ((GetCurrentState() == 2) || (GetCurrentState() == 4)) {
			m_Clear.EnableWindow(TRUE);
			m_Apply.EnableWindow(TRUE);
		}
		else {
			m_Clear.EnableWindow(FALSE);
			m_Apply.EnableWindow(FALSE);
		}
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
		m_cddCtlStatus.ShowWindow(FALSE);
		m_cdlCtlStatus.ShowWindow(FALSE);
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
		m_cddCtlStatus.ShowWindow(FALSE);
		m_cdlCtlStatus.ShowWindow(FALSE);
		ShowButtons(FALSE);
		m_Apply.EnableWindow(FALSE);
		ShowTravelToggleCtrl(FALSE);

		ShowDimCtrl(TRUE);
	}

	log.TraceFormat("CEMASVMSControlDlg::InitDialog()", "end.\nCurrMsg - [%s]\nNewMsg - [%s]", vms::toString(m_stCurrEmasVms), vms::toString(m_stNewEmasVms));
}

void CEMASVMSControlDlg::InitTL(CString encodedStr)
{
	//log.Trace("CEMASVMSControlDlg::InitTL", "start.");
	try {
		m_vmsCtrlTL.setITS("EMAS");
		m_vmsCtrlTL.setEqtType("FGVMS");
		m_vmsCtrlTL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTL.setCurrentPage(1);
		UpdateTL();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEMASVMSControlDlg::InitTL()" + ex.getMessage());
	}

	//log.Trace("CEMASVMSControlDlg::InitTL", "end.");
}

void CEMASVMSControlDlg::InitTR(CString encodedStr)
{
	//log.Trace("CEMASVMSControlDlg::InitTR", "start.");
	try {
		m_vmsCtrlTR.setITS("EMAS");
		m_vmsCtrlTR.setEqtType("FGVMS");
		m_vmsCtrlTR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTR.setCurrentPage(2);
		UpdateTR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEMASVMSControlDlg::InitTR()" + ex.getMessage());
	}

	//log.Trace("CEMASVMSControlDlg::InitTR", "end.");
}

void CEMASVMSControlDlg::InitBL(CString encodedStr)
{
	//log.Trace("CEMASVMSControlDlg::InitBL", "start.");
	try {
		m_vmsCtrlBL.setITS("EMAS");
		m_vmsCtrlBL.setEqtType("FGVMS");
		m_vmsCtrlBL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlBL.setModeAll(VMS_BLANK);
		m_vmsCtrlBL.setCurrentPage(1);
		m_vmsCtrlBL.setEnableAll(FALSE);
		UpdateBL();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEMASVMSControlDlg::InitBL()" + ex.getMessage());
	}

	//log.Trace("CEMASVMSControlDlg::InitBL", "end.");
}

void CEMASVMSControlDlg::InitBR(CString encodedStr)
{
	//log.Trace("CEMASVMSControlDlg::InitBR", "start.");
	try {
		m_vmsCtrlBR.setITS("EMAS");
		m_vmsCtrlBR.setEqtType("FGVMS");
		m_vmsCtrlBR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlBR.setModeAll(VMS_BLANK);
		m_vmsCtrlBR.setCurrentPage(2);
		m_vmsCtrlBR.setEnableAll(FALSE);
		UpdateBR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEMASVMSControlDlg::InitBR()" + ex.getMessage());
	}

	//log.Trace("CEMASVMSControlDlg::InitBR", "end.");
}

void CEMASVMSControlDlg::InitDimCtrl()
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
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0, vms::getEmasDimModeName(GetCurrDimMode())));

	SetNewDim();
}

void CEMASVMSControlDlg::InitFlashCtrl()
{
	m_flashBL.ResetContent();
	m_flashBR.ResetContent();
	for (int i = 0; i < 4; ++i)
	{
		m_flashBL.AddString(vms::getFlashName(i));
		m_flashBR.AddString(vms::getFlashName(i));
	}
}

CString CEMASVMSControlDlg::GetSelectedName(CComboBox& combo)
{
	int index = combo.GetCurSel();
	CString name = "";
	if (index >= 0)
	{
		combo.GetLBText(index, name);
	}

	return name;
}

void CEMASVMSControlDlg::UpdateFlashCtrl(int toggleMode)
{
	// Note: Flash All, Flash Text only and Flash Graphic only can only apply when toggleMode is 0 or 1
	if (toggleMode == 0 || toggleMode == 1)
	{
		m_flashBL.ResetContent();
		m_flashBR.ResetContent();
		for (int i = 0; i < 4; ++i)
		{
			m_flashBL.AddString(vms::getFlashName(i));
			m_flashBR.AddString(vms::getFlashName(i));
		}

		if (m_vmsCtrlBL.isCurrentPageEnabled())
		{
			OnSelchangeLFlash();
		}

		if (m_vmsCtrlBR.isCurrentPageEnabled())
		{
			OnSelchangeRFlash();
		}
	}
	else if (toggleMode == 2)
	{
		m_flashBL.ResetContent();
		m_flashBR.ResetContent();
		for (int i = 0; i < 1; ++i)
		{
			m_flashBL.AddString(vms::getFlashName(i));
			m_flashBR.AddString(vms::getFlashName(i));
		}

		if (m_vmsCtrlBL.isCurrentPageEnabled())
		{
			OnSelchangeLFlash();
		}

		if (m_vmsCtrlBR.isCurrentPageEnabled())
		{
			OnSelchangeRFlash();
		}
	}
}

void CEMASVMSControlDlg::InitPageToggleCtrl()
{
	SetButtonUnToggled();
	bToggled = false;
}

void CEMASVMSControlDlg::InitToggleCtrl()
{
	m_newToggle.ResetContent();
	for (int i = 0; i < 3; ++i)
	{
		m_newToggle.AddString(vms::getEmasToggleModeName(i));
	}

	m_newToggle.SetCurSel(m_newToggle.FindString(0, vms::getEmasToggleModeName(GetNewToggleMode())));
}

void CEMASVMSControlDlg::InitPalette()
{
	vms::initEmasVmsPalette(m_vmsCtrlTL);
	vms::initEmasVmsPalette(m_vmsCtrlTR);
	vms::initEmasVmsPalette(m_vmsCtrlBL);
	vms::initEmasVmsPalette(m_vmsCtrlBR);
}

/**
 * @brief Update each vmscontrol's related ui controls
 * @brief Call this method after corresponding vmscontrol is modified
 */
void CEMASVMSControlDlg::UpdateTL()
{
	int pageNo = m_vmsCtrlTL.getCurrentPageNo();
	m_pageTL.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlTL.isCurrentPageEnabled()) {
		m_enableTL.SetCheck(BST_CHECKED);
		m_flashTL.SetWindowText(vms::getFlashName(m_stCurrEmasVms.pages[pageNo-1].iPageMode));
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
void CEMASVMSControlDlg::UpdateTR()
{
	int pageNo = m_vmsCtrlTR.getCurrentPageNo();
	m_pageTR.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlTR.isCurrentPageEnabled() && !bToggled) {
		m_enableTR.SetCheck(BST_CHECKED);
		m_flashTR.SetWindowText(vms::getFlashName(m_stCurrEmasVms.pages[pageNo-1].iPageMode));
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
void CEMASVMSControlDlg::UpdateBL()
{
	//log.Trace("CEMASVMSControlDlg::UpdateBL", "start. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
	int pageNo = m_vmsCtrlBL.getCurrentPageNo();
	m_pageBL.SetWindowText(MapPageNo(pageNo));

	if (m_vmsCtrlBL.isCurrentPageEnabled()) {
		m_enableBL.SetCheck(BST_CHECKED);
		m_flashBL.EnableWindow(TRUE);
		m_flashBL.SetCurSel(m_flashBL.FindString(0, vms::getFlashName(m_stNewEmasVms.pages[pageNo-1].iPageMode)));
		OnSelchangeLFlash();
		m_templateBL.SetWindowText(vms::getTemplateName(m_vmsCtrlBL.getCurrentTemplateId()));
		m_vmsCtrlBL.ShowWindow(TRUE);
	}
	else {
		m_enableBL.SetCheck(BST_UNCHECKED);
		m_flashBL.SetCurSel(-1);
		m_flashBL.EnableWindow(FALSE);
		m_templateBL.SetWindowText("");
		m_vmsCtrlBL.ShowWindow(FALSE);
	}

	//log.Trace("CEMASVMSControlDlg::UpdateBL", "Display mode - [%d].", GetNewDisplayMode());
	if (GetNewDisplayMode() == 1 || GetNewDisplayMode() == 3) //Show travel time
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

	if(!bToggled)
	{
		UpdateDisplayModeControls();
	}

	m_vmsCtrlBL.Invalidate();
	m_vmsCtrlBL.UpdateWindow();
	//log.Trace("CEMASVMSControlDlg::UpdateBL", "end. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
}

/**
 * @brief Update each vmscontrol's related ui controls
 * @brief Call this method after corresponding vmscontrol is modified
 */
void CEMASVMSControlDlg::UpdateBR()
{
	//log.Trace("CEMASVMSControlDlg::UpdateBR", "start. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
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
		m_flashBR.SetCurSel(m_flashBR.FindString(0, vms::getFlashName(m_stNewEmasVms.pages[pageNo-1].iPageMode)));
		OnSelchangeRFlash();
		m_templateBR.SetWindowText(vms::getTemplateName(m_vmsCtrlBR.getCurrentTemplateId()));
	}
	else {
		m_enableBR.SetCheck(BST_UNCHECKED);
		m_flashBR.SetCurSel(-1);
		m_flashBR.EnableWindow(FALSE);
		m_templateBR.SetWindowText("");
	}
	m_vmsCtrlBR.Invalidate();
	m_vmsCtrlBR.UpdateWindow();
	//log.Trace("CEMASVMSControlDlg::UpdateBR", "end. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
}

void CEMASVMSControlDlg::UpdateDisplayModeControls()
{
	if(!m_vmsCtrlBL.isCurrentPageEnabled())
	{
		//log.Trace("CEMASVMSControlDlg::UpdateDisplayModeControls", "First page not enabled.");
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

		templateType = 0;
	}
	else
	{
		CString templateId = m_vmsCtrlBL.getCurrentTemplateId();
		if(IsBlankTemplate(templateId))
		{
			// Blank template
			//log.Trace("CEMASVMSControlDlg::UpdateDisplayModeControls", "Blank template");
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

			templateType = 0;
		}
		else if(IsHybridTravelTimeTemplate(templateId))
		{
			// Display mode 3
			//log.Trace("CEMASVMSControlDlg::UpdateDisplayModeControls", "Hybrid travel time template");
			m_newTravelTime.EnableWindow(FALSE);
			m_newTravelTime.SetCheck(BST_CHECKED);
			if (SupportHybrid())
			{
				m_newTravelTimePage.EnableWindow(FALSE);
				m_newTravelTimePage.SetCheck(BST_CHECKED);
			}

			templateType = 2;
			SetNewDisplayMode(3);
		}
		else
		{
			// Display mode non-3
			//log.Trace("CEMASVMSControlDlg::UpdateDisplayModeControls", "Non-hybrid travel time template");
			m_newTravelTime.EnableWindow(TRUE);
			m_newTravelTimePage.EnableWindow(FALSE);
			m_newTravelTimePage.SetCheck(BST_UNCHECKED);
			templateType = 1;
			if (m_newTravelTime.GetCheck() == BST_CHECKED)
			{
				SetNewDisplayMode(1);
			}
			else
			{
				SetNewDisplayMode(2);
			}
		}
	}
}

void CEMASVMSControlDlg::ShowCurrentStatus()
{
	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CEMASVMSControlDlg::ShowCurrentStatus ",_T("Lock Failed."));
	}

	SetOpeStatus(pFrame->m_Globe.OPE_STATE[m_stCurrEmasVms.iVmsStat]);
	SetCurrToggleMode();
	SetCurrTravelTime();
	SetCurrDim();

	try {
		CString encodedStr = vms::toString(m_stCurrEmasVms);
		m_vmsCtrlTL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlTR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());

		m_vmsCtrlTL.Invalidate();
		m_vmsCtrlTL.UpdateWindow();
		m_vmsCtrlTR.Invalidate();
		m_vmsCtrlTR.UpdateWindow();

		UpdateTL();
		UpdateTR();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEMASVMSControlDlg::ShowCurrentStatus() " + ex.getMessage());
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CEMASVMSControlDlg::ShowCurrentStatus ",_T("UnLock Failed."));
	}
}

void CEMASVMSControlDlg::ShowNewStatus()
{
	log.Trace("CEMASVMSControlDlg::ShowNewStatus", "start.");
	try {
		CString encodedStr = vms::toString(m_stNewEmasVms);

		log.Trace("CEMASVMSControlDlg::ShowNewStatus", encodedStr);

		m_vmsCtrlBL.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
		m_vmsCtrlBR.setContentFromStringEmas(encodedStr, GetDefaultVmsPage());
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
		AfxMessageBox("CEMASVMSControlDlg::ShowNewStatus() " + ex.getMessage());
	}

	m_focusedCtrl = NONE;
	log.Trace("CEMASVMSControlDlg::ShowNewStatus", "end.");
}

void CEMASVMSControlDlg::ShowCurrentNoStatus()
{
	SetCurrentState(5);
	SetOpeStatus(pFrame->m_Globe.OPE_STATE[m_stCurrEmasVms.iVmsStat]);
	m_currDimMode.SetWindowText("");
	m_currDimLvl.SetWindowText("");
	m_currToggle.SetWindowText("");
	m_vmsCtrlTL.setContentFromStringEmas(GetDefaultVms(), GetDefaultVmsPage());
	m_vmsCtrlTL.setModeAll(VMS_BLANK);
	m_vmsCtrlTL.setCurrentPage(1);
	m_vmsCtrlTL.setEnableAll(FALSE);
	m_vmsCtrlTR.setContentFromStringEmas(GetDefaultVms(), GetDefaultVmsPage());
	m_vmsCtrlTR.setModeAll(VMS_BLANK);
	m_vmsCtrlTR.setCurrentPage(2);
	m_vmsCtrlTR.setEnableAll(FALSE);
	UpdateTL();
	UpdateTR();

	m_stNewEmasVms.ResetPages();
	vms::fromString(m_stNewEmasVms, GetDefaultVms());
	InitBL(GetDefaultVms());
	InitBR(GetDefaultVms());
}

bool CEMASVMSControlDlg::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CEMASVMSControlDlg::GetCurrentStatus(bool showMsgbox)
{
	if (showMsgbox)
	{
		log.TraceFormat("CEMASVMSControlDlg::GetCurrentStatus", "start. EqtId - [%s]", m_EquipId);
	}

	if (m_EquipId == "")
	{
		m_stCurrEmasVms.Reset();
		return false;
	}

	CGlobeVar::ST_EMASVMS_Ctrl stEmasVms;
	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(m_EquipId, (void *)(&stEmasVms), showMsgbox);
	m_stCurrEmasVms = stEmasVms;

	// Entao TODO: check whether control status should be set for getting status
	// 	int cdl_ack,cdd_ack;
	// 	cdl_ack = stEmasVms.cdl_ack;
	// 	cdd_ack = stEmasVms.cdd_ack;
	// 
	// 	if (cdl_ack >= 0 && cdl_ack <= 99 )
	// 		m_cdlCtlStatus.SetWindowText(REPLY_STATE[cdl_ack]);
	// 	if (cdd_ack >= 0 && cdd_ack <= 99)
	// 		m_cddCtlStatus.SetWindowText(REPLY_STATE[cdd_ack]);

	if (showMsgbox)
	{
		log.TraceFormat(
			"CEMASVMSControlDlg::GetCurrentStatus",
			"end. EquipId - [%s], CurrMsg - [%s], OPEStateCode - [%d], OpeStatus - [%s]",
			m_EquipId,
			vms::toString(m_stCurrEmasVms),
			m_stCurrEmasVms.iVmsStat,
			pFrame->m_Globe.OPE_STATE[m_stCurrEmasVms.iVmsStat]);
	}

	return res;
}

void CEMASVMSControlDlg::GetMultiEquipID(CString sEquipID)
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

void CEMASVMSControlDlg::ParsePPViewEditCommand(CString sCommand,
		CString& cmdType)
{
	bool pageEnabled = true;
	m_stNewEmasVms.Reset();

	int nPos = sCommand.Find("~");
	CString header = sCommand.Left(nPos);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
	
	nPos = header.Find("|");
	m_stNewEmasVms.Eqt_Id = header.Left(nPos);
	cmdType = header.Right(header.GetLength()-nPos-1);

	if (cmdType == MSG_CTL_TYPE_CODE) {
		//Extract display mode
		nPos = sCommand.Find(vms::getTokenDelimiter());
		SetNewDisplayMode(atoi(sCommand.Left(nPos))) ;
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract toggle mode
		nPos = sCommand.Find(vms::getTokenDelimiter());
		SetNewToggleMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract message priority
		nPos = sCommand.Find(vms::getTokenDelimiter());
		SetNewMessagePriority(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);


		//Extract Page mode (aka flash mode)
		nPos = sCommand.Find(vms::getTokenDelimiter());
		if (nPos != -1)
		{
			if (sCommand.Left(nPos)!="")
				vms::applyFlash(m_stNewEmasVms, sCommand.Left(nPos));
		}
		else
			throw VmsException("Invalid default message");
		log.Message("CEMASVMSControlDlg::ParsePPViewEditCommand-Flash", sCommand.Left(nPos));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
		
		//check if got content
		nPos = sCommand.Find(vms::getTokenDelimiter());
		if (nPos != -1)
		{
			//if no content or template id is 0
			if ((sCommand.Left(nPos)=="") || (sCommand.Left(nPos)=="0"))
			{
				pageEnabled = false;
			}
		}
		else
			throw VmsException("Invalid default message");
		log.Message("CEMASVMSControlDlg::ParsePPViewEditCommand-Content", sCommand.Left(nPos));
		
		//if page is not enabled
		if (!pageEnabled)
		{
			m_enableBL.SetCheck(BST_UNCHECKED);
			//ShowNewStatus();
		}
		else
		{
			//Extract Page content
			vms::fromString(m_stNewEmasVms, sCommand);
			//ShowNewStatus();
		}


// 		//Extract Page mode (aka flash mode)
// 		nPos = sCommand.Find(vms::getTokenDelimiter());
// 		vms::applyFlash(m_stNewEmasVms, sCommand.Left(nPos));
// 		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
// 
// 		//Extract page content
// 		vms::fromString(m_stNewEmasVms, sCommand);
	}
	else if (cmdType == DIM_CTL_TYPE_CODE) {
		//Extract dim mode
		nPos = sCommand.Find(vms::getEMASDimDelimiter());
		SetNewDimMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract dim level
		SetNewDimLvl(atoi(sCommand));
	}
}

void CEMASVMSControlDlg::ShowWindowTL(BOOL bShow)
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

void CEMASVMSControlDlg::ShowWindowTR(BOOL bShow)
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

void CEMASVMSControlDlg::ShowWindowBL(BOOL bShow)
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

void CEMASVMSControlDlg::ShowWindowBR(BOOL bShow)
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

void CEMASVMSControlDlg::ShowDimCtrl(BOOL bShow)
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

void CEMASVMSControlDlg::ShowTravelToggleCtrl(BOOL bShow)
{
	m_currTravelTime.ShowWindow(bShow);
	m_currTravelTimePage.ShowWindow(bShow);
	m_currToggle.ShowWindow(bShow);
	m_currToggleLbl.ShowWindow(bShow);

	m_newTravelTime.ShowWindow(bShow);
	if (SupportHybrid())
	{
		m_newTravelTimePage.ShowWindow(bShow);
	}

	m_newToggle.ShowWindow(bShow);
	m_newToggleLbl.ShowWindow(bShow);
}

void CEMASVMSControlDlg::ShowButtons(BOOL bShow)
{
	m_Clear.ShowWindow(bShow);
	m_VmsLib.ShowWindow(bShow);
	m_Default.ShowWindow(bShow);
	m_ViewGis.ShowWindow(bShow);
}

void CEMASVMSControlDlg::EnableWindowMutipleSelection(BOOL bShow)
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

void CEMASVMSControlDlg::ToggleTL(BOOL page3)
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

void CEMASVMSControlDlg::ToggleTR(BOOL page3)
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

void CEMASVMSControlDlg::ToggleBL(BOOL page3)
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

void CEMASVMSControlDlg::ToggleBR(BOOL page3)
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

void CEMASVMSControlDlg::SetCurrDim()
{
	m_currDimMode.SetWindowText(vms::getEmasDimModeName(GetCurrDimMode()));

	if (GetCurrDimMode() == 0) // Manual dimming mode
	{
		CString dimLvl;
		dimLvl.Format("Level %d", GetCurrDimLvl());
		m_currDimLvl.SetWindowText(dimLvl);
	}
	else
	{
		m_currDimLvl.SetWindowText("");
	}
}

void CEMASVMSControlDlg::SetCurrToggleMode()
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

void CEMASVMSControlDlg::SetCurrTravelTime()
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

void CEMASVMSControlDlg::SetNewDim()
{
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0,
				vms::getEmasDimModeName(GetNewDimMode())));

	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));
	OnSelchangeDimMode();
}

void CEMASVMSControlDlg::UpdateDimLvl()
{
	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));
}

void CEMASVMSControlDlg::SetNewToggleMode()
{
	m_newToggle.SetCurSel(GetNewToggleMode());
}

void CEMASVMSControlDlg::SetNewTravelTime()
{
	if (GetNewDisplayMode() == 1) {
		m_newTravelTime.SetCheck(BST_CHECKED);
		if (SupportHybrid())
		{
			m_newTravelTimePage.EnableWindow(TRUE);
			m_newTravelTimePage.SetCheck(BST_UNCHECKED);
		}
	}
	else if (GetNewDisplayMode() == 2) {
		m_newTravelTime.SetCheck(BST_UNCHECKED);
		m_newTravelTimePage.EnableWindow(FALSE);
		m_newTravelTimePage.SetCheck(BST_UNCHECKED);
	}
	else if (GetNewDisplayMode() == 3){
		m_newTravelTime.SetCheck(BST_CHECKED);
		if (SupportHybrid())
		{
			m_newTravelTimePage.EnableWindow(TRUE);
			m_newTravelTimePage.SetCheck(BST_CHECKED);
		}
	}
	OnNewTravelTime();
}

CString CEMASVMSControlDlg::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

BOOL CEMASVMSControlDlg::IsEnabled(int pageNo)
{
	return m_vmsCtrlBL.isPageEnabled(pageNo);
}

BOOL CEMASVMSControlDlg::IsReadyToEnable(int pageNo)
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

BOOL CEMASVMSControlDlg::IsReadyToDisable(int pageNo)
{
	for (int i = NoOfPage; i > pageNo; --i)
		if (m_vmsCtrlBL.isPageEnabled(i))
			return FALSE;
	return TRUE;
}

void CEMASVMSControlDlg::SendCmdMsg()
{
	log.Trace("CEMASVMSControlDlg::SendCmdMsg", "start.");
	DisableButtons();

	SetNewMessagePriority(NORMAL_MSGPRIORITY);
	CString msg = FormMsgControl(GetNewDisplayMode(), GetNewToggleMode(), GetNewMessagePriority(), 
		vms::extractFlash(m_stNewEmasVms), m_vmsCtrlBL.exportToString(GetToggleDuration()));

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = m_EquipId;
	emasRemoteCtrl.CtrlTypeCode = MSG_CTL_TYPE_CODE;
	emasRemoteCtrl.NewValue = msg;

	//Add to reply command list
	CEquipCtrlSubDlg::CmdReplyList tReply;
	tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
	tReply.sCommandID = emasRemoteCtrl.CmdID;
	tReply.sEqtID = m_EquipId;
	tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(m_EquipId);
	CEquipCtrlSubDlg::cmdReplyList.Add(tReply);

	CStringArray aReplyList;
	CString sReplyList;
	for (int k = 0; k < CEquipCtrlSubDlg::cmdReplyList.GetSize(); k++)
	{
		CString msg;
		msg.Format("%s, %s", CEquipCtrlSubDlg::cmdReplyList[k].sCommandID, CEquipCtrlSubDlg::cmdReplyList[k].sAbbreveName);
		aReplyList.Add(msg);
	}

	StringUtil::Join(sReplyList, '\n', aReplyList);
	log.TraceFormat("CEMASVMSControlDlg::SendCmdMsg", "Reply count - [%d], Reply list:\n%s", CEquipCtrlSubDlg::cmdReplyList.GetSize(), sReplyList);

	if (!pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl))
	{
		//AfxMessageBox("Failed to send remote control to EMAS");
		log.Message("CEMASVMSControlDlg::SendCmdMsg() failed", "Command ="+ emasRemoteCtrl.NewValue);
		EnableButtons();
	}
	else
	{
		//AfxMessageBox("Successfully sent remote control to EMAS. Reply pending");
		log.Message("CEMASVMSControlDlg::SendCmdMsg() succeeded", "");
	}

	log.Trace("CEMASVMSControlDlg::SendCmdMsg", "end.");
}

//If multiple equipment are selected, default vms will be sent out one by one - zhenbiao
void CEMASVMSControlDlg::SendMultiCmdMsg()
{
	CString msg;
	log.Message("CEMASVMSControlDlg::SendMultiCmdMsg() starts", "");
	DisableButtons();
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	CEquipCtrlSubDlg::CmdReplyList tReply;
	CString sMsg;
	
	if(bImplementMultiDefault) {
		log.Message("CEMASVMSControlDlg::SendMultiCmdMsg", "Default Message");
		std::vector<EMASMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			emasRemoteCtrl.EquipID = it->eqtid;
			emasRemoteCtrl.CtrlTypeCode = MSG_CTL_TYPE_CODE;
			
			msg = FormMsgControl(it->emasvms.iDisplayMode, 
				it->emasvms.iToggleMode, 
				/*it->emasvms.iMsgPriority,*/
				NORMAL_MSGPRIORITY,
				vms::extractFlash(it->emasvms),
				it->eStr);
			
			emasRemoteCtrl.NewValue = msg;
			
	// 		//Add to reply command list
	// 		CEquipCtrlSubDlg::CmdReplyList tReply;
	// 		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
	// 		tReply.sCommandID = emasRemoteCtrl.CmdID;
	// 		tReply.sEqtID = it->eqtid;
	// 		tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(it->eqtid);
	// 		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl))
			{
				//AfxMessageBox("Failed to send remote control to EA");
				log.Message("CEMASVMSControlDlg::SendMultiCmdMsg() failed", "Command ="+ emasRemoteCtrl.NewValue);
				FailedEqt.push_back(it->eqtid);
			}
			else
			{
				//AfxMessageBox("Successfully sent remote control to EA. Reply pending");
				log.Message("CEMASVMSControlDlg::SendMultiCmdMsg() succeeded", it->eqtid);
			}
		}
	}
	else {
		log.Message("CEMASVMSControlDlg::SendMultiCmdMsg", "New VMS Message");
		SetNewMessagePriority(NORMAL_MSGPRIORITY);
		CString msg = FormMsgControl(GetNewDisplayMode(), GetNewToggleMode(), GetNewMessagePriority(), 
			vms::extractFlash(m_stNewEmasVms), m_vmsCtrlBL.exportToString(GetToggleDuration()));
		
		CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
		CEquipCtrlSubDlg::CmdReplyList tReply;
		
		std::vector<CString>::iterator it;
		for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
		{
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			emasRemoteCtrl.EquipID = *it;
			emasRemoteCtrl.CtrlTypeCode = MSG_CTL_TYPE_CODE;
			emasRemoteCtrl.NewValue = msg;
			
// 			//Add to reply command list
// 			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
// 			tReply.sCommandID = emasRemoteCtrl.CmdID;
// 			tReply.sEqtID = *it;
// 			tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(m_EquipId);
// 			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl))
			{
				log.Message("CEMASVMSControlDlg::SendMultiCmdMsg() failed", *it);
			}
			else
			{
				log.Message("CEMASVMSControlDlg::SendMultiCmdMsg() succeeded", *it);
			}
		}
	}
	
	EnableButtons();
	log.Message("CEMASVMSControlDlg::SendMultiCmdMsg() ends", "");
}

void CEMASVMSControlDlg::SendCmdDim()
{
	log.Trace("CEMASVMSControlDlg::SendCmdDim", "start.");
	//if ((GetNewDimMode() == GetCurrDimMode()) &&
			//(GetNewDimLvl() == GetCurrDimLvl()))
			//return;
	DisableButtons();

	CString msg = FormDimControl(GetNewDimMode(), GetNewDimLvl());

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = m_EquipId;
	emasRemoteCtrl.CtrlTypeCode = DIM_CTL_TYPE_CODE;
	emasRemoteCtrl.NewValue = msg;

	//Add to reply command list
	CEquipCtrlSubDlg::CmdReplyList tReply;
	tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
	tReply.sCommandID = emasRemoteCtrl.CmdID;
	tReply.sEqtID = m_EquipId;
	tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(m_EquipId);
	CEquipCtrlSubDlg::cmdReplyList.Add(tReply);

	CStringArray aReplyList;
	CString sReplyList;
	for (int k = 0; k < CEquipCtrlSubDlg::cmdReplyList.GetSize(); k++)
	{
		CString msg;
		msg = CEquipCtrlSubDlg::cmdReplyList[k].sCommandID + ", " + CEquipCtrlSubDlg::cmdReplyList[k].sAbbreveName;
		aReplyList.Add(msg);
	}

	StringUtil::Join(sReplyList, '\n', aReplyList);
	log.TraceFormat("CEMASVMSControlDlg::SendCmdDim", "Reply count - [%d], Reply list:\n%s", CEquipCtrlSubDlg::cmdReplyList.GetSize(), sReplyList);

	if (!pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl))
	{
		//AfxMessageBox("Failed to send remote control to EMAS");
		log.Message("CEMASVMSControlDlg::SendCmdDim() failed",  "Command = " + emasRemoteCtrl.NewValue);
		EnableButtons();
	}
	else
	{
		//AfxMessageBox("Successfully sent remote control to EMAS. Reply pending");
		log.Message("CEMASVMSControlDlg::SendCmdDim() succeeded", "");
	}

	log.Trace("CEMASVMSControlDlg::SendCmdDim", "end.");
}

void CEMASVMSControlDlg::SendMultiCmdDim()
{
	log.Message("CEMASVMSControlDlg::SendMultiCmdDim() starts", "");
	DisableButtons();
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	CEquipCtrlSubDlg::CmdReplyList tReply;
	CString sMsg;
	
	if(bImplementMultiDefault) {
		log.Message("CEMASVMSControlDlg::SendMultiCmdDim", "Default Message");

		std::vector<EMASMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			emasRemoteCtrl.EquipID = it->eqtid;
			emasRemoteCtrl.CtrlTypeCode = DIM_CTL_TYPE_CODE;
			emasRemoteCtrl.NewValue.Format("%d^%d", it->emasvms.iDimMode, it->emasvms.iDimLvl);
			
// 			//Add to reply command list
// 			CEquipCtrlSubDlg::CmdReplyList tReply;
// 			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
// 			tReply.sCommandID = emasRemoteCtrl.CmdID;
// 			tReply.sEqtID = it->eqtid;
// 			tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(it->eqtid);
// 			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl))
			{
				//AfxMessageBox("Failed to send remote control to EA");
				log.Message("CEMASVMSControlDlg::SendMultiCmdDim() failed",  "Command = " + emasRemoteCtrl.NewValue);
				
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
				log.Message("CEMASVMSControlDlg::SendMultiCmdDim() succeeded", it->eqtid);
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
			log.Message("CEMASVMSControlDlg::SendMultiCmdDim()", sMsg);
			AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
		}
	} 
	else {
		log.Message("CEMASVMSControlDlg::SendMultiCmdDim", "New VMS Message");
		
		CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
		CEquipCtrlSubDlg::CmdReplyList tReply;
		CString msg = FormDimControl(GetNewDimMode(), GetNewDimLvl());
		
		std::vector<CString>::iterator it;
		for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
		{
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
			emasRemoteCtrl.EquipID = *it;
			emasRemoteCtrl.CtrlTypeCode = DIM_CTL_TYPE_CODE;
			emasRemoteCtrl.NewValue = msg;
			
// 			//Add to reply command list
// 			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
// 			tReply.sCommandID = emasRemoteCtrl.CmdID;
// 			tReply.sEqtID = *it;
// 			tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(m_EquipId);
// 			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			
			if (!pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl))
			{
				//AfxMessageBox("Failed to send remote control to EMAS");
				log.Message("CEMASVMSControlDlg::SendMultiCmdDim() failed", *it);
			}
			else
			{
				//AfxMessageBox("Successfully sent remote control to EMAS. Reply pending");
				log.Message("CEMASVMSControlDlg::SendMultiCmdDim() succeeded", *it);
			}
		}
	}
	
	EnableButtons();	
	log.Message("CEMASVMSControlDlg::SendMultiCmdDim() ends", "");
}

void CEMASVMSControlDlg::AddCmdMsg()
{
	SetNewMessagePriority(NORMAL_MSGPRIORITY);
	CString msg = FormMsgControl(GetNewDisplayMode(), GetNewToggleMode(), GetNewMessagePriority(),
		vms::extractFlash(m_stNewEmasVms), m_vmsCtrlBL.exportToString(GetToggleDuration()));

	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("%s%s", MSG_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = m_stCurrEmasVms.iVmsStat;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CEMASVMSControlDlg::AddMultipleCmdMsg()
{
	SetNewMessagePriority(NORMAL_MSGPRIORITY);
	CString msg = FormMsgControl(GetNewDisplayMode(), GetNewToggleMode(), GetNewMessagePriority(),
		vms::extractFlash(m_stNewEmasVms), m_vmsCtrlBL.exportToString(GetToggleDuration()));
	
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	//cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("%s%s", MSG_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = m_stCurrEmasVms.iVmsStat;

	log.Message("CEMASVMSControlDlg::AddMultipleCmdMsg()", "");

	std::vector<CString>::iterator it;
	for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
	{
		cmdListItem.sEqtID = *it;
		CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
	}
}

void CEMASVMSControlDlg::AddCmdDim()
{
	CString msg = FormDimControl(GetNewDimMode(), GetNewDimLvl());

	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("%s%s", DIM_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = m_stCurrEmasVms.iVmsStat;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CEMASVMSControlDlg::AddMultipleCmdDim()
{
	CString msg = FormDimControl(GetNewDimMode(), GetNewDimLvl());
	
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	//cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("%s%s", DIM_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = m_stCurrEmasVms.iVmsStat;

	std::vector<CString>::iterator it;
	for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
	{
		cmdListItem.sEqtID = *it;
		CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
	}
}

CString CEMASVMSControlDlg::FormMsgControl(int displayMode, int toggleMode, int msgPriority, CString flashing, CString message)
{
	CString result;
	CStringArray controlTokens;
	controlTokens.Add(StringUtil::toString(displayMode));
	controlTokens.Add(StringUtil::toString(toggleMode));
	controlTokens.Add(StringUtil::toString(msgPriority));
	controlTokens.Add(flashing);
	controlTokens.Add(message);
	StringUtil::Join(result, vms::getEMASMsgDelimiter(), controlTokens);
	log.TraceFormat("CEMASVMSControlDlg::FormMsgControl", "Result string - [%s]", result);
	return result;
}

CString CEMASVMSControlDlg::FormDimControl(int dimMode, int dimLevel)
{
	CString result;
	CStringArray controlTokens;
	controlTokens.Add(StringUtil::toString(dimMode));
	controlTokens.Add(StringUtil::toString(dimLevel));
	StringUtil::Join(result, vms::getEMASDimDelimiter(), controlTokens);
	log.TraceFormat("CEMASVMSControlDlg::FormDimControl", "Result string - [%s]", result);
	return result;
}

void CEMASVMSControlDlg::AddToCmdList(AddCmdType cmdType)
{
	log.TraceFormat("CEMASVMSControlDlg::AddToCmdList", "start. CmdType - [%d], CmdCount - [%d]", cmdType, CEquipCtrlSubDlg::ppCmdList.GetSize());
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

	log.TraceFormat("CEMASVMSControlDlg::AddToCmdList", "end. CmdCount - [%d]", CEquipCtrlSubDlg::ppCmdList.GetSize());
}

void CEMASVMSControlDlg::AddToMultipleCmdList(AddCmdType cmdType)
{
	log.TraceFormat("CEMASVMSControlDlg::AddToMultipleCmdList", "start. CmdType - [%d], CmdCount - [%d]", cmdType, CEquipCtrlSubDlg::ppCmdList.GetSize());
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
	
	log.TraceFormat("CEMASVMSControlDlg::AddToMultipleCmdList", "end. CmdCount - [%d]", CEquipCtrlSubDlg::ppCmdList.GetSize());
}

void CEMASVMSControlDlg::SetOpeStatus(CString opeStatus)
{
	m_opeStatus.SetWindowText(opeStatus);
}

void CEMASVMSControlDlg::DisplayResult( CString sCommand )
{
	CString sEqtId, sCtrlType;
	int iReplyCode;

	EquipmentControlUtil::ParseCommandReply(sCommand, sEqtId, sCtrlType, iReplyCode);

	log.MessageFormat(
		"CEMASVMSControlDlg::DisplayResult",
		"EquipId - [%s], ControlType - [%s], Reply status - [%s]",
		sEqtId,
		sCtrlType,
		vms::getEmasReplyStatusString(iReplyCode));

	if (sEqtId == m_EquipId) {
		if (sCtrlType.CompareNoCase("CDD") == 0){
			m_cddCtlStatus.SetWindowText(REPLY_STATE[iReplyCode]);
		}
		if (sCtrlType.CompareNoCase("CDL") == 0){
			m_cdlCtlStatus.SetWindowText(REPLY_STATE[iReplyCode]);
		}
	}

	CString str1, str2;
	m_cddCtlStatus.GetWindowText(str1);
	m_cdlCtlStatus.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
// 		CIWApp *pApp = (CIWApp *) AfxGetApp();   
// 		Sleep(1000*pApp->GetApplyInterval());
		EnableButtons();
	}

// 	if (GetCurrentStatus())
// 	{
// 		ShowCurrentStatus();
// 	}
}

void CEMASVMSControlDlg::DoAction(CString sType, CString sCommand)
{
	bMutipleEqt = false;
	bImplementMultiDefault = false;
	EnableWindowMutipleSelection(true);
	try
	{
		log.TraceFormat("CEMASVMSControlDlg::DoAction", "start. Type - [%s], Command - [%s]", sType, sCommand);
		if (sType == "GIS_EC") {
			m_EquipId = sCommand;
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			nApplyBehavior = SINGLE_SELECT_FROM_GIS;
		}

		if (sType == "EquipSingleSelection") {
			//clear new status
			//revert back-clear new status
			m_stNewEmasVms.Reset();
			m_cddCtlStatus.SetWindowText("");
			m_cdlCtlStatus.SetWindowText("");
			ShowNewStatus();

			m_EquipId = sCommand;
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			if (GetCurrentStatus()) {
				ShowCurrentStatus();
				//Update GIS when click the equipment id
				pApp->pMiscHandling->UpdateEqtInfoGIS(m_EquipId,"RT");
				CString sMsg;
				sMsg.Format("Send Socket message to update %s on GIS", m_EquipId);
				log.Message("CEMASVMSControlDlg::DoAction", sMsg);
			}
			else {
				ShowCurrentNoStatus();
			}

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
			if ((GetCurrentState() == 2) || (GetCurrentState() == 4)) {
				m_Clear.EnableWindow(TRUE);
				m_Apply.EnableWindow(TRUE);
			}
			else {
				m_Clear.EnableWindow(FALSE);
				m_Apply.EnableWindow(FALSE);
			}

			if(IsEqtInMultiDefaultList(sCommand))
			{
				EnableWindowMutipleSelection(true);
				SetNewEMASDefaultVMS(sCommand);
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
			int nPos = sCommand.Find("|");
			m_EquipId = sCommand.Left(nPos);

			CEquipCtrlSubDlg::ppCmdList.RemoveAll();
			CString cmdType = "";
			ParsePPViewEditCommand(sCommand, cmdType);

			if (cmdType == MSG_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_EDIT_PP_MSG;
			}
			else if (cmdType == DIM_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_EDIT_PP_DIM;
			}
		}

		if (sType == "ImplementViewOnly") {
			int nPos = sCommand.Find("|");
			m_EquipId = sCommand.Left(nPos);
			
			CEquipCtrlSubDlg::ppCmdList.RemoveAll();

			CString cmdType = "";
			ParsePPViewEditCommand(sCommand, cmdType);

			if (cmdType == MSG_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_PP_MSG_ONLY;
			}
			else if (cmdType == DIM_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_PP_DIM_ONLY;
			}
		}

		if (sType == "Command Reply")
		{
			DisplayResult(sCommand);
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
			m_newTravelTimePage.ShowWindow(FALSE);
			m_newToggle.ShowWindow(FALSE);
			m_newToggleLbl.ShowWindow(FALSE);
			m_newDimLvlLbl.ShowWindow(FALSE);
			m_newDimModeLbl.ShowWindow(FALSE);
			m_newDimMode.ShowWindow(FALSE);
			m_newDimLvl.ShowWindow(FALSE);
			m_cddCtlStatus.ShowWindow(FALSE);
			m_cdlCtlStatus.ShowWindow(FALSE);
			ShowWindowBL(FALSE);
			ShowWindowBR(FALSE);
			ShowButtons(FALSE);
		}

		//log.Trace("CEMASVMSControlDlg::DoAction", "end. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::DoAction", "Error occurred");
	}
}

void CEMASVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEMASVMSControlDlg)
	DDX_Control(pDX, IDC_NEW_DIMLV_COMBO, m_newDimLvl);
	DDX_Control(pDX, IDC_NEW_DIMMD_COMBO, m_newDimMode);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGis);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_NEW_TOGGLE_COMBO, m_newToggle);
	DDX_Control(pDX, IDC_NEW_TOGGLE_LABEL, m_newToggleLbl);
	DDX_Control(pDX, IDC_NEW_TRAVEL_TIME, m_newTravelTime);
	DDX_Control(pDX, IDC_NEW_TRAVEL_TIME_PAGE, m_newTravelTimePage);
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_CUR_TOGGLE_LABEL, m_currToggleLbl);
	DDX_Control(pDX, IDC_CUR_TRAVEL_TIME, m_currTravelTime);
	DDX_Control(pDX, IDC_CUR_TRAVEL_TIME_PAGE, m_currTravelTimePage);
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
	DDX_Control(pDX, IDC_CDD_RES, m_cddCtlStatus);
	DDX_Control(pDX, IDC_CDL_RES, m_cdlCtlStatus);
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

void CEMASVMSControlDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
}

void CEMASVMSControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
}

BEGIN_MESSAGE_MAP(CEMASVMSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CEMASVMSControlDlg)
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
	ON_BN_CLICKED(IDC_NEW_TRAVEL_TIME_PAGE, OnNewTravelTimePage)
	ON_CBN_SELCHANGE(IDC_NEW_DIMMD_COMBO, OnSelchangeDimMode)
	ON_CBN_SELCHANGE(IDC_NEW_DIMLV_COMBO, OnSelchangeDimLvl)
	ON_CBN_SELCHANGE(IDC_NEW_TOGGLE_COMBO, OnSelchangeToggle)
	ON_CBN_SELCHANGE(IDC_NEW_LFLASH, OnSelchangeLFlash)
	ON_CBN_SELCHANGE(IDC_NEW_RFLASH, OnSelchangeRFlash)
	ON_WM_TIMER()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CEMASVMSControlDlg::OnInitDialog()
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
		log.Error("CEMASVMSControlDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CEMASVMSControlDlg::OnApply()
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

		log.TraceFormat("CEMASVMSControlDlg::OnApply", "Behavior - [%d]", nApplyBehavior);
		switch (nApplyBehavior) {
		case CEMASVMSControlDlg::SINGLE_SELECT_FROM_GIS:
		case CEMASVMSControlDlg::SINGLE_SELECT_NOPP:
			m_cddCtlStatus.SetWindowText("");
			m_cdlCtlStatus.SetWindowText("");
			m_cddCtlStatus.Invalidate();
			m_cdlCtlStatus.Invalidate();
			m_cddCtlStatus.UpdateWindow();
			m_cdlCtlStatus.UpdateWindow();
			Sleep(1);
			SendCmdMsg();
			SendCmdDim();
			break;
		case CEMASVMSControlDlg::MULTIPLE_SELECT_NOPP:
			Sleep(1);
			FailedEqt.clear();
			SendMultiCmdMsg();
			SendMultiCmdDim();
			EnableWindowMutipleSelection(false);
			m_MultiDefault.clear();
			break;
		case CEMASVMSControlDlg::SINGLE_SELECT_PP:
			AddToCmdList(ADD_CMD_ALL);
			m_Apply.EnableWindow(FALSE);
			break;
		case CEMASVMSControlDlg::MULTIPLE_SELECT_PP:
			AddToMultipleCmdList(ADD_CMD_ALL);
			m_Apply.EnableWindow(FALSE);
			break;
		case CEMASVMSControlDlg::VIEW_EDIT_PP_MSG:
			AddToCmdList(ADD_CMD_MSG);
			m_Apply.EnableWindow(FALSE);
			break;
		case CEMASVMSControlDlg::VIEW_EDIT_PP_DIM:
			AddToCmdList(ADD_CMD_DIM);
			m_Apply.EnableWindow(FALSE);
			break;
		}

		log.Trace("CEMASVMSControlDlg::OnApply", "end.");
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnApply", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnViewGis()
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
					pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS",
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
		log.Error("CEMASVMSControlDlg::OnViewGis", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnClear()
{
	int nPos = m_EquipId.Find("_");
	CString EqType = m_EquipId.Mid(2,3);
	CString m_sMsg = _T("Warning: VMS message will be blank including Travel Time.");

	//Warning message will be pop up for TTP only
	if(EqType == _T("ttp"))
		AfxMessageBox(m_sMsg);

	try
	{
		m_stNewEmasVms.Reset();
		m_cddCtlStatus.SetWindowText("");
		m_cdlCtlStatus.SetWindowText("");
		//vms::fromString(m_stNewEmasVms, GetDefaultVms());
		//vms::applyFlash(m_stNewEmasVms, CString("0") + vms::getPageDelimiter() + "0"  + vms::getPageDelimiter() + "0");
		ShowNewStatus();
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnClear", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnDefault()
{
	if(!bMutipleEqt){
		bool pageEnabled = true;
		try
		{
			EnableWindowMutipleSelection(true);
			SetNewEMASDefaultVMS(m_EquipId);
			ShowNewStatus();
		}
		catch (...)
		{
			log.Error("CEMASVMSControlDlg::OnDefault", "Error occurred");
		}
	}
	else
	{
		m_MultiDefault.clear();
		//std::vector<CString> vTemp;

		CString m_sMsg = _T("Are you sure to implement multiple default VMS?");
		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			EnableWindowMutipleSelection(false);

			bImplementMultiDefault = true;
			
			EMASMultiDefault stTemp;
			CString strTemp;
			std::vector<CString>::const_iterator it;
			for(it = m_MultiEquip.begin(); it != m_MultiEquip.end(); ++ it)
			{
				try{
					strTemp = SetNewEMASDefaultVMS(*it);
					stTemp.eqtid = *it;
					stTemp.emasvms = m_stNewEmasVms;
					stTemp.eStr = strTemp;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CEMASVMSControlDlg::OnDefault", "Error occurred");
				}
				
			}
			
		}
	}
}

CString CEMASVMSControlDlg::SetNewEMASDefaultVMS(CString EquipmentID)
{
	bool pageEnabled = true;
	CString encodedStr = "";

	if (!pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(EquipmentID, (void *) (&encodedStr)))
	{
		log.MessageFormat("CEMASVMSControlDlg::OnDefault() failed.", "Str - [%s]", encodedStr);
		AfxMessageBox("Failed to retrieve default message for " + EquipmentID);
		return _T("");
	}
	else
		log.MessageFormat("CEMASVMSControlDlg::OnDefault() succeeded.", "Str = [%s]", encodedStr);

	CGlobeVar::ST_EMASVMS stTemp = m_stNewEmasVms;

	try {
		//Thought: sscanf would be perfect for this job
		m_stNewEmasVms.Reset();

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

		//Extract message priority
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewMessagePriority(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

		//Extract Page mode (aka flash mode)
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			if (encodedStr.Left(nPos)!="")
				vms::applyFlash(m_stNewEmasVms, encodedStr.Left(nPos));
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
			vms::fromString(m_stNewEmasVms, encodedStr);
			ShowNewStatus();
		}

		return encodedStr;
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		m_stNewEmasVms = stTemp;
		return _T("");
	}
}

void CEMASVMSControlDlg::OnEnableBL()
{
	try
	{
		log.TraceFormat("CEMASVMSControlDlg::OnEnableBL", "start. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
		if (m_enableBL.GetCheck() == BST_CHECKED) {
			int pageNo = m_vmsCtrlBL.getCurrentPageNo();
			if (IsReadyToEnable(pageNo)) {
				if (pageNo == 1)
				{
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetFirstVmsPage());
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetFirstVmsPage());
				}
				else
				{
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
				}

				m_vmsCtrlBL.setEnable(pageNo, TRUE);
				m_vmsCtrlBR.setEnable(pageNo, TRUE); //Also update BR
				m_stNewEmasVms.ResetPages();
				vms::fromString(m_stNewEmasVms, m_vmsCtrlBL.exportToString(GetToggleDuration(false)));

				m_stNewEmasVms.pages[pageNo-1].enabled = true;
			}
			else
				AfxMessageBox("This page is not ready to be enabled.\n Enable and set content for previous page(s) first");

			// Enable travel time and same page for TTP
			if(m_EquipId.Mid(2,3) == _T("ttp"))
			{
				m_newTravelTime.EnableWindow(TRUE);
				m_newTravelTime.SetCheck(BST_CHECKED);
				OnNewTravelTime();
				
				m_newTravelTimePage.EnableWindow(TRUE);
				m_newTravelTimePage.SetCheck(BST_CHECKED);
				OnNewTravelTimePage();
			}
		}
		else {
			int pageNo = m_vmsCtrlBL.getCurrentPageNo();
			if (IsReadyToDisable(pageNo)) {
				if (pageNo == 1)
				{
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetFirstVmsPage());
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetFirstVmsPage());
				}
				else
				{
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
				}

				m_vmsCtrlBL.setEnable(pageNo, FALSE);
				m_vmsCtrlBR.setEnable(pageNo, FALSE); //Also update BR
				m_stNewEmasVms.ResetPages();
				vms::fromString(m_stNewEmasVms, m_vmsCtrlBL.exportToString(GetToggleDuration(false)));

				m_stNewEmasVms.pages[pageNo-1].enabled = false;
			}
			else
				AfxMessageBox("This page is not ready to be disabled. Disable pages after this first");
		}

		UpdateBL();
		log.TraceFormat("CEMASVMSControlDlg::OnEnableBL", "end. NewMsg - [%s]", vms::toString(m_stNewEmasVms));
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnEnableBL", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnEnableBR()
{
	try
	{
		if (m_enableBR.GetCheck() == BST_CHECKED)  {
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			if (IsReadyToEnable(pageNo)) {
				if (pageNo == 1)
				{
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetFirstVmsPage());
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetFirstVmsPage());
				}
				else
				{
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
				}

				m_vmsCtrlBR.setEnable(pageNo, TRUE);
				m_vmsCtrlBL.setEnable(pageNo, TRUE); //Also update BL
				m_stNewEmasVms.ResetPages();
				vms::fromString(m_stNewEmasVms, m_vmsCtrlBL.exportToString(GetToggleDuration(false)));
			}
			else
				AfxMessageBox("This page is not ready to be enabled.\n Enable and set content for previous page(s) first");
		}
		else {
			int pageNo = m_vmsCtrlBR.getCurrentPageNo();
			if (IsReadyToDisable(pageNo)) {
				if (pageNo == 1)
				{
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetFirstVmsPage());
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetFirstVmsPage());
				}
				else
				{
					m_vmsCtrlBR.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
					m_vmsCtrlBL.setPageFromStringEmas(pageNo, GetDefaultVmsPage());
				}

				m_vmsCtrlBR.setEnable(pageNo, FALSE);
				m_vmsCtrlBL.setEnable(pageNo, FALSE); //Also update BL
				m_stNewEmasVms.ResetPages();
				vms::fromString(m_stNewEmasVms, m_vmsCtrlBL.exportToString(GetToggleDuration(false)));
			}
			else
				AfxMessageBox("This page is not ready to be disabled. Disable pages after this first");
		}
		UpdateBR();
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnEnableBR", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnLPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		m_focusedCtrl = LEFT_CTRL;
		OnVmsLib();
		*pResult = 0;
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnLPageClick", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnRPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		m_focusedCtrl = RIGHT_CTRL;
		OnVmsLib();
		*pResult = 0;
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnRPageClick", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnCurPageTggl()
{
	try
	{
		OnPageToggle();
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnCurPageTggl", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnNewPageTggl()
{
	try
	{
		OnPageToggle();
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnNewPageTggl", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnPageToggle()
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
		log.Error("CEMASVMSControlDlg::OnPageToggle", "Error occurred");
	}
}

void CEMASVMSControlDlg::EnableButtons()
{
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);
	m_Clear.EnableWindow(TRUE);
	m_Apply.EnableWindow(TRUE);
	m_ViewGis.EnableWindow(TRUE);
}

void CEMASVMSControlDlg::DisableButtons()
{
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
	m_Clear.EnableWindow(FALSE);
	m_Apply.EnableWindow(FALSE);
	m_ViewGis.EnableWindow(FALSE);
}

void CEMASVMSControlDlg::OnNewTravelTime()
{
	try
	{
		//log.Trace("CEMASVMSControlDlg::OnNewTravelTime", "start. Display mode - [%d]", GetNewDisplayMode());
		if (m_newTravelTime.GetCheck() == BST_CHECKED) {
			SetNewDisplayMode(1);
			if(templateType == 0) // Undefined or Blank
			{
				if (SupportHybrid())
				{
					m_newTravelTimePage.EnableWindow(TRUE);
					m_newTravelTimePage.SetCheck(BST_UNCHECKED);
				}
			}

			m_vmsCtrlBR.setEnable(3, FALSE);
			m_vmsCtrlBL.setEnable(3, FALSE);
			m_stNewEmasVms.pages[2].enabled = false;
		}
		else {
			SetNewDisplayMode(2);
			m_newTravelTimePage.EnableWindow(FALSE);
			m_newTravelTimePage.SetCheck(BST_UNCHECKED);
			if (IsEnabled(3)) {
				m_vmsCtrlBR.setEnable(3, TRUE);
				m_vmsCtrlBL.setEnable(3, TRUE);
				m_stNewEmasVms.pages[2].enabled = true;
			}
		}
		UpdateBL();
		UpdateBR();
		//log.Trace("CEMASVMSControlDlg::OnNewTravelTime", "end. Display mode - [%d]", GetNewDisplayMode());
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnNewTravelTime", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnNewTravelTimePage()
{
	try
	{
		//log.Trace("CEMASVMSControlDlg::OnNewTravelTimePage", "start. Display mode - [%d]", GetNewDisplayMode());
		if (m_newTravelTimePage.GetCheck() == BST_CHECKED) {
			SetNewDisplayMode(3);
		}
		else {
			SetNewDisplayMode(1);
		}
		UpdateBL();
		UpdateBR();
		//log.Trace("CEMASVMSControlDlg::OnNewTravelTimePage", "end. Display mode - [%d]", GetNewDisplayMode());
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnNewTravelTimePage", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnSelchangeDimMode()
{
	try
	{
		CString dimModeStr;
		m_newDimMode.GetLBText(m_newDimMode.GetCurSel(), dimModeStr);
		SetNewDimMode(vms::getEmasDimModeCode(dimModeStr));
		if (vms::getEmasDimModeCode(dimModeStr) !=  0)
		{
			SetNewDimLvl(0);
			UpdateDimLvl();
			m_newDimLvl.EnableWindow(FALSE);
		}
		else
		{
			SetNewDimLvl(GetNewDimLvl());
			UpdateDimLvl();
			m_newDimLvl.EnableWindow(TRUE);
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnSelchangeDimMode", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnSelchangeDimLvl()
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
		log.Error("CEMASVMSControlDlg::OnSelchangeDimLvl", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnSelchangeToggle()
{
	try
	{
		int toggleMode = vms::getEmasToggleModeCode(GetSelectedName(m_newToggle));
		SetNewToggleMode(toggleMode);
		UpdateFlashCtrl(toggleMode);
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnSelchangeDimLvl", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnSelchangeLFlash()
{
	try
	{
		int flashCode = vms::getFlashCode(GetSelectedName(m_flashBL));
		int pageNo = m_vmsCtrlBL.getCurrentPageNo();
		if (flashCode > 0)
		{
			m_stNewEmasVms.pages[pageNo-1].iPageMode = flashCode;
		}
		else
		{
			m_flashBL.SetCurSel(0);
			m_stNewEmasVms.pages[pageNo-1].iPageMode = vms::getFlashCode(GetSelectedName(m_flashBL));
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnSelchangeLFlash", "Error occurred");
	}
}

void CEMASVMSControlDlg::OnSelchangeRFlash()
{
	try
		{
		int flashCode = vms::getFlashCode(GetSelectedName(m_flashBR));
		int pageNo = m_vmsCtrlBR.getCurrentPageNo();
		if (flashCode > 0)
		{
			m_stNewEmasVms.pages[pageNo-1].iPageMode = flashCode;
		}
		else
		{
			m_flashBR.SetCurSel(0);
			m_stNewEmasVms.pages[pageNo-1].iPageMode = vms::getFlashCode(GetSelectedName(m_flashBR));
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnSelchangeRFlash", "Error occurred");
	}
}

bool CEMASVMSControlDlg::IsFlashValid() const
{
	if (GetNewToggleMode() == 2) //Scroll up
	{
		for (int i = 0; i < NoOfPage; ++i)
			if ((m_stNewEmasVms.pages[i].enabled) 
					&& (m_stNewEmasVms.pages[i].iPageMode != 0)) //Normal
				return false;
	}
	return true;
}

bool CEMASVMSControlDlg::IsDisplayModeValid() const
{
	if (GetNewDisplayMode() == 1) //travel time enable
		if (m_stNewEmasVms.pages[2].enabled == true) //page 3 should not be enabled
			return false;
	return true;
}

bool CEMASVMSControlDlg::IsBlankTemplateValid() const
{
	//Only first page is allowed to be set to blank page
	if ((StringUtil::IsMatch("blank", 
				vms::getTemplateName(StringUtil::toString(m_stNewEmasVms.pages[2].iTemplateId)))) 
			&& (m_stNewEmasVms.pages[2].enabled))
		return false;
	if ((StringUtil::IsMatch("blank", 
				vms::getTemplateName(StringUtil::toString(m_stNewEmasVms.pages[3].iTemplateId)))) 
			&& (m_stNewEmasVms.pages[3].enabled))
		return false;
	return true;
}

bool CEMASVMSControlDlg::IsBlankTemplate(CString templateId)
{	
	log.TraceFormat("CEMASVMSControlDlg::IsBlankTemplate", "Template id: %s", templateId);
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

bool CEMASVMSControlDlg::IsHybridTravelTimeTemplate(CString templateId)
{	
	log.TraceFormat("CEMASVMSControlDlg::IsHybridTravelTimeTemplate", "Template id: %s", templateId);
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

std::vector<CString> CEMASVMSControlDlg::GetTemplateIdList(CVmsLibDlg* libDlg)
{
	std::vector<CString> resultList;
	CStringArray templateIdList;
	libDlg->GetTemplateIdList(templateIdList);
	if(this->GetNewDisplayMode() == 3)
	{
		for(int i = 0; i < templateIdList.GetSize(); i++)
		{
			if(IsHybridTravelTimeTemplate(templateIdList.GetAt(i)))
			{
				resultList.push_back(templateIdList.GetAt(i));
			}
		}
	}
	else
	{
		for(int i = 0; i < templateIdList.GetSize(); i++)
		{
			if(!IsHybridTravelTimeTemplate(templateIdList.GetAt(i)))
			{
				resultList.push_back(templateIdList.GetAt(i));
			}
		}
	}

	return resultList;
}

short CEMASVMSControlDlg::GetToggleDurationByType(CString equipType, bool showMsgbox)
{
	short duration;
	if (!pApp->pITSEquipCtrl->Get_EmasToggleDuration(equipType, duration, true))
	{
		duration = EquipmentControlUtil::GetToggleDuration(equipType);
		CString msg;
		msg.Format("Get toggle duration not successful.\nDefault value %d(seconds) will be used.", duration);
		if (showMsgbox)
		{
			AfxMessageBox(msg);
		}

		log.Trace("CEMASVMSControlDlg::GetToggleDurationByType", msg);
	}

	log.TraceFormat("CEMASVMSControlDlg::GetToggleDurationByType", "Toggle duration %d", duration);
	return duration;
}

void CEMASVMSControlDlg::OnTimer(UINT nIDEvent)
{
	try
	{
		if (GetCurrentStatus(false))
		{
			ShowCurrentStatus();
		}

		CDialog::OnTimer(nIDEvent);
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnTimer", "Error occurred");
	}
}

bool CEMASVMSControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<EMASMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}