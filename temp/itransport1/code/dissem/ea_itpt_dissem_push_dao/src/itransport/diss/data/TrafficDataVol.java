package itransport.diss.data;

public class TrafficDataVol {
	private int		linkID;
	private String	volume;

	public TrafficDataVol() {
	}

	public TrafficDataVol(int linkID, String volume) {
		this.linkID = linkID;
		this.volume = volume;
	}

	public void setLinkID(int linkID) {
		this.linkID = linkID;
	}

	public int getLinkID() {
		return linkID;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	public String getVolume() {
		return volume;
	}

}
