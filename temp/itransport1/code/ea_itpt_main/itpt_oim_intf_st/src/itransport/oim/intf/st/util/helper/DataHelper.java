package itransport.oim.intf.st.util.helper;

import itransport.Reading_Alarm_ST;
import itransport.STTrafficMeasure;
import itransport.Tech_Alarm_ST;
import itransport.Traffic_Alert_ST;
import itransport.oim.intf.st.buffer.STEquipMappingManager;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransportITPMS.ReadingAlarmData;
import itransportITPMS.TechAlarmData;
import itransportITPMS.TrafficAlertData;
import itransportITPMS.TrafficMeasureData;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;

/**
 * <p>Title: DataPool</p>
 * <p>Description: Assign empty object to defult value</p>
 * <p>Copyright: Copyright (c) 2006</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Huang Bo
 * @version 1.0
 */

/***********
 * Code Change ***************** 04-Dec: Traffic_Alert_ST_Data() introduce a new attribute alertCode which is equals
 * alert.incidentType;
 *****************************************/
public final class DataHelper {
	private static Logger log = Logger.getLogger(DataHelper.class);

	/**
	 * Construct an empty Tech_Alarm_ST object
	 * 
	 * @return an empty Tech_Alarm_ST object
	 * @throws InvalidAttributeValueException
	 */
	public static Tech_Alarm_ST Tech_Alarm_ST_Data(final TechAlarmData alarm) throws InvalidAttributeValueException {
		final Tech_Alarm_ST t_alarm = new Tech_Alarm_ST();

		// values passed from Stub
		t_alarm.alarmCode = alarm.alarmCode;
		t_alarm.detectDate = alarm.detTime;
		t_alarm.failure_class = alarm.failureClass;
		t_alarm.equipmentId = alarm.equipID;
		t_alarm.status = Short.toString(alarm.status);

		// set default values
		t_alarm.alarm_id = "";
		t_alarm.userId = "";

		t_alarm.tunnelID = Constant.getTunnelID(alarm.equipID);
		t_alarm.tunnelName = Constant.getTunnel(t_alarm.tunnelID).name();
		t_alarm.zoneId = Constant.getZoneID(t_alarm.tunnelID);

		if (alarm.status == 2) {
			t_alarm.clearDate = System.currentTimeMillis();
		}

		t_alarm.problem_code = alarm.alarmCode;
		t_alarm.freeText = "";
		t_alarm.desc = "";
		t_alarm.UMH_send_flag = "";
		t_alarm.report_time = System.currentTimeMillis();
		t_alarm.work_order_priority = 0;
		t_alarm.reported_failure_class = alarm.failureClass;
		t_alarm.remarks = "";
		t_alarm.reported_by = "";
		t_alarm.caller_name = "";
		t_alarm.caller_contact_no = "";
		t_alarm.caller_time = System.currentTimeMillis();
		t_alarm.cso_name = "";
		t_alarm.dup = false;

		return t_alarm;
	}

	/**
	 * Construct an empty Reading_Alarm_ST object
	 * 
	 * @return an empty Reading_Alarm_ST object
	 */
	public final static Reading_Alarm_ST Reading_Alarm_ST_Data(final ReadingAlarmData alarm) {
		try {

			final Reading_Alarm_ST r_alarm = new Reading_Alarm_ST();

			r_alarm.alarmCode = alarm.alarmCode;
			r_alarm.detectDate = alarm.detTime;
			r_alarm.reported_failure_class = alarm.failureClass;
			r_alarm.equipmentId = alarm.equipID;
			final Short s = new Short(alarm.status);
			r_alarm.status = s.toString();

			r_alarm.alarm_id = "";

			if (alarm.status == 2) {
				r_alarm.clearTime = System.currentTimeMillis();
			}
			r_alarm.userId = "";
			r_alarm.freeText = "";
			r_alarm.alarm_description = "";

			r_alarm.tunnelID = Constant.getTunnelID(alarm.equipID);
			r_alarm.tunnelName = Constant.getTunnel(r_alarm.tunnelID).name();
			r_alarm.zoneId = Constant.getZoneID(r_alarm.tunnelID);

			r_alarm.UMH_send_flag = "";
			r_alarm.report_time = System.currentTimeMillis();
			r_alarm.work_order_priority = 1;
			r_alarm.remarks = "";
			r_alarm.reported_by = "";
			r_alarm.caller_name = "";
			r_alarm.caller_contact_no = "";
			r_alarm.caller_time = System.currentTimeMillis();
			r_alarm.cso_name = "";
			r_alarm.dup = false;
			return r_alarm;
		} catch (final Exception e) {
			log.debug("[DataHelper] Reading_Alarm_ST_Data() exception", e);
			return null;
		}

	}

