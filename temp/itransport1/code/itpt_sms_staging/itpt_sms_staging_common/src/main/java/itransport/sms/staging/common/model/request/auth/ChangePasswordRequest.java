package itransport.sms.staging.common.model.request.auth;

public class ChangePasswordRequest extends NormalRequest{
	private String newPassword;
	private String newPublicKey;

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public String getNewPublicKey() {
		return newPublicKey;
	}

	public void setNewPublicKey(String newPublicKey) {
		this.newPublicKey = newPublicKey;
	}

	@Override
	public String toString() {
		return "ChangePasswordRequest [newPassword=" + newPassword + ", newPublicKey=" + newPublicKey + ", username="
				+ username + ", password=" + password + ", time=" + time + "]";
	}

}
