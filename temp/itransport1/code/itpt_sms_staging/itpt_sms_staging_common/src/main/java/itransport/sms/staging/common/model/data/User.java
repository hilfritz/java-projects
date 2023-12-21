package itransport.sms.staging.common.model.data;

import java.sql.Timestamp;

public class User {
	private int User_ID;
	private int Profile_ID;
	private String User_Name;
	private String Password;
	private String PublicKey;
	private Timestamp Creation_Time;
	private Timestamp Last_Password_Changed_Time;
	private Timestamp Last_Login_Time;
	private boolean Blocked;
	private int Failed_Auth_Count;
	private String Receiving_IP;

	public int getUser_ID() {
		return User_ID;
	}

	public void setUser_ID(int user_ID) {
		User_ID = user_ID;
	}

	public int getProfile_ID() {
		return Profile_ID;
	}

	public void setProfile_ID(int profile_ID) {
		Profile_ID = profile_ID;
	}

	public String getUser_Name() {
		return User_Name;
	}

	public void setUser_Name(String user_Name) {
		User_Name = user_Name;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getPublicKey() {
		return PublicKey;
	}

	public void setPublicKey(String publicKey) {
		PublicKey = publicKey;
	}

	public Timestamp getCreation_Time() {
		return Creation_Time;
	}

	public void setCreation_Time(Timestamp creation_Time) {
		Creation_Time = creation_Time;
	}

	public Timestamp getLast_Password_Changed_Time() {
		return Last_Password_Changed_Time;
	}

	public void setLast_Password_Changed_Time(Timestamp last_Password_Changed_Time) {
		Last_Password_Changed_Time = last_Password_Changed_Time;
	}

	public Timestamp getLast_Login_Time() {
		return Last_Login_Time;
	}

	public void setLast_Login_Time(Timestamp last_Login_Time) {
		Last_Login_Time = last_Login_Time;
	}

	public boolean isBlocked() {
		return Blocked;
	}

	public void setBlocked(boolean blocked) {
		Blocked = blocked;
	}

	public int getFailed_Auth_Count() {
		return Failed_Auth_Count;
	}

	public void setFailed_Auth_Count(int failed_Auth_Count) {
		Failed_Auth_Count = failed_Auth_Count;
	}

	public String getReceiving_IP() {
		return Receiving_IP;
	}

	public void setReceiving_IP(String receiving_IP) {
		Receiving_IP = receiving_IP;
	}



	@Override
	public String toString() {
		return "User [User_ID=" + User_ID + ", Profile_ID=" + Profile_ID + ", User_Name=" + User_Name + ", Password="
				+ Password + ", PublicKey=" + PublicKey + ", Creation_Time=" + Creation_Time
				+ ", Last_Password_Changed_Time=" + Last_Password_Changed_Time + ", Last_Login_Time=" + Last_Login_Time
				+ ", Blocked=" + Blocked + ", Failed_Auth_Count=" + Failed_Auth_Count + ", Receiving_IP=" + Receiving_IP
				+ "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + User_ID;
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
		User other = (User) obj;
		if (User_ID != other.User_ID)
			return false;
		return true;
	}

}
