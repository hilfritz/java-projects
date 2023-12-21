package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Glide Cycle Length Lock.
 */
public class CLLock extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(CLLock.class);

	private int clLength;
	private int duration;

	public CLLock(final String neweqtSiteID) {
		super();
		setEqtCtrlType("CL");
		setEqtSiteID(neweqtSiteID);

	}

	public CLLock(final String neweqtSiteID, final int newclLength, final int newduration, final int newdelay)
			throws TEMException {
		this(neweqtSiteID);
		try {
			setClLength(newclLength);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate CLLock: " + teme.getMessage());
			throw teme;
		}
	}

	public final int getClLength() {
		return this.clLength;
	}

	public final int getDuration() {
		return this.duration;
	}
	
	// YL 
	public final void setClLength(final int newclLength) throws TEMException {
//		if ((newclLength >= TEMPpty.cycleLengthMin) && (newclLength <= TEMPpty.cycleLengthMax)) {
//			this.clLength = newclLength;
//		} else {
//			throw new TEMException("Attempted to set CYCLE LENGTH out of range: " + newclLength);
//		}
	}

	public final void setDuration(final int newduration) throws TEMException {
		if ((newduration >= TEMPpty.durationMin) && (newduration <= TEMPpty.durationMax)) {
			this.duration = newduration;
		} else {
			throw new TEMException("Attempted to set DURATION out of range: " + newduration);
		}
	}

	public final String getCommandList() {
		final StringBuffer cmdbuffer = new StringBuffer(50);
		cmdbuffer.append(getCommandListNoDelay());
		cmdbuffer.append(Action.DELIMETER).append(this.delay);
		return cmdbuffer.toString();
	}

	public final String getCommandListNoDelay() {
		final StringBuffer cmd = new StringBuffer();
		cmd.append(this.clLength);
		cmd.append(Action.DELIMETER).append(this.duration);
		return cmd.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newcl = 0;
		int newduration = 0;
		int newdelay = 0;
		try {
			if (numTokens != 3) {
				LOG.warn("CLLock.setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			if (numTokens >= 3) {
				newcl = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
				setClLength(newcl);
				setDuration(newduration);
				setDelay(newdelay);
			} else {
				throw new TEMException("CLLock.setCommandList(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
		} catch (final Exception e) {
			LOG.error("CLLock.setCommandList(): " + e.getMessage());
			throw new TEMException("CLLock.setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newcl = 0;
		int newduration = 0;
		try {
			if (numTokens != 2) {
				LOG.warn("CLLock.setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			if (numTokens >= 2) {
				newcl = Integer.parseInt(stCmd.nextToken());
				newduration = Integer.parseInt(stCmd.nextToken());
				setClLength(newcl);
				setDuration(newduration);
			} else {
				throw new TEMException("CLLock.setCommandList(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
		} catch (final Exception e) {
			LOG.error("CLLock.setCommandListNoDelay(): " + e.getMessage(), e);
			throw new TEMException("CLLock.setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}