package itransport.oim.intf.kpe.util.schedule;

import itransport.oim.intf.kpe.cache.TrafficDataManager;
import itransport.oim.intf.kpe.functions.DBAdapter;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.intf.kpe.util.TrafficHelper;

import java.util.Date;

import org.apache.log4j.Logger;

import ITransportKPE.TrafficData;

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
 * @author Yang xiaobo
 * @version 1.1
 */

public class TrafficDataPeriodTask implements PeriodTask {
    private final static Logger log = Logger.getLogger(TrafficDataPeriodTask.class);
    
    private final TrafficDataManager manager = BeanFactory.getTrafficDataManager();
    private final DBAdapter adapter = BeanFactory.getDBAdapter();
    
    @Override
    public void executeTask() {
        
        TrafficData[] tmList = manager.populate();
        // save into database
        try {
            log.info("[TrafficDataPeriodTask]executeTask() starting..., length = " + tmList.length);
            
            if (tmList.length > 0) {
                adapter.saveHistTrafficMeasure(TrafficHelper.getKPETrafficMeasure(System.currentTimeMillis(), tmList));
            }
        } catch (java.sql.SQLException e) {
            log.error("[TrafficDataPeriodTask]executeTask() Exception", e);
        }
        manager.clear();
        log.info("[TrafficDataPeriodTask] executeTask() done! ");
    }
    
    @Override
    public Date startTime() {
        Date date = KPEUtil.get_Start_Date();
        log.debug("[TrafficDataPeriodTask] startTime() " + date.toString());
        return date;
    }
    
    /**
     * return the length of repeat period in milliseconds
     * 
     * @return long
     */
    @Override
    public long period() {
        return KPEProperties.getTravelTimeInterval();
    }
    
    /**
     * check whether the task is expired or not, this task will never
     * <p>
     * be expired, return false
     * 
     * @return boolean
     * */
    @Override
    public boolean isExpired() {
        return false;
    }
    
}