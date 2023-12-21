// GlideHandling.cpp: implementation of the CGlideHandling class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "GlideHandling.h"
#include "IWErrorLog.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CGlideHandling::CGlideHandling()
{
	// TSM Data
	/**/
	pApp = (CIWApp *) AfxGetApp();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	GetConfig_GlideSite();

}

CGlideHandling::~CGlideHandling()
{

	CCM_GlideBuffer.RemoveAll();
}

void CGlideHandling::GetConfig_GlideSite()
{
	itransport::GlideSiteStructSeq_var _val;
	BOOL bResult(FALSE);
	
	try{
		
		bResult = pCorbaClient->GetConfig_GlideSite(_val.out());	
		
		if (bResult)
		{
			try{
				CCM_GlideSiteStruct tmpType;
				
				for (::CORBA::ULong i=0; i<_val->length(); i++)
				{
					tmpType.CTRLBOX_ID =  _val[i].CTRLBOX_ID;
					tmpType.NODE_ID = _val[i].NODE_ID;
					tmpType.SITE_ID = _val[i].SITE_ID;
					tmpType.ZONE_ID = _val[i].ZONE_ID;
					CCM_GlideBuffer.Add(tmpType);
				}
			}
			catch(...)
			{
				CIWErrorLog log;
				log.InsertExceptionError(_T(""), "Failed in loading Glide Site data.");
				return;
				
			}
		}
		
	}
	
	catch(...)
	{
		CIWErrorLog log;
		log.InsertExceptionError(_T(""), "Failed in loading Glide Site data.");
		return;
		
	}
	
}




CString CGlideHandling::GetControlBoxNo(CString site_id)
{
	CString sControlBoxNo;
	CString sSITE_ID;

	sSITE_ID = _T("");
	sControlBoxNo = _T("");

	int nSize(-1);

	nSize = CCM_GlideBuffer.GetSize();
	
	for (int i=0; i<nSize; i++)
	{
		sSITE_ID.Format("%d",CCM_GlideBuffer[i].SITE_ID);

		if( sSITE_ID == site_id)
		{
			sControlBoxNo.Format("%d",CCM_GlideBuffer[i].CTRLBOX_ID);
			break;
		}
	}

	return sControlBoxNo;
}




CString CGlideHandling::GetZoneIDBySiteID(long SiteID)
{
	long zone_id(-1);
	int i, nSize;

	nSize =  pApp->pGlideHandling->CCM_GlideBuffer.GetSize();
	for (i=0; i<nSize; i++)	{
		if (pApp->pGlideHandling->CCM_GlideBuffer.ElementAt(i).SITE_ID == SiteID) {
			zone_id = pApp->pGlideHandling->CCM_GlideBuffer.ElementAt(i).ZONE_ID;
			break;
		}
	}

	CString sZone;

	sZone.Format("%d", zone_id);

	return sZone;
//	return CMappingBuffer::GetZoneDesc(zone_id);
}



BYTE CGlideHandling::GetZoneIDByControllerBoxID(long ctrl_boxID)
{
	BYTE zone_id;
	int i, nSize;

	nSize =  CCM_GlideBuffer.GetSize();
	for (i=0; i<nSize; i++)	{
		if (CCM_GlideBuffer.ElementAt(i).CTRLBOX_ID == ctrl_boxID) {
			zone_id = CCM_GlideBuffer.ElementAt(i).ZONE_ID;
			break;
		}
	}
	
	return zone_id;
}




void CGlideHandling::Handle_GlideSitePlanStatus(long site_id,CCM_SitePlan_Status &ccm_site_plan)
{
	itransport::SitePlan_Status_var site_plan_status = new itransport::SitePlan_Status;
//	itransport::SitePlan_Status * site_plan_status;// = new itransport::SitePlan_Status;
	pCorbaClient->Get_SitePlanStatus(site_id,
									 site_plan_status);

	
    ccm_site_plan.SITE_ID		= site_plan_status->SITE_ID;
    ccm_site_plan.SPLIT_PLAN_NO	= site_plan_status->SPLIT_PLAN_NO;
    ccm_site_plan.OFFSET_PLAN_NO= site_plan_status->OFFSET_PLAN_NO;
    ccm_site_plan.LINK_PLAN_NO	= site_plan_status->LINK_PLAN_NO;
    ccm_site_plan.CYCLE_TIME	= site_plan_status->CYCLE_TIME;
    ccm_site_plan.CTL_MODE		= site_plan_status->CTL_MODE;
    ccm_site_plan.SP_LOCKED		= site_plan_status->SP_LOCKED;
    ccm_site_plan.OP_LOCKED		= site_plan_status->OP_LOCKED;
    ccm_site_plan.SS_LOCKS		= site_plan_status->SS_LOCKS;


}

/*ver 6.31 - Glide PP : a new Glide Predefined Plan - Action list*/
void CGlideHandling::GetGlideActionList(CString strRegName)
{
	itransport::StringSeq_var seqvar;
	BOOL bResult(FALSE);
	
	try{
		CIWApp *pApp = (CIWApp *) AfxGetApp(); 
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		CString sUserID = pFrame->m_Globe.sCurrentUserID;

		bResult = pCorbaClient->Get_Glide_Action_List(sUserID, strRegName, seqvar);	
		
		if (bResult)
		{
		   CString str;
		   GlideActionList.RemoveAll();
		   for (int i = 0; i < seqvar->length(); i++) {		
			str = (*seqvar)[i];
			GlideActionList.Add(str);
		   }	
		}
	}catch(...){
			CIWErrorLog log;
			log.InsertExceptionError(_T(""), "Failed in get Glide action list data.");
			return;
		}
		
	
}

/*ver 6.31 - Glide PP : a new Glide Predefined Plan - Commnad list*/
void CGlideHandling::GetGlideCmdList(CString strActionID)
{
	itransport::StringSeq_var seqvar;
	BOOL bResult(FALSE);
	
	try{
		CIWApp *pApp = (CIWApp *) AfxGetApp(); 
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		CString sUserID = pFrame->m_Globe.sCurrentUserID;
		bResult = pCorbaClient->Get_Glide_Command_List(sUserID, strActionID, seqvar);	
		
		if (bResult)
		{
		   CString str;
		   GlideCmdList.RemoveAll();
		   for (int i = 0; i < seqvar->length(); i++) {		
			str = (*seqvar)[i];
			GlideCmdList.Add(str);
		   }	
		}
	}catch(...){
			CIWErrorLog log;
			log.InsertExceptionError(_T(""), "Failed in get Glide Command list data.");
			return;
		}
		
	
}

