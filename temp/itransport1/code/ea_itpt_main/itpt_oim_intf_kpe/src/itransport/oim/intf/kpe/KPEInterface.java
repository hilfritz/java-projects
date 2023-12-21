package itransport.oim.intf.kpe;

import itransport.IR_Tester;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.utils.DB_Connection;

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

public class KPEInterface {
    // log4j system properties key value
    private final static String FETAL_ERROR = "[KPEInterface]Fetal Error, application will exits";
    private static IEngine engine;
    private static LinkManager manager;
    
    private final static Logger log = Logger.getLogger(KPEInterface.class);
    
    public KPEInterface() {
        try {
            engine = BeanFactory.getIFormularEngine();
            
            // ////// Only for Testing GIS data
            // BeanFactory.getOpeISearchDAO().testAllKPEITMapping();
            // IRHelper.testGISCarriagewayData();
            // ////////////////////////////////////////
            
            manager = LinkManager.getInstance();
            startup(); // startup server
            engine.start(); // start formular engine
            KPEUtil.submitPeriodTask(); // submit all period tasks
        } catch (Exception ex) {
            log.error(FETAL_ERROR, ex);
            exit();
        }
    }
    
    public static void main(String[] args) {
        try {
            if (args == null || args.length != 1) {
                log.info("[KPEInterface]Parameters passed in are wrong, application exits");
                System.exit(0);
            }
            KPEProperties.loadKPEProperties(args[0]);
            StringBuffer buffer = new StringBuffer("\n************************************************\n");
            buffer.append("* To Start KPE Interface, this Interface is in *\n");
            buffer.append("* charge of data exchanging between ITransport *\n");
            buffer.append("* and KPE systems                              *\n");
            buffer.append("************************************************\n");
            log.info(buffer.toString());
            
            log.info("Init DB Connection pools...");
            DB_Connection.initPool(DB_Connection.CONN.OPE, KPEProperties.getOpeDBURL(),
                    KPEProperties.getOpeDBUserName(), KPEProperties.getOpeDBPassword(), 5);
            
            DB_Connection.initPool(DB_Connection.CONN.HIST, KPEProperties.getHistoryDBURL(),
                    KPEProperties.getHistoryDBUserName(), KPEProperties.getHistoryDBPassword(), 5);
            
            IR_Tester.getInstance();
        } catch (Exception ex) {
            log.error(FETAL_ERROR, ex);
        }
        
        try {
            new KPEInterface();
            
        } catch (Exception ex) {
            log.error(FETAL_ERROR, ex);
            System.exit(0);
        }
    }
    
    /**
     * KPE Interface startup, the following is the steps :
     * <p>
     * 1. startup OI Corba Server
     * <p>
     * 2. startup KPE Interface Corba Server
     * <p>
     * 3. startup KPE Interface client for OI
     * <p>
     * 4. startup KPE Interface client for KPE System
     * <p>
     * */
    public synchronized static void startup() {
        
        manager.getLink(Constant.IT_OI_LINK).startup();
        manager.getLink(Constant.OI_IT_LINK).startup();
        
        manager.getLink(Constant.IT_KPE_LINK).startup();
        manager.getLink(Constant.KPE_IT_LINK).startup();
        
    }
    
    /**
     * release resource before exit
     * */
    public static void release() {
        KPEUtil.terminalSchedulor(); // release timer resource
        engine.stop(); // stop FormularEngine
        KPECorbaUtil.destroyITNaming(); // release services resource
    }
    
    /**
     * KPE Interface exit function
     * */
    public static void exit() {
        release();
        System.exit(0);
    }
}