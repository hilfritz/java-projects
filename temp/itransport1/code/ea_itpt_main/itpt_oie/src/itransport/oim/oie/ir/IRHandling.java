package itransport.oim.oie.ir;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.log4j.Logger;

import itransport.IR_Main;
import itransport.IR_Partner;
import itransport.IR_Weather;
import itransport.IR_WeatherHelper;
import itransport.Itpt_IR;
import itransport.T_ELS;
import itransport.oim.oie.alert.TrafficAlertCamInfo;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_Eway_Ptz_Viewing_Config;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.db.ope.DB_Junc_Ptz_Viewing_Config;
import itransport.oim.oie.intf.kpe.KPE_MCE_Finished_Info;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This class implements all IR hanlding logic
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

public class IRHandling {
	private static Logger log = Logger.getLogger(IRHandling.class);
	// The buffer to hold all current IRs
	private static IR_Buffer _ir_buffer = IR_Buffer.getInstance();

	// To EMAS buffer to hold all IRs sent to EMAS for getting ELS ID back, so
	// when EMAS send
	// back ELS ID, we know which IR it is for.
	// This buffer has its own thread to split IR and call CorbaClientEMAS2
	private static IR_ToEMAS_Buffer _toemas_buffer = new IR_ToEMAS_Buffer();

	// To ST buffer to hold all IRs sent to ST for getting ELS ID back, so when
	// ST send
	// back ELS ID, we know which IR it is for.
	// This buffer has its own thread to split IR and call CorbaClientST
	private static IR_ToST_Buffer _toST_buffer = new IR_ToST_Buffer();

	// added by Wang Dongyun on 04/03/2005 for KPE
	private static IR_To_KPE_MCE_Buffer _to_kpe_mce_buffer = new IR_To_KPE_MCE_Buffer();
	//

	// added by MTAN on 31/12/2010 for EA
	private static IR_ToEA_Buffer _toEA_buffer = new IR_ToEA_Buffer();
	//

	// to hold all finished KPE IR info (els id,ir id and finished time)
	private static IR_KPE_MCE_Finished_Buffer _kpe_mce_finished_buffer = new IR_KPE_MCE_Finished_Buffer();

	/**
	 * get an IR_Item by given IR ID
	 * 
	 * @param ir_id
	 *            int
	 * @return IR_Item
	 */
	public static IR_Item getIR_Item(int ir_id) {
		IR_Item item = _ir_buffer.get(ir_id);
		return item;
	}

	public static Itpt_IR getNullIR() {
		// return a null ir to IW for easeing the Corba complaint
		IR_Main ir_main = new IR_Main();
		ir_main.Partner = new IR_Partner[0];

		IR_Weather iw = new IR_Weather();
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_WeatherHelper.insert(any, iw);

		return new Itpt_IR(ir_main, any, -1, false, (short) 0, -1);
	}

	public static Itpt_IR[] getItptIRFromBuffer() {
		// get all current ir from buffer
		return _ir_buffer.getAllIR();
	}

	/**
	 * When started, OIE read ELS from EMAS database (via EMAS interface2).
	 * Because one IR can split into 2 ELS when saving to EMAS if there is a
	 * slow traffic for this IR. These 2 ELS should merg into 1 IR.
	 * 
	 * @param els
	 *            T_ELS[]
	 * @return IR_Item[]
	 */
	public static IR_Item[] mergeIRList(T_ELS[] els) {
		log.debug("mergeIRList(T_ELS) Start, Merge ELS Got From EMAS Into IR");
		Map<String, T_ELS> mapAll = new HashMap<String, T_ELS>();
		Map<String, T_ELS> mapMain = new TreeMap<String, T_ELS>();
		Map<String, T_ELS> mapDepend = new TreeMap<String, T_ELS>();

		// put all els in mapAll, els id as key
		for (int i = 0; i < els.length; i++) {
			log.debug("mergeIRList(T_ELS), ELS[" + i + "]=" + els[i].toString());
			mapAll.put(String.valueOf(els[i].ELSID), els[i]);
		}

		// seperate els into 2 group. main els and depend els
		for (int i = 0; i < els.length; i++) {
			if (els[i].CauseELS == IR_Item.INVALID_ELS_ID) { // this should be
																// a main els
				log.debug("mergeIRList(T_ELS), Cause ELS ID=Invalide (Main), ELS ID="
						+ els[i].ELSID);
				mapMain.put(String.valueOf(els[i].ELSID), els[i]);
			} else { // to get the cause els
				T_ELS causeELS = mapAll.get(String.valueOf(els[i].CauseELS));
				if (causeELS == null) { // cause els not found, so this is a
										// main els
					log.debug("mergeIRList(T_ELS), Cause ELS ID Not Found (Main), ELS ID="
							+ els[i].ELSID);
					mapMain.put(String.valueOf(els[i].ELSID), els[i]);
				} else { // if cause els found, to see if it can be merged
					if (IR_Item.canBeMerged(causeELS, els[i])) { // yes, it is a
																	// depend
																	// els
						log.debug("mergeIRList(T_ELS), Cause ELS Found and Can Be Merged (Depend), ELS ID="
								+ els[i].ELSID);
						mapDepend.put(String.valueOf(els[i].ELSID), els[i]);
					} else { // no, it is a main els
						log.debug("mergeIRList(T_ELS), Cause ELS ID Found But Cannot Be Merged (Main), ELS ID="
								+ els[i].ELSID);
						mapMain.put(String.valueOf(els[i].ELSID), els[i]);
					}
				}
			}
		}
		IR_Item[] ret = mergeIRList(mapMain, mapDepend);
		log.debug("mergeIRList(T_ELS) End");
		return ret;
	}

