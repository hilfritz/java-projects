package itransport.oim.oie.vms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

import itransport.EAVMS_Page;
import itransport.EMAS_VMS_Page;
import itransport.FgVmsBitmap;
import itransport.PGSVMS_Page;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.util.GlobalVars;

public class VmsHandling {
	private static Logger log = Logger.getLogger(VmsHandling.class);

	public static void init() {
		try {
			EaVmsHandling.init();
			EmasFgVmsHandling.init();
			ImageRenderer.init();
		} catch (Exception ex) {
			log.error("Error in fullgraphicvms.VmsHandling.init", ex);
		}
	}

	public static byte[] handleEaCvmsUpdate(String eqt_id, EAVMS_Page[] pages) {
		byte[] bitmap = null;
		try {
			bitmap = EaVmsHandling.generateCvmsBitmap(eqt_id, pages);
		} catch (Exception ex) {
			log.error("Error in handleEaCvmsUpdate: eqt_id=" + eqt_id + ", pages=" + Arrays.toString(pages), ex);
		}
		return bitmap;
	}

	public static byte[] handleEaRvmsUpdate(String eqt_id, EAVMS_Page[] pages) {
		byte[] bitmap = null;
		try {
			bitmap = EaVmsHandling.generateRvmsBitmap(eqt_id, pages);
		} catch (Exception ex) {
			log.error("Error in handleEaRvmsUpdate: eqt_id=" + eqt_id + ", pages=" + Arrays.toString(pages), ex);
		}
		return bitmap;
	}

	public static byte[] handleEaVms1Update(String eqt_id, PGSVMS_Page[] pages) {
		byte[] bitmap = null;
		try {
			bitmap = EaVmsHandling.generateVms1Bitmap(eqt_id, pages);
		} catch (Exception ex) {
			log.error("Error in handleEaVms1Update: eqt_id=" + eqt_id + ", pages=" + Arrays.toString(pages), ex);
		}
		return bitmap;
	}

	public static byte[] handleEaVms2Update(String eqt_id, PGSVMS_Page[] pages) {
		byte[] bitmap = null;
		try {
			bitmap = EaVmsHandling.generateVms2Bitmap(eqt_id, pages);
		} catch (Exception ex) {
			log.error("Error in handleEaVms2Update: eqt_id=" + eqt_id + ", pages=" + Arrays.toString(pages), ex);
		}
		return bitmap;
	}

	public static void handleEmasUpdate(HashMap<String, String> vmsMessageChangedEqtId) {
		ArrayList<FgVmsBitmap> bitmaps = new ArrayList<FgVmsBitmap>();

		long detTime = new Date().getTime();
		Iterator<Entry<String, String>> it = vmsMessageChangedEqtId.entrySet().iterator();
		while (it.hasNext()) {
			Entry<String, String> entry = it.next();
			byte[] result = handleEmasUpdate(entry.getKey(), entry.getValue());

			if (result != null) {
				bitmaps.add(new FgVmsBitmap(entry.getKey(), "EMAS", detTime,
						EmasVmsHandling.getVmsRoadName(entry.getKey()), result));
			}
		}

		if (bitmaps.size() > 0) {
			sendVmsBitmapsToDEM(bitmaps);
		}
	}

	private static byte[] handleEmasUpdate(String eqt_id, String type) {
		byte[] result = null;
		try {
			if (eqt_id.contains("fake")) {
				log.warn("Ignoring emas fake equipment=" + eqt_id);
				return result;
			}

			if ("VMS".equals(type)) {
				result = handleEmasTidUpdate(eqt_id);
			} else if ("TTD".equals(type)) {
				result = handleEmasTtdUpdate(eqt_id);
			} else if ("TMD".equals(type)) {
				result = handleEmasTmdUpdate(eqt_id);
			} else if ("TED".equals(type)) {
				result = handleEmasTedUpdate(eqt_id);
			} else {
				log.warn("Unknown type=" + type);
			}
		} catch (Exception ex) {
			log.error("Error in handleEmasUpdate: eqt_id=" + eqt_id + ", type=" + type, ex);
		}
		return result;
	}

	private static byte[] handleEmasTtdUpdate(String eqt_id) {
		byte[] result = null;
		try {
			result = EmasVmsHandling.generateTtdBitmap(eqt_id);
		} catch (Exception ex) {
			log.error("Error in handleEmasTtdUpdate: eqt_id=" + eqt_id, ex);
		}
		return result;
	}

	private static byte[] handleEmasTedUpdate(String eqt_id) {
		byte[] result = null;
		try {
			result = EmasVmsHandling.generateTedBitmap(eqt_id);
		} catch (Exception ex) {
			log.error("Error in handleEmasTedUpdate: eqt_id=" + eqt_id, ex);
		}
		return result;
	}

