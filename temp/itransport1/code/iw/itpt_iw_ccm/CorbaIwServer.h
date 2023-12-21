// CorbaIwServer.h: interface for the CCorbaIwServer class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CORBAIWSERVER_H__5F868A43_58FF_404C_8046_2AED8D25741C__INCLUDED_)
#define AFX_CORBAIWSERVER_H__5F868A43_58FF_404C_8046_2AED8D25741C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "vpre.h"
# include "corba.h"
#include "CosNaming_c.hh"

#include "oi_iw_data_s.h"
#include "oi_iw_interface_s.h"

class CCorbaIwServer  
{
public:
	itransport::UMH_Dup_Alarm GetDuplicateAlarm();
	itransport::UMH_Dup_Alarm_List GetDuplicateAlarmList();
	void SetDuplicateAlarm(itransport::UMH_Dup_Alarm _alarm);
	void SetDuplicateAlarmList(itransport::UMH_Dup_Alarm_List _alarm_list);

	bool InitORB();
	bool Start();
	void Stop();
	CCorbaIwServer();
	virtual ~CCorbaIwServer();

	static UINT InitCorbaServer(LPVOID pParameter);
	CWinThread *m_ServerThread;

private:
	CosNaming::NamingContext_ptr  getNamingContext(const CORBA::ORB_ptr orb);
	PortableServer::POA_ptr createPOA(const CORBA::ORB_ptr orb);

	CORBA::ORB_var orb;
//	PortableServer::POA_var rootPOA;
	CosNaming::NamingContext_var projectContext;
	PortableServer::POA_var myPOA;
	CosNaming::NamingContext_var rootContext;

	itransport::UMH_Dup_Alarm dup_alarm;
	itransport::UMH_Dup_Alarm_List dup_alarm_list;
};


#endif // !defined(AFX_CORBAIWSERVER_H__5F868A43_58FF_404C_8046_2AED8D25741C__INCLUDED_)
