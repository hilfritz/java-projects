// PgsVMSControlDlg.cpp: implementation of the CPgsVMSControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PgsVMSControlDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"
#include "EquipIdParser.h"
#include "EquipmentControlUtil.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static const int TIMER_REFRESH_CURRENT_STATUS = 0;
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CPgsVMSControlDlg::CPgsVMSControlDlg(UINT nIdTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIdTemplate, pParent), m_EquipId(""), bMutipleEqt(false), m_MultipleEqt(""),
	m_dimMode("0"), m_brightLvl("0"),
	m_displayMode("0"), m_messageMode("0"), bToggled(false),
	m_toggleTime("1"), m_scrollTime("1")
{
	//{{AFX_DATA_INIT(CPgsVMSControlDlg)
	//}}AFX_DATA_INIT
	nApplyBehavior = SINGLE_SELECT_NOPP;
}

CPgsVMSControlDlg::~CPgsVMSControlDlg()
{
	KillTimer(TIMER_REFRESH_CURRENT_STATUS);
}

void CPgsVMSControlDlg::InitDialog()
{
	m_focusedCtrl = NONE;
	m_VmsLib.ShowWindow(FALSE);
	InitDimCtrl();
	InitDisplayModeCtrl();
	InitMessageModeCtrl();
	InitPageToggleCtrl();
	InitPalette();
	SetCurrDim();
	SetCurrDisplayMode();
	SetCurrMessageMode();
	SetCurrSchedule();

	if (nApplyBehavior == SINGLE_SELECT_NOPP) {
		InitTL(GetDefaultVms());
		InitTR(GetDefaultVms());
		InitBL(GetDefaultVms());
		InitBR(GetDefaultVms());
	}
	else if (nApplyBehavior == SINGLE_SELECT_FROM_GIS) {
		log.Trace("CPgsVMSControlDlg::InitDialog()", "SINGLE_SELECT_FROM_GIS, eqtId = " + m_EquipId);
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
		InitTL(GetDefaultVms());
		InitTR(GetDefaultVms());
		ShowSchedule(TRUE);
		ShowDimCtrl(FALSE);
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		ShowNewStatus();
		m_opeStatus.ShowWindow(FALSE);
		m_ctlStatus.ShowWindow(FALSE);
		m_Apply.EnableWindow(TRUE);
	}
	else if (nApplyBehavior == VIEW_PP_MSG_ONLY) {
		InitTL(GetDefaultVms());
		InitTR(GetDefaultVms());
		ShowSchedule(TRUE);
		ShowDimCtrl(FALSE);
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		ShowNewStatus();
		m_opeStatus.ShowWindow(FALSE);
		m_ctlStatus.ShowWindow(FALSE);
		m_Apply.EnableWindow(FALSE);
	}
	else if (nApplyBehavior == VIEW_EDIT_PP_DIM) {
		InitTL(GetDefaultVms());
		InitTR(GetDefaultVms());
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		SetNewDim();

		ShowWindowTL(FALSE);
		ShowWindowTR(FALSE);
		ShowWindowBL(FALSE);
		ShowWindowBR(FALSE);
		m_currPageTggl.ShowWindow(FALSE);
		m_newPageTggl.ShowWindow(FALSE);
		m_opeStatus.ShowWindow(TRUE);
		m_ctlStatus.ShowWindow(FALSE);
		ShowButtons(FALSE);
		ShowDisplayCtrl(FALSE);
		ShowMessageCtrl(FALSE);
		ShowSchedule(FALSE);
		ShowDimCtrl(TRUE);
		m_Apply.EnableWindow(TRUE);
	}
	else if (nApplyBehavior == VIEW_PP_DIM_ONLY) {
		InitTL(GetDefaultVms());
		InitTR(GetDefaultVms());
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		SetNewDim();

		ShowWindowTL(FALSE);
		ShowWindowTR(FALSE);
		ShowWindowBL(FALSE);
		ShowWindowBR(FALSE);
		m_currPageTggl.ShowWindow(FALSE);
		m_newPageTggl.ShowWindow(FALSE);
		m_opeStatus.ShowWindow(FALSE);
		m_ctlStatus.ShowWindow(FALSE);
		ShowButtons(FALSE);
		ShowDisplayCtrl(FALSE);
		ShowMessageCtrl(FALSE);
		ShowDimCtrl(TRUE);
		ShowSchedule(FALSE);
		m_Apply.EnableWindow(FALSE);
	}
	OnSelchangeMessageMode();

	SetTimer(TIMER_REFRESH_CURRENT_STATUS, 2000, NULL);
}

void CPgsVMSControlDlg::InitDimCtrl()
{
	m_newDimMode.ResetContent();
	m_newDimMode.AddString(vms::getPgsDimModeName(0));
	m_newDimMode.AddString(vms::getPgsDimModeName(1));
	m_newDimMode.AddString(vms::getPgsDimModeName(2));
	m_newDimMode.AddString(vms::getPgsDimModeName(3));
	m_newDimMode.AddString(vms::getPgsDimModeName(4));
	m_newDimMode.SetCurSel(0);

	m_newBrightLvl.ResetContent();
	for (int i = 0; i < 8; ++i) {
		CString brightLvl;
		brightLvl.Format("Level %d", i);
		m_newBrightLvl.AddString(brightLvl);
	}
	m_newBrightLvl.SetCurSel(0);

	SetNewDim();
}

void CPgsVMSControlDlg::InitDisplayModeCtrl()
{
	m_newDisplayMode.ResetContent();
	m_newDisplayMode.AddString(vms::getPgsDisplayMode(0));
	m_newDisplayMode.AddString(vms::getPgsDisplayMode(1));
	m_newDisplayMode.AddString(vms::getPgsDisplayMode(2));
	m_newDisplayMode.SetCurSel(GetNewDisplayMode());
	SetNewDisplayMode();
}

void CPgsVMSControlDlg::InitMessageModeCtrl()
{
	m_newMessageMode.ResetContent();
	m_newMessageMode.AddString(vms::getPgsMsgMode(0));
	m_newMessageMode.AddString(vms::getPgsMsgMode(1));
	m_newMessageMode.AddString(vms::getPgsMsgMode(2));
	SetNewMessageMode();
}

void CPgsVMSControlDlg::InitPageToggleCtrl()
{
	SetButtonUnToggled();
	bToggled = false;
}

void CPgsVMSControlDlg::InitPalette()
{
	vms::initPgsVmsPalette(m_vmsCtrlTL);
	vms::initPgsVmsPalette(m_vmsCtrlTR);
	vms::initPgsVmsPalette(m_vmsCtrlBL);
	vms::initPgsVmsPalette(m_vmsCtrlBR);
}

void CPgsVMSControlDlg::InitTL(CString encodedStr)
{
	try {
		m_vmsCtrlTL.setContentFromString(encodedStr);
		m_vmsCtrlTL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTL.setCurrentPage(1);
		UpdateTL();
	}
	catch (VmsException& ex) {
		log.InsertExceptionError("CPgsVMSControlDlg", ex.getMessage());
	}
}

