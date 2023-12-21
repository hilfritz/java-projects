package itransport.sms.staging.common.model.response;

import java.util.List;

import itransport.sms.staging.common.model.data.User;

public class UserDetailResponse extends GeneralResponse{
	private List<User> user;

	public List<User> getUser() {
		return user;
	}

	public void setUser(List<User> user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "UserDetailResponse [user=" + user + ", serverTime=" + serverTime + ", result=" + result + ", remark="
				+ remark + "]";
	}

}
