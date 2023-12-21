package itransport.oim.oie.intf.trafficscan;

import itransport.TS_Alarm;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.intf.umh.UMHSend_TrafficScan_Item;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents an alarm comes from Traffic Scan interface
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

public class TrafficScan_Alarm_Item {
	private static final String NO_DATA_ALARM_ID = "TS_tst_it_ts_lnk_ndr";
	private static final String LINK_FAILURE_ALARM_ID = "TS_tsl_it_ts_lnk_con";

	public static final int ALARM_OPEN = 1;
	public static final int ALARM_CLOSE = 0;

	private TS_Alarm _data;
	private String _ID;

	public TrafficScan_Alarm_Item(TS_Alarm data) {
		_data = data;
		_ID = createID();
	}

	public long getSendingTime() {
		return _data.sendingDate;
	}

	public String getID() {
		return _ID;
	}

	public boolean isOpen() {
		return _data.attributeValue == ALARM_OPEN;
	}

	public boolean isClose() {
		return _data.attributeValue == ALARM_CLOSE;
	}

	/**
	 * a specific alarm indicates the link between TS interface and TS down/up
	 * alarm.classID=="tsl"; alarm.instanceID=="it_ts_lnk";
	 * alarm.attributeCode=="con"; alarm.attributeValue==1;//alarm open
	 * alarm.attributeValue==0;//alarm close
	 */
	public boolean isLinkFailure() {
		return _ID.equals(LINK_FAILURE_ALARM_ID);
	}

	public static boolean isLinkFailure(String alarm_id) {
		return alarm_id.equals(LINK_FAILURE_ALARM_ID);
	}

	/**
	 * The data availability for no traffic measure fault from TrafficScan III
	 * System. alarm.classID=="tst"; alarm.instanceID=="it_ts_lnk";
	 * alarm.attributeCode=="ndr"; alarm.attributeValue==1;//alarm open
	 * alarm.attributeValue==0;//alarm close
	 * 
	 * @return boolean
	 */
	public boolean isNoDatatFailure() {
		return _ID.equals(NO_DATA_ALARM_ID);
	}

	public static boolean isNoDatatFailure(String alarm_id) {
		return alarm_id.equals(NO_DATA_ALARM_ID);
	}

	protected String createID() {
		// format of ID: TS_<class_id>_<instance_id>_<attribute code>
		return Tech_Alarm_Base.ORIGIN_TRAFFIC_SCAN + "_" + _data.classID + "_" + _data.instanceID + "_"
				+ _data.attributeCode;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	public UMHSend_Base getSendItem() {
		return new UMHSend_TrafficScan_Item(_ID, _data);
	}

	/**
	 * getLinkFailureID
	 * 
	 * @return String
	 */
	public static String getLinkFailureID() {
		return LINK_FAILURE_ALARM_ID;
	}

	public static String getNoDataFailureID() {
		return NO_DATA_ALARM_ID;
	}

}
