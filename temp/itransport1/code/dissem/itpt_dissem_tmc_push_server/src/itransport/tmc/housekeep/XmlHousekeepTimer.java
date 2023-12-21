package itransport.tmc.housekeep;

import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

/**
 * This class will handle the housekeeping of TMC xml files
 * 
 * @author kokkuan.ang
 * 
 */
public class XmlHousekeepTimer extends TimerTask {
	private static final Logger	log	= Logger.getLogger(XmlHousekeepTimer.class);

	/**
	 * Start the housekeeping thread for TMC XML
	 */
	public void startHousekeepTimer() {
		Timer timer = new Timer(true);
		timer.scheduleAtFixedRate(this, TmcUtil.getTomorrowDate(), 24 * 60 * 60 * 1000);
		System.out.println();
	}

	@Override
	public void run() {
		try {
			log.info("Start housekeeping of TMC xml files");

			housekeepTmcXml(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
					TmcPushConfigs.getXmlIncidentFolder()),
					TmcConstants.TMC_INCIDENT_XML_FILENAME_PREFIX);

			housekeepTmcXml(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
					TmcPushConfigs.getXmlPgsFolder()),
					TmcConstants.TMC_PGS_XML_FILENAME_PREFIX);

			housekeepTmcXml(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
					TmcPushConfigs.getXmlTechnicalAlarmFolder()),
					TmcConstants.TMC_TECHNICAL_ALARM_XML_FILENAME_PREFIX);

			housekeepTmcXml(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
					TmcPushConfigs.getXmlTrafficSpeedFolder()),
					TmcConstants.TMC_TRAFFIC_SPEED_XML_FILENAME_PREFIX);

			housekeepTmcXml(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
					TmcPushConfigs.getXmlTravelTimeFolder()),
					TmcConstants.TMC_TRAVEL_TIME_XML_FILENAME_PREFIX);
			
			housekeepTmcXml(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
					TmcPushConfigs.getXmlEATravelTimeFolder()),
					TmcConstants.TMC_TRAVEL_TIME_XML_FILENAME_PREFIX);

			log.info("End housekeeping of TMC xml files");
		} catch (Exception ex) {
			log.error("Error when performing housekeeping of TMC xml files!", ex);
		}
	}

	/**
	 * This method will start to housekeep the xml files based on the filename
	 * prefix.
	 * 
	 * @param filenamePrefix
	 */
	private void housekeepTmcXml(String path, String filenamePrefix) {
		log.info("Going to Housekeep: path=" + path + ", filenamePrefix=" + filenamePrefix);
		File[] files = TmcUtil.getMatchingFiles(path, filenamePrefix, TmcConstants.TMC_XML_FILE_EXTENSION);

		// Only process if there are files located
		if (files != null && files.length > 0) {
			List<File> filesList = Arrays.asList(files);

			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			// Files created earlier than the threshold date will be deleted
			long housekeepThreshold = TmcUtil.getEarliestHousekeepDate().getTime();

			// Remove the files
			Iterator<File> it = filesList.iterator();
			while (it.hasNext()) {
				File file = (File) it.next();

				long fileLastModifiedDate = file.lastModified();

				// If the file is created before the housekeep date and is not
				// the last file
				if (fileLastModifiedDate < housekeepThreshold && it.hasNext()) {
					log.info("Housekeep: " + file.getName());
					file.delete();
				} else {
					// Files are sorted by ascending order, no need to process
					// the rest of the files which are after the housekeep date
					break;
				}

			}
		}
	}
}
