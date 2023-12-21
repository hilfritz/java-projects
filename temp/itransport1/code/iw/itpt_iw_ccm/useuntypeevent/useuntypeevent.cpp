// useuntypeevent.cpp : Defines the initialization routines for the DLL.
//

#include "stdafx.h"
#include "useuntypeevent.h"
#include <afxmt.h>
#include <afxtempl.h>



#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif



/////////////////////////////////////////////////////////////////////////////
// CUseuntypeeventApp

BEGIN_MESSAGE_MAP(CUseuntypeeventApp, CWinApp)
	//{{AFX_MSG_MAP(CUseuntypeeventApp)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUseuntypeeventApp construction

CUseuntypeeventApp::CUseuntypeeventApp()
{
	// TODO: add construction code here,
	// Place all significant initialization in InitInstance
}

/////////////////////////////////////////////////////////////////////////////
// The one and only CUseuntypeeventApp object

CUseuntypeeventApp theApp;

const char * _port;
const char * _ip;

CosNotifyChannelAdmin::ProxyPullSupplier_var _supplier;
CosNotifyChannelAdmin::ProxyPullSupplier_var _supplier_pmcs;
CosNotifyChannelAdmin::ProxyPullSupplier_var _supplier_rt;

CORBA::ORB_var orb = NULL;


void init(const char *channel_name, CosNotifyChannelAdmin::ProxyPullSupplier_var &supplier)
{
restart:
  char service[100];
  strcpy(service, "NameService=iioploc://");
  strcat(service, _ip);
  strcat(service,":");
  strcat(service, _port);
  strcat(service, "/NameService");

  char param[100];
  strcpy(param, "-Dvbroker.agent.enableLocator=false");

	try 
	{

	int argc=4;
	char* argv[]={"nouse","-ORBInitRef",service, param};
	if (orb == NULL)
		orb = CORBA::ORB_init(argc, argv);

	CosNaming::Name fullname;

	fullname.length(3);
	fullname[0].id = (const char *) "ITRANSPORT";//project name
	fullname[0].kind = (const char *) "";

	fullname[1].id = (const char *) "EVENT_CHANNEL";//module namev  //OI
	fullname[1].kind = (const char *) "";

	fullname[2].id =  channel_name;//interface name  //iw_oi
	fullname[2].kind = (const char *) "";

	// get service reference
	CosNaming::NamingContext_var rootContext =
		CosNaming::NamingContext::_narrow(orb->resolve_initial_references("NameService"));

	CORBA::Object_var obj = rootContext->resolve(fullname);



	CosNotifyChannelAdmin::EventChannel_var channel
		= CosNotifyChannelAdmin::EventChannel::_narrow(obj);

	
	// get its default consumer admin
	CosNotifyChannelAdmin::ConsumerAdmin_var admin= channel->default_consumer_admin();

	CosNotifyChannelAdmin::ProxyID	proxy_id;

	// create a proxy
	CosNotifyChannelAdmin::ProxySupplier_var proxy
		= admin->obtain_notification_pull_supplier(
			CosNotifyChannelAdmin::ANY_EVENT, proxy_id);

	supplier = CosNotifyChannelAdmin::ProxyPullSupplier::_narrow(proxy);
	supplier->connect_any_pull_consumer(NULL);


	}

	catch (const CORBA::Exception& e) {
		Sleep(1000);
		goto restart;
	}

}
extern "C" _declspec(dllexport) void setNS(const char *ip, const char *port)
{
	_ip = ip;
	_port = port;

	CString str;
	str.Format("IP:%s, Port: %s", _ip, _port);

}


extern "C" _declspec(dllexport) void setORB(CORBA::ORB_var _orb)
{
//	orb = _orb;
}

extern "C" _declspec(dllexport) void StartPMCS()
{
	init("oi_iw_pmcs", _supplier_pmcs);
	
}

extern "C" _declspec(dllexport) void StartRT()
{
	init("oi_iw_rt", _supplier_rt);

}


extern "C" _declspec(dllexport) void Start()
{
	init("oi_iw", _supplier);
}






extern "C" _declspec(dllexport) bool Pull(CORBA::Any_var &data)
{

	CORBA::Any_var temp;

	try{

		if (_supplier != NULL)
		{
			CORBA::Boolean	has_event;
			temp = _supplier->try_pull(has_event);
			if( !has_event )
				temp = _supplier->pull();
						
			if (temp != NULL)
				data=temp._retn();
		}

		return true;

	}
	
	catch(CORBA::Exception& e) {
//		_supplier->disconnect_pull_supplier();
		return false;
	}
}


extern "C" _declspec(dllexport) bool Pull_PMCS(CORBA::Any_var &data)
{

	CORBA::Any_var temp;

	try{
	
		if (_supplier_pmcs != NULL)
		{
			CORBA::Boolean	has_event;
			temp = _supplier_pmcs->try_pull(has_event);
			
			if( !has_event )
				temp = _supplier_pmcs->pull();

			
			if (temp != NULL)
				data=temp._retn();
		}

		return true;

	}
	
	catch(CORBA::Exception& e) {
//		_supplier_pmcs->disconnect_pull_supplier();
		return false;
	}
}


extern "C" _declspec(dllexport) bool Pull_RT(CORBA::Any_var &data)
{

	CORBA::Any_var temp;

	try{
	
		if (_supplier_rt != NULL)
		{
			CORBA::Boolean	has_event;
			temp = _supplier_rt->try_pull(has_event);
			
			if( !has_event )		
				temp = _supplier_rt->pull();
			
			if (temp != NULL)
				data=temp._retn();
		}

		return true;

	}
	
	catch(CORBA::Exception& e) {
//		_supplier_rt->disconnect_pull_supplier();
		return false;
	}
}
