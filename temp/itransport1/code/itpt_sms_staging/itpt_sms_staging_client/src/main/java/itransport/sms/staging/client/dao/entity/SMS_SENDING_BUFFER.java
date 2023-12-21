package itransport.sms.staging.client.dao.entity;

public class SMS_SENDING_BUFFER {
	private String SMS_ID;
	private String PHONE_NUMBER;
	private String CONTENT;
	private String STATUS;
	private String USER_NAME;
	private long REQUEST_TIME;
	private long FORWARD_TIME;
	private long SENT_TIME;
	private String GATEWAY_INFO;

	public String getSMS_ID() {
		return SMS_ID;
	}

	public void setSMS_ID(String sMS_ID) {
		SMS_ID = sMS_ID;
	}

	public String getPHONE_NUMBER() {
		return PHONE_NUMBER;
	}

	public void setPHONE_NUMBER(String pHONE_NUMBER) {
		PHONE_NUMBER = pHONE_NUMBER;
	}

	public String getCONTENT() {
		return CONTENT;
	}

	public void setCONTENT(String cONTENT) {
		CONTENT = cONTENT;
	}

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public long getREQUEST_TIME() {
		return REQUEST_TIME;
	}

	public void setREQUEST_TIME(long rEQUEST_TIME) {
		REQUEST_TIME = rEQUEST_TIME;
	}

	public long getFORWARD_TIME() {
		return FORWARD_TIME;
	}

	public void setFORWARD_TIME(long fORWARD_TIME) {
		FORWARD_TIME = fORWARD_TIME;
	}

	public long getSENT_TIME() {
		return SENT_TIME;
	}

	public void setSENT_TIME(long sENT_TIME) {
		SENT_TIME = sENT_TIME;
	}

	public String getGATEWAY_INFO() {
		return GATEWAY_INFO;
	}

	public void setGATEWAY_INFO(String gATEWAY_INFO) {
		GATEWAY_INFO = gATEWAY_INFO;
	}

	@Override
	public String toString() {
		return "SMS_SENDING_BUFFER [SMS_ID=" + SMS_ID + ", PHONE_NUMBER=" + PHONE_NUMBER + ", CONTENT=" + CONTENT
				+ ", STATUS=" + STATUS + ", USER_NAME=" + USER_NAME + ", REQUEST_TIME=" + REQUEST_TIME
				+ ", FORWARD_TIME=" + FORWARD_TIME + ", SENT_TIME=" + SENT_TIME + ", GATEWAY_INFO=" + GATEWAY_INFO
				+ "]";
	}

	@Override
	public int hashCode() {
//		final int prime = 31;
//		int result = 1;
//		result = prime * result + (int) (SMS_ID ^ (SMS_ID >>> 32));
//		return result;
		return SMS_ID.hashCode(); 
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SMS_SENDING_BUFFER other = (SMS_SENDING_BUFFER) obj;
		if (SMS_ID != other.SMS_ID)
			return false;
		return true;
	}
}
