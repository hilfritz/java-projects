package itransport.tim.nea;

import itransport.NEAWeatherDataListHolder;
import itransport.structNEAWeatherData;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;

import org.apache.log4j.Logger;

public class TiHubNEAWeatherDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubNEAWeatherDataThread.class);
	private static final HashMap<String, Integer> neaLinkIdMappings = new HashMap<String, Integer>();

	@Override
	public void run() {
		initNeaLinkIdMappings();
		sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);

		while (true) {
			log.info("Thread for retrieving NEA Weather Data wakeup");

			long maxDate = new Date().getTime();

			NEAWeatherDataListHolder records = new NEAWeatherDataListHolder();
			records.value = new structNEAWeatherData[0];
			boolean result = getDataFromDissem(records, maxDate) && saveDataToDB(records);

			if (result == true) {
				deleteDataFromDissem(maxDate);
				sleep(TiHubConstant.getNEAMQWeatherDataInterval() * 60 * 1000);
			} else {
				sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
			}
		}
	}

	private void initNeaLinkIdMappings() {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			psmt = conn.prepareStatement("SELECT ID, LINK_ID FROM DBO.NEA_LINK_MAPPING");
			rs = psmt.executeQuery();

			while (rs.next()) {
				neaLinkIdMappings.put(rs.getString("ID"), rs.getInt("LINK_ID"));
			}

		} catch (Exception ex) {
			log.error("Error in TiHubNEAWeatherDataThread.initNeaLinkIdMappings", ex);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	private boolean getDataFromDissem(NEAWeatherDataListHolder records, long maxDate) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetNEAWeatherData: maxDate=" + maxDate);
				corbaResult = TiHubCommonCorba.getDISSServer().DD_GetNEAWeatherData(records, maxDate);
				log.info("end DD_GetNEAWeatherData: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEAWeatherDataThread.getDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetNEAWeatherData, CORBA Down");
			corbaResult = false;
		}

		return corbaResult;
	}

	private boolean saveDataToDB(NEAWeatherDataListHolder records) {
		boolean result;
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			psmt = conn
					.prepareStatement("merge into DBO.HIST_NEA_WEATHER_DATA "
							+ "using (select 1 from dual) "
							+ "on (RECORD_DATETIME = ? and ID = ?) "
							+ "when matched then update set NAME=?,STATUS=?,LATITUDE=?,LONGITUDE=?,LINK_ID=?,DBT_1M_F=?,DBT_1M_F_UNIT=?,TB1_RAIN_5MIN_TOTAL_F=?,TB1_RAIN_5MIN_TOTAL_F_UNIT=?,TB1_RAIN_30MIN_TOTAL_F=?,TB1_RAIN_30MIN_TOTAL_F_UNIT=?,TB1_RAIN_1HR_TOTAL_F=?,TB1_RAIN_1HR_TOTAL_F_UNIT=? "
							+ "when not matched then insert (RECORD_DATETIME,ID,NAME,STATUS,LATITUDE,LONGITUDE,LINK_ID,DBT_1M_F,DBT_1M_F_UNIT,TB1_RAIN_5MIN_TOTAL_F,TB1_RAIN_5MIN_TOTAL_F_UNIT,TB1_RAIN_30MIN_TOTAL_F,TB1_RAIN_30MIN_TOTAL_F_UNIT,TB1_RAIN_1HR_TOTAL_F,TB1_RAIN_1HR_TOTAL_F_UNIT) "
							+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

			if (records.value != null && records.value.length > 0) {

				for (structNEAWeatherData record : records.value) {
					int i = 1;
					int linkID = neaLinkIdMappings.get(record.id) != null ? neaLinkIdMappings.get(record.id) : -1;

					// on
					psmt.setTimestamp(i++, new Timestamp(record.record_datetime));
					psmt.setString(i++, record.id);

					// set
					psmt.setString(i++, record.name);
					psmt.setString(i++, record.status);
					psmt.setFloat(i++, record.latitude);
					psmt.setFloat(i++, record.longitude);
					psmt.setInt(i++, linkID);
					psmt.setFloat(i++, record.dbt_1m_f);
					psmt.setString(i++, record.dbt_1m_f_unit);
					psmt.setFloat(i++, record.tb1_rainfall_5min_total_f);
					psmt.setString(i++, record.tb1_rainfall_5min_total_f_unit);
					psmt.setFloat(i++, record.tb1_rainfall_30min_total_f);
					psmt.setString(i++, record.tb1_rainfall_30min_total_f_unit);
					psmt.setFloat(i++, record.tb1_rainfall_1hr_total_f);
					psmt.setString(i++, record.tb1_rainfall_1hr_total_f_unit);

					// values
					psmt.setTimestamp(i++, new Timestamp(record.record_datetime));
					psmt.setString(i++, record.id);
					psmt.setString(i++, record.name);
					psmt.setString(i++, record.status);
					psmt.setFloat(i++, record.latitude);
					psmt.setFloat(i++, record.longitude);
					psmt.setInt(i++, linkID);
					psmt.setFloat(i++, record.dbt_1m_f);
					psmt.setString(i++, record.dbt_1m_f_unit);
					psmt.setFloat(i++, record.tb1_rainfall_5min_total_f);
					psmt.setString(i++, record.tb1_rainfall_5min_total_f_unit);
					psmt.setFloat(i++, record.tb1_rainfall_30min_total_f);
					psmt.setString(i++, record.tb1_rainfall_30min_total_f_unit);
					psmt.setFloat(i++, record.tb1_rainfall_1hr_total_f);
					psmt.setString(i++, record.tb1_rainfall_1hr_total_f_unit);

					psmt.addBatch();
				}

				psmt.executeBatch();
				conn.commit();
				log.info("Inserted/Updated " + records.value.length + " records into HIST_NEA_WEATHER_DATA");
			} else {
				log.info("No records to insert/update into HIST_NEA_WEATHER_DATA");
			}

			result = true;
		} catch (Exception ex) {
			log.error("Error in TiHubNEAWeatherDataThread.saveDataToDB", ex);
			result = false;

			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} finally {
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeHIS(conn);
		}

		return result;
	}

	private void deleteDataFromDissem(long maxDate) {
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_DeleteNEAWeatherData: maxDate=" + maxDate);
				boolean corbaResult = TiHubCommonCorba.getDISSServer().DD_DeleteNEAWeatherData(maxDate);
				log.info("end DD_DeleteNEAWeatherData: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEAWeatherDataThread.deleteDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
	}

	private void sleep(long milliseconds) {
		try {
			Thread.sleep(milliseconds);
		} catch (Exception ex) {
			log.error(ex);
		}
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

}
