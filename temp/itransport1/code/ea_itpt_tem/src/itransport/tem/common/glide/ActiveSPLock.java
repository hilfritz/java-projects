package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Glide Active Split Plan.
 */
public class ActiveSPLock extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(ActiveSPLock.class);

	private char phase;
	private int splitChange;
	private int changeType;
	private int duration;

	public static final int ASP_CHANGETYPE_INCREASE = 1;
	public static final int ASP_CHANGETYPE_DECREASE = 2;

	public ActiveSPLock(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "APS";
		this.eqtSiteID = neweqtSiteID;
	}

	public ActiveSPLock(final String neweqtSiteID, final char newphase, final int newsplitChange,
			final int newchangeType, final int newlockTime, final int newdelay) throws TEMException {
		this(neweqtSiteID);
		try {
			setPhase(newphase);
			setSplitChange(newsplitChange);
			setChangeType(newchangeType);

			setDuration(newlockTime);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate ActiveSPLock: " + teme.getMessage());
			throw teme;
		}
	}

	public final char getPhase() {
		return this.phase;
	}

	public final int getSplitChange() {
		return this.splitChange;
	}

	public final int getChangeType() {
		return this.changeType;
	}

	public final int getDuration() {
		return this.duration;
	}

	public final void setPhase(final char newphase) {
		this.phase = newphase;
	}

	public final void setSplitChange(final int newsplitChange) throws TEMException {
		int absChange=(newsplitChange>0)?newsplitChange:-newsplitChange;
		//if ((newsplitChange >= TEMPpty.splitChangeMin) && (newsplitChange <= TEMPpty.splitChangeMax)) {
		if ((absChange >= TEMPpty.activeSPPercentMin) && (absChange <= TEMPpty.activeSPPercentMax)) {			
			this.splitChange = newsplitChange;
		} else {
			throw new TEMException("Attempted to set SPLIT_CHANGE out of range: " + newsplitChange);
		}
	}

	public final void setChangeType(final int newchangeType) throws TEMException {
		if ((newchangeType >= TEMPpty.changeTypeMin) && (newchangeType <= TEMPpty.changeTypeMax)) {
			this.changeType = newchangeType;
		} else {
			throw new TEMException("Attempted to set CHANGE_TYPE out of range: " + newchangeType);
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
		final StringBuffer cmd = new StringBuffer();
		cmd.append(getCommandListNoDelay());
		cmd.append(Action.DELIMETER).append(this.delay);

		return cmd.toString();
	}

	public final String getCommandListNoDelay() {
		final StringBuffer cmd = new StringBuffer();
		cmd.append(this.phase);
		cmd.append(Action.DELIMETER).append(this.splitChange);
		cmd.append(Action.DELIMETER).append(this.changeType);
		cmd.append(Action.DELIMETER).append(this.duration);

		return cmd.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		char newphase = ' ';
		int newsplitChange = 0;
		int newchangeType = 0;
		int newduration = 0;
		int newdelay = 0;
		try {
			if (numTokens == 5) {
				newphase = stCmd.nextToken().toCharArray()[0];
				newsplitChange = Integer.parseInt(stCmd.nextToken());
				newchangeType = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setPhase(newphase);
			setSplitChange(newsplitChange);
			setChangeType(newchangeType);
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
		char newphase = ' ';
		int newsplitChange = 0;
		int newchangeType = 0;
		int newduration = 0;
		try {
			if (numTokens == 4) {
				newphase = stCmd.nextToken().toCharArray()[0];
				newsplitChange = Integer.parseInt(stCmd.nextToken());
				newchangeType = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setPhase(newphase);
			setSplitChange(newsplitChange);
			setChangeType(newchangeType);
			setDuration(newduration);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}