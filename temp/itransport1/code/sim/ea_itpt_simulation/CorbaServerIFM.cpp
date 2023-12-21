// CorbaServerIFM.cpp: implementation of the CCorbaServerIFM class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaServerIFM.h"
#include "CorbaServerIFMImpl.h"
#include "Logger.h"
#include "SimPty.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define IS_nameLvl1 "ITRANSPORT"
#define IS_nameLvl2 "SIM"
#define IS_nameLvl3 "ifm_sim"
#define IS_namePOA "sim_poa"


//////////////////////////////////////////////////////////////////////
// Static 
//////////////////////////////////////////////////////////////////////
CCorbaServerIFMImpl* CCorbaServerIFM::pServant;


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CCorbaServerIFM::CCorbaServerIFM()
{
	m_ServerThread=NULL;
	orb = NULL;
	rootContext = NULL;
	myPOA = NULL;
}

CCorbaServerIFM::~CCorbaServerIFM()
{
//	TRACE("dstroy called\n");
	if (m_ServerThread != NULL){
		TerminateThread(m_ServerThread->m_hThread, 0); 
		CloseHandle(m_ServerThread->m_hThread);
	
		m_ServerThread = NULL;
		//IMPORTANT - cannot do this exception thrown
//		if(pServant!=NULL){
//			delete pServant;
//		}
	}
}

UINT CCorbaServerIFM::runORB(LPVOID pParameter)
{
	CCorbaServerIFM *pServer = (CCorbaServerIFM *) pParameter;  

	try{
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFM","runORB","Activate ORB, SIM ready to wait for IFM requests.....");
		pServer->orb->run();
	}
	catch(...)
	{
		return 0;
	}
	return 0;
}//end runORB


bool CCorbaServerIFM::start()
{
	bool bRes = initORB();
	
	if (bRes == true)
	{
		if (m_ServerThread != NULL)
		{
			if(!(m_ServerThread->ResumeThread()))
			{
				CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","start","Failed in resuming corba server");
				m_ServerThread=NULL;
				return false;
			}
		}

		else
		{
			//13 Run orb
			if(!(m_ServerThread=AfxBeginThread(runORB, this)))
			{
				CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","start","Failed in starting corba server");
				m_ServerThread=NULL;
				return false;
			}
		}
		CLogger::writeLog(CLogger::DBG,"CCorbaServerIFM","start","SIM Corba Server for IFM sucesfully started ...");
		return true;
	}

	else
	{
		CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","start","SIM Corba Server for IFM failed to start ...");
		return false;
	}
}//end start


void CCorbaServerIFM::stop()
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

	TRACE("[DBG][CCorbaServerIFM][stop] ok\n");
}//stop

bool CCorbaServerIFM::initORB()
{
	CString msg;
	try {
		CString sService("NameService=iioploc://");
		sService +=CSimPty::NS_ADD+":"+CSimPty::NS_PORT+"/"+CSimPty::NAMESERVICE;  //url, port, Naming Service name
		char* cService=_strdup((LPCSTR)sService);

		CLogger::writeLog(CLogger::INFO,"CCorbaServerTEM","111_GetNamingService",sService);

		int argc=7; //number of arguments
		char* argv[]={ "CCorbaServerIFM", 
							"-ORBInitRef",
							cService,
							"-vbroker.agent.enableLocator=false",
							IS_nameLvl1, 
							IS_nameLvl2, 
							IS_nameLvl3};
		//1 Initialize the ORB
		if (orb == NULL)
		{
			orb = CORBA::ORB_init(argc, argv);
			msg.Format("Init orb at %s ...",argv[2]);
			CLogger::writeLog(CLogger::INFO,"CCorbaServerIFM","initORB",msg);
		}
		
		//3 Get reference to Naming Service root context
		rootContext = getNamingContext(orb);

		//2, 4, 5, 6 Get reference to root POA and 
		myPOA = createPOA(orb);
	
		//7 Create the servant
		pServant=new CCorbaServerIFMImpl();
		
		//8 Decide on the ID for the servant, can be any ID
		PortableServer::ObjectId_var id =PortableServer::string_to_ObjectId("ifmservantid");
		
		//9 Activate the servant with the ID on myPOA
		myPOA->activate_object_with_id(id, pServant);
		CLogger::writeLog(CLogger::INFO,"CCorbaServerIFM","initORB","Create servant, activate servant on myPOA...");
		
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
				CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","initORB","Corba Server rebind_context, Fatal error, program exit.");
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
				CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","initORB","Corba Server rebind_context, Second Fatal error, program exit.");
				return false;
			}
		}
		
		//11 Associate the servant with the name at the interface context
		CORBA::Object_var reference = myPOA->servant_to_reference(pServant);
		CosNaming::Name nameIntface;
		nameIntface.length(1);
		nameIntface[0].id = (const char *)(argv[argc-1]);//Level 3=ifm_sim
		nameIntface[0].kind = (const char *) "";
		
		//12 we just rebind the interface to overrite the old one if any.
		simContext->rebind(nameIntface,reference);
		//10 Activate the POA Manager
		myPOA->the_POAManager()->activate();
		//taki For release memory
		free(cService);
	}
	catch(const CORBA::Exception& e)
	{
		CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","initORB",CCorbaSIM::handleException(e));
		return false;
	}	
	return true;	
}//end initORB

CosNaming::NamingContext_ptr CCorbaServerIFM::getNamingContext(const CORBA::ORB_ptr orb)
{
	CString msg;
	//3 Get reference to Naming Context root context
	CosNaming::NamingContext_ptr ret=NULL;
	//comment next line if you want it return NULL when failed without re-try	
	while(CORBA::is_nil(ret))
	{
	    try{
			ret=CosNaming::NamingContext::_narrow(orb->resolve_initial_references(CSimPty::NAMESERVICE));
		}
		catch(const CORBA::Exception& e) {
			CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","getNamingContext",CCorbaSIM::handleException(e));
			ret=NULL;
		}
		catch(...)
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaServerIFM","getNamingContext","Fail to get Naming Service, try again.");
			ret=NULL;
		}
		if(CORBA::is_nil(ret))
			Sleep(CSimPty::CORBA_RETRY_CYCLE);
	}//while
	return ret;
}//end getNamingContext

PortableServer::POA_ptr CCorbaServerIFM::createPOA(const CORBA::ORB_ptr orb)
{
	CString msg;
	//2 get a reference to the root POA
    PortableServer::POA_var rootPOA = PortableServer::POA::_narrow(orb->resolve_initial_references("RootPOA"));

	//4 Create policies suited for this project	
    CORBA::PolicyList policies;
	policies.length(2);	
	policies[(CORBA::ULong)0] = rootPOA->create_lifespan_policy(PortableServer::PERSISTENT);
	policies[(CORBA::ULong)1] = rootPOA->create_id_assignment_policy(PortableServer::USER_ID); //OUTSTANDING - SIM may not need this

    //5 get the POA Manager
    PortableServer::POAManager_var poa_manager = rootPOA->the_POAManager();

	msg.Format("Get root POA, create policies, get POA Manager...");
	CLogger::writeLog(CLogger::INFO,"CCorbaServerIFM","createPOA",msg);

    //6 Create myPOA with the right policies
	return rootPOA->create_POA(IS_namePOA, poa_manager, policies);
}

