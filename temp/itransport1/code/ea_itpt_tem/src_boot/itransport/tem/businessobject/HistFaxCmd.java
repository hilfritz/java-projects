package itransport.tem.businessobject;

import itransport.tem.common.it.FaxCmd;

public class HistFaxCmd extends FaxCmd {

	private int acknowledge;

	public HistFaxCmd() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getAcknowledge() {
		return this.acknowledge;
	}

	public void setAcknowledge(final int acknowledge) {
		this.acknowledge = acknowledge;
	}

}
