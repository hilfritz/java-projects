package itransport.diss.data;

public class EaTravelTime {
	private String	origin;
	private String	destination;
	private int		travelTime;

	public EaTravelTime() {
	}

	public EaTravelTime(String origin, String destination, int travelTime) {
		this.origin = origin;
		this.destination = destination;
		this.travelTime = travelTime;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public int getTravelTime() {
		return travelTime;
	}

	public void setTravelTime(int travelTime) {
		this.travelTime = travelTime;
	}
}
