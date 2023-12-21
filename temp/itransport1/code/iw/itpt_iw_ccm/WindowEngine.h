// ------------------------------------------------------------------------- //

// ------------------------------------------------------------------------- //
#if !defined(AFX_WINDOWENGINE_H__795B8E0A_CDD5_42D1_97AD_6EBBB87C9400__INCLUDED_)
#define AFX_WINDOWENGINE_H__795B8E0A_CDD5_42D1_97AD_6EBBB87C9400__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <list>
using namespace std;

class CWindowEngine
{
public:
	CWindowEngine(LPCSTR lpszTitle, LPCSTR lpszClass, LPCSTR lpszText, bool bExact, bool bApplyToAll, bool bCaseSensitive);
	virtual ~CWindowEngine();

// Attributes	
	CString m_sTitle;
	CString m_sClass;
	CString m_sText;
	CString m_sTitleLower;
	CString m_sTextLower;
	bool m_bExact;
	bool m_bApplyToAll;
	bool m_bCaseSensitive;
	list<HWND> m_Handles;

// Operations
	bool FocusWindow();
	bool MaximizeWindow();
	bool MinimizeWindow();
	bool HideWindow();
	bool RestoreWindow();
	bool MoveWindow(int x, int y);
	bool CloseWindow();
	void FindAllWindows();
};

#endif // !defined(AFX_WINDOWENGINE_H__795B8E0A_CDD5_42D1_97AD_6EBBB87C9400__INCLUDED_)
