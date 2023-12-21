package itransport.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.log4j.Logger;

import itransport.utils.run.Sched;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Method to load Properties file
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 0.1
 */

public abstract class PropertiesUtil {

	private static Logger log = Logger.getLogger(PropertiesUtil.class);

	protected static Properties applicationProperties = null;
	private static String applicationPropertiesFilePath = null;
	private static long applicationPropertiesFileLastModified;

	/**
	 * load properties based on the absolute path passed in
	 * 
	 * @param classPath String
	 * @param props     Properties
	 * @exception Exception
	 */
	public static void initApplicationProperties(String filePath, Properties props) throws IOException {
		applicationProperties = props;
		applicationPropertiesFilePath = filePath;

		refreshApplicationProperties();
	}

	/**
	 * refresh the application properties if the properties file was updated
	 * 
	 * @return true if the properties file was refreshed, false if the properties
	 *         file was unchanged
	 * 
	 * @throws IOException
	 */
	public static boolean refreshApplicationProperties() throws IOException {

		File file = new File(applicationPropertiesFilePath);

		if (file.lastModified() != applicationPropertiesFileLastModified) {
			InputStream is = new FileInputStream(file);
			applicationProperties.clear();
			applicationProperties.load(is);
			is.close();
			applicationPropertiesFileLastModified = file.lastModified();

			Sched.getInstance().scheduleApplicationJobs(applicationProperties);

			return true;

		} else {
			return false;
		}
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			try {
				refreshApplicationProperties();
			} catch (Exception e) {
				log.error("Error refreshing properties file !!!", e);
			}
		}
	}

	public static Properties getVbrokerProperties() {

		Properties vbprops = new Properties();
		for (Object o : applicationProperties.keySet()) {
			String key = (String) o;
			if (key.startsWith("vbroker") || key.startsWith("connections.vbroker") || key.startsWith("org.omg.CORBA")) {
				vbprops.put(key, applicationProperties.get(key));
			}
		}

		if (vbprops.isEmpty()) {
			log.info("No specific visibroker properties, loading default visibrober properties...");
			try {
				InputStream inStream = PropertiesUtil.class.getResourceAsStream("/visibroker.default.properties");
				vbprops.load(inStream);
				inStream.close();
			} catch (Exception e) {
				log.error("Unable to load default visibrober properties...", e);
			}
		}
		log.info("Visibroker properties: \n" + vbprops.toString());
		return vbprops;
	}

	public static Map<String, String> getNotifyChannelTasks()
			throws ClassNotFoundException, InstantiationException, IllegalAccessException {

		Map<String, String> ret = new HashMap<String, String>();

		for (Object o : applicationProperties.keySet()) {
			String key = (String) o;
			if (key.startsWith("notify.channel.") && key.endsWith(".class")) {

				String channelName = key.split(".")[3];

				ret.put(channelName, applicationProperties.getProperty(key));
			}
		}
		return ret;
	}

	public static Properties getApplicationProperties() {
		return applicationProperties;
	}

	public static String getApplicationProperty(String key) {
		return applicationProperties.getProperty(key);
	}
}
