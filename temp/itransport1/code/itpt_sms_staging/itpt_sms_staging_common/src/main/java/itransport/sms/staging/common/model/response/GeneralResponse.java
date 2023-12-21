package itransport.sms.staging.common.model.response;

public class GeneralResponse {
	protected long serverTime;
	protected String result;
	protected String remark;

	public long getServerTime() {
		return serverTime;
	}

	public void setServerTime(long serverTime) {
		this.serverTime = serverTime;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	public String toString() {
		return "GeneralResponse [serverTime=" + serverTime + ", result=" + result + ", remark=" + remark + "]";
	}
}
