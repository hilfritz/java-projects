package itransport.oim.oie.alert;

public class Traffic_Alert_SnapShot_Item {
	public String userID;
	String alertID;
	boolean isReturned;

	public Traffic_Alert_SnapShot_Item(String userID, String alertID) {
		this.userID = userID;
		this.alertID = alertID;
		isReturned = false;
	}

	public String getAlertID() {
		return alertID;
	}

	public void setAlertID(String alertID) {
		this.alertID = alertID;
	}

	public boolean isReturned() {
		return isReturned;
	}

	public void setReturned(boolean isReturned) {
		this.isReturned = isReturned;
	}

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	@Override
	public String toString() {
		return "userID = " + userID + ", alertID = " + alertID + ", isReturned = " + isReturned;

	}

}
