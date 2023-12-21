package itransport.oim.intf.ts.server;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.PropertiesTSIntf;

import org.apache.log4j.Logger;

/**
 * <p>Title: RunnableIntLinkStatusMonitor</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableIntLinkStatusMonitor: Runnable interface for checking status of
 * internal link (between TS Intf & OIE)</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed OIELinkCheckThread to RunnableIntLinkStatusMonitor
 * 1.1        20050919  TMY       Added description to class
 */

public class RunnableIntLinkStatusMonitor
    extends AbstractRunnable {

    private static Logger log = Logger.getLogger(RunnableIntLinkStatusMonitor.class);

//    private final static String STOP_MESSAGE = "[-Thread-]RunnableIntLinkStatusMonitor has been stopped by another thread";
//    private final static String INTERRUPTED_MESSAGE = "[-Thread-]RunnableIntLinkStatusMonitor Interrupted";
    /**
     * if _stop is true, this thread will be stopped.
     * */
    public void run() {
        log.info("Thread Start.");
        long sleepTime = 0L;

        mainLoop:
        while (true) {
            this.startWaiting();
            try {
                sleepTime = PropertiesTSIntf.getCPerioPing();
                Thread.sleep(sleepTime);
            }
            catch (InterruptedException ex) {
                log.warn("Sleep interrupted.");
            }

            try {
                Link link = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
                link.check();
            }
            catch (Exception ex) {
                log.error("Error.", ex);
            }

            if (super.isStop()) {
                break mainLoop;
            }
        }
        log.info("Thread End.");
    }
}