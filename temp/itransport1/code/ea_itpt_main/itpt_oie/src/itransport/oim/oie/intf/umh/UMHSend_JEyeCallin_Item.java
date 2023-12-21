package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_JEYE;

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
 * Company: CET
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class UMHSend_JEyeCallin_Item extends UMHSend_Base2 {
	@Override
	public void send() {
		log.debug("UMHSend_JEyeCallin_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
	}

	public UMHSend_JEyeCallin_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_JEyeCallin_Item(Tech_Alarm_JEYE alarm) {
		_data.Alarm_ID = alarm.alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;
		_data.Asset_Code = alarm.equipment_code;

		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;

		_data.Confirm_Flag = false;
		_data.CSO_Name = alarm.cso_name;

		/* ver 6.26 - MJR94 - new "Caller_Origin" field */
		// _data.Origin = Tech_Alarm_Base.UMH_ORIGIN_JEYECALLIN;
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

}
