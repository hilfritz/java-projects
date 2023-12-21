// PgsVMSLibDlg.cpp: implementation of the CPgsVMSLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PgsVMSLibDlg.h"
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

CPgsVMSLibDlg::CPgsVMSLibDlg(UINT nIdTemplate, CWnd* pParent /*= NULL*/)
	: CControllableDialog(nIdTemplate, pParent), sMode(""), m_mode(VMSLIB_CONFIGURATION)
{
}

CPgsVMSLibDlg::~CPgsVMSLibDlg()
{

}

BOOL CPgsVMSLibDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	InitPalette();
	return TRUE;
}

CPgsVMSLibDlg::InitPalette()
{
	vms::initPgsVmsPalette(m_currVmsCtrl);
	vms::initPgsVmsPalette(m_propVmsCtrl);
}

void CPgsVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);

	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_propBorder);
	DDX_Control(pDX, IDC_VMS_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_VMS_DELETE, m_Delete);
	DDX_Control(pDX, IDC_VMS_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_VMS_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_VMS_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_ADD, m_Add);
	DDX_Control(pDX, IDC_LIB_VMS_CUR_VMS, m_currVmsCtrl);
	DDX_Control(pDX, IDC_LIB_VMS_PROP_VMS, m_propVmsCtrl);
}

void CPgsVMSLibDlg::DoAction(CString sType, CString sCommand)
{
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
		m_propVmsCtrl.ShowWindow(FALSE);
	}
	else if (sType == "Reset") {
		Reset(m_mode);
	}
}

void CPgsVMSLibDlg::ResetCurrentVms(int mode)
{	
	m_currVmsCtrl.reset();	
	m_currVmsCtrl.setModeAll(mode);	
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
}

void CPgsVMSLibDlg::ResetProposedVms(int mode)
{
	m_propVmsCtrl.reset();	
	m_propVmsCtrl.setModeAll(mode);	
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

void CPgsVMSLibDlg::Reset(int mode)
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

void CPgsVMSLibDlg::EnableAddModifyDelete(BOOL enable)
{
	m_Add.EnableWindow(enable);
	m_Modify.EnableWindow(enable);
	m_Delete.EnableWindow(enable);
}

void CPgsVMSLibDlg::EnableConfirmCancelClear(BOOL enable)
{
	m_Confirm.EnableWindow(enable);
	m_Cancel.EnableWindow(enable);
	m_Clear.EnableWindow(enable);
}

void CPgsVMSLibDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_currVmsCtrl.EnableWindow(bEnable);
}

void CPgsVMSLibDlg::EnableProposedPanel(BOOL bEnable)
{
	m_propVmsCtrl.EnableWindow(bEnable);
}

void CPgsVMSLibDlg::SetCurrentPanel(CString encodedStr)
{
	m_currVmsCtrl.setContentFromString(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_currVmsCtrl.setModeAll(VMS_HARD_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_currVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
}

void CPgsVMSLibDlg::SetProposedPanel(CString encodedStr)
{
	m_propVmsCtrl.setContentFromString(encodedStr);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

void CPgsVMSLibDlg::ShowCurrentStatus(CString encodedStr) 
{
	if (encodedStr != "") {
		SetCurrentPanel(encodedStr);
		m_currVmsCtrl.EnableWindow(TRUE);
	}
	else
		AfxMessageBox("VMS lib item's content is empty");
}

CString CPgsVMSLibDlg::GetCurrentMessage()
{
	return m_currVmsCtrl.exportToString();
}

/** 
 * @brief set m_currVmsCtrl the same as m_propVmsCtrl and enable it
 */
void CPgsVMSLibDlg::SetCurrentVms()
{
	CString content = m_propVmsCtrl.exportToString();
	SetCurrentPanel(content);
	m_currVmsCtrl.EnableWindow(TRUE);
}

void CPgsVMSLibDlg::ConfirmProposedVms()
{
	m_propVmsCtrl.setModeAll(VMS_HARD_READ_ONLY);	
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

BEGIN_MESSAGE_MAP(CPgsVMSLibDlg, CDialog)
	//{{AFX_MSG_MAP(CPgsVMSLibDlg)
	ON_BN_CLICKED(IDC_VMS_ADD, OnAdd)
	ON_BN_CLICKED(IDC_VMS_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_VMS_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_VMS_DELETE, OnDelete)
	ON_BN_CLICKED(IDC_VMS_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_VMS_CANCEL, OnCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

void CPgsVMSLibDlg::OnAdd() 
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

void CPgsVMSLibDlg::OnCancel() 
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

void CPgsVMSLibDlg::OnClear() 
{
	ASSERT((sMode == "Add") || (sMode == "Modify"));
	ResetProposedVms(VMS_NORMAL_EDITABLE);
}

void CPgsVMSLibDlg::OnModify() 
{
	ASSERT(sMode == "Init");
	if (m_lListSelID != -1) {
		sMode = "Modify";	

		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", ""); 

		EnableCurrentPanel(FALSE);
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

void CPgsVMSLibDlg::OnConfirm() 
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

void CPgsVMSLibDlg::OnDelete() 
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

void CPgsVMSLibDlg::UnlockParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sSel;
	sSel.Format("%d", m_lListSelID);
	pParentWnd->DoAction("Unlock", sSel); 
}

