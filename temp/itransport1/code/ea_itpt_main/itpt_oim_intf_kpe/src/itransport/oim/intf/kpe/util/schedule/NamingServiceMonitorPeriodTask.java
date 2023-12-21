package itransport.oim.intf.kpe.util.schedule;

import itransport.library.corba.RemoteService;
import itransport.oim.intf.kpe.link.Link;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.kpeintf.corba.OI_KPE_InterfaceHelper;
import itransport.oim.oie.corba.KPE_OI_InterfaceHelper;

import java.util.Date;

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

public class NamingServiceMonitorPeriodTask implements PeriodTask {
    private final static Logger log = Logger.getLogger(NamingServiceMonitorPeriodTask.class);
    private final LinkManager manager = LinkManager.getInstance();
    
    /**
     * Execute the task
     */
    @Override
    public void executeTask() {
        log.info("[NamingServiceMonitorPeriodTask]executeTask() started");
        RemoteService service = KPECorbaUtil.getITNamingService();
        try {
            KPE_OI_InterfaceHelper.narrow(service.lookup(KPEProperties.getFullOIEContextName()));
        } catch (Exception ex) {
            log.debug("[NamingServiceMonitorPeriodTask]executeTask() narrow KPE_OI_Interface Corba Servant failure", ex);
            manager.getLink(Constant.OI_IT_LINK).setLinkUp(false);
        }
        
        try {
            OI_KPE_InterfaceHelper.narrow(service.lookup(KPEProperties.getFullKpeContextName())); // lookup the object
        } catch (Exception ex) {
            log.debug("[NamingServiceMonitorPeriodTask]executeTask() narrow OI_KPE_Interface Corba Servant failure", ex);
            manager.getLink(Constant.IT_OI_LINK).setLinkUp(false);
        }
        log.info("[NamingServiceMonitorPeriodTask]executeTask() end");
    }
    
    /**
     * return the time when the task should be started
     * 
     * @return Date
     */
    @Override
    public Date startTime() {
        return new Date();
    }
    
    /**
     * return the length of repeat period in milliseconds
     * 
     * @return long
     */
    @Override
    public long period() {
        return KPEProperties.getNSCheckPeriod();
    }
    
    /**
     * check whether the task is expired or not, if both OI_IT_LINK and IT_OI_LINK
     * <p>
     * are up, then return false, else return true
     * 
     * @return boolean
     * */
    @Override
    public boolean isExpired() {
        Link link = manager.getLink(Constant.OI_IT_LINK);
        boolean _up = false;
        _up = link.isLinkUp();
        if (!_up)
            return true;
        
        link = manager.getLink(Constant.IT_OI_LINK);
        _up = link.isLinkUp();
        if (!_up)
            return true;
        
        return false;
    }
}