// EAVMSLibDlg.cpp: implementation of the CEAVMSLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EAVMSLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsLibDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CEAVMSLibDlg::CEAVMSLibDlg(UINT nIdTemplate, CWnd* pParent /*= NULL*/)
	: CControllableDialog(nIdTemplate, pParent), sMode(""), m_mode(VMSLIB_CONFIGURATION), m_rFlashing(0)
{
}

CEAVMSLibDlg::~CEAVMSLibDlg()
{
}

BOOL CEAVMSLibDlg::OnInitDialog()
{
	try
	{
		CDialog::OnInitDialog();
		InitPalette();
		m_currVmsCtrl.setITS("EA");
		m_currVmsCtrl.setEqtType("VMS");
		m_propVmsCtrl.setITS("EA");
		m_propVmsCtrl.setEqtType("VMS");
		return TRUE;
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CEAVMSLibDlg::InitPalette()
{
	vms::initEaVmsPalette(m_currVmsCtrl);
	vms::initEaVmsPalette(m_propVmsCtrl);
}

/*virtual*/ void CEAVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);

	DDX_Control(pDX, IDC_LIB_VMS_FLASHING_LBL2, m_propFlashLbl);
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_propBorder);
	DDX_Control(pDX, IDC_LIB_VMS_FLASHING_COMBO, m_proposedFlash);
	DDX_Control(pDX, IDC_VMS_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_VMS_DELETE, m_Delete);
	DDX_Control(pDX, IDC_VMS_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_VMS_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_VMS_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_ADD, m_Add);
	DDX_Control(pDX, IDC_LIB_VMS_FLASHING_EDIT, m_currFlash);
	DDX_Control(pDX, IDC_LIB_VMS_CUR_VMS, m_currVmsCtrl);
	DDX_Control(pDX, IDC_LIB_VMS_PROP_VMS, m_propVmsCtrl);
}

void CEAVMSLibDlg::DoAction(CString sType, CString sCommand)
{
	try
	{
		if (sType == "ShowDebugMessage") {
			m_lListSelID = atol(sCommand);
			AfxMessageBox(GetFromParentList());
		}
		if (sType == "EquipSingleSelection") {
			Reset(m_mode);
			m_lListSelID = atol(sCommand);
			ShowCurrentStatus(GetFromParentList());
			EnableAddModifyDelete(TRUE);
		}
		else if (sType == "EquipNoSelection") {
			if (sCommand == "selection")
				SetMode(VMSLIB_SELECTION);
			else
				SetMode(VMSLIB_CONFIGURATION);
			Reset(m_mode);
		}
		else if (sType == "Shrink") {
			m_Add.ShowWindow(FALSE);
			m_Modify.ShowWindow(FALSE);
			m_Delete.ShowWindow(FALSE);
			m_Confirm.ShowWindow(FALSE);
			m_Cancel.ShowWindow(FALSE);
			m_Clear.ShowWindow(FALSE);
			ResetCurrentVms(VMS_CUSTOM_EDITABLE);

			m_propBorder.ShowWindow(FALSE);
			m_propFlashLbl.ShowWindow(FALSE);
			m_propVmsCtrl.ShowWindow(FALSE);
			m_proposedFlash.ShowWindow(FALSE);
		}
		else if (sType == "Reset") {
			Reset(m_mode);
		}
	}
	catch (...)
	{
		log.Error("CEAVMSLibDlg::DoAction", "Error occurred");
	}
}

void CEAVMSLibDlg::ResetCurrentVms(int mode)
{
	m_currVmsCtrl.reset();
	m_currVmsCtrl.setModeAll(mode);
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
	m_currFlash.SetWindowText(vms::getFlashName(0));
}

