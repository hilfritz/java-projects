package itransport.oim.intf.ts.server;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.ActionHelper;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.PropertiesTSIntf;

import org.apache.log4j.Logger;

/**
 * <p>Title: RunnableNamingServiceMonitor</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableNamingServiceMonitor: Runnable interface for checking status of
 * itpt & TS name servers<p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed NamingServiceCheckThread to RunnableNamingServiceMonitor
 * 1.1        20050920  TMY       Added description for class
 */

public class RunnableNamingServiceMonitor
    extends AbstractRunnable {
    private static Logger log = Logger.getLogger(RunnableNamingServiceMonitor.class);

    private long _sleepTime = 0L;

//    private final static String STOP_MESSAGE = "[-Thread-]NamingServiceCheckThread has been stopped by another thread";
//    private final static String START_MESSAGE = "[-Thread-]NamingServicCheckThread Started";

    public void run() {
        log.info("Thread Start.");
        Link link = null;

        mainLoop:
        while (true) {
            try {
                this.startWaiting();

                try {
                    this._sleepTime = PropertiesTSIntf.getCPerioConnect();
                    Thread.sleep(_sleepTime);
                }
                catch (InterruptedException ex) {
                    log.warn("Sleep interrupted.");
                }

                try {
                    log.info("Check ITPT naming service Start.");
                    ActionHelper.checkNameServerITPT();
                    log.info("Check ITPT naming service End.");
                }
                catch (Exception ex) {
                    log.error("Check ITPT naming service Error.", ex);
                    try {
                        link = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
                        link.setLinkStatus(false);
                    }
                    catch (Exception inside) {
                    }
                    throw ex;
                }

                try {
                    log.info("Check TS naming service Start.");
                    ActionHelper.checkNameServerTS();
                    log.info("Check TS naming service End.");
                }
                catch (Exception ex) {
                    log.error("Check TS naming service Error.", ex);
                    try {
                        link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
                        link.setLinkStatus(false);
                    }
                    catch (Exception inside) {
                    }
                    throw ex;
                }

                if (super.isStop()) {
                    break mainLoop;
                }
            }
            catch (Exception ex) {
                log.error("Error.", ex);
            }
        }
        log.error("Thread End.");
    }
}