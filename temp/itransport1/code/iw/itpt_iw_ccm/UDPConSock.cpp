// UDPConSock.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UDPConSock.h"
#include "MainFrm.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CUDPConSock

CUDPConSock::CUDPConSock()
{
	nOnce = 0;
}

CUDPConSock::~CUDPConSock()
{
}

// Do not edit the following lines, which are needed by ClassWizard.
#if 0
BEGIN_MESSAGE_MAP(CUDPConSock, CAsyncSocket)
	//{{AFX_MSG_MAP(CUDPConSock)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()
#endif	// 0

/////////////////////////////////////////////////////////////////////////////
// CUDPConSock member functions

void CUDPConSock::OnReceive(int nErrorCode)
{
	Log.Trace("CUDPConSock::OnReceive()", "starts");
	static int i=0;

	i++;

	BYTE buff[4096];
	int nRead;
	nRead = Receive(buff, 4096);

	switch (nRead)
	{
		case 0:
			Close();
			break;
		case SOCKET_ERROR:
			if (GetLastError() != WSAEWOULDBLOCK)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Error occurred in receiving UDP message";
				Dlg.DoModal();
				Close();
			}
			break;
		default:
			buff[nRead] = 0; //terminate the string
			DecodeMsg(buff) ;
			// if (szTemp.CompareNoCase("bye") == 0 )  //  ShutDown();
	}
	// TODO: Add your specialized code here and/or call the base class

	CAsyncSocket::OnReceive(nErrorCode);
	Log.Trace("CUDPConSock::OnReceive()", "ends");
}

void CUDPConSock::DecodeMsg(BYTE * pBuffer)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	CString sMsg;

	if (pFrame == NULL)
		return;

	BYTE pHigher = pBuffer[0];
	BYTE pLower  = pBuffer[1];

	int nPort = pHigher;
	nPort = nPort << 8 | pLower;

	BYTE IP_Addr1, IP_Addr2, IP_Addr3, IP_Addr4;
	IP_Addr1 = pBuffer[2];
	IP_Addr2 = pBuffer[3];
	IP_Addr3 = pBuffer[4];
	IP_Addr4 = pBuffer[5];

	CString sIP_Addr;
	sIP_Addr.Format("%d.%d.%d.%d", IP_Addr1, IP_Addr2, IP_Addr3, IP_Addr4);

	pFrame->bReceivedPort = false;
	nOnce++;

	pApp->sIP = sIP_Addr;
	pApp->sPort.Format("%d", nPort);
	pFrame->m_namingServerIp = pApp->sIP;
	pFrame->m_namingServerPort = pApp->sPort;

	if (nOnce >= 1)
	{
		CIWErrorLog LOG;
		sMsg.Format("CUDPConSock::DecodeMsg() UDP IP: %s, port: %s",pApp->sIP, pApp->sPort);
		LOG.InsertLog(_T(""), sMsg, _T(""));
		nOnce = 1;
	}

	CAsyncSocket::Close();
}
