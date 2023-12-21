// CorbaIwServer.cpp: implementation of the CCorbaIwServer class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "IW.h"
#include "CorbaIwServer.h"
#include "CorbaIwServerImpl.h"
#include "Mainfrm.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCorbaIwServer::CCorbaIwServer()
{
	m_ServerThread=NULL;
	orb = NULL;
	rootContext = NULL;
	myPOA = NULL;
}

CCorbaIwServer::~CCorbaIwServer()
{
	if (m_ServerThread!=NULL)
	{
		if(WaitForSingleObject(m_ServerThread->m_hThread, INFINITE) != WAIT_OBJECT_0)
			TerminateThread(m_ServerThread->m_hThread, 0);
	}
}

UINT CCorbaIwServer::InitCorbaServer(LPVOID pParameter)
{
	CIWErrorLog log;
	CCorbaIwServer *pServer = (CCorbaIwServer *) pParameter;

	try{
		pServer->orb->run();
	}
	catch(const CORBA::Exception& e)
	{
		log.InsertExceptionError("CCorbaIwServer::InitCorbaServer", CCorbaIW::handle_exception(e));
	}
	catch(...)
	{
		log.InsertExceptionError("CCorbaIwServer::InitCorbaServer", "exception happened.");
		return 0;
	}

	TRACE("IW Corba Server Process exits" );
	log.InsertLog(_T("iw corba"), _T("CCorbaIwServer::InitCorbaServer()"), _T("IW Corba Server Process exits"));
	return 0;
}

bool CCorbaIwServer::Start()
{
	CIWErrorLog log;

	log.InsertLog(_T("iw corba"), _T("CCorbaIwServer::Start"), _T("InitORB() start"));
	bool bRes = InitORB();
	log.InsertLog(_T("iw corba"), _T("CCorbaIwServer::Start"), _T("InitORB() end"));

	if (bRes == true)
	{
		if (m_ServerThread != NULL)
		{
		}

		else
		{
			if(!(m_ServerThread = AfxBeginThread(InitCorbaServer, this)))
			{
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sMsg = "Failed in starting corba server!";
				ErrorDlg.DoModal();

				m_ServerThread=NULL;
				return false;
			}
		}

		return true;
	}

	else
	{
		return false;
	}
}

void CCorbaIwServer::Stop()
{
	if (m_ServerThread!=NULL)
	{
//		m_ServerThread->SuspendThread();
		//	orb->shutdown(0);
	}

	if(!CORBA::is_nil(rootContext))
	{
		try
		{
			rootContext->destroy();
			rootContext=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			cout<<e<<endl;
		}
	}

	if(!CORBA::is_nil(myPOA))
	{
		try
		{
			myPOA->destroy(true,false);//->_release();
			myPOA=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			cout<<e<<endl;
		}
	}
}

