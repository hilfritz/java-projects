package itransport.sms.staging.server.controller;

import itransport.sms.staging.common.util.BinaryHelper;

public class ConfigurationController {
	private static final Object lock = new Object();
	private static volatile ConfigurationController instance;

	private String sending_moobiCastUrlStr;
	private String sending_itptKey;
	private String sending_itptName;
	private String sending_user_account;
	private String sending_user_password;
	private String threshold_count;
	private String threshold_hour;
	private int maxRetry;
	private int sendSmsHttpsConnectTimeoutMs;
	private int sendSmsHttpsReadTimeoutMs;

	public static ConfigurationController getInstance() {
		ConfigurationController temp = instance;
		if (temp == null) {
			synchronized (lock) {
				temp = instance;
				if (temp == null) {
					temp = new ConfigurationController();
					instance = temp;
				}
			}
		}
		return temp;
	}

	public String getSending_moobiCastUrlStr() {
		return sending_moobiCastUrlStr;
	}

	public void setSending_moobiCastUrlStr(String sending_moobiCastUrlStr) {
		this.sending_moobiCastUrlStr = sending_moobiCastUrlStr;
	}

	public String getSending_itptKey() {
		return sending_itptKey;
	}

	public void setSending_itptKey(String sending_itptKey) {
		this.sending_itptKey = sending_itptKey;
	}

	public String getSending_itptName() {
		return sending_itptName;
	}

	public void setSending_itptName(String sending_itptName) {
		this.sending_itptName = sending_itptName;
	}

	public String getSending_user_account() {
		return sending_user_account;
	}

	public void setSending_user_account(String sending_user_account) {
		this.sending_user_account = sending_user_account;
	}

	public void setSending_user_password(String sending_user_password) {
		this.sending_user_password = sending_user_password;
	}
	

	public String getThreshold_count() {
		return threshold_count;
	}

	public void setThreshold_count(String threshold_count) {
		this.threshold_count = threshold_count;
	}

	public String getThreshold_hour() {
		return threshold_hour;
	}

	public void setThreshold_hour(String threshold_hour) {
		this.threshold_hour = threshold_hour;
	}

	public String getAuthPropStr() {
		String authPropStr = sending_user_account + ":" + sending_user_password;
		String encodingAuth = BinaryHelper.binaryToBase64Encode(authPropStr.getBytes());
		
		return encodingAuth;
	}

	public int getMaxRetry() {
		return maxRetry;
	}

	public void setMaxRetry(int maxRetry) {
		this.maxRetry = maxRetry;
	}

	public int getSendSmsHttpsConnectTimeoutMs() {
		return sendSmsHttpsConnectTimeoutMs;
	}

	public void setSendSmsHttpsConnectTimeoutMs(int sendSmsHttpsConnectTimeoutMs) {
		this.sendSmsHttpsConnectTimeoutMs = sendSmsHttpsConnectTimeoutMs;
	}

	public int getSendSmsHttpsReadTimeoutMs() {
		return sendSmsHttpsReadTimeoutMs;
	}

	public void setSendSmsHttpsReadTimeoutMs(int sendSmsHttpsReadTimeoutMs) {
		this.sendSmsHttpsReadTimeoutMs = sendSmsHttpsReadTimeoutMs;
	}
}
