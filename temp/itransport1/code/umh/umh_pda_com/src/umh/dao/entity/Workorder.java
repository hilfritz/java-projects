package umh.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

import umh.dao.vo.BaseVO;

public class Workorder extends BaseVO implements Serializable 
{
    private static final long serialVersionUID = 1262580494088973087L;

    private String rowstamp;
    private String wonum;
    private String parent;
    private String status;
    private Date statusdate;
    private String worktype;
    private String leadcraft;
    private String description;
    private Equipment equipment;
    private Locations location;
    private String jpnum;
    private Date faildate;
    private String changeby;
    private Date changedate;
    private Double estdur;
    private Double estlabhrs;
    private Double estmatcost;
    private Double estlabcost;
    private Double esttoolcost;
    private String pmnum;
    private Double actlabhrs;
    private Double actmatcost;
    private Double actlabcost;
    private Double acttoolcost;
    private String haschildren;
    private Double outlabcost;
    private Double outmatcost;
    private Double outtoolcost;
    private String historyflag;
    private String contract;
    private Integer wopriority;
    private String wopm6;
    private Double wopm7;
    private Date targcompdate;
    private Date targstartdate;
    private String woeq1;
    private String woeq2;
    private String woeq3;
    private String woeq4;
    private Double woeq5;
    private Date woeq6;
    private Double woeq7;
    private String woeq8;
    private String woeq9;
    private String woeq10;
    private String woeq11;
    private Double woeq12;
    private String wo1;
    private String wo2;
    private String wo3;
    private String wo4;
    private String wo5;
    private String wo6;
    private String wo7;
    private String wo8;
    private String wo9;
    private String wo10;
    private Double ldkey;
    private String reportedby;
    private Date reportdate;
    private String phone;
    private String problemcode;
    private String calendar;
    private String interruptable;
    private String downtime;
    private Date actstart;
    private Date actfinish;
    private Date schedstart;
    private Date schedfinish;
    private Double remdur;
    private String crewid;
    private String supervisor;
    private Date woeq13;
    private Double woeq14;
    private String wopm1;
    private String wopm2;
    private String wopm3;
    private Double wopm4;
    private String wopm5;
    private String wojp1;
    private String wojp2;
    private String wojp3;
    private Double wojp4;
    private Date wojp5;
    private String wol1;
    private String wol2;
    private Double wol3;
    private Date wol4;
    private String wolablnk;
    private Date respondby;
    private Double eqlocpriority;
    private Double calcpriority;
    private String chargestore;
    private String failurecode;
    private String wolo1;
    private String wolo2;
    private String wolo3;
    private String wolo4;
    private String wolo5;
    private Double wolo6;
    private Date wolo7;
    private Double wolo8;
    private String wolo9;
    private Double wolo10;
    private String glaccount;
    private Double estservcost;
    private Double actservcost;
    private String disabled;
    private Double estatapprlabhrs;
    private Double estatapprlabcost;
    private Double estatapprmatcost;
    private Double estatapprtoolcost;
    private Double estatapprservcost;
    private Double wosequence;
    private String hasfollowupwork;
    private String worts1;
    private String worts2;
    private String worts3;
    private Date worts4;
    private Double worts5;
    private Double wfid;
    private String wfactive;
    private String sourcesysid;
    private String ownersysid;
    private String followupfromwonum;
    private Date pmduedate;
    private Date pmextdate;
    private Date pmnextduedate;
    private String woassignmntqueueid;
    private String worklocation;
    private String wowq1;
    private String wowq2;
    private String wowq3;
    private String wojp6;
    private String wojp7;
    private String wojp8;
    private Double wojp9;
    private Date wojp10;
    private Double wo11;
    private Double wo12;
    private Date wo13;
    private Date wo14;
    private Double wo15;
    private Double wo16;
    private String wo17;
    private String wo18;
    private Double wo19;
    private String wo20;
    private String externalrefid;
    private String apiseq;
    private String interid;
    private String migchangeid;
    private String sendersysid;
    private String expdone;
    private String fincntrlid;
    private String generatedforpo;
    private Double genforpolineid;
    private String orgid;
    private String siteid;
    private Double taskid;
    private String inspector;
    private Double measurementvalue;
    private Date measuredate;
    private String observation;
    private String pointnum;
    private String wojo1;
    private String wojo2;
    private String wojo3;
    private Double wojo4;
    private String wojo5;
    private String wojo6;
    private String wojo7;
    private String wojo8;
    private String changechildstatus;
    private String istask;
    private String intersecNum;
    private String locRegion;
    private String locDivision;
    private String eqptTyp;
    private Date notifyDt;
    private Date manAckTm;
    private Date manInprgTm;
    private Date manJobdoneTm;
    private Date manJobdoneFnlTm;
    private Date smsAckTm;
    private Date smsInprgTm;
    private Date smsJobdoneTm;
    private String reptType;
    private String reptNam;
    private String reptCntctNum;
    private Date reptDt;
    private String reptFailurecode;
    private String reptProblemcode;
    private String csoName;
    private Double allowDownTm;
    private Date eotReqDt;
    private Double eotDurHr;
    private String agency;
    private String envCond;
    private String alarmId;
    private Date alarmCloseTime;
    private Double faultOnSiteIndi;
    private String cmpType;
    private Double cmpQtyRepl;
    private Double cmpPoleNo;
    private String telcoOfficer;
    private String telcoLtaOfficer;
    private String telcoStatus;
    private String telcoDocket;
    private Date telcoReferDt;
    private Date telcoActionDt;
    private Date telcoClearDt;
    private Date telcoExpCompDt;
    private String pwgrdFaultNum;
    private String pwgrdStatus;
    private Date pwgrdReferDt;
    private Date pwgrdActionDt;
    private Date pwgrdClearDt;
    private String ltaClass;
    private String imp6mthRstn;
    private String nimpReason;
    private Date expDt6mth;
    private String deptNro;
    private String locTyp;
    private String engineer;
    private String engPhone;
    private String engAppt;
    private String isChargeable;
    private Date faultDetectDt;
    private Date manJbdoneFnlTm;
    private String isTelcoFault;
    private String isPwgrdFault;
    private String pwgrdOfficer;
    private String pwgrdLtaOfficer;
    private String ifms;
    private String reptRmk;
    private Double allowRespTm;
    private String assContractor;
    private Date schPmDt;
    private Date actPmDt;
    private String tskCausecode;
    private String tskRemedycode;
    private Date reptFdbckDt;
    private String rectifyStatus;
    private String locDesc;
    private String defectFound;
    private String rmk;
    private Double responseDur;
    private String monLvl;
    private String ctrlrInstlCtrtr;
    private String feederCable;
    private String assCntrtlogin;
    private String routeToMteam;
    private Date eotPropDt;
    private Date eotActCompDt;
    private Double reptCmpPoleno;
    private String reptCmpType;
    private String eqLocDesc;
    private String loopsFaulty;
    private Date lstSvcDt;
    private String dlpInfo;
    private Double eotDurDay;
    private Double totalDownTm;
    private Double totalCompTm;
    private String cmpModel;
    private Date actStrtPmDt;
    private Date actCompPmDt;
    private Date compjncShtDwnTm;
    private String compjncBootUpTm;
    private String rmkCt;
    private String rmkMt;
    private String rmkActCt;
    private String rmkActTelco;
    private String rmkActPwgrd;
    private String rmkFaultTelco;
    private String rmkFaultPwgrd;
    private String rmkFolAct;
    private String rmkFol;
    private String rmkExtReason;
    private String rmkRemedy;
    private String rmkChargeable;
    private String ctrtLtaOfficer;
    private Date targRespDt;
    private Double downDur;
    private Double fdbckRespDur;
    private Date targReptFdbckDt;
    private String isDlp;
    private String superOrigin;
    private String toGenPmFollowup;
    private String rmkVerMt;
    private String rmkVerCt;
    private Date verDt;
    private String originWo;
    private String hasFwWo;
    private String isVerifiedPm;
    private String rmkRptfltMt;
    private String rmkRptfltCt;
    private String mtVerifyName;
    private String rmkEscalation;
    private String assCtrtNam;
    private String originTsk;
    private Date pwgrdExpCompDt;
    private String isDowntime;
    private String isAvToOps;
    private String isCmSch;
    private String isLd;
    private Double eqPriority;
    private String mtCode;
    private String department;
    private Date ltstReinstDt;
    private Date reinstDt;
    private Date eotdate;
    private Date jobdonedate;
    private Double updateDur;
    private String isIntermittent;
    private Double pbPedNo;
    private String isPmWithinRange;
    private Date schCompDt;
    private String weatherCondSunny;
    private String weatherCondDrizz;
    private String weatherCondRain;
    private String weatherCondHrain;
    private String weatherCondLight;
    private Date actCompDt;
    private Date pdaAckTm;
    private Date pdaInprgTm;
    private Date pdaJobdoneTm;
    private Double actCompDur;
    private Double initialRespTm;
    private Double finalRespTm;
    private Date manFinalTm;
    private Double actPmDur;
    private String weatherCondThund;
    private String planned;
    private Double allowRepairTm;
	private String pdaInprgSimnum;
	private String pdaInprgscdSimnum;
	private String pdaJobdoneSimnum;
	private String pdaJobdonescdSimnum;

    public Workorder()
    {
    	super();
    }

