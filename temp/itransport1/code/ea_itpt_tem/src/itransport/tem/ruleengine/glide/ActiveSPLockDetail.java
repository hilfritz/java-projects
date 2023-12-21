package itransport.tem.ruleengine.glide;

import itransport.tem.common.glide.ActiveSPLock;

public class ActiveSPLockDetail extends ActiveSPLock {
	private int ssID;
	private int spValue;
	private int numberOfPhases;
	private int executeType;

	public ActiveSPLockDetail(final String neweqtSiteID) {
		super(neweqtSiteID);

		this.eqtSiteID = neweqtSiteID;
	}

	public int getSPValue() {
		return this.spValue;
	}

	public void setSPValue(final int SPValue) {
		this.spValue = SPValue;
	}

	public int getNumberOfPhases() {
		return this.numberOfPhases;
	}

	public void setNumberOfPhases(final int numberOfPhases) {
		this.numberOfPhases = numberOfPhases;
	}

	public int getSSID() {
		return this.ssID;
	}

	public void setSSID(final int ssID) {
		this.ssID = ssID;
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