void CPgsVMSControlDlg::InitTR(CString encodedStr)
{
	log.Trace("CPgsVMSControlDlg::InitTR()", "encodedStr = " + encodedStr);
	try {
		m_vmsCtrlTR.setContentFromString(encodedStr);
		m_vmsCtrlTR.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlTR.setCurrentPage(2);
		UpdateTR();
	}
	catch (VmsException& ex)
	{
		log.InsertExceptionError("CPgsVMSControlDlg", ex.getMessage());
	}
}

void CPgsVMSControlDlg::InitBL(CString encodedStr)
{
	m_vmsCtrlBL.setContentFromString(encodedStr);
	m_vmsCtrlBL.setModeAll(VMS_BLANK);
	m_vmsCtrlBL.setCurrentPage(1);
	m_vmsCtrlBL.setEnableAll(TRUE);
	UpdateBL();
}

void CPgsVMSControlDlg::InitBR(CString encodedStr)
{
	m_vmsCtrlBR.setContentFromString(encodedStr);
	m_vmsCtrlBR.setModeAll(VMS_BLANK);
	m_vmsCtrlBR.setCurrentPage(2);
	m_vmsCtrlBR.setEnableAll(TRUE);
	UpdateBR();
}

void CPgsVMSControlDlg::UpdateTL()
{
	int pageNo = m_vmsCtrlTL.getCurrentPageNo();
	m_pageTL.SetWindowText(MapPageNo(pageNo));
	m_vmsCtrlTL.Invalidate();
	m_vmsCtrlTL.UpdateWindow();
}

void CPgsVMSControlDlg::UpdateTR()
{
	int pageNo = m_vmsCtrlTR.getCurrentPageNo();
	m_pageTR.SetWindowText(MapPageNo(pageNo));
	m_vmsCtrlTR.Invalidate();
	m_vmsCtrlTR.UpdateWindow();
	if (bToggled)
		ShowWindowTR(FALSE);
	else
		ShowWindowTR(TRUE);
}

void CPgsVMSControlDlg::UpdateBL()
{
	if (!bToggled) {
		m_vmsCtrlBL.setCurrentPage(1);
		m_pageBL.SetWindowText(MapPageNo(1));
	}
	else {
		m_vmsCtrlBL.setCurrentPage(3);
		m_pageBL.SetWindowText(MapPageNo(3));
	}

	int pageNo = m_vmsCtrlBL.getCurrentPageNo();
	m_pageBL.SetWindowText(MapPageNo(pageNo));
	m_vmsCtrlBL.Invalidate();
	m_vmsCtrlBL.UpdateWindow();
}

void CPgsVMSControlDlg::UpdateBR()
{
	if (bToggled) {
		ShowWindowBR(FALSE);
	}
	else {
		m_vmsCtrlBR.setCurrentPage(2);
		m_pageBR.SetWindowText(MapPageNo(2));
		ShowWindowBR(TRUE);
	}

	int pageNo = m_vmsCtrlBR.getCurrentPageNo();
	m_pageBR.SetWindowText(MapPageNo(pageNo));
	m_vmsCtrlBR.Invalidate();
	m_vmsCtrlBR.UpdateWindow();
}

