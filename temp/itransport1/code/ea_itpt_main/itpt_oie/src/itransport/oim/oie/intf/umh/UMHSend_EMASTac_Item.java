package itransport.oim.oie.intf.umh;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_EMAS;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents an EMAS TAC alarm which needs sending to
 * UMH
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

public class UMHSend_EMASTac_Item extends UMHSend_Base {
	private static Logger log = Logger.getLogger(UMHSend_EMASTac_Item.class);

	@Override
	public void send() {
		log.debug("UMHSend_EMASTac_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_EMAS(this);
	}

	public UserProfile getUserProfile() {
		throw new java.lang.UnsupportedOperationException("Method getUserProfile() not supported for EMAS Tac Alarm.");
	}

	public UMHSend_EMASTac_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_EMASTac_Item(String eqt_id, String class_id, String status, long detDate) {
		_data.Alarm_ID = Tech_Alarm_Base.ORIGIN_EMAS + "_" + eqt_id + "_" + "ste";
		_data.Alarm_Start_Time = detDate;
		_data.Asset_Code = eqt_id;
		_data.Caller_Contact_No = "";
		_data.Caller_Name = "";
		_data.Caller_Time = 0;
		_data.Confirm_Flag = false;
		_data.CSO_Name = "";
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;
		_data.Remarks = "";
		_data.Reported_By = "EMAS";
		_data.Reported_Failure_Class = "tac";
		_data.Reported_Problem_Code = "ste"; // ope0,ope1,ope3 for OPE Alarm
		_data.Report_time = System.currentTimeMillis();
		_data.Work_Order_Priority = 0;
		_data.WO_Desc = DB_Alarm_Desc.getDescByEqtID(eqt_id, _data.Reported_Problem_Code);

		_data.unique_id = UMHSend_Base.INVALID_ID;
	}

	public UMHSend_EMASTac_Item(Tech_Alarm_EMAS alarm) {
		_data.Alarm_ID = alarm.alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;
		_data.Asset_Code = alarm.equipmentId;
		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;
		_data.Confirm_Flag = false;
		_data.CSO_Name = alarm.cso_name;
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS; // 0--public, 1 for EMAS
														// & glide
		_data.Remarks = alarm.remarks;
		_data.Reported_By = alarm.reported_by;
		_data.Reported_Failure_Class = alarm.reported_failure_class;
		_data.Reported_Problem_Code = alarm.alarmCode;
		_data.Report_time = alarm.report_time;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db
		_data.Work_Order_Priority = alarm.work_order_priority;
		_data.WO_Desc = alarm.desc;
	}

}
