// UMHSelFCT.cpp : implementation file
//
/*----------------WangDa created for WVT version-----------------*/
#include "stdafx.h"
#include "iw.h"
#include "UMHSelFCT.h"
#include "ITSEquipCtrl.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

CIWErrorLog log;
/////////////////////////////////////////////////////////////////////////////
// CUMHSelFCT dialog

CUMHSelFCT::CUMHSelFCT(CWnd* pParent /*=NULL*/)
	: CDialog(CUMHSelFCT::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelFCT)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	pApp = (CIWApp*) AfxGetApp();
}

void CUMHSelFCT::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelFCT)
	DDX_Control(pDX, IDC_LIST, m_List);
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CUMHSelFCT, CDialog)
	//{{AFX_MSG_MAP(CUMHSelFCT)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSelFCT message handlers

BOOL CUMHSelFCT::OnInitDialog()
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

void CUMHSelFCT::OnCancel()
{
	// TODO: Add extra cleanup here

	CDialog::OnCancel();
}

void CUMHSelFCT::OnOK()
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

void CUMHSelFCT::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,120;Equipment,150; Location,200;Type,50;Falure Class,100"));
	pList->HideHeaderColumn("Type",TRUE);
}

void CUMHSelFCT::InitEqtArray()
{

	HTREEITEM	sCam, sAVMS, sLUS, sETS,  sJFN,sLighting, sRBBI, sDoor,sTMD; 
	HTREEITEM   sPlant;
	
	HTREEITEM	sPlant_air, sPlant_power, sPlant_pump, sPlant_fire,
		        sPlant_gen, sPlant_ias, sPlant_vent, sPlant_mpx, sPlant_pabx,
				sPlant_trp;
	            
	InitTreeRootItem(TVI_ROOT,&sAVMS,_T("AVMS"),0); 
	InitTreeRootItem(TVI_ROOT,&sTMD,_T("TMD"),0);
	InitTreeRootItem(TVI_ROOT,&sCam,_T("Camera"),0);
	InitTreeRootItem(TVI_ROOT,&sLUS,_T("LUS"),0);
	InitTreeRootItem(TVI_ROOT,&sRBBI,_T("RBBI"),0);
	InitTreeRootItem(TVI_ROOT,&sETS,_T("Phone"),0);
	InitTreeRootItem(TVI_ROOT,&sJFN,_T("Jet Fan"),0);
	InitTreeRootItem(TVI_ROOT,&sDoor,_T("Door"),0);
    InitTreeRootItem(TVI_ROOT,&sLighting,_T("Lighting"),0);
	InitTreeRootItem(TVI_ROOT,&sPlant,_T("Plant Equipment"),0);
	InitTreeRootItem(sPlant,&sPlant_air,_T("Air"),0);
	InitTreeRootItem(sPlant,&sPlant_power,_T("Power"),0);
	InitTreeRootItem(sPlant,&sPlant_pump,_T("Pump"),0);
	InitTreeRootItem(sPlant,&sPlant_fire,_T("Fire"),0);
	InitTreeRootItem(sPlant,&sPlant_gen,_T("Generator"),0);
	InitTreeRootItem(sPlant,&sPlant_ias,_T("Intrusion Alarm"),0);
	InitTreeRootItem(sPlant,&sPlant_vent,_T("Ventilation Fan"),0);
	InitTreeRootItem(sPlant,&sPlant_mpx,_T("Multiplexer"),0);
	InitTreeRootItem(sPlant,&sPlant_pabx,_T("PABX System"),0);
	InitTreeRootItem(sPlant,&sPlant_trp,_T("Tetrapol Repeater"),0);



	/*int nSize  = tech_alarm.aAllEquipType.GetSize();

	for (int i =0; i <nSize; i++)
	{
		// only suitable for the st equipment 
		if (tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("ST") != 0)
			continue; 
		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("VMS") == 0)
		{
			InitTreeSubItem(sAVMS, tech_alarm.aAllEquipType[i].sName, 1);
		}
		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Camera") == 0)
		{
			InitTreeSubItem(sCam, tech_alarm.aAllEquipType[i].sName, 1);
		}
		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("LUS") == 0)
		{
			InitTreeSubItem(sLUS, tech_alarm.aAllEquipType[i].sName, 1);
		}
	
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("RBBI") == 0)
		{
			InitTreeSubItem(sRBBI, tech_alarm.aAllEquipType[i].sName, 1);
		}

		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Phone") == 0)
		{
			InitTreeSubItem(sETS, tech_alarm.aAllEquipType[i].sName, 1);
		}

		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Jet Fan") == 0)
		{
			InitTreeSubItem(sJFN, tech_alarm.aAllEquipType[i].sName, 1);
		}
	
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Door") == 0)
		{
			InitTreeSubItem(sDoor, tech_alarm.aAllEquipType[i].sName, 1);
		}
		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Lighting") == 0)
		{
			InitTreeSubItem(sLighting, tech_alarm.aAllEquipType[i].sName, 1);
		}

		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Plant") == 0)
		{
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Ventilation Fan") == 0)
			{
					InitTreeSubItem(sPlant_vent, tech_alarm.aAllEquipType[i].sName, 1);
			}
			
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Air") == 0)
			{
				InitTreeSubItem(sPlant_air, tech_alarm.aAllEquipType[i].sName, 1);
			}
			
		
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Power") == 0)
			{
					InitTreeSubItem(sPlant_power, tech_alarm.aAllEquipType[i].sName, 1);
			}


			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Pump") == 0)
			{
				InitTreeSubItem(sPlant_pump, tech_alarm.aAllEquipType[i].sName, 1);
			}
			
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Fire") == 0)
			{
				InitTreeSubItem(sPlant_fire, tech_alarm.aAllEquipType[i].sName, 1);
			}
			

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Generator") == 0)			
			{
				InitTreeSubItem(sPlant_gen, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Intrusion Alarm") == 0)			
			{
				InitTreeSubItem(sPlant_ias, tech_alarm.aAllEquipType[i].sName, 1);
			}
	        
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Mutiplexer") == 0)			
			{
				InitTreeSubItem(sPlant_mpx, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("PBX System") == 0)			
			{
				InitTreeSubItem(sPlant_pabx, tech_alarm.aAllEquipType[i].sName, 1);
			}
			
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Tetrapol Repeater") == 0)			
			{
				InitTreeSubItem(sPlant_trp, tech_alarm.aAllEquipType[i].sName , 1);
			}

			
		}
		
	
	}*/

}


