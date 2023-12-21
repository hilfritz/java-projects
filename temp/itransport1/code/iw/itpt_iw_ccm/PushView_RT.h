// PushView_RT.h: interface for the PushView_RT class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PUSHVIEW_RT_H__37238CB8_1C7E_4A1D_90A3_9F3E9F47A4E6__INCLUDED_)
#define AFX_PUSHVIEW_RT_H__37238CB8_1C7E_4A1D_90A3_9F3E9F47A4E6__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "PushViewBase.h"
#include "windows.h"

class PushView_RT : public PushViewBase
{
public:
	PushView_RT();
	virtual ~PushView_RT();

	static UINT UpdateGISThread(LPVOID pParam);

	static SYSTEMTIME previousCheckingTime;
	static SYSTEMTIME currentChecktingTime;
	static CString previousEqtID;
	static CString currentEqtID;
	static int numOfEqtsReceived;
	static bool hasInitChecking;
	static bool hasThreadGISUpdate;
private:
	void DispatchMessageQue(itransport::OIEventObject _val);
	static int GetTimeDifference(const SYSTEMTIME &t1, const SYSTEMTIME &t2);
};

#endif // !defined(AFX_PUSHVIEW_RT_H__37238CB8_1C7E_4A1D_90A3_9F3E9F47A4E6__INCLUDED_)
