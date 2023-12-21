package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.StaticFileCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

public class StaticFileToFileCallback implements StaticFileCallbackInterface {
	private static Logger	log	= Logger.getLogger(StaticFileToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		String generatedFilename = null;
		try {
			generatedFilename = filename.replace(".", "_" + FileHelper.getAppFormatCurrentDateTime() + ".");
			FileHelper.saveToFile(inputStream,
					generatedFilename,
					FileHelper.generateFileLocation(FileHelper.STATIC_FILES_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + generatedFilename);

			// Housekeep Static files
			HousekeepUtil.housekeepStaticFiles(filename, generatedFilename.length());
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + generatedFilename != null ? generatedFilename : filename, e);
		}
	}

}
