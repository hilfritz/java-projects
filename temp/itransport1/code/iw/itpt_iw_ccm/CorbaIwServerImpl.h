// CorbaIwServerImpl.h: interface for the CCorbaIwServerImpl class.

//

//////////////////////////////////////////////////////////////////////



#if !defined(AFX_CORBAIWSERVERIMPL_H__909AF1C1_C3BB_4BF3_853D_34273E2A9D6C__INCLUDED_)

#define AFX_CORBAIWSERVERIMPL_H__909AF1C1_C3BB_4BF3_853D_34273E2A9D6C__INCLUDED_



#if _MSC_VER > 1000

#pragma once

#endif // _MSC_VER > 1000

#include "oi_iw_interface_s.h"

class CIWApp;
class CCorbaIwServerImpl : public virtual POA_itransport::oim::iw::corba::OIE_IW_Interface

{

	public:
		CIWApp *pApp;
		CCorbaIwServerImpl();

		virtual ~CCorbaIwServerImpl();



		::CORBA::Long OC_EMAS_Reply_Command(const char* _Command_Id,

				::CORBA::Long _ReplyCode);







		::CORBA::Long OC_Reply_IP_Command(::CORBA::Long _irID,

				::CORBA::Long _ipID,

				const char* _execID,

				::CORBA::Long _cmdID,

				::CORBA::Long _ReplyCode);



		::CORBA::Long OC_IP(::CORBA::LongLong _ir_id, ::CORBA::Long _ip_id,
				const ::itransport::IPCmdList& _cmd_list,
				::CORBA::Long glideRelatedIPFlag
				);





		::CORBA::Long OC_Reply_PP_Command(::CORBA::Long _ppID,

				const char* _execID,

				::CORBA::Long _cmdID,

				::CORBA::Long _ReplyCode);






		::CORBA::Long OC_Reply_AP_Command(::CORBA::Long _els_id,

				::CORBA::Long _ap_id,

				const char* _exec_id,

				const char* _cmd_id,

				::CORBA::Long _replyCode);



		::CORBA::Long OC_AP(::CORBA::LongLong _ir_id,

				::CORBA::Long _els_id1,

				::CORBA::Long _ap_id1,

				const ::itransport::APCmdList& _cmd_list1,

				::CORBA::Long _els_id2,

				::CORBA::Long _ap_id2,

				const ::itransport::APCmdList& _cmd_list2);





		// UMH function
		::CORBA::Long OC_Duplicate_Alarm(const itransport::UMH_Dup_Alarm& dup_alarm);
		// ::CORBA::Long OC_Duplicate_Alarm(const itransport::ITPT_UMH_ITSAlarmOpen& _Alarm,
		//	  const itransport::String_Array& _Duplicated_WO_ID_List);

		//::CORBA::Long OC_Send_Alarm_Fail(const itransport::String_Array& _alarm_id_list);
		::CORBA::Boolean OC_Get_Property_File(::itransport::OctetList_out _propertyFile);
		::CORBA::Boolean OC_Property_File(const ::itransport::OctetList& _propertyFile);
		::CORBA::Boolean OC_Reload_Property_File();
		::CORBA::Boolean OC_Get_System_Info(::itransport::structSystemInfo_out _sysInfo);
		::CORBA::Long OC_ReturnImageSnapshot(const char* _alertId,
				const ::itransport::byteSeq& _snapshotFile);

		::CORBA::Long OC_Messenger_SendMessage(const char* _fromUser, const char* _message);
		::CORBA::Boolean OC_Reinit_Event_Channel();
   	private:
		CIWErrorLog log;

};

#endif // !defined(AFX_CORBAIWSERVERIMPL_H__909AF1C1_C3BB_4BF3_853D_34273E2A9D6C__INCLUDED_)
