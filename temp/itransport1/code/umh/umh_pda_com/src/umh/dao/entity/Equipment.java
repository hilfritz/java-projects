package umh.dao.entity;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;

import umh.dao.vo.BaseVO;

public class Equipment extends BaseVO implements Serializable 
{
	private static final long serialVersionUID = 8843164094299316377L;

	private String eqnum;
	private String rowstamp;
	private String parent;
	private String serialnum;
	private String assetnum;
	private String location;
	private String description;
	private String vendor;
	private String failurecode;
	private String manufacturer;
	private Double purchaseprice;
	private Double replacecost;
	private Date installdate;
	private Date warrantyexpdate;
	private Double meterreading;
	private Double avgmeterunit;
	private Double totalcost;
	private Double ytdcost;
	private Double budgetcost;
	private String classification;
	private String calnum;
	private String isrunning;
	private String itemnum;
	private Date readingdate;
	private Double unchargedcost;
	private Double totunchargedcost;
	private Double totdowntime;
	private Date statusdate;
	private Date changedate;
	private String changeby;
	private String eq1;
	private String eq2;
	private String eq3;
	private String eq4;
	private Double eq5;
	private Date eq6;
	private Double eq7;
	private String eq8;
	private String eq9;
	private String eq10;
	private String eq11;
	private Double eq12;
	private String eq13;
	private String eq14;
	private String eq15;
	private String eq16;
	private String eq17;
	private Double eq18;
	private Date eq19;
	private Double eq20;
	private String eq21;
	private String eq22;
	private Double ldkey;
	private Double meterreading2;
	private Double avgmeterunit2;
	private String meterlabel1;
	private String meterlabel2;
	private String meterunit1;
	private String meterunit2;
	private Date readingdate2;
	private Date eq23;
	private Double eq24;
	private Double priority;
	private Double invcost;
	private String glaccount;
	private String rotsuspacct;
	private String children;
	private String binnum;
	private String disabled;
	private String classstructureid;
	private String inheritmeter1chang;
	private String inheritmeter2chang;
	private Double meter1weightprcnt;
	private Double meter2weightprcnt;
	private String importdeltameter1;
	private String importdeltameter2;
	private String sourcesysid;
	private String ownersysid;
	private String externalrefid;
	private String siteid;
	private String orgid;
	private Double rollover1;
	private Double rollover2;
	private String regInd;
	private Double label;
	private String eqptTyp;
	private String monLvl;
	private String func;
	private Date commDt;
	private String assetattribute;
	private Double assetCost;
	private Double eqQty;
	private Date decommDt;
	private Date replaceDt;
	private String replaceType;
	private String agency;
	private Double kmMarking;
	private String lampPostNum;
	private String leasedLineNum;
	private String direction;
	private Date dlpEndDt;
	private Date warrStartDt;
	private Date warrEndDt;
	private String cntrtRouteFlg;
	private String instlCtrt;
	private String maintCtrt;
	private String expresswaycode;
	private String rmk;
	private String pubAccNum;
	private String loopTyp;
	private String locDesc;
	private String emlNtfySysadm;
	private String emlNtfyUser;
	private String felcode;
	private String eqcode;
	private String phase;
	private String reptRequired;
	private Double weightage;
	private String modelnum;
	private String brndNam;
	private String structDesign;
	private String mtCode;
	private String system;
	private String poleTyp;
	private String department;
	private String inPmSched;
	private String orrirr;
	private String grc;
	private String cdc;
	private String constituency;
	private String eqptrfid;
	//private Workorder workorder;

	// Constructors
	
	/** default constructor */
	public Equipment() {
	}
	
    public String getRowstamp() {
        return this.rowstamp;
    }
    
    public void setRowstamp(String rowstamp) {
        this.rowstamp = rowstamp;
    }

    public String getEqnum() {
        return this.eqnum;
    }
    
    public void setEqnum(String eqnum) {
        this.eqnum = eqnum;
    }

    public String getParent() {
        return this.parent;
    }
    
    public void setParent(String parent) {
        this.parent = parent;
    }

    public String getSerialnum() {
        return this.serialnum;
    }
    
