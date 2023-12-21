package itransport.oim.oie.ip;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import itransport.EMAS_VMS_Msg;
import itransport.EMAS_VMS_Page;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.vms.VMSTemplate;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer holds all equipment status come from RT attribute it
 * will be used to get current equipment status when IP activated by DEM
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003, Modified April 22, 2004, Chen Gang
 * 
 */
abstract class VMSMsg_Wrapper {
	String equip_id = "";
	String picCode = "0";
	String flashingMode = "0";
	String text = null;

	abstract String getMsg();
}

class TIDMsg_Wrapper extends VMSMsg_Wrapper {

	TIDMsg_Wrapper() {
		text = ",";
	}

	@Override
	String getMsg() {
		return picCode + "|" + flashingMode + "|" + text;
	}
}

class TEDMsg_Wrapper extends VMSMsg_Wrapper {
	TEDMsg_Wrapper() {
		text = ",,";
	}

	@Override
	String getMsg() {
		return text;
	}
}

class TMDMsg_Wrapper extends VMSMsg_Wrapper {
	TMDMsg_Wrapper() {
		text = ",";
	}

	@Override
	String getMsg() {
		return picCode + "|" + flashingMode + "|" + text;
	}
}

class TTDMsg_Wrapper extends VMSMsg_Wrapper {
	TTDMsg_Wrapper() {
		text = "";
	}

	@Override
	String getMsg() {
		return flashingMode + "|" + text;
	}
}

class TSDMsg_Wrapper extends VMSMsg_Wrapper {
	@Override
	String getMsg() {
		return picCode + "|" + flashingMode;
	}
}

class LUSMsg_Wrapper extends VMSMsg_Wrapper {
	@Override
	String getMsg() {
		return picCode;
	}
}

class FgVMSMsg_Wrapper {
	EMAS_VMS_Msg vmsMsg = null;

	public FgVMSMsg_Wrapper() {
		vmsMsg = new EMAS_VMS_Msg();
		vmsMsg.pages = new EMAS_VMS_Page[0];
	}

	public String getMsg() {
		return vmsMsg.displayMode + "^" + vmsMsg.toggleMode + "^" + vmsMsg.msgPriority + "^"
				+ pageModeWithDelimiter(vmsMsg.pages) + "^" + templateWithDelimiter(vmsMsg.pages) + "^"
				+ toggleTimeWithDelimiter(vmsMsg.pages) + "^" + picCodeWithDelimiter(vmsMsg.pages) + "^"
				+ colorWithDelimiter(vmsMsg.pages) + "^" + textWithDelimiter(vmsMsg.pages);
	}

