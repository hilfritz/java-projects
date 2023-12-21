package itpt.dissem.pub.client;

import itpt.dissem.pub.client.util.Configs;
import itpt.dissem.pub.client.util.PUBIntfConstant;
import itpt.dissem.pub.client.web.task.PUBWebserviceAccessorJob_cctv_info;
import itransport.utils.run.Runn;

import java.io.File;

import org.apache.log4j.Logger;

public class PUBInterface {
	private static Logger log = Logger.getLogger(PUBInterface.class);
	private static boolean shutdown = false;

	public static void main(String[] args) {		
		log.info("********** Starting ITPT PUB Interface **********");
		try {
			//String logConfig = System.getProperty("log4j.configuration");
			initProperties();

			initExecutionPool();

			while (!shutdown) {
				Thread.sleep(5000);
			}
		} catch (Exception e) {
			log.error("Error in PUB Interface.", e);
		} finally {
			terminate();
		}
		log.info("********** Ending ITPT PUB Interface **********");

	}

	public static boolean isShutdown() {
		return shutdown;
	}

	public static void setShutdown(boolean shutdown) {
		PUBInterface.shutdown = shutdown;
	}

	private static void initExecutionPool() {
		Runn.createInstance(Configs.getWebServiceTreadPoolSize());
	}

	private static void initProperties() {
		String configurationFile = System
				.getProperty(PUBIntfConstant.CONST_KEY_CONFIGURATION_FILE);
		if (configurationFile == null) {
			log.error("Configuration file is not specified. Please assign via JVM properties: -D"
					+ PUBIntfConstant.CONST_KEY_CONFIGURATION_FILE);
			throw new IllegalArgumentException("Missing Configuration ["
					+ PUBIntfConstant.CONST_KEY_CONFIGURATION_FILE + "]");
		}
		if (!(new File(configurationFile)).exists()) {
			log.error("Given Configuration file does not exist. -D"
					+ PUBIntfConstant.CONST_KEY_CONFIGURATION_FILE + "["
					+ configurationFile + "]");
			throw new IllegalArgumentException(
					"Configuration File does not exist! [" + configurationFile
							+ "]");
		}

		Configs.loadProperties(configurationFile);

	}
	
	private static void terminate() {
		PUBWebserviceAccessorJob_cctv_info.terminate();
	}

}
