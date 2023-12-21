package itransport.oim.intf.kpe.util;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 *
 * Modified by Yang xiaobo November 2005
 */

public class RecommendActionHelper {
  private RecommendActionHelper() {
  }

  /**
   * convert actionTaken from boolean to short. If true return 1, then 0 <p>
   *
   * @param actionTaken boolean
   * @return short
   * */
  public static short getActionTaken(boolean actionTaken){
    if(actionTaken) return Constant.SUCCESS ;
    return Constant.FAILURE;
  }

  /**
   * convert actionTaken from short to boolean. If 0 return false, 1 then true <p>
   *
   * @param actionTaken short
   * @return boolean
   * */
  public static boolean getActionTaken(short actionTaken){
    switch(actionTaken){
      case Constant.TRUE_VALUE :
        return true;
      case Constant.FALSE_VALUE :
        return false;
      default :
        return false;
    }
  }
}