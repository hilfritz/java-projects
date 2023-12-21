// CorbaClientIFM.cpp: implementation of the CCorbaClientIFM class.
//
//	created:	2003/10/28
//	lastMod:	28:10:2003   18:21
//	author:		ZhouLiang
//  Date	Version		Changes
//	20040818	0.01	Initial Class
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "CorbaClientIFM.h"
#include "Logger.h"
#include "SimPty.h"
#include "sim_ifmIDL_c.h"
#include <exception>



#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define SI_nameLvl1 "ITRANSPORT"
#define SI_nameLvl2 "IFM"
#define SI_nameLvl3 "sim_ifm"

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
CCorbaClientIFM::CCorbaClientIFM()
{
	orb = NULL;
	nCorbaExceptionTime = 0;
}

CCorbaClientIFM::~CCorbaClientIFM()
{
	orb->shutdown(0);
	orb->destroy();
}

BOOL CCorbaClientIFM::start()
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
		}
		CLogger::writeLog(CLogger::INFO,"CCorbaClientIFM","start","Orb init sucesfully ...");

		//2 Get a reference to the Naming Service root_context
		rootContext = CosNaming::NamingContext::_narrow(orb->resolve_initial_references(CSimPty::NAMESERVICE));
		CLogger::writeLog(CLogger::INFO,"CCorbaClientIFM","start","Getting reference to naming service root context ...");

		CosNaming::Name fullname;
		fullname.length(3);
		fullname[0].id		= (const char *) SI_nameLvl1;	//project name=ITRANSPORT
		fullname[0].kind	= (const char *) "";
		fullname[1].id		= (const char *) SI_nameLvl2;			//module name=IFM
		fullname[1].kind	= (const char *) "";
		fullname[2].id		= (const char *) SI_nameLvl3;  //interface name=sim_ifm
		fullname[2].kind	= (const char *) "";
		
		p_corbaClient = itransport::ifm::ifmintf::corba::SIM_IFM::_narrow(rootContext->resolve(fullname));
		CLogger::writeLog(CLogger::INFO,"CCorbaClientIFM","start","Locate object through Naming service ...");
	}
	catch(const CORBA::Exception& e) {
		CLogger::writeLog(CLogger::ERR,"CCorbaClientIFM","start",CCorbaSIM::handleException(e));
		p_corbaClient = NULL;
		delete pService;
		return FALSE;
	}

	free(pService);
	CLogger::writeLog(CLogger::DBG,"CCorbaClientIFM","start","SIM Corba Client started sucesfully ...");

	return TRUE;
}//end start()

void CCorbaClientIFM::stop()
{
	if(!CORBA::is_nil(p_corbaClient))
	{
		try
		{
			p_corbaClient=NULL;
		}
		catch(const CORBA::Exception& e)
		{
			CLogger::writeLog(CLogger::ERR,"CCorbaClientIFM","stop","Failed to null p_corbaClient");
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
			CLogger::writeLog(CLogger::ERR,"CCorbaClientIFM","stop",CCorbaSIM::handleException(e));
		}
	}
	orb->shutdown(0);*/

}//end stop
