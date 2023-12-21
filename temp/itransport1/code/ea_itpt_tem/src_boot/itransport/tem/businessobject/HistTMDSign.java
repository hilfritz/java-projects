package itransport.tem.businessobject;

import itransport.tem.ruleengine.emas.TMDSignDetail;

public class HistTMDSign extends TMDSignDetail {

	private int acknowledge;

	public HistTMDSign(final String neweqtSiteID) {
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
