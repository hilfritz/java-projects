package itransport.tem.businessobject;

import itransport.tem.common.it.PhoneCmd;

public class HistPhoneCmd extends PhoneCmd {

	private int acknowledge;

	public HistPhoneCmd() {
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
