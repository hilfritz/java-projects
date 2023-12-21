package itransport.tpeg.logic;

import itransport.tpeg.dataobject.FileWrapper;
import itransport.tpeg.housekeep.FileLastModifiedComparator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.zip.GZIPOutputStream;

import javax.activation.DataHandler;

import org.apache.log4j.Logger;

public class TpegXmlHandler {
	private static final Logger	log	= Logger.getLogger(TpegXmlHandler.class);

	/**
	 * Retrieved Incident TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getIncidentTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlIncidentFolder()),
				TpegConstants.TPEG_INCIDENT_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Technical Alarm TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getTechAlarmTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlTechnicalAlarmFolder()),
				TpegConstants.TPEG_TECHNICAL_ALARM_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Traffic Speed TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getTrafficSpeedTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlTrafficSpeedFolder()),
				TpegConstants.TPEG_TRAFFIC_SPEED_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Travel Time TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getTravelTimeTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlTravelTimeFolder()),
				TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}
	
	/**
	 * Retrieved EA Travel Time TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getEATravelTimeTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlEATravelTimeFolder()),
				TpegConstants.TPEG_TRAVEL_TIME_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Roadwork TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getRoadworkTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlRoadworkFolder()),
				TpegConstants.TPEG_ROADWORK_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Planned Roadwork TPEG xml file
	 * 
	 * @return
	 */
	public static FileWrapper getPlannedRoadworkTpegXml() {
		return retrieveFile(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(),
				TpegPushConfigs.getXmlPlannedRoadworkFolder()),
				TpegConstants.TPEG_PLANNED_ROADWORK_XML_FILENAME_PREFIX,
				TpegConstants.TPEG_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved the file from hard disk
	 * 
	 * @param generateFolderPath
	 * @param tpegXmlFilenamePrefix
	 * @param tpegXmlFileExtension
	 * @return
	 */
	private static FileWrapper retrieveFile(String xmlFolderPath, String tpegXmlFilenamePrefix,
											String tpegXmlFileExtension) {
		FileWrapper fileWrapper = null;
		try {

			// Search for the latest XML file
			File latestFile = findLatestFile(xmlFolderPath, tpegXmlFilenamePrefix, tpegXmlFileExtension);

			// If found
			if (latestFile != null) {
				ByteArrayOutputStream byteArrayOutputStream = TpegUtil.getNewByteArrayOutputStream();
				GZIPOutputStream outputStream = new GZIPOutputStream(byteArrayOutputStream);

				BufferedInputStream fileInputStream = new BufferedInputStream(new FileInputStream(latestFile));
				byte[] buffer = new byte[1024];
				int lengthRead = -1;

				// Read the file contents
				while ((lengthRead = fileInputStream.read(buffer)) != -1) {
					// Compress into GZip
					outputStream.write(buffer, 0, lengthRead);
				}
				outputStream.flush();
				outputStream.close();
				fileInputStream.close();

				// Prepare to send back to client
				DataHandler fileDataHandler = new DataHandler(byteArrayOutputStream.toByteArray(), "application/x-gzip");
				fileWrapper = new FileWrapper();
				fileWrapper.setFile(fileDataHandler);
				fileWrapper.setFilename(latestFile.getName());
			}
		} catch (Exception ex) {
			log.error("Error in retrieveFile: xmlFolderPath=" + xmlFolderPath + ", tpegXmlFilenamePrefix="
						+ tpegXmlFilenamePrefix + ", tpegXmlFileExtension=" + tpegXmlFileExtension, ex);
			fileWrapper = null;
		}

		return fileWrapper;
	}

	private static File findLatestFile(String xmlFolderPath, String tpegXmlFilenamePrefix, String tpegXmlFileExtension) {
		File[] files = TpegUtil.getMatchingFiles(xmlFolderPath, tpegXmlFilenamePrefix, tpegXmlFileExtension);

		// Only process if there are files located
		if (files != null && files.length > 0) {
			List<File> filesList = Arrays.asList(files);

			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			// Return latest file which is found at the end of the sorted list
			return filesList.get(filesList.size() - 1);
		} else {
			log.warn("Cannot find any matching xml: xmlFolderPath=" + xmlFolderPath + ", tpegXmlFilenamePrefix="
						+ tpegXmlFilenamePrefix + ", tpegXmlFileExtension=" + tpegXmlFileExtension);
			return null;
		}
	}

	/**
	 * Save the contents to tmp file then rename it to xml file
	 * 
	 * @param byteArrayOutputStream
	 * @param currentDate
	 * @param filePath
	 * @param filenamePrefix
	 * @throws Exception
	 */
	public static void saveToXmlFile(ByteArrayOutputStream byteArrayOutputStream, Date currentDate, String filePath,
										String filenamePrefix) throws Exception {
		// Create a tmp file first
		File file = new File(	TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(), filePath),
								TpegUtil.generateTmpFilenameWithTimeStamp(filenamePrefix,
										TpegUtil.getTimeStamp(currentDate)));

		// Write the contents to the tmp file
		BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
		byteArrayOutputStream.writeTo(out);

		out.flush();
		out.close();

		// Rename the tmp file to xml file
		File xmlFilename = new File(TpegUtil.generateFolderPath(TpegPushConfigs.getXmlLocation(), filePath),
									TpegUtil.generateXmlFilenameWithTimeStamp(filenamePrefix,
											TpegUtil.getTimeStamp(currentDate)));
		file.renameTo(xmlFilename);
	}
}
