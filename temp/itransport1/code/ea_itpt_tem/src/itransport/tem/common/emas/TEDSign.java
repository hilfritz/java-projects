package itransport.tem.common.emas;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Tunnel Entrance Display Sign.<br/>
 * 3 lines of text, no graphic
 */
public class TEDSign extends ActionEmas implements IVMSSign {
	private static final Log LOG = LogFactory.getLog(TEDSign.class);

	private String msg = ",,";

	public TEDSign(final String neweqtSiteID) {
		super();
		this.eqtCtrlType = "TED";
		this.eqtSiteID = neweqtSiteID;
	}

	public TEDSign(final String neweqtSiteID, final String newmsg, final int newdelay) {
		this(neweqtSiteID);
		try {
			setMsg(newmsg);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEDSign: " + teme.getMessage(), teme);
		}
	}

	public final String getMsg() {
		return this.msg;
	}

	public final void setMsg(final String newmsg) throws TEMException {
		if (newmsg == null) {
			throw new TEMException("MSG is null");
		}

		final StringTokenizer tkLine = new StringTokenizer(newmsg, Action.LINE_DELIMETER);

		if (tkLine.countTokens() > TEMPpty.tedLineMax) {
			throw new TEMException("MSG > max num of lines:" + TEMPpty.tedLineMax);
		}

		if (tkLine.hasMoreTokens()) {
			String textInOnePageOneLine;
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, Action.PAGE_DELIMETER);

			if (tkPage.countTokens() > TEMPpty.tedPageMax) {
				throw new TEMException("MSG > max num of pages: " + newmsg);
			}

			while (tkPage.hasMoreTokens()) {
				textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.tedCharMax) {
					throw new TEMException("MSG > max num of char: " + newmsg);
				}
			}
		}

		this.msg = newmsg;

	}

	public final void setMsgByLine(final String line1, final String line1A, final String line2, final String line2A,
			final String line3, final String line3A) throws TEMException {

		StringBuffer msgBuffer = null;
		try {
			if ((line1A.length() > 0) || (line2A.length() > 0) || (line3A.length() > 0)) { // toggle with 2 pages
				msgBuffer = new StringBuffer(3 * 15 * 2);
				msgBuffer.append(line1).append(Action.PAGE_DELIMETER).append(line1A);
				msgBuffer.append(Action.LINE_DELIMETER);
				msgBuffer.append(line2).append(Action.PAGE_DELIMETER).append(line2A);
				msgBuffer.append(Action.LINE_DELIMETER);
				msgBuffer.append(line3).append(Action.PAGE_DELIMETER).append(line3A);
			} else {
				msgBuffer = new StringBuffer(3 * 15);
				msgBuffer.append(line1);
				msgBuffer.append(Action.LINE_DELIMETER);
				msgBuffer.append(line2);
				msgBuffer.append(Action.LINE_DELIMETER);
				msgBuffer.append(line3);
			}
			setMsg(msgBuffer.toString());
		} catch (final TEMException e) {
			throw new TEMException("Error for TED.setMsgByLine():" + e.getMessage(), e);
		}
	}

	public final String getCommandList() {
		final StringBuffer cmdbuffer = new StringBuffer(50);
		cmdbuffer.append(this.msg);
		cmdbuffer.append(Action.DELIMETER).append(this.delay);
		return cmdbuffer.toString();
	}

	public final String getCommandListNoDelay() {
		return this.msg;
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		String newmsg = ",,";
		int newdelay = 0;
		try {
			if (numTokens == 2) {
				newmsg = stCmd.nextToken();
				newdelay = Integer.parseInt(stCmd.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setMsg(newmsg);
			setDelay(newdelay);
		} catch (final Exception e) {
			// LOG.error("setCommandList(): " + e.getMessage(), e);
			throw new TEMException("setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = stCmd.countTokens();
		String newmsg = ",,";
		try {
			if ((numTokens >= 1) && (numTokens <= 2)) {
				newmsg = stCmd.nextToken();
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setMsg(newmsg);
		} catch (final Exception e) {
			// LOG.error("setCommandListNoDelay(): "+e.getMessage(),e);
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}