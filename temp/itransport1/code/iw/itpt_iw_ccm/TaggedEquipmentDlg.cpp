// TaggedEquipmentDlg.cpp : implementation file
// ------------------------------------------------------------------------- //
// File: TaggedEquipmentDlg.cpp 
//
// Objective: Visual C++ CTaggedEquipmentDlg class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : 
//            Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "TaggedEquipmentDlg.h"
#include "ITSEquipCtrl.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTaggedEquipmentDlg dialog


CTaggedEquipmentDlg::CTaggedEquipmentDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTaggedEquipmentDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTaggedEquipmentDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CTaggedEquipmentDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTaggedEquipmentDlg)
	DDX_Control(pDX, IDC_LIST_TAGGED, m_ListTagged);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTaggedEquipmentDlg, CDialog)
	//{{AFX_MSG_MAP(CTaggedEquipmentDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTaggedEquipmentDlg message handlers

BOOL CTaggedEquipmentDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	
	LoadTaggedEquip();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CTaggedEquipmentDlg::LoadTaggedEquip()
{
	CString sTagModeDesc = "Unknown";

	m_ListTagged.SetHeadings(_T("ID, 100; Name, 100; Tagging Mode, 200; Tagging Comment, 160"));
	m_ListTagged.SetGridLines(TRUE);

	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	// read data from OIE
	aTaggedEqt.RemoveAll();
	if (pIWApp->pITSEquipCtrl->Get_TaggedEqtList(&aTaggedEqt) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
		ErrorDlg.m_sMsg = "Tagged equipment list load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		int i, iSize = aTaggedEqt.GetSize();
		for (i = 0; i < iSize; i++) {
			if (aTaggedEqt[i].rTagging == 1) sTagModeDesc = "1 - The plant is controlled and monitored";
			if (aTaggedEqt[i].rTagging == 2) sTagModeDesc = "2 - The plant is only monitored";
			if (aTaggedEqt[i].rTagging == 3) sTagModeDesc = "3 - The plant is neither controlled nor monitored";
			m_ListTagged.InsertItem(0, aTaggedEqt[i].sEQT_ID, aTaggedEqt[i].sEQT_Name, sTagModeDesc, aTaggedEqt[i].sComment);
		}	
	}
}


void CTaggedEquipmentDlg::OnCancel() 
{	
	CDialog::OnCancel();
}


void CTaggedEquipmentDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}
