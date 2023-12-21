package itransport.oim.oie.intf.umh;

import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.UMH_ITPT_WO;
import itransport.UMH_ITPT_WOHolder;
import itransport.oim.oie.db.his.umh.DB_His_UMH_Work_Order;
import itransport.oim.oie.db.ope.umh.DB_UMH_Work_Order;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Implementation of business logic of work order handling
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

public class UMHWorkOrderHandling {
	private static Logger log = Logger.getLogger(UMHWorkOrderHandling.class);
	private static UMHWorkOrder_Buffer _buffer = new UMHWorkOrder_Buffer();
	private static UMHWorkOrder72hr_Buffer _buffer72 = UMHWorkOrder72hr_Buffer.getInstance();

	/**
	 * A new work order comes from UMH, OIE should save it in the buffer and notify
	 * all IW if the status of this wo is cancel or closed, it should put into 72hr
	 * history list, else put into current wo list
	 * 
	 * @param WO UMH_ITPT_WO
	 */
	public static void newWorkOrder(itransport.UMH_ITPT_WO wo) {
		log.info("UMHWorkOrderHandling.newWorkOrder(), WO=" + wo.WO_Description);

		UMHWorkOrder_Item item = new UMHWorkOrder_Item(wo);
		if (item.isCancelled() || item.isClosed()) {
			newWorkOrder_Closed(item); // the come work order is
										// closed||cancelled
		} else { // a new work order
			newWorkOrder_NotClosed(item);
		}
	}

	/**
	 * a new work order comes of which the status is not closed|canceled
	 * 
	 * @param item UMHWorkOrder_Item
	 */
	private static void newWorkOrder_NotClosed(UMHWorkOrder_Item item) {
		UMHWorkOrder_Item old = _buffer.get(item.getID());
		if (old == null) {
			newWorkOrder_New(item); // no older version in current buffer
		} else {
			newWorkOrder_Update(old, item); // one older version in current
											// buffer
		}
	}

	/**
	 * a new work order comes of which the status is not closed|canceled and there
	 * is no such work order in current buffer (a real new one)
	 * 
	 * @param item UMHWorkOrder_Item
	 */
	private static void newWorkOrder_New(UMHWorkOrder_Item item) {
		log.debug("UMHWorkOrderHandling.newWorkOrder_New() Start,  Work Order ID=" + item.getID());
		_buffer.save(item);
		item.saveToDB();

		if (item.isBO_FY() && !item.isWapper()) {
			item.sendToDEM();
		}

		// notify IW of this event
		item.notifyIW_New();
		log.debug("UMHWorkOrderHandling.newWorkOrder_New() End");
	}

	/**
	 * a new work order comes of which the status is not closed|canceled but there
	 * is a work order with same ID in current buffer ( to update the old one)
	 * 
	 * @param item UMHWorkOrder_Item
	 */
	private static void newWorkOrder_Update(UMHWorkOrder_Item old, UMHWorkOrder_Item item) {
		log.debug("UMHWorkOrderHandling.newWorkOrder_Update() Start,  Work Order ID=" + item.getID());

		item.copyChildrenID(old); // copy children id from old item before
									// overwite it
		_buffer.save(item);
		item.updateToDB();

		if (item.isBO_FY() && !item.isWapper()) {
			item.sendToDEM();
		}

		// notify IW of this event
		item.notifyIW_Update();
		log.debug("UMHWorkOrderHandling.newWorkOrder_Update() End");
	}

	/**
	 * a new work order comes but the status is closed|canceled
	 * 
	 * @param item UMHWorkOrder_Item
	 */
	private static void newWorkOrder_Closed(UMHWorkOrder_Item item) {
		UMHWorkOrder_Item old = _buffer.get(item.getID());
		if (old != null) {
			newWorkOrder_ToCloseWorkOrder(old, item);
		} else {
			newWorkOrder_Closed_Direct(item);
		}
	}

