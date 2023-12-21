package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store fused traffic data in the historical
 * database based on the intervals specified in the property file.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;

public class TiHubWriteHistTrafficDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWriteHistTrafficDataThread.class);
	
	private final int _delay;
	private long _endTime, _currTime, _nextEndTime;

	// private int[] _idArr = null, _occArr = null, _speedArr = null, _volArr = null;
	// private char[] _losArr = null;
	// private Calendar _cal = null; //commented by wangdy on 20040902
	// private ArrayList _histdata = null;
	// private ArrayList _histdata = new ArrayList();
	// private final static String INSERT_STMT =
	// "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,speed,vol,occ,los) VALUES (?,?,?,?,?,?)";
	// private final static String INSERT_SPEED_VOL_STMT =
	// "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,speed,vol,los) VALUES (?,?,?,?,?)";
	// private final static String INSERT_SPEED_OCC_STMT =
	// "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,speed,occ,los) VALUES (?,?,?,?,?)";
	// private final static String INSERT_SPEED_STMT =
	// "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,speed,los) VALUES (?,?,?,?)";
	// private final static String INSERT_VOL_STMT =
	// "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,vol,los) VALUES (?,?,?,?)";
	// private final static String DAY_CAT_STMT =
	// "SELECT day_cat,date_time FROM dbo.ESTIMATE_TRAFFIC WHERE day_cat=? AND date_time=?";
	// private final static String ESTI_INSERT =
	// "INSERT INTO dbo.ESTIMATE_TRAFFIC (day_cat,date_time,esti_data) VALUES (?,?,?)";

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataStoreInterval());
		new TiHubWriteHistTrafficDataThread(delay).start();
	}

	/** constructor */
	public TiHubWriteHistTrafficDataThread(final int delay) {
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
		} catch (final Exception se) {
			// se.printStackTrace();
			log.error(se);
			// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+se.toString());
		}
		// added by wangdy on 20040902
		this._endTime = System.currentTimeMillis();
		this._nextEndTime = this._endTime + TiHubConstant.getFusedDataStoreInterval() * 60000;
		// write fused data into database
		while (true) {
			updateHistData();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getFusedDataStoreInterval());
			if ((this._nextEndTime - this._endTime) >= (TiHubConstant.getFusedDataStoreInterval() * 60000)) {// time
				// adjusted,
				// sleep for 3
				// minutes
				try {
					Thread.sleep(180000);
				} catch (final Exception sse) {
					// sse.printStackTrace();
					log.error(sse);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+sse.toString());
				}
			}
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getFusedDataStoreInterval());
			this._nextEndTime = this._endTime + TiHubConstant.getFusedDataStoreInterval() * 60000;
			// _currTime = Calendar.getInstance().getTime().getTime();
			this._currTime = System.currentTimeMillis();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this._currTime = System.currentTimeMillis();
			if ((this._endTime - this._currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this._endTime - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			} else if ((this._currTime - this._endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this._endTime + TiHubConstant.getFusedDataStoreInterval() * 60000) - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			}
		}
	}

	/** get fused data from buffer and write it into i-transport historical database */
	private void updateHistData() {
		// modified by wangdy on 20040902
		// log.info("TiHubWriteHistTrafficData thread started at "+Calendar.getInstance().getTime().toString());
		// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData thread started at "+Calendar.getInstance().getTime().toString());
		// log.info("TiHubWriteHistTrafficData thread started at "+new Date(_endTime).toString());
		ArrayList histdata = new ArrayList();
		int[] idArr = null, occArr = null, speedArr = null, volArr = null;
		char[] losArr = null;
		log.info(
				"TiHubWriteHistTrafficData thread started at " + new Date(this._endTime).toString());

		// _histdata = new ArrayList();
		// histdata.clear();
		// _cal = Calendar.getInstance();//commented by wangdy on 20040902
		TiHubCurrTrafficInfo.getLinkDataForHist(histdata);
		if (histdata.size() == 0) {
			return;
		}
		// log.info("write fused data to historical DB");
		idArr = (int[]) histdata.get(TiHubCurrTrafficInfo.ID_INDEX);
		speedArr = (int[]) histdata.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
		volArr = (int[]) histdata.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
		losArr = (char[]) histdata.get(TiHubCurrTrafficInfo.LINK_LOS_INDEX);
		occArr = (int[]) histdata.get(TiHubCurrTrafficInfo.HIST_LINK_OCC_INDEX);
		// _histdata.clear();
		/*
		 * log.info(new java.util.Date(System.currentTimeMillis()).toString()); int size = 2; int[] idArr =
		 * new int[2]; idArr[0] = 1; idArr[1] = 2; int[] speedArr = new int[2]; speedArr[0] = 99; speedArr[1] = 99;
		 * int[] volArr = new int[2]; volArr[0] = 99; volArr[1] = 99; char[] losArr = new char[2]; losArr[0] = 'A';
		 * losArr[1] = 'B'; int[] occArr = new int[2]; occArr[0] = 99; occArr[1] = 99;
		 */
		try {
			insertHistData(idArr, speedArr, volArr, occArr, losArr);
		} catch (final SQLException e) {
			try {
				insertHistData(idArr, speedArr, volArr, occArr, losArr);
			} catch (final SQLException se) {
				// se.printStackTrace();
				log.error(e);
				// log.info(se.getMessage());
				// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.insertHistData "+se.toString());
			}
		} finally {
			// _histdata = null;
			idArr = null;
			occArr = null;
			speedArr = null;
			volArr = null;
			losArr = null;
			histdata = null;
			// _cal = null;//commented by wangdy on 20040902
		}
	}

	// private void insertHistData() throws SQLException
	// {
	// PreparedStatement ps = null;
	// Connection conn = null;
	//      
	// try
	// {
	// conn = TiHubDBAccess.getHistConnection();
	// //((oracle.jdbc.OraclePreparedStatement)ps).setExecuteBatch(idArr.length);
	// for (int i = 0; i < _idArr.length; i++) //having speed, vol and occ
	// {
	// if (_speedArr[i]>=0 && _volArr[i]>=0 && _occArr[i]>=0)
	// {
	// ps = conn.prepareStatement(INSERT_STMT);
	// ps.setInt(1, _idArr[i]);
	// ps.setTimestamp(2, new Timestamp(_cal.getTime().getTime()));
	// ps.setInt(3, _speedArr[i]);
	// ps.setInt(4, _volArr[i]);
	// ps.setInt(5, _occArr[i]);
	// ps.setString(6, String.valueOf(_losArr[i]));
	// ps.execute();
	// ps.close();
	// }
	// else if (_speedArr[i]>=0 && _volArr[i]>=0)
	// {
	// ps = conn.prepareStatement(INSERT_SPEED_VOL_STMT);
	// ps.setInt(1, _idArr[i]);
	// ps.setTimestamp(2, new Timestamp(_cal.getTime().getTime()));
	// ps.setInt(3, _speedArr[i]);
	// ps.setInt(4, _volArr[i]);
	// ps.setString(5, String.valueOf(_losArr[i]));
	// ps.execute();
	// ps.close();
	// }
	// else if (_speedArr[i]>=0 && _occArr[i]>=0)
	// {
	// ps = conn.prepareStatement(INSERT_SPEED_VOL_STMT);
	// ps.setInt(1, _idArr[i]);
	// ps.setTimestamp(2, new Timestamp(_cal.getTime().getTime()));
	// ps.setInt(3, _speedArr[i]);
	// ps.setInt(4, _occArr[i]);
	// ps.setString(5, String.valueOf(_losArr[i]));
	// ps.execute();
	// ps.close();
	// }
	// else if (_speedArr[i]>=0)
	// {
	// ps = conn.prepareStatement(INSERT_SPEED_STMT);
	// ps.setInt(1, _idArr[i]);
	// ps.setTimestamp(2, new Timestamp(_cal.getTime().getTime()));
	// ps.setInt(3, _speedArr[i]);
	// ps.setString(4, String.valueOf(_losArr[i]));
	// ps.execute();
	// ps.close();
	// }
	// else
	// {
	// ps = conn.prepareStatement(INSERT_VOL_STMT);
	// ps.setInt(1, _idArr[i]);
	// ps.setTimestamp(2, new Timestamp(_cal.getTime().getTime()));
	// ps.setInt(3, _volArr[i]);
	// ps.setString(4, String.valueOf(_losArr[i]));
	// ps.execute();
	// ps.close();
	// }
	// }
	// //((oracle.jdbc.OraclePreparedStatement)ps).sendBatch();
	// conn.commit();
	// TiHubCommon.getErrorLog().write("finish writting fused data to historical DB "+Calendar.getInstance().getTime().toString());
	// //ps.close();
	// //conn.close();
	// //TiHubDBAccess.closeHIS(conn);
	// //update GUI
	// TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB,System.currentTimeMillis());
	// }
	// catch(SQLException se)
	// {
	// se.printStackTrace();
	// log.info(se.getMessage());
	// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficDataThread.insertHistData "+se.toString());
	// int errcode = se.getErrorCode();
	// if (errcode==TiHubVars.ERRCODE1 || errcode==TiHubVars.ERRCODE2 || errcode==TiHubVars.ERRCODE3)
	// {
	// throw se;
	// }
	// else
	// {
	// try
	// {
	// conn.rollback();
	// }
	// catch(Exception re)
	// {}
	// }
	// }
	// catch(Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.insertHistData "+e.toString());
	// }
	// finally
	// {
	// TiHubDBAccess.close(ps);
	// //TiHubDBAccess.close(conn);
	// TiHubDBAccess.closeHIS(conn);
	// }
	// }
	/*
	 * private void insertHistData() throws SQLException { PreparedStatement ps = null; Connection conn = null; String
	 * INSERT_STMT = "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,speed,vol,occ,los) VALUES (?,?,?,?,?,?)"; try {
	 * conn = TiHubDBAccess.getHistConnection(); ps = conn.prepareStatement(INSERT_STMT);
	 * ((oracle.jdbc.OraclePreparedStatement)ps).setExecuteBatch(_idArr.length); for (int i = 0; i < _idArr.length; i++)
	 * //having speed, vol and occ { ps.setInt(1, _idArr[i]); //modified by wangdy on 20040902 //ps.setTimestamp(2, new
	 * Timestamp(_cal.getTime().getTime())); ps.setTimestamp(2, new Timestamp(_endTime));
	 * 
	 * if (_speedArr[i]>=0) { ps.setInt(3, _speedArr[i]); } else { ps.setNull(3,java.sql.Types.INTEGER); } if
	 * (_volArr[i]>=0) { ps.setInt(4, _volArr[i]); } else { ps.setNull(4,java.sql.Types.INTEGER); } if (_occArr[i]>=0) {
	 * ps.setInt(5, _occArr[i]); } else { ps.setNull(5,java.sql.Types.INTEGER); } ps.setString(6,
	 * String.valueOf(_losArr[i])); ps.executeUpdate(); } ((oracle.jdbc.OraclePreparedStatement)ps).sendBatch();
	 * conn.commit(); TiHubCommon.getErrorLog().write("HistDB array size: "+_idArr.length*5);
	 * TiHubCommon.getErrorLog().write("finish writting fused data to historical DB "
	 * +Calendar.getInstance().getTime().toString()); //update GUI
	 * TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB,System.currentTimeMillis()); } catch(SQLException se)
	 * { se.printStackTrace(); log.info(se.getMessage());
	 * TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficDataThread.insertHistData "+se.toString()); int errcode =
	 * se.getErrorCode(); if (errcode==TiHubVars.ERRCODE1 || errcode==TiHubVars.ERRCODE2 || errcode==TiHubVars.ERRCODE3)
	 * { throw se; } else { try { conn.rollback(); } catch(Exception re) {} } } catch(Exception e) {
	 * e.printStackTrace(); TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.insertHistData "+e.toString()); }
	 * finally { TiHubDBAccess.close(ps); TiHubDBAccess.closeHIS(conn); } }
	 */
	/** write fused data into i-transport historical database */
	private void insertHistData(final int[] id, final int[] speed, final int[] vol, final int[] occ, final char[] los)
			throws SQLException {
		PreparedStatement ps = null;
		Connection conn = null;
		final String INSERT_STMT = "INSERT INTO dbo.HIST_LINK_DATA (link_id,date_time,speed,vol,occ,los) VALUES (?,?,?,?,?,?)";
		final int batchSize = 500;
		int mCount = 0;

		try {
			mCount = 0;
			conn = TiHubDBAccess.getHistConnection();
			ps = conn.prepareStatement(INSERT_STMT);
			((oracle.jdbc.OraclePreparedStatement) ps).setExecuteBatch(batchSize);

			log.info("HistTraffic Data. Going to insert list. Size=: " + id.length);
			for (int i = 0; i < id.length; i++) // having speed, vol and occ
			{

				ps.setInt(1, id[i]);
				ps.setTimestamp(2, new Timestamp(this._endTime));

				if (speed[i] >= 0) {
					ps.setInt(3, speed[i]);
				} else {
					ps.setNull(3, java.sql.Types.INTEGER);
				}
				if (vol[i] >= 0) {
					ps.setInt(4, vol[i]);
				} else {
					ps.setNull(4, java.sql.Types.INTEGER);
				}
				if (occ[i] >= 0) {
					ps.setInt(5, occ[i]);
				} else {
					ps.setNull(5, java.sql.Types.INTEGER);
				}
				ps.setString(6, String.valueOf(los[i]));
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
			log.info("HistTraffic Data:" + id.length);
			// TiHubCommon.getErrorLog().write("finish writting fused data to historical DB "+Calendar.getInstance().getTime().toString());
			// update GUI
			TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficDataThread.insertHistData "+se.toString());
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
			// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.insertHistData "+e.toString());
		} finally {
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeHIS(conn);
		}
	}
}