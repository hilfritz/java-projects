// IWErrorLog.h: class for implementing error logging function
//
//////////////////////////////////////////////////////////////////////

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <afxmt.h>

#define MAX_DIRECTORYNAME 1024
enum LEVEL {
	IW_NO_LOG    = 0,
	IW_Trace,
	IW_Message,
	IW_Warning,
	IW_Error,
	IW_Exception
};

class CIWErrorLog
{
public:
	CIWErrorLog();
	virtual ~CIWErrorLog();

	static void SetCurrentLogLevel(CString sLevel);
	static void SetCurrentLogLevel(int nLevel);
	static int GetCurrentLogLevel();
	static CString GetCurrentLogLevelStr();
	void Enable(bool bFlag);
	BOOL InsertEventChannel(CString sMsg);
	void InsertSysStatus(CString strSystem, CString sCmd);
	void InsertEquipControl(CString strSystem, CString sCmd);

	void Trace(CString strSystem, CString strMsg);
	void Message(CString strSystem, CString strMsg);
	void Warning(CString strSystem, CString strMsg);
	void Error(CString strSystem, CString strMsg);

	void TraceFormat(CString strSystem, CString strFormat, ...);
	void MessageFormat(CString strSystem, CString strFormat, ...);
	void WarningFormat(CString strSystem, CString strFormat, ...);
	void ErrorFormat(CString strSystem, CString strFormat, ...);

	BOOL InsertExceptionError(CString strSystem, CString strErrMsg);
	BOOL InsertLog(CString sFileName, CString strSystem, CString strErrMsg);
	BOOL InsertIPLog(CString strSystem, CString strErrMsg);
	BOOL InsertGisCommandLog(CString strSystem, CString strErrMsg);

	static  void InitlizeCCMCriticalSection();
private:
	static int nCurLogLevel;
   
	bool IsLogEnabled();
	bool bWriteLog;
	CMutex	m_mutex;
	static CRITICAL_SECTION CriticalSection; 
};
