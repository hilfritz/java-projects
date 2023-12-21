package umh.dao.vo;

import java.util.Date;

import umh.common.exception.DateFormatException;
import umh.common.util.DateUtil;

public class CMWorkorderVO implements InterfaceVO
{
	private String wonum;
	private String eqnum;
	private String eqptTyp;
	private Date faultDetectDt;
	private Date reportdate;
	private Double taskid;
	private String parent;
	private String location;
	private String siteid;
	private String pmTyp;

	public String getWonum() {
		return wonum;
	}

	public void setWonum(String wonum) {
		this.wonum = wonum;
	}

	public String getEqnum() {
		return eqnum;
	}

	public void setEqnum(String eqnum) {
		this.eqnum = eqnum;
	}

	public String getEqptTyp() {
		return eqptTyp;
	}

	public void setEqptTyp(String eqptTyp) {
		this.eqptTyp = eqptTyp;
	}

	public Date getFaultDetectDt() 
	{
		return this.faultDetectDt;
	}

	public String getFaultDetectDtStr() 
	{
		try
		{
			return DateUtil.toString(faultDetectDt, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			e.printStackTrace();
		}
		return "";
	}

	public void setFaultDetectDt(Date faultDetectDt) 
	{
		this.faultDetectDt = faultDetectDt;
	}

	public Date getReportdate() 
	{
		return this.reportdate;
	}

	public String getReportdateStr() 
	{
		try
		{
			return DateUtil.toString(reportdate, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			e.printStackTrace();
		}
		return "";
	}

	public void setReportdate(Date reportdate) {
		this.reportdate = reportdate;
	}

	public Double getTaskid() {
		return taskid;
	}

	public void setTaskid(Double taskid) {
		this.taskid = taskid;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	public String getParent() {
		return parent;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getLocation() {
		return location;
	}

	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}

	public String getSiteid() {
		return siteid;
	}

	public void setPmTyp(String pmTyp) {
		this.pmTyp = pmTyp;
	}

	public String getPmTyp() {
		return pmTyp;
	}
}
