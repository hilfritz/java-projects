// IWErrorLog.cpp: implementation file
//
// ------------------------------------------------------------------------- //
// File: IWErrorLog.cpp
//
// Objective: Visual C++ CIWErrorLog implementation
// Author	: ST Electronics(Info-Comm)
// Created	: Oct 2003
// Modified : Leong HC,Yinghe
//            Yang xiaobo 01/10/2005
//
// Remarks	: This class implements the error logging function
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "IWErrorLog.h"
#include "Mainfrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static const char* logLvlStr[] = { "No log", "Trace", "Message", "Warning", "Error", "Exception"};

int CIWErrorLog::nCurLogLevel = IW_Message;
CRITICAL_SECTION CIWErrorLog::CriticalSection;
// ------------------------------------------------------------------------- //
//	Constructors/Destructors
// ------------------------------------------------------------------------- //
CIWErrorLog::CIWErrorLog():m_mutex(FALSE, NULL)
{
	bWriteLog = true;
    //	CIWApp *pApp = (CIWApp*) AfxGetApp();
	//sIWPath = pApp->GetCurrentIWPath(); // yxb 20/08/2005
}

CIWErrorLog::~CIWErrorLog()
{
}

// ------------------------------------------------------------------------- //
//	Member Functions
// ------------------------------------------------------------------------- //
BOOL CIWErrorLog::InsertExceptionError(CString strSystem, CString strErrMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Exception))
	{
		InsertLog(_T("Exception"), strSystem, _T("\t")+strErrMsg);
	}

	return	TRUE;
}

//Regardless of the log level, InsertLog will be executed
//Thus only use this method for must-show log such as CCM starting/ending event
BOOL CIWErrorLog::InsertLog(CString sFileName,CString strSystem, CString strErrMsg)
{
	CString	strDirectory, strFile, strMessage;

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	if (pApp == NULL)
	{
		return FALSE;
	}

	CString sIWPath = pApp->m_sIWPath;  //yxb 20/08/2005
	try
	{
		if (IsLogEnabled() == false) // do not write to log file
			return TRUE;

		EnterCriticalSection(&CriticalSection);

		CTime	ct = CTime::GetCurrentTime().GetTime();

		strFile.Format("%s\\LOG\\%s_%04d%02d%02d.log", sIWPath,pApp->wKStnId,
			ct.GetYear(), ct.GetMonth(), ct.GetDay());

		FILE* fp = fopen(strFile, "a+");
		unsigned long threadId = GetCurrentThreadId();
		if (fp != NULL)
		{
			strMessage.Format("%s:|%u|%s|%s|%s\n",ct.Format("%#c"), threadId, sFileName,
				strSystem, strErrMsg);
			fprintf(fp, "%s", strMessage);
			fclose(fp);
		}

		LeaveCriticalSection(&CriticalSection);
	}

	catch(...)
	{
		LeaveCriticalSection(&CriticalSection);
		return FALSE;
	}

	return	TRUE;
}

BOOL CIWErrorLog::InsertIPLog(CString strSystem, CString strErrMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message))
		InsertLog(_T("IP"),strSystem,strErrMsg);
	return	TRUE;
}

BOOL CIWErrorLog::InsertGisCommandLog(CString strSystem, CString strErrMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message))
		InsertLog(_T("GisCommand"), strSystem,strErrMsg);
	return	TRUE;
}

void CIWErrorLog::InsertEquipControl(CString strSystem, CString sCmd)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message))
		InsertLog(_T("EQT_CTL"),strSystem,sCmd);
}

void CIWErrorLog::InsertSysStatus(CString strSystem, CString sCmd)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message))
		InsertLog(_T("SystemStatus"), strSystem, sCmd);
}

BOOL CIWErrorLog::InsertEventChannel(CString sMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message))
		InsertLog(_T("EventChannel"), sMsg, _T(""));
	return TRUE;
}

