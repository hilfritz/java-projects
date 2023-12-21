package itransport.tem.common;

public class LinkTrafficData {

	public int incState;
	private int linkId;
	private float speed;
	private int volume;
	private float occup;
	private int degSat;
	private long detTime;

	public LinkTrafficData() {
		this.linkId = 0;
		this.speed = -1F;
		this.volume = -1;
		this.occup = -1F;
		this.degSat = -1;
		this.detTime = -1L;
	}

	public LinkTrafficData(int newLinkID, float newSpeed, int newVolume, float newOcc, int newDS) {
		this.linkId = newLinkID;
		this.speed = newSpeed;
		this.volume = newVolume;
		this.occup = newOcc;
		this.degSat = newDS;
		this.detTime = -1L;
	}

	public LinkTrafficData(int newLinkID, float newSpeed, int newVolume, float newOcc) {
		this.linkId = newLinkID;
		this.speed = newSpeed;
		this.volume = newVolume;
		this.occup = newOcc;
		this.degSat = -1;
		this.detTime = -1L;
	}

	public LinkTrafficData(LinkTrafficData newLinkTrafficData) {
		this.linkId = newLinkTrafficData.linkId;
		this.speed = newLinkTrafficData.speed;
		this.volume = newLinkTrafficData.volume;
		this.occup = newLinkTrafficData.occup;
		this.degSat = newLinkTrafficData.degSat;
	}

	public int getLinkID() {
		return this.linkId;
	}

	public float getSpeed() {
		return this.speed;
	}

	public int getVolume() {
		return this.volume;
	}

	public float getOccupancy() {
		return this.occup;
	}

	public int getDegreeOfSaturation() {
		return this.degSat;
	}

	public long getTime() {
		return this.detTime;
	}

	public void setLinkID(int newLinkID) {
		this.linkId = newLinkID;
	}

	public void setSpeed(float newSpeed) {
		this.speed = newSpeed;
	}

	public void setVolume(int newVolume) {
		this.volume = newVolume;
	}

	public void setOccupancy(float newOccupancy) {
		this.occup = newOccupancy;
	}

	public void setDegreeOfSaturation(int newDegreeOfSaturation) {
		this.degSat = newDegreeOfSaturation;
	}

	public void setTime(long newTime) {
		this.detTime = newTime;
	}

}