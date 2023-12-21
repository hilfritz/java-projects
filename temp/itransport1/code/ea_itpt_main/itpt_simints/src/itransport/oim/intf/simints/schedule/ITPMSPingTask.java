package itransport.oim.intf.simints.schedule;

import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;
import itransportITPMS.ITPMS_itransport_Interface;
import itransportITPMS.ITPMS_itransport_InterfaceHelper;

import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;
import org.omg.CosNaming.NamingContextPackage.NotFound;

public class ITPMSPingTask extends SchedJob {
    
    static int sessionID = -1;
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public void exec() {
        
        try {
            ITPMS_itransport_Interface intf = ITPMS_itransport_InterfaceHelper.narrow(CorbaUtil
                    .getCorbaObject(PropertiesUtil.getApplicationProperty("itransport.itpmsintf.contextName")));
            
            if (sessionID < 0) {
                log.info("Logging in ..");
                sessionID = intf.ST_ITPT_Login(PropertiesUtil.getApplicationProperty("itransport.itpmsintf.login"),
                        PropertiesUtil.getApplicationProperty("itransport.itpmsintf.password"), 0l, 0l);
                log.info("SessionID=" + sessionID);
            }
            
            int res = intf.ST_ITPT_Ping(sessionID);
            if (res < 0) {
                log.info("Ping Failed with result " + res);
                sessionID = -1;
            }
            
        } catch (OBJECT_NOT_EXIST ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
            sessionID = -1;
            
        } catch (NotFound ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
        } catch (Exception ex) {
            log.error("Ping Failed !", ex);
            sessionID = -1;
        }
    }
    
}
