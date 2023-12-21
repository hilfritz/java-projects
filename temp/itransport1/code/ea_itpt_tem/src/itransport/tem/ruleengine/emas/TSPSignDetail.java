package itransport.tem.ruleengine.emas;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TSPSign;
import itransport.tem.ruleengine.emas.intf.ITSPSignInfo;

public class TSPSignDetail extends TSPSign implements ITSPSignInfo {
	private static final Log LOG = LogFactory.getLog(TSPSignDetail.class);

	private int index;
	private float kmMark;
	private int eventNo;
	private int zoneTypeCode;
	private String zoneType;

	public TSPSignDetail(final String newEqtSiteID) {
		super(newEqtSiteID);
	}

	public final int getIndex() {
		return this.index;
	}

	public final void setIndex(final int index) {
		this.index = index;
	}

	public final float getKmMark() {
		return this.kmMark;
	}

	public final void setKmMark(final float kmMark) {
		this.kmMark = kmMark;
	}

	public final int getEventNo() {
		return this.eventNo;
	}

	public final void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}

	public final int isSameID(final String id) {
		if (this.eqtSiteID.equals(id)) {
			return 1;
		}
		return 0;
	}

	public int getZoneTypeCode() {
		return this.zoneTypeCode;
	}

	public void setZoneTypeCode(int newZoneTypeCode) {
		this.zoneTypeCode = newZoneTypeCode;
	}

	public String getZoneType() {
		return this.zoneType;
	}

	public void setZoneType(final String ZoneType) {
		this.zoneType = ZoneType;
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TSPSignDetail) {
			if (this.getEqtSiteID().equals(((TSPSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}
}
