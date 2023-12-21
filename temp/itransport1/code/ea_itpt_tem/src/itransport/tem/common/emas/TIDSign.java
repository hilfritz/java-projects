package itransport.tem.common.emas;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Traffic Information Display (TID) Equipment.
 */
public class TIDSign extends ActionEmas implements IVMSSign {
	private static final Log LOG = LogFactory.getLog(TIDSign.class);

	private int picCode = 0;
	private int flashCode = 0;
	private String strPicCode = "0";

	/**
	 * Msg shall consist of all the characters in the three lines of TIDSign, using "," for line separation and "/" for
	 * toggling.
	 */
	private String msg = ",";

	public TIDSign(final String neweqtSiteID) {
		super();
		setEqtCtrlType("TID");
		setEqtSiteID(neweqtSiteID);
	}

	public TIDSign(final String neweqtSiteID, final int newpicCode, final String newmsg, final int newflashCode,
			final int newdelay) throws TEMException {
		this(neweqtSiteID);

		try {
			setPicCode(newpicCode);
			setFlashCode(newflashCode);
			setMsg(newmsg);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TIDSign: " + teme.getMessage());
			throw teme;
		}
	}

	public final int getPicCode() {
		return this.picCode;
	}

	public final void setPicCode(final int newpicCode) throws TEMException {
		if ((newpicCode >= getPicCodeMin()) && (newpicCode <= getPicCodeMax())) {
			this.picCode = newpicCode;
			this.strPicCode = String.valueOf(this.picCode);
		} else {
			throw new TEMException("Attempted to set PICCODE out of range: " + newpicCode);
		}
	}

	public final void setPicCode(final String newpicCode) throws TEMException {
		this.strPicCode = newpicCode;
	}

	public final String getStrPicCode() {
		return this.strPicCode;
	}

	public final String getMsg() {
		return this.msg;
	}

	public final void setMsg(final String newmsg) throws TEMException {
		final StringTokenizer tkLine = new StringTokenizer(newmsg, Action.LINE_DELIMETER);

		if (tkLine.countTokens() > TEMPpty.tidLineMax) {
			throw new TEMException("MSG > max num of lines: " + newmsg);
		}

		if (tkLine.hasMoreTokens()) {
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, Action.PAGE_DELIMETER);
			if (tkPage.countTokens() > TEMPpty.tidPageMax) {
				throw new TEMException("MSG > max num of pages: " + newmsg);
			}
			while (tkPage.hasMoreTokens()) {
				final String textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.tidCharMax) {
					throw new TEMException("MSG > max num of char: " + newmsg);
				}
			}
		}
		this.msg = newmsg;
	}

	public final void setMsgByLine(final String line1, final String line1A, final String line2, final String line2A)
			throws TEMException {
		String finalmsg = ",";

		if ((line1 == null) || (line2 == null) || (line1A == null) || (line2A == null)) {
			throw new TEMException("Error for TID.setMsgByLine() invalid parameters: line1=" + line1 + " line2="
					+ line2 + " line1A=" + line1A + " line2A=" + line2A);
		}
		try {
			if ((line1A.length() > 0) || (line2A.length() > 0)) {
				final StringBuffer msgBuffer = new StringBuffer();
				msgBuffer.append(line1).append(Action.PAGE_DELIMETER).append(line1A);
				msgBuffer.append(Action.LINE_DELIMETER);
				msgBuffer.append(line2).append(Action.PAGE_DELIMETER).append(line2A);
				finalmsg = msgBuffer.toString();
			} else {
				final StringBuffer msgBuffer = new StringBuffer();
				msgBuffer.append(line1);
				msgBuffer.append(Action.LINE_DELIMETER);
				msgBuffer.append(line2);
				finalmsg = msgBuffer.toString();
			}
			setMsg(finalmsg);
		} catch (final TEMException ce) {
			throw new TEMException("Error for TID.setMsgByLine():" + ce.getMessage(), ce);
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
		final StringBuffer cmd = new StringBuffer(getCommandListNoDelay());
		cmd.append(Action.DELIMETER).append(getDelay());

		return cmd.toString();
	}

	public final String getCommandListNoDelay() {
		final StringBuffer cmd = new StringBuffer();
		// cmd.append(getPicCode());
		cmd.append(getStrPicCode());
		cmd.append(Action.DELIMETER).append(getFlashCode());
		cmd.append(Action.DELIMETER).append(getMsg());

		return cmd.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newdelay = 0;
		try {
			if ((numTokens < 4) || (numTokens > 4)) {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setCommandListNoDelay(commandlist);
			if (numTokens >= 4) {
				for (int i = 0; i < 3; i++) {
					// by-pass the first 3 tokens
					stCmd.nextToken();
				}
				newdelay = Integer.parseInt(stCmd.nextToken());
			}
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandList(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + " setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		int newpicCode = 0;
		int newflashCode = 0;
		String newmsg = ",";
		try {
			if ((numTokens < 2) || (numTokens > 4)) {
				LOG.warn(this.eqtCtrlType + " setCommandListNoDelay(): Format inconsistent with ICD. commandlist="
						+ commandlist);
			}
			if (numTokens >= 2) {
				newpicCode = Integer.parseInt(stCmd.nextToken());
				newflashCode = Integer.parseInt(stCmd.nextToken());
			}
			if (numTokens >= 3) {
				newmsg = stCmd.nextToken();
			}
			setPicCode(newpicCode);
			setFlashCode(newflashCode);
			setMsg(newmsg);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + " setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}