// EnvironMeasureListDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EnvironMeasureListDlg.h"
#include "afxtempl.h"
#include "MainFrm.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEnvironMeasureListDlg dialog
const unsigned int FLAG = 1;
CArray <CEnvironMeasureListDlg::All_Equipment_Type, CEnvironMeasureListDlg::All_Equipment_Type> CEnvironMeasureListDlg::EmasEqtC;
CArray <CEnvironMeasureListDlg::All_Equipment_Type, CEnvironMeasureListDlg::All_Equipment_Type> CEnvironMeasureListDlg::EmasEqtC_Backup;


CEnvironMeasureListDlg::CEnvironMeasureListDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEnvironMeasureListDlg::IDD, pParent)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
    
}

void CEnvironMeasureListDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEnvironMeasureListDlg)
	DDX_Control(pDX, IDC_LISTFILTER, m_EnvFilterLst);
	DDX_Control(pDX, IDC_ENVTREELST, m_EnvTreeFilterLst);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEnvironMeasureListDlg, CDialog)
	//{{AFX_MSG_MAP(CEnvironMeasureListDlg)
	ON_NOTIFY(TVN_SELCHANGED, IDC_ENVTREELST, OnSelchangedEnvtreelst)
	ON_BN_CLICKED(IDC_SELONE, OnClickSelone)
	ON_BN_CLICKED(IDC_SELALL, OnClickSelall)
	ON_BN_CLICKED(IDC_REMOVEALL, OnClickRemoveall)
	ON_BN_CLICKED(IDC_REMOVEONE, OnClickRemoveone)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////

void CEnvironMeasureListDlg::InitArray()
{
	All_Equipment_Type tmpAlarm;
	EmasEqtC.RemoveAll();
		
//	Jet Fan
	tmpAlarm.sName = "Jet Fan";
	tmpAlarm.sAbbrev = "jfa";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Tunnel Section";
	tmpAlarm.sAbbrev = "tsf";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Anemometer";
	tmpAlarm.sAbbrev = "ane";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Carbon Monoxide Meter (Int)";
	tmpAlarm.sAbbrev = "cot";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Carbon Monoxide Meter (Ext)";
	tmpAlarm.sAbbrev = "coe";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Visibility Meter";
	tmpAlarm.sAbbrev = "vis";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Fan Panel Power";
	tmpAlarm.sAbbrev = "fpp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Fan Panel Emergency";
	tmpAlarm.sAbbrev = "fpe";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
		
	
//	Air Con
	tmpAlarm.sName = "Split Air Con";
	tmpAlarm.sAbbrev = "air";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Room Temperature";
	tmpAlarm.sAbbrev = "rtp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	

//	Lightings
	tmpAlarm.sName = "Photometer and Boost Lighting";
	tmpAlarm.sAbbrev = "pho";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Boost Lighting Switching Unit";
	tmpAlarm.sAbbrev = "bsw";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Boost Lighting Group of a Switching Unit";
	tmpAlarm.sAbbrev = "blg";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Lighting Panel";
	tmpAlarm.sAbbrev = "lpa";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Line Lighting Control for North tunnel";
	tmpAlarm.sAbbrev = "lln";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Line Lighting Control for South tunnel";
	tmpAlarm.sAbbrev = "lls";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Line Lighting Switching";
	tmpAlarm.sAbbrev = "lsw";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);


//	Drainage
	tmpAlarm.sName = "Tunnel Main Pump";
	tmpAlarm.sAbbrev = "tmp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Tunnel Main Sump";
	tmpAlarm.sAbbrev = "tms";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "De-watering Pump";
	tmpAlarm.sAbbrev = "dwp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "De-watering Sump";
	tmpAlarm.sAbbrev = "dws";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Cleaning Pump";
	tmpAlarm.sAbbrev = "clp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Cleaning Sump";
	tmpAlarm.sAbbrev = "cls";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

//	Door and Staircases
	tmpAlarm.sName = "Vehicle Door";
	tmpAlarm.sAbbrev = "vdo";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Pedestrian Door";
	tmpAlarm.sAbbrev = "pdo";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Breaching Inlet Door";
	tmpAlarm.sAbbrev = "bre";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Emergency Staircase";
	tmpAlarm.sAbbrev = "sta";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Pressurization Fan";
	tmpAlarm.sAbbrev = "pfa";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "ES Normal Fan";
	tmpAlarm.sAbbrev = "nfa";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	