	private static IR_Item[] mergeIRList(Map<String, T_ELS> mapMain,
			Map<String, T_ELS> mapDepend) {
		log.debug("mergeIRList(Map, Map) Begin");

		// only called in fallback (switched from platform)
		List<IR_Item> list = new LinkedList<IR_Item>();

		Iterator<T_ELS> itDepend = mapDepend.values().iterator();
		while (itDepend.hasNext()) {
			T_ELS els2 = itDepend.next();
			T_ELS els1 = mapMain.remove(String.valueOf(els2.CauseELS));
			if (els1 != null) { // should always true
				log.debug("mergeIRList(Map, Map), Merge 2 ELS Into IR, ELS ID="
						+ els1 + ", Depend ELS ID=" + els2);
				IR_Item item = IR_Item.mergeELSIntoOneIR(els1, els2); // ,
																		// geoinfo);
				if (item != null) {
					list.add(item);
				}
			} else {
				log.debug("mergeIRList(Map, Map), Wrong, Depend ELS ID=" + els2
						+ " Has No Cause ELS ID");
			}
		}

		// after all depend els handled, the els left in mapMain is the ones
		// that own no dependent els
		Iterator<T_ELS> itMain = mapMain.values().iterator();
		while (itMain.hasNext()) {
			T_ELS els1 = itMain.next();
			log.debug("mergeIRList(Map, Map), Change 1 ELS To IR, ELS ID="
					+ els1);
			IR_Item item = IR_Item.ELSToIR(els1); // , geoinfo);
			if (item != null) {
				list.add(item);
			}
		}

		// geoinfo.disconnect();
		log.debug("mergeIRList(Map, Map) Merge Done, To Get Cause IR ID From Cause ELS ID");

		// all els merged, saved to db and ir id got, we will change cause els
		// id into ir id
		// now the cause ir id is set as cause els id (must be a els id1 of a
		// ir)
		// put the relation in map (els id1 as key, ir id as value)
		IR_Item[] ret = list.toArray(new IR_Item[0]);
		Map<Integer, Integer> els_irMap = new HashMap<Integer, Integer>();
		for (int i = 0; i < ret.length; i++) {
			Integer elsID = new Integer(ret[i].getELSID1());
			Integer irID = new Integer(ret[i].getIR_ID());
			els_irMap.put(elsID, irID);
		}

		// after merge, the irmain.cause is actually cause els id, now we need
		// to change it to ir ie
		for (int i = 0; i < ret.length; i++) {
			Integer causeELSID = new Integer(ret[i].getCauseIRID());
			Integer irID = els_irMap.get(causeELSID);
			if (irID != null) { // we find the casue ir
				log.debug("mergeIRList(Map, Map), Cause ELS ID=" + causeELSID
						+ " Changed To Cause IR ID=" + irID);
				ret[i].setCauseIRID(irID.intValue());
			} else { // cause ir id can not be found
				log.debug("mergeIRList(Map, Map), Cause ELS ID=" + causeELSID
						+ " Changed To Invalide IR ID");
				ret[i].setCauseIRID(IR_Item.INVALIDE_IR_ID);
			}
		}

		log.debug("mergeIRList(Map, Map), To Update Cause IR ID");
		// update cause ir id into database
		for (int i = 0; i < ret.length; i++) {
			ret[i].updateCauseIRID();
		}

		log.debug("mergeIRList(Map, Map) End");
		return ret;
	}

	/**
	 * Return historical IR to IW according to start date and end date
	 * 
	 * @param start_date
	 *            long
	 * @param end_date
	 *            long
	 * @return Itpt_IR[]
	 */
	public static Itpt_IR[] getHisItptIR(long start_date, long end_date) {
		return InitIR.getHisIRFromDB(start_date, end_date);
	}

	/**
	 * in normal star up of oie (platform to platform), read all current ir from
	 * db to buffer
	 */
	public static void initCurrentIRBufferFromDB() {
		log.debug("initCurrentIRBufferFromDB() Start");
		IR_Item[] items = InitIR.getIRItemsFromDB();
		_ir_buffer.add(items);
		log.debug("initCurrentIRBufferFromDB() End");
		// CorbaEventChannel.IRListRefresh();//no use to send event because now
		// corba is not ready
	}

	/**
	 * when OIE starts in platform mode, initialize to KPE buffer 1. restore all
	 * IR ID from db 2. copy ir item for each IR ID from current buffer, or 3.
	 * try to find it from historical IR
	 */
	public static void initIR_To_KPE_MCE_Buffer() {
		_to_kpe_mce_buffer.init(_ir_buffer);
	}