void CPgsVMSControlDlg::ShowWindowTL(BOOL bShow)
{
	if (bShow && m_vmsCtrlTL.isCurrentPageEnabled())
		m_vmsCtrlTL.ShowWindow(TRUE);
	else
		m_vmsCtrlTL.ShowWindow(FALSE);
	m_pageTL.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowWindowTR(BOOL bShow)
{
	if (bShow && m_vmsCtrlTR.isCurrentPageEnabled())
		m_vmsCtrlTR.ShowWindow(TRUE);
	else
		m_vmsCtrlTR.ShowWindow(FALSE);
	m_pageTR.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowWindowBL(BOOL bShow)
{
	if (bShow && m_vmsCtrlBL.isCurrentPageEnabled())
		m_vmsCtrlBL.ShowWindow(TRUE);
	else
		m_vmsCtrlBL.ShowWindow(FALSE);
	m_pageBL.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowWindowBR(BOOL bShow)
{
	if (bShow && m_vmsCtrlBR.isCurrentPageEnabled())
		m_vmsCtrlBR.ShowWindow(TRUE);
	else
		m_vmsCtrlBR.ShowWindow(FALSE);
	m_pageBR.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowDimCtrl(BOOL bShow)
{
	m_currDimModeLbl.ShowWindow(bShow);
	m_currDimMode.ShowWindow(bShow);
	m_currBrightLvlLbl.ShowWindow(bShow);
	m_currBrightLvl.ShowWindow(bShow);

	m_newDimModeLbl.ShowWindow(bShow);
	m_newDimMode.ShowWindow(bShow);
	m_newBrightLvlLbl.ShowWindow(bShow);
	m_newBrightLvl.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowSchedule(BOOL bShow)
{
	m_currSchedule.ShowWindow(bShow);
	m_currStartTime.ShowWindow(bShow);
	m_currEndTime.ShowWindow(bShow);
	m_currScheduleLbl.ShowWindow(bShow);
	m_currStartTimeLbl.ShowWindow(bShow);
	m_currEndTimeLbl.ShowWindow(bShow);

	m_newSchedule.ShowWindow(bShow);
	m_newStartTime.ShowWindow(bShow);
	m_newEndTime.ShowWindow(bShow);
	m_newScheduleLbl.ShowWindow(bShow);
	m_newStartTimeLbl.ShowWindow(bShow);
	m_newEndTimeLbl.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowMessageCtrl(BOOL bShow)
{
	m_newMessageModeLbl.ShowWindow(bShow);
	m_newMessageMode.ShowWindow(bShow);
	m_currMessageModeLbl.ShowWindow(bShow);
	m_currMessageMode.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowDisplayCtrl(BOOL bShow)
{
	m_currDisplayModeLbl.ShowWindow(bShow);
	m_currDisplayMode.ShowWindow(bShow);
	m_currToggleTimeLbl.ShowWindow(bShow);
	m_currToggleTime.ShowWindow(bShow);
	m_currScrollTimeLbl.ShowWindow(bShow);
	m_currScrollTime.ShowWindow(bShow);

	m_newDisplayModeLbl.ShowWindow(bShow);
	m_newDisplayMode.ShowWindow(bShow);
	m_newToggleTimeLbl.ShowWindow(bShow);
	m_newToggleTime.ShowWindow(bShow);
	m_newScrollTimeLbl.ShowWindow(bShow);
	m_newScrollTime.ShowWindow(bShow);
}

void CPgsVMSControlDlg::ShowButtons(BOOL bShow)
{
	m_Clear.ShowWindow(bShow);
	m_VmsLib.ShowWindow(bShow);
	m_Default.ShowWindow(bShow);
	m_ViewGis.ShowWindow(bShow);
}

void CPgsVMSControlDlg::EnableWindowMutipleSelection(BOOL bShow)
{
	m_newMessageMode.EnableWindow(bShow);
	m_newSchedule.EnableWindow(bShow);
	m_newDisplayMode.EnableWindow(bShow);
	m_newToggleTime.EnableWindow(bShow);
	m_newScrollTime.EnableWindow(bShow);
	m_newDimMode.EnableWindow(bShow);
	m_newBrightLvl.EnableWindow(bShow);
	m_vmsCtrlBL.EnableWindow(bShow);
	m_vmsCtrlBR.EnableWindow(bShow);
}

void CPgsVMSControlDlg::ShowCurrentStatus()
{
	SetOpeStatus(vms::getPgsOpeStatusString(m_stCurrPgsVms.iVmsStat));
	SetCurrDim();
	SetCurrDisplayMode();
	SetCurrMessageMode();
	SetCurrSchedule();

	CString encodedStr = vms::toString(m_stCurrPgsVms);

	m_vmsCtrlTL.setContentFromString(encodedStr);
	m_vmsCtrlTR.setContentFromString(encodedStr);

	UpdateTL();
	UpdateTR();
	ShowWindowTL(TRUE);
}

void CPgsVMSControlDlg::ShowCurrentNoStatus()
{
	SetOpeStatus("Unknown");
	m_currBrightLvl.SetWindowText("");
	m_currDimMode.SetWindowText("");
	m_currMessageMode.SetWindowText("");
	m_currDisplayMode.SetWindowText("");
	m_currToggleTime.SetWindowText("");
	m_currScrollTime.SetWindowText("");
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

void CPgsVMSControlDlg::ShowNewStatus()
{
	CString encodedStr;
	try {
		encodedStr = vms::toString(m_stNewPgsVms);
		m_vmsCtrlBL.setContentFromString(encodedStr);
		m_vmsCtrlBR.setContentFromString(encodedStr);
		m_vmsCtrlBL.setModeAll(VMS_HARD_READ_ONLY);
		m_vmsCtrlBR.setModeAll(VMS_HARD_READ_ONLY);

		UpdateBL();
		UpdateBR();
		SetNewDisplayMode();
		SetNewMessageMode();
		SetNewSchedule();
		SetNewDim();
	}
	catch (VmsException& ex) {
		AfxMessageBox("CEAVMSControlDlg::ShowNewStatus() " + ex.getMessage() + " " + encodedStr);
	}

	m_focusedCtrl = NONE;
}

BOOL CPgsVMSControlDlg::GetCurrentStatus()
{
	if (m_EquipId == "")
		return false;
	return pApp->pITSEquipCtrl->GetEquipStatus_PGS(m_EquipId,
		   	(void *)(&m_stCurrPgsVms));
}

void CPgsVMSControlDlg::ParsePPViewEditCommand(CString sCommand,
		CString& cmdType)
{
	log.Trace("CPgsVMSControlDlg::ParsePPViewEditCommand()", "sCommand = "
			+ sCommand + "; cmdType = " + cmdType);
	int nPos = sCommand.Find("~");
	CString header = sCommand.Left(nPos);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	log.Trace("CPgsVMSControlDlg::ParsePPViewEditCommand()", "header = " + header);
	nPos = header.Find("|");
	m_stNewPgsVms.Eqt_Id = header.Left(nPos);
	m_EquipId = m_stNewPgsVms.Eqt_Id;
	cmdType = header.Right(header.GetLength()-nPos-1);

	if (cmdType == "DISP_TXT_MSG") {
		//Extract message mode
		nPos = sCommand.Find("^");
		log.Trace("Msg mode = ", sCommand.Left(nPos));
		SetNewMessageMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract display mode
		nPos = sCommand.Find("^");
		log.Trace("Disp mode = ", sCommand.Left(nPos));
		SetNewDisplayMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract toggle time
		nPos = sCommand.Find("^");
		log.Trace("Toggle time = ", sCommand.Left(nPos));
		SetNewToggleTime(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract scroll time
		nPos = sCommand.Find("^");
		SetNewScrollTime(atoi(sCommand.Left(nPos)));
		log.Trace("Scroll time = ", sCommand.Left(nPos));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract schedule
		nPos = sCommand.Find("^");
		if (sCommand.Left(nPos) == "T")
			SetNewSchedule(true);
		else if (sCommand.Left(nPos) == "F")
			SetNewSchedule(false);
		else
			SetNewSchedule(false);
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract start time
		nPos = sCommand.Find("^");
		SetNewStartTime(atol(sCommand.Left(nPos)));
		log.Trace("Start time = ", sCommand.Left(nPos));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract end time
		nPos = sCommand.Find("^");
		SetNewEndTime(atol(sCommand.Left(nPos)));
		log.Trace("End time = ", sCommand.Left(nPos));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract page content
		log.Trace("CPgsVMSControlDlg::ParsePPViewEditCommand()", "page content = " + sCommand);
		vms::fromString(m_stNewPgsVms, sCommand);
	}
	else if (cmdType == "SET_DIM_LVL") {
		//Extract dim mode
		nPos = sCommand.Find("^");
		SetNewDimMode(atoi(sCommand.Left(nPos)));
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract dim level
		SetNewBrightLvl(atoi(sCommand));
	}
}

void CPgsVMSControlDlg::ToggleTL(BOOL page3)
{
	if (page3) {
		m_vmsCtrlTL.setCurrentPage(3);
		UpdateTL();
		ShowWindowTL(TRUE);
	}
	else {
		m_vmsCtrlTL.setCurrentPage(1);
		UpdateTL();
		ShowWindowTL(TRUE);
	}
}

void CPgsVMSControlDlg::ToggleTR(BOOL page3)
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

void CPgsVMSControlDlg::ToggleBL(BOOL page3)
{
	if (page3) {
		m_vmsCtrlBL.setCurrentPage(3);
		UpdateBL();
		ShowWindowBL(TRUE);
	}
	else {
		m_vmsCtrlBL.setCurrentPage(1);
		UpdateBL();
		ShowWindowBL(TRUE);
	}
}

void CPgsVMSControlDlg::ToggleBR(BOOL page3)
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

void CPgsVMSControlDlg::OnPageToggle()
{
	OnSelchangeMessageMode();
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

void CPgsVMSControlDlg::EnableButtons()
{
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);
	m_Clear.EnableWindow(TRUE);
	m_Apply.EnableWindow(TRUE);
	m_ViewGis.EnableWindow(TRUE);
}

void CPgsVMSControlDlg::DisableButtons()
{
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
	m_Clear.EnableWindow(FALSE);
	m_Apply.EnableWindow(FALSE);
	m_ViewGis.EnableWindow(FALSE);
}

void CPgsVMSControlDlg::DoAction(CString sType, CString sCommand)
{
	bMutipleEqt = false;

	try
	{
		if (sType == "GIS_EC") {
			m_EquipId = sCommand;
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			nApplyBehavior = SINGLE_SELECT_FROM_GIS;
		}
		if (sType == "EquipSingleSelection") {
			//clear new status
			m_stNewPgsVms.Reset();
			ShowNewStatus();

			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			m_EquipId = sCommand;
			if (GetCurrentStatus())
				ShowCurrentStatus();
			else
			{
				ShowCurrentNoStatus();
			}

			if (bAddEquipPPlan) {
				nApplyBehavior = SINGLE_SELECT_PP;
				m_Apply.SetWindowText("Add");
			}
			else {
				nApplyBehavior = SINGLE_SELECT_NOPP;
				m_Apply.SetWindowText("Apply");
			}
			EnableButtons();

			if(IsEqtInMultiDefaultList(sCommand))
			{
				EnableWindowMutipleSelection(true);
				SetNewPGSDefaultVMS(sCommand);
				ShowNewStatus();
				nApplyBehavior = MULTIPLE_SELECT_NOPP;
			}
			else
				m_MultiDefault.clear();
		}

		if (sType == "EquipMultiSelections") {
			m_MultipleEqt = sCommand;
			bMutipleEqt = true;
			nApplyBehavior = MULTIPLE_SELECT_NOPP;
			m_Apply.SetWindowText("Apply");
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

			log.Message("CPgsVMSControlDlg::DoAction(\"Command Reply\"). EquipId= ", sEquipId + " Command type = " + sControlType + " Reply status= " + vms::getEaReplyStatusString(iReplyCode));
			m_ctlStatus.SetWindowText(vms::getEaReplyStatusString(iReplyCode));
			if (GetCurrentStatus())
				ShowCurrentStatus();
			//else
				//ShowCurrentNoStatus();
			EnableButtons();
		}

		if (sType == "EquipNoSelection")
		{
			m_EquipId = "";
			//DisableButtons();
			//ShowCurrentNoStatus();
		}
	}
	catch (...)
	{
		log.Error("CPgsVMSControlDlg::DoAction", "Error occurred");
	}
}

void CPgsVMSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPgsVMSControlDlg)
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGis);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);

	DDX_Control(pDX, IDC_OPE_STATUS, m_opeStatus);
	DDX_Control(pDX, IDC_CTRL_STATUS, m_ctlStatus);
	//Current controls
	DDX_Control(pDX, IDC_CUR_BRIGHTLV_LBL, m_currBrightLvlLbl);
	DDX_Control(pDX, IDC_CUR_DIMMD_LBL, m_currDimModeLbl);
	DDX_Control(pDX, IDC_CUR_DISPLAYMD_LBL, m_currDisplayModeLbl);
	DDX_Control(pDX, IDC_CUR_MESSAGEMD_LBL, m_currMessageModeLbl);
	DDX_Control(pDX, IDC_CUR_TOGGLETM_LBL, m_currToggleTimeLbl);
	DDX_Control(pDX, IDC_CUR_SCROLLTM_LBL, m_currScrollTimeLbl);
	DDX_Control(pDX, IDC_CUR_BRIGHTLV, m_currBrightLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_currDimMode);
	DDX_Control(pDX, IDC_CUR_MESSAGEMD, m_currMessageMode);
	DDX_Control(pDX, IDC_CUR_DISPLAYMD, m_currDisplayMode);
	DDX_Control(pDX, IDC_CUR_TOGGLETM, m_currToggleTime);
	DDX_Control(pDX, IDC_CUR_SCROLLTM, m_currScrollTime);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL, m_currPageTggl);
	DDX_Control(pDX, IDC_CUR_SCHEDULE, m_currSchedule);
	DDX_Control(pDX, IDC_CUR_START_TIME, m_currStartTime);
	DDX_Control(pDX, IDC_CUR_END_TIME, m_currEndTime);
	DDX_Control(pDX, IDC_CUR_SCHEDULE_LBL, m_currScheduleLbl);
	DDX_Control(pDX, IDC_CUR_START_TIME_LBL, m_currStartTimeLbl);
	DDX_Control(pDX, IDC_CUR_END_TIME_LBL, m_currEndTimeLbl);
	//New controls
	DDX_Control(pDX, IDC_NEW_BRIGHTLV_LBL, m_newBrightLvlLbl);
	DDX_Control(pDX, IDC_NEW_DIMMD_LBL, m_newDimModeLbl);
	DDX_Control(pDX, IDC_NEW_DISPLAYMD_LBL, m_newDisplayModeLbl);
	DDX_Control(pDX, IDC_NEW_MESSAGEMD_LBL, m_newMessageModeLbl);
	DDX_Control(pDX, IDC_NEW_TOGGLETM_LBL, m_newToggleTimeLbl);
	DDX_Control(pDX, IDC_NEW_SCROLLTM_LBL, m_newScrollTimeLbl);
	DDX_Control(pDX, IDC_NEW_BRIGHTLV, m_newBrightLvl);
	DDX_Control(pDX, IDC_NEW_DIMMD, m_newDimMode);
	DDX_Control(pDX, IDC_NEW_MESSAGEMD, m_newMessageMode);
	DDX_Control(pDX, IDC_NEW_DISPLAYMD, m_newDisplayMode);
	DDX_Control(pDX, IDC_NEW_TOGGLETM, m_newToggleTime);
	DDX_Control(pDX, IDC_NEW_SCROLLTM, m_newScrollTime);
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL, m_newPageTggl);
	DDX_Control(pDX, IDC_NEW_SCHEDULE, m_newSchedule);
	DDX_Control(pDX, IDC_NEW_START_TIME, m_newStartTime);
	DDX_Control(pDX, IDC_NEW_END_TIME, m_newEndTime);
	DDX_Control(pDX, IDC_NEW_SCHEDULE_LBL, m_newScheduleLbl);
	DDX_Control(pDX, IDC_NEW_START_TIME_LBL, m_newStartTimeLbl);
	DDX_Control(pDX, IDC_NEW_END_TIME_LBL, m_newEndTimeLbl);
	//VMS controls
	DDX_Control(pDX, IDC_PAGEBR, m_pageBR);
	DDX_Control(pDX, IDC_PAGEBL, m_pageBL);
	DDX_Control(pDX, IDC_PAGETR, m_pageTR);
	DDX_Control(pDX, IDC_PAGETL, m_pageTL);
	DDX_Control(pDX, IDC_VMSVIEWER_TL, m_vmsCtrlTL);
	DDX_Control(pDX, IDC_VMSVIEWER_TR, m_vmsCtrlTR);
	DDX_Control(pDX, IDC_VMSVIEWER_BL, m_vmsCtrlBL);
	DDX_Control(pDX, IDC_VMSVIEWER_BR, m_vmsCtrlBR);
	//}}AFX_DATA_MAP
}

void CPgsVMSControlDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
}

void CPgsVMSControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
}

void CPgsVMSControlDlg::SetCurrDim()
{
	m_currDimMode.SetWindowText(vms::getPgsDimModeName(GetCurrDimMode()));

	CString brightLvl;
	brightLvl.Format("Level %d", GetCurrBrightLvl());
	m_currBrightLvl.SetWindowText(brightLvl);
}

void CPgsVMSControlDlg::SetCurrDisplayMode()
{
	if (GetCurrDisplayMode() == 0) {
		m_currDisplayMode.SetWindowText(
				vms::getPgsDisplayMode(GetCurrDisplayMode()));
		m_currToggleTime.SetWindowText(
				StringUtil::toString(GetCurrToggleTime()));
		m_currToggleTimeLbl.ShowWindow(TRUE);
		m_currToggleTime.ShowWindow(TRUE);
		m_currScrollTime.ShowWindow(FALSE);
		m_currScrollTimeLbl.ShowWindow(FALSE);
	}
	if (GetCurrDisplayMode() == 1) {
		m_currDisplayMode.SetWindowText(
				vms::getPgsDisplayMode(GetCurrDisplayMode()));
		m_currScrollTime.SetWindowText(StringUtil::toString(GetCurrScrollTime()));
		m_currScrollTime.ShowWindow(TRUE);
		m_currScrollTimeLbl.ShowWindow(TRUE);
		m_currToggleTimeLbl.ShowWindow(FALSE);
		m_currToggleTime.ShowWindow(FALSE);
	}
	if (GetCurrDisplayMode() == 2) {
		m_currDisplayMode.SetWindowText(vms::getPgsDisplayMode(GetCurrDisplayMode()));
		m_currScrollTime.ShowWindow(FALSE);
		m_currScrollTimeLbl.ShowWindow(FALSE);
		m_currToggleTimeLbl.ShowWindow(FALSE);
		m_currToggleTime.ShowWindow(FALSE);
	}
}

void CPgsVMSControlDlg::SetCurrMessageMode()
{
	m_currMessageMode.SetWindowText(vms::getPgsMsgMode(GetCurrMessageMode()));
}

void CPgsVMSControlDlg::SetCurrSchedule()
{
	if (IsCurrSchedule())
	{
		//AfxMessageBox("scheduled " + StringUtil::toString(GetCurrStartTime()) + " " + StringUtil::toString(GetCurrEndTime()));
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

void CPgsVMSControlDlg::SetNewDim()
{
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0,
				vms::getPgsDimModeName(GetNewDimMode())));

	CString brightLvl;
	brightLvl.Format("Level %d", GetNewBrightLvl());
	m_newBrightLvl.SetCurSel(m_newBrightLvl.FindString(0, brightLvl));
}

void CPgsVMSControlDlg::SetNewDisplayMode()
{
	int newDisplayMode = GetNewDisplayMode();
	m_newDisplayMode.SetCurSel(newDisplayMode);
	if (newDisplayMode == 0) {
		m_newToggleTime.SetWindowText(StringUtil::toString(GetNewToggleTime()));
		m_newToggleTimeLbl.ShowWindow(TRUE);
		m_newToggleTime.ShowWindow(TRUE);
		m_newScrollTime.ShowWindow(FALSE);
		m_newScrollTimeLbl.ShowWindow(FALSE);
	}
	if (newDisplayMode == 1) {
		m_newScrollTime.SetWindowText(StringUtil::toString(GetNewScrollTime()));
		m_newScrollTime.ShowWindow(TRUE);
		m_newScrollTimeLbl.ShowWindow(TRUE);
		m_newToggleTimeLbl.ShowWindow(FALSE);
		m_newToggleTime.ShowWindow(FALSE);
	}
	if (newDisplayMode == 2) {
		m_newScrollTime.ShowWindow(FALSE);
		m_newScrollTimeLbl.ShowWindow(FALSE);
		m_newToggleTimeLbl.ShowWindow(FALSE);
		m_newToggleTime.ShowWindow(FALSE);
	}
}

void CPgsVMSControlDlg::SetNewMessageMode()
{
	m_newMessageMode.SetCurSel(GetNewMessageMode());
	OnSelchangeMessageMode();
}

void CPgsVMSControlDlg::SetNewSchedule()
{
	if (IsNewSchedule())
	{
		m_newSchedule.SetCheck(BST_CHECKED);
		CString sTime = CMappingBuffer::ConvertTimeToString(GetNewStartTime());
		log.Trace("Start time = ", StringUtil::toString(GetNewStartTime()) + " " + sTime);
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

void CPgsVMSControlDlg::SetNewToggleTime()
{
	CString newToggleTime;
	m_newToggleTime.GetWindowText(newToggleTime);
	SetNewToggleTime(atoi(newToggleTime));
}

void CPgsVMSControlDlg::SetNewScrollTime()
{
	CString newScrollTime;
	m_newScrollTime.GetWindowText(newScrollTime);
	SetNewScrollTime(atoi(newScrollTime));
}

CString CPgsVMSControlDlg::MapPageNo(int pageNo)
{
	CString output;
	output.Format("Page %d", pageNo);
	return output;
}

void CPgsVMSControlDlg::SendCmdMsg()
{
	DisableButtons();

	CITSEquipCtrl::ST_PGS_REMOTE_CTRL pgsRemoteCtrl;
	pgsRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	pgsRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	pgsRemoteCtrl.EquipID = m_EquipId;
	pgsRemoteCtrl.CtrlTypeCode = "DISP_TXT_MSG";
	pgsRemoteCtrl.NewValue.Format("%d^%d^%d^%d^%c^%ld^%ld^%s",
			GetNewMessageMode(),  GetNewDisplayMode(), GetNewToggleTime(),
			GetNewScrollTime(), IsNewSchedule()?'T':'F', GetNewStartTime(),
			GetNewEndTime(), m_vmsCtrlBL.exportToString());
	//Add to reply command list
	CEquipCtrlSubDlg::CmdReplyList tReply;
	tReply.sControlType = pgsRemoteCtrl.CtrlTypeCode;
	tReply.sCommandID = pgsRemoteCtrl.CmdID;
	tReply.sEqtID = m_EquipId;
	tReply.sAbbreveName = EquipIdParser::GetPgsEquipType(m_EquipId);
	CEquipCtrlSubDlg::cmdReplyList.Add(tReply);

	if (!pApp->pITSEquipCtrl->SendRemoteControl_PGS(pgsRemoteCtrl))
	{
		log.Warning("CPgsVMSControlDlg::SendCmdMsg() failed", "Command ="+
				pgsRemoteCtrl.NewValue);
		m_ctlStatus.SetWindowText("Failed to send");
		EnableButtons();
	}
	else
	{
		log.Message("CPgsVMSControlDlg::SendCmdMsg() succeeded", "");
		m_ctlStatus.SetWindowText("Pending reply...");
	}
}

void CPgsVMSControlDlg::SendMultiCmdMsg()
{
	log.Message("CPgsVMSControlDlg::SendMultiCmdMsg() starts", "");
	DisableButtons();

	CITSEquipCtrl::ST_PGS_REMOTE_CTRL pgsRemoteCtrl;

	std::vector<PGSMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		pgsRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		pgsRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		pgsRemoteCtrl.EquipID = it->eqtid;
		pgsRemoteCtrl.CtrlTypeCode = "DISP_TXT_MSG";
		pgsRemoteCtrl.NewValue.Format("%d^%d^%d^%d^%c^%ld^%ld^%s",
			it->pgsvms.iMessageMode, it->pgsvms.iDisplayMode, it->pgsvms.iToggleTime,
			it->pgsvms.iScrollingTime, it->pgsvms.bSchedule?'T':'F', it->pgsvms.lStartTime,
		it->pgsvms.lEndTime, it->eStr);

		//Add to reply command list
		CEquipCtrlSubDlg::CmdReplyList tReply;
		tReply.sControlType = pgsRemoteCtrl.CtrlTypeCode;
		tReply.sCommandID = pgsRemoteCtrl.CmdID;
		tReply.sEqtID = m_EquipId;
		tReply.sAbbreveName = EquipIdParser::GetPgsEquipType(m_EquipId);
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		
		if (!pApp->pITSEquipCtrl->SendRemoteControl_PGS(pgsRemoteCtrl))
		{
			log.Warning("CPgsVMSControlDlg::SendCmdMsg() failed", "Command ="+
				pgsRemoteCtrl.NewValue);
			m_ctlStatus.SetWindowText("Failed to send");
			EnableButtons();

			FailedEqt.push_back(it->eqtid);
		}
		else
		{
			log.Message("CPgsVMSControlDlg::SendCmdMsg() succeeded", it->eqtid);
			m_ctlStatus.SetWindowText("Pending reply...");
		}
	}

	EnableButtons();
	log.Message("CPgsVMSControlDlg::SendMultiCmdMsg() ends", "");
}

void CPgsVMSControlDlg::SendCmdDim()
{
	DisableButtons();

	CITSEquipCtrl::ST_PGS_REMOTE_CTRL pgsRemoteCtrl;
	pgsRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	pgsRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	pgsRemoteCtrl.EquipID = m_EquipId;
	pgsRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
	pgsRemoteCtrl.NewValue.Format("%d^%d", GetNewDimMode(),
			GetNewBrightLvl());

	//Add to reply command list
	CEquipCtrlSubDlg::CmdReplyList tReply;
	tReply.sControlType = pgsRemoteCtrl.CtrlTypeCode;
	tReply.sCommandID = pgsRemoteCtrl.CmdID;
	tReply.sEqtID = m_EquipId;
	tReply.sAbbreveName = EquipIdParser::GetPgsEquipType(m_EquipId);
	CEquipCtrlSubDlg::cmdReplyList.Add(tReply);

	if (!pApp->pITSEquipCtrl->SendRemoteControl_PGS(pgsRemoteCtrl))
	{
		log.Warning("CPgsVMSControlDlg::SendCmdDim() failed", "Command ="+
				pgsRemoteCtrl.NewValue);
		m_ctlStatus.SetWindowText("Failed to send");
		EnableButtons();
	}
	else
	{
		log.Message("CPgsVMSControlDlg::SendCmdDim() succeeded", "");
		m_ctlStatus.SetWindowText("Succeeded. Reply pending");
	}
}

void CPgsVMSControlDlg::SendMultiCmdDim()
{
	log.Message("CPgsVMSControlDlg::SendMultiCmdDim() starts", "");
	DisableButtons();
	
	CITSEquipCtrl::ST_PGS_REMOTE_CTRL pgsRemoteCtrl;
	CString sMsg;

	std::vector<PGSMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		pgsRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		pgsRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		pgsRemoteCtrl.EquipID = it->eqtid;
		pgsRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
		pgsRemoteCtrl.NewValue.Format("%d^%d", it->pgsvms.iDimMode,
			it->pgsvms.iBrightLvl);
		
		//Add to reply command list
		CEquipCtrlSubDlg::CmdReplyList tReply;
		tReply.sControlType = pgsRemoteCtrl.CtrlTypeCode;
		tReply.sCommandID = pgsRemoteCtrl.CmdID;
		tReply.sEqtID = m_EquipId;
		tReply.sAbbreveName = EquipIdParser::GetPgsEquipType(m_EquipId);
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		
		if (!pApp->pITSEquipCtrl->SendRemoteControl_PGS(pgsRemoteCtrl))
		{
			log.Warning("CPgsVMSControlDlg::SendCmdDim() failed", "Command ="+
				pgsRemoteCtrl.NewValue);
	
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
			log.Message("CPgsVMSControlDlg::SendMultiCmdDim() succeeded", it->eqtid);
			
		}
	}

	EnableButtons();
	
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
	
	log.Message("CPgsVMSControlDlg::SendMultiCmdDim() ends", "");
}

void CPgsVMSControlDlg::AddCmdMsg()
{
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("DISP_TXT_MSG^%d^%d^%d^%d^%c^%ld^%ld^",
			GetNewMessageMode(),  GetNewDisplayMode(), GetNewToggleTime(),
			GetNewScrollTime(), IsNewSchedule()?'T':'F', GetNewStartTime(),
			GetNewEndTime());
	cmdListItem.sCmd += m_vmsCtrlBL.exportToString();
	cmdListItem.ope_status = m_stCurrPgsVms.iVmsStat;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CPgsVMSControlDlg::AddCmdDim()
{
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("SET_DIM_LVL^%d^%d", GetNewDimMode(),
			GetNewBrightLvl());
	cmdListItem.ope_status = m_stCurrPgsVms.iVmsStat;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CPgsVMSControlDlg::AddToCmdList(AddCmdType cmdType)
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

void CPgsVMSControlDlg::SetOpeStatus(CString opeStatus)
{
	m_opeStatus.SetWindowText(opeStatus);
}

BEGIN_MESSAGE_MAP(CPgsVMSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CPgsVMSControlDlg)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL, OnCurPageTggl)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL, OnNewPageTggl)
	ON_NOTIFY(NM_CLICK, IDC_VMSVIEWER_BL, OnLPageClick)
	ON_NOTIFY(NM_CLICK, IDC_VMSVIEWER_BR, OnRPageClick)
	ON_BN_CLICKED(IDC_NEW_SCHEDULE, OnNewSchedule)
	ON_BN_CLICKED(IDC_NEW_START_TIME, OnNewStartTime)
	ON_BN_CLICKED(IDC_NEW_END_TIME, OnNewEndTime)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_CBN_SELCHANGE(IDC_NEW_DIMMD, OnSelchangeDimMode)
	ON_CBN_SELCHANGE(IDC_NEW_BRIGHTLV, OnSelchangeBrightLvl)
	ON_CBN_SELCHANGE(IDC_NEW_MESSAGEMD, OnSelchangeMessageMode)
	ON_CBN_SELCHANGE(IDC_NEW_DISPLAYMD, OnSelchangeDisplayMode)
	ON_WM_TIMER()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CPgsVMSControlDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	InitDialog();
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CPgsVMSControlDlg::OnCurPageTggl()
{
	OnPageToggle();
}

void CPgsVMSControlDlg::OnNewPageTggl()
{
	OnPageToggle();
}

void CPgsVMSControlDlg::OnLPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	m_focusedCtrl = LEFT_CTRL;
	OnVmsLib();
	*pResult = 0;
}

