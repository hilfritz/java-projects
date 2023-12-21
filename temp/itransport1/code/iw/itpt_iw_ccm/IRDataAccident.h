// IRDataAccident.h: interface for the CIRDataAccident class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_IRDATAACCIDENT_H__B38179F8_5E1A_4A73_988E_C837E00F590E__INCLUDED_)
#define AFX_IRDATAACCIDENT_H__B38179F8_5E1A_4A73_988E_C837E00F590E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "IRDataBase.h"

class CIRDataAccident : public CIRDataBase
{
public:
    long START_TIME;
    BYTE ACC_TYPE;
    CString ACC_TYPE_OTH;
    BYTE ROAD_STATE;
    short FATAL_NO;
	short SERIOUS_NO;
    short SLIGHT_NO;
    CString DAMAGE;
	long TIME_OF_REMOVAL;
    BYTE DANGER_TYPE;
    CString DANGER_TYPE_OTH;
    IR_Tow_Seq irtow;
	short NO_OF_VEH;

	// Constructor to initialize members
	CIRDataAccident()
	{
		START_TIME = 0;
		ACC_TYPE = 0;
		ACC_TYPE_OTH = _T("");
		ROAD_STATE = 0;
		FATAL_NO = 0;
		SERIOUS_NO = 0;
		SLIGHT_NO = 0;
		DAMAGE = _T("");
		DANGER_TYPE = 0;
		DANGER_TYPE_OTH = _T("");
		TIME_OF_REMOVAL = 0;
		NO_OF_VEH = 1;
    }
	const CIRDataAccident & operator =(const CIRDataAccident &ir_acc)
	{
		START_TIME = ir_acc.START_TIME;
		ACC_TYPE = ir_acc.ACC_TYPE;
		ACC_TYPE_OTH = ir_acc.ACC_TYPE_OTH;
		ROAD_STATE = ir_acc.ROAD_STATE;
		FATAL_NO = ir_acc.FATAL_NO;
		SERIOUS_NO = ir_acc.SERIOUS_NO;
		SLIGHT_NO = ir_acc.SLIGHT_NO;
		DAMAGE = ir_acc.DAMAGE;
		DANGER_TYPE = ir_acc.DANGER_TYPE;
		DANGER_TYPE_OTH = ir_acc.DANGER_TYPE_OTH;
		TIME_OF_REMOVAL = ir_acc.TIME_OF_REMOVAL;
		NO_OF_VEH = ir_acc.NO_OF_VEH;
		return *this;
	}
};

class CIRDataObstacle : public CIRDataBase
{
public:
		long IR_ID;
		long START_TIME;
		short OBSTACLE_TYPE;
		CString OBSTACLE_TYPE_OTH;
		long TIME_OF_REMOVAL;

		IR_Tow_Seq irtow;

		CIRDataObstacle()
		{
			IR_ID = 0;
			START_TIME = 0;
			OBSTACLE_TYPE = 0;
			OBSTACLE_TYPE_OTH = _T("");
			TIME_OF_REMOVAL = 0;
		}

		const CIRDataObstacle & operator =(const CIRDataObstacle &ir_obs)
		{
			IR_ID = ir_obs.IR_ID;
			START_TIME = ir_obs.START_TIME;
			OBSTACLE_TYPE = ir_obs.OBSTACLE_TYPE;
			OBSTACLE_TYPE_OTH = ir_obs.OBSTACLE_TYPE_OTH;
			TIME_OF_REMOVAL = ir_obs.TIME_OF_REMOVAL;

			return *this;
		}
};

class CIRDataRoadWork: public CIRDataBase
{
public:

		long IR_ID;
		long START_TIME;
		CString WK_PERMIT_NO;
		CString CONTRACT_COMPANY;
		CString SITE_SUPER_NAME;
		CString SITE_SUPER_NO;
		BYTE RD_WK_TYPE;
		CString RD_WK_TYPE_DESC;
		IR_Tow_Seq irtow;

