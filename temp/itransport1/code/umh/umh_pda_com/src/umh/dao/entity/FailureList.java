package umh.dao.entity;

import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import umh.dao.vo.BaseVO;

public class FailureList extends BaseVO implements java.io.Serializable 
{
	private static final long serialVersionUID = -7073781417093850015L;
	
	private String rowstamp;
    private Long failurelist;
    private String failurecode;
    private Long parent;
    private String type;
    private String orgid;
    private String toItpt;
    private String siteid;
    private String modifiedBy;
    private Date modifiedDt;
    private String isDisabled;
    private Integer priority;
    private String fcToItpt;
    private String eqptFault;

    /** default constructor */
    public FailureList() {
    }

    public String getRowstamp() {
        return this.rowstamp;
    }
    
    public void setRowstamp(String rowstamp) {
        this.rowstamp = rowstamp;
    }

    public Long getFailurelist() {
        return this.failurelist;
    }
    
    public void setFailurelist(Long failurelist) {
        this.failurelist = failurelist;
    }

    public String getFailurecode() {
        return this.failurecode;
    }
    
    public void setFailurecode(String failurecode) {
        this.failurecode = failurecode;
    }

    public Long getParent() {
        return this.parent;
    }
    
    public void setParent(Long parent) {
        this.parent = parent;
    }

    public String getType() {
        return this.type;
    }
    
    public void setType(String type) {
        this.type = type;
    }

    public String getOrgid() {
        return this.orgid;
    }
    
    public void setOrgid(String orgid) {
        this.orgid = orgid;
    }

    public String getToItpt() {
        return this.toItpt;
    }
    
    public void setToItpt(String toItpt) {
        this.toItpt = toItpt;
    }

    public String getSiteid() {
        return this.siteid;
    }
    
    public void setSiteid(String siteid) {
        this.siteid = siteid;
    }

    public String getModifiedBy() {
        return this.modifiedBy;
    }
    
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public Date getModifiedDt() {
        return this.modifiedDt;
    }
    
    public void setModifiedDt(Date modifiedDt) {
        this.modifiedDt = modifiedDt;
    }

    public String getIsDisabled() {
        return this.isDisabled;
    }
    
    public void setIsDisabled(String isDisabled) {
        this.isDisabled = isDisabled;
    }

    public Integer getPriority() {
        return this.priority;
    }
    
    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public String getFcToItpt() {
        return this.fcToItpt;
    }
    
    public void setFcToItpt(String fcToItpt) {
        this.fcToItpt = fcToItpt;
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
		 if ( !(other instanceof FailureList) ) return false;
		 FailureList castOther = ( FailureList ) other; 
         
		 return new EqualsBuilder()
	        .append(getFailurelist(), castOther.getFailurelist())
	        .append(getFailurecode(), castOther.getFailurecode())
	        .append(getParent(), castOther.getParent())
	        .append(getType(), castOther.getType())
	        .append(getOrgid(), castOther.getOrgid())
	        .append(getToItpt(), castOther.getToItpt())
	        .append(getSiteid(), castOther.getSiteid())
	        .append(getModifiedBy(), castOther.getModifiedBy())
	        .append(getModifiedDt(), castOther.getModifiedDt())
	        .append(getIsDisabled(), castOther.getIsDisabled())
	        .append(getPriority(), castOther.getPriority())
	        .append(getFcToItpt(), castOther.getFcToItpt())
	        .append(getEqptFault(), castOther.getEqptFault())
	        .isEquals();
   }
   
   public int hashCode() 
   {
	   return new HashCodeBuilder()
       .append(getFailurelist())
       .append(getFailurecode())
       .append(getParent())
       .append(getType())
       .append(getOrgid())
       .append(getToItpt())
       .append(getSiteid())
       .append(getModifiedBy())
       .append(getModifiedDt())
       .append(getIsDisabled())
       .append(getPriority())
       .append(getFcToItpt())
       .append(getEqptFault())
       .toHashCode();
   }   

}
