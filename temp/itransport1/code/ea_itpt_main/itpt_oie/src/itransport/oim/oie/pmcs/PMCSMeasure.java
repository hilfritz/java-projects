package itransport.oim.oie.pmcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.PMCS;
import itransport.PMCSSeqHolder;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.db.his.DB_His_Emas_Pmcs_Rt_Attr;
import itransport.oim.oie.db.his.DB_His_PMCS_Measure;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;
import itransport.utils.run.Runn;

public class PMCSMeasure {
	private static Logger log = Logger.getLogger(PMCSMeasure.class);
	public static final Integer Field_Air_Flow_Velocity = new Integer(1); // measure
	public static final Integer Field_CO_Level = new Integer(2); // measure
	public static final Integer Field_Visibility = new Integer(3); // measure
	public static final Integer Field_Temperature = new Integer(4); // temperature
	public static final Integer Field_Light_Luminance = new Integer(5); // luminance
	public static final Integer Field_Voltage = new Integer(6); // meas_volt
	public static final Integer Field_Current = new Integer(7); // meas_current
	public static final Integer Field_Power = new Integer(8); // meas_watt
	public static final Integer Field_Boost_Burning_Hours = new Integer(9); // hours
	public static final Integer Field_Run_Time = new Integer(10); // meas_hours
	public static final Integer Field_Ctl_Run_Time = new Integer(11); // meas_hours

	private static Map<String, String> _mapTables = new HashMap<String, String>();
	private static Map<Integer, String> _mapFields = new HashMap<Integer, String>();

	static {
		// the relationship between table name and class id
		_mapTables.put("air", "GISDBO.GIS_PMCS_AIRCON_FAN");
		_mapTables.put("rtp", "GISDBO.GIS_PMCS_AIRCON_TEMP");
		_mapTables.put("tmp", "GISDBO.GIS_PMCS_DRAINAGE_PUMP");
		_mapTables.put("dwp", "GISDBO.GIS_PMCS_DRAINAGE_PUMP");

		_mapTables.put("clp", "GISDBO.GIS_PMCS_DRAINAGE_PUMP");
		_mapTables.put("pfa", "GISDBO.GIS_PMCS_FIRE_STAIRCASE_FAN");
		_mapTables.put("nfa", "GISDBO.GIS_PMCS_FIRE_STAIRCASE_FAN");

		_mapTables.put("pho", "GISDBO.GIS_PMCS_LIGHTING_CONTROL");
		_mapTables.put("blg", "GISDBO.GIS_PMCS_LIGHTING_SWITCHUNIT");

		_mapTables.put("hiv", "GISDBO.GIS_PMCS_POWER_EQUIP");
		_mapTables.put("hic", "GISDBO.GIS_PMCS_POWER_EQUIP");
		_mapTables.put("hip", "GISDBO.GIS_PMCS_POWER_EQUIP");
		_mapTables.put("hvf", "GISDBO.GIS_PMCS_POWER_EQUIP");
		_mapTables.put("gen", "GISDBO.GIS_PMCS_POWER_EQUIP");

		_mapTables.put("ane", "GISDBO.GIS_PMCS_VENT_AIRQUALITY");
		_mapTables.put("cot", "GISDBO.GIS_PMCS_VENT_AIRQUALITY");
		_mapTables.put("coe", "GISDBO.GIS_PMCS_VENT_AIRQUALITY");
		_mapTables.put("vis", "GISDBO.GIS_PMCS_VENT_AIRQUALITY");

		_mapTables.put("jfa", "GISDBO.GIS_PMCS_VENT_FAN");
	}

	static {
		// the relationship between Field name and Measure Type Code
		_mapFields.put(Field_Air_Flow_Velocity, "measure");
		_mapFields.put(Field_CO_Level, "measure");
		_mapFields.put(Field_Visibility, "measure");
		_mapFields.put(Field_Temperature, "temperature");
		_mapFields.put(Field_Light_Luminance, "luminance");
		_mapFields.put(Field_Voltage, "meas_volt");
		_mapFields.put(Field_Current, "meas_current");
		_mapFields.put(Field_Power, "meas_watt");
		_mapFields.put(Field_Boost_Burning_Hours, "hours");
		_mapFields.put(Field_Run_Time, "meas_hour");
		_mapFields.put(Field_Ctl_Run_Time, "meas_ctl_run_time");
	}

	private static boolean _needReadFromEMAS2 = false;

	public static boolean needReadFromEMAS2() {
		return _needReadFromEMAS2;
	}

	private static void setNeedReadFromEMAS2(boolean value) {
		_needReadFromEMAS2 = value;
	}

