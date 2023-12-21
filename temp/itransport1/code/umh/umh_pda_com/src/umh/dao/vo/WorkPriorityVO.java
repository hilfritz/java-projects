package umh.dao.vo;

import umh.dao.entity.WorkPriority;

public class WorkPriorityVO extends WorkPriority 
{
    public void setSiteid(String siteid) {
		this.getCompId().setSiteid(siteid);
	}

    public void setOrgid(String orgid) {
		this.getCompId().setOrgid(orgid);
	}
    
    public void setPriority(Integer priority) {
		this.getCompId().setPriority(priority);
	}
}
