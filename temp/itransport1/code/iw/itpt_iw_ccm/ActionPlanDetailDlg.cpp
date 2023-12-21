// ActionPlanDetailDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "ActionPlanDetailDlg.h"
#include "ActionPlanView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

enum LIST_POSITION
{
	SN_LOC =0,
	SYS_LOC,
	CONTROL_TYPE_LOC,
	EQUIP_SITE_LOC,
	CMD_LOC
};

/////////////////////////////////////////////////////////////////////////////
// CActionPlanDetailDlg dialog

CActionPlanDetailDlg::CActionPlanDetailDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CActionPlanDetailDlg::IDD, pParent), m_pParent(NULL), bShowButton(false)
{
	//{{AFX_DATA_INIT(CActionPlanDetailDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	bOrderChanged = false;
}

void CActionPlanDetailDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CActionPlanDetailDlg)
	DDX_Control(pDX, IDC_UP, m_cUp);
	DDX_Control(pDX, IDC_DOWN, m_cDown);
	DDX_Control(pDX, IDC_PLAN_DETAIL, m_DetailList);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CActionPlanDetailDlg, CDialog)
	//{{AFX_MSG_MAP(CActionPlanDetailDlg)
	ON_BN_CLICKED(IDC_UP, OnUp)
	ON_BN_CLICKED(IDC_DOWN, OnDown)
	ON_NOTIFY(NM_DBLCLK, IDC_PLAN_DETAIL, OnDblClickDetailList)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CActionPlanDetailDlg message handlers

BOOL CActionPlanDetailDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	// if configure pp, show the buttons
	// if implement pp, do not show the buttons

	m_cDown.ShowWindow(SW_HIDE);
	m_cUp.ShowWindow(SW_HIDE);

	if (bShowButton == true)
	{
//		m_cDown.ShowWindow(SW_SHOW);
//		m_cUp.ShowWindow(SW_SHOW);
		if (!m_cUp.LoadBitmaps(IDB_BT_UP_DOWN, IDB_BT_UP,IDB_BT_UP_FOCUS)
			||!m_cDown.LoadBitmaps(IDB_BT_DOWN_UP,IDB_BT_DOWN,IDB_BT_DOWN_FOCUS) )
		{
			TRACE0("Failed to load bitmaps for buttons\n");
			AfxThrowResourceException();
		}
	}

	else
	{
		m_cDown.ShowWindow(SW_HIDE);
		m_cUp.ShowWindow(SW_HIDE);
	}
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CActionPlanDetailDlg::m_InitConfigureList()
{
	CReportUnSort *pList = &m_DetailList;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("S/N,50; System,80; Control Type,120; Equipment/Site ID,120; Command Parameter,250"));
}

void CActionPlanDetailDlg::m_InitImplementList()
{
	CReportUnSort *pList = &m_DetailList;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("S/N,50; System,80; Control Type,120; Equipment/Site ID,100; Command Parameter,200; Status,80"));
}

void CActionPlanDetailDlg::OnUp()
{
	CReportUnSort *pList = &m_DetailList;
	int nSel(-1);
	CString sID, sID1;

	nSel = pList->GetFirstSelectedItem(-1);
	if (nSel <0)
		return;

	if ((nSel-1) <0) // already the first item
		return;

	pList->SwapItems(nSel,nSel-1);

	sID = pList->GetItemText(nSel, SN_LOC);
	sID1 = pList->GetItemText(nSel-1, SN_LOC);

	pList->SetItemText(nSel, SN_LOC, sID1);
	pList->SetItemText(nSel-1, SN_LOC, sID);

	bOrderChanged = true;
}

void CActionPlanDetailDlg::OnDown()
{
	CReportUnSort *pList = &m_DetailList;
	int nSel(-1);
	CString sID, sID1;

	nSel = pList->GetFirstSelectedItem(-1);
	if (nSel <0)
		return;

	if (nSel+1 == pList->GetItemCount()) // already the last item;
		return;

	pList->SwapItems(nSel,nSel+1);

	sID = pList->GetItemText(nSel, SN_LOC);
	sID1 = pList->GetItemText(nSel+1, SN_LOC);

	pList->SetItemText(nSel, SN_LOC, sID1);
	pList->SetItemText(nSel+1, SN_LOC, sID);

	bOrderChanged = true;
}

void CActionPlanDetailDlg::IsConfiguration(bool bConfig)
{
	bShowButton = bConfig;
}

bool CActionPlanDetailDlg::IsOrderChanged()
{
	return bOrderChanged;
}

void CActionPlanDetailDlg::EnableOrderButton(BOOL bStatus)
{
	if (bStatus == TRUE)
	{
		m_cDown.ShowWindow(SW_SHOW);
		m_cUp.ShowWindow(SW_SHOW);
	}

	else
	{
		m_cDown.ShowWindow(SW_HIDE);
		m_cUp.ShowWindow(SW_HIDE);
	}
}

void CActionPlanDetailDlg::OnDblClickDetailList(NMHDR* pNMHDR, LRESULT* pResult)
{
	if (m_pParent != NULL)
		m_pParent->OnDblClickDetailList();
}
