// ThreadSafeTime.h: interface for the CThreadSafeTime class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_THREADSAFETIME_H__8031CEDC_01C0_49FD_9C0B_F0BD29618304__INCLUDED_)
#define AFX_THREADSAFETIME_H__8031CEDC_01C0_49FD_9C0B_F0BD29618304__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxmt.h>

class CThreadSafeTime  
{
public:
	CString GetTimeString(CTime cur_time);
	long GetTimeDifference(CTime last_event_time, CTime cur_time);
	CTime  GetCurrentTime();
	CThreadSafeTime();
	virtual ~CThreadSafeTime();

private:
	CMutex m_mutex;
};

#endif // !defined(AFX_THREADSAFETIME_H__8031CEDC_01C0_49FD_9C0B_F0BD29618304__INCLUDED_)
