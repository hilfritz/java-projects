// IWMonitor.h : main header file for the IWMONITOR application
//

#if !defined(AFX_IWMONITOR_H__DB092814_2D8D_41DB_BE81_3A29E97FE9AC__INCLUDED_)
#define AFX_IWMONITOR_H__DB092814_2D8D_41DB_BE81_3A29E97FE9AC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"		// main symbols

/////////////////////////////////////////////////////////////////////////////
// CIWMonitorApp:
// See IWMonitor.cpp for the implementation of this class
//

class CIWMonitorApp : public CWinApp
{
public:
	CIWMonitorApp();
    CString GetCurrentIWPath();
// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWMonitorApp)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation

	//{{AFX_MSG(CIWMonitorApp)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWMONITOR_H__DB092814_2D8D_41DB_BE81_3A29E97FE9AC__INCLUDED_)
