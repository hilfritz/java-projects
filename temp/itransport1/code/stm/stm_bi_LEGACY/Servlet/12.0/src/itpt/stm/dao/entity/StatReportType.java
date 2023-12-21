package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatReportType implements Serializable
{
	private static final long serialVersionUID = -6701825432828260321L;

	private Long reportTypeId;
	private String reportTypeDesc;

	public Long getReportTypeId() {
		return reportTypeId;
	}
	public void setReportTypeId(Long reportTypeId) {
		this.reportTypeId = reportTypeId;
	}
	public String getReportTypeDesc() {
		return reportTypeDesc;
	}
	public void setReportTypeDesc(String reportTypeDesc) {
		this.reportTypeDesc = reportTypeDesc;
	}
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatReportType)) {
			return false;
		}

		StatReportType castOther = (StatReportType) other;
		return new EqualsBuilder()
		          .append(getReportTypeId(), castOther.getReportTypeId())
		          .append(getReportTypeDesc(), castOther.getReportTypeDesc())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getReportTypeId())
		       .append(getReportTypeDesc())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("reportTypeId", getReportTypeId())
        .append("reportTypeDesc", getReportTypeDesc())
        .toString();
	}
}
