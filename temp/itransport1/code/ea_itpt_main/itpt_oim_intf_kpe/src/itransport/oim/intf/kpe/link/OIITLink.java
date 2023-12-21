package itransport.oim.intf.kpe.link;

import itransport.oim.intf.kpe.ServiceLocator;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.oie.corba.KPE_OI_Interface;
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
 * @author Tao Xuesong Yang xiaobo 2006
 * @version 1.0
 */

public class OIITLink extends Link {
    private final static Object lock = new Object();
    
    private final static String CONNECT_OIE_FAIL = "[OIITLink]Obtain OIEngine Reference failure, to try connecting again";
    private final static String OBTAIN_REF_START = "[OIITLink]Obtain OIEngine Reference started";
    private final static String OBTAIN_REF_END = "[OIITLink]Obtain OIEngine Reference end";
    
    private final static String OIIT_START_MESSAGE = "[OIITLink]OI_IT_LINK build started";
    private final static String OIIT_END_MESSAGE = "[OIITLink]OI_IT_LINK build end";
    
    private final static Logger log = Logger.getLogger(OIITLink.class);
    
    /**
     * abstract method, to check the link
     * */
    @Override
    public void check() {
        try {
            BeanFactory.getOIEITClient().Ping();
        } catch (Exception ex) {
            log.error("[OIITLink]check() error", ex);
            this.setLinkUp(false);
        }
    }
    
    /**
     * abstract method, to build a new link
     * 
     * @exception LinkException
     * */
    @Override
    public void build() throws LinkException {
        throw new UnsupportedOperationException(Link.UNSUPPORTED_OPERATION);
    }
    
    /**
     * abstract method, to shutdown the existing link
     * */
    @Override
    public void shutdown() {
        throw new UnsupportedOperationException(Link.UNSUPPORTED_OPERATION);
    }
    
    /**
     * if the _up is false that means the link is down already.
     * <p>
     * this system will set initialized true
     * 
     * @param _up
     *            boolean
     * */
    @Override
    public synchronized void setLinkUp(boolean _up) {
        if (this.linkUp == _up)
            return;
        
        if (_up)
            LinkHandler.oiITLinkUp();
        else
            LinkHandler.oiITLinkDown();
        
        this.linkUp = _up;
    }
    
    /**
     * link start up, the following is steps :
     * <p>
     * 1. obtain remote object reference.
     * 
     * Creating and initializing the ORB ...
     * 
     * Regestering server implementation with ORB...
     * 
     * Binding server implementation to name service ... Obtain a reference to the root context of the Name service;
     * Bind a context called "xxxx" to the root context;
     * 
     * Bind the context to root,and assign xxxContext to it: If the context alerady exists, this exception will be
     * raised. in this case,just resolve the name and assign xxxContext to the object returned
     * 
     * Bind object to name in the xxx context.
     * 
     * Waiting for invocations from clients ...
     * 
     * 2. send ping
     * */
    @Override
    public void startup() {
        synchronized (lock) {
            if (this.isLinkUp())
                return;
            
            log.info(OIIT_START_MESSAGE);
            /* obtarins the OIEngine reference from Name Server */
            KPE_OI_Interface kpeOIInterface = null;
            while (true) {
                // KPECorbaUtil.destroyITNaming();
                while (true) {
                    log.info(OBTAIN_REF_START);
                    try {
                        ServiceLocator.getInstance().clear(); // clear all object reference in cache
                        kpeOIInterface = locator.getKPE_OI_Interface();
                        log.info(OBTAIN_REF_END);
                        break;
                    } catch (Exception ex) {
                        log.error(CONNECT_OIE_FAIL, ex);
                        KPEUtil.sleep(KPEProperties.getOIERetryInterval());
                    }
                }
                
                try {
                    /* ping OIEngine */
                    log.info(Constant.IT_OI_DIRECTION + " trying to connect to OI Engine...");
                    kpeOIInterface.KO_Ping();
                    log.info(Constant.IT_OI_DIRECTION + " OI Engine is connected");
                    break;
                } catch (Exception ex) {
                    log.error(Constant.IT_OI_DIRECTION + " connect to OI Engine fail, retrying...", ex);
                    KPEUtil.sleep(KPEProperties.getOIERetryInterval());
                }
            }
            
            this.setLinkUp(true);
            log.info(OIIT_END_MESSAGE);
        }
    }
}