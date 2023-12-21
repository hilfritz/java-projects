package itpt.stm.dao.vo;

import java.util.Date;

public class StatOracleUserVO extends BaseVO implements InterfaceVO 
{
	private Long userId;
	private String username;
	private String password;
	private String realName;
	private Date activeTime;
	private String disabled;
	private Date inactiveTime;
	private String statusDiscoverer;

	//temporary field
	private String oldPassword;
	private String confirmPassword;
	
	private int counter;

	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRealName() {
		return realName;
	}
	public void setRealName(String realName) {
		this.realName = realName;
	}
	public Date getActiveTime() {
		return activeTime;
	}
	public void setActiveTime(Date activeTime) {
		this.activeTime = activeTime;
	}
	public String getDisabled() {
		return disabled;
	}
	public void setDisabled(String disabled) {
		this.disabled = disabled;
	}
	public Date getInactiveTime() {
		return inactiveTime;
	}

	public void setInactiveTime(Date inactiveTime) {
		this.inactiveTime = inactiveTime;
	}
	public String getStatusDiscoverer() {
		return statusDiscoverer;
	}
	public void setStatusDiscoverer(String statusDiscoverer) {
		this.statusDiscoverer = statusDiscoverer;
	}

	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	public int getCounter() {
		return counter;
	}
	public void setCounter(int counter) {
		this.counter = counter;
	}
}