//	Power
	tmpAlarm.sName = "HV Public Utility Incoming Feeder Voltage";
	tmpAlarm.sAbbrev = "hiv";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "HV Public Utility Incoming Feeder Current";
	tmpAlarm.sAbbrev = "hic";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "HV Public Utility Incoming Feeder Power and Breaker";
	tmpAlarm.sAbbrev = "hip";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "High Voltage Bus Coupler";
	tmpAlarm.sAbbrev = "hvb";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "High Voltage Outgoing Feeder";
	tmpAlarm.sAbbrev = "hvo";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "High Voltage Incoming Feeder from other building";
	tmpAlarm.sAbbrev = "hio";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "High Voltage Transformer Feeder";
	tmpAlarm.sAbbrev = "hvf";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "High Voltage Transformer Monitoring";
	tmpAlarm.sAbbrev = "hvm";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "High Voltage DC Power Device";
	tmpAlarm.sAbbrev = "hvp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV MDB Incoming Feeder";
	tmpAlarm.sAbbrev = "lmi";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV MDB Outgoing Feeder";
	tmpAlarm.sAbbrev = "lmo";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV MDB Under voltage relay";
	tmpAlarm.sAbbrev = "uvr";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV DC Power Device";
	tmpAlarm.sAbbrev = "dcp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Diesel Generator";
	tmpAlarm.sAbbrev = "gen";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Automatic Transfer Switch";
	tmpAlarm.sAbbrev = "ats";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Manual Transfer Switch";
	tmpAlarm.sAbbrev = "mts";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Emergency Panel Outgoing Feeder";
	tmpAlarm.sAbbrev = "epo";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV UPS";
	tmpAlarm.sAbbrev = "ups";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);


	tmpAlarm.sName = "LV UPS Normal Circuit Breaker";
	tmpAlarm.sAbbrev = "unb";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV UPS Maintenance Circuit Breaker";
	tmpAlarm.sAbbrev = "umb";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);


	tmpAlarm.sName = "LV UPS Under Voltage Relay";
	tmpAlarm.sAbbrev = "upv";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);


	tmpAlarm.sName = "LV Annunciator panel";
	tmpAlarm.sAbbrev = "ann";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Emergency panel under-voltage relay";
	tmpAlarm.sAbbrev = "epu";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Bus Coupler";
	tmpAlarm.sAbbrev = "bcp";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);



    tmpAlarm.sName = "Fire";
	tmpAlarm.sAbbrev = "fir";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
   	tmpAlarm.sName = "Callin(Fire)";
	tmpAlarm.sAbbrev = "cifire";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Callin(PMCS)";
	tmpAlarm.sAbbrev = "cipmcs";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

    
 
	//FCT
	tmpAlarm.sName = "FCT Reading";
	tmpAlarm.sAbbrev = "FCT_Reading";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
   
	tmpAlarm.sName = "FCT Fire";
	tmpAlarm.sAbbrev = "FCT_Fire";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Callin(FCT)";
	tmpAlarm.sAbbrev = "cist";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	/*----------WangDa added for WVT version--------------*/
	tmpAlarm.sName = "WVT Reading";
	tmpAlarm.sAbbrev = "WVT_Reading";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "WVT Fire";
	tmpAlarm.sAbbrev = "WVT_Fire";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Callin(WVT)";
	tmpAlarm.sAbbrev = "cist";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	/*----------WangDa added for TT172---------------------*/
	tmpAlarm.sName = "Fire Cabinet in Tunnel";
	tmpAlarm.sAbbrev = "fct";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Main Fire Alarm Panel";
	tmpAlarm.sAbbrev = "map";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Sub Alarm Panel";
	tmpAlarm.sAbbrev = "sap";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Gas Sensor Monitoring";
	tmpAlarm.sAbbrev = "gsm";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Common Alarm In 22kV Switchgear";
	tmpAlarm.sAbbrev = "cas";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "CS Interruptible Power Supply";
	tmpAlarm.sAbbrev = "cup";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	/*----------Zhenbiao added for SGT version--------------*/
	tmpAlarm.sName = "SGT Reading";
	tmpAlarm.sAbbrev = "SGT_Reading";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "SGT Fire";
	tmpAlarm.sAbbrev = "SGT_Fire";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
	
	tmpAlarm.sName = "Callin(SGT)";
	tmpAlarm.sAbbrev = "cist";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	/*----------New EMAS Power equipment--------------*/
	tmpAlarm.sName = "LV Manual Transfer Switch with Trip Indication";
	tmpAlarm.sAbbrev = "mtt";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "LV Auto Transfer Switch with Trip Indication";
	tmpAlarm.sAbbrev = "att";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Intermediate Loop Feeder Cubicle with Earth Switch";
	tmpAlarm.sAbbrev = "hbc";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);

	tmpAlarm.sName = "Intermediate Loop Feeder Cubicle";
	tmpAlarm.sAbbrev = "hbd";
	tmpAlarm.nStatus = FLAG;
	EmasEqtC.Add(tmpAlarm);
}


