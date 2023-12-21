// TrafficAlertCfgDlg.cpp : implementation file

//*YL*-------------------------------------------------------------------------------------
#include "stdafx.h"
#include "IW.h"
#include "TrafficAlertCfgDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertCfgDlg dialog

CTrafficAlertCfgDlg::CTrafficAlertCfgDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTrafficAlertCfgDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTrafficAlertCfgDlg)
	//}}AFX_DATA_INIT
} 

void CTrafficAlertCfgDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTrafficAlertCfgDlg)
	DDX_Control(pDX, IDC_CHK_EADET, m_trafficAlertCfgEA);
	DDX_Control(pDX, IDC_CHK_ZONE6, m_trafficAlertCfgZone6);
	DDX_Control(pDX, IDC_CHK_FCT, m_trafficAlertCfgZoneFCT);            
	DDX_Control(pDX, IDC_CHK_WVT, m_trafficAlertCfgZoneWVT);			//WangDa added for WVT version
	DDX_Control(pDX, IDC_CHK_SGT, m_trafficAlertCfgZoneSGT);			//Zhenbiao added for SGT version
	DDX_Control(pDX, IDC_CHK_FCTDET, m_trafficAlertCfgDETFCT);          
	DDX_Control(pDX, IDC_CHK_CLA, m_trafficAlertCfgCLA);
	DDX_Control(pDX, IDC_CHK_UCD, m_trafficAlertCfgUCD);
	DDX_Control(pDX, IDC_CHK_DET, m_trafficAlertCfgDET);
	DDX_Control(pDX, IDC_CHK_AID, m_trafficAlertCfgAID);
	DDX_Control(pDX, IDC_CHK_ALL_SOURCE, m_trafficAlertCfgAllSources);
	DDX_Control(pDX, IDC_CHK_ALL_ZONE, m_trafficAlertCfgAllZones);
	DDX_Control(pDX, IDC_CHK_SOS, m_trafficAlertCfgSOS);
	DDX_Control(pDX, IDC_CHK_ZONE5, m_trafficAlertCfgZone5);
	DDX_Control(pDX, IDC_CHK_TUNNEL, m_trafficAlertCfgTunnel);
	DDX_Control(pDX, IDC_CHK_ZONE4, m_trafficAlertCfgZone4);
	DDX_Control(pDX, IDC_CHK_ZONE3, m_trafficAlertCfgZone3);
	DDX_Control(pDX, IDC_CHK_ZONE2, m_trafficAlertCfgZone2);
	DDX_Control(pDX, IDC_CHK_ZONE1, m_trafficAlertCfgZone1);
	DDX_Control(pDX, IDC_CHK_EAC50, m_trafficAlertCfgEAC50);
	DDX_Control(pDX, IDC_CHK_EAC51, m_trafficAlertCfgEAC51);
	DDX_Control(pDX, IDC_CHK_EAC52, m_trafficAlertCfgEAC52);
	DDX_Control(pDX, IDC_CHK_EAC53, m_trafficAlertCfgEAC53);
	DDX_Control(pDX, IDC_CHK_EAC54, m_trafficAlertCfgEAC54);
	DDX_Control(pDX, IDC_CHK_EAC55, m_trafficAlertCfgEAC55);
	DDX_Control(pDX, IDC_CHK_EAC56, m_trafficAlertCfgEAC56);
	DDX_Control(pDX, IDC_CHK_EAC57, m_trafficAlertCfgEAC57);
	DDX_Control(pDX, IDC_CHK_EAC58, m_trafficAlertCfgEAC58);
	DDX_Control(pDX, IDC_CHK_EAC59, m_trafficAlertCfgEAC59);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTrafficAlertCfgDlg, CDialog)
	//{{AFX_MSG_MAP(CTrafficAlertCfgDlg)
	ON_BN_CLICKED(IDC_CHK_ALL_SOURCE, OnTrafficAlertCheckAllSource)
	ON_BN_CLICKED(IDC_CHK_ALL_ZONE, OnTrafficAlertCheckAllZone)
	ON_BN_CLICKED(IDC_CHK_ALL_EAC, OnTrafficAlertCheckAllEAC)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

