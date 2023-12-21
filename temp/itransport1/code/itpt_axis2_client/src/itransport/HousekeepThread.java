package itransport;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

public class HousekeepThread implements Runnable {
	private static final Logger	log	= Logger.getLogger(HousekeepThread.class);

	@Override
	public void run() {
		try {
			startHousekeep(getMatchingFiles("./xmls/", ".xml"), 1000);
			startHousekeep(getMatchingFiles("./images/", ".bmp"), 1000);
		} catch (Exception ex) {
			log.error("Housekeep fail: " + ex.getMessage(), ex);
		}
	}

	private static File[] getMatchingFiles(String location, String fileExtension) {
		return new File(location).listFiles(new MatchingFilenameFilter(fileExtension));
	}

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
