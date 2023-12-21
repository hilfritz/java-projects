package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to retrieve estimated traffic data from the
 * operational database and store them in the TiHubCurrTrafficInfo class.</p>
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
import java.util.Calendar;

import org.apache.log4j.Logger;

public class TiHubEstiTrafficSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubEstiTrafficSupplier.class);
	
	private final int _delay;
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		final int delay = TiHubConstant.getDelay(TiHubConstant.getEstDataUpdatePeriod());
		new TiHubEstiTrafficSupplier(delay).start();
	}

	/** constructor */
	public TiHubEstiTrafficSupplier(final int delay) {
		this._delay = delay;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		try {
			Thread.sleep(this._delay);
		} catch (final Exception se) {
			// se.printStackTrace();
			log.error(se);
			// TiHubCommon.getErrorLog().write("TiHubEstiTrafficSupplier.run "+se.toString());
		}
		while (true) {
			updateEstiData();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getEstDataUpdatePeriod());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubEstiTrafficSupplier.run "+te.toString());
			}
		}
	}

	/** update estimate data by querying i-transport operational database */
	private void updateEstiData() {
		// log.info("TiHubEstiTraficSupplier thread started at "+
		// Calendar.getInstance().getTime().toString());
		log.info(
				"TiHubEstiTraficSupplier thread started at " + Calendar.getInstance().getTime().toString());
		String txt = "select LINK_ID,SPEED,VOL from dbo.ESTIMATE_TRAFFIC where DAY_CAT=? and DATE_TIME=?";
		int m_index;
		ResultSet rs = null;
		PreparedStatement ps = null;
		final PreparedStatement estiPs = null;
		Connection conn = null;
		Calendar m_cal = Calendar.getInstance();
		final int interval = TiHubConstant.getEstDataUpdatePeriod();
		final int m_time = ((m_cal.get(Calendar.HOUR_OF_DAY) * 60 + m_cal.get(Calendar.MINUTE)) / interval) * interval;
		try {
			m_index = TiHubUtility.getIndex(m_cal);
			// log.info(txt);
			// reset the estimate value
			TiHubCurrTrafficInfo.resetEstiValue();
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(txt);
			ps.setQueryTimeout(300000);
			ps.setInt(1, m_index);
			ps.setInt(2, m_time);
			rs = ps.executeQuery();
			while (rs.next()) {
				TiHubCurrTrafficInfo.setEstimateLinkTrafficData(rs.getInt(1), rs.getInt(2), rs.getInt(3));
				// log.info("link_ID:"+rs.getInt(1));
				// log.info("speed:"+rs.getInt(2));
				// log.info("vol:"+rs.getInt(3));
			}
			// rs.close();
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeOPE(conn);
			TiHubUserInterface.setExtSysTime(TiHubUserInterface.EST_TRAF_DATA, System.currentTimeMillis());
		} catch (final Exception se) {
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubEstiTrafficSupplier.updateEstiData "+se.toString());
			// se.printStackTrace();
			log.error(se);
		} finally {
			txt = null;
			m_cal = null;
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeOPE(conn);
		}
	}
}