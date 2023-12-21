// IRListFilterDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "IRListFilterDlg.h"
#include "ZoneManager.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

//const int IR_TYPE_NO = 10;
const int IR_TYPE_NO = 13;  //Add KPE 3 type IR 01/10/2005

/////////////////////////////////////////////////////////////////////////////
// CIRListFilterDlg dialog

CIRListFilterDlg::CIRListFilterDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CIRListFilterDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CIRListFilterDlg)
	//}}AFX_DATA_INIT
	CButton* buttonPtrList[NoOfZone] = { 
		&m_chk_tunnel,
		&m_chk_zone_1,
		&m_chk_zone_2,
		&m_chk_zone_3,
		&m_chk_zone_4,
		&m_chk_zone_5,
		&m_chk_zone_6,
		&m_chk_fct, 
		&m_chk_wvt,
		&m_chk_sgt,
		&m_chk_eac_50,
		&m_chk_eac_51,
		&m_chk_eac_52,
		&m_chk_eac_53,
		&m_chk_eac_54,
		&m_chk_eac_55,
		&m_chk_eac_56,
		&m_chk_eac_57,
		&m_chk_eac_58,
		&m_chk_eac_59
	};

	m_zoneManager.MapZoneButtonList(buttonPtrList, NoOfZone);
}

void CIRListFilterDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CIRListFilterDlg)
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_REVERSEFLOW, m_chk_incident_art_reverseflow);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_PLANTFAILURE, m_chk_incident_art_plantfailure);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_FIRE, m_chk_incident_art_fire);
	DDX_Control(pDX, IDC_CHK_ZONE_ALL, m_chk_zone_all);
	DDX_Control(pDX, IDC_CHK_EAC_ALL, m_chk_eac_all);
	DDX_Control(pDX, IDC_CHK_ZONE_6, m_chk_zone_6);
	DDX_Control(pDX, IDC_CHK_ZONE_5, m_chk_zone_5);
	DDX_Control(pDX, IDC_CHK_ZONE_4, m_chk_zone_4);
	DDX_Control(pDX, IDC_CHK_ZONE_3, m_chk_zone_3);
	DDX_Control(pDX, IDC_CHK_ZONE_2, m_chk_zone_2);
	DDX_Control(pDX, IDC_CHK_ZONE_1, m_chk_zone_1);
	DDX_Control(pDX, IDC_CHK_TUNNEL, m_chk_tunnel);
	DDX_Control(pDX, IDC_CHK_FCT, m_chk_fct);
	DDX_Control(pDX, IDC_CHK_WVT, m_chk_wvt);
	DDX_Control(pDX, IDC_CHK_SGT, m_chk_sgt);
	DDX_Control(pDX, IDC_CHK_EAC_50, m_chk_eac_50);
	DDX_Control(pDX, IDC_CHK_EAC_51, m_chk_eac_51);
	DDX_Control(pDX, IDC_CHK_EAC_52, m_chk_eac_52);
	DDX_Control(pDX, IDC_CHK_EAC_53, m_chk_eac_53);
	DDX_Control(pDX, IDC_CHK_EAC_54, m_chk_eac_54);
	DDX_Control(pDX, IDC_CHK_EAC_55, m_chk_eac_55);
	DDX_Control(pDX, IDC_CHK_EAC_56, m_chk_eac_56);
	DDX_Control(pDX, IDC_CHK_EAC_57, m_chk_eac_57);
	DDX_Control(pDX, IDC_CHK_EAC_58, m_chk_eac_58);
	DDX_Control(pDX, IDC_CHK_EAC_59, m_chk_eac_59);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_VEH_BREAKDOWN, m_chk_incident_art_veh_breakdown);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_WEATHER, m_chk_incident_art_weather);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_UNATTENDED_VEH, m_chk_incident_art_unattended_veh);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_SLOW_TRAFFIC, m_chk_incident_art_slow_traffic);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_ROAD_WORKS, m_chk_incident_art_road_works);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_ROAD_BLOCK, m_chk_incident_art_road_block);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_OBSTACLES, m_chk_incident_art_obstacles);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_MISCELLANEOUS, m_chk_incident_art_miscellaneous);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_DIVERSION, m_chk_incident_art_diversion);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_ALL, m_chk_incident_art_all);
	DDX_Control(pDX, IDC_CHK_INCIDENT_ART_ACCIDENT, m_chk_incident_art_accident);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CIRListFilterDlg, CDialog)
	//{{AFX_MSG_MAP(CIRListFilterDlg)
	ON_BN_CLICKED(IDC_CHK_ZONE_ALL, OnCheckZoneAll)
	ON_BN_CLICKED(IDC_CHK_EAC_ALL, OnCheckEACAll)
	ON_BN_CLICKED(IDC_CHK_INCIDENT_ART_ALL, OnCheckIncidentArtAll)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIRListFilterDlg message handlers

