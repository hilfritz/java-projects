package itransport.diss.data;

public class EwayTravelTime {
	private int					dir;
	private String				ewayName;
	private String				farEndPoint;
	private EwaySegTravelTime[]	segTravelTimes;

	public EwayTravelTime() {
	}

	public EwayTravelTime(int dir, String ewayName, String farEndPoint) {
		this.dir = dir;
		this.ewayName = ewayName;
		this.farEndPoint = farEndPoint;
	}

	public int getDir() {
		return dir;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public String getEwayName() {
		return ewayName;
	}

	public void setEwayName(String ewayName) {
		this.ewayName = ewayName;
	}

	public String getFarEndPoint() {
		return farEndPoint;
	}

	public void setFarEndPoint(String farEndPoint) {
		this.farEndPoint = farEndPoint;
	}

	public EwaySegTravelTime[] getSegTravelTimeList() {
		return segTravelTimes;
	}

	public void setSegTravelTimeList(EwaySegTravelTime[] segTravelTimes) {
		this.segTravelTimes = segTravelTimes;
	}
}
