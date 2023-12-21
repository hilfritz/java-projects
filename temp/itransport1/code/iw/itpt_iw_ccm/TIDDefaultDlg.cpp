// TIDDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TIDDefaultDlg.h"


#include "VmsDefaultDlg.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTIDDefaultDlg dialog


CTIDDefaultDlg::CTIDDefaultDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTIDDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIDDefaultDlg)
	//}}AFX_DATA_INIT

	sFlashingDesc[0] = "Text and Pic no flashing";
	sFlashingDesc[1] = "Text flashing";
	sFlashingDesc[2] = "Pic flashing";
	sFlashingDesc[3] = "Both flashing";
}


void CTIDDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTIDDefaultDlg)
	DDX_Control(pDX, IDC_FLASHING_LABEL, m_FlashingLabel);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_LINE2, m_StaticLine2);
	DDX_Control(pDX, IDC_STATIC_LINE2A, m_StaticLine2a);
	DDX_Control(pDX, IDC_STATIC_PROPOSED_FRM, m_StaticProposedFrm);
	DDX_Control(pDX, IDC_STATIC_ICON, m_StaticIcon);
	DDX_Control(pDX, IDC_TID_CONFIRM, m_TidConfirm);
	DDX_Control(pDX, IDC_TID_CLEAR, m_TidClear);
	DDX_Control(pDX, IDC_TID_CANCEL, m_TidCancel);
	DDX_Control(pDX, IDC_TID_MODIFY, m_TidModify);
	DDX_Control(pDX, IDC_CHK_TID_FLASHING, m_chk_tid_flashing);
	DDX_Control(pDX, IDC_LIST_PICLIB_TID, m_ListPiclibTid);
	DDX_Control(pDX, IDC_EDIT4, m_Edit4);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_CUR_TID_FLASHING, m_cur_tid_flashing);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTIDDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CTIDDefaultDlg)
	ON_BN_CLICKED(IDC_TID_MODIFY, OnTidModify)
	ON_BN_CLICKED(IDC_TID_CLEAR, OnTidClear)
	ON_BN_CLICKED(IDC_TID_CANCEL, OnTidCancel)
	ON_BN_CLICKED(IDC_TID_CONFIRM, OnTidConfirm)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTIDDefaultDlg message handlers


BOOL CTIDDefaultDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();

	aPictogramData.Copy(pParentWnd->aPictogramData);

	m_ListPiclibTid.SetImageList(&pParentWnd->m_ImageList, LVSIL_SMALL);
	m_ListPiclibTid.SetGridLines(TRUE);
	m_ListPiclibTid.SetHeadings(_T("Icon & Description, 230"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclibTid.GetItemCount() > 0) {
		m_ListPiclibTid.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
	}

	//disable OP
	m_TidModify.EnableWindow(FALSE);
	//disable input area
	SetInputAreaEnable(FALSE);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CTIDDefaultDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("EquipSingleSelection") == 0)
	{
		ShowCurrentStatus(sCommand);
		m_TidModify.EnableWindow(TRUE);
		return;
	}

	if(sType.Compare("EquipMultiSelections") == 0)
	{
		HideCurrentStatus();
		m_TidModify.EnableWindow(TRUE);
		return;	
	}

	if(sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus();
		m_TidModify.EnableWindow(FALSE);
		return;	
	}
}

void CTIDDefaultDlg::ShowCurrentStatus(CString sMsg) 
{	
	CString sNoYes = "???";
	CString sIconCode = "0";
	CString sFlashMode = "0";
	CString sLine1 = "";
	CString sLine1a = "";
	CString sLine2 = "";
	CString sLine2a = "";
	int idx;
	int iIconCode;

	//get graphic code
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sIconCode = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get flashing mode
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sFlashMode = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get 2 lines
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1 = sMsg.Left(idx);
	sLine2 = sMsg.Right(sMsg.GetLength() - idx - 1);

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

	//display
	iIconCode = atoi(sIconCode);
	if ((iIconCode >= 0) && (iIconCode < PICTOGRAM_MAX_ITEM_EMAS)) {
		m_CurIcon.SetWindowText(GetPctgmName(iIconCode)); 
		rCurGraphicCode = iIconCode;
	}
	
	if ((atoi(sFlashMode) >= 0) && (atoi(sFlashMode) < 4)) {
		// ok
	}
	else {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Default Message Configuration";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
		sFlashMode = "0";
	}

	m_cur_tid_flashing.SetWindowText(sFlashingDesc[atoi(sFlashMode)]);

//	m_cur_tid_flashing.SetWindowText(sNoYes);
	m_CurLine1.SetWindowText(sLine1); 
	m_CurAltLine1.SetWindowText(sLine1a);
	m_CurLine2.SetWindowText(sLine2);
	m_CurAltLine2.SetWindowText(sLine2a);
}


void CTIDDefaultDlg::HideCurrentStatus()
{	
	m_CurIcon.SetWindowText("");
	m_cur_tid_flashing.SetWindowText("");

	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");
	m_CurAltLine1.SetWindowText("");
	m_CurAltLine2.SetWindowText("");

	UpdateData(FALSE);	
}


void CTIDDefaultDlg::SetInputAreaEnable(BOOL bKey)
{
	m_StaticProposedFrm.EnableWindow(bKey);
	m_StaticIcon.EnableWindow(bKey);
	m_ListPiclibTid.EnableWindow(bKey);
	m_StaticLine1.EnableWindow(bKey);
	m_StaticLine1a.EnableWindow(bKey);
	m_StaticLine2.EnableWindow(bKey);
	m_StaticLine2a.EnableWindow(bKey);
	m_Edit1.EnableWindow(bKey);	
	m_Edit2.EnableWindow(bKey);
	m_Edit3.EnableWindow(bKey);
	m_Edit4.EnableWindow(bKey);
	m_chk_tid_flashing.EnableWindow(bKey);

	m_FlashingLabel.EnableWindow(bKey);		//*YL*
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->EnableWindow(bKey);
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->SetCurSel(0);		//*YL*
	
	m_TidConfirm.EnableWindow(bKey);
	m_TidCancel.EnableWindow(bKey);
	m_TidClear.EnableWindow(bKey);

	m_TidModify.EnableWindow(bKey);  
}


