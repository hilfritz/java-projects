
#if !defined(AFX_CORBACLIENTIFM_H__AC3AE1EF_5125_429D_9FCE_539511E29B85__INCLUDED_)
#define AFX_CORBACLIENTIFM_H__AC3AE1EF_5125_429D_9FCE_539511E29B85__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "vpre.h"
#include "corba.h"
#include "CosNaming_c.hh"
#include "sim_ifmIDL_c.h"

/**
 * <p>Title: CorbaClientIFM</p>
 * <p>Description: Corba Client for IFM Corba Server, sends data to IFM</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCorbaClientIFM  
{
public:
	CCorbaClientIFM();
	virtual ~CCorbaClientIFM();
	
	//functions 
	BOOL start();
	void stop();
	int nCorbaExceptionTime;
	itransport::ifm::ifmintf::corba::SIM_IFM_var p_corbaClient;

private:
	CORBA::ORB_var orb;
	CosNaming::NamingContext_var rootContext;
	
};

#endif // !defined(AFX_CORBACLIENTIFM_H__AC3AE1EF_5125_429D_9FCE_539511E29B85__INCLUDED_)
