// PullView_PMCS.cpp: implementation of the PullView_PMCS class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PullView_PMCS.h"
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

PullView_PMCS::PullView_PMCS()
{
	startService();

	_beginthread(PullEvent, 0,this);
	
}

PullView_PMCS::~PullView_PMCS()
{
}

//WangDa modified for Visinotify enhancement
void PullView_PMCS::DispatchMessageQue(itransport::OIEventObject _val)
{
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PMCS_MEASURE_INFO){
		itransport::String_Array eqt_id;
		itransport::_extract_from_any(_val.Detail,eqt_id);
		for (int i=0;i<eqt_id.length();i++){
			pApp->pMiscHandling->UpdateEqtInfoGIS(eqt_id[i],"PMCS");
		}
		return;
		
	}
}

void PullView_PMCS::startService()
{
	log.InsertLog("PullView_PMCS", "startService", "start");
	StartPMCS();
	log.InsertLog("PullView_PMCS", "startService", "end");


}


bool PullView_PMCS::pull(CORBA::Any_var &data)
{
	return Pull_PMCS(data);
}