//////////////////////////////////////////////////////////////////////////

// CEnvironMeasureListDlg message handlers
CString sItemText;
int nRow=-1;

BOOL CEnvironMeasureListDlg::OnInitDialog() 
{

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CControllableDialog::OnInitDialog();			//*YL*
	
    InitTree();  /* Initialize the Tree */
	InitList(); /*  Initialize the List */
	
    EmasEqtC_Backup.Copy(EmasEqtC) ;

	return TRUE; 
}

void CEnvironMeasureListDlg::OnSelchangedEnvtreelst(NMHDR* pNMHDR, LRESULT* pResult) 
{
	NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;
	HTREEITEM hIT = pNMTreeView->itemNew.hItem;
	sItemText = m_EnvTreeFilterLst.GetItemText(hIT);

    // 01/03/2006 
	nRow = -1 ;

	for (int tempVar=0;tempVar<EmasEqtC.GetSize();tempVar++)
	{
		if (EmasEqtC[tempVar].sName.Compare(sItemText)==0) nRow=tempVar;
	}
	*pResult = 0;
}

void CEnvironMeasureListDlg::OnClickSelone() 
{

//////////////////////////////////////////////////////////////////////////
	CReportCtrl *pList=&m_EnvFilterLst;

	if (nRow <0)
	{
		return;
	}

	else
	{
		if (EmasEqtC[nRow].nStatus == 0)
		      pList->InsertItem(0,EmasEqtC[nRow].sName);
		EmasEqtC[nRow].nStatus = 1;
		//01/03/2006
		nRow =-1;
	}
	
//////////////////////////////////////////////////////////////////////////


}

void CEnvironMeasureListDlg::OnClickSelall() 
{
	CReportCtrl *pList=&m_EnvFilterLst;
	
	for (int i=0;i<EmasEqtC.GetSize();i++)
	{
		if (EmasEqtC[i].nStatus == 0)
		{
			pList->InsertItem(0,EmasEqtC[i].sName);
	        //01/03/2006
			EmasEqtC[i].nStatus = 1;
		}
		
	}

}

void CEnvironMeasureListDlg::OnClickRemoveall() 
{
	CReportCtrl *pList=&m_EnvFilterLst;
	pList->DeleteAllItems();

	for (int i=0;i<EmasEqtC.GetSize();i++)
	{
		EmasEqtC[i].nStatus = 0;
	}

  // 01/03/2006 
	nRow = -1 ;
}

void CEnvironMeasureListDlg::OnClickRemoveone() 
{
	CReportCtrl *pList=&m_EnvFilterLst;
	int nCount = pList->GetSelectedItemCount();
	CString str;
	int nSel(-1);
	if (nCount <=0)
	{
		return;
	}

	else
	{
		while(nCount>0)
		{
		nSel = pList->GetFirstSelectedItem(-1);
		str = pList->GetItemText(nSel,0);

		for (int i=0;i<EmasEqtC.GetSize();i++)
		{
			if (EmasEqtC[i].sName.Compare(str) == 0)
			{
				EmasEqtC[i].nStatus = 0;
				break;
			}
		}

		pList->DeleteItem(nSel);	
		pList->MoveUp(nSel+1,1);
		nCount--;
		}
	}
	

}

void CEnvironMeasureListDlg::OnOK() 
{
  //01/03/2006 ////////////////////
  EmasEqtC_Backup.Copy(EmasEqtC);

  /////////////////////////////////////////////////
	CDialog::OnOK();
}

