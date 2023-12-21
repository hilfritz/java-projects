package itransport.diss.data;

public class TrafficDataSpd {
	private int		linkID;
	private String	speed;

	public TrafficDataSpd() {
	}

	public TrafficDataSpd(int linkID, String speed) {
		this.linkID = linkID;
		this.speed = speed;
	}

	public int getLinkID() {
		return linkID;
	}

	public void setLinkID(int linkID) {
		this.linkID = linkID;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

}
