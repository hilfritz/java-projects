package itransport.oim.intf.kpe.util.schedule;

import itransport.oim.intf.kpe.cache.TravelTimeManager;
import itransport.oim.intf.kpe.persistent.history.vo.TravelTime;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEProperties;

import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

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

public class TravelTimePeriodTask implements PeriodTask {
    private final static Logger log = Logger.getLogger(TravelTimePeriodTask.class);
    private static Calendar calendar = Calendar.getInstance();
    
    /**
     * Execute the task
     */
    @Override
    public void executeTask() {
        log.info("[TravelTimePeriodTask]executeTask() started");
        TravelTimeManager manager = TravelTimeManager.getInstance();
        List<TravelTime[]> list = manager.getCache();
        
        int index = 0;
        if (index == 0)
            index = list.size();
        
        // log.debug("Testing(TravelTimePeriodTask) list size = "+index);
        
        TravelTime[] travels = null;
        for (int i = 0; i < index; i++) {
            travels = list.get(i);
            try {
                BeanFactory.getDBAdapter().save(travels);
                // manager.remove(i);//ver 0.02
            } catch (SQLException ex) {
                log.error("[TravelTimePeriodTask]executeTask() error", ex);
            }
        }
        list.clear();// ver 0.02
        manager.getCache().clear();// ver 0.02
        log.info("[TravelTimePeriodTask]executeTask() end");
    }
    
    /**
     * return the time when the task should be started
     * 
     * @return Date
     */
    /*
     * public Date startTime() { int fixedPeriod = (int)(period()/Constant.MINUTE_MILLISECONDS); long current =
     * System.currentTimeMillis(); calendar.setTime(new Date(current)); int startMinute = (minutes/fixedPeriod + 1) *
     * fixedPeriod; long startTime = current + (startMinute- minutes) * 60 * 1000L - seconds * 1000L; return new
     * Date(startTime); }
     */

    @Override
    public Date startTime() {
        int fixedPeriod = (int) (period() / Constant.SECOND_MILLISECONDS);
        long current = System.currentTimeMillis();
        calendar.setTime(new Date(current));
        int seconds = calendar.get(Calendar.SECOND);
        int startSeconds = seconds + fixedPeriod; // (seconds/fixedPeriod + 1) * fixedPeriod;
        long startTime = current + (startSeconds - seconds) * 1000L;
        return new Date(startTime);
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
