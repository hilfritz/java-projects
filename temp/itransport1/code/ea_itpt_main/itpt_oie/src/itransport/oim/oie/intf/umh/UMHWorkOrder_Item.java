package itransport.oim.oie.intf.umh;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import itransport.UMH_ITPT_WO;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.db.gis.DB_GIS_Glide_Site;
import itransport.oim.oie.db.his.umh.DB_His_UMH_Work_Order;
import itransport.oim.oie.db.ope.DB_NodeID_Glide;
import itransport.oim.oie.db.ope.umh.DB_UMH_Work_Order;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class represents a work order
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

public class UMHWorkOrder_Item {
	public static final String UMH_STATUS_CLOSE = "CLOSE";
	public static final String UMH_STATUS_CANCEL = "CAN";
	public static final String UMH_STATUS_WRAPPER = "WAPPR";

	public static final long _72hr = Configs.getWorkOrder72hrBufferTime() * 1000L;

	private UMH_ITPT_WO _data;
	private Set<String> _children = new HashSet<String>();
	private int _site_id;
	private int _node_id;

	public boolean isClosed() {
		return UMH_STATUS_CLOSE.equalsIgnoreCase(_data.Status);
	}

	public boolean isCancelled() {
		return UMH_STATUS_CANCEL.equalsIgnoreCase(_data.Status);
	}

	public boolean isWapper() {
		return UMH_STATUS_WRAPPER.equalsIgnoreCase(_data.Status);
	}

	public int sendToDEM() {
		return CorbaClientDEM.OD_UMH_WO(_data, _site_id, _node_id);
	}

	public UMH_ITPT_WO getData() {
		return _data;
	}

	public String getID() {
		return _data.Work_Order_ID;
	}

	public String getParentID() {
		return _data.Parent_Work_Order_ID;
	}

	public String getAlarmID() {
		return _data.Alarm_ID;
	}

	public long getStatusTime() {
		return _data.Status_Time;
	}

	public boolean isOver72hr() {
		return System.currentTimeMillis() - _data.Status_Time > _72hr;
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	public void saveToDB() {
		try {
			DB_UMH_Work_Order.save(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void updateToDB() {
		try {
			DB_UMH_Work_Order.delete(_data.Work_Order_ID);
			DB_UMH_Work_Order.save(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void deleteFromDB() {
		try {
			DB_UMH_Work_Order.delete(_data.Work_Order_ID);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void addChildID(String child) {
		_children.add(child);
	}

	public void saveToHisDB() {
		try {
			DB_His_UMH_Work_Order.save(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public void updateToHisDB() {
		try {
			DB_His_UMH_Work_Order.delete(_data);
			DB_His_UMH_Work_Order.save(_data);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public long getAlarmCloseTime() {
		return _data.Alarm_Close_Time;
	}

	public void setAlarmCloseTime(long time) {
		_data.Alarm_Close_Time = time;
	}

	// public void addChildMappingToDB(String child_id){
	// try {
	// DB_UMH_WOChild.save(_wo.Work_Order_ID, child_id);
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// }
	// }
	//
	// public void deleteAllChildMappingFromDB() {
	// try {
	// DB_UMH_WOChild.delete(_wo.Work_Order_ID);
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// }
	// }
	//
	// public void saveAllChildMappingToHisDB() {
	// try {
	// Iterator it = _children.iterator();
	// while (it.hasNext()) {
	// String childID = (String) it.next();
	// DB_His_UMH_WOChild.save(_wo.Work_Order_ID, childID);
	// }
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// }
	// }
	//
	// public void addChildMappingToHisDB(String child_id){
	// try {
	// DB_His_UMH_WOChild.save(_wo.Work_Order_ID, child_id);
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// }
	// }
	//
	// public static void addChildMappingToHisDB(String parent_id,String
	// child_id){
	// try {
	// DB_His_UMH_WOChild.save(parent_id, child_id);
	// }
	// catch (SQLException e) {
	// ErrorHandling.DBError(e);
	// }
	// }

	/**
	 * copy children ID from other UMHWorkOrder_Item
	 * 
	 * @param other UMHWorkOrder_Item, the source of chidren ID, which will be
	 *              copyied to this._children
	 */
	public void copyChildrenID(UMHWorkOrder_Item other) {
		Iterator<String> it = other._children.iterator();
		while (it.hasNext()) {
			String childID = it.next();
			this._children.add(childID);
		}
	}

	public void notifyIW_New() {
		CorbaEventChannel.notifyUMHWorkOder_New(_data);
	}

	public void notifyIW_Update() {
		CorbaEventChannel.notifyUMHWorkOder_Update(_data);
	}

	public void notifyIW_Remove() {
		CorbaEventChannel.notifyUMHWorkOder_Remove(_data);
	}

	public void notifyIW_72hr_New() {
		CorbaEventChannel.notifyUMHWorkOder72hr_New(_data);
	}

	public void notifyIW_72hr_Update() {
		CorbaEventChannel.notifyUMHWorkOder72hr_Update(_data);
	}

	public void notifyIW_72hr_Remove() {
		CorbaEventChannel.notifyUMHWorkOder72hr_Remove(_data);
	}

	public boolean isBO_FY() {
		return _data.Reported_Problem_Code.equalsIgnoreCase("BO") || _data.Reported_Problem_Code.equalsIgnoreCase("FY");
	}

	public UMHWorkOrder_Item(itransport.UMH_ITPT_WO wo) {
		_data = wo;

		// the location code padded with 0 to 4 digitals
		String temp = _data.Location_Code;
		while (temp.length() > 1 && temp.startsWith("0"))
			temp = temp.substring(1);

		// use the string without padding 0 to get site id
		_site_id = DB_GIS_Glide_Site.getSite_ID(temp);
		_node_id = DB_NodeID_Glide.getNodeID(_site_id);
	}

}
