package itransport.diss.push.client.file;

import itransport.diss.push.client.intf.ERPRateCallbackInterface;
import itransport.diss.push.housekeep.HousekeepUtil;
import itransport.diss.push.util.FileHelper;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;

public class ERPRateToFileCallback implements ERPRateCallbackInterface {
	private static Logger		log				= Logger.getLogger(ERPRateToFileCallback.class);

	private static final String	FILENAME_FORMAT	= "ERPRate_TIMESTAMP.xml";

	@Override
	public void onPush(InputStream inputStream, String filename, String username) {
		onPush(inputStream, filename, username, true);
	}

	public void onPush(InputStream inputStream, String filename, String username, boolean closeInputStream) {
		try {
			filename = FILENAME_FORMAT.replace("TIMESTAMP", FileHelper.getAppFormatCurrentDateTime());

			FileHelper.saveToFile(inputStream,
					filename,
					FileHelper.generateFileLocation(FileHelper.ERP_RATE_LOCATION),
					closeInputStream);
			log.info("Saving pushed file to: " + filename);

			// Housekeep ERPRates files
			HousekeepUtil.housekeepERPRatesFiles("ERPRate_", "xml");
		} catch (IOException e) {
			log.error("Saving pushed file failed for: " + filename, e);
		}
	}
}
