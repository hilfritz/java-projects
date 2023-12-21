// TechAlarmData.h: interface for the CTechAlarmData class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TECHALARMDATA_H__89356CF6_E756_44E7_B438_A548788161B9__INCLUDED_)
#define AFX_TECHALARMDATA_H__89356CF6_E756_44E7_B438_A548788161B9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CTechAlarmData
{
public:
	BYTE zoneId;
	bool bZone;
	CTechAlarmData() 
	{
		zoneId = 0;
		bZone = false;
	}
};

class CCM_Tech_Alarm_GLIDE: public CTechAlarmData {
public:
	CString alarm_id;
	long source_id;
	long node_id;
	long alarm_type;
	CString frn;

	CString status;
	long ackDate;
	long detectDate;
	long clearDate;
	short count;
	CString userId;
	BYTE glid_userid;
	unsigned long raw_alarm_id;
	CString remarks;
	CString desc;

// added for UMH -------------
	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString UMH_remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;
	CString sDup;

	bool bEquip;
	bool bSource;
	bool bDuration; // for historical use

	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

	CCM_Tech_Alarm_GLIDE()
	{
		alarm_id = _T("");
		source_id = 0;
		node_id = 0;
		alarm_type = 0;
		frn =_T("");
		zoneId = 0;
		status = _T("");
		ackDate = 0;
		detectDate = 0;
		clearDate = 0;
		count = 0;
		userId = _T("");
		glid_userid = 0;
		raw_alarm_id = 0;
		remarks = _T("");
		desc = _T("");

		UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		UMH_remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");

		sDup = _T("");
		bSource = false;
		bZone   = false;
		bDuration = false;
		bEquip = false;

		caller_origin = 1; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const CCM_Tech_Alarm_GLIDE & operator = (const CCM_Tech_Alarm_GLIDE &taGLIDE)
	{
		alarm_id = taGLIDE.alarm_id;
		source_id = taGLIDE.source_id;
		node_id = taGLIDE.node_id;
		alarm_type = taGLIDE.alarm_type;
		frn =taGLIDE.frn;
		zoneId = taGLIDE.zoneId;
		status = taGLIDE.status;
		ackDate = taGLIDE.ackDate;
		detectDate = taGLIDE.detectDate;
		clearDate = taGLIDE.clearDate;
		count = taGLIDE.count;
		userId = taGLIDE.userId;
		glid_userid = taGLIDE.glid_userid;
		raw_alarm_id = taGLIDE.raw_alarm_id;
		remarks = taGLIDE.remarks;
		desc = taGLIDE.desc;

		bSource = taGLIDE.bSource;
		bZone   = taGLIDE.bZone;
		bDuration = taGLIDE.bDuration;
		bEquip = taGLIDE.bEquip;

		UMH_send_flag = taGLIDE.UMH_send_flag;
		report_time = taGLIDE.report_time;
		work_order_priority = taGLIDE.work_order_priority;
		reported_failure_class = taGLIDE.reported_failure_class;
		UMH_remarks = taGLIDE.UMH_remarks;
		reported_by = taGLIDE.reported_by;

		caller_name = taGLIDE.caller_name;
		caller_contact_no = taGLIDE.caller_contact_no;
		caller_time = taGLIDE.caller_time;
		cso_name = taGLIDE.cso_name;
		sDup  = taGLIDE.sDup;

		caller_origin = taGLIDE.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

		return *this;
	}
};

class CCM_Tech_Alarm_EMAS: public CTechAlarmData{
public:
	CString alarm_id;
	CString userId;

	long detectDate;
	long ackDate;
	long clearDate;

	CString status;
	CString equipmentId;
	CString alarmCode;
	CString freeText;
	CString desc;
	CString source;

// added for UMH -------------
	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

// For filter use------------------
	bool bSource;
	bool bEquip;
	bool bDuration; // for historical use

	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

