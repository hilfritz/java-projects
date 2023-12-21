package itransport.oim.intf.kpe.security;

import itransport.oim.intf.kpe.util.LockFactory;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class UserInfo {
  private String userName = null;
  private String password = null;
  private int sessionID   = 0;
  private long loginTime  = 0L;
  private boolean expired = false;
  private long lastAccess = 0L;

  public void setUserName(String _userName){this.userName = _userName;}
  public String getUserName(){return this.userName;}

  public void setPassword(String _password){this.password = _password;}
  public String getPassword(){return this.password;}

  public void setSessionID(int _sessionID){this.sessionID = _sessionID;}
  public int getSessionID(){return this.sessionID;}

  public void setExpired(boolean _expired){this.expired = _expired; }
  public boolean isExpired(){return this.expired;}

  public void setLoginTime(long _startTime){this.loginTime = _startTime;}
  public long getLoginTime(){return this.loginTime;}

  public void setLastAccess(long _lastAccess){
    this.lastAccess = _lastAccess;
    //notify all waiting thread in this object
    Object lock = LockFactory.getKPETimeoutLock();
    synchronized(lock){
      lock.notifyAll();
    }
  }

  public long getLastAccess() { return this.lastAccess; }

  /**
   * compare whether this object is equivalent to the passed one
   *
   * @param obj Object
   * @return boolean
   * */
  public boolean equals(Object obj) {
    try{
      UserInfo user = (UserInfo) obj;
      if(this.userName.equals(user.userName))
        return true;
    }catch(Exception ex){
    }
    return false;
  }

  /**
   * print this object out
   *
   * @return String
   * */
  public String toString(){
    final StringBuffer buffer = new StringBuffer("struct itransport.kpe.security.UserInfo {");
    buffer.append("userName = " + this.userName + ",");
    buffer.append("password = " + this.password + ",");
    buffer.append("sessionID = " + this.sessionID + ",");
    buffer.append("loginTime = " + this.loginTime + ",");
    buffer.append("expired = " + this.expired + "}");
    return  buffer.toString();
  }
}