    public void setSerialnum(String serialnum) {
        this.serialnum = serialnum;
    }

    public String getAssetnum() {
        return this.assetnum;
    }
    
    public void setAssetnum(String assetnum) {
        this.assetnum = assetnum;
    }

    public String getLocation() {
        return this.location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }

    public String getVendor() {
        return this.vendor;
    }
    
    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getFailurecode() {
        return this.failurecode;
    }
    
    public void setFailurecode(String failurecode) {
        this.failurecode = failurecode;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Double getPurchaseprice() {
        return this.purchaseprice;
    }
    
    public void setPurchaseprice(Double purchaseprice) {
        this.purchaseprice = purchaseprice;
    }

    public Double getReplacecost() {
        return this.replacecost;
    }
    
    public void setReplacecost(Double replacecost) {
        this.replacecost = replacecost;
    }

    public Date getInstalldate() {
        return this.installdate;
    }
    
    public void setInstalldate(Date installdate) {
        this.installdate = installdate;
    }

    public Date getWarrantyexpdate() {
        return this.warrantyexpdate;
    }
    
    public void setWarrantyexpdate(Date warrantyexpdate) {
        this.warrantyexpdate = warrantyexpdate;
    }

    public Double getMeterreading() {
        return this.meterreading;
    }
    
    public void setMeterreading(Double meterreading) {
        this.meterreading = meterreading;
    }

    public Double getAvgmeterunit() {
        return this.avgmeterunit;
    }
    
    public void setAvgmeterunit(Double avgmeterunit) {
        this.avgmeterunit = avgmeterunit;
    }

    public Double getTotalcost() {
        return this.totalcost;
    }
    
    public void setTotalcost(Double totalcost) {
        this.totalcost = totalcost;
    }

    public Double getYtdcost() {
        return this.ytdcost;
    }
    
    public void setYtdcost(Double ytdcost) {
        this.ytdcost = ytdcost;
    }

    public Double getBudgetcost() {
        return this.budgetcost;
    }
    
    public void setBudgetcost(Double budgetcost) {
        this.budgetcost = budgetcost;
    }

    public String getClassification() {
        return this.classification;
    }
    
    public void setClassification(String classification) {
        this.classification = classification;
    }

    public String getCalnum() {
        return this.calnum;
    }
    
    public void setCalnum(String calnum) {
        this.calnum = calnum;
    }

    public String getIsrunning() {
        return this.isrunning;
    }
    
    public void setIsrunning(String isrunning) {
        this.isrunning = isrunning;
    }

    public String getItemnum() {
        return this.itemnum;
    }
    
    public void setItemnum(String itemnum) {
        this.itemnum = itemnum;
    }

    public Date getReadingdate() {
        return this.readingdate;
    }
    
    public void setReadingdate(Date readingdate) {
        this.readingdate = readingdate;
    }

    public Double getUnchargedcost() {
        return this.unchargedcost;
    }
    
    public void setUnchargedcost(Double unchargedcost) {
        this.unchargedcost = unchargedcost;
    }

    public Double getTotunchargedcost() {
        return this.totunchargedcost;
    }
    
    public void setTotunchargedcost(Double totunchargedcost) {
        this.totunchargedcost = totunchargedcost;
    }

    public Double getTotdowntime() {
        return this.totdowntime;
    }
    
    public void setTotdowntime(Double totdowntime) {
        this.totdowntime = totdowntime;
    }

    public Date getStatusdate() {
        return this.statusdate;
    }
    
    public void setStatusdate(Date statusdate) {
        this.statusdate = statusdate;
    }

    public Date getChangedate() {
        return this.changedate;
    }
    
    public void setChangedate(Date changedate) {
        this.changedate = changedate;
    }

    public String getChangeby() {
        return this.changeby;
    }
    
    public void setChangeby(String changeby) {
        this.changeby = changeby;
    }

    public String getEq1() {
        return this.eq1;
    }
    
    public void setEq1(String eq1) {
        this.eq1 = eq1;
    }

    public String getEq2() {
        return this.eq2;
    }
    
    public void setEq2(String eq2) {
        this.eq2 = eq2;
    }

    public String getEq3() {
        return this.eq3;
    }
    
    public void setEq3(String eq3) {
        this.eq3 = eq3;
    }

    public String getEq4() {
        return this.eq4;
    }
    
    public void setEq4(String eq4) {
        this.eq4 = eq4;
    }

    public Double getEq5() {
        return this.eq5;
    }
    
    public void setEq5(Double eq5) {
        this.eq5 = eq5;
    }

    public Date getEq6() {
        return this.eq6;
    }
    
    public void setEq6(Date eq6) {
        this.eq6 = eq6;
    }

    public Double getEq7() {
        return this.eq7;
    }
    
    public void setEq7(Double eq7) {
        this.eq7 = eq7;
    }

    public String getEq8() {
        return this.eq8;
    }
    
    public void setEq8(String eq8) {
        this.eq8 = eq8;
    }

    public String getEq9() {
        return this.eq9;
    }
    
    public void setEq9(String eq9) {
        this.eq9 = eq9;
    }

    public String getEq10() {
        return this.eq10;
    }
    
    public void setEq10(String eq10) {
        this.eq10 = eq10;
    }

    public String getEq11() {
        return this.eq11;
    }
    
    public void setEq11(String eq11) {
        this.eq11 = eq11;
    }

    public Double getEq12() {
        return this.eq12;
    }
    
    public void setEq12(Double eq12) {
        this.eq12 = eq12;
    }

    public String getEq13() {
        return this.eq13;
    }
    
    public void setEq13(String eq13) {
        this.eq13 = eq13;
    }

    public String getEq14() {
        return this.eq14;
    }
    
    public void setEq14(String eq14) {
        this.eq14 = eq14;
    }

    public String getEq15() {
        return this.eq15;
    }
    
    public void setEq15(String eq15) {
        this.eq15 = eq15;
    }

    public String getEq16() {
        return this.eq16;
    }
    
    public void setEq16(String eq16) {
        this.eq16 = eq16;
    }

    public String getEq17() {
        return this.eq17;
    }
    
    public void setEq17(String eq17) {
        this.eq17 = eq17;
    }

    public Double getEq18() {
        return this.eq18;
    }
    
    public void setEq18(Double eq18) {
        this.eq18 = eq18;
    }

    public Date getEq19() {
        return this.eq19;
    }
    
    public void setEq19(Date eq19) {
        this.eq19 = eq19;
    }

    public Double getEq20() {
        return this.eq20;
    }
    
    public void setEq20(Double eq20) {
        this.eq20 = eq20;
    }

    public String getEq21() {
        return this.eq21;
    }
    
    public void setEq21(String eq21) {
        this.eq21 = eq21;
    }

    public String getEq22() {
        return this.eq22;
    }
    
    public void setEq22(String eq22) {
        this.eq22 = eq22;
    }

    public Double getLdkey() {
        return this.ldkey;
    }
    
    public void setLdkey(Double ldkey) {
        this.ldkey = ldkey;
    }

    public Double getMeterreading2() {
        return this.meterreading2;
    }
    
    public void setMeterreading2(Double meterreading2) {
        this.meterreading2 = meterreading2;
    }

    public Double getAvgmeterunit2() {
        return this.avgmeterunit2;
    }
    
    public void setAvgmeterunit2(Double avgmeterunit2) {
        this.avgmeterunit2 = avgmeterunit2;
    }

    public String getMeterlabel1() {
        return this.meterlabel1;
    }
    
    public void setMeterlabel1(String meterlabel1) {
        this.meterlabel1 = meterlabel1;
    }

    public String getMeterlabel2() {
        return this.meterlabel2;
    }
    
    public void setMeterlabel2(String meterlabel2) {
        this.meterlabel2 = meterlabel2;
    }

    public String getMeterunit1() {
        return this.meterunit1;
    }
    
    public void setMeterunit1(String meterunit1) {
        this.meterunit1 = meterunit1;
    }

    public String getMeterunit2() {
        return this.meterunit2;
    }
    
    public void setMeterunit2(String meterunit2) {
        this.meterunit2 = meterunit2;
    }

    public Date getReadingdate2() {
        return this.readingdate2;
    }
    
    public void setReadingdate2(Date readingdate2) {
        this.readingdate2 = readingdate2;
    }

    public Date getEq23() {
        return this.eq23;
    }
    
    public void setEq23(Date eq23) {
        this.eq23 = eq23;
    }

    public Double getEq24() {
        return this.eq24;
    }
    
    public void setEq24(Double eq24) {
        this.eq24 = eq24;
    }

    public Double getPriority() {
        return this.priority;
    }
    
    public void setPriority(Double priority) {
        this.priority = priority;
    }

    public Double getInvcost() {
        return this.invcost;
    }
    
    public void setInvcost(Double invcost) {
        this.invcost = invcost;
    }

    public String getGlaccount() {
        return this.glaccount;
    }
    
    public void setGlaccount(String glaccount) {
        this.glaccount = glaccount;
    }

    public String getRotsuspacct() {
        return this.rotsuspacct;
    }
    
    public void setRotsuspacct(String rotsuspacct) {
        this.rotsuspacct = rotsuspacct;
    }

    public String getChildren() {
        return this.children;
    }
    
    public void setChildren(String children) {
        this.children = children;
    }

    public String getBinnum() {
        return this.binnum;
    }
    
    public void setBinnum(String binnum) {
        this.binnum = binnum;
    }

    public String getDisabled() {
        return this.disabled;
    }
    
    public void setDisabled(String disabled) {
        this.disabled = disabled;
    }

    public String getClassstructureid() {
        return this.classstructureid;
    }
    
    public void setClassstructureid(String classstructureid) {
        this.classstructureid = classstructureid;
    }

    public String getInheritmeter1chang() {
        return this.inheritmeter1chang;
    }
    
    public void setInheritmeter1chang(String inheritmeter1chang) {
        this.inheritmeter1chang = inheritmeter1chang;
    }

    public String getInheritmeter2chang() {
        return this.inheritmeter2chang;
    }
    
    public void setInheritmeter2chang(String inheritmeter2chang) {
        this.inheritmeter2chang = inheritmeter2chang;
    }

    public Double getMeter1weightprcnt() {
        return this.meter1weightprcnt;
    }
    
    public void setMeter1weightprcnt(Double meter1weightprcnt) {
        this.meter1weightprcnt = meter1weightprcnt;
    }

    public Double getMeter2weightprcnt() {
        return this.meter2weightprcnt;
    }
    
    public void setMeter2weightprcnt(Double meter2weightprcnt) {
        this.meter2weightprcnt = meter2weightprcnt;
    }

    public String getImportdeltameter1() {
        return this.importdeltameter1;
    }
    
    public void setImportdeltameter1(String importdeltameter1) {
        this.importdeltameter1 = importdeltameter1;
    }

    public String getImportdeltameter2() {
        return this.importdeltameter2;
    }
    
    public void setImportdeltameter2(String importdeltameter2) {
        this.importdeltameter2 = importdeltameter2;
    }

    public String getSourcesysid() {
        return this.sourcesysid;
    }
    
    public void setSourcesysid(String sourcesysid) {
        this.sourcesysid = sourcesysid;
    }

    public String getOwnersysid() {
        return this.ownersysid;
    }
    
    public void setOwnersysid(String ownersysid) {
        this.ownersysid = ownersysid;
    }

    public String getExternalrefid() {
        return this.externalrefid;
    }
    
    public void setExternalrefid(String externalrefid) {
        this.externalrefid = externalrefid;
    }

    public String getSiteid() {
        return this.siteid;
    }
    
    public void setSiteid(String siteid) {
        this.siteid = siteid;
    }

    public String getOrgid() {
        return this.orgid;
    }
    
    public void setOrgid(String orgid) {
        this.orgid = orgid;
    }

    public Double getRollover1() {
        return this.rollover1;
    }
    
    public void setRollover1(Double rollover1) {
        this.rollover1 = rollover1;
    }

    public Double getRollover2() {
        return this.rollover2;
    }
    
    public void setRollover2(Double rollover2) {
        this.rollover2 = rollover2;
    }

    public String getRegInd() {
        return this.regInd;
    }
    
    public void setRegInd(String regInd) {
        this.regInd = regInd;
    }

    public Double getLabel() {
        return this.label;
    }
    
    public void setLabel(Double label) {
        this.label = label;
    }

    public String getEqptTyp() {
        return this.eqptTyp;
    }
    
    public void setEqptTyp(String eqptTyp) {
        this.eqptTyp = eqptTyp;
    }

    public String getMonLvl() {
        return this.monLvl;
    }
    
    public void setMonLvl(String monLvl) {
        this.monLvl = monLvl;
    }

    public String getFunc() {
        return this.func;
    }
    
    public void setFunc(String func) {
        this.func = func;
    }

    public Date getCommDt() {
        return this.commDt;
    }
    
    public void setCommDt(Date commDt) {
        this.commDt = commDt;
    }

    public String getAssetattribute() {
        return this.assetattribute;
    }
    
    public void setAssetattribute(String assetattribute) {
        this.assetattribute = assetattribute;
    }

    public Double getAssetCost() {
        return this.assetCost;
    }
    
    public void setAssetCost(Double assetCost) {
        this.assetCost = assetCost;
    }

    public Double getEqQty() {
        return this.eqQty;
    }
    
    public void setEqQty(Double eqQty) {
        this.eqQty = eqQty;
    }

    public Date getDecommDt() {
        return this.decommDt;
    }
    
    public void setDecommDt(Date decommDt) {
        this.decommDt = decommDt;
    }

    public Date getReplaceDt() {
        return this.replaceDt;
    }
    
    public void setReplaceDt(Date replaceDt) {
        this.replaceDt = replaceDt;
    }

    public String getReplaceType() {
        return this.replaceType;
    }
    
    public void setReplaceType(String replaceType) {
        this.replaceType = replaceType;
    }

    public String getAgency() {
        return this.agency;
    }
    
    public void setAgency(String agency) {
        this.agency = agency;
    }

    public Double getKmMarking() {
        return this.kmMarking;
    }
    
    public void setKmMarking(Double kmMarking) {
        this.kmMarking = kmMarking;
    }

    public String getLampPostNum() {
        return this.lampPostNum;
    }
    
    public void setLampPostNum(String lampPostNum) {
        this.lampPostNum = lampPostNum;
    }

    public String getLeasedLineNum() {
        return this.leasedLineNum;
    }
    
    public void setLeasedLineNum(String leasedLineNum) {
        this.leasedLineNum = leasedLineNum;
    }

    public String getDirection() {
        return this.direction;
    }
    
    public void setDirection(String direction) {
        this.direction = direction;
    }

    public Date getDlpEndDt() {
        return this.dlpEndDt;
    }
    
    public void setDlpEndDt(Date dlpEndDt) {
        this.dlpEndDt = dlpEndDt;
    }

    public Date getWarrStartDt() {
        return this.warrStartDt;
    }
    
    public void setWarrStartDt(Date warrStartDt) {
        this.warrStartDt = warrStartDt;
    }

    public Date getWarrEndDt() {
        return this.warrEndDt;
    }
    
    public void setWarrEndDt(Date warrEndDt) {
        this.warrEndDt = warrEndDt;
    }

    public String getCntrtRouteFlg() {
        return this.cntrtRouteFlg;
    }
    
    public void setCntrtRouteFlg(String cntrtRouteFlg) {
        this.cntrtRouteFlg = cntrtRouteFlg;
    }

    public String getInstlCtrt() {
        return this.instlCtrt;
    }
    
    public void setInstlCtrt(String instlCtrt) {
        this.instlCtrt = instlCtrt;
    }

    public String getMaintCtrt() {
        return this.maintCtrt;
    }
    
    public void setMaintCtrt(String maintCtrt) {
        this.maintCtrt = maintCtrt;
    }

    public String getExpresswaycode() {
        return this.expresswaycode;
    }
    
    public void setExpresswaycode(String expresswaycode) {
        this.expresswaycode = expresswaycode;
    }

    public String getRmk() {
        return this.rmk;
    }
    
    public void setRmk(String rmk) {
        this.rmk = rmk;
    }

    public String getPubAccNum() {
        return this.pubAccNum;
    }
    
    public void setPubAccNum(String pubAccNum) {
        this.pubAccNum = pubAccNum;
    }

    public String getLoopTyp() {
        return this.loopTyp;
    }
    
    public void setLoopTyp(String loopTyp) {
        this.loopTyp = loopTyp;
    }

    public String getLocDesc() {
        return this.locDesc;
    }
    
    public void setLocDesc(String locDesc) {
        this.locDesc = locDesc;
    }

    public String getEmlNtfySysadm() {
        return this.emlNtfySysadm;
    }
    
    public void setEmlNtfySysadm(String emlNtfySysadm) {
        this.emlNtfySysadm = emlNtfySysadm;
    }

    public String getEmlNtfyUser() {
        return this.emlNtfyUser;
    }
    
    public void setEmlNtfyUser(String emlNtfyUser) {
        this.emlNtfyUser = emlNtfyUser;
    }

    public String getFelcode() {
        return this.felcode;
    }
    
    public void setFelcode(String felcode) {
        this.felcode = felcode;
    }

    public String getEqcode() {
        return this.eqcode;
    }
    
    public void setEqcode(String eqcode) {
        this.eqcode = eqcode;
    }

    public String getPhase() {
        return this.phase;
    }
    
    public void setPhase(String phase) {
        this.phase = phase;
    }

    public String getReptRequired() {
        return this.reptRequired;
    }
    
    public void setReptRequired(String reptRequired) {
        this.reptRequired = reptRequired;
    }

    public Double getWeightage() {
        return this.weightage;
    }
    
    public void setWeightage(Double weightage) {
        this.weightage = weightage;
    }

    public String getModelnum() {
        return this.modelnum;
    }
    
    public void setModelnum(String modelnum) {
        this.modelnum = modelnum;
    }

    public String getBrndNam() {
        return this.brndNam;
    }
    
    public void setBrndNam(String brndNam) {
        this.brndNam = brndNam;
    }

    public String getStructDesign() {
        return this.structDesign;
    }
    
    public void setStructDesign(String structDesign) {
        this.structDesign = structDesign;
    }

    public String getMtCode() {
        return this.mtCode;
    }
    
    public void setMtCode(String mtCode) {
        this.mtCode = mtCode;
    }

    public String getSystem() {
        return this.system;
    }
    
    public void setSystem(String system) {
        this.system = system;
    }

    public String getPoleTyp() {
        return this.poleTyp;
    }
    
    public void setPoleTyp(String poleTyp) {
        this.poleTyp = poleTyp;
    }

    public String getDepartment() {
        return this.department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }

    public String getInPmSched() {
        return this.inPmSched;
    }
    
    public void setInPmSched(String inPmSched) {
        this.inPmSched = inPmSched;
    }

    public String getOrrirr() {
        return this.orrirr;
    }
    
    public void setOrrirr(String orrirr) {
        this.orrirr = orrirr;
    }

    public String getGrc() {
        return this.grc;
    }
    
    public void setGrc(String grc) {
        this.grc = grc;
    }

    public String getCdc() {
        return this.cdc;
    }
    
    public void setCdc(String cdc) {
        this.cdc = cdc;
    }

    public String getConstituency() {
        return this.constituency;
    }
    
    public void setConstituency(String constituency) {
        this.constituency = constituency;
    }

	public String getEqptrfid() {
		return eqptrfid;
	}

	public void setEqptrfid(String eqptrfid) {
		this.eqptrfid = eqptrfid;
	}

	/*public Workorder getWorkorder() {
		return workorder;
	}

	public void setWorkorder(Workorder workorder) {
		this.workorder = workorder;
	}*/
	
	public boolean equals(Object other) 
	{
		if (this == other) {
			return true;
		}

		if (!(other instanceof Equipment)) {
			return false;
		}

		Equipment castOther = (Equipment) other;
		return new EqualsBuilder()
		          .append(getEqnum(), castOther.getEqnum())
		          .isEquals();
	}
}
