package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.TrafficDataCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed traffic data into xml file
 */
public class TrafficDataToFileCallback implements TrafficDataCallbackInterface {
	private static Logger		log				= Logger.getLogger(TrafficDataToFileCallback.class);

	private static final String	FILENAME_FORMAT	= "TrafficData_TIMESTAMP.xml";

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			filename = FILENAME_FORMAT.replace("TIMESTAMP", FileHelper.getAppFormatCurrentDateTime());
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.TRAFFIC_DATA_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep Traffic Data files
			HousekeepUtil.housekeepTrafficDataFiles("TrafficData_", "xml");
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
