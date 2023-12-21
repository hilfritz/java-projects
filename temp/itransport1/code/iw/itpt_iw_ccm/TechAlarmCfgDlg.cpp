// TechAlarmCfgDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TechAlarmCfgDlg.h"
#include "TrafficAlertCfgDlg.h"
#include "TechAlarmView.h"
#include "MainFrm.h"
#include "TechAlarmShareData.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmCfgDlg dialog

enum TREE_LEVEL{
	ALL_LEV = 0,
	SRC_LEV, // source level, emas, glide,
	CAT_LEV,	// category level, vms, pmcs
	SUB_CAT_LEV,// sub category level ven, lightings
	EQT_LEV		// equip level
};

CTechAlarmCfgDlg::CTechAlarmCfgDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTechAlarmCfgDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTechAlarmCfgDlg)
	m_nDuration = 0;
	//}}AFX_DATA_INIT

	hTemplate = NULL;

	hEMAS =  NULL;
	hEA =  NULL;
	hGLIDE =  NULL;
	hJeye =  NULL;
	hFCT =  NULL;
	hWVT = NULL;
	hERS =  NULL; /* ver ERS */
	hPublic =  NULL;
	hAll =  NULL;
	nRow = -1;
}

void CTechAlarmCfgDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTechAlarmCfgDlg)
	DDX_Control(pDX, IDC_ZONE_WVT,m_techAlarmCfgZoneWVT);    //WangDa added for WVT version
	DDX_Control(pDX, IDC_ZONE_SGT,m_techAlarmCfgZoneSGT);    //Zhenbiao added for SGT version
	DDX_Control(pDX, IDC_SOURCE_EA, m_techAlarmCfgEA);
	DDX_Control(pDX, IDC_ZONE_6, m_techAlarmCfgZone6);
	DDX_Control(pDX, IDC_SOURCE_ERS, m_techAlarmCfgERS);
	DDX_Control(pDX, IDC_ZONE_FCT, m_techAlarmCfgZoneFCT);
	DDX_Control(pDX, IDC_IR_END_TIME, m_IrEndTime);
	DDX_Control(pDX, IDC_IR_START_TIME, m_IrStartTime);
	DDX_Control(pDX, IDC_BTN_ET, m_BtnEt);
	DDX_Control(pDX, IDC_BTN_ST, m_BtnSt);
	DDX_Control(pDX, IDC_ZONE_CTL_ROOM, m_techAlarmCfgCtlRoom);
	DDX_Control(pDX, IDC_BTN_RVEALL, m_BtnRemoveAll);
	DDX_Control(pDX, IDC_BTN_REMOVE, m_BtnRemove);
	DDX_Control(pDX, IDC_BTN_ADDALL, m_BtnAddAll);
	DDX_Control(pDX, IDC_BTN_ADD, m_BtnAdd);
	DDX_Control(pDX, IDC_DURATION, m_CtlDuration);
	DDX_Control(pDX, IDC_ZONE_TUNNEL, m_techAlarmCfgTunnel);
	DDX_Control(pDX, IDC_TECHALARMHIS, m_FilterListCtrl);
	DDX_Control(pDX, IDC_TREELST, m_Tree);
	DDX_Control(pDX, IDC_SOURCE_GLIDE, m_techAlarmCfgGLIDE);
	DDX_Control(pDX, IDC_SOURCE_PUBLIC, m_techAlarmCfgPublic);
	DDX_Control(pDX, IDC_SOURCE_FCT, m_techAlarmCfgFCT);
	DDX_Control(pDX, IDC_SOURCE_JEYE, m_techAlarmCfgJEyes);
	DDX_Control(pDX, IDC_SOURCE_EMAS, m_techAlarmCfgEMAS);
	DDX_Control(pDX, IDC_SOURCE_TP, m_techAlarmCfgTP);
	DDX_Control(pDX, IDC_SOURCE_ALL, m_techAlarmCfgAllSources);
	DDX_Control(pDX, IDC_ZONE_ALL, m_techAlarmCfgAllZones);
	DDX_Control(pDX, IDC_ZONE_2, m_techAlarmCfgZone2);
	DDX_Control(pDX, IDC_ZONE_1, m_techAlarmCfgZone1);
	DDX_Control(pDX, IDC_ZONE_5, m_techAlarmCfgZone5);
	DDX_Control(pDX, IDC_ZONE_4, m_techAlarmCfgZone4);
	DDX_Control(pDX, IDC_ZONE_3, m_techAlarmCfgZone3);
	DDX_Control(pDX, IDC_EAC_ALL, m_techAlarmCfgAllEACs);
	DDX_Control(pDX, IDC_EAC_50, m_techAlarmCfgEAC50);
	DDX_Control(pDX, IDC_EAC_51, m_techAlarmCfgEAC51);
	DDX_Control(pDX, IDC_EAC_52, m_techAlarmCfgEAC52);
	DDX_Control(pDX, IDC_EAC_53, m_techAlarmCfgEAC53);
	DDX_Control(pDX, IDC_EAC_54, m_techAlarmCfgEAC54);
	DDX_Control(pDX, IDC_EAC_55, m_techAlarmCfgEAC55);
	DDX_Control(pDX, IDC_EAC_56, m_techAlarmCfgEAC56);
	DDX_Control(pDX, IDC_EAC_57, m_techAlarmCfgEAC57);
	DDX_Control(pDX, IDC_EAC_58, m_techAlarmCfgEAC58);
	DDX_Control(pDX, IDC_EAC_59, m_techAlarmCfgEAC59);
	DDX_Text(pDX, IDC_DURATION, m_nDuration);
	DDV_MinMaxLong(pDX, m_nDuration, 0, 9999);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTechAlarmCfgDlg, CDialog)
	//{{AFX_MSG_MAP(CTechAlarmCfgDlg)
	ON_BN_CLICKED(IDC_SOURCE_ALL, OnTechAlarmCheckAllSource)
	ON_BN_CLICKED(IDC_ZONE_ALL, OnTechAlarmCheckAllZone)
	ON_BN_CLICKED(IDC_EAC_ALL, OnTechAlarmCheckAllEAC)
	ON_BN_CLICKED(IDC_BTN_ADD, OnBtnAdd)
	ON_BN_CLICKED(IDC_BTN_REMOVE, OnBtnRemove)
	ON_BN_CLICKED(IDC_BTN_RVEALL, OnBtnRveall)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREELST, OnSelchangedTreelst)
	ON_BN_CLICKED(IDC_BTN_ADDALL, OnBtnAddall)
	ON_BN_CLICKED(IDC_SOURCE_EMAS, OnSourceEmas)
	ON_WM_SYSCOMMAND()
	ON_BN_CLICKED(IDC_SOURCE_JEYE, OnSourceJeye)
	ON_BN_CLICKED(IDC_SOURCE_GLIDE, OnSourceGlide)
	ON_BN_CLICKED(IDC_SOURCE_FCT, OnSourceFCT)
	ON_BN_CLICKED(IDC_SOURCE_PUBLIC, OnSourcePublic)
	ON_BN_CLICKED(IDC_IR_START_TIME, OnIrStartTime)
	ON_BN_CLICKED(IDC_BTN_ST, OnBtnSt)
	ON_BN_CLICKED(IDC_IR_END_TIME, OnIrEndTime)
	ON_BN_CLICKED(IDC_BTN_ET, OnBtnEt)
	ON_BN_CLICKED(IDC_SOURCE_ERS, OnSourceERS)/* ver ERS */
	ON_BN_CLICKED(IDC_SOURCE_EA, OnSourceEa)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmCfgDlg message handlers

