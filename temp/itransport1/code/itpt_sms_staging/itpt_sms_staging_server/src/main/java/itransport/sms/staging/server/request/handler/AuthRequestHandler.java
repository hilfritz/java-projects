package itransport.sms.staging.server.request.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import itransport.sms.staging.common.model.constant.LoginStatus;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.model.httpheader.HTTPHeaderHelper;
import itransport.sms.staging.common.model.request.auth.ChangePasswordRequest;
import itransport.sms.staging.common.model.request.auth.UpdateProfileRequest;
import itransport.sms.staging.common.model.request.auth.NormalRequest;
import itransport.sms.staging.common.model.request.auth.UpdateAccountRequest;
import itransport.sms.staging.common.model.response.GeneralResponse;
import itransport.sms.staging.common.model.response.auth.LoginResponse;
import itransport.sms.staging.server.auth.AuthendicateHelper;
import itransport.sms.staging.server.auth.PublicKeyFactory;
import itransport.sms.staging.server.dao.UserRepository;

@RestController
@RequestMapping(value = "/v1/auth")
public class AuthRequestHandler {
	private final Logger logger = LoggerFactory.getLogger(AuthRequestHandler.class);
	private static final String SUCCESS_AUTH = LoginStatus.SUCCESS.toString();
	private static final String FAIL_AUTH = LoginStatus.FAILED.toString();
	private static final String BLOCK_AUTH = LoginStatus.BLOCKED.toString();

