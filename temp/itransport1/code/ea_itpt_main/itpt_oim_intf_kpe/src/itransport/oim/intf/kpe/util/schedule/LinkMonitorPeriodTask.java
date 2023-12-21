package itransport.oim.intf.kpe.util.schedule;

import itransport.oim.intf.kpe.link.Link;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEProperties;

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

public class LinkMonitorPeriodTask implements PeriodTask {
    private final static Logger log = Logger.getLogger(LinkMonitorPeriodTask.class);
    private final LinkManager manager = LinkManager.getInstance();
    
    /**
     * Execute the task to check OI_IT_LINK status
     */
    @Override
    public void executeTask() {
        log.info("[LinkMonitorPeriodTask]executeTask() started");
        // check OI_IT_LINK
        Link link = manager.getLink(Constant.OI_IT_LINK);
        link.check();
        log.info("[LinkMonitorPeriodTask]executeTask() end");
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
        return KPEProperties.getLinkCheckPeriod();
    }
    
    /**
     * check whether the task is expired or not, it is never expired
     * <p>
     * return false
     * 
     * @return boolean
     * */
    @Override
    public boolean isExpired() {
        return false;
    }
}