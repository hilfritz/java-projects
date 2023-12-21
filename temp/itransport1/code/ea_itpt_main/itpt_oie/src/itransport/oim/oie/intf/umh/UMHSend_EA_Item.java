package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.db.ope.DB_Alarm_Desc;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentClassifier;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents an EA alarm which needs sending to UMH
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: Steria
 * </p>
 * 
 * @author MTAN
 * @version 1.0
 */

public class UMHSend_EA_Item extends UMHSend_Base2 {

	@Override
	public void send() {
		log.debug("UMHSend_EA_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);
	}

	public UMHSend_EA_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_EA_Item(itransport.Tech_Alarm_EA data) {

		log.debug("UMHSend_EA_Item. data=" + data.toString());

		if (data.failureClass.isEmpty()) {
			data.failureClass = GlobalVars.getClassID_EA(data.equipID);
		}

		if (EquipmentClassifier.isEAEquipment(data.failureClass))
			_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_EA;
		else if (EquipmentClassifier.isPGSEquipment(data.failureClass))
			_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_PGS;
		else if (EquipmentClassifier.isRCSEquipment(data.failureClass))
			_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_RCS;
		else
			log.warn("Unknown failureClass: " + data.failureClass);

		_data.Alarm_ID = data.alarmID;
		_data.Alarm_Start_Time = data.detTime;
		_data.Asset_Code = GlobalVars.ChangeNull(data.equipID);
		_data.Caller_Contact_No = GlobalVars.ChangeNull(data.caller_contact_no);
		_data.Caller_Name = GlobalVars.ChangeNull(data.caller_name);
		_data.Caller_Time = data.caller_time;
		_data.Confirm_Flag = false;
		_data.CSO_Name = GlobalVars.ChangeNull(data.cso_name);

		_data.Remarks = GlobalVars.ChangeNull(data.remarks);
		_data.Reported_By = GlobalVars.ChangeNull(data.reported_by);

		// reported_failure_class= equipmentId.substring(2, 5); should be set by
		// IW when Opr choose to send
		_data.Reported_Failure_Class = GlobalVars.ChangeNull(data.reported_failure_class);
		_data.Reported_Problem_Code = data.problem_code;

		if (_data.Reported_Problem_Code.isEmpty()) {
			GlobalVars.ChangeNull(DB_Alarm_Desc.getUMHProblemCodeForEA(data.failureClass, data.alarmCode));
		}

		_data.Report_time = data.report_time;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db
		_data.Work_Order_Priority = data.work_order_priority;
		_data.WO_Desc = data.desc;

		log.debug("UMHSend_EA_Item. failureClass=" + data.failureClass + ", alarmCode= " + data.alarmCode
				+ ", Problem code = " + _data.Reported_Problem_Code);
	}

}
