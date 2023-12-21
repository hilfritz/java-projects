package itransportEA.oim.intf.ea.util.helper;

import org.apache.log4j.Logger;

import itransportEA.EATrafficMeasure;
import itransportEA.TechAlarmData;
import itransportEA.Tech_Alarm_EA;
import itransportEA.TrafficAlertData;
import itransportEA.TrafficMeasureData;
import itransportEA.Traffic_Alert_EA;

public class DataHelper {

	private static Logger logger = Logger.getLogger(DataHelper.class);

	/**
	 * Construct an EATrafficMeasure object
	 * 
	 * @return an EATrafficMeasure object
	 */
	public final static EATrafficMeasure EA_Traffic_Measure_Data(TrafficMeasureData tm) {

		EATrafficMeasure trafficMeasure = new EATrafficMeasure();
		try {
			trafficMeasure.equipID = tm.equipID;
			trafficMeasure.dateTime = tm.detTime;
			trafficMeasure.detTime = tm.detTime;
			trafficMeasure.laneID = tm.laneID;
			trafficMeasure.averageSpeed = tm.averageSpeed;
			trafficMeasure.averageOccupancy = tm.averageOccupancy;
			trafficMeasure.averageHeadway = tm.averageHeadway;
			trafficMeasure.volume = tm.volume;
			trafficMeasure.classCount1 = tm.classCount1;
			trafficMeasure.classCount2 = tm.classCount2;
			trafficMeasure.classCount3 = tm.classCount3;
			trafficMeasure.classCount4 = tm.classCount4;
			trafficMeasure.classCount5 = tm.classCount5;
			trafficMeasure.LinkId = 0;
			trafficMeasure.laneType = tm.laneType;
			trafficMeasure.measureType = tm.measureType;
		} catch (Exception e) {
			logger.info("Error", e);
		}

		return trafficMeasure;
	}

	/**
	 * Construct an empty Traffic_Alert_ST object
	 * 
	 * @return return an empty Traffic_Alert_ST object
	 */

	public final static Traffic_Alert_EA Traffic_Alert_ST_Data(TrafficAlertData alert) {

		Traffic_Alert_EA t = new Traffic_Alert_EA();
		t.alertID = alert.alertID;
		t.detTime = alert.detTime;
		t.equipID = alert.equipID;
		t.alertDescription = "";
		t.incidentType = alert.incidentType;
		t.laneAffected = alert.laneAffected;
		t.userId = "";
		return t;
	}

	public final static Tech_Alarm_EA Tech_Alarm_Data(TechAlarmData techAlarm) {
		Tech_Alarm_EA t = new Tech_Alarm_EA();
		t.alarm_id = techAlarm.alarmID;
		t.alarmCode = Integer.toString(techAlarm.alarmCode);
		t.equipmentId = techAlarm.equipID;
		t.failure_class = techAlarm.failureClass;
		t.detectDate = techAlarm.detTime;
		t.status = Short.toString(techAlarm.status);

		return t;

	}
}
