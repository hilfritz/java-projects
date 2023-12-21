package itransport.tmc.dataobject;

import java.io.Serializable;
import java.util.Date;

public class TmcIncidentDO implements Serializable{
	private int		irId;
	private int		type;
	private Date	startDate;
	private Date	endDate;
	private int		direction;
	private int		subType;
	private int		startLinkId;
	private int		endLinkId;
	private int		locType;
	private String	laneBlockage;
	private boolean	tmcEnded;
	private int		numOfVeh;

	public TmcIncidentDO() {
	}

	public int getIrId() {
		return irId;
	}

	public void setIrId(int irId) {
		this.irId = irId;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}

	public int getSubType() {
		return subType;
	}

	public void setSubType(int subType) {
		this.subType = subType;
	}

	public int getStartLinkId() {
		return startLinkId;
	}

	public void setStartLinkId(int startLinkId) {
		this.startLinkId = startLinkId;
	}

	public int getEndLinkId() {
		return endLinkId;
	}

	public void setEndLinkId(int endLinkId) {
		this.endLinkId = endLinkId;
	}

	public void setLocType(int locType) {
		this.locType = locType;
	}

	public int getLocType() {
		return locType;
	}

	public void setLaneBlockage(String laneBlockage) {
		this.laneBlockage = laneBlockage;
	}

	public String getLaneBlockage() {
		return laneBlockage;
	}

	public boolean isTmcEnded() {
		return tmcEnded;
	}

	public void setTmcEnded(boolean tmcEnded) {
		this.tmcEnded = tmcEnded;
	}

	public void setNumOfVeh(int numOfVeh) {
		this.numOfVeh = numOfVeh;
	}

	public int getNumOfVeh() {
		return numOfVeh;
	}

}
