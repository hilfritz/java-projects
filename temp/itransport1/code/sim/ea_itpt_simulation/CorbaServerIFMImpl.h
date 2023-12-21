// CorbaServerIFMImpl.h: interface for the CCorbaServerIFMImpl class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CORBASERVERIFMIMPL_H__9079C075_1F62_42FA_B852_957609257319__INCLUDED_)
#define AFX_CORBASERVERIFMIMPL_H__9079C075_1F62_42FA_B852_957609257319__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "ifm_simIDL_s.h"

/**
 * <p>Title: CorbaServerIFMImpl/p>
 * <p>Description: Implementation class for Corba Server for IFM</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCorbaServerIFMImpl : public virtual POA_itransport::sim::corba::IFM_SIM
{
public:
	CCorbaServerIFMImpl();
	virtual ~CCorbaServerIFMImpl();

	CORBA::Boolean IS_SIMRequest(CORBA::Long _req_id, 
												const char* _req_type,
												CORBA::LongLong _start_time,
												CORBA::Long _duration,
												CORBA::Long _range_length,
												const char* _linkid_list,
												const char* _irlength_list,
												const char* _disttoupnode_list,
												const char* _zoneid_list,
												const itransport::structSIMIR& _inc,
												const itransport::IPCmdList& _ifm_ip);

	CORBA::Boolean IS_MSIMRequest(CORBA::Long _req_id,
													 const char* _req_type,
													 CORBA::LongLong _start_time,
													 CORBA::Long _duration,
													 CORBA::Long _Range_length,
													const char* _linkid_list,
													const char* _irlength_list,
													const char* _disttoupnode_list,
													const char* _zoneid_list,
													const itransport::sim::SIMIRList& _inc_list, //IMPORTANT - to have sim
													 const itransport::sim::SIMIRIPList& _ifm_ip_list); //IMPORTANT - to have sim
};

#endif // !defined(AFX_CORBASERVERIFMIMPL_H__9079C075_1F62_42FA_B852_957609257319__INCLUDED_)