BOOL CUMHSelFCT::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam)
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

BOOL CUMHSelFCT::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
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

void CUMHSelFCT::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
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
	
	if(sItemText == "AVMS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("AVMS",sItemText);
	}else if(sItemText == "TMD"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("TMD",sItemText);
	}else if(sItemText == "Camera"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DET",sItemText);
	}else if(sItemText == "LUS"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("LUS",sItemText);
	}else if(sItemText == "RBBI"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("RBBI",sItemText);
	}else if(sItemText == "Phone"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ETS",sItemText);
	}else if(sItemText == "Jet Fan"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("JFN",sItemText);
	}else if(sItemText == "Door"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("DOR",sItemText);
	}else if(sItemText == "Lighting"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("TLS",sItemText);
	}else if(sItemText == "Air"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("ACM",sItemText);
		LoadEquipmentList("AMS",sItemText);
	}else if(sItemText == "Power"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("CB",sItemText);
		LoadEquipmentList("UPS",sItemText);
	}else if(sItemText == "Pump"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FOP",sItemText);
	}else if(sItemText == "Fire"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("FAS",sItemText);
	}else if(sItemText == "Generator"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("GEN",sItemText);
	}else if(sItemText == "Intrusion Alarm"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("IAS",sItemText);
	}else if(sItemText == "Ventilation Fan"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("MVF",sItemText);
	}else if (sItemText == "Multiplexer"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("MPX",sItemText);
	}else if (sItemText == "PBX System"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("PABX",sItemText);
	}else if(sItemText == "Tetrapol Repeater"){
		m_List.DeleteAllItems();
		m_List.SetGridLines(TRUE);
		m_List.DeleteAllColumns();
		m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));
		LoadEquipmentList("TRP",sItemText);
	}else{
		m_List.DeleteAllItems();
		m_List.DeleteAllColumns();
	}	
	m_List.SetRedraw(TRUE);
	m_List.Sort(0, TRUE);

	*pResult = 0;
}

void CUMHSelFCT::LoadEquipmentList(CString sAbbrev, CString sItemText)
{
	
	if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "ST", &aFCTEqtInfo) == FALSE) {      //WangDa     : Change the middle parameter to "ST" for WVT version
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "(" + sAbbrev + ")" + "> load failed ! "; 
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}
		else {
			//m_List.DeleteAllColumns();
			for (int j = 0; j < aFCTEqtInfo.GetSize(); j++) 
			{
				stEMASEqtInfo = aFCTEqtInfo[j];
				if(stEMASEqtInfo.sEQT_ID.Find("_00_",0)== -1)
					continue;
				CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
				CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
				CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
				CString sDIR , sKM_MARK;
				log.InsertLog(sEQT_ID,sEQT_Name,sEwayName);
				if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
					sDIR.Format("%d", stEMASEqtInfo.rDIR);
				
				
				if (stEMASEqtInfo.fKM_MARK >= 0.0)
					sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);
				
				if (stEMASEqtInfo.rZONE_ID == FCT_ZONE)
				{
					if (sAbbrev.CompareNoCase("FLS") == 0 
						||
						sAbbrev.CompareNoCase("MAC") == 0 
						||
						sAbbrev.CompareNoCase("MAT") == 0 
						)
						
					{	
						sEQT_Name = "Control Room";
						sEwayName = _T("");
						sKM_MARK = _T("");
					}
				}
				//CString sTaggingMode = GetTaggingMode(sEQT_ID);
				m_List.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,
					pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);					
			}
		}
		
}
