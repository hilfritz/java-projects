package itransport.tpeg.dataobject;

import java.io.Serializable;

public class TpegTravelTimeDO implements Serializable{
	private int		startLinkId;
	private int		endLinkId;
	private String	startName;
	private String	endName;
	private int		type;
	private int		travelTime;

	public TpegTravelTimeDO() {
	}

	public int getStartLinkId() {
		return startLinkId;
	}

	public void setStartLinkId(int startLinkId) {
		this.startLinkId = startLinkId;
	}

	public int getEndLinkId() {
		return endLinkId;
	}

	public void setEndLinkId(int endLinkId) {
		this.endLinkId = endLinkId;
	}

	public String getStartName() {
		return startName;
	}

	public void setStartName(String startName) {
		this.startName = startName;
	}

	public String getEndName() {
		return endName;
	}

	public void setEndName(String endName) {
		this.endName = endName;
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
