package itransport.sms.staging.common.model.response;

public class SMSSendingResponse extends GeneralResponse {
	private long sendTime;

	public long getSendTime() {
		return sendTime;
	}

	public void setSendTime(long sendTime) {
		this.sendTime = sendTime;
	}

	@Override
	public String toString() {
		return "SMSSendingResponse [sendTime=" + sendTime + ", serverTime=" + serverTime + ", result=" + result
				+ ", remark=" + remark + "]";
	}
}
