package itransport.tem.businessobject;

import itransport.tem.ruleengine.emas.TSDSignDetail;

public class HistTSDSign extends TSDSignDetail {

	private int acknowledge;

	public HistTSDSign(final String neweqtSiteID) {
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
