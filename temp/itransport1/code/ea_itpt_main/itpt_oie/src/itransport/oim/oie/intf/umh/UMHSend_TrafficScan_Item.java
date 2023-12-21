package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.TS_Alarm;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents a Traffic scan alarm which needs sending to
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

public class UMHSend_TrafficScan_Item extends UMHSend_Base2 {

	public UMHSend_TrafficScan_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_TrafficScan_Item(String alarm_id, TS_Alarm alarm) {
		_data.Alarm_ID = alarm_id;
		_data.Alarm_Start_Time = alarm.triggeringDate;
		_data.Asset_Code = alarm.classID + "_" + alarm.instanceID;

		_data.Caller_Contact_No = "";
		_data.Caller_Name = "";
		_data.Caller_Time = 0L;

		_data.Confirm_Flag = false;
		_data.CSO_Name = "";
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_TAFFICSCAN;

		_data.Remarks = "";
		_data.Reported_By = "TrafficScan";// for TrafficScan
		_data.Reported_Failure_Class = alarm.classID;

		_data.Reported_Problem_Code = alarm.attributeCode;
		_data.Report_time = System.currentTimeMillis();
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db

		_data.Work_Order_Priority = 0;

		try {
			_data.WO_Desc = DB_UMH_ProblemCode.getDesc_TS(_data.Reported_Failure_Class, _data.Reported_Problem_Code);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			_data.WO_Desc = "N/A";
		}

	}

	@Override
	public void send() {
		log.debug("UMHSend_TrafficScan_Item.send() Start, Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
		log.debug("UMHSend_TrafficScan_Item.send() End, Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
	}

}
