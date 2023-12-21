package itransport.oim.intf.simints.schedule.ea;

import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;
import itransportEA.EA_itransport_Interface;
import itransportEA.EA_itransport_InterfaceHelper;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NamingContextPackage.NotFound;

public class EA_End_Of_InitialSending_Task extends SchedJob {
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public void exec() {
        
        try {
            EA_itransport_Interface intf = EA_itransport_InterfaceHelper.narrow(CorbaUtil.getCorbaObject(PropertiesUtil
                    .getApplicationProperty("itransport.eaintf.contextName")));
            
            intf.EA_ITPT_End_Of_InitialSending(EAPingTask.sessionID);
            
        } catch (NotFound ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
            
        } catch (Exception ex) {
            log.error("Failed !", ex);
        }
        
    }
    
}
