// CorbaServerDEMImpl.h: interface for the CCorbaServerDEMImpl class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CORBASERVERDEMIMPL_H__05CA3B85_8A69_43A1_8BF8_F5E745E1F147__INCLUDED_)
#define AFX_CORBASERVERDEMIMPL_H__05CA3B85_8A69_43A1_8BF8_F5E745E1F147__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "dem_simIDL_s.h"

/**
 * <p>Title: CorbaServerDEMImpl/p>
 * <p>Description: Implementation class for Corba Server for DEM</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCorbaServerDEMImpl  : public virtual POA_itransport::sim::demsim::corba::DEM_SIM
{
public:
	CCorbaServerDEMImpl();
	virtual ~CCorbaServerDEMImpl();

	CORBA::Boolean DS_IR_New(const itransport::structSIMIR& _inc);

	CORBA::Boolean DS_IR_Update(const itransport::structSIMIR& _inc);

    CORBA::Boolean DS_Ping();

	CORBA::Boolean DS_Activated_IP(CORBA::Long _ir_id,
															CORBA::Long _ip_id,
															CORBA::LongLong _activated_date,
															const itransport::IPCmdList& _ap_list);
    CORBA::Boolean DS_IR_Finish(CORBA::Long _ir_id);
private:
	void printIR(const itransport::structSIMIR& _inc);
//	void printIP(const itransport::IPCmdList& _ap_list);
};

#endif // !defined(AFX_CORBASERVERDEMIMPL_H__05CA3B85_8A69_43A1_8BF8_F5E745E1F147__INCLUDED_)
