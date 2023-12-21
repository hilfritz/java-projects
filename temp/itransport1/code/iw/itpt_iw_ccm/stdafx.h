// stdafx.h : include file for standard system include files,
//  or project specific include files that are used frequently, but
//      are changed infrequently
//

#if !defined(AFX_STDAFX_H__4E1196DD_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_STDAFX_H__4E1196DD_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#define VC_EXTRALEAN		// Exclude rarely-used stuff from Windows headers

#include <afxwin.h>         // MFC core and standard components
#include <afxext.h>         // MFC extensions
#include <afxole.h>         // MFC OLE classes
#include <afxodlgs.h>       // MFC OLE dialog classes
#include <afxdisp.h>        // MFC Automation classes
#include <afxdtctl.h>		// MFC support for Internet Explorer 4 Common Controls
#ifndef _AFX_NO_AFXCMN_SUPPORT
#include <afxcmn.h>			// MFC support for Windows Common Controls
#endif // _AFX_NO_AFXCMN_SUPPORT
#include <winsock2.h>
#include <Ws2tcpip.h>

#include <afxsock.h>		// MFC socket extensions
#include <gdiplus.h>        // GDI+ header
using namespace Gdiplus;
#pragma comment(lib, "gdiplus.lib")

namespace vms
{
	enum ShapeColor { BLACK, WHITE, GREEN, AMBER, RED, BLUE, YELLOW, CYAN, PURPLE};
	enum { NoOfPage = 3 };	
}

// Corba Function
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
#include "itransportIDL_ea_c.h"
#include "itransportIDL_ea_s.h"
#include "oi_umh_data_c.h"
#include "oi_umh_data_s.h"

#include "oi_kpe_data_c.h"   // for KPE data usage 01/10/2005
#include "oi_kpe_data_s.h"

#include "oi_je3_data_c.h"     // for J eye
#include "oi_je3_data_s.h"

#include "oi_st_data_c.h"     // for J eye
#include "oi_st_data_s.h"



#include "IWErrorMsgDlg.h"


#ifndef ENABLE_LOG
#define ENABLE_LOG //toggle to enable Log or Disable LOG 
#endif

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_STDAFX_H__4E1196DD_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
