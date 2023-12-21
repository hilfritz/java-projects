package itransport.oim.intf.kpe.security;

import itransport.oim.intf.kpe.util.KPEProperties;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import ITransportKPE.AuthenticationFailedException;
import ITransportKPE.InvalidSessionIdException;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class SecurityManager {
    private final static Logger log = Logger.getLogger(SecurityManager.class);
    private final static SecurityManager manager = new SecurityManager();
    // key : sessionID, value : UserInfo Object
    private final static Map<Integer, UserInfo> sessions = new Hashtable<Integer, UserInfo>();
    
    private SecurityManager() {
    }
    
    public static SecurityManager getInstance() {
        return manager;
    }
    
    /**
     * user login, if the user login already then just return his sessionID
     * <p>
     * 
     * @param userName
     *            String
     * @param password
     *            String
     * @return int
     * @exception AuthenticationFailedException
     * */
    public int login(String userName, String password) throws AuthenticationFailedException {
        UserInfo userInfo = this.getLoginUser(userName);
        if (userInfo != null)
            return userInfo.getSessionID();
        
        if (this.authenticate(userName, password)) {
            int _sessionID = this.generateSessionID();
            /** start generating user info */
            UserInfo user = new UserInfo();
            user.setUserName(userName);
            user.setPassword(password);
            user.setSessionID(_sessionID);
            user.setLoginTime(System.currentTimeMillis());
            user.setExpired(false);
            /** end of generating */
            sessions.put(new Integer(_sessionID), user);
            return _sessionID;
        } else {
            log.info("[SecurityManager]AuthenticationFailedException catched");
            throw new AuthenticationFailedException();
        }
    }
    
    /**
     * logout
     * 
     * @param sessionID
     *            int
     * @exception InvalidSessionIdException
     * */
    public void logout(int sessionID) throws InvalidSessionIdException {
        this.throwsInvalidSessionIdException(sessionID);
        this.removeSession(sessionID);
    }
    
    /**
     * get UserInfo based on the sessionID passed in
     * 
     * @param sessionID
     *            int
     * @return UserInfo
     * */
    public UserInfo getSession(int sessionID) {
        return (sessions.get(new Integer(sessionID)));
    }
    
    /**
     * generate sessionID
     * 
     * @return int
     * */
    private synchronized int generateSessionID() {
        return (int) (System.currentTimeMillis() % 100000);
    }
    
    /**
     * check whether it is a valid session
     * 
     * @param sessionID
     *            int
     * @return boolean
     * */
    public boolean isValidSession(int sessionID) {
        return sessions.containsKey(new Integer(sessionID));
    }
    
    /**
     * remove session based on the sessionID passed in
     * 
     * @param sessionID
     *            int
     * @return UserInfo
     * */
    public UserInfo removeSession(int sessionID) {
        return (sessions.remove(new Integer(sessionID)));
    }
    
    /**
     * clear session
     * */
    public void clearSession() {
        sessions.clear();
    }
    
    /**
     * get all session information
     * 
     * @return Iterator
     * */
    public Iterator<UserInfo> values() {
        return sessions.values().iterator();
    }
    
    /**
     * throws InvalidSessionIdException, if sessionID is valid then set the user
     * <p>
     * lastAccess time is current time.
     * 
     * @param sessionID
     *            int
     * @exception InvalidSessionIdException
     * */
    public void throwsInvalidSessionIdException(int sessionID) throws InvalidSessionIdException {
        if (!isValidSession(sessionID)) {
            log.info("[SecurityManager]InvalidSessionIdException catched, sessionID passed in is : " + sessionID);
            throw new InvalidSessionIdException();
        }
        UserInfo user = this.getSession(sessionID);
        user.setLastAccess(System.currentTimeMillis());
    }
    
    /**
     * authenticate whether userName and password is correct
     * 
     * @param userName
     *            String
     * @param password
     *            String
     * @return boolean
     * */
    private boolean authenticate(String userName, String password) {
        return (userName.equals(KPEProperties.getKPEITPMSUserName()) && password.equals(KPEProperties
                .getKPEITPMSPassword()));
    }
    
    /**
     * get loaded user from the userinfo cache based on the userName passed in
     * <p>
     * if cannot find, that means the user doesn's login before
     * <p>
     * 
     * @param userName
     *            String
     * @return UserInfo
     * */
    private UserInfo getLoginUser(String userName) {
        for (Iterator<UserInfo> iterator = sessions.values().iterator(); iterator.hasNext();) {
            UserInfo userInfo = iterator.next();
            if (userName.equals(userInfo.getUserName()) && !userInfo.isExpired())
                return userInfo;
        }
        return null;
    }
}