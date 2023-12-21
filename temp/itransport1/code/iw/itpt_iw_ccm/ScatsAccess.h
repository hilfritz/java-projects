// ScatsAccess.h: interface for the CScatsAccess class.
//
//////////////////////////////////////////////////////////////////////

#if _MSC_VER > 1000
#pragma once
#endif

#include <windows.h>
#include <Ddeml.h>
#include <tchar.h>
#include <afxtempl.h>

HDDEDATA CALLBACK DdeCallback(UINT wType, UINT wFmt, HCONV hConv, HSZ hsz1,
        HSZ hsz2, HDDEDATA hData, DWORD lData1, DWORD lData2);

class CScatsAccess
{
public:
	CScatsAccess();
	virtual ~CScatsAccess();

// Attributes
private:
	HSZ		m_hTopic;
	HSZ		m_hService;
	HANDLE	m_hProcess;
	HANDLE	m_hThread;
	DWORD	m_DdeInst;
	CString	m_ScatsAccessPath;
	CString	m_ScatsAccessCommandLine;
	CMap<int,int,HCONV,HCONV&>	m_MapTcsToDdeConHandle;

// Operations
public:
	void FreeDde();
	void ReadDdeError(int   err);
	void StartupInt(long SiteID);

	BOOL Init();
	BOOL StartScatsAccess();
	BOOL DDEShowIntersection(HCONV  hConv, WORD nTcs);
	BOOL ShowTcsInScatsAccess(WORD nTcs); 
	BOOL DisconnectDdeConnection(WORD nTcs);
};
