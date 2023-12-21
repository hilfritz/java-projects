package itransport.diss.data;

public class TrafficDataSpdBand {
	private int	linkID;
	private int	band;

	public TrafficDataSpdBand() {
	}

	public TrafficDataSpdBand(int linkID, int band) {
		this.linkID = linkID;
		this.setBand(band);
	}

	public int getLinkID() {
		return linkID;
	}

	public void setLinkID(int linkID) {
		this.linkID = linkID;
	}

	public void setBand(int band) {
		this.band = band;
	}

	public int getBand() {
		return band;
	}

}
