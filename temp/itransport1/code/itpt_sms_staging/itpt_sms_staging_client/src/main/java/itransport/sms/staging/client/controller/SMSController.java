package itransport.sms.staging.client.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.model.SMSContent;
import itransport.sms.staging.client.request.handler.RequestSender;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.view.IListener;

public class SMSController {
	private static final Logger logger = LoggerFactory.getLogger(SMSController.class);
	private static final SMSController instance = new SMSController();

	private SMSController() {

	}

	public static SMSController getInstance() {
		return instance;
	}

	public void getAllSMS(final IListener<List<SMSContent>> iListener) {
		// TODO generate list of all SMS (sent+received) <SMSContent>
		new Thread() {
			@Override
			public void run() {

				List<SMSContent> allSMS = new ArrayList<>();
				try {
					// Code for generating a list
					// dummy data:

					for (int i = 0; i < 10; i++) {

						List<String> msgtypeList = Arrays.asList("SENT", "READ", "UNREAD");
						Random rand = new Random();
						String randomtype = msgtypeList.get(rand.nextInt(msgtypeList.size()));

						String senderNo = String.valueOf(new Random().nextInt(20000000) + 80000000);
						Date smsTimestamp = new Date(
								+946771200000L + (rand.nextInt(300) * 10000000 * i) % (70L * 365 * 24 * 60 * 60));
						String msg = i + "  UMH Work Order Blah Blah blhablablahablah Blah "
								+ " a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a a a a a aa a";

						SMSContent content = new SMSContent();
						content.setSenderNumber(senderNo);
						content.setReceiverNumber(senderNo);
						content.setReceiveDate(smsTimestamp);
						content.setMessageText(msg);
						content.setMessageType(randomtype);

						allSMS.add(content);
					}

					Thread.sleep(10);
				} catch (InterruptedException e) {
					logger.error("Unable to fetch all SMS: " + e);
					e.printStackTrace();
				}

				iListener.update(allSMS);
			}
		}.start();

	}

	public void openSMS(final SMSContent sms, final IListener<SMSContent> iListener) {
		// TODO call displaySMS(sms) in InboxWindow and update SMS as read/unread
		new Thread() {
			@Override
			public void run() {
				iListener.update(sms);
			}
		}.start();

	}

	public void sendSMS(final SMSContent sms, final IListener<String> iListener) {
		// TODO SMSController sendSMS from GUI
		new Thread() {
			@Override
			public void run() {
				String result = "";
				try {
					//String encodedMsg = URLEncoder.encode(sms.getMessageText().trim(), "UTF-8");

					String[] numbers = sms.getReceiverNumber().split(Constant.CONST_SENDING_NUMBER_DELIMITER);


					if (RequestSender.getInstance().sendMsgToServer(numbers, sms.getMessageText())) {
						result = "sent";
						logger.info("SMS sent to " + Arrays.toString(numbers));
					} else {
						result = "failed";
						logger.info("Failed to send SMS to " + Arrays.toString(numbers));
					}

				} catch (Exception e) {
					result = "exception";
					logger.error("Failed to send SMS", e);
				}

				iListener.update(result);
			}
		}.start();
	}

}
