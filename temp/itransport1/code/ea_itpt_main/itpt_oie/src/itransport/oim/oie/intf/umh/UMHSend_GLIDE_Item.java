package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.Tech_Alarm_GLIDE;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_GLIDE_Item;
import itransport.oim.oie.db.gis.DB_GIS_Glide_Site;
import itransport.oim.oie.db.ope.DB_Glide_Tech_Alarm_Desc;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_GlideAlarm;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents a GLIDE alarm which needs sending to UMH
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

public class UMHSend_GLIDE_Item extends UMHSend_Base {

	@Override
	public void saveToDB() throws SQLException {
		try {
			int id = DB_UMH_SendBuffer_GlideAlarm.save(_data);
			_data.unique_id = id; // save to db then get the unique id of the
									// send item
		} catch (SQLException e) {
			throw e;
		}
	}

	/**
	 * deleteFromDB
	 */
	@Override
	public void deleteFromDB() {
		try {
			DB_UMH_SendBuffer_GlideAlarm.delete(_data.unique_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public void send() {
		log.debug("UMHSend_GLIDE_Item.send(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_GLIDE(this);
	}

	public UMHSend_GLIDE_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

	public UMHSend_GLIDE_Item(Tech_Alarm_GLIDE alarm) {
		_data.Alarm_ID = alarm.alarm_id;
		_data.Alarm_Start_Time = alarm.detectDate;

		if (!Tech_Alarm_GLIDE_Item.isRegionAlarm(alarm)) {
			_data.Asset_Code = DB_GIS_Glide_Site.getController_ID(alarm.source_id); // get controller box id
			// format asset code to 4 digital
			while (_data.Asset_Code.length() < 4) {
				_data.Asset_Code = "0" + _data.Asset_Code;
			}
		} else {

			// Asset code should be the Region name instead of "RC + region number"
			// _data.Asset_Code = "RC" + (alarm.source_id / 1000 - 100 + 1);
			_data.Asset_Code = alarm.alarm_id.split("_")[1];
		}

		_data.Caller_Contact_No = alarm.caller_contact_no;
		_data.Caller_Name = alarm.caller_name;
		_data.Caller_Time = alarm.caller_time;
		_data.Confirm_Flag = false;
		_data.CSO_Name = alarm.cso_name;
		_data.Origin = Tech_Alarm_Base.UMH_ORIGIN_GLIDE; // 0--public, 1 for
															// EMAS & glide
		_data.Remarks = alarm.remarks; // .remarks;
		_data.Reported_By = alarm.reported_by;

		_data.Reported_Problem_Code = DB_Glide_Tech_Alarm_Desc.getDesc(alarm.alarm_type);
		_data.Reported_Failure_Class = alarm.reported_failure_class;

		_data.Report_time = alarm.report_time;
		_data.unique_id = UMHSend_Base.INVALID_ID; // get it after saved to db
		_data.Work_Order_Priority = alarm.work_order_priority;
		_data.WO_Desc = alarm.desc;
	}

}
