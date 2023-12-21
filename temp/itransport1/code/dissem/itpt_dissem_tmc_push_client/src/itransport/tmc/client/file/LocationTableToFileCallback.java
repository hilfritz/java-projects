package itransport.tmc.client.file;

import itransport.tmc.client.intf.LocationTableCallbackInterface;
import itransport.tmc.housekeep.HousekeepUtil;
import itransport.tmc.util.ConfigLoader;
import itransport.tmc.util.FileHelper;
import itransport.tmc.util.TmcConstants;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed location table
 */
public class LocationTableToFileCallback implements LocationTableCallbackInterface {
	private static Logger	log	= Logger.getLogger(LocationTableToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename) {
		onPush(inputStream, filename, true);
	}

	public void onPush(InputStream inputStream, String filename, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(ConfigLoader.getClientLocationTableOutputPath()),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep location table files
			HousekeepUtil.housekeepLocationTableFiles(TmcConstants.TMC_LOCATION_TABLE_FILENAME_PREFIX,
					TmcConstants.TMC_ZIP_FILE_EXTENSION);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
