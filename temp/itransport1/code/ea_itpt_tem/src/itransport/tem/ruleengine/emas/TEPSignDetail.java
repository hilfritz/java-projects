package itransport.tem.ruleengine.emas;

import java.util.StringTokenizer;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.emas.TEPSign;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emas.intf.ITEPSignInfo;

public class TEPSignDetail extends TEPSign implements ITEPSignInfo {
	private static final Log LOG = LogFactory.getLog(TEPSignDetail.class);

	private String zoneType;
	private int zoneTypeCode = -1;
	public String dnstreamLUSId;
	private int index;
	private int eventNo;
	private float kmMark;
	private String entranceObjId;

	private String line1;
	private String line2;
	private String line3;
	private String line4;
	private String line1Tog;
	private String line2Tog;
	private String line3Tog;
	private String line4Tog;

	public TEPSignDetail(final String newEqtSiteID) {
		super(newEqtSiteID);
	}

	public TEPSignDetail(final TEDSign ted) {
		super(ted.getEqtSiteID());

		try {
			setMsg(ted.getMsg());
			setDelay(ted.getDelay());
			setDnstreamLUSId("");
		} catch (final TEMException tme) {
			LOG.error("Exception on " + ted.getEqtSiteID() + " upon instantiate new object", tme);
		}
	}

	public int isSameID(final String ID) {
		int output = 0;
		if (this.eqtSiteID.equals(ID)) {
			output = 1;
		}
		return output;
	}

	/**
	 * Modified to cater full graphic TED message which is 4 lines
	 * 
	 */
	public final void setLineMsg() {
		final StringTokenizer s = new StringTokenizer(getMsg(), getDefaultLineDelimiter());
		for (int count = 1; s.hasMoreTokens(); count++) {
			final String msg = s.nextToken();
			final StringTokenizer s2 = new StringTokenizer(msg, getDefaultPageDelimiter());

			switch (count) {
				case 1: {
					setLine1(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLine1Tog(s2.nextToken());
					}
				}
				break;
				case 2: {
					setLine2(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLine2Tog(s2.nextToken());
					}
				}
				break;
				case 3: {
					setLine3(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLine3Tog(s2.nextToken());
					}
				}
				break;
				case 4: {
					setLine4(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLine4Tog(s2.nextToken());
					}
				}
				break;
			}
		}
	}

	public String getZoneType() {
		return this.zoneType;
	}

	public int getZoneTypeCode() {
		return this.zoneTypeCode;
	}

	public String getDnstreamLUSId() {
		return this.dnstreamLUSId;
	}

	public void setZoneType(final String ZoneType) {
		this.zoneType = ZoneType;
	}

	public void setZoneTypeCode(final int ZoneTypeCode) {
		this.zoneTypeCode = ZoneTypeCode;
	}

	public final void setDnstreamLUSId(final String dnstreamLUSId) {
		if (dnstreamLUSId == null) {
			this.dnstreamLUSId = "null";
		}
		this.dnstreamLUSId = dnstreamLUSId;
	}

	public int getEventNo() {
		return this.eventNo;
	}

	public void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}

	public final void setLine1(final String line1) {
		this.line1 = line1;
	}

	public final void setLine2(final String line2) {
		this.line2 = line2;
	}

	public final void setLine3(final String line3) {
		this.line3 = line3;
	}

	public final void setLine4(final String line4) {
		this.line4 = line4;
	}

	public final void setLine1Tog(final String line1Tog) {
		this.line1Tog = line1Tog;
	}

	public final String getLine1Tog() {
		return this.line1Tog;
	}

	public final void setLine2Tog(final String line2Tog) {
		this.line2Tog = line2Tog;
	}

	public final String getLine2Tog() {
		return this.line2Tog;
	}

	public final void setLine3Tog(final String line3Tog) {
		this.line3Tog = line3Tog;
	}

	public final String getLine3Tog() {
		return this.line3Tog;
	}

	public final void setLine4Tog(final String line4Tog) {
		this.line4Tog = line4Tog;
	}

	public final String getLine4Tog() {
		return this.line4Tog;
	}

	public String getLine1Msg() {
		return this.line1;
	}

	public String getLine2Msg() {
		return this.line2;
	}

	public String getLine3Msg() {
		return this.line3;
	}

	public String getLine4Msg() {
		return this.line4;
	}

	public String getEntranceObjId() {
		return entranceObjId;
	}

	public void setEntranceObjId(final String entranceObjId) {
		this.entranceObjId = entranceObjId;
	}

	public boolean contain(final String segment) {
		return (getCommandList().indexOf(segment) != -1);
	}

	public final void replace(final String oldStr, final String newStr) {
		// for java 1.3.1
		String cmd = getCommandList();
		int lenthOldSegment = oldStr.length();
		int i = 0;

		do {
			if (i >= cmd.length()) {
				break;
			}

			if (i + lenthOldSegment <= cmd.length() && cmd.substring(i, i + lenthOldSegment).equals(oldStr)) {
				cmd = String.valueOf(new StringBuffer(cmd.substring(0, i)).append(newStr).append(
						cmd.substring(i + lenthOldSegment)));
				break;
			}

			i++;
		} while (true);

		try {
			setCommandList(cmd);
		} catch (TEMException e) {
			LOG.error("Error while replacing the command: " + cmd, e);
		}
	}

	public int getLaneNo() {
		final char[] c = this.eqtSiteID.toCharArray();
		final int laneNo = Integer.parseInt(new Character(c[(c.length - 1)]).toString());
		return laneNo;
	}

	/**
	 * @deprecated
	 */
	public void setWithinQ(int isWithinQ) {
	}

	public void setIndex(int index) {
		this.index = index;
	}

	public void setKmMark(float kmMark) {
		this.kmMark = kmMark;
	}

	/**
	 * @deprecated
	 */
	public int isWithinQ() {
		return 0;
	}

	public int getIndex() {
		return this.index;
	}

	public float getKmMark() {
		return this.kmMark;
	}

	/**
	 * @deprecated
	 */
	public void setShared(boolean newShared) {
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TEPSignDetail) {
			if (this.getEqtSiteID().equals(((TEPSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public String toString() {
		String str = this.getEqtCtrlType() + " - " + this.getEqtSiteID() + " - " + this.getZoneTypeCode() + "("
				+ this.getZoneType() + ")" + " - " + this.getCommandListNoDelay();
		return str;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}
}
