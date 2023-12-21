// CorbaIwServerImpl.cpp: implementation of the CCorbaIwServerImpl class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "IW.h"
#include "CorbaIwServerImpl.h"
#include "MainFrm.h"
#include "CCMUMHData.h"
#include "MessengerHandling.h"
#include "TrafficAlertSnapshot.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCorbaIwServerImpl::CCorbaIwServerImpl()
{
	pApp = (CIWApp*) AfxGetApp();
}

CCorbaIwServerImpl::~CCorbaIwServerImpl()
{
}

::CORBA::Long CCorbaIwServerImpl::OC_EMAS_Reply_Command(const char* _Command_Id,
		::CORBA::Long _ReplyCode)
{
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	log.InsertEquipControl(_T("Remote Control Ack From OIE:"), _T("start"));
	CString sMsg;
	sMsg.Format("Command ID: %s, Reply Code: %d", _Command_Id, _ReplyCode);
	log.InsertEquipControl(_T("Remote Control Ack From OIE:"), sMsg);

	try
	{
		// current equipment control window is open.
		if (pFrame->pEquipCtrlAllDlg !=NULL)
		{
			log.InsertEquipControl(_T("Ack for Equipment Control Window"), _T("start"));
			pFrame->pEquipCtrlAllDlg->EMAS_Reply_Command(_Command_Id, _ReplyCode);
			log.InsertEquipControl(_T("Ack for Equipment Control Window"), _T("end"));
		}

		// if current single equipment control window is open.
		if (pFrame->pEquipEditDlg !=NULL)
		{
			log.InsertEquipControl(_T("Ack for Equipment Control Window Trigger from GIS"), _T("start"));
			pFrame->pEquipEditDlg->EMAS_Reply_Command(_Command_Id, _ReplyCode);
			log.InsertEquipControl(_T("Ack for Equipment Control Window Trigger from GIS"), _T("end"));
		}

		if (pFrame->pTaggingDlg != NULL)
		{
			log.InsertEquipControl(_T("Ack for Tagging equipment control"), _T("start"));
			pFrame->pTaggingDlg->SendReplyMsg(_Command_Id, _ReplyCode);
			log.InsertEquipControl(_T("Ack for Tagging equipment control"), _T("end"));
		}

		if (pFrame->pAvalancheDlg != NULL)
		{
			log.InsertEquipControl(_T("Ack for Avalanch equipment control"), _T("start"));
			pFrame->pAvalancheDlg->SendReplyMsg(_Command_Id, _ReplyCode);
			log.InsertEquipControl(_T("Ack for Avalanch equipment control"), _T("end"));
		}

		log.InsertEquipControl(_T("Remote Control Ack From OIE:"), _T("end"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("Remote Control Ack From OIE:"), _T("exception occured"));
		return 0;
	}

	return 1;
}

::CORBA::Long CCorbaIwServerImpl::OC_Reply_IP_Command(::CORBA::Long _irID,
		::CORBA::Long _ipID,
		const char* _execID,
		::CORBA::Long _cmdID,
		::CORBA::Long _ReplyCode)
{
	CString	strReply;

	log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_IP_Command"), _T("start"));
	try
	{
		strReply.Format("%d|%d|%s|%d|%d|", _irID, _ipID, _execID, _cmdID, _ReplyCode);

		log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_IP_Command"),strReply);

		CIWApp *pApp =(CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->PostMessage(WM_OI_REPLY_IP_STATUS, (WPARAM)(new CString(strReply)), NULL);
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CCorbaIwServerImpl::OC_Reply_IP_Command"), _T("failed"));
		throw;
	}

	log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_IP_Command"), _T("end"));
	return 1;
}

::CORBA::Long CCorbaIwServerImpl::OC_IP(::CORBA::LongLong _ir_id, ::CORBA::Long _ip_id,
		const ::itransport::IPCmdList& _cmd_list, ::CORBA::Long glideRelatedIPFlag)
{
	log.InsertIPLog(_T("CCorbaIwServerImpl::OC_IP"), _T("start"));

	CString sMsg;
	long ir_id = _ir_id;
	long ip_id = _ip_id;

	long glide_flag = glideRelatedIPFlag;
	sMsg.Format("ir_id: %d, ip_id: %d, glide_flag: %d", ir_id, ip_id, glide_flag);

	try
	{
		log.InsertIPLog(_T("CCorbaIwServerImpl::OC_IP"), sMsg);
		// glideRelatedIPFlag 1-> with glide command, 0->without glide
		pApp->pIRHandling->UpdateIP(ir_id, ip_id, _cmd_list, glide_flag);
	}

	catch(...){
		sMsg.Format("ir_id: %d, ip_id: %d", ir_id, ip_id);
		log.InsertExceptionError(_T("CCorbaIwServerImpl::OC_IP"), sMsg);
		throw;
	}

	log.InsertIPLog(_T("CCorbaIwServerImpl::OC_IP"), _T("end"));
	return 1;
}

::CORBA::Long CCorbaIwServerImpl::OC_Reply_PP_Command(::CORBA::Long _ppID,
		const char* _execID,
		::CORBA::Long _cmdID,
		::CORBA::Long _ReplyCode)
{
	log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_PP_Command"), _T("start"));

	CString	strReply;

	try
	{
		strReply.Format("%d|%s|%d|%d|", _ppID, _execID, _cmdID, _ReplyCode);

		CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);
		pFrame->PostMessage(WM_OI_REPLY_PP_STATUS, (WPARAM)(new CString(strReply)), NULL);

		log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_PP_Command"), _T(strReply));
	}

	catch(...)
	{
		log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_PP_Command"), _T("failed"));
		throw;
	}

	log.InsertIPLog(_T("CCorbaIwServerImpl::OC_Reply_PP_Command"), _T("end"));

	return 1;
}

::CORBA::Long CCorbaIwServerImpl::OC_Reply_AP_Command(::CORBA::Long _els_id,
		::CORBA::Long _ap_id,
		const char* _exec_id,
		const char* _cmd_id,
		::CORBA::Long _replyCode)
{
	CString	strReply;
	strReply.Format("%d|%d|%s|%s|%d|", _els_id, _ap_id, _exec_id, _cmd_id, _replyCode);

	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);
	pFrame->PostMessage(WM_OI_REPLY_AP_STATUS, (WPARAM)(new CString(strReply)), NULL);

	return 1;
}

