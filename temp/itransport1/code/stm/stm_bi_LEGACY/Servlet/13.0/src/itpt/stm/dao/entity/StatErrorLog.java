package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatErrorLog implements Serializable 
{
	private static final long serialVersionUID = 8139442239713361648L;

	private Long errNum;
	private String errMsg;
	private Date errDate;

	public Long getErrNum() {
		return errNum;
	}
	public void setErrNum(Long errNum) {
		this.errNum = errNum;
	}
	public String getErrMsg() {
		return errMsg;
	}
	public void setErrMsg(String errMsg) {
		this.errMsg = errMsg;
	}
	public Date getErrDate() {
		return errDate;
	}
	public void setErrDate(Date errDate) {
		this.errDate = errDate;
	}
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatUser)) {
			return false;
		}

		StatErrorLog castOther = (StatErrorLog) other;
		return new EqualsBuilder()
		          .append(getErrNum(), castOther.getErrNum())
		          .append(getErrMsg(), castOther.getErrMsg())
		          .append(getErrDate(), castOther.getErrDate())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getErrNum())
		       .append(getErrMsg())
		       .append(getErrDate())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("errNum", getErrNum())
        .append("errMsg", getErrMsg())
        .append("errDate", getErrDate())
        .toString();
	}
}
