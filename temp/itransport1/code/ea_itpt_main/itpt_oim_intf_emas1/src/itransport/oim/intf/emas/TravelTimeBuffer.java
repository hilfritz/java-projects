package itransport.oim.intf.emas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.TravelTimeData;

public class TravelTimeBuffer {
	private static Logger log = Logger.getLogger(TravelTimeBuffer.class);

	private static final List<TravelTimeData> buffer = Collections.synchronizedList(new ArrayList<TravelTimeData>());
	private static boolean isBufferingTravelTime = false;

	/**
	 * Add Travel Time to buffer.<br>
	 * Will start 5 seconds buffering before sending to OIE.
	 * 
	 * @param travelTime
	 */
	public static void add(TravelTimeData travelTime) {
		buffer.add(travelTime);

		synchronized (buffer) {
			if (isBufferingTravelTime == false) {
				isBufferingTravelTime = true;

				Thread sendToOieThread = new Thread(new Runnable() {

					@Override
					public void run() {
						try {
							// Buffer up to 5 seconds of travel time
							log.debug("Start travel time buffer for 5 seconds");
							Thread.sleep(5 * 1000);
							log.debug("End travel time buffer for 5 seconds");

							// Extract from Buffer
							ArrayList<TravelTimeData> dataToSend = null;
							synchronized (buffer) {
								dataToSend = new ArrayList<TravelTimeData>(buffer);
								buffer.clear();

								isBufferingTravelTime = false;
							}

							// Send to OIE
							log.info("TravelTimeBuffer Thread, send to OIE, dataToSend.length=" + dataToSend.size());
							CorbaClientOI.EO_TravelTime_Update(dataToSend.toArray(new TravelTimeData[0]));
						} catch (Exception ex) {
							log.error("Error in sendToOieThread!", ex);
						}
					}
				});
				sendToOieThread.setDaemon(true);
				sendToOieThread.start();
			}
		}
	}

}
