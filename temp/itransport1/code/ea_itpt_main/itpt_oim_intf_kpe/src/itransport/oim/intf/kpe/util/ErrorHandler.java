package itransport.oim.intf.kpe.util;

import itransport.oim.intf.kpe.corba.client.KPEITClient;
import itransport.oim.intf.kpe.link.Link;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.utils.exception.ServiceLocatorException;

import org.apache.log4j.Logger;

import ITransportKPE.AuthenticationFailedException;
import ITransportKPE.InvalidSessionIdException;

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

public class ErrorHandler {
    private final static Logger log = Logger.getLogger(ErrorHandler.class);
    
    private ErrorHandler() {
    }
    
    /**
     * handle exception thrown from KPE Corba Client
     * 
     * @param message
     *            String
     * @param ex
     *            Throwable
     * */
    public static void handleITKPEInterface(String message, Throwable ex) {
        log.error(message, ex);
        KPEITClient client = BeanFactory.getKPEITClient();
        Link link = LinkManager.getInstance().getLink(Constant.KPE_IT_LINK);
        
        if (ex instanceof org.omg.CORBA.SystemException || ex instanceof ServiceLocatorException) {
            if (ex instanceof org.omg.CORBA.BAD_PARAM || ex instanceof org.omg.CORBA.TIMEOUT) {
                return;
            }
            link.setLinkUp(false);
            return;
        }
        
        if (ex instanceof AuthenticationFailedException || ex instanceof InvalidSessionIdException) {
            client.login();
            KPEUtil.sleep(KPEProperties.getLoginInterval());
        }
    }
    
    /**
     * handle exception thrown from OI Corba Client
     * 
     * @param message
     *            String
     * @param ex
     *            Throwable
     * */
    public static void handleOIKPEInterface(String message, Throwable ex) {
        log.error(message, ex);
        
        if (ex instanceof org.omg.CORBA.SystemException || ex instanceof ServiceLocatorException) {
            if (ex instanceof org.omg.CORBA.BAD_PARAM || ex instanceof org.omg.CORBA.TIMEOUT) {
                return;
            }
            LinkManager.getInstance().getLink(Constant.OI_IT_LINK).setLinkUp(false);
        }
        
    }
}
