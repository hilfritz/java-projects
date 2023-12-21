package itransport.tim.diss.daoInternal;

import itransport.DisseIncidentListHelper;
import itransport.DisseIncidentListHolder;
import itransport.NEA24HrForeCastListHolder;
import itransport.NEA2HrNowCastListHolder;
import itransport.NEA4DaysOutlookListHolder;
import itransport.NEAAmbientPSIListHolder;
import itransport.NEAWeatherDataListHolder;
import itransport.PubCCTVInfoListHolder;
import itransport.UMHSMSInDataListHolder;
import itransport.structDisseIncident;
import itransport.structNEA24HrForeCast;
import itransport.structNEA2HrNowCast;
import itransport.structNEA4DaysOutlook;
import itransport.structNEAAmbientPSI;
import itransport.structNEAWeatherData;
import itransport.structPubCCTVInfo;
import itransport.structUMHSMSInData;
import itransport.tim.diss.daoInternal.data.DATASET;
import itransport.tim.diss.daoInternal.data.TRECORD;
import itransport.tim.diss.daoInternal.data.TSTATION;
import itransport.tim.diss.daoInternal.data.TRECORD.READING;
import itransport.tim.diss.sysaw.DissemDbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InternalDao {
	private final static DateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
	public final static String AMBIENT_PSI = "OVERALL AND REGIONAL PSI DATA (24HR PSI, 3HR PSI, POLLUTANT CONCENTRATION AND SUB-INDEX).";
	public final static String WEATHER_DATA = "5-MIN RAINFALL DATA FROM THE WEATHER STATIONS";

	public static boolean saveNEAMqDataToDB(DATASET dataset) {
		System.out.println("NEA_MQ: NeaMqDB.saveToDB type=" + dataset.getType());

		if (AMBIENT_PSI.equalsIgnoreCase(dataset.getType())) {
			return saveNEAAmbientPsi(dataset.getSTATION());
		} else if (WEATHER_DATA.equalsIgnoreCase(dataset.getType())) {
			return saveNEAWeatherData(dataset.getSTATION());
		} else {
			System.out.println("NEA_MQ: Ignore type=" + dataset.getType());
			return false;
		}
	}

	public static boolean loadNEAMqDataFromDB(String type, Date maxDate, NEAAmbientPSIListHolder ambientPSIRecords, NEAWeatherDataListHolder weatherDataRecords) {
		System.out.println("NEA_MQ: NeaMqDB.loadFromDB type=" + type + ", maxDate=" + maxDate);

		if (AMBIENT_PSI.equalsIgnoreCase(type)) {
			return loadNEAAmbientPsi(maxDate, ambientPSIRecords);
		} else if (WEATHER_DATA.equalsIgnoreCase(type)) {
			return loadNEAWeatherData(maxDate, weatherDataRecords);
		} else {
			System.out.println("NEA_MQ: Ignore type=" + type);
			return false;
		}
	}

	public static boolean deleteNEAMqDataFromDB(String type, Date maxDate) {
		System.out.println("NEA_MQ: NeaMqDB.deleteFromDB type=" + type + ", maxDate=" + maxDate);

		if (AMBIENT_PSI.equalsIgnoreCase(type)) {
			return deleteNEAAmbientPsi(maxDate);
		} else if (WEATHER_DATA.equalsIgnoreCase(type)) {
			return deleteNEAWeatherData(maxDate);
		} else {
			System.out.println("NEA_MQ: Ignore type=" + type);
			return false;
		}
	}

	private static boolean saveNEAWeatherData(List<TSTATION> station) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn
					.prepareStatement("REPLACE NEA_WEATHER_DATA (RECORD_DATETIME,ID,NAME,STATUS,LATITUDE,LONGITUDE,DBT_1M_F,DBT_1M_F_UNIT,TB1_RAINFALL_5MIN_TOTAL_F,TB1_RAINFALL_5MIN_TOTAL_F_UNIT,TB1_RAINFALL_30MIN_TOTAL_F,TB1_RAINFALL_30MIN_TOTAL_F_UNIT,TB1_RAINFALL_1HR_TOTAL_F,TB1_RAINFALL_1HR_TOTAL_F_UNIT)"
							+ " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

			int recordCount = 0;
			for (TSTATION s : station) {

				for (TRECORD record : s.getRECORD()) {
					int i = 1;
					psmt.setTimestamp(i++, getRecordDatetime(record.getTimestamp()));
					psmt.setString(i++, s.getID());
					psmt.setString(i++, s.getNAME());
					psmt.setString(i++, s.getSTATUS());
					if (s.getLATITUDE() != null) {
						psmt.setFloat(i++, s.getLATITUDE());
					} else {
						psmt.setNull(i++, Types.FLOAT);
					}
					if (s.getLONGITUDE() != null) {
						psmt.setFloat(i++, s.getLONGITUDE());
					} else {
						psmt.setNull(i++, Types.FLOAT);
					}
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.DBT_1M_F));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.DBT_1M_F_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.TB1_RAINFALL_5MIN_TOTAL_F));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.TB1_RAINFALL_5MIN_TOTAL_F_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.TB1_RAINFALL_1HR_TOTAL_F));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.TB1_RAINFALL_1HR_TOTAL_F_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.TB1_RAINFALL_30MIN_TOTAL_F));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.TB1_RAINFALL_30MIN_TOTAL_F_UNIT));

					psmt.addBatch();
					recordCount++;
				}
			}
			psmt.executeBatch();
			conn.commit();

			System.out.println("NEA_MQ: Inserted " + recordCount + " records into NEA_WEATHER_DATA");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	private static boolean saveNEAAmbientPsi(List<TSTATION> station) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn
					.prepareStatement("REPLACE NEA_AMBIENT_PSI (RECORD_DATETIME,ID,NAME,STATUS,LATITUDE,LONGITUDE,NPSI,NPSI_CO,NPSI_SO2,NPSI_NO2,NPSI_O3,NPSI_PM10,NPSI_PM25,NPSI_PM25_3HR,NO2_1HR_MAX,NO2_1HR_MAX_UNIT,O3_8HR_MAX,O3_8HR_MAX_UNIT,SO2_24HR,SO2_24HR_UNIT,PM25_24HR,PM25_24HR_UNIT,PM10_24HR,PM10_24HR_UNIT,CO_8HR_MAX,CO_8HR_MAX_UNIT)"
							+ " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

			int recordCount = 0;
			for (TSTATION s : station) {

				for (TRECORD record : s.getRECORD()) {
					int i = 1;
					psmt.setTimestamp(i++, getRecordDatetime(record.getTimestamp()));
					psmt.setString(i++, s.getID());
					psmt.setString(i++, s.getNAME());
					psmt.setString(i++, s.getSTATUS());
					if (s.getLATITUDE() != null) {
						psmt.setFloat(i++, s.getLATITUDE());
					} else {
						psmt.setNull(i++, Types.FLOAT);
					}
					if (s.getLONGITUDE() != null) {
						psmt.setFloat(i++, s.getLONGITUDE());
					} else {
						psmt.setNull(i++, Types.FLOAT);
					}
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_CO));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_SO2));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_NO2));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_O3));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_PM10));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_PM25));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NPSI_PM25_3HR));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.NO2_1HR_MAX));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.NO2_1HR_MAX_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.O3_8HR_MAX));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.O3_8HR_MAX_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.SO2_24HR));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.SO2_24HR_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.PM25_24HR));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.PM25_24HR_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.PM10_24HR));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.PM10_24HR_UNIT));
					psmt.setFloat(i++, getNEAMqReadingValue(record.getREADING(), NEA_TYPES.CO_8HR_MAX));
					psmt.setString(i++, getNEAMqReadingUnit(record.getREADING(), NEA_TYPES.CO_8HR_MAX_UNIT));

					psmt.addBatch();
					recordCount++;
				}
			}
			psmt.executeBatch();
			conn.commit();

			System.out.println("NEA_MQ: Inserted " + recordCount + " records into NEA_AMBIENT_PSI");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	private static boolean loadNEAAmbientPsi(Date maxDate, NEAAmbientPSIListHolder ambientPSIRecords) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structNEAAmbientPSI> results = new ArrayList<structNEAAmbientPSI>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT * FROM NEA_AMBIENT_PSI WHERE RECORD_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(maxDate.getTime()));

			rs = psmt.executeQuery();
			while (rs.next()) {
				structNEAAmbientPSI data = new structNEAAmbientPSI();
				data.record_datetime = rs.getTimestamp("RECORD_DATETIME").getTime();
				data.id = getDBString(rs, "ID");
				data.name = getDBString(rs, "NAME");
				data.status = getDBString(rs, "STATUS");
				data.latitude = getDBFloat(rs, "LATITUDE");
				data.longitude = getDBFloat(rs, "LONGITUDE");
				data.npsi = getDBFloat(rs, "NPSI");
				data.npsi_co = getDBFloat(rs, "NPSI_CO");
				data.npsi_so2 = getDBFloat(rs, "NPSI_SO2");
				data.npsi_no2 = getDBFloat(rs, "NPSI_NO2");
				data.npsi_o3 = getDBFloat(rs, "NPSI_O3");
				data.npsi_pm10 = getDBFloat(rs, "NPSI_PM10");
				data.npsi_pm25 = getDBFloat(rs, "NPSI_PM25");
				data.npsi_pm25_3hr = getDBFloat(rs, "NPSI_PM25_3HR");
				data.no2_1hr_max = getDBFloat(rs, "NO2_1HR_MAX");
				data.no2_1hr_max_unit = getDBString(rs, "NO2_1HR_MAX_UNIT");
				data.o3_8hr_max = getDBFloat(rs, "O3_8HR_MAX");
				data.o3_8hr_max_unit = getDBString(rs, "O3_8HR_MAX_UNIT");
				data.so2_24hr = getDBFloat(rs, "SO2_24HR");
				data.so2_24hr_unit = getDBString(rs, "SO2_24HR_UNIT");
				data.pm25_24hr = getDBFloat(rs, "PM25_24HR");
				data.pm25_24hr_unit = getDBString(rs, "PM25_24HR_UNIT");
				data.pm10_24hr = getDBFloat(rs, "PM10_24HR");
				data.pm10_24hr_unit = getDBString(rs, "PM10_24HR_UNIT");
				data.co_8hr_max = getDBFloat(rs, "CO_8HR_MAX");
				data.co_8hr_max_unit = getDBString(rs, "CO_8HR_MAX_UNIT");

				results.add(data);
			}
			
			ambientPSIRecords.value = results.toArray(new structNEAAmbientPSI[0]);
			System.out.println("NEA_MQ: Loaded " + results.size() + " records from NEA_AMBIENT_PSI");
			
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			ambientPSIRecords.value = new structNEAAmbientPSI[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	private static boolean loadNEAWeatherData(Date maxDate, NEAWeatherDataListHolder weatherDataRecords) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structNEAWeatherData> results = new ArrayList<structNEAWeatherData>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT * FROM NEA_WEATHER_DATA WHERE RECORD_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(maxDate.getTime()));

			rs = psmt.executeQuery();
			while (rs.next()) {
				structNEAWeatherData data = new structNEAWeatherData();
				data.record_datetime = rs.getTimestamp("RECORD_DATETIME").getTime();
				data.id = getDBString(rs, "ID");
				data.name = getDBString(rs, "NAME");
				data.status = getDBString(rs, "STATUS");
				data.latitude = getDBFloat(rs, "LATITUDE");
				data.longitude = getDBFloat(rs, "LONGITUDE");
				data.dbt_1m_f = getDBFloat(rs, "DBT_1M_F");
				data.dbt_1m_f_unit = getDBString(rs, "DBT_1M_F_UNIT");
				data.tb1_rainfall_5min_total_f = getDBFloat(rs, "TB1_RAINFALL_5MIN_TOTAL_F");
				data.tb1_rainfall_5min_total_f_unit = getDBString(rs, "TB1_RAINFALL_5MIN_TOTAL_F_UNIT");
				data.tb1_rainfall_30min_total_f = getDBFloat(rs, "TB1_RAINFALL_30MIN_TOTAL_F");
				data.tb1_rainfall_30min_total_f_unit = getDBString(rs, "TB1_RAINFALL_30MIN_TOTAL_F_UNIT");
				data.tb1_rainfall_1hr_total_f = getDBFloat(rs, "TB1_RAINFALL_1HR_TOTAL_F");
				data.tb1_rainfall_1hr_total_f_unit = getDBString(rs, "TB1_RAINFALL_1HR_TOTAL_F_UNIT");

				results.add(data);
			}

			weatherDataRecords.value = results.toArray(new structNEAWeatherData[0]);
			System.out.println("NEA_MQ: Loaded " + results.size() + " records from NEA_WEATHER_DATA");
			
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			weatherDataRecords.value = new structNEAWeatherData[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	private static boolean deleteNEAAmbientPsi(Date maxDate) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn.prepareStatement("DELETE FROM NEA_AMBIENT_PSI WHERE RECORD_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(maxDate.getTime()));

			int recordCount = psmt.executeUpdate();
			conn.commit();

			System.out.println("NEA_MQ: Deleted " + recordCount + " records from NEA_AMBIENT_PSI");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	private static boolean deleteNEAWeatherData(Date maxDate) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn.prepareStatement("DELETE FROM NEA_WEATHER_DATA WHERE RECORD_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(maxDate.getTime()));

			int recordCount = psmt.executeUpdate();
			conn.commit();

			System.out.println("NEA_MQ: Deleted " + recordCount + " records from NEA_WEATHER_DATA");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	private static synchronized Timestamp getRecordDatetime(String timestamp) throws Exception {
		return new Timestamp(formatter.parse(timestamp).getTime());
	}

	private static String getNEAMqReadingUnit(List<READING> reading, NEA_TYPES type) {
		for (READING r : reading) {
			if (type.getType().equalsIgnoreCase(r.getType())) {
				return r.getUnit();
			}
		}
		return null;
	}

	private static float getNEAMqReadingValue(List<READING> reading, NEA_TYPES type) {
		for (READING r : reading) {
			if (type.getType().equalsIgnoreCase(r.getType())) {
				return r.getValue();
			}
		}
		return -1;
	}

	private static float getDBFloat(ResultSet rs, String columnName) throws Exception {
		float val = rs.getFloat(columnName);
		if (rs.wasNull()) {
			return -1;
		} else {
			return val;
		}
	}

	private static String getDBString(ResultSet rs, String columnName) throws Exception {
		String val = rs.getString(columnName);
		if (val == null) {
			return "";
		} else {
			return val;
		}
	}

	private static long getDBDateInLong(ResultSet rs, String columnName) throws Exception {
		Date val = rs.getDate(columnName);
		if (val == null) {
			return 0;
		} else {
			return val.getTime();
		}
	}

	private static long getDBTimestampInLong(ResultSet rs, String columnName) throws Exception {
		Timestamp val = rs.getTimestamp(columnName);
		if (val == null) {
			return 0;
		} else {
			return val.getTime();
		}
	}

	public enum NEA_TYPES {
		// WEATHER_DATA
		DBT_1M_F("DBT 1M F"),
		DBT_1M_F_UNIT("DBT 1M F"),
		TB1_RAINFALL_5MIN_TOTAL_F("TB1 Rainfall 5 Minute Total F"),
		TB1_RAINFALL_5MIN_TOTAL_F_UNIT("TB1 Rainfall 5 Minute Total F"),
		TB1_RAINFALL_30MIN_TOTAL_F("TB1 Rainfall 30 Minute Total F"),
		TB1_RAINFALL_30MIN_TOTAL_F_UNIT("TB1 Rainfall 30 Minute Total F"),
		TB1_RAINFALL_1HR_TOTAL_F("TB1 Rainfall 1 Hour Total F"),
		TB1_RAINFALL_1HR_TOTAL_F_UNIT("TB1 Rainfall 1 Hour Total F"),

		// AMBIENT_PSI
		NPSI("NPSI"),
		NPSI_CO("NPSI_CO"),
		NPSI_SO2("NPSI_SO2"),
		NPSI_NO2("NPSI_NO2"),
		NPSI_O3("NPSI_O3"),
		NPSI_PM10("NPSI_PM10"),
		NPSI_PM25("NPSI_PM25"),
		NPSI_PM25_3HR("NPSI_PM25_3HR"),
		NO2_1HR_MAX("NO2_1HR_MAX"),
		NO2_1HR_MAX_UNIT("NO2_1HR_MAX"),
		O3_8HR_MAX("O3_8HR_MAX"),
		O3_8HR_MAX_UNIT("O3_8HR_MAX"),
		SO2_24HR("SO2_24HR"),
		SO2_24HR_UNIT("SO2_24HR"),
		PM25_24HR("PM25_24HR"),
		PM25_24HR_UNIT("PM25_24HR"),
		PM10_24HR("PM10_24HR"),
		PM10_24HR_UNIT("PM10_24HR"),
		CO_8HR_MAX("CO_8HR_MAX"),
		CO_8HR_MAX_UNIT("CO_8HR_MAX");

		private String type;

		private NEA_TYPES(String type) {
			this.type = type;
		}

		public String getType() {
			return type;
		}
	}

	public static boolean deleteNEA4DaysOutlookFromDB(Date date) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn.prepareStatement("DELETE FROM NEA_4DAYS_OUTLOOK WHERE FORECAST_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(date.getTime()));

			int recordCount = psmt.executeUpdate();
			conn.commit();

			System.out.println("NEA_MQ: Deleted " + recordCount + " records from NEA_4DAYS_OUTLOOK");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean deleteNEA24HrForeCastFromDB(Date date) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn.prepareStatement("DELETE FROM NEA_24HR_FORECAST WHERE FORECAST_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(date.getTime()));

			int recordCount = psmt.executeUpdate();
			conn.commit();

			System.out.println("NEA_MQ: Deleted " + recordCount + " records from NEA_24HR_FORECAST");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean deleteNEA2HrNowCastFromDB(Date date) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn.prepareStatement("DELETE FROM NEA_2HR_NOW_CAST WHERE FORECAST_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(date.getTime()));

			int recordCount = psmt.executeUpdate();
			conn.commit();

			System.out.println("NEA_MQ: Deleted " + recordCount + " records from NEA_2HR_NOW_CAST");
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadNEA4DaysOutlook(Date date,
			NEA4DaysOutlookListHolder records) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structNEA4DaysOutlook> results = new ArrayList<structNEA4DaysOutlook>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT * FROM NEA_4DAYS_OUTLOOK WHERE FORECAST_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(date.getTime()));

			rs = psmt.executeQuery();
			while (rs.next()) {
				structNEA4DaysOutlook data = new structNEA4DaysOutlook();
				data.FORECAST_DATETIME = rs.getTimestamp("FORECAST_DATETIME").getTime();
				data.DAY1 = getDBString(rs, "DAY1");
				data.DAY1_FORECAST_TEXT = getDBString(rs, "DAY1_FORECAST_TEXT");
				data.DAY1_FORECAST = getDBString(rs, "DAY1_FORECAST");
				data.DAY1_TEMPERATURE_HIGH = getDBFloat(rs, "DAY1_TEMPERATURE_HIGH");
				data.DAY1_TEMPERATURE_LOW = getDBFloat(rs, "DAY1_TEMPERATURE_LOW");
				data.DAY1_TEMPERATURE_UNIT = getDBString(rs, "DAY1_TEMPERATURE_UNIT");
				data.DAY1_RELATIVE_HUMIDITY_HIGH = getDBFloat(rs, "DAY1_RELATIVE_HUMIDITY_HIGH");
				data.DAY1_RELATIVE_HUMIDITY_LOW = getDBFloat(rs, "DAY1_RELATIVE_HUMIDITY_LOW");
				data.DAY1_RELATIVE_HUMIDITY_UNIT = getDBString(rs, "DAY1_RELATIVE_HUMIDITY_UNIT");
				data.DAY1_WIND_DIRECTION = getDBString(rs, "DAY1_WIND_DIRECTION");
				data.DAY1_WIND_SPEED = getDBString(rs, "DAY1_WIND_SPEED");
				data.DAY2 = getDBString(rs, "DAY2");
				data.DAY2_FORECAST_TEXT = getDBString(rs, "DAY2_FORECAST_TEXT");
				data.DAY2_FORECAST = getDBString(rs, "DAY2_FORECAST");
				data.DAY2_TEMPERATURE_HIGH = getDBFloat(rs, "DAY2_TEMPERATURE_HIGH");
				data.DAY2_TEMPERATURE_LOW = getDBFloat(rs, "DAY2_TEMPERATURE_LOW");
				data.DAY2_TEMPERATURE_UNIT = getDBString(rs, "DAY2_TEMPERATURE_UNIT");
				data.DAY2_RELATIVE_HUMIDITY_HIGH = getDBFloat(rs, "DAY2_RELATIVE_HUMIDITY_HIGH");
				data.DAY2_RELATIVE_HUMIDITY_LOW = getDBFloat(rs, "DAY2_RELATIVE_HUMIDITY_LOW");
				data.DAY2_RELATIVE_HUMIDITY_UNIT = getDBString(rs, "DAY2_RELATIVE_HUMIDITY_UNIT");
				data.DAY2_WIND_DIRECTION = getDBString(rs, "DAY2_WIND_DIRECTION");
				data.DAY2_WIND_SPEED = getDBString(rs, "DAY2_WIND_SPEED");
				data.DAY3 = getDBString(rs, "DAY3");
				data.DAY3_FORECAST_TEXT = getDBString(rs, "DAY3_FORECAST_TEXT");
				data.DAY3_FORECAST = getDBString(rs, "DAY3_FORECAST");
				data.DAY3_TEMPERATURE_HIGH = getDBFloat(rs, "DAY3_TEMPERATURE_HIGH");
				data.DAY3_TEMPERATURE_LOW = getDBFloat(rs, "DAY3_TEMPERATURE_LOW");
				data.DAY3_TEMPERATURE_UNIT = getDBString(rs, "DAY3_TEMPERATURE_UNIT");
				data.DAY3_RELATIVE_HUMIDITY_HIGH = getDBFloat(rs, "DAY3_RELATIVE_HUMIDITY_HIGH");
				data.DAY3_RELATIVE_HUMIDITY_LOW = getDBFloat(rs, "DAY3_RELATIVE_HUMIDITY_LOW");
				data.DAY3_RELATIVE_HUMIDITY_UNIT = getDBString(rs, "DAY3_RELATIVE_HUMIDITY_UNIT");
				data.DAY3_WIND_DIRECTION = getDBString(rs, "DAY3_WIND_DIRECTION");
				data.DAY3_WIND_SPEED = getDBString(rs, "DAY3_WIND_SPEED");
				data.DAY4 = getDBString(rs, "DAY4");
				data.DAY4_FORECAST_TEXT = getDBString(rs, "DAY4_FORECAST_TEXT");
				data.DAY4_FORECAST = getDBString(rs, "DAY4_FORECAST");
				data.DAY4_TEMPERATURE_HIGH = getDBFloat(rs, "DAY4_TEMPERATURE_HIGH");
				data.DAY4_TEMPERATURE_LOW = getDBFloat(rs, "DAY4_TEMPERATURE_LOW");
				data.DAY4_TEMPERATURE_UNIT = getDBString(rs, "DAY4_TEMPERATURE_UNIT");
				data.DAY4_RELATIVE_HUMIDITY_HIGH = getDBFloat(rs, "DAY4_RELATIVE_HUMIDITY_HIGH");
				data.DAY4_RELATIVE_HUMIDITY_LOW = getDBFloat(rs, "DAY4_RELATIVE_HUMIDITY_LOW");
				data.DAY4_RELATIVE_HUMIDITY_UNIT = getDBString(rs, "DAY4_RELATIVE_HUMIDITY_UNIT");
				data.DAY4_WIND_DIRECTION = getDBString(rs, "DAY4_WIND_DIRECTION");
				data.DAY4_WIND_SPEED = getDBString(rs, "DAY4_WIND_SPEED");
				results.add(data);
			}

			records.value = results.toArray(new structNEA4DaysOutlook[0]);
			System.out.println("NEA_MQ: Loaded " + results.size() + " records from NEA_4DAYS_OUTLOOK");
			
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			records.value = new structNEA4DaysOutlook[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadNEA24HrForeCast(Date date,
			NEA24HrForeCastListHolder records) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structNEA24HrForeCast> results = new ArrayList<structNEA24HrForeCast>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT * FROM NEA_24HR_FORECAST WHERE FORECAST_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(date.getTime()));

			rs = psmt.executeQuery();
			while (rs.next()) {
				structNEA24HrForeCast data = new structNEA24HrForeCast();
				
				data.FORECAST_DATETIME = rs.getTimestamp("FORECAST_DATETIME").getTime();
				data.TEMPERATURE_HIGH  = getDBFloat(rs, "TEMPERATURE_HIGH");
				data.TEMPERATURE_LOW  = getDBFloat(rs, "TEMPERATURE_LOW");
				data.TEMPERATURE_UNIT  = getDBString(rs, "TEMPERATURE_UNIT");
				data.RELATIVE_HUMIDITY_HIGH  = getDBFloat(rs, "RELATIVE_HUMIDITY_HIGH");
				data.RELATIVE_HUMIDITY_LOW  = getDBFloat(rs, "RELATIVE_HUMIDITY_LOW");
				data.RELATIVE_HUMIDITY_UNIT  = getDBString(rs, "RELATIVE_HUMIDITY_UNIT");
				data.WIND_DIRECTION = getDBString(rs, "WIND_DIRECTION");
				data.WIND_SPEED = getDBString(rs, "WIND_SPEED");
				data.FORECAST_WHOLE_SINGPAORE = getDBString(rs, "FORECAST_WHOLE_SINGPAORE");
				data.FORECAST_TEXT = getDBString(rs, "FORECAST_TEXT");
				data.FORECAST_PAST = getDBString(rs, "FORECAST_PAST");
				data.NIGHT_PERIOD = getDBString(rs, "NIGHT_PERIOD");
				data.NIGHT_WF_EAST = getDBString(rs, "NIGHT_WF_EAST");
				data.NIGHT_WF_WEST = getDBString(rs, "NIGHT_WF_WEST");
				data.NIGHT_WF_NORTH = getDBString(rs, "NIGHT_WF_NORTH");
				data.NIGHT_WF_SOUTH = getDBString(rs, "NIGHT_WF_SOUTH");
				data.NIGHT_WF_CENTRAL = getDBString(rs, "NIGHT_WF_CENTRAL");
				data.MORNING_PERIOD = getDBString(rs, "MORNING_PERIOD");
				data.MORNING_WF_EAST = getDBString(rs, "MORNING_WF_EAST");
				data.MORNING_WF_WEST = getDBString(rs, "MORNING_WF_WEST");
				data.MORNING_WF_NORTH = getDBString(rs, "MORNING_WF_NORTH");
				data.MORNING_WF_SOUTH = getDBString(rs, "MORNING_WF_SOUTH");
				data.MORNING_WF_CENTRAL = getDBString(rs, "MORNING_WF_CENTRAL");
				data.AFTERNOON_WF_PERIOD = getDBString(rs, "AFTERNOON_WF_PERIOD");
				data.AFTERNOON_WF_EAST = getDBString(rs, "AFTERNOON_WF_EAST");
				data.AFTERNOON_WF_WEST = getDBString(rs, "AFTERNOON_WF_WEST");
				data.AFTERNOON_WF_NORTH = getDBString(rs, "AFTERNOON_WF_NORTH");
				data.AFTERNOON_WF_SOUTH = getDBString(rs, "AFTERNOON_WF_SOUTH");
				data.AFTERNOON_WF_CENTRAL = getDBString(rs, "AFTERNOON_WF_CENTRAL");
				data.NEXT_NIGHT_WF_PERIOD = getDBString(rs, "NEXT_NIGHT_WF_PERIOD");
				data.NEXT_NIGHT_WF_EAST = getDBString(rs, "NEXT_NIGHT_WF_EAST");
				data.NEXT_NIGHT_WF_WEST = getDBString(rs, "NEXT_NIGHT_WF_WEST");
				data.NEXT_NIGHT_WF_NORTH = getDBString(rs, "NEXT_NIGHT_WF_NORTH");
				data.NEXT_NIGHT_WF_SOUTH = getDBString(rs, "NEXT_NIGHT_WF_SOUTH");
				data.NEXT_NIGHT_WF_CENTRAL = getDBString(rs, "NEXT_NIGHT_WF_CENTRAL");
				results.add(data);
			}

			records.value = results.toArray(new structNEA24HrForeCast[0]);
			System.out.println("NEA_MQ: Loaded " + results.size() + " records from NEA_24HR_FORECAST");
			
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			records.value = new structNEA24HrForeCast[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadNEA2HrNowCast(Date date,
			NEA2HrNowCastListHolder records) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structNEA2HrNowCast> results = new ArrayList<structNEA2HrNowCast>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT * FROM NEA_2HR_NOW_CAST WHERE FORECAST_DATETIME <= ?");
			psmt.setTimestamp(1, new Timestamp(date.getTime()));

			rs = psmt.executeQuery();
			while (rs.next()) {
				structNEA2HrNowCast data = new structNEA2HrNowCast();
				
				data.FORECAST_DATETIME = rs.getTimestamp("FORECAST_DATETIME").getTime();
				data.VALID_TIME  = getDBString(rs, "VALID_TIME");
				data.LOCATION_NAME  = getDBString(rs, "LOCATION_NAME");
				data.LOCATION_LAT  = getDBFloat(rs, "LOCATION_LAT");
				data.LOCATION_LON  = getDBFloat(rs, "LOCATION_LON");
				data.FORECAST  = getDBString(rs, "FORECAST");
				results.add(data);
			}

			records.value = results.toArray(new structNEA2HrNowCast[0]);
			System.out.println("NEA_MQ: Loaded " + results.size() + " records from NEA_2HR_NOW_CAST");
			
			return true;
		} catch (Exception ex) {
			System.out.println("NEA_MQ: " + ex.toString());
			records.value = new structNEA2HrNowCast[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}

	public static boolean loadPubCCTVInformation(PubCCTVInfoListHolder records) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structPubCCTVInfo> results = new ArrayList<structPubCCTVInfo>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT "
					+ "ID, "
					+ "RD_NAME, "
					+ "PUB_X, "
					+ "PUB_Y, "
					+ "ITPT_X, "
					+ "ITPT_Y, "
					+ "DIST, "
					+ "LAT, "
					+ "LON, "
					+ "URL_SOURCE, "
					+ "URL_BIG, "
					+ "URL_SMALL, "
					+ "PUB_DATE, "
					+ "RETRIEVAL_DATE "
					+ "FROM PUB_CCTV_INFO");

			rs = psmt.executeQuery();
			while (rs.next()) {
				structPubCCTVInfo data = new structPubCCTVInfo();
				
				data.ID= getDBString(rs, "ID");
				data.RD_NAME= getDBString(rs, "RD_NAME");
				data.PUB_X= getDBFloat(rs, "PUB_X");
				data.PUB_Y= getDBFloat(rs, "PUB_Y");
				data.ITPT_X= getDBFloat(rs, "ITPT_X");
				data.ITPT_Y= getDBFloat(rs, "ITPT_Y");
				data.DIST= getDBFloat(rs, "DIST");
				data.LAT= getDBFloat(rs, "LAT");
				data.LON= getDBFloat(rs, "LON");
				data.URL_SOURCE= getDBString(rs, "URL_SOURCE");
				data.URL_BIG= getDBString(rs, "URL_BIG");
				data.URL_SMALL= getDBString(rs, "URL_SMALL");
				data.PUB_DATE= getDBTimestampInLong(rs, "PUB_DATE");
				data.RETRIEVAL_DATE= getDBTimestampInLong(rs, "RETRIEVAL_DATE");
				results.add(data);
			}

			records.value = results.toArray(new structPubCCTVInfo[0]);
			System.out.println("PUB CCTV INFO: Loaded " + results.size() + " records from PUB_CCTV_INFO");
			
			return true;
		} catch (Exception ex) {
			System.out.println("PUB CCTV INFO: " + ex.toString());
			records.value = new structPubCCTVInfo[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}
	
	public static boolean loadUMHInSMSFromDB(Date maxDate, UMHSMSInDataListHolder smsDataRecords) {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			ArrayList<structUMHSMSInData> results = new ArrayList<structUMHSMSInData>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT * FROM SMS_UMH_ReceivingBuffer WHERE Received_Time <= ?");
			psmt.setTimestamp(1, new Timestamp(maxDate.getTime()));

			rs = psmt.executeQuery();
			while (rs.next()) {
				structUMHSMSInData data = new structUMHSMSInData();
				data.received_time = rs.getTimestamp("Received_Time").getTime();
				data.message = getDBString(rs, "SMS_Content");

				results.add(data);
			}

			smsDataRecords.value = results.toArray(new structUMHSMSInData[0]);
			System.out.println("UMH SMS Loaded " + results.size() + " records from SMS_UMH_ReceivingBuffer");
			
			return true;
		} catch (Exception ex) {
			System.out.println("UMH SMS: " + ex.toString());
			smsDataRecords.value = new structUMHSMSInData[0];
			return false;
		} finally {
			DissemDbConnection.closeResultset(rs);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}
	
	public static boolean deleteUMHInSMSData(Date maxDate) {
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = DissemDbConnection.getConnection();
			conn.setAutoCommit(false);
			psmt = conn.prepareStatement("DELETE FROM SMS_UMH_ReceivingBuffer WHERE Received_Time <= ?");
			psmt.setTimestamp(1, new Timestamp(maxDate.getTime()));

			int recordCount = psmt.executeUpdate();
			conn.commit();

			System.out.println("UMH SMS Deleted " + recordCount + " records from SMS_UMH_ReceivingBuffer");
			return true;
		} catch (Exception ex) {
			System.out.println("UMH SMS: " + ex.toString());
			DissemDbConnection.rollback(conn);
			return false;
		} finally {
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}
	
	public static ArrayList<String> loadIncidentUnclose() throws Exception {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet record = null;

		try {
			ArrayList<String> result = new ArrayList<String>();
			conn = DissemDbConnection.getConnection();
			psmt = conn.prepareStatement("SELECT "
					+ "* "
					+ "FROM INCIDENT_HIS WHERE VERI_STATE <>4 AND END_DATE IS NULL");

			record = psmt.executeQuery();
			while (record.next()) {
				
				result.add(Integer.toString(record.getInt("IR_ID")));
//				data.zone_id = (byte) record.getInt("ZONE_ID"); 
//				data.type = (byte) record.getInt("TYPE");
//				data.sdt_date = record.getTimestamp("START_DATE").getTime();
//				data.edt_date = record.getTimestamp("END_DATE").getTime();
//				data.road_name = record.getString("ROADNAME"); 
//				data.dir = (byte) record.getInt("DIR");
//				data.up_point = record.getFloat("UP_POINT");
//				data.dn_point = record.getFloat("DN_POINT");
//				data.up_link_id = record.getInt("UP_LINK_ID");
//				data.dn_link_id = record.getInt("DN_LINK_ID");
//				data.start_x_coor = record.getDouble("START_X_COOR");
//				data.start_y_coor = record.getDouble("START_Y_COOR");
//				data.end_x_coor = record.getDouble("END_X_COOR");
//				data.end_y_coor = record.getDouble("END_Y_COOR");
//				data.up_node_id = record.getInt("UP_NODE_ID");
//				data.dn_node_id = record.getInt("DN_NODE_ID");
//				data.up_node_desc = record.getString("UP_NODE_DESC");
//				data.dn_node_desc = record.getString("DN_NODE_DESC");
//				data.dist_to_upnode = record.getInt("DIST_TO_UPNODE");
//				data.loc_type = (byte) record.getInt("LOC_TYPE");
//				data.loc_code = (byte) record.getInt("LOC_CODE");
//				data.loc_detail = record.getString("LOC_DETAIL");
//				data.lane_blockage = record.getString("LANE_BLOCKAGE");
//				data.source = (byte) record.getInt("SOURCE");
//				data.congt_status = record.getBoolean("CONGT_STATUS");
//				data.congt_sdt_date = record.getTimestamp("CONGT_START_DATE").getTime();
//				data.congt_edt_date = record.getTimestamp("CONGT_END_DATE").getTime();
//				data.q_end_point = record.getFloat("Q_END_POINT");
//				data.q_end_x_coor = record.getDouble("Q_END_X_COOR");
//				data.q_end_y_coor = record.getDouble("Q_END_Y_COOR");
//				data.time_of_removal = record.getTimestamp("TIME_OF_REMOVAL").getTime();
//				data.type_detail = (byte) record.getInt("TYPE_DETAIL");
//				data.fatal_no = record.getInt("FATAL_NO");
//				data.serious_no = record.getInt("SERIOUS_NO");
//				data.slight_no = record.getInt("SLIGHT_NO"); 
//				data.comments = record.getString("COMMENTS");
//				data.veri_state = (byte) record.getInt("VERI_STATE");
//				data.dispatch_vrs = record.getTimestamp("DISPATCH_VRS").getTime();
//				data.dispatch_ltm = record.getTimestamp("DISPATCH_LTM").getTime();
//				data.nb_of_veh = record.getInt("NB_OF_VEH");
//				data.cause = record.getInt("CAUSE");
//				data.important = record.getInt("IMPORTANT");
//				data.other_source = record.getString("OTHER_SOURCE");
//				data.cam_id = record.getString("CAM_ID");
//				data.dist_to_link_upnode = record.getFloat("DIST_TO_LINK_UPNODE");				
//				data.max_q_length = record.getDouble("MAX_Q_LENGTH");
//				data.tunnel_x =record.getDouble("TUNNEL_X");
//				data.tunnel_y = record.getDouble("TUNNEL_Y");
//				data.fax_comments = record.getString("FAX_COMMENTS");
				
			}

//			records.value = results.toArray(new structDisseIncident[0]);
			System.out.println("Incident: Loaded " + result.size() + " records from INCIDENT_HIS");
			
			return result;
		} catch (Exception ex) {
			System.out.println("Incident: " + ex.toString());
			throw  ex;
		} finally {
			DissemDbConnection.closeResultset(record);
			DissemDbConnection.closeStatement(psmt);
			DissemDbConnection.closeConnection(conn);
		}
	}
	
}
