package itransport.oim.intf.ts.bao;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.PropertiesTSIntf;

import org.apache.log4j.Logger;

/**
 * <p>Title: RunnableExtLinkStatusMonitor</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableExtLinkStatusMonitor: Runnable interface for checking status of
 * external link (link between TS and TS Intf)</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed LinkStatusCheckThread to RunnableExtLinkStatusMonitor
 * 1.1        20050919  TMY       Added description to class
 */

public class RunnableExtLinkStatusMonitor
    extends AbstractRunnable {

    private static Logger log = Logger.getLogger(RunnableExtLinkStatusMonitor.class);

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
                //ActionHelper.linkStatusCheck();
                Link link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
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