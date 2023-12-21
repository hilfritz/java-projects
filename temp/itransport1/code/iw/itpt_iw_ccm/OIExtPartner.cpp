// OIExtPartner.cpp: implementation of the COIExtPartner class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIExtPartner.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIExtPartner::COIExtPartner()
{

}

COIExtPartner::~COIExtPartner()
{

}


BOOL COIExtPartner::GetConfig_Recipients(LPVOID pDataList)
{
	::itransport::RecipientStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_Recipients(seqvar) == TRUE) {

		CGlobeVar::ST_Recipient stTmp;
		CArray <CGlobeVar::ST_Recipient, CGlobeVar::ST_Recipient> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_Recipient, CGlobeVar::ST_Recipient> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.sNAME = (*seqvar)[i].NAME ;
			stTmp.sSALUTATION = (*seqvar)[i].SALUTATION;
			stTmp.sORGANIZATION = (*seqvar)[i].ORGANIZATION;
			stTmp.sPGR_NO = (*seqvar)[i].PGR_NO;
			stTmp.sFAX_NO = (*seqvar)[i].FAX_NO;
			stTmp.sPHONE_NO = (*seqvar)[i].PHONE_NO;
			stTmp.sHANDPHONE = (*seqvar)[i].HANDPHONE;
			stTmp.sDESIGNATION = (*seqvar)[i].DESIGNATION;
			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIExtPartner::GetConfig_RecipientGroups(LPVOID pDataList)
{
	::itransport::RecipientGroupStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_RecipientGroups(seqvar) == TRUE) {

		CGlobeVar::ST_RecipientGroup stTmp;
		CArray <CGlobeVar::ST_RecipientGroup, CGlobeVar::ST_RecipientGroup> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_RecipientGroup, CGlobeVar::ST_RecipientGroup> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.sGROUP_ID = (*seqvar)[i].GROUP_ID ;
			stTmp.sGROUP_DESC = (*seqvar)[i].GROUP_DESC;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIExtPartner::GetConfig_RGMappings(LPVOID pDataList)
{
	::itransport::RGMappingStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_RGMappings(seqvar) == TRUE) {

		CGlobeVar::ST_RGMapping stTmp;
		CArray <CGlobeVar::ST_RGMapping, CGlobeVar::ST_RGMapping> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_RGMapping, CGlobeVar::ST_RGMapping> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.sRECIPIENT_NAME = (*seqvar)[i].RECIPIENT_NAME ;
			stTmp.sGROUP_ID = (*seqvar)[i].GROUP_ID;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

