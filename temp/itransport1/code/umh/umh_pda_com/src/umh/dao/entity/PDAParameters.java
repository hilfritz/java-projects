package umh.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class PDAParameters implements Serializable
{
	private static final long serialVersionUID = 2704156939094512451L;

	private String paramName;
	private String text1Ind;
	private String text1Label;
	private String text1Value;
	private String number1Ind;
	private String number1Label;
	private Double number1Value;
	private String isActive;
	private Date createDate;
	private Date updateDate;

	public String getParamName() {
		return paramName;
	}

	public void setParamName(String paramName) {
		this.paramName = paramName;
	}

	public String getText1Label() {
		return text1Label;
	}

	public void setText1Label(String text1Label) {
		this.text1Label = text1Label;
	}

	public String getText1Value() {
		return text1Value;
	}

	public void setText1Value(String text1Value) {
		this.text1Value = text1Value;
	}

	public String getNumber1Label() {
		return number1Label;
	}

	public void setNumber1Label(String number1Label) {
		this.number1Label = number1Label;
	}

	public Double getNumber1Value() {
		return number1Value;
	}

	public void setNumber1Value(Double number1Value) {
		this.number1Value = number1Value;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}
	
	public String getText1Ind() {
		return text1Ind;
	}

	public void setText1Ind(String text1Ind) {
		this.text1Ind = text1Ind;
	}

	public String getNumber1Ind() {
		return number1Ind;
	}

	public void setNumber1Ind(String number1Ind) {
		this.number1Ind = number1Ind;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof PDAParameters)) {
			return false;
		}

		PDAParameters castOther = (PDAParameters) other;
		return new EqualsBuilder()
		          .append(getParamName(), castOther.getParamName())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getParamName())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("paramName", getParamName())
        .append("text1Label", getText1Label())
        .append("text1Value", getText1Value())
        .append("number1Label", getNumber1Label())
        .append("number1Value", getNumber1Value())
        .toString();
	}
}
