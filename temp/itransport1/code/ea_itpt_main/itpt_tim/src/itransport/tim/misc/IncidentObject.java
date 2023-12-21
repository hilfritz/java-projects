package itransport.tim.misc;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store incident information (including RIMS
 * Road Opening) and canning message.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import itransport.structDisseIncident;
import itransport.structGlideAlarm;
import itransport.structalert;
import itransport.structincident;

public class IncidentObject {
	private final Object _inc;
	private final String _msg;

	/** constructor */
	public IncidentObject(final Object inc, final String msg) {
		this._inc = inc;
		this._msg = msg;
	}

	/** get incident object */
	public structincident getIncident() {
		return (structincident) this._inc;
	}

	/** get dissemination incident object */
	public structDisseIncident getDissIncident() {
		return (structDisseIncident) this._inc;
	}

	/** get GLIDE alert */
	public structalert getAlert() {
		return (structalert) this._inc;
	}

	/** get GLIDE technical alarm */
	public structGlideAlarm getGlideAlarm() {
		return (structGlideAlarm) this._inc;
	}

	/** get the canning message */
	public String getMsg() {
		return this._msg;
	}
}