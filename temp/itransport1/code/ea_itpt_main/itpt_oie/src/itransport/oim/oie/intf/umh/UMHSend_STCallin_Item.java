package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_ST;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author Yang xiaobo
 */

public class UMHSend_STCallin_Item extends UMHSend_Base2 {
	@Override
	public void send() {
		log.debug("UMHSend_STCallin_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
	}

	public UMHSend_STCallin_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_STCallin_Item(Tech_Alarm_ST alarm) {
		_data.Alarm_ID = alarm.alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;
		_data.Asset_Code = alarm.equipmentId;

		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;
		_data.Confirm_Flag = false;

		_data.CSO_Name = alarm.cso_name;

		_data.Origin = alarm.caller_Origin;

		_data.Remarks = alarm.remarks;
		_data.Reported_By = alarm.reported_by;

		_data.Reported_Failure_Class = alarm.reported_failure_class;
		_data.Reported_Problem_Code = alarm.problem_code;
		_data.Report_time = alarm.report_time;

		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db
		_data.Work_Order_Priority = alarm.work_order_priority;
		_data.WO_Desc = alarm.desc;
	}

	public UMHSend_STCallin_Item(itransport.Reading_Alarm_ST alarm) {
		_data.Alarm_ID = alarm.alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;
		_data.Asset_Code = alarm.equipmentId;

		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;

		_data.Confirm_Flag = false;
		_data.CSO_Name = alarm.cso_name;
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_PUBLIC;

		_data.Remarks = alarm.remarks;
		_data.Reported_By = alarm.reported_by;
		_data.Reported_Failure_Class = alarm.reported_failure_class;

		_data.Reported_Problem_Code = alarm.alarmCode;
		_data.Report_time = alarm.report_time;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db

		_data.Work_Order_Priority = alarm.work_order_priority;
		_data.WO_Desc = alarm.alarm_description;
	}

}
