package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatGroupFuncAssocPK implements Serializable 
{
	private static final long serialVersionUID = -2060935117252050096L;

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

		if (!(other instanceof StatGroupFuncAssocPK)) {
			return false;
		}

		StatGroupFuncAssocPK castOther = (StatGroupFuncAssocPK) other;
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
