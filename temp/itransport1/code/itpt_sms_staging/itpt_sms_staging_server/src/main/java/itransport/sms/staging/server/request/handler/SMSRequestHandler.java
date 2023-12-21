package itransport.sms.staging.server.request.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.model.httpheader.HTTPHeaderHelper;
import itransport.sms.staging.common.model.request.sms.SendSMSRequest;
import itransport.sms.staging.common.model.response.SMSSendingResponse;
import itransport.sms.staging.common.model.response.sms.SMSStatusResponse;
import itransport.sms.staging.server.auth.PublicKeyFactory;
import itransport.sms.staging.server.dao.SMSSendingBufferRepository;
import itransport.sms.staging.server.dao.UserRepository;

@RestController
@RequestMapping(value = "/v1/SMSRequest")
public class SMSRequestHandler {
	private final Logger logger = LoggerFactory.getLogger(SMSRequestHandler.class);

	private static final String SUCCESS_SEND = RequestResult.SUCCESS.toString();
	private static final String FAIL_SEND = RequestResult.FAILED.toString();
	private static final String PROHIBIT_SEND = RequestResult.PROHIBITED.toString();
	private static final String UNAUTH_SEND = RequestResult.UNAUTHORISED.toString();

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private SMSSendingBufferRepository smsRepo;

	@RequestMapping(value = "/send", method = RequestMethod.POST)
	public ResponseEntity<?> send(@RequestBody SendSMSRequest requestBody,
			@RequestHeader("Authorization") String encoding) {
		logger.info("send - POST : RequestBody=" + requestBody);

		if (requestBody.getSender() == null) {
			logger.warn("No user name provided for sening SMS");
			return getSMSSendingResponseEntity(PROHIBIT_SEND, "No Username provided.", HttpStatus.OK);
		}
		if (requestBody.getContent() == null) {
			logger.warn("SMS content is null");
			return getSMSSendingResponseEntity(PROHIBIT_SEND, "No sms content provided.", HttpStatus.OK);
		}
		//Check if message is empty by removing newlines (beginning and end) from content
		if (requestBody.getContent()!= null && (requestBody.getContent().trim()).isEmpty()) {
			logger.warn("SMS content is empty after trim");
			return getSMSSendingResponseEntity(PROHIBIT_SEND, "No sms content provided - after trim.", HttpStatus.OK);
		}
		if (isSMSNumberValid(requestBody.getNumber())) {
			User user = userRepo.getUserByUserName(requestBody.getSender());
			try {
				if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, user.getPassword(),
						PublicKeyFactory.getPublicKey(user))) {
					String sender = requestBody.getSender();
					String message = requestBody.getContent().trim();
					
					try {
						for (String number : requestBody.getNumber()) {
							smsRepo.addSMSSendingRequest(sender, number, message);
						}
					} catch (Exception e) {
						logger.error("Exception when saving sending request into DB.", e);
						return getSMSSendingResponseEntity(FAIL_SEND, "SMS sent.", HttpStatus.OK);
					}
					
					return getSMSSendingResponseEntity(SUCCESS_SEND, "SMS sent.", HttpStatus.OK);
				} else {
					logger.warn("Authentication failed for sending SMS.");
					return getSMSSendingResponseEntity(UNAUTH_SEND, "Authentication failed.", HttpStatus.OK);
				}
			} catch (Exception e) {
				logger.error("Exception when sending SMS to MoobiCast");
				return getSMSSendingResponseEntity(RequestResult.FAILED.toString(), "Failed to send SMS.",
						HttpStatus.INTERNAL_SERVER_ERROR);
			}

		} else {
			logger.warn("Not valid contact number: " + requestBody.getNumber());
			return getSMSSendingResponseEntity(PROHIBIT_SEND, "Contact number is not valid.", HttpStatus.OK);
		}
	}

	@RequestMapping(value = "/ping/{userId}", method = RequestMethod.GET)
	public ResponseEntity<?> checkSMSStatus(@PathVariable String userId) {
		if (logger.isDebugEnabled()) {
			logger.debug("ping - Started.");
		}

		logger.info("ping check - GET : userId=" + userId);
		SMSStatusResponse responseBody = new SMSStatusResponse();
		responseBody.setStatus("pingOK");
		responseBody.setSendTime(String.valueOf(System.currentTimeMillis()));
		ResponseEntity<SMSStatusResponse> response = new ResponseEntity<SMSStatusResponse>(responseBody, HttpStatus.OK);

		if (logger.isDebugEnabled()) {
			logger.debug("send - Ended.");
		}
		return response;
	}

	private ResponseEntity<SMSSendingResponse> getSMSSendingResponseEntity(String status, String remark,
			HttpStatus httpStatus) {
		SMSSendingResponse response = new SMSSendingResponse();
		response.setResult(status);
		response.setRemark(remark);
		response.setServerTime(System.currentTimeMillis());
		response.setSendTime(System.currentTimeMillis());
		return new ResponseEntity<SMSSendingResponse>(response, httpStatus);
	}

	private boolean isSMSNumberValid(String[] numbers) {
		for (String number : numbers) {
			boolean isTenDigits = number.length() == 10 && isStringPhoneNumber(number);
			boolean isTenDigitsSGNumber = number.substring(0, 2).equals("65");
			boolean isTenDigitsHandPhoneNumber = number.substring(2, 3).equals("9") || number.substring(2, 3).equals("8");

			boolean isEightDigits = number.length() == 8 && isStringPhoneNumber(number);
			boolean isEightDigitsHandPhoneNumber = number.substring(0, 1).equals("9") || number.substring(0, 1).equals("8");
			
			boolean isValiedNumber = (isTenDigits && isTenDigitsSGNumber && isTenDigitsHandPhoneNumber) || (isEightDigits && isEightDigitsHandPhoneNumber);
			
			if (!isValiedNumber) {
				return false;
			}
		}
		
		return true;
	}

	private boolean isStringPhoneNumber(String number) {
		try {
			Long.valueOf(number);
		} catch (Exception e) {
			return false;
		}

		return true;
	}
}
