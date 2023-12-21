// RecommendedAction.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "RecommendedAction.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CRecommendedAction dialog


CRecommendedAction::CRecommendedAction(CWnd* pParent /*=NULL*/)
	: CDialog(CRecommendedAction::IDD, pParent)
{
	//{{AFX_DATA_INIT(CRecommendedAction)
	//}}AFX_DATA_INIT
}


void CRecommendedAction::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CRecommendedAction)
	DDX_Control(pDX, IDC_ACTION_EDIT, m_ActionEdit);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CRecommendedAction, CDialog)
	//{{AFX_MSG_MAP(CRecommendedAction)

	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CRecommendedAction message handlers

BOOL CRecommendedAction::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CString str = *pAction;
	if (str.GetLength() > 0) m_ActionEdit.SetWindowText(str);
    m_ActionEdit.SetLimitText(1000); 

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CRecommendedAction::OnOK() 
{
	// TODO: Add extra validation here
	CString str;
	m_ActionEdit.GetWindowText(str);
	*pAction = str;
    m_IPCmdString.Cmd_String = str;
	CDialog::OnOK();
}

