package itransport.oim.oie.intf.emas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.util.Configs;

public class EMAS_PMCS_Measure_Buffer {
	private static Logger log = Logger.getLogger(EMAS_PMCS_Measure_Buffer.class);
	private static boolean isBufferingPmcsMeasure = false;
	private static final List<String> buffer = Collections.synchronizedList(new ArrayList<String>());
	private static Date latestDetectedDate = null;

	private static boolean isBufferingInterrupted = false;

	public synchronized static void add(String eqtID) {
		if (isBufferingPmcsMeasure) {
			interruptBuffering();
			latestDetectedDate = new Date();
			buffer.add(eqtID);
		} else {
			resetBuffering();
			startBufferingPmcsMeasure();
			latestDetectedDate = new Date();
			buffer.add(eqtID);

			Thread thread = new Thread(new EMAS_PMCS_Measure_Idle_Thread());
			thread.setDaemon(true);
			thread.start();
		}
	}

	private synchronized static List<String> emptyBuffer() {
		ArrayList<String> result = new ArrayList<String>();
		result.addAll(buffer);
		buffer.clear();
		stopBufferingPmcsMeasure();

		return result;
	}

	private synchronized static void interruptBuffering() {
		isBufferingInterrupted = true;
	}

	private synchronized static void resetBuffering() {
		isBufferingInterrupted = false;
	}

	private synchronized static void startBufferingPmcsMeasure() {
		isBufferingPmcsMeasure = true;
	}

	private synchronized static void stopBufferingPmcsMeasure() {
		isBufferingPmcsMeasure = false;
	}

	private synchronized static Date getLatestDetectedDate() {
		return latestDetectedDate;
	}

	private static class EMAS_PMCS_Measure_Idle_Thread implements Runnable {

		@Override
		public void run() {
			try {
				while (true) {
					long numSecondsToSleep = (Configs.getEmasPmcsMeasureIdleThreshold() * 1000)
							- (System.currentTimeMillis() - getLatestDetectedDate().getTime());
					if (numSecondsToSleep < 0) {
						numSecondsToSleep = 0;
					}
					log.info("Sleep for " + numSecondsToSleep);
					Thread.sleep(numSecondsToSleep);

					if (!isBufferingInterrupted) {
						break;
					} else {
						resetBuffering();
						log.info("Still need to buffer PMCS Measure");
					}
				}

				List<String> result = emptyBuffer();
				log.info("Empty EMAS Measure Buffer to Event Channel, size=" + result.size());
				CorbaEventChannel.sendPMCS(result.toArray(new String[0]));
			} catch (Exception ex) {
				log.error("Error in EMAS_PMCS_Measure_Idle_Thread", ex);
				stopBufferingPmcsMeasure();
			}
		}
	}
}
