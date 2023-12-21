package itransport.tim;

public class TiHubGlideSiteObject {
	private int nodeId;
	private double xCoord;
	private double yCoord;
	private String roadName;

	public TiHubGlideSiteObject(final int nodeId, final double xCoord, final double yCoord, final String roadName) {
		this.nodeId = nodeId;
		this.xCoord = xCoord;
		this.yCoord = yCoord;
		this.roadName = roadName;
	}

	public void setXCoord(double xCoord) {
		this.xCoord = xCoord;
	}

	public double getXCoord() {
		return xCoord;
	}

	public void setYCoord(double yCoord) {
		this.yCoord = yCoord;
	}

	public double getYCoord() {
		return yCoord;
	}

	public void setRoadName(String roadName) {
		this.roadName = roadName;
	}

	public String getRoadName() {
		return roadName;
	}

	public void setNodeId(int nodeId) {
		this.nodeId = nodeId;
	}

	public int getNodeId() {
		return nodeId;
	}

}
