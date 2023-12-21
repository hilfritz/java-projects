package itransport.oim.intf.kpe.link;

import itransport.library.corba.RemoteService;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.utils.exception.LinkException;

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

public class ITOILink extends Link {
    private RemoteService service = null;
    private static boolean _ready = false;
    
    private final static Object lock = new Object();
    private final static Object blockLock = new Object();
    
    private final static String START_MESSAGE = "[ITOILink]Register OI_KPE_Interface Corba Servant into IT Name Server started";
    private final static String END_MESSAGE = "[ITOILink]Register OI_KPE_Interface Corba Servant into IT Name Server end";
    private final static String FAIL_MESSAGE = "[ITOILink]Register OI_KPE_Interface Corba Servant into IT Name Server failure";
    private final static String ITOI_START_MESSAGE = "[ITOILink]IT_OI_LINK build started";
    private final static String ITOI_END_MESSAGE = "[ITOILink]IT_OI_LINK build end";
    
    private final static Logger log = Logger.getLogger(ITOILink.class);
    
    /**
     * abstract method, to check the link
     * */
    @Override
    public void check() {
    }
    
    /**
     * abstract method, to build a new link
     * 
     * @exception LinkException
     * */
    @Override
    public void build() throws LinkException {
        try {
            log.info(START_MESSAGE);
            /* destroy IT Naming Service Object */
            KPECorbaUtil.destroyITNaming();
            service = KPECorbaUtil.getITNamingService();
            service.register();
            /* set _ready as true and notify all waiting threads in this object */
            synchronized (blockLock) {
                _ready = true;
                blockLock.notifyAll();
            }
            
            log.info(END_MESSAGE);
            service.run();
        } catch (Exception ex) {
            log.info(FAIL_MESSAGE);
            throw new LinkException(ex);
        }
    }
    
    /**
     * abstract method, to shutdown the existing link
     * */
    @Override
    public void shutdown() {
        this.setLinkUp(false);
    }
    
    /**
     * if the _up is false that means the link is down already.
     * <p>
     * if the link status is not changed, just ignore it
     * 
     * @param _up
     *            boolean
     * */
    @Override
    public synchronized void setLinkUp(boolean _up) {
        if (this.linkUp == _up)
            return;
        if (_up)
            LinkHandler.itOILinkUp();
        else
            LinkHandler.itOILinkDown();
        
        this.linkUp = _up;
    }
    
    /**
     * link start up
     * */
    @Override
    public void startup() {
        synchronized (lock) {
            if (this.isLinkUp())
                return;
            
            log.info(ITOI_START_MESSAGE);
            
            /* starting to build link */
            this.startLinkBuild();
            
            /* if orb not ready then thread will wait here till it is ready */
            synchronized (blockLock) {
                while (!_ready) {
                    try {
                        blockLock.wait();
                    } catch (InterruptedException interrupted) {
                        log.error("[ITOILink]thread interrupted", interrupted);
                    }
                }
                _ready = false;
            }
            
            // send ping to OIE
            // BeanFactory.getOIEITClient().Ping();
            this.setLinkUp(true);
            
            log.info(ITOI_END_MESSAGE);
        }
    }
    
    /**
     * start a thread to build link
     * */
    private void startLinkBuild() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        build();
                        break;
                    } catch (Exception ex) {
                        log.debug("[ITOILink]startLinkBuild() error", ex);
                        KPEUtil.sleep(KPEProperties.getITRetryInterval());
                    }
                }
            }
        }).start();
    }
}