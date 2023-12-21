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

public class IncidentSyncObject {
	private final Object _inc;
	

	/** constructor */
	public IncidentSyncObject(final Object inc) {
		this._inc = inc;
	}

	/** get incident object */
	public structDisseIncident getIncident() {
		return (structDisseIncident) this._inc;
	}

}