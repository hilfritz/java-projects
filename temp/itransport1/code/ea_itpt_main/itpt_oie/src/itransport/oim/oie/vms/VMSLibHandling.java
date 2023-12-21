package itransport.oim.oie.vms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;

import itransport.Eac_Config_VMS_Lib;
import itransport.Pgs_Config_VMS_Lib;
import itransport.ST_VMS_Type;
import itransport.T_CVMS;
import itransport.T_RVMS;
import itransport.T_ST_VMS;
import itransport.T_TED;
import itransport.T_TEP;
import itransport.T_TIC;
import itransport.T_TID;
import itransport.T_TIP;
import itransport.T_TMD;
import itransport.T_TSP;
import itransport.T_TTD;
import itransport.T_TTP;
import itransport.T_VMS1;
import itransport.T_VMS2;
import itransport.VMSLibGeneralStruct;
import itransport.VMSMsgCateStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_VMS_Default_Msg;
import itransport.oim.oie.db.ope.DB_VMS_Lib;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.iw.UserLogHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class is the implementation of VMS library read/write/update
 * and the synchronization with EMAS database via EMAS interface2
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class VMSLibHandling {
	private static Logger log = Logger.getLogger(VMSLibHandling.class);

	/**
	 * Replaces existing VMS Library with the list given. Will sync with EMAS
	 * database. As the comms with EMAS requires that the messages be grouped into
	 * <vmstype + eway + cate>, the parsing will shift the incoming stringlist into
	 * buckets using the above key. In each bucket, there will be an unknown number
	 * of items.
	 * 
	 * This will be implemented using a hashtable of List, where hash key is the
	 * above key, and List contains a list of the objects.
	 * 
	 * @param userID User initiating the import
	 * @param list   The list of VMS Library items.
	 * @return true on success
	 */
	// t private static final String fileNameImport = "VMSreadListImport.txt";//
	// testing

	@SuppressWarnings("unchecked")
	public static boolean libraryImport(String userID, String[] list) {
		log.debug("VMSLibHandling.libraryImport() START");
		// 0) check if EMAS database is ok
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return false; // to indicate an error for the planID generated
		}
		// 0) check for valid userID
		UserProfile userProfile = UserLogHandling.retrieveUserProfile(userID);
		if (userProfile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return false;
		}

		try {
			// 1) read from stringlist and translate into structure
			log.debug("Total list has [" + list.length + "] items");
			Map<String, List<? extends org.omg.CORBA.portable.IDLEntity>> ht = new HashMap<String, List<? extends org.omg.CORBA.portable.IDLEntity>>();
			String item = null;
			for (int i = 0; i < list.length; i++) {
				item = list[i];
				if (item.equals("")) {
					continue;
				}
				// --- TID ---
				if (isTID(item)) {
					T_TID tid = getTIDStruct(item);
					String key = getKey(tid);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TID>());
					}
					((List<T_TID>) ht.get(key)).add(tid);
				}
				// --- TMD ---
				else if (isTMD(item)) {
					T_TMD tmd = getTMDStruct(item);
					String key = getKey(tmd);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TMD>());
					}
					((List<T_TMD>) ht.get(key)).add(tmd);
				}
				// --- TED ---
				else if (isTED(item)) {
					T_TED ted = getTEDStruct(item);
					String key = getKey(ted);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TED>());
					}
					((List<T_TED>) ht.get(key)).add(ted);
				}
				// --- TTD ---
				else if (isTTD(item)) {
					T_TTD ttd = getTTDStruct(item);
					String key = getKey(ttd);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TTD>());
					}
					((List<T_TTD>) ht.get(key)).add(ttd);
				} else if (isTIP(item)) {
					T_TIP tip = getTIPStruct(item);
					String key = getKey(tip);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TIP>());
					}
					((List<T_TIP>) ht.get(key)).add(tip);
				} else if (isTEP(item)) {
					T_TEP tep = getTEPStruct(item);
					String key = getKey(tep);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TEP>());
					}
					((List<T_TEP>) ht.get(key)).add(tep);
				} else if (isTTP(item)) {
					T_TTP ttp = getTTPStruct(item);
					String key = getKey(ttp);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TTP>());
					}
					((List<T_TTP>) ht.get(key)).add(ttp);
				} else if (isTSP(item)) {
					T_TSP tsp = getTSPStruct(item);
					String key = getKey(tsp);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TSP>());
					}
					((List<T_TSP>) ht.get(key)).add(tsp);
				} else if (isTIC(item)) {
					T_TIC tic = getTICStruct(item);
					String key = getKey(tic);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_TIC>());
					}
					((List<T_TIC>) ht.get(key)).add(tic);
				}
				// --- Any kind of ST_VMS ---
				else if (isST_VMS(item)) {
					// ST_VMS_TypeHolder vmsType = new ST_VMS_TypeHolder();
					T_ST_VMS stvms = getST_VMSStruct(item);
					// String key = getKey(vmsType.value, stvms);
					log.debug(i + "-" + item);
					String key = getKey(stvms.VMS_Type, stvms);
					log.debug("key: " + key);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_ST_VMS>());
					}
					((List<T_ST_VMS>) ht.get(key)).add(stvms);

				} else if (isRVMS(item)) {
					T_RVMS rvms = getRVMSStruct(item);
					String key = getKey(rvms);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_RVMS>());
					}
					((List<T_RVMS>) ht.get(key)).add(rvms);

				} else if (isCVMS(item)) {
					T_CVMS cvms = getCVMSStruct(item);
					String key = getKey(cvms);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_CVMS>());
					}
					((List<T_CVMS>) ht.get(key)).add(cvms);

				} else if (isVMS1(item)) {
					T_VMS1 vms = getVMS1Struct(item);
					String key = getKey(vms);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_VMS1>());
					}
					((List<T_VMS1>) ht.get(key)).add(vms);

				} else if (isVMS2(item)) {
					T_VMS2 vms = getVMS2Struct(item);
					String key = getKey(vms);

					if (ht.get(key) == null) {
						ht.put(key, new ArrayList<T_VMS2>());
					}
					((List<T_VMS2>) ht.get(key)).add(vms);
				}

				else {
					// Others
					// t Utilities.logToFile(fileNameImport, true,
					// "ERROR- can't interpret:"+item);// testing
					log.debug("VMSLisHandling.libraryImport(), Unable to intepret string [" + item
							+ "]as either TID, TED, TMD or TTD.");
				}
			} // end for

			// 2) erase from DB and update, and inform EMAS
			for (String key : ht.keySet()) {
				List<T_TID> vtr = (List<T_TID>) ht.get(key); // List of vms-items
				int ewayCode;
				int catLabel;
				int itemsUpdated;

				if (isTID(key)) {
					T_TID[] array = vtr.toArray(new T_TID[0]);
					ewayCode = array[0].expway_code;
					catLabel = array[0].category_label;
					// update database
					log.debug("VMSLibHandling.libraryImport(), to update TID, cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTID((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTMD(key)) {
					T_TMD[] array = vtr.toArray(new T_TMD[0]);
					ewayCode = array[0].expway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TMD, cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTMD((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTED(key)) {
					T_TED[] array = vtr.toArray(new T_TED[0]);
					ewayCode = array[0].expway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TED, cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTED((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTTD(key)) {
					T_TTD[] array = vtr.toArray(new T_TTD[0]);
					ewayCode = array[0].expway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TTD, cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTTD((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isST_VMS(key)) {
					T_ST_VMS[] array = vtr.toArray(new T_ST_VMS[0]);
					ewayCode = array[0].Expway_Code;
					catLabel = array[0].Category_Label;
					// update database
					log.debug("VMSLibHandling.libraryImport(), to update AVMS, cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceST_VMS(array[0].VMS_Type, (short) ewayCode, catLabel, array);
					// inform ST
					if (itemsUpdated > 0) {
						informST(userProfile, array[0].VMS_Type, ewayCode, catLabel, array);
					}
				} else if (isTIP(key)) {
					T_TIP[] array = vtr.toArray(new T_TIP[0]);
					ewayCode = array[0].eway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TIP [eway=" + ewayCode + "; category="
							+ catLabel + "], cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTIP((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTEP(key)) {
					T_TEP[] array = vtr.toArray(new T_TEP[0]);
					ewayCode = array[0].eway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TEP [eway=" + ewayCode + "; category="
							+ catLabel + "], cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTEP((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTTP(key)) {
					T_TTP[] array = vtr.toArray(new T_TTP[0]);
					ewayCode = array[0].eway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TTP [eway=" + ewayCode + "; category="
							+ catLabel + "], cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTTP((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTSP(key)) {
					T_TSP[] array = vtr.toArray(new T_TSP[0]);
					ewayCode = array[0].eway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TSP [eway=" + ewayCode + "; category="
							+ catLabel + "], cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTSP((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isTIC(key)) {
					T_TIC[] array = vtr.toArray(new T_TIC[0]);
					ewayCode = array[0].eway_code;
					catLabel = array[0].category_label;
					// update datbase
					log.debug("VMSLibHandling.libraryImport(), to update TIC [eway=" + ewayCode + "; category="
							+ catLabel + "], cnt=" + array.length);
					itemsUpdated = DB_VMS_Lib.replaceTIC((short) ewayCode, catLabel, array);
					// inform EMAS
					if (itemsUpdated > 0) {
						informEMAS(userProfile, ewayCode, catLabel, array);
					}
				} else if (isRVMS(key)) {
					T_RVMS[] array = vtr.toArray(new T_RVMS[0]);
					short eacCode = (short) array[0].eac_code;
					catLabel = array[0].category_label;
					log.debug("VMSLibHandling.libraryImport(), to update RVMS, cnt=" + array.length);
					handleUpdateRVMS(userProfile.getUserID(), eacCode, catLabel, array);
				} else if (isCVMS(key)) {
					T_CVMS[] array = vtr.toArray(new T_CVMS[0]);
					short eacCode = (short) array[0].eac_code;
					catLabel = array[0].category_label;
					log.debug("VMSLibHandling.libraryImport(), to update CVMS, cnt=" + array.length);
					handleUpdateCVMS(userProfile.getUserID(), eacCode, catLabel, array);
				} else if (isVMS1(key)) {
					T_VMS1[] array = vtr.toArray(new T_VMS1[0]);
					short areaCode = (short) array[0].area_code;
					catLabel = array[0].category_label;
					log.debug("VMSLibHandling.libraryImport(), to update VMS1, cnt=" + array.length);
					handleUpdateVMS1(userProfile.getUserID(), areaCode, catLabel, array);
				} else if (isVMS2(key)) {
					T_VMS2[] array = vtr.toArray(new T_VMS2[0]);
					short areaCode = (short) array[0].area_code;
					catLabel = array[0].category_label;
					log.debug("VMSLibHandling.libraryImport(), to update VMS2, cnt=" + array.length);
					handleUpdateVMS2(userProfile.getUserID(), areaCode, catLabel, array);
				}
			} // end while

			// 3) log
			DB_His_Log.logOPECmd(userProfile, "VMS_LIB_IM", "", "");
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return false;
		}
		log.debug("VMSLibHandling.libraryImport() END");
		return true;
	} // end libraryImport()

	private static T_VMS1 getVMS1Struct(String item) throws Exception {
		T_VMS1 vms = new T_VMS1();
		String[] strList = item.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 5)
			throw new Exception("String format for VMS1 library item is invalid: " + item);

		int i = 0;
		String type = strList[i++];
		if (type != "PGS_VMS1")
			throw new Exception("String's equipment type is not VMS1: " + type);

		vms.area_code = Integer.valueOf(strList[i++]);
		vms.category_label = Integer.valueOf(strList[i++]);
		vms.seq_No = Integer.valueOf(strList[i++]);

		String lineStr = strList[i++];
		String[] lineList = lineStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (lineList.length != 6)
			throw new Exception("String format for VMS1 library item is invalid: " + item);
		vms.Line1 = lineList[0];
		vms.Line2 = lineList[1];
		vms.Line3 = lineList[2];
		vms.Line4 = lineList[3];
		vms.Line5 = lineList[4];
		vms.Line6 = lineList[5];

		return vms;
	}

	private static T_VMS2 getVMS2Struct(String item) throws Exception {
		T_VMS2 vms = new T_VMS2();
		String[] strList = item.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 5)
			throw new Exception("String format for VMS1 library item is invalid: " + item);

		int i = 0;
		String type = strList[i++];
		if (type != "PGS_VMS2")
			throw new Exception("String's equipment type is not VMS2: " + type);

		vms.area_code = Integer.valueOf(strList[i++]);
		vms.category_label = Integer.valueOf(strList[i++]);
		vms.seq_No = Integer.valueOf(strList[i++]);

		String lineStr = strList[i++];
		String[] lineList = lineStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (lineList.length != 3)
			throw new Exception("String format for VMS2 library item is invalid: " + item);
		vms.Line1 = lineList[0];
		vms.Line2 = lineList[1];
		vms.Line3 = lineList[2];

		return vms;
	}

	private static T_CVMS getCVMSStruct(String item) throws Exception {
		T_CVMS cvms = new T_CVMS();
		String[] strList = item.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 8)
			throw new Exception("String format for CVMS library item is invalid: " + item);

		int i = 0;
		String type = strList[i++];
		if (type != "EA_CVMS")
			throw new Exception("String's equipment type is not CVMS: " + type);

		cvms.eac_code = Integer.valueOf(strList[i++]);
		cvms.category_label = Integer.valueOf(strList[i++]);
		cvms.seq_No = Integer.valueOf(strList[i++]);
		cvms.Flashing = Short.valueOf(strList[i++]);

		String picCodeStr = strList[i++];
		String[] picCodeList = picCodeStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (picCodeList.length != 5)
			throw new Exception("String format for CVMS library item is invalid: " + item);
		cvms.PicCode1 = Short.valueOf(picCodeList[0]);
		cvms.PicCode2 = Short.valueOf(picCodeList[1]);
		cvms.PicCode3 = Short.valueOf(picCodeList[2]);
		cvms.PicCode4 = Short.valueOf(picCodeList[3]);
		cvms.PicCode5 = Short.valueOf(picCodeList[4]);

		String lineColorStr = strList[i++];
		String[] lineColorList = lineColorStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (lineColorList.length != 6)
			throw new Exception("String format for CVMS library item is invalid: " + item);
		cvms.LineColor1 = lineColorList[0];
		cvms.LineColor2 = lineColorList[1];
		cvms.LineColor3 = lineColorList[2];
		cvms.LineColor4 = lineColorList[3];
		cvms.LineColor5 = lineColorList[4];
		cvms.LineColor6 = lineColorList[5];

		String lineStr = strList[i++];
		String[] lineList = lineStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (lineList.length != 6)
			throw new Exception("String format for CVMS library item is invalid: " + item);
		cvms.Line1 = lineList[0];
		cvms.Line2 = lineList[1];
		cvms.Line3 = lineList[2];
		cvms.Line4 = lineList[3];
		cvms.Line5 = lineList[4];
		cvms.Line6 = lineList[5];

		return cvms;
	}

	private static T_RVMS getRVMSStruct(String item) throws Exception {
		T_RVMS rvms = new T_RVMS();
		String[] strList = item.split(Pattern.quote(GlobalVars.getTokenDelimiter()), -1);
		if (strList.length != 8)
			throw new Exception("String format for RVMS library item is invalid: " + item);

		int i = 0;
		String type = strList[i++];
		if (type != "EA_RVMS")
			throw new Exception("String's equipment type is not RVMS: " + type);

		rvms.eac_code = Integer.valueOf(strList[i++]);
		rvms.category_label = Integer.valueOf(strList[i++]);
		rvms.seq_No = Integer.valueOf(strList[i++]);
		rvms.Flashing = Short.valueOf(strList[i++]);

		String picCodeStr = strList[i++];
		String[] picCodeList = picCodeStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (picCodeList.length != 5)
			throw new Exception("String format for RVMS library item is invalid: " + item);
		rvms.PicCode1 = Short.valueOf(picCodeList[0]);
		rvms.PicCode2 = Short.valueOf(picCodeList[1]);
		rvms.PicCode3 = Short.valueOf(picCodeList[2]);
		rvms.PicCode4 = Short.valueOf(picCodeList[3]);
		rvms.PicCode5 = Short.valueOf(picCodeList[4]);

		String lineColorStr = strList[i++];
		String[] lineColorList = lineColorStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (lineColorList.length != 6)
			throw new Exception("String format for RVMS library item is invalid: " + item);
		rvms.LineColor1 = lineColorList[0];
		rvms.LineColor2 = lineColorList[1];
		rvms.LineColor3 = lineColorList[2];
		rvms.LineColor4 = lineColorList[3];
		rvms.LineColor5 = lineColorList[4];
		rvms.LineColor6 = lineColorList[5];

		String lineStr = strList[i++];
		String[] lineList = lineStr.split(Pattern.quote(GlobalVars.getLineDelimiter()), -1);
		if (lineList.length != 6)
			throw new Exception("String format for RVMS library item is invalid: " + item);
		rvms.Line1 = lineList[0];
		rvms.Line2 = lineList[1];
		rvms.Line3 = lineList[2];
		rvms.Line4 = lineList[3];
		rvms.Line5 = lineList[4];
		rvms.Line6 = lineList[5];

		return rvms;
	}

	private static boolean isRVMS(String item) {
		return item.substring(0, 7).equals("EA_RVMS");
	}

	private static boolean isCVMS(String item) {
		return item.substring(0, 7).equals("EA_CVMS");
	}

	private static boolean isVMS1(String item) {
		return item.substring(0, 8).equals("PGS_VMS1");
	}

	private static boolean isVMS2(String item) {
		return item.substring(0, 8).equals("PGS_VMS2");
	}

	// ---- utilities for intepreting records for import

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TID[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TID(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TID[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TED[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TED(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TED[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TMD[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TMD(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TMD[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TTD[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TTD(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TTD[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TIP[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TIP(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TIP[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TEP[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TEP(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TEP[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TTP[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TTP(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TTP[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TSP[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TSP(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TSP[]" + LogString.toString(array));
		}
	}

	private static void informEMAS(UserProfile userProfile, int ewayCode, int catLabel, T_TIC[] array) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TIC(ewayCode, catLabel, GlobalVars.getRunningMode(), array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetVMS", "TIC[]" + LogString.toString(array));
		}
	}

	private static void informST(UserProfile userProfile, ST_VMS_Type vmsType, int ewayCode, int catLabel,
			T_ST_VMS[] array) {
		int ret = CorbaClientST.OS_VMSLibrary_Update(vmsType, (short) catLabel, (short) ewayCode, array);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			ErrorHandling.ST_DBSync_Error(userProfile, "OS_VMSLibrary_Update",
					"VMS[" + vmsType.toString() + "]" + LogString.toString(array));
		}
	}

	private static boolean isST_VMS(String item) {
		return (item.startsWith(ST_VMS_Type.ST_AVMS.toString()) || item.startsWith(ST_VMS_Type.ST_EVMS.toString())
				|| item.startsWith(ST_VMS_Type.ST_TMD.toString()));
	}

	private static boolean isTID(String item) {
		return item.substring(0, 3).equals("VMS");
	}

	private static boolean isTED(String item) {
		return item.substring(0, 3).equals("TED");
	}

	private static boolean isTTD(String item) {
		return item.substring(0, 3).equals("TTD");
	}

	private static boolean isTMD(String item) {
		return item.substring(0, 3).equals("TMD");
	}

	private static boolean isTIP(String item) {
		return item.substring(0, 3).equals("TIP");
	}

	private static boolean isTEP(String item) {
		return item.substring(0, 3).equals("TEP");
	}

	private static boolean isTTP(String item) {
		return item.substring(0, 3).equals("TTP");
	}

	private static boolean isTSP(String item) {
		return item.substring(0, 3).equals("TSP");
	}

	private static boolean isTIC(String item) {
		return item.substring(0, 3).equals("TIC");
	}

	private static String getKey(T_TID item) {
		return "VMS" + item.expway_code + item.category_label;
	}

	private static String getKey(T_TED item) {
		return "TED" + item.expway_code + item.category_label;
	}

	private static String getKey(T_TMD item) {
		return "TMD" + item.expway_code + item.category_label;
	}

	private static String getKey(T_TTD item) {
		return "TTD" + item.expway_code + item.category_label;
	}

	private static String getKey(ST_VMS_Type vmsType, T_ST_VMS item) {
		return vmsType.toString() + item.Expway_Code + item.Category_Label;
	}

	private static String getKey(T_RVMS item) {
		return "EA_RVMS" + item.eac_code + item.category_label;
	}

	private static String getKey(T_CVMS item) {
		return "EA_CVMS" + item.eac_code + item.category_label;
	}

	private static String getKey(T_VMS1 item) {
		return "PGS_VMS1" + item.area_code + item.category_label;
	}

	private static String getKey(T_VMS2 item) {
		return "PGS_VMS2" + item.area_code + item.category_label;
	}

	private static String getKey(T_TIP item) {
		return "TIP" + item.eway_code + item.category_label;
	}

	private static String getKey(T_TEP item) {
		return "TEP" + item.eway_code + item.category_label;
	}

	private static String getKey(T_TTP item) {
		return "TTP" + item.eway_code + item.category_label;
	}

	private static String getKey(T_TSP item) {
		return "TSP" + item.eway_code + item.category_label;
	}

	private static String getKey(T_TIC item) {
		return "TIC" + item.eway_code + item.category_label;
	}

	private static T_TID getTIDStruct(String item) throws Exception {
		T_TID tid = new T_TID();

		// intepreting the string
		// -> vmsType | ewayCode | categoryLabel | seqNo | message | inhibition

		try {
			StringTokenizer st = new StringTokenizer(item, "|");
			if (st.countTokens() != 6) {
				throw new Exception("Bad structure - not able to convert to TID structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("VMS")) {
				throw new Exception("Bad structure - not able to convert non TID item to TID structure.");
			}
			tid.expway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			tid.category_label = Integer.parseInt(st.nextToken()); // 3)
			// category
			// label
			tid.seq_No = Integer.parseInt(st.nextToken()); // 4) seq No
			String message = st.nextToken(); // 5) message - for further
			// breakdown
			tid.Inhibition = Integer.parseInt(st.nextToken()); // 6) inhibition

			// intepreting the message
			// -> picCode , flashing , line1 / line1A , line2 / line 2A
			String line1, line2;
			StringTokenizer stMsg = new StringTokenizer(message);
			tid.GraphicCode = Short.parseShort(stMsg.nextToken(",")); // 1) pic
			// Code
			tid.Flashing = Short.parseShort(stMsg.nextToken(",")); // 2)
			// flashing
			if (stMsg.hasMoreTokens()) {
				line1 = stMsg.nextToken(","); // 3) line1 (line1/line1A)
			} else {
				line1 = "";
			}
			if (stMsg.hasMoreTokens()) {
				line2 = stMsg.nextToken(); // 4) line2 (line2/line2A)
			} else {
				line2 = "";
			}

			StringTokenizer stLine1 = new StringTokenizer(line1, "/");
			if (stLine1.hasMoreTokens()) {
				tid.Line1 = stLine1.nextToken();
			} else {
				tid.Line1 = "";
			}
			if (stLine1.hasMoreTokens()) {
				tid.Line1A = stLine1.nextToken();
			} else {
				tid.Line1A = "";
			}

			StringTokenizer stLine2 = new StringTokenizer(line2, "/");
			if (stLine2.hasMoreTokens()) {
				tid.Line2 = stLine2.nextToken();
			} else {
				tid.Line2 = "";
			}
			if (stLine2.hasMoreTokens()) {
				tid.Line2A = stLine2.nextToken();
			} else {
				tid.Line2A = "";
			}

			// tid.Line1 = stMsg.nextToken("/"); // 3) line1
			// tid.Line1A = stMsg.nextToken(","); // 4) line1a
			// tid.Line2 = stMsg.nextToken("/"); // 5) line 2
			// // in case last item is empty
			// if (stMsg.hasMoreTokens()) {
			// tid.Line2A = stMsg.nextToken(); // 6) line 2a
			// }
			// else {
			// tid.Line2A = "";
			// }
		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TID-Bad structure:"+item);//
			// testing
			throw e;
		}
		return tid;
	} // end getTIDStruct

	private static T_TMD getTMDStruct(String item) throws Exception {
		T_TMD tmd = new T_TMD();

		// intepreting the string
		// -> vmsType | ewayCode | categoryLabel | seqNo | message | inhibition
		try {
			StringTokenizer st = new StringTokenizer(item, "|");
			if (st.countTokens() != 6) {
				throw new Exception("Bad structure - not able to convert to TID structure.");
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TMD")) {
				throw new Exception("Bad structure - not able to convert non TID item to TID structure.");
			}
			tmd.expway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			tmd.category_label = Integer.parseInt(st.nextToken()); // 3)
			// category
			// label
			tmd.seq_No = Integer.parseInt(st.nextToken()); // 4) seq No
			String message = st.nextToken(); // 5) message - for further
			// breakdown
			tmd.Inhibition = Integer.parseInt(st.nextToken()); // 6) inhibition

			// intepreting the message
			// -> picCode , flashing , line1 / line1A , line2 / line 2A
			String line1, line2;
			StringTokenizer stMsg = new StringTokenizer(message);
			tmd.GraphicCode = Short.parseShort(stMsg.nextToken(",")); // 1) pic
			// Code
			tmd.Flashing = Short.parseShort(stMsg.nextToken(",")); // 2)
			// flashing
			if (stMsg.hasMoreTokens()) {
				line1 = stMsg.nextToken(","); // 3) line1 (line1/line1A)
			} else {
				line1 = "";
			}
			if (stMsg.hasMoreTokens()) {
				line2 = stMsg.nextToken(); // 4) line2 (line2/line2A)
			} else {
				line2 = "";
			}

			StringTokenizer stLine1 = new StringTokenizer(line1, "/");
			if (stLine1.hasMoreTokens()) {
				tmd.Line1 = stLine1.nextToken();
			} else {
				tmd.Line1 = "";
			}
			if (stLine1.hasMoreTokens()) {
				tmd.Line1A = stLine1.nextToken();
			} else {
				tmd.Line1A = "";
			}

			StringTokenizer stLine2 = new StringTokenizer(line2, "/");
			if (stLine2.hasMoreTokens()) {
				tmd.Line2 = stLine2.nextToken();
			} else {
				tmd.Line2 = "";
			}
			if (stLine2.hasMoreTokens()) {
				tmd.Line2A = stLine2.nextToken();
			} else {
				tmd.Line2A = "";
			}

			// tmd.Line1 = stMsg.nextToken("/"); // 3) line1
			// tmd.Line1A = stMsg.nextToken(","); // 4) line1a
			// tmd.Line2 = stMsg.nextToken("/"); // 5) line 2
			// // in case last item is empty
			// if (stMsg.hasMoreTokens()) {
			// tmd.Line2A = stMsg.nextToken(); // 6) line 2a
			// }
			// else {
			// tmd.Line2A = "";
			// }
		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TMD-Bad structure:"+item);//
			// testing
			throw e;
		}
		return tmd;
	} // end getT_TMDStruct

	private static T_TED getTEDStruct(String item) throws Exception {
		T_TED ted = new T_TED();

		// intepreting the string
		// -> vmsType | ewayCode | categoryLabel | seqNo | message | inhibition
		try {
			StringTokenizer st = new StringTokenizer(item, "|");
			if (st.countTokens() != 6) {
				throw new Exception("Bad structure - not able to convert to TID structure.");
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TED")) {
				throw new Exception("Bad structure - not able to convert non TID item to TID structure.");
			}
			ted.expway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			ted.category_label = Integer.parseInt(st.nextToken()); // 3)
			// category
			// label
			ted.seq_No = Integer.parseInt(st.nextToken()); // 4) seq No
			String message = st.nextToken(); // 5) message - for further
			// breakdown
			ted.Inhibition = Integer.parseInt(st.nextToken()); // 6) inhibition

			// intepreting the message
			// -> line1 / line1A , line2 / line 2A , line3 / line3A
			String line1, line2, line3;
			StringTokenizer stMsg = new StringTokenizer(message);
			if (stMsg.hasMoreTokens()) {
				line1 = stMsg.nextToken(","); // 1) line1 (line1/line1A)
			} else {
				line1 = "";
			}
			if (stMsg.hasMoreTokens()) {
				line2 = stMsg.nextToken(","); // 2) line2 (line2/line2A)
			} else {
				line2 = "";
			}
			if (stMsg.hasMoreTokens()) {
				line3 = stMsg.nextToken(); // 3) line3 (line3/line3A)
			} else {
				line3 = "";
			}

			StringTokenizer stLine1 = new StringTokenizer(line1, "/");
			if (stLine1.hasMoreTokens()) {
				ted.Line1 = stLine1.nextToken();
			} else {
				ted.Line1 = "";
			}
			if (stLine1.hasMoreTokens()) {
				ted.Line1A = stLine1.nextToken();
			} else {
				ted.Line1A = "";
			}

			StringTokenizer stLine2 = new StringTokenizer(line2, "/");
			if (stLine2.hasMoreTokens()) {
				ted.Line2 = stLine2.nextToken();
			} else {
				ted.Line2 = "";
			}
			if (stLine2.hasMoreTokens()) {
				ted.Line2A = stLine2.nextToken();
			} else {
				ted.Line2A = "";
			}

			StringTokenizer stLine3 = new StringTokenizer(line3, "/");
			if (stLine3.hasMoreTokens()) {
				ted.Line3 = stLine3.nextToken();
			} else {
				ted.Line3 = "";
			}
			if (stLine3.hasMoreTokens()) {
				ted.Line3A = stLine3.nextToken();
			} else {
				ted.Line3A = "";
			}

			// ted.Line1 = stMsg.nextToken("/"); // 1) line1
			// ted.Line1A = stMsg.nextToken(","); // 2) line1a
			// ted.Line2 = stMsg.nextToken("/"); // 3) line 2
			// ted.Line2A = stMsg.nextToken(","); // 4) line 2a
			// ted.Line3 = stMsg.nextToken("/"); // 5) line 3
			// // in case last item is empty
			// if (stMsg.hasMoreTokens()) {
			// ted.Line3A = stMsg.nextToken(); // 6) line 3a
			// }
			// else {
			// ted.Line3A = "";
			// }
		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TED-Bad structure:"+item);//
			// testing
			throw e;
		}
		return ted;
	} // end getTEDStruct

	private static T_TTD getTTDStruct(String item) throws Exception {
		T_TTD ttd = new T_TTD();

		// intepreting the string
		// -> vmsType | ewayCode | categoryLabel | seqNo | message | inhibition
		try {
			StringTokenizer st = new StringTokenizer(item, "|");
			if (st.countTokens() != 6) {
				throw new Exception("Bad structure - not able to convert to TID structure.: [" + item + "]");
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TTD")) {
				throw new Exception("Bad structure - not able to convert non TID item to TID structure.");
			}
			ttd.expway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			ttd.category_label = Integer.parseInt(st.nextToken()); // 3)
			// category
			// label
			ttd.seq_No = Integer.parseInt(st.nextToken()); // 4) seq No
			String message = st.nextToken(); // 5) message - for further
			// breakdown
			ttd.Inhibition = Integer.parseInt(st.nextToken()); // 6) inhibition

			// intepreting the message
			// -> line1 / line1A / line1b
			String line1;
			StringTokenizer stMsg = new StringTokenizer(message);
			line1 = stMsg.nextToken(","); // 1) line1 (line1/line1A/line1B)

			StringTokenizer stLine1 = new StringTokenizer(line1, "/");
			if (stLine1.hasMoreTokens()) {
				ttd.Line1 = stLine1.nextToken();
			} else {
				ttd.Line1 = "";
			}
			if (stLine1.hasMoreTokens()) {
				ttd.Line1A = stLine1.nextToken();
			} else {
				ttd.Line1A = "";
			}
			if (stLine1.hasMoreTokens()) {
				ttd.Line1B = stLine1.nextToken();
			} else {
				ttd.Line1B = "";
			}

			// ttd.Line1 = stMsg.nextToken("/"); // 1) line1
			// // in case last item is empty
			// if (stMsg.hasMoreTokens()) {
			// ttd.Line1A = stMsg.nextToken("/"); // 2) line1a
			// }
			// else {
			// ttd.Line1A = "";
			// // in case last item is empty
			// }
			// if (stMsg.hasMoreTokens()) {
			// ttd.Line1B = stMsg.nextToken(); // 3) line 1b
			// }
			// else {
			// ttd.Line1B = "";
			// }
		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TTD-Bad structure:"+item);//
			// testing
			throw e;
		}
		return ttd;
	} // end getTTDStruct

	private static T_ST_VMS getST_VMSStruct(String item) throws Exception {
		T_ST_VMS vms = new T_ST_VMS();
		// intepreting the string
		// -> vmsType | ewayCode | categoryLabel | seqNo | message | inhibition
		// |flag |flash

		try {
			StringTokenizer st = new StringTokenizer(item, "|");
			if (st.countTokens() != 8) {
				throw new Exception("Bad structure - not able to convert to ST_VMSStruct structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			ST_VMS_Type stvmsType = null;
			if (ST_VMS_Type.ST_AVMS.toString().equalsIgnoreCase(vmsType)) {
				stvmsType = ST_VMS_Type.ST_AVMS;
			} else if (ST_VMS_Type.ST_EVMS.toString().equalsIgnoreCase(vmsType)) {
				stvmsType = ST_VMS_Type.ST_EVMS;
			} else if (ST_VMS_Type.ST_TMD.toString().equalsIgnoreCase(vmsType)) {
				stvmsType = ST_VMS_Type.ST_TMD;
			} else {
				throw new Exception("Bad structure - not able to convert non ST_VMSStruct item to SVMS structure.");
			}
			vms.VMS_Type = stvmsType;
			vms.Expway_Code = Integer.parseInt(st.nextToken()); // 2) eway code
			vms.Category_Label = Integer.parseInt(st.nextToken()); // 3)
			// category
			// label
			vms.Seq_No = Integer.parseInt(st.nextToken()); // 4) seq No
			String message = st.nextToken(); // 5) message -
			message = message.replace(',', '|');
			vms.Page_Msg = message;
			vms.Inhibition = Integer.parseInt(st.nextToken()); // 6) inhibition
			vms.Page_Flag = st.nextToken(); // 7) Page flag
			vms.Flash_Mode = st.nextToken(); // 8) Flash mode

		} catch (Exception e) {
			throw e;
		}
		return vms;
	} // end getST_VMSStruct

	private static T_TIP getTIPStruct(String item) throws Exception {
		T_TIP tip = new T_TIP();

		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		int requiredNumberOfField = 12;

		try {
			StringTokenizer st = new StringTokenizer(item, tokenDelim);
			if (st.countTokens() != requiredNumberOfField) {
				throw new Exception("Bad structure - not able to convert to TIP structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TIP")) {
				throw new Exception("Bad structure - not able to convert non TIP item to TIP structure.");
			}

			tip.eway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			tip.category_label = Integer.parseInt(st.nextToken()); // 3)
																	// category_label
			tip.Inhibition = Integer.parseInt(st.nextToken()); // 4) Inhibition
			tip.seq_No = Integer.parseInt(st.nextToken()); // 5) seq_No
			tip.templateId = Integer.parseInt(st.nextToken()); // 6) templateId

			String Lines = st.nextToken(); // 7) Lines
			StringTokenizer stLines = new StringTokenizer(Lines, lineDelim);
			String emptyString = "";
			tip.Line1 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tip.Line2 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tip.Line3 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tip.Line4 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tip.Line5 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tip.Line6 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;

			String LinesColor = st.nextToken(); // 8) Lines Color
			StringTokenizer stLinesColor = new StringTokenizer(LinesColor, lineDelim);
			tip.LineColor1 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tip.LineColor2 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tip.LineColor3 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tip.LineColor4 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tip.LineColor5 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tip.LineColor6 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;

			String PicCodes = st.nextToken(); // 9) Pic Codes
			StringTokenizer stPicCodes = new StringTokenizer(PicCodes, lineDelim);
			tip.PicCode1 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tip.PicCode2 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tip.PicCode3 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tip.PicCode4 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tip.PicCode5 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;

			tip.Flashing = Short.parseShort(st.nextToken()); // 10) Flashing
																// Mode
			tip.DisplayMode = Byte.parseByte(st.nextToken()); // 11) Display
																// Mode
			tip.ToggleMode = Byte.parseByte(st.nextToken()); // 12) Toggle Mode

		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TID-Bad structure:"+item);//
			// testing
			throw e;
		}
		return tip;
	} // end getTIPStruct

	private static T_TEP getTEPStruct(String item) throws Exception {
		T_TEP tep = new T_TEP();

		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		int requiredNumberOfField = 12;

		try {
			StringTokenizer st = new StringTokenizer(item, tokenDelim);
			if (st.countTokens() != requiredNumberOfField) {
				throw new Exception("Bad structure - not able to convert to TEP structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TEP")) {
				throw new Exception("Bad structure - not able to convert non TEP item to TEP structure.");
			}

			tep.eway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			tep.category_label = Integer.parseInt(st.nextToken()); // 3)
																	// category_label
			tep.Inhibition = Integer.parseInt(st.nextToken()); // 4) Inhibition
			tep.seq_No = Integer.parseInt(st.nextToken()); // 5) seq_No
			tep.templateId = Integer.parseInt(st.nextToken()); // 6) templateId

			String Lines = st.nextToken(); // 7) Lines
			StringTokenizer stLines = new StringTokenizer(Lines, lineDelim);
			String emptyString = "";
			tep.Line1 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tep.Line2 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tep.Line3 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tep.Line4 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tep.Line5 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tep.Line6 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;

			String LinesColor = st.nextToken(); // 8) Lines Color
			StringTokenizer stLinesColor = new StringTokenizer(LinesColor, lineDelim);
			tep.LineColor1 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tep.LineColor2 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tep.LineColor3 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tep.LineColor4 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tep.LineColor5 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tep.LineColor6 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;

			String PicCodes = st.nextToken(); // 9) Pic Codes
			StringTokenizer stPicCodes = new StringTokenizer(PicCodes, lineDelim);
			tep.PicCode1 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tep.PicCode2 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tep.PicCode3 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tep.PicCode4 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tep.PicCode5 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;

			tep.Flashing = Short.parseShort(st.nextToken()); // 10) Flashing
																// Mode
			tep.DisplayMode = Byte.parseByte(st.nextToken()); // 11) Display
																// Mode
			tep.ToggleMode = Byte.parseByte(st.nextToken()); // 12) Toggle Mode

		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TEP-Bad structure:"+item);//
			// testing
			throw e;
		}
		return tep;
	} // end getTEPStruct

	private static T_TTP getTTPStruct(String item) throws Exception {
		T_TTP ttp = new T_TTP();

		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		int requiredNumberOfField = 12;

		try {
			StringTokenizer st = new StringTokenizer(item, tokenDelim);
			if (st.countTokens() != requiredNumberOfField) {
				throw new Exception("Bad structure - not able to convert to TTP structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TTP")) {
				throw new Exception("Bad structure - not able to convert non TTP item to TTP structure.");
			}

			ttp.eway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			ttp.category_label = Integer.parseInt(st.nextToken()); // 3)
																	// category_label
			ttp.Inhibition = Integer.parseInt(st.nextToken()); // 4) Inhibition
			ttp.seq_No = Integer.parseInt(st.nextToken()); // 5) seq_No
			ttp.templateId = Integer.parseInt(st.nextToken()); // 6) templateId

			String Lines = st.nextToken(); // 7) Lines
			StringTokenizer stLines = new StringTokenizer(Lines, lineDelim);
			String emptyString = "";
			ttp.Line1 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			ttp.Line2 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			ttp.Line3 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			ttp.Line4 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			ttp.Line5 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			ttp.Line6 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;

			String LinesColor = st.nextToken(); // 8) Lines Color
			StringTokenizer stLinesColor = new StringTokenizer(LinesColor, lineDelim);
			ttp.LineColor1 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			ttp.LineColor2 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			ttp.LineColor3 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			ttp.LineColor4 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			ttp.LineColor5 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			ttp.LineColor6 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;

			String PicCodes = st.nextToken(); // 9) Pic Codes
			StringTokenizer stPicCodes = new StringTokenizer(PicCodes, lineDelim);
			ttp.PicCode1 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			ttp.PicCode2 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			ttp.PicCode3 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			ttp.PicCode4 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			ttp.PicCode5 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;

			ttp.Flashing = Short.parseShort(st.nextToken()); // 10) Flashing
																// Mode
			ttp.DisplayMode = Byte.parseByte(st.nextToken()); // 11) Display
																// Mode
			ttp.ToggleMode = Byte.parseByte(st.nextToken()); // 12) Toggle Mode

		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TTP-Bad structure:"+item);//
			// testing
			throw e;
		}
		return ttp;
	} // end getTTPStruct

	private static T_TSP getTSPStruct(String item) throws Exception {
		T_TSP tsp = new T_TSP();

		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		int requiredNumberOfField = 12;

		try {
			StringTokenizer st = new StringTokenizer(item, tokenDelim);
			if (st.countTokens() != requiredNumberOfField) {
				throw new Exception("Bad structure - not able to convert to TSP structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TSP")) {
				throw new Exception("Bad structure - not able to convert non TSP item to TSP structure.");
			}

			tsp.eway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			tsp.category_label = Integer.parseInt(st.nextToken()); // 3)
																	// category_label
			tsp.Inhibition = Integer.parseInt(st.nextToken()); // 4) Inhibition
			tsp.seq_No = Integer.parseInt(st.nextToken()); // 5) seq_No
			tsp.templateId = Integer.parseInt(st.nextToken()); // 6) templateId

			String Lines = st.nextToken(); // 7) Lines
			StringTokenizer stLines = new StringTokenizer(Lines, lineDelim);
			String emptyString = "";
			tsp.Line1 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tsp.Line2 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tsp.Line3 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tsp.Line4 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tsp.Line5 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tsp.Line6 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;

			String LinesColor = st.nextToken(); // 8) Lines Color
			StringTokenizer stLinesColor = new StringTokenizer(LinesColor, lineDelim);
			tsp.LineColor1 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tsp.LineColor2 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tsp.LineColor3 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tsp.LineColor4 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tsp.LineColor5 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tsp.LineColor6 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;

			String PicCodes = st.nextToken(); // 9) Pic Codes
			StringTokenizer stPicCodes = new StringTokenizer(PicCodes, lineDelim);
			tsp.PicCode1 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tsp.PicCode2 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tsp.PicCode3 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tsp.PicCode4 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tsp.PicCode5 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;

			tsp.Flashing = Short.parseShort(st.nextToken()); // 10) Flashing
																// Mode
			tsp.DisplayMode = Byte.parseByte(st.nextToken()); // 11) Display
																// Mode
			tsp.ToggleMode = Byte.parseByte(st.nextToken()); // 12) Toggle Mode

		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TSP-Bad structure:"+item);//
			// testing
			throw e;
		}
		return tsp;
	} // end getTSPStruct

	private static T_TIC getTICStruct(String item) throws Exception {
		T_TIC tic = new T_TIC();

		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		int requiredNumberOfField = 12;

		try {
			StringTokenizer st = new StringTokenizer(item, tokenDelim);
			if (st.countTokens() != requiredNumberOfField) {
				throw new Exception("Bad structure - not able to convert to TIC structure.:" + item);
			}
			String vmsType = st.nextToken(); // 1) vms type
			if (!vmsType.toUpperCase().equals("TIC")) {
				throw new Exception("Bad structure - not able to convert non TIC item to TIC structure.");
			}

			tic.eway_code = Integer.parseInt(st.nextToken()); // 2) eway code
			tic.category_label = Integer.parseInt(st.nextToken()); // 3)
																	// category_label
			tic.Inhibition = Integer.parseInt(st.nextToken()); // 4) Inhibition
			tic.seq_No = Integer.parseInt(st.nextToken()); // 5) seq_No
			tic.templateId = Integer.parseInt(st.nextToken()); // 6) templateId

			String Lines = st.nextToken(); // 7) Lines
			StringTokenizer stLines = new StringTokenizer(Lines, lineDelim);
			String emptyString = "";
			tic.Line1 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tic.Line2 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tic.Line3 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tic.Line4 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tic.Line5 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;
			tic.Line6 = stLines.hasMoreTokens() ? stLines.nextToken() : emptyString;

			String LinesColor = st.nextToken(); // 8) Lines Color
			StringTokenizer stLinesColor = new StringTokenizer(LinesColor, lineDelim);
			tic.LineColor1 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tic.LineColor2 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tic.LineColor3 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tic.LineColor4 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tic.LineColor5 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;
			tic.LineColor6 = stLinesColor.hasMoreTokens() ? stLinesColor.nextToken() : emptyString;

			String PicCodes = st.nextToken(); // 9) Pic Codes
			StringTokenizer stPicCodes = new StringTokenizer(PicCodes, lineDelim);
			tic.PicCode1 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tic.PicCode2 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tic.PicCode3 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tic.PicCode4 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;
			tic.PicCode5 = stPicCodes.hasMoreTokens() ? Short.parseShort(stPicCodes.nextToken()) : 0;

			tic.Flashing = Short.parseShort(st.nextToken()); // 10) Flashing
																// Mode
			tic.DisplayMode = Byte.parseByte(st.nextToken()); // 11) Display
																// Mode
			tic.ToggleMode = Byte.parseByte(st.nextToken()); // 12) Toggle Mode

		} catch (Exception e) {
			// Utilities.logToFile(fileName, true, "TIC-Bad structure:"+item);//
			// testing
			throw e;
		}
		return tic;
	} // end getTICStruct

	private static String getExportString(T_TID data) {
		String line1 = makeLine(data.Line1, data.Line1A, "");
		String line2 = makeLine(data.Line2, data.Line2A, "");

		StringBuffer sb = new StringBuffer();
		sb.append("VMS");
		sb.append("|"); // class name for TID is VMS
		sb.append(data.expway_code);
		sb.append("|");
		sb.append(data.category_label);
		sb.append("|");
		sb.append(data.seq_No);
		sb.append("|");
		sb.append(data.GraphicCode);
		sb.append(",");
		sb.append(data.Flashing);
		sb.append(",");
		sb.append(line1);
		sb.append(",");
		sb.append(line2);
		sb.append("|");
		sb.append(data.Inhibition);

		return sb.toString();
		// return "VMS" + "|" + // class name for TID is VMS
		// data.expway_code + "|" +
		// data.category_label + "|" +
		// data.seq_No + "|" +
		// data.GraphicCode + "," +
		// data.Flashing + "," +
		// data.Line1 + "/" +
		// data.Line1A + "," +
		// data.Line2 + "/" +
		// data.Line2A + "|" +
		// data.Inhibition;
	}

	private static String getExportString(T_TED data) {
		String line1 = makeLine(data.Line1, data.Line1A, "");
		String line2 = makeLine(data.Line2, data.Line2A, "");
		String line3 = makeLine(data.Line3, data.Line3A, "");

		StringBuffer sb = new StringBuffer();
		sb.append("TED");
		sb.append("|"); // class name is TED
		sb.append(data.expway_code);
		sb.append("|");
		sb.append(data.category_label);
		sb.append("|");
		sb.append(data.seq_No);
		sb.append("|");
		sb.append(line1);
		sb.append(",");
		sb.append(line2);
		sb.append(",");
		sb.append(line3);
		sb.append("|");
		sb.append(data.Inhibition);
		return sb.toString();
		// return "TED" + "|" +
		// data.expway_code + "|" +
		// data.category_label + "|" +
		// data.seq_No + "|" +
		// data.Line1 + "/" +
		// data.Line1A + "," +
		// data.Line2 + "/" +
		// data.Line2A + "," +
		// data.Line3 + "/" +
		// data.Line3A + "|" +
		// data.Inhibition;
	}

	private static String getExportString(T_TMD data) {
		String line1 = makeLine(data.Line1, data.Line1A, "");
		String line2 = makeLine(data.Line2, data.Line2A, "");

		StringBuffer sb = new StringBuffer();
		sb.append("TMD");
		sb.append("|"); // class name is TMD
		sb.append(data.expway_code);
		sb.append("|");
		sb.append(data.category_label);
		sb.append("|");
		sb.append(data.seq_No);
		sb.append("|");
		sb.append(data.GraphicCode);
		sb.append(",");
		sb.append(data.Flashing);
		sb.append(",");
		sb.append(line1);
		sb.append(",");
		sb.append(line2);
		sb.append("|");
		sb.append(data.Inhibition);

		return sb.toString();

		// return "TMD" + "|" +
		// data.expway_code + "|" +
		// data.category_label + "|" +
		// data.seq_No + "|" +
		// data.GraphicCode + "," +
		// data.Flashing + "," +
		// data.Line1 + "/" +
		// data.Line1A + "," +
		// data.Line2 + "/" +
		// data.Line2A + "|" +
		// data.Inhibition;
	}

	private static String getExportString(T_TTD data) {
		String line1 = makeLine(data.Line1, data.Line1A, data.Line1B);
		StringBuffer sb = new StringBuffer();
		sb.append("TTD");
		sb.append("|"); // class name is TTD
		sb.append(data.expway_code);
		sb.append("|");
		sb.append(data.category_label);
		sb.append("|");
		sb.append(data.seq_No);
		sb.append("|");
		sb.append(line1);
		sb.append("|");
		sb.append(data.Inhibition);

		return sb.toString();
		// return "TTD" + "|" +
		// data.expway_code + "|" +
		// data.category_label + "|" +
		// data.seq_No + "|" +
		// data.Line1 + "/" +
		// data.Line1A + "/" +
		// data.Line1B + "|" +
		// data.Inhibition;
	}

	private static String getExportString(T_ST_VMS data) {

		StringBuffer sb = new StringBuffer();

		String msg = data.Page_Msg.replace('|', ',');

		sb.append(data.VMS_Type.toString());
		sb.append("|"); // class name
		sb.append(data.Expway_Code);
		sb.append("|");
		sb.append(data.Category_Label);
		sb.append("|");
		sb.append(data.Seq_No);
		sb.append("|");
		sb.append(msg);
		sb.append("|");
		sb.append(data.Inhibition);
		sb.append("|");
		sb.append(data.Page_Flag);
		sb.append("|");
		sb.append(data.Flash_Mode);

		return sb.toString();
	}

	private static String makeLine(String a, String b, String c) {
		StringBuffer sb = new StringBuffer();
		sb.append(a);
		if (!(b == null || b.equals("") || (b.trim().length() == 0))) {
			sb.append("/");
			sb.append(b);
		}
		if (!(c == null || c.equals("") || (c.trim().length() == 0))) {
			sb.append("/");
			sb.append(c);
		}
		return sb.toString();
	} // end makeLine()

	// ----- end of utilities---

	/**
	 * Obtains existing VMS library
	 * 
	 * @param userID User making the export
	 * @return listing of VMS library. Null on error
	 */
	public static String[] libraryExport(String userID) {
		log.debug("VMSLibHandling.libraryExport() START");
		T_TID[] TIDList = null;
		T_TED[] TEDList = null;
		T_TMD[] TMDList = null;
		T_TTD[] TTDList = null;

		T_ST_VMS[] ST_AVMSList = null;
		T_ST_VMS[] ST_TMDList = null;
		T_ST_VMS[] ST_EVMSList = null;

		T_RVMS[] RVMSList = null;
		T_CVMS[] CVMSList = null;
		T_VMS1[] VMS1List = null;
		T_VMS2[] VMS2List = null;

		T_TIP[] TIPList = null;
		T_TEP[] TEPList = null;
		T_TTP[] TTPList = null;
		T_TSP[] TSPList = null;
		T_TIC[] TICList = null;

		List<String> vtr = new ArrayList<String>();
		String[] returnStruct = null;

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return null;
		}

		try {
			TIDList = DB_VMS_Lib.retrieveTID();
			log.debug("Total TID retrieved = [" + TIDList.length + "]");
			TEDList = DB_VMS_Lib.retrieveTED();
			log.debug("Total TED retrieved = [" + TEDList.length + "]");
			TMDList = DB_VMS_Lib.retrieveTMD();
			log.debug("Total TMD retrieved = [" + TMDList.length + "]");
			TTDList = DB_VMS_Lib.retrieveTTD();
			log.debug("Total TTD retrieved = [" + TTDList.length + "]");
			RVMSList = DB_VMS_Lib.retrieveRVMS();
			log.debug("Total RVMS retrieved = [" + RVMSList.length + "]");
			CVMSList = DB_VMS_Lib.retrieveCVMS();
			log.debug("Total CVMS retrieved = [" + CVMSList.length + "]");
			VMS1List = DB_VMS_Lib.retrieveVMS1();
			log.debug("Total VMS1 retrieved = [" + VMS1List.length + "]");
			VMS2List = DB_VMS_Lib.retrieveVMS2();
			log.debug("Total VMS2 retrieved = [" + VMS2List.length + "]");

			ST_AVMSList = DB_VMS_Lib.retrieveST_VMS(ST_VMS_Type.ST_AVMS);
			log.debug("Totoal ST_AVMS retrieved = [" + ST_AVMSList.length + "]");
			ST_TMDList = DB_VMS_Lib.retrieveST_VMS(ST_VMS_Type.ST_TMD);
			log.debug("Totoal ST_TMD retrieved = [" + ST_TMDList.length + "]");
			ST_EVMSList = DB_VMS_Lib.retrieveST_VMS(ST_VMS_Type.ST_EVMS);
			log.debug("Totoal ST_EVMS retrieved = [" + ST_EVMSList.length + "]");

			TIPList = DB_VMS_Lib.retrieveTIP();
			log.debug("Total TIP retrieved = [" + TIPList.length + "]");
			TEPList = DB_VMS_Lib.retrieveTEP();
			log.debug("Total TEP retrieved = [" + TEPList.length + "]");
			TTPList = DB_VMS_Lib.retrieveTTP();
			log.debug("Total TTP retrieved = [" + TTPList.length + "]");
			TSPList = DB_VMS_Lib.retrieveTSP();
			log.debug("Total TSP retrieved = [" + TSPList.length + "]");
			TICList = DB_VMS_Lib.retrieveTIC();
			log.debug("Total TIC retrieved = [" + TICList.length + "]");

			if (TIDList != null) {
				for (int i = 0; i < TIDList.length; i++) {
					vtr.add(getExportString(TIDList[i]));
				}
			}
			if (TEDList != null) {
				for (int i = 0; i < TEDList.length; i++) {
					vtr.add(getExportString(TEDList[i]));
				}
			}
			if (TMDList != null) {
				for (int i = 0; i < TMDList.length; i++) {
					vtr.add(getExportString(TMDList[i]));
				}
			}
			if (TTDList != null) {
				for (int i = 0; i < TTDList.length; i++) {
					vtr.add(getExportString(TTDList[i]));
				}
			}

			if (ST_AVMSList != null) {
				for (int i = 0; i < ST_AVMSList.length; i++) {
					vtr.add(getExportString(ST_AVMSList[i]));
				}
			}

			if (ST_TMDList != null) {
				for (int i = 0; i < ST_TMDList.length; i++) {
					vtr.add(getExportString(ST_TMDList[i]));
				}
			}

			if (ST_EVMSList != null) {
				for (int i = 0; i < ST_EVMSList.length; i++) {
					vtr.add(getExportString(ST_EVMSList[i]));
				}
			}

			if (RVMSList != null) {
				for (int i = 0; i < RVMSList.length; i++) {
					vtr.add(getExportString(RVMSList[i]));
				}
			}

			if (CVMSList != null) {
				for (int i = 0; i < CVMSList.length; i++) {
					vtr.add(getExportString(CVMSList[i]));
				}
			}

			if (VMS1List != null) {
				for (int i = 0; i < VMS1List.length; i++) {
					vtr.add(getExportString(VMS1List[i]));
				}
			}

			if (VMS2List != null) {
				for (int i = 0; i < VMS2List.length; i++) {
					vtr.add(getExportString(VMS2List[i]));
				}
			}

			if (TIPList != null) {
				for (int i = 0; i < TIPList.length; i++) {
					vtr.add(getExportString(TIPList[i]));
				}
			}
			if (TEPList != null) {
				for (int i = 0; i < TEPList.length; i++) {
					vtr.add(getExportString(TEPList[i]));
				}
			}
			if (TTPList != null) {
				for (int i = 0; i < TTPList.length; i++) {
					vtr.add(getExportString(TTPList[i]));
				}
			}
			if (TSPList != null) {
				for (int i = 0; i < TSPList.length; i++) {
					vtr.add(getExportString(TSPList[i]));
				}
			}
			if (TICList != null) {
				for (int i = 0; i < TICList.length; i++) {
					vtr.add(getExportString(TICList[i]));
				}
			}

			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new String[0]);
			} else {
				returnStruct = new String[0];
			}

		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
		// logging
		DB_His_Log.logOPECmd(user_profile, "VMS_LIB_EX", "", "");
		log.debug("VMSLibHandling.libraryExport() END");
		return returnStruct;
	} // end libraryExport()

	private static String getExportString(T_TIC t_TIC) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();

		str.append("TIC").append(tokenDelim);
		str.append(t_TIC.eway_code).append(tokenDelim);
		str.append(t_TIC.category_label).append(tokenDelim);
		str.append(t_TIC.Inhibition).append(tokenDelim);
		str.append(t_TIC.seq_No).append(tokenDelim);
		str.append(t_TIC.templateId).append(tokenDelim);
		str.append(t_TIC.Line1).append(lineDelim);
		str.append(t_TIC.Line2).append(lineDelim);
		str.append(t_TIC.Line3).append(lineDelim);
		str.append(t_TIC.Line4).append(lineDelim);
		str.append(t_TIC.Line5).append(lineDelim);
		str.append(t_TIC.Line6).append(tokenDelim);
		str.append(t_TIC.LineColor1).append(lineDelim);
		str.append(t_TIC.LineColor2).append(lineDelim);
		str.append(t_TIC.LineColor3).append(lineDelim);
		str.append(t_TIC.LineColor4).append(lineDelim);
		str.append(t_TIC.LineColor5).append(lineDelim);
		str.append(t_TIC.LineColor6).append(tokenDelim);
		str.append(t_TIC.PicCode1).append(lineDelim);
		str.append(t_TIC.PicCode2).append(lineDelim);
		str.append(t_TIC.PicCode3).append(lineDelim);
		str.append(t_TIC.PicCode4).append(lineDelim);
		str.append(t_TIC.PicCode5).append(tokenDelim);
		str.append(t_TIC.Flashing).append(tokenDelim);
		str.append(t_TIC.DisplayMode).append(tokenDelim);
		str.append(t_TIC.ToggleMode);

		return str.toString();
	}

	private static String getExportString(T_TSP t_TSP) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();

		str.append("TSP").append(tokenDelim);
		str.append(t_TSP.eway_code).append(tokenDelim);
		str.append(t_TSP.category_label).append(tokenDelim);
		str.append(t_TSP.Inhibition).append(tokenDelim);
		str.append(t_TSP.seq_No).append(tokenDelim);
		str.append(t_TSP.templateId).append(tokenDelim);
		str.append(t_TSP.Line1).append(lineDelim);
		str.append(t_TSP.Line2).append(lineDelim);
		str.append(t_TSP.Line3).append(lineDelim);
		str.append(t_TSP.Line4).append(lineDelim);
		str.append(t_TSP.Line5).append(lineDelim);
		str.append(t_TSP.Line6).append(tokenDelim);
		str.append(t_TSP.LineColor1).append(lineDelim);
		str.append(t_TSP.LineColor2).append(lineDelim);
		str.append(t_TSP.LineColor3).append(lineDelim);
		str.append(t_TSP.LineColor4).append(lineDelim);
		str.append(t_TSP.LineColor5).append(lineDelim);
		str.append(t_TSP.LineColor6).append(tokenDelim);
		str.append(t_TSP.PicCode1).append(lineDelim);
		str.append(t_TSP.PicCode2).append(lineDelim);
		str.append(t_TSP.PicCode3).append(lineDelim);
		str.append(t_TSP.PicCode4).append(lineDelim);
		str.append(t_TSP.PicCode5).append(tokenDelim);
		str.append(t_TSP.Flashing).append(tokenDelim);
		str.append(t_TSP.DisplayMode).append(tokenDelim);
		str.append(t_TSP.ToggleMode);

		return str.toString();
	}

	private static String getExportString(T_TTP t_TTP) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();

		str.append("TTP").append(tokenDelim);
		str.append(t_TTP.eway_code).append(tokenDelim);
		str.append(t_TTP.category_label).append(tokenDelim);
		str.append(t_TTP.Inhibition).append(tokenDelim);
		str.append(t_TTP.seq_No).append(tokenDelim);
		str.append(t_TTP.templateId).append(tokenDelim);
		str.append(t_TTP.Line1).append(lineDelim);
		str.append(t_TTP.Line2).append(lineDelim);
		str.append(t_TTP.Line3).append(lineDelim);
		str.append(t_TTP.Line4).append(lineDelim);
		str.append(t_TTP.Line5).append(lineDelim);
		str.append(t_TTP.Line6).append(tokenDelim);
		str.append(t_TTP.LineColor1).append(lineDelim);
		str.append(t_TTP.LineColor2).append(lineDelim);
		str.append(t_TTP.LineColor3).append(lineDelim);
		str.append(t_TTP.LineColor4).append(lineDelim);
		str.append(t_TTP.LineColor5).append(lineDelim);
		str.append(t_TTP.LineColor6).append(tokenDelim);
		str.append(t_TTP.PicCode1).append(lineDelim);
		str.append(t_TTP.PicCode2).append(lineDelim);
		str.append(t_TTP.PicCode3).append(lineDelim);
		str.append(t_TTP.PicCode4).append(lineDelim);
		str.append(t_TTP.PicCode5).append(tokenDelim);
		str.append(t_TTP.Flashing).append(tokenDelim);
		str.append(t_TTP.DisplayMode).append(tokenDelim);
		str.append(t_TTP.ToggleMode);

		return str.toString();
	}

	private static String getExportString(T_TEP t_TEP) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();

		str.append("TEP").append(tokenDelim);
		str.append(t_TEP.eway_code).append(tokenDelim);
		str.append(t_TEP.category_label).append(tokenDelim);
		str.append(t_TEP.Inhibition).append(tokenDelim);
		str.append(t_TEP.seq_No).append(tokenDelim);
		str.append(t_TEP.templateId).append(tokenDelim);
		str.append(t_TEP.Line1).append(lineDelim);
		str.append(t_TEP.Line2).append(lineDelim);
		str.append(t_TEP.Line3).append(lineDelim);
		str.append(t_TEP.Line4).append(lineDelim);
		str.append(t_TEP.Line5).append(lineDelim);
		str.append(t_TEP.Line6).append(tokenDelim);
		str.append(t_TEP.LineColor1).append(lineDelim);
		str.append(t_TEP.LineColor2).append(lineDelim);
		str.append(t_TEP.LineColor3).append(lineDelim);
		str.append(t_TEP.LineColor4).append(lineDelim);
		str.append(t_TEP.LineColor5).append(lineDelim);
		str.append(t_TEP.LineColor6).append(tokenDelim);
		str.append(t_TEP.PicCode1).append(lineDelim);
		str.append(t_TEP.PicCode2).append(lineDelim);
		str.append(t_TEP.PicCode3).append(lineDelim);
		str.append(t_TEP.PicCode4).append(lineDelim);
		str.append(t_TEP.PicCode5).append(tokenDelim);
		str.append(t_TEP.Flashing).append(tokenDelim);
		str.append(t_TEP.DisplayMode).append(tokenDelim);
		str.append(t_TEP.ToggleMode);

		return str.toString();
	}

	private static String getExportString(T_TIP t_TIP) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();

		str.append("TIP").append(tokenDelim);
		str.append(t_TIP.eway_code).append(tokenDelim);
		str.append(t_TIP.category_label).append(tokenDelim);
		str.append(t_TIP.Inhibition).append(tokenDelim);
		str.append(t_TIP.seq_No).append(tokenDelim);
		str.append(t_TIP.templateId).append(tokenDelim);
		str.append(t_TIP.Line1).append(lineDelim);
		str.append(t_TIP.Line2).append(lineDelim);
		str.append(t_TIP.Line3).append(lineDelim);
		str.append(t_TIP.Line4).append(lineDelim);
		str.append(t_TIP.Line5).append(lineDelim);
		str.append(t_TIP.Line6).append(tokenDelim);
		str.append(t_TIP.LineColor1).append(lineDelim);
		str.append(t_TIP.LineColor2).append(lineDelim);
		str.append(t_TIP.LineColor3).append(lineDelim);
		str.append(t_TIP.LineColor4).append(lineDelim);
		str.append(t_TIP.LineColor5).append(lineDelim);
		str.append(t_TIP.LineColor6).append(tokenDelim);
		str.append(t_TIP.PicCode1).append(lineDelim);
		str.append(t_TIP.PicCode2).append(lineDelim);
		str.append(t_TIP.PicCode3).append(lineDelim);
		str.append(t_TIP.PicCode4).append(lineDelim);
		str.append(t_TIP.PicCode5).append(tokenDelim);
		str.append(t_TIP.Flashing).append(tokenDelim);
		str.append(t_TIP.DisplayMode).append(tokenDelim);
		str.append(t_TIP.ToggleMode);

		return str.toString();
	}

	private static String getExportString(T_VMS2 t_VMS2) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		str.append("PGS_VMS2").append(tokenDelim);
		str.append(t_VMS2.area_code).append(tokenDelim);
		str.append(t_VMS2.category_label).append(tokenDelim);
		str.append(t_VMS2.seq_No).append(tokenDelim);
		str.append(t_VMS2.Line1).append(lineDelim);
		str.append(t_VMS2.Line2).append(lineDelim);
		str.append(t_VMS2.Line3);
		return str.toString();
	}

	private static String getExportString(T_VMS1 t_VMS1) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		str.append("PGS_VMS1").append(tokenDelim);
		str.append(t_VMS1.area_code).append(tokenDelim);
		str.append(t_VMS1.category_label).append(tokenDelim);
		str.append(t_VMS1.seq_No).append(tokenDelim);
		str.append(t_VMS1.Line1).append(lineDelim);
		str.append(t_VMS1.Line2).append(lineDelim);
		str.append(t_VMS1.Line3).append(lineDelim);
		str.append(t_VMS1.Line4).append(lineDelim);
		str.append(t_VMS1.Line5).append(lineDelim);
		str.append(t_VMS1.Line6);
		return str.toString();
	}

	private static String getExportString(T_CVMS t_CVMS) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		str.append("EA_CVMS").append(tokenDelim);
		str.append(t_CVMS.eac_code).append(tokenDelim);
		str.append(t_CVMS.category_label).append(tokenDelim);
		str.append(t_CVMS.seq_No).append(tokenDelim);
		str.append(t_CVMS.Flashing).append(tokenDelim);
		str.append(t_CVMS.PicCode1).append(lineDelim);
		str.append(t_CVMS.PicCode2).append(lineDelim);
		str.append(t_CVMS.PicCode3).append(lineDelim);
		str.append(t_CVMS.PicCode4).append(lineDelim);
		str.append(t_CVMS.PicCode5).append(tokenDelim);
		str.append(t_CVMS.LineColor1).append(lineDelim);
		str.append(t_CVMS.LineColor2).append(lineDelim);
		str.append(t_CVMS.LineColor3).append(lineDelim);
		str.append(t_CVMS.LineColor4).append(lineDelim);
		str.append(t_CVMS.LineColor5).append(lineDelim);
		str.append(t_CVMS.LineColor6).append(tokenDelim);
		str.append(t_CVMS.Line1).append(lineDelim);
		str.append(t_CVMS.Line2).append(lineDelim);
		str.append(t_CVMS.Line3).append(lineDelim);
		str.append(t_CVMS.Line4).append(lineDelim);
		str.append(t_CVMS.Line5).append(lineDelim);
		str.append(t_CVMS.Line6);
		return str.toString();
	}

	public static String getExportString(T_RVMS t_RVMS) {
		StringBuilder str = new StringBuilder(500);
		String tokenDelim = GlobalVars.getTokenDelimiter();
		String lineDelim = GlobalVars.getLineDelimiter();
		str.append("EA_RVMS").append(tokenDelim);
		str.append(t_RVMS.eac_code).append(tokenDelim);
		str.append(t_RVMS.category_label).append(tokenDelim);
		str.append(t_RVMS.seq_No).append(tokenDelim);
		str.append(t_RVMS.Flashing).append(tokenDelim);
		str.append(t_RVMS.PicCode1).append(lineDelim);
		str.append(t_RVMS.PicCode2).append(lineDelim);
		str.append(t_RVMS.PicCode3).append(lineDelim);
		str.append(t_RVMS.PicCode4).append(lineDelim);
		str.append(t_RVMS.PicCode5).append(tokenDelim);
		str.append(t_RVMS.LineColor1).append(lineDelim);
		str.append(t_RVMS.LineColor2).append(lineDelim);
		str.append(t_RVMS.LineColor3).append(lineDelim);
		str.append(t_RVMS.LineColor4).append(lineDelim);
		str.append(t_RVMS.LineColor5).append(lineDelim);
		str.append(t_RVMS.LineColor6).append(tokenDelim);
		str.append(t_RVMS.Line1).append(lineDelim);
		str.append(t_RVMS.Line2).append(lineDelim);
		str.append(t_RVMS.Line3).append(lineDelim);
		str.append(t_RVMS.Line4).append(lineDelim);
		str.append(t_RVMS.Line5).append(lineDelim);
		str.append(t_RVMS.Line6);
		return str.toString();
	}

	/**
	 * Updates the default message of the Eqt
	 * 
	 * @param userID  The user making the change
	 * @param eqtID   the Eqt of interest
	 * @param message The new message
	 * @return Number of rows updated.
	 */
	public static int updateVMSDefaultMsg(String userID, String eqtID, String message) {
		log.debug("VMSLibHandling.updateVMSDefaultMsg() START");
		int count = 0;
		try {
			count = DB_VMS_Lib.updateDefaultMsg(eqtID, message);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count > 0) {
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				DB_His_Log.logOPECmd(config, "DEFMS_CONF", eqtID, message);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("VMSLibHandling.updateVMSDefaultMsg() END");
		return GlobalVars.RETURN_SUCCESS;
	} // end updateVMSDefaultMsg()

	/**
	 * Retrieves the default message of the Eqt
	 * 
	 * @param eqtID The eqt ID of interest
	 * @return The Default message
	 */
	public static String getVMSDefaultMsg(String eqtID) {
		log.debug("VMSLibHandling.getVMSDefaultMsg() START");
		String returnString = null;
		try {
			returnString = DB_VMS_Lib.retrieveDefaultMsg(eqtID);
			if (returnString == null) {
				returnString = DB_VMS_Default_Msg.getDefaultMsgByClassID(eqtID);
			}
			if (returnString == null) {
				log.debug("No Default Msg Found For equipment ID=" + eqtID);
				returnString = "";
			}
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VMSLibHandling.getVMSDefaultMsg() END");
		return returnString;
	} // end getVMSDefaultMsg()

	/**
	 * Retrieves a list of the eqtIDs and their default messages based on expressway
	 * Code and VMS Type
	 * 
	 * @param vmsType  The VMS Type
	 * @param ewayCode The Expressway Code
	 * @return A List of VMSMsg, consisting of eqtID and Default Msg
	 */
	public static List<VMSMsg> getVMSDefaultMsg(String vmsType, int ewayCode) {
		log.debug("VMSLibHandling.getVMSDefaultMsg() START");
		List<VMSMsg> vtr = null;
		try {
			vtr = DB_VMS_Lib.retrieveDefaultMsg(vmsType, ewayCode);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VMSLibHandling.getVMSDefaultMsg() END");
		return vtr;
	} // end getVMSDefaultMsg

	/**
	 * Retrieves VMS categories
	 * 
	 * @return Array of category
	 */
	public static VMSMsgCateStruct[] getVMSCategory() {
		log.debug("VMSLibHandling.getVMSCategory() START");
		VMSMsgCateStruct[] returnStruct = null;
		try {
			returnStruct = DB_VMS_Lib.retrieveCategory();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VMSLibHandling.getVMSCategory() END");
		return returnStruct;
	} // end getVMSCategory

	/**
	 * Retrieves TID Library based on Expressway and category selection
	 * 
	 * @param ewayCode Expressway of interest
	 * @param category Category of interest
	 * @return An array of TID library
	 */
	public static T_TID[] getTIDLibrary(short ewayCode, int category) {
		log.debug("VMSLibHanding.getTIDLibrary() START");
		T_TID[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) {
			try {
				returnStruct = DB_VMS_Lib.retrieveTID(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) {
//			T_TID_SeqHolder holder = new T_TID_SeqHolder();
//			int ret = CorbaClientEMAS2.OE_GetVMS_TID(ewayCode, category, holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				returnStruct = holder.value;
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TID library from EMAS"));
//			}
//		}
		log.debug("VMSLibHanding.getTIDLibrary() END");
		return returnStruct;
	} // end getTIDLibrary()

	public static T_CVMS[] getCVMSLibrary(short ewayCode, int category) {
		log.debug("VMSLibHanding.getCVMSLibrary() START");
		T_CVMS[] returnStruct = null;

		if (GlobalVars.isPlatformMode()) {
			try {
				returnStruct = DB_VMS_Lib.retrieveCVMS(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}

//		else if (GlobalVars.isFallbackMode()) {
//			log.debug("VMSLibHanding.getCVMSLibrary() Fallback mode");
//			itransportEA.VMSMsgDataSeqHolder holder = new itransportEA.VMSMsgDataSeqHolder();
//			int ret = CorbaClientEA.OI_EA_VMSLibrary_Get((short) category, equipType, String.valueOf(ewayCode), holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				List<T_CVMS> vtr = new ArrayList<T_CVMS>();
//				for (itransportEA.VMSMsgData value : holder.value) {
//					T_CVMS cvms = EAVMSMsgHandling.convertToCVMSLibrary(value);
//					vtr.add(cvms);
//				}
//
//				if (vtr.size() > 0) {
//					returnStruct = vtr.toArray(new T_CVMS[0]);
//				} else {
//					returnStruct = new T_CVMS[0];
//				}
//				log.debug("VMSLibHanding.getCVMSLibrary(), return size=" + holder.value.length + ", converted="
//						+ returnStruct.length);
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain CVMS library from EA"));
//			}
//		}

		log.debug("VMSLibHanding.getCVMSLibrary() END");
		return returnStruct;
	}

	public static T_VMS1[] getVMS1Library(short ewayCode, int category) {
		log.debug("VMSLibHanding.getVMS1Library() START");
		T_VMS1[] returnStruct = null;

		if (GlobalVars.isPlatformMode()) {
			try {
				returnStruct = DB_VMS_Lib.retrieveVMS1(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) {
//			log.debug("VMSLibHanding.getVMS1Library() Fallback mode");
//			itransportEA.VMSMsgDataSeqHolder holder = new itransportEA.VMSMsgDataSeqHolder();
//			int ret = CorbaClientEA.OI_EA_VMSLibrary_Get((short) category, equipType, String.valueOf(ewayCode), holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				List<T_VMS1> vtr = new ArrayList<T_VMS1>();
//				for (itransportEA.VMSMsgData value : holder.value) {
//					T_VMS1 vms = EAVMSMsgHandling.convertToVMS1Library(value);
//					vtr.add(vms);
//				}
//
//				if (vtr.size() > 0) {
//					returnStruct = vtr.toArray(new T_VMS1[0]);
//				} else {
//					returnStruct = new T_VMS1[0];
//				}
//
//				log.debug("VMSLibHanding.getVMS1Library(), return size=" + holder.value.length + ", converted="
//						+ returnStruct.length);
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain VMS1 library from EA"));
//			}
//		}

		log.debug("VMSLibHanding.getVMS1Library() END");
		return returnStruct;
	}

	public static T_VMS2[] getVMS2Library(short ewayCode, int category) {
		log.debug("VMSLibHanding.getVMS2Library() START");
		T_VMS2[] returnStruct = null;

		if (GlobalVars.isPlatformMode()) {
			try {
				returnStruct = DB_VMS_Lib.retrieveVMS2(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}

//		else if (GlobalVars.isFallbackMode()) {
//			log.debug("VMSLibHanding.getVMS2Library() Fallback mode");
//			itransportEA.VMSMsgDataSeqHolder holder = new itransportEA.VMSMsgDataSeqHolder();
//			int ret = CorbaClientEA.OI_EA_VMSLibrary_Get((short) category, equipType, String.valueOf(ewayCode), holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				List<T_VMS2> vtr = new ArrayList<T_VMS2>();
//				for (itransportEA.VMSMsgData value : holder.value) {
//					T_VMS2 vms = EAVMSMsgHandling.convertToVMS2Library(value);
//					vtr.add(vms);
//				}
//
//				if (vtr.size() > 0) {
//					returnStruct = vtr.toArray(new T_VMS2[0]);
//				} else {
//					returnStruct = new T_VMS2[0];
//				}
//
//				log.debug("VMSLibHanding.getCVMSLibrary(), return size=" + holder.value.length + ", converted="
//						+ returnStruct.length);
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain VMS2 library from EA"));
//			}
//		}

		log.debug("VMSLibHanding.getVMS2Library() END");
		return returnStruct;
	}

	public static T_RVMS[] getRVMSLibrary(short ewayCode, int category) {
		log.debug("VMSLibHanding.getRVMSLibrary() START");
		T_RVMS[] returnStruct = null;

		if (GlobalVars.isPlatformMode()) {
			try {
				returnStruct = DB_VMS_Lib.retrieveRVMS(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) {
//			log.debug("VMSLibHanding.getRVMSLibrary() Fallback mode");
//			itransportEA.VMSMsgDataSeqHolder holder = new itransportEA.VMSMsgDataSeqHolder();
//			int ret = CorbaClientEA.OI_EA_VMSLibrary_Get((short) category, equipType, String.valueOf(ewayCode), holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				List<T_RVMS> vtr = new ArrayList<T_RVMS>();
//				for (itransportEA.VMSMsgData value : holder.value) {
//					T_RVMS vms = EAVMSMsgHandling.convertToRVMSLibrary(value);
//					vtr.add(vms);
//				}
//
//				if (vtr.size() > 0) {
//					returnStruct = vtr.toArray(new T_RVMS[0]);
//				} else {
//					returnStruct = new T_RVMS[0];
//				}
//
//				log.debug("VMSLibHanding.getRVMSLibrary(), return size=" + holder.value.length + ", converted="
//						+ returnStruct.length);
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain RVMS library from EA"));
//			}
//		}

		log.debug("VMSLibHanding.getRVMSLibrary() END");
		return returnStruct;
	}

	/**
	 * Retrieves TMD Library based on Expressway and category selection
	 * 
	 * @param ewayCode Expressway of interest
	 * @param category Category of interest
	 * @return An array of TMD library
	 */
	public static T_TMD[] getTMDLibrary(short ewayCode, int category) {
		log.debug("VMSLibHandling.getTMDLibrary() START");
		T_TMD[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				returnStruct = DB_VMS_Lib.retrieveTMD(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			T_TMD_SeqHolder holder = new T_TMD_SeqHolder();
//			int ret = CorbaClientEMAS2.OE_GetVMS_TMD(ewayCode, category, holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				returnStruct = holder.value;
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TMD library from EMAS"));
//			}
//		}
		log.debug("VMSLibHandling.getTMDLibrary() END");
		return returnStruct;
	} // end getTMDLibrary()

	/**
	 * Retrieves TED Library based on Expressway and category selection
	 * 
	 * @param ewayCode Expressway of interest
	 * @param category Category of interest
	 * @return An array of TED library
	 */
	public static T_TED[] getTEDLibrary(short ewayCode, int category) {
		log.debug("VMSLibHandling.getTEDLibrary() START");
		T_TED[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				returnStruct = DB_VMS_Lib.retrieveTED(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			T_TED_SeqHolder holder = new T_TED_SeqHolder();
//			int ret = CorbaClientEMAS2.OE_GetVMS_TED(ewayCode, category, holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				returnStruct = holder.value;
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TED library from EMAS"));
//			}
//		}
		log.debug("VMSLibHandling.getTEDLibrary() END");
		return returnStruct;
	} // end getTEDLibrary()

	/**
	 * Retrieves TTD Library based on Expressway and category selection
	 * 
	 * @param ewayCode Expressway of interest
	 * @param category Category of interest
	 * @return An array of TTD library
	 */
	public static T_TTD[] getTTDLibrary(short ewayCode, int category) {
		log.debug("VMSLibHandling.getTTDLibrary() START");
		T_TTD[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) { // PLATFORM MODE
			try {
				returnStruct = DB_VMS_Lib.retrieveTTD(ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) { // FALLBACK MODE
//			T_TTD_SeqHolder holder = new T_TTD_SeqHolder();
//			int ret = CorbaClientEMAS2.OE_GetVMS_TTD(ewayCode, category, holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				returnStruct = holder.value;
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain TTD library from EMAS"));
//			}
//		}
		log.debug("VMSLibHandling.getTTDLibrary() END");
		return returnStruct;
	} // end getTTDLibrary()

	/**
	 * Removes TIDs that are of the same eway code and category, and inserts the new
	 * TID list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The TID list to be updated
	 * @return The number of items inserted & deleted
	 */
	public static int handleUpdateTID(String userID, short eway_code, int cate, itransport.T_TID[] list) {
		// added by cg, Feb. 13, 2004
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTID_Platform(user_profile, eway_code, cate, list);
		} else {
			return handleUpdateTID_Fallback(user_profile, eway_code, cate, list);
		}
	}

	/**
	 * Removes CVMSs that are of the same eway code and category, and inserts the
	 * new TID list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The TID list to be updated
	 * @return The number of items inserted & deleted
	 */
	public static int handleUpdateCVMS(String userID, short eway_code, int cate, itransport.T_CVMS[] list) {
		// added by cg, Feb. 13, 2004
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateCVMS_Platform(user_profile, eway_code, Integer.valueOf(cate).shortValue(), list);
		} else {
			return handleUpdateCVMS_Fallback(user_profile, eway_code, cate, list);
		}
	}

	/**
	 * Removes RVMSs that are of the same eway code and category, and inserts the
	 * new TID list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The RVMS list to be updated
	 * @return The number of items inserted & deleted
	 */
	public static int handleUpdateRVMS(String userID, short eway_code, int cate, itransport.T_RVMS[] list) {
		// 2010/12/08, STERIA MTAN
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateRVMS_Platform(user_profile, eway_code, cate, list);
		} else {
			return handleUpdateRVMS_Fallback(user_profile, eway_code, cate, list);
		}
	}

	/**
	 * Removes RVMSs that are of the same eway code and category, and inserts the
	 * new TID list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The RVMS list to be updated
	 * @return The number of items inserted & deleted
	 */
	public static int handleUpdateVMS1(String userID, short eway_code, int cate, itransport.T_VMS1[] list) {
		// 2010/12/08, STERIA MTAN
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateVMS1_Platform(user_profile, eway_code, Integer.valueOf(cate).shortValue(), list);
		} else {
			return handleUpdateVMS1_Fallback(user_profile, eway_code, cate, list);
		}
	}

	/**
	 * Removes RVMSs that are of the same eway code and category, and inserts the
	 * new TID list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The RVMS list to be updated
	 * @return The number of items inserted & deleted
	 */
	public static int handleUpdateVMS2(String userID, short eway_code, int cate, itransport.T_VMS2[] list) {
		// 2010/12/08, STERIA MTAN
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateVMS2_Platform(user_profile, eway_code, Integer.valueOf(cate).shortValue(), list);
		} else {
			return handleUpdateVMS2_Fallback(user_profile, eway_code, cate, list);
		}
	}

	private static int handleUpdateTID_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TID[] list) {
		// added by cg, Feb. 13, 2004
		int ret = CorbaClientEMAS2.OE_SetVMS_TID(eway_code, cate, Configs.getRunningMode(), list);
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TID_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	private static void informIW(String vms, short eway_code, int cate) {
		// added by cg, Feb. 12, 2004
		VMSLibGeneralStruct[] structList = new VMSLibGeneralStruct[1];
		structList[0] = new VMSLibGeneralStruct(vms, eway_code, cate);
		;
		CorbaEventChannel.sendToAllCCM_VMSMessageUpdate(structList);
	}

	private static int handleUpdateTID_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TID[] list) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTID(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("DB_VMS_Lib.replaceTID() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TID", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TID(eway_code, cate, Configs.getRunningMode(), list);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < list.length; i++) {
					sb.append(LogString.toString(list[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TID",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] TIDList[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < list.length; i++) {
				logString += LogString.toString(list[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TID_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	} // end handleUpdateTID()

	private static int handleUpdateCVMS_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_CVMS[] list) {
		// added by cg, Feb. 13, 2004
		int ret = GlobalVars.RETURN_SUCCESS;
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.EA_EQT_TYPE_CVMS,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		log.debug("handleUpdateCVMS_Fallback, ret=" + ret);
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "EA_CVMS_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	private static int handleUpdateCVMS_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_CVMS[] list) {

		// added by CSK. if unable to connect to EMAS database, return fail.
		// if (!CorbaClientEA.isConnectionOK()) {
		// log.debug("Problem connecting to EA database. Aborting operation.");
		// return GlobalVars.RETURN_FAILED; // to indicate no update done.
		// }

		int ret = GlobalVars.RETURN_SUCCESS;
		try {

			DB_VMS_Lib.replaceCVMSLibraryInDB(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// Signal other CCMs
		informIW(EquipmentClassifier.EA_EQT_TYPE_CVMS, eway_code, cate);

		// Signal EMAS
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.EA_EQT_TYPE_CVMS,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		// OI_EA_VMSLibrary_Set(String.valueOf(eway_code), (short)cate,
		// list);
		if (ret != GlobalVars.RETURN_SUCCESS) {
			// problem sending to EMAS. Writing error log
			log.debug("DB_VMS_Lib.replaceCVMS() Problem sending to EA. ");// Writing

		}
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "CVMS_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);

		return ret;
	} // end handleUpdateCVMS()

	private static int handleUpdateRVMS_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_RVMS[] list) {
		// added by cg, Feb. 13, 2004
		int ret = GlobalVars.RETURN_SUCCESS;
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.EA_EQT_TYPE_RVMS,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));

		log.debug("handleUpdateRVMS_Fallback, ret=" + ret);
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "EA_RVMS_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	private static int handleUpdateRVMS_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_RVMS[] list) {

		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			DB_VMS_Lib.replaceRVMSLibraryInDB(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// Signal other CCMs
		informIW(EquipmentClassifier.EA_EQT_TYPE_RVMS, eway_code, cate);

		// Signal EA
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.EA_EQT_TYPE_RVMS,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		if (ret != GlobalVars.RETURN_SUCCESS) {
			// problem sending to EA. Writing error log
			// log.debug("Problem sending to EA. Writing to ErrorLog [" +
			// ErrorHandling.getEMASDBSyncErrorFile() + "]");
			log.debug("DB_VMS_Lib.replaceRVMS() Problem sending to EA.");

			// log user activity
			String logString = "";
			for (int i = 0; i < list.length; i++) {
				logString += LogString.toString(list[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "RVMS_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	} // end handleUpdateTID()

	private static int handleUpdateVMS1_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_VMS1[] list) {
		// added by cg, Feb. 13, 2004
		int ret = GlobalVars.RETURN_SUCCESS;
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.PGS_EQT_TYPE_VMS1,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "PGS_VMS1_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	private static int handleUpdateVMS1_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_VMS1[] list) {

		// added by CSK. if unable to connect to EMAS database, return fail.
		// if (!CorbaClientEA.isConnectionOK()) {
		// log.debug("Problem connecting to EA database. Aborting operation.");
		// return GlobalVars.RETURN_FAILED; // to indicate no update done.
		// }

		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			DB_VMS_Lib.replaceVMS1LibraryInDB(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// Signal other CCMs
		informIW(EquipmentClassifier.PGS_EQT_TYPE_VMS1, eway_code, cate);

		// Signal EA
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.PGS_EQT_TYPE_VMS1,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		if (ret != GlobalVars.RETURN_SUCCESS) {
			// problem sending to EA. Writing error log
			// log.debug("Problem sending to EA. Writing to ErrorLog [" +
			// ErrorHandling.getEMASDBSyncErrorFile() + "]");
			log.debug("DB_VMS_Lib.replaceVMS1() Problem sending to EA.");
		}

		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "VMS1_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	} // end handleUpdateTID()

	private static int handleUpdateVMS2_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_VMS2[] list) {
		// added by cg, Feb. 13, 2004
		int ret = GlobalVars.RETURN_SUCCESS;
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.PGS_EQT_TYPE_VMS2,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "PGS_VMS2_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	private static int handleUpdateVMS2_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_VMS2[] list) {

		// if unable to connect to EMAS database, return fail.
		// if (!CorbaClientEA.isConnectionOK()) {
		// log.debug("Problem connecting to EA database. Aborting operation.");
		// return GlobalVars.RETURN_FAILED; // to indicate no update done.
		// }

		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			DB_VMS_Lib.replaceVMS2LibraryInDB(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// Signal other CCMs
		informIW(EquipmentClassifier.PGS_EQT_TYPE_VMS2, eway_code, cate);

		// Signal EA
		if (eway_code != -1)
			ret = CorbaClientEA.OI_EA_VMSLibrary_Set((short) cate, EquipmentClassifier.PGS_EQT_TYPE_VMS2,
					String.valueOf(eway_code), EAVMSMsgHandling.convertToVMSMsgData(list));
		if (ret != GlobalVars.RETURN_SUCCESS) {
			// problem sending to EA. Writing error log
			// log.debug("Problem sending to EA. Writing to ErrorLog [" +
			// ErrorHandling.getEMASDBSyncErrorFile() + "]");
			log.debug("DB_VMS_Lib.replaceVMS2() Problem sending to EA.");
		}

		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "VMS2_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	} // end handleUpdateTID()

	/**
	 * Removes TMDs that are of the same eway code and category, and inserts the new
	 * TMD list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The TMD list to be updated
	 * @return The number of items inserted & deleted.
	 */

	public static int handleUpdateTMD(String userID, short eway_code, int cate, itransport.T_TMD[] list) {
		// added by cg, Feb. 13, 2004
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTMD_Platform(user_profile, eway_code, cate, list);
		} else {
			return handleUpdateTMD_Fallback(user_profile, eway_code, cate, list);
		}
	}

	private static int handleUpdateTMD_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TMD[] list) {
		// added by cg, Feb. 13, 2004
		int ret = CorbaClientEMAS2.OE_SetVMS_TMD(eway_code, cate, Configs.getRunningMode(), list);

		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TMD_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTMD_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TMD[] list) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTMD(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("DB_VMS_Lib.replaceTMD() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TMD", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TMD(eway_code, cate, Configs.getRunningMode(), list);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < list.length; i++) {
					sb.append(LogString.toString(list[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TMD",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] TMDList[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < list.length; i++) {
				logString += LogString.toString(list[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TMD_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	} // end handleUpdateTMD()

	/**
	 * Removes TEDs that are of the same eway code and category, and inserts the new
	 * TED list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The TED list to be updated
	 * @return The number of items inserted & deleted.
	 */
	public static int handleUpdateTED(String userID, short eway_code, int cate, itransport.T_TED[] list) {
		// added by cg, Feb. 13, 2004
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTED_Platform(user_profile, eway_code, cate, list);
		} else {
			return handleUpdateTED_Fallback(user_profile, eway_code, cate, list);
		}
	}

	private static int handleUpdateTED_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TED[] list) {
		// added by cg, Feb. 13, 2004
		int ret = CorbaClientEMAS2.OE_SetVMS_TED(eway_code, cate, Configs.getRunningMode(), list);
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TED_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTED_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TED[] list) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTED(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
		if (count == 0) {
			log.debug("DB_VMS_Lib.replaceTED() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TED", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TED(eway_code, cate, Configs.getRunningMode(), list);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < list.length; i++) {
					sb.append(LogString.toString(list[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TED",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] TEDList[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < list.length; i++) {
				logString += LogString.toString(list[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TED_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	} // end handleUpdateTED()

	/**
	 * Removes TTDs that are of the same eway code and category, and inserts the new
	 * TTD list
	 * 
	 * @param userID    The user who made the operation
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The TTD list to be updated
	 * @return The number of items inserted & deleted.
	 */

	public static int handleUpdateTTD(String userID, short eway_code, int cate, itransport.T_TTD[] list) {
		// added by cg, Feb. 13, 2004
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTTD_Platform(user_profile, eway_code, cate, list);
		} else {
			return handleUpdateTTD_Fallback(user_profile, eway_code, cate, list);
		}
	}

	private static int handleUpdateTTD_Fallback(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TTD[] list) {
		// added by cg, Feb. 13, 2004
		int ret = CorbaClientEMAS2.OE_SetVMS_TTD(eway_code, cate, Configs.getRunningMode(), list);
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TTD_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTTD_Platform(UserProfile user_profile, short eway_code, int cate,
			itransport.T_TTD[] list) {
		// added by CSK. if unable to connect to EMAS database, return fail.

		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTTD(eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
		if (count == 0) {
			log.debug("DB_VMS_Lib.replaceTTD() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TTD", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TTD(eway_code, cate, Configs.getRunningMode(), list);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < list.length; i++) {
					sb.append(LogString.toString(list[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TTD",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] TTDList[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < list.length; i++) {
				logString += LogString.toString(list[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TTD_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	} // end handleUpdateTTD()

	/**
	 * Creates a new VMS category via DB_VMS_Lib
	 * 
	 * @param userID  User initiating the change
	 * @param catName Category name
	 * @return Category inserted, or -1 if not successful
	 */
	public static int createVMSLibCat(String userID, String catName) {
		log.debug("VMSLibHandling.createVMSLibCat() START");
		UserProfile userProfile = UserLogHandling.retrieveUserProfile(userID);
		if (userProfile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return -1; // to indicate newLabel is not obtained.
		}

		int newLabel = 0;
		// insert category
		try {
			newLabel = DB_VMS_Lib.insertCategory(catName);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (newLabel != 0) {
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			// Signal other CCMs
			VMSMsgCateStruct[] seq = getVMSCategory();
			if (seq == null) {
				seq = new VMSMsgCateStruct[0];
			}
			CorbaEventChannel.sendToAllCCM_VMSCategoryUpdate(seq);

			// Signal EMAS
			int ret = CorbaClientEMAS2.OE_InsertVMSCategory(newLabel, catName);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("VMSLibHandling.createVMSLibCat() Problem sending to EMAS. Writing to ErrorLog ["
						+ ErrorHandling.getEMASDBSyncErrorFile() + "]");
				ErrorHandling.EMAS_DBSync_Error(config, "OE_InsertVMSCategory",
						"Label = [" + newLabel + "] Category Name = [" + catName + "]");
			} else {
				log.debug("VMSLibHandling.createVMSLibCat() Sent successfully to EMAS.");
			}

			// Signal ST
			ret = CorbaClientST.OS_VMSCate_Insert((short) newLabel, catName);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to ST. Writing error log
				log.debug("VMSLibHandling.createVMSLibCat() Problem sending to ST. Writing to ErrorLog ["
						+ ErrorHandling.getSTDBSyncErrorFile() + "]");
				ErrorHandling.ST_DBSync_Error(userProfile, "VMSLibHandling.createVMSLibCat() OE_UpdateVMSCategory",
						"Label = [" + newLabel + "] Category Name = [" + catName + "]");
			} else {
				log.debug("VMSLibHandling.createVMSLibCat() Sent successfully to Short Tunnel.");
			}

			// Signal EA
			ret = CorbaClientEA.OI_EA_VMSCate_Insert((short) newLabel, catName);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EA. Writing error log
				log.debug("VMSLibHandling.createVMSLibCat() Problem sending to EA. Writing to ErrorLog ["
						+ ErrorHandling.getEADBSyncErrorFile() + "]");
				ErrorHandling.EA_DBSync_Error(userProfile, "VMSLibHandling.createVMSLibCat() OI_EA_UpdateVMSCategory",
						"Label = [" + newLabel + "] Category Name = [" + catName + "]");
			} else {
				log.debug("VMSLibHandling.createVMSLibCat() Sent successfully to EMAS ARTERIAL.");
			}

			// log user activity
			if (config != null) {
				DB_His_Log.logOPECmd(config, "VMS_CATE_A", "" + newLabel, "Category = " + catName);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("VMSLibHandling.createVMSLibCat() END");
		return newLabel;
	} // end createVMSLibCat()

	public static int updateVMSLibCat(String userID, int catLabel, String catName) {
		log.debug("VMSLibHandling.updateVMSLibCat() START");
		UserProfile userProfile = UserLogHandling.retrieveUserProfile(userID);
		if (userProfile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("VMSLibHandling.updateVMSLibCat() Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate wrong number of
			// items updated
		}

		int count = 0;
		// update category
		try {
			count = DB_VMS_Lib.updateCategory(catLabel, catName);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		if (count > 0) {
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			// Signal other CCMs
			VMSMsgCateStruct[] seq = getVMSCategory();
			if (seq == null) {
				seq = new VMSMsgCateStruct[0];
			}
			CorbaEventChannel.sendToAllCCM_VMSCategoryUpdate(seq);

			// Signal EMAS
			int ret = CorbaClientEMAS2.OE_UpdateVMSCategory(catLabel, catName);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("VMSLibHandling.updateVMSLibCat() Problem sending to EMAS. Writing to ErrorLog ["
						+ ErrorHandling.getEMASDBSyncErrorFile() + "]");
				ErrorHandling.EMAS_DBSync_Error(config, "OE_UpdateVMSCategory",
						"Label = [" + catLabel + "] Category Name = [" + catName + "]");
			} else {
				log.debug("VMSLibHandling.updateVMSLibCat() Sent successfully to EMAS.");
			}

			// Signal ST
			ret = CorbaClientST.OS_VMSCate_Update((short) catLabel, catName);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to ST. Writing error log
				log.debug("VMSLibHandling.updateVMSLibCat() Problem sending to ST. Writing to ErrorLog ["
						+ ErrorHandling.getSTDBSyncErrorFile() + "]");
				ErrorHandling.ST_DBSync_Error(config, "OE_UpdateVMSCategory",
						"Label = [" + catLabel + "] Category Name = [" + catName + "]");
			} else {
				log.debug("VMSLibHandling.updateVMSLibCat() Sent successfully to Short Tunnel.");
			}

			// Signal EA
			ret = CorbaClientEA.OI_EA_VMSCate_Update((short) catLabel, catName);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EA. Writing error log
				log.debug("VMSLibHandling.updateVMSLibCat() Problem sending to EA. Writing to ErrorLog ["
						+ ErrorHandling.getEADBSyncErrorFile() + "]");
				ErrorHandling.EA_DBSync_Error(config, "OI_EA_UpdateVMSCategory",
						"Label = [" + catLabel + "] Category Name = [" + catName + "]");
			} else {
				log.debug("VMSLibHandling.updateVMSLibCat() Sent successfully to TMAS ARTERIAL.");
			}

			// log user activity
			if (config != null) {
				DB_His_Log.logOPECmd(config, "VMS_CATE_M", "" + catLabel, "Name=" + catName);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("VMSLibHandling.updateVMSLibCat() END");
		return count;
	} // end updateVMSLibCat()

	/**
	 * Removes a VMS category via DB_VMS_Lib
	 * 
	 * @param userID   User making the change
	 * @param catLabel Category label
	 * @return Number of category removed. Correct = 1
	 */
	public static int deleteVMSLibCat(String userID, int catLabel) {
		log.debug("VMSLibHandling.deleteVMSLibCat() START");
		UserProfile userProfile = UserLogHandling.retrieveUserProfile(userID);
		if (userProfile == null) {
			Exception e = new Exception("User Profile not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate error no of
			// items deleted
		}

		int count = 0;
		// remove category
		try {
			count = DB_VMS_Lib.removeCategory(catLabel);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
		if (count > 0) {
			// Signal other CCMs
			VMSMsgCateStruct[] seq = getVMSCategory();
			if (seq == null) {
				seq = new VMSMsgCateStruct[0];
			}
			CorbaEventChannel.sendToAllCCM_VMSCategoryUpdate(seq);

			// Signal EMAS
			int ret = CorbaClientEMAS2.OE_DeleteVMSCategory(catLabel);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_DeleteVMSCategory", "Label = [" + catLabel + "]");
			}

			// Signal ST
			ret = CorbaClientST.OS_VMSCate_Delete((short) catLabel);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to ST. Writing error log
				log.debug("Problem sending to ST. Writing to ErrorLog [" + ErrorHandling.getSTDBSyncErrorFile() + "]");
				ErrorHandling.ST_DBSync_Error(userProfile, "OE_UpdateVMSCategory", "Label = [" + catLabel + "]");
			} else {
				log.debug("Sent successfully to Short Tunnel.");
			}

			// Signal EA
			ret = CorbaClientEA.OI_EA_VMSCate_Delete((short) catLabel);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EA. Writing error log
				log.debug("Problem sending to EA. Writing to ErrorLog [" + ErrorHandling.getEADBSyncErrorFile() + "]");
				ErrorHandling.EA_DBSync_Error(userProfile, "OE_UpdateVMSCategory", "Label = [" + catLabel + "]");
			} else {
				log.debug("Sent successfully to Short Tunnel.");
			}

			// log user activity
			DB_His_Log.logOPECmd(userProfile, "VMS_CATE_D", "" + catLabel, "");
		}
		return count;
	} // end deleteVMSLibCat()

	/**
	 * Retrieves ST VMS Library based on Type, Expressway and category selection
	 * 
	 * @param vmsType  type of vms (AVMS, EVMS ....)
	 * @param ewayCode Expressway of interest
	 * @param category Category of interest
	 * @return An array of VMS library
	 */
	public static T_ST_VMS[] getST_VMSLibrary(ST_VMS_Type vmsType, short ewayCode, int category) {
		log.debug("VMSLibHanding.getST_VMSLibrary() START");
		T_ST_VMS[] returnStruct = null;
		if (GlobalVars.isPlatformMode()) {
			try {
				returnStruct = DB_VMS_Lib.retrieveST_VMS(vmsType, ewayCode, category);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}
//		else if (GlobalVars.isFallbackMode()) {
//			T_ST_VMS_SeqHolder holder = new T_ST_VMS_SeqHolder();
//			int ret = CorbaClientST.OS_VMSLibrary_Get(vmsType, (short) category, ewayCode, holder);
//			if (ret == GlobalVars.RETURN_SUCCESS) {
//				returnStruct = holder.value;
//			} else {
//				ErrorHandling.MiscError(new Exception("Unable to obtain VMS library from ST"));
//			}
//		}
		log.debug("VMSLibHanding.getST_VMSLibrary() END");
		return returnStruct;
	} // end getST_VMSLibrary()

	/**
	 * Removes VMS that are of the same eway code and category, and inserts the new
	 * VMS list
	 * 
	 * @param userID    The user who made the operation
	 * @param vmsType   type of vms (AVMS, EVMS ....)
	 * @param eway_code The expressway code of interest
	 * @param cate      The category of interest
	 * @param list      The VMS list to be updated
	 * @return The number of items inserted & deleted.
	 */

	public static int handleUpdateST_VMS(String userID, ST_VMS_Type vmsType, short eway_code, int cate,
			itransport.T_ST_VMS[] list) {

		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userID);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateST_VMS_Platform(user_profile, vmsType, eway_code, cate, list);
		} else {
			return handleUpdateST_VMS_Fallback(user_profile, vmsType, eway_code, cate, list);
		}
	}

	private static int handleUpdateST_VMS_Platform(UserProfile user_profile, ST_VMS_Type vmsType, short eway_code,
			int cate, itransport.T_ST_VMS[] list) {

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceST_VMS(vmsType, eway_code, cate, list);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("DB_VMS_Lib.replaceST_" + vmsType.toString() + "() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("ST_" + vmsType.toString(), eway_code, cate);

			// Signal ST
			ret = CorbaClientST.OS_VMSLibrary_Update(vmsType, (short) cate, eway_code, list);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to ST. Writing error log
				log.error("Problem sending to ST.");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < list.length; i++) {
					sb.append(LogString.toString(list[i]));
				}
				ErrorHandling.ST_DBSync_Error(user_profile, "OS_VMSLibrary_Update()", "VMSType = [" + vmsType.hashCode()
						+ "] EwayCode = [" + eway_code + "] Category = [" + cate + "] TIDList[" + sb.toString() + "]");

			}

			// log user activity
			String logString = "";
			for (int i = 0; i < list.length; i++) {
				logString += LogString.toString(list[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "ST_" + vmsType.toString() + "_LIB_U", "" + eway_code,
					"Category = " + cate + "|" + logString);
		}
		return ret;
	} // end handleUpdateST_VMS_Platform()

	private static int handleUpdateST_VMS_Fallback(UserProfile user_profile, ST_VMS_Type vmsType, short eway_code,
			int cate, itransport.T_ST_VMS[] list) {

		int ret = CorbaClientST.OS_VMSLibrary_Update(vmsType, (short) cate, eway_code, list);
		// log user activity
		String logString = "";
		for (int i = 0; i < list.length; i++) {
			logString += LogString.toString(list[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "ST_" + vmsType.toString() + "_LIB_U", "" + eway_code,
				"Category = " + cate + "|" + logString);
		return ret;
	}

	public static VMSLibGeneralStruct[] getEwayVMSCategory(short eway_code) {
		log.debug("VMSLibHandling.getEwayVMSCategory() START");
		VMSLibGeneralStruct[] returnStruct = null;
		try {
			returnStruct = DB_VMS_Lib.getEwayVMSCategory(eway_code);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VMSLibHandling.getEwayVMSCategory() END");
		return returnStruct;
	}

	/**
	 * Retrieve EA Corridor
	 * 
	 * @return An array of Eac_Config_VMS_Lib
	 */
	public static Eac_Config_VMS_Lib[] getEAConfig() {
		log.debug("VMSLibHanding.getEAConfig() START");
		Eac_Config_VMS_Lib[] returnStruct = null;
		try {
			returnStruct = DB_VMS_Lib.retrieveEACConfig();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VMSLibHanding.getEAConfig() END");
		return returnStruct;
	} // end getEAConfig()

	/**
	 * Retrieve PGS Area
	 * 
	 * @return An array of Pgs_Config_VMS_Lib
	 */
	public static Pgs_Config_VMS_Lib[] getPGSConfig() {
		log.debug("VMSLibHanding.getPGSConfig() START");
		Pgs_Config_VMS_Lib[] returnStruct = null;
		try {
			returnStruct = DB_VMS_Lib.retrievePGSConfig();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("VMSLibHanding.getPGSConfig() END");
		return returnStruct;
	} // end getPGSConfig()

	public static T_TSP[] getTSPLibrary(short eway_code, int cate) {
		try {
			return DB_VMS_Lib.retrieveTSP(eway_code, cate);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	public static T_TTP[] getTTPLibrary(short eway_code, int cate) {
		try {
			return DB_VMS_Lib.retrieveTTP(eway_code, cate);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	public static T_TEP[] getTEPLibrary(short eway_code, int cate) {
		try {
			return DB_VMS_Lib.retrieveTEP(eway_code, cate);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	public static T_TIP[] getTIPLibrary(short eway_code, int cate) {
		try {
			return DB_VMS_Lib.retrieveTIP(eway_code, cate);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	public static T_TIC[] getTICLibrary(short eway_code, int cate) {

		try {
			return DB_VMS_Lib.retrieveTIC(eway_code, cate);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	public static int handleUpdateTSP(String userid, short eway_code, int cate, T_TSP[] tspSeq) {
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTSP_Platform(user_profile, eway_code, cate, tspSeq);
		} else {
			return handleUpdateTSP_Fallback(user_profile, eway_code, cate, tspSeq);
		}
	}

	private static int handleUpdateTSP_Platform(UserProfile user_profile, short eway_code, int cate, T_TSP[] tspSeq) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTSP(eway_code, cate, tspSeq);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("replaceTSP() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TSP", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TSP(eway_code, cate, Configs.getRunningMode(), tspSeq);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < tspSeq.length; i++) {
					sb.append(LogString.toString(tspSeq[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TSP",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] tspSeq[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < tspSeq.length; i++) {
				logString += LogString.toString(tspSeq[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TSP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	}

	private static int handleUpdateTSP_Fallback(UserProfile user_profile, short eway_code, int cate, T_TSP[] tspSeq) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TSP(eway_code, cate, Configs.getRunningMode(), tspSeq);
		// log user activity
		String logString = "";
		for (int i = 0; i < tspSeq.length; i++) {
			logString += LogString.toString(tspSeq[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TSP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTTP(String userid, short eway_code, int cate, T_TTP[] ttpSeq) {
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTTP_Platform(user_profile, eway_code, cate, ttpSeq);
		} else {
			return handleUpdateTTP_Fallback(user_profile, eway_code, cate, ttpSeq);
		}
	}

	private static int handleUpdateTTP_Platform(UserProfile user_profile, short eway_code, int cate, T_TTP[] ttpSeq) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTTP(eway_code, cate, ttpSeq);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("replaceTTP() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TTP", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TTP(eway_code, cate, Configs.getRunningMode(), ttpSeq);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < ttpSeq.length; i++) {
					sb.append(LogString.toString(ttpSeq[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TTP",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] ttpSeq[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < ttpSeq.length; i++) {
				logString += LogString.toString(ttpSeq[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TTP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	}

	private static int handleUpdateTTP_Fallback(UserProfile user_profile, short eway_code, int cate, T_TTP[] ttpSeq) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TTP(eway_code, cate, Configs.getRunningMode(), ttpSeq);
		// log user activity
		String logString = "";
		for (int i = 0; i < ttpSeq.length; i++) {
			logString += LogString.toString(ttpSeq[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TTP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTEP(String userid, short eway_code, int cate, T_TEP[] tepSeq) {
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTEP_Platform(user_profile, eway_code, cate, tepSeq);
		} else {
			return handleUpdateTEP_Fallback(user_profile, eway_code, cate, tepSeq);
		}
	}

	private static int handleUpdateTEP_Platform(UserProfile user_profile, short eway_code, int cate, T_TEP[] tepSeq) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTEP(eway_code, cate, tepSeq);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("replaceTEP() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TEP", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TEP(eway_code, cate, Configs.getRunningMode(), tepSeq);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < tepSeq.length; i++) {
					sb.append(LogString.toString(tepSeq[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TEP",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] tepSeq[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < tepSeq.length; i++) {
				logString += LogString.toString(tepSeq[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TEP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	}

	private static int handleUpdateTEP_Fallback(UserProfile user_profile, short eway_code, int cate, T_TEP[] tepSeq) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TEP(eway_code, cate, Configs.getRunningMode(), tepSeq);
		// log user activity
		String logString = "";
		for (int i = 0; i < tepSeq.length; i++) {
			logString += LogString.toString(tepSeq[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TEP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTIP(String userid, short eway_code, int cate, T_TIP[] tipSeq) {
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTIP_Platform(user_profile, eway_code, cate, tipSeq);
		} else {
			return handleUpdateTIP_Fallback(user_profile, eway_code, cate, tipSeq);
		}
	}

	private static int handleUpdateTIP_Platform(UserProfile user_profile, short eway_code, int cate, T_TIP[] tipSeq) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTIP(eway_code, cate, tipSeq);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("replaceTIP() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TIP", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TIP(eway_code, cate, Configs.getRunningMode(), tipSeq);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < tipSeq.length; i++) {
					sb.append(LogString.toString(tipSeq[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TIP",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] tipSeq[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < tipSeq.length; i++) {
				logString += LogString.toString(tipSeq[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TIP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	}

	private static int handleUpdateTIP_Fallback(UserProfile user_profile, short eway_code, int cate, T_TIP[] tipSeq) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TIP(eway_code, cate, Configs.getRunningMode(), tipSeq);
		// log user activity
		String logString = "";
		for (int i = 0; i < tipSeq.length; i++) {
			logString += LogString.toString(tipSeq[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TIP_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}

	public static int handleUpdateTIC(String userid, short eway_code, int cate, T_TIC[] ticSeq) {
		UserProfile user_profile = UserLogHandling.retrieveUserProfile(userid);
		if (user_profile == null) {
			Exception e = new Exception("User Profile Not Found for User ID=" + userid);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (GlobalVars.isPlatformMode()) {
			return handleUpdateTIC_Platform(user_profile, eway_code, cate, ticSeq);
		} else {
			return handleUpdateTIC_Fallback(user_profile, eway_code, cate, ticSeq);
		}
	}

	private static int handleUpdateTIC_Platform(UserProfile user_profile, short eway_code, int cate, T_TIC[] ticSeq) {
		// added by CSK. if unable to connect to EMAS database, return fail.
		if (!CorbaClientEMAS2.isConnectionOK()) {
			log.debug("Problem connecting to EMAS database. Aborting operation.");
			return GlobalVars.RETURN_FAILED; // to indicate no update done.
		}

		int count = 0;
		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			count = DB_VMS_Lib.replaceTIC(eway_code, cate, ticSeq);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}

		if (count == 0) {
			log.debug("replaceTIP() Nothing replaced - no update");
		} else {
			// Signal other CCMs
			informIW("TIC", eway_code, cate);

			// Signal EMAS
			ret = CorbaClientEMAS2.OE_SetVMS_TIC(eway_code, cate, Configs.getRunningMode(), ticSeq);
			if (ret != GlobalVars.RETURN_SUCCESS) {
				// problem sending to EMAS. Writing error log
				log.debug("Problem sending to EMAS. Writing to ErrorLog [" + ErrorHandling.getEMASDBSyncErrorFile()
						+ "]");
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < ticSeq.length; i++) {
					sb.append(LogString.toString(ticSeq[i]));
				}
				ErrorHandling.EMAS_DBSync_Error(user_profile, "OE_SetVMS_TIC",
						"EwayCode = [" + eway_code + "] Category = [" + cate + "] ticSeq[" + sb.toString() + "]");
			}

			// log user activity
			String logString = "";
			for (int i = 0; i < ticSeq.length; i++) {
				logString += LogString.toString(ticSeq[i]);
			}
			DB_His_Log.logOPECmd(user_profile, "TIC_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		}
		return ret;
	}

	private static int handleUpdateTIC_Fallback(UserProfile user_profile, short eway_code, int cate, T_TIC[] ticSeq) {
		int ret = CorbaClientEMAS2.OE_SetVMS_TIC(eway_code, cate, Configs.getRunningMode(), ticSeq);
		// log user activity
		String logString = "";
		for (int i = 0; i < ticSeq.length; i++) {
			logString += LogString.toString(ticSeq[i]);
		}
		DB_His_Log.logOPECmd(user_profile, "TIC_LIB_U", "" + eway_code, "Category = " + cate + "|" + logString);
		return ret;
	}
}
