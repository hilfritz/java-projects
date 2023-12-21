#ifndef _GIS_PROTOCOL__H
#define _GIS_PROTOCOL__H
#pragma once
//
// This file defines a class - GisProtocol, that contains all structures used
// for communications between GIS and CCM
//
// Modified by: - Yinghe	02/09/2003
//				- Leong HC	02/10/2003
//
#include "ZoneManager.h"

#define GIS_RECEIVE_BUF	1024*9
#define GIS_SEND_BUF	1024*9

#define REC_HEAD_SIZE	24
#define SEND_HEAD_SIZE	24

#define REC_IR_ECR_ITEMS 12
#define REC_IR_ESP_ITEMS 11
#define REC_IR_EEP_ITEMS 11
#define REC_IR_ECE_ITEMS 11

#define REC_IR_ACR_ITEMS 18
#define REC_IR_ASP_ITEMS 17
#define REC_IR_AEP_ITEMS 17
#define REC_IR_ACE_ITEMS 17

#define REC_IR_TCR_ITEMS 14
#define REC_IR_TSP_ITEMS 13
#define REC_IR_TEP_ITEMS 13
#define REC_IR_TCE_ITEMS 13

#define REC_IR_CCR_ITEMS 19
#define REC_IR_CSP_ITEMS 18
#define REC_IR_CEP_ITEMS 18
#define REC_IR_CCE_ITEMS 18


#define REC_IR_JCR_ITEMS 65
#define REC_IR_JCR_IR1 19
#define REC_IR_JCR_IR2 15
#define REC_IR_JCR_IR3 15
#define REC_IR_JCR_IR4 15

#define REC_IR_JCE_ITEMS 18

#define	REC_EQ_CTL_ITEMS 3

#define REC_PP_FIR_ITEMS 2

#define SEND_IR_POS_ITEMS 1
#define SEND_IR_SAV_ITEMS 15
#define SEND_IR_ACK_ITEMS 5

#define SEND_IN_ZON_ITEMS 1
#define SEND_EQ_POS_ITEMS 3

#define SEND_USER_PROFILE_ITEMS 1

#define	MAX_LUS_SELECTION	1000



/*
#define IR_START_POINT			0;
#define IR_END_POINT			1;
#define IR_CONGESTION_END_POINT	2;
*/

//#ifndef GIS_PROTOCOL_HEAD

class GisProtocol
{
public:
	// ----------- GIS - CCM Communication --------------------------------- //
	// Receive Message Header & Body
	struct RecGisHead
	{
		CString sMsgType;
		CString sTimeStamp;
		CString sLen;
		CString sSubType;
	};
	struct RecGisBody
	{
		CString sItem[MAX_LUS_SELECTION];	// Limited by MAX_LUS_SELECTION
	};
	// IR Message Structure - Expressway
	struct RecGisIrEcr
	{
		int		iTotalItems;
		BOOL	bReceived;
		BOOL	bExpressway;

