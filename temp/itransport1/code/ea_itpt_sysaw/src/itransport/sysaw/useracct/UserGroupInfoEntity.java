package itransport.sysaw.useracct;

import java.sql.Date;
import java.util.List;

/**
 * <p>Title: SYSAW - UserGroupInfoEntity</p>
 * <p>Description: This class stores SYSAW user group information.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100901  HG     Initial creation
 */
public class UserGroupInfoEntity {

    private String groupName;
    private Date dateOfCreation;
    private int gpStatus;
    private String gpDescription;
    private List<String> uNameList;
    private List<Integer> funcList;
    private boolean gpExist;
    private boolean isAdminGroup;

    public UserGroupInfoEntity(){
        setIsAdminGroup(false);
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String aGroupName) {
        groupName = aGroupName;
    }

    public Date getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(Date aDateOfCreation) {
        dateOfCreation = aDateOfCreation;
    }

    public int getGpStatus() {
        return gpStatus;
    }

    public void setGpStatus(int aGpStatus) {
        gpStatus = aGpStatus;
    }

    public String getGpDescription() {
        return gpDescription;
    }

    public void setGpDescription(String aGpDescription) {
        gpDescription = aGpDescription;
    }

    public List<String> getUserNameList() {
        return uNameList;
    }

    public void setUserNameList(List<String> auNames) {
        uNameList = auNames;
    }

    public List<Integer> getFuncList() {
        return funcList;
    }

    public void setFuncList(List<Integer> afuncList) {
        funcList = afuncList;
    }

    public boolean userGroupExist() {
        return gpExist;
    }

    public void setUserGroupExist(boolean exist) {
        gpExist = exist;
    }

    public boolean isIsAdminGroup() {
        return isAdminGroup;
    }

    public void setIsAdminGroup(boolean aIsAdminGroup) {
        isAdminGroup = aIsAdminGroup;
    }
}
