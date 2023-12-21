// EquipControllAllDlg.cpp : implementation file
//
/******************************************************************************************/
/* 								 EquipControllAllDlg.cpp 								  */
/*----------------------------------------------------------------------------------------*/
/*	This class is to implement Equipment control All Dialog								  */
/*----------------------------------------------------------------------------------------*/
/* Authors : Zhouliang 																	  */
/* Modified: Yinghe																		  */
/* Created :																			  */
/******************************************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "EquipControlAllDlg.h"
#include "EquipmentControlUtil.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CEquipControlAllDlg dialog

CEquipControlAllDlg::CEquipControlAllDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEquipControlAllDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEquipControlAllDlg)
	m_iToggleDuration = 0;
	//}}AFX_DATA_INIT
	bCloseWindow = FALSE;
	bPreIsSingleSelection=TRUE;
	sPreSelectedID="";

	bInferPlan = false;

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	m_sRecords = "0";

	m_strITS = "";
}

void CEquipControlAllDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEquipControlAllDlg)
	DDX_Control(pDX, IDC_BUTTON_TOGGLE_DURATION, m_buttonToggleDuration);
	DDX_Control(pDX, IDC_EDIT_TOGGLE_DURATION, m_cToggleDuration);
	DDX_Control(pDX, IDC_STATIC_TOGGLE_DURATION, m_LabelToggleDuration);
	DDX_Control(pDX, IDC_LOADING, m_Loading);
	DDX_Control(pDX, IDOK, m_CloseWindow);
	DDX_Control(pDX, IDC_TAB, m_TabCtl);
	DDX_Control(pDX, IDC_LIST, m_EquipList);
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	DDX_Text(pDX, IDC_COUNT, m_sRecords);
	DDX_Text(pDX, IDC_EDIT_TOGGLE_DURATION, m_iToggleDuration);
	//}}AFX_DATA_MAP
}

void CEquipControlAllDlg::InitResponseDialog(CControllableDialog *pDlg)
{
	m_EquipCtrlSubDlg.InitResponseDialog(pDlg);

	CControllableDialog::InitResponseDialog(pDlg);
}

void CEquipControlAllDlg::OnCancel()
{
	CDialog::OnCancel();
}

BEGIN_MESSAGE_MAP(CEquipControlAllDlg, CDialog)
	//{{AFX_MSG_MAP(CEquipControlAllDlg)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	ON_NOTIFY(NM_CLICK, IDC_LIST, OnClickList)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_LIST, OnItemchangedList)
	ON_WM_CLOSE()
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	ON_NOTIFY(WM_KEYUP, IDC_LIST, OnKeyUp)
	ON_NOTIFY(LVN_KEYDOWN, IDC_LIST, OnKeydownList)
	ON_BN_CLICKED(IDC_BUTTON_TOGGLE_DURATION, OnButtonToggleDuration)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEquipControlAllDlg message handlers

BOOL CEquipControlAllDlg::OnInitDialog()
{
	try
	{
		CControllableDialog::OnInitDialog();

		InitListHeader();
		InitInferCandidate();
		InitTab();
		InitTree();
		m_Loading.ShowWindow(FALSE);

		pFrame->gAllHwnd = this->m_hWnd;
		SetWindowText(strTitle);

		HideToggleDuration();
		m_cToggleDuration.SetLimitText(2);

		aTunnelBox1.RemoveAll();
		aTunnelBox1.Add("axtsf_ts01");
		aTunnelBox1.Add("axtsf_ts02");
		aTunnelBox2.RemoveAll();
		aTunnelBox2.Add("axtsf_ts03");
		aTunnelBox2.Add("axtsf_ts04");
		aTunnelBox2.Add("axtsf_ts05");
		aTunnelBox3.RemoveAll();
		aTunnelBox3.Add("axtsf_ts06");
		aTunnelBox3.Add("axtsf_ts07");
		aTunnelBox3.Add("axtsf_ts08");
		aTunnelBox3.Add("axtsf_ts09");
		aTunnelBox4.RemoveAll();
		aTunnelBox4.Add("axtsf_ts10");
		aTunnelBox4.Add("axtsf_ts11");
		aTunnelBox4.Add("axtsf_ts12");
		aTunnelBox4.Add("axtsf_ts13");
		aTunnelBox4.Add("axtsf_ts14");
		aTunnelBox4.Add("axtsf_ts15");

		bKeyMove = FALSE;

		return TRUE;  // return TRUE unless you set the focus to a control
		// EXCEPTION: OCX Property Pages should return FALSE
	}
	catch (...) {
		return FALSE;
	}
}

void CEquipControlAllDlg::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
{
	CIWErrorLog log;
	log.Trace("CEquipControlAllDlg::OnSelchangedTree","start");
	try
	{
		NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;

		CString sItemText = _T(""), sItemRootText = _T("");
		CString tempStr, its_id;

		DoAction("Unlock", "");										//*YL*
		//m_EquipList.UnSelectAllItems();							//*YL*
		m_EquipCtrlSubDlg.m_VenTunnelSectionCtlDlg.ClrChkBox();		//*YL*

		HTREEITEM hIT = pNMTreeView->itemNew.hItem;

		if (pNMTreeView->itemNew.lParam==0)
		{
			if (!m_EquipCtrlSubDlg.m_TabCtl.SelectTabByName("Blank"))
			{
				m_EquipCtrlSubDlg.InsertTab("", "Blank");
			}

			m_EquipList.DeleteAllItems();

			HideToggleDuration();
		}
		else
		{
			sItemText = m_SelectTree.GetItemText(hIT);

			HTREEITEM hRoot, hChild;
			hRoot = hIT;
			do {
				hChild = hRoot;
				hRoot =	m_SelectTree.GetParentItem(hChild);
			} while ( hRoot != NULL );

			sItemRootText = m_SelectTree.GetItemText(hChild);

			its_id = sItemRootText;
			if (!m_EquipCtrlSubDlg.m_TabCtl.SelectTabByName(its_id + sItemText))
			{
				m_EquipCtrlSubDlg.InsertTab(its_id, sItemText);
			}

			tempStr = GetAbbrevName(sItemText, its_id);

			aEMASEqtInfo.RemoveAll(); //clear buffer

			m_EquipList.SetRedraw(FALSE);
			m_EquipList.DeleteAllItems();

			if (GetInferPlan() == true)
			{
				log.Message("CEquipControlAllDlg::OnSelchangedTree()", "inferplan = true; templStr = " + tempStr);
				if (!CandidateContains(tempStr))
				{
					if (!m_EquipCtrlSubDlg.m_TabCtl.SelectTabByName("Blank"))
					{
						m_EquipCtrlSubDlg.InsertTab("", "Blank");
					}

					return;
				}
			}

			tempStr.Replace(its_id,"");

			m_Loading.ShowWindow(TRUE);
			LoadEquipmentListITS(tempStr, sItemText, its_id);
			m_Loading.ShowWindow(FALSE);
			//	LoadEquipmentList(tempStr,sItemText);
			m_EquipList.SetColumnWidth(0, LVSCW_AUTOSIZE);
			m_EquipList.SetRedraw(TRUE);
			bPreIsSingleSelection=TRUE;
			sPreSelectedID="";
			EquipNoSelection();
			m_EquipList.Sort(0, TRUE);	//*YL*

			if(m_strITS.CompareNoCase("ALL") == 0
				&& EquipmentControlUtil::IsToggleDurationApplicable(sItemText))
			{
				short duration;
				BOOL enableControls = IsShowToggleDurationAuthorized();
				if (pApp->pITSEquipCtrl->Get_EmasToggleDuration(sItemText, duration, false))
				{
					ShowToggleDuration(sItemText, duration, enableControls);
				}
				else
				{
					Log.Trace("CEquipControlAllDlg::OnSelchangedTree", "Get toggle duration failed.");
					duration = EquipmentControlUtil::GetToggleDuration(sItemText);
					ShowToggleDuration(sItemText, duration, enableControls);
				}
			}
			else
			{
				HideToggleDuration();
			}
		}

		currentNode = sItemText;
		int nRec =	m_EquipList.GetItemCount();
		m_sRecords.Format("%d", nRec);
		UpdateData(FALSE);

		*pResult = 0;
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnSelchangedTree", "Error occurred");
	}
}

HTREEITEM CEquipControlAllDlg::FindItem(const CString& name, CTreeCtrl& tree, HTREEITEM hRoot)
{
	CString text = tree.GetItemText(hRoot);
	if(text.Compare(name) == 0){
		return hRoot;
	}

	HTREEITEM hSub = tree.GetNextItem(hRoot, TVGN_CHILD);
	while (hSub)
	{
		HTREEITEM hFound = FindItem(name, tree, hSub);
		if(hFound){
			return hFound;
		}

		hSub = tree.GetNextItem(hSub, TVGN_NEXT);
	}

	return NULL;
}

HTREEITEM CEquipControlAllDlg::FindChild(const CString& name, CTreeCtrl& tree, HTREEITEM hRoot)
{
	CString text;

	HTREEITEM hSub = tree.GetNextItem(hRoot, TVGN_CHILD);
	while (hSub)
	{
		text = tree.GetItemText(hSub);
		if(text.Compare(name) == 0){
			return hSub;
		}

		hSub = tree.GetNextItem(hSub, TVGN_NEXT);
	}

	return NULL;
}

void CEquipControlAllDlg::InsertItemIntoTree(CStringArray& aRoots, CString sItem, CTreeCtrl& tree, int index, HTREEITEM hRoot)
{
	if (index == 0){
		HTREEITEM hSub = FindChild(aRoots[index], tree, hRoot);
		if (hSub == NULL){
			InitTreeRootItem(hRoot, &hSub, aRoots[index], 0);
		}

		InsertItemIntoTree(aRoots, sItem, tree, index + 1, hSub);
	}
	else if (index >= aRoots.GetSize()){
		if (FindChild(sItem, tree, hRoot)){
			Log.TraceFormat("CEquipControlAllDlg::InsertItemIntoTree()", "Item already added. Root - [%s], Item - [%s]", aRoots.GetAt(0), sItem);
		}
		else{
			InitTreeSubItem(hRoot, sItem, 1);
		}
	}
	else{
		HTREEITEM hSub = FindChild(aRoots[index], tree, hRoot);
		if(hSub == NULL){
			InitTreeSubItem(hRoot, &hSub, aRoots[index], 0);
		}

		InsertItemIntoTree(aRoots, sItem, tree, index + 1, hSub);
	}
}

BOOL CEquipControlAllDlg::InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, CString sTitle, LPARAM lParam)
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

BOOL CEquipControlAllDlg::InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, LPTSTR sTitle, LPARAM lParam)
{
	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.hInsertAfter = TVI_LAST;
	TreeCtrlItem.item.mask = TVIF_TEXT | TVIF_PARAM;
	TreeCtrlItem.item.pszText = sTitle;
	TreeCtrlItem.item.lParam = lParam;
	*hItem = m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

BOOL CEquipControlAllDlg::InitTreeSubItem(HTREEITEM hParent, LPTSTR sTitle, LPARAM    lParam)
{
	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.item.pszText = sTitle;
	TreeCtrlItem.item.lParam = lParam;
	m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

BOOL CEquipControlAllDlg::InitTreeSubItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam)
{
	char sTemp[2048];	
	sprintf(sTemp, sTitle);

	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.item.pszText = sTemp;
	TreeCtrlItem.item.lParam = lParam;
	*hItem = m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

BOOL CEquipControlAllDlg::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM    lParam)
{
	char sTemp[2048];

	sprintf(sTemp, sTitle);

	TreeCtrlItem.hParent = hParent;
	TreeCtrlItem.item.pszText = sTemp;
	TreeCtrlItem.item.lParam = lParam;
	m_SelectTree.InsertItem(&TreeCtrlItem);

	return TRUE;
}

void CEquipControlAllDlg::InitListHeader()
{
	CReportCtrl *pList=&m_EquipList;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,90; Location,80; Eway Name, 50; Road Name, 100; Dir,50; Kilometer, 100"));
}

void CEquipControlAllDlg::InitList()
{
	CReportCtrl *pList=&m_EquipList;

	pList->DeleteAllItems();

#if FALSE
	pList->InsertItem(0, "amvms_v101","1","5");
	pList->InsertItem(0, "amvms_v103","2","5");
	pList->InsertItem(0, "amvms_v105","3","5");
#endif
}

void CEquipControlAllDlg::InitInferCandidate()
{
	sInferCandidate.clear();
	sInferCandidate.push_back("VMS");
	sInferCandidate.push_back("TED");
	sInferCandidate.push_back("TTD");
	sInferCandidate.push_back("TMD");
	sInferCandidate.push_back("TIP");
	sInferCandidate.push_back("TEP");
	sInferCandidate.push_back("TTP");
	sInferCandidate.push_back("TSP");
	////sInferCandidate.push_back("TIC"); // TIC should not be controlled
	sInferCandidate.push_back("ASI");
	sInferCandidate.push_back("LUS");
	sInferCandidate.push_back("FCTTMD");
	sInferCandidate.push_back("FCTAVMS");
	sInferCandidate.push_back("FCTNES");
	sInferCandidate.push_back("FCTNTLS");
	sInferCandidate.push_back("FCTLUS");
	sInferCandidate.push_back("RVMS");
	sInferCandidate.push_back("CVMS");
	sInferCandidate.push_back("WVTEVMS");
	sInferCandidate.push_back("WVTAVMS");
	sInferCandidate.push_back("WVTLUS");
	sInferCandidate.push_back("SGTEVMS");
	sInferCandidate.push_back("SGTAVMS");
	sInferCandidate.push_back("SGTLUS");
}

void CEquipControlAllDlg::InitTab()
{
	CPoint point;
	RECT rc, rc2;
	int nPageID = 0;

	m_TabCtl.GetWindowRect(&rc);
	this->GetWindowRect(&rc2);
	point.x = rc.left - rc2.left;
	point.y = rc.top - rc2.top;
	point.y = point.y - 18; //Move subdlg up a little bit
	m_TabCtl.SetTopLeftCorner(point); //All subdlg is (point.x, point.y) relative to their parent, which is EquipControlAllDlg
	m_EquipCtrlSubDlg.Create (IDD_DLG_EQUIP_CTL_SUB,this);
	m_TabCtl.AddTab (&m_EquipCtrlSubDlg,_T("         Command List    "), nPageID++);
}

void CEquipControlAllDlg::InitTree()
{
	if (m_strITS == "EMAS"){
		// EMAS
		CString iITSID;
		for (int i = 0; i < m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
		{
			iITSID = m_EquipCtrlSubDlg.stEquipmentCtl[i].sITSID;
			if (iITSID.Compare("EMAS") == 0) {
				if (m_EquipCtrlSubDlg.IsVisible(m_EquipCtrlSubDlg.stEquipmentCtl[i]))
				{
					InsertItemIntoTree(*(m_EquipCtrlSubDlg.stEquipmentCtl[i].aRoots),
						m_EquipCtrlSubDlg.stEquipmentCtl[i].sName, m_SelectTree, 0, TVI_ROOT);
				}
			}
		}
	}
	else if (m_strITS == "ST"){
		// FCT & WVT & SGT
		CString iITSID;
		for (int i = 0; i < m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
		{
			iITSID = m_EquipCtrlSubDlg.stEquipmentCtl[i].sITSID;
			if (iITSID.Compare("FCT") == 0 || iITSID.Compare("WVT") == 0 || iITSID.Compare("SGT") == 0) {
				if (m_EquipCtrlSubDlg.IsVisible(m_EquipCtrlSubDlg.stEquipmentCtl[i]))
				{
					InsertItemIntoTree(*(m_EquipCtrlSubDlg.stEquipmentCtl[i].aRoots),
						m_EquipCtrlSubDlg.stEquipmentCtl[i].sName, m_SelectTree, 0, TVI_ROOT);
				}
			}
		}
	}
	else if (m_strITS == "EA"){
		// EA
		CString iITSID;
		for (int i = 0; i < m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
		{
			iITSID = m_EquipCtrlSubDlg.stEquipmentCtl[i].sITSID;
			if (iITSID.Compare("EA") == 0) {
				if (m_EquipCtrlSubDlg.IsVisible(m_EquipCtrlSubDlg.stEquipmentCtl[i]))
				{
					InsertItemIntoTree(*(m_EquipCtrlSubDlg.stEquipmentCtl[i].aRoots),
						m_EquipCtrlSubDlg.stEquipmentCtl[i].sName, m_SelectTree, 0, TVI_ROOT);
				}
			}
		}
	}
	else if (m_strITS == "PGS"){
		// PGS
		CString iITSID;
		for (int i = 0; i < m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
		{
			iITSID = m_EquipCtrlSubDlg.stEquipmentCtl[i].sITSID;
			if (iITSID == "PGS") {
				if (m_EquipCtrlSubDlg.IsVisible(m_EquipCtrlSubDlg.stEquipmentCtl[i]))
				{
					InsertItemIntoTree(*(m_EquipCtrlSubDlg.stEquipmentCtl[i].aRoots),
						m_EquipCtrlSubDlg.stEquipmentCtl[i].sName, m_SelectTree, 0, TVI_ROOT);
				}
			}
		}
	}
	else if (m_strITS == "ALL"){
		// ALL
		for (int i = 0; i < m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
		{
			if (m_EquipCtrlSubDlg.IsVisible(m_EquipCtrlSubDlg.stEquipmentCtl[i]))
			{
				InsertItemIntoTree(*(m_EquipCtrlSubDlg.stEquipmentCtl[i].aRoots),
					m_EquipCtrlSubDlg.stEquipmentCtl[i].sName, m_SelectTree, 0, TVI_ROOT);
			}
		}
	}
}

void CEquipControlAllDlg::OnClickList(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		CReportCtrl *pList=&m_EquipList;
		CString sCurID;
		CString sEuipIDs = "";

		NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;

		iSelectedItemCount=pList->GetSelectedItemCount();
		if (iSelectedItemCount > 0)
		{
			if(iSelectedItemCount==1)
			{
				sCurID=m_EquipList.GetItemText(pNMListView->iItem, EQUIP_ID_SUBITEM);

				if(bPreIsSingleSelection)
				{
					if(sPreSelectedID.Compare(sCurID)!=0)
					{
						sPreSelectedID=sCurID;
						GetSelectedItemsData();			//WangDa added for WVT version
						EquipSingleSelection(sCurID);
						//UpdateEquipCurrentStatus(sCurID);
					}
				}
				else
				{
					sPreSelectedID=sCurID;
					GetSelectedItemsData();
					EquipSingleSelection(sCurID);
					//UpdateEquipCurrentStatus(sCurID);
				}
			}
			else
			{
				bPreIsSingleSelection=FALSE;
				sCurID=sPreSelectedID="";
				GetSelectedItemsData();
				int nSel(-1);
				CString str;

				m_EquipCtrlSubDlg.sSelIDArray.RemoveAll();

				POSITION pos = pList->GetFirstSelectedItemPosition();
				if (pos == NULL)
					TRACE0("No items were selected!\n");
				else
				{
					while (pos)
					{
						int nItem = pList->GetNextSelectedItem(pos);
						str = pList->GetItemText(nItem, 0);
						m_EquipCtrlSubDlg.sSelIDArray.Add(str);
						if(sEuipIDs!="")
							sEuipIDs += "+";
						sEuipIDs += str;
					}
				}

				EquipMultiSelections(sEuipIDs);
			}
		}
		else
		{
			sPreSelectedID="";
			EquipNoSelection();
			*pResult = 1;
			return;
		}

		*pResult = 0;
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnClickList", "Error occurred");
	}
}

void CEquipControlAllDlg::OnItemchangedList(NMHDR* pNMHDR, LRESULT* pResult)
{
// 	if (bKeyMove == TRUE) {
// 		bKeyMove = FALSE;
// 		OnClickList(pNMHDR, pResult);
// 	}
// 	*pResult = 0;
	CString sEuipIDs = "";
	try
	{
		if (bCloseWindow == TRUE)
		{
			return;
		}
		CReportCtrl *pList=&m_EquipList;
		CString sCurID;

		NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;

		iSelectedItemCount=pList->GetSelectedItemCount();

		if (iSelectedItemCount > 0)
		{
			if(iSelectedItemCount==1)
			{
				sCurID=m_EquipList.GetItemText(pNMListView->iItem, EQUIP_ID_SUBITEM);

				if(bPreIsSingleSelection)
				{
					if(sPreSelectedID.Compare(sCurID)!=0)
					{
						sPreSelectedID=sCurID;
						GetSelectedItemsData();
						EquipSingleSelection(sCurID);
						//UpdateEquipCurrentStatus(sCurID);
					}
				}
				else
				{
					sPreSelectedID=sCurID;
					GetSelectedItemsData();
					EquipSingleSelection(sCurID);
					//UpdateEquipCurrentStatus(sCurID);
				}
			}
			else
			{
				bPreIsSingleSelection=FALSE;
				sCurID=sPreSelectedID="";
				GetSelectedItemsData();
				int nSel(-1);
				CString str;

				m_EquipCtrlSubDlg.sSelIDArray.RemoveAll();

				POSITION pos = pList->GetFirstSelectedItemPosition();
				if (pos == NULL)
					TRACE0("No items were selected!\n");
				else
				{
					while (pos)
					{
						int nItem = pList->GetNextSelectedItem(pos);
						str = pList->GetItemText(nItem, 0);
						m_EquipCtrlSubDlg.sSelIDArray.Add(str);
						if(sEuipIDs!="")
							sEuipIDs += "+";
						sEuipIDs += str;
					}
				}

				EquipMultiSelections(sEuipIDs);
			}
		}
		else
		{
			sPreSelectedID="";
			EquipNoSelection();
			*pResult = 1;
			return;
		}

		*pResult = 0;
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnItemchangedList", "Error occurred");
	}
}

void CEquipControlAllDlg::GetSelectedItemsData()
{
	CReportCtrl *pList=&m_EquipList;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	if (pos == NULL)
		TRACE0("No items were selected!\n");
	else
	{
		int i=0;
		sSelectedID.SetSize(iSelectedItemCount);

		while (pos)
		{
			int nItem = pList->GetNextSelectedItem(pos);
			sSelectedID[i++]=m_EquipList.GetItemText(nItem, EQUIP_ID_SUBITEM);

			TRACE1("Item %d was selected!\n", nItem);
			// you could do your own processing on nItem here
		}
	}
}

void CEquipControlAllDlg::EquipSingleSelection(CString sEquipId)
{
	m_EquipCtrlSubDlg.DoAction("EquipSingleSelection",sEquipId);
	if (GetInferPlan() == true)
		m_EquipCtrlSubDlg.DoAction("DISABLE_RADIO",sEquipId);
}

void CEquipControlAllDlg::EquipMultiSelections(CString sEquipIds)
{
	m_EquipCtrlSubDlg.DoAction("EquipMultiSelections", sEquipIds);
}

void CEquipControlAllDlg::EquipNoSelection()
{
	m_EquipCtrlSubDlg.DoAction("EquipNoSelection","");
}

void CEquipControlAllDlg::EquipmentControll()
{
	pFrame->m_Globe.bAddPrePlan = FALSE;
}

void CEquipControlAllDlg::EquipmentAddtoPPlan()
{
	pFrame->m_Globe.bAddPrePlan = TRUE;

	CControllableDialog *pWnd = (CControllableDialog *)this;
	m_EquipCtrlSubDlg.InitResponseDialog(pWnd);
}

void CEquipControlAllDlg::DoAction(CString sType, CString sCommand)
{
	if (sType.Compare("Close Window") == 0 )
	{
		int nItem(-1);
		nItem = m_EquipList.GetFirstSelectedItem(-1);

		if (nItem <0)
		{
			return;
		}

		int nPos = sCommand.Find("|");
		int nLength = sCommand.GetLength();
		sCommand1 = sCommand.Left(nPos);
		sCommand2 = sCommand.Right(nLength-nPos-1);

		strEq= m_EquipList.GetItemText(nItem, 0);
		HTREEITEM hItem  = m_SelectTree.GetSelectedItem();
		strEqName = m_SelectTree.GetItemText(hItem);

		for (int i = 0; i<m_EquipCtrlSubDlg.iTotalEquipmentCtl;i++)
		{
			if (m_EquipCtrlSubDlg.stEquipmentCtl[i].sName == strEqName)
			{
				strEqName = m_EquipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName;
				break;
			}
		}

		CDialog::OnOK();
	}

	if(sType.Compare("Lock") == 0) {
		m_EquipList.UnSelectAllItems();
		m_EquipList.EnableWindow(FALSE);
	}

	if(sType.Compare("Unlock") == 0) {
		m_EquipList.UnSelectAllItems();
		m_EquipList.EnableWindow(TRUE);
	}

	if(sType.Compare("TunnelBox") == 0) {
		CReportCtrl *pList = &m_EquipList;

		int i, j, iBoxSel, iSize, iListSize = pList->GetItemCount();;
		if (sCommand.GetLength() == 4) {
			// Tunnel Box 1
			iSize = aTunnelBox1.GetSize();
			iBoxSel = atoi(sCommand.Mid(0, 1));
			for (i = 0; i < iSize; i++) {
				for (j = 0; j < iListSize; j++) {
					if (aTunnelBox1[i].CompareNoCase(pList->GetItemText(j, 0)) == 0) {
						if (iBoxSel == 1) {
							pList->SelectItem(j);
						}
						else {
							pList->UnSelectItem(j);
						}
						break;
					}
				}
			}

			// Tunnel Box 2
			iSize = aTunnelBox2.GetSize();
			iBoxSel = atoi(sCommand.Mid(1, 1));
			for (i = 0; i < iSize; i++) {
				for (j = 0; j < iListSize; j++) {
					if (aTunnelBox2[i].CompareNoCase(pList->GetItemText(j, 0)) == 0) {
						if (iBoxSel == 1) {
							pList->SelectItem(j);
						}
						else {
							pList->UnSelectItem(j);
						}
						break;
					}
				}
			}

			// Tunnel Box 3
			iSize = aTunnelBox3.GetSize();
			iBoxSel = atoi(sCommand.Mid(2, 1));
			for (i = 0; i < iSize; i++) {
				for (j = 0; j < iListSize; j++) {
					if (aTunnelBox3[i].CompareNoCase(pList->GetItemText(j, 0)) == 0) {
						if (iBoxSel == 1) {
							pList->SelectItem(j);
						}
						else {
							pList->UnSelectItem(j);
						}
						break;
					}
				}
			}

			// Tunnel Box 4
			iSize = aTunnelBox4.GetSize();
			iBoxSel = atoi(sCommand.Mid(3, 1));
			for (i = 0; i < iSize; i++) {
				for (j = 0; j < iListSize; j++) {
					if (aTunnelBox4[i].CompareNoCase(pList->GetItemText(j, 0)) == 0) {
						if (iBoxSel == 1) {
							pList->SelectItem(j);
						}
						else {
							pList->UnSelectItem(j);
						}
						break;
					}
				}
			}
		}
	}
	//*YL*-----------------------------------------------------------------
}

void CEquipControlAllDlg::EMAS_Reply_Command(const char *CmdID, long ReplyCode)
{
	m_EquipCtrlSubDlg.SendReplyMsg(CmdID, ReplyCode);
}

void CEquipControlAllDlg::OnOK()
{
	try
	{
		if (pFrame->m_pConnectedSock !=NULL)
		{
			pFrame->m_pConnectedSock->SendCancelLusSel();//SendRequestLUSRange();
		}

		bCloseWindow = TRUE;
		CDialog::OnOK();
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnOK", "Error occurred");
	}
}

void CEquipControlAllDlg::OnClose()
{
	CDialog::OnClose();
}

BOOL CEquipControlAllDlg::OnNotify(WPARAM wParam, LPARAM lParam, LRESULT* pResult)
{
	return CDialog::OnNotify(wParam, lParam, pResult);
}

void CEquipControlAllDlg::SetInferPlan(bool bStatus)
{
	bInferPlan = bStatus;
}

bool CEquipControlAllDlg::GetInferPlan()
{
	return bInferPlan;
}

bool CEquipControlAllDlg::CandidateContains(CString tempStr)
{
	return StringUtil::Contains(sInferCandidate, tempStr);
}

////////////////////////////////New Function ///////////////////////
void CEquipControlAllDlg::LoadEquipmentListITS(CString sAbbrev, CString sItemText, CString its_id)
{
	Log.TraceFormat("CEquipControlAllDlg::LoadEquipmentListITS(CString, CString, CString)",
		"Abbrev - [%s], ItemText - [%s], ItsId - [%s]", sAbbrev, sItemText, its_id);

	CString sDIR , sKM_MARK;
	if (sAbbrev.Compare("MON") == 0)	// if it is a video monitor list
	{
		if (pApp->pITSEquipCtrl->Get_VideoMonitorList(&aVideoMonitorInfo) == FALSE)
		{
			ShowErrorDialog(sItemText);
		}

		else
		{
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Name,120; Desc, 100;"));
			int i, iSize = aVideoMonitorInfo.GetSize();
			for (i = 0; i < iSize; i++) {
				m_EquipList.InsertItem(i, aVideoMonitorInfo[i].sEQT_ID,
						aVideoMonitorInfo[i].sEQT_NAME,
						aVideoMonitorInfo[i].sLOC_DESC);
			}
			Log.InsertIPLog("Get_VideoMonitorList","Done");
		}

		return;
	}

	if (sAbbrev.Compare("JCM") ==0)  // Junction Camera List
	{
		//	m_EquipList.DeleteAllItems();
		if (pApp->pITSEquipCtrl->Get_JEYECameraList(&aJEyeCameraInfo) == FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Name,80; Desc, 50; Controller ID,80;"));
			for (int j = 0; j < aJEyeCameraInfo.GetSize(); j++) {
				m_EquipList.InsertItem(0,
						aJEyeCameraInfo[j].EQT_ID,
						aJEyeCameraInfo[j].EQT_NAME,
						aJEyeCameraInfo[j].LOC_DESC,
						aJEyeCameraInfo[j].ATC_ID);
			}
			Log.InsertIPLog("Get_JEYECameraList","Done");
		}

		return;
	}

	if (sAbbrev.Compare("CCTC") ==0)  // KPE Camera List //add 2007-09-10 CCTC -> KCM, KPE version by H.B.
	{
		//	m_EquipList.DeleteAllItems();
		if (pApp->pITSEquipCtrl->Get_KPECameraList(&aKPECameraInfo) == FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Location, 200; Address,100; "));
			for (int j = 0; j < aKPECameraInfo.GetSize(); j++) {
				m_EquipList.InsertItem(0,
						aKPECameraInfo[j].EQT_ID,
						aKPECameraInfo[j].LOC_DESC,
						aKPECameraInfo[j].ADDRESS);
			}
			Log.InsertIPLog("Get_KPECameraList","Done");
		}

		return;
	}
	if	(its_id == "EMAS"){
		CIWErrorLog log;
		log.MessageFormat("EquipControllAllDlg::LoadEquipmentListITS()", "EMAS - %s", sAbbrev);
		if (pApp->pITSEquipCtrl->Get_EqtListEMAS(sAbbrev, &aEMASEqtInfo)== FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,90; Location, 200; Road name, 100; Km, 90"));

			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
				stEMASEqtInfo = aEMASEqtInfo[j];
				CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
				CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
				CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);

				if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
					sDIR.Format("%d", stEMASEqtInfo.rDIR);

				if (stEMASEqtInfo.fKM_MARK >= 0.0)
					sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);

				//CString sTaggingMode = GetTaggingMode(sEQT_ID);
				m_EquipList.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
			}
		}

		return;
	}
	if (its_id == "EA")
	{
		CIWErrorLog log;
		Log.InsertIPLog("EA","Start");
		log.MessageFormat("EquipControllAllDlg::LoadEquipmentListITS()", "EA - %s", sAbbrev);
		if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, its_id, &aEAEqtInfo)
				== FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,90; Location, 200; Road name, 100; Km, 90"));

			for (int j = 0; j < aEAEqtInfo.GetSize(); j++) {
				CGlobeVar::ST_EAEqtInfoStruct stEAEqtInfo;
				stEAEqtInfo = aEAEqtInfo[j];
				CString eqpt_code = stEAEqtInfo.eqpt_code;
				CString eqpt_desc = stEAEqtInfo.eqpt_desc;
				CString loc_desc = stEAEqtInfo.loc_desc;
				CString road_name = stEAEqtInfo.road_name;

				CString sKM_MARK;
				if (stEAEqtInfo.km_mark >= 0.0)
					sKM_MARK.Format("%3.2f", stEAEqtInfo.km_mark);

				m_EquipList.InsertItem(0, eqpt_code, eqpt_desc, loc_desc, road_name, sKM_MARK);
			}
		}

		return;
	}

	if (its_id == "PGS")
	{
		Log.InsertIPLog("PGS","Start");
		if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, its_id, &aPGSEqtInfo)
				== FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,200; Location,200"));

			for (int j = 0; j < aPGSEqtInfo.GetSize(); j++) {
				CGlobeVar::ST_PGSEqtInfoStruct stPGSEqtInfo;
				stPGSEqtInfo = aPGSEqtInfo[j];
				CString sEqtId = stPGSEqtInfo.sEqtId;
				CString sEqtDesc = stPGSEqtInfo.sEqtDesc;
				CString sLocDesc = stPGSEqtInfo.sLocDesc;
				m_EquipList.InsertItem(0, sEqtId, sEqtDesc, sLocDesc);
			}
		}

		return;
	}

	/*	if (its_id == "WVT")
		{
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,200"));
			m_EquipList.InsertItem(0, "EVMS_01_123456", "The one and only EVMS");
			return;
		}
	*/
	if (its_id == "FCT")       //WangDa modified for WVT version
	{   

		if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "ST", &aEMASEqtInfo)== FALSE) {
			ShowErrorDialog(sItemText);
			m_EquipList.SetHeadings(_T("ID,90; Description,100; Eway Name, 100; Dir,120; Meter, 90"));
		}
		else {
			Log.InsertIPLog("FCT","Start");
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,100; Eway Name, 100; Dir,120; Meter, 90"));

			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
				if(aEMASEqtInfo[j].rZONE_ID == FCT_ZONE){
					stEMASEqtInfo = aEMASEqtInfo[j];
					CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
					CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
					CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);

					if (sAbbrev.Compare("JFN") ==0) {       
						if ( sEQT_ID.Find("JFNG") >= 0)
							continue;
					}

					if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
						sDIR.Format("%d", stEMASEqtInfo.rDIR);

					if (stEMASEqtInfo.fKM_MARK >= 0.0)
						sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);
					Log.InsertLog(sEQT_ID,sEQT_Name,sEQT_Name);
					//CString sTaggingMode = GetTaggingMode(sEQT_ID);
					m_EquipList.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
				}
			}
		}
	}

	if (its_id == "WVT")       //WangDa   Added for WVT Equipment Control
	{   
		if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "ST", &aEMASEqtInfo)== FALSE) {
			ShowErrorDialog(sItemText);
			m_EquipList.SetHeadings(_T("ID,90; Description,100; Eway Name, 100; Dir,120; Meter, 90"));
		}
		else {
			Log.InsertIPLog("WVT","Start");
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,100; Eway Name, 100; Dir,120; Meter, 90"));

			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
				if(aEMASEqtInfo[j].rZONE_ID == WVT_ZONE){
					stEMASEqtInfo = aEMASEqtInfo[j];
					CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
					CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
					CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);

					if (sAbbrev.Compare("JFN") ==0) {       
						if ( sEQT_ID.Find("JFNG") >= 0)
							continue;
					}

					if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
						sDIR.Format("%d", stEMASEqtInfo.rDIR);

					if (stEMASEqtInfo.fKM_MARK >= 0.0)
						sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);

					//CString sTaggingMode = GetTaggingMode(sEQT_ID);
					m_EquipList.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
				}
			}
		}
	}

	if (its_id == "SGT")       //Zhenbiao added for SGT Equipment Control
	{   
		if (pApp->pITSEquipCtrl->Get_EqtListITS(sAbbrev, "ST", &aEMASEqtInfo)== FALSE) {
			ShowErrorDialog(sItemText);
			m_EquipList.SetHeadings(_T("ID,90; Description,100; Eway Name, 100; Dir,120; Meter, 100"));
		}
		else {
			Log.InsertIPLog("SGT","Start");
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Description,100; Eway Name, 100; Dir,120; Meter, 100"));
			
			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
				if(aEMASEqtInfo[j].rZONE_ID == SGT_ZONE){
					stEMASEqtInfo = aEMASEqtInfo[j];
					CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
					CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
					CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
					
					if (sAbbrev.Compare("JFN") ==0) {       
						if ( sEQT_ID.Find("JFNG") >= 0)
							continue;
					}
					
					if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
						sDIR.Format("%d", stEMASEqtInfo.rDIR);
					
					if (stEMASEqtInfo.fKM_MARK >= 0.0)
						sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);
					
					//CString sTaggingMode = GetTaggingMode(sEQT_ID);
					m_EquipList.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
				}
			}
		}
	}
}

