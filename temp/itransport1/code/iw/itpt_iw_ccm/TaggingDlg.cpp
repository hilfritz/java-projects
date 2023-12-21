// ------------------------------------------------------------------------- //
// File: TaggingDlg.cpp
//
// Objective: Visual C++ CTaggedEquipmentDlg class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : ZhuoLiang, KokWee
//            Yang xiaobo 01/10/2005
//			  Wang Da(Steria Asia Pte Ltd --- For WVT version)
//			  Zhenbiao(Steria Asia Pte Ltd ---For SGT version)
// Remarks	: This class is to implement EMAS equipment tagging functionalities for IW
// ------------------------------------------------------------------------- //
#include "stdafx.h"
#include "iw.h"
#include "TaggingDlg.h"
#include "ITSEquipCtrl.h"

#include "MainFrm.h"			//*YL*
#include "TaggedEquipmentDlg.h"	//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTaggingDlg dialog

/*******************************************************************************/
/*                                 Constructor                                 */
/*******************************************************************************/
CTaggingDlg::CTaggingDlg(CWnd* pParent /*=NULL*/)
: CControllableDialog(CTaggingDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTaggingDlg)
	m_Comment = _T("");
	m_sEditComment = _T("");
	//}}AFX_DATA_INIT

	// Initialise value
	m_TaggingMode="";
	sITS_ID ="";
	m_equipType = "";
	InitArray();
}

void CTaggingDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTaggingDlg)
	DDX_Control(pDX, IDC_EDIT_COMMENT, m_cEditComment);
	DDX_Control(pDX, IDC_CDG_RES, m_cCDGRes);
	DDX_Control(pDX, IDC_TAGCHANGE_APPLY, m_TagChangeApply);
	DDX_Control(pDX, IDC_TAGEQT_TREE, m_SelectTree);
	DDX_Control(pDX, IDC_TAGEQT_LIST, m_TaggingList);
	DDX_Text(pDX, IDC_TAGGINGCOMMENT_EDIT, m_Comment);
	DDX_Text(pDX, IDC_EDIT_COMMENT, m_sEditComment);
	DDV_MaxChars(pDX, m_sEditComment, 128);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTaggingDlg, CDialog)
	//{{AFX_MSG_MAP(CTaggingDlg)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TAGEQT_TREE, OnSelChangedTagEqt)
	ON_BN_CLICKED(IDC_TAGMODE1_RADIO, OnTagMode1Radio)
	ON_BN_CLICKED(IDC_TAGMODE2_RADIO, OnTagMode2Radio)
	ON_BN_CLICKED(IDC_TAGMODE3_RADIO, OnTagMode3Radio)
	ON_NOTIFY(NM_CLICK, IDC_TAGEQT_LIST, OnClickTagEqtList)
	ON_BN_CLICKED(IDC_TAGCHANGE_APPLY, OnTagChangeApply)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_TAGEQT_LIST, OnItemchangedTageqtList)
	ON_NOTIFY(LVN_KEYDOWN, IDC_TAGEQT_LIST, OnKeydownTageqtList)
	ON_BN_CLICKED(IDC_BTN_TAGGED_EQUIPMENT, OnBtnTaggedEquipment)
	ON_WM_SYSCOMMAND()
ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CTaggingDlg message handlers

	/******************************************************************************************/
	/* 										OnInitDialog									  */
	/*----------------------------------------------------------------------------------------*/
	/*				Set the necessary parameter before the dialog is displayed				  */
	/******************************************************************************************/