	CCM_Tech_Alarm_EMAS()
	{
		alarm_id = _T("");
		userId = _T("");
		zoneId = 0;

		detectDate = 0;
		ackDate = 0;
		clearDate = 0;

		status = _T("");
		equipmentId = _T("");
		alarmCode = _T("") ;
		freeText = _T("");
		desc = _T("");
		source = "EMAS";

		bSource = false;
		bZone   = false;
		bEquip  = false;
		bDuration = false;

		UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");

		caller_origin = 1; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const CCM_Tech_Alarm_EMAS & operator = (const CCM_Tech_Alarm_EMAS &tech_alarm)
	{
		ackDate = tech_alarm.ackDate;
		alarm_id= tech_alarm.alarm_id;
		alarmCode = tech_alarm.alarmCode;
		bEquip = tech_alarm.bEquip;
		bSource = tech_alarm.bSource;
		bZone = tech_alarm.bZone;
		clearDate = tech_alarm.clearDate;
		desc  = tech_alarm.desc;
		detectDate = tech_alarm.detectDate;
		equipmentId = tech_alarm.equipmentId;

		freeText = tech_alarm.freeText;
		source = tech_alarm.source;
		status = tech_alarm.status;
		userId = tech_alarm.userId;
		zoneId = tech_alarm.zoneId;

		bSource = tech_alarm.bSource;
		bZone   = tech_alarm.bZone;
		bEquip  = tech_alarm.bEquip;
		bDuration = tech_alarm.bDuration;

		UMH_send_flag = tech_alarm.UMH_send_flag;
		report_time = tech_alarm.report_time;
		work_order_priority = tech_alarm.work_order_priority;
		reported_failure_class = tech_alarm.reported_failure_class;
		remarks = tech_alarm.remarks;
		reported_by = tech_alarm.reported_by;

		caller_name = tech_alarm.caller_name;
		caller_contact_no = tech_alarm.caller_contact_no;
		caller_time = tech_alarm.caller_time;
		cso_name = tech_alarm.cso_name;

		sDup = tech_alarm.sDup;

		caller_origin = tech_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		return *this;
	}
};

class CCM_Tech_Alarm_EA: public CTechAlarmData
{
	public:
		CString alarm_id;
		CString userId;

		long detectDate;
		long ackDate;
		long clearDate;

		CString status;
		CString equipmentId;
		CString alarmCode;
		CString freeText;
		CString desc;
		CString source;

		//For UMH use
		CString UMH_send_flag;
		long  report_time;
		BYTE work_order_priority;

		CString reported_failure_class;
		CString problem_code;
		CString remarks;
		CString reported_by;

		CString caller_name;
		CString caller_contact_no;
		long caller_time;
		CString cso_name;

		CString sDup;
		// For filter use------------------
		bool bSource;
		bool bEquip;
		bool bDuration; // for historical use

		int caller_origin;

		CCM_Tech_Alarm_EA()
		{
			alarm_id = _T("");
			userId = _T("");
			zoneId = 0;

			detectDate = 0;
			ackDate = 0;
			clearDate = 0;

			status = _T("");
			equipmentId = _T("");
			alarmCode = _T("") ;
			freeText = _T("");
			desc = _T("");
			source = "EA";

			bSource = false;
			bZone   = false;
			bEquip  = false;
			bDuration = false;

			UMH_send_flag = _T("");
			report_time = 0;
			work_order_priority = 0;
			reported_failure_class = _T("");
			remarks = _T("");
			reported_by = _T("");

			caller_name = _T("");
			caller_contact_no = _T("");
			caller_time = 0;
			cso_name = _T("");
			sDup = _T("");
			problem_code = _T("");

			caller_origin = 1;
		}

		const CCM_Tech_Alarm_EA & operator = (const CCM_Tech_Alarm_EA &tech_alarm)
		{
			ackDate = tech_alarm.ackDate;
			alarm_id= tech_alarm.alarm_id;
			alarmCode = tech_alarm.alarmCode;
			bEquip = tech_alarm.bEquip;
			bSource = tech_alarm.bSource;
			bZone = tech_alarm.bZone;
			clearDate = tech_alarm.clearDate;
			desc  = tech_alarm.desc;
			detectDate = tech_alarm.detectDate;
			equipmentId = tech_alarm.equipmentId;

			freeText = tech_alarm.freeText;
			source = tech_alarm.source;
			status = tech_alarm.status;
			userId = tech_alarm.userId;
			zoneId = tech_alarm.zoneId;

			bSource = tech_alarm.bSource;
			bZone   = tech_alarm.bZone;
			bEquip  = tech_alarm.bEquip;
			bDuration = tech_alarm.bDuration;

			UMH_send_flag = tech_alarm.UMH_send_flag;
			report_time = tech_alarm.report_time;
			work_order_priority = tech_alarm.work_order_priority;
			reported_failure_class = tech_alarm.reported_failure_class;
			problem_code = tech_alarm.problem_code;
			remarks = tech_alarm.remarks;
			reported_by = tech_alarm.reported_by;

			caller_name = tech_alarm.caller_name;
			caller_contact_no = tech_alarm.caller_contact_no;
			caller_time = tech_alarm.caller_time;
			cso_name = tech_alarm.cso_name;

			sDup = tech_alarm.sDup;

			caller_origin = tech_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			return *this;
		}

