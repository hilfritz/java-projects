package itransport.tem.ruleengine.emas;

import java.util.StringTokenizer;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TTPSign;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.Config;
import itransport.tem.ruleengine.emas.intf.ITTPSignInfo;

public class TTPSignDetail extends TTPSign implements ITTPSignInfo {
	private static final Log LOG = LogFactory.getLog(TTPSignDetail.class);

	private float kmMark;
	private float kmMarkShared;
	private String zoneType = "";
	private String zoneTypeShared = "";

	private int withinTunnelRange = 0;
	private int zoneTypeCode = 0;
	private int zoneTypeCodeShared = 0;
	private int eventNo = 0;
	private int withinQ = 0;
	private int index = 0;
	private String lineMsg = "";
	private int withinTunnelGISRange;

	private String line1;
	private String line2;
	private String line3;
	private String line4;
	private String line5;
	private String line6;
	private String line1Tog;
	private String line2Tog;
	private String line3Tog;
	private String line4Tog;
	private String line5Tog;
	private String line6Tog;

	// TODO: what is the purpose?
	private String lineTog1Msg = "";
	private String lineTog2Msg = "";

	private boolean shared = false;
	private int irId;
	private int sharedIrId;

	public TTPSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
	}

	public final void setKmMark(final float kmMark) {
		this.kmMark = kmMark;
	}

	public final float getKmMark() {
		return this.kmMark;
	}

	public float getKmMarkShared() {
		return this.kmMarkShared;
	}

	public void setKmMarkShared(final float kmMarkShared) {
		this.kmMarkShared = kmMarkShared;
	}

	public final void setWithinTunnelRange(final int withinTunnelRange) {
		this.withinTunnelRange = withinTunnelRange;
	}

	public final int getWithinTunnelRange() {
		return this.withinTunnelRange;
	}

	public final void setZoneTypeCode(final int zoneTypeCode) {
		this.zoneTypeCode = zoneTypeCode;
	}

	public final int getZoneTypeCode() {
		return this.zoneTypeCode;
	}

	public final void setZoneTypeCodeShared(final int zoneTypeCodeShared) {
		this.zoneTypeCodeShared = zoneTypeCodeShared;
	}

	public final int getZoneTypeCodeShared() {
		return this.zoneTypeCodeShared;
	}

	public final void setWithinTunnelRange(final float f) {
		setWithinTunnelGISRange(new Config().isTunnelGISRange(f));
	}

	public final void setZoneType(final String zoneType) {
		this.zoneType = zoneType;
	}

	public final String getZoneType() {
		return this.zoneType;
	}

	public final void setZoneTypeShared(final String zoneTypeShared) {
		this.zoneTypeShared = zoneTypeShared;
	}

	public final String getZoneTypeShared() {
		return this.zoneTypeShared;
	}

	public final void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}

	public final int getEventNo() {
		return this.eventNo;
	}

	public final void setWithinQ(final int withinQ) {
		this.withinQ = withinQ;
	}

	public final int isWithinQ() {
		return this.withinQ;
	}

	public final int getWithinQ() {
		return isWithinQ();
	}

	public final boolean contain(final String segment) {
		return (getCommandList().indexOf(segment) != -1);
	}

	public final void replace(final String oldStr, final String newStr) {
		String cmd = getCommandList();
		boolean found = false;
		final int lenthOldSegment = oldStr.length();

		for (int i = 0; i < cmd.length(); ++i) {
			if ((i + lenthOldSegment > cmd.length()) || (!(cmd.substring(i, i + lenthOldSegment).equals(oldStr)))) {
				continue;
			}
			found = true;
			cmd = String.valueOf(new StringBuffer(cmd.substring(0, i)).append(newStr).append(
					cmd.substring(i + lenthOldSegment)));
			break;
		}
		if (!found) {
			LOG.warn("replace(): Old string not found");
		}

		try {
			setCommandList(cmd);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public final int isSameID(final String id) {
		if (getEqtSiteID().equals(id)) {
			return 1;
		}
		return 0;
	}

	/**
	 * Full Graphic Message for TTD which is 6 lines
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
				case 5: {
					setLine5(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLine5Tog(s2.nextToken());
					}
				}
				break;
				case 6: {
					setLine6(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLine6Tog(s2.nextToken());
					}
				}
				break;
			}
		}
	}

	public final void setLineTog1Msg(final String lineTog1Msg) {
		this.lineTog1Msg = lineTog1Msg;
	}

	public final String getLineTog1Msg() {
		return this.lineTog1Msg;
	}

	public final void setLineTog2Msg(final String lineTog2Msg) {
		this.lineTog2Msg = lineTog2Msg;
	}

	public final String getLineTog2Msg() {
		return this.lineTog2Msg;
	}

	public final void setIndex(final int index) {
		this.index = index;
	}

	public final int getIndex() {
		return this.index;
	}

	public final void setLineMsg(final String lineMsg) {
		this.lineMsg = lineMsg;
	}

	public final String getLineMsg() {
		return this.lineMsg;
	}

	public final void setWithinTunnelGISRange(final int withinTunnelGISRange) {
		this.withinTunnelGISRange = withinTunnelGISRange;
	}

	public final int getWithinTunnelGISRange() {
		return this.withinTunnelGISRange;
	}

	public final void setLine1(final String line1) {
		this.line1 = line1;
	}

	public final String getLine1() {
		return this.line1;
	}

	public final void setLine2(final String line2) {
		this.line2 = line2;
	}

	public final String getLine2() {
		return this.line2;
	}

	public final void setLine3(final String line3) {
		this.line3 = line3;
	}

	public final String getLine3() {
		return this.line3;
	}

	public final void setLine4(final String line4) {
		this.line4 = line4;
	}

	public final String getLine4() {
		return this.line4;
	}

	public final void setLine5(final String line5) {
		this.line5 = line5;
	}

	public final String getLine5() {
		return this.line5;
	}

	public final void setLine6(final String line6) {
		this.line6 = line6;
	}

	public final String getLine6() {
		return this.line6;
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

	public final void setLine5Tog(final String line5Tog) {
		this.line5Tog = line5Tog;
	}

	public final String getLine5Tog() {
		return this.line5Tog;
	}

	public final void setLine6Tog(final String line6Tog) {
		this.line6Tog = line6Tog;
	}

	public final String getLine6Tog() {
		return this.line6Tog;
	}

	public void setShared(final boolean newShared) {
		this.shared = newShared;
	}

	public boolean isShared() {
		return shared;
	}

	public void setIrId(final int newIrId) {
		this.irId = newIrId;
	}

	public int getIrId() {
		return this.irId;
	}

	public void setSharedIrId(final int newSharedIrId) {
		this.sharedIrId = newSharedIrId;
	}

	public int getSharedIrId() {
		return this.sharedIrId;
	}

	public String toString() {
		String str = this.getEqtCtrlType() + " - " + this.getEqtSiteID() + " - " + this.getZoneTypeCode() + "("
				+ this.getZoneType() + ")" + " - " + this.getCommandListNoDelay();
		return str;
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TTPSignDetail) {
			if (this.getEqtSiteID().equals(((TTPSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}

}