	public String getRowstamp() {
		return rowstamp;
	}
	public void setRowstamp(String rowstamp) {
		this.rowstamp = rowstamp;
	}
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getStatusdate() {
		return statusdate;
	}
	public void setStatusdate(Date statusdate) {
		this.statusdate = statusdate;
	}
	public String getWorktype() {
		return worktype;
	}
	public void setWorktype(String worktype) {
		this.worktype = worktype;
	}
	public String getLeadcraft() {
		return leadcraft;
	}
	public void setLeadcraft(String leadcraft) {
		this.leadcraft = leadcraft;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Equipment getEquipment() {
		return equipment;
	}
	public void setEquipment(Equipment equipment) {
		this.equipment = equipment;
	}
	public Locations getLocation() {
		return location;
	}
	public void setLocation(Locations location) {
		this.location = location;
	}
	public String getJpnum() {
		return jpnum;
	}
	public void setJpnum(String jpnum) {
		this.jpnum = jpnum;
	}
	public Date getFaildate() {
		return faildate;
	}
	public void setFaildate(Date faildate) {
		this.faildate = faildate;
	}
	public String getChangeby() {
		return changeby;
	}
	public void setChangeby(String changeby) {
		this.changeby = changeby;
	}
	public Date getChangedate() {
		return changedate;
	}
	public void setChangedate(Date changedate) {
		this.changedate = changedate;
	}
	public Double getEstdur() {
		return estdur;
	}
	public void setEstdur(Double estdur) {
		this.estdur = estdur;
	}
	public Double getEstlabhrs() {
		return estlabhrs;
	}
	public void setEstlabhrs(Double estlabhrs) {
		this.estlabhrs = estlabhrs;
	}
	public Double getEstmatcost() {
		return estmatcost;
	}
	public void setEstmatcost(Double estmatcost) {
		this.estmatcost = estmatcost;
	}
	public Double getEstlabcost() {
		return estlabcost;
	}
	public void setEstlabcost(Double estlabcost) {
		this.estlabcost = estlabcost;
	}
	public Double getEsttoolcost() {
		return esttoolcost;
	}
	public void setEsttoolcost(Double esttoolcost) {
		this.esttoolcost = esttoolcost;
	}
	public String getPmnum() {
		return pmnum;
	}
	public void setPmnum(String pmnum) {
		this.pmnum = pmnum;
	}
	public Double getActlabhrs() {
		return actlabhrs;
	}
	public void setActlabhrs(Double actlabhrs) {
		this.actlabhrs = actlabhrs;
	}
	public Double getActmatcost() {
		return actmatcost;
	}
	public void setActmatcost(Double actmatcost) {
		this.actmatcost = actmatcost;
	}
	public Double getActlabcost() {
		return actlabcost;
	}
	public void setActlabcost(Double actlabcost) {
		this.actlabcost = actlabcost;
	}
	public Double getActtoolcost() {
		return acttoolcost;
	}
	public void setActtoolcost(Double acttoolcost) {
		this.acttoolcost = acttoolcost;
	}
	public String getHaschildren() {
		return haschildren;
	}
	public void setHaschildren(String haschildren) {
		this.haschildren = haschildren;
	}
	public Double getOutlabcost() {
		return outlabcost;
	}
	public void setOutlabcost(Double outlabcost) {
		this.outlabcost = outlabcost;
	}
	public Double getOutmatcost() {
		return outmatcost;
	}
	public void setOutmatcost(Double outmatcost) {
		this.outmatcost = outmatcost;
	}
	public Double getOuttoolcost() {
		return outtoolcost;
	}
	public void setOuttoolcost(Double outtoolcost) {
		this.outtoolcost = outtoolcost;
	}
	public String getHistoryflag() {
		return historyflag;
	}
	public void setHistoryflag(String historyflag) {
		this.historyflag = historyflag;
	}
	public String getContract() {
		return contract;
	}
	public void setContract(String contract) {
		this.contract = contract;
	}
	public Integer getWopriority() {
		return wopriority;
	}
	public void setWopriority(Integer wopriority) {
		this.wopriority = wopriority;
	}
	public String getWopm6() {
		return wopm6;
	}
	public void setWopm6(String wopm6) {
		this.wopm6 = wopm6;
	}
	public Double getWopm7() {
		return wopm7;
	}
	public void setWopm7(Double wopm7) {
		this.wopm7 = wopm7;
	}
	public Date getTargcompdate() {
		return targcompdate;
	}
	public void setTargcompdate(Date targcompdate) {
		this.targcompdate = targcompdate;
	}
	public Date getTargstartdate() {
		return targstartdate;
	}
	public void setTargstartdate(Date targstartdate) {
		this.targstartdate = targstartdate;
	}
	public String getWoeq1() {
		return woeq1;
	}
	public void setWoeq1(String woeq1) {
		this.woeq1 = woeq1;
	}
	public String getWoeq2() {
		return woeq2;
	}
	public void setWoeq2(String woeq2) {
		this.woeq2 = woeq2;
	}
	public String getWoeq3() {
		return woeq3;
	}
	public void setWoeq3(String woeq3) {
		this.woeq3 = woeq3;
	}
	public String getWoeq4() {
		return woeq4;
	}
	public void setWoeq4(String woeq4) {
		this.woeq4 = woeq4;
	}
	public Double getWoeq5() {
		return woeq5;
	}
	public void setWoeq5(Double woeq5) {
		this.woeq5 = woeq5;
	}
	public Date getWoeq6() {
		return woeq6;
	}
	public void setWoeq6(Date woeq6) {
		this.woeq6 = woeq6;
	}
	public Double getWoeq7() {
		return woeq7;
	}
	public void setWoeq7(Double woeq7) {
		this.woeq7 = woeq7;
	}
	public String getWoeq8() {
		return woeq8;
	}
	public void setWoeq8(String woeq8) {
		this.woeq8 = woeq8;
	}
	public String getWoeq9() {
		return woeq9;
	}
	public void setWoeq9(String woeq9) {
		this.woeq9 = woeq9;
	}
	public String getWoeq10() {
		return woeq10;
	}
	public void setWoeq10(String woeq10) {
		this.woeq10 = woeq10;
	}
	public String getWoeq11() {
		return woeq11;
	}
	public void setWoeq11(String woeq11) {
		this.woeq11 = woeq11;
	}
	public Double getWoeq12() {
		return woeq12;
	}
	public void setWoeq12(Double woeq12) {
		this.woeq12 = woeq12;
	}
	public String getWo1() {
		return wo1;
	}
	public void setWo1(String wo1) {
		this.wo1 = wo1;
	}
	public String getWo2() {
		return wo2;
	}
	public void setWo2(String wo2) {
		this.wo2 = wo2;
	}
	public String getWo3() {
		return wo3;
	}
	public void setWo3(String wo3) {
		this.wo3 = wo3;
	}
	public String getWo4() {
		return wo4;
	}
	public void setWo4(String wo4) {
		this.wo4 = wo4;
	}
	public String getWo5() {
		return wo5;
	}
	public void setWo5(String wo5) {
		this.wo5 = wo5;
	}
	public String getWo6() {
		return wo6;
	}
	public void setWo6(String wo6) {
		this.wo6 = wo6;
	}
	public String getWo7() {
		return wo7;
	}
	public void setWo7(String wo7) {
		this.wo7 = wo7;
	}
	public String getWo8() {
		return wo8;
	}
	public void setWo8(String wo8) {
		this.wo8 = wo8;
	}
	public String getWo9() {
		return wo9;
	}
	public void setWo9(String wo9) {
		this.wo9 = wo9;
	}
	public String getWo10() {
		return wo10;
	}
	public void setWo10(String wo10) {
		this.wo10 = wo10;
	}
	public Double getLdkey() {
		return ldkey;
	}
	public void setLdkey(Double ldkey) {
		this.ldkey = ldkey;
	}
	public String getReportedby() {
		return reportedby;
	}
	public void setReportedby(String reportedby) {
		this.reportedby = reportedby;
	}
	public Date getReportdate() {
		return reportdate;
	}
	public void setReportdate(Date reportdate) {
		this.reportdate = reportdate;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getProblemcode() {
		return problemcode;
	}
	public void setProblemcode(String problemcode) {
		this.problemcode = problemcode;
	}
	public String getCalendar() {
		return calendar;
	}
	public void setCalendar(String calendar) {
		this.calendar = calendar;
	}
	public String getInterruptable() {
		return interruptable;
	}
	public void setInterruptable(String interruptable) {
		this.interruptable = interruptable;
	}
	public String getDowntime() {
		return downtime;
	}
	public void setDowntime(String downtime) {
		this.downtime = downtime;
	}
	public Date getActstart() {
		return actstart;
	}
	public void setActstart(Date actstart) {
		this.actstart = actstart;
	}
	public Date getActfinish() {
		return actfinish;
	}
	public void setActfinish(Date actfinish) {
		this.actfinish = actfinish;
	}
	public Date getSchedstart() {
		return schedstart;
	}
	public void setSchedstart(Date schedstart) {
		this.schedstart = schedstart;
	}
	public Date getSchedfinish() {
		return schedfinish;
	}
	public void setSchedfinish(Date schedfinish) {
		this.schedfinish = schedfinish;
	}
	public Double getRemdur() {
		return remdur;
	}
	public void setRemdur(Double remdur) {
		this.remdur = remdur;
	}
	public String getCrewid() {
		return crewid;
	}
	public void setCrewid(String crewid) {
		this.crewid = crewid;
	}
	public String getSupervisor() {
		return supervisor;
	}
	public void setSupervisor(String supervisor) {
		this.supervisor = supervisor;
	}
	public Date getWoeq13() {
		return woeq13;
	}
	public void setWoeq13(Date woeq13) {
		this.woeq13 = woeq13;
	}
	public Double getWoeq14() {
		return woeq14;
	}
	public void setWoeq14(Double woeq14) {
		this.woeq14 = woeq14;
	}
	public String getWopm1() {
		return wopm1;
	}
	public void setWopm1(String wopm1) {
		this.wopm1 = wopm1;
	}
	public String getWopm2() {
		return wopm2;
	}
	public void setWopm2(String wopm2) {
		this.wopm2 = wopm2;
	}
	public String getWopm3() {
		return wopm3;
	}
	public void setWopm3(String wopm3) {
		this.wopm3 = wopm3;
	}
	public Double getWopm4() {
		return wopm4;
	}
	public void setWopm4(Double wopm4) {
		this.wopm4 = wopm4;
	}
	public String getWopm5() {
		return wopm5;
	}
	public void setWopm5(String wopm5) {
		this.wopm5 = wopm5;
	}
	public String getWojp1() {
		return wojp1;
	}
	public void setWojp1(String wojp1) {
		this.wojp1 = wojp1;
	}
	public String getWojp2() {
		return wojp2;
	}
	public void setWojp2(String wojp2) {
		this.wojp2 = wojp2;
	}
	public String getWojp3() {
		return wojp3;
	}
	public void setWojp3(String wojp3) {
		this.wojp3 = wojp3;
	}
	public Double getWojp4() {
		return wojp4;
	}
	public void setWojp4(Double wojp4) {
		this.wojp4 = wojp4;
	}
	public Date getWojp5() {
		return wojp5;
	}
	public void setWojp5(Date wojp5) {
		this.wojp5 = wojp5;
	}
	public String getWol1() {
		return wol1;
	}
	public void setWol1(String wol1) {
		this.wol1 = wol1;
	}
	public String getWol2() {
		return wol2;
	}
	public void setWol2(String wol2) {
		this.wol2 = wol2;
	}
	public Double getWol3() {
		return wol3;
	}
	public void setWol3(Double wol3) {
		this.wol3 = wol3;
	}
	public Date getWol4() {
		return wol4;
	}
	public void setWol4(Date wol4) {
		this.wol4 = wol4;
	}
	public String getWolablnk() {
		return wolablnk;
	}
	public void setWolablnk(String wolablnk) {
		this.wolablnk = wolablnk;
	}
	public Date getRespondby() {
		return respondby;
	}
	public void setRespondby(Date respondby) {
		this.respondby = respondby;
	}
	public Double getEqlocpriority() {
		return eqlocpriority;
	}
	public void setEqlocpriority(Double eqlocpriority) {
		this.eqlocpriority = eqlocpriority;
	}
	public Double getCalcpriority() {
		return calcpriority;
	}
	public void setCalcpriority(Double calcpriority) {
		this.calcpriority = calcpriority;
	}
	public String getChargestore() {
		return chargestore;
	}
	public void setChargestore(String chargestore) {
		this.chargestore = chargestore;
	}
	public String getFailurecode() {
		return failurecode;
	}
	public void setFailurecode(String failurecode) {
		this.failurecode = failurecode;
	}
	public String getWolo1() {
		return wolo1;
	}
	public void setWolo1(String wolo1) {
		this.wolo1 = wolo1;
	}
	public String getWolo2() {
		return wolo2;
	}
	public void setWolo2(String wolo2) {
		this.wolo2 = wolo2;
	}
	public String getWolo3() {
		return wolo3;
	}
	public void setWolo3(String wolo3) {
		this.wolo3 = wolo3;
	}
	public String getWolo4() {
		return wolo4;
	}
	public void setWolo4(String wolo4) {
		this.wolo4 = wolo4;
	}
	public String getWolo5() {
		return wolo5;
	}
	public void setWolo5(String wolo5) {
		this.wolo5 = wolo5;
	}
	public Double getWolo6() {
		return wolo6;
	}
	public void setWolo6(Double wolo6) {
		this.wolo6 = wolo6;
	}
	public Date getWolo7() {
		return wolo7;
	}
	public void setWolo7(Date wolo7) {
		this.wolo7 = wolo7;
	}
	public Double getWolo8() {
		return wolo8;
	}
	public void setWolo8(Double wolo8) {
		this.wolo8 = wolo8;
	}
	public String getWolo9() {
		return wolo9;
	}
	public void setWolo9(String wolo9) {
		this.wolo9 = wolo9;
	}
	public Double getWolo10() {
		return wolo10;
	}
	public void setWolo10(Double wolo10) {
		this.wolo10 = wolo10;
	}
	public String getGlaccount() {
		return glaccount;
	}
	public void setGlaccount(String glaccount) {
		this.glaccount = glaccount;
	}
	public Double getEstservcost() {
		return estservcost;
	}
	public void setEstservcost(Double estservcost) {
		this.estservcost = estservcost;
	}
	public Double getActservcost() {
		return actservcost;
	}
	public void setActservcost(Double actservcost) {
		this.actservcost = actservcost;
	}
	public String getDisabled() {
		return disabled;
	}
	public void setDisabled(String disabled) {
		this.disabled = disabled;
	}
	public Double getEstatapprlabhrs() {
		return estatapprlabhrs;
	}
	public void setEstatapprlabhrs(Double estatapprlabhrs) {
		this.estatapprlabhrs = estatapprlabhrs;
	}
	public Double getEstatapprlabcost() {
		return estatapprlabcost;
	}
	public void setEstatapprlabcost(Double estatapprlabcost) {
		this.estatapprlabcost = estatapprlabcost;
	}
	public Double getEstatapprmatcost() {
		return estatapprmatcost;
	}
	public void setEstatapprmatcost(Double estatapprmatcost) {
		this.estatapprmatcost = estatapprmatcost;
	}
	public Double getEstatapprtoolcost() {
		return estatapprtoolcost;
	}
	public void setEstatapprtoolcost(Double estatapprtoolcost) {
		this.estatapprtoolcost = estatapprtoolcost;
	}
	public Double getEstatapprservcost() {
		return estatapprservcost;
	}
	public void setEstatapprservcost(Double estatapprservcost) {
		this.estatapprservcost = estatapprservcost;
	}
	public Double getWosequence() {
		return wosequence;
	}
	public void setWosequence(Double wosequence) {
		this.wosequence = wosequence;
	}
	public String getHasfollowupwork() {
		return hasfollowupwork;
	}
	public void setHasfollowupwork(String hasfollowupwork) {
		this.hasfollowupwork = hasfollowupwork;
	}
	public String getWorts1() {
		return worts1;
	}
	public void setWorts1(String worts1) {
		this.worts1 = worts1;
	}
	public String getWorts2() {
		return worts2;
	}
	public void setWorts2(String worts2) {
		this.worts2 = worts2;
	}
	public String getWorts3() {
		return worts3;
	}
	public void setWorts3(String worts3) {
		this.worts3 = worts3;
	}
	public Date getWorts4() {
		return worts4;
	}
	public void setWorts4(Date worts4) {
		this.worts4 = worts4;
	}
	public Double getWorts5() {
		return worts5;
	}
	public void setWorts5(Double worts5) {
		this.worts5 = worts5;
	}
	public Double getWfid() {
		return wfid;
	}
	public void setWfid(Double wfid) {
		this.wfid = wfid;
	}
	public String getWfactive() {
		return wfactive;
	}
	public void setWfactive(String wfactive) {
		this.wfactive = wfactive;
	}
	public String getSourcesysid() {
		return sourcesysid;
	}
	public void setSourcesysid(String sourcesysid) {
		this.sourcesysid = sourcesysid;
	}
	public String getOwnersysid() {
		return ownersysid;
	}
	public void setOwnersysid(String ownersysid) {
		this.ownersysid = ownersysid;
	}
	public String getFollowupfromwonum() {
		return followupfromwonum;
	}
	public void setFollowupfromwonum(String followupfromwonum) {
		this.followupfromwonum = followupfromwonum;
	}
	public Date getPmduedate() {
		return pmduedate;
	}
	public void setPmduedate(Date pmduedate) {
		this.pmduedate = pmduedate;
	}
	public Date getPmextdate() {
		return pmextdate;
	}
	public void setPmextdate(Date pmextdate) {
		this.pmextdate = pmextdate;
	}
	public Date getPmnextduedate() {
		return pmnextduedate;
	}
	public void setPmnextduedate(Date pmnextduedate) {
		this.pmnextduedate = pmnextduedate;
	}
	public String getWoassignmntqueueid() {
		return woassignmntqueueid;
	}
	public void setWoassignmntqueueid(String woassignmntqueueid) {
		this.woassignmntqueueid = woassignmntqueueid;
	}
	public String getWorklocation() {
		return worklocation;
	}
	public void setWorklocation(String worklocation) {
		this.worklocation = worklocation;
	}
	public String getWowq1() {
		return wowq1;
	}
	public void setWowq1(String wowq1) {
		this.wowq1 = wowq1;
	}
	public String getWowq2() {
		return wowq2;
	}
	public void setWowq2(String wowq2) {
		this.wowq2 = wowq2;
	}
	public String getWowq3() {
		return wowq3;
	}
	public void setWowq3(String wowq3) {
		this.wowq3 = wowq3;
	}
	public String getWojp6() {
		return wojp6;
	}
	public void setWojp6(String wojp6) {
		this.wojp6 = wojp6;
	}
	public String getWojp7() {
		return wojp7;
	}
	public void setWojp7(String wojp7) {
		this.wojp7 = wojp7;
	}
	public String getWojp8() {
		return wojp8;
	}
	public void setWojp8(String wojp8) {
		this.wojp8 = wojp8;
	}
	public Double getWojp9() {
		return wojp9;
	}
	public void setWojp9(Double wojp9) {
		this.wojp9 = wojp9;
	}
	public Date getWojp10() {
		return wojp10;
	}
	public void setWojp10(Date wojp10) {
		this.wojp10 = wojp10;
	}
	public Double getWo11() {
		return wo11;
	}
	public void setWo11(Double wo11) {
		this.wo11 = wo11;
	}
	public Double getWo12() {
		return wo12;
	}
	public void setWo12(Double wo12) {
		this.wo12 = wo12;
	}
	public Date getWo13() {
		return wo13;
	}
	public void setWo13(Date wo13) {
		this.wo13 = wo13;
	}
	public Date getWo14() {
		return wo14;
	}
	public void setWo14(Date wo14) {
		this.wo14 = wo14;
	}
	public Double getWo15() {
		return wo15;
	}
	public void setWo15(Double wo15) {
		this.wo15 = wo15;
	}
	public Double getWo16() {
		return wo16;
	}
	public void setWo16(Double wo16) {
		this.wo16 = wo16;
	}
	public String getWo17() {
		return wo17;
	}
	public void setWo17(String wo17) {
		this.wo17 = wo17;
	}
	public String getWo18() {
		return wo18;
	}
	public void setWo18(String wo18) {
		this.wo18 = wo18;
	}
	public Double getWo19() {
		return wo19;
	}
	public void setWo19(Double wo19) {
		this.wo19 = wo19;
	}
	public String getWo20() {
		return wo20;
	}
	public void setWo20(String wo20) {
		this.wo20 = wo20;
	}
	public String getExternalrefid() {
		return externalrefid;
	}
	public void setExternalrefid(String externalrefid) {
		this.externalrefid = externalrefid;
	}
	public String getApiseq() {
		return apiseq;
	}
	public void setApiseq(String apiseq) {
		this.apiseq = apiseq;
	}
	public String getInterid() {
		return interid;
	}
	public void setInterid(String interid) {
		this.interid = interid;
	}
	public String getMigchangeid() {
		return migchangeid;
	}
	public void setMigchangeid(String migchangeid) {
		this.migchangeid = migchangeid;
	}
	public String getSendersysid() {
		return sendersysid;
	}
	public void setSendersysid(String sendersysid) {
		this.sendersysid = sendersysid;
	}
	public String getExpdone() {
		return expdone;
	}
	public void setExpdone(String expdone) {
		this.expdone = expdone;
	}
	public String getFincntrlid() {
		return fincntrlid;
	}
	public void setFincntrlid(String fincntrlid) {
		this.fincntrlid = fincntrlid;
	}
	public String getGeneratedforpo() {
		return generatedforpo;
	}
	public void setGeneratedforpo(String generatedforpo) {
		this.generatedforpo = generatedforpo;
	}
	public Double getGenforpolineid() {
		return genforpolineid;
	}
	public void setGenforpolineid(Double genforpolineid) {
		this.genforpolineid = genforpolineid;
	}
	public String getOrgid() {
		return orgid;
	}
	public void setOrgid(String orgid) {
		this.orgid = orgid;
	}
	public String getSiteid() {
		return siteid;
	}
	public void setSiteid(String siteid) {
		this.siteid = siteid;
	}
	public Double getTaskid() {
		return taskid;
	}
	public void setTaskid(Double taskid) {
		this.taskid = taskid;
	}
	public String getInspector() {
		return inspector;
	}
	public void setInspector(String inspector) {
		this.inspector = inspector;
	}
	public Double getMeasurementvalue() {
		return measurementvalue;
	}
	public void setMeasurementvalue(Double measurementvalue) {
		this.measurementvalue = measurementvalue;
	}
	public Date getMeasuredate() {
		return measuredate;
	}
	public void setMeasuredate(Date measuredate) {
		this.measuredate = measuredate;
	}
	public String getObservation() {
		return observation;
	}
	public void setObservation(String observation) {
		this.observation = observation;
	}
	public String getPointnum() {
		return pointnum;
	}
	public void setPointnum(String pointnum) {
		this.pointnum = pointnum;
	}
	public String getWojo1() {
		return wojo1;
	}
	public void setWojo1(String wojo1) {
		this.wojo1 = wojo1;
	}
	public String getWojo2() {
		return wojo2;
	}
	public void setWojo2(String wojo2) {
		this.wojo2 = wojo2;
	}
	public String getWojo3() {
		return wojo3;
	}
	public void setWojo3(String wojo3) {
		this.wojo3 = wojo3;
	}
	public Double getWojo4() {
		return wojo4;
	}
	public void setWojo4(Double wojo4) {
		this.wojo4 = wojo4;
	}
	public String getWojo5() {
		return wojo5;
	}
	public void setWojo5(String wojo5) {
		this.wojo5 = wojo5;
	}
	public String getWojo6() {
		return wojo6;
	}
	public void setWojo6(String wojo6) {
		this.wojo6 = wojo6;
	}
	public String getWojo7() {
		return wojo7;
	}
	public void setWojo7(String wojo7) {
		this.wojo7 = wojo7;
	}
	public String getWojo8() {
		return wojo8;
	}
	public void setWojo8(String wojo8) {
		this.wojo8 = wojo8;
	}
	public String getChangechildstatus() {
		return changechildstatus;
	}
	public void setChangechildstatus(String changechildstatus) {
		this.changechildstatus = changechildstatus;
	}
	public String getIstask() {
		return istask;
	}
	public void setIstask(String istask) {
		this.istask = istask;
	}
	public String getIntersecNum() {
		return intersecNum;
	}
	public void setIntersecNum(String intersecNum) {
		this.intersecNum = intersecNum;
	}
	public String getLocRegion() {
		return locRegion;
	}
	public void setLocRegion(String locRegion) {
		this.locRegion = locRegion;
	}
	public String getLocDivision() {
		return locDivision;
	}
	public void setLocDivision(String locDivision) {
		this.locDivision = locDivision;
	}
	public String getEqptTyp() {
		return eqptTyp;
	}
	public void setEqptTyp(String eqptTyp) {
		this.eqptTyp = eqptTyp;
	}
	public Date getNotifyDt() {
		return notifyDt;
	}
	public void setNotifyDt(Date notifyDt) {
		this.notifyDt = notifyDt;
	}
	public Date getManAckTm() {
		return manAckTm;
	}
	public void setManAckTm(Date manAckTm) {
		this.manAckTm = manAckTm;
	}
	public Date getManInprgTm() {
		return manInprgTm;
	}
	public void setManInprgTm(Date manInprgTm) {
		this.manInprgTm = manInprgTm;
	}
	public Date getManJobdoneTm() {
		return manJobdoneTm;
	}
	public void setManJobdoneTm(Date manJobdoneTm) {
		this.manJobdoneTm = manJobdoneTm;
	}
	public Date getManJobdoneFnlTm() {
		return manJobdoneFnlTm;
	}
	public void setManJobdoneFnlTm(Date manJobdoneFnlTm) {
		this.manJobdoneFnlTm = manJobdoneFnlTm;
	}
	public Date getSmsAckTm() {
		return smsAckTm;
	}
	public void setSmsAckTm(Date smsAckTm) {
		this.smsAckTm = smsAckTm;
	}
	public Date getSmsInprgTm() {
		return smsInprgTm;
	}
	public void setSmsInprgTm(Date smsInprgTm) {
		this.smsInprgTm = smsInprgTm;
	}
	public Date getSmsJobdoneTm() {
		return smsJobdoneTm;
	}
	public void setSmsJobdoneTm(Date smsJobdoneTm) {
		this.smsJobdoneTm = smsJobdoneTm;
	}
	public String getReptType() {
		return reptType;
	}
	public void setReptType(String reptType) {
		this.reptType = reptType;
	}
	public String getReptNam() {
		return reptNam;
	}
	public void setReptNam(String reptNam) {
		this.reptNam = reptNam;
	}
	public String getReptCntctNum() {
		return reptCntctNum;
	}
	public void setReptCntctNum(String reptCntctNum) {
		this.reptCntctNum = reptCntctNum;
	}
	public Date getReptDt() {
		return reptDt;
	}
	public void setReptDt(Date reptDt) {
		this.reptDt = reptDt;
	}
	public String getReptFailurecode() {
		return reptFailurecode;
	}
	public void setReptFailurecode(String reptFailurecode) {
		this.reptFailurecode = reptFailurecode;
	}
	public String getReptProblemcode() {
		return reptProblemcode;
	}
	public void setReptProblemcode(String reptProblemcode) {
		this.reptProblemcode = reptProblemcode;
	}
	public String getCsoName() {
		return csoName;
	}
	public void setCsoName(String csoName) {
		this.csoName = csoName;
	}
	public Double getAllowDownTm() {
		return allowDownTm;
	}
	public void setAllowDownTm(Double allowDownTm) {
		this.allowDownTm = allowDownTm;
	}
	public Date getEotReqDt() {
		return eotReqDt;
	}
	public void setEotReqDt(Date eotReqDt) {
		this.eotReqDt = eotReqDt;
	}
	public Double getEotDurHr() {
		return eotDurHr;
	}
	public void setEotDurHr(Double eotDurHr) {
		this.eotDurHr = eotDurHr;
	}
	public String getAgency() {
		return agency;
	}
	public void setAgency(String agency) {
		this.agency = agency;
	}
	public String getEnvCond() {
		return envCond;
	}
	public void setEnvCond(String envCond) {
		this.envCond = envCond;
	}
	public String getAlarmId() {
		return alarmId;
	}
	public void setAlarmId(String alarmId) {
		this.alarmId = alarmId;
	}
	public Date getAlarmCloseTime() {
		return alarmCloseTime;
	}
	public void setAlarmCloseTime(Date alarmCloseTime) {
		this.alarmCloseTime = alarmCloseTime;
	}
	public Double getFaultOnSiteIndi() {
		return faultOnSiteIndi;
	}
	public void setFaultOnSiteIndi(Double faultOnSiteIndi) {
		this.faultOnSiteIndi = faultOnSiteIndi;
	}
	public String getCmpType() {
		return cmpType;
	}
	public void setCmpType(String cmpType) {
		this.cmpType = cmpType;
	}
	public Double getCmpQtyRepl() {
		return cmpQtyRepl;
	}
	public void setCmpQtyRepl(Double cmpQtyRepl) {
		this.cmpQtyRepl = cmpQtyRepl;
	}
	public Double getCmpPoleNo() {
		return cmpPoleNo;
	}
	public void setCmpPoleNo(Double cmpPoleNo) {
		this.cmpPoleNo = cmpPoleNo;
	}
	public String getTelcoOfficer() {
		return telcoOfficer;
	}
	public void setTelcoOfficer(String telcoOfficer) {
		this.telcoOfficer = telcoOfficer;
	}
	public String getTelcoLtaOfficer() {
		return telcoLtaOfficer;
	}
	public void setTelcoLtaOfficer(String telcoLtaOfficer) {
		this.telcoLtaOfficer = telcoLtaOfficer;
	}
	public String getTelcoStatus() {
		return telcoStatus;
	}
	public void setTelcoStatus(String telcoStatus) {
		this.telcoStatus = telcoStatus;
	}
	public String getTelcoDocket() {
		return telcoDocket;
	}
	public void setTelcoDocket(String telcoDocket) {
		this.telcoDocket = telcoDocket;
	}
	public Date getTelcoReferDt() {
		return telcoReferDt;
	}
	public void setTelcoReferDt(Date telcoReferDt) {
		this.telcoReferDt = telcoReferDt;
	}
	public Date getTelcoActionDt() {
		return telcoActionDt;
	}
	public void setTelcoActionDt(Date telcoActionDt) {
		this.telcoActionDt = telcoActionDt;
	}
	public Date getTelcoClearDt() {
		return telcoClearDt;
	}
	public void setTelcoClearDt(Date telcoClearDt) {
		this.telcoClearDt = telcoClearDt;
	}
	public Date getTelcoExpCompDt() {
		return telcoExpCompDt;
	}
	public void setTelcoExpCompDt(Date telcoExpCompDt) {
		this.telcoExpCompDt = telcoExpCompDt;
	}
	public String getPwgrdFaultNum() {
		return pwgrdFaultNum;
	}
	public void setPwgrdFaultNum(String pwgrdFaultNum) {
		this.pwgrdFaultNum = pwgrdFaultNum;
	}
	public String getPwgrdStatus() {
		return pwgrdStatus;
	}
	public void setPwgrdStatus(String pwgrdStatus) {
		this.pwgrdStatus = pwgrdStatus;
	}
	public Date getPwgrdReferDt() {
		return pwgrdReferDt;
	}
	public void setPwgrdReferDt(Date pwgrdReferDt) {
		this.pwgrdReferDt = pwgrdReferDt;
	}
	public Date getPwgrdActionDt() {
		return pwgrdActionDt;
	}
	public void setPwgrdActionDt(Date pwgrdActionDt) {
		this.pwgrdActionDt = pwgrdActionDt;
	}
	public Date getPwgrdClearDt() {
		return pwgrdClearDt;
	}
	public void setPwgrdClearDt(Date pwgrdClearDt) {
		this.pwgrdClearDt = pwgrdClearDt;
	}
	public String getLtaClass() {
		return ltaClass;
	}
	public void setLtaClass(String ltaClass) {
		this.ltaClass = ltaClass;
	}
	public String getImp6mthRstn() {
		return imp6mthRstn;
	}
	public void setImp6mthRstn(String imp6mthRstn) {
		this.imp6mthRstn = imp6mthRstn;
	}
	public String getNimpReason() {
		return nimpReason;
	}
	public void setNimpReason(String nimpReason) {
		this.nimpReason = nimpReason;
	}
	public Date getExpDt6mth() {
		return expDt6mth;
	}
	public void setExpDt6mth(Date expDt6mth) {
		this.expDt6mth = expDt6mth;
	}
	public String getDeptNro() {
		return deptNro;
	}
	public void setDeptNro(String deptNro) {
		this.deptNro = deptNro;
	}
	public String getLocTyp() {
		return locTyp;
	}
	public void setLocTyp(String locTyp) {
		this.locTyp = locTyp;
	}
	public String getEngineer() {
		return engineer;
	}
	public void setEngineer(String engineer) {
		this.engineer = engineer;
	}
	public String getEngPhone() {
		return engPhone;
	}
	public void setEngPhone(String engPhone) {
		this.engPhone = engPhone;
	}
	public String getEngAppt() {
		return engAppt;
	}
	public void setEngAppt(String engAppt) {
		this.engAppt = engAppt;
	}
	public String getIsChargeable() {
		return isChargeable;
	}
	public void setIsChargeable(String isChargeable) {
		this.isChargeable = isChargeable;
	}
	public Date getFaultDetectDt() {
		return faultDetectDt;
	}
	public void setFaultDetectDt(Date faultDetectDt) {
		this.faultDetectDt = faultDetectDt;
	}
	public Date getManJbdoneFnlTm() {
		return manJbdoneFnlTm;
	}
	public void setManJbdoneFnlTm(Date manJbdoneFnlTm) {
		this.manJbdoneFnlTm = manJbdoneFnlTm;
	}
	public String getIsTelcoFault() {
		return isTelcoFault;
	}
	public void setIsTelcoFault(String isTelcoFault) {
		this.isTelcoFault = isTelcoFault;
	}
	public String getIsPwgrdFault() {
		return isPwgrdFault;
	}
	public void setIsPwgrdFault(String isPwgrdFault) {
		this.isPwgrdFault = isPwgrdFault;
	}
	public String getPwgrdOfficer() {
		return pwgrdOfficer;
	}
	public void setPwgrdOfficer(String pwgrdOfficer) {
		this.pwgrdOfficer = pwgrdOfficer;
	}
	public String getPwgrdLtaOfficer() {
		return pwgrdLtaOfficer;
	}
	public void setPwgrdLtaOfficer(String pwgrdLtaOfficer) {
		this.pwgrdLtaOfficer = pwgrdLtaOfficer;
	}
	public String getIfms() {
		return ifms;
	}
	public void setIfms(String ifms) {
		this.ifms = ifms;
	}
	public String getReptRmk() {
		return reptRmk;
	}
	public void setReptRmk(String reptRmk) {
		this.reptRmk = reptRmk;
	}
	public Double getAllowRespTm() {
		return allowRespTm;
	}
	public void setAllowRespTm(Double allowRespTm) {
		this.allowRespTm = allowRespTm;
	}
	public String getAssContractor() {
		return assContractor;
	}
	public void setAssContractor(String assContractor) {
		this.assContractor = assContractor;
	}
	public Date getSchPmDt() {
		return schPmDt;
	}
	public void setSchPmDt(Date schPmDt) {
		this.schPmDt = schPmDt;
	}
	public Date getActPmDt() {
		return actPmDt;
	}
	public void setActPmDt(Date actPmDt) {
		this.actPmDt = actPmDt;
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
	public Date getReptFdbckDt() {
		return reptFdbckDt;
	}
	public void setReptFdbckDt(Date reptFdbckDt) {
		this.reptFdbckDt = reptFdbckDt;
	}
	public String getRectifyStatus() {
		return rectifyStatus;
	}
	public void setRectifyStatus(String rectifyStatus) {
		this.rectifyStatus = rectifyStatus;
	}
	public String getLocDesc() {
		return locDesc;
	}
	public void setLocDesc(String locDesc) {
		this.locDesc = locDesc;
	}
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
	public Double getResponseDur() {
		return responseDur;
	}
	public void setResponseDur(Double responseDur) {
		this.responseDur = responseDur;
	}
	public String getMonLvl() {
		return monLvl;
	}
	public void setMonLvl(String monLvl) {
		this.monLvl = monLvl;
	}
	public String getCtrlrInstlCtrtr() {
		return ctrlrInstlCtrtr;
	}
	public void setCtrlrInstlCtrtr(String ctrlrInstlCtrtr) {
		this.ctrlrInstlCtrtr = ctrlrInstlCtrtr;
	}
	public String getFeederCable() {
		return feederCable;
	}
	public void setFeederCable(String feederCable) {
		this.feederCable = feederCable;
	}
	public String getAssCntrtlogin() {
		return assCntrtlogin;
	}
	public void setAssCntrtlogin(String assCntrtlogin) {
		this.assCntrtlogin = assCntrtlogin;
	}
	public String getRouteToMteam() {
		return routeToMteam;
	}
	public void setRouteToMteam(String routeToMteam) {
		this.routeToMteam = routeToMteam;
	}
	public Date getEotPropDt() {
		return eotPropDt;
	}
	public void setEotPropDt(Date eotPropDt) {
		this.eotPropDt = eotPropDt;
	}
	public Date getEotActCompDt() {
		return eotActCompDt;
	}
	public void setEotActCompDt(Date eotActCompDt) {
		this.eotActCompDt = eotActCompDt;
	}
	public Double getReptCmpPoleno() {
		return reptCmpPoleno;
	}
	public void setReptCmpPoleno(Double reptCmpPoleno) {
		this.reptCmpPoleno = reptCmpPoleno;
	}
	public String getReptCmpType() {
		return reptCmpType;
	}
	public void setReptCmpType(String reptCmpType) {
		this.reptCmpType = reptCmpType;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getLoopsFaulty() {
		return loopsFaulty;
	}
	public void setLoopsFaulty(String loopsFaulty) {
		this.loopsFaulty = loopsFaulty;
	}
	public Date getLstSvcDt() {
		return lstSvcDt;
	}
	public void setLstSvcDt(Date lstSvcDt) {
		this.lstSvcDt = lstSvcDt;
	}
	public String getDlpInfo() {
		return dlpInfo;
	}
	public void setDlpInfo(String dlpInfo) {
		this.dlpInfo = dlpInfo;
	}
	public Double getEotDurDay() {
		return eotDurDay;
	}
	public void setEotDurDay(Double eotDurDay) {
		this.eotDurDay = eotDurDay;
	}
	public Double getTotalDownTm() {
		return totalDownTm;
	}
	public void setTotalDownTm(Double totalDownTm) {
		this.totalDownTm = totalDownTm;
	}
	public Double getTotalCompTm() {
		return totalCompTm;
	}
	public void setTotalCompTm(Double totalCompTm) {
		this.totalCompTm = totalCompTm;
	}
	public String getCmpModel() {
		return cmpModel;
	}
	public void setCmpModel(String cmpModel) {
		this.cmpModel = cmpModel;
	}
	public Date getActStrtPmDt() {
		return actStrtPmDt;
	}
	public void setActStrtPmDt(Date actStrtPmDt) {
		this.actStrtPmDt = actStrtPmDt;
	}
	public Date getActCompPmDt() {
		return actCompPmDt;
	}
	public void setActCompPmDt(Date actCompPmDt) {
		this.actCompPmDt = actCompPmDt;
	}
	public Date getCompjncShtDwnTm() {
		return compjncShtDwnTm;
	}
	public void setCompjncShtDwnTm(Date compjncShtDwnTm) {
		this.compjncShtDwnTm = compjncShtDwnTm;
	}
	public String getCompjncBootUpTm() {
		return compjncBootUpTm;
	}
	public void setCompjncBootUpTm(String compjncBootUpTm) {
		this.compjncBootUpTm = compjncBootUpTm;
	}
	public String getRmkCt() {
		return rmkCt;
	}
	public void setRmkCt(String rmkCt) {
		this.rmkCt = rmkCt;
	}
	public String getRmkMt() {
		return rmkMt;
	}
	public void setRmkMt(String rmkMt) {
		this.rmkMt = rmkMt;
	}
	public String getRmkActCt() {
		return rmkActCt;
	}
	public void setRmkActCt(String rmkActCt) {
		this.rmkActCt = rmkActCt;
	}
	public String getRmkActTelco() {
		return rmkActTelco;
	}
	public void setRmkActTelco(String rmkActTelco) {
		this.rmkActTelco = rmkActTelco;
	}
	public String getRmkActPwgrd() {
		return rmkActPwgrd;
	}
	public void setRmkActPwgrd(String rmkActPwgrd) {
		this.rmkActPwgrd = rmkActPwgrd;
	}
	public String getRmkFaultTelco() {
		return rmkFaultTelco;
	}
	public void setRmkFaultTelco(String rmkFaultTelco) {
		this.rmkFaultTelco = rmkFaultTelco;
	}
	public String getRmkFaultPwgrd() {
		return rmkFaultPwgrd;
	}
	public void setRmkFaultPwgrd(String rmkFaultPwgrd) {
		this.rmkFaultPwgrd = rmkFaultPwgrd;
	}
	public String getRmkFolAct() {
		return rmkFolAct;
	}
	public void setRmkFolAct(String rmkFolAct) {
		this.rmkFolAct = rmkFolAct;
	}
	public String getRmkFol() {
		return rmkFol;
	}
	public void setRmkFol(String rmkFol) {
		this.rmkFol = rmkFol;
	}
	public String getRmkExtReason() {
		return rmkExtReason;
	}
	public void setRmkExtReason(String rmkExtReason) {
		this.rmkExtReason = rmkExtReason;
	}
	public String getRmkRemedy() {
		return rmkRemedy;
	}
	public void setRmkRemedy(String rmkRemedy) {
		this.rmkRemedy = rmkRemedy;
	}
	public String getRmkChargeable() {
		return rmkChargeable;
	}
	public void setRmkChargeable(String rmkChargeable) {
		this.rmkChargeable = rmkChargeable;
	}
	public String getCtrtLtaOfficer() {
		return ctrtLtaOfficer;
	}
	public void setCtrtLtaOfficer(String ctrtLtaOfficer) {
		this.ctrtLtaOfficer = ctrtLtaOfficer;
	}
	public Date getTargRespDt() {
		return targRespDt;
	}
	public void setTargRespDt(Date targRespDt) {
		this.targRespDt = targRespDt;
	}
	public Double getDownDur() {
		return downDur;
	}
	public void setDownDur(Double downDur) {
		this.downDur = downDur;
	}
	public Double getFdbckRespDur() {
		return fdbckRespDur;
	}
	public void setFdbckRespDur(Double fdbckRespDur) {
		this.fdbckRespDur = fdbckRespDur;
	}
	public Date getTargReptFdbckDt() {
		return targReptFdbckDt;
	}
	public void setTargReptFdbckDt(Date targReptFdbckDt) {
		this.targReptFdbckDt = targReptFdbckDt;
	}
	public String getIsDlp() {
		return isDlp;
	}
	public void setIsDlp(String isDlp) {
		this.isDlp = isDlp;
	}
	public String getSuperOrigin() {
		return superOrigin;
	}
	public void setSuperOrigin(String superOrigin) {
		this.superOrigin = superOrigin;
	}
	public String getToGenPmFollowup() {
		return toGenPmFollowup;
	}
	public void setToGenPmFollowup(String toGenPmFollowup) {
		this.toGenPmFollowup = toGenPmFollowup;
	}
	public String getRmkVerMt() {
		return rmkVerMt;
	}
	public void setRmkVerMt(String rmkVerMt) {
		this.rmkVerMt = rmkVerMt;
	}
	public String getRmkVerCt() {
		return rmkVerCt;
	}
	public void setRmkVerCt(String rmkVerCt) {
		this.rmkVerCt = rmkVerCt;
	}
	public Date getVerDt() {
		return verDt;
	}
	public void setVerDt(Date verDt) {
		this.verDt = verDt;
	}
	public String getOriginWo() {
		return originWo;
	}
	public void setOriginWo(String originWo) {
		this.originWo = originWo;
	}
	public String getHasFwWo() {
		return hasFwWo;
	}
	public void setHasFwWo(String hasFwWo) {
		this.hasFwWo = hasFwWo;
	}
	public String getIsVerifiedPm() {
		return isVerifiedPm;
	}
	public void setIsVerifiedPm(String isVerifiedPm) {
		this.isVerifiedPm = isVerifiedPm;
	}
	public String getRmkRptfltMt() {
		return rmkRptfltMt;
	}
	public void setRmkRptfltMt(String rmkRptfltMt) {
		this.rmkRptfltMt = rmkRptfltMt;
	}
	public String getRmkRptfltCt() {
		return rmkRptfltCt;
	}
	public void setRmkRptfltCt(String rmkRptfltCt) {
		this.rmkRptfltCt = rmkRptfltCt;
	}
	public String getMtVerifyName() {
		return mtVerifyName;
	}
	public void setMtVerifyName(String mtVerifyName) {
		this.mtVerifyName = mtVerifyName;
	}
	public String getRmkEscalation() {
		return rmkEscalation;
	}
	public void setRmkEscalation(String rmkEscalation) {
		this.rmkEscalation = rmkEscalation;
	}
	public String getAssCtrtNam() {
		return assCtrtNam;
	}
	public void setAssCtrtNam(String assCtrtNam) {
		this.assCtrtNam = assCtrtNam;
	}
	public String getOriginTsk() {
		return originTsk;
	}
	public void setOriginTsk(String originTsk) {
		this.originTsk = originTsk;
	}
	public Date getPwgrdExpCompDt() {
		return pwgrdExpCompDt;
	}
	public void setPwgrdExpCompDt(Date pwgrdExpCompDt) {
		this.pwgrdExpCompDt = pwgrdExpCompDt;
	}
	public String getIsDowntime() {
		return isDowntime;
	}
	public void setIsDowntime(String isDowntime) {
		this.isDowntime = isDowntime;
	}
	public String getIsAvToOps() {
		return isAvToOps;
	}
	public void setIsAvToOps(String isAvToOps) {
		this.isAvToOps = isAvToOps;
	}
	public String getIsCmSch() {
		return isCmSch;
	}
	public void setIsCmSch(String isCmSch) {
		this.isCmSch = isCmSch;
	}
	public String getIsLd() {
		return isLd;
	}
	public void setIsLd(String isLd) {
		this.isLd = isLd;
	}
	public Double getEqPriority() {
		return eqPriority;
	}
	public void setEqPriority(Double eqPriority) {
		this.eqPriority = eqPriority;
	}
	public String getMtCode() {
		return mtCode;
	}
	public void setMtCode(String mtCode) {
		this.mtCode = mtCode;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public Date getLtstReinstDt() {
		return ltstReinstDt;
	}
	public void setLtstReinstDt(Date ltstReinstDt) {
		this.ltstReinstDt = ltstReinstDt;
	}
	public Date getReinstDt() {
		return reinstDt;
	}
	public void setReinstDt(Date reinstDt) {
		this.reinstDt = reinstDt;
	}
	public Date getEotdate() {
		return eotdate;
	}
	public void setEotdate(Date eotdate) {
		this.eotdate = eotdate;
	}
	public Date getJobdonedate() {
		return jobdonedate;
	}
	public void setJobdonedate(Date jobdonedate) {
		this.jobdonedate = jobdonedate;
	}
	public Double getUpdateDur() {
		return updateDur;
	}
	public void setUpdateDur(Double updateDur) {
		this.updateDur = updateDur;
	}
	public String getIsIntermittent() {
		return isIntermittent;
	}
	public void setIsIntermittent(String isIntermittent) {
		this.isIntermittent = isIntermittent;
	}
	public Double getPbPedNo() {
		return pbPedNo;
	}
	public void setPbPedNo(Double pbPedNo) {
		this.pbPedNo = pbPedNo;
	}
	public String getIsPmWithinRange() {
		return isPmWithinRange;
	}
	public void setIsPmWithinRange(String isPmWithinRange) {
		this.isPmWithinRange = isPmWithinRange;
	}
	public Date getSchCompDt() {
		return schCompDt;
	}
	public void setSchCompDt(Date schCompDt) {
		this.schCompDt = schCompDt;
	}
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
	public String getWeatherCondHrain() {
		return weatherCondHrain;
	}
	public void setWeatherCondHrain(String weatherCondHrain) {
		this.weatherCondHrain = weatherCondHrain;
	}
	public String getWeatherCondLight() {
		return weatherCondLight;
	}
	public void setWeatherCondLight(String weatherCondLight) {
		this.weatherCondLight = weatherCondLight;
	}
	public Date getActCompDt() {
		return actCompDt;
	}
	public void setActCompDt(Date actCompDt) {
		this.actCompDt = actCompDt;
	}
	public Date getPdaAckTm() {
		return pdaAckTm;
	}
	public void setPdaAckTm(Date pdaAckTm) {
		this.pdaAckTm = pdaAckTm;
	}
	public Date getPdaInprgTm() {
		return pdaInprgTm;
	}
	public void setPdaInprgTm(Date pdaInprgTm) {
		this.pdaInprgTm = pdaInprgTm;
	}
	public Date getPdaJobdoneTm() {
		return pdaJobdoneTm;
	}
	public void setPdaJobdoneTm(Date pdaJobdoneTm) {
		this.pdaJobdoneTm = pdaJobdoneTm;
	}
	public Double getActCompDur() {
		return actCompDur;
	}
	public void setActCompDur(Double actCompDur) {
		this.actCompDur = actCompDur;
	}
	public Double getInitialRespTm() {
		return initialRespTm;
	}
	public void setInitialRespTm(Double initialRespTm) {
		this.initialRespTm = initialRespTm;
	}
	public Double getFinalRespTm() {
		return finalRespTm;
	}
	public void setFinalRespTm(Double finalRespTm) {
		this.finalRespTm = finalRespTm;
	}
	public Date getManFinalTm() {
		return manFinalTm;
	}
	public void setManFinalTm(Date manFinalTm) {
		this.manFinalTm = manFinalTm;
	}
	public Double getActPmDur() {
		return actPmDur;
	}
	public void setActPmDur(Double actPmDur) {
		this.actPmDur = actPmDur;
	}
	public String getWeatherCondThund() {
		return weatherCondThund;
	}
	public void setWeatherCondThund(String weatherCondThund) {
		this.weatherCondThund = weatherCondThund;
	}
	public String getPlanned() {
		return planned;
	}
	public void setPlanned(String planned) {
		this.planned = planned;
	}
	public Double getAllowRepairTm() {
		return allowRepairTm;
	}
	public void setAllowRepairTm(Double allowRepairTm) {
		this.allowRepairTm = allowRepairTm;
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

	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof Workorder)) {
			return false;
		}

		Workorder castOther = (Workorder) other;
		return new EqualsBuilder()
					.append(getRowstamp(), castOther.getRowstamp())
					.append(getWonum(), castOther.getWonum())
					/*.append(getParent(), castOther.getParent())
					.append(getLocation(), castOther.getLocation())
					.append(getStatus(), castOther.getStatus())
					.append(getStatusdate(), castOther.getStatusdate())
					.append(getWorktype(), castOther.getWorktype())
					.append(getLeadcraft(), castOther.getLeadcraft())
					.append(getDescription(), castOther.getDescription())
					.append(getJpnum(), castOther.getJpnum())
					.append(getFaildate(), castOther.getFaildate())
					.append(getChangeby(), castOther.getChangeby())
					.append(getChangedate(), castOther.getChangedate())
					.append(getEstdur(), castOther.getEstdur())
					.append(getEstlabhrs(), castOther.getEstlabhrs())
					.append(getEstmatcost(), castOther.getEstmatcost())
					.append(getEstlabcost(), castOther.getEstlabcost())
					.append(getEsttoolcost(), castOther.getEsttoolcost())
					.append(getPmnum(), castOther.getPmnum())
					.append(getActlabhrs(), castOther.getActlabhrs())
					.append(getActmatcost(), castOther.getActmatcost())
					.append(getActlabcost(), castOther.getActlabcost())
					.append(getActtoolcost(), castOther.getActtoolcost())
					.append(getHaschildren(), castOther.getHaschildren())
					.append(getOutlabcost(), castOther.getOutlabcost())
					.append(getOutmatcost(), castOther.getOutmatcost())
					.append(getOuttoolcost(), castOther.getOuttoolcost())
					.append(getHistoryflag(), castOther.getHistoryflag())
					.append(getContract(), castOther.getContract())
					.append(getWopriority(), castOther.getWopriority())
					.append(getWopm6(), castOther.getWopm6())
					.append(getWopm7(), castOther.getWopm7())
					.append(getTargcompdate(), castOther.getTargcompdate())
					.append(getTargstartdate(), castOther.getTargstartdate())
					.append(getWoeq1(), castOther.getWoeq1())
					.append(getWoeq2(), castOther.getWoeq2())
					.append(getWoeq3(), castOther.getWoeq3())
					.append(getWoeq4(), castOther.getWoeq4())
					.append(getWoeq5(), castOther.getWoeq5())
					.append(getWoeq6(), castOther.getWoeq6())
					.append(getWoeq7(), castOther.getWoeq7())
					.append(getWoeq8(), castOther.getWoeq8())
					.append(getWoeq9(), castOther.getWoeq9())
					.append(getWoeq10(), castOther.getWoeq10())
					.append(getWoeq11(), castOther.getWoeq11())
					.append(getWoeq12(), castOther.getWoeq12())
					.append(getWo1(), castOther.getWo1())
					.append(getWo2(), castOther.getWo2())
					.append(getWo3(), castOther.getWo3())
					.append(getWo4(), castOther.getWo4())
					.append(getWo5(), castOther.getWo5())
					.append(getWo6(), castOther.getWo6())
					.append(getWo7(), castOther.getWo7())
					.append(getWo8(), castOther.getWo8())
					.append(getWo9(), castOther.getWo9())
					.append(getWo10(), castOther.getWo10())
					.append(getLdkey(), castOther.getLdkey())
					.append(getReportedby(), castOther.getReportedby())
					.append(getReportdate(), castOther.getReportdate())
					.append(getPhone(), castOther.getPhone())
					.append(getProblemcode(), castOther.getProblemcode())
					.append(getCalendar(), castOther.getCalendar())
					.append(getInterruptable(), castOther.getInterruptable())
					.append(getDowntime(), castOther.getDowntime())
					.append(getActstart(), castOther.getActstart())
					.append(getActfinish(), castOther.getActfinish())
					.append(getSchedstart(), castOther.getSchedstart())
					.append(getSchedfinish(), castOther.getSchedfinish())
					.append(getRemdur(), castOther.getRemdur())
					.append(getCrewid(), castOther.getCrewid())
					.append(getSupervisor(), castOther.getSupervisor())
					.append(getWoeq13(), castOther.getWoeq13())
					.append(getWoeq14(), castOther.getWoeq14())
					.append(getWopm1(), castOther.getWopm1())
					.append(getWopm2(), castOther.getWopm2())
					.append(getWopm3(), castOther.getWopm3())
					.append(getWopm4(), castOther.getWopm4())
					.append(getWopm5(), castOther.getWopm5())
					.append(getWojp1(), castOther.getWojp1())
					.append(getWojp2(), castOther.getWojp2())
					.append(getWojp3(), castOther.getWojp3())
					.append(getWojp4(), castOther.getWojp4())
					.append(getWojp5(), castOther.getWojp5())
					.append(getWol1(), castOther.getWol1())
					.append(getWol2(), castOther.getWol2())
					.append(getWol3(), castOther.getWol3())
					.append(getWol4(), castOther.getWol4())
					.append(getWolablnk(), castOther.getWolablnk())
					.append(getRespondby(), castOther.getRespondby())
					.append(getEqlocpriority(), castOther.getEqlocpriority())
					.append(getCalcpriority(), castOther.getCalcpriority())
					.append(getChargestore(), castOther.getChargestore())
					.append(getFailurecode(), castOther.getFailurecode())
					.append(getWolo1(), castOther.getWolo1())
					.append(getWolo2(), castOther.getWolo2())
					.append(getWolo3(), castOther.getWolo3())
					.append(getWolo4(), castOther.getWolo4())
					.append(getWolo5(), castOther.getWolo5())
					.append(getWolo6(), castOther.getWolo6())
					.append(getWolo7(), castOther.getWolo7())
					.append(getWolo8(), castOther.getWolo8())
					.append(getWolo9(), castOther.getWolo9())
					.append(getWolo10(), castOther.getWolo10())
					.append(getGlaccount(), castOther.getGlaccount())
					.append(getEstservcost(), castOther.getEstservcost())
					.append(getActservcost(), castOther.getActservcost())
					.append(getDisabled(), castOther.getDisabled())
					.append(getEstatapprlabhrs(), castOther.getEstatapprlabhrs())
					.append(getEstatapprlabcost(), castOther.getEstatapprlabcost())
					.append(getEstatapprmatcost(), castOther.getEstatapprmatcost())
					.append(getEstatapprtoolcost(), castOther.getEstatapprtoolcost())
					.append(getEstatapprservcost(), castOther.getEstatapprservcost())
					.append(getWosequence(), castOther.getWosequence())
					.append(getHasfollowupwork(), castOther.getHasfollowupwork())
					.append(getWorts1(), castOther.getWorts1())
					.append(getWorts2(), castOther.getWorts2())
					.append(getWorts3(), castOther.getWorts3())
					.append(getWorts4(), castOther.getWorts4())
					.append(getWorts5(), castOther.getWorts5())
					.append(getWfid(), castOther.getWfid())
					.append(getWfactive(), castOther.getWfactive())
					.append(getSourcesysid(), castOther.getSourcesysid())
					.append(getOwnersysid(), castOther.getOwnersysid())
					.append(getFollowupfromwonum(), castOther.getFollowupfromwonum())
					.append(getPmduedate(), castOther.getPmduedate())
					.append(getPmextdate(), castOther.getPmextdate())
					.append(getPmnextduedate(), castOther.getPmnextduedate())
					.append(getWoassignmntqueueid(), castOther.getWoassignmntqueueid())
					.append(getWorklocation(), castOther.getWorklocation())
					.append(getWowq1(), castOther.getWowq1())
					.append(getWowq2(), castOther.getWowq2())
					.append(getWowq3(), castOther.getWowq3())
					.append(getWojp6(), castOther.getWojp6())
					.append(getWojp7(), castOther.getWojp7())
					.append(getWojp8(), castOther.getWojp8())
					.append(getWojp9(), castOther.getWojp9())
					.append(getWojp10(), castOther.getWojp10())
					.append(getWo11(), castOther.getWo11())
					.append(getWo12(), castOther.getWo12())
					.append(getWo13(), castOther.getWo13())
					.append(getWo14(), castOther.getWo14())
					.append(getWo15(), castOther.getWo15())
					.append(getWo16(), castOther.getWo16())
					.append(getWo17(), castOther.getWo17())
					.append(getWo18(), castOther.getWo18())
					.append(getWo19(), castOther.getWo19())
					.append(getWo20(), castOther.getWo20())
					.append(getExternalrefid(), castOther.getExternalrefid())
					.append(getApiseq(), castOther.getApiseq())
					.append(getInterid(), castOther.getInterid())
					.append(getMigchangeid(), castOther.getMigchangeid())
					.append(getSendersysid(), castOther.getSendersysid())
					.append(getExpdone(), castOther.getExpdone())
					.append(getFincntrlid(), castOther.getFincntrlid())
					.append(getGeneratedforpo(), castOther.getGeneratedforpo())
					.append(getGenforpolineid(), castOther.getGenforpolineid())
					.append(getOrgid(), castOther.getOrgid())
					.append(getSiteid(), castOther.getSiteid())
					.append(getTaskid(), castOther.getTaskid())
					.append(getInspector(), castOther.getInspector())
					.append(getMeasurementvalue(), castOther.getMeasurementvalue())
					.append(getMeasuredate(), castOther.getMeasuredate())
					.append(getObservation(), castOther.getObservation())
					.append(getPointnum(), castOther.getPointnum())
					.append(getWojo1(), castOther.getWojo1())
					.append(getWojo2(), castOther.getWojo2())
					.append(getWojo3(), castOther.getWojo3())
					.append(getWojo4(), castOther.getWojo4())
					.append(getWojo5(), castOther.getWojo5())
					.append(getWojo6(), castOther.getWojo6())
					.append(getWojo7(), castOther.getWojo7())
					.append(getWojo8(), castOther.getWojo8())
					.append(getChangechildstatus(), castOther.getChangechildstatus())
					.append(getIstask(), castOther.getIstask())
					.append(getIntersecNum(), castOther.getIntersecNum())
					.append(getLocRegion(), castOther.getLocRegion())
					.append(getLocDivision(), castOther.getLocDivision())
					.append(getEqptTyp(), castOther.getEqptTyp())
					.append(getNotifyDt(), castOther.getNotifyDt())
					.append(getManAckTm(), castOther.getManAckTm())
					.append(getManInprgTm(), castOther.getManInprgTm())
					.append(getManJobdoneTm(), castOther.getManJobdoneTm())
					.append(getSmsAckTm(), castOther.getSmsAckTm())
					.append(getSmsInprgTm(), castOther.getSmsInprgTm())
					.append(getSmsJobdoneTm(), castOther.getSmsJobdoneTm())
					.append(getReptType(), castOther.getReptType())
					.append(getReptNam(), castOther.getReptNam())
					.append(getReptCntctNum(), castOther.getReptCntctNum())
					.append(getReptDt(), castOther.getReptDt())
					.append(getReptFailurecode(), castOther.getReptFailurecode())
					.append(getReptProblemcode(), castOther.getReptProblemcode())
					.append(getCsoName(), castOther.getCsoName())
					.append(getAllowDownTm(), castOther.getAllowDownTm())
					.append(getEotReqDt(), castOther.getEotReqDt())
					.append(getEotDurHr(), castOther.getEotDurHr())
					.append(getAgency(), castOther.getAgency())
					.append(getEnvCond(), castOther.getEnvCond())
					.append(getAlarmId(), castOther.getAlarmId())
					.append(getAlarmCloseTime(), castOther.getAlarmCloseTime())
					.append(getFaultOnSiteIndi(), castOther.getFaultOnSiteIndi())
					.append(getCmpType(), castOther.getCmpType())
					.append(getCmpQtyRepl(), castOther.getCmpQtyRepl())
					.append(getCmpPoleNo(), castOther.getCmpPoleNo())
					.append(getTelcoOfficer(), castOther.getTelcoOfficer())
					.append(getTelcoLtaOfficer(), castOther.getTelcoLtaOfficer())
					.append(getTelcoStatus(), castOther.getTelcoStatus())
					.append(getTelcoDocket(), castOther.getTelcoDocket())
					.append(getTelcoReferDt(), castOther.getTelcoReferDt())
					.append(getTelcoActionDt(), castOther.getTelcoActionDt())
					.append(getTelcoClearDt(), castOther.getTelcoClearDt())
					.append(getTelcoExpCompDt(), castOther.getTelcoExpCompDt())
					.append(getPwgrdFaultNum(), castOther.getPwgrdFaultNum())
					.append(getPwgrdStatus(), castOther.getPwgrdStatus())
					.append(getPwgrdReferDt(), castOther.getPwgrdReferDt())
					.append(getPwgrdActionDt(), castOther.getPwgrdActionDt())
					.append(getPwgrdClearDt(), castOther.getPwgrdClearDt())
					.append(getLtaClass(), castOther.getLtaClass())
					.append(getImp6mthRstn(), castOther.getImp6mthRstn())*/
		          .isEquals();
	}

	public int hashCode() 
	{
		return new HashCodeBuilder()
					.append(getRowstamp())
					.append(getWonum())
					/*.append(getParent())
					.append(getLocation())
					.append(getStatus())
					.append(getStatusdate())
					.append(getWorktype())
					.append(getLeadcraft())
					.append(getDescription())
					.append(getJpnum())
					.append(getFaildate())
					.append(getChangeby())
					.append(getChangedate())
					.append(getEstdur())
					.append(getEstlabhrs())
					.append(getEstmatcost())
					.append(getEstlabcost())
					.append(getEsttoolcost())
					.append(getPmnum())
					.append(getActlabhrs())
					.append(getActmatcost())
					.append(getActlabcost())
					.append(getActtoolcost())
					.append(getHaschildren())
					.append(getOutlabcost())
					.append(getOutmatcost())
					.append(getOuttoolcost())
					.append(getHistoryflag())
					.append(getContract())
					.append(getWopriority())
					.append(getWopm6())
					.append(getWopm7())
					.append(getTargcompdate())
					.append(getTargstartdate())
					.append(getWoeq1())
					.append(getWoeq2())
					.append(getWoeq3())
					.append(getWoeq4())
					.append(getWoeq5())
					.append(getWoeq6())
					.append(getWoeq7())
					.append(getWoeq8())
					.append(getWoeq9())
					.append(getWoeq10())
					.append(getWoeq11())
					.append(getWoeq12())
					.append(getWo1())
					.append(getWo2())
					.append(getWo3())
					.append(getWo4())
					.append(getWo5())
					.append(getWo6())
					.append(getWo7())
					.append(getWo8())
					.append(getWo9())
					.append(getWo10())
					.append(getLdkey())
					.append(getReportedby())
					.append(getReportdate())
					.append(getPhone())
					.append(getProblemcode())
					.append(getCalendar())
					.append(getInterruptable())
					.append(getDowntime())
					.append(getActstart())
					.append(getActfinish())
					.append(getSchedstart())
					.append(getSchedfinish())
					.append(getRemdur())
					.append(getCrewid())
					.append(getSupervisor())
					.append(getWoeq13())
					.append(getWoeq14())
					.append(getWopm1())
					.append(getWopm2())
					.append(getWopm3())
					.append(getWopm4())
					.append(getWopm5())
					.append(getWojp1())
					.append(getWojp2())
					.append(getWojp3())
					.append(getWojp4())
					.append(getWojp5())
					.append(getWol1())
					.append(getWol2())
					.append(getWol3())
					.append(getWol4())
					.append(getWolablnk())
					.append(getRespondby())
					.append(getEqlocpriority())
					.append(getCalcpriority())
					.append(getChargestore())
					.append(getFailurecode())
					.append(getWolo1())
					.append(getWolo2())
					.append(getWolo3())
					.append(getWolo4())
					.append(getWolo5())
					.append(getWolo6())
					.append(getWolo7())
					.append(getWolo8())
					.append(getWolo9())
					.append(getWolo10())
					.append(getGlaccount())
					.append(getEstservcost())
					.append(getActservcost())
					.append(getDisabled())
					.append(getEstatapprlabhrs())
					.append(getEstatapprlabcost())
					.append(getEstatapprmatcost())
					.append(getEstatapprtoolcost())
					.append(getEstatapprservcost())
					.append(getWosequence())
					.append(getHasfollowupwork())
					.append(getWorts1())
					.append(getWorts2())
					.append(getWorts3())
					.append(getWorts4())
					.append(getWorts5())
					.append(getWfid())
					.append(getWfactive())
					.append(getSourcesysid())
					.append(getOwnersysid())
					.append(getFollowupfromwonum())
					.append(getPmduedate())
					.append(getPmextdate())
					.append(getPmnextduedate())
					.append(getWoassignmntqueueid())
					.append(getWorklocation())
					.append(getWowq1())
					.append(getWowq2())
					.append(getWowq3())
					.append(getWojp6())
					.append(getWojp7())
					.append(getWojp8())
					.append(getWojp9())
					.append(getWojp10())
					.append(getWo11())
					.append(getWo12())
					.append(getWo13())
					.append(getWo14())
					.append(getWo15())
					.append(getWo16())
					.append(getWo17())
					.append(getWo18())
					.append(getWo19())
					.append(getWo20())
					.append(getExternalrefid())
					.append(getApiseq())
					.append(getInterid())
					.append(getMigchangeid())
					.append(getSendersysid())
					.append(getExpdone())
					.append(getFincntrlid())
					.append(getGeneratedforpo())
					.append(getGenforpolineid())
					.append(getOrgid())
					.append(getSiteid())
					.append(getTaskid())
					.append(getInspector())
					.append(getMeasurementvalue())
					.append(getMeasuredate())
					.append(getObservation())
					.append(getPointnum())
					.append(getWojo1())
					.append(getWojo2())
					.append(getWojo3())
					.append(getWojo4())
					.append(getWojo5())
					.append(getWojo6())
					.append(getWojo7())
					.append(getWojo8())
					.append(getChangechildstatus())
					.append(getIstask())
					.append(getIntersecNum())
					.append(getLocRegion())
					.append(getLocDivision())
					.append(getEqptTyp())
					.append(getNotifyDt())
					.append(getManAckTm())
					.append(getManInprgTm())
					.append(getManJobdoneTm())
					.append(getSmsAckTm())
					.append(getSmsInprgTm())
					.append(getSmsJobdoneTm())
					.append(getReptType())
					.append(getReptNam())
					.append(getReptCntctNum())
					.append(getReptDt())
					.append(getReptFailurecode())
					.append(getReptProblemcode())
					.append(getCsoName())
					.append(getAllowDownTm())
					.append(getEotReqDt())
					.append(getEotDurHr())
					.append(getAgency())
					.append(getEnvCond())
					.append(getAlarmId())
					.append(getAlarmCloseTime())
					.append(getFaultOnSiteIndi())
					.append(getCmpType())
					.append(getCmpQtyRepl())
					.append(getCmpPoleNo())
					.append(getTelcoOfficer())
					.append(getTelcoLtaOfficer())
					.append(getTelcoStatus())
					.append(getTelcoDocket())
					.append(getTelcoReferDt())
					.append(getTelcoActionDt())
					.append(getTelcoClearDt())
					.append(getTelcoExpCompDt())
					.append(getPwgrdFaultNum())
					.append(getPwgrdStatus())
					.append(getPwgrdReferDt())
					.append(getPwgrdActionDt())
					.append(getPwgrdClearDt())
					.append(getLtaClass())
					.append(getImp6mthRstn())*/
					.toHashCode();
	}
	
	public String toString() 
	{
		return new ToStringBuilder(this)
		.append("parent", getParent())
		.append("location", getLocation())
		.append("rowstamp", getRowstamp())
		.append("wonum", getWonum())
		.append("status", getStatus())
		.append("statusdate", getStatusdate())
		.append("worktype", getWorktype())
		.append("leadcraft", getLeadcraft())
		.append("description", getDescription())
		.append("jpnum", getJpnum())
		.append("faildate", getFaildate())
		.append("changeby", getChangeby())
		.append("changedate", getChangedate())
		.append("estdur", getEstdur())
		.append("estlabhrs", getEstlabhrs())
		.append("estmatcost", getEstmatcost())
		.append("estlabcost", getEstlabcost())
		.append("esttoolcost", getEsttoolcost())
		.append("pmnum", getPmnum())
		.append("actlabhrs", getActlabhrs())
		.append("actmatcost", getActmatcost())
		.append("actlabcost", getActlabcost())
		.append("acttoolcost", getActtoolcost())
		.append("haschildren", getHaschildren())
		.append("outlabcost", getOutlabcost())
		.append("outmatcost", getOutmatcost())
		.append("outtoolcost", getOuttoolcost())
		.append("historyflag", getHistoryflag())
		.append("contract", getContract())
		.append("wopriority", getWopriority())
		.append("wopm6", getWopm6())
		.append("wopm7", getWopm7())
		.append("targcompdate", getTargcompdate())
		.append("targstartdate", getTargstartdate())
		.append("woeq1", getWoeq1())
		.append("woeq2", getWoeq2())
		.append("woeq3", getWoeq3())
		.append("woeq4", getWoeq4())
		.append("woeq5", getWoeq5())
		.append("woeq6", getWoeq6())
		.append("woeq7", getWoeq7())
		.append("woeq8", getWoeq8())
		.append("woeq9", getWoeq9())
		.append("woeq10", getWoeq10())
		.append("woeq11", getWoeq11())
		.append("woeq12", getWoeq12())
		.append("wo1", getWo1())
		.append("wo2", getWo2())
		.append("wo3", getWo3())
		.append("wo4", getWo4())
		.append("wo5", getWo5())
		.append("wo6", getWo6())
		.append("wo7", getWo7())
		.append("wo8", getWo8())
		.append("wo9", getWo9())
		.append("wo10", getWo10())
		.append("ldkey", getLdkey())
		.append("reportedby", getReportedby())
		.append("reportdate", getReportdate())
		.append("phone", getPhone())
		.append("problemcode", getProblemcode())
		.append("calendar", getCalendar())
		.append("interruptable", getInterruptable())
		.append("downtime", getDowntime())
		.append("actstart", getActstart())
		.append("actfinish", getActfinish())
		.append("schedstart", getSchedstart())
		.append("schedfinish", getSchedfinish())
		.append("remdur", getRemdur())
		.append("crewid", getCrewid())
		.append("supervisor", getSupervisor())
		.append("woeq13", getWoeq13())
		.append("woeq14", getWoeq14())
		.append("wopm1", getWopm1())
		.append("wopm2", getWopm2())
		.append("wopm3", getWopm3())
		.append("wopm4", getWopm4())
		.append("wopm5", getWopm5())
		.append("wojp1", getWojp1())
		.append("wojp2", getWojp2())
		.append("wojp3", getWojp3())
		.append("wojp4", getWojp4())
		.append("wojp5", getWojp5())
		.append("wol1", getWol1())
		.append("wol2", getWol2())
		.append("wol3", getWol3())
		.append("wol4", getWol4())
		.append("wolablnk", getWolablnk())
		.append("respondby", getRespondby())
		.append("eqlocpriority", getEqlocpriority())
		.append("calcpriority", getCalcpriority())
		.append("chargestore", getChargestore())
		.append("failurecode", getFailurecode())
		.append("wolo1", getWolo1())
		.append("wolo2", getWolo2())
		.append("wolo3", getWolo3())
		.append("wolo4", getWolo4())
		.append("wolo5", getWolo5())
		.append("wolo6", getWolo6())
		.append("wolo7", getWolo7())
		.append("wolo8", getWolo8())
		.append("wolo9", getWolo9())
		.append("wolo10", getWolo10())
		.append("glaccount", getGlaccount())
		.append("estservcost", getEstservcost())
		.append("actservcost", getActservcost())
		.append("disabled", getDisabled())
		.append("estatapprlabhrs", getEstatapprlabhrs())
		.append("estatapprlabcost", getEstatapprlabcost())
		.append("estatapprmatcost", getEstatapprmatcost())
		.append("estatapprtoolcost", getEstatapprtoolcost())
		.append("estatapprservcost", getEstatapprservcost())
		.append("wosequence", getWosequence())
		.append("hasfollowupwork", getHasfollowupwork())
		.append("worts1", getWorts1())
		.append("worts2", getWorts2())
		.append("worts3", getWorts3())
		.append("worts4", getWorts4())
		.append("worts5", getWorts5())
		.append("wfid", getWfid())
		.append("wfactive", getWfactive())
		.append("sourcesysid", getSourcesysid())
		.append("ownersysid", getOwnersysid())
		.append("followupfromwonum", getFollowupfromwonum())
		.append("pmduedate", getPmduedate())
		.append("pmextdate", getPmextdate())
		.append("pmnextduedate", getPmnextduedate())
		.append("woassignmntqueueid", getWoassignmntqueueid())
		.append("worklocation", getWorklocation())
		.append("wowq1", getWowq1())
		.append("wowq2", getWowq2())
		.append("wowq3", getWowq3())
		.append("wojp6", getWojp6())
		.append("wojp7", getWojp7())
		.append("wojp8", getWojp8())
		.append("wojp9", getWojp9())
		.append("wojp10", getWojp10())
		.append("wo11", getWo11())
		.append("wo12", getWo12())
		.append("wo13", getWo13())
		.append("wo14", getWo14())
		.append("wo15", getWo15())
		.append("wo16", getWo16())
		.append("wo17", getWo17())
		.append("wo18", getWo18())
		.append("wo19", getWo19())
		.append("wo20", getWo20())
		.append("externalrefid", getExternalrefid())
		.append("apiseq", getApiseq())
		.append("interid", getInterid())
		.append("migchangeid", getMigchangeid())
		.append("sendersysid", getSendersysid())
		.append("expdone", getExpdone())
		.append("fincntrlid", getFincntrlid())
		.append("generatedforpo", getGeneratedforpo())
		.append("genforpolineid", getGenforpolineid())
		.append("orgid", getOrgid())
		.append("siteid", getSiteid())
		.append("taskid", getTaskid())
		.append("inspector", getInspector())
		.append("measurementvalue", getMeasurementvalue())
		.append("measuredate", getMeasuredate())
		.append("observation", getObservation())
		.append("pointnum", getPointnum())
		.append("wojo1", getWojo1())
		.append("wojo2", getWojo2())
		.append("wojo3", getWojo3())
		.append("wojo4", getWojo4())
		.append("wojo5", getWojo5())
		.append("wojo6", getWojo6())
		.append("wojo7", getWojo7())
		.append("wojo8", getWojo8())
		.append("changechildstatus", getChangechildstatus())
		.append("istask", getIstask())
		.append("intersecNum", getIntersecNum())
		.append("locRegion", getLocRegion())
		.append("locDivision", getLocDivision())
		.append("eqptTyp", getEqptTyp())
		.append("notifyDt", getNotifyDt())
		.append("manAckTm", getManAckTm())
		.append("manInprgTm", getManInprgTm())
		.append("manJobdoneTm", getManJobdoneTm())
		.append("smsAckTm", getSmsAckTm())
		.append("smsInprgTm", getSmsInprgTm())
		.append("smsJobdoneTm", getSmsJobdoneTm())
		.append("reptType", getReptType())
		.append("reptNam", getReptNam())
		.append("reptCntctNum", getReptCntctNum())
		.append("reptDt", getReptDt())
		.append("reptFailurecode", getReptFailurecode())
		.append("reptProblemcode", getReptProblemcode())
		.append("csoName", getCsoName())
		.append("allowDownTm", getAllowDownTm())
		.append("eotReqDt", getEotReqDt())
		.append("eotDurHr", getEotDurHr())
		.append("agency", getAgency())
		.append("envCond", getEnvCond())
		.append("alarmId", getAlarmId())
		.append("alarmCloseTime", getAlarmCloseTime())
		.append("faultOnSiteIndi", getFaultOnSiteIndi())
		.append("cmpType", getCmpType())
		.append("cmpQtyRepl", getCmpQtyRepl())
		.append("cmpPoleNo", getCmpPoleNo())
		.append("telcoOfficer", getTelcoOfficer())
		.append("telcoLtaOfficer", getTelcoLtaOfficer())
		.append("telcoStatus", getTelcoStatus())
		.append("telcoDocket", getTelcoDocket())
		.append("telcoReferDt", getTelcoReferDt())
		.append("telcoActionDt", getTelcoActionDt())
		.append("telcoClearDt", getTelcoClearDt())
		.append("telcoExpCompDt", getTelcoExpCompDt())
		.append("pwgrdFaultNum", getPwgrdFaultNum())
		.append("pwgrdStatus", getPwgrdStatus())
		.append("pwgrdReferDt", getPwgrdReferDt())
		.append("pwgrdActionDt", getPwgrdActionDt())
		.append("pwgrdClearDt", getPwgrdClearDt())
		.append("ltaClass", getLtaClass())
		.append("imp6mthRstn", getImp6mthRstn())
        .toString();
	}
}
