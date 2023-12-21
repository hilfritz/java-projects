package itransport.oim.intf.kpe.util;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.kpe.cache.TrafficDataManager;
import itransport.oim.intf.kpe.corba.client.KPEITClient;
import itransport.oim.intf.kpe.corba.client.OIEITClient;
import itransport.oim.intf.kpe.corba.server.ITKPEServer;
import itransport.oim.intf.kpe.corba.server.ITOIEServer;
import itransport.oim.intf.kpe.formular.Formular;
import itransport.oim.intf.kpe.formular.FormularEngine;
import itransport.oim.intf.kpe.formular.IFormular;
import itransport.oim.intf.kpe.formular.IFormularEngine;
import itransport.oim.intf.kpe.functions.DBAdapter;
import itransport.oim.intf.kpe.functions.InternalProcessor;
import itransport.oim.intf.kpe.functions.Processor;
import itransport.oim.intf.kpe.monitor.InitialMonitor;
import itransport.oim.intf.kpe.monitor.OIETimeoutMonitor;
import itransport.oim.intf.kpe.persistent.gis.UpdateDAOImpl;
import itransport.oim.intf.kpe.persistent.history.InsertDAOImpl;
import itransport.oim.intf.kpe.persistent.operation.SearchDAOImpl;
import itransport.oim.intf.kpe.util.schedule.LinkMonitorPeriodTask;
import itransport.oim.intf.kpe.util.schedule.MappingTableMonitorPeriodTask;
import itransport.oim.intf.kpe.util.schedule.NamingServiceMonitorPeriodTask;
import itransport.oim.intf.kpe.util.schedule.PeriodTask;
import itransport.oim.intf.kpe.util.schedule.TrafficDataPeriodTask;
import itransport.oim.intf.kpe.util.schedule.TravelTimePeriodTask;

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

public final class BeanFactory {
    private BeanFactory() {
    }
    
    private static class FormularFactory {
        static final IFormularEngine engine = new FormularEngine();
        static final IFormular formular = new Formular();
    }
    
    private static class CorbaClientFactory {
        static final KPEITClient kpeITClient = new KPEITClient();
        static final OIEITClient oieITClient = new OIEITClient();
    }
    
    private static class OpeDAOFactory {
        static final SearchDAOImpl searchDao = new SearchDAOImpl();
    }
    
    private static class HistDAOFactory {
        static final InsertDAOImpl histInsertDaoImpl = new InsertDAOImpl();
    }
    
    private static class GISDAOFactory {
        static final UpdateDAOImpl updateDao = new UpdateDAOImpl();
    }
    
    private static class FunctionFactory {
        final static DBAdapter adapter = new DBAdapter();
        final static Processor processor = new Processor();
        final static InternalProcessor internalProcessor = new InternalProcessor();
    }
    
    private static class PeriodTaskFactory {
        final static PeriodTask travelTime = new TravelTimePeriodTask();
        final static PeriodTask linkMonitor = new LinkMonitorPeriodTask();
        final static PeriodTask nsMonitor = new NamingServiceMonitorPeriodTask();
        final static PeriodTask mappingTable = new MappingTableMonitorPeriodTask();
        final static PeriodTask trafficData = new TrafficDataPeriodTask(); // traffic data
    }
    
    private static class MonitorFactory {
        final static AbstractRunnable oieTimeout = new OIETimeoutMonitor();
        final static AbstractRunnable initialMonitor = new InitialMonitor();
    }
    
    /* Traffic data period task bean */
    private static class BufferFactory {
        final static TrafficDataManager manager = new TrafficDataManager();
    }
    
    public static TrafficDataManager getTrafficDataManager() {
        return BufferFactory.manager;
    }
    
    // /////////////////////////////////////////////////////
    
    public static IFormularEngine getIFormularEngine() {
        return FormularFactory.engine;
    }
    
    public static IFormular getIFormular() {
        return FormularFactory.formular;
    }
    
    // get Corba Server Object
    public static ITOIEServer getITOIEServer() {
        return new ITOIEServer();
    }
    
    public static ITKPEServer getITKPEServer() {
        return new ITKPEServer();
    }
    
    // get client object
    public static KPEITClient getKPEITClient() {
        return CorbaClientFactory.kpeITClient;
    }
    
    public static OIEITClient getOIEITClient() {
        return CorbaClientFactory.oieITClient;
    }
    
    // get cache object
    // public static IBuffer getIBuffer(){ return BufferFactory.buffer; }
    // This buffer only for testing purpose Mark by Yang xiaobo November 2005
    
    // get operation dao object
    public static SearchDAOImpl getOpeSearchDAO() {
        return OpeDAOFactory.searchDao;
    }
    
    // get gis dao object
    public static UpdateDAOImpl getUpdateDAO() {
        return GISDAOFactory.updateDao;
    }
    
    // get history dao object
    public static InsertDAOImpl getHistInsertDAO() {
        return HistDAOFactory.histInsertDaoImpl;
    }
    
    // get functions object
    public static Processor getProcessor() {
        return FunctionFactory.processor;
    }
    
    public static DBAdapter getDBAdapter() {
        return FunctionFactory.adapter;
    }
    
    public static InternalProcessor getInternalProcessor() {
        return FunctionFactory.internalProcessor;
    }
    
    // get timer task object
    public static PeriodTask getTravelPeriodTask() {
        return PeriodTaskFactory.travelTime;
    }
    
    public static PeriodTask getLinkMonitorPeriodTask() {
        return PeriodTaskFactory.linkMonitor;
    }
    
    public static PeriodTask getNamingServiceMonitorPeriodTask() {
        return PeriodTaskFactory.nsMonitor;
    }
    
    public static PeriodTask getMappingTableMonitorPeriodTask() {
        return PeriodTaskFactory.mappingTable;
    }
    
    public static PeriodTask getTrafficDataPeriodTask() {
        return PeriodTaskFactory.trafficData;
    } // traffic data
    
    // get monitor object
    public static AbstractRunnable getOIETimeoutMonitor() {
        return MonitorFactory.oieTimeout;
    }
    
    public static AbstractRunnable getInitialMonitor() {
        return MonitorFactory.initialMonitor;
    }
    
}
