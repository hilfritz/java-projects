package itransport.oim.intf.simints;

import itransport.oim.intf.simints.corba.util.CorbaUtil;
import itransport.oim.intf.simints.corba.util.SimCorbaService;
import itransport.utils.PropertiesUtil;

import java.util.Properties;

import org.apache.log4j.Logger;

public class SimintsMain {
    private static final Logger log = Logger.getLogger(SimintsMain.class);
    
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        
        try {
            PropertiesUtil.initApplicationProperties(args[0], props);
        } catch (Exception e) {
            log.error("Error loading properties", e);
            System.exit(0);
        }
        
        // Init Corba Servants
        String[] servants = PropertiesUtil.getApplicationProperty("servants.list").split(",");
        for (final String servant : servants) {
            
            new Thread() {
                @Override
                public void run() {
                    try {
                        log.info("Statring servant for " + servant);
                        SimCorbaService service = new SimCorbaService(servant);
                        service.register();
                        service.run();
                    } catch (Exception e) {
                        log.error("Error starting servant for " + servant, e);
                        
                    }
                };
            }.start();
            
        }
        
        Thread.sleep(10000);
        // Init Corba EventChannels
        String[] channels = PropertiesUtil.getApplicationProperty("channels.list").split(",");
        log.info("Creating " + channels.length + " channels and push suppliers");
        CorbaUtil.createPushSuppliers(channels);
        
    }
    
}
