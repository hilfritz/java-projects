package umh.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

public class Worktype implements Serializable
{
	private static final long serialVersionUID = 7907385274206858250L;
	
	 private String worktype;
     private String wtypedesc;
     private String promptfail;
     private String promptdown;
     private String orgid;
     private String rowstamp;
     
     public String getWorktype() {
         return this.worktype;
     }
     
     public void setWorktype(String worktype) {
         this.worktype = worktype;
     }

     public String getWtypedesc() {
         return this.wtypedesc;
     }
     
     public void setWtypedesc(String wtypedesc) {
         this.wtypedesc = wtypedesc;
     }

     public String getPromptfail() {
         return this.promptfail;
     }
     
     public void setPromptfail(String promptfail) {
         this.promptfail = promptfail;
     }

     public String getPromptdown() {
         return this.promptdown;
     }
     
     public void setPromptdown(String promptdown) {
         this.promptdown = promptdown;
     }

     public String getOrgid() {
         return this.orgid;
     }
     
     public void setOrgid(String orgid) {
         this.orgid = orgid;
     }

     public String getRowstamp() {
         return this.rowstamp;
     }
     
     public void setRowstamp(String rowstamp) {
         this.rowstamp = rowstamp;
     }
    

    public boolean equals(Object other) 
    {
    	if ( (this == other ) ) return true;
 		if ( (other == null ) ) return false;
 		if ( !(other instanceof Worktype) ) 
 			return false;
 		
 		Worktype castOther = ( Worktype ) other; 
          
 		 return new EqualsBuilder()
 		        .append(getWorktype(), castOther.getWorktype())
 		        .append(getWtypedesc(), castOther.getWtypedesc())
 		        .append(getPromptfail(), castOther.getPromptfail())
 		        .append(getPromptdown(), castOther.getPromptdown())
 		        .append(getOrgid(), castOther.getOrgid())
 		        .append(getRowstamp(), castOther.getRowstamp())
 		        .isEquals();
    }
    
    public int hashCode() 
    {
    	return new HashCodeBuilder()
        .append(getWorktype())
        .append(getWtypedesc())
        .append(getPromptfail())
        .append(getPromptdown())
        .append(getOrgid())
        .toHashCode();
    }
    
    public String toString() 
	{
		return new ToStringBuilder(this)
		       .append("worktype", getWorktype())
		       .append("worktypeDesc", getWtypedesc())
		       .append("promptFail", getPromptfail())
		       .append("getPromptdown", getPromptdown())
		       .append("orgId", getOrgid())
		       .append("rowStamp", getRowstamp())
		       .toString();
	}
}
