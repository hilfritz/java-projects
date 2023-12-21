// EquipCtrlSubDlg.cpp : implementation file
//
/******************************************************************************************/
/* 								 EquipCtrlSubDlg.cpp 									  */
/*----------------------------------------------------------------------------------------*/
/*	This class is to implement Equipment control Sub Dialog								  */
/*----------------------------------------------------------------------------------------*/
/* Authors : Zhouliang                                                                    */
/* Modified: Wang Da																	  */
/* Created :																			  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "EquipCtrlSubDlg.h"
#include "MainFrm.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log; 

/////////////////////////////////////////////////////////////////////////////
// CEquipCtrlSubDlg dialog
CArray<CEquipCtrlSubDlg::PPCmdList, CEquipCtrlSubDlg::PPCmdList> CEquipCtrlSubDlg::ppCmdList;
CString CEquipCtrlSubDlg::sCommandID; //unique sCommandID
CString CEquipCtrlSubDlg::sAbbreveName;
CArray<CEquipCtrlSubDlg::CmdReplyList, CEquipCtrlSubDlg::CmdReplyList> CEquipCtrlSubDlg::cmdReplyList;

	CEquipCtrlSubDlg::CEquipCtrlSubDlg(CWnd* pParent /*=NULL*/)
: CControllableDialog(CEquipCtrlSubDlg::IDD, pParent)
{
	//	m_BlankDlg= new CControllableDialog(pParent);
	//{{AFX_DATA_INIT(CEquipCtrlSubDlg)
	// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	strDialogName = "" ;
	bIsIP = false;
	InitArray();
}

void CEquipCtrlSubDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEquipCtrlSubDlg)
	DDX_Control(pDX, IDC_TAB, m_TabCtl);
	//}}AFX_DATA_MAP
}

void CEquipCtrlSubDlg::InitResponseDialog(CControllableDialog *pDlg)
{
	for (int i=0; i<iTotalEquipmentCtl; i++)
		stEquipmentCtl[i].pWnd->InitResponseDialog(pDlg);
}

BEGIN_MESSAGE_MAP(CEquipCtrlSubDlg, CDialog)
	//{{AFX_MSG_MAP(CEquipCtrlSubDlg)
ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CEquipCtrlSubDlg message handlers

void CEquipCtrlSubDlg::InitArray()
{
	ST_Equipment_Control item;

	/*---------------------------------EMAS----------------------------------------*/
	// Not inside tree list
	item.sName=_T("Blank");
	item.sAbbrevName = _T("Blank");
	item.pWnd=&m_BlankDlg;
	item.iContolDlgID=IDD_DLG_BLANK;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T(""));
	stEquipmentCtl.Add(item);

