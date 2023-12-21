// ReportUnSort.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "ReportUnSort.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CReportUnSort

CReportUnSort::CReportUnSort()
{
}

CReportUnSort::~CReportUnSort()
{
}


BEGIN_MESSAGE_MAP(CReportUnSort, CReportCtrl)
	//{{AFX_MSG_MAP(CReportUnSort)
	// NOTE - the ClassWizard will add and remove mapping macros here.
	ON_NOTIFY_REFLECT(LVN_COLUMNCLICK, OnColumnClick)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CReportUnSort message handlers

void CReportUnSort::OnColumnClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	const int iColumn = pNMListView->iSubItem;

	*pResult = 0;
}
