// SvrConnectedSock.cpp : implementation file
//

/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:14
	filename: 	C:\IW\SvrConnectedSock.cpp
	file path:	C:\IW
	file base:	SvrConnectedSock
	file ext:	cpp
	author:		Zhouliang
	modified:   Yinghe

 	Modified for EA: 11:29:31 AM 8/10/2010
	Copyright: Steria Asia Pte Ltd
    Author: Dinh Khac Thanh
	
	Modified for WVT: 2 Sep 2011
	Author: WangDa (Steria Asia Pte Ltd)
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "SvrConnectedSock.h"
#include "GlobeVar.h"
#include "MainFrm.h"
#include "IWErrorLog.h"
#include "EquipIdParser.h"
#include "Els3JunctionDlg.h"
#include "MiscHandling.h"
#include "ElsAllView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

enum GIS_CURRENT_VIEW
{
	OPEN_VIEW = 0,
	TUNNEL_VIEW,
	KPE_TUNNEL_VIEW,
	PMCS_VIEW,
	SYSTEM_VIEW,
	FCT_VIEW
};

enum { NO_CONG_END_FOCUS, NORMAL_CONG_END_FOCUS, JUNCTION_CONG_END_FOCUS };
/////////////////////////////////////////////////////////////////////////////
// CSvrConnectedSock

CSvrConnectedSock::CSvrConnectedSock()
{
	nGIS_Current_View = OPEN_VIEW; // default set to the OPEN VIEW

	m_GIS_CurrentOpenViewLayer.VmsLayer      = false;
	m_GIS_CurrentOpenViewLayer.PtzLayer      = false;
	m_GIS_CurrentOpenViewLayer.DetLayer      = false;
	m_GIS_CurrentOpenViewLayer.JunctionLayer = false;
	m_GIS_CurrentOpenViewLayer.JeyeLayer     = false;
	m_GIS_CurrentOpenViewLayer.TAlertLayer   = false;
	m_GIS_CurrentOpenViewLayer.CCTCLayer     = false;
	m_GIS_CurrentOpenViewLayer.AIDCLayer     = false;
	m_GIS_CurrentOpenViewLayer.BARRIERLayer  = false;
	m_GIS_CurrentOpenViewLayer.TDSLayer      = false;

	m_GIS_CurrentTunnelViewLayer.LusLayer         = false;
	m_GIS_CurrentTunnelViewLayer.VmsLayer         = false;
	m_GIS_CurrentTunnelViewLayer.CameraLayer      = false;
	m_GIS_CurrentTunnelViewLayer.PumpsLayer       = false;
	m_GIS_CurrentTunnelViewLayer.VentilationLayer = false;
	m_GIS_CurrentTunnelViewLayer.LightingLayer    = false;
	m_GIS_CurrentTunnelViewLayer.EpowerLayer      = false;
	m_GIS_CurrentTunnelViewLayer.SIMLayer         = false;

	m_GIS_CurrentKPETunnelViewLayer.LusLayer     = false;
	m_GIS_CurrentKPETunnelViewLayer.TdsLayer     = false;
	m_GIS_CurrentKPETunnelViewLayer.TledLayer    = false;
	m_GIS_CurrentKPETunnelViewLayer.AidcLayer    = false;
	m_GIS_CurrentKPETunnelViewLayer.CctcLayer    = false;
	m_GIS_CurrentKPETunnelViewLayer.BarrierLayer = false;

	m_GIS_CurrentFCTViewLayer.LUSLayer   = false;
	m_GIS_CurrentFCTViewLayer.VMSLayer   = false;
	m_GIS_CurrentFCTViewLayer.CAMLayer   = false;
	m_GIS_CurrentFCTViewLayer.SOSLayer   = false;
	m_GIS_CurrentFCTViewLayer.FIRELayer  = false;
	m_GIS_CurrentFCTViewLayer.VENTLayer  = false;
	m_GIS_CurrentFCTViewLayer.LIGHTLayer = false;
	m_GIS_CurrentFCTViewLayer.SECULayer  = false;
	m_GIS_CurrentFCTViewLayer.COMLayer   = false;
	m_GIS_CurrentFCTViewLayer.POWERLayer = false;
	m_GIS_CurrentFCTViewLayer.PLANTLayer = false;
	m_GIS_CurrentFCTViewLayer.ITSCLayer  = false;
	m_GIS_CurrentFCTViewLayer.SIMLayer   = false;

	m_GIS_CurrentSYSViewLayer  = -1;
	m_GIS_CurrentPMCSViewLayer = -1;

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	InitializeCriticalSection(&CriticalSection);
}

CSvrConnectedSock::~CSvrConnectedSock()
{
  DeleteCriticalSection(&CriticalSection);
}

// Do not edit the following lines, which are needed by ClassWizard.
#if 0
BEGIN_MESSAGE_MAP(CSvrConnectedSock, CSocket)
	//{{AFX_MSG_MAP(CSvrConnectedSock)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()
#endif	// 0

/////////////////////////////////////////////////////////////////////////////
// CSvrConnectedSock member functions

void CSvrConnectedSock::OnReceive(int nErrorCode)
{
	SvrConnectedSockReceiveData();

	CSocket::OnReceive(nErrorCode);
}

void CSvrConnectedSock::SvrConnectedSockReceiveData()
{
	int		nPos, iLength, iReturn;
	char	sBuffer[GIS_RECEIVE_BUF];
	char	sTemp[GIS_RECEIVE_BUF];
	BOOL	bExpressway(FALSE);
    CString     sValue;
	bool bValue;

	CString strMsg;
	strMsg.Format("");
	GisProtocol::RecGisHead stRecGisHead;

	memset(sBuffer, '\0', GIS_RECEIVE_BUF);
	iReturn = Receive(sBuffer, GIS_RECEIVE_BUF, 0);
	log.InsertLog(_T("Socket"), _T("Receive"), sBuffer);

   switch (iReturn)
   {
   case 0:
	   log.InsertLog(_T("Socket"), _T("Receive 0 chars"), _T("Error occurred"));
	   Close();
	  return;
      break;
   case SOCKET_ERROR:
      if (GetLastError() != WSAEWOULDBLOCK)
      {
         log.InsertLog(_T("Socket"), _T("Receive"), _T("Error occurred"));
         Close();
		 return;
      }
      break;
   }

	if(iReturn > REC_HEAD_SIZE) {
		// Decoder Message Length
		memset(sTemp, '\0', GIS_RECEIVE_BUF);
		strncpy(sTemp, sBuffer+17, 4);
		iLength = atoi(sTemp);

		// Decode Message Header
		if((sBuffer[0]==2) && (iReturn==iLength))	{
			memset(sTemp, '\0', GIS_RECEIVE_BUF);
			strncpy(sTemp, sBuffer+1, iLength-2);
			sTemp[iLength-2] = '\0';
			// -------- Header Extraction ---------------------------------- //
			memset(sTemp, '\0', GIS_RECEIVE_BUF);
			strncpy(sTemp, sBuffer+1, REC_HEAD_SIZE);
			strMsg = sTemp;
			// Extract Message Type
			nPos = strMsg.Find(':', 0);
			stRecGisHead.sMsgType = strMsg.Mid(0, nPos);
			// Extract Time Stamp
			strMsg = strMsg.Mid(nPos + 1);
			nPos = strMsg.Find(':', 0);
			stRecGisHead.sTimeStamp = strMsg.Mid(0, nPos);
			// Extract Message Length
			strMsg = strMsg.Mid(nPos + 1);
			nPos = strMsg.Find(':', 0);
			stRecGisHead.sLen = strMsg.Mid(0, nPos);
			// Extract Sub-Type
			strMsg = strMsg.Mid(nPos + 1);
			stRecGisHead.sSubType = strMsg;

			// -------- Body Message Category Extraction ------------------------------------ //
			memset(sTemp,'\0',GIS_RECEIVE_BUF);
			strncpy(sTemp, sBuffer+REC_HEAD_SIZE+1, iLength-REC_HEAD_SIZE-2);
			strMsg = sTemp+1; // bypass first '|'
			//AfxMessageBox(strMsg);

			// ------------------------------------------------------------- //
			// Functions for IR
			// ------------------------------------------------------------- //
			if(stRecGisHead.sMsgType.Compare("IR") == 0) {
				// Expressway IR creation
				if(stRecGisHead.sSubType.Compare("ECR") == 0) {
					//////////////ver 6.31 to block unauthorized user create IR///////////
					CFunctionControl m_FunctionControl;
					if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE)
					{
						IWErrorMsgDlg Dlg;
						Dlg.m_sMsg = "You do not have the authority of managing IR !";
						Dlg.nType = 1;
						Dlg.DoModal();
						return;
					}
					/////////////////////////////////

					bExpressway = TRUE;
					DecodeExpresswayCreateIR(strMsg, bExpressway);
					return;
				}
				// Expressway IR Start Point
				if(stRecGisHead.sSubType.Compare("ESP") == 0) {
					DecodeExpresswayIrStartPoint(strMsg);
					return;
				}
				// Expressway IR End Point
				if(stRecGisHead.sSubType.Compare("EEP") == 0) {
					DecodeExpresswayIrEndPoint(strMsg);
					return;
				}
				// Expressway Congestion End Point
				if(stRecGisHead.sSubType.Compare("ECE") == 0) {
					DecodeExpresswayCongestionEndPoint(strMsg);
					return;
				}
				// --------------------------------------------------------- //
				// Arterial Road IR Creation
				if(stRecGisHead.sSubType.Compare("ACR") == 0) {
					//////////////ver 6.31 to block unauthorized user create IR///////////
					CFunctionControl m_FunctionControl;
					if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE)
					{
						IWErrorMsgDlg Dlg;
						Dlg.m_sMsg = "You do not have the authority of managing IR !";
						Dlg.nType = 1;
						Dlg.DoModal();
						return;
					}
					/////////////////////////////////

					DecodeArterialRdCreateIR(strMsg);
					return;
				}
				// Arterial Road IR Start Point
				if(stRecGisHead.sSubType.Compare("ASP") == 0) {
					DecodeArterialRdIrStartPoint(strMsg);
					return;
				}
				// Arterial Road IR End Point
				if(stRecGisHead.sSubType.Compare("AEP") == 0) {
					DecodeArterialRdIrEndPoint(strMsg);
					return;
				}
				// Arterial Road Congestion End Point
				if(stRecGisHead.sSubType.Compare("ACE") == 0) {
					DecodeArterialRdCongestionEndPoint(strMsg);
					return;
				}
				// --------------------------------------------------------- //
				// Tunnel IR creation
				if(stRecGisHead.sSubType.Compare("TCR") == 0) {
					//////////////ver 6.31 to block unauthorized user create IR///////////
					CFunctionControl m_FunctionControl;
					if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE)
					{
						IWErrorMsgDlg Dlg;
						Dlg.m_sMsg = "You do not have the authority of managing IR !";
						Dlg.nType = 1;
						Dlg.DoModal();
						return;
					}
					/////////////////////////////////

					bExpressway = FALSE;
					DecodeTunnelCreateIR(strMsg, bExpressway);
					return;
				}
				// Tunnel IR Start Point
				if(stRecGisHead.sSubType.Compare("TSP") == 0) {
					DecodeTunnelIrStartPoint(strMsg);
					return;
				}
				// Tunnel IR End Point
				if(stRecGisHead.sSubType.Compare("TEP") == 0) {
					DecodeTunnelIrEndPoint(strMsg);
					return;
				}
				// Tunnel Congestion End Point
				if(stRecGisHead.sSubType.Compare("TCE") == 0) {
					DecodeTunnelCongestionEndPoint(strMsg);
					return;
				}

				// EA IR creation
				if(stRecGisHead.sSubType.Compare("CCR") == 0) {
					CFunctionControl m_FunctionControl;
					if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE)
					{
						IWErrorMsgDlg Dlg;
						Dlg.m_sMsg = "You do not have the authority of managing IR !";
						Dlg.nType = 1;
						Dlg.DoModal();
						return;
					}
					DecodeEACreateIR(strMsg);
					return;
				}
				// EA IR start point
				if(stRecGisHead.sSubType.Compare("CSP") == 0) {
					DecodeEAIrStartPoint(strMsg);
					return;
				}
				// EA IR end point
				if(stRecGisHead.sSubType.Compare("CEP") == 0) {
					DecodeEAIrEndPoint(strMsg);
					return;
				}
				// EA Normal/Junction IR Congestion end point
				if(stRecGisHead.sSubType.Compare("CCE") == 0) {
					if (GetCongEndPtFocusStatus() == NORMAL_CONG_END_FOCUS)
						DecodeEACongestionEndPoint(strMsg);
					else if (GetCongEndPtFocusStatus() == JUNCTION_CONG_END_FOCUS)
						DecodeJunctionCongestionEndPoint(strMsg);
					else
						AfxMessageBox("EA Congestion end point edit box is not focused. Focus code = " + StringUtil::toString(GetCongEndPtFocusStatus()));
					return;
				}

				//EA Junction IR creation
				if(stRecGisHead.sSubType.Compare("JCR") == 0) {
					CFunctionControl m_FunctionControl;
					if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE)
					{
						IWErrorMsgDlg Dlg;
						Dlg.m_sMsg = "You do not have the authority of managing IR !";
						Dlg.nType = 1;
						Dlg.DoModal();
						return;
					}
					DecodeJunctionCreateIR(strMsg);
					return;
				}

				if(stRecGisHead.sSubType.Compare("JCP") == 0) {
					DecodeJunctionCongestionEndPoint(strMsg);
					return;
				}
				// --------------------------------------------------------- //
			}
			// ------------------------------------------------------------- //
			// Functions for Equipment Control
			// ------------------------------------------------------------- //
			if(stRecGisHead.sMsgType.Compare("EQ") == 0) {
				if(stRecGisHead.sSubType.Compare("CTL") == 0) {
					DecodeEquipmentControl(strMsg);
					return;
				}
			}
			// ------------------------------------------------------------- //
			// Functions for Predefined FirePlan
			// ------------------------------------------------------------- //
			if(stRecGisHead.sMsgType.Compare("PP") == 0) {
				if(stRecGisHead.sSubType.Compare("FIR") == 0) {
					DecodePredefinedPlanFire(strMsg);
					return;
				}

				if(stRecGisHead.sSubType.Compare("LUS") == 0) {
					DecodePredefinedLUSSelection(strMsg);
					return;
				}
			}

			// ------------------------------------------------------------- //
			// Functions for Get GIS Current View
			// ------------------------------------------------------------- //
			if(stRecGisHead.sMsgType.CompareNoCase("CV") == 0)
			{
				log.InsertLog(_T("Recv From GIS"), _T("SvrConnectedSockReceiveData"), sBuffer);
				if(stRecGisHead.sSubType.Compare("OPE") == 0)
				{
					if (strMsg.Find("OPEN") > 0)
					{
						SetCurrentView(OPEN_VIEW);
					    SetOpenViewLayerInit();
						SetTunnelViewLayerInit();
						SetKPETunnelViewLayerInit();
						SetFCTViewLayerInit();
						return;
					}
			       	else
                    {
                    nPos = strMsg.Find('|', 0);

					if(nPos != -1){
						sValue = strMsg.Mid(nPos + 1);
                        strMsg = strMsg.Left(nPos);
					}

                    if (sValue == "0") bValue=false;
                    if (sValue == "1") bValue=true;

                    if (strMsg.CompareNoCase("VMS")== 0)
						m_GIS_CurrentOpenViewLayer.VmsLayer=bValue;
					if (strMsg.CompareNoCase("PTZ") == 0 )
                        m_GIS_CurrentOpenViewLayer.PtzLayer=bValue;
                    if (strMsg.CompareNoCase("DET") == 0 )
						m_GIS_CurrentOpenViewLayer.DetLayer=bValue;
					if (strMsg.CompareNoCase("JUNCTION") == 0 )
						m_GIS_CurrentOpenViewLayer.JunctionLayer=bValue;
					if (strMsg.CompareNoCase("JEYE") == 0 )
						m_GIS_CurrentOpenViewLayer.JeyeLayer=bValue;
					if (strMsg.CompareNoCase("TALERT") ==0 )
						m_GIS_CurrentOpenViewLayer.TAlertLayer=bValue;
					if (strMsg.CompareNoCase("CCTC") ==0 )
						m_GIS_CurrentOpenViewLayer.CCTCLayer=bValue;
                    if (strMsg.CompareNoCase("AIDC") ==0 )
						m_GIS_CurrentOpenViewLayer.AIDCLayer=bValue;
					if (strMsg.CompareNoCase("BARRIER") ==0 )
						m_GIS_CurrentOpenViewLayer.BARRIERLayer=bValue;
                    if (strMsg.CompareNoCase("TDS") ==0 )
						m_GIS_CurrentOpenViewLayer.TDSLayer=bValue;

                    return;
                    }
				}

               	if(stRecGisHead.sSubType.Compare("TUN") == 0)
				{
					if (strMsg.Find("TUN") > 0)
					{
						SetCurrentView(TUNNEL_VIEW);
						SetOpenViewLayerInit();
						SetTunnelViewLayerInit();
						SetKPETunnelViewLayerInit();
						SetFCTViewLayerInit();
						return;
					}
					else
                    {
                    nPos = strMsg.Find('|', 0);

					if(nPos != -1){
						sValue = strMsg.Mid(nPos + 1);
                        strMsg = strMsg.Left(nPos);
					}

                    if (sValue == "0") bValue=false;
                    if (sValue == "1") bValue=true;

                    if (strMsg.CompareNoCase("LUS")== 0)
						m_GIS_CurrentTunnelViewLayer.LusLayer=bValue;
					if (strMsg.CompareNoCase("VMS") == 0 )
                        m_GIS_CurrentTunnelViewLayer.VmsLayer=bValue;
                    if (strMsg.CompareNoCase("CAM") == 0 )
						m_GIS_CurrentTunnelViewLayer.CameraLayer=bValue;
					if (strMsg.CompareNoCase("PUMP") == 0 )
						m_GIS_CurrentTunnelViewLayer.PumpsLayer=bValue;
					if (strMsg.CompareNoCase("VENT") == 0 )
						m_GIS_CurrentTunnelViewLayer.VentilationLayer=bValue;
					if (strMsg.CompareNoCase("LIGHT") ==0 )
						m_GIS_CurrentTunnelViewLayer.LightingLayer=bValue;
					if (strMsg.CompareNoCase("POWER") == 0)
						m_GIS_CurrentTunnelViewLayer.EpowerLayer=bValue;
					if (strMsg.CompareNoCase("SIM") == 0)
						m_GIS_CurrentTunnelViewLayer.SIMLayer=bValue;
                    return;
                    }
				}

				// KPE TUNNEL VIEW
				if(stRecGisHead.sSubType.Compare("KPE") == 0) {
					    SetCurrentView(KPE_TUNNEL_VIEW);
						SetOpenViewLayerInit();
						SetTunnelViewLayerInit();
						SetFCTViewLayerInit();

					if (strMsg.Find("TUN") >0)
					{
						SetKPETunnelViewLayerInit();

						return;
					}
					else
                    {
                    nPos = strMsg.Find('|', 0);

					if(nPos != -1){
						sValue = strMsg.Mid(nPos + 1);
                        strMsg = strMsg.Left(nPos);
					}

                    if (sValue == "0") bValue=false;
                    if (sValue == "1") bValue=true;

                    if (strMsg.CompareNoCase("LUS")== 0)
						m_GIS_CurrentKPETunnelViewLayer.LusLayer=bValue;
					if (strMsg.CompareNoCase("TDS") == 0 )
                        m_GIS_CurrentKPETunnelViewLayer.TdsLayer=bValue;
                    if (strMsg.CompareNoCase("AIDC") == 0 )
						m_GIS_CurrentKPETunnelViewLayer.AidcLayer=bValue;
					if (strMsg.CompareNoCase("CCTC") == 0 )
						m_GIS_CurrentKPETunnelViewLayer.CctcLayer=bValue;
					if (strMsg.CompareNoCase("TLED") == 0 )
						m_GIS_CurrentKPETunnelViewLayer.TledLayer=bValue;
					if (strMsg.CompareNoCase("BARRIER") ==0 )
						m_GIS_CurrentKPETunnelViewLayer.BarrierLayer=bValue;
                    return;
                    }
				}

				if(stRecGisHead.sSubType.Compare("PMS") == 0)
				{
					SetCurrentView(PMCS_VIEW);

					if (strMsg.CompareNoCase("FIRE") == 0)
                          SetPMCSViewLayer(PMCS_FIRE_VIEW);

                    if (strMsg.CompareNoCase("VENT") == 0)
                          SetPMCSViewLayer(PMCS_VENTILATIION_VIEW);

                    if (strMsg.CompareNoCase("DRAIN") == 0)
                          SetPMCSViewLayer(PMCS_DRAINAGE_VIEW);

                    if (strMsg.CompareNoCase("LIGHT") == 0 )
		                  SetPMCSViewLayer(PMCS_LIGHTING_VIEW);

					if (strMsg.CompareNoCase("AIRCON") == 0)
                          SetPMCSViewLayer(PMCS_AIRCON_VIEW);

                    if (strMsg.CompareNoCase("POWER") == 0)
					      SetPMCSViewLayer(PMCS_POWER_VIEW);

                    SetOpenViewLayerInit();
					SetTunnelViewLayerInit();
					SetKPETunnelViewLayerInit();
					SetFCTViewLayerInit();
					return;
				}

				if (stRecGisHead.sSubType.Compare("FCT") == 0)
				{
					SetCurrentView(FCT_VIEW);
					SetOpenViewLayerInit();
					SetTunnelViewLayerInit();
					SetKPETunnelViewLayerInit();

					if (strMsg.Find("TUN") > 0)
					{
						SetFCTViewLayerInit();
						return;
					}
					else
					{
						nPos = strMsg.Find('|', 0);

						if(nPos != -1){
							sValue = strMsg.Mid(nPos + 1);
							strMsg = strMsg.Left(nPos);
						}

						if (sValue == "0") bValue=false;
						if (sValue == "1") bValue=true;

						if (strMsg.CompareNoCase("LUS")== 0)
							m_GIS_CurrentFCTViewLayer.LUSLayer=bValue;
						if (strMsg.CompareNoCase("VMS")== 0)
							m_GIS_CurrentFCTViewLayer.VMSLayer=bValue;
						if (strMsg.CompareNoCase("CAM")== 0)
							m_GIS_CurrentFCTViewLayer.CAMLayer=bValue;
						if (strMsg.CompareNoCase("SOS")== 0)
							m_GIS_CurrentFCTViewLayer.SOSLayer=bValue;
						if (strMsg.CompareNoCase("FIRE")== 0)
							m_GIS_CurrentFCTViewLayer.FIRELayer=bValue;
						if (strMsg.CompareNoCase("VENT")== 0)
							m_GIS_CurrentFCTViewLayer.VENTLayer=bValue;
						if (strMsg.CompareNoCase("LIGHT")== 0)
							m_GIS_CurrentFCTViewLayer.LIGHTLayer=bValue;
						if (strMsg.CompareNoCase("SECU")== 0)
							m_GIS_CurrentFCTViewLayer.SECULayer=bValue;
						if (strMsg.CompareNoCase("COM")== 0)
							m_GIS_CurrentFCTViewLayer.COMLayer=bValue;
						if (strMsg.CompareNoCase("POWER")== 0)
							m_GIS_CurrentFCTViewLayer.POWERLayer=bValue;
						if (strMsg.CompareNoCase("PLANT")== 0)
							m_GIS_CurrentFCTViewLayer.PLANTLayer=bValue;
						if (strMsg.CompareNoCase("ITSC")== 0)
							m_GIS_CurrentFCTViewLayer.ITSCLayer=bValue;
						if (strMsg.CompareNoCase("SIM")== 0)
							m_GIS_CurrentFCTViewLayer.SIMLayer=bValue;
						return;
					}
				}

				if(stRecGisHead.sSubType.Compare("SYS") == 0)
				{
					SetCurrentView(SYSTEM_VIEW);

					if (strMsg.CompareNoCase("SYSTEM") == 0)
                        SetSYSViewLayer(SYS_SYSTEM_VIEW);

                    if (strMsg.CompareNoCase("EMAS") == 0)
                        SetSYSViewLayer(SYS_EMAS_VIEW);

					if (strMsg.CompareNoCase("JEYE") == 0)
                        SetSYSViewLayer(SYS_JEYE_VIEW);

					if (strMsg.CompareNoCase("FCT") == 0)
                        SetSYSViewLayer(SYS_FCT_VIEW);

					SetOpenViewLayerInit();
					SetTunnelViewLayerInit();
					SetKPETunnelViewLayerInit();
					return;
				}
			}
		}
	}
}