void CEquipControlAllDlg::ShowErrorDialog(CString sItemText)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
	Dlg.m_sTitle = "Equipment Control";
	Dlg.DoModal();
}

/*void CEquipControlAllDlg::LoadEquipmentList(CString sAbbrev, CString sItemText)
{
	if (sAbbrev.Compare("MON") == 0)	// if it is a video monitor list
	{
		if (pApp->pITSEquipCtrl->Get_VideoMonitorList(&aVideoMonitorInfo) == FALSE) {
			ShowErrorDialog(sItemText);
		}

		else
		{
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Name,120; Desc, 100;"));
			int i, iSize = aVideoMonitorInfo.GetSize();
			for (i = 0; i < iSize; i++) {
				m_EquipList.InsertItem(i, aVideoMonitorInfo[i].sEQT_ID,
						aVideoMonitorInfo[i].sEQT_NAME,
						aVideoMonitorInfo[i].sLOC_DESC);
			}
		}
		return;
	}

	if (sAbbrev.Compare("JCM") == 0)  // Junction Camera List
	{
		//	m_EquipList.DeleteAllItems();
		if (pApp->pITSEquipCtrl->Get_JEYECameraList(&aJEyeCameraInfo) == FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Name,80; Desc, 50; Controller ID,80;"));
			for (int j = 0; j < aJEyeCameraInfo.GetSize(); j++) {
				m_EquipList.InsertItem(0,
						aJEyeCameraInfo[j].EQT_ID,
						aJEyeCameraInfo[j].EQT_NAME,
						aJEyeCameraInfo[j].LOC_DESC,
						aJEyeCameraInfo[j].ATC_ID);
			}
		}

		return;
	}

	if (sAbbrev.Compare("CCTC") ==0)  // KPE Camera List  //add 2007-09-10 CCTC -> KCM, KPE version by H.B.
	{
		//	m_EquipList.DeleteAllItems();
		if (pApp->pITSEquipCtrl->Get_KPECameraList(&aKPECameraInfo) == FALSE) {
			ShowErrorDialog(sItemText);
		}
		else {
			m_EquipList.DeleteAllColumns();
			m_EquipList.SetGridLines(TRUE);
			m_EquipList.SetHeadings(_T("ID,90; Location, 200; Address,100; "));
			for (int j = 0; j < aKPECameraInfo.GetSize(); j++) {
				m_EquipList.InsertItem(0,
						aKPECameraInfo[j].EQT_ID,
						aKPECameraInfo[j].LOC_DESC,
						aKPECameraInfo[j].ADDRESS);
			}
		}

		return;
	}

	if (pApp->pITSEquipCtrl->Get_EqtList(sAbbrev, &aEMASEqtInfo) == FALSE) {
		ShowErrorDialog(sItemText);
	}
	else {
		m_EquipList.DeleteAllColumns();
		m_EquipList.SetGridLines(TRUE);
		m_EquipList.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Km, 58"));
		for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
			stEMASEqtInfo = aEMASEqtInfo[j];
			CString sEQT_ID = stEMASEqtInfo.sEQT_ID;
			CString sEQT_Name = stEMASEqtInfo.sEQT_Name;
			CString sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);
			CString sDIR , sKM_MARK;
			if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
				sDIR.Format("%d", stEMASEqtInfo.rDIR);

			if (stEMASEqtInfo.fKM_MARK >= 0.0)
				sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);

			//CString sTaggingMode = GetTaggingMode(sEQT_ID);
			m_EquipList.InsertItem(0, sEQT_ID, sEQT_Name, sEwayName,
					pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
		}
	}
}*/

