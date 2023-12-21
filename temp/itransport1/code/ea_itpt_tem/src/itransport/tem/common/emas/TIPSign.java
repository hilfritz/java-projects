package itransport.tem.common.emas;

import java.util.regex.Pattern;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.constants.EquipmentType;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;
import itransport.utils.StringUtil;

/**
 * This class is used handling full graphic equipment
 * 4 lines of text and full graphic
 */
public class TIPSign extends FullGraphicSign implements IVMSSign {
	private static final Log LOG = LogFactory.getLog(TIPSign.class);

	public TIPSign(final String newEqtSiteID) {
		super();
		init();
		setTemplateId(TEMPpty.defaultTIPTemplateId);
		setEqtCtrlType(EquipmentType.TIP);
		setEqtSiteID(newEqtSiteID);
	}

	public TIPSign(final String templateId, final String newEqtSiteID, final int newPicCode, final int newPicCode2,
			final int newPicCode3, final String newMsg, final int newFlashCode, final int newDelay) throws TEMException {
		this(newEqtSiteID);

		try {
			setTemplateId(templateId);
			setPicCode(newPicCode);
			setPicCode2(newPicCode2);
			setPicCode3(newPicCode3);
			setFlashCode(newFlashCode);
			setMsg(newMsg);
			setDelay(newDelay);
		} catch (final TEMException teme) {
			LOG.error("Exception on " + getEqtCtrlType() + " Unable to Instantiate TIPSign: ", teme);
			throw teme;
		}
	}

	public final void setMsg(final String newMsg) throws TEMException {
		if (newMsg == null) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsg(): message is null");
		}

		final StringTokenizer tipLines = new StringTokenizer(newMsg, getDefaultPageDelimiter());

