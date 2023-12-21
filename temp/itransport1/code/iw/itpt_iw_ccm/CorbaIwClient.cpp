// CorbaIwClient.cpp: implementation of the CCorbaIwClient class.
//
//////////////////////////////////////////////////////////////////////
/********************************************************************
created:	2003/10/28
created:	28:10:2003   18:21
filename: 	C:\IW\CorbaIwClient.cpp
file path:	C:\IW
file base:	CorbaIwClient
file ext:	cpp
author:		ZhouLiang
modified:   Yinghe
modified:	WangDa (Steria Asia Pte Ltd ---- For WVT Version)
purpose:
 *********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "CorbaIwClient.h"
#include "GlobeVar.h"
#include "strstrea.h"
#include "MainFrm.h"
#include "ZoneManager.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
int CCorbaIwClient::nRetry_Times;
CCorbaIwClient::CCorbaIwClient()
{
	orb = NULL;
}

CCorbaIwClient::~CCorbaIwClient()
{
	orb->shutdown(0);
	orb->destroy();
}

BOOL CCorbaIwClient::Start()
{
	CString sService("NameService=iioploc://");
	CIWApp *pApp = (CIWApp*) AfxGetApp();

	sService = sService + pApp->sIP+":"+pApp->sPort+"/NameService";

	log.InsertLog(_T("Initialize the corba client: "), _T("CCorbaIwClient:Start connect to "), sService);
	char *pService ; //= new char[100];    // yxb 20/08/2005 memory leak
	pService = new char[sService.GetLength()+1];
	strcpy(pService, (LPCSTR)sService);

	try {
		// Initialize the ORB
		int argc=3;
		char* argv[]={"nouse", "-ORBInitRef", pService};
		if (orb == NULL)
		{
			log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"),
					_T("init orb start"));
			orb = CORBA::ORB_init(argc, argv);
			log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"),
					_T("init orb end"));
			pApp->orb = orb;
		}

		// Get a reference to the Naming Service root_context
		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"),
				_T("rootContext CosNaming::NamingContext::_narrow start"));

		rootContext =
			CosNaming::NamingContext::_narrow(orb->resolve_initial_references("NameService"));
		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"),
				_T("rootContext CosNaming::NamingContext::_narrow end"));

		CosNaming::Name fullname;
		fullname.length(3);
		fullname[0].id		= (const char *) "ITRANSPORT";	//project name
		fullname[0].kind	= (const char *) "";
		fullname[1].id		= (const char *) "OI";			//module namev		//OI
		fullname[1].kind	= (const char *) "";
		fullname[2].id		= (const char *) "iw_oi";		//interface name	//iw_oi
		fullname[2].kind	= (const char *) "";

		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"), _T("rcorbaClient = itransport::oim::oie::corba::IW_OIE_Interface::_narrow start"));
		corbaClient = itransport::oim::oie::corba::IW_OIE_Interface::_narrow(rootContext->resolve(fullname));
		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"), _T("rcorbaClient = itransport::oim::oie::corba::IW_OIE_Interface::_narrow end"));

		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"), _T("GetSystemStatus start"));
		itransport::System_Status_var _val = new itransport::System_Status;
		GetSystemStatus(pApp->wKStnId, _val.out());
		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient::Start"), _T("GetSystemStatus end"));
	}
	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Client Connection", CCorbaIW::handle_exception(e));
		corbaClient = NULL;
		delete [] pService;
		return FALSE;
	}

	delete []pService;
	return TRUE;
}

BOOL CCorbaIwClient::STRemoteControl(CString User_ID, CString CmdID, CString
		EquipID, CString CtrlTypeCode, CString NewValue)
{
	log.Message("CCorbaIwClient::STRemoteControl() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_ST_Remote_Ctrl
			(
			 User_ID,
			 CmdID,
			 EquipID,
			 CtrlTypeCode,
			 NewValue
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Short Tunnel - Remote Control "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ST - Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::STDefaultRemoteControl(CString User_ID, CString CmdID, CString EquipID, CString CtrlTypeCode)
{
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_ST_Default_Remote_Ctrl
			(
			 User_ID,
			 CmdID,
			 EquipID,
			 CtrlTypeCode
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Short Tunnel - Default Remote Control "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ST - Default Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::ST_Remote_Ctrl_Tagging(CString User_ID, CString CmdID,
		CString EquipID, CString CtrlTypeCode, short NewValue, CString
		Comments)
{
	log.Message("CCorbaIwClient::ST_Remote_Ctrl_Tagging() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_ST_Remote_Ctrl_Tagging
			(
			 User_ID,
			 CmdID,
			 EquipID,
			 CtrlTypeCode,
			 NewValue,
			 Comments
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Short Tunnel - Remote Control Tagging"+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Short Tunnel - Remote Control Tagging", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//			EMAS Control Functions
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::EMASRemoteControl(CString User_ID, CString CmdID, CString
		EquipID, CString CtrlTypeCode, CString NewValue)
{
	log.Message("CCorbaIwClient::EMASRemoteControl() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EMAS_Remote_Ctrl
			(
			 User_ID,
			 CmdID,
			 EquipID,
			 CtrlTypeCode,
			 NewValue
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Remote Control "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::EMASDefaultRemoteControl(CString User_ID, CString CmdID,
		CString EquipID, CString CtrlTypeCode)
{
	log.Message("CCorbaIwClient::EMASDefaultRemoteControl() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EMAS_Default_Remote_Ctrl
			(
			 User_ID,
			 CmdID,
			 EquipID,
			 CtrlTypeCode
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Default Remote Control "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Default Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::EMAS_Remote_Ctrl_Tagging(CString User_ID, CString CmdID,
		CString EquipID, CString CtrlTypeCode, short NewValue, CString
		Comments)
{
	log.Message("CCorbaIwClient::EMAS_Remote_Ctrl_Tagging() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EMAS_Remote_Ctrl_Tagging
			(
			 User_ID,
			 CmdID,
			 EquipID,
			 CtrlTypeCode,
			 NewValue,
			 Comments
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Remote Control Tagging"+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Remote Control Tagging",
				CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEquipStatus(CString EquipID, LPVOID pStatus,
		::CORBA::Any_var &Cur_Status, itransport::Equip_AckStatus_Seq_var &ack_seq)
{
	return GetEquipStatus(EquipID, pStatus, Cur_Status, ack_seq, true);
}

BOOL CCorbaIwClient::GetEquipStatus(CString EquipID, LPVOID pStatus,
		::CORBA::Any_var &Cur_Status, itransport::Equip_AckStatus_Seq_var &ack_seq, bool showMsgbox)
{
	::CORBA::Long lReturn;

	log.TraceFormat("CCorbaIwClient::GetEquipStatus", "start. EqtId - [%s]", EquipID);
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_EqtStatus(EquipID, Cur_Status.out(), ack_seq.out());
	}
	catch (const CORBA::Exception& e) {
		//if (showMsgbox)
		//{
		//	IWErrorMsgDlg ErrorDlg;
		//	ErrorDlg.m_sTitle.Format("CORBA Exception");
		//	ErrorDlg.m_sMsg = "GetEquipStatus "+ CCorbaIW::handle_exception(e);
		//	CORBA::SystemException* sys_excep;
		//	sys_excep = CORBA::SystemException::_downcast((CORBA::Exception*)&e);
		//	if (sys_excep != NULL)
		//	{
		//		ErrorDlg.m_sMsg+=  "\n Minor code = " + StringUtil::toString((long)sys_excep->minor()) + "\n Completion code = " + StringUtil::toString((long)sys_excep->completed());
		//	}
		//
		//	ErrorDlg.DoModal();
		//}

		log.InsertExceptionError("GetEquipStatus ", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEquipStatus_ST(CString EquipID, LPVOID pStatus,
		::CORBA::Any_var &Cur_Status)
{
	log.MessageFormat("CCorbaIwClient::GetEquipStatus_ST()", "start. EquipId - [%s]", EquipID);
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_EqtStatus_ST(EquipID, Cur_Status.out());
	}
	catch (const CORBA::Exception& e) {
		//IWErrorMsgDlg ErrorDlg;
		//ErrorDlg.m_sTitle.Format("CORBA Exception");
		//ErrorDlg.m_sMsg = "Get ST Equipment Status:" + CCorbaIW::handle_exception(e);
		//ErrorDlg.DoModal();
		// Insert Error into Log
		log.InsertExceptionError("Get ST Equipment Status", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::EARemoteControl(CString  User_ID, CString Cmd_ID,
		itransport::EARemoteCtrlData_var& remoteCtrlData)
{
	log.Message("CCorbaIwClient::EARemoteControl() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EA_Remote_Ctrl
			(User_ID, Cmd_ID, remoteCtrlData);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EA - Remote Control "+ CCorbaIW::handle_exception(e);
		CORBA::SystemException* sys_excep;
		sys_excep = CORBA::SystemException::_downcast((CORBA::Exception*)&e);
		if (sys_excep != NULL)
			ErrorDlg.m_sMsg+=  "\n Minor code = " + StringUtil::toString((long)sys_excep->minor()) + "\n Completion code = " + StringUtil::toString((long)sys_excep->completed());

		ErrorDlg.DoModal();

		log.InsertExceptionError("EA - Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::EA_Remote_Ctrl_Tagging(CString userId, CString equipId, short mode)
{
	log.Message("CCorbaIwClient::EA_Remote_Ctrl_Tagging() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EA_Remote_Ctrl_Tagging
			(userId, equipId, mode);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EA - Remote Control Tagging"+ CCorbaIW::handle_exception(e);
		CORBA::SystemException* sys_excep;
		sys_excep = CORBA::SystemException::_downcast((CORBA::Exception*)&e);
		if (sys_excep != NULL)
			ErrorDlg.m_sMsg+=  "\n Minor code = " + StringUtil::toString((long)sys_excep->minor()) + "\n Completion code = " + StringUtil::toString((long)sys_excep->completed());

		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EA - Remote Control Tagging", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEquipStatus_EA(CString EquipID, LPVOID
		pStatus,::CORBA::Any_var &Cur_Status,
		itransport::Equip_AckStatus_Seq_var &ack_seq)
{
	log.Message("CCorbaIwClient::GetEquipStatus_EA() starts", "");
	//log.InsertLog("iw corba", "CCorbaIwClient::GetEquipStatus_EA()", EquipID);
	BOOL res = GetEquipStatus(EquipID, pStatus, Cur_Status, ack_seq);
	//if (res)
		//log.InsertLog("iw corba", "CCorbaIwClient::GetEquipStatus_EA() succeeded", EquipID);
	//else
		//log.InsertLog("iw corba", "CCorbaIwClient::GetEquipStatus_EA() failed", EquipID);
	return res;
}

BOOL CCorbaIwClient::PGSRemoteControl(CString  User_ID, CString Cmd_ID,
		itransport::EARemoteCtrlData_var& remoteCtrlData)
{
	log.Message("CCorbaIwClient::PGSRemoteControl() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EA_Remote_Ctrl
			(User_ID, Cmd_ID, remoteCtrlData);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "PGS - Remote Control "+ CCorbaIW::handle_exception(e);
		CORBA::SystemException* sys_excep;
		sys_excep = CORBA::SystemException::_downcast((CORBA::Exception*)&e);
		if (sys_excep != NULL)
			ErrorDlg.m_sMsg+=  "\n Minor code = " + StringUtil::toString((long)sys_excep->minor()) + "\n Completion code = " + StringUtil::toString((long)sys_excep->completed());

		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PGS - Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEquipStatus_PGS(CString EquipID, LPVOID pStatus,::CORBA::Any_var &Cur_Status, itransport::Equip_AckStatus_Seq_var &ack_seq)
{
	log.Message("CCorbaIwClient::GetEquipStatus_PGS() starts", "");
	BOOL res = GetEquipStatus(EquipID, pStatus, Cur_Status, ack_seq);
	if (res)
		log.InsertLog("iw corba", "CCorbaIwClient::GetEquipStatus_PGS() succeeded", EquipID);
	else
		log.InsertLog("iw corba", "CCorbaIwClient::GetEquipStatus_PGS() failed", EquipID);
	return res;
}

BOOL CCorbaIwClient::Get_JEYECameraList(::itransport::JEyeCamInfoStructSeq_var &eqt_lst)
{
	log.Message("CCorbaIwClient::Get_JEYECameraList() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_JEyeCamList(eqt_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get J-Eye Camera List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get J-Eye Camera List",
				CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_KPECameraList(::itransport::KPECamInfoStructSeq_var &eqt_lst)
{
	log.Message("CCorbaIwClient::Get_KPECameraList() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_KPECamList(eqt_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get KPE Camera List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get KPE Camera List",
				CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetPicBuffer()
{
	log.Message("CCorbaIwClient::GetPicBuffer() starts", "");
	::CORBA::Long lReturn;
	itransport::PicCodeStructSeq_var pvar;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_PicCode(pvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Picture Buffer: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Picture Buffer", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetLabelData(itransport::IR_Label Type, ::CORBA::Any_var &LabelData)
{
	log.Trace("CCorbaIwClient::GetLabelData()", "Type - [" + StringUtil::toString(Type) + "]");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_IrLabelData(Type, LabelData.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");

		log.InsertExceptionError("Get Label Data", CCorbaIW::handle_exception(e));

		ErrorDlg.m_sMsg = "Get Label Data: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCurrentTrafficAlerts(itransport::Traffic_Alert_Seq_out Alert_Lst)
{
	log.Message("CCorbaIwClient::GetCurrentTrafficAlerts() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetCurrentTrafficAlerts(Alert_Lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Current Traffic Alerts: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Current Traffic Alerts", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCurrentReadingAlarm(itransport::Reading_Alarm_Seq_out Alarm_Lst)
{
	log.Message("CCorbaIwClient::GetCurrentReadingAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetCurrentReadingAlarms(Alarm_Lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Current Reading Alarms: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Current Reading Alarms", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//////////////////////////////////////////////////////////////////////////
//		Get Historical Reading Alarm                                    //
//////////////////////////////////////////////////////////////////////////
BOOL CCorbaIwClient::GetHistReadingAlarm(CORBA::LongLong start_time, CORBA::LongLong end_time, itransport::Reading_Alarm_Seq_out Alarm_Lst)
{
	log.Message("CCorbaIwClient::GetHistReadingAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistReadingAlarms(start_time, end_time, Alarm_Lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Current Reading Alarms: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Current Reading Alarms", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCurrentTechAlarm(itransport::Tech_Alarm_Seq_out Alarm_Lst)
{
	log.Message("CCorbaIwClient::GetCurrentTechAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetCurrentTechAlarms(Alarm_Lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Current Technical Alarms: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Current Technical Alarms", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetHisTechAlarm(CString AlarmSource, ::CORBA::LongLong startTime, ::CORBA::LongLong endTime, itransport::Tech_Alarm_Seq_out Alarm_Lst)
{
	log.Message("CCorbaIwClient::GetHisTechAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistTechAlarms(AlarmSource, startTime, endTime, Alarm_Lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Historic Technical Alarms: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Current Historic Technical Alarms", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//			IR Handling Functions
// ------------------------------------------------------------------------- //
int CCorbaIwClient::CreateIR(CString UserId, itransport::Itpt_IR &pIR, bool bCreateIR, bool bCloseIR)
{
	log.Message("CCorbaIwClient::CreateIR() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;

		if (bCloseIR == false)
		{
			if (bCreateIR == true) {
				//AfxMessageBox("New IR");
				log.Message("CORBA", "CO_IR_New()");
				lReturn = corbaClient->CO_IR_New(UserId, pIR);
			}
			else {
				//AfxMessageBox("Update IR");
				log.Message("CORBA", "CO_IR_Update()");
				lReturn = corbaClient->CO_IR_Update(UserId, pIR, 2);
			}
		}
		else
		{
			if (pIR.irmain.simulated == false)
			{
				// if normal closure
				if (pIR.irmain.IR_ID > 0) {
					//AfxMessageBox("Close IR");
					log.Message("CORBA", "CO_IR_Closure()");
					lReturn = corbaClient->CO_IR_Closure(UserId, pIR, 2);
				}
				else {// if closure for the first time
					//AfxMessageBox("New IR");
					log.Message("CORBA", "CO_IR_New()");
					lReturn = corbaClient->CO_IR_New(UserId, pIR);
				}
			}

			else
			{
				//AfxMessageBox("Close IR");
				log.Message("CORBA", "CO_IR_Closure()");
				lReturn = corbaClient->CO_IR_Closure(UserId, pIR, 2);
			}
		}
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Sending: "+ CCorbaIW::handle_exception(e);
		CORBA::SystemException* sys_excep;
		sys_excep = CORBA::SystemException::_downcast((CORBA::Exception*)&e);
		if (sys_excep != NULL)
			ErrorDlg.m_sMsg+=  "\n Minor code = " + StringUtil::toString((long)sys_excep->minor()) + "\n Completion code = " + StringUtil::toString((long)sys_excep->completed());

		ErrorDlg.DoModal();
		// Insert Error into Log
		log.InsertExceptionError("IR - Sending", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

int CCorbaIwClient::SendJunctionIR(CString UserId,
		itransport::Itpt_IR_Seq_var &ir_seq, bool bCreateIR, bool bCloseIR)
{
	log.Message("CCorbaIwClient::SendJunctionIR() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;

		if (bCloseIR == false)
		{
			if (bCreateIR == true) {
				lReturn = corbaClient->CO_JunctionIR_New(UserId, ir_seq);
				//AfxMessageBox("New Junction IR");
			}
			else {
				lReturn = corbaClient->CO_JunctionIR_Update(UserId, ir_seq);
				//AfxMessageBox("Update Junction IR");
			}
		}
		else
		{
			if ((*ir_seq)[0].irmain.simulated == false)
			{
				// if normal closure
				if ((*ir_seq)[0].irmain.IR_ID > 0) {
					lReturn = corbaClient->CO_JunctionIR_Closure(UserId, ir_seq);
					//AfxMessageBox("Close Junction IR");
				}
				else {// if closure for the first time
					lReturn = corbaClient->CO_JunctionIR_New(UserId, ir_seq);
					//AfxMessageBox("New Junction IR");
				}
			}

			else
			{
				lReturn = corbaClient->CO_JunctionIR_Closure(UserId, ir_seq);
				//AfxMessageBox("Close Junction IR");
			}
		}
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Junction IR Creation: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		log.InsertExceptionError("IR - Junction IR Creation", CCorbaIW::handle_exception(e));

		return -1;
	}
	catch(...)
	{
		log.InsertExceptionError("IR - Junction IR Creation",
			   	"Unknown exception");
	}

	return lReturn;
}

BOOL CCorbaIwClient::GetCurrentIRList(itransport::Itpt_IR_Seq_out ir_list)
{
	log.Message("CCorbaIwClient::GetCurrentIRList() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;

		lReturn = corbaClient->CO_GetCurrentIRList(ir_list);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get Current IR List: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Get Current IR List", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCurrentIRSpeedList(::itransport::IRSpeedSeq_out ir_speed_list)
{
	log.Message("CCorbaIwClient::GetCurrentIRSpeedList() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		
		lReturn = corbaClient->CO_Get_AllIRSpeed(ir_speed_list);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get Current IR Speed List: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("IR - Get Current IR Speed List", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCurrentIRSpeed(long ir_id,itransport::IRSpeed_out ir_speed)
{
	log.Message("CCorbaIwClient::GetCurrentIRSpeed() starts", "");
	::CORBA::Long lReturn;
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		
		lReturn = corbaClient->CO_Get_IRSpeed(ir_id, ir_speed);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get Current IR Speed: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("IR - Get Current IR Speed", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetHistIRList(long start_date, long end_date, ::itransport::Itpt_IR_Seq_out ir_list)
{
	log.Message("CCorbaIwClient::GetHistIRList() starts", "");
	::CORBA::Long lReturn;
	::CORBA::LongLong StartDate = start_date;
	::CORBA::LongLong EndDate = end_date;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistIRList(StartDate * 1000, EndDate * 1000, ir_list);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get History IR List: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Get History IR List", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetHistIRListByPlatNum(CString sVehNumber, long start_date, long end_date, ::itransport::Itpt_IR_Seq_out ir_list)
{
	log.Message("CCorbaIwClient::GetHistIRListByPlatNum() starts", "");
	::CORBA::Long lReturn;
	::CORBA::LongLong StartDate = start_date;
	::CORBA::LongLong EndDate = end_date;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistIRListByPlatNum(sVehNumber, StartDate * 1000, EndDate * 1000, ir_list);
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError("IR - CO_GetHistIRListByPlatNum: ", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetHistIR(CString sUserID, long lIRID, ::itransport::Itpt_IR_out ir)
{
	log.Message("CCorbaIwClient::GetHistIR() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistIR(sUserID, lIRID, ir);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get History IR: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Get History IR", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetHistJunctionIR(CString sUserID, long lIRID, ::itransport::Itpt_IR_Seq_out ir)
{
	log.Message("CCorbaIwClient::GetHistJunctionIR() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistJunctionIR(sUserID, lIRID, ir);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get History Junction IR: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Get History Junction IR", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetIR(const char * user_id, long IR_ID, itransport::Itpt_IR_out ir_list, unsigned char &bEditable)
{
	log.Message("CCorbaIwClient::GetIR() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetIR(user_id, IR_ID, ir_list, bEditable);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get IR: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Get IR", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetJunctionIR(const char * user_id, long IR_ID, itransport::Itpt_IR_Seq_out ir_list, unsigned char &bEditable)
{
	log.Message("CCorbaIwClient::GetJunctionIR() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_JunctionIR_Get(user_id, IR_ID, ir_list, bEditable);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get IR: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Get IR", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;

	//TODO: Add code to retrieve junction IR here
	//ir_list.ptr() = new itransport::Itpt_IR_Seq;
	//ir_list->length(4);
	//(*ir_list)[0].irmain.IR_ID = IR_ID;
	//(*ir_list)[0].irmain.TYPE = 0;
	//(*ir_list)[0].irmain.ELS_ID1 = 1234;
	//(*ir_list)[0].irmain.ELS_ID2 = 1234;
	//(*ir_list)[0].irmain.ZONE_ID = 4;
	//(*ir_list)[0].irmain.ROAD_NAME = (const char*)"UPPER BUKIT TIMAH ROAD";
	//(*ir_list)[0].irmain.UP_POINT = 2.4;
	//(*ir_list)[0].irmain.DN_POINT = 2.4;
	//(*ir_list)[0].irmain.LOC_TYPE = 3;
	//(*ir_list)[0].irmain.LOC_CODE = 3;
	//(*ir_list)[0].irmain.VERI_STATE = 1;
	//(*ir_list)[0].irmain.LANE_BLOCKAGE = (const char*) "19999991121";
	//(*ir_list)[0].irmain.END_TIME = 0;
	//(*ir_list)[0].irmain.DIR = 1;
	//(*ir_list)[0].irmain.CAUSE = -1;
	//(*ir_list)[0].irmain.UP_NODE_ID =    23423;
	//(*ir_list)[0].irmain.DN_NODE_ID =    54533;
	//(*ir_list)[0].irmain.UP_NODE_SITE_ID =    34534;
	//(*ir_list)[0].irmain.DN_NODE_SITE_ID =    43245;
	//(*ir_list)[0].irmain.DIST_TO_UPNODE =  3.4;
	//(*ir_list)[0].irmain.CONGT_STATUS =  1;
	//(*ir_list)[0].irmain.CONGT_START_TIME = 5345346342;
	//(*ir_list)[0].irmain.CONGT_END_TIME = 0;
	//(*ir_list)[0].irmain.Q_END_POINT =  1.4;
	//(*ir_list)[0].irmain.Q_END_X_COOR = 1234;
	//(*ir_list)[0].irmain.Q_END_Y_COOR = 1234;
	//(*ir_list)[0].irmain.simulated = false;

	//(*ir_list)[1].irmain.IR_ID = IR_ID + 1;
	//(*ir_list)[1].irmain.ELS_ID1 = 1234;
	//(*ir_list)[1].irmain.ELS_ID2 = 1234;
	//(*ir_list)[1].irmain.ZONE_ID = 4;
	//(*ir_list)[1].irmain.ROAD_NAME = (const char *)"UPPER BUKIT TIMAH ROAD";
	//(*ir_list)[1].irmain.UP_POINT = 2.4;
	//(*ir_list)[1].irmain.DN_POINT = 2.4;
	//(*ir_list)[1].irmain.LOC_TYPE = 3;
	//(*ir_list)[1].irmain.LOC_CODE = 1;
	//(*ir_list)[1].irmain.VERI_STATE = 1;
	//(*ir_list)[1].irmain.LANE_BLOCKAGE = (const char*) "19999991121";
	//(*ir_list)[1].irmain.END_TIME = 0;
	//(*ir_list)[1].irmain.DIR = 1;
	//(*ir_list)[1].irmain.CAUSE = -1;
	//(*ir_list)[1].irmain.UP_NODE_ID =    23423;
	//(*ir_list)[1].irmain.DN_NODE_ID =    54533;
	//(*ir_list)[1].irmain.UP_NODE_SITE_ID =    34534;
	//(*ir_list)[1].irmain.DN_NODE_SITE_ID =    43245;
	//(*ir_list)[1].irmain.DIST_TO_UPNODE =  3.4;
	//(*ir_list)[1].irmain.CONGT_STATUS =  1;
	//(*ir_list)[1].irmain.CONGT_START_TIME = 5345346342;
	//(*ir_list)[1].irmain.CONGT_END_TIME = 0;
	//(*ir_list)[1].irmain.Q_END_POINT =  1.4;
	//(*ir_list)[1].irmain.Q_END_X_COOR = 1234;
	//(*ir_list)[1].irmain.Q_END_Y_COOR = 1234;
	//(*ir_list)[1].irmain.simulated = false;

	//(*ir_list)[2].irmain.IR_ID = IR_ID + 2;
	//(*ir_list)[2].irmain.ELS_ID1 = 1234;
	//(*ir_list)[2].irmain.ELS_ID2 = 1234;
	//(*ir_list)[2].irmain.ZONE_ID = 4;
	//(*ir_list)[2].irmain.ROAD_NAME = (const char *)"UPPER BUKIT TIMAH ROAD";
	//(*ir_list)[2].irmain.UP_POINT = 2.4;
	//(*ir_list)[2].irmain.DN_POINT = 2.4;
	//(*ir_list)[2].irmain.LOC_TYPE = 3;
	//(*ir_list)[2].irmain.LOC_CODE = 0;
	//(*ir_list)[2].irmain.VERI_STATE = 1;
	//(*ir_list)[2].irmain.LANE_BLOCKAGE = (const char*) "19999991121";
	//(*ir_list)[2].irmain.END_TIME = 0;
	//(*ir_list)[2].irmain.DIR = 1;
	//(*ir_list)[2].irmain.CAUSE = -1;
	//(*ir_list)[2].irmain.UP_NODE_ID =    23423;
	//(*ir_list)[2].irmain.DN_NODE_ID =    54533;
	//(*ir_list)[2].irmain.UP_NODE_SITE_ID =    34534;
	//(*ir_list)[2].irmain.DN_NODE_SITE_ID =    43245;
	//(*ir_list)[2].irmain.DIST_TO_UPNODE =  3.4;
	//(*ir_list)[2].irmain.CONGT_STATUS =  1;
	//(*ir_list)[2].irmain.CONGT_START_TIME = 5345346342;
	//(*ir_list)[2].irmain.CONGT_END_TIME = 0;
	//(*ir_list)[2].irmain.Q_END_POINT =  1.4;
	//(*ir_list)[2].irmain.Q_END_X_COOR = 1234;
	//(*ir_list)[2].irmain.Q_END_Y_COOR = 1234;
	//(*ir_list)[2].irmain.simulated = false;

	//(*ir_list)[3].irmain.IR_ID = IR_ID + 3;
	//(*ir_list)[3].irmain.ELS_ID1 = 1234;
	//(*ir_list)[3].irmain.ELS_ID2 = 1234;
	//(*ir_list)[3].irmain.ZONE_ID = 4;
	//(*ir_list)[3].irmain.ROAD_NAME = (const char *)"UPPER BUKIT TIMAH ROAD";
	//(*ir_list)[3].irmain.UP_POINT = 2.4;
	//(*ir_list)[3].irmain.DN_POINT = 2.4;
	//(*ir_list)[3].irmain.LOC_TYPE = 3;
	//(*ir_list)[3].irmain.LOC_CODE = 2;
	//(*ir_list)[3].irmain.VERI_STATE = 1;
	//(*ir_list)[3].irmain.LANE_BLOCKAGE = (const char*) "19999991121";
	//(*ir_list)[3].irmain.END_TIME = 0;
	//(*ir_list)[3].irmain.DIR = 1;
	//(*ir_list)[3].irmain.CAUSE = -1;
	//(*ir_list)[3].irmain.UP_NODE_ID =    23423;
	//(*ir_list)[3].irmain.DN_NODE_ID =    54533;
	//(*ir_list)[3].irmain.UP_NODE_SITE_ID =    34534;
	//(*ir_list)[3].irmain.DN_NODE_SITE_ID =    43245;
	//(*ir_list)[3].irmain.DIST_TO_UPNODE =  3.4;
	//(*ir_list)[3].irmain.CONGT_STATUS =  1;
	//(*ir_list)[3].irmain.CONGT_START_TIME = 5345346342;
	//(*ir_list)[3].irmain.CONGT_END_TIME = 0;
	//(*ir_list)[3].irmain.Q_END_POINT =  1.4;
	//(*ir_list)[3].irmain.Q_END_X_COOR = 1234;
	//(*ir_list)[3].irmain.Q_END_Y_COOR = 1234;
	//(*ir_list)[3].irmain.simulated = false;

	//bEditable = 1;

	//return TRUE;
}

long CCorbaIwClient::IR_Finish(const char * user_id, long ir_id)
{
	log.Message("CCorbaIwClient::IR_Finish() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_IR_Finish(user_id, ir_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - IR Finish: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - IR Finish", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

BOOL CCorbaIwClient::ReleaseIR(const char *user_id, long ir_id)
{
	log.Message("CCorbaIwClient::ReleaseIR() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_ReleaseIR(user_id, ir_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Release IR: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		// Insert Error into Log
		log.InsertExceptionError("Release IR :", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCurrentIRUser(CString current_userid,
		int irID,
		::CORBA::String_var &old_userid,
		::CORBA::String_var &iwID)
{
	log.Message("CCorbaIwClient::GetCurrentIRUser() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetCurrentIRUser(current_userid, irID, old_userid, iwID);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Get Current IR User: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		log.InsertExceptionError("IR - Get Current IR User: ", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//			Login/Logout Functions
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Login(CString UserID,
		CString IWID,
		unsigned short *zoneCheck,
		int zoneNo, CString profile,
		CString profile_desc,
		short training_flag)
{
	log.Message("CCorbaIwClient::Login() starts", "");
	::CORBA::Long lReturn;
	/*
	 0 stands for non-occupied or non-selected
	 1 stands for occupied,
	 2 stands for selected
	 */

	IWID.MakeLower();

	try
	{
		if (corbaClient == NULL)
			return FALSE;

		::itransport::OctetList Zone;
		if (zoneNo >=0)
			Zone.length(zoneNo);
		else
			return FALSE;

		int i(0);

		for (BYTE j=0; j < NoOfZone; j++)

		{
			if (zoneCheck[j] == ZONE_SELECTED)
			{
				Zone[i] = j;
				i++;
			}
		}

		lReturn = corbaClient->CO_User_Login(IWID,
				UserID,
				Zone,
				profile,
				profile_desc,
				training_flag);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("User Login", CCorbaIW::handle_exception(e));
		return FALSE;
	}
	if (lReturn == 0) // log in successfully.
	{
		CanViewDuplicateAlarm(UserID);
		// 01/01/2006
		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient:Login"), _T("User:" + UserID +" Log in Successfully"));
		return TRUE;
	}
	else
	{
		return FALSE;
	}
}

