// TSDDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TSDDefaultDlg.h"


#include "VmsDefaultDlg.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTSDDefaultDlg dialog


CTSDDefaultDlg::CTSDDefaultDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTSDDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTSDDefaultDlg)
	//}}AFX_DATA_INIT
}


void CTSDDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTSDDefaultDlg)
	DDX_Control(pDX, IDC_CHK_TSD_FLASHING, m_chk_tsd_flashing);
	DDX_Control(pDX, IDC_CUR_TSD_FLASHING, m_cur_tsd_flashing);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_STATIC_ICON, m_StaticIcon);
	DDX_Control(pDX, IDC_STATIC_PROPOSED_FRM, m_StaticProposedFrm);
	DDX_Control(pDX, IDC_TSD_CLEAR, m_TsdClear);
	DDX_Control(pDX, IDC_TSD_CANCEL, m_TsdCancel);
	DDX_Control(pDX, IDC_TSD_CONFIRM, m_TsdConfirm);
	DDX_Control(pDX, IDC_LIST_PICLIB_TSD, m_ListPiclibTsd);
	DDX_Control(pDX, IDC_TSD_MODIFY, m_TsdModify);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTSDDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CTSDDefaultDlg)
	ON_BN_CLICKED(IDC_TSD_CLEAR, OnTsdClear)
	ON_BN_CLICKED(IDC_TSD_MODIFY, OnTsdModify)
	ON_BN_CLICKED(IDC_TSD_CONFIRM, OnTsdConfirm)
	ON_BN_CLICKED(IDC_TSD_CANCEL, OnTsdCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTSDDefaultDlg message handlers


BOOL CTSDDefaultDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();

	aPictogramData.Copy(pParentWnd->aPictogramData);

	m_ListPiclibTsd.SetImageList(&pParentWnd->m_ImageList, LVSIL_SMALL);
	m_ListPiclibTsd.SetGridLines(TRUE);
	m_ListPiclibTsd.SetHeadings(_T("Icon & Description, 230"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclibTsd.GetItemCount() > 0) {
		m_ListPiclibTsd.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
	}

	//disable OP
	m_TsdModify.EnableWindow(FALSE);
	//disable input area
	SetInputAreaEnable(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CTSDDefaultDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("EquipSingleSelection") == 0)
	{
		ShowCurrentStatus(sCommand);
		m_TsdModify.EnableWindow(TRUE);
		return;
	}

	if(sType.Compare("EquipMultiSelections") == 0)
	{
		HideCurrentStatus();
		m_TsdModify.EnableWindow(TRUE);
		return;	
	}

	if(sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus();
		m_TsdModify.EnableWindow(FALSE);
		return;	
	}
}


void CTSDDefaultDlg::ShowCurrentStatus(CString sMsg) 
{	
	CString sNoYes = "???";
	CString sIconCode = "0";
	CString sFlashMode = "0";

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

	//display
	iIconCode = atoi(sIconCode);
	if ((iIconCode >= 0) && (iIconCode < PICTOGRAM_MAX_ITEM_EMAS)) {
		m_CurIcon.SetWindowText(GetPctgmName(iIconCode)); 
		rCurGraphicCode = iIconCode;
	}
	if (sFlashMode == "0") sNoYes = "No";
	if (sFlashMode == "1") sNoYes = "Yes";
	m_cur_tsd_flashing.SetWindowText(sNoYes);
}


void CTSDDefaultDlg::HideCurrentStatus()
{	
	m_CurIcon.SetWindowText("");
	m_cur_tsd_flashing.SetWindowText("");

	UpdateData(FALSE);	
}


void CTSDDefaultDlg::SetInputAreaEnable(BOOL bKey)
{
	m_StaticProposedFrm.EnableWindow(bKey);
	m_StaticIcon.EnableWindow(bKey);
	m_ListPiclibTsd.EnableWindow(bKey);
	m_chk_tsd_flashing.EnableWindow(bKey);
	m_TsdConfirm.EnableWindow(bKey);
	m_TsdCancel.EnableWindow(bKey);
	m_TsdClear.EnableWindow(bKey);
	m_TsdModify.EnableWindow(bKey);  
}


void  CTSDDefaultDlg::DrawImgList()
{
	int iImageNumber = aPictogramData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclibTsd.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclibTsd.GetItemCount() != 0)
		m_ListPiclibTsd.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		m_ListPiclibTsd.InsertItem(i, aPictogramData[i].sDescription, i);
	}

	//show the new thumbnails
	m_ListPiclibTsd.SetRedraw(TRUE); 
}


void CTSDDefaultDlg::OnTsdClear() 
{
	m_ListPiclibTsd.EnsureVisible(0, TRUE);
	m_ListPiclibTsd.SetSelectionMark(0);
	m_ListPiclibTsd.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 

	m_chk_tsd_flashing.SetCheck(0);		
}


void CTSDDefaultDlg::OnTsdModify() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", "");
		
	SetInputAreaEnable(TRUE);
	CopyDataToInputArea();	
}


BOOL CTSDDefaultDlg::CollectNewInput() 
{
	CString sTmp;
	sNewMsg = "";
	int i;

	//graphic code
	i = aPictogramData[m_ListPiclibTsd.GetSelectionMark()].rID;
	sTmp.Format("%d", i);
	sNewMsg += sTmp + ",";
	//flashing mode
	i = (unsigned short)m_chk_tsd_flashing.GetCheck();
	sTmp.Format("%d", i);
	sNewMsg += sTmp;

	return TRUE;
}


CString CTSDDefaultDlg::GetPctgmName(unsigned short rCode)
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


void CTSDDefaultDlg::CopyDataToInputArea()
{
	CString str;
	
	m_cur_tsd_flashing.GetWindowText(str);
	m_chk_tsd_flashing.SetCheck(0);
	if (str == "Yes") m_chk_tsd_flashing.SetCheck(1);

	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aPictogramData[i].rID == rCurGraphicCode) {
			if (m_ListPiclibTsd.GetItemCount() > 0) {
				m_ListPiclibTsd.EnsureVisible(i, TRUE);
				m_ListPiclibTsd.SetSelectionMark(i);
				m_ListPiclibTsd.SetItemState(i, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
			}
			break;
		}
	}
}


void CTSDDefaultDlg::OnTsdConfirm() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	
	if (CollectNewInput() == TRUE) {
		pParentWnd->DoAction("Edit", sNewMsg); 
		OnTsdCancel();
	}		
}


void CTSDDefaultDlg::OnTsdCancel() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	OnTsdClear();
	m_TsdModify.EnableWindow(TRUE);
	SetInputAreaEnable(FALSE);		
}