BOOL CTaggingDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();	//*YL*

	// Setting up the tree control object
	InitTree();

	// Setting the header for the list control object
	m_TaggingList.SetGridLines(TRUE);

	m_TaggingList.SetHeadings(_T("ID, 100; Name, 100; Tagging Mode, 300"));

	pTagModeButtion1 = (CButton*) GetDlgItem(IDC_TAGMODE1_RADIO);
	pTagModeButtion2 = (CButton*) GetDlgItem(IDC_TAGMODE2_RADIO);
	pTagModeButtion3 = (CButton*) GetDlgItem(IDC_TAGMODE3_RADIO);

	//	LoadEwayList();
	ClearDisplay();
	bKeyMove = FALSE;

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 										InitArray										  */
/*----------------------------------------------------------------------------------------*/
/* Specified the equipment that will be used for tagging in the array for tree control    */
/* object 																				  */
/******************************************************************************************/
void CTaggingDlg::InitArray()
{
	CFunctionControl func_ctl;			//WangDa added for TT172
	//**************** Description *****************
	//VEN
	stTaggingCtl[TAG_PMCS_VEN_TITLE].sDesc = _T("Ventilation");
	stTaggingCtl[TAG_PMCS_VEN_START].sDesc = _T("Jet Fan");
	stTaggingCtl[TAG_PMCS_VEN_START+1].sDesc = _T("Tunnel Section");
	stTaggingCtl[TAG_PMCS_VEN_START+2].sDesc = _T("Anemometer");
	stTaggingCtl[TAG_PMCS_VEN_START+3].sDesc = _T("Carbon Monoxide Meter (Internal)");
	stTaggingCtl[TAG_PMCS_VEN_START+4].sDesc = _T("Carbon Monoxide Meter (External)");
	stTaggingCtl[TAG_PMCS_VEN_START+5].sDesc = _T("Visibility Meter");
	stTaggingCtl[TAG_PMCS_VEN_START+6].sDesc = _T("Fan Panel Power");
	stTaggingCtl[TAG_PMCS_VEN_START+7].sDesc = _T("Fan Panel Emergency");

	//AIR CON
	stTaggingCtl[TAG_PMCS_AIRCON_TITLE].sDesc = _T("Air Con");
	stTaggingCtl[TAG_PMCS_AIRCON_START].sDesc = _T("Split Air Con");
	stTaggingCtl[TAG_PMCS_AIRCON_START+1].sDesc = _T("Room Temperature");

	//Lighting
	stTaggingCtl[TAG_PMCS_LIGHTING_TITLE].sDesc = _T("Lighting");
	stTaggingCtl[TAG_PMCS_LIGHTING_START].sDesc = _T("Photometer and Boost Lighting");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+1].sDesc = _T("Boost Lighting Switching Unit");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+2].sDesc = _T("Boost Lighting Group of a Switching Unit ");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+3].sDesc = _T("Lighting Panel");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+4].sDesc = _T("Line Lighting Control for North tunnel");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+5].sDesc = _T("Line Lighting Control for South tunnel");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+6].sDesc = _T("Line Lighting Switching");

	//Drainage
	stTaggingCtl[TAG_PMCS_DRAINAGE_TITLE].sDesc = _T("Drainage");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START].sDesc = _T("Tunnel Main Pump");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+1].sDesc = _T("Tunnel Main Sump");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+2].sDesc = _T("De-watering Pump");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+3].sDesc = _T("De-watering Sump");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+4].sDesc = _T("Cleaning Pump");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+5].sDesc = _T("Cleaning Sump");

	//Door & Staircase
	stTaggingCtl[TAG_PMCS_DOOR_TITLE].sDesc = _T("Doors and Staircases");
	stTaggingCtl[TAG_PMCS_DOOR_START].sDesc = _T("Vehicle Door");
	stTaggingCtl[TAG_PMCS_DOOR_START+1].sDesc = _T("Pedestrian Door");
	stTaggingCtl[TAG_PMCS_DOOR_START+2].sDesc = _T("Breaching Inlet Door");
	stTaggingCtl[TAG_PMCS_DOOR_START+3].sDesc = _T("Emergency Staircase");
	stTaggingCtl[TAG_PMCS_DOOR_START+4].sDesc = _T("Pressurization Fan");
	stTaggingCtl[TAG_PMCS_DOOR_START+5].sDesc = _T("ES Normal Fan");

	//Power
	stTaggingCtl[TAG_PMCS_POWER_TITLE].sDesc = _T("Power");
	stTaggingCtl[TAG_PMCS_POWER_START].sDesc = _T("HV Public Utility Incoming Feeder Voltage");
	stTaggingCtl[TAG_PMCS_POWER_START+1].sDesc = _T("HV Public Utility Incoming Feeder Current");
	stTaggingCtl[TAG_PMCS_POWER_START+2].sDesc = _T("HV Public Utility Incoming Feeder Power and Breaker");
	stTaggingCtl[TAG_PMCS_POWER_START+3].sDesc = _T("High Voltage Bus Coupler");
	stTaggingCtl[TAG_PMCS_POWER_START+4].sDesc = _T("High Voltage Outgoing Feeder");
	stTaggingCtl[TAG_PMCS_POWER_START+5].sDesc = _T("High Voltage Incoming Feeder from other building");
	stTaggingCtl[TAG_PMCS_POWER_START+6].sDesc = _T("High Voltage Transformer Feeder");
	stTaggingCtl[TAG_PMCS_POWER_START+7].sDesc = _T("High Voltage Transformer Monitoring");
	stTaggingCtl[TAG_PMCS_POWER_START+8].sDesc = _T("High Voltage DC Power Device");
	stTaggingCtl[TAG_PMCS_POWER_START+9].sDesc = _T("LV MDB Incoming Feeder");
	stTaggingCtl[TAG_PMCS_POWER_START+10].sDesc = _T("LV MDB Outgoing Feeder");
	stTaggingCtl[TAG_PMCS_POWER_START+11].sDesc = _T("LV MDB Under voltage relay");
	stTaggingCtl[TAG_PMCS_POWER_START+12].sDesc = _T("LV DC Power Device");
	stTaggingCtl[TAG_PMCS_POWER_START+13].sDesc = _T("LV Diesel Generator");
	stTaggingCtl[TAG_PMCS_POWER_START+14].sDesc = _T("LV Automatic Transfer Switch");
	stTaggingCtl[TAG_PMCS_POWER_START+15].sDesc = _T("LV Manual Transfer Switch");
	stTaggingCtl[TAG_PMCS_POWER_START+16].sDesc = _T("LV Emergency Panel Outgoing Feeder");
	stTaggingCtl[TAG_PMCS_POWER_START+17].sDesc = _T("LV UPS");
	stTaggingCtl[TAG_PMCS_POWER_START+18].sDesc = _T("LV UPS Normal Circuit Breaker");
	stTaggingCtl[TAG_PMCS_POWER_START+19].sDesc = _T("LV UPS Maintenance Circuit Breaker");
	stTaggingCtl[TAG_PMCS_POWER_START+20].sDesc = _T("LV UPS Under Voltage Relay");
	stTaggingCtl[TAG_PMCS_POWER_START+21].sDesc = _T("LV Annunciator panel");
	stTaggingCtl[TAG_PMCS_POWER_START+22].sDesc = _T("LV Emergency panel under-voltage relay");
	stTaggingCtl[TAG_PMCS_POWER_START+23].sDesc = _T("LV Bus Coupler");
	stTaggingCtl[TAG_PMCS_POWER_START+24].sDesc = _T("LV Manual Transfer Switch with Trip Indication");//mtt
	stTaggingCtl[TAG_PMCS_POWER_START+25].sDesc = _T("LV Auto Transfer Switch with Trip Indication");//att
	stTaggingCtl[TAG_PMCS_POWER_START+26].sDesc = _T("Intermediate Loop Feeder Cubicle with Earth Switch");//hbc
	stTaggingCtl[TAG_PMCS_POWER_START+27].sDesc = _T("Intermediate Loop Feeder Cubicle");//hbd

	//Communication System
	stTaggingCtl[TAG_PMCS_COMM_TITLE].sDesc = _T("Communication");
	stTaggingCtl[TAG_PMCS_COMM_START].sDesc = _T("Communication between Gateway and Plant Controller");

	stTaggingCtl[TAG_PMCS_FIREALARM_TITLE].sDesc = _T("Fire Area Alarm");
	stTaggingCtl[TAG_PMCS_FIREALARM_START].sDesc = _T("Fire Area Alarm");

	//**************** Type *****************
	//VEN
	stTaggingCtl[TAG_PMCS_VEN_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_VEN_START].sType = _T("JFA");
	stTaggingCtl[TAG_PMCS_VEN_START+1].sType = _T("TSF");
	stTaggingCtl[TAG_PMCS_VEN_START+2].sType = _T("ANE");
	stTaggingCtl[TAG_PMCS_VEN_START+3].sType = _T("COT");
	stTaggingCtl[TAG_PMCS_VEN_START+4].sType = _T("COE");
	stTaggingCtl[TAG_PMCS_VEN_START+5].sType = _T("VIS");
	stTaggingCtl[TAG_PMCS_VEN_START+6].sType = _T("FPP");
	stTaggingCtl[TAG_PMCS_VEN_START+7].sType = _T("FPE");

	//AIR CON
	stTaggingCtl[TAG_PMCS_AIRCON_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_AIRCON_START].sType = _T("AIR");
	stTaggingCtl[TAG_PMCS_AIRCON_START+1].sType = _T("RTP");

	//Lighting
	stTaggingCtl[TAG_PMCS_LIGHTING_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_LIGHTING_START].sType = _T("PHO");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+1].sType = _T("BSW");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+2].sType = _T("BLG");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+3].sType = _T("LPA");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+4].sType = _T("LLN");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+5].sType = _T("LLS");
	stTaggingCtl[TAG_PMCS_LIGHTING_START+6].sType = _T("LSW");

	//Drainage
	stTaggingCtl[TAG_PMCS_DRAINAGE_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START].sType = _T("TMP");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+1].sType = _T("TMS");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+2].sType = _T("DWP");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+3].sType = _T("DWS");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+4].sType = _T("CLP");
	stTaggingCtl[TAG_PMCS_DRAINAGE_START+5].sType = _T("CLS");

	//Door & Staircase
	stTaggingCtl[TAG_PMCS_DOOR_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_DOOR_START].sType = _T("VDO");
	stTaggingCtl[TAG_PMCS_DOOR_START+1].sType = _T("PDO");
	stTaggingCtl[TAG_PMCS_DOOR_START+2].sType = _T("BRE");
	stTaggingCtl[TAG_PMCS_DOOR_START+3].sType = _T("STA");
	stTaggingCtl[TAG_PMCS_DOOR_START+4].sType = _T("PFA");
	stTaggingCtl[TAG_PMCS_DOOR_START+5].sType = _T("NFA");

	//Power
	stTaggingCtl[TAG_PMCS_POWER_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_POWER_START].sType = _T("HIV");
	stTaggingCtl[TAG_PMCS_POWER_START+1].sType = _T("HIC");
	stTaggingCtl[TAG_PMCS_POWER_START+2].sType = _T("HIP");
	stTaggingCtl[TAG_PMCS_POWER_START+3].sType = _T("HVB");
	stTaggingCtl[TAG_PMCS_POWER_START+4].sType = _T("HVO");
	stTaggingCtl[TAG_PMCS_POWER_START+5].sType = _T("HIO");
	stTaggingCtl[TAG_PMCS_POWER_START+6].sType = _T("HVF");
	stTaggingCtl[TAG_PMCS_POWER_START+7].sType = _T("HVM");
	stTaggingCtl[TAG_PMCS_POWER_START+8].sType = _T("HVP");
	stTaggingCtl[TAG_PMCS_POWER_START+9].sType = _T("LMI");
	stTaggingCtl[TAG_PMCS_POWER_START+10].sType = _T("LMO");
	stTaggingCtl[TAG_PMCS_POWER_START+11].sType = _T("UVR");
	stTaggingCtl[TAG_PMCS_POWER_START+12].sType = _T("DCP");
	stTaggingCtl[TAG_PMCS_POWER_START+13].sType = _T("GEN");
	stTaggingCtl[TAG_PMCS_POWER_START+14].sType = _T("ATS");
	stTaggingCtl[TAG_PMCS_POWER_START+15].sType = _T("MTS");
	stTaggingCtl[TAG_PMCS_POWER_START+16].sType = _T("EPO");
	stTaggingCtl[TAG_PMCS_POWER_START+17].sType = _T("UPS");
	stTaggingCtl[TAG_PMCS_POWER_START+18].sType = _T("UNB");
	stTaggingCtl[TAG_PMCS_POWER_START+19].sType = _T("UMB");
	stTaggingCtl[TAG_PMCS_POWER_START+20].sType = _T("UPV");
	stTaggingCtl[TAG_PMCS_POWER_START+21].sType = _T("ANN");
	stTaggingCtl[TAG_PMCS_POWER_START+22].sType = _T("EPU");
	stTaggingCtl[TAG_PMCS_POWER_START+23].sType = _T("BCP");
	stTaggingCtl[TAG_PMCS_POWER_START+24].sType = _T("MTT");
	stTaggingCtl[TAG_PMCS_POWER_START+25].sType = _T("ATT");
	stTaggingCtl[TAG_PMCS_POWER_START+26].sType = _T("HBC");
	stTaggingCtl[TAG_PMCS_POWER_START+27].sType = _T("HBD");

	//Communication System
	stTaggingCtl[TAG_PMCS_COMM_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_COMM_START].sType = _T("COM");

	stTaggingCtl[TAG_PMCS_FIREALARM_TITLE].sType = _T("");
	stTaggingCtl[TAG_PMCS_FIREALARM_START].sType = _T("FIR");

	stTaggingCtl[TAG_FCT_TITLE].sDesc = "FCT";
	stTaggingCtl[TAG_FCT_TITLE].sType = _T("");

	stTaggingCtl[TAG_FCT_START].sDesc ="Air Condition";
	stTaggingCtl[TAG_FCT_START].sType = _T("ACM");

	stTaggingCtl[TAG_FCT_START+1].sDesc ="Beacon Light";
	stTaggingCtl[TAG_FCT_START+1].sType = _T("BEA");

	stTaggingCtl[TAG_FCT_START+2].sDesc ="Jet Fan ";
	stTaggingCtl[TAG_FCT_START+2].sType = _T("JFN");

	stTaggingCtl[TAG_FCT_START+3].sDesc ="Generator";
	stTaggingCtl[TAG_FCT_START+3].sType = _T("GEN");

	stTaggingCtl[TAG_FCT_START+4].sDesc ="No Left Turn Sign";
	stTaggingCtl[TAG_FCT_START+4].sType = _T("NLTS");

	stTaggingCtl[TAG_FCT_START+5].sDesc ="No Entry Sign";
	stTaggingCtl[TAG_FCT_START+5].sType = _T("NES");

	stTaggingCtl[TAG_FCT_START+6].sDesc ="Tunnel Lighting";
	stTaggingCtl[TAG_FCT_START+6].sType = _T("TLS");

	stTaggingCtl[TAG_FCT_START+7].sDesc ="ST_TMD";				//WangDa added for WVT version
	stTaggingCtl[TAG_FCT_START+7].sType = _T("TMD");

	stTaggingCtl[TAG_FCT_START+8].sDesc ="ST_AVMS";				//WangDa added for WVT version
	stTaggingCtl[TAG_FCT_START+8].sType = _T("AVMS");

	stTaggingCtl[TAG_FCT_START+9].sDesc ="LUS";
	stTaggingCtl[TAG_FCT_START+9].sType = _T("LUS");

	stTaggingCtl[TAG_FCT_START+10].sDesc ="Fresh Air Fan";
	stTaggingCtl[TAG_FCT_START+10].sType = _T("FAF");

	stTaggingCtl[TAG_FCT_START+11].sDesc ="Radio Rebroadcast and Break-In System";
	stTaggingCtl[TAG_FCT_START+11].sType = _T("RBBI");

	stTaggingCtl[TAG_EA_TITLE].sDesc="EA";
	stTaggingCtl[TAG_EA_TITLE].sType="";

	stTaggingCtl[TAG_EA_AVMS_TITLE].sDesc = "";
	stTaggingCtl[TAG_EA_AVMS_TITLE].sType = "";

	stTaggingCtl[TAG_EA_AVMS_START].sDesc = "RVMS";
	stTaggingCtl[TAG_EA_AVMS_START].sType = "RVMS";

	stTaggingCtl[TAG_EA_AVMS_START+1].sDesc = "CVMS";
	stTaggingCtl[TAG_EA_AVMS_START+1].sType = "CVMS";
