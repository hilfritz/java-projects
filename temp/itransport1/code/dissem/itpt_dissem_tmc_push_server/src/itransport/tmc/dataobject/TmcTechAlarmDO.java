package itransport.tmc.dataobject;

import java.io.Serializable;
import java.util.Date;

public class TmcTechAlarmDO implements Serializable{
	private String	alarmId;
	private int		nodeId;
	private String	junctionName;
	private Date	startTime;
	private Date	endTime;
	private int		type;
	private String	message;
	private boolean	tmcEnded;
	private boolean	tmcSent;

	public TmcTechAlarmDO() {
	}

	public String getAlarmId() {
		return alarmId;
	}

	public void setAlarmId(String alarmId) {
		this.alarmId = alarmId;
	}

	public void setNodeId(int nodeId) {
		this.nodeId = nodeId;
	}

	public int getNodeId() {
		return nodeId;
	}

	public String getJunctionName() {
		return junctionName;
	}

	public void setJunctionName(String junctionName) {
		this.junctionName = junctionName;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public void setTmcEnded(boolean tmcEnded) {
		this.tmcEnded = tmcEnded;
	}

	public boolean isTmcEnded() {
		return tmcEnded;
	}

	public void setTmcSent(boolean tmcSent) {
		this.tmcSent = tmcSent;
	}

	public boolean isTmcSent() {
		return tmcSent;
	}

}
