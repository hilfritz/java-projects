package itransport.oim.oie.alarm.reading;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.Reading_Alarm;
import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_FireHelper;
import itransport.Reading_Alarm_PMCS;
import itransport.Reading_Alarm_PMCSHelper;
import itransport.Reading_Alarm_ST;
import itransport.Reading_Alarm_STHelper;
import itransport.Tech_Alarm_EMAS;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Reading_Alarm;
import itransport.oim.oie.db.his.umh.DB_Hist_UMH_Reading_Alarm;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This class implements logic flow of reading alarm handling
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003 Important update: Threshold Alarm now is treated as
 *          Tech Alarm
 */

public class ReadingAlarmHandling {
	private static Logger log = Logger.getLogger(ReadingAlarmHandling.class);
	private static Reading_Alarm_Buffer _buffer = Reading_Alarm_Buffer.getInstance();

	public static int handleNew(Reading_Alarm_Fire_Item alarm) {
		log.info("ReadingAlarmHandling.handleNew(), Reading Alarm Fire=" + alarm.toString().replace("\n", ""));

		if (!alarm.passFilter()) {
			log.debug("Reading Alarm to be filtered");
			return GlobalVars.RETURN_SUCCESS;
		}

		Reading_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) {
			return handleNewReal(alarm);
		} else {
			return handleNewDuplicate(old, alarm);
		}
	}

	public static int handleNew(Reading_Alarm_PMCS_Item alarm) {
		log.info("ReadingAlarmHandling.handleNew(), Reading Alarm PMCS=" + alarm.toString().replace("\n", ""));
		if (!alarm.passFilter()) {
			log.debug("ReadingAlarmHandling.handleNew(), Reading Alarm to be filtered");
			return GlobalVars.RETURN_SUCCESS;
		}

		Reading_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) {
			return handleNewReal(alarm);
		} else {
			return handleNewDuplicate(old, alarm);
		}
	}

	public static int handleNew(Reading_Alarm_ST_Item alarm) {
		log.info("ReadingAlarmHandling.handleNew(), Reading Alarm ST=" + alarm.toString().replace("\n", ""));
		if (!alarm.passFilter()) {
			log.debug("ReadingAlarmHandling.handleNew(), Reading Alarm to be filtered");
			return GlobalVars.RETURN_SUCCESS;
		}

		Reading_Alarm_Base old = _buffer.get(alarm.getID());
		if (old == null) {
			return handleNewReal(alarm);
		} else {
			return handleNewDuplicate(old, alarm);
		}
	}

	private static int handleNewReal(Reading_Alarm_Base alarm) {
		// a new alarm comes and its alarm id not found in buffer
		alarm.setStatusToOpen();
		_buffer.add(alarm);

		if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_ST_ALARM) {
			((Reading_Alarm_ST_Item) alarm).setGISFlag();
			((Reading_Alarm_ST_Item) alarm).saveToDB();
		}
		alarm.sendToAllCCMs();
		return GlobalVars.RETURN_SUCCESS;
	}

	private static int handleNewDuplicate(Reading_Alarm_Base oldAlarm, Reading_Alarm_Base newAlarm) {
		// a new alarm comes and there is an old alarm with same id found in
		// buffer
		if (oldAlarm.isClosed()) {
			return handleNewReal(newAlarm);
		} else {
			return handleNewDupOpen(oldAlarm, newAlarm);
		}
	}

	private static int handleNewDupOpen(Reading_Alarm_Base oldAlarm, Reading_Alarm_Base newAlarm) {
		// a new alarm comes and the old one is still open
		if (oldAlarm.getClearTime() != 0) { // this alarm is cleared without
											// ack, reset the clear time
			oldAlarm.setClearTime(0);
			oldAlarm.updateClearTimeToDB();
			oldAlarm.sendToAllCCMsReplace(); // let IW to reset the clear time
		} else {
			log.info("ReadingAlarmHandling.handleNewDupOpen(), An Alarm With Status Open Found, New Alarm Ignored");
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int handleClearanceFromEMAS(String equipId, String attrType, String attrValue, long detDate) {
		// get a clearance msg from RTAttribute to close the reading alarm
		log.info("ReadingAlarmHandling.handleClearanceFromEMAS(), equipment id=" + equipId + ",attrType=" + attrType
				+ ",attrValue=" + attrValue + ",detDate=" + detDate);
		String alarm_id = Tech_Alarm_Base.ORIGIN_EMAS + "_" + equipId + "_" + attrType; // attrType==alarm code
		Reading_Alarm_Base alarm = _buffer.get(alarm_id);
		if (alarm != null) {
			if (alarm.isAcknowledged()) {
				alarm.setClearTime(System.currentTimeMillis());
				alarm.setStatusToClose();
				// alarm.updateGISDB();//Jan. 13, 2004, rt attribute already
				// updated, so here no need
				alarm.deleteFromDB();
				alarm.saveToHisDB();
				alarm.sendCloseToAllCCMs();

				if (alarm.needSendCloseToUMH())
					UMHSendHandling.sendClose_UMH2(alarm_id, alarm.getClearTime());

				return GlobalVars.RETURN_SUCCESS;
			} else { // the alarm is not acked, set clear time
				if (alarm.getClearTime() == 0) { // set clear time only when
													// there is non
					alarm.setClearTime(System.currentTimeMillis());
					alarm.updateClearTimeToDB();
					alarm.sendCloseWithoutAckToAllCCMs();
				}
				return GlobalVars.RETURN_SUCCESS;
			}
		} else {
			log.error("ReadingAlarmHandling.handleClearanceFromEMAS(), Alarm ID Not Found in Buffer, Alarm ID="
					+ alarm_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int handleClearanceFromST(String alarm_id) {
		// get a clearance msg from RTAttribute to close the reading alarm
		log.info("ReadingAlarmHandling.handleClearanceFromST(), equipment id=" + alarm_id);

		Reading_Alarm_Base alarm = _buffer.get(alarm_id);
		if (alarm != null && alarm.getAlarmType() == Reading_Alarm_Base.TYPE_ST_ALARM) {

			if (alarm.isAcknowledged()) {
				alarm.setClearTime(System.currentTimeMillis());
				alarm.setStatusToClose();

				alarm.deleteFromDB();
				alarm.saveToHisDB();
				alarm.sendCloseToAllCCMs();

				if (alarm.needSendCloseToUMH())
					UMHSendHandling.sendClose_UMH2(alarm.getID(), alarm.getClearTime());

				return GlobalVars.RETURN_SUCCESS;
			} else { // the alarm is not acked, set clear time
				if (alarm.getClearTime() == 0) { // set clear time only when
													// there is non
					alarm.setClearTime(System.currentTimeMillis());
					alarm.updateClearTimeToDB();
					alarm.sendCloseWithoutAckToAllCCMs();
				}
				return GlobalVars.RETURN_SUCCESS;
			}
		} else {
			log.error("ReadingAlarmHandling.handleClearanceFromST(), Alarm ID Not Found in Buffer, Alarm ID="
					+ alarm.getID());
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int handleClearanceFromIW(UserProfile user_profile, String alarm_id) {
		// get a clearance msg from RTAttribute to close the reading alarm
		Reading_Alarm_Base alarm = _buffer.get(alarm_id);
		if (alarm != null) {
			alarm.setUser(user_profile);
			;
			alarm.setStatusToClose();

			alarm.deleteFromDB();
			alarm.saveToHisDB();
			alarm.sendCloseToAllCCMs();

			if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_ST_ALARM) {
				// Reading_Alarm_ST_Item st_alarm = (Reading_Alarm_ST_Item)
				// alarm;
				// st_alarm.resetGISFlag();
				// version 6.34
			} else {
				alarm.updateGISDB();
			}

			if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_FIRE_CALLIN
					|| alarm.getAlarmType() == Reading_Alarm_Base.TYPE_PMCS_CALLIN) {
				log.error("ReadingAlarmHandling.handleClearanceFromIW(), Callin Alarm Not Send To UMH, Alarm ID="
						+ alarm_id);
			} else if (alarm.needSendCloseToUMH())
				UMHSendHandling.sendClose_UMH2(alarm_id, alarm.getClearTime());

			CorbaEventChannel.RTAttibuteArrived(alarm.equipmentID());
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error(
					"ReadingAlarmHandling.handleClearanceFromIW(), Alarm ID Not Found in Buffer Alarm ID=" + alarm_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int handleAck(UserProfile user_profile, String alarm_id) {
		Reading_Alarm_Base alarm = _buffer.get(alarm_id);
		if (alarm != null) {
			alarm.setUser(user_profile);

			if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_ST_ALARM) {
				((Reading_Alarm_ST_Item) alarm).sendAckToST();
			} else if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_PMCS_ALARM) {
				((Reading_Alarm_PMCS_Item) alarm).sendAckToEMAS();
			} else if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_FIRE_ALARM) {
				((Reading_Alarm_Fire_Item) alarm).sendAckToEMAS();
			} else if (alarm.getAlarmType() == Reading_Alarm_Base.TYPE_EA_ALARM) {

			}

			if (alarm.getClearTime() != 0) {
				// then this alarm must be closed by interface before IW user
				// ack it
				long temp = alarm.getClearTime(); // keep the original clear
													// time
				alarm.setStatusToACK();
				alarm.setStatusToClose();
				alarm.setClearTime(temp);

				alarm.sendCloseToAllCCMs(); // bacause it is cleared first by
											// eams, so the ack should be
											// treated as close
				alarm.deleteFromDB();
				alarm.saveToHisDB();

				if (alarm.needSendCloseToUMH())
					UMHSendHandling.sendClose_UMH2(alarm_id, temp);

				return GlobalVars.RETURN_SUCCESS;
			} else { // not cleared by eams, so it is a normal ack
				alarm.setStatusToACK();
				alarm.saveToDB();
				alarm.sendAckToAllCCMs();
				return GlobalVars.RETURN_SUCCESS;
			}
		} else {
			log.error("ReadingAlarmHandling.handleClearanceFromEMAS(), Alarm ID Not Found in Buffer, Alarm ID="
					+ alarm_id);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void initBufferFromDB_PMCS(Reading_Alarm_PMCS[] data) {
		for (int i = 0; i < data.length; i++) {
			String status = data[i].status;
			Reading_Alarm_PMCS_Item item = new Reading_Alarm_PMCS_Item(data[i]);
			item.setStatus(status);
			_buffer.add(item);
		}
	}

	public static void initBufferFromDB_PMCSCallin(Reading_Alarm_PMCS[] data) {
		for (int i = 0; i < data.length; i++) {
			String status = data[i].status;
			Reading_Alarm_PMCSCallin_Item item = new Reading_Alarm_PMCSCallin_Item(UserProfile.getNullUserProfile(),
					data[i]);
			item.setStatus(status);
			_buffer.add(item);
		}
	}

	public static void initBufferFromDB_Fire(Reading_Alarm_Fire[] data) {
		for (int i = 0; i < data.length; i++) {
			String status = data[i].status;
			Reading_Alarm_Fire_Item item = new Reading_Alarm_Fire_Item(data[i]);
			item.setStatus(status);
			_buffer.add(item);
		}
	}

	public static void initBufferFromDB_FireCallin(Reading_Alarm_Fire[] data) {
		for (int i = 0; i < data.length; i++) {
			String status = data[i].status;
			Reading_Alarm_FireCallin_Item item = new Reading_Alarm_FireCallin_Item(UserProfile.getNullUserProfile(),
					data[i]);
			item.setStatus(status);
			_buffer.add(item);
		}
	}

	public static void initBufferFromDB_ST(Reading_Alarm_ST[] data) {
		for (int i = 0; i < data.length; i++) {
			String status = data[i].status;
			String tempid = data[i].alarm_id;
			Reading_Alarm_ST_Item item = new Reading_Alarm_ST_Item(data[i]);
			item.setStatus(status);
			item.setAlarmID(tempid);
			_buffer.add(item);
		}
	}

	public static void initBufferFromDB_STCallin(Reading_Alarm_ST[] data) {
		for (int i = 0; i < data.length; i++) {
			String status = data[i].status;
			Reading_Alarm_STCallin_Item item = new Reading_Alarm_STCallin_Item(UserProfile.getNullUserProfile(),
					data[i]);
			item.setStatus(status);
			_buffer.add(item);
		}
	}

	public static void initBufferFromEMAS2(Tech_Alarm_EMAS[] data) {
		// when emas link up, oie read reading alarm from emas2
		// only get reading and fire alarm, exclude tech alarms
		Tech_Alarm_EMAS[] alarms = excludeTechAlarms(data);
		_buffer.initReadingFireAlarmFromEMAS2(alarms);
	}

	public static boolean initBufferFromST(Reading_Alarm_ST_Item[] alarms) {
		log.info("ReadingAlarmHandling.initBufferFromST() Start, Data len=" + alarms.length);
		// Once the ST link is established
		_buffer.add(alarms);
		log.info("ReadingAlarmHandling.initBufferFromST() End");
		return true;
	}

	// public static void mergeAlarm(Reading_Alarm_PMCS[] data) {
	// for (int i = 0; i < data.length; i++) {
	// String class_id = GlobalVars.getClassID(data[i].equipmentId);
	// if (Reading_Alarm_Base.isFireReadingAlarm(class_id, data[i].alarmCode)) {
	// Reading_Alarm_Fire_Item item = new Reading_Alarm_Fire_Item(data[i]);
	// _buffer.add(item);
	// }
	// else if (Reading_Alarm_Base.isPMCSReadingAlarm(class_id,
	// data[i].alarmCode)) {
	// Reading_Alarm_PMCS_Item item = new Reading_Alarm_PMCS_Item(data[i]);
	// _buffer.add(item);
	// }
	// else{
	// log.error("Unkown Reading Alarm="+data[i].toString());
	// }
	// }
	// }

	private static Tech_Alarm_EMAS[] excludeTechAlarms(Tech_Alarm_EMAS[] alarms) {
		List<Tech_Alarm_EMAS> list = new LinkedList<Tech_Alarm_EMAS>();
		for (int i = 0; i < alarms.length; i++) {
			String class_id = GlobalVars.getClassID(alarms[i].equipmentId);
			if (Reading_Alarm_Base.isFireReadingAlarm(class_id, alarms[i].alarmCode)
					|| Reading_Alarm_Base.isPMCSReadingAlarm(class_id, alarms[i].alarmCode)) {
				list.add(alarms[i]);
			}
		} // for
		return list.toArray(new Tech_Alarm_EMAS[0]);
	}

	public static Reading_Alarm[] getRreadingAlarmList() {
		// 8.3.6.29 Operator opens equipment reading alarm list from IW CCM
		return _buffer.getReadingAlarmList();
	}

	// public static Reading_Alarm[] getHisRreadingAlarmList(long startTime,
	// long endTime) {
	// Reading_Alarm[] ret1=getHisRreadingAlarmList_internal(startTime,endTime);
	// Reading_Alarm[]
	// ret2=getHisRreadingAlarmList_PMCSCallin(startTime,endTime);
	// Reading_Alarm[]
	// ret3=getHisRreadingAlarmList_FireCallin(startTime,endTime);
	//
	// Reading_Alarm[] ret=new
	// Reading_Alarm[ret1.length+ret2.length+ret3.length];
	// for(int i=0;i<ret1.length;i++)
	// ret[i]=ret1[i];
	//
	// for(int i=0;i<ret2.length;i++)
	// ret[ret1.length+i]=ret2[i];
	//
	// for(int i=0;i<ret3.length;i++)
	// ret[ret1.length+ret2.length+i]=ret3[i];
	//
	// return ret;
	// }

	// private static Reading_Alarm[] getHisRreadingAlarmList_PMCSCallin(long
	// startTime, long endTime) {
	// try {
	// Reading_Alarm_PMCS[] pmcs = DB_Hist_UMH_Reading_Alarm.getPMCS(startTime,
	// endTime);
	// Reading_Alarm[] alarms = new Reading_Alarm[pmcs.length];
	// for(int i=0;i<pmcs.length;i++){
	// alarms[i]=new Reading_Alarm();
	// alarms[i].reading_alarm_value = GlobalVars.createCorbaAny();
	// pmcs[i].alarm_description = DB_Alarm_Desc.getDesc(pmcs[i]);
	// Reading_Alarm_PMCSHelper.insert(alarms[i].reading_alarm_value, pmcs[i]);
	// alarms[i].class_id = Reading_Alarm_Base.TYPE_PMCS_CALLIN;
	// }
	// return alarms;
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// return new Reading_Alarm[0];
	// }
	// }

	// private static Reading_Alarm[] getHisRreadingAlarmList_FireCallin(long
	// startTime, long endTime) {
	// try {
	// Reading_Alarm_Fire[] fire = DB_Hist_UMH_Reading_Alarm.getFires(startTime,
	// endTime);
	// Reading_Alarm[] alarms = new Reading_Alarm[fire.length];
	// for(int i=0;i<fire.length;i++){
	// alarms[i]=new Reading_Alarm();
	// alarms[i].reading_alarm_value = GlobalVars.createCorbaAny();
	// fire[i].alarm_description = DB_Alarm_Desc.getDesc(fire[i]);
	// Reading_Alarm_FireHelper.insert(alarms[i].reading_alarm_value, fire[i]);
	// alarms[i].class_id = Reading_Alarm_Base.TYPE_FIRE_CALLIN;
	// }
	// return alarms;
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// return new Reading_Alarm[0];
	// }
	// }

	public static Reading_Alarm[] getHisRreadingAlarmList(long startTime, long endTime) {
		List<Reading_Alarm> list = new LinkedList<Reading_Alarm>();

		// pmcs
		try {
			Reading_Alarm_PMCS[] pmcs = DB_His_Reading_Alarm.getPMCS(startTime, endTime);
			for (int i = 0; i < pmcs.length; i++) {
				Reading_Alarm alarm = new Reading_Alarm();
				alarm.class_id = Reading_Alarm_Base.TYPE_PMCS_ALARM;
				alarm.reading_alarm_value = GlobalVars.createCorbaAny();
				Reading_Alarm_PMCSHelper.insert(alarm.reading_alarm_value, pmcs[i]);
				list.add(alarm);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// fire
		try {
			Reading_Alarm_Fire[] fire = DB_His_Reading_Alarm.getFires(startTime, endTime);
			for (int i = 0; i < fire.length; i++) {
				Reading_Alarm alarm = new Reading_Alarm();
				alarm.class_id = Reading_Alarm_Base.TYPE_FIRE_ALARM;
				alarm.reading_alarm_value = GlobalVars.createCorbaAny();
				Reading_Alarm_FireHelper.insert(alarm.reading_alarm_value, fire[i]);
				list.add(alarm);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// ST
		try {
			Reading_Alarm_ST[] st = DB_His_Reading_Alarm.getST(startTime, endTime);
			for (int i = 0; i < st.length; i++) {
				Reading_Alarm alarm = new Reading_Alarm();
				alarm.class_id = Reading_Alarm_Base.TYPE_ST_ALARM;
				alarm.reading_alarm_value = GlobalVars.createCorbaAny();
				Reading_Alarm_STHelper.insert(alarm.reading_alarm_value, st[i]);
				list.add(alarm);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// pmcs callin
		try {
			Reading_Alarm_PMCS[] pmcs_callin = DB_Hist_UMH_Reading_Alarm.getPMCS(startTime, endTime);
			for (int i = 0; i < pmcs_callin.length; i++) {
				Reading_Alarm alarm = new Reading_Alarm();
				alarm.class_id = Reading_Alarm_Base.TYPE_PMCS_CALLIN;
				alarm.reading_alarm_value = GlobalVars.createCorbaAny();
				Reading_Alarm_PMCSHelper.insert(alarm.reading_alarm_value, pmcs_callin[i]);
				list.add(alarm);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		try {
			Reading_Alarm_Fire[] fire_callin = DB_Hist_UMH_Reading_Alarm.getFires(startTime, endTime);
			for (int i = 0; i < fire_callin.length; i++) {
				Reading_Alarm alarm = new Reading_Alarm();
				alarm.class_id = Reading_Alarm_Base.TYPE_FIRE_CALLIN;
				alarm.reading_alarm_value = GlobalVars.createCorbaAny();
				Reading_Alarm_FireHelper.insert(alarm.reading_alarm_value, fire_callin[i]);
				list.add(alarm);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		return list.toArray(new Reading_Alarm[0]);
	}

	/**
	 * CallinAlarm_New_Fire
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Reading_Alarm_Fire
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_Fire(UserProfile user_profile, Reading_Alarm_Fire data, boolean send) {
		log.info("ReadingAlarmHandling.CallinAlarm_New_Fire() Start, Alarm ID =" + data.alarm_id);
		int ret;
		Reading_Alarm_FireCallin_Item item = new Reading_Alarm_FireCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("ReadingAlarmHandling.CallinAlarm_New_Fire() End, Alarm ID =" + data.alarm_id);
		return ret;
	}

	/**
	 * CallinAlarm_New_PMCS
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Reading_Alarm_PMCS
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_PMCS(UserProfile user_profile, Reading_Alarm_PMCS data, boolean send) {
		log.info("ReadingAlarmHandling.CallinAlarm_New_PMCS() Start, Alarm ID =" + data.alarm_id);
		int ret;
		Reading_Alarm_PMCSCallin_Item item = new Reading_Alarm_PMCSCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("ReadingAlarmHandling.CallinAlarm_New_PMCS() End, Alarm ID =" + data.alarm_id);
		return ret;
	}

	/**
	 * CallinAlarm_New_ST
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Reading_Alarm_ST
	 * @param send         boolean
	 * @return int
	 */
	public static int CallinAlarm_New_ST(UserProfile user_profile, Reading_Alarm_ST data, boolean send) {
		log.info("ReadingAlarmHandling.CallinAlarm_New_ST() Start, Alarm ID =" + data.alarm_id);
		int ret;
		Reading_Alarm_STCallin_Item item = new Reading_Alarm_STCallin_Item(user_profile, data);

		if (send) {
			ret = CallinAlarm_New_Send(item);
			item.logUMHSend(user_profile);
		} else {
			ret = CallinAlarm_New_Save(item);
		}
		log.info("ReadingAlarmHandling.CallinAlarm_New_ST() End, Alarm ID =" + data.alarm_id);
		return ret;
	}

	private static int CallinAlarm_New_Send(Reading_Alarm_Base item) {
		Reading_Alarm_Base old = _buffer.get(item.getID());
		if (old == null) { // a new one
			return CallinAlarm_New_Send_New(item);
		} else {
			return CallinAlarm_New_Send_Update(old, item);
		}
	}

	// a new callin alarm comes with send flag=true (send to UMH instantly)
	private static int CallinAlarm_New_Send_New(Reading_Alarm_Base item) {
		int ret;
		ret = UMHSendHandling.send(item);

		_buffer.add(item);
		item.saveToDB();
		item.sendToAllCCMs();
		return ret;
	}

	// a update callin alarm comes with send flag=true (send to UMH instantly)
	private static int CallinAlarm_New_Send_Update(Reading_Alarm_Base old, Reading_Alarm_Base item) {
		int ret;
		ret = UMHSendHandling.send(item);

		old.deleteFromDB();
		_buffer.add(item);
		item.saveToDB();

		item.sendToAllCCMsReplace();
		return ret;
	}

	private static int CallinAlarm_New_Save(Reading_Alarm_Base item) {
		Reading_Alarm_Base old = _buffer.get(item.getID());
		if (old == null) { // a new one
			_buffer.add(item);
			item.saveToDB();
			item.sendToAllCCMs();
		} else { // a updated one
			old.deleteFromDB();
			_buffer.add(item);
			item.saveToDB();
			item.sendToAllCCMsReplace();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * sendPMCSAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Reading_Alarm_PMCS
	 * @return int
	 */
	public static int sendPMCSAlarmToUMH(UserProfile user_profile, Reading_Alarm_PMCS data) {
		log.info("ReadingAlarmHandling.sendPMCSAlarmToUMH(), Alarm ID =" + data.alarm_id);
		Reading_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Reading_Alarm_PMCS_Item item = new Reading_Alarm_PMCS_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);
		}
		log.info("ReadingAlarmHandling.sendPMCSAlarmToUMH() End");
		return ret;
	}

	/**
	 * sendSTAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Reading_Alarm_ST
	 * @return int
	 */
	public static int sendSTAlarmToUMH(UserProfile user_profile, Reading_Alarm_ST data) {
		log.info("ReadingAlarmHandling.sendSTAlarmToUMH(), Alarm ID =" + data.alarm_id);
		Reading_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Reading_Alarm_ST_Item item = new Reading_Alarm_ST_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);
		}
		log.info("ReadingAlarmHandling.sendSTAlarmToUMH() End");
		return ret;
	}

	/**
	 * sendFireAlarmToUMH
	 * 
	 * @param user_profile UserProfile
	 * @param alarm        Reading_Alarm_Fire
	 * @return int
	 */
	public static int sendFireAlarmToUMH(UserProfile user_profile, Reading_Alarm_Fire data) {
		log.info("ReadingAlarmHandling.sendFireAlarmToUMH(), Alarm ID =" + data.alarm_id);
		Reading_Alarm_Base old = _buffer.get(data.alarm_id);
		int ret;
		if (old == null) {
			log.error("Alarm Not Found In Buffer, Alarm ID=" + data.alarm_id);
			ret = GlobalVars.RETURN_FAILED;
		} else {
			Reading_Alarm_Fire_Item item = new Reading_Alarm_Fire_Item(data);
			item.setUser(user_profile);

			ret = UMHSendHandling.send(item);

			// save (or update) buffer and db (the send flag maybe change)
			_buffer.add(item);
			item.updateUMHRelatedFields();

			item.sendToAllCCMsReplace();
			item.logUMHSend(user_profile);
		}
		log.info("ReadingAlarmHandling.sendFireAlarmToUMH() End");
		return ret;
	}

	public static void setFlagsToSuccess(List<String> alarm_ids) {
		Iterator<String> it = alarm_ids.iterator();
		while (it.hasNext()) {
			String id = it.next();
			Reading_Alarm_Base alarm = _buffer.get(id);
			if (alarm != null) {
				it.remove();
				alarm.setUMHFlag_Sent();
				alarm.notifyUMHSendSuccess();
				alarm.updateUMHRelatedFields();
			}
		}
	}

	/**
	 * set alarm flag (send to UMH) from Error to Wait when UMH link up
	 */
	public static void setAllFlagsToWait() {
		_buffer.setAllFlagsToWait();
	}

	/**
	 * set alarm flag (send to UMH) to Error when UMH link down
	 */
	public static void setAllFlagsToError() {
		_buffer.setAllFlagsToError();
	}

	public static int cancelSending(UserProfile user_profile, Reading_Alarm_Base item) {
		if (!item.isUMHFlag_Error()) { // callin alarm can be deleted only when
										// send flag is error
			log.warn("ReadingAlarmHandling.CancelSending(), Failed For the Flag is Not 'E', Alarm ID=" + item.getID());
			return GlobalVars.RETURN_FAILED;
		}

		int ret = UMHSendHandling.cancelSend(item.getID());
		if (ret == GlobalVars.RETURN_SUCCESS) {
			item.setUMHFlag_New();
			item.updateUMHRelatedFields();
			item.sendToAllCCMsReplace();
		} else {
			log.warn("ReadingAlarmHandling.CancelSending(), Cancel Failed");
		}
		item.logUMHCancelSend(user_profile);
		return ret;
	}

	public static Reading_Alarm_Base getAlarmItem(String alarm_id) {
		return _buffer.get(alarm_id);
	}

}
