package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_Itpt;
import itransport.oim.oie.util.GlobalVars;

public class UMHSend_ItptCallin_Item extends UMHSend_Base2 {

	@Override
	public void send() {
		log.debug("UMHSend_ItptCallin_Item(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
	}

	public UMHSend_ItptCallin_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_ItptCallin_Item(Tech_Alarm_Itpt alarm) {
		_data.Alarm_ID = alarm.alarmID;
		_data.Alarm_Start_Time = alarm.detTime;
		_data.Asset_Code = alarm.equipID;

		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;
		_data.Confirm_Flag = false;

		_data.CSO_Name = alarm.cso_name;

		_data.Origin = alarm.caller_Origin;

		_data.Remarks = alarm.remarks;
		_data.Reported_By = alarm.reported_by;

		_data.Reported_Failure_Class = alarm.reported_failure_class;
		_data.Reported_Problem_Code = GlobalVars.ChangeNull(alarm.problem_code);
		_data.Report_time = alarm.report_time;

		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db
		_data.Work_Order_Priority = alarm.work_order_priority;
		_data.WO_Desc = alarm.desc;
	}

}