		CString toString()
		{
			return "Alarm id = " + alarm_id +
				"\nEquipment id = " + equipmentId +
				"\nAlarm code = " + alarmCode +
				"\nZone id = " + StringUtil::toString(zoneId);
		}
};

class CCM_Tech_Alarm_Itpt: public CTechAlarmData
{
	public:
		CString alarm_id;
		CString userId;

		long detectDate;
		long ackDate;
		long clearDate;

		CString status;
		CString equipmentId;
		CString alarmCode;
		CString freeText;
		CString desc;
		CString source;

		//For UMH use
		CString UMH_send_flag;
		long  report_time;
		BYTE work_order_priority;

		CString reported_failure_class;
		CString problem_code;
		CString remarks;
		CString reported_by;

		CString caller_name;
		CString caller_contact_no;
		long caller_time;
		CString cso_name;

		CString sDup;
		// For filter use------------------
		bool bSource;
		bool bEquip;
		bool bDuration; // for historical use

		int caller_origin;

		CCM_Tech_Alarm_Itpt()
		{
			alarm_id = _T("");
			userId = _T("");
			zoneId = 0;

			detectDate = 0;
			ackDate = 0;
			clearDate = 0;

			status = _T("");
			equipmentId = _T("");
			alarmCode = _T("") ;
			freeText = _T("");
			desc = _T("");
			source = "ITPT";

			bSource = false;
			bZone   = false;
			bEquip  = false;
			bDuration = false;

			UMH_send_flag = _T("");
			report_time = 0;
			work_order_priority = 0;
			reported_failure_class = _T("");
			remarks = _T("");
			reported_by = _T("");

			caller_name = _T("");
			caller_contact_no = _T("");
			caller_time = 0;
			cso_name = _T("");
			sDup = _T("");
			problem_code = _T("");

			caller_origin = 1;
		}

		const CCM_Tech_Alarm_Itpt & operator = (const CCM_Tech_Alarm_Itpt &tech_alarm)
		{
			ackDate = tech_alarm.ackDate;
			alarm_id= tech_alarm.alarm_id;
			alarmCode = tech_alarm.alarmCode;
			bEquip = tech_alarm.bEquip;
			bSource = tech_alarm.bSource;
			bZone = tech_alarm.bZone;
			clearDate = tech_alarm.clearDate;
			desc  = tech_alarm.desc;
			detectDate = tech_alarm.detectDate;
			equipmentId = tech_alarm.equipmentId;

			freeText = tech_alarm.freeText;
			source = tech_alarm.source;
			status = tech_alarm.status;
			userId = tech_alarm.userId;
			zoneId = tech_alarm.zoneId;

			bSource = tech_alarm.bSource;
			bZone   = tech_alarm.bZone;
			bEquip  = tech_alarm.bEquip;
			bDuration = tech_alarm.bDuration;

			UMH_send_flag = tech_alarm.UMH_send_flag;
			report_time = tech_alarm.report_time;
			work_order_priority = tech_alarm.work_order_priority;
			reported_failure_class = tech_alarm.reported_failure_class;
			problem_code = tech_alarm.problem_code;
			remarks = tech_alarm.remarks;
			reported_by = tech_alarm.reported_by;

			caller_name = tech_alarm.caller_name;
			caller_contact_no = tech_alarm.caller_contact_no;
			caller_time = tech_alarm.caller_time;
			cso_name = tech_alarm.cso_name;

			sDup = tech_alarm.sDup;

			caller_origin = tech_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			return *this;
		}

		CString toString()
		{
			return "Alarm id = " + alarm_id +
				"\nEquipment id = " + equipmentId +
				"\nAlarm code = " + alarmCode +
				"\nZone id = " + StringUtil::toString(zoneId);
		}
};

class Reading_Alarm_Fire: public CTechAlarmData {
public:
	CString alarm_id;
	long detectDate;
	long ackTime;
	long clearTime;
    CString userId;
    CString equipmentId;
    CString alarmCode;
    CString freeText;
    CString status;
	CString alarm_description;

