package itransport.oim.intf.kpe.util.schedule;

import java.util.Date;
import java.util.Hashtable;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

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

public abstract class AbstractSchedulor {
    private final static Logger log = Logger.getLogger(AbstractSchedulor.class);
    protected static Timer schedulor = new Timer();
    private TaskFactory taskFactory = null;
    static final Map<Object, PeriodTask> tasks = new Hashtable<Object, PeriodTask>();
    
    public AbstractSchedulor(TaskFactory taskFactory) {
        this.taskFactory = taskFactory;
    }
    
    /**
     * check whether the task's key is valid or not
     * 
     * @param key
     *            Object
     * @return boolean
     */
    public boolean isTaskSheduled(Object key) {
        return tasks.containsKey(key);
    }
    
    /**
     * make the task expired
     * 
     * @param key
     *            Object
     * */
    public void expireTask(Object key) {
        tasks.remove(key);
    }
    
    /**
     * start the task mapping with the passed key
     * 
     * @param key
     *            Object
     * */
    public void submitTask(Object key) {
        if (!isTaskSheduled(key)) {
            log.info("Period Task scheduled, key =" + key);
            PeriodTask task = taskFactory.factory(key);
            
            if (startImmediate(task))
                schedulor.schedule(createTimerTask(task, key), 0, task.period());
            else
                schedulor.schedule(createTimerTask(task, key), task.startTime(), task.period());
        } else {
            log.info("[AbstractSchedulor]The task has been scheduled.");
        }
    }
    
    /**
     * if the task's startTime is null or before current time then need to
     * <p>
     * start the task immediately
     * 
     * @param task
     *            PeriodTask
     * @return boolean
     * */
    private boolean startImmediate(PeriodTask task) {
        Date start = task.startTime();
        if (start == null)
            return true;
        if (start.before(new Date()))
            return true;
        return false;
    }
    
    /**
     * Create TimerTask based on the passed PeriodTask and key
     * 
     * @param task
     *            PeriodTask
     * @param key
     *            Object
     * @return TimerTask
     * */
    private TimerTask createTimerTask(PeriodTask task, Object key) {
        return new PeriodTimerTask(task, key);
    }
    
    private class PeriodTimerTask extends TimerTask {
        PeriodTask task;
        Object key;
        
        public PeriodTimerTask(PeriodTask task, Object key) {
            this.task = task;
            this.key = key;
        }
        
        @Override
        public void run() {
            if (task.isExpired()) {
                expireTask(key);
                cancel();
            } else {
                task.executeTask();
            }
        }
    }
}
