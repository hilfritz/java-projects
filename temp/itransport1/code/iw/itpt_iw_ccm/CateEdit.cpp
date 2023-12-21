// CateEdit.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "CateEdit.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCateEdit dialog


CCateEdit::CCateEdit(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CCateEdit::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCateEdit)
	//}}AFX_DATA_INIT
}


void CCateEdit::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCateEdit)
	DDX_Control(pDX, IDC_STATIC_TITLE, m_Title);
	DDX_Control(pDX, IDC_CATE_EDIT, m_CateEdit);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCateEdit, CDialog)
	//{{AFX_MSG_MAP(CCateEdit)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCateEdit message handlers


BOOL CCateEdit::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	m_Title.SetWindowText(sTitle);

	CString str = *pCateName;
	if (str.GetLength() > 0) m_CateEdit.SetWindowText(str);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CCateEdit::OnOK() 
{
	CString str;
	m_CateEdit.GetWindowText(str);
	*pCateName = str;

	CDialog::OnOK();
}


void CCateEdit::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CControllableDialog::OnSysCommand(nID, lParam);
}


void CCateEdit::OnCancel() 
{
	CDialog::OnCancel();
}
