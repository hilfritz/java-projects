// IRDataBase.h: interface for the CIRDataBase class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_IRDATABASE_H__62A4C99B_EBF8_4BDF_87C5_923FFB172CF9__INCLUDED_)
#define AFX_IRDATABASE_H__62A4C99B_EBF8_4BDF_87C5_923FFB172CF9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

// structure for CCM IP content
struct CCM_IP_CONTENT
{
	itransport::IPCmdList _cmd_list;
};

// structure for CCM IP content
// verdsion 6.15 September 2006
struct CCM_AP_CONTENT
{
	itransport::APCmdList _cmd_list;
	int     nAP; //whether belong to AP1 or AP2
};

class IR_Tow
{
	public:
		long IR_ID;
		long NOTIFY_DATE;
		long ARRI_DATE;
		long DEPART_DATE;
		CString OFFICER_NAME;
		CString TOWED_VEH_NO;
		CString TOWING_VEH_NO;
		BYTE TOWED_VEH_CAT;//only C1, C2, C3, C4, C5 and C6
		BYTE TOWING_VEH_CAT;//only C3, C4 and C5
		CString TOWING_COMPANY;
		CString TC_REPORT_NO;
		CString CAR_PARK_NO;
		BYTE TOWING_TYPE;

		IR_Tow()
		{
			IR_ID = 0;
			NOTIFY_DATE = 0;
			ARRI_DATE = 0;
			DEPART_DATE = 0;
			OFFICER_NAME = _T("");
			TOWED_VEH_NO = _T("");
			TOWING_VEH_NO = _T("");
			TOWED_VEH_CAT = 0;//only C1, C2, C3, C4, C5 and C6
			TOWING_VEH_CAT = 0;;//only C3, C4 and C5
			TOWING_COMPANY = _T("");
			TC_REPORT_NO = _T("");
			CAR_PARK_NO = _T("");
			TOWING_TYPE = 0;
		}

		const IR_Tow & operator =(const IR_Tow &tow)
		{
			IR_ID = tow.IR_ID;
			NOTIFY_DATE = tow.NOTIFY_DATE;
			ARRI_DATE = tow.ARRI_DATE;
			DEPART_DATE = tow.DEPART_DATE;
			OFFICER_NAME = tow.OFFICER_NAME;
			TOWED_VEH_NO = tow.TOWED_VEH_NO;
			TOWING_VEH_NO = tow.TOWING_VEH_NO;
			TOWED_VEH_CAT = tow.TOWED_VEH_CAT;//only C1, C2, C3, C4, C5 and C6
			TOWING_VEH_CAT = tow.TOWING_VEH_CAT;//only C3, C4 and C5
			TOWING_COMPANY = tow.TOWING_COMPANY;
			TC_REPORT_NO = tow.TC_REPORT_NO;
			CAR_PARK_NO = tow.CAR_PARK_NO;
			TOWING_TYPE = tow.TOWING_TYPE;
			return *this;
		}
};

typedef CArray<IR_Tow,IR_Tow> IR_Tow_Seq;

class CIRDataBase
{
	public:
		class IR_Partner
		{
			public:
				long IR_ID;
				long NOTIFY_DATE;
				long ARRI_DATE;
				long DEPART_DATE;
				CString OFFICER_NAME;
				CString VEH_NUM;
				BYTE TYPE;

				IR_Partner()
				{
					IR_ID = 0;
					NOTIFY_DATE = 0;
					ARRI_DATE = 0;
					DEPART_DATE = 0;
					OFFICER_NAME =_T("");
					VEH_NUM = _T("");
					TYPE = 0;
				}

				const IR_Partner & operator =(const IR_Partner &partner)
				{
					IR_ID = partner.IR_ID;
					NOTIFY_DATE = partner.NOTIFY_DATE;
					ARRI_DATE = partner.ARRI_DATE;
					DEPART_DATE = partner.DEPART_DATE;
					OFFICER_NAME =partner.OFFICER_NAME;
					VEH_NUM =  partner.VEH_NUM;
					TYPE = partner.TYPE;
					return *this;
				}
		};

		virtual void GetPartner() { }

		// Constructor to initialize the members

