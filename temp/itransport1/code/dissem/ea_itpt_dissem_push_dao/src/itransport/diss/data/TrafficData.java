package itransport.diss.data;

import java.sql.Timestamp;

public class TrafficData {

	private int			linkID;
	private String		speed;
	private String		volume;
	private Timestamp	date;

	public TrafficData() {
	}

	public TrafficData(Timestamp date, int linkID, String speed, String volume) {
		this.date = date;
		this.linkID = linkID;
		this.speed = speed;
		this.volume = volume;
	}

	public int getLinkID() {
		return this.linkID;
	}

	public void setLinkID(int linkID) {
		this.linkID = linkID;
	}

	public String getSpeed() {
		return this.speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getVolume() {
		return this.volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	public void setDate(Timestamp date) {
		this.date = date;
	}

	public Timestamp getDate() {
		return date;
	}

}