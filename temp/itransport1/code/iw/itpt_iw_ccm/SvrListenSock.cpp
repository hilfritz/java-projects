// SvrListenSock.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "SvrListenSock.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSvrListenSock

CSvrListenSock::CSvrListenSock():nConnection(0)
{
}

CSvrListenSock::~CSvrListenSock()
{
}


// Do not edit the following lines, which are needed by ClassWizard.
#if 0
BEGIN_MESSAGE_MAP(CSvrListenSock, CSocket)
	//{{AFX_MSG_MAP(CSvrListenSock)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()
#endif	// 0

/////////////////////////////////////////////////////////////////////////////
// CSvrListenSock member functions

void CSvrListenSock::OnAccept(int nErrorCode) 
{
	nConnection++;
	CString sMsg;
	sMsg.Format("GIS Connection Times: %d", nConnection);
	CIWErrorLog log;
	log.InsertLog(_T("Socket"), _T("CSvrListenSock::OnAccept start"), sMsg);
	CSocket::OnAccept(nErrorCode);
	log.InsertLog(_T("Socket"), _T("CSvrListenSock::OnAccept end"), sMsg);
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	((CMainFrame*)(pApp->m_pMainWnd))->SvrListenSockAccept();
}
