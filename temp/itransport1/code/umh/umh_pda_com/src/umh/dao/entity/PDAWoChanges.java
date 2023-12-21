package umh.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

import umh.dao.vo.BaseVO;

public class PDAWoChanges extends BaseVO implements Serializable 
{
	private static final long serialVersionUID = 8395232787851352269L;

	private Long id; //number(20)
	private String woNum; //varchar2(20)
	private String status; //varchar2(20)
	private Date statusDate;
	private String workType; //varchar2(5)
	private String eqNum; //varchar2(30)
	private String eqptrfid; //varchar2(30)
	private String location; //varchar2(20)
	//private Date failDate;
	private String changeBy; //varchar2(18)
	private Date changeDate;
	private String pmNum; //varchar2(12)
	//private String contract; //varchar2(15)
	private String woPriority; //Number 
	//private String reportedBy; //varchar2(50)
	//private Date reportDate;
	private String problemCode; //varchar2(20)
	//private Date actStart;
	//private Date actFinish;
	private String failureCode; //varchar2(20)
	private String siteId; //varchar2(8)
	private String orgId; //varchar2(8)
	private Integer taskId; //number
	//private String isTask; //varchar2(1)
	private String eqptType; //varchar2(30)
	//private Date notifyDate;
	private Date pdaInprgTm;
	private Date pdaInprgscdTm;
	private Date pdaJobdoneTm;
	private Date pdaJobdonescdTm;
	private String reptFailureCode; //varchar2(20)
	private String reptProblemCode; //varchar2(20)
	//private Date faultDetectDt;
	//private Date schPmDt;
	private String defectFound; //varchar2(1)
	private String rmk; //varchar2(250)
	private Date verDt;
	private String mtVerifyName; //varchar2(50)
	//private String assCtrtNam; //varhcar2(50)
	private String weatherCondSunny; //varchar2(1)
	private String weatherCondDrizz; //varchar2(1)
	private String weatherCondRain; //varchar2(1)
	private String weatherCondHRain; //varchar2(1)
	private String weatherCondLight; //varchar2(1)
	private String weatherCondCloudy; //varchar2(1)
	//private Date pdaAckTm;
	private String weatherCondThund; //varchar2(1)
	private String pdaInprgSimnum;
	private String pdaInprgscdSimnum;
	private String tskCausecode;
	private String tskRemedycode;
	private String syncFlag;
	private Date syncDate;
	private String errorMessage;
	private String pdaJobdoneSimnum;
	private String pdaJobdonescdSimnum;
	private String parent;
	private String defectFoundRmk;
	private String engineer; //varhcar2(50)

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getWoNum() {
		return woNum;
	}
	