void CTechAlarmCfgDlg::OnTechAlarmCheckAllSource()
{
	if (m_techAlarmCfgAllSources.GetCheck()==1)
	{
		m_techAlarmCfgGLIDE.SetCheck(1);
		m_techAlarmCfgPublic.SetCheck(1);
		m_techAlarmCfgFCT.SetCheck(1);
		m_techAlarmCfgJEyes.SetCheck(1);
		m_techAlarmCfgEMAS.SetCheck(1);
		m_techAlarmCfgEA.SetCheck(1);
		m_techAlarmCfgTP.SetCheck(1);
		m_techAlarmCfgERS.SetCheck(1); /* ver ERS */

		m_techAlarmCfgERS.EnableWindow(FALSE); /* ver ERS */
		m_techAlarmCfgGLIDE.EnableWindow(FALSE);
		m_techAlarmCfgPublic.EnableWindow(FALSE);
		m_techAlarmCfgFCT.EnableWindow(FALSE);
		m_techAlarmCfgJEyes.EnableWindow(FALSE);
		m_techAlarmCfgEMAS.EnableWindow(FALSE);
		m_techAlarmCfgEA.EnableWindow(FALSE);
		m_techAlarmCfgTP.EnableWindow(FALSE);

		m_Tree.DeleteAllItems();
		hAll = m_Tree.InsertItem(_T("All"), ALL_LEV,ALL_LEV);
	}
	else
	{
		m_techAlarmCfgGLIDE.SetCheck(0);
		m_techAlarmCfgPublic.SetCheck(0);
		m_techAlarmCfgFCT.SetCheck(0);
		m_techAlarmCfgJEyes.SetCheck(0);
		m_techAlarmCfgEMAS.SetCheck(0);
		m_techAlarmCfgEA.SetCheck(0);
		m_techAlarmCfgTP.SetCheck(0);
		m_techAlarmCfgERS.SetCheck(0); /* ver ERS */


		m_techAlarmCfgERS.EnableWindow(TRUE); /* ver ERS */
		m_techAlarmCfgGLIDE.EnableWindow(TRUE);
		m_techAlarmCfgPublic.EnableWindow(TRUE);
		m_techAlarmCfgFCT.EnableWindow(TRUE);
		m_techAlarmCfgJEyes.EnableWindow(TRUE);
		m_techAlarmCfgEMAS.EnableWindow(TRUE);
		m_techAlarmCfgEA.EnableWindow(TRUE);
		m_techAlarmCfgTP.EnableWindow(TRUE);
		m_Tree.SetItemText(hAll, _T("Selected Sources"));

		m_Tree.DeleteAllItems();
		hAll = m_Tree.InsertItem(_T("Selected Sources"), ALL_LEV,ALL_LEV);
	}

	// clear all the contents in the list
	ClearList();

	OnSourceEmas();
	OnSourceEa();
	OnSourceJeye();
	OnSourceGlide();
	OnSourceFCT();
	OnSourceERS();/* ver ERS */
	OnSourcePublic();
}

void CTechAlarmCfgDlg::OnTechAlarmCheckAllZone()
{
	if (m_techAlarmCfgAllZones.GetCheck()==1)
	{
		m_techAlarmCfgZone1.SetCheck(1);
		m_techAlarmCfgZone2.SetCheck(1);
		m_techAlarmCfgZone3.SetCheck(1);
		m_techAlarmCfgZone4.SetCheck(1);
		m_techAlarmCfgZone5.SetCheck(1);
		m_techAlarmCfgZone6.SetCheck(1);
		m_techAlarmCfgTunnel.SetCheck(1);
		m_techAlarmCfgCtlRoom.SetCheck(1);
		m_techAlarmCfgZone1.EnableWindow(FALSE);
		m_techAlarmCfgZone2.EnableWindow(FALSE);
		m_techAlarmCfgZone3.EnableWindow(FALSE);
		m_techAlarmCfgZone4.EnableWindow(FALSE);
		m_techAlarmCfgZone5.EnableWindow(FALSE);
		m_techAlarmCfgZone6.EnableWindow(FALSE);
		m_techAlarmCfgTunnel.EnableWindow(FALSE);
		m_techAlarmCfgCtlRoom.EnableWindow(FALSE);

		m_techAlarmCfgZoneFCT.SetCheck(1);
		m_techAlarmCfgZoneFCT.EnableWindow(FALSE);
		m_techAlarmCfgZoneWVT.SetCheck(1);
		m_techAlarmCfgZoneWVT.EnableWindow(FALSE);           //WangDa added for WVT version
		m_techAlarmCfgZoneSGT.SetCheck(1);
		m_techAlarmCfgZoneSGT.EnableWindow(FALSE);           //Zhenbiao added for SGT version
	}
	else
	{
		m_techAlarmCfgZone1.SetCheck(0);
		m_techAlarmCfgZone2.SetCheck(0);
		m_techAlarmCfgZone3.SetCheck(0);
		m_techAlarmCfgZone4.SetCheck(0);
		m_techAlarmCfgZone5.SetCheck(0);
		m_techAlarmCfgZone6.SetCheck(0);
		m_techAlarmCfgTunnel.SetCheck(0);
		m_techAlarmCfgCtlRoom.SetCheck(0);

		m_techAlarmCfgZone1.EnableWindow(TRUE);
		m_techAlarmCfgZone2.EnableWindow(TRUE);
		m_techAlarmCfgZone3.EnableWindow(TRUE);
		m_techAlarmCfgZone4.EnableWindow(TRUE);
		m_techAlarmCfgZone5.EnableWindow(TRUE);
		m_techAlarmCfgZone6.EnableWindow(TRUE);
		m_techAlarmCfgTunnel.EnableWindow(TRUE);
		m_techAlarmCfgCtlRoom.EnableWindow(TRUE);

		m_techAlarmCfgZoneFCT.SetCheck(0);
		m_techAlarmCfgZoneFCT.EnableWindow(TRUE);
		m_techAlarmCfgZoneWVT.SetCheck(0);
		m_techAlarmCfgZoneWVT.EnableWindow(TRUE);              //WangDa added for WVT version
		m_techAlarmCfgZoneSGT.SetCheck(0);
		m_techAlarmCfgZoneSGT.EnableWindow(TRUE);              //Zhenbiao added for SGT version
	}
}

void CTechAlarmCfgDlg::OnTechAlarmCheckAllEAC()
{
	if (m_techAlarmCfgAllEACs.GetCheck()==1)
	{
		m_techAlarmCfgEAC50.SetCheck(1);
		m_techAlarmCfgEAC51.SetCheck(1);
		m_techAlarmCfgEAC52.SetCheck(1);
		m_techAlarmCfgEAC53.SetCheck(1);
		m_techAlarmCfgEAC54.SetCheck(1);
		m_techAlarmCfgEAC55.SetCheck(1);
		m_techAlarmCfgEAC56.SetCheck(1);
		m_techAlarmCfgEAC57.SetCheck(1);
		m_techAlarmCfgEAC58.SetCheck(1);
		m_techAlarmCfgEAC59.SetCheck(1);
		m_techAlarmCfgEAC50.EnableWindow(FALSE);
		m_techAlarmCfgEAC51.EnableWindow(FALSE);
		m_techAlarmCfgEAC52.EnableWindow(FALSE);
		m_techAlarmCfgEAC53.EnableWindow(FALSE);
		m_techAlarmCfgEAC54.EnableWindow(FALSE);
		m_techAlarmCfgEAC55.EnableWindow(FALSE);
		m_techAlarmCfgEAC56.EnableWindow(FALSE);
		m_techAlarmCfgEAC57.EnableWindow(FALSE);
		m_techAlarmCfgEAC58.EnableWindow(FALSE);
		m_techAlarmCfgEAC59.EnableWindow(FALSE);
	} else 
	{
		m_techAlarmCfgEAC50.SetCheck(0);
		m_techAlarmCfgEAC51.SetCheck(0);
		m_techAlarmCfgEAC52.SetCheck(0);
		m_techAlarmCfgEAC53.SetCheck(0);
		m_techAlarmCfgEAC54.SetCheck(0);
		m_techAlarmCfgEAC55.SetCheck(0);
		m_techAlarmCfgEAC56.SetCheck(0);
		m_techAlarmCfgEAC57.SetCheck(0);
		m_techAlarmCfgEAC58.SetCheck(0);
		m_techAlarmCfgEAC59.SetCheck(0);
		m_techAlarmCfgEAC50.EnableWindow(TRUE);
		m_techAlarmCfgEAC51.EnableWindow(TRUE);
		m_techAlarmCfgEAC52.EnableWindow(TRUE);
		m_techAlarmCfgEAC53.EnableWindow(TRUE);
		m_techAlarmCfgEAC54.EnableWindow(TRUE);
		m_techAlarmCfgEAC55.EnableWindow(TRUE);
		m_techAlarmCfgEAC56.EnableWindow(TRUE);
		m_techAlarmCfgEAC57.EnableWindow(TRUE);
		m_techAlarmCfgEAC58.EnableWindow(TRUE);
		m_techAlarmCfgEAC59.EnableWindow(TRUE);
	}
}

