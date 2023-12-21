package itransport.sms.staging.common.model.response;

import java.util.List;

import itransport.sms.staging.common.model.data.UserProfile;

public class ProfileDetailResponse extends GeneralResponse {
	private List<UserProfile> profile;

	public List<UserProfile> getProfile() {
		return profile;
	}

	public void setProfile(List<UserProfile> profile) {
		this.profile = profile;
	}

	@Override
	public String toString() {
		return "ProfileDetailResponse [profile=" + profile + ", serverTime=" + serverTime + ", result=" + result
				+ ", remark=" + remark + "]";
	}
}