// ------------------------------------------------------------------------- //
//				   Functions for IR - Expressway
// ------------------------------------------------------------------------- //
void CSvrConnectedSock::DecodeExpresswayCreateIR(CString sMsgBody, BOOL bExpressway)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody   stRecGisBody;
	GisProtocol::RecGisIrEcr  stRecGisIrEcr;
	GisProtocol::SendGisIrAck stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_ECR_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrEcr.iTotalItems  = REC_IR_ECR_ITEMS;
	stRecGisIrEcr.bReceived    = TRUE;
	stRecGisIrEcr.bExpressway  = bExpressway;
	stRecGisIrEcr.sType        = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sLinkID      = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sRoadName    = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sDirection   = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sLocType     = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sLocDetail   = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sDistUpNode  = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sZoneID      = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sTotalLanes  = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sStartX      = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sStartY      = stRecGisBody.sItem[i++];
	stRecGisIrEcr.sStartKM     = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrEcr = stRecGisIrEcr;

	// Modified by Yinghe 2003/10/18
	pFrame->m_Globe.stGisIrEsp.iTotalItems = stRecGisIrEcr.iTotalItems;
	pFrame->m_Globe.stGisIrEsp.bReceived   = stRecGisIrEcr.bReceived;
	pFrame->m_Globe.stGisIrEsp.sLinkID     = stRecGisIrEcr.sLinkID;
	pFrame->m_Globe.stGisIrEsp.sRoadName   = stRecGisIrEcr.sRoadName;
	pFrame->m_Globe.stGisIrEsp.sDirection  = stRecGisIrEcr.sDirection;
	pFrame->m_Globe.stGisIrEsp.sLocType    = stRecGisIrEcr.sLocType;
	pFrame->m_Globe.stGisIrEsp.sLocDetail  = stRecGisIrEcr.sLocDetail;
	pFrame->m_Globe.stGisIrEsp.sDistUpNode = stRecGisIrEcr.sDistUpNode;
	pFrame->m_Globe.stGisIrEsp.sZoneID     = stRecGisIrEcr.sZoneID;
	pFrame->m_Globe.stGisIrEsp.sTotalLanes = stRecGisIrEcr.sTotalLanes;
	pFrame->m_Globe.stGisIrEsp.sStartX     = stRecGisIrEcr.sStartX;
	pFrame->m_Globe.stGisIrEsp.sStartY     = stRecGisIrEcr.sStartY;
	pFrame->m_Globe.stGisIrEsp.sStartKM    = stRecGisIrEcr.sStartKM;

	// Fill in the End Point, in case one point accident
	pFrame->m_Globe.stGisIrEep.sLinkID = stRecGisIrEcr.sLinkID;
	pFrame->m_Globe.stGisIrEep.sEndKM = stRecGisIrEcr.sStartKM;
	pFrame->m_Globe.stGisIrEep.sEndX = stRecGisIrEcr.sStartX;
	pFrame->m_Globe.stGisIrEep.sEndY = stRecGisIrEcr.sStartY;
	pFrame->m_Globe.stGisIrEep.sRoadName = stRecGisIrEcr.sRoadName;

	// Fill in the Congestion Point, in case one point accidentRecGisIrEce
	pFrame->m_Globe.stGisIrEce.sLinkID = stRecGisIrEcr.sLinkID;
	pFrame->m_Globe.stGisIrEce.sConEndKM = stRecGisIrEcr.sStartKM;
	pFrame->m_Globe.stGisIrEce.sConEndX = stRecGisIrEcr.sStartX;
	pFrame->m_Globe.stGisIrEce.sConEndY = stRecGisIrEcr.sStartY;

	// Launch ELS View according to Incident Type (modified by Yinghe 02/09/2003)
	int nIRType = atoi(stRecGisIrEcr.sType);
	pFrame->LaunchElsCreateAccident(nIRType);

	// Reply to GIS with an ACK
	stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
	stSendGisIrAck.sIrType		= "CRE";
	stSendGisIrAck.sNewX		= stRecGisIrEcr.sStartX;
	stSendGisIrAck.sNewY		= stRecGisIrEcr.sStartY;
	stSendGisIrAck.sPreX		= "0";
	stSendGisIrAck.sPreY		= "0";
	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeExpresswayIrStartPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrEsp	stRecGisIrEsp;
	GisProtocol::SendGisIrAck	stSendGisIrAck;
	GisProtocol::SendGisIrAck   stSendGisIrEPAck;

	strMsg.Format(sMsgBody);
	for(i=0; i < REC_IR_ESP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrEsp.iTotalItems	= REC_IR_ESP_ITEMS;
	stRecGisIrEsp.bReceived		= TRUE;
	stRecGisIrEsp.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sStartX		= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sStartY		= stRecGisBody.sItem[i++];
	stRecGisIrEsp.sStartKM		= stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrEsp = stRecGisIrEsp;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView *elsAllView = ((CElsAllView *)currentView);
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "STP";
				stSendGisIrAck.sNewX		= stRecGisIrEsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrEsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "ENP";
				stSendGisIrEPAck.sNewX		= stRecGisIrEsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrEsp.sStartY;
				stSendGisIrEPAck.sPreX		= elsAllView->m_ElsExpressBaseDlg.stIrRec.sEndPointX;
				stSendGisIrEPAck.sPreY		= elsAllView->m_ElsExpressBaseDlg.stIrRec.sEndPointY;

				FillElsDlg1StartPoint(elsAllView, "ESP", &stSendGisIrAck);
			}
			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrEsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrEsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "NUL";
				stSendGisIrEPAck.sNewX		= stRecGisIrEsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrEsp.sStartY;
				stSendGisIrEPAck.sPreX		= "-1";
				stSendGisIrEPAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	// Send Start Point Ack
	SendIrAck(stSendGisIrAck);

	// Send End Point Ack
	Sleep(1000);
	if (stSendGisIrAck.sPreX != "-1" || stSendGisIrAck.sPreY != "-1")
	{
		SendIrAck(stSendGisIrEPAck);
	}
}

void CSvrConnectedSock::DecodeExpresswayIrEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrEep	stRecGisIrEep;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_EEP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrEep.iTotalItems	= REC_IR_EEP_ITEMS;
	stRecGisIrEep.bReceived		= TRUE;
	stRecGisIrEep.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrEep.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrEep.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrEep.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrEep.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrEep.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrEep.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrEep.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrEep.sEndX			= stRecGisBody.sItem[i++];
	stRecGisIrEep.sEndY			= stRecGisBody.sItem[i++];
	stRecGisIrEep.sEndKM		= stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrEep = stRecGisIrEep;

	CMDIChildWnd *mdiChildWnd=pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS( CElsAllView )))	{
				CElsAllView *elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "ENP";
				stSendGisIrAck.sNewX		= stRecGisIrEep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrEep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg1EndPoint(elsAllView, "EEP", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrEep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrEep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeExpresswayCongestionEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;
	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrEce	stRecGisIrEce;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_ECE_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrEce.iTotalItems	= REC_IR_ECE_ITEMS;
	stRecGisIrEce.bReceived		= TRUE;
	stRecGisIrEce.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrEce.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrEce.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrEce.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrEce.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrEce.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrEce.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrEce.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrEce.sConEndX		= stRecGisBody.sItem[i++];
	stRecGisIrEce.sConEndY		= stRecGisBody.sItem[i++];
	stRecGisIrEce.sConEndKM		= stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrEce = stRecGisIrEce;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView * elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "COP";
				stSendGisIrAck.sNewX		= stRecGisIrEce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrEce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg3CongestionEndPoint(elsAllView, "ECE", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrEce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrEce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

// ------------------------------------------------------------------------- //
//				   Functions for IR - Arterial Road
// ------------------------------------------------------------------------- //
void CSvrConnectedSock::DecodeArterialRdCreateIR(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrAcr	stRecGisIrAcr;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_ACR_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i]=strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrAcr.iTotalItems	= REC_IR_ACR_ITEMS;
	stRecGisIrAcr.bReceived		= TRUE;
	stRecGisIrAcr.sType			= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sUpNodeID		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sUpNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sUpNodeSiteID	= stRecGisBody.sItem[i++];

	stRecGisIrAcr.sDownNodeID	= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sDownNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sDownNodeSiteID	= stRecGisBody.sItem[i++];

	stRecGisIrAcr.sDistanceToUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sDistanceToUpLink	= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sStartX		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sStartY		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sZoneID       = stRecGisBody.sItem[i++];

    stRecGisIrAcr.sTotalLanes		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sTunnelX		= stRecGisBody.sItem[i++];
	stRecGisIrAcr.sTunnelY       = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrAcr = stRecGisIrAcr;

		// Modified by Yinghe 2003/10/18
	pFrame->m_Globe.stGisIrAsp.iTotalItems = stRecGisIrAcr.iTotalItems;
	pFrame->m_Globe.stGisIrAsp.bReceived = stRecGisIrAcr.bReceived;
	pFrame->m_Globe.stGisIrAsp.sLinkID = stRecGisIrAcr.sLinkID;
	pFrame->m_Globe.stGisIrAsp.sRoadName = stRecGisIrAcr.sRoadName;
	pFrame->m_Globe.stGisIrAsp.sStartX = stRecGisIrAcr.sStartX;
	pFrame->m_Globe.stGisIrAsp.sStartY = stRecGisIrAcr.sStartY;
	pFrame->m_Globe.stGisIrAsp.sUpNodeID = stRecGisIrAcr.sUpNodeID;
	pFrame->m_Globe.stGisIrAsp.sUpNodeDesc = stRecGisIrAcr.sUpNodeDesc;
	pFrame->m_Globe.stGisIrAsp.sUpNodeSiteID = stRecGisIrAcr.sUpNodeSiteID;

	pFrame->m_Globe.stGisIrAsp.sDownNodeID   = stRecGisIrAcr.sDownNodeID;
	pFrame->m_Globe.stGisIrAsp.sDownNodeDesc = stRecGisIrAcr.sDownNodeDesc;
	pFrame->m_Globe.stGisIrAsp.sDownNodeSiteID = stRecGisIrAcr.sDownNodeSiteID;

	pFrame->m_Globe.stGisIrAsp.sDistanceToUpNode = stRecGisIrAcr.sDistanceToUpNode;
	pFrame->m_Globe.stGisIrAsp.sDistanceToUpLink = stRecGisIrAcr.sDistanceToUpLink;
	pFrame->m_Globe.stGisIrAsp.sLCC = stRecGisIrAcr.sLocType;

	pFrame->m_Globe.stGisIrAsp.sZoneID = stRecGisIrAcr.sZoneID;

    pFrame->m_Globe.stGisIrAsp.sTotalLanes		= stRecGisIrAcr.sTotalLanes ;

	// Fill in the End Point, in case one point accident
	pFrame->m_Globe.stGisIrAep.sLinkID = stRecGisIrAcr.sLinkID;
	pFrame->m_Globe.stGisIrAep.sUpNodeID = stRecGisIrAcr.sUpNodeID;
	pFrame->m_Globe.stGisIrAep.sUpNodeSiteID = stRecGisIrAcr.sUpNodeSiteID;
	pFrame->m_Globe.stGisIrAep.sUpNodeDesc = stRecGisIrAcr.sUpNodeDesc;
	pFrame->m_Globe.stGisIrAep.sDownNodeID = stRecGisIrAcr.sDownNodeID;
	pFrame->m_Globe.stGisIrAep.sDownNodeSiteID = stRecGisIrAcr.sDownNodeSiteID;
	pFrame->m_Globe.stGisIrAep.sEndX = stRecGisIrAcr.sStartX;
	pFrame->m_Globe.stGisIrAep.sEndY = stRecGisIrAcr.sStartY;
	pFrame->m_Globe.stGisIrAep.sRoadName = stRecGisIrAcr.sRoadName;

	// Fill in the Congestion point, in case one point accident
	pFrame->m_Globe.stGisIrAce.sLinkID = stRecGisIrAcr.sLinkID;
	pFrame->m_Globe.stGisIrAce.sUpNodeID = stRecGisIrAcr.sUpNodeID;
	pFrame->m_Globe.stGisIrAce.sUpNodeSiteID = stRecGisIrAcr.sUpNodeSiteID;
	pFrame->m_Globe.stGisIrAce.sDownNodeID = stRecGisIrAcr.sDownNodeID;
	pFrame->m_Globe.stGisIrAce.sDownNodeSiteID = stRecGisIrAcr.sDownNodeSiteID;

	// Launch ELS View according to Incident Type
	int nIRType = atoi(stRecGisIrAcr.sType);
	nIRType = nIRType + ELS_Art_Accident;
	pFrame->LaunchElsCreateAccident(nIRType);

	// Reply to GIS with an ACK
	stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
	stSendGisIrAck.sIrType		= "CRE";
	stSendGisIrAck.sNewX		= stRecGisIrAcr.sStartX;
	stSendGisIrAck.sNewY		= stRecGisIrAcr.sStartY;
	stSendGisIrAck.sPreX		= "0";
	stSendGisIrAck.sPreY		= "0";

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeArterialRdIrStartPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrAsp	stRecGisIrAsp;
	GisProtocol::SendGisIrAck	stSendGisIrAck;
	GisProtocol::SendGisIrAck	stSendGisIrEPAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_ASP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrAsp.iTotalItems	= REC_IR_ASP_ITEMS;
	stRecGisIrAsp.bReceived		= TRUE;
	stRecGisIrAsp.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sUpNodeID		= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sUpNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sUpNodeSiteID	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sDownNodeID	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sDownNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sDownNodeSiteID	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sDistanceToUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sDistanceToUpLink	= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sLCC              = stRecGisBody.sItem[i++];
	stRecGisIrAsp.sStartX		= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sStartY		= stRecGisBody.sItem[i++];
	stRecGisIrAsp.sZoneID       = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrAsp = stRecGisIrAsp;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView)))
			{
				CElsAllView *elsAllView = ((CElsAllView *)currentView);

								// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "STP";
				stSendGisIrAck.sNewX		= stRecGisIrAsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrAsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "ENP";
				stSendGisIrEPAck.sNewX		= stRecGisIrAsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrAsp.sStartY;
				stSendGisIrEPAck.sPreX		= elsAllView->m_ElsArterialBaseDlg.stIrRec.sEndPointX;
				stSendGisIrEPAck.sPreY		= elsAllView->m_ElsArterialBaseDlg.stIrRec.sEndPointY;

				FillElsDlg1StartPoint(elsAllView, "ASP", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL"; /* Invalid point */
				stSendGisIrAck.sNewX		= stRecGisIrAsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrAsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "NUL";
				stSendGisIrEPAck.sNewX		= stRecGisIrAsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrAsp.sStartY;
				stSendGisIrEPAck.sPreX		= "-1";
				stSendGisIrEPAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);

	Sleep(1000);

	if (stSendGisIrAck.sPreX != "-1" || stSendGisIrAck.sPreY != "-1")
	{
		SendIrAck(stSendGisIrEPAck);
	}
}

void CSvrConnectedSock::DecodeArterialRdIrEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrAep	stRecGisIrAep;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_AEP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrAep.iTotalItems	= REC_IR_AEP_ITEMS;
	stRecGisIrAep.bReceived		= TRUE;
	stRecGisIrAep.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrAep.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrAep.sUpNodeID		= stRecGisBody.sItem[i++];
	stRecGisIrAep.sUpNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sUpNodeSiteID	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sDownNodeID	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sDownNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sDownNodeSiteID	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sDistanceToUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sDistanceToUpLink	= stRecGisBody.sItem[i++];
	stRecGisIrAep.sLCC              = stRecGisBody.sItem[i++];
	stRecGisIrAep.sEndX			= stRecGisBody.sItem[i++];
	stRecGisIrAep.sEndY			= stRecGisBody.sItem[i++];
	stRecGisIrAep.sZoneID       = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrAep = stRecGisIrAep;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS( CElsAllView )))	{
				CElsAllView *elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "ENP";
				stSendGisIrAck.sNewX		= stRecGisIrAep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrAep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg1EndPoint(elsAllView, "AEP", &stSendGisIrAck);
			}

			else
			{
						// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL"; /* Invalid point */
				stSendGisIrAck.sNewX		= stRecGisIrAep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrAep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeArterialRdCongestionEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrAce	stRecGisIrAce;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_ACE_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrAce.iTotalItems	= REC_IR_ACE_ITEMS;
	stRecGisIrAce.bReceived		= TRUE;
	stRecGisIrAce.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrAce.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrAce.sUpNodeID		= stRecGisBody.sItem[i++];
	stRecGisIrAce.sUpNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sUpNodeSiteID	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sDownNodeID	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sDownNodeDesc	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sDownNodeSiteID	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sDistanceToUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sDistanceToUpLink	= stRecGisBody.sItem[i++];
	stRecGisIrAce.sLCC              = stRecGisBody.sItem[i++];
	stRecGisIrAce.sConEndX		= stRecGisBody.sItem[i++];
	stRecGisIrAce.sConEndY		= stRecGisBody.sItem[i++];
	stRecGisIrAce.sZoneID       = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrAce = stRecGisIrAce;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView * elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "COP";
				stSendGisIrAck.sNewX		= stRecGisIrAce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrAce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg3CongestionEndPoint(elsAllView, "ACE", &stSendGisIrAck);
			}
			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL"; /* Invalid point */
				stSendGisIrAck.sNewX		= stRecGisIrAce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrAce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

// ------------------------------------------------------------------------- //
//				   Functions for IR - Tunnel
// ------------------------------------------------------------------------- //
void CSvrConnectedSock::DecodeTunnelCreateIR(CString sMsgBody, BOOL bExpressway)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrTcr	stRecGisIrTcr;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_TCR_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos==-1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrTcr.iTotalItems	= REC_IR_TCR_ITEMS;
	stRecGisIrTcr.bReceived		= TRUE;
	stRecGisIrTcr.bExpressway   = bExpressway;
	stRecGisIrTcr.sType			= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sStartX		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sStartY		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sStartKM		= stRecGisBody.sItem[i++];
	stRecGisIrTcr.sTunnelX      = stRecGisBody.sItem[i++];
	stRecGisIrTcr.sTunnelY      = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrTcr = stRecGisIrTcr;

	pFrame->m_Globe.stGisIrTsp.iTotalItems = stRecGisIrTcr.iTotalItems;
	pFrame->m_Globe.stGisIrTsp.bReceived = stRecGisIrTcr.bReceived;
	pFrame->m_Globe.stGisIrTsp.sLinkID = stRecGisIrTcr.sLinkID;
	pFrame->m_Globe.stGisIrTsp.sRoadName = stRecGisIrTcr.sRoadName;
	pFrame->m_Globe.stGisIrTsp.sDirection = stRecGisIrTcr.sDirection;
	pFrame->m_Globe.stGisIrTsp.sLocType = stRecGisIrTcr.sLocType;
	pFrame->m_Globe.stGisIrTsp.sLocDetail = stRecGisIrTcr.sLocDetail;
	pFrame->m_Globe.stGisIrTsp.sDistUpNode = stRecGisIrTcr.sDistUpNode;
	pFrame->m_Globe.stGisIrTsp.sZoneID = stRecGisIrTcr.sZoneID;
	pFrame->m_Globe.stGisIrTsp.sTotalLanes = stRecGisIrTcr.sTotalLanes;
	pFrame->m_Globe.stGisIrTsp.sStartX = stRecGisIrTcr.sStartX;
	pFrame->m_Globe.stGisIrTsp.sStartY = stRecGisIrTcr.sStartY;
	pFrame->m_Globe.stGisIrTsp.sStartKM = stRecGisIrTcr.sStartKM;
	pFrame->m_Globe.stGisIrTsp.sTunnelX = stRecGisIrTcr.sTunnelX;
	pFrame->m_Globe.stGisIrTsp.sTunnelY = stRecGisIrTcr.sTunnelY;

	// Fill in the End Point, in case one point accident
	pFrame->m_Globe.stGisIrTep.sLinkID = stRecGisIrTcr.sLinkID;
	pFrame->m_Globe.stGisIrTep.sEndKM = stRecGisIrTcr.sStartKM;
	pFrame->m_Globe.stGisIrTep.sEndX = stRecGisIrTcr.sStartX;
	pFrame->m_Globe.stGisIrTep.sEndY = stRecGisIrTcr.sStartY;
	pFrame->m_Globe.stGisIrTep.sRoadName = stRecGisIrTcr.sRoadName;

	// Fill in the Congestion Point, in case one point accidentRecGisIrEce
	pFrame->m_Globe.stGisIrTce.sLinkID = stRecGisIrTcr.sLinkID;
	pFrame->m_Globe.stGisIrTce.sConEndKM = stRecGisIrTcr.sStartKM;
	pFrame->m_Globe.stGisIrTce.sConEndX = stRecGisIrTcr.sStartX;
	pFrame->m_Globe.stGisIrTce.sConEndY = stRecGisIrTcr.sStartY;

	// Launch ELS View according to Incident Type
	int nIRType = atoi(stRecGisIrTcr.sType);
	nIRType = nIRType + ELS_Tunnel_Accident;
	pFrame->LaunchElsCreateAccident(nIRType);

	// Reply to GIS with an ACK
	stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
	stSendGisIrAck.sIrType		= "CRE";
	stSendGisIrAck.sNewX		= stRecGisIrTcr.sStartX;
	stSendGisIrAck.sNewY		= stRecGisIrTcr.sStartY;
	stSendGisIrAck.sPreX		= "0";
	stSendGisIrAck.sPreY		= "0";

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeTunnelIrStartPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrTsp	stRecGisIrTsp;
	GisProtocol::SendGisIrAck	stSendGisIrAck;
	GisProtocol::SendGisIrAck   stSendGisIrEPAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_TSP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrTsp.iTotalItems	= REC_IR_TSP_ITEMS;
	stRecGisIrTsp.bReceived		= TRUE;
	stRecGisIrTsp.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sStartX		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sStartY		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sStartKM		= stRecGisBody.sItem[i++];
	stRecGisIrTsp.sTunnelX      = stRecGisBody.sItem[i++];
	stRecGisIrTsp.sTunnelY      = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrTsp = stRecGisIrTsp;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView *elsAllView = ((CElsAllView *)currentView);
     			// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "STP";
				stSendGisIrAck.sNewX		= stRecGisIrTsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrTsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "ENP";
				stSendGisIrEPAck.sNewX		= stRecGisIrTsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrTsp.sStartY;
				stSendGisIrEPAck.sPreX		= elsAllView->m_ElsExpressBaseDlg.stIrRec.sEndPointX;
				stSendGisIrEPAck.sPreY		= elsAllView->m_ElsExpressBaseDlg.stIrRec.sEndPointY;

				FillElsDlg1StartPoint(elsAllView, "TSP", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrTsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrTsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "NUL";
				stSendGisIrEPAck.sNewX		= stRecGisIrTsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrTsp.sStartY;
				stSendGisIrEPAck.sPreX		= "-1";
				stSendGisIrEPAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	// Send Start Point Ack To GIS
	SendIrAck(stSendGisIrAck);

	Sleep(1000);

	if (stSendGisIrAck.sPreX != "-1" || stSendGisIrAck.sPreY != "-1")
	{
		SendIrAck(stSendGisIrEPAck);
	}
}

