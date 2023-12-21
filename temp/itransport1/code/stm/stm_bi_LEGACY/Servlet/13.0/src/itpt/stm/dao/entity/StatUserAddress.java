package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatUserAddress implements Serializable 
{
	private static final long serialVersionUID = 7958265444953304734L;
	
	private String ipAddr;
	private Long userId;
	private Integer status;

	public String getIpAddr() {
		return ipAddr;
	}
	public void setIpAddr(String ipAddr) {
		this.ipAddr = ipAddr;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatUserAddress)) {
			return false;
		}

		StatUserAddress castOther = (StatUserAddress) other;
		return new EqualsBuilder()
		          .append(getIpAddr(), castOther.getIpAddr())
		          .append(getUserId(), castOther.getUserId())
		          .append(getStatus(), castOther.getStatus())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getIpAddr())
		       .append(getUserId())
		       .append(getStatus())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("ipAddr", getIpAddr())
        .append("userId", getUserId())
        .append("status", getStatus())
        .toString();
	}

}
