package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: this call is used to send travel time to OI Engine at the
 * specified interval. This is for KPE system</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.misc.TiHubTTCalculation;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.visibroker.TiHubVBJUtility;

import java.util.Calendar;

import org.apache.log4j.Logger;

import ITransportKPE.TravelTimeData;

public class TiHubTTSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubDISSTrafficSupplier.class);
	
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		new TiHubTTSupplier().start();
	}

	/** default constructor */
	public TiHubTTSupplier() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// sleep till the interval
		final int delay = TiHubConstant.getDelay(TiHubConstant.getTTInterval()) + TiHubConstant.getTTInterval() * 60
				* 1000;
		try {
			Thread.sleep(delay);
		} catch (final Exception te) {
			log.error(te);
		}
		while (true) {// send out travel time
			log.info("Thread wakeup for sending travel time");
			sendTT();
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getTTInterval());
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
					Thread.sleep((this._endTime + TiHubConstant.getTTInterval() * 60000) - this._currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			}
		}
	}

	/** send travel time to OIE */
	private void sendTT() {
		try {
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
					synchronized (TiHubTTCalculation._TravelTime) {
						if (TiHubTTCalculation._TravelTime.size() > 0) {
							log.info("start DO_Travel_Time");
							TiHubCommonCorba.getOIEServer().DO_Travel_Time(System.currentTimeMillis(),
									(TravelTimeData[]) TiHubTTCalculation._TravelTime.toArray(new TravelTimeData[0]));
							log.info("end DO_Travel_Time");
							// update GUI
							TiHubUserInterface.setInfoConTOITime(TiHubUserInterface.TT_OI, System.currentTimeMillis());
						} else {
							log.info("Travel Time not ready");
						}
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
		}
	}
}