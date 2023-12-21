// TEDDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TEDDefaultDlg.h"


#include "VmsDefaultDlg.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTEDDefaultDlg dialog


CTEDDefaultDlg::CTEDDefaultDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTEDDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTEDDefaultDlg)
	//}}AFX_DATA_INIT
}


void CTEDDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTEDDefaultDlg)
	DDX_Control(pDX, IDC_STATIC_LINE3A, m_StaticLine3a);
	DDX_Control(pDX, IDC_STATIC_LINE3, m_StaticLine3);
	DDX_Control(pDX, IDC_STATIC_LINE2A, m_StaticLine2a);
	DDX_Control(pDX, IDC_STATIC_LINE2, m_StaticLine2);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
	DDX_Control(pDX, IDC_STATIC_FRM2, m_StaticFrm2);
	DDX_Control(pDX, IDC_STATIC_FRM1, m_StaticFrm1);
	DDX_Control(pDX, IDC_STATIC_PROPOSED_FRM, m_StaticProposedFrm);
	DDX_Control(pDX, IDC_TED_CONFIRM, m_TedConfirm);
	DDX_Control(pDX, IDC_TED_CLEAR, m_TedClear);
	DDX_Control(pDX, IDC_TED_CANCEL, m_TedCancel);
	DDX_Control(pDX, IDC_TED_MODIFY, m_TedModify);
	DDX_Control(pDX, IDC_CUR_LINE3, m_CurLine3);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_ALT_LINE3, m_CurAltLine3);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_EDIT1A, m_Edit1A);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT2A, m_Edit2A);
	DDX_Control(pDX, IDC_EDIT3A, m_Edit3A);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTEDDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CTEDDefaultDlg)
	ON_BN_CLICKED(IDC_TED_CLEAR, OnTedClear)
	ON_BN_CLICKED(IDC_TED_MODIFY, OnTedModify)
	ON_BN_CLICKED(IDC_TED_CONFIRM, OnTedConfirm)
	ON_BN_CLICKED(IDC_TED_CANCEL, OnTedCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTEDDefaultDlg message handlers


BOOL CTEDDefaultDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here

	//disable OP
	m_TedModify.EnableWindow(FALSE);
	//disable input area
	SetInputAreaEnable(FALSE);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CTEDDefaultDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("EquipSingleSelection") == 0)
	{
		ShowCurrentStatus(sCommand);
		m_TedModify.EnableWindow(TRUE);
		return;
	}

	if(sType.Compare("EquipMultiSelections") == 0)
	{
		HideCurrentStatus();
		m_TedModify.EnableWindow(TRUE);
		return;	
	}

	if(sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus();
		m_TedModify.EnableWindow(FALSE);
		return;	
	}
}


void CTEDDefaultDlg::ShowCurrentStatus(CString sMsg)
{
	CString sLine1 = "";
	CString sLine1a = "";
	CString sLine2 = "";
	CString sLine2a = "";
	CString sLine3 = "";
	CString sLine3a = "";
	int idx;

	//get 1st line
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1 = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get 2nd line & 3rd line
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sLine2 = sMsg.Left(idx);
	sLine3 = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get line1 & line1a
	idx = sLine1.Find('/');
	if (idx == -1) idx = sLine1.GetLength();
	sLine1a = sLine1.Right(sLine1.GetLength() - idx - 1);
	sLine1 = sLine1.Left(idx);

	//get line2 & line2a
	idx = sLine2.Find('/');
	if (idx == -1) idx = sLine2.GetLength();
	sLine2a = sLine2.Right(sLine2.GetLength() - idx - 1);
	sLine2 = sLine2.Left(idx);

	//get line3 & line3a
	idx = sLine3.Find('/');
	if (idx == -1) idx = sLine3.GetLength();
	sLine3a = sLine3.Right(sLine3.GetLength() - idx - 1);
	sLine3 = sLine3.Left(idx);

	//display
	m_CurLine1.SetWindowText(sLine1); 
	m_CurAltLine1.SetWindowText(sLine1a);
	m_CurLine2.SetWindowText(sLine2);
	m_CurAltLine2.SetWindowText(sLine2a);
	m_CurLine3.SetWindowText(sLine3);
	m_CurAltLine3.SetWindowText(sLine3a);
}


void CTEDDefaultDlg::HideCurrentStatus()
{
	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");
	m_CurLine3.SetWindowText("");
	m_CurAltLine1.SetWindowText("");
	m_CurAltLine2.SetWindowText("");
	m_CurAltLine3.SetWindowText("");

	UpdateData(FALSE);	
}


void CTEDDefaultDlg::SetInputAreaEnable(BOOL bKey)
{
	m_StaticProposedFrm.EnableWindow(bKey);
	m_StaticFrm1.EnableWindow(bKey);
	m_StaticFrm2.EnableWindow(bKey);
	m_StaticLine1.EnableWindow(bKey);
	m_StaticLine1a.EnableWindow(bKey);
	m_StaticLine2.EnableWindow(bKey);
	m_StaticLine2a.EnableWindow(bKey);
	m_StaticLine3.EnableWindow(bKey);
	m_StaticLine3a.EnableWindow(bKey);
	m_Edit1.EnableWindow(bKey);	
	m_Edit1A.EnableWindow(bKey);
	m_Edit2.EnableWindow(bKey);	
	m_Edit2A.EnableWindow(bKey);
	m_Edit3.EnableWindow(bKey);	
	m_Edit3A.EnableWindow(bKey);
	m_TedConfirm.EnableWindow(bKey);
	m_TedCancel.EnableWindow(bKey);
	m_TedClear.EnableWindow(bKey);

	m_TedModify.EnableWindow(bKey);  
}


