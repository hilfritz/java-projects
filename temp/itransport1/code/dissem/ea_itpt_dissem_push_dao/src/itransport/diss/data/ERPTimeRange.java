package itransport.diss.data;

import java.sql.Time;

public class ERPTimeRange {
	private Time		startTime;
	private Time		endTime;
	private ERPZone[]	erpZones;

	public ERPTimeRange() {
	}

	public ERPTimeRange(Time startTime, Time endTime) {
		this.startTime = startTime;
		this.endTime = endTime;
	}

	public String getStartTime() {
		return startTime.toString().substring(0, 5);
	}

	public void setStartTime(Time startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime.toString().substring(0, 5);
	}

	public void setEndTime(Time endTime) {
		this.endTime = endTime;
	}

	public ERPZone[] getErpZones() {
		return erpZones;
	}

	public void setErpZones(ERPZone[] erpZones) {
		this.erpZones = erpZones;
	}

}
