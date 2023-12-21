package itransport.sysaw.app;

import itransport.sysaw.utils.SYSAWPpty;
import org.apache.log4j.Logger;

public class CorbaWatchDog extends Thread {

    private static final Logger LOG = Logger.getLogger(CorbaWatchDog.class);
    private static CorbaWatchDog instance;
    public static boolean corbaTimInitSuccess;
    public static boolean corbaOieInitSuccess;

    private CorbaWatchDog() {
    }

    public static CorbaWatchDog getInstance() {
        if (instance == null) {
            instance = new CorbaWatchDog();
        }
        return instance;
    }

    @Override
    public void run() {
        LOG.info("Corba watch dog started...");
        while (true) {
            try {
                if (!corbaTimInitSuccess) {
                    LOG.debug("Corba first time init failed. Trying to re-initialize...");
                    corbaTimInitSuccess = TimCorbaClient.getInstance().init();
                } else if (!TimCorbaClient.getInstance().getCorbaStatus()) {
                    LOG.debug("Corba server not available. Trying to re-initialize...");
                    TimCorbaClient.getInstance().init();
                }
            } catch (Exception ex) {
                LOG.error("Error in CorbaWatchDog.run thread", ex);
            }

            try {
                if (!corbaOieInitSuccess) {
                    LOG.debug("Corba first time init failed. Trying to re-initialize...");
                    corbaOieInitSuccess = OieCorbaClient.getInstance().init();
                } else if (!OieCorbaClient.getInstance().getCorbaStatus()) {
                    LOG.debug("Corba server not available. Trying to re-initialize...");
                    OieCorbaClient.getInstance().init();
                }
            } catch (Exception ex) {
                LOG.error("Error in CorbaWatchDog.run thread", ex);
            }

            try {
                CorbaWatchDog.sleep(SYSAWPpty.corbaStatusCheckInterval * 1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }

        }
    }
}
