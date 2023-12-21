// UMHSelEquipment.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHSelEquipment.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUMHSelEquipment dialog
enum TREE_LEVEL{
//	ALL_LEV = 0,
//	SRC_LEV, // source level, emas, glide,
	CAT_LEV = 0,	// category level, vms, pmcs
	SUB_CAT_LEV,// sub category level ven, lightings
	EQT_LEV		// equip level
};

CUMHSelEquipment::CUMHSelEquipment(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CUMHSelEquipment::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelEquipment)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	pApp = (CIWApp*) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
}

void CUMHSelEquipment::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelEquipment)
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	DDX_Control(pDX, IDC_LIST, m_List);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CUMHSelEquipment, CDialog)
	//{{AFX_MSG_MAP(CUMHSelEquipment)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSelEquipment message handlers

BOOL CUMHSelEquipment::OnInitDialog()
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

void CUMHSelEquipment::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,90; Location,80; Eway Name, 50; Dir,50; Kilometer, 100"));
}

BOOL CUMHSelEquipment::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam)
{
	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.hInsertAfter = TVI_LAST;
	TreeCtrlItem.item.mask = TVIF_TEXT | TVIF_PARAM;
	TreeCtrlItem.item.pszText = sTitle;
	TreeCtrlItem.item.lParam = lParam;
	*hItem = m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

BOOL CUMHSelEquipment::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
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

void CUMHSelEquipment::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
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

CString CUMHSelEquipment::GetAbbrevName(CString sItemText)
{
	CString tempStr;

	tempStr = _T("");

	int nSize = tech_alarm.aAllEquipType.GetSize();
	for (int i =0; i<nSize; i++)
	{
		if  (tech_alarm.aAllEquipType[i].sName.Compare(sItemText) == 0)
		{
			tempStr =tech_alarm.aAllEquipType[i].sAbbrev ;
			break;
		}
	}

	tempStr.MakeUpper();
	return tempStr;
}

void CUMHSelEquipment::LoadEquipmentList(CString sAbbrev, CString sItemText)
{
	if (sAbbrev.Compare("MON") == 0)	// if it is a video monitor list
	{
		if (pApp->pITSEquipCtrl->Get_VideoMonitorList(&aVideoMonitorInfo) == FALSE)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}

		else
		{
			m_List.DeleteAllColumns();
			m_List.SetGridLines(TRUE);
			m_List.SetHeadings(_T("ID,90; Name,120; Desc, 100;"));
			int i, iSize = aVideoMonitorInfo.GetSize();
			for (i = 0; i < iSize; i++) {
				m_List.InsertItem(i, aVideoMonitorInfo[i].sEQT_ID,
					aVideoMonitorInfo[i].sEQT_NAME,
					aVideoMonitorInfo[i].sLOC_DESC);
			}
		}

		return;
	}

	if (sAbbrev.Compare("JCM") ==0)  // Junction Camera List
	{
		//	m_List.DeleteAllItems();
		if (pApp->pITSEquipCtrl->Get_JEYECameraList(&aJEyeCameraInfo) == FALSE) {
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}
		else {
			m_List.DeleteAllColumns();
			m_List.SetGridLines(TRUE);
			m_List.SetHeadings(_T("ID,90; Name,80; Desc, 50; Controller ID,80;"));
			for (int j = 0; j < aJEyeCameraInfo.GetSize(); j++) {
				m_List.InsertItem(0,
					aJEyeCameraInfo[j].EQT_ID,
					aJEyeCameraInfo[j].EQT_NAME,
					aJEyeCameraInfo[j].LOC_DESC,
					aJEyeCameraInfo[j].ATC_ID);
			}
		}

		return;
	}

	if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "EMAS",&aEMASEqtInfo) == FALSE) {
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}
		else {
			m_List.DeleteAllColumns();
			m_List.SetGridLines(TRUE);
			m_List.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; KM, 58"));
			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++)
			{
				stEMASEqtInfo = aEMASEqtInfo[j];
				CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
				CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
				CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
				CString sDIR , sKM_MARK;

				if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
					sDIR.Format("%d", stEMASEqtInfo.rDIR);

				if (stEMASEqtInfo.fKM_MARK >= 0.0)
					sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);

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
				//CString sTaggingMode = GetTaggingMode(sEQT_ID);
				m_List.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,
					pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
			}
		}
}

void CUMHSelEquipment::OnOK()
{
	// Save the equipment ID
	int nSel = m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel <0)
		return;
	sEquipment_ID = m_List.GetItemText(nSel, 0);

	CDialog::OnOK();
}

void CUMHSelEquipment::OnCancel()
{
	CDialog::OnCancel();
}

