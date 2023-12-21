package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;

public class PGS {
	private int cmsId;
	private String areaName;
	private String cpName;
	private int capacity;
	private int availability;
	private Timestamp lastUpdate;

	public PGS(int cmsId, String areaName, String cpName, int capacity, int availability, Timestamp lastUpdate) {
		this.cmsId = cmsId;
		this.areaName = areaName;
		this.cpName = cpName;
		this.capacity = capacity;
		this.availability = availability;
		this.lastUpdate = lastUpdate;
	}

	public int getCmsId() {
		return cmsId;
	}

	public String getAreaName() {
		return areaName;
	}

	public String getCpName() {
		return cpName;
	}

	public int getCapacity() {
		return capacity;
	}

	public int getAvailability() {
		return availability;
	}
	
	public Timestamp getLastUpdate() {
		return lastUpdate;
	}	
}
