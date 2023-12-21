// OIPtzCameraLock.cpp: implementation of the COIPtzCameraLock class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIPtzCameraLock.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIPtzCameraLock::COIPtzCameraLock()
{

}

COIPtzCameraLock::~COIPtzCameraLock()
{

}


BOOL COIPtzCameraLock::GetConfig_PTZLockStatus(LPVOID pDataList)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	::itransport::StringSeq_var seqvar;

//	int i, iLen;

	if (pCorbaClient->GetConfig_PTZLockStatus(seqvar) == TRUE) {

		CString str;
		CArray <CString, CString> *aTmpList;
		aTmpList = (CArray <CString, CString> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			str = (*seqvar)[i];
			aTmpList->Add(str);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIPtzCameraLock::Set_PTZLockStatus(CString userid, CString eqt_id, short lock_stat) //1- lock, 0-unloc
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	if (pCorbaClient->Set_PTZLockStatus(userid, eqt_id, lock_stat) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