	bool bEquip;
   	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

	Reading_Alarm_Fire()
	{
			alarm_id = _T("");
			detectDate = 0;
			ackTime = 0;
			clearTime = 0;
			userId = _T("");
			equipmentId = _T("");
			alarmCode = _T("");
			freeText = _T("");
			status = _T("");
			alarm_description = _T("");
			zoneId = 0 ;

        bEquip = false;

       	UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");

		caller_origin = 1; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const Reading_Alarm_Fire & operator = (const Reading_Alarm_Fire &fire_alarm)
	{
			alarm_id = fire_alarm.alarm_id;
			detectDate = fire_alarm.detectDate;
			ackTime = fire_alarm.ackTime;
			clearTime = fire_alarm.clearTime;
			userId = fire_alarm.userId;
			equipmentId = fire_alarm.equipmentId;
			alarmCode = fire_alarm.alarmCode;
			freeText = fire_alarm.freeText;
			status = fire_alarm.status;
			alarm_description = fire_alarm.alarm_description;
            zoneId = fire_alarm.zoneId;

         bEquip = fire_alarm.bEquip;
     	UMH_send_flag = fire_alarm.UMH_send_flag;
		report_time = fire_alarm.report_time;
		work_order_priority = fire_alarm.work_order_priority;
		reported_failure_class = fire_alarm.reported_failure_class;
		remarks = fire_alarm.remarks;
		reported_by = fire_alarm.reported_by;

		caller_name = fire_alarm.caller_name;
		caller_contact_no = fire_alarm.caller_contact_no;
		caller_time = fire_alarm.caller_time;
		cso_name = fire_alarm.cso_name;

		sDup = fire_alarm.sDup;

		caller_origin = fire_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		return *this;
	}
};

class Reading_Alarm_PMCS: public CTechAlarmData {
public:
	CString alarm_id;
    long detectDate;
    long ackTime;
	long clearTime;
    CString userId;
    CString equipmentId;
    CString alarmCode;
    CString freeText;
    CString status;
	CString alarm_description;
	bool bEquip;

   	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	int caller_origin;

	Reading_Alarm_PMCS()
	{
		CString alarm_id = _T("");
		detectDate = 0;
		ackTime = 0;
		clearTime = 0;
		userId =  _T("");
		equipmentId = _T("");
		alarmCode = _T("");
		freeText = _T("");
		status = _T("");
		alarm_description = _T("");
        zoneId = 0;
		bEquip = false;

       	UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");

		 /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		caller_origin = 1;
	}

	const Reading_Alarm_PMCS & operator = (const Reading_Alarm_PMCS &reading_alarm)
	{
		ackTime = reading_alarm.ackTime;
		clearTime = reading_alarm.clearTime;
		alarm_id= reading_alarm.alarm_id;
		alarmCode = reading_alarm.alarmCode;
		detectDate = reading_alarm.detectDate;
		equipmentId = reading_alarm.equipmentId;

		freeText = reading_alarm.freeText;
		alarm_description = reading_alarm.alarm_description;

		userId = reading_alarm.userId;
		status = reading_alarm.status;
		bEquip = reading_alarm.bEquip;
        zoneId = reading_alarm.zoneId;

     	UMH_send_flag = reading_alarm.UMH_send_flag;
		report_time = reading_alarm.report_time;
		work_order_priority = reading_alarm.work_order_priority;
		reported_failure_class = reading_alarm.reported_failure_class;
		remarks = reading_alarm.remarks;
		reported_by = reading_alarm.reported_by;

		caller_name = reading_alarm.caller_name;
		caller_contact_no = reading_alarm.caller_contact_no;
		caller_time = reading_alarm.caller_time;
		cso_name =reading_alarm.cso_name;

		sDup = reading_alarm.sDup;

		/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		caller_origin = reading_alarm.caller_origin;

		return *this;
	}
};

class Reading_Alarm_ST: public CTechAlarmData {
public:
	CString alarm_id;
    long detectDate;
    long ackTime;
	long clearTime;
    CString userId;
    CString equipmentId;
    CString alarmCode;
    CString freeText;
    CString status;
	CString alarm_description;
	bool bEquip;

   	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