		long IR_ID;
		long ELS_ID1;
		long ELS_ID2;
		BYTE TEM_AP_STATUS;
		BYTE ZONE_ID;
		BYTE TYPE;
		long START_TIME;
		CString ROAD_NAME;
		float UP_POINT;
		float DN_POINT;
		long UP_LINK_ID;
		long DN_LINK_ID;
		float DIST_TO_LINK_UPNODE;
		double START_X_COOR;
		double START_Y_COOR;
		double END_X_COOR;
		double END_Y_COOR;
		BYTE LOC_TYPE;
		BYTE LOC_CODE;
		BYTE VERI_STATE;
		CString LANE_BLOCKAGE;
		CString CAM_ID;
		BYTE SOURCE;
		CString SOURCE_OTH;
		CString COMMENTS;
		short SITUATION;						//WangDa added for Misc IR for MCE version
		CString CONG_END_LOCATION;				//WangDa added for MCE version
		long END_TIME;
		BYTE DIR;
		long CAUSE;
		CString LOC_DETAIL;
		long UP_NODE_ID;
		long DN_NODE_ID;
		CString UP_NODE_DESC;
		CString DN_NODE_DESC;
		long UP_NODE_SITE_ID;
		long DN_NODE_SITE_ID;
		long DIST_TO_UPNODE;
		BYTE CONGT_STATUS;
		long CONGT_START_TIME;
		long CONGT_END_TIME;
		float Q_END_POINT;
		double Q_END_X_COOR;
		double Q_END_Y_COOR;
		double TUNNEL_X_COOR;
		double TUNNEL_Y_COOR;
		bool simulated;
		CArray<IR_Partner,IR_Partner> Partner;
		bool bCreateIR;
		bool bIrSaveButton;
		bool waiting_els;

		CString FAX_COMMENTS;
		bool DISPATCHED_VRS;
		bool DISPATCHED_LTM;
		long DISPATCH_VRS_TIME;
		long DISPATCH_LTM_TIME;

		//Newly added for enhancement phase 1
		bool important;
		long DISPLAY_IR_ID;

		CString toString()
		{
			CString res = "";
			res =
				"IR_ID = " + StringUtil::toString(IR_ID) +
				"ELS_ID1 = " + StringUtil::toString(ELS_ID1) +
				"ELS_ID2 = " + StringUtil::toString(ELS_ID2) +
				"TEM_AP_STATUS = " + StringUtil::toString(TEM_AP_STATUS) +
				"ZONE_ID = " + StringUtil::toString(ZONE_ID) +
				"TYPE = " + StringUtil::toString(TYPE) +
				"START_TIME = " + StringUtil::toString(START_TIME) +
				"ROAD_NAME = " + ROAD_NAME +
				"UP_POINT = " + StringUtil::toString(UP_POINT) +
				"DN_POINT = " + StringUtil::toString(DN_POINT) +
				"UP_LINK_ID = " + StringUtil::toString(UP_LINK_ID) +
				"DN_LINK_ID = " + StringUtil::toString(DN_LINK_ID) +
				"DIST_TO_LINK_UPNODE = " + StringUtil::toString(DIST_TO_LINK_UPNODE) +
				"START_X_COOR = " + StringUtil::toString(START_X_COOR) +
				"START_Y_COOR = " + StringUtil::toString(START_Y_COOR) +
				"END_X_COOR = " + StringUtil::toString(END_X_COOR) +
				"END_Y_COOR = " + StringUtil::toString(END_Y_COOR);
			return res;
		}

		CIRDataBase()
		{
			IR_ID = 0;
			ELS_ID1 = 0;
			ELS_ID2 = 0;
			TEM_AP_STATUS = 0;
			ZONE_ID = 0;
			TYPE = 0;
			START_TIME = 0;
			ROAD_NAME = _T("");;
			UP_POINT = -99.0;
			DN_POINT = -99.0;
			UP_LINK_ID = 0;
			DN_LINK_ID = 0;
			DIST_TO_LINK_UPNODE = -1.0;
			START_X_COOR = 0.0;
			START_Y_COOR = 0.0;
			END_X_COOR = 0.0;
			END_Y_COOR = 0.0;
			LOC_TYPE = -1;
			LOC_CODE = -1;
			VERI_STATE = 0;
			LANE_BLOCKAGE = _T("");
			CAM_ID = _T("");
			SOURCE = 0;
			SOURCE_OTH = _T("");
			COMMENTS = _T("");
			SITUATION =  0;			//WangDa added for Misc IR for MCE version
			END_TIME = 0;
			DIR = -1;
			CAUSE = -1;
			LOC_DETAIL= _T("");
			UP_NODE_ID = 0;
			DN_NODE_ID= 0;
			UP_NODE_DESC = _T("");
			DN_NODE_DESC = _T("");
			UP_NODE_SITE_ID = 0;
			DN_NODE_SITE_ID = 0;
			DIST_TO_UPNODE = -1;
			CONGT_STATUS = 0;
			CONGT_START_TIME = 0;
			CONGT_END_TIME = 0;
			Q_END_POINT = -99.0;
			Q_END_X_COOR = -1.0;
			Q_END_Y_COOR = -1.0;
			simulated = false;
			bCreateIR = false;
			bIrSaveButton = true;
			waiting_els = false;
			FAX_COMMENTS = _T("");
			DISPATCHED_VRS = false;
			DISPATCHED_LTM = false;
			DISPATCH_VRS_TIME = 0;
			DISPATCH_LTM_TIME = 0;

			TUNNEL_X_COOR = 0.0;
			TUNNEL_Y_COOR = 0.0;

			important = false;
			DISPLAY_IR_ID = -1;
		}

