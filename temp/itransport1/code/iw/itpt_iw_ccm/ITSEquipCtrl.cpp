// ITSEquipCtrl.cpp: implementation of the CITSEquipCtrl class.
//
//////////////////////////////////////////////////////////////////////
/******************************************************************************************/
/* 								 ITSEquipCtrl.cpp 										  */
/*----------------------------------------------------------------------------------------*/
/*	This class is to Handle Equipment control from IW to OIEngine						  */
/*----------------------------------------------------------------------------------------*/
/* Authors : Yang xiaobo																  */
/* Modified: WangDa(Steria Asia Ptd Ltd)											      */
/* Created :																			  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "ITSEquipCtrl.h"
#include "Mainfrm.h"
#include "CameraExpresswayDetection.h"
#include "CameraExpresswaySurveillance.h"
#include "IWErrorLog.h"
#include "EquipmentStatusHis.h"
#include "EquipIdParser.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsHandling.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#ifndef NDEBUG
#define _ITPT_LOC CString(" from "__FILE__ ":") + StringUtil::toString(__LINE__)
#else
#define _ITPT_LOC CString("")
#endif

CITSEquipCtrl::CITSEquipCtrl()
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	LoadEwayList();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
}

CITSEquipCtrl::~CITSEquipCtrl()
{
}

BOOL CITSEquipCtrl::SendRemoteControl(ST_EMAS_REMOTE_CTRL remoteCtrl)
{
	CIWErrorLog Log;
	CString temp, sMsg;

	temp.Format("\nUser ID:\t\t%s\n", remoteCtrl.UserID);
	sMsg += temp;

	temp.Format("Command ID:\t\t%s\n", remoteCtrl.CmdID);
	sMsg += temp;

	temp.Format("Equipment ID:\t\t%s\n", remoteCtrl.EquipID);
	sMsg += temp;

	temp.Format("Control Type:\t\t%s\n", remoteCtrl.CtrlTypeCode);
	sMsg += temp;

	temp.Format("New Value:\t\t%s\n", remoteCtrl.NewValue);
	sMsg += temp;

	Log.InsertEquipControl(_T("Send RemoteCtrl:"), sMsg);

	return pCorbaClient->EMASRemoteControl(remoteCtrl.UserID, remoteCtrl.CmdID, remoteCtrl.EquipID,
		remoteCtrl.CtrlTypeCode, remoteCtrl.NewValue);
}

BOOL CITSEquipCtrl::SendRemoteControl_ST(ST_EMAS_REMOTE_CTRL remoteCtrl)
{
	CIWErrorLog Log;
	CString temp, sMsg;

	temp.Format("\nUser ID:\t\t%s\n", remoteCtrl.UserID);
	sMsg += temp;

	temp.Format("Command ID:\t\t%s\n", remoteCtrl.CmdID);
	sMsg += temp;

	temp.Format("Equipment ID:\t\t%s\n", remoteCtrl.EquipID);
	sMsg += temp;

	temp.Format("Control Type:\t\t%s\n", remoteCtrl.CtrlTypeCode);
	sMsg += temp;

	temp.Format("New Value:\t\t%s\n", remoteCtrl.NewValue);
	sMsg += temp;

	Log.InsertEquipControl(_T("Send RemoteCtrl:"), sMsg);

// 	CString SGT_Type = "_02_";
// 	if (remoteCtrl.EquipID.Find(SGT_Type) != -1)
// 	{
// 		Log.InsertEquipControl(_T("Ignore user sending SGT remote-ctrl:"), remoteCtrl.EquipID);
// 		AfxMessageBox("SGT Control Rejected: " + remoteCtrl.EquipID);
// 
// 		return FALSE;
// 	}

	return pCorbaClient->STRemoteControl(remoteCtrl.UserID, remoteCtrl.CmdID,
			remoteCtrl.EquipID, remoteCtrl.CtrlTypeCode, remoteCtrl.NewValue);
}

BOOL CITSEquipCtrl::SendRemoteControl_EA(ST_EA_REMOTE_CTRL remoteCtrl)
{
	CIWErrorLog Log;
	CString temp, sMsg;

	temp.Format("\nUser ID:\t\t%s\n", remoteCtrl.UserID);
	sMsg += temp;

	temp.Format("Command ID:\t\t%s\n", remoteCtrl.CmdID);
	sMsg += temp;

	temp.Format("Equipment ID:\t\t%s\n", remoteCtrl.EquipID);
	sMsg += temp;

	temp.Format("Control Type:\t\t%s\n", remoteCtrl.CtrlTypeCode);
	sMsg += temp;

	temp.Format("New Value:\t\t%s\n", remoteCtrl.NewValue);
	sMsg += temp;

	Log.InsertEquipControl(_T("Send RemoteCtrl:"), sMsg);

	itransport::EARemoteCtrlData_var remoteCtrlData = new itransport::EARemoteCtrlData;
	remoteCtrlData->equipType = (const char *)(EquipIdParser::GetEaEquipType(remoteCtrl.EquipID));
	remoteCtrlData->equipID = (const char *)remoteCtrl.EquipID;
	remoteCtrlData->cmdCode = (const char *)remoteCtrl.CtrlTypeCode;

	try
	{
		if (remoteCtrl.CtrlTypeCode == "DISP_TXT_MSG")
			ParseEaCmdMsg(remoteCtrlData->cmdvalue, remoteCtrl.NewValue);
		else if (remoteCtrl.CtrlTypeCode == "SET_DIM_LVL")
			ParseCmdDim(remoteCtrlData->cmdvalue, remoteCtrl.NewValue);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		return FALSE;
	}
	return pCorbaClient->EARemoteControl(remoteCtrl.UserID, remoteCtrl.CmdID, remoteCtrlData);
}

BOOL CITSEquipCtrl::SendRemoteControl_PGS(ST_PGS_REMOTE_CTRL remoteCtrl)
{
	CIWErrorLog Log;
	CString temp, sMsg;

	temp.Format("\nUser ID:\t\t%s\n", remoteCtrl.UserID);
	sMsg += temp;

	temp.Format("Command ID:\t\t%s\n", remoteCtrl.CmdID);
	sMsg += temp;

	temp.Format("Equipment ID:\t\t%s\n", remoteCtrl.EquipID);
	sMsg += temp;

	temp.Format("Control Type:\t\t%s\n", remoteCtrl.CtrlTypeCode);
	sMsg += temp;

	temp.Format("New Value:\t\t%s\n", remoteCtrl.NewValue);
	sMsg += temp;

	Log.InsertEquipControl(_T("Send RemoteCtrl:"), sMsg);

	itransport::EARemoteCtrlData_var remoteCtrlData = new itransport::EARemoteCtrlData;
	remoteCtrlData->equipType = (const char *)(EquipIdParser::GetEaEquipType(remoteCtrl.EquipID));
	remoteCtrlData->equipID = (const char *)remoteCtrl.EquipID;
	remoteCtrlData->cmdCode = (const char *)remoteCtrl.CtrlTypeCode;

	try
	{
		if (remoteCtrl.CtrlTypeCode == "DISP_TXT_MSG")
			ParsePgsCmdMsg(remoteCtrlData->cmdvalue, remoteCtrl.NewValue);
		else if (remoteCtrl.CtrlTypeCode == "SET_DIM_LVL")
			ParseCmdDim(remoteCtrlData->cmdvalue, remoteCtrl.NewValue);
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		return FALSE;
	}
	return pCorbaClient->PGSRemoteControl(remoteCtrl.UserID, remoteCtrl.CmdID, remoteCtrlData);
}

BOOL CITSEquipCtrl::SendRemoteControl_EMAS(ST_EMAS_REMOTE_CTRL remoteCtrl)
{
	CIWErrorLog Log;
	CString temp, sMsg;

	temp.Format("\nUser ID:\t\t%s\n", remoteCtrl.UserID);
	sMsg += temp;

	temp.Format("Command ID:\t\t%s\n", remoteCtrl.CmdID);
	sMsg += temp;

	temp.Format("Equipment ID:\t\t%s\n", remoteCtrl.EquipID);
	sMsg += temp;

	temp.Format("Control Type:\t\t%s\n", remoteCtrl.CtrlTypeCode);
	sMsg += temp;

	temp.Format("New Value:\t\t%s\n", remoteCtrl.NewValue);
	sMsg += temp;

	Log.InsertEquipControl(_T("Send RemoteCtrl:"), sMsg);

	itransport::RemoteControl_var remoteCtrlData = new itransport::RemoteControl;
	remoteCtrlData->equipID = (const char *)remoteCtrl.EquipID;
	remoteCtrlData->cmdCode = (const char *)remoteCtrl.CtrlTypeCode;

	try
	{
		if (remoteCtrl.CtrlTypeCode.CompareNoCase("cdd") == 0)
		{
			ParseEmasCmdMsg(remoteCtrlData->cmdvalue, remoteCtrl.NewValue);
			return pCorbaClient->EMASRemoteControl(
				remoteCtrl.UserID,
				remoteCtrl.CmdID,
				remoteCtrlData);
		}
 		else if (remoteCtrl.CtrlTypeCode.CompareNoCase("cdl") == 0)
		{
 			////ParseEmasCmdDim(remoteCtrlData->cmdvalue, remoteCtrl.NewValue);
			return 	pCorbaClient->EMASRemoteControl(
				remoteCtrl.UserID,
				remoteCtrl.CmdID,
				remoteCtrl.EquipID,
				remoteCtrl.CtrlTypeCode,
				remoteCtrl.NewValue);
		}
		else
		{
			log.TraceFormat("CITSEquipCtrl::SendRemoteControl_EMAS", "Unknown control type - [%s]", remoteCtrl.CtrlTypeCode);
			return FALSE;
		}
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		return FALSE;
	}
}

BOOL CITSEquipCtrl::EA_Remote_Ctrl_Tagging(CString userId, CString equipId, short mode)
{
	return pCorbaClient->EA_Remote_Ctrl_Tagging(userId, equipId, mode);
}

BOOL CITSEquipCtrl::PGS_Remote_Ctrl_Tagging(CString userId, CString equipId, short mode)
{
	return TRUE;
}

void CITSEquipCtrl::ParseEaCmdMsg(::CORBA::Any& cmdvalue, CString NewValue)
{
	itransport::EAMsgPageData msg;

	CString sCommand = NewValue;
	//Extract display mode
	int nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	msg.displayMode = atoi(sCommand.Left(nPos)) ;
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract toggle mode
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	msg.toggleMode = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract Page mode (aka flash mode)
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	CStringArray flashList;
	StringUtil::Split(sCommand.Left(nPos), vms::getPageDelimiter(), flashList);
	int noOfPage = flashList.GetSize();
	msg.eaPageDatSeq.length(noOfPage);
	for (int i = 0; i < noOfPage; ++i)
		msg.eaPageDatSeq[i].pageMode = atoi(flashList[i]);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract page data
	vms::fromString(msg.eaPageDatSeq, sCommand);

	itransport::_insert_into_any(cmdvalue, msg);
}

void CITSEquipCtrl::ParsePgsCmdMsg(::CORBA::Any& cmdvalue, CString NewValue)
{
	itransport::PGSMsgPageData msg;

	CString sCommand = NewValue;
	//Extract message mode
	int nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	msg.messageMode = atoi(sCommand.Left(nPos)) ;
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract display mode
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	msg.displayMode = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract toggle time
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	msg.toggleTime = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract scrolling time
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid DISP_TXT_MSG string");
	msg.scrollingTime = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract schedule flag
	nPos = sCommand.Find("^");
	if (nPos != -1)
	{
		if (sCommand.Left(nPos) == "T")
			msg.schedule = 1;
		if (sCommand.Left(nPos) == "F")
			msg.schedule = 0;
	}
	else
		throw VmsException("Invalid default message");
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract start time
	nPos = sCommand.Find("^");
	if (nPos != -1)
		msg.startDateTime = atol(sCommand.Left(nPos)) ;
	else
		throw VmsException("Invalid default message");
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract end time
	nPos = sCommand.Find("^");
	if (nPos != -1)
		msg.endDateTime = atol(sCommand.Left(nPos)) ;
	else
		throw VmsException("Invalid default message");
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract page data
	vms::fromString(msg.pgsPageSeq, sCommand);

	itransport::_insert_into_any(cmdvalue, msg);
}

// Function is only used to parse the command message for message.
// dimming control is using back the function created for old vms equipment
void CITSEquipCtrl::ParseEmasCmdMsg(itransport::EMAS_VMS_Msg& cmdvalue, CString NewValue)
{
	log.TraceFormat("CITSEquipCtrl::ParseEmasCmdMsg", "start. New value - [%s]", NewValue);
	itransport::EMAS_VMS_Msg msg;

	CString sCommand = NewValue;
	//Extract display mode
	int nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid CDD string");
	msg.displayMode = atoi(sCommand.Left(nPos)) ;
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract toggle mode
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid CDD string");
	msg.toggleMode = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract message priority
	nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid CDD string");
	msg.msgPriority = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract Page mode (aka flash mode)
	nPos = sCommand.Find("^");
	if (nPos == -1)
	{
		throw VmsException("Invalid CDD string");
	}

	CString flashStr = sCommand.Left(nPos);
	if (!flashStr.IsEmpty())
	{
		CStringArray flashList;
		StringUtil::Split(sCommand.Left(nPos), vms::getPageDelimiter(), flashList);
		int noOfPage = flashList.GetSize();
		msg.pages.length(noOfPage);
		for (int i = 0; i < noOfPage; ++i)
		{
			msg.pages[i].pageMode = atoi(flashList[i]);
		}
	}

	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Extract page data
	if (msg.pages.length() > 0)
	{
		vms::fromString(msg.pages, sCommand);
	}

	cmdvalue = msg;
	log.TraceFormat("CITSEquipCtrl::ParseEmasCmdMsg", "end. Page count - [%d]", cmdvalue.pages.length());
}

void CITSEquipCtrl::ParseCmdDim(::CORBA::Any& cmdvalue, CString NewValue)
{
	itransport::DimLvl msg;

	CString sCommand = NewValue;
	int nPos = sCommand.Find("^");
	if (nPos == -1)
		throw VmsException("Invalid SET_DIM_LVL string");
	msg.dimMode = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
	msg.dimLevel = atoi(sCommand);

	itransport::_insert_into_any(cmdvalue, msg);
}

void CITSEquipCtrl::ParseEmasCmdDim(::CORBA::Any& cmdvalue, CString NewValue)
{
	log.TraceFormat("CITSEquipCtrl::ParseEmasCmdDim", "start. NewValue - [%s]", NewValue);
	itransport::DimLvl msg;

	CString sCommand = NewValue;
	int nPos = sCommand.Find(",");
	if (nPos == -1)
		throw VmsException("Invalid CDL string");
	msg.dimMode = atoi(sCommand.Left(nPos));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
	msg.dimLevel = atoi(sCommand);

	itransport::_insert_into_any(cmdvalue, msg);
	log.TraceFormat("CITSEquipCtrl::ParseEmasCmdDim", "end. DimMode - [%d], DimLevel - [%d]", msg.dimMode, msg.dimLevel);
}

void CITSEquipCtrl::ExtractEmasVmsStatus(CString EqtID, CGlobeVar::ST_EMASVMS * tmpPtr, itransport::EMAS_VMS_Detail &_val)
{
	log.TraceFormat("CITSEquipCtrl::ExtractEmasVmsStatus()", "start. EquipId - [%s]", EqtID);
	tmpPtr->Eqt_Id = EqtID;
	tmpPtr->iVmsStat = _val.status;
	tmpPtr->iDimMode = _val.dimMode;
	tmpPtr->iDimLvl = _val.dimLvl;
	tmpPtr->iDisplayMode = _val.message.displayMode;
	tmpPtr->iToggleMode = _val.message.toggleMode;

	//log.InsertLog("EquipCtrl", "CITSEquipCtrl::GetEquipStatus_EMAS()", "Page length = " + StringUtil::toString((long)_val.pages.length()));
	if (_val.message.pages.length() < 3)
	{
		//Reset
		for (int i = 0; i < 3; ++i)
			tmpPtr->pages[i].enabled = false;

		//Enable only available pages
		for (int j = 0; j < _val.message.pages.length(); ++j) {
			AssignEmasVmsPageStatus(tmpPtr->pages[j], _val.message.pages[j]);
		}
	}
	else {
		for (int i = 0; i < 3; ++i) {
			AssignEmasVmsPageStatus(tmpPtr->pages[i], _val.message.pages[i]);
		}
	}

	log.Trace("CITSEquipCtrl::ExtractEmasVmsStatus()", "end.");
}

void CITSEquipCtrl::SendStrategyControl(ST_EMAS_REMOTE_CTRL remoteCtrl)
{
	try
	{
		pCorbaClient->EMAS_Strategy_Ctrl(remoteCtrl.UserID,
										remoteCtrl.EquipID,
										remoteCtrl.CtrlTypeCode,
										remoteCtrl.NewValue);
	}
	catch(...)
	{
		return;
	}
}

void CITSEquipCtrl::SendDefaultRemoteControl(ST_EMAS_REMOTE_CTRL remoteCtrl)
{
	pCorbaClient->EMASDefaultRemoteControl(remoteCtrl.UserID, remoteCtrl.CmdID,
			remoteCtrl.EquipID, remoteCtrl.CtrlTypeCode);
}

// For EMAS only
void CITSEquipCtrl::GetEquipStatus(CString EqtID, LPVOID pStatus)
{
	CString sTemp, sCtlType;
	::CORBA::Any_var Cur_Status;
	itransport::Equip_AckStatus_Seq_var ack_seq;

	sTemp = EqtID.Left(5);
	sTemp = sTemp.Right(3);
	sTemp.MakeUpper();
	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
		dlg.DoModal();
		return;
	}
	
	pCorbaClient->GetEquipStatus(EqtID, pStatus, Cur_Status, ack_seq);
	if (sTemp.Compare("VMS")==0)
	{
		itransport::TID_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TID *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TID *)pStatus;

		tmpPtr->Eqt_Id = EqtID;
		tmpPtr->sLine1= (const char*)_val.Line1;
		tmpPtr->sLine1a= (const char*)_val.Line1a;
		tmpPtr->sLine2= (const char*)_val.Line2;
		tmpPtr->sLine2a= (const char*)_val.Line2a;

		tmpPtr->Ds1= _val.Ds1;
		tmpPtr->Ds2= _val.Ds2;

		tmpPtr->iBrightness = _val.Brightness;
		tmpPtr->iFlashMode = _val.Flashing_Mode;
		tmpPtr->Status = (const char*)_val.stat;
		tmpPtr->sGraphicCode = (const char*)_val.Graphic_Code;
		tmpPtr->Type= (const char*)_val.Type;
		tmpPtr->Dsp= _val.Dsp;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// vms -->ted
	if (sTemp.Compare("TED")==0)
	{
		itransport::TED_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TED *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TED *)pStatus;

		tmpPtr->Eqt_Id = EqtID;
		tmpPtr->sLine1= (const char*)_val.Line1;
		tmpPtr->sLine1a= (const char*)_val.Line1a;
		tmpPtr->sLine2= (const char*)_val.Line2;
		tmpPtr->sLine2a= (const char*)_val.Line2a;
		tmpPtr->sLine3= (const char*)_val.Line3;		//*YL*
		tmpPtr->sLine3a= (const char*)_val.Line3a;		//*YL*

		tmpPtr->iBrightness = _val.Brightness;
		tmpPtr->Status = (const char*)_val.stat;
		tmpPtr->Type= (const char*)_val.Type;
		tmpPtr->Ds1= _val.Ds1;
		tmpPtr->Ds2= _val.Ds2;
		tmpPtr->Ds3= _val.Ds3;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// vms -->tmd
	if (sTemp.Compare("TMD")==0)
	{
		itransport::TMD_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TMD *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TMD *)pStatus;

		tmpPtr->Ds1= _val.Ds1;
		tmpPtr->Ds2= _val.Ds2;
		tmpPtr->Dsp= _val.Dsp;
		tmpPtr->Eqt_Id = EqtID;

		tmpPtr->iBrightness = _val.Brightness;
		tmpPtr->iFlashMode = _val.Flashing_Mode;
		tmpPtr->sGraphicCode = (const char*)_val.Graphic_Code;

		tmpPtr->sLine1 = (const char*)_val.Line1;
		tmpPtr->sLine1a= (const char*)_val.Line1a;
		tmpPtr->sLine2 = (const char*)_val.Line2;
		tmpPtr->sLine2a= (const char*)_val.Line2a;

		tmpPtr->Status = (const char*)_val.stat;
		tmpPtr->Type= (const char*)_val.Type;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// vms -->ttd
	if (sTemp.Compare("TTD")==0)
	{
		itransport::TTD_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TTD *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TTD *)pStatus;

		tmpPtr->Ds1= _val.Ds1;
		tmpPtr->Ds2= _val.Ds2;

		tmpPtr->Eqt_Id = EqtID;

		tmpPtr->iBrightness = _val.Brightness;
		tmpPtr->iFlashMode = _val.Flashing_Mode;

		tmpPtr->sLine1= (const char*)_val.Line1;
		tmpPtr->sLine1a= (const char*)_val.Line1a;
		tmpPtr->sLine2a= (const char*)_val.Line1b;

		tmpPtr->sDest1 = (const char*)_val.Dest1;
		tmpPtr->sDest1a = (const char*)_val.Dest1a;
		tmpPtr->sDest2 = (const char*)_val.Dest2;
		tmpPtr->sDest2a = (const char*)_val.Dest2a;
		tmpPtr->sDest3 = (const char*)_val.Dest3;
		tmpPtr->sDest3a = (const char*)_val.Dest3a;

		tmpPtr->sTime1 = (const char*)_val.Time1;
		tmpPtr->sTime1a = (const char*)_val.Time1a;
		tmpPtr->sTime2 = (const char*)_val.Time2;
		tmpPtr->sTime2a = (const char*)_val.Time2a;
		tmpPtr->sTime3 = (const char*)_val.Time3;
		tmpPtr->sTime3a = (const char*)_val.Time3a;

		tmpPtr->Status = (const char*)_val.stat;
		tmpPtr->Type= (const char*)_val.Type;

		tmpPtr->cdb_ack = 87;
		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdb")) == 0)
				tmpPtr->cdb_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// vms -->tsd
	if (sTemp.Compare("ASI")==0)
	{
		itransport::TSD_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TSD *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TSD *)pStatus;

		tmpPtr->Dsp= _val.Dsp;
		tmpPtr->Eqt_Id = EqtID;

		tmpPtr->iBrightness = _val.Brightness;
		tmpPtr->iFlashMode = _val.Flashing_Mode;
		tmpPtr->sGraphicCode = (const char*)_val.Graphic_Code;
		tmpPtr->Status = (const char*)_val.stat;
		tmpPtr->Type= (const char*)_val.Type;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->air con
	if (sTemp.Compare("AIR") == 0)
	{
		itransport::AIR_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_AIR *tmpPtr;
		tmpPtr = (CGlobeVar::ST_AIR *)pStatus;

		tmpPtr->Dsf= _val.Dsf;
		tmpPtr->Dst= _val.Dst;
		tmpPtr->eqt_id = EqtID;

		tmpPtr->Running = _val.Running;
		tmpPtr->stat = (const char*)_val.stat;
	    tmpPtr->Eqt_On = _val.Eqt_On;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cds_ack = 87;
		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cds")) == 0)
				tmpPtr->cds_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->ES normal fans
	if (sTemp.Compare("NFA") == 0)
	{
		itransport::NFA_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_NFA *tmpPtr;
		tmpPtr = (CGlobeVar::ST_NFA *)pStatus;

		tmpPtr->Dst= _val.Dst;
		tmpPtr->eqt_id = EqtID;

		tmpPtr->Running = _val.Running;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Pedestrian Door
	if (sTemp.Compare("PDO") == 0)
	{
		itransport::PDO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_PDO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_PDO *)pStatus;

		tmpPtr->East_Exit_Light = _val.East_Exit_Light;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tun_Door_Open = _val.Tun_Door_Open;
		tmpPtr->West_Exit_Light = _val.West_Exit_Light;
	    tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cde_ack = 87;
		tmpPtr->cdw_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cde")) == 0)
				tmpPtr->cde_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdw")) == 0)
				tmpPtr->cdw_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Pressurization Fan
	if (sTemp.Compare("PFA") == 0)
	{
		itransport::PFA_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_PFA *tmpPtr;
		tmpPtr = (CGlobeVar::ST_PFA *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Running = _val.Running;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cds_ack = 87;
		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cds")) == 0)
				tmpPtr->cds_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Vehicle door
	if (sTemp.Compare("VDO") == 0)
	{
		itransport::VDO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_VDO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_VDO *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tun_Door_Open = _val.Tun_Door_Open;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdd_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Cleaning Pump Class
	if (sTemp.Compare("CLP") == 0)
	{
		itransport::CLP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_CLP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_CLP *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Dsf = _val.Dsf;
		tmpPtr->Dst = _val.Dst;
		tmpPtr->Eqt_On = _val.Eqt_On;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Cleaning Sump Class
	if (sTemp.Compare("CLS") == 0)
	{
		itransport::CLS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_CLS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_CLS *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Running_Mode = _val.Running_Mode;
		tmpPtr->Wlevel = _val.Wlevel;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cde_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cde")) == 0)
				tmpPtr->cde_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->De-watering Pump Class
	if (sTemp.Compare("DWP") == 0)
	{
		itransport::DWP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_DWP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_DWP *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;

		tmpPtr->Dsf = _val.Dsf;
		tmpPtr->Dst = _val.Dst;
		tmpPtr->Eqt_On = _val.Eqt_On;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->De-watering Sump Class
	if (sTemp.Compare("DWS") == 0)
	{
		itransport::DWS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_DWS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_DWS *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->Eqt_On = _val.Wlevel;
		tmpPtr->Running_Mode = _val.Running_Mode;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cde_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cde")) == 0)
				tmpPtr->cde_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Tunnel Main Pump Class
	if (sTemp.Compare("TMP") == 0)
	{
		itransport::TMP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TMP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TMP *)pStatus;

		tmpPtr->Dsf = _val.Dsf;
		tmpPtr->Dst = _val.Dst;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->Eqt_On = _val.Eqt_On;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cds_ack = 87;
		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cds")) == 0)
				tmpPtr->cds_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Tunnel Main Sump Class
	if (sTemp.Compare("TMS") == 0)
	{
		itransport::TMS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TMS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TMS *)pStatus;

		tmpPtr->Clevel = _val.Clevel;
		tmpPtr->Dsc = _val.Dsc;
		tmpPtr->Dsp = _val.Dsp;
		tmpPtr->Dss = _val.Dss;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->Eqt_On = _val.Eqt_On;
		tmpPtr->Running_Mode = _val.Running_Mode;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Wlevel = _val.Wlevel;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdd_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Lighting Boost Lighting switching unit
	if (sTemp.Compare("BSW") == 0)
	{
		itransport::BSW_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_BSW *tmpPtr;
		tmpPtr = (CGlobeVar::ST_BSW *)pStatus;

		tmpPtr->Dsc = _val.Dsc;
		tmpPtr->Dsp = _val.Dsp;
		tmpPtr->eqt_id = EqtID;

		tmpPtr->Lighting_Status = (const char*) _val.Lighting_Status;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdl_ack = 87;
		tmpPtr->cde_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;

			if (sCtlType.CompareNoCase(_T("cde")) == 0)
				tmpPtr->cde_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Lighting Boost Lighting Group
	if (sTemp.Compare("BLG") == 0)
	{
		itransport::BLG_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_BLG *tmpPtr;
		tmpPtr = (ST_BLG*) pStatus;
		CString sTemp = (const char*)_val.stat;
		tmpPtr->State = sTemp;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdb_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdb")) == 0)
				tmpPtr->cdb_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Lighting Boost Lighting switching unit
	if (sTemp.Compare("LSW") == 0)
	{
		itransport::LSW_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LSW *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LSW *)pStatus;

		tmpPtr->Dim_Enable = _val.Dim_Enable;
		tmpPtr->Dim_Level = _val.Dim_Level;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdl_ack = 87;
		tmpPtr->cdd_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;

			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Line Lighting Control for North Tunnel
	if (sTemp.Compare("LLN") == 0)
	{
		itransport::LLN_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LLN *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LLN *)pStatus;

		tmpPtr->Dim_Enable = _val.Dim_Enable;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Line Lighting Control for South Tunnel
	if (sTemp.Compare("LLS") == 0)
	{
		itransport::LLS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LLS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LLS *)pStatus;

		tmpPtr->Dim_Enable = _val.Dim_Enable;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdl_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdl")) == 0)
				tmpPtr->cdl_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Photometer and boost lighting control class
	if (sTemp.Compare("PHO") == 0)
	{
		itransport::PHO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_PHO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_PHO *)pStatus;

		tmpPtr->Dsg = _val.Dsg;
		tmpPtr->Dsl = _val.Dsl;
		tmpPtr->Lighting_Status = (const char*) _val.Lighting_Status;
		tmpPtr->WW_Indicator = (const char*) _val.WW_Indicator;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdw_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdw")) == 0)
				tmpPtr->cdw_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->LV Diesel Generator class
	if (sTemp.Compare("GEN") == 0)
	{
		itransport::GEN_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_GEN *tmpPtr;
		tmpPtr = (CGlobeVar::ST_GEN *)pStatus;

		tmpPtr->Cir_Brk = _val.Cir_Brk;
		tmpPtr->Dsc = _val.Dsc;
		tmpPtr->Dsg = _val.Dsg;
		tmpPtr->Dst = _val.Dst;
		tmpPtr->Dsu = _val.Dsu;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->Gen_Mode = _val.Gen_Mode;
		tmpPtr->Gen_Running = _val.Gen_Running;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->LV MDB Outgoing Feeder class
	if (sTemp.Compare("LMO") == 0)
	{
		itransport::LMO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LMO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LMO *)pStatus;

		tmpPtr->Cir_Brk = _val.Cir_Brk;
		tmpPtr->Dsb = _val.Dsb;
		tmpPtr->Dsc = _val.Dsc;
		tmpPtr->Dsf = _val.Dsf;
		tmpPtr->Dst = _val.Dst;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->Key_Switch = _val.Key_Switch;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdc_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdc")) == 0)
				tmpPtr->cdc_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Jet Fan class
	if (sTemp.Compare("JFA") == 0)
	{
		itransport::JFA_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_JFA *tmpPtr;
		tmpPtr = (CGlobeVar::ST_JFA *)pStatus;

		tmpPtr->Dsb = _val.Dsb;
		tmpPtr->Dsc = _val.Dsc;
		tmpPtr->Dso = _val.Dso;
		tmpPtr->Dsr = _val.Dsr;
		tmpPtr->Dst = _val.Dst;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->Eqt_On = _val.Eqt_On;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Stn = _val.Stn;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cds_ack = 87;
		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cds")) == 0)
				tmpPtr->cds_ack = ack_seq[i].ackStatus;

			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Tunnel Section class
	if (sTemp.Compare("TSF") == 0)
	{
		itransport::TSF_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_TSF *tmpPtr;
		tmpPtr = (CGlobeVar::ST_TSF *)pStatus;

		tmpPtr->Dss = _val.Dss;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Vlevel = _val.Vlevel;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdv_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdv")) == 0)
				tmpPtr->cdv_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	// PMCS -->Visibility Meter class
	if (sTemp.Compare("VIS") == 0)
	{
		itransport::VIS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_VIS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_VIS *)pStatus;

		tmpPtr->Dsm = _val.Dsm;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		tmpPtr->cdt_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdt")) == 0)
				tmpPtr->cdt_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	if (sTemp.Compare("STG") == 0)
	{
		itransport::StrategyClass_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_STG *tmpPtr;
		tmpPtr = (ST_STG*) pStatus;
		tmpPtr->sac = _val.Activation_Flag;

		tmpPtr->cdr_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;

			if (sCtlType.CompareNoCase(_T("cdr")) == 0)
				tmpPtr->cdr_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	//*YL*-----------------------------------------------------------------
	if (sTemp.Compare("ANE") == 0)
	{
		itransport::ANE_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_ANE *tmpPtr;
		tmpPtr = (CGlobeVar::ST_ANE*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("COT") == 0)
	{
		itransport::COT_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COT *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COT*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("COE") == 0)
	{
		itransport::COE_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COE *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COE*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("FPP") == 0)
	{
		itransport::FPP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_FPP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_FPP*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("FPE") == 0)
	{
		itransport::FPE_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_FPE *tmpPtr;
		tmpPtr = (CGlobeVar::ST_FPE*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("RTP") == 0)
	{
		itransport::RTP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_RTP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_RTP*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("LPA") == 0)
	{
		itransport::LPA_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LPA *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LPA*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("BRE") == 0)
	{
		itransport::BRE_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_BRE *tmpPtr;
		tmpPtr = (CGlobeVar::ST_BRE*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("STA") == 0)
	{
		itransport::STA_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_STA *tmpPtr;
		tmpPtr = (CGlobeVar::ST_STA*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HIV") == 0)
	{
		itransport::HIV_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HIV *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HIV*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HIC") == 0)
	{
		itransport::HIC_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HIC *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HIC*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HIP") == 0)
	{
		itransport::HIP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HIP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HIP*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HVB") == 0)
	{
		itransport::HVB_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HVB *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HVB*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HVO") == 0)
	{
		itransport::HVO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HVO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HVO*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HVF") == 0)
	{
		itransport::HVF_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HVF *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HVF*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HIO") == 0)
	{
		itransport::HIO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HIO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HIO*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HVM") == 0)
	{
		itransport::HVM_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HVM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HVM*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HVP") == 0)
	{
		itransport::HVP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HVP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HVP*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("LMI") == 0)
	{
		itransport::LMI_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LMI *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LMI*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("UVR") == 0)
	{
		itransport::UVR_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_UVR *tmpPtr;
		tmpPtr = (CGlobeVar::ST_UVR*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("DCP") == 0)
	{
		itransport::DCP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_DCP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_DCP*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("ATS") == 0)
	{
		itransport::ATS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_ATS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_ATS*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("MTS") == 0)
	{
		itransport::MTS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_MTS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_MTS*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("MTT") == 0)
	{
		itransport::MTT_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_MTT *tmpPtr;
		tmpPtr = (CGlobeVar::ST_MTT*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("ATT") == 0)
	{
		itransport::ATT_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_ATT *tmpPtr;
		tmpPtr = (CGlobeVar::ST_ATT*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HBC") == 0)
	{
		itransport::HBC_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HBC *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HBC*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("HBD") == 0)
	{
		itransport::HBD_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_HBD *tmpPtr;
		tmpPtr = (CGlobeVar::ST_HBD*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("EPO") == 0)
	{
		itransport::EPO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_EPO *tmpPtr;
		tmpPtr = (CGlobeVar::ST_EPO*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("UPS") == 0)
	{
		itransport::UPS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_UPS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_UPS*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("UNB") == 0)
	{
		itransport::UNB_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_UNB *tmpPtr;
		tmpPtr = (CGlobeVar::ST_UNB*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("UMB") == 0)
	{
		itransport::UMB_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_UMB *tmpPtr;
		tmpPtr = (CGlobeVar::ST_UMB*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("UPV") == 0)
	{
		itransport::UPV_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_UPV *tmpPtr;
		tmpPtr = (CGlobeVar::ST_UPV*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("ANN") == 0)
	{
		itransport::ANN_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_ANN *tmpPtr;
		tmpPtr = (CGlobeVar::ST_ANN*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("EPU") == 0)
	{
		itransport::EPU_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_EPU *tmpPtr;
		tmpPtr = (CGlobeVar::ST_EPU*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("BCP") == 0)
	{
		itransport::BCP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_BCP *tmpPtr;
		tmpPtr = (CGlobeVar::ST_BCP*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("COM") == 0)
	{
		itransport::PmcsComms_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("FIR") == 0)
	{
		itransport::FireAlarmSys_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_FIR *tmpPtr;
		tmpPtr = (CGlobeVar::ST_FIR*) pStatus;
		tmpPtr->stat = (const char*)_val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	///---------camera -------------------------------------
	// --------Expressway Detection camera
	if (sTemp.Compare("DET") == 0)
	{
		itransport::DET_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_DET *tmpPtr;
		tmpPtr = (ST_DET *) pStatus;

		bool bSti(false);
		bool bStq(false);
		if (_val.Incident == 1)
		{
			bSti = true;
		}
		else
		{
			bSti = false;
		}

		if (_val.Qlen_Exceed == 1)
		{
			bStq = true;
		}
		else
		{
			bStq = false;
		}

		tmpPtr->State = (const char*)_val.stat;
		tmpPtr->bSti  = bSti;
		tmpPtr->bStq  = bStq;

		tmpPtr->cdd_ack = 87;
		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	///--------Expressway Surveillance camera

	if (sTemp.Compare("PTZ") == 0)
	{
		itransport::PTZ_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_PTZ *tmpPtr;
		tmpPtr = (ST_PTZ *) pStatus;

		bool bLock(false);

		if (_val.Locked == 1)
		{
			bLock = true;
		}
		else
		{
			bLock = false;
		}

		tmpPtr->State = (const char*)_val.stat;
		tmpPtr->bLock = bLock;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdp_ack = 87;
		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdp")) == 0)
				tmpPtr->cdp_ack = ack_seq[i].ackStatus;
		}

		return;
	}

 	///--------KPE Surveillance camera

	if (sTemp.Compare("TC_") == 0)
	{
		itransport::PTZ_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_PTZ *tmpPtr;
		tmpPtr = (ST_PTZ *) pStatus;

		bool bLock(false);

		if (_val.Locked == 1)
		{
			bLock = true;
		}
		else
		{
			bLock = false;
		}

		tmpPtr->State = (const char*)_val.stat;
		tmpPtr->bLock = bLock;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdp_ack = 87;
		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdp")) == 0)
				tmpPtr->cdp_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	///--------Junction Eye  December 2005
	if (sTemp.Compare("_CA") == 0)
	{
		itransport::PTZ_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_PTZ *tmpPtr;
		tmpPtr = (ST_PTZ *) pStatus;

		bool bLock(false);

		if (_val.Locked == 1)
		{
			bLock = true;
		}
		else
		{
			bLock = false;
		}

		tmpPtr->State = (const char*)_val.stat;
		tmpPtr->bLock = bLock;

		tmpPtr->cdd_ack = 87;
		tmpPtr->cdp_ack = 87;
		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
			if (sCtlType.CompareNoCase(_T("cdp")) == 0)
				tmpPtr->cdp_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	///-----------Monitor
	if (sTemp.Compare("MON") == 0)
	{
		itransport::VideoMonitor_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		ST_MON *tmpPtr;
		tmpPtr = (ST_MON *) pStatus;

		tmpPtr->State = (const char*) _val.stat;

		tmpPtr->cdd_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	if (sTemp.Compare("LUS") == 0)
	{
		itransport::LUS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_LUS *tmpPtr;
		tmpPtr = (CGlobeVar::ST_LUS*) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->iGraphicCode =atoi((const char*)_val.Graphic_Code);

		tmpPtr->cdd_ack = 87;

		for (CORBA::ULong i=0; i<ack_seq->length(); i++)
		{
			sCtlType = ack_seq[i].ctrlType;
			if (sCtlType.CompareNoCase(_T("cdd")) == 0)
				tmpPtr->cdd_ack = ack_seq[i].ackStatus;
		}

		return;
	}

	/*-----Wang Da added for TT172------*/
	if (sTemp.Compare("PCC") == 0)
	{
		itransport::PCC_Status _val;;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;

		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments;
	}

	if (sTemp.Compare("SOS") == 0)
	{
		itransport::SOS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;

		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("ESP") == 0)
	{
		itransport::ESP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;

		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("PET") == 0)
	{
		itransport::PET_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;

		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("PEW") == 0)
	{
		itransport::PEW_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;

		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("PAV") == 0)
	{
		itransport::PAV_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;

		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("LSC") == 0 && EqtID.Find("_01_") == -1)
	{
		itransport::LSC_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("PNW") == 0)
	{
		itransport::PNW_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("CUP") == 0)
	{
		itransport::CUP_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("TIO") == 0)
	{
		itransport::TIO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("BIO") == 0)
	{
		itransport::BIO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("NIO") == 0)
	{
		itransport::NIO_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("ILF") == 0)
	{
		itransport::ILF_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("CAS") == 0)
	{
		itransport::CAS_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("EPI") == 0)
	{
		itransport::EPI_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}

	if (sTemp.Compare("FCT") == 0)
	{
		itransport::FCT_Status _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ST_COM *tmpPtr;
		tmpPtr = (CGlobeVar::ST_COM *) pStatus;
		tmpPtr->stat = (const char*) _val.stat;
		tmpPtr->Tagging = _val.Tagging;
		tmpPtr->comments = _val.comments; 
	}



		/*itransport::OTHERS_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::OTHERS_ST *tmpPtr;

		tmpPtr = (CGlobeVar::OTHERS_ST *) pStatus;
		tmpPtr->alarm = _val.alarm;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
*/
}

