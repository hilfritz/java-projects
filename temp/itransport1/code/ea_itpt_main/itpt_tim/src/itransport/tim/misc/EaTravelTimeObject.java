package itransport.tim.misc;

public class EaTravelTimeObject {

	public EaTravelTimeObject(int odId, String originName, String destinationName, int originLinkId,
			int destinationLinkId) {
		super();
		this.originName = originName;
		this.destinationName = destinationName;
		this.odId = odId;
		this.originLinkId = originLinkId;
		this.destinationLinkId = destinationLinkId;
	}

	private String originName = "";
	private String destinationName = "";
	private int odId = -1;
	private int originLinkId = -1;
	private int destinationLinkId = -1;

	public String getOriginName() {
		return originName;
	}

	public String getDestinationName() {
		return destinationName;
	}

	public int getOdId() {
		return odId;
	}

	public int getOriginLinkId() {
		return originLinkId;
	}

	public int getDestinationLinkId() {
		return destinationLinkId;
	}

	public void setOriginName(String originName) {
		this.originName = originName;
	}

	public void setDestinationName(String destinationName) {
		this.destinationName = destinationName;
	}

	public void setOdId(int odId) {
		this.odId = odId;
	}

	public void setOriginLinkId(int originLinkId) {
		this.originLinkId = originLinkId;
	}

	public void setDestinationLinkId(int destinationLinkId) {
		this.destinationLinkId = destinationLinkId;
	}
}
