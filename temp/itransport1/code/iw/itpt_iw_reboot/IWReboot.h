// IWReboot.h : main header file for the IWREBOOT application
//

#if !defined(AFX_IWREBOOT_H__168871BF_E56F_4F28_9C4D_0D73C5902A45__INCLUDED_)
#define AFX_IWREBOOT_H__168871BF_E56F_4F28_9C4D_0D73C5902A45__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"		// main symbols

/////////////////////////////////////////////////////////////////////////////
// CIWRebootApp:
// See IWReboot.cpp for the implementation of this class
//

class CIWRebootApp : public CWinApp
{
public:
	CIWRebootApp();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWRebootApp)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation

	//{{AFX_MSG(CIWRebootApp)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWREBOOT_H__168871BF_E56F_4F28_9C4D_0D73C5902A45__INCLUDED_)
