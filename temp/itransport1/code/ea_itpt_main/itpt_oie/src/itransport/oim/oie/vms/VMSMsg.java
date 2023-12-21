package itransport.oim.oie.vms;

/**
 * <p>
 * Title: VMSMsg
 * </p>
 * <p>
 * Description: For storing pair of VMS eqt and its default message
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class VMSMsg {
	private String _eqtID;
	private String _message;

	public VMSMsg(String eqtID, String message) {
		_eqtID = eqtID;
		_message = message;
	}

	public String getEqtID() {
		return _eqtID;
	}

	public String getMessage() {
		return _message;
	}

}