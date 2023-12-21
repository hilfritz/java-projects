package itransport.tem.ruleengine.emas;

import itransport.tem.common.emas.TMDSign;

public class TMDSignDetail extends TMDSign {
	private String zoneType;
	private int zoneTypeCode;
	private int index;
	private float kmMark;
	private int eventNo;

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TMDSignDetail) {
			if (this.getEqtSiteID().equals(((TMDSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public TMDSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
		this.eqtCtrlType = "TMD";
		this.eqtSiteID = neweqtSiteID;
	}

	public void setZoneType(final String ZoneType) {
		this.zoneType = ZoneType;
	}

	public String getZoneType() {
		return this.zoneType;
	}

	public void setZoneTypeCode(final int ZoneTypeCode) {
		this.zoneTypeCode = ZoneTypeCode;
	}

	public int getZoneTypeCode() {
		return this.zoneTypeCode;
	}

	public int getIndex() {
		return this.index;
	}

	public void setIndex(final int index) {
		this.index = index;
	}

	public float getKmMark() {
		return this.kmMark;
	}

	public void setKmMark(final float kmMark) {
		this.kmMark = kmMark;
	}

	public int getEventNo() {
		return this.eventNo;
	}

	public void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}
}