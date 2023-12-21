// OIVmsDefaultCfg.cpp: implementation of the COIVmsDefaultCfg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIVmsDefaultCfg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIVmsDefaultCfg::COIVmsDefaultCfg()
{

}

COIVmsDefaultCfg::~COIVmsDefaultCfg()
{

}


BOOL COIVmsDefaultCfg::Get_VMSDefMsg(CString eqt_id, LPVOID pData)	//tested
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	::CORBA::String_var def_msg;

	if (pCorbaClient->Get_VMSDefMsg(eqt_id, def_msg) == TRUE) {
		CString *sTmp;
		sTmp = (CString *)pData;
		*sTmp = def_msg;
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsDefaultCfg::Get_VMSDefMsg_By_Eway(CString vms_type, short eway_code, LPVOID pDataList_eqt_id, LPVOID pDataList_msg)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	::itransport::StringList_var eqt_id;
	::itransport::StringList_var msg;

	if (vms_type == "TID") vms_type = "VMS";
	if (vms_type == "TSD") vms_type = "ASI";

	int j, k;

	if (pCorbaClient->Get_VMSDefMsg_By_Eway(vms_type, eway_code, eqt_id, msg) == TRUE) {
		CString sTmp;
		CArray <CString, CString> *aTmp_eqt_id;
		CArray <CString, CString> *aTmp_msg;
		aTmp_eqt_id = (CArray <CString, CString> *)pDataList_eqt_id;
		aTmp_msg = (CArray <CString, CString> *)pDataList_msg;

		k = (*eqt_id).length();

		for (j = 0; j < k; j++) {
			sTmp = (*eqt_id)[j];
			aTmp_eqt_id->Add(sTmp);
			sTmp = (*msg)[j];
			aTmp_msg->Add(sTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

	
BOOL COIVmsDefaultCfg::Modify_VMSDefMsg(CString userid, CString eqt_id, CString def_msg)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->Modify_VMSDefMsg(userid, eqt_id, def_msg) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

