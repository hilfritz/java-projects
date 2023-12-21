package itransport.tim.diss.mysqlbean.traveltime;

public class EATravelTime {
	private String	origin;
	private String	destination;
	private int		travelTime;
	private int		startLinkId;
	private int		endLinkId;

	public EATravelTime(String origin, String destination, int travelTime, int startLinkId, int endLinkId) {
		this.origin = origin;
		this.destination = destination;
		this.travelTime = travelTime;
		this.startLinkId = startLinkId;
		this.endLinkId = endLinkId;
	}

	public String getOrigin() {
		return origin;
	}

	public String getDestination() {
		return destination;
	}

	public int getTravelTime() {
		return travelTime;
	}

	public int getStartLinkId() {
		return startLinkId;
	}

	public int getEndLinkId() {
		return endLinkId;
	}

}
