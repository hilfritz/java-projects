package itransport.tpeg.dataobject;

public class TpegCoordinates {
	private String	latitude	= null;
	private String	longitude	= null;
	private String	name		= null;

	public TpegCoordinates() {
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}
