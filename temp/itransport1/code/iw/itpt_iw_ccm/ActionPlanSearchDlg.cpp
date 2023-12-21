// ActionPlanSearchDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ActionPlanSearchDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CActionPlanSearchDlg dialog

CActionPlanSearchDlg::CActionPlanSearchDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CActionPlanSearchDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CActionPlanSearchDlg)
	//}}AFX_DATA_INIT
}

void CActionPlanSearchDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CActionPlanSearchDlg)
	DDX_Control(pDX, IDC_PP_SEARCHPLAN_PPZONE, m_PP_Zone);
	DDX_Control(pDX, IDC_PP_SEARCHPLAN_PPTYPE, m_PP_Type);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CActionPlanSearchDlg, CDialog)
	//{{AFX_MSG_MAP(CActionPlanSearchDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CActionPlanSearchDlg message handlers

BOOL CActionPlanSearchDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();	//*YL*

	InitPPType();
	InitPPZone();

	m_iPPType		= 0;
	m_iFireMode		= 0;
	m_iActivation	= 0;
	m_iPPZone		= 0; /* ver 6.36*/

	CheckRadioButton(IDC_PP_SEARCHPLAN_FM_YES, IDC_PP_SEARCHPLAN_FM_ALL, IDC_PP_SEARCHPLAN_FM_YES);
	CheckRadioButton(IDC_PP_SEARCHPLAN_ACT, IDC_PP_SEARCHPLAN_ACT_ALL, IDC_PP_SEARCHPLAN_ACT);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CActionPlanSearchDlg::OnOK()
{
	UpdateData(TRUE);

	m_iPPType = m_PP_Type.GetCurSel();

	m_iPPZone = m_PP_Zone.GetCurSel();
	if (m_iPPZone == -1) {
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("Please select a valid option for PP Zone!");
		ErrMsgDlg.DoModal();
		return;
	}
// 	if(m_iPPZone == 0) // all zones
// 		m_iPPZone = -1;
// 	if(m_iPPZone == 10) //CTE
// 		m_iPPZone = TUNNEL_ZONE;

	if(m_iPPZone == 0)
		m_iPPZone = -1;
	else if(m_iPPZone == 7)
		m_iPPZone = FCT_ZONE;
	else if(m_iPPZone == 8)
		m_iPPZone = WVT_ZONE;
	else if(m_iPPZone == 9)
		m_iPPZone = SGT_ZONE;
	else if(m_iPPZone == 10)
		m_iPPZone = TUNNEL_ZONE;
	else if(m_iPPZone == 11)
		m_iPPZone = EAC_50;
	else if(m_iPPZone == 12)
		m_iPPZone = EAC_51;
	else if(m_iPPZone == 13)
		m_iPPZone = EAC_52;
	else if(m_iPPZone == 14)
		m_iPPZone = EAC_53;
	else if(m_iPPZone == 15)
		m_iPPZone = EAC_54;
	else if(m_iPPZone == 16)
		m_iPPZone = EAC_55;
	else if(m_iPPZone == 17)
		m_iPPZone = EAC_56;
	else if(m_iPPZone == 18)
		m_iPPZone = EAC_57;
	else if(m_iPPZone == 19)
		m_iPPZone = EAC_58;
	else if(m_iPPZone == 20)
		m_iPPZone = EAC_59;

	if (m_iPPType == -1) {
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("Please select a valid option for PP Type!");
		ErrMsgDlg.DoModal();
		return;
	}

	if (IsDlgButtonChecked(IDC_PP_SEARCHPLAN_FM_YES) == 1)
		m_iFireMode = 1;
	else if (IsDlgButtonChecked(IDC_PP_SEARCHPLAN_FM_NO) == 1)
		m_iFireMode = 0;
	else if (IsDlgButtonChecked(IDC_PP_SEARCHPLAN_FM_ALL) == 1)
		m_iFireMode = 2;

	if (IsDlgButtonChecked(IDC_PP_SEARCHPLAN_ACT) == 1)
		m_iActivation = 0;
	else if (IsDlgButtonChecked(IDC_PP_SEARCHPLAN_DEACT) == 1)
		m_iActivation = 1;
	else if (IsDlgButtonChecked(IDC_PP_SEARCHPLAN_ACT_ALL) == 1)
		m_iActivation = 2;

	CDialog::OnOK();
}

void CActionPlanSearchDlg::InitPPType()
{
	m_PP_Type.ResetContent();
	m_PP_Type.AddString("EMAS");
	m_PP_Type.AddString("GLIDE");
	m_PP_Type.AddString("Short Tunnels");//WangDa added for WVT version//Zhenbiao modified for SGT version
	m_PP_Type.AddString("MIXED");
	m_PP_Type.AddString("EA/PGS");
	m_PP_Type.SetCurSel(0);
}

void CActionPlanSearchDlg::InitPPZone()
{
	m_PP_Zone.ResetContent();
	m_PP_Zone.AddString("All Zones");
	m_PP_Zone.AddString("Zone 1");
	m_PP_Zone.AddString("Zone 2");
	m_PP_Zone.AddString("Zone 3");
	m_PP_Zone.AddString("Zone 4");
	m_PP_Zone.AddString("Zone 5");
	m_PP_Zone.AddString("Zone 6");
	m_PP_Zone.AddString("FCT");
	m_PP_Zone.AddString("WVT");      //WangDa added for WVT version
	m_PP_Zone.AddString("SGT");      //Zhenbiao added for SGT version
	m_PP_Zone.AddString("CTE Tunnel");
	m_PP_Zone.AddString("EAC 50");
	m_PP_Zone.AddString("EAC 51");
	m_PP_Zone.AddString("EAC 52");
	m_PP_Zone.AddString("EAC 53");
	m_PP_Zone.AddString("EAC 54");
	m_PP_Zone.AddString("EAC 55");
	m_PP_Zone.AddString("EAC 56");
	m_PP_Zone.AddString("EAC 57");
	m_PP_Zone.AddString("EAC 58");
	m_PP_Zone.AddString("EAC 59");
	m_PP_Zone.SetCurSel(0);
}

void CActionPlanSearchDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

void CActionPlanSearchDlg::OnCancel()
{
	// TODO: Add extra cleanup here

	CDialog::OnCancel();
}
