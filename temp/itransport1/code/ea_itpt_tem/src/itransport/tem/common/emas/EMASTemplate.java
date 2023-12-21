package itransport.tem.common.emas;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

public class EMASTemplate implements Serializable {

	private static final long serialVersionUID = 7921385141313002590L;

	private int templateId;
	private String vmsType;
	private int noOfTextLine;
	private int line1Length;
	private int line2Length;
	private int line3Length;
	private int line4Length;
	private int line5Length;
	private int line6Length;
	private String linesPadding;

	public int getTemplateId() {
		return this.templateId;
	}

	public void setTemplateId(int templateId) {
		this.templateId = templateId;
	}

	public String getVmsType() {
		return this.vmsType;
	}

	public void setVmsType(String vmsType) {
		this.vmsType = vmsType;
	}

	public int getNoOfTextLine() {
		return this.noOfTextLine;
	}

	public void setNoOfTextLine(int noOfTextLine) {
		this.noOfTextLine = noOfTextLine;
	}

	public int getLine1Length() {
		return this.line1Length;
	}

	public void setLine1Length(int line1Length) {
		this.line1Length = line1Length;
	}

	public int getLine2Length() {
		return this.line2Length;
	}

	public void setLine2Length(int line2Length) {
		this.line2Length = line2Length;
	}

	public int getLine3Length() {
		return this.line3Length;
	}

	public void setLine3Length(int line3Length) {
		this.line3Length = line3Length;
	}

	public int getLine4Length() {
		return this.line4Length;
	}

	public void setLine4Length(int line4Length) {
		this.line4Length = line4Length;
	}

	public int getLine5Length() {
		return this.line5Length;
	}

	public void setLine5Length(int line5Length) {
		this.line5Length = line5Length;
	}

	public int getLine6Length() {
		return this.line6Length;
	}

	public void setLine6Length(int line6Length) {
		this.line6Length = line6Length;
	}

	public String getLinesPadding() {
		return linesPadding;
	}

	public void setLinesPadding(String linesPadding) {
		this.linesPadding = linesPadding;
	}

	public int getLineByIndex(int index) {
		if (index + 1 == 1) {
			return getLine1Length();
		} else if (index + 1 == 2) {
			return getLine2Length();
		} else if (index + 1 == 3) {
			return getLine3Length();
		} else if (index + 1 == 4) {
			return getLine4Length();
		} else if (index + 1 == 5) {
			return getLine5Length();
		} else if (index + 1 == 6) {
			return getLine6Length();
		}

		return 0;
	}

	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof EMASTemplate)) {
			return false;
		}
		EMASTemplate castOther = (EMASTemplate) other;
		return new EqualsBuilder().append(this.getTemplateId(), castOther.getTemplateId()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getTemplateId()).toHashCode();
	}

	public String toString() {
		return new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE).append("templateId", getTemplateId())
				.append("vmsType", getVmsType()).append("noOfTextLine", getNoOfTextLine())
				.append("line1Length", getLine1Length()).append("line2Length", getLine2Length())
				.append("line3Length", getLine3Length()).append("line4Length", getLine4Length())
				.append("line5Length", getLine5Length()).append("line6Length", getLine6Length())
				.append("linesPadding", getLinesPadding()).toString();
	}

}
