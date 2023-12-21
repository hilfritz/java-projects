package itransport.sms.staging.common.model.request.auth;

public class NormalRequest {
	public String username;
	public String password;
	public long time;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

	@Override
	public String toString() {
		return "NormalRequest [username=" + username + ", password=" + password + ", time=" + time + "]";
	}
}
