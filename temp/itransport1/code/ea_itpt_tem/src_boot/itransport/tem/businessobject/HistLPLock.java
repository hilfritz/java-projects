package itransport.tem.businessobject;

import itransport.tem.common.glide.LPLock;

public class HistLPLock extends LPLock {

	private int acknowledge;

	public HistLPLock(final String neweqtSiteID) {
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
