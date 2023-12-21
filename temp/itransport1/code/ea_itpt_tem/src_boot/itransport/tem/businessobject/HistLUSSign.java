package itransport.tem.businessobject;

import itransport.tem.ruleengine.emas.LUSSignDetail;

public class HistLUSSign extends LUSSignDetail {

	private int acknowledge;

	public HistLUSSign(final String neweqtSiteID) {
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