void CSvrConnectedSock::DecodeTunnelIrEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrTep	stRecGisIrTep;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_TEP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrTep.iTotalItems	= REC_IR_TEP_ITEMS;
	stRecGisIrTep.bReceived		= TRUE;
	stRecGisIrTep.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrTep.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrTep.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrTep.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrTep.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrTep.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrTep.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrTep.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrTep.sEndX			= stRecGisBody.sItem[i++];
	stRecGisIrTep.sEndY			= stRecGisBody.sItem[i++];
	stRecGisIrTep.sEndKM		= stRecGisBody.sItem[i++];
	stRecGisIrTep.sTunnelX      = stRecGisBody.sItem[i++];
	stRecGisIrTep.sTunnelY      = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrTep = stRecGisIrTep;

	CMDIChildWnd *mdiChildWnd=pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS( CElsAllView )))	{
				CElsAllView *elsAllView = ((CElsAllView *)currentView);
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "ENP";
				stSendGisIrAck.sNewX		= stRecGisIrTep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrTep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg1EndPoint(elsAllView, "TEP", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrTep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrTep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeTunnelCongestionEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrTce	stRecGisIrTce;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_TCE_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrTce.iTotalItems	= REC_IR_TCE_ITEMS;
	stRecGisIrTce.bReceived		= TRUE;
	stRecGisIrTce.sLinkID		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sRoadName		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sDirection	= stRecGisBody.sItem[i++];
	stRecGisIrTce.sLocType		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sLocDetail	= stRecGisBody.sItem[i++];
	stRecGisIrTce.sDistUpNode	= stRecGisBody.sItem[i++];
	stRecGisIrTce.sZoneID		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sTotalLanes	= stRecGisBody.sItem[i++];
	stRecGisIrTce.sConEndX		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sConEndY		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sConEndKM		= stRecGisBody.sItem[i++];
	stRecGisIrTce.sTunnelX      = stRecGisBody.sItem[i++];
	stRecGisIrTce.sTunnelY      = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrTce = stRecGisIrTce;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView * elsAllView = ((CElsAllView *)currentView);
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "COP";
				stSendGisIrAck.sNewX		= stRecGisIrTce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrTce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg3CongestionEndPoint(elsAllView, "TCE", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrTce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrTce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeEACreateIR(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody   stRecGisBody;
	GisProtocol::RecGisIrCcr  stRecGisIrCcr;
	GisProtocol::SendGisIrAck stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_CCR_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrCcr.iTotalItems     = REC_IR_CCR_ITEMS;
	stRecGisIrCcr.bReceived       = TRUE;
	stRecGisIrCcr.sType           = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sLinkID         = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sRoadName       = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sDirection      = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sLocCode        = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sLocDetail      = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sUpNodeId       = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sUpNodeDesc     = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sUpSiteId       = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sDownNodeId     = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sDownNodeDesc   = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sDownSiteId     = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sDistUpNode     = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sDistLinkUpNode = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sZoneID         = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sTotalLanes     = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sStartX         = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sStartY         = stRecGisBody.sItem[i++];
	stRecGisIrCcr.sStartKM        = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrCcr    = stRecGisIrCcr;

	pFrame->m_Globe.stGisIrCsp.iTotalItems     = REC_IR_CSP_ITEMS;
	pFrame->m_Globe.stGisIrCsp.bReceived       = stRecGisIrCcr.bReceived;
	pFrame->m_Globe.stGisIrCsp.sLinkID         = stRecGisIrCcr.sLinkID;
	pFrame->m_Globe.stGisIrCsp.sRoadName       = stRecGisIrCcr.sRoadName;
	pFrame->m_Globe.stGisIrCsp.sDirection      = stRecGisIrCcr.sDirection;
	pFrame->m_Globe.stGisIrCsp.sLocCode        = stRecGisIrCcr.sLocCode;
	pFrame->m_Globe.stGisIrCsp.sLocDetail      = stRecGisIrCcr.sLocDetail;
	pFrame->m_Globe.stGisIrCsp.sUpNodeId       = stRecGisIrCcr.sUpNodeId;
	pFrame->m_Globe.stGisIrCsp.sUpNodeDesc     = stRecGisIrCcr.sUpNodeDesc;
	pFrame->m_Globe.stGisIrCsp.sUpSiteId       = stRecGisIrCcr.sUpSiteId;
	pFrame->m_Globe.stGisIrCsp.sDownNodeId     = stRecGisIrCcr.sDownNodeId;
	pFrame->m_Globe.stGisIrCsp.sDownNodeDesc   = stRecGisIrCcr.sDownNodeDesc;
	pFrame->m_Globe.stGisIrCsp.sDownSiteId     = stRecGisIrCcr.sDownSiteId;
	pFrame->m_Globe.stGisIrCsp.sDistUpNode     = stRecGisIrCcr.sDistUpNode;
	pFrame->m_Globe.stGisIrCsp.sDistLinkUpNode = stRecGisIrCcr.sDistLinkUpNode;
	pFrame->m_Globe.stGisIrCsp.sZoneID         = stRecGisIrCcr.sZoneID;
	pFrame->m_Globe.stGisIrCsp.sTotalLanes     = stRecGisIrCcr.sTotalLanes;
	pFrame->m_Globe.stGisIrCsp.sStartX         = stRecGisIrCcr.sStartX;
	pFrame->m_Globe.stGisIrCsp.sStartY         = stRecGisIrCcr.sStartY;
	pFrame->m_Globe.stGisIrCsp.sStartKM        = stRecGisIrCcr.sStartKM;

	// Fill in the End Point, in case one point accident
	pFrame->m_Globe.stGisIrCep.sLinkID = stRecGisIrCcr.sLinkID;
	pFrame->m_Globe.stGisIrCep.sEndKM = stRecGisIrCcr.sStartKM;
	pFrame->m_Globe.stGisIrCep.sEndX = stRecGisIrCcr.sStartX;
	pFrame->m_Globe.stGisIrCep.sEndY = stRecGisIrCcr.sStartY;
	pFrame->m_Globe.stGisIrCep.sRoadName = stRecGisIrCcr.sRoadName;

	// Fill in the Congestion Point, in case one point accidentRecGisIrEce
	pFrame->m_Globe.stGisIrCce.sLinkID = stRecGisIrCcr.sLinkID;
	pFrame->m_Globe.stGisIrCce.sConEndKM = stRecGisIrCcr.sStartKM;
	pFrame->m_Globe.stGisIrCce.sConEndX = stRecGisIrCcr.sStartX;
	pFrame->m_Globe.stGisIrCce.sConEndY = stRecGisIrCcr.sStartY;

	// Launch ELS View according to Incident Type
	int nIRType = atoi(stRecGisIrCcr.sType);
	nIRType += ELS_EA_Accident;
	pFrame->LaunchElsCreateAccident(nIRType);

	// Reply to GIS with an ACK
	stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
	stSendGisIrAck.sIrType		= "CRE";
	stSendGisIrAck.sNewX		= stRecGisIrCcr.sStartX;
	stSendGisIrAck.sNewY		= stRecGisIrCcr.sStartY;
	stSendGisIrAck.sPreX		= "0";
	stSendGisIrAck.sPreY		= "0";
	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeEAIrStartPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrCsp	stRecGisIrCsp;
	GisProtocol::SendGisIrAck	stSendGisIrAck;
	GisProtocol::SendGisIrAck   stSendGisIrEPAck;

	strMsg.Format(sMsgBody);
	for(i=0; i < REC_IR_CSP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrCsp.iTotalItems   = REC_IR_CSP_ITEMS;
	stRecGisIrCsp.bReceived     = TRUE;
	stRecGisIrCsp.sLinkID         = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sRoadName       = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sDirection      = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sLocCode        = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sLocDetail      = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sUpNodeId       = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sUpNodeDesc     = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sUpSiteId       = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sDownNodeId     = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sDownNodeDesc   = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sDownSiteId     = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sDistUpNode     = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sDistLinkUpNode = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sZoneID         = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sTotalLanes     = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sStartX         = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sStartY         = stRecGisBody.sItem[i++];
	stRecGisIrCsp.sStartKM        = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrCsp = stRecGisIrCsp;
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView *elsAllView = ((CElsAllView *)currentView);
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "STP";
				stSendGisIrAck.sNewX		= stRecGisIrCsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrCsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "ENP";
				stSendGisIrEPAck.sNewX		= stRecGisIrCsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrCsp.sStartY;
				stSendGisIrEPAck.sPreX		= elsAllView->m_ElsExpressBaseDlg.stIrRec.sEndPointX;
				stSendGisIrEPAck.sPreY		= elsAllView->m_ElsExpressBaseDlg.stIrRec.sEndPointY;

				FillElsDlg1StartPoint(elsAllView, "CSP", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrCsp.sStartX;
				stSendGisIrAck.sNewY		= stRecGisIrCsp.sStartY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				stSendGisIrEPAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrEPAck.sIrType		= "NUL";
				stSendGisIrEPAck.sNewX		= stRecGisIrCsp.sStartX;
				stSendGisIrEPAck.sNewY		= stRecGisIrCsp.sStartY;
				stSendGisIrEPAck.sPreX		= "-1";
				stSendGisIrEPAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}
	SendIrAck(stSendGisIrAck);
	// Send End Point Ack
	Sleep(1000);
	if (stSendGisIrAck.sPreX != "-1" || stSendGisIrAck.sPreY != "-1") {
		SendIrAck(stSendGisIrEPAck);
	}
}

void CSvrConnectedSock::DecodeEAIrEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrCep	stRecGisIrCep;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_CEP_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrCep.iTotalItems     = REC_IR_CEP_ITEMS;
	stRecGisIrCep.bReceived       = TRUE;
	stRecGisIrCep.sLinkID         = stRecGisBody.sItem[i++];
	stRecGisIrCep.sRoadName       = stRecGisBody.sItem[i++];
	stRecGisIrCep.sDirection      = stRecGisBody.sItem[i++];
	stRecGisIrCep.sLocCode        = stRecGisBody.sItem[i++];
	stRecGisIrCep.sLocDetail      = stRecGisBody.sItem[i++];
	stRecGisIrCep.sUpNodeId       = stRecGisBody.sItem[i++];
	stRecGisIrCep.sUpNodeDesc     = stRecGisBody.sItem[i++];
	stRecGisIrCep.sUpSiteId       = stRecGisBody.sItem[i++];
	stRecGisIrCep.sDownNodeId     = stRecGisBody.sItem[i++];
	stRecGisIrCep.sDownNodeDesc   = stRecGisBody.sItem[i++];
	stRecGisIrCep.sDownSiteId     = stRecGisBody.sItem[i++];
	stRecGisIrCep.sDistUpNode     = stRecGisBody.sItem[i++];
	stRecGisIrCep.sDistLinkUpNode = stRecGisBody.sItem[i++];
	stRecGisIrCep.sZoneID         = stRecGisBody.sItem[i++];
	stRecGisIrCep.sTotalLanes     = stRecGisBody.sItem[i++];
	stRecGisIrCep.sEndX           = stRecGisBody.sItem[i++];
	stRecGisIrCep.sEndY           = stRecGisBody.sItem[i++];
	stRecGisIrCep.sEndKM          = stRecGisBody.sItem[i++];

	pFrame->m_Globe.stGisIrCep = stRecGisIrCep;

	CMDIChildWnd *mdiChildWnd=pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS( CElsAllView )))	{
				CElsAllView *elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "ENP";
				stSendGisIrAck.sNewX		= stRecGisIrCep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrCep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg1EndPoint(elsAllView, "CEP", &stSendGisIrAck);
			}

			else {
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrCep.sEndX;
				stSendGisIrAck.sNewY		= stRecGisIrCep.sEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeEACongestionEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;
	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrCce	stRecGisIrCce;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_CCE_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrCce.iTotalItems	= REC_IR_CCE_ITEMS;
	stRecGisIrCce.bReceived		= TRUE;
	stRecGisIrCce.sLinkID         = stRecGisBody.sItem[i++];
	stRecGisIrCce.sRoadName       = stRecGisBody.sItem[i++];
	stRecGisIrCce.sDirection      = stRecGisBody.sItem[i++];
	stRecGisIrCce.sLocCode        = stRecGisBody.sItem[i++];
	stRecGisIrCce.sLocDetail      = stRecGisBody.sItem[i++];
	stRecGisIrCce.sUpNodeId       = stRecGisBody.sItem[i++];
	stRecGisIrCce.sUpNodeDesc     = stRecGisBody.sItem[i++];
	stRecGisIrCce.sUpSiteId       = stRecGisBody.sItem[i++];
	stRecGisIrCce.sDownNodeId     = stRecGisBody.sItem[i++];
	stRecGisIrCce.sDownNodeDesc   = stRecGisBody.sItem[i++];
	stRecGisIrCce.sDownSiteId     = stRecGisBody.sItem[i++];
	stRecGisIrCce.sDistUpNode     = stRecGisBody.sItem[i++];
	stRecGisIrCce.sDistLinkUpNode = stRecGisBody.sItem[i++];
	stRecGisIrCce.sZoneID         = stRecGisBody.sItem[i++];
	stRecGisIrCce.sTotalLanes     = stRecGisBody.sItem[i++];
	stRecGisIrCce.sConEndX        = stRecGisBody.sItem[i++];
	stRecGisIrCce.sConEndY        = stRecGisBody.sItem[i++];
	stRecGisIrCce.sConEndKM       = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrCce = stRecGisIrCce;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView * elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "COP";
				stSendGisIrAck.sNewX		= stRecGisIrCce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrCce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

					FillElsDlg3CongestionEndPoint(elsAllView, "CCE", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrCce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrCce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}

	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeJunctionCreateIR(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;
	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrJcr	stRecGisIrJcr;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	// Parse IR1
	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_JCR_IR1-1; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}
	stRecGisIrJcr.iNoOfApproaches = 1;

	nPos = strMsg.Find('?',0);
	if (nPos == -1) {
		AfxMessageBox("Parse Junction IR message failed");
		return;
	}
	else {
		stRecGisBody.sItem[REC_IR_JCR_IR1-1] = strMsg.Mid(0, nPos);
		strMsg = strMsg.Mid(nPos + 1);
	}

	i = 0;
	stRecGisIrJcr.iTotalItems     = REC_IR_JCR_ITEMS;
	stRecGisIrJcr.bReceived       = TRUE;
	stRecGisIrJcr.sType           = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sZoneID         = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sStartX         = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sStartY         = stRecGisBody.sItem[i++];

	stRecGisIrJcr.sLinkID1         = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sStartKM1        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sTotalLanes1     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sRoadName1       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDirection1      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocCode1        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocDetail1      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeId1       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeDesc1     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpSiteId1       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeId1     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeDesc1   = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownSiteId1     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistUpNode1     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistLinkUpNode1 = stRecGisBody.sItem[i++];

	// Parse IR2
	for(i=0; i<REC_IR_JCR_IR2-1; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}
	stRecGisIrJcr.iNoOfApproaches = 2;

	nPos = strMsg.Find('?',0);
	bool tJunction = false, tJunctionSpecial = false;
	if (nPos == -1) {
		stRecGisBody.sItem[REC_IR_JCR_IR2-1] = strMsg;
		log.Trace("CSvrConnectedSock::DecodeJunctionCreateIR()", "T-Junction 2 approaches");
		tJunctionSpecial = true;
	}
	else {
		stRecGisBody.sItem[REC_IR_JCR_IR2-1] = strMsg.Mid(0, nPos);
		strMsg = strMsg.Mid(nPos + 1);
		stRecGisIrJcr.iNoOfApproaches = 3;
	}

	i = 0;
	stRecGisIrJcr.sLinkID2         = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sStartKM2        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sTotalLanes2     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sRoadName2       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDirection2      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocCode2        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocDetail2      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeId2       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeDesc2     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpSiteId2       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeId2     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeDesc2   = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownSiteId2     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistUpNode2     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistLinkUpNode2 = stRecGisBody.sItem[i++];
	log.Trace("CSvrConnectedSock::DecodeJunctionCreateIR()", "sDistLinkUpNode2 = " + stRecGisIrJcr.sDistLinkUpNode2);
	if (tJunctionSpecial)
		goto end;

	// Parse IR3
	for(i=0; i<REC_IR_JCR_IR3-1; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}
	stRecGisIrJcr.iNoOfApproaches = 3;

	nPos = strMsg.Find('?',0);
	tJunction = false;
	if (nPos == -1) {
		stRecGisBody.sItem[REC_IR_JCR_IR3-1] = strMsg;
		log.Trace("CSvrConnectedSock::DecodeJunctionCreateIR()", "T-Junction");
		tJunction = true;
	}
	else {
		stRecGisBody.sItem[REC_IR_JCR_IR3-1] = strMsg.Mid(0, nPos);
		strMsg = strMsg.Mid(nPos + 1);
	}
	i = 0;
	stRecGisIrJcr.sLinkID3         = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sStartKM3        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sTotalLanes3     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sRoadName3       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDirection3      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocCode3        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocDetail3      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeId3       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeDesc3     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpSiteId3       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeId3     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeDesc3   = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownSiteId3     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistUpNode3     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistLinkUpNode3 = stRecGisBody.sItem[i++];
	if (tJunction)
		goto end;

	// Parse IR4
	for(i=0; i<REC_IR_JCR_IR4; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}
	stRecGisIrJcr.iNoOfApproaches = 4;

	i = 0;
	stRecGisIrJcr.sLinkID4         = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sStartKM4        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sTotalLanes4     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sRoadName4       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDirection4      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocCode4        = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sLocDetail4      = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeId4       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpNodeDesc4     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sUpSiteId4       = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeId4     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownNodeDesc4   = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDownSiteId4     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistUpNode4     = stRecGisBody.sItem[i++];
	stRecGisIrJcr.sDistLinkUpNode4 = stRecGisBody.sItem[i++];

end:
	//Transfer data to Globevar
	if (atoi(stRecGisIrJcr.sLocCode1) == 3) {
		pFrame->m_Globe.stGisIrJcr = stRecGisIrJcr;
	}
	else {
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg.Format("Location code = %s, not a junction. Create Junction IR failed.", stRecGisIrJcr.sLocCode1);
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();
		return;
	}

	// Launch ELS View according to Incident Type
	int nIRType = atoi(stRecGisIrJcr.sType);
	nIRType = nIRType + ELS_Junction_Accident;
	pFrame->LaunchElsCreateAccident(nIRType);

	// Reply to GIS with an ACK
	stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
	stSendGisIrAck.sIrType		= "CRE";
	stSendGisIrAck.sNewX		= stRecGisIrJcr.sStartX;
	stSendGisIrAck.sNewY		= stRecGisIrJcr.sStartY;
	stSendGisIrAck.sPreX		= "0";
	stSendGisIrAck.sPreY		= "0";
	SendIrAck(stSendGisIrAck);
}

void CSvrConnectedSock::DecodeJunctionCongestionEndPoint(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;
	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisIrJce	stRecGisIrJce;
	GisProtocol::SendGisIrAck	stSendGisIrAck;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_IR_JCE_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisIrJce.iTotalItems	= REC_IR_JCE_ITEMS;
	stRecGisIrJce.bReceived		= TRUE;

	stRecGisIrJce.sLinkID         = stRecGisBody.sItem[i++];
	stRecGisIrJce.sRoadName       = stRecGisBody.sItem[i++];
	stRecGisIrJce.sDirection      = stRecGisBody.sItem[i++];
	stRecGisIrJce.sLocCode        = stRecGisBody.sItem[i++];
	stRecGisIrJce.sLocDetail      = stRecGisBody.sItem[i++];
	stRecGisIrJce.sUpNodeId       = stRecGisBody.sItem[i++];
	stRecGisIrJce.sUpNodeDesc     = stRecGisBody.sItem[i++];
	stRecGisIrJce.sUpSiteId       = stRecGisBody.sItem[i++];
	stRecGisIrJce.sDownNodeId     = stRecGisBody.sItem[i++];
	stRecGisIrJce.sDownNodeDesc   = stRecGisBody.sItem[i++];
	stRecGisIrJce.sDownSiteId     = stRecGisBody.sItem[i++];
	stRecGisIrJce.sDistUpNode     = stRecGisBody.sItem[i++];
	stRecGisIrJce.sDistLinkUpNode = stRecGisBody.sItem[i++];
	stRecGisIrJce.sZoneID         = stRecGisBody.sItem[i++];
	stRecGisIrJce.sTotalLanes     = stRecGisBody.sItem[i++];
	stRecGisIrJce.sConEndX        = stRecGisBody.sItem[i++];
	stRecGisIrJce.sConEndY        = stRecGisBody.sItem[i++];
	stRecGisIrJce.sConEndKM       = stRecGisBody.sItem[i++];
	pFrame->m_Globe.stGisIrJce = stRecGisIrJce;

	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView != NULL) {
		try
		{
			if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) {
				CElsAllView * elsAllView = ((CElsAllView *)currentView);

				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "COP";
				stSendGisIrAck.sNewX		= stRecGisIrJce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrJce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";

				FillElsDlg3CongestionEndPoint(elsAllView, "JCE", &stSendGisIrAck);
			}

			else
			{
				// Reply to GIS with an ACK
				stSendGisIrAck.iTotalItems	= SEND_IR_ACK_ITEMS;
				stSendGisIrAck.sIrType		= "NUL";
				stSendGisIrAck.sNewX		= stRecGisIrJce.sConEndX;
				stSendGisIrAck.sNewY		= stRecGisIrJce.sConEndY;
				stSendGisIrAck.sPreX		= "-1";
				stSendGisIrAck.sPreY		= "-1";
			}
		}
		catch(CException* e)
		{
			e->ReportError();
			e->Delete();
		}
	}
	else
		AfxMessageBox("No active IR dialog");

	SendIrAck(stSendGisIrAck);
}

