// UntypedPullCon.h: interface for the CUntypedPullCon class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_UNTYPEDPULLCON_H__B107E97F_FDE4_4222_8DAB_13C97D21E162__INCLUDED_)
#define AFX_UNTYPEDPULLCON_H__B107E97F_FDE4_4222_8DAB_13C97D21E162__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <CosNotifyChannelAdmin_c.hh>
#include <CosNotifyComm_s.hh>
#include <CosNaming_c.hh>
#include <afxmt.h>

class CUntypedPullCon  
{
public:
	void TimerTriggerDispatch();
	void disconnect();
	CUntypedPullCon();
	virtual ~CUntypedPullCon();

private:
	CosNotifyChannelAdmin::ProxyPullSupplier_var _supplier;
	void DispatchMessageQue(itransport::OIEventObject _val);
	VOID WriteToBuffer(itransport::OIEventObject _val);


	//variables
private:
	void Start();
	CIWApp *pApp;
	CMainFrame *pFrame;
	CIWErrorLog log;

	CMutex m_mutex;

};

#endif // !defined(AFX_UNTYPEDPULLCON_H__B107E97F_FDE4_4222_8DAB_13C97D21E162__INCLUDED_)
