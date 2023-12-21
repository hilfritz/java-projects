package itransport.sms.staging.common.model.request.auth;

public class UpdateAccountRequest extends NormalRequest{
	public String requester;
	public String userIP;
	public int userProfileID;
	
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getUserIP() {
		return userIP;
	}

	public void setUserIP(String userIP) {
		this.userIP = userIP;
	}

	public int getUserProfileID() {
		return userProfileID;
	}

	public void setUserProfileID(int userProfileID) {
		this.userProfileID = userProfileID;
	}

	@Override
	public String toString() {
		return "UpdateAccountRequest [requester=" + requester + ", userIP=" + userIP + ", userProfileID="
				+ userProfileID + ", username=" + username + ", password=" + password + ", time=" + time + "]";
	}
}
