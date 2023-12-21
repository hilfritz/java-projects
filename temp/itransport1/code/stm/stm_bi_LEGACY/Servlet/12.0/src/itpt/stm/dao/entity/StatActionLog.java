package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatActionLog implements Serializable
{
	private static final long serialVersionUID = 5585033605979511922L;

	private StatActionLogPK statActionLogPK;
	private String actionDetail;

	public StatActionLogPK getStatActionLogPK() {
		return statActionLogPK;
	}

	public void setStatActionLogPK(StatActionLogPK statActionLogPK) {
		this.statActionLogPK = statActionLogPK;
	}

	public String getActionDetail() {
		return actionDetail;
	}

	public void setActionDetail(String actionDetail) {
		this.actionDetail = actionDetail;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatActionLog)) {
			return false;
		}

		StatActionLog castOther = (StatActionLog) other;
		return new EqualsBuilder()
		          .append(getStatActionLogPK().getUserId(), castOther.getStatActionLogPK().getUserId())
		          .append(getStatActionLogPK().getActionTime(), castOther.getStatActionLogPK().getActionTime())
		          .append(getActionDetail(), castOther.getActionDetail())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getStatActionLogPK().getUserId())
		       .append(getStatActionLogPK().getActionTime())
		       .append(getActionDetail())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("userId", getStatActionLogPK().getUserId())
        .append("actionTime", getStatActionLogPK().getActionTime())
        .append("actionDetail", getActionDetail())
        .toString();
	}
	
}
