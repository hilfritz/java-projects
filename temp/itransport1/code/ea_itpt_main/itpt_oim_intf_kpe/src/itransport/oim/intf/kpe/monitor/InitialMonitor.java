package itransport.oim.intf.kpe.monitor;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.KPEProperties;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * This class is a monitor only for informing oie the data is ready now
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class InitialMonitor extends AbstractRunnable {
    public InitialMonitor() {
    }
    
    private final static Logger log = Logger.getLogger(InitialMonitor.class);
    
    @Override
    public void run() {
        try {
            synchronized (this) {
                wait(KPEProperties.getInitialDelayTime());
            }
        } catch (InterruptedException ex) {
            log.debug("[InitialMonitor] error", ex);
        }
        
        BeanFactory.getOIEITClient().Data_Ready();
    }
}