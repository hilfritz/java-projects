package itransport.utils.security;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: SecurityManager
 * </p>
 * <p>
 * Description: User information authentication and validation, assign a valid
 * session id to user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class SecurityManager {

	private final Map<String, String> validCredentials;

	private SecurityManager(Map<String, String> validCredentials) {
		this.validCredentials = validCredentials;
	}

	private static SecurityManager manager = null;

	public static SecurityManager createInstance(Map<String, String> validCredentials) {
		manager = new SecurityManager(validCredentials);
		return manager;
	}

	public static SecurityManager getInstance() {
		return manager;
	}

	/**
	 * key : sessionID, value : UserInfo Object
	 */
	private final Map<Integer, UserInfo> sessions = new HashMap<Integer, UserInfo>();

	private final Logger logger = Logger.getLogger(this.getClass());

	/**
	 * user login, if the user login already then just return his sessionID
	 * 
	 * @param userName
	 * @param password
	 * @return Session ID or -1 if not allowed
	 * @throws AuthenticationFailedException
	 */
	public int login(String userName, String password) {

		UserInfo userInfo = this.getLoginUser(userName);
		if (userInfo != null && userInfo.getPassword().equals(password))
			return userInfo.getSessionID();

		if (this.authenticate(userName, password)) {
			int _sessionID = generateSessionID();
			/** start generating user info */
			UserInfo user = new UserInfo();
			user.setUserName(userName);
			user.setPassword(password);
			user.setSessionID(_sessionID);
			/** end of generating */
			sessions.put(new Integer(_sessionID), user);
			logger.info("login " + sessions.values().toString());
			return _sessionID;
		} else {
			logger.warn("Authentication Failed");
			return -1;
		}
	}

	/**
	 * logout with a valid session ID
	 * 
	 * @param sessionID int
	 * @exception InvalidSessionIdException
	 */
	public void logout(int sessionID) {
		sessions.remove(new Integer(sessionID));
	}

	/**
	 * generate a sessionID
	 * 
	 * @return int
	 */
	private synchronized int generateSessionID() {
		return (int) (System.currentTimeMillis() % 100000);
	}

	/**
	 * check whether it is a valid session
	 * 
	 * @param sessionID int
	 * @return boolean
	 */
	public boolean isValidSession(int sessionID) {
		logger.info("isValidSession = " + sessions.values().toString());

		UserInfo session = sessions.get(sessionID);
		if (session != null) {
			session.setLastAccess();
			return true;
		}
		return false;
	}

	public UserInfo getSession(int sessionID) {
		return sessions.get(sessionID);
	}

	/**
	 * authenticate whether userName and password is correct
	 * 
	 * @param userName String
	 * @param password String
	 * @return boolean
	 */
	private boolean authenticate(String userName, String password) {

		return (validCredentials.get(userName) != null && validCredentials.get(userName).equals(password));
	}

	/**
	 * get loaded user from the userinfo cache based on the userName passed in
	 * <p>
	 * if cannot find, that means the user doesn's login before
	 * <p>
	 * 
	 * @param userName String
	 * @return UserInfo
	 */
	private UserInfo getLoginUser(String userName) {
		for (Iterator<UserInfo> iterator = sessions.values().iterator(); iterator.hasNext();) {
			UserInfo userInfo = iterator.next();
			if (userName.equals(userInfo.getUserName()))
				return userInfo;
		}
		return null;
	}
}