package itransport.oim.oie.alert;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.gis.DB_GIS_Intersection;
import itransport.oim.oie.db.his.DB_His_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_ZoneDEM;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents traffic alert comes from DEM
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

public class Traffic_Alert_DEM_Item extends Traffic_Alert_Base {

	private itransport.Traffic_Alert_Inference _data;
	private UserProfile _user_profile;

	@Override
	public long getDetectTime() {
		return _data.detectDate;
	}

	@Override
	public int getAlertType() {
		return Traffic_Alert_Base.ALERT_TYPE_Inference;
	}

	@Override
	public String getAlertOrigin() {
		return _origin;
	}

	@Override
	protected String createID() {
		return _source + "_" + String.valueOf(_data.segment_id);
	}

	@Override
	public String getID() {
		return _data.alert_id;
	}

	// protected String locationString() {
	// return String.valueOf(_data.segment_id);
	// }

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneDEM.getZoneID(_data.endPoint);
	}

	@Override
	public void appendRoadName() {
		// for inference alert, road name has been passed in struct, so do
		// nothing here
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Traffic_Alert.save(_data);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("DEM Alert Save to History DB Failed, data=" + this.toString());
			return false;
		}
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();

		}
		try {
			DB_Traffic_Alert.save(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("DEM Alert Save to DB Failed, data=" + this.toString());
			return false;
		}
	}

	@Override
	public boolean deleteFromDB() {
		try {
			DB_Traffic_Alert.delete(_data);
			_saved = false;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	@Override
	public boolean sendAckToOrg() {
		return true; // do nothing
	}

	@Override
	public boolean sendToAllCCMs() {
		CorbaEventChannel.sendToAllCCM(_data);
		return true;
	}

	@Override
	public boolean sendToAllCCMsAck() {
		CorbaEventChannel.sendAckToAllCCM(_data);
		return true;
	}

	// public boolean sendToAllCCMsClear() {
	// CorbaEventChannel.sendClearToAllCCM(_data);
	// return true;
	// }

	// public boolean sendToAllCCMsReplace() {
	// CorbaEventChannel.sendReplaceToAllCCM(_data);
	// return true;
	// }

	@Override
	public void setAcknowledged() {
		_data.ackDate = System.currentTimeMillis();
		_acknowledged = true;
	}

	@Override
	public long getAckTime() {
		return _data.ackDate;
	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
		_data.userId = user_profile.getUserID();
	}

	@Override
	public String getUser() {
		return _data.userId;
	}

	public boolean isOnExpWay() {
		return _data.eway_Flag;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Traffic_Alert_InferenceHelper.insert(any, _data);
	}

	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Data=" + _data.toString());
		if (_user_profile != null) {
			sb.append("UserProfile=" + _user_profile.toString());
		} else {
			sb.append("User Profile=null");
		}
		return sb.toString();
	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
	}

	@Override
	public void setQualif(char qualif) {
		_data.qualif = qualif;
	}

	public Traffic_Alert_DEM_Item(itransport.Traffic_Alert_Inference data) {
		_data = data;
		_source = Traffic_Alert_Base.ORIGIN_INFERENCE;
		_origin = Traffic_Alert_Base.ORIGIN_INFERENCE;
		_data.alert_id = createID();
		_acknowledged = false;
		appendZoneID();
		if (_data.eway_Flag) {
			// do nothing for start_point_desc and end_point_desc
		} else {
			// find start_point_desc (== LOC_DESC) from start_point (==node
			// id),end_point_desc ( LOC_DESC) from end_point (==node id) in
			// table:GIS_Intersection
			_data.start_point_desc = DB_GIS_Intersection.getLocDesc(_data.startPoint);
			_data.end_point_desc = DB_GIS_Intersection.getLocDesc(_data.endPoint);
		}
	}

	// added by Siew Keong
	@Override
	public String getAlertLocationID() {
		return "" + _data.segment_id;
	}

}
