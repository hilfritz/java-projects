package umh.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import umh.dao.vo.BaseVO;

public class Site extends BaseVO implements Serializable 
{
	private static final long serialVersionUID = -6773192481894284941L;
	
	private String siteid;
    private String description;
    private String disabled;
    private Integer ldkey;
    private String enterby;
    private Date enterdate;
    private String changeby;
    private Date changedate;
    private String orgid;
    private String shiptolaborcode;
    private String billtolaborcode;
    private String shiptoaddresscode;
    private String billtoaddresscode;
    private String primarysystem;
    private String rowstamp;

    public String getSiteid() {
        return this.siteid;
    }
    
    public void setSiteid(String siteid) {
        this.siteid = siteid;
    }

    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDisabled() {
        return this.disabled;
    }
    
    public void setDisabled(String disabled) {
        this.disabled = disabled;
    }

    public Integer getLdkey() {
        return this.ldkey;
    }
    
    public void setLdkey(Integer ldkey) {
        this.ldkey = ldkey;
    }

    public String getEnterby() {
        return this.enterby;
    }
    
    public void setEnterby(String enterby) {
        this.enterby = enterby;
    }

    public Date getEnterdate() {
        return this.enterdate;
    }
    
    public void setEnterdate(Date enterdate) {
        this.enterdate = enterdate;
    }

    public String getChangeby() {
        return this.changeby;
    }
    
    public void setChangeby(String changeby) {
        this.changeby = changeby;
    }

    public Date getChangedate() {
        return this.changedate;
    }
    
    public void setChangedate(Date changedate) {
        this.changedate = changedate;
    }

    public String getOrgid() {
        return this.orgid;
    }
    
    public void setOrgid(String orgid) {
        this.orgid = orgid;
    }

    public String getShiptolaborcode() {
        return this.shiptolaborcode;
    }
    
    public void setShiptolaborcode(String shiptolaborcode) {
        this.shiptolaborcode = shiptolaborcode;
    }

    public String getBilltolaborcode() {
        return this.billtolaborcode;
    }
    
    public void setBilltolaborcode(String billtolaborcode) {
        this.billtolaborcode = billtolaborcode;
    }

    public String getShiptoaddresscode() {
        return this.shiptoaddresscode;
    }
    
    public void setShiptoaddresscode(String shiptoaddresscode) {
        this.shiptoaddresscode = shiptoaddresscode;
    }

    public String getBilltoaddresscode() {
        return this.billtoaddresscode;
    }
    
    public void setBilltoaddresscode(String billtoaddresscode) {
        this.billtoaddresscode = billtoaddresscode;
    }

    public String getPrimarysystem() {
        return this.primarysystem;
    }
    
    public void setPrimarysystem(String primarysystem) {
        this.primarysystem = primarysystem;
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
		 if ( !(other instanceof Site) ) return false;
		 Site castOther = ( Site ) other; 

		 return new EqualsBuilder()
         .append(getSiteid(), castOther.getSiteid())
         .append(getDescription(), castOther.getDescription())
         .append(getDisabled(), castOther.getDisabled())
         .append(getLdkey(), castOther.getLdkey())
         .append(getEnterby(), castOther.getEnterby())
         .append(getEnterdate(), castOther.getEnterdate())
         .append(getChangeby(), castOther.getChangeby())
         .append(getChangedate(), castOther.getChangedate())
         .append(getOrgid(), castOther.getOrgid())
         .append(getOrgid(), castOther.getOrgid())
         .append(getShiptolaborcode(), castOther.getShiptolaborcode())
         .append(getBilltolaborcode(), castOther.getBilltolaborcode())
         .append(getShiptoaddresscode(), castOther.getShiptoaddresscode())
         .append(getBilltoaddresscode(), castOther.getBilltoaddresscode())
         .append(getPrimarysystem(), castOther.getPrimarysystem())
         .isEquals();
   }
   
	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getSiteid())
		       .append(getDescription())
		       .append(getDisabled())
		       .append(getLdkey())
		       .append(getEnterby())
		       .append(getEnterdate())
		       .append(getChangeby())
		       .append(getChangedate())
		       .append(getOrgid())
		       .append(getOrgid())
		       .append(getShiptolaborcode())
		       .append(getBilltolaborcode())
		       .append(getShiptoaddresscode())
		       .append(getBilltoaddresscode())
		       .append(getPrimarysystem())
		       .toHashCode();
	}
}

