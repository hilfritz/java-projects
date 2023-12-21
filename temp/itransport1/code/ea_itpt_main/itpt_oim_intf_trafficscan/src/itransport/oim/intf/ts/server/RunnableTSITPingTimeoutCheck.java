package itransport.oim.intf.ts.server;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.ITTSUtil;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.oim.intf.ts.util.TimerHelper;

import org.apache.log4j.Logger;

/**
 * <p>Title: RunnableTSITPingTimeoutCheck</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableTSITPingTimeoutCheck: Runnable interface for checking TS->IT Ping timeout</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed TimeoutCheckThread to RunnableTSITPingTimeoutCheck
 * 1.1        20050920  TMY       Added description for class
 */

public class RunnableTSITPingTimeoutCheck
    extends AbstractRunnable {
    private static Logger log = Logger.getLogger(RunnableTSITPingTimeoutCheck.class);

    public void run() {
        log.info("Thread Start.");
        final Object lock = ITTSUtil.getLockPingTimeout();

        mainLoop:
        while (true) {
            this.startWaiting();
            //if it is not ping timeout then loop
            while (!TimerHelper.isPingTimeout()) {
                synchronized (lock) {
                    try {
                        lock.wait(PropertiesTSIntf.getCPerioPingTimeout());
                    }
                    catch (Exception ex) {
                        log.error("Error.", ex);
                    }
                }
            }

            if (super.isStop()) {
                break mainLoop;
            }

            //set IT_TS_LINK down
            try {
                log.warn("TS-IT ping timed out.");
                LinkManager.getInstance().getLink(Constant.IT_TS_LINK).setLinkStatus(false);
                this.setWaiting(true);
            }
            catch (LinkManagerException linkEx) {
                log.error("Error.", linkEx);
            }
        }
        log.info("Thread End.");
    }
}