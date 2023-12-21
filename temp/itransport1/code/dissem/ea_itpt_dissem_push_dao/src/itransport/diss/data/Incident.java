package itransport.diss.data;

public class Incident {

	private double	startXCoor;
	private double	startYCoor;
	private int		type;
	private String	msg;
	private double	endXCoor;
	private double	endYCoor;
	private int		downLinkId;
	private int		upLinkId;
	private String	roadName;

	public Incident() {
	}

	public Incident(double startXCoor,
					double startYCoor,
					int type,
					String msg,
					double endXCoor,
					double endYCoor,
					int downLinkId,
					int upLinkId,
					String roadName) {
		this.startXCoor = startXCoor;
		this.startYCoor = startYCoor;
		this.type = type;
		this.msg = msg;
		this.endXCoor = endXCoor;
		this.endYCoor = endYCoor;
		this.downLinkId = downLinkId;
		this.upLinkId = upLinkId;
		this.roadName = roadName;
	}

	public double getStartXCoor() {
		return this.startXCoor;
	}

	public void setStartXCoor(double startXCoor) {
		this.startXCoor = startXCoor;
	}

	public double getStartYCoor() {
		return this.startYCoor;
	}

	public void setStartYCoor(double startYCoor) {
		this.startYCoor = startYCoor;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public double getEndXCoor() {
		return endXCoor;
	}

	public void setEndXCoor(double endXCoor) {
		this.endXCoor = endXCoor;
	}

	public double getEndYCoor() {
		return endYCoor;
	}

	public void setEndYCoor(double endYCoor) {
		this.endYCoor = endYCoor;
	}

	public int getDownLinkId() {
		return downLinkId;
	}

	public void setDownLinkId(int downLinkId) {
		this.downLinkId = downLinkId;
	}

	public int getUpLinkId() {
		return upLinkId;
	}

	public void setUpLinkId(int upLinkId) {
		this.upLinkId = upLinkId;
	}

	public String getRoadName() {
		return roadName;
	}

	public void setRoadName(String roadName) {
		this.roadName = roadName;
	}
}
