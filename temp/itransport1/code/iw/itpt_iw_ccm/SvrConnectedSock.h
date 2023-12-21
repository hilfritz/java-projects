#if !defined(AFX_SVRCONNECTEDSOCK_H__E362814C_E64C_11D4_B430_0010A4F6CB56__INCLUDED_)
#define AFX_SVRCONNECTEDSOCK_H__E362814C_E64C_11D4_B430_0010A4F6CB56__INCLUDED_

#if _MSC_VER >= 1000
#pragma once
#endif // _MSC_VER >= 1000
// SvrConnectedSock.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CSvrConnectedSock command target

#include "MainFrm.h"
#include "IWErrorLog.h"	// Added by ClassView

///  Filter more Socket transaction base on the layer actived.
struct OpenViewLayer
{ 
	bool VmsLayer;
	bool PtzLayer;
	bool DetLayer;
	bool JunctionLayer;
	bool JeyeLayer;
	bool TAlertLayer;
	bool CCTCLayer;
	bool AIDCLayer;
	bool BARRIERLayer;
	bool TDSLayer;
};

struct TunnelViewLayer
{ 
	bool LusLayer;
	bool VmsLayer;
	bool CameraLayer;
	bool PumpsLayer;
	bool VentilationLayer;
	bool LightingLayer;
	bool EpowerLayer; 
	bool SIMLayer;
};

struct KPETunnelViewLayer
{ 
	bool LusLayer;
	bool TdsLayer;
	bool AidcLayer;
	bool CctcLayer;
	bool TledLayer;
	bool BarrierLayer; 
};

struct FCTViewLayer
{ 
	bool LUSLayer;
	bool VMSLayer;
	bool CAMLayer;
	bool SOSLayer;
	bool FIRELayer;
	bool VENTLayer;
	bool LIGHTLayer;
	bool SECULayer;
	bool COMLayer;
	bool POWERLayer;
	bool PLANTLayer;
	bool ITSCLayer;
	bool SIMLayer;
};

enum PMCSViewLayer
{
	PMCS_FIRE_VIEW = 0,
	PMCS_VENTILATIION_VIEW,
	PMCS_DRAINAGE_VIEW,
	PMCS_LIGHTING_VIEW,
	PMCS_AIRCON_VIEW,
	PMCS_POWER_VIEW
};

enum SystemViewLayer
{
	SYS_SYSTEM_VIEW = 0,
	SYS_EMAS_VIEW,
	SYS_JEYE_VIEW,
	SYS_FCT_VIEW
};

class CElsAllView;

class CSvrConnectedSock : public CSocket
{
	// Attributes
	public:

		// Operations
	public:
		CSvrConnectedSock();
		virtual ~CSvrConnectedSock();

		void SvrConnectedSockReceiveData();

		// ----------- GIS - CCM Communications -------------------------------- //
		// Functions for IR Creation and Manipulation
		void DecodeExpresswayCreateIR(CString sMsgBody, BOOL bExpressway);
		void DecodeExpresswayIrStartPoint(CString sMsgBody);
		void DecodeExpresswayIrEndPoint(CString sMsgBody);
		void DecodeExpresswayCongestionEndPoint(CString sMsgBody);
		void DecodeArterialRdCreateIR(CString sMsgBody);
		void DecodeArterialRdIrStartPoint(CString sMsgBody);
		void DecodeArterialRdIrEndPoint(CString sMsgBody);
		void DecodeArterialRdCongestionEndPoint(CString sMsgBody);
		void DecodeTunnelCreateIR(CString sMsgBody, BOOL bExpressway);
		void DecodeTunnelIrStartPoint(CString sMsgBody);
		void DecodeTunnelIrEndPoint(CString sMsgBody);
		void DecodeTunnelCongestionEndPoint(CString sMsgBody);

		void DecodeEACreateIR(CString sMsgBody);
		void DecodeEAIrStartPoint(CString sMsgBody);
		void DecodeEAIrEndPoint(CString sMsgBody);
		void DecodeEACongestionEndPoint(CString sMsgBody);
	
		void DecodeJunctionCreateIR(CString sMsgBody);
		void DecodeJunctionCongestionEndPoint(CString sMsgBody);

		// Functions for Equipment Control
		void DecodeEquipmentControl(CString sMsgBody);
		// Functions for PP Implementation and Configuration
		void DecodePredefinedPlanFire(CString strMsg);
		void DecodePredefinedPlanLUSSelection(CString strMsg);
		// Functions for LUS Selection
		void DecodePredefinedLUSSelection(CString sMsgBody);

