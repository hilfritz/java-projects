package itransport.tpeg.client.file;

import itransport.tpeg.client.intf.RoadworkCallbackInterface;
import itransport.tpeg.housekeep.HousekeepUtil;
import itransport.tpeg.util.ConfigLoader;
import itransport.tpeg.util.FileHelper;
import itransport.tpeg.util.TpegConstants;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed roadwork into xml file
 */
public class RoadworkToFileCallback implements RoadworkCallbackInterface {
	private static Logger	log	= Logger.getLogger(RoadworkToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename) {
		onPush(inputStream, filename, true);
	}

	public void onPush(InputStream inputStream, String filename, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(ConfigLoader.getClientRoadworkOutputPath()),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep roadwork files
			HousekeepUtil.housekeepRoadworkFiles(TpegConstants.TPEG_ROADWORK_XML_FILENAME_PREFIX,
					TpegConstants.TPEG_XML_FILE_EXTENSION);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