bool CITSEquipCtrl::GetEquipStatus_EMAS(CString EqtID, LPVOID pStatus, bool showMsgbox)
{
	log.TraceFormat("CITSEquipCtrl::GetEquipStatus_EMAS", "start. EqtId - [%s]", EqtID);
	CString sTemp, sCtlType;
	::CORBA::Any_var Cur_Status;
	itransport::Equip_AckStatus_Seq_var ack_seq;

	sTemp = EqtID.Left(5);
	sTemp = sTemp.Right(3);
	sTemp.MakeUpper();

	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		if (showMsgbox)
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
			dlg.DoModal();
		}

		return false;
	}
	
	if (!pCorbaClient->GetEquipStatus(EqtID, pStatus, Cur_Status, ack_seq, showMsgbox))
	{
		if (showMsgbox)
		{
			AfxMessageBox("Failed to get " + EqtID + " status");
		}
		return false;
	}
	
	try {
		itransport::EMAS_VMS_Detail _val;
		itransport::_extract_from_any(Cur_Status, _val);

		if (sTemp.CompareNoCase("TIP") == 0
			|| sTemp.CompareNoCase("TEP") == 0
			|| sTemp.CompareNoCase("TTP") == 0
			|| sTemp.CompareNoCase("TSP") ==0
			|| sTemp.CompareNoCase("TIC") ==0)
		{
			CGlobeVar::ST_EMASVMS_Ctrl *tmpPtr;
			tmpPtr = (CGlobeVar::ST_EMASVMS_Ctrl *)pStatus;
			ExtractEmasVmsStatus(EqtID, tmpPtr, _val);

			//Save emf file when try to get current status
			pApp->pVmsHandling->UpdateEmasVms(_val);
			
			tmpPtr->cdd_ack = 87;
			tmpPtr->cdl_ack = 87;

			for (CORBA::ULong i=0; i<ack_seq->length(); i++)
			{
				sCtlType = ack_seq[i].ctrlType;
				if (sCtlType.CompareNoCase(_T("cdl")) == 0)
					tmpPtr->cdl_ack = ack_seq[i].ackStatus;
				if (sCtlType.CompareNoCase(_T("cdd")) == 0)
					tmpPtr->cdd_ack = ack_seq[i].ackStatus;
			}

			log.TraceFormat(
				"CITSEquipCtrl::GetEquipStatus_EMAS()",
				"EquipType - [%s], CddAck - [%d], CdlAck - [%d]",
				sTemp,
				tmpPtr->cdd_ack,
				tmpPtr->cdl_ack);
		}
		else
		{
			itransport::EAEqt_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_EA_EQT *tmpPtr;
			tmpPtr = (CGlobeVar::ST_EA_EQT *)pStatus;
			
			tmpPtr->status = _val.status;
		}

		log.Trace("CITSEquipCtrl::GetEquipStatus_EMAS", "end.");
		if (sTemp == "")
		{
			if (showMsgbox)
			{
				AfxMessageBox("GetEquipStatus_EMAS(): Unknown equipment type");
			}

			return false;
		}
	}
	catch (...)
	{
		if (showMsgbox)
		{
			AfxMessageBox("CITSEquipCtrl::GetEquipStatus_EMAS() - Failed to parse equipment status data structure");
		}

		return false;
	}
	return true;
}

