package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: this call is used to generate travel time at the specified
 * intervael. This is for KPE system</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.tim.misc.TiHubTTCalculation;
import itransport.tim.utils.TiHubConstant;

import java.util.Calendar;

import org.apache.log4j.Logger;

public class TiHubTravelTimeThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubTravelTimeThread.class);
	
	private long _endTime, _currTime;

	public static void main(final String[] argv) {
		new TiHubTravelTimeThread().start();
	}

	/** deafult constructor */
	public TiHubTravelTimeThread() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// get all link ID for travle time
		TiHubTTCalculation.init();
		// sleep till the interval
		final int delay = TiHubConstant.getDelay(TiHubConstant.getTTInterval()) + TiHubConstant.getTTDelay();
		try {
			Thread.sleep(delay);
		} catch (final Exception te) {
			log.error(te);
		}
		while (true) {// calculate travel time
			log.info("start calculating KPE travel time");
			calculateTT();
			log.info("end calculating KPE travel time");
			this._endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getTTInterval()) + TiHubConstant.getTTDelay();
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

	/** calculate travel time */
	private void calculateTT() {
		try {
			if (TiHubTTCalculation._TTLinks.size() != 0) {
				TiHubTTCalculation.calculateAllTT();
			}
		} catch (final Exception e) {
			log.error(e);
		}
	}
}