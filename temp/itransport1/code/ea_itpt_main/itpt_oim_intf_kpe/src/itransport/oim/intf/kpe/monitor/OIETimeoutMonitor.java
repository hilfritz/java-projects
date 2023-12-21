package itransport.oim.intf.kpe.monitor;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.kpe.link.Link;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.intf.kpe.util.LockFactory;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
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

public class OIETimeoutMonitor extends AbstractRunnable {
    public OIETimeoutMonitor() {
    }
    
    private final static Logger log = Logger.getLogger(OIETimeoutMonitor.class);
    
    @Override
    public void run() {
        final Object lock = LockFactory.getOIETimeoutLock();
        
        long timeout = 0L; // retrieve from properties file
        while (true) {
            this.startWaiting();
            // if it is not ping timeout then loop
            while (!KPEUtil.isOIPingTimeout()) {
                synchronized (lock) {
                    try {
                        lock.wait(timeout);
                    } catch (Exception ex) {
                        log.debug("[OIETimeoutMonitor]Thread Error", ex);
                    }
                }
            }
            try {
                if (this.isStop()) {
                    log.info("[OIETimeoutMonitor] has been stopped by another thread");
                    return;
                }
                // if ping timeout, the System will treat it as link between oie and interface down
                Link link = LinkManager.getInstance().getLink(Constant.OI_IT_LINK);
                link.setLinkUp(false);
                this.setWaiting(true);
            } catch (Exception ex) {
                log.debug("[OIETimeoutMonitor]thread error", ex);
            }
        }
    }
}