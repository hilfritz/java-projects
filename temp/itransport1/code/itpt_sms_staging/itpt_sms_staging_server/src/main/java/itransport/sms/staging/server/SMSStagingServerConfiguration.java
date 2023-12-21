package itransport.sms.staging.server;

import javax.net.ssl.HttpsURLConnection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.event.EventListener;

import itransport.sms.staging.server.controller.ConfigurationController;
import itransport.sms.staging.server.dao.SMSConfigRepository;
import itransport.sms.staging.server.util.Constant;
import itransport.sms.staging.server.util.ItptEncoder;

@Configuration
@PropertySource("classpath:application.properties")
public class SMSStagingServerConfiguration {
	private static final Logger logger = LoggerFactory.getLogger(SMSStagingServerConfiguration.class);

	@Autowired
	private SMSConfigRepository configRepo;
	
	@EventListener(ApplicationReadyEvent.class)
	public void initConfigAfterStartup() {
		logger.info("SMS Staging server is up, init configuration - start");
		logger.info("server-v1.jar: BuildDate: 2022-04-19 20:44:00");
		initHTTPSSetting();
		initServerParameters();
		logger.info("SMS Staging server is up, init configuration - end");
	}
	
	private void initHTTPSSetting() {
		logger.info("initHTTPSSetting() - start");
		System.setProperty("javax.net.ssl.trustStore", "../data/MOOBICAST.truststore");
		System.setProperty("javax.net.ssl.trustStoreType", "jks");
		System.setProperty("javax.net.ssl.trustStorePassword", "S66wkZhtb7Ej15K1");
		System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
		HttpsURLConnection.setDefaultHostnameVerifier(new javax.net.ssl.HostnameVerifier() {
			public boolean verify(String hostname, javax.net.ssl.SSLSession sslSession) {
				return true;
			}
		});
		logger.info("initHTTPSSetting() - end");
	}
	
	private void initServerParameters() {
		logger.info("initServerParameters() - start");
		String sending_moobiCastUrlStr = configRepo.getConfiguration(Constant.CONFIG_MOOBICAST_URL);
		String sending_itptKey = configRepo.getConfiguration(Constant.CONFIG_ITPT_KEY);
		String sending_itptName = configRepo.getConfiguration(Constant.CONFIG_ITPT_NAME);
		String sending_user_account = configRepo.getConfiguration(Constant.CONFIG_USER_ACCOUNT);
		String sending_user_password = configRepo.getConfiguration(Constant.CONFIG_USER_PASSWORD);
		String threshold_count = configRepo.getConfiguration(Constant.CONFIG_THRESHOLD_COUNT);
		String threshold_hour = configRepo.getConfiguration(Constant.CONFIG_THRESHOLD_HOUR);
		String max_retry = configRepo.getConfiguration(Constant.CONFIG_MAX_RETRY);
		String send_sms_https_connect_timeout_ms = configRepo.getConfiguration(Constant.CONFIG_SEND_SMS_HTTPS_CONNECT_TIMEOUT_MS);
		String send_sms_https_read_timeout_ms = configRepo.getConfiguration(Constant.CONFIG_SEND_SMS_HTTPS_READ_TIMEOUT_MS);


		logger.info("Getting Configuration - moobiCastUrlStr: " + sending_moobiCastUrlStr);
		logger.info("Getting Configuration - itptKey: " + sending_itptKey);
		logger.info("Getting Configuration - itptName: " + sending_itptName);
		logger.info("Getting Configuration - userAccount: " + sending_user_account);
		logger.info("Getting Configuration - userPassword: " + sending_user_password);
		logger.info("Getting Configuration - maxRetry: " + max_retry);
		logger.info("Getting Configuration - send_sms_https_connect_timeout_ms: " + send_sms_https_connect_timeout_ms);
		logger.info("Getting Configuration - send_sms_https_read_timeout_ms: " + send_sms_https_read_timeout_ms);
		
		ConfigurationController.getInstance().setSending_moobiCastUrlStr(sending_moobiCastUrlStr);
		ConfigurationController.getInstance().setSending_itptKey(sending_itptKey);
		ConfigurationController.getInstance().setSending_itptName(sending_itptName);
		ConfigurationController.getInstance().setSending_user_account(sending_user_account);
		ConfigurationController.getInstance().setThreshold_count(threshold_count);
		ConfigurationController.getInstance().setThreshold_hour(threshold_hour);
		ConfigurationController.getInstance().setMaxRetry(getMaxRetry(max_retry));
		ConfigurationController.getInstance().setSendSmsHttpsConnectTimeoutMs(getSendSmsHttpsConnectTimeout(send_sms_https_connect_timeout_ms));
		ConfigurationController.getInstance().setSendSmsHttpsReadTimeoutMs(getSendSmsHttpsReadTimeout(send_sms_https_read_timeout_ms));

		ItptEncoder encoder = new ItptEncoder();
		try {
			String decoded_password = encoder.decode(sending_user_password);
			ConfigurationController.getInstance().setSending_user_password(decoded_password);
		} catch(Exception e) {
			logger.error("Exception when getting decoded user password.", e);
		}
		
		logger.info("initServerParameters() - end");
	}

	public int getMaxRetry(String maxRetryStr){
		if (!SMSConfigRepository.isConfigurationStringEmpty(maxRetryStr)){
			return Integer.parseInt(maxRetryStr);
		}
		return Constant.DEFAULT_RETRY_INTERVAL;
	}

	public int getSendSmsHttpsConnectTimeout(String sendSmsHttpsConnectTimeout){
		if (!SMSConfigRepository.isConfigurationStringEmpty(sendSmsHttpsConnectTimeout)){
			return Integer.parseInt(sendSmsHttpsConnectTimeout);
		}
		return Constant.DEFAULT_SEND_SMS_HTTPS_CONNECT_TIMEOUT_MS;
	}
	public int getSendSmsHttpsReadTimeout(String sendSmsHttpsReadTimeout){
		if (!SMSConfigRepository.isConfigurationStringEmpty(sendSmsHttpsReadTimeout)){
			return Integer.parseInt(sendSmsHttpsReadTimeout);
		}
		return Constant.DEFAULT_SEND_SMS_HTTPS_READ_TIMEOUT_MS;
	}

}
