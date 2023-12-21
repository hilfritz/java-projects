package itransport.oim.intf.jeyes;

import itransport.utils.ItptEncoder;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import JE_ITPT.InvalidateUser;

/**
 * <p>Title: </p>
 * <p>Description: The class to validate user/password</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */
class UserLogInfo{
  String _user_id;
  String _session_id;
  long _loggin_time;
  long _ping_time;
}

public class UserValidator {

	private static Logger log = Logger.getLogger(UserValidator.class);

  //map to hold all logged on user information, session id as key
  private static Map _map=new HashMap();

  private static int _session_timeout=1000*Configs.getSession_Timeout();

  private static void delay(int millis){
    try {
      Thread.sleep(millis);
    }
    catch (InterruptedException ex) {
    }
  }

  /**
   * when a user log-in using user id and password, this function to be called to verify
   * the password. now only one user and one password supported (JEye as the only user)
   * @param user_id String
   * @param password String
   * @return String
   */
  public static String validate(String user_id, String password)  throws InvalidateUser{
    String supposedU=Configs.getJEyeUserID();
    //read the supposed password from properties file, it is encryped
    String supposedP=Configs.getJEyePassword();

    if(!user_id.equals(supposedU)){
      delay(500);
      throw new InvalidateUser("Wrong User ID");
    }

    if(alreadyLogged(user_id)){
      delay(500);
      throw new InvalidateUser("User Already Logged In");
    }


    String decrypedPwd;
    try {
      //decrype supposed password into plain text
    	ItptEncoder itptEnc = new ItptEncoder();
//    	supposedP = itptEnc.decode(supposedP);
      supposedP = GlobalVars._cipherOwn.decrypt(supposedP);
      //decryped passed-in password (the one from JEye) into plain text
      decrypedPwd = GlobalVars._cipherCommon.decrypt(password);
//      decrypedPwd = itptEnc.decode(password);
    }
    catch (Exception e) {
      log.error(e);
      delay(500);
      throw new InvalidateUser("Password Decryped Failure, Msg="+e.getMessage());
    }

    if(!decrypedPwd.equals(supposedP)){
      delay(500);
      throw new InvalidateUser("Wrong Password");
    }

    //put timestamp of the login time
    UserLogInfo info=new UserLogInfo();
    info._loggin_time=System.currentTimeMillis();
    info._ping_time=info._loggin_time;

    info._session_id=String.valueOf(Math.random()).substring(2);
    info._user_id=user_id;

    synchronized(_map){
      _map.put(info._session_id, info);
    }
    return info._session_id;
  }

  /**
   * to get user information for a given session id
   * @param session_id String
   * @return UserLogInfo
   */
  public static UserLogInfo getUserLogInfo(String session_id) {
    synchronized(_map){
      return (UserLogInfo) _map.get(session_id);
    }
  }

  /**
   * to prevent user from duplicate log in
   * @param user_id String
   * @return boolean
   */
  private static boolean alreadyLogged(String user_id) {
    synchronized(_map){
      Iterator it = _map.values().iterator();
      while (it.hasNext()) {
        UserLogInfo info = (UserLogInfo) it.next();
        if (user_id.equals(info._user_id)) {
          log.info("UserValidate, User Already Log In For User ID=" +
                           info._user_id);
          return true;
        }
      }
      return false;
    }
  }

  /**
   * a session id will time out when a user idles for a long time (defined in _session_timeout)
   */
  public static void removeTimeoutSessionID() {
    long currentTime=System.currentTimeMillis();

    synchronized(_map){
      if(_map.size()==0){//no use logged in means JEye is now down
        GlobalVars.setJEyeBAD();
      }
      else{//some user logged in, see if it is timeout
        Iterator it = _map.values().iterator();
        while (it.hasNext()) {
          UserLogInfo info = (UserLogInfo) it.next();
          if (currentTime - info._ping_time > _session_timeout) {
           log.info("UserValidate, Timeout Found For Session ID=" +
                             info._session_id + ", User ID=" + info._user_id);
            it.remove();
            GlobalVars.setJEyeBAD();
          }
        }
      }
    }
  }
}
