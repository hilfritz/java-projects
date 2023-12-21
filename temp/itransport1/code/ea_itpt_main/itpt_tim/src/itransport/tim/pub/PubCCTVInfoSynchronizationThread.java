package itransport.tim.pub;

import itransport.PubCCTVInfoListHolder;
import itransport.structPubCCTVInfo;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

import org.apache.log4j.Logger;

public class PubCCTVInfoSynchronizationThread implements Runnable {
	private static final Logger log = Logger.getLogger(PubCCTVInfoSynchronizationThread.class);

	@Override
	public void run() {
		sleep(TiHubConstant.getPUB_CCTV_SYNC_INTERVAL() * 60 * 1000);
		while (true) {
			try {
				log.info("Thread for PUB CCTV Information Synchronization wakeup");

				PubCCTVInfoListHolder records = new PubCCTVInfoListHolder();
				records.value = new structPubCCTVInfo[0];
				boolean result = getDataFromDissem(records) && saveDataToDB(records);
				if (result) {
					log.info("PUB CCTV Information Synchronization successed.");
				} else {
					log.warn("PUB CCTV Information Synchronization failed this round. Will retry again after "
							+ TiHubConstant.getPUB_CCTV_SYNC_INTERVAL() + " minutes.");
				}

				sleep(TiHubConstant.getPUB_CCTV_SYNC_INTERVAL() * 60 * 1000);
			} catch (Exception e) {
				log.error("Error during synchronizing of PUB CCTV Information data", e);
			}
		}
	}

	private boolean getDataFromDissem(PubCCTVInfoListHolder records) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetPubCCTVInfo");
				corbaResult = TiHubCommonCorba.getDISSServer().DD_GetPubCCTVInfo(records);
				log.info("end DD_GetPubCCTVInfo: corbaResult=" + corbaResult);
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

	private boolean saveDataToDB(PubCCTVInfoListHolder records) {
		boolean result;
		Connection conn = null;
		Statement stmt = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			

			if (records.value != null && records.value.length > 0) {

				stmt = conn.createStatement();
				stmt.execute("DELETE FROM DBO.PUB_CCTV_INFO");
				
				psmt = conn
						.prepareStatement("INSERT INTO DBO.PUB_CCTV_INFO "
								+ "(ID,RD_NAME,PUB_X,PUB_Y,ITPT_X,ITPT_Y,DIST,LAT,LON,URL_SOURCE,URL_BIG,URL_SMALL,PUB_DATE,RETRIEVAL_DATE) "
								+ "VALUES "
								+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
				for (structPubCCTVInfo record : records.value) {
					int i = 1;
					
					psmt.setString(i++, record.ID);
					psmt.setString(i++, record.RD_NAME);
					psmt.setDouble(i++, record.PUB_X);
					psmt.setDouble(i++, record.PUB_Y);
					psmt.setDouble(i++, record.ITPT_X);
					psmt.setDouble(i++, record.ITPT_Y);
					psmt.setDouble(i++, record.DIST);
					psmt.setDouble(i++, record.LAT);
					psmt.setDouble(i++, record.LON);
					psmt.setString(i++, record.URL_SOURCE);
					psmt.setString(i++, record.URL_BIG);
					psmt.setString(i++, record.URL_SMALL);
					psmt.setTimestamp(i++, new Timestamp(record.PUB_DATE));
					psmt.setTimestamp(i++, new Timestamp(record.RETRIEVAL_DATE));

					psmt.addBatch();
				}

				psmt.executeBatch();
				conn.commit();
				log.info("Inserted " + records.value.length + " records into PUB_CCTV_INFO");
			} else {
				log.info("No records to insert into PUB_CCTV_INFO");
			}

			result = true;
		} catch (Exception ex) {
			log.error("Error in PubCCTVInfoSynchronizationThread.saveDataToDB", ex);
			result = false;

			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} finally {
			TiHubDBAccess.close(stmt);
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
}
