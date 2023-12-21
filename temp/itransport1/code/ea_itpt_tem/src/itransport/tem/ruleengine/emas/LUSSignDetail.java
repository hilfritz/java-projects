package itransport.tem.ruleengine.emas;

import itransport.tem.common.emas.LUSSign;
import itransport.tem.ime.TEMException;

public class LUSSignDetail extends LUSSign {
	private String s1ZoneType;
	private String s2ZoneType;
	private int s1ZoneTypeCode;
	private int s2ZoneTypeCode;
	private int index;
	private float kmMark;
	String nextTEDId;
	private int eventNo;

	public LUSSignDetail(final LUSSign lus) {
		super(lus.getEqtSiteID());
		this.eqtCtrlType = "LUS";
		this.eqtSiteID = lus.getEqtSiteID();
		try {
			setPicCode(lus.getPicCode());
			setDelay(lus.getDelay());
		} catch (final TEMException localTEMException) {
		}
	}

	public LUSSignDetail(String newEqtSiteID, String newSysId) {
		super(newEqtSiteID, newSysId);
	}

	public LUSSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
		this.eqtCtrlType = "LUS";
		this.eqtSiteID = neweqtSiteID;
	}

	public String getS1ZoneType() {
		return this.s1ZoneType;
	}

	public String getS2ZoneType() {
		return this.s2ZoneType;
	}

	public int getS1ZoneTypeCode() {
		return this.s1ZoneTypeCode;
	}

	public int getS2ZoneTypeCode() {
		return this.s2ZoneTypeCode;
	}

	public int getIndex() {
		return this.index;
	}

	public float getKmMark() {
		return this.kmMark;
	}

	public int getLaneNo() {
		final char[] c = this.eqtSiteID.toCharArray();
		final int laneNo = Integer.parseInt(new Character(c[(c.length - 1)]).toString());
		return laneNo;
	}

	public String getNextTEDId() {
		return this.nextTEDId;
	}

	public static int getLaneNo(final String lusId) {
		final char[] c = lusId.toCharArray();
		final int laneNo = Integer.parseInt(new Character(c[(c.length - 1)]).toString());
		return laneNo;
	}

	public void setS1ZoneType(final String S1ZoneType) {
		this.s1ZoneType = S1ZoneType;
	}

	public void setS2ZoneType(final String S2ZoneType) {
		this.s2ZoneType = S2ZoneType;
	}

	public void setS1ZoneTypeCode(final int S1ZoneTypeCode) {
		this.s1ZoneTypeCode = S1ZoneTypeCode;
	}

	public void setS2ZoneTypeCode(final int S2ZoneTypeCode) {
		this.s2ZoneTypeCode = S2ZoneTypeCode;
	}

	public void setIndx(final int index) {
		this.index = index;
	}

	public void setKmMark(final float KmMark) {
		this.kmMark = KmMark;
	}

	public void setNextTEDId(final String nextTEDId) {
		this.nextTEDId = nextTEDId;
	}

	public int isOnProblemLane(final int[] problemLanes) {
		int temp = 0;
		for (int i = 0; i < problemLanes.length; ++i) {
			if (problemLanes[i] == this.getLaneNo()) {
				temp = 1;
			}
		}
		return temp;
	}

	public int getEventNo() {
		return this.eventNo;
	}

	public void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}
}