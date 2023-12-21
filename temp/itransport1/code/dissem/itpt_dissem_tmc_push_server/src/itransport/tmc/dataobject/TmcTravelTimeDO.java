package itransport.tmc.dataobject;

import java.io.Serializable;

public class TmcTravelTimeDO implements Serializable{
	private int	startLinkId;
	private int	endLinkId;
	private int	type;
	private int	travelTime;

	public TmcTravelTimeDO() {
	}

	public int getStartLinkId() {
		return startLinkId;
	}

	public void setStartLinkId(int startLinkId) {
		this.startLinkId = startLinkId;
	}

	public void setEndLinkId(int endLinkId) {
		this.endLinkId = endLinkId;
	}

	public int getEndLinkId() {
		return endLinkId;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public void setTravelTime(int travelTime) {
		this.travelTime = travelTime;
	}

	public int getTravelTime() {
		return travelTime;
	}

}