// 	item.sName=_T("TID");
// 	item.sAbbrevName =_T("VMS");
// 	item.pWnd=&m_TIDCtrlDlg;
// 	item.iContolDlgID=IDD_DLG_TID_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("EMAS"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);
// 
// 	item.sName=_T("TMD");
// 	item.sAbbrevName =_T("TMD");
// 	item.pWnd=&m_TMDCtrlDlg;
// 	item.iContolDlgID=IDD_DLG_TMD_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("EMAS"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);
// 
// 	item.sName=_T("TED");
// 	item.sAbbrevName =  _T("TED");
// 	item.pWnd=&m_TEDCtrlDlg;
// 	item.iContolDlgID=IDD_DLG_TED_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("EMAS"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);
// 
// 	item.sName=_T("TTD");
// 	item.sAbbrevName = _T("TTD");
// 	item.pWnd=&m_TTDCtrlDlg;
// 	item.iContolDlgID=IDD_DLG_TTD_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("EMAS"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);
// 
// 	item.sName=_T("TSD");
// 	item.sAbbrevName =_T("ASI");
// 	item.pWnd=&m_TSDCtrlDlg;
// 	item.iContolDlgID=IDD_DLG_TSD_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("EMAS"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);

	item.sName=_T("TIP");
	item.sAbbrevName =_T("TIP");
	item.pWnd=&m_TIPCtrlDlg;
	item.iContolDlgID=IDD_DLG_TIP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("VMS (Full Graphic)"));
	stEquipmentCtl.Add(item);

	item.sName=_T("TEP");
	item.sAbbrevName =_T("TEP");
	item.pWnd=&m_TEPCtrlDlg;
	item.iContolDlgID=IDD_DLG_TEP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("VMS (Full Graphic)"));
	stEquipmentCtl.Add(item);

	item.sName=_T("TTP");
	item.sAbbrevName =_T("TTP");
	item.pWnd=&m_TTPCtrlDlg;
	item.iContolDlgID=IDD_DLG_TTP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("VMS (Full Graphic)"));
	stEquipmentCtl.Add(item);

	item.sName=_T("TSP");
	item.sAbbrevName =_T("TSP");
	item.pWnd=&m_TSPCtrlDlg;
	item.iContolDlgID=IDD_DLG_TSP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("VMS (Full Graphic)"));
	stEquipmentCtl.Add(item);
	
	item.sName=_T("TIC");
	item.sAbbrevName =_T("TIC");
	item.pWnd=&m_TICCtrlDlg;
	item.iContolDlgID=IDD_DLG_TIC_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("VMS (Full Graphic)"));
	stEquipmentCtl.Add(item);

	item.sName=_T("LUS");
	item.sAbbrevName = _T("LUS");
	item.pWnd=&m_LUSControlDlg;
	item.iContolDlgID=IDD_DLG_LUS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("LUS"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("TS");
	item.sAbbrevName =_T("TS");
	item.pWnd=&m_TSControlDlg;
	item.iContolDlgID=IDD_DLG_TS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Jet Fan");
	item.sAbbrevName = _T("JFA");
	item.pWnd=&m_VenJetFanCtlDlg;
	item.iContolDlgID=IDD_DLG_VEN_JETFAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Ventilation"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Tunnel Section");
	item.sAbbrevName = _T("TSF");
	item.pWnd=&m_VenTunnelSectionCtlDlg;
	item.iContolDlgID=IDD_DLG_VEN_LEVEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Ventilation"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Visibility Meter");
	item.sAbbrevName = _T("VIS");
	item.pWnd=&m_VenVisMeterCtlDlg;
	item.iContolDlgID=IDD_DLG_VEN_VIS_METER_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Ventilation"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Air Control");
	item.sAbbrevName = _T("AIR");
	item.pWnd=&m_AirConControlDlg;
	item.iContolDlgID=IDD_DLG_ACON_JET_FAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Photometer");
	item.sAbbrevName = _T("PHO");
	item.pWnd=&m_LightPhotometerCtlDlg;
	item.iContolDlgID=IDD_DLG_LIGHT_PHOTOMETER_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Boost Lighting");
	item.sAbbrevName = _T("BSW");
	item.pWnd=&m_LightBoostCtlDlg;
	item.iContolDlgID=IDD_DLG_LIGHT_BOOST_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName = _T("Boost Light Group");
	item.pWnd = &m_LightBoostGroupCtlDlg;
	item.iContolDlgID = IDD_DLG_LIGHT_BOOST_GROUP;
	item.sAbbrevName = _T("BLG");
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Line Lighting Control North Tunnel");
	item.sAbbrevName = _T("LLN");
	item.pWnd=&m_LightNTunnelCtlDlg;
	item.iContolDlgID=IDD_DLG_LIGHT_LINE_NTUNNEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Line Lighting Control South Tunnel");
	item.sAbbrevName =_T("LLS");
	item.pWnd=&m_LightSTunnelCtlDlg;
	item.iContolDlgID=IDD_DLG_LIGHT_LINE_STUNNEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Strobe Lights");
	item.pWnd=&m_StrobeLightsDlg;
	item.sAbbrevName = _T("");
	item.iContolDlgID=IDD_DLG_STROBE_LIGHTS;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Line Lighting Switching");
	item.sAbbrevName = _T("LSW");
	item.pWnd=&m_LightLineLightSwitchCtlDlg;
	item.iContolDlgID=IDD_DLG_LIGHT_LINE_LSWITCH_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Tunnel Main Pump");
	item.sAbbrevName = _T("TMP");
	item.pWnd=&m_DrainageMainPump;
	item.iContolDlgID=IDD_DLG_DRAINAGE_TUNNEL_MPUMP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Tunnel Main Sump");
	item.sAbbrevName =_T("TMS");
	item.pWnd=&m_DrainageMainSump;
	item.iContolDlgID=IDD_DLG_DRAINAGE_TUNNEL_MSUMP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("De-watering Pump");
	item.sAbbrevName = _T("DWP");
	item.pWnd=&m_DrainageDWPump;
	item.iContolDlgID=IDD_DLG_DRAINAGE_DWPUMP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("De-watering Sump");
	item.sAbbrevName = _T("DWS");
	item.pWnd=&m_DrainageDWSumpCtlDlg;
	item.iContolDlgID=IDD_DLG_DRAINAGE_DWSUMP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Cleaning Pump");
	item.sAbbrevName = _T("CLP");
	item.pWnd=&m_DrainageCPumpCtlDlg;
	item.iContolDlgID=IDD_DLG_DRAINAGE_CPUMP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Cleaning Sump");
	item.sAbbrevName = _T("CLS");
	item.pWnd=&m_DrainageCSumpCtlDlg;
	item.iContolDlgID=IDD_DLG_DRAINAGE_CSUMP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Vehicle Door");
	item.sAbbrevName = _T("VDO");
	item.pWnd=&m_DnSVehicleDoorCtlDlg;
	item.iContolDlgID=IDD_DLG_DnS_VDOOR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Doors and Staircases"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Pedestrian Door");
	item.pWnd=&m_DnSPdsDoorCtlDlg;
	item.sAbbrevName =_T("PDO");
	item.iContolDlgID=IDD_DLG_DnS_PDOOR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Doors and Staircases"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Pressurization Fan");
	item.sAbbrevName = _T("PFA");
	item.pWnd=&m_DnSPressFanCtlDlg;
	item.iContolDlgID=IDD_DLG_DnS_PRESS_FAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Doors and Staircases"));
	stEquipmentCtl.Add(item);

	item.sName=_T("ES Normal Fan");
	item.sAbbrevName = _T("NFA");
	item.pWnd=&m_DnSESFanCtlDlg;
	item.iContolDlgID=IDD_DLG_DnS_ES_FAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Doors and Staircases"));
	stEquipmentCtl.Add(item);

	item.sName=_T("LV MDB Outgoing Feeder");
	item.sAbbrevName = _T("LMO");
	item.pWnd=&m_PowerMDBFeederCtlDlg;
	item.iContolDlgID=IDD_DLG_POWER_MDB_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Power"));
	stEquipmentCtl.Add(item);

	item.sName=_T("LV Diesel Generator");
	item.sAbbrevName = _T("GEN");
	item.pWnd=&m_PowerDieselGeneratorCtlDlg;
	item.iContolDlgID=IDD_DLG_POWER_DIESEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("PMCS"));
	item.aRoots->Add(_T("Power"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Expressway Surveillance");
	item.pWnd=&m_CameraEwaySurveillance;
	item.sAbbrevName = _T("PTZ"); //// version 6.18 include "WEB"
	item.iContolDlgID=IDD_DLG_CAMERA_EXPRESSWAY_SURVEILLANCE;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("Camera"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Expressway Detection");
	item.pWnd=&m_CameraEwayDetection;
	item.sAbbrevName = _T("DET");
	item.iContolDlgID=IDD_DLG_CAMERA_EXPRESSWAY_DETECTION;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("Camera"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("KPE Surveillance");
	item.pWnd=&m_CameraKPESurveillance;
	item.sAbbrevName = _T("CCTC"); //add 2007-09-10 CCTC -> KCM, KPE version by H.B.
	item.iContolDlgID=IDD_DLG_CAMERA_KPE_SURVEILLANCE;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	item.aRoots->Add(_T("Camera"));
	stEquipmentCtl.Add(item);

	item.sName = _T("Strategy Class");
	item.pWnd = &m_StrategyClassDlg;
	item.iContolDlgID = IDD_DLG_STRATEGY_CLASS;
	item.sAbbrevName = _T("STG");
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EMAS"));
	stEquipmentCtl.Add(item);

	/*---------------------------------FCT----------------------------------------*/
	item.sName=_T("FCT TMD");
	item.pWnd=&mSTBVMSControlDlg;
	item.sAbbrevName = _T("FCTTMD");
	item.iContolDlgID=IDD_DLG_ST_BVMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("FCT AVMS");
	item.pWnd=&mSTSVMSControlDlg;
	item.sAbbrevName = _T("FCTAVMS");
	item.iContolDlgID=IDD_DLG_ST_SVMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("NES");
	item.pWnd=&mSTNESControlDlg;
	item.sAbbrevName = _T("FCTNES");
	item.iContolDlgID=IDD_DLG_ST_NES_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("NLTS");
	item.pWnd=&mSTNLTControlDlg;
	item.sAbbrevName = _T("FCTNLTS");
	item.iContolDlgID=IDD_DLG_ST_NLT_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Surveillance Camera");
	item.pWnd=&mSTCameraControlDlg;
	item.sAbbrevName = _T("FCTPTZ");
	item.iContolDlgID=IDD_DLG_ST_CAMERA_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Camera"));
	stEquipmentCtl.Add(item);

	item.sName=_T("LUS");
	item.pWnd=&mSTLUSControlDlg;
	item.sAbbrevName = _T("FCTLUS");
	item.iContolDlgID=IDD_DLG_ST_LUS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("LUS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Jet Fan");
	item.pWnd=&mSTJetFanControlDlg;
	item.sAbbrevName = _T("FCTJFN");
	item.iContolDlgID=IDD_DLG_ST_VEN_JETFAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Jet Fan Group");
	item.pWnd=&mSTJFNGControlDlg;
	item.sAbbrevName = _T("FCTJFNG");
	item.iContolDlgID=IDD_DLG_ST_JFNG_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Beacon Lighting");
	item.pWnd=&mSTBeaconLightingControlDlg;
	item.sAbbrevName = _T("FCTBEA");
	item.iContolDlgID=IDD_DLG_ST_LIGHT_BEACON_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Tunnel Lighting");
	item.pWnd=&mSTTunnelLightingControlDlg;
	item.sAbbrevName = _T("FCTTLS");
	item.iContolDlgID=IDD_DLG_ST_LIGHT_TUNNEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("RBBI");
	item.pWnd=&mSTRBBIControlDlg;
	item.sAbbrevName = _T("FCTRBBI");
	item.iContolDlgID=IDD_DLG_ST_RBBI_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("RBBI"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Air Con");
	item.pWnd=&mSTAirConControlDlg;
	item.sAbbrevName = _T("FCTACM");
	item.iContolDlgID=IDD_DLG_ST_AIRCON_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Fresh Air Fan");
	item.pWnd=&mSTFAFControlDlg;
	item.sAbbrevName = _T("FCTFAF");
	item.iContolDlgID=IDD_DLG_ST_FAF_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Generator");
	item.pWnd=&mSTGenControlDlg;
	item.sAbbrevName = _T("FCTGEN");
	item.iContolDlgID = IDD_DLG_ST_GEN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Power Equipment"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Circuit Breaker");
	item.pWnd=&mSTCBControlDlg;
	item.sAbbrevName = _T("FCTCB");
	item.iContolDlgID = IDD_DLG_ST_CB_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("FCT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);

	/*--------------------------WangDa   For WVT Equipment Control---------------------------*/
	item.sName=_T("WVT EVMS");
	item.pWnd=&m_WVTEVMSCtrlDlg;
	item.sAbbrevName = _T("WVTEVMS");
	item.iContolDlgID=IDD_DLG_ST_EVMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("WVT AVMS");
	item.pWnd=&m_WVTAVMSControlDlg;
	item.sAbbrevName = _T("WVTAVMS");
	item.iContolDlgID=IDD_DLG_WVT_AVMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Traffic Sign");
	item.pWnd=&m_WVTTSControlDlg;
	item.sAbbrevName = _T("WVTTS");
	item.iContolDlgID = IDD_DLG_WVT_TS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Entrance Ramp Barrier Group");
	item.pWnd=&m_WVTERBGControlDlg;
	item.sAbbrevName = _T("WVTERBG");
	item.iContolDlgID = IDD_DLG_WVT_ERBG_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("NES");
	item.pWnd=&mSTCBControlDlg;
	item.sAbbrevName = _T("WVTNES");
	item.iContolDlgID=IDD_DLG_ST_CB_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("NLTS");
	item.pWnd=&mSTCBControlDlg;
	item.sAbbrevName = _T("WVTNLTS");
	item.iContolDlgID=IDD_DLG_ST_CB_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Surveillance Camera");
	item.pWnd=&mSTCameraControlDlg;
	item.sAbbrevName = _T("WVTPTZ");
	item.iContolDlgID=IDD_DLG_ST_CAMERA_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Camera"));
	stEquipmentCtl.Add(item);

	item.sName=_T("LUS");
	item.pWnd=&m_WVTLUSControlDlg;
	item.sAbbrevName = _T("WVTLUS");
	item.iContolDlgID=IDD_DLG_WVT_LUS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("LUS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Jet Fan");
	item.pWnd=&m_WVTJetFanControlDlg;
	item.sAbbrevName = _T("WVTJFN");
	item.iContolDlgID=IDD_DLG_WVT_VEN_JETFAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Jet Fan Group");
	item.pWnd=&m_WVTJFNGControlDlg;
	item.sAbbrevName = _T("WVTJFNG");
	item.iContolDlgID=IDD_DLG_WVT_JFNG_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Logic Sequential Controller");
	item.pWnd=&m_WVTLSCControlDlg;
	item.sAbbrevName = _T("WVTLSC");
	item.iContolDlgID = IDD_DLG_WVT_LSC_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Beacon Lighting");
	item.pWnd=&m_WVTBEAControlDlg;
	item.sAbbrevName = _T("WVTBEA");
	item.iContolDlgID=IDD_DLG_WVT_LIGHT_BEACON_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Tunnel Lighting");
	item.pWnd=&m_WVTTLSControlDlg;
	item.sAbbrevName = _T("WVTTLC");
	item.iContolDlgID=IDD_DLG_WVT_LIGHT_TUNNEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("RBIW");
	item.pWnd=&mSTRBIWControlDlg;
	item.sAbbrevName = _T("WVTRBIW");
	item.iContolDlgID=IDD_DLG_ST_RBIW_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("RBIW"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Air Con");
	item.pWnd=&m_WVTACMControlDlg;
	item.sAbbrevName = _T("WVTACM");
	item.iContolDlgID=IDD_DLG_WVT_AIRCON_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Fresh Air Fan");
	item.pWnd=&m_WVTFAFContrlDlg;
	item.sAbbrevName = _T("WVTFAF");
	item.iContolDlgID=IDD_DLG_WVT_FAF_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);
	
	item.sName=_T("Mechanical Fan");
	item.pWnd=&m_WVTMVFControlDlg;
	item.sAbbrevName = _T("WVTMVF");
	item.iContolDlgID = IDD_DLG_WVT_MVF_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Generator");
	item.pWnd=&m_WVTGENContrlDlg;
	item.sAbbrevName = _T("WVTGEN");
	item.iContolDlgID = IDD_DLG_WVT_GEN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Power Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Fuel Oil Pump");
	item.pWnd=&m_WVTFOPControlDlg;
	item.sAbbrevName = _T("WVTFOP");
	item.iContolDlgID = IDD_DLG_WVT_FOP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Power Equipment"));
	stEquipmentCtl.Add(item);

	// Not inside tree list
	item.sName=_T("Circuit Breaker");
	item.pWnd=&mSTCBControlDlg;
	item.sAbbrevName = _T("WVTCB");
	item.iContolDlgID = IDD_DLG_ST_CB_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Deluge Valve");
	item.pWnd=&m_WVTDSVControlDlg;
	item.sAbbrevName = _T("WVTDSV");
	item.iContolDlgID = IDD_DLG_WVT_DSV_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Deluge Countdown Timer");
	item.pWnd=&m_WVTDCTControlDlg;
	item.sAbbrevName = _T("WVTDCT");
	item.iContolDlgID = IDD_DLG_WVT_DCT_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Door Opening Parameter");
	item.pWnd=&m_WVTDRTMControlDlg;
	item.sAbbrevName = _T("WVTDRTM");
	item.iContolDlgID = IDD_DLG_WVT_DRTM_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Waste Water Drainage Flood Sensor");
	item.pWnd=&m_WVTWWFLControlDlg;
	item.sAbbrevName = _T("WVTWWFL");
	item.iContolDlgID = IDD_DLG_WVT_WWFL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Intrusion Alarm System Camera");
	item.pWnd=&m_WVTIASCControlDlg;
	item.sAbbrevName = _T("WVTIASC");
	item.iContolDlgID = IDD_DLG_WVT_IASC_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("ITPMS Niche Door ");
	item.pWnd=&m_WVTITDRControlDlg;
	item.sAbbrevName = _T("WVTITDR");
	item.iContolDlgID = IDD_DLG_WVT_ITDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Electrical Niche Door");
	item.pWnd=&m_WVTELDRControlDlg;
	item.sAbbrevName = _T("WVTELDR");
	item.iContolDlgID = IDD_DLG_WVT_ELDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Fire Extinguisher / ETS Door");
	item.pWnd=&m_WVTFEDRControlDlg;
	item.sAbbrevName = _T("WVTFEDR");
	item.iContolDlgID = IDD_DLG_WVT_FEDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("FB Door");
	item.pWnd=&m_WVTDORControlDlg;
	item.sAbbrevName = _T("WVTDOR");
	item.iContolDlgID = IDD_DLG_WVT_DOR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("WVT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	/*--------------------------Zhenbiao For SGT Equipment Control---------------------------*/
	//VMS
// 	item.sName=_T("SGT EVMS");
// 	item.pWnd=&m_SGTEVMSControlDlg;
// 	item.sAbbrevName = _T("SGTEVMS");
// 	item.iContolDlgID=IDD_DLG_SGT_EVMS_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("SGT"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);

// 	item.sName=_T("SGT EVMS");
// 	item.pWnd=&m_SGTColorEVMSControlDlg;
// 	item.sAbbrevName = _T("SGTEVMS");
// 	item.iContolDlgID=IDD_DLG_ST_COLOR_EVMS_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("SGT"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);

	item.sName=_T("SGT EVMS");
	item.pWnd=&m_STColorEVMSCtlDlg;
	item.sAbbrevName = _T("SGTEVMS");
	item.iContolDlgID=IDD_DLG_ST_COLOR_VMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);
	
// 	item.sName=_T("SGT AVMS");
// 	item.pWnd=&m_SGTAVMSControlDlg;
// 	item.sAbbrevName = _T("SGTAVMS");
// 	item.iContolDlgID=IDD_DLG_SGT_AVMS_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("SGT"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);

// 	item.sName=_T("SGT AVMS");
// 	item.pWnd=&m_SGTColorAVMSControlDlg;
// 	item.sAbbrevName = _T("SGTAVMS");
// 	item.iContolDlgID=IDD_DLG_ST_COLOR_AVMS_CTL;
// 	item.aRoots = new CStringArray();
// 	item.aRoots->Add(_T("SGT"));
// 	item.aRoots->Add(_T("VMS"));
// 	stEquipmentCtl.Add(item);

	item.sName=_T("SGT AVMS");
	item.pWnd=&m_STColorAVMSCtlDlg;
	item.sAbbrevName = _T("SGTAVMS");
	item.iContolDlgID=IDD_DLG_ST_COLOR_VMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Traffic Signal");
	item.pWnd=&m_SGTTSControlDlg;
	item.sAbbrevName = _T("SGTTS");
	item.iContolDlgID=IDD_DLG_SGT_TS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);
	
	item.sName=_T("Entrance Ramp Barrier Group");
	item.pWnd=&m_SGTERBGControlDlg;
	item.sAbbrevName = _T("SGTERBG");
	item.iContolDlgID=IDD_DLG_SGT_ERBG_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);
	
	//LUS
	item.sName=_T("LUS");
	item.pWnd=&m_SGTLUSControlDlg;
	item.sAbbrevName = _T("SGTLUS");
	item.iContolDlgID=IDD_DLG_SGT_LUS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("LUS"));
	stEquipmentCtl.Add(item);
	
	//Jet Fan
	item.sName=_T("Jet Fan");
	item.pWnd=&m_SGTJetFanControlDlg;
	item.sAbbrevName = _T("SGTJFN");
	item.iContolDlgID=IDD_DLG_SGT_VEN_JETFAN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);
	
	item.sName=_T("Jet Fan Group");
	item.pWnd=&m_SGTJFNGControlDlg;
	item.sAbbrevName = _T("SGTJFNG");
	item.iContolDlgID=IDD_DLG_SGT_JFNG_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Logic Sequential Controller");
	item.pWnd=&m_SGTLSCControlDlg;
	item.sAbbrevName = _T("SGTLSC");
	item.iContolDlgID=IDD_DLG_SGT_LSC_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Jet Fan"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Tunnel Lighting");
	item.pWnd=&m_SGTTLSControlDlg;
	item.sAbbrevName = _T("SGTTLC");
	item.iContolDlgID=IDD_DLG_SGT_LIGHT_TUNNEL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Beacon Lighting");
	item.pWnd=&m_SGTBEAControlDlg;
	item.sAbbrevName = _T("SGTBEA");
	item.iContolDlgID=IDD_DLG_SGT_LIGHT_BEACON_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Strobe Light");
	item.pWnd=&m_SGTSTEControlDlg;
	item.sAbbrevName = _T("SGTSTE");
	item.iContolDlgID=IDD_DLG_SGT_STE_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Lighting"));
	stEquipmentCtl.Add(item);

	//SGT RBBI
	item.sName=_T("RBBI");
	item.pWnd=&m_SGTRBIWControlDlg;
	item.sAbbrevName = _T("SGTRBBI");
	item.iContolDlgID=IDD_DLG_SGT_RBIW_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("RBBI"));
	stEquipmentCtl.Add(item);

	//Air Equipment
	item.sName=_T("Air Con");
	item.pWnd=&m_SGTACMControlDlg;
	item.sAbbrevName = _T("SGTACM");
	item.iContolDlgID=IDD_DLG_SGT_AIRCON_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Fresh Air Fan");
	item.pWnd=&m_SGTFAFControlDlg;
	item.sAbbrevName = _T("SGTFAF");
	item.iContolDlgID=IDD_DLG_SGT_FAF_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Mechanical Fan");
	item.pWnd=&m_SGTMVFControlDlg;
	item.sAbbrevName = _T("SGTMVF");
	item.iContolDlgID = IDD_DLG_SGT_MVF_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	item.sName=_T("ECS Calendar");
	item.pWnd=&m_SGTCALControlDlg;
	item.sAbbrevName = _T("SGTCAL");
	item.iContolDlgID = IDD_DLG_SGT_CAL_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Air Equipment"));
	stEquipmentCtl.Add(item);

	//Power Equipment
	item.sName=_T("Generator");
	item.pWnd=&m_SGTGENControlDlg;
	item.sAbbrevName = _T("SGTGEN");
	item.iContolDlgID = IDD_DLG_SGT_GEN_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Power Equipment"));
	stEquipmentCtl.Add(item);
	
	item.sName=_T("Fuel Oil Pump");
	item.pWnd=&m_SGTFOPControlDlg;
	item.sAbbrevName = _T("SGTFOP");
	item.iContolDlgID = IDD_DLG_SGT_FOP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Power Equipment"));
	stEquipmentCtl.Add(item);

	//Fire Protection
	item.sName=_T("Deluge Valve");
	item.pWnd=&m_SGTDSVControlDlg;
	item.sAbbrevName = _T("SGTDSV");
	item.iContolDlgID = IDD_DLG_SGT_DSV_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);
	
	item.sName=_T("Door Opening Parameter");
	item.pWnd=&m_SGTDRTMControlDlg;
	item.sAbbrevName = _T("SGTDRTM");
	item.iContolDlgID = IDD_DLG_SGT_DRTM_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Fire Protection"));
	stEquipmentCtl.Add(item);

	//Drainage
	item.sName=_T("Waste Water Control Panel");
	item.pWnd=&m_SGTWWCPControlDlg;
	item.sAbbrevName = _T("SGTWWCP");
	item.iContolDlgID = IDD_DLG_SGT_WWCP_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Drainage"));
	stEquipmentCtl.Add(item);

	//Intrusion Detection
	item.sName=_T("Intrusion Alarm System Camera");
	item.pWnd=&m_SGTIASCControlDlg;
	item.sAbbrevName = _T("SGTIASC");
	item.iContolDlgID = IDD_DLG_SGT_IASC_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("ITPMS Niche Door");
	item.pWnd=&m_SGTITDRControlDlg;
	item.sAbbrevName = _T("SGTITDR");
	item.iContolDlgID = IDD_DLG_SGT_ITDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Electrical Niche Door");
	item.pWnd=&m_SGTELDRControlDlg;
	item.sAbbrevName = _T("SGTELDR");
	item.iContolDlgID = IDD_DLG_SGT_ELDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Drainage Niche Door");
	item.pWnd=&m_SGTDDRControlDlg;
	item.sAbbrevName = _T("SGTDDR");
	item.iContolDlgID = IDD_DLG_SGT_DDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Fire Extinguisher/ETS Door");
	item.pWnd=&m_SGTFEDRControlDlg;
	item.sAbbrevName = _T("SGTFEDR");
	item.iContolDlgID = IDD_DLG_SGT_FEDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("FB Door");
	item.pWnd=&m_SGTDORControlDlg;
	item.sAbbrevName = _T("SGTDOR");
	item.iContolDlgID = IDD_DLG_SGT_DOR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	item.sName=_T("Emergency Escape Staircase Door");
	item.pWnd=&m_SGTEDRControlDlg;
	item.sAbbrevName = _T("SGTEDR");
	item.iContolDlgID = IDD_DLG_SGT_EDR_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("SGT"));
	item.aRoots->Add(_T("Intrusion Detection"));
	stEquipmentCtl.Add(item);

	/*-------------------------------EA------------------------*/
	item.sName = _T("RVMS");
	item.pWnd=&m_RVMSCtrlDlg;
	item.sAbbrevName = _T("RVMS");
	item.iContolDlgID = IDD_DLG_RVMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EA"));
	item.aRoots->Add(_T("AVMS"));
	stEquipmentCtl.Add(item);

	item.sName = _T("CVMS");
	item.pWnd=&m_CVMSCtrlDlg;
	item.sAbbrevName = _T("CVMS");
	item.iContolDlgID = IDD_DLG_CVMS_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("EA"));
	item.aRoots->Add(_T("AVMS"));
	stEquipmentCtl.Add(item);

	/*-------------------------------PGS------------------------*/
	item.sName = _T("VMS1");
	item.pWnd=&m_VMS1CtrlDlg;
	item.sAbbrevName = _T("VMS1");
	item.iContolDlgID = IDD_DLG_VMS1_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("PGS"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	item.sName = _T("VMS2");
	item.pWnd=&m_VMS2CtrlDlg;
	item.sAbbrevName = _T("VMS2");
	item.iContolDlgID = IDD_DLG_VMS2_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("PGS"));
	item.aRoots->Add(_T("VMS"));
	stEquipmentCtl.Add(item);

	/*-------------------------------Monitor------------------------*/
	item.sName = _T("Monitor");
	item.pWnd = &m_MonitorDlg;
	item.iContolDlgID = IDD_DLG_MONITOR;
	item.sAbbrevName = _T("MON");
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("Monitor"));
	stEquipmentCtl.Add(item);

	/*-------------------------------Junction------------------------*/
	item.sName=_T("Junction Surveillance");
	item.sAbbrevName = "JCM";
	item.pWnd=&m_CameraCtlDlg1;
	item.iContolDlgID=IDD_DLG_CAMERA_CTL;
	item.aRoots = new CStringArray();
	item.aRoots->Add(_T("Junction"));
	stEquipmentCtl.Add(item);
	
	aItemHidden.RemoveAll();
	aItemHidden.Add(_T(""));
	aItemHidden.Add(_T("Blank"));
	aItemHidden.Add(_T("TS"));
	aItemHidden.Add(_T("PTZ"));
	aItemHidden.Add(_T("DET"));
	aItemHidden.Add(_T("FCTPTZ"));
	aItemHidden.Add(_T("FCTCB"));
	aItemHidden.Add(_T("CCTC"));
	aItemHidden.Add(_T("WVTNES"));
	aItemHidden.Add(_T("WVTNLTS"));
	aItemHidden.Add(_T("WVTPTZ"));
	aItemHidden.Add(_T("WVTCB"));
	
	Log.TraceFormat("CEquipCtrlSubDlg::InitArray()",
		"Equipment control list count - [%d], hidden list count - [%d]",
		iTotalEquipmentCtl, aItemHidden.GetSize());
}

