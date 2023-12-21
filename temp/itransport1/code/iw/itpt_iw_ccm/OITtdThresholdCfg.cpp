// OITtdThresholdCfg.cpp: implementation of the COITtdThresholdCfg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OITtdThresholdCfg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COITtdThresholdCfg::COITtdThresholdCfg()
{

}

COITtdThresholdCfg::~COITtdThresholdCfg()
{

}

BOOL COITtdThresholdCfg::GetConfig_TTDThreshold(LPVOID pDataList) 
{	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	::itransport::TTDThresholdStructSeq_var seqvar;

	int i, j, k;

	if (pCorbaClient->GetConfig_TTDThreshold(seqvar) == TRUE) {
		CGlobeVar::ST_TTDThresholdStruct stTmpTTD;
		CArray <CGlobeVar::ST_TTDThresholdStruct, CGlobeVar::ST_TTDThresholdStruct> *aTmpListTTD;
		aTmpListTTD = (CArray <CGlobeVar::ST_TTDThresholdStruct, CGlobeVar::ST_TTDThresholdStruct> *)pDataList;

		for (i = 0; i < seqvar->length(); i++) {	
			k = (*seqvar)[i].TTT_LIST.length();
			stTmpTTD.bModified = FALSE;
			stTmpTTD.sEQT_ID = (*seqvar)[i].EQT_ID;
			stTmpTTD.sLOC_DESC = (*seqvar)[i].LOC_DESC;
			stTmpTTD.iItemCount = k;
			for (j = 0; j < k; j++) {
				stTmpTTD.aTTT_LIST[j].sDESTINATION = (*seqvar)[i].TTT_LIST[j].DESTINATION;
				stTmpTTD.aTTT_LIST[j].rTHRESHOLD = (*seqvar)[i].TTT_LIST[j].THRESHOLD;
			}
			aTmpListTTD->Add(stTmpTTD);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COITtdThresholdCfg::Get_TTDThreshold(CString eqt_id, LPVOID pData)	//tested
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	::itransport::TTDThresholdStruct_var var;

	int j, k;

	if (pCorbaClient->Get_TTDThreshold(eqt_id, var) == TRUE) {
		CGlobeVar::ST_TTDThresholdStruct *stTmpTTD;
		stTmpTTD = (CGlobeVar::ST_TTDThresholdStruct *)pData;

		k = (*var).TTT_LIST.length();
		stTmpTTD->bModified = FALSE;
		stTmpTTD->sEQT_ID = (*var).EQT_ID ;
		stTmpTTD->sLOC_DESC = (*var).LOC_DESC;
		stTmpTTD->iItemCount = k;
		for (j = 0; j < k; j++) {
			stTmpTTD->aTTT_LIST[j].sDESTINATION = (*var).TTT_LIST[j].DESTINATION;	
			stTmpTTD->aTTT_LIST[j].rTHRESHOLD = (*var).TTT_LIST[j].THRESHOLD;	
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COITtdThresholdCfg::Modify_TTDThreshold(CString userid, CString eqt_id, LPVOID pData)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	::itransport::TTDThresholdStruct_var var = new ::itransport::TTDThresholdStruct();

	int j, k;

	CGlobeVar::ST_TTDThresholdStruct *stTmpTTD;
	stTmpTTD = (CGlobeVar::ST_TTDThresholdStruct *)pData;
	
	k = stTmpTTD->iItemCount;
	(*var).EQT_ID = stTmpTTD->sEQT_ID;
	(*var).LOC_DESC = stTmpTTD->sLOC_DESC;
	(*var).TTT_LIST.length(k);
	for (j = 0; j < k; j++) {
		(*var).TTT_LIST[j].DESTINATION = stTmpTTD->aTTT_LIST[j].sDESTINATION;	
		(*var).TTT_LIST[j].THRESHOLD = stTmpTTD->aTTT_LIST[j].rTHRESHOLD;	
	}

	if (pCorbaClient->Modify_TTDThreshold(userid, eqt_id, var) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


//added ver 6.29 by H.B.
BOOL COITtdThresholdCfg::GetFactor_TTDThreshold(float &upper_limit, float &lower_limit)
{
	float a;
	float b;
	::CORBA::Float_out _max_factor = a;
	::CORBA::Float_out _min_factor = b;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if(pCorbaClient->GetFactor_TTDThreshold(_max_factor,_min_factor) == TRUE){
		
		upper_limit = _max_factor;
		lower_limit = _min_factor;
		return TRUE;
	}
	else{
		return FALSE;
	}
}
