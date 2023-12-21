// UseUntypedPull.cpp: implementation of the UseUntypedPull class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "UseUntypedPull.h"
#include <PROCESS.H>


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

UseUntypedPull::UseUntypedPull():m_mutex(FALSE, NULL)
{
	pApp = (CIWApp*) AfxGetApp();

	setORB(pApp->orb);
	
	setNS(pApp->sIP,pApp->sPort);

	bLive = true;
}

UseUntypedPull::~UseUntypedPull()
{
	eventQueue.RemoveAll();
}

void UseUntypedPull::WriteToBuffer(itransport::OIEventObject _val) 
{
	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("UseUntypedPull::WriteToBuffer ",_T("Lock Failed."));
	}

	CString str, sDesc;
	try{
		eventQueue.Add(_val);
	}
	catch(...)
	{
		log.InsertExceptionError("UseUntypedPull:: WriteToBuffer ",_T("UnLock Failed."));
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("UseUntypedPull::WriteToBuffer ",_T("UnLock Failed."));
	}
}

void UseUntypedPull::TimerTriggerDispatch()
{
	while (eventQueue.GetSize() > 0)
	{
		itransport::OIEventObject tempObj;
		try
		{
			log.Trace("UseUntypedPull::TimerTriggerDispatch", "start.");
			{
				// lock the code within the scope.
				// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
				CSingleLock sLock(&m_mutex);
				if (!sLock.Lock(5000))
				{
					log.InsertExceptionError("UseUntypedPull::TimerTriggerDispatch ",_T("Lock Failed."));
				}

				tempObj = eventQueue.ElementAt(0);
				eventQueue.RemoveAt(0);
				eventQueue.FreeExtra();

				if (!sLock.Unlock())
				{
					log.InsertExceptionError("UseUntypedPull::TimerTriggerDispatch ",_T("UnLock Failed."));
				}
			}
			
			DispatchMessageQue(tempObj);
			log.TraceFormat("UseUntypedPull::TimerTriggerDispatch", "end. EventNo - [%s]", StringUtil::toString(tempObj.EventNo));
		}
		catch(...)
		{
			CString sTemp;
			sTemp.Format("Event ID: %ld, QueSize: %d", tempObj.EventNo, eventQueue.GetSize());
			log.InsertExceptionError("UseUntypedPull - Loop Failed\t", sTemp);
		}	
	}
}


void UseUntypedPull::DispatchMessageQue(itransport::OIEventObject _val)
{
}

bool UseUntypedPull::pull(CORBA::Any_var &data)
{
	return true;
}

void UseUntypedPull::PullEvent(LPVOID pParam)
{
	UseUntypedPull *pThis = (UseUntypedPull *) pParam;
    

	while(pThis->bLive == true)
	{
	CORBA::Any_var data;

		try
		{
			volatile bool res  = pThis->pull(data);
			
			if (res == false)
			{
			pThis->startService();
		
			}
			
			if (data != NULL)
			{
				itransport::OIEventObject _val;
				itransport::_extract_from_any(data, _val);
				
				pThis->WriteToBuffer(_val);
				
			}
		}
		
		catch(...){
	
		}
	//	Sleep(30);

	}

	_endthread();
	
}

void UseUntypedPull::startService()
{

}

void UseUntypedPull::stopService()
{
	bLive = false;
}


