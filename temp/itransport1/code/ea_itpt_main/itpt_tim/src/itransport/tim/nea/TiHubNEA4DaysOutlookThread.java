package itransport.tim.nea;

import itransport.NEA4DaysOutlookListHolder;
import itransport.structNEA4DaysOutlook;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

import org.apache.log4j.Logger;

public class TiHubNEA4DaysOutlookThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubNEA4DaysOutlookThread.class);

	@Override
	public void run() {
		sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
		while(true) {
			try{
				log.info("Thread for retrieving NEA 4-Days Outlook wakeup");

				long maxDate = new Date().getTime();

				NEA4DaysOutlookListHolder records = new NEA4DaysOutlookListHolder();
				records.value = new structNEA4DaysOutlook[0];
				boolean result = getDataFromDissem(records, maxDate) && saveDataToDB(records);
				
				if(result){
					deleteDataFromDissem(maxDate);
					sleep(TiHubConstant.getNEA4DaysOutlookRetrievalInterval() * 60 * 1000);
				} else {
					sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
				}
			} catch (Exception e){
				log.error("Error during retrieval of NEA 4-Days Outlook data", e);
			}
		}
	}

	private boolean getDataFromDissem(NEA4DaysOutlookListHolder records,
			long maxDate) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetNEA4DaysOutlook: maxDate=" + maxDate);
				corbaResult = TiHubCommonCorba.getDISSServer().DD_GetNEA4DaysOutlook(records, maxDate);
				log.info("end DD_GetNEA4DaysOutlook: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEA4DaysOutlookThread.getDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetNEA4DaysOutlook, CORBA Down");
			corbaResult = false;
		}

		return corbaResult;
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	private boolean saveDataToDB(NEA4DaysOutlookListHolder records) {
		boolean result;
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			psmt = conn
					.prepareStatement("merge into DBO.HIST_NEA_4DAYS_OUTLOOK "
							+ "using (select 1 from dual) "
							+ "on (FORECAST_DATETIME = ?) "
							+ "when matched then " 
							+ "update set DAY1 = ? , DAY1_FORECAST_TEXT = ? , DAY1_FORECAST = ? , DAY1_TEMPERATURE_HIGH = ? , DAY1_TEMPERATURE_LOW = ? , DAY1_TEMPERATURE_UNIT = ? , DAY1_RELATIVE_HUMIDITY_HIGH = ? , DAY1_RELATIVE_HUMIDITY_LOW = ? , DAY1_RELATIVE_HUMIDITY_UNIT = ? , DAY1_WIND_DIRECTION = ? , DAY1_WIND_SPEED = ? , DAY2 = ? , DAY2_FORECAST_TEXT = ? , DAY2_FORECAST = ? , DAY2_TEMPERATURE_HIGH = ? , DAY2_TEMPERATURE_LOW = ? , DAY2_TEMPERATURE_UNIT = ? , DAY2_RELATIVE_HUMIDITY_HIGH = ? , DAY2_RELATIVE_HUMIDITY_LOW = ? , DAY2_RELATIVE_HUMIDITY_UNIT = ? , DAY2_WIND_DIRECTION = ? , DAY2_WIND_SPEED = ? , DAY3 = ? , DAY3_FORECAST_TEXT = ? , DAY3_FORECAST = ? , DAY3_TEMPERATURE_HIGH = ? , DAY3_TEMPERATURE_LOW = ? , DAY3_TEMPERATURE_UNIT = ? , DAY3_RELATIVE_HUMIDITY_HIGH = ? , DAY3_RELATIVE_HUMIDITY_LOW = ? , DAY3_RELATIVE_HUMIDITY_UNIT = ? , DAY3_WIND_DIRECTION = ? , DAY3_WIND_SPEED = ? , DAY4 = ? , DAY4_FORECAST_TEXT = ? , DAY4_FORECAST = ? , DAY4_TEMPERATURE_HIGH = ? , DAY4_TEMPERATURE_LOW = ? , DAY4_TEMPERATURE_UNIT = ? , DAY4_RELATIVE_HUMIDITY_HIGH = ? , DAY4_RELATIVE_HUMIDITY_LOW = ? , DAY4_RELATIVE_HUMIDITY_UNIT = ? , DAY4_WIND_DIRECTION = ? , DAY4_WIND_SPEED = ? "
							+ "when not matched then " 
							+ "insert (FORECAST_DATETIME, DAY1, DAY1_FORECAST_TEXT, DAY1_FORECAST, DAY1_TEMPERATURE_HIGH, DAY1_TEMPERATURE_LOW, DAY1_TEMPERATURE_UNIT, DAY1_RELATIVE_HUMIDITY_HIGH, DAY1_RELATIVE_HUMIDITY_LOW, DAY1_RELATIVE_HUMIDITY_UNIT, DAY1_WIND_DIRECTION, DAY1_WIND_SPEED, DAY2, DAY2_FORECAST_TEXT, DAY2_FORECAST, DAY2_TEMPERATURE_HIGH, DAY2_TEMPERATURE_LOW, DAY2_TEMPERATURE_UNIT, DAY2_RELATIVE_HUMIDITY_HIGH, DAY2_RELATIVE_HUMIDITY_LOW, DAY2_RELATIVE_HUMIDITY_UNIT, DAY2_WIND_DIRECTION, DAY2_WIND_SPEED, DAY3, DAY3_FORECAST_TEXT, DAY3_FORECAST, DAY3_TEMPERATURE_HIGH, DAY3_TEMPERATURE_LOW, DAY3_TEMPERATURE_UNIT, DAY3_RELATIVE_HUMIDITY_HIGH, DAY3_RELATIVE_HUMIDITY_LOW, DAY3_RELATIVE_HUMIDITY_UNIT, DAY3_WIND_DIRECTION, DAY3_WIND_SPEED, DAY4, DAY4_FORECAST_TEXT, DAY4_FORECAST, DAY4_TEMPERATURE_HIGH, DAY4_TEMPERATURE_LOW, DAY4_TEMPERATURE_UNIT, DAY4_RELATIVE_HUMIDITY_HIGH, DAY4_RELATIVE_HUMIDITY_LOW, DAY4_RELATIVE_HUMIDITY_UNIT, DAY4_WIND_DIRECTION, DAY4_WIND_SPEED) "
							+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

			if (records.value != null && records.value.length > 0) {

				for (structNEA4DaysOutlook record : records.value) {
					int i = 1;
					
					// on
					psmt.setTimestamp(i++, new Timestamp(record.FORECAST_DATETIME));
					
					// set
					psmt.setString(i++, record.DAY1);
					psmt.setString(i++, record.DAY1_FORECAST_TEXT);
					psmt.setString(i++, record.DAY1_FORECAST);
					psmt.setFloat(i++, record.DAY1_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY1_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY1_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY1_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY1_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY1_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY1_WIND_DIRECTION);
					psmt.setString(i++, record.DAY1_WIND_SPEED);
					psmt.setString(i++, record.DAY2);
					psmt.setString(i++, record.DAY2_FORECAST_TEXT);
					psmt.setString(i++, record.DAY2_FORECAST);
					psmt.setFloat(i++, record.DAY2_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY2_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY2_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY2_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY2_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY2_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY2_WIND_DIRECTION);
					psmt.setString(i++, record.DAY2_WIND_SPEED);
					psmt.setString(i++, record.DAY3);
					psmt.setString(i++, record.DAY3_FORECAST_TEXT);
					psmt.setString(i++, record.DAY3_FORECAST);
					psmt.setFloat(i++, record.DAY3_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY3_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY3_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY3_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY3_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY3_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY3_WIND_DIRECTION);
					psmt.setString(i++, record.DAY3_WIND_SPEED);
					psmt.setString(i++, record.DAY4);
					psmt.setString(i++, record.DAY4_FORECAST_TEXT);
					psmt.setString(i++, record.DAY4_FORECAST);
					psmt.setFloat(i++, record.DAY4_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY4_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY4_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY4_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY4_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY4_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY4_WIND_DIRECTION);
					psmt.setString(i++, record.DAY4_WIND_SPEED);
					
					// values
					psmt.setTimestamp(i++, new Timestamp(record.FORECAST_DATETIME));
					psmt.setString(i++, record.DAY1);
					psmt.setString(i++, record.DAY1_FORECAST_TEXT);
					psmt.setString(i++, record.DAY1_FORECAST);
					psmt.setFloat(i++, record.DAY1_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY1_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY1_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY1_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY1_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY1_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY1_WIND_DIRECTION);
					psmt.setString(i++, record.DAY1_WIND_SPEED);
					psmt.setString(i++, record.DAY2);
					psmt.setString(i++, record.DAY2_FORECAST_TEXT);
					psmt.setString(i++, record.DAY2_FORECAST);
					psmt.setFloat(i++, record.DAY2_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY2_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY2_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY2_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY2_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY2_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY2_WIND_DIRECTION);
					psmt.setString(i++, record.DAY2_WIND_SPEED);
					psmt.setString(i++, record.DAY3);
					psmt.setString(i++, record.DAY3_FORECAST_TEXT);
					psmt.setString(i++, record.DAY3_FORECAST);
					psmt.setFloat(i++, record.DAY3_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY3_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY3_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY3_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY3_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY3_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY3_WIND_DIRECTION);
					psmt.setString(i++, record.DAY3_WIND_SPEED);
					psmt.setString(i++, record.DAY4);
					psmt.setString(i++, record.DAY4_FORECAST_TEXT);
					psmt.setString(i++, record.DAY4_FORECAST);
					psmt.setFloat(i++, record.DAY4_TEMPERATURE_HIGH);
					psmt.setFloat(i++, record.DAY4_TEMPERATURE_LOW);
					psmt.setString(i++, record.DAY4_TEMPERATURE_UNIT);
					psmt.setFloat(i++, record.DAY4_RELATIVE_HUMIDITY_HIGH);
					psmt.setFloat(i++, record.DAY4_RELATIVE_HUMIDITY_LOW);
					psmt.setString(i++, record.DAY4_RELATIVE_HUMIDITY_UNIT);
					psmt.setString(i++, record.DAY4_WIND_DIRECTION);
					psmt.setString(i++, record.DAY4_WIND_SPEED);

					psmt.addBatch();
				}

				psmt.executeBatch();
				conn.commit();
				log.info("Inserted " + records.value.length + " records into HIST_NEA_4DAYS_OUTLOOK");
			} else {
				log.info("No records to insert into HIST_NEA_4DAYS_OUTLOOK");
			}

			result = true;
		} catch (Exception ex) {
			log.error("Error in TiHubNEA4DaysOutlookThread.saveDataToDB", ex);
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
	
	private void sleep(long milliseconds) {
		try {
			Thread.sleep(milliseconds);
		} catch (Exception ex) {
			log.error(ex);
		}
	}
	
	private void deleteDataFromDissem(long maxDate) {
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_DeleteNEA4DaysOutlook: maxDate=" + maxDate);
				boolean corbaResult = TiHubCommonCorba.getDISSServer().DD_DeleteNEA4DaysOutlook(maxDate);
				log.info("end DD_DeleteNEA4DaysOutlook: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEA4DaysOutlookThread.deleteDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
	}
}