/*------------------------WangDa added for WVT version--------------------------*/
	stTaggingCtl[TAG_WVT_TITLE].sDesc = "WVT";
	stTaggingCtl[TAG_WVT_TITLE].sType = _T("");
	
	stTaggingCtl[TAG_WVT_START].sDesc ="Air Condition";
	stTaggingCtl[TAG_WVT_START].sType = _T("ACM");
	
	stTaggingCtl[TAG_WVT_START+1].sDesc ="Beacon Light";
	stTaggingCtl[TAG_WVT_START+1].sType = _T("BEA");
	
	stTaggingCtl[TAG_WVT_START+2].sDesc ="Jet Fan ";
	stTaggingCtl[TAG_WVT_START+2].sType = _T("JFN");
	
	stTaggingCtl[TAG_WVT_START+3].sDesc ="Generator";
	stTaggingCtl[TAG_WVT_START+3].sType = _T("GEN");
	
	stTaggingCtl[TAG_WVT_START+4].sDesc ="Tunnel Lighting";
	stTaggingCtl[TAG_WVT_START+4].sType = _T("TLC");

	
	stTaggingCtl[TAG_WVT_START+5].sDesc ="Traffic Sign";
	stTaggingCtl[TAG_WVT_START+5].sType = _T("TS");
	
	stTaggingCtl[TAG_WVT_START+6].sDesc ="ST_AVMS";
	stTaggingCtl[TAG_WVT_START+6].sType = _T("AVMS");
	
	stTaggingCtl[TAG_WVT_START+7].sDesc ="ST_EVMS";
	stTaggingCtl[TAG_WVT_START+7].sType = _T("EVMS");
	
	stTaggingCtl[TAG_WVT_START+8].sDesc ="LUS";
	stTaggingCtl[TAG_WVT_START+8].sType = _T("LUS");
	
	stTaggingCtl[TAG_WVT_START+9].sDesc ="Fresh Air Fan";
	stTaggingCtl[TAG_WVT_START+9].sType = _T("FAF");
	
	stTaggingCtl[TAG_WVT_START+10].sDesc ="Radio Rebroadcast and Break-In System";
	stTaggingCtl[TAG_WVT_START+10].sType = _T("RBIW");

	stTaggingCtl[TAG_WVT_START+11].sDesc ="Logic Sequential Controller";
	stTaggingCtl[TAG_WVT_START+11].sType = _T("LSC");

	stTaggingCtl[TAG_WVT_START+12].sDesc ="Mechanical Fan";
	stTaggingCtl[TAG_WVT_START+12].sType = _T("MVF");

	stTaggingCtl[TAG_WVT_START+13].sDesc ="Fuel Oil Pump";
	stTaggingCtl[TAG_WVT_START+13].sType = _T("FOP");

	stTaggingCtl[TAG_WVT_START+14].sDesc ="Deluge Valve";
	stTaggingCtl[TAG_WVT_START+14].sType = _T("DSV");

	stTaggingCtl[TAG_WVT_START+15].sDesc ="Deluge Countdown Timer";
	stTaggingCtl[TAG_WVT_START+15].sType = _T("DCT");

	stTaggingCtl[TAG_WVT_START+16].sDesc ="Waste Water Drainage Flood Sensor";
	stTaggingCtl[TAG_WVT_START+16].sType = _T("WWFL");

	stTaggingCtl[TAG_WVT_START+17].sDesc ="Intrusion Alarm System Camera";
	stTaggingCtl[TAG_WVT_START+17].sType = _T("IASC");

	stTaggingCtl[TAG_WVT_START+18].sDesc ="ITPMS Niche Door";
	stTaggingCtl[TAG_WVT_START+18].sType = _T("ITDR");

	stTaggingCtl[TAG_WVT_START+19].sDesc ="Electrical Niche Door";
	stTaggingCtl[TAG_WVT_START+19].sType = _T("ELDR");

	stTaggingCtl[TAG_WVT_START+20].sDesc ="Fire Extinguisher/ETS Door";
	stTaggingCtl[TAG_WVT_START+20].sType = _T("FEDR");

	stTaggingCtl[TAG_WVT_START+21].sDesc ="FB Door";
	stTaggingCtl[TAG_WVT_START+21].sType = _T("DOR");

	stTaggingCtl[TAG_WVT_START+22].sDesc ="Door Opening Parameter";
	stTaggingCtl[TAG_WVT_START+22].sType = _T("DRTM");

	stTaggingCtl[TAG_WVT_START+23].sDesc ="Entrance Ramp Barrier Group";
	stTaggingCtl[TAG_WVT_START+23].sType = _T("ERBG");

	/*------------------------Zhenbiao added for SGT version--------------------------*/
	stTaggingCtl[TAG_SGT_TITLE].sDesc = "SGT";
	stTaggingCtl[TAG_SGT_TITLE].sType = _T("");
	
	stTaggingCtl[TAG_SGT_START].sDesc ="ST_EVMS";
	stTaggingCtl[TAG_SGT_START].sType = _T("EVMS");
	
	stTaggingCtl[TAG_SGT_START+1].sDesc ="ST_AVMS";
	stTaggingCtl[TAG_SGT_START+1].sType = _T("AVMS");
	
	stTaggingCtl[TAG_SGT_START+2].sDesc ="Traffic Sign";
	stTaggingCtl[TAG_SGT_START+2].sType = _T("TS");
	
	stTaggingCtl[TAG_SGT_START+3].sDesc ="Entrance Ramp Barrier Group";
	stTaggingCtl[TAG_SGT_START+3].sType = _T("ERBG");
	
	stTaggingCtl[TAG_SGT_START+4].sDesc ="Lane Use Sign";
	stTaggingCtl[TAG_SGT_START+4].sType = _T("LUS");
	
	stTaggingCtl[TAG_SGT_START+5].sDesc ="Jet Fan";
	stTaggingCtl[TAG_SGT_START+5].sType = _T("JFN");
	
	stTaggingCtl[TAG_SGT_START+6].sDesc ="Logic Sequential Controller";
	stTaggingCtl[TAG_SGT_START+6].sType = _T("LSC");
	
	stTaggingCtl[TAG_SGT_START+7].sDesc ="Tunnel Lighting";
	stTaggingCtl[TAG_SGT_START+7].sType = _T("TLC");
	
	stTaggingCtl[TAG_SGT_START+8].sDesc ="Beacon Lighting";
	stTaggingCtl[TAG_SGT_START+8].sType = _T("BEA");
	
	stTaggingCtl[TAG_SGT_START+9].sDesc ="Strobe Light";
	stTaggingCtl[TAG_SGT_START+9].sType = _T("STE");
	
	stTaggingCtl[TAG_SGT_START+10].sDesc ="Radio Rebroadcast and Break-In System";
	//stTaggingCtl[TAG_SGT_START+10].sType = _T("RBIW");
	stTaggingCtl[TAG_SGT_START+10].sType = _T("RBBI");
	
	stTaggingCtl[TAG_SGT_START+11].sDesc ="Air Condition";
	stTaggingCtl[TAG_SGT_START+11].sType = _T("ACM");
	
	stTaggingCtl[TAG_SGT_START+12].sDesc ="Fresh Air Fan";
	stTaggingCtl[TAG_SGT_START+12].sType = _T("FAF");
	
	stTaggingCtl[TAG_SGT_START+13].sDesc ="Mechanical Fan";
	stTaggingCtl[TAG_SGT_START+13].sType = _T("MVF");
	
	stTaggingCtl[TAG_SGT_START+14].sDesc ="ECS Calendar";
	stTaggingCtl[TAG_SGT_START+14].sType = _T("CAL");
	
	stTaggingCtl[TAG_SGT_START+15].sDesc ="Generator";
	stTaggingCtl[TAG_SGT_START+15].sType = _T("GEN");

	stTaggingCtl[TAG_SGT_START+16].sDesc ="Fuel Oil Pump";
	stTaggingCtl[TAG_SGT_START+16].sType = _T("FOP");

	stTaggingCtl[TAG_SGT_START+17].sDesc ="Deluge Valve";
	stTaggingCtl[TAG_SGT_START+17].sType = _T("DSV");

	stTaggingCtl[TAG_SGT_START+18].sDesc ="Door Opening Parameter";
	stTaggingCtl[TAG_SGT_START+18].sType = _T("DRTM");
	
	stTaggingCtl[TAG_SGT_START+19].sDesc ="Waste Water Drainage Control Panel";
	stTaggingCtl[TAG_SGT_START+19].sType = _T("WWCP");

	stTaggingCtl[TAG_SGT_START+20].sDesc ="Intrusion Alarm System Camera";
	stTaggingCtl[TAG_SGT_START+20].sType = _T("IASC");
	
	stTaggingCtl[TAG_SGT_START+21].sDesc ="ITPMS Niche Door";
	stTaggingCtl[TAG_SGT_START+21].sType = _T("ITDR");
	
	stTaggingCtl[TAG_SGT_START+22].sDesc ="Electrical Niche Door";
	stTaggingCtl[TAG_SGT_START+22].sType = _T("ELDR");

	stTaggingCtl[TAG_SGT_START+23].sDesc ="Drainage Niche Door";
	stTaggingCtl[TAG_SGT_START+23].sType = _T("DDR");
	
	stTaggingCtl[TAG_SGT_START+24].sDesc ="Fire Extinguisher/ETS Door";
	stTaggingCtl[TAG_SGT_START+24].sType = _T("FEDR");
	
	stTaggingCtl[TAG_SGT_START+25].sDesc ="FB Door";
	stTaggingCtl[TAG_SGT_START+25].sType = _T("DOR");

	stTaggingCtl[TAG_SGT_START+26].sDesc ="Emergency Escape Staircase Door";
	stTaggingCtl[TAG_SGT_START+26].sType = _T("EDR");


	for (int i = TAG_EA_CCMS_TITLE; i <= TAG_EA_END; ++i)
	{
		stTaggingCtl[i].sDesc = "";
		stTaggingCtl[i].sType = "";
	}

	//stTaggingCtl[TAG_PGS_TITLE].sDesc="PGS";
	//stTaggingCtl[TAG_PGS_TITLE].sType="";

	//stTaggingCtl[TAG_PGS_START].sDesc= "Central Computer System";
	//stTaggingCtl[TAG_PGS_START].sType= "CCS";

	//stTaggingCtl[TAG_PGS_START+1].sDesc= "CCS Software";
	//stTaggingCtl[TAG_PGS_START+1].sType= "CCSSW";

	//stTaggingCtl[TAG_PGS_START+2].sDesc= "Big Variable Message Sign";
	//stTaggingCtl[TAG_PGS_START+2].sType= "VMS1";

	//stTaggingCtl[TAG_PGS_START+3].sDesc= "Small Variable Message Sign";
	//stTaggingCtl[TAG_PGS_START+3].sType= "VMS2";

	//stTaggingCtl[TAG_PGS_START+4].sDesc= "Carpark Management System";
	//stTaggingCtl[TAG_PGS_START+4].sType= "CMS";

	//stTaggingCtl[TAG_PGS_START+5].sDesc= "Lots Data Collector";
	//stTaggingCtl[TAG_PGS_START+5].sType= "LDC";

	/*------------------------WangDa added for TT172----------------------------*/
	TT172TaggingCtl[0].sDesc = _T("Fire Cabinet in Tunnel");
	TT172TaggingCtl[1].sDesc = _T("Intermediate Loop Feeder");
	TT172TaggingCtl[2].sDesc = _T("Common Alarm in 22kV Switchgear");
	TT172TaggingCtl[3].sDesc = _T("LV Emergency Panel Incoming Feeder");
	TT172TaggingCtl[4].sDesc = _T("SOS Phone");
	TT172TaggingCtl[5].sDesc = _T("ES Phone");
	TT172TaggingCtl[6].sDesc = _T("PMCS ETS");
	TT172TaggingCtl[7].sDesc = _T("PMCS ETS Workstation");
	TT172TaggingCtl[8].sDesc = _T("PMCS AVRPFS");
	TT172TaggingCtl[9].sDesc = _T("PMCS Layer 3 Switch");
	TT172TaggingCtl[10].sDesc = _T("PMCS NMS Workstation");
	TT172TaggingCtl[11].sDesc = _T("CS Uninterruptible Power Supply");
	TT172TaggingCtl[12].sDesc = _T("RIO in Tunnel");
	TT172TaggingCtl[13].sDesc = _T("RIO in Building");
	TT172TaggingCtl[14].sDesc = _T("RIO with Melsecnet/H Slave Module and Modbus Module");
	TT172TaggingCtl[15].sDesc = _T("PLC Cluster");
	TT172TaggingCtl[0].sType = _T("FCT");
	TT172TaggingCtl[1].sType = _T("ILF");
	TT172TaggingCtl[2].sType = _T("CAS");
	TT172TaggingCtl[3].sType = _T("EPI");
	TT172TaggingCtl[4].sType = _T("SOS");
	TT172TaggingCtl[5].sType = _T("ESP");
	TT172TaggingCtl[6].sType = _T("PET");
	TT172TaggingCtl[7].sType = _T("PEW");
	TT172TaggingCtl[8].sType = _T("PAV");
	TT172TaggingCtl[9].sType = _T("LSC");
	TT172TaggingCtl[10].sType = _T("PNW");
	TT172TaggingCtl[11].sType = _T("CUP");
	TT172TaggingCtl[12].sType = _T("TIO");
	TT172TaggingCtl[13].sType = _T("BIO");
	TT172TaggingCtl[14].sType = _T("NIO");
	TT172TaggingCtl[15].sType = _T("PCC");
}

