package itransport.tim.misc;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to VMS message from EMAS System.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author: Wang DongYun
 * @version 1.0
 */

public class TiHubVMSMsg {
	private final long _time;
	private final String _id;
	private final String _attr;
	private final String _msg;

	/** constructor */
	public TiHubVMSMsg(final long time, final String id, final String attr, final String msg) {
		this._time = time;
		this._id = id;
		this._attr = attr;
		this._msg = msg;
	}

	/** get the VMS time */
	public long getTime() {
		return this._time;
	}

	/** get the VMS equipment ID */
	public String getId() {
		return this._id;
	}

	/** get the VMS attribute */
	public String getAttr() {
		return this._attr;
	}

	/** get the VMS msessage */
	public String getMsg() {
		return this._msg;
	}
}