package itransport.oim.oie.intf.ea;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Vector;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;

/**
 * <p>
 * Title: EAVMSMsgHandling
 * </p>
 * <p>
 * Description: EA VMS Handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015
 * </p>
 * <p>
 * Company: SopraSteria
 * </p>
 * 
 * @version 1.0, 10 Jun 2003
 * 
 * History
 * 
 * 	   ID			     Date								Remarks
 * 	  0001	  		16 April 2015	   Added condition to include spaces when empty 
 * 										text/color line detected
 */

import itransport.CVMS_Status;
import itransport.CVMS_StatusHelper;
import itransport.EAVMS_Page;
import itransport.FgVmsBitmap;
import itransport.PGSVMS_Page;
import itransport.RVMS_Status;
import itransport.RVMS_StatusHelper;
import itransport.T_CVMS;
import itransport.T_RVMS;
import itransport.T_VMS1;
import itransport.T_VMS2;
import itransport.VMS1_Status;
import itransport.VMS1_StatusHelper;
import itransport.VMS2_Status;
import itransport.VMS2_StatusHelper;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.Utilities;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.oim.oie.vms.VMSTemplate;
import itransport.oim.oie.vms.VmsHandling;
import itransportEA.LineTextData;
import itransportEA.VMSMsgData;

public class EAVMSMsgHandling {
	private static Logger log = Logger.getLogger(PPHandling.class);

	/**
	 * Convert from Remote control to string * Format for PP display_mode ^ toggle
	 * mode ^ flash mode (page mode, flashing, non-flashing, scroll)(for each page)
	 * ^ template id (for each page)^ ^ picto id (for each page) ^ color code (for
	 * each page) ^ text line (for each page)
	 * 
	 * @param ctrlDetail
	 * @return
	 */

	public static String changeFromPGSFormat(itransportEA.RemoteCtrlData ctrlDetail) {
		log.debug("PPHandling.changeFromPGSFormat() Start");
		log.debug("PPHandling.changeFromPGSFormat() ctrlDetail = " + ctrlDetail.toString());
		String ret = "";
		if (ctrlDetail.cmdCode.equals("DISP_TXT_MSG")) {
			itransportEA.PGSMsgPageData data = itransportEA.PGSMsgPageDataHelper.extract(ctrlDetail.cmdvalue);

			ArrayList<String> strList = new ArrayList<String>();
			strList.add("" + data.messageMode);
			strList.add("" + data.displayMode);
			strList.add("" + data.toggleTime);
			strList.add("" + data.scrollingTime);
			strList.add(data.schedule ? "T" : "F");
			strList.add("" + (data.startDateTime / 1000));
			strList.add("" + (data.endDateTime / 1000));
			strList.add(""); // Template id will be added later

			String picCode = "";
			for (int i = 0; i < data.pgsPageSeq.length - 1; ++i) {
				picCode += GlobalVars.getPageDelimiter();
			}
			strList.add(picCode);

			ArrayList<String> colorList = new ArrayList<String>();
			ArrayList<String> textList = new ArrayList<String>();
			ArrayList<String> templateList = new ArrayList<String>();
			for (int i = 0; i < data.pgsPageSeq.length; ++i) {
				ArrayList<String> colorPerLineList = new ArrayList<String>();
				ArrayList<String> textPerLineList = new ArrayList<String>();
				for (int j = 0; j < data.pgsPageSeq[i].lineSeq.length; ++j) {
					String textMsg = data.pgsPageSeq[i].lineSeq[j].textMsg;
					textPerLineList.add(textMsg);

					String colorMsg = data.pgsPageSeq[i].lineSeq[j].colorMsg;
					if (!colorMsg.isEmpty()) {
						colorPerLineList.add(Utilities.fill(colorMsg.charAt(0), textMsg.length()));
					} else {
						colorPerLineList.add("");
					}
				}
				colorList.add(Utilities.join(colorPerLineList, GlobalVars.getLineDelimiter()));
				textList.add(Utilities.join(textPerLineList, GlobalVars.getLineDelimiter()));
				if (data.pgsPageSeq[i].lineSeq.length == 6)
					templateList.add("10001"); // VMS1
				else if (data.pgsPageSeq[i].lineSeq.length == 3)
					templateList.add("10002"); // VMS2
				else
					templateList.add("");
			}
			strList.add(Utilities.join(colorList, GlobalVars.getPageDelimiter()));
			strList.add(Utilities.join(textList, GlobalVars.getPageDelimiter()));

			strList.set(7, Utilities.join(templateList, GlobalVars.getPageDelimiter()));

			ret = Utilities.join(strList, GlobalVars.getTokenDelimiter());
		} else if (ctrlDetail.cmdCode.equals("SET_DIM_LVL")) {
			itransportEA.DimLvl data = itransportEA.DimLvlHelper.extract(ctrlDetail.cmdvalue);
			ret = "" + data.dimMode + GlobalVars.getTokenDelimiter() + data.dimLevel;
		}

		log.debug("PPHandling.changeFromPGSFormat() End; cmdCode = " + ctrlDetail.cmdCode + "; ret = " + ret);
		return ret;
	}

	public static String changeFromEAFormat(itransportEA.RemoteCtrlData ctrlDetail) {

		log.debug("PPHandling.changeFromEAFormat() Start");
		log.debug("PPHandling.changeFromEAFormat() ctrlDetail =" + ctrlDetail.toString());
		String ret = "";

		try {

			if (ctrlDetail.cmdCode.equals("DISP_TXT_MSG")) {
				itransportEA.EAMsgPageData data = itransportEA.EAMsgPageDataHelper.extract(ctrlDetail.cmdvalue);

				ArrayList<String> strList = new ArrayList<String>();
				// display mode
				strList.add("" + data.displayMode);
				// toggle mode
				strList.add("" + data.toggleMode);

				ArrayList<String> flashList = new ArrayList<String>();
				for (int i = 0; i < data.eaPageDatSeq.length; ++i) {
					flashList.add("" + data.eaPageDatSeq[i].pageMode);
				}

				// flash list
				strList.add(Utilities.join(flashList, GlobalVars.getPageDelimiter()));

				// template id
				ArrayList<String> templateList = new ArrayList<String>();
				for (int i = 0; i < data.eaPageDatSeq.length; ++i) {
					templateList.add("" + data.eaPageDatSeq[i].templateID);
				}
				strList.add(Utilities.join(templateList, GlobalVars.getPageDelimiter()));

				// piccode
				ArrayList<String> picCodeList = new ArrayList<String>();
				for (int i = 0; i < data.eaPageDatSeq.length; ++i) {
					ArrayList<String> picCodePerLineList = new ArrayList<String>();
					for (int j = 0; j < data.eaPageDatSeq[i].pictoID.length; ++j) {
						picCodePerLineList.add("" + data.eaPageDatSeq[i].pictoID[j]);
					}
					picCodeList.add(Utilities.join(picCodePerLineList, GlobalVars.getLineDelimiter()));
				}
				strList.add(Utilities.join(picCodeList, GlobalVars.getPageDelimiter()));

				// color code
				ArrayList<String> colorCodeList = new ArrayList<String>();
				for (int i = 0; i < data.eaPageDatSeq.length; ++i) {
					ArrayList<String> colorCodePerLineList = new ArrayList<String>();
					for (int j = 0; j < data.eaPageDatSeq[i].lineSeq.length; ++j) {
						colorCodePerLineList.add(data.eaPageDatSeq[i].lineSeq[j].colorMsg);
					}
					colorCodeList.add(Utilities.join(colorCodePerLineList, GlobalVars.getLineDelimiter()));
				}
				strList.add(Utilities.join(colorCodeList, GlobalVars.getPageDelimiter()));

				// text
				ArrayList<String> textLineList = new ArrayList<String>();
				for (int i = 0; i < data.eaPageDatSeq.length; ++i) {
					ArrayList<String> textPerLineList = new ArrayList<String>();
					for (int j = 0; j < data.eaPageDatSeq[i].lineSeq.length; ++j) {
						textPerLineList.add(data.eaPageDatSeq[i].lineSeq[j].textMsg);
					}
					textLineList.add(Utilities.join(textPerLineList, GlobalVars.getLineDelimiter()));
				}
				strList.add(Utilities.join(textLineList, GlobalVars.getPageDelimiter()));

				ret = Utilities.join(strList, GlobalVars.getTokenDelimiter());
			} else if (ctrlDetail.cmdCode.equals("SET_DIM_LVL")) {
				itransportEA.DimLvl data = itransportEA.DimLvlHelper.extract(ctrlDetail.cmdvalue);
				ret = "" + data.dimMode + GlobalVars.getTokenDelimiter() + data.dimLevel;
			}

			log.debug("PPHandling.changeFromEAFormat() End; cmdCode = " + ctrlDetail.cmdCode + "; ret = " + ret);
		} catch (Exception e) {
			log.error("PPHandling.changeFromEAFormat", e);
		}
		return ret;
	}

