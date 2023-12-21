package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_GLAlarmClose;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_GlideCL;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents a GLIDE alarm close which needs sending to
 * UMH
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class UMHSend_Close_GLIDE_Item {
	private static Logger log = Logger.getLogger(UMHSend_Close_GLIDE_Item.class);
	private ITPT_UMH_GLAlarmClose _data;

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
			int id = DB_UMH_SendBuffer_GlideCL.save(_data);
			_data.unique_id = id; // save to db then get the unique id of the
									// send item
		} catch (SQLException e) {
			throw e;
		}
	}

	public void deleteFromToDB() {
		try {
			DB_UMH_SendBuffer_GlideCL.delete(_data.unique_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void send() {
		log.debug("UMHSend_GLIDEClose_Item.send(), Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_Close_GLIDE(this);
	}

	public UMHSend_Close_GLIDE_Item(ITPT_UMH_GLAlarmClose data) {
		_data = data;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	public UMHSend_Close_GLIDE_Item(UMHWorkOrder_Item wo_item, long alarm_close_time) {
		_data = new ITPT_UMH_GLAlarmClose();
		_data.Alarm_Cose_Time = alarm_close_time;

		// Apr. 11, 2005. Bug fixed. work order here always with lenght ==1
		_data.Work_Order_ID = new String[] { wo_item.getID() };
	}
}
