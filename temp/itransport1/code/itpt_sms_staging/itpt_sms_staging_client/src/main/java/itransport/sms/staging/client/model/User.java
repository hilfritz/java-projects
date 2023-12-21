package itransport.sms.staging.client.model;

import java.util.Date;

public class User {
	private String username;
	private String userprofile;
	private Date lastlogin;
	private boolean adminrights;
	private boolean sendrights;
	private boolean receiverights;
	
	public User() {
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUserprofile() {
		return userprofile;
	}

	public void setUserprofile(String userprofile) {
		this.userprofile = userprofile;
	}

	public Date getLastlogin() {
		return lastlogin;
	}

	public void setLastlogin(Date lastlogin) {
		this.lastlogin = lastlogin;
	}

	public boolean isAdminrights() {
		return adminrights;
	}

	public void setAdminrights(boolean adminrights) {
		this.adminrights = adminrights;
	}

	public boolean isSendrights() {
		return sendrights;
	}

	public void setSendrights(boolean sendrights) {
		this.sendrights = sendrights;
	}

	public boolean isReceiverights() {
		return receiverights;
	}

	public void setReceiverights(boolean receiverights) {
		this.receiverights = receiverights;
	}
	
	
}
