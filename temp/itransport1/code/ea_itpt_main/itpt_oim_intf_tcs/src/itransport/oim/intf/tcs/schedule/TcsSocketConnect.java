package itransport.oim.intf.tcs.schedule;

import itransport.oim.intf.tcs.corba.CorbaClientOI;
import itransport.oim.intf.tcs.socket.SocketClientTCS;
import itransport.oim.intf.tcs.util.Configs;
import itransport.oim.intf.tcs.util.TcsLinkHandling;

import org.apache.log4j.Logger;

public class TcsSocketConnect implements Runnable {
	private static Logger log = Logger.getLogger(TcsSocketConnect.class);

	private static int numOfConnectionFailures = 0;

	public static void init() {
		Thread thread = new Thread(new TcsSocketConnect());
		thread.setDaemon(true);
		thread.start();
	}

	public void run() {
		while (true) {

			try {
				if (CorbaClientOI.isReady()) {
					if (!SocketClientTCS.isSocketConnected()) {
						numOfConnectionFailures++;

						if (numOfConnectionFailures > Configs
								.getTcsSocketConnectionFailureThreshold()) {
							log.warn("numOfConnectionFailures > Threshold: "
									+ numOfConnectionFailures
									+ " > "
									+ Configs
											.getTcsSocketConnectionFailureThreshold());

							TcsLinkHandling.sendTcsLinkDown();
						}

						SocketClientTCS.startClient();
					} else {
						TcsLinkHandling.sendTcsLinkUp();
						numOfConnectionFailures = 0;
					}
				}

				sleep();
			} catch (Exception ex) {
				log.error("Error in TcsSocketConnect.run", ex);
			}
		}
	}

	private void sleep() throws InterruptedException {
		Thread.sleep(Configs.getTcsSocketConnectInterval() * 1000);
	}
}