	/**
	 * a work order comes indicates it is closed, this work order is exists in
	 * current buffer, so to close the item in current buffer (of cause also in
	 * current db)
	 * 
	 * @param item UMHWorkOrder_Item
	 */
	private static void newWorkOrder_ToCloseWorkOrder(UMHWorkOrder_Item old, UMHWorkOrder_Item item) {
		log.debug("UMHWorkOrderHandling.newWorkOrder_ToCloseWorkOrder() Start, Work Order ID=" + item.getID());

		item.copyChildrenID(old); // copy children id from old one before
									// overwrite it

		// remove old one from buffer and db
		_buffer.remove(old);
		old.deleteFromDB();

		// notify IW of this event
		old.notifyIW_Remove();

		if (item.isBO_FY() && !item.isWapper()) {
			item.sendToDEM();
		}

		// the newer version is closed less than 72hr, keep it in 72hr buffer
		if (!item.isOver72hr()) {
			log.debug("UMHWorkOrderHandling.newWorkOrder_ToCloseWorkOrder(), Within 72hr");
			_buffer72.save(item);
			item.notifyIW_72hr_New();
		} else {
			log.debug("UMHWorkOrderHandling.newWorkOrder_ToCloseWorkOrder(), OVer 72hr");
		}
		// the new version should save to history db
		item.saveToHisDB();

		log.debug("UMHWorkOrderHandling.newWorkOrder_ToCloseWorkOrder() End");
	}

	/**
	 * a new work order comes indicates it is closed, this work order does NOT exist
	 * in current buffer
	 * 
	 * @param item UMHWorkOrder_Item
	 */
	private static void newWorkOrder_Closed_Direct(UMHWorkOrder_Item item) {
		log.debug("UMHWorkOrderHandling.newWorkOrder_Closed_Direct() Start, Work Order ID=" + item.getID());

		if (item.isBO_FY() && !item.isWapper()) {
			item.sendToDEM();
		}

		UMHWorkOrder_Item old = _buffer72.get(item.getID());
		if (old == null) { // there is NOT one in the 72hr buffer
			if (!item.isOver72hr()) {
				log.debug("UMHWorkOrderHandling.newWorkOrder_Closed_Direct(), Within 72hr");
				_buffer72.save(item);
				item.notifyIW_72hr_New();
			} else {
				log.debug("UMHWorkOrderHandling.newWorkOrder_Closed_Direct(), Over 72hr");
			}
			item.saveToHisDB();
		} else { // there is already one in the 72hr buffer
			item.copyChildrenID(old);
			if (!item.isOver72hr()) { // the new one is still not longer than
										// 72hr, so save to buffer
				log.debug("UMHWorkOrderHandling.newWorkOrder_Closed_Direct(), Within 72hr");
				_buffer72.save(item);
				item.notifyIW_72hr_Update();
			} else { // the new one is longer than 72hr, not save to buffer
						// (just remove the old one)
				log.debug("UMHWorkOrderHandling.newWorkOrder_Closed_Direct(), Over 72hr");
				_buffer72.remove(old);
				old.notifyIW_72hr_Remove();
			}
			item.updateToHisDB();
		}
		log.debug("UMHWorkOrderHandling.newWorkOrder_Closed_Direct() End");
	}

	/**
	 * IW operator views 72hr work order list
	 * 
	 * @param wo_list UMH_ITPT_WO_ListHolder
	 * @return int
	 */
	public static UMH_ITPT_WO[] getHistWorkOrder72hr() {
		log.debug("UMHWorkOrderHandling.getHistWorkOrder72hr() Start");
		UMH_ITPT_WO[] ret = _buffer72.getAllData();
		log.debug("UMHWorkOrderHandling.getHistWorkOrder72hr() End");
		return ret;
	}

	/**
	 * return all work orders from current buffer
	 * 
	 * @return UMH_ITPT_WO[]
	 */
	public static UMH_ITPT_WO[] getCurrentData() {
		return _buffer.getAllData();
	}

