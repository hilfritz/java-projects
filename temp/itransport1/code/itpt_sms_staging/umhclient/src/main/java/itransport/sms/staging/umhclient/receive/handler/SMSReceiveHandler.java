package itransport.sms.staging.umhclient.receive.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import itransport.sms.staging.umhclient.dao.UMHReceivingSMSRepository;

@RestController
public class SMSReceiveHandler {
	private final Logger logger = LoggerFactory.getLogger(SMSReceiveHandler.class);
	
	@Autowired
	private UMHReceivingSMSRepository UMHReceivedSMSRepo;

	@RequestMapping(value = "/receivesms", method = RequestMethod.GET)
	public void checkSMSStatus(@RequestParam(value = "message", required = true) String receivedMSG) {
		logger.info("Received SMS: " + receivedMSG);
		
		UMHReceivedSMSRepo.addUMHSMSReceivingBuffer(receivedMSG);
		
		logger.info("Saved received message to db");
	}

}