void CPgsVMSControlDlg::OnRPageClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	m_focusedCtrl = RIGHT_CTRL;
	OnVmsLib();

	*pResult = 0;
}

void CPgsVMSControlDlg::OnDefault()
{	
	if(!bMutipleEqt){
		try 
		{
			EnableWindowMutipleSelection(true);

			CString encodedStr = "";

			if (!pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(m_EquipId, (void *) (&encodedStr)))
			{
				log.MessageFormat("CPgsVMSControlDlg::OnDefault() failed.", "Str - [%s]", encodedStr);
				AfxMessageBox("Failed to retrieve default message for " + m_EquipId);
				return;
			}
			else
				log.MessageFormat("CPgsVMSControlDlg::OnDefault() succeeded.", "Str = [%s]", encodedStr);



			CGlobeVar::ST_PGSVMS stTemp = m_stNewPgsVms;

			try {
				//Extract dim mode
				int nPos = encodedStr.Find("^");
				if (nPos != -1)
					SetNewDimMode(atoi(encodedStr.Left(nPos)));
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract bright level
				nPos = encodedStr.Find("^");
				if (nPos != -1)
					SetNewBrightLvl(atoi(encodedStr.Left(nPos))) ;
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract message mode
				nPos = encodedStr.Find("^");
				if (nPos != -1)
				{
					SetNewMessageMode(atoi(encodedStr.Left(nPos))) ;
				}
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

				//Extract toggle time
				nPos = encodedStr.Find("^");
				if (nPos != -1)
					SetNewToggleTime(atoi(encodedStr.Left(nPos))) ;
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract scrolling time
				nPos = encodedStr.Find("^");
				if (nPos != -1)
					SetNewScrollTime(atoi(encodedStr.Left(nPos))) ;
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract schedule flag
				nPos = encodedStr.Find("^");
				if (nPos != -1)
				{
					if (encodedStr.Left(nPos) == "T")
						SetNewSchedule(true);
					if (encodedStr.Left(nPos) == "F")
						SetNewSchedule(false);
				}
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract start time
				nPos = encodedStr.Find("^");
				if (nPos != -1)
					SetNewStartTime(atoi(encodedStr.Left(nPos))) ;
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract end time
				nPos = encodedStr.Find("^");
				if (nPos != -1)
					SetNewEndTime(atoi(encodedStr.Left(nPos))) ;
				else
					throw VmsException("Invalid default message");
				encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);

				//Extract Page content
				vms::fromString(m_stNewPgsVms, encodedStr);
				ShowNewStatus();

// 				//Update UI
// 				m_vmsCtrlBL.setContentFromString(encodedStr);
// 				m_vmsCtrlBR.setContentFromString(encodedStr);
// 				m_vmsCtrlBL.setModeAll(VMS_SOFT_READ_ONLY);
// 				m_vmsCtrlBR.setModeAll(VMS_SOFT_READ_ONLY);
// 				m_vmsCtrlBL.setEnableAll(TRUE);
// 				m_vmsCtrlBR.setEnableAll(TRUE);
// 				m_vmsCtrlBL.Invalidate();
// 				m_vmsCtrlBL.UpdateWindow();
// 				m_vmsCtrlBR.Invalidate();
// 				m_vmsCtrlBR.UpdateWindow();
// 
// 				//Update UI
// 				UpdateBL();
// 				UpdateBR();
// 				SetNewDim();
// 				SetNewDisplayMode();
// 				SetNewMessageMode();
// 				OnSelchangeMessageMode();
// 				SetNewSchedule();

				return;

			}
			catch (VmsException& ex)
			{
				AfxMessageBox(ex.getMessage());
				//Revert back
				m_stNewPgsVms = stTemp;
				return;
			}
		}
		catch (...)
		{
			log.Error("CPgsVMSControlDlg::OnDefault", "Error occurred");
		}
	}
	else
	{
// 		CString m_sMsg = _T("Are you sure to implement multiple default VMS?");
// 		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
// 		{
// 			EnableWindowMutipleSelection(false);
// 		}

		m_MultiDefault.clear();
		std::vector<CString> vTemp;
		
		CString m_sMsg = _T("Are you sure to implement multiple default VMS?");
		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			EnableWindowMutipleSelection(false);
			
			//Get all IDs of selected equipments and store them to a temp vector
			char *pTemp, *pSource;
			pSource = (LPSTR)(LPCSTR)m_MultipleEqt;
			
			pTemp = strtok(pSource, "+");
			while (pTemp!=NULL)
			{
				vTemp.push_back(pTemp);
				pTemp = strtok (NULL, "+");
			}
			
			PGSMultiDefault stTemp;
			CString strTemp;
			std::vector<CString>::const_iterator it;
			for(it = vTemp.begin(); it != vTemp.end(); ++ it)
			{
				try{
					strTemp = SetNewPGSDefaultVMS(*it);
					stTemp.eqtid = *it;
					stTemp.pgsvms = m_stNewPgsVms;
					stTemp.eStr = strTemp;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CPgsVMSControlDlg::OnDefault", "Error occurred");
				}
				
			}
			
		}
		
		
	}
}

