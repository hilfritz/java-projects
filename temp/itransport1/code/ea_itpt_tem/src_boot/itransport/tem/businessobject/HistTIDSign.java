package itransport.tem.businessobject;

import itransport.tem.ruleengine.emas.TIDSignDetail;

public class HistTIDSign extends TIDSignDetail {

	private int acknowledge;

	public HistTIDSign(final String neweqtSiteID) {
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
