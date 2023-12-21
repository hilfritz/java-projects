package itransport.tim.nea;

import itransport.NEA2HrNowCastListHolder;
import itransport.structNEA2HrNowCast;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

import org.apache.log4j.Logger;

public class TiHubNEA2HrNowCastThread implements Runnable{
	private static final Logger log = Logger.getLogger(TiHubNEA2HrNowCastThread.class);

	@Override
	public void run() {
		sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
		while(true) {
			try{
				log.info("Thread for retrieving NEA 2-Hr Now Cast wakeup");

				long maxDate = new Date().getTime();

				NEA2HrNowCastListHolder records = new NEA2HrNowCastListHolder();
				records.value = new structNEA2HrNowCast[0];
				boolean result = getDataFromDissem(records, maxDate) && saveDataToDB(records);
				
				if(result){
					deleteDataFromDissem(maxDate);
					sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
				}else{
					sleep(TiHubConstant.getNEA2HrNowCastRetrievalInterval() * 60 * 1000);
				}
			} catch (Exception e){
				log.error("Error during retrieval of NEA 2-Hr Now Cast data", e);
			}
		}
	}

	private boolean getDataFromDissem(NEA2HrNowCastListHolder records,
			long maxDate) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetNEA2HrNowCast: maxDate=" + maxDate);
				corbaResult = TiHubCommonCorba.getDISSServer().DD_GetNEA2HrNowCast(records, maxDate);
				log.info("end DD_GetNEA2HrNowCast: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEA2HrNowCastThread.getDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetNEA2HrNowCast, CORBA Down");
			corbaResult = false;
		}

		return corbaResult;
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	private boolean saveDataToDB(NEA2HrNowCastListHolder records) {
		boolean result;
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			psmt = conn
					.prepareStatement("merge into DBO.HIST_NEA_2HR_NOW_CAST "
							+ "using (select 1 from dual) "
							+ "on (FORECAST_DATETIME = ? and LOCATION_NAME = ? and LOCATION_LAT = ? and LOCATION_LON = ?) "
							+ "when matched then " 
							+ "update set VALID_TIME = ? , FORECAST = ? "
							+ "when not matched then " 
							+ "insert (FORECAST_DATETIME, VALID_TIME, LOCATION_NAME, LOCATION_LAT, LOCATION_LON, FORECAST) "
							+ "values (?,?,?,?,?,?)");

			if (records.value != null && records.value.length > 0) {

				for (structNEA2HrNowCast record : records.value) {
					int i = 1;
					
					// on
					psmt.setTimestamp(i++, new Timestamp(record.FORECAST_DATETIME));
					psmt.setString(i++, record.LOCATION_NAME);
					psmt.setFloat(i++, record.LOCATION_LAT);
					psmt.setFloat(i++, record.LOCATION_LON);
					
					// set
					psmt.setString(i++, record.VALID_TIME);
					psmt.setString(i++, record.FORECAST);
					
					// values
					psmt.setTimestamp(i++, new Timestamp(record.FORECAST_DATETIME));
					psmt.setString(i++, record.VALID_TIME);
					psmt.setString(i++, record.LOCATION_NAME);
					psmt.setFloat(i++, record.LOCATION_LAT);
					psmt.setFloat(i++, record.LOCATION_LON);
					psmt.setString(i++, record.FORECAST);

					psmt.addBatch();
				}

				psmt.executeBatch();
				conn.commit();
				log.info("Inserted " + records.value.length + " records into HIST_NEA_2HR_NOW_CAST");
			} else {
				log.info("No records to insert into HIST_NEA_2HR_NOW_CAST");
			}

			result = true;
		} catch (Exception ex) {
			log.error("Error in TiHubNEA2HrNowCastThread.saveDataToDB", ex);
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
				log.info("start DD_DeleteNEA2HrNowCast: maxDate=" + maxDate);
				boolean corbaResult = TiHubCommonCorba.getDISSServer().DD_DeleteNEA2HrNowCast(maxDate);
				log.info("end DD_DeleteNEA2HrNowCast: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEA2HrNowCastThread.deleteDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
	}
}
