// UMHSelEA.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHSelEA.h"
#include "ITSEquipCtrl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUMHSelEA dialog


CUMHSelEA::CUMHSelEA(CWnd* pParent /*=NULL*/)
	: CDialog(CUMHSelEA::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelEA)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	pApp = (CIWApp*) AfxGetApp();
}


void CUMHSelEA::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelEA)
	DDX_Control(pDX, IDC_LIST, m_List);
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUMHSelEA, CDialog)
	//{{AFX_MSG_MAP(CUMHSelEA)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSelEA message handlers
BOOL CUMHSelEA::OnInitDialog()
{
	CDialog::OnInitDialog();

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL, (FRAME_DEFAULT_X-rc.right+rc.left)/2, (FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left, rc.bottom-rc.top, SWP_SHOWWINDOW);

	InitListHeader();
	InitEqtArray();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CUMHSelEA::OnCancel()
{
	CDialog::OnCancel();
}

void CUMHSelEA::OnOK()
{
	// Save the equipment ID
	int nSel = m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel <0)
		return;
	sEquipment_ID = m_List.GetItemText(nSel, 0);
    sEquipment_Type = m_List.GetItemText(nSel, 3);
    sFailure_Class =  m_List.GetItemText(nSel, 4);
	CDialog::OnOK();
}

void CUMHSelEA::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,120;Equipment,150; Location,200;Type,50;Falure Class,100"));
	pList->HideHeaderColumn("Type",TRUE);
}

void CUMHSelEA::InitEqtArray()
{
	HTREEITEM	sEA ;

	HTREEITEM   hTemp;
	CString     sTemp, sRoot;

	HTREEITEM ea, pgs;
	InitTreeRootItem(TVI_ROOT, &ea, "EA", 0);
	InitTreeRootItem(TVI_ROOT, &pgs, "PGS", 0);

	int nSize  = tech_alarm.aAllEquipType.GetSize();
	for (int i = 0; i < nSize; ++i) {
		if (tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("EA") != 0)
			continue;

		if (tech_alarm.aAllEquipType.ElementAt(i).sSubSrc.CompareNoCase("EA") == 0) {
			InitTreeSubItem(ea, tech_alarm.aAllEquipType[i].sName, 1);
		}
		else if (tech_alarm.aAllEquipType.ElementAt(i).sSubSrc.CompareNoCase("PGS") == 0) {
			InitTreeSubItem(pgs, tech_alarm.aAllEquipType[i].sName, 1);
		}
	}
}

BOOL CUMHSelEA::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam)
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

BOOL CUMHSelEA::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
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

void CUMHSelEA::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_TREEVIEW* pNMTreeView = (NM_TREEVIEW*)pNMHDR;

	CString sItemText = _T("");
	CString sSubSrc = "";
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

		aEAEqtInfo.RemoveAll(); //clear buffer

		m_List.SetRedraw(FALSE);
		m_List.DeleteAllItems();

		int nSize  = tech_alarm.aAllEquipType.GetSize();
		for (int i = 0; i < nSize; ++i) {
			if ((tech_alarm.aAllEquipType[i].sName.CompareNoCase(sItemText) == 0)
				&&((tech_alarm.aAllEquipType.ElementAt(i).sSubSrc.CompareNoCase("EA") == 0)||(tech_alarm.aAllEquipType.ElementAt(i).sSubSrc.CompareNoCase("PGS") == 0))) //Zhenbiao fix bug 23/09/2014
			{
				sItemText = tech_alarm.aAllEquipType[i].sAbbrev;
				sSubSrc = tech_alarm.aAllEquipType[i].sSubSrc;
				break;
			}
		}
		LoadEquipmentList(sSubSrc, sItemText);

		m_List.SetRedraw(TRUE);
		m_List.Sort(0, TRUE);
	}

	*pResult = 0;
}

void  CUMHSelEA::LoadEquipmentList(CString sSubSrc, CString sItemText)
{
	int nSize  = tech_alarm.aAllEquipType.GetSize();

	CString equipType = "";
	for (int i = 0; i <nSize; i++) {
		if ((tech_alarm.aAllEquipType[i].sName == sItemText) &&
		   (tech_alarm.aAllEquipType[i].sSubSrc == sSubSrc))
		{
			equipType = tech_alarm.aAllEquipType[i].sAbbrev;
			break;
		}
	}

	BOOL res = FALSE;
	if (sSubSrc == "EA")
		res = pApp->pITSEquipCtrl->Get_EqtListEA(sItemText, &aEAEqtInfo);
	if (sSubSrc == "PGS")
		res = pApp->pITSEquipCtrl->Get_EqtListPGS(sItemText, &aPGSEqtInfo);

	if (!res) {
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
		Dlg.m_sTitle = "Equipment Control";
		Dlg.DoModal();
	}
	else {
		m_List.DeleteAllColumns();
		m_List.SetGridLines(TRUE);
		m_List.SetHeadings(_T("ID,120; Equipment,150; Location,200;Type,50;Falure Class, 100"));

		if (sSubSrc == "EA")
			for (int j = 0; j < aEAEqtInfo.GetSize(); j++) {
				m_List.InsertItem(0,
						aEAEqtInfo[j].eqpt_code,
						aEAEqtInfo[j].eqpt_desc,
						aEAEqtInfo[j].loc_desc,
						aEAEqtInfo[j].eqpt_typ,
						aEAEqtInfo[j].failure_class);
			}

		if (sSubSrc == "PGS")
			for (int j = 0; j < aPGSEqtInfo.GetSize(); j++) {
				m_List.InsertItem(0,
						aPGSEqtInfo[j].sEqtId,
						aPGSEqtInfo[j].sEqtDesc,
						aPGSEqtInfo[j].sLocDesc,
						aPGSEqtInfo[j].sEqtType,
						aPGSEqtInfo[j].sFailureClass);
			}
	}

	m_List.HideHeaderColumn("Type",TRUE);

	return;
}

