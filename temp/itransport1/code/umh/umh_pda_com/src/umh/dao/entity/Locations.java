package umh.dao.entity;

import umh.dao.vo.BaseVO;
import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class Locations extends BaseVO implements Serializable
{
	private static final long serialVersionUID = 3067143890522436068L;

	private LocationsPK locationsPK;
	private String rowstamp;
    private String description;
    private Integer ldkey;
    private String type;
    private String controlacc;
    private String glaccount;
    private String purchvaracc;
    private String invoicevaracc;
    private String curvaracc;
    private String shrinkageacc;
    private String invcostadjacc;
    private String receiptvaracc;
    private String changeby;
    private Date changedate;
    private String lo1;
    private String lo2;
    private String lo3;
    private String lo4;
    private String lo5;
    private String disabled;
    private String oldcontrolacc;
    private String oldshrinkageacc;
    private String oldinvcostadjacc;
    private String classstructureid;
    private String gisparam1;
    private String gisparam2;
    private String gisparam3;
    private String lo6;
    private String lo7;
    private String lo8;
    private Double lo9;
    private Date lo10;
    private Double lo11;
    private Double lo12;
    private String lo13;
    private Integer lo14;
    private String lo15;
    private String sourcesysid;
    private String ownersysid;
    private String externalrefid;
    private String apiseq;
    private String interid;
    private String migchangeid;
    private String sendersysid;
    private String intlabrec;
    private String isdefault;
    private String shiptoaddresscode;
    private String shiptolaborcode;
    private String billtoaddresscode;
    private String billtolaborcode;
    private String intersecNum;
    private String leaseLineNum;
    private String pubAccNum;
    private String assetNum;
    private String instlCtrt;
    private Date instlDt;
    private Date commDt;
    private String commRmk;
    private Date decommDt;
    private String maintCtrt;
    private String paintCtrtAft;
    private String ctlrInstlCtrtr;
    private Date ctlrInstlDt;
    private Date ctlrDlpEndDt;
    private String poleInstlCtrtr;
    private Date poleInstlDt;
    private Date poleDlpEndDt;
    private String pbInstlCtrtr;
    private Date pbInstlDt;
    private Date pbDlpEndDt;
    private String ledInstlCtrtr;
    private Date ledInstlDt;
    private Date ledDlpEndDt;
    private String bzInstlCtrtr;
    private Date bzInstlDt;
    private Date bzDlpEndDt;
    private String aspInstlCtrtr;
    private Date aspInstlDt;
    private Date aspDlpEndDt;
    private String cdInstlCtrtr;
    private Date cdInstlDt;
    private Date cdDlpEndDt;
    private Date recablingDt;
    private String recablingCtrtr;
    private String isPriority;
    private String isVip;
    private String isPartTm;
    private String partTmOp;
    private String rmk;
    private String glideInd;
    private String feederCable;
    private Double assetCost;
    private String cntrtRouteFlg;
    private String ledWrtyCtrtr;
    private Date ledWrtyStrDt;
    private Date ledWrtyEndDt;
    private Integer numPbBig;
    private Integer numPbSmall;
    private Integer numBzAual;
    private Integer numBzAtcu;
    private Integer numCd;
    private Date ctlrCommDt;
    private Date ctlrDecommDt;
    private String ctlrTyp;
    private Integer numCtlr;
    private Integer numMeterBox;
    private Integer numDistbnBox;
    private String ctlrParts;
    private String ctlrRmk;
    private String parent;
    private String locTyp;
    private Integer polePaintFreq;
    private Date lastPolePaintDt;
    private String paveTyp;
    private Double pctRPave;
    private String hasDl;
    private String juncTyp;
    private String juncMonLvl;
    private Integer numJalAsp;
    private String cdTyp;
    private Integer priority;
    private String poleMaintCtrt;
    private String ledMaintCtrt;
    private String expresswaycode;
    private String direction;
    private Date ledCommDt;
    private Date recablingCommDt;
    private Date ledRetroDt;
    private String paveRmk;
    private String ctlrMaintCtrt;
    private Date poleCommDt;
    private String feederCableRmk;
    private String ledMaintCtrtr;
    private String instlCtrtr;
    private Date ledLastReplDt;
    private String poleRmk;
    private String cdRmk;
    private String pbRmk;
    private String bzRmk;
    private Date dlpEndDt;
    private String pbTyp;
    private String bzTyp;
    private String isCErp;
    private String isCMrt;
    private String isCRed;
    private String isCVip;
    private String isCOthers;
    private String isLHdb;
    private String isLPrivate;
    private String isLInd;
    private String isLBusint;
    private String isLVip;
    private String isLOthers;
    private String CRmk;
    private String LRmk;
    private String lsSchdRmk;
    private String lsSchdCmt;
    private String loopInstlCtrtr;
    private String loopMaintCtrt;
    private Date vrfyDt;
    private String isCtlr;
    private String isFeature;
    private String isCFlyovr;
    private String isCBridge;
    private String isLFlyovr;
    private String isLBridge;
    private Date lastCtlrSvcDt;
    private Date lastPestSvcDt;
    private String usrDisabled;
    private String sysDisabled;
    private String mtCode;
    private String telcoNo;
    private String phaseNo;
    private String impRstc;
    private String impRmk;
    private Date YStart;
    private Date YEnd;
    private Date YStartLast;
    private Date YEndLast;
    private Date NDate;
    private Date NDateLast;
    private Date lstReinstDt;
    private Date ltstReinstDt;
    private String impRmkY;
    private String orrirr;
    private String grc;
    private String cdc;
    private String constituency;
    private String locEq;
    private String locrfid;

	public void setLocationsPK(LocationsPK locationsPK) {
		this.locationsPK = locationsPK;
	}
	public LocationsPK getLocationsPK() {
		return locationsPK;
	}
	public String getRowstamp() {
		return rowstamp;
	}
	public void setRowstamp(String rowstamp) {
		this.rowstamp = rowstamp;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Integer getLdkey() {
		return ldkey;
	}
	public void setLdkey(Integer ldkey) {
		this.ldkey = ldkey;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getControlacc() {
		return controlacc;
	}
	public void setControlacc(String controlacc) {
		this.controlacc = controlacc;
	}
	public String getGlaccount() {
		return glaccount;
	}
	public void setGlaccount(String glaccount) {
		this.glaccount = glaccount;
	}
	public String getPurchvaracc() {
		return purchvaracc;
	}
	public void setPurchvaracc(String purchvaracc) {
		this.purchvaracc = purchvaracc;
	}
	public String getInvoicevaracc() {
		return invoicevaracc;
	}
	public void setInvoicevaracc(String invoicevaracc) {
		this.invoicevaracc = invoicevaracc;
	}
	public String getCurvaracc() {
		return curvaracc;
	}
	public void setCurvaracc(String curvaracc) {
		this.curvaracc = curvaracc;
	}
	public String getShrinkageacc() {
		return shrinkageacc;
	}
	public void setShrinkageacc(String shrinkageacc) {
		this.shrinkageacc = shrinkageacc;
	}
	public String getInvcostadjacc() {
		return invcostadjacc;
	}
	public void setInvcostadjacc(String invcostadjacc) {
		this.invcostadjacc = invcostadjacc;
	}
	public String getReceiptvaracc() {
		return receiptvaracc;
	}
	public void setReceiptvaracc(String receiptvaracc) {
		this.receiptvaracc = receiptvaracc;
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
	public String getLo1() {
		return lo1;
	}
	public void setLo1(String lo1) {
		this.lo1 = lo1;
	}
	public String getLo2() {
		return lo2;
	}
	public void setLo2(String lo2) {
		this.lo2 = lo2;
	}
	public String getLo3() {
		return lo3;
	}
	public void setLo3(String lo3) {
		this.lo3 = lo3;
	}
	public String getLo4() {
		return lo4;
	}
	public void setLo4(String lo4) {
		this.lo4 = lo4;
	}
	public String getLo5() {
		return lo5;
	}
	public void setLo5(String lo5) {
		this.lo5 = lo5;
	}
	public String getDisabled() {
		return disabled;
	}
	public void setDisabled(String disabled) {
		this.disabled = disabled;
	}
	public String getOldcontrolacc() {
		return oldcontrolacc;
	}
	public void setOldcontrolacc(String oldcontrolacc) {
		this.oldcontrolacc = oldcontrolacc;
	}
	public String getOldshrinkageacc() {
		return oldshrinkageacc;
	}
	public void setOldshrinkageacc(String oldshrinkageacc) {
		this.oldshrinkageacc = oldshrinkageacc;
	}
	public String getOldinvcostadjacc() {
		return oldinvcostadjacc;
	}
	public void setOldinvcostadjacc(String oldinvcostadjacc) {
		this.oldinvcostadjacc = oldinvcostadjacc;
	}
	public String getClassstructureid() {
		return classstructureid;
	}
	public void setClassstructureid(String classstructureid) {
		this.classstructureid = classstructureid;
	}
	public String getGisparam1() {
		return gisparam1;
	}
	public void setGisparam1(String gisparam1) {
		this.gisparam1 = gisparam1;
	}
	public String getGisparam2() {
		return gisparam2;
	}
	public void setGisparam2(String gisparam2) {
		this.gisparam2 = gisparam2;
	}
	public String getGisparam3() {
		return gisparam3;
	}
	public void setGisparam3(String gisparam3) {
		this.gisparam3 = gisparam3;
	}
	public String getLo6() {
		return lo6;
	}
	public void setLo6(String lo6) {
		this.lo6 = lo6;
	}
	public String getLo7() {
		return lo7;
	}
	public void setLo7(String lo7) {
		this.lo7 = lo7;
	}
	public String getLo8() {
		return lo8;
	}
	public void setLo8(String lo8) {
		this.lo8 = lo8;
	}
	public Double getLo9() {
		return lo9;
	}
	public void setLo9(Double lo9) {
		this.lo9 = lo9;
	}
	public Date getLo10() {
		return lo10;
	}
	public void setLo10(Date lo10) {
		this.lo10 = lo10;
	}
	public Double getLo11() {
		return lo11;
	}
	public void setLo11(Double lo11) {
		this.lo11 = lo11;
	}
	public Double getLo12() {
		return lo12;
	}
	public void setLo12(Double lo12) {
		this.lo12 = lo12;
	}
	public String getLo13() {
		return lo13;
	}
	public void setLo13(String lo13) {
		this.lo13 = lo13;
	}
	public Integer getLo14() {
		return lo14;
	}
	public void setLo14(Integer lo14) {
		this.lo14 = lo14;
	}
	public String getLo15() {
		return lo15;
	}
	public void setLo15(String lo15) {
		this.lo15 = lo15;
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
	public String getIntlabrec() {
		return intlabrec;
	}
	public void setIntlabrec(String intlabrec) {
		this.intlabrec = intlabrec;
	}
	public String getIsdefault() {
		return isdefault;
	}
	public void setIsdefault(String isdefault) {
		this.isdefault = isdefault;
	}
	public String getShiptoaddresscode() {
		return shiptoaddresscode;
	}
	public void setShiptoaddresscode(String shiptoaddresscode) {
		this.shiptoaddresscode = shiptoaddresscode;
	}
	public String getShiptolaborcode() {
		return shiptolaborcode;
	}
	public void setShiptolaborcode(String shiptolaborcode) {
		this.shiptolaborcode = shiptolaborcode;
	}
	public String getBilltoaddresscode() {
		return billtoaddresscode;
	}
	public void setBilltoaddresscode(String billtoaddresscode) {
		this.billtoaddresscode = billtoaddresscode;
	}
	public String getBilltolaborcode() {
		return billtolaborcode;
	}
	public void setBilltolaborcode(String billtolaborcode) {
		this.billtolaborcode = billtolaborcode;
	}
	public String getIntersecNum() {
		return intersecNum;
	}
	public void setIntersecNum(String intersecNum) {
		this.intersecNum = intersecNum;
	}
	public String getLeaseLineNum() {
		return leaseLineNum;
	}
	public void setLeaseLineNum(String leaseLineNum) {
		this.leaseLineNum = leaseLineNum;
	}
	public String getPubAccNum() {
		return pubAccNum;
	}
	public void setPubAccNum(String pubAccNum) {
		this.pubAccNum = pubAccNum;
	}
	public String getAssetNum() {
		return assetNum;
	}
	public void setAssetNum(String assetNum) {
		this.assetNum = assetNum;
	}
	public String getInstlCtrt() {
		return instlCtrt;
	}
	public void setInstlCtrt(String instlCtrt) {
		this.instlCtrt = instlCtrt;
	}
	public Date getInstlDt() {
		return instlDt;
	}
	public void setInstlDt(Date instlDt) {
		this.instlDt = instlDt;
	}
	public Date getCommDt() {
		return commDt;
	}
	public void setCommDt(Date commDt) {
		this.commDt = commDt;
	}
	public String getCommRmk() {
		return commRmk;
	}
	public void setCommRmk(String commRmk) {
		this.commRmk = commRmk;
	}
	public Date getDecommDt() {
		return decommDt;
	}
	public void setDecommDt(Date decommDt) {
		this.decommDt = decommDt;
	}
	public String getMaintCtrt() {
		return maintCtrt;
	}
	public void setMaintCtrt(String maintCtrt) {
		this.maintCtrt = maintCtrt;
	}
	public String getPaintCtrtAft() {
		return paintCtrtAft;
	}
	public void setPaintCtrtAft(String paintCtrtAft) {
		this.paintCtrtAft = paintCtrtAft;
	}
	public String getCtlrInstlCtrtr() {
		return ctlrInstlCtrtr;
	}
	public void setCtlrInstlCtrtr(String ctlrInstlCtrtr) {
		this.ctlrInstlCtrtr = ctlrInstlCtrtr;
	}
	public Date getCtlrInstlDt() {
		return ctlrInstlDt;
	}
	public void setCtlrInstlDt(Date ctlrInstlDt) {
		this.ctlrInstlDt = ctlrInstlDt;
	}
	public Date getCtlrDlpEndDt() {
		return ctlrDlpEndDt;
	}
	public void setCtlrDlpEndDt(Date ctlrDlpEndDt) {
		this.ctlrDlpEndDt = ctlrDlpEndDt;
	}
	public String getPoleInstlCtrtr() {
		return poleInstlCtrtr;
	}
	public void setPoleInstlCtrtr(String poleInstlCtrtr) {
		this.poleInstlCtrtr = poleInstlCtrtr;
	}
	public Date getPoleInstlDt() {
		return poleInstlDt;
	}
	public void setPoleInstlDt(Date poleInstlDt) {
		this.poleInstlDt = poleInstlDt;
	}
	public Date getPoleDlpEndDt() {
		return poleDlpEndDt;
	}
	public void setPoleDlpEndDt(Date poleDlpEndDt) {
		this.poleDlpEndDt = poleDlpEndDt;
	}
	public String getPbInstlCtrtr() {
		return pbInstlCtrtr;
	}
	public void setPbInstlCtrtr(String pbInstlCtrtr) {
		this.pbInstlCtrtr = pbInstlCtrtr;
	}
	public Date getPbInstlDt() {
		return pbInstlDt;
	}
	public void setPbInstlDt(Date pbInstlDt) {
		this.pbInstlDt = pbInstlDt;
	}
	public Date getPbDlpEndDt() {
		return pbDlpEndDt;
	}
	public void setPbDlpEndDt(Date pbDlpEndDt) {
		this.pbDlpEndDt = pbDlpEndDt;
	}
	public String getLedInstlCtrtr() {
		return ledInstlCtrtr;
	}
	public void setLedInstlCtrtr(String ledInstlCtrtr) {
		this.ledInstlCtrtr = ledInstlCtrtr;
	}
	public Date getLedInstlDt() {
		return ledInstlDt;
	}
	public void setLedInstlDt(Date ledInstlDt) {
		this.ledInstlDt = ledInstlDt;
	}
	public Date getLedDlpEndDt() {
		return ledDlpEndDt;
	}
	public void setLedDlpEndDt(Date ledDlpEndDt) {
		this.ledDlpEndDt = ledDlpEndDt;
	}
	public String getBzInstlCtrtr() {
		return bzInstlCtrtr;
	}
	public void setBzInstlCtrtr(String bzInstlCtrtr) {
		this.bzInstlCtrtr = bzInstlCtrtr;
	}
	public Date getBzInstlDt() {
		return bzInstlDt;
	}
	public void setBzInstlDt(Date bzInstlDt) {
		this.bzInstlDt = bzInstlDt;
	}
	public Date getBzDlpEndDt() {
		return bzDlpEndDt;
	}
	public void setBzDlpEndDt(Date bzDlpEndDt) {
		this.bzDlpEndDt = bzDlpEndDt;
	}
	public String getAspInstlCtrtr() {
		return aspInstlCtrtr;
	}
	public void setAspInstlCtrtr(String aspInstlCtrtr) {
		this.aspInstlCtrtr = aspInstlCtrtr;
	}
	public Date getAspInstlDt() {
		return aspInstlDt;
	}
	public void setAspInstlDt(Date aspInstlDt) {
		this.aspInstlDt = aspInstlDt;
	}
	public Date getAspDlpEndDt() {
		return aspDlpEndDt;
	}
	public void setAspDlpEndDt(Date aspDlpEndDt) {
		this.aspDlpEndDt = aspDlpEndDt;
	}
	public String getCdInstlCtrtr() {
		return cdInstlCtrtr;
	}
	public void setCdInstlCtrtr(String cdInstlCtrtr) {
		this.cdInstlCtrtr = cdInstlCtrtr;
	}
	public Date getCdInstlDt() {
		return cdInstlDt;
	}
	public void setCdInstlDt(Date cdInstlDt) {
		this.cdInstlDt = cdInstlDt;
	}
	public Date getCdDlpEndDt() {
		return cdDlpEndDt;
	}
	public void setCdDlpEndDt(Date cdDlpEndDt) {
		this.cdDlpEndDt = cdDlpEndDt;
	}
	public Date getRecablingDt() {
		return recablingDt;
	}
	public void setRecablingDt(Date recablingDt) {
		this.recablingDt = recablingDt;
	}
	public String getRecablingCtrtr() {
		return recablingCtrtr;
	}
	public void setRecablingCtrtr(String recablingCtrtr) {
		this.recablingCtrtr = recablingCtrtr;
	}
	public String getIsPriority() {
		return isPriority;
	}
	public void setIsPriority(String isPriority) {
		this.isPriority = isPriority;
	}
	public String getIsVip() {
		return isVip;
	}
	public void setIsVip(String isVip) {
		this.isVip = isVip;
	}
	public String getIsPartTm() {
		return isPartTm;
	}
	public void setIsPartTm(String isPartTm) {
		this.isPartTm = isPartTm;
	}
	public String getPartTmOp() {
		return partTmOp;
	}
	public void setPartTmOp(String partTmOp) {
		this.partTmOp = partTmOp;
	}
	public String getRmk() {
		return rmk;
	}
	public void setRmk(String rmk) {
		this.rmk = rmk;
	}
	public String getGlideInd() {
		return glideInd;
	}
	public void setGlideInd(String glideInd) {
		this.glideInd = glideInd;
	}
	public String getFeederCable() {
		return feederCable;
	}
	public void setFeederCable(String feederCable) {
		this.feederCable = feederCable;
	}
	public Double getAssetCost() {
		return assetCost;
	}
	public void setAssetCost(Double assetCost) {
		this.assetCost = assetCost;
	}
	public String getCntrtRouteFlg() {
		return cntrtRouteFlg;
	}
	public void setCntrtRouteFlg(String cntrtRouteFlg) {
		this.cntrtRouteFlg = cntrtRouteFlg;
	}
	public String getLedWrtyCtrtr() {
		return ledWrtyCtrtr;
	}
	public void setLedWrtyCtrtr(String ledWrtyCtrtr) {
		this.ledWrtyCtrtr = ledWrtyCtrtr;
	}
	public Date getLedWrtyStrDt() {
		return ledWrtyStrDt;
	}
	public void setLedWrtyStrDt(Date ledWrtyStrDt) {
		this.ledWrtyStrDt = ledWrtyStrDt;
	}
	public Date getLedWrtyEndDt() {
		return ledWrtyEndDt;
	}
	public void setLedWrtyEndDt(Date ledWrtyEndDt) {
		this.ledWrtyEndDt = ledWrtyEndDt;
	}
	public Integer getNumPbBig() {
		return numPbBig;
	}
	public void setNumPbBig(Integer numPbBig) {
		this.numPbBig = numPbBig;
	}
	public Integer getNumPbSmall() {
		return numPbSmall;
	}
	public void setNumPbSmall(Integer numPbSmall) {
		this.numPbSmall = numPbSmall;
	}
	public Integer getNumBzAual() {
		return numBzAual;
	}
	public void setNumBzAual(Integer numBzAual) {
		this.numBzAual = numBzAual;
	}
	public Integer getNumBzAtcu() {
		return numBzAtcu;
	}
	public void setNumBzAtcu(Integer numBzAtcu) {
		this.numBzAtcu = numBzAtcu;
	}
	public Integer getNumCd() {
		return numCd;
	}
	public void setNumCd(Integer numCd) {
		this.numCd = numCd;
	}
	public Date getCtlrCommDt() {
		return ctlrCommDt;
	}
	public void setCtlrCommDt(Date ctlrCommDt) {
		this.ctlrCommDt = ctlrCommDt;
	}
	public Date getCtlrDecommDt() {
		return ctlrDecommDt;
	}
	public void setCtlrDecommDt(Date ctlrDecommDt) {
		this.ctlrDecommDt = ctlrDecommDt;
	}
	public String getCtlrTyp() {
		return ctlrTyp;
	}
	public void setCtlrTyp(String ctlrTyp) {
		this.ctlrTyp = ctlrTyp;
	}
	public Integer getNumCtlr() {
		return numCtlr;
	}
	public void setNumCtlr(Integer numCtlr) {
		this.numCtlr = numCtlr;
	}
	public Integer getNumMeterBox() {
		return numMeterBox;
	}
	public void setNumMeterBox(Integer numMeterBox) {
		this.numMeterBox = numMeterBox;
	}
	public Integer getNumDistbnBox() {
		return numDistbnBox;
	}
	public void setNumDistbnBox(Integer numDistbnBox) {
		this.numDistbnBox = numDistbnBox;
	}
	public String getCtlrParts() {
		return ctlrParts;
	}
	public void setCtlrParts(String ctlrParts) {
		this.ctlrParts = ctlrParts;
	}
	public String getCtlrRmk() {
		return ctlrRmk;
	}
	public void setCtlrRmk(String ctlrRmk) {
		this.ctlrRmk = ctlrRmk;
	}
	public String getParent() {
		return parent;
	}
	public void setParent(String parent) {
		this.parent = parent;
	}
	public String getLocTyp() {
		return locTyp;
	}
	public void setLocTyp(String locTyp) {
		this.locTyp = locTyp;
	}
	public Integer getPolePaintFreq() {
		return polePaintFreq;
	}
	public void setPolePaintFreq(Integer polePaintFreq) {
		this.polePaintFreq = polePaintFreq;
	}
	public Date getLastPolePaintDt() {
		return lastPolePaintDt;
	}
	public void setLastPolePaintDt(Date lastPolePaintDt) {
		this.lastPolePaintDt = lastPolePaintDt;
	}
	public String getPaveTyp() {
		return paveTyp;
	}
	public void setPaveTyp(String paveTyp) {
		this.paveTyp = paveTyp;
	}
	public Double getPctRPave() {
		return pctRPave;
	}
	public void setPctRPave(Double pctRPave) {
		this.pctRPave = pctRPave;
	}
	public String getHasDl() {
		return hasDl;
	}
	public void setHasDl(String hasDl) {
		this.hasDl = hasDl;
	}
	public String getJuncTyp() {
		return juncTyp;
	}
	public void setJuncTyp(String juncTyp) {
		this.juncTyp = juncTyp;
	}
	public String getJuncMonLvl() {
		return juncMonLvl;
	}
	public void setJuncMonLvl(String juncMonLvl) {
		this.juncMonLvl = juncMonLvl;
	}
	public Integer getNumJalAsp() {
		return numJalAsp;
	}
	public void setNumJalAsp(Integer numJalAsp) {
		this.numJalAsp = numJalAsp;
	}
	public String getCdTyp() {
		return cdTyp;
	}
	public void setCdTyp(String cdTyp) {
		this.cdTyp = cdTyp;
	}
	public Integer getPriority() {
		return priority;
	}
	public void setPriority(Integer priority) {
		this.priority = priority;
	}
	public String getPoleMaintCtrt() {
		return poleMaintCtrt;
	}
	public void setPoleMaintCtrt(String poleMaintCtrt) {
		this.poleMaintCtrt = poleMaintCtrt;
	}
	public String getLedMaintCtrt() {
		return ledMaintCtrt;
	}
	public void setLedMaintCtrt(String ledMaintCtrt) {
		this.ledMaintCtrt = ledMaintCtrt;
	}
	public String getExpresswaycode() {
		return expresswaycode;
	}
	public void setExpresswaycode(String expresswaycode) {
		this.expresswaycode = expresswaycode;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public Date getLedCommDt() {
		return ledCommDt;
	}
	public void setLedCommDt(Date ledCommDt) {
		this.ledCommDt = ledCommDt;
	}
	public Date getRecablingCommDt() {
		return recablingCommDt;
	}
	public void setRecablingCommDt(Date recablingCommDt) {
		this.recablingCommDt = recablingCommDt;
	}
	public Date getLedRetroDt() {
		return ledRetroDt;
	}
	public void setLedRetroDt(Date ledRetroDt) {
		this.ledRetroDt = ledRetroDt;
	}
	public String getPaveRmk() {
		return paveRmk;
	}
	public void setPaveRmk(String paveRmk) {
		this.paveRmk = paveRmk;
	}
	public String getCtlrMaintCtrt() {
		return ctlrMaintCtrt;
	}
	public void setCtlrMaintCtrt(String ctlrMaintCtrt) {
		this.ctlrMaintCtrt = ctlrMaintCtrt;
	}
	public Date getPoleCommDt() {
		return poleCommDt;
	}
	public void setPoleCommDt(Date poleCommDt) {
		this.poleCommDt = poleCommDt;
	}
	public String getFeederCableRmk() {
		return feederCableRmk;
	}
	public void setFeederCableRmk(String feederCableRmk) {
		this.feederCableRmk = feederCableRmk;
	}
	public String getLedMaintCtrtr() {
		return ledMaintCtrtr;
	}
	public void setLedMaintCtrtr(String ledMaintCtrtr) {
		this.ledMaintCtrtr = ledMaintCtrtr;
	}
	public String getInstlCtrtr() {
		return instlCtrtr;
	}
	public void setInstlCtrtr(String instlCtrtr) {
		this.instlCtrtr = instlCtrtr;
	}
	public Date getLedLastReplDt() {
		return ledLastReplDt;
	}
	public void setLedLastReplDt(Date ledLastReplDt) {
		this.ledLastReplDt = ledLastReplDt;
	}
	public String getPoleRmk() {
		return poleRmk;
	}
	public void setPoleRmk(String poleRmk) {
		this.poleRmk = poleRmk;
	}
	public String getCdRmk() {
		return cdRmk;
	}
	public void setCdRmk(String cdRmk) {
		this.cdRmk = cdRmk;
	}
	public String getPbRmk() {
		return pbRmk;
	}
	public void setPbRmk(String pbRmk) {
		this.pbRmk = pbRmk;
	}
	public String getBzRmk() {
		return bzRmk;
	}
	public void setBzRmk(String bzRmk) {
		this.bzRmk = bzRmk;
	}
	public Date getDlpEndDt() {
		return dlpEndDt;
	}
	public void setDlpEndDt(Date dlpEndDt) {
		this.dlpEndDt = dlpEndDt;
	}
	public String getPbTyp() {
		return pbTyp;
	}
	public void setPbTyp(String pbTyp) {
		this.pbTyp = pbTyp;
	}
	public String getBzTyp() {
		return bzTyp;
	}
	public void setBzTyp(String bzTyp) {
		this.bzTyp = bzTyp;
	}
	public String getIsCErp() {
		return isCErp;
	}
	public void setIsCErp(String isCErp) {
		this.isCErp = isCErp;
	}
	public String getIsCMrt() {
		return isCMrt;
	}
	public void setIsCMrt(String isCMrt) {
		this.isCMrt = isCMrt;
	}
	public String getIsCRed() {
		return isCRed;
	}
	public void setIsCRed(String isCRed) {
		this.isCRed = isCRed;
	}
	public String getIsCVip() {
		return isCVip;
	}
	public void setIsCVip(String isCVip) {
		this.isCVip = isCVip;
	}
	public String getIsCOthers() {
		return isCOthers;
	}
	public void setIsCOthers(String isCOthers) {
		this.isCOthers = isCOthers;
	}
	public String getIsLHdb() {
		return isLHdb;
	}
	public void setIsLHdb(String isLHdb) {
		this.isLHdb = isLHdb;
	}
	public String getIsLPrivate() {
		return isLPrivate;
	}
	public void setIsLPrivate(String isLPrivate) {
		this.isLPrivate = isLPrivate;
	}
	public String getIsLInd() {
		return isLInd;
	}
	public void setIsLInd(String isLInd) {
		this.isLInd = isLInd;
	}
	public String getIsLBusint() {
		return isLBusint;
	}
	public void setIsLBusint(String isLBusint) {
		this.isLBusint = isLBusint;
	}
	public String getIsLVip() {
		return isLVip;
	}
	public void setIsLVip(String isLVip) {
		this.isLVip = isLVip;
	}
	public String getIsLOthers() {
		return isLOthers;
	}
	public void setIsLOthers(String isLOthers) {
		this.isLOthers = isLOthers;
	}
	public String getCRmk() {
		return CRmk;
	}
	public void setCRmk(String cRmk) {
		CRmk = cRmk;
	}
	public String getLRmk() {
		return LRmk;
	}
	public void setLRmk(String lRmk) {
		LRmk = lRmk;
	}
	public String getLsSchdRmk() {
		return lsSchdRmk;
	}
	public void setLsSchdRmk(String lsSchdRmk) {
		this.lsSchdRmk = lsSchdRmk;
	}
	public String getLsSchdCmt() {
		return lsSchdCmt;
	}
	public void setLsSchdCmt(String lsSchdCmt) {
		this.lsSchdCmt = lsSchdCmt;
	}
	public String getLoopInstlCtrtr() {
		return loopInstlCtrtr;
	}
	public void setLoopInstlCtrtr(String loopInstlCtrtr) {
		this.loopInstlCtrtr = loopInstlCtrtr;
	}
	public String getLoopMaintCtrt() {
		return loopMaintCtrt;
	}
	public void setLoopMaintCtrt(String loopMaintCtrt) {
		this.loopMaintCtrt = loopMaintCtrt;
	}
	public Date getVrfyDt() {
		return vrfyDt;
	}
	public void setVrfyDt(Date vrfyDt) {
		this.vrfyDt = vrfyDt;
	}
	public String getIsCtlr() {
		return isCtlr;
	}
	public void setIsCtlr(String isCtlr) {
		this.isCtlr = isCtlr;
	}
	public String getIsFeature() {
		return isFeature;
	}
	public void setIsFeature(String isFeature) {
		this.isFeature = isFeature;
	}
	public String getIsCFlyovr() {
		return isCFlyovr;
	}
	public void setIsCFlyovr(String isCFlyovr) {
		this.isCFlyovr = isCFlyovr;
	}
	public String getIsCBridge() {
		return isCBridge;
	}
	public void setIsCBridge(String isCBridge) {
		this.isCBridge = isCBridge;
	}
	public String getIsLFlyovr() {
		return isLFlyovr;
	}
	public void setIsLFlyovr(String isLFlyovr) {
		this.isLFlyovr = isLFlyovr;
	}
	public String getIsLBridge() {
		return isLBridge;
	}
	public void setIsLBridge(String isLBridge) {
		this.isLBridge = isLBridge;
	}
	public Date getLastCtlrSvcDt() {
		return lastCtlrSvcDt;
	}
	public void setLastCtlrSvcDt(Date lastCtlrSvcDt) {
		this.lastCtlrSvcDt = lastCtlrSvcDt;
	}
	public Date getLastPestSvcDt() {
		return lastPestSvcDt;
	}
	public void setLastPestSvcDt(Date lastPestSvcDt) {
		this.lastPestSvcDt = lastPestSvcDt;
	}
	public String getUsrDisabled() {
		return usrDisabled;
	}
	public void setUsrDisabled(String usrDisabled) {
		this.usrDisabled = usrDisabled;
	}
	public String getSysDisabled() {
		return sysDisabled;
	}
	public void setSysDisabled(String sysDisabled) {
		this.sysDisabled = sysDisabled;
	}
	public String getMtCode() {
		return mtCode;
	}
	public void setMtCode(String mtCode) {
		this.mtCode = mtCode;
	}
	public String getTelcoNo() {
		return telcoNo;
	}
	public void setTelcoNo(String telcoNo) {
		this.telcoNo = telcoNo;
	}
	public String getPhaseNo() {
		return phaseNo;
	}
	public void setPhaseNo(String phaseNo) {
		this.phaseNo = phaseNo;
	}
	public String getImpRstc() {
		return impRstc;
	}
	public void setImpRstc(String impRstc) {
		this.impRstc = impRstc;
	}
	public String getImpRmk() {
		return impRmk;
	}
	public void setImpRmk(String impRmk) {
		this.impRmk = impRmk;
	}
	public Date getYStart() {
		return YStart;
	}
	public void setYStart(Date yStart) {
		YStart = yStart;
	}
	public Date getYEnd() {
		return YEnd;
	}
	public void setYEnd(Date yEnd) {
		YEnd = yEnd;
	}
	public Date getYStartLast() {
		return YStartLast;
	}
	public void setYStartLast(Date yStartLast) {
		YStartLast = yStartLast;
	}
	public Date getYEndLast() {
		return YEndLast;
	}
	public void setYEndLast(Date yEndLast) {
		YEndLast = yEndLast;
	}
	public Date getNDate() {
		return NDate;
	}
	public void setNDate(Date nDate) {
		NDate = nDate;
	}
	public Date getNDateLast() {
		return NDateLast;
	}
	public void setNDateLast(Date nDateLast) {
		NDateLast = nDateLast;
	}
	public Date getLstReinstDt() {
		return lstReinstDt;
	}
	public void setLstReinstDt(Date lstReinstDt) {
		this.lstReinstDt = lstReinstDt;
	}
	public Date getLtstReinstDt() {
		return ltstReinstDt;
	}
	public void setLtstReinstDt(Date ltstReinstDt) {
		this.ltstReinstDt = ltstReinstDt;
	}
	public String getImpRmkY() {
		return impRmkY;
	}
	public void setImpRmkY(String impRmkY) {
		this.impRmkY = impRmkY;
	}
	public String getOrrirr() {
		return orrirr;
	}
	public void setOrrirr(String orrirr) {
		this.orrirr = orrirr;
	}
	public String getGrc() {
		return grc;
	}
	public void setGrc(String grc) {
		this.grc = grc;
	}
	public String getCdc() {
		return cdc;
	}
	public void setCdc(String cdc) {
		this.cdc = cdc;
	}
	public String getConstituency() {
		return constituency;
	}
	public void setConstituency(String constituency) {
		this.constituency = constituency;
	}
	public String getLocEq() {
		return locEq;
	}
	public void setLocEq(String locEq) {
		this.locEq = locEq;
	}
	public String getLocrfid() {
		return locrfid;
	}
	public void setLocrfid(String locrfid) {
		this.locrfid = locrfid;
	}
    
	public boolean equals(Object other) 
	{
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof Site) ) return false;
		 Locations castOther = ( Locations ) other; 

		 return new EqualsBuilder()
         .append(getDescription(), castOther.getDescription())
         .append(getDisabled(), castOther.getDisabled())
         .append(getLdkey(), castOther.getLdkey())
         .append(getType(), castOther.getType())
         .append(getControlacc(), castOther.getControlacc())
         .append(getGlaccount(), castOther.getGlaccount())
         .append(getPurchvaracc(), castOther.getPurchvaracc())
         .append(getInvoicevaracc(), castOther.getInvoicevaracc())
         .append(getCurvaracc(), castOther.getCurvaracc())
         .append(getShrinkageacc(), castOther.getShrinkageacc())
         .append(getInvcostadjacc(), castOther.getInvcostadjacc())
         .append(getChangeby(), castOther.getChangeby())
         .append(getChangedate(), castOther.getChangedate())
         .append(getReceiptvaracc(), castOther.getReceiptvaracc())
         .append(getLo1(), castOther.getLo1())
         .append(getLo2(), castOther.getLo2())
         .append(getLo3(), castOther.getLo3())
         .append(getLo4(), castOther.getLo4())
         .append(getLo5(), castOther.getLo5())
         .append(getOldcontrolacc(), castOther.getOldcontrolacc())
         .append(getOldshrinkageacc(), castOther.getOldshrinkageacc())
         .append(getOldinvcostadjacc(), castOther.getOldinvcostadjacc())
         .append(getClassstructureid(), castOther.getClassstructureid())
         .append(getGisparam1(), castOther.getGisparam1())
         .append(getGisparam2(), castOther.getGisparam2())
         .append(getGisparam3(), castOther.getGisparam3())
         .append(getLo6(), castOther.getLo6())
         .append(getLo7(), castOther.getLo7())
         .append(getLo8(), castOther.getLo8())
         .append(getLo9(), castOther.getLo9())
         .append(getLo10(), castOther.getLo10())
         .append(getLo11(), castOther.getLo11())
         .append(getLo12(), castOther.getLo12())
         .append(getLo13(), castOther.getLo13())
         .append(getLo14(), castOther.getLo14())
         .append(getLo15(), castOther.getLo15())
         .append(getSourcesysid(), castOther.getSourcesysid())
         .append(getOwnersysid(), castOther.getOwnersysid())
         .append(getExternalrefid(), castOther.getExternalrefid())
         .append(getApiseq(), castOther.getApiseq())
         .append(getInterid(), castOther.getInterid())
         .append(getMigchangeid(), castOther.getMigchangeid())
         .append(getSendersysid(), castOther.getSendersysid())
         .append(getIntlabrec(), castOther.getIntlabrec())
         .append(getIsdefault(), castOther.getIsdefault())
         .append(getShiptoaddresscode(), castOther.getShiptoaddresscode())       
         .append(getShiptolaborcode(), castOther.getShiptolaborcode())
         .append(getBilltolaborcode(), castOther.getBilltolaborcode())
         .append(getIntersecNum(), castOther.getIntersecNum())
         .append(getLeaseLineNum(), castOther.getLeaseLineNum())
         .append(getPubAccNum(), castOther.getPubAccNum())
         .append(getAssetNum(), castOther.getAssetNum())
         .append(getInstlCtrt(), castOther.getInstlCtrt())
         .append(getInstlDt(), castOther.getInstlDt())
         .append(getCommDt(), castOther.getCommDt())
         .append(getMaintCtrt(), castOther.getMaintCtrt())
         .append(getPaintCtrtAft(), castOther.getPaintCtrtAft())
         .append(getCtlrInstlCtrtr(), castOther.getCtlrInstlCtrtr())
         .append(getCtlrInstlDt(), castOther.getCtlrInstlDt())
         .append(getCtlrDlpEndDt(), castOther.getCtlrDlpEndDt())
         .append(getPoleInstlCtrtr(), castOther.getPoleInstlCtrtr())
         .append(getPoleInstlDt(), castOther.getPoleInstlDt())
         .append(getPoleDlpEndDt(), castOther.getPoleDlpEndDt())
         .append(getPbInstlCtrtr(), castOther.getPbInstlCtrtr())
         .append(getPbInstlDt(), castOther.getPbInstlDt())
         .append(getPbDlpEndDt(), castOther.getPbDlpEndDt())
         .isEquals();
	}
	
	public int hashCode() 
	{
		return new HashCodeBuilder()
		       .append(getDescription())
		       .toHashCode();
	}
}
