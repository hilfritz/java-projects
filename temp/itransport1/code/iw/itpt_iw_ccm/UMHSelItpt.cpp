// UMHSelItpt.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHSelItpt.h"
#include "ITSEquipCtrl.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CUMHSelItpt dialog


CUMHSelItpt::CUMHSelItpt(CWnd* pParent /*=NULL*/)
	: CDialog(CUMHSelItpt::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelItpt)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	pApp = (CIWApp*) AfxGetApp();
	if (pApp == NULL) 
		Log.Error("CUMHSelItpt::CUMHSelItpt()", "CIWApp pointer is null");
}

void CUMHSelItpt::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,120;Equipment,150; Location,200;Type,50;Falure Class,100"));
	pList->HideHeaderColumn("Type",TRUE);
}

void CUMHSelItpt::InitEqtArray()
{
	HTREEITEM   hTemp;
	CString     sTemp, sRoot;

	HTREEITEM itpt;
	InitTreeRootItem(TVI_ROOT, &itpt, "ITPT", 0);

	int nSize  = tech_alarm.aAllEquipType.GetSize();
	for (int i = 0; i < nSize; ++i) {
		if (tech_alarm.aAllEquipType.ElementAt(i).sSrc.CompareNoCase("ITPT") != 0)
			continue;

		InitTreeSubItem(itpt, tech_alarm.aAllEquipType[i].sName, 1);
	}
}

BOOL CUMHSelItpt::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam)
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

BOOL CUMHSelItpt::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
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

void CUMHSelItpt::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelItpt)
	DDX_Control(pDX, IDC_LIST, m_List);
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUMHSelItpt, CDialog)
	//{{AFX_MSG_MAP(CUMHSelItpt)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CUMHSelItpt::OnInitDialog()
{
	CDialog::OnInitDialog();
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL, (FRAME_DEFAULT_X-rc.right+rc.left)/2, (FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left, rc.bottom-rc.top, SWP_SHOWWINDOW);

	InitListHeader();
	InitEqtArray();
	return TRUE;
}

void CUMHSelItpt::OnOK()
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

void CUMHSelItpt::OnCancel()
{
	CDialog::OnCancel();
}

void CUMHSelItpt::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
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

		aItptEqtInfo.RemoveAll(); //clear buffer

		m_List.SetRedraw(FALSE);
		m_List.DeleteAllItems();

		int nSize  = tech_alarm.aAllEquipType.GetSize();
		for (int i = 0; i < nSize; ++i) {
			if (tech_alarm.aAllEquipType[i].sName.CompareNoCase(sItemText) == 0)
			{
				sItemText = tech_alarm.aAllEquipType[i].sAbbrev;
				sSubSrc = tech_alarm.aAllEquipType[i].sSubSrc;
				break;
			}
		}
		LoadEquipmentList(sItemText);

		m_List.SetRedraw(TRUE);
		m_List.Sort(0, TRUE);
	}

	*pResult = 0;
}

void  CUMHSelItpt::LoadEquipmentList(CString sItemText)
{
	int nSize  = tech_alarm.aAllEquipType.GetSize();

	CString equipType = "";
	for (int i = 0; i <nSize; i++) {
		if (tech_alarm.aAllEquipType[i].sName == sItemText)
		{
			equipType = tech_alarm.aAllEquipType[i].sAbbrev;
			break;
		}
	}

	BOOL res = pApp->pITSEquipCtrl->Get_EqtListItpt(sItemText, &aItptEqtInfo);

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

			for (int j = 0; j < aItptEqtInfo.GetSize(); j++) {
				m_List.InsertItem(0,
						aItptEqtInfo[j].eqpt_code,
						aItptEqtInfo[j].eqpt_desc,
						aItptEqtInfo[j].loc_desc,
						aItptEqtInfo[j].eqpt_type,
						aItptEqtInfo[j].failure_class);
			}
	}

	m_List.HideHeaderColumn("Type",TRUE);

	return;
}
/////////////////////////////////////////////////////////////////////////////
// CUMHSelItpt message handlers
