package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store ERP traffic data into the historical
 * database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.apache.log4j.Logger;

import oracle.jdbc.OraclePreparedStatement;
import itransport.ERPTrafficMeasure;
import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;

public class TiHubWriteERPDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWriteERPDataThread.class);
	
	private ERPTrafficMeasure[] traffic = null;

	// private final static String insert_stmt = "INSERT INTO dbo.HIST_ERP_TRAFFIC_MEASURE ("+
	// "link_id,date_time,speed,vol,occ) VALUES (?,?,?,?,?)";

	public static void main(final String[] argv) {
		final ERPTrafficMeasure[] temp = new ERPTrafficMeasure[1];
		temp[0] = new ERPTrafficMeasure(System.currentTimeMillis(), 1, 1, 1, 98.0f);
		new TiHubWriteERPDataThread().start();
	}

	/** default constructor */
	public TiHubWriteERPDataThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		while (true) {
			// get ERP traffic data from the buffer
			this.traffic = (ERPTrafficMeasure[]) TiHubCommon.getERPDataList().get();
			// write it into database
			try {
				insertERPData();
			} catch (final SQLException e) {
				try {
					insertERPData();
				} catch (final SQLException se) {
					log.error(se);
					// se.printStackTrace();
					// log.info(se.getMessage());
					// TiHubCommon.getErrorLog().write("TiHubWriteERPDataThread.run " + se.toString());
				}
			} finally {
				// TiHubApp._ERPDataList.remove();
				this.traffic = null;
			}
		}
	}

	/** write ERP raw data into i-transport historical database */
	public void insertERPData() throws SQLException {
		final String insert_stmt = "INSERT INTO dbo.HIST_ERP_TRAFFIC_MEASURE ("
				+ "link_id,date_time,speed,vol,occ) VALUES (?,?,?,?,?)";
		Connection conn = null;
		PreparedStatement ps = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			ps = conn.prepareStatement(insert_stmt);
			((OraclePreparedStatement) ps).setExecuteBatch(this.traffic.length);
			for (int i = 0; i < this.traffic.length; i++) {
				ps.setInt(1, this.traffic[i].LinkID);
				ps.setTimestamp(2, new Timestamp(this.traffic[i].dateTime));
				ps.setFloat(3, this.traffic[i].AverageSpeed);
				ps.setInt(4, this.traffic[i].Volume);
				ps.setFloat(5, this.traffic[i].Occupancy);
				ps.executeUpdate();
			}
			((OraclePreparedStatement) ps).sendBatch();
			conn.commit();
			log.info("wrote ERP Data:" + this.traffic.length);
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeHIS(conn);
			// update GUI
			TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteERPDataThread.insertERPData "+se.toString());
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
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubWriteERPDataThread.insertERPData "+e.toString());
		} finally {
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeHIS(conn);
		}
	}
}