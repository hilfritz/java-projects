// UMHSelST.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHSelST.h"
#include "IWErrorLog.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


static CIWErrorLog log; 
/////////////////////////////////////////////////////////////////////////////
// CUMHSelST dialog
enum TREE_LEVEL{
	CAT_LEV = 0,	// category level, vms, pmcs
	SUB_CAT_LEV,// sub category level ven, lightings
	EQT_LEV		// equip level
};


CUMHSelST::CUMHSelST(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUMHSelST::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelST)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	pApp = (CIWApp*) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
}


void CUMHSelST::DoDataExchange(CDataExchange* pDX)
{
	CControllableDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelST)
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	DDX_Control(pDX, IDC_LIST, m_List);
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUMHSelST, CControllableDialog)
	//{{AFX_MSG_MAP(CUMHSelST)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	ON_BN_CLICKED(IDC_TREE,OnSelchangedTree)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSelST message handlers




BOOL CUMHSelST::OnInitDialog() 
{

	// TODO: Add extra initialization here
	CControllableDialog::OnInitDialog();	//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	InitListHeader();
	InitEqtArray();
	
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CUMHSelST::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,90; Location,80; Eway Name, 50; Dir,50; Meter, 100"));
}


BOOL CUMHSelST::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam)
{
	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.hInsertAfter = TVI_LAST;
	TreeCtrlItem.item.mask = TVIF_TEXT | TVIF_PARAM;
	TreeCtrlItem.item.pszText = sTitle;
	TreeCtrlItem.item.lParam = lParam;
	*hItem = m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

BOOL CUMHSelST::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
{
	char* pTitle;
	pTitle = strdup((LPCSTR)sTitle);   //new parameter yxb 20/08/2005 memory leak

	TreeCtrlItem.hParent = hParent;
	//TreeCtrlItem.item.pszText = strdup((LPCSTR)sTitle);
	TreeCtrlItem.item.pszText =pTitle;
	TreeCtrlItem.item.lParam = lParam;
	m_SelectTree.InsertItem(&TreeCtrlItem);

	free(pTitle);
	return TRUE;
}

void CUMHSelST::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult) 
{
	NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;
	

	CString sItemText = _T("");
	CString tempStr;

	HTREEITEM hIT = pNMTreeView->itemNew.hItem;

	if(pNMTreeView->itemNew.lParam==0)
	{
		m_List.DeleteAllItems();
	}
	else
	{
		// Get Equipment list from CORBA
		sItemText = m_SelectTree.GetItemText(hIT);
		tempStr = GetAbbrevName(sItemText);
		aEMASEqtInfo.RemoveAll(); //clear buffer

		m_List.SetRedraw(FALSE);
		m_List.DeleteAllItems();

		LoadEquipmentList(tempStr,sItemText);

		m_List.SetRedraw(TRUE);
		m_List.Sort(0, TRUE);
	}

	*pResult = 0;
}

CString CUMHSelST::GetAbbrevName(CString sItemText)
{
	CString tempStr;

	tempStr = _T("");
	
	int nSize = tech_alarm.aAllEquipType.GetSize();
	for (int i =0; i<nSize; i++)
	{
		if (tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("FCT") != 0 && tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("WVT") !=0 && tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("SGT") !=0)//WangDa modified for WVT version//Zhenbiao modified for SGT version
			continue; 

		if  (tech_alarm.aAllEquipType[i].sCat.Compare(sItemText) == 0 || tech_alarm.aAllEquipType[i].sSubCat.Compare(sItemText) == 0)
			tempStr =tech_alarm.aAllEquipType[i].sAbbrev ;
			break;
			
	}

	tempStr.MakeUpper();
	return tempStr;
}

void CUMHSelST::LoadEquipmentList(CString sAbbrev, CString sItemText)
{
	
	if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "ST", &aEMASEqtInfo) == FALSE) {      //WangDa     : Change the middle parameter to "ST" for WVT version
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! "; 
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}
		else {
			m_List.DeleteAllColumns();
			m_List.SetGridLines(TRUE);
			m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Meter, 58"));	
			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) 
			{
				stEMASEqtInfo = aEMASEqtInfo[j];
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


void CUMHSelST::OnOK() 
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

void CUMHSelST::OnCancel() 
{
	// TODO: Add extra cleanup here
	
	CDialog::OnCancel();
}

void CUMHSelST::InitEqtArray()
{

	HTREEITEM	sCam, sVMS, sLUS, sETS,  sJFN,sLighting, sRBBI, sDoor ; 
	HTREEITEM   sPlant;
	
	HTREEITEM	sPlant_air, sPlant_power, sPlant_pump, sPlant_fire,
		        sPlant_gen, sPlant_ias, sPlant_vent, sPlant_mpx, sPlant_pabx,
				sPlant_trp;
	            
	InitTreeRootItem(TVI_ROOT,&sVMS,_T("VMS"),0); 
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
	InitTreeRootItem(sPlant,&sPlant_mpx,_T("Mutiplexer"),0);
	InitTreeRootItem(sPlant,&sPlant_pabx,_T("PBX System"),0);
	InitTreeRootItem(sPlant,&sPlant_trp,_T("Tetrapol Repeater"),0);



	int nSize  = tech_alarm.aAllEquipType.GetSize();

	for (int i =0; i <nSize; i++)
	{
		// only suitable for the st equipment 
		if (tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("ST") != 0)
			continue; 
		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("VMS") == 0)
		{
			InitTreeSubItem(sVMS, tech_alarm.aAllEquipType[i].sName, 1);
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
		
	
	}

}
