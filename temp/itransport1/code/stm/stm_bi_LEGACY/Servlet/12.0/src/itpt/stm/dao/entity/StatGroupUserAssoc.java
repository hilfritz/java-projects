package itpt.stm.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatGroupUserAssoc implements Serializable
{
	private static final long serialVersionUID = -6452946395052865403L;

	private StatGroupUserAssocPK statGroupUserAssocPK;
	private StatUser statUser;
	private StatGroup statGroup;
	
	public StatGroupUserAssoc()
	{}

	public StatGroupUserAssoc(Long userId, Long groupId)
	{
		statGroupUserAssocPK = new StatGroupUserAssocPK();
		statGroupUserAssocPK.setUserId(userId);
		statGroupUserAssocPK.setGroupId(groupId);
	}

	public StatGroupUserAssocPK getStatGroupUserAssocPK() {
		return statGroupUserAssocPK;
	}

	public void setStatGroupUserAssocPK(StatGroupUserAssocPK statGroupUserAssocPK) {
		this.statGroupUserAssocPK = statGroupUserAssocPK;
	}

	public StatUser getStatUser() {
		return statUser;
	}

	public void setStatUser(StatUser statUser) {
		this.statUser = statUser;
	}

	public StatGroup getStatGroup() {
		return statGroup;
	}

	public void setStatGroup(StatGroup statGroup) {
		this.statGroup = statGroup;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatGroupUserAssoc)) {
			return false;
		}

		StatGroupUserAssoc castOther = (StatGroupUserAssoc) other;
		return new EqualsBuilder()
		          .append(getStatGroupUserAssocPK(), castOther.getStatGroupUserAssocPK())
		          .append(getStatUser(), castOther.getStatUser())
		          .append(getStatGroup(), castOther.getStatGroup())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getStatGroupUserAssocPK())
		       .append(getStatUser())
		       .append(getStatGroup())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
		.append(getStatGroupUserAssocPK())
		.append(getStatUser())
		.append(getStatGroup())
        .toString();
	}
}