		CIRDataRoadWork()
		{
			IR_ID = 0;
			START_TIME = 0;
			WK_PERMIT_NO = _T("");
			CONTRACT_COMPANY = _T("");
			SITE_SUPER_NAME = _T("");
			SITE_SUPER_NO = _T("");
			RD_WK_TYPE = 0;
			RD_WK_TYPE_DESC = _T("");
		}

		const CIRDataRoadWork & operator =(const CIRDataRoadWork &ir_rdwk)
		{
			IR_ID = ir_rdwk.IR_ID;
			START_TIME = ir_rdwk.START_TIME;
			WK_PERMIT_NO = ir_rdwk.WK_PERMIT_NO;
			CONTRACT_COMPANY = ir_rdwk.CONTRACT_COMPANY;
			SITE_SUPER_NAME = ir_rdwk.SITE_SUPER_NAME;
			SITE_SUPER_NO = ir_rdwk.SITE_SUPER_NO;
			RD_WK_TYPE = ir_rdwk.RD_WK_TYPE;
			RD_WK_TYPE_DESC = ir_rdwk.RD_WK_TYPE_DESC;

			return *this;
		}
};

class CIRDataSlowTraffic:public CIRDataBase
{
public:
			long IR_ID;
			long START_TIME;
			BYTE TRAFFIC_STATE;
			long CUMU_CONGT;

			CIRDataSlowTraffic()
			{
				IR_ID = 0;
				START_TIME = 0;
				TRAFFIC_STATE = 0;
				CUMU_CONGT = 0;
			}

			const CIRDataSlowTraffic & operator =(const CIRDataSlowTraffic &ir_sltr)
			{
				IR_ID = ir_sltr.IR_ID;
				START_TIME = ir_sltr.START_TIME;
				TRAFFIC_STATE = ir_sltr.TRAFFIC_STATE;
				CUMU_CONGT = ir_sltr.CUMU_CONGT;

				return *this;
			}
};

class CIRDataUnattendedVehicle: public CIRDataBase
{
public:
			long IR_ID;
			long START_TIME;
			CString DAMAGE;
			BYTE DANGER_TYPE;
			CString DANGER_TYPE_OTH;
			CString VALUABLE;
			BYTE CL_BY_TP;
			CString CL_TP_OFFICER;
			CString OTH;
			long TIME_OF_REMOVAL;
			IR_Tow_Seq irtow;

			CIRDataUnattendedVehicle()
			{
				IR_ID = 0;
				START_TIME = 0;
				DAMAGE = _T("");
				DANGER_TYPE = 0;
				DANGER_TYPE_OTH = _T("");
				VALUABLE = _T("");
				CL_BY_TP = 0;
				CL_TP_OFFICER = _T("");
				OTH = _T("");
				TIME_OF_REMOVAL = 0;
			}

			const CIRDataUnattendedVehicle & operator =(const CIRDataUnattendedVehicle &ir_uatv)
			{
				IR_ID = ir_uatv.IR_ID;
				START_TIME = ir_uatv.START_TIME;
				DAMAGE = ir_uatv.DAMAGE;
				DANGER_TYPE = ir_uatv.DANGER_TYPE;
				DANGER_TYPE_OTH = ir_uatv.DANGER_TYPE_OTH;
				VALUABLE = ir_uatv.VALUABLE;
				CL_BY_TP = ir_uatv.CL_BY_TP;
				CL_TP_OFFICER = ir_uatv.CL_TP_OFFICER;
				OTH = ir_uatv.OTH;
				TIME_OF_REMOVAL = ir_uatv.TIME_OF_REMOVAL;

				return *this;
			}
};

class CIRDataVehicleBreakdown: public CIRDataBase
{
public:
		long IR_ID;
		long START_TIME;
		CString DAMAGE;
		BYTE DANGER_TYPE;
		CString DANGER_TYPE_OTH;
		BYTE BREAKDOWN_TYPE;
		CString BREAKDOWN_TYPE_OTH;
		long TIME_OF_REMOVAL;