	private static String pageModeWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.pageMode));
		}
		return constructWithPageDelimiter(buffer);
	}

	private static String templateWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.templateId));
		}
		return constructWithPageDelimiter(buffer);
	}

	private static String toggleTimeWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			buffer.add(String.valueOf(page.toggleTime));
		}
		return constructWithPageDelimiter(buffer);
	}

	private static String textWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			VMSTemplate pageTemplate = DB_VMS_Lib.getTemplateDetails(page.templateId);

			int noOfLines = 0;
			if (pageTemplate == null) {
				noOfLines = 6;
			} else {
				noOfLines = pageTemplate.no_line_text;
			}

			String pageContent = "";
			for (int i = 1; i <= noOfLines; i++) {
				switch (i) {
				case 1:
					pageContent += page.Line1;
					break;
				case 2:
					pageContent += "`" + page.Line2;
					break;
				case 3:
					pageContent += "`" + page.Line3;
					break;
				case 4:
					pageContent += "`" + page.Line4;
					break;
				case 5:
					pageContent += "`" + page.Line5;
					break;
				case 6:
					pageContent += "`" + page.Line6;
					break;
				}
			}

			buffer.add(pageContent);
		}
		return constructWithPageDelimiter(buffer);
	}

	private static String colorWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			VMSTemplate pageTemplate = DB_VMS_Lib.getTemplateDetails(page.templateId);

			int noOfLines = 0;
			if (pageTemplate == null) {
				noOfLines = 6;
			} else {
				noOfLines = pageTemplate.no_line_text;
			}

			String pageContent = "";
			for (int i = 1; i <= noOfLines; i++) {
				switch (i) {
				case 1:
					pageContent += page.LineColor1;
					break;
				case 2:
					pageContent += "`" + page.LineColor2;
					break;
				case 3:
					pageContent += "`" + page.LineColor3;
					break;
				case 4:
					pageContent += "`" + page.LineColor4;
					break;
				case 5:
					pageContent += "`" + page.LineColor5;
					break;
				case 6:
					pageContent += "`" + page.LineColor6;
					break;
				}
			}

			buffer.add(pageContent);
		}
		return constructWithPageDelimiter(buffer);
	}

	private static String picCodeWithDelimiter(EMAS_VMS_Page[] pages) {
		ArrayList<String> buffer = new ArrayList<String>();
		for (EMAS_VMS_Page page : pages) {
			VMSTemplate pageTemplate = DB_VMS_Lib.getTemplateDetails(page.templateId);

			int noOfPicCodes = 0;
			if (pageTemplate == null) {
				noOfPicCodes = 5;
			} else {
				noOfPicCodes = pageTemplate.no_pic_id;
			}

			String pageContent = "";
			for (int i = 1; i <= noOfPicCodes; i++) {
				switch (i) {
				case 1:
					pageContent += page.PicCode1;
					break;
				case 2:
					pageContent += "`" + page.PicCode2;
					break;
				case 3:
					pageContent += "`" + page.PicCode3;
					break;
				case 4:
					pageContent += "`" + page.PicCode4;
					break;
				case 5:
					pageContent += "`" + page.PicCode5;
					break;
				}
			}

			buffer.add(pageContent);
		}
		return constructWithPageDelimiter(buffer);
	}

	private static String constructWithPageDelimiter(ArrayList<String> values) {
		StringBuilder buffer = new StringBuilder();

		Iterator<String> it = values.iterator();
		while (it.hasNext()) {
			buffer.append(it.next());
			if (it.hasNext()) {
				buffer.append("~");
			}
		}

		return buffer.toString();
	}
}

public class IP_VMSMsg_Buffer {
	private static Map<String, Object> _map = new HashMap<String, Object>();

	private static Map<String, String> _default_msg = new HashMap<String, String>();
	static {
		_default_msg.put("vms", "0|0|,"); // TID
		_default_msg.put("ted", ",,"); // TED
		_default_msg.put("tmd", "0|0|,"); // TMD
		_default_msg.put("ttd", "0|"); // TTD
		_default_msg.put("asi", "0|0"); // TSD
		_default_msg.put("lus", "0"); // LUS
		_default_msg.put("RVMS", "2^0^0^^^^");
		_default_msg.put("CVMS", "2^0^500^^^^");

		_default_msg.put("LUS", "0");
		_default_msg.put("AVMS", "T,||,0");
		_default_msg.put("EVMS", "T,||,0");
		_default_msg.put("TMD", "T,||,0");

		_default_msg.put("tip", "2^1^0^0^600^2^^^");
		_default_msg.put("tep", "2^1^0^0^805^2^^^");
		_default_msg.put("ttp",
				"3^1^0^0^102^2^982`982`982^777777777777777777`777777777777777777`777777777777777777`77777777777777777`77777777777777777`77777777777777777^                  `                  `                  `                 `                 `                 ");
		_default_msg.put("tsp", "1^1^0^0^900^2^^^");
		_default_msg.put("tic", "1^1^0^0^302^2^^^");
	}

