package itransport.oim.intf.simints.schedule;

import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NamingContextPackage.NotFound;

import UMH.UMH_ITPT;
import UMH.UMH_ITPTHelper;

public class UMHPingTask extends SchedJob {
    
    static boolean loggedIn = false;
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public void exec() {
        
        try {
            UMH_ITPT intf = UMH_ITPTHelper.narrow(CorbaUtil.getCorbaObject(PropertiesUtil
                    .getApplicationProperty("itransport.umhintf.contextName")));
            
            if (!loggedIn) {
                log.info("Logging in ..");
                loggedIn = intf.UMH_ITPT_LOGIN(PropertiesUtil.getApplicationProperty("itransport.umhintf.login"),
                        PropertiesUtil.getApplicationProperty("itransport.umhintf.password"));
                log.info("loggedIn=" + loggedIn);
            }
            
            if (loggedIn) {
                loggedIn = intf.UMH_ITPT_PING();
                if (!loggedIn) {
                    log.info("Ping Failed!");
                }
            }
            
        } catch (NotFound ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
            loggedIn = false;
            
        } catch (Exception ex) {
            log.error("Ping Failed !", ex);
            loggedIn = false;
        }
    }
    
}
