#include <errno.h>
#include "cgMutex.h"

/*****************************************************
Cross platform Mutext, works on Windows and Solaris
*****************************************************/
CGMutex::CGMutex()
{
#if defined(WIN32)
	m_hMutex = ::CreateMutex(
		0,
		FALSE,//initiallly not owed
		0);
	if(m_hMutex == 0) 
		throw "CreateMutex() Failed";
	
	m_hevent=CreateEvent(
		NULL,//cannot be inherited
		false,//not manual set
		false,//init no-signaled
		NULL);//no name
	if(m_hevent==0)
		throw "CreateEvent() Failed";
#else
	int status =::pthread_mutex_init(&m_mutex, 0);
	if(0!=status)
		throw "pthread_mutex_init() Failed";

	status=::pthread_cond_init(&m_cond,0);
	if(0!=status)
		throw "pthread_cond_init() Failed";
#endif
}

CGMutex::~CGMutex()
{
#if defined(WIN32)
	::CloseHandle(m_hMutex);
	::CloseHandle(m_hevent);
#else
	::pthread_mutex_destroy(&m_mutex);
	::pthread_cond_destroy(&m_cond);
#endif
}

void CGMutex::lock()
{
#if defined(WIN32)
	DWORD result = ::WaitForSingleObject(m_hMutex, INFINITE);
	if(result == WAIT_FAILED) 
		throw ::GetLastError();
#else
	int status = ::pthread_mutex_lock(&m_mutex);
	if(status != 0) 
		throw "pthread_mutex_lock() Failed";

#endif
}

bool CGMutex::tryLock()
{
#if defined(WIN32)
	DWORD result = ::WaitForSingleObject(m_hMutex, 0);
	switch (result)
	{
	case WAIT_OBJECT_0:
		return true;
	case WAIT_TIMEOUT:
		return false;
	default:
		throw ::GetLastError();
	}
#else
	int status = ::pthread_mutex_trylock(&m_mutex);
	switch(status)
	{
	case 0:
		return true;
	case EBUSY:
		return false;
	default:
		throw "pthread_mutex_trylock() Failed";
	}
#endif
}

void CGMutex::unlock()
{
#if defined(WIN32)
	if(!::ReleaseMutex(m_hMutex))
		throw ::GetLastError();
#else
	int status = ::pthread_mutex_unlock(&m_mutex);
	if(status != 0) 
		throw "pthread_mutex_unlock() Failed";
#endif
}

void CGMutex::wait()
{
#if defined(WIN32)
	//next call will block until m_hevent become signaled
	SignalObjectAndWait(
		m_hMutex,//to signal
		m_hevent,//to wait for
		INFINITE,//forever
		false);//not alertable

	//then block again until mutext got
	WaitForSingleObject(
		m_hMutex,
		INFINITE);
#else
	int status = ::pthread_cond_wait(&m_cond,&m_mutex);
	if(status != 0) 
		throw "pthread_cond_wait() Failed";
#endif
}

void CGMutex::wait(long milli)
{
#if defined(WIN32)
	SignalObjectAndWait(
		m_hMutex,//to signal
		m_hevent,//to wait for
		milli,//time (milli second)
		false);//not alertable
	WaitForSingleObject(
		m_hMutex,
		milli);
#else
	timespec timeout;
	timeout.tv_sec=milli/1000;
	timeout.tv_nsec=(milli% 1000)*1000000;
	int status = ::pthread_cond_timedwait(&m_cond,&m_mutex,&timeout);
	if(status == ETIMEDOUT) 
		throw "pthread_cond_wait Time Out";
	if(status != 0) 
		throw "pthread_cond_wait() Failed";
#endif
}

void CGMutex::notify()
{
#if defined(WIN32)
	int status=SetEvent(m_hevent);
	if(status==0)
		throw "SetEvent() Failed";
#else
	int status = ::pthread_cond_signal(&m_cond);
	if(status != 0) 
		throw "pthread_cond_signal() Failed";
#endif
}

void CGMutex::notifyAll()
{
#if defined(WIN32)
	PulseEvent(m_hevent);
#else
	int status = ::pthread_cond_broadcast(&m_cond);
	if(status != 0) 
		throw "pthread_cond_broadcast() Failed";
#endif
}

/************************************************************
Helper class to use Mutex
************************************************************/
CGSynchronized::CGSynchronized(CGMutex* mutex)
{
	_mutex=mutex;
	_mutex->lock();
}

CGSynchronized::~CGSynchronized()
{
	_mutex->unlock();
	_mutex=NULL;
}

void CGSynchronized::wait()
{
	_mutex->wait();
}
void CGSynchronized::notify()
{
	_mutex->notify();
}
void CGSynchronized::notifyAll()
{
	_mutex->notifyAll();
}

/************************************************************
sleep for a while in both WIN32 and Solaris
*************************************************************/
void cgSleep(int millis)
{
#ifdef WIN32
    Sleep(millis);
#else
	sleep(millis/1000);
#endif
}
