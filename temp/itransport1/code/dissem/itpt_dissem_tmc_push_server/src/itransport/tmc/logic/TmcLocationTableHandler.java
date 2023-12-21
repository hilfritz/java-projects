package itransport.tmc.logic;

import itransport.tmc.dataobject.FileWrapper;
import itransport.tmc.housekeep.FileLastModifiedComparator;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;

import org.apache.log4j.Logger;

public class TmcLocationTableHandler {
	private static final Logger	log	= Logger.getLogger(TmcLocationTableHandler.class);

	/**
	 * Retrieved TMC Location Table Zip file
	 * 
	 * @return
	 */
	public static FileWrapper getLocationTableZipFile() {
		return retrieveFile(TmcUtil.generateFolderPath(TmcPushConfigs.getXmlLocation(),
				TmcPushConfigs.getLocationTableFolder()),
				TmcConstants.TMC_LOCATION_TABLE_FILENAME_PREFIX,
				TmcConstants.TMC_LOCATION_TABLE_FILE_EXTENSION);
	}

	/**
	 * Retrieved the file from hard disk
	 * 
	 * @param folderPath
	 * @param filenamePrefix
	 * @param fileExtension
	 * @return
	 */
	private static FileWrapper retrieveFile(String folderPath, String filenamePrefix, String fileExtension) {
		FileWrapper fileWrapper = null;
		try {

			// Search for the latest location table file
			File latestFile = findLatestFile(folderPath, filenamePrefix, fileExtension);

			// If found
			if (latestFile != null) {

				FileDataSource dataSource = new FileDataSource(latestFile);
				DataHandler fileDataHandler = new DataHandler(dataSource);

				// Put inside wrapper which will preserve the filename
				fileWrapper = new FileWrapper();
				fileWrapper.setFile(fileDataHandler);
				fileWrapper.setFilename(dataSource.getName());
			} else {
				log.warn("Unable to locate location table: folderPath="
						+ folderPath + ", filenamePrefix=" + filenamePrefix
						+ ", fileExtension=" + fileExtension);
			}
		} catch (Exception ex) {
			log.error("Error in retrieveFile: folderPath=" + folderPath + ", filenamePrefix=" + filenamePrefix
						+ ", fileExtension=" + fileExtension, ex);
			fileWrapper = null;
		}

		return fileWrapper;
	}

	private static File findLatestFile(String folderPath, String filenamePrefix, String fileExtension) {
		File[] files = TmcUtil.getMatchingFiles(folderPath, filenamePrefix, fileExtension);

		// Only process if there are files located
		if (files != null && files.length > 0) {
			List<File> filesList = Arrays.asList(files);

			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			// Return latest file which is found at the end of the sorted list
			return filesList.get(filesList.size() - 1);
		} else {
			log.warn("Cannot find any matching location table: folderPath=" + folderPath + ", filenamePrefix="
						+ filenamePrefix + ", fileExtension=" + fileExtension);
			return null;
		}
	}
}
