// CVMSDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "CVMSDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCVMSDefaultDlg dialog

CCVMSDefaultDlg::CCVMSDefaultDlg(CWnd* pParent /*=NULL*/)
	: CEAVMSDefaultDlg(CCVMSDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCVMSDefaultDlg)
	//}}AFX_DATA_INIT
}

void CCVMSDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CEAVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CCVMSDefaultDlg, CEAVMSDefaultDlg)
	//{{AFX_MSG_MAP(CCVMSDefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CCVMSDefaultDlg::OnInitDialog() 
{
	CEAVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CCVMSDefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultCVMS(); 
}

void CCVMSDefaultDlg::InitTemplateList(CComboBox& combo, bool showBlank)
{
	combo.ResetContent();
	CStringArray alist;
	vms::getTemplateList("CVMS", alist);
	for (int i = 0; i < alist.GetSize(); ++i)
	{
		if ((!showBlank) && (StringUtil::IsMatch("blank", alist.GetAt(i))))
				continue;
		combo.AddString(alist.GetAt(i));
	}
}

void CCVMSDefaultDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CCVMSDefaultDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

CString CCVMSDefaultDlg::GetBlankTemplateName()
{
	return vms::getBlankTemplateName("CVMS");
}
