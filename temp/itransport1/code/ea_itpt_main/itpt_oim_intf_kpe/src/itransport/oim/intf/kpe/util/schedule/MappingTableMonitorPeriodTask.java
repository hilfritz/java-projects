package itransport.oim.intf.kpe.util.schedule;

import itransport.oim.intf.kpe.cache.KpeEquipMappingManager;
import itransport.oim.intf.kpe.formular.IFormularEngine;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;

import java.sql.SQLException;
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

public class MappingTableMonitorPeriodTask implements PeriodTask {
    private final static Logger log = Logger.getLogger(MappingTableMonitorPeriodTask.class);
    
    /**
     * Execute task, the following is the task description
     * <p>
     * if table update date is current date then reload the template for formular
     * <p>
     * 
     */
    @Override
    public void executeTask() {
        log.info("[MappingTableMonitorPeriodTask]executeTask() started");
        IFormularEngine engine = BeanFactory.getIFormularEngine();
        
        try {
            long dateUpdated = BeanFactory.getOpeSearchDAO().getUpdatedDate();
            long curStartDate = KPEUtil.getCurrentDateStart();
            long curEndDate = KPEUtil.getCurrentDateEnd();
            
            if (dateUpdated >= curStartDate && dateUpdated < curEndDate) {
                
                // refer to KPE_MCE_ITPT_ENTEXT_MAPPING table
                engine.stop();
                engine.start();
                // *************************************
                
                // refer to KPE_EQUIP_MAPPING/MCE_EQUIP_MAPPING table
                KpeEquipMappingManager.getInstance().load();
                
            }
        } catch (SQLException ex) {
            log.debug("[MappingTableMonitorPeriodTask]Database Backend Error", ex);
        }
        log.info("[MappingTableMonitorPeriodTask]executeTask() end");
    }
    
    /**
     * return the time when the task should be started
     * 
     * @return Date
     */
    @Override
    public Date startTime() {
        
        return new Date(KPEUtil.getCurrentDateStart() + KPEProperties.getMappingTableCheckStartTime());
    }
    
    /**
     * return the length of repeat period in milliseconds
     * 
     * @return long
     */
    @Override
    public long period() {
        return KPEProperties.getMappingTableCheckPeriod();
    }
    
    /**
     * in this case, it is never expired, return false
     * 
     * @return boolean
     * */
    @Override
    public boolean isExpired() {
        return false;
    }
}