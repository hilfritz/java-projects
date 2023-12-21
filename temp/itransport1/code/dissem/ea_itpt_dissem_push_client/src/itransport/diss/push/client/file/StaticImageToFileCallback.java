package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.StaticImageCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed static image into file
 */
public class StaticImageToFileCallback implements StaticImageCallbackInterface {
	private static Logger	log	= Logger.getLogger(StaticImageToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.STATIC_IMAGE_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep Static Images
			HousekeepUtil.housekeepStaticImages(filename);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
