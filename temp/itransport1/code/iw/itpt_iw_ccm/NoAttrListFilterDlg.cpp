// NoAttrListFilterDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "NoAttrListFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CNoAttrListFilterDlg dialog


CNoAttrListFilterDlg::CNoAttrListFilterDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CNoAttrListFilterDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CNoAttrListFilterDlg)
	//}}AFX_DATA_INIT
}


void CNoAttrListFilterDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CNoAttrListFilterDlg)
	DDX_Control(pDX, IDC_CHK_WVT, m_chk_wvt);
	DDX_Control(pDX, IDC_CHK_SGT, m_chk_sgt); //Zhenbiao added for SGT version
	DDX_Control(pDX, IDC_CHK_ZONE_8, m_chk_zone_8);
	DDX_Control(pDX, IDC_CHK_ZONE_7, m_chk_zone_7);
	DDX_Control(pDX, IDC_CHK_ZONE_6, m_chk_zone_6);
	DDX_Control(pDX, IDC_CHK_ZONE_ALL, m_chk_zone_all);
	DDX_Control(pDX, IDC_CHK_ZONE_5, m_chk_zone_5);
	DDX_Control(pDX, IDC_CHK_ZONE_4, m_chk_zone_4);
	DDX_Control(pDX, IDC_CHK_ZONE_3, m_chk_zone_3);
	DDX_Control(pDX, IDC_CHK_ZONE_2, m_chk_zone_2);
	DDX_Control(pDX, IDC_CHK_ZONE_1, m_chk_zone_1);
	DDX_Control(pDX, IDC_CHK_CTE, m_chk_cte);
	DDX_Control(pDX, IDC_CHK_SHORT_TUNNEL, m_chk_fct);
	DDX_Control(pDX, IDC_CHK_EQPT_ALL, m_chk_eqpt_all);
	DDX_Control(pDX, IDC_CHK_TID, m_chk_tid);
	DDX_Control(pDX, IDC_CHK_TMD, m_chk_tmd);
	DDX_Control(pDX, IDC_CHK_TED, m_chk_ted);
	DDX_Control(pDX, IDC_CHK_TTD, m_chk_ttd);
	DDX_Control(pDX, IDC_CHK_TSD, m_chk_tsd);
	DDX_Control(pDX, IDC_CHK_LUS, m_chk_lus);
	DDX_Control(pDX, IDC_CHK_TIP, m_chk_tip);
	DDX_Control(pDX, IDC_CHK_TEP, m_chk_tep);
	DDX_Control(pDX, IDC_CHK_TTP, m_chk_ttp);
	DDX_Control(pDX, IDC_CHK_TSP, m_chk_tsp);
	DDX_Control(pDX, IDC_CHK_TIC, m_chk_tic);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CNoAttrListFilterDlg, CDialog)
	//{{AFX_MSG_MAP(CNoAttrListFilterDlg)
		// NOTE: the ClassWizard will add message map macros here
	ON_BN_CLICKED(IDC_CHK_ZONE_ALL, OnCheckZoneAll)
	ON_BN_CLICKED(IDC_CHK_EQPT_ALL, OnCheckEqptAll)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CNoAttrListFilterDlg message handlers




BOOL CNoAttrListFilterDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();		

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	CButton* buttonPtrList[NoOfZone] = {
		&m_chk_cte,
		&m_chk_zone_1,
		&m_chk_zone_2,
		&m_chk_zone_3,
		&m_chk_zone_4,
		&m_chk_zone_5,
		&m_chk_zone_6,
		&m_chk_zone_7,
		&m_chk_zone_8,
		&m_chk_fct,
		&m_chk_wvt,			//WangDa added for WVT version
		&m_chk_sgt			//Zhenbiao added for SGT version
	};
	m_zoneManager.MapZoneButtonList(buttonPtrList, NoOfZone);
	
	InitEqptFilter();
	InitZoneFilter();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CNoAttrListFilterDlg::Check_All_Eqpt()
{
	m_chk_eqpt_all.SetCheck(1);
	m_chk_tid.SetCheck(1);
	m_chk_tmd.SetCheck(1);
	m_chk_ted.SetCheck(1);
	m_chk_ttd.SetCheck(1);
	m_chk_tsd.SetCheck(1);
	m_chk_lus.SetCheck(1);
	m_chk_tip.SetCheck(1);
	m_chk_tep.SetCheck(1);
	m_chk_ttp.SetCheck(1);
	m_chk_tsp.SetCheck(1);
	m_chk_tic.SetCheck(1);

	m_chk_eqpt_all.EnableWindow(TRUE);
	m_chk_tid.EnableWindow(FALSE);
	m_chk_tmd.EnableWindow(FALSE);
	m_chk_ted.EnableWindow(FALSE);
	m_chk_ttd.EnableWindow(FALSE);
	m_chk_tsd.EnableWindow(FALSE);
	m_chk_lus.EnableWindow(FALSE);
	m_chk_wvt.EnableWindow(FALSE);
	m_chk_sgt.EnableWindow(FALSE);
	m_chk_tip.EnableWindow(FALSE);
	m_chk_tep.EnableWindow(FALSE);
	m_chk_ttp.EnableWindow(FALSE);
	m_chk_tsp.EnableWindow(FALSE);
	m_chk_tic.EnableWindow(FALSE);
}

