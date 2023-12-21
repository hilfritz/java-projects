public class ResultUser {
	public int UserType;
	public int IsValid;

	public ResultUser() {
	}

	public ResultUser(int userType, int isValid) {
		this.UserType = userType;
		this.IsValid = isValid;
	}

	public int getUserType() {
		return UserType;
	}

	public void setUserType(int userType) {
		UserType = userType;
	}

	public int getIsValid() {
		return IsValid;
	}

	public void setIsValid(int isValid) {
		IsValid = isValid;
	}
}
