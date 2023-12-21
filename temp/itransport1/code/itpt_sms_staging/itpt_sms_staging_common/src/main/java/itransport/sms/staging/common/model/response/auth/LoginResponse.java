package itransport.sms.staging.common.model.response.auth;

public class LoginResponse {
	private String status;
	private String remark;
	private long time;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

	@Override
	public String toString() {
		return "LoginResponse [status=" + status + ", remark=" + remark + ", time=" + time + "]";
	}
}