void CTechAlarmCfgDlg::OnOK()
{
	bool res = CheckTimeRangeValid();
	if (res == true)
	{
		UpdateData(TRUE);
		RecordFilterStatus();

		CDialog::OnOK();
	}
	else
	{
	}
}

BOOL CTechAlarmCfgDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	if (!m_BtnSt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_BtnEt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	// clear the filter list first
	ClearList();

	// Initialize the tree
	InitTree();

	// initialize the technical alarm.
	InitFilter(m_Filter);

	if (GetParent()->IsKindOf(RUNTIME_CLASS(CTechAlarmHis)))
	{
		m_CtlDuration.EnableWindow(TRUE);
	}
	else
	{
		m_CtlDuration.EnableWindow(FALSE);
	}

	return TRUE;
}

void CTechAlarmCfgDlg::OnBtnAdd()
{
	CReportCtrl *pList=&m_FilterListCtrl;

	//if (nRow < 0 || (SelIndexBuf.GetSize() == 0) )
	if (SelIndexBuf.GetSize() == 0)
	{
		AfxMessageBox("No equipment selected");
		return;
	}

	else
	{
		//if (m_Filter.aAllEquipType[nRow].nStatus == 0)
		//{
			//AddToList(m_Filter.aAllEquipType[nRow].sName);
			//m_Filter.aAllEquipType[nRow].nStatus = 1;
		//}

		for (int i=0; i<SelIndexBuf.GetSize(); i++)
		{
			CIWErrorLog log;
			log.MessageFormat(
				"OnBtnAdd()",
				"Item - [%s], Src - [%s], status - [%d]",
				m_Filter.aAllEquipType.ElementAt(SelIndexBuf[i]).sName,
				m_Filter.aAllEquipType.ElementAt(SelIndexBuf[i]).sSrc,
				m_Filter.aAllEquipType.ElementAt(SelIndexBuf[i]).nStatus);
			AddToList(m_Filter.aAllEquipType.ElementAt(SelIndexBuf[i]));
			if (m_Filter.aAllEquipType.ElementAt(SelIndexBuf[i]).nStatus == 0)
			{
				m_Filter.aAllEquipType.ElementAt(SelIndexBuf[i]).nStatus = 1;
			}
		}
	}
}

void CTechAlarmCfgDlg::OnBtnRemove()
{
	CReportCtrl *pList=&m_FilterListCtrl;
	int nCount = pList->GetSelectedItemCount();
	CString str;
	int nSel(-1);

	if (nCount <= 0)
	{
		return;
	}
	else
	{
		while(nCount>0)
		{
			nSel = pList->GetFirstSelectedItem(-1);
			str = pList->GetItemText(nSel,0);

			for (int i = 0; i < m_Filter.aAllEquipType.GetSize(); i++)
			{
				if (m_Filter.aAllEquipType[i].sName.Compare(str) == 0)
				{
					m_Filter.aAllEquipType[i].nStatus = 0;
					break;
				}
			}

			pList->DeleteItem(nSel);
			pList->MoveUp(nSel+1,1);
			nCount--;
		}
	}
}

void CTechAlarmCfgDlg::OnBtnAddall()
{
	CReportCtrl *pList = &m_FilterListCtrl;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	bool bSel;

	int i(-1);
	pList->DeleteAllItems();

	for (i = 0; i < m_Filter.aAllEquipType.GetSize(); i++)
	{
		bSel = false;
		if (m_techAlarmCfgEMAS.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("EMAS") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgEA.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("EA") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgGLIDE.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("GLIDE") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgJEyes.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("JEYE") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgFCT.GetCheck() == 1)
		{
			if ((m_Filter.aAllEquipType[i].sSrc.CompareNoCase("FCT") == 0) 
				|| (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("WVT") == 0) //Wangda added for WVT version
				|| (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("SGT") == 0))//Zhenbiao added for SGT version
				bSel = true;
		}

		/* ver ERS */
		if (m_techAlarmCfgERS.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("ERS") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgPublic.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("PUBLIC") == 0)
				bSel = true;
		}

		if (bSel == true)
		{
			AddToList(m_Filter.aAllEquipType[i]);
			m_Filter.aAllEquipType[i].nStatus = 1;
		}
	}
}

void CTechAlarmCfgDlg::OnBtnRveall()
{
	CReportCtrl *pList=&m_FilterListCtrl;
	pList->DeleteAllItems();

	int i(-1);
	bool bSel;

	for (i = 0; i < m_Filter.aAllEquipType.GetSize(); i++)
	{
		bSel = false;
		if (m_techAlarmCfgEMAS.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("EMAS") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgEA.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("EA") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgGLIDE.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("GLIDE") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgJEyes.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("JEYE") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgFCT.GetCheck() == 1)
		{
			if ((m_Filter.aAllEquipType[i].sSrc.CompareNoCase("FCT") == 0) 
				|| (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("WVT") == 0 )//Wangda added for WVT version
				|| (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("SGT") == 0 ))//Zhenbiao added for SGT version
				bSel = true;
		}

	/* ver ERS */
		if (m_techAlarmCfgERS.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("ERS") == 0)
				bSel = true;
		}

		if (m_techAlarmCfgPublic.GetCheck() == 1)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("PUBLIC") == 0)
				bSel = true;
		}

		if (bSel == true)
		{
			m_Filter.aAllEquipType[i].nStatus = 0;
		}
	}
}

void CTechAlarmCfgDlg::OnSelchangedTreelst(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;
	HTREEITEM hIT = pNMTreeView->itemNew.hItem;

	//ClearList();

	CIWErrorLog Log;
	CString sNodeText = m_Tree.GetItemText(hIT);
	CStringArray aItemList;
	aItemList.Add(sNodeText);
	while (m_Tree.GetParentItem(hIT) != NULL)
	{
		HTREEITEM parent = m_Tree.GetParentItem(hIT);
		hIT = parent;
		sNodeText = m_Tree.GetItemText(hIT);
		aItemList.Add(sNodeText);
	}

	CString sItemText = aItemList.GetAt(0);
	CString sSrc = "";
	if (aItemList.GetSize() > 1)
	{
		sSrc = aItemList.GetAt(aItemList.GetSize() - 2); // Second last item is the system reference code (src)
		Log.TraceFormat("CTechAlarmCfgDlg::OnSelchangedTreelst", "Item - [%s], Src - [%s]", sItemText, sSrc);
	}
	else
	{
		Log.Trace("CTechAlarmCfgDlg::OnSelchangedTreelst", "Empty SRC.");
		*pResult = 0;
		return;
	}

	nRow = -1;
	SelIndexBuf.RemoveAll();
	for (int i = 0; i < m_Filter.aAllEquipType.GetSize(); i++)
	{
		if ((m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sSrc) == 0)) {
			if ((m_Filter.aAllEquipType[i].sName.CompareNoCase(sItemText) == 0) ) {
				//nRow = tempVar;
				SelIndexBuf.Add(i);
				break;
			}

			// if highlight one category
			if ((m_Filter.aAllEquipType[i].sCat.CompareNoCase(sItemText) == 0)) {
				SelIndexBuf.Add(i);
			}

			if ((m_Filter.aAllEquipType[i].sSubCat.CompareNoCase(sItemText) == 0)) {
				SelIndexBuf.Add(i);
			}

			if ((m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sItemText) == 0)) {
				SelIndexBuf.Add(i);
			}
		}
	}

	//UpdateSelectedList(sItemText, hIT);
	*pResult = 0;
}

