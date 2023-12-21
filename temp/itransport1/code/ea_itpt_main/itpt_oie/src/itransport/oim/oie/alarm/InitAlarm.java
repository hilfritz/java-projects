package itransport.oim.oie.alarm;

import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Reading_Alarm_ST;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_EMAS_SeqHolder;
import itransport.Tech_Alarm_ERS;
import itransport.Tech_Alarm_GLIDE;
import itransport.Tech_Alarm_GLIDE_SeqHolder;
import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_ST;
import itransport.Tech_Alarm_TTDThreshold;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EMAS_Item;
import itransport.oim.oie.alarm.tech.Tech_Alarm_GLIDE_Item;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.db.ope.DB_Reading_Alarm;
import itransport.oim.oie.db.ope.DB_Tech_Alarm;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When OIE starts, the current alarms' buffer need to be rebuilt.
 * Depends on the previous running mode and current runing mode, there are 4
 * senario. 1) Fallback to fallback, 2) Fallback to platform, 3) Platform to
 * fallback and 4) platform to platform. Each senario has different work flow.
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

public class InitAlarm {
	private static Logger log = Logger.getLogger(InitAlarm.class);
	private static boolean _need_init_emas_alarm = false;
	private static boolean _need_init_glide_alarm = false;

	public static boolean needInitEMASAlarm() {
		return _need_init_emas_alarm;
	}

	public static void setNeedInitEMASAlarm(boolean newValue) {
		_need_init_emas_alarm = newValue;
	}

	public static boolean needInitGlideAlarm() {
		return _need_init_glide_alarm;
	}

	public static void setNeedInitGlideAlarm(boolean newValue) {
		_need_init_glide_alarm = newValue;
	}

	/**
	 * init alarm from Platform to platform
	 */
	private static void init_PP() {
		log.debug("InitAlarm.init_PP() Start");
		// read alarms from current db
		// emas alarms come when corba client emas2 ready, glide alarms when
		// linkup
		initBufferFromCurrentDB();
		log.debug("InitAlarm.init_PP() End");
	}

	/**
	 * when OIE starts, this function to be called to initailize current alarm
	 * buffer
	 */
	public static void init() {
		init_PP();
		// tell IW to refresh alarm
		CorbaEventChannel.alarmListRefresh();
	}

	/**
	 * read tech alarms from platform current db into buffer
	 */
	public static void initBufferFromCurrentDB() {
		Tech_Alarm_EMAS[] emas = InitAlarm.getEMASAlarmsFromDB();
		if (emas.length > 0) {
			TechAlarmHandling.initBufferFromDB_EMAS(emas);
		}

		Tech_Alarm_EMAS[] emas_callin = InitAlarm.getEMASCallInAlarmsFromDB();
		if (emas_callin.length > 0) {
			TechAlarmHandling.initBufferFromDB_EMAS_Callin(emas_callin);
		}

		Tech_Alarm_TTDThreshold[] threshold = InitAlarm.getThresholdAlarmFromDB();
		if (threshold.length > 0) {
			TechAlarmHandling.initBufferFromDB_TTDThreshold(threshold);
		}

		Tech_Alarm_TTDThreshold[] threshold_callin = InitAlarm.getThresholdCallinAlarmFromDB();
		if (threshold_callin.length > 0) {
			TechAlarmHandling.initBufferFromDB_TTDThresholdCallin(threshold_callin);
		}

		Tech_Alarm_GLIDE[] glide = InitAlarm.getGLIDEAlarmsFromDB();
		if (glide.length > 0) {
			TechAlarmHandling.initBufferFromDB_GLIDE(glide);
		}

		Tech_Alarm_GLIDE[] glide_callin = InitAlarm.getGLIDECallInAlarmsFromDB();
		if (glide_callin.length > 0) {
			TechAlarmHandling.initBufferFromDB_GLIDE_CallIn(glide_callin);
		}

		Tech_Alarm_JEYE[] jeye = InitAlarm.getJEyeAlarmsFromDB();
		if (jeye.length > 0) {
			TechAlarmHandling.initBufferFromDB_JEYE(jeye);
		}

		Tech_Alarm_JEYE[] jeyecallin = InitAlarm.getJEyeCallinAlarmsFromDB();
		if (jeyecallin.length > 0) {
			TechAlarmHandling.initBufferFromDB_JEYECallin(jeyecallin);
		}

		Tech_Alarm_ERS[] ers = InitAlarm.getERSAlarmsFromDB();
		if (ers.length > 0) {
			TechAlarmHandling.initBufferFromDB_ERS(ers);
		}

		Tech_Alarm_ST[] st = InitAlarm.getSTAlarmsFromDB();
		if (st.length > 0) {
			TechAlarmHandling.initBufferFromDB_ST(st);
		}

		Tech_Alarm_ST[] stcallin = InitAlarm.getSTCallinAlarmsFromDB();
		if (stcallin.length > 0) {
			TechAlarmHandling.initBufferFromDB_ST(stcallin);
		}

		// read reading alarms from platform current db into buffer
		Reading_Alarm_PMCS[] pmcs = InitAlarm.getPMCSAlarmsFromDB();
		if (pmcs.length > 0) {
			ReadingAlarmHandling.initBufferFromDB_PMCS(pmcs);
		}

		Reading_Alarm_PMCS[] pmcscallin = InitAlarm.getPMCSCallinAlarmsFromDB();
		if (pmcscallin.length > 0) {
			ReadingAlarmHandling.initBufferFromDB_PMCSCallin(pmcscallin);
		}

		Reading_Alarm_ST[] streading = InitAlarm.getSTReadingAlarmsFromDB();
		if (streading.length > 0) {
			ReadingAlarmHandling.initBufferFromDB_ST(streading);
		}

		Reading_Alarm_Fire[] fire = InitAlarm.getFireAlarmsFromDB();
		if (fire.length > 0) {
			ReadingAlarmHandling.initBufferFromDB_Fire(fire);
		}

		Reading_Alarm_Fire[] firecallin = InitAlarm.getFireCallinAlarmsFromDB();
		if (firecallin.length > 0) {
			ReadingAlarmHandling.initBufferFromDB_FireCallin(firecallin);
		}

		itransportEA.Tech_Alarm_EA[] ea = InitAlarm.getEAAlarmsFromDB();
		if (ea.length > 0) {
			TechAlarmHandling.initBufferFromDB_EA(ea);
		}

		itransport.Tech_Alarm_Itpt[] itpt = InitAlarm.getItptAlarmsFromDB();
		if (itpt.length > 0) {
			TechAlarmHandling.initBufferFromDB_ItptCallin(itpt);
		}

	}

