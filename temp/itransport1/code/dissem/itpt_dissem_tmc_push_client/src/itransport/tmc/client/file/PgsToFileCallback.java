package itransport.tmc.client.file;

import itransport.tmc.client.intf.PgsCallbackInterface;
import itransport.tmc.housekeep.HousekeepUtil;
import itransport.tmc.util.ConfigLoader;
import itransport.tmc.util.FileHelper;
import itransport.tmc.util.TmcConstants;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed pgs into xml file
 */
public class PgsToFileCallback implements PgsCallbackInterface {
	private static Logger	log	= Logger.getLogger(PgsToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename) {
		onPush(inputStream, filename, true);
	}

	public void onPush(InputStream inputStream, String filename, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(ConfigLoader.getClientPgsOutputPath()),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep pgs files
			HousekeepUtil.housekeepPgsFiles(TmcConstants.TMC_PGS_XML_FILENAME_PREFIX,
					TmcConstants.TMC_XML_FILE_EXTENSION);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
