package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_GLAlarmClose;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_AlarmCL;
import itransport.oim.oie.util.ErrorHandling;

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

public class UMHSend_Close_UMH2_Item {
	private static Logger log = Logger.getLogger(UMHSend_Close_UMH2_Item.class);
	private ITPT_UMH_GLAlarmClose _data;

	public UMHSend_Close_UMH2_Item(ITPT_UMH_GLAlarmClose data) {
		_data = data;
	}

	public UMHSend_Close_UMH2_Item(UMHWorkOrder_Item wo_item, long alarm_close_time) {
		_data = new ITPT_UMH_GLAlarmClose();
		_data.Alarm_Cose_Time = alarm_close_time;
		_data.Work_Order_ID = new String[] { wo_item.getID() };
	}

	public int getUniqueID() {
		return _data.unique_id;
	}

	public ITPT_UMH_GLAlarmClose getData() {
		return _data;
	}

	public long getAlarmCloseTime() {
		return _data.Alarm_Cose_Time;
	}

	public void saveToDB() throws SQLException {
		try {
			int id = DB_UMH_SendBuffer_AlarmCL.save(_data);
			_data.unique_id = id; // save to db then get the unique id of the
									// send item
		} catch (SQLException e) {
			throw e;
		}
	}

	public void deleteFromToDB() {
		try {
			DB_UMH_SendBuffer_AlarmCL.delete(_data.unique_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void send() {
		log.debug("UMHSend_Close_UMH2_Item.send(), Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_Close_UMH2(this);
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	/**
	 * setClearTime
	 * 
	 * @param clearTime long
	 */
	public void setClearTime(long clearTime) {
		_data.Alarm_Cose_Time = clearTime;
	}

	/**
	 * updateClearTime
	 */
	public void updateClearTimeToDB() {
		try {
			DB_UMH_SendBuffer_AlarmCL.updateClearTime(_data.unique_id, _data.Alarm_Cose_Time);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

}
