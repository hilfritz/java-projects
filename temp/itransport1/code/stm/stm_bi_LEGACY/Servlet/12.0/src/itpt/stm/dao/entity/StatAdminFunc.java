package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatAdminFunc implements Serializable
{
	private static final long serialVersionUID = 7389446768460859626L;

	private Long funcId;
	private String funcName;
	private String funcDetail;
	private String funcPath;
	//private String dbObject;
	private String isMenuDisplayable;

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

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatAdminFunc)) {
			return false;
		}

		StatAdminFunc castOther = (StatAdminFunc) other;
		return new EqualsBuilder()
		          .append(getFuncId(), castOther.getFuncId())
		          .append(getFuncName(), castOther.getFuncName())
		          .append(getFuncDetail(), castOther.getFuncDetail())
		          .append(getFuncPath(), castOther.getFuncPath())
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
	    //.append("dbObject",getDbObject())
		.append("IsMenuDisplayable", getIsMenuDisplayable())
        .toString();
	}
}
