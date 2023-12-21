// CorbaServerDEM.cpp: implementation of the CCorbaServerDEM class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaServerDEM.h"
#include "CorbaServerDEMImpl.h"
#include "Logger.h"
#include "SimPty.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define DS_nameLvl1 "ITRANSPORT"
#define DS_nameLvl2 "SIM"
#define DS_nameLvl3 "dem_sim"
#define DS_namePOA "sim_poa"

CCorbaServerDEMImpl* CCorbaServerDEM::pServant;


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCorbaServerDEM::CCorbaServerDEM()
{
	m_ServerThread=NULL;
	orb = NULL;
	rootContext = NULL;
	myPOA = NULL;
}

CCorbaServerDEM::~CCorbaServerDEM()
{
	if (m_ServerThread != NULL){
		TerminateThread(m_ServerThread->m_hThread, 0); 
		CloseHandle(m_ServerThread->m_hThread);
	
		m_ServerThread = NULL;
	}
}

UINT CCorbaServerDEM::runORB(LPVOID pParameter)
{
	CCorbaServerDEM *pServer = (CCorbaServerDEM *) pParameter;  

	try{
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEM","runORB","Activate ORB, SIM ready to wait for DEM data.....");
		pServer->orb->run();
	}
	catch(...)
	{
		return 0;
	}
	return 0;
}//end runORB


bool CCorbaServerDEM::start()
{
	bool bRes = initORB();
	
	if (bRes == true)
	{
		if (m_ServerThread != NULL)
		{
			if(!(m_ServerThread->ResumeThread()))
			{
				CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","start","Failed in resuming corba server");
				m_ServerThread=NULL;
				return false;
			}
		}

		else
		{
			//13 Run orb
			if(!(m_ServerThread=AfxBeginThread(runORB, this)))
			{
				CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","start","Failed in starting corba server");
				m_ServerThread=NULL;
				return false;
			}
		}
		CLogger::writeLog(CLogger::DBG,"CCorbaServerDEM","start","SIM Corba Server for DEM sucesfully started ...");
		return true;
	}

	else
	{
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","start","SIM Corba Server for DEM failed to start ...");
		return false;
	}
}//end start

void CCorbaServerDEM::stop()
{
	pServant=NULL;

/*	if(!CORBA::is_nil(projectContext))
	{
		try
		{
			projectContext->destroy();
			projectContext=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			cout<<e<<endl;
		}
	}

  */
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

/*	if(!CORBA::is_nil(rootPOA))
	{
		try
		{
			rootPOA->destroy(true,false);//->_release();
			rootPOA=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			cout<<e<<endl;
		}
	}
	*/
	
//_ServerThread->SuspendThread();

//orb->shutdown(0);
//	CLogger::writeLog(CLogger::DBG,"CCorbaServerDEM","stop","Called ...");
	TRACE("[DBG][CCorbaServerDEM][stop] ok\n");
}//stop

