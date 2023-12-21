// UMHSelSGT.cpp : implementation file
/********************************************************************
created:	2014/06/10
author:		Zhenbiao

purpose:	SGT UMH SGT
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "UMHSelSGT.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUMHSelSGT dialog


CUMHSelSGT::CUMHSelSGT(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUMHSelSGT::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelSGT)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	pApp = (CIWApp*) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
}


void CUMHSelSGT::DoDataExchange(CDataExchange* pDX)
{
	CControllableDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelSGT)
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	DDX_Control(pDX, IDC_LIST, m_List);	
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUMHSelSGT, CControllableDialog)
	//{{AFX_MSG_MAP(CUMHSelSGT)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSelSGT message handlers
BOOL CUMHSelSGT::OnInitDialog()
{
	CDialog::OnInitDialog();

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	InitListHeader();
	InitEqtArray();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CUMHSelSGT::OnCancel()
{
	// TODO: Add extra cleanup here

	CDialog::OnCancel();
}

void CUMHSelSGT::OnOK()
{
	// TODO: Add extra validation here
	// Save the equipment ID
	int nSel = m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel <0)
		return;
	sEquipment_ID = m_List.GetItemText(nSel, 0);
	sEquipment_Type = m_List.GetItemText(nSel, 3);
	CDialog::OnOK();
}

void CUMHSelSGT::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,120;Equipment,150; Location,200;Type,50;Falure Class,100"));
	pList->HideHeaderColumn("Type",TRUE);
}

void CUMHSelSGT::InitEqtArray()
{

	HTREEITEM	sCam, sAVMS, sLUS, sETS,  sJFN,sLighting, sRBBI, sDoor,sTMD ,sACP, sAIDS, sAVRS, sDLCP, sDMCP, sDPCP, sDRPU, sDSV,sFAF, sVBB; 
	HTREEITEM   sFELS,sFCPP, sFGDP, sFMR, sHFS, sHGV, sIASCT, sJOP, sLSC, sMGW, sMSB, sOMR, sPTZ, sRBBS, sRCK, sRIO, sSBD, sTLC, sTS;	
	HTREEITEM	sPlant_air, sPlant_power, sPlant_pump, sPlant_fire,
		        sPlant_gen, sPlant_ias, sPlant_vent, sPlant_mpx,
				sPlant_trp, sPlant_aircon,
				sDTCP,sDTSP,sWWCP, sETST,
				sLED,sMGP,sDTV,sIVRS,sPNS,sRTR,sSCDF,sTNS,sIPTZ,sLBS,sCB,sUPS,sCGP,sFMAP,sCIS,sIASC,sIASS,sERBG,sDCS; //only for SGT
	            

	//Follow the sequence of SGT technical alarm filter
	InitTreeRootItem(TVI_ROOT,&sJFN,_T("Jet Fan"),0);
	InitTreeRootItem(TVI_ROOT,&sPlant_air,_T("Air Monitoring System"),0);
	InitTreeRootItem(TVI_ROOT,&sPlant_aircon,_T("Air Condition System"),0);
	InitTreeRootItem(TVI_ROOT,&sACP,_T("Aircon Control Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sFAF,_T("Fresh Air Fan"),0);
	InitTreeRootItem(TVI_ROOT,&sPlant_vent,_T("Mechanical Fan"),0);
	InitTreeRootItem(TVI_ROOT,&sLighting,_T("Tunnel Lighting System"),0);
	InitTreeRootItem(TVI_ROOT,&sLED, _T("LED"),0);
	InitTreeRootItem(TVI_ROOT,&sCB, _T("Circuit Breaker"),0);
	InitTreeRootItem(TVI_ROOT,&sPlant_pump,_T("Fuel Pump"),0);
	InitTreeRootItem(TVI_ROOT,&sPlant_gen,_T("Generator"),0);
	InitTreeRootItem(TVI_ROOT,&sMGP, _T("M-Gen Panel for MSB"),0);
	InitTreeRootItem(TVI_ROOT,&sMSB,_T("Main Circuit Breaker"),0);
	InitTreeRootItem(TVI_ROOT,&sSBD,_T("Sub Board"),0);
	InitTreeRootItem(TVI_ROOT,&sUPS,_T("UPS"),0);
	InitTreeRootItem(TVI_ROOT,&sCGP,_T("Clean Gas Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sFCPP, _T("Fallback Control Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sFGDP,_T("Flammable Gas Detector Control Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sFMAP,_T("Fire Main Alarm Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sHFS,_T("Hydrant Flow Switch"),0);
	InitTreeRootItem(TVI_ROOT,&sHGV,_T("Hydrant Gate Valve"),0);
	InitTreeRootItem(TVI_ROOT,&sDLCP,_T("Deluge Local Control Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sDMCP,_T("Deluge Master Control Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sDPCP,_T("Deluge Pump Control Panel"),0);
	InitTreeRootItem(TVI_ROOT,&sDSV,_T("Deluge Solenoid Valve"),0);
	InitTreeRootItem(TVI_ROOT,&sDTV, _T("Deluge Test Valve"),0);
	InitTreeRootItem(TVI_ROOT,&sJOP,_T("Jockey Pump"),0);
	InitTreeRootItem(TVI_ROOT,&sCIS,_T("CBN Switch"),0);
	InitTreeRootItem(TVI_ROOT,&sETS,_T("Emergency Telephone"),0);
	InitTreeRootItem(TVI_ROOT,&sETST, _T("ETS Tester Workstation"),0);
	InitTreeRootItem(TVI_ROOT,&sFMR,_T("FM RBBI System"),0);
	InitTreeRootItem(TVI_ROOT,&sIVRS, _T("Integrated Voice Recording System"),0);
	InitTreeRootItem(TVI_ROOT,&sMGW,_T("Media Gateway"),0);
	InitTreeRootItem(TVI_ROOT,&sOMR,_T("O&M Radio Repeater"),0);
	InitTreeRootItem(TVI_ROOT,&sPNS, _T("PMCS Niche Switch"),0);
	InitTreeRootItem(TVI_ROOT,&sRBBS,_T("RBBI Server"),0);
	InitTreeRootItem(TVI_ROOT,&sRCK, _T("Rack"),0);
	InitTreeRootItem(TVI_ROOT,&sRTR, _T("Router"),0);
	InitTreeRootItem(TVI_ROOT,&sSCDF, _T("SCDF Radio Sub System"),0);
	InitTreeRootItem(TVI_ROOT,&sTNS, _T("TCMS Niche Switch"),0);
	InitTreeRootItem(TVI_ROOT,&sIASC, _T("Intrusion Alarm System Camera"),0);
	InitTreeRootItem(TVI_ROOT,&sIASS, _T("IAS Server"),0);
	InitTreeRootItem(TVI_ROOT,&sIPTZ, _T("IAS CCTV Camera"),0);
	InitTreeRootItem(TVI_ROOT,&sERBG, _T("Entrance Ramp Barrier Group"),0);
	InitTreeRootItem(TVI_ROOT,&sTS,_T("Traffic Signal"),0);
	InitTreeRootItem(TVI_ROOT,&sLBS, _T("Light Box Sign"),0);
	InitTreeRootItem(TVI_ROOT,&sDRPU,_T("Dual Redundant Processing Unit"),0);
	InitTreeRootItem(TVI_ROOT,&sRIO, _T("Remote I/O"),0);
	InitTreeRootItem(TVI_ROOT,&sAIDS,_T("AIDS"),0);
	InitTreeRootItem(TVI_ROOT,&sCam,_T("Detection Camera"),0);
	InitTreeRootItem(TVI_ROOT,&sAVMS,_T("AVMS"),0); 
	InitTreeRootItem(TVI_ROOT,&sTMD,_T("EVMS"),0);
	InitTreeRootItem(TVI_ROOT,&sLUS,_T("LUS"),0);
	InitTreeRootItem(TVI_ROOT,&sPTZ,_T("Pan-Tilt Zoom Camera"),0);
	InitTreeRootItem(TVI_ROOT,&sDCS,_T("Domain Controller Server"),0);
	InitTreeRootItem(TVI_ROOT,&sFELS,_T("Front End Logic Server"),0);

	
// 	InitTreeRootItem(TVI_ROOT,&sAVRS,_T("Automatic Voice Recording & Playback System"),0);
// 	InitTreeRootItem(TVI_ROOT,&sRBBI,_T("RBIW"),0);
// 	InitTreeRootItem(TVI_ROOT,&sLSC,_T("Logic Sequential Controller"),0);
// 	InitTreeRootItem(TVI_ROOT,&sDoor,_T("Door"),0);
// 	InitTreeRootItem(TVI_ROOT,&sTLC,_T("Tunnel Lighting Controller"),0);
// 	InitTreeRootItem(TVI_ROOT,&sPlant_power,_T("Power"),0);
// 	InitTreeRootItem(TVI_ROOT,&sPlant_fire,_T("Fire"),0);
// 	InitTreeRootItem(TVI_ROOT,&sPlant_ias,_T("Intrusion Alarm"),0);
// 	InitTreeRootItem(TVI_ROOT,&sIASCT,_T("Intrusion Alarm System Controller"),0);
// 	InitTreeRootItem(TVI_ROOT,&sPlant_mpx,_T("Multiplexer"),0);
// 	InitTreeRootItem(TVI_ROOT,&sPlant_trp,_T("Tetrapol Repeater"),0);
// 	InitTreeRootItem(TVI_ROOT,&sVBB,_T("Video Backbone"),0);
// 	InitTreeRootItem(TVI_ROOT,&sWWCP, _T("Waste Water Drainage Control Panel"),0);
// 	InitTreeRootItem(TVI_ROOT,&sDTSP, _T("Deluge Drainage Sump Pit"),0);
// 	InitTreeRootItem(TVI_ROOT,&sDTCP, _T("Deluge Drainage Pump Control Panel"),0);

}

BOOL CUMHSelSGT::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam)
{
	char* pTitle;
	pTitle = strdup((LPCSTR)sTitle);

	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.hInsertAfter = TVI_LAST;
	TreeCtrlItem.item.mask = TVIF_TEXT | TVIF_PARAM;
	TreeCtrlItem.item.pszText = pTitle;
	TreeCtrlItem.item.lParam = lParam;
	*hItem = m_SelectTree.InsertItem(&TreeCtrlItem);

	free(pTitle);
	return TRUE;
}

BOOL CUMHSelSGT::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
{
	char* pTitle;
	pTitle = strdup((LPCSTR)sTitle);

	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.item.pszText =pTitle;
	TreeCtrlItem.item.lParam = lParam;
	m_SelectTree.InsertItem(&TreeCtrlItem);

	free(pTitle);
	return TRUE;
}

void CUMHSelSGT::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;

	CString sItemText = _T("");
	CString tempStr,sAbbrev;

	HTREEITEM hIT = pNMTreeView->itemNew.hItem;
		// Get Equipment list from CORBA
	sItemText = m_SelectTree.GetItemText(hIT);

	//	tempStr = GetAbbrevName(sItemText);

	aFCTEqtInfo.RemoveAll(); //clear buffer

	m_List.SetRedraw(FALSE);


	if(sItemText == "Jet Fan"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("JFN",sItemText);
	}else if(sItemText == "Air Monitoring System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("AMS",sItemText);
	}else if(sItemText == "Air Condition System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ACM",sItemText);
	}else if(sItemText == "Aircon Control Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ACP",sItemText);
	}else if(sItemText == "Fresh Air Fan"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FAF",sItemText);
	}else if(sItemText == "Mechanical Fan"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("MVF",sItemText);
	}else if(sItemText == "Tunnel Lighting System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("TLC",sItemText);
	}else if(sItemText == "LED"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("LED",sItemText);
	}else if(sItemText == "Circuit Breaker"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("CB",sItemText);
	}else if(sItemText == "Fuel Pump"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FOP",sItemText);
	}else if(sItemText == "Generator"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("GEN",sItemText);
	}else if(sItemText == "M-Gen Panel for MSB"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("MGP",sItemText);
	}else if(sItemText == "Deluge Test Valve"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DTV",sItemText);
	}else if(sItemText == "Main Circuit Breaker"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("MSB",sItemText);
	}else if(sItemText == "Sub Board"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("SBD",sItemText);
	}else if(sItemText == "UPS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("UPS",sItemText);
	}else if(sItemText == "Clean Gas Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("CGP",sItemText);
	}else if(sItemText == "Fallback Control Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FCPP",sItemText);
	}else if(sItemText == "Flammable Gas Detector Control Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FGDP",sItemText);
	}else if(sItemText == "Fire Main Alarm Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FMAP",sItemText);
	}else if(sItemText == "Hydrant Flow Switch"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("HFS",sItemText);
	}else if(sItemText == "Hydrant Gate Valve"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("HGV",sItemText);
	}else if(sItemText == "Deluge Local Control Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DLCP",sItemText);
	}else if(sItemText == "Deluge Master Control Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DMCP",sItemText);
	}else if(sItemText == "Deluge Pump Control Panel"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DPCP",sItemText);
	}else if(sItemText == "Deluge Solenoid Valve"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DSV",sItemText);
	}else if(sItemText == "Deluge Test Valve"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DTV",sItemText);
	}else if(sItemText == "Jockey Pump"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("JOP",sItemText);
	}else if(sItemText == "CBN Switch"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("CIS",sItemText);
	}else if(sItemText == "Emergency Telephone"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ETS",sItemText);
	}else if(sItemText == "ETS Tester Workstation"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ETST",sItemText);
	}else if(sItemText == "FM RBBI System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FMR",sItemText);
	}else if(sItemText == "Integrated Voice Recording System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("IVRS",sItemText);
	}else if(sItemText == "Media Gateway"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("MGW",sItemText);
	}else if(sItemText == "O&M Radio Repeater"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("OMR",sItemText);
	}else if(sItemText == "PMCS Niche Switch"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("PNS",sItemText);
	}else if(sItemText == "RBBI Server"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("RBBI",sItemText);
	}else if(sItemText == "Rack"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("RCK",sItemText);
	}else if(sItemText == "Router"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("RTR",sItemText);
	}else if(sItemText == "SCDF Radio Sub System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("SCDF",sItemText);
	}else if(sItemText == "TCMS Niche Switch"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("TNS",sItemText);
	}else if(sItemText == "Intrusion Alarm System Camera"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("IASC",sItemText);
	}else if(sItemText == "IAS Server"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("IASS",sItemText);
	}else if(sItemText == "IAS CCTV Camera"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("IPTZ",sItemText);
	}else if(sItemText == "Entrance Ramp Barrier Group"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ERBG",sItemText);
	}else if(sItemText == "Traffic Signal"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("TS",sItemText);
	}else if(sItemText == "Light Box Sign"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("LBS",sItemText);
	}else if(sItemText == "Dual Redundant Processing Unit"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DRPU",sItemText);
	}else if(sItemText == "Remote I/O"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("RIO",sItemText);
	}else if(sItemText == "AIDS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("AIDS",sItemText);
	}else if(sItemText == "Detection Camera"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DET",sItemText);
	}else if(sItemText == "AVMS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("AVMS",sItemText);
	}else if(sItemText == "EVMS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("EVMS",sItemText);
	}else if(sItemText == "LUS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("LUS",sItemText);
	}else if(sItemText == "Pan-Tilt Zoom Camera"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("PTZ",sItemText);
	}else if(sItemText == "Domain Controller Server"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DCS",sItemText);
	}else if(sItemText == "Front End Logic Server"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FELS",sItemText);
	}else{
		m_List.DeleteAllItems();
		m_List.DeleteAllColumns();
	}
	
	m_List.SetRedraw(TRUE);
	m_List.Sort(0, TRUE);

	*pResult = 0;
}

void CUMHSelSGT::LoadEquipmentList(CString sAbbrev, CString sItemText)
{
	if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "ST", &aFCTEqtInfo) == FALSE) 
	{      
		//Wang Da     : Change the middle parameter to "ST" for WVT version
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "(" + sAbbrev + ")" + "> load failed ! "; 
		Dlg.m_sTitle = "Equipment Control";
		Dlg.DoModal();
	}
	else 
	{
		//m_List.DeleteAllColumns();
		for (int j = 0; j < aFCTEqtInfo.GetSize(); j++) 
		{
			stEMASEqtInfo = aFCTEqtInfo[j];
			if(stEMASEqtInfo.sEQT_ID.Find("_02_",0) != -1) //_02_ represents SGT Equipment 
			{
				CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
				CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
				CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
				CString sDIR , sKM_MARK;
				if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
					sDIR.Format("%d", stEMASEqtInfo.rDIR);
				
				if (stEMASEqtInfo.fKM_MARK >= 0.0)
					sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);

				m_List.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,
				pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);	
			}
		}
	}		
}
