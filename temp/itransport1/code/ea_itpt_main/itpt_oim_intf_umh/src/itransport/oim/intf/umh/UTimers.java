package itransport.oim.intf.umh;

import java.util.Calendar;

/**
 * <p>Title: UMH Interface - UTimers</p>
 * <p>Description: Calculate time for executing scheduled tasks</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

public class UTimers {
    public static final long MSEC_IN_WEEK   = 604800000;  // number of msecs in a week
    public static final long MSEC_IN_DAY    = 86400000;  // number of msecs in a day
    public static final long MSEC_IN_HOUR   = 3600000;  // number of msecs in an hour
    public static final long MSEC_IN_MINUTE = 60000;  // number of msecs in a minute

    public static final int PERIOD_DAY_OF_WEEK = 7;  // number of days in a week
    public static final int PERIOD_HR_OF_DAY = 24;  // number of hours in a day
    public static final int PERIOD_MIN = 60;  // number of minutes in an hour
    public static final int PERIOD_SEC = 60;  // number of seconds in a minute
    public static final int PERIOD_MSEC = 1000;  // number of milliseconds in a second

    public static java.util.Date getNextScheduledDate(int scheduledDayOfWeek, int scheduledHourOfDay, int scheduledMin, int scheduledSec, int scheduledMSec, long period) {
        // Get the next scheduled time for exceuting the task based on the current time
        Calendar tempCal = Calendar.getInstance();
        long refDate = 0;
        long dayOfWeekDate = 0;
        long hourOfDayDate = 0;
        long minDate = 0;
        long secDate = 0;
        long msecDate = 0;
        long startDate = 0;

        refDate = System.currentTimeMillis();
        dayOfWeekDate = getNextOccurrence(Calendar.DAY_OF_WEEK, PERIOD_DAY_OF_WEEK, scheduledDayOfWeek, refDate, true);

        tempCal.setTime(new java.util.Date(dayOfWeekDate));
        if (scheduledHourOfDay < tempCal.get(Calendar.HOUR_OF_DAY))
            hourOfDayDate = getNextOccurrence(Calendar.HOUR_OF_DAY, PERIOD_HR_OF_DAY, scheduledHourOfDay, dayOfWeekDate, true);
        else
            hourOfDayDate = getNextOccurrence(Calendar.HOUR_OF_DAY, PERIOD_HR_OF_DAY, scheduledHourOfDay, dayOfWeekDate, false);

        tempCal.setTime(new java.util.Date(hourOfDayDate));
        if (scheduledMin < tempCal.get(Calendar.MINUTE))
            minDate = getNextOccurrence(Calendar.MINUTE, PERIOD_MIN, scheduledMin, hourOfDayDate, true);
        else
            minDate = getNextOccurrence(Calendar.MINUTE, PERIOD_MIN, scheduledMin, hourOfDayDate, false);

        tempCal.setTime(new java.util.Date(minDate));
        if (scheduledSec < tempCal.get(Calendar.SECOND))
            secDate = getNextOccurrence(Calendar.SECOND, PERIOD_SEC, scheduledSec, minDate, true);
        else
            secDate = getNextOccurrence(Calendar.SECOND, PERIOD_SEC, scheduledSec, minDate, false);

        // msec accuracy not required
        //tempCal.setTime(new Date(secDate));
        //if (scheduledMSec < tempCal.get(Calendar.MILLISECOND))
        //    msecDate = getNextOccurrence(Calendar.MILLISECOND, PERIOD_MSEC, scheduledMSec, secDate, true);
        //else
        //    msecDate = getNextOccurrence(Calendar.MILLISECOND, PERIOD_MSEC, scheduledMSec, secDate, false);

        startDate = secDate;
        while (startDate < refDate)
            startDate = startDate + period;

        return new java.util.Date(startDate);
    }

    public static long getNextOccurrence(int field, int fieldPeriod, int fieldValue, long refDate, boolean rollForward) {
        // Get the msec representation of time for the next scheduled execution
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.setTime(new java.util.Date(refDate));

        for (int i = 0; i < fieldPeriod; i++) {
            cal.roll(field, rollForward);

            if (cal.get(field) == fieldValue) {
                return (cal.getTime()).getTime();
            }
        }
        return 0;
    }
}

class UTimerSchSpecs {
    // Stores the execution schedule for a task
    public int dayOfWeek = 0;
    public int hourOfDay = 0;
    public int min = 0;
    public int sec = 0;
    public int msec = 0;
    public long period = 0;
    public long delay = 0;
    public int taskType = 0;
}