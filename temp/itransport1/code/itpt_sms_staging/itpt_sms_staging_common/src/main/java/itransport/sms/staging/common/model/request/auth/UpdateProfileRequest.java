package itransport.sms.staging.common.model.request.auth;

public class UpdateProfileRequest extends NormalRequest {
	public String requester;
	public int newProfileID;
	public String newIP;
	
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public int getNewProfileID() {
		return newProfileID;
	}

	public void setNewProfileID(int newProfileID) {
		this.newProfileID = newProfileID;
	}

	public String getNewIP() {
		return newIP;
	}

	public void setNewIP(String newIP) {
		this.newIP = newIP;
	}

	@Override
	public String toString() {
		return "UpdateProfileRequest [requester=" + requester + ", newProfileID=" + newProfileID + ", newIP=" + newIP
				+ ", username=" + username + ", password=" + password + ", time=" + time + "]";
	}
}
