package itransport.oim.oie.intf.emas;

import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.Utilities;

/**
 * <p>
 * Title: EMAS_RC_MonControl_Item
 * </p>
 * <p>
 * Description: Represents a control item for Monitor Control
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */

public class EMAS_RC_MonControl_Item extends EMAS_RC_Base {
	private String _monID;
	private static String _control_type_code = "cdd";
	private String _value;

	private boolean _ccs_ack;
	private boolean _fels_ack;

	private int _ccs_ackcode;
	private int _fels_ackcode;

	private long _sendTime;

	@Override
	public void saveAckStatus() {
		EMAS_AckStatus_Buffer.add(_monID, _control_type_code, _value, _user_profile.getIwID(), getAckCode());
	}

	public void setCommandID(int sec, int msec) {
		// Command ID is of format IWID_ssmmm, where ss = sec, mmm = miliseconds
		_cmd_id = Utilities.convertToString(sec, 2) + Utilities.convertToString(msec, 3);
		createID();
	}

	public EMAS_RC_MonControl_Item(UserProfile userProfile, String monitorID, String camID) {
		_user_profile = userProfile;
		_monID = monitorID;
		_value = camID;

		_ccs_ackcode = 0;
		_fels_ackcode = 0;

		_fels_ack = false;
		_ccs_ack = false;
		_sendTime = 0;
	}

	@Override
	public boolean isAcknowledged() {
		return _fels_ack && _ccs_ack;
	}

	public void setCCSAckCode(int ackCode) {
		_ccs_ackcode = ackCode;
		_ccs_ack = true;
	}

	public void setFELSAckCode(int ackCode) {
		_fels_ackcode = ackCode;
		_fels_ack = true;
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
	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut) {
		boolean timeout = false;
		long currentTime = System.currentTimeMillis();
		if (!_fels_ack && (felsTimeOut < (currentTime - _sendTime))) {
			timeout = true;
		}
		if (!_ccs_ack && (ccsTimeOut < (currentTime - _sendTime))) {
			timeout = true;
		}
		return timeout;
	}

	@Override
	public int sendToEMAS() {
		regsterTime();
		return CorbaClientEMAS.OE_Remote_Control(_cmd_id, _monID, _control_type_code, _value + ",");
	}

	public void regsterTime() {
		_sendTime = System.currentTimeMillis();
	}

	@Override
	public void log() {
		DB_His_Log.logEMAS_Eqp_Cmd(_user_profile, _monID, "MONITOR_SWITCH", _value);
	}

	@Override
	public String toString() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("EMAS_RC_MonControl_Item\n");
		if (_user_profile != null) {
			buffer.append("UserProfile=");
			buffer.append(_user_profile.toString());
		} else {
			buffer.append("UserProfile=null");

		}
		buffer.append("\nequipment id=");
		buffer.append(_monID);
		buffer.append("\ncontrol value=");
		buffer.append(_value);

		buffer.append("\ncmd id=");
		buffer.append(_cmd_id);
		buffer.append("\ncommand id (unique id)=");
		buffer.append(_ID);
		buffer.append("\nacl Fels = ");
		buffer.append(_fels_ack);
		buffer.append("\nacl CCS = ");
		buffer.append(_ccs_ack);
		return buffer.toString();
	}

	/* ver 6.30 - RT monitoring */
	@Override
	public String getCtrlType() {
		return _control_type_code;
	}

	@Override
	public String getEquipID() {
		return _monID;
	}

	@Override
	public void saveAckMonitor() {

	}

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

	// //////////////////////////////////////

}
