package itransport.sysaw.useracct;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * <p>Title: SYSAW - UserInfoEntity</p>
 * <p>Description: This class stores SYSAW user information.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100901  HG     Initial creation
 */
public class UserInfoEntity {

    //from SYSAWUser table
    private String userName;
    private String userFullName;
    private String pwd;
    private Date lastSuccessLogin;
    private Date lastFailLogin;
    private Date userCreatedDate;
    private Date pwdUpdatedDate;
    private int numOfFailedPwdEnter;
    //from SYSAW User Group table
    private String userGroupName;
    private int userGroupStatus;
    private String userGroupDes;
    //other user information
    private List<FuncInfoEntity> funcInfoList;
    private boolean userExist;
    private boolean isAdmin;
    private boolean loginPasswordValid;

    public UserInfoEntity(String name) {
        setUserName(name);
        setUserExist(false);
        setUserIsAdmin(false);
        setValidLoginPassword(false);
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String aUserName) {
        userName = aUserName;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String aUserFullName) {
        userFullName = aUserFullName;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String aPwd) {
        pwd = aPwd;
    }

    public Date getLastSuccessLogin() {
        return lastSuccessLogin;
    }

    public void setLastSuccessLogin(Date aLastLogin) {
        lastSuccessLogin = aLastLogin;
    }

    public Date getLastFailLogin() {
        return lastFailLogin;
    }

    public void setLastFailLogin(Date lastFailLogin) {
        this.lastFailLogin = lastFailLogin;
    }

    public Date getUserCreatedDate() {
        return userCreatedDate;
    }

    public void setUserCreatedDate(Date aUserCreatedDate) {
        userCreatedDate = aUserCreatedDate;
    }

    public Date getPwdUpdatedDate() {
        return pwdUpdatedDate;
    }

    public void setPwdUpdatedDate(Date aPwdUpdatedDate) {
        pwdUpdatedDate = aPwdUpdatedDate;
    }

    public String getUserGroupName() {
        return userGroupName;
    }

    public void setUserGroupName(String aUserGroupName) {
        userGroupName = aUserGroupName;
    }

    public int getUserGroupStatus() {
        return userGroupStatus;
    }

    public void setUserGroupStatus(int aUserGroupStatus) {
        userGroupStatus = aUserGroupStatus;
    }

    public String getUserGroupDes() {
        return userGroupDes;
    }

    public void setUserGroupDes(String aUserGroupDes) {
        userGroupDes = aUserGroupDes;
    }

    public List<FuncInfoEntity> getFuncInfoList() {
        return funcInfoList;
    }

    public void setFuncInfoList(List<FuncInfoEntity> aFuncInfoList) {
        funcInfoList = aFuncInfoList;
    }

    public int getNumOfFailedPwdEnter() {
        return numOfFailedPwdEnter;
    }

    public void setNumOfFailedPwdEnter(int aFailedPwdEnter) {
        numOfFailedPwdEnter = aFailedPwdEnter;
    }

    public boolean exists() {
        return userExist;
    }

    public void setUserExist(boolean aUserExist) {
        userExist = aUserExist;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setUserIsAdmin(boolean aIsAdmin) {
        isAdmin = aIsAdmin;
    }

    public boolean isLockedDueToExceededFailedAttempts() {
        return numOfFailedPwdEnter >= UserAccManager.getMaxAllowedRetries();
    }

    public boolean isLockedDueToPasswordExpired() {
        return new Date().after(getPasswordExpiredDate());
        //return TimeUnit.MILLISECONDS.toDays(new Date().getTime() - pwdUpdatedDate.getTime()) >= UserAccManager.getPasswordExpiryPeriod();
    }

    public boolean isWithinPasswordExpiringGracePeriod() {
        return new Date().after(getPasswordExpiringGraceDate());
    }

    public Date getPasswordExpiredDate() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(pwdUpdatedDate);
        cal.add(Calendar.DAY_OF_MONTH, UserAccManager.getPasswordExpiryPeriod());

        return cal.getTime();
    }

    private Date getPasswordExpiringGraceDate() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(getPasswordExpiredDate());
        cal.add(Calendar.DAY_OF_MONTH, -UserAccManager.getPasswordGracePeriod());

        return cal.getTime();
    }

    public boolean isValidLoginPassword() {
        return loginPasswordValid;
    }

    public void setValidLoginPassword(boolean validLoginPassword) {
        this.loginPasswordValid = validLoginPassword;
    }

    @Override
    public String toString() {
        return "userName:" + userName
                + ", pwd:" + pwd
                + ", lastSuccessLogin:" + lastSuccessLogin
                + ", lastFailLogin:" + lastFailLogin
                + ", pwdUpdatedDate:" + pwdUpdatedDate
                + ", numOfFailedPwdEnter:" + numOfFailedPwdEnter
                + ", userGroupName:" + userGroupName
                + ", userGroupStatus:" + userGroupStatus
                + ", userGroupDes:" + userGroupDes
                + ", userExist:" + userExist
                + ", isAdmin:" + isAdmin
                + ", loginPasswordValid:" + loginPasswordValid;
    }
}
