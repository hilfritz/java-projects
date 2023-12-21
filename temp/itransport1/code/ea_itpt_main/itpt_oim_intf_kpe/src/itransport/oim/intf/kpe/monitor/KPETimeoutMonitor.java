package itransport.oim.intf.kpe.monitor;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.kpe.security.UserInfo;
import itransport.oim.intf.kpe.util.KPEProperties;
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

public class KPETimeoutMonitor extends AbstractRunnable {
    private final static Logger log = Logger.getLogger(KPETimeoutMonitor.class);
    private final int sessionID;
    private final itransport.oim.intf.kpe.security.SecurityManager manager;
    
    public KPETimeoutMonitor(int sessionID) {
        this.sessionID = sessionID;
        manager = itransport.oim.intf.kpe.security.SecurityManager.getInstance();
    }
    
    @Override
    public void run() {
        final Object lock = LockFactory.getKPETimeoutLock();
        UserInfo user = null;
        long timeout = KPEProperties.getKPETimeout();
        user = manager.getSession(sessionID);
        if (user != null) {
            // if it is not ping timeout then loop
            while (!KPEUtil.isTimeout(user.getLastAccess(), timeout)) {
                if (this.isStop()) {
                    log.info("[KPETimeoutMonitor]KPETimeoutMonitor stopped by another thread");
                    return;
                }
                synchronized (lock) {
                    try {
                        lock.wait(timeout);
                    } catch (Exception ex) {
                        log.debug("[KPETimeoutMonitor]Thread Error", ex);
                    }
                }
            }
            
            manager.removeSession(sessionID);
            log.info("[KPETimeoutMonitor]session timeout, sessionID = " + sessionID);
        }
    }
}