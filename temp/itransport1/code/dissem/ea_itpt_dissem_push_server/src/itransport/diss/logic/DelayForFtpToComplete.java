package itransport.diss.logic;

import itransport.diss.helper.DissemWsHelper;
import itransport.diss.util.ConfigReader;

import java.io.File;
import java.util.Date;

public class DelayForFtpToComplete {
	private static final long	THRESHOLD	= ConfigReader.getFtpThreshold() * 1000;

	public static void wait(String filename, Date currentDate, String username) {
		try {
			boolean fileIsReady = false;

			File file = new File(filename);

			while (!fileIsReady) {
				long currentTime = currentDate.getTime();
				long fileLastModified = file.lastModified();

				if ((currentTime - fileLastModified) >= THRESHOLD) {
					// File is ready
					fileIsReady = true;
				} else {
					LogPushServices.logDelayForFtpToComplete(file.getAbsolutePath(),
							THRESHOLD - (currentTime - fileLastModified),
							DissemWsHelper.getClientIpAddress(),
							username);
					// Sleep
					Thread.sleep(THRESHOLD - (currentTime - fileLastModified));

					// Reset the current time and File
					currentDate = new Date();
					file = new File(file.getAbsolutePath());
				}
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

}
