package itransport.tpeg.housekeep;

import java.io.File;
import java.util.Comparator;

/**
 * This class will compare the last modified date of file.
 * 
 * @author kokkuan.ang
 * 
 */
public class FileLastModifiedComparator implements Comparator<File> {

	@Override
	public int compare(File file1, File file2) {
		return new Long(file1.lastModified()).compareTo(new Long(file2.lastModified()));
	}

}
