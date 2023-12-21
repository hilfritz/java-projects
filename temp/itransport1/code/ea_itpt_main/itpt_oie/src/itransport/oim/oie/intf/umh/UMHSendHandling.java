package itransport.oim.oie.intf.umh;

import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.ITPT_UMH_GLAlarmClose;
import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EMASOpe_Item;
import itransport.oim.oie.alarm.tech.Tech_Alarm_GLIDE_Item;
import itransport.oim.oie.alarm.tech.Tech_Alarm_JEye_Item;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_Alarm;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_AlarmCL;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_EMASAlarm;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_GlideAlarm;
import itransport.oim.oie.db.ope.umh.DB_UMH_SendBuffer_GlideCL;
import itransport.oim.oie.intf.trafficscan.TrafficScan_Alarm_Item;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class implements the logic of sending alarms to UMH.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class UMHSendHandling {
	private static Logger log = Logger.getLogger(PPHandling.class);
	// buffer to hold all send items created from EMAS (tech, callin, ope, app and
	// tac)
	private static UMHSend_Buffer _buffer_emas = new UMHSend_Buffer();

	// buffer to hold all send items created from GLIDE (tech and callin)
	private static UMHSend_Buffer _buffer_glide = new UMHSend_Buffer();

	// buffer to hold all send items created from GLIDE clearance
	private static UMHSend_Buffer_Close _buffer_glide_close = new UMHSend_Buffer_Close();

	// UMU phase 2, send buffer
	private static UMHSend_Buffer _buffer_umh2 = new UMHSend_Buffer();
	private static UMHSend_Buffer_Close_UMH2 _buffer_umh2_close = new UMHSend_Buffer_Close_UMH2();

	/**
	 * for Tac and App automatic alarm, if the equipment is from bad to good, the
	 * send item should be removed from send buffer. because we only know alarm id
	 * (not unique id), so this function should be used Note: the send item may
	 * already sent out so remove it here actually no use at all
	 * 
	 * @param alarm_id String
	 */
	public static void removeTac_App(String alarm_id) {
		log.debug("UMHSendHandling.removeTac_App(), Alarm ID=" + alarm_id);
		UMHSend_Base item = _buffer_emas.removeByAlarmID(alarm_id);
		if (item != null) {
			item.deleteFromDB();
		}
	}

	/**
	 * OPE send item has special step: to ignore it if the alarm id already in
	 * buffer
	 * 
	 * @param alarm UMHSend_EMASOpe_Item
	 */
	public static void sendOpe(Tech_Alarm_EMASOpe_Item alarm) {
		String alarm_id = alarm.getID();
		if (_buffer_emas.exists(alarm_id)) {
			log.warn("UMHSendHandling.sendOpe(), Alarm ID=" + alarm_id + ", Already in Buffer, Do Not Send Again");
		} else {
			send(alarm);
			// for EMAS Ope, App and Tac alarm, save to history db just after send item put
			// in send buffer
			alarm.saveToHisDB();
		}
	}

	public static int send(Reading_Alarm_Base alarm) {
		if (alarm.allowSendToUMH()) {
			UMHSend_Base sendItem = alarm.getSendItem();
			try {
				sendItem.saveToDB(); // first save the send item to db so we can get the unique id
				if (SystemStatusHandling.isUMHStatusGood()) {
					alarm.setUMHFlag_Wait();
				} else {
					alarm.setUMHFlag_Error();
				}
				sendItem.send(); // send to UMH (actually only save it into buffer, waiting for UMH interface to
									// fetch)
				return GlobalVars.RETURN_SUCCESS;
			} catch (SQLException e) {
				ErrorHandling.DBError("Save Failed For Alarm ID=" + alarm.getID(), e);
				return GlobalVars.RETURN_FAILED;
			}
		} else {
			log.warn("Send Not Allowed For Alarm=" + alarm.toString());
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int send(Tech_Alarm_Base alarm) {
		if (alarm.allowSendToUMH()) {
			UMHSend_Base sendItem = alarm.getSendItem();
			try {
				sendItem.saveToDB(); // first save the send item to db so we can get the unique id
				if (SystemStatusHandling.isUMHStatusGood()) {
					alarm.setUMHFlag_Wait();
				} else {
					alarm.setUMHFlag_Error();
				}
				sendItem.send(); // send to UMH (actually only save it into buffer, waiting for UMH interface to
									// fetch)
				return GlobalVars.RETURN_SUCCESS;
			} catch (SQLException e) {
				ErrorHandling.DBError("Save Failed For Alarm ID=" + alarm.getID(), e);
				return GlobalVars.RETURN_FAILED;
			}
		} else {
			log.warn("Send Not Allowed For Alarm=" + alarm.toString());
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * user can cancel a sending action
	 * 
	 * @param alarm_id String
	 * @return int
	 */
	public static int cancelSend(String alarm_id) {
		UMHSend_Base item = _buffer_emas.removeByAlarmID(alarm_id);// is it an EMAS alarm?
		if (item != null) {
			log.debug("UMHSendHandling.cancelSend(), EMAS Alarm ID=" + alarm_id);
			item.deleteFromDB();
			return GlobalVars.RETURN_SUCCESS;
		}

		// or, maybe a GLIDE alarm?
		item = _buffer_glide.removeByAlarmID(alarm_id);
		if (item != null) {// yes
			log.debug("UMHSendHandling.cancelSend(), GLIDE Alarm ID=" + alarm_id);
			item.deleteFromDB();
			return GlobalVars.RETURN_SUCCESS;
		}

		// or a UMH2 alarm
		item = _buffer_umh2.removeByAlarmID(alarm_id);
		if (item != null) {
			log.debug("UMHSendHandling.cancelSend(), UMH2 Alarm ID=" + alarm_id);
			item.deleteFromDB();
			return GlobalVars.RETURN_SUCCESS;
		}

		log.warn("UMHSendHandling.cancelSend(), Alarm Not Found For ID=" + alarm_id);
		return GlobalVars.RETURN_FAILED;
	}

	/**
	 * check all current Work Orders, if the Work Order’s alarm_close_time field is
	 * zero. then create a glide alarm close message, and write into Send Buffer
	 * UMH_SEND_BUFFER_GLALARMCL.
	 * 
	 * @param alarm Tech_Alarm_GLIDE_Item
	 */
	public static void sendClose_GLIDE(Tech_Alarm_GLIDE_Item alarm) {
		log.debug("UMHSendHandling.sendClose_GLIDE() Start, Alarm ID=" + alarm.getID());
		UMHWorkOrder_Item[] wo_items = UMHWorkOrderHandling.getWOForAlarmID(alarm.getID()); // get all work order of
																							// this alarm id

		if (wo_items.length == 0) { // not send clear if no work order of this alarm
			log.debug("UMHSendHandling.sendClose_GLIDE(), No Workorder For Alarm ID=" + alarm.getID()
					+ ", No Need Send To UMH");
		} else {
			// for every workorder, see if we need to send close item
			for (int i = 0; i < wo_items.length; i++) {
				if (needSend_glide_close(wo_items[i])) {
					UMHSend_Close_GLIDE_Item item = new UMHSend_Close_GLIDE_Item(wo_items[i], alarm.getClearTime());
					try {
						item.saveToDB(); // save to db fist to get an unique id before send to UMH
						item.send(); // send to UMH (put into buffe waiting for UMH interface to retrieve)
					} catch (SQLException e) {
						ErrorHandling.DBError(e);
					}
				}
			} // for
		}
		log.debug("UMHSendHandling.sendClose_GLIDE() End, Alarm ID=" + alarm.getID());
	}

	/**
	 * for every work order, only need to send to UMH if 1) close time==0 and 2) no
	 * found in send buffer
	 * 
	 * @param wo_item UMHWorkOrder_Item
	 * @return boolean
	 */
	private static boolean needSend_glide_close(UMHWorkOrder_Item wo_item) {
		String wo_id = wo_item.getID();
		if (wo_item.getAlarmCloseTime() != 0) {
			// close time!=0, do not send close item
			log.debug("UMHSendHandling.needSend(), Close Time=" + wo_item.getAlarmCloseTime() + " For WO ID=" + wo_id);
			return false;
		}

		if (_buffer_glide_close.exists(wo_item.getID())) {
			log.debug("UMHSendHandling.needSend(), Already Found In Buffer for WO ID=" + wo_id);
			return false;
		}
		return true;
	}

	private static boolean needSend_umh2_close(UMHWorkOrder_Item wo_item, long clearTime) {
		String wo_id = wo_item.getID();
		if (wo_item.getAlarmCloseTime() != 0) {
			// close time!=0, do not send close item
			log.debug("UMHSendHandling.needSend(), False, Alarm Close Time!=0, Close Time="
					+ wo_item.getAlarmCloseTime() + " For WO ID=" + wo_id);
			return false;
		}

		if (_buffer_umh2_close.update(wo_item.getID(), clearTime)) {
			log.debug("UMHSendHandling.needSend(), False, WO ID Already Found In Send Buffer for WO ID=" + wo_id);
			return false;
		}
		return true;
	}

	public static ITPT_UMH_ITSAlarmOpen[] getSendData_EMAS(int num) {
		log.debug("UMHSendHandling.getSendData_EMAS() Start");
		ITPT_UMH_ITSAlarmOpen[] ret = _buffer_emas.getData(num);
		for (int i = 0; i < ret.length; i++) {// remove after ISAT
			log.debug("UMHSendHandling.getSendData_EMAS(), Data[" + i + "]=");
			log.debug(ret[i].toString());
		}
		log.debug("UMHSendHandling.getSendData_EMAS() End");
		return ret;
	}

	public static ITPT_UMH_ITSAlarmOpen[] getSendData_GLIDE(int num) {
		log.debug("UMHSendHandling.getSendData_GLIDE() Start");
		ITPT_UMH_ITSAlarmOpen[] ret = _buffer_glide.getData(num);
		for (int i = 0; i < ret.length; i++) {// remove after ISAT
			log.debug("UMHSendHandling.getSendData_GLIDE, Data[" + i + "]=");
			log.debug(ret[i].toString());
		}
		log.debug("UMHSendHandling.getSendData_GLIDE() End");
		return ret;
	}

	public static ITPT_UMH_GLAlarmClose[] getSendData_GLIDEClose(int num) {
		log.debug("UMHSendHandling.getSendData_GLIDEClose() Start");
		ITPT_UMH_GLAlarmClose[] ret = _buffer_glide_close.getData(num);
		for (int i = 0; i < ret.length; i++) {// remove after ISAT
			log.debug("UMHSendHandling.getSendData_GLIDEClose, Data[" + i + "]=");
			log.debug(ret[i].toString());
		}
		log.debug("UMHSendHandling.getSendData_GLIDEClose() End");
		return ret;
	}

	/**
	 * The function called by UMH Interface after the alarms are sent successfully
	 * we need alarm id of all the send items and set flags of these alarms
	 * 
	 * @param unique_id int[]
	 */
	public static void sentSuccess_EMAS(int[] unique_id) {
		log.debug("UMHSendHandling.sentSuccess_EMAS() Start");
		if (unique_id.length > 0) {
			List<String> alarm_ids = new LinkedList<String>();
			for (int i = 0; i < unique_id.length; i++) {
				log.debug("UMHSendHandling.sentSuccess_EMAS(), To Remove Unique ID=" + unique_id[i]);
				UMHSend_Base item = _buffer_emas.remove(unique_id[i]); // remove send item from buffer
				if (item != null) {
					alarm_ids.add(item.getAlarmID());
					item.deleteFromDB(); // remove send item from db
				} else {
					log.debug("UMHSendHandling.sentSuccess_EMAS() Unique ID=" + unique_id[i] + " Not Found In Buffer");
				}
			}

			ReadingAlarmHandling.setFlagsToSuccess(alarm_ids);
			TechAlarmHandling.setFlagsToSuccess(alarm_ids);

			// after calling above 2 functions, the size of alarm_ids should be 0 or only
			// traffic scan ID left
			while (alarm_ids.size() > 0) {
				log.warn("UMHSendHandling.sendSuccess_UMH2(), Alarm ID Not Found In Buffer=" + alarm_ids.remove(0));
			}
		}
		log.debug("UMHSendHandling.sentSuccess_EMAS() End");
	}

	/**
	 * The function called by UMH Interface after the alarms being sent successfully
	 * 
	 * @param unique_id int[]
	 */
	public static void sentSuccess_GLIDE(int[] unique_ids) {
		log.debug("UMHSendHandling.sentSuccess_GLIDE() Start");
		List<String> list = new LinkedList<String>();
		for (int i = 0; i < unique_ids.length; i++) {
			log.debug("UMHSendHandling.sentSuccess_GLIDE(), To Remove Unique ID=" + unique_ids[i]);
			UMHSend_Base item = _buffer_glide.remove(unique_ids[i]); // remove send item from buffer
			if (item != null) {
				list.add(item.getAlarmID());
				item.deleteFromDB(); // remove send item from db
			} else {
				log.debug("UMHSendHandling.sentSuccess_GLIDE() Unique ID=" + unique_ids[i] + " Not Found In Buffer");
			}
		}

		// to set alarm flags as "S"--sent
		if (list.size() > 0) {
			TechAlarmHandling.setFlagsToSuccess(list);
			String[] alarm_id = list.toArray(new String[0]);
			CorbaEventChannel.notifyUMHAlarmSendSuccess_GLIDE(alarm_id);
		}
		log.debug("UMHSendHandling.sentSuccess_GLIDE() End");
	}

	/**
	 * The function called by UMH Interface after the alarms are sent successfully
	 * 
	 * @param unique_id int[]
	 */
	public static void sentSuccess_GLIDEClose(int[] unique_id) {
		log.debug("UMHSendHandling.sentSuccess_GLIDEClose() Start");
		for (int i = 0; i < unique_id.length; i++) {
			log.debug("UMHSendHandling.sentSuccess_GLIDEClose(), To Remove Unique ID=" + unique_id[i]);
			UMHSend_Close_GLIDE_Item item = _buffer_glide_close.remove(unique_id[i]);
			if (item == null) {
				log.debug(
						"UMHSendHandling.sentSuccess_GLIDEClose() Unique ID=" + unique_id[i] + " Not Found In Buffer");
			} else { // remove it from current db
				item.deleteFromToDB();
			}
		}
		log.debug("UMHSendHandling.sentSuccess_GLIDEClose() End");
	}

	public static void addToBuffer_EMAS(UMHSend_Base item) {
		_buffer_emas.save(item);
	}

	public static void addToBuffer_GLIDE(UMHSend_Base item) {
		_buffer_glide.save(item);
	}

	public static void addToBuffer_Close_GLIDE(UMHSend_Close_GLIDE_Item item) {
		_buffer_glide_close.save(item);
	}

	/**
	 * restore send buffer from current db after OIE restart
	 */
	public static void initBufferFromDB() {
		initBufferFromDB_EMAS();
		initBufferFromDB_GLIDE();
		initBufferFromDB_GLIDEClose();

		initBuffer_UMH2();// added for UMH2
		initBuffer_UMH2Close();// added for UMH2
	}

	private static void initBufferFromDB_EMAS() {
		// int emas buffer
		try {
			ITPT_UMH_ITSAlarmOpen[] data = DB_UMH_SendBuffer_EMASAlarm.getAll();
			for (int i = 0; i < data.length; i++) {
				try {
					UMHSend_Base item = UMHSend_Base.getSendItem(data[i]);
					_buffer_emas.save(item);
				} catch (Exception e) {
					ErrorHandling.MiscError(e);
				}
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	private static void initBufferFromDB_GLIDE() {
		// init glide buffer
		try {
			ITPT_UMH_ITSAlarmOpen[] data = DB_UMH_SendBuffer_GlideAlarm.getAll();
			for (int i = 0; i < data.length; i++) {
				try {
					UMHSend_Base item = UMHSend_Base.getSendItem(data[i]);
					_buffer_glide.save(item);
				} catch (Exception e) {
					ErrorHandling.MiscError(e);
				}
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	private static void initBufferFromDB_GLIDEClose() {
		// init glid clear buffer
		try {
			ITPT_UMH_GLAlarmClose[] data = DB_UMH_SendBuffer_GlideCL.getAll();
			for (int i = 0; i < data.length; i++) {
				UMHSend_Close_GLIDE_Item item = new UMHSend_Close_GLIDE_Item(data[i]);
				_buffer_glide_close.save(item);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	/**************************** added for UMH Phase 2 ********************/
	public static void sendClose_UMH2(String alarm_id, long clearTime) {
		log.debug("UMHSendHandling.sendClose_UMH2(), Alarm ID=" + alarm_id);

		// get all work order of this alarm id
		UMHWorkOrder_Item[] wo_items = UMHWorkOrderHandling.getWOForAlarmID(alarm_id);

		if (wo_items.length == 0) { // not send clear if no work order of this alarm
			log.warn("UMHSendHandling.sendClose_UMH2(), No Workorder For Alarm ID=" + alarm_id
					+ ", No Need Send To UMH");
		} else {
			// for every workorder, see if we need to send close item
			for (int i = 0; i < wo_items.length; i++) {
				log.debug("UMHSendHandling.sendClose_UMH2(), W ID=" + wo_items[i].getID() + " For Alarm ID=" + alarm_id
						+ ", Need Send To UMH");
				if (needSend_umh2_close(wo_items[i], clearTime)) {
					UMHSend_Close_UMH2_Item item = new UMHSend_Close_UMH2_Item(wo_items[i], clearTime);
					try {
						item.saveToDB(); // save to db fist to get an unique id before send to UMH
						item.send(); // send to UMH (put into buffe waiting for UMH interface to retrieve)
					} catch (SQLException e) {
						ErrorHandling.DBError(e);
					}
				}
			} // for
		}
		log.debug("UMHSendHandling.sendClose_UMH2() End, Alarm ID=" + alarm_id);
	}

	/**
	 * addToBuffer
	 * 
	 * @param uMHSend_TTDThreshold_Item UMHSend_TTDThreshold_Item
	 */
	public static void addToBuffer_UMH2(UMHSend_Base2 item) {
		_buffer_umh2.save(item);
	}

	public static ITPT_UMH_ITSAlarmOpen[] getSendData_UMH2(int num) {
		log.debug("UMHSendHandling.getSendData_UMH2() Start");
		ITPT_UMH_ITSAlarmOpen[] ret = _buffer_umh2.getData(num);
		for (int i = 0; i < ret.length; i++) {// remove after ISAT
			log.debug("UMHSendHandling.getSendData_UMH2(), Data[" + i + "]=" + ret[i].toString());
		}
		log.debug("UMHSendHandling.getSendData_UMH2() End");
		return ret;
	}

	public static ITPT_UMH_GLAlarmClose[] getSendData_UMH2Close(int num) {
		log.debug("UMHSendHandling.getSendData_UMH2Close() Start");
		ITPT_UMH_GLAlarmClose[] ret = _buffer_umh2_close.getData(num);
		for (int i = 0; i < ret.length; i++) {// remove after ISAT
			log.debug("UMHSendHandling.getSendData_UMH2Close(), Data[" + i + "]=" + ret[i].toString());
		}
		log.debug("UMHSendHandling.getSendData_UMH2Close() End");
		return ret;
	}

	private static void initBuffer_UMH2() {
		// int umh2 buffer
		try {
			ITPT_UMH_ITSAlarmOpen[] data = DB_UMH_SendBuffer_Alarm.getAll();
			for (int i = 0; i < data.length; i++) {
				try {
					UMHSend_Base item = UMHSend_Base.getSendItem(data[i]);
					_buffer_umh2.save(item);
				} catch (Exception e) {
					ErrorHandling.MiscError(e);
				}
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	private static void initBuffer_UMH2Close() {
		// init umh2 clear buffer
		try {
			ITPT_UMH_GLAlarmClose[] data = DB_UMH_SendBuffer_AlarmCL.getAll();
			for (int i = 0; i < data.length; i++) {
				UMHSend_Close_UMH2_Item item = new UMHSend_Close_UMH2_Item(data[i]);
				_buffer_umh2_close.save(item);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static void addToBuffer_Close_UMH2(UMHSend_Close_UMH2_Item item) {
		_buffer_umh2_close.save(item);
	}

	/**
	 * sendSuccess_UMH2
	 * 
	 * @param unique_id int[]
	 */
	public static void sendSuccess_UMH2(int[] unique_id) {
		log.debug("UMHSendHandling.sendSuccess_UMH2() Start");

		List<String> alarm_ids = new LinkedList<String>();
		for (int i = 0; i < unique_id.length; i++) {
			log.debug("UMHSendHandling.sendSuccess_UMH2(), To Remove Unique ID=" + unique_id[i]);
			UMHSend_Base item = _buffer_umh2.remove(unique_id[i]); // remove send item from buffer
			if (item != null) {
				alarm_ids.add(item.getAlarmID());
				item.deleteFromDB(); // remove send item from db
			} else {
				log.debug("UMHSendHandling.sendSuccess_UMH2() Unique ID=" + unique_id[i] + " Not Found In Buffer");
			}
		}

		// to set alarm flags as "S"--sent, some in reading alarm list, some tech alarm
		// list
		ReadingAlarmHandling.setFlagsToSuccess(alarm_ids);
		TechAlarmHandling.setFlagsToSuccess(alarm_ids);

		// after calling above 2 functions, the size of alarm_ids should be 0 or only
		// traffic scan ID left
		while (alarm_ids.size() > 0) {
			log.warn("UMHSendHandling.sendSuccess_UMH2(), Alarm ID Not Found In Buffer=" + alarm_ids.remove(0));
		}

		log.debug("UMHSendHandling.sendSuccess_UMH2() End");
	}

	/**
	 * sendSuccess_UMH2Close
	 * 
	 * @param unique_id int[]
	 */
	public static void sendSuccess_UMH2Close(int[] unique_id) {
		log.debug("UMHSendHandling.sendSuccess_UMH2Close() Start");
		for (int i = 0; i < unique_id.length; i++) {
			log.debug("UMHSendHandling.sendSuccess_UMH2Close(), To Remove Unique ID=" + unique_id[i]);
			UMHSend_Close_UMH2_Item item = _buffer_umh2_close.remove(unique_id[i]);
			if (item == null) {
				log.debug("UMHSendHandling.sendSuccess_UMH2Close() Unique ID=" + unique_id[i] + " Not Found In Buffer");
			} else { // remove it from current db
				item.deleteFromToDB();
			}
		}
		log.debug("UMHSendHandling.sendSuccess_UMH2Close() End");
	}

	/**
	 * removeOpen_UMH2
	 * 
	 * @param string String
	 */
	public static UMHSend_Base removeOpen_UMH2(String alarm_id) {
		return _buffer_umh2.removeByAlarmID(alarm_id);
	}

	/**
	 * removeJEyeLinkFailure
	 */
	public static void removeJEyeLinkFailure() {
		String alarm_id = Tech_Alarm_JEye_Item.getLinkFailureID();
		UMHSend_Base sendItem = _buffer_umh2.removeByAlarmID(alarm_id);
		if (sendItem != null)
			sendItem.deleteFromDB();
	}

	public static void removeTrafficScanLinkFailure() {
		String alarm_id = TrafficScan_Alarm_Item.getLinkFailureID();
		UMHSend_Base sendItem = _buffer_umh2.removeByAlarmID(alarm_id);
		if (sendItem != null)
			sendItem.deleteFromDB();
	}

	public static void removeTrafficScanNoDataFailure() {
		String alarm_id = TrafficScan_Alarm_Item.getNoDataFailureID();
		UMHSend_Base sendItem = _buffer_umh2.removeByAlarmID(alarm_id);
		if (sendItem != null)
			sendItem.deleteFromDB();
	}

	/*
	 * Yang xiaobo March 2006 for UMH2 bug fixed
	 */
	private static boolean removeFailureClose(String alarm_id) {
		/*
		 * UMHWorkOrder_Item[] wo_items =
		 * UMHWorkOrderHandling.getWOForAlarmID(alarm_id);
		 * 
		 * boolean found=false; if(wo_items.length <=0){
		 * log.debug("No WO ID Found For Alarm ID=" + alarm_id); } else{
		 * log.debug("WO ID Found For Alarm ID=" + alarm_id);
		 * 
		 * for (int i = 0; i < wo_items.length; i++){ if
		 * (_buffer_umh2_close.removeByWOID(wo_items[i].getID())) found = true; } } //
		 * if(found){
		 */

		Tech_Alarm_Base item = TechAlarmHandling.getAlarmItem(alarm_id);

		if (item != null) {
			if (!item.isUMHFlag_Sent()) {
				log.debug("UMHSendHandling.removeFailureClose(), To Reset UMH Flag For Alarm ID=" + alarm_id);
				item.setUMHFlag_New();
				item.sendToAllCCMsReplace();
				return true;
			}
		}

		return false;
	}

	public static boolean removeJEyeLinkFailureClose() {
		String alarm_id = Tech_Alarm_JEye_Item.getLinkFailureID();
		return removeFailureClose(alarm_id);
	}

	public static boolean removeTrafficScanLinkFailureClose() {
		String alarm_id = TrafficScan_Alarm_Item.getLinkFailureID();
		return removeFailureClose(alarm_id);
	}

	public static boolean removeTrafficScanNoDataFailureClose() {
		String alarm_id = TrafficScan_Alarm_Item.getNoDataFailureID();
		return removeFailureClose(alarm_id);
	}

	public static void removeOpeAlarm(String alarm_id_partial) {
		_buffer_emas.removeByPartialAlarmID(alarm_id_partial);
	}

	public static void sendClose_OPE(String alarm_id, long clearTime) {
		log.debug("UMHSendHandling.sendClose_OPE(), Alarm ID=" + alarm_id);

		// get all work order of this alarm id
		UMHWorkOrder_Item[] wo_items = UMHWorkOrderHandling.getWOForPartialAlarmID(alarm_id);

		if (wo_items.length == 0) { // not send clear if no work order of this alarm
			log.debug(
					"UMHSendHandling.sendClose_OPE(), No Workorder For Alarm ID=" + alarm_id + ", No Need Send To UMH");
		} else {
			// for every workorder, see if we need to send close item
			for (int i = 0; i < wo_items.length; i++) {
				if (needSend_umh2_close(wo_items[i], clearTime)) {
					UMHSend_Close_UMH2_Item item = new UMHSend_Close_UMH2_Item(wo_items[i], clearTime);
					try {
						item.saveToDB(); // save to db fist to get an unique id before send to UMH
						item.send(); // send to UMH (put into buffe waiting for UMH interface to retrieve)
					} catch (SQLException e) {
						ErrorHandling.DBError(e);
					}
				}
			} // for
		}
		log.debug("UMHSendHandling.sendClose_UMH2() End, Alarm ID=" + alarm_id);
	}

}
