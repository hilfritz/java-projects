package itransport.oim.intf.simints.schedule.glide;

import itransport.oim.intf.simints.corba.notify.CorbaPushSupplier_VN;
import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.utils.run.Sched.SchedJob;

import java.util.Random;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;

public class Glide_DCChannel_Task extends SchedJob {
    
    private final Logger log = Logger.getLogger(this.getClass());
    private final String channel = "DetectorCountEventChannel";
    
    private final Random rand = new Random();
    
    @Override
    public void exec() {
        
        try {
            CorbaPushSupplier_VN push = CorbaUtil.getPushSupplier(channel);
            if (push == null) {
                log.info("PushSupplier for channel " + channel + " does not exist.");
            } else {
                
                SCATS.SiteDetectorCountStruct siteDC = new SCATS.SiteDetectorCountStruct();
                siteDC.siteId = (short) rand.nextInt(200);
                siteDC.detCounts = new SCATS.DetectorCountStruct[3];
                
                for (int i = 0; i < siteDC.detCounts.length; i++) {
                    siteDC.detCounts[i] = new SCATS.DetectorCountStruct();
                    siteDC.detCounts[i].detCount = (short) rand.nextInt(2047);
                    siteDC.detCounts[i].detId = (byte) rand.nextInt(3);
                }
                
                log.info("Sending object :" + siteDC);
                Any any = CorbaUtil.getOrbNotification().create_any();
                SCATS.SiteDetectorCountStructHelper.insert(any, siteDC);
                push.push(any);
            }
            
        } catch (Exception e) {
            log.error("Error encountered:", e);
        }
    }
    
}
