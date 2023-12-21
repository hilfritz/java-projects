// EVMSLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STEVMSLibDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "WSVConstant.h"
#include "VmsException.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEVMSLibDlg dialog

CEVMSLibDlg::CEVMSLibDlg(CWnd* pParent /*= NULL*/)
	: CControllableDialog(CEVMSLibDlg::IDD, pParent), sMode(""), m_mode(VMSLIB_CONFIGURATION), m_rFlashing(0)
{
	//{{AFX_DATA_INIT(CEVMSLibDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}

CEVMSLibDlg::~CEVMSLibDlg()
{
}

void CEVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEVMSLibDlg)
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
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}

void CEVMSLibDlg::DoAction(CString sType, CString sCommand)
{
	if (sType == "EquipSingleSelection") {
		Reset(m_mode);
		m_lListSelID = atol(sCommand);
		ShowCurrentStatus(GetFromParentList());
		EnableAddModifyDelete(TRUE);
	}
}

void CEVMSLibDlg::ResetCurrentVms(int mode)
{
	m_currVmsCtrl.reset();
	m_currVmsCtrl.setModeAll(mode);
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
	m_currFlash.SetWindowText(vms::getFlashName(0));
}

void CEVMSLibDlg::ResetProposedVms(int mode)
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

void CEVMSLibDlg::Reset(int mode)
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

void CEVMSLibDlg::EnableAddModifyDelete(BOOL enable)
{
	m_Add.EnableWindow(enable);
	m_Modify.EnableWindow(enable);
	m_Delete.EnableWindow(enable);
}

void CEVMSLibDlg::EnableConfirmCancelClear(BOOL enable)
{
	m_Confirm.EnableWindow(enable);
	m_Cancel.EnableWindow(enable);
	m_Clear.EnableWindow(enable);
}

void CEVMSLibDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_currFlash.EnableWindow(bEnable);
	m_currVmsCtrl.EnableWindow(bEnable);
}

void CEVMSLibDlg::EnableProposedPanel(BOOL bEnable)
{
	m_proposedFlash.EnableWindow(bEnable);
	m_propVmsCtrl.EnableWindow(bEnable);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

void CEVMSLibDlg::SetCurrentPanel(CString encodedStr)
{
	m_currVmsCtrl.setContentFromString(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_currVmsCtrl.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_currVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
	m_currFlash.SetWindowText(vms::getFlashName(m_rFlashing));
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
}

void CEVMSLibDlg::SetProposedPanel(CString encodedStr)
{
	m_propVmsCtrl.setContentFromString(encodedStr);
	m_proposedFlash.SetCurSel(0);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

void CEVMSLibDlg::ShowCurrentStatus(CString encodedStr)
{
	if (encodedStr != "") {
		SetCurrentPanel(encodedStr);
		m_currVmsCtrl.EnableWindow(TRUE);
	}
	else
		AfxMessageBox("VMS lib item's content is empty");
}

CString CEVMSLibDlg::GetCurrentMessage()
{
	return m_currVmsCtrl.exportToString();
}

/**
 * @brief set m_currVmsCtrl the same as m_propVmsCtrl and enable it
 */
void CEVMSLibDlg::SetCurrentVms()
{
	CString content = m_propVmsCtrl.exportToString();
	SetCurrentPanel(content);
	m_currVmsCtrl.EnableWindow(TRUE);
}

void CEVMSLibDlg::InitFlash()
{
	m_proposedFlash.ResetContent();
	for (int i = 0; i < 4; ++i)
		m_proposedFlash.AddString(vms::getFlashName(i));
}

void CEVMSLibDlg::ConfirmProposedVms()
{
	m_propVmsCtrl.setModeAll(VMS_HARD_READ_ONLY);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

CString CEVMSLibDlg::GetDefaultTemplateId() const
{
	return WSV::getDefaultEVMSTemplateId();
}

int CEVMSLibDlg::AddToParentList() const
{
/*	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListEVMS.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", "");*/
	//return selId;
	return 1;
}

void CEVMSLibDlg::ModifyParentList() const
{
	/*CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListEVMS[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Unlock", "");
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID));*/
}

void CEVMSLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListEVMS.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", "");
}

CString CEVMSLibDlg::GetFromParentList()
{
	/*CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	WSV::ST_T_EVMS stEVMS = pParentWnd->aListEVMS[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = strtoul(stEVMS.sFlash_Mode,NULL,0);
	return stEVMS.sPage_Msg;*/
	CString str = "Hello";
	return str;
}

void CEVMSLibDlg::UnlockParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sSel;
	sSel.Format("%d", m_lListSelID);
	pParentWnd->DoAction("Unlock", sSel);
}

WSV::ST_T_EVMS CEVMSLibDlg::PrepareData() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	WSV::ST_T_EVMS stEVMS;
	stEVMS.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	//TODO: Add VmsViewerCtrl::exportCurrentPage(WSV::EVMSLibItem);
	return stEVMS;
}

BEGIN_MESSAGE_MAP(CEVMSLibDlg, CDialog)
	//{{AFX_MSG_MAP(CEVMSLibDlg)
	ON_BN_CLICKED(IDC_VMS_ADD, OnAdd)
	ON_BN_CLICKED(IDC_VMS_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_VMS_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_VMS_DELETE, OnDelete)
	ON_BN_CLICKED(IDC_VMS_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_VMS_CANCEL, OnCancel)
	ON_CBN_SELCHANGE(IDC_LIB_VMS_FLASHING_COMBO, OnSelchangeFlash)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CEVMSLibDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	InitFlash();
	try {
		m_currVmsCtrl.setContentFromString(WSV::getDefaultEVMS());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromString(WSV::getDefaultEVMS());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}
	return TRUE;
}

void CEVMSLibDlg::OnAdd()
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

void CEVMSLibDlg::OnCancel()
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

void CEVMSLibDlg::OnClear()
{
	ASSERT((sMode == "Add") || (sMode == "Modify"));
	ResetProposedVms(VMS_NORMAL_EDITABLE);
}

void CEVMSLibDlg::OnModify()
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

void CEVMSLibDlg::OnConfirm()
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

void CEVMSLibDlg::OnDelete()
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

void CEVMSLibDlg::OnSelchangeFlash()
{
	int i = m_proposedFlash.GetCurSel();
	CString flashName;
	m_proposedFlash.GetLBText(i, flashName);
	m_rFlashing = vms::getFlashCode(flashName);
}
/////////////////////////////////////////////////////////////////////////////
// CEVMSLibDlg message handlers