void CEquipCtrlSubDlg::InsertTab(CString sITSID, CString sName)
{
	Log.TraceFormat("CEquipCtrlSubDlg::InsertTab()", "start. ITSID - [%s], Name - [%s]", sITSID, sName);

	RECT rc, rc2;
	m_TabCtl.GetWindowRect(&rc);
	this->GetWindowRect(&rc2);

	CPoint point;
	point.x = rc.left - rc2.left;
	point.y = rc.top - rc2.top;
	m_TabCtl.SetTopLeftCorner(point);

	BOOL result = FALSE;
	for (int i=0; i<iTotalEquipmentCtl; i++)
	{
		if (sITSID.CompareNoCase(stEquipmentCtl[i].sITSID) == 0
			&& sName.CompareNoCase(stEquipmentCtl[i].sName) == 0)
		{
			if (result == FALSE)
			{
				stEquipmentCtl[i].pWnd->Create(stEquipmentCtl[i].iContolDlgID,this);
				m_TabCtl.AddTab(stEquipmentCtl[i].pWnd, stEquipmentCtl[i].sITSID + stEquipmentCtl[i].sName, i);
				m_TabCtl.SelectTabByName(sITSID + sName);
				result = TRUE;
			}
			else
			{
				Log.WarningFormat("CEquipCtrlSubDlg::InsertTab", "Duplicate equipment control record found. ITSID - [%s], Name - [%s], Index - [%d]", sITSID, sName, i);
			}
		}
	}

	if (result == FALSE)
	{
		Log.ErrorFormat("CEquipCtrlSubDlg::InsertTab()", "No equipment control record found for ITSID - [%s], Name - [%s]", sITSID, sName);
	}

	Log.Trace("CEquipCtrlSubDlg::InsertTab()", "End init control sub tab.");
}