void CTrafficAlertCfgDlg::OnTrafficAlertCheckAllSource()
{
	CheckSourceHandler();
}

void CTrafficAlertCfgDlg::OnTrafficAlertCheckAllZone()
{
	CheckZoneHandler();
}

void CTrafficAlertCfgDlg::OnTrafficAlertCheckAllEAC()
{
	CheckEACHandler();
}

void CTrafficAlertCfgDlg::OnOK()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	iTrafficAlertFilterCode = ALERT_VIEW_FILTER_NONE;

	if (m_trafficAlertCfgAllSources.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_ALL);
	if (m_trafficAlertCfgAID.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_AID);
	if (m_trafficAlertCfgDET.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_DET);
	if (m_trafficAlertCfgCLA.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_CLA);
	if (m_trafficAlertCfgSOS.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_SOS);
	if (m_trafficAlertCfgUCD.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_UCD);
	if (m_trafficAlertCfgDETFCT.GetCheck() == 1)                                                         //WangDa modified for WVT version
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_FCT);
	if (m_trafficAlertCfgEA.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SOURCE_EA);

	if (m_trafficAlertCfgAllZones.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_ALL);

	if (m_trafficAlertCfgZone1.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_1);
	if (m_trafficAlertCfgZone2.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_2);
	if (m_trafficAlertCfgZone3.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_3);
	if (m_trafficAlertCfgZone4.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_4);
	if (m_trafficAlertCfgZone5.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_5);
	if (m_trafficAlertCfgZone6.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_ZONE_6);
	if (m_trafficAlertCfgTunnel.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_TUNNEL);
	if (m_trafficAlertCfgZoneFCT.GetCheck() == 1)                                                     
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_FCT);
	if (m_trafficAlertCfgZoneWVT.GetCheck() == 1)													  //WangDa added for WVT version
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_WVT);
	if (m_trafficAlertCfgZoneSGT.GetCheck() == 1)													  //Zhenbiao added for SGT version
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_SGT);


	if (m_trafficAlertCfgEAC50.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_50);
	if (m_trafficAlertCfgEAC51.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_51);
	if (m_trafficAlertCfgEAC52.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_52);
	if (m_trafficAlertCfgEAC53.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_53);
	if (m_trafficAlertCfgEAC54.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_54);
	if (m_trafficAlertCfgEAC55.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_55);
	if (m_trafficAlertCfgEAC56.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_56);
	if (m_trafficAlertCfgEAC57.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_57);
	if (m_trafficAlertCfgEAC58.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_58);
	if (m_trafficAlertCfgEAC59.GetCheck() == 1)
		iTrafficAlertFilterCode = (iTrafficAlertFilterCode ^ ALERT_VIEW_FILTER_EAC_59);

	if (sCaller == "Cur") pFrame->m_Globe.trafficAlertFilterCode_Cur = this->iTrafficAlertFilterCode;
	else if (sCaller == "His") pFrame->m_Globe.trafficAlertFilterCode_His = this->iTrafficAlertFilterCode;

	CDialog::OnOK();
}

