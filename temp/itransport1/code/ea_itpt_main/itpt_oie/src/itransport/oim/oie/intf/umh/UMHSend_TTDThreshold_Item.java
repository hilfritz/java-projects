package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.TTDThresholdHandling;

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

public class UMHSend_TTDThreshold_Item extends UMHSend_Base2 {

	@Override
	public void send() {
		log.debug("UMHSend_TTDThreshold_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
	}

	public UMHSend_TTDThreshold_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_TTDThreshold_Item(itransport.Tech_Alarm_TTDThreshold alarm) {
		_data.Alarm_ID = alarm.alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;
		_data.Asset_Code = alarm.equipmentId;

		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;

		_data.Confirm_Flag = false;
		_data.CSO_Name = alarm.cso_name;
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

		_data.Remarks = alarm.remarks;
		_data.Reported_By = alarm.reported_by;
		_data.Reported_Failure_Class = alarm.reported_failure_class;

		_data.Reported_Problem_Code = TTDThresholdHandling.THRESHOLD_PROBLEM_CODE;
		_data.Report_time = alarm.report_time;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db

		_data.Work_Order_Priority = alarm.work_order_priority;

		/* ver 6.26 - MJR94 - new "Caller_Origin" field */
		if (alarm.alarm_id.substring(0, 2).equalsIgnoreCase("CI"))
			_data.Origin = alarm.caller_Origin;

		try {
			_data.WO_Desc = DB_UMH_ProblemCode.getDesc_TS(_data.Reported_Failure_Class, _data.Reported_Problem_Code);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			_data.WO_Desc = "N/A";
		}
	}

}