/******************************************************************************************/
/* 										InitTree										  */
/*----------------------------------------------------------------------------------------*/
/*			Add the equipment item from the array into the tree control object			  */
/******************************************************************************************/
void CTaggingDlg::InitTree()
{
	int i;
	HTREEITEM hTreeLevel1Item[2];
	HTREEITEM hEMAS, hST, hEA,hWVT, hSGT;									//WangDa modified for WVT version//Zhenbiao modified for SGT version
	CFunctionControl func_ctl;									//WangDa added for TT172
	//EMAS
	InitTreeRootItem(TVI_ROOT, &hEMAS, _T("EMAS"), 0);
	InitTreeRootItem(TVI_ROOT, &hST, _T("FCT"), 0);
	InitTreeRootItem(TVI_ROOT, &hEA, _T("EA"), 0);
	InitTreeRootItem(TVI_ROOT, &hWVT, _T("WVT"), 0 );				//WangDa added for WVT version
	InitTreeRootItem(TVI_ROOT, &hSGT, _T("SGT"), 0 );				//Zhenbiao added for SGT version
	//InitTreeRootItem(TVI_ROOT, &hPGS, _T("PGS"), 0);

	InitTreeRootItem(hEMAS, &hTreeLevel1Item[0], _T("PMCS"), 0);
	InitTreeRootItem(hEMAS, &hTreeLevel1Item[1], _T("Fire Detection System"), 0);

	//FCT
	for(i=TAG_FCT_START; i<=TAG_FCT_END; i++)
		InitTreeSubItem(hST, stTaggingCtl[i].sDesc, 1);
	//WVT				WangDa added for WVT version
	for(i=TAG_WVT_START; i<=TAG_WVT_END; i ++){
		InitTreeSubItem(hWVT, stTaggingCtl[i].sDesc,1);
	}
	//SGT
	for(i=TAG_SGT_START; i<=TAG_SGT_END; i ++){
		InitTreeSubItem(hSGT, stTaggingCtl[i].sDesc,1);
	}
	//EA
	HTREEITEM hEaTreeLevel1Item[2];
	//InitTreeRootItem(hEA, &hEaTreeLevel1Item[0], stTaggingCtl[TAG_EA_AVMS_TITLE].sDesc, 0);
	InitTreeRootItem(hEA, &hEaTreeLevel1Item[0], "AVMS", 0);
	//InitTreeRootItem(hEA, &hEaTreeLevel1Item[1], _T("Other"), 0);

	for(i=TAG_EA_AVMS_START; i<=TAG_EA_AVMS_END; i++)
		InitTreeSubItem(hEaTreeLevel1Item[0], stTaggingCtl[i].sDesc, 1);

	//PGS
	//for(i=TAG_PGS_START; i<=TAG_PGS_END; i++)
		//InitTreeSubItem(hPGS, stTaggingCtl[i].sDesc, 1);

	// EMAS
	// FELS-PMCS
	HTREEITEM hTreeItem[8];
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[0], stTaggingCtl[TAG_PMCS_VEN_TITLE].sDesc, 0);
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[1], stTaggingCtl[TAG_PMCS_AIRCON_TITLE].sDesc, 0);
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[2], stTaggingCtl[TAG_PMCS_LIGHTING_TITLE].sDesc, 0);
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[3], stTaggingCtl[TAG_PMCS_DRAINAGE_TITLE].sDesc, 0);
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[4], stTaggingCtl[TAG_PMCS_DOOR_TITLE].sDesc, 0);
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[5], stTaggingCtl[TAG_PMCS_POWER_TITLE].sDesc, 0);
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[6], stTaggingCtl[TAG_PMCS_COMM_TITLE].sDesc, 0);
	//InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[7], stTaggingCtl[TAG_PMCS_STROBE_TITLE].sDesc, 0);	//*YL*

	for(i=TAG_PMCS_VEN_START; i<=TAG_PMCS_VEN_END; i++)
		InitTreeSubItem(hTreeItem[0], stTaggingCtl[i].sDesc, 1);

	for(i=TAG_PMCS_AIRCON_START; i<=TAG_PMCS_AIRCON_END; i++)
		InitTreeSubItem(hTreeItem[1], stTaggingCtl[i].sDesc, 1);

	for(i=TAG_PMCS_LIGHTING_START; i<=TAG_PMCS_LIGHTING_END; i++)
		InitTreeSubItem(hTreeItem[2], stTaggingCtl[i].sDesc, 1);

	for(i=TAG_PMCS_DRAINAGE_START; i<=TAG_PMCS_DRAINAGE_END; i++)
		InitTreeSubItem(hTreeItem[3], stTaggingCtl[i].sDesc, 1);

	for(i=TAG_PMCS_DOOR_START; i<=TAG_PMCS_DOOR_END; i++)
		InitTreeSubItem(hTreeItem[4], stTaggingCtl[i].sDesc, 1);

	for(i=TAG_PMCS_POWER_START; i<=TAG_PMCS_POWER_END; i++)
		InitTreeSubItem(hTreeItem[5], stTaggingCtl[i].sDesc, 1);

	for(i=TAG_PMCS_COMM_START; i<=TAG_PMCS_COMM_END; i++)
		InitTreeSubItem(hTreeItem[6], stTaggingCtl[i].sDesc, 1);

	// FELS-Fire
	for(i=TAG_PMCS_FIREALARM_START; i<=TAG_PMCS_FIREALARM_START; i++)
		InitTreeSubItem(hTreeLevel1Item[1], stTaggingCtl[i].sDesc, 1);

	/*---------------------WangDa added for TT172-------------------*/
	
	InitTreeRootItem(hTreeLevel1Item[0], &hTreeItem[7], _T("PLC System"), 0);
	InitTreeSubItem(hTreeItem[4], TT172TaggingCtl[0].sDesc ,1);
	for (i = 1 ; i <= 3; i++)
	{
		InitTreeSubItem(hTreeItem[5], TT172TaggingCtl[i].sDesc ,1);
	}
	for (i = 4 ; i <= 11; i++)
	{
		InitTreeSubItem(hTreeItem[6], TT172TaggingCtl[i].sDesc ,1);
	}
	for (i = 12 ; i <= 15; i++){
		InitTreeSubItem(hTreeItem[7], TT172TaggingCtl[i].sDesc ,1);
	}
}

