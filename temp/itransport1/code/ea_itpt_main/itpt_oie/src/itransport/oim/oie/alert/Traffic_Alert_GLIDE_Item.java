package itransport.oim.oie.alert;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_RoadName_Mapping;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_ZoneSite;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents traffic alert comes from GLIDE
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

public class Traffic_Alert_GLIDE_Item extends Traffic_Alert_Base {

	private itransport.Traffic_Alert_GLIDE _data;
	private UserProfile _user_profile;

	@Override
	public long getDetectTime() {
		return _data.detectDate;
	}

	@Override
	public int getAlertType() {
		return Traffic_Alert_Base.ALERT_TYPE_GLIDE;
	}

	@Override
	public String getAlertOrigin() {
		return _origin;
	}

	@Override
	protected String createID() {
		// modified Nov. 5, 2003
		return _source + "_" + _data.site_Id + "_" + _data.sa_No + "_" + _data.dir;
		// return _source + "_"+String.valueOf(_data.link_id);
		// //locationString();
	}

	@Override
	public String getID() {
		return _data.alert_id;
	}

	// protected String locationString() {
	// return String.valueOf(_data.link_id);
	// }

	private int site_id() {
		return _data.site_Id;
	}

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneSite.getZoneID(site_id());
	}

	@Override
	public void appendRoadName() {
		// append road name
		_data.roadname = DB_RoadName_Mapping.getRoadNameGlide(_data.link_id);
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Traffic_Alert.save(_data);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("GLIDE Alert Save to History DB Failed, data=" + this.toString());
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
			log.debug("GLIDE Alert Save to DB Failed, data=" + this.toString());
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
	// CorbaEventChannel.sendCloseToAllCCM(_data);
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

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Traffic_Alert_GLIDEHelper.insert(any, _data);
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

	public Traffic_Alert_GLIDE_Item(itransport.Traffic_Alert_GLIDE data) {
		_data = data;
		_source = Traffic_Alert_Base.ORIGIN_GLIDE;
		_origin = Traffic_Alert_Base.ORIGIN_GLIDE;
		_data.alert_id = createID();
		_acknowledged = false;
		appendZoneID();
		appendRoadName();
	}

	// added by Siew Keong
	@Override
	public String getAlertLocationID() {
		return "" + _data.link_id;
	}
}
