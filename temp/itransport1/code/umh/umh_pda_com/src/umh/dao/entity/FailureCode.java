package umh.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import umh.dao.vo.BaseVO;

public class FailureCode extends BaseVO implements Serializable 
{
	private static final long serialVersionUID = -2233863985056306892L;

	private String rowstamp;
    private String failurecode;
    private String description;
    private Double ldkey;
    private String orgid;
    private String siteid;
    private String eqptFault;

    /** default constructor */
    public FailureCode() {
    }

    public String getRowstamp() {
        return this.rowstamp;
    }
    
    public void setRowstamp(String rowstamp) {
        this.rowstamp = rowstamp;
    }

    public String getFailurecode() {
        return this.failurecode;
    }
    
    public void setFailurecode(String failurecode) {
        this.failurecode = failurecode;
    }

    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }

    public Double getLdkey() {
        return this.ldkey;
    }

    public void setLdkey(Double ldkey) {
        this.ldkey = ldkey;
    }

    public String getOrgid() {
        return this.orgid;
    }
   
    public void setOrgid(String orgid) {
        this.orgid = orgid;
    }

    public String getSiteid() {
        return this.siteid;
    }

    public void setSiteid(String siteid) {
        this.siteid = siteid;
    }

    public String getEqptFault() {
        return this.eqptFault;
    }
    
    public void setEqptFault(String eqptFault) {
        this.eqptFault = eqptFault;
    }

   public boolean equals(Object other) 
   {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof FailureCode) ) return false;
		 FailureCode castOther = ( FailureCode ) other; 
         
		 return new EqualsBuilder()
         .append(getFailurecode(), castOther.getFailurecode())
         .append(getDescription(), castOther.getDescription())
         .append(getLdkey(), castOther.getLdkey())
         .append(getOrgid(), castOther.getOrgid())
         .append(getSiteid(), castOther.getSiteid())
         .append(getEqptFault(), castOther.getEqptFault())
         .isEquals();
   }
   
   public int hashCode() 
   {
		return new HashCodeBuilder()
		       .append(getFailurecode())
		       .append(getDescription())
		       .append(getLdkey())
		       .append(getOrgid())
		       .append(getSiteid())
		       .append(getEqptFault())
		       .toHashCode();
   }
}