void CUMHSelEquipment::InitEqtArray()
{
	HTREEITEM	sCam, sVMS, sVMSFull, sLUS, sFELS, sSCSS, sPMCS, sEMAS_Server;
	HTREEITEM	sFire, sCS, sNMS, sPLC;						//WangDa added for TT172
	HTREEITEM	sEMAS_FW;									//Zhenbiao added
	HTREEITEM	sCam_NEW;									//Zhenbiao added for video new

	HTREEITEM	sPMCS_vent, sPMCS_AirCon, sPMCS_Lights, sPMCS_Drainage, sPMCS_DS, sPMCS_Power, sPMCS_Fire;
//	HTREEITEM   hTemp;

	//InitTreeRootItem(TVI_ROOT,&sVMS,_T("VMS"),0);
	InitTreeRootItem(TVI_ROOT,&sVMSFull,_T("VMS (Full Graphic)"),0);
	//InitTreeRootItem(TVI_ROOT,&sCam,_T("Video"),0);
	InitTreeRootItem(TVI_ROOT,&sCam_NEW,_T("Video"),0);
	InitTreeRootItem(TVI_ROOT,&sLUS,_T("LUS"),0);
	InitTreeRootItem(TVI_ROOT,&sPMCS,_T("PMCS"),0);
	InitTreeRootItem(TVI_ROOT,&sFELS,_T("FELS"),0);
	InitTreeRootItem(TVI_ROOT,&sSCSS,_T("SCSS & WCSS"),0);
	InitTreeRootItem(TVI_ROOT,&sEMAS_Server,_T("Emas machine"),0);
	InitTreeRootItem(TVI_ROOT,&sEMAS_FW,_T("Emas Firewall"),0);
/*-----------------WangDa added for TT172-----------------------*/

	InitTreeRootItem(TVI_ROOT,&sFire,_T("Fire Protection System"),0);
	InitTreeRootItem(TVI_ROOT,&sNMS,_T("Network Monitoring System"),0);
	InitTreeRootItem(sPMCS,&sCS,_T("Communication System"),0);
	InitTreeRootItem(sPMCS,&sPLC,_T("PLC System"),0);
	
	InitTreeRootItem(sPMCS,&sPMCS_vent,_T("Ventilation"),0);
	InitTreeRootItem(sPMCS,&sPMCS_AirCon,_T("Air-Conditioning"),0);
	InitTreeRootItem(sPMCS,&sPMCS_Lights,_T("Lightings"),0);
	InitTreeRootItem(sPMCS,&sPMCS_Drainage,_T("Drainage"),0);
	InitTreeRootItem(sPMCS,&sPMCS_DS,_T("Door and Staircases"),0);
	InitTreeRootItem(sPMCS,&sPMCS_Power,_T("Power"),0);

	int nSize  = tech_alarm.aAllEquipType.GetSize();

	for (int i =0; i <nSize; i++)
	{
		// only suitable for the emas equipment
		if (tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("EMAS") != 0)
			continue;

// 		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("VMS") == 0)
// 		{
// 			InitTreeSubItem(sVMS, tech_alarm.aAllEquipType[i].sName, 1);
// 		}

		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("VMS (Full Graphic)") == 0)
		{
			InitTreeSubItem(sVMSFull, tech_alarm.aAllEquipType[i].sName, 1);
		}

// 		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Video") == 0)
// 		{
// 			InitTreeSubItem(sCam, tech_alarm.aAllEquipType[i].sName, 1);
// 		}

		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Video") == 0)
		{
			InitTreeSubItem(sCam_NEW, tech_alarm.aAllEquipType[i].sName, 1);
		}

		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("LUS") == 0)
		{
			InitTreeSubItem(sLUS, tech_alarm.aAllEquipType[i].sName, 1);
		}

		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("PMCS") == 0)
		{
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Ventilation") == 0)
			{
					InitTreeSubItem(sPMCS_vent, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Air-Conditioning") == 0)
			{
				InitTreeSubItem(sPMCS_AirCon, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Lightings") == 0)
			{
					InitTreeSubItem(sPMCS_Lights, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Drainage") == 0)
			{
				InitTreeSubItem(sPMCS_Drainage, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Doors and Staircases") == 0)
			{
				InitTreeSubItem(sPMCS_DS, tech_alarm.aAllEquipType[i].sName, 1);
			}

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Power") == 0)
			{
				InitTreeSubItem(sPMCS_Power, tech_alarm.aAllEquipType[i].sName, 1);
			}
			/*---------------------WangDa added for TT172------------------------*/

			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("Communication System") == 0)
			{
				InitTreeSubItem(sCS, tech_alarm.aAllEquipType[i].sName, 1);
			}
			if (tech_alarm.aAllEquipType.ElementAt(i).sSubCat.CompareNoCase("PLC") == 0)
			{
				InitTreeSubItem(sPLC, tech_alarm.aAllEquipType[i].sName, 1);
			}
			
		}
		
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("FELS") == 0)
		{
			InitTreeSubItem(sFELS, tech_alarm.aAllEquipType[i].sName, 1);
		}
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("SCSS & WCSS") == 0)
		{
			InitTreeSubItem(sSCSS, tech_alarm.aAllEquipType[i].sName, 1);
		}
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("EMAS machine") == 0)
		{
			InitTreeSubItem(sEMAS_Server, tech_alarm.aAllEquipType[i].sName, 1);
		}
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("EMAS Firewall") == 0)
		{
			InitTreeSubItem(sEMAS_FW, tech_alarm.aAllEquipType[i].sName, 1);
		}
/*-----------------------WangDa added for TT172----------------------------*/
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Fire Protection System") == 0)
		{
			InitTreeSubItem(sFire, tech_alarm.aAllEquipType[i].sName, 1);
		}
		if (tech_alarm.aAllEquipType.ElementAt(i).sCat.CompareNoCase("Network Monitoring System") == 0)
		{
			InitTreeSubItem(sNMS, tech_alarm.aAllEquipType[i].sName, 1);
		}
	}
}
