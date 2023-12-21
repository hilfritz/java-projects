package itransport.diss.logic;

import itransport.diss.helper.DissemWsHelper;
import itransport.diss.util.ConfigReader;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

public class StaticImagesPush implements Runnable {
	private static Logger							log						= Logger.getLogger(StaticImagesPush.class);

	// Interval to push the static images, in seconds
	private static int								pushInterval			= ConfigReader.getStaticImagesPushInterval();

	private static final HashMap<String, String>	lastPushImageFilenames	= new HashMap<String, String>();

	/*
	 * This method will trigger the scheduled interval in a separate thread
	 */
	public void startScheduledPush() {
		pushInterval = ConfigReader.getStaticImagesPushInterval();
		Thread temp = new Thread(this);
		temp.setDaemon(true);
		temp.start();
	}

	public void run() {

		while (!Thread.interrupted()) {
			try {
				// Sleep for 1 min before pushing the static images
				Thread.sleep(pushInterval * 1000);
				pushStaticImages();
			} catch (Exception ex) {
				log.error("Exception occurs in Static Images Push: " + ex.getMessage(), ex);
			}
		}
	}

	private void pushStaticImages() throws Exception {
		HashMap<String, String> latestImageFilenames = DissemWsHelper.getLatestImageFilenames();

		Iterator<Entry<String, String>> it = latestImageFilenames.entrySet().iterator();
		while (it.hasNext()) {
			Entry<String, String> record = it.next();
			String imageId = record.getKey();
			String latestImageFilename = record.getValue();
			
			String lastPushImageFilename = lastPushImageFilenames.get(imageId);

			// If we have not push the same image file before
			if (!latestImageFilename.equals(lastPushImageFilename)) {
				PushData.pushData("IMAGE_" + imageId);
				lastPushImageFilenames.put(imageId, latestImageFilename);
			}
		}
	}
}
