// Logger.cpp: implementation of the CLogger class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "Simulation.h"
#include "Logger.h"
#include "SimPty.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// File Scope declaration for static const variables
//////////////////////////////////////////////////////////////////////
//Syn with API
const int CLogger::ERR=0;
const int CLogger::WARN=1;
const int CLogger::DBG=2;
const int CLogger::TEST=3;
const int CLogger::INFO=4;

CRITICAL_SECTION CLogger::CriticalSection;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CLogger::CLogger():m_mutex(FALSE,NULL)
{
	//this is never called
	TRACE("CLogger called ...\n\n");
//	InitializeCriticalSection(&CriticalSection);
}

CLogger::~CLogger()
{

}

//////////////////////////////////////////////////////////////////////
// Member Functions
//////////////////////////////////////////////////////////////////////

void CLogger::writeLog(const int logLevel,
					   const CString pkgName,
					   const CString className, 
					   const CString content)
{
	CFile logFile;
	CFileException e;
	CString	strFile, strLogLevel, strMessage;

	try{
		//Check log level
		if(logLevel<=CSimPty::LOG_LEVEL){

			InitializeCriticalSection(&CriticalSection);

			//IMPORTANT - Must protect against multithread accessing this function
			//Only 1 object can log at 1 time
			EnterCriticalSection(&CriticalSection);

			CTime ct = CTime::GetCurrentTime();
			//Get the Log Screen handle
			CSimulationApp *pApp = (CSimulationApp*) AfxGetApp();
			CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

			//Format msg to print
			switch(logLevel){
				case ERR:
					strLogLevel="ERR";
					break;
				case WARN:
					strLogLevel="WRN";
					break;
				case DBG:
					strLogLevel="DBG";
					break;
				case TEST:
					strLogLevel="TST";
					break;
				case INFO:
					strLogLevel="INF";
					break;
			}
			strMessage.Format(" [%s][%s][%s][%s] %s\n",ct.Format("%H:%M:%S"),strLogLevel,pkgName,className,content);
//			TRACE(strMessage); 
			
			//Writing to screen log
			pFrame->WriteToTextArea(strMessage);

			//Writing to Debug window.  IMPORTANT - cannot trace too long, else throw exception
			if(strMessage.GetLength()<500)
				TRACE(strMessage); 
			else{
				TRACE(strMessage.Left(200)+" (Truncated)\n"); 
			}
		
			//Open File.  Catch exception cos PSS sometimes have error opening file
			try{
				strFile.Format("%s%s.txt", CSimPty::FD_LOGFILE,ct.Format("%Y%m%d"));
	//			TRACE(strFile); 
				BOOL isOpenOk=logFile.Open (strFile, CFile::modeCreate | CFile::modeWrite|CFile::modeNoTruncate|CFile::shareDenyNone,&e);
				if(isOpenOk==1){ //Open ok, then continue
					logFile.SeekToEnd();
					//Print to File
					logFile.Write(strMessage,strlen(strMessage));	
					logFile.Close ();
				}
			}
			catch(exception e){
				strMessage.Format("Error Opening Log File: %s",e.what());
				TRACE(strMessage); 
			}
			catch(...){
				strMessage.Format("Error Opening Log File");
				TRACE(strMessage); 
			}
			//IMPORTANT - Must protect against multithread accessing this function
			//Only 1 object can log at 1 time
			LeaveCriticalSection(&CriticalSection);

		}//do only if log level is correct
	}
	catch(exception e){
		strMessage.Format("writeLog(): [%s][%s] %s: %s\n",pkgName,className,content,e.what());
		TRACE(strMessage); 
		LeaveCriticalSection(&CriticalSection);  //Must still leave else will lock process
	}
	catch(...){
		strMessage.Format("writeLog(): [%s][%s] %s\n",pkgName,className,content);
		TRACE(strMessage); 
		LeaveCriticalSection(&CriticalSection);
	}
}//end writeLog

