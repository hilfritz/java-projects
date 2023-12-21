package itransport.tem.ruleengine.glide;

import itransport.tem.common.glide.SPLock;

/**
 * SP lock detail. <br/>
 * For ILog engine interface.
 */
public class SPLockDetail extends SPLock {
	private int executeType;

	public SPLockDetail(final String neweqtSiteID) {
		super(neweqtSiteID);

		this.eqtSiteID = neweqtSiteID;
	}

	public final int getExecuteType() {
		return this.executeType;
	}

	public final void setExecuteType(final int executeType) {
		this.executeType = executeType;
	}

	public final int isSameID(final String id) {
		int out = 0;
		if (getEqtSiteID().equals(id)) {
			out = 1;
		}
		return out;
	}
}