BOOL CIRListFilterDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	InitIncidentFilter();
	InitZoneFilter();
	InitEACFilter();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CIRListFilterDlg::Check_All_Incident_Art()
{
	m_chk_incident_art_all.SetCheck(1);
	m_chk_incident_art_accident.SetCheck(1);
	m_chk_incident_art_veh_breakdown.SetCheck(1);
	m_chk_incident_art_unattended_veh.SetCheck(1);
	m_chk_incident_art_road_works.SetCheck(1);
	m_chk_incident_art_obstacles.SetCheck(1);
	m_chk_incident_art_slow_traffic.SetCheck(1);
	m_chk_incident_art_weather.SetCheck(1);
	m_chk_incident_art_road_block.SetCheck(1);
	m_chk_incident_art_miscellaneous.SetCheck(1);
	m_chk_incident_art_diversion.SetCheck(1);

	m_chk_incident_art_all.EnableWindow(TRUE);
	m_chk_incident_art_accident.EnableWindow(FALSE);
	m_chk_incident_art_veh_breakdown.EnableWindow(FALSE);
	m_chk_incident_art_unattended_veh.EnableWindow(FALSE);
	m_chk_incident_art_road_works.EnableWindow(FALSE);
	m_chk_incident_art_obstacles.EnableWindow(FALSE);
	m_chk_incident_art_slow_traffic.EnableWindow(FALSE);
	m_chk_incident_art_weather.EnableWindow(FALSE);
	m_chk_incident_art_road_block.EnableWindow(FALSE);
	m_chk_incident_art_miscellaneous.EnableWindow(FALSE);
	m_chk_incident_art_diversion.EnableWindow(FALSE);

    m_chk_incident_art_fire.SetCheck(1);
    m_chk_incident_art_plantfailure.SetCheck(1);
   	m_chk_incident_art_reverseflow.SetCheck(1);

	m_chk_incident_art_fire.EnableWindow(FALSE);;
    m_chk_incident_art_plantfailure.EnableWindow(FALSE);;
   	m_chk_incident_art_reverseflow.EnableWindow(FALSE);;
}

void CIRListFilterDlg::Check_Not_All_Incident_Art()
{
	m_chk_incident_art_all.SetCheck(0);
	m_chk_incident_art_accident.SetCheck(0);
	m_chk_incident_art_veh_breakdown.SetCheck(0);
	m_chk_incident_art_unattended_veh.SetCheck(0);
	m_chk_incident_art_road_works.SetCheck(0);
	m_chk_incident_art_obstacles.SetCheck(0);
	m_chk_incident_art_slow_traffic.SetCheck(0);
	m_chk_incident_art_weather.SetCheck(0);
	m_chk_incident_art_road_block.SetCheck(0);
	m_chk_incident_art_miscellaneous.SetCheck(0);
	m_chk_incident_art_diversion.SetCheck(0);

	m_chk_incident_art_all.EnableWindow(TRUE);
	m_chk_incident_art_accident.EnableWindow(TRUE);
	m_chk_incident_art_veh_breakdown.EnableWindow(TRUE);
	m_chk_incident_art_unattended_veh.EnableWindow(TRUE);
	m_chk_incident_art_road_works.EnableWindow(TRUE);
	m_chk_incident_art_obstacles.EnableWindow(TRUE);
	m_chk_incident_art_slow_traffic.EnableWindow(TRUE);
	m_chk_incident_art_weather.EnableWindow(TRUE);
	m_chk_incident_art_road_block.EnableWindow(TRUE);
	m_chk_incident_art_miscellaneous.EnableWindow(TRUE);
	m_chk_incident_art_diversion.EnableWindow(TRUE);

    m_chk_incident_art_fire.SetCheck(0);
    m_chk_incident_art_plantfailure.SetCheck(0);
   	m_chk_incident_art_reverseflow.SetCheck(0);

	m_chk_incident_art_fire.EnableWindow(TRUE);;
    m_chk_incident_art_plantfailure.EnableWindow(TRUE);;
   	m_chk_incident_art_reverseflow.EnableWindow(TRUE);;
}