// ------------------------------------------------------------------------- //
//				   Functions for Equipment Control
// ------------------------------------------------------------------------- //
void CSvrConnectedSock::DecodeEquipmentControl(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisEqtCtrl	stRecGisEqtCtrl;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_EQ_CTL_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	i = 0;
	stRecGisEqtCtrl.iTotalItems	= REC_EQ_CTL_ITEMS;
	stRecGisEqtCtrl.bReceived	= TRUE;
	stRecGisEqtCtrl.sEqtCategory= stRecGisBody.sItem[i++];
	stRecGisEqtCtrl.sEqtType	= stRecGisBody.sItem[i++];
	stRecGisEqtCtrl.sEqtID		= stRecGisBody.sItem[i++];

	if (stRecGisEqtCtrl.sEqtCategory.Compare("GLIDE") == 0) {
		pFrame->GisTriggerJunctionControl(stRecGisEqtCtrl.sEqtID);
	}
	else {
		CString sCombined;
		sCombined = stRecGisEqtCtrl.sEqtType+"|";
		sCombined = sCombined+stRecGisEqtCtrl.sEqtID;
		pFrame->GisTriggerEquipControl(sCombined);
	}
}

// ------------------------------------------------------------------------- //
//				   Functions for Predefined Plan
// ------------------------------------------------------------------------- //
void CSvrConnectedSock::DecodePredefinedPlanFire(CString sMsgBody)
{
	int		i, nPos;
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisPpFir	stRecGisPpFir;

	strMsg.Format(sMsgBody);
	for(i=0; i<REC_PP_FIR_ITEMS; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	stRecGisPpFir.iTotalItems	= REC_PP_FIR_ITEMS;
	stRecGisPpFir.bReceived		= TRUE;
	stRecGisPpFir.sFireZone		= stRecGisBody.sItem[0];
	stRecGisPpFir.bDeactivated	= atoi(stRecGisBody.sItem[1]);

	pFrame->m_Globe.stGisPpFir		= stRecGisPpFir;
	pFrame->m_Globe.bImplementPlan	= TRUE;
	pFrame->m_Globe.bPPActivateByTimer = FALSE;
	pFrame->LaunchView("ActionPlanView");
}

void CSvrConnectedSock::DecodePredefinedLUSSelection(CString sMsgBody)
{
	int		i = 0, nPos;
	int		iLUSitem = 0, iMsgLen;
	BOOL	bMoreItem = TRUE;
	char	sMessage[5000];
	CString strMsg;

	GisProtocol::RecGisBody		stRecGisBody;
	GisProtocol::RecGisPpLus	stRecGisPpLus;

	strcpy(sMessage, sMsgBody);
	iMsgLen = strlen(sMessage);
	for (i=0; i<iMsgLen; i++) {
		if (sMessage[i] == '|')
			iLUSitem = iLUSitem + 1;
	}
	iLUSitem = iLUSitem + 1;

	strMsg.Format(sMsgBody);
	for(i=0; i<iLUSitem; i++) {
		nPos = strMsg.Find('|', 0);
		if(nPos == -1)
			stRecGisBody.sItem[i] = strMsg;
		else {
			stRecGisBody.sItem[i] = strMsg.Mid(0, nPos);
			strMsg = strMsg.Mid(nPos + 1);
		}
	}

	stRecGisPpLus.iTotalItems	= iLUSitem;
	stRecGisPpLus.bReceived		= TRUE;
	for (i=0; i<iLUSitem; i++)
		stRecGisPpLus.sLusID[i]	= stRecGisBody.sItem[i];

	pFrame->m_Globe.stGisPpLus	= stRecGisPpLus;

	// Post Message to LUS
	if (pFrame->pEquipCtrlAllDlg != NULL)
		pFrame->pEquipCtrlAllDlg->m_EquipCtrlSubDlg.m_LUSControlDlg.PostMessage(WM_LUS_GROUP_SEL, 0,0);
	else
		SendCancelLusSel();
}

// ------------------------------------------------------------------------- //
//				   Functions for Sending Command to GIS
// ------------------------------------------------------------------------- //
BOOL CSvrConnectedSock::SendInitialize(GisProtocol::SendGisInitial	stSendGisInitial)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sBody, sHead;

	GisProtocol::SendGisHead	stSendGisHead;
	GisProtocol::SendGisBody	stSendGisBody;

	for(i=0; i<stSendGisInitial.iTotalItems; i++)
		stSendGisBody.sItem[i].Format(stSendGisInitial.sZoneID[i]);

	for(i=0; i<stSendGisInitial.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	log.Message("CSvrConnectedSock::SendInitialize()", sBody);

	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "IN";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "ZON";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();
	sBody.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);

	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendInitialize"),nError);
		return FALSE;
	}
	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendLogout()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sHead;

	GisProtocol::SendGisHead	stSendGisHead;

	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "OT";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "ZON";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);

	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendLogout"),nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendGisExit()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sHead;

	GisProtocol::SendGisHead	stSendGisHead;

	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "EX";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "ZON";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 ) {
		int nError = GetLastError();
		SocketError(_T("SendGisExit"), nError);
		return FALSE;
	}
	else {
		return TRUE;
	}
}

