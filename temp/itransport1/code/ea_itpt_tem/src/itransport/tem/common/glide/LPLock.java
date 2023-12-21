package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Glide Link Plan Lock.
 */
public class LPLock extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(LPLock.class);

	private int lpNo;
	private int offset;
	protected int duration;

	public LPLock(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "LP";
		this.eqtSiteID = neweqtSiteID;
	}

	public LPLock(final String neweqtSiteID, final int newlpNo, final int newoffset, final int newduration,
			final int newdelay) throws TEMException {
		this(neweqtSiteID);
		try {
			setLpNo(newlpNo);
			setOffset(newoffset);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate LPLock: " + teme.getMessage());
			throw teme;
		}
	}

	public final int getLpNo() {
		return this.lpNo;
	}

	public final int getOffset() {
		return this.offset;
	}

	public final int getDuration() {
		return this.duration;
	}

	public final void setLpNo(final int newlpNo) throws TEMException {
		if ((newlpNo >= TEMPpty.linkPlanMin) && (newlpNo <= TEMPpty.linkPlanMax)) {
			this.lpNo = newlpNo;
		} else {
			throw new TEMException("Attempted to set LINK_PLAN out of range: " + newlpNo);
		}
	}

	public final void setOffset(final int newoffset) throws TEMException {
		if ((newoffset >= TEMPpty.offsetSelectMin) && (newoffset <= TEMPpty.offsetSelectMax)) {
			this.offset = newoffset;
		} else {
			throw new TEMException("Attempted to set OFFSET_SELECT out of range: " + newoffset);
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
		final Integer lpNo = new Integer(this.lpNo);
		final Integer offset = new Integer(this.offset);
		final Integer duration = new Integer(this.duration);
		final Integer delay = new Integer(this.delay);
		final String str = String.valueOf(new StringBuffer(lpNo.toString()).append(Action.DELIMETER).append(
				offset.toString()).append(Action.DELIMETER).append(duration.toString()).append(Action.DELIMETER)
				.append(delay.toString()));
		return str;
	}

	public final String getCommandListNoDelay() {
		final Integer lpNo = new Integer(this.lpNo);
		final Integer offset = new Integer(this.offset);
		final Integer duration = new Integer(this.duration);
		final String str = String.valueOf(new StringBuffer(lpNo.toString()).append(Action.DELIMETER).append(
				offset.toString()).append(Action.DELIMETER).append(duration.toString()));
		return str;
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newlpNo = 0;
		int newoffset = 0;
		int newduration = 0;
		int newdelay = 0;
		try {
			if (numTokens == 4) {
				newlpNo = Integer.parseInt(stCmd.nextToken());
				newoffset = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setLpNo(newlpNo);
			setOffset(newoffset);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error("setCommandList(): " + e.getMessage(), e);
			throw new TEMException("setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newlpNo = 0;
		int newoffset = 0;
		int newduration = 0;
		try {
			if (numTokens == 3) {
				newlpNo = Integer.parseInt(stCmd.nextToken());
				newoffset = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setLpNo(newlpNo);
			setOffset(newoffset);
			setDuration(newduration);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage(), e);
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}