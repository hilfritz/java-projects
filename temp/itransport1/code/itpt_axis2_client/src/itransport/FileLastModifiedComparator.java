package itransport;

import java.io.File;
import java.util.Comparator;

public class FileLastModifiedComparator implements Comparator<File> {

	@Override
	public int compare(File file1, File file2) {
		return (int) (file1.lastModified() - file2.lastModified());
	}

}
