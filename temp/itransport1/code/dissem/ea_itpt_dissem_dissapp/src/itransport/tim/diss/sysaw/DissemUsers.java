package itransport.tim.diss.sysaw;

import itransport.sysaw.corba.DissemUser;
import itransport.sysaw.corba.DissemUserHolder;

public class DissemUsers {
	// Service
	private static final String	SERVICE_NAME_PULL					= "PULL";
	private static final String	SERVICE_NAME_PUSH					= "PUSH";
	private static final String	SERVICE_NAME_TMC					= "TMC";
	private static final String	SERVICE_NAME_TPEG					= "TPEG";

	// Create User
	public static final int		CREATE_USER_SUCCESS					= 0;
	public static final int		CREATE_USER_FAIL_USERNAME_IN_USE	= 1;
	public static final int		CREATE_USER_FAIL_UNKNOWN_ERROR		= 2;

	// Load User
	public static final int		LOAD_USER_SUCCESS					= 0;
	public static final int		LOAD_USER_FAIL_USERNAME_NOT_FOUND	= 1;
	public static final int		LOAD_USER_FAIL_UNKNOWN_ERROR		= 2;

	// Update User
	public static final int		UPDATE_USER_SUCCESS					= 0;
	public static final int		UPDATE_USER_FAIL_USERNAME_NOT_FOUND	= 1;
	public static final int		UPDATE_USER_FAIL_UNKNOWN_ERROR		= 2;

	public static int loadDissemUser(String userName, String service, DissemUserHolder userHolder) {
		int result = LOAD_USER_FAIL_UNKNOWN_ERROR;

		try {
			boolean loadResult = false;

			if (SERVICE_NAME_PULL.equals(service)) {
				loadResult = DissemDbDao.loadDissemPullUser(userName, userHolder);
			} else if (SERVICE_NAME_PUSH.equals(service)) {
				loadResult = DissemDbDao.loadDissemPushUser(userName, userHolder);
			} else if (SERVICE_NAME_TMC.equals(service)) {
				loadResult = DissemDbDao.loadDissemTmcUser(userName, userHolder);
			} else if (SERVICE_NAME_TPEG.equals(service)) {
				loadResult = DissemDbDao.loadDissemTpegUser(userName, userHolder);
			} else {
				throw new Exception("Unknown service name in loadDissemUser: " + service);
			}

			if (loadResult == true) {
				result = LOAD_USER_SUCCESS;
			} else {
				result = LOAD_USER_FAIL_USERNAME_NOT_FOUND;
			}
		} catch (Exception ex) {
			System.out.println("Error in loadDissemUser: userName=" + userName + ", service=" + service);
			ex.printStackTrace();
			result = LOAD_USER_FAIL_UNKNOWN_ERROR;
		}

		if (result != LOAD_USER_SUCCESS) {
			userHolder.value = new DissemUser();
			userHolder.value.cameraIDs = new String[0];
			userHolder.value.dataTypes = new String[0];
			userHolder.value.staticFiles = new String[0];
		}

		return result;
	}

	public static int createDissemUser(String service, DissemUser newUser) {
		int result = CREATE_USER_FAIL_UNKNOWN_ERROR;

		try {
			boolean createResult = false;

			if(newUser.name.length() == 0) {
				throw new Exception("Empty user name in createDissemUser");
			}
			
			if (SERVICE_NAME_PULL.equals(service)) {
				createResult = DissemDbDao.createDissemPullUser(newUser);
			} else if (SERVICE_NAME_PUSH.equals(service)) {
				createResult = DissemDbDao.createDissemPushUser(newUser);
			} else if (SERVICE_NAME_TMC.equals(service)) {
				createResult = DissemDbDao.createDissemTmcUser(newUser);
			} else if (SERVICE_NAME_TPEG.equals(service)) {
				createResult = DissemDbDao.createDissemTpegUser(newUser);
			} else {
				throw new Exception("Unknown service name in createDissemUser: " + service);
			}

			if (createResult == true) {
				result = CREATE_USER_SUCCESS;
			} else {
				result = CREATE_USER_FAIL_USERNAME_IN_USE;
			}
		} catch (Exception ex) {
			System.out.println("Error in createDissemUser: userName=" + newUser.name + ", service=" + service);
			ex.printStackTrace();
			result = CREATE_USER_FAIL_UNKNOWN_ERROR;
		}

		return result;
	}

	public static int updateDissemUser(String service, DissemUser updatedUser) {
		int result = UPDATE_USER_FAIL_UNKNOWN_ERROR;

		try {
			boolean updatedResult = false;

			if (SERVICE_NAME_PULL.equals(service)) {
				updatedResult = DissemDbDao.updateDissemPullUser(updatedUser);
			} else if (SERVICE_NAME_PUSH.equals(service)) {
				updatedResult = DissemDbDao.updateDissemPushUser(updatedUser);
			} else if (SERVICE_NAME_TMC.equals(service)) {
				updatedResult = DissemDbDao.updateDissemTmcUser(updatedUser);
			} else if (SERVICE_NAME_TPEG.equals(service)) {
				updatedResult = DissemDbDao.updateDissemTpegUser(updatedUser);
			} else {
				throw new Exception("Unknown service name in updateDissemUser: " + service);
			}

			if (updatedResult == true) {
				result = UPDATE_USER_SUCCESS;
			} else {
				result = UPDATE_USER_FAIL_USERNAME_NOT_FOUND;
			}
		} catch (Exception ex) {
			System.out.println("Error in updateDissemUser: userName=" + updatedUser.name + ", service=" + service);
			ex.printStackTrace();
			result = UPDATE_USER_FAIL_UNKNOWN_ERROR;
		}

		return result;
	}
}
