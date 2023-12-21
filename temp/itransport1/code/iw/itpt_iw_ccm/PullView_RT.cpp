// PullView_RT.cpp: implementation of the PullView_RT class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PullView_RT.h"
#include "MiscHandling.h"
#include <PROCESS.h>


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

PullView_RT::PullView_RT()
{
	startService();	
	_beginthread(PullEvent, 0,this);


}

PullView_RT::~PullView_RT()
{
}


void PullView_RT::DispatchMessageQue(itransport::OIEventObject _val)
{

		// refresh  GIS 
	 if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::RTATTRIBUTE_INFO_PCM){
		char * eqt_id;
		_val.Detail >>=eqt_id;

//		TRACE("RT Event Channel: ");

		pApp->pMiscHandling->UpdateEqtInfoGIS(eqt_id,"RT");
		return;
		
	}
		
}

void PullView_RT::startService()
{
	log.InsertLog("PullView_RT", "startService", "start");
	StartRT();
	log.InsertLog("PullView_RT", "startService", "end");
   
}

bool PullView_RT::pull(CORBA::Any_var &data)
{
	return Pull_RT(data);
}
