package itransport.sms.staging.common.model.data;

import java.sql.Timestamp;

public class SMSReceiving {
	private String SMS_ID;
	private String Received_ID;
	private Timestamp Received_Time;
	private String From_Number;
	private String SMS_Content;
	private String To_User_ID;
	private String Status;
	private Timestamp Sent_Time;

	public String getSMS_ID() {
		return SMS_ID;
	}

	public void setSMS_ID(String sMS_ID) {
		SMS_ID = sMS_ID;
	}

	public String getReceived_ID() {
		return Received_ID;
	}

	public void setReceived_ID(String sMS_ID) {
		Received_ID = sMS_ID;
	}

	public Timestamp getReceived_Time() {
		return Received_Time;
	}

	public void setReceived_Time(Timestamp received_Time) {
		Received_Time = received_Time;
	}

	public String getFrom_Number() {
		return From_Number;
	}

	public void setFrom_Number(String from_Number) {
		From_Number = from_Number;
	}

	public String getSMS_Content() {
		return SMS_Content;
	}

	public void setSMS_Content(String sMS_Content) {
		SMS_Content = sMS_Content;
	}

	public String getTo_User_ID() {
		return To_User_ID;
	}

	public void setTo_User_ID(String to_User_ID) {
		To_User_ID = to_User_ID;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public Timestamp getSent_Time() {
		return Sent_Time;
	}

	public void setSent_Time(Timestamp sent_Time) {
		Sent_Time = sent_Time;
	}

	@Override
	public String toString() {
		return "SMSReceiving [SMS_ID=" + SMS_ID + ", Received_ID=" + Received_ID + ", Received_Time=" + Received_Time
				+ ", From_Number=" + From_Number + ", SMS_Content=" + SMS_Content + ", To_User_ID=" + To_User_ID
				+ ", Status=" + Status + ", Sent_Time=" + Sent_Time + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((SMS_ID == null) ? 0 : SMS_ID.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SMSReceiving other = (SMSReceiving) obj;
		if (SMS_ID == null) {
			if (other.SMS_ID != null)
				return false;
		} else if (!SMS_ID.equals(other.SMS_ID))
			return false;
		return true;
	}
}
