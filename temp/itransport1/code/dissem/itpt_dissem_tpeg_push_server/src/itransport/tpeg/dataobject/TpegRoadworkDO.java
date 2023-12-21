package itransport.tpeg.dataobject;

import java.io.Serializable;
import java.util.Date;

public class TpegRoadworkDO implements Serializable{
	private String	id;
	private String	roadName;
	private Date	startDate;
	private Date	endDate;

	public TpegRoadworkDO() {
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getRoadName() {
		return roadName;
	}

	public void setRoadName(String roadName) {
		this.roadName = roadName;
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

}