void  CTIDDefaultDlg::DrawImgList()
{
	int iImageNumber = aPictogramData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclibTid.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclibTid.GetItemCount() != 0)
		m_ListPiclibTid.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		m_ListPiclibTid.InsertItem(i, aPictogramData[i].sDescription, i);
	}

	//show the new thumbnails
	m_ListPiclibTid.SetRedraw(TRUE); 
}


void CTIDDefaultDlg::OnTidClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
	m_Edit4.SetWindowText("");
	m_chk_tid_flashing.SetCheck(0);
}


void CTIDDefaultDlg::OnTidModify() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", "");
		
	SetInputAreaEnable(TRUE);
	CopyDataToInputArea();
}


BOOL CTIDDefaultDlg::CollectNewInput() 
{
	CString sTmp;
	sNewMsg = "";
	int i;

	/*
	//graphic code
	i = aPictogramData[m_ListPiclibTid.GetSelectionMark()].rID;
	sTmp.Format("%d", i);
	sNewMsg += sTmp + ",";
	//flashing mode
	i = (unsigned short)m_chk_tid_flashing.GetCheck();
	sTmp.Format("%d", i);
	sNewMsg += sTmp + ",";
	//line1
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimLeft();
	sTmp.TrimRight();
	if (sTmp.GetLength() <= 0) return FALSE;
    sNewMsg += sTmp + "/";
	//line1a
	m_Edit3.GetWindowText(sTmp);
	sNewMsg += sTmp + ",";
	//line2
	m_Edit2.GetWindowText(sTmp);
	sNewMsg += sTmp + "/";
	//line2a
	m_Edit4.GetWindowText(sTmp);
	sNewMsg += sTmp;
	*/

	//graphic code
	i = aPictogramData[m_ListPiclibTid.GetSelectionMark()].rID;
	sTmp.Format("%d", i);
	sNewMsg += sTmp + ",";
	//flashing mode
	//	i = (unsigned short)m_chk_tid_flashing.GetCheck();
	i = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->GetCurSel();
	sTmp.Format("%d", i);
	sNewMsg += sTmp + ",";
	
	/*
	//line1
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    sNewMsg += sTmp;
	//line1a
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
	if (sTmp.GetLength() > 0) sNewMsg = sNewMsg + "/" + sTmp;
	sNewMsg += ",";
	//line2
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
	sNewMsg += sTmp;
	//line2a
	m_Edit4.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit4.SetFocus(); 
		return FALSE;
	}
	if (sTmp.GetLength() > 0) sNewMsg = sNewMsg + "/" + sTmp;
	*/

	CString sTmp1 = "", sTmp2 = "", sTmp3 = "", sTmp4 = "";
	CString sSlash = "";
	//line1
	m_Edit1.GetWindowText(sTmp1);
	sTmp1.TrimRight();
	if (sTmp1.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
	//line1a
	m_Edit3.GetWindowText(sTmp2);
	sTmp2.TrimRight();
	if (sTmp2.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
	//line2
	m_Edit2.GetWindowText(sTmp3);
	sTmp3.TrimRight();
	if (sTmp3.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
	//line2a
	m_Edit4.GetWindowText(sTmp4);
	sTmp4.TrimRight();
	if (sTmp4.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit4.SetFocus(); 
		return FALSE;
	}

	if ((sTmp2.GetLength() > 0) || (sTmp4.GetLength() > 0)) sSlash = "/";
    sNewMsg += sTmp1 + sSlash + sTmp2 + "," + sTmp3 + sSlash + sTmp4;

	return TRUE;
}


void CTIDDefaultDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TID);
	str = "The maximal message length is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "VMS Default Message Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}


CString CTIDDefaultDlg::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";
	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aPictogramData[i].rID) {
			sResult = aPictogramData[i].sPath; 
			break;
		}
	}
	return sResult;
}


void CTIDDefaultDlg::CopyDataToInputArea()
{
	CString str;
	
	m_cur_tid_flashing.GetWindowText(str);
	m_chk_tid_flashing.SetCheck(0);
//	if (str == "Yes") m_chk_tid_flashing.SetCheck(1);
	((CComboBox *)GetDlgItem(IDC_COMB_FLASHING))->SelectString(0, str);


	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aPictogramData[i].rID == rCurGraphicCode) {
			if (m_ListPiclibTid.GetItemCount() > 0) {
				m_ListPiclibTid.EnsureVisible(i, TRUE);
				m_ListPiclibTid.SetSelectionMark(i);
				m_ListPiclibTid.SetItemState(i, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
			}
			break;
		}
	}
			
	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurLine2.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurAltLine1.GetWindowText(str);
	m_Edit3.SetWindowText(str);
	m_CurAltLine2.GetWindowText(str);
	m_Edit4.SetWindowText(str);
}


void CTIDDefaultDlg::OnTidConfirm() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	
	if (CollectNewInput() == TRUE) {
		pParentWnd->DoAction("Edit", sNewMsg); 
		OnTidCancel();
	}		
}


void CTIDDefaultDlg::OnTidCancel() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	OnTidClear();
	m_TidModify.EnableWindow(TRUE);
	SetInputAreaEnable(FALSE);		
}