	/**
	 * Format for PP display_mode ^ toggle mode ^ flash mode (page mode, flashing,
	 * non-flashing, scroll)(for each page) ^ template id (for each page)^ ^ picto
	 * id (for each page) ^ color code (for each page) ^ text line (for each page)
	 * 
	 * @param cmd
	 * @return
	 * @throws Exception
	 */

	public static itransportEA.EAMsgPageData convertCmdToEAMsg(String cmd) throws Exception {
		itransportEA.EAMsgPageData data = new itransportEA.EAMsgPageData();
		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 7) {
			throw new Exception("Cmd format is invalid: " + cmd);
		} else {
			// Extract display mode
			String displayMode = strList[0];

			// Extract toggle mode
			String toggleMode = strList[1];

			// Extract flash codes
			String flashCodes = strList[2];
			String[] flashList = flashCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract template ids
			String templateCodes = strList[3];
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			String picCodes = strList[4];
			String[] picList = picCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract color codes
			String colorCodes = strList[5];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[6];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			int noOfPage = templateList.length;
			if ((noOfPage != flashList.length) || (noOfPage != picList.length) || (noOfPage != colorList.length)
					|| (noOfPage != textList.length)) {
				throw new Exception("Cmd format invalid. Number of pages do not match: " + cmd + "\n template = "
						+ templateList.length + "\n\tflash = " + flashList.length + "\n\tpic = " + picList.length
						+ "\n\tcolor = " + colorList.length + "\n\ttext = " + textList.length);
			}
			itransportEA.EAPageData[] eaPageStruct = new itransportEA.EAPageData[noOfPage];

			for (int i = 0; i < noOfPage; ++i) {
				itransportEA.EAPageData page = new itransportEA.EAPageData();
				page.templateID = Short.valueOf(templateList[i]);
				page.pageMode = Byte.valueOf(flashList[i]);

				// to make sure that we do not send pictoId or any line text for blank message
				VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page.templateID);

				if (template == null) {
					log.warn("TemplateID not found in VMS_TEMPLATE_CONFIG=" + page.templateID);
					return null;
				}

				String[] pictoIDs = picList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);

				ArrayList<Short> shPictoIDs = new ArrayList<Short>();
				for (int j = 0; j < pictoIDs.length; ++j) {
					if (!pictoIDs[j].equals(""))
						shPictoIDs.add(Short.valueOf(pictoIDs[j]));
				}

				if (template.no_pic_id < shPictoIDs.size()) {
					throw new Exception("Cmd format invalid." + "\n\tNumber of PictoIDs in the command ("
							+ shPictoIDs.size() + ") is larger than the one specified in the template ("
							+ template.no_pic_id + ")" + "\n\tCmd:\"" + cmd + "\"\n\tCmd PictoIDs:" + picCodes + "\"");
				}
				page.pictoID = new short[shPictoIDs.size()];
				for (int j = 0; j < shPictoIDs.size(); ++j)
					page.pictoID[j] = shPictoIDs.get(j);

				String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				ArrayList<String> shTexts = new ArrayList<String>();

				// 0001: Modified to add space whenever there is an empty text line
				for (int j = 0; j < texts.length; ++j) {
					if (!texts[j].equals("")) {
						shTexts.add(texts[j]);
					} else if (texts[j].equals("")) {
						if (template.no_line_text > 0) {
							shTexts.add("     ");
						}
					}
				}
				texts = shTexts.toArray(new String[0]);

				String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				ArrayList<String> shColors = new ArrayList<String>();

				// 0001: Modified to add space whenever there is an empty color line
				for (int j = 0; j < colors.length; ++j) {
					if (!colors[j].equals("")) {
						shColors.add(colors[j]);
					} else if (colors[j].equals("")) {
						if (template.no_line_text > 0) {
							shColors.add("77777");
						}
					}
				}
				colors = shColors.toArray(new String[0]);

				if (texts.length != colors.length) {
					throw new Exception("Cmd format invalid." + "\n\tNumber of text lines (" + texts.length
							+ ") and colors(" + colors.length + ") do not match" + "\n\tCmd:\"" + cmd
							+ "\"\n\tCmd texts:" + texts[i] + "\"\n\tCmd colors:" + colors[i] + "\"");
				}

				if (template.no_line_text < texts.length) {
					throw new Exception("Cmd format invalid." + "\n\tNumber of Lines in the command (" + texts.length
							+ ") is larger than the one specified in the template (" + template.no_line_text + ")"
							+ "\n\tCmd:\"" + cmd + "\"\n\tCmd texts:\"" + texts[i] + "\"");
				}
				itransportEA.LineTextData[] lines = new itransportEA.LineTextData[texts.length];
				for (int k = 0; k < texts.length; ++k) {
					lines[k] = new itransportEA.LineTextData(colors[k], texts[k]);
				}

