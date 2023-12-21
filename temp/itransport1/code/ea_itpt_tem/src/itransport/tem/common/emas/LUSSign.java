package itransport.tem.common.emas;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;

/**
 * Lane Usage System (LUS) Equipment.
 */
public class LUSSign extends ActionEmas {
	private static final Log LOG = LogFactory.getLog(LUSSign.class);

	public static final int LUS_RED = 1;
	public static final int LUS_AMBER = 2;
	public static final int LUS_GREEN = 0;

	private int picCode = 0;

	public LUSSign(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "LUS";
		this.eqtSiteID = neweqtSiteID;
	}

	public LUSSign(String neweqtSiteID, String newSysId) {

		this.picCode = 0;
		super.eqtCtrlType = "LUS";
		super.eqtSiteID = neweqtSiteID;
		super.sysID = newSysId;

	}

	public LUSSign(final String neweqtSiteID, final int newpicCode, final int newdelay) throws TEMException {
		this(neweqtSiteID);
		try {
			setPicCode(newpicCode);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate LUSSign: " + teme.getMessage(), teme);
			throw teme;
		}
	}

	public final int getPicCode() {
		return this.picCode;
	}

	public final void setPicCode(final int newpicCode) throws TEMException {
		if ((newpicCode >= getPicCodeMin()) && (newpicCode <= getPicCodeMax())) {
			this.picCode = newpicCode;
		} else {
			throw new TEMException("Attempted to set PICCODE out of range: " + newpicCode);
		}
	}

	public final String getCommandList() {
		final StringBuffer cmd = new StringBuffer();
		cmd.append(getCommandListNoDelay());
		cmd.append(Action.DELIMETER).append(this.delay);

		return cmd.toString();
	}

	public final String getCommandListNoDelay() {
		return Integer.toString(this.picCode);
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newpicCode = 0;
		int newdelay = 0;
		try {
			if (numTokens == 3) {
				newpicCode = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else if (numTokens == 2) {
				newpicCode = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn(this.eqtCtrlType + "setCommandList(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
			setPicCode(newpicCode);

			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + "setCommandList(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + "setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newPicCode = 0;
		try {
			if (numTokens == 2) {
				newPicCode = Integer.parseInt(stCmd.nextToken());
			} else if (numTokens == 1) {
				newPicCode = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn(this.eqtCtrlType + "setCommandListNoDelay(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
			setPicCode(newPicCode);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + "setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + "setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}