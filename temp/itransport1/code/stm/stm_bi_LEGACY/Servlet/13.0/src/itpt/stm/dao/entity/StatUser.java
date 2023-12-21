package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatUser implements Serializable 
{
	private static final long serialVersionUID = -5953957687544766521L;

	//private StatUserPK statUserPK;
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
	
	public void setGroups(Set groups) {
		this.groups = groups;
	}

	public Set getGroups() {
		return this.groups;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatUser)) {
			return false;
		}

		StatUser castOther = (StatUser) other;
		return new EqualsBuilder()
		          .append(getUserId(), castOther.getUserId())
		          .append(getUsername(), castOther.getUsername())
		          .append(getPassword(), castOther.getPassword())
		          .append(getAccessLevel(), castOther.getAccessLevel())
		          .append(getRealName(), castOther.getRealName())
		          .append(getStatus(), castOther.getStatus())
		          .append(getAttempt(), castOther.getAttempt())
		          .append(getActiveTime(), castOther.getActiveTime())
		          .append(getDisabled(), castOther.getDisabled())
		          .append(getInactiveTime(), castOther.getInactiveTime())
		          .append(getStatusDiscoverer(), castOther.getStatusDiscoverer())
		          .append(getSessionIdentification(), castOther.getSessionIdentification())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getUserId())
		       .append(getUsername())
		       .append(getPassword())
		       .append(getAccessLevel())
		       .append(getRealName())
		       .append(getStatus())
		       .append(getAttempt())
		       .append(getActiveTime())
		       .append(getDisabled())
		       .append(getInactiveTime())
		       .append(getStatusDiscoverer())
		       .append(getSessionIdentification())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("userId", getUserId())
        .append("username", getUsername())
        .append("password", getPassword())
        .append("accessLevel", getAccessLevel())
        .append("realName", getRealName())
        .append("status", getStatus())
        .append("attemp", getAttempt())
        .append("activetime", getActiveTime())
        .append("disabled", getDisabled())
        .append("inactiveTime", getInactiveTime())
        .append("statusDiscoverer", getStatusDiscoverer())
        .append("sessionIdentification", getSessionIdentification())
        .toString();
	}
}
