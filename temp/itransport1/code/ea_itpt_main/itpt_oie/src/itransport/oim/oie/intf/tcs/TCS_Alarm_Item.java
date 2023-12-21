package itransport.oim.oie.intf.tcs;

import itransport.Tech_Alarm_TCS;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_TCS_Item;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents an alarm comes from TCS interface
 * </p>
 */

public class TCS_Alarm_Item {
	private Tech_Alarm_TCS _data;

	public TCS_Alarm_Item(Tech_Alarm_TCS data) {
		_data = data;
	}

	public String getID() {
		return _data.alarmId;
	}

	public boolean isOpen() {
		return _data.clearDate == 0L;
	}

	public boolean isClose() {
		return _data.clearDate != 0L;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	public long getStartTime() {
		return _data.detectDate;
	}

	public long getClearTime() {
		return _data.clearDate;
	}

	public UMHSend_Base getSendItem() throws Exception {
		return new UMHSend_TCS_Item(_data.alarmId, _data);
	}

}
