#if !defined(AFX_CORBASERVERDEM_H__12F8D868_E716_4D7D_A3E9_1EA776803FB8__INCLUDED_)
#define AFX_CORBASERVERDEM_H__12F8D868_E716_4D7D_A3E9_1EA776803FB8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "vpre.h"
# include "corba.h"
#include "CosNaming_c.hh"
#include "CorbaServerDEMImpl.h"
#include "dem_simIDL_s.h"

/**
 * <p>Title: CorbaServerDEM</p>
 * <p>Description: Corba Server for DEM, receives data from DEM</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCorbaServerDEM  
{
public:
	CCorbaServerDEM();
	virtual ~CCorbaServerDEM();
	bool initORB();
	void stop();
	bool start();
	static UINT runORB(LPVOID pParameter);
	CWinThread *m_ServerThread;

private:
	CosNaming::NamingContext_ptr  getNamingContext(const CORBA::ORB_ptr orb);
	PortableServer::POA_ptr createPOA(const CORBA::ORB_ptr orb);

	CORBA::ORB_var orb;
	CosNaming::NamingContext_var projectContext;
	PortableServer::POA_var myPOA;
	CosNaming::NamingContext_var rootContext;
	static CCorbaServerDEMImpl* pServant;
};

#endif // !defined(AFX_CORBASERVERDEM_H__12F8D868_E716_4D7D_A3E9_1EA776803FB8__INCLUDED_)
