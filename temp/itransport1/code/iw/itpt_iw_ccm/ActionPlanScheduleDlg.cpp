// ActionPlanScheduleDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "ActionPlanScheduleDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CActionPlanScheduleDlg dialog


CActionPlanScheduleDlg::CActionPlanScheduleDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CActionPlanScheduleDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CActionPlanScheduleDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CActionPlanScheduleDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CActionPlanScheduleDlg)
	DDX_Control(pDX, IDC_PLAN_SCHEDULE, m_PlanSchedule);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CActionPlanScheduleDlg, CDialog)
	//{{AFX_MSG_MAP(CActionPlanScheduleDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CActionPlanScheduleDlg message handlers

BOOL CActionPlanScheduleDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CActionPlanScheduleDlg::m_InitList()
{
	CReportCtrl *pSchList = &m_PlanSchedule;
	pSchList->SetGridLines(TRUE);
	pSchList->SetHeadings(_T("Schedule ID,100; Start Time,150; Frequency,100; Frequency Type,150"));
}