CString CEquipControlAllDlg::GetAbbrevName(CString sItemText, CString its_id)
{
	CString tempStr;
	tempStr = _T("");

	for (int i =0; i<m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
	{
		if  (m_EquipCtrlSubDlg.stEquipmentCtl[i].sName.Compare(sItemText) == 0 &&
			m_EquipCtrlSubDlg.stEquipmentCtl[i].sITSID.Compare(its_id) == 0)
		{
			tempStr = m_EquipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName ;
			break;
		}
	}

	return tempStr;
}

void CEquipControlAllDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	try
	{
		CControllableDialog::OnSysCommand(nID, lParam);
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnSysCommand", "Error occurred");
	}
}

BOOL CEquipControlAllDlg::OnHelpInfo(HELPINFO* pHelpInfo)
{
	try
	{
		if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
			HWND hwnd =
				HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/Equipment control.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
		}

		return(TRUE);
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnHelpInfo", "Error occurred");
		return FALSE;
	}
}

void CEquipControlAllDlg::OnKeyUp(UINT nChar, UINT nRepCnt, UINT nFlags)
{
	try
	{
		PostMessage(WM_KEYUP, NULL, NULL);
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnKeyUp", "Error occurred");
	}
}

LRESULT CEquipControlAllDlg::WindowProc(UINT message, WPARAM wParam, LPARAM lParam)
{
	int a;
	switch (message)
	{
	case WM_KEYUP:
		a = 1;
		break;
	default:
		break;
	}
	return CDialog::WindowProc(message, wParam, lParam);
}

