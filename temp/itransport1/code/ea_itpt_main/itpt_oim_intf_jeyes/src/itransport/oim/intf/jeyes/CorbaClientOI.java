package itransport.oim.intf.jeyes;

import itransport.oim.oie.corba.JEye3_OI_InterfaceHelper;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

/**
 * <p>Title: </p>
 * <p>Description: The class is the client of OIEngine</p>
 * <p>Copyright: Copyright (c) 2004-2005</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class CorbaClientOI {
  private static itransport.oim.oie.corba.JEye3_OI_Interface _intf = null;
  private static boolean _ready = false;
  private static Logger log = Logger.getLogger(CorbaClientOI.class);

  public static boolean isReady() {
    return _ready;
  }

  public static void setReady(boolean ready) {
    _ready = ready;
  }

  public static boolean init() {
    log.info("Init CorbaClientOI");
    String fullname = null;
    try {
      NamingContextExt context = GlobalVars.getNamingContext();

      //we can also resolve the name in one step:
      fullname = Configs.getProjectContextName() + "/" +
          Configs.getOIContextName() + "/" +
          Configs.getJEYE_OIInterfaceName();

      NameComponent[] ns_fullname = context.to_name(fullname);
      org.omg.CORBA.Object obj = context.resolve(ns_fullname);

      _intf = JEye3_OI_InterfaceHelper.narrow(obj);
      _intf.J3O_Ping(GlobalVars.getJEyeStatus());

      _ready = true;
      log.info("Init CorbaClientOI success:" + fullname);
    }
    catch (Exception e) {
      _ready = false;
      log.error(e);
    }
    return _ready;
  }

  public static int J3O_Ping(int status) {
    if (_ready) {
      try {
        return _intf.J3O_Ping(status);
      }
      catch (Exception e) {
        _ready = false;
        log.error(e);
        return GlobalVars.RETURN_FAILED;
      }
    }
    else {
      log.info("CorbaClientOI not Ready");
      return GlobalVars.RETURN_FAILED;
    }
  }

  public static int J3O_AlarmNew(itransport.Tech_Alarm_JEYE fault) {
    if (_ready) {
      try {
        return _intf.J3O_AlarmNew(fault);
      }
      catch (Exception e) {
        _ready = false;
        log.error(e);
        return GlobalVars.RETURN_FAILED;
      }
    }
    else {
      log.info("CorbaClientOI not Ready");
      return GlobalVars.RETURN_FAILED;
    }
  }

  public static int J3O_AlarmClear(itransport.Tech_Alarm_JEYE fault) {
    if (_ready) {
      try {
        return _intf.J3O_AlarmClear(fault);
      }
      catch (Exception e) {
        _ready = false;
        log.error(e);
        return GlobalVars.RETURN_FAILED;
      }
    }
    else {
      log.info("CorbaClientOI not Ready");
      return GlobalVars.RETURN_FAILED;
    }
  }

  public static int J3O_GetCurrentJeyeAlarms(itransport.
                                             Tech_Alarm_JEYE_SeqHolder faultSeq) {
    if (_ready) {
      try {
        return _intf.J3O_GetCurrentJeyeAlarms(faultSeq);
      }
      catch (Exception e) {
        _ready = false;
        log.error(e);
        return GlobalVars.RETURN_FAILED;
      }
    }
    else {
      log.info("CorbaClientOI not Ready");
      return GlobalVars.RETURN_FAILED;
    }
  }
}
