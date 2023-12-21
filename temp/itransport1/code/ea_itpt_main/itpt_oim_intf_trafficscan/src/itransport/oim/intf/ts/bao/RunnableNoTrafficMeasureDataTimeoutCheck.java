package itransport.oim.intf.ts.bao;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.util.ActionHelper;

import org.apache.log4j.Logger;

/**
 * <p>Title: RunnableNoTrafficMeasureDataTimeoutCheck</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableNoTrafficMeasureDataTimeoutCheck: Runnable interface for checking
 * whether traffic measure data is received before the pre-defined timeout</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed IdleCheckThread to RunnableNoTrafficMeasureDataTimeoutCheck
 * 1.1        20050920  TMY       Added description for class
 */

public class RunnableNoTrafficMeasureDataTimeoutCheck
    extends AbstractRunnable {
    private static Logger log = Logger.getLogger(RunnableNoTrafficMeasureDataTimeoutCheck.class);

    /**
     * if the jvm doesn't support the volatile feature, can update this code by adding a
     * new locked object and two accessor method to access the timeout variable
     * */
    private long _timeout = 0L;

//    private final static String STOP_MESSAGE = "[-Thread-]RunnableNoTrafficMeasureDataTimeoutCheck has been stopped by another thread";
//    private final static String INTERRUPTED_MESSAGE = "[-Thread-]RunnableNoTrafficMeasureDataTimeoutCheck Interrupted";

    /**
     * if _stop is true, this thread will be killed.
     * */
    public void run() {
        log.info("Thread Start.");
        long sleepTime = 10000L;

        mainLoop:
        while (true) {
            this.startWaiting();

            try {
                ActionHelper.checkNoTrafficMeasureData();
            }
            catch (Exception ex) {
                log.error("Error.", ex);
            }

            if (super.isStop()) {
                break mainLoop;
            }

            try {
                Thread.sleep(sleepTime);
            }
            catch (InterruptedException ex) {
                log.warn("Sleep interrupted.");
            }
        }
        log.warn("Thread End.");
    }
}
