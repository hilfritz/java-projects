package itransport.tem.common.emas;

import java.util.ArrayList;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.constants.EquipmentType;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;
import itransport.utils.StringUtil;

/**
 * Travel Time Display (TTP) Equipment.
 * 6 lines of text and full graphic
 */
public class TTPSign extends FullGraphicSign implements IVMSSign {
	private static final Log LOG = LogFactory.getLog(TTDSign.class);

	public TTPSign(final String newEqtSiteID) {
		super();
		init();
		setTemplateId(TEMPpty.defaultTTPTemplateId);
		setEqtCtrlType(EquipmentType.TTP);
		setEqtSiteID(newEqtSiteID);
	}

	public TTPSign(final String newEqtSiteID, final int newPicCode, final String newMsg, final int newFlashCode,
			final int newdelay) throws TEMException {
		this(newEqtSiteID);

		try {
			setPicCode(newPicCode);
			setFlashCode(newFlashCode);
			setMsg(newMsg);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TTPSign: " + teme.getMessage());
			throw teme;
		}
	}

	public final void setMsg(final String newMsg) throws TEMException {
		if (newMsg == null) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsg(): message is null");
		}

		final StringTokenizer tkLine = new StringTokenizer(newMsg, getDefaultPageDelimiter());

		if (tkLine.countTokens() > TEMPpty.TTPPageMax_FG) {
			throw new TEMException("MSG > max num of TTP pages: " + newMsg);
		}

		while (tkLine.hasMoreTokens()) {
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, getDefaultLineDelimiter());

			if (tkPage.countTokens() > TEMPpty.TTPLineMax_FG) {
				throw new TEMException("MSG > max num of TTP lines: " + newMsg);
			}

			while (tkPage.hasMoreTokens()) {
				final String textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.TTPCharMax_FG) {
					throw new TEMException("MSG > max num of TTP char: " + newMsg);
				}
			}
		}
		setMessage(newMsg);
	}

	// Added by Tian He, @ 4 Nov 2014
	// The revert plan can have 6 lines instead on 2 lines
	public final void setMsg_6Lines(final String newMsg) throws TEMException {
		if (newMsg == null) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsg(): message is null");
		}

		final StringTokenizer tkLine = new StringTokenizer(newMsg, getDefaultPageDelimiter());

		if (tkLine.countTokens() > TEMPpty.TTPPageMax_FG) {
			throw new TEMException("MSG > max num of TTP pages: " + newMsg);
		}

		while (tkLine.hasMoreTokens()) {
			final String textInOneLine = tkLine.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, getDefaultLineDelimiter());

			// Removed the check of 2 lines, revert plan can have more than 2 lines.
