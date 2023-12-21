// UMHSelJeye.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHSelJeye.h"
#include "ITSEquipCtrl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUMHSelJeye dialog

CUMHSelJeye::CUMHSelJeye(CWnd* pParent /*=NULL*/)
	: CDialog(CUMHSelJeye::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSelJeye)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
   	pApp = (CIWApp*) AfxGetApp();
}

void CUMHSelJeye::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSelJeye)
	DDX_Control(pDX, IDC_TREE, m_SelectTree);
	DDX_Control(pDX, IDC_LIST, m_List);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CUMHSelJeye, CDialog)
	//{{AFX_MSG_MAP(CUMHSelJeye)
	ON_NOTIFY(TVN_SELCHANGED, IDC_TREE, OnSelchangedTree)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSelJeye message handlers

void CUMHSelJeye::OnCancel()
{
	CDialog::OnCancel();
}

void CUMHSelJeye::OnOK()
{
	// Save the equipment ID
	int nSel = m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel <0)
		return;
	sEquipment_ID = m_List.GetItemText(nSel, 0);
    sEquipment_Type = m_List.GetItemText(nSel, 3);

	CDialog::OnOK();
}

BOOL CUMHSelJeye::OnInitDialog()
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

void CUMHSelJeye::InitListHeader()
{
	CReportCtrl *pList=&m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("ID,120;Equipment,150; Location,200;Type,50"));
	pList->HideHeaderColumn("Type",TRUE);
}

void CUMHSelJeye::InitEqtArray()
{
	HTREEITEM	sJeye;

//	HTREEITEM   hTemp;
    CString     sTemp,sRoot;

   	if (pApp->pITSEquipCtrl->Get_JEyeEquipmentList(pApp->sUserID,&aJEYEEqtInfo) == FALSE) {
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: JEYE > load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}
		else {
			if (aJEYEEqtInfo.GetSize() <= 0) return;

			sRoot = aJEYEEqtInfo[0].sEQT_Type;
            sTemp = sRoot;
			InitTreeRootItem(TVI_ROOT,&sJeye,_T(sRoot),0);
            InitTreeSubItem(sJeye,_T(sTemp) , 1);

			for (int j = 0; j < aJEYEEqtInfo.GetSize(); j++) {
                    sTemp = aJEYEEqtInfo[j].sEQT_Type;
					if (sRoot.CompareNoCase(sTemp) != 0) {
		         	        sRoot=sTemp;
						    InitTreeRootItem(TVI_ROOT,&sJeye,_T(sTemp),0);
							InitTreeSubItem(sJeye,_T(sTemp) , 1);
					}
			}
		}
}

BOOL CUMHSelJeye::InitTreeRootItem(HTREEITEM hParent, HTREEITEM *hItem, CString sTitle, LPARAM lParam)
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

BOOL CUMHSelJeye::InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam)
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

void CUMHSelJeye::OnSelchangedTree(NMHDR* pNMHDR, LRESULT* pResult)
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

	//	tempStr = GetAbbrevName(sItemText);

		aJEYEEqtInfo.RemoveAll(); //clear buffer

		m_List.SetRedraw(FALSE);
		m_List.DeleteAllItems();

		LoadEquipmentList(sItemText);

		m_List.SetRedraw(TRUE);
		m_List.Sort(0, TRUE);
	}

	*pResult = 0;
}

void  CUMHSelJeye::LoadEquipmentList( CString sItemText)
{
		if (pApp->pITSEquipCtrl->Get_JEyeEquipmentList(pApp->sUserID,&aJEYEEqtInfo) == FALSE) {
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
		}
		else {
			m_List.DeleteAllColumns();
			m_List.SetGridLines(TRUE);
			m_List.SetHeadings(_T("ID,120; Equipment,150; Location,200;Type,50"));

			for (int j = 0; j < aJEYEEqtInfo.GetSize(); j++) {
				if (sItemText.Compare(aJEYEEqtInfo[j].sEQT_Type) ==0){
					m_List.InsertItem(0,
					aJEYEEqtInfo[j].sEQT_Code,
					aJEYEEqtInfo[j].sEQT_Desc,
					aJEYEEqtInfo[j].sLOC_Desc,
					aJEYEEqtInfo[j].sEQT_Type);
				}
			}
		}

       	m_List.HideHeaderColumn("Type",TRUE);

		return;
}
