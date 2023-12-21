package itransport.sysaw.useracct;

import itransport.sysaw.app.SYSAWAppMain;
import itransport.sysaw.db.SYSAWDBConn;
import itransport.sysaw.utils.SYSAWPpty;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import oracle.jdbc.OracleResultSet;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - UserAccManager</p>
 * <p>Description: This class manages all user account related info.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100901  HG     Initial creation
 */
public class UserAccManager {

    private static final Logger LOG = Logger.getLogger(UserAccManager.class);
    private static final String timeFormat = "yyyy-MM-dd HH:mm:ss";
    private static PasswordPolicyEntity policy;

    public static boolean checkUserNameTaken(String name) throws Exception {
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        boolean isTaken = false;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStr = "SELECT * from dbo.SYSAW_USER where USER_NAME = '" + name + "'";
            rs = dbLive.executeQuery(sqlStr);

            if (rs.next()) {
                isTaken = true;
            }
        } catch (Exception e) {
            LOG.error("SQL Error while authenticate in checkUserNameTaken()."
                    + e.getMessage(), e);
            throw e;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in checkUserNameTaken()."
                            + e.getMessage(), e);
                }
            }
            return isTaken;
        }
    }

    public static boolean authenticateUserLogin(String name, String pwd, UserInfoEntity user) {
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        boolean isSuccess = false;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStr = "SELECT * from dbo.SYSAW_USER where USER_NAME = '" + name + "'";
            rs = dbLive.executeQuery(sqlStr);

            if (rs.next()) {
                rs.close();
                user.setUserExist(true);

                sqlStr = "SELECT * from dbo.SYSAW_USER usr, dbo.SYSAW_USER_GROUP grp where usr.GROUP_NAME = grp.GROUP_NAME and usr.USER_NAME = '" + name + "' and usr.PASSWORD = '" + pwd + "'";
                rs = dbLive.executeQuery(sqlStr);
                assignValueToUserInfo(rs, user);

                if (user.isValidLoginPassword()) {
                    if (SYSAWAppMain.getCurrentUser().isLockedDueToExceededFailedAttempts() || SYSAWAppMain.getCurrentUser().isLockedDueToPasswordExpired()) {
                        isSuccess = false;
                        updateDatabaseForValidLoginPasswordButLocked(name);
                    } else {
                        isSuccess = true;
                        updateDatabaseForValidLoginPassword(name);
                        loadUserFunction(name, user);
                    }
                } else {
                    isSuccess = false;
                    updateDatabaseForInvalidLoginPassword(name);
                }

            } else {
                user.setUserExist(false);
                isSuccess = false;
            }

        } catch (Exception e) {
            LOG.error("SQL Error while authenticate in authenticateUserLogin()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            isSuccess = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in authenticateUserLogin()."
                            + e.getMessage(), e);
                }
            }
            return isSuccess;
        }
    }

    public static boolean changePassword(String userName, String pwd) {
        SYSAWDBConn dbLive = null;
        boolean successful = false;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String now = getSystemDateTimeToString();
            String sqlStr = "UPDATE dbo.SYSAW_USER SET PASSWORD = '" + pwd + "'"
                    + ", PWD_LAST_UPDATED = sysdate WHERE USER_NAME = '" + userName + "'";
            int count = dbLive.executeUpdate(sqlStr);

            if (count == 0) {
                LOG.warn("Cannot find any User Account to change password: " + userName);
                successful = false;
            } else {
                successful = true;
            }

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in changePassword()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in changePassword()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static PasswordPolicyEntity getPolicy() {
        policy = new PasswordPolicyEntity();
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStr = "SELECT * FROM dbo.SYSAW_PWD_POLICY";
            rs = dbLive.executeQuery(sqlStr);
            if (rs.next()) {
                policy.setMaxRetryAllowed(rs.getInt("MAX_RETRY"));
                policy.setGracePeriod(rs.getInt("GRACE_PERIOD"));
                policy.setPwdExpiryPeriod(rs.getInt("EXPIRY_PERIOD"));
            }

        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in getPolicy()."
                    + e.getMessage(), e);
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in getPolicy()."
                            + e.getMessage(), e);
                }
            }
            return policy;
        }
    }

    private static UserInfoEntity loadUserFunction(String name, UserInfoEntity user) {
        SYSAWDBConn dbLive = null;
        OracleResultSet rs1 = null;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);

            if (user.exists()) {
                String sqlStr = "SELECT * FROM dbo.SYSAW_FUNC F, dbo.SYSAWGROUP_FUNC_MAPPING M "
                        + "WHERE M.GROUP_NAME = '" + user.getUserGroupName()
                        + "' AND M.FUNCTION_ID = F.FUNCTION_ID ORDER BY M.FUNCTION_ID";
                rs1 = dbLive.executeQuery(sqlStr);
                assignFuncToUserInfo(rs1, user);
            }
        } catch (SQLException e) {
            LOG.error("SQL Error while retrieving user function in loadUserFunction()."
                    + e.getMessage(), e);
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in loadUserFunction()."
                            + e.getMessage(), e);
                }
            }
            return user;
        }
    }

    private static void assignValueToUserInfo(OracleResultSet rs, UserInfoEntity user) {
        try {
            if (rs.next()) {
                user.setUserFullName(rs.getString("FULL_NAME"));
                user.setLastSuccessLogin(rs.getTimestamp("LAST_SUCCESS_LOGIN"));
                user.setLastFailLogin(rs.getTimestamp("LAST_FAIL_LOGIN"));
                user.setUserCreatedDate(rs.getTimestamp("DATE_USER_CREATED"));
                user.setPwdUpdatedDate(rs.getTimestamp("PWD_LAST_UPDATED"));
                user.setUserGroupName(rs.getString("GROUP_NAME"));
                user.setUserGroupDes(rs.getString("DESCRIPTION"));
                user.setNumOfFailedPwdEnter(rs.getInt("FAILED_TRY"));
                user.setValidLoginPassword(true);
            } else {
                user.setValidLoginPassword(false);
            }
        } catch (SQLException e) {
            LOG.error("Error in assignValueToUserInfo(). " + e.getMessage(), e);
        }
    }

    private static void assignFuncToUserInfo(OracleResultSet rs, UserInfoEntity user) {
        try {
            List<FuncInfoEntity> funcInfoList = new ArrayList<FuncInfoEntity>();
            while (rs.next()) {
                FuncInfoEntity fi = new FuncInfoEntity(rs.getInt("FUNCTION_ID"),
                        rs.getString("FUNCTION_NAME"), rs.getString("DESCRIPTION"));
                if (fi.getFuncID() == 0) {
                    user.setUserIsAdmin(true);
                } else {
                    funcInfoList.add(fi);
                }
            }
            user.setFuncInfoList(funcInfoList);
            LOG.debug("User's function list retrieved.");
        } catch (SQLException e) {
            LOG.error("Error in assignFuncToUserInfo(). " + e.getMessage(), e);
        }
    }

    public static boolean addNewUserGroup(String gpName, List<Integer> funcList, String gpDes) {
        SYSAWDBConn dbLive = null;
        boolean successful = true;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String now = getSystemDateTimeToString();
            if (gpDes == null) {
                gpDes = "";
            }
            String sqlStr = "INSERT INTO dbo.SYSAW_USER_GROUP values('"
                    + gpName + "'," + now + ",'" + gpDes + "')";
            dbLive.executeUpdate(sqlStr);
            for (int i = 0; i < funcList.size(); i++) {
                sqlStr = "INSERT INTO dbo.SYSAWGROUP_FUNC_MAPPING values("
                        + funcList.get(i) + ",'" + gpName + "')";
                dbLive.executeUpdate(sqlStr);
            }
            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in addNewUserGroup(). "
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in addNewUserGroup()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static UserGroupInfoEntity getUserGroupInfo(String gpName) {
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        UserGroupInfoEntity gpInfo = null;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStrl = "SELECT * FROM dbo.SYSAW_USER_GROUP "
                    + "WHERE GROUP_NAME = '" + gpName + "'";
            rs = dbLive.executeQuery(sqlStrl);
            gpInfo = assignValueToGroupInfo(rs);
            if (gpInfo.userGroupExist()) {
                sqlStrl = "SELECT USER_NAME FROM dbo.SYSAW_USER "
                        + "WHERE GROUP_NAME = '" + gpName + "'";
                rs = dbLive.executeQuery(sqlStrl);
                List<String> userNames = new ArrayList<String>();
                while (rs.next()) {
                    userNames.add(rs.getString("USER_NAME"));
                }
                if (userNames != null) {
                    gpInfo.setUserNameList(userNames);
                }
                sqlStrl = "SELECT FUNCTION_ID FROM dbo.SYSAWGROUP_FUNC_MAPPING "
                        + "WHERE GROUP_NAME = '" + gpName + "'";
                rs = dbLive.executeQuery(sqlStrl);
                List<Integer> funcList = new ArrayList<Integer>();
                while (rs.next()) {
                    int funcID = rs.getInt("FUNCTION_ID");
                    if (funcID == 0) {
                        gpInfo.setIsAdminGroup(true);
                    } else {
                        funcList.add(funcID);
                    }
                }
                if (funcList != null) {
                    gpInfo.setFuncList(funcList);
                }
            }
        } catch (SQLException e) {
            LOG.error("SQL Error in getUserGroupInfo(). " + e.getMessage(), e);
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in getUserGroupInfo()."
                            + e.getMessage(), e);
                }
            }
            return gpInfo;
        }
    }

    public static List<String> getAllUserNames() {
        List<String> userNames = new ArrayList<String>();
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStrl = "SELECT USER_NAME FROM dbo.SYSAW_USER";
            rs = dbLive.executeQuery(sqlStrl);
            while (rs.next()) {
                userNames.add(rs.getString("USER_NAME"));
            }
        } catch (SQLException e) {
            LOG.error("SQL Error in getAllUserName(). " + e.getMessage(), e);
            userNames.clear();
            ;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in getAllUserName()."
                            + e.getMessage(), e);
                }
            }
            return userNames;
        }
    }

    public static String getUserGroupName(String userName) {
        String groupName = null;
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStrl = "SELECT GROUP_NAME FROM dbo.SYSAW_USER WHERE USER_NAME = '" + userName + "'";
            rs = dbLive.executeQuery(sqlStrl);
            if (rs.next()) {
                groupName = rs.getString("GROUP_NAME");
            }
        } catch (SQLException e) {
            LOG.error("SQL Error in getUserGroupName(). " + e.getMessage(), e);
            groupName = null;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in getUserGroupName()."
                            + e.getMessage(), e);
                }
            }
            return groupName;
        }
    }

    public static String getUserFullName(String userName) {
        String fullName = null;
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStrl = "SELECT FULL_NAME FROM dbo.SYSAW_USER WHERE USER_NAME = '" + userName + "'";
            rs = dbLive.executeQuery(sqlStrl);
            if (rs.next()) {
                fullName = rs.getString("FULL_NAME");
            }
        } catch (SQLException e) {
            LOG.error("SQL Error in getUserFullName(). " + e.getMessage(), e);
            fullName = null;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in getUserFullName()."
                            + e.getMessage(), e);
                }
            }
            return fullName;
        }
    }

    public static List<String> getAllUserGroupName() {
        List<String> gpNames = new ArrayList<String>();
        SYSAWDBConn dbLive = null;
        OracleResultSet rs = null;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            String sqlStrl = "SELECT GROUP_NAME FROM dbo.SYSAW_USER_GROUP";
            rs = dbLive.executeQuery(sqlStrl);
            while (rs.next()) {
                gpNames.add(rs.getString("GROUP_NAME"));
            }
        } catch (SQLException e) {
            LOG.error("SQL Error in getAllUserGroupName(). " + e.getMessage(), e);
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in getAllUserGroupName()."
                            + e.getMessage(), e);
                }
            }
            return gpNames;
        }
    }

    public static boolean updateGroupAccess(String gpName, List<Integer> funcList, String des) {
        SYSAWDBConn dbLive = null;
        boolean successful = true;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            if (des == null) {
                des = "";
            }
            String sqlStr = "UPDATE dbo.SYSAW_USER_GROUP SET DESCRIPTION = '" + des + "' "
                    + "WHERE GROUP_NAME = '" + gpName + "'";
            dbLive.executeUpdate(sqlStr);
            sqlStr = "DELETE FROM dbo.SYSAWGROUP_FUNC_MAPPING WHERE GROUP_NAME = '"
                    + gpName + "' AND FUNCTION_ID!=0";
            dbLive.executeUpdate(sqlStr);
            for (int i = 0; i < funcList.size(); i++) {
                sqlStr = "INSERT INTO dbo.SYSAWGROUP_FUNC_MAPPING values(" + funcList.get(i)
                        + ",'" + gpName + "')";
                dbLive.executeUpdate(sqlStr);
            }
            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in updateGroupAccess(). "
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in updateGroupAccess()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static boolean deleteUserGroup(String gpName, List<String> userList) {
        SYSAWDBConn dbLive = null;
        boolean successful = true;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "DELETE FROM dbo.SYSAWGROUP_FUNC_MAPPING WHERE GROUP_NAME = '"
                    + gpName + "'";
            dbLive.executeUpdate(sqlStr);
            if (userList != null) {
                for (int i = 0; i < userList.size(); i++) {
                    sqlStr = "DELETE FROM dbo.SYSAW_USER WHERE USER_NAME ='" + userList.get(i) + "'";
                    dbLive.executeUpdate(sqlStr);
                }
            }
            sqlStr = "DELETE FROM dbo.SYSAW_USER_GROUP WHERE GROUP_NAME = '"
                    + gpName + "'";
            dbLive.executeUpdate(sqlStr);
            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in deleteUserGroup(). "
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in deleteUserGroup()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    private static UserGroupInfoEntity assignValueToGroupInfo(OracleResultSet rs) {
        UserGroupInfoEntity gpInfo = new UserGroupInfoEntity();
        try {
            if (rs.next()) {
                gpInfo.setGroupName(rs.getString("GROUP_NAME"));
                gpInfo.setGpDescription(rs.getString("DESCRIPTION"));
                gpInfo.setUserGroupExist(true);
                LOG.debug("User group 's basic info retrieved:" + gpInfo.toString());
            } else {
                gpInfo.setUserGroupExist(false);
            }
        } catch (SQLException e) {
            LOG.error("Error in assignValueToGroupInfo(). " + e.getMessage(), e);
        }
        return gpInfo;
    }

    public static boolean addNewUser(String gpName, String uName, String uFullName, String pwd) {
        SYSAWDBConn dbLive = null;
        boolean successful = true;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "INSERT INTO dbo.SYSAW_USER values('" + uName + "', '" + uFullName + "', '" + pwd + "',null , sysdate, sysdate, 0, '" + gpName + "', null)";
            dbLive.executeUpdate(sqlStr);
            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in addNewUser(). "
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in addNewUser()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static boolean updatePwdPolicy(int grace, int maxTry, int expiry) {
        SYSAWDBConn dbLive = null;
        boolean successful = true;
        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "DELETE FROM dbo.SYSAW_PWD_POLICY";
            dbLive.executeUpdate(sqlStr);
            sqlStr = "INSERT INTO dbo.SYSAW_PWD_POLICY values(" + maxTry + "," + grace + "," + expiry + ")";
            dbLive.executeUpdate(sqlStr);
            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in updatePwdPolicy(). "
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in updatePwdPolicy()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static boolean updateUserProfile(String userName, String gpNmae, String fullName) {
        SYSAWDBConn dbLive = null;
        boolean successful = false;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "";
            if (fullName.equals("")) {
                sqlStr = "UPDATE dbo.SYSAW_USER SET GROUP_NAME = '" + gpNmae + "' WHERE USER_NAME = '" + userName + "'";
            } else {
                sqlStr = "UPDATE dbo.SYSAW_USER SET GROUP_NAME = '" + gpNmae + "', FULL_NAME = '" + fullName + "' WHERE USER_NAME = '" + userName + "'";
            }
            int count = dbLive.executeUpdate(sqlStr);

            if (count == 0) {
                successful = false;
                LOG.warn("Cannot find any User Account to update profile: " + userName);
            } else {
                successful = true;
            }

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while updating user's profile in updateUserProfile(). "
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in updateUserProfile()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static boolean restPassword(String userName, String pwdStr) {
        SYSAWDBConn dbLive = null;
        boolean successful = false;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "UPDATE dbo.SYSAW_USER SET PASSWORD = '" + pwdStr + "'"
                    + ", PWD_LAST_UPDATED = SYSDATE, FAILED_TRY = 0 WHERE "
                    + "USER_NAME = '" + userName + "'";
            int count = dbLive.executeUpdate(sqlStr);

            if (count == 0) {
                successful = false;
                LOG.warn("Cannot find any User Account to reset password: " + userName);
            } else {
                successful = true;
            }

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error while changing password in restPassword()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            successful = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in restPassword()."
                            + e.getMessage(), e);
                }
            }
            return successful;
        }
    }

    public static String getEncodedPwd(char[] newPwd) {
        String pwdStr = new String(newPwd);
        try {
            pwdStr = SYSAWAppMain.getEncoder().encode(pwdStr);
        } catch (Exception e) {
            LOG.error("Exception when trying to encrypt password in "
                    + "getEncodedPwd(): " + e.getMessage(), e);
            return null;
        }
        return pwdStr;
    }

    private static String getSystemDateTimeToString() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(timeFormat);
        String nowStr = sdf.format(cal.getTime());
        return "to_date('" + nowStr + "','YYYY-MM-DD HH24:MI:SS')";
    }

    private static String getNowString() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(timeFormat);
        return sdf.format(cal.getTime());
    }

    public static String formatDateToString(Date date) {
        if (date != null) {
            return new SimpleDateFormat(timeFormat).format(date);
        } else {
            return "";
        }
    }

    public static int getMaxAllowedRetries() {
        return policy.getMaxRetryAllowed();
    }

    public static int getPasswordExpiryPeriod() {
        return policy.getPwdExpiryPeriod();
    }

    public static int getPasswordGracePeriod() {
        return policy.getGracePeriod();
    }

    private static void updateDatabaseForInvalidLoginPassword(String name) {
        SYSAWDBConn dbLive = null;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "UPDATE dbo.SYSAW_USER set LAST_FAIL_LOGIN = sysdate where USER_NAME = '" + name + "'";
            dbLive.executeUpdate(sqlStr);

            sqlStr = "UPDATE dbo.SYSAW_USER set FAILED_TRY = FAILED_TRY + 1 where USER_NAME = '" + name + "' and FAILED_TRY < " + getMaxAllowedRetries();
            dbLive.executeUpdate(sqlStr);

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error in updateDatabaseForInvalidLoginPassword()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in updateDatabaseForInvalidLoginPassword()."
                            + e.getMessage(), e);
                }
            }
        }
    }

    private static void updateDatabaseForValidLoginPasswordButLocked(String name) {
        SYSAWDBConn dbLive = null;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "UPDATE dbo.SYSAW_USER set LAST_FAIL_LOGIN = sysdate where USER_NAME = '" + name + "'";
            dbLive.executeUpdate(sqlStr);

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error in updateDatabaseForLoginPasswordButLocked()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in updateDatabaseForLoginPasswordButLocked()."
                            + e.getMessage(), e);
                }
            }
        }
    }

    private static void updateDatabaseForValidLoginPassword(String name) {
        SYSAWDBConn dbLive = null;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "UPDATE dbo.SYSAW_USER set FAILED_TRY = 0, LAST_SUCCESS_LOGIN = SYSDATE where USER_NAME = '" + name + "'";
            dbLive.executeUpdate(sqlStr);

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error in updateDatabaseForVvalidLoginPassword()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in updateDatabaseForVvalidLoginPassword()."
                            + e.getMessage(), e);
                }
            }
        }
    }

    public static boolean unlockUserAccount(String name) {
        boolean result = false;
        SYSAWDBConn dbLive = null;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);
            dbLive.setAutoCommit(false);

            String sqlStr = "UPDATE dbo.SYSAW_USER set failed_try = 0 where USER_NAME = '" + name + "'";
            int count = dbLive.executeUpdate(sqlStr);

            if (count == 0) {
                result = false;
                LOG.warn("Cannot find any User Account to unlock: " + name);
            } else {
                result = true;
            }

            dbLive.commit();
        } catch (SQLException e) {
            LOG.error("SQL Error in unlockUserAccount()."
                    + e.getMessage(), e);
            if (dbLive != null) {
                dbLive.rollback();
            }
            result = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in unlockUserAccount()."
                            + e.getMessage(), e);
                }
            }

            return result;
        }
    }

    public static boolean verifyPasswordAgainstDB(String username, String password) {
        SYSAWDBConn dbLive = null;
        boolean result = false;

        try {
            dbLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive,
                    SYSAWPpty.dbUserLive, SYSAWPpty.dbPasswordLive);

            String sqlStr = "SELECT USER_NAME FROM dbo.SYSAW_USER where USER_NAME = '" + username + "' AND PASSWORD = '" + password + "'";
            OracleResultSet rs = dbLive.executeQuery(sqlStr);

            if (rs.next()) {
                result = true;
            }
        } catch (SQLException e) {
            LOG.error("SQL Error in verifyPasswordAgainstDB()."
                    + e.getMessage(), e);
            result = false;
        } finally {
            if (dbLive != null) {
                try {
                    dbLive.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in verifyPasswordAgainstDB()."
                            + e.getMessage(), e);
                }
            }
            return result;
        }
    }
}
