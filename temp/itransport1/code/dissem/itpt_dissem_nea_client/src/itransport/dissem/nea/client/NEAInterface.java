package itransport.dissem.nea.client;

import java.io.File;

import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.utils.run.Runn;

import org.apache.log4j.Logger;

public class NEAInterface {
	private static Logger log = Logger.getLogger(NEAInterface.class);
	
	private static boolean shutdown = false;
	
	public static void main(String[] args) {
		log.info("********** Starting ITPT NEA Interface **********");
		try {
			initProperties();

			initExecutionPool(); 
			
			while(!shutdown){
				Thread.sleep(5000);
			}
		} catch (Exception e) {
			log.error("Error in NEA Interface.", e);
		}
		log.info("********** Ending ITPT NEA Interface **********");
	}

	public static boolean isShutdown() {
		return shutdown;
	}

	public static void setShutdown(boolean shutdown) {
		NEAInterface.shutdown = shutdown;
	}

	private static void initExecutionPool() {
		Runn.createInstance(Configs.getTreadPoolSize());
	}

	private static void initProperties() {
		String configurationFile = System
				.getProperty(NEAIntfConstant.CONST_KEY_CONFIGURATION_FILE);
		if (configurationFile == null) {
			log.error("Configuration file is not specified. Please assign via JVM properties: -D"
					+ NEAIntfConstant.CONST_KEY_CONFIGURATION_FILE);
			throw new IllegalArgumentException("Missing Configuration ["
					+ NEAIntfConstant.CONST_KEY_CONFIGURATION_FILE + "]");
		}
		if (!(new File(configurationFile)).exists()) {
			log.error("Given Configuration file does not exist. -D"
					+ NEAIntfConstant.CONST_KEY_CONFIGURATION_FILE + "["
					+ configurationFile + "]");
			throw new IllegalArgumentException(
					"Configuration File does not exist! [" + configurationFile
							+ "]");
		}
		Configs.loadProperties(configurationFile);
	}
}
