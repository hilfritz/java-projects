package itransport.oim.intf.kpe.link;

import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;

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
 * @version 1.0 Yang xiaobo November 2005
 */

public class LinkHandler {
    
    private final static Logger log = Logger.getLogger(LinkHandler.class);
    
    private LinkHandler() {
    }
    
    /**
     * handling of IT_OI_LINK up
     * */
    public static void itOILinkUp() {
        log.info("[LinkHandler]ITOILink  ------------------- > up");
    }
    
    /**
     * handling of IT_OI_LINK down
     * */
    public static void itOILinkDown() {
        log.info("[LinkHandler]ITOILink  ------------------- > down");
        startupITOILink();
    }
    
    /**
     * handling of IT_KPE_LINK up
     * */
    public static void itKPELinkUp() {
        log.info("[LinkHandler]ITKPELink  ------------------- > up");
    }
    
    /**
     * handling of IT_KPE_LINK down
     * */
    public static void itKPELinkDown() {
        log.info("[LinkHandler]ITKPELink  ------------------- > down");
        startupITKPELink();
    }
    
    /**
     * handling of OI_IT_LINK up
     * */
    public static void oiITLinkUp() {
        log.info("[LinkHandler]OIITLink  ------------------- > up");
        // BeanFactory.getKPEITClient().login();
        
        // ***ervery time set OI-IT Link Up, interface will inform OI KPE status
        try {
            Link OI_IT_link = LinkManager.getInstance().getLink(Constant.OI_IT_LINK);
            Link link = LinkManager.getInstance().getLink(Constant.KPE_IT_LINK);
            boolean _up = false;
            _up = link.isLinkUp();
            if (_up)
                BeanFactory.getOIEITClient().LinkUp();
            else
                BeanFactory.getOIEITClient().LinkDown();
            
            if (OI_IT_link.isInitialized() == false) {// not first up
                kpeITLinkDown();
            } else { // first up
                OI_IT_link.setInitialized(false);
            }
            
        } catch (Exception ex) {
            log.error("Please ingore this Exception if KPE interface first startup", ex);
            throw new org.omg.CORBA.OBJECT_NOT_EXIST();
        }
        // *****************Yang xiaobo November 2005
        
    }
    
    /**
     * handling of OI_IT_LINK down
     * */
    public static void oiITLinkDown() {
        log.info("[LinkHandler] OIITLink ------------------- > down");
        BeanFactory.getKPEITClient().logout();
        startupOIITLink();
    }
    
    /**
     * handling of KPE_IT_LINK up
     * */
    public static void kpeITLinkUp() {
        log.info("[LinkHandler] KPEITLink ------------------- > up");
        BeanFactory.getOIEITClient().LinkUp();
    }
    
    /**
     * handling of KPE_IT_LINK down
     * */
    public static void kpeITLinkDown() {
        log.info("[LinkHandler] KPEITLink ------------------- > down");
        BeanFactory.getOIEITClient().LinkDown();
        BeanFactory.getKPEITClient().resetSessionID();
        startupKPEITLink();
    }
    
    /**
     * start a new thread to rebuild IT_KPE_LINK up
     * */
    private static void startupITKPELink() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                LinkManager.getInstance().getLink(Constant.IT_KPE_LINK).startup();
            }
        }).start();
    }
    
    /**
     * start a new thread to rebuild IT_OI_LINK up
     * */
    private static void startupITOILink() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                LinkManager.getInstance().getLink(Constant.IT_OI_LINK).startup();
            }
        }).start();
    }
    
    /**
     * start a new thread to rebuild KPE_IT_LINK up
     * */
    private static void startupKPEITLink() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                LinkManager.getInstance().getLink(Constant.KPE_IT_LINK).startup();
            }
        }).start();
    }
    
    /**
     * start a new thread to rebuild OI_IT_LINK up
     * */
    private static void startupOIITLink() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                LinkManager.getInstance().getLink(Constant.OI_IT_LINK).startup();
            }
        }).start();
    }
}