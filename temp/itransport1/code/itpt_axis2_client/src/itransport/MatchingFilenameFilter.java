package itransport;

import java.io.File;
import java.io.FilenameFilter;

public class MatchingFilenameFilter implements FilenameFilter {

	private String	fileExtension		= null;

	public MatchingFilenameFilter(String fileExtension) {
		this.fileExtension = fileExtension;
	}

	@Override
	public boolean accept(File file, String filename) {

		// Return true if the filename matches the extension
		if (filename.endsWith(fileExtension)) {
			return true;
		} else {
			return false;
		}
	}

}