void CTechAlarmCfgDlg::InitTree()
{
	// Clear all the list in the selected table
	m_Tree.DeleteAllItems();

	if (m_Filter.bSourceAll == TRUE)
	{
		hAll = m_Tree.InsertItem(_T("All"), ALL_LEV,ALL_LEV);
	}
	else
	{
		hAll = m_Tree.InsertItem(_T("Selected Sources"), ALL_LEV,ALL_LEV);
	}
}

void CTechAlarmCfgDlg::RecordFilterStatus()
{
	RecordFilter(m_Filter);
	CIWErrorLog log;
	log.Message("RecordFilterStatus()","");
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		//if (m_Filter.aAllEquipType[k].sSrc == "EA")
		if (m_Filter.aAllEquipType[k].nStatus == 1)
		{
			log.MessageFormat(
				"RecordFilterStatus()",
				"Src - [%s], Abbrev - [%s], Eqt - [%s]",
				m_Filter.aAllEquipType[k].sSrc,
				m_Filter.aAllEquipType[k].sAbbrev,
				m_Filter.aAllEquipType[k].sName);
		}
	}
}

template <class T> void CTechAlarmCfgDlg::InitFilter(T & _CurClass)
{
	CReportCtrl *pList=&m_FilterListCtrl;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Filter Type ,380"));
	pList->DeleteAllItems();

	if (_CurClass.bSourceAll == TRUE) {
		m_techAlarmCfgAllSources.SetCheck(1);
		SelectAllSource();
	}
	else
	{
		m_techAlarmCfgAllSources.SetCheck(0);
		m_techAlarmCfgAllSources.EnableWindow(TRUE);

		m_techAlarmCfgGLIDE.SetCheck(_CurClass.bSourceGlide);
		{
			if (_CurClass.bSourceGlide == TRUE)
				SelectSourceGlide();
		}

		m_techAlarmCfgPublic.SetCheck(_CurClass.bSourcePublic);
		{
			if (_CurClass.bSourcePublic == TRUE)
				SelectSourcePublic();
		}

		m_techAlarmCfgFCT.SetCheck(_CurClass.bSourceST);
		{
			if (_CurClass.bSourceST == TRUE)
				SelectSourceFCT();
		}

  /* ver ERS */
		m_techAlarmCfgERS.SetCheck(_CurClass.bSourceERS);
		{
			if (_CurClass.bSourceERS == TRUE)
				SelectSourceERS();
		}

		m_techAlarmCfgJEyes.SetCheck(_CurClass.bSourceJeye);
		{
			if (_CurClass.bSourceJeye == TRUE)
				SelectSourceJeye();
		}

		m_techAlarmCfgEMAS.SetCheck(_CurClass.bSourceEmas);
		{
			if (_CurClass.bSourceEmas == TRUE)
				SelectSourceEmas();
		}

		m_techAlarmCfgEA.SetCheck(_CurClass.bSourceEA);
		{
			if (_CurClass.bSourceEA == TRUE)
				SelectSourceEa();
		}

		m_techAlarmCfgTP.SetCheck(_CurClass.bSourceTP);

		m_techAlarmCfgGLIDE.EnableWindow(TRUE);
		m_techAlarmCfgPublic.EnableWindow(TRUE);
		m_techAlarmCfgFCT.EnableWindow(TRUE);
		m_techAlarmCfgJEyes.EnableWindow(TRUE);
		m_techAlarmCfgEMAS.EnableWindow(TRUE);
		m_techAlarmCfgEA.EnableWindow(TRUE);
		m_techAlarmCfgTP.EnableWindow(TRUE);
		m_techAlarmCfgERS.EnableWindow(TRUE);/* ver ERS */
	}

	// Set zone filter.
	if (_CurClass.bZoneAll == TRUE) {
		m_techAlarmCfgAllZones.SetCheck(1);
		OnTechAlarmCheckAllZone();
	}
	else {
		m_techAlarmCfgAllZones.SetCheck(0);
		m_techAlarmCfgAllZones.EnableWindow(TRUE);

		m_techAlarmCfgZone1.SetCheck(_CurClass.bZone1);
		m_techAlarmCfgZone2.SetCheck(_CurClass.bZone2);
		m_techAlarmCfgZone3.SetCheck(_CurClass.bZone3);
		m_techAlarmCfgZone4.SetCheck(_CurClass.bZone4);
		m_techAlarmCfgZone5.SetCheck(_CurClass.bZone5);
		m_techAlarmCfgZone6.SetCheck(_CurClass.bZone6);
		m_techAlarmCfgTunnel.SetCheck(_CurClass.bZoneTunnel);
		m_techAlarmCfgCtlRoom.SetCheck(_CurClass.bZoneCtlRoom);

		m_techAlarmCfgZone1.EnableWindow(TRUE);
		m_techAlarmCfgZone2.EnableWindow(TRUE);
		m_techAlarmCfgZone3.EnableWindow(TRUE);
		m_techAlarmCfgZone4.EnableWindow(TRUE);
		m_techAlarmCfgZone5.EnableWindow(TRUE);
		m_techAlarmCfgZone6.EnableWindow(TRUE);
		m_techAlarmCfgTunnel.EnableWindow(TRUE);
		m_techAlarmCfgCtlRoom.EnableWindow(TRUE);

		m_techAlarmCfgZoneFCT.SetCheck(_CurClass.bZoneFCT);
		m_techAlarmCfgZoneFCT.EnableWindow(TRUE);
		m_techAlarmCfgZoneWVT.SetCheck(_CurClass.bZoneWVT);               //WangDa added for WVT version
		m_techAlarmCfgZoneWVT.EnableWindow(TRUE);
		m_techAlarmCfgZoneSGT.SetCheck(_CurClass.bZoneSGT);               //Zhenbiao added for SGT version
		m_techAlarmCfgZoneSGT.EnableWindow(TRUE);
	}

	// Set eac filter.
	if (_CurClass.bEACAll == TRUE) {
		m_techAlarmCfgAllEACs.SetCheck(1);
		OnTechAlarmCheckAllEAC();
	}
	else {
		m_techAlarmCfgAllEACs.SetCheck(0);
		m_techAlarmCfgAllEACs.EnableWindow(TRUE);
		
		m_techAlarmCfgEAC50.SetCheck(_CurClass.bEAC50);
		m_techAlarmCfgEAC51.SetCheck(_CurClass.bEAC51);
		m_techAlarmCfgEAC52.SetCheck(_CurClass.bEAC52);
		m_techAlarmCfgEAC53.SetCheck(_CurClass.bEAC53);
		m_techAlarmCfgEAC54.SetCheck(_CurClass.bEAC54);
		m_techAlarmCfgEAC55.SetCheck(_CurClass.bEAC55);
		m_techAlarmCfgEAC56.SetCheck(_CurClass.bEAC56);
		m_techAlarmCfgEAC57.SetCheck(_CurClass.bEAC57);
		m_techAlarmCfgEAC58.SetCheck(_CurClass.bEAC58);
		m_techAlarmCfgEAC59.SetCheck(_CurClass.bEAC59);
		
		m_techAlarmCfgEAC50.EnableWindow(TRUE);
		m_techAlarmCfgEAC51.EnableWindow(TRUE);
		m_techAlarmCfgEAC52.EnableWindow(TRUE);
		m_techAlarmCfgEAC53.EnableWindow(TRUE);
		m_techAlarmCfgEAC54.EnableWindow(TRUE);
		m_techAlarmCfgEAC55.EnableWindow(TRUE);
		m_techAlarmCfgEAC56.EnableWindow(TRUE);
		m_techAlarmCfgEAC57.EnableWindow(TRUE);
		m_techAlarmCfgEAC58.EnableWindow(TRUE);
		m_techAlarmCfgEAC59.EnableWindow(TRUE);
	}

	// set the time selected.
	lStart_Time_In_Secs = _CurClass.start_time;
	lEnd_Time_In_Secs = _CurClass.end_time;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(lStart_Time_In_Secs));
	m_IrEndTime.SetWindowText(CMappingBuffer::ConvertTimeToString(lEnd_Time_In_Secs));
}

