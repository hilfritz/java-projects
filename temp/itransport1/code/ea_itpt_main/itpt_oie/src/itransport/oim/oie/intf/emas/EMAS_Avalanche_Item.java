package itransport.oim.oie.intf.emas;

import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This class represents an EMAS avalanche control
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

public class EMAS_Avalanche_Item {
	private itransport.AvalanchFilterStruct _data;

	private int _ackCode;
	private boolean _ack;

	protected String _ID;
	protected UserProfile _user_profile;

	protected String _cmd_id;
	protected long _issuedTime;
	protected boolean _timeout = false;

	public itransport.AvalanchFilterStruct getFilterData() {
		return _data;
	}

	public short getVen() {
		return _data.ventilation;
	}

	public short getDoor() {
		return _data.doorAndStaircase;
	}

	public short getAirCon() {
		return _data.aircon;
	}

	public short getLight() {
		return _data.lighting;
	}

	public short getDrain() {
		return _data.drainage;
	}

	public short getPower() {
		return _data.power;
	}

	public short getComm() {
		return _data.communication;
	}

	public short getFire() {
		return _data.fire;
	}

	public boolean isAcknowledged() {
		return _ack;
	}

	public int getAckCode() {
		if (_timeout) {
			return EMAS_RC_Base.ACK_TIMEOUT;
		} else {
			return _ackCode;
		}
	}

	public void setAckCode(int ackCode) {
		_ackCode = ackCode;
	}

	public boolean checkTimeOut(int ccsTimeOut, int felsTimeOut) {
		// for avalanche, only get ack from ccs so we only check ccs time out
		// these parameters are defined in seconds
		long term = (System.currentTimeMillis() - getIssuedTime()) / 1000;
		if (term > ccsTimeOut) {
			return true;
		} else {
			return false;
		}
	}

	public boolean log(String cmd_type) {
		try {
			DB_His_Log.logOPECmd(_user_profile, cmd_type, "", this.toString()); // cmd_key=""
																				// for
																				// avalanche
																				// filtering
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public int sendToEMAS() {
		return CorbaClientEMAS.OE_Avalanche_Filtering(getID(), _data.ventilation, _data.doorAndStaircase, _data.aircon,
				_data.lighting, _data.drainage, _data.power, _data.communication, _data.fire);
	}

	@Override
	public String toString() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("EMAS_Avalanche_Item\n");
		if (_user_profile != null) {
			buffer.append("UserProfile=");
			buffer.append(_user_profile.toString());
		} else {
			buffer.append("UserProfile=null");

		}
		buffer.append("\nAvalanche Filter=");
		buffer.append(_data.toString());

		buffer.append("\ncmd id=");
		buffer.append(_cmd_id);
		buffer.append("\ncommand id (unique id)=");
		buffer.append(_ID);
		return buffer.toString();
	}

	public String getID() {
		return _ID;
	}

	protected void createID() {
		_ID = _user_profile.getIwID() + "_" + _cmd_id;
	}

	public String getUserID() {
		return _user_profile.getUserID();
	}

	protected void setTimeOut() {
		_timeout = true;
	}

	public long getIssuedTime() {
		return _issuedTime;
	}

	public boolean informCCM() {
		CorbaClientIWs.OC_EMAS_Reply_Command(_user_profile.getIwID(), _cmd_id, getAckCode());
		return true;
	}

	public static EMAS_Avalanche_Item getDefaultItem() {
		UserProfile nouse = UserProfile.getNullUserProfile();
		itransport.AvalanchFilterStruct default_value = new itransport.AvalanchFilterStruct((short) 0, (short) 0,
				(short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0);

		return new EMAS_Avalanche_Item(nouse, "", default_value);
	}

	public EMAS_Avalanche_Item(UserProfile user_profile, java.lang.String Command_Id,
			itransport.AvalanchFilterStruct data) {
		_user_profile = user_profile;
		_cmd_id = Command_Id;

		_data = data;

		createID();
		_issuedTime = System.currentTimeMillis();
		_ack = false;
	}
}
