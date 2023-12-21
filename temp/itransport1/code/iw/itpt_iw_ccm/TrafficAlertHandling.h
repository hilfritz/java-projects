// TrafficAlertHandling.h: interface for the TrafficAlertHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TRAFFICALERTHANDLING_H__AA1DD86F_201F_4C8E_B2AE_7DB2EDBE6C00__INCLUDED_)
#define AFX_TRAFFICALERTHANDLING_H__AA1DD86F_201F_4C8E_B2AE_7DB2EDBE6C00__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

//************
//* WSJ      *
//************

//#include "oi_emas2_data_c.h"
#include "CorbaIwClient.h"

class TrafficAlertHandling  
{
public:
	TrafficAlertHandling();
	virtual ~TrafficAlertHandling();
	static long GetCurrentTrafficAlerts();
	static long UponReceiptOfAck(const char* alert_id, long ack_date, char qualif);	//*YL*
	static long DeleteClosedAlerts();

public:
	static void ReloadTrafficAlert();
	static long NewTrafficAlertEMAS(itransport::Traffic_Alert_EMAS alert, CString sCaller);
	static long NewTrafficAlertEA(itransport::Traffic_Alert_EA alert, CString sCaller);
	static long NewTrafficAlertGLIDE(itransport::Traffic_Alert_GLIDE alert, CString sCaller);
	static long NewTrafficAlertInference(itransport::Traffic_Alert_Inference alert, CString sCaller);
	static long UpdateTrafficAlertEMAS(itransport::Traffic_Alert_EMAS alert);
	static long UpdateTrafficAlertEA(itransport::Traffic_Alert_EA alert);
	static long UpdateTrafficAlertGLIDE(itransport::Traffic_Alert_GLIDE alert);
	static long UpdateTrafficAlertInference(itransport::Traffic_Alert_Inference alert);
	static long TrafficAlert_Ack(const char* alert_id, char cAckType);
	static long ViewTrafficAlert(CString userID, CString alertID, CString monitorID);
	static long GetHistTrafficAlerts(CString AlertSource, 
										::CORBA::LongLong StartDate, 
										::CORBA::LongLong EndDate);
	static CString GetStatus(char cQualif);
	static CString GetIncidentType(CString incidentType);

	static long NewTrafficAlertST(itransport::Traffic_Alert_ST alert, CString sCaller);
    static long UpdateTrafficAlertST(itransport::Traffic_Alert_ST alert);

	static long GetSnapshot(CString alertId);
	static ::itransport::byteSeq GetEmasSnapshot(CString alertId);

private:
	static CString getSource(::CORBA::String_var eqtID);
    static CString getSource_ST(::CORBA::String_var eqtID);
    static CString getSource_EA(::CORBA::String_var eqtID);
};

#endif // !defined(AFX_TRAFFICALERTHANDLING_H__AA1DD86F_201F_4C8E_B2AE_7DB2EDBE6C00__INCLUDED_)
