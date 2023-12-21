package itransport.oim.oie.intf.emas;

import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_EMAS_ITM_Item;

public class EMAS_ITM_Alarm_Item {

	public static final String ALARM_OPEN = "1";
	public static final String ALARM_CLOSE = "0";

	private String equipId;
	private String attrType;
	private String attrValue;
	private long date;
	private String _ID;

	public EMAS_ITM_Alarm_Item(String equipId, String attrType, String attrValue) {
		this.equipId = equipId;
		this.attrType = attrType;
		this.attrValue = attrValue;
		this.date = System.currentTimeMillis();
		_ID = createID(equipId, attrType);
	}

	public String getID() {
		return _ID;
	}

	public long getSendingTime() {
		return date;
	}

	public boolean isOpen() {
		return ALARM_OPEN.equals(attrValue);
	}

	public boolean isClose() {
		return ALARM_CLOSE.equals(attrValue);
	}

	protected String createID(String equipId, String attrType) {
		return Tech_Alarm_Base.ORIGIN_EMAS + "_" + equipId + "_" + attrType;
	}

	@Override
	public String toString() {
		return equipId + "_" + attrType + "_" + attrValue;
	}

	public UMHSend_Base getSendItem() {
		return new UMHSend_EMAS_ITM_Item(_ID, equipId, attrType, attrValue, date);
	}

}
