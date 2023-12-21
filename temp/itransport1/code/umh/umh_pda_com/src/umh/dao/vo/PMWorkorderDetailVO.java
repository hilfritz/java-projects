package umh.dao.vo;

import java.util.Date;

import umh.common.exception.DateFormatException;
import umh.common.util.DateUtil;

/**
 * 1.WO Number
 * 2.Task WO Number 
 * 3.Equipment ID 
 * 3.a.Equipment RFID 
 * 4.Equipment Type
 * 5.Location 
 * 6.Actual Service Date/Time 
 * 7.Actual Completion Date/Time 
 * 8.Defect Found Check 
 * 9.Defect Found remarks 
 * 10.Reproted failure class
 * 11.Contractor Name
 * 12.Checksum (?)
 *
 *
 * ACTUAL REPAIR TIME
 * man_jobdone_tm = row.GetValue("MAN_JOBDONE_TM")
 * man_inprg_tm = row.GetValue("MAN_INPRG_TM")
 * 
 * 	If (isNull(man_inprg_tm) Or isNull(man_jobdone_tm) Or (man_inprg_tm="") Or (man_jobdone_tm=""))Then
 * 	Else
 * 		totalMins = DateDiff("n", man_inprg_tm, man_jobdone_tm)
 * 
 * 		numMins = totalMins Mod 60
 * 
 * 		numHrs = (totalMins - numMins)/60
 * 
 * 		If (numMins>9)Then
 * 		    TaggedText = numHrs & ":" & numMins
 * 		Else
 * 			TaggedText = numHrs & ":0" & numMins	
 * 		End If
 * 
 *  End If
 * 
 *
 *
 */
public class PMWorkorderDetailVO extends BaseVO implements InterfaceVO
{
	private String wonum;
	private String parent;
	private String eqnum;
	private String eqptrfid;
	private String eqptTyp;
	private String location;
	private String siteid;
	private Date actStrtPmDt;
	private Date actCompPmDt;
	private String defectFound;
	private String defectFoundRmk;
	private String failurecode;
	private String engineer;
	private String rmk;
	private String status;

	public String getWonum() {
		return wonum;
	}

	public void setWonum(String wonum) {
		this.wonum = wonum;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	public String getEqnum() {
		return eqnum;
	}

	public void setEqnum(String eqnum) {
		this.eqnum = eqnum;
	}

	public String getEqptrfid() {
		return eqptrfid;
	}

	public void setEqptrfid(String eqptrfid) {
		this.eqptrfid = eqptrfid;
	}

	public String getEqptTyp() {
		return eqptTyp;
	}

	public void setEqptTyp(String eqptTyp) {
		this.eqptTyp = eqptTyp;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}

	public String getSiteid() {
		return siteid;
	}

	public String getActStrtPmDtStr() 
	{
		if (actStrtPmDt == null)
			return "";

		try
		{
			return DateUtil.toString(actStrtPmDt, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try {
				return DateUtil.toString(actStrtPmDt, DateUtil.ORACLE_FORMAT);
			} catch (DateFormatException e1) {
				e1.printStackTrace();
			}
		}
		return "";
	}

	public void setActStrtPmDt(Date actStrtPmDt) {
		this.actStrtPmDt = actStrtPmDt;
	}

	public Date getActStrtPmDt() {
		return actStrtPmDt;
	}

	public Date getActCompPmDt() {
		return actCompPmDt;
	}

	public String getActCompPmDtStr() 
	{
		if (actCompPmDt == null)
			return "";

		try
		{
			return DateUtil.toString(actCompPmDt, DateUtil.DATETIME_FORMAT);
		}
		catch(DateFormatException e)
		{
			try {
				return DateUtil.toString(actCompPmDt, DateUtil.ORACLE_FORMAT);
			} catch (DateFormatException e1) {
				e1.printStackTrace();
			}
		}
		return "";
	}

	public void setActCompPmDt(Date actCompPmDt) {
		this.actCompPmDt = actCompPmDt;
	}

	public String getDefectFound() {
		if ("Y".equalsIgnoreCase(this.defectFound))
		{
			return "true";
		}
		else
		{
			return "false";
		}
		//return defectFound;
	}

	public void setDefectFound(String defectFound) {
		if ("true".equalsIgnoreCase(defectFound) || "Y".equalsIgnoreCase(defectFound))
		{
			this.defectFound = "Y";
		}
		else
		{
			this.defectFound = "N";
		}
	}

	public String getDefectFoundRmk() 
	{
		return this.defectFoundRmk;
	}

	public void setDefectFoundRmk(String defectFoundRmk) {
		this.defectFoundRmk = defectFoundRmk;
	}

	public String getFailurecode() {
		return failurecode;
	}

	public void setFailurecode(String failurecode) {
		this.failurecode = failurecode;
	}

	public String getEngineer() {
		return engineer;
	}

	public void setEngineer(String engineer) {
		this.engineer = engineer;
	}

	public void setRmk(String rmk) {
		this.rmk = rmk;
	}

	public String getRmk() {
		return rmk;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}
}
