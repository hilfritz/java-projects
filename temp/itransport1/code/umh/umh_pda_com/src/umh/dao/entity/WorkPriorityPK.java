package umh.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class WorkPriorityPK implements Serializable 
{
	private static final long serialVersionUID = -6683701416083947410L;
	
	private String siteid;
	private String orgid;
	private Integer priority;

	public WorkPriorityPK()
	{
	}
	
	public WorkPriorityPK(String siteid, String orgid, Integer priority)
	{
		this.siteid = siteid;
		this.orgid = orgid;
		this.priority = priority;
	}

	public String getSiteid() {
		return siteid;
	}
	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}
	public String getOrgid() {
		return orgid;
	}
	public void setOrgid(String orgid) {
		this.orgid = orgid;
	}
	public Integer getPriority() {
		return priority;
	}
	public void setPriority(Integer priority) {
		this.priority = priority;
	}
	
	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof WorkPriorityPK)) {
			return false;
		}

		WorkPriorityPK castOther = (WorkPriorityPK)other;
		return new EqualsBuilder()
			.append(this.getSiteid(), castOther.getSiteid())
			.append(this.getOrgid(), castOther.getOrgid())
			.append(this.getPriority(), castOther.getPriority())
			.isEquals();
    }
	
	public int hashCode() {
		return new HashCodeBuilder()
			.append(getSiteid())
			.append(getOrgid())
			.append(getPriority())
			.toHashCode();
    }

	public String toString() {
		return new ToStringBuilder(this)
			.append("siteId", getSiteid())
			.append("orgId", getOrgid())
			.append("priority", getPriority())
			.toString();
	}
}
