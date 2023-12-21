package itransport.tem.businessobject;

import itransport.tem.ruleengine.glide.CLLockDetail;

public class HistCLLock extends CLLockDetail {

	private int acknowledge;

	public HistCLLock(final String neweqtSiteID) {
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
