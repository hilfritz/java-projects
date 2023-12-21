package itransport.sms.staging.common.model.data;

import java.sql.Timestamp;

public class SMSSending {
	private String SMS_ID;
	private int User_ID;
	private Timestamp Received_Time;
	private String Phone_Number;
	private String SMS_Content;
	private String Status;
	private Timestamp Sent_Time;
	private String Received_Status;

	public String getSMS_ID() {
		return SMS_ID;
	}

	public void setSMS_ID(String sMS_ID) {
		SMS_ID = sMS_ID;
	}

	public int getUser_ID() {
		return User_ID;
	}

	public void setUser_ID(int user_ID) {
		User_ID = user_ID;
	}

	public Timestamp getReceived_Time() {
		return Received_Time;
	}

	public void setReceived_Time(Timestamp received_Time) {
		Received_Time = received_Time;
	}

	public String getPhone_Number() {
		return Phone_Number;
	}

	public void setPhone_Number(String phone_Number) {
		Phone_Number = phone_Number;
	}

	public String getSMS_Content() {
		return SMS_Content;
	}

	public void setSMS_Content(String sMS_Content) {
		SMS_Content = sMS_Content;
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

	public String getReceived_Status() {
		return Received_Status;
	}

	public void setReceived_Status(String received_Status) {
		Received_Status = received_Status;
	}

	@Override
	public String toString() {
		return "SMSSending [SMS_ID=" + SMS_ID + ", User_ID=" + User_ID + ", Received_Time=" + Received_Time
				+ ", Phone_Numbers=" + Phone_Number + ", SMS_Content=" + SMS_Content + ", Status=" + Status
				+ ", Sent_Time=" + Sent_Time + ", Received_Status=" + Received_Status + "]";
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
		SMSSending other = (SMSSending) obj;
		if (SMS_ID == null) {
			if (other.SMS_ID != null)
				return false;
		} else if (!SMS_ID.equals(other.SMS_ID))
			return false;
		return true;
	}
}