void CITSEquipCtrl::AssignEmasVmsPageStatus(CGlobeVar::ST_EMASVMS_Page &page, itransport::EMAS_VMS_Page &_val)
{
	page.enabled = true;
	page.iPageMode = _val.pageMode;
	page.iTemplateId = _val.templateId;
	
	page.sLine1 = _val.Line1;
	page.sLine2 = _val.Line2;
	page.sLine3 = _val.Line3;
	page.sLine4 = _val.Line4;
	page.sLine5 = _val.Line5;
	page.sLine6 = _val.Line6;
	page.sLineColor1 = _val.LineColor1;
	page.sLineColor2 = _val.LineColor2;
	page.sLineColor3 = _val.LineColor3;
	page.sLineColor4 = _val.LineColor4;
	page.sLineColor5 = _val.LineColor5;
	page.sLineColor6 = _val.LineColor6;
	page.iPicCode1 = _val.PicCode1;
	page.iPicCode2 = _val.PicCode2;
	page.iPicCode3 = _val.PicCode3;
	page.iPicCode4 = _val.PicCode4;
	page.iPicCode5 = _val.PicCode5;
}

BOOL CITSEquipCtrl::Get_TaggedEqtList(LPVOID pDataList)
{
	::itransport::EMASEqtInfoStructSeq_var seqvar;

	if (pCorbaClient->Get_TaggedEqtList(seqvar) == TRUE) {
		CGlobeVar::ST_EMASEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.sEQT_ID = (*seqvar)[i].EQT_ID ;
			stTmp.sEQT_Name = (*seqvar)[i].EQT_NAME;
			stTmp.rTagging = (*seqvar)[i].Tagging;
			stTmp.rEWAY_CODE = (*seqvar)[i].EWAY_CODE;
			stTmp.rDIR = (*seqvar)[i].DIR ;
			stTmp.fKM_MARK = (*seqvar)[i].KM_MARK;
			stTmp.rZONE_ID = (*seqvar)[i].ZONE_ID;
			stTmp.sComment = (*seqvar)[i].comments;
			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_EqtListITS(CString equipType, CString its_id, LPVOID pDataList)
{
	if (its_id == "EA") {
		return Get_EqtListEA(equipType, pDataList);
	}
	else if (its_id == "PGS") {
		return Get_EqtListPGS(equipType, pDataList);
	}
	else {
		::itransport::EMASEqtInfoStructSeq_var seqvar;

		if (pCorbaClient->Get_EqtListITS(equipType, its_id, seqvar) == TRUE) {
			log.Message("CITSEquipCtrl::Get_EqtList(" + equipType + "): ", "length = " + StringUtil::toString((long)seqvar->length()));
			CGlobeVar::ST_EMASEqtInfoStruct stTmp;
			CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *aTmpList;
			aTmpList = (CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *)pDataList;
			aTmpList->RemoveAll();

			for (int i = 0; i < seqvar->length(); i++) {
				stTmp.sEQT_ID    = (*seqvar)[i].EQT_ID;
				stTmp.sEQT_Name  = (*seqvar)[i].EQT_NAME;
				stTmp.rTagging   = (*seqvar)[i].Tagging;
				stTmp.rEWAY_CODE = (*seqvar)[i].EWAY_CODE;
				stTmp.rDIR       = (*seqvar)[i].DIR;
				stTmp.fKM_MARK   = (*seqvar)[i].KM_MARK;
				stTmp.rZONE_ID   = (*seqvar)[i].ZONE_ID;

				aTmpList->Add(stTmp);
			}

			return TRUE;
		}
		else {
			return FALSE;
		}
	}
}

BOOL CITSEquipCtrl::Get_EqtListEMAS(CString equipType, LPVOID pDataList)
{
	::itransport::EMASEqtInfoStructSeq_var seqvar;

	if (pCorbaClient->Get_EqtListITS(equipType, "EMAS", seqvar) == TRUE) {
		log.MessageFormat("CITSEquipCtrl::Get_EqtListEMAS", "Type - [%s], length - [%ld]", equipType, ((long)seqvar->length()));
		CGlobeVar::ST_EMASEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *)pDataList;
		aTmpList->RemoveAll();

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.sEQT_ID    = (*seqvar)[i].EQT_ID;
			stTmp.sEQT_Name  = (*seqvar)[i].EQT_NAME;
			stTmp.rTagging   = (*seqvar)[i].Tagging;
			stTmp.rEWAY_CODE = (*seqvar)[i].EWAY_CODE;
			stTmp.rDIR       = (*seqvar)[i].DIR;
			stTmp.fKM_MARK   = (*seqvar)[i].KM_MARK;
			stTmp.rZONE_ID   = (*seqvar)[i].ZONE_ID;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_EqtListEA(CString equipType, LPVOID pDataList)
{
	::itransport::EAEqtInfoStructSeq_var seqvar;
	if (pCorbaClient->Get_EqtListEA(equipType, seqvar) == TRUE) {
		CGlobeVar::ST_EAEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_EAEqtInfoStruct,
			   CGlobeVar::ST_EAEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_EAEqtInfoStruct,
				CGlobeVar::ST_EAEqtInfoStruct> *)pDataList;
		aTmpList->RemoveAll();

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.eqpt_code = (*seqvar)[i].eqpt_code;
			stTmp.eqpt_typ = (*seqvar)[i].eqpt_typ;
			stTmp.eqpt_desc = (*seqvar)[i].eqpt_desc;
			stTmp.loc_code = (*seqvar)[i].loc_code;
			stTmp.loc_desc = (*seqvar)[i].loc_desc;
			stTmp.disable = (*seqvar)[i].disable;
			stTmp.site = (*seqvar)[i].site;
			stTmp.failure_class = (*seqvar)[i].failure_class;
			stTmp.tagging = (*seqvar)[i].tagging;
			stTmp.km_mark = (*seqvar)[i].km_mark;
			stTmp.eac_code = (*seqvar)[i].eac_code;
			stTmp.road_name = (*seqvar)[i].road_name;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_EqtListPGS(CString equipType, LPVOID pDataList)
{
	::itransport::PGSEqtInfoStructSeq_var seqvar;
	if (pCorbaClient->Get_EqtListPGS(equipType, seqvar) == TRUE) {
		CGlobeVar::ST_PGSEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_PGSEqtInfoStruct,
			   CGlobeVar::ST_PGSEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_PGSEqtInfoStruct,
				CGlobeVar::ST_PGSEqtInfoStruct> *)pDataList;
		aTmpList->RemoveAll();

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.sEqtId = (*seqvar)[i].eqpt_code;
			stTmp.sEqtType = (*seqvar)[i].eqpt_type;
			stTmp.sEqtDesc = (*seqvar)[i].eqpt_desc;
			stTmp.rTagging = (*seqvar)[i].tagging;
			stTmp.sLocCode = (*seqvar)[i].loc_code;
			stTmp.sLocDesc = (*seqvar)[i].loc_desc;
			stTmp.sDisable = (*seqvar)[i].disable;
			stTmp.sSite = (*seqvar)[i].site;
			stTmp.sFailureClass = (*seqvar)[i].failure_class;
			stTmp.sAreaId = (*seqvar)[i].area_id;
			stTmp.lLinkId = (*seqvar)[i].link_id;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_EqtListItpt(CString equipType, LPVOID pDataList)
{
	::itransport::ItptEqtInfoStructSeq_var seqvar;
	if (pCorbaClient->Get_EqtListItpt(equipType, seqvar) == TRUE) {
		CGlobeVar::ST_ItptEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_ItptEqtInfoStruct,
			   CGlobeVar::ST_ItptEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_ItptEqtInfoStruct,
				CGlobeVar::ST_ItptEqtInfoStruct> *)pDataList;
		aTmpList->RemoveAll();

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.eqpt_code = (*seqvar)[i].eqpt_code;
			stTmp.eqpt_type = (*seqvar)[i].eqpt_type;
			stTmp.eqpt_desc = (*seqvar)[i].eqpt_desc;
			stTmp.loc_desc = (*seqvar)[i].loc_desc;
			stTmp.failure_class = (*seqvar)[i].failure_class;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

//////////////////////Old Function //////////////////
/*BOOL CITSEquipCtrl::Get_EqtList(CString EqtID, LPVOID pDataList)
{
	//long CO_Get_EqtList(in string eqt_type, out EMASEqtInfoStructSeq eqt_lst);

	::itransport::EMASEqtInfoStructSeq_var seqvar;

	if (pCorbaClient->Get_EqtList(EqtID,seqvar) == TRUE) {
		CGlobeVar::ST_EMASEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.sEQT_ID = (*seqvar)[i].EQT_ID ;
			stTmp.sEQT_Name = (*seqvar)[i].EQT_NAME;
			stTmp.rTagging = (*seqvar)[i].Tagging;
			stTmp.rEWAY_CODE = (*seqvar)[i].EWAY_CODE;
			stTmp.rDIR = (*seqvar)[i].DIR ;
			stTmp.fKM_MARK = (*seqvar)[i].KM_MARK;
			stTmp.rZONE_ID = (*seqvar)[i].ZONE_ID;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}*/

BOOL CITSEquipCtrl::Get_EmasToggleDuration(CString EquipType, short &sDuration, bool suppressErrDlg)
{
	if (pCorbaClient->Get_EmasToggleDuration(EquipType, sDuration, suppressErrDlg) == TRUE) {
		log.Message("CITSEquipCtrl::Get_EmasToggleDuration(" + EquipType + "): ", "Duration = " + StringUtil::toString(sDuration));
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Set_EmasToggleDuration(CString UserId, CString EquipType, short sDuration)
{
	return pCorbaClient->Set_EmasToggleDuration(UserId, EquipType, sDuration);
}

BOOL CITSEquipCtrl::EMAS_Remote_Ctrl(ST_EMAS_REMOTE_CTRL stRemoteCtrl)
{
	if (pCorbaClient->EMASRemoteControl(stRemoteCtrl.UserID,
										stRemoteCtrl.CmdID,
										stRemoteCtrl.EquipID,
										stRemoteCtrl.CtrlTypeCode,
										stRemoteCtrl.NewValue) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::EMAS_Remote_Ctrl_Tagging(ST_EMAS_REMOTE_CTRL stRemoteCtrl)
{
	if (pCorbaClient->EMAS_Remote_Ctrl_Tagging(stRemoteCtrl.UserID,
												stRemoteCtrl.CmdID,
												stRemoteCtrl.EquipID,
												stRemoteCtrl.CtrlTypeCode,
												atoi(stRemoteCtrl.NewValue),
												stRemoteCtrl.Comments) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_VideoMonitorList(LPVOID pDataList)
{
	::itransport::VideoMonitorInfoStructSeq_var eqt_lst;

	if (pCorbaClient->Get_VideoMonitorList(eqt_lst) == TRUE) {
		CGlobeVar::ST_VideoMonitorInfoStruct stTmp;
		CArray <CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_VideoMonitorInfoStruct, CGlobeVar::ST_VideoMonitorInfoStruct> *)pDataList;

		/* Added by Yinghe*/
		aTmpList->RemoveAll();

		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.sEQT_ID = (*eqt_lst)[i].EQT_ID ;
			stTmp.sEQT_NAME = (*eqt_lst)[i].EQT_NAME;
			stTmp.sLOC_DESC = (*eqt_lst)[i].LOC_DESC;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_JEYECameraList(LPVOID pDataList)
{
	::itransport::JEyeCamInfoStructSeq_var  eqt_lst;

	if (pCorbaClient->Get_JEYECameraList(eqt_lst) == TRUE) {
		CGlobeVar::JEyeCamInfoStruct stTmp;
		CArray <CGlobeVar::JEyeCamInfoStruct, CGlobeVar::JEyeCamInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::JEyeCamInfoStruct, CGlobeVar::JEyeCamInfoStruct> *)pDataList;

		/* Added by Yinghe*/
		aTmpList->RemoveAll();

		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.EQT_ID = (*eqt_lst)[i].EQT_ID ;
			stTmp.EQT_NAME = (*eqt_lst)[i].EQT_NAME;
			stTmp.LOC_DESC = (*eqt_lst)[i].LOC_DESC;
			stTmp.ATC_ID   = (*eqt_lst)[i].ATC_ID;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_KPECameraList(LPVOID pDataList)
{
	::itransport::KPECamInfoStructSeq_var  eqt_lst;

	if (pCorbaClient->Get_KPECameraList(eqt_lst) == TRUE) {
		CGlobeVar::KPECamInfoStruct stTmp;
		CArray <CGlobeVar::KPECamInfoStruct, CGlobeVar::KPECamInfoStruct>
			*aTmpList;
		aTmpList = (CArray <CGlobeVar::KPECamInfoStruct,
				CGlobeVar::KPECamInfoStruct> *)pDataList;

		aTmpList->RemoveAll();

		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.EQT_ID = (*eqt_lst)[i].EQT_ID ;
			stTmp.ADDRESS = (*eqt_lst)[i].ADDRESS;
			stTmp.LOC_DESC = (*eqt_lst)[i].LOC_DESC;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

void CITSEquipCtrl::LoadEwayList()
{
	// read data from OIE
	try
	{
		aTableEWAY_CODE_LAB.RemoveAll();
		if (pFrame->m_OIVmsLibConfig.GetConfig_Eway(&aTableEWAY_CODE_LAB) == FALSE)
		{
		IWErrorMsgDlg Dlg;
		Dlg.m_sTitle = "Equipment Tagging Config";
		Dlg.m_sMsg = "Expressway list load failed ! ";
		Dlg.DoModal();
	}
	}

	catch(...)
	{
		log.InsertExceptionError(_T(" CITSEquipCtrl::LoadEwayList()"), _T(""));
	}
}

CString CITSEquipCtrl::GetExpresswayName(unsigned short rEWAY_CODE)
{
	CString sResult = "";
	int iSize = aTableEWAY_CODE_LAB.GetSize();
	for (int i = 0; i < iSize; i++) {
		stEWayConfigStruct = aTableEWAY_CODE_LAB[i];
		unsigned short EWAY_CODE = stEWayConfigStruct.EWAY_CODE;
		CString sEWAY_LAB = stEWayConfigStruct.sEWAY_LAB;
		if (EWAY_CODE == rEWAY_CODE) {
			sResult = sEWAY_LAB;
			break;
		}
	}
	return sResult;
}

BOOL CITSEquipCtrl::Get_JEyeEquipmentList(const char* user_id, LPVOID pDataList)
{
	::itransport::JEyeEquipment_Seq_var  eqt_lst;

	if (pCorbaClient->Get_JEyeEquipmentList(user_id, eqt_lst) == TRUE) {
		CGlobeVar::ST_JEYEEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_JEYEEqtInfoStruct, CGlobeVar::ST_JEYEEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_JEYEEqtInfoStruct, CGlobeVar::ST_JEYEEqtInfoStruct> *)pDataList;

		aTmpList->RemoveAll();

		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.sEQT_Code = (*eqt_lst)[i].eqt_code   ;
			stTmp.sEQT_Type = (*eqt_lst)[i].eqt_type;
			stTmp.sEQT_Desc = (*eqt_lst)[i].desc;
			stTmp.sLOC_Desc = (*eqt_lst)[i].loc_desc;
			stTmp.sLOC_Code   = (*eqt_lst)[i].loc_code;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

/*BOOL CITSEquipCtrl::Get_FCTEquipmentList(const char* user_id, LPVOID pDataList)
{
	::itransport::STEquipment_Seq_var  eqt_lst;

	if (pCorbaClient->Get_STEquipmentList(user_id, eqt_lst) == TRUE) {
		CGlobeVar::ST_STEqtInfoStruct stTmp;
		CArray <CGlobeVar::ST_STEqtInfoStruct, CGlobeVar::ST_STEqtInfoStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_STEqtInfoStruct, CGlobeVar::ST_STEqtInfoStruct> *)pDataList;

		aTmpList->RemoveAll();

		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.eqt_id		 = (*eqt_lst)[i].eqt_id;
			stTmp.sEQT_Code_display      = (*eqt_lst)[i].eqt_code_display;
			stTmp.sEQT_Type      = (*eqt_lst)[i].eqt_type;
			stTmp.sEQT_Desc      = (*eqt_lst)[i].desc;
			stTmp.sLOC_Desc      = (*eqt_lst)[i].loc_desc;
			stTmp.sLOC_Code      = (*eqt_lst)[i].loc_code;
			stTmp.sFailure_Class = (*eqt_lst)[i].failure_class;
			stTmp.sZone_Id		 = (*eqt_lst)[i].zone_id;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}*/

void CITSEquipCtrl::GetEquipStatus_ST(CString EqtID, LPVOID pStatus)
{
	CString sTemp, sCtlType;
	bool isSGTEqt = false;
	::CORBA::Any_var Cur_Status;
	
	
	int nPos = EqtID.Find("_");
	sTemp = EqtID.Left(nPos);   // Class ID
	sTemp.MakeUpper();

	if (EqtID.Mid(5,2).CompareNoCase("02") == 0)
	{
		isSGTEqt = true;
		log.TraceFormat("CITSEquipCtrl::GetEquipStatus_ST","This is a SGT equipment");
	} 
	else 
	{
		isSGTEqt = false;
	}

	CIWErrorLog log;
	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
		dlg.DoModal();
		return;
	}
	pCorbaClient->GetEquipStatus_ST(EqtID, pStatus, Cur_Status);
	
	log.TraceFormat("CITSEquipCtrl::GetEquipStatus_ST","Get equipment status done");
	
	// Air Con
	if (sTemp.Compare("ACM")==0 )
	{
		itransport::ACM_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::ACM_ST *tmpPtr;
		tmpPtr = (CGlobeVar::ACM_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	// FAF
	if (sTemp.Compare("FAF")==0)
	{
		itransport::FAF_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::FAF_ST *tmpPtr;
		tmpPtr = (CGlobeVar::FAF_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->ac_state = (const char*)_val.ac_state;			//WangDa modified for WVT version
		tmpPtr->fan_state = (const char*)_val.fan_state;
		tmpPtr->runnable_control = (const char*)_val.startstop_control;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}
	//MVF				//WangDa created for WVT version
	if (sTemp.Compare("MVF")==0)
	{
		itransport::MVF_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::MVF_ST *tmpPtr;
		tmpPtr = (CGlobeVar::MVF_ST *)pStatus;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.fan_state;
		tmpPtr->power_state = (const char*)_val.pwr_state;
		tmpPtr->CRH = (const char*)_val.maint_hr;
		tmpPtr->MRH = (const char*)_val.maint_hr;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}
	//TS				//WangDa created for WVT version//Zhenbiao modified for SGT version
	if (sTemp.Compare("TS")==0)
	{
		itransport::TS_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::TS_ST *tmpPtr;
		tmpPtr = (CGlobeVar::TS_ST *)pStatus;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->dim_level = (const char*)_val.dim_level;
	    tmpPtr->dim_mode = (const char*)_val.dim_mode;
		tmpPtr->state = (const char*)_val.state;
		tmpPtr->mode = (const char*)_val.mode;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}
	//FOP				//WangDa created for WVT version
	if (sTemp.Compare("FOP")==0)
	{
		itransport::FOP_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::FOP_ST *tmpPtr;
		tmpPtr = (CGlobeVar::FOP_ST *)pStatus;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
		tmpPtr->CRH = (const char*) _val.cont_hr;
		tmpPtr->MRH = (const char*) _val.maint_hr;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}

	//DSV				//WangDa created for WVT version
	if (sTemp.Compare("DSV")==0)
	{
		itransport::DSV_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::DSV_ST *tmpPtr;
		tmpPtr = (CGlobeVar::DSV_ST *)pStatus;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}
	// NES
	if (sTemp.Compare("NES")==0)
	{
		itransport::NES_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::NES_ST *tmpPtr;
		tmpPtr = (CGlobeVar::NES_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}
	// NLT
	if (sTemp.Compare("NLTS")==0)
	{
		CIWErrorLog log;
		log.InsertLog("here","here","here");
		itransport::NLT_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::NLT_ST *tmpPtr;
		tmpPtr = (CGlobeVar::NLT_ST *)pStatus;
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	// BEA
	if (sTemp.Compare("BEA")==0)
	{
		itransport::BEA_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::BEA_ST *tmpPtr;
		tmpPtr = (CGlobeVar::BEA_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
	//	tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	// GEN
	if (sTemp.Compare("GEN")==0)
	{
		itransport::GEN_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::GEN_ST *tmpPtr;
		tmpPtr = (CGlobeVar::GEN_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
        tmpPtr->cont_hr = (const char*)_val.cont_hr;
		tmpPtr->maint_hr =(const char*)_val.maint_hr;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

   	// Circuit Breaker
	if (sTemp.Compare("CB")==0)
	{
		itransport::CB_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::CB_ST *tmpPtr;
		tmpPtr = (CGlobeVar::CB_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->state = (const char*)_val.state;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	// JFN
	if ( sTemp.Compare("JFN")==0 ||  sTemp.Compare("JFNG") ==0 )
	{
		itransport::JFN_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::JFN_ST *tmpPtr;
		tmpPtr = (CGlobeVar::JFN_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
	
		tmpPtr->fan_mode = (const char*)_val.fan_mode;
		tmpPtr->dir_status = (const char*)_val.dir_status;
		tmpPtr->local_mode = (const char*)_val.local_mode;
	    tmpPtr->maint_mode = (const char*)_val.maint_mode;
		tmpPtr->curr_mode = (const char*)_val.curr_mode;
		tmpPtr->status = (const char*)_val.status;
		tmpPtr->cont_hr = (const char*)_val.cont_hr;
		tmpPtr->maint_hr =(const char*)_val.maint_hr;
		tmpPtr->freq_start =(const char*)_val.freq_start;
		tmpPtr->freq_stop =(const char*)_val.freq_stop;
		
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		return;
	}// LUS
	if (sTemp.Compare("LUS") == 0)
	{
		
		itransport::LUS_Status_ST _val;
	
		itransport::_extract_from_any(Cur_Status, _val);

		CGlobeVar::LUS_ST *tmpPtr;

		tmpPtr = (CGlobeVar::LUS_ST *)pStatus;
	
		tmpPtr->eqt_id = EqtID;
	
		tmpPtr->alarm= (const char*)_val.alarm;

	//	tmpPtr->state = (const char*)_val.state;

		tmpPtr->no_lane = (const char*)_val.no_lane;
	
		tmpPtr->dim_level = (const char*)_val.dim_level;
	
	    tmpPtr->dim_mode = (const char*)_val.dim_mode;
	
		tmpPtr->disp_status = (const char*)_val.disp_status;
	
		tmpPtr->tagging = _val.tagging;
	
		tmpPtr->comments = _val.comments;

		

		return;
	}


	if (sTemp.Compare("PTZ")==0)
	{
		itransport::PTZ_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::PTZ_ST *tmpPtr;
		tmpPtr = (CGlobeVar::PTZ_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->Locked= _val.Locked;
		return;
	}

	//LSC						WangDa added for WVT version //Zhenbiao modified for SGT version
	if (sTemp.Compare("LSC") == 0){
		if ((EqtID.Find("_01_") != -1)||(EqtID.Find("_02_") != -1))
		{
			itransport::LSC_Status_ST _val;
			itransport::_extract_from_any(Cur_Status,_val);
			CGlobeVar::LSC_ST *tmpPtr;
			tmpPtr = (CGlobeVar::LSC_ST *)pStatus;
			
			tmpPtr->eqt_id = EqtID;
			tmpPtr->request = _val.lsc_request;
			tmpPtr->control_mode = _val.cur_ctrl_mode;
			tmpPtr->current_mode = _val.cur_emer_mode;
			tmpPtr->local_mode = _val.cur_itpms_mode;
			tmpPtr->current_ven_mode = _val.cur_ven_mode;
			tmpPtr->sugg_ven_mode = _val.sug_ven_mode;
			tmpPtr->alarm = _val.alarm;
			tmpPtr->tagging = _val.tagging;
			tmpPtr->comments = _val.comments;
			
			return;
		}
	}

	// TLS
	if (sTemp.Compare("TLS")==0)
	{
		
		itransport::TLS_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::TLS_ST *tmpPtr;
		tmpPtr = (CGlobeVar::TLS_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
	//	tmpPtr->state = (const char*)_val.state;
        tmpPtr->override_mode = (const char*)_val.override_mode;
		tmpPtr->switch_stage =(const char*)_val.switch_stage;
        tmpPtr->light_reading =(const char*)_val.light_reading;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	if (sTemp.Compare("TLC")==0)								//WangDa added for WVT version
	{
		itransport::TLC_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::TLC_ST *tmpPtr;
		tmpPtr = (CGlobeVar::TLC_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm = (const char*)_val.alarm;
		tmpPtr->mode = (const char*)_val.mode;
		tmpPtr->state = (const char*)_val.state;
		tmpPtr->local_status = (const char*)_val.local_status;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}
	// RBBI
	if (sTemp.Compare("RBBI")==0 || sTemp.Compare("RBIW")==0)    //WangDa modified for WVT version     
	{
		itransport::RBBI_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::RBBI_ST *tmpPtr;
		tmpPtr = (CGlobeVar::RBBI_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
//		tmpPtr->state = (const char*)_val.state;
        tmpPtr->msg_id1 = (const char*)_val.msg_id1;
		tmpPtr->msg_id2 = (const char*)_val.msg_id2;
		tmpPtr->msg_id3 = (const char*)_val.msg_id3;
		tmpPtr->msg_id4 = (const char*)_val.msg_id4;

		tmpPtr->channel_id1 =(const char*)_val.channel_id1;
		tmpPtr->channel_id2 =(const char*)_val.channel_id2;
		tmpPtr->channel_id3 =(const char*)_val.channel_id3;
		tmpPtr->channel_id4 =(const char*)_val.channel_id4;

		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	// SVMS
	if (sTemp.Compare("AVMS")==0)			//WangDa created for WVT version
	{	
		log.TraceFormat("CITSEquipCtrl::GetEquipStatus_ST","AVMS equipment status processing");

		if (isSGTEqt)
		{
			itransport::VMS_Status_ST  _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_COLORVMS *tmpPtr;
			tmpPtr = (CGlobeVar::ST_COLORVMS *)pStatus;

			tmpPtr->eqt_id = _val.equipId;
			tmpPtr->defaultColor = _val.defaultColor;
			tmpPtr->alarm= (const char*)_val.alarm;
			tmpPtr->type = _val.type;
			tmpPtr->flash_mode = _val.flash_mode;
			tmpPtr->dim_level = _val.dim_level;
			tmpPtr->dim_mode = _val.dim_mode;
			tmpPtr->page_flag = _val.page_flag;
			tmpPtr->page_msg = _val.page_msg;
			
			tmpPtr->tagging = _val.tagging;
			tmpPtr->comments = _val.comments;

 			pApp->pVmsHandling->UpdateSGTColorVms(*tmpPtr);
		} 
		else
		{
			itransport::VMS_Status_ST  _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::SVMS_ST *tmpPtr;
			tmpPtr = (CGlobeVar::SVMS_ST *)pStatus;
			
			tmpPtr->eqt_id = EqtID;
			tmpPtr->alarm= (const char*)_val.alarm;
			tmpPtr->type = _val.type;
			tmpPtr->flash_mode = _val.flash_mode;
			tmpPtr->dim_level = _val.dim_level;
			tmpPtr->dim_mode = _val.dim_mode;
			tmpPtr->page_flag = _val.page_flag;
			tmpPtr->page_msg = _val.page_msg;
			
			tmpPtr->tagging = _val.tagging;
			tmpPtr->comments = _val.comments;
		}

		
		return;

	}

	// BVMS
	if (sTemp.Compare("TMD")==0)				//WangDa created for WVT version
	{
		itransport::VMS_Status_ST  _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::BVMS_ST *tmpPtr;
		tmpPtr = (CGlobeVar::BVMS_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
        tmpPtr->type = _val.type;
		tmpPtr->flash_mode = _val.flash_mode;
        tmpPtr->dim_level = _val.dim_level;
		tmpPtr->dim_mode = _val.dim_mode;
		tmpPtr->page_flag = _val.page_flag;
		tmpPtr->page_msg = _val.page_msg;

		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;

		return;
	}

	if (sTemp.Compare("EVMS")==0)			//WangDa added for WVT version
	{
		log.TraceFormat("CITSEquipCtrl::GetEquipStatus_ST","EVMS equipment status processing");

		if (isSGTEqt)
		{
			itransport::VMS_Status_ST  _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_COLORVMS *tmpPtr;
			tmpPtr = (CGlobeVar::ST_COLORVMS *)pStatus;

			tmpPtr->eqt_id = _val.equipId;
			tmpPtr->defaultColor = _val.defaultColor;
			tmpPtr->alarm= (const char*)_val.alarm;
			tmpPtr->type = _val.type;
			tmpPtr->flash_mode = _val.flash_mode;
			tmpPtr->dim_level = _val.dim_level;
			tmpPtr->dim_mode = _val.dim_mode;
			tmpPtr->page_flag = _val.page_flag;
			tmpPtr->page_msg = _val.page_msg;
			
			tmpPtr->tagging = _val.tagging;
			tmpPtr->comments = _val.comments;
			
 			pApp->pVmsHandling->UpdateSGTColorVms(*tmpPtr);
		} 
		else
		{
			itransport::VMS_Status_ST  _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::EVMS_ST *tmpPtr;
			tmpPtr = (CGlobeVar::EVMS_ST *)pStatus;
			
			tmpPtr->eqt_id = EqtID;
			tmpPtr->alarm= (const char*)_val.alarm;
			tmpPtr->type = _val.type;
			tmpPtr->flash_mode = _val.flash_mode;
			tmpPtr->dim_level = _val.dim_level;
			tmpPtr->dim_mode = _val.dim_mode;
			tmpPtr->page_flag = _val.page_flag;
			tmpPtr->page_msg = _val.page_msg;
			
			tmpPtr->tagging = _val.tagging;
			tmpPtr->comments = _val.comments;
		}
		
		return;
	}
	if (sTemp.Compare("DCT")==0
		||sTemp.Compare("DRTM") == 0
		||sTemp.Compare("ERBG") == 0
		||sTemp.Compare("WWFL") == 0
		||sTemp.Compare("IASC") == 0)								//WangDa added for WVT version
	{
		itransport::OTHERS_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::OTHERS_ST *tmpPtr;
		tmpPtr = (CGlobeVar::OTHERS_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm = (const char*)_val.alarm;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}
	
	if (sTemp.Compare("DOR") == 0
		||sTemp.Compare("ELDR") == 0
		||sTemp.Compare("FEDR") == 0
		||sTemp.Compare("ITDR") == 0
		||sTemp.Compare("DDR") == 0)								//WangDa added for WVT version
	{
		itransport::DOR_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::DOR_ST *tmpPtr;
		tmpPtr = (CGlobeVar::DOR_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm = (const char*)_val.alarm;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		tmpPtr->state = _val.state;
		
		return;
	}

	if (sTemp.Compare("EDR") == 0)			//Zhenbiao added for SGT version
	{
		itransport::EDR_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::EDR_ST *tmpPtr;
		tmpPtr = (CGlobeVar::EDR_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm = (const char*)_val.alarm;
		tmpPtr->lockstatus= (const char*)_val.lockstatus;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		tmpPtr->state = _val.state;
		
		return;
	}

	// STE
	if (sTemp.Compare("STE")==0)			//Zhenbiao added for SGT version
	{
		itransport::STE_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::STE_ST *tmpPtr;
		tmpPtr = (CGlobeVar::STE_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		//	tmpPtr->alarm= (const char*)_val.alarm;
		tmpPtr->topstatus = (const char*)_val.topstatus;
		tmpPtr->bottomstatus = (const char*)_val.bottomstatus;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}

	// CAL
	if (sTemp.Compare("CAL")==0)			//Zhenbiao added for SGT version
	{
		itransport::CAL_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::CAL_ST *tmpPtr;
		tmpPtr = (CGlobeVar::CAL_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		tmpPtr->calstate = (const char*)_val.calstate;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}

	// WWCP
	if (sTemp.Compare("WWCP")==0)			//Zhenbiao added for SGT version
	{
		itransport::WWCP_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::WWCP_ST *tmpPtr;
		tmpPtr = (CGlobeVar::WWCP_ST *)pStatus;
		
		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm = (const char*)_val.alarm;
		tmpPtr->controlstatus = (const char*)_val.controlstatus;
		tmpPtr->mode = (const char*)_val.mode;
		tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		
		return;
	}

	// Others can not controlable equipment
	/*	itransport::OTHERS_Status_ST _val;
		itransport::_extract_from_any(Cur_Status, _val);
		CGlobeVar::OTHERS_ST *tmpPtr;
		tmpPtr = (CGlobeVar::OTHERS_ST *)pStatus;

		tmpPtr->eqt_id = EqtID;
		tmpPtr->alarm= (const char*)_val.alarm;
        tmpPtr->tagging = _val.tagging;
		tmpPtr->comments = _val.comments;
		return;*/
}

bool CITSEquipCtrl::GetEquipStatus_EA(CString EqtID, LPVOID pStatus, bool showMsgbox)
{
	CString sTemp, sCtlType;
	::CORBA::Any_var Cur_Status;
	itransport::Equip_AckStatus_Seq_var ack_seq;

	sTemp = EquipIdParser::GetEaEquipType(EqtID);
	sTemp.MakeUpper();

	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		if (showMsgbox)
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
			dlg.DoModal();
		}

		return false;
	}

	if (!pCorbaClient->GetEquipStatus_EA(EqtID, pStatus, Cur_Status, ack_seq))
	{
		if (showMsgbox)
		{
			AfxMessageBox("Failed to get " + EqtID + " status");
		}

		return false;
	}

	try {
		if (sTemp.Compare("RVMS") == 0)
		{
			//log.InsertLog("EquipCtrl", "CITSEquipCtrl::GetEquipStatus_EA()" + _ITPT_LOC, "EquipType = " + sTemp);
			itransport::RVMS_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_RVMS *tmpPtr;
			tmpPtr = (CGlobeVar::ST_RVMS *)pStatus;

			//Save emf file when try to get current status
			pApp->pVmsHandling->UpdateRvms(EqtID, _val);

			tmpPtr->Eqt_Id = EqtID;
			//log.InsertLog("EquipCtrl", "CITSEquipCtrl::GetEquipStatus_EA()", "EquipId = " + tmpPtr->Eqt_Id);
			tmpPtr->iVmsStat = _val.vmsStat;
			tmpPtr->iDimMode = _val.dimMode;
			tmpPtr->iDimLvl = _val.dimLvl;
			tmpPtr->iDisplayMode = _val.displayMode;
			tmpPtr->iToggleMode = _val.toggleMode;

			//log.InsertLog("EquipCtrl", "CITSEquipCtrl::GetEquipStatus_EA()", "Page length = " + StringUtil::toString((long)_val.pages.length()));
			if (_val.pages.length() < 3)
			{
				//Reset
				for (int i = 0; i < 3; ++i)
					tmpPtr->pages[i].enabled = false;

				//Enable only available pages
				for (int j = 0; j < _val.pages.length(); ++j) {
					tmpPtr->pages[j].enabled = true;
					tmpPtr->pages[j].iPageMode = _val.pages[j].pageMode;
					tmpPtr->pages[j].iTemplateId = _val.pages[j].templateId;

					tmpPtr->pages[j].sLine1 = _val.pages[j].Line1;
					tmpPtr->pages[j].sLine2 = _val.pages[j].Line2;
					tmpPtr->pages[j].sLine3 = _val.pages[j].Line3;
					tmpPtr->pages[j].sLine4 = _val.pages[j].Line4;
					tmpPtr->pages[j].sLine5 = _val.pages[j].Line5;
					tmpPtr->pages[j].sLine6 = _val.pages[j].Line6;
					tmpPtr->pages[j].sLineColor1 = _val.pages[j].LineColor1;
					tmpPtr->pages[j].sLineColor2 = _val.pages[j].LineColor2;
					tmpPtr->pages[j].sLineColor3 = _val.pages[j].LineColor3;
					tmpPtr->pages[j].sLineColor4 = _val.pages[j].LineColor4;
					tmpPtr->pages[j].sLineColor5 = _val.pages[j].LineColor5;
					tmpPtr->pages[j].sLineColor6 = _val.pages[j].LineColor6;
					tmpPtr->pages[j].iPicCode1 = _val.pages[j].PicCode1;
					tmpPtr->pages[j].iPicCode2 = _val.pages[j].PicCode2;
					tmpPtr->pages[j].iPicCode3 = _val.pages[j].PicCode3;
					tmpPtr->pages[j].iPicCode4 = _val.pages[j].PicCode4;
					tmpPtr->pages[j].iPicCode5 = _val.pages[j].PicCode5;
				}
			}
			else {
				for (int i = 0; i < 3; ++i) {
					tmpPtr->pages[i].enabled = true;
					tmpPtr->pages[i].iPageMode = _val.pages[i].pageMode;
					tmpPtr->pages[i].iTemplateId = _val.pages[i].templateId;
					tmpPtr->pages[i].sLine1 = _val.pages[i].Line1;
					tmpPtr->pages[i].sLine2 = _val.pages[i].Line2;
					tmpPtr->pages[i].sLine3 = _val.pages[i].Line3;
					tmpPtr->pages[i].sLine4 = _val.pages[i].Line4;
					tmpPtr->pages[i].sLine5 = _val.pages[i].Line5;
					tmpPtr->pages[i].sLine6 = _val.pages[i].Line6;
					tmpPtr->pages[i].sLineColor1 = _val.pages[i].LineColor1;
					tmpPtr->pages[i].sLineColor2 = _val.pages[i].LineColor2;
					tmpPtr->pages[i].sLineColor3 = _val.pages[i].LineColor3;
					tmpPtr->pages[i].sLineColor4 = _val.pages[i].LineColor4;
					tmpPtr->pages[i].sLineColor5 = _val.pages[i].LineColor5;
					tmpPtr->pages[i].sLineColor6 = _val.pages[i].LineColor6;
					tmpPtr->pages[i].iPicCode1 = _val.pages[i].PicCode1;
					tmpPtr->pages[i].iPicCode2 = _val.pages[i].PicCode2;
					tmpPtr->pages[i].iPicCode3 = _val.pages[i].PicCode3;
					tmpPtr->pages[i].iPicCode4 = _val.pages[i].PicCode4;
					tmpPtr->pages[i].iPicCode5 = _val.pages[i].PicCode5;
				}
			}
		}
		else if (sTemp.Compare("CVMS") == 0)
		{
			//log.InsertLog("EquipCtrl", "CITSEquipCtrl::GetEquipStatus_EA()" + _ITPT_LOC, "EquipType = CVMS");
			itransport::CVMS_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_CVMS *tmpPtr;
			tmpPtr = (CGlobeVar::ST_CVMS *)pStatus;

			//Save emf file when try to get current status
			pApp->pVmsHandling->UpdateCvms(EqtID, _val);

			tmpPtr->Eqt_Id = EqtID;
			//log.InsertLog("EquipCtrl", "CITSEquipCtrl::GetEquipStatus_EA()", "EquipId = " + tmpPtr->Eqt_Id);
			tmpPtr->iVmsStat = _val.vmsStat;
			tmpPtr->iDimMode = _val.dimMode;
			tmpPtr->iDimLvl = _val.dimLvl;
			tmpPtr->iDisplayMode = _val.displayMode;
			tmpPtr->iToggleMode = _val.toggleMode;
			int page_length = _val.pages.length();
			if (page_length < 3)
			{
				//Reset
				for (int i = 0; i < 3; ++i)
					tmpPtr->pages[i].enabled = false;

				//Enable only available pages
				for (int j = 0; j < page_length; ++j) {
					tmpPtr->pages[j].enabled = true;
					tmpPtr->pages[j].iPageMode = _val.pages[j].pageMode;
					tmpPtr->pages[j].iTemplateId = _val.pages[j].templateId;
					tmpPtr->pages[j].sLine1 = _val.pages[j].Line1;
					tmpPtr->pages[j].sLine2 = _val.pages[j].Line2;
					tmpPtr->pages[j].sLine3 = _val.pages[j].Line3;
					tmpPtr->pages[j].sLine4 = _val.pages[j].Line4;
					tmpPtr->pages[j].sLine5 = _val.pages[j].Line5;
					tmpPtr->pages[j].sLine6 = _val.pages[j].Line6;
					tmpPtr->pages[j].sLineColor1 = _val.pages[j].LineColor1;
					tmpPtr->pages[j].sLineColor2 = _val.pages[j].LineColor2;
					tmpPtr->pages[j].sLineColor3 = _val.pages[j].LineColor3;
					tmpPtr->pages[j].sLineColor4 = _val.pages[j].LineColor4;
					tmpPtr->pages[j].sLineColor5 = _val.pages[j].LineColor5;
					tmpPtr->pages[j].sLineColor6 = _val.pages[j].LineColor6;
					tmpPtr->pages[j].iPicCode1 = _val.pages[j].PicCode1;
					tmpPtr->pages[j].iPicCode2 = _val.pages[j].PicCode2;
					tmpPtr->pages[j].iPicCode3 = _val.pages[j].PicCode3;
					tmpPtr->pages[j].iPicCode4 = _val.pages[j].PicCode4;
					tmpPtr->pages[j].iPicCode5 = _val.pages[j].PicCode5;
				}
			}
			else {
				for (int i = 0; i < 3; ++i) {
					tmpPtr->pages[i].enabled = true;
					tmpPtr->pages[i].iPageMode = _val.pages[i].pageMode;
					tmpPtr->pages[i].iTemplateId = _val.pages[i].templateId;
					tmpPtr->pages[i].sLine1 = _val.pages[i].Line1;
					tmpPtr->pages[i].sLine2 = _val.pages[i].Line2;
					tmpPtr->pages[i].sLine3 = _val.pages[i].Line3;
					tmpPtr->pages[i].sLine4 = _val.pages[i].Line4;
					tmpPtr->pages[i].sLine5 = _val.pages[i].Line5;
					tmpPtr->pages[i].sLine6 = _val.pages[i].Line6;
					tmpPtr->pages[i].sLineColor1 = _val.pages[i].LineColor1;
					tmpPtr->pages[i].sLineColor2 = _val.pages[i].LineColor2;
					tmpPtr->pages[i].sLineColor3 = _val.pages[i].LineColor3;
					tmpPtr->pages[i].sLineColor4 = _val.pages[i].LineColor4;
					tmpPtr->pages[i].sLineColor5 = _val.pages[i].LineColor5;
					tmpPtr->pages[i].sLineColor6 = _val.pages[i].LineColor6;
					tmpPtr->pages[i].iPicCode1 = _val.pages[i].PicCode1;
					tmpPtr->pages[i].iPicCode2 = _val.pages[i].PicCode2;
					tmpPtr->pages[i].iPicCode3 = _val.pages[i].PicCode3;
					tmpPtr->pages[i].iPicCode4 = _val.pages[i].PicCode4;
					tmpPtr->pages[i].iPicCode5 = _val.pages[i].PicCode5;
				}
			}
		}
		else
		{
			itransport::EAEqt_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_EA_EQT *tmpPtr;
			tmpPtr = (CGlobeVar::ST_EA_EQT *)pStatus;

			tmpPtr->status = _val.status;
		}

		if (sTemp == "")
		{
			if (showMsgbox)
			{
				AfxMessageBox("GetEquipStatus_EA(): Unknown equipment type");
			}

			return false;
		}
	}
	catch (...)
	{
		if (showMsgbox)
		{
			AfxMessageBox("CITSEquipCtrl::GetEquipStatus_EA() - Failed to parse equipment status data structure");
		}

		return false;
	}
	return true;
}

bool CITSEquipCtrl::GetEquipStatusTagging_EA(CString EqtID, short& tagging)
{
	CString sTemp, sCtlType;
	::CORBA::Any_var Cur_Status;
	itransport::Equip_AckStatus_Seq_var ack_seq;

	sTemp = EquipIdParser::GetEaEquipType(EqtID);
	sTemp.MakeUpper();

	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
		dlg.DoModal();
		return false;
	}

	if (!pCorbaClient->GetEquipStatus_EA(EqtID, NULL, Cur_Status, ack_seq))
	{
		AfxMessageBox("Failed to get " + EqtID + " status");
		return false;
	}

	try
	{
		if (sTemp == "RVMS")
		{
			itransport::RVMS_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			tagging = _val.tagging;
		}
		else if (sTemp == "CVMS")
		{
			itransport::CVMS_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			tagging = _val.tagging;
		}
		else if (sTemp == "VMS1")
		{
			itransport::VMS1_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			tagging = _val.tagging;
		}
		else if (sTemp == "VMS2")
		{
			itransport::VMS2_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			tagging = _val.tagging;
		}
		else
		{
			itransport::EAEqt_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			tagging = _val.tagging;
		}
	}
	catch (...)
	{
		AfxMessageBox("CITSEquipCtrl::GetEquipStatusTagging_EA() - Failed to get tagging status");
		log.InsertLog("Equip control", "CITSEquipCtrl::GetEquipStatusTagging_EA()", "Failed to get tagging status" );
		return false;
	}
	return true;
}

bool CITSEquipCtrl::GetEquipStatus_PGS(CString EqtID, LPVOID pStatus)
{
	CString sTemp, sCtlType;
	::CORBA::Any_var Cur_Status;
	itransport::Equip_AckStatus_Seq_var ack_seq;

	sTemp = EquipIdParser::GetPgsEquipType(EqtID);
	sTemp.MakeUpper();

	// CORBA connection already down.
	if (pApp->pCorbaIW->GetIWCorbaStatus() == true)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Connection with the server is down, cannot proceed your request.";
		dlg.DoModal();
		return false;
	}

	if (!pCorbaClient->GetEquipStatus_PGS(EqtID, pStatus, Cur_Status, ack_seq))
	{
		AfxMessageBox("Failed to get " + EqtID + " status");
		return false;
	}

	try
	{
		if (sTemp.Compare("VMS1") == 0)
		{
			itransport::VMS1_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_VMS1 *tmpPtr;
			tmpPtr = (CGlobeVar::ST_VMS1 *)pStatus;

			//Save emf file when try to get current status
			pApp->pVmsHandling->UpdateVms1(EqtID, _val);

			tmpPtr->Eqt_Id = EqtID;
			tmpPtr->iVmsStat = _val.vmsStat;
			tmpPtr->iBrightLvl = _val.brightLvl;
			tmpPtr->iDimMode = _val.dimMode;
			tmpPtr->iMessageMode = _val.messageMode;
			tmpPtr->iDisplayMode = _val.displayMode;
			tmpPtr->iToggleTime = _val.toggleTime;
			tmpPtr->iScrollingTime = _val.ScrollingTime;
			tmpPtr->bSchedule = _val.schedule;
			tmpPtr->lStartTime = _val.startTime;
			tmpPtr->lEndTime = _val.endTime;


			log.Trace("CITSEquipCtrl::GetEquipStatus_PGS() - VMS1", "page length = " + StringUtil::toString((int)_val.pages.length()));
			if (_val.pages.length() < 3)
			{
				//Reset
				for (int i = 0; i < 3; ++i)
					tmpPtr->pages[i].enabled = false;

				//Enable only available pages
				for (int j = 0; j < _val.pages.length(); ++j) {
					tmpPtr->pages[j].enabled = true;
					tmpPtr->pages[j].sLine1 = _val.pages[j].Line1;
					tmpPtr->pages[j].sLine2 = _val.pages[j].Line2;
					tmpPtr->pages[j].sLine3 = _val.pages[j].Line3;
					tmpPtr->pages[j].sLine4 = _val.pages[j].Line4;
					tmpPtr->pages[j].sLine5 = _val.pages[j].Line5;
					tmpPtr->pages[j].sLine6 = _val.pages[j].Line6;
				}
			}
			else {
				for (int i = 0; i < 3; ++i)
				{
					tmpPtr->pages[i].enabled = true;
					tmpPtr->pages[i].sLine1 = _val.pages[i].Line1;
					tmpPtr->pages[i].sLine2 = _val.pages[i].Line2;
					tmpPtr->pages[i].sLine3 = _val.pages[i].Line3;
					tmpPtr->pages[i].sLine4 = _val.pages[i].Line4;
					tmpPtr->pages[i].sLine5 = _val.pages[i].Line5;
					tmpPtr->pages[i].sLine6 = _val.pages[i].Line6;
				}
			}
		}

		if (sTemp.Compare("VMS2") == 0)
		{
			itransport::VMS2_Status _val;
			itransport::_extract_from_any(Cur_Status, _val);
			CGlobeVar::ST_VMS2 *tmpPtr;
			tmpPtr = (CGlobeVar::ST_VMS2 *)pStatus;

			//Save emf file when try to get current status
			pApp->pVmsHandling->UpdateVms2(EqtID, _val);

			tmpPtr->Eqt_Id = EqtID;
			tmpPtr->iVmsStat = _val.vmsStat;
			tmpPtr->iBrightLvl = _val.brightLvl;
			tmpPtr->iDimMode = _val.dimMode;
			tmpPtr->iMessageMode = _val.messageMode;
			tmpPtr->iDisplayMode = _val.displayMode;
			tmpPtr->iToggleTime = _val.toggleTime;
			tmpPtr->iScrollingTime = _val.ScrollingTime;
			tmpPtr->bSchedule = _val.schedule;
			tmpPtr->lStartTime = _val.startTime;
			tmpPtr->lEndTime = _val.endTime;

			if (_val.pages.length() < 3)
			{
				//Reset
				for (int i = 0; i < 3; ++i)
					tmpPtr->pages[i].enabled = false;

				//Enable only available pages
				for (int j = 0; j < _val.pages.length(); ++j) {
					tmpPtr->pages[j].enabled = true;
					tmpPtr->pages[j].sLine1 = _val.pages[j].Line1;
					tmpPtr->pages[j].sLine2 = _val.pages[j].Line2;
					tmpPtr->pages[j].sLine3 = _val.pages[j].Line3;
					tmpPtr->pages[j].sLine4 = _val.pages[j].Line4;
					tmpPtr->pages[j].sLine5 = _val.pages[j].Line5;
					tmpPtr->pages[j].sLine6 = _val.pages[j].Line6;
				}
			}
			else {
				for (int i = 0; i < 3; ++i)
				{
					tmpPtr->pages[i].enabled = true;
					tmpPtr->pages[i].sLine1 = _val.pages[i].Line1;
					tmpPtr->pages[i].sLine2 = _val.pages[i].Line2;
					tmpPtr->pages[i].sLine3 = _val.pages[i].Line3;
					tmpPtr->pages[i].sLine4 = _val.pages[i].Line4;
					tmpPtr->pages[i].sLine5 = _val.pages[i].Line5;
					tmpPtr->pages[i].sLine6 = _val.pages[i].Line6;
				}
			}
		}
	}
	catch (...)
	{
		AfxMessageBox("CITSEquipCtrl::GetEquipStatus_PGS() - Failed to parse equipment status data structure");
		return false;
	}
	return true;
}

BOOL CITSEquipCtrl::Get_RBBIMessageList(LPVOID pDataList)
{
	::itransport::RBBI_Message_StructSeq_var  eqt_lst;

	if (pCorbaClient->Get_FCTRBBIMessageList(eqt_lst) == TRUE) {
		CGlobeVar::RBBIMsgStruct_ST stTmp;
		CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> *aTmpList;
		aTmpList = (CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> *)pDataList;

		aTmpList->RemoveAll();

		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.sMsg_ID = (*eqt_lst)[i].msg_id;
			stTmp.sMsg_Title = (*eqt_lst)[i].msg_title;
			stTmp.sMsg_Text = (*eqt_lst)[i].msg_text;
			stTmp.sMsg_Zone = (*eqt_lst)[i].msg_zone;
			stTmp.sMsg_Filename = (*eqt_lst)[i].msg_filename;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_RBBIWMessageList(LPVOID pDataList)					//WangDa added for WVT version
{
	::itransport::RBBI_Message_StructSeq_var eqt_lst;

	if (pCorbaClient->Get_WSVRBBIMessageList(eqt_lst) == TRUE){
		CGlobeVar::RBBIMsgStruct_ST stTmp;
		CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> *aTmpList;
		aTmpList = (CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> *)pDataList;
		
		aTmpList->RemoveAll();
		
		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.sMsg_ID = (*eqt_lst)[i].msg_id;
			stTmp.sMsg_Title = (*eqt_lst)[i].msg_title;
			stTmp.sMsg_Text = (*eqt_lst)[i].msg_text;
			stTmp.sMsg_Zone = (*eqt_lst)[i].msg_zone;
			stTmp.sMsg_Filename = (*eqt_lst)[i].msg_filename;
			
			aTmpList->Add(stTmp);
	}
	return TRUE;
	}else{
		return FALSE;
	}
}

BOOL CITSEquipCtrl::Get_RBBIWSGTMessageList(LPVOID pDataList)					//Zhenbiao added for SGT version
{
	::itransport::RBBI_Message_StructSeq_var eqt_lst;
	
	if (pCorbaClient->Get_SGTRBBIMessageList(eqt_lst) == TRUE){
		CGlobeVar::RBBIMsgStruct_ST stTmp;
		CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> *aTmpList;
		aTmpList = (CArray <CGlobeVar::RBBIMsgStruct_ST, CGlobeVar::RBBIMsgStruct_ST> *)pDataList;
		
		aTmpList->RemoveAll();
		
		for (int i = 0; i < eqt_lst->length(); i++) {
			stTmp.sMsg_ID = (*eqt_lst)[i].msg_id;
			stTmp.sMsg_Title = (*eqt_lst)[i].msg_title;
			stTmp.sMsg_Text = (*eqt_lst)[i].msg_text;
			stTmp.sMsg_Zone = (*eqt_lst)[i].msg_zone;
			stTmp.sMsg_Filename = (*eqt_lst)[i].msg_filename;
			
			aTmpList->Add(stTmp);
		}
		return TRUE;
	}else{
		return FALSE;
	}
}

BOOL CITSEquipCtrl::ST_Remote_Ctrl_Tagging(ST_EMAS_REMOTE_CTRL stRemoteCtrl)
{
	if (pCorbaClient->ST_Remote_Ctrl_Tagging(stRemoteCtrl.UserID,
												stRemoteCtrl.CmdID,
												stRemoteCtrl.EquipID,
												stRemoteCtrl.CtrlTypeCode,
												atoi(stRemoteCtrl.NewValue),
												stRemoteCtrl.Comments) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}
