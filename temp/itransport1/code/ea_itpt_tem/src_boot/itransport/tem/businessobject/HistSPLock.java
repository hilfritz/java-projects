package itransport.tem.businessobject;

import itransport.tem.ruleengine.glide.SPLockDetail;

public class HistSPLock extends SPLockDetail {

	private int acknowledge;

	public HistSPLock(final String neweqtSiteID) {
		super(neweqtSiteID);
		// TODO Auto-generated constructor stub
	}

	public int getAcknowledge() {
		return this.acknowledge;
	}

	public void setAcknowledge(final int acknowledge) {
		this.acknowledge = acknowledge;
	}

}
