package itransport.sms.staging.client.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

import javax.net.ssl.HttpsURLConnection;

import itransport.sms.staging.client.model.ConfigKVP;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.data.User;

public class ConfigurationController {
	private static final Logger logger = LoggerFactory.getLogger(ConfigurationController.class);
	private static final Properties prop = new Properties();
	private static final ConfigurationController instance = new ConfigurationController();

	private ConfigurationController() {
		init();
		initHTTPSSetting();
	}

	public static ConfigurationController getInstance() {
		return instance;
	}

	public void init() {
		loadSystemProperties();
	}

	public void loadSystemProperties() {
		Properties sysProp = System.getProperties();

		// Determine Client Configuration Files
		String smsClientConfigFileLocation = sysProp.getProperty(Constant.CONST_KEY_CONFIG_FILE);
		if (smsClientConfigFileLocation == null) {
			smsClientConfigFileLocation = Constant.CONST_DEFAULT_CONFIG_FILE;
		}
		prop.setProperty(Constant.CONST_KEY_CONFIG_FILE, smsClientConfigFileLocation);
		loadConfigFile();
	}
	
	public void initHTTPSSetting() {
        //System.setProperty("javax.net.ssl.trustStore", "C:\\Users\\tisin\\Documents\\RP147\\Inprogress\\ITPT_SMS_SERVER.truststore");
        //System.setProperty("javax.net.ssl.trustStore", "D:\\RP147\\resources\\ITPT_SMS_SERVER.truststore");
	    
		System.setProperty("javax.net.ssl.trustStore", "../data/ITPT_SMS_SERVER.truststore");
		//System.setProperty("javax.net.ssl.trustStore", "classpath:ITPT_SMS_SERVER.truststore");
        System.setProperty("javax.net.ssl.trustStoreType", "jks");
        System.setProperty("javax.net.ssl.trustStorePassword", "S66wkZhtb7Ej15K1");
        System.setProperty("https.protocols", "TLSv1.2");
        HttpsURLConnection.setDefaultHostnameVerifier(
        		new javax.net.ssl.HostnameVerifier(){
        		    public boolean verify(String hostname,
        		            javax.net.ssl.SSLSession sslSession) {
        		    	// Self-Signed, Access by IP address.
        		    	// Therefore, always true.
        		        return true;
        		    }
        		});
	}

	public boolean loadConfigFile() {
		InputStream input = null;
		try {
			File configFile = new File(prop.getProperty(Constant.CONST_KEY_CONFIG_FILE));
			if (!configFile.exists() || !configFile.isFile()) {
				logger.warn("configFile not found: " + prop.getProperty(Constant.CONST_KEY_CONFIG_FILE));
				return false;
			}
				input = new FileInputStream(prop.getProperty(Constant.CONST_KEY_CONFIG_FILE));
			prop.load(input);
		} catch (Exception ex) {
			logger.error("Failed to load properties file [" + prop.getProperty(Constant.CONST_KEY_CONFIG_FILE) + "]",
					ex);
			return false;
		} finally {
			if (input != null) {
				try {
					input.close();
				} catch (Exception e) {
					logger.error("Failed to release resourse.", e);
				}
			}
		}
		return true;
	}

	public boolean writeConfigFile() {
		OutputStream output = null;
		try {
			Properties sysProp = System.getProperties();

			// Determine Client Configuration Files
			String smsClientConfigFileLocation = sysProp.getProperty(Constant.CONST_KEY_CONFIG_FILE);
			if (smsClientConfigFileLocation == null) {
				smsClientConfigFileLocation = Constant.CONST_DEFAULT_CONFIG_FILE;
			}
			logger.info("smsClientConfigFileLocation: " + smsClientConfigFileLocation);
			
			// make sure intermediate folder exist
			File folder = new File(new File(smsClientConfigFileLocation).getParent());
			folder.mkdirs();
			// write the properties file
			output = new FileOutputStream(smsClientConfigFileLocation);
			prop.store(output, "##--AUTO-GENERATED--## <<iTransport SMS Staging Client Configuration File>>");
		} catch (Exception io) {
			logger.error("Failed to write properties file [" + prop.getProperty(Constant.CONST_KEY_CONFIG_FILE) + "]",
					io);
			return false;
		} finally {
			if (output != null) {
				try {
					output.close();
				} catch (Exception e) {
					logger.error("Failed to release resourse.", e);
				}
			}
		}
		return true;
	}

	public void copyProperties(Properties sourceProp) {
		for (Object key : sourceProp.keySet()) {
			if (key instanceof String) {
				String strKey = (String) key;
				prop.setProperty(strKey, sourceProp.getProperty(strKey));
			}
		}
	}

	public void addProperties(String key, String value) {
		prop.setProperty(key, value);
	}

	public void addProperties(Map<String, String> propertiesMap) {
		for (Entry<String, String> entry : propertiesMap.entrySet()) {
			prop.setProperty(entry.getKey(), entry.getValue());
		}
	}

	public String getProperties(String key, String defaultValue) {
		String value = getProperties(key);
		if (value == null) {
			value = defaultValue;
		}
		return value;
	}

	public String getProperties(String key) {
		return prop.getProperty(key);
	}

	public boolean isAuthConfigExist() {
		boolean userNameConfig = prop.getProperty(Constant.CONST_KEY_ACCOUNT_USER_NAME) != null;
		boolean passwordConfig = prop.getProperty(Constant.CONST_KEY_ACCOUNT_PASSWORD) != null;
		boolean privateKeyConfig = prop.getProperty(Constant.CONST_KEY_PRIVATE_KEY_value) != null;
		return userNameConfig && passwordConfig && privateKeyConfig;
	}

	public String getClientConfigFilePath() {
		return getProperties(Constant.CONST_KEY_CONFIG_FILE, Constant.CONST_DEFAULT_CONFIG_FILE);
	}

	public void getConfigData(final IListener<List<ConfigKVP>> iListener) {
		// TODO getConfigData from CONFIGURATION table
		new Thread() {
			@Override
			public void run() {
				List<ConfigKVP> allConfig = new ArrayList<>();
				try {
				
					for (int i = 0; i < 10; i++) {

					    long offset = Timestamp.valueOf("2012-01-01 00:00:00").getTime();
					    long end = Timestamp.valueOf("2013-01-01 00:00:00").getTime();
					    long diff = end - offset + 1;
					    Timestamp logTimestamp = new Timestamp(offset + (long)(Math.random() * diff));
					    
					    ConfigKVP KVP = new ConfigKVP();
					    
					    KVP.setKey("username");
					    KVP.setValue(i + "tiffany");
					    KVP.setDescription("A Username is the name of the user! It tells you the user's name! I am a description of the username."
					    		+  " a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a" 
					    		);
					    KVP.setGroup("smsclient.config.account");
					    KVP.setReadOnly((i%2 ==0));
						
						allConfig.add(KVP);
					}

					Thread.sleep(100);
				} catch (InterruptedException e) {
					logger.error("Unable to fetch all SMS: "+ e);
					e.printStackTrace();
				}
				iListener.update(allConfig);
			}
		}.start();
	}

	public void updateProperty(final ConfigKVP property, final IListener<ConfigKVP> iListener) {
		// TODO update configuration Property in database
		new Thread() {
			@Override
			public void run() {

				try {
					logger.info("Doing something to update property!");
					Thread.sleep(10);
				} catch (InterruptedException e) {
					logger.error("Unable to fetch all SMS: " + e);
					e.printStackTrace();
				}
				iListener.update(property);
			}
		}.start();
	}

}
