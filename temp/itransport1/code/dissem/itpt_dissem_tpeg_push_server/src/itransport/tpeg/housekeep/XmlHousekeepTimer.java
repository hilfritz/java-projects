package itransport.tpeg.housekeep;

import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

/**
 * This class will handle the housekeeping of TPEG xml files
 * 
 * @author kokkuan.ang
 * 
 */
public class XmlHousekeepTimer extends TimerTask {
	private static final Logger	log	= Logger.getLogger(XmlHousekeepTimer.class);

	/**
	 * Start the housekeeping thread for TPEG XML
	 */
	public void startHousekeepTimer() {
		Timer timer = new Timer(true);
		timer.scheduleAtFixedRate(this, TpegUtil.getTomorrowDate(), 24 * 60 * 60 * 1000);
		System.out.println();
	}

	@Override
	public void run() {
		try {
			log.info("Start housekeeping of TPEG xml files");

			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlIncidentFolder()),
					TpegConstants.TPEG_INCIDENT_XML_FILENAME_PREFIX);

			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlTechnicalAlarmFolder()),
					TpegConstants.TPEG_TECHNICAL_ALARM_XML_FILENAME_PREFIX);

			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlTrafficSpeedFolder()),
					TpegConstants.TPEG_TRAFFIC_SPEED_XML_FILENAME_PREFIX);

			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlTravelTimeFolder()),
					TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX);
			
			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlEATravelTimeFolder()),
					TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX);

			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlRoadworkFolder()),
					TpegConstants.TPEG_ROADWORK_XML_FILENAME_PREFIX);

			housekeepTpegXml(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
					TpegPushConfigs.getXmlPlannedRoadworkFolder()),
					TpegConstants.TPEG_PLANNED_ROADWORK_XML_FILENAME_PREFIX);

			log.info("End housekeeping of TPEG xml files");
		} catch (Exception ex) {
			log.error("Error when performing housekeeping of TPEG xml files!", ex);
		}
	}

	/**
	 * This method will start to itransport.tpeg.housekeep the xml files based
	 * on the filename prefix.
	 * 
	 * @param filenamePrefix
	 */
	private void housekeepTpegXml(String path, String filenamePrefix) {
		log.info("Going to Housekeep: path=" + path + ", filenamePrefix=" + filenamePrefix);
		File[] files = TpegUtil.getMatchingFiles(path, filenamePrefix, TpegConstants.TPEG_XML_FILE_EXTENSION);

		// Only process if there are files located
		if (files != null && files.length > 0) {
			List<File> filesList = Arrays.asList(files);

			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			// Files created earlier than the threshold date will be deleted
			long housekeepThreshold = TpegUtil.getEarliestHousekeepDate().getTime();

			// Remove the files
			Iterator<File> it = filesList.iterator();
			while (it.hasNext()) {
				File file = (File) it.next();

				long fileLastModifiedDate = file.lastModified();

				// If the file is created before the itransport.tpeg.housekeep
				// date and is not the last file
				if (fileLastModifiedDate < housekeepThreshold && it.hasNext()) {
					log.info("Housekeep: " + file.getName());
					file.delete();
				} else {
					// Files are sorted by ascending order, no need to process
					// the rest of the files which are after the
					// itransport.tpeg.housekeep date
					break;
				}

			}
		}
	}
}