void CEnvironMeasureListDlg::InitTree()
{
	
	HTREEITEM stEMAS,stST, stEquiClass_Vent,	stEquiClass_AirCon, stEquiClass_Lightg, stEquiClass_Drainage;
	HTREEITEM stEquiClass_DS , stEquiClass_Power,stEquiClass_Fire,stEquiClass_Callin; 
	HTREEITEM stWSV;								//WangDa added for WVT version
	HTREEITEM stSGT;								//Zhenbiao added for SGT version

    m_EnvTreeFilterLst.DeleteAllItems();
    
	stEMAS=m_EnvTreeFilterLst.InsertItem("EMAS",0,0);	
	stST=m_EnvTreeFilterLst.InsertItem("FCT",0,0);
	stWSV=m_EnvTreeFilterLst.InsertItem("WVT",0,0);       //WangDa added for WVT version
	stSGT=m_EnvTreeFilterLst.InsertItem("SGT",0,0);       //Zhenbiao added for SGT version


	stEquiClass_Vent=m_EnvTreeFilterLst.InsertItem("Ventilation",2,2,stEMAS);	
	stEquiClass_AirCon=m_EnvTreeFilterLst.InsertItem("Air Con",2,2,stEMAS);
	stEquiClass_Lightg=m_EnvTreeFilterLst.InsertItem("Lighting",2,2,stEMAS);
	stEquiClass_Drainage=m_EnvTreeFilterLst.InsertItem("Drainage",2,2,stEMAS);
	stEquiClass_DS=m_EnvTreeFilterLst.InsertItem("Door & Staircase",2,2,stEMAS);
	stEquiClass_Power=m_EnvTreeFilterLst.InsertItem("Power",2,2,stEMAS);
	stEquiClass_Fire=m_EnvTreeFilterLst.InsertItem("Fire Alarm",2,2,stEMAS);
    stEquiClass_Callin=m_EnvTreeFilterLst.InsertItem("Call in Alarm",2,2,stEMAS);  

	int strLength=0;
	int nCount=0;
	
	for (nCount=0;nCount<=7; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_Vent);
	}
	for (nCount=8;nCount<=9; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_AirCon);
	}
	for (nCount=10;nCount<=16; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_Lightg);
	}
	for (nCount=17;nCount<=22; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_Drainage);
	}
	for (nCount=23;nCount<=28; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_DS);
	}
	for (nCount=29;nCount<=52; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_Power);
	}

	for (nCount=71;nCount<=74;nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stEquiClass_Power);
	}
/*----------------WangDa added for TT172-------------*/
	m_EnvTreeFilterLst.InsertItem(EmasEqtC[53].sName,3,3, stEquiClass_Fire);
	m_EnvTreeFilterLst.InsertItem(EmasEqtC[63].sName,3,3, stEquiClass_Fire);
	m_EnvTreeFilterLst.InsertItem(EmasEqtC[64].sName,3,3, stEquiClass_Fire);
	m_EnvTreeFilterLst.InsertItem(EmasEqtC[65].sName,3,3, stEquiClass_Fire);
	m_EnvTreeFilterLst.InsertItem(EmasEqtC[62].sName,3,3, stEquiClass_DS);

	m_EnvTreeFilterLst.InsertItem(EmasEqtC[54].sName,3,3, stEquiClass_Callin);
	m_EnvTreeFilterLst.InsertItem(EmasEqtC[55].sName,3,3, stEquiClass_Callin);


	for (nCount=56;nCount<=58; nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stST);
	}
	
	for (nCount=59;nCount<=61;nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stWSV);

	}
	for (nCount=68;nCount<=70;nCount++)
	{
		m_EnvTreeFilterLst.InsertItem(EmasEqtC[nCount].sName,3,3, stSGT);
	}
}



void CEnvironMeasureListDlg::InitList()
{
	CReportCtrl *pList=&m_EnvFilterLst;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Filter Type ,500"));


	for (int i=0;i<EmasEqtC.GetSize();i++)
	{
		if (EmasEqtC[i].nStatus == 1)
			pList->InsertItem(0,EmasEqtC[i].sName);
	}
}


void CEnvironMeasureListDlg::OnCancel() 
{	
	EmasEqtC.Copy(EmasEqtC_Backup);
	CDialog::OnCancel();	//*YL*

}


void CEnvironMeasureListDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);	//*YL*
}
