package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.structPartialIR;

public class TiHubSendIncidentObject {
	protected structPartialIR _inc;
	protected boolean _flag;

	/** constructor, store incident object */
	public TiHubSendIncidentObject(final structPartialIR inc, final boolean flag) {
		this._inc = inc;
		this._flag = flag;
	}
}