package itransport.oim.oie.intf.emas;

import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Represents a control item for CLAID Control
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

public class EMAS_RC_CLAIDControl_Item extends EMAS_RC_Base {

	private String _equip_id;
	public static String _control_type = "CLAID_CONTROL";
	private String _control_value;
	private int _ackCode;
	private boolean _ack;

	@Override
	public void saveAckStatus() {
		EMAS_AckStatus_Buffer.add(_equip_id, _control_type, _control_value, _user_profile.getIwID(), getAckCode());
	}

	@Override
	protected void createID() {
		super._ID = _user_profile.getIwID() + "_" + _cmd_id;
	}

	@Override
	public int getAckCode() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ackCode;
		}
	}

	@Override
	public int getAckCodeST() {
		return 0;
	}

	public void setAckCode(int ackCode) {
		_ackCode = ackCode;
	}

	@Override
	public boolean isAcknowledged() {
		return _ack;
	}

	@Override
	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut) {
		// for claid, only get ack from ccs so we only check ccs time out
		// these parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if (term > ccsTimeOut) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public void log() {
		DB_His_Log.logEMAS_Eqp_Cmd(_user_profile, _equip_id, _control_type, _control_value);
	}

	@Override
	public int sendToEMAS() {
		return CorbaClientEMAS.OE_CLAID_Control(getID(), _equip_id, _control_value);
	}

	@Override
	public String toString() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("EMAS_RC_CLAIDControl_Item\n");
		if (_user_profile != null) {
			buffer.append("UserProfile=");
			buffer.append(_user_profile.toString());
		} else {
			buffer.append("UserProfile=null");

		}
		buffer.append("\nequipment id=");
		buffer.append(_equip_id);
		buffer.append("\ncontrol value=");
		buffer.append(_control_value);

		buffer.append("\ncmd id=");
		buffer.append(_cmd_id);
		buffer.append("\ncommand id (unique id)=");
		buffer.append(_ID);
		buffer.append("\nControl Value=");
		buffer.append(_control_value);
		return buffer.toString();
	}

	public EMAS_RC_CLAIDControl_Item(UserProfile user_profile, String Command_Id, String EquipmentId,
			String ControlValue) {
		_user_profile = user_profile;
		_cmd_id = Command_Id;
		_equip_id = EquipmentId;
		_control_value = ControlValue;

		createID();
		_issuedTime = System.currentTimeMillis();
		_controlType = EMAS_RC_Base.TYPE_CLAID_Control;
		_ack = false;
	}

	/* ver 6.30 - RT monitoring */
	@Override
	public String getCtrlType() {
		return _control_type;
	}

	@Override
	public String getEquipID() {
		return _equip_id;
	}

	@Override
	public void saveAckMonitor() {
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
