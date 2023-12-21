// OIAvalancheFilterCfg.cpp: implementation of the COIAvalancheFilterCfg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIAvalancheFilterCfg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIAvalancheFilterCfg::COIAvalancheFilterCfg()
{

}

COIAvalancheFilterCfg::~COIAvalancheFilterCfg()
{

}


BOOL COIAvalancheFilterCfg::EMAS_Avalanche_Filter(CString User_Id,
												  CString Command_Id,
												  CAvalancheDlg::ST_AvalanchFilter stAvalanchFilter) 
{
	::itransport::AvalanchFilterStruct _arg_filter;
	
	_arg_filter.aircon = stAvalanchFilter.rAircon;
	_arg_filter.communication = stAvalanchFilter.rCommunication;
	_arg_filter.doorAndStaircase = stAvalanchFilter.rDoorAndStaircase;
	_arg_filter.drainage = stAvalanchFilter.rDrainage;
	_arg_filter.fire = stAvalanchFilter.rFire;
	_arg_filter.lighting = stAvalanchFilter.rLighting;
	_arg_filter.power = stAvalanchFilter.rPower;
	_arg_filter.ventilation = stAvalanchFilter.rVentilation;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->EMAS_Avalanche_Filter(User_Id,
											Command_Id,
											_arg_filter) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIAvalancheFilterCfg::Get_AvalancheFilter(LPVOID pParam)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	::itransport::AvalanchFilterStruct _arg_filter;

	_arg_filter.aircon = 0;
	_arg_filter.communication = 0;
	_arg_filter.doorAndStaircase = 0;
	_arg_filter.drainage = 0;
	_arg_filter.fire = 0;
	_arg_filter.lighting = 0;
	_arg_filter.power = 0;
	_arg_filter.ventilation = 0;

	CAvalancheDlg::ST_AvalanchFilter *stAvalanchFilter;

	stAvalanchFilter = (CAvalancheDlg::ST_AvalanchFilter *)pParam;

	if (pCorbaClient->Get_AvalancheFilter(_arg_filter) == TRUE) {
		stAvalanchFilter->rAircon = _arg_filter.aircon;
		stAvalanchFilter->rCommunication = _arg_filter.communication;
		stAvalanchFilter->rDoorAndStaircase = _arg_filter.doorAndStaircase;
		stAvalanchFilter->rDrainage = _arg_filter.drainage;
		stAvalanchFilter->rFire = _arg_filter.fire;
		stAvalanchFilter->rLighting = _arg_filter.lighting;
		stAvalanchFilter->rPower = _arg_filter.power;
		stAvalanchFilter->rVentilation = _arg_filter.ventilation;

		return TRUE;
	}
	else {
		return FALSE;
	}
}
