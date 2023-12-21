package itransport.tmc.dataobject;

import java.io.Serializable;
import java.util.Date;

public class TmcTrafficSpeedStartEndPointDO implements Serializable{
	private int		startPoint;
	private int		endPoint;
	private Date	lastUpdate;

	public TmcTrafficSpeedStartEndPointDO() {
	}

	public int getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(int startPoint) {
		this.startPoint = startPoint;
	}

	public int getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(int endPoint) {
		this.endPoint = endPoint;
	}

	public Date getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(Date lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if (!(obj instanceof TmcTrafficSpeedStartEndPointDO)) {
			return false;
		}

		TmcTrafficSpeedStartEndPointDO that = (TmcTrafficSpeedStartEndPointDO) obj;
		return that.startPoint == this.startPoint && that.endPoint == this.endPoint;
	}

	@Override
	public int hashCode() {
		return ("" + startPoint + endPoint).hashCode();
	}

	@Override
	public String toString() {
		return "startPoint=" + startPoint + ", endPoint=" + endPoint;
	}

}