template <class T> void CTechAlarmCfgDlg::RecordFilter(T & _CurClass)
{
	_CurClass.bSourceAll = m_techAlarmCfgAllSources.GetCheck();
	_CurClass.bSourceGlide = m_techAlarmCfgGLIDE.GetCheck();
	_CurClass.bSourcePublic = m_techAlarmCfgPublic.GetCheck();
	_CurClass.bSourceST = m_techAlarmCfgFCT.GetCheck();
	_CurClass.bSourceJeye = m_techAlarmCfgJEyes.GetCheck();
	_CurClass.bSourceEmas = m_techAlarmCfgEMAS.GetCheck();
	_CurClass.bSourceEA = m_techAlarmCfgEA.GetCheck();
	_CurClass.bSourceTP = m_techAlarmCfgTP.GetCheck();
	_CurClass.bSourceERS = m_techAlarmCfgERS.GetCheck();/* ver ERS */

	_CurClass.bZoneAll = m_techAlarmCfgAllZones.GetCheck();
	_CurClass.bZone1 = m_techAlarmCfgZone1.GetCheck();
	_CurClass.bZone2 = m_techAlarmCfgZone2.GetCheck();
	_CurClass.bZone3 = m_techAlarmCfgZone3.GetCheck();
	_CurClass.bZone4 = m_techAlarmCfgZone4.GetCheck();
	_CurClass.bZone5 = m_techAlarmCfgZone5.GetCheck();
	_CurClass.bZone6 = m_techAlarmCfgZone6.GetCheck();
	_CurClass.bZoneTunnel = m_techAlarmCfgTunnel.GetCheck();
	_CurClass.bZoneCtlRoom = m_techAlarmCfgCtlRoom.GetCheck();
	_CurClass.start_time = lStart_Time_In_Secs;
	_CurClass.end_time = lEnd_Time_In_Secs;

	_CurClass.bZoneFCT = m_techAlarmCfgZoneFCT.GetCheck();
	_CurClass.bZoneWVT = m_techAlarmCfgZoneWVT.GetCheck();
	_CurClass.bZoneSGT = m_techAlarmCfgZoneSGT.GetCheck();

	_CurClass.bEACAll = m_techAlarmCfgAllEACs.GetCheck();
	_CurClass.bEAC50 = m_techAlarmCfgEAC50.GetCheck();
	_CurClass.bEAC51 = m_techAlarmCfgEAC51.GetCheck();
	_CurClass.bEAC52 = m_techAlarmCfgEAC52.GetCheck();
	_CurClass.bEAC53 = m_techAlarmCfgEAC53.GetCheck();
	_CurClass.bEAC54 = m_techAlarmCfgEAC54.GetCheck();
	_CurClass.bEAC55 = m_techAlarmCfgEAC55.GetCheck();
	_CurClass.bEAC56 = m_techAlarmCfgEAC56.GetCheck();
	_CurClass.bEAC57 = m_techAlarmCfgEAC57.GetCheck();
	_CurClass.bEAC58 = m_techAlarmCfgEAC58.GetCheck();
	_CurClass.bEAC59 = m_techAlarmCfgEAC59.GetCheck();
}

void CTechAlarmCfgDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CTechAlarmCfgDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}

void CTechAlarmCfgDlg::SetParent(CView *pParent)
{
	 ParentWnd = pParent;
}

CView* CTechAlarmCfgDlg::GetParent()
{
	return ParentWnd;
}

void CTechAlarmCfgDlg::UpdateSelectedList(CString sCategory,HTREEITEM hItem)
{
	CReportCtrl *pList=&m_FilterListCtrl;

	for (int i = 0; i < m_Filter.aAllEquipType.GetSize(); i++)
	{
		if (sCategory.CompareNoCase("All") == 0)
		{
			if (m_Filter.aAllEquipType[i].nStatus == 1)
			{
				AddToList(m_Filter.aAllEquipType[i]);
			}
		}
		else if (sCategory.CompareNoCase(_T("Selected Sources")) == 0)
		{
			if (m_techAlarmCfgEMAS.GetCheck() == 1) // if EMAS checked,
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("EMAS")) == 0) )
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}

			if (m_techAlarmCfgEA.GetCheck() == 1)
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("EA")) == 0) )
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}

			if (m_techAlarmCfgGLIDE.GetCheck() == 1)
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("GLIDE")) == 0) )
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}

			if (m_techAlarmCfgJEyes.GetCheck() == 1)
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("JEYE")) == 0) )
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}

			if (m_techAlarmCfgFCT.GetCheck() == 1)
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("FCT")) == 0)  
					|| (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("WVT")) == 0)//Wangda added for WVT version
					|| (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("SGT")) == 0))//Zhenbiao added for SGT version
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}

			/* ver ERS */
			if (m_techAlarmCfgERS.GetCheck() == 1)
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("ERS")) == 0) )
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}

			if (m_techAlarmCfgPublic.GetCheck() == 1)
			{
				if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(_T("PUBLIC")) == 0) )
				{
					if (m_Filter.aAllEquipType[i].nStatus == 1)
					{
						AddToList(m_Filter.aAllEquipType[i]);
					}
				}
			}
		}

		else
		{
			if ( (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sCategory) == 0)
					||
					(m_Filter.aAllEquipType[i].sCat.CompareNoCase(sCategory) == 0)
					||
					(m_Filter.aAllEquipType[i].sSubCat.CompareNoCase(sCategory) == 0)
					||
					(m_Filter.aAllEquipType[i].sName.CompareNoCase(sCategory) == 0)
			   )
			{
				CString out;
				out.Format("src = %s; cat = %s; name = %s; status = %d",m_Filter.aAllEquipType[i].sSrc, m_Filter.aAllEquipType[i].sCat, m_Filter.aAllEquipType[i].sName, m_Filter.aAllEquipType[i].nStatus);
				//				AfxMessageBox(out);
				if (m_Filter.aAllEquipType[i].nStatus == 1)
				{
					AddToList(m_Filter.aAllEquipType[i]);
				}
			}
		}
	}
}

// EMAS source
void CTechAlarmCfgDlg::OnSourceEmas()
{
	InitEMASTree();

	if (m_techAlarmCfgEMAS.GetCheck() == 1)
	{
		SetFilterFlag(_T("EMAS"), 1);
	}
	else
	{
		SetFilterFlag(_T("EMAS"), 0);
	}

	SourceChecked();
	m_Tree.Expand(hAll, TVE_EXPAND);
}