// ------------------------------------------------------------------------- //
//				   Functions for Sending IR Information
// ------------------------------------------------------------------------- //
BOOL CSvrConnectedSock::SendIrPos(GisProtocol::SendGisIrPos stSendGisIrPos)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0] = stSendGisIrPos.sIrID;

	for(i=0; i<stSendGisIrPos.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "IR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "POS";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendIrPos"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendIrRefresh(GisProtocol::SendGisIrRefresh stSendGisIrRefresh)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0] = stSendGisIrRefresh.sIrID;
	stSendGisBody.sItem[1] = stSendGisIrRefresh.sIR_X;
	stSendGisBody.sItem[2] = stSendGisIrRefresh.sIR_Y;
	stSendGisBody.sItem[3] = stSendGisIrRefresh.TUNNEL_X;
	stSendGisBody.sItem[4] = stSendGisIrRefresh.TUNNEL_Y;

	for(i=0; i<stSendGisIrRefresh.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "IR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "FSH";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendIrRefresh"),nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendIrSave(GisProtocol::SendGisIrSave stSendGisIrSave)
{
	log.Trace("CSvrConnectedSock::SendIrSave()", "Starts");
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody,sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0]	= stSendGisIrSave.sIrCategory;
	stSendGisBody.sItem[1]	= stSendGisIrSave.sIrType;
	stSendGisBody.sItem[2]	= stSendGisIrSave.sStartX;
	stSendGisBody.sItem[3]	= stSendGisIrSave.sStartY;
	stSendGisBody.sItem[4]	= stSendGisIrSave.sEndX;
	stSendGisBody.sItem[5]	= stSendGisIrSave.sEndY;
	stSendGisBody.sItem[6]	= stSendGisIrSave.sCongestionX;
	stSendGisBody.sItem[7]	= stSendGisIrSave.sCongestionY;
	stSendGisBody.sItem[8]	= stSendGisIrSave.sIrID;
	stSendGisBody.sItem[9]  = stSendGisIrSave.sOrigX;
	stSendGisBody.sItem[10] = stSendGisIrSave.sOrigY;
	stSendGisBody.sItem[11] = stSendGisIrSave.sTunnelX;
	stSendGisBody.sItem[12] = stSendGisIrSave.sTunnelY;
	stSendGisBody.sItem[13] = stSendGisIrSave.sOrigTunX;
	stSendGisBody.sItem[14] = stSendGisIrSave.sOrigTunY;
	//log.Trace("CSvrConnectedSock::SendIrSave()", "After setting stSendGisBody");

	for(i=0; i<stSendGisIrSave.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "IR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "SAV";
	//log.Trace("CSvrConnectedSock::SendIrSave()", "After setting stSendGisHead");

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	//log.Trace("CSvrConnectedSock::SendIrSave()", CString("Before sending. sBuffer = ") + sBuffer + "; iLen = " + StringUtil::toString(iLen));
	iReturn = SafeSend(sBuffer, iLen);
	//log.Trace("CSvrConnectedSock::SendIrSave()", "Ends");
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendIrSave"),nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendIrCancel(GisProtocol::SendGisIrCancel stSendGisIrCancel)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody,sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0]	= stSendGisIrCancel.sIrCategory;
	stSendGisBody.sItem[1]	= stSendGisIrCancel.sIrType;
	stSendGisBody.sItem[2]	= stSendGisIrCancel.sStartX;
	stSendGisBody.sItem[3]	= stSendGisIrCancel.sStartY;
	stSendGisBody.sItem[4]	= stSendGisIrCancel.sEndX;
	stSendGisBody.sItem[5]	= stSendGisIrCancel.sEndY;
	stSendGisBody.sItem[6]	= stSendGisIrCancel.sCongestionX;
	stSendGisBody.sItem[7]	= stSendGisIrCancel.sCongestionY;

	for(i=0; i<stSendGisIrCancel.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "IR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "CAL";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendIrCancel"),nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendIrAck(GisProtocol::SendGisIrAck stSendGisIrAck)
{
	//check		*YL*
	CFunctionControl m_FunctionControl;
	if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE) {
		return TRUE;
	}

	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0]	= stSendGisIrAck.sIrType;
	stSendGisBody.sItem[1]	= stSendGisIrAck.sPreX;
	stSendGisBody.sItem[2]	= stSendGisIrAck.sPreY;
	stSendGisBody.sItem[3]	= stSendGisIrAck.sNewX;
	stSendGisBody.sItem[4]	= stSendGisIrAck.sNewY;

	for(i=0; i<stSendGisIrAck.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "IR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "ACK";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendIrAck"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

// ------------------------------------------------------------------------- //
//				   Functions for Sending Equipment Information
// ------------------------------------------------------------------------- //
BOOL CSvrConnectedSock::SendRequestEqtPos(GisProtocol::SendGisEqtPos stSendGisEqtPos)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;
	CString	sEquipID;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;
	CGlobeVar::ST_CLASSIFY		stEquipInfo;

	sEquipID = stSendGisEqtPos.sEqtID;

	CString strTemp;
	strTemp = sEquipID.Left(5);
	strTemp = strTemp.Right(3);

	stEquipInfo = pFrame->m_Globe.RetrieveCategory(strTemp);

	if (stEquipInfo.strCategory == "NULL"
		&& stEquipInfo.strClassID == "NULL"
		)
	{
		return FALSE;
	}

	stSendGisBody.sItem[0]	= stEquipInfo.strCategory;
	stSendGisBody.sItem[1]	= stEquipInfo.strClassID;
	stSendGisBody.sItem[2]	= sEquipID;

	for(i=0; i<SEND_EQ_POS_ITEMS; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "EQ";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "POS";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendRequestEqtPos"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendRequestEqtRefresh(GisProtocol::SendGisEqtRefresh stSendGisEqtRefresh,CString sChannel)
{
	////CIWErrorLog log;
	////log.InsertLog("CSvrConnectedSock::SendRequestEqtRefresh", "Channel = " + sChannel, "EqtId = " + stSendGisEqtRefresh.sEqtID);

	int		i, iLen = 0, iReturn,pos , jeye_cam,jeye_enu;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;
	CString	sEquipID;
    bool bTunnelView(false), bKPETunnelView(false);

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;
	CGlobeVar::ST_CLASSIFY		stEquipInfo;

	sEquipID = stSendGisEqtRefresh.sEqtID;

	CString strTemp;
	strTemp = sEquipID.Left(5);
	strTemp = strTemp.Right(3);

     pos=strTemp.Find("_");
     if ( pos >= 0 ) {
        pos=sEquipID.Find("_");
		if (sEquipID.Left(pos)=="JE") {
			strTemp= "JE";
            sEquipID.Replace("JE_ENU","JE_CAM");
		}
	 }

	if (sChannel.CompareNoCase("KPE_Channel")==0) {
		 pos=sEquipID.Find("_");
		 strTemp = sEquipID.Left(pos);

		 stEquipInfo = pFrame->m_Globe.RetrieveCategory("KPE_" +  strTemp);
         if (strTemp.CompareNoCase("LUS") ==0) strTemp = "KPE"+ strTemp;
	}
	else if (sChannel.CompareNoCase("FCT_Channel")==0) {
		 pos=sEquipID.Find("_");
		 strTemp = sEquipID.Left(pos);

		 stEquipInfo = pFrame->m_Globe.RetrieveCategory("FCT" +  strTemp);
         if (strTemp.CompareNoCase("LUS") ==0) strTemp = "FCT"+ strTemp;
	}
	else if (sChannel.CompareNoCase("WVT_Channel")==0) {				//WangDa added for WVT version
		pos=sEquipID.Find("_");
		strTemp = sEquipID.Left(pos);
		
		stEquipInfo = pFrame->m_Globe.RetrieveCategory("WVT" +  strTemp);
		if (strTemp.CompareNoCase("LUS") ==0) strTemp = "WVT"+ strTemp;
	}
	else if (sChannel.CompareNoCase("SGT_Channel")==0) {				//Zhenbiao added for SGT version
		pos=sEquipID.Find("_");
		strTemp = sEquipID.Left(pos);
		
		stEquipInfo = pFrame->m_Globe.RetrieveCategory("SGT" +  strTemp);
		if (strTemp.CompareNoCase("LUS") ==0) strTemp = "SGT"+ strTemp;
	}
	/* ver ERS */
	else if (sChannel.CompareNoCase("ERS_Channel")==0) {
		 strTemp = "ERS";
		 stEquipInfo = pFrame->m_Globe.RetrieveCategory(strTemp);
	}

	else
		stEquipInfo = pFrame->m_Globe.RetrieveCategory(strTemp);

	if (stEquipInfo.strCategory == "NULL"
		&& stEquipInfo.strClassID == "NULL"
		)
	{
		return FALSE;
	}

	int _nCurrentView = GetCurrentView();

	if (_nCurrentView == SYSTEM_VIEW){
		GisProtocol::SendGisSystemRefresh stSendGisJeyeRefresh;
		GisProtocol::SendGisSystemRefresh stSendGisFCTRefresh;
		
		switch (GetSYSViewLayer())
		{
		case SYS_SYSTEM_VIEW:
		case SYS_EMAS_VIEW:
			return false;
			break;
			
		case SYS_FCT_VIEW:
			
			if (sChannel.CompareNoCase ("FCT_Channel")!=0)
				return FALSE;
			
	           stSendGisFCTRefresh.sEqtID = sEquipID;
			   stSendGisFCTRefresh.sNode = stSendGisEqtRefresh.sNode;
			   stSendGisFCTRefresh.sType = "FCT";
			   
			   if (pFrame->m_pConnectedSock !=NULL){
				   pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisFCTRefresh);
				   return false;
			   }
			   ////////////////////////////////////////////////////////////////////
			   
			   break;
			   
		case SYS_JEYE_VIEW:
            pos=sEquipID.Find("_");
			if ( pos < 0 ) 	return FALSE;
			
			if (sEquipID.Left(pos) != "JE") 	return FALSE;
			
			jeye_cam =sEquipID.Find("JE_CAM");
			jeye_enu =sEquipID.Find("JE_ENU");
            if (jeye_cam >= 0 || jeye_enu >=0)  	return FALSE;
			
	           stSendGisJeyeRefresh.sEqtID = sEquipID;
			   
			   if ((sEquipID.CompareNoCase("JE_RSW_01") ==0) || (sEquipID.CompareNoCase("JE_CONC_01") ==0) || (sEquipID.CompareNoCase("JE_NSW_01") ==0))
				   stSendGisJeyeRefresh.sNode.Format("%d",0);
               else
				   stSendGisJeyeRefresh.sNode.Format("%d",1);
			   
			   stSendGisJeyeRefresh.sType = "JEYE";
			   
			   if (pFrame->m_pConnectedSock !=NULL)
				   pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisJeyeRefresh);
			   return false;
			   break;
		}
	}

	/*switch(_nCurrentView)
	{
		case SYS_SYSTEM_VIEW:
		case SYS_EMAS_VIEW:
			return false;
			break;
			
		case SYS_FCT_VIEW:
			
			if (sChannel.CompareNoCase ("FCT_Channel")!=0)
				return FALSE;
			
	           stSendGisFCTRefresh.sEqtID = sEquipID;
			   stSendGisFCTRefresh.sNode = stSendGisEqtRefresh.sNode;
			   stSendGisFCTRefresh.sType = "FCT";
			   
			   if (pFrame->m_pConnectedSock !=NULL){
				   pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisFCTRefresh);
				   return false;
			   }
			   ////////////////////////////////////////////////////////////////////
			   
			   break;
			   
		case SYS_JEYE_VIEW:
            pos=sEquipID.Find("_");
			if ( pos < 0 ) 	return FALSE;
			
			if (sEquipID.Left(pos) != "JE") 	return FALSE;
			
			jeye_cam =sEquipID.Find("JE_CAM");
			jeye_enu =sEquipID.Find("JE_ENU");
            if (jeye_cam >= 0 || jeye_enu >=0)  	return FALSE;
			
	           stSendGisJeyeRefresh.sEqtID = sEquipID;
			   
			   if ((sEquipID.CompareNoCase("JE_RSW_01") ==0) || (sEquipID.CompareNoCase("JE_CONC_01") ==0) || (sEquipID.CompareNoCase("JE_NSW_01") ==0))
				   stSendGisJeyeRefresh.sNode.Format("%d",0);
               else
				   stSendGisJeyeRefresh.sNode.Format("%d",1);
			   
			   stSendGisJeyeRefresh.sType = "JEYE";
			   
			   if (pFrame->m_pConnectedSock !=NULL)
				   pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisJeyeRefresh);
			   return false;
			   break;
		}
	}

	/*switch(_nCurrentView)
	{
	case OPEN_VIEW:
		log.InsertLog("CSvrConnectedSock::SendRequestEqtRefresh","_nCurrentView = ","OPEN_VIEW");

		if (stEquipInfo.strCategory == "PMCS" || stEquipInfo.strCategory == "LUS")
				return FALSE;

		if (sChannel== "PMCS" || sChannel== "RT" ) {
			if (!m_GIS_CurrentOpenViewLayer.VmsLayer){
				if (strTemp.CompareNoCase("VMS") == 0 ||
					strTemp.CompareNoCase("TTD") == 0 ||
					strTemp.CompareNoCase("ASI") == 0 ||
					strTemp.CompareNoCase("TMD") == 0 ||
					strTemp.CompareNoCase("TED") == 0 ||
					strTemp.CompareNoCase("ERS") == 0 
				)
				return FALSE;
			}

			if (!m_GIS_CurrentOpenViewLayer.DetLayer){
				 if (strTemp.CompareNoCase("VTR") == 0 ||
					strTemp.CompareNoCase("DET") == 0
					)
				return FALSE;
			}

			
			if (!m_GIS_CurrentOpenViewLayer.PtzLayer){
				 if (strTemp.CompareNoCase("PTZ") == 0 || strTemp.CompareNoCase("WEB") == 0)
					return FALSE;
			}

			if (!m_GIS_CurrentOpenViewLayer.JeyeLayer){
				 if (strTemp.CompareNoCase("JE") == 0)
					return FALSE;
			}
		}

	  // KPE Equipment
	  if (sChannel== "KPE_Channel") {
         if (!m_GIS_CurrentOpenViewLayer.CCTCLayer){
				 if (strTemp.CompareNoCase("CCTC") == 0)
					return FALSE;
		}
         if (!m_GIS_CurrentOpenViewLayer.AIDCLayer){
				 if (strTemp.CompareNoCase("AIDC") == 0)
					return FALSE;
		}
		 if (!m_GIS_CurrentOpenViewLayer.BARRIERLayer){
				 if (strTemp.CompareNoCase("BAR") == 0 ||
					 strTemp.CompareNoCase("TFS") == 0 )
					return FALSE;
		}
         if (!m_GIS_CurrentOpenViewLayer.TDSLayer){
				 if (strTemp.CompareNoCase("AVMS") == 0 ||
					 strTemp.CompareNoCase("VMS") == 0  ||
					 strTemp.CompareNoCase("EVMS") == 0 ||
					 strTemp.CompareNoCase("TID") == 0  ||
					 strTemp.CompareNoCase("VSL") == 0  ||
					 strTemp.CompareNoCase("TLED") == 0 )
					return FALSE;
		}
	  }
	break;

	case FCT_VIEW:
		if (sChannel== "FCT_Channel") {
			if(!m_GIS_CurrentFCTViewLayer.LUSLayer &&
				!m_GIS_CurrentFCTViewLayer.VMSLayer &&
				!m_GIS_CurrentFCTViewLayer.CAMLayer &&
				!m_GIS_CurrentFCTViewLayer.SOSLayer &&
				!m_GIS_CurrentFCTViewLayer.FIRELayer &&
				!m_GIS_CurrentFCTViewLayer.VENTLayer &&
				!m_GIS_CurrentFCTViewLayer.LIGHTLayer &&
				!m_GIS_CurrentFCTViewLayer.SECULayer &&
				!m_GIS_CurrentFCTViewLayer.COMLayer &&
				!m_GIS_CurrentFCTViewLayer.POWERLayer &&
				!m_GIS_CurrentFCTViewLayer.PLANTLayer &&
				!m_GIS_CurrentFCTViewLayer.ITSCLayer &&
				!m_GIS_CurrentFCTViewLayer.SIMLayer)
			{
				return FALSE;
			}

			if(stEquipInfo.strCategory.CompareNoCase("VMS")==0)
			{
				if(!m_GIS_CurrentFCTViewLayer.VMSLayer)//VMS layer
				{
					return FALSE;
				}
				break;
			}

			if(stEquipInfo.strCategory.CompareNoCase("LUS")==0)
			{
				if(!m_GIS_CurrentFCTViewLayer.LUSLayer)//LUS layer
				{
					return FALSE;
				}
				break;
			}

			if(stEquipInfo.strCategory.CompareNoCase("CAM")==0)
			{
				if(!m_GIS_CurrentFCTViewLayer.CAMLayer)//CAM layer
				{
					return FALSE;
				}
				break;
			}

			if(strTemp.CompareNoCase("FCTJFNG") == 0 ||
				strTemp.CompareNoCase("FCTJFN") == 0)
			{
				if(!m_GIS_CurrentFCTViewLayer.VENTLayer)//Jet Fan layer
				{
					return FALSE;
				}
				break;
			}

			if(strTemp.CompareNoCase("FCTAMS") == 0 ||
				strTemp.CompareNoCase("FCTTLS") == 0)
			{
				if(!m_GIS_CurrentFCTViewLayer.LIGHTLayer)//TLS and AMS
				{
					return FALSE;
				}
				break;
			}
		}
		else{
			return false;
		}
		break;

	case TUNNEL_VIEW:
		if (sChannel== "FCT_Channel") {
			 return FALSE ;
		}

        if (sChannel== "PMCS" || sChannel== "RT" ) {
		 if (sChannel== "PMCS") {
			 return FALSE ;
		 }

			if (m_GIS_CurrentTunnelViewLayer.LusLayer)
				if (strTemp.CompareNoCase("LUS") == 0) {
					bTunnelView=true;
					log.InsertLog(_T("CSvrConnectedSock::SendRequestEqtRefresh"), _T(" Will Send GIS Refresh : "),_T(sEquipID));
				}

			if (m_GIS_CurrentTunnelViewLayer.VmsLayer)
			    if (strTemp.CompareNoCase("TED") == 0 ||
					strTemp.CompareNoCase("TMD") == 0 ||
					strTemp.CompareNoCase("TTD") == 0
					) {
				    if(pApp->pMiscHandling->isEMASTunnelVMSEqt(sEquipID))
					{
				       bTunnelView=true;
                       log.InsertLog(_T("CSvrConnectedSock::SendRequestEqtRefresh"), _T(" Tunnel VMS Refresh Event Send to GIS : "),_T(sEquipID));
					}
				}

            if (m_GIS_CurrentTunnelViewLayer.CameraLayer)
				 if (strTemp.CompareNoCase("DET") == 0 ||
					 strTemp.CompareNoCase("PTZ") == 0 ||
					 strTemp.CompareNoCase("WEB") == 0 ) bTunnelView=true;

		    if (m_GIS_CurrentTunnelViewLayer.PumpsLayer)
				if (strTemp.CompareNoCase("TMP") == 0) bTunnelView=true;

	        if (m_GIS_CurrentTunnelViewLayer.VentilationLayer)
				if (strTemp.CompareNoCase("TBF") == 0)  bTunnelView=true;

            if (m_GIS_CurrentTunnelViewLayer.LightingLayer)
				if (strTemp.CompareNoCase("BSW") == 0)  bTunnelView=true;

            if (m_GIS_CurrentTunnelViewLayer.EpowerLayer)
				if (strTemp.CompareNoCase("GEN") == 0)  bTunnelView=true;;

           if (!bTunnelView) return FALSE;

		}
		break;

	 case KPE_TUNNEL_VIEW:
		 if (sChannel== "KPE_Channel" ) {
			if (m_GIS_CurrentKPETunnelViewLayer.LusLayer)
				if (strTemp.CompareNoCase("KPELUS") == 0) bKPETunnelView =true;

			if (m_GIS_CurrentKPETunnelViewLayer.TdsLayer)
			    if (strTemp.CompareNoCase("AVMS") == 0 ||
					strTemp.CompareNoCase("EVMS") == 0 ||
					strTemp.CompareNoCase("VMS") == 0  ||
					strTemp.CompareNoCase("TID") == 0  ||
					strTemp.CompareNoCase("VSL") == 0

					) bKPETunnelView =true;

            if (m_GIS_CurrentKPETunnelViewLayer.AidcLayer)
				 if (strTemp.CompareNoCase("AIDC") == 0 ) bKPETunnelView =true;

		    if (m_GIS_CurrentKPETunnelViewLayer.CctcLayer)
				if (strTemp.CompareNoCase("CCTC") == 0) bKPETunnelView =true;

	        if (m_GIS_CurrentKPETunnelViewLayer.TledLayer)
				if (strTemp.CompareNoCase("TLED") == 0)  bKPETunnelView =true;

            if (m_GIS_CurrentKPETunnelViewLayer.BarrierLayer)
				if (strTemp.CompareNoCase("BAR") == 0 || strTemp.CompareNoCase("TFS") == 0)  bKPETunnelView =true;
		}
		else {
			return FALSE;
		}

		 if (!bKPETunnelView)
		   {
			   return FALSE;
		   }
		break;

	case PMCS_VIEW:
		if (sChannel== "PMCS" || sChannel== "RT" ) {
		if (stEquipInfo.strCategory != "PMCS")
			return FALSE;

		switch (GetPMCSViewLayer())
		{
		case PMCS_FIRE_VIEW:
			if (strTemp.CompareNoCase("BRE") != 0 &&
                strTemp.CompareNoCase("PDO") != 0 &&
				strTemp.CompareNoCase("STA") != 0 &&
                strTemp.CompareNoCase("VDO") != 0 &&
				strTemp.CompareNoCase("NFA") != 0 &&
				strTemp.CompareNoCase("PFA") != 0 &&
				strTemp.CompareNoCase("FIR") != 0
				) return FALSE;
			break;
		case PMCS_VENTILATIION_VIEW:
			if (strTemp.CompareNoCase("JFA") != 0 &&
                strTemp.CompareNoCase("TSF") != 0 &&
				strTemp.CompareNoCase("TBF") != 0 &&
                strTemp.CompareNoCase("VIS") != 0 &&
				strTemp.CompareNoCase("ANE") != 0 &&
				strTemp.CompareNoCase("COT") != 0 &&
				strTemp.CompareNoCase("COE") != 0
				) return FALSE;
			break;
        case PMCS_DRAINAGE_VIEW:
			if (strTemp.CompareNoCase("TMP") != 0 &&
                strTemp.CompareNoCase("TMS") != 0 &&
				strTemp.CompareNoCase("DWP") != 0 &&
                strTemp.CompareNoCase("DWS") != 0 &&
				strTemp.CompareNoCase("CLP") != 0 &&
				strTemp.CompareNoCase("CLS") != 0
				) return FALSE;
			break;
		case PMCS_LIGHTING_VIEW:
			if (strTemp.CompareNoCase("PHO") != 0 &&
                strTemp.CompareNoCase("BSW") != 0 &&
				strTemp.CompareNoCase("BLG") != 0 &&
                strTemp.CompareNoCase("LLN") != 0 &&
				strTemp.CompareNoCase("LLS") != 0 &&
				strTemp.CompareNoCase("LSW") != 0
				) return FALSE;
			break;
		case PMCS_AIRCON_VIEW:
			if (strTemp.CompareNoCase("AIR") != 0 &&
                strTemp.CompareNoCase("RTP") != 0
				) return FALSE;
			break;
		case PMCS_POWER_VIEW:
			if (strTemp.CompareNoCase("LMO") != 0 &&
                strTemp.CompareNoCase("GEN") != 0 &&
				strTemp.CompareNoCase("HIP") != 0 &&
				strTemp.CompareNoCase("HVB") != 0 &&
                strTemp.CompareNoCase("HVO") != 0 &&
				strTemp.CompareNoCase("HVF") != 0 &&
				strTemp.CompareNoCase("LMI") != 0 &&
				strTemp.CompareNoCase("UVR") != 0 &&
				strTemp.CompareNoCase("HVM") != 0 &&
				strTemp.CompareNoCase("ATS") != 0 &&
				strTemp.CompareNoCase("MTS") != 0 &&
				strTemp.CompareNoCase("EPO") != 0 &&
				strTemp.CompareNoCase("UPS") != 0 &&
				strTemp.CompareNoCase("UNB") != 0 &&
				strTemp.CompareNoCase("UMB") != 0 &&
				strTemp.CompareNoCase("UPV") != 0 &&
				strTemp.CompareNoCase("EPU") != 0 &&
				strTemp.CompareNoCase("BCP") != 0 &&
				strTemp.CompareNoCase("HIO") != 0 &&
				strTemp.CompareNoCase("HIV") != 0 &&
				strTemp.CompareNoCase("HIC") != 0 &&
				strTemp.CompareNoCase("FPE") != 0 &&
				strTemp.CompareNoCase("FPP") != 0 &&
				strTemp.CompareNoCase("LPA") != 0
				) return FALSE;

			break;
			}
		}
		else {
			return FALSE;
		}

		break;

	case SYSTEM_VIEW:						 

		GisProtocol::SendGisSystemRefresh stSendGisJeyeRefresh;
		GisProtocol::SendGisSystemRefresh stSendGisFCTRefresh;

		switch (GetSYSViewLayer())
		{
		 case SYS_SYSTEM_VIEW:
		 case SYS_EMAS_VIEW:
			 return false;
			 break;

		 case SYS_FCT_VIEW:

		  if (sChannel.CompareNoCase ("FCT_Channel")!=0)
			  return FALSE;

	           stSendGisFCTRefresh.sEqtID = sEquipID;
			   stSendGisFCTRefresh.sNode = stSendGisEqtRefresh.sNode;
	           stSendGisFCTRefresh.sType = "FCT";

			   if (pFrame->m_pConnectedSock !=NULL){
				pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisFCTRefresh);
				return false;
			   }
			   ////////////////////////////////////////////////////////////////////

			break;

		 case SYS_JEYE_VIEW:
            pos=sEquipID.Find("_");
           if ( pos < 0 ) 	return FALSE;

		   if (sEquipID.Left(pos) != "JE") 	return FALSE;

		     jeye_cam =sEquipID.Find("JE_CAM");
			 jeye_enu =sEquipID.Find("JE_ENU");
            if (jeye_cam >= 0 || jeye_enu >=0)  	return FALSE;

	           stSendGisJeyeRefresh.sEqtID = sEquipID;

			   if ((sEquipID.CompareNoCase("JE_RSW_01") ==0) || (sEquipID.CompareNoCase("JE_CONC_01") ==0) || (sEquipID.CompareNoCase("JE_NSW_01") ==0))
	              stSendGisJeyeRefresh.sNode.Format("%d",0);
               else
                  stSendGisJeyeRefresh.sNode.Format("%d",1);

	           stSendGisJeyeRefresh.sType = "JEYE";

	        if (pFrame->m_pConnectedSock !=NULL)
	    	pFrame->m_pConnectedSock->SendSystemRefresh(stSendGisJeyeRefresh);
			return false;
			break;
		}
		break;
	}
*/
	stSendGisBody.sItem[0]	= stEquipInfo.strCategory;
	stSendGisBody.sItem[1]	= stEquipInfo.strClassID;
	stSendGisBody.sItem[2]	= sEquipID;

	for(i=0; i<SEND_EQ_POS_ITEMS; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "EQ";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "FSH";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
        int nError = GetLastError();

    	CString sLength;
    	log.InsertGisCommandLog("Msg: ", sBuffer);
    	sLength.Format("%d", iLen);
    	log.InsertGisCommandLog("Length:", sLength);

		SocketError(_T("SendRequestEqtRefresh"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

/*
	Notify GIS to Refresh the screen
*/

BOOL CSvrConnectedSock::SendRefreshGIS()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;
	CGlobeVar::ST_CLASSIFY		stEquipInfo;

	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "FH";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "SCN";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendRefreshGIS"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

/*
	 Notify GIS to refresh Map to reflect Speed and LOS
*/

BOOL CSvrConnectedSock::SendSpeedLosRefresh()
{
	log.Message("CSvrConnectedSock::SendSpeedLosRefresh()", "Start");
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;
	CGlobeVar::ST_CLASSIFY		stEquipInfo;

	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "FH";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "FSL";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendSpeedLosRefresh"), nError);
		log.Message("CSvrConnectedSock::SendSpeedLosRefresh()", "Ends with error");
		return FALSE;
	}

	else
	{
		log.Message("CSvrConnectedSock::SendSpeedLosRefresh()", "Ends normally");
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendSystemRefresh(GisProtocol::SendGisSystemRefresh stSendGisSystemRefresh)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;
	CGlobeVar::ST_CLASSIFY		stEquipInfo;

	stSendGisBody.sItem[0] = stSendGisSystemRefresh.sType;
	stSendGisBody.sItem[1] = stSendGisSystemRefresh.sNode;
	stSendGisBody.sItem[2] = stSendGisSystemRefresh.sEqtID;

	// here filter the incoming refresh message
	switch(GetCurrentView())
	{
	case OPEN_VIEW:
	case TUNNEL_VIEW:
	case PMCS_VIEW:
    case FCT_VIEW:
	case KPE_TUNNEL_VIEW:
		return FALSE;
		break;
	case SYSTEM_VIEW:						  // filter all the messages
		break;
	}

	for(i=0; i<SEND_EQ_POS_ITEMS; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "FH";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "FHE";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendSystemRefresh"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}
// ------------------------------------------------------------------------- //
//				   Functions for Sending Technical Alarm/Alert
// ------------------------------------------------------------------------- //
BOOL CSvrConnectedSock::SendTechnicalAlarmPos(CString its_id,  GisProtocol::SendGisTAlarmPos stSendGisTAlarmPos)
{
	log.TraceFormat("CSvrConnectedSock::SendTechnicalAlarmPos", "start. ITS Id - [%s], EqtType - [%s], EqtId - [%s]", its_id, stSendGisTAlarmPos.sEqtType, stSendGisTAlarmPos.sEqtID);
	int		i, iLen = 0, iReturn,pos,jeye_cam,jeye_enu;

	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;
	CString	sEquipID;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;
	CGlobeVar::ST_CLASSIFY		stEquipInfo;

	sEquipID = stSendGisTAlarmPos.sEqtID;

	CString strTemp;
	if (its_id == "EA")
	{
		strTemp = "EA" + EquipIdParser::GetEaEquipType(sEquipID);
	}
	else if (its_id == "PGS")
	{
		strTemp = "PGS" + EquipIdParser::GetPgsEquipType(sEquipID);
	}
	else
	{
		strTemp = sEquipID.Left(5);
		strTemp = strTemp.Right(3);

		//WangDa modified to fix bug for TT172
		int node_post = its_id.Find("_");
		if ( node_post >= 0 
			&& strTemp.CompareNoCase(_T("CLP"))!=0
			&& strTemp.CompareNoCase(_T("COE"))!=0
			&& strTemp.CompareNoCase(_T("COT"))!=0
			&& strTemp.CompareNoCase(_T("DWP"))!=0
			&& strTemp.CompareNoCase(_T("NFA"))!=0
			&& strTemp.CompareNoCase(_T("NIO"))!=0
			&& strTemp.CompareNoCase(_T("PFA"))!=0
			&& strTemp.CompareNoCase(_T("TMP"))!=0
			&& strTemp.CompareNoCase(_T("VIS"))!=0
			)
		{
			strTemp = strTemp+"N";
		}

		if (strTemp.CompareNoCase(_T("MAP")) == 0){			//WangDa added to fix bug for TT172
			strTemp = strTemp+"N";
		}
	}

	////////////////////////////////
	/// No Technical alarm from KPE .only for CCTC view GIS

	if (its_id == "KPE") {
		pos=sEquipID.Find("_");
		if ( pos >= 0 )
			if (sEquipID.Left(pos) =="CCTC") strTemp= "KPE_CCTC";
	}
	/////////////////////////////////////////

	if (its_id == "JEYE") {
		pos=strTemp.Find("_");
		if ( pos >= 0 ) {
			pos=sEquipID.Find("_");
			if (sEquipID.Left(pos) == "JE") {
				jeye_cam =sEquipID.Find("JE_CAM");
				jeye_enu =sEquipID.Find("JE_ENU");
				if (jeye_cam < 0 && jeye_enu <0)  	return FALSE;

				strTemp= "JE";
				sEquipID.Replace("JE_ENU","JE_CAM");
			}
		}
	}

	if (its_id == "FCT") {
		pos=strTemp.Find("_");
		if ( pos >= 0 ) {
			pos=sEquipID.Find("_");

			strTemp = "FCT" + sEquipID.Left(pos);
		}
	}
	
	/*Wang Da added for WVT version*/

	if (its_id == "WVT")
	{
		pos = strTemp.Find("_");
		if (pos >=0 ){
			pos = sEquipID.Find("_");
			strTemp = "WSV" + sEquipID.Left(pos);    //Socket messsage structure remains the same for WVT version
		}
	}

	/*Zhenbiao added for SGT version*/
	
	if (its_id == "SGT")
	{
		pos = strTemp.Find("_");
		if (pos >=0 ){
			pos = sEquipID.Find("_");
			strTemp = "SGT" + sEquipID.Left(pos);    //Socket messsage structure remains the same for SGT version
		}
	}

	/* ver ERS */
	if (its_id == "ERS") {
		strTemp = "ERS";
	}

	stEquipInfo = pFrame->m_Globe.RetrieveCategory(strTemp);

	if (stEquipInfo.strCategory == "NULL"
			&& stEquipInfo.strClassID == "NULL"
	   )
	{
		log.InsertGisCommandLog("CSvrConnectedSock::SendTechnicalAlarmPos", "end. Category not found for" + strTemp);
		return FALSE;
	}
	else
	{
		log.TraceFormat("CSvrConnectedSock::SendTechnicalAlarmPos", "Category - [%s], ClassId - [%s]", stEquipInfo.strCategory, stEquipInfo.strClassID);
	}

	if (stSendGisTAlarmPos.sEqtType == "_JCM") stEquipInfo.strClassID = "JCM";

	stSendGisBody.sItem[0]	= stEquipInfo.strCategory;
	stSendGisBody.sItem[1]	= stEquipInfo.strClassID;
	stSendGisBody.sItem[2]	= sEquipID;

	for(i=0; i<SEND_EQ_POS_ITEMS; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "TE";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "POS";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	CString sLength;
	log.InsertGisCommandLog("Msg: ", sBuffer);
	sLength.Format("%d", iLen);
	log.InsertGisCommandLog("Length:", sLength);
	iReturn = SafeSend(sBuffer, iLen);

	log.TraceFormat("CSvrConnectedSock::SendTechnicalAlarmPos", "end. Return - [%d]", iReturn);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendTechnicalAlarmPos"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendTechnicalAlertPos(GisProtocol::SendGisTAlertPos stSendGisTAlertPos)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0]	= stSendGisTAlertPos.sEqtType;
	stSendGisBody.sItem[1]	= stSendGisTAlertPos.sEqtID;

	for(i=0; i<stSendGisTAlertPos.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "TR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "POS";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendTechnicalAlertPos"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::RefreshTrafficAlertPos(GisProtocol::SendGisTAlertPos stSendGisTAlertPos)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	/////// Only send out msg when the Traffic Alert Layer open  11/09/2005

	 if (!m_GIS_CurrentOpenViewLayer.TAlertLayer) return FALSE;

	//////////////////////////////////////////////////////////////////

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0]	= stSendGisTAlertPos.sEqtType;
	stSendGisBody.sItem[1]	= stSendGisTAlertPos.sEqtID;

	for(i=0; i<stSendGisTAlertPos.iTotalItems; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "TR";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "FSH";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();
	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("RefreshTrafficAlertPos"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}
void CSvrConnectedSock::FillElsDlg1EndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	//	if ((pElsAllView->eElsType >=ELS_Art_Accident) &&( pElsAllView->eElsType<ELS_Tunnel_Accident)) // Arterial road
	if (strType.CompareNoCase("AEP") == 0)
	{
		FillArterialEndPoint(pElsAllView, strType, pSendGisIrAck);
	}
	
	if (strType.CompareNoCase("EEP") == 0)
	{
		FillExpresswayEndPoint(pElsAllView, strType, pSendGisIrAck);
	}
	
	if (strType.CompareNoCase("TEP") == 0)
	{
		FillTunnelEndPoint(pElsAllView, strType, pSendGisIrAck);
	}
	
	if (strType.CompareNoCase("CEP") == 0)
	{
		FillEAEndPoint(pElsAllView, strType, pSendGisIrAck);
	}
}

//*YL*--------------------------------------------------------------------------------------
// ------------------------------------------------------------------------- //
//				   Functions for Sending LUS Selection Request
// ------------------------------------------------------------------------- //
BOOL CSvrConnectedSock::SendRequestLUSRange()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sHead;

	GisProtocol::SendGisHead	stSendGisHead;

	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "LS";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "RGE";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendRequestLUSRange"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendCancelLusSel()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sHead;

	GisProtocol::SendGisHead	stSendGisHead;

	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "LS";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "CLR";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendCancelLusSel"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

BOOL CSvrConnectedSock::SendRequestLUSSelection()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sHead;

	GisProtocol::SendGisHead	stSendGisHead;

	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "LS";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "SEL";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendRequestLUSSelection"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

// ------------------------------------------------------------------------- //
//				   Functions for Sending Simulation Request
// ------------------------------------------------------------------------- //
BOOL CSvrConnectedSock::SendRequestSimulation(CString sType, GisProtocol::SendGisSimulation stSendGisSimulation)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	for (i=0; i<stSendGisSimulation.iTotalItems; i++) {
		stSendGisBody.sItem[i] = stSendGisSimulation.sEqtID[i] + "|" + stSendGisSimulation.sEqtCmd[i];
	}

	sBody += "|";
	if (stSendGisSimulation.iTotalItems > 0)
		sBody += stSendGisBody.sItem[0];
	for (i=1; i<stSendGisSimulation.iTotalItems; i++) {
		sBody += "^";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "SM";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	////// SIM for CTE Tunnel , FCT for Fort Canning Tunnel
	stSendGisHead.sSubType	= sType;

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';
	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendRequestSimulation"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

// ------------------------------------------------------------------------- //
//				   Functions for Filling in Data Structures
// ------------------------------------------------------------------------- //
CString CSvrConnectedSock::GetTimeStamp()
{
	CString sTimeStamp;
	CTime t = CTime::GetCurrentTime();

	sTimeStamp = t.Format("%d%m%y%H%M%S");
	return sTimeStamp;
}

void CSvrConnectedSock::FillElsDlg1StartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	if (strType.CompareNoCase("ASP") == 0)
	{
		FillArterialStartPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("ESP") == 0)
	{
		FillExpresswayStartPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("TSP") == 0)
	{
		FillTunnelStartPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("CSP") == 0)
	{
		FillEAStartPoint(pElsAllView, strType, pSendGisIrAck);
	}
}

void CSvrConnectedSock::FillElsDlg3CongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	// If the Congestion Status is disabled, then return without filling anything
	/*if (pElsAllView->GetCurCongestionStatus() == false)
	{
		pSendGisIrAck->sIrType = "NUL";
		return;
	}*/

	if (strType.CompareNoCase("ECE") == 0)
	{
		FillExpresswayCongestionEndPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("TCE") == 0)
	{
		FillTunnelCongestionEndPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("ACE") == 0)
	{
		FillArterialCongestionEndPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("CCE") == 0)
	{
		FillEACongestionEndPoint(pElsAllView, strType, pSendGisIrAck);
	}

	if (strType.CompareNoCase("JCE") == 0)
	{
		FillJunctionCongestionEndPoint(pElsAllView, strType, pSendGisIrAck);
	}
}

CString CSvrConnectedSock::GetDirectionDesc(CString sDirection, CString sRoadName)
{
	CString tDirDesc;
	if (sRoadName.CompareNoCase("CTE Tunnel") == 0)
	{
		sRoadName = "CTE";
	}
	for (int i=0; i<pApp->pIRHandling->IrDirBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrDirBuffer[i].DIR_ID == atoi(sDirection) &&
			pApp->pIRHandling->IrDirBuffer[i].EWAY_NAME == sRoadName)
		{
			tDirDesc = pApp->pIRHandling->IrDirBuffer[i].DIR_DESC;
			break;
		}
	}

	return tDirDesc;
}

void CSvrConnectedSock::FillArterialEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
		CElsArterialBaseDlg *currentWnd = &(pElsAllView->m_ElsArterialBaseDlg);

		CString sIRStatus = currentWnd->GetCurrentIRStatus();
		/*
		If the IR status is already over, shall not allow any further change except Comments
		*/

		if ( sIRStatus.CompareNoCase("Over")== 0 )
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "IR status already 'Over', cannot Send end point any more.";
			Dlg.m_sTitle = "IW Error";
			Dlg.DoModal();

			pSendGisIrAck->sIrType = "NUL"; /* Invalid point */
			return;
		}

		//	if ((pFrame->m_Globe.stGisIrAsp.sRoadName) == (pFrame->m_Globe.stGisIrAep.sRoadName))
		if (currentWnd->stIrRec.ROAD_NAME == (pFrame->m_Globe.stGisIrAep.sRoadName))
		{
			//////////////////////////////////////////////////////////////
            CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
			if (pParent == NULL) return ;
            //////////////////////////////////////////////////////////////

			/* Modified 12.09 */
			if( (currentWnd->stIrRec.sEndPointX == currentWnd->stIrRec.sStartPointX)
				&& (currentWnd->stIrRec.sEndPointY == currentWnd->stIrRec.sStartPointY)
				)
			{
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
			}

			else
			{
				pSendGisIrAck->sPreX = currentWnd->stIrRec.sEndPointX;
				pSendGisIrAck->sPreY = currentWnd->stIrRec.sEndPointY;
			}
			currentWnd->stIrRec.sEndPointX = pFrame->m_Globe.stGisIrAep.sEndX;
			currentWnd->stIrRec.sEndPointY = pFrame->m_Globe.stGisIrAep.sEndY;
			currentWnd->stIrRec.END_X_COOR = atof(pFrame->m_Globe.stGisIrAep.sEndX);
			currentWnd->stIrRec.END_Y_COOR = atof(pFrame->m_Globe.stGisIrAep.sEndY);

			currentWnd->stIrRec.UP_LINK_ID = atol(pFrame->m_Globe.stGisIrAep.sLinkID);
			currentWnd->stIrRec.UP_NODE_ID = atol(pFrame->m_Globe.stGisIrAep.sUpNodeID);

			pParent->m_pElsDlg3.stIrRec.sConStartPointX=pFrame->m_Globe.stGisIrAep.sEndX ;
			pParent->m_pElsDlg3.stIrRec.sConStartPointY=pFrame->m_Globe.stGisIrAep.sEndY ;
			pParent->m_pElsDlg3.SetCongestionStartPoint();

			pSendGisIrAck->sNewX = currentWnd->stIrRec.sEndPointX;
			pSendGisIrAck->sNewY = currentWnd->stIrRec.sEndPointY;
		}

		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Please select the same way.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrAep.sEndX;
			pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrAep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
}

void CSvrConnectedSock::FillExpresswayEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CWnd *pCurrentControl=pElsAllView->focusControl;
	if(pCurrentControl == NULL)
	{
		return;
	}

	HWND handle1 = pCurrentControl->m_hWnd;
	CElsExpressBaseDlg *currentWnd = &(pElsAllView->m_ElsExpressBaseDlg);
	HWND handle2 = currentWnd->m_EndPoint.m_hWnd;

	if(handle1 != handle2)
	{
		return;
	}

	CString sIRStatus = currentWnd->GetCurrentIRStatus();

	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */
		pSendGisIrAck->sPreX = "-1"; /* Invalid point */
		pSendGisIrAck->sPreY = "-1"; /* Invalid point */

		return;
	}

	//	if (currentWnd->stIrRec.ROAD_NAME == (pFrame->m_Globe.stGisIrEep.sRoadName))
	if (VerifyRoadName(currentWnd->stIrRec.ROAD_NAME,pFrame->m_Globe.stGisIrEep.sRoadName))
	{
		double dEndKM = atof(pFrame->m_Globe.stGisIrEep.sEndKM);
		//	double dStartKM = atof(pFrame->m_Globe.stGisIrEsp.sStartKM);
		double dStartKM = currentWnd->stIrRec.DN_POINT;

		// determine direction
		int nDir = atoi(pFrame->m_Globe.stGisIrEep.sDirection);
		//	int nStartPointDir = atoi(pFrame->m_Globe.stGisIrEsp.sDirection);
		int nStartPointDir = currentWnd->stIrRec.DIR;
		if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
		{
			if (((nDir == 1)&&(dStartKM >= dEndKM)) || ((nDir == 2)&& (dStartKM <= dEndKM)))
			{
				/* Modified 12.09 */
				if( (currentWnd->stIrRec.sEndPointX == currentWnd->stIrRec.sStartPointX)
					&& (currentWnd->stIrRec.sEndPointY == currentWnd->stIrRec.sStartPointY)
					)
				{
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
				}

				else
				{
					pSendGisIrAck->sPreX = currentWnd->stIrRec.sEndPointX;
					pSendGisIrAck->sPreY = currentWnd->stIrRec.sEndPointY;
				}

				//	currentWnd->stIrRec.sEndPointX = pFrame->m_Globe.stGisIrEep.sEndX;
				//	currentWnd->stIrRec.sEndPointY = pFrame->m_Globe.stGisIrEep.sEndY;

				double EndKm = atof(pFrame->m_Globe.stGisIrEep.sEndKM);
				CString tempEndKM;
				tempEndKM.Format("%3.2f", EndKm);
				currentWnd->m_EndPoint.SetWindowText(tempEndKM);

				currentWnd->stIrRec.sEndPointX = pFrame->m_Globe.stGisIrEep.sEndX;
				currentWnd->stIrRec.sEndPointY = pFrame->m_Globe.stGisIrEep.sEndY;
				currentWnd->stIrRec.END_X_COOR = atof(pFrame->m_Globe.stGisIrEep.sEndX);
				currentWnd->stIrRec.END_Y_COOR = atof(pFrame->m_Globe.stGisIrEep.sEndY);

				currentWnd->stIrRec.UP_LINK_ID = atol(pFrame->m_Globe.stGisIrEep.sLinkID);
				currentWnd->stIrRec.UP_POINT   = atof(pFrame->m_Globe.stGisIrEep.sEndKM);

				CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
				pParent->m_pElsDlg3.stIrRec.sConStartPointKm=pFrame->m_Globe.stGisIrEep.sEndKM;
				pParent->m_pElsDlg3.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrEep.sRoadName;
				pParent->m_pElsDlg3.SetCongestionStartPoint();

				pSendGisIrAck->sNewX = currentWnd->stIrRec.sEndPointX;
				pSendGisIrAck->sNewY = currentWnd->stIrRec.sEndPointY;
			}

			else
			{
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "Kilometer mark is not correct, please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
				pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrEep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}

		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Wrong direction, please re-select the end point.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}

	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
		pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrEep.sEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
		return;
	}
}

void CSvrConnectedSock::FillEAEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CWnd *pCurrentControl=pElsAllView->focusControl;
/*	if(pCurrentControl == NULL)
	{
		AfxMessageBox("Cannot retrieve focused control");
		return;
	}*/

	HWND handle1 = pCurrentControl->m_hWnd;
	CElsExpressBaseDlg *currentWnd = &(pElsAllView->m_ElsExpressBaseDlg);
	HWND handle2 = currentWnd->m_EndPoint.m_hWnd;

	if(handle1 != handle2)
	{
		AfxMessageBox("End point edit box is not focused");
		return;
	}

	CString sIRStatus = currentWnd->GetCurrentIRStatus();

	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */
		pSendGisIrAck->sPreX = "-1"; /* Invalid point */
		pSendGisIrAck->sPreY = "-1"; /* Invalid point */

		return;
	}

	//	if (currentWnd->stIrRec.ROAD_NAME == (pFrame->m_Globe.stGisIrEep.sRoadName))
	if (VerifyEaRoadName(currentWnd->stIrRec.ROAD_NAME, 
				currentWnd->stIrRec.DN_POINT,
			   	currentWnd->stIrRec.DIR,
			   	pFrame->m_Globe.stGisIrCep.sRoadName,
			   	(float)atof(pFrame->m_Globe.stGisIrCep.sEndKM),
			   	atoi(pFrame->m_Globe.stGisIrCep.sDirection)))
	{
		double dEndKM = atof(pFrame->m_Globe.stGisIrCep.sEndKM);
		//	double dStartKM = atof(pFrame->m_Globe.stGisIrEsp.sStartKM);
		double dStartKM = currentWnd->stIrRec.DN_POINT;

		// determine direction
		int nDir = atoi(pFrame->m_Globe.stGisIrCep.sDirection);
		//	int nStartPointDir = atoi(pFrame->m_Globe.stGisIrEsp.sDirection);
		int nStartPointDir = currentWnd->stIrRec.DIR;
		if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
		{
			if (((nDir == 1)&&(dStartKM >= dEndKM)) || ((nDir == 2)&& (dStartKM <= dEndKM)))
			{
				/* Modified 12.09 */
				if( (currentWnd->stIrRec.sEndPointX == currentWnd->stIrRec.sStartPointX)
					&& (currentWnd->stIrRec.sEndPointY == currentWnd->stIrRec.sStartPointY)
					)
				{
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
				}

				else
				{
					pSendGisIrAck->sPreX = currentWnd->stIrRec.sEndPointX;
					pSendGisIrAck->sPreY = currentWnd->stIrRec.sEndPointY;
				}

				//	currentWnd->stIrRec.sEndPointX = pFrame->m_Globe.stGisIrCep.sEndX;
				//	currentWnd->stIrRec.sEndPointY = pFrame->m_Globe.stGisIrCep.sEndY;

				double EndKm = atof(pFrame->m_Globe.stGisIrCep.sEndKM);
				CString tempEndKM;
				tempEndKM.Format("%3.2f", EndKm);
				currentWnd->m_EndPoint.SetWindowText(tempEndKM);

				currentWnd->stIrRec.sEndPointX = pFrame->m_Globe.stGisIrCep.sEndX;
				currentWnd->stIrRec.sEndPointY = pFrame->m_Globe.stGisIrCep.sEndY;
				currentWnd->stIrRec.END_X_COOR = atof(pFrame->m_Globe.stGisIrCep.sEndX);
				currentWnd->stIrRec.END_Y_COOR = atof(pFrame->m_Globe.stGisIrCep.sEndY);

				currentWnd->stIrRec.UP_POINT        = atof(pFrame->m_Globe.stGisIrCep.sEndKM);
				currentWnd->stIrRec.UP_LINK_ID      = atol(pFrame->m_Globe.stGisIrCep.sLinkID);
				currentWnd->stIrRec.UP_NODE_ID      = atol(pFrame->m_Globe.stGisIrCep.sUpNodeId);
				currentWnd->stIrRec.UP_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrCep.sDownSiteId);
				currentWnd->stIrRec.UP_NODE_DESC    = pFrame->m_Globe.stGisIrCep.sDownNodeDesc;
				currentWnd->stIrRec.DIST_TO_UPNODE  = atol(pFrame->m_Globe.stGisIrCsp.sDistUpNode);

				CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
				pParent->m_pElsDlg3.stIrRec.sConStartPointKm=pFrame->m_Globe.stGisIrCep.sEndKM;
				//	pParent->m_pElsDlg3.stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrCep.sDirection);
				pParent->m_pElsDlg3.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrCep.sRoadName;

				pParent->m_pElsDlg3.SetCongestionStartPoint();

				pSendGisIrAck->sNewX = currentWnd->stIrRec.sEndPointX;
				pSendGisIrAck->sNewY = currentWnd->stIrRec.sEndPointY;
			}
			else {
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "Kilometer mark is not correct, please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrCep.sEndX;
				pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrCep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}

		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Wrong direction, please re-select the end point.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrCep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrCep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}

	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
		pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrEep.sEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
		return;
	}
}
void CSvrConnectedSock::FillTunnelEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CWnd *pCurrentControl=pElsAllView->focusControl;
	if(pCurrentControl == NULL)
	{
		return;
	}

	HWND handle1 = pCurrentControl->m_hWnd;
	CElsExpressBaseDlg *currentWnd = &(pElsAllView->m_ElsExpressBaseDlg);
	HWND handle2 = currentWnd->m_EndPoint.m_hWnd;
	if(handle1 != handle2)
	{
/*
		pSendGisIrAck->sIrType = "NUL"; / * Invalid point * /
		pSendGisIrAck->sPreX = "-1";
		pSendGisIrAck->sPreY = "-1";
*/
		return;
	}

	CString sIRStatus = currentWnd->GetCurrentIRStatus();

	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

	if (VerifyRoadName(currentWnd->stIrRec.ROAD_NAME, pFrame->m_Globe.stGisIrTep.sRoadName))
	{
		double dEndKM = atof(pFrame->m_Globe.stGisIrTep.sEndKM);
		double dStartKM = currentWnd->stIrRec.DN_POINT;

		// determine direction

		int nDir = atoi(pFrame->m_Globe.stGisIrTep.sDirection);
		int nStartPointDir = currentWnd->stIrRec.DIR;
		if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
		{
			if (((nDir == 1)&&(dStartKM >= dEndKM)) || ((nDir == 2)&& (dStartKM <= dEndKM)))
			{
				/* Modified 12.09 */
				if( (currentWnd->stIrRec.sEndPointX == currentWnd->stIrRec.sStartPointX)
					&& (currentWnd->stIrRec.sEndPointY == currentWnd->stIrRec.sStartPointY)
					)
				{
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
				}

				else
				{
					pSendGisIrAck->sPreX = currentWnd->stIrRec.sEndPointX;
					pSendGisIrAck->sPreY = currentWnd->stIrRec.sEndPointY;
				}

				double EndKm = atof(pFrame->m_Globe.stGisIrTep.sEndKM);
				CString tempEndKM;
				tempEndKM.Format("%3.2f", EndKm);
				currentWnd->m_EndPoint.SetWindowText(tempEndKM);

				currentWnd->stIrRec.sEndPointX = pFrame->m_Globe.stGisIrTep.sEndX;
				currentWnd->stIrRec.sEndPointY = pFrame->m_Globe.stGisIrTep.sEndY;

				currentWnd->stIrRec.END_X_COOR = atof(pFrame->m_Globe.stGisIrTep.sEndX);
				currentWnd->stIrRec.END_Y_COOR = atof(pFrame->m_Globe.stGisIrTep.sEndY);
				currentWnd->stIrRec.UP_LINK_ID = atol(pFrame->m_Globe.stGisIrTep.sLinkID);
				currentWnd->stIrRec.UP_POINT   = atof(pFrame->m_Globe.stGisIrTep.sEndKM);

				CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
				pParent->m_pElsDlg3.stIrRec.sConStartPointKm=pFrame->m_Globe.stGisIrTep.sEndKM;
				//		pParent->m_pElsDlg3.stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrTep.sDirection);
				pParent->m_pElsDlg3.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrTep.sRoadName;

				pParent->m_pElsDlg3.SetCongestionStartPoint();

				pSendGisIrAck->sNewX = currentWnd->stIrRec.sEndPointX;
				pSendGisIrAck->sNewY = currentWnd->stIrRec.sEndPointY;
			}

			else
			{
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "Kilometer mark is not correct, please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrTep.sEndX;
				pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrTep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}

		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Wrong direction, please re-select the end point.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrTep.sEndX;
			pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrTep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}

	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
		pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
		return;
	}
}

