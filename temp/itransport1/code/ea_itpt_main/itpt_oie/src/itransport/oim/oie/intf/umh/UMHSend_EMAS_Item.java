package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_EMAS;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents an EMAS alarm which needs sending to UMH
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class UMHSend_EMAS_Item extends UMHSend_Base {

	@Override
	public void send() {
		log.debug("UMHSend_EMAS_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_EMAS(this);
	}

	public UMHSend_EMAS_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_EMAS_Item(Tech_Alarm_EMAS data) {
		_data.Alarm_ID = data.alarm_id;
		_data.Alarm_Start_Time = data.detectDate;
		_data.Asset_Code = data.equipmentId;
		_data.Caller_Contact_No = data.caller_contact_no;
		_data.Caller_Name = data.caller_name;
		_data.Caller_Time = data.caller_time;
		_data.Confirm_Flag = false;
		_data.CSO_Name = data.cso_name;
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS; // 0--public, 1 for EMAS
														// & glide
		_data.Remarks = data.remarks;
		_data.Reported_By = data.reported_by;

		// reported_failure_class= equipmentId.substring(2, 5); should be set by
		// IW when Opr choose to send
		_data.Reported_Failure_Class = data.reported_failure_class;
		_data.Reported_Problem_Code = data.alarmCode;
		_data.Report_time = data.report_time;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db
		_data.Work_Order_Priority = data.work_order_priority;
		_data.WO_Desc = data.desc;

	}

}