// Jeye
void CTechAlarmCfgDlg::OnSourceJeye()
{
	if (m_techAlarmCfgJEyes.GetCheck() == 1)
	{
		hJeye = m_Tree.InsertItem(_T("JEYE"), SRC_LEV,SRC_LEV, hAll);
		SetFilterFlag(_T("JEYE"), 1);
	}

	else
	{
		m_Tree.DeleteItem(hJeye);
		SetFilterFlag(_T("JEYE"), 0);
	}

	TemplateSource(&m_techAlarmCfgJEyes, _T("JEYE"), hJeye);
	SourceChecked();
}

// GLIDE
void CTechAlarmCfgDlg::OnSourceGlide()
{
	if (m_techAlarmCfgGLIDE.GetCheck() == 1)
	{
		hGLIDE = m_Tree.InsertItem(_T("GLIDE"), SRC_LEV,SRC_LEV, hAll);
		SetFilterFlag(_T("GLIDE"), 1);
	}

	else
	{
		m_Tree.DeleteItem(hGLIDE);
		SetFilterFlag(_T("GLIDE"), 0);
	}

	TemplateSource(&m_techAlarmCfgGLIDE, _T("GLIDE"), hGLIDE);

	SourceChecked();
}
//ST
void CTechAlarmCfgDlg::OnSourceFCT()
{
	if (m_techAlarmCfgFCT.GetCheck() == 1)
	{
		hFCT = m_Tree.InsertItem(_T("FCT"), SRC_LEV,SRC_LEV, hAll);//WangDa modified for WVT version
		hWVT = m_Tree.InsertItem(_T("WVT"), SRC_LEV,SRC_LEV, hAll);
		hSGT = m_Tree.InsertItem(_T("SGT"), SRC_LEV,SRC_LEV, hAll);//Zhenbiao modified for SGT version
		SetFilterFlag(_T("SGT"), 1);
		SetFilterFlag(_T("WVT"), 1);
		SetFilterFlag(_T("FCT"), 1);
	}

	else
	{
		SetFilterFlag(_T("FCT"), 0);
		SetFilterFlag(_T("WVT"), 0);
		SetFilterFlag(_T("SGT"), 0);
		m_Tree.DeleteItem(hFCT);
		m_Tree.DeleteItem(hWVT);
		m_Tree.DeleteItem(hSGT);
	}

	TemplateSource(&m_techAlarmCfgFCT, _T("FCT"), hFCT);
	TemplateSource(&m_techAlarmCfgFCT, _T("WVT"), hWVT);      //WangDa added for WVT version
	TemplateSource(&m_techAlarmCfgFCT, _T("SGT"), hSGT);      //Zhenbiao added for SGT version
	SourceChecked();
}

// public call in
void CTechAlarmCfgDlg::OnSourcePublic()
{
	if (m_techAlarmCfgPublic.GetCheck()  == 1 )
	{
		hPublic = m_Tree.InsertItem(_T("PUBLIC"), SRC_LEV,SRC_LEV, hAll);
		SetFilterFlag(_T("PUBLIC"), 1);
	}

	else
	{
		m_Tree.DeleteItem(hPublic);
		SetFilterFlag(_T("PUBLIC"), 0);
	}

	TemplateSource(&m_techAlarmCfgPublic, _T("PUBLIC"), hPublic);
	SourceChecked();
}

void CTechAlarmCfgDlg::ClearList()
{
	CReportCtrl *pList=&m_FilterListCtrl;
	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();
	pList->SetRedraw(TRUE);
}

void CTechAlarmCfgDlg::TemplateSource(CButton* pCheck, CString sSrc, HTREEITEM hTemplateTreeItem)
{
	UpdateData(TRUE);
   
	CReportCtrl *pList=&m_FilterListCtrl;
	int nSize  = m_Filter.aAllEquipType.GetSize();

	if (pCheck->GetCheck() == 1)
	{
		// add to the tree ctrl
//		hTemplateTreeItem = m_Tree.InsertItem(sSrc, SRC_LEV,SRC_LEV, hAll);

		for (int i =0; i <nSize; i++)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sSrc) != 0)
				continue;

			m_Filter.aAllEquipType[i].nStatus = 1;
			AddToList( m_Filter.aAllEquipType[i]);

			m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,CAT_LEV,CAT_LEV, hTemplateTreeItem);
		}
	}

	else
	{
//		m_Tree.DeleteItem(hTemplateTreeItem);

		// Update List
		for (int i =0; i <nSize; i++)
		{
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sSrc) != 0)
				continue;

			m_Filter.aAllEquipType[i].nStatus = 0;

			for (int j= 0; j<pList->GetItemCount(); j++)
			{
				if ( pList->GetItemText(j, 0).CompareNoCase(m_Filter.aAllEquipType[i].sName) == 0)
				{
					pList->DeleteItem(j);
				}
			}
		}
	}

//	m_Tree.SetFocus();
	m_Tree.Expand(hAll, TVE_EXPAND);
	m_Tree.SortChildren(TVI_ROOT);
}

void CTechAlarmCfgDlg::SourceChecked()
{
	m_Tree.SelectItem(hAll);
//	m_Tree.SelectSetFirstVisible(hAll);
}

void CTechAlarmCfgDlg::AddToList(CGlobeVar::ST_AllEquipmentType Eqt)
{
	CReportCtrl *pList=&m_FilterListCtrl;
	CString sEqt;
	sEqt.Format("%s", Eqt.sName);
	if (IsItemInList(sEqt) == false)
	{
		pList->InsertItem(0, sEqt);
	}
}

bool CTechAlarmCfgDlg::IsItemInList(CString sEqt)
{
	CReportCtrl *pList=&m_FilterListCtrl;
	int nSize = pList->GetItemCount();
	CString sSel;
	bool bFound(false);

	for (int i=0;i<nSize; i++)
	{
		sSel = pList->GetItemText(i,0);

		if (sSel.CompareNoCase(sEqt) == 0)
		{
			bFound = true;
			break;
		}
	}

	return bFound;
}

void CTechAlarmCfgDlg::SelectAllSource()
{
	if (m_techAlarmCfgAllSources.GetCheck()==1)
	{
		m_techAlarmCfgGLIDE.SetCheck(1);
		m_techAlarmCfgPublic.SetCheck(1);
		m_techAlarmCfgFCT.SetCheck(1);
		m_techAlarmCfgJEyes.SetCheck(1);
		m_techAlarmCfgEMAS.SetCheck(1);
		m_techAlarmCfgEA.SetCheck(1);
		m_techAlarmCfgTP.SetCheck(1);

		m_techAlarmCfgERS.SetCheck(1);/* ver ERS */
		m_techAlarmCfgERS.EnableWindow(FALSE);/* ver ERS */

		m_techAlarmCfgGLIDE.EnableWindow(FALSE);
		m_techAlarmCfgPublic.EnableWindow(FALSE);
		m_techAlarmCfgFCT.EnableWindow(FALSE);
		m_techAlarmCfgJEyes.EnableWindow(FALSE);
		m_techAlarmCfgEMAS.EnableWindow(FALSE);
		m_techAlarmCfgEA.EnableWindow(FALSE);
		m_techAlarmCfgTP.EnableWindow(FALSE);

		m_Tree.DeleteAllItems();
		hAll = m_Tree.InsertItem(_T("All"), ALL_LEV,ALL_LEV);
	}
	else
	{
		m_techAlarmCfgGLIDE.SetCheck(0);
		m_techAlarmCfgPublic.SetCheck(0);
		m_techAlarmCfgFCT.SetCheck(0);
		m_techAlarmCfgJEyes.SetCheck(0);
		m_techAlarmCfgEMAS.SetCheck(0);
		m_techAlarmCfgEA.SetCheck(0);
		m_techAlarmCfgTP.SetCheck(0);
		m_techAlarmCfgERS.SetCheck(0);/* ver ERS */
		m_techAlarmCfgERS.EnableWindow(TRUE);/* ver ERS */

		m_techAlarmCfgGLIDE.EnableWindow(TRUE);
		m_techAlarmCfgPublic.EnableWindow(TRUE);
		m_techAlarmCfgFCT.EnableWindow(TRUE);
		m_techAlarmCfgJEyes.EnableWindow(TRUE);
		m_techAlarmCfgEMAS.EnableWindow(TRUE);
		m_techAlarmCfgEA.EnableWindow(TRUE);
		m_techAlarmCfgTP.EnableWindow(TRUE);

		m_Tree.SetItemText(hAll, _T("Selected Sources"));

		m_Tree.DeleteAllItems();
		hAll = m_Tree.InsertItem(_T("Selected Sources"), ALL_LEV,ALL_LEV);
	}

	// clear all the contents in the list
	ClearList();

	SelectSourceEmas();
	SelectSourceEa();
	SelectSourceJeye();
	SelectSourceGlide();
	SelectSourceFCT();
	SelectSourceERS();/* ver ERS */
	SelectSourcePublic();
}

