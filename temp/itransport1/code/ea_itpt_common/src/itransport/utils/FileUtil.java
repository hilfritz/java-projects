package itransport.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class FileUtil {
	private static final Log LOG = LogFactory.getLog(FileUtil.class);

	public static byte[] getFile(String fileName) throws Exception {
		File file = new File(fileName);
		byte buffer[] = new byte[(int) file.length()];

		BufferedInputStream input = new BufferedInputStream(new FileInputStream(fileName));
		input.read(buffer, 0, buffer.length);
		input.close();

		return (buffer);

	}

	public static void saveFileToDisc(String fileName, byte[] file) throws IOException {
		// save the file to the location specified in fileName
		File theFile = new File(fileName);
		BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(theFile));
		output.write(file, 0, file.length);
		output.flush();
		output.close();

	}

}
