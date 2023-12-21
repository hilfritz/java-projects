package itransport.sms.staging.client.request.handler;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.dao.SendingSMSRepository;
import itransport.sms.staging.client.request.handler.RequestHandler;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.common.model.response.sms.SMSStatusResponse;

// sms sending example:
// http://localhost:8888/sendsms?tar_num=xxxxxxxx&tar_msg=test
// ping check example:
// http://localhost:8888/ping
@RestController
public class RequestHandler {
	private final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

	@Autowired
	private SendingSMSRepository smsRepo;

	@RequestMapping(value = "/sendsms", method = RequestMethod.GET)
	public String checkSMSSendingStatus(@RequestParam(value = "tar_num", required = true) String sendNum,
			@RequestParam(value = "tar_msg", required = true) String sendMsg) {
		if (logger.isDebugEnabled()) {
			logger.debug("check - Started.");
		}

		logger.info("Receive sending sms url call: " + sendNum + "|" + sendMsg);

		String responseStr = "";
		String[] sendNums = sendNum.split(Constant.CONST_SENDING_NUMBER_DELIMITER);

		try {
			if (RequestSender.getInstance().sendMsgToServer(sendNums, sendMsg)) {
				responseStr = "Sent";
				logger.info("SMS sent.");
			} else {
				responseStr = "Failed";
				logger.info("Failed to send SMS");
			}
		} catch (Exception e) {
			System.out.println("Exception while handling sending SMS request!" + e);
		}

		return responseStr;
	}

	@RequestMapping(value = "/receivesms", method = RequestMethod.GET)
	public String checkSMSReceivingStatus(@RequestParam(value = "tar_msg", required = true) String receivedMsg) {
		String responseStr = "receiveOK";

		logger.info("Received msg is: " + receivedMsg);

		String clientUrl = ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_CLIENT_URL);
		if (clientUrl != null && clientUrl.compareToIgnoreCase("") != 0) {
			logger.info("Sending msg to client - start");
			try {
				String encodedMsg = URLEncoder.encode(receivedMsg, "UTF-8");

				StringBuffer sendUrlbf = new StringBuffer(clientUrl);
				sendUrlbf.append("?message=").append(encodedMsg);

				String sendUrl = sendUrlbf.toString();

				logger.info("Sending url is: " + sendUrl);

				URL url = new URL(sendUrl);

				HttpURLConnection urlConn = (HttpURLConnection) url.openConnection();

				if (urlConn.getResponseCode() != 200) {
					logger.error("Respond code from SMS Client is: " + urlConn.getResponseCode());
				}

				logger.info("Sending msg to client - end");
			} catch (Exception e) {
				logger.error("Exception when sending msg to client!", e);
			}
		}

		return responseStr;
	}

	@RequestMapping(value = "/ping", method = RequestMethod.GET)
	public ResponseEntity<?> checkConnectionStatus() {
		logger.info("Receive connection ping request");

		String responseStr = "";
		if (RequestSender.getInstance().pingToServer()) {
			responseStr = "pingOK";
			logger.info("Link to server is healthy");
		} else {
			responseStr = "pingNotOK";
			logger.info("Link to server is NOT healthy");
		}

		SMSStatusResponse responseBody = new SMSStatusResponse();
		responseBody.setStatus(responseStr);
		responseBody.setSendTime(String.valueOf(System.currentTimeMillis()));
		ResponseEntity<SMSStatusResponse> response = new ResponseEntity<SMSStatusResponse>(responseBody, HttpStatus.OK);

		return response;
	}
}
