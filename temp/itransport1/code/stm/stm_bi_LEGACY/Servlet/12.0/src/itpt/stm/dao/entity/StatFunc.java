package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatFunc implements Serializable
{
	private static final long serialVersionUID = -9142426441025500979L;

	private Long funcId;
	private String funcName;
	private String funcDetail;
	private String funcPath;
	private Integer funcType;
	private Integer funcSubType;
	//private String dbObject;
	private String isMenuDisplayable;

	private StatReportType statReportType;

	public Long getFuncId() {
		return funcId;
	}
	public void setFuncId(Long funcId) {
		this.funcId = funcId;
	}
	public String getFuncName() {
		return funcName;
	}
	public void setFuncName(String funcName) {
		this.funcName = funcName;
	}
	public String getFuncDetail() {
		return funcDetail;
	}
	public void setFuncDetail(String funcDetail) {
		this.funcDetail = funcDetail;
	}
	public String getFuncPath() {
		return funcPath;
	}
	public void setFuncPath(String funcPath) {
		this.funcPath = funcPath;
	}
	public Integer getFuncType() {
		return funcType;
	}
	public void setFuncType(Integer funcType) {
		this.funcType = funcType;
	}
	public Integer getFuncSubType() {
		return funcSubType;
	}
	public void setFuncSubType(Integer funcSubType) {
		this.funcSubType = funcSubType;
	}
	/*public String getDbObject() {
		return dbObject;
	}
	public void setDbObject(String dbObject) {
		this.dbObject = dbObject;
	}*/
	public String getIsMenuDisplayable() {
		return isMenuDisplayable;
	}
	public void setIsMenuDisplayable(String isMenuDisplayable) {
		this.isMenuDisplayable = isMenuDisplayable;
	}

	public StatReportType getStatReportType() {
		return statReportType;
	}
	public void setStatReportType(StatReportType statReportType) {
		this.statReportType = statReportType;
	}
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatFunc)) {
			return false;
		}

		StatFunc castOther = (StatFunc) other;
		return new EqualsBuilder()
		          .append(getFuncId(), castOther.getFuncId())
		          .append(getFuncName(), castOther.getFuncName())
		          .append(getFuncDetail(), castOther.getFuncDetail())
		          .append(getFuncPath(), castOther.getFuncPath())
		          .append(getFuncType(), castOther.getFuncType())
		          .append(getFuncSubType(), castOther.getFuncSubType())
		          //.append(getDbObject(), castOther.getDbObject())
		          .append(getIsMenuDisplayable(), castOther.getIsMenuDisplayable())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getFuncId())
		       .append(getFuncName())
			   .append(getFuncDetail())
			   .append(getFuncPath())
			   .append(getFuncType())
			   .append(getFuncSubType())
			   //.append(getDbObject())
			   .append(getIsMenuDisplayable())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("funcId", getFuncId())
        .append("funcName", getFuncName())
        .append("funcDetail",getFuncDetail())
		.append("funcPath",getFuncPath())
		.append("funcType",getFuncType())
		.append("funcSubType",getFuncSubType())
	    //.append("dbObject",getDbObject())
	    .append("isMenuDisplayable", getIsMenuDisplayable())
        .toString();
	}
}
