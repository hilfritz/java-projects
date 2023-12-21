package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

public class UMHSend_EMAS_ITM_Item extends UMHSend_Base2 {

	public UMHSend_EMAS_ITM_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_EMAS_ITM_Item(String alarm_id, String equipId, String attrType, String attrValue, long date) {
		_data.Alarm_ID = alarm_id;
		_data.Alarm_Start_Time = date;
		_data.Asset_Code = equipId;

		_data.Caller_Contact_No = "";
		_data.Caller_Name = "";
		_data.Caller_Time = 0L;

		_data.Confirm_Flag = false;
		_data.CSO_Name = "";
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_EMAS;

		_data.Remarks = "";
		_data.Reported_By = "Emas";
		_data.Reported_Failure_Class = GlobalVars.getClassID(equipId);
		_data.Reported_Problem_Code = attrType;
		_data.Report_time = date;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db

		_data.Work_Order_Priority = 0;

		try {
			_data.WO_Desc = DB_UMH_ProblemCode.getDesc_Itpt(_data.Reported_Failure_Class, _data.Reported_Problem_Code);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			_data.WO_Desc = "N/A";
		}

	}

	@Override
	public void send() {
		log.info("UMHSend_EMAS_ITM_Item() Start, Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
		log.info("UMHSend_EMAS_ITM_Item() End");
	}

}
