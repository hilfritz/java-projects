package itransport.diss.data;

import java.util.Date;

/**
 * 
 * @author WangDa
 *
 */
public class FullGraphicVMSMsg {

	private Date	date;
	private String	equipID;
	private byte[]	msg;
	
	public FullGraphicVMSMsg() {
	}

	public FullGraphicVMSMsg(Date date, String equipID,  byte[] msg) {
		this.date = date;
		this.equipID = equipID;
		this.msg = msg;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getEquipID() {
		return equipID;
	}

	public void setEquipID(String equipID) {
		this.equipID = equipID;
	}

	public byte[] getMsg() {
		return msg;
	}

	public void setMsg(byte[] msg) {
		this.msg = msg;
	}
}