void CEAVMSLibDlg::ResetProposedVms(int mode)
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString templateName = pParentWnd->m_sCurrentSelTemplate;
	CString templateId = vms::getTemplateId(templateName);
	if (templateId != "")
		m_propVmsCtrl.setTemplateIdCurrentPage(templateId);
	else
		m_propVmsCtrl.setTemplateIdCurrentPage(GetDefaultTemplateId());
	m_propVmsCtrl.reset();
	m_propVmsCtrl.setModeAll(mode);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
	m_proposedFlash.SetCurSel(0);
}

/*virtual*/ void CEAVMSLibDlg::Reset(int mode)
{
	m_lListSelID = -1;
	sMode = "Init";
	if (mode == VMSLIB_CONFIGURATION) {
		ResetCurrentVms(VMS_HARD_READ_ONLY);
	}
	if (mode == VMSLIB_SELECTION) {
		ResetCurrentVms(VMS_CUSTOM_EDITABLE);
	}
	ResetProposedVms(VMS_NORMAL_EDITABLE);

	EnableCurrentPanel(FALSE);
	EnableProposedPanel(FALSE);
	EnableAddModifyDelete(FALSE); //disable modify and delete button
	m_Add.EnableWindow(TRUE);     //leave add button enabled
	EnableConfirmCancelClear(FALSE);
}

/*virtual*/ void CEAVMSLibDlg::EnableAddModifyDelete(BOOL enable)
{
	m_Add.EnableWindow(enable);
	m_Modify.EnableWindow(enable);
	m_Delete.EnableWindow(enable);
}

/*virtual*/ void CEAVMSLibDlg::EnableConfirmCancelClear(BOOL enable)
{
	m_Confirm.EnableWindow(enable);
	m_Cancel.EnableWindow(enable);
	m_Clear.EnableWindow(enable);
}

/*virtual*/ void CEAVMSLibDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_currFlash.EnableWindow(bEnable);
	m_currVmsCtrl.EnableWindow(bEnable);
}

/*virtual*/ void CEAVMSLibDlg::EnableProposedPanel(BOOL bEnable)
{
	m_proposedFlash.EnableWindow(bEnable);
	m_propVmsCtrl.EnableWindow(bEnable);
}

/*virtual*/ void CEAVMSLibDlg::SetCurrentPanel(CString encodedStr)
{
	m_currVmsCtrl.setContentFromString(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_currVmsCtrl.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		//m_currVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
		m_currVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
	m_currFlash.SetWindowText(vms::getFlashName(m_rFlashing));
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
}

/*virtual*/ void CEAVMSLibDlg::SetProposedPanel(CString encodedStr)
{
	m_propVmsCtrl.setContentFromString(encodedStr);
	m_proposedFlash.SetCurSel(0);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

/*virtual*/ void CEAVMSLibDlg::ShowCurrentStatus(CString encodedStr)
{
	if (encodedStr != "") {
		SetCurrentPanel(encodedStr);
		m_currVmsCtrl.EnableWindow(TRUE);
	}
	else
		AfxMessageBox("VMS lib item's content is empty");
}

CString CEAVMSLibDlg::GetCurrentMessage()
{
	return m_currVmsCtrl.exportToString();
}

/**
 * @brief set m_currVmsCtrl the same as m_propVmsCtrl and enable it
 */
void CEAVMSLibDlg::SetCurrentVms()
{
	CString content = m_propVmsCtrl.exportToString();
	SetCurrentPanel(content);
	m_currVmsCtrl.EnableWindow(TRUE);
}

void CEAVMSLibDlg::InitFlash()
{
	m_proposedFlash.ResetContent();
	for (int i = 0; i < 4; ++i)
		m_proposedFlash.AddString(vms::getFlashName(i));
}

void CEAVMSLibDlg::ConfirmProposedVms()
{
	m_propVmsCtrl.setModeAll(VMS_HARD_READ_ONLY);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

BEGIN_MESSAGE_MAP(CEAVMSLibDlg, CDialog)
	//{{AFX_MSG_MAP(CEAVMSLibDlg)
	ON_BN_CLICKED(IDC_VMS_ADD, OnAdd)
	ON_BN_CLICKED(IDC_VMS_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_VMS_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_VMS_DELETE, OnDelete)
	ON_BN_CLICKED(IDC_VMS_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_VMS_CANCEL, OnCancel)
	ON_CBN_SELCHANGE(IDC_LIB_VMS_FLASHING_COMBO, OnSelchangeFlash)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

void CEAVMSLibDlg::OnAdd()
{
	try
	{
		ASSERT(sMode == "Init");
		sMode = "Add";

		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", "");

		ResetCurrentVms(VMS_HARD_READ_ONLY);
		EnableCurrentPanel(FALSE);

		if (m_mode == VMSLIB_CONFIGURATION) {
			m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
		}
		else if (m_mode == VMSLIB_SELECTION) {
			//m_propVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
			m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
		}
		EnableProposedPanel(TRUE);

		EnableAddModifyDelete(FALSE);
		EnableConfirmCancelClear(TRUE);
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnAdd", "Error occurred");
	}
}

void CEAVMSLibDlg::OnCancel()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
		sMode = "Init";

		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Unlock", "");

		m_currVmsCtrl.EnableWindow(TRUE);
		EnableAddModifyDelete(TRUE);
		EnableConfirmCancelClear(FALSE);
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnCancel", "Error occurred");
	}
}

void CEAVMSLibDlg::OnClear()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		ResetProposedVms(VMS_NORMAL_EDITABLE);
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnClear", "Error occurred");
	}
}