	public synchronized static void addTIDPicCode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTID(equip_id);
		wrapper.picCode = attr_value;
	}

	public synchronized static void addTMDPicCode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTMD(equip_id);
		wrapper.picCode = attr_value;
	}

	public synchronized static void addTSDPicCode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTSD(equip_id);
		wrapper.picCode = attr_value;
	}

	public synchronized static void addLUSPicCode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getLUS(equip_id);
		wrapper.picCode = attr_value;
	}

	public synchronized static void addTIDFlashingMode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTID(equip_id);
		wrapper.flashingMode = attr_value;
	}

	public synchronized static void addTMDFlashingMode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTMD(equip_id);
		wrapper.flashingMode = attr_value;
	}

	public synchronized static void addTTDFlashingMode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTTD(equip_id);
		wrapper.flashingMode = attr_value;
	}

	public synchronized static void addTSDFlashingMode(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTSD(equip_id);
		wrapper.flashingMode = attr_value;
	}

	public synchronized static void addTIDText(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTID(equip_id);
		wrapper.text = attr_value;
	}

	public synchronized static void addTEDText(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTED(equip_id);
		wrapper.text = attr_value;
	}

	public synchronized static void addTMDText(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTMD(equip_id);
		wrapper.text = attr_value;
	}

	public synchronized static void addTTDText(String equip_id, String attr_value) {
		VMSMsg_Wrapper wrapper = getTTD(equip_id);
		wrapper.text = attr_value;
	}

	public synchronized static String getEAMsg(String equip_id) throws Exception {
		String msg = EA_Equip_Status_Buffer.getVMSStatusForRevertIP(equip_id);
		return msg;
	}

	public synchronized static String getMsg(String equip_id) throws Exception {

		if (isEmasFullGraphic(equip_id)) {
			FgVMSMsg_Wrapper wrapper = (FgVMSMsg_Wrapper) _map.get(equip_id);
			if (wrapper == null) {
				return getDefaultMsg(equip_id);
			} else {
				return wrapper.getMsg();
			}
		} else {
			VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
			if (wrapper == null) {
				if (isVMSEquipmentST(equip_id))
					return getDefaultSTMsg(equip_id);
				else
					return getDefaultMsg(equip_id);
			} else {
				return wrapper.getMsg();
			}
		}

	}

	public synchronized static boolean isVMSEquipmentST(String equip_id) {

		String class_id = GlobalVars.getClassID_ST(equip_id);
		return class_id.equalsIgnoreCase("LUS") || class_id.equalsIgnoreCase("AVMS")
				|| class_id.equalsIgnoreCase("EVMS") || class_id.equalsIgnoreCase("TMD");

	}

	public synchronized static String getDefaultEAMsg(String equip_id) throws Exception {
		try {
			String class_id = GlobalVars.getClassID_EA(equip_id);
			String temp = _default_msg.get(class_id);
			if (temp == null) {
				throw new Exception("No Default Msg Found For Eqt ID=" + equip_id + ", class ID=" + class_id);
			}
			return temp;
		} catch (Exception e) {
			throw e;
		}
	}

	public synchronized static String getDefaultMsg(String equip_id) throws Exception {
		try {
			String class_id = GlobalVars.getClassID(equip_id);
			String temp = _default_msg.get(class_id);
			if (temp == null) {
				class_id = GlobalVars.getClassID_ST(equip_id);
				temp = _default_msg.get(class_id);

				if (temp == null) {
					throw new Exception("No Default Msg Found For Eqt ID=" + equip_id + ", class ID=" + class_id);
				}
			}
			return temp;
		} catch (Exception e) {
			throw e;
		}
	}

	public synchronized static String getDefaultSTMsg(String equip_id) throws Exception {
		try {
			String class_id = GlobalVars.getClassID_ST(equip_id);
			String temp = _default_msg.get(class_id);
			if (temp == null) {
				throw new Exception("No Default Msg Found For Eqt ID=" + equip_id + ", class ID=" + class_id);
			}
			return temp;
		} catch (Exception e) {
			throw e;
		}
	}

	private static VMSMsg_Wrapper getTID(String equip_id) {
		VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new TIDMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	private static VMSMsg_Wrapper getTED(String equip_id) {
		VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new TEDMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	private static VMSMsg_Wrapper getTMD(String equip_id) {
		VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new TMDMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	private static VMSMsg_Wrapper getTTD(String equip_id) {
		VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new TTDMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	private static VMSMsg_Wrapper getTSD(String equip_id) {
		VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new TSDMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	private static VMSMsg_Wrapper getLUS(String equip_id) {
		VMSMsg_Wrapper wrapper = (VMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new LUSMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	private static FgVMSMsg_Wrapper getEmasFgVms(String equip_id) {
		FgVMSMsg_Wrapper wrapper = (FgVMSMsg_Wrapper) _map.get(equip_id);
		if (wrapper == null) {
			wrapper = new FgVMSMsg_Wrapper();
			_map.put(equip_id, wrapper);
		}
		return wrapper;
	}

	public synchronized static void setEmasFgVms(String equip_id, EMAS_VMS_Msg vmsMsg) {
		FgVMSMsg_Wrapper wrapper = getEmasFgVms(equip_id);
		wrapper.vmsMsg = vmsMsg;
	}

	private static boolean isEmasFullGraphic(String equipId) {
		if (equipId.contains("ttp") || equipId.contains("tep") || equipId.contains("tip") || equipId.contains("tsp")
				|| equipId.contains("tic")) {
			return true;
		} else {
			return false;
		}
	}
}