		const CIRDataBase & operator =(const CIRDataBase &ir_base)
		{
			IR_ID = ir_base.IR_ID;
			ELS_ID1 = ir_base.ELS_ID1;
			ELS_ID2 = ir_base.ELS_ID2;
			TEM_AP_STATUS = ir_base.TEM_AP_STATUS;
			ZONE_ID = ir_base.ZONE_ID;
			TYPE = ir_base.TYPE;
			START_TIME = ir_base.START_TIME;
			ROAD_NAME = ir_base.ROAD_NAME;
			UP_POINT = ir_base.UP_POINT;
			DN_POINT = ir_base.DN_POINT;
			UP_LINK_ID = ir_base.UP_LINK_ID;
			DN_LINK_ID = ir_base.DN_LINK_ID;
			DIST_TO_LINK_UPNODE = ir_base.DIST_TO_LINK_UPNODE;
			START_X_COOR = ir_base.START_X_COOR;
			START_Y_COOR = ir_base.START_Y_COOR;
			END_X_COOR = ir_base.END_X_COOR;
			END_Y_COOR = ir_base.END_Y_COOR;
			LOC_TYPE = ir_base.LOC_TYPE;
			LOC_CODE = ir_base.LOC_CODE;
			VERI_STATE = ir_base.VERI_STATE;
			LANE_BLOCKAGE = ir_base.LANE_BLOCKAGE;
			CAM_ID = ir_base.CAM_ID;
			SOURCE = ir_base.SOURCE;
			SOURCE_OTH = ir_base.SOURCE_OTH;
			COMMENTS = ir_base.COMMENTS;
			SITUATION = ir_base.SITUATION;							//WangDa added for Misc IR for MCE version
			END_TIME = ir_base.END_TIME;
			DIR = ir_base.DIR;
			CAUSE = ir_base.CAUSE;
			LOC_DETAIL= ir_base.LOC_DETAIL;
			UP_NODE_ID = ir_base.UP_NODE_ID;
			DN_NODE_ID= ir_base.DN_NODE_ID;
			UP_NODE_DESC = ir_base.UP_NODE_DESC;
			DN_NODE_DESC = ir_base.DN_NODE_DESC;
			UP_NODE_SITE_ID = ir_base.UP_NODE_SITE_ID;
			DN_NODE_SITE_ID = ir_base.DN_NODE_SITE_ID;
			DIST_TO_UPNODE = ir_base.DIST_TO_UPNODE;
			CONGT_STATUS = ir_base.CONGT_STATUS;
			CONGT_START_TIME = ir_base.CONGT_START_TIME;
			CONGT_END_TIME = ir_base.CONGT_END_TIME;
			Q_END_POINT = ir_base.Q_END_POINT;
			Q_END_X_COOR = ir_base.Q_END_X_COOR;
			Q_END_Y_COOR = ir_base.Q_END_Y_COOR;
			simulated = ir_base.simulated;
			bCreateIR = ir_base.bCreateIR;
			bIrSaveButton = ir_base.bIrSaveButton;
			TUNNEL_X_COOR = ir_base.TUNNEL_X_COOR;
			TUNNEL_Y_COOR = ir_base.TUNNEL_Y_COOR;
			waiting_els   = ir_base.waiting_els;

			FAX_COMMENTS = ir_base.FAX_COMMENTS;
			DISPATCHED_VRS = ir_base.DISPATCHED_VRS;
			DISPATCHED_LTM = ir_base.DISPATCHED_LTM;
			DISPATCH_VRS_TIME = ir_base.DISPATCH_VRS_TIME;
			DISPATCH_LTM_TIME = ir_base.DISPATCH_LTM_TIME;

			important = ir_base.important;
			DISPLAY_IR_ID = ir_base.DISPLAY_IR_ID;
			return *this;
		}
};

class IRListData
{
	public:
		long IR_ID;
		long ELS_ID;
		long ELS_ID2;  //  for KPE by yxb 01/10/2005
		BYTE Type;
		BYTE State;
		long Start_Time;
		long End_Time;
		CString Road_Name;
		BYTE DIR;
		short IP_Status;
		bool Simulated;
		bool Important;
		BYTE Zone;
		CString CAM_ID;
		float DP_KM_MARK;
		BYTE LOC_TYPE;
		BYTE LOC_CODE;

