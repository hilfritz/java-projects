package umh.dao.vo;

import umh.dao.entity.Workorder;

public class WorkorderVO extends Workorder implements InterfaceVO 
{
	//temporary variables
	private String eqnum;
	private String rfid;

	public String getEqnum() {
		return eqnum;
	}

	public void setEqnum(String eqnum) {
		this.eqnum = eqnum;
	}

	public void setRfid(String rfid) {
		this.rfid = rfid;
	}

	public String getRfid() {
		return rfid;
	}
}
