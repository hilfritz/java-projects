package itransport.tpeg.housekeep;

import java.io.File;
import java.io.FilenameFilter;

/**
 * This class will try to match files that matches the following 2 conditions.
 * 1. Starting portion of filename.
 * 2. File extension.
 * 
 * @author kokkuan.ang
 * 
 */
public class MatchingFilenameFilter implements FilenameFilter {

	private String	fileNameStartWith	= null;
	private String	fileExtension		= null;

	public MatchingFilenameFilter(String fileNameStartWith, String fileExtension) {
		this.fileNameStartWith = fileNameStartWith;
		this.fileExtension = fileExtension;
	}

	@Override
	public boolean accept(File file, String filename) {

		// Return true if the filename matches the required for front and back
		if (filename.startsWith(fileNameStartWith) && filename.endsWith(fileExtension)) {
			return true;
		} else {
			return false;
		}
	}

}
