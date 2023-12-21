package itransport.tem.common.emas;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Travel Time Display (TTD) Equipment.
 */
public class TTDSign extends ActionEmas implements IVMSSign {
	private String msg = "";
	private int flashCode = 0;
	private static final Log LOG = LogFactory.getLog(TTDSign.class);

	public TTDSign(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "TTD";
		this.eqtSiteID = neweqtSiteID;
	}

	public TTDSign(final String neweqtSiteID, final String newmsg, final int newflashCode, final int newdelay)
			throws TEMException {
		this(neweqtSiteID);
		try {
			setMsg(newmsg);
			setFlashCode(newflashCode);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TTDSign: " + teme.getMessage());
			throw teme;
		}
	}

	public final String getMsg() {
		return this.msg;
	}

	public final void setMsg(final String newmsg) throws TEMException {
		final StringTokenizer tkLine = new StringTokenizer(newmsg, Action.LINE_DELIMETER);

		if (tkLine.countTokens() > TEMPpty.ttdLineMax) {
			throw new TEMException("MSG > max num of lines: " + newmsg);
		}

		if (tkLine.hasMoreTokens()) {
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, Action.PAGE_DELIMETER);
			if (tkPage.countTokens() > TEMPpty.ttdPageMax) {
				throw new TEMException("MSG > max num of pages: " + newmsg);
			}
			while (tkPage.hasMoreTokens()) {
				final String textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.ttdCharMax) {
					throw new TEMException("MSG > max num of char: " + newmsg);
				}
			}
		}
		this.msg = newmsg;
	}

	public final void setMsgByLine(final String line1, final String line1A, final String line1B) throws TEMException {
		final StringBuffer msgBuffer = new StringBuffer(50);
		try {
			if ((line1.length() > 0)) {
				msgBuffer.append(line1);
				if ((line1A.length() > 0) || (line1B.length() > 0)) {
					msgBuffer.append(Action.PAGE_DELIMETER);
				}
			}
			if ((line1A.length() > 0)) {
				msgBuffer.append(line1A);
				if ((line1B.length() > 0)) {
					msgBuffer.append(Action.PAGE_DELIMETER);
				}
			}
			if ((line1B.length() > 0)) {
				msgBuffer.append(line1B);
			}

			setMsg(msgBuffer.toString());
		} catch (final TEMException ce) {
			throw new TEMException("Error for TTD.setMsgByLine():" + ce.getMessage());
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
		final String str = String.valueOf(new StringBuffer(String.valueOf(this.flashCode)).append(Action.DELIMETER)
				.append(this.msg).append(Action.DELIMETER).append(String.valueOf(this.delay)));

		return str;
	}

	public final String getCommandListNoDelay() {

		final String str = String.valueOf(new StringBuffer(String.valueOf(this.flashCode)).append(Action.DELIMETER)
				.append(this.msg));

		return str;
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer strTok = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = strTok.countTokens();
		int newFlashCode = 0;
		String newMsg = "";
		int newDelay = 0;
		try {
			if (numTokens == 3) {
				newFlashCode = Integer.parseInt(strTok.nextToken());
				newMsg = strTok.nextToken();
				newDelay = Integer.parseInt(strTok.nextToken());
			} else {

				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setFlashCode(newFlashCode);
			setMsg(newMsg);
			setDelay(newDelay);
		} catch (final Exception e) {
			LOG.error("setCommandList(): " + e.getMessage());
			throw new TEMException("setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer strTok = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = strTok.countTokens();
		int newFlashCode = 0;
		String newMsg = "";
		try {
			if (numTokens == 2) {
				newFlashCode = Integer.parseInt(strTok.nextToken());
				newMsg = strTok.nextToken();
			} else if (numTokens == 1) {
				newFlashCode = Integer.parseInt(strTok.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setFlashCode(newFlashCode);
			setMsg(newMsg);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
	
	public boolean isValidMessage(String newmsg) {
		boolean result = true;
		
		final StringTokenizer tkLine = new StringTokenizer(newmsg, Action.LINE_DELIMETER);

		if (tkLine.countTokens() > TEMPpty.ttdLineMax) {
			result = false;
		}

		if (tkLine.hasMoreTokens()) {
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, Action.PAGE_DELIMETER);
			if (tkPage.countTokens() > TEMPpty.ttdPageMax) {
				result = false;
			}
			while (tkPage.hasMoreTokens()) {
				final String textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.ttdCharMax) {
					result = false;
				}
			}
		}
		
		return result;
	}
}