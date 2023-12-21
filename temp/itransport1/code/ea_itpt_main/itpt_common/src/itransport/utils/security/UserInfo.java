package itransport.utils.security;

/**
 * <p>
 * Title: UserInfo
 * </p>
 * <p>
 * Description: Interface user infomation and access time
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

public class UserInfo {
	private String userName = null;
	private String password = null;
	private int sessionID = 0;
	private long loginTime = 0;
	private long lastAccess = 0;

	public void setUserName(String _userName) {
		this.userName = _userName;
	}

	public String getUserName() {
		return this.userName;
	}

	public void setPassword(String _password) {
		this.password = _password;
	}

	public String getPassword() {
		return this.password;
	}

	public void setSessionID(int _sessionID) {
		this.sessionID = _sessionID;
		this.loginTime = System.currentTimeMillis();
		this.lastAccess = this.loginTime;
	}

	public int getSessionID() {
		return this.sessionID;
	}

	public long getLoginTime() {
		return loginTime;
	}

	public long getLastAccess() {
		return lastAccess;
	}

	public void setLastAccess() {
		this.lastAccess = System.currentTimeMillis();
	}

	/**
	 * compare whether this object is equivalent to the passed one
	 * 
	 * @param obj Object
	 * @return boolean
	 */
	@Override
	public boolean equals(Object obj) {
		try {
			UserInfo user = (UserInfo) obj;
			if (this.userName.equals(user.userName))
				return true;
		} catch (Exception ex) {
		}
		return false;
	}

	/**
	 * print this object out
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		final StringBuffer buffer = new StringBuffer("itransport.utils.security.UserInfo {");
		buffer.append("userName = " + this.userName + ",");
		buffer.append("password = " + this.password + ",");
		buffer.append("sessionID = " + this.sessionID + ",");
		buffer.append("loginTime = " + this.loginTime);
		return buffer.toString();
	}
}