void CEquipCtrlSubDlg::InitTab()
{
	Log.Trace("CEquipCtrlSubDlg::InitTab()", "Start init control sub tab.");
	
	RECT rc, rc2;
	m_TabCtl.GetWindowRect(&rc);
	this->GetWindowRect(&rc2);

	CPoint point;
	point.x = rc.left - rc2.left;
	point.y = rc.top - rc2.top;
	m_TabCtl.SetTopLeftCorner(point);
	
	
	if (!strDialogName.IsEmpty())
	{
		for (int i=0; i<iTotalEquipmentCtl; i++)
		{
			if (strDialogName == stEquipmentCtl[i].sAbbrevName)
			{
				stEquipmentCtl[i].pWnd->Create(stEquipmentCtl[i].iContolDlgID,this);
				m_TabCtl.AddTab(stEquipmentCtl[i].pWnd,stEquipmentCtl[i].sITSID + stEquipmentCtl[i].sName, 0);
				log.InsertLog("Tab Added for Equipment Control","Equipment = ",stEquipmentCtl[i].sName);
				m_TabCtl.SelectTab(0);
				break;
			}
		}
	}
	
	Log.Trace("CEquipCtrlSubDlg::InitTab()", "End init control sub tab.");
}

BOOL CEquipCtrlSubDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();

	InitTab();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CEquipCtrlSubDlg::DoAction(CString sType, CString sCommand)
{
	//Log.Trace("CEquipCtrlSubDlg::DoAction", "Type - [%s], Command - [%s]", sType, sCommand);
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString sCmd;

	if(sType.Compare("ImplementViewOnly") == 0
		||sType.Compare("PPViewEdit") == 0
		|| sType.Compare("GIS_EC") == 0
		|| sType.Compare("ReSendCommand") == 0)
	{
		for (int i=0; i<iTotalEquipmentCtl; i++)
		{
			int nPos = sCommand.Find("|");
			sCmd = sCommand.Left(nPos);
			sEqtID = sCommand.Right(sCommand.GetLength()-nPos-1);

			if ((sCmd.CompareNoCase(stEquipmentCtl[i].sAbbrevName) == 0)
				|| (sCmd.CompareNoCase(stEquipmentCtl[i].sName) == 0))
			{
				stEquipmentCtl[i].pWnd->DoAction(sType,sEqtID);
				stEquipmentCtl[i].pWnd->bAddEquipPPlan = TRUE;
				break;
			}
		}
	}
	else
	{
		CString sCaption = m_TabCtl.GetSelectedTabName();
		for (int i=0; i<iTotalEquipmentCtl; i++)
		{
			if (sCaption.CompareNoCase(stEquipmentCtl[i].sITSID + stEquipmentCtl[i].sName) == 0)
			{
				stEquipmentCtl[i].pWnd->DoAction(sType, sCommand);
				if (pFrame->m_Globe.bAddPrePlan)
				{
					stEquipmentCtl[i].pWnd->bAddEquipPPlan = TRUE;
				}
				else
				{
					stEquipmentCtl[i].pWnd->bAddEquipPPlan = FALSE;
				}

				break;
			}
		}
	}

	CEquipControlAllDlg *pParentWnd = (CEquipControlAllDlg*)this->GetParent();

	if(sType.Compare("Lock") == 0) {
		pParentWnd->DoAction(sType, sCommand);
	}

	if(sType.Compare("Unlock") == 0) {
		pParentWnd->DoAction(sType, sCommand);
	}

	if(sType.Compare("TunnelBox") == 0) {
		pParentWnd->DoAction(sType, sCommand);
	}
}