bool CCorbaIwServer::InitORB()
{
	CString sService("NameService=iioploc://");
	CString sServer;
	sServer = "oi_";

	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	sServer = sServer+pIWApp->wKStnId;
	sService = sService + pIWApp->sIP+":"+pIWApp->sPort+"/NameService";

	char *server_name = new char[sServer.GetLength()+1]; // = new char[50];   //yxb 20/08/2005 memory leak
	char *pService = new char[sService.GetLength()+1]; // = new char[100];

	CORBA::PolicyList policies;
	PortableServer::POA_var rootPOA;
	strcpy(pService,(LPCSTR)sService);
	strcpy(server_name, (LPCSTR)sServer);
	PortableServer::POAManager_var poa_manager;

	int argc=7;
	char* argv[]={ "CCorbaIwServer",
		"-ORBInitRef",
		pService,
		"-vbroker.agent.enableLocator=false",
		"ITRANSPORT","IW",server_name//"oi_cc0"
	};
	try
	{
		if (orb == NULL)
		{
			orb = pIWApp->orb;
		}

		rootContext = getNamingContext(orb);
		// Create myPOA with the right policies
		myPOA = createPOA(orb);

		// Create the servant
		CCorbaIwServerImpl* Servant=new CCorbaIwServerImpl();

		// Decide on the ID for the servant
		PortableServer::ObjectId_var id =
			PortableServer::string_to_ObjectId("zl");//can be any id

		// Activate the servant with the ID on myPOA
		myPOA->activate_object_with_id(id, Servant);

		//context of the project
		CosNaming::Name nameProject;
		nameProject.length(1);
		nameProject[0].id = (const char *)(argv[argc-3]);//("itransport");
		nameProject[0].kind = (const char *) "";

		try
		{
			//see if we can resolve the context
			projectContext=CosNaming::NamingContext::_narrow(
				rootContext->resolve(nameProject));
		}
		catch(const CosNaming::NamingContext::NotFound& e)
		{
			//if not, we create a new one
			projectContext=rootContext->new_context();
			try
			{
				//and then bind it
				rootContext->rebind_context(nameProject,projectContext);
			}
			catch(const CORBA::Exception& e)
			{
				CIWErrorLog ErrorLog;
				ErrorLog.InsertExceptionError("Corba Server rebind_context","Fatal error, program exit");
				return false;
			}
		}

		//context of the IW
		CosNaming::Name nameIW;
		nameIW.length(1);
		nameIW[0].id = (const char *)(argv[argc-2]);//("IW");
		nameIW[0].kind = (const char *) "";

		CosNaming::NamingContext_var iwContext;
		try
		{
			iwContext=CosNaming::NamingContext::_narrow(projectContext->resolve(nameIW));
		}
		catch(const CosNaming::NamingContext::NotFound& e)
		{
			iwContext=projectContext->new_context();
			try
			{
				projectContext->rebind_context(nameIW,iwContext);
			}
			catch(const CORBA::Exception& e)
			{
				//if there still is some errors, we can do nothing
				CIWErrorLog ErrorLog;
				ErrorLog.InsertExceptionError("Corba Server rebind_context","Second Fatal error, program exit");
				return false;
			}
		}

		// Associate the servant with the name at the OI_IW context
		CORBA::Object_var reference = myPOA->servant_to_reference(Servant);
		CosNaming::Name nameIntface;
		nameIntface.length(1);
		nameIntface[0].id = (const char *)(argv[argc-1]);//("oi_iw");
		nameIntface[0].kind = (const char *) "";

		//we just rebind the interface to overrite the old one if any.
		iwContext->rebind(nameIntface,reference);
		// Activate the POA Manager
//		poa_manager->activate();
		myPOA->the_POAManager()->activate();

		// Wait for incoming requests
	}

	catch(const CORBA::Exception& e)
	{
		//		CIWErrorLog ErrorLog;
		//		ErrorLog.InsertExceptionError("Corba Server ready",CCorbaIW::handle_exception(e));
		delete [] server_name;
		delete [] pService;

		return false;
	}

	delete [] server_name;
    delete [] pService;
    //free(server_name);
	//free(pService);

	return true;
}

CosNaming::NamingContext_ptr CCorbaIwServer::getNamingContext(const CORBA::ORB_ptr orb)
{
	CosNaming::NamingContext_ptr ret=NULL;
	//comment next line if you want it return NULL when failed without re-try
	while(CORBA::is_nil(ret))
	{
	    try{
			//CORBA::Object_ptr obj=orb->resolve_initial_references("NameService");
			//return CosNaming::NamingContext::_narrow(obj);
			ret=CosNaming::NamingContext::_narrow(
				orb->resolve_initial_references("NameService"));
		}
		catch(const CORBA::Exception& e) {
			//cout<<e<<endl;
			printf("Get Naming Service Failed, Try Again\n");
			ret=NULL;
		}
		catch(...)
		{
			printf("Get Naming Service Failed, Try Again\n");
			ret=NULL;
		}
		if(CORBA::is_nil(ret))
			Sleep(3000);
	}//while
	return ret;
}

PortableServer::POA_ptr CCorbaIwServer::createPOA(const CORBA::ORB_ptr orb)
{
   // get a reference to the root POA
    PortableServer::POA_var rootPOA = PortableServer::POA::_narrow(
		orb->resolve_initial_references("RootPOA"));

    CORBA::PolicyList policies;
	policies.length(2);

	policies[(CORBA::ULong)0] =
		rootPOA->create_lifespan_policy(PortableServer::TRANSIENT);//::PERSISTENT);
	policies[(CORBA::ULong)1] =
		rootPOA->create_id_assignment_policy(PortableServer::USER_ID);
    // get the POA Manager
    PortableServer::POAManager_var poa_manager = rootPOA->the_POAManager();

    // Create myPOA with the right policies
    return rootPOA->create_POA("IW_OIE_interface_poa", poa_manager, policies);
}

DWORD WINAPI OrbRunFunc(LPVOID pvoid)
{
	CORBA::ORB_ptr orb=(CORBA::ORB_ptr)pvoid;
	try
	{
		orb->run();
	}
	catch(const CORBA::Exception& e)
	{
		cout<<e<<endl;
	}
	catch(...)
	{
	}
	return NULL;
}

void CCorbaIwServer::SetDuplicateAlarm(itransport::UMH_Dup_Alarm _alarm)
{
	dup_alarm = _alarm;
}

itransport::UMH_Dup_Alarm CCorbaIwServer::GetDuplicateAlarm()
{
	return dup_alarm;
}

itransport::UMH_Dup_Alarm_List CCorbaIwServer::GetDuplicateAlarmList()
{
	return dup_alarm_list;
}
void CCorbaIwServer::SetDuplicateAlarmList(itransport::UMH_Dup_Alarm_List _alarm_list)
{
	dup_alarm_list = _alarm_list;
}
