package itransport.oim.oie.alert;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_RoadName_Mapping;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents traffic alert comes from EMAS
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

public class Traffic_Alert_EMAS_Item extends Traffic_Alert_Base {

	private itransport.Traffic_Alert_EMAS _data;
	private UserProfile _user_profile;

	public String getImageFilename() {
		return _data.imageFilename;
	}

	public String getDescription() {
		return _data.alertDescription;
	}

	@Override
	public long getDetectTime() {
		return _data.detectDate;
	}

	@Override
	public int getAlertType() {
		return Traffic_Alert_Base.ALERT_TYPE_EMAS;
	}

	@Override
	public String getAlertOrigin() {
		return _origin;
	}

	@Override
	public String createID() {
		return _source + "_" + _data.equipmentId + "_" + _data.alertCode; // locationString();
	}

	@Override
	public String getID() {
		return _data.alert_id;
	}

	// protected String locationString() {
	// return _data.equipmentId + _data.alertCode;
	// }

	@Override
	public void appendZoneID() {
		_data.zoneId = DB_ZoneEquip.getZoneID(_data.equipmentId);
	}

	@Override
	public void appendRoadName() {
		// append road and km_mark
		_data.roadname = DB_RoadName_Mapping.getRoadNameEMAS(_data.equipmentId);
		_data.km_mark = DB_RoadName_Mapping.getKM_MarkEMAS(_data.equipmentId);
	}

	@Override
	public boolean saveToHisDB() {
		try {
			DB_His_Traffic_Alert.save(_data);
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("EMAS Alert Save to History DB Failed, data=" + this.toString());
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
			log.debug("EMAS Alert Save to DB Failed, data=" + this.toString());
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

		short alertStatusCode = -1;
		switch (_data.qualif) {
		case Traffic_Alert_Base.QALIF_TRUE:
			alertStatusCode = 0;
			break;
		case Traffic_Alert_Base.QALIF_FALSE:
			alertStatusCode = 1;
			break;
		case Traffic_Alert_Base.QALIF_UNVERIFIED:
		default:
			alertStatusCode = 2;
			break;
		}

		CorbaClientEMAS.OE_Traffic_Alert_ACK(_data.detectDate, _data.equipmentId, _data.alertCode, alertStatusCode);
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
		_data.userId = user_profile == null ? "" : user_profile.getUserID();
	}

	@Override
	public String getUser() {
		return _data.userId;
	}

	@Override
	public void insertDataIntoAny(org.omg.CORBA.Any any) {
		itransport.Traffic_Alert_EMASHelper.insert(any, _data);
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

	public Traffic_Alert_EMAS_Item(itransport.Traffic_Alert_EMAS data) {
		_data = data;
		String classid = GlobalVars.getClassID(_data.equipmentId);
		if (classid.equals("sos")) {
			_source = Traffic_Alert_Base.ORIGIN_EMAS_SOS; // source==SOS
			_origin = Traffic_Alert_Base.ORIGIN_EMAS_SOS;
		} else if (classid.equals("wcs")) {
			_source = Traffic_Alert_Base.ORIGIN_EMAS_CLAID; // source==SOS
			_origin = Traffic_Alert_Base.ORIGIN_EMAS_CLAID;
		} else {
			_source = Traffic_Alert_Base.ORIGIN_EMAS_DET; // source=DET
			_origin = Traffic_Alert_Base.ORIGIN_EMAS_DET;
		}
		_data.alert_id = createID();
		_acknowledged = false;
		appendZoneID();
		appendRoadName();
	}

	// added by Siew Keong
	@Override
	public String getAlertLocationID() {
		return _data.equipmentId;
	}

}