	/**
	 * Construct an empty Traffic_Alert_ST object
	 * 
	 * @return return an empty Traffic_Alert_ST object
	 * @throws InvalidAttributeValueException
	 */
	public final static Traffic_Alert_ST Traffic_Alert_ST_Data(final TrafficAlertData alert)
			throws InvalidAttributeValueException {
		final Traffic_Alert_ST t_alert = new Traffic_Alert_ST();

		t_alert.alert_id = alert.alertID;
		t_alert.detectDate = alert.detTime;
		t_alert.equipmentId = alert.equipID;
		t_alert.alertCode = alert.alertID;
		t_alert.alertDescription = "";
		t_alert.laneAffected = new Short(alert.laneAffected).toString();
		t_alert.incidentType = alert.incidentType;
		t_alert.userId = "";

		t_alert.tunnelID = Constant.getTunnelID(alert.equipID);
		t_alert.tunnelName = Constant.getTunnel(t_alert.tunnelID).name();

		t_alert.zoneId = Constant.getZoneID(t_alert.tunnelID);
		t_alert.roadName = BeanFactory.getDBProcesser().getRoadName(Constant.getExpCode(t_alert.tunnelID));
		t_alert.km_mark = (float) 0.00;
		t_alert.qualif = ' ';
		return t_alert;
	}

	/**
	 * Construct an empty STTrafficMeasure object
	 * 
	 * @return an empty STTrafficMeasure object
	 * @throws InvalidAttributeValueException
	 */
	public final static STTrafficMeasure ST_Traffic_Measure_Data(final TrafficMeasureData tm)
			throws InvalidAttributeValueException {
		final STTrafficMeasure trafficMeasure = new STTrafficMeasure();

		trafficMeasure.dateTime = tm.detTime;
		trafficMeasure.laneID = tm.laneID;
		trafficMeasure.averageSpeed = tm.averageSpeed;
		trafficMeasure.averageOccupancy = tm.averageOccupancy;
		trafficMeasure.averageHeadway = tm.averageHeadway;
		trafficMeasure.totalVolumn = tm.totalVolume;
		trafficMeasure.class1Volumn = tm.class1Volume;
		trafficMeasure.class2Volumn = tm.class2Volume;
		trafficMeasure.class3Volumn = tm.class3Volume;
		trafficMeasure.class4Volumn = tm.class4Volume;
		trafficMeasure.class5Volumn = tm.class5Volume;

		final int linkid = STEquipMappingManager.getInstance().getLinkID(tm.equipID);
		trafficMeasure.LinkId = linkid;

		trafficMeasure.tunnelID = Constant.getTunnelID(tm.equipID);

		return trafficMeasure;
	}

	public final static STTrafficMeasure[] ST_Traffic_Measure_DataList(final TrafficMeasureData[] tmList)
			throws InvalidAttributeValueException {

		STTrafficMeasure[] ret = new STTrafficMeasure[tmList.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = ST_Traffic_Measure_Data(tmList[i]);
		}
		return ret;
	}