				page.lineSeq = lines;
				page.graphicContents = new byte[0];
				eaPageStruct[i] = page;
			}

			data.displayMode = Byte.valueOf(displayMode);
			data.toggleMode = Byte.valueOf(toggleMode);
			data.eaPageDatSeq = eaPageStruct;
			return data;
		}

	}

	public static itransportEA.EAMsgPageData convertCmdToEAMsgForDefaultMsg(String cmd) throws Exception {
		itransportEA.EAMsgPageData data = new itransportEA.EAMsgPageData();
		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 9) {
			throw new Exception("Cmd format is invalid: " + cmd);
		} else {
			// Extract dim mode
			// String dimMode = strList[0];

			// Extract dim level
			// String dimLevel = strList[1];

			// Extract display mode
			String displayMode = strList[2];

			// Extract toggle mode
			String toggleMode = strList[3];

			// Extract flash codes
			String flashCodes = strList[4];
			String[] flashList = flashCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract template ids
			String templateCodes = strList[5];
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			String picCodes = strList[6];
			String[] picList = picCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract color codes
			String colorCodes = strList[7];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[8];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			int noOfPage = templateList.length;
			if ((noOfPage != flashList.length) || (noOfPage != picList.length) || (noOfPage != colorList.length)
					|| (noOfPage != textList.length)) {
				throw new Exception("Cmd format invalid. Number of pages do not match: " + cmd + "\n template = "
						+ templateList.length + "\n flash = " + flashList.length + "\n pic = " + picList.length
						+ "\n color = " + colorList.length + "\n text = " + textList.length);
			}
			itransportEA.EAPageData[] eaPageStruct = new itransportEA.EAPageData[noOfPage];

			for (int i = 0; i < noOfPage; ++i) {
				itransportEA.EAPageData page = new itransportEA.EAPageData();
				page.templateID = Short.valueOf(templateList[i]);
				page.pageMode = Byte.valueOf(flashList[i]);

				String[] pictoIDs = picList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				ArrayList<Short> shPictoIDs = new ArrayList<Short>();
				for (int j = 0; j < pictoIDs.length; ++j) {
					if (!pictoIDs[j].equals(""))
						shPictoIDs.add(Short.valueOf(pictoIDs[j]));
				}
				page.pictoID = new short[shPictoIDs.size()];
				for (int j = 0; j < shPictoIDs.size(); ++j)
					page.pictoID[j] = shPictoIDs.get(j);

				String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				if (texts.length != colors.length)
					throw new Exception("Cmd format invalid. Number of text lines and colors do not match: " + cmd);

				itransportEA.LineTextData[] lines = new itransportEA.LineTextData[texts.length];
				for (int k = 0; k < lines.length; ++k) {
					lines[k] = new itransportEA.LineTextData(colors[k], texts[k]);
				}

				page.lineSeq = lines;
				page.graphicContents = new byte[0];
				eaPageStruct[i] = page;
			}

			data.displayMode = Byte.valueOf(displayMode);
			data.toggleMode = Byte.valueOf(toggleMode);
			data.eaPageDatSeq = eaPageStruct;
			return data;
		}

	}

	public static itransportEA.PGSMsgPageData convertCmdToPGSMsgForDefaultMsg(String cmd) throws Exception {
		itransportEA.PGSMsgPageData data = new itransportEA.PGSMsgPageData();

		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 13) {
			throw new Exception("IP cmd format is invalid: " + cmd);
		} else {
			// Extract dim mode
			// String dimMode = strList[0];

			// Extract dim level
			// String dimLevel = strList[1];

			// Extract message mode
			String messageMode = strList[2];

			// Extract display mode
			String displayMode = strList[3];

			// Extract toggle time
			String toggleTime = strList[4];

			// Extract scroll time
			String scrollTime = strList[5];

			// Extract schedule
			String schedule = strList[6];

			// Extract start time
			String startTime = strList[7];

			// Extract end time
			String endTime = strList[8];

			// Extract template ids
			String templateCodes = strList[9]; // 10001 for VMS1, 10002 for VMS2
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			// String picCodes = strList[10]; // should be blank

			// Extract color codes
			String colorCodes = strList[11];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[12];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			int noOfPage = templateList.length;
			if ((noOfPage != colorList.length) || (noOfPage != textList.length)) {
				throw new Exception("Cmd format invalid. Number of pages do not match: " + cmd + "\n template = "
						+ templateList.length + "\n color = " + colorList.length + "\n text = " + textList.length);
			}
			itransportEA.PGSPageData[] pgsPageStruct = new itransportEA.PGSPageData[noOfPage];

			for (int i = 0; i < noOfPage; ++i) {
				itransportEA.PGSPageData page = new itransportEA.PGSPageData();
				String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				if (texts.length != colors.length)
					throw new Exception("Cmd format invalid. Number of text lines and colors do not match: " + cmd);

				itransportEA.LineTextData[] lines = new itransportEA.LineTextData[texts.length];
				for (int k = 0; k < lines.length; ++k) {
					if (colors[k].length() > 0)
						colors[k] = colors[k].substring(0, 1); // Take first character only
					lines[k] = new itransportEA.LineTextData(colors[k], texts[k]);
				}

				page.lineSeq = lines;
				pgsPageStruct[i] = page;
			}

			data.messageMode = Byte.valueOf(messageMode);
			data.displayMode = Byte.valueOf(displayMode);
			data.toggleTime = Short.valueOf(toggleTime);
			data.scrollingTime = Short.valueOf(scrollTime);
			data.schedule = schedule.equals("T");
			data.startDateTime = Long.valueOf(startTime) * 1000;
			data.endDateTime = Long.valueOf(endTime) * 1000;
			data.pgsPageSeq = pgsPageStruct;

			log.debug(data.toString());

			return data;
		}
	}

	public static itransportEA.PGSMsgPageData convertCmdToPGSMsg(String cmd) throws Exception {
		itransportEA.PGSMsgPageData data = new itransportEA.PGSMsgPageData();

		String[] strList = cmd.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 11) {
			throw new Exception("IP cmd format is invalid: " + cmd);
		} else {
			// Extract message mode
			String messageMode = strList[0];

			// Extract display mode
			String displayMode = strList[1];

			// Extract toggle time
			String toggleTime = strList[2];

			// Extract scroll time
			String scrollTime = strList[3];

			// Extract schedule
			String schedule = strList[4];

			// Extract start time
			String startTime = strList[5];

			// Extract end time
			String endTime = strList[6];

			// Extract template ids
			String templateCodes = strList[7]; // 10001 for VMS1, 10002 for VMS2
			String[] templateList = templateCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract pic codes
			// String picCodes = strList[8]; // should be blank

			// Extract color codes
			String colorCodes = strList[9];
			String[] colorList = colorCodes.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			// Extract text lines
			String textLines = strList[10];
			String[] textList = textLines.split(Pattern.quote(GlobalVars.getPageDelimiter()), -1);

			int noOfPage = templateList.length;
			if ((noOfPage != colorList.length) || (noOfPage != textList.length)) {
				throw new Exception("Cmd format invalid. Number of pages do not match: " + cmd + "\n template = "
						+ templateList.length + "\n color = " + colorList.length + "\n text = " + textList.length);
			}
			itransportEA.PGSPageData[] pgsPageStruct = new itransportEA.PGSPageData[noOfPage];

			for (int i = 0; i < noOfPage; ++i) {
				itransportEA.PGSPageData page = new itransportEA.PGSPageData();
				String[] texts = textList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				String[] colors = colorList[i].split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
				if (texts.length != colors.length)
					throw new Exception("Cmd format invalid. Number of text lines and colors do not match: " + cmd);

				itransportEA.LineTextData[] lines = new itransportEA.LineTextData[texts.length];
				for (int k = 0; k < lines.length; ++k) {
					if (colors[k].length() > 0)
						colors[k] = colors[k].substring(0, 1); // Take first character only
					lines[k] = new itransportEA.LineTextData(colors[k], texts[k]);
				}

				page.lineSeq = lines;
				pgsPageStruct[i] = page;
			}

			data.messageMode = Byte.valueOf(messageMode);
			data.displayMode = Byte.valueOf(displayMode);
			data.toggleTime = Short.valueOf(toggleTime);
			data.scrollingTime = Short.valueOf(scrollTime);
			data.schedule = schedule.equals("T");
			data.startDateTime = Long.valueOf(startTime) * 1000;
			data.endDateTime = Long.valueOf(endTime) * 1000;
			data.pgsPageSeq = pgsPageStruct;

			log.debug(data.toString());

			return data;
		}
	}

	public static T_RVMS[] convertToRVMSLibraryList(itransportEA.VMSMsgData[] list) {
		T_RVMS[] vmsList = new T_RVMS[list.length];

		// Create brand new mapping HashMap for each CVMS library list
		HashMap<String, Integer> mapping = new HashMap<String, Integer>();

		for (int i = 0; i < list.length; i++) {
			itransportEA.VMSMsgData data = list[i];
			T_RVMS vms = convertToRVMSLibrary(data);

			// Generate uniquce sequence id based on code and category label
			vms.seq_No = generateSequenceId(mapping, vms.eac_code, vms.category_label);

			vmsList[i] = vms;
		}

		return vmsList;
	}

	public static T_RVMS convertToRVMSLibrary(itransportEA.VMSMsgData vms_msg_data) {
		T_RVMS vms = new T_RVMS();
		try {

			itransportEA.EAMsgPageData data = itransportEA.EAMsgPageDataHelper.extract(vms_msg_data.page);

			vms.category_label = vms_msg_data.categoryID;
			vms.eac_code = Integer.parseInt(vms_msg_data.corridorCode);
			vms.DisplayMode = data.displayMode;
			vms.ToggleMode = data.toggleMode;
			vms.Inhibition = vms_msg_data.inhibition;

			vms.Flashing = data.eaPageDatSeq[0].pageMode;
			vms.templateId = data.eaPageDatSeq[0].templateID;

			if (data.eaPageDatSeq[0].lineSeq.length > 0) {
				vms.Line1 = data.eaPageDatSeq[0].lineSeq[0].textMsg;
				vms.LineColor1 = data.eaPageDatSeq[0].lineSeq[0].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 1) {
				vms.Line2 = data.eaPageDatSeq[0].lineSeq[1].textMsg;
				vms.LineColor2 = data.eaPageDatSeq[0].lineSeq[1].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 2) {
				vms.Line3 = data.eaPageDatSeq[0].lineSeq[2].textMsg;
				vms.LineColor3 = data.eaPageDatSeq[0].lineSeq[2].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 3) {
				vms.Line4 = data.eaPageDatSeq[0].lineSeq[3].textMsg;
				vms.LineColor4 = data.eaPageDatSeq[0].lineSeq[3].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 4) {
				vms.Line5 = data.eaPageDatSeq[0].lineSeq[4].textMsg;
				vms.LineColor5 = data.eaPageDatSeq[0].lineSeq[4].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 5) {
				vms.Line6 = data.eaPageDatSeq[0].lineSeq[5].textMsg;
				vms.LineColor6 = data.eaPageDatSeq[0].lineSeq[5].colorMsg;
			}

			if (data.eaPageDatSeq[0].pictoID.length > 0)
				vms.PicCode1 = data.eaPageDatSeq[0].pictoID[0];

			if (data.eaPageDatSeq[0].pictoID.length > 1)
				vms.PicCode2 = data.eaPageDatSeq[0].pictoID[1];

			if (data.eaPageDatSeq[0].pictoID.length > 2)
				vms.PicCode3 = data.eaPageDatSeq[0].pictoID[2];

			if (data.eaPageDatSeq[0].pictoID.length > 3)
				vms.PicCode4 = data.eaPageDatSeq[0].pictoID[3];

			if (data.eaPageDatSeq[0].pictoID.length > 4)
				vms.PicCode5 = data.eaPageDatSeq[0].pictoID[4];

		} catch (Exception e) {
			log.warn("EAVMSMsgHandling.convertToVMSMsgData", e);
		}
		return vms;

	}

	public static T_CVMS[] convertToCVMSLibraryList(itransportEA.VMSMsgData[] list) {
		T_CVMS[] vmsList = new T_CVMS[list.length];

		// Create brand new mapping HashMap for each CVMS library list
		HashMap<String, Integer> mapping = new HashMap<String, Integer>();

		for (int i = 0; i < list.length; i++) {
			itransportEA.VMSMsgData data = list[i];
			T_CVMS vms = convertToCVMSLibrary(data);

			// Generate uniquce sequence id based on code and category label
			vms.seq_No = generateSequenceId(mapping, vms.eac_code, vms.category_label);

			vmsList[i] = vms;
		}

		return vmsList;
	}

	public static T_CVMS convertToCVMSLibrary(itransportEA.VMSMsgData vms_msg_data) {
		T_CVMS vms = new T_CVMS();
		try {

			itransportEA.EAMsgPageData data = itransportEA.EAMsgPageDataHelper.extract(vms_msg_data.page);

			vms.category_label = vms_msg_data.categoryID;
			vms.eac_code = Integer.parseInt(vms_msg_data.corridorCode);
			vms.DisplayMode = data.displayMode;
			vms.ToggleMode = data.toggleMode;
			vms.Inhibition = vms_msg_data.inhibition;

			vms.Flashing = data.eaPageDatSeq[0].pageMode;
			vms.templateId = data.eaPageDatSeq[0].templateID;

			if (data.eaPageDatSeq[0].lineSeq.length > 0) {
				vms.Line1 = data.eaPageDatSeq[0].lineSeq[0].textMsg;
				vms.LineColor1 = data.eaPageDatSeq[0].lineSeq[0].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 1) {
				vms.Line2 = data.eaPageDatSeq[0].lineSeq[1].textMsg;
				vms.LineColor2 = data.eaPageDatSeq[0].lineSeq[1].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 2) {
				vms.Line3 = data.eaPageDatSeq[0].lineSeq[2].textMsg;
				vms.LineColor3 = data.eaPageDatSeq[0].lineSeq[2].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 3) {
				vms.Line4 = data.eaPageDatSeq[0].lineSeq[3].textMsg;
				vms.LineColor4 = data.eaPageDatSeq[0].lineSeq[3].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 4) {
				vms.Line5 = data.eaPageDatSeq[0].lineSeq[4].textMsg;
				vms.LineColor5 = data.eaPageDatSeq[0].lineSeq[4].colorMsg;
			}

			if (data.eaPageDatSeq[0].lineSeq.length > 5) {
				vms.Line6 = data.eaPageDatSeq[0].lineSeq[5].textMsg;
				vms.LineColor6 = data.eaPageDatSeq[0].lineSeq[5].colorMsg;
			}

			if (data.eaPageDatSeq[0].pictoID.length > 0)
				vms.PicCode1 = data.eaPageDatSeq[0].pictoID[0];

			if (data.eaPageDatSeq[0].pictoID.length > 1)
				vms.PicCode2 = data.eaPageDatSeq[0].pictoID[1];

			if (data.eaPageDatSeq[0].pictoID.length > 2)
				vms.PicCode3 = data.eaPageDatSeq[0].pictoID[2];

			if (data.eaPageDatSeq[0].pictoID.length > 3)
				vms.PicCode4 = data.eaPageDatSeq[0].pictoID[3];

			if (data.eaPageDatSeq[0].pictoID.length > 4)
				vms.PicCode5 = data.eaPageDatSeq[0].pictoID[4];

		} catch (Exception e) {
			log.warn("EAVMSMsgHandling.convertToVMSMsgData", e);
		}
		return vms;

	}

	public static T_VMS1[] convertToVMS1LibraryList(itransportEA.VMSMsgData[] list) {
		T_VMS1[] vmsList = new T_VMS1[list.length];

		// Create brand new mapping HashMap for each CVMS library list
		HashMap<String, Integer> mapping = new HashMap<String, Integer>();

		for (int i = 0; i < list.length; i++) {
			itransportEA.VMSMsgData data = list[i];
			T_VMS1 vms = convertToVMS1Library(data);

			// Generate uniquce sequence id based on code and category label
			vms.seq_No = generateSequenceId(mapping, vms.area_code, vms.category_label);

			vmsList[i] = vms;
		}

		return vmsList;
	}

	public static T_VMS1 convertToVMS1Library(itransportEA.VMSMsgData vms_msg_data) {
		T_VMS1 vms = new T_VMS1();
		try {

			vms.category_label = vms_msg_data.categoryID;
			vms.area_code = Integer.parseInt(vms_msg_data.corridorCode);
			vms.Inhibition = vms_msg_data.inhibition;

			itransportEA.PGSMsgPageData data = itransportEA.PGSMsgPageDataHelper.extract(vms_msg_data.page);

			if (data.pgsPageSeq[0].lineSeq.length > 0)
				vms.Line1 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[0].textMsg,
						data.pgsPageSeq[0].lineSeq[0].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 1)
				vms.Line2 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[1].textMsg,
						data.pgsPageSeq[0].lineSeq[1].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 2)
				vms.Line3 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[2].textMsg,
						data.pgsPageSeq[0].lineSeq[2].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 3)
				vms.Line4 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[3].textMsg,
						data.pgsPageSeq[0].lineSeq[3].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 4)
				vms.Line5 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[4].textMsg,
						data.pgsPageSeq[0].lineSeq[4].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 5)
				vms.Line6 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[5].textMsg,
						data.pgsPageSeq[0].lineSeq[5].colorMsg);

		} catch (Exception e) {
			log.warn("EAVMSMsgHandling.convertToVMSMsgData", e);
		}
		return vms;

	}

	public static T_VMS2[] convertToVMS2LibraryList(itransportEA.VMSMsgData[] list) {
		T_VMS2[] vmsList = new T_VMS2[list.length];

		// Create brand new mapping HashMap for each CVMS library list
		HashMap<String, Integer> mapping = new HashMap<String, Integer>();

		for (int i = 0; i < list.length; i++) {
			itransportEA.VMSMsgData data = list[i];
			T_VMS2 vms = convertToVMS2Library(data);

			// Generate uniquce sequence id based on code and category label
			vms.seq_No = generateSequenceId(mapping, vms.area_code, vms.category_label);

			vmsList[i] = vms;
		}

		return vmsList;
	}

	public static T_VMS2 convertToVMS2Library(itransportEA.VMSMsgData vms_msg_data) {
		T_VMS2 vms = new T_VMS2();
		try {

			vms.category_label = vms_msg_data.categoryID;
			vms.area_code = Integer.parseInt(vms_msg_data.corridorCode);
			vms.Inhibition = vms_msg_data.inhibition;

			itransportEA.PGSMsgPageData data = itransportEA.PGSMsgPageDataHelper.extract(vms_msg_data.page);

			if (data.pgsPageSeq[0].lineSeq.length > 0)
				vms.Line1 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[0].textMsg,
						data.pgsPageSeq[0].lineSeq[0].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 1)
				vms.Line2 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[1].textMsg,
						data.pgsPageSeq[0].lineSeq[1].colorMsg);

			if (data.pgsPageSeq[0].lineSeq.length > 2)
				vms.Line3 = encodePgsStatus(data.pgsPageSeq[0].lineSeq[2].textMsg,
						data.pgsPageSeq[0].lineSeq[2].colorMsg);

		} catch (Exception e) {
			log.warn("EAVMSMsgHandling.convertToVMSMsgData", e);
		}
		return vms;

	}

	public static String encodePgsStatus(String textMsg, String colorMsg) throws Exception {
		if (colorMsg.length() > 1)
			throw new Exception("Pgs VMS status's color message length is greater than 1");
		return "^C" + colorMsg + textMsg;
	}

	public static itransportEA.VMSMsgData convertToVMSMsgData(T_CVMS cvms) {

		itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();
		vms_msg_data.categoryID = (short) cvms.category_label;
		vms_msg_data.corridorCode = String.valueOf(cvms.eac_code);
		vms_msg_data.equipType = EquipmentClassifier.EA_EQT_TYPE_CVMS;
		vms_msg_data.inhibition = (byte) cvms.Inhibition;
		vms_msg_data.lastUpdateTime = Calendar.getInstance().getTimeInMillis();

		itransportEA.EAMsgPageData data = new itransportEA.EAMsgPageData();

		itransportEA.EAPageData page_data = new itransportEA.EAPageData();

		page_data.templateID = (short) cvms.templateId;
		page_data.pageMode = (byte) cvms.Flashing;

		VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page_data.templateID);

		if (template == null) {
			log.error("EAVMSMsgHandling.convertToVMSMsgData() TemplateID not found in VMS_TEMPLATE_CONFIG="
					+ page_data.templateID);
			return null;
		}

		log.debug("EAVMSMsgHandling.convertToVMSMsgData() template=" + template.toString());

		itransportEA.LineTextData[] line_text_seq = new itransportEA.LineTextData[template.no_line_text];

		if (template.no_line_text > 0) {
			itransportEA.LineTextData line_text_data1 = new itransportEA.LineTextData();
			line_text_data1.textMsg = cvms.Line1;
			line_text_data1.colorMsg = cvms.LineColor1;
			line_text_seq[0] = line_text_data1;
		}

		if (template.no_line_text > 1) {
			itransportEA.LineTextData line_text_data2 = new itransportEA.LineTextData();
			line_text_data2.textMsg = cvms.Line2;
			line_text_data2.colorMsg = cvms.LineColor2;
			line_text_seq[1] = line_text_data2;
		}

		if (template.no_line_text > 2) {
			itransportEA.LineTextData line_text_data3 = new itransportEA.LineTextData();
			line_text_data3.textMsg = cvms.Line3;
			line_text_data3.colorMsg = cvms.LineColor3;
			line_text_seq[2] = line_text_data3;
		}

		if (template.no_line_text > 3) {
			itransportEA.LineTextData line_text_data4 = new itransportEA.LineTextData();
			line_text_data4.textMsg = cvms.Line4;
			line_text_data4.colorMsg = cvms.LineColor4;
			line_text_seq[3] = line_text_data4;
		}

		if (template.no_line_text > 4) {
			itransportEA.LineTextData line_text_data5 = new itransportEA.LineTextData();
			line_text_data5.textMsg = cvms.Line5;
			line_text_data5.colorMsg = cvms.LineColor5;
			line_text_seq[4] = line_text_data5;
		}

		if (template.no_line_text > 5) {
			itransportEA.LineTextData line_text_data6 = new itransportEA.LineTextData();
			line_text_data6.textMsg = cvms.Line6;
			line_text_data6.colorMsg = cvms.LineColor6;
			line_text_seq[5] = line_text_data6;
		}

		page_data.lineSeq = line_text_seq;

		for (int i = 0; i < page_data.lineSeq.length; i++) {
			log.debug("ConvertVMSLib.lineSeq=" + page_data.lineSeq[i]);
		}

		short[] pic_id_seq = new short[template.no_pic_id];

		if (template.no_pic_id > 0)
			pic_id_seq[0] = cvms.PicCode1;

		if (template.no_pic_id > 1)
			pic_id_seq[1] = cvms.PicCode2;

		if (template.no_pic_id > 2)
			pic_id_seq[2] = cvms.PicCode3;

		if (template.no_pic_id > 3)
			pic_id_seq[3] = cvms.PicCode4;

		if (template.no_pic_id > 4)
			pic_id_seq[4] = cvms.PicCode5;

		page_data.pictoID = pic_id_seq;

		for (int i = 0; i < page_data.pictoID.length; i++) {
			log.debug("ConvertVMSLib. picttoID=" + page_data.pictoID[i]);
		}

		page_data.graphicContents = new byte[0];

		data.eaPageDatSeq = new itransportEA.EAPageData[1];
		data.eaPageDatSeq[0] = page_data;
		data.displayMode = cvms.DisplayMode;

		if (data.displayMode == 0)
			data.displayMode = 1;

		data.toggleMode = cvms.ToggleMode;

		log.debug("&&&& data=" + data);

		org.omg.CORBA.Any anyPage = GlobalVars.createCorbaAny();
		itransportEA.EAMsgPageDataHelper.insert(anyPage, data);

		vms_msg_data.page = anyPage;
		return vms_msg_data;
	}

	public static itransportEA.VMSMsgData[] convertToVMSMsgData(T_CVMS[] list) {
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() CVMS START=" + list.toString());
		itransportEA.VMSMsgData[] vms_list = new itransportEA.VMSMsgData[0];
		;
		Vector<VMSMsgData> vtr = new Vector<VMSMsgData>();

		try {
			for (T_CVMS cvms : list) {
				itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();
				vms_msg_data = convertToVMSMsgData(cvms);
				if (vms_msg_data != null)
					vtr.add(vms_msg_data);
			}

			if (vtr.size() != 0) {
				vms_list = vtr.toArray(new itransportEA.VMSMsgData[0]);
			} else {
				vms_list = new itransportEA.VMSMsgData[0];
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() CVMS END =" + vms_list);
		return vms_list;
	}

	public static itransportEA.VMSMsgData convertToVMSMsgData(T_RVMS rvms) {
		itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();
		vms_msg_data.categoryID = (short) rvms.category_label;
		vms_msg_data.corridorCode = String.valueOf(rvms.eac_code);
		vms_msg_data.equipType = EquipmentClassifier.EA_EQT_TYPE_RVMS;
		vms_msg_data.inhibition = (byte) rvms.Inhibition;
		vms_msg_data.lastUpdateTime = Calendar.getInstance().getTimeInMillis();

		itransportEA.EAMsgPageData data = new itransportEA.EAMsgPageData();

		itransportEA.EAPageData page_data = new itransportEA.EAPageData();

		page_data.templateID = (short) rvms.templateId;
		page_data.pageMode = (byte) rvms.Flashing;

		VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page_data.templateID);

		if (template == null) {
			log.error("EAVMSMsgHandling.convertToVMSMsgData() TemplateID not found in VMS_TEMPLATE_CONFIG="
					+ page_data.templateID);
			return null;
		}

		log.debug("EAVMSMsgHandling.convertToVMSMsgData() template=" + template.toString());

		itransportEA.LineTextData[] line_text_seq = new itransportEA.LineTextData[template.no_line_text];

		if (template.no_line_text > 0) {
			itransportEA.LineTextData line_text_data1 = new itransportEA.LineTextData();
			line_text_data1.textMsg = rvms.Line1;
			line_text_data1.colorMsg = rvms.LineColor1;
			line_text_seq[0] = line_text_data1;
		}

		if (template.no_line_text > 1) {
			itransportEA.LineTextData line_text_data2 = new itransportEA.LineTextData();
			line_text_data2.textMsg = rvms.Line2;
			line_text_data2.colorMsg = rvms.LineColor2;
			line_text_seq[1] = line_text_data2;
		}

		if (template.no_line_text > 2) {
			itransportEA.LineTextData line_text_data3 = new itransportEA.LineTextData();
			line_text_data3.textMsg = rvms.Line3;
			line_text_data3.colorMsg = rvms.LineColor3;
			line_text_seq[2] = line_text_data3;
		}

		if (template.no_line_text > 3) {
			itransportEA.LineTextData line_text_data4 = new itransportEA.LineTextData();
			line_text_data4.textMsg = rvms.Line4;
			line_text_data4.colorMsg = rvms.LineColor4;
			line_text_seq[3] = line_text_data4;
		}

		if (template.no_line_text > 4) {
			itransportEA.LineTextData line_text_data5 = new itransportEA.LineTextData();
			line_text_data5.textMsg = rvms.Line5;
			line_text_data5.colorMsg = rvms.LineColor5;
			line_text_seq[4] = line_text_data5;
		}

		if (template.no_line_text > 5) {
			itransportEA.LineTextData line_text_data6 = new itransportEA.LineTextData();
			line_text_data6.textMsg = rvms.Line6;
			line_text_data6.colorMsg = rvms.LineColor6;
			line_text_seq[5] = line_text_data6;
		}

		page_data.lineSeq = line_text_seq;

		for (int i = 0; i < page_data.lineSeq.length; i++) {
			log.debug("ConvertVMSLib. lineSeq=" + page_data.lineSeq[i]);
		}

		short[] pic_id_seq = new short[template.no_pic_id];

		if (template.no_pic_id > 0)
			pic_id_seq[0] = rvms.PicCode1;

		if (template.no_pic_id > 1)
			pic_id_seq[1] = rvms.PicCode2;

		if (template.no_pic_id > 2)
			pic_id_seq[2] = rvms.PicCode3;

		if (template.no_pic_id > 3)
			pic_id_seq[3] = rvms.PicCode4;

		if (template.no_pic_id > 4)
			pic_id_seq[4] = rvms.PicCode5;
		page_data.pictoID = pic_id_seq;

		for (int i = 0; i < page_data.pictoID.length; i++) {
			log.debug("ConvertVMSLib. picttoID=" + page_data.pictoID[i]);
		}

		page_data.graphicContents = new byte[0];

		data.eaPageDatSeq = new itransportEA.EAPageData[1];
		data.eaPageDatSeq[0] = page_data;
		data.displayMode = rvms.DisplayMode;
		if (data.displayMode == 0)
			data.displayMode = 1;
		data.toggleMode = rvms.ToggleMode;

		org.omg.CORBA.Any anyPage = GlobalVars.createCorbaAny();
		itransportEA.EAMsgPageDataHelper.insert(anyPage, data);

		vms_msg_data.page = anyPage;
		return vms_msg_data;
	}

	public static itransportEA.VMSMsgData[] convertToVMSMsgData(T_RVMS[] list) {
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() list RVMS START =" + list);
		itransportEA.VMSMsgData[] vms_list = new itransportEA.VMSMsgData[0];
		;
		Vector<VMSMsgData> vtr = new Vector<VMSMsgData>();

		try {
			for (T_RVMS rvms : list) {
				log.debug("EAVMSMsgHandling.convertToVMSMsgData() list RVMS_Item =" + rvms);
				itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();
				vms_msg_data = convertToVMSMsgData(rvms);

				if (vms_msg_data != null)
					vtr.add(vms_msg_data);

			}

			if (vtr.size() != 0) {
				vms_list = vtr.toArray(new itransportEA.VMSMsgData[0]);
			} else {
				vms_list = new itransportEA.VMSMsgData[0];
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() list RVMS END =" + vms_list);

		return vms_list;
	}

	/**
	 * @param list
	 * @return
	 */

	public static itransportEA.VMSMsgData convertToVMSMsgData(T_VMS1 vms) {
		itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();
		vms_msg_data.categoryID = (short) vms.category_label;
		vms_msg_data.corridorCode = String.valueOf(vms.area_code);
		vms_msg_data.equipType = EquipmentClassifier.PGS_EQT_TYPE_VMS1;
		vms_msg_data.inhibition = (byte) vms.Inhibition;
		vms_msg_data.lastUpdateTime = Calendar.getInstance().getTimeInMillis();

		itransportEA.PGSMsgPageData data = new itransportEA.PGSMsgPageData();
		itransportEA.PGSPageData page_data = new itransportEA.PGSPageData();

		itransportEA.LineTextData[] line_text_seq = new itransportEA.LineTextData[6];

		line_text_seq[0] = convertPgsLineTextData(vms.Line1);
		line_text_seq[1] = convertPgsLineTextData(vms.Line2);
		line_text_seq[2] = convertPgsLineTextData(vms.Line3);
		line_text_seq[3] = convertPgsLineTextData(vms.Line4);
		line_text_seq[4] = convertPgsLineTextData(vms.Line5);
		line_text_seq[5] = convertPgsLineTextData(vms.Line6);

		page_data.lineSeq = line_text_seq;

		for (int i = 0; i < page_data.lineSeq.length; i++) {
			log.debug("ConvertVMSLib. lineSeq=" + page_data.lineSeq[i]);
		}

		data.pgsPageSeq = new itransportEA.PGSPageData[1];
		data.pgsPageSeq[0] = page_data;
		data.displayMode = 1;
		org.omg.CORBA.Any anyPage = GlobalVars.createCorbaAny();
		itransportEA.PGSMsgPageDataHelper.insert(anyPage, data);

		vms_msg_data.page = anyPage;

		return vms_msg_data;
	}

	public static itransportEA.VMSMsgData[] convertToVMSMsgData(T_VMS1[] list) {
		itransportEA.VMSMsgData[] vms_list = new itransportEA.VMSMsgData[0];
		;
		Vector<VMSMsgData> vtr = new Vector<VMSMsgData>();
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() list VMS1 START =" + list);

		try {
			for (T_VMS1 vms : list) {
				itransportEA.VMSMsgData vms_msg_data = convertToVMSMsgData(vms);
				vtr.add(vms_msg_data);
			}

			if (vtr.size() != 0) {
				vms_list = vtr.toArray(new itransportEA.VMSMsgData[0]);
			} else {
				vms_list = new itransportEA.VMSMsgData[0];
			}

		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() list VMS1 END =" + vms_list);
		return vms_list;
	}

	/**
	 * Convert from itransport pgs format to ea format e.g: line = "^C1ORCHARD
	 * ROAD^C2 LN 1" -> colorStr = "11111111111122222", textStr = "ORCHARD ROAD LN
	 * 1"
	 * 
	 * @param line source text
	 * @return LineTextData, decoded from line
	 */
	public static LineTextData convertPgsLineTextData(String line) {
		log.debug("convertPgsLineTextData() starts. Source text = " + line);
		int oldLoc, newLoc = 0;
		newLoc = line.indexOf("^C");
		itransportEA.LineTextData line_text_data = new itransportEA.LineTextData();
		while (newLoc != -1) {
			oldLoc = newLoc;
			if (newLoc + 2 < line.length()) {
				char newColor = line.charAt(newLoc + 2);

				newLoc = line.indexOf("^C", newLoc + 2);
				String newText;
				if (newLoc != -1) // next text segment
					newText = line.substring(oldLoc + 3, newLoc);
				else // last text segment
					newText = line.substring(oldLoc + 3);

//				  for (int i = 0; i < newText.length(); ++i)
//					  line_text_data.colorMsg += String.valueOf(newColor);
				line_text_data.colorMsg += String.valueOf(newColor);
				line_text_data.textMsg += newText;

				if (line_text_data.textMsg.length() == 0) {
					line_text_data.colorMsg = "";
				}
				if (line_text_data.colorMsg.equals("0")) {
					line_text_data.colorMsg = "3";
				}
			} else
				newLoc = -1;
		}
		log.debug("convertPgsLineTextData() ends");
		return line_text_data;
	}

	public static itransportEA.VMSMsgData convertToVMSMsgData(T_VMS2 vms) {
		itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();

		vms_msg_data.categoryID = (short) vms.category_label;
		vms_msg_data.corridorCode = String.valueOf(vms.area_code);
		vms_msg_data.equipType = EquipmentClassifier.PGS_EQT_TYPE_VMS2;
		vms_msg_data.inhibition = (byte) vms.Inhibition;
		vms_msg_data.lastUpdateTime = Calendar.getInstance().getTimeInMillis();
		itransportEA.PGSMsgPageData data = new itransportEA.PGSMsgPageData();
		itransportEA.PGSPageData page_data = new itransportEA.PGSPageData();
		itransportEA.LineTextData[] line_text_seq = new itransportEA.LineTextData[3];

		line_text_seq[0] = convertPgsLineTextData(vms.Line1);
		line_text_seq[1] = convertPgsLineTextData(vms.Line2);
		line_text_seq[2] = convertPgsLineTextData(vms.Line3);

		page_data.lineSeq = line_text_seq;

		for (int i = 0; i < page_data.lineSeq.length; i++) {
			log.debug("ConvertVMSLib.lineSeq=" + page_data.lineSeq[i]);
		}

		data.displayMode = 1;
		data.pgsPageSeq = new itransportEA.PGSPageData[1];
		data.pgsPageSeq[0] = page_data;

		org.omg.CORBA.Any anyPage = GlobalVars.createCorbaAny();
		itransportEA.PGSMsgPageDataHelper.insert(anyPage, data);

		vms_msg_data.page = anyPage;

		return vms_msg_data;
	}

	public static itransportEA.VMSMsgData[] convertToVMSMsgData(T_VMS2[] list) {
		itransportEA.VMSMsgData[] vms_list = new itransportEA.VMSMsgData[0];
		;
		Vector<VMSMsgData> vtr = new Vector<VMSMsgData>();

		try {

			log.debug("EAVMSMsgHandling.convertToVMSMsgData() list VMS2 START =" + list);
			for (T_VMS2 vms : list) {
				itransportEA.VMSMsgData vms_msg_data = new itransportEA.VMSMsgData();
				vms_msg_data = convertToVMSMsgData(vms);
				vtr.add(vms_msg_data);
			}

			if (vtr.size() != 0) {
				vms_list = vtr.toArray(new itransportEA.VMSMsgData[0]);
			} else {
				vms_list = new itransportEA.VMSMsgData[0];
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
		log.debug("EAVMSMsgHandling.convertToVMSMsgData() list VMS2 END =" + vms_list);
		return vms_list;

	}

	public static Any convertVMSMessage(String equipType, String equipId, itransportEA.VMSMsgData vmsMsgData,
			FgVmsBitmap bitmap) {

		if (vmsMsgData == null) {
			log.debug("EquipmentHandling.convertVMSMessage + " + equipType + " equipType. equipId =" + equipId
					+ ", is null");
			return null;
		}
		log.debug("EquipmentHandling.convertVMSMessage.equipType= " + equipType + ",equipId =" + equipId + " . VMS ="
				+ vmsMsgData.toString());
		Any returnStruct = GlobalVars.createCorbaAny();

		try {

			if (equipType.equals("CVMS") || equipType.equals("RVMS")) {

				EAVMS_Page[] eavmsList = null;

				itransportEA.EAMsgPageData data = itransportEA.EAMsgPageDataHelper.extract(vmsMsgData.page);
				java.util.Vector<EAVMS_Page> vtr = new Vector<EAVMS_Page>();

				int i = 0;
				for (itransportEA.EAPageData page : data.eaPageDatSeq) {

					EAVMS_Page _page = new EAVMS_Page();
					_page.pageMode = page.pageMode;
					_page.templateId = page.templateID;

					if (page.lineSeq.length > 0) {
						if (page.lineSeq[0] != null) {
							_page.LineColor1 = page.lineSeq[0].colorMsg;
							_page.Line1 = page.lineSeq[0].textMsg;
						}
					}

					if (page.lineSeq.length > 1) {
						if (page.lineSeq[1] != null) {
							_page.LineColor2 = page.lineSeq[1].colorMsg;
							_page.Line2 = page.lineSeq[1].textMsg;
						}
					}

					if (page.lineSeq.length > 2) {
						if (page.lineSeq[2] != null) {
							_page.LineColor3 = page.lineSeq[2].colorMsg;
							_page.Line3 = page.lineSeq[2].textMsg;
						}
					}

					if (page.lineSeq.length > 3) {
						if (page.lineSeq[3] != null) {
							_page.LineColor4 = page.lineSeq[3].colorMsg;
							_page.Line4 = page.lineSeq[3].textMsg;
						}
					}

					if (page.lineSeq.length > 4) {
						if (page.lineSeq[4] != null) {
							_page.LineColor5 = page.lineSeq[4].colorMsg;
							_page.Line5 = page.lineSeq[4].textMsg;
						}
					}

					if (page.lineSeq.length > 5) {
						if (page.lineSeq[5] != null) {
							_page.LineColor6 = page.lineSeq[5].colorMsg;
							_page.Line6 = page.lineSeq[5].textMsg;
						}
					}

					int size = data.eaPageDatSeq[i].pictoID.length;

					if (size > 0)
						_page.PicCode1 = data.eaPageDatSeq[i].pictoID[0];

					if (size > 1)
						_page.PicCode2 = data.eaPageDatSeq[i].pictoID[1];

					if (size > 2)
						_page.PicCode3 = data.eaPageDatSeq[i].pictoID[2];

					if (size > 3)
						_page.PicCode4 = data.eaPageDatSeq[i].pictoID[3];

					if (size > 4)
						_page.PicCode5 = data.eaPageDatSeq[i].pictoID[4];

					vtr.add(_page);
					i++;
				}
				if (vtr.size() != 0) {
					eavmsList = vtr.toArray(new EAVMS_Page[0]);
				} else {
					eavmsList = new EAVMS_Page[0];
				}

				if (equipType.equals("CVMS")) {
					bitmap.image = VmsHandling.handleEaCvmsUpdate(equipId, eavmsList);

					CVMS_Status status = new CVMS_Status();
					status.pages = eavmsList;
					status.displayMode = data.displayMode;
					status.toggleMode = data.toggleMode;
					status.tagging = TaggingHandling.getTag(equipId).tagging;
					CVMS_StatusHelper.insert(returnStruct, status);

					log.debug("EquipmentHandling.convertVMSMessage.save CVMS. equipId =" + equipId);
					EA_Equip_Status_Buffer.saveCVMSMsg(equipId, status);

				} else if (equipType.equals("RVMS")) {
					bitmap.image = VmsHandling.handleEaRvmsUpdate(equipId, eavmsList);

					RVMS_Status status = new RVMS_Status();
					status.pages = eavmsList;
					status.displayMode = data.displayMode;
					status.toggleMode = data.toggleMode;
					status.tagging = TaggingHandling.getTag(equipId).tagging;

					RVMS_StatusHelper.insert(returnStruct, status);

					log.debug("EquipmentHandling.convertVMSMessage.save RVMS.equipId =" + equipId);
					EA_Equip_Status_Buffer.saveRVMSMsg(equipId, status);
				}

			} else if (equipType.equals("VMS1") || equipType.equals("VMS2")) {
				PGSVMS_Page[] pgsvmsList = null;
				itransportEA.PGSMsgPageData data = itransportEA.PGSMsgPageDataHelper.extract(vmsMsgData.page);
				java.util.Vector<PGSVMS_Page> vtr = new Vector<PGSVMS_Page>();
				for (itransportEA.PGSPageData page : data.pgsPageSeq) {

					PGSVMS_Page _page = new PGSVMS_Page();

					if (page.lineSeq.length > 0) {
						if (page.lineSeq[0] != null) {
							_page.Line1 = EAVMSMsgHandling.encodePgsStatus(page.lineSeq[0].textMsg,
									page.lineSeq[0].colorMsg);
						}
					}

					if (page.lineSeq.length > 1) {
						if (page.lineSeq[1] != null)
							_page.Line2 = EAVMSMsgHandling.encodePgsStatus(page.lineSeq[1].textMsg,
									page.lineSeq[1].colorMsg);
					}

					if (page.lineSeq.length > 2) {
						if (page.lineSeq[2] != null)
							_page.Line3 = EAVMSMsgHandling.encodePgsStatus(page.lineSeq[2].textMsg,
									page.lineSeq[2].colorMsg);
					}

					if (page.lineSeq.length > 3) {
						if (page.lineSeq[3] != null)
							_page.Line4 = EAVMSMsgHandling.encodePgsStatus(page.lineSeq[3].textMsg,
									page.lineSeq[3].colorMsg);
					}

					if (page.lineSeq.length > 4) {
						if (page.lineSeq[4] != null)
							_page.Line5 = EAVMSMsgHandling.encodePgsStatus(page.lineSeq[4].textMsg,
									page.lineSeq[4].colorMsg);
					}

					if (page.lineSeq.length > 5) {
						if (page.lineSeq[5] != null)
							_page.Line6 = EAVMSMsgHandling.encodePgsStatus(page.lineSeq[5].textMsg,
									page.lineSeq[5].colorMsg);
					}

					vtr.add(_page);
				}

				if (vtr.size() != 0) {
					pgsvmsList = vtr.toArray(new PGSVMS_Page[0]);
				} else {
					pgsvmsList = new PGSVMS_Page[0];
				}

				if (equipType.equals("VMS1")) {
					bitmap.image = VmsHandling.handleEaVms1Update(equipId, pgsvmsList);

					VMS1_Status status = new VMS1_Status();
					status.pages = pgsvmsList;
					status.displayMode = data.displayMode;
					status.endTime = data.endDateTime / 1000;
					status.messageMode = data.messageMode;
					status.schedule = data.schedule;
					status.ScrollingTime = data.scrollingTime;
					status.startTime = data.startDateTime / 1000;
					status.toggleTime = data.toggleTime;
					status.tagging = TaggingHandling.getTag(equipId).tagging;
					VMS1_StatusHelper.insert(returnStruct, status);
					log.debug("EquipmentHandling.convertVMSMessage.save VMS1.equipId =" + equipId);
					EA_Equip_Status_Buffer.saveVMS1Msg(equipId, status);
				} else if (equipType.equals("VMS2")) {
					bitmap.image = VmsHandling.handleEaVms2Update(equipId, pgsvmsList);

					VMS2_Status status = new VMS2_Status();
					status.pages = pgsvmsList;
					status.displayMode = data.displayMode;
					status.endTime = data.endDateTime / 1000;
					status.messageMode = data.messageMode;
					status.schedule = data.schedule;
					status.ScrollingTime = data.scrollingTime;
					status.startTime = data.startDateTime / 1000;
					status.toggleTime = data.toggleTime;
					status.tagging = TaggingHandling.getTag(equipId).tagging;
					VMS2_StatusHelper.insert(returnStruct, status);
					log.debug("EquipmentHandling.convertVMSMessage.save VMS2.equipId =" + equipId);
					EA_Equip_Status_Buffer.saveVMS2Msg(equipId, status);
				}
			}

		} catch (Exception e) {
			log.warn(e.getMessage(), e);
		}

		log.debug("EquipmentHandling.convertVMSMessage END ");
		return returnStruct;
	}

	/**
	 * Change from Default Msg Format to IFM Format Format: templateId ^ picCode ^
	 * pageMode(flashCode) ^ colorCode ^ text
	 * 
	 * @param eqtId
	 * @param msg
	 * @return
	 * @throws Exception
	 */
	public static String changeFromEAToIFMFormat(String eqtId, String msg) throws Exception {
		String classId = GlobalVars.getClassID_EA(eqtId);
		classId.toUpperCase();
		if (classId.equals("RVMS") || classId.equals("CVMS")) {
			String[] splitStr = msg.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
			if (splitStr.length != 9) {
				throw new Exception("EAVmsgMsgHandling.changeFromEAToIFMFormat EA message format is invalid: " + msg);
			} else {
				int i = 2;

				String displayMode = splitStr[i++];
				String toggleMode = splitStr[i++];

				String flashCode = splitStr[i++];
				String templateCode = splitStr[i++];
				String picCode = splitStr[i++];

				String colorCode = splitStr[i++];
				String text = splitStr[i++];
				String delim = GlobalVars.getTokenDelimiter();
				return displayMode + delim + toggleMode + delim + templateCode + delim + picCode + delim + flashCode
						+ delim + colorCode + delim + text;
			}
		}
		return null;
	}

	public static String changeEARVMSCurrentStatustoIFMFormat(RVMS_Status status) {
		String msg = "";

		EAVMS_Page[] list = status.pages;

		if (list.length > 0) {
			msg = status.displayMode + GlobalVars.getTokenDelimiter();
			msg = msg.concat(status.toggleMode + GlobalVars.getTokenDelimiter());
			// templateCode;

			msg = msg.concat(changeEAPagetoIFMFormat(list));
			log.debug("####### changeEARVMSCurrentStatustoIFMFormat, =" + msg);
		} else {
			msg = null;
			log.debug("####### changeEARVMSCurrentStatustoIFMFormat is page is empty");
		}

		return msg;
	}

	public static String changeEACVMSCurrentStatustoIFMFormat(CVMS_Status status) {
		String msg = "";
		EAVMS_Page[] list = status.pages;
		if (list.length > 0) {
			msg = status.displayMode + GlobalVars.getTokenDelimiter();
			msg = msg.concat(status.toggleMode + GlobalVars.getTokenDelimiter());

			// templateCode;
			msg = msg.concat(changeEAPagetoIFMFormat(list));

			log.debug("####### changeEARVMSCurrentStatustoIFMFormat, =" + msg);
		} else {
			msg = null;
			log.debug("####### changeEARVMSCurrentStatustoIFMFormat is page is empty");
		}

		return msg;
	}

	private static String changeEAPagetoIFMFormat(EAVMS_Page[] list) {
		String msg = "";
		String token_delim = GlobalVars.getTokenDelimiter();
		String page_delim = GlobalVars.getPageDelimiter();
		String line_delim = GlobalVars.getLineDelimiter();

		log.debug("changeEAPagetoIFMFormat=" + msg);

		// templateCode;
		int i = 0;
		for (EAVMS_Page page : list) {
			i++;
			msg = msg.concat(String.valueOf(page.templateId));

			if (i < list.length)
				msg = msg.concat(page_delim);
		}

		// PicCode
		msg = msg.concat(token_delim);
		i = 0;
		for (EAVMS_Page page : list) {
			i++;

			VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page.templateId);

			if (template == null) {
				log.error("EAVMSMsgHandling.changeEAPagetoIFMFormat() TemplateID not found in VMS_TEMPLATE_CONFIG="
						+ page.templateId);
				return null;
			}

			if (template.no_pic_id > 0) {
				msg = msg.concat(String.valueOf(page.PicCode1));
			}

			if (template.no_pic_id > 1) {
				msg = msg.concat(line_delim + page.PicCode2);
			}

			if (template.no_pic_id > 2) {
				msg = msg.concat(line_delim + page.PicCode3);
			}
			if (template.no_pic_id > 3) {
				msg = msg.concat(line_delim + page.PicCode4);
			}
			if (template.no_pic_id > 4) {
				msg = msg.concat(line_delim + page.PicCode5);
			}

			if (i < list.length)
				msg = msg.concat(page_delim);
		}

		// flashCode
		i = 0;
		msg = msg.concat(token_delim);
		for (EAVMS_Page page : list) {
			i++;
			msg = msg.concat(String.valueOf(page.pageMode));
			if (i < list.length)
				msg = msg.concat(page_delim);
		}

		// colorCode
		i = 0;
		msg = msg.concat(token_delim);
		for (EAVMS_Page page : list) {
			i++;

			VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page.templateId);

			if (template == null) {
				log.error("EAVMSMsgHandling.changeEAPagetoIFMFormat() TemplateID not found in VMS_TEMPLATE_CONFIG="
						+ page.templateId);
				return null;
			}

			if (template.no_line_text > 0) {
				msg = msg.concat(String.valueOf(page.LineColor1));
			}

			if (template.no_line_text > 1) {
				msg = msg.concat(line_delim + page.LineColor2);
			}

			if (template.no_line_text > 2) {
				msg = msg.concat(line_delim + page.LineColor3);
			}
			if (template.no_line_text > 3) {
				msg = msg.concat(line_delim + page.LineColor4);
			}
			if (template.no_line_text > 4) {
				msg = msg.concat(line_delim + page.LineColor5);
			}

			if (template.no_line_text > 5) {
				msg = msg.concat(line_delim + page.LineColor6);
			}

			if (i < list.length)
				msg = msg.concat(page_delim);
		}

		// text
		i = 0;
		msg = msg.concat(token_delim);
		for (EAVMS_Page page : list) {
			i++;

			VMSTemplate template = DB_VMS_Lib.getTemplateDetails(page.templateId);

			if (template == null) {
				log.error("EAVMSMsgHandling.changeEAPagetoIFMFormat() TemplateID not found in VMS_TEMPLATE_CONFIG="
						+ page.templateId);
				return null;
			}

			if (template.no_line_text > 0) {
				msg = msg.concat(String.valueOf(page.Line1));
			}

			if (template.no_line_text > 1) {
				msg = msg.concat(line_delim + page.Line2);
			}

			if (template.no_line_text > 2) {
				msg = msg.concat(line_delim + page.Line3);
			}
			if (template.no_line_text > 3) {
				msg = msg.concat(line_delim + page.Line4);
			}
			if (template.no_line_text > 4) {
				msg = msg.concat(line_delim + page.Line5);
			}

			if (template.no_line_text > 5) {
				msg = msg.concat(line_delim + page.Line6);
			}

			if (i < list.length)
				msg = msg.concat(page_delim);
		}

		return msg;
	}

	/**
	 * Generate unique sequence id that starts from 1.<br>
	 * The sequence id is based on code/categoryLabel.<br>
	 * The mapping of the sequence id is stored in mapping HashMap.
	 *
	 * @param mapping
	 * @param code
	 * @param categoryLabel
	 * @return
	 */
	private static int generateSequenceId(HashMap<String, Integer> mapping, int code, int categoryLabel) {
		int newSequenceId = -1;

		try {
			// The key is determine by concatenating code:category label
			String key = "" + code + ":" + categoryLabel;

			// If the mapping is not new
			if (mapping.containsKey(key)) {

				// Retrieve the sequence id and increase by 1
				newSequenceId = mapping.get(key) + 1;

			} else {

				// If the mapping is new, sequence id will start from 1
				newSequenceId = 1;
			}

			// Save the current sequence id into the mapping, replacing the existing mapping
			// if exist
			mapping.put(key, newSequenceId);

		} catch (Exception ex) {
			log.error("Error in generateSequenceId for code=" + code + ", categoryLabel=" + categoryLabel, ex);
			newSequenceId = -1;
		}

		return newSequenceId;
	}

}