		if (tipLines.countTokens() > TEMPpty.TIPPageMax_FG) {
			throw new TEMException("MSG > max num of TIP pages: " + newMsg);
		}
		boolean rejectMessageSetting = false;
		while (tipLines.hasMoreTokens()) {
			final String textInOneLine = tipLines.nextToken();
			final StringTokenizer tkPage = new StringTokenizer(textInOneLine, getDefaultLineDelimiter());
			if (tkPage.countTokens() > TEMPpty.TIPLineMax_FG) {
				//throw new TEMException("MSG > max num of TIP lines: " + newMsg);
				rejectMessageSetting=true;
				break;
			}

			while (tkPage.hasMoreTokens()) {
				final String textInOnePageOneLine = tkPage.nextToken();
				if (textInOnePageOneLine.length() > TEMPpty.TIPCharMax_FG) {
					//throw new TEMException("MSG > max num of TIP chars: " + textInOnePageOneLine);
					rejectMessageSetting=true;
					break;
				}
			}
		}
		if(!rejectMessageSetting)
			setMessage(newMsg);
	}

	public final String getMsg() {
		return getMessage();
	}

	/**
	 * For Full Graphic and TIP supported 4 lines (toggle)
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
		} catch (final TEMException ce) {
			throw new TEMException("Exception on " + getEqtCtrlType() + " setMsgByLine():" + ce.getMessage(), ce);
		}
	}

	/**
	 * To set command list for TIP message
	 * 
	 * Full Graphic consists of:
	 * - Display Mode
	 * - Toggle Mode
	 * - Msg Priority
	 * - Toggle Duration
	 * - Template ID
	 * - Pic Codes (A/B/C)
	 * - Flash Code
	 * - Color Code
	 * - Message
	 * - Delay Code
	 * 
	 * tip.0=tbtip_711006:2^1^1^0~0^604~604^5~5^1545~1410^1111011`111111`6666660666666`~1111011`111111`6666660666666`
	 * ^FIRE in`Tunnel`Tunnel Closed`~FIRE in`Tunnel`Tunnel Closed`^0. Status = OR
	 */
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
				LOG.warn("Error for TIPSign.setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}

			setCommandListNoDelay(commandlist);

			int byPassToken = FULLGRAPHIC_TOKENS_LENGTH - 1;
			for (int i = 0; i < byPassToken; i++) {
				// by-pass the first X tokens
				stCmd.nextToken();
			}
			newdelay = Integer.parseInt(stCmd.nextToken());

			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error("Exception on " + getEqtCtrlType() + " setCommandList(): " + e.getMessage());
			throw new TEMException("Exception on " + getEqtCtrlType() + " setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final String formattedCmdList = formatForTokenizer(commandlist, getDefaultTokenDelimiter(), " ");
		String filteredCommandlist = checkRevertMessage(formattedCmdList);
		final StringTokenizer stCmd = new StringTokenizer(filteredCommandlist, getDefaultTokenDelimiter(), false);
		final String[] tokens = StringUtil.customizedTokenizer(filteredCommandlist, '^');
		final int numTokens = stCmd.countTokens();

		LOG.debug("command = " + stCmd);
		try {
			if (numTokens != FULLGRAPHIC_TOKENS_LENGTH) {
				LOG.warn("Exception on " + getEqtCtrlType()
						+ " setCommandListNoDelay(): Format inconsistent with ICD. Token count:" + numTokens + "; filtered= "+filteredCommandlist+";commandlist=" + commandlist);
			}

			// Full Graphic
			String currDisplayMode = tokens.length>0?tokens[0]:null;
			String currToggleMode = tokens.length>1?tokens[1]:null;
			String currMsgPriority = tokens.length>2?tokens[2]:null;
			String currflashCode = tokens.length>3?tokens[3]:null;
			String currtemplate = tokens.length>4?tokens[4]:null;
			String currtoggleDuration = tokens.length>5?tokens[5]:null;
			String currPicCodes = tokens.length>6?tokens[6]:null;
			String currColorCodes = tokens.length>7?tokens[7]:null;
			String currMsg = tokens.length>8?tokens[8]:null;

//			setDisplayMode(StringUtil.defaultStringValue(stCmd.nextToken()));
//			setToggleMode(StringUtil.defaultStringValue(stCmd.nextToken()));
//			setMsgPriority(StringUtil.defaultIntValue(stCmd.nextToken()));
			
			setDisplayMode(StringUtil.defaultStringValue(currDisplayMode));
			setToggleMode(StringUtil.defaultStringValue(currToggleMode));
			setMsgPriority(StringUtil.defaultIntValue(currMsgPriority));

			int pageCount = 1;
			final String flashCodeToken = currflashCode;
			final StringTokenizer stFlashToken = new StringTokenizer(StringUtil.defaultStringValue(flashCodeToken),
					getDefaultPageDelimiter());
			while (stFlashToken.hasMoreTokens()) {
				setFlashCode(pageCount, Integer.parseInt(stFlashToken.nextToken()));
				pageCount++;
			}

			pageCount = 1;
			final String templateToken = currtemplate;
			final StringTokenizer stTemplate = new StringTokenizer(StringUtil.defaultStringValue(templateToken),
					getDefaultPageDelimiter());
			while (stTemplate.hasMoreTokens()) {
				setTemplateId(pageCount, stTemplate.nextToken());
				pageCount++;
			}

			pageCount = 1;
			final String toggleDurationToken = currtoggleDuration;
			final StringTokenizer stToggleDuration = new StringTokenizer(
					StringUtil.defaultStringValue(toggleDurationToken), getDefaultPageDelimiter());
			while (stToggleDuration.hasMoreTokens()) {
				setToggleDuration(pageCount, stToggleDuration.nextToken());
				pageCount++;
			}

			setPicCodes(StringUtil.defaultStringValue(currPicCodes));
			setColorCodes(StringUtil.defaultStringValue(currColorCodes));
			setMsg(StringUtil.defaultStringValue(currMsg));
		} catch (final Exception e) {
			LOG.error("Exception on " + getEqtCtrlType() + " setCommandListNoDelay(): ", e);
			throw new TEMException("Exception on " + getEqtCtrlType() + " setCommandListNoDelay(): ", e);
		}
	}

	public static String EST_TIME = "Est Time to:";
	/**
	 * Checks the message and equipment type
	 * 
	 * @param message
	 *            Modify message when encountered Travel Time Data
	 * @return
	 */
	public String checkRevertMessage(String message) {
		try {
			boolean haveTravelTime = message.contains(EST_TIME);
			if (haveTravelTime) {
				boolean multiplePage = message.contains(getDefaultPageDelimiter());
				if (multiplePage) {
					message = dropTravelTimePage(message);

				} else {
					//message = "1^^0^0^0^5^^^";
					message = "1^1^0^0^600^2^^^";
				}
			}
		} catch (Exception e) {
			LOG.error("TIPSign hit error when filtering Travel Time information: ",e); // replace with log.error
		}
		return message;
	}
	
	/**
	 * Decode the message and perform checking. After checking, it formulates
	 * the data
	 * 
	 * @param arg0
	 *            Message to be checked
	 * @return Formulated KB Message
	 */
	public String dropTravelTimePage(String arg0) {
		try {
			String newDisplayMode = getTokenArrayString(arg0)[0];
			String newToggleMode = getTokenArrayString(arg0)[1];
			String newMessagePriority = getTokenArrayString(arg0)[2];
			String newPageMode = "";
			String newTemplateId = "";
			String newToggleDuration = "";
			String newPicCodes = "";
			String newColorCodes = "";
			String newTextCodes = "";

			String origPageMode = getTokenArrayString(arg0)[3];
			String origTemplateId = getTokenArrayString(arg0)[4];
			String origToggleDuration = getTokenArrayString(arg0)[5];
			String origPicCodes = getTokenArrayString(arg0)[6];
			String origColorCodes = getTokenArrayString(arg0)[7];
			String origTextCodes = getTokenArrayString(arg0)[8];

			String[] origPagesModePages = getPageArrayString(origPageMode);
			String[] origTemplateIdPages = getPageArrayString(origTemplateId);
			String[] origToggleDurationPages = getPageArrayString(origToggleDuration);
			String[] origPicCodesPages = getPageArrayString(origPicCodes);
			String[] origColorCodesPages = getPageArrayString(origColorCodes);
			String[] origTextCodesPages = getPageArrayString(origTextCodes);

			boolean[] _msgIdx = getValidMessageIndex(getTokenArrayString(arg0)[8]);
			
			String[] PicCodePagesWithCorrectSize = new String[_msgIdx.length];
			for (int i = 0; i < _msgIdx.length; i++) {
				if (origPicCodesPages.length > i) {
					PicCodePagesWithCorrectSize[i] = origPicCodesPages[i];
				} else {
					PicCodePagesWithCorrectSize[i] = "";
				}
			}

			for (int i = 0; i < _msgIdx.length; i++) {
				if (_msgIdx[i]) {
					newPageMode = formulateData(origPagesModePages[i],
							newPageMode, getDefaultPageDelimiter());
					newTemplateId = formulateData(origTemplateIdPages[i],
							newTemplateId, getDefaultPageDelimiter());
					newToggleDuration = formulateData(
							origToggleDurationPages[i], newToggleDuration, getDefaultPageDelimiter());
					newPicCodes = formulateData(PicCodePagesWithCorrectSize[i],
							newPicCodes, getDefaultPageDelimiter());
					newColorCodes = formulateData(origColorCodesPages[i],
							newColorCodes, getDefaultPageDelimiter());
					newTextCodes = formulateData(origTextCodesPages[i],
							newTextCodes, getDefaultPageDelimiter());
				}
			}

			return formulateLine(newDisplayMode, newToggleMode,
					newMessagePriority, newPageMode, newTemplateId,
					newToggleDuration, newPicCodes, newColorCodes, newTextCodes);
		} catch (Exception e) {
			LOG.error("Error during revert of TIPSign.dropTravelTimePage(); ", e);// replace with log.error
			return null;
		}
	}
	
	/**
	 * Split by token
	 * @param arg0 Message
	 * @return Array of data
	 */
	public static String[] getTokenArrayString(String arg0){
		return arg0.split(Pattern.quote("^"));
	}
	
	/**
	 * Split by page
	 * @param arg0 Message
	 * @return Array of data
	 */
	public static String[] getPageArrayString(String arg0){
		return arg0.split(Pattern.quote("~"));
	}
	
	/**
	 * Split by line.
	 * @param arg0 Message
	 * @return Array of data
	 */
	public static String[] getLineArrayString(String arg0){
		return arg0.split(Pattern.quote("`"));
	}
	
	/**
	 * Checks for the valid message which doesn't contains travel time
	 * @param arg0 Message to be checked
	 * @return 
	 * 	Array boolean array which indicate corresponding pages containing travel time
	 * 	<br>True = not Contain Travel Time<br> False = Contain Travel Time 
	 * */
	public static boolean[] getValidMessageIndex(String arg0){
		boolean[] arg1 = null;
		
		try{
			String[] pageArrayString = getPageArrayString(arg0);
			arg1 = new boolean[pageArrayString.length];
			
			for(int xInd=0; xInd<pageArrayString.length; xInd++){
				if (!getPageArrayString(arg0)[xInd].contains(EST_TIME)){
					arg1[xInd] = true;
				}else{
					arg1[xInd] = false;
				}
			}	
			return arg1;
		}catch(Exception e){
			e.printStackTrace();//replace with log.error 
			return null;
		}
	}
	
	/**
	 * Fill in the data of each part of the message
	 * @param arg0 Messaage
	 * @param arg1 Message Part
	 * @param arg2 Pattern
	 * @return Formulated String
	 */
	public static String formulateData(String arg0, String arg1, String arg2){
		if (arg1==null || arg1.isEmpty()){
			arg1 = arg0;
		}else{
			arg1 = arg1 + arg2 + arg0;
		}
		return arg1;
	}
	
	/**
	 * Completes the restructuring of the message.
	 * @param arg0 Display Mode
	 * @param arg1 Toggel Mode
	 * @param arg2 Message Priority
	 * @param arg3 Page Mode
	 * @param arg4 Template
	 * @param arg5 Toggle Duration
	 * @param arg6 Pic Codes
	 * @param arg7 Color Codes
	 * @param arg8 Text Codes
	 * @return Final Message
	 */
	public static String formulateLine(String arg0, String arg1, String arg2, 
			String arg3, String arg4, String arg5, String arg6, String arg7, String arg8){
		return arg0 + "^" + arg1 + "^" + arg2 + "^" + arg3 + "^" + arg4 + "^" + 
				arg5 + "^" + arg6 + "^" + arg7 + "^" + arg8;
	}
	
	// Added by Tian He,
	// To test TIPSign.setCommandListNoDelay Function to remove travel time
	public static void main(String[] args) throws TEMException{

		new TEMPpty(args[0]);
		TIPSign tipSign = new TIPSign("tatip_123456");

		String input1  = "1^1^1^0~0^601~602^2~2^~^666666666666666`7777777777`777777777777777777`77777777777777777~33333333333333333333`77777777777777777722`77770777077777777722`77777777777777777722^29 Oct 5pm-10pm`Orchard Rd`closed from Scotts`Rd to Bideford Rd~Est Time to:    Mins`Eunos             12`Tamp Ave 5        15`Airport           23";
		String input2  = "2^0^1^0~0^610~604^5~5^1201`1211`1624~-1^000000000077777777`000000000077777777~7777777777`7777777`7777777`77777777^          KPE(TPE)`          MCE(AYE)~Est Time to:`Massive`Jam aft`Clementi";
		String input3  = "2^0^1^0^607^5^1446`1412`1604^000000000777777777^         Balestier";
		String input4  = "1^0^1^0^602^2^^33333333333333333333`77707707777777777772`77777777777777777766`77770770777777777722^Est Time to:    Mins`AMK Av 1           8`SLE               12`Wlds Av 2         20";
		String input5  = "1^0^1^0^602^2^^33333333333333333333`77777777777777777772`77777777777777777722`77077777777777777722^Est Time to:    Mins`Cairnhill          7`AYE               10`Bn Vista          14";
		String input6  = "1^0^1^0^602^2^^33333333333333333333`77777777777777777772`77770770777777777722`^Est Time to:    Mins`Lentor             6`Wlds Av 2         11`";
		String input7  = "1^0^1^0^602^2^^33333333333333333333`77707707777777777772`77777777777777777766`77770770777777777722^Est Time to:    Mins`AMK Av 1           8`SLE               12`Wlds Av 2         21";
		String input8  = "1^0^1^0^602^2^^33333333333333333333`77777777777777777772`77777777777777777722`77770770777777777722^Est Time to:    Mins`SLE                9`Lentor            12`Wlds Av 2         19";
		String input9  = "1^0^1^0^602^2^^33333333333333333333`77777777777777777772``^Est Time to:    Mins`Airport            4``";
		String input10 = "1^0^1^0^602^2^^33333333333333333333`77777777777777777776`77770770777777777722`^Est Time to:    Mins`Lentor             8`Wlds Av 2         15`";
		String input11 = "1^0^1^0^602^2^^33333333333333333333`77777777777777777766`77777777777777777766`77077777777777777766^Est Time to:    Mins`Cairnhill         12`AYE               15`Bn Vista          21";
		String input12 = "1^0^1^0^602^2^^33333333333333333333`77777777777777777766`77777777777777777722`77770770777777777766^Est Time to:    Mins`SLE               10`Lentor            12`Wlds Av 2         20";
		String input13 = "1^0^1^0^602^2^^33333333333333333333`77777777777777777772`77777777777777777722`77077777777777777722^Est Time to:    Mins`Cairnhill          7`AYE               10`Bn Vista          13";
		String input14 = "1^0^1^0^602^2^^33333333333333333333`77077777777777777722``^Est Time to:    Mins`Bn Vista          12``";
		String input15 = "1^0^1^0^602^2^^33333333333333333333`77707707777777777772`77777777777777777772`77770770777777777722^Est Time to:    Mins`AMK Av 1           6`SLE                8`Wlds Av 2         15";
		String input16 = "1^0^1^0^602^2^^33333333333333333333`77777777777777777776`77770770777777777766`^Est Time to:    Mins`Lentor             9`Wlds Av 2         17`";
		String input17 = "1^0^1^0^602^2^^33333333333333333333`77777777777777777772`77777777777777777772`77770770777777777722^Est Time to:    Mins`SLE                7`Lentor             9`Wlds Av 2         14";
		String input18 = "1^0^1^0^602^2^^33333333333333333333`77077777777777777722`77770707777777777722`^Est Time to:    Mins`Bn Vista          15`Tuas W Dr         29`";
		String input19 = "1^0^1^0^602^2^^33333333333333333333`70777777777777777722`77777077777777777722`77777777777777777722^Est Time to:    Mins`M Parade          14`Xilin Ave         19`Airport           22";
		String input20 = "1^0^1^0^602^2^^33333333333333333333`77077777777777777722`77770707777777777722`^Est Time to:    Mins`Bn Vista          12`Tuas W Dr         25`";
		
		String expect1  = "1^1^0^0^600^2^^^";
		String expect2  = "2^0^1^0^610^5^1201`1211`1624^000000000077777777`000000000077777777^          KPE(TPE)`          MCE(AYE)";
		String expect3  = "2^0^1^0^607^5^1446`1412`1604^000000000777777777^         Balestier";
		String expect4  = "1^1^0^0^600^2^^^";
		String expect5  = "1^1^0^0^600^2^^^";
		String expect6  = "1^1^0^0^600^2^^^";
		String expect7  = "1^1^0^0^600^2^^^";
		String expect8  = "1^1^0^0^600^2^^^";
		String expect9  = "1^1^0^0^600^2^^^";
		String expect10 = "1^1^0^0^600^2^^^";
		String expect11 = "1^1^0^0^600^2^^^";
		String expect12 = "1^1^0^0^600^2^^^";
		String expect13 = "1^1^0^0^600^2^^^";
		String expect14 = "1^1^0^0^600^2^^^";
		String expect15 = "1^1^0^0^600^2^^^";
		String expect16 = "1^1^0^0^600^2^^^";
		String expect17 = "1^1^0^0^600^2^^^";
		String expect18 = "1^1^0^0^600^2^^^";
		String expect19 = "1^1^0^0^600^2^^^";
		String expect20 = "1^1^0^0^600^2^^^";
		
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input1 );
		String output1  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input2 );
		String output2  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input3 );
		String output3  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input4 );
		String output4  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input5 );
		String output5  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input6 );
		String output6  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input7 );
		String output7  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input8 );
		String output8  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input9 );
		String output9  = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input10);
		String output10 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input11);
		String output11 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input12);
		String output12 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input13);
		String output13 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input14);
		String output14 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input15);
		String output15 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input16);
		String output16 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input17);
		String output17 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input18);
		String output18 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input19);
		String output19 = tipSign.getCommandListNoDelay();
		tipSign = new TIPSign("tatip_123456");
		tipSign.setCommandListNoDelay(input20);
		String output20 = tipSign.getCommandListNoDelay();
		
		if(!output1 .equals(expect1 )) LOG.info("Testing for Case 1  failed!!!!");
		else LOG.info("Testing for Case 1  passed!!!!");
		if(!output2 .equals(expect2 )) LOG.info("Testing for Case 2  failed!!!!");
		else LOG.info("Testing for Case 2  passed!!!!");
		if(!output3 .equals(expect3 )) LOG.info("Testing for Case 3  failed!!!!");
		else LOG.info("Testing for Case 3  passed!!!!");
		if(!output4 .equals(expect4 )) LOG.info("Testing for Case 4  failed!!!!");
		else LOG.info("Testing for Case 4  passed!!!!");
		if(!output5 .equals(expect5 )) LOG.info("Testing for Case 5  failed!!!!");
		else LOG.info("Testing for Case 5  passed!!!!");
		if(!output6 .equals(expect6 )) LOG.info("Testing for Case 6  failed!!!!");
		else LOG.info("Testing for Case 6  passed!!!!");
		if(!output7 .equals(expect7 )) LOG.info("Testing for Case 7  failed!!!!");
		else LOG.info("Testing for Case 7  passed!!!!");
		if(!output8 .equals(expect8 )) LOG.info("Testing for Case 8  failed!!!!");
		else LOG.info("Testing for Case 8  passed!!!!");
		if(!output9 .equals(expect9 )) LOG.info("Testing for Case 9  failed!!!!");
		else LOG.info("Testing for Case 9  passed!!!!");
		if(!output10.equals(expect10)) LOG.info("Testing for Case 10 failed!!!!");
		else LOG.info("Testing for Case 10 passed!!!!");
		if(!output11.equals(expect11)) LOG.info("Testing for Case 11 failed!!!!");
		else LOG.info("Testing for Case 11 passed!!!!");
		if(!output12.equals(expect12)) LOG.info("Testing for Case 12 failed!!!!");
		else LOG.info("Testing for Case 12 passed!!!!");
		if(!output13.equals(expect13)) LOG.info("Testing for Case 13 failed!!!!");
		else LOG.info("Testing for Case 13 passed!!!!");
		if(!output14.equals(expect14)) LOG.info("Testing for Case 14 failed!!!!");
		else LOG.info("Testing for Case 14 passed!!!!");
		if(!output15.equals(expect15)) LOG.info("Testing for Case 15 failed!!!!");
		else LOG.info("Testing for Case 15 passed!!!!");
		if(!output16.equals(expect16)) LOG.info("Testing for Case 16 failed!!!!");
		else LOG.info("Testing for Case 16 passed!!!!");
		if(!output17.equals(expect17)) LOG.info("Testing for Case 17 failed!!!!");
		else LOG.info("Testing for Case 17 passed!!!!");
		if(!output18.equals(expect18)) LOG.info("Testing for Case 18 failed!!!!");
		else LOG.info("Testing for Case 18 passed!!!!");
		if(!output19.equals(expect19)) LOG.info("Testing for Case 19 failed!!!!");
		else LOG.info("Testing for Case 19 passed!!!!");
		if(!output20.equals(expect20)) LOG.info("Testing for Case 20 failed!!!!");
		else LOG.info("Testing for Case 20 passed!!!!");
	}
	
	
}
