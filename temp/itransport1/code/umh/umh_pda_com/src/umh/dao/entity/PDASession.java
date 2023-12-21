package umh.dao.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class PDASession implements Serializable 
{
	private static final long serialVersionUID = -2753258781126107228L;

	private String sessionId;
	private String username;
	private Date loginTime;
	private Date accessTime;
	private Date logoutTime;
	private String isConnected;
	private Integer checksum;
	private String sites;

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Date getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(Date loginTime) {
		this.loginTime = loginTime;
	}

	public Date getAccessTime() {
		return accessTime;
	}

	public void setAccessTime(Date accessTime) {
		this.accessTime = accessTime;
	}

	public Date getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(Date logoutTime) {
		this.logoutTime = logoutTime;
	}

	public String getIsConnected() {
		return isConnected;
	}

	public void setIsConnected(String isConnected) {
		this.isConnected = isConnected;
	}

	public Integer getChecksum() {
		return checksum;
	}

	public void setChecksum(Integer checksum) {
		this.checksum = checksum;
	}

	public void setSites(String sites) {
		this.sites = sites;
	}

	public String getSites() {
		return sites;
	}

	public boolean isSiteExist(String sitename)
	{
		if (getSites() != null)
		{
			StringTokenizer st = new StringTokenizer(getSites(), ",");
			while(st.hasMoreTokens())
			{
				String site = st.nextToken();
				if (site.equalsIgnoreCase(sitename))
				{
					return true;
				}
			}
		}
		return false;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof PDASession)) {
			return false;
		}

		PDASession castOther = (PDASession) other;
		return new EqualsBuilder()
		          .append(getSessionId(), castOther.getSessionId())
		          .append(getUsername(), castOther.getUsername())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getSessionId())
		       .append(getUsername())
		       .toHashCode();
	}
	
	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("sessionId", getSessionId())
        .append("username", getUsername())
        .append("loginTime", getLoginTime())
        .append("accessTime", getAccessTime())
        .append("logoutTime", getLogoutTime())
        .append("isConnected", getIsConnected())
        .toString();
	}
}
