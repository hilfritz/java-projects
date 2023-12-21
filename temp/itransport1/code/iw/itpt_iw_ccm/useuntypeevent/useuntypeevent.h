// useuntypeevent.h : main header file for the USEUNTYPEEVENT DLL
//

#if !defined(AFX_USEUNTYPEEVENT_H__7F4759A3_07DC_4E16_95AA_AFF0A6CD3587__INCLUDED_)
#define AFX_USEUNTYPEEVENT_H__7F4759A3_07DC_4E16_95AA_AFF0A6CD3587__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"		// main symbols

/////////////////////////////////////////////////////////////////////////////
// CUseuntypeeventApp
// See useuntypeevent.cpp for the implementation of this class
//

#include <CosNotifyChannelAdmin_c.hh>
#include <CosNotifyComm_s.hh>
#include <CosNaming_c.hh>


#include "oi_emas2_data_c.h"
#include "oi_emas2_data_s.h"
#include "oi_emas_data_c.h"
#include "oi_emas_data_s.h"
#include "oi_glide_data_s.h"
#include "oi_glide_data_c.h"
#include "oi_iw_data_c.h"
#include "oi_iw_data_s.h"
#include "oi_iw_interface_c.h"
#include "oi_iw_interface_s.h"
#include "itransportIDL_c.h"
#include "itransportIDL_s.h"
#include "oi_umh_data_c.h"
#include "oi_umh_data_s.h"

class CUseuntypeeventApp : public CWinApp
{
public:
	
	void Start();
	CUseuntypeeventApp();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CUseuntypeeventApp)
	//}}AFX_VIRTUAL

	//{{AFX_MSG(CUseuntypeeventApp)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:

};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_USEUNTYPEEVENT_H__7F4759A3_07DC_4E16_95AA_AFF0A6CD3587__INCLUDED_)