void CEquipCtrlSubDlg::InitDialogString(CString str)
{
	log.InsertLog(str,str,str);
	strDialogName = str;
}

void CEquipCtrlSubDlg::SendReplyMsg(const char *CmdID, long ReplyCode)
{
	log.MessageFormat("CEquipCtrlSubDlg::SendReplyMsg()", "start. CmdID - [%s],  ReplyCode - [%s]", CString(CmdID), StringUtil::toString(ReplyCode));
	CString sReplyCode;
	sReplyCode.Format("%d", ReplyCode);
	int nSize(-1);

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	nSize = cmdReplyList.GetSize();

	CStringArray aReplyList;
	CString sReplyList;
	for (int k = 0; k < CEquipCtrlSubDlg::cmdReplyList.GetSize(); k++)
	{
		aReplyList.Add(cmdReplyList[k].sCommandID + ", " + cmdReplyList[k].sAbbreveName);
	}

	StringUtil::Join(sReplyList, '\n', aReplyList);
	log.TraceFormat("CEquipCtrlSubDlg::SendReplyMsg", "Reply list:\n%s", sReplyList);

	for (int m=0;m<nSize;m++)
	{
		if (cmdReplyList[m].sCommandID == CmdID)
		{
			for (int i=0; i<iTotalEquipmentCtl; i++)
			{
				if (stEquipmentCtl[i].sAbbrevName.CompareNoCase(cmdReplyList[m].sAbbreveName) == 0)
				{
					stEquipmentCtl[i].pWnd->DoAction("Command Reply",
							cmdReplyList[m].sEqtID + "|" +
							cmdReplyList[m].sControlType + "|" + sReplyCode);
					log.MessageFormat(
						"CEquipCtrlSubDlg::SendReplyMsg()",
						"Command - [%s], Reply code - [%s]",
						cmdReplyList[m].sCommandID,
						sReplyCode);

					break;
				}
			}
			break;
		}
	}
	log.Message("CEquipCtrlSubDlg::SendReplyMsg()", "end.");
}

void CEquipCtrlSubDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

void CEquipCtrlSubDlg::SetIP(bool bIP)
{
	bIsIP = bIP;
}

bool CEquipCtrlSubDlg::IsIP()
{
	return bIsIP;
}

bool CEquipCtrlSubDlg::IsRequired(CString sAbbrevName)
{
	bool bRes(false);
	if (sAbbrevName.CompareNoCase("VMS") == 0)
		bRes = true;
	if (sAbbrevName.CompareNoCase("TED") == 0)
		bRes = true;
	if (sAbbrevName.CompareNoCase("TMD") == 0)
		bRes = true;
	if (sAbbrevName.CompareNoCase("ASI") == 0)
		bRes = true;
	if (sAbbrevName.CompareNoCase("TTD") == 0)
		bRes = true;
	if (sAbbrevName.CompareNoCase("LUS") == 0)
		bRes = true;
	if (sAbbrevName.CompareNoCase("Blank") == 0)
		bRes = true;

	return bRes;
}

bool CEquipCtrlSubDlg::IsVisible(ST_Equipment_Control item)
{
	int iSize = aItemHidden.GetSize();
	for (int i = 0; i < iSize; i++)
	{
		if (item.sAbbrevName.Compare(aItemHidden.GetAt(i)) == 0)
		{
			return false;
		}
	}

	return true;
}

int CEquipCtrlSubDlg::GetEquipmentCtlCount()
{
	return stEquipmentCtl.GetSize();
}
