package itransport.sms.staging.client.request.handler;

import java.io.OutputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.net.ssl.HttpsURLConnection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.util.PrivateKeyProvider;
import itransport.sms.staging.common.model.constant.RequestAction;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.httpheader.HTTPHeaderHelper;
import itransport.sms.staging.common.model.request.sms.SendSMSRequest;
import itransport.sms.staging.common.model.response.SMSSendingResponse;

public class RequestSender {
	private final Logger logger = LoggerFactory.getLogger(RequestSender.class);

	private static RequestSender instance = null;
	private String num;
	private String msg;
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	public RequestSender() {
		super();
	}

	public static RequestSender getInstance() {
		if (instance == null) {
			instance = new RequestSender();
		}
		return instance;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public boolean sendMsgToServer(String[] number, String message) {
		logger.info("Sending msg to Server - start" );
		boolean result = true;

		try {
			ObjectMapper mapper = new ObjectMapper();

			Date now = new Date();

			String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
					ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
					RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));

			SendSMSRequest requestBody = new SendSMSRequest();
			requestBody.setNumber(number);
			requestBody.setContent(message);
			requestBody.setSender(
					ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));

			URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)
					+ "/SMSRequest/send");
			HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Type", "application/json");
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Authorization", authPropStr);

			OutputStream os = conn.getOutputStream();
			os.write(mapper.writeValueAsBytes(requestBody));
			os.flush();

			SMSSendingResponse response = (SMSSendingResponse) mapper.readValue(conn.getInputStream(),
					SMSSendingResponse.class);

			if (conn.getResponseCode() != 200) {
				logger.warn("Failed : HTTP error code : " + conn.getResponseCode());
				result = false;
			} else {
				logger.info("SMS was sent successfully");
			}

			if (response.getResult().compareToIgnoreCase(RequestResult.SUCCESS.toString()) != 0) {
				logger.warn("Failed : server responds that failed to send:" + response.getRemark());
				result = false;
			}

			conn.disconnect();
		} catch (Exception ex) {
			logger.error("Exception when send sms request to Server", ex);
			result = false;
		}

		logger.info("Sending msg to Server - end");

		return result;
	}

	public boolean pingToServer() {
		logger.info("Ping to Server - start");

		try {
			URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)
					+ "/SMSRequest/ping/"
					+ ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
			HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
			conn.setDoOutput(true);
			conn.setRequestMethod("GET");

			if (conn.getResponseCode() != 200) {
				logger.error("Failed : HTTP error code : " + conn.getResponseCode());
				return false;
			}

			conn.disconnect();
		} catch (Exception ex) {
			logger.error("Exception when ping to Server", ex);
			return false;
		}

		logger.info("Ping to Server - end");

		return true;
	}
}