	/**
	 * PMCS measure comes from EMAS interface. OIE updates it into database.
	 * 
	 * @param conn            Connection
	 * @param detectDate      long
	 * @param equipmentId     String
	 * @param measureTypeCode int
	 * @param measure         float
	 * @return short
	 */
	public static short process_PMCSMeasure(Connection conn, long detectDate, java.lang.String equipmentId,
			int measureTypeCode, float measure) {
		// msg comes from CorbaServerEMAS
		// log.debug("PMCSMeasure.process_PMCSMeasure \n" + "DetectDate=" +
		// detectDate + ", EquipmentId=" + equipmentId +
		// ", MeasureTypeCode=" + measureTypeCode + ", Measure=" +
		// measure);

		// in platform, update database
		String class_id = GlobalVars.getClassID(equipmentId);
		// get table name from class id
		String table_name = _mapTables.get(class_id);
		String field_name = _mapFields.get(new Integer(measureTypeCode));

		if (table_name == null || field_name == null) {
			log.error("PMCSMeasure.process_PMCSMeasure(), Wrong Eqt ID Or Measure Type Code, Eqt ID=" + equipmentId
					+ ", Measure Type Code=" + measureTypeCode);
			return GlobalVars.RETURN_FAILED;
		}

		// update: because incompatible convention, when cls id=clp or tmp or
		// dwp and measureTypeCode=10,
		// corresponding field should be hour instead of meas_hour---Chen Gang.
		// Nov. 13, 2003
		if (measureTypeCode == 10 && (!table_name.equals("GISDBO.GIS_PMCS_POWER_EQUIP"))) {
			field_name = "hours";
		} else if (measureTypeCode == 11 && (!table_name.equals("GISDBO.GIS_PMCS_POWER_EQUIP"))) { // Added for the
																									// control command
			field_name = "ctl_run_time"; // run time

			// Added threshold checking
			int getConfiguredVal = DB_His_Emas_Pmcs_Rt_Attr.getJetFanThreshold(equipmentId);

			if (getConfiguredVal < measure) {
				DB_His_Emas_Pmcs_Rt_Attr.setJetFanThreshold(equipmentId, getConfiguredVal);
				DB_His_Emas_Pmcs_Rt_Attr.checkJetFanThreshold(equipmentId);
			} else {
				DB_His_Emas_Pmcs_Rt_Attr.removeEqtIDFromLocalBuffer(equipmentId);
			}

			// Ensure Periodic Jetfan Minutes Run Time Message thread alive
			JetfanRunTimeMinutesBroadcaster.ensureAlive();
		}

		String sql = "UPDATE " + table_name + " SET " + field_name + "=? WHERE eqt_id=?";

		short ret;
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement(sql);
			int i = 1;
			st.setFloat(i++, measure);
			st.setString(i++, equipmentId);

			st.executeUpdate();
			ret = GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			ret = GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(st);
		}
		return ret;
	}

	public static int saveToHisDB(long detectDate, java.lang.String eqtID, long measureCode, float Measure) {
		try {
			DB_His_PMCS_Measure.save(detectDate, eqtID, (short) measureCode, Measure);
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.DBError("PMCS Save Failed, PMCS Date=" + detectDate + ", Eqt ID=" + eqtID + ", Measure Code="
					+ measureCode + ", Measure=" + Measure, e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * Get lastest PMCS Date so we know the start point to get history PMCS (no more
	 * than 7 days)
	 */
	private static long getLatestPMCSDate() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -7);
		long startDate = cal.getTime().getTime(); // at most get data of 7 days

		try {
			long latestPMCSDate = DB_His_PMCS_Measure.getLastestDate(); // get
			// latest
			// date
			// of
			// our
			// data
			if (latestPMCSDate > startDate) {
				startDate = latestPMCSDate; // only need to read the missed data
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		return startDate;
	}

	/**
	 * When OIE start, read history PMCS from EMAS to fill the data gap (i.e. some
	 * PMCS data lost during the down time
	 */
	public static int readPMCSFromEMAS2() {
		long startDate = getLatestPMCSDate();
		log.info("readPMCSFromEMAS2() Start, Start Date=" + new Date(startDate));
		long endDate = System.currentTimeMillis();

		PMCSSeqHolder pmcs = new PMCSSeqHolder();
		int ret = CorbaClientEMAS2.OE_GetPastPMCSMeasures(startDate, endDate, pmcs);
		if (ret == GlobalVars.RETURN_SUCCESS) {
			log.info("readPMCSFromEMAS2() Success, Data Len=" + pmcs.value.length);
			setNeedReadFromEMAS2(false);
			saveToHisDB(pmcs.value);
		} else {
			setNeedReadFromEMAS2(true);
			log.error("readPMCSFromEMAS2() Failed");
		}
		log.info("readPMCSFromEMAS2() End");
		return ret;
	}

	private static void saveToHisDB(final PMCS[] data) {
		log.debug("PMCSMeasure.saveToHisDB() Start, Data Len=" + data.length);
		Runn.run(new Runnable() {
			@Override
			public void run() {
				try {
					log.debug("PMCSMeasure.saveToHisDB() Task Start");
					List<PMCS> list = new LinkedList<PMCS>();
					for (int i = 0; i < data.length; i++) {
						list.add(data[i]);
						if (list.size() > 199) { // batch save for every 200 items
							saveToHisDB_Internal(list);
							list.clear();
						}
					} // for
					saveToHisDB_Internal(list); // save the left items
					log.debug("PMCSMeasure.saveToHisDB() Task End");
				} catch (Exception e) {
					log.error("Error:", e);
				}
			}
		});
		log.debug("PMCSMeasure.saveToHisDB() End");
	}

	private static void saveToHisDB_Internal(List<PMCS> list) {
		if (list.size() == 0) {
			return;
		}

		try {
			DB_His_PMCS_Measure.saveBatch(list);
		} catch (SQLException e) {
			ErrorHandling.DBError("Batch Save Failed, To Save Data One By One", e);
			// if any error, save the data one by one
			saveToHisDBOneByOne(list);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

	private static int saveToHisDBOneByOne(List<PMCS> list) {
		Iterator<PMCS> it = list.iterator();
		while (it.hasNext()) {
			PMCS data = it.next();
			try {
				DB_His_PMCS_Measure.save(data.PMCSDT, data.equipmentId, data.PMCSType, data.PMCSValue);
				return GlobalVars.RETURN_SUCCESS;
			} catch (SQLException e) {
				ErrorHandling.DBError("PMCS Save Failed, PMCS=" + data.toString(), e);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
		return GlobalVars.RETURN_FAILED;
	}
}
