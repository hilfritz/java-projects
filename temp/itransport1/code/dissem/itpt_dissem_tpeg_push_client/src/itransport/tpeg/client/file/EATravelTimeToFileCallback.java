package itransport.tpeg.client.file;

import itransport.tpeg.client.intf.EATravelTimeCallbackInterface;
import itransport.tpeg.housekeep.HousekeepUtil;
import itransport.tpeg.util.ConfigLoader;
import itransport.tpeg.util.FileHelper;
import itransport.tpeg.util.TpegConstants;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed travel time into xml file
 */
public class EATravelTimeToFileCallback implements EATravelTimeCallbackInterface {
	private static Logger	log	= Logger.getLogger(EATravelTimeToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename) {
		onPush(inputStream, filename, true);
	}

	public void onPush(InputStream inputStream, String filename, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(ConfigLoader.getClientEATravelTimeOutputPath()),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep travel time files
			HousekeepUtil.housekeepEATravelTimeFiles(TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX,
					TpegConstants.TPEG_XML_FILE_EXTENSION);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
