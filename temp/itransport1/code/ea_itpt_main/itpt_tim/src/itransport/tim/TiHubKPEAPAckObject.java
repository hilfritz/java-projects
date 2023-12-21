package itransport.tim;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Wang DongYun
 * @version 1.0
 */

public class TiHubKPEAPAckObject {
	protected int _irId, _ipId;
	protected String _ack;

	/** constructor */
	public TiHubKPEAPAckObject(final int irId, final int ipId, final String ack) {
		this._irId = irId;
		this._ipId = ipId;
		this._ack = ack;
	}
}