/******************************************************************************************/
/* 										InitTreeRootItem								  */
/*----------------------------------------------------------------------------------------*/
/*						Setting up root item for the tree control object 				 */
/******************************************************************************************/
BOOL CTaggingDlg::InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, CString
		sTitle, LPARAM lParam)
{
	char sTemp[2048];

	sprintf(sTemp, sTitle);

	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.hInsertAfter = TVI_LAST;
	TreeCtrlItem.item.mask = TVIF_TEXT | TVIF_PARAM;
	TreeCtrlItem.item.pszText = sTemp;
	TreeCtrlItem.item.lParam = lParam;
	*hItem = m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

/******************************************************************************************/
/* 										InitArray										  */
/*----------------------------------------------------------------------------------------*/
/*						Setting up child item for the tree control object 				  */
/******************************************************************************************/
BOOL CTaggingDlg::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam)
{
	char sTemp[2048];

	sprintf(sTemp, sTitle);

	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.item.pszText = sTemp;
	TreeCtrlItem.item.lParam = lParam;
	m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

/*void CTaggingDlg::GetEqtTaggingList(CString eqtName )
{
	int i, j;
	CString sEqt_Type;

	m_cCDGRes.SetWindowText("");

	// Remove current listed item
	m_TaggingList.DeleteAllItems();

	for (i = 0; i < TAG_TOTAL; i++) {
		if(eqtName == stTaggingCtl[TAG_PMCS_VEN_START + i].sDesc)
		{
			sEqt_Type = stTaggingCtl[TAG_PMCS_VEN_START + i].sType;
			if (sEqt_Type.GetLength() > 0) {
				//read data from OIE
				CIWApp *pIWApp = (CIWApp*) AfxGetApp();
				aEMASEqtInfo.RemoveAll(); //clear buffer
				if (pIWApp->pITSEquipCtrl->Get_EqtList(sEqt_Type, &aEMASEqtInfo) == FALSE) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
					ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
					ErrorDlg.DoModal();
				}
				else {
					for (j = 0; j < aEMASEqtInfo.GetSize(); j++) {
						stEMASEqtInfo = aEMASEqtInfo[j];
						CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
						CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
						unsigned short rTagging = stEMASEqtInfo.rTagging;		//*YL*
						CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
						CString sDIR = GetDirectionName(stEMASEqtInfo.rDIR);
						CString sKM_MARK;
						sKM_MARK.Format("%f", stEMASEqtInfo.fKM_MARK);
						CString sZONE_ID;								//*YL*
						sZONE_ID.Format("%d", stEMASEqtInfo.rZONE_ID);	//*YL*

						CString sTagModeDesc = "Unknown";
						if (rTagging == 1) sTagModeDesc = "1 - The plant is controlled and monitored";
						if (rTagging == 2) sTagModeDesc = "2 - The plant is only monitored";
						if (rTagging == 3) sTagModeDesc = "3 - The plant is neither controlled nor monitored";

						//CString sTaggingMode = GetTaggingMode(sEQT_ID);
						//m_TaggingList.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName, sDIR, sKM_MARK);
						m_TaggingList.InsertItem(0, sEQT_ID, sEQT_Name, sTagModeDesc);
					}
				}
			}
		}
		else
		{
			// Deselect the mode if no valid equipment is selected
			ClearDisplay();
		}
	}
	//*YL*-----------------------------------------------------------------------
}*/

/******************************************************************************************/
/* 										OnSelChangedEqt									  */
/*----------------------------------------------------------------------------------------*/
/*			Window function for selecting different equipment for tagging				  */
/******************************************************************************************/
void CTaggingDlg::OnSelChangedTagEqt(NMHDR* pNMHDR, LRESULT* pResult)
{
	TVITEM tvi;
	char str[200];		//*YL*
	HTREEITEM treeCurrent;

	// Wizard generated function. Ignore
	NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;

	// Get hItem from tree control
	treeCurrent = m_SelectTree.GetSelectedItem();

	// Specified interested information
	tvi.hItem		= treeCurrent;
	tvi.pszText		= str;
	tvi.cchTextMax	= sizeof(str)-1;
	tvi.mask		= TVIF_TEXT|TVIF_HANDLE;

	// Get information of the selected item
	m_SelectTree.GetItem(&tvi);

	// Base on selected item, get the equipment tagging list

	HTREEITEM hIT = pNMTreeView->itemNew.hItem;
	CString sItemRootText ="";
	CString sItemText = m_SelectTree.GetItemText(hIT);

	HTREEITEM hRoot, hChild;
	hRoot = hIT;
	do {
		hChild = hRoot;
		hRoot =	m_SelectTree.GetParentItem(hChild);
	} while ( hRoot != NULL );

	sItemRootText = m_SelectTree.GetItemText(hChild);

	sITS_ID = sItemRootText;
	m_equipType = CString(tvi.pszText);
		
	GetEqtTaggingListITS(m_equipType, sITS_ID);

	*pResult = 0;
}

/******************************************************************************************/
/* 										OnTagMode1Radio									  */
/*----------------------------------------------------------------------------------------*/
/*						Select EMAS equipment for tagging mode 1						  */
/******************************************************************************************/
void CTaggingDlg::OnTagMode1Radio()
{
	m_TaggingMode="1";

	m_Comment = _T("The plant is controlled and monitored.");
	m_cCDGRes.SetWindowText("");
	UpdateData(false);
}

/******************************************************************************************/
/* 										OnTagMode2Radio									  */
/*----------------------------------------------------------------------------------------*/
/*						Select EMAS equipment for tagging mode 2						  */
/******************************************************************************************/
void CTaggingDlg::OnTagMode2Radio()
{
	m_TaggingMode="2";

	m_Comment = _T("The plant is only monitored.");
	m_cCDGRes.SetWindowText("");
	UpdateData(false);
}

/******************************************************************************************/
/* 										OnTagMode3Radio									  */
/*----------------------------------------------------------------------------------------*/
/*						Select EMAS equipment for tagging mode 3						  */
/******************************************************************************************/
void CTaggingDlg::OnTagMode3Radio()
{
	m_TaggingMode="3";

	m_Comment = _T("The plant is neither controlled nor monitored.");
	m_cCDGRes.SetWindowText("");
	UpdateData(false);
}

/******************************************************************************************/
/* 										OnClickTagEqtList								  */
/*----------------------------------------------------------------------------------------*/
/*			Reflect the tagging mode as different EMAS equipment are select				  */
/******************************************************************************************/
void CTaggingDlg::OnClickTagEqtList(NMHDR* pNMHDR, LRESULT* pResult)
{
	int iSelectedItem;
	CString mode;

	m_cCDGRes.SetWindowText("");

	// Get the selected item
	if (m_TaggingList.GetSelectedItemCount() > 0) {
		cmdReplyList.RemoveAll();

		iSelectedItem = m_TaggingList.GetSelectionMark();
		m_TaggingMode = "";

		//TRACE("%s\n", m_TaggingList.GetItemText(iSelectedItem, EQT_ID_COLUMN));

		// Get the tagging mode of the selected item

		if(sITS_ID == "FCT" || sITS_ID == "WVT" || sITS_ID == "SGT") {					//WangDa modified for WVT version//Zhenbiao modified for SGT version
			pTagModeButtion2->ShowWindow(false);
			mode = GetTaggingMode_ST(m_TaggingList.GetItemText(iSelectedItem, EQT_ID_COLUMN));
		}
		if(sITS_ID == "EMAS") {
			pTagModeButtion2->ShowWindow(true);
			mode = GetTaggingMode(m_TaggingList.GetItemText(iSelectedItem, EQT_ID_COLUMN));
		}
		if ((sITS_ID == "EA") || (sITS_ID == "PGS"))
		{
			pTagModeButtion1->ShowWindow(true);
			pTagModeButtion2->ShowWindow(false);
			pTagModeButtion3->ShowWindow(true);
			mode = GetTaggingMode_EA(m_TaggingList.GetItemText(iSelectedItem, EQT_ID_COLUMN));
		}

		UpdateData(false);

		//enable setting
		pTagModeButtion1->EnableWindow(true);
		pTagModeButtion2->EnableWindow(true);
		pTagModeButtion3->EnableWindow(true);
		m_cEditComment.EnableWindow(true);
		m_TagChangeApply.EnableWindow(true);

		if(mode == "01")
		{
			m_cEditComment.EnableWindow(false);
			m_sEditComment = sTaggingComment;
			m_TagChangeApply.EnableWindow(false);
			pTagModeButtion1->EnableWindow(false);
			pTagModeButtion2->EnableWindow(false);
			pTagModeButtion3->EnableWindow(false);
			pTagModeButtion1->SetCheck(true);
			pTagModeButtion2->SetCheck(false);
			pTagModeButtion3->SetCheck(false);
			OnTagMode1Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "1 - The plant is controlled and monitored");
		}

		if(mode == "02")
		{
			m_cEditComment.EnableWindow(false);
			m_sEditComment = sTaggingComment;
			m_TagChangeApply.EnableWindow(false);
			pTagModeButtion1->EnableWindow(false);
			pTagModeButtion2->EnableWindow(false);
			pTagModeButtion3->EnableWindow(false);
			pTagModeButtion1->SetCheck(false);
			pTagModeButtion2->SetCheck(true);
			pTagModeButtion3->SetCheck(false);
			OnTagMode2Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "2 - The plant is only monitored");
		}

		if(mode == "03")
		{
			m_cEditComment.EnableWindow(false);
			m_sEditComment = sTaggingComment;
			m_TagChangeApply.EnableWindow(false);
			pTagModeButtion1->EnableWindow(false);
			pTagModeButtion2->EnableWindow(false);
			pTagModeButtion3->EnableWindow(false);
			pTagModeButtion1->SetCheck(false);
			pTagModeButtion2->SetCheck(false);
			pTagModeButtion3->SetCheck(true);
			OnTagMode3Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "3 - The plant is neither controlled nor monitored");
		}

		if(mode == "11")
		{
			m_sEditComment = sTaggingComment;
			pTagModeButtion1->SetCheck(true);
			pTagModeButtion2->SetCheck(false);
			pTagModeButtion3->SetCheck(false);
			OnTagMode1Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "1 - The plant is controlled and monitored");
		}

		if(mode == "12")
		{
			m_sEditComment = sTaggingComment;
			pTagModeButtion1->SetCheck(false);
			pTagModeButtion2->SetCheck(true);
			pTagModeButtion3->SetCheck(false);
			OnTagMode2Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "2 - The plant is only monitored");
		}

		if(mode == "13")
		{

			m_sEditComment = sTaggingComment;
			pTagModeButtion1->SetCheck(false);
			pTagModeButtion2->SetCheck(false);
			pTagModeButtion3->SetCheck(true);
			OnTagMode3Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "3 - The plant is neither controlled nor monitored");
		}

		if (mode == "21")
		{
			m_cEditComment.EnableWindow(false);
			m_sEditComment = sTaggingComment;
			pTagModeButtion1->SetCheck(true);
			pTagModeButtion2->SetCheck(false);
			pTagModeButtion3->SetCheck(false);
			pTagModeButtion1->EnableWindow(true);
			pTagModeButtion2->EnableWindow(true);
			pTagModeButtion3->EnableWindow(true);
			OnTagMode1Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "1 - The plant is controlled and monitored");
		}

		if (mode == "22")
		{
			m_cEditComment.EnableWindow(false);
			m_sEditComment = sTaggingComment;
			pTagModeButtion1->SetCheck(false);
			pTagModeButtion2->SetCheck(true);
			pTagModeButtion3->SetCheck(false);
			pTagModeButtion1->EnableWindow(true);
			pTagModeButtion2->EnableWindow(true);
			pTagModeButtion3->EnableWindow(true);
			OnTagMode2Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "2 - The plant is only monitored");
		}

		if (mode == "23")
		{
			m_cEditComment.EnableWindow(false);
			m_sEditComment = sTaggingComment;
			pTagModeButtion1->SetCheck(false);
			pTagModeButtion2->SetCheck(false);
			pTagModeButtion3->SetCheck(true);
			pTagModeButtion1->EnableWindow(true);
			pTagModeButtion2->EnableWindow(true);
			pTagModeButtion3->EnableWindow(true);
			OnTagMode3Radio();
			m_TaggingList.SetItemText(iSelectedItem, TAGGING_MODE_COLUMN, "3 - The plant is neither controlled nor monitored");
		}

		if (m_TaggingMode == "") {
			ClearDisplay();
		}
	}
	else {
		ClearDisplay();
	}

	*pResult = 0;
}

/******************************************************************************************/
/* 									OnTagChangeApply									  */
/*----------------------------------------------------------------------------------------*/
/*			Reflect the tagging mode as different EMAS equipment are select				  */
/******************************************************************************************/
void CTaggingDlg::OnTagChangeApply()
{
	int iSelectedItem;

	UpdateData(true);
	iSelectedItem = m_TaggingList.GetSelectionMark();

	m_cCDGRes.SetWindowText("");

	if ((iSelectedItem >= 0) && (m_TaggingMode != "")) {
		sSelEquipID = m_TaggingList.GetItemText(iSelectedItem, EQT_ID_COLUMN);

		if(sITS_ID == "FCT" || sITS_ID == "WVT" || sITS_ID == "SGT") SendEquipmentControl_ST(sSelEquipID);			//WangDa added for WVT version//Zhenbiao modified for SGT version
		if(sITS_ID == "EMAS") SendEquipmentControl(sSelEquipID);
		if(sITS_ID == "EA") SendEquipmentControl_EA(sSelEquipID);
		if(sITS_ID == "PGS") SendEquipmentControl_EA(sSelEquipID);
	}
}

void CTaggingDlg::ClearDisplay()
{
	m_sEditComment = _T("");
	pTagModeButtion1->SetCheck(false);
	pTagModeButtion2->SetCheck(false);
	pTagModeButtion3->SetCheck(false);
	m_Comment = _T("");
	m_TaggingMode = "";
	UpdateData(false);

	//disable setting
	m_cEditComment.EnableWindow(false);
	pTagModeButtion1->EnableWindow(false);
	pTagModeButtion2->EnableWindow(false);
	pTagModeButtion3->EnableWindow(false);
	m_TagChangeApply.EnableWindow(false);
}