void CSvrConnectedSock::FillArterialCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CString sIRStatus = pElsAllView->GetCurrentIRStatus();

	if ( sIRStatus.CompareNoCase("Over") == 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status is already 'Over', cannot Send congestion end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

	CEls3Dlg *currentWnd = &(pElsAllView->m_pElsDlg3);
	if ((pElsAllView->m_ElsArterialBaseDlg.stIrRec.ROAD_NAME) == (pFrame->m_Globe.stGisIrAce.sRoadName))
	{
		currentWnd->GetCongestionEndPtXY(pSendGisIrAck->sPreX, pSendGisIrAck->sPreY);

		// Fill in to the Monitor Tab buffer
		currentWnd->SetCongestionEndPtXY(pFrame->m_Globe.stGisIrAce.sConEndX, pFrame->m_Globe.stGisIrAce.sConEndY);
		currentWnd->SetCongestionEndPtBoxArterial();
		currentWnd->GetCongestionEndPtXY(pSendGisIrAck->sNewX, pSendGisIrAck->sNewY);
	}
	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name does not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrAce.sConEndX;
		pSendGisIrAck->sNewY = pFrame->m_Globe.stGisIrAce.sConEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
		return;
	}
}

void CSvrConnectedSock::FillExpresswayCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CEls3Dlg *currentWnd = &(pElsAllView->m_pElsDlg3);
	/*if (!currentWnd)
		return;

	if (!currentWnd->IsCongestionEndPtBoxFocused())
		return;*/

	CString sIRStatus = pElsAllView->GetCurrentIRStatus();
	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send congestion end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */
		return;
	}

	double dCongestionEndPoint = atof(pFrame->m_Globe.stGisIrEce.sConEndKM);
	double dEndKM  = atof(currentWnd->stIrRec.sConStartPointKm);//pFrame->m_Globe.stGisIrEep.sEndKM);
	CString road_name;
	road_name = pFrame->m_Globe.stGisIrEce.sRoadName;
	int nDir = atoi(pFrame->m_Globe.stGisIrEce.sDirection);

	int nStartPointDir = pElsAllView->m_ElsExpressBaseDlg.stIrRec.DIR;
	if (VerifyRoadName(pElsAllView->m_ElsExpressBaseDlg.stIrRec.ROAD_NAME, road_name))
	{
		if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
		{
			if( ( (nDir  == 1) &&(dCongestionEndPoint <= dEndKM) ) ||( (nDir  == 2) &&(dCongestionEndPoint >= dEndKM) ) )
			{
				currentWnd->GetCongestionEndPtXY(pSendGisIrAck->sPreX, pSendGisIrAck->sPreY);
				currentWnd->SetCongestionEndPtXY(pFrame->m_Globe.stGisIrEce.sConEndX, pFrame->m_Globe.stGisIrEce.sConEndY);

				double EndKM = atof(pFrame->m_Globe.stGisIrEce.sConEndKM);
				CString tempEndKM;
				tempEndKM.Format("%3.2f", EndKM);
				currentWnd->m_congestion_e_km.SetWindowText(tempEndKM);

				currentWnd->stIrRec.Q_END_POINT  = atof(pFrame->m_Globe.stGisIrEce.sConEndKM);
				currentWnd->stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrEce.sDirection);
				currentWnd->GetCongestionEndPtXY(pSendGisIrAck->sNewX, pSendGisIrAck->sNewY);
			}
			else
			{
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEce.sConEndX;
				pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrEce.sConEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "Kilometer mark is not correct, please re-select the congestion end point.";
				dlg.nType = 1;
				dlg.DoModal();
				return;
			}
		}

		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}

	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
		pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
		return;
	}
}

void CSvrConnectedSock::FillEACongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CEls3Dlg *currentWnd = &(pElsAllView->m_pElsDlg3);
/*	if (!currentWnd)
		return;

	if (!currentWnd->IsCongestionEndPtBoxFocused())
	{
		AfxMessageBox("Normal EA IR's Congestion end point edit box is not focused");
		return;
	}*/

	CString sIRStatus = pElsAllView->GetCurrentIRStatus();
	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send congestion end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */
		return;
	}

	double dCongestionEndPoint = atof(pFrame->m_Globe.stGisIrCce.sConEndKM);
	double dEndKM  = atof(currentWnd->stIrRec.sConStartPointKm);//pFrame->m_Globe.stGisIrEep.sEndKM);
	CString road_name;
	road_name = pFrame->m_Globe.stGisIrCce.sRoadName;
	int nDir = atoi(pFrame->m_Globe.stGisIrCce.sDirection);
	byte nLocCode = pElsAllView->m_ElsExpressBaseDlg.stIrRec.LCC;
	//	int nStartPointDir = currentWnd->stIrRec.DIR;
	int nStartPointDir = pElsAllView->m_ElsExpressBaseDlg.stIrRec.DIR;
	if (VerifyEaRoadName(currentWnd->stIrRec.ROAD_NAME, 
				pElsAllView->m_ElsExpressBaseDlg.stIrRec.DN_POINT,
			   	nStartPointDir,
			   	road_name,
			   	(float)dCongestionEndPoint,
			   	nDir)
		|| SkipRoadNameCheck(nLocCode))												//WangDa added to fix bug
	{
		if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
		{
			if(( (nDir  == 1) &&(dCongestionEndPoint <= dEndKM) ) ||( (nDir  == 2) &&(dCongestionEndPoint >= dEndKM)))
			{
				currentWnd->GetCongestionEndPtXY(pSendGisIrAck->sPreX, pSendGisIrAck->sPreY);

				currentWnd->SetCongestionEndPtXY(pFrame->m_Globe.stGisIrCce.sConEndX, pFrame->m_Globe.stGisIrCce.sConEndY);

				double EndKM = atof(pFrame->m_Globe.stGisIrCce.sConEndKM);
				CString tempEndKM;
				tempEndKM.Format("%3.2f", EndKM);
				currentWnd->m_congestion_e_km.SetWindowText(tempEndKM);

				currentWnd->stIrRec.Q_END_POINT  = atof(pFrame->m_Globe.stGisIrCce.sConEndKM);
				currentWnd->stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrCce.sDirection);
				currentWnd->GetCongestionEndPtXY(pSendGisIrAck->sNewX, pSendGisIrAck->sNewY);
			}
			else
			{
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrCce.sConEndX;
				pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrCce.sConEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "Kilometer mark is not correct, please re-select the congestion end point.";
				dlg.nType = 1;
				dlg.DoModal();
				return;
			}
		}
		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}
	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
		pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
		return;
	}
}

/************************************************************************/
/* WangDa added for fix bug                                             */
/************************************************************************/
bool CSvrConnectedSock::SkipRoadNameCheck(byte irLoc){
	if (irLoc == 6 					//EAC flyover
		||irLoc == 7 				//EAC underpass
		//||irLoc == 1				//EAC connecting road
		//||irLoc == 2				//EAC leading road
		||irLoc == 3				//EAC junction
		)
		return true;
	else
		return false;
}

