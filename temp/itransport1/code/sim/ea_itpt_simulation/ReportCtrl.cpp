#include "stdafx.h"
#include "ReportCtrl.h"
#include <afxtempl.h>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

///////////////////////////////////////////////////////////////////////////////
// ReportCtrl.cpp
//
// Written by Bin Liu (abinn32@163.com)
//
// Special notes: The sorting methods was inspired by Mark Jackson in his "Sort List
//                Control" article on http://www.codeproject.com 
//
// This file is the implementation of class "CReportCtrl", which is derived from MFC class
// "CListCtrl" and specialized in the "Report" style list control manipulation.
//
// A bunch of methods are implemented or overloaded in this class in order to provide
// fast, efficient and convenient access and operations. For example, it is no more
// necessary to convert all other data types into character strings before
// using "SetItemText", you can pass in whatever into "SetItemText" because
// this class overloaded "SetItemText" for all common data types.
//
// Moreover, using heap pointers as list item data has become more safer since
// the user defined CALLBACK function "BOOL (*) (DWORD)" will be called every time
// _before_ a list item is actually being deleted, therefore you can perform the
// cleanup period to the deletion of each item.
//
// This code may be used in compiled form in any way you desire. This file may be
// redistributed unmodified by any means PROVIDING it is not sold for profit without
// the authors written consent, and providing that this notice and the authors name 
// is included. If the source code in  this file is used in any commercial application 
// then acknowledgement must be made to the author of this file .
//
// This file is provided "as is" with no expressed or implied warranty.
//
// Special notes: The sorting methods was inspired by Mark Jackson in his "Sort List
//                Control" article on http://www.codeproject.com 
///////////////////////////////////////////////////////////////////////////////

///////////////////////////////////////////////////////////////////////////
// The item data class, stores item data and item text array for sorting
///////////////////////////////////////////////////////////////////////////
class ItemData
{
public:
	ItemData() : dwData(0) {} 
	CStringArray arrStr; // item texts
	DWORD dwData; // the actual item data
	COLORREF dwColor;
	BOOL bEnable;
};


////////////////////////////////////////////////////////////////////////////
// CReportHeaderCtrl implementation
////////////////////////////////////////////////////////////////////////////
CReportCtrl::CReportHeaderCtrl::CReportHeaderCtrl()
{
	m_iSortColumn = -1;
	m_bSortAscending = TRUE;

	pHeaderInfo= new HeaderInfo;

}

CReportCtrl::CReportHeaderCtrl::~CReportHeaderCtrl()
{
	delete pHeaderInfo;
	pHeaderInfo = NULL;
}

int CReportCtrl::CReportHeaderCtrl::GetSortedColumn() const
{
	return m_iSortColumn;
}

BOOL CReportCtrl::CReportHeaderCtrl::IsSortAscending() const
{
	return m_bSortAscending;
}

void CReportCtrl::CReportHeaderCtrl::SetSortAscending(BOOL bAscending)
{
	m_bSortAscending = bAscending;
}

