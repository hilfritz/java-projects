package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_Alarm;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The common base class for UMH send item in UMH phase2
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

abstract public class UMHSend_Base2 extends UMHSend_Base {
	protected Logger log = Logger.getLogger(this.getClass());

	@Override
	public void saveToDB() throws SQLException {
		try {
			int id = DB_UMH_SendBuffer_Alarm.save(_data);
			_data.unique_id = id; // save to db then get the unique id of the
									// send item
		} catch (SQLException e) {
			throw e;
		}
	}

	@Override
	public void deleteFromDB() {
		log.debug("UMHSend_Base2.deleteFromDB(), Alarm ID=" + _data.Alarm_ID + ", Unique ID=" + _data.unique_id);
		try {
			DB_UMH_SendBuffer_Alarm.delete(_data.unique_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

}
