// UseUntypedPull.h: interface for the UseUntypedPull class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_USEUNTYPEDPULL_H__B0D6F927_92FE_4481_9CEB_4B60DC43ED85__INCLUDED_)
#define AFX_USEUNTYPEDPULL_H__B0D6F927_92FE_4481_9CEB_4B60DC43ED85__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxtempl.h>
#include <afxmt.h>

extern "C" _declspec(dllimport) setORB(CORBA::ORB_var orb);
extern "C" _declspec(dllimport) setNS(const char* ip, const char *port);

class UseUntypedPull  
{
public:
	void TimerTriggerDispatch();
		
	UseUntypedPull();
	virtual ~UseUntypedPull();
	static void PullEvent(LPVOID pParam);


public:
	void stopService();
	virtual void startService();
	virtual bool pull(CORBA::Any_var &data);

	CIWApp *pApp;
	CMainFrame *pFrame;
	CIWErrorLog log;
private:
	CArray<itransport::OIEventObject,itransport::OIEventObject> eventQueue;
	CMutex m_mutex;
private:
	virtual void DispatchMessageQue(itransport::OIEventObject _val);
	virtual void WriteToBuffer(itransport::OIEventObject _val);
	bool bLive;

};

#endif // !defined(AFX_USEUNTYPEDPULL_H__B0D6F927_92FE_4481_9CEB_4B60DC43ED85__INCLUDED_)