		CString	sType;
		CString	sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;	// Otherwise known as location code
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sStartX;
		CString sStartY;
		CString sStartKM;
	};
	struct RecGisIrEsp
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sStartX;
		CString sStartY;
		CString sStartKM;
	};
	struct RecGisIrEep
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sEndX;
		CString sEndY;
		CString sEndKM;
	};
	struct RecGisIrEce
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sConEndX;
		CString sConEndY;
		CString sConEndKM;
	};
	// IR Message Structure - Arterial Road
	struct RecGisIrAcr
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sType;
		CString sLinkID;
		CString sRoadName;
		CString	sUpNodeID;
		CString sUpNodeDesc;
		CString	sUpNodeSiteID;
		CString sDownNodeID;
		CString sDownNodeDesc;
		CString	sDownNodeSiteID;
		CString sDistanceToUpNode;
		CString	sDistanceToUpLink;
		CString	sLocType;
		CString sStartX;
		CString sStartY;
		CString sZoneID;
		CString sTotalLanes;
		CString sTunnelX;
		CString sTunnelY;
	};
	struct RecGisIrAsp
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString	sUpNodeID;
		CString sUpNodeDesc;
		CString	sUpNodeSiteID;
		CString sDownNodeID;
		CString sDownNodeDesc;
		CString	sDownNodeSiteID;
		CString sDistanceToUpNode;
		CString	sDistanceToUpLink;
		CString sLCC;
		CString sStartX;
		CString sStartY;
		CString sZoneID;
		CString sTotalLanes;
		CString sTunnelX;
		CString sTunnelY;
	};
	struct RecGisIrAep
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString	sUpNodeID;
		CString sUpNodeDesc;
		CString	sUpNodeSiteID;
		CString sDownNodeID;
		CString sDownNodeDesc;
		CString	sDownNodeSiteID;
		CString sDistanceToUpNode;
		CString	sDistanceToUpLink;
		CString sLCC;
		CString sEndX;
		CString sEndY;
		CString sZoneID;
		CString sTotalLanes;
		CString sTunnelX;
		CString sTunnelY;
	};
	struct RecGisIrAce
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString	sUpNodeID;
		CString sUpNodeDesc;
		CString	sUpNodeSiteID;
		CString sDownNodeID;
		CString sDownNodeDesc;
		CString	sDownNodeSiteID;
		CString sDistanceToUpNode;
		CString	sDistanceToUpLink;
		CString sLCC;
		CString sConEndX;
		CString sConEndY;
		CString sZoneID;
		CString sTotalLanes;
		CString sTunnelX;
		CString sTunnelY;
	};
	// IR Message Structure - Tunnel
	struct RecGisIrTcr
	{
		int		iTotalItems;
		BOOL	bReceived;
		BOOL	bExpressway;

		CString	sType;
		CString	sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sStartX;
		CString sStartY;
		CString sStartKM;
		CString sTunnelX;
		CString sTunnelY;
	};
	struct RecGisIrTsp
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sStartX;
		CString sStartY;
		CString sStartKM;
		CString sTunnelX;
		CString sTunnelY;
	};
	struct RecGisIrTep
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sEndX;
		CString sEndY;
		CString sEndKM;
		CString sTunnelX;
		CString sTunnelY;
	};
	struct RecGisIrTce
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocType;
		CString	sLocDetail;
		CString sDistUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sConEndX;
		CString sConEndY;
		CString sConEndKM;
		CString sTunnelX;
		CString sTunnelY;
	};

	//EA IR structs
	struct RecGisIrCcr
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString	sType;
		CString	sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocCode;
		CString	sLocDetail;
		CString sUpNodeId;
		CString sUpNodeDesc;
		CString sUpSiteId;
		CString sDownNodeId;
		CString sDownNodeDesc;
		CString sDownSiteId;
		CString sDistUpNode;
		CString sDistLinkUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sStartX;
		CString sStartY;
		CString sStartKM;
	};
	struct RecGisIrCsp
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocCode;
		CString	sLocDetail;
		CString sUpNodeId;
		CString sUpNodeDesc;
		CString sUpSiteId;
		CString sDownNodeId;
		CString sDownNodeDesc;
		CString sDownSiteId;
		CString sDistUpNode;
		CString sDistLinkUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sStartX;
		CString sStartY;
		CString sStartKM;
	};
	struct RecGisIrCep
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocCode;
		CString	sLocDetail;
		CString sUpNodeId;
		CString sUpNodeDesc;
		CString sUpSiteId;
		CString sDownNodeId;
		CString sDownNodeDesc;
		CString sDownSiteId;
		CString sDistUpNode;
		CString sDistLinkUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sEndX;
		CString sEndY;
		CString sEndKM;
	};

	struct RecGisIrCce
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocCode;
		CString	sLocDetail;
		CString sUpNodeId;
		CString sUpNodeDesc;
		CString sUpSiteId;
		CString sDownNodeId;
		CString sDownNodeDesc;
		CString sDownSiteId;
		CString sDistUpNode;
		CString sDistLinkUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sConEndX;
		CString sConEndY;
		CString sConEndKM;
	};

	//Junction IR structure
	struct RecGisIrJcr
	{
		int		iTotalItems;
		int 	iNoOfApproaches; //3 or 4
		BOOL	bReceived;

		CString	sType;
		CString	sZoneID;
		CString sStartX;
		CString sStartY;

		CString	sLinkID1;
		CString sStartKM1;
		CString sTotalLanes1;
		CString sRoadName1;
		CString sDirection1;
		CString	sLocCode1;
		CString	sLocDetail1;
		CString sUpNodeId1;
		CString sUpNodeDesc1;
		CString sUpSiteId1;
		CString sDownNodeId1;
		CString sDownNodeDesc1;
		CString sDownSiteId1;
		CString sDistUpNode1;
		CString sDistLinkUpNode1;

		CString	sLinkID2;
		CString sStartKM2;
		CString sTotalLanes2;
		CString sRoadName2;
		CString sDirection2;
		CString	sLocCode2;
		CString	sLocDetail2;
		CString sUpNodeId2;
		CString sUpNodeDesc2;
		CString sUpSiteId2;
		CString sDownNodeId2;
		CString sDownNodeDesc2;
		CString sDownSiteId2;
		CString sDistUpNode2;
		CString sDistLinkUpNode2;

		CString	sLinkID3;
		CString sStartKM3;
		CString sTotalLanes3;
		CString sRoadName3;
		CString sDirection3;
		CString	sLocCode3;
		CString	sLocDetail3;
		CString sUpNodeId3;
		CString sUpNodeDesc3;
		CString sUpSiteId3;
		CString sDownNodeId3;
		CString sDownNodeDesc3;
		CString sDownSiteId3;
		CString sDistUpNode3;
		CString sDistLinkUpNode3;

		CString	sLinkID4;
		CString sStartKM4;
		CString sTotalLanes4;
		CString sRoadName4;
		CString sDirection4;
		CString	sLocCode4;
		CString	sLocDetail4;
		CString sUpNodeId4;
		CString sUpNodeDesc4;
		CString sUpSiteId4;
		CString sDownNodeId4;
		CString sDownNodeDesc4;
		CString sDownSiteId4;
		CString sDistUpNode4;
		CString sDistLinkUpNode4;
	};
	struct RecGisIrJce
	{
		int		iTotalItems;
		BOOL	bReceived;

		CString sLinkID;
		CString sRoadName;
		CString sDirection;
		CString	sLocCode;
		CString	sLocDetail;
		CString sUpNodeId;
		CString sUpNodeDesc;
		CString sUpSiteId;
		CString sDownNodeId;
		CString sDownNodeDesc;
		CString sDownSiteId;
		CString sDistUpNode;
		CString sDistLinkUpNode;
		CString	sZoneID;
		CString sTotalLanes;
		CString sConEndX;
		CString sConEndY;
		CString sConEndKM;
	};
	// Equipment Control Message Structure
	struct RecGisEqtCtrl
	{
		int		iTotalItems;
		BOOL	bReceived;
		
		CString	sEqtCategory;
		CString	sEqtType;
		CString	sEqtID;
	};

	// PP Message Structure - Fire Plan
	struct RecGisPpFir
	{
		int		iTotalItems;
		BOOL	bReceived;
		
		BOOL	bDeactivated;
		CString	sFireZone;
	};
	// PP Message Structure - LUS Selection
	struct RecGisPpLus
	{
		int		iTotalItems;
		BOOL	bReceived;
		
		CString	sLusID[MAX_LUS_SELECTION];
	};

	// ----------- CCM - GIS Communication --------------------------------- //
	// Send Message Header & Body
	struct SendGisHead
	{
		CString sMsgType;
		CString sTimeStamp;
		CString sLen;
		CString sSubType;
	};
	struct SendGisBody
	{
		CString sItem[MAX_LUS_SELECTION];	// Limited by MAX_LUS_SELECTION
	};

	// Initialize Function Message Structure
	struct SendGisInitial
	{
		int		iTotalItems;
		CString	sZoneID[NoOfZone];			
	};

	// IR Message Structure - IR Position
	struct SendGisIrPos
	{
		int		iTotalItems;
		CString	sIrID;
	};
	// IR Message Structure - IR Refresh
	struct SendGisIrRefresh
	{
		int		iTotalItems;
		CString	sIrID;
		CString sIR_X;
		CString sIR_Y;
		CString TUNNEL_X;
		CString TUNNEL_Y;
	};
	// IR Message Structure - IR Save
	struct SendGisIrSave
	{
		int		iTotalItems;
		
		CString sIrCategory;
		CString sIrType;
		CString sStartX;
		CString sStartY;
		CString sEndX;
		CString sEndY;
		CString sCongestionX;
		CString sCongestionY;
		CString sIrID;
		CString sOrigX;
		CString sOrigY;
		CString sTunnelX;
		CString sTunnelY;
		CString sOrigTunX;
		CString sOrigTunY;
	};
	// IR Message Structure - IR Cancel
	struct SendGisIrCancel
	{
		int		iTotalItems;
		
		CString sIrCategory;
		CString sIrType;
		CString sStartX;
		CString sStartY;
		CString sEndX;
		CString sEndY;
		CString sCongestionX;
		CString sCongestionY;
	};
	// IR Message Structure - IR Acknowledge
	struct SendGisIrAck
	{
		int		iTotalItems;
		
		CString sIrType;
		CString sPreX;
		CString sPreY;
		CString sNewX;
		CString sNewY;
	};

	// Equipment Control Message Structure - Equipment Position
	struct SendGisEqtPos
	{
		int		iTotalItems;
		
		CString sEqtCategory;
		CString sEqtType;
		CString sEqtID;
		
	};
	// Equipment Control Message Structure - Equipment Refresh
	struct SendGisEqtRefresh
	{
		int		iTotalItems;
		
		CString sEqtCategory;
		CString sEqtType;
		CString sEqtID;
		CString sNode;  // 0-NODE, 1-CONN
	};

	// Equipment Control Message Structure - System Status Refresh
	struct SendGisSystemRefresh
	{
		int		iTotalItems;
		
		CString sType; // SYS or EMS
		CString sNode; // NODE or CONN
		CString sEqtID;
	};

	// Technical Alarm Message Structure - TAlarm Position
	struct SendGisTAlarmPos
	{
		int		iTotalItems;
		
		CString sEqtCategory;
		CString sEqtType;
		CString sEqtID;
	};

	// Technical Alert Message Structure - TAlert Position
	struct SendGisTAlertPos
	{
		int		iTotalItems;
		
		CString sEqtType;
		CString sEqtID;
	};

	// Simulation for LUS/VMS - Message Structure
	struct SendGisSimulation
	{
		int		iTotalItems;
		
		CString sEqtID[MAX_LUS_SELECTION];
		CString sEqtCmd[MAX_LUS_SELECTION];
	};

};
#endif