	public void setWoNum(String woNum) {
		this.woNum = woNum;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public Date getStatusDate() {
		return statusDate;
	}
	
	public void setStatusDate(Date statusDate) {
		this.statusDate = statusDate;
	}
	
	public String getWorkType() {
		return workType;
	}
	
	public void setWorkType(String workType) {
		this.workType = workType;
	}
	
	public String getEqNum() {
		return eqNum;
	}
	
	public void setEqNum(String eqNum) {
		this.eqNum = eqNum;
	}

	public String getEqptrfid() {
		return eqptrfid;
	}

	public void setEqptrfid(String eqptrfid) {
		this.eqptrfid = eqptrfid;
	}

	public String getLocation() {
		return location;
	}
	
	public void setLocation(String location) {
		this.location = location;
	}
	
	/*public Date getFailDate() {
		return failDate;
	}
	
	public void setFailDate(Date failDate) {
		this.failDate = failDate;
	}*/

	public String getChangeBy() {
		return changeBy;
	}
	
	public void setChangeBy(String changeBy) {
		this.changeBy = changeBy;
	}
	
	public Date getChangeDate() {
		return changeDate;
	}
	
	public void setChangeDate(Date changeDate) {
		this.changeDate = changeDate;
	}
	
	public String getPmNum() {
		return pmNum;
	}
	public void setPmNum(String pmNum) {
		this.pmNum = pmNum;
	}
	
	/*public String getContract() {
		return contract;
	}
	
	public void setContract(String contract) {
		this.contract = contract;
	}*/
	
	public String getWoPriority() {
		return woPriority;
	}
	
	public void setWoPriority(String woPriority) {
		this.woPriority = woPriority;
	}
	
	/*public String getReportedBy() {
		return reportedBy;
	}
	
	public void setReportedBy(String reportedBy) {
		this.reportedBy = reportedBy;
	}
	public Date getReportDate() {
		return reportDate;
	}
	
	public void setReportDate(Date reportDate) {
		this.reportDate = reportDate;
	}*/
	
	public String getProblemCode() {
		return problemCode;
	}
	
	public void setProblemCode(String problemCode) {
		this.problemCode = problemCode;
	}
	
	/*public Date getActStart() {
		return actStart;
	}
	
	public void setActStart(Date actStart) {
		this.actStart = actStart;
	}
	
	public Date getActFinish() {
		return actFinish;
	}
	
	public void setActFinish(Date actFinish) {
		this.actFinish = actFinish;
	}*/
	
	public String getFailureCode() {
		return failureCode;
	}
	
	public void setFailureCode(String failureCode) {
		this.failureCode = failureCode;
	}
	
	public String getSiteId() {
		return siteId;
	}
	
	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	public String getOrgId() {
		return orgId;
	}

	public void setOrgId(String orgId) {
		this.orgId = orgId;
	}
	public Integer getTaskId() {
		return taskId;
	}
	
	public void setTaskId(Integer taskId) {
		this.taskId = taskId;
	}
	
	/*public String getIsTask() {
		return isTask;
	}
	public void setIsTask(String isTask) {
		this.isTask = isTask;
	}*/
	
	public String getEqptType() {
		return eqptType;
	}
	
	public void setEqptType(String eqptType) {
		this.eqptType = eqptType;
	}

	/*public Date getNotifyDate() {
		return notifyDate;
	}

	public void setNotifyDate(Date notifyDate) {
		this.notifyDate = notifyDate;
	}*/

	public Date getPdaInprgTm() {
		return pdaInprgTm;
	}

	public void setPdaInprgTm(Date pdaInprgTm) {
		this.pdaInprgTm = pdaInprgTm;
	}
	
	public Date getPdaInprgscdTm() {
		return pdaInprgscdTm;
	}

	public void setPdaInprgscdTm(Date pdaInprgscdTm) {
		this.pdaInprgscdTm = pdaInprgscdTm;
	}

	public Date getPdaJobdoneTm() {
		return pdaJobdoneTm;
	}

	public void setPdaJobdoneTm(Date pdaJobdoneTm) {
		this.pdaJobdoneTm = pdaJobdoneTm;
	}

	public Date getPdaJobdonescdTm() {
		return pdaJobdonescdTm;
	}

	public void setPdaJobdonescdTm(Date pdaJobdonescdTm) {
		this.pdaJobdonescdTm = pdaJobdonescdTm;
	}

	public String getReptFailureCode() {
		return reptFailureCode;
	}

	public void setReptFailureCode(String reptFailureCode) {
		this.reptFailureCode = reptFailureCode;
	}

	public String getReptProblemCode() {
		return reptProblemCode;
	}

	public void setReptProblemCode(String reptProblemCode) {
		this.reptProblemCode = reptProblemCode;
	}

	/*public Date getFaultDetectDt() {
		return faultDetectDt;
	}

	public void setFaultDetectDt(Date faultDetectDt) {
		this.faultDetectDt = faultDetectDt;
	}

	public Date getSchPmDt() {
		return schPmDt;
	}

	public void setSchPmDt(Date schPmDt) {
		this.schPmDt = schPmDt;
	}*/

	public String getDefectFound() {
		return defectFound;
	}

	public void setDefectFound(String defectFound) {
		this.defectFound = defectFound;
	}

	public String getRmk() {
		return rmk;
	}

	public void setRmk(String rmk) {
		this.rmk = rmk;
	}

	public Date getVerDt() {
		return verDt;
	}

	public void setVerDt(Date verDt) {
		this.verDt = verDt;
	}

	public String getMtVerifyName() {
		return mtVerifyName;
	}

	public void setMtVerifyName(String mtVerifyName) {
		this.mtVerifyName = mtVerifyName;
	}

	/*public String getAssCtrtNam() {
		return assCtrtNam;
	}

	public void setAssCtrtNam(String assCtrtNam) {
		this.assCtrtNam = assCtrtNam;
	}*/

	public String getWeatherCondSunny() {
		return weatherCondSunny;
	}

	public void setWeatherCondSunny(String weatherCondSunny) {
		this.weatherCondSunny = weatherCondSunny;
	}

	public String getWeatherCondDrizz() {
		return weatherCondDrizz;
	}

	public void setWeatherCondDrizz(String weatherCondDrizz) {
		this.weatherCondDrizz = weatherCondDrizz;
	}

	public String getWeatherCondRain() {
		return weatherCondRain;
	}

	public void setWeatherCondRain(String weatherCondRain) {
		this.weatherCondRain = weatherCondRain;
	}

	public String getWeatherCondHRain() {
		return weatherCondHRain;
	}
	public void setWeatherCondHRain(String weatherCondHRain) {
		this.weatherCondHRain = weatherCondHRain;
	}

	public String getWeatherCondLight() {
		return weatherCondLight;
	}

	public void setWeatherCondLight(String weatherCondLight) {
		this.weatherCondLight = weatherCondLight;
	}

	/*public Date getPdaAckTm() {
		return pdaAckTm;
	}

	public void setPdaAckTm(Date pdaAckTm) {
		this.pdaAckTm = pdaAckTm;
	}*/
	
	public String getWeatherCondThund() {
		return weatherCondThund;
	}
	
	public void setWeatherCondThund(String weatherCondThund) {
		this.weatherCondThund = weatherCondThund;
	}
	
	public void setWeatherCondCloudy(String weatherCondCloudy) {
		this.weatherCondCloudy = weatherCondCloudy;
	}

	public String getWeatherCondCloudy() {
		return weatherCondCloudy;
	}

	public String getPdaInprgSimnum() {
		return pdaInprgSimnum;
	}

	public void setPdaInprgSimnum(String pdaInprgSimnum) {
		this.pdaInprgSimnum = pdaInprgSimnum;
	}

	public String getPdaInprgscdSimnum() {
		return pdaInprgscdSimnum;
	}

	public void setPdaInprgscdSimnum(String pdaInprgscdSimnum) {
		this.pdaInprgscdSimnum = pdaInprgscdSimnum;
	}
	
	public String getTskCausecode() {
		return tskCausecode;
	}

	public void setTskCausecode(String tskCausecode) {
		this.tskCausecode = tskCausecode;
	}

	public String getTskRemedycode() {
		return tskRemedycode;
	}

	public void setTskRemedycode(String tskRemedycode) {
		this.tskRemedycode = tskRemedycode;
	}

	public String getSyncFlag() {
		return syncFlag;
	}

	public void setSyncFlag(String syncFlag) {
		this.syncFlag = syncFlag;
	}

	public Date getSyncDate() {
		return syncDate;
	}

	public void setSyncDate(Date syncDate) {
		this.syncDate = syncDate;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setPdaJobdoneSimnum(String pdaJobdoneSimnum) {
		this.pdaJobdoneSimnum = pdaJobdoneSimnum;
	}

	public String getPdaJobdoneSimnum() {
		return pdaJobdoneSimnum;
	}

	public void setPdaJobdonescdSimnum(String pdaJobdonescdSimnum) {
		this.pdaJobdonescdSimnum = pdaJobdonescdSimnum;
	}

	public String getPdaJobdonescdSimnum() {
		return pdaJobdonescdSimnum;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	public String getDefectFoundRmk() {
		return defectFoundRmk;
	}

	public void setDefectFoundRmk(String defectFoundRmk) {
		this.defectFoundRmk = defectFoundRmk;
	}

	public String getEngineer() {
		return engineer;
	}

	public void setEngineer(String engineer) {
		this.engineer = engineer;
	}

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof PDAWoChanges)) {
			return false;
		}

		PDAWoChanges castOther = (PDAWoChanges) other;
		return new EqualsBuilder()
		          .append(getWoNum(), castOther.getWoNum())
		          .append(getStatus(), castOther.getStatus())
		          .append(getStatusDate(), castOther.getStatusDate())
		          .append(getWorkType(), castOther.getWorkType())
		          .append(getLocation(), castOther.getLocation())
		          //.append(getFailDate(), castOther.getFailDate())
		          .append(getChangeBy(), castOther.getChangeBy())
		          .append(getChangeDate(), castOther.getChangeDate())
		          .append(getPmNum(), castOther.getPmNum())
		          //.append(getContract(), castOther.getContract())
		          .append(getWoPriority(), castOther.getWoPriority())
		          //.append(getReportedBy(), castOther.getReportedBy())
		          //.append(getReportDate(), castOther.getReportDate())
		          .append(getProblemCode(), castOther.getProblemCode())
		          //.append(getActStart(), castOther.getActStart())
		          //.append(getActFinish(), castOther.getActFinish())
		          .append(getFailureCode(), castOther.getFailureCode())
		          .append(getSiteId(), castOther.getSiteId())
		          .append(getTaskId(), castOther.getTaskId())
		          //.append(getIsTask(), castOther.getIsTask())
		          .append(getEqptType(), castOther.getEqptType())
		          //.append(getNotifyDate(), castOther.getNotifyDate())
		          .append(getPdaInprgTm(), castOther.getPdaInprgTm())
		          .append(getPdaInprgscdTm(), castOther.getPdaInprgscdTm())
		          .append(getPdaJobdoneTm(), castOther.getPdaJobdoneTm())
		          .append(getPdaJobdonescdTm(), castOther.getPdaJobdonescdTm())
		          .append(getReptFailureCode(), castOther.getReptFailureCode())
		          .append(getReptProblemCode(), castOther.getReptProblemCode())
		          //.append(getSchPmDt(), castOther.getSchPmDt())
		          .append(getDefectFound(), castOther.getDefectFound())
		          .append(getRmk(), castOther.getRmk())
		          .append(getVerDt(), castOther.getVerDt())
		          .append(getMtVerifyName(), castOther.getMtVerifyName())
		          //.append(getAssCtrtNam(), castOther.getAssCtrtNam())
		          .append(getWeatherCondSunny(), castOther.getWeatherCondSunny())
		          .append(getWeatherCondDrizz(), castOther.getWeatherCondDrizz())
		          .append(getWeatherCondRain(), castOther.getWeatherCondRain())
		          .append(getWeatherCondHRain(), castOther.getWeatherCondHRain())
		          .append(getWeatherCondLight(), castOther.getWeatherCondLight())
		          //.append(getPdaAckTm(), castOther.getPdaAckTm())
		          .append(getWeatherCondThund(), castOther.getWeatherCondThund())
		          .append(getPdaInprgSimnum(), castOther.getPdaInprgSimnum())
		          .append(getPdaInprgscdSimnum(), castOther.getPdaInprgscdSimnum())
		          .append(getTskCausecode(), castOther.getTskCausecode())
		          .append(getTskRemedycode(), castOther.getTskRemedycode())
		          .append(getEngineer(), castOther.getEngineer())
		          .append(getSyncFlag(), castOther.getSyncFlag())
		          .append(getSyncDate(), castOther.getSyncDate())
		          .append(getErrorMessage(), castOther.getErrorMessage())
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(woNum).append(status).append(statusDate)
		       .append(workType).append(eqNum).append(location)
		       //.append(failDate).append(changeBy).append(changeDate)
		       //.append(pmNum).append(contract).append(woPriority)
		       //.append(reportedBy).append(reportDate).append(problemCode)
		       //.append(actStart).append(actFinish).append(failureCode)
		       .append(siteId).append(orgId).append(taskId)
		       //.append(isTask).append(eqptType).append(notifyDate)
		       .append(pdaInprgTm).append(pdaInprgscdTm).append(pdaJobdoneTm)
		       .append(pdaJobdonescdTm).append(reptFailureCode).append(reptProblemCode)
		       //.append(faultDetectDt).append(schPmDt).append(defectFound)
		       .append(rmk).append(verDt).append(mtVerifyName)
		       //.append(assCtrtNam)
		       .append(weatherCondSunny).append(weatherCondDrizz)
		       .append(weatherCondRain).append(weatherCondHRain).append(weatherCondLight)
		       //.append(pdaAckTm).append(weatherCondThund)
		       .append(pdaInprgSimnum).append(pdaInprgscdSimnum)
		       .append(tskCausecode).append(tskRemedycode)
		       .append(engineer)
		       .append(syncFlag).append(syncDate)
		       .append(errorMessage)
		       .toHashCode();
	}
	
