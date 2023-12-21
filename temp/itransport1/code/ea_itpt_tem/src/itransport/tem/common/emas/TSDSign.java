package itransport.tem.common.emas;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Traffic Sign Display (TSD) Equipment.
 */
public class TSDSign extends ActionEmas implements IVMSSign {
	private int picCode = 0;
	private int flashCode = 0;
	private static final Log LOG = LogFactory.getLog(TSDSign.class);

	public TSDSign(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "TSD";
		this.eqtSiteID = neweqtSiteID;
	}

	public TSDSign(final String neweqtSiteID, final int newpicCode, final int newflashCode, final int newdelay)
			throws TEMException {
		this(neweqtSiteID);
		try {
			setPicCode(newpicCode);
			setFlashCode(newflashCode);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TSDSign: " + teme.getMessage());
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

	public final int getFlashCode() {
		return this.flashCode;
	}

	public final void setFlashCode(final int newflashCode) throws TEMException {
		if ((newflashCode >= TEMPpty.flashMin) && (newflashCode <= TEMPpty.flashMax)) {
			this.flashCode = newflashCode;
		} else {
			throw new TEMException("Attempted to set FLASH CODE out of range: " + newflashCode);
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
		cmd.append(this.picCode);
		cmd.append(Action.DELIMETER).append(this.flashCode);

		return cmd.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newpicCode = 0;
		int newflashCode = 0;
		int newdelay = 0;
		try {
			if (numTokens == 3) {
				newpicCode = Integer.parseInt(stCmd.nextToken());
				newflashCode = Integer.parseInt(stCmd.nextToken());
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn(this.eqtCtrlType + " setCommandList(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
			setPicCode(newpicCode);
			setFlashCode(newflashCode);
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandList(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + " setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newPicCode = 0;
		int newFlashCode = 0;
		try {
			if (numTokens == 2) {
				newPicCode = Integer.parseInt(stCmd.nextToken());
				newFlashCode = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn(this.eqtCtrlType + " setCommandListNoDelay(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
			setPicCode(newPicCode);
			setFlashCode(newFlashCode);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + " setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}