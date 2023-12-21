package itransport.sms.staging.client.util;

import java.io.File;

public class Constant {
	public static final String CONST_KEY_CONFIG_FILE = "smsclient.config.file";
	public static final String CONST_KEY_ACCOUNT_USER_NAME = "smsclient.config.account.username";
	public static final String CONST_KEY_ACCOUNT_PASSWORD = "smsclient.config.account.password";
	public static final String CONST_KEY_PRIVATE_KEY_value = "smsclient.config.security.client.privatekey.value";
	public static final String CONST_KEY_SERVER_URL = "smsclient.config.server.url";
	
	// FOR CUSTOMIZED CLIENT URL
	// LIKE UMH CLIENT TO SAVE RECEIVED MESSAGE TO DB
	public static final String CONST_KEY_CLIENT_URL = "smsclient.config.client.url";
	
	public static final String CONST_CONFIG_BASE_FOLDER = ".." + File.separator + "config";
	//public static final String CONST_CONFIG_BASE_FOLDER = "." + File.separator + "config";
	
	public static final String CONST_SMS_KEYWORD = "sms";
	public static final String CONST_LINK_KEYWORD = "link";
	public static final String CONST_PW_KEYWORD = "password";
	
	public static final String CONST_SENDING_NUMBER_DELIMITER = ",";
	
	public static final String CONST_DEFAULT_CONFIG_FILE = CONST_CONFIG_BASE_FOLDER + File.separator
			+ "smsclient.conf";
}
