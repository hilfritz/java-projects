package itransport.oim.intf.kpe.link;

import itransport.oim.intf.kpe.corba.server.ITKPEServer;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.utils.exception.LinkException;

import java.io.FileWriter;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;

import ITransportKPE.ITransport_KPE_Interface;
import ITransportKPE.ITransport_KPE_InterfaceHelper;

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

public class ITKPELink extends Link {
    private final static java.lang.Object lock = new java.lang.Object();
    private final static java.lang.Object blockLock = new java.lang.Object();
    private final static Logger log = Logger.getLogger(ITKPELink.class);
    
    private static boolean _ready = false;
    
    private final static String START_MESSAGE = "[ITKPELink]Register ITransport_KPE_Interface Corba Servant started";
    private final static String END_MESSAGE = "[ITKPELink]Register ITransport_KPE_Interface Corba Servant end";
    private final static String FAIL_MESSAGE = "[ITKPELink]Register ITransport_KPE_Interface Corba Servant failure";
    private final static String ITKPE_START_MESSAGE = "[ITKPELink]IT_KPE_LINK build started";
    private final static String ITKPE_END_MESSAGE = "[ITKPELink]IT_KPE_LINK build end";
    
    /**
     * abstract method, to check the link
     * 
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
        log.info(START_MESSAGE);
        try {
            
            ORB orb = KPECorbaUtil.getKPEORB();
            POA my_poa = KPECorbaUtil.getMyPOA("kpe_poa");
            ITKPEServer servant = new ITKPEServer();
            
            byte[] ap_id = my_poa.activate_object(servant);
            ITransport_KPE_Interface ap = ITransport_KPE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));
            
            // activate servant
            my_poa.the_POAManager().activate();
            
            // Write the KPE's reference to a file, so kpe itpms can access it.
            log.info("[ITKPELink]KPE Interface IOR file path : " + KPEProperties.getKpeInterfaceIor());
            FileWriter output = new FileWriter(KPEProperties.getKpeInterfaceIor());
            
            output.write(KPECorbaUtil.getKPEORB().object_to_string(ap));
            
            output.close();
            
            synchronized (blockLock) {
                _ready = true;
                blockLock.notifyAll();
            }
            
            log.info(END_MESSAGE);
            orb.run();
            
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
            LinkHandler.itKPELinkUp();
        else
            LinkHandler.itKPELinkDown();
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
            log.info(ITKPE_START_MESSAGE);
            /* starting to build link */
            this.startLinkBuild();
            
            /* if orb not ready then thread will wait here till it is ready */
            synchronized (blockLock) {
                while (!_ready) {
                    try {
                        blockLock.wait();
                    } catch (InterruptedException interrupted) {
                        log.error("[ITKPELink]thread interrupted", interrupted);
                    }
                }
                _ready = false;
            }
            
            this.setLinkUp(true);
            log.info(ITKPE_END_MESSAGE);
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
                        log.debug("[ITKPELink]startLinkBuild error", ex);
                        KPEUtil.sleep(KPEProperties.getITRetryInterval());
                    }
                }
            }
        }).start();
    }
    
    public static void main(String[] args) {
        try {
            if (args == null || args.length != 1) {
                System.exit(0);
            }
            KPEProperties.loadKPEProperties(args[0]);
            ITKPELink link = new ITKPELink();
            link.build();
        } catch (Exception ex) {
            
        }
        
    }
    
}