void CEAVMSLibDlg::OnModify()
{
	try
	{
		ASSERT(sMode == "Init");
		if (m_lListSelID != -1) {
			sMode = "Modify";

			CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
			pParentWnd->DoAction("Lock", "");

			m_currVmsCtrl.EnableWindow(FALSE);
			SetProposedPanel(m_currVmsCtrl.exportToString());
			if (m_mode == VMSLIB_CONFIGURATION) {
				m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
			}
			else if (m_mode == VMSLIB_SELECTION) {
				//m_propVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
				m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
			}
			EnableProposedPanel(TRUE);

			EnableAddModifyDelete(FALSE);
			EnableConfirmCancelClear(TRUE);
		}
		else {
			AfxMessageBox("Please select an item first");
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnModify", "Error occurred");
	}
}

void CEAVMSLibDlg::OnConfirm()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		if (sMode == "Add") {
			SetCurrentVms();

			m_lListSelID = AddToParentList();

			ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
			EnableProposedPanel(FALSE);
		}
		else if (sMode == "Modify") {
			SetCurrentVms();

			ModifyParentList();

			ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
			EnableProposedPanel(FALSE);
		}
		else {
			AfxMessageBox("VMS library must be in Add or Modify mode to confirm change");
			ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
			return;
		}

		sMode = "Init";

		UnlockParentList();

		EnableAddModifyDelete(TRUE);
		EnableConfirmCancelClear(FALSE);
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnConfirm", "Error occurred");
	}
}

void CEAVMSLibDlg::OnDelete()
{
	try
	{
		if (m_lListSelID != -1) {
			DeleteFromParentList();
			m_lListSelID = -1;

			ResetCurrentVms(VMS_HARD_READ_ONLY);
			ResetProposedVms(VMS_HARD_READ_ONLY);
			EnableAddModifyDelete(FALSE);
			m_Add.EnableWindow(TRUE);
		}
		else {
			AfxMessageBox("Please select an item first");
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnDelete", "Error occurred");
	}
}

void CEAVMSLibDlg::OnSelchangeFlash()
{
	try
	{
		int i = m_proposedFlash.GetCurSel();
		CString flashName;
		m_proposedFlash.GetLBText(i, flashName);
		m_rFlashing = vms::getFlashCode(flashName);
	}
	catch (...)
	{
		log.Error("CEMASVMSLibDlg::OnSelchangeFlash", "Error occurred");
	}
}

void CEAVMSLibDlg::UnlockParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sSel;
	sSel.Format("%d", m_lListSelID);
	pParentWnd->DoAction("Unlock", sSel);
}