	public String toString() 
	{
		return new ToStringBuilder(this)
        .append("woNum", getWoNum()).append("status", getStatus()).append("statusDate", getStatusDate())
        .append("workType", getWorkType()).append("eqNum", getEqNum()).append("location", getLocation())
       // .append("failDate", getFailDate())
         .append("changeBy", getChangeBy()).append("changeDate", getChangeDate())
        .append("pmNum", getPmNum())
        // .append("contract", getContract())
        .append("woPriority", getWoPriority())
       // .append("reportedBy", getReportedBy()).append("reportDate", getReportDate())
        .append("problemCode", getProblemCode())
       // .append("actStart", getActStart()).append("actFinish", getActFinish())
        .append("failureCode", getFailureCode())
        .append("siteId", getSiteId()).append("orgId", getOrgId()).append("taskId", getTaskId())
        //.append("isTask", getIsTask())
        .append("eqptType", getEqptType())
        //.append("notifyDate", getNotifyDate())
        .append("pdaInprgTm", getPdaInprgTm()).append("pdaInprgscdTm", getPdaInprgscdTm()).append("pdaJobdoneTm", getPdaJobdoneTm())
        .append("pdaJobdonescdTm", getPdaJobdonescdTm()).append("reptFailureCode", getReptFailureCode()).append("reptProblemCode", getReptProblemCode())
       // .append("schPmDt", getSchPmDt())
        .append("defectFound", getDefectFound()).append("rmk", getRmk())
        .append("verDt", getVerDt()).append("mtVerifyName", getMtVerifyName())
        //.append("assCtrtNam", getAssCtrtNam())
        .append("weatherCondSunny", getWeatherCondSunny())
        .append("weatherCondDrizz", getWeatherCondDrizz()).append("weatherCondRain", getWeatherCondRain())
        .append("weatherCondHRain", getWeatherCondHRain()).append("weatherCondLight", getWeatherCondLight())
       // .append("pdaAckTm", getPdaAckTm()).append("weatherCondThund", getWeatherCondThund())
        .append("pdaInprgSimnum", getPdaInprgSimnum()).append("pdaInprgscdSimnum", getPdaInprgscdSimnum())
		.append("tskCausecode", getTskCausecode()).append("tskRemedycode", getTskRemedycode())
		.append("engineer", getEngineer())
		.append("syncFlag", getSyncFlag()).append("syncDate", getSyncDate())
		.append("errorMessage", getErrorMessage())
        .toString();
	}
} 
