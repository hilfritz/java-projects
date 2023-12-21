package itransport.sms.staging.client.controller;

import java.awt.EventQueue;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.net.ssl.HttpsURLConnection;
import javax.swing.JDialog;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

import itransport.sms.staging.client.model.SMSContent;
import itransport.sms.staging.client.security.ClientKey;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.util.PrivateKeyProvider;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.client.view.GUI.LoginDialog;
import itransport.sms.staging.client.view.GUI.PasswordResetWindow;
import itransport.sms.staging.common.model.constant.RequestAction;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.model.data.UserProfile;
import itransport.sms.staging.common.model.httpheader.HTTPHeaderHelper;
import itransport.sms.staging.common.model.request.auth.ChangePasswordRequest;
import itransport.sms.staging.common.model.request.auth.UpdateAccountRequest;
import itransport.sms.staging.common.model.request.auth.UpdateProfileRequest;
import itransport.sms.staging.common.model.request.auth.NormalRequest;
import itransport.sms.staging.common.model.response.GeneralResponse;
import itransport.sms.staging.common.model.response.ProfileDetailResponse;
import itransport.sms.staging.common.model.response.UserDetailResponse;
import itransport.sms.staging.common.model.response.auth.LoginResponse;
import itransport.sms.staging.common.security.AsymmetricCryptography;

public class AccountController {
	private static final Logger logger = LoggerFactory.getLogger(AccountController.class);
	private static final AccountController instance = new AccountController();
	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	private AccountController() {

	}

	public static AccountController getInstance() {
		return instance;
	}