BOOL CCorbaIwClient::Logout(CString UserID, CString IWID)
{
	log.Message("CCorbaIwClient::Logout() starts", "");
	::CORBA::Long lReturn;

	if (corbaClient == NULL)
		return FALSE;
	try{
		lReturn = corbaClient->CO_User_Logout(IWID, UserID);
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError("User Logout", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0){
		// 01/01/2006
		log.InsertLog(_T("iw corba"), _T("CCorbaIwClient:Logout"), _T("User:" + UserID +" Log out Successfully"));
		return TRUE;
	}
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetIWUSerInfo(::itransport:: ZoneIwUserInfoStructSeq_out _UserInfo)
{
	log.Message("CCorbaIwClient::GetIWUSerInfo() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_CurrentZoneIwUserInfo(_UserInfo);
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get User Infor: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get User Infor ", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Switch_IFM(const char* user_id, short onoff)
{
	log.Message("CCorbaIwClient::Switch_IFM() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Switch_TEM(user_id, onoff);
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Switch TEM: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Switch TEM: ", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Force_User_Logout(CString superuser_id, CString user_id) // in case user cannot logout due to IW crash
{
	log.Message("CCorbaIwClient::Force_User_Logout() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Force_User_Logout(superuser_id, user_id);
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Force User Logout: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Force User Logout ", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//			User Configuration Functions
// ------------------------------------------------------------------------- //
// Configuration: IW User (IW to store the data to non-geo database)
BOOL CCorbaIwClient::GetConfig_IWUser(::itransport::IWUserConfigStructSeq_var &iw_user_lst)
{
	log.Message("CCorbaIwClient::GetConfig_IWUser() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_IWUser(iw_user_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");

		log.InsertExceptionError("Get IW User Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_IWFunc(::itransport::IWFuncConfigStructSeq_var &iw_func_lst)
{
	log.Message("CCorbaIwClient::GetConfig_IWFunc() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_IWFunc(iw_func_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get IW User Function: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get IW User Function", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_IWUserProfile(::itransport::IWUserProfileConfigStructSeq_var &profile_lst)
{
	log.Message("CCorbaIwClient::GetConfig_IWUserProfile() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_IWUserProfile(profile_lst.out());
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get IW User Profile: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get IW User Profile", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Add_IWUser(CString userid, ::itransport::IWUserConfigStruct_var &iw_user_info)
{
	log.Message("CCorbaIwClient::Add_IWUser() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_IWUser(userid, iw_user_info.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Add IW User: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Add IW User", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Modify_IWUser(CString userid, ::itransport::IWUserConfigStruct_var &iw_user_info)
{
	log.Message("CCorbaIwClient::Modify_IWUser() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_IWUser(userid, iw_user_info.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Modify IW User: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Modify IW User", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Delete_IWUser(CString userid, CString iw_user_id)
{
	log.Message("CCorbaIwClient::Delete_IWUser() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_IWUser(userid, iw_user_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Delete IW User: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Delete IW User", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Add_IWUserProfile(CString userid, ::itransport::IWUserProfileConfigStruct_var &profile_info)
{
	log.Message("CCorbaIwClient::Add_IWUserProfile() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_IWUserProfile(userid, profile_info.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Add IW User Profile: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Add IW User Profile", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Modify_IWUserProfile(CString userid, ::itransport::IWUserProfileConfigStruct_var &profile_info)
{
	log.Message("CCorbaIwClient::Modify_IWUserProfile() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_IWUserProfile(userid, profile_info.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Modify IW User Profile: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Modify IW User Profile", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Delete_IWUserProfile(CString userid, CString profile_id)
{
	log.Message("CCorbaIwClient::Delete_IWUserProfile() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_IWUserProfile(userid, profile_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Delete IW User Profile: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Delete IW User Profile", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//			EMAS Configuration Functions
// ------------------------------------------------------------------------- //
// Configuration: TTD Threshold (IW to store the data to non-geo database)
BOOL CCorbaIwClient::GetConfig_TTDThreshold(::itransport::TTDThresholdStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_TTDThreshold() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_TTDThreshold(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TTD Threshold Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TTD Threshold Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TTDThreshold(CString eqt_id, ::itransport::TTDThresholdStruct_var &var)
{
	log.Message("CCorbaIwClient::Get_TTDThreshold() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_TTDThreshold(eqt_id, var.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TTD Threshold: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TTD Threshold", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Modify_TTDThreshold(CString userid, CString eqt_id, ::itransport::TTDThresholdStruct_var &var)
{
	log.Message("CCorbaIwClient::Modify_TTDThreshold() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_TTDThreshold(userid, eqt_id, var.in());
	}
	catch(const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Modify TTD Threshold: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Modify TTD Threshold", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// Configuration: Pictogram (IW to store the data to non-geo database)
BOOL CCorbaIwClient::GetConfig_PicCode(::itransport::PicCodeStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_PicCode() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_PicCode(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get Pictogram Code Configuration: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Pictogram Code Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Add_PicCode(CString userid, ::itransport::PicCodeStruct_var &var)
{
	log.Message("CCorbaIwClient::Add_PicCode() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_PicCode(userid, var.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Add Pictogram Code: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Add Pictogram Code", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Modify_PicCode(CString userid, ::itransport::PicCodeStruct_var &var)
{
	log.Message("CCorbaIwClient::Modify_PicCode() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_PicCode(userid, var.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Modify Pictogram Code: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Modify Pictogram Code", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Delete_PicCode(CString userid, short code_id)
{
	log.Message("CCorbaIwClient::Delete_PicCode() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_PicCode(userid, code_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Delete Pictogram Code: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Delete Pictogram Code", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//added ver 6.29 by H.B.
BOOL CCorbaIwClient::GetFactor_TTDThreshold(::CORBA::Float_out _max_factor, ::CORBA::Float_out _min_factor)
{
	log.Message("CCorbaIwClient::GetFactor_TTDThreshold() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetFactor_TTDThreshold(_max_factor, _min_factor);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TTD Threshold Factor: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TTD Threshold Factor", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// Configuration: VMS Default Messages
BOOL CCorbaIwClient::Get_VMSDefMsg(CString eqt_id, ::CORBA::String_var &def_msg)
{
	log.Message("CCorbaIwClient::Get_VMSDefMsg() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try {
		if (corbaClient == NULL)
			return FALSE;
			lReturn = corbaClient->CO_Get_VMSDefMsg(eqt_id, def_msg);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get VMS Default Message: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get VMS Default Message", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_VMSDefMsg_By_Eway(CString vms_type, short eway_code, ::itransport::StringList_var &eqt_id_lst, ::itransport::StringList_var &def_msg_lst)
{
	log.MessageFormat("CCorbaIwClient::Get_VMSDefMsg_By_Eway() starts", "VMS Type:%s, Eway code:%d", vms_type, eway_code);
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_VMSDefMsg_By_Eway(vms_type, eway_code, eqt_id_lst, def_msg_lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get " + vms_type + " Default Message By Expressway: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get " + vms_type + " Default Message By Expressway", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Modify_VMSDefMsg(CString userid, CString eqt_id, CString def_msg)
{
	log.Message("CCorbaIwClient::Modify_VMSDefMsg() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_VMSDefMsg(userid, eqt_id, def_msg);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Modify VMS Default Message: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Modify VMS Default Message", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEway_Config_VMS_Lib(CString sUserID, ::itransport::Eway_Config_VMS_Lib_Seq_var &seqvar)	//*YL* 041101
{
	log.Message("CCorbaIwClient::GetEway_Config_VMS_Lib() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetEway_Config_VMS_Lib(sUserID, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get Expressway Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Expressway Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEac_Config_VMS_Lib(CString sUserID, ::itransport::Eac_Config_VMS_Lib_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetEac_Config_VMS_Lib() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetEac_Config_VMS_Lib(sUserID, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EA - Get EAC Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EA - Get EAC Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetPgs_Config_VMS_Lib(CString sUserID, ::itransport::Pgs_Config_VMS_Lib_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetPgs_Config_VMS_Lib() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetPgs_Config_VMS_Lib(sUserID, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EA - Get PGS Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EA - Get PGS Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_Eway(::itransport::EWayConfigStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_Eway() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_Eway(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get Expressway Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Expressway Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_VmsMsgCate(::itransport::VMSMsgCateStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_VmsMsgCate() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_VmsMsgCate(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get VMS Message Category: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get VMS Message Category", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Add_VMSCategory(CString sCurrentUserID, CString sCategory_Name, ::CORBA::Long_out cate_lbl)
{
	log.Message("CCorbaIwClient::Add_VMSCategory() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_VMSCategory(sCurrentUserID, sCategory_Name, cate_lbl);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Add VMS Message Category: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Add VMS Message Category", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Delete_VMSCategory(CString sCurrentUserID, long lCatagory_Label)
{
	log.Message("CCorbaIwClient::Delete_VMSCategory() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_VMSCategory(sCurrentUserID, lCatagory_Label);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Delete VMS Message Category: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Delete VMS Message Category", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Rename_VMSCategory(CString userid, long cate_lbl, CString cate_name)
{
	log.Message("CCorbaIwClient::Rename_VMSCategory() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Rename_VMSCategory(userid, cate_lbl, cate_name);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Rename VMS Message Category: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Rename VMS Message Category", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TIPLibrary(short eway_code, long cate, ::itransport::T_TIP_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TIPLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetTIPLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TIP Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("EMAS - Get TIP Library", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TEPLibrary(short eway_code, long cate, ::itransport::T_TEP_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TEPLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetTEPLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TEP Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("EMAS - Get TEP Library", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TTPLibrary(short eway_code, long cate, ::itransport::T_TTP_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TTPLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetTTPLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TTP Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("EMAS - Get TTP Library", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_RVMSLibrary(short eway_code, long cate, ::itransport::T_RVMS_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_RVMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetRVMSLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get RVMS Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get RVMS Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_CVMSLibrary(short eway_code, long cate, ::itransport::T_CVMS_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_CVMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetCVMSLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get CVMS Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get CVMS Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_VMS1Library(short eway_code, long cate, ::itransport::T_VMS1_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_VMS1Library() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetVMS1Library(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get VMS1 Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get VMS1 Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_VMS2Library(short eway_code, long cate, ::itransport::T_VMS2_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_VMS2Library() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetVMS2Library(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get VMS2 Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get VMS2 Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TIDLibrary(short eway_code, long cate, ::itransport::T_TID_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TIDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_TIDLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TID Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TID Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TMDLibrary(short eway_code, long cate, ::itransport::T_TMD_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TMDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_TMDLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TMD Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TMD Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TEDLibrary(short eway_code, long cate, ::itransport::T_TED_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TEDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_TEDLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TED Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TED Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_TTDLibrary(short eway_code, long cate, ::itransport::T_TTD_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TTDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_TTDLibrary(eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get TTD Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get TTD Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_ST_Default_AVMS_Color(::CORBA::String_var &colorStr)
{
	log.Message("CCorbaIwClient::Get_ST_Default_AVMS_Color() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_ST_Default_VMS_Color(itransport::ST_AVMS, colorStr);
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ST - Get ST Default AVMS Color: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("ST - Get ST Default AVMS Color", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_ST_Default_EVMS_Color(::CORBA::String_var &colorStr)
{
	log.Message("CCorbaIwClient::Get_ST_Default_EVMS_Color() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_ST_Default_VMS_Color(itransport::ST_EVMS, colorStr);
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ST - Get ST Default EVMS Color: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("ST - Get ST Default EVMS Color", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TIDLibrary(CString userid, short eway_code, long cate, ::itransport::T_TID_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TIDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_TIDLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TID Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update TID Library List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TMDLibrary(CString userid, short eway_code, long cate, ::itransport::T_TMD_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TMDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_TMDLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TMD Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update TMD Library List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TEDLibrary(CString userid, short eway_code, long cate, ::itransport::T_TED_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TEDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_TEDLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TED Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update TED Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TTDLibrary(CString userid, short eway_code, long cate, ::itransport::T_TTD_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TTDLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_TTDLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TTD Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update TTD Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TIPLibrary(CString userid, short eway_code, long cate, ::itransport::T_TIP_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TIPLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListTIPLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TIP Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("EMAS - Update TIP Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TEPLibrary(CString userid, short eway_code, long cate, ::itransport::T_TEP_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TEPLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListTEPLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TEP Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("EMAS - Update TEP Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_TTPLibrary(CString userid, short eway_code, long cate, ::itransport::T_TTP_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_TTPLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListTTPLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update TTP Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("EMAS - Update TTP Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_RVMSLibrary(CString userid, short eway_code, long cate, ::itransport::T_RVMS_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_RVMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListRVMSLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update RVMS Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update RVMS Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_CVMSLibrary(CString userid, short eway_code, long cate, ::itransport::T_CVMS_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_CVMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListCVMSLibrary(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update CVMS Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update CVMS Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_VMS1Library(CString userid, short eway_code, long cate, ::itransport::T_VMS1_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_VMS1Library() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListVMS1Library(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update VMS1 Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update VMS1 Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_VMS2Library(CString userid, short eway_code, long cate, ::itransport::T_VMS2_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::UpdateList_VMS2Library() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateListVMS2Library(userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Update VMS2 Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Update VMS2 Library List", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Import_VMSLibrary(CString userid, const ::itransport::StringSeq& msg_lst)
{
	log.Message("CCorbaIwClient::Import_VMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Import_VMSLibrary(userid, msg_lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - VMS Library Import: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - VMS Library Import ", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Export_VMSLibrary(CString userid, ::itransport::StringSeq_var &msg_lst)
{
	log.Message("CCorbaIwClient::Export_VMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Export_VMSLibrary(userid, msg_lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - VMS Library Export: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - VMS Library Export ", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//			Equipment Mapping Functions
// ------------------------------------------------------------------------- //
// Configuration: Map (IW to store the non-geo data to non-geo database)
BOOL CCorbaIwClient::GetConfig_EmasEquipMapping(::itransport::EmasEqtLinkMappingStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_EmasEquipMapping() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_EmasEquipMapping(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Equipment Mapping Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Equipment Mapping Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_Zone(::itransport::ZoneStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_Zone() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_Zone(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Zone Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Zone Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_ZoneCoverage(::itransport::ZoneCoverageSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_ZoneCoverage() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_ZoneCoverage(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Zone Coverage List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Zone Coverage List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_GlideRegion(::itransport::RegionStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_GlideRegion() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_GlideRegion(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Glide Region Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Glide Region Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_SaDetMapping(::itransport::GlideSaDetMappingStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_SaDetMapping() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_SaDetMapping(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get SA Det. Mapping Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get SA Det. Mapping Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_FireAreaPlanMapping(::itransport::FireAreaPlanMappingSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_FireAreaPlanMapping() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_FireAreaPlanMapping(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Fire Area Plan Mapping Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Fire Area Plan Mapping Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// Configuration: PTZ Camera Locking
BOOL CCorbaIwClient::GetConfig_PTZLockStatus(::itransport::StringSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_PTZLockStatus() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_PTZLockStatus(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get PTZ Lock Status Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get PTZ Lock Status Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Set_PTZLockStatus(CString userid, CString eqt_id, short lock_stat) //1- lock, 0-unlock
{
	log.Message("CCorbaIwClient::Set_PTZLockStatus() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Set_PTZLockStatus(userid, eqt_id, lock_stat);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Set PTZ Lock Status Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Set PTZ Lock Status Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//Configuration: EMAS Avalanche Filter
BOOL CCorbaIwClient::EMAS_Avalanche_Filter(CString User_Id,
		CString Command_Id,
		::itransport::AvalanchFilterStruct _arg_filter)
{
	log.Message("CCorbaIwClient::EMAS_Avalanche_Filter() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EMAS_Avalanche_Filter(User_Id, Command_Id, _arg_filter);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - PMCS Filtering: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - PMCS Filtering", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_AvalancheFilter(::itransport::AvalanchFilterStruct& _arg_filter)
{
	log.Message("CCorbaIwClient::Get_AvalancheFilter() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if(corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_AvalancheFilter(_arg_filter);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get PMCS Filtering: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get PMCS Filtering", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_EqtListITS(CString EqtType, CString its_id, ::itransport::EMASEqtInfoStructSeq_var &seqvar)
{
	log.MessageFormat("CCorbaIwClient::Get_EqtListITS()", "starts. EqtType - [%s], ItsId - [%s]", EqtType, its_id);
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_EquipmentList(EqtType, its_id, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
	//catch (...){
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ITS: " + its_id + "  - Get Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_EqtListEA(CString equipType, ::itransport::EAEqtInfoStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_EqtListEA() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetEAEquipmentList(equipType, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EA - Get Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EA - Get Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;

	//seqvar = new ::itransport::EAEqtInfoStructSeq;
	//if (equipType == "RVMS")
	//{
		//seqvar->length(2);
		//(*seqvar)[0].EQT_ID =(const char*)"rvms_501331";
		//(*seqvar)[0].EQT_NAME = (const char*)"rvms 501331";
		//(*seqvar)[0].Tagging = 1;
		//(*seqvar)[0].EAC_CODE = 0;
		//(*seqvar)[0].roadName = (const char*)"Woodlands Avenue 3";
		//(*seqvar)[0].DIR = 1;
		//(*seqvar)[0].KM_MARK = 5.8;
		//(*seqvar)[0].ZONE_ID = 4;

		//(*seqvar)[1].EQT_ID = (const char*)"rvms_501332";
		//(*seqvar)[1].EQT_NAME = (const char*)"rvms 501332";
		//(*seqvar)[1].Tagging = 1;
		//(*seqvar)[1].EAC_CODE = 0;
		//(*seqvar)[1].roadName = (const char*)"Woodlands Avenue 3";
		//(*seqvar)[1].DIR = 1;
		//(*seqvar)[1].KM_MARK = 5.8;
		//(*seqvar)[1].ZONE_ID = 4;
	//}
	//return TRUE;
}

BOOL CCorbaIwClient::Get_EqtListPGS(CString equipType, ::itransport::PGSEqtInfoStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_EqtListPGS() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetPGSEquipmentList(equipType, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "PGS - Get Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PGS - Get Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_EqtListItpt(CString equipType, ::itransport::ItptEqtInfoStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_EqtListItpt() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetItptEquipmentList(equipType, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Itpt - Get Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Itpt - Get Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}
/////////////////////////Old Function   //////////////////////
/*BOOL CCorbaIwClient::Get_EqtList(CString EqtID,::itransport::EMASEqtInfoStructSeq_var &seqvar)
{	
	CIWErrorLog log;
	log.Message("CCorbaIwClient::Get_EqtList() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_EqtList(EqtID, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}*/

BOOL CCorbaIwClient::Get_TaggedEqtList(::itransport::EMASEqtInfoStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_TaggedEqtList() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_TaggedEqtList(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get Tagged Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Tagged Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_Hist_EquipmentStatus(CString sUserID,
		::CORBA::LongLong StartDate,
		::CORBA::LongLong EndDate,
		::itransport::His_Equip_Status_Seq_out Equip_Status_List)
{
	log.Message("CCorbaIwClient::Get_Hist_EquipmentStatus() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	itransport::His_Equip_Status_Seq_var lvar;
	::CORBA::LongLong sDate, eDate;
	try
	{
		if (corbaClient == NULL)
			return FALSE;

		sDate = StartDate *1000;
		eDate = EndDate * 1000;

		lReturn = corbaClient->CO_Get_Hist_EquipmentStatus(sUserID, sDate, eDate, Equip_Status_List);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Equipment Status History Record: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Equipment Status History Record: ", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::EMAS_Strategy_Ctrl(CString User_ID, CString EquipID, CString CtrlTypeCode, CString NewValue)
{
	log.Message("CCorbaIwClient::EMAS_Strategy_Ctrl() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EMAS_Strategy_Ctrl(User_ID, EquipID, CtrlTypeCode, NewValue);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - EMAS Strategy Control: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - EMAS Strategy Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_EmasToggleDuration(CString EquipType, ::CORBA::Short &sDuration, bool suppressErrDlg)
{
	log.MessageFormat("CCorbaIwClient::Get_EmasToggleDuration() starts", "EquipType - [%s]", EquipType);
	::CORBA::Long lReturn;
	
	try
	{
		if (corbaClient == NULL)
		{
			return FALSE;
		}

		log.InsertLog("Function","Get_EmasToggleDuration()",EquipType);
		lReturn = corbaClient->CO_GetEmasToggleDuration(EquipType, sDuration);
	}
	catch (const CORBA::Exception& e) {
		if (!suppressErrDlg)
		{
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle.Format("CORBA Exception");
			ErrorDlg.m_sMsg = "Get EMAS toggle duration:" + CCorbaIW::handle_exception(e);
			ErrorDlg.DoModal();
		}

		// Insert Error into Log
		log.InsertExceptionError("Get EMAS toggle duration", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Set_EmasToggleDuration(CString UserId, CString EquipType, short sDuration)
{
	log.MessageFormat("CCorbaIwClient::Set_EmasToggleDuration() starts", "UserId - [%s], EquipType - [%s]", UserId, EquipType);
	::CORBA::Long lReturn;
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_SetEmasToggleDuration
			(
			UserId,
			EquipType,
			sDuration
			);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Set EMAS toggle duration "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Set EMAS toggle duration", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::EMASRemoteControl(CString  User_ID, CString Cmd_ID,
									 itransport::RemoteControl_var& remoteCtrlData)
{
	log.Message("CCorbaIwClient::EMASRemoteControl(CString, CString, itransport::RemoteControl_var&) starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_EMAS_Full_Graphic_Remote_Ctrl
			(User_ID, Cmd_ID, remoteCtrlData);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Remote Control "+ CCorbaIW::handle_exception(e);
		CORBA::SystemException* sys_excep;
		sys_excep = CORBA::SystemException::_downcast((CORBA::Exception*)&e);
		if (sys_excep != NULL)
			ErrorDlg.m_sMsg+=  "\n Minor code = " + StringUtil::toString((long)sys_excep->minor()) + "\n Completion code = " + StringUtil::toString((long)sys_excep->completed());

		ErrorDlg.DoModal();

		log.InsertExceptionError("EMAS Full Graphic - Remote Control", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_VideoMonitorList(::itransport::VideoMonitorInfoStructSeq_var &eqt_lst)
{
	log.Message("CCorbaIwClient::Get_VideoMonitorList() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_VideoMonitorList(eqt_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "EMAS - Get Video Monitor List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("EMAS - Get Video Monitor List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// Traffic Alert
BOOL CCorbaIwClient::TrafficAlert_Ack(CString user_id, CString alert_id, char cAckType)
{
	log.Message("CCorbaIwClient::TrafficAlert_Ack() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_TrafficAlert_Ack((LPCTSTR)user_id, (LPCTSTR)alert_id, cAckType);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Traffic Alert Acknowledge: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Traffic Alert Acknowledge", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetHistTrafficAlerts(CString AlertSource, ::CORBA::LongLong StartDate, ::CORBA::LongLong EndDate,
		::itransport::Traffic_Alert_Seq_out Alert_Lst)
{
	log.Message("CCorbaIwClient::GetHistTrafficAlerts() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetHistTrafficAlerts(AlertSource, StartDate, EndDate, Alert_Lst);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Historic Traffic Alerts: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Historic Traffic Alerts", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

long CCorbaIwClient::ViewTrafficAlert(CString userID, CString alertID, CString monitorID)
{
	log.Message("CCorbaIwClient::ViewTrafficAlert() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_ViewTrafficAlert(userID, alertID, monitorID);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "View Traffic Alerts: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("View Traffic Alerts", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return lReturn;
}

long CCorbaIwClient::GetAlertSnapshot(CString userID, CString alertId)
{
	log.Message("CCorbaIwClient::GetAlertSnapshot() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetAlertSnapshot(userID, alertId);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Alert Snapshot: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Alert Snapshot", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return lReturn;
}

long CCorbaIwClient::GetEmasAlertSnapshot(CString userID, CString alertId, ::itransport::byteSeq_out snapshotFile)
{
	log.Message("CCorbaIwClient::GetEmasAlertSnapshot() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetEmasImageSnapshot(userID, alertId, snapshotFile);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Alert Snapshot: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Emas Image Snapshot", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return lReturn;
}

BOOL CCorbaIwClient::AckTechAlarm(const char *userid, const char *alarmID)
{
	log.Message("CCorbaIwClient::AckTechAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_TechAlarm_Ack(userid, alarmID);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Technical Alarm Acknowledge: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Technical Alarm Acknowledge", CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::ClearTechAlarm(const char *userid, const char *alarmID)
{
	log.Message("CCorbaIwClient::ClearTechAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if(corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_TechAlarm_Clear(userid, alarmID );
	}

	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Clear Technical Alarm: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Clear Technical Alarm", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::TechAlarm_False(const char *userid, const char *alarmID)
{
	log.Message("CCorbaIwClient::TechAlarm_False() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_TechAlarm_False(userid, alarmID );
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "False Technical Alarm: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("False Technical Alarm", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Reading_Alarm_Ack(const char *userid, const char *alarmID)
{
	log.Message("CCorbaIwClient::Reading_Alarm_Ack() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Reading_Alarm_Ack(userid, alarmID );
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Reading Alarm Acknowledge: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Reading Alarm Acknowledge", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::ClearReadingAlarm(const char *userid, const char *alarmID)
{
	log.Message("CCorbaIwClient::ClearReadingAlarm() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_ReadingAlarm_Clear(userid, alarmID );
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Clear Reading Alarm: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Clear Reading Alarm", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_GlideSite(itransport::GlideSiteStructSeq_out glide_site_list)
{
	log.Message("CCorbaIwClient::GetConfig_GlideSite() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_GlideSite(glide_site_list);

		if (lReturn == 0)
			return TRUE;
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Glide Site Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Glide Site Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// --------------- System admin reload the OIE property file --------------- //
BOOL CCorbaIwClient::ReloadOIEPropertyFile(const char * user_id)
{
	log.Message("CCorbaIwClient::ReloadOIEPropertyFile() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Reload_OIE_Prop(user_id);

		if (lReturn == 0)
			return TRUE;
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Reload OIE Property File: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Reload OIE Property File", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// This function not used any more
// 08/07/2004
long CCorbaIwClient::IPRequest(const char * userid, long ir_id)
{
	log.Message("CCorbaIwClient::IPRequest() starts", "");
	::CORBA::Long lReturn(-1);

	CIWApp *pApp = (CIWApp *) AfxGetApp();

	if (corbaClient == NULL)
		return FALSE;
	try
	{
		//		lReturn = corbaClient->CO_IPRequest(userid, ir_id);
		return lReturn;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("CCorbaIwClient::IPRequest", CCorbaIW::handle_exception(e));
		return -1;
	}
}

// ------------------------------------------------------------------------- //
//	IR Label Configuration functions, added by Wong SY on 28 Sep 2003
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::UpdateList_IrLabelData(CString UserID, itransport::IR_Label Type, ::CORBA::Any &LabelData)
{
	log.Message("CCorbaIwClient::UpdateList_IrLabelData() starts", "");
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_IrLabelData(UserID, Type, LabelData);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Update Label Data List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - Update Label Data List", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}
// --------------- IR Label Configuration End ------------------------------ //

// ------------------------------------------------------------------------- //
//			Glide Control Functions, added by Leong HC on 01 Sep 2003
// ------------------------------------------------------------------------- //
// --------------- Glide Configuration Data -------------------------------- //
int CCorbaIwClient::GetRegionDetails(::itransport::RegionStructSeq_out Reg_list)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_GetConfig_GlideRegion(Reg_list);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Region Details: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Region Details", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetSiteInventory(::CORBA::Long SiteID, ::CORBA::String_var &TelLineNum)
{
	log.Message("CCorbaIwClient::GetSiteInventory() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_SiteInventory(SiteID, TelLineNum);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Site Inventory: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Site Inventory", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetConfigCyclePlan(const char* RegionID, ::CORBA::UShort SSID, itransport::CyclePlanStructSeq_out CycPlan_list)
{
	::CORBA::Long lReturn(-1);
	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_GetConfig_CyclePlans(RegionID, SSID, CycPlan_list);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Cycle Plan Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Cycle Plan Configuration", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetConfigSplitPlan(::CORBA::UShort SiteID, ::itransport::SiteSplitPlanStruct_out SpPlan_list)
{
	log.Message("CCorbaIwClient::GetConfigSplitPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		//AfxMessageBox("Before calling oie");
		lReturn = corbaClient->CO_GetConfig_SplitPlans(SiteID, SpPlan_list);
		//AfxMessageBox("After calling oie");
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Split Plan Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Split Plan Configuration", CCorbaIW::handle_exception(e));

		return (-1);
	}
	catch (CMemoryException* ex)
	{
		AfxMessageBox("Out of memory exception");
		ex->Delete();
	}
	catch (...) {
		log.InsertExceptionError("Glide - Get Split Plan Configuration", "Unknown exception");
	}
	return lReturn;
}

int CCorbaIwClient::GetConfigOffsetPlan(::CORBA::UShort SiteID, ::itransport::SiteOffsetPlanStructSeq_out OffPlan_list)
{
	log.Message("CCorbaIwClient::GetConfigOffsetPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_GetConfig_SiteOffsetPlans(SiteID, OffPlan_list);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Offset Plan Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Offset Plan Configuration", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetConfigLinkPlan(const char* RegionID, ::CORBA::UShort SSID, ::itransport::LinkPlanStructSeq_out LinkPlan_list)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_GetConfig_LinkPlans(RegionID, SSID, LinkPlan_list);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Link Plan Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Link Plan Configuration", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetASPChangeLimit(::CORBA::Short &Limit)
{
	log.Message("CCorbaIwClient::GetASPChangeLimit() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_APS_Change_Limit(Limit);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get APS Change Limit: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get APS Change Limit", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetLockTimeDuration(::CORBA::Short &Duration) // Leong HC 08/10
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_Lock_Duration(Duration);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Lock Time Duration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Lock Time Duration", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int	CCorbaIwClient::GetSitePhaseTime(::CORBA::Long SiteID, ::itransport::StringList_out PhaseID_List, ::itransport::LongList_out PhaseTime_List)
{
	log.Message("CCorbaIwClient::GetSitePhaseTime() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_SitePhaseTime(SiteID, PhaseID_List, PhaseTime_List);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Get Site Phase Time: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Get Site Phase Time", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

// --------------- Control Functions --------------------------------------- //
int CCorbaIwClient::SetGlidePlan(CString PlanType, CString UserID, ::CORBA::Long SiteID, ::CORBA::UShort LockTime, ::CORBA::UShort PlanID, ::CORBA::UShort Offset)
{
	log.Message("CCorbaIwClient::SetGlidePlan() starts", "");
	::CORBA::UShort lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);

		// Plan ID = cycleTime, splitPlan, offsetPlan, linkPlan or select for the respective plans
		if (PlanType.Compare("CYCLETIME") == 0)
			lReturn = corbaClient->CO_GLIDE_SetCycleTime(UserID, SiteID, PlanID, LockTime);
		else if (PlanType.Compare("SPLITPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_SetSplitPlan(UserID, SiteID, PlanID, LockTime);
		else if (PlanType.Compare("OFFSETPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_SetOffsetPlan(UserID, SiteID, PlanID, LockTime);
		else if (PlanType.Compare("LINKPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_SetLinkPlan(UserID, SiteID, PlanID, Offset, LockTime);
		else if (PlanType.Compare("MDPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_SetMD(UserID, SiteID, PlanID, LockTime);
	}
	catch (const CORBA::Exception& e)
	{
		// Insert Error into Log

		CString		sSystem;
		sSystem.Format("Glide - Set %s Plan", PlanType);
		log.InsertExceptionError(sSystem, CCorbaIW::handle_exception(e));

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = sSystem+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::SetActiveSplitPlan(CString UserID, ::CORBA::Long SiteID, ::CORBA::UShort LockTime, ::CORBA::Char PhaseID, ::CORBA::Short SplitChange, ::CORBA::UShort ChangeType)
{
	log.Message("CCorbaIwClient::SetActiveSplitPlan() starts", "");
	::CORBA::UShort lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_GLIDE_SetActivePhaseSplit(UserID, SiteID, PhaseID, SplitChange, ChangeType, LockTime);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Glide - Set Active Split Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Glide - Set Active Split Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::ClearGlidePlan(CString PlanType, CString UserID, ::CORBA::Long SiteID)
{
	::CORBA::UShort lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);

		if (PlanType.Compare("CYCLETIME") == 0)
			lReturn = corbaClient->CO_GLIDE_ClearCycleTimeLock(UserID, SiteID);
		else if (PlanType.Compare("SPLITPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_ClearSplitPlanLock(UserID, SiteID);
		else if (PlanType.Compare("OFFSETPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_ClearOffsetPlanLock(UserID, SiteID);
		else if (PlanType.Compare("LINKPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_ClearLinkPlanLock(UserID, SiteID);
		else if (PlanType.Compare("APSPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_ClearActivePhaseSplitLock(UserID, SiteID);
		else if (PlanType.Compare("MDPLAN") == 0)
			lReturn = corbaClient->CO_GLIDE_ClearMDLock(UserID, SiteID);
	}
	catch (const CORBA::Exception& e)
	{
		// Insert Error into Log

		CString		sSystem;
		sSystem.Format("Glide - Clear %s Plan", PlanType);
		log.InsertExceptionError(sSystem, CCorbaIW::handle_exception(e));

		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = sSystem+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		return (-1);
	}
	return lReturn;
}
// ------------------------------------------------------------------------- //
//			Glide Control Functions, added by Leong HC on 01 Sep 2003
// ------------------------------------------------------------------------- //

// ------------------------------------------------------------------------- //
//			Predefined Plan Functions, added by Leong HC on 13 Sep 2003
// ------------------------------------------------------------------------- //
// --------------- Configuration Functions --------------------------------- //
/*ver 6.36 - new pp zone*/
int CCorbaIwClient::GetPrdPlanList(::CORBA::Short PPType, ::CORBA::Short PPZone, ::CORBA::Short FireMode, ::CORBA::Short ActivateFlag, ::itransport::PrdPlanHeaderStructSeq_out PP_List)
{
	log.Message("CCorbaIwClient::GetPrdPlanList() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		/*ver 6.36 - new pp zone*/
		lReturn = corbaClient->CO_GetConfig_PrdPlanList(PPType, PPZone, FireMode, ActivateFlag, PP_List);
		int i = PP_List->length();
		log.InsertLog("Getting PrdPlanList", "Number of plans = ",StringUtil::toString(i));
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Get Predefined Plan List: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Get Predefined Plan List", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetFireAreaList(::itransport::StringList_out FireArea_List)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_GetConfig_FireAreaList(FireArea_List);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Get Fire Area List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Get Fire Area List", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetPrdPlan(::CORBA::Long PP_ID, ::itransport::PrdPlanStruct_out PP_CmdList)
{
	log.Message("CCorbaIwClient::GetPrdPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_PrdPlan(PP_ID, PP_CmdList);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Get Predefined Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Get Predefined Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetJetFanList(::itransport::EMJetFanListSeq_out JETFAN_List)
{
	log.Message("CCorbaIwClient::GetPrdPlan() starts", "");
	::CORBA::Long lReturn(-1);
	
	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_JetFanList(JETFAN_List);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "Get Jet Fan List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Get Jet Fan List", CCorbaIW::handle_exception(e));
		
		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetSchPrdPlan(::CORBA::Long PP_ID, ::itransport::SchedulePrdPlanStructSeq_out PP_SchList)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_SchPrdPlan(PP_ID, PP_SchList);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Get Schedule Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Get Schedule Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}
// --------------- Control Functions --------------------------------------- //
int CCorbaIwClient::Add_PrdPlan(const char* UserID, ::itransport::PrdPlanStruct& PP_NewPlan, ::CORBA::Long &PP_ID, ::CORBA::Long &External_ID)
{
	log.Message("CCorbaIwClient::Add_PrdPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Add_PrdPlan(UserID, PP_NewPlan, PP_ID, External_ID);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Add Predefined Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Add Predefined Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::Modify_PrdPlan(const char* UserID, ::itransport::PrdPlanStruct& PP_NewPlan)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Modify_PrdPlan(UserID, PP_NewPlan);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Modify Predefined Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Modify Predefined Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::Delete_PrdPlan(const char* UserID, ::CORBA::Long PP_ID)
{
	log.Message("CCorbaIwClient::Delete_PrdPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Delete_PrdPlan(UserID, PP_ID);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Delete Predefined Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Delete Predefined Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}
// --------------- Activation Functions ------------------------------------ //
int CCorbaIwClient::Activate_PrdPlan(const char* UserID, ::itransport::PrdPlanHeaderStruct PP_ActivatePlan, const char* ExecID, long fireAreaID)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_PrdPlan_Activate(UserID, PP_ActivatePlan, ExecID, fireAreaID);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Activate Predefined Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Activate Predefined Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::Release_PrdPlan(const char* UserID, ::itransport::PrdPlanHeaderStruct PP_ReleasePlan, const char* ExecID)
{
	log.Message("CCorbaIwClient::Release_PrdPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_PrdPlan_Release(UserID, PP_ReleasePlan, ExecID);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Release Predefined Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Release Predefined Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::AddSchedulePrdPlan(const char* UserID, ::itransport::SchedulePrdPlanStruct& PP_NewSch, ::CORBA::Long &Sch_ID)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Add_SchedulePrdPlan(UserID, PP_NewSch, Sch_ID);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Add Schedule Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Add Schedule Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::ModifySchedulePrdPlan(const char* UserID, ::itransport::SchedulePrdPlanStruct& PP_NewSch)
{
	log.Message("CCorbaIwClient::ModifySchedulePrdPlan() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Modify_SchedulePrdPlan(UserID, PP_NewSch);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Modify Schedule Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Modify Schedule Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::DeleteSchedulePrdPlan(const char* UserID, ::CORBA::Long Sch_ID)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Delete_SchedulePrdPlan(UserID, Sch_ID);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Delete Schedule Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Delete Schedule Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetFirePlans(::CORBA::Short FireZone, ::CORBA::Short ActivateFlag, ::itransport::PrdPlanStructSeq_out FP_List)
{
	log.Message("CCorbaIwClient::GetFirePlans() starts", "");
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_FirePlans(FireZone, ActivateFlag, FP_List);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - Get Fire Plan: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - Get Fire Plan", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

int CCorbaIwClient::GetFirePlans_ST(::CORBA::Short FireZone, ::CORBA::Short ActivateFlag, ::itransport::PrdPlanStructSeq_out FP_List)
{
	::CORBA::Long lReturn(-1);

	try
	{
		if (corbaClient == NULL)
			return (-1);
		lReturn = corbaClient->CO_Get_FirePlans_ST(FireZone, ActivateFlag, FP_List);
	}
	catch (const CORBA::Exception& e)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.nType = 1;
		ErrorDlg.m_sTitle.Format("Error");
		ErrorDlg.m_sMsg = "PP - CO_Get_FirePlans_ST: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("PP - CO_Get_FirePlans_ST", CCorbaIW::handle_exception(e));

		return (-1);
	}
	return lReturn;
}

// ------------------------------------------------------------------------- //
//			Get the IR field and label for fax template
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Get_FaxTempl(CString TemplateType, ::itransport::FaxIrItemStructSeq_out FaxIRList)
{
	log.Message("CCorbaIwClient::Get_FaxTempl() starts", "");
	::CORBA::UShort lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_FaxTempl(TemplateType, FaxIRList);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Fax Template: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Fax Template", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Update select the IR field and label for fax template
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Update_FaxTempl(CString UserID, CString TemplateType, ::itransport::FaxIrItemStructSeq &FaxIRList)
{
	log.Message("CCorbaIwClient::Update_FaxTempl() starts", "");
	::CORBA::UShort lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Update_FaxTempl(UserID, TemplateType, FaxIRList);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update Fax Template: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Update Fax Template", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Get the current recipient list from DB
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::GetConfig_Recipients(::itransport::RecipientStructSeq_out RecpList)
{
	log.Message("CCorbaIwClient::GetConfig_Recipients() starts", "");
	::CORBA::UShort lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_Recipients(RecpList);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Recipient Configuration: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Recipient Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Get the current recipient group list from DB
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::GetConfig_RecipientGroups(::itransport::RecipientGroupStructSeq_out GroupList)
{
	log.Message("CCorbaIwClient::GetConfig_RecipientGroups() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_RecipientGroups(GroupList);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Recipient Group Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Recipient Group Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Get the mapping from recipient to group from DB
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::GetConfig_RGMappings(::itransport::RGMappingStructSeq_out RecGrpMapList)
{
	log.Message("CCorbaIwClient::GetConfig_RGMappings() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_RGMappings(RecGrpMapList);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get RG Mapping Configuration: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get RG Mapping Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Update recipients and group mapping
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::UpdateList_RGMapping(CString UserID, ::itransport::RGMappingStructSeq &RecGrpMapList)
{
	log.Message("CCorbaIwClient::UpdateList_RGMapping() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_RGMapping(UserID, RecGrpMapList);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update RG Mapping: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Update RG Mapping", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Add a new recipient to the DB table
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Add_Recipient(CString UserID, ::itransport::RecipientStruct &Recp)
{
	log.Message("CCorbaIwClient::Add_Recipient() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_Recipient(UserID, Recp);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Add a Recipient: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Add a Recipient", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Modify a recipient in the DB table
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Modify_Recipient(CString UserID, ::itransport::RecipientStruct &Recp)
{
	log.Message("CCorbaIwClient::Modify_Recipient() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_Recipient(UserID, Recp);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Modify a Recipient: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Modify a Recipient", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Delete a recipient in the DB table
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Delete_Recipient(CString UserID, CString RecpName)
{
	log.Message("CCorbaIwClient::Delete_Recipient() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_Recipient(UserID, RecpName);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Delete a Recipient: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Delete a Recipient", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Add a new recipient group to the DB table
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Add_RecipientGroup(CString UserID, ::itransport::RecipientGroupStruct &Group)
{
	log.Message("CCorbaIwClient::Add_RecipientGroup() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_RecipientGroup(UserID, Group);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Add Recipient Group: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Add Recipient Group", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// ------------------------------------------------------------------------- //
//  Delete a recipient group in the DB table
// ------------------------------------------------------------------------- //
BOOL CCorbaIwClient::Delete_RecipientGroup(CString UserID, CString GroupID)
{
	log.Message("CCorbaIwClient::Delete_RecipientGroup() starts", "");
	::CORBA::UShort lReturn = 0;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_RecipientGroup(UserID, GroupID);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Delete Recipient Group: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Delete Recipient Group", CCorbaIW::handle_exception(e));

		return FALSE;
	}
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//  To store the operator command log from DB table										//
//--------------------------------------------------------------------------------------//
BOOL CCorbaIwClient::Cmd_Log(CString UserID, CString CmdType, CString CmdDetail)
{
	log.Message("CCorbaIwClient::Cmd_Log() starts", "");
	::CORBA::UShort lReturn=0;

	try
	{
		if(corbaClient==NULL)
			return FALSE;

		lReturn = corbaClient->CO_Cmd_Log(UserID, CmdType, CmdDetail);
	}

	catch(const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Not able to update command log: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		log.InsertExceptionError("CORBA Error: Not able to update command log", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	return TRUE;
}

//--------------------------------------------------------------------------------------//
//  To retrieve the operator command log from DB table									//
//--------------------------------------------------------------------------------------//
BOOL CCorbaIwClient::View_Cmd_Log(long StartDate, long EndDate, CString UserID, CString Type, ::itransport::HistCmdLogForViewingSeq_out CmdLog)
{
	log.Message("CCorbaIwClient::View_Cmd_Log() starts", "");
	::CORBA::UShort lReturn=0;
	::CORBA::LongLong sDate, eDate;

	try
	{
		// To convert the time to Corba longlong data type
		sDate = StartDate;
		sDate *= 1000;

		eDate = EndDate;
		eDate *= 1000;

		if(corbaClient==NULL)
			return FALSE;

		lReturn = corbaClient->CO_View_Cmd_Log(sDate, eDate, UserID, Type, CmdLog);
	}

	catch(const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Not able to retrieve command log: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		log.InsertExceptionError("CORBA Error: Not able to retrieve command log", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	return TRUE;
}

void CCorbaIwClient::Shutdown()
{
	log.Message("CCorbaIwClient::Shutdown() starts", "");
}

long CCorbaIwClient::GetIRIDbyEAIRID(const char * user_id, long els_id)
{
	log.Message("CCorbaIwClient::GetIRIDbyEAIRID() starts", "");
	// ITPT TODO: Add code for CORBA call here
	return 123456;
}

long CCorbaIwClient::GetIRIDbyElsID(const char * user_id, long els_id)
{
	log.Message("CCorbaIwClient::GetIRIDbyElsID() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return -1;
	try
	{
		lReturn = corbaClient->CO_GetIRIDByELSID(user_id, els_id);
	}

	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Get IR ID by ELS ID", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

long CCorbaIwClient::GetIRIDbyKPEIRID(const char * user_id, long kpeir_id)
{
	log.Message("CCorbaIwClient::GetIRIDbyKPEIRID() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return -1;
	try {
		lReturn = corbaClient->CO_GetIRIDByELSID_KPE(user_id, kpeir_id);
	}
	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Get IR ID by KPE IR ID", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

BOOL CCorbaIwClient::UpdateHistIR(const char *user_id, itransport::Itpt_IR &pIR)
{
	log.Message("CCorbaIwClient::UpdateHistIR() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try {
		lReturn = corbaClient->CO_IR_Hist_Update(user_id, pIR);
	}
	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Update Historical IR", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateHistJunctionIR(const char *user_id, itransport::Itpt_IR_Seq_var &ir_seq)
{
	log.Message("CCorbaIwClient::UpdateHistJunctionIR() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try {
		lReturn = corbaClient->CO_JunctionIR_Hist_Update(user_id, ir_seq);
	}
	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Update Historical IR", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

long CCorbaIwClient::GenerateFaxNo(const char *user_id)
{
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Generate_FaxNo(user_id);
	}

	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Generate Fax no", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	return lReturn;
}

long CCorbaIwClient::ViewIR(const char *user_id, long IR_ID, const char *monitor_ID)
{
	log.Message("CCorbaIwClient::ViewIR() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_ViewIR(user_id, IR_ID, monitor_ID);
	}
	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to View CCTV", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return lReturn;
}

//////////////////////////////////////////////////////////////////
// Get the current UMH status
/////////////////////////////////////////////////////////////////
long CCorbaIwClient::Get_SitePlanStatus(long site_id, itransport::SitePlan_Status_var& site_plan_status)
{
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return -1;
	try
	{
		//	itransport::SitePlan_Status * site_plan_status1;
		lReturn = corbaClient->CO_Get_SitePlanStatus(site_id, site_plan_status.out());
		//		lReturn = corbaClient->CO_Get_SitePlanStatus(site_id, site_plan_status1);
	}

	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Get Current Glide Site Plan Status", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

bool CCorbaIwClient::GetDEMStatus(const char *user_id)
{
	log.Message("CCorbaIwClient::GetDEMStatus() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return false;
	try
	{
		lReturn = corbaClient->CO_DEM_Status(user_id);//see if DEM interface is ok, 0---ok, -1---broken down
	}
	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Get Current TIHUB Status", CCorbaIW::handle_exception(e));

		return false;
	}

	if (lReturn == 0)
		return true;
	else
		return false;
}

BOOL CCorbaIwClient::StartT3(const char *user_id, bool bStart)
{
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_StartT3(user_id, bStart);
	}

	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Start T3 ", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Need_AID(const char *user_id, bool bStart)
{
	log.Message("CCorbaIwClient::Need_AID() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		//		lReturn = corbaClient->CO_Need_AID(user_id, bStart);
	}

	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Start T3 ", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

long CCorbaIwClient::Get_AID_Status(const char *user_id, bool eway_flag)
{
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_AID_Status(user_id, eway_flag);
	}

	catch(const CORBA::Exception& e) {
		log.InsertExceptionError("CORBA Error: Not able to Start T3 ", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

BOOL CCorbaIwClient::GetAPList(const char *user_id, long ir_id,
		itransport::AP_Struct_List_out ap_lst1,
		itransport::AP_Struct_List_out ap_lst2
		)
{
	log.Message("CCorbaIwClient::GetAPList() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_APList(user_id, ir_id, ap_lst1, ap_lst2);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Get AP List" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetIPList(const char *user_id, long ir_id, itransport::IP_Struct_List_out ip_lst)
{
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_IPList(user_id, ir_id, ip_lst);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Get IP List" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//////////////////////////////////////////////////////////////////////////
// Get IP List for historical IR
BOOL CCorbaIwClient::GetHistIPList(const char *user_id, long ir_id, itransport::IP_Struct_List_out ip_lst)
{
	log.Message("CCorbaIwClient::GetHistIPList() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_HistIPList(user_id, ir_id, ip_lst);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Get IP List" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//////////////////////////////////////////////////////////////////////////

BOOL CCorbaIwClient::IP_Activate(const char * user_id,
		long ir_id,
		long ip_id,
		const char * exec_id,
		const itransport::IPCmdList& cmd_list)
{
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_IP_Activate(user_id,
				ir_id,
				ip_id,
				exec_id,
				cmd_list);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Implement IP List" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::AP_Activate(const char * user_id,
		long ir_id,
		const char * exec_id,
		long ap_id1,
		const itransport::APCmdList& cmd_list1,
		long ap_id2,
		const itransport::APCmdList &cmd_list2)
{
	log.Message("CCorbaIwClient::AP_Activate() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_AP_Activate(user_id,
				ir_id,
				exec_id,
				ap_id1,
				cmd_list1,
				ap_id2,
				cmd_list2);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Implement AP List" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

/// Manual Control Function
//  Sent from ELSID4Dlg Window,
//  Stop Arterial Road IR sending
BOOL CCorbaIwClient::IP_Manual(const char * user_id,
		long ir_id,
		bool bStopIP
		)
{
	log.Message("CCorbaIwClient::IP_Manual() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_IP_Manual(user_id,
				ir_id,
				bStopIP);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Send Manual Control Command" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// Get Active IP CmdList
BOOL CCorbaIwClient::Get_IPCmdList(const char * user_id,
		long ir_id,
		long ip_id,
		itransport::IPCmdList_var& cmd_list)
{
	log.Message("CCorbaIwClient::Get_IPCmdList() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_IPCmdList(
				user_id,
				ir_id,
				ip_id,
				cmd_list.out());
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to get active cmd list" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//////////////////////////////////////////////////////////////////////////
// Refresh the current status

// Get Active IP CmdList
BOOL CCorbaIwClient::IPCmdStatusRefresh(const char * user_id,
		long ir_id,
		long ip_id,
		itransport::IPCmdList_var& cmd_list)
{
	log.Message("CCorbaIwClient::IPCmdStatusRefresh() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_IPCmdStatusRefresh(
				user_id,
				ir_id,
				ip_id,
				cmd_list.inout());
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to refresh active cmd list" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//////////////////////////////////////////////////////////////////////////

//////////////////////////////////////////////////////////////////////////

BOOL CCorbaIwClient::APCmdStatusRefresh(const char * user_id,
		long ir_id,
		long ap_id1,
		itransport::APCmdList_var& cmd_list1,
		long ap_id2,
		itransport::APCmdList_var& cmd_list2
		)
{
	log.Message("CCorbaIwClient::APCmdStatusRefresh() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_APCmdStatusRefresh(
				user_id,
				ir_id,
				ap_id1,
				cmd_list1.inout(),
				ap_id2,
				cmd_list2.inout()
				);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to refresh active cmd list" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}
//////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////

// Get Active AP Cmd List
BOOL CCorbaIwClient::Get_APCmdList(const char * user_id,
 long ir_id,
 long ap_id1,
 itransport::APCmdList_var& cmd_list1,
 long ap_id2,
 itransport::APCmdList_var& cmd_list2
 )
{
	log.Message("CCorbaIwClient::Get_APCmdList() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_APCmdList(user_id,
				ir_id,
				ap_id1,
				cmd_list1.out(),
				ap_id2,
				cmd_list2.out());
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg.Format("User ID: %s\t IR ID: %d", user_id, ir_id);
		strMsg = " CORBA Error: Not able to Send Manual Control Command" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// Get Eway Entrance and Exit description
// newly added 2005/01/17
BOOL CCorbaIwClient::Get_Eway_Ent_Ext_Desc(const char * user_id,
 itransport::Eway_Ent_Ext_Desc_Seq_out eway_ent_ext_desc_seq
 )
{
	log.Message("CCorbaIwClient::Get_Eway_Ent_Ext_Desc() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Get_Eway_Ent_Ext_Desc(user_id,
				eway_ent_ext_desc_seq
				);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;

		strMsg = "CCorbaIwClient::Get_Eway_Ent_Ext_Desc";
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//return value: 0, success; 1, status equal; 2, cannot change; 3, IFM down
//ewayFlag: true, expressway; false, arterial road
//status: true, on; false, off

BOOL CCorbaIwClient::Set_AID(const char * user_id, bool eway_flag, bool bStatus)
{
	log.Message("CCorbaIwClient::Set_AID() starts", "");
	::CORBA::Long lReturn=0;

	if(corbaClient==NULL)
		return FALSE;
	try
	{
		lReturn = corbaClient->CO_Set_AID_Status(user_id,
				eway_flag,
				bStatus
				);
	}

	catch(const CORBA::Exception& e) {
		CString strMsg;
		strMsg.Format("User ID: %s\t Eway Flag: %d\t Status: %d ", user_id, eway_flag, bStatus);
		strMsg = " CORBA Error: Not able to Set AID Status" + strMsg;
		log.InsertExceptionError(strMsg, CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//*YL*
BOOL CCorbaIwClient::GetIWPwdPolicy(::CORBA::Long_out lExpiry_period, ::CORBA::Long_out lGrace_period, ::CORBA::Long_out lRetry_count)
{
	log.Message("CCorbaIwClient::GetIWPwdPolicy() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetIWPwdPolicy(lExpiry_period, lGrace_period, lRetry_count);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "CO_GetIWPwdPolicy(): " + CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("CO_GetIWPwdPolicy()", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//*YL* 041129
BOOL CCorbaIwClient::WriteIWPwdPolicy(CString userid, ::CORBA::Long_out lExpiry_period, ::CORBA::Long_out lGrace_period, ::CORBA::Long_out lRetry_count)
{
	log.Message("CCorbaIwClient::WriteIWPwdPolicy() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_WriteIWPwdPolicy(userid, lExpiry_period, lGrace_period, lRetry_count);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "CO_WriteIWPwdPolicy(): " + CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("CO_WriteIWPwdPolicy()", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

// this function used to communicate with OIE, in case any problem of event channel
void CCorbaIwClient::NotifyOIE(CString iw_id, CString msg)
{
	log.Message("CCorbaIwClient::NotifyOIE()", "start.");
	try
	{
		if (corbaClient == NULL)
			return;
		corbaClient->CO_IW_MSG(iw_id, msg);
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError("User Login", CCorbaIW::handle_exception(e));
	}

	log.Message("CCorbaIwClient::NotifyOIE()", "end.");
}

// Get Landmark of the given IR.

BOOL CCorbaIwClient::GetLandmark(const char * user_id, itransport::Itpt_IR_var ir, itransport::StringList_out landmark_list)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_GetLandmark(user_id, ir, landmark_list);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("GetLandmark"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Get Current OPE Status
long CCorbaIwClient::UMH_CurrentOPEStatus(const char *user_id, itransport::OPE_Status_List_out _val)
{
	log.Message("CCorbaIwClient::UMH_CurrentOPEStatus() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CurrentOPEStatus(user_id, _val);

		if (_val->length() > 0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("UMH_CurrentOPEStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::EA_CurrentOPEStatus(const char *user_id, itransport::EAEqt_Status_Seq_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_GetEAEqtStatus(_val);

		if (_val->length() > 0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("EA_CurrentOPEStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::KPE_CO_GetKPEEqtStatus(itransport::KPEEqtStatusSeq_out _val)
{
	log.Message("CCorbaIwClient::KPE_CO_GetKPEEqtStatus() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_GetKPEEqtStatus(_val);

		if (_val->length() > 0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("KPE_CO_GetKPEEqtStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::GetEMASNoRTStatus(itransport::EMAS_NoRT_StructSeq_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;

		corbaClient->CO_GetEMASNoRTStatus(_val);

		if (_val->length() > 0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("GetEMASNoRTStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

BOOL CCorbaIwClient::EMASNoRTAck(CString eqt_id, CString attrCode)
{
	log.Message("CCorbaIwClient::EMASNoRTAck() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;

		return corbaClient->CO_EMASNoRTAck(eqt_id, attrCode);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("GetEMASNoRTStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

////////////////////////////////////////////////////////////////////////////////////////////////

// Get Current Work Order
long CCorbaIwClient::UMH_CurrentWorkOrder(const char *user_id, itransport::UMH_ITPT_WO_List_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CurrentWorkOrder(user_id, _val);
		if (_val->length() > 0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_CurrentWorkOrder"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Get 72 Hour Work Order
long CCorbaIwClient::UMH_72HourWorkOrder(const char *user_id, itransport::UMH_ITPT_WO_List_out _val)
{
	log.Message("CCorbaIwClient::UMH_72HourWorkOrder() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_HistWorkOrder72hr(user_id, _val);
		if (_val->length() > 0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_72HourWorkOrder"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send UMH emas alarm
long CCorbaIwClient::UMH_SendEMASAlarm(const char *user_id, itransport::Tech_Alarm_EMAS_var _val)//itransport::ITPT_UMH_ITSAlarmOpen_var _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendEMASAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_SendEMASAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_SendEAAlarm(const char *user_id, itransport::Tech_Alarm_EA_var _val)
{
	log.Message("CCorbaIwClient::UMH_SendEAAlarm() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendEAAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("UMH_SendEAAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//long CCorbaIwClient::UMH_SendItptAlarm(const char *user_id, itransport::Tech_Alarm_Itpt_var _val)
//{
	//log.Message("CCorbaIwClient::UMH_SendItptAlarm() starts", "");
	//try
	//{
		//if (corbaClient == NULL)
			//return FALSE;
		//corbaClient->CO_UMH_SendItptAlarm(user_id, _val);
		//return TRUE;
	//}
	//catch (const CORBA::Exception& e) {
		//log.InsertExceptionError(_T("UMH_SendItptAlarm"), CCorbaIW::handle_exception(e));
		//return FALSE;
	//}
//}
// Send UMH glide alarm

long CCorbaIwClient::UMH_SendGLIDEAlarm(const char *user_id, itransport::Tech_Alarm_GLIDE_var _val)//itransport::ITPT_UMH_ITSAlarmOpen_var _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendGLIDEAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_SendGLIDEAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send UMH JEYE alarm
long CCorbaIwClient::UMH_SendJEYEAlarm(const char *user_id,
		itransport::Tech_Alarm_JEYE_var _val)
{
	log.Message("CCorbaIwClient::UMH_SendJEYEAlarm() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendJEyeAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("UMH_SendJEYEAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send UMH TTDThreshold alarm
long CCorbaIwClient::UMH_SendTTDThresholdAlarm(const char *user_id,
		itransport::Tech_Alarm_TTDThreshold_var  _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendThresholdAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("UMH_SendTTDThresholdAlarm"),
				CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send Fire Reading alarm
long CCorbaIwClient::UMH_SendFireReadingAlarm(const char *user_id,
		itransport::Reading_Alarm_Fire_var _val)
{
	log.Message("CCorbaIwClient::UMH_SendFireReadingAlarm() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendFireAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("UMH_SendFireReadingAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send PMCS Reading alarm
long CCorbaIwClient::UMH_SendPMCSReadingAlarm(const char *user_id,
		itransport::Reading_Alarm_PMCS_var _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendPMCSAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("UMH_SendPMCSReadingAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send PMCS Reading alarm
long CCorbaIwClient::UMH_SendSTReadingAlarm(const char *user_id,
		itransport::Reading_Alarm_ST_var _val)
{
	log.Message("CCorbaIwClient::UMH_SendSTReadingAlarm() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendSTReadingAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("UMH_SendSTReadingAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Send OPE Alarm to UMH
long CCorbaIwClient::UMH_SendOPEAlarm(const char *user_id,
		itransport::ITPT_UMH_ITSAlarmOpen_var _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendOPEAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_SendOPEAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// cancel sending alarm to UMH
long CCorbaIwClient::UMH_CancelSending(const char *user_id, const char * alarm_id)
{
	log.Message("CCorbaIwClient::UMH_CancelSending() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CancelSending(user_id, alarm_id);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_CancelSending"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_HistWorkOrder(const char *user_id, long start_date,
		long end_date, itransport::UMH_ITPT_WO_List_out _val)
{
	::CORBA::LongLong StartDate = start_date;
	StartDate = StartDate *1000;
	::CORBA::LongLong EndDate = end_date;
	EndDate = EndDate *1000;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_HistWorkOrder(user_id, StartDate, EndDate, _val);

		if (_val->length() >0)
			return TRUE;
		else
			return FALSE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_HistWorkOrder"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_Get_FailureClass(const char *iw_id,
		itransport::UMH_FailureClass_Seq_out _val)
{
	log.Message("CCorbaIwClient::UMH_Get_FailureClass() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_Get_FailureClass(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_Get_FailureClass"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_Get_ProblemCode(const char *iw_id,
		itransport::UMH_ProblemCode_Seq_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_Get_ProblemCode(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_Get_ProblemCode"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_Get_SignalInv(const char *iw_id,
		itransport::UMH_SignalInv_Seq_out _val)
{
	log.Message("CCorbaIwClient::UMH_Get_SignalInv() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_Get_SignalInv(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_Get_SignalInv"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_Get_LaborCode(const char *iw_id,
		itransport::UMH_LaborCode_Seq_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_Get_LaborCode(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_Get_LaborCode"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_Get_Contractor(const char *iw_id,
		itransport::UMH_Contractor_Seq_out _val)
{
	log.Message("CCorbaIwClient::UMH_Get_Contractor() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_Get_Contractor(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_Get_Contractor"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_Get_WO_Status(const char *iw_id,
		itransport::UMH_WO_Status_Seq_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_Get_WO_Status(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_Get_WO_Status"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_WO_Priority(const char *iw_id,
		itransport::UMH_WO_Priority_Seq_out _val)
{
	log.Message("CCorbaIwClient::UMH_WO_Priority() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_WO_Priority(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_WO_Priority"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_WO_Hierarchy(const char *iw_id,
		itransport::UMH_WO_Hierarchy_Seq_out _val)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_WO_Hierarchy(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_WO_Hierarchy"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send EMAS CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_New_EMAS(const char *user_id,
		itransport::Tech_Alarm_EMAS_var _alarm,
		//itransport::ITPT_UMH_ITSAlarmOpen _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	log.Message("CCorbaIwClient::UMH_CallinAlarm_New_EMAS() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CallinAlarm_New_EMAS(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_New_EMAS"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_CallinAlarm_New_EA(const char *user_id,
		itransport::Tech_Alarm_EA_var _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm
{
	log.Message("CCorbaIwClient::UMH_CallinAlarm_New_EA() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CallinAlarm_New_EA(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_New_EA"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_CallinAlarm_New_Itpt(const char *user_id,
		itransport::Tech_Alarm_Itpt_var _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm
{
	log.Message("CCorbaIwClient::UMH_CallinAlarm_New_Itpt() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CallinAlarm_New_Itpt(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_New_Itpt"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send GLIDE CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_New_GLIDE(const char *user_id,
		//  itransport::ITPT_UMH_ITSAlarmOpen _alarm,
		itransport::Tech_Alarm_GLIDE_var _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	log.Message("CCorbaIwClient::UMH_CallinAlarm_New_GLIDE() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_CallinAlarm_New_GLIDE(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_New_GLIDE"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send JEYE CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_New_JEYE(const char *user_id,
		itransport::Tech_Alarm_JEYE_var _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_CallinAlarm_New_JEye(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_New_JEye"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send Reading CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_Update_Fire(const char *user_id,
		itransport::Reading_Alarm_Fire_var _alarm,
		//itransport::ITPT_UMH_ITSAlarmOpen _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	log.Message("CCorbaIwClient::UMH_CallinAlarm_Update_Fire() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_CallinAlarm_Update_Fire(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_Update_Fire"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send Reading CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_Update_PMCS(const char *user_id,
		itransport::Reading_Alarm_PMCS_var _alarm,
		//itransport::ITPT_UMH_ITSAlarmOpen _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_CallinAlarm_Update_PMCS(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_Update_PMCS"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send Reading CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_Update_ST(const char *user_id,
		itransport::Reading_Alarm_ST_var _alarm,
		//itransport::ITPT_UMH_ITSAlarmOpen _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	log.Message("CCorbaIwClient::UMH_CallinAlarm_Update_ST() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_CallinAlarm_Update_ST(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_Update_ST"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//send TTD Threshold CALL in alarm
long CCorbaIwClient::UMH_CallinAlarm_Update_TTD_THRESHOLD(const char *user_id,
		itransport::Tech_Alarm_TTDThreshold_var _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm

{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_CallinAlarm_Update_Threshold(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_Update_TTD_THRESHOLD"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// Get GLIDE Tech Alarm description
long CCorbaIwClient::Get_GLIDE_Tech_Alarm_Desc(const char *iw_id,
		itransport::GLIDE_Tech_Alarm_Desc_Seq_out _val
		)

{
	log.Message("CCorbaIwClient::Get_GLIDE_Tech_Alarm_Desc() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_Get_GLIDE_Tech_Alarm_Desc(iw_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::Get_GLIDE_Tech_Alarm_Desc"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//Get Any Work Order with Work Order ID
long CCorbaIwClient::UMH_AnyWorkOrder(const char *user_id,
		const char *wo_id,
		itransport::UMH_ITPT_WO_out wk_order
		)
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_AnyWorkOrder(user_id, wo_id, wk_order);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("CCorbaIwClient::UMH_AnyWorkOrder"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

//Get children Work order
long CCorbaIwClient::UMH_WorkOrderChildren(const char *user_id,
		const char *wo_id,
		itransport::UMH_ITPT_WO_List_out _val
		)

{
	log.Message("CCorbaIwClient::UMH_WorkOrderChildren() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_WorkOrderChildren(user_id, wo_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("UMH_WorkOrderChildren"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

// send duplicate alarm
long CCorbaIwClient::ConfirmDuplicate_Alarm(const char *user_id,
		long unique_id,
		bool confirm
		)

{
	log.Message("CCorbaIwClient::ConfirmDuplicate_Alarm() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_ConfirmDuplicate_Alarm(user_id, unique_id, confirm);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("ConfirmDuplicate_Alarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

BOOL CCorbaIwClient::GetSystemStatus(CString sIW_ID, itransport::System_Status_out _val)
{
	BOOL result = FALSE;
	try
	{
		if (corbaClient == NULL){
			result = FALSE;
		}

		corbaClient->CO_System_Status(sIW_ID, _val);{
			result = TRUE;
		}
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("CCorbaIwClient::GetSystemStatus"), CCorbaIW::handle_exception(e));
		result = FALSE;
	}

	log.TraceFormat("CCorbaIwClient::GetSystemStatus()", "result - [%s]", StringUtil::toString(result));
	return result;
}

// after successfully log in, call this function
BOOL CCorbaIwClient::GetDuplicate_Alarms(CString sUserID, itransport::UMH_Dup_Alarm_List_out _val)
{
	log.Message("CCorbaIwClient::GetDuplicate_Alarms() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_GetDuplicate_Alarms(sUserID, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log

		log.InsertExceptionError(_T("GetDuplicate_Alarms"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

void CCorbaIwClient::CanViewDuplicateAlarm(CString UserID)
{
	//check whether this user is a FC.
	itransport::UMH_Dup_Alarm_List_var _val = new itransport::UMH_Dup_Alarm_List;
	CFunctionControl m_FunctionControl;
	//	CString sUserProfile = m_FunctionControl.GetUserTitle();
	if (m_FunctionControl.IsFunctionValid("MANAGE_TECH_ALARM") == FALSE)
		return;

	BOOL res = GetDuplicate_Alarms(UserID, _val.out());
	if (res == FALSE)
		return;

	if (_val->length() == 0)
		return;

	CIWApp *pApp =(CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);

	pApp->pCorbaIW->GetIwCorbaServer()->SetDuplicateAlarmList(_val);
	pFrame->PostMessage(WM_UMH_DUPLICATE_ALARM_LIST, NULL, NULL);
}

BOOL CCorbaIwClient::Get_JEyeEquipmentList(const char* user_id, ::itransport::JEyeEquipment_Seq_var &eqt_lst)
{
	log.Message("CCorbaIwClient::Get_JEyeEquipmentList() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetJEyeEquipmentList(user_id, eqt_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get JEYE Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		log.InsertExceptionError("Get JEYE Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

/*BOOL CCorbaIwClient::Get_STEquipmentList(const char* user_id, ::itransport::STEquipment_Seq_var &eqt_lst)
{
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetSTEquipmentList(user_id, eqt_lst.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get FCT Equipment List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		log.InsertExceptionError("Get FCT Equipment List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}*/

BOOL CCorbaIwClient::GetLinkSendStatus(const char *user_id, itransport::Interface_Status_Seq_out _val)
{
	log.Message("CCorbaIwClient::GetLinkSendStatus() starts", "");
	::CORBA::Long lReturn = -1;
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn =	corbaClient->CO_Get_SendExtLink(user_id, _val);
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("CCorbaIwClient::GetLinkSendStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::ConfigLinkSendStatus(const char *user_id, itransport::Interface_Status_var _val)
{
	::CORBA::Long lReturn = -1;
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn =	corbaClient->CO_Config_SendExtLink(user_id, _val);
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("CCorbaIwClient::ConfigLinkSendStatus"), CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetEMASTunnelVMSEqtList(::itransport::StringSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetEMASTunnelVMSEqtList() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetEMASTunnelVMSEqtList(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("GetEMASTunnelVMSEqtList", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

//version 6.17 Remove IR from Web.
long CCorbaIwClient::IR_RemoveFromWeb(const char * user_id, long ir_id)
{
	::CORBA::Long lReturn;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_IR_RemoveFromWeb(user_id, ir_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - IR_RemoveFromWeb: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("IR - IR_RemoveFromWeb", CCorbaIW::handle_exception(e));

		return -1;
	}

	return lReturn;
}

long CCorbaIwClient::IR_Delete(const char * user_id, long ir_id)
{
	::CORBA::Long lReturn;
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_IR_Delete(user_id, ir_id);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "IR - Delete: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("IR - IR_Delete", CCorbaIW::handle_exception(e));
		
		return -1;
	}
	
	return lReturn;
}

long CCorbaIwClient::UMH_SendSTAlarm(const char *user_id, itransport::Tech_Alarm_ST_var _val)
{
	log.Message("CCorbaIwClient::UMH_SendSTAlarm() starts", "");
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_UMH_SendSTAlarm(user_id, _val);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("UMH_SendSTAlarm"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

long CCorbaIwClient::UMH_CallinAlarm_New_ST(const char *user_id,
		itransport::Tech_Alarm_ST_var _alarm,
		bool bSend) //bSend true, really send
//bSend false, save the Alarm
{
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		corbaClient->CO_CallinAlarm_New_ST(user_id, _alarm, bSend);
		return TRUE;
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("CCorbaIwClient::UMH_CallinAlarm_New_ST"), CCorbaIW::handle_exception(e));
		return FALSE;
	}
}

BOOL CCorbaIwClient::Get_AVMSLibrary(short eway_code, long cate, itransport::T_ST_VMS_Seq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_SVMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_VMSLibrary_ST(itransport::ST_AVMS,eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ST Get AVMS Library: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ST - Get AVMS Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_STTMDLibrary(short eway_code, long cate, itransport::T_ST_VMS_Seq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_VMSLibrary_ST(itransport::ST_TMD,eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ST Get TMD Library: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ST - Get BVMS Library", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_EVMSLibrary(short eway_code, long cate, itransport::T_ST_VMS_Seq_var &seqvar)    //WangDa created for WVT version
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_VMSLibrary_ST(itransport::ST_EVMS,eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ST Get EVMS Library: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("ST - Get EVMS Library", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

/*BOOL CCorbaIwClient::Get_TSDLibrary(short eway_code, long cate, itransport::T_ST_VMS_Seq_var &seqvar)    
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_VMSLibrary_ST(itransport::ST_TSD,eway_code, cate, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ST Get EVMS Library: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("ST - Get TSD Library", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}
*/
BOOL CCorbaIwClient::UpdateList_AVMSLibrary(CString userid, short eway_code, long cate, itransport::T_ST_VMS_Seq_var &seqvar)   //WangDa modified for WVT version
{
	log.Message("CCorbaIwClient::UpdateList_SVMSLibrary() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_VMSLibrary_ST(itransport::ST_AVMS,userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update ST_AVMS Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Update ST_AVMS Library List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateList_STTMDLibrary(CString userid, short eway_code, long cate, itransport::T_ST_VMS_Seq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_VMSLibrary_ST(itransport::ST_TMD,userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update ST_TMD Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Update BVMS Library List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}


BOOL CCorbaIwClient::UpdateList_EVMSLibrary(CString userid, short eway_code, long cate, ::itransport::T_ST_VMS_Seq_var &seqvar)    //WangDa modified for WVT version
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_VMSLibrary_ST(itransport::ST_EVMS,userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update EVMS Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Update BVMS Library List", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

/*BOOL CCorbaIwClient::UpdateList_TSDLibrary(CString userid, short eway_code, long cate, ::itransport::T_ST_VMS_Seq_var &seqvar) 
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_UpdateList_VMSLibrary_ST(itransport::ST_TSD,userid, eway_code, cate, seqvar.in());
	}
	catch (const CORBA::Exception& e) {
		// Display Error on Dialog
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update EVMS Library List: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Update TSD Library List", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}
*/
BOOL CCorbaIwClient::Get_FCTRBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst)
{
	log.Message("CCorbaIwClient::Get_RBBIMessageList() starts", "");
	::CORBA::Long lReturn = -1;

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_RBBIMessageList_ST(FCT_ZONE,eqt_lst.out());     //WangDa modified for WVT version
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get RBBI Message List: " +  CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();

		log.InsertExceptionError("Get RBBI Message List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_WSVRBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst)//WangDa modified for WVT version
{
	log.Message("CCorbaIwClient::Get_RBBIMessageList() starts", "");
	::CORBA::Long lReturn = -1;
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_RBBIMessageList_ST(WVT_ZONE,eqt_lst.out());     
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get RBBI Message List: " +  CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		
		log.InsertExceptionError("Get RBBI Message List", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_SGTRBBIMessageList(::itransport::RBBI_Message_StructSeq_var &eqt_lst)//Zhenbiao modified for SGT version
{
	log.Message("CCorbaIwClient::Get_RBBIMessageList() starts", "");
	::CORBA::Long lReturn = -1;
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_RBBIMessageList_ST(SGT_ZONE,eqt_lst.out());     
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get RBBI Message List: " +  CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		
		log.InsertExceptionError("Get RBBI Message List", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::CO_IR_ClearFirePlan(const char *user_id)
{
	::CORBA::Long lReturn = -1;
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn =	corbaClient->CO_IR_ClearFirePlan(user_id);
	}
	catch (const CORBA::Exception& e) {
		// Insert Error into Log
		log.InsertExceptionError(_T("CCorbaIwClient::CO_IR_ClearFirePlan"),
				CCorbaIW::handle_exception(e));
		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_EwayVmsCate(short eway_code, ::itransport::VMSLibGeneralStructSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::GetConfig_EwayVmsCate() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_EwayVmsCate(eway_code, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get Eway VMS Category: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("Get Eway VMS Category", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_ITSPicCode(CString its_id, CString pic_type, ::itransport::ITSPicCodeStructSeq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_ITSPicCode(its_id, pic_type, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = its_id + pic_type + "  - Get Pictogram Code Configuration: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError(its_id + pic_type + " - Get Pictogram Code Configuration", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_IRSpeedPicCode(::itransport::IRSpeedPicCodeListSeq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_IRSpeedPicCode(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get IR Speed Pictogram Code Configuration: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Get IR Speed Pictogram Code Configuration", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetConfig_IRSpeedBand(::itransport::IRSpeedBandListSeq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetConfig_IRSpeedBand(seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Get IR Speed Band Configuration: "+ CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Get IR Speed Band Configuration", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Add_ITSPicCode(CString userid,
		::itransport::ITSPicCodeStruct_var &var)
{
	log.Message("CCorbaIwClient::Add_ITSPicCode() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Add_ITSPicCode(userid, var.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ITS - Add Pictogram Code: " + CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ITS - Add Pictogram Code", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Modify_ITSPicCode(CString userid,
		::itransport::ITSPicCodeStruct_var &var)
{
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Modify_ITSPicCode(userid, var.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ITS - Modify Pictogram Code: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ITS - Modify Pictogram Code", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Delete_ITSPicCode(CString userid, ::itransport::ITSPicCodeStruct_var &var)
{
	log.Message("CCorbaIwClient::Delete_ITSPicCode() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Delete_ITSPicCode(userid, var.in());
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "ITS - Delete Pictogram Code: " + CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log

		log.InsertExceptionError("ITS - Delete Pictogram Code", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_Glide_Action_List(CString userid, CString strRegName, ::itransport::StringSeq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_Action_List(userid, strRegName,
				seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("Get_Glide_Action_List",
				CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_Glide_Command_List(CString userid, CString strActionID, ::itransport::StringSeq_var &seqvar)
{
	log.Message("CCorbaIwClient::Get_Glide_Command_List() starts", "");
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Get_Command_List(userid, strActionID, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("Get_Glide_Command_List", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::Get_Caller_Origin(CString userid, ::itransport::StringSeq_var &seqvar)
{
	::CORBA::Long lReturn = -1; //FALSE

	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_CallinAlarm_Get_CallerOrigin(userid, seqvar.out());
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("Get_Caller_Origin", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::GetCorridorID(const char * road_name, ::CORBA::Float km_mark, ::CORBA::Short direction, ::CORBA::Long_out eac_id)
{
	log.Message("CCorbaIwClient::GetCorridorID() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetEndPointCorridorID(road_name, km_mark, direction, eac_id);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("Get_Caller_Origin", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

bool CCorbaIwClient::GetCurrentOnlineUserList(::itransport::StringSeq_var& seqvar)
{
	log.Message("CCorbaIwClient::GetCurrentOnlineUserList() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Messenger_GetOnlineUserList(seqvar);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("GetCurrentOnlineUserList", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

bool CCorbaIwClient::SendMessage(const char* userId, const ::itransport::StringSeq& userList, const char* message)
{
	log.Message("CCorbaIwClient::SendMessage() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Messenger_SendMessage(userId, userList, message);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("SendMessage", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return true;
	else
		return false;

}

bool CCorbaIwClient::GetMessengerLog(const char* userId, ::CORBA::LongLong startTime, ::CORBA::LongLong endTime, ::itransport::MessengerLogItemSeq_var& seqvar)
{
	log.Message("CCorbaIwClient::GetMessengerLog() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Messenger_GetLog(userId, startTime, endTime, seqvar);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("GetMessengerLog", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return true;
	else
		return false;
}

bool CCorbaIwClient::GetVmsTemplateConfig(::itransport::VmsTemplateSeq_var& seqvar)
{
	log.Message("CCorbaIwClient::GetVmsTemplateConfig() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_GetVmsTemplateConfig(seqvar);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("GetVmsTemplateConfig", CCorbaIW::handle_exception(e));

		return FALSE;
	}

	if (lReturn == 0)
		return true;
	else
		return false;

}

//WangDa added to restart visinotify in IW

bool CCorbaIwClient::RestartVisinotify(const char* userid)
{
	log.Message("CCorbaIwClient::RestartVisinotify() starts", "");
	::CORBA::Long lReturn = -1; //FALSE
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Restart_Visinotify(userid);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError("RestartVisinotify", CCorbaIW::handle_exception(e));
		
		return FALSE;
	}
	
	if (lReturn == 0){
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("Visinotify Restart");
		ErrorDlg.m_sMsg = "Visinotify restarted! Please inform all operators to restart their i-Transport Application!";
		ErrorDlg.DoModal();
		return true;
	}
	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("Visinotify Restart");
		ErrorDlg.m_sMsg = "Visinotify restart failed! Please contact support!";
		ErrorDlg.DoModal();
		return false;
	}
	
}

BOOL CCorbaIwClient::InformLogInIssue(CString iwid)
{
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Inform_Issue_Login(iwid);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update Event Count: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Update Event Count", CCorbaIW::handle_exception(e));
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}

BOOL CCorbaIwClient::UpdateEventCount(CString iwid, long num)
{
	CString numStr;
	numStr.Format("%d", num);

	log.Message("CCorbaIwClient::UpdateEventCount() starts", numStr);
	::CORBA::Long lReturn = -1; //FALSE
	
	try
	{
		if (corbaClient == NULL)
			return FALSE;
		lReturn = corbaClient->CO_Update_Event_Count(iwid, num);
	}
	catch (const CORBA::Exception& e) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle.Format("CORBA Exception");
		ErrorDlg.m_sMsg = "Update Event Count: "+CCorbaIW::handle_exception(e);
		ErrorDlg.DoModal();
		// Insert Error into Log
		
		log.InsertExceptionError("Update Event Count", CCorbaIW::handle_exception(e));
		return FALSE;
	}
	
	if (lReturn == 0)
		return TRUE;
	else
		return FALSE;
}