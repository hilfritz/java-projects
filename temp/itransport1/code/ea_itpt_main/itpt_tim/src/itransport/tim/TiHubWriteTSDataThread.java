package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store TrafficScan traffic data into the
 * historical database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */
//import java.util.*;
//import java.sql.*;
import itransport.TSTrafficMeasure;
import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.apache.log4j.Logger;

public class TiHubWriteTSDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWriteTSDataThread.class);
	
	// private final static String insert_stmt = "INSERT INTO dbo.HIST_TS_TRAFFIC_MEASURE ("+
	// "LINK_ID,DATE_TIME,SPEED,MAX_SPEED,MIN_SPEED,CONFIDENCE_LEVEL) VALUES (?,?,?,?,?,?)";
	// private TSTrafficMeasure[] traffic = null;

	public static void main(final String[] argv) {
		final TSTrafficMeasure[] temp = new TSTrafficMeasure[1];
		temp[0] = new TSTrafficMeasure(1, System.currentTimeMillis(), 77.1f, 88.8f, 22.5f, 33.3f, 3, 0.38f, 0.25f,
				(short) 4);
		new TiHubWriteTSDataThread().start();
	}

	/** default constructor */
	public TiHubWriteTSDataThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	private void storeTrafficData() {
		TSTrafficMeasure[] traffic = null;

		// get TrafficScan traffic data from the buffer
		traffic = (TSTrafficMeasure[]) TiHubCommon.getTSDataList().get();
		// write into database
		try {
			insertTSData(traffic);
		} catch (final SQLException e) {
			try {
				insertTSData(traffic);
			} catch (final SQLException se) {
				log.error(se);
				// se.printStackTrace();
				// log.info(se.getMessage());
				// TiHubCommon.getErrorLog().write("TiHubWriteTSDataThread.run " + se.toString());
			}
		} finally {
			// TiHubApp._TSDataList.remove();
			traffic = null;
		}

	}

	/** main process of the thread */
	public void run() {
		while (true) {
			// get TrafficScan traffic data from the buffer
			// TSTrafficMeasure[] traffic = (TSTrafficMeasure[])TiHubApp._TSDataList.get();
			// write into database
			storeTrafficData();
		}
	}

	/** write TrafficScan raw data into i-transport historical database */
	public void insertTSData(final TSTrafficMeasure[] traffic) throws SQLException {
		PreparedStatement ps = null;
		Connection conn = null;
		final String insert_stmt = "INSERT INTO dbo.HIST_TS_TRAFFIC_MEASURE ("
				+ "LINK_ID,DATE_TIME,SPEED,STRAIGHT_SPEED,LEFTTURN_SPEED,RIGHTTURN_SPEED,"
				+ "SAMPLE_SIZE,STANDARD_DEVIATION,CONFIDENCE_LEVEL,RECONSTITUTION) VALUES (?,?,?,?,?,?,?,?,?,?)";
		final int batchSize = 500;
		int mCount = 0;

		try {
			conn = TiHubDBAccess.getHistConnection();
			ps = conn.prepareStatement(insert_stmt);
			// ((oracle.jdbc.OraclePreparedStatement)ps).setExecuteBatch(traffic.length);
			((oracle.jdbc.OraclePreparedStatement) ps).setExecuteBatch(batchSize);
			for (int i = 0; i < traffic.length; i++) {
				ps.setInt(1, traffic[i].linkID);
				ps.setTimestamp(2, new Timestamp(traffic[i].computedDate));
				ps.setFloat(3, traffic[i].averageSpeed);
				ps.setFloat(4, traffic[i].straightThroughSpeed);
				ps.setFloat(5, traffic[i].leftTurnSpeed);
				ps.setFloat(6, traffic[i].rightTurnSpeed);
				ps.setInt(7, traffic[i].sampleSize);
				ps.setFloat(8, traffic[i].standardDeviation);
				ps.setFloat(9, traffic[i].confidenceLevel);
				ps.setShort(10, traffic[i].reconstitution);
				ps.executeUpdate();
				mCount++;
				if (mCount == batchSize) {
					((oracle.jdbc.OraclePreparedStatement) ps).sendBatch();
					conn.commit();
					mCount = 0;
				}
			}
			((oracle.jdbc.OraclePreparedStatement) ps).sendBatch();
			conn.commit();
			log.info("Wrote TS data:" + traffic.length);
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeHIS(conn);
			// update GUI
			TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		} catch (final SQLException se) {
			log.error(se);
			// se.printStackTrace();
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteTSDataThread.insertTSData "+se.toString());
			final int errcode = se.getErrorCode();
			if ((errcode == TiHubVars.ERRCODE1) || (errcode == TiHubVars.ERRCODE2) || (errcode == TiHubVars.ERRCODE3)) {
				throw se;
			} else {
				try {
					conn.rollback();
				} catch (final Exception re) {
				}
			}
		} catch (final Exception e) {
			log.error(e);
			// e.printStackTrace();
			// log.info(e.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteTSDataThread.insertTSData "+e.toString());
		} finally {
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeHIS(conn);
		}
	}
}