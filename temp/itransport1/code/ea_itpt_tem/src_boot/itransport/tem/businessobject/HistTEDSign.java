package itransport.tem.businessobject;

import itransport.tem.ruleengine.emas.TEDSignDetail;

public class HistTEDSign extends TEDSignDetail {

	private int acknowledge;

	public HistTEDSign(final String neweqtSiteID) {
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
