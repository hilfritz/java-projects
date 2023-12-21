package itpt.dissem.pub.client.data;

public class CCTVData {
	private String cctvID;
	private String cctvName;
	private double cctvX;
	private double cctvY;
	private double cctvITPTX;
	private double cctvITPTY;
	private double cctvLat;
	private double cctvLon;
	private double dist;
	private String cctvURL;
	private String cctvDate;
	
	public CCTVData() {
		
	}
	
	public CCTVData(String cctvID, String cctvName, float cctvX, float cctvY,
			float cctvITPTX, float cctvITPTY, float cctvLat, float cctvLon,
			String cctvURL, String cctvDate) {
		super();
		this.cctvID = cctvID;
		this.cctvName = cctvName;
		this.cctvX = cctvX;
		this.cctvY = cctvY;
		this.cctvITPTX = cctvITPTX;
		this.cctvITPTY = cctvITPTY;
		this.cctvLat = cctvLat;
		this.cctvLon = cctvLon;
		this.cctvURL = cctvURL;
		this.cctvDate = cctvDate;
	}

	public String getCctvID() {
		return cctvID;
	}

	public void setCctvID(String cctvID) {
		this.cctvID = cctvID;
	}

	public String getCctvName() {
		return cctvName;
	}

	public void setCctvName(String cctvName) {
		this.cctvName = cctvName;
	}

	public double getCctvX() {
		return cctvX;
	}

	public void setCctvX(double cctvX) {
		this.cctvX = cctvX;
	}

	public double getCctvY() {
		return cctvY;
	}

	public void setCctvY(double cctvY) {
		this.cctvY = cctvY;
	}

	public double getCctvITPTX() {
		return cctvITPTX;
	}

	public void setCctvITPTX(double cctvITPTX) {
		this.cctvITPTX = cctvITPTX;
	}

	public double getCctvITPTY() {
		return cctvITPTY;
	}

	public void setCctvITPTY(double cctvITPTY) {
		this.cctvITPTY = cctvITPTY;
	}

	public double getCctvLat() {
		return cctvLat;
	}

	public void setCctvLat(double cctvLat) {
		this.cctvLat = cctvLat;
	}

	public double getCctvLon() {
		return cctvLon;
	}

	public void setCctvLon(double cctvLon) {
		this.cctvLon = cctvLon;
	}

	public double getDist() {
		return dist;
	}

	public void setDist(double dist) {
		this.dist = dist;
	}

	public String getCctvURL() {
		return cctvURL;
	}

	public void setCctvURL(String cctvURL) {
		this.cctvURL = cctvURL;
	}

	public String getCctvDate() {
		return cctvDate;
	}

	public void setCctvDate(String cctvDate) {
		this.cctvDate = cctvDate;
	}
	
}
