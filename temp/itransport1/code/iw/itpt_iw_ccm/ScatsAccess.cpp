// ScatsAccess.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ScatsAccess.cpp
//
// Objective: This class implements the DDE between IW and ScatsAccess
// Author	: Wang Shao Jun
// Created	: May 2003
// Modified : Leong HC		- 11/10/2003
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "ScatsAccess.h"

// ------------------------------------------------------------------------- //
//				   Windows DDE Function
// ------------------------------------------------------------------------- //
HDDEDATA CALLBACK DdeCallback(UINT uType, UINT uFmt, HCONV hconv, HSZ hsz1, 
							  HSZ hsz2, HDDEDATA hdata, DWORD dwData1, DWORD dwData2) 
{ 
	HDDEDATA	retval = NULL; 
	
	switch (uType) 
	{ 
	case XTYP_XACT_COMPLETE:	// Ack from poke message 
		break; 
	case XTYP_DISCONNECT: 
		break; 
	} 
	return retval; 
} 

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CScatsAccess::CScatsAccess()
{
	m_hProcess	= 0L; 
	m_hThread	= 0L; 
}

CScatsAccess::~CScatsAccess()
{

}

// ------------------------------------------------------------------------- //
//				   Initialization and Destruction Functions
// ------------------------------------------------------------------------- //
BOOL CScatsAccess::Init() 
{ 
	int     ret; 
	m_DdeInst	= 0; 
	m_hService	= NULL; 
	m_hTopic	= NULL; 

	if (ret = DdeInitialize(&m_DdeInst, (PFNCALLBACK)DdeCallback, 
		(DWORD) APPCMD_CLIENTONLY, 0L) == DMLERR_NO_ERROR) {
		m_hService = DdeCreateStringHandle(m_DdeInst, "Scats_Access_Service", CP_WINANSI);
		m_hTopic = DdeCreateStringHandle(m_DdeInst, "Scats_Access", CP_WINANSI);
		TRACE("DDE Initialisation complete");
		return TRUE;
	}
	else
		TRACE("DDE Initialisation failure");

	if (ret == DMLERR_DLL_USAGE)		TRACE("DMLERR_DLL_USAGE"); 
	if (ret == DMLERR_INVALIDPARAMETER)	TRACE("DMLERR_INVALIDPARAMETER"); 
	if (ret == DMLERR_SYS_ERROR)		TRACE("DMLERR_SYS_ERROR"); 
	
	return FALSE; 
}

void CScatsAccess::FreeDde() 
{ 
	if (m_hService)	DdeFreeStringHandle(m_DdeInst, m_hService); 
	if (m_hTopic)	DdeFreeStringHandle(m_DdeInst, m_hTopic); 
	DdeUninitialize(m_DdeInst);
} 

BOOL CScatsAccess::DisconnectDdeConnection(WORD nTcs) 
{ 
	HCONV   hConv = NULL;
	CString msg;

	if (m_MapTcsToDdeConHandle.Lookup(nTcs, hConv)) {
		DdeDisconnect(hConv);
		msg.Format("Disconnected %d", nTcs);
		m_MapTcsToDdeConHandle.RemoveKey(nTcs);
	}

	TerminateProcess(m_hProcess, 0);
	return TRUE;
}

BOOL CScatsAccess::DDEShowIntersection(HCONV  hConv, WORD nTcs) 
{ 
	WORD		buff[4];
	CString		msg;
	HDDEDATA	hData;
	
	//send DDE request 
	buff[0] = 0x8001;
	buff[1] = nTcs;
	hData = DdeClientTransaction((BYTE*)buff, 4, hConv, m_hTopic, 
		CF_PRIVATEFIRST+1, XTYP_POKE, 1000, NULL);
	if (hData == 0L) {
		TRACE("DdeClientTransaction failed\n");
		return FALSE;
	}

	TRACE("Select site %d\n", nTcs);
	return TRUE;
}