void CSvrConnectedSock::FillJunctionCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CWnd *pCurrentControl = pElsAllView->focusControl;
	if(pCurrentControl == NULL)
	{
		AfxMessageBox("Cannot retrieve focused window");
		return;
	}
	HWND handle1 = pCurrentControl->m_hWnd;

	CEls3JunctionDlg *currentWnd = &(pElsAllView->m_pElsJunctionDlg3);
	HWND handleA = currentWnd->m_endPointA.m_hWnd;
	HWND handleB = currentWnd->m_endPointB.m_hWnd;
	HWND handleC = currentWnd->m_endPointC.m_hWnd;
	HWND handleD = currentWnd->m_endPointD.m_hWnd;

	if((handle1 != handleA) && (handle1 != handleB) && (handle1 != handleC) && (handle1 != handleD))
	{
		AfxMessageBox("Junction congestion end point edit box is not focused");
		return;
	}

	CString sIRStatus = pElsAllView->GetCurrentIRStatus();
	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send congestion end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */
		return;
	}

	double dCongestionEndPoint = atof(pFrame->m_Globe.stGisIrJce.sConEndKM);
	CString road_name;
	road_name = pFrame->m_Globe.stGisIrJce.sRoadName;
	int nDir = atoi(pFrame->m_Globe.stGisIrJce.sDirection);

	if (handle1 == handleA) {
		double dEndKM  = atof(currentWnd->GetConStartPointKm1());//pFrame->m_Globe.stGisIrEep.sEndKM);
		int nStartPointDir = currentWnd->GetDir1();
		if (VerifyRoadName(currentWnd->GetRoadName1(), road_name))
		{
			if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
			{
				if( ( (nDir  == 1) &&(dCongestionEndPoint <= dEndKM) ) ||( (nDir  == 2) &&(dCongestionEndPoint >= dEndKM) ) )
				{
					pSendGisIrAck->sPreX = currentWnd->GetConEndPoint1X();
					pSendGisIrAck->sPreY = currentWnd->GetConEndPoint1Y();

					currentWnd->SetIrRecEndPoint1(pFrame->m_Globe.stGisIrJce);

					pSendGisIrAck->sNewX = currentWnd->GetConEndPoint1X();
					pSendGisIrAck->sNewY = currentWnd->GetConEndPoint1Y();
				}
				else
				{
					pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrJce.sConEndX;
					pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrJce.sConEndY;
					pSendGisIrAck->sIrType = "NUL";
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
					IWErrorMsgDlg dlg;
					CString msg;
					msg.Format("Kilometer mark is not correct, please re-select the congestion end point. Direction = %d, End point = %0.2f, Cong end point = %0.2f", nDir, dEndKM, dCongestionEndPoint);
					dlg.m_sMsg = msg;
					dlg.nType = 1;
					dlg.DoModal();
					return;
				}
			}
			else
			{
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
				pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}
		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Road Name does not match: " + road_name;
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}
	if (handle1 == handleB) {
		double dEndKM  = atof(currentWnd->GetConStartPointKm2());//pFrame->m_Globe.stGisIrEep.sEndKM);
		int nStartPointDir = currentWnd->GetDir2();
		if (VerifyRoadName(currentWnd->GetRoadName2(), road_name))
		{
			if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
			{
				if( ( (nDir  == 1) &&(dCongestionEndPoint <= dEndKM) ) ||( (nDir  == 2) &&(dCongestionEndPoint >= dEndKM) ) )
				{
					pSendGisIrAck->sPreX = currentWnd->GetConEndPoint2X();
					pSendGisIrAck->sPreY = currentWnd->GetConEndPoint2Y();

					currentWnd->SetIrRecEndPoint2(pFrame->m_Globe.stGisIrJce);

					pSendGisIrAck->sNewX = currentWnd->GetConEndPoint2X();
					pSendGisIrAck->sNewY = currentWnd->GetConEndPoint2Y();
				}
				else
				{
					pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrJce.sConEndX;
					pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrJce.sConEndY;
					pSendGisIrAck->sIrType = "NUL";
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
					IWErrorMsgDlg dlg;
					CString msg;
					msg.Format("Kilometer mark is not correct, please re-select the congestion end point. Direction = %d, End point = %0.2f, Cong end point = %0.2f", nDir, dEndKM, dCongestionEndPoint);
					dlg.m_sMsg = msg;
					dlg.nType = 1;
					dlg.DoModal();
					return;
				}
			}
			else
			{
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
				pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}
		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}
	if (handle1 == handleC) {
		double dEndKM  = atof(currentWnd->GetConStartPointKm3());//pFrame->m_Globe.stGisIrEep.sEndKM);
		int nStartPointDir = currentWnd->GetDir3();
		if (VerifyRoadName(currentWnd->GetRoadName3(), road_name))
		{
			if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
			{
				if( ( (nDir  == 1) &&(dCongestionEndPoint <= dEndKM) ) ||( (nDir  == 2) &&(dCongestionEndPoint >= dEndKM) ) )
				{
					pSendGisIrAck->sPreX = currentWnd->GetConEndPoint3X();
					pSendGisIrAck->sPreY = currentWnd->GetConEndPoint3Y();

					currentWnd->SetIrRecEndPoint3(pFrame->m_Globe.stGisIrJce);

					pSendGisIrAck->sNewX = currentWnd->GetConEndPoint3X();
					pSendGisIrAck->sNewY = currentWnd->GetConEndPoint3Y();
				}
				else
				{
					pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrJce.sConEndX;
					pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrJce.sConEndY;
					pSendGisIrAck->sIrType = "NUL";
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
					IWErrorMsgDlg dlg;
					CString msg;
					msg.Format("Kilometer mark is not correct, please re-select the congestion end point. Direction = %d, End point = %0.2f, Cong end point = %0.2f", nDir, dEndKM, dCongestionEndPoint);
					dlg.m_sMsg = msg;
					dlg.nType = 1;
					dlg.DoModal();
					return;
				}
			}
			else
			{
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
				pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}
		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}
	if (handle1 == handleD) {
		double dEndKM  = atof(currentWnd->GetConStartPointKm4());//pFrame->m_Globe.stGisIrEep.sEndKM);
		int nStartPointDir = currentWnd->GetDir4();
		if (VerifyRoadName(currentWnd->GetRoadName4(), road_name))
		{
			if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
			{
				if( ( (nDir  == 1) &&(dCongestionEndPoint <= dEndKM) ) ||
						( (nDir  == 2) &&(dCongestionEndPoint >= dEndKM) ) )
				{
					pSendGisIrAck->sPreX = currentWnd->GetConEndPoint4X();
					pSendGisIrAck->sPreY = currentWnd->GetConEndPoint4Y();

					currentWnd->SetIrRecEndPoint4(pFrame->m_Globe.stGisIrJce);

					pSendGisIrAck->sNewX = currentWnd->GetConEndPoint4X();
					pSendGisIrAck->sNewY = currentWnd->GetConEndPoint4Y();
				}
				else
				{
					pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrJce.sConEndX;
					pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrJce.sConEndY;
					pSendGisIrAck->sIrType = "NUL";
					pSendGisIrAck->sPreX = "0";
					pSendGisIrAck->sPreY = "0";
					IWErrorMsgDlg dlg;
					CString msg;
					msg.Format("Kilometer mark is not correct, please re-select the congestion end point. Direction = %d, End point = %0.2f, Cong end point = %0.2f", nDir, dEndKM, dCongestionEndPoint);
					dlg.m_sMsg = msg;
					dlg.nType = 1;
					dlg.DoModal();
					return;
				}
			}
			else
			{
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
				dlg.nType  = 1;
				dlg.DoModal();
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
				pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				return;
			}
		}
		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}
}

void CSvrConnectedSock::FillTunnelCongestionEndPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CEls3Dlg *currentWnd = &(pElsAllView->m_pElsDlg3);
	/*if (!currentWnd)
		return;

	if (!currentWnd->IsCongestionEndPtBoxFocused())
		return;*/

	CString sIRStatus = pElsAllView->GetCurrentIRStatus();
	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send congestion end point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();
		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

// Tunnel Congestion Point
//	if (strType.Compare("TCE") == 0)
//			{
	double dCongestionEndPoint = atof(pFrame->m_Globe.stGisIrTce.sConEndKM);
	//	double dEndKM  = atof(pFrame->m_Globe.stGisIrTep.sEndKM);
	double dEndKM  = atof(currentWnd->stIrRec.sConStartPointKm);

	CString road_name;

	int nDir = atoi(pFrame->m_Globe.stGisIrTce.sDirection);
//				int nStartPointDir = atoi(pFrame->m_Globe.stGisIrTsp.sDirection);
//				int nStartPointDir = currentWnd->stIrRec.DIR;
	int nStartPointDir = pElsAllView->m_ElsExpressBaseDlg.stIrRec.DIR;
	road_name = pFrame->m_Globe.stGisIrTce.sRoadName;

//	if (road_name == pElsAllView->m_ElsExpressBaseDlg.stIrRec.ROAD_NAME)
	if (VerifyRoadName(pElsAllView->m_ElsExpressBaseDlg.stIrRec.ROAD_NAME,road_name))
	{
		if (nDir == nStartPointDir) // End Point Direction must equal to Start Point Direction
		{
			if (((nDir  == 1) &&(dCongestionEndPoint <= dEndKM)) ||((nDir  == 2) &&(dCongestionEndPoint >= dEndKM)))
			{
				pSendGisIrAck->sPreX = currentWnd->stIrRec.sConEndPointX;
				pSendGisIrAck->sPreY = currentWnd->stIrRec.sConEndPointY;

				currentWnd->stIrRec.sConEndPointX   = pFrame->m_Globe.stGisIrTce.sConEndX ;
				currentWnd->stIrRec.sConEndPointY   = pFrame->m_Globe.stGisIrTce.sConEndY;

				pSendGisIrAck->sNewX = currentWnd->stIrRec.sConEndPointX;
				pSendGisIrAck->sNewY = currentWnd->stIrRec.sConEndPointY;

				double EndKM = atof(pFrame->m_Globe.stGisIrTce.sConEndKM);
				CString tempEndKM;
				tempEndKM.Format("%3.2f", EndKM);
				currentWnd->m_congestion_e_km.SetWindowText(tempEndKM);

	//	currentWnd->m_congestion_e_km.SetWindowText(pFrame->m_Globe.stGisIrTce.sConEndKM);

				currentWnd->stIrRec.sConEndPointX = pFrame->m_Globe.stGisIrTce.sConEndX;
				currentWnd->stIrRec.sConEndPointY = pFrame->m_Globe.stGisIrTce.sConEndY;

				currentWnd->stIrRec.Q_END_X_COOR = atof(pFrame->m_Globe.stGisIrTce.sConEndX);
				currentWnd->stIrRec.Q_END_Y_COOR = atof(pFrame->m_Globe.stGisIrTce.sConEndY);
				currentWnd->stIrRec.Q_END_POINT  = atof(pFrame->m_Globe.stGisIrTce.sConEndKM);
				currentWnd->stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrTce.sDirection);
			}

			else
			{
				pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrTce.sConEndX;
				pSendGisIrAck->sNewY =pFrame->m_Globe.stGisIrTce.sConEndY;
				pSendGisIrAck->sIrType = "NUL";
				pSendGisIrAck->sPreX = "0";
				pSendGisIrAck->sPreY = "0";
				IWErrorMsgDlg dlg;
				dlg.m_sMsg = "Kilometer mark is not correct, please re-select the congestion end point.";
				dlg.nType = 1;
				dlg.DoModal();
				return;
			}
		}

		else
		{
			IWErrorMsgDlg dlg;
			dlg.m_sMsg = "End point wrong direction, Please re-select the end point.";
			dlg.nType  = 1;
			dlg.DoModal();
			pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
			pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
			pSendGisIrAck->sIrType = "NUL";
			pSendGisIrAck->sPreX = "0";
			pSendGisIrAck->sPreY = "0";
			return;
		}
	}

	else
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Road Name not match with start point, please select the same way.";
		dlg.nType  = 1;
		dlg.DoModal();
		pSendGisIrAck->sNewX = pFrame->m_Globe.stGisIrEep.sEndX;
		pSendGisIrAck->sNewY =  pFrame->m_Globe.stGisIrEep.sEndY;
		pSendGisIrAck->sIrType = "NUL";
		pSendGisIrAck->sPreX = "0";
		pSendGisIrAck->sPreY = "0";
	}
}

void CSvrConnectedSock::FillArterialStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CElsArterialBaseDlg *currentWnd = &(pElsAllView->m_ElsArterialBaseDlg);

	pSendGisIrAck->sPreX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sPreY = currentWnd->stIrRec.sStartPointY;

	CString sIRStatus = currentWnd->GetCurrentIRStatus();

	/*
	If the IR status is already over, shall not allow any further change except Comments
	*/

	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot send start point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

//	if (strType.Compare("ASP") == 0) {
		currentWnd->stIrRec.ROAD_NAME    = pFrame->m_Globe.stGisIrAsp.sRoadName;

		currentWnd->stIrRec.sOrigX =  currentWnd->stIrRec.sStartPointX;
		currentWnd->stIrRec.sOrigY =  currentWnd->stIrRec.sStartPointY;

		currentWnd->stIrRec.sStartPointX = pFrame->m_Globe.stGisIrAsp.sStartX;
		currentWnd->stIrRec.sStartPointY = pFrame->m_Globe.stGisIrAsp.sStartY;

		currentWnd->stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrAsp.sStartX);
		currentWnd->stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrAsp.sStartY);

		// Down Node Detail
		currentWnd->stIrRec.DN_LINK_ID   = atol(pFrame->m_Globe.stGisIrAsp.sLinkID);
		currentWnd->stIrRec.DN_NODE_ID   = atol(pFrame->m_Globe.stGisIrAsp.sDownNodeID);
		currentWnd->stIrRec.DN_SITE_ID   = atol(pFrame->m_Globe.stGisIrAsp.sDownNodeSiteID);
		currentWnd->stIrRec.DN_NODE_DESC = pFrame->m_Globe.stGisIrAsp.sDownNodeDesc;

		// Up Node Detail
		currentWnd->stIrRec.UP_LINK_ID   = currentWnd->stIrRec.DN_LINK_ID;
		currentWnd->stIrRec.UP_NODE_ID   = atol(pFrame->m_Globe.stGisIrAsp.sUpNodeID);
		currentWnd->stIrRec.UP_SITE_ID   = atol(pFrame->m_Globe.stGisIrAsp.sUpNodeSiteID);
		currentWnd->stIrRec.UP_NODE_DESC = pFrame->m_Globe.stGisIrAsp.sUpNodeDesc;

		currentWnd->stIrRec.DIST_TO_UPNODE = atof(pFrame->m_Globe.stGisIrAsp.sDistanceToUpNode);
		currentWnd->stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrAsp.sDistanceToUpLink);

		currentWnd->stIrRec.DIR  = 0;
		currentWnd->stIrRec.ZONE_ID = atoi(pFrame->m_Globe.stGisIrAsp.sZoneID);

		// Fill in end point, in case one point accident.
		currentWnd->stIrRec.END_X_COOR   = currentWnd->stIrRec.START_X_COOR;
		currentWnd->stIrRec.END_Y_COOR   = currentWnd->stIrRec.START_Y_COOR;

//		currentWnd->stIrRec.UP_NODE_DESC = currentWnd->stIrRec.DN_NODE_DESC;
		currentWnd->stIrRec.sEndPointX   = currentWnd->stIrRec.sStartPointX;
		currentWnd->stIrRec.sEndPointY   = currentWnd->stIrRec.sStartPointY;

		// Fill in congestion Point
		pElsAllView->m_pElsDlg3.stIrRec.sConStartPointX = pFrame->m_Globe.stGisIrAsp.sStartX;
		pElsAllView->m_pElsDlg3.stIrRec.sConStartPointY = pFrame->m_Globe.stGisIrAsp.sStartY;

		/* Location code */
		currentWnd->stIrRec.LCC       = atoi(pFrame->m_Globe.stGisIrAsp.sLCC);

		/* if location code is yellow box */
		if (currentWnd->stIrRec.LCC == 1)
		{
			if (currentWnd->stIrRec.DIST_TO_UPNODE <= 20.0)
			{
				currentWnd->stIrRec.DN_NODE_ID = currentWnd->stIrRec.UP_NODE_ID;
				currentWnd->stIrRec.DN_NODE_DESC = currentWnd->stIrRec.UP_NODE_DESC;
				currentWnd->stIrRec.DN_SITE_ID = currentWnd->stIrRec.UP_SITE_ID;
			}

			else
			{
				currentWnd->stIrRec.UP_NODE_ID = currentWnd->stIrRec.DN_NODE_ID;
				currentWnd->stIrRec.UP_NODE_DESC = currentWnd->stIrRec.DN_NODE_DESC;
				currentWnd->stIrRec.UP_SITE_ID = currentWnd->stIrRec.DN_SITE_ID;
			}
		}

		currentWnd->m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrAsp.sRoadName);
		currentWnd->m_UpNodeDistance.SetWindowText(pFrame->m_Globe.stGisIrAsp.sDistanceToUpNode);
		currentWnd->m_UpNodeDescription.SetWindowText(pFrame->m_Globe.stGisIrAsp.sUpNodeDesc);
		currentWnd->m_DownNodeDescription.SetWindowText(pFrame->m_Globe.stGisIrAsp.sDownNodeDesc);
		if (pFrame->m_Globe.stGisIrAsp.sUpNodeSiteID != "-1")
		{
			currentWnd->m_UpSiteID.SetWindowText(pFrame->m_Globe.stGisIrAsp.sUpNodeSiteID);
		}
		else
		{
			currentWnd->m_UpSiteID.SetWindowText(_T(""));
		}

		if (pFrame->m_Globe.stGisIrAsp.sDownNodeSiteID !="-1")
		{
			currentWnd->m_DownSiteID.SetWindowText(pFrame->m_Globe.stGisIrAsp.sDownNodeSiteID);
		}

		else
		{
			currentWnd->m_DownSiteID.SetWindowText(_T(""));
		}

		currentWnd->ShowLocationType(currentWnd->stIrRec.LCC);

		pSendGisIrAck->sNewX = currentWnd->stIrRec.sStartPointX;
		pSendGisIrAck->sNewY = currentWnd->stIrRec.sStartPointY;

/*
	}

	else
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR Type Wrong, incident type not match.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; / * Invalid point * /

		return;
	}*/
}

void CSvrConnectedSock::FillExpresswayStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	
	CWnd *pCurrentControl = pElsAllView->focusControl;
	if(pCurrentControl == NULL)
	{
		AfxMessageBox("Cannot retrieve focused window");
		return;
	}

	/*WangDa added to solve change of start point issue*/
	if (!pApp->pIRHandling->IsIrExpressway(pElsAllView->eElsType)){
		AfxMessageBox("Cannot change IR Start Point from Others to Expressway");
		return;
	}

	HWND handle1 = pCurrentControl->m_hWnd;

	CElsExpressBaseDlg *currentWnd = &(pElsAllView->m_ElsExpressBaseDlg);
	HWND handle2 = currentWnd->m_StartPoint.m_hWnd;
	//If start point edit box is not focused, return
	if(handle1 != handle2)
	{
		return;
	}

	pSendGisIrAck->sPreX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sPreY = currentWnd->stIrRec.sStartPointY;

	CString sIRStatus = currentWnd->GetCurrentIRStatus();
	/*
				If the IR status is already over, shall not allow any further change except Comments
	*/
	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot send start point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

	// Fill in Expressway Start Point
	currentWnd->stIrRec.ROAD_NAME    = pFrame->m_Globe.stGisIrEsp.sRoadName;
	currentWnd->stIrRec.DIR          = atoi(pFrame->m_Globe.stGisIrEsp.sDirection);

	CString tDirDesc = GetDirectionDesc(pFrame->m_Globe.stGisIrEsp.sDirection, pFrame->m_Globe.stGisIrEsp.sRoadName);
	currentWnd->m_Direction.SetWindowText(tDirDesc);
	currentWnd->m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrEsp.sRoadName);

	/* Fill in the start point, end point kilometer mark */
	double tStartKM = atof(pFrame->m_Globe.stGisIrEsp.sStartKM);
	CString StartKM;
	StartKM.Format("%3.2f", tStartKM);
	currentWnd->m_StartPoint.SetWindowText(StartKM);
	currentWnd->m_EndPoint.SetWindowText(StartKM);

	currentWnd->stIrRec.sOrigX =  currentWnd->stIrRec.sStartPointX;
	currentWnd->stIrRec.sOrigY =  currentWnd->stIrRec.sStartPointY;
	currentWnd->stIrRec.sStartPointX = pFrame->m_Globe.stGisIrEsp.sStartX;
	currentWnd->stIrRec.sStartPointY = pFrame->m_Globe.stGisIrEsp.sStartY;
	currentWnd->stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrEsp.sStartX);
	currentWnd->stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrEsp.sStartY);
	currentWnd->stIrRec.DN_POINT     = atof(pFrame->m_Globe.stGisIrEsp.sStartKM);
	currentWnd->stIrRec.DIR  = atoi(pFrame->m_Globe.stGisIrEsp.sDirection);
	currentWnd->stIrRec.ZONE_ID = atoi(pFrame->m_Globe.stGisIrEsp.sZoneID);
	currentWnd->stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrEsp.sLinkID);

	currentWnd->stIrRec.LCC       = atoi(pFrame->m_Globe.stGisIrEsp.sLocType);
	currentWnd->stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrEsp.sLocDetail;
	currentWnd->stIrRec.DIST_TO_UP_LINK= atof(pFrame->m_Globe.stGisIrEsp.sDistUpNode);

	// fill in end point also, in case one point accident;
	currentWnd->stIrRec.END_X_COOR   = currentWnd->stIrRec.START_X_COOR ;
	currentWnd->stIrRec.END_Y_COOR   = currentWnd->stIrRec.START_Y_COOR;
	currentWnd->stIrRec.UP_POINT     = currentWnd->stIrRec.DN_POINT;
	currentWnd->stIrRec.UP_LINK_ID   = currentWnd->stIrRec.DN_LINK_ID;
	currentWnd->stIrRec.sEndPointX   = currentWnd->stIrRec.sStartPointX;
	currentWnd->stIrRec.sEndPointY   = currentWnd->stIrRec.sStartPointY;

	//added 28/01/04
	CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
	pParent->m_pElsDlg3.stIrRec.sConStartPointKm.Format("%3.2f",currentWnd->stIrRec.UP_POINT);
	//	pParent->m_pElsDlg3.stIrRec.DIR = currentWnd->stIrRec.DIR;
	pParent->m_pElsDlg3.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrEsp.sRoadName;
	pParent->m_pElsDlg3.SetCongestionStartPoint();

	currentWnd->ShowLocationType(currentWnd->stIrRec.LCC, currentWnd->stIrRec.Loc_Detail);

	////////////////////////////////////////
	currentWnd->ShowLaneBlockage(atoi(pFrame->m_Globe.stGisIrEsp.sTotalLanes));

	pSendGisIrAck->sNewX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sNewY = currentWnd->stIrRec.sStartPointY;
}

