// OIVmsDefaultCfg.h: interface for the COIVmsDefaultCfg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIVMSDEFAULTCFG_H__35295AA8_C3E5_4DE0_934A_A6B859FB0923__INCLUDED_)
#define AFX_OIVMSDEFAULTCFG_H__35295AA8_C3E5_4DE0_934A_A6B859FB0923__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "CorbaIwClient.h"
#include "GlobeVar.h"


class COIVmsDefaultCfg  
{
public:
	COIVmsDefaultCfg();
	virtual ~COIVmsDefaultCfg();

	CCorbaIwClient *pCorbaClient;

	// Configuration: VMS Default Messages
	BOOL Get_VMSDefMsg(CString eqt_id, LPVOID pData);
    BOOL Get_VMSDefMsg_By_Eway(CString vms_type, short eway_code, LPVOID pDataList_eqt_id, LPVOID pDataList_msg);
	BOOL Modify_VMSDefMsg(CString userid, CString eqt_id, CString def_msg);
};

#endif // !defined(AFX_OIVMSDEFAULTCFG_H__35295AA8_C3E5_4DE0_934A_A6B859FB0923__INCLUDED_)