	public void login(final String userName, final String password, final IListener source) {
		Thread loginThread = new Thread() {
			@Override
			public void run() {
				try {
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					NormalRequest requestBody = new NormalRequest();
					requestBody.setUsername(userName);
					//requestBody.setEncrytptedPassword(ac.encrypt(password.getBytes(), ClientKey.getClientKey()));
					requestBody.setPassword(ac.encrypt(password.getBytes(), PrivateKeyProvider.getPrivateKey(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setTime(System.currentTimeMillis());

					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL) + "/auth/login");
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");

					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();

					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					source.update(mapper.readValue(conn.getInputStream(), LoginResponse.class));

					conn.disconnect();
				} catch (Exception e) {
					logger.error("Error in consuming SMS Staging Server web service.", e);
				}
			}
		};
		loginThread.start();
	}

	public void changePassword(final String userName, final String oldPassword, final String newPassword,
			final String newPublicKey, final String newPrivateKey, final IListener source) {
		Thread loginThread = new Thread() {
			@Override
			public void run() {
				logger.info("Start changePassword");
				PrivateKeyProvider.resetPrivateKey();
				
				try {
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					ChangePasswordRequest requestBody = new ChangePasswordRequest();
					requestBody.setUsername(userName);
					requestBody.setPassword(ac.encrypt(oldPassword.getBytes(), PrivateKeyProvider.getPrivateKey(newPrivateKey)));
					requestBody.setNewPassword(ac.encrypt(newPassword.getBytes(), PrivateKeyProvider.getPrivateKey(newPrivateKey)));
					requestBody.setNewPublicKey(newPublicKey);
					requestBody.setTime(System.currentTimeMillis());

					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/auth/changePassword");
					HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");

					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();

					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					source.update(mapper.readValue(conn.getInputStream(), GeneralResponse.class));

					conn.disconnect();
				} catch (Exception e) {
					logger.error("Error in consuming SMS Staging Server web service.", e);
				}
				
				logger.info("End changePassword");
			}
		};
		loginThread.start();
	}


	public void getAllUsers(final IListener<List<User>> iListener) {
		// TODO Get list of all users from database 
		new Thread() {
			@Override
			public void run() {
				List<User> allUsers = new ArrayList<>();
				try {
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					
					Date now = new Date();
					String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
							RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
									ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));
					
					NormalRequest requestBody = new NormalRequest();
					requestBody.setUsername(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
					requestBody.setPassword(ac.encrypt(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD)
									.getBytes(),
							PrivateKeyProvider.getPrivateKey(ConfigurationController.getInstance()
									.getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setTime(System.currentTimeMillis());
	
					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/account/getAllUsers");
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					conn.setRequestProperty("Authorization", authPropStr);
	
					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();
	
					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					
					UserDetailResponse response = (UserDetailResponse)mapper.readValue(conn.getInputStream(), UserDetailResponse.class);
					
					if (response.getResult().equalsIgnoreCase(RequestResult.SUCCESS.toString())) {
						allUsers = response.getUser();
						logger.info("Successfully get all accounts: " + allUsers.size());
					} else {
						logger.error("Failed to get all user accounts. " + response.getRemark());
					}
	
					conn.disconnect();
				} catch (Exception ex) {
					logger.error("Exception when getting all users", ex);
				}
				
				iListener.update(allUsers);
			}
		}.start();
	}

	public List<UserProfile> getProfiles() {
		List<UserProfile> allProfiles;

		try {
			ObjectMapper mapper = new ObjectMapper();
			AsymmetricCryptography ac = new AsymmetricCryptography();

			Date now = new Date();
			String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
					ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
					RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));

			NormalRequest requestBody = new NormalRequest();
			requestBody.setUsername(
					ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
			requestBody.setPassword(ac.encrypt(
					ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD).getBytes(),
					PrivateKeyProvider.getPrivateKey(ConfigurationController.getInstance()
							.getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
			requestBody.setTime(System.currentTimeMillis());

			URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)
					+ "/account/getAllProfiles");
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Type", "application/json");
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Authorization", authPropStr);

			OutputStream os = conn.getOutputStream();
			os.write(mapper.writeValueAsBytes(requestBody));
			os.flush();

			if (conn.getResponseCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
			}

			ProfileDetailResponse response = (ProfileDetailResponse) mapper.readValue(conn.getInputStream(),
					ProfileDetailResponse.class);

			if (response.getResult().equalsIgnoreCase(RequestResult.SUCCESS.toString())) {
				allProfiles = response.getProfile();
				logger.info("Successfully get all profiles: " + allProfiles.size());
			} else {
				allProfiles = null;
				logger.error("Failed to get all user profiles. " + response.getRemark());
			}

			conn.disconnect();
		} catch (Exception ex) {
			allProfiles = null;
			logger.error("Exception when getting all profiles", ex);
		}

		return allProfiles;

	}

	public void lookupProfID(final int profileID, final IListener<UserProfile> iListener) {
		// TODO lookupProfID: database lookup user profile from ID integer
		new Thread() {
			@Override
			public void run() {
				UserProfile foundProfile = null;
				
				try {
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					
					Date now = new Date();
					String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
							RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
									ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));
					
					NormalRequest requestBody = new NormalRequest();
					requestBody.setUsername(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
					requestBody.setPassword(ac.encrypt(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD)
									.getBytes(),
							PrivateKeyProvider.getPrivateKey(ConfigurationController.getInstance()
									.getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setTime(System.currentTimeMillis());

					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/account/getProfile/" + String.valueOf(profileID));
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					conn.setRequestProperty("Authorization", authPropStr);

					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();

					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					
					ProfileDetailResponse response = (ProfileDetailResponse)mapper.readValue(conn.getInputStream(), ProfileDetailResponse.class);
					
					if (response.getResult().equalsIgnoreCase(RequestResult.SUCCESS.toString())) {
						if (response.getProfile() != null) {
							foundProfile = response.getProfile().get(0);
						}
					} else {
						logger.error("Failed to get profile. " + response.getRemark());
					}

					conn.disconnect();
				} catch (Exception ex) {
					logger.error("Exception when getting profile", ex);
				}


				iListener.update(foundProfile);

			}
		}.start();
	}

	public void lookupUsername(final String username, final IListener<User> iListener) {
		// TODO lookupUsername: database lookup user from username
		new Thread() {
			@Override
			public void run() {
				User foundUser = null;
				
				try {
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					
					Date now = new Date();
					String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
							RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
									ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));
					
					NormalRequest requestBody = new NormalRequest();
					requestBody.setUsername(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
					requestBody.setPassword(ac.encrypt(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD)
									.getBytes(),
							PrivateKeyProvider.getPrivateKey(ConfigurationController.getInstance()
									.getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setTime(System.currentTimeMillis());
	
					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/account/getUser/" + username);
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					conn.setRequestProperty("Authorization", authPropStr);
	
					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();
	
					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					
					UserDetailResponse response = (UserDetailResponse)mapper.readValue(conn.getInputStream(), UserDetailResponse.class);
					
					if (response.getResult().equalsIgnoreCase(RequestResult.SUCCESS.toString())) {
						if (response.getUser() != null) {
							foundUser = response.getUser().get(0);
						}
					} else {
						logger.error("Failed to get user account. " + response.getRemark());
					}
	
					conn.disconnect();
				} catch (Exception ex) {
					logger.error("Exception when getting user account", ex);
				}

				iListener.update(foundUser);
			}
	
		}.start();
	}

	public void updateProfile(final User thisUser, final int newProfileID, final String newIP, final IListener<User> iListener) {
		// TODO updateProfile of user in database
		new Thread() {
			@Override
			public void run() {

				try {	
					logger.info("SMS Staging Server web service update account profile: " + thisUser.getUser_Name() + "-" + newProfileID);
					
					Date now = new Date();

					String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
							RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
									ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));
					
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					UpdateProfileRequest requestBody = new UpdateProfileRequest();
					requestBody.setRequester(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
					requestBody.setUsername(thisUser.getUser_Name());
					requestBody.setPassword(ac.encrypt(thisUser.getPassword().getBytes(), PrivateKeyProvider.getPrivateKey(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setNewProfileID(newProfileID);
					requestBody.setNewIP(newIP);
					requestBody.setTime(System.currentTimeMillis());
					
					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/auth/updateProfile");
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					conn.setRequestProperty("Authorization", authPropStr);

					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();
					
					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					
					iListener.update(thisUser);
				} catch (Exception e) {
					logger.error("Error in consuming SMS Staging Server web service.", e);
				}
			}
		}.start();
	}
	
	public void deleteUser(final User thisUser, final IListener<String> iListener) {
		new Thread() {
			@Override
			public void run() {

				try {	
					logger.info("SMS Staging Server web service deletes an account: " + thisUser.getUser_Name());
					
					Date now = new Date();

					String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
							RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
									ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));
					
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					UpdateAccountRequest requestBody = new UpdateAccountRequest();
					requestBody.setRequester(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
					requestBody.setUsername(thisUser.getUser_Name());
					requestBody.setPassword(ac.encrypt(thisUser.getPassword().getBytes(), PrivateKeyProvider.getPrivateKey(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setTime(System.currentTimeMillis());
					
					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/auth/deleteAccount");
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					conn.setRequestProperty("Authorization", authPropStr);

					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();
					
					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					
					iListener.update(thisUser.getUser_Name());
				} catch (Exception e) {
					logger.error("Error in consuming SMS Staging Server web service.", e);
				}
			}
		}.start();	
	}


	public void createNewAccount(final String userName, final String newPassword, final String userIP, final int userProfileID, final IListener<String> source) {
		Thread loginThread = new Thread() {
			@Override
			public void run() {
				try {	
					logger.info("SMS Staging Server web service creates an account: " + userName);
					
					Date now = new Date();

					String authPropStr = HTTPHeaderHelper.getInstance().encryptHeaderContent(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD),
							RequestAction.SMS, sdf.format(now), PrivateKeyProvider.getPrivateKey(
									ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value)));
					
					ObjectMapper mapper = new ObjectMapper();
					AsymmetricCryptography ac = new AsymmetricCryptography();
					UpdateAccountRequest requestBody = new UpdateAccountRequest();
					requestBody.setRequester(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME));
					requestBody.setUsername(userName);
					requestBody.setPassword(ac.encrypt(newPassword.getBytes(), PrivateKeyProvider.getPrivateKey(
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_PRIVATE_KEY_value))));
					requestBody.setUserIP(userIP);
					requestBody.setUserProfileID(userProfileID);
					requestBody.setTime(System.currentTimeMillis());
					
					URL url = new URL(ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_SERVER_URL)  + "/auth/createAccount");
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					conn.setDoOutput(true);
					conn.setRequestMethod("POST");
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					conn.setRequestProperty("Authorization", authPropStr);

					OutputStream os = conn.getOutputStream();
					os.write(mapper.writeValueAsBytes(requestBody));
					os.flush();
					
					if (conn.getResponseCode() != 200) {
						throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
					}
					
					source.update(userName);
				} catch (Exception e) {
					logger.error("Error in consuming SMS Staging Server web service.", e);
				}
			}
		};
		loginThread.start();
	}


}
