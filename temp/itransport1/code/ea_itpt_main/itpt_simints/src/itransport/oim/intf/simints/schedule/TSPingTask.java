package itransport.oim.intf.simints.schedule;

import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NamingContextPackage.NotFound;

import TS2IT.sendITObject;
import TS2IT.sendITObjectHelper;

public class TSPingTask extends SchedJob {
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public void exec() {
        
        try {
            sendITObject intf = sendITObjectHelper.narrow(CorbaUtil.getCorbaObject(PropertiesUtil
                    .getApplicationProperty("itransport.tsintf.contextName")));
            
            intf.sendPing();
            
        } catch (NotFound ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
            
        } catch (Exception ex) {
            log.error("Ping Failed !", ex);
        }
    }
    
}
