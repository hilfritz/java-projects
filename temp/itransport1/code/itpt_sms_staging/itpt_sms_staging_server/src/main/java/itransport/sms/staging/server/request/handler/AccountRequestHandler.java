package itransport.sms.staging.server.request.handler;

import java.util.ArrayList;
import java.util.List;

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
import itransport.sms.staging.common.model.data.UserProfile;
import itransport.sms.staging.common.model.httpheader.HTTPHeaderHelper;
import itransport.sms.staging.common.model.request.auth.NormalRequest;
import itransport.sms.staging.common.model.response.ProfileDetailResponse;
import itransport.sms.staging.common.model.response.UserDetailResponse;
import itransport.sms.staging.server.auth.PublicKeyFactory;
import itransport.sms.staging.server.dao.UserRepository;

@RestController
@RequestMapping(value = "/v1/account")
public class AccountRequestHandler {
	private final Logger logger = LoggerFactory.getLogger(AccountRequestHandler.class);

	@Autowired
	private UserRepository userRepo;

	@RequestMapping(value = "/getAllUsers", method = RequestMethod.POST)
	public ResponseEntity<?> getAllUsers(@RequestBody NormalRequest requestBody,
			@RequestHeader("Authorization") String encoding) {
		if (requestBody.getUsername() == null) {
			return getAccountResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", null,
					HttpStatus.OK);
		}
		if (requestBody.getPassword() == null) {
			return getAccountResponseEntity(RequestResult.FAILED.toString(), "No password provided.", null,
					HttpStatus.OK);
		}

		User user = userRepo.getUserByUserName(requestBody.getUsername());

		try {
			if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, user.getPassword(),
					PublicKeyFactory.getPublicKey(user))) {
				List<User> allUsers = userRepo.findAllUser();
				return getAccountResponseEntity(RequestResult.SUCCESS.toString(), "Ok to get all accounts", allUsers,
						HttpStatus.OK);
			} else {
				return getAccountResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.", null,
						HttpStatus.OK);
			}
		} catch (Exception e) {
			logger.error("Failed during getting all accounts.", e);
			return getAccountResponseEntity(RequestResult.FAILED.toString(), "Failed to get all accounts.", null,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@RequestMapping(value = "/getUser/{userName}", method = RequestMethod.POST)
	public ResponseEntity<?> geUserByName(@RequestBody NormalRequest requestBody,
			@RequestHeader("Authorization") String encoding, @PathVariable String userName) {
		if (requestBody.getUsername() == null) {
			return getAccountResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", null,
					HttpStatus.OK);
		}
		if (requestBody.getPassword() == null) {
			return getAccountResponseEntity(RequestResult.FAILED.toString(), "No password provided.", null,
					HttpStatus.OK);
		}

		User user = userRepo.getUserByUserName(requestBody.getUsername());

		try {
			if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, user.getPassword(),
					PublicKeyFactory.getPublicKey(user))) {
				List<User> founduser = new ArrayList<User>();
				founduser.add(userRepo.getUserByUserName(userName));
				return getAccountResponseEntity(RequestResult.SUCCESS.toString(), "Ok to get user account", founduser,
						HttpStatus.OK);
			} else {
				return getAccountResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.", null,
						HttpStatus.OK);
			}
		} catch (Exception e) {
			logger.error("Failed during getting user account.", e);
			return getAccountResponseEntity(RequestResult.FAILED.toString(), "Failed to get user account.", null,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	private ResponseEntity<UserDetailResponse> getAccountResponseEntity(String status, String remark,
			List<User> userlist, HttpStatus httpStatus) {
		UserDetailResponse response = new UserDetailResponse();
		response.setResult(status);
		response.setRemark(remark);
		response.setUser(userlist);
		response.setServerTime(System.currentTimeMillis());
		return new ResponseEntity<UserDetailResponse>(response, httpStatus);
	}

	@RequestMapping(value = "/getAllProfiles", method = RequestMethod.POST)
	public ResponseEntity<?> getAllProfiles(@RequestBody NormalRequest requestBody,
			@RequestHeader("Authorization") String encoding) {
		if (requestBody.getUsername() == null) {
			return getProfileResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", null,
					HttpStatus.OK);
		}
		if (requestBody.getPassword() == null) {
			return getProfileResponseEntity(RequestResult.FAILED.toString(), "No password provided.", null,
					HttpStatus.OK);
		}

		User user = userRepo.getUserByUserName(requestBody.getUsername());

		try {
			if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, user.getPassword(),
					PublicKeyFactory.getPublicKey(user))) {
				List<UserProfile> allProfiles = userRepo.findAllUserProfile();
				return getProfileResponseEntity(RequestResult.SUCCESS.toString(), "Ok to get all profiles", allProfiles,
						HttpStatus.OK);
			} else {
				return getProfileResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.", null,
						HttpStatus.OK);
			}
		} catch (Exception e) {
			logger.error("Failed during getting all profiles.", e);
			return getProfileResponseEntity(RequestResult.FAILED.toString(), "Failed to get all profiles.", null,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@RequestMapping(value = "/getProfile/{profileID}", method = RequestMethod.POST)
	public ResponseEntity<?> getProfile(@RequestBody NormalRequest requestBody,
			@RequestHeader("Authorization") String encoding, @PathVariable int profileID) {
		if (requestBody.getUsername() == null) {
			return getProfileResponseEntity(RequestResult.FAILED.toString(), "No Username provided.", null,
					HttpStatus.OK);
		}
		if (requestBody.getPassword() == null) {
			return getProfileResponseEntity(RequestResult.FAILED.toString(), "No password provided.", null,
					HttpStatus.OK);
		}

		User user = userRepo.getUserByUserName(requestBody.getUsername());

		try {
			if (HTTPHeaderHelper.getInstance().isAuthorized(encoding, user.getPassword(),
					PublicKeyFactory.getPublicKey(user))) {
				List<UserProfile> foundprofile = new ArrayList<UserProfile>();
				foundprofile.add(userRepo.getUserProfileById(profileID));

				return getProfileResponseEntity(RequestResult.SUCCESS.toString(), "Ok to get profile", foundprofile,
						HttpStatus.OK);
			} else {
				return getProfileResponseEntity(RequestResult.FAILED.toString(), "Authentication failed.", null,
						HttpStatus.OK);
			}
		} catch (Exception e) {
			logger.error("Failed during getting profile.", e);
			return getProfileResponseEntity(RequestResult.FAILED.toString(), "Failed to get profile.", null,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	private ResponseEntity<ProfileDetailResponse> getProfileResponseEntity(String status, String remark,
			List<UserProfile> profilelist, HttpStatus httpStatus) {
		ProfileDetailResponse response = new ProfileDetailResponse();
		response.setResult(status);
		response.setRemark(remark);
		response.setProfile(profilelist);
		response.setServerTime(System.currentTimeMillis());
		return new ResponseEntity<ProfileDetailResponse>(response, httpStatus);
	}
}
