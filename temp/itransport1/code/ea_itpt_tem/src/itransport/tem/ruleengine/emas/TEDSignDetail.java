package itransport.tem.ruleengine.emas;

import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TEDSign;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emas.intf.ITEPSignInfo;

public class TEDSignDetail extends TEDSign implements ITEPSignInfo {
	private static final Log LOG = LogFactory.getLog(TEDSignDetail.class);
	private String zoneType;
	private int zoneTypeCode = -1;
	public String dnstreamLUSId;
	private int eventNo;

	public TEDSignDetail(final String neweqtSiteID) {
		super(neweqtSiteID);
		this.eqtCtrlType = "TED";
		this.eqtSiteID = neweqtSiteID;
	}

	public TEDSignDetail(final TEDSign ted) {
		super(ted.getEqtSiteID());
		this.eqtCtrlType = "TED";
		this.eqtSiteID = ted.getEqtSiteID();
		try {
			setMsg(ted.getMsg());
			setDelay(ted.getDelay());
			setDnstreamLUSId("");
		} catch (final TEMException localTEMException) {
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

	public boolean contain(final String segment) {
		return (getCommandList().indexOf(segment) != -1);
	}

	public final void replace(final String oldStr, final String newStr) {
		// String cmd = getCommandList();
		// final boolean found = contain(oldStr);
		//
		// if (found) {
		// cmd = cmd.replace(oldStr, newStr);
		// try {
		// setCommandList(cmd);
		//
		// } catch (final TEMException e) {
		// LOG.error("Error while replacing the command: " + cmd, e);
		// }
		// }
		// if (!found) {
		// LOG.warn("replace(): Old string not found: " + oldStr + " in cmd: " + cmd);
		// }

		// for java 1.3.1
		String cmd = getCommandList();
		int lenthOldSegment = oldStr.length();
		int i = 0;
		do {
			if (i >= cmd.length())
				break;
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
	 * {@deprecatron}
	 */
	public void setWithinQ(int isWithinQ) {
	}

	/**
	 * @deprecated
	 */
	public void setIndex(int index) {
	}

	/**
	 * @deprecated
	 */
	public void setKmMark(float kmMark) {
	}

	/**
	 * @deprecated
	 */
	public void setShared(boolean newShared) {
	}

	/**
	 * @deprecated
	 */
	public int isWithinQ() {
		return 0;
	}

	/**
	 * @deprecated
	 */
	public int getIndex() {
		return 0;
	}

	/**
	 * @deprecated
	 */
	public float getKmMark() {
		return 0;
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
		if (obj instanceof TEDSignDetail) {
			if (this.getEqtSiteID().equals(((TEDSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}

}