void CTechAlarmCfgDlg::SelectSourceEmas()
{
	InitEMASTree();
	m_Tree.Expand(hAll, TVE_EXPAND);
}

void CTechAlarmCfgDlg::SelectSourceEa()
{
	if (m_techAlarmCfgEA.GetCheck() == 1)
	{
		hEA = m_Tree.InsertItem(_T("EA"), SRC_LEV,SRC_LEV, hAll);
	}

	else
	{
		m_Tree.DeleteItem(hEA);
	}

	/* Modify*/
	SelectTemplateSource(&m_techAlarmCfgEA, _T("EA"), hEA);
	SourceChecked();
}

void CTechAlarmCfgDlg::SelectSourceJeye()
{
	if (m_techAlarmCfgJEyes.GetCheck() == 1)
	{
		hJeye = m_Tree.InsertItem(_T("JEYE"), SRC_LEV,SRC_LEV, hAll);
	}

	else
	{
		m_Tree.DeleteItem(hJeye);
	}

	/* Modify*/
	SelectTemplateSource(&m_techAlarmCfgJEyes, _T("JEYE"), hJeye);
	SourceChecked();
}

void CTechAlarmCfgDlg::SelectSourceGlide()
{
	if (m_techAlarmCfgGLIDE.GetCheck() == 1)
	{
		hGLIDE = m_Tree.InsertItem(_T("GLIDE"), SRC_LEV,SRC_LEV, hAll);
	}

	else
	{
		m_Tree.DeleteItem(hGLIDE);
	}

	/* Modify*/
	SelectTemplateSource(&m_techAlarmCfgGLIDE, _T("GLIDE"), hGLIDE);

	SourceChecked();
}

void CTechAlarmCfgDlg::SelectSourceFCT()
{
	if (m_techAlarmCfgFCT.GetCheck() == 1)
	{
		hFCT = m_Tree.InsertItem(_T("FCT"), SRC_LEV,SRC_LEV, hAll); //WangDa modified for WVT version
		hWVT = m_Tree.InsertItem(_T("WVT"), SRC_LEV,SRC_LEV,hAll);
		hSGT = m_Tree.InsertItem(_T("SGT"), SRC_LEV,SRC_LEV,hAll);//Zhenbiao modified for SGT version
	}

	else
	{
		m_Tree.DeleteItem(hFCT);
		m_Tree.DeleteItem(hWVT);
		m_Tree.DeleteItem(hSGT);
	}

	// Modify
	SelectTemplateSource(&m_techAlarmCfgFCT, _T("FCT"), hFCT);
	SelectTemplateSource(&m_techAlarmCfgFCT, _T("WVT"), hWVT); //WangDa added for WVT version
	SelectTemplateSource(&m_techAlarmCfgFCT, _T("SGT"), hSGT); //Zhenbiao added for SGT version
	SourceChecked();
}

/* ver ERS */
void CTechAlarmCfgDlg::SelectSourceERS()
{
	if (m_techAlarmCfgERS.GetCheck() == 1)
	{
		hERS = m_Tree.InsertItem(_T("ERS"), SRC_LEV,SRC_LEV, hAll);
	}

	else
	{
		m_Tree.DeleteItem(hERS);
	}

	// Modify
	SelectTemplateSource(&m_techAlarmCfgERS, _T("ERS"), hERS);
	SourceChecked();
}

void CTechAlarmCfgDlg::SelectSourcePublic()
{
	if (m_techAlarmCfgPublic.GetCheck()  == 1 )
	{
		hPublic = m_Tree.InsertItem(_T("PUBLIC"), SRC_LEV,SRC_LEV, hAll);
	}

	else
	{
		m_Tree.DeleteItem(hPublic);
	}

	SelectTemplateSource(&m_techAlarmCfgPublic, _T("PUBLIC"), hPublic);
	SourceChecked();
}

void CTechAlarmCfgDlg::SelectTemplateSource(CButton* pCheck, CString sSrc,
		HTREEITEM hTemplateTreeItem)
{
	UpdateData(TRUE);

	CReportCtrl *pList=&m_FilterListCtrl;
	int nSize  = m_Filter.aAllEquipType.GetSize();

	// if source -> glide is selected
	if (pCheck->GetCheck() == 1)
	{
		for (int i =0; i <nSize; i++)
		{
			// only suitable for the emas equipment
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sSrc) != 0)
				continue;

			if (m_Filter.aAllEquipType[i].nStatus == 1)
			{
				AddToList( m_Filter.aAllEquipType[i]);
			}

			m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,CAT_LEV,CAT_LEV, hTemplateTreeItem);
		}
	}

	else
	{
		// Update List
		for (int i =0; i <nSize; i++)
		{
			// only suitable for the emas equipment
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sSrc) != 0)
				continue;

			for (int j= 0; j<pList->GetItemCount(); j++)
			{
				if ( pList->GetItemText(j, 0).CompareNoCase(m_Filter.aAllEquipType[i].sName) == 0)
				{
					pList->DeleteItem(j);
				}
			}
		}
	}

	m_Tree.Expand(hAll, TVE_EXPAND);
	m_Tree.SortChildren(TVI_ROOT);
}

void CTechAlarmCfgDlg::OnIrStartTime()
{
	CTime myTime = lStart_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK)
	{
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CTechAlarmCfgDlg::OnBtnSt()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_IrStartTime.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second
}

void CTechAlarmCfgDlg::OnIrEndTime()
{
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrEndTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CTechAlarmCfgDlg::OnBtnEt()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_IrEndTime.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second
}

bool CTechAlarmCfgDlg::CheckTimeRangeValid()
{
	if ( (lEnd_Time_In_Secs > 0) && (lStart_Time_In_Secs == 0))
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = _T("Start Time has not been selected, please select a valid start time!");
		dlg.DoModal();
		return false;
	}

	if ( (lEnd_Time_In_Secs == 0) && (lStart_Time_In_Secs > 0))
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = _T("End Time has not been selected, please select a valid end time!");
		dlg.DoModal();
		return false;
	}

	if ( lEnd_Time_In_Secs < lStart_Time_In_Secs )
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = _T("End Time shall be greater than Start Time!");
		dlg.DoModal();
		return false;
	}

	return true;
}

void CTechAlarmCfgDlg::SetFilter(CTechAlarmShareData filter)
{
	m_Filter = filter;
}

CTechAlarmShareData CTechAlarmCfgDlg::GetFilter()
{
	return m_Filter;
}

