package umh.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import umh.dao.vo.BaseVO;

public class SiteUser extends BaseVO  implements Serializable 
{
	private static final long serialVersionUID = -7444021587467858386L;

	private String rowstamp;
	private Site site;
    private String username;
    private String orgid;
    private String laborcode;

   
    public Site getSite() {
        return this.site;
    }
    
    public void setSite(Site site) {
        this.site = site;
    }

    public String getUsername() {
        return this.username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }

    public String getOrgid() {
        return this.orgid;
    }
    
    public void setOrgid(String orgid) {
        this.orgid = orgid;
    }

    public String getLaborcode() {
        return this.laborcode;
    }
    
    public void setLaborcode(String laborcode) {
        this.laborcode = laborcode;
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
		 if ( !(other instanceof SiteUser) ) 
			 return false;

		 SiteUser castOther = ( SiteUser ) other; 
		 return new EqualsBuilder()
         .append(getUsername(), castOther.getUsername())
         .append(getOrgid(), castOther.getOrgid())
         .append(getLaborcode(), castOther.getLaborcode())
         .isEquals();
   }
   
    public int hashCode() 
    {
 		return new HashCodeBuilder()
 		       .append(getUsername())
 		       .append(getOrgid())
 		       .append(getLaborcode())
 		       .toHashCode();
    }
}
