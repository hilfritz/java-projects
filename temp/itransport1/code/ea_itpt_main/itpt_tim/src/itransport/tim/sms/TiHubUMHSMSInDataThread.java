package itransport.tim.sms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

import itransport.UMHSMSInDataListHolder;
import itransport.structUMHSMSInData;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import org.apache.log4j.Logger;

public class TiHubUMHSMSInDataThread implements Runnable {
	private static final Logger log = Logger
			.getLogger(TiHubUMHSMSInDataThread.class);

	private static final String _schemaName = "DBO";
	private static final String _tableName = "UMH_SEND_BUFFER_SMS";
	private static final String _seqName = "SEND_SMS_ID_SEQ";
	private static final String _checkPrepStmtStr = "SELECT * FROM "
			+ _schemaName + "." + _tableName
			+ " WHERE SMS_MESSAGE=? and RECEIVE_TIME=?";
	private static final String _instPrepStmtStr = "INSERT INTO " + _schemaName
			+ "." + _tableName
			+ " (ID, SMS_MESSAGE, RECEIVE_TIME) VALUES (?,?,?)";
	private static final String _idSeqPrepStmtStr = "SELECT " + _schemaName
			+ "." + _seqName + ".nextval FROM dual";

	@Override
	public void run() {
		sleep(TiHubConstant.getUMHINSMSRetryInterval() * 1000);

		while (true) {
			log.info("Thread for retrieving UMH SMS In Data wakeup");

			long maxDate = new Date().getTime();

			UMHSMSInDataListHolder records = new UMHSMSInDataListHolder();
			records.value = new structUMHSMSInData[0];
			boolean result = getDataFromDissem(records, maxDate)
					&& saveDataToDB(records);

			if (result == true) {
				deleteDataFromDissem(maxDate);
			}

			sleep(TiHubConstant.getUMHINSMSRetryInterval() * 1000);

		}

	}

	private boolean getDataFromDissem(UMHSMSInDataListHolder records,
			long maxDate) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetUMHInSMSData: maxDate=" + maxDate);
				corbaResult = TiHubCommonCorba.getDISSServer()
						.DD_GetUMHInSMSData(records, maxDate);
				log.info("end DD_GetUMHInSMSData: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubUMHSMSInDataThread.getDataFromDissem",
						ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetUMHInSMSData, CORBA Down");
			corbaResult = false;
		}

		return corbaResult;
	}

	private boolean saveDataToDB(UMHSMSInDataListHolder records) {
		boolean result = false;
		Connection conn = null;
		PreparedStatement psmt = null;
		int count = 0;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			psmt = conn.prepareStatement(_instPrepStmtStr);

			if (records.value != null && records.value.length > 0) {
				for (structUMHSMSInData record : records.value) {
					if (isNewRecord(record)) {
						int i = 1;

						psmt.setInt(i++, getUniqueID());
						psmt.setString(i++, record.message);
						psmt.setTimestamp(i++, new Timestamp(
								record.received_time));

						psmt.addBatch();
						count++;
					}
				}

				psmt.executeBatch();
				conn.commit();
				if (count > 0) {
					result = true;

					log.info("Inserted " + count
							+ " records into UMH_SEND_BUFFER_SMS");
				}
			} else {
				log.debug("No records to insert into UMH_SEND_BUFFER_SMS");
			}
		} catch (Exception ex) {
			log.error("Error in TiHubUMHSMSInDataThread.saveDataToDB", ex);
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

	private boolean isNewRecord(structUMHSMSInData data) {
		boolean result;
		ResultSet rs = null;
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			psmt = conn.prepareStatement(_checkPrepStmtStr);

			int i = 1;

			psmt.setString(i++, data.message);
			psmt.setTimestamp(i++, new Timestamp(data.received_time));

			rs = psmt.executeQuery();

			if (rs.next()) {
				result = false;
				log.info("Duplication record found: " + data.received_time);
			} else {
				result = true;
			}
		} catch (Exception ex) {
			log.error("Error in TiHubUMHSMSInDataThread.isNewRecord", ex);
			result = false;

			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} finally {
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeOPE(conn);
		}

		return result;
	}

	private int getUniqueID() {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		int id = 0;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			psmt = conn.prepareStatement(_idSeqPrepStmtStr);
			rs = psmt.executeQuery();

			if (rs.next())
				id = rs.getInt(1);
		} catch (Exception ex) {
			log.error("Error in TiHubUMHSMSInDataThread.getUniqueID", ex);
			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} finally {
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeOPE(conn);
		}

		return id;
	}

	private void deleteDataFromDissem(long maxDate) {
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_DeleteUMHInSMSData: maxDate=" + maxDate);
				boolean corbaResult = TiHubCommonCorba.getDISSServer()
						.DD_DeleteUMHInSMSData(maxDate);
				log.info("end DD_DeleteUMHInSMSData: corbaResult="
						+ corbaResult);
			} catch (Exception ex) {
				log.error(
						"Error in TiHubUMHSMSInDataThread.deleteDataFromDissem",
						ex);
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
