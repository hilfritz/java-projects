/**
 * User Subscription details.
 */
package itransport.diss.data;

import java.sql.Timestamp;


public class User {

	private int userId = 0;
	private String userName = null;
	private String password = null;
	private String userIp = null;
	private int portNo = 0;
	private boolean isUserActive = false;
//	private boolean isUserAuthenticated = false;
	private Timestamp lastLogin = null;
	private boolean triggerXmlPush = false;
	private boolean triggerStaticFilePush = false;
	private boolean isSubscribed1MinsTD = false;
//	private boolean isNormalIC = false;
//	private boolean isNormalTD = false;
//	private boolean isNormalTT = false;
//	private boolean isNormalTA = false;
//	private boolean isNormalVMS = false;
//	private boolean isNormalPGS = false;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUserIp() {
		return userIp;
	}

	public void setUserIp(String userIp) {
		this.userIp = userIp;
	}

	public boolean isUserActive() {
		return isUserActive;
	}

	public void setUserActive(boolean isUserActive) {
		this.isUserActive = isUserActive;
	}

	public Timestamp getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(Timestamp lastLogin) {
		this.lastLogin = lastLogin;
	}

	public void setPortNo(int portNo) {
		this.portNo = portNo;
	}

	public int getPortNo() {
		return portNo;
	}

	public boolean isTriggerXmlPush() {
		return triggerXmlPush;
	}

	public void setTriggerXmlPush(boolean triggerXmlPush) {
		this.triggerXmlPush = triggerXmlPush;
	}

	public boolean isTriggerStaticFilePush() {
		return triggerStaticFilePush;
	}

	public void setTriggerStaticFilePush(boolean triggerStaticFilePush) {
		this.triggerStaticFilePush = triggerStaticFilePush;
	}

	public void setSubscribed1MinsTD(boolean isSubscribed1MinsTD) {
		this.isSubscribed1MinsTD = isSubscribed1MinsTD;
	}

	public boolean isSubscribed1MinsTD() {
		return isSubscribed1MinsTD;
	}

//	public boolean isNormalIC() {
//		return isNormalIC;
//	}
//
//	public void setNormalIC(boolean isNormalIC) {
//		this.isNormalIC = isNormalIC;
//	}
//
//	public boolean isNormalTD() {
//		return isNormalTD;
//	}
//
//	public void setNormalTD(boolean isNormalTD) {
//		this.isNormalTD = isNormalTD;
//	}
//
//	public boolean isNormalTT() {
//		return isNormalTT;
//	}
//
//	public void setNormalTT(boolean isNormalTT) {
//		this.isNormalTT = isNormalTT;
//	}
//
//	public boolean isNormalTA() {
//		return isNormalTA;
//	}
//
//	public void setNormalTA(boolean isNormalTA) {
//		this.isNormalTA = isNormalTA;
//	}
//
//	public boolean isNormalVMS() {
//		return isNormalVMS;
//	}
//
//	public void setNormalVMS(boolean isNormalVMS) {
//		this.isNormalVMS = isNormalVMS;
//	}
//
//	public boolean isNormalPGS() {
//		return isNormalPGS;
//	}
//
//	public void setNormalPGS(boolean isNormalPGS) {
//		this.isNormalPGS = isNormalPGS;
//	}

}