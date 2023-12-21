package itransport.diss.data;

public class Pgs {
	private String	timestamp;
	private String	areaId;
	private int	cmsId;
	private String	development;
	private int	lots;

	public Pgs() {
	}

	public Pgs(String areaId, int cmsId, String development, int lots, String timestamp) {
		this.areaId = areaId;
		this.cmsId = cmsId;
		this.development = development;
		this.lots = lots;
		this.timestamp = timestamp;
	}

	public String getAreaId() {
		return areaId;
	}

	public void setAreaId(String areaId) {
		this.areaId = areaId;
	}

	public int getCmsId() {
		return cmsId;
	}

	public void setCmsId(int cmsId) {
		this.cmsId = cmsId;
	}

	public String getDevelopment() {
		return development;
	}

	public void setDevelopment(String development) {
		this.development = development;
	}

	public int getLots() {
		return lots;
	}

	public void setLots(int lots) {
		this.lots = lots;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public String getTimestamp() {
		return timestamp;
	}

}
