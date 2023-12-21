package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatGroupUserAssocPK implements Serializable 
{
	private static final long serialVersionUID = 1813363051961083099L;

	private Long userId;
	private Long groupId;

	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getGroupId() {
		return groupId;
	}
	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatGroupUserAssocPK)) {
			return false;
		}

		StatGroupUserAssocPK castOther = (StatGroupUserAssocPK) other;
		return new EqualsBuilder()
        		  .append(getUserId(), castOther.getUserId())
				  .append(getGroupId(), castOther.getGroupId())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
	       	   .append(getUserId())
		       .append(getGroupId())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("userId", getUserId())
		.append("groupId", getGroupId())
        .toString();
	}
}
