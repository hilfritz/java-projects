package itransport.tem.ruleengine.emas;

import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.TIPSign;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emas.intf.ITIPSignInfo;
import itransport.tem.utils.TEMPpty;

/**
 * This class will be used to cater full graphic from the existing equipments(TID & TMD)
 */
public class TIPSignDetail extends TIPSign implements ITIPSignInfo {
	private static final Log LOG = LogFactory.getLog(TIPSignDetail.class);

	private String zoneType;
	private String zoneTypeShared;
	private int zoneTypeCode;
	private int zoneTypeCodeShared;
	private int isAdjTIDDisplayAftExitD;
	private int isWithinQ;
	private int index;
	private int indexShared;
	private float kmMark;
	private float kmMarkShared;
	private float eacRefKmMark;
	private float ewayCnExitKmMark;
	private int eventNo;
	private int evtCloseToJointPoint;
	private String entranceObjId;
	private boolean isDirectExit;

	private String line1;
	private String line2;
	private String line3;
	private String line4;
	private String line1Tog;
	private String line2Tog;
	private String line3Tog;
	private String line4Tog;
	private boolean hasProposed = false;

	private boolean shared = false;
	private int irId;
	private int sharedIrId;

	public TIPSignDetail(final String newEqtSiteID) {
		super(newEqtSiteID);
	}

	public void setZoneType(final String ZoneType) {
		this.zoneType = ZoneType;
	}

	public String getZoneType() {
		return this.zoneType;
	}

	public void setZoneTypeShared(final String ZoneTypeShared) {
		this.zoneTypeShared = ZoneTypeShared;
	}

	public String getZoneTypeShared() {
		return this.zoneTypeShared;
	}

	public void setZoneTypeCode(final int ZoneTypeCode) {
		this.zoneTypeCode = ZoneTypeCode;
	}

	public int getZoneTypeCode() {
		return this.zoneTypeCode;
	}

	public void setZoneTypeCodeShared(final int ZoneTypeCodeShared) {
		this.zoneTypeCodeShared = ZoneTypeCodeShared;
	}

	public int getZoneTypeCodeShared() {
		return this.zoneTypeCodeShared;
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

	public int getIndexShared() {
		return this.indexShared;
	}

	public void setIndexShared(final int indexShared) {
		this.indexShared = indexShared;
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

	public void setEACRefKmMark(final float eacRefKmMark) {
		this.eacRefKmMark = eacRefKmMark;
	}

	public void setEwayCnRoadKmMark(final float kmMark) {
		this.ewayCnExitKmMark = kmMark;
	}

	public float getDistFromCnRoad() {
		return Math.abs(this.kmMark - this.ewayCnExitKmMark);
	}

	public float getKmMarkShared() {
		return this.kmMarkShared;
	}

	public void setKmMarkShared(final float kmMarkShared) {
		this.kmMarkShared = kmMarkShared;
	}

	public int getEventNo() {
		return this.eventNo;
	}

	public void setEventNo(final int eventNo) {
		this.eventNo = eventNo;
	}

	public String getEntranceObjId() {
		return entranceObjId;
	}

	public void setEntranceObjId(final String entranceObjId) {
		this.entranceObjId = entranceObjId;
	}

	public int isSameID(final String ID) {
		int output = 0;
		if (this.eqtSiteID.equals(ID)) {
			output = 1;
		}
		return output;
	}

	/**
	 * Modified to cater full graphic TIP message which is 4 lines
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
						setLineTogg1Msg(s2.nextToken());
					}
				}
				break;
				case 2: {
					setLine2(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLineTogg2Msg(s2.nextToken());
					}
				}
				break;
				case 3: {
					setLine3(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLineTogg3Msg(s2.nextToken());
					}
				}
				break;
				case 4: {
					setLine4(s2.nextToken());
					while (s2.hasMoreTokens()) {
						setLineTogg4Msg(s2.nextToken());
					}
				}
				break;
			}
		}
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

	public final void setLineTogg1Msg(final String lineTogg1) {
		this.line1Tog = lineTogg1;
	}

	public final void setLineTogg2Msg(final String lineTogg2) {
		this.line2Tog = lineTogg2;
	}

	public final void setLineTogg3Msg(final String lineTogg3) {
		this.line3Tog = lineTogg3;
	}

	public final void setLineTogg4Msg(final String lineTogg4) {
		this.line4Tog = lineTogg4;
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

	public String getLine1ToggMsg() {
		return this.line1Tog;
	}

	public String getLine2ToggMsg() {
		return this.line2Tog;
	}

	public String getLine3ToggMsg() {
		return this.line3Tog;
	}

	public String getLine4ToggMsg() {
		return this.line4Tog;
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
		/*
		 * final int lenthOldSegment = oldSegment.length();
		 * 
		 * for (int i = 0; i < cmd.length(); ++i) {
		 * if ((i + lenthOldSegment > cmd.length()) || (!(cmd.substring(i, i + lenthOldSegment).equals(oldSegment)))) {
		 * continue;
		 * }
		 * cmd = String.valueOf(new StringBuffer(cmd.substring(0, i)).append(newSegment).append(
		 * cmd.substring(i + lenthOldSegment)));
		 * 
		 * break;
		 * }
		 */
		cmd = StringUtils.replace(cmd, oldSegment, newSegment);

		try {
			setCommandList(cmd);
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public void replaceColor(final String oldSegment, final String newSegment) {
		String cmd = getCommandList();

		String oSegment = oldSegment.replaceAll("[^\\W]", String.valueOf(TEMPpty.eeNormalMsgColor));
		oSegment = oSegment.replaceAll(" ", "0");

		String nSegment = newSegment.replaceAll("[^\\W]", String.valueOf(TEMPpty.eeNormalMsgColor));
		nSegment = nSegment.replaceAll(" ", "0");

		cmd = StringUtils.replace(cmd, oSegment, nSegment);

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

	public boolean isDirectExit() {
		return isDirectExit;
	}

	public void setDirectExit(boolean isDirectExit) {
		this.isDirectExit = isDirectExit;
	}

	public String toString() {
		String str = this.getEqtCtrlType() + " - " + this.getEqtSiteID() + " - " + this.getZoneTypeCode() + "("
				+ this.getZoneType() + ")" + " - " + this.getCommandListNoDelay();
		return str;
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TIPSignDetail) {
			if (this.getEqtSiteID().equals(((TIPSignDetail) obj).getEqtSiteID())) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getEqtSiteID()).toHashCode();
	}
}
