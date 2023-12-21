package itransport.tem.businessobject;

import itransport.tem.ruleengine.emas.TTDSignDetail;

public class HistTTDSign extends TTDSignDetail {

	private int acknowledge;

	public HistTTDSign(final String neweqtSiteID) {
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
