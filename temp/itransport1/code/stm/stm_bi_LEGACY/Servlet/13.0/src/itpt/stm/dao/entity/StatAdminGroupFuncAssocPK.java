package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatAdminGroupFuncAssocPK implements Serializable 
{
	private static final long serialVersionUID = 8053515740841811143L;

	private Long groupId;
	private Long funcId;

	public Long getGroupId() {
		return groupId;
	}
	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}
	public Long getFuncId() {
		return funcId;
	}
	public void setFuncId(Long funcId) {
		this.funcId = funcId;
	}
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatAdminGroupFuncAssocPK)) {
			return false;
		}

		StatAdminGroupFuncAssocPK castOther = (StatAdminGroupFuncAssocPK) other;
		return new EqualsBuilder()
        		  .append(getFuncId(), castOther.getFuncId())
				  .append(getGroupId(), castOther.getGroupId())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
	       	   .append(getFuncId())
		       .append(getGroupId())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("funcId", getFuncId())
		.append("groupId", getGroupId())
        .toString();
	}
}
