// RVMSDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "RVMSDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CRVMSDefaultDlg dialog

CRVMSDefaultDlg::CRVMSDefaultDlg(CWnd* pParent /*=NULL*/)
	: CEAVMSDefaultDlg(CRVMSDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CRVMSDefaultDlg)
	//}}AFX_DATA_INIT
}

void CRVMSDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CEAVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CRVMSDefaultDlg, CEAVMSDefaultDlg)
	//{{AFX_MSG_MAP(CRVMSDefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CRVMSDefaultDlg::OnInitDialog() 
{
	CEAVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CRVMSDefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultRVMS(); 
}

void CRVMSDefaultDlg::InitTemplateList(CComboBox& combo, bool showBlank)
{
	combo.ResetContent();
	CStringArray alist;
	vms::getTemplateList("RVMS", alist);
	for (int i = 0; i < alist.GetSize(); ++i)
	{
		if ((!showBlank) && (StringUtil::IsMatch("blank", alist.GetAt(i))))
				continue;
		combo.AddString(alist.GetAt(i));
	}
}

CString CRVMSDefaultDlg::GetBlankTemplateName()
{
	return vms::getBlankTemplateName("RVMS");
}
