#ifndef __CGMUTEX_H__
#define __CGMUTEX_H__
#if defined(WIN32)
	#define _WIN32_WINNT 0x0400
	#include <Windows.h>
#else
	#include <unistd.h>
	#include <pthread.h>
#endif

class CGMutex {
  public:
    CGMutex(); 
    virtual ~CGMutex();

    virtual void lock();
    virtual bool tryLock();
    virtual void unlock();

	virtual void wait();
	virtual void wait(long milli);
	virtual void notify();
	virtual void notifyAll();
	
  private:
	#if defined(WIN32)
		HANDLE m_hMutex;
		HANDLE m_hevent;
	#else
		pthread_mutex_t m_mutex;
		pthread_cond_t m_cond;
	#endif
};

class CGSynchronized{
  public:
    CGSynchronized(CGMutex* mutext); 
    virtual ~CGSynchronized();

	void wait();
	void notify();
	void notifyAll();
  private:
	CGMutex* _mutex;
};

void cgSleep(int millis);
#endif // __CGMUTEX_H__
