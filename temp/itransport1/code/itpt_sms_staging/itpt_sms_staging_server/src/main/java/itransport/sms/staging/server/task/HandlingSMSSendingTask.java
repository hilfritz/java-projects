package itransport.sms.staging.server.task;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.net.ssl.HttpsURLConnection;

import itransport.sms.staging.server.util.ConnectionStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import itransport.sms.staging.common.model.constant.SMSSendStatus;
import itransport.sms.staging.common.model.data.SMSSending;
import itransport.sms.staging.server.controller.ConfigurationController;
import itransport.sms.staging.server.dao.SMSSendingBufferRepository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

@Component
@Scope("prototype")
public class HandlingSMSSendingTask implements Runnable {
	private static final Logger logger = LoggerFactory.getLogger(HandlingSMSSendingTask.class);

	@Autowired
	private SMSSendingBufferRepository smsRepo;

	public static String moobiCastUrlStr;
	public static String itptKey;
	public static String itptName;

	private SMSSending smsObject;
	private String parentThreadUUID;
	private int maxRetry;
	private int sendSmsHttpsConnectTimeoutMs = 0;
	private int sendSmsHttpsReadTimeoutMs = 0;

	public void setSMS(SMSSending sms) {
		smsObject = sms;
	}

	@Override
	public void run() {
		String uuid = UUID.randomUUID().toString();
		try {
			String parentThreadUUID = getParentThreadUUID();
			String encodedMSG = URLEncoder.encode(smsObject.getSMS_Content(), "UTF-8");
			String encodeSender = URLEncoder.encode(ConfigurationController.getInstance().getSending_itptName(),
					"UTF-8");
			String sendingURL = ConfigurationController.getInstance().getSending_moobiCastUrlStr()
					+ ConfigurationController.getInstance().getSending_itptKey() + "?to=" + smsObject.getPhone_Number()
					+ "&from=" + encodeSender + "&message=" + encodedMSG;
			long startTime = System.currentTimeMillis();
			logger.info("Sending: " + sendingURL+" parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid);

			for(int i = 0; i <= maxRetry; ++i) {
				URL url = new URL(sendingURL);
				HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
				if (sendSmsHttpsConnectTimeoutMs !=0) {
					conn.setConnectTimeout(sendSmsHttpsConnectTimeoutMs);
				}
				if (sendSmsHttpsReadTimeoutMs != 0){
					conn.setReadTimeout(sendSmsHttpsReadTimeoutMs);
				}
				conn.setDoOutput(true);
				conn.setRequestMethod("GET");
				conn.setRequestProperty("Authorization", "Basic " + ConfigurationController.getInstance().getAuthPropStr());

				int responseCode = conn.getResponseCode();
				
				if (responseCode != 200) {
					smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.FAILED, responseCode);
					logger.warn("SMS sent failed: " + smsObject.getSMS_ID() + " HTTP response code=" + responseCode+" Phone number="+smsObject.getPhone_Number()+" parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+getBenchmarkTimingMs(startTime));
					conn.disconnect();
					continue;
				} else {
					BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
					StringBuilder responseBuilder = new StringBuilder();
					String line;
					while((line = br.readLine()) != null) {
						responseBuilder.append(line);
					}
					br.close();
					conn.disconnect();
					String response = responseBuilder.toString();
					
					Pattern p = Pattern.compile("<status>([0-9]*)</status>");
					Matcher m = p.matcher(response);
					if(m.find()) {
						String returnValue = m.group(1);
						if(!returnValue.equals("501")) {
							try {
								smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.FAILED, Integer.parseInt(returnValue));
							} catch(NumberFormatException e) {
								// returnValue is not integer. Use HTTP response code instead.
								smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.FAILED, responseCode);
							}
							logger.warn("SMS sent failed: " + smsObject.getSMS_ID() + " HTTP response code=" + conn.getResponseCode()
								+ " SMS response code=" + returnValue
								+ " SMS body=" + response
									+ " SMS Phone number=" + smsObject.getPhone_Number()
									+" parent-thread-uuid="+parentThreadUUID
									+" sms-task-uuid="+uuid
									+" "+getBenchmarkTimingMs(startTime)
							);
							continue;
						} else {
							// Succeeded
							smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.SENT, 501);
							logger.info("SMS sent successfully: " + smsObject.getSMS_ID()+ " SMS Phone number=" + smsObject.getPhone_Number() +" parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+getBenchmarkTimingMs(startTime));
							break;
						}
					}
				}
			}

		}catch (SocketTimeoutException ex) {
			smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.FAILED, ConnectionStatus.HTTP_404.getStatus());
			logger.error(Thread.currentThread().getName() + " SocketTimeoutException - when send sms request to Moobicast parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
		}catch (HttpClientErrorException ex) {
			logger.error(Thread.currentThread().getName() + " HttpClientErrorException when send sms request to MoobiCast - parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
		}catch (HttpServerErrorException ex) {
			logger.error(Thread.currentThread().getName() + " HttpServerErrorException when send sms request to MoobiCast - parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
		}catch (IOException ex) {
			logger.error(Thread.currentThread().getName() + " IOException when send sms request to MoobiCast - parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
		}catch (Exception ex) {
			logger.error(Thread.currentThread().getName() + "Exception when send sms request to MoobiCast parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
		}
	}

	private String getBenchmarkTimingMs(long startTime){
		long endTime = System.currentTimeMillis();
		return "Total-spent-time=" + (endTime-startTime) + "ms";
	}

	public String getParentThreadUUID() {
		return parentThreadUUID;
	}

	public void setParentThreadUUID(String parentThreadUUID) {
		this.parentThreadUUID = parentThreadUUID;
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
