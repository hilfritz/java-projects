package itransport.oim.oie.intf.emas;

import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: EMAS remote control has different types, e.g, (normal) remote
 * control, default control, CLAID control, tagging, cmaera control and monitor
 * control. This is the base class of all these types to define common features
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

public abstract class EMAS_RC_Base {
	public static final int ACK_NOVALUE = -1;
	public static final int ACK_OK = 0;

	public static final int ACK_ACCEPTED = 80;
	public static final int ACK_REJECTED = 81;

	public static final int ACK_NOACTION = 87;
	public static final int ACK_TIMEOUT = 99;
	public static final int ACK_TAGGED = 88; // error code for a remote control
												// trying to control a tagged
												// equipment
	public static final int ACK_NONOPE = 89; // error code for a remote control
												// trying to control a non-ope
												// equipment
	public static final int ACK_INVALIDE = 90; // error code for a remote
												// control trying to control a
												// non-ope equipment

	public static final int TYPE_Remote_Control = 0;
	public static final int TYPE_Default_Remote_Control = 1;

	// public static final int TYPE_Avalanche_Filtering = 2;
	public static final int TYPE_CLAID_Control = 3;
	public static final int TYPE_STRATEGY_Control = 4;
	public static final int TYPE_TAGGING_Control = 5;

	public static final String Log_Sys_ID = "EM";

	protected int _controlType;

	protected String _ID;

	protected UserProfile _user_profile;

	protected String _cmd_id;
	protected long _issuedTime;
	protected boolean _timeout = false;

	public EMAS_RC_Base() {
	}

	public abstract int getAckCode();

	public abstract int getAckCodeST();

	public abstract long getAckCodeEA();

	public abstract boolean isAcknowledged();

	public abstract boolean isEAAcknowledged();

	public abstract void log();

	public abstract int sendToEMAS();

	public abstract boolean checkTimeOut(int ccsTimeOut, int felsTimeOut);

	public abstract boolean checkEATimeOut(int eaTimeOut);

	public abstract void saveAckStatus();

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

	public boolean informCCM_ST() {
		CorbaClientIWs.OC_EMAS_Reply_Command(_user_profile.getIwID(), _cmd_id, getAckCodeST());
		return true;
	}

	public boolean informCCM_EA() {
		CorbaClientIWs.OC_EMAS_Reply_Command(_user_profile.getIwID(), _cmd_id, (int) getAckCodeEA());
		return true;
	}

	/* ver 6.30 - RT monitoring */
	public abstract String getCtrlType();

	public abstract String getEquipID();

	public abstract void saveAckMonitor();
	// /////////////////////////////////////////////////////////

}
