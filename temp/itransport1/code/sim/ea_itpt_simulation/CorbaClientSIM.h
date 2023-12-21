#if !defined(AFX_CORBACLIENTSIM_H__338E07FD_B377_404E_B85E_31BA6E1F23FE__INCLUDED_)
#define AFX_CORBACLIENTSIM_H__338E07FD_B377_404E_B85E_31BA6E1F23FE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "vpre.h"
#include "corba.h"
#include "CosNaming_c.hh"
#include "dem_simIDL_c.h"

/**
 * <p>Title: CorbaClientSIM</p>
 * <p>Description: Corba Client for SIM Corba Server, sends data to SIM. this is dummy client to monitor NS status</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCorbaClientSIM  
{
public:
	CCorbaClientSIM();
	virtual ~CCorbaClientSIM();
	//functions 
	BOOL start();
	void stop();
	int nCorbaExceptionTime;
	itransport::sim::demsim::corba::DEM_SIM_var p_corbaClient;

private:
	CORBA::ORB_var orb;
	CosNaming::NamingContext_var rootContext;
	
};

#endif // !defined(AFX_CORBACLIENTSIM_H__338E07FD_B377_404E_B85E_31BA6E1F23FE__INCLUDED_)