	Reading_Alarm_ST()
	{
		CString alarm_id = _T("");
		detectDate = 0;
		ackTime = 0;
		clearTime = 0;
		userId =  _T("");
		equipmentId = _T("");
		alarmCode = _T("");
		freeText = _T("");
		status = _T("");
		alarm_description = _T("");
        zoneId = 0;
		bEquip = false;

       	UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");

		caller_origin = 5; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const Reading_Alarm_ST & operator = (const Reading_Alarm_ST &reading_alarm)
	{
		ackTime = reading_alarm.ackTime;
		clearTime = reading_alarm.clearTime;
		alarm_id= reading_alarm.alarm_id;
		alarmCode = reading_alarm.alarmCode;
		detectDate = reading_alarm.detectDate;
		equipmentId = reading_alarm.equipmentId;

		freeText = reading_alarm.freeText;
		alarm_description = reading_alarm.alarm_description;

		userId = reading_alarm.userId;
		status = reading_alarm.status;
		bEquip = reading_alarm.bEquip;
        zoneId = reading_alarm.zoneId;

     	UMH_send_flag = reading_alarm.UMH_send_flag;
		report_time = reading_alarm.report_time;
		work_order_priority = reading_alarm.work_order_priority;
		reported_failure_class = reading_alarm.reported_failure_class;
		remarks = reading_alarm.remarks;
		reported_by = reading_alarm.reported_by;

		caller_name = reading_alarm.caller_name;
		caller_contact_no = reading_alarm.caller_contact_no;
		caller_time = reading_alarm.caller_time;
		cso_name =reading_alarm.cso_name;

		sDup = reading_alarm.sDup;

		caller_origin = reading_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		return *this;
	}
};

class CCM_Tech_Alarm_TTDThreshold: public CTechAlarmData {
public:
	CString alarm_id;
    CString userId;

    long detectDate;
    long ackTime;
    long clearDate;

     CString status;
     CString equipmentId;
     CString destination;
     long travelTime;
     long thresholdTime;

   	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

	 CCM_Tech_Alarm_TTDThreshold()
	{
		alarm_id = _T("");
		detectDate = 0;
		ackTime = 0;
		clearDate = 0;

		userId = _T("");
		zoneId= 0;
		equipmentId = _T("");
		destination = _T("");
		travelTime = 0;
		thresholdTime = 0;
		status = _T("");

       	UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");
		caller_origin = 1; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const CCM_Tech_Alarm_TTDThreshold & operator = (const CCM_Tech_Alarm_TTDThreshold &ttd_alarm)
	{
		alarm_id= ttd_alarm.alarm_id;
		detectDate= ttd_alarm.detectDate;
		ackTime = ttd_alarm.ackTime;
		clearDate = ttd_alarm.clearDate;

		userId = ttd_alarm.userId;
		zoneId = ttd_alarm.zoneId;
		equipmentId = ttd_alarm.equipmentId;
		destination = ttd_alarm.destination;
		travelTime  = ttd_alarm.travelTime;
		thresholdTime = ttd_alarm.thresholdTime;
		status = ttd_alarm.status;

     	UMH_send_flag = ttd_alarm.UMH_send_flag;
		report_time = ttd_alarm.report_time;
		work_order_priority = ttd_alarm.work_order_priority;
		reported_failure_class = ttd_alarm.reported_failure_class;
		remarks = ttd_alarm.remarks;
		reported_by = ttd_alarm.reported_by;

		caller_name = ttd_alarm.caller_name;
		caller_contact_no = ttd_alarm.caller_contact_no;
		caller_time = ttd_alarm.caller_time;
		cso_name = ttd_alarm.cso_name;

		sDup = ttd_alarm.sDup;

		caller_origin = ttd_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

		return *this;
	}
};

//class for Jeye3    01/12/2005
class CCM_Tech_Alarm_JEYE: public CTechAlarmData{
public:
	CString alarm_id;
	CString userId;

	long detectDate;
	long ackDate;
	long clearDate;

	CString status;
	CString equipmentId;

    CString failure_class;  //failure class of the equipment/component
	CString problem_code;  //problem code of fault
	CString eqt_attribute; //value of status

	CString desc;

	CString source;
	CString freeText;

	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;
	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

// For filter use------------------
	bool bSource;
	bool bEquip;
	bool bDuration; // for historical use