void CEquipControlAllDlg::OnKeydownList(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		LV_KEYDOWN* pLVKeyDow = (LV_KEYDOWN*)pNMHDR;
		if (pLVKeyDow->wVKey == VK_UP || pLVKeyDow->wVKey == VK_DOWN) {
			bKeyMove = TRUE;
		}

		*pResult = 0;
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnKeydownList", "Error occurred");
	}
}

void CEquipControlAllDlg::OnButtonToggleDuration() 
{
	try
	{
		UpdateData();
		if(IsValidToggleDuration(m_iToggleDuration))
		{
			// CString toggleDurationText;
			// m_cToggleDuration.GetWindowText(toggleDurationText);
			CString userId = pFrame->m_Globe.sCurrentUserID;
			Log.TraceFormat("CEquipControlAllDlg::OnButtonToggleDuration", "UserId - [%s], Equipment type - [%s], Toggle duration - [%d]", userId, currentNode, m_iToggleDuration);
			if (!pApp->pITSEquipCtrl->Set_EmasToggleDuration(userId, currentNode, m_iToggleDuration))
			{
				AfxMessageBox("Toggle duration update not successful");
				Log.Trace("CEquipControlAllDlg::OnButtonToggleDuration", "Update toggle duration failed.");
			}
		}
		else
		{
			AfxMessageBox("Toggle duration must be between 2 and 60 seconds");
			m_cToggleDuration.SetFocus();
		}
	}
	catch (...)
	{
		Log.InsertExceptionError("CEquipControlAllDlg::OnButtonToggleDuration", "Error occurred");
	}
}

