package itransport.diss.data;

public class EwaySegTravelTime {
	private int		travelTime;
	private String	startPoint;
	private String	endPoint;

	public EwaySegTravelTime() {
	}

	public EwaySegTravelTime(int travelTime, String startPoint, String endPoint) {
		this.travelTime = travelTime;
		this.startPoint = startPoint;
		this.endPoint = endPoint;
	}

	public int getTravelTime() {
		return travelTime;
	}

	public void setTravelTime(int travelTime) {
		this.travelTime = travelTime;
	}

	public String getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(String startPoint) {
		this.startPoint = startPoint;
	}

	public String getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}

}
