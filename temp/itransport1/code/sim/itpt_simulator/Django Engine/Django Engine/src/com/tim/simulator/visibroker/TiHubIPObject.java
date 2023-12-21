package com.tim.simulator.visibroker;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.structIPCmd;

public class TiHubIPObject {
	protected int _irId, _ipId;
	protected long _genDate;
	protected structIPCmd[] _temPlan;

	/**
	 * constructor store IP information
	 */
	public TiHubIPObject(final int irId, final int ipId, final long genDate, final structIPCmd[] temPlan) {
		this._irId = irId;
		this._ipId = ipId;
		this._genDate = genDate;
		this._temPlan = temPlan;
	}
}