	@Autowired
	private UserRepository userRepo;

	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public ResponseEntity<?> login(@RequestBody NormalRequest requestBody) {
		if (requestBody.getUsername() == null) {
			return getLoginResponseEntity(FAIL_AUTH, "No Username provided.", HttpStatus.OK);
		}
		if (requestBody.getPassword() == null) {
			return getLoginResponseEntity(FAIL_AUTH, "No password provided.", HttpStatus.OK);
		}
		try {
			if (!userRepo.isUserExist(requestBody.getUsername())) {
				return getLoginResponseEntity(FAIL_AUTH, "Username & Password mismatch.", HttpStatus.OK);
			}
			User user = userRepo.getUserByUserName(requestBody.getUsername());

			String submittedPassword = AuthendicateHelper.getInstance()
					.toDBPassword(user, requestBody.getPassword());

			if (submittedPassword.equals(user.getPassword())) {
				if (user.isBlocked()) {
					return getLoginResponseEntity(BLOCK_AUTH, "Account is blocked.", HttpStatus.OK);
				} else {
					userRepo.updateLoginTime(requestBody.getUsername());
					return getLoginResponseEntity(SUCCESS_AUTH, "Login success.", HttpStatus.OK);
				}
			} else {
				return getLoginResponseEntity(FAIL_AUTH, "Username & Password mismatch.", HttpStatus.OK);
			}
		} catch (Exception e) {
			logger.error("Failed during authentication.", e);
			return getLoginResponseEntity(FAIL_AUTH, "Failed in internal checking.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	private ResponseEntity<LoginResponse> getLoginResponseEntity(String status, String remark, HttpStatus httpStatus) {
		LoginResponse response = new LoginResponse();
		response.setStatus(status);
		response.setRemark(remark);
		response.setTime(System.currentTimeMillis());
		return new ResponseEntity<LoginResponse>(response, httpStatus);
	}

	@RequestMapping(value = "/changePassword", method = RequestMethod.POST)
	public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest requestBody) {
		if (requestBody.getUsername() == null) {
			logger.warn("No user name provided for changing password");
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", HttpStatus.OK);
		}
		if (requestBody.getPassword() == null) {
			logger.warn("No old password provided for changing password");
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No original password provided.",
					HttpStatus.OK);
		}
		if (requestBody.getNewPassword() == null) {
			logger.warn("No new password provided for changing password");
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No new password provided.",
					HttpStatus.OK);
		}
		if (requestBody.getNewPublicKey() == null) {
			logger.warn("No new public key provided for changing password");
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No new public key provided.",
					HttpStatus.OK);
		}
		try {
			String userName = requestBody.getUsername();
			if (!userRepo.isUserExist(userName)) {
				logger.warn("Username & Password mismatch");
				return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Username & Password mismatch.",
						HttpStatus.OK);
			}
			User user = userRepo.getUserByUserName(requestBody.getUsername());
			
			PublicKeyFactory.updatePublicKey(user.getUser_Name(), requestBody.getNewPublicKey());

			String submittedPassword = AuthendicateHelper.getInstance().toDBPassword(user, requestBody.getPassword());
			String newPassword = AuthendicateHelper.getInstance().toDBPassword(user, requestBody.getNewPassword());
			String newClientPublicKey = requestBody.getNewPublicKey();
			logger.info("Still changing password.");
			if (submittedPassword.equals(user.getPassword())) {
				userRepo.updatePassword(userName, newPassword, newClientPublicKey);
				PublicKeyFactory.updatePublicKey(userName, newClientPublicKey);
				return getGeneralResponseEntity(RequestResult.SUCCESS.toString(), "Authentication Details Updated.",
						HttpStatus.OK);
			} else {
				return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Username & Password mismatch.",
						HttpStatus.OK);
			}
		} catch (Exception e) {
			logger.error("Failed during changing password.", e);
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Failed to update password.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}
	
	@RequestMapping(value = "/createAccount", method = RequestMethod.POST)
	public ResponseEntity<?> createAccount(@RequestBody UpdateAccountRequest requestBody, @RequestHeader("Authorization") String encoding) {
		String userName = requestBody.getUsername();
		String userPassword = requestBody.getPassword();
		String userIP = requestBody.getUserIP();
		int userProfileID = requestBody.getUserProfileID();
		
		if (userName == null) {
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", HttpStatus.OK);
		}
		if (userPassword == null) {
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No password provided.",
					HttpStatus.OK);
		}
		
		try {
				if (userRepo.isUserExist(userName)) {
					return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Username already exist.",
							HttpStatus.OK);
				}

				
				User requester = userRepo.getUserByUserName(requestBody.getRequester());
				
				if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, requester.getPassword(), PublicKeyFactory.getPublicKey(requester))) {
					logger.info("Pass Authentication, continue creating new account");
					
					String dbPassword = AuthendicateHelper.getInstance().toDBPassword(requester, requestBody.getPassword());
					
					logger.info("createAccount: " + userName + "-" + dbPassword + "-" + userIP + "-" + userProfileID);
					userRepo.createAccount(userName, dbPassword, userIP, userProfileID);
					
					return getGeneralResponseEntity(RequestResult.SUCCESS.toString(), "New account created.",
							HttpStatus.OK);
				} else {
					return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.",
							HttpStatus.OK);
				}
			} catch (Exception e) {
				logger.error("Failed during creating new account.", e);
				return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Failed to create new account.",
						HttpStatus.INTERNAL_SERVER_ERROR);
			}
	}
	
	@RequestMapping(value = "/deleteAccount", method = RequestMethod.POST)
	public ResponseEntity<?> deleteAccount(@RequestBody UpdateAccountRequest requestBody, @RequestHeader("Authorization") String encoding) {
		String userName = requestBody.getUsername();
		String userPassword = requestBody.getPassword();
		
		if (userName == null) {
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", HttpStatus.OK);
		}
		if (userPassword == null) {
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No password provided.",
					HttpStatus.OK);
		}
		
		try {
				if (!userRepo.isUserExist(userName)) {
					return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Username not exist.",
							HttpStatus.OK);
				}

				
				User requester = userRepo.getUserByUserName(requestBody.getRequester());
				
				if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, requester.getPassword(), PublicKeyFactory.getPublicKey(requester))) {
					logger.info("Pass Authentication, continue deleting user account: " + userName);
					
					userRepo.deleteAccount(userName);
					
					return getGeneralResponseEntity(RequestResult.SUCCESS.toString(), "User account deleted.",
							HttpStatus.OK);
				} else {
					return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.",
							HttpStatus.OK);
				}
			} catch (Exception e) {
				logger.error("Failed during creating new account.", e);
				return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Failed to delete user account.",
						HttpStatus.INTERNAL_SERVER_ERROR);
			}
	}
	
	@RequestMapping(value = "/updateProfile", method = RequestMethod.POST)
	public ResponseEntity<?> updateProfile(@RequestBody UpdateProfileRequest requestBody, @RequestHeader("Authorization") String encoding) {
		String userName = requestBody.getUsername();
		String userPassword = requestBody.getPassword();
		
		if (userName == null) {
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", HttpStatus.OK);
		}
		if (userPassword == null) {
			return getGeneralResponseEntity(RequestResult.FAILED.toString(), "No password provided.",
					HttpStatus.OK);
		}
		
		try {
				if (!userRepo.isUserExist(userName)) {
					return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Username not exist.",
							HttpStatus.OK);
				}

				
				User requester = userRepo.getUserByUserName(requestBody.getRequester());
				
				if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, requester.getPassword(), PublicKeyFactory.getPublicKey(requester))) {
					logger.info("Pass Authentication, continue updating user profile: " + userName);
					
					userRepo.updateUserProfile(userName, requestBody.getNewProfileID(), requestBody.getNewIP());
					
					return getGeneralResponseEntity(RequestResult.SUCCESS.toString(), "User profile updated.",
							HttpStatus.OK);
				} else {
					return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.",
							HttpStatus.OK);
				}
			} catch (Exception e) {
				logger.error("Failed during updating user profile.", e);
				return getGeneralResponseEntity(RequestResult.FAILED.toString(), "Failed to update user profile.",
						HttpStatus.INTERNAL_SERVER_ERROR);
			}
	}

	private ResponseEntity<GeneralResponse> getGeneralResponseEntity(String status, String remark,
			HttpStatus httpStatus) {
		GeneralResponse response = new GeneralResponse();
		response.setResult(status);
		response.setRemark(remark);
		response.setServerTime(System.currentTimeMillis());
		return new ResponseEntity<GeneralResponse>(response, httpStatus);
	}
}
