package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class StatActionLogPK implements Serializable 
{
	private static final long serialVersionUID = 5396179771930134679L;

	private Long userId;
	private Date actionTime;
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Date getActionTime() {
		return actionTime;
	}
	public void setActionTime(Date actionTime) {
		this.actionTime = actionTime;
	}
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatActionLogPK)) {
			return false;
		}

		StatActionLogPK castOther = (StatActionLogPK) other;
		return new EqualsBuilder()
		          .append(getUserId(), castOther.getUserId())
		          .append(getActionTime(), castOther.getActionTime())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getUserId())
		       .append(getActionTime())
		       .toHashCode();
	}
}