BOOL CTrafficAlertCfgDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	if (sCaller == "Cur") this->iTrafficAlertFilterCode = pFrame->m_Globe.trafficAlertFilterCode_Cur;
	else if (sCaller == "His") this->iTrafficAlertFilterCode = pFrame->m_Globe.trafficAlertFilterCode_His;


	/* SOURCES CODE */
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_ZONE_ALL){
		m_trafficAlertCfgAllZones.SetCheck(1);
		CheckZoneHandler();
	}

	if 	((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_SOURCE_ALL){
		m_trafficAlertCfgAllSources.SetCheck(1);
		CheckSourceHandler();
	}

	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_AID) == ALERT_VIEW_FILTER_SOURCE_AID)
		m_trafficAlertCfgAID.SetCheck(1);

	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_DET) == ALERT_VIEW_FILTER_SOURCE_DET)
		m_trafficAlertCfgDET.SetCheck(1);
	
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_SOS) == ALERT_VIEW_FILTER_SOURCE_SOS)
		m_trafficAlertCfgSOS.SetCheck(1);
	
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_UCD) == ALERT_VIEW_FILTER_SOURCE_UCD)
		m_trafficAlertCfgUCD.SetCheck(1);
	
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_CLA) == ALERT_VIEW_FILTER_SOURCE_CLA)
		m_trafficAlertCfgCLA.SetCheck(1);
	
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_FCT) == ALERT_VIEW_FILTER_SOURCE_FCT)     
		m_trafficAlertCfgDETFCT.SetCheck(1);
	
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SOURCE_EA) == ALERT_VIEW_FILTER_SOURCE_EA)
		m_trafficAlertCfgEA.SetCheck(1);
	

	
	/* ZONE CODE */

	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_FCT) == ALERT_VIEW_FILTER_FCT)                   
		m_trafficAlertCfgZoneFCT.SetCheck(1);
	
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_WVT) == ALERT_VIEW_FILTER_WVT)					   //WangDa added for WVT version
		m_trafficAlertCfgZoneWVT.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_SGT) == ALERT_VIEW_FILTER_SGT)					   //Zhenbiao added for SGT version
		m_trafficAlertCfgZoneSGT.SetCheck(1);

	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_TUNNEL) == ALERT_VIEW_FILTER_TUNNEL)
		m_trafficAlertCfgTunnel.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_1) == ALERT_VIEW_FILTER_ZONE_1)
		m_trafficAlertCfgZone1.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_2) == ALERT_VIEW_FILTER_ZONE_2)
		m_trafficAlertCfgZone2.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_3) == ALERT_VIEW_FILTER_ZONE_3)
		m_trafficAlertCfgZone3.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_4) == ALERT_VIEW_FILTER_ZONE_4)
		m_trafficAlertCfgZone4.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_5) == ALERT_VIEW_FILTER_ZONE_5)
		m_trafficAlertCfgZone5.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_ZONE_6) == ALERT_VIEW_FILTER_ZONE_6)
		m_trafficAlertCfgZone6.SetCheck(1);

	/* EAC Corridor */
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_50) == ALERT_VIEW_FILTER_EAC_50)
		m_trafficAlertCfgEAC50.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_51) == ALERT_VIEW_FILTER_EAC_51)
		m_trafficAlertCfgEAC51.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_52) == ALERT_VIEW_FILTER_EAC_52)
		m_trafficAlertCfgEAC52.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_53) == ALERT_VIEW_FILTER_EAC_53)
		m_trafficAlertCfgEAC53.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_54) == ALERT_VIEW_FILTER_EAC_54)
		m_trafficAlertCfgEAC54.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_55) == ALERT_VIEW_FILTER_EAC_55)
		m_trafficAlertCfgEAC55.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_56) == ALERT_VIEW_FILTER_EAC_56)
		m_trafficAlertCfgEAC56.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_57) == ALERT_VIEW_FILTER_EAC_57)
		m_trafficAlertCfgEAC57.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_58) == ALERT_VIEW_FILTER_EAC_58)
		m_trafficAlertCfgEAC58.SetCheck(1);
	if ((iTrafficAlertFilterCode & ALERT_VIEW_FILTER_EAC_59) == ALERT_VIEW_FILTER_EAC_59)
		m_trafficAlertCfgEAC59.SetCheck(1);
	
	return TRUE;
}

