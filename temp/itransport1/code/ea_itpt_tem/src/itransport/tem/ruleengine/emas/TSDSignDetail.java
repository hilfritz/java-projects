package itransport.tem.ruleengine.emas;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TSDSign;
import itransport.tem.ruleengine.emas.intf.ITSPSignInfo;

public class TSDSignDetail extends TSDSign implements ITSPSignInfo {
	private static final Log LOG = LogFactory.getLog(TSDSignDetail.class);

	private int index;
	private float kmMark;
	private int eventNo;
	private int zoneTypeCode;

	public TSDSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
		this.eqtCtrlType = "TSD";
		this.eqtSiteID = neweqtSiteID;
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
		int output = 0;
		if (this.eqtSiteID.equals(id)) {
			output = 1;
		}
		return output;
	}

	public int getZoneTypeCode() {
		return this.zoneTypeCode;
	}

	public void setZoneTypeCode(int newZoneTypeCode) {
		this.zoneTypeCode = newZoneTypeCode;
	}

	/**
	 * @deprecated
	 */
	public void setZoneType(String ZoneType) {
	}

	/**
	 * @deprecated
	 */
	public String getZoneType() {
		return null;
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TSDSignDetail) {
			if (this.getEqtSiteID().equals(((TSDSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}
}