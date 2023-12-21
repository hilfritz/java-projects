package itransport.diss.push.housekeep;

import java.io.File;
import java.util.Comparator;

public class FileLastModifiedComparator implements Comparator<File> {

	@Override
	public int compare(File file1, File file2) {
		if (file1.lastModified() == file2.lastModified()) {
			return 0;
		} else if (file1.lastModified() < file2.lastModified()) {
			return -1;
		} else {
			return 1;
		}
	}

}
