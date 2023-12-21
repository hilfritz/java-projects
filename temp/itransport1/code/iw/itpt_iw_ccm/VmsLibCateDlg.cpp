// VmsLibCateDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "VmsLibCateDlg.h"

#include "VmsLibDlg.h"	//*YL*
#include "CateEdit.h"	//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CVmsLibCateDlg dialog

CVmsLibCateDlg::CVmsLibCateDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CVmsLibCateDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVmsLibCateDlg)
	//}}AFX_DATA_INIT
}

void CVmsLibCateDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVmsLibCateDlg)
	DDX_Control(pDX, ID_CATE_MODIFY, m_CateModify);
	DDX_Control(pDX, IDC_CATE_LABEL, m_CateLabel);
	DDX_Control(pDX, ID_CATE_REMOVE, m_CateRemove);
	DDX_Control(pDX, ID_CATE_ADDNEW, m_CateAddNew);
	DDX_Control(pDX, IDC_CATE_TYPE, m_CateType);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CVmsLibCateDlg, CDialog)
	//{{AFX_MSG_MAP(CVmsLibCateDlg)
	ON_CBN_SELCHANGE(IDC_CATE_TYPE, OnSelchangeCateType)
	ON_BN_CLICKED(ID_CATE_ADDNEW, OnCateAddnew)
	ON_BN_CLICKED(ID_CATE_REMOVE, OnCateRemove)
	ON_BN_CLICKED(ID_CATE_CANCEL, OnCateCancel)
	ON_BN_CLICKED(ID_CATE_MODIFY, OnCateModify)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CVmsLibCateDlg message handlers

BOOL CVmsLibCateDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	aCateList.Copy(pParentWnd->aTabelCATG_CODE_LAB);

	sCateName = "";

	RefreshDropList(TRUE);

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		m_CateAddNew.EnableWindow(TRUE);
		m_CateModify.EnableWindow(TRUE);
		m_CateRemove.EnableWindow(TRUE);
		break;
	case FALLBACK_MODE:
		m_CateAddNew.EnableWindow(FALSE);
		m_CateModify.EnableWindow(FALSE);
		m_CateRemove.EnableWindow(FALSE);
		break;
	}
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CVmsLibCateDlg::OnSelchangeCateType()
{
	iSelIdx = m_CateType.GetCurSel();
	CString str;
	str.Format("%d", aCateList[iSelIdx].lCATEGORY_LABEL);
	m_CateLabel.SetWindowText(str);
	sCateName = aCateList[iSelIdx].sCATEGORY_NAME;
}

void CVmsLibCateDlg::OnCateAddnew()
{
	CString str = "";
	CCateEdit m_CateEdit;
	m_CateEdit.sTitle= "Input New Category :";
	m_CateEdit.pCateName = &str;

	if (m_CateEdit.DoModal() == IDOK) {
		str.TrimLeft();
		str.TrimRight();
		if (str.GetLength() > 0) {
			//check name duplicate
 			int i, iSize = aCateList.GetSize();
			for (i = 0; i < iSize; i++) {
				if (str == aCateList[i].sCATEGORY_NAME) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Category Editor";
					ErrorDlg.m_sMsg = "Category name exists already ! ";
					ErrorDlg.DoModal();
					return;
				}
			}

			if (pFrame->m_OIVmsLibConfig.Add_VMSCategory(pFrame->m_Globe.sCurrentUserID, str, &aCateList[iSelIdx].lCATEGORY_LABEL) == TRUE) {
				EndDialog(1000);
			}
			else {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Category Editor";
				ErrorDlg.m_sMsg = "Category add failed ! ";
				ErrorDlg.DoModal();
				EndDialog(IDCANCEL);
			}
		}
		else {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Category Editor";
			ErrorDlg.m_sMsg = "Input new category name please. ";
			ErrorDlg.DoModal();
			m_CateEdit.SetFocus();
		}
	}
}

void CVmsLibCateDlg::OnCateModify()
{
	CString str = sCateName;
	CCateEdit m_CateEdit;
	m_CateEdit.sTitle = "Modify Existing Category :";
	m_CateEdit.pCateName = &str;

	if (m_CateEdit.DoModal() == IDOK) {
		str.TrimLeft();
		str.TrimRight();
		if (str.GetLength() > 0) {
			//check name duplicate
 			int i, iSize = aCateList.GetSize();
			for (i = 0; i < iSize; i++) {
				if (str == aCateList[i].sCATEGORY_NAME) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Category Editor";
					ErrorDlg.m_sMsg = "Category name exists already ! ";
					ErrorDlg.DoModal();
					return;
				}
			}

			//modify
			if (pFrame->m_OIVmsLibConfig.Rename_VMSCategory(pFrame->m_Globe.sCurrentUserID, aCateList[iSelIdx].lCATEGORY_LABEL, str) == TRUE) {
				EndDialog(2000);
			}
			else {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Category Editor";
				ErrorDlg.m_sMsg = "Category modification failed ! ";
				ErrorDlg.DoModal();
				EndDialog(IDCANCEL);
			}
		}
		else {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Category Editor";
			ErrorDlg.m_sMsg = "Input new category name please. ";
			ErrorDlg.DoModal();
			m_CateEdit.SetFocus();
		}
	}
}

void CVmsLibCateDlg::OnCateRemove()
{
	if(aCateList.GetSize() > 0) {
		CString str;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Category Editor";
		ErrorDlg.m_sMsg = "This action will erase all of the messages under category <"
						+ aCateList[iSelIdx].sCATEGORY_NAME
						+ "> in VMS library! Continue? ";
		ErrorDlg.nType = 2;
		int iAnswer = ErrorDlg.DoModal();

		if (iAnswer == IDYES) {
			if (pFrame->m_OIVmsLibConfig.Delete_VMSCategory(pFrame->m_Globe.sCurrentUserID, aCateList[iSelIdx].lCATEGORY_LABEL) == TRUE) {
				EndDialog(3000 + aCateList[iSelIdx].lCATEGORY_LABEL);
			}
			else {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Category Editor";
				ErrorDlg.m_sMsg = "Category remove failed ! ";
				ErrorDlg.DoModal();
				EndDialog(IDCANCEL);
			}
		}
	}
}

void CVmsLibCateDlg::RefreshDropList(BOOL bInit)
{
	// init dropdown list
	int index = -1, iSize = aCateList.GetSize();

	m_CateType.ResetContent();
	for (int i = 0; i < iSize; i++) {
		m_CateType.AddString(aCateList[i].sCATEGORY_NAME);
		if (aCateList[i].lCATEGORY_LABEL == iCateID)
		{
			index = i;
		}
	}

	if (iSize > 0) {
		if ((bInit == TRUE) && (index >= 0)) {
			iSelIdx = index;
		}
		else {
			iSelIdx = 0;
		}

		m_CateType.SetCurSel(iSelIdx);
		OnSelchangeCateType();
	}
	else {
		iSelIdx = -1;
		m_CateLabel.SetWindowText("");
	}
}

void CVmsLibCateDlg::OnCateCancel()
{
	CDialog::OnCancel();
}

void CVmsLibCateDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

