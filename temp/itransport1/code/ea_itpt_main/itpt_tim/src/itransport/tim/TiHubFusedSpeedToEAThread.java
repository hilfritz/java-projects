package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: this class is used to send fused speed data to OIE and then EA
 * This is for EA</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: Steria Asia Pte Ltd </p>
 * @author ST
 * @version 1.0
 */

import itransport.ea.FusedLinkSpeed;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.visibroker.TiHubVBJUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;

import org.apache.log4j.Logger;

public class TiHubFusedSpeedToEAThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubFusedSpeedToEAThread.class);
	
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		new TiHubFusedSpeedToEAThread().start();
	}

	public TiHubFusedSpeedToEAThread() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// get link ID for EA
		TiHubFusedSpeedToEAThread.init();
		// waiting for time interval
		final int delay = TiHubConstant.getDelay(TiHubConstant.getSendEaFusedDataInterval());
		try {
			Thread.sleep(delay);
		} catch (final Exception te) {
			// te.printStackTrace();
			log.error(te);

		}
		// send fused data to OIE (for EA)
		while (true) {
			log.info("Thread for sending fused speed to OIE (for ea) wakeup");
			sendToOIE();
			// Delay is initially set to 5mn (SEND_EA_FUSED_SPEED_INTERVAL)
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getSendEaFusedDataInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				log.error(te);
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this._currTime = System.currentTimeMillis();
			if ((this._endTime - this._currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this._endTime - this._currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			} else if ((this._currTime - this._endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this._endTime + TiHubConstant.getSendEaFusedDataInterval() * 60000) - this._currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			}
		}
	}

	/** get all the EA link ID from i-transport operational database */
	public static void init() {
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			// all EA links are defined in gisdbo.GIS_CARRIAGEWAY table with a type number. -1 is for Eway links.
			ps = conn.prepareStatement("SELECT LINK_ID FROM dbo.EAC_LINK");
			rs = ps.executeQuery();
			synchronized (TiHubCurrTrafficInfo._EALinks) {
				TiHubCurrTrafficInfo._EALinks.clear();
				while (rs.next()) {
					TiHubCurrTrafficInfo._EALinks.add(new Integer(rs.getInt(1)));
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/** send fused data for EA to OIE */
	private void sendToOIE() {
		ArrayList data = new ArrayList();
		try {
			TiHubCurrTrafficInfo.getLinkDataForEA(data);
			// inform OI Engine
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}

			if (data.size() > 0) {
				log.debug("Received " + data.size() + " link speed. Sending to OIE (for EA)...");
			}

			if (TiHubCommonCorba.getOIEServer() == null) {
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				// inform OI Engine
				try {
					if (data.size() > 0) {
						log.info("start DO_Fused_Speed size=" + data.size());
						TiHubCommonCorba.getOIEServer().DO_Fused_Speed(
								(FusedLinkSpeed[]) data.toArray(new FusedLinkSpeed[0]));
						log.info("end DO_Fused_Speed");

					} else {
						log.info("Fused speed for EA not ready");
					}
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			data = null;
		}
	}
}