	public static byte[] convert2Byte(final byte[] bitmap) {
		byte[] vmsBitmap;

		if (bitmap[18] == 32) { // 32x32 pixels image
			vmsBitmap = new byte[516]; // 16 * 32 + 4
			vmsBitmap[0] = 32; // Width
			vmsBitmap[2] = 32; // Height
		} else if (bitmap[18] == 40) { // 40x40 pixels image
			vmsBitmap = new byte[814];
			vmsBitmap[0] = 40; // Width
			vmsBitmap[2] = 40; // Height
		} else if (bitmap[18] == 72) { // 72 x 32 pixels image
			vmsBitmap = new byte[1156]; // 36 * 32 + 4
			vmsBitmap[0] = 72; // Width
			vmsBitmap[2] = 32; // Height
		} else { // 144 * 64 pixels image
			vmsBitmap = new byte[4612]; // 72 * 64 + 4
			vmsBitmap[0] = (byte) 144; // Width
			vmsBitmap[2] = 64; // Height
		}

		vmsBitmap[1] = 0;
		vmsBitmap[3] = 0;

		final int[] colorTable = new int[64]; // 16 * 4, 64 entries
		int colorTableCount = 0;

		for (int i = 0; i < bitmap.length; i++) {
			if ((i > 53) && (i < 118)) {
				colorTable[colorTableCount] = bitmap[i];
				colorTableCount++;
			}
		} // 64 entries

		int index = 4;
		for (int rgbIndex = 118; rgbIndex < bitmap.length; rgbIndex++) {
			vmsBitmap[index] = bitmap[rgbIndex];
			index++;
		}

		final byte[] temp = new byte[vmsBitmap.length - 4];
		int posIndex = 0;
		final int height = vmsBitmap[2];
		int width;
		if (vmsBitmap[0] < 0) {
			width = (vmsBitmap[0] + 256) / 2;
		} else {
			width = vmsBitmap[0] / 2;
		}

		for (int row = height - 1; row >= 0; row--) {
			int pos = row * width;
			for (int col = 0; col < width; col++) {
				temp[posIndex] = vmsBitmap[pos + 4];
				posIndex++;
				pos++;
			}
		}

		int countBits = 4;

		for (int rgbIndex = 0; rgbIndex < temp.length; rgbIndex++) {
			final String binary = Integer.toBinaryString(temp[rgbIndex]);
			final StringBuffer buffer = new StringBuffer();

			if (binary.length() < 8) {
				for (int no = 0; no < (8 - binary.length()); no++) {
					buffer.append("0");
				}
				buffer.append(binary);
			} else if (binary.length() == 8) {
				buffer.append(binary);
			}
			if (binary.length() > 8) {
				buffer.append(binary.substring(24, 32));
			}

			final String highBits = buffer.toString().substring(0, 4);
			final String lowBits = buffer.toString().substring(4, 8);

			final int highIndex = Integer.parseInt(highBits, 2);
			final int lowIndex = Integer.parseInt(lowBits, 2);

			final String highPixel = locateColor(highIndex);
			final String lowPixel = locateColor(lowIndex);
			final String byteArray = highPixel + lowPixel;

			vmsBitmap[countBits] = (byte) Short.parseShort(byteArray, 2);
			countBits++;
		}

		return vmsBitmap;

	}

	private static String locateColor(final int index) {
		String s;
		switch (index) {
		case 0:
			s = "0000"; // black
			break;
		case 9:
			s = "0001"; // Red
			break;
		case 10:
			s = "0010"; // green
			break;
		case 11:
			s = "0100"; // yellow
			break;
		case 12:
			s = "0011"; // blue
			break;
		case 13:
			s = "0101"; // orange/pink
			break;
		case 14:
			s = "0110"; // cyan
			break;
		case 15:
			s = "1111"; // white
			break;
		default: // orange/pink
			s = "0101";
			break;
		}
		return s;
	}

}
