package itransport.tmc.logic;

import itransport.tmc.dataobject.FileWrapper;
import itransport.tmc.housekeep.FileLastModifiedComparator;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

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

public class TmcXmlHandler {
	private static final Logger	log	= Logger.getLogger(TmcXmlHandler.class);

	/**
	 * Retrieved Incident TMC xml file
	 * 
	 * @return
	 */
	public static FileWrapper getIncidentTmcXml() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getXmlIncidentFolder()),
				TmcConstants.TMC_INCIDENT_XML_FILENAME_PREFIX,
				TmcConstants.TMC_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved PGS TMC xml file
	 * 
	 * @return
	 */
	public static FileWrapper getPgsTmcXml() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getXmlPgsFolder()),
				TmcConstants.TMC_PGS_XML_FILENAME_PREFIX,
				TmcConstants.TMC_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Technical Alarm TMC xml file
	 * 
	 * @return
	 */
	public static FileWrapper getTechAlarmTmcXml() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getXmlTechnicalAlarmFolder()),
				TmcConstants.TMC_TECHNICAL_ALARM_XML_FILENAME_PREFIX,
				TmcConstants.TMC_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Traffic Speed TMC xml file
	 * 
	 * @return
	 */
	public static FileWrapper getTrafficSpeedTmcXml() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getXmlTrafficSpeedFolder()),
				TmcConstants.TMC_TRAFFIC_SPEED_XML_FILENAME_PREFIX,
				TmcConstants.TMC_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved Travel Time TMC xml file
	 * 
	 * @return
	 */
	public static FileWrapper getTravelTimeTmcXml() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getXmlTravelTimeFolder()),
				TmcConstants.TMC_TRAVEL_TIME_XML_FILENAME_PREFIX,
				TmcConstants.TMC_XML_FILE_EXTENSION);
	}
	
	/**
	 * Retrieved EA Travel Time TMC xml file
	 * 
	 * @return
	 */
	public static FileWrapper getEATravelTimeTmcXml() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getXmlEATravelTimeFolder()),
				TmcConstants.TMC_TRAVEL_TIME_XML_FILENAME_PREFIX,
				TmcConstants.TMC_XML_FILE_EXTENSION);
	}

	/**
	 * Retrieved the file from hard disk
	 * 
	 * @param generateFolderPath
	 * @param tmcXmlFilenamePrefix
	 * @param tmcXmlFileExtension
	 * @return
	 */
	private static FileWrapper retrieveFile(String xmlFolderPath, String tmcXmlFilenamePrefix,
											String tmcXmlFileExtension) {
		FileWrapper fileWrapper = null;
		try {

			// Search for the latest XML file
			File latestFile = findLatestFile(xmlFolderPath, tmcXmlFilenamePrefix, tmcXmlFileExtension);

			// If found
			if (latestFile != null) {
				ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();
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
			log.error("Error in retrieveFile: xmlFolderPath=" + xmlFolderPath + ", tmcXmlFilenamePrefix="
						+ tmcXmlFilenamePrefix + ", tmcXmlFileExtension=" + tmcXmlFileExtension, ex);
			fileWrapper = null;
		}

		return fileWrapper;
	}

	private static File findLatestFile(String xmlFolderPath, String tmcXmlFilenamePrefix, String tmcXmlFileExtension) {
		File[] files = TmcUtil.getMatchingFiles(xmlFolderPath, tmcXmlFilenamePrefix, tmcXmlFileExtension);

		// Only process if there are files located
		if (files != null && files.length > 0) {
			List<File> filesList = Arrays.asList(files);

			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			// Return latest file which is found at the end of the sorted list
			return filesList.get(filesList.size() - 1);
		} else {
			log.warn("Cannot find any matching xml: xmlFolderPath=" + xmlFolderPath + ", tmcXmlFilenamePrefix="
						+ tmcXmlFilenamePrefix + ", tmcXmlFileExtension=" + tmcXmlFileExtension);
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
		File file = new File(	TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(), filePath),
								TmcUtil.generateTmpFilenameWithTimeStamp(filenamePrefix,
										TmcUtil.getTimeStamp(currentDate)));

		// Write the contents to the tmp file
		BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
		byteArrayOutputStream.writeTo(out);

		out.flush();
		out.close();

		// Rename the tmp file to xml file
		File xmlFilename = new File(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(), filePath),
									TmcUtil.generateXmlFilenameWithTimeStamp(filenamePrefix,
											TmcUtil.getTimeStamp(currentDate)));
		file.renameTo(xmlFilename);
	}
}