	/**
	 * when switch from platform to fallback, read from EMAS2
	 */
	public static void initCurrentIRBufferFromEMAS2() {
		log.debug("initCurrentIRBufferFromEMAS2() Start");
		DB_IR.deleteAll(); // first delete all ir from current IR table
		IR_Item[] items = InitIR.getIRItemsFromEMAS2(); // then get the most
														// updated ones from
														// emas2
		log.debug("initCurrentIRBufferFromEMAS2() To Add IR Got From EMAS Into Buffer");
		_ir_buffer.add(items);

		// mysterious error, in fallback, the IR in buffer but not saved into
		// db, so here we check
		// again to see if we need to save--Sep. 17, 2004, Chen Gang
		for (int i = 0; i < items.length; i++) {
			try {
				if (!DB_IR.exists(items[i].getIR_ID())) {
					log.debug("initCurrentIRBufferFromEMAS2(), Call saveToDB() For IR ID="
							+ items[i].getIR_ID());
					items[i].saveToDB();
				} else {
					log.debug("initCurrentIRBufferFromEMAS2(), No Need To Call saveToDB() For IR ID="
							+ items[i].getIR_ID());
				}
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		} // for--Sep. 17, 2004, Chen Gang

		CorbaEventChannel.IRListRefresh();
		log.debug("initCurrentIRBufferFromEMAS2() End");
	}

	/**
	 * when switch from platform to fallback, read from Short Tunnel September
	 * 2006 Yang xiaobo
	 */
	public static void initCurrentIRBufferFromST() {
		log.debug("initCurrentIRBufferFromST() Start");
		// DB_IR.deleteAll(); //first delete all ir from current IR table
		IR_Item[] items = InitIR.getIRItemsFromST(); // then get the most
														// updated ones from ST
		log.debug("initCurrentIRBufferFromST() To Add IR Got From ST Into Buffer");
		_ir_buffer.add(items);

		for (int i = 0; i < items.length; i++) {
			try {
				if (!DB_IR.exists(items[i].getIR_ID())) {
					log.debug("initCurrentIRBufferFromST(), Call saveToDB() For IR ID="
							+ items[i].getIR_ID());
					items[i].saveToDB();
				} else {
					log.debug("initCurrentIRBufferFromST(), No Need To Call saveToDB() For IR ID="
							+ items[i].getIR_ID());
				}
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}

		CorbaEventChannel.IRListRefresh();
		log.debug("initCurrentIRBufferFromST() End");
	}

	/**
	 * when switch from platform to fallback, read from EA October 2010 MTAN
	 */
	public static void initCurrentIRBufferFromEA() {
		log.debug("initCurrentIRBufferFromEA() Start");
		// DB_IR.deleteAll(); //first delete all ir from current IR table
		IR_Item[] items = InitIR.getIRItemsFromEA(); // then get the most
														// updated ones from EA
		log.debug("initCurrentIRBufferFromEA() To Add IR Got From EA Into Buffer");

		for (int i = 0; i < items.length; i++) {
			try {
				if (!DB_IR.exists(items[i].getIR_ID())) {
					log.debug("initCurrentIRBufferFromEA(), Call saveToDB() For IR ID="
							+ items[i].getIR_ID()
							+ ", EA ID ="
							+ items[i].getELSID1());
					items[i].saveToDB();
				} else {
					log.debug("initCurrentIRBufferFromEA(), No Need To Call saveToDB() For IR ID="
							+ items[i].getIR_ID()
							+ ", EA ID ="
							+ items[i].getELSID1());
				}

				// MTAN 2010-Feb-25: add to buffer after the IR_ID is added.
				_ir_buffer.add(items[i]);
			} catch (Exception e) {
				ErrorHandling.DBError(e);
			}
		}

		CorbaEventChannel.IRListRefresh();
		log.debug("initCurrentIRBufferFromEA() End");
	}

	/**
	 * When an IW operator finish an IR, this function to be called
	 * 
	 * @param user_profile
	 *            UserProfile
	 * @param ir_id
	 *            int
	 * @return int
	 */
	public static int handleFinish(UserProfile user_profile, int ir_id) {
		log.info("handleFinish() Start, ir_id=" + ir_id + ", user_profile="
				+ user_profile.getUserID() + ", iw=" + user_profile.getIwID());

		IR_Item item = _ir_buffer.get(ir_id);
		if (item == null) {
			log.error("IR not Found in Buffer for IR ID=" + ir_id);
			return GlobalVars.RETURN_FAILED;
		}

		// try if this IR can be locked, if no, it means that some user is edit
		// this ir
		if (!IR_Lock_Buffer.lock(user_profile, item)) {
			log.warn("handleFinish() End, ret=-2");
			return -2; // indicate this IR already locked by other user
		}

		int ret;
		if (!item.isEAJunctionIR()) {
			ret = handleFinishNormal(user_profile, ir_id, item);
		} else {
			ret = JunctionIRHandling.handleFinish(user_profile, ir_id, item);
		}
		log.info("handleFinish() End, ret=" + ret);
		return ret;
	}

	private static int handleFinishNormal(UserProfile user_profile, int ir_id,
			IR_Item item) {
		// if an Expressway IR has no ELS ID, do not permit finishing--Jun. 21,
		// 2004, Chen Gang
		if (item.onExpway() && !item.isSimulated()
				&& item.getELSID1() == IR_Item.INVALID_ELS_ID) {
			log.error("IR Without ELS ID, Do Not Permit Finishing");
			return GlobalVars.RETURN_FAILED;
		}

		// when IR is failed to save to database, IR will not be removed from
		// buffer and return fail
		if (!item.isSimulated()) {
			if (item.saveToHisDB() == GlobalVars.RETURN_FAILED) {
				log.error("handleFinish() Fail to save historical IR, IR_ID = "
						+ ir_id);
				return GlobalVars.RETURN_FAILED;
			}
			item.deleteFromDB();
		}

		_ir_buffer.delete(item);

		if (GlobalVars.isPlatformMode()) {
			IPHandling.finishIR(ir_id);
			item.sendPartialIRFinishToDEM();
		} else {
			APHandling.finishIR(ir_id, item.getELSID1(), item.getELSID2());
		}

		if (item.isKPEIR() || item.isMCEIR()) { // added for KPE/MCE, to hold
												// finisded info
			_kpe_mce_finished_buffer.add(item.getELSID1(), item.getIR_ID());
		}
		item.sendIRFinishMsgToAllCCMs();

		if (item.isSTIR()) {
			CorbaClientST.OS_IR_Finished(item.getELSID1());

			if (item.getELSID2() != IR_Item.INVALID_ELS_ID) {
				CorbaClientST.OS_IR_Finished(item.getELSID2());
			}
		}

		if (item.isEAIR()) {
			CorbaClientEA.OI_EA_IR_Finished(item.getELSID1());

			if (item.getELSID2() != IR_Item.INVALID_ELS_ID) {
				CorbaClientEA.OI_EA_IR_Finished(item.getELSID2());
			}
		}

		// after finished, unlock this IR
		IR_Lock_Buffer.unlock(user_profile.getUserID(), item.getIR_ID());

		if (hasSentToKPE(item)) {
			_to_kpe_mce_buffer.finish(item);
		}

		log.info("handleFinish() End, ir_id=" + ir_id);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * An IW operator created a new IR
	 * 
	 * @param user_profile
	 *            UserProfile
	 * @param ir
	 *            IR
	 * @return int
	 */
	public static int handleNew(UserProfile user_profile, itransport.Itpt_IR ir) {
		log.info("handleNew(), ir=" + ir.toString().replace("\n", ""));

		IR_Item item = null;
		try {
			item = IR_Item.create(user_profile, ir);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		processMaxQEndPoint(null, item);

		return handleNewProcessing(user_profile, ir, item);
	}

	protected static int handleNewProcessing(UserProfile user_profile,
			itransport.Itpt_IR ir, IR_Item item) {
		// init els ids in order IW send garbage
		item.setELSID1(IR_Item.INVALID_ELS_ID);
		item.setELSID2(IR_Item.INVALID_ELS_ID);

		if (!item.isSimulated()) {
			item.dispatchChecking();
			item.saveToDB(); // if is NOT simulated, save to db so we get ir id
		} else {
			IR_Item.generateSimulateIRID(item); // else generate a negative ir
												// id

			// add to buffer, the buffer will check to send msg in 15 minutes
			// before the start time of the IR.
		}
		_ir_buffer.add(item);

		if (item.onExpway() && !item.isSimulated()) {
			// split ir and send to emas, to get els id(s) some time later
			// after two els ids got, the table will be updated again (in class
			// IR_toEMAS_Buffer)
			if (item.isSTIR()) {
				log.info("handleNew(), IR ID=" + ir.irmain.IR_ID + ", to ST");
				_toST_buffer.sendNewToST(item);
			} else {
				log.info("handleNew(), IR ID=" + ir.irmain.IR_ID + ", to EMAS");
				_toemas_buffer.sendNewToEMAS(item);
			}
		} else if (item.isEAIR() && !item.isSimulated()) {
			log.info("handleNew(), IR ID=" + ir.irmain.IR_ID + ", to EA");
			_toEA_buffer.sendNewToEA(item);
		}

		setIFMStatus_NewIR(item);
		if (item.needSendNewToDEM()) {
			log.info("handleNew(), IR ID=" + ir.irmain.IR_ID + ", to DEM");
			item.sendPartialIRNewToDEM();
		}

		// automatically lock this IR
		IR_Lock_Buffer.lock(user_profile, item);

		item.sendIRKeyToAllCCMs();
		item.logCMD(IR_Item.LOG_CMD_NEW); // log creation

		// added by Wang Dongyun on 04/03/2005 for KPE
		// version 6.31
		if (item.isInKPEBoundary() && !item.isSimulated()) {
			_to_kpe_mce_buffer.add(item);
		}

		log.info("handleNew() End, IR ID=" + ir.irmain.IR_ID);
		return item.getIR_ID();
	}

	private static void setIFMStatus_NewIR(IR_Item item) {
		if (GlobalVars.isPlatformMode()) {
			if (!SystemStatusHandling.isDEMStatusGood()) {
				log.warn("setIFMStatus_NewIR(), DEM Down");
				item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
			} else if (!SystemStatusHandling.isTEMStatusGood()) {
				log.warn("setIFMStatus_NewIR(), TEM Down");
				item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
			} else if (item.tunnelTotalClosure()) {
				log.info("setIFMStatus_NewIR(), Total Tunnel Closure");
				item.setIFM_Status(IPHandling.IP_NO_REQUEST);
			} else if (item.isOver()) {
				log.info("setIFMStatus_NewIR(), Over");
				item.setIFM_Status(IPHandling.IP_NO_REQUEST);
			} else if (item.isAnticipated() || item.isNotify()) {
				log.info("setIFMStatus_NewIR(), Anticipated or Notify");
				item.setIFM_Status(IPHandling.IP_NO_REQUEST);
			} else if (!IPHandling.isIPAvailable()) {
				log.info("setIFMStatus_NewIR(), Manual Mode");
				item.setIFM_Status(IPHandling.IP_MANUAL_MODE);
			} else {
				log.info("setIFMStatus_NewIR(), In Progress");
				item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
			}
		}
	}

	/**
	 * IW operator opens one IR and clicks "save" button, this function to be
	 * called (to update the correspond IR in buffer with the new passed in
	 * content)
	 * 
	 * @param user_profile
	 *            UserProfile
	 * @param ir
	 *            IR
	 * @param changed_part
	 *            int
	 * @return int
	 */
	public static int handleUpdate(UserProfile user_profile,
			itransport.Itpt_IR ir) {
		log.info("handleUpdate() Start, IR ID=" + ir.irmain.IR_ID);
		IR_Item old = _ir_buffer.get(ir.irmain.IR_ID);

		if (old == null) {
			Exception e = new Exception("No IR Found in Buffer For IR ID="
					+ ir.irmain.IR_ID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		IR_Item item = null;
		try {
			item = IR_Item.create(user_profile, ir);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		processMaxQEndPoint(old, item);

		// item.setDispatchLTM_TIME(old.getDispatchLTM_TIME());
		// item.setDispatchVRS_TIME(old.getDispatchVRS_TIME());

		int ret = GlobalVars.RETURN_FAILED;
		try {
			if (item.isKPEIR() || item.isMCEIR()) {
				ret = handleIRValidate(item);
			} else {
				ret = handleUpdate_Normal(item, old, false);
			}
		} catch (Exception ex) {
			ErrorHandling.MiscError(ex);
			return GlobalVars.RETURN_FAILED;
		}

		log.info("handleUpdate() End, IR ID=" + ir.irmain.IR_ID);
		return ret;
	}

	protected static int handleUpdate_Normal(IR_Item item, IR_Item old,
			boolean isJunction) throws Exception {
		// in case ir id,els id1, els id2 not set by IW
		item.setIR_ID(old.getIR_ID());
		copyELSIDs(item);
		IR_Item checkClose = InitIR.getIRItemFromDB(old.getIR_ID());
		if (checkClose.isOver()) {
			log.info("Add close IR but is updating IR ID, hence not saving:"
					+ checkClose.getIR_IDAsInteger());
			return GlobalVars.RETURN_FAILED;
		} else {
			if (!item.isSimulated()) {
				item.dispatchChecking();
				item.updateDB(); // if is NOT simulated, update db
			}
			_ir_buffer.add(item); // update buffer (replace old one with new)

			if (item.onExpway() && !item.isSimulated()) {
				// split ir and send to emas, to get els id(s) some time later
				// after two els ids got, the table will be updated again (in
				// class
				// IR_toEMAS_Buffer)
				if (item.isSTIR()) {
					log.info("handleUpdate_Normal(), IR ID=" + item.getIR_ID()
							+ ", to ST");
					_toST_buffer.sendUpdateToST(item);
				} else {
					log.info("handleUpdate_Normal(), IR ID=" + item.getIR_ID()
							+ ", to EMAS");
					_toemas_buffer.sendUpdateToEMAS(item);
				}
			} else if (item.isEAIR() && !item.isSimulated()) {
				log.info("handleUpdate_Normal(), IR ID=" + item.getIR_ID()
						+ ", to EA");
				_toEA_buffer.sendUpdateToEA(item);
			}

			setIFMStatus_Update(item, old);
			if (item.isOver()
					&& old.isOver()
					&& (isJunction ? (!item.isEAJunctionIR() && !item
							.isEASubJunctionIR()) : true)) {
				if (item.getIFM_AP_Status() == IPHandling.IP_REQUEST_IN_PROGRESS) {
					log.info("handleUpdate_Normal(), IR ID=" + item.getIR_ID()
							+ ", to DEM (Over, Over, In_Progress)");
					item.sendPartialIRUpdateToDEM();
				} else {
					log.info("handleUpdate_Normal(), IR ID=" + item.getIR_ID()
							+ ", (Over, Over)");
				}
			} else if (item.needSendUpdateToDEM()) {

				log.info("handleUpdate_Normal(), IR ID=" + item.getIR_ID()
						+ ", to DEM");
				item.sendPartialIRUpdateToDEM();
			}

			item.sendIRUpdateMsgToAllCCMs();
			item.logCMD(IR_Item.LOG_CMD_UPDATE); // log update

			if (!item.isSimulated()) {
				if (item.isInKPEBoundary() || hasSentToKPE(item)) {
					_to_kpe_mce_buffer.add(item);
				}
			}

			log.info("handleUpdate_Normal() End, IR ID=" + item.getIR_ID());
			return GlobalVars.RETURN_SUCCESS;
		}

	}

	private static void setIFMStatus_Update(IR_Item item, IR_Item olditem) {
		if (GlobalVars.isPlatformMode()) {
			if (!SystemStatusHandling.isDEMStatusGood()) {
				log.warn("setIFMStatus_Update(), DEM Down");
				item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
			} else if (!SystemStatusHandling.isTEMStatusGood()) {
				log.warn("setIFMStatus_Update(), TEM Down");
				item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
			} else if (item.tunnelTotalClosure()) {
				log.info("setIFMStatus_Update(), Total Tunnel Closure");
				item.setIFM_Status(IPHandling.IP_NO_REQUEST);
			} else if (item.isOver() && olditem.isOver()) {
				if (item.getIFM_AP_Status() == IPHandling.IP_TIME_OUT) {
					log.info("setIFMStatus_Update(), In Progress (Over, Over, Timeout)");
					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
				} else {
					log.info("setIFMStatus_Update(), No Request (Over, Over)");
					item.setIFM_Status(IPHandling.IP_NO_REQUEST);
				}
			} else if (item.isAnticipated() || item.isNotify()) {
				log.info("setIFMStatus_Update(), Anticipated or Notify");
				item.setIFM_Status(IPHandling.IP_NO_REQUEST);
			} else if (!IPHandling.isIPAvailable()) {
				log.info("setIFMStatus_Update(), Manual Mode");
				item.setIFM_Status(IPHandling.IP_MANUAL_MODE);
			} else {
				log.info("setIFMStatus_Update(), Request In Progress");
				item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
			}
		}
	}

	public static int handleClosure(UserProfile user_profile,
			itransport.Itpt_IR ir) {
		log.info("handleClosure() Start, User=" + user_profile + ", IR ID="
				+ ir.irmain.IR_ID);

		IR_Item old = _ir_buffer.get(ir.irmain.IR_ID);
		if (old == null) {
			Exception e = new Exception("No IR Found in Buffer For IR ID="
					+ ir.irmain.IR_ID);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		IR_Item item = null;
		try {
			item = IR_Item.create(user_profile, ir);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		processMaxQEndPoint(old, item);

		int ret;

		if (item.isKPEIR() || item.isMCEIR()) {
			ret = handleIRValidate(item);
		} else {
			ret = handleClosure_Normal(item, old, false);
		}

		log.info("handleClosure() End, ret=" + ret);
		return ret;
	}

	protected static int handleClosure_Normal(IR_Item item, IR_Item old,
			boolean isJunction) {
		// in case ir id,els id1, els id2 not set by IW
		item.setIR_ID(old.getIR_ID());
		copyELSIDs(item);

		if (!item.isSimulated()) {
			item.dispatchChecking();
			item.updateDB(); // if is NOT simulated, update db
		}
		_ir_buffer.add(item); // update buffer (replace old one with new)

		if (item.onExpway() && !item.isSimulated()) {
			// log.info("handleClosure(), IR ID=" + item.getIR_ID() + ", Send
			// Closure ON
			// EXPRESSWAY");
			// split ir and send to emas, to get els id(s) some time later
			// after two els ids got, the table will be updated again (in class
			// IR_toEMAS_Buffer)
			if (item.isSTIR()) {
				log.info("handleClosure(), IR ID=" + item.getIR_ID()
						+ ", to ST");
				_toST_buffer.sendCloseToST(item);
			} else {
				log.info("handleClosure(), IR ID=" + item.getIR_ID()
						+ ", to EMAS");
				_toemas_buffer.sendCloseToEMAS(item);
			}
		} else if (item.isEAIR() && !item.isSimulated()) {
			log.info("handleClosure(), IR ID=" + item.getIR_ID() + ", to EA");
			_toEA_buffer.sendCloseToEA(item);
		}

		setIFMStatus_Update(item, old);
		if (item.isOver()
				&& old.isOver()
				&& (isJunction ? (!item.isEAJunctionIR() && !item
						.isEASubJunctionIR()) : true)) {
			if (item.getIFM_AP_Status() == IPHandling.IP_REQUEST_IN_PROGRESS) {
				log.info("handleClosure(), IR ID=" + item.getIR_ID()
						+ ", to DEM (Over, Over, In_Progress)");
				item.sendPartialIRUpdateToDEM();
			} else {
				log.info("handleClosure(), IR ID=" + item.getIR_ID()
						+ ", (Over, Over)");
			}
		} else if (item.needSendUpdateToDEM()) {
			log.info("handleClosure(), IR ID=" + item.getIR_ID() + ", to DEM");
			item.sendPartialIRUpdateToDEM();
		}

		item.sendIRClosureMsgToAllCCMs();
		item.logCMD(IR_Item.LOG_CMD_CLOSURE);

		// added by Wang Dongyun on 04/03/2005 for KPE
		// version 6.31
		if (!item.isSimulated()) {
			if (item.isInKPEBoundary() || hasSentToKPE(item)) {
				_to_kpe_mce_buffer.add(item);
			}
		}
		//

		return GlobalVars.RETURN_SUCCESS;
	}

	public static int handleHistUpdate(UserProfile user_profile, Itpt_IR ir) {
		log.info("handleHistUpdate() Start, IR ID=" + ir.irmain.IR_ID
				+ ", user_profile=" + user_profile.getUserID() + ", comments="
				+ ir.irmain.COMMENTS.replace("\n", " "));
		IR_Item item = null;
		try {
			item = IR_Item.create(user_profile, ir);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		item.setIR_ID(ir.irmain.IR_ID);
		item.updateHisDB();
		CorbaEventChannel.notifyHistIRUpdate(ir.irmain.IR_ID,
				ir.irmain.COMMENTS);
		log.info("handleHistUpdate() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static void changeCauseELSIDToIRID(Itpt_IR ir) {
		// cause els id need to change to ir id in fallback mode when an IR
		// passed from IW->OIE
		int cause_els_id = ir.irmain.CAUSE;

		IR_Item item = _ir_buffer.getFromELSID1(cause_els_id);

		if (item != null) {
			ir.irmain.CAUSE = item.getIR_ID();
		} else {
			log.debug("No IR ID Found in Buffer For Cause ELS ID="
					+ cause_els_id);
			ir.irmain.CAUSE = IR_Item.INVALIDE_IR_ID;
		}
	}

	public static void changeCauseIRIDToELSID(Itpt_IR ir) {
		int cause_ir_id = ir.irmain.CAUSE;
		if (cause_ir_id == IR_Item.INVALIDE_IR_ID) {
			ir.irmain.CAUSE = IR_Item.INVALID_ELS_ID;
			return;
		}

		IR_Item item = _ir_buffer.get(cause_ir_id);

		if (item != null) {
			ir.irmain.CAUSE = item.getELSID1();
		} else {
			log.debug("changeCauseIRIDToELSID(), No ELS ID Found in Buffer For Cause IR ID="
					+ cause_ir_id);
			ir.irmain.CAUSE = IR_Item.INVALIDE_IR_ID;
		}
	}

	public static void changeHisCauseIRIDToELSID(Itpt_IR ir) {
		int ir_id = ir.irmain.CAUSE;
		long els_id = IR_Item.INVALID_ELS_ID;
		try {
			els_id = DB_IR.getELSID1byIRID(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		ir.irmain.CAUSE = (int) els_id;
	}

	public static int getIRIDByELSID(int els_id) {
		if (els_id == IR_Item.INVALID_ELS_ID) {
			return IR_Item.INVALIDE_IR_ID;
		}

		IR_Item item = _ir_buffer.getFromELSID1(els_id);

		if (item != null) { // it must be a curretn ir
			return item.getIR_ID();
		}

		// not in buffer, may be a history ir id
		try {
			return DB_His_IR.getIRIDbyELSID1(els_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return IR_Item.INVALIDE_IR_ID;
		}
	}

	public static TrafficAlertCamInfo getCameraInfo(int ir_id) {
		IR_Item ir_item = _ir_buffer.get(ir_id);
		if (ir_item == null) {
			return null;
		}

		try {
			if (ir_item.onExpway()) {
				return DB_Eway_Ptz_Viewing_Config
						.getOne(ir_item.getIR().irmain);
			} else {
				return DB_Junc_Ptz_Viewing_Config
						.getOne(ir_item.getIR().irmain.DN_LINK_ID);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		}
	}

	/**
	 * IR set as manual means IW operator dose not want IP from Inference
	 * 
	 * @param ir_id
	 *            int
	 * @param manual
	 *            boolean
	 * @return int
	 */
	public static int setManual(int ir_id, boolean manual) {
		IR_Item ir_item = _ir_buffer.get(ir_id);
		if (ir_item == null) {
			log.warn("setManual(), IR Not Found In Buffer For IR ID=" + ir_id);
			return GlobalVars.RETURN_FAILED;
		}
		if (CorbaClientDEM.OD_IP_Manual(manual, ir_id) == GlobalVars.RETURN_SUCCESS) {
			log.debug("setManual(), Call OD_IP_Manual() Success");
			ir_item.setManul(manual);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.debug("setManual(), Call OD_IP_Manual() Failed");
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static Itpt_IR getHisIR(int ir_id) {
		return InitIR.getHisIRFromDB(ir_id);
	}

	// every time when EMAS Interface2 ready, call this function to synchronize
	// every IR,
	// of which the update/new is failed
	public static void synWithEMAS() {
		_toemas_buffer.synWithEMAS();
	}

	// every time when ST Interface ready, call this function to synchronize
	// every IR,
	// of which the update/new is failed
	public static void synWithST() {
		_toST_buffer.synWithST();
	}

	// every time when EA Interface ready, call this function to synchronize
	// every IR,
	// of which the update/new is failed
	public static void synWithEA() {
		_toEA_buffer.synWithEA();
	}

	public static void setELSIDs(int ir_id, int els_id1, int els_id2) {
		_ir_buffer.setELSIDs(ir_id, els_id1, els_id2);
	}

	/**
	 * copy old ELS IDs to passed in IR_Item
	 * 
	 * @param ir_item
	 *            IR_Item
	 */
	public static void copyELSIDs(IR_Item ir_item) {
		_ir_buffer.copyELSIDs(ir_item);
	}

	/**
	 * Read historical IR from history database by given plat num, start time
	 * and end time
	 * 
	 * @param plat_num
	 *            String
	 * @param start_time
	 *            long
	 * @param end_time
	 *            long
	 * @return Itpt_IR[]
	 */
	public static Itpt_IR[] GetHistIRListByPlatNum(String plat_num,
			long start_time, long end_time) {
		Integer[] id = DB_His_IR.getHisIRIDByPlatNum(plat_num, start_time,
				end_time);
		List<Itpt_IR> list = new LinkedList<Itpt_IR>();
		for (int i = 0; i < id.length; i++) {
			Itpt_IR ir = InitIR.getHisIRFromDB(id[i].intValue());
			if (ir != null) {
				list.add(ir);
			} else {
				log.error("GetHistIRListByPlatNum(), No IR Found For ID ID="
						+ id[i].intValue());
			}
		}
		return list.toArray(new Itpt_IR[0]);
	}

	// added for KPE, Sep. 09, 2005, Chen Gang
	/**
	 * send a IR to KPE (put into buffer, the sending thread in this buffer will
	 * send it)
	 * 
	 * @param ir_item
	 *            IR_Item
	 */
	public static void sendToKPE(IR_Item ir_item) {
		_to_kpe_mce_buffer.add(ir_item);
	}

	/**
	 * send all Open IR to ST
	 * 
	 * @param ir_item
	 *            IR_Item
	 */
	public static void sendAllSTIRToST() {
		IR_Item[] ir_items = _ir_buffer.getAllIR_Items();

		for (int i = 0; i < ir_items.length; i++) {
			if (ir_items[i].isSTIR()) {
				_toST_buffer.sendUpdateToST(ir_items[i]);
			}
		}
	}

	/**
	 * send all Open IR to EA during link recovery
	 * 
	 * @param ir_item
	 *            IR_Item
	 */
	// public static void sendAllEAIRToEA() {
	// IR_Item[] ir_items = _ir_buffer.getAllIR_Items();
	// List<IncidentData> vtr = new ArrayList<IncidentData>();
	//
	// for (int i = 0; i < ir_items.length; i++) {
	// if (ir_items[i].isEAIR()) {
	// copyELSIDs(ir_items[i]);
	//
	// // If the IR has valid ELS ID1 (already sent to EA), and still Open,
	// // put in separate queue
	// if (ir_items[i].getELSID1() != IR_Item.INVALIDE_ELS_ID &&
	// !ir_items[i].isOver()) {
	// IncidentData ir = ir_items[i].getEAIr();
	// vtr.add(ir);
	// } else {
	// _toEA_buffer.sendUpdateToEA(ir_items[i]);
	// }
	// }//if it is EA IR
	//
	// }//end of Looping
	//
	// //Send all Open IR updates with EA_IR_ID to EA
	//
	// IncidentData[] irList;
	// if(vtr.size() > 0)
	// {
	// irList = (IncidentData[])vtr.toArray(new IncidentData[0]);
	// int ret = CorbaClientEA.OI_EA_IR_SetList(irList);
	//
	// log.debug("sendIR to EA result="+ret+", size="+irList.length);
	// }
	//
	// }

	/**
	 * if an IR has been sent to KPE before (return true), it should be always
	 * sent to KPE hereafter
	 * 
	 * @param ir_item
	 *            IR_Item
	 * @return boolean
	 */
	public static boolean hasSentToKPE(IR_Item ir_item) {
		return _to_kpe_mce_buffer.contains(ir_item.getIR_IDAsInteger());
	}

	/**
	 * a KPE IR comes from KPE interface
	 * 
	 * @param ir
	 *            IR
	 * @return int
	 */
	public static int handleIRFromKPE(itransport.IR ir) {
		// set IR ID=0 (no IR ID comes from KPE, we set it as 0)
		// and ELS ID2=-10 (for any IR from KPE, it means a new/updated IR not
		// viewed by any IW optr)
		ir.irmain.IR_ID = 0;
		ir.irmain.ELS_ID2 = IR_Item.KPE_IR_BRAND_NEW;

		IR_Item item = null;
		try {
			item = IR_Item.create(UserProfile.getNullUserProfile(), ir);
			log.debug("handleIRFromKPE() - " + item.toString());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}

		// first to see the KPE IR is new or update, for KPE IR, the ELS ID1
		// this the key
		IR_Item old_item = _ir_buffer.getFromELSID1(ir.irmain.ELS_ID1);
		if (old_item == null) {
			return handleIRFromKPE_New(item);
		} else {
			if (item.isOver()) {
				return handleIRFromKPE_Over(item, old_item);
			} else {
				return handleIRFromKPE_Update(item, old_item);
			}
		}
	}

	/**
	 * a KPE IR comes from KPE interface, which is new (not found in current IR
	 * buffer)
	 * 
	 * @param item
	 *            IR_Item
	 * @return int
	 */
	private static int handleIRFromKPE_New(IR_Item item) {
		processMaxQEndPoint(null, item);

		if (item.isOver()) {
			// a new IR with status==over
			KPE_MCE_Finished_Info finished_info = _kpe_mce_finished_buffer
					.get(item.getELSID1());
			if (finished_info != null) {
				// not in current IR buffer but found in finished info buffer,
				// means that this IR was finished by IW operator, it was
				// already removed from
				// current
				// buffer and saved into historical DB, so we need update the
				// new content into
				// his DB
				log.info("handleIRFromKPE_New() Start, with finished_info, IR ID="
						+ finished_info.ir_id
						+ ", KPE ELS ID="
						+ finished_info.els_id);
				item.setIR_ID(finished_info.ir_id);
				item.updateHisDB();
				log.info("handleIRFromKPE_New() End");
				return GlobalVars.RETURN_SUCCESS;
			}
			// else: not found in neither current IR buffer and finished info
			// buffer, it a really new IR with
			// status over. handle normally
		}
		log.info("handleIRFromKPE_New() Start, KPE ELS ID=" + item.getELSID1());
		// save to db and get IR ID
		item.saveToDB();
		// then save to buffer
		_ir_buffer.add(item);

		// inform DEM with IP_NO_REQUEST
		item.setIFM_Status(IPHandling.IP_NO_REQUEST);
		item.sendPartialIRNewToDEM();

		// inform all IWS
		item.sendIRKeyToAllCCMs();

		log.info("handleIRFromKPE_New() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * a KPE IR comes from KPE interface with Status==over
	 * 
	 * @param new_item
	 *            IR_Item
	 * @param old_item
	 *            IR_Item
	 * @return int
	 */
	private static int handleIRFromKPE_Over(IR_Item new_item, IR_Item old_item) {
		log.info("handleIRFromKPE_Over() Start, IR ID=" + old_item.getIR_ID()
				+ ", KPE ELS ID=" + old_item.getELSID1() + ", veri_State="
				+ old_item.getVeriState() + " -> " + new_item.getVeriState());
		// copy the IR ID from old item
		new_item.setIR_ID(old_item.getIR_ID());

		processMaxQEndPoint(old_item, new_item);

		new_item.updateDB();
		// then update buffer
		_ir_buffer.add(new_item);

		// inform DEM with IP_NO_REQUEST
		new_item.setIFM_Status(IPHandling.IP_NO_REQUEST);
		new_item.sendPartialIRCloseToDEM();

		// inform all IWs
		new_item.sendIRClosureMsgToAllCCMs();
		log.info("handleIRFromKPE_Over() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * a IR update comes from KPE interface
	 * 
	 * @param new_item
	 *            IR_Item
	 * @param old_item
	 *            IR_Item
	 * @return int
	 */
	private static int handleIRFromKPE_Update(IR_Item new_item, IR_Item old_item) {
		log.info("handleIRFromKPE_Update() Start, IR ID=" + old_item.getIR_ID()
				+ ", KPE ELS ID=" + old_item.getELSID1());

		// copy the IR ID from old item
		new_item.setIR_ID(old_item.getIR_ID());

		processMaxQEndPoint(old_item, new_item);

		new_item.updateDB();
		// then update buffer
		_ir_buffer.add(new_item);

		// inform DEM with IP_NO_REQUEST
		new_item.setIFM_Status(IPHandling.IP_NO_REQUEST);
		new_item.sendPartialIRUpdateToDEM();

		// inform all IWs
		new_item.sendIRUpdateMsgToAllCCMs();

		log.info("handleIRFromKPE_Update() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * when a IW user press "Validate" button to request for a IP for KPE IR KPE
	 * IR cannot be modified by IW operator, so no update need to current IR
	 * buffer and DB
	 * 
	 * @param item
	 *            IR_Item
	 * @return int
	 */
	public static int handleIRValidate(IR_Item item) {
		log.debug("handleIRValidate() Start, IR ID=" + item.getIR_ID());

		// update buffer (replace old one with new, the content of the IR
		// shouldn't change, but the new
		// one contains user profile
		_ir_buffer.add(item);

		if (item.needSendUpdateToDEM()) {
			item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
			item.sendPartialIRUpdateToDEM(); // send update to DEM (and same
												// time put ir_id into waiting
												// IP buffer)
		}

		item.sendIRUpdateMsgToAllCCMs();
		item.logCMD(IR_Item.LOG_CMD_VALIDATE); // log action-->validate

		log.debug("handleIRValidate() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	// added for KPE, Sep. 09, 2005, End

	/**
	 * to remove timeout item from KPE finished info buffer, this function
	 * should be called periodically
	 */
	public static void removeTimeoutKPEMCEFinishedInfo() {
		_kpe_mce_finished_buffer.removeTimeoutItem();
	}

	/**
	 * GetIRIDByELSID_KPE
	 * 
	 * @param user_profile
	 *            UserProfile
	 * @param els_id
	 *            int
	 * @return int
	 */
	public static int GetIRIDByELSID_KPE_MCE(UserProfile user_profile,
			int els_id) {
		if (els_id == IR_Item.INVALID_ELS_ID) {
			return IR_Item.INVALIDE_IR_ID;
		}

		IR_Item item = _ir_buffer.getFromELSID1_KPE_MCE(els_id);

		if (item != null) { // it must be a curretn ir
			return item.getIR_ID();
		}

		// not in buffer, may be a history ir id
		try {
			return DB_His_IR.getIRIDbyELSID1_KPE_MCE(els_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return IR_Item.INVALIDE_IR_ID;
		}
	}

	protected static void remove(int irId) {
		_ir_buffer.delete(irId);
	}

	public static Itpt_IR[] getJunctionSubIR(int irId) {
		return _ir_buffer.getJunctionSubIR(irId);
	}

	public static void processMaxQEndPoint(IR_Item oldIr, IR_Item newIr) {
		try {
			float previousMaxQEndPoint = 0;

			if (oldIr != null && oldIr.getMaxQEndPoint() >= 0) {
				previousMaxQEndPoint = oldIr.getMaxQEndPoint();
			}

			if (newIr.causesCongestion()
					&& (newIr.getDir() == 1 || newIr.getDir() == 2)
					&& newIr.getQEndPoint() >= 0) {

				float currentDiff = Math.abs((newIr.getUpPoint() - newIr
						.getQEndPoint()));

				if (currentDiff > previousMaxQEndPoint) {
					newIr.setMaxQEndPoint(currentDiff);
				} else {
					newIr.setMaxQEndPoint(previousMaxQEndPoint);
				}

			} else {
				newIr.setMaxQEndPoint(previousMaxQEndPoint);
			}
		} catch (Exception ex) {
			log.error("Error in processMaxQEndPoint", ex);
		}
	}
}
