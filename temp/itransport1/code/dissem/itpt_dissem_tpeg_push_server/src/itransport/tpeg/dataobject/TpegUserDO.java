package itransport.tpeg.dataobject;

import java.io.Serializable;
import java.sql.Timestamp;

public class TpegUserDO implements Serializable{
	private int			userId;
	private String		userName;
	private String		ipAddress;
	private int			portNo;
	private boolean		isActive;
	private Timestamp	lastLogin;
	private Timestamp	lastConnFailure;
	private boolean		triggerTpegPush;

	public TpegUserDO() {
	}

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

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public int getPortNo() {
		return portNo;
	}

	public void setPortNo(int portNo) {
		this.portNo = portNo;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public Timestamp getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(Timestamp lastLogin) {
		this.lastLogin = lastLogin;
	}

	public Timestamp getLastConnFailure() {
		return lastConnFailure;
	}

	public void setLastConnFailure(Timestamp lastConnFailure) {
		this.lastConnFailure = lastConnFailure;
	}

	public boolean isTriggerTpegPush() {
		return triggerTpegPush;
	}

	public void setTriggerTpegPush(boolean triggerTpegPush) {
		this.triggerTpegPush = triggerTpegPush;
	}
}
