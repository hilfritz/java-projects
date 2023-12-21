package itransport.oim.intf.kpe.link;

import itransport.oim.intf.kpe.util.BeanFactory;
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

public class KPEITLink extends Link {
    // private RemoteService service = KPECorbaUtil.getKPEIORService();
    private final static Object lock = new Object();
    
    private final static String KPEIT_START_MESSAGE = "[KPEITLink]KPE_IT_LINK build started";
    private final static String KPEIT_END_MESSAGE = "[KPEITLink]KPE_IT_LINK build end";
    private final static String KPEIT_FAIL_MESSAGE = "[KPEITLink]KPE_IT_LINK build failure";
    
    private final static Logger log = Logger.getLogger(KPEITLink.class);
    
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
            LinkHandler.kpeITLinkUp();
        else
            LinkHandler.kpeITLinkDown();
        this.linkUp = _up;
    }
    
    /**
     * link start up
     * */
    /*
     * public void startup(){ synchronized(lock){ if (this.isLinkUp()) return; log.info(KPEIT_START_MESSAGE);
     * ITransport_KPE_Interface _interface = null; int _sessionID = 0; String userName = null; String password = null;
     * 
     * while (true) { try { log.info("[KPEITLink]narrow() ITransport_KPE_Interface servant started, IOR file path=" +
     * KPEProperties.getKpeItpmsIor()); org.omg.CORBA.Object object =
     * KPECorbaUtil.lookup(KPEProperties.getKpeItpmsIor(), KPECorbaUtil.getClientORB()); _interface =
     * ITransport_KPE_InterfaceHelper.narrow(object); //unchecked_narrow(object);
     * log.info("[KPEITLink]narrow() ITransport_KPE_Interface servant end"); log.info("[KPEITLink]login() started");
     * userName = KPEProperties.getKPEInterfaceUserName(); password = KPEProperties.getKPEInterfacePassword();
     * _sessionID = _interface.login(userName, password);
     * 
     * BeanFactory.getKPEITClient().sessionID = _sessionID; log.info("[KPEITLink]login() end, sessionID=" + _sessionID);
     * break; }catch(Exception ex){ log.info(KPEIT_FAIL_MESSAGE, ex); KPEUtil.sleep(KPEProperties.getLoginInterval()); }
     * } this.setLinkUp(true); log.info(KPEIT_END_MESSAGE); } }
     */
    /**
     * link start up
     * */
    @Override
    public void startup() {
        synchronized (lock) {
            if (this.isLinkUp())
                return;
            log.info(KPEIT_START_MESSAGE);
            
            while (true) {
                try {
                    log.info("[KPEITLink] startup() ITransport_KPE_Interface servant started, IOR file path="
                            + KPEProperties.getKpeItpmsIor());
                    
                    int sessionID = BeanFactory.getKPEITClient().login();
                    if (sessionID != -1) {
                        KPEUtil.sleep(KPEProperties.getLoginInterval());
                        break;
                    }
                    
                } catch (Exception ex) {
                    log.error(KPEIT_FAIL_MESSAGE, ex);
                    KPEUtil.sleep(KPEProperties.getLoginInterval());
                }
            }
            this.setLinkUp(true);
            log.info(KPEIT_END_MESSAGE);
        }
    }
    
}