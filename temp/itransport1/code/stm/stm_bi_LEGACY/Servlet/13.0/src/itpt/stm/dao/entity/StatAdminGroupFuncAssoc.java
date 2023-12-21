package itpt.stm.dao.entity;

import java.io.Serializable;
import java.util.Comparator;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class StatAdminGroupFuncAssoc implements Serializable
{
	private static final long serialVersionUID = 235676728870671718L;

	private StatAdminGroupFuncAssocPK statAdminGroupFuncAssocPK;
	private Integer orderNo;
	private StatGroup statGroup;
	private StatAdminFunc statAdminFunc;

	public StatAdminGroupFuncAssoc()
	{}

	public StatAdminGroupFuncAssoc(Long groupId, Long funcId)
	{
		statAdminGroupFuncAssocPK = new StatAdminGroupFuncAssocPK();
		statAdminGroupFuncAssocPK.setGroupId(groupId);
		statAdminGroupFuncAssocPK.setFuncId(funcId);
	}

	public StatAdminGroupFuncAssocPK getStatAdminGroupFuncAssocPK() {
		return statAdminGroupFuncAssocPK;
	}

	public void setStatAdminGroupFuncAssocPK(StatAdminGroupFuncAssocPK statAdminGroupFuncAssocPK) {
		this.statAdminGroupFuncAssocPK = statAdminGroupFuncAssocPK;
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

	public StatAdminFunc getStatAdminFunc() {
		return statAdminFunc;
	}

	public void setStatAdminFunc(StatAdminFunc statAdminFunc) {
		this.statAdminFunc = statAdminFunc;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof StatAdminGroupFuncAssoc)) {
			return false;
		}

		StatAdminGroupFuncAssoc castOther = (StatAdminGroupFuncAssoc) other;
		return new EqualsBuilder()
        		  .append(getStatAdminGroupFuncAssocPK(), castOther.getStatAdminGroupFuncAssocPK())
        		  .append(getOrderNo(), castOther.getOrderNo())
				  .append(getStatGroup(), castOther.getStatGroup())
				  .append(getStatAdminFunc(), castOther.getStatAdminFunc())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
	       	   .append(getStatAdminGroupFuncAssocPK())
	       	   .append(getOrderNo())
		       .append(getStatGroup())
		       .append(getStatAdminFunc())
		       .toHashCode();
	}

	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("statAdminGroupFuncAssocPK", getStatAdminGroupFuncAssocPK())
        .append("orderNo", getOrderNo())
		.append("statGroup", getStatGroup())
		.append("statAdminFunc", getStatAdminFunc())
        .toString();
	}

	public static final Comparator SORT_BY_ORDERNO = new Comparator() 
	{
		public synchronized int compare(Object obj1, Object obj2) 
		{
			StatAdminGroupFuncAssoc e1 = (StatAdminGroupFuncAssoc) obj1;
			StatAdminGroupFuncAssoc e2 = (StatAdminGroupFuncAssoc) obj2;

			if (e1 != null && e1.getOrderNo() != null && e2 != null && e2.getOrderNo() != null )
			{
				return e1.getOrderNo().compareTo(e2.getOrderNo());
			}
			return 0;
		}
	};
}
