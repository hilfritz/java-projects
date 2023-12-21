package itransport.oim.oie.intf.emas;

import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.Equip_Tagging;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_EMAS_Equip_Tagging;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Represents a control item for equipment tagging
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

public class EMAS_RC_Tagging_Item extends EMAS_RC_Base {
	private static Logger log = Logger.getLogger(EMAS_RC_Tagging_Item.class);

	private String _equip_id;
	private String _control_type_code;
	private short _ctrl_value;
	private String _comments;

	private boolean _ccs_acked;
	private boolean _fels_acked;

	private int _ccs_ackcode;
	private int _fels_ackcode;

	@Override
	public void saveAckStatus() {
		EMAS_AckStatus_Buffer.add(_equip_id, _control_type_code, String.valueOf(_ctrl_value), _user_profile.getIwID(),
				getAckCode());
	}

	public short getTagging() {
		return _ctrl_value;
	}

	public String getComments() {
		return _comments;
	}

	@Override
	public String getEquipID() {
		return _equip_id;
	}

	public void setCCSAckCode(int ackcode) {
		_ccs_ackcode = ackcode;
		_ccs_acked = true;
	}

	public void setFELSAckCode(int ackcode) {
		_fels_ackcode = ackcode;
		_fels_acked = true;
	}

	@Override
	public int getAckCode() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ccs_ackcode * 10 + _fels_ackcode;
		}
	}

	@Override
	public int getAckCodeST() {
		return 0;
	}

	@Override
	public boolean isAcknowledged() {
		return _ccs_acked && _fels_acked;
	}

	@Override
	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut) {
		// these parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if ((!_ccs_acked) && (term > ccsTimeOut)) {
			return true;
		}
		if ((!_fels_acked) && (term > felsTimeOut)) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public void log() {
		DB_His_Log.logEMAS_Eqp_Cmd(_user_profile, _equip_id, "cdg", String.valueOf(_ctrl_value));
	}

	public void logEA() {
		DB_His_Log.logEA_Eqp_Cmd(_user_profile, _equip_id, "ea", String.valueOf(_ctrl_value));
	}

	@Override
	public int sendToEMAS() {
		return CorbaClientEMAS.OE_Remote_Control(getID(), _equip_id, _control_type_code, String.valueOf(_ctrl_value));
	}

	public int sendToEA() {
		return CorbaClientEA.OI_EA_Tagging(_equip_id, _ctrl_value);
	}

	public void saveToDB() {
		try {
			DB_EMAS_Equip_Tagging.save(_user_profile.getUserID(), _equip_id, String.valueOf(_ctrl_value), _comments);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static void saveToDB(Equip_Tagging data) {
		try {
			DB_EMAS_Equip_Tagging.save(data.userID, data.equipID, String.valueOf(data.tagging), data.comments);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	@Override
	public String toString() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("EMAS_RC_Tagging_Item\n");
		if (_user_profile != null) {
			buffer.append("UserProfile=");
			buffer.append(_user_profile.toString());
		} else {
			buffer.append("UserProfile=null");

		}
		buffer.append("\nequipment id=");
		buffer.append(_equip_id);
		buffer.append("\ncontrol value=");
		buffer.append(_ctrl_value);

		buffer.append("\ncmd id=");
		buffer.append(_cmd_id);
		buffer.append("\ncommand id (unique id)=");
		buffer.append(_ID);
		buffer.append("\nControl Value=");
		buffer.append(_ctrl_value);
		buffer.append("Comments=");
		buffer.append(_comments);
		return buffer.toString();
	}

	public EMAS_RC_Tagging_Item(UserProfile user_profile, String Command_Id, String EquipmentId, String ControlTypeCode,
			short NewValue, String Comments) {
		_user_profile = user_profile;
		_cmd_id = Command_Id;
		_equip_id = EquipmentId;
		_control_type_code = ControlTypeCode;
		_ctrl_value = NewValue;
		_comments = Comments;

		createID();
		_issuedTime = System.currentTimeMillis();
		_controlType = EMAS_RC_Base.TYPE_TAGGING_Control;
	}

	public EMAS_RC_Tagging_Item(UserProfile user_profile, String EquipmentId, short NewValue, String Comments) {
		_user_profile = user_profile;
		_equip_id = EquipmentId;
		_ctrl_value = NewValue;
		_comments = Comments;
		createID();
		_issuedTime = System.currentTimeMillis();
		_controlType = EMAS_RC_Base.TYPE_TAGGING_Control;
	}

	/* ver 6.30 - RT monitoring */
	// ///////////////////////////////
	@Override
	public String getCtrlType() {
		return _control_type_code;
	}

	@Override
	public void saveAckMonitor() {
		try {

			// if (DB_Ctrl_RT_Mapping.isValid(_class_id, _control_type_code))
			// GlobalVars.rt_mon.add(_equip_id, _user_profile.getIwID(),
			// _control_type_code,_ctrl_value, zone_id ,_ack_time);

			/*
			 * String _attr_code[] = DB_Ctrl_RT_Mapping.getAttr_Code(_class_id,
			 * _control_type_code); if (_attr_code == null) { return; }
			 * 
			 * if(_attr_code.length == 0){ return; }
			 * 
			 * 
			 * byte zone_id = DB_ZoneEquip.getZoneID(_equip_id); long _ack_time =
			 * System.currentTimeMillis(); //RTAttributeMonitoring.add(_eqt_id, _attr_code,
			 * _iw_id, _ctrl_code, _ack_time); for (int i = 0; i < _attr_code.length; i++) {
			 * // GlobalVars.rt_mon.add(_equip_id, _attr_code[i], _user_profile.getIwID(),
			 * _control_type_code,_ctrl_value, zone_id ,_ack_time); }
			 */
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.debug("Exception at saveAckMonitor:" + e.toString());
			return;
		}

	}

	// //////////////////////////////////////

	@Override
	public long getAckCodeEA() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean checkEATimeOut(int eaTimeOut) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isEAAcknowledged() {
		// TODO Auto-generated method stub
		return true;
	}

}
