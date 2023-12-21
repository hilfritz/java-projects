package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.FullGraphicVMSCallbackInterface;
import itransport.diss.push.client.intf.VMSCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

public class FullGraphicVMSToFileCallback implements FullGraphicVMSCallbackInterface {
	private static Logger	log	= Logger.getLogger(StaticImageToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.FG_VMS_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep Static Images
			HousekeepUtil.housekeepFullGraphicVMSFiles(filename.substring(0, filename.lastIndexOf("_")), "bmp");
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}
}
