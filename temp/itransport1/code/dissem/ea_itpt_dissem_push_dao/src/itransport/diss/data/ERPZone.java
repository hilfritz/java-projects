package itransport.diss.data;

public class ERPZone {
	private String	zoneID;
	private float	chargeAmt;

	public ERPZone() {
	}

	public ERPZone(String zoneID, float chargeAmt) {
		this.zoneID = zoneID;
		this.chargeAmt = chargeAmt;
	}

	public String getZoneID() {
		return zoneID;
	}

	public void setZoneID(String zoneID) {
		this.zoneID = zoneID;
	}

	public float getChargeAmt() {
		return chargeAmt;
	}

	public void setChargeAmt(float chargeAmt) {
		this.chargeAmt = chargeAmt;
	}

}
