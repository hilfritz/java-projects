package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_TCS;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.DB_TCS_Alarm_Problem_Mapping;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.intf.tcs.TcsHandling;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents a TCS alarm which needs sending to UMH
 * </p>
 */

public class UMHSend_TCS_Item extends UMHSend_Base2 {

	public UMHSend_TCS_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_TCS_Item(String alarm_id, Tech_Alarm_TCS alarm) throws Exception {
		_data.Alarm_ID = alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;
		_data.Asset_Code = alarm.equipId;

		_data.Caller_Contact_No = "";
		_data.Caller_Name = "";
		_data.Caller_Time = 0L;

		_data.Confirm_Flag = false;
		_data.CSO_Name = "";
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_TCS;

		_data.Remarks = "";
		_data.Reported_By = "TCS";// for TCS
		_data.Reported_Failure_Class = TcsHandling.getEquipmentClass(alarm);

		_data.Reported_Problem_Code = DB_TCS_Alarm_Problem_Mapping.getProblemCode(_data.Reported_Failure_Class,
				alarm.alarmCode);
		_data.Report_time = System.currentTimeMillis();
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db

		if (alarm.equipId.contains("FRADAR") || alarm.equipId.contains("MRADAR")) {
			_data.Work_Order_Priority = 4;
		} else {
			_data.Work_Order_Priority = 1;
		}

		try {
			_data.WO_Desc = DB_UMH_ProblemCode.getDesc_TCS(_data.Reported_Failure_Class, _data.Reported_Problem_Code);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			_data.WO_Desc = "N/A";
		}

	}

	@Override
	public void send() {
		log.debug("UMHSend_TCS_Item.send() Start, Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
		log.debug("UMHSend_TCS_Item.send() End, Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
	}

}
