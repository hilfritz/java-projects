package itransport.tpeg.dataobject;

import java.io.Serializable;
import java.util.Date;

public class TpegTrafficSpeedDO implements Serializable{
	private int		linkId;
	private int		speed;
	private int		type;
	private Date	lastUpdate;

	public TpegTrafficSpeedDO() {
	}

	public int getLinkId() {
		return linkId;
	}

	public void setLinkId(int linkId) {
		this.linkId = linkId;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public Date getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(Date lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

}
