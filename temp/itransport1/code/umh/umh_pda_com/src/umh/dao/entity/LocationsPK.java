package umh.dao.entity;

import java.io.Serializable;

public class LocationsPK  implements Serializable 
{
	private static final long serialVersionUID = -3205010883934579834L;

	private String location;
    private String siteid;
    private String orgid;

	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getSiteid() {
		return siteid;
	}
	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}
	public String getOrgid() {
		return orgid;
	}
	public void setOrgid(String orgid) {
		this.orgid = orgid;
	}
    
    
}
