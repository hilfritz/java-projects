// CameraListDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "CameraListDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCameraListDlg dialog


CCameraListDlg::CCameraListDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CCameraListDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCameraListDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CCameraListDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCameraListDlg)
	DDX_Control(pDX, IDC_CAMERA_LIST, m_CameraList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCameraListDlg, CDialog)
	//{{AFX_MSG_MAP(CCameraListDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCameraListDlg message handlers


void CCameraListDlg::InitListCtrl(CListCtrl& list)
{
	// set column width according to window rect
	CRect rect;
	list.GetWindowRect(&rect);

	int w = rect.Width() - 2;
	int colwidths[3] = { 20,24,20};	// sixty-fourths

	TCHAR *	lpszHeaders[] = { _T("ID"),
							  _T("Type"),
							  _T("Zone"),
							  NULL };
	int i;
	int total_cx = 0;
	LV_COLUMN lvcolumn;
	memset(&lvcolumn, 0, sizeof(lvcolumn));

	// add columns
	for (i = 0; ; i++)
	{
		if (lpszHeaders[i] == NULL)
			break;

		lvcolumn.mask = LVCF_FMT | LVCF_SUBITEM | LVCF_TEXT | LVCF_WIDTH;
		lvcolumn.fmt = (i == 1 || i == 5) ? LVCFMT_LEFT : LVCFMT_CENTER;
		lvcolumn.pszText = lpszHeaders[i];
		lvcolumn.iSubItem = i;
		lvcolumn.cx = (lpszHeaders[i+1] == NULL) ? w - total_cx - 2 : (w * colwidths[i]) / 64;
		total_cx += lvcolumn.cx;
		list.InsertColumn(i, &lvcolumn);
	}

}

BOOL CCameraListDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	InitListCtrl(m_CameraList);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}
