// MessengerHandling.h: interface for the CMessengerHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_MESSENGERHANDLING_H__9019EF58_0B90_4764_9481_94B89BAD5387__INCLUDED_)
#define AFX_MESSENGERHANDLING_H__9019EF58_0B90_4764_9481_94B89BAD5387__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

struct MessageLog
{
	long timeStamp;
	CString fromUser;
	CString toUsers;
	CString message;
	CString toString() {
	}
};

class CMessengerHandling  
{
public:
	CMessengerHandling();
	virtual ~CMessengerHandling();

	static bool GetCurrentOnlineUserList(CStringArray& userList);
	static bool SendMessage(CStringArray& userList, CString message);
	static bool ReceiveMessage(CString fromUser, CString message);
	static bool GetLog(long startTime, long endTime, CArray<MessageLog,MessageLog>& logList);
};

#endif // !defined(AFX_MESSENGERHANDLING_H__9019EF58_0B90_4764_9481_94B89BAD5387__INCLUDED_)