void CTEDDefaultDlg::OnTedClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit1A.SetWindowText("");
	m_Edit2.SetWindowText("");	
	m_Edit2A.SetWindowText("");
	m_Edit3.SetWindowText("");	
	m_Edit3A.SetWindowText("");
}


void CTEDDefaultDlg::OnTedModify() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", "");
		
	SetInputAreaEnable(TRUE);
	CopyDataToInputArea();
}


BOOL CTEDDefaultDlg::CollectNewInput()
{
	CString sTmp;
	sNewMsg = "";
	//int i;

	/*
	//line1
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimLeft();
	sTmp.TrimRight();
	if (sTmp.GetLength() <= 0) return FALSE;
    sNewMsg += sTmp + "/";
	//line1a
	m_Edit1A.GetWindowText(sTmp);
	sNewMsg += sTmp + ",";
	//line2
	m_Edit2.GetWindowText(sTmp);
	sNewMsg += sTmp + "/";
	//line2a
	m_Edit2A.GetWindowText(sTmp);
	sNewMsg += sTmp + ",";
	//line3
	m_Edit3.GetWindowText(sTmp);
	sNewMsg += sTmp + "/";
	//line3a
	m_Edit3A.GetWindowText(sTmp);
	sNewMsg += sTmp;
	*/

	/*
	//line1
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    sNewMsg += sTmp;
	//line1a
	m_Edit1A.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit1A.SetFocus(); 
		return FALSE;
	}
	if (sTmp.GetLength() > 0) sNewMsg = sNewMsg + "/" + sTmp;
	sNewMsg += ",";
	//line2
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
	sNewMsg += sTmp;
	//line2a
	m_Edit2A.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit2A.SetFocus(); 
		return FALSE;
	}
	if (sTmp.GetLength() > 0) sNewMsg = sNewMsg + "/" + sTmp;
	sNewMsg += ",";
	//line3
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
	sNewMsg += sTmp;
	//line3a
	m_Edit3A.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit3A.SetFocus(); 
		return FALSE;
	}
	if (sTmp.GetLength() > 0) sNewMsg = sNewMsg + "/" + sTmp;
	*/

	CString sTmp1 = "", sTmp2 = "", sTmp3 = "", sTmp4 = "", sTmp5 = "", sTmp6 = "";
	CString sSlash = "";
	//line1
	m_Edit1.GetWindowText(sTmp1);
	sTmp1.TrimRight();
	if (sTmp1.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
	//line1a
	m_Edit1A.GetWindowText(sTmp2);
	sTmp2.TrimRight();
	if (sTmp2.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit1A.SetFocus(); 
		return FALSE;
	}
	//line2
	m_Edit2.GetWindowText(sTmp3);
	sTmp3.TrimRight();
	if (sTmp3.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
	//line2a
	m_Edit2A.GetWindowText(sTmp4);
	sTmp4.TrimRight();
	if (sTmp4.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit2A.SetFocus(); 
		return FALSE;
	}
	//line3
	m_Edit3.GetWindowText(sTmp5);
	sTmp5.TrimRight();
	if (sTmp5.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
	//line3a
	m_Edit3A.GetWindowText(sTmp6);
	sTmp6.TrimRight();
	if (sTmp6.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit3A.SetFocus(); 
		return FALSE;
	}
	
	if ((sTmp2.GetLength() > 0) || 
		(sTmp4.GetLength() > 0) ||
		(sTmp6.GetLength() > 0)) sSlash = "/";

    sNewMsg += sTmp1 + sSlash + sTmp2 + "," + 
			   sTmp3 + sSlash + sTmp4 + "," + 
			   sTmp5 + sSlash + sTmp6;

	return TRUE;
}


void CTEDDefaultDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TED);
	str = "The maximal message length is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "VMS Default Message Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}


void CTEDDefaultDlg::CopyDataToInputArea()
{
	CString str;
		
	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurLine2.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurLine3.GetWindowText(str);
	m_Edit3.SetWindowText(str);
	m_CurAltLine1.GetWindowText(str);
	m_Edit1A.SetWindowText(str);
	m_CurAltLine2.GetWindowText(str);
	m_Edit2A.SetWindowText(str);
	m_CurAltLine3.GetWindowText(str);
	m_Edit3A.SetWindowText(str);
}


void CTEDDefaultDlg::OnTedConfirm() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	
	if (CollectNewInput() == TRUE) {
		pParentWnd->DoAction("Edit", sNewMsg); 
		OnTedCancel();
	}		
}


void CTEDDefaultDlg::OnTedCancel() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	OnTedClear();
	m_TedModify.EnableWindow(TRUE);
	SetInputAreaEnable(FALSE);			
}