	CCM_Tech_Alarm_JEYE()
	{
		alarm_id = _T("");
		userId = _T("");
		zoneId = 0;

		detectDate = 0;
		ackDate = 0;
		clearDate = 0;

		status = _T("");
		equipmentId = _T("");

	    failure_class =_T("");
	    problem_code =_T("");
	    eqt_attribute =_T("");

		desc = _T("");
		source = "JEYE";

		bSource = false;
		bZone   = false;
		bEquip  = false;
		bDuration = false;

		UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");

		caller_origin = 3; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const CCM_Tech_Alarm_JEYE & operator = (const CCM_Tech_Alarm_JEYE &tech_alarm)
	{
		ackDate = tech_alarm.ackDate;
		alarm_id= tech_alarm.alarm_id;

		bEquip = tech_alarm.bEquip;
		bSource = tech_alarm.bSource;
		bZone = tech_alarm.bZone;
		clearDate = tech_alarm.clearDate;
		desc  = tech_alarm.desc;
		detectDate = tech_alarm.detectDate;
		equipmentId = tech_alarm.equipmentId;

        failure_class =tech_alarm.failure_class;
	    problem_code = tech_alarm.problem_code ;
	    eqt_attribute = tech_alarm.eqt_attribute ;

		source = tech_alarm.source;
		status = tech_alarm.status;
		userId = tech_alarm.userId;
		zoneId = tech_alarm.zoneId;

		bSource = tech_alarm.bSource;
		bZone   = tech_alarm.bZone;
		bEquip  = tech_alarm.bEquip;
		bDuration = tech_alarm.bDuration;

		UMH_send_flag = tech_alarm.UMH_send_flag;
		report_time = tech_alarm.report_time;
		work_order_priority = tech_alarm.work_order_priority;
		reported_failure_class = tech_alarm.reported_failure_class;
		remarks = tech_alarm.remarks;
		reported_by = tech_alarm.reported_by;

		caller_name = tech_alarm.caller_name;
		caller_contact_no = tech_alarm.caller_contact_no;
		caller_time = tech_alarm.caller_time;
		cso_name = tech_alarm.cso_name;

		freeText = tech_alarm.freeText;

		sDup = tech_alarm.sDup;

		caller_origin = tech_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/

		return *this;
	}
};

//class for Short Tunnel
class CCM_Tech_Alarm_ST: public CTechAlarmData{
public:
	CString alarm_id;
	CString userId;

	long detectDate;
	long ackDate;
	long clearDate;

	CString status;
	CString equipmentId;
     CString alarmCode;
    CString failure_class;  //failure class of the equipment/component
	CString problem_code;  //problem code of fault
	CString eqt_attribute; //value of status

	CString desc;

	CString source;
	CString freeText;

	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

	int caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
// For filter use------------------
	bool bSource;
	bool bEquip;
	bool bDuration; // for historical use

	CCM_Tech_Alarm_ST()
	{
		alarm_id = _T("");
		userId = _T("");
		zoneId = 0;

		detectDate = 0;
		ackDate = 0;
		clearDate = 0;

		status = _T("");
		equipmentId = _T("");
		alarmCode = _T("");
	    failure_class =_T("");
	    problem_code =_T("");
	    eqt_attribute =_T("");

		desc = _T("");
		source = "ST";				//WangDa modified for WVT version

		bSource = false;
		bZone   = false;
		bEquip  = false;
		bDuration = false;

		UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");

		caller_origin = 5; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	}

	const CCM_Tech_Alarm_ST & operator = (const CCM_Tech_Alarm_ST &tech_alarm)
	{
		ackDate = tech_alarm.ackDate;
		alarm_id= tech_alarm.alarm_id;

		bEquip = tech_alarm.bEquip;
		bSource = tech_alarm.bSource;
		bZone = tech_alarm.bZone;
		clearDate = tech_alarm.clearDate;
		desc  = tech_alarm.desc;
		detectDate = tech_alarm.detectDate;
		equipmentId = tech_alarm.equipmentId;
        alarmCode = tech_alarm.alarmCode;
        failure_class =tech_alarm.failure_class;
	    problem_code = tech_alarm.problem_code ;
	    eqt_attribute = tech_alarm.eqt_attribute ;

		source = tech_alarm.source;
		status = tech_alarm.status;
		userId = tech_alarm.userId;
		zoneId = tech_alarm.zoneId;

		bSource = tech_alarm.bSource;
		bZone   = tech_alarm.bZone;
		bEquip  = tech_alarm.bEquip;
		bDuration = tech_alarm.bDuration;

		UMH_send_flag = tech_alarm.UMH_send_flag;
		report_time = tech_alarm.report_time;
		work_order_priority = tech_alarm.work_order_priority;
		reported_failure_class = tech_alarm.reported_failure_class;
		remarks = tech_alarm.remarks;
		reported_by = tech_alarm.reported_by;

		caller_name = tech_alarm.caller_name;
		caller_contact_no = tech_alarm.caller_contact_no;
		caller_time = tech_alarm.caller_time;
		cso_name = tech_alarm.cso_name;
		freeText = tech_alarm.freeText;

		sDup = tech_alarm.sDup;

		caller_origin = tech_alarm.caller_origin; /* ver 6.34 - MJR94 - new "Caller_Origin" field*/
		return *this;
	}
};

/* ver ERS */
class CCM_Tech_Alarm_ERS: public CTechAlarmData{
public:
	CString alarm_id;
	CString userId;

