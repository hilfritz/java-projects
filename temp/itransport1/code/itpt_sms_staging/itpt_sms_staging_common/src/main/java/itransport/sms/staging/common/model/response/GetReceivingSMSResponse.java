package itransport.sms.staging.common.model.response;

import java.util.List;

import itransport.sms.staging.common.model.data.SMSReceiving;

public class GetReceivingSMSResponse extends GeneralResponse {
	private List<SMSReceiving> receivedSMS;

	public List<SMSReceiving> getReceivedSMS() {
		return receivedSMS;
	}

	public void setReceivedSMS(List<SMSReceiving> receivedSMS) {
		this.receivedSMS = receivedSMS;
	}

	@Override
	public String toString() {
		return "GetReceivingSMSResponse [receivedSMS=" + receivedSMS + ", serverTime=" + serverTime + ", result="
				+ result + ", remark=" + remark + "]";
	}
	
}
