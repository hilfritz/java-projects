package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store fused traffic data into the operational
 * database in the specified interval.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.visibroker.TiHubVBJUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;

import oracle.jdbc.OraclePreparedStatement;

import org.apache.log4j.Logger;

public class TiHubWriteCurrDBThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWriteCurrDBThread.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	// private ArrayList link_data_ = null;
	// private ArrayList link_data_ = new ArrayList();
	// private final static String insert_stmt = "INSERT INTO dbo.LINK_DATA (link_id,speed,vol,los) VALUES (?,?,?,?)";

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataCurrStoreInterval());
		new TiHubWriteCurrDBThread(delay).start();
	}

	/** constructor */
	public TiHubWriteCurrDBThread(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// sleep till time interval
		try {
			Thread.sleep(this._delay);
		} catch (final Exception te) {
			// te.printStackTrace();
			log.error(te);
			// log.info("TiHubWriteCurrDBThread.run "+te.toString());
		}
		while (true) {
			// write fused data into database
			try {
				updateFusedData();
			} catch (final SQLException e) {
				try {
					updateFusedData();
				} catch (final SQLException se) {
					log.error(se);
					// log.info(se.getMessage());
					// log.info("TiHubWriteCurrDBThread.run "+se.toString());
					// se.printStackTrace();
				}
			}
			Runtime rt = Runtime.getRuntime();
			log.info(
					"current total memory is " + rt.totalMemory() / 1024 / 1024 + "M, free memory is "
							+ rt.freeMemory() / 1024 / 1024 + "M");
			rt = null;
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getFusedDataCurrStoreInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// log.info("TiHubWriteCurrDBThread.run "+te.toString());
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this._currTime = System.currentTimeMillis();
			if ((this._endTime - this._currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				log.info(
						"wakeup earlier, need to wait for the correct interval:"
								+ Calendar.getInstance().getTime().toString());
				try {
					Thread.sleep(this._endTime - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// log.info("TiHubWriteHistTrafficData.run "+te.toString());
				}
			} else if ((this._currTime - this._endTime) >= 10000) // wake up late more than/equal to 10 second
			{
				log.info(
						"wakeup late, need to wait for the next interval:"
								+ Calendar.getInstance().getTime().toString());
				try {
					Thread.sleep((this._endTime + TiHubConstant.getFusedDataCurrStoreInterval() * 60000)
							- this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// log.info("TiHubWriteHistTrafficData.run "+te.toString());
				}
			}
		}
	}

	/** write fused data into i-transport operational database */
	private void updateFusedData() throws SQLException {
		final String insert_stmt = "INSERT INTO dbo.LINK_DATA (link_id,speed,vol,los) VALUES (?,?,?,?)";
		final int index;
		final float alpha;
		Connection conn = null;
		PreparedStatement ps = null;
		final ResultSet rs = null;
		int[] id_arr = null;
		int[] speed_arr = null;
		int[] vol_arr = null;
		char[] los_arr = null;
		final int batchSize = 500;
		int mCount = 0;

		// log.info("TiHubWriteCurrDBThread thread started at " +
		// Calendar.getInstance().getTime().toString());
		log.info(
				"TiHubWriteCurrDBThread thread started at " + Calendar.getInstance().getTime().toString());
		ArrayList link_data_ = new ArrayList();
		TiHubCurrTrafficInfo.getLinkDataForCurrDB(link_data_);
		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			ps = conn.prepareStatement("TRUNCATE TABLE dbo.LINK_DATA REUSE STORAGE");
			ps.executeUpdate();
			conn.commit();
			ps.close();
			// log.info("after truncate table");
			log.info("after truncate table");
			if (link_data_.size() != 0) {
				mCount = 0;
				id_arr = (int[]) link_data_.get(TiHubCurrTrafficInfo.ID_INDEX);
				speed_arr = (int[]) link_data_.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
				vol_arr = (int[]) link_data_.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
				los_arr = (char[]) link_data_.get(TiHubCurrTrafficInfo.LINK_LOS_INDEX);
				link_data_ = null;
				ps = conn.prepareStatement(insert_stmt);
				((OraclePreparedStatement) ps).setExecuteBatch(batchSize);
				for (int i = 0; i < id_arr.length; i++) {
					ps.setInt(1, id_arr[i]);
					ps.setInt(2, speed_arr[i]);
					ps.setInt(3, vol_arr[i]);
					ps.setString(4, String.valueOf(los_arr[i]));
					ps.executeUpdate();
					mCount++;
					if (mCount == batchSize) {
						((OraclePreparedStatement) ps).sendBatch();
						conn.commit();
						mCount = 0;
					}
				}
				((OraclePreparedStatement) ps).sendBatch();
				conn.commit();
				// log.info("save data to LINK_DATA table: "+id_arr.length+" records");
				log.debug("save data to LINK_DATA table: " + id_arr.length + " records");
				// ps = conn.prepareStatement("select count(*) from dbo.link_data");
				// rs = ps.executeQuery();
				// rs.next();
				// log.info(""+rs.getInt(1)+" records written to LINK_DATA table");
				// log.info(""+rs.getInt(1)+" records written to LINK_DATA table");
				TiHubUserInterface.setInfoConTime(TiHubUserInterface.CURRDB, System.currentTimeMillis());
			}
			// log.info("write fused data to current DB");
			// log.info("finish writting fused data to operational DB " +
			// Calendar.getInstance().getTime().toString());
			// update GID

			// TiHubUserInterface.setInfoConTime(TiHubUserInterface.CURRDB, System.currentTimeMillis());

			// infor OI Engine
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				// infor OI Engine
				try {
					log.info("start DO_Traffic_Measure_Fused_Notify");
					TiHubCommonCorba.getOIEServer().DO_Traffic_Measure_Fused_Notify();
					log.info("end DO_Traffic_Measure_Fused_Notify");
					// log.info("get OI Engine CORBA server success");
					// update GUI
					TiHubUserInterface.setInfoConOITime(TiHubUserInterface.FD_OI, System.currentTimeMillis());
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubWriteCurrDBThread.updateFusedData (send to OIE) "+cf.toString());
				}
			}
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// log.info("TiHubWriteCurrDBThread.updateFusedData "+se.toString());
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
			// log.info("TiHubWriteCurrDBThread.updateFusedData "+e.toString());
		} finally {
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
			TiHubDBAccess.close(rs);
			id_arr = null;
			speed_arr = null;
			vol_arr = null;
			los_arr = null;
		}
	}
}