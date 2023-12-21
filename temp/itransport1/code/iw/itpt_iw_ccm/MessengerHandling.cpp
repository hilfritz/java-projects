// MessengerHandling.cpp: implementation of the CMessengerHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "MessengerHandling.h"
#include "MainFrm.h"
#include "MessengerDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CMessengerHandling::CMessengerHandling()
{

}

CMessengerHandling::~CMessengerHandling()
{

}

//////////////////////////////////////////////////////////////////////
// Static methods
//////////////////////////////////////////////////////////////////////

/*static*/ 
bool CMessengerHandling::GetCurrentOnlineUserList(CStringArray& userList)
{
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	
	userList.RemoveAll();
	::itransport::StringSeq_var userListSeq;
	if (pCorbaClient->GetCurrentOnlineUserList(userListSeq))
	{
		for (int i = 0; i < userListSeq->length(); ++i)
		{
			userList.Add((*userListSeq)[i]);
		}
		return true;
	}
	else
		return false;
	
}

/*static*/ 
bool CMessengerHandling::SendMessage(CStringArray& iwList, CString message)
{
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	::itransport::StringSeq_var iwListSeq = new ::itransport::StringSeq();
	iwListSeq->length((::CORBA::ULong)iwList.GetSize());
	for (int i = 0; i < iwList.GetSize(); ++i)
	{
		(*iwListSeq)[i] = iwList[i];
	}

	if (pCorbaClient->SendMessage(pFrame->m_Globe.sCurrentUserID, iwListSeq, message))
		return true;
	else
		return false;
}

/*static*/ 
bool CMessengerHandling::ReceiveMessage(CString fromIw, CString message)
{
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	if (pFrame != NULL)
	{
		pFrame->OpenMessenger();
		if (pFrame->m_pMessengerDlg != NULL)
			pFrame->m_pMessengerDlg->ReceiveMessage(fromIw, message);
		else {
			AfxMessageBox("Failed to open messenger dialog");
			return false;
		}
	}
	else
	{
		AfxMessageBox("Failed to retrieve mainframe pointer");
		return false;
	}

	return true;
}

/*static*/
bool CMessengerHandling::GetLog(long startTime, long endTime, CArray<MessageLog,MessageLog>& logList)
{
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	::itransport::MessengerLogItemSeq_var logSeq = new ::itransport::MessengerLogItemSeq();
	if (pCorbaClient->GetMessengerLog(pFrame->m_Globe.sCurrentUserID, (::CORBA::LongLong)startTime*1000, (::CORBA::LongLong)endTime*1000, logSeq)) {
		logList.RemoveAll();
		for (int i = 0; i < logSeq->length(); ++i)
		{
			MessageLog logItem;
			logItem.timeStamp = (long)((*logSeq)[i].time/1000);
			logItem.fromUser = (*logSeq)[i].fromUser;
			logItem.toUsers = (*logSeq)[i].toUsers;
			logItem.message = (*logSeq)[i].message;
			logList.Add(logItem);
		}
		return true;
	}
	else
		return false;
}
