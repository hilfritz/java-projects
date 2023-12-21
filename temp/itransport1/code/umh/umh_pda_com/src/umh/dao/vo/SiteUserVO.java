package umh.dao.vo;

import umh.dao.entity.SiteUser;

public class SiteUserVO extends SiteUser implements InterfaceVO
{
	//temporary field
	private String siteid;

	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}

	public String getSiteid() {
		return siteid;
	}
	
	
}
