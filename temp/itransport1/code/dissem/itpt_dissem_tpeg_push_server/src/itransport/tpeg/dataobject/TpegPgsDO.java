package itransport.tpeg.dataobject;

import java.io.Serializable;
import java.util.Date;

public class TpegPgsDO implements Serializable{
	private int		cmsId;
	private int		capacity;
	private int		availability;
	private Date	lastUpdate;

	public TpegPgsDO() {
	}

	public int getCmsId() {
		return cmsId;
	}

	public void setCmsId(int cmsId) {
		this.cmsId = cmsId;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public int getAvailability() {
		return availability;
	}

	public void setAvailability(int availability) {
		this.availability = availability;
	}

	public Date getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(Date lastUpdate) {
		this.lastUpdate = lastUpdate;
	}
}