void CIRListFilterDlg::Check_All_Zone()
{
	m_chk_zone_all.SetCheck(1);
	for (int i = 0; i < NoOfZone-10; ++i)
		m_zoneManager.GetZoneButton(i)->SetCheck(1);

	m_chk_zone_all.EnableWindow(TRUE);
	for (i = 0; i < NoOfZone-10; ++i)
		m_zoneManager.GetZoneButton(i)->EnableWindow(FALSE);
}

void CIRListFilterDlg::Check_Not_All_Zone()
{
	m_chk_zone_all.SetCheck(0);
	for (int i = 0; i < NoOfZone-10; ++i)
		m_zoneManager.GetZoneButton(i)->SetCheck(0);

	m_chk_zone_all.EnableWindow(TRUE);
	for (i = 0; i < NoOfZone-10; ++i)
		m_zoneManager.GetZoneButton(i)->EnableWindow(TRUE);
}

void CIRListFilterDlg::Check_All_EAC()
{
	m_chk_eac_all.SetCheck(1);
	for (int i = 10; i < NoOfZone; ++i)
		m_zoneManager.GetZoneButton(i)->SetCheck(1);
	
	m_chk_eac_all.EnableWindow(TRUE);
	for (i = 10; i < NoOfZone; ++i)
		m_zoneManager.GetZoneButton(i)->EnableWindow(FALSE);
}

void CIRListFilterDlg::Check_Not_All_EAC()
{
	m_chk_eac_all.SetCheck(0);
	for (int i = 10; i < NoOfZone; ++i)
		m_zoneManager.GetZoneButton(i)->SetCheck(0);
	
	m_chk_eac_all.EnableWindow(TRUE);
	for (i = 10; i < NoOfZone; ++i)
		m_zoneManager.GetZoneButton(i)->EnableWindow(TRUE);
}

void CIRListFilterDlg::OnCheckIncidentArtAll()
{
	if (m_chk_incident_art_all.GetCheck() == 0) {
		Check_Not_All_Incident_Art();
	}
	else {
		Check_All_Incident_Art();
	}
}

void CIRListFilterDlg::OnCheckZoneAll()
{
	if (m_chk_zone_all.GetCheck() == 0) {
		Check_Not_All_Zone();
	}
	else {
		Check_All_Zone();
	}
}

void CIRListFilterDlg::OnCheckEACAll()
{
	if (m_chk_eac_all.GetCheck() == 0) {
		Check_Not_All_EAC();
	}
	else {
		Check_All_EAC();
	}
}

//*YL--------------------------------------------------

