package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: this call is used to generate EA travel time at the specified
 * interval.</p>
 * <p>Company: Steria Asia Pte Ltd</p>
 * @author ST
 * @version 1.0
 */

import itransport.tim.misc.TiHubTTCalculation;
import itransport.tim.utils.TiHubConstant;

import java.util.Calendar;

import org.apache.log4j.Logger;

public class TiHubEaTravelTimeThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubEaTravelTimeThread.class);
	
	private long endTime, currTime;

	public static void main(final String[] argv) {
		new TiHubEaTravelTimeThread().start();
	}

	/** default constructor */
	public TiHubEaTravelTimeThread() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// get all link ID for travel time
		TiHubTTCalculation.initForEa();
		// sleep till the interval

		// does EA need to add a TT delay???
		final int delay = TiHubConstant.getDelay(TiHubConstant.getEaTravelTimeInterval()) + TiHubConstant.getTTDelay();

		// without delay
		// final int delay = TiHubConstant.getDelay(TiHubConstant.getEaTravelTimeInterval());

		try {
			Thread.sleep(delay);
		} catch (final Exception te) {
			log.error(te);
		}
		while (true) {// calculate travel time
			log.info("Start calculating EA travel time");

			calculateTT();
			log.info("End calculating EA travel time");

			// does EA need to add a TT delay???
			this.endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getEaTravelTimeInterval())
					+ TiHubConstant.getTTDelay();

			// without delay
			// this.endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getEaTravelTimeInterval());

			this.currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this.endTime - this.currTime);
			} catch (final Exception te) {
				log.error(te);
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this.currTime = System.currentTimeMillis();
			if ((this.endTime - this.currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this.endTime - this.currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			} else if ((this.currTime - this.endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this.endTime + TiHubConstant.getEaTravelTimeInterval() * 60000) - this.currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			}
		}
	}

	/** Calculation of travel time by itransport */
	private void calculateTT() {

		// ST 01/10/2010: as per LTA's request (Soon Seng's email 01/10/2010), the travel time sent to dissem is the
		// travel time from EA not the one calculated by itpt

		// **** TT calculated by itpt *******
		// if (TiHubTTCalculation.eaTTLinks.size() != 0) {
		// TiHubTTCalculation.calculateEaTT();
		// }
		// ***********************************

		// TT calculated and received from EA
		TiHubTTCalculation.convertEaTTForDissem();

		// end comment

	}
}