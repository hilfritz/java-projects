package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to calculate
 * the estimated traffic data and stored it back into the operational database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.utils.TiHubUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;

import oracle.jdbc.OraclePreparedStatement;

import org.apache.log4j.Logger;

class linkObj {
	public int _speed;
	public int _vol;

	linkObj(final int speed, final int vol) {
		this._speed = speed;
		this._vol = vol;
	}
}

public class TiHubUpdateEstiTrafficDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubUpdateEstiTrafficDataThread.class);
	
	private final int _delay;
	private long _endTime, _currTime;
	private int[] _idArr = null, _speedArr = null, _volArr = null;
	private Calendar _cal = null;
	// private ArrayList _histdata = null;
	private final ArrayList _histdata = new ArrayList();
	// private final String ESTI_SELECT =
	// "select LINK_ID,SPEED,VOL from table(select ESTI_DATA from dbo.ESTIMATE_TRAFFIC where DAY_CAT=? and DATE_TIME=?)";
	private final String ESTI_SELECT = "select LINK_ID,SPEED,VOL from dbo.ESTIMATE_TRAFFIC where DAY_CAT=? and DATE_TIME=?";
	// private final String ESTI_UPDATE =
	// "update table(select ESTI_DATA from dbo.ESTIMATE_TRAFFIC where DAY_CAT=? and DATE_TIME=?) set SPEED=?,VOL=? where LINK_ID=?";
	private final String ESTI_UPDATE = "update dbo.ESTIMATE_TRAFFIC set SPEED=?,VOL=? where DAY_CAT=? and DATE_TIME=? and LINK_ID=? ";
	// private final String DAY_CAT_STMT =
	// "SELECT day_cat,date_time FROM dbo.ESTIMATE_TRAFFIC WHERE day_cat=? AND date_time=?";
	// private final String ESTI_INSERT =
	// "INSERT INTO dbo.ESTIMATE_TRAFFIC (day_cat,date_time,esti_data) VALUES (?,?,?)";
	private final String ESTI_INSERT = "INSERT INTO dbo.ESTIMATE_TRAFFIC (day_cat,date_time,link_id,speed,vol) VALUES (?,?,?,?,?)";
	// private final String ESTI_TRAFFIC_INSERT =
	// "insert into table(select ESTI_DATA from dbo.ESTIMATE_TRAFFIC where DAY_CAT=? and DATE_TIME=?) values (?,?,?)";
	private int _index, _m_time;
	private final Hashtable _ht = new Hashtable();
	private float _alpha = 0f;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getFusedDataStoreInterval());
		new TiHubUpdateEstiTrafficDataThread(delay).start();
	}

	/** constructor */
	public TiHubUpdateEstiTrafficDataThread(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {// sleep till time interval
		try {
			Thread.sleep(this._delay);
		} catch (final Exception se) {
			// se.printStackTrace();
			log.error(se);
			// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.run "+se.toString());
		}
		while (true) {
			processEstiData();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getFusedDataStoreInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.run "+te.toString());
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

	/** get estimtae data and update i-transport operatioan database */
	private void processEstiData() {
		// log.info("TiHubUpdateEstiTrafficData thread started at "+Calendar.getInstance().getTime().toString());
		log.info(
				"TiHubUpdateEstiTrafficData thread started at " + Calendar.getInstance().getTime().toString());
		// _histdata = new ArrayList();
		this._histdata.clear();
		this._cal = Calendar.getInstance();
		TiHubCurrTrafficInfo.getLinkDataForEsti(this._histdata);
		if (this._histdata.size() == 0) {
			return;
		}
		// log.info("write fused data to estimate traffic table");
		this._idArr = (int[]) this._histdata.get(TiHubCurrTrafficInfo.ID_INDEX);
		// _ht = new Hashtable();
		this._ht.clear();
		for (int i = 0; i < this._idArr.length; i++) {
			this._ht.put(new Integer(this._idArr[i]), new Integer(i));
		}
		this._speedArr = (int[]) this._histdata.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX);
		this._volArr = (int[]) this._histdata.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX);
		this._histdata.clear();
		try {
			updateEstiData();
			// updateEstiDataAux();
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.updateEstiData "+se.toString());
		} finally {
			// _histdata = null;
			this._idArr = null;
			this._speedArr = null;
			this._volArr = null;
			this._cal = null;
		}
	}

	// private void updateEstiData() throws SQLException
	// {
	// PreparedStatement ps = null, ps2 = null;
	// Connection conn = null;
	// ResultSet rs = null;
	//
	// try
	// {
	// //calculate estimated traffic data
	// log.info("update estimate traffic data");
	// TiHubCommon.getErrorLog().write("update estimate traffic data "+Calendar.getInstance().getTime().toString());
	// int interval = TiHubConstant.getEstDataUpdatePeriod();
	// log.info("interval is "+interval);
	// _index = TiHubUtility.getIndex(_cal);
	// log.info("index is"+_index);
	// _m_time = ( (_cal.get(Calendar.HOUR_OF_DAY) * 60 + _cal.get(Calendar.MINUTE)) / interval) * interval;
	// if (((_cal.get(Calendar.HOUR_OF_DAY) * 60 + _cal.get(Calendar.MINUTE)) % interval)!=0)
	// {
	// _m_time = _m_time + interval;
	// }
	// log.info("m_time is"+_m_time);
	// int ret = 0;
	// String txt = null;
	// conn = TiHubDBAccess.getOpeConnecton();
	// _alpha = TiHubConstant.getEstDataParameter();
	// ps = conn.prepareStatement(DAY_CAT_STMT);
	// ps.setInt(1,_index);
	// ps.setInt(2,_m_time);
	// rs = ps.executeQuery();
	// if (rs.next())
	// {//alerady store this day category and time
	// updateRecord();
	// }
	// else //no record for this day category and time
	// {
	// ps2 = conn.prepareStatement(ESTI_INSERT);
	// StructDescriptor sdesc = StructDescriptor.createDescriptor("DBO.LINK_ESTI_OBJ",conn);
	// ArrayDescriptor adesc = ArrayDescriptor.createDescriptor("DBO.LINK_ESTI_TBL",conn);
	// ((OraclePreparedStatement)ps).setExecuteBatch(idArr.length);
	// Object[][] esti_attr = new Object[_idArr.length][3];
	// STRUCT[] esti = new STRUCT[_idArr.length];
	// for (int i=0;i<_idArr.length;i++)
	// {
	// esti_attr[i][0] = new BigDecimal(_idArr[i]);
	// esti_attr[i][1] = new BigDecimal((_speedArr[i]>=0)?_speedArr[i]:0);
	// esti_attr[i][2] = new BigDecimal((_volArr[i]>=0)?_volArr[i]:0);
	// esti[i] = new STRUCT(sdesc,conn,esti_attr[i]);
	// }
	// ARRAY newArray = new ARRAY(adesc,conn,esti);
	// ps2.setInt(1,_index);
	// ps2.setInt(2,_m_time);
	// ps2.setArray(3,newArray);
	// ps2.executeUpdate();
	// ((OraclePreparedStatement)ps).sendBatch();
	// }
	// conn.commit();
	// TiHubCommon.getErrorLog().write("finish updating estimate traffic data "+Calendar.getInstance().getTime().toString());
	// //rs.close();
	// //ps.close();
	// //conn.close();
	// //TiHubDBAccess.closeOPE(conn);
	// //update GUI
	// TiHubUserInterface.setInfoConTime(TiHubUserInterface.CURRDB, System.currentTimeMillis());
	// }
	// catch(SQLException se)
	// {
	// se.printStackTrace();
	// log.info(se.getMessage());
	// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.updateEstiData "+se.toString());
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
	// catch (Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.updateEstiData "+e.toString());
	// }
	// finally
	// {
	// TiHubDBAccess.close(rs);
	// TiHubDBAccess.close(ps);
	// TiHubDBAccess.close(ps2);
	// TiHubDBAccess.closeOPE(conn);
	// }
	// }
	/** update i-transport operational database for estimate data */
	private void updateEstiData() throws SQLException {
		try {
			// calculate estimated traffic data
			// log.info("update estimate traffic data");
			log.info(
					"update estimate traffic data " + Calendar.getInstance().getTime().toString());
			final int interval = TiHubConstant.getEstDataUpdatePeriod();
			// log.info("interval is "+interval);
			this._index = TiHubUtility.getIndex(this._cal);
			// log.info("index is"+_index);
			this._m_time = ((this._cal.get(Calendar.HOUR_OF_DAY) * 60 + this._cal.get(Calendar.MINUTE)) / interval)
					* interval;
			if (((this._cal.get(Calendar.HOUR_OF_DAY) * 60 + this._cal.get(Calendar.MINUTE)) % interval) != 0) {
				this._m_time = this._m_time + interval;
			}
			// log.info("m_time is"+_m_time);
			this._alpha = TiHubConstant.getEstDataParameter();
			updateRecord();
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.updateEstiData "+se.toString());
			final int errcode = se.getErrorCode();
			if ((errcode == TiHubVars.ERRCODE1) || (errcode == TiHubVars.ERRCODE2) || (errcode == TiHubVars.ERRCODE3)) {
				throw se;
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.updateEstiData "+e.toString());
		}
	}

	// private void updateEstiDataAux() throws SQLException
	// {
	// PreparedStatement ps = null, ps2 = null, ps3 = null;
	// Statement stmt = null;
	// Connection conn = null;
	// ResultSet rs = null;
	//
	// try
	// {
	// //calculate estimated traffic data
	// log.info("update estimate traffic data");
	// TiHubCommon.getErrorLog().write("update estimate traffic data "+Calendar.getInstance().getTime().toString());
	// int interval = TiHubConstant.getEstDataUpdatePeriod();
	// log.info("interval is "+interval);
	// int index = TiHubUtility.getIndex(_cal);
	// log.info("index is"+index);
	// int m_time = ( (_cal.get(Calendar.HOUR_OF_DAY) * 60 + _cal.get(Calendar.MINUTE)) / interval) * interval;
	// if (((_cal.get(Calendar.HOUR_OF_DAY) * 60 + _cal.get(Calendar.MINUTE)) % interval)!=0)
	// {
	// m_time = m_time + interval;
	// }
	// log.info("m_time is"+m_time);
	// int ret = 0;
	// String txt = null;
	// conn = TiHubDBAccess.getOpeConnecton();
	// float alpha = TiHubConstant.getEstDataParameter();
	// ps = conn.prepareStatement(DAY_CAT_STMT);
	// stmt = conn.createStatement();
	// ps2 = conn.prepareStatement(ESTI_TRAFFIC_INSERT);
	// ps3 = conn.prepareStatement(ESTI_INSERT);
	// ps.setInt(1,index);
	// ps.setInt(2,m_time);
	// ps.setQueryTimeout(300000);
	// rs = ps.executeQuery();
	// if (rs.next()) //already store this day category and time
	// {
	// for (int i = 0; i < _idArr.length; i++)
	// {
	// if (_speedArr[i] >= 0 && _volArr[i] >=0) //speed and volume are not estimated value
	// {
	// txt ="update table(select ESTI_DATA from dbo.ESTIMATE_TRAFFIC where DAY_CAT=" +
	// index + " and DATE_TIME=" + m_time + ") set SPEED=SPEED*" +
	// (1 - alpha) + "+" + alpha * _speedArr[i] +
	// ",VOL=VOL*" + (1 - alpha) + "+" + alpha * _volArr[i] +
	// " where LINK_ID=" + _idArr[i];
	// }
	// else if (_speedArr[i] >= 0 && _volArr[i] <0) //volume is estimated value
	// {
	// txt ="update table(select ESTI_DATA from dbo.ESTIMATE_TRAFFIC where DAY_CAT=" +
	// index + " and DATE_TIME=" + m_time +") set SPEED=SPEED*" +
	// (1 - alpha) + "+" + alpha * _speedArr[i] +" WHERE LINK_ID=" + _idArr[i];
	// }
	// else //speed is estimated
	// {
	// txt ="update table(select ESTI_DATA from dbo.ESTIMATE_TRAFFIC where DAY_CAT=" +
	// index + " and DATE_TIME=" + m_time +") set VOL=VOL*" + (1 - alpha) +
	// "+" + _volArr[i] * alpha +" where LINK_ID=" + _idArr[i];
	// }
	// log.info(txt);
	// //ps1 = conn.prepareStatement(txt);
	// ret = stmt.executeUpdate(txt);
	// if (ret == 0) //no record updated
	// {
	// if (_speedArr[i]<0)
	// {
	// _speedArr[i] = 0;
	// }
	// if (_volArr[i]<0)
	// {
	// _volArr[i] = 0;
	// }
	// ps2.setInt(1,index);
	// ps2.setInt(2,m_time);
	// ps2.setInt(3,_idArr[i]);
	// ps2.setInt(4,_speedArr[i]);
	// ps2.setInt(5,_volArr[i]);
	// ps2.executeUpdate();
	// }
	// }
	// }
	// else //no record for this day category and time
	// {
	// StructDescriptor sdesc = StructDescriptor.createDescriptor("DBO.LINK_ESTI_OBJ",conn);
	// ArrayDescriptor adesc = ArrayDescriptor.createDescriptor("DBO.LINK_ESTI_TBL",conn);
	// ((OraclePreparedStatement)ps).setExecuteBatch(idArr.length);
	// Object[][] esti_attr = new Object[_idArr.length][3];
	// STRUCT[] esti = new STRUCT[_idArr.length];
	// for (int i=0;i<_idArr.length;i++)
	// {
	// esti_attr[i][0] = new BigDecimal(_idArr[i]);
	// esti_attr[i][1] = new BigDecimal((_speedArr[i]>=0)?_speedArr[i]:0);
	// esti_attr[i][2] = new BigDecimal((_volArr[i]>=0)?_volArr[i]:0);
	// esti[i] = new STRUCT(sdesc,conn,esti_attr[i]);
	// }
	// ARRAY newArray = new ARRAY(adesc,conn,esti);
	// ps3.setInt(1,index);
	// ps3.setInt(2,m_time);
	// ps3.setArray(3,newArray);
	// ps3.executeUpdate();
	// ((OraclePreparedStatement)ps).sendBatch();
	// }
	// conn.commit();
	// TiHubCommon.getErrorLog().write("finish updating estimate traffic data "+Calendar.getInstance().getTime().toString());
	// //rs.close();
	// //ps.close();
	// //conn.close();
	// //TiHubDBAccess.closeOPE(conn);
	// //update GUI
	// TiHubUserInterface.setInfoConTime(TiHubUserInterface.CURRDB, System.currentTimeMillis());
	// }
	// catch(SQLException se)
	// {
	// se.printStackTrace();
	// log.info(se.getMessage());
	// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.updateEstiData "+se.toString());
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
	// catch (Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubUpdateEstiTrafficData.updateEstiData "+e.toString());
	// }
	// finally
	// {
	// TiHubDBAccess.close(rs);
	// TiHubDBAccess.close(stmt);
	// TiHubDBAccess.close(ps);
	// //TiHubDBAccess.close(ps1);
	// TiHubDBAccess.close(ps2);
	// TiHubDBAccess.close(ps3);
	// //TiHubDBAccess.close(conn);
	// TiHubDBAccess.closeOPE(conn);
	// }
	// }

	// private void updateRecordAux(ResultSet rs)
	// {
	// Integer mKey = null;
	// int mSpeed, mVol, mValue;
	// try
	// {
	// if (!rs.isBeforeFirst())
	// {
	// rs.beforeFirst();
	// }
	// //for updates
	// while (rs.next())
	// {
	// mKey = new Integer(rs.getInt(1));
	// if (_ht.containsKey(mKey))
	// {
	// mValue = ((Integer)_ht.get(mKey)).intValue();
	// _ht.remove(mKey);
	// if (_speedArr[mValue]>=0)
	// {
	// mSpeed = rs.getInt(2);
	// rs.updateInt(2,(int)(mSpeed*(1-_alpha)+_speedArr[mValue]*_alpha));
	// }
	// if (_volArr[mValue]>=0)
	// {
	// mVol = rs.getInt(3);
	// rs.updateInt(3,(int)(mVol*(1-_alpha)+_volArr[mValue]*_alpha));
	// }
	// rs.updateRow();
	// }
	// }
	// //for inserts
	// Iterator ita = _ht.values().iterator();
	// while (ita.hasNext())
	// {
	// int i = ((Integer)ita.next()).intValue();
	// rs.moveToInsertRow();
	// rs.updateInt(1,_idArr[i]);
	// rs.updateInt(2,(_speedArr[i]>=0)?_speedArr[i]:0);
	// rs.updateInt(3,(_volArr[i]>=0)?_volArr[i]:0);
	// rs.insertRow();
	// }
	// }
	// catch(Exception e)
	// {}
	// }
	/*
	 * private void updateRecord() throws SQLException { Integer mKey = null, mValue = null; int mSpeed, mVol, mIndex;
	 * String txt = null; PreparedStatement ps = null; ResultSet rs = null; Connection conn = null; Hashtable inTable =
	 * new Hashtable(); Hashtable inObj = new Hashtable(); linkObj mObj = null; try { conn =
	 * TiHubDBAccess.getOpeConnecton(); ps = conn.prepareStatement(ESTI_SELECT); ps.setInt(1,_index);
	 * ps.setInt(2,_m_time); rs = ps.executeQuery(); while (rs.next()) { mKey = new Integer(rs.getInt(1)); if
	 * (_ht.containsKey(mKey)) { mValue = (Integer)_ht.get(mKey); inTable.put(mKey,mValue); inObj.put(mKey,new
	 * linkObj(rs.getInt(2),rs.getInt(3))); _ht.remove(mKey); } }
	 * log.info("separated the inserting and updating");
	 * TiHubCommon.getErrorLog().write("separated the inserting and updating"); if (inTable.size()>0) { ps =
	 * conn.prepareStatement(ESTI_UPDATE); ((OraclePreparedStatement) ps).setExecuteBatch(inTable.size()); Enumeration
	 * enu = inTable.keys(); while (enu.hasMoreElements()) { mKey = (Integer) enu.nextElement(); mIndex = ((Integer)
	 * inTable.get(mKey)).intValue(); mObj = (linkObj) inObj.get(mKey); mSpeed = mObj._speed; mVol = mObj._vol; if
	 * (_speedArr[mIndex] > 0) { ps.setInt(1,(int)(mSpeed * (1 - _alpha) + _speedArr[mIndex] * _alpha)); } else {
	 * ps.setInt(1, mSpeed); } if (_volArr[mIndex] >= 0) { ps.setInt(2,(int)(mVol * (1 - _alpha) + _volArr[mIndex] *
	 * _alpha)); } else { ps.setInt(2, mVol); } ps.setInt(3, _index); ps.setInt(4, _m_time); ps.setInt(5,
	 * mKey.intValue()); ps.executeUpdate(); } ((OraclePreparedStatement) ps).sendBatch();
	 * log.info("updating estimate traffic: "+inTable.size());
	 * TiHubCommon.getErrorLog().write("updating estimate traffic: "+inTable.size()); } //for inserts if (_ht.size()>0)
	 * { ps = conn.prepareStatement(ESTI_INSERT); ((OraclePreparedStatement) ps).setExecuteBatch(_ht.size()); Iterator
	 * ita = _ht.values().iterator(); while (ita.hasNext()) { int i = ((Integer) ita.next()).intValue(); ps.setInt(1,
	 * _index); ps.setInt(2, _m_time); ps.setInt(3, _idArr[i]); ps.setInt(4, (_speedArr[i] >= 0) ? _speedArr[i] : 0);
	 * ps.setInt(5, (_volArr[i] >= 0) ? _volArr[i] : 0); ps.executeUpdate(); } ((OraclePreparedStatement)
	 * ps).sendBatch(); log.info("inserting estimate traffic: "+_ht.size());
	 * TiHubCommon.getErrorLog().write("inserting estimate traffic: "+_ht.size()); } conn.commit(); } catch(SQLException
	 * se) { try { conn.rollback(); } catch(Exception re) {}; throw se; } catch(Exception e) {} finally {
	 * TiHubDBAccess.close(rs); TiHubDBAccess.close(ps); TiHubDBAccess.closeOPE(conn); inTable.clear(); inTable = null;
	 * inObj.clear(); inObj = null; _ht.clear(); mObj = null; } }
	 */
	/** insert or update estimate data into i-transport operational database */
	private void updateRecord() throws SQLException {
		Integer mKey = null, mValue = null;
		int mSpeed, mVol, mIndex;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Connection conn = null;
		Hashtable inTable = new Hashtable();
		Hashtable inObj = new Hashtable();
		linkObj mObj = null;
		int mCount = 0;
		final int batchSize = 500;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(this.ESTI_SELECT);
			ps.setInt(1, this._index);
			ps.setInt(2, this._m_time);
			rs = ps.executeQuery();
			while (rs.next()) {
				mKey = new Integer(rs.getInt(1));
				if (this._ht.containsKey(mKey)) {
					mValue = (Integer) this._ht.get(mKey);
					inTable.put(mKey, mValue);
					inObj.put(mKey, new linkObj(rs.getInt(2), rs.getInt(3)));
					this._ht.remove(mKey);
				}
			}
			// log.info("separated the inserting and updating");
			log.info("separated the inserting and updating");
			if (inTable.size() > 0) {
				mCount = 0;
				ps = conn.prepareStatement(this.ESTI_UPDATE);
				((OraclePreparedStatement) ps).setExecuteBatch(batchSize);
				final Enumeration enu = inTable.keys();
				while (enu.hasMoreElements()) {
					mKey = (Integer) enu.nextElement();
					mIndex = ((Integer) inTable.get(mKey)).intValue();
					mObj = (linkObj) inObj.get(mKey);
					mSpeed = mObj._speed;
					mVol = mObj._vol;
					if (this._speedArr[mIndex] > 0) {
						ps.setInt(1, (int) (mSpeed * (1 - this._alpha) + this._speedArr[mIndex] * this._alpha));
					} else {
						ps.setInt(1, mSpeed);
					}
					if (this._volArr[mIndex] >= 0) {
						ps.setInt(2, (int) (mVol * (1 - this._alpha) + this._volArr[mIndex] * this._alpha));
					} else {
						ps.setInt(2, mVol);
					}
					ps.setInt(3, this._index);
					ps.setInt(4, this._m_time);
					ps.setInt(5, mKey.intValue());
					ps.executeUpdate();
					mCount++;
					if (mCount == batchSize) {
						((OraclePreparedStatement) ps).sendBatch();
						mCount = 0;
					}
				}
				((OraclePreparedStatement) ps).sendBatch();
				// log.info("updating estimate traffic: "+inTable.size());
				log.info("updating estimate traffic: " + inTable.size());
			}
			// for inserts
			if (this._ht.size() > 0) {
				mCount = 0;
				ps = conn.prepareStatement(this.ESTI_INSERT);
				((OraclePreparedStatement) ps).setExecuteBatch(batchSize);
				final Iterator ita = this._ht.values().iterator();
				while (ita.hasNext()) {
					final int i = ((Integer) ita.next()).intValue();
					ps.setInt(1, this._index);
					ps.setInt(2, this._m_time);
					ps.setInt(3, this._idArr[i]);
					ps.setInt(4, (this._speedArr[i] >= 0) ? this._speedArr[i] : 0);
					ps.setInt(5, (this._volArr[i] >= 0) ? this._volArr[i] : 0);
					ps.executeUpdate();
					mCount++;
					if (mCount == batchSize) {
						((OraclePreparedStatement) ps).sendBatch();
						conn.commit();
						mCount = 0;
					}
				}
				((OraclePreparedStatement) ps).sendBatch();
				// log.info("inserting estimate traffic: "+_ht.size());
				log.info("inserting estimate traffic: " + this._ht.size());
			}
			conn.commit();
		} catch (final SQLException se) {
			try {
				conn.rollback();
			} catch (final Exception re) {
			}
			;
			throw se;
		} catch (final Exception e) {
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
			inTable.clear();
			inTable = null;
			inObj.clear();
			inObj = null;
			this._ht.clear();
			mObj = null;
		}
	}
}