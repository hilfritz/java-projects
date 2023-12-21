// OIAvalancheFilterCfg.h: interface for the COIAvalancheFilterCfg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIAVALANCHEFILTERCFG_H__48B804D7_DC5D_4BF0_B199_6D1CFA838D15__INCLUDED_)
#define AFX_OIAVALANCHEFILTERCFG_H__48B804D7_DC5D_4BF0_B199_6D1CFA838D15__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "AvalancheDlg.h"


class COIAvalancheFilterCfg  
{
public:
	COIAvalancheFilterCfg();
	virtual ~COIAvalancheFilterCfg();

	CCorbaIwClient *pCorbaClient;

	BOOL EMAS_Avalanche_Filter(CString User_Id,
                               CString Command_Id,
							   CAvalancheDlg::ST_AvalanchFilter stAvalanchFilter);
	BOOL Get_AvalancheFilter(LPVOID pParam);
};

#endif // !defined(AFX_OIAVALANCHEFILTERCFG_H__48B804D7_DC5D_4BF0_B199_6D1CFA838D15__INCLUDED_)
