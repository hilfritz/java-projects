package itransport.tpeg.client.file;

import itransport.tpeg.client.intf.PlannedRoadworkCallbackInterface;
import itransport.tpeg.housekeep.HousekeepUtil;
import itransport.tpeg.util.ConfigLoader;
import itransport.tpeg.util.FileHelper;
import itransport.tpeg.util.TpegConstants;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

/*
 * This class will save the pushed planned roadwork into xml file
 */
public class PlannedRoadworkToFileCallback implements PlannedRoadworkCallbackInterface {
	private static Logger	log	= Logger.getLogger(PlannedRoadworkToFileCallback.class);

	@Override
	public void onPush(InputStream inputStream, String filename) {
		onPush(inputStream, filename, true);
	}

	public void onPush(InputStream inputStream, String filename, boolean closeInputStream) {
		try {
			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(ConfigLoader.getClientPlannedRoadworkOutputPath()),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep planned roadwork files
			HousekeepUtil.housekeepPlannedRoadworkFiles(TpegConstants.TPEG_PLANNED_ROADWORK_TIME_XML_FILENAME_PREFIX,
					TpegConstants.TPEG_XML_FILE_EXTENSION);
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}

}