// ------------------------------------------------------------------------- //
//				   Operation Functions
// ------------------------------------------------------------------------- //
BOOL CScatsAccess::StartScatsAccess()
{
	if (m_hProcess) {
		CloseHandle(m_hProcess);
		CloseHandle(m_hThread);
	}

	STARTUPINFO			startupinfo;
	PROCESS_INFORMATION	proc_info;
	SECURITY_ATTRIBUTES	sec_attrib;

	// Fill up the required information for process start-up
	startupinfo.lpReserved	= 0;
	startupinfo.lpDesktop	= NULL;
	startupinfo.lpTitle		= NULL;
	startupinfo.dwFlags		= STARTF_USESHOWWINDOW;
	startupinfo.wShowWindow	= SW_SHOW;
	startupinfo.cbReserved2 = 0;
	startupinfo.lpReserved2 = NULL;
	startupinfo.cb = sizeof(startupinfo);

	m_ScatsAccessPath.Format("C:\\Program Files\\Scats6\\ScatsAccess\\ScatsAccess.exe");
	m_ScatsAccessCommandLine.Format("");

	sec_attrib.bInheritHandle		= TRUE;
	sec_attrib.lpSecurityDescriptor	= NULL;
	sec_attrib.nLength				= sizeof(sec_attrib);

	char command[200];
	if (m_ScatsAccessCommandLine.GetLength()) {
		if (m_ScatsAccessCommandLine.Find("/nowin") != -1 && 
			m_ScatsAccessCommandLine.Find("/NOWIN") != -1 ) 
			sprintf(command,"%s %s /nowin", m_ScatsAccessPath, m_ScatsAccessCommandLine); 
		else 
			sprintf(command,"%s %s", m_ScatsAccessPath, m_ScatsAccessCommandLine);
	}
	else
		sprintf(command,"%s /nowin",m_ScatsAccessPath);

	BOOL ret = CreateProcess( 
		NULL, 
		command,				// pointer to command line string 
		&sec_attrib,			// process security attributes 
		&sec_attrib,			// thread security attributes 
		TRUE,					// handle inheritance flag 
		NORMAL_PRIORITY_CLASS,	// creation flags 
		NULL,					// pointer to new environment block 
		NULL,					// pointer to current directory name 
		&startupinfo,			// pointer to STARTUPINFO 
		&proc_info				// pointer to PROCESS_INFORMATION 
	);

	m_hProcess	= proc_info.hProcess;
	m_hThread	= proc_info.hThread;
	WaitForSingleObject(m_hProcess, 800);
	return ret;
}

BOOL CScatsAccess::ShowTcsInScatsAccess(WORD nTcs) 
{ 
	HCONV   hConv	= NULL;
	CString msg;
	BOOL    bStartAccess = FALSE;

	m_MapTcsToDdeConHandle.Lookup(nTcs, hConv);
	// Test DDE connection
	if (hConv) {
		// Try to send DDE request
		if (!DDEShowIntersection(hConv, nTcs)) {
			// Failed to send DDE request, try to create connection
			hConv = DdeConnect(m_DdeInst, m_hService, m_hTopic, NULL);
			if (!hConv)	{
				bStartAccess = TRUE;
				hConv = 0L;
			}
			else {
				WaitForSingleObject(m_hProcess, 300);
				DDEShowIntersection(hConv, nTcs);
			}
		}
	}
	else {
		// Try create DDE connection
		hConv = DdeConnect(m_DdeInst, m_hService, m_hTopic, NULL);

		// Failed to connect
		if (!hConv)
			bStartAccess = TRUE;
		else {
			// Add into collection
			m_MapTcsToDdeConHandle[nTcs] = hConv;
			// Connection established, wait
			WaitForSingleObject(m_hProcess, 300);
			// Send request
			DDEShowIntersection(hConv, nTcs);
		}
	}

	if (bStartAccess) {
		// Start ScatsAccess
		if (!StartScatsAccess()) {
			TRACE("Cannot start access");
			return FALSE;
		}
		
		WaitForSingleObject(m_hProcess, 300);
		// Create DDE connection
		hConv = DdeConnect(m_DdeInst, m_hService, m_hTopic, NULL);

		if (hConv) {
			// Add to collection
			m_MapTcsToDdeConHandle[nTcs] = hConv;
			// Wait
			WaitForSingleObject(m_hProcess, 300);
			// Send request
			DDEShowIntersection(hConv, nTcs);
		}
	}
	return TRUE;

//	::PostMessage(HWND_BROADCAST, WM_KEYDOWN, VK_RETURN, 15);
	//keybd_event(13, NULL, KEYEVENTF_KEYUP, NULL);
//	LPINPUT	pInputs;
//	pInputs.type = INPUT_KEYBOARD;
//	pInputs.ki.wVK = 13;
//	SendInput(1, pInputs, sizeof(LPINPUT));
} 