//			if (tkPage.countTokens() > TEMPpty.TTPLineMax_FG) {
//				throw new TEMException("MSG > max num of TTP lines: " + newMsg);
//			}

			while (tkPage.hasMoreTokens()) {
				final String textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.TTPCharMax_FG) {
					throw new TEMException("MSG > max num of TTP char: " + newMsg);
				}
			}
		}
		setMessage(newMsg);
	}

	public final String getMsg() {
		return getMessage();
	}

	/**
	 * For Full Graphic and TTP supported 6 lines (toggle)
	 * But only 2 lines in use, the rest used for travel time display (after DRC meeting)
	 */
	public final void setMsgByLine(final String line1, final String line1A, final String line2, final String line2A)
			throws TEMException {

		if ((line1 == null) || (line2 == null)) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsgByLine() invalid parameters: line1="
					+ line1 + " line2=" + line2);
		}

		final StringBuffer msgBuffer = new StringBuffer();
		try {
			msgBuffer.append(setTwoLinesMsg(line1, line1A, line2, line2A));

			setMsg(msgBuffer.toString());
		} catch (final TEMException ce) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsgByLine():" + ce.getMessage());
		}
	}

	/**
	 * ttp.1=tcttp_713004:3^0^1^0^102^5^^11101111110111111`^CTE Tunnel Closed`^0
	 */
	public final void setCommandList(final String commandlist) throws TEMException {
		if (commandlist == null) {
			throw new TEMException("Exception on " + getEqtCtrlType()
					+ " setCommandList(): command list must not be null");
		}

		final StringTokenizer strTok = new StringTokenizer(commandlist, getDefaultTokenDelimiter());
		final int numTokens = strTok.countTokens();
		int newDelay = 0;

		try {
			if (numTokens != FULLGRAPHIC_TOKENS_LENGTH) {
				LOG.warn("Exception on " + getEqtCtrlType()
						+ " setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}

			setCommandListNoDelay(commandlist);

			int byPassToken = FULLGRAPHIC_TOKENS_LENGTH - 1;
			for (int i = 0; i < byPassToken; i++) {
				strTok.nextToken();
			}
			newDelay = Integer.parseInt(strTok.nextToken());

			setDelay(newDelay);
		} catch (final Exception e) {
			LOG.error("Exception on " + getEqtCtrlType() + " setCommandList(): " + e.getMessage());
			throw new TEMException("Exception on " + getEqtCtrlType() + " setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		LOG.debug("TTPSign.setCommandListNoDelay Original  CommandList = \""+commandlist+"\"");
		final String formattedCmdList = formatForTokenizer(commandlist, getDefaultTokenDelimiter(), " ");
		final StringTokenizer stCmd = new StringTokenizer(formattedCmdList, getDefaultTokenDelimiter());
		final int numTokens = stCmd.countTokens();
		String DisplayMode = "";
		ArrayList templateIDPage = new ArrayList();

		try {
			if (numTokens != FULLGRAPHIC_TOKENS_LENGTH) {
//				LOG.warn("Exception on " + getEqtCtrlType()
//						+ " setCommandListNoDelay(): Format inconsistent with ICD. Token count:" + numTokens + "; commandlist=" + commandlist);
			}
			
			DisplayMode=StringUtil.defaultStringValue(stCmd.nextToken());
			setDisplayMode(DisplayMode);
			setToggleMode(StringUtil.defaultStringValue(stCmd.nextToken()));
			setMsgPriority(StringUtil.defaultIntValue(stCmd.nextToken()));

			int pageCount = 1;
			final String flashCodeToken = StringUtil.defaultStringValue(stCmd.nextToken());
			final StringTokenizer stFlashToken = new StringTokenizer(flashCodeToken,
					getDefaultPageDelimiter());
			while (stFlashToken.hasMoreTokens()) {
				String currFlashCode = StringUtil.defaultStringValue(stFlashToken.nextToken());
				boolean isFirstMode = DisplayMode.equals("1");
				boolean isLastPage = !stFlashToken.hasMoreTokens();
				boolean shouldDropPage = isFirstMode && isLastPage;
				if(shouldDropPage){
					// Simply ignore...
				}
				else {
					setFlashCode(pageCount, Integer.parseInt(currFlashCode));
				}
				pageCount++;
			}

			pageCount = 1;
			final String templateToken = StringUtil.defaultStringValue(stCmd.nextToken());
			final StringTokenizer stTemplate = new StringTokenizer(templateToken,
					getDefaultPageDelimiter());
			while (stTemplate.hasMoreTokens()) {
				String templateID = StringUtil.defaultStringValue(stTemplate.nextToken());
				boolean isFirstMode = DisplayMode.equals("1");
				boolean isLastPage = !stTemplate.hasMoreTokens();
				boolean shouldDropPage = isFirstMode && isLastPage;
				if(shouldDropPage){
					// Simply ignore...
				}
				else {
					templateIDPage.add(templateID);
					setTemplateId(pageCount, templateID);
				}
				pageCount++;
			}

			pageCount = 1;
			final String toggleDurationToken = StringUtil.defaultStringValue(stCmd.nextToken());
			final StringTokenizer stToggleDuration = new StringTokenizer(
					toggleDurationToken, getDefaultPageDelimiter());
			while (stToggleDuration.hasMoreTokens()) {
				String currToggleDuration = StringUtil.defaultStringValue(stToggleDuration.nextToken());
				boolean isFirstMode = DisplayMode.equals("1");
				boolean isLastPage = !stToggleDuration.hasMoreTokens();
				boolean shouldDropPage = isFirstMode && isLastPage;
				if(shouldDropPage){
					// Simply ignore...
				}
				else {
					setToggleDuration(pageCount, currToggleDuration);
				}
				pageCount++;
			}
			
			pageCount=1;
			final String originalPicCodes = StringUtil.defaultStringValue(stCmd.nextToken());
			final StringTokenizer stPicCode = new StringTokenizer(
					originalPicCodes, getDefaultPageDelimiter());
			String resultingPicCode = "";
			while(stPicCode.hasMoreTokens()) {
				String currString = StringUtil.defaultStringValue(stPicCode.nextToken());
				boolean isFirstMode = DisplayMode.equals("1");
				boolean isLastPage = !stPicCode.hasMoreTokens();
				boolean shouldDropPage = isFirstMode && isLastPage;
				if(shouldDropPage) {
					// Simple ignore
				}
				else {
					resultingPicCode += currString;
				}

				boolean haveMorePage = pageCount<templateIDPage.size();
				if(haveMorePage){
					resultingPicCode +=getDefaultPageDelimiter();
				}
				
				pageCount++;
			}
			setPicCodes(resultingPicCode);

			pageCount = 1;
			final String colorCodeOriginal = StringUtil.defaultStringValue(stCmd.nextToken());
			final StringTokenizer stColorCodePages = new StringTokenizer(
					colorCodeOriginal, getDefaultPageDelimiter());
			String multipageColorCodeString ="";
			while(stColorCodePages.hasMoreTokens()){
				String currPageColorCode = StringUtil.defaultStringValue(stColorCodePages.nextToken());
				
				boolean lastPageDropped = templateIDPage.size()==(pageCount-1) && DisplayMode.equals("1");
				if(lastPageDropped){
					pageCount++;
					continue;
				}
				
				String currTemplateId = (String) templateIDPage.get(pageCount-1);
				//boolean onlyRetainFirst2Line = currTemplateId.equals("102") && DisplayMode.equals("3");
				boolean onlyRetainFirst2Line = currTemplateId.equals("102") || currTemplateId.equals("120");
				boolean isFirstMode = DisplayMode.equals("1");
				boolean isLastPage = !stColorCodePages.hasMoreTokens();
				boolean isDropingPage = isFirstMode && isLastPage;
				
				if(isDropingPage){
					// removing the last inserted Page deliminator
				}
				else if(onlyRetainFirst2Line){
					final StringTokenizer ColorCodeLines = new StringTokenizer(
							currPageColorCode, getDefaultLineDelimiter());
					// Add First Line
					if(ColorCodeLines.hasMoreTokens()){
						multipageColorCodeString += StringUtil.defaultStringValue(ColorCodeLines.nextToken());
					}
					multipageColorCodeString += getDefaultLineDelimiter();
					// Add Second Line
					if(ColorCodeLines.hasMoreTokens()){
						multipageColorCodeString += StringUtil.defaultStringValue(ColorCodeLines.nextToken());
					}
					
				}else{
					multipageColorCodeString += currPageColorCode;
				}
				
				boolean haveMorePage = pageCount<templateIDPage.size();
				if(haveMorePage){
					multipageColorCodeString +=getDefaultPageDelimiter();
				}
				pageCount++;
			}
			setColorCodes(multipageColorCodeString);
			
			pageCount = 1;
			final String MsgToken = StringUtil.defaultStringValue(stCmd.nextToken());
			//final String MsgToken = "19 Apr 12noon to`20 Apr 2am closed~Roads at Padang`Est Time to:  Mins";		
			final StringTokenizer stMsgPages = new StringTokenizer(
					MsgToken, getDefaultPageDelimiter());
			String multipageMsgString ="";
			while(stMsgPages.hasMoreTokens()){
				String currPageMsg = StringUtil.defaultStringValue(stMsgPages.nextToken());

				boolean lastPageDropped = templateIDPage.size()==(pageCount-1) && DisplayMode.equals("1");
				if(lastPageDropped){
					pageCount++;
					continue;
				}
				String currTemplateId = (String) templateIDPage.get(pageCount-1);

				//boolean onlyRetainFirst2Line = currTemplateId.equals("102") && DisplayMode.equals("3");
				boolean onlyRetainFirst2Line = currTemplateId.equals("102") || currTemplateId.equals("120");
				boolean isFirstMode = DisplayMode.equals("1");
				boolean isLastPage = !stMsgPages.hasMoreTokens();
				boolean isDropingPage = isFirstMode && isLastPage;
				
				if(isDropingPage){
					// removing the last inserted Page deliminator
				}
				if (onlyRetainFirst2Line) {
					final StringTokenizer MsgLines = new StringTokenizer(currPageMsg, getDefaultLineDelimiter());
					// Add First Line
					if (MsgLines.hasMoreTokens()) {
						String temp = MsgLines.nextToken();
						LOG.debug("@@ first line of  TTP MsgLines @@" + temp + "@@");
						// cmdlist is from eqt_status_bef_ip table and based on
						// min time of currIRid
						// this cmdlist should be same as vms_default_msg (start
						// from index 3)
						// there is somewhere trim the space 
						// then it cause Est Time to: column header be come out
						// on cmdlist.
						// fixed by Su 20170224
					
						if (temp.toUpperCase().indexOf("EST") > -1) {
							// Add First Line
							multipageMsgString += "                  ";
							multipageMsgString += getDefaultLineDelimiter();
							// Add Second Line
							multipageMsgString += "                  ";
							setPicCodes("982`982`982");

						} else {
							multipageMsgString += temp;
							multipageMsgString += getDefaultLineDelimiter();
							
							if (MsgLines.hasMoreTokens()) {
								// 2nd line also can have Est Time
								// fixed by Su 20170420
								temp = MsgLines.nextToken();
								
								if (temp != null && (!temp.toUpperCase().equalsIgnoreCase("BALESTIER"))  && temp.toUpperCase().indexOf("EST") > -1) {
									
									multipageMsgString += "                  ";
								} else {
									multipageMsgString += temp;
								}
							}
						}
						LOG.debug("@@onlyRetainFirst2Line multipageMsgString @@" + multipageMsgString + "@@");
					}
				} else {
					multipageMsgString += currPageMsg;
				}
				
				boolean haveMorePage = pageCount<templateIDPage.size();
				if(haveMorePage){
					multipageMsgString +=getDefaultPageDelimiter();
				}
				pageCount++;
			}
			setMsg_6Lines(multipageMsgString);
			LOG.debug("TTPSign.setCommandListNoDelay Processed CommandList = \""+this.getCommandList()+"\"");
		} catch (final Exception e) {
			LOG.error("Exception on " + getEqtCtrlType() + " setCommandListNoDelay(): " + e.getMessage());
			throw new TEMException("Exception on " + getEqtCtrlType() + " setCommandListNoDelay(): " + e.getMessage(),
					e);
		}
	}
	
	private TTPSign(){
		
	}
	
	// Added by Tian He,
	// To test TTPSign.setCommandListNoDelay Function after allowing 6 lines...
	public static void main(final String[] args) throws TEMException {

		new TEMPpty(args[0]);
		TTPSign currTtpSign = new TTPSign();
		currTtpSign.setCommandListNoDelay("3^1^0^0^102^2^973`982`982`982^777777777777777777`777777777777777777`777777777777777777`77777777777777777`77777777777777777`77777777777777777^                  `                  `                  `                 `                 `                 ");
//		LOG.debug("Formating Result: "+currTtpSign.getCommandList()+"||||||END HERE|||||");
		
		currTtpSign = new TTPSign();
		currTtpSign.setCommandListNoDelay("3^0^1^0^102^5^973`981`981`981^7777777777`77777777````^Testing in`Progress````");
//		LOG.debug("Formating Result: "+currTtpSign.getCommandList()+"||||||END HERE|||||");
		
		currTtpSign = new TTPSign();
		currTtpSign.setCommandListNoDelay("2^1^1^0^120^5^982`982`982^77777777777777`777777777777777`777777```^4 NOV 12MN-5AM`ENTRY TO TUNNEL`CLOSED```");
//		LOG.debug("Formating Result: "+currTtpSign.getCommandList()+"||||||END HERE|||||");
		
		currTtpSign = new TTPSign();
		currTtpSign.setCommandListNoDelay("3^0^1^0~0^102~102^5~5^973`982`982`982~973`982`982`982^77777777777777`777777777777777````~777777`````^4 Nov 12mn-5am`Entry to Tunnel````~Closed`````");
//		LOG.debug("Formating Result: "+currTtpSign.getCommandList()+"||||||END HERE|||||");
		
		currTtpSign = new TTPSign();
		currTtpSign.setCommandListNoDelay("1^0^1^0~0~0^102~102~102^5~5~5^973`982`982`982~973`982`982`982~973`982`982`982^77777777777777`777777777777777````~777777`````~777777`````^4 Nov 12mn-5am`Entry to Tunnel````~Closed`````~Closed`````");
//		LOG.debug("Formating Result: "+currTtpSign.getCommandList()+"||||||END HERE|||||");

		
		currTtpSign = new TTPSign();
		currTtpSign.setCommandListNoDelay("1^0^1^0~0~0^102~102~102^5~5~5^973`982`982`982~973`982`982`982~973`982`982`982^77777777777777`777777777777777`7`7`7`7~777777`7`7`7`7`7~777777`7`7`7`7`7^4 Nov 12mn-5am`Entry to Tunnel`a`b`c`d~Closed`e`f`g`h`i~Closed`j`k`l`m`n");
//		LOG.debug("Formating Result: "+currTtpSign.getCommandList()+"||||||END HERE|||||");
		
		
	}
}
