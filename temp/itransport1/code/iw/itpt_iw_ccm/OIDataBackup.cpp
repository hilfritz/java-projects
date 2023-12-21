// OIDataBackup.cpp: implementation of the COIDataBackup class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIDataBackup.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIDataBackup::COIDataBackup()
{

}

COIDataBackup::~COIDataBackup()
{

}


// Configuration: Map 
BOOL COIDataBackup::GetConfig_EmasEquipMapping(LPVOID pDataList)
{
	::itransport::EmasEqtLinkMappingStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_EmasEquipMapping(seqvar) == TRUE) {

		CGlobeVar::ST_EmasEqtLinkMapping stTmp;
		CArray <CGlobeVar::ST_EmasEqtLinkMapping, CGlobeVar::ST_EmasEqtLinkMapping> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_EmasEqtLinkMapping, CGlobeVar::ST_EmasEqtLinkMapping> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.sEQT_ID = (*seqvar)[i].EQT_ID ;
			stTmp.lLINK_ID = (*seqvar)[i].LINK_ID;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIDataBackup::GetConfig_Zone(LPVOID pDataList)
{
	::itransport::ZoneStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_Zone(seqvar) == TRUE) {

		CGlobeVar::ST_Zone stTmp;
		CArray <CGlobeVar::ST_Zone, CGlobeVar::ST_Zone> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_Zone, CGlobeVar::ST_Zone> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.rZONE_ID = (*seqvar)[i].ZONE_ID ;
			stTmp.sZONE_DESC = (*seqvar)[i].ZONE_DESC;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIDataBackup::GetConfig_ZoneCoverage(LPVOID pDataList)
{
	::itransport::ZoneCoverageSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_ZoneCoverage(seqvar) == TRUE) {

		CGlobeVar::ST_ZoneCoverage stTmp;
		CArray <CGlobeVar::ST_ZoneCoverage, CGlobeVar::ST_ZoneCoverage> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_ZoneCoverage, CGlobeVar::ST_ZoneCoverage> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.rCOVERING_ZONE = (*seqvar)[i].COVERING_ZONE ;
			stTmp.rCOVERED_ZONE = (*seqvar)[i].COVERED_ZONE;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIDataBackup::GetConfig_GlideRegion(LPVOID pDataList)
{
	::itransport::RegionStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_GlideRegion(seqvar) == TRUE) {

		CGlobeVar::ST_Region stTmp;
		CArray <CGlobeVar::ST_Region, CGlobeVar::ST_Region> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_Region, CGlobeVar::ST_Region> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.lSITE_ID = (*seqvar)[i].SITE_ID ;
			stTmp.rSS_NO = (*seqvar)[i].SS_NO;
			stTmp.sREGION_NAME = (*seqvar)[i].REGION_NAME;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIDataBackup::GetConfig_SaDetMapping(LPVOID pDataList)
{
	::itransport::GlideSaDetMappingStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_SaDetMapping(seqvar) == TRUE) {

		CGlobeVar::ST_GlideSaDetMapping stTmp;
		CArray <CGlobeVar::ST_GlideSaDetMapping, CGlobeVar::ST_GlideSaDetMapping> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_GlideSaDetMapping, CGlobeVar::ST_GlideSaDetMapping> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.sREGION = (*seqvar)[i].REGION ;
			stTmp.lSITE_ID = (*seqvar)[i].SITE_ID;
			stTmp.rDET_ID = (*seqvar)[i].DET_ID;
			stTmp.rSA = (*seqvar)[i].SA;
			stTmp.lLINK_ID = (*seqvar)[i].LINK_ID;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIDataBackup::GetConfig_FireAreaPlanMapping(LPVOID pDataList)
{
	::itransport::FireAreaPlanMappingSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_FireAreaPlanMapping(seqvar) == TRUE) {

		CGlobeVar::ST_FireAreaPlanMapping stTmp;
		CArray <CGlobeVar::ST_FireAreaPlanMapping, CGlobeVar::ST_FireAreaPlanMapping> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_FireAreaPlanMapping, CGlobeVar::ST_FireAreaPlanMapping> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.rFIREAREA_ID = (*seqvar)[i].FIREAREA_ID ;
			stTmp.sFIRE_PLANT_PLAN = (*seqvar)[i].FIRE_PLANT_PLAN;
			stTmp.sTRAFFIC_FIRE_PLAN = (*seqvar)[i].TRAFFIC_FIRE_PLAN;
			stTmp.sDEACT_VD_PLAN = (*seqvar)[i].DEACT_VD_PLAN ;
			stTmp.sDEACT_PD_PLAN = (*seqvar)[i].DEACT_PD_PLAN;
			stTmp.sDEACT_EME_PLAN = (*seqvar)[i].DEACT_EME_PLAN ;
			stTmp.sDEACT_VENT_PLAN = (*seqvar)[i].DEACT_VENT_PLAN;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


// Configuration: FAX Template
BOOL COIDataBackup::Get_FaxTempl(CString sType, LPVOID pDataList)
{
	::itransport::FaxIrItemStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->Get_FaxTempl(sType, seqvar) == TRUE) {

		CGlobeVar::ST_FaxIrItem stTmp;
		CArray <CGlobeVar::ST_FaxIrItem, CGlobeVar::ST_FaxIrItem> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_FaxIrItem, CGlobeVar::ST_FaxIrItem> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.rDISP_SEQ = (*seqvar)[i].DISP_SEQ ;
			stTmp.sIR_FIELD = (*seqvar)[i].IR_FIELD;
			stTmp.sFIELD_DESC = (*seqvar)[i].FIELD_DESC;
			stTmp.sTEMPL_TYPE = sType;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