void CReportCtrl::CReportHeaderCtrl::SetSortedColumn(int nCol)
{
	m_iSortColumn = nCol;
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code
////////////////////////////////////////////////////////////////////////////////
void CReportCtrl::CReportHeaderCtrl::UpdateSortArrow()
{
	// change the item to owner drawn.
	HD_ITEM hditem;

	hditem.mask = HDI_FORMAT;
	VERIFY(GetItem(m_iSortColumn, &hditem));
	hditem.fmt |= HDF_OWNERDRAW;
	VERIFY(SetItem(m_iSortColumn, &hditem));

	// invalidate the header control so it gets redrawn
	Invalidate();
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code
////////////////////////////////////////////////////////////////////////////////
void CReportCtrl::CReportHeaderCtrl::DrawItem(LPDRAWITEMSTRUCT lpDrawItemStruct)
{
	// attath to the device context.
	CDC dc;
	VERIFY(dc.Attach(lpDrawItemStruct->hDC));

	// save the device context.
	const int iSavedDC = dc.SaveDC();

	// get the column rect.
	CRect rc(lpDrawItemStruct->rcItem);

	// set the clipping region to limit drawing within the column.
	CRgn rgn;
	VERIFY(rgn.CreateRectRgnIndirect(&rc));
	(void)dc.SelectObject(&rgn);
	VERIFY(rgn.DeleteObject());

	// draw the background,
	CBrush brush(GetSysColor(COLOR_3DFACE));
	dc.FillRect(rc, &brush);

	// get the column text and format.
	TCHAR szText[ 256 ];
	HD_ITEM hditem;

	hditem.mask = HDI_TEXT | HDI_FORMAT;
	hditem.pszText = szText;
	hditem.cchTextMax = 255;

	VERIFY(GetItem(lpDrawItemStruct->itemID, &hditem));

	// determine the format for drawing the column label.
	UINT uFormat = DT_SINGLELINE | DT_NOPREFIX | DT_NOCLIP | DT_VCENTER | DT_END_ELLIPSIS ;

	if(hditem.fmt & HDF_CENTER)
		uFormat |= DT_CENTER;
	else if(hditem.fmt & HDF_RIGHT)
		uFormat |= DT_RIGHT;
	else
		uFormat |= DT_LEFT;

	// adjust the rect if the mouse button is pressed on it.
	if(lpDrawItemStruct->itemState == ODS_SELECTED)
	{
		rc.left++;
		rc.top += 2;
		rc.right++;
	}

	CRect rcIcon(lpDrawItemStruct->rcItem);
	const int iOffset = (rcIcon.bottom - rcIcon.top) / 4;

	// adjust the rect further if the sort arrow is to be displayed.
	if(lpDrawItemStruct->itemID == (UINT)m_iSortColumn)
		rc.right -= 3 * iOffset;

	rc.left += iOffset;
	rc.right -= iOffset;

	// draw the column label.
	if(rc.left < rc.right)
		(void)dc.DrawText(szText, -1, rc, uFormat);

	// draw the sort arrow.
	if(lpDrawItemStruct->itemID == (UINT)m_iSortColumn)
	{
		// set up the pens to use for drawing the arrow.
		CPen penLight(PS_SOLID, 1, GetSysColor(COLOR_3DHILIGHT));
		CPen penShadow(PS_SOLID, 1, GetSysColor(COLOR_3DSHADOW));
		CPen* pOldPen = dc.SelectObject(&penLight);

		if(m_bSortAscending)
		{
			// draw the arrow pointing upwards.
			dc.MoveTo(rcIcon.right - 2 * iOffset, iOffset);
			dc.LineTo(rcIcon.right - iOffset, rcIcon.bottom - iOffset - 1);
			dc.LineTo(rcIcon.right - 3 * iOffset - 2, rcIcon.bottom - iOffset - 1);
			(void)dc.SelectObject(&penShadow);
			dc.MoveTo(rcIcon.right - 3 * iOffset - 1, rcIcon.bottom - iOffset - 1);
			dc.LineTo(rcIcon.right - 2 * iOffset, iOffset - 1);		
		}
		else
		{
			// draw the arrow pointing downwards.
			dc.MoveTo(rcIcon.right - iOffset - 1, iOffset);
			dc.LineTo(rcIcon.right - 2 * iOffset - 1, rcIcon.bottom - iOffset);
			(void)dc.SelectObject(&penShadow);
			dc.MoveTo(rcIcon.right - 2 * iOffset - 2, rcIcon.bottom - iOffset);
			dc.LineTo(rcIcon.right - 3 * iOffset - 1, iOffset);
			dc.LineTo(rcIcon.right - iOffset - 1, iOffset);		
		}

		// restore the pen.
		(void)dc.SelectObject(pOldPen);
	}

	// restore the previous device context.
	VERIFY(dc.RestoreDC(iSavedDC));

	// detach the device context before returning.
	(void)dc.Detach();
}


////////////////////////////////////////////////////////////////////////////
// CReportCtrl implementation
////////////////////////////////////////////////////////////////////////////
CReportCtrl::CReportCtrl()
{
	m_wndHeader.pHeaderInfo->iTotalColumn=0;
}

CReportCtrl::~CReportCtrl()
{
}

BEGIN_MESSAGE_MAP(CReportCtrl, CListCtrl)
	//{{AFX_MSG_MAP(CReportCtrl)
	ON_WM_DESTROY()
	ON_WM_LBUTTONDOWN()
	ON_NOTIFY_REFLECT(LVN_COLUMNCLICK, OnColumnClick)
	ON_WM_RBUTTONDOWN()
	ON_WM_RBUTTONDBLCLK()
	ON_WM_LBUTTONDBLCLK()
	//}}AFX_MSG_MAP
    ON_NOTIFY_REFLECT(NM_CUSTOMDRAW,OnCustomdrawList)
//	ON_NOTIFY_REFLECT(HDN_BEGINTRACKW, OnBeginTrack)
//	ON_NOTIFY_REFLECT(HDN_BEGINTRACKA, OnBeginTrack)

//	ON_NOTIFY(HDN_BEGINTRACK, 0, OnBeginTrack) 
//	ON_NOTIFY_REFLECT(LVN_GETINFOTIP,OnInfoTip)
//	ON_NOTIFY_EX( TTN_NEEDTEXT, 0, OnToolTipNotify )
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CReportCtrl message handlers

void CReportCtrl::PreSubclassWindow()
{
	// the list control must have the report style.
	ASSERT(GetStyle() & LVS_REPORT);

	CListCtrl::PreSubclassWindow();
	VERIFY(m_wndHeader.SubclassWindow(GetHeaderCtrl()->GetSafeHwnd()));
	
	// I can't see any reason that a report list does not use LVS_EX_FULLROWSELECT style,
	// but of course, user can remove this style by "SetFullRowSelect(FALSE)" any time.
	SetFullRowSelect(TRUE);
	
//	EnableToolTips(TRUE);
//	m_wndHeader.ModifyStyle(0, HDS_HOTTRACK);


}

BOOL CReportCtrl::_IsValidIndex(int nIndex) const
{
	return nIndex >= 0 && nIndex < CListCtrl::GetItemCount();
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code
////////////////////////////////////////////////////////////////////////////////
BOOL CReportCtrl::SetHeadings(UINT uiStringID)
{
	CString strHeadings;
	VERIFY(strHeadings.LoadString(uiStringID));
	return SetHeadings(strHeadings);
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code, modified by Bin Liu
////////////////////////////////////////////////////////////////////////////////
// the heading text is in the format column 1 text,column 1 width;column 2 text,column 3 width;etc.
BOOL CReportCtrl::SetHeadings(const CString& strHeadings)
{
	CString sPara;
	int nParaStart = 0;
	int nSemiColon = -1;
	BOOL bContinue = TRUE;
	BOOL bReturn=TRUE;

	while (nSemiColon < strHeadings.GetLength())
	{
		// determine the paragraph ("xxx,xxx,xxx;")
		nSemiColon = strHeadings.Find(_T(';'), nParaStart);
		if(nSemiColon == -1)
		{
			// reached the end of string
			nSemiColon = strHeadings.GetLength();
			bContinue = FALSE;
		}

		sPara = strHeadings.Mid(nParaStart, nSemiColon - nParaStart);
		nParaStart = nSemiColon + 1; // ready to move on to next paragraph
		
		int iStart = 0;
		int iComma = -1;

		// find the heading name string
		iComma = sPara.Find(_T(','), iStart);

		if(iComma == -1)
			break;

		//const 
		CString sColName = sPara.Mid(iStart, iComma - iStart);
		sColName.TrimLeft();
		sColName.TrimRight();

		iStart = iComma + 1;

		// find the heading format string (0=LVCFMT_LEFT, 1=LVCFMT_CENTER, 2=LVCFMT_RIGHT)
		int nFmt = LVCFMT_LEFT;
		iComma = sPara.Find(_T(','), iStart);
		if (iComma == -1)
		{
			// user does not specify a format, so use LVCFMT_LEFT as default)
		}
		else
		{
			// there is a format string
			int n = _ttoi(sPara.Mid(iStart, iComma - iStart));

			if (n == 1)
				nFmt = LVCFMT_CENTER;
			else if (n == 2)
				nFmt = LVCFMT_RIGHT;
			else
				nFmt = LVCFMT_LEFT;
			
			iStart = iComma + 1;
		}

		// remained is the column width string
		int iWidth = _ttoi(sPara.Mid(iStart, sPara.GetLength() - iStart));
		if (iWidth < 1)
			iWidth = 1; // width should be at least 1

		if(InsertColumn(m_wndHeader.GetItemCount(), sColName, nFmt, iWidth) == -1)
		{
			bReturn=FALSE;
			break;
			//return FALSE;
		}
	}

	ResetHeaderData();
	//return TRUE;
	return bReturn;
}

int CReportCtrl::InsertItem(int nIndex, LPCTSTR pszText, ...)
{
	const int iIndex = CListCtrl::InsertItem(nIndex, pszText);

	if (!_IsValidIndex(iIndex))
		return iIndex;

	CStringArray arr;
	arr.Add(pszText);

 	va_list list;
	va_start(list, pszText);

	for(int iColumn = 1; iColumn < GetColumnCount(); iColumn++)
	{
		LPCTSTR lpsz = va_arg(list, LPCTSTR);
		CString str = (lpsz == NULL) ? _T("") : lpsz;
		arr.Add(str);
		CListCtrl::SetItemText(iIndex, iColumn, str);
	}

	va_end(list);

	_AssignNewItemData(iIndex, TRUE, RGB(0,0,0), arr.GetData(), arr.GetSize());

	return iIndex;
}

int CReportCtrl::InsertItem(int nIndex, BOOL bEnable, LPCTSTR pszText, ...)
{
	const int iIndex = CListCtrl::InsertItem(nIndex, pszText);

	if (!_IsValidIndex(iIndex))
		return iIndex;

	CStringArray arr;
	arr.Add(pszText);

 	va_list list;
	va_start(list, pszText);

	for(int iColumn = 1; iColumn < GetColumnCount(); iColumn++)
	{
		LPCTSTR lpsz = va_arg(list, LPCTSTR);
		CString str = (lpsz == NULL) ? _T("") : lpsz;
		arr.Add(str);
		CListCtrl::SetItemText(iIndex, iColumn, str);
	}

	va_end(list);

	_AssignNewItemData(iIndex, bEnable,RGB(0,0,0), arr.GetData(), arr.GetSize());

	return iIndex;
}

int CReportCtrl::InsertItem(int nIndex, COLORREF  dwColor, LPCTSTR pszText, ...)
{
	const int iIndex = CListCtrl::InsertItem(nIndex, pszText);

	if (!_IsValidIndex(iIndex))
		return iIndex;

	CStringArray arr;
	arr.Add(pszText);

 	va_list list;
	va_start(list, pszText);

	for(int iColumn = 1; iColumn < GetColumnCount(); iColumn++)
	{
		LPCTSTR lpsz = va_arg(list, LPCTSTR);
		CString str = (lpsz == NULL) ? _T("") : lpsz;
		arr.Add(str);
		CListCtrl::SetItemText(iIndex, iColumn, str);
	}

	va_end(list);

	_AssignNewItemData(iIndex, TRUE ,dwColor, arr.GetData(), arr.GetSize());

	return iIndex;
}

void CReportCtrl::_FreeItemMemory(const int iItem)
{
	ASSERT(_IsValidIndex(iItem));
	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(iItem));
	if (pid)
	{
		delete pid;
		pid = NULL;
	}

	VERIFY(CListCtrl::SetItemData(iItem, NULL));
}

BOOL CReportCtrl::DeleteItem(int iItem, BOOL bSelectNextItem, ITEMDATAPROC lpFunc, LPARAM lParam)
{
	if (!_IsValidIndex(iItem))
		return FALSE;
	
	if (lpFunc != NULL && !lpFunc(GetItemData(iItem), lParam))
		return FALSE;

	DWORD dwData = CListCtrl::GetItemData(iItem);
	if (CListCtrl::DeleteItem(iItem))
	{
		// Free memory
		ItemData* pData = reinterpret_cast<ItemData*>(dwData);
		if (pData != NULL)
			delete pData;

		if (bSelectNextItem)
			SelectItem(iItem, TRUE);

		return TRUE;
	}
	else
	{
		return FALSE;
	}
}

int CReportCtrl::DeleteAllItems(ITEMDATAPROC lpFunc, LPARAM lParam)
{
	int nCount = 0;
	while (TRUE)
	{
		if (!DeleteItem(0, FALSE, lpFunc, lParam))
			return nCount;
		nCount++;
	}
	
	return nCount;
}

int CReportCtrl::_StringCompare(const CString& s1, const CString& s2)
{
	if (s1 < s2)
		return -1;

	if (s1 > s2)
		return 1;

	return 0;
}

BOOL CReportCtrl::_IsNumber(LPCTSTR pszText)
{
	const int LEN = _tcslen(pszText);

	if (LEN == 0)
		return FALSE;

	BOOL bPointFound = FALSE;

	for(int i = 0; i < LEN; i++)
	{
		const TCHAR c = pszText[i];

		if (c == _T('.'))
			bPointFound = TRUE;

		if ((c >= _T('0') && c <= _T('9')) 
			|| (c == _T('.') && !bPointFound)
			|| (i == 0 && LEN > 1 && (c == _T('-')) || c == _T('+')))
		{
			// ok
		}
		else
		{
			return FALSE;
		}
	}

	return TRUE;
}

int CReportCtrl::_NumberCompare(LPCTSTR pszNumber1, LPCTSTR pszNumber2)
{
	const double fNumber1 = _tcstod(pszNumber1, NULL);
	const double fNumber2 = _tcstod(pszNumber2, NULL);

	if(fNumber1 < fNumber2)
		return -1;
	
	if(fNumber1 > fNumber2)
		return 1;

	return 0;
}

BOOL CReportCtrl::_IsDate(LPCTSTR pszText)
{
	COleDateTime date;
	date.ParseDateTime(pszText);
	return date.GetStatus() == COleDateTime::valid;
}

int CReportCtrl::_DateCompare(const CString& strDate1, const CString& strDate2)
{
	COleDateTime date1, date2;
	date1.ParseDateTime(strDate1);
	date2.ParseDateTime(strDate2);

	if (date1.GetStatus() != COleDateTime::valid || date2.GetStatus() != COleDateTime::valid)
		return _StringCompare(strDate1, strDate2); // not date
	
	if (date1 < date2)
		return -1;

	if (date1 > date2)
		return 1;

	return 0;
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code, modified by Bin Liu
////////////////////////////////////////////////////////////////////////////////
int CALLBACK CReportCtrl::_CompareFunction(LPARAM lParam1, LPARAM lParam2, LPARAM lParamData)
{
	CReportCtrl* pListCtrl = reinterpret_cast<CReportCtrl*>(lParamData);
	ASSERT(pListCtrl->IsKindOf(RUNTIME_CLASS(CListCtrl)));

	ItemData* pid1 = reinterpret_cast<ItemData*>(lParam1);
	ItemData* pid2 = reinterpret_cast<ItemData*>(lParam2);

	ASSERT(pid1);
	ASSERT(pid2);

	CString s1 = pid1->arrStr[ pListCtrl->m_wndHeader.GetSortedColumn()];
	CString s2 = pid2->arrStr[ pListCtrl->m_wndHeader.GetSortedColumn()];

	s1.TrimLeft();
	s1.TrimRight();
	s2.TrimLeft();
	s2.TrimRight();

	if (s1.IsEmpty() || s2.IsEmpty())
		return pListCtrl->m_wndHeader.IsSortAscending() ? _StringCompare(s1, s2) : _StringCompare(s2, s1);

	if(_IsNumber(s1))
		return pListCtrl->m_wndHeader.IsSortAscending() ? _NumberCompare(s1, s2) : _NumberCompare(s2, s1);
	else if(_IsDate(s1))
		return pListCtrl->m_wndHeader.IsSortAscending() ? _DateCompare(s1, s2) : _DateCompare(s2, s1);
	else
		// text.
		return pListCtrl->m_wndHeader.IsSortAscending() ? _StringCompare(s1, s2) : _StringCompare(s2, s1);
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code
////////////////////////////////////////////////////////////////////////////////
void CReportCtrl::OnColumnClick(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	const int iColumn = pNMListView->iSubItem;

	// if it's a second click on the same column then reverse the sort order,
	// otherwise sort the new column in ascending order.
	Sort(iColumn, iColumn == m_wndHeader.GetSortedColumn() ? !m_wndHeader.IsSortAscending() : TRUE);

	*pResult = 0;
}

void CReportCtrl::Sort(int iColumn, BOOL bAscending)
{
	if (iColumn < 0 || iColumn >= GetColumnCount())
		return;
	
	m_wndHeader.SetSortedColumn(iColumn);
	m_wndHeader.SetSortAscending(bAscending);

	// show the appropriate arrow in the header control.
	m_wndHeader.UpdateSortArrow();

	VERIFY(SortItems(_CompareFunction, reinterpret_cast<DWORD>(this)));
}




void CReportCtrl::OnDestroy() 
{
	for(int iItem = 0; iItem < GetItemCount(); iItem ++)
		_FreeItemMemory(iItem);

	CListCtrl::OnDestroy();
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, LPCTSTR lpszText)
{
	if(!CListCtrl::SetItemText(nItem, nSubItem, lpszText))
		return FALSE;

	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	ASSERT(pid);
	pid->arrStr[nSubItem] = lpszText;
	return TRUE;
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code
////////////////////////////////////////////////////////////////////////////////
BOOL CReportCtrl::SetItemData(int nItem, DWORD dwData)
{
	if(!_IsValidIndex(nItem))
		return FALSE;

	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	ASSERT(pid);
	pid->dwData = dwData;

	return TRUE;
}

////////////////////////////////////////////////////////////////////////////////
// Mark Jackson's code
////////////////////////////////////////////////////////////////////////////////
DWORD CReportCtrl::GetItemData(int nItem) const
{
	ASSERT(_IsValidIndex(nItem));

	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	ASSERT(pid);
	return pid->dwData;
}


BOOL CReportCtrl::_AssignNewItemData(int iItem, LPCTSTR lpItem)
{
	ASSERT(_IsValidIndex(iItem));	
	ItemData* pid = new ItemData;
	pid->dwData = CListCtrl::GetItemData(iItem); // get original data
	pid->arrStr.SetSize(GetColumnCount());
	pid->arrStr[0] = lpItem;
	pid->bEnable=TRUE;
	pid->dwColor=RGB(0,0,0);

	return CListCtrl::SetItemData(iItem, reinterpret_cast<DWORD>(pid));
}

BOOL CReportCtrl::_AssignNewItemData(int iItem, BOOL bEnable,COLORREF  dwColor,const CString* pTexts, int nSize)
{
	ASSERT(pTexts != NULL);
	ASSERT(_IsValidIndex(iItem));	
	ItemData* pid = new ItemData;
	pid->dwData = CListCtrl::GetItemData(iItem); // get original data
	pid->arrStr.SetSize(GetColumnCount());
	pid->bEnable=bEnable;
	pid->dwColor=dwColor;

	for (int i = 0; i < min(nSize, GetColumnCount()); i++)
		pid->arrStr[i] = pTexts[i];

	return CListCtrl::SetItemData(iItem, reinterpret_cast<DWORD>(pid));
}

int CReportCtrl::GetColumnCount() const
{
	return m_wndHeader.GetItemCount();
}

int CReportCtrl::GetFirstSelectedItem(int nStartAfter) const
{
	nStartAfter = max(nStartAfter, -1);
	for (int i = nStartAfter + 1; i < GetItemCount(); i++)
	{
		if (IsItemSelected(i))
			return i;
	}

	return -1;
}

void CReportCtrl::Sort()
{
	Sort(m_wndHeader.GetSortedColumn(), m_wndHeader.IsSortAscending());
}

int CReportCtrl::InsertItem(const LVITEM *pItem)
{
	const int nIndex = CListCtrl::InsertItem(pItem);
	if (!_IsValidIndex(nIndex))
		return nIndex;

	VERIFY(_AssignNewItemData(nIndex, pItem->pszText));
	return nIndex;
}

int CReportCtrl::InsertItem(int nItem, LPCTSTR lpszItem, int nImage)
{
	const int nIndex = CListCtrl::InsertItem(nItem, lpszItem, nImage);
	if (!_IsValidIndex(nIndex))
		return nIndex;

	VERIFY(_AssignNewItemData(nIndex, lpszItem));
	return nIndex;
}

int CReportCtrl::InsertItem(UINT nMask, int nItem, LPCTSTR lpszItem, UINT nState, UINT nStateMask, int nImage, LPARAM lParam)
{
	const int nIndex = CListCtrl::InsertItem(nMask, nItem, lpszItem, nState, nStateMask, nImage, lParam);
	if (!_IsValidIndex(nIndex))
		return nIndex;

	VERIFY(_AssignNewItemData(nIndex, lpszItem));
	return nIndex;
}

void CReportCtrl::SetFullRowSelect(BOOL bSet)
{
	DWORD dwStype = CListCtrl::GetExtendedStyle();

	if (bSet)
		dwStype |= LVS_EX_FULLROWSELECT;
	else
		dwStype &= ~LVS_EX_FULLROWSELECT;

	CListCtrl::SetExtendedStyle(dwStype);
}
 
void CReportCtrl::SetGridLines(BOOL bSet)
{
	DWORD dwStype = CListCtrl::GetExtendedStyle();
	if (bSet)
		dwStype |= LVS_EX_GRIDLINES;
	else
		dwStype &= ~LVS_EX_GRIDLINES;


	dwStype |= LVS_EX_HEADERDRAGDROP;
	dwStype |= LVS_EX_INFOTIP;


	CListCtrl::SetExtendedStyle(dwStype);
	
}

int CReportCtrl::InsertColumn(int nCol, const LVCOLUMN *pColumn)
{
	const int nIndex = CListCtrl::InsertColumn(nCol, pColumn);
	if (nIndex > -1)
	{
		for (int i = 0; i < GetItemCount(); i++)
			_ResetTextArray(i);

		ResetHeaderData();
	}

	return nIndex;
}

int CReportCtrl::InsertColumn(int nCol, LPCTSTR lpszColumnHeading, int nFormat, int nWidth, int nSubItem)
{
	const int nIndex = CListCtrl::InsertColumn(nCol, lpszColumnHeading, nFormat, nWidth, nSubItem);
	if (nIndex > -1)
	{
		for (int i = 0; i < GetItemCount(); i++)
			_ResetTextArray(i);

		ResetHeaderData();
	}

	return nIndex;
}

BOOL CReportCtrl::_ResetTextArray(int nItem)
{
	if (!_IsValidIndex(nItem))
		return FALSE;

	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	if (pid == NULL)
		return FALSE;

	pid->arrStr.SetSize(GetColumnCount());
	for (int i = 0; i < GetColumnCount(); i++)
		pid->arrStr[i] = CListCtrl::GetItemText(nItem, i);

	return TRUE;
}

BOOL CReportCtrl::DeleteColumn(int nCol)
{
	if (!CListCtrl::DeleteColumn(nCol))
		return FALSE;

	for (int i = 0; i < GetItemCount(); i++)
		_ResetTextArray(i);

	return TRUE;
}

BOOL CReportCtrl::SelectItem(int nItem, BOOL bSelectAdjacentIfNotAvailable)
{
	if (!_IsValidIndex(nItem))
	{
		if (!bSelectAdjacentIfNotAvailable)
		{
			return FALSE;
		}
		else
		{
			if (nItem < 0)
				nItem = 0;

			if (nItem >= GetItemCount())
				nItem = GetItemCount() - 1;
		}
	}

//modified by ZL May 20,2003
	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	if(pid!=NULL)
	{
		if (!pid->bEnable)
			return FALSE;
	}

	return SetItemState(nItem, LVIS_SELECTED, LVIS_SELECTED);
}

BOOL CReportCtrl::IsItemSelected(int nItem) const
{
	POSITION pos = GetFirstSelectedItemPosition();
	if (pos != NULL)
	{
		while (pos)
		{
			if (nItem == GetNextSelectedItem(pos))
				return TRUE;
		}
	}

	return FALSE;
}

int CReportCtrl::DeleteAllSelectedItems(ITEMDATAPROC lpFunc, LPARAM lParam)
{
	int nCount = 0;
	while (TRUE)
	{
		const int n = GetFirstSelectedItem();
		if (!DeleteItem(n, FALSE, lpFunc, lParam))
			return nCount;

		nCount++;
	}

	return nCount;
}

void CReportCtrl::SetCheckboxes(BOOL bSet)
{
	DWORD dwStype = CListCtrl::GetExtendedStyle();
	if (bSet)
	{
		dwStype |= LVS_EX_CHECKBOXES;
	}
	else
	{
		dwStype &= ~LVS_EX_CHECKBOXES;
	}

	CListCtrl::SetExtendedStyle(dwStype);
}

BOOL CReportCtrl::MoveUp(int nItem, int nCount)
{	
	if (nCount < 0)
		return MoveDown(nItem, 0 - nCount);

	for (int i = nItem; i > nItem - nCount; i--)
	{
		if (!SwapItems(i, i - 1))
			return FALSE;
	}

	return TRUE;
}

BOOL CReportCtrl::MoveDown(int nItem, int nCount)
{
	if (nCount < 0)
		return MoveUp(nItem, 0 - nCount);

	for (int i = nItem; i < nItem + nCount; i++)
	{
		if (!SwapItems(i, i + 1))
			return FALSE;
	}

	return TRUE;
}

BOOL CReportCtrl::InvertSelect()
{
	BOOL bRes = TRUE;
	for (int i = 0; i < GetItemCount(); i++)
	{
		if (IsItemSelected(i))
			bRes &= UnSelectItem(i);
		else
			bRes &= SelectItem(i);
	}
	return bRes;
}

BOOL CReportCtrl::IsItemChecked(int nItem) const
{
	return GetCheck(nItem);
}

BOOL CReportCtrl::CheckItem(int nItem)
{
	return CListCtrl::SetCheck(nItem, TRUE);
}

BOOL CReportCtrl::UnSelectItem(int nItem)
{
	if (!_IsValidIndex(nItem))
		return FALSE;

	return SetItemState(nItem, 0, LVIS_SELECTED);
}

BOOL CReportCtrl::SelectAllItems()
{
	BOOL bRes = TRUE;
	for (int i = 0; i < GetItemCount(); i++)
	{
		if (!IsItemSelected(i))
			bRes &= SelectItem(i);
	}

	return bRes;
}

BOOL CReportCtrl::UnSelectAllItems()
{
	BOOL bRes = TRUE;
	for (int i = 0; i < GetItemCount(); i++)
	{
		if (IsItemSelected(i))
			bRes &= UnSelectItem(i);
	}

	return bRes;
}

BOOL CReportCtrl::UnCheckItem(int nItem)
{
	return CListCtrl::SetCheck(nItem, FALSE);
}

void CReportCtrl::CheckAllItems()
{
	
	for (int i = 0; i < GetItemCount(); i++)
	{
		ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(i));
		if(pid!=NULL)
		{
			if (!pid->bEnable)
				continue;
		}
		else
			continue;

		CListCtrl::SetCheck(i, TRUE);
	}
}

void CReportCtrl::UnCheckAllItems()
{
	for (int i = 0; i < GetItemCount(); i++)
		CListCtrl::SetCheck(i, FALSE);
}	

void CReportCtrl::InvertCheck()
{
	for (int i = 0; i < GetItemCount(); i++)
		CListCtrl::SetCheck(i, !CListCtrl::GetCheck(i));
}

int CReportCtrl::GetSelectedItemCount() const
{
	return CListCtrl::GetSelectedCount();
}

int CReportCtrl::GetCheckedItemCount() const
{
	UINT nCount = 0;
	for (int i = 0; i < GetItemCount(); i++)
	{
		if (CListCtrl::GetCheck(i))
			nCount++;
	}

	return nCount;
}

BOOL CReportCtrl::SwapItems(int nItem1, int nItem2)
{
	if (!_IsValidIndex(nItem1) || !_IsValidIndex(nItem2))
		return FALSE;

	// record previous states first
	const BOOL bSel1 = IsItemSelected(nItem1);
	const BOOL bSel2 = IsItemSelected(nItem2);
	const BOOL bCheck1 = CListCtrl::GetCheck(nItem1);
	const BOOL bCheck2 = CListCtrl::GetCheck(nItem2);
	const DWORD dwData1 = GetItemData(nItem1);
	const DWORD dwData2 = GetItemData(nItem2);

	// swap item texts
	for (int i = 0; i < GetColumnCount(); i++)
	{
		CString str = GetItemText(nItem1, i);
		SetItemText(nItem1, i, GetItemText(nItem2, i));
		SetItemText(nItem2, i, str);
	}
	
	// swap item data
	SetItemData(nItem1, dwData2);
	SetItemData(nItem2, dwData1);

	// restore checked/unchecked states
	CListCtrl::SetCheck(nItem1, bCheck2);
	CListCtrl::SetCheck(nItem2, bCheck1);

	// restore selection mark(s)
	if (bSel2)
		SelectItem(nItem1);
	else
		UnSelectItem(nItem1);
	
	if (bSel1)
		SelectItem(nItem2);
	else
		UnSelectItem(nItem2);

	return TRUE;
}

BOOL CReportCtrl::MoveToTop(int nItem)
{
	return MoveUp(nItem, nItem);
}

BOOL CReportCtrl::MoveToBottom(int nItem)
{
	return MoveDown(nItem, GetItemCount() - nItem - 1);
}

int CReportCtrl::GetFirstCheckedItem(int nStartAfter) const
{
	nStartAfter = max(nStartAfter, -1);
	for (int i = nStartAfter + 1; i < CListCtrl::GetItemCount(); i++)
	{
		if (IsItemChecked(i))
			return i;
	}

	return -1;
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, TCHAR val)
{
	return SetItemText(nItem, nSubItem, CString(val));
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, BYTE val)
{
	return SetItemText(nItem, nSubItem, (ULONG)val);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, SHORT val)
{
	return SetItemText(nItem, nSubItem, (LONG)val);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, USHORT val)
{
	return SetItemText(nItem, nSubItem, (ULONG)val);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, INT val)
{
	return SetItemText(nItem, nSubItem, (LONG)val);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, UINT val)
{
	return SetItemText(nItem, nSubItem, (ULONG)val);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, LONG val)
{
	CString sText;
	sText.Format(_T("%d"), val);
	return SetItemText(nItem, nSubItem, sText);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, ULONG val)
{
	CString sText;
	sText.Format(_T("%d"), val);
	return SetItemText(nItem, nSubItem, sText);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, FLOAT val, int nPrecision)
{
	return SetItemText(nItem, nSubItem, (DOUBLE)val, nPrecision);
}

BOOL CReportCtrl::SetItemText(int nItem, int nSubItem, DOUBLE val, int nPrecision)
{
	CString sText, sFmt;
	
	if (nPrecision >= 0)
		sFmt.Format(_T("%%.%df"), nPrecision);

	sText.Format(sFmt, val);
	return SetItemText(nItem, nSubItem, sText);
}

int CReportCtrl::DeleteAllUnselectedItems(ITEMDATAPROC lpFunc, LPARAM lParam)
{
	int nCount = 0;
	while (TRUE)
	{
		const int n = GetFirstUnselectedItem();
		if (!DeleteItem(n, FALSE, lpFunc, lParam))
			return nCount;

		nCount++;
	}

	return nCount;
}

BOOL CReportCtrl::DeleteAllCheckedItems(ITEMDATAPROC lpFunc, LPARAM lParam)
{
	int nCount = 0;
	while (TRUE)
	{
		const int n = GetFirstCheckedItem();
		if (!DeleteItem(n, FALSE, lpFunc, lParam))
			return nCount;

		nCount++;
	}

	return nCount;
}

BOOL CReportCtrl::DeleteAllUncheckedItems(ITEMDATAPROC lpFunc, LPARAM lParam)
{
	int nCount = 0;
	while (TRUE)
	{
		const int n = GetFirstUncheckedItem();
		if (!DeleteItem(n, FALSE, lpFunc, lParam))
			return nCount;

		nCount++;
	}

	return nCount;
}

BOOL CReportCtrl::DeleteAllColumns()
{
	while (GetColumnCount() > 0)
	{
		if (!DeleteColumn(0))
			return FALSE;
	}

	return TRUE;
}

int CReportCtrl::GetUnselectedItemCount() const
{
	return GetItemCount() - GetSelectedItemCount();
}

int CReportCtrl::GetUncheckedItemCount() const
{
	return GetItemCount() - GetCheckedItemCount();
}

int CReportCtrl::GetFirstUnselectedItem(int nStartAfter) const
{
	nStartAfter = max(nStartAfter, -1);
	for (int i = nStartAfter + 1; i < GetItemCount(); i++)
	{
		if (!IsItemSelected(i))
			return i;
	}

	return -1;
}

int CReportCtrl::GetFirstUncheckedItem(int nStartAfter) const
{
	nStartAfter = max(nStartAfter, -1);
	for (int i = nStartAfter + 1; i < GetItemCount(); i++)
	{
		if (!IsItemChecked(i))
			return i;
	}

	return -1;
}


void CReportCtrl::OnCustomdrawList ( NMHDR* pNMHDR, LRESULT* pResult )
{
	NMLVCUSTOMDRAW* pLVCD = reinterpret_cast<NMLVCUSTOMDRAW*>( pNMHDR );

    // Take the default processing unless we set this to something else below.
    *pResult = 0;

    // First thing - check the draw stage. If it's the control's prepaint
    // stage, then tell Windows we want messages for every item.
    if ( CDDS_PREPAINT == pLVCD->nmcd.dwDrawStage )
        {
        *pResult = CDRF_NOTIFYITEMDRAW;
        }
    else if ( CDDS_ITEMPREPAINT == pLVCD->nmcd.dwDrawStage )
        {
        // This is the prepaint stage for an item. Here's where we set the
        // item's text color. Our return value will tell Windows to draw the
        // item itself, but it will use the new color we set here.
        // We'll cycle the colors through red, green, and light blue.
        COLORREF crText;

		ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(pLVCD->nmcd.dwItemSpec));
		if(pid!=NULL)
		{
			if (!pid->bEnable)
				crText = RGB(145,145,145);
			else
			{
				if(pid->dwColor!=RGB(0,0,0) )
					int i=0;
				crText = pid->dwColor;
			}
		}
		else
			crText = RGB(0,0,0);

        // Store the color back in the NMLVCUSTOMDRAW struct.
        pLVCD->clrText = crText;
        // Tell Windows to paint the control itself.
        *pResult = CDRF_DODEFAULT;
        }
}

void CReportCtrl::OnLButtonDown(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	int nItem = -1;
	CRect rect;

	for (int i = 0; i < GetItemCount(); i++)
	{
		if (CListCtrl::GetItemRect(i, &rect, LVIR_BOUNDS))
		{
			if (rect.PtInRect(point))
			{
				nItem = i;
				break;
			}
		}
	}

	if (nItem != -1)
	{
		ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
		if (!pid->bEnable)
			return;
	}
	
	CListCtrl::OnLButtonDown(nFlags, point);
}


void CReportCtrl::OnRButtonDown(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	int nItem = -1;
	CRect rect;

	for (int i = 0; i < GetItemCount(); i++)
	{
		if (CListCtrl::GetItemRect(i, &rect, LVIR_BOUNDS))
		{
			if (rect.PtInRect(point))
			{
				nItem = i;
				break;
			}
		}
	}

	if (nItem != -1)
	{
		ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
		if (!pid->bEnable)
			return;
	}
	
	CListCtrl::OnRButtonDown(nFlags, point);
}

void CReportCtrl::OnRButtonDblClk(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	int nItem = -1;
	CRect rect;

	for (int i = 0; i < GetItemCount(); i++)
	{
		if (CListCtrl::GetItemRect(i, &rect, LVIR_BOUNDS))
		{
			if (rect.PtInRect(point))
			{
				nItem = i;
				break;
			}
		}
	}

	if (nItem != -1)
	{
		ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
		if (!pid->bEnable)
			return;
	}
	
	CListCtrl::OnRButtonDblClk(nFlags, point);
}

void CReportCtrl::OnLButtonDblClk(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	int nItem = -1;
	CRect rect;

	for (int i = 0; i < GetItemCount(); i++)
	{
		if (CListCtrl::GetItemRect(i, &rect, LVIR_BOUNDS))
		{
			if (rect.PtInRect(point))
			{
				nItem = i;
				break;
			}
		}
	}

	if (nItem != -1)
	{
		ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
		if (!pid->bEnable)
			return;
	}
	
	CListCtrl::OnLButtonDblClk(nFlags, point);
}

void CReportCtrl::WinHelp(DWORD dwData, UINT nCmd) 
{
	// TODO: Add your specialized code here and/or call the base class
	
	CListCtrl::WinHelp(dwData, nCmd);
}

/*
void CReportCtrl::OnInfoTip( NMHDR * pNMHDR, LRESULT * pResult )
{
	NMLVGETINFOTIP*	pInfoTip = reinterpret_cast<NMLVGETINFOTIP*>(pNMHDR);
	ASSERT(pInfoTip);

	// Get the item data for this unit
//	DWORD dwData = CListCtrl.GetItemData(pInfoTip->iItem);
	
}
*/
/*
BOOL CReportCtrl::OnToolTipNotify( UINT id, NMHDR * pNMHDR, LRESULT * pResult )
{
    TOOLTIPTEXT *pTTT = (TOOLTIPTEXT *)pNMHDR;
    UINT nID =pNMHDR->idFrom;

    if (pTTT->uFlags & TTF_IDISHWND)
    {
        // idFrom is actually the HWND of the tool
        nID = ::GetDlgCtrlID((HWND)nID);
        if(nID)
        {
            pTTT->lpszText = MAKEINTRESOURCE(nID);
            pTTT->hinst = AfxGetResourceHandle();
            return(TRUE);
        }
    }

    return(FALSE);
}
*/

CString CReportCtrl::GetColumnInfo()
{
	HDITEM hdi;
	TCHAR  lpBuffer[256];
	CString sHeadInfo;
	CString sTemp;

	int i;
	int nCount = m_wndHeader.GetItemCount();

	for (i=0;i < nCount;i++)
	{
		hdi.mask =HDI_WIDTH|HDI_TEXT;
		hdi.pszText = lpBuffer;
		hdi.cchTextMax = 256;

		m_wndHeader.GetItem(i, &hdi);

		sTemp.Format(  _T("%s,%d; "),hdi.pszText,hdi.cxy);
		sHeadInfo+=sTemp;
	}

	return sHeadInfo;
}


void CReportCtrl::Sort(CString sColumn, BOOL bAscending)
{

	HDITEM hdi;
	TCHAR  lpBuffer[256];
//	CString sHeadInfo;
	CString sTemp;

	int i;
	int nCount = m_wndHeader.GetItemCount();

	for (i=0;i < nCount;i++)
	{
		hdi.mask =HDI_TEXT;
		hdi.pszText = lpBuffer;
		hdi.cchTextMax = 256;

		m_wndHeader.GetItem(i, &hdi);

		sTemp=hdi.pszText;
	
		if( sTemp.Compare(sColumn)==0 )
		{
			m_wndHeader.SetSortedColumn(i);
			m_wndHeader.SetSortAscending(bAscending);

			// show the appropriate arrow in the header control.
			m_wndHeader.UpdateSortArrow();

			VERIFY(SortItems(_CompareFunction, reinterpret_cast<DWORD>(this)));
			break;
		}
	}

}


BOOL CReportCtrl::OnNotify(WPARAM wParam, LPARAM lParam, LRESULT* pResult) 
{
	// TODO: Add your specialized code here and/or call the base class
	HDITEM hdi;
	CString sTemp;
	TCHAR  lpBuffer[256];

	int idCtrl = (int) wParam; 
    LPNMHDR pnmh = reinterpret_cast<LPNMHDR> (lParam);
	if(pnmh!= NULL)
	{
		if(pnmh->code== HDN_BEGINTRACKA ||pnmh->code== HDN_BEGINTRACKW)
		{
			NMHEADER *pHdr = (NMHEADER*)pnmh;

			hdi.mask=HDI_TEXT;
			hdi.pszText = lpBuffer;
			hdi.cchTextMax = 256;

			m_wndHeader.GetItem(pHdr->iItem, &hdi);
			sTemp=hdi.pszText;
			
			int nCount = //m_wndHeader.pHeaderInfo->iTotalColumn;
						m_wndHeader.GetItemCount();
			for (int i=0; i< nCount; i++)
			{
				if( m_wndHeader.pHeaderInfo->sColumnTitle[i].Compare(sTemp)==0 )
				{
					if(m_wndHeader.pHeaderInfo->byColumnHide[i])
					{
						*pResult = 1;
						return TRUE;
					}
					else
						break;
				}
			}

		}
	}

	*pResult = 0;		
	return CListCtrl::OnNotify(wParam, lParam, pResult);
}


BOOL CReportCtrl::HideHeaderColumn(CString sColumn, BOOL bHide)
{
	HDITEM hdi;
	TCHAR  lpBuffer[256];
	CString sTemp;
	BOOL bReturn=FALSE;


	int i;
	int nCount = m_wndHeader.GetItemCount();

	for (i=0; i<nCount; i++)
	{
		if( m_wndHeader.pHeaderInfo->sColumnTitle[i].Compare(sColumn)==0 )
		{
			m_wndHeader.pHeaderInfo->byColumnHide[i]=bHide;
			break;
		}
	}

	for (i=0; i<nCount; i++)
	{
		hdi.mask =HDI_WIDTH|HDI_TEXT;
		hdi.pszText = lpBuffer;
		hdi.cchTextMax = 256;

		m_wndHeader.GetItem(i, &hdi);
		sTemp=hdi.pszText;

		if( sTemp.Compare(sColumn)==0 )
		{
			if(bHide)
				hdi.cxy=0;
			else
				hdi.cxy=90;

			m_wndHeader.SetItem(i, &hdi);
			bReturn=TRUE;
			break;
		}
	}

	return bReturn;
}

void CReportCtrl::ResetHeaderData()
{
		int nCount = m_wndHeader.GetItemCount();
		m_wndHeader.pHeaderInfo->iTotalColumn=nCount;
		m_wndHeader.pHeaderInfo->byColumnHide.SetSize(nCount);
		m_wndHeader.pHeaderInfo->sColumnTitle.SetSize(nCount);

		HDITEM hdi;
		TCHAR  lpBuffer[256];
		CString sTemp;
		for (int i=0; i<nCount;i++)
		{
			hdi.mask =HDI_TEXT;
			hdi.pszText = lpBuffer;
			hdi.cchTextMax = 256;

			m_wndHeader.GetItem(i, &hdi);

			m_wndHeader.pHeaderInfo->sColumnTitle[i]=hdi.pszText;
			m_wndHeader.pHeaderInfo->byColumnHide[i]=FALSE;
		}

}

BOOL CReportCtrl::EnableItem(int nItem, BOOL bEnable)
{
	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	if(pid!=NULL)
	{
		pid->bEnable=bEnable;
		return TRUE;
	}
	else
		return FALSE;
}

BOOL CReportCtrl::SetItemColor(int nItem, COLORREF dwColor)
{
	ASSERT(_IsValidIndex(nItem));

	ItemData* pid = reinterpret_cast<ItemData*>(CListCtrl::GetItemData(nItem));
	if (pid!=NULL)
	{
		pid->dwColor=dwColor;
		RedrawItems(nItem,nItem);
		return TRUE;
	}
	else
		return FALSE;
}

