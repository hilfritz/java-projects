package itransport.tpeg.util;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class FileHelper {

	/**
	 * This method will generate the final file location
	 * 
	 * @param path
	 * @return
	 */
	public static String generateFileLocation(String path) {
		return ConfigLoader.getClientMainOutputPath() + path;
	}

	/**
	 * This method will save the inputStream contents into a file
	 * 
	 * @param inputStream
	 * @param filename
	 * @param path
	 * @param closeInputStream
	 * @throws IOException
	 */
	public static
			void
			saveToFile(InputStream inputStream, String filename, String path, boolean closeInputStream)
																										throws IOException {
		BufferedOutputStream outputFile = new BufferedOutputStream(new FileOutputStream(new File(path, filename)));
		byte[] buffer = new byte[1024];

		while (true) {
			int count = inputStream.read(buffer);

			// If nothing to read
			if (count == -1) {
				break;
			} else {
				// Write to file
				outputFile.write(buffer, 0, count);
			}
		}

		outputFile.flush();
		outputFile.close();

		if (closeInputStream) {
			inputStream.close();
		}
	}

}
