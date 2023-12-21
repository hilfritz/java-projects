package itransport.sms.staging.server.dao;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.model.data.UserProfile;

/**
 * User Related Repository - use to access user related information from
 * database with JdbcTemplates
 * 
 * @author PhangTianHe
 *
 */
@Repository
public class UserRepository {
	private final Logger logger = LoggerFactory.getLogger(UserRepository.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<UserProfile> findAllUserProfile() {
		logger.debug("findAllUserProfile()... started.");
		String query = "SELECT * FROM SMS_Staging_UserProfile";
		List<UserProfile> profileList = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<UserProfile>(UserProfile.class));
		logger.info("findAllUserProfile()... ended. [" + profileList.size() + "]");
		return profileList;
	}

	public UserProfile getUserProfileById(int profileId) {
		logger.debug("getUserProfileById()... started. ProfileId[" + profileId + "]");
		String query = "SELECT * FROM SMS_Staging_UserProfile WHERE Profile_ID=?";
		UserProfile profile = jdbcTemplate.queryForObject(query, new Object[] { profileId },
				new BeanPropertyRowMapper<UserProfile>(UserProfile.class));
		logger.debug("getUserProfileById()... ended. " + profile.toString());
		return profile;
	}

	public boolean isUserProfileExist(int profileId) {
		logger.debug("isUserProfileExist()... started. ProfileId[" + profileId + "]");
		String query = "SELECT COUNT(*) FROM SMS_Staging_UserProfile WHERE Profile_ID=?";
		boolean result = jdbcTemplate.queryForObject(query, new Object[] { profileId }, Integer.class) > 0;
		logger.debug("isUserProfileExist()... ended. [" + result + "]");
		return result;
	}

	public List<User> findAllUser() {
		logger.debug("findAllUser()... started.");
		String query = "SELECT * FROM SMS_Staging_User";
		List<User> userList = jdbcTemplate.query(query, new BeanPropertyRowMapper<User>(User.class));
		logger.info("findAllUser()... ended. [" + userList.size() + "]");
		return userList;
	}

	public boolean isUserExist(int userId) {
		logger.debug("isUserExist()... started. userId[" + userId + "]");
		String query = "SELECT COUNT(*) FROM SMS_Staging_User WHERE User_ID=?";
		boolean result = jdbcTemplate.queryForObject(query, new Object[] { userId }, Integer.class) > 0;
		logger.debug("isUserExist()... ended. [" + result + "]");
		return result;
	}

	public boolean isUserExist(String userName) {
		logger.debug("isUserExist()... started. UserName[" + userName + "]");
		String query = "SELECT COUNT(*) FROM SMS_Staging_User WHERE User_Name=?";
		boolean result = jdbcTemplate.queryForObject(query, new Object[] { userName }, Integer.class) > 0;
		logger.debug("isUserExist()... ended. [" + result + "]");
		return result;
	}

	public User getUserByUserName(String userName) {
		logger.debug("getUserByUserName()... started. UserName[" + userName + "]");
		String query = "SELECT * FROM SMS_Staging_User WHERE User_Name=?";
		User user = jdbcTemplate.queryForObject(query, new Object[] { userName },
				new BeanPropertyRowMapper<User>(User.class));
		logger.debug("getUserByUserName()... ended. " + user.toString());
		return user;
	}
	
	public int getUserIDByUserName(String userName) {
		logger.debug("getUserIDByUserName()... started. UserName[" + userName + "]");
		String query = "SELECT User_ID FROM SMS_Staging_User WHERE User_Name=?";
		int userID = -1;
		try {
		userID = jdbcTemplate.queryForObject(query, new Object[] { userName },
				Integer.class);
		logger.debug("getUserIDByUserName()... ended. " + userID);
		} catch (Exception e) {
			logger.error("Exception when get user id: " + userName, e);
		}
		
		return userID;
	}
	
	public String getUserReceivingIPByUserName(String userName) {
		logger.debug("getUserReceivingIPByUserName()... started. UserName[" + userName + "]");
		String query = "SELECT Receiving_IP FROM SMS_Staging_User WHERE User_Name=?";
		String userIP = jdbcTemplate.queryForObject(query, new Object[] { userName },
				String.class);
		logger.debug("getUserReceivingIPByUserName()... ended. " + userName);
		return userIP;
	}
	
