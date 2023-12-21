package itpt.stm.commons;

import java.util.Set;

import itpt.stm.dao.vo.StatUserVO;


/**
 * This class to hold a session object
 *
 */
public class STMSession 
{
	private StatUserVO user;
	private Set groups;

	//Don't know yet whether these variables below are really in used or not
	private String totalbox;
	private String totalph;
	private String arminfo;
	private String selEwy;
	private String selInc;
	private String selStartDate;
	private String selStartHour;
	private String selEndDate;
	private String selEndHour;
	private String routegroup;
	private String filename;
	private String routedir;
	private String lastdate;
	private String routedesc;
	private String routedver;

	public StatUserVO getUser() {
		return user;
	}

	public void setUser(StatUserVO user) {
		this.user = user;
	}

	public Set getGroups() {
		return groups;
	}

	public void setGroups(Set groups) {
		this.groups = groups;
	}

	//Don't know what is the purpose of these variables below
	public String getTotalbox() {
		return totalbox;
	}

	public void setTotalbox(String totalbox) {
		this.totalbox = totalbox;
	}

	public String getTotalph() {
		return totalph;
	}

	public void setTotalph(String totalph) {
		this.totalph = totalph;
	}

	public String getArminfo() {
		return arminfo;
	}

	public void setArminfo(String arminfo) {
		this.arminfo = arminfo;
	}

	public String getSelEwy() {
		return selEwy;
	}

	public void setSelEwy(String selEwy) {
		this.selEwy = selEwy;
	}

	public String getSelInc() {
		return selInc;
	}

	public void setSelInc(String selInc) {
		this.selInc = selInc;
	}

	public String getSelStartDate() {
		return selStartDate;
	}

	public void setSelStartDate(String selStartDate) {
		this.selStartDate = selStartDate;
	}

	public String getSelStartHour() {
		return selStartHour;
	}

	public void setSelStartHour(String selStartHour) {
		this.selStartHour = selStartHour;
	}

	public String getSelEndDate() {
		return selEndDate;
	}

	public void setSelEndDate(String selEndDate) {
		this.selEndDate = selEndDate;
	}

	public String getSelEndHour() {
		return selEndHour;
	}

	public void setSelEndHour(String selEndHour) {
		this.selEndHour = selEndHour;
	}

	public String getRoutegroup() {
		return routegroup;
	}

	public void setRoutegroup(String routegroup) {
		this.routegroup = routegroup;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getRoutedir() {
		return routedir;
	}

	public void setRoutedir(String routedir) {
		this.routedir = routedir;
	}

	public String getLastdate() {
		return lastdate;
	}

	public void setLastdate(String lastdate) {
		this.lastdate = lastdate;
	}

	public String getRoutedesc() {
		return routedesc;
	}

	public void setRoutedesc(String routedesc) {
		this.routedesc = routedesc;
	}

	public String getRoutedver() {
		return routedver;
	}

	public void setRoutedver(String routedver) {
		this.routedver = routedver;
	}
}
