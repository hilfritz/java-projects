package com.tim.simulator.visibroker;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to hold activated IP object</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.structIPCmd;

public class TiHubActivatedIPObject {
	protected int _irId, _ipId;
	protected long _activatedDate;
	protected structIPCmd[] _activatedIp;

	/** constructor */
	public TiHubActivatedIPObject(final int irId, final int ipId, final long activatedDate,
			final structIPCmd[] activatedIp) {
		this._irId = irId;
		this._ipId = ipId;
		this._activatedDate = activatedDate;
		this._activatedIp = activatedIp;
	}
}