	public String getUserReceivingIPByUserID(String userID) {
		logger.debug("getUserReceivingIPByUserID()... started. userID[" + userID + "]");
		String query = "SELECT Receiving_IP FROM SMS_Staging_User WHERE User_ID=?";
		String userIP = jdbcTemplate.queryForObject(query, new Object[] { userID },
				String.class);
		logger.debug("getUserReceivingIPByUserID()... ended. " + userID);
		return userIP;
	}

	public boolean createAccount(String userName, String dbPassword, String userIP, int profileId) {
		logger.info("createAccount()... started. UserName[" + userName + "]");
		if (!isUserProfileExist(profileId)) {
			logger.warn("User Account cannot be created because no valid profile indicated. " + profileId);
			return false;
		}
		int updatedRow = 0;
		try {
			java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());

			String query = "INSERT INTO SMS_Staging_User (User_ID, Profile_ID, User_Name, Password, PublicKey, Creation_Time, "
					+ "Last_Password_Changed_Time, Last_Login_Time, Blocked, Failed_Auth_Count, Receiving_IP) values (?,?,?,?,?,?,?,?,?,?,?)";
			updatedRow = jdbcTemplate.update(query, getNextUserID(), profileId, userName, dbPassword, null, time, time,
					time, 0, 0, userIP);
		} catch (Exception e) {
			logger.error("Failed to create user account", e);
			return false;
		}
		logger.info("createAccount()... ended. [" + updatedRow + "]");
		return true;
	}
	
	public boolean deleteAccount(String userName) {
		logger.info("deleteAccount()... started. UserName[" + userName + "]");
		
		int updatedRow = 0;
		try {
			String query = "DELETE FROM SMS_Staging_User WHERE User_Name=?";
			updatedRow = jdbcTemplate.update(query, userName);
		} catch (Exception e) {
			logger.error("Failed to delete user account", e);
			return false;
		}
		logger.info("deleteAccount()... ended. [" + updatedRow + "]");
		return true;
	}

	public int getNextUserID() {
		String query = "SELECT MAX(User_ID) FROM SMS_Staging_User";
		return jdbcTemplate.queryForObject(query, Integer.class) + 1;
	}

	public boolean updatePassword(String userName, String dbPassword, String publicKey) {
		logger.info("updatePassword()... started. UserName[" + userName + "]");
		if (!isUserExist(userName)) {
			logger.warn("User account cannot be updated because no valid user indicated. " + userName);
			return false;
		}
		
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		int updatedRow = 0;
		try {
			String query = "UPDATE SMS_Staging_User SET Password=?, PublicKey=?, Blocked=?, Last_Password_Changed_Time=? WHERE User_Name=?";
			updatedRow = jdbcTemplate.update(query, dbPassword, publicKey, Boolean.FALSE, time, userName);
		} catch (Exception e) {
			logger.error("Failed to update user account", e);
			return false;
		}
		logger.info("updatePassword()... ended. [" + updatedRow + "]");
		return true;
	}
	
	public boolean updateUserProfile(String userName, int profileID, String newIP) {
		logger.info("updateUserProfile()... started. UserName[" + userName + "]");
		if (!isUserExist(userName)) {
			logger.warn("User profile cannot be updated because no valid user indicated. " + userName);
			return false;
		}
		
		int updatedRow = 0;
		try {
			String query = "UPDATE SMS_Staging_User SET Profile_ID=?, Receiving_IP=? WHERE User_Name=?";
			updatedRow = jdbcTemplate.update(query, profileID, newIP, userName);
		} catch (Exception e) {
			logger.error("Failed to update user profile", e);
			return false;
		}
		logger.info("updateUserProfile()... ended. [" + updatedRow + "]");
		return true;
	}
	
	public boolean updateLoginTime(String userName) {
		logger.info("updateLoginTime()... started. UserName[" + userName + "]");
		if (!isUserExist(userName)) {
			logger.warn("User login time cannot be updated because no valid user indicated. " + userName);
			return false;
		}
		
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		int updatedRow = 0;
		try {
			String query = "UPDATE SMS_Staging_User SET Last_Login_Time=? WHERE User_Name=?";
			updatedRow = jdbcTemplate.update(query, time, userName);
		} catch (Exception e) {
			logger.error("Failed to update user login time", e);
			return false;
		}
		logger.info("updateLoginTime()... ended. [" + updatedRow + "]");
		return true;
	}
}