void CIRListFilterDlg::OnOK()
{
	if (m_chk_zone_all.GetCheck() ==1)
	{
		for (int i=0; i<NoOfZone-10; i++)
		{
			bZone[i] = true;
		}

		bZoneAll = true;
	}
	else
	{
		bZoneAll = false;

		for (int i=0; i<NoOfZone-10; i++)
		{
			if (m_zoneManager.GetZoneButton(i)->GetCheck() == 1)
				bZone[i] = true;
			else
				bZone[i] = false;
		}
	}

	if (m_chk_eac_all.GetCheck() ==1)
	{
		for (int i=10; i<NoOfZone; i++)
		{
			bZone[i] = true;
		}
		
		bEACAll = true;
	}
	else
	{
		bEACAll = false;
		
		for (int i=10; i<NoOfZone; i++)
		{
			if (m_zoneManager.GetZoneButton(i)->GetCheck() == 1)
				bZone[i] = true;
			else
				bZone[i] = false;
		}
	}

	if (m_chk_incident_art_all.GetCheck() == 1)
	{
		bIncidentAll = true;

		for (int i=0; i<IR_TYPE_NO; i++)
		{
			bIRType[i] = true;
		}
	}

	else
	{
		bIncidentAll = false;

		if (m_chk_incident_art_accident.GetCheck() ==1 )
			bIRType[0] = true;
		else
			bIRType[0] = false;

		if (m_chk_incident_art_veh_breakdown.GetCheck() == 1)
			bIRType[1] = true;
		else
			bIRType[1] = false;

		if (m_chk_incident_art_unattended_veh.GetCheck() == 1)
			bIRType[2] = true;
		else
			bIRType[2] = false;

		if (m_chk_incident_art_road_works.GetCheck() == 1)
			bIRType[3] = true;
		else
			bIRType[3] = false;

		if (m_chk_incident_art_obstacles.GetCheck() == 1)
			bIRType[4] = true;
		else
			bIRType[4] = false;

		if (m_chk_incident_art_slow_traffic.GetCheck() == 1)
			bIRType[5] = true;
		else
			bIRType[5] = false;

		if (m_chk_incident_art_weather.GetCheck() == 1)
			bIRType[6] = true;
		else
			bIRType[6] = false;

		if (m_chk_incident_art_road_block.GetCheck() == 1)
			bIRType[7] = true;
		else
			bIRType[7] = false;

		if (m_chk_incident_art_miscellaneous.GetCheck() == 1)
			bIRType[8] = true;
		else
			bIRType[8] =false;

		if (m_chk_incident_art_diversion.GetCheck() == 1)
			bIRType[9] = true;
		else
			bIRType[9] = false;

        if (m_chk_incident_art_fire.GetCheck() == 1)
			bIRType[10] = true;
		else
			bIRType[10] = false;

		if (m_chk_incident_art_plantfailure.GetCheck() == 1)
			bIRType[11] = true;
		else
			bIRType[11] =false;

		if (m_chk_incident_art_reverseflow.GetCheck() == 1)
			bIRType[12] = true;
		else
			bIRType[12] = false;
	}

	CDialog::OnOK();
}

void CIRListFilterDlg::InitIncidentFilter()
{
	if (bIncidentAll == true)
	{
		m_chk_incident_art_all.SetCheck(1);
		Check_All_Incident_Art();
	}

	else
	{
		m_chk_incident_art_all.SetCheck(0);
	}

	if (bIRType[0] == true)
		m_chk_incident_art_accident.SetCheck(1);
	else
		m_chk_incident_art_accident.SetCheck(0);

	if (bIRType[1] == true)
		m_chk_incident_art_veh_breakdown.SetCheck(1);
	else
		m_chk_incident_art_veh_breakdown.SetCheck(0);

	if (bIRType[2] == true)
		m_chk_incident_art_unattended_veh.SetCheck(1);
	else
		m_chk_incident_art_unattended_veh.SetCheck(0);

	if (bIRType[3] == true)
		m_chk_incident_art_road_works.SetCheck(1);
	else
		m_chk_incident_art_road_works.SetCheck(0);

	if (bIRType[4] == true)
		m_chk_incident_art_obstacles.SetCheck(1);
	else
		m_chk_incident_art_obstacles.SetCheck(0);

	if (bIRType[5] == true)
		m_chk_incident_art_slow_traffic.SetCheck(1);
	else
		m_chk_incident_art_slow_traffic.SetCheck(0);

	if (bIRType[6] == true)
		m_chk_incident_art_weather.SetCheck(1);
	else
		m_chk_incident_art_weather.SetCheck(0);

	if (bIRType[7] == true)
		m_chk_incident_art_road_block.SetCheck(1);
	else
		m_chk_incident_art_road_block.SetCheck(0);

	if (bIRType[8] == true)
		m_chk_incident_art_miscellaneous.SetCheck(1);
	else
		m_chk_incident_art_miscellaneous.SetCheck(0);

	if (bIRType[9] == true)
		m_chk_incident_art_diversion.SetCheck(1);
	else
		m_chk_incident_art_diversion.SetCheck(0);

    if (bIRType[10] == true)
		m_chk_incident_art_fire.SetCheck(1);
	else
		m_chk_incident_art_fire.SetCheck(0);

	if (bIRType[11] == true)
		m_chk_incident_art_plantfailure.SetCheck(1);
	else
		m_chk_incident_art_plantfailure.SetCheck(0);

	if (bIRType[12] == true)
		m_chk_incident_art_reverseflow.SetCheck(1);
	else
		m_chk_incident_art_reverseflow.SetCheck(0);
}

