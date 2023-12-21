// VMSSaveSelection.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "VMSSaveSelection.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CVMSSaveSelection dialog


CVMSSaveSelection::CVMSSaveSelection(CWnd* pParent /*=NULL*/)
	: CDialog(CVMSSaveSelection::IDD, pParent), bSelection(false), m_bLSelected(false)
{
	//{{AFX_DATA_INIT(CVMSSaveSelection)
	//}}AFX_DATA_INIT
}


void CVMSSaveSelection::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVMSSaveSelection)
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CVMSSaveSelection, CDialog)
	//{{AFX_MSG_MAP(CVMSSaveSelection)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CVMSSaveSelection message handlers

void CVMSSaveSelection::OnOK() 
{
	m_bLSelected = true;

	CDialog::OnOK();
}
