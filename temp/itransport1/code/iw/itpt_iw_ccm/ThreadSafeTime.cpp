// ThreadSafeTime.cpp: implementation of the CThreadSafeTime class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "ThreadSafeTime.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CThreadSafeTime::CThreadSafeTime():m_mutex(FALSE, NULL)
{

}

CThreadSafeTime::~CThreadSafeTime()
{

}

CTime CThreadSafeTime::GetCurrentTime()
{
	CIWErrorLog log;

	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CThreadSafeTime::GetCurrentTime ",_T("Lock Failed."));
	}

	CTime cur_time = CTime::GetCurrentTime();

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CThreadSafeTime::GetCurrentTime ",_T("UnLock Failed."));
	}

	return cur_time; 
}

long CThreadSafeTime::GetTimeDifference(CTime last_event_time, CTime cur_time)
{
	CIWErrorLog log;

	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CThreadSafeTime::GetTimeDifference ",_T("Lock Failed."));
	}

	CTimeSpan ts = cur_time - last_event_time;
	long diff_secnds = ts.GetTotalSeconds();

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CThreadSafeTime::GetTimeDifference ",_T("UnLock Failed."));
	}

	return diff_secnds;
}


CString CThreadSafeTime::GetTimeString(CTime cur_time)
{
	CIWErrorLog log;

	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CThreadSafeTime::GetTimeString ",_T("Lock Failed."));
	}

	CString sVal = cur_time.Format("%Y, %B %d, %H:%M:%S");

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CThreadSafeTime::GetTimeString ",_T("UnLock Failed."));
	}

	return sVal;
}
