package itpt.stm.dao.vo;

import java.util.Date;
import java.util.List;
import java.util.Set;

public class StatUserVO extends BaseVO implements InterfaceVO {
	private Long userId;
	private String username;
	private String password;
	private Integer accessLevel;
	private String realName;
	private Integer status;
	private Integer attempt;
	private Date activeTime;
	private String disabled;
	private Date inactiveTime;
	private String statusDiscoverer;
	private String sessionIdentification;

	private Set groups;

	// temporary field
	private String oldPassword;
	private String confirmPassword;
	private List groupsHTML;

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

	public Integer getAccessLevel() {
		return accessLevel;
	}

	public void setAccessLevel(Integer accessLevel) {
		this.accessLevel = accessLevel;
	}

	public String getRealName() {
		return realName;
	}

	public void setRealName(String realName) {
		this.realName = realName;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getAttempt() {
		return attempt;
	}

	public void setAttempt(Integer attempt) {
		this.attempt = attempt;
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

	public String getSessionIdentification() {
		return sessionIdentification;
	}

	public void setSessionIdentification(String sessionID) {
		this.sessionIdentification = sessionID;
	}
	
	public Set getGroups() {
		return groups;
	}

	public void setGroups(Set groups) {
		this.groups = groups;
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

	public List getGroupsHTML() {
		return groupsHTML;
	}

	public void setGroupsHTML(List groupsHTML) {
		this.groupsHTML = groupsHTML;
	}

	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}
}
