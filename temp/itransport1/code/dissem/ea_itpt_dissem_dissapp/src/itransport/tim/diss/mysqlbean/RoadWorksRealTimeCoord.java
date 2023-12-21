package itransport.tim.diss.mysqlbean;

import itransport.structroadworkrealcoord;

public class RoadWorksRealTimeCoord {
	private String id;

	private String event_log_sheet;

	private String seq;

	private String xcoord;

	private String ycoord;

	private String length;

	public RoadWorksRealTimeCoord() {
		super();
	}

	public RoadWorksRealTimeCoord(String id, String event_log_sheet,
			String seq, String xcoord, String ycoord, String length) {
		super();
		this.id = id;
		this.event_log_sheet = event_log_sheet;
		this.seq = seq;
		this.xcoord = xcoord;
		this.ycoord = ycoord;
		this.setLength(length);
	}

	public RoadWorksRealTimeCoord(structroadworkrealcoord CORBA_RWRTCoord) {
		this(
				CORBA_RWRTCoord.id, 
				CORBA_RWRTCoord.event_log_sheet,
				CORBA_RWRTCoord.seq, 
				CORBA_RWRTCoord.xcoord,
				CORBA_RWRTCoord.ycoord, 
				CORBA_RWRTCoord.length);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getEvent_log_sheet() {
		return event_log_sheet;
	}

	public void setEvent_log_sheet(String event_log_sheet) {
		this.event_log_sheet = event_log_sheet;
	}

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
	}

	public String getXcoord() {
		return xcoord;
	}

	public void setXcoord(String xcoord) {
		this.xcoord = xcoord;
	}

	public String getYcoord() {
		return ycoord;
	}

	public void setYcoord(String ycoord) {
		this.ycoord = ycoord;
	}

	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((event_log_sheet == null) ? 0 : event_log_sheet.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RoadWorksRealTimeCoord other = (RoadWorksRealTimeCoord) obj;
		if (event_log_sheet == null) {
			if (other.event_log_sheet != null)
				return false;
		} else if (!event_log_sheet.equals(other.event_log_sheet))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}
}