// extract the emas tree method
void CTechAlarmCfgDlg::InitEMASTree()
{
	HTREEITEM	sCam, sVMS, sVMSFull, sLUS, sFELS, sSCSS, sFou;
	HTREEITEM	sPMCS;
	HTREEITEM	sPMCS_vent, sPMCS_AirCon, sPMCS_Lights, sPMCS_Drainage, sPMCS_DS, sPMCS_Power;
	HTREEITEM	sFire, sNMS, sCS, sPLC;			//WangDa added for TT172
	HTREEITEM	sEMAS_Server, sTTD_Threshold, sEMAS_UPS;
	HTREEITEM	sCam_NEW;

	HTREEITEM   hTemp;
	UpdateData(TRUE);

	CReportCtrl *pList=&m_FilterListCtrl;
	int nSize  = m_Filter.aAllEquipType.GetSize();

	CString sTemp;

	if (m_techAlarmCfgEMAS.GetCheck() == 1)
	{
		// add to the tree ctrl
		hEMAS = m_Tree.InsertItem("EMAS", SRC_LEV,SRC_LEV, hAll);

		//sVMS=m_Tree.InsertItem("VMS",CAT_LEV,CAT_LEV, hEMAS);
		sVMSFull=m_Tree.InsertItem("VMS (Full Graphic)",CAT_LEV,CAT_LEV, hEMAS);
		//sCam=m_Tree.InsertItem("Video",CAT_LEV,CAT_LEV,hEMAS);
		sCam_NEW=m_Tree.InsertItem("Video",CAT_LEV,CAT_LEV,hEMAS);
		sLUS=m_Tree.InsertItem("LUS",CAT_LEV,CAT_LEV, hEMAS);
		sPMCS=m_Tree.InsertItem("PMCS",CAT_LEV,CAT_LEV, hEMAS);
		/*-----------------WangDa added for TT172----------------------*/
		
		sFire=m_Tree.InsertItem("Fire Protection System",CAT_LEV,CAT_LEV, hEMAS);
		sNMS=m_Tree.InsertItem("Network Monitoring System",CAT_LEV,CAT_LEV, hEMAS);
		sCS=m_Tree.InsertItem("Communication System",CAT_LEV,CAT_LEV, sPMCS);
		sPLC=m_Tree.InsertItem("PLC System",CAT_LEV,CAT_LEV,sPMCS);

		sFELS = m_Tree.InsertItem("FELS", CAT_LEV,CAT_LEV,hEMAS);
		sSCSS = m_Tree.InsertItem("SCSS & WCSS", CAT_LEV, CAT_LEV, hEMAS);
		sFou = m_Tree.InsertItem("CTE Tunnels FO", CAT_LEV, CAT_LEV, hEMAS);
		sEMAS_Server = m_Tree.InsertItem("Emas machine",CAT_LEV,CAT_LEV, hEMAS);
		sTTD_Threshold  = m_Tree.InsertItem("TTD Threshold",CAT_LEV,CAT_LEV, hEMAS);
		sEMAS_UPS = m_Tree.InsertItem("Emas UPS",CAT_LEV,CAT_LEV, hEMAS);

		sPMCS_vent=m_Tree.InsertItem("Ventilation",SUB_CAT_LEV,SUB_CAT_LEV, sPMCS);
		sPMCS_AirCon=m_Tree.InsertItem("Air-Conditioning",SUB_CAT_LEV,SUB_CAT_LEV, sPMCS);
		sPMCS_Lights=m_Tree.InsertItem("Lightings",SUB_CAT_LEV,SUB_CAT_LEV, sPMCS);
		sPMCS_Drainage=m_Tree.InsertItem("Drainage",SUB_CAT_LEV,SUB_CAT_LEV, sPMCS);
		sPMCS_DS=m_Tree.InsertItem("Door and Staircases",SUB_CAT_LEV,SUB_CAT_LEV, sPMCS);
		sPMCS_Power=m_Tree.InsertItem("Power",SUB_CAT_LEV,SUB_CAT_LEV, sPMCS);

		for (int i =0; i <nSize; i++)
		{
			// only suitable for the emas equipment
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("EMAS") != 0)
			{
				continue;
			}

// 			if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("VMS") == 0)
// 			{
// 				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sVMS);
// 			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("VMS (Full Graphic)") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sVMSFull);
			}
// 			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("Video") == 0)
// 			{
// 				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sCam);
// 			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("Video") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sCam_NEW);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("LUS") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName, SUB_CAT_LEV,SUB_CAT_LEV, sLUS);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("PMCS") == 0)
			{
				if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Ventilation") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,EQT_LEV,EQT_LEV, sPMCS_vent);
				}
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Air-Conditioning") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,EQT_LEV,EQT_LEV, sPMCS_AirCon);
				}
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Lightings") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,EQT_LEV,EQT_LEV, sPMCS_Lights);
				}
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Drainage") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,EQT_LEV,EQT_LEV, sPMCS_Drainage);
				}
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Doors and Staircases") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,EQT_LEV,EQT_LEV, sPMCS_DS);
				}
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Power") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,EQT_LEV,EQT_LEV, sPMCS_Power);
				}
				/*--------------WangDa added for TT172-------------*/
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("Communication System") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sCS);
				}
				else if (m_Filter.aAllEquipType[i].sSubCat.CompareNoCase("PLC") == 0)
				{
					hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sPLC);
				}
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("FELS") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sFELS);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("SCSS & WCSS") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sSCSS);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("CTE Tunnels FO") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sFou);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("EMAS machine") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sEMAS_Server);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("TTD Threshold") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sTTD_Threshold);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("EMAS UPS") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sEMAS_UPS);
			}
			/*--------------WangDa added for TT172-------------*/
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("Fire Protection System") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sFire);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("Network Monitoring System") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sNMS);
			}
			else if (m_Filter.aAllEquipType[i].sCat.CompareNoCase("Communication System") == 0)
			{
				hTemp = m_Tree.InsertItem(m_Filter.aAllEquipType[i].sName,SUB_CAT_LEV,SUB_CAT_LEV, sCS);
			}
			 
			if (m_Filter.aAllEquipType[i].nStatus == 1)
			{
				AddToList( m_Filter.aAllEquipType[i]);
			}
		}
	}
	else
	{
		// remove from the tree ctrl
		m_Tree.DeleteItem(hEMAS);
		for (int i =0; i <nSize; i++)
		{
			// only suitable for the emas equipment
			if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase("EMAS") != 0)
				continue;

			for (int j= 0; j<pList->GetItemCount(); j++)
			{
				sTemp = pList->GetItemText(j, 0);
				if (sTemp.CompareNoCase(m_Filter.aAllEquipType[i].sName) == 0)
					pList->DeleteItem(j);
			}
		}
	}
}

void CTechAlarmCfgDlg::SetFilterFlag(CString sSrc, int val)
{
	int nSize  = m_Filter.aAllEquipType.GetSize();
	for (int i =0; i <nSize; i++)
	{
		if (m_Filter.aAllEquipType[i].sSrc.CompareNoCase(sSrc) != 0)
			continue;

		m_Filter.aAllEquipType[i].nStatus = val;
	}
}

/* ver ERS */
void CTechAlarmCfgDlg::OnSourceERS()
{
		if (m_techAlarmCfgERS.GetCheck() == 1)
	{
		hERS = m_Tree.InsertItem(_T("ERS"), SRC_LEV,SRC_LEV, hAll);
		SetFilterFlag(_T("ERS"), 1);
	}

	else
	{
		SetFilterFlag(_T("ERS"), 0);
		m_Tree.DeleteItem(hERS);
	}

	TemplateSource(&m_techAlarmCfgERS, _T("ERS"), hERS);
	SourceChecked();
}

void CTechAlarmCfgDlg::OnSourceEa()
{
	if (m_techAlarmCfgEA.GetCheck() == 1)
	{
		hEA = m_Tree.InsertItem(_T("EA"), SRC_LEV,SRC_LEV, hAll);
		SetFilterFlag(_T("EA"), 1);
	}

	else
	{
		SetFilterFlag(_T("EA"), 0);
		m_Tree.DeleteItem(hEA);
	}

	TemplateSource(&m_techAlarmCfgEA, _T("EA"), hEA);
	SourceChecked();
}