void CNoAttrListFilterDlg::Check_Not_All_Eqpt()
{
	m_chk_eqpt_all.SetCheck(0);
	m_chk_tid.SetCheck(0);
	m_chk_tmd.SetCheck(0);
	m_chk_ted.SetCheck(0);
	m_chk_ttd.SetCheck(0);
	m_chk_tsd.SetCheck(0);
	m_chk_lus.SetCheck(0);
	m_chk_tip.SetCheck(0);
	m_chk_tep.SetCheck(0);
	m_chk_ttp.SetCheck(0);
	m_chk_tsp.SetCheck(0);
	m_chk_tic.SetCheck(0);

	m_chk_eqpt_all.EnableWindow(TRUE);
	m_chk_tid.EnableWindow(TRUE);
	m_chk_tmd.EnableWindow(TRUE);
	m_chk_ted.EnableWindow(TRUE);
	m_chk_ttd.EnableWindow(TRUE);
	m_chk_tsd.EnableWindow(TRUE);
	m_chk_lus.EnableWindow(TRUE);
	m_chk_tip.EnableWindow(TRUE);
	m_chk_tep.EnableWindow(TRUE);
	m_chk_ttp.EnableWindow(TRUE);
	m_chk_tsp.EnableWindow(TRUE);
	m_chk_tic.EnableWindow(TRUE);
}

void CNoAttrListFilterDlg::Check_All_Zone() 
{
	m_chk_zone_all.SetCheck(1);
	m_chk_zone_all.EnableWindow(TRUE);
	for (int i = 0; i < NoOfZone; ++i) {
		if (m_zoneManager.GetZoneButton(i) == NULL) {
			CString out;
			out.Format("chk box %d null", i);
			//AfxMessageBox(out);
		}
		else {
			m_zoneManager.GetZoneButton(i)->SetCheck(1);
			m_zoneManager.GetZoneButton(i)->EnableWindow(FALSE);
		}
	}
}

void CNoAttrListFilterDlg::Check_Not_All_Zone() 
{
	m_chk_zone_all.SetCheck(0);
	m_chk_zone_all.EnableWindow(TRUE);
	for (int i = 0; i < NoOfZone; ++i) {
		if(m_zoneManager.GetZoneButton(i) != NULL) {
			m_zoneManager.GetZoneButton(i)->SetCheck(0);
			m_zoneManager.GetZoneButton(i)->EnableWindow(TRUE);
		}
	}
}

void CNoAttrListFilterDlg::OnCheckEqptAll() 
{
	if (m_chk_eqpt_all.GetCheck() == 0) {
		Check_Not_All_Eqpt();
	}
	else {
		Check_All_Eqpt();
	}		
}

void CNoAttrListFilterDlg::OnCheckZoneAll() 
{
	if (m_chk_zone_all.GetCheck() == 0) {
		Check_Not_All_Zone();
	}
	else {
		Check_All_Zone();
	}	
}

void CNoAttrListFilterDlg::OnOK() 
{
	// Zone 
	if (m_chk_zone_all.GetCheck() ==1)
	{
		for (int i=0; i<NoOfZone; i++)
		{
			bZone[i] = true;
		}
		
		bZoneAll = true;
	}

	else 
	{
		bZoneAll = false;

		for (int i = 0; i < NoOfZone; ++i) {
			if (m_zoneManager.GetZoneButton(i)->GetCheck() == 1)
				bZone[i] = true;
			else
				bZone[i] = false;
		}
	}

	if (m_chk_eqpt_all.GetCheck() == 1)
	{
		bEqptAll = true;

		for (int i=0; i<NoOfEqpt; i++)
		{
			bEqptType[i] = true;
		}
	}

	else
	{
		bEqptAll = false;

		if (m_chk_tid.GetCheck() ==1 )
			bEqptType[0] = true;
		else
			bEqptType[0] = false;

		if (m_chk_tmd.GetCheck() == 1)
			bEqptType[1] = true;
		else
			bEqptType[1] = false;

		if (m_chk_ted.GetCheck() == 1)
			bEqptType[2] = true;
		else
			bEqptType[2] = false;

		if (m_chk_ttd.GetCheck() ==1 )
			bEqptType[3] = true;
		else
			bEqptType[3] = false;

		if (m_chk_tsd.GetCheck() == 1)
			bEqptType[4] = true;
		else
			bEqptType[4] = false;

		if (m_chk_lus.GetCheck() == 1)
			bEqptType[5] = true;
		else
			bEqptType[5] = false;

		if (m_chk_tip.GetCheck() == 1)
			bEqptType[6] = true;
		else
			bEqptType[6] = false;

		if (m_chk_tep.GetCheck() == 1)
			bEqptType[7] = true;
		else
			bEqptType[7] = false;

		if (m_chk_ttp.GetCheck() == 1)
			bEqptType[8] = true;
		else
			bEqptType[8] = false;

		if (m_chk_tsp.GetCheck() == 1)
			bEqptType[9] = true;
		else
			bEqptType[9] = false;

		if (m_chk_tic.GetCheck() == 1)
			bEqptType[10] = true;
		else
			bEqptType[10] = false;
	}

	CDialog::OnOK();
}

