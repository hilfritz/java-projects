package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.TravelTimeEaCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

public class TravelTimeEaToFileCallback implements TravelTimeEaCallbackInterface {
	private static Logger		log				= Logger.getLogger(TravelTimeEaToFileCallback.class);

	private static final String	FILENAME_FORMAT	= "TravelTimeEA_TIMESTAMP.xml";

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			filename = FILENAME_FORMAT.replace("TIMESTAMP", FileHelper.getAppFormatCurrentDateTime());

			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.TRAVEL_TIME_EA_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep EA TravelTime files
			HousekeepUtil.housekeepTravelTimesEaFiles("TravelTimeEA_", "xml");
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}
}
