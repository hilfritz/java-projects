package itransport.diss.push.util;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileHelper {
	public static final String	STATIC_IMAGE_LOCATION			= ConfigLoader.getClientStaticImagesOutputPath();
	public static final String	STATIC_FILES_LOCATION			= ConfigLoader.getClientStaticFilesOutputPath();
	public static final String	INCIDENTS_LOCATION				= ConfigLoader.getClientIncidentsOutputPath();
	public static final String	TRAFFIC_DATA_LOCATION			= ConfigLoader.getClientTrafficDataOutputPath();
	public static final String	TRAFFIC_DATA_SPD_LOCATION		= ConfigLoader.getClientTrafficDataSpdOutputPath();
	public static final String	TRAFFIC_DATA_TIME_LOCATION		= ConfigLoader.getClientTrafficDataTimeOutputPath();
	public static final String	TRAFFIC_DATA_VOL_LOCATION		= ConfigLoader.getClientTrafficDataVolOutputPath();
	public static final String	TRAFFIC_DATA_SPD_BAND_LOCATION	= ConfigLoader.getClientTrafficDataSpdBandOutputPath();
	public static final String	ERP_RATE_LOCATION				= ConfigLoader.getClientERPRatesOutputPath();
	public static final String	VMS_LOCATION					= ConfigLoader.getClientVMSOutputPath();
	public static final String  FG_VMS_LOCATION					= ConfigLoader.getClientFGVMSOutputPath();					//WangDa
	public static final String	TRAVEL_TIME_LOCATION			= ConfigLoader.getClientTravelTimesOutputPath();
	public static final String	ROAD_OPENING_LOCATION			= ConfigLoader.getClientRoadOpeningOutputPath();
	public static final String	PLANNED_ROAD_OPENING_LOCATION	= ConfigLoader.getClientPlannedRoadOpeningOutputPath();
	public static final String	TECHNICAL_ALARM_LOCATION		= ConfigLoader.getClientTechnicalAlarmsOutputPath();
	public static final String	PGS_LOCATION					= ConfigLoader.getClientPgsOutputPath();
	public static final String	TRAVEL_TIME_EA_LOCATION			= ConfigLoader.getClientTravelTimesEaOutputPath();

	// This stores the path of the base folder
	private static final String	baseLocation					= ConfigLoader.getClientMainOutputPath();

	/*
	 * This method will generate the final file location
	 */
	public static String generateFileLocation(String path) {
		return baseLocation + path;
	}

	/*
	 * This method will save the inputStream contents into a file
	 */
	public static
			void
			saveToFile(InputStream inputStream, String filename, String path, boolean closeInputStream)
																										throws IOException {
		BufferedOutputStream outputFile = new BufferedOutputStream(new FileOutputStream(new File(path, filename)));
		byte[] buffer = new byte[512 * 1024];

		while (true) {
			int count = inputStream.read(buffer);

			// If nothing to read
			if (count == -1) {
				break;
			} else {
				// Write to file
				outputFile.write(buffer, 0, count);
			}
		}

		outputFile.flush();
		outputFile.close();

		if (closeInputStream) {
			inputStream.close();
		}
	}

	/*
	 * This method will return current timestamp in String format
	 */
	public static String getAppFormatCurrentDateTime() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		return dateFormat.format(new Date());
	}
}
