package itransport.sysaw.app;

import org.apache.log4j.Logger;

public class DissemUserResultHandling {

    private static final Logger LOG = Logger.getLogger(DissemUserResultHandling.class);
    // Create User
    public static final int CREATE_USER_SUCCESS = 0;
    public static final int CREATE_USER_FAIL_USERNAME_IN_USE = 1;
    public static final int CREATE_USER_FAIL_UNKNOWN_ERROR = 2;
    // Load User
    public static final int LOAD_USER_SUCCESS = 0;
    public static final int LOAD_USER_FAIL_USERNAME_NOT_FOUND = 1;
    public static final int LOAD_USER_FAIL_UNKNOWN_ERROR = 2;
    // Update User
    public static final int UPDATE_USER_SUCCESS = 0;
    public static final int UPDATE_USER_FAIL_USERNAME_NOT_FOUND = 1;
    public static final int UPDATE_USER_FAIL_UNKNOWN_ERROR = 2;

    public static boolean isCreateUserSuccess(int code) {
        return code == CREATE_USER_SUCCESS;
    }

    public static String getCreateUserResultMessage(int code, String userName) {
        switch (code) {
            case 0:
                return "Dissem User: " + userName + " has been created successfully";
            case 1:
                return "Dissem User: " + userName + " has failed to be created due to user name is in use";
            case 2:
                break;
            default:
                LOG.error("Dissem User: " + userName + " has failed to be created due to unknown code: " + code);
        }

        return "Dissem User: " + userName + " has failed to be created due to unknown error";
    }

    public static boolean isLoadUserSuccess(int code) {
        return code == LOAD_USER_SUCCESS;
    }

    public static String getLoadUserResultMessage(int code, String userName) {
        switch (code) {
            case 0:
                return "Dissem User: " + userName + " has been loaded successfully";
            case 1:
                return "Dissem User: " + userName + " not found";
            case 2:
                break;
            default:
                LOG.error("Dissem User: " + userName + " cannot be loaded due to unknown code: " + code);
                break;
        }

        return "Dissem User: " + userName + " cannot be loaded due to unknown error";
    }

    public static boolean isUpdateUserSuccess(int code) {
        return code == UPDATE_USER_SUCCESS;
    }

    public static String getUpdateUserResultMessage(int code, String userName) {
        switch (code) {
            case 0:
                return "Dissem User: " + userName + " has been updated successfully";
            case 1:
                return "Dissem User: " + userName + " has failed to be updated due to user name not found";
            case 2:
                break;
            default:
                LOG.error("Dissem User: " + userName + " has failed to be updated due to unknown code: " + code);
                break;
        }

        return "Dissem User: " + userName + " has failed to be updated due to unknown error";
    }
}
