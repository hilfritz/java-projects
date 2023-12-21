package itransport.sms.staging.common.model.request.auth;

public class LoginRequest {
	public String username;
	public String encrytptedPassword;
	public long time;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEncrytptedPassword() {
		return encrytptedPassword;
	}

	public void setEncrytptedPassword(String encrytptedPassword) {
		this.encrytptedPassword = encrytptedPassword;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

	@Override
	public String toString() {
		return "LoginRequest [username=" + username + ", encrytptedPassword=" + encrytptedPassword + ", time=" + time
				+ "]";
	}
}
