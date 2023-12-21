package itransport.diss.data;

public class VMSMsg {

	private String	date;
	private String	equipID;
	private String	attribute;
	private String	msg;
	private int linkId;

	public VMSMsg() {
	}

	public VMSMsg(String date, String equipID, String attribute, String msg, int linkId) {
		this.date = date;
		this.equipID = equipID;
		this.attribute = attribute;
		this.msg = msg;
		this.linkId = linkId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getEquipID() {
		return equipID;
	}

	public void setEquipID(String equipID) {
		this.equipID = equipID;
	}

	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	public int getLinkId() {
		return linkId;
	}

	public void setLinkId(int linkId) {
		this.linkId = linkId;
	}

	// This method will cleanup the msg by removing "<-", "<", "->", ">"
	public void cleanMsg() {
		msg = msg.trim();

		if (msg.contains("<-")) {
			msg = msg.replaceFirst("<-", "");
		} else if (msg.contains("<")) {
			msg = msg.replaceFirst("<", "");
		}

		if (msg.contains("->")) {
			msg = msg.replaceFirst("->", "");
		} else if (msg.contains(">")) {
			msg = msg.replaceFirst(">", "");
		}
	}
}