void CTrafficAlertCfgDlg::CheckSourceHandler()
{
	if (m_trafficAlertCfgAllSources.GetCheck() == 1) {
		m_trafficAlertCfgAID.SetCheck(1);
		m_trafficAlertCfgDET.SetCheck(1);
		m_trafficAlertCfgSOS.SetCheck(1);
		m_trafficAlertCfgUCD.SetCheck(1);
		m_trafficAlertCfgCLA.SetCheck(1);
		m_trafficAlertCfgEA.SetCheck(1);
		m_trafficAlertCfgAID.EnableWindow(FALSE);
		m_trafficAlertCfgDET.EnableWindow(FALSE);
		m_trafficAlertCfgSOS.EnableWindow(FALSE);
		m_trafficAlertCfgUCD.EnableWindow(FALSE);
		m_trafficAlertCfgCLA.EnableWindow(FALSE);       
		m_trafficAlertCfgEA.EnableWindow(FALSE);
		m_trafficAlertCfgDETFCT.SetCheck(1);                 
		m_trafficAlertCfgDETFCT.EnableWindow(FALSE);
	} 
	else
	{
		m_trafficAlertCfgAID.SetCheck(0);       
		m_trafficAlertCfgDET.SetCheck(0);
		m_trafficAlertCfgSOS.SetCheck(0);
		m_trafficAlertCfgUCD.SetCheck(0);
		m_trafficAlertCfgCLA.SetCheck(0);
		m_trafficAlertCfgEA.SetCheck(0);
		m_trafficAlertCfgDETFCT.SetCheck(0);                 
		
		m_trafficAlertCfgAID.EnableWindow(TRUE);
		m_trafficAlertCfgDET.EnableWindow(TRUE);
		m_trafficAlertCfgSOS.EnableWindow(TRUE);
		m_trafficAlertCfgUCD.EnableWindow(TRUE);
		m_trafficAlertCfgCLA.EnableWindow(TRUE);
		m_trafficAlertCfgEA.EnableWindow(TRUE);
		m_trafficAlertCfgDETFCT.EnableWindow(TRUE);          
		
	}

}

