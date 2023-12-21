
#if !defined(AFX_CORBASERVERIFM_H__960A311B_5917_47C2_8D55_2ACB373158E5__INCLUDED_)
#define AFX_CORBASERVERIFM_H__960A311B_5917_47C2_8D55_2ACB373158E5__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "vpre.h"
# include "corba.h"
#include "CosNaming_c.hh"
#include "CorbaServerIFMImpl.h"
#include "ifm_simIDL_s.h"

class CCorbaServerIFM  
{
public:
	CCorbaServerIFM();
	virtual ~CCorbaServerIFM();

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
	static CCorbaServerIFMImpl* pServant;
};

#endif // !defined(AFX_CORBASERVERIFM_H__960A311B_5917_47C2_8D55_2ACB373158E5__INCLUDED_)
