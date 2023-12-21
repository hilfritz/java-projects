// GlideCurrentStatusDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideCurrentStatusDlg.h"
#include "GlideHandling.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideCurrentStatusDlg dialog


CGlideCurrentStatusDlg::CGlideCurrentStatusDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CGlideCurrentStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideCurrentStatusDlg)
	m_sConMode = _T("");
	m_sCycleLen = _T("");
	m_sLinkPlan = _T("");
	m_sOffsetPlan = _T("");
	m_sOPLock = _T("");
	m_sSPLock = _T("");
	m_sSplitPlan = _T("");
	m_sSSLock = _T("");
	//}}AFX_DATA_INIT
}


void CGlideCurrentStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideCurrentStatusDlg)
	DDX_Text(pDX, IDC_CON_MODE, m_sConMode);
	DDX_Text(pDX, IDC_CYCLE_LENGTH, m_sCycleLen);
	DDX_Text(pDX, IDC_LINK_PLAN, m_sLinkPlan);
	DDX_Text(pDX, IDC_OFFSET_PLAN, m_sOffsetPlan);
	DDX_Text(pDX, IDC_OP_LOCK, m_sOPLock);
	DDX_Text(pDX, IDC_SP_LOCK, m_sSPLock);
	DDX_Text(pDX, IDC_SPLIT_PLAN, m_sSplitPlan);
	DDX_Text(pDX, IDC_SS_LOCK, m_sSSLock);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideCurrentStatusDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideCurrentStatusDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideCurrentStatusDlg message handlers

BOOL CGlideCurrentStatusDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	ControllerModeMap.RemoveAll();
	InitConModeMap();
	// TODO: Add extra initialization here
	GetCurrentStatus(site_id);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

// corba function to get the site status
void CGlideCurrentStatusDlg::GetCurrentStatus(long site_id)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CGlideHandling *pHandling = pApp->pGlideHandling;
	CCM_SitePlan_Status ccm_site_plan;
	CString sMsg, sDesc;
	if (pHandling == NULL)
		return;

	try
	{
		if (site_id < 0)
			return;
		pHandling->Handle_GlideSitePlanStatus(site_id,ccm_site_plan);

		m_sCycleLen.Format("%d",ccm_site_plan.CYCLE_TIME);
		m_sSplitPlan.Format("%d", ccm_site_plan.SPLIT_PLAN_NO);
		m_sOffsetPlan.Format("%d", ccm_site_plan.OFFSET_PLAN_NO);
		m_sLinkPlan.Format("%d", ccm_site_plan.LINK_PLAN_NO);
		ControllerModeMap.Lookup(ccm_site_plan.CTL_MODE,sDesc);
		m_sConMode.Format("%s",sDesc );

		if (ccm_site_plan.SS_LOCKS == 0)
			m_sSSLock = _T("No");
		else 
			m_sSSLock = _T("Yes");

		if (ccm_site_plan.SP_LOCKED == 0)
			m_sSPLock = _T("No");
		else
			m_sSPLock = _T("Yes");

		if (ccm_site_plan.OP_LOCKED == 0)
			m_sOPLock = _T("No");
		else
			m_sOPLock = _T("Yes");

		UpdateData(FALSE);


	}
	
	catch(...)
	{
		CIWErrorLog LOG;
		sMsg.Format("site id: %d", site_id);
		LOG.InsertExceptionError(_T("CGlideCurrentStatusDlg::GetCurrentStatus"),sMsg);
	}
}

void CGlideCurrentStatusDlg::SetSiteID(long id)
{
	site_id = id;
}

void CGlideCurrentStatusDlg::InitConModeMap()
{
	ControllerModeMap.SetAt(0,_T("Isolated"));
	ControllerModeMap.SetAt(1,_T("Flexilink"));
	ControllerModeMap.SetAt(2, _T("Masterlink"));
	ControllerModeMap.SetAt(3, _T("Hurry call"));
	ControllerModeMap.SetAt(5, _T("Police off"));
	ControllerModeMap.SetAt(6, _T("Police manual"));
	ControllerModeMap.SetAt(7, _T("Police red"));
	ControllerModeMap.SetAt(8, _T("Maintenance"));
}

BOOL CGlideCurrentStatusDlg::DestroyWindow() 
{
	// TODO: Add your specialized code here and/or call the base class
	ControllerModeMap.RemoveAll();
	return CDialog::DestroyWindow();
}
