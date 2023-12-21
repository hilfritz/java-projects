package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.PlannedRoadOpeningCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

public class PlannedRoadOpeningToFileCallback implements PlannedRoadOpeningCallbackInterface {
	private static Logger		log				= Logger.getLogger(PlannedRoadOpeningToFileCallback.class);

	private static final String	FILENAME_FORMAT	= "PlannedRoadOpening_TIMESTAMP.xml";

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			filename = FILENAME_FORMAT.replace("TIMESTAMP", FileHelper.getAppFormatCurrentDateTime());

			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.PLANNED_ROAD_OPENING_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep PlannedRoadOpening files
			HousekeepUtil.housekeepPlannedRoadOpeningsFiles("PlannedRoadOpening_", "xml");
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}
}