void CIRListFilterDlg::InitEACFilter()
{
	if (bEACAll == true)
	{
		m_chk_eac_all.SetCheck(1);
		Check_All_EAC();
	}
	
	else
	{
		m_chk_eac_all.SetCheck(0);
	}
	
	for (int i = 10; i < NoOfZone; ++i)
		if (bZone[i])
			m_zoneManager.GetZoneButton(i)->SetCheck(1);
		else
			m_zoneManager.GetZoneButton(i)->SetCheck(0);
}

void CIRListFilterDlg::InitZoneFilter()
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
	
	for (int i = 0; i < NoOfZone - 10; ++i)
		if (bZone[i])
			m_zoneManager.GetZoneButton(i)->SetCheck(1);
		else
			m_zoneManager.GetZoneButton(i)->SetCheck(0);
}

void CIRListFilterDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CIRListFilterDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

//-----------This function is added 24/09/2004 by Yinghe ---------------
//----------  -----
//-----------Fixed the bug of IRHis and IRList filter overwrite each other.

void CIRListFilterDlg::InitFilter()
{
	CFunctionControl func_ctl;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	int iZoneID;

	bIncidentAll = true;
	bEACAll = true;
	for (int i=0; i<IR_TYPE_NO; i++)
	{
		bIRType[i] = true;
	}

	for (i=0; i<NoOfZone; i++)
	{
		bZone[i] = false;
	}
	
	// for zone-based user
	// initiate only selected zones for filtering
	if (func_ctl.IsZoneBased() == TRUE)
	{
		for (i = 0; i < pFrame->m_Globe.stInitZone.iTotalItems; i++) 
		{
			iZoneID = atoi(pFrame->m_Globe.stInitZone.sZoneID[i]);
			bZone[ZoneManager::PreProcessZone(iZoneID)] = true;
		}

		bZoneAll  = false;
		bEACAll = false;
	}
	else
	{
		for (i=0; i<NoOfZone; i++)
		{
			bZone[i] = true;
		}

		bZoneAll  = true;
		bEACAll = true;
	}
}

bool CIRListFilterDlg::SetIRTypeFilter(CString strType)
{
	bool bRes(false);

	if (strType.CompareNoCase("Accident") == 0)
	{
		if (bIRType[0] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Vehicle Breakdown") == 0)
	{
		if (bIRType[1] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Unattended Vehicle") == 0)
	{
		if (bIRType[2] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Roadwork") == 0)
	{
		if (bIRType[3] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Obstacle") == 0)
	{
		if (bIRType[4] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Slow Traffic") == 0) // 2007-09-12 Slow traffic -> Heavy Traffic MJR-62 by H.B.
	{
		if (bIRType[5] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Weather") == 0)
	{
		if (bIRType[6] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Road Block") == 0)
	{
		if (bIRType[7] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Miscellaneous") == 0)
	{
		if (bIRType[8] == true)
		{
			bRes = true;
		}
	}

	if (strType.CompareNoCase("Diversion") == 0)
	{
		if (bIRType[9] == true)
		{
			bRes = true;
		}
	}

    ///// To handle KPE IR by yxb 01/10/2005

   	if (strType.CompareNoCase("Fire") == 0)
	{
		if (bIRType[10] == true)
		{
			bRes = true;
		}
	}

     if (strType.CompareNoCase("Plant Failure") == 0)
	{
		if (bIRType[11] == true)
		{
			bRes = true;
		}
	}

	 if (strType.CompareNoCase("Reverse Flow") == 0)
	{
		if (bIRType[12] == true)
		{
			bRes = true;
		}
	}

	return bRes;
}

bool CIRListFilterDlg::SetIRZoneFilter(int zone_id)
{
	bool bRes(false);
// 	int tempZone = ZoneManager::PreProcessZone(zone_id);
// 
// 	if ((tempZone >= 0) && (tempZone < NoOfZone))
// 		if (bZone[tempZone])
// 			bRes = true;
// 	return bRes;

	//No need to do the zone process again - zhenbiao
	if ((zone_id >= 0) && (zone_id < NoOfZone))
		if (bZone[zone_id])
			bRes = true;
	return bRes;
}
