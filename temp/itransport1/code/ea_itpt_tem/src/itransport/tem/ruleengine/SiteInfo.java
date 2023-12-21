package itransport.tem.ruleengine;

import java.util.Vector;

public class SiteInfo extends Site {
	private int dsSiteInfo;
	private int curSplitPlanNo;
	private int curSplitPlanValue;
	private int nextSplitPlanNo;
	private int maxSplitPlanNo;
	private int maxSplitPlanValue;
	private int minSplitPlanNo;
	private int minSplitPlanValue;
	private char stretchPhase;
	private char[] phaseArray;
	private int routeIdOnAR;
	private int curCycleValue;
	private int hcl;
	private int curLinkPlan;
	private int newLinkPlan;
	private int proposeOffset;
	private int linkedGroupNo;
	private int isRepeated;
	private int isOrigLocked;
	private int examined = 0;
	private Vector activeSPLockVec = new Vector();
	private int curSP0ValueOfCtrlPhased;

	public SiteInfo() {
	}

	public SiteInfo(final Site site) {
		this.seqID = site.getSeqID();
		this.regionName = site.getRegionName();
		this.ssID = site.getSSID();
		this.siteID = site.getSiteID();
		this.ciFlag = site.getCIflag();
		this.saID = site.getSAID();
		this.phaseID = site.getPhaseID();
	}

	public SiteInfo(final Site site, final int routeIdOnAR) {
		this.seqID = site.getSeqID();
		this.regionName = site.getRegionName();
		this.ssID = site.getSSID();
		this.siteID = site.getSiteID();
		this.ciFlag = site.getCIflag();
		this.saID = site.getSAID();
		this.phaseID = site.getPhaseID();
		this.routeIdOnAR = routeIdOnAR;
	}

	public int getDS() {
		return this.dsSiteInfo;
	}

	public void setDS(final int degSat) {
		this.dsSiteInfo = degSat;
	}

	public int getCurSplitPlanNo() {
		return this.curSplitPlanNo;
	}

	public void setCurSplitPlanNo(final int curSplitPlanNo) {
		this.curSplitPlanNo = curSplitPlanNo;
	}

	public int getCurSplitPlanValue() {
		return this.curSplitPlanValue;
	}

	public void setCurSplitPlanValue(final int curSplitPlanValue) {
		this.curSplitPlanValue = curSplitPlanValue;
	}

	public int getNextSplitPlanNo() {
		return this.nextSplitPlanNo;
	}

	public void setNextSplitPlanNo(final int nextSplitPlanNo) {
		this.nextSplitPlanNo = nextSplitPlanNo;
	}

	public int getMaxSplitPlanNo() {
		return this.maxSplitPlanNo;
	}

	public void setMaxSplitPlanNo(final int maxSplitPlanNo) {
		this.maxSplitPlanNo = maxSplitPlanNo;
	}

	public int getMaxSplitPlanValue() {
		return this.maxSplitPlanValue;
	}

	public void setMaxSplitPlanValue(final int maxSplitPlanValue) {
		this.maxSplitPlanValue = maxSplitPlanValue;
	}

	public int getMinSplitPlanNo() {
		return this.minSplitPlanNo;
	}

	public void setMinSplitPlanNo(final int minSplitPlanNo) {
		this.minSplitPlanNo = minSplitPlanNo;
	}

	public int getMinSplitPlanValue() {
		return this.minSplitPlanValue;
	}

	public void setMinSplitPlanValue(final int minSplitPlanValue) {
		this.minSplitPlanValue = minSplitPlanValue;
	}

	public char getStretchPhase() {
		return this.stretchPhase;
	}

	public void setStretchPhase(final char stretchPhase) {
		this.stretchPhase = stretchPhase;
	}

	public char[] getPhaseArray() {
		return this.phaseArray;
	}

	public void setPhaseArray(final char[] phaseArray) {
		this.phaseArray = phaseArray;
	}

	public int getRouteIdOnAR() {
		return this.routeIdOnAR;
	}

	public void setRouteIdOnAR(final int routeIdOnAR) {
		this.routeIdOnAR = routeIdOnAR;
	}

	public int getCurCycleValue() {
		return this.curCycleValue;
	}

	public void setCurCycleValue(final int curCycleValue) {
		this.curCycleValue = curCycleValue;
	}

	public int getHCL() {
		return this.hcl;
	}

	public void setHCL(final int HCL) {
		this.hcl = HCL;
	}

	public int getCurLinkPlan() {
		return this.curLinkPlan;
	}

	public void setCurLinkPlan(final int curLinkPlan) {
		this.curLinkPlan = curLinkPlan;
	}

	public int getNewLinkPlan() {
		return this.newLinkPlan;
	}

	public void setNewLinkPlan(final int newLinkPlan) {
		this.newLinkPlan = newLinkPlan;
	}

	public int getProposeOffset() {
		return this.proposeOffset;
	}

	public void setProposeOffset(final int proposeOffset) {
		this.proposeOffset = proposeOffset;
	}

	public int isExamined() {
		return this.examined;
	}

	public void setExaminedSatus(final int examined) {
		this.examined = examined;
	}

	public Vector getActiveSPLockVec() {
		return this.activeSPLockVec;
	}

	public void setActiveSPLockVec(final Vector activeSPLockVec) {
		this.activeSPLockVec = activeSPLockVec;
	}

	public int isStretchPhase(final String anyPhase) {
		int out = -1;
		if (String.valueOf(this.stretchPhase).equals(anyPhase)) {
			out = 1;
		} else {
			out = 0;
		}
		return out;
	}

	public int getCurSP0Value() {
		return this.curSP0ValueOfCtrlPhased;
	}

	public void setCurSP0Value(final int newValue) {
		this.curSP0ValueOfCtrlPhased = newValue;
	}

	public int getLinkedGroupNo() {
		return this.linkedGroupNo;
	}

	public void setLinkedGroupNo(final int linkedGroupNo) {
		this.linkedGroupNo = linkedGroupNo;
	}

	public int getIsRepeated() {
		return this.isRepeated;
	}

	public void setIsRepeated(final int isRepeated) {
		this.isRepeated = isRepeated;
	}

	public int isOriginalLocked() {
		return this.isOrigLocked;
	}

	public void setStatusOriginalLocked(final int isOriginalLocked) {
		this.isOrigLocked = isOriginalLocked;
	}
}