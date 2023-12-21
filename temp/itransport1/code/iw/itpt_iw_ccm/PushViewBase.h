// PushViewBase.h: interface for the PushViewBase class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PUSHVIEWBASE_H__81AE3BE3_9BC8_49D8_B58B_4C1E503C2E8E__INCLUDED_)
#define AFX_PUSHVIEWBASE_H__81AE3BE3_9BC8_49D8_B58B_4C1E503C2E8E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "corba.h"
#include "CosEventComm_s.hh"
#include "CosEventChannelAdmin_c.hh"
#include "vport.h"
#include "CosNaming_c.hh"
#include <afxmt.h>
#include "IWErrorLog.h"

#define NUMTHREADS 4 
USE_STD_NS


class PushViewBase : public POA_CosEventComm::PushConsumer  
{
public:
	int TimerTriggerDispatch();
	virtual void DispatchMessageQue(itransport::OIEventObject _val);

	void setClassName(char *_name);
	void setChannelName(char * _name);
	void setPOAName(char *_name);
	void Shutdown();				//WangDa modified for WVT version

	void push(const CORBA::Any& data) ;
	void disconnect_push_consumer();


	PushViewBase();
	virtual ~PushViewBase();
private:

	BOOL Start(bool isReInitChannel);
	bool InitialORB();

	bool m_deactivate_object;
    bool m_ChannelInit; 
 
public:
	void startService(bool isReInitChannel);

	CMutex m_mutex;
	CIWErrorLog log;
	CIWApp *pApp;

private:
	void WriteToBuffer(itransport::OIEventObject _val);
private:
	char* poa_name;
	char * channel_name;
	char * class_name;

	bool m_bInitialORB;

	CArray<itransport::OIEventObject,itransport::OIEventObject> eventQueue;

private:
	CORBA::ORB_var orb;
	CORBA::Object_var obj;
	CosNaming::NamingContext_var rootContext;
	PortableServer::POA_var rootPOA;
	CORBA::PolicyList policies;
	PortableServer::POAManager_var poa_manager;
	PortableServer::POA_var serverPOA;
	CosEventChannelAdmin::ProxyPushSupplier_var pushSupplier;
	PortableServer::ObjectId_var objId;

};

#endif // !defined(AFX_PUSHVIEWBASE_H__81AE3BE3_9BC8_49D8_B58B_4C1E503C2E8E__INCLUDED_)
