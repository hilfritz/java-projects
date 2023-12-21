package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatOracleUser implements Serializable 
{
	private static final long serialVersionUID = 7718166818329987570L;

	private Long userId;
	private String username;
	private String password;
	private String realName;
	private Date activeTime;
	private String disabled;
	private Date inactiveTime;
	private String statusDiscoverer;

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

	public void setStatusDiscoverer(String statusDiscoverer) {
		this.statusDiscoverer = statusDiscoverer;
	}

	public String getStatusDiscoverer() {
		return statusDiscoverer;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatOracleUser)) {
			return false;
		}

		StatOracleUser castOther = (StatOracleUser) other;
		return new EqualsBuilder()
		          .append(getUserId(), castOther.getUserId())
		          .append(getUsername(), castOther.getUsername())
		          .append(getPassword(), castOther.getPassword())
		          .append(getRealName(), castOther.getRealName())
		          .append(getActiveTime(), castOther.getActiveTime())
		          .append(getDisabled(), castOther.getDisabled())
		          .append(getInactiveTime(), castOther.getInactiveTime())
		          .append(getStatusDiscoverer(), castOther.getStatusDiscoverer())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getUserId())
		       .append(getUsername())
		       .append(getPassword())
		       .append(getRealName())
		       .append(getActiveTime())
		       .append(getDisabled())
		       .append(getInactiveTime())
		       .append(getStatusDiscoverer())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("userId", getUserId())
        .append("username", getUsername())
        .append("password", getPassword())
        .append("realName", getRealName())
        .append("activetime", getActiveTime())
        .append("disabled", getDisabled())
        .append("inactiveTime", getInactiveTime())
        .append("statusDiscoverer", getStatusDiscoverer())
        .toString();
	}
}