void CSvrConnectedSock::FillEAStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CWnd *pCurrentControl = pElsAllView->focusControl;
	if(pCurrentControl == NULL)
	{
		AfxMessageBox("Cannot retrieve current control");
		return;
	}

	/*WangDa added to solve change of start point issue*/
	if (!pApp->pIRHandling->IsIrEA(pElsAllView->eElsType)){
		AfxMessageBox("Cannot change IR Start Point from Others to EA");
		return;
	}

	HWND handle1 = pCurrentControl->m_hWnd;

	CElsExpressBaseDlg *currentWnd = &(pElsAllView->m_ElsExpressBaseDlg);
	HWND handle2 = currentWnd->m_StartPoint.m_hWnd;
	//If start point edit box is not focused, return
	if(handle1 != handle2)
	{
		AfxMessageBox("Start point edit box is not focused");
		return;
	}

	pSendGisIrAck->sPreX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sPreY = currentWnd->stIrRec.sStartPointY;

	CString sIRStatus = currentWnd->GetCurrentIRStatus();

	//If the IR status is already over, shall not allow any further change except Comments
	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot send start point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

	// Fill in Expressway Start Point
	currentWnd->stIrRec.ROAD_NAME    = pFrame->m_Globe.stGisIrCsp.sRoadName;
	currentWnd->stIrRec.DIR          = atoi(pFrame->m_Globe.stGisIrCsp.sDirection);

	CString tDirDesc = GetDirectionDesc(pFrame->m_Globe.stGisIrCsp.sDirection, pFrame->m_Globe.stGisIrCsp.sRoadName);
	currentWnd->m_Direction.SetWindowText(tDirDesc);
	currentWnd->m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrCsp.sRoadName);

	/* Fill in the start point, end point kilometer mark */
	double tStartKM = atof(pFrame->m_Globe.stGisIrCsp.sStartKM);
	CString StartKM;
	StartKM.Format("%3.2f", tStartKM);
	currentWnd->m_StartPoint.SetWindowText(StartKM);
	currentWnd->m_EndPoint.SetWindowText(StartKM);

	currentWnd->stIrRec.sOrigX =  currentWnd->stIrRec.sStartPointX;
	currentWnd->stIrRec.sOrigY =  currentWnd->stIrRec.sStartPointY;

	currentWnd->stIrRec.DIR          = atoi(pFrame->m_Globe.stGisIrCsp.sDirection);
	currentWnd->stIrRec.ZONE_ID      = atoi(pFrame->m_Globe.stGisIrCsp.sZoneID);

	currentWnd->stIrRec.LCC       = atoi(pFrame->m_Globe.stGisIrCsp.sLocCode);
	currentWnd->stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrCsp.sLocDetail;

	//Start point detail
	currentWnd->stIrRec.sStartPointX = pFrame->m_Globe.stGisIrCsp.sStartX;
	currentWnd->stIrRec.sStartPointY = pFrame->m_Globe.stGisIrCsp.sStartY;
	currentWnd->stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrCsp.sStartX);
	currentWnd->stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrCsp.sStartY);

	currentWnd->stIrRec.DN_POINT        = atof(pFrame->m_Globe.stGisIrCsp.sStartKM);
	currentWnd->stIrRec.DN_LINK_ID      = atol(pFrame->m_Globe.stGisIrCsp.sLinkID);
	currentWnd->stIrRec.DN_NODE_ID      = atol(pFrame->m_Globe.stGisIrCsp.sDownNodeId);
	currentWnd->stIrRec.DN_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrCsp.sDownSiteId);
	currentWnd->stIrRec.DN_NODE_DESC    = pFrame->m_Globe.stGisIrCsp.sDownNodeDesc;

	currentWnd->stIrRec.DIST_TO_UP_LINK= atof(pFrame->m_Globe.stGisIrCsp.sDistLinkUpNode);

	// fill in end point also, in case one point accident;
	currentWnd->stIrRec.sEndPointX   = currentWnd->stIrRec.sStartPointX;
	currentWnd->stIrRec.sEndPointY   = currentWnd->stIrRec.sStartPointY;
	currentWnd->stIrRec.END_X_COOR   = currentWnd->stIrRec.START_X_COOR ;
	currentWnd->stIrRec.END_Y_COOR   = currentWnd->stIrRec.START_Y_COOR;
/*------------WangDa modified to fix bug------------*/
	currentWnd->stIrRec.UP_POINT        = currentWnd->stIrRec.DN_POINT;
	currentWnd->stIrRec.UP_LINK_ID      = atol(pFrame->m_Globe.stGisIrCsp.sLinkID);
	currentWnd->stIrRec.UP_NODE_ID      = atol(pFrame->m_Globe.stGisIrCsp.sUpNodeId);
	currentWnd->stIrRec.UP_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrCsp.sUpSiteId);
	currentWnd->stIrRec.UP_NODE_DESC    = pFrame->m_Globe.stGisIrCsp.sUpNodeDesc;

	currentWnd->stIrRec.DIST_TO_UPNODE = atol(pFrame->m_Globe.stGisIrCsp.sDistUpNode);

	CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
	pParent->m_pElsDlg3.stIrRec.sConStartPointKm.Format("%3.2f",currentWnd->stIrRec.UP_POINT);
	pParent->m_pElsDlg3.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrCsp.sRoadName;
	pParent->m_pElsDlg3.SetCongestionStartPoint();

	currentWnd->ShowEALocationType(currentWnd->stIrRec.LCC, currentWnd->stIrRec.Loc_Detail);
	currentWnd->ShowLaneBlockage(atoi(pFrame->m_Globe.stGisIrCsp.sTotalLanes));

	pSendGisIrAck->sNewX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sNewY = currentWnd->stIrRec.sStartPointY;
}

void CSvrConnectedSock::FillTunnelStartPoint(CElsAllView *pElsAllView, CString strType, GisProtocol::SendGisIrAck *pSendGisIrAck)
{
	CWnd *pCurrentControl = pElsAllView->focusControl;

	if(pCurrentControl == NULL)
	{
		return;
	}

	HWND handle1 = pCurrentControl->m_hWnd;

	CElsExpressBaseDlg *currentWnd = &(pElsAllView->m_ElsExpressBaseDlg);
	HWND handle2 = currentWnd->m_StartPoint.m_hWnd;

	if(handle1 != handle2)
	{
		return;
	}

	pSendGisIrAck->sPreX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sPreY = currentWnd->stIrRec.sStartPointY;

	CString sIRStatus = currentWnd->GetCurrentIRStatus();
	/*
				If the IR status is already over, shall not allow any further change except Comments
	*/

	if ( sIRStatus.CompareNoCase("Over")== 0 )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "IR status already 'Over', cannot Send start point any more.";
		Dlg.m_sTitle = "IW Error";
		Dlg.DoModal();

		pSendGisIrAck->sIrType = "NUL"; /* Invalid point */

		return;
	}

	CString tDirDesc = GetDirectionDesc(pFrame->m_Globe.stGisIrTsp.sDirection, pFrame->m_Globe.stGisIrTsp.sRoadName);
	currentWnd->m_Direction.SetWindowText(tDirDesc);

	if (pFrame->m_Globe.stGisIrTsp.sRoadName.CompareNoCase("TUN") == 0)
	{
		currentWnd->m_RoadName.SetWindowText("CTE Tunnel");
	}
	else
	{
		currentWnd->m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrTsp.sRoadName);
	}

	/* Fill in start point and end point */
	double tStartKM = atof(pFrame->m_Globe.stGisIrTsp.sStartKM);
	CString StartKM;
	StartKM.Format("%3.2f", tStartKM);
	currentWnd->m_StartPoint.SetWindowText(StartKM);
	currentWnd->m_EndPoint.SetWindowText(StartKM);

	currentWnd->stIrRec.ROAD_NAME    = pFrame->m_Globe.stGisIrTsp.sRoadName;

	currentWnd->stIrRec.sOrigX =  currentWnd->stIrRec.sStartPointX;
	currentWnd->stIrRec.sOrigY =  currentWnd->stIrRec.sStartPointY;
	currentWnd->stIrRec.sStartPointX = pFrame->m_Globe.stGisIrTsp.sStartX;
	currentWnd->stIrRec.sStartPointY = pFrame->m_Globe.stGisIrTsp.sStartY;

	currentWnd->stIrRec.sOrigTunX = currentWnd->stIrRec.sTunnelX;
	currentWnd->stIrRec.sOrigTunY = currentWnd->stIrRec.sTunnelY;
	currentWnd->stIrRec.sTunnelX = pFrame->m_Globe.stGisIrTsp.sTunnelX;
	currentWnd->stIrRec.sTunnelY = pFrame->m_Globe.stGisIrTsp.sTunnelY;
	currentWnd->stIrRec.TUNNEL_X_COOR = atof(pFrame->m_Globe.stGisIrTsp.sTunnelX);
	currentWnd->stIrRec.TUNNEL_Y_COOR = atof(pFrame->m_Globe.stGisIrTsp.sTunnelY);

	currentWnd->stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrTsp.sStartX);
	currentWnd->stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrTsp.sStartY);
	currentWnd->stIrRec.DIR  = atoi(pFrame->m_Globe.stGisIrTsp.sDirection);
	currentWnd->stIrRec.ZONE_ID = atoi(pFrame->m_Globe.stGisIrTsp.sZoneID);
	currentWnd->stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrTsp.sLinkID);
	currentWnd->stIrRec.DN_POINT  = atof(pFrame->m_Globe.stGisIrTsp.sStartKM);
	currentWnd->stIrRec.LCC       = atoi(pFrame->m_Globe.stGisIrTsp.sLocType);
	currentWnd->stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrTsp.sLocDetail;
	currentWnd->stIrRec.DIST_TO_UP_LINK= atof(pFrame->m_Globe.stGisIrTsp.sDistUpNode);
	currentWnd->stIrRec.UP_POINT  = currentWnd->stIrRec.DN_POINT;

	// fill in end point also, in case one point accident;
	currentWnd->stIrRec.END_X_COOR   = currentWnd->stIrRec.START_X_COOR ;
	currentWnd->stIrRec.END_Y_COOR   = currentWnd->stIrRec.START_Y_COOR;
	currentWnd->stIrRec.UP_POINT     = currentWnd->stIrRec.DN_POINT;
	currentWnd->stIrRec.UP_LINK_ID   = currentWnd->stIrRec.DN_LINK_ID;
	currentWnd->stIrRec.sEndPointX   = currentWnd->stIrRec.sStartPointX;
	currentWnd->stIrRec.sEndPointY   = currentWnd->stIrRec.sStartPointY;

	//added 28/01/04
	CElsAllView * pParent=(CElsAllView *)(currentWnd->GetParent());
	pParent->m_pElsDlg3.stIrRec.sConStartPointKm.Format("%3.2f",currentWnd->stIrRec.UP_POINT);
	pParent->m_pElsDlg3.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrTsp.sRoadName;
	pParent->m_pElsDlg3.SetCongestionStartPoint();

	// fill in congestion point also, in case one point accident;

	currentWnd->ShowLocationType(currentWnd->stIrRec.LCC, currentWnd->stIrRec.Loc_Detail);

	if (pFrame->m_Globe.stGisIrTsp.sRoadName.CompareNoCase("FCT") == 0)
    	currentWnd->ShowLaneBlockage_NoShoulder(atoi(pFrame->m_Globe.stGisIrTsp.sTotalLanes));
	else
		currentWnd->ShowLaneBlockage(atoi(pFrame->m_Globe.stGisIrTsp.sTotalLanes));

	pSendGisIrAck->sNewX = currentWnd->stIrRec.sStartPointX;
	pSendGisIrAck->sNewY = currentWnd->stIrRec.sStartPointY;
}

void CSvrConnectedSock::SendUserProfileToGIS(CString sType, CString sValue)
{
	int		i, iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString	sBody, sHead;

	GisProtocol::SendGisBody	stSendGisBody;
	GisProtocol::SendGisHead	stSendGisHead;

	stSendGisBody.sItem[0]	= sValue;

	for(i=0; i<SEND_USER_PROFILE_ITEMS; i++) {
		sBody += "|";
		sBody += stSendGisBody.sItem[i];
	}
	iLen = sBody.GetLength();
	iLen += SEND_HEAD_SIZE+2;
	sprintf( sLen,"%04d", iLen);

	stSendGisHead.sMsgType	= "UP";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= sType;

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	p = sBody.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("SendUserProfileToGIS"), nError);
//		return FALSE;
	}

	else
	{
//		return TRUE;
	}
}

bool CSvrConnectedSock::VerifyRoadName(CString sOldRoadName, CString sNewRoadName)
{
	if (sOldRoadName.CompareNoCase(sNewRoadName) == 0)
	{
		return true;
	}

	if( (sOldRoadName.CompareNoCase("TUN") == 0) && (sNewRoadName.CompareNoCase("CTE") == 0) )
	{
		return true;
	}

	if( (sOldRoadName.CompareNoCase("CTE") == 0) && (sNewRoadName.CompareNoCase("TUN") == 0) )
	{
		return true;
	}
	return false;
}

bool CSvrConnectedSock::VerifyEaRoadName(CString sOldRoadName, float oldKmmark, int oldDirection,
			   	CString sNewRoadName, float newKmMark, int newDirection)
{
	if (VerifyRoadName(sOldRoadName, sNewRoadName))
		return true;
	if (MiscHandling::GetEndPointEACId(sOldRoadName, oldKmmark, oldDirection)
			== MiscHandling::GetEndPointEACId(sNewRoadName, newKmMark, newDirection))
		return true;
	return false;
}

/*
  It will be a obsolete function version 6.14
*/
BOOL CSvrConnectedSock::Ping_GIS()
{
	int		iLen = 0, iReturn;
	char	sLen[10], sBuffer[GIS_SEND_BUF];
	CString sHead;

	GisProtocol::SendGisHead	stSendGisHead;

	iLen += SEND_HEAD_SIZE+2;
	sprintf(sLen, "%04d", iLen);

	stSendGisHead.sMsgType	= "PG";
	stSendGisHead.sTimeStamp= GetTimeStamp();
	stSendGisHead.sLen		= sLen;
	stSendGisHead.sSubType	= "GIS";

	sHead += stSendGisHead.sMsgType;
	sHead += ":";
	sHead += stSendGisHead.sTimeStamp;
	sHead += ":";
	sHead += stSendGisHead.sLen;
	sHead += ":";
	sHead += stSendGisHead.sSubType;

	// Fill in the Send Buffer (sBuffer)
	sBuffer[0] = 2;
	sBuffer[1] = '\0';
	LPTSTR p;
	p = sHead.GetBuffer(GIS_SEND_BUF);
	strcat(sBuffer, p);
	sBuffer[iLen-1]	= '\r';
	sBuffer[iLen]	= '\0';

	sHead.ReleaseBuffer();

	iReturn = SafeSend(sBuffer, iLen);
	if (iReturn <= 0 )
	{
		int nError = GetLastError();
		SocketError(_T("Ping_GIS"), nError);
		return FALSE;
	}

	else
	{
		return TRUE;
	}
}

void CSvrConnectedSock::SocketError(CString sFuncName, int nError)
{
	CString sError;

	sError.Format("Socket Last Error: %d", nError);
	log.InsertLog(sFuncName, sError, _T(""));

	pFrame->m_pConnectedSock->Close();
	pFrame->m_pConnectedSock = NULL;
	// once there is socket error occured,
	// set the socket status to false
	pFrame->bSocketConnected = false;
}

/*
 Set the Current GIS View to filter message
  version 6.14  log the current view into logfile
*/
void CSvrConnectedSock::SetCurrentView(int nView)
{
	nGIS_Current_View = nView;

    CString sView;
	switch(nGIS_Current_View)
	{
	case 0:
      sView="OPEN_VIEW";
	  break;
    case 1:
      sView = "TUNNEL_VIEW";
	  break;
    case 2:
	  sView ="KPE_TUNNEL_VIEW";
	  break;
    case 3:
      sView = "PMCS_VIEW";
	  break;
    case 4:
      sView= "SYSTEM_VIEW";
      break;
	case 5:
      sView= "FCT_VIEW";
      break;
    default:
	  sView ="";
    }

    log.InsertLog(_T("CSvrConnectedSock::SetCurrentView"), _T("GIS Current View is:"), sView);
}

int CSvrConnectedSock::GetCurrentView() const
{
	return nGIS_Current_View;
}

void CSvrConnectedSock::SetTunnelViewLayerInit()
{
    m_GIS_CurrentTunnelViewLayer.LusLayer=false;
	m_GIS_CurrentTunnelViewLayer.VmsLayer=false ;
	m_GIS_CurrentTunnelViewLayer.CameraLayer=false;
	m_GIS_CurrentTunnelViewLayer.PumpsLayer=false;
	m_GIS_CurrentTunnelViewLayer.VentilationLayer=false;
	m_GIS_CurrentTunnelViewLayer.LightingLayer=false;
    m_GIS_CurrentTunnelViewLayer.EpowerLayer=false;
	m_GIS_CurrentTunnelViewLayer.SIMLayer=false;
}

void CSvrConnectedSock::SetKPETunnelViewLayerInit()
{
    m_GIS_CurrentKPETunnelViewLayer.LusLayer=false;
	m_GIS_CurrentKPETunnelViewLayer.TdsLayer=false ;
	m_GIS_CurrentKPETunnelViewLayer.AidcLayer=false;
	m_GIS_CurrentKPETunnelViewLayer.CctcLayer=false;
	m_GIS_CurrentKPETunnelViewLayer.TledLayer=false;
	m_GIS_CurrentKPETunnelViewLayer.BarrierLayer=false;
}

void CSvrConnectedSock::SetFCTViewLayerInit()
{
    m_GIS_CurrentFCTViewLayer.LUSLayer =false;
	m_GIS_CurrentFCTViewLayer.VMSLayer =false;
	m_GIS_CurrentFCTViewLayer.CAMLayer =false;
	m_GIS_CurrentFCTViewLayer.SOSLayer =false;
    m_GIS_CurrentFCTViewLayer.FIRELayer =false;
	m_GIS_CurrentFCTViewLayer.VENTLayer =false;
	m_GIS_CurrentFCTViewLayer.LIGHTLayer =false;
	m_GIS_CurrentFCTViewLayer.SECULayer =false;
	m_GIS_CurrentFCTViewLayer.COMLayer =false;
	m_GIS_CurrentFCTViewLayer.POWERLayer =false;
	m_GIS_CurrentFCTViewLayer.PLANTLayer =false;
	m_GIS_CurrentFCTViewLayer.ITSCLayer =false;
	m_GIS_CurrentFCTViewLayer.SIMLayer =false;
}

void CSvrConnectedSock::SetOpenViewLayerInit()
{
     m_GIS_CurrentOpenViewLayer.VmsLayer=false;
	 m_GIS_CurrentOpenViewLayer.PtzLayer=false;
	 m_GIS_CurrentOpenViewLayer.DetLayer=false;
	 m_GIS_CurrentOpenViewLayer.JunctionLayer=false;
	 m_GIS_CurrentOpenViewLayer.JeyeLayer=false;
	 m_GIS_CurrentOpenViewLayer.TAlertLayer=false;

	 m_GIS_CurrentOpenViewLayer.CCTCLayer=false;
	 m_GIS_CurrentOpenViewLayer.AIDCLayer=false;
	 m_GIS_CurrentOpenViewLayer.BARRIERLayer=false;
	 m_GIS_CurrentOpenViewLayer.TDSLayer=false;
}

void CSvrConnectedSock::SetPMCSViewLayer(int nLayer)
{
   m_GIS_CurrentPMCSViewLayer= nLayer;
}

void CSvrConnectedSock::SetSYSViewLayer(int nLayer)
{
   m_GIS_CurrentSYSViewLayer= nLayer;
}

TunnelViewLayer CSvrConnectedSock::GetTunnelViewLayer() const
{
	return m_GIS_CurrentTunnelViewLayer;
}

KPETunnelViewLayer CSvrConnectedSock::GetKPETunnelViewLayer() const
{
	return m_GIS_CurrentKPETunnelViewLayer;
}

FCTViewLayer CSvrConnectedSock::GetFCTViewLayer() const
{
	return m_GIS_CurrentFCTViewLayer;
}

int CSvrConnectedSock::GetPMCSViewLayer() const
{
	return m_GIS_CurrentPMCSViewLayer;
}

int CSvrConnectedSock::GetSYSViewLayer() const
{
	return m_GIS_CurrentSYSViewLayer;
}

int CSvrConnectedSock::SafeSend(const char *sBuffer, int length)
{
	int res(0);
	__try
	{
		EnterCriticalSection(&CriticalSection);
		res = Send(sBuffer, length, 0);
	}

	__finally
	{
		LeaveCriticalSection(&CriticalSection);
	}

	return res;
}

int CSvrConnectedSock::GetCongEndPtFocusStatus()
{
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	if(currentView == NULL)
	{
		log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "currentView is null");
		return NO_CONG_END_FOCUS;
	}

	if(currentView->IsKindOf(RUNTIME_CLASS(CElsAllView))) 
	{
		CElsAllView * elsAllView = ((CElsAllView *)currentView);
		CWnd *pCurrentControl = elsAllView->focusControl;
		if(pCurrentControl == NULL) {
			log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "currentControl is null");
			return NO_CONG_END_FOCUS;
		}
		HWND handle1 = pCurrentControl->m_hWnd;

		CEls3Dlg *currentNormalWnd = &(elsAllView->m_pElsDlg3);
		HWND handle2 = currentNormalWnd->m_congestion_e_km.m_hWnd;

		if (handle1 == handle2)
		{
			log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "normal cong end focus");
			return NORMAL_CONG_END_FOCUS;
		}

		CEls3JunctionDlg *currentJunctionWnd = &(elsAllView->m_pElsJunctionDlg3);
		HWND handleA = currentJunctionWnd->m_endPointA.m_hWnd;
		HWND handleB = currentJunctionWnd->m_endPointB.m_hWnd;

		log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "JunctionType = " + StringUtil::toString(currentJunctionWnd->GetJunctionType()));
		if (currentJunctionWnd->GetJunctionType() == T_JUNCTION_SPECIAL) 
		{
			if((handle1 == handleA) || (handle1 == handleB))
			{
				log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "t junction special cong end focus");
				return JUNCTION_CONG_END_FOCUS;
			}
		}

		if (currentJunctionWnd->GetJunctionType() == T_JUNCTION)
		{
			HWND handleC = currentJunctionWnd->m_endPointC.m_hWnd;
			if((handle1 == handleA) || (handle1 == handleB) || (handle1 == handleC))
			{
				log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "t junction cong end focus");
				return JUNCTION_CONG_END_FOCUS;
			}
		}

		if (currentJunctionWnd->GetJunctionType() == CROSS_JUNCTION)
		{
			HWND handleC = currentJunctionWnd->m_endPointC.m_hWnd;
			HWND handleD = currentJunctionWnd->m_endPointD.m_hWnd;
			if((handle1 == handleA) || (handle1 == handleB) || (handle1 == handleC) || (handle1 == handleD))
			{
				log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "cross junction cong end focus");
				return JUNCTION_CONG_END_FOCUS;
			}
		}
	}
	else
		log.Trace("CSvrConnectedSock::GetCongEndPtFocusStatus()", "current view is not ir view");
	return NO_CONG_END_FOCUS;
}
