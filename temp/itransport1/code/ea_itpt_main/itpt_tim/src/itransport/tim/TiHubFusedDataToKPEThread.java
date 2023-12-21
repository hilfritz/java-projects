package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: this class is used to send fused traffic data to KPE.
 * This is for KPE system</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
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
import java.util.ArrayList;
import java.util.Calendar;

import org.apache.log4j.Logger;

import ITransportKPE.TrafficData;

public class TiHubFusedDataToKPEThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubFusedDataToKPEThread.class);
	
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		new TiHubFusedDataToKPEThread().start();
	}

	public TiHubFusedDataToKPEThread() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// get link ID for KPE
		TiHubFusedDataToKPEThread.init();
		// waiting for time interval
		final int delay = TiHubConstant.getDelay(TiHubConstant.getKPEDataInterval());
		try {
			Thread.sleep(delay);
		} catch (final Exception te) {
			// te.printStackTrace();
			log.error(te);
			// TiHubCommon.getErrorLog().write("TiHubWriteCurrDBThread.run "+te.toString());
		}
		// send fused data to KPE
		while (true) {
			log.info("Thread for sending KPE fused data wakeup");
			sendToKPE();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getKPEDataInterval());
			this._currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this._endTime - this._currTime);
			} catch (final Exception te) {
				// te.printStackTrace();
				log.error(te);
				// TiHubCommon.getErrorLog().write("TiHubWriteCurrDBThread.run "+te.toString());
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
					Thread.sleep((this._endTime + TiHubConstant.getKPEDataInterval() * 60000) - this._currTime);
				} catch (final Exception te) {
					// te.printStackTrace();
					log.error(te);
					// TiHubCommon.getErrorLog().write("TiHubWriteHistTrafficData.run "+te.toString());
				}
			}
		}
	}

	/** get all the KPE link ID from i-transport operational database */
	public static void init() {
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			ps = conn.prepareStatement("SELECT LINK_ID FROM dbo.KPE_LINK UNION SELECT LINK_ID FROM dbo.MCE_LINK");
			rs = ps.executeQuery();
			synchronized (TiHubCurrTrafficInfo._KPELinks) {
				TiHubCurrTrafficInfo._KPELinks.clear();
				while (rs.next()) { // retrieve all link id for KPE
					TiHubCurrTrafficInfo._KPELinks.add(new Integer(rs.getInt(1)));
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

	/** send fused data for KPE to OIE */
	private void sendToKPE() {
		ArrayList data = new ArrayList();
		try {
			TiHubCurrTrafficInfo.getLinkDataForKPE(data);
			// inform OI Engine
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				// inform OI Engine
				try {
					if (data.size() > 0) {
						log.info("start DO_KPE_MCE_Fused_Data");
						TiHubCommonCorba.getOIEServer().DO_KPE_MCE_Fused_Data(System.currentTimeMillis(),
								(TrafficData[]) data.toArray(new TrafficData[0]));
						log.info("end DO_KPE_MCE_Fused_Data");
						// update GUI
						TiHubUserInterface.setInfoConTOITime(TiHubUserInterface.TD_OI, System.currentTimeMillis());
					} else {
						log.info("Fused data for KPE not ready");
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