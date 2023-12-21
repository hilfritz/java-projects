package itransport.tem.ime;

public class LinkTrafficData {
	public int incState;
	public int linkId;
	public float speed;
	public int volume;
	public float occup;
	public int degSat;
	public long detTime;

	public LinkTrafficData(int newLinkID, float newSpeed, int newVolume, float newOcc) {
		this.linkId = newLinkID;
		this.speed = newSpeed;
		this.volume = newVolume;
		this.occup = newOcc;
		this.degSat = -1;
		this.detTime = -1L;
	}

	public int getIncState() {
		return this.incState;
	}

	public int getLinkId() {
		return this.linkId;
	}

	public float getSpeed() {
		return this.speed;
	}

	public float getOccup() {
		return this.occup;
	}

	public int getDs() {
		return this.degSat;
	}

	public void setIncState(int incState) {
		this.incState = incState;
	}

	public void setLinkId(int linkId) {
		this.linkId = linkId;
	}

	public void setSpeed(float speed) {
		this.speed = speed;
	}

	public void setVolume(int volume) {
		this.volume = volume;
	}

	public void setOccup(float occup) {
		this.occup = occup;
	}

	public void setDs(int newDs) {
		this.degSat = newDs;
	}

	public void setTime(long time) {
		this.detTime = time;
	}

}
