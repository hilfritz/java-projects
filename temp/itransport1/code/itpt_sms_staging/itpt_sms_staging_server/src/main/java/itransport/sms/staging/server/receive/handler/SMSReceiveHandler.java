package itransport.sms.staging.server.receive.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import itransport.sms.staging.server.dao.SMSReceivingBufferRepository;
import itransport.sms.staging.server.util.Constant;

@RestController
public class SMSReceiveHandler {
	private final Logger logger = LoggerFactory.getLogger(SMSReceiveHandler.class);

	@Autowired
	private SMSReceivingBufferRepository receiveRepo;

	@RequestMapping(value = "/receiveSMS", method = RequestMethod.GET)
	public void checkSMSStatus(@RequestParam(value = "id", required = true) String receivedID,
			@RequestParam(value = "message", required = true) String receivedMSG,
			@RequestParam(value = "msisdn", required = true) String receivedNumber) {
		logger.info("Received SMS: " + receivedID + "-" + receivedNumber + "-" + receivedMSG);

		int spaceIndex = receivedMSG.indexOf(Constant.CONST_RECEIVING_KEY_DELIMITER);

		if (spaceIndex == -1) {
			logger.warn("No prefix found in receiving message: " + receivedMSG);
			receiveRepo.addSMSReceivingBuffer(receivedID, receivedNumber, null, receivedMSG);
		} else {
			String account = receivedMSG.substring(0, spaceIndex);
			receiveRepo.addSMSReceivingBuffer(receivedID, receivedNumber, account, receivedMSG);
		}
	}
}
