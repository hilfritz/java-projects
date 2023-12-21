package itransport.oim.oie.alert;

import org.omg.CORBA.Any;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.his.DB_His_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_RoadName_Mapping;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;

public class Traffic_Alert_EA_Item extends Traffic_Alert_Base {
	private itransport.Traffic_Alert_EA _data;
	private UserProfile _user_profile;

	/**
	 * To be updated after confirmation from Seoh Huei
	 */
	@Override
	public void appendRoadName() {
		_data.roadname = DB_RoadName_Mapping.getRoadNameEA(_data.equipID);
		_data.kmMark = DB_RoadName_Mapping.getKM_MarkEA(_data.equipID);

	}

	/**
	 * To be updated after confirmation from Seoh Huei
	 */
	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.getEAZoneID(_data.equipID);

	}

	@Override
	protected String createID() {
		return _source + "_" + _data.equipID + "_" + _data.incidentType;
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
	public long getAckTime() {
		return _data.ackTime;
	}

	@Override
	public String getAlertLocationID() {
		return _data.equipID;
	}

	@Override
	public String getAlertOrigin() {
		return _data.equipID;
	}

	@Override
	public int getAlertType() {
		return Traffic_Alert_Base.ALERT_TYPE_EA;
	}

	@Override
	public long getDetectTime() {
		return _data.detTime;
	}

	@Override
	public String getID() {
		return _data.alertID;
	}

	@Override
	public String getUser() {
		return null;
	}

	@Override
	public void insertDataIntoAny(Any any) {
		itransport.Traffic_Alert_EAHelper.insert(any, _data);

	}

	@Override
	public boolean passFilter() {
		return Filter_Setting.passFilter(_data);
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
			log.debug("EA Alert Save to DB Failed, data=" + this.toString());
			return false;
		}
	}

	@Override
	public boolean saveToHisDB() {
		try {
			if (this._user_profile != null && this._user_profile.getUserID() != null) {
				DB_His_Traffic_Alert.save(_data, this._user_profile.getUserID());
			} else {
				DB_His_Traffic_Alert.save(_data, "");
			}
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("EMAS Alert Save to History DB Failed, data=" + this.toString());
			return false;
		}
	}

	/**
	 * Traffic alert status value to be determined
	 */
	@Override
	public boolean sendAckToOrg() {
		short ack_status = 0;

		log.debug("Traffic_Alert_EA_Item. _data.qualif = " + _data.qualif);

		switch (_data.qualif) {
		case Traffic_Alert_Base.QALIF_TRUE:
			ack_status = 1;
			break;
		case Traffic_Alert_Base.QALIF_FALSE:
			ack_status = 0;
			break;
		case Traffic_Alert_Base.QALIF_UNVERIFIED:
			ack_status = 2;
			break;
		}

		CorbaClientEA.OI_EA_Traffic_Alert_Ack(_data.alertID, ack_status);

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

	public itransport.Traffic_Alert_EA convertToCCMData(itransportEA.Traffic_Alert_EA _data) {
		itransport.Traffic_Alert_EA _dataccm = new itransport.Traffic_Alert_EA();
		_dataccm.ackTime = _data.ackDate;
		_dataccm.alertID = _data.alertID;
		_dataccm.detTime = _data.detTime;
		_dataccm.equipID = _data.equipID;
		_dataccm.incidentType = _data.incidentType;
		_dataccm.kmMark = _data.km_mark;
		_dataccm.laneAffected = _data.laneAffected;
		_dataccm.roadname = _data.roadName;
		_dataccm.zoneId = _data.zoneId;
		_dataccm.qualif = _data.qualif;

		return _dataccm;
	}

	@Override
	public void setAcknowledged() {
		_data.ackTime = System.currentTimeMillis();
		_acknowledged = true;
	}

	@Override
	public void setQualif(char qualif) {
		_data.qualif = qualif;
	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
		// _data.userId = user_profile.getUserID();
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

	public Traffic_Alert_EA_Item(itransportEA.Traffic_Alert_EA data) {
		_data = new itransport.Traffic_Alert_EA();
		_source = Traffic_Alert_Base.ORIGIN_EA_DET; // source=DET
		_origin = Traffic_Alert_Base.ORIGIN_EA_DET;

		_data.alertID = data.alertID;

		_data.incidentType = data.incidentType;
		_acknowledged = false;
		_data.detTime = data.detTime;
		_data.kmMark = -1;
		_data.roadname = "";
		_data.zoneId = -1;
		_data.equipID = data.equipID;
		_data.laneAffected = data.laneAffected;

		// _data.alertID = createID();
		appendZoneID();
		appendRoadName();
	}

}