bool CCorbaServerDEM::initORB()
{
	CString msg;
	try {
		CString sService="NameService=iioploc://";
		sService +=CSimPty::NS_ADD+":"+CSimPty::NS_PORT+"/"+CSimPty::NAMESERVICE;  //url, port, Naming Service name
		char* cService=_strdup((LPCSTR)sService);

		int argc=7; //number of arguments
		char* argv[]={ "CCorbaServerDEM", 
							"-ORBInitRef",
							cService,
							"-vbroker.agent.enableLocator=false",
							DS_nameLvl1, 
							DS_nameLvl2, 
							DS_nameLvl3};

		//1 Initialize the ORB
		if (orb == NULL){
			orb = CORBA::ORB_init(argc, argv);
		}
		
		//3 Get reference to Naming Service root context
		rootContext = getNamingContext(orb);

		//2, 4, 5, 6 Get reference to root POA and 
		myPOA = createPOA(orb);
	
		//7 Create the servant
		pServant=new CCorbaServerDEMImpl();

		//8 Decide on the ID for the servant, can be any ID
		PortableServer::ObjectId_var id =PortableServer::string_to_ObjectId("demservantid");
		
		//9 Activate the servant with the ID on myPOA
		myPOA->activate_object_with_id(id, pServant);
		
		//12 Assoicate servant with name at the root context
		CosNaming::Name nameProject;
		nameProject.length(1);
		nameProject[0].id = (const char *)(argv[argc-3]);// Level1=ITRANSPORT
		nameProject[0].kind = (const char *) "";		
		
		try
		{	//see if we can resolve the context
			projectContext=CosNaming::NamingContext::_narrow( rootContext->resolve(nameProject));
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
				CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB",CCorbaSIM::handleException(e));
				//CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB","Corba Server rebind_context, Fatal error, program exit.");
				return false;
			}
		}
		
		//Context of the Module
		CosNaming::Name nameSIM;
		nameSIM.length(1);
		nameSIM[0].id = (const char *)(argv[argc-2]);//Level 2=SIM
		nameSIM[0].kind = (const char *) "";
		
		CosNaming::NamingContext_var simContext;
		try
		{
			simContext=CosNaming::NamingContext::_narrow(projectContext->resolve(nameSIM));
		}
		catch(const CosNaming::NamingContext::NotFound& e)
		{
			simContext=projectContext->new_context();
			try
			{
				projectContext->rebind_context(nameSIM,simContext);
			}
			catch(const CORBA::Exception& e)
			{//if there still is some errors, we can do nothing
				CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB",CCorbaSIM::handleException(e));
//				CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB","Corba Server rebind_context, Second Fatal error, program exit.");
				return false;
			}
		}
		
		//11 Associate the servant with the name at the interface context
		CORBA::Object_var reference = myPOA->servant_to_reference(pServant);
		CosNaming::Name nameIntface;
		nameIntface.length(1);
		nameIntface[0].id = (const char *)(argv[argc-1]);//Level 3=dem_sim
		nameIntface[0].kind = (const char *) "";
		
		//12 we just rebind the interface to overrite the old one if any.
		simContext->rebind(nameIntface,reference);
		//10 Activate the POA Manager
		myPOA->the_POAManager()->activate();

		//taki  For Release Memory
		free(cService);
	}	
	catch(const CORBA::Exception& e){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB",CCorbaSIM::handleException(e));
		return false;
	}
	catch(exception& e2){
		msg.Format("Exception: %s",e2.what());
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB",msg);
		return false;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","initORB","Unknown exception");
		return false;
	}	
	return true;	
}//end initORB

CosNaming::NamingContext_ptr CCorbaServerDEM::getNamingContext(const CORBA::ORB_ptr orb)
{
	//3 Get reference to Naming Context root context
	CosNaming::NamingContext_ptr ret=NULL;
	//comment next line if you want it return NULL when failed without re-try.  This will retry till NS ok	
	while(CORBA::is_nil(ret))
	{
	    try{
			ret=CosNaming::NamingContext::_narrow(orb->resolve_initial_references(CSimPty::NAMESERVICE));
		}
		catch(const CORBA::Exception& e) {
			CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","getNamingContext",CCorbaSIM::handleException(e));
			ret=NULL;
		}
		catch(...)
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","getNamingContext","Fail to get Naming Service, try again.");
			ret=NULL;
		}
		if(CORBA::is_nil(ret))
			Sleep(CSimPty::CORBA_RETRY_CYCLE);
	}//while
	return ret;
}//end getNamingContext



PortableServer::POA_ptr CCorbaServerDEM::createPOA(const CORBA::ORB_ptr orb)
{
	try{
		//2 get a reference to the root POA
		PortableServer::POA_var rootPOA = PortableServer::POA::_narrow(orb->resolve_initial_references("RootPOA"));

		//4 Create policies suited for this project	
		CORBA::PolicyList policies;
		policies.length(2);	
		policies[(CORBA::ULong)0] = rootPOA->create_lifespan_policy(PortableServer::PERSISTENT);
		policies[(CORBA::ULong)1] = rootPOA->create_id_assignment_policy(PortableServer::USER_ID); //OUTSTANDING - SIM may not need this

		//5 get the POA Manager
		PortableServer::POAManager_var poa_manager = rootPOA->the_POAManager();

		//6 Create myPOA with the right policies
		return rootPOA->create_POA(DS_namePOA, poa_manager, policies);
	}
	catch(const CORBA::Exception& e) {
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","createPOA",CCorbaSIM::handleException(e));
		throw exception(CCorbaSIM::handleException(e));
		return NULL;
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CCorbaServerDEM","createPOA","Exception at createPOA");
		throw exception("Exception at createPOA");
		return NULL;
	}
}//end createPOA