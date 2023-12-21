package itransport.tem.ruleengine.emas;

import java.util.StringTokenizer;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TIDSign;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emas.intf.ITIPSignInfo;

public class TIDSignDetail extends TIDSign implements ITIPSignInfo {
	private static final Log LOG = LogFactory.getLog(TIDSignDetail.class);

	private String zoneType;
	private int zoneTypeCode;
	private int isAdjTIDDisplayAftExitD;
	private int isWithinQ;
	private int index;
	private float kmMark;
	private float eacRefKmMark;
	private float ewayCnExitKmMark;
	private int eventNo;
	private int evtCloseToJointPoint;
	private String line1;
	private String line2;
	private String line1Tog;
	private String line2Tog;
	private boolean hasProposed = false;

	// ST 26/04/2010: added for EA, for multiple ea IR handling
	private boolean shared = false;

	public TIDSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
		this.eqtCtrlType = "TID";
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

	public int isWithinQ() {
		return this.isWithinQ;
	}

	public void setWithinQ(final int isWithinQ) {
		this.isWithinQ = isWithinQ;
	}

	public int isEvtCloseToJointPoint() {
		return this.evtCloseToJointPoint;
	}

	public void setEvtCloseToJointPointFlag(final int evtCloseToJointPoint) {
		this.evtCloseToJointPoint = evtCloseToJointPoint;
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

	public float getEACRefKmMark() {
		return this.eacRefKmMark;
	}

	public void setEACRefKmMark(final float kmEACRefMark) {
		this.eacRefKmMark = kmEACRefMark;
	}

	public void setEwayCnRoadKmMark(final float kmMark) {
		this.ewayCnExitKmMark = kmMark;
	}

	public float getDistFromCnRoad() {
		return Math.abs(this.kmMark - this.ewayCnExitKmMark);
	}

	public int getEventNo() {
		return this.eventNo;
	}

	public void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}

	public int isSameID(final String ID) {
		int output = 0;
		if (this.eqtSiteID.equals(ID)) {
			output = 1;
		}
		return output;
	}

	public void setLineMsg() {
		final StringTokenizer s = new StringTokenizer(getMsg(), ",");
		for (int count = 1; s.hasMoreTokens(); count++) {
			final String msg = s.nextToken();
			final StringTokenizer s2 = new StringTokenizer(msg, "/");
			if (count == 1) {
				this.line1 = s2.nextToken();
				while (s2.hasMoreTokens()) {
					this.line1Tog = s2.nextToken();
				}
				continue;
			}
			this.line2 = s2.nextToken();
			while (s2.hasMoreTokens()) {
				this.line2Tog = s2.nextToken();
			}
		}
	}

	public String getLine1Msg() {
		return this.line1;
	}

	public String getLine2Msg() {
		return this.line2;
	}

	public String getLine1ToggMsg() {
		return this.line1Tog;
	}

	public String getLine2ToggMsg() {
		return this.line2Tog;
	}

	public boolean hasProposed() {
		return this.hasProposed;
	}

	public void setHasProposed(final boolean hasProposed) {
		this.hasProposed = hasProposed;
	}

	public boolean contain(final String segment) {
		return (getCommandList().indexOf(segment) > -1);
	}

	public void replace(final String oldSegment, final String newSegment) {
		String cmd = getCommandList();
		final int lenthOldSegment = oldSegment.length();
		for (int i = 0; i < cmd.length(); ++i) {
			if ((i + lenthOldSegment > cmd.length()) || (!(cmd.substring(i, i + lenthOldSegment).equals(oldSegment)))) {
				continue;
			}
			cmd = String.valueOf(new StringBuffer(cmd.substring(0, i)).append(newSegment).append(
					cmd.substring(i + lenthOldSegment)));

			break;
		}

		try {
			setCommandList(cmd);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void setAdjTIDType(final int isAdjTIDDisplayAftExitD) {
		this.isAdjTIDDisplayAftExitD = isAdjTIDDisplayAftExitD;
	}

	public int isAdjTIDDisplayAftExitD() {
		return this.isAdjTIDDisplayAftExitD;
	}

	public void setShared(final boolean newShared) {
		this.shared = newShared;
	}

	public boolean isShared() {
		return shared;
	}

	public String toString() {
		String str = this.getEqtCtrlType() + " - " + this.getEqtSiteID() + " - " + this.getZoneTypeCode() + "("
				+ this.getZoneType() + ")" + " - " + this.getCommandListNoDelay();
		return str;
	}

	/**
	 * @deprecated
	 */
	public String getEntranceObjId() {
		return null;
	}

	/**
	 * @deprecated
	 */
	public void setEntranceObjId(final String entranceObjId) {
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TIDSignDetail) {
			if (this.getEqtSiteID().equals(((TIDSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}

}