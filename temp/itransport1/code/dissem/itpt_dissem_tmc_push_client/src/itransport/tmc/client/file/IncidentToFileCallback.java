package itransport.tmc.client.file;

import itransport.tmc.client.intf.IncidentCallbackInterface;
import itransport.tmc.housekeep.HousekeepUtil;
import itransport.tmc.util.ConfigLoader;
import itransport.tmc.util.FileHelper;
import itransport.tmc.util.TmcConstants;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed incident into xml file
 */
public class IncidentToFileCallback implements IncidentCallbackInterface {
	private static Logger	log	= Logger.getLogger(IncidentToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename) {
		onPush(inputStream, filename, true);
	}

	public void onPush(InputStream inputStream, String filename, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(ConfigLoader.getClientIncidentOutputPath()),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep incident files
			HousekeepUtil.housekeepIncidentFiles(TmcConstants.TMC_INCIDENT_XML_FILENAME_PREFIX,
					TmcConstants.TMC_XML_FILE_EXTENSION);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
