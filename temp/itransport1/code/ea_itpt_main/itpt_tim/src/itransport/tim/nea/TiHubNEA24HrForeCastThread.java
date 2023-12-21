package itransport.tim.nea;

import itransport.NEA24HrForeCastListHolder;
import itransport.structNEA24HrForeCast;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

import org.apache.log4j.Logger;

public class TiHubNEA24HrForeCastThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubNEA24HrForeCastThread.class);

	@Override
	public void run() {
		sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
		while(true) {
			try{
				log.info("Thread for retrieving NEA 24-Hr ForeCast wakeup");

				long maxDate = new Date().getTime();

				NEA24HrForeCastListHolder records = new NEA24HrForeCastListHolder();
				records.value = new structNEA24HrForeCast[0];
				boolean result = getDataFromDissem(records, maxDate) && saveDataToDB(records);
				
				if(result){
					deleteDataFromDissem(maxDate);
					sleep(TiHubConstant.getNEA24HrForecastRetrievalInterval() * 60 * 1000);
				}else{
					sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
				}
			} catch (Exception e){
				log.error("Error during retrieval of NEA 2-Hr Now Cast data", e);
			}
		}
	}

	private boolean getDataFromDissem(NEA24HrForeCastListHolder records,
			long maxDate) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetNEA24HrForeCast: maxDate=" + maxDate);
				corbaResult = TiHubCommonCorba.getDISSServer().DD_GetNEA24HrForeCast(records, maxDate);
				log.info("end DD_GetNEA24HrForeCast: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEA24HrForeCastThread.getDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetNEA24HrForeCast, CORBA Down");
			corbaResult = false;
		}

		return corbaResult;
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	private boolean saveDataToDB(NEA24HrForeCastListHolder records) {
		boolean result;
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			psmt = conn
					.prepareStatement("merge into DBO.HIST_NEA_24HR_FORECAST "
							+ "using (select 1 from dual) "
							+ "on (FORECAST_DATETIME = ?) "
							+ "when matched then " 
							+ "update set TEMPERATURE_HIGH  = ?, TEMPERATURE_LOW  = ? , TEMPERATURE_UNIT  = ? , RELATIVE_HUMIDITY_HIGH  = ? , RELATIVE_HUMIDITY_LOW  = ? , RELATIVE_HUMIDITY_UNIT  = ? , WIND_DIRECTION = ? , WIND_SPEED = ? , FORECAST_WHOLE_SINGPAORE = ? , FORECAST_TEXT = ? , FORECAST_PAST = ? , NIGHT_PERIOD = ? , NIGHT_WF_EAST = ? , NIGHT_WF_WEST = ? , NIGHT_WF_NORTH = ? , NIGHT_WF_SOUTH = ? , NIGHT_WF_CENTRAL = ? , MORNING_PERIOD = ? , MORNING_WF_EAST = ? , MORNING_WF_WEST = ? , MORNING_WF_NORTH = ? , MORNING_WF_SOUTH = ? , MORNING_WF_CENTRAL = ? , AFTERNOON_WF_PERIOD = ? , AFTERNOON_WF_EAST = ? , AFTERNOON_WF_WEST = ? , AFTERNOON_WF_NORTH = ? , AFTERNOON_WF_SOUTH = ? , AFTERNOON_WF_CENTRAL = ? , NEXT_NIGHT_WF_PERIOD = ? , NEXT_NIGHT_WF_EAST = ? , NEXT_NIGHT_WF_WEST = ? , NEXT_NIGHT_WF_NORTH = ? , NEXT_NIGHT_WF_SOUTH = ? , NEXT_NIGHT_WF_CENTRAL = ? "
							+ "when not matched then " 
							+ "insert (FORECAST_DATETIME, TEMPERATURE_HIGH , TEMPERATURE_LOW , TEMPERATURE_UNIT , RELATIVE_HUMIDITY_HIGH , RELATIVE_HUMIDITY_LOW , RELATIVE_HUMIDITY_UNIT , WIND_DIRECTION, WIND_SPEED, FORECAST_WHOLE_SINGPAORE, FORECAST_TEXT, FORECAST_PAST, NIGHT_PERIOD, NIGHT_WF_EAST, NIGHT_WF_WEST, NIGHT_WF_NORTH, NIGHT_WF_SOUTH, NIGHT_WF_CENTRAL, MORNING_PERIOD, MORNING_WF_EAST, MORNING_WF_WEST, MORNING_WF_NORTH, MORNING_WF_SOUTH, MORNING_WF_CENTRAL, AFTERNOON_WF_PERIOD, AFTERNOON_WF_EAST, AFTERNOON_WF_WEST, AFTERNOON_WF_NORTH, AFTERNOON_WF_SOUTH, AFTERNOON_WF_CENTRAL, NEXT_NIGHT_WF_PERIOD, NEXT_NIGHT_WF_EAST, NEXT_NIGHT_WF_WEST, NEXT_NIGHT_WF_NORTH, NEXT_NIGHT_WF_SOUTH, NEXT_NIGHT_WF_CENTRAL) "
							+ "values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");

			if (records.value != null && records.value.length > 0) {

				for (structNEA24HrForeCast record : records.value) {
					int i = 1;
					
					// on
					psmt.setTimestamp(i++, new Timestamp(record.FORECAST_DATETIME));
					
					// set
					psmt.setFloat(i++, record.TEMPERATURE_HIGH );
					psmt.setFloat(i++, record.TEMPERATURE_LOW );
					psmt.setString(i++, record.TEMPERATURE_UNIT );
					psmt.setFloat(i++, record.RELATIVE_HUMIDITY_HIGH );
					psmt.setFloat(i++, record.RELATIVE_HUMIDITY_LOW );
					psmt.setString(i++, record.RELATIVE_HUMIDITY_UNIT );
					psmt.setString(i++, record.WIND_DIRECTION);
					psmt.setString(i++, record.WIND_SPEED);
					psmt.setString(i++, record.FORECAST_WHOLE_SINGPAORE);
					psmt.setString(i++, record.FORECAST_TEXT);
					psmt.setString(i++, record.FORECAST_PAST);
					psmt.setString(i++, record.NIGHT_PERIOD);
					psmt.setString(i++, record.NIGHT_WF_EAST);
					psmt.setString(i++, record.NIGHT_WF_WEST);
					psmt.setString(i++, record.NIGHT_WF_NORTH);
					psmt.setString(i++, record.NIGHT_WF_SOUTH);
					psmt.setString(i++, record.NIGHT_WF_CENTRAL);
					psmt.setString(i++, record.MORNING_PERIOD);
					psmt.setString(i++, record.MORNING_WF_EAST);
					psmt.setString(i++, record.MORNING_WF_WEST);
					psmt.setString(i++, record.MORNING_WF_NORTH);
					psmt.setString(i++, record.MORNING_WF_SOUTH);
					psmt.setString(i++, record.MORNING_WF_CENTRAL);
					psmt.setString(i++, record.AFTERNOON_WF_PERIOD);
					psmt.setString(i++, record.AFTERNOON_WF_EAST);
					psmt.setString(i++, record.AFTERNOON_WF_WEST);
					psmt.setString(i++, record.AFTERNOON_WF_NORTH);
					psmt.setString(i++, record.AFTERNOON_WF_SOUTH);
					psmt.setString(i++, record.AFTERNOON_WF_CENTRAL);
					psmt.setString(i++, record.NEXT_NIGHT_WF_PERIOD);
					psmt.setString(i++, record.NEXT_NIGHT_WF_EAST);
					psmt.setString(i++, record.NEXT_NIGHT_WF_WEST);
					psmt.setString(i++, record.NEXT_NIGHT_WF_NORTH);
					psmt.setString(i++, record.NEXT_NIGHT_WF_SOUTH);
					psmt.setString(i++, record.NEXT_NIGHT_WF_CENTRAL);
					
					// values
					psmt.setTimestamp(i++, new Timestamp(record.FORECAST_DATETIME));
					psmt.setFloat(i++, record.TEMPERATURE_HIGH );
					psmt.setFloat(i++, record.TEMPERATURE_LOW );
					psmt.setString(i++, record.TEMPERATURE_UNIT );
					psmt.setFloat(i++, record.RELATIVE_HUMIDITY_HIGH );
					psmt.setFloat(i++, record.RELATIVE_HUMIDITY_LOW );
					psmt.setString(i++, record.RELATIVE_HUMIDITY_UNIT );
					psmt.setString(i++, record.WIND_DIRECTION);
					psmt.setString(i++, record.WIND_SPEED);
					psmt.setString(i++, record.FORECAST_WHOLE_SINGPAORE);
					psmt.setString(i++, record.FORECAST_TEXT);
					psmt.setString(i++, record.FORECAST_PAST);
					psmt.setString(i++, record.NIGHT_PERIOD);
					psmt.setString(i++, record.NIGHT_WF_EAST);
					psmt.setString(i++, record.NIGHT_WF_WEST);
					psmt.setString(i++, record.NIGHT_WF_NORTH);
					psmt.setString(i++, record.NIGHT_WF_SOUTH);
					psmt.setString(i++, record.NIGHT_WF_CENTRAL);
					psmt.setString(i++, record.MORNING_PERIOD);
					psmt.setString(i++, record.MORNING_WF_EAST);
					psmt.setString(i++, record.MORNING_WF_WEST);
					psmt.setString(i++, record.MORNING_WF_NORTH);
					psmt.setString(i++, record.MORNING_WF_SOUTH);
					psmt.setString(i++, record.MORNING_WF_CENTRAL);
					psmt.setString(i++, record.AFTERNOON_WF_PERIOD);
					psmt.setString(i++, record.AFTERNOON_WF_EAST);
					psmt.setString(i++, record.AFTERNOON_WF_WEST);
					psmt.setString(i++, record.AFTERNOON_WF_NORTH);
					psmt.setString(i++, record.AFTERNOON_WF_SOUTH);
					psmt.setString(i++, record.AFTERNOON_WF_CENTRAL);
					psmt.setString(i++, record.NEXT_NIGHT_WF_PERIOD);
					psmt.setString(i++, record.NEXT_NIGHT_WF_EAST);
					psmt.setString(i++, record.NEXT_NIGHT_WF_WEST);
					psmt.setString(i++, record.NEXT_NIGHT_WF_NORTH);
					psmt.setString(i++, record.NEXT_NIGHT_WF_SOUTH);
					psmt.setString(i++, record.NEXT_NIGHT_WF_CENTRAL);

					psmt.addBatch();
				}

				psmt.executeBatch();
				conn.commit();
				log.info("Inserted " + records.value.length + " records into HIST_NEA_24HR_FORE_CAST");
			} else {
				log.info("No records to insert into HIST_NEA_24HR_FORE_CAST");
			}

			result = true;
		} catch (Exception ex) {
			log.error("Error in TiHubNEA24HrForeCastThread.saveDataToDB", ex);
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
				log.info("start DD_DeleteNEA24HrForeCast: maxDate=" + maxDate);
				boolean corbaResult = TiHubCommonCorba.getDISSServer().DD_DeleteNEA24HrForeCast(maxDate);
				log.info("end DD_DeleteNEA24HrForeCast: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEA24HrForeCastThread.deleteDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
	}
}
