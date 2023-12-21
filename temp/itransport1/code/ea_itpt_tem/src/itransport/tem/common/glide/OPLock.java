package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Glide Offset Plan Lock.
 */
public class OPLock extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(OPLock.class);
	private int opNo;
	private int duration;

	public OPLock(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "OP";
		this.eqtSiteID = neweqtSiteID;
	}

	public OPLock(final String neweqtSiteID, final int newopNo, final int newduration, final int newdelay)
			throws TEMException {
		this(neweqtSiteID);
		try {
			setOpNo(newopNo);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate OPLock: " + teme.getMessage());
			throw teme;
		}
	}

	public final int getOpNo() {
		return this.opNo;
	}

	public final int getDuration() {
		return this.duration;
	}

	public final void setOpNo(final int newopNo) throws TEMException {
		if ((newopNo >= TEMPpty.offsetPlanMin) && (newopNo <= TEMPpty.offsetPlanMax)) {
			this.opNo = newopNo;
		} else {
			throw new TEMException("Attempted to set OFFSET_PLAN out of range: " + newopNo);
		}
	}

	public final void setDuration(final int newduration) throws TEMException {
		if ((newduration >= TEMPpty.durationMin) && (newduration <= TEMPpty.durationMax)) {
			this.duration = newduration;
		} else {
			throw new TEMException("Attempted to set DURATION out of range: " + newduration);
		}
	}

	public final String getCommandList() {
		final StringBuffer strBuf = new StringBuffer();
		strBuf.append(getCommandListNoDelay());
		strBuf.append(Action.DELIMETER).append(this.delay);
		return strBuf.toString();
	}

	public final String getCommandListNoDelay() {
		final StringBuffer strBuf = new StringBuffer();
		strBuf.append(this.opNo);
		strBuf.append(Action.DELIMETER).append(this.duration);
		return strBuf.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newopNo = 0;
		int newduration = 0;
		int newdelay = 0;
		try {
			if (numTokens == 3) {
				newopNo = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setOpNo(newopNo);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error("setCommandList(): " + e.getMessage());
			throw new TEMException("setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newopNo = 0;
		int newduration = 0;
		try {
			if (numTokens == 2) {
				newopNo = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setOpNo(newopNo);
			setDuration(newduration);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}