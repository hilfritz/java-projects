package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Comparator;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatGroupFuncAssoc implements Serializable
{
	private static final long serialVersionUID = -3264492932572162698L;

	private StatGroupFuncAssocPK statGroupFuncAssocPK;
	private Integer orderNo;
	private StatGroup statGroup;
	private StatFunc statFunc;

	public StatGroupFuncAssoc()
	{}

	public StatGroupFuncAssoc(Long groupId, Long funcId)
	{
		statGroupFuncAssocPK = new StatGroupFuncAssocPK();
		statGroupFuncAssocPK.setGroupId(groupId);
		statGroupFuncAssocPK.setFuncId(funcId);
	}

	public StatGroupFuncAssocPK getStatGroupFuncAssocPK() {
		return statGroupFuncAssocPK;
	}

	public void setStatGroupFuncAssocPK(StatGroupFuncAssocPK statGroupFuncAssocPK) {
		this.statGroupFuncAssocPK = statGroupFuncAssocPK;
	}

	public Integer getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(Integer orderNo) {
		this.orderNo = orderNo;
	}

	public StatGroup getStatGroup() {
		return statGroup;
	}

	public void setStatGroup(StatGroup statGroup) {
		this.statGroup = statGroup;
	}

	public StatFunc getStatFunc() {
		return statFunc;
	}

	public void setStatFunc(StatFunc statFunc) {
		this.statFunc = statFunc;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatGroupFuncAssoc)) {
			return false;
		}

		StatGroupFuncAssoc castOther = (StatGroupFuncAssoc) other;
		return new EqualsBuilder()
        		  .append(getStatGroupFuncAssocPK(), castOther.getStatGroupFuncAssocPK())
        		  .append(getOrderNo(), castOther.getOrderNo())
				  .append(getStatGroup(), castOther.getStatGroup())
				  .append(getStatFunc(), castOther.getStatFunc())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
	       	   .append(getStatGroupFuncAssocPK())
	       	   .append(getOrderNo())
		       .append(getStatGroup())
		       .append(getStatFunc())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("statGroupFuncAssocPK", getStatGroupFuncAssocPK())
        .append("orderNo", getOrderNo())
		.append("statGroup", getStatGroup())
		.append("statFunc", getStatFunc())
        .toString();
	}

	public static final Comparator SORT_BY_ORDERNO = new Comparator() 
	{
		public synchronized int compare(Object obj1, Object obj2) 
		{
			StatGroupFuncAssoc e1 = (StatGroupFuncAssoc) obj1;
			StatGroupFuncAssoc e2 = (StatGroupFuncAssoc) obj2;

			if (e1 != null && e1.getOrderNo() != null && e2 != null && e2.getOrderNo() != null )
			{
				return e1.getOrderNo().compareTo(e2.getOrderNo());
			}
			return 0;
		}
	};
}
