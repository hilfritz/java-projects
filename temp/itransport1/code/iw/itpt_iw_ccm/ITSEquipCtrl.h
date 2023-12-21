// ITSEquipCtrl.h: interface for the ITSEquipCtrl class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EMASEQUIPCTRL_H__6F8378FD_632F_4512_9AB0_607B824ADCB3__INCLUDED_)
#define AFX_EMASEQUIPCTRL_H__6F8378FD_632F_4512_9AB0_607B824ADCB3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "CorbaIwClient.h"
#include "GlobeVar.h"

class CITSEquipCtrl
{
	public:
		CString GetExpresswayName(unsigned short rEWAY_CODE);

		struct ST_EMAS_REMOTE_CTRL
		{
			CString UserID;
			CString CmdID;
			CString EquipID;
			CString CtrlTypeCode;
			CString NewValue;
			CString Comments;
		};

		struct ST_EA_REMOTE_CTRL
		{
			CString UserID;
			CString CmdID;
			CString EquipID;
			CString CtrlTypeCode;
			CString NewValue;
		};

		struct ST_PGS_REMOTE_CTRL
		{
			CString UserID;
			CString CmdID;
			CString EquipID;
			CString CtrlTypeCode;
			CString NewValue;
		};

		//void GetEquipList(CString EqtID, LPVOID pList);
		BOOL Get_TaggedEqtList(LPVOID pDataList);
		BOOL Get_EqtListITS(CString EqtID, CString its_id, LPVOID pDataList);
		BOOL Get_EqtListEA(CString EqtID, LPVOID pDataList);
		BOOL Get_EqtListEMAS(CString EqtID, LPVOID pDataList);
		BOOL Get_EqtListPGS(CString EqtID, LPVOID pDataList);
		BOOL Get_EqtListItpt(CString EqtID, LPVOID pDataList);
		//BOOL Get_EqtList(CString EqtID, LPVOID pDataList);

		BOOL Get_EmasToggleDuration(CString EquipType, short &sDuration, bool suppressErrDlg);
		BOOL Set_EmasToggleDuration(CString UserId, CString EquipType, short sDuration);

		//BOOL Get_EqtTaggingStatus(CString EqtID, LPVOID pTagging_Status);
		BOOL EMAS_Remote_Ctrl(ST_EMAS_REMOTE_CTRL stRemoteCtrl);
		BOOL EMAS_Remote_Ctrl_Tagging(ST_EMAS_REMOTE_CTRL stRemoteCtrl);
		//   BOOL Get_EqtStatus(CString EqtID, LPVOID pStatus);

		BOOL SendRemoteControl_ST(ST_EMAS_REMOTE_CTRL remoteCtrl);
		BOOL ST_Remote_Ctrl_Tagging(ST_EMAS_REMOTE_CTRL stRemoteCtrl);

		BOOL SendRemoteControl_EA(ST_EA_REMOTE_CTRL remoteCtrl);
		BOOL EA_Remote_Ctrl_Tagging(CString userId, CString equipId, short mode);

		BOOL SendRemoteControl_PGS(ST_PGS_REMOTE_CTRL remoteCtrl);
		BOOL PGS_Remote_Ctrl_Tagging(CString userId, CString equipId, short mode);

		BOOL SendRemoteControl_EMAS(ST_EMAS_REMOTE_CTRL remoteCtrl);

		BOOL Get_VideoMonitorList(LPVOID pDataList);
		BOOL Get_JEYECameraList(LPVOID pDataList);
		BOOL Get_RBBIMessageList(LPVOID pDataList);
		BOOL Get_RBBIWMessageList(LPVOID pDataList);     //WangDa added for WVT version
		BOOL Get_RBBIWSGTMessageList(LPVOID pDataList);     //Zhenbiao added for SGT version

		BOOL Get_KPECameraList(LPVOID pDataList);
		BOOL Get_JEyeEquipmentList(const char* user_id,LPVOID pDataList);
		//BOOL Get_FCTEquipmentList(const char* user_id,LPVOID pDataList);

		void GetEquipStatus(CString EqtID, LPVOID pStatus);
		bool GetEquipStatus_EMAS(CString EqtID, LPVOID pStatus, bool showMsgbox);
		void AssignEmasVmsPageStatus(CGlobeVar::ST_EMASVMS_Page &page, itransport::EMAS_VMS_Page &_val);

		void GetEquipStatus_ST(CString EqtID, LPVOID pStatus);
		bool GetEquipStatus_EA(CString EqtID, LPVOID pStatus, bool showMsgbox);
		bool GetEquipStatusTagging_EA(CString EqtID, short& tagging);
		bool GetEquipStatus_PGS(CString EqtID, LPVOID pStatus);

		BOOL SendRemoteControl(ST_EMAS_REMOTE_CTRL remoteCtrl);
		void SendStrategyControl(ST_EMAS_REMOTE_CTRL remoteCtrl);
		void SendDefaultRemoteControl(ST_EMAS_REMOTE_CTRL remoteCtrl);
		CITSEquipCtrl();
		virtual ~CITSEquipCtrl();
		CCorbaIwClient *pCorbaClient;
	private:
		void ParseEaCmdMsg(::CORBA::Any& cmdvalue, CString NewValue);
		void ParsePgsCmdMsg(::CORBA::Any& cmdvalue, CString NewValue);
		void ParseEmasCmdMsg(itransport::EMAS_VMS_Msg& cmdvalue, CString NewValue);
		void ParseCmdDim(::CORBA::Any& cmdvalue, CString NewValue);
		void ParseEmasCmdDim(::CORBA::Any& cmdvalue, CString NewValue);
		void ExtractEmasVmsStatus(CString EqtID, CGlobeVar::ST_EMASVMS * tmpPtr, itransport::EMAS_VMS_Detail &_val);
		CIWApp* pApp;
		CMainFrame *pFrame;
		CIWErrorLog log;
		CGlobeVar::ST_EWayConfigStruct stEWayConfigStruct;
		void LoadEwayList();
		CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct>
			aTableEWAY_CODE_LAB;
};

#endif // !defined(AFX_EMASEQUIPCTRL_H__6F8378FD_632F_4512_9AB0_607B824ADCB3__INCLUDED_)
