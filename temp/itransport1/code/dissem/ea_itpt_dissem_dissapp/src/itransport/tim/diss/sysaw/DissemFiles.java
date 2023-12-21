package itransport.tim.diss.sysaw;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class DissemFiles {
	private static String		propertiesFileLocation	= null;
	private static Properties	properties				= null;

	public static byte[] getPropertiesFile(String fileName) throws Exception {
		File file = new File(propertiesFileLocation);
		byte buffer[] = new byte[(int) file.length()];

		BufferedInputStream input = new BufferedInputStream(new FileInputStream(file));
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

	public static Properties getProperties() {
		return properties;
	}

	public static void setPropertiesFileLocation(String location) {
		propertiesFileLocation = location;
	}
	
	public static String getPropertiesFileLocation() {
		return propertiesFileLocation;
	}

	public static boolean reloadProperties() {
		try {
			System.out.println("Loading properties file <DissemSvr.prop>");
			FileInputStream fIPS = new FileInputStream(propertiesFileLocation);
			Properties prop = new Properties();
			prop.load(fIPS);
			fIPS.close();

			properties = prop;
			return true;
		} catch (Exception ex) {
			System.out.println("Error in reloadProperties");
			ex.printStackTrace();
			return false;
		}
	}
}
