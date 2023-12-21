package itransport.diss.data;

import java.sql.Timestamp;

public class TrafficDataTime {
	private Timestamp	date;

	public TrafficDataTime() {
	}

	public TrafficDataTime(Timestamp date) {
		this.date = date;
	}

	public void setDate(Timestamp date) {
		this.date = date;
	}

	public String getDate() {
		return date.toString();
	}

}
