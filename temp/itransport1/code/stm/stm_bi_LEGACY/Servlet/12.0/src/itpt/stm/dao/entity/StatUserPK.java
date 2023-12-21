package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class StatUserPK implements Serializable 
{
	private static final long serialVersionUID = 1107524228878420570L;

	private Long userId;
	private String username;
	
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
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatUser)) {
			return false;
		}

		StatUserPK castOther = (StatUserPK) other;
		return new EqualsBuilder()
		          .append(getUserId(), castOther.getUserId())
		          .append(getUsername(), castOther.getUsername())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getUserId())
		       .append(getUsername())
		       .toHashCode();
	}
}
