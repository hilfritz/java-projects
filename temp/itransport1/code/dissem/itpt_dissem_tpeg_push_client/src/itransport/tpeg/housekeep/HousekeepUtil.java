package itransport.tpeg.housekeep;

import itransport.tpeg.util.ConfigLoader;
import itransport.tpeg.util.FileHelper;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

public class HousekeepUtil {
	private static Logger	log	= Logger.getLogger(HousekeepUtil.class);

	public static void housekeepIncidentFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientIncidentOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepIncidentMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTrafficSpeedFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientTrafficSpeedOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTrafficSpeedMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTechnicalAlarmFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientTechnicalAlarmOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTechnicalAlarmMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTravelTimeFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientTravelTimeOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTravelTimeMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}
	
	public static void housekeepEATravelTimeFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientEATravelTimeOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepEATravelTimeMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepRoadworkFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientRoadworkOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepRoadworkMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepPlannedRoadworkFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(ConfigLoader.getClientPlannedRoadworkOutputPath()),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepPlannedRoadworkMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	/*
	 * This method will retrieved the files that matches the input conditions
	 */
	private static File[] getMatchingFiles(String location, String fileNameStartWith, String fileExtension) {
		return new File(location).listFiles(new MatchingFilenameFilter(fileNameStartWith, fileExtension));
	}

	/*
	 * This method will start to delete the old files should the number of files
	 * exceeded the maxNumberOfFiles.
	 */
	private static void startHousekeep(File[] files, int maxNumberOfFiles) {
		if (files.length > maxNumberOfFiles) {
			List<File> filesList = Arrays.asList(files);

			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			int numberOfFilesToDelete = files.length - maxNumberOfFiles;

			// Remove the files
			Iterator<File> it = filesList.iterator();
			while (it.hasNext() && numberOfFilesToDelete > 0) {
				File file = (File) it.next();
				log.info("Housekeep: " + file.getName());
				file.delete();
				numberOfFilesToDelete--;
			}

		} else {
			// This is no need to perform any housekeep if within the max number
			// of files allowed
		}
	}

}
