// Logger.h: interface for the CLogger class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_LOGGER_H__0903DAE9_699D_4223_9364_F451D006C635__INCLUDED_)
#define AFX_LOGGER_H__0903DAE9_699D_4223_9364_F451D006C635__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxmt.h>  //for CMutex

/**
 * <p>Title: CLogger/p>
 * <p>Description: Control class to do message logging</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050905		6.0				Sim Ho		Debugging after FF, Include CMutex for synchronisation across threads
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CLogger  
{
public:
	CLogger();
	virtual ~CLogger();

	//For different log levels
	static const int ERR;
	static const int WARN;
	static const int DBG;
	static const int TEST;
	static const int INFO;

	static void writeLog(const int logLevel, const CString className,const CString methodName, const CString content);

private:
	CMutex m_mutex;
	static CRITICAL_SECTION CriticalSection;
};

#endif // !defined(AFX_LOGGER_H__0903DAE9_699D_4223_9364_F451D006C635__INCLUDED_)
