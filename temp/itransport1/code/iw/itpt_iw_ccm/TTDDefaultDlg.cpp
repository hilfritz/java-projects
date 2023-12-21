// TTDDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TTDDefaultDlg.h"

#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTTDDefaultDlg dialog

CTTDDefaultDlg::CTTDDefaultDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTTDDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTDDefaultDlg)
	//}}AFX_DATA_INIT
}

void CTTDDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTTDDefaultDlg)
	DDX_Control(pDX, IDC_STATIC_LINE1B, m_StaticLine1b);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_PROPOSED_FRM, m_StaticProposedFrm);
	DDX_Control(pDX, IDC_TTD_CANCEL, m_TtdCancel);
	DDX_Control(pDX, IDC_TTD_CLEAR, m_TtdClear);
	DDX_Control(pDX, IDC_TTD_CONFIRM, m_TtdConfirm);
	DDX_Control(pDX, IDC_CUR_ALT2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT1, m_CurAltLine1);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_TTD_MODIFY, m_TtdModify);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTTDDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CTTDDefaultDlg)
	ON_BN_CLICKED(IDC_TTD_CLEAR, OnTtdClear)
	ON_BN_CLICKED(IDC_TTD_MODIFY, OnTtdModify)
	ON_BN_CLICKED(IDC_TTD_CONFIRM, OnTtdConfirm)
	ON_BN_CLICKED(IDC_TTD_CANCEL, OnTtdCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTTDDefaultDlg message handlers

BOOL CTTDDefaultDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	// TODO: Add extra initialization here
	//disable OP
	m_TtdModify.EnableWindow(FALSE);
	//disable input area
	SetInputAreaEnable(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CTTDDefaultDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("EquipSingleSelection") == 0)
	{
		ShowCurrentStatus(sCommand);
		m_TtdModify.EnableWindow(TRUE);
		return;
	}

	if(sType.Compare("EquipMultiSelections") == 0)
	{
		HideCurrentStatus();
		m_TtdModify.EnableWindow(TRUE);
		return;
	}

	if(sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus();
		m_TtdModify.EnableWindow(FALSE);
		return;
	}

	if(sType.Compare("EnableOperation") == 0) {
		if (sCommand == "TRUE") {
			//enable OP
			m_TtdModify.EnableWindow(TRUE);
		}
		else {
			//disable OP
			m_TtdModify.EnableWindow(FALSE);
		}
	}
}

/************************************************
  Show the Current TTD Status
  Yang xiaobo

  01/07/2006
*************************************************/
void CTTDDefaultDlg::ShowCurrentStatus(CString sMsg)
{
	CString sLine1 = "";
	CString sLine1a = "";
	CString sLine1b = "";
	int idx;

	//skip over flashing mode
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get 1st line
	idx = sMsg.Find('/');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1 = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get alt line a & alt line b
	idx = sMsg.Find('/');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1b = sMsg.Right(sMsg.GetLength() - idx - 1);
	sLine1a = sMsg.Left(idx);

	//display
	m_CurLine1.SetWindowText(sLine1);
	m_CurAltLine1.SetWindowText(sLine1a);
	m_CurAltLine2.SetWindowText(sLine1b);
}

void CTTDDefaultDlg::HideCurrentStatus()
{
	m_CurLine1.SetWindowText("");
	m_CurAltLine1.SetWindowText("");
	m_CurAltLine2.SetWindowText("");

	UpdateData(FALSE);
}

void CTTDDefaultDlg::SetInputAreaEnable(BOOL bKey)
{
	m_StaticProposedFrm.EnableWindow(bKey);
	m_StaticLine1a.EnableWindow(bKey);
	m_StaticLine1b.EnableWindow(bKey);
	m_Edit1.EnableWindow(bKey);
	m_Edit2.EnableWindow(bKey);
	m_Edit3.EnableWindow(bKey);
	m_TtdConfirm.EnableWindow(bKey);
	m_TtdCancel.EnableWindow(bKey);
	m_TtdClear.EnableWindow(bKey);

	m_TtdModify.EnableWindow(bKey);
}

void CTTDDefaultDlg::OnTtdClear()
{
	m_Edit1.SetWindowText("");
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
}

void CTTDDefaultDlg::OnTtdModify()
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", "");

	SetInputAreaEnable(TRUE);
	CopyDataToInputArea();
}

BOOL CTTDDefaultDlg::CollectNewInput()
{
	CString sTmp, sTmp1, sTmp2;
	sNewMsg = "";

	//flashing mode
	sTmp = "0,";
	sNewMsg += sTmp;

	//line1
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TTD) {
		MsgTooLong();
		m_Edit1.SetFocus();
		return FALSE;
	}
    sNewMsg += sTmp;

	//line1a
	m_Edit2.GetWindowText(sTmp1);
	sTmp1.TrimRight();
	if ((sTmp1.GetLength() > 0) && (sTmp.GetLength() <= 0)) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Default Message Configuration";
		ErrorDlg.m_sMsg = "Please fill up the text line !";
		ErrorDlg.DoModal();
		m_Edit1.SetFocus();
		return FALSE;
	}
	if (sTmp1.GetLength() > MESSAGE_LENGTH_TTD) {
		MsgTooLong();
		m_Edit2.SetFocus();
		return FALSE;
	}
	if (sTmp1.GetLength() > 0) sNewMsg = sNewMsg + "/" + sTmp1;

	//line1b
	m_Edit3.GetWindowText(sTmp2);
	sTmp2.TrimRight();
	if ((sTmp2.GetLength() > 0) && (sTmp1.GetLength() <= 0)) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Default Message Configuration";
		ErrorDlg.m_sMsg = "Please fill up the text line !";
		ErrorDlg.DoModal();
		m_Edit2.SetFocus();
		return FALSE;
	}
	if (sTmp2.GetLength() > MESSAGE_LENGTH_TTD) {
		MsgTooLong();
		m_Edit3.SetFocus();
		return FALSE;
	}
	if (sTmp2.GetLength() > 0) {
		if (sTmp1.GetLength() <= 0) sNewMsg += "/";
		sNewMsg = sNewMsg + "/" + sTmp2;
	}

	return TRUE;
}

void CTTDDefaultDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TTD);
	str = "The maximal message length is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "VMS Default Message Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}

void CTTDDefaultDlg::CopyDataToInputArea()
{
	CString str;

	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurAltLine1.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurAltLine2.GetWindowText(str);
	m_Edit3.SetWindowText(str);
}

void CTTDDefaultDlg::OnTtdConfirm()
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();

	if (CollectNewInput() == TRUE) {
		pParentWnd->DoAction("Edit", sNewMsg);
		OnTtdCancel();
	}
}

void CTTDDefaultDlg::OnTtdCancel()
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", "");

	OnTtdClear();
	m_TtdModify.EnableWindow(TRUE);
	SetInputAreaEnable(FALSE);
}