		// ----------- CCM - GIS Communications -------------------------------- //
		// Generic Functions
		BOOL SendInitialize(GisProtocol::SendGisInitial	stSendGisInitial);
		BOOL SendLogout();
		BOOL SendGisExit();
		// Functions for Sending IR Commands
		BOOL SendIrPos(GisProtocol::SendGisIrPos stSendGisIrPos);
		BOOL SendIrRefresh(GisProtocol::SendGisIrRefresh stSendGisIrRefresh);
		BOOL SendIrSave(GisProtocol::SendGisIrSave stSendGisIrSave);
		BOOL SendIrCancel(GisProtocol::SendGisIrCancel stSendGisIrCancel);
		BOOL SendIrAck(GisProtocol::SendGisIrAck stSendGisIrAck);
		// Functions for Sending IR Commands
		BOOL SendRequestEqtPos(GisProtocol::SendGisEqtPos stSendGisEqtPos);
		BOOL SendRequestEqtRefresh(GisProtocol::SendGisEqtRefresh stSendGisEqtRefresh,CString sChannel);
		BOOL SendSystemRefresh(GisProtocol::SendGisSystemRefresh stSendGisSystemRefresh);
		// Functions for Technical Alarm
		BOOL SendTechnicalAlarmPos(CString its_id, GisProtocol::SendGisTAlarmPos stSendGisTAlarmPos);
		// Functions for Technical Alert
		BOOL SendTechnicalAlertPos(GisProtocol::SendGisTAlertPos stSendGisTAlertPos);
		BOOL RefreshTrafficAlertPos(GisProtocol::SendGisTAlertPos stSendGisTAlertPos);	//*YL*
		// Functions for LUS Selection
		BOOL SendRequestLUSRange();
		BOOL SendRequestLUSSelection();
		BOOL SendCancelLusSel();
		// Functions for Simulation
		BOOL SendRequestSimulation(CString sType, GisProtocol::SendGisSimulation stSendGisSimulation);
		BOOL SendSpeedLosRefresh();
		BOOL SendRefreshGIS();

		// ----------- General Functions for Filling-up of Data Structures ----- //
		CString GetTimeStamp();
		void FillElsDlg1StartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillElsDlg1EndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillElsDlg3CongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);

		// Overrides
	public:
		BOOL Ping_GIS();
		void SendUserProfileToGIS(CString sType, CString sValue);
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CSvrConnectedSock)
	public:
		virtual void OnReceive(int nErrorCode);
		//}}AFX_VIRTUAL

		// Generated message map functions
		//{{AFX_MSG(CSvrConnectedSock)
		// NOTE - the ClassWizard will add and remove member functions here.
		//}}AFX_MSG

		// Implementation
	protected:
		OpenViewLayer      m_GIS_CurrentOpenViewLayer;
		TunnelViewLayer    m_GIS_CurrentTunnelViewLayer;
		KPETunnelViewLayer m_GIS_CurrentKPETunnelViewLayer;
		FCTViewLayer       m_GIS_CurrentFCTViewLayer;
		int                m_GIS_CurrentPMCSViewLayer;
		int                m_GIS_CurrentSYSViewLayer;

	private:
		CIWErrorLog log;
		CIWApp *pApp;
		CMainFrame *pFrame; 
		CRITICAL_SECTION CriticalSection;
		int SafeSend(const char * sBuffer, int length);
		int nGIS_Current_View;
		int GetCurrentView() const;
		void SetCurrentView(int nView);
		void SocketError(CString sFuncName, int nError);
		bool VerifyRoadName(CString sOldRoadName, CString sNewRoadName);
		bool VerifyEaRoadName(CString sOldRoadName, float oldKmmark, int oldDirection,
			   	CString sNewRoadName, float newKmMark, int newDirection);
		bool SkipRoadNameCheck(byte irLoc);							//WangDa added
		void FillTunnelStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillExpresswayStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillArterialStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillEAStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);

		void FillTunnelCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillExpresswayCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillArterialCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillEACongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillJunctionCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillTunnelEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillExpresswayEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillArterialEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		void FillEAEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck);
		CString GetDirectionDesc(CString sDirection, CString sRoadName);

		void SetOpenViewLayerInit();

		void SetTunnelViewLayerInit();
		void SetKPETunnelViewLayerInit();

		void SetFCTViewLayerInit();

		void SetPMCSViewLayer(int nLayer);
		void SetSYSViewLayer(int nLayer);

		TunnelViewLayer GetTunnelViewLayer() const;
		KPETunnelViewLayer GetKPETunnelViewLayer() const;
		FCTViewLayer GetFCTViewLayer() const;

		int GetPMCSViewLayer() const;
		int GetSYSViewLayer() const;
		int DoSomething() const;
		int GetCongEndPtFocusStatus();
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Developer Studio will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SVRCONNECTEDSOCK_H__E362814C_E64C_11D4_B430_0010A4F6CB56__INCLUDED_)
