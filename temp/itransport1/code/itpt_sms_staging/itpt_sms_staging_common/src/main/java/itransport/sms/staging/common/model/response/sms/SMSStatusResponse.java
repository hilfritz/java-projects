package itransport.sms.staging.common.model.response.sms;

public class SMSStatusResponse {
	private String status;
	private String sendTime;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSendTime() {
		return sendTime;
	}

	public void setSendTime(String sendTime) {
		this.sendTime = sendTime;
	}

	@Override
	public String toString() {
		return "SendSMSResponse [status=" + status + ", sendTime=" + sendTime + "]";
	}
}
