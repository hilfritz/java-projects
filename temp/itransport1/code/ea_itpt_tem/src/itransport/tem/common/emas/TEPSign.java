package itransport.tem.common.emas;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.constants.EquipmentType;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;
import itransport.utils.StringUtil;

/**
 * Tunnel Entrance Display Sign.<br/>
 * 4 lines of text and full graphic
 */
public class TEPSign extends FullGraphicSign implements IVMSSign {
	private static final Log LOG = LogFactory.getLog(TEPSign.class);

	public TEPSign(final String newEqtSiteID) {
		super();
		init();
		setTemplateId(TEMPpty.defaultTEPTemplateId);
		setEqtCtrlType(EquipmentType.TEP);
		setEqtSiteID(newEqtSiteID);
	}

	public TEPSign(final String newEqtSiteID, final int newPicCode, final String newMsg, final int newDelay) {
		this(newEqtSiteID);

		try {
			setPicCode(newPicCode);
			setMsg(newMsg);
			setDelay(newDelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEDSign: " + teme.getMessage(), teme);
		}
	}

	public final String getMsg() {
		return getMessage();
	}

	/**
	 * Set message based on lines/characters length
	 * 
	 * @param newmsg
	 *            - the message
	 * @throws TEMException
	 *             if exceeded the length
	 */
	public final void setMsg(final String newMsg) throws TEMException {
		if (newMsg == null) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsg() message is null");
		}

		final StringTokenizer tkLine = new StringTokenizer(newMsg, getDefaultPageDelimiter());

		if (tkLine.countTokens() > TEMPpty.TEPPageMax_FG) {
			throw new TEMException("MSG > max num of TEP pages:" + TEMPpty.TEPPageMax_FG);
		}

		while (tkLine.hasMoreTokens()) {
			String textInOnePageOneLine;
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, getDefaultLineDelimiter());

			if (tkPage.countTokens() > TEMPpty.TEPLineMax_FG) {
				throw new TEMException("MSG > max num of TEP lines: " + newMsg);
			}

			while (tkPage.hasMoreTokens()) {
				textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.TEPCharMax_FG) {
					throw new TEMException("MSG > max num of TEP chars: " + newMsg);
				}
			}
		}

		setMessage(newMsg);
	}

	/**
	 * For Full Graphic and TED supported 4 lines (toggle)
	 */
	public final void setMsgByLine(final String line1, final String line1A, final String line2, final String line2A,
			final String line3, final String line3A, final String line4, final String line4A) throws TEMException {

		if ((line1 == null) || (line2 == null) || (line3 == null) || (line4 == null) || (line1A == null)
				|| (line2A == null) || (line3A == null) || (line4A == null)) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsgByLine() invalid parameters: line1="
					+ line1 + " line2=" + line2 + " line3=" + line3 + " line4=" + line4 + " line1A=" + line1A
					+ " line2A=" + line2A + " line3A=" + line3A + " line4A=" + line4A);
		}

		final StringBuffer msgBuffer = new StringBuffer();
		try {
			msgBuffer.append(setFourLinesMsg(line1, line1A, line2, line2A, line3, line3A, line4, line4A));

			setMsg(msgBuffer.toString());
		} catch (final TEMException e) {
			throw new TEMException("Error for TED.setMsgByLine():" + e.getMessage(), e);
		}
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		if (commandlist == null) {
			throw new TEMException("Exception on " + getEqtCtrlType()
					+ " setCommandList(): command list must not be null");
		}

		final StringTokenizer stCmd = new StringTokenizer(commandlist, getDefaultTokenDelimiter());
		final int numTokens = stCmd.countTokens();

		int newdelay = 0;
		try {
			if (numTokens != FULLGRAPHIC_TOKENS_LENGTH) {
				LOG.warn("Exception on " + getEqtCtrlType()
						+ " setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}

			setCommandListNoDelay(commandlist);

			int byPassToken = FULLGRAPHIC_TOKENS_LENGTH - 1;
			for (int i = 0; i < byPassToken; i++) {
				stCmd.nextToken();
			}
			newdelay = Integer.parseInt(stCmd.nextToken());

			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error("Exception on " + getEqtCtrlType() + " setCommandList(): ", e);
			throw new TEMException("Exception on " + getEqtCtrlType() + " setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final String formattedCmdList = formatForTokenizer(commandlist, getDefaultTokenDelimiter(), " ");
		final StringTokenizer stCmd = new StringTokenizer(formattedCmdList, getDefaultTokenDelimiter());
		final int numTokens = stCmd.countTokens();

		try {
			if (numTokens != FULLGRAPHIC_TOKENS_LENGTH) {
				LOG.warn("Exception on " + getEqtCtrlType()
						+ " setCommandListNoDelay(): Format inconsistent with ICD. Token count:" + numTokens + "; commandlist=" + commandlist);
			}

			setDisplayMode(StringUtil.defaultStringValue(stCmd.nextToken()));
			setToggleMode(StringUtil.defaultStringValue(stCmd.nextToken()));
			setMsgPriority(StringUtil.defaultIntValue(stCmd.nextToken()));

			int pageCount = 1;
			final String flashCodeToken = stCmd.nextToken();
			final StringTokenizer stFlashToken = new StringTokenizer(StringUtil.defaultStringValue(flashCodeToken),
					getDefaultPageDelimiter());
			while (stFlashToken.hasMoreTokens()) {
				setFlashCode(pageCount, Integer.parseInt(stFlashToken.nextToken()));
				pageCount++;
			}

			pageCount = 1;
			final String templateToken = stCmd.nextToken();
			final StringTokenizer stTemplate = new StringTokenizer(StringUtil.defaultStringValue(templateToken),
					getDefaultPageDelimiter());
			while (stTemplate.hasMoreTokens()) {
				setTemplateId(pageCount, stTemplate.nextToken());
				pageCount++;
			}

			pageCount = 1;
			final String toggleDurationToken = stCmd.nextToken();
			final StringTokenizer stToggleDuration = new StringTokenizer(
					StringUtil.defaultStringValue(toggleDurationToken), getDefaultPageDelimiter());
			while (stToggleDuration.hasMoreTokens()) {
				setToggleDuration(pageCount, stToggleDuration.nextToken());
				pageCount++;
			}

			setPicCodes(StringUtil.defaultStringValue(stCmd.nextToken()));
			setColorCodes(StringUtil.defaultStringValue(stCmd.nextToken()));
			setMsg(StringUtil.defaultStringValue(stCmd.nextToken()));
		} catch (final Exception e) {
			LOG.error("Exception on " + getEqtCtrlType() + " setCommandListNoDelay(): " + e.getMessage(), e);
			throw new TEMException("Exception on " + getEqtCtrlType() + " setCommandListNoDelay(): " + e.getMessage(),
					e);
		}
	}
}
