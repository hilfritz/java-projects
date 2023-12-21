package itransport.tem.ruleengine.emas;

import java.util.StringTokenizer;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TTDSign;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.Config;
import itransport.tem.ruleengine.emas.intf.ITTPSignInfo;

public class TTDSignDetail extends TTDSign implements ITTPSignInfo {
	private static final Log LOG = LogFactory.getLog(TTDSignDetail.class);

	private float kmMark;
	private String zoneType = "";

	private int withinTunnelRange = 0;
	private int zoneTypeCode = 0;
	private int eventNo = 0;
	private int withinQ = 0;
	private String lineTogg1Msg = "";
	private String lineTogg2Msg = "";
	private int index = 0;
	private String lineMsg = "";
	private int withinTunnelGISRange;

	private String line1;
	private String lineTogg1;
	private String lineTogg2;

	public TTDSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
		setEqtCtrlType("TTD");
		setEqtSiteID(neweqtSiteID);
	}

	public final void setKmMark(final float kmMark) {
		this.kmMark = kmMark;
	}

	public final float getKmMark() {
		return this.kmMark;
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

	public final void setWithinTunnelRange(final float f) {
		setWithinTunnelGISRange(new Config().isTunnelGISRange(f));
	}

	public final void setZoneType(final String zoneType) {
		this.zoneType = zoneType;
	}

	public final String getZoneType() {
		return this.zoneType;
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

	public final int getWithinQ() {
		return this.withinQ;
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
		int output = 0;
		if (this.eqtSiteID.equals(id)) {
			output = 1;
		}
		return output;
	}

	public final void setLineMsg() {
		final StringTokenizer s = new StringTokenizer(getMsg(), "/");
		int count = 1;
		while (s.hasMoreTokens()) {
			if (count == 1) {
				setLine1(s.nextToken());
			} else if (count == 2) {
				setLineTogg1(s.nextToken());
			} else {
				setLineTogg2(s.nextToken());
			}
			count += 1;
		}
	}

	public final void setLineTogg1Msg(final String lineTogg1Msg) {
		this.lineTogg1Msg = lineTogg1Msg;
	}

	public final String getLineTogg1Msg() {
		return this.lineTogg1Msg;
	}

	public final void setLineTogg2Msg(final String lineTogg2Msg) {
		this.lineTogg2Msg = lineTogg2Msg;
	}

	public final String getLineTogg2Msg() {
		return this.lineTogg2Msg;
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

	public final void setLineTogg1(final String lineTogg1) {
		this.lineTogg1 = lineTogg1;
	}

	public final String getLineTogg1() {
		return this.lineTogg1;
	}

	public final void setLineTogg2(final String lineTogg2) {
		this.lineTogg2 = lineTogg2;
	}

	public final String getLineTogg2() {
		return this.lineTogg2;
	}

	public int isWithinQ() {
		return getWithinQ();
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TTDSignDetail) {
			if (this.getEqtSiteID().equals(((TTDSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}

}