// Temporary Solution to receive an Intersection ID and write to ScatsAccess Config File
void CScatsAccess::StartupInt(long SiteID) 
{
	int		i, nItem;
	char	szTemp[500];
	CString strFilePath;
	CString	strContents, strTemp;
	CString	strHeader, strSite, strBody;
	CArray <CString, CString>	ContentList;
	strFilePath.Format("C:\\Program Files\\Scats6\\ScatsAccess\\ScatsAccess.cfg");

	FILE *fp = fopen(strFilePath, "r");
	if (fp != NULL) {
		while (!feof(fp)) {
			fscanf(fp, "%s", szTemp);
			strContents.Format("%s", szTemp);
			strTemp.Format(strContents.Mid(0, 8));
			if (strTemp.Compare("LASTINTS") == 0) {
				nItem = strContents.GetLength() - 9;
				strHeader.Format(strContents.Left(9));
				strSite.Format("%d,", SiteID);
				strBody.Format(strContents.Right(nItem));
				strContents = strHeader + strSite;
			}
			ContentList.Add(strContents);
		}
		fclose(fp);
	}
	fp = fopen(strFilePath, "w");
	if (fp != NULL) {
		for (i=0; i<ContentList.GetSize(); i++) {
			fprintf(fp, "%s\n", ContentList[i]);
		}
		fclose(fp);
	}
}

// ------------------------------------------------------------------------- //
//				   Error Handling Functions
// ------------------------------------------------------------------------- //
void CScatsAccess::ReadDdeError(int   err) 
{ 
	switch (err) 
	{ 
	case DMLERR_ADVACKTIMEOUT: 
		TRACE("A request for a synchronous advise transaction has timed out. \n"); 
		break; 
	case DMLERR_BUSY: 
		TRACE("The response to the transaction caused the DDE_FBUSY flag to be set. \n"); 
		break; 
	case DMLERR_DATAACKTIMEOUT: 
		TRACE("A request for a synchronous data transaction has timed out. \n"); 
		break; 
	case DMLERR_DLL_NOT_INITIALIZED: 
		TRACE("A DDEML function was called without first calling the DdeInitialize function, or an invalid instance identifier was passed to a DDEML function. \n");
		break; 
	case DMLERR_DLL_USAGE: 
		TRACE("An application initialized as APPCLASS_MONITOR has attempted to perform a dynamic data exchange (DDE) transaction, or an \
			application initialized as APPCMD_CLIENTONLY has attempted to perform \
			server transactions. \n");
		break; 
	case DMLERR_EXECACKTIMEOUT: 
		TRACE("A request for a synchronous execute transaction has timed out. \n"); 
		break; 
	case DMLERR_INVALIDPARAMETER: 
		TRACE("A parameter failed to be validated by the DDEML. Some of the possible causes follow: \n"); 
		break; 
        
	case DMLERR_LOW_MEMORY: 
		TRACE(" A DDEML application has created a prolonged race condition (in which the server application outruns the client), causing large amounts of memory to be consumed. \n");
		break; 
	case DMLERR_MEMORY_ERROR: 
		TRACE("A memory allocation has failed. \n"); 
		break; 
	case DMLERR_NO_CONV_ESTABLISHED: 
		TRACE("A client's attempt to establish a conversation has failed. \n"); 
		break; 
	case DMLERR_NOTPROCESSED: 
		TRACE("A transaction has failed. \n"); 
		break; 
	case DMLERR_POKEACKTIMEOUT: 
		TRACE("A request for a synchronous poke transaction has timed out. \n"); 
		break; 
	case DMLERR_POSTMSG_FAILED: 
		TRACE("An internal call to thePostMessage function has failed. \n"); 
		break; 
	case DMLERR_REENTRANCY: 
		TRACE("An application instance with a synchronous transaction already in progress attempted to initiate another synchronous transaction, or the DdeEnableCallback function was called from within a DDEML callback function. \n");
		break; 
	case DMLERR_SERVER_DIED: 
		TRACE("A server-side transaction was attempted on a conversation terminated by the client, or the server terminated before completing a transaction. ");
		break; 
	case DMLERR_SYS_ERROR: 
		TRACE("An internal error has occurred in the DDEML. \n"); 
		break; 
	case DMLERR_UNADVACKTIMEOUT: 
		TRACE("A request to end an advise transaction has timed out. \n"); 
		break; 
	case DMLERR_UNFOUND_QUEUE_ID: 
		TRACE("An invalid transaction identifier was passed to a DDEML function. Once the application has returned from an XTYP_XACT_COMPLETE callback, the transaction identifier for that callback function is no longer valid. \n");
		break; 
	} 
} 
