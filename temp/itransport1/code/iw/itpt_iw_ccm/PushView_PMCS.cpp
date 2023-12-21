// PushView_PMCS.cpp: implementation of the PushView_PMCS class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "MiscHandling.h"
#include "PushView_PMCS.h"
#include <algorithm>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

PushView_PMCS::PushView_PMCS()
{
	setChannelName("oi_iw_pmcs");
	setClassName("PushView_PMCS");
	setPOAName("event_service_poa_pmcs");
}

PushView_PMCS::~PushView_PMCS()
{
}

//WangDa modified for Visinotify enhancement
void PushView_PMCS::DispatchMessageQue(itransport::OIEventObject _val)
{
	if (_val.EventNo == itransport::oim::corba::OIE_IW_Event::PMCS_MEASURE_INFO){
		itransport::String_Array eqt_id;
		itransport::_extract_from_any(_val.Detail,eqt_id);
		CString sMsg;
		sMsg.Format("%d", eqt_id.length());

		typeVec.clear();

		log.Message("PushView_PMCS total received", sMsg);
		for (int i=0;i<eqt_id.length();i++){
			CString eqtID = (CString)eqt_id[i];
			CString eqtType = eqtID.Mid(2,3);

			log.Message("PushView_PMCS", eqtID);

			if (i==0)
			{
				typeVec.push_back(eqtType);

				pApp->pMiscHandling->UpdateEqtInfoGIS(eqtID,"PMCS");
				log.Message("PushView_PMCS update Equipment", eqtID);
			} else {
				if (std::find(typeVec.begin(), typeVec.end(), eqtType) == typeVec.end())
				{
					typeVec.push_back(eqtType);

					pApp->pMiscHandling->UpdateEqtInfoGIS(eqtID,"PMCS");
					log.Message("PushView_PMCS update Equipment", eqtID);
				}
			}
		}

		return;
	}
}
