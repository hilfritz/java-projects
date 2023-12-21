// OIPtzCameraLock.h: interface for the COIPtzCameraLock class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIPTZCAMERALOCK_H__4DD9611B_163F_4CB3_846A_9A2213C5D676__INCLUDED_)
#define AFX_OIPTZCAMERALOCK_H__4DD9611B_163F_4CB3_846A_9A2213C5D676__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "CorbaIwClient.h"


class COIPtzCameraLock  
{
public:
	COIPtzCameraLock();
	virtual ~COIPtzCameraLock();

	CCorbaIwClient *pCorbaClient;

    BOOL GetConfig_PTZLockStatus(LPVOID pDataList);
    BOOL Set_PTZLockStatus(CString userid, CString eqt_id, short lock_stat); //1- lock, 0-unlock
};

#endif // !defined(AFX_OIPTZCAMERALOCK_H__4DD9611B_163F_4CB3_846A_9A2213C5D676__INCLUDED_)