void CIWErrorLog::Trace(CString strSystem, CString strMsg)
{
	if (nCurLogLevel == IW_Trace){
		InsertLog("Trace", strSystem, strMsg);
	}
}

void CIWErrorLog::TraceFormat(CString strSystem, CString strFormat, ...)
{
	if (nCurLogLevel == IW_Trace){
		CString strMsg;		
		ASSERT(AfxIsValidString(strFormat));
		va_list argList;
		va_start(argList, strFormat);
		strMsg.FormatV(strFormat, argList);
		va_end(argList);
		
		InsertLog("Trace", strSystem, strMsg);
	}
}

void CIWErrorLog::Message(CString strSystem, CString strMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message)){
		InsertLog("Message", strSystem, strMsg);
	}
}

void CIWErrorLog::MessageFormat(CString strSystem, CString strFormat, ...)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Message)){
		CString strMsg;		
		ASSERT(AfxIsValidString(strFormat));
		va_list argList;
		va_start(argList, strFormat);
		strMsg.FormatV(strFormat, argList);
		va_end(argList);
		
		InsertLog("Message", strSystem, strMsg);
	}
}

void CIWErrorLog::Warning(CString strSystem, CString strMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Warning)){
		InsertLog("Warning", strSystem, strMsg);
	}
}

void CIWErrorLog::WarningFormat(CString strSystem, CString strFormat, ...)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Warning)){
		CString strMsg;		
		ASSERT(AfxIsValidString(strFormat));
		va_list argList;
		va_start(argList, strFormat);
		strMsg.FormatV(strFormat, argList);
		va_end(argList);
		
		InsertLog("Warning", strSystem, strMsg);
	}
}

void CIWErrorLog::Error(CString strSystem, CString strMsg)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Error)){
		InsertLog("Error", strSystem, strMsg);
	}
}

void CIWErrorLog::ErrorFormat(CString strSystem, CString strFormat, ...)
{
	if (( nCurLogLevel >= IW_Trace ) && (nCurLogLevel <= IW_Error)){
		CString strMsg;		
		ASSERT(AfxIsValidString(strFormat));
		va_list argList;
		va_start(argList, strFormat);
		strMsg.FormatV(strFormat, argList);
		va_end(argList);
		
		InsertLog("Error", strSystem, strMsg);
	}
}

// If Enabled, then write to log file,
// If disabled, then do not write to log file.

void CIWErrorLog::Enable(bool bFlag)
{
	bWriteLog = bFlag;
}

bool CIWErrorLog::IsLogEnabled()
{
	return bWriteLog;
}

int CIWErrorLog::GetCurrentLogLevel()
{
	return nCurLogLevel;
}

CString CIWErrorLog::GetCurrentLogLevelStr()
{
	return logLvlStr[nCurLogLevel];
}

void CIWErrorLog::SetCurrentLogLevel(int nLevel)
{
	EnterCriticalSection(&CriticalSection);
	nCurLogLevel = nLevel ;
	LeaveCriticalSection(&CriticalSection);
}

void CIWErrorLog::SetCurrentLogLevel(CString sLevel)
{
	EnterCriticalSection(&CriticalSection);
	if (sLevel.CompareNoCase("no log") == 0)
	{
		nCurLogLevel = IW_NO_LOG;
	}
	else if (sLevel.CompareNoCase("trace") == 0)
	{
		nCurLogLevel = IW_Trace;
	}
	else if (sLevel.CompareNoCase("message") == 0)
	{
		nCurLogLevel = IW_Message;
	}
	else if (sLevel.CompareNoCase("warning") == 0)
	{
		nCurLogLevel = IW_Warning;
	}
	else if (sLevel.CompareNoCase("error") == 0)
	{
		nCurLogLevel = IW_Error;
	}
	else if (sLevel.CompareNoCase("exception") == 0)
	{
		nCurLogLevel = IW_Exception;
	}
	LeaveCriticalSection(&CriticalSection);
}

void CIWErrorLog::InitlizeCCMCriticalSection()
{
	InitializeCriticalSection(&CriticalSection);
}
