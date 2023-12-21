package itransport.oim.intf.ts.util;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * Timer Helper class <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.2
 *
 * <p>Revision 1.1  2005/08/26  Tao Xuesong
 * <p><code>Problem :</code> When system detects no ping from TrafficScan side during <p>
 * ping timeout, IT_TS_LINK will be down. There is still no ping from TrafficScan sid <p>
 * when starting the link up, System thinks IT_TS_LINK up. <p>
 * <p><code>Solution :</code> remove setLastPingTime(0L) from method resetTimer
 *
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050826  TXS       Removed setLastPingTime(OL) from resetTimer() so that ping timeout from previous connection attempts is remembered
 * 1.2        20050923  TMY       Added isFirstCurSpeedDataReceived(), isFirstCurSpeedDataReceived() so that all logic checking is confined to this class
 */

public class TimerHelper {
    private static long _lastSpeedDataRecvTime = 0L; // last recv time for speed (current/past) data
    private static long _firstFilterStatusRecvTime = 0L; // first recv time for filter status setting from TS
    private static long _lastPingTime = 0L; // last TS->IT ping time
    private static long _firstCurSpeedDataRecvTime = 0L; // first recv time for current speed data

    private final static Object _lockLastSpeedDataRecvTime = new Object(); // lock object for accessing last speed data recv time
    private final static Object _lockFirstFilterStatusRecvTime = new Object(); // lock object for accessing first filter status recv time
    private final static Object _lockLastPingTime = new Object(); // lock object for accessing last TS->IT ping time
    private final static Object _lockFirstCurSpeedDataRecvTime = new Object(); // lock object for accessing first current speed data recv time

    private TimerHelper() {}

    /**
     * set first filter status recv time
     *
     * @param time long
     * */
    public static void setFirstFilterStatusRecvTime(long time) {
        synchronized (_lockFirstFilterStatusRecvTime) {
            _firstFilterStatusRecvTime = time;
        }
    }

    /**
     * get first filter status recv time since link connection/reconnection
     *
     * @return long
     * */
    public static long getFirstFilterStatusRecvTime() {
        synchronized (_lockFirstFilterStatusRecvTime) {
            return _firstFilterStatusRecvTime;
        }
    }

    /**
     * check whether first filter status has been received since link connection/reconnection
     *
     * @return boolean
     */
    public static boolean isFirstFilterStatusReceived() {
        return (getFirstFilterStatusRecvTime() != 0L);
    }

    /**
     * set last ping time
     *
     * @param time long
     * */
    public static void setLastPingTime(long time) {
        synchronized (_lockLastPingTime) {
            _lastPingTime = time;
        }
    }

    /**
     * get last ping time
     *
     * @return long
     * */
    public static long getLastPingTime() {
        synchronized (_lockLastPingTime) {
            return _lastPingTime;
        }
    }

    /**
     * set last recv time for speed (current/past) data
     *
     * @param time long
     * */
    public static void setLastSpeedDataRecvTime(long time) {
        synchronized(_lockLastSpeedDataRecvTime) {
            _lastSpeedDataRecvTime = time;
        }
    }

    /**
     * get last recv time for speed (current/past) data since link connection/reconnection
     *
     * @return long
     * */
    public static long getLastSpeedDataRecvTime() {
        synchronized(_lockLastSpeedDataRecvTime) {
            return _lastSpeedDataRecvTime;
        }
    }

    /**
     * check whether speed data (current/past) has been received since link connection/reconnection
     * @return boolean
     */
    public static boolean isSpeedDataReceived() {
        return (getLastSpeedDataRecvTime() != 0L);
    }

    /**
     * set first current speed data recv time
     *
     * @param time long
     * */
    public static void setFirstCurSpeedDataRecvTime(long time) {
        synchronized (_lockFirstCurSpeedDataRecvTime) {
            _firstCurSpeedDataRecvTime = time;
        }
    }

    /**
     * get first current speed data recv time since link connection/reconnection
     *
     * @return long
     * */
    public static long getFirstCurSpeedDataRecvTime() {
        synchronized (_lockFirstCurSpeedDataRecvTime) {
            return _firstCurSpeedDataRecvTime;
        }
    }

    /**
     * check whether first current speed data has been received from TS
     *
     * @return boolean
     */
    public static boolean isFirstCurSpeedDataReceived() {
        return (getFirstCurSpeedDataRecvTime() != 0L);
    }

    /**
     * check whether it is timeout or not
     *
     * @return boolean
     * */
    public static boolean isPingTimeout() {
        long timeout = PropertiesTSIntf.getCPerioPingTimeout();
        long lastPing = getLastPingTime();
        //check whether it is the first time for the system to run
        //if yes set current time as lastPingTime
        /*boolean check = (lastPing == 0L);
             if (check) {
          lastPing = System.currentTimeMillis();
          setLastPingTime(lastPing);
             }*/

        return ITTSUtil.isTimedOut(lastPing, timeout);
    }

    /*public static boolean isPingTimeout(){
      long timeout = ITTSProperties.getCPerioPingTimeout();
      long lastPing = getLastPingTime();
      //check whether it is the first time for the system to run
      //if yes set current time as lastPingTime
      boolean check = (lastPing == 0L);
      if (check) {
        lastPing = System.currentTimeMillis();
        setLastPingTime(lastPing);
      }
      return ITTSUtil.isTimeout(lastPing, timeout);
       }*/

    /**
     * check whether traffic measure data has not been received for more than
     * the timeout duration
     *
     * @return boolean
     * */
    public static boolean isNoTrafficMeasureDataTimedOut() {
        long timeout = PropertiesTSIntf.getTrafficMeasureTimeout();
        long lastSpeedDataRecvTime = getLastSpeedDataRecvTime();
        /*check whether it is the first time for the system to run
          if yes set current time as lastAccessTime
         */
        boolean receivingFirstSpeedData = (lastSpeedDataRecvTime == 0L);

        if (receivingFirstSpeedData) {
            lastSpeedDataRecvTime = System.currentTimeMillis();
            setLastSpeedDataRecvTime(lastSpeedDataRecvTime);
        }

        return ITTSUtil.isTimedOut(lastSpeedDataRecvTime, timeout);
    }

    /**
     * After the first filter status alarm has been received successfully, <p>
     * check whether it is timeout or not.
     *
     * @return boolean
     * */
    public static boolean isDelayTimerExpired() {
        long firstFilterStatusRecvTime = getFirstFilterStatusRecvTime();
        long delayTimerTimeout = PropertiesTSIntf.getInitialSendAlarmDelay();
        /* if filter timer equal to 0L that means no any filter status received
         */
        if (firstFilterStatusRecvTime == 0L) {
            return false;
        }

        return ITTSUtil.isTimedOut(firstFilterStatusRecvTime, delayTimerTimeout);
    }

    /**
     * reset all timer
     * */
    public static void resetTimer() {
        setFirstFilterStatusRecvTime(0L);
        setLastSpeedDataRecvTime(0L);
        /*version 1.0 reset last ping time when IT_TS_LINK down
             setLastPingTime(0L);*/
        setFirstCurSpeedDataRecvTime(0L);
    }
}