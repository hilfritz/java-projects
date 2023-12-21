package itransport.twitter.dataobject;

import java.util.Date;

public class Incident {
	private int		irId;
	private int		type;
	private int		subType;
	private Date	startDate;
	private Date	endDate;
	private String	newMsg;
	private String	oldMsg;

	public int getIrId() {
		return irId;
	}

	public void setIrId(int irId) {
		this.irId = irId;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public int getSubType() {
		return subType;
	}

	public void setSubType(int subType) {
		this.subType = subType;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getNewMsg() {
		return newMsg;
	}

	public void setNewMsg(String newMsg) {
		this.newMsg = newMsg;
	}

	public String getOldMsg() {
		return oldMsg;
	}

	public void setOldMsg(String oldMsg) {
		this.oldMsg = oldMsg;
	}

	@Override
	public String toString() {
		return "irId=" + irId + ", type=" + type + ", subType=" + subType + ", startDate=" + startDate + ", endDate="
				+ endDate + ", newMsg=" + newMsg + ", oldMsg=" + oldMsg;
	}
}