	private static byte[] handleEmasTidUpdate(String eqt_id) {
		byte[] result = null;
		try {
			result = EmasVmsHandling.generateTidBitmap(eqt_id);
		} catch (Exception ex) {
			log.error("Error in handleEmasTidUpdate: eqt_id=" + eqt_id, ex);
		}
		return result;
	}

	private static byte[] handleEmasTmdUpdate(String eqt_id) {
		byte[] result = null;
		try {
			result = EmasVmsHandling.generateTmdBitmap(eqt_id);
		} catch (Exception ex) {
			log.error("Error in handleEmasTmdUpdate: eqt_id=" + eqt_id, ex);
		}
		return result;
	}

	public static void handleEmasFgVmsUpdate(long detectDate, String equipId, EMAS_VMS_Page[] pages) {
		try {
			byte[] result = null;
			String equipClass = GlobalVars.getClassID(equipId).toUpperCase();

			if (equipClass.startsWith("TTP")) {
				result = EmasFgVmsHandling.generateTtpBitmap(equipId, pages);
			} else if (equipClass.startsWith("TIP")) {
				result = EmasFgVmsHandling.generateTipBitmap(equipId, pages);
			} else if (equipClass.startsWith("TEP")) {
				result = EmasFgVmsHandling.generateTepBitmap(equipId, pages);
			} else if (equipClass.startsWith("TSP")) {
				result = EmasFgVmsHandling.generateTspBitmap(equipId, pages);
			} else if (equipClass.startsWith("TIC")) {
				result = EmasFgVmsHandling.generateTicBitmap(equipId, pages);
			} else {
				log.warn("Unknown equipId=" + equipId);
			}

			if (result != null) {
				sendVmsBitmapToDEM(new FgVmsBitmap(equipId, "EMAS", detectDate,
						EmasFgVmsHandling.getVmsRoadName(equipId), result));
			}
		} catch (Exception ex) {
			log.error("Error in handleEmasFgVmsUpdate: equipId=" + equipId, ex);
		}
	}

	public static void handleKpeSignboardDisplay(String equipId, long dateTime, String picCodeList, String textList) {
		try {
			byte[] result = null;
			if (equipId.startsWith("AVMS")) {
				result = KpeVmsHandling.generateAvmsBitmap(textList);
			} else if (equipId.startsWith("EVMS")) {
				result = KpeVmsHandling.generateEvmsBitmap(textList);
			} else if (equipId.startsWith("VMS")) {
				result = KpeVmsHandling.generateVmsBitmap(textList);
			} else if (equipId.startsWith("TID")) {
				result = KpeVmsHandling.generateTidBitmap(picCodeList, textList);
			} else {
				log.warn("Unknown equipId=" + equipId);
			}

			if (result != null) {
				sendVmsBitmapToDEM(
						new FgVmsBitmap(equipId, "KPE/MCE", dateTime, KpeVmsHandling.getVmsRoadName(equipId), result));
			}
		} catch (Exception ex) {
			log.error("Error in handleKpeSignboardDisplay: equipId=" + equipId, ex);
		}
	}

	public static void handleMceSignboardImage(String equipId, byte[] image) {
		sendVmsBitmapToDEM(new FgVmsBitmap(equipId, "KPE/MCE", System.currentTimeMillis(),
				KpeVmsHandling.getVmsRoadName(equipId), image));
	}

	public static void handleStVmsUpdate(String eqtId, long dateTime) {
		try {
			byte[] result = null;
			if (eqtId.startsWith("AVMS")) {
				result = StVmsHandling.generateAvmsBitmap(eqtId);
			} else if (eqtId.startsWith("EVMS")) {
				result = StVmsHandling.generateEvmsBitmap(eqtId);
			} else if (eqtId.startsWith("TMD")) {
				result = StVmsHandling.generateTmdBitmap(eqtId);
			} else {
				log.warn("Unknown eqtId=" + eqtId);
			}

			if (result != null) {
				sendVmsBitmapToDEM(new FgVmsBitmap(eqtId, "ST", dateTime, StVmsHandling.getVmsRoadName(eqtId), result));
			}
		} catch (Exception ex) {
			log.error("Error in handleStVmsUpdate: eqtId=" + eqtId, ex);
		}
	}

	public static void sendVmsBitmapToDEM(FgVmsBitmap bitmap) {
		ArrayList<FgVmsBitmap> list = new ArrayList<FgVmsBitmap>();
		list.add(bitmap);
		sendVmsBitmapsToDEM(list);
	}

	public static void sendVmsBitmapsToDEM(ArrayList<FgVmsBitmap> bitmaps) {
		for (Iterator<FgVmsBitmap> iterator = bitmaps.iterator(); iterator.hasNext();) {
			FgVmsBitmap bitmap = iterator.next();
			if (bitmap.image == null) {
				iterator.remove();
			}
		}

		if (bitmaps.size() > 0) {
			CorbaClientDEM.OD_FG_VMS_BITMAP(bitmaps.toArray(new FgVmsBitmap[0]));
		}
	}

}