CString CTaggingDlg::GetTaggingMode(CString sEqt_ID)
{
	CString sResult = "";
	CString sOpe = "";
	unsigned short rTaggingStatus = 0;
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sTemp;

	sTemp = sEqt_ID.Left(5);
	sTemp = sTemp.Right(3);
	sTemp.MakeUpper();

	// PMCS -->air con
	if (sTemp.Compare("AIR") == 0)
	{
		CGlobeVar::ST_AIR stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("RTP") == 0)
	{
		CGlobeVar::ST_RTP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->ES normal fans
	if (sTemp.Compare("NFA") == 0)
	{
		CGlobeVar::ST_NFA stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Pedestrian Door
	if (sTemp.Compare("PDO") == 0)
	{
		CGlobeVar::ST_PDO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("BRE") == 0)
	{
		CGlobeVar::ST_BRE stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("STA") == 0)
	{
		CGlobeVar::ST_STA stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Pressurization Fan
	if (sTemp.Compare("PFA") == 0)
	{
		CGlobeVar::ST_PFA stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Vehicle door
	if (sTemp.Compare("VDO") == 0)
	{
		CGlobeVar::ST_VDO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Cleaning Pump Class
	if (sTemp.Compare("CLP") == 0)
	{
		CGlobeVar::ST_CLP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Cleaning Sump Class
	if (sTemp.Compare("CLS") == 0)
	{
		CGlobeVar::ST_CLS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->De-watering Pump Class
	if (sTemp.Compare("DWP") == 0)
	{
		CGlobeVar::ST_DWP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->De-watering Sump Class
	if (sTemp.Compare("DWS") == 0)
	{
		CGlobeVar::ST_DWS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Tunnel Main Pump Class
	if (sTemp.Compare("TMP") == 0)
	{
		CGlobeVar::ST_TMP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Tunnel Main Sump Class
	if (sTemp.Compare("TMS") == 0)
	{
		CGlobeVar::ST_TMS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Lighting Boost Lighting switching unit
	if (sTemp.Compare("BSW") == 0)
	{
		CGlobeVar::ST_BSW stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Lighting Boost Lighting Group
	if (sTemp.Compare("BLG") == 0)
	{
		ST_BLG stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.State;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("LPA") == 0)
	{
		CGlobeVar::ST_LPA stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Lighting Boost Lighting switching unit
	if (sTemp.Compare("LSW") == 0)
	{
		CGlobeVar::ST_LSW stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Line Lighting Control for North Tunnel
	if (sTemp.Compare("LLN") == 0)
	{
		CGlobeVar::ST_LLN stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Line Lighting Control for South Tunnel
	if (sTemp.Compare("LLS") == 0)
	{
		CGlobeVar::ST_LLS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Photometer and boost lighting control class
	if (sTemp.Compare("PHO") == 0)
	{
		CGlobeVar::ST_PHO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->LV Diesel Generator class
	if (sTemp.Compare("GEN") == 0)
	{
		CGlobeVar::ST_GEN stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->LV MDB Outgoing Feeder class
	if (sTemp.Compare("LMO") == 0)
	{
		CGlobeVar::ST_LMO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HIV") == 0)
	{
		CGlobeVar::ST_HIV stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HIC") == 0)
	{
		CGlobeVar::ST_HIC stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HIP") == 0)
	{
		CGlobeVar::ST_HIP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HVB") == 0)
	{
		CGlobeVar::ST_HVB stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HVO") == 0)
	{
		CGlobeVar::ST_HVO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HVF") == 0)
	{
		CGlobeVar::ST_HVF stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HIO") == 0)
	{
		CGlobeVar::ST_HIO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HVM") == 0)
	{
		CGlobeVar::ST_HVM stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HVP") == 0)
	{
		CGlobeVar::ST_HVP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("LMI") == 0)
	{
		CGlobeVar::ST_LMI stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("UVR") == 0)
	{
		CGlobeVar::ST_UVR stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("DCP") == 0)
	{
		CGlobeVar::ST_DCP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("ATS") == 0)
	{
		CGlobeVar::ST_ATS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("MTS") == 0)
	{
		CGlobeVar::ST_MTS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("MTT") == 0)
	{
		CGlobeVar::ST_MTT stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("ATT") == 0)
	{
		CGlobeVar::ST_ATT stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HBC") == 0)
	{
		CGlobeVar::ST_HBC stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("HBD") == 0)
	{
		CGlobeVar::ST_HBD stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("EPO") == 0)
	{
		CGlobeVar::ST_EPO stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("UPS") == 0)
	{
		CGlobeVar::ST_UPS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("UNB") == 0)
	{
		CGlobeVar::ST_UNB stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("UMB") == 0)
	{
		CGlobeVar::ST_UMB stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("UPV") == 0)
	{
		CGlobeVar::ST_UPV stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("ANN") == 0)
	{
		CGlobeVar::ST_ANN stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("EPU") == 0)
	{
		CGlobeVar::ST_EPU stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("BCP") == 0)
	{
		CGlobeVar::ST_BCP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Jet Fan class
	if (sTemp.Compare("JFA") == 0)
	{
		CGlobeVar::ST_JFA stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// PMCS -->Tunnel Section class
	if (sTemp.Compare("TSF") == 0)
	{
		CGlobeVar::ST_TSF stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("ANE") == 0)
	{
		CGlobeVar::ST_ANE stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("COT") == 0)
	{
		CGlobeVar::ST_COT stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("COE") == 0)
	{
		CGlobeVar::ST_COE stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("FPP") == 0)
	{
		CGlobeVar::ST_FPP stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("FPE") == 0)
	{
		CGlobeVar::ST_FPE stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("VIS") == 0)
	{
		CGlobeVar::ST_VIS stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("FIR") == 0)
	{
		CGlobeVar::ST_FIR stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}

	if (sTemp.Compare("COM") == 0)
	{
		CGlobeVar::ST_COM stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		rTaggingStatus = stTmp.Tagging;
		sTaggingComment = stTmp.comments;
	}
	/*---------------WangDa added for TT172----------------*/
	if (sTemp.Compare("FCT") == 0
		||sTemp.Compare("ILF") == 0
		||sTemp.Compare("CAS") == 0
		||sTemp.Compare("EPI") == 0
		||sTemp.Compare("SOS") == 0
		||sTemp.Compare("ESP") == 0
		||sTemp.Compare("PET") == 0
		||sTemp.Compare("PEW") == 0
		||sTemp.Compare("PAV") == 0
		||sTemp.Compare("LSC") == 0
		||sTemp.Compare("PNW") == 0
		||sTemp.Compare("CUP") == 0
		||sTemp.Compare("TIO") == 0
		||sTemp.Compare("BIO") == 0
		||sTemp.Compare("NIO") == 0
		||sTemp.Compare("PCC") == 0)
	{
		CGlobeVar::ST_COM stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus(sEqt_ID, &stTmp);
		sOpe = stTmp.stat;
		log.InsertLog("CTaggingDlg","Value of sOpe = ", sOpe);
		rTaggingStatus = stTmp.Tagging;
		log.InsertLog("CTaggingDlg","Value of rTaggingStatus = ", StringUtil::toString(rTaggingStatus));
		sTaggingComment = stTmp.comments;
		log.InsertLog("CTaggingDlg","Value of sTaggingComment = ", sTaggingComment);
	}


	sResult.Format("%d", rTaggingStatus);
	if(atoi(sOpe) != 2) {
		sResult = "0" + sResult;
	}
	else {
		sResult = "1" + sResult;
	}

	return sResult;
}

CString CTaggingDlg::GetTaggingMode_EA(CString sEqt_ID)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	short tagging = 0;
	if (pIWApp->pITSEquipCtrl->GetEquipStatusTagging_EA(sEqt_ID, tagging))
	{
		if (tagging == 1)
			return "21";
		else if (tagging == 3)
			return "23";
		else
		{
			AfxMessageBox("Invalid tagging status (not 1 or 3) received from EA: " + StringUtil::toString(tagging));
			return "00";
		}
	}
	else
	{
		AfxMessageBox("Failed to get tagging status of " + sEqt_ID);
		return "00";
	}
}

CString CTaggingDlg::GetDirectionName(short rDir)
{
	CString sResult = "";

	sResult.Format("%d", rDir);
	if (rDir == 1) sResult = sResult + ": Inc. RP";
	if (rDir == 2) sResult = sResult + ": Dec. RP";

	return sResult;
}

void CTaggingDlg::SendReplyMsg(const char *CmdID, long ReplyCode)
{
	CString sReplyCode;
	sReplyCode.Format("%d", ReplyCode);
	int nSize(-1);

	nSize = cmdReplyList.GetSize();

	for (int m = 0; m < nSize; m++)
	{
		if (cmdReplyList[m].sCommandID == CmdID)
		{
			if ((cmdReplyList[m].sAbbreveName).Compare("CDG") == 0)
			{
				DisplayResult(cmdReplyList[m].sEqtID + "|" + cmdReplyList[m].sControlType + sReplyCode);
				break;
			}
		}
	}
}

void CTaggingDlg::SendEquipmentControl(CString sEquipID)
{
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL stRemoteCtrl;

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	if (m_TaggingMode != "")
	{
		//set parameters
		stRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		stRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		stRemoteCtrl.EquipID = sEquipID;
		stRemoteCtrl.CtrlTypeCode = CONTROL_TYPE_CODE_CDG;
		stRemoteCtrl.NewValue = m_TaggingMode;
		stRemoteCtrl.Comments = m_sEditComment;

		tReply.sCommandID = stRemoteCtrl.CmdID;
		tReply.sControlType = stRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName = "CDG";
		tReply.sEqtID = sEquipID;
		cmdReplyList.Add(tReply);

		// write data to OIE
		//if (pIWApp->pITSEquipCtrl->EMAS_Remote_Ctrl(stRemoteCtrl) == FALSE)
		if (pApp->pITSEquipCtrl->EMAS_Remote_Ctrl_Tagging(stRemoteCtrl) == FALSE)
		{
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
			ErrorDlg.m_sMsg = "Equipment status <ID: " + sSelEquipID + "> update failed ! ";
			ErrorDlg.DoModal();
		}
		else {
			pTagModeButtion1->EnableWindow(false);
			pTagModeButtion2->EnableWindow(false);
			pTagModeButtion3->EnableWindow(false);
			m_TagChangeApply.EnableWindow(false);
		}
	}
	else {
		m_cCDGRes.SetWindowText("Not sent");
	}
}

void CTaggingDlg::SendEquipmentControl_EA(CString sEquipID)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	if (pFrame->bCurrentEA_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EA system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	if (m_TaggingMode != "")
	{
		//set parameters
		CString UserID = pFrame->m_Globe.sCurrentUserID;
		if (pApp->pITSEquipCtrl->EA_Remote_Ctrl_Tagging(UserID, sEquipID, atoi(m_TaggingMode)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
			ErrorDlg.m_sMsg = "Equipment status <ID: " + sEquipID + "> update failed ! ";
			ErrorDlg.DoModal();
			LRESULT result;
			OnClickTagEqtList(NULL, &result);
			m_cCDGRes.SetWindowText("Sent failed");
		}
		else {
			pTagModeButtion1->EnableWindow(false);
			pTagModeButtion2->EnableWindow(false);
			pTagModeButtion3->EnableWindow(false);
			m_TagChangeApply.EnableWindow(false);
			LRESULT result;
			OnClickTagEqtList(NULL, &result);
			m_cCDGRes.SetWindowText("Success");
		}
	}
}

void CTaggingDlg::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);

	sCtrlType = sReply.Left(3);
	sCode = sReply.Mid(3);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDG") == 0)
			m_cCDGRes.SetWindowText(REPLY_STATE[nReply]);
	}

	//enable setting
	pTagModeButtion1->EnableWindow(true);
	pTagModeButtion2->EnableWindow(true);
	pTagModeButtion3->EnableWindow(true);
	m_TagChangeApply.EnableWindow(true);
}

void CTaggingDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CTaggingDlg::OnItemchangedTageqtList(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;

	if (bKeyMove == TRUE) {
		bKeyMove = FALSE;
		OnClickTagEqtList(pNMHDR, pResult);
	}

	*pResult = 0;
}

void CTaggingDlg::OnKeydownTageqtList(NMHDR* pNMHDR, LRESULT* pResult)
{
	LV_KEYDOWN* pLVKeyDow = (LV_KEYDOWN*)pNMHDR;

	if (pLVKeyDow->wVKey == VK_UP || pLVKeyDow->wVKey == VK_DOWN) {
		bKeyMove = TRUE;
	}

	*pResult = 0;
}

void CTaggingDlg::OnBtnTaggedEquipment()
{
	CTaggedEquipmentDlg m_TaggedEquipmentDlg;
	m_TaggedEquipmentDlg.DoModal();
}

void CTaggingDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

BOOL CTaggingDlg::OnHelpInfo(HELPINFO* pHelpInfo)
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH,
					HH_DISPLAY_TOPIC,
					NULL);
		hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/Tagging/Tagging.htm",
					HH_DISPLAY_TOPIC,
					NULL) ;
	}

	return(TRUE);
}

CString CTaggingDlg::GetTaggingMode_ST(CString sEqt_ID)
{
	CString sResult = "";
	CString sAlarm = "";
	unsigned short rTaggingStatus = 0;
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	int nPos = sEqt_ID.Find("_",0);
	CString sTemp = sEqt_ID.Left(nPos);   // Class ID
	sTemp.MakeUpper();

	// Air Con
	if (sTemp.Compare("ACM")==0)
	{
		CGlobeVar::ACM_ST  stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	//
	else if (sTemp.Compare("CB")==0)
	{
		CGlobeVar::CB_ST  stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// FAF
	else if (sTemp.Compare("FAF")==0)
	{
		CGlobeVar::FAF_ST  stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// NES
	else if (sTemp.Compare("NES")==0)
	{
		CGlobeVar::NES_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// NLT
	else if (sTemp.Compare("NLTS")==0)
	{
		CGlobeVar::NLT_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}		// BEA
	else if (sTemp.Compare("BEA")==0)
	{
		CGlobeVar::BEA_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		//		 sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// GEN
	else if (sTemp.Compare("GEN")==0)
	{
		CGlobeVar::GEN_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// JFN
	else if ( sTemp.Compare("JFN")==0 || sTemp.Compare("JFNG")==0)
	{
		CGlobeVar::JFN_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	// LUS
	else if (sTemp.Compare("LUS")==0)
	{
		CGlobeVar::LUS_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("PTZ")==0)
	{
		CGlobeVar::PTZ_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		//		 sAlarm = stTmp.alarm;
		//		rTaggingStatus = stTmp.tagging;
		//		sTaggingComment = stTmp.comments;
	}
	// TLS
	else if (sTemp.Compare("TLS")==0)
	{
		CGlobeVar::TLS_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// TLS						//WangDa added for WVT version
	else if (sTemp.Compare("TLC")==0)
	{
		CGlobeVar::TLC_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// RBBI
	else if (sTemp.Compare("RBBI")==0 || sTemp.Compare("RBIW") ==0 )    //WangDa modified for WVT version
	{
		CGlobeVar::RBBI_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	// SVMS
	else if (sTemp.Compare("AVMS")==0)			//WangDa added for WVT version
	{
		if (sEqt_ID.Mid(5,2).CompareNoCase("02") == 0)
		{
			CGlobeVar::ST_COLORVMS stTmp;
			pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
			sAlarm = stTmp.alarm;
			rTaggingStatus = stTmp.tagging;
			sTaggingComment = stTmp.comments;
		}
		else {
			CGlobeVar::SVMS_ST stTmp;
			pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
			sAlarm = stTmp.alarm;
			rTaggingStatus = stTmp.tagging;
			sTaggingComment = stTmp.comments;
		}
	}
	// BVMS
	else if (sTemp.Compare("TMD")==0)			//WangDa added for WVT version
	{
		CGlobeVar::BVMS_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("EVMS")==0)			//WangDa added for WVT version
	{
		if (sEqt_ID.Mid(5,2).CompareNoCase("02") == 0)
		{
			CGlobeVar::ST_COLORVMS stTmp;
			pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
			sAlarm = stTmp.alarm;
			rTaggingStatus = stTmp.tagging;
			sTaggingComment = stTmp.comments;
		} else {
			CGlobeVar::EVMS_ST stTmp;
			pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
			sAlarm = stTmp.alarm;
			rTaggingStatus = stTmp.tagging;
			sTaggingComment = stTmp.comments;
		}
	}
	else if (sTemp.Compare("LSC")==0)			//WangDa added for WVT version
	{
		CGlobeVar::LSC_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("MVF")==0)			//WangDa added for WVT version
	{
		CGlobeVar::MVF_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("FOP")==0)			//WangDa added for WVT version
	{
		CGlobeVar::FOP_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("DSV")==0)			//WangDa added for WVT version
	{
		CGlobeVar::DSV_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("IASC")==0)			//WangDa added for WVT version
	{
		CGlobeVar::OTHERS_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("ITDR")==0||
			 sTemp.Compare("ELDR")==0||
			 sTemp.Compare("FEDR")==0||
			 sTemp.Compare("DDR")==0||
			 sTemp.Compare("DOR") ==0)			//WangDa added for WVT version
	{
		CGlobeVar::DOR_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("TS")==0)			//WangDa added for WVT version
	{
		CGlobeVar::TS_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("STE")==0)			//Zhenbiao added for SGT version
	{
		CGlobeVar::STE_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("EDR")==0)			//Zhenbiao added for SGT version
	{
		CGlobeVar::EDR_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("CAL")==0)			//Zhenbiao added for SGT version
	{
		CGlobeVar::CAL_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
	else if (sTemp.Compare("WWCP")==0)			//Zhenbiao added for SGT version
	{
		CGlobeVar::WWCP_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}
// 	else if (sTemp.Compare("DRTM")==0)			//Zhenbiao added for SGT version
// 	{
// 		CGlobeVar::OTHERS_ST stTmp;
// 		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
// 		rTaggingStatus = stTmp.tagging;
// 		sTaggingComment = stTmp.comments;
// 	}
	else
	{
		// Others can not controllable equipment
		CGlobeVar::OTHERS_ST stTmp;
		pIWApp->pITSEquipCtrl->GetEquipStatus_ST(sEqt_ID, &stTmp);
		sAlarm = stTmp.alarm;
		rTaggingStatus = stTmp.tagging;
		sTaggingComment = stTmp.comments;
	}

	sResult.Format("%d", rTaggingStatus);
	if(atoi(sAlarm) != 0) {
		sResult = "0" + sResult;
	}
	else {
		sResult = "1" + sResult;
	}

	return sResult;
}

void CTaggingDlg::GetEqtTaggingListITS(CString eqtName, CString its_id)    //WangDa created for WVT version
{
	int i, j;
	CString sEqt_Type,tmp;
	tmp =  its_id;
	if(tmp == "FCT" || tmp == "WVT"|| tmp == "SGT"){ //Zhenbiao modified for SGT version
		tmp = "ST";
	}
	m_cCDGRes.SetWindowText("");
	// Remove current listed item
	m_TaggingList.DeleteAllItems();
	
	if (its_id != "EA" && (!((its_id == "WVT") && (eqtName =="Tunnel Lighting")))&& (!(its_id == "SGT")))
	{
		for (i = 0; i < TAG_FCT_END+1; i++) {
			if(eqtName == stTaggingCtl[i].sDesc)			//WangDa modified for WVT version and TT172
			{
				sEqt_Type = stTaggingCtl[i].sType;
				if (sEqt_Type.GetLength() > 0) {
					//read data from OIE
					CIWApp *pIWApp = (CIWApp*) AfxGetApp();
					if (pIWApp->pITSEquipCtrl->Get_EqtListITS(sEqt_Type, tmp,  &aEMASEqtInfo) == FALSE) {
						IWErrorMsgDlg ErrorDlg;
						ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
						ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
						ErrorDlg.DoModal();
					}
					else {
						
						for (j = 0; j < aEMASEqtInfo.GetSize(); j++) {
							if((its_id == "FCT" && aEMASEqtInfo[j].rZONE_ID == WVT_ZONE)   //Modified by Zhenbiao for SGT version
								|| (its_id == "FCT" && aEMASEqtInfo[j].rZONE_ID == SGT_ZONE)
								|| (its_id == "WVT" && aEMASEqtInfo[j].rZONE_ID == FCT_ZONE)
								|| (its_id == "WVT" && aEMASEqtInfo[j].rZONE_ID == SGT_ZONE)){
								continue;
							}else{
								
								stEMASEqtInfo = aEMASEqtInfo[j];
								CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
								CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
								unsigned short rTagging = stEMASEqtInfo.rTagging;
								CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
								CString sDIR = GetDirectionName(stEMASEqtInfo.rDIR);
								CString sKM_MARK;
								sKM_MARK.Format("%f", stEMASEqtInfo.fKM_MARK);
								CString sZONE_ID;
								sZONE_ID.Format("%d", stEMASEqtInfo.rZONE_ID);
								
								CString sTagModeDesc = "Unknown";
								if (rTagging == 1) 
									sTagModeDesc = "1 - The plant is controlled and monitored";
								if (rTagging == 2) 
									sTagModeDesc = "2 - The plant is only monitored";
								if (rTagging == 3) 
									sTagModeDesc = "3 - The plant is neither controlled nor monitored";
								
								m_TaggingList.InsertItem(0, sEQT_ID, sEQT_Name, sTagModeDesc);
							}
						}
					}
				}
			}

			else {
				// Deselect the mode if no valid equipment is selected
				ClearDisplay();
			}

		}

		for (i = 0; i <= 15; i++) {
			if(eqtName == TT172TaggingCtl[i].sDesc)			//WangDa added for TT172
			{
				sEqt_Type = TT172TaggingCtl[i].sType;
				if (sEqt_Type.GetLength() > 0) {
					//read data from OIE
					CIWApp *pIWApp = (CIWApp*) AfxGetApp();
					if (pIWApp->pITSEquipCtrl->Get_EqtListITS(sEqt_Type, tmp,  &aEMASEqtInfo) == FALSE) {
						IWErrorMsgDlg ErrorDlg;
						ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
						ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
						ErrorDlg.DoModal();
					}
					else {				
						for (j = 0; j < aEMASEqtInfo.GetSize(); j++) {				
								stEMASEqtInfo = aEMASEqtInfo[j];
								CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
								CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
								unsigned short rTagging = stEMASEqtInfo.rTagging;
								CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
								CString sDIR = GetDirectionName(stEMASEqtInfo.rDIR);
								CString sKM_MARK;
								sKM_MARK.Format("%f", stEMASEqtInfo.fKM_MARK);
								CString sZONE_ID;
								sZONE_ID.Format("%d", stEMASEqtInfo.rZONE_ID);
								
								CString sTagModeDesc = "Unknown";
								if (rTagging == 1) 
									sTagModeDesc = "1 - The plant is controlled and monitored";
								if (rTagging == 2) 
									sTagModeDesc = "2 - The plant is only monitored";
								if (rTagging == 3) 
									sTagModeDesc = "3 - The plant is neither controlled nor monitored";
								
								m_TaggingList.InsertItem(0, sEQT_ID, sEQT_Name, sTagModeDesc);
						}
					}
				}
			}
			
			else {
				// Deselect the mode if no valid equipment is selected
				ClearDisplay();
			}
			
		}
	}
/*---------------WangDa added for WVT version---------------*/
	if (its_id == "WVT" && eqtName == "ST_EVMS")
	{	
		sEqt_Type = "EVMS";
		WVTTaggingStatus(sEqt_Type);
	}
	if (its_id == "WVT" && eqtName == "Tunnel Lighting")
	{	
		sEqt_Type = "TLC";
		WVTTaggingStatus(sEqt_Type);
	}
	if (its_id == "WVT" && eqtName == "Logic Sequential Controller")
	{	
		sEqt_Type = "LSC";
		WVTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "WVT" && eqtName == "Mechanical Fan")
	{	
		sEqt_Type = "MVF";
		WVTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "WVT" && eqtName == "Fuel Oil Pump")
	{	
		sEqt_Type = "FOP";
		WVTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "WVT" && eqtName == "Deluge Valve")
	{	
		sEqt_Type = "DSV";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Deluge Countdown Timer")
	{	
		sEqt_Type = "DCT";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Waste Water Drainage Flood Sensor")
	{	
		sEqt_Type = "WWFL";
		WVTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "WVT" && eqtName == "Intrusion Alarm System Camera")
	{	
		sEqt_Type = "IASC";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "ITPMS Niche Door")
	{	
		sEqt_Type = "ITDR";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Electrical Niche Door")
	{	
		sEqt_Type = "ELDR";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Fire Extinguisher/ETS Door")
	{	
		sEqt_Type = "FEDR";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "FB Door")
	{	
		sEqt_Type = "DOR";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Door Opening Parameter")
	{	
		sEqt_Type = "DRTM";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Entrance Ramp Barrier Group")
	{	
		sEqt_Type = "ERBG";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Traffic Sign")
	{	
		sEqt_Type = "TS";
		WVTTaggingStatus(sEqt_Type);
	}

	if (its_id == "WVT" && eqtName == "Radio Rebroadcast and Break-In System")
	{
		sEqt_Type = "RBIW";
		WVTTaggingStatus(sEqt_Type);
	}
	if (its_id == "WVT" && eqtName == "Generator")
	{
		sEqt_Type = "GEN";
		WVTTaggingStatus(sEqt_Type);
	}

	/*---------------Zhenbiao added for SGT version---------------*/
	if (its_id == "SGT" && eqtName == "ST_EVMS")
	{	
		sEqt_Type = "EVMS";
		SGTTaggingStatus(sEqt_Type);
	}
	if (its_id == "SGT" && eqtName == "ST_AVMS")
	{	
		sEqt_Type = "AVMS";
		SGTTaggingStatus(sEqt_Type);
	}
	if (its_id == "SGT" && eqtName == "Tunnel Lighting")
	{	
		sEqt_Type = "TLC";
		SGTTaggingStatus(sEqt_Type);
	}
	if (its_id == "SGT" && eqtName == "Logic Sequential Controller")
	{	
		sEqt_Type = "LSC";
		SGTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "SGT" && eqtName == "Mechanical Fan")
	{	
		sEqt_Type = "MVF";
		SGTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "SGT" && eqtName == "Fresh Air Fan")
	{	
		sEqt_Type = "FAF";
		SGTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "SGT" && eqtName == "Fuel Oil Pump")
	{	
		sEqt_Type = "FOP";
		SGTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "SGT" && eqtName == "Deluge Valve")
	{	
		sEqt_Type = "DSV";
		SGTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "SGT" && eqtName == "Waste Water Drainage Control Panel")
	{	
		sEqt_Type = "WWCP";
		SGTTaggingStatus(sEqt_Type);
	}
	
	if (its_id == "SGT" && eqtName == "Intrusion Alarm System Camera")
	{	
		sEqt_Type = "IASC";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "ITPMS Niche Door")
	{	
		sEqt_Type = "ITDR";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Electrical Niche Door")
	{	
		sEqt_Type = "ELDR";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Drainage Niche Door")
	{	
		sEqt_Type = "DDR";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Fire Extinguisher/ETS Door")
	{	
		sEqt_Type = "FEDR";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "FB Door")
	{	
		sEqt_Type = "DOR";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Emergency Escape Staircase Door")
	{	
		sEqt_Type = "EDR";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Door Opening Parameter")
	{	
		sEqt_Type = "DRTM";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Entrance Ramp Barrier Group")
	{	
		sEqt_Type = "ERBG";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Traffic Sign")
	{	
		sEqt_Type = "TS";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Radio Rebroadcast and Break-In System")
	{
		//sEqt_Type = "RBIW";
		sEqt_Type = "RBBI";
		SGTTaggingStatus(sEqt_Type);
	}
	if (its_id == "SGT" && eqtName == "Generator")
	{
		sEqt_Type = "GEN";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Strobe Light")
	{
		sEqt_Type = "STE";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "LED")
	{
		sEqt_Type = "LED";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "ECS Calendar")
	{
		sEqt_Type = "CAL";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Beacon Lighting")
	{
		sEqt_Type = "BEA";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Jet Fan")
	{
		sEqt_Type = "JFN";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Lane Use Sign")
	{
		sEqt_Type = "LUS";
		SGTTaggingStatus(sEqt_Type);
	}

	if (its_id == "SGT" && eqtName == "Air Condition")
	{
		sEqt_Type = "ACM";
		SGTTaggingStatus(sEqt_Type);
	}
	
	else{
		for (i  = TAG_EA_START; i <= TAG_EA_END; ++i) {
			CString msg;
			if(eqtName == stTaggingCtl[i].sDesc) {
				sEqt_Type = stTaggingCtl[i].sType;
				if (sEqt_Type.GetLength() > 0) { //read data from OIE
					CIWApp *pIWApp = (CIWApp*) AfxGetApp();
					aEMASEqtInfo.RemoveAll(); //clear buffer
					
					if (pIWApp->pITSEquipCtrl->Get_EqtListITS(sEqt_Type, its_id, &aEAEqtInfo) == FALSE) {
						IWErrorMsgDlg ErrorDlg;
						ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
						ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
						ErrorDlg.DoModal();
					}
					else {
						for (j = 0; j < aEAEqtInfo.GetSize(); j++) {
							stEAEqtInfo = aEAEqtInfo[j];
							CString eqpt_code = stEAEqtInfo.eqpt_code;
							CString eqpt_desc = stEAEqtInfo.eqpt_desc; 
							unsigned short tagging = stEAEqtInfo.tagging;
							log.InsertLog("Tagging", "CTaggingDlg::GetEqtTaggingListITS()", "EqtId = " 
								+ eqpt_code + " Tagging = " + StringUtil::toString(tagging));
							
							CString sTagModeDesc;
							if (tagging == 1) 
								sTagModeDesc = "1 - The plant is controlled and monitored";
							if (tagging == 2) 
								sTagModeDesc = "2 - The plant is only monitored";
							if (tagging == 3) 
								sTagModeDesc = "3 - The plant is neither controlled nor monitored";
							
							m_TaggingList.InsertItem(0, eqpt_code, eqpt_desc, sTagModeDesc);
						}
					}
				}
			}
			else
			{
				ClearDisplay();
			}
		}
	}

	//EA
	


/*	//PGS
	for (i  = TAG_PGS_START; i <= TAG_PGS_END; ++i) {
		if(eqtName == stTaggingCtl[i].sDesc) {
			sEqt_Type = stTaggingCtl[i].sType;
			if (sEqt_Type.GetLength() > 0) {
				//read data from OIE
				CIWApp *pIWApp = (CIWApp*) AfxGetApp();
				aEMASEqtInfo.RemoveAll(); //clear buffer
				if (pIWApp->pITSEquipCtrl->Get_EqtListITS(sEqt_Type, its_id, &aPGSEqtInfo)
						== FALSE) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
					ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
					ErrorDlg.DoModal();
				}
				else {
					for (j = 0; j < aPGSEqtInfo.GetSize(); j++) {
						stPGSEqtInfo = aPGSEqtInfo[j];
						CString sEqtId = stPGSEqtInfo.sEqtId;
						CString sEqtDesc = stPGSEqtInfo.sEqtDesc;
						unsigned short rTagging = stPGSEqtInfo.rTagging;

						CString sTagModeDesc;
						if (rTagging == 1) sTagModeDesc = "1 - The plant is controlled and monitored";
						if (rTagging == 2) sTagModeDesc = "2 - The plant is only monitored";
						if (rTagging == 3) sTagModeDesc = "3 - The plant is only monitored";

						m_TaggingList.InsertItem(0, sEqtId, sEqtDesc, sTagModeDesc);
					}
				}
			}
		}
		else
		{
			ClearDisplay();
		}
	}

}*/
}
void CTaggingDlg::WVTTaggingStatus(CString sEqt_Type){			//WangDa created for WVT version
	int j;
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	if (pIWApp->pITSEquipCtrl->Get_EqtListITS(sEqt_Type, "ST",  &aEMASEqtInfo) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
		ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		
		for (j = 0; j < aEMASEqtInfo.GetSize(); j++) {
				stEMASEqtInfo = aEMASEqtInfo[j];
				if (stEMASEqtInfo.rZONE_ID != WVT_ZONE)
					continue;				
				CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
				CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
				unsigned short rTagging = stEMASEqtInfo.rTagging;
				CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
				CString sDIR = GetDirectionName(stEMASEqtInfo.rDIR);
				CString sKM_MARK;
				sKM_MARK.Format("%f", stEMASEqtInfo.fKM_MARK);
				CString sZONE_ID;
				sZONE_ID.Format("%d", stEMASEqtInfo.rZONE_ID);
				
				CString sTagModeDesc = "Unknown";
				if (rTagging == 1) 
					sTagModeDesc = "1 - The plant is controlled and monitored";
				if (rTagging == 2) 
					sTagModeDesc = "2 - The plant is only monitored";
				if (rTagging == 3) 
					sTagModeDesc = "3 - The plant is neither controlled nor monitored";
				
				m_TaggingList.InsertItem(0, sEQT_ID, sEQT_Name, sTagModeDesc);
		}
	}
}

void CTaggingDlg::SGTTaggingStatus(CString sEqt_Type){			//Zhenbiao created for SGT version
	int j;
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	if (pIWApp->pITSEquipCtrl->Get_EqtListITS(sEqt_Type, "ST",  &aEMASEqtInfo) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
		ErrorDlg.m_sMsg = "Equipment list <Type: " + sEqt_Type + "> load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		
		for (j = 0; j < aEMASEqtInfo.GetSize(); j++) {
			stEMASEqtInfo = aEMASEqtInfo[j];
			if (stEMASEqtInfo.rZONE_ID != SGT_ZONE)
				continue;				
			CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
			CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
			unsigned short rTagging = stEMASEqtInfo.rTagging;
			CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
			CString sDIR = GetDirectionName(stEMASEqtInfo.rDIR);
			CString sKM_MARK;
			sKM_MARK.Format("%f", stEMASEqtInfo.fKM_MARK);
			CString sZONE_ID;
			sZONE_ID.Format("%d", stEMASEqtInfo.rZONE_ID);
			
			CString sTagModeDesc = "Unknown";
			if (rTagging == 1) 
				sTagModeDesc = "1 - The plant is controlled and monitored";
			if (rTagging == 2) 
				sTagModeDesc = "2 - The plant is only monitored";
			if (rTagging == 3) 
				sTagModeDesc = "3 - The plant is neither controlled nor monitored";
			
			m_TaggingList.InsertItem(0, sEQT_ID, sEQT_Name, sTagModeDesc);
		}
	}
}

void CTaggingDlg::SendEquipmentControl_ST(CString sEquipID)
{
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL stRemoteCtrl;

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	if (pFrame->bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "ST system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	if (m_TaggingMode != "")
	{
		//set parameters
		stRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		stRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		stRemoteCtrl.EquipID = sEquipID;
		stRemoteCtrl.CtrlTypeCode = CONTROL_TYPE_CODE_CDG;
		stRemoteCtrl.NewValue = m_TaggingMode;
		stRemoteCtrl.Comments = m_sEditComment;

		tReply.sCommandID = stRemoteCtrl.CmdID;
		tReply.sControlType = stRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName = "CDG";
		tReply.sEqtID = sEquipID;
		cmdReplyList.Add(tReply);

		// write data to OIE
		if (pApp->pITSEquipCtrl->ST_Remote_Ctrl_Tagging(stRemoteCtrl) == FALSE)
		{
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Equipment Tagging Configuration";
			ErrorDlg.m_sMsg = "Equipment status <ID: " 
				+ sSelEquipID + "> update failed ! ";
			ErrorDlg.DoModal();
		}
		else {
			pTagModeButtion1->EnableWindow(false);
			pTagModeButtion2->EnableWindow(false);
			pTagModeButtion3->EnableWindow(false);
			m_TagChangeApply.EnableWindow(false);
			LRESULT result;
			OnClickTagEqtList(NULL, &result);
			m_cCDGRes.SetWindowText("Success");
		}
	}
	else {
		m_cCDGRes.SetWindowText("Not sent");
	}
}