		double DP_X;
		double DP_Y;
		CString LANE_BLOCKAGE;
		CString Comments;
		double TUNNEL_X;
		double TUNNEL_Y;

		bool bZone; // used for filtering
		bool bType; // used for filtering

		int  nLoc_Type; // prioritize purpose
		int  nLoc_Code;
		double Lane_Ratio;
		double nSum;

		long Dispatch_VRS_Time;
		long Dispatch_LTM_Time;
		long displayIrId;

		double Max_Q_Length;

		CString congEndLocation;		//WangDa added for MCE version

		IRListData()
		{
			IR_ID = 0;
			ELS_ID = 0;
			ELS_ID2 = 0;    //  for KPE by yxb 01/10/2005
			Type = 0;
			State = 0;
			Start_Time = 0;
			End_Time  = 0;
			Road_Name = _T("");
			DIR = 1;
			IP_Status = 0;
			Simulated = false;
			Important = false;
			Zone = 0;
			CAM_ID = _T("");
			DP_KM_MARK = 0.0;
			DP_X  = 0.0;
			DP_Y  = 0.0;
			bZone = false;
			bType = false;
			LOC_TYPE = 0;
			LOC_CODE = 0;
			LANE_BLOCKAGE = _T("");

			nLoc_Type = 0;
			nLoc_Code = 0;
			Lane_Ratio = 0.0;
			nSum =  0.0;
			Max_Q_Length = 0.0;

			Comments = _T("");

			TUNNEL_X = 0.0;
			TUNNEL_Y = 0.0;

			Dispatch_VRS_Time = 0;
			Dispatch_LTM_Time = 0;
			displayIrId = -1;
			congEndLocation = _T("");	//WangDa added for MCE version
		}

		const IRListData & operator =(const IRListData &ir_listdata)
		{
			IR_ID = ir_listdata.IR_ID;
			ELS_ID = ir_listdata.ELS_ID;
			ELS_ID2 = ir_listdata.ELS_ID2; //  for KPE by yxb 01/10/2005
			Type = ir_listdata.Type;
			State = ir_listdata.State;

			Start_Time = ir_listdata.Start_Time;
			End_Time  = ir_listdata.End_Time;
			Road_Name = ir_listdata.Road_Name;
			DIR = ir_listdata.DIR;
			IP_Status = ir_listdata.IP_Status;
			Simulated = ir_listdata.Simulated;
			Important = ir_listdata.Important;
			Zone = ir_listdata.Zone;
			CAM_ID = ir_listdata.CAM_ID;
			DP_KM_MARK = ir_listdata.DP_KM_MARK;
			DP_X  = ir_listdata.DP_X;
			DP_Y  = ir_listdata.DP_Y;
			bZone = ir_listdata.bZone;
			bType = ir_listdata.bType;
			LOC_TYPE = ir_listdata.LOC_TYPE;
			LOC_CODE = ir_listdata.LOC_CODE;
			LANE_BLOCKAGE = ir_listdata.LANE_BLOCKAGE;

			nLoc_Type = ir_listdata.nLoc_Type;
			nLoc_Code = ir_listdata.nLoc_Code;
			Lane_Ratio = ir_listdata.Lane_Ratio;
			nSum       = ir_listdata.nSum;
			Comments = ir_listdata.Comments;

			Max_Q_Length = ir_listdata.Max_Q_Length;

			TUNNEL_X = ir_listdata.TUNNEL_X;
			TUNNEL_Y = ir_listdata.TUNNEL_Y;

			Dispatch_VRS_Time = ir_listdata.Dispatch_VRS_Time;
			Dispatch_LTM_Time = ir_listdata.Dispatch_LTM_Time;

			displayIrId = ir_listdata.displayIrId;

			return *this;
		}

		bool IsJunctionSubIr() const
		{
			return (displayIrId != -1);
		}
};

class IRSpeedListData{
	public:
		long irId;
		double speed;
		CString colorType;

		IRSpeedListData()
		{
			irId = 0;
			speed = 0.0;
			colorType = _T("");
		}

		const IRSpeedListData & operator =(const IRSpeedListData &ir_speed_listdata)
		{
			irId = ir_speed_listdata.irId;
			speed = ir_speed_listdata.speed;
			colorType = ir_speed_listdata.colorType;
			return *this;
		}
};

#endif // !defined(AFX_IRDATABASE_H__62A4C99B_EBF8_4BDF_87C5_923FFB172CF9__INCLUDED_)
