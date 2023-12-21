package itransport.oim.intf.ers;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class WatchDog_OIConnection {

  public static void init() {
    Thread d = new Thread("WatchDog_OIConnection") {
      int sleepTime = Configs.getOI_CONN_Checking_Period();

      public void run() {
        while (!GlobalVars.exit) {
          try {
            sleep(sleepTime * 1000);
            if(CorbaClientOI.firstEstablished == false)
              CorbaClientOI.ERS_OI_Ping();
          }
          catch (InterruptedException ex) {
          }catch (Exception e) {
          }
        }
      }
    };
    d.start();
  }
}
