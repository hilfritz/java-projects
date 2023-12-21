package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.IncidentCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed incidents into xml file
 */
public class IncidentToFileCallback implements IncidentCallbackInterface {
	private static Logger		log				= Logger.getLogger(IncidentToFileCallback.class);

	private static final String	FILENAME_FORMAT	= "Incident_TIMESTAMP.xml";

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			filename = FILENAME_FORMAT.replace("TIMESTAMP", FileHelper.getAppFormatCurrentDateTime());

			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.INCIDENTS_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep Incidents files
			HousekeepUtil.housekeepIncidentsFiles("Incident_", "xml");
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
