package itransport.tem.ruleengine.glide;

import itransport.tem.common.glide.CLLock;

public class CLLockDetail extends CLLock {
	private int ssID;
	private int linkedGroupNo;
	private int executeType;

	public CLLockDetail(final String neweqtSiteID) {
		super(neweqtSiteID);

		this.eqtSiteID = neweqtSiteID;
	}

	public int getSSID() {
		return this.ssID;
	}

	public void setSSID(final int ssID) {
		this.ssID = ssID;
	}

	public int getLinkedGroupNo() {
		return this.linkedGroupNo;
	}

	public void setLinkedGroupNo(final int linkedGroupNo) {
		this.linkedGroupNo = linkedGroupNo;
	}

	public int getExecuteType() {
		return this.executeType;
	}

	public void setExecuteType(final int executeType) {
		this.executeType = executeType;
	}

	public int isSameID(final String ID) {
		int output = 0;
		if (this.eqtSiteID.equals(ID)) {
			output = 1;
		}
		return output;
	}
}