	private static Tech_Alarm_JEYE[] getJEyeCallinAlarmsFromDB() {
		try {
			Tech_Alarm_JEYE[] alarms = DB_Tech_Alarm.getTechAlarmJEYECallin();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_JEYE[0];
		}
	}

	private static Tech_Alarm_JEYE[] getJEyeAlarmsFromDB() {
		try {
			Tech_Alarm_JEYE[] alarms = DB_Tech_Alarm.getTechAlarmJEYE();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_JEYE[0];
		}
	}

	private static Tech_Alarm_ST[] getSTAlarmsFromDB() {
		try {
			Tech_Alarm_ST[] alarms = DB_Tech_Alarm.getTechAlarmST();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_ST[0];
		}
	}

	private static Tech_Alarm_ST[] getSTCallinAlarmsFromDB() {
		try {
			Tech_Alarm_ST[] alarms = DB_Tech_Alarm.getTechAlarmSTCallin();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_ST[0];
		}
	}

	// //////////////////////ver ERS////////////////////////
	private static Tech_Alarm_ERS[] getERSAlarmsFromDB() {
		try {
			Tech_Alarm_ERS[] alarms = DB_Tech_Alarm.getTechAlarmERS();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_ERS[0];
		}
	}

	// ////////////////////////////////////////////

//	/**
//	 * read emas tech alarm from fallback current db
//	 */

//	public static void restoreFallbackCurrentAlarm() {
//		try {
//			Tech_Alarm_EMAS[] emas_alarms = DB_Fallback.getEMASAlarm();
//
//			// delete this alarm in platform db
//			for (int i = 0; i < emas_alarms.length; i++) {
//				DB_Tech_Alarm.delete(emas_alarms[i].alarm_id);
//				try {
//					DB_Tech_Alarm.save(emas_alarms[i]);
//				} catch (Exception e) {
//					ErrorHandling.DBError(e);
//				}
//			}
//
//			// if(emas_alarms.length>0)
//			// TechAlarmHandling.mergeFallbackAlarm_EMAS(emas_alarms);
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//		}
//
//		// read glide tech alarm from fallback current db
//		try {
//			Tech_Alarm_GLIDE[] glide_alarms = DB_Fallback.getGLIDEAlarm();
//
//			// delete this alarm in platform db
//			for (int i = 0; i < glide_alarms.length; i++) {
//				DB_Tech_Alarm.delete(glide_alarms[i].alarm_id);
//				try {
//					DB_Tech_Alarm.save(glide_alarms[i]);
//				} catch (Exception e) {
//					ErrorHandling.DBError(e);
//				}
//			}
//
//			// if(glide_alarms.length>0)
//			// TechAlarmHandling.mergeFallbackAlarm_Glide(glide_alarms);
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//		}
//
//		// read ttd threshold alarm from fallback current db
//		try {
//			Tech_Alarm_TTDThreshold[] threshold_alarms = DB_Fallback.getTTDThresholdAlarm();
//			// delete this alarm in platform db
//
//			for (int i = 0; i < threshold_alarms.length; i++) {
//				DB_Tech_Alarm.delete(threshold_alarms[i].alarm_id);
//				try {
//					DB_Tech_Alarm.save(threshold_alarms[i]);
//				} catch (Exception e) {
//					ErrorHandling.DBError(e);
//				}
//			}
//
//			// if(threshold_alarms.length>0)
//			// TechAlarmHandling.mergeFallbackAlarm_TTDThreshold(threshold_alarms);
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//		}
//
//		// read reading (pmcs and fire) alarm from fallback current db
//		try {
//			Reading_Alarm_PMCS[] reading_alarms = DB_Fallback.getReadingAlarm();
//
//			for (int i = 0; i < reading_alarms.length; i++) {
//				DB_Tech_Alarm.delete(reading_alarms[i].alarm_id);
//				try {
//					DB_Reading_Alarm.savePMCS(reading_alarms[i]);
//				} catch (Exception e) {
//					ErrorHandling.DBError(e);
//				}
//			}
//			// if(reading_alarms.length>0)
//			// ReadingAlarmHandling.mergeAlarm(reading_alarms);
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//		}
//	}

