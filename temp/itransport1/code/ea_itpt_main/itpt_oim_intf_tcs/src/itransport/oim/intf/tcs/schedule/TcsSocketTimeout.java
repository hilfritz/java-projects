package itransport.oim.intf.tcs.schedule;

import itransport.oim.intf.tcs.socket.SocketClientTCS;
import itransport.oim.intf.tcs.util.Configs;

import java.util.Date;

import org.apache.log4j.Logger;

public class TcsSocketTimeout implements Runnable {
	private static Logger log = Logger.getLogger(TcsSocketTimeout.class);

	private static Date lastReceivedDate = null;

	public static void init() {
		Thread thread = new Thread(new TcsSocketTimeout());
		thread.setDaemon(true);
		thread.start();
	}

	public static void onSocketReceived() {
		synchronized (TcsSocketTimeout.class) {
			lastReceivedDate = new Date();
		}
	}

	public static void reset() {
		synchronized (TcsSocketTimeout.class) {
			lastReceivedDate = null;
		}
	}

	public void run() {

		while (true) {

			try {
				log.debug("Check TCS Socket Timeout");

				synchronized (TcsSocketTimeout.class) {
					if (lastReceivedDate != null) {
						if ((System.currentTimeMillis() - lastReceivedDate
								.getTime()) > Configs.getTcsSocketTimeout()) {
							log.warn("Timeout for TCS socket, lastReceivedDate="
									+ lastReceivedDate);
							SocketClientTCS.endClient();

							reset();
						}
					}
				}

				sleepOneSecond();

			} catch (Exception ex) {
				log.error("Error in TcsSocketTimeout.run", ex);
			}
		}
	}

	private void sleepOneSecond() throws InterruptedException {
		Thread.sleep(Configs.getTcsSocketTimeoutInterval() * 1000);
	}

}
