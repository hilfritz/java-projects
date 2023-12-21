package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Glide Split Plan Lock.
 */
public class SPLock extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(SPLock.class);

	private int spNo;
	private int duration;

	public SPLock(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "SP";
		this.eqtSiteID = neweqtSiteID;
	}

	public SPLock(final String neweqtSiteID, final int newspNo, final int newduration, final int newdelay)
			throws TEMException {
		this(neweqtSiteID);
		try {
			setSpNo(newspNo);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate SPLock: " + teme.getMessage());
			throw teme;
		}
	}

	public final int getSpNo() {
		return this.spNo;
	}

	public final int getDuration() {
		return this.duration;
	}

	public final void setSpNo(final int newSpNo) throws TEMException {
		if ((newSpNo >= TEMPpty.splitPlanMin) && (newSpNo <= TEMPpty.splitPlanMax)) {
			this.spNo = newSpNo;
		} else {
			throw new TEMException("Attempted to set SPLIT_PLAN out of range: " + newSpNo);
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
		final Integer spNo = new Integer(this.spNo);
		final Integer duration = new Integer(this.duration);
		final Integer delay = new Integer(this.delay);
		final String str = String.valueOf(new StringBuffer(spNo.toString()).append(Action.DELIMETER).append(
				duration.toString()).append(Action.DELIMETER).append(delay.toString()));
		return str;
	}

	public final String getCommandListNoDelay() {
		final Integer spNo = new Integer(this.spNo);
		final Integer duration = new Integer(this.duration);
		final String str = String.valueOf(new StringBuffer(spNo.toString()).append(Action.DELIMETER).append(
				duration.toString()));
		return str;
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newspNo = 0;
		int newduration = 0;
		int newdelay = 0;
		try {
			if (numTokens == 3) {
				newspNo = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setSpNo(newspNo);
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
		int newspNo = 0;
		int newduration = 0;
		try {
			if (numTokens == 2) {
				newspNo = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setSpNo(newspNo);
			setDuration(newduration);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}