void CTrafficAlertCfgDlg::CheckZoneHandler()
{
	if (m_trafficAlertCfgAllZones.GetCheck() == 1) {
		
		m_trafficAlertCfgZoneFCT.SetCheck(1);                     
		m_trafficAlertCfgZoneFCT.EnableWindow(FALSE);
		m_trafficAlertCfgZoneWVT.SetCheck(1);					  //WangDa added for WVT version
		m_trafficAlertCfgZoneWVT.EnableWindow(FALSE);
		m_trafficAlertCfgZoneSGT.SetCheck(1);					  //Zhenbiao added for SGT version
		m_trafficAlertCfgZoneSGT.EnableWindow(FALSE);
		m_trafficAlertCfgZone1.SetCheck(1);
		m_trafficAlertCfgZone2.SetCheck(1);
		m_trafficAlertCfgZone3.SetCheck(1);
		m_trafficAlertCfgZone4.SetCheck(1);
		m_trafficAlertCfgZone5.SetCheck(1);
		m_trafficAlertCfgZone6.SetCheck(1);
		m_trafficAlertCfgTunnel.SetCheck(1);
		m_trafficAlertCfgTunnel.EnableWindow(FALSE);
		m_trafficAlertCfgZone1.EnableWindow(FALSE);
		m_trafficAlertCfgZone2.EnableWindow(FALSE);
		m_trafficAlertCfgZone3.EnableWindow(FALSE);
		m_trafficAlertCfgZone4.EnableWindow(FALSE);
		m_trafficAlertCfgZone5.EnableWindow(FALSE);
		m_trafficAlertCfgZone6.EnableWindow(FALSE);
		m_trafficAlertCfgEAC50.SetCheck(1);
		m_trafficAlertCfgEAC51.SetCheck(1);
		m_trafficAlertCfgEAC52.SetCheck(1);
		m_trafficAlertCfgEAC53.SetCheck(1);
		m_trafficAlertCfgEAC54.SetCheck(1);
		m_trafficAlertCfgEAC55.SetCheck(1);
		m_trafficAlertCfgEAC56.SetCheck(1);
		m_trafficAlertCfgEAC57.SetCheck(1);
		m_trafficAlertCfgEAC58.SetCheck(1);
		m_trafficAlertCfgEAC59.SetCheck(1);

		m_trafficAlertCfgEAC50.EnableWindow(FALSE);
		m_trafficAlertCfgEAC51.EnableWindow(FALSE);
		m_trafficAlertCfgEAC52.EnableWindow(FALSE);
		m_trafficAlertCfgEAC53.EnableWindow(FALSE);
		m_trafficAlertCfgEAC54.EnableWindow(FALSE);
		m_trafficAlertCfgEAC55.EnableWindow(FALSE);
		m_trafficAlertCfgEAC56.EnableWindow(FALSE);
		m_trafficAlertCfgEAC57.EnableWindow(FALSE);
		m_trafficAlertCfgEAC58.EnableWindow(FALSE);
		m_trafficAlertCfgEAC59.EnableWindow(FALSE);
		
	}
	else
	{
		m_trafficAlertCfgZone1.SetCheck(0);      
		m_trafficAlertCfgZone2.SetCheck(0);
		m_trafficAlertCfgZone3.SetCheck(0);
		m_trafficAlertCfgZone4.SetCheck(0);
		m_trafficAlertCfgZone5.SetCheck(0);
		m_trafficAlertCfgZone6.SetCheck(0);
		m_trafficAlertCfgTunnel.SetCheck(0);
		m_trafficAlertCfgZoneFCT.SetCheck(0);                         
		m_trafficAlertCfgZoneWVT.SetCheck(0);				//WangDa added for WVT version
		m_trafficAlertCfgZoneSGT.SetCheck(0);				//Zhenbiao added for SGT version
		
		m_trafficAlertCfgTunnel.EnableWindow(TRUE);
		m_trafficAlertCfgZoneFCT.EnableWindow(TRUE);                  
		m_trafficAlertCfgZoneWVT.EnableWindow(TRUE);		//WangDa added for WVT version
		m_trafficAlertCfgZoneSGT.EnableWindow(TRUE);		//Zhenbiao added for SGT version
		m_trafficAlertCfgZone1.EnableWindow(TRUE);
		m_trafficAlertCfgZone2.EnableWindow(TRUE);
		m_trafficAlertCfgZone3.EnableWindow(TRUE);
		m_trafficAlertCfgZone4.EnableWindow(TRUE);
		m_trafficAlertCfgZone5.EnableWindow(TRUE);
		m_trafficAlertCfgZone6.EnableWindow(TRUE);

		m_trafficAlertCfgEAC50.SetCheck(0);
		m_trafficAlertCfgEAC51.SetCheck(0);
		m_trafficAlertCfgEAC52.SetCheck(0);
		m_trafficAlertCfgEAC53.SetCheck(0);
		m_trafficAlertCfgEAC54.SetCheck(0);
		m_trafficAlertCfgEAC55.SetCheck(0);
		m_trafficAlertCfgEAC56.SetCheck(0);
		m_trafficAlertCfgEAC57.SetCheck(0);
		m_trafficAlertCfgEAC58.SetCheck(0);
		m_trafficAlertCfgEAC59.SetCheck(0);
		
		m_trafficAlertCfgEAC50.EnableWindow(TRUE);
		m_trafficAlertCfgEAC51.EnableWindow(TRUE);
		m_trafficAlertCfgEAC52.EnableWindow(TRUE);
		m_trafficAlertCfgEAC53.EnableWindow(TRUE);
		m_trafficAlertCfgEAC54.EnableWindow(TRUE);
		m_trafficAlertCfgEAC55.EnableWindow(TRUE);
		m_trafficAlertCfgEAC56.EnableWindow(TRUE);
		m_trafficAlertCfgEAC57.EnableWindow(TRUE);
		m_trafficAlertCfgEAC58.EnableWindow(TRUE);
		m_trafficAlertCfgEAC59.EnableWindow(TRUE);
	}
}

void CTrafficAlertCfgDlg::CheckEACHandler()
{

}

void CTrafficAlertCfgDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CTrafficAlertCfgDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

