package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Set;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatGroup implements Serializable
{
	private static final long serialVersionUID = -3279189029851873878L;

	private Long groupId;
	private String groupName;
	//private String groupRoleName;

	private Set functions;
	private Set adminFunctions;
	
	public Long getGroupId() {
		return groupId;
	}
	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	/*public String getGroupRoleName() {
		return groupRoleName;
	}
	public void setGroupRoleName(String groupRoleName) {
		this.groupRoleName = groupRoleName;
	}*/
	
	public Set getFunctions() {
		return functions;
	}
	public void setFunctions(Set functions) {
		this.functions = functions;
	}
	public Set getAdminFunctions() {
		return adminFunctions;
	}
	public void setAdminFunctions(Set adminFunctions) {
		this.adminFunctions = adminFunctions;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatGroup)) {
			return false;
		}

		StatGroup castOther = (StatGroup) other;
		return new EqualsBuilder()
		          .append(getGroupId(), castOther.getGroupId())
		          .append(getGroupName(), castOther.getGroupName())
		          //.append(getGroupRoleName(), castOther.getGroupRoleName())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getGroupId())
		       .append(getGroupName())
		       //.append(getGroupRoleName())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("groupId", getGroupId())
        .append("groupName", getGroupName())
        //.append("groupRoleName", getGroupRoleName())
        .toString();
	}
}