	/**
	 * return work order for a given alarm id
	 * 
	 * @param alarm_id String
	 * @return UMHWorkOrder_Item[]
	 */
	public static UMHWorkOrder_Item[] getWOForAlarmID(String alarm_id) {
		return _buffer.getWOForAlarmID(alarm_id);
	}

	public static UMHWorkOrder_Item[] getWOForPartialAlarmID(String partial_alarm_id) {
		return _buffer.getWOForPartialAlarmID(partial_alarm_id);
	}

	/**
	 * return all children work order of a given parent ID (the children may exist
	 * in curretn db or history db
	 * 
	 * @param parentID String
	 * @return UMH_ITPT_WO[]
	 */
	public static UMH_ITPT_WO[] getChildrenOf(String parentID) {
		List<UMH_ITPT_WO> list = new LinkedList<UMH_ITPT_WO>();
		try {
			UMH_ITPT_WO[] children = DB_UMH_Work_Order.getChildrenOf(parentID);
			for (int i = 0; i < children.length; i++) {
				list.add(children[i]);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		try {
			UMH_ITPT_WO[] children = DB_His_UMH_Work_Order.getChildrenOf(parentID);
			for (int i = 0; i < children.length; i++) {
				list.add(children[i]);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		return list.toArray(new UMH_ITPT_WO[0]);
	}

	/**
	 * IW operator views history work order list by given a start time and end time
	 * 
	 * @param startTime long
	 * @param endTime   long
	 * @param wo_list   UMH_ITPT_WO_ListHolder
	 * @return int
	 */
	public static UMH_ITPT_WO[] getHistWorkOrder(long startTime, long endTime) {
		UMH_ITPT_WO[] ret = null;
		try {
			ret = DB_His_UMH_Work_Order.get(startTime, endTime);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			ret = new UMH_ITPT_WO[0];
		}
		return ret;
	}

	public static void initBufferFromDB() {
		try {
			UMH_ITPT_WO[] wo = DB_UMH_Work_Order.getAll();
			for (int i = 0; i < wo.length; i++) {
				UMHWorkOrder_Item item = new UMHWorkOrder_Item(wo[i]);
				_buffer.save(item);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static void init72hrBufferFromDB() {
		log.info("UMHWorkOrderHandling.init72hrBufferFromDB() Start");
		long _72hr = Configs.getWorkOrder72hrBufferTime() * 1000L;
		try {
			UMH_ITPT_WO[] wo = DB_His_UMH_Work_Order.get(_72hr);
			for (int i = 0; i < wo.length; i++) {
				UMHWorkOrder_Item item = new UMHWorkOrder_Item(wo[i]);
				_buffer72.save(item);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		log.info("UMHWorkOrderHandling.init72hrBufferFromDB() End");
	}

	/**
	 * return work order of a given work order id, this work order may exists in
	 * current buffer, 72hr buffer or history db
	 * 
	 * @param wo_id String
	 * @param wo    UMH_ITPT_WOHolder
	 * @return int
	 */
	public static int getAnyWorkOrder(String wo_id, UMH_ITPT_WOHolder wo) {
		// first find it from current buffer
		UMHWorkOrder_Item item = _buffer.get(wo_id);
		if (item != null) {
			wo.value = item.getData();
			return GlobalVars.RETURN_SUCCESS;
		}

		// then from 72hr buffer
		item = _buffer72.get(wo_id);
		if (item != null) {
			wo.value = item.getData();
			return GlobalVars.RETURN_SUCCESS;
		}

		// last from history db
		try {
			UMH_ITPT_WO data = DB_His_UMH_Work_Order.getOne(wo_id);
			if (data != null) {
				wo.value = data;
				return GlobalVars.RETURN_SUCCESS;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			wo.value = new UMH_ITPT_WO();
		}
		return GlobalVars.RETURN_FAILED;
	}

}