::CORBA::Long CCorbaIwServerImpl::OC_AP(
		::CORBA::LongLong _ir_id,
		::CORBA::Long _els_id1,
		::CORBA::Long _ap_id1,
		const ::itransport::APCmdList& _cmd_list1,
		::CORBA::Long _els_id2,
		::CORBA::Long _ap_id2,
		const ::itransport::APCmdList& _cmd_list2)
{
	long ir_id = _ir_id;
	long els_id1 = _els_id1;
	long ap_id1 = _ap_id1;
	long els_id2 = _els_id2;
	long ap_id2 = _ap_id2;

	pApp->pIRHandling->UpdateAP(ir_id,
			els_id1,
			ap_id1,
			_cmd_list1,
			els_id2,
			_ap_id2,
			_cmd_list2);

	return 1;
}

// UMH function
::CORBA::Long CCorbaIwServerImpl::OC_Duplicate_Alarm(const itransport::UMH_Dup_Alarm& dup_alarm)
{
	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	log.InsertLog(_T("UMH"), _T("CCorbaIwServerImpl::OC_Duplicate_Alarm"), _T("start"));
	try
	{
		CCM_UMH_DUP_AlARM *ptr = new CCM_UMH_DUP_AlARM;

		ptr->alarm = dup_alarm.alarm;
		ptr->wo_list = dup_alarm.wo_list;

		pFrame->PostMessage(WM_UMH_DUPLICATE_ALARM, reinterpret_cast<WPARAM>(ptr), NULL);
		log.InsertLog(_T("UMH"), _T("CCorbaIwServerImpl::OC_Duplicate_Alarm"), _T("end"));
	}

	catch(...)
	{
		log.InsertExceptionError(_T("UMH"), _T("CCorbaIwServerImpl::OC_Duplicate_Alarm"));
	}
	return 1L;
}

::CORBA::Boolean CCorbaIwServerImpl::OC_Get_Property_File(::itransport::OctetList_out _propertyFile)
{
	return true;
}

::CORBA::Boolean CCorbaIwServerImpl::OC_Property_File(const ::itransport::OctetList& _propertyFile)
{
	return true;
}

::CORBA::Boolean CCorbaIwServerImpl::OC_Reload_Property_File()
{
	return true;
}

::CORBA::Boolean CCorbaIwServerImpl::OC_Get_System_Info(::itransport::structSystemInfo_out _sysInfo)
{
	return true;
}

::CORBA::Long CCorbaIwServerImpl::OC_ReturnImageSnapshot(const char* _alertId,
		const ::itransport::byteSeq& _snapshotFile)
{
	CIWErrorLog log;
	log.Message("CCorbaIwServerImpl::OC_ReturnImageSnapshot() starts", "");
	log.Message("CCorbaIwServerImpl::OC_ReturnImageSnapshot() ", "length = " + StringUtil::toString((long)_snapshotFile.length()));

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	pFrame->m_Globe.SetSnapshotStatus(true);
	log.Message("CCorbaIwServerImpl::OC_ReturnImageSnapshot()", "after setting global flag");

	TrafficAlertSnapshot::SaveSnapShot(_snapshotFile);
	log.Message("CCorbaIwServerImpl::OC_ReturnImageSnapshot() ends", "");

	return 1;
}

::CORBA::Long CCorbaIwServerImpl::OC_Messenger_SendMessage(const char* _fromUser, const char* _message)
{
	CIWErrorLog log;
	log.Message("CCorbaIwServerImpl::WriteToFile() starts", "from user: " + CString(_fromUser) + "; message: " + CString(_message));
	if (CMessengerHandling::ReceiveMessage(_fromUser, _message))
	{
		log.Message("CCorbaIwServerImpl::WriteToFile() ends successfully", "");
		return 0;
	}
	else
	{
		log.Message("CCorbaIwServerImpl::WriteToFile() ends with failure", "");
		return -1;
	}
}

::CORBA::Boolean CCorbaIwServerImpl::OC_Reinit_Event_Channel()
{
	CIWErrorLog log;

	try {
		
		log.Message("CCorbaIwServerImpl::OC_Reinit_Event_Channel", "start");
				
		pApp->pCorbaIW->ReInitPushEventChannel();
		
		log.Message("CCorbaIwServerImpl::OC_Reinit_Event_Channel", "end");
	}
	catch(...){
		log.InsertExceptionError(_T("CCorbaIwServerImpl"), _T("OC_Reinit_Event_Channel() exception"));

		return false;
	}

	return true;
}