BOOL CEquipControlAllDlg::IsShowToggleDurationAuthorized()
{
	CFunctionControl funcCtrl;
	return funcCtrl.IsFunctionValid("UPDATE_TOGGLE_DURATION");
}

bool CEquipControlAllDlg::IsValidToggleDuration(short duration)
{
	if(duration >= 2 && duration <= 60)
	{
		return true;
	}

	return false;
}

void CEquipControlAllDlg::HideToggleDuration()
{
	m_LabelToggleDuration.ShowWindow(FALSE);
	m_cToggleDuration.ShowWindow(FALSE);
	m_buttonToggleDuration.ShowWindow(FALSE);
	m_iToggleDuration = 0;
}

void CEquipControlAllDlg::ShowToggleDuration(CString item, short duration, BOOL enable)
{
	if (enable)
	{
		m_LabelToggleDuration.ShowWindow(TRUE);
		m_cToggleDuration.ShowWindow(TRUE);
		m_buttonToggleDuration.ShowWindow(TRUE);

		m_LabelToggleDuration.EnableWindow(TRUE);
		m_cToggleDuration.EnableWindow(TRUE);
		m_buttonToggleDuration.EnableWindow(TRUE);

		m_iToggleDuration = duration;
	}
	else
	{
		m_LabelToggleDuration.ShowWindow(TRUE);
		m_cToggleDuration.ShowWindow(TRUE);
		m_buttonToggleDuration.ShowWindow(FALSE);
		m_cToggleDuration.EnableWindow(FALSE);

		m_iToggleDuration = duration;
	}
}
