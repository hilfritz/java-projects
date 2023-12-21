package itransport.oim.oie.alert;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_RoadName_Mapping;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents traffic alert comes from ST
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE
 * </p>
 * 
 * @author Chen Gang
 * @version 6.0, Nov 2006
 */

public class Traffic_Alert_ST_Item extends Traffic_Alert_Base {

	private final itransport.Traffic_Alert_ST _data;
	private UserProfile _user_profile;

	@Override
	public long getDetectTime() {
		return _data.detectDate;
	}

	@Override
	public int getAlertType() {
		return Traffic_Alert_Base.ALERT_TYPE_ST;
	}

	@Override
	public String getAlertOrigin() {
		return _origin;
	}

	@Override
	public String createID() {
		return _source + "_" + _data.equipmentId + "_" + _data.alert_id; // locationString();
	}

	@Override
	public String getID() {
		return _data.alert_id;
	}

	@Override
	public void appendZoneID() {
		// No need, the field is set by ST interface
	}

	@Override
	public void appendRoadName() {
		// append road and km_mark
		// Road Name assign by interface
		// data.roadName =
		// DB_RoadName_Mapping.getRoadNameEMAS(_data.equipmentId);
		_data.km_mark = DB_RoadName_Mapping.getKM_MarkEMAS(_data.equipmentId);
		_data.km_mark = _data.km_mark / 1000;
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Traffic_Alert.save(_data);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("ST Alert Save to History DB Failed, data=" + this.toString());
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
			log.debug("ST Alert Save to DB Failed, data=" + this.toString());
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
		CorbaClientST.OS_Traffic_Alert_Ack(_data.alertCode);
		return true;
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
		itransport.Traffic_Alert_STHelper.insert(any, _data);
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

	public Traffic_Alert_ST_Item(itransport.Traffic_Alert_ST data) {
		_data = data;
		String classid = GlobalVars.getClassID_ST(_data.equipmentId);
		if (classid.equals("ETS")) {
			_source = Traffic_Alert_Base.ORIGIN_ST_SOS; // source==SOS
			_origin = Traffic_Alert_Base.ORIGIN_ST_SOS;
		} else { // DET
			_source = Traffic_Alert_Base.ORIGIN_ST_DET; // source=DET
			_origin = Traffic_Alert_Base.ORIGIN_ST_DET;
		}
		_data.alert_id = createID();
		_acknowledged = false;
		appendZoneID();
		appendRoadName();
		appendDesc(data); // ver 6.25
	}

	// /////////// ver 6.25 append description for alert
	public void appendDesc(itransport.Traffic_Alert_ST data) {
		if (data.incidentType.equalsIgnoreCase("ta4")) {
			_data.alertDescription = "Congestion";
		} else if (data.incidentType.equalsIgnoreCase("ta6")) {
			_data.alertDescription = "Reverse Flow Traffic";
		} else if (data.incidentType.equalsIgnoreCase("ta7")) {
			_data.alertDescription = "Stalled Vehicle";
		} else {
			_data.alertDescription = "N/A";
		}
	}

	@Override
	public String getAlertLocationID() {
		return _data.equipmentId;
	}

}