void CNoAttrListFilterDlg::InitEqptFilter()
{
	if (bEqptAll == true)
	{
		m_chk_eqpt_all.SetCheck(1);
		Check_All_Eqpt();
	}
	
	else
	{
		m_chk_eqpt_all.SetCheck(0);
	}
	
	if (bEqptType[0] == true)
		m_chk_tid.SetCheck(1);
	else
		m_chk_tid.SetCheck(0);
	
	if (bEqptType[1] == true)
		m_chk_tmd.SetCheck(1);
	else
		m_chk_tmd.SetCheck(0);
	
	if (bEqptType[2] == true)
		m_chk_ted.SetCheck(1);
	else
		m_chk_ted.SetCheck(0);
	
	if (bEqptType[3] == true)
		m_chk_ttd.SetCheck(1);
	else
		m_chk_ttd.SetCheck(0);
	
	if (bEqptType[4] == true)
		m_chk_tsd.SetCheck(1);
	else
		m_chk_tsd.SetCheck(0);
	
	if (bEqptType[5] == true)
		m_chk_lus.SetCheck(1);
	else
		m_chk_lus.SetCheck(0);
	
	if (bEqptType[6] == true)
		m_chk_tip.SetCheck(1);
	else
		m_chk_tip.SetCheck(0);

	if (bEqptType[7] == true)
		m_chk_tep.SetCheck(1);
	else
		m_chk_tep.SetCheck(0);

	if (bEqptType[8] == true)
		m_chk_ttp.SetCheck(1);
	else
		m_chk_ttp.SetCheck(0);

	if (bEqptType[9] == true)
		m_chk_tsp.SetCheck(1);
	else
		m_chk_tsp.SetCheck(0);

	if (bEqptType[10] == true)
		m_chk_tic.SetCheck(1);
	else
		m_chk_tic.SetCheck(0);
}

void CNoAttrListFilterDlg::InitZoneFilter()
{
	if (bZoneAll == true)
	{
		m_chk_zone_all.SetCheck(1);
		Check_All_Zone();
	}
	
	else
	{
		m_chk_zone_all.SetCheck(0);
	}
	
	for (int i = 0; i < NoOfZone; ++i) {
		if(m_zoneManager.GetZoneButton(i) != NULL) {
			if (bZone[i])
				m_zoneManager.GetZoneButton(i)->SetCheck(1);
			else
				m_zoneManager.GetZoneButton(i)->SetCheck(0);
		}
	}
}

void CNoAttrListFilterDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CNoAttrListFilterDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

void CNoAttrListFilterDlg::InitFilter()
{
	bEqptAll = true;
	bZoneAll  = true;
	for (int i=0; i<NoOfEqpt; i++)
	{
		bEqptType[i] = true;
	}

	for (i=0; i < NoOfZone; i++)
	{
		bZone[i] = true;
	}
}

bool CNoAttrListFilterDlg::SetEqptTypeFitler(CString strType)
{
	bool bRes(false);

	if (strType.CompareNoCase("TID") == 0)
	{
		if (bEqptType[0] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("TMD") == 0)
	{
		if (bEqptType[1] == true)
		{
			bRes = true;
		}
	}
	
	if (strType.CompareNoCase("TED") == 0)
	{
		if (bEqptType[2] == true)
		{
			bRes = true;
		}
	}
	
	if (strType.CompareNoCase("TTD") == 0)
	{
		if (bEqptType[3] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("TSD") == 0)
	{
		if (bEqptType[4] == true)
		{
			bRes = true;
		}
	}
	
	if (strType.CompareNoCase("LUS") == 0)
	{
		if (bEqptType[5] == true)
		{
			bRes = true;
		}
	}
	
	if (strType.CompareNoCase("TIP") == 0)
	{
		if (bEqptType[6] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("TEP") == 0)
	{
		if (bEqptType[7] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("TTP") == 0)
	{
		if (bEqptType[8] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("TSP") == 0)
	{
		if (bEqptType[9] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("TIC") == 0)
	{
		if (bEqptType[10] == true)
		{
			bRes = true;
		}
	}

	return bRes;
}

bool CNoAttrListFilterDlg::SetZoneFilter(int zone_id)
{
	bool bRes(false);
	if ((zone_id >= 0) && (zone_id < NoOfZone))
		if (bZone[zone_id])
			bRes = true;

	return bRes;
}