	private static itransport.Tech_Alarm_Itpt[] getItptAlarmsFromDB() {
		try {
			itransport.Tech_Alarm_Itpt[] alarms = DB_Tech_Alarm.getTechAlarmItptCallin();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new itransport.Tech_Alarm_Itpt[0];
		}
	}

	private static itransportEA.Tech_Alarm_EA[] getEAAlarmsFromDB() {
		try {
			itransportEA.Tech_Alarm_EA[] alarms = DB_Tech_Alarm.getTechAlarmEA();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new itransportEA.Tech_Alarm_EA[0];
		}
	}

	private static Tech_Alarm_EMAS[] getEMASAlarmsFromDB() {
		try {
			Tech_Alarm_EMAS[] alarms = DB_Tech_Alarm.getTechAlarmEMAS();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_EMAS[0];
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	private static Tech_Alarm_EMAS[] getEMASCallInAlarmsFromDB() {
		try {
			Tech_Alarm_EMAS[] alarms = DB_Tech_Alarm.getTechAlarmEMASCallIn();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_EMAS[0];
		}
	}

	//

	private static Tech_Alarm_TTDThreshold[] getThresholdAlarmFromDB() {
		try {
			Tech_Alarm_TTDThreshold[] alarms = DB_Tech_Alarm.getTechAlarmTTDThreshold();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_TTDThreshold[0];
		}
	}

	private static Tech_Alarm_TTDThreshold[] getThresholdCallinAlarmFromDB() {
		try {
			Tech_Alarm_TTDThreshold[] alarms = DB_Tech_Alarm.getTechAlarmTTDThresholdCallin();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_TTDThreshold[0];
		}
	}

	private static Tech_Alarm_GLIDE[] getGLIDEAlarmsFromDB() {
		try {
			Tech_Alarm_GLIDE[] alarms = DB_Tech_Alarm.getTechAlarmGLIDE();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_GLIDE[0];
		}
	}

	// added by Wang Dongyun on 20050125 for UMH
	private static Tech_Alarm_GLIDE[] getGLIDECallInAlarmsFromDB() {
		try {
			Tech_Alarm_GLIDE[] alarms = DB_Tech_Alarm.getTechAlarmGLIDECallIn();
			return alarms;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new Tech_Alarm_GLIDE[0];
		}
	}

	//

	private static Reading_Alarm_PMCS[] getPMCSAlarmsFromDB() {
		try {
			return DB_Reading_Alarm.getAll_PMCS();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Reading_Alarm_PMCS[0];
		}
	}

	private static Reading_Alarm_PMCS[] getPMCSCallinAlarmsFromDB() {
		try {
			return DB_Reading_Alarm.getAll_PMCSCallin();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Reading_Alarm_PMCS[0];
		}
	}

	private static Reading_Alarm_Fire[] getFireAlarmsFromDB() {
		try {
			return DB_Reading_Alarm.getAll_Fire();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Reading_Alarm_Fire[0];
		}
	}

	private static Reading_Alarm_Fire[] getFireCallinAlarmsFromDB() {
		try {
			return DB_Reading_Alarm.getAll_FireCallin();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Reading_Alarm_Fire[0];
		}
	}

	private static Reading_Alarm_ST[] getSTReadingAlarmsFromDB() {
		try {
			return DB_Reading_Alarm.getAll_ST();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Reading_Alarm_ST[0];
		}
	}

	/**
	 * When EMAS interface down and then up, OIE will read alarms from EMAS DB, and
	 * then merge them with current alarms in OIE. So OIE will not lose alarms
	 * generated during the down time.
	 * 
	 * @return boolean
	 */
	public static boolean iniEMASAlarmFromEMAS2() {
		Tech_Alarm_EMAS[] data = getEMASAlarmFromEMAS2();
		log.debug("IniAlarm.iniEMASAlarmFromEMAS2");

		if (data != null) {
			Tech_Alarm_EMAS[] emas_data = excludeReadingAlarms(data);

			Tech_Alarm_EMAS_Item[] alarmItems = new Tech_Alarm_EMAS_Item[emas_data.length];
			for (int i = 0; i < alarmItems.length; i++) {
				alarmItems[i] = new Tech_Alarm_EMAS_Item(emas_data[i]);

			}
			TechAlarmHandling.initBufferFromEMAS2(alarmItems);
			ReadingAlarmHandling.initBufferFromEMAS2(data);
			// tell IW to refresh alarm
			CorbaEventChannel.alarmListRefresh();
			return true;
		} else {
			return false;
		}
	}

	private static Tech_Alarm_EMAS[] excludeReadingAlarms(Tech_Alarm_EMAS[] data) {
		List<Tech_Alarm_EMAS> list = new LinkedList<Tech_Alarm_EMAS>();
		for (int i = 0; i < data.length; i++) {
			String class_id = GlobalVars.getClassID(data[i].equipmentId);
			if (!Reading_Alarm_Base.isFireReadingAlarm(class_id, data[i].alarmCode)
					&& !Reading_Alarm_Base.isPMCSReadingAlarm(class_id, data[i].alarmCode)) {
				list.add(data[i]);
			}
		} // for
		return list.toArray(new Tech_Alarm_EMAS[0]);
	}

	private static Tech_Alarm_EMAS[] getEMASAlarmFromEMAS2() {
		Tech_Alarm_EMAS_SeqHolder alarms = new Tech_Alarm_EMAS_SeqHolder();
		if (CorbaClientEMAS2.OE_GetCurrentAlarms(alarms) == GlobalVars.RETURN_SUCCESS) {
			return alarms.value;
		} else {
			log.error("CorbaClientEMAS2.OE_GetCurrentAlarms() Failed");
			return null;
		}
	}

	/**
	 * When the link of OIE and GLIDE interface down/up, OIE will read all current
	 * alarms from GLIDE so OIE will not lose the alarms generated during the down
	 * time.
	 * 
	 * @return boolean
	 */
	public static boolean initFromGlide() {
		log.debug("InitAlarm.initFromGlide()");
		Tech_Alarm_GLIDE[] data = getGlideAlarmFromGlide();

		if (data != null) {
			Tech_Alarm_GLIDE_Item[] alarmItems = new Tech_Alarm_GLIDE_Item[data.length];
			for (int i = 0; i < data.length; i++) {
				alarmItems[i] = new Tech_Alarm_GLIDE_Item(data[i]);

			}
			TechAlarmHandling.initBufferFromGlide(alarmItems);
			// tell IW to refresh alarm
			CorbaEventChannel.alarmListRefresh();
			return true;
		} else {
			return false;
		}
	}

	private static Tech_Alarm_GLIDE[] getGlideAlarmFromGlide() {
		log.debug("InitAlarm.getGlideAlarmFromGlide()");
		Tech_Alarm_GLIDE_SeqHolder holder = new Tech_Alarm_GLIDE_SeqHolder();
		int ret = CorbaClientGLIDE.OG_getAlarms(holder);
		if (ret != GlobalVars.RETURN_FAILED) {
			log.debug("InitAlarm.getGlideAlarmFromGlide(), Get Alarms Successed From GLIDE");
			return holder.value;
		} else {
			log.warn("InitAlarm.getGlideAlarmFromGlide(), OG_getAlarms() Failed, Return Value=" + ret);
			return null;
		}
	}

}