	long detectDate;
	long ackDate;
	long clearDate;

	CString status;
	CString equipmentId;
     CString alarmCode;
    CString failure_class;  //failure class of the equipment/component
	CString problem_code;  //problem code of fault
	CString eqt_attribute; //value of status

	CString desc;

	CString source;
	CString freeText;

	CString UMH_send_flag;
	long  report_time;
	BYTE work_order_priority;

	CString reported_failure_class;
	CString remarks;
	CString reported_by;

	CString caller_name;
	CString caller_contact_no;
	long caller_time;
	CString cso_name;

	CString sDup;

// For filter use------------------
	bool bSource;
	bool bEquip;
	bool bDuration; // for historical use

	CCM_Tech_Alarm_ERS()
	{
		alarm_id = _T("");
		userId = _T("");
		zoneId = 0;

		detectDate = 0;
		ackDate = 0;
		clearDate = 0;

		status = _T("");
		equipmentId = _T("");
		alarmCode = _T("");
	    failure_class =_T("");
	    problem_code =_T("");
	    eqt_attribute =_T("");

		desc = _T("");
		source = "ERS";

		bSource = false;
		bZone   = false;
		bEquip  = false;
		bDuration = false;

		UMH_send_flag = _T("");
		report_time = 0;
		work_order_priority = 0;
		reported_failure_class = _T("");
		remarks = _T("");
		reported_by = _T("");

		caller_name = _T("");
		caller_contact_no = _T("");
		caller_time = 0;
		cso_name = _T("");
		sDup = _T("");
	}

	const CCM_Tech_Alarm_ERS & operator = (const CCM_Tech_Alarm_ERS &tech_alarm)
	{
		ackDate = tech_alarm.ackDate;
		alarm_id= tech_alarm.alarm_id;

		bEquip = tech_alarm.bEquip;
		bSource = tech_alarm.bSource;
		bZone = tech_alarm.bZone;
		clearDate = tech_alarm.clearDate;
		desc  = tech_alarm.desc;
		detectDate = tech_alarm.detectDate;
		equipmentId = tech_alarm.equipmentId;
        alarmCode = tech_alarm.alarmCode;
        failure_class =tech_alarm.failure_class;
	    problem_code = tech_alarm.problem_code ;
	    eqt_attribute = tech_alarm.eqt_attribute ;

		source = tech_alarm.source;
		status = tech_alarm.status;
		userId = tech_alarm.userId;
		zoneId = tech_alarm.zoneId;

		bSource = tech_alarm.bSource;
		bZone   = tech_alarm.bZone;
		bEquip  = tech_alarm.bEquip;
		bDuration = tech_alarm.bDuration;

		UMH_send_flag = tech_alarm.UMH_send_flag;
		report_time = tech_alarm.report_time;
		work_order_priority = tech_alarm.work_order_priority;
		reported_failure_class = tech_alarm.reported_failure_class;
		remarks = tech_alarm.remarks;
		reported_by = tech_alarm.reported_by;

		caller_name = tech_alarm.caller_name;
		caller_contact_no = tech_alarm.caller_contact_no;
		caller_time = tech_alarm.caller_time;
		cso_name = tech_alarm.cso_name;
		freeText = tech_alarm.freeText;

		sDup = tech_alarm.sDup;
		return *this;
	}
};

#endif // !defined(AFX_TECHALARMDATA_H__89356CF6_E756_44E7_B438_A548788161B9__INCLUDED_)
