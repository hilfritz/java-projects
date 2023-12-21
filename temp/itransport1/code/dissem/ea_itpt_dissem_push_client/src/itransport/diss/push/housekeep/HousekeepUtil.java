package itransport.diss.push.housekeep;

import itransport.diss.push.util.ConfigLoader;
import itransport.diss.push.util.FileHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

public class HousekeepUtil {
	private static Logger	log	= Logger.getLogger(HousekeepUtil.class);

	public static void housekeepIncidentsFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.INCIDENTS_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepIncidentsMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTrafficDataFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAFFIC_DATA_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTrafficDataMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTrafficDataSpdFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAFFIC_DATA_SPD_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTrafficDataSpdMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTrafficDataSpdBandFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAFFIC_DATA_SPD_BAND_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTrafficDataSpdBandMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTrafficDataTimeFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAFFIC_DATA_TIME_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTrafficDataTimeMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTrafficDataVolFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAFFIC_DATA_VOL_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTrafficDataVolMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepERPRatesFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.ERP_RATE_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepERPRatesMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTechnicalAlarmsFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TECHNICAL_ALARM_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTechnicalAlarmsMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTravelTimesFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAVEL_TIME_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTravelTimesMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepRoadOpeningsFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.ROAD_OPENING_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepRoadOpeningsMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepPlannedRoadOpeningsFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.PLANNED_ROAD_OPENING_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepPlannedRoadOpeningMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepVMSFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.VMS_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepVMSMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}
	
	/**
	 * @author dwang
	 * @param fileNameStartWith
	 * @param fileExtension
	 */
	public static void housekeepFullGraphicVMSFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.FG_VMS_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepVMSMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepStaticFiles(String filename, int filenameCharacters) {
		try {
			String[] temp = filename.split("\\.");
			String fileNameStartWith = temp[0] + "_";
			String fileExtension = temp[1];

			startHousekeepStaticFile(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.STATIC_FILES_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepStaticFilesMaxCount(),
					filenameCharacters);
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepStaticImages(String filename) {
		try {
			String[] temp = filename.split("\\.");
			String fileNameStartWith = temp[0].substring(0, temp[0].length() - 4);
			String fileExtension = temp[1];

			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.STATIC_IMAGE_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepStaticImagesMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepPGS(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.PGS_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepPgsMaxCount());
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	public static void housekeepTravelTimesEaFiles(String fileNameStartWith, String fileExtension) {
		try {
			startHousekeep(getMatchingFiles(FileHelper.generateFileLocation(FileHelper.TRAVEL_TIME_EA_LOCATION),
					fileNameStartWith,
					fileExtension),
					ConfigLoader.getHousekeepTravelTimesEaMaxCount());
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
	
	/*
	 * This method will start to delete the old files should the number of files
	 * exceeded the maxNumberOfFiles.
	 * There are 2 static files that have similar prefix,
	 * so ignore those filenames that does not match the number of filename characters.
	 */
	private static void startHousekeepStaticFile(File[] files, int maxNumberOfFiles, int filenameCharacters) {
		List<File> tempFilesList = Arrays.asList(files);
		List<File> filesList = new ArrayList<File>();
		
		for (File file : tempFilesList) {
			if(file.getName().length() == filenameCharacters) {
				filesList.add(file);
			}
		}
		
		if (filesList.size() > maxNumberOfFiles) {
			
			
			// Sort the files by ascending order, based on last modified date
			Collections.sort(filesList, new FileLastModifiedComparator());

			int numberOfFilesToDelete = filesList.size() - maxNumberOfFiles;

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