		IR_Tow_Seq irtow;

		CIRDataVehicleBreakdown()
		{
			IR_ID = 0;
			START_TIME = 0;
			DAMAGE = _T("");
			DANGER_TYPE = 0;
			DANGER_TYPE_OTH = _T("");
			BREAKDOWN_TYPE = 0;
			BREAKDOWN_TYPE_OTH = _T("");
			TIME_OF_REMOVAL = 0;
		}
		const CIRDataVehicleBreakdown & operator =(const CIRDataVehicleBreakdown &ir_vebr)
		{
			IR_ID = ir_vebr.IR_ID;
			START_TIME = ir_vebr.START_TIME;
			DAMAGE = ir_vebr.DAMAGE;
			DANGER_TYPE = ir_vebr.DANGER_TYPE;
			DANGER_TYPE_OTH = ir_vebr.DANGER_TYPE_OTH;
			BREAKDOWN_TYPE = ir_vebr.BREAKDOWN_TYPE;
			BREAKDOWN_TYPE_OTH = ir_vebr.BREAKDOWN_TYPE_OTH;
			TIME_OF_REMOVAL = ir_vebr.TIME_OF_REMOVAL;
			return *this;
		}
};

class CIRDataWeather: public CIRDataBase
{
public:
		long IR_ID;
		long START_TIME;
		BYTE WEATHER_EVENT;
		BYTE WEATHER_DETAIL;
		BYTE OPINION;
		BYTE VISIBILITY;

		CIRDataWeather()
		{
			IR_ID = 0;
			START_TIME = 0;
			WEATHER_EVENT = 0;
			WEATHER_DETAIL = 0;
			OPINION = 0;
			VISIBILITY = 0;
		}

		const CIRDataWeather & operator =(const CIRDataWeather &ir_weather)
		{
			IR_ID = ir_weather.IR_ID;
			START_TIME = ir_weather.START_TIME;
			WEATHER_EVENT = ir_weather.WEATHER_EVENT;
			WEATHER_DETAIL = ir_weather.WEATHER_DETAIL;
			OPINION = ir_weather.OPINION;
			VISIBILITY = ir_weather.VISIBILITY;
			return *this;
		}
};

class CIRDataDiversion: public CIRDataBase
{
public:
		BYTE nouse;//no use, just a placeholder

		CIRDataDiversion()
		{
			nouse = 0;
		}
};

class CIRDataMiscellaneous:public CIRDataBase
{
public:
		BYTE nouse;//no use, just a placeholder
		IR_Tow_Seq irtow;

		CIRDataMiscellaneous() {
		nouse = 0;
		}
};

class CIRDataRoadBlock:public CIRDataBase
{
public:
		BYTE nouse;//no use, just a placeholder

		CIRDataRoadBlock()
		{
			nouse = 0;
		}
};

class CIRDataFire:public CIRDataBase
{
public:
		BYTE nouse;//no use, just a placeholder

		CIRDataFire()
		{
			nouse = 0;
		}
};

class CIRDataPlantFailure:public CIRDataBase
{
public:
	    long IR_ID;
        long  START_TIME;
		short failure_type;//0--power outage, 1--CO buildup

		CIRDataPlantFailure()
		{
	     IR_ID= 0;
         START_TIME=0;
		 failure_type=0;
		}

        const CIRDataPlantFailure & operator =(const CIRDataPlantFailure &ir_plantfailure)
		{
			IR_ID = ir_plantfailure.IR_ID;
			START_TIME = ir_plantfailure.START_TIME;
			failure_type = ir_plantfailure.failure_type;
			return *this;
		}
};

class CIRDataReverseFlow:public CIRDataBase
{
public:
		BYTE nouse;//no use, just a placeholder

		CIRDataReverseFlow()
		{
			nouse = 0;
		}
};

///////////////////////////

#endif // !defined(AFX_IRDATAACCIDENT_H__B38179F8_5E1A_4A73_988E_C837E00F590E__INCLUDED_)
