package itransport.sms.staging.common.model.data;

public class UserProfile {
	private int Profile_ID;
	private String Profile_Name;
	private boolean Admin_Right;
	private boolean SMS_Send_Right;
	private boolean SMS_Receive_Right;
	private int Password_Expiry_Days;
	private int Max_Inactive_Days;

	public int getProfile_ID() {
		return Profile_ID;
	}

	public void setProfile_ID(int profile_ID) {
		Profile_ID = profile_ID;
	}

	public String getProfile_Name() {
		return Profile_Name;
	}

	public void setProfile_Name(String profile_Name) {
		Profile_Name = profile_Name;
	}

	public boolean isAdmin_Right() {
		return Admin_Right;
	}

	public void setAdmin_Right(boolean admin_Right) {
		Admin_Right = admin_Right;
	}

	public boolean isSMS_Send_Right() {
		return SMS_Send_Right;
	}

	public void setSMS_Send_Right(boolean sMS_Send_Right) {
		SMS_Send_Right = sMS_Send_Right;
	}

	public boolean isSMS_Receive_Right() {
		return SMS_Receive_Right;
	}

	public void setSMS_Receive_Right(boolean sMS_Receive_Right) {
		SMS_Receive_Right = sMS_Receive_Right;
	}

	public int getPassword_Expiry_Days() {
		return Password_Expiry_Days;
	}

	public void setPassword_Expiry_Days(int password_Expiry_Days) {
		Password_Expiry_Days = password_Expiry_Days;
	}

	public int getMax_Inactive_Days() {
		return Max_Inactive_Days;
	}

	public void setMax_Inactive_Days(int max_Inactive_Days) {
		Max_Inactive_Days = max_Inactive_Days;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Profile_ID;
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
		UserProfile other = (UserProfile) obj;
		if (Profile_ID != other.Profile_ID)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "UserProfile [Profile_ID=" + Profile_ID + ", Profile_Name=" + Profile_Name + ", Admin_Right="
				+ Admin_Right + ", SMS_Send_Right=" + SMS_Send_Right + ", SMS_Receive_Right=" + SMS_Receive_Right
				+ ", Password_Expiry_Days=" + Password_Expiry_Days + ", Max_Inactive_Days=" + Max_Inactive_Days + "]";
	}

}
