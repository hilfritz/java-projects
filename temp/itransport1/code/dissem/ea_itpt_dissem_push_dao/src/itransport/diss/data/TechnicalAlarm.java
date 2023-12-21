package itransport.diss.data;

import java.sql.Timestamp;

public class TechnicalAlarm {

	private String					alarmID;
	private int						nodeID;
	private Timestamp				startDate;
	private Timestamp				endDate;
	private int						type;
	private String					msg;
	private String					junctionName;
	private double					xCoor;
	private double					yCoor;
	private static final Timestamp	ZERO_TIMESTAMP	= new Timestamp(0L);

	public TechnicalAlarm() {
	}

	public TechnicalAlarm(	String alarmID,
							int nodeID,
							Timestamp startDate,
							Timestamp endDate,
							int type,
							String msg,
							String junctionName,
							double xCoor,
							double yCoor) {
		this.alarmID = alarmID;
		this.nodeID = nodeID;
		this.startDate = startDate;
		this.endDate = endDate;
		this.type = type;
		this.msg = msg;

		this.junctionName = junctionName;
		this.xCoor = xCoor;
		this.yCoor = yCoor;
	}

	public String getAlarmID() {
		return alarmID;
	}

	public void setAlarmID(String alarmID) {
		this.alarmID = alarmID;
	}

	public int getNodeID() {
		return nodeID;
	}

	public void setNodeID(int nodeID) {
		this.nodeID = nodeID;
	}

	public String getStartDate() {
		if (startDate == null || startDate.equals(ZERO_TIMESTAMP))
			return "";
		else
			return startDate.toString();
	}

	public void setStartDate(Timestamp startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		if (endDate == null || endDate.equals(ZERO_TIMESTAMP))
			return "";
		else
			return endDate.toString();
	}

	public void setEndDate(Timestamp endDate) {
		this.endDate = endDate;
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

	public String getJunctionName() {
		return junctionName;
	}

	public void setJunctionName(String junctionName) {
		this.junctionName = junctionName;
	}

	public double getxCoor() {
		return xCoor;
	}

	public void setxCoor(double xCoor) {
		this.xCoor = xCoor;
	}

	public double getyCoor() {
		return yCoor;
	}

	public void setyCoor(double yCoor) {
		this.yCoor = yCoor;
	}

}