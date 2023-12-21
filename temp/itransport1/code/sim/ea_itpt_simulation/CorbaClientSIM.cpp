// CorbaClientSIM.cpp: implementation of the CCorbaClientSIM class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaClientSIM.h"
#include "Logger.h"
#include "SimPty.h"
#include "dem_simIDL_c.h"
#include <exception>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define DS_nameLvl1 "ITRANSPORT"
#define DS_nameLvl2 "SIM"
#define DS_nameLvl3 "dem_sim"


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCorbaClientSIM::CCorbaClientSIM()
{
	CLogger::writeLog(CLogger::DBG,"CCorbaClientSIM","constructor","Called ....");
	orb = NULL;
	nCorbaExceptionTime = 0;
}

CCorbaClientSIM::~CCorbaClientSIM()
{
	orb->shutdown(0);
	orb->destroy();
}

BOOL CCorbaClientSIM::start()
{
	CString sService("NameService=iioploc://");
    sService += CSimPty::NS_ADD+":"+CSimPty::NS_PORT+"/"+CSimPty::NAMESERVICE;

	char *pService;//taki = new char[100];
	pService = _strdup((LPCSTR)sService);
	int argc=3; //num of arg
	char* argv[]={"nouse","-ORBInitRef",pService};
	try {

		//1 Initialize the ORB
		if (orb == NULL)
		{
			orb = CORBA::ORB_init(argc, argv);
			CLogger::writeLog(CLogger::DBG,"CCorbaClientSIM","start","Orb init sucesfully ...");
		}

		//2 Get a reference to the Naming Service root_context
		rootContext = CosNaming::NamingContext::_narrow(orb->resolve_initial_references(CSimPty::NAMESERVICE));
		CLogger::writeLog(CLogger::INFO,"CCorbaClientSIM","start","Getting reference to naming service root context ...");

		CosNaming::Name fullname;
		fullname.length(3);
		fullname[0].id		= (const char *) DS_nameLvl1;	//project name=ITRANSPORT
		fullname[0].kind	= (const char *) "";
		fullname[1].id		= (const char *) DS_nameLvl2;			//module name=SIM
		fullname[1].kind	= (const char *) "";
		fullname[2].id		= (const char *) DS_nameLvl3;  //interface name=dem_sim
		fullname[2].kind	= (const char *) "";
		
		p_corbaClient = itransport::sim::demsim::corba::DEM_SIM::_narrow(rootContext->resolve(fullname));
		CLogger::writeLog(CLogger::INFO,"CCorbaClientSIM","start","Locate object through Naming service ...");
	}
	catch(const CORBA::Exception& e) {
		CLogger::writeLog(CLogger::ERR,"CCorbaClientSIM","start",CCorbaSIM::handleException(e));
		p_corbaClient = NULL;
		free(pService);
		return FALSE;
	}
	catch(...) {
		CLogger::writeLog(CLogger::ERR,"CCorbaClientSIM","start","Unknown exception");
		p_corbaClient = NULL;
		free(pService);
		return FALSE;
	}
	free(pService);
	CLogger::writeLog(CLogger::TEST,"CCorbaClientSIM","start","Dummy DEM Corba Client started sucesfully ...");

	return TRUE;
}//end start()

void CCorbaClientSIM::stop()
{
	CLogger::writeLog(CLogger::TEST,"CCorbaClientSIM","stop","Called ");
	if(!CORBA::is_nil(p_corbaClient))
	{
		try
		{
			p_corbaClient=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaClientSIM","stop","Failed to null p_corbaClient");
		}
	}
	//NOT WORKING
/*	if(!CORBA::is_nil(rootContext))
	{
		try
		{
			rootContext->destroy();
			rootContext=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaClientSIM","stop",CCorbaSIM::handleException(e));
		}
	}
	orb->shutdown(0);*/

}//end stop
