package itransport.oim.intf.kpe.util;

import itransport.oim.intf.kpe.link.Link;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.oim.intf.kpe.util.schedule.ScheduleContainer;
import itransport.utils.StringUtil;

import java.util.Calendar;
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

public final class KPEUtil {
    private final static Logger log = Logger.getLogger(KPEUtil.class);
    private static Calendar calendar = Calendar.getInstance();
    private static Calendar current = Calendar.getInstance();
    private static ScheduleContainer container = ScheduleContainer.getInstance();
    private static long oiLastPing = 0L;
    
    private KPEUtil() {
    }
    
    /**
     * generate a new object based on the key passed in
     * 
     * @param key
     *            String class name string
     * @return Object
     * */
    public static Object newInstance(String key) {
        try {
            return Class.forName(key).newInstance();
        } catch (Exception ex) {
            log.debug("[KPEUtil]newInstance() Error", ex);
        }
        return null;
    }
    
    /**
     * convert a passed String to a date value, String format is dd/mm/yyyy hh:mm
     * 
     * @param strDate
     *            String
     * @return Date
     * */
    public static Date toDate(String strDate) {
        String[] strArray = StringUtil.split(strDate, " ", true);
        String _date = strArray[0];
        String _time = strArray[1];
        
        strArray = StringUtil.split(_date, "/", true);
        int year = Integer.parseInt(strArray[2]);
        int month = Integer.parseInt(strArray[1]);
        int day = Integer.parseInt(strArray[0]);
        
        strArray = StringUtil.split(_time, ":", true);
        int hour = Integer.parseInt(strArray[0]);
        int minute = Integer.parseInt(strArray[1]);
        calendar.set(year, (month - 1), day, hour, minute);
        return calendar.getTime();
    }
    
    /**
     * check whether is is timeout based on the start time and timeout passed in
     * 
     * @param start
     *            long
     * @param timeout
     *            long
     * @return boolean
     * */
    public static boolean isTimeout(long start, long timeout) {
        return ((System.currentTimeMillis() - start) > timeout) ? true : false;
    }
    
    public static boolean isOIPingTimeout() {
        long timeout = 0L; // retrieve from properties file
        return isTimeout(getOILastPing(), timeout);
    }
    
    public static synchronized void setOILastPing() {
        oiLastPing = System.currentTimeMillis();
    }
    
    private static synchronized long getOILastPing() {
        return oiLastPing;
    }
    
    /**
     * if OI_IT_LINK is down then deny any invocation from kpe
     * */
    public static void kpeAccessDenied() {
        Link link = LinkManager.getInstance().getLink(Constant.OI_IT_LINK);
        if (!link.isLinkUp())
            throw new org.omg.CORBA.OBJECT_NOT_EXIST();
    }
    
    /**
     * if KPE_IT_LINK is down then deny any invocation from oie
     * */
    public static void oiAccessDenied() {
        Link link = LinkManager.getInstance().getLink(Constant.KPE_IT_LINK);
        if (!link.isLinkUp())
            throw new org.omg.CORBA.OBJECT_NOT_EXIST();
    }
    
    public static void sleep(long sleepTime) {
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException interrupted) {
            log.debug("Thread Interrupted", interrupted);
        }
    }
    
    /**
     * get current date start time millis value
     * 
     * @return long
     * */
    public static long getCurrentDateStart() {
        current.setTime(new Date());
        int hourOfDay = current.get(Calendar.HOUR_OF_DAY);
        int minutes = current.get(Calendar.MINUTE);
        int seconds = current.get(Calendar.SECOND);
        // long timeInMillis = current.getTimeInMillis(); // for JDK 1.4.1
        long timeInMillis = current.get(Calendar.MILLISECOND); // for JDK 1.3.1
        
        return (timeInMillis - minutes * Constant.MINUTE_MILLISECONDS - hourOfDay * Constant.HOUR_MILLISECONDS - seconds
                * Constant.SECOND_MILLISECONDS);
    }
    
    public static Date get_Start_Date() {
        Calendar cal = Calendar.getInstance();
        
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH); // 0 - 11
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int min = cal.get(Calendar.MINUTE);
        int sec = cal.get(Calendar.SECOND);
        
        if (min >= 0 && min < 55) { // 00 - 54
            int min_delay = 5 - min % 5;
            cal.set(year, month, day, hour, min + min_delay, 0);
        } else { // 55 - 60
            sec = 0;
            min = 0;
            if (hour == 23) {
                hour = 0;
                if (day < 28) {
                    day++;
                } else {
                    if (month == 3 || month == 5 || month == 8) { // 30 days
                        if (day == 30) {
                            month++;
                            day = 1;
                        } else {
                            day++;
                        }
                    } else if (month == 11) { // 31 days change year
                        if (day == 31) {
                            year++;
                            month = 0;
                            day = 1;
                        } else {
                            day++;
                        }
                    } else if (month == 1) { // feb
                        if (year == 2008 || year == 2012 || year == 2016) { // leap year
                            if (day == 29) {
                                month++;
                                day = 1;
                            } else {
                                day++;
                            }
                        } else {
                            if (day == 28) {
                                month++;
                                day = 1;
                            } else {
                                day++;
                            }
                        }
                    } else { // 31 days
                        if (day == 31) {
                            month++;
                            day = 1;
                        } else {
                            day++;
                        }
                    }
                }
                cal.set(year, month, day, hour, min, sec);
            } else {
                hour++;
                cal.set(year, month, day, hour, min, sec);
            }
        }
        return cal.getTime();
        
    }
    
    /**
     * get current date end time millis value
     * 
     * @return long
     * */
    public static long getCurrentDateEnd() {
        return getCurrentDateStart() + Constant.DAY_MILLISECONDS;
    }
    
    /**
     * submit all TimerTasks need to be executed
     * */
    public static void submitPeriodTask() {
        container.submitTask(new Integer(Constant.TRAVEL_TIME_PERIOD_TASK));
        container.submitTask(new Integer(Constant.LINK_MONITOR_PERIOD_TASK));
        container.submitTask(new Integer(Constant.NAMING_SERVICE_PERIOD_TASK));
        container.submitTask(new Integer(Constant.MAPPING_UPDATE_PERIOD_TASK));
        container.submitTask(new Integer(Constant.TRAFFIC_DATA_PERIOD_TASK));
    }
    
    /**
     * terminal the backend Timer Thread
     * */
    public static void terminalSchedulor() {
        container.cancel();
    }
    
    public static void main(String[] args) {
        System.err.println("Current start date : " + new Date(getCurrentDateStart()));
        System.err.println("Current End date : " + new Date(getCurrentDateEnd()));
    }
}