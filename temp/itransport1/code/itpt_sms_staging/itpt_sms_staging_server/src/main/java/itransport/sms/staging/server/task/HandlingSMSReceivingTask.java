package itransport.sms.staging.server.task;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import itransport.sms.staging.common.model.constant.SMSSendStatus;
import itransport.sms.staging.common.model.data.SMSReceiving;
import itransport.sms.staging.server.dao.SMSReceivingBufferRepository;
import itransport.sms.staging.server.dao.UserRepository;
import itransport.sms.staging.server.util.Constant;

@Component
@Scope("prototype")
public class HandlingSMSReceivingTask implements Runnable {
	private static final Logger logger = LoggerFactory.getLogger(HandlingSMSReceivingTask.class);

	@Autowired
	private SMSReceivingBufferRepository smsRepo;

	@Autowired
	private UserRepository userRepo;

	private SMSReceiving smsObject;

	public void setSMS(SMSReceiving sms) {
		smsObject = sms;
	}

	@Override
	public void run() {
		String userIP = userRepo.getUserReceivingIPByUserID(smsObject.getTo_User_ID());

		int spaceIndex = smsObject.getSMS_Content().indexOf(Constant.CONST_RECEIVING_KEY_DELIMITER);
		String plainMSG = smsObject.getSMS_Content().substring(spaceIndex + 1);

		if (userIP != null) {
			try {
				String encodedMsg = URLEncoder.encode(plainMSG, "UTF-8");
				StringBuffer sendUrlbf = new StringBuffer("http://");
				sendUrlbf.append(userIP);
				sendUrlbf.append("/receivesms");
				sendUrlbf.append("?tar_msg=").append(encodedMsg);

				String sendUrl = sendUrlbf.toString();

				logger.info("Sending: " + sendUrl.toString());

				URL url = new URL(sendUrl);
				HttpURLConnection conn = (HttpURLConnection) url.openConnection();

				int responseCode = conn.getResponseCode();

				if (responseCode == 200) {
					smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.SENT);
					logger.info("SMS sent successfully: " + smsObject.getSMS_ID());
				} else {
					smsRepo.updateSendingStatus(smsObject.getSMS_ID(), SMSSendStatus.FAILED);
					logger.warn("SMS sent failed: " + smsObject.getSMS_ID());
				}
			} catch (Exception ex) {
				logger.error("Error when sening received message to Client", ex);
			}
		} else {
			logger.error("No Receiving IP found!");
		}
	}

}