CString CPgsVMSControlDlg::SetNewPGSDefaultVMS(CString EquipmentID)
{
	CString encodedStr = "";
	
	if (!pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(EquipmentID, (void *) (&encodedStr)))
	{
		log.MessageFormat("CPgsVMSControlDlg::OnDefault() failed.", "Str - [%s]", encodedStr);
		AfxMessageBox("Failed to retrieve default message for " + EquipmentID);
		return _T("");
	}
	else
		log.MessageFormat("CPgsVMSControlDlg::OnDefault() succeeded.", "Str = [%s]", encodedStr);
	
	
	
	CGlobeVar::ST_PGSVMS stTemp = m_stNewPgsVms;
	
	try {
		//Extract dim mode
		int nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewDimMode(atoi(encodedStr.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract bright level
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewBrightLvl(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract message mode
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			SetNewMessageMode(atoi(encodedStr.Left(nPos))) ;
		}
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
		
		//Extract toggle time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewToggleTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract scrolling time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewScrollTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract schedule flag
		nPos = encodedStr.Find("^");
		if (nPos != -1)
		{
			if (encodedStr.Left(nPos) == "T")
				SetNewSchedule(true);
			if (encodedStr.Left(nPos) == "F")
				SetNewSchedule(false);
		}
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract start time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewStartTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract end time
		nPos = encodedStr.Find("^");
		if (nPos != -1)
			SetNewEndTime(atoi(encodedStr.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		encodedStr = encodedStr.Right(encodedStr.GetLength()-nPos-1);
		
		//Extract Page content
		//vms::fromString(m_stCurrPgsVms, encodedStr);
		
		//Update UI
		m_vmsCtrlBL.setContentFromString(encodedStr);
		m_vmsCtrlBR.setContentFromString(encodedStr);
		m_vmsCtrlBL.setModeAll(VMS_SOFT_READ_ONLY);
		m_vmsCtrlBR.setModeAll(VMS_SOFT_READ_ONLY);
		m_vmsCtrlBL.setEnableAll(TRUE);
		m_vmsCtrlBR.setEnableAll(TRUE);
		m_vmsCtrlBL.Invalidate();
		m_vmsCtrlBL.UpdateWindow();
		m_vmsCtrlBR.Invalidate();
		m_vmsCtrlBR.UpdateWindow();
		
		//Update UI
		UpdateBL();
		UpdateBR();
		SetNewDim();
		SetNewDisplayMode();
		SetNewMessageMode();
		OnSelchangeMessageMode();
		SetNewSchedule();
		
		return encodedStr;
		
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		m_stNewPgsVms = stTemp;
		return _T("");
	}
}

void CPgsVMSControlDlg::OnClear()
{
	m_stNewPgsVms.Reset();
	m_stNewPgsVms.Eqt_Id = m_stCurrPgsVms.Eqt_Id;
	//vms::fromString(m_stNewPgsVms, GetDefaultVms());
	ShowNewStatus();
}

void CPgsVMSControlDlg::OnApply()
{
	SetNewToggleTime();
	SetNewScrollTime();
	switch (nApplyBehavior) {
		case CPgsVMSControlDlg::SINGLE_SELECT_FROM_GIS:
		case CPgsVMSControlDlg::SINGLE_SELECT_NOPP:
			m_ctlStatus.SetWindowText("Sending command...");
			m_ctlStatus.Invalidate();
			m_ctlStatus.UpdateWindow();
			Sleep(1);

			SendCmdMsg();
			SendCmdDim();
			break;
		case CPgsVMSControlDlg::MULTIPLE_SELECT_NOPP:
			Sleep(1);
			FailedEqt.clear();
			SendMultiCmdMsg();
			SendMultiCmdDim();
			EnableWindowMutipleSelection(true);
			m_MultiDefault.clear();
			break;
		case CPgsVMSControlDlg::SINGLE_SELECT_PP:
			AddToCmdList(ADD_CMD_ALL);
			m_Apply.EnableWindow(FALSE);
			break;
		case CPgsVMSControlDlg::VIEW_EDIT_PP_MSG:
			AddToCmdList(ADD_CMD_MSG);
			m_Apply.EnableWindow(FALSE);
			break;
		case CPgsVMSControlDlg::VIEW_EDIT_PP_DIM:
			AddToCmdList(ADD_CMD_DIM);
			m_Apply.EnableWindow(FALSE);
			break;
	}
}

void CPgsVMSControlDlg::OnViewGis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		if (m_EquipId != "")
		{
			stSendGisTAPos.sEqtID = m_EquipId;
			if (pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("PGS",
				stSendGisTAPos);
			else
				AfxMessageBox("GIS is not available");
		}
		else
			AfxMessageBox("Empty equipment id");
	}
	else
		AfxMessageBox("GIS is not ready!");
}

void CPgsVMSControlDlg::OnSelchangeDimMode()
{
	SetNewDimMode(m_newDimMode.GetCurSel());
}

void CPgsVMSControlDlg::OnSelchangeBrightLvl()
{
	SetNewBrightLvl(m_newBrightLvl.GetCurSel());
}

void CPgsVMSControlDlg::OnSelchangeDisplayMode()
{
	SetNewDisplayMode(m_newDisplayMode.GetCurSel());
	SetNewDisplayMode();
}

void CPgsVMSControlDlg::ToggleMessageMode(BOOL enable)
{
	m_newDisplayMode.EnableWindow(enable);
	m_newToggleTime.EnableWindow(enable);
	m_newScrollTime.EnableWindow(enable);
	m_newDimMode.EnableWindow(enable);
	m_newBrightLvl.EnableWindow(enable);
	m_newSchedule.EnableWindow(enable);
	m_newStartTime.EnableWindow(enable);
	m_newEndTime.EnableWindow(enable);
	//m_newPageTggl.EnableWindow(enable);
}

void CPgsVMSControlDlg::OnSelchangeMessageMode()
{
	SetNewMessageMode(m_newMessageMode.GetCurSel());
	if (m_newMessageMode.GetCurSel() == MSG_MODE_REVERT)
	{
		m_vmsCtrlBL.setEnableAll(FALSE);
		m_vmsCtrlBR.setEnableAll(FALSE);

		ToggleMessageMode(FALSE);
	}
	if (m_newMessageMode.GetCurSel() == MSG_MODE_3_PAGES)
	{
		m_vmsCtrlBL.setEnableAll(TRUE);
		m_vmsCtrlBR.setEnableAll(TRUE);

		ToggleMessageMode(TRUE);
	}
	else if (m_newMessageMode.GetCurSel() == MSG_MODE_1_PAGE)
	{
		m_vmsCtrlBL.setEnableAll(FALSE);
		m_vmsCtrlBR.setEnableAll(FALSE);
		m_vmsCtrlBL.setEnable(1, TRUE);
		m_vmsCtrlBR.setEnable(1, TRUE);

		ToggleMessageMode(TRUE);
	}
	ShowWindowBL(TRUE);
	ShowWindowBR(TRUE);
	UpdateBL();
	UpdateBR();
}

void CPgsVMSControlDlg::OnNewSchedule()
{
	if (m_newSchedule.GetCheck() == BST_CHECKED)
	{
		m_newStartTime.EnableWindow(TRUE);
		m_newEndTime.EnableWindow(TRUE);
		SetNewSchedule(true);
		CString sTime = CMappingBuffer::ConvertTimeToString(GetNewStartTime());
		m_newStartTime.SetWindowText(sTime);
		sTime = CMappingBuffer::ConvertTimeToString(GetNewEndTime());
		m_newEndTime.SetWindowText(sTime);
	}
	else
	{
		m_newStartTime.EnableWindow(FALSE);
		m_newStartTime.SetWindowText("");
		m_newEndTime.EnableWindow(FALSE);
		m_newEndTime.SetWindowText("");
		SetNewSchedule(false);
	}
}

void CPgsVMSControlDlg::OnNewStartTime()
{
	CSetTimeDlg setTimeDlg;
	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		SetNewStartTime(setTimeDlg.curTime.GetTime());
		CString strDate;
		if (setTimeDlg.curTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(setTimeDlg.curTime.GetTime());
		else
			strDate = _T("");
		m_newStartTime.SetWindowText(strDate);
	}
}

void CPgsVMSControlDlg::OnNewEndTime()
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

void CPgsVMSControlDlg::OnTimer(UINT nIDEvent)
{
	if (GetCurrentStatus())
		ShowCurrentStatus();
	CDialog::OnTimer(nIDEvent);
}

bool CPgsVMSControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<PGSMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}