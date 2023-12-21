package itransport.tim;

import org.apache.log4j.Logger;

import itransport.TSTrafficMeasure;
import itransport.tim.common.TiHubCommon;

public class TiHubTSTrafficMeasureDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubTSTrafficMeasureDataThread.class);

	/** default constructor */
	public TiHubTSTrafficMeasureDataThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		while (true) {
			fusedTrafficData();
			sleepAWhile();
		}
	}

	private void fusedTrafficData() {
		// get TrafficScan traffic data from the buffer
		TSTrafficMeasure[] traffic = (TSTrafficMeasure[]) TiHubCommon.getTsTrafficMeasureList().get();

		try {
			TiHubCurrTrafficInfo.fuseTrafficScanData(traffic);
			log.info("Completed fusing TS Traffic Measure: size=" + traffic.length);
		} catch (Exception e) {
			log.error("Error in TiHubTSTrafficMeasureDataThread.fusedTrafficData", e);
		}

	}

	private void sleepAWhile() {
		try {
			Thread.sleep(50);
		} catch (Exception e) {
			log.error("Error in TiHubTSTrafficMeasureDataThread.sleepAWhile", e);
		}
	}
}