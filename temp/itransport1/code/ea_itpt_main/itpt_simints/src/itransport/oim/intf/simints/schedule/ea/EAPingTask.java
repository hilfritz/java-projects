package itransport.oim.intf.simints.schedule.ea;

import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;
import itransportEA.EA_itransport_Interface;
import itransportEA.EA_itransport_InterfaceHelper;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NamingContextPackage.NotFound;

public class EAPingTask extends SchedJob {
    
    public static int sessionID = -1;
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public void exec() {
        
        try {
            EA_itransport_Interface intf = EA_itransport_InterfaceHelper.narrow(CorbaUtil.getCorbaObject(PropertiesUtil
                    .getApplicationProperty("itransport.eaintf.contextName")));
            
            if (sessionID < 0) {
                log.info("Logging in ..");
                sessionID = intf.EA_ITPT_Login(PropertiesUtil.getApplicationProperty("itransport.eaintf.login"),
                        PropertiesUtil.getApplicationProperty("itransport.eaintf.password"), 0l, 0l);
                log.info("SessionID=" + sessionID);
            }
            
            int res = intf.EA_ITPT_Ping(sessionID);
            if (res < 0) {
                log.info("Ping Failed with result " + res);
                sessionID = -1;
            }
            
        } catch (NotFound ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
            
        } catch (Exception ex) {
            log.error("Ping Failed !", ex);
            sessionID = -1;
        }
    }
    
}
