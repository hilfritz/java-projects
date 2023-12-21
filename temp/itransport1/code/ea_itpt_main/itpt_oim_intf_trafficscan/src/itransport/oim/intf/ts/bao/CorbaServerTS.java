package itransport.oim.intf.ts.bao;

import itransport.library.common.exception.InvalidValueException;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.cache.BufferTSAlarm;
import itransport.oim.intf.ts.cache.BufferTSAlarmStatus;
import itransport.oim.intf.ts.cache.DBCacheTSFault;
import itransport.oim.intf.ts.cache.DBCacheTSIFilterConfig;
import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.function.IProcessor;
import itransport.oim.intf.ts.function.IReceiver;
import itransport.oim.intf.ts.function.IValidator;
import itransport.oim.intf.ts.util.ActionHelper;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.IDHelper;
import itransport.oim.intf.ts.util.ITTSUtil;
import itransport.oim.intf.ts.util.LogAdapter;
import itransport.oim.intf.ts.util.TimerHelper;

import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_PastAlarm;
import TS2IT.T_Speed;
import TS2IT.sendITObjectPOA;

/**
 * <p>Title: CorbaServerTS</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * CorbaServerTS: Corba server object for handling method invocation from TS<p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.4
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed SendITObjectImpl to CorbaServerTS
 * 1.1        20050920  TMY       Added description for class
 * 1.2        20051012  TMY       All CORBA methods to return true unless the input data is invalid, or if forwarding of speed data beyond OIE fails
 * 1.3        20051111  TMY       Added getActualRoadSegmentCount() to get no. of T_RoadSegment detected in T_Speed
 * 1.3        20051111  TMY       Added getActualListPastAlarmCount() to get no. of T_ListPastAlarm detected in T_PastAlarm
 * 1.3        20051111  TMY       Log actual number of T_RoadSegment structures detected in T_Speed for sendSpeed() & sendPastSpeed()
 * 1.3        20051111  TMY       Log actual number of T_ListPastAlarm structures detected in T_PastAlarm for sendPastAlarm()
 * 1.4        20051121  TMY       Added SendSpeedHandlingRunnable, SendPastSpeedHandlingRunnable & SendPastAlarmHandlingRunnable classes to implement threaded processing of data within sendSpeed(), sendPastSpeed() & sendPastAlarm()
 * 1.4        20051121  TMY       Spawn a new thread within sendSpeed() to send current speed data to DEM via OIE, allowing sendSpeed() to return without waiting for completion of the potentially slow processing at DEM
 * 1.4        20051121  TMY       Spawn a new thread within sendPastSpeed() to save past speed data to database, allowing sendPastSpeed() to return without waiting for completion of the potentially slow database write process
 * 1.4        20051121  TMY       Spawn a new thread within sendPastAlarm() to filter and save past alarm to database, allowing sendPastAlarm() to return without waiting for completion of any potentially slow processing
 * 1.4        20051122  TMY       Log content of current speed data received from TrafficScan at debug level
 */

public class CorbaServerTS
    extends sendITObjectPOA {
    private static Logger log = Logger.getLogger(CorbaServerTS.class);

    private IValidator _validator = null;
    private IBAOSystemAlarm _bao = null;
    private IProcessor _processor = null;
    private LinkManager _linkManager = null;
    private IReceiver _receiver = null;
    private final BufferTSAlarmStatus _bufferTSAlarmStatus = BufferTSAlarmStatus.getInstance();
    private static final String METHOD_DIR_TS_ITPT = "TS->IT: ";
    private static final String METHOD_DIR_GUI_TSI = "GUI->TSI: ";

    public CorbaServerTS() {
        init();
    }

    /**
     * initialization
     * */
    private void init() {
        _receiver = BeanFactory.getReceiver();
        _validator = BeanFactory.getValidator();
        _bao = BeanFactory.getBAOSystemAlarm();
        _processor = BeanFactory.getProcessor();
        _linkManager = LinkManager.getInstance();
    }

    /**
     * receive Current Speed information from Traffic Scan 3 side
     *
     * @param speed T_Speed
     * @return false only if speed is invalid, return true otherwise
     */
    // [20051111] TMY: log actual number of T_RoadSegment structures detected in T_Speed
    // [20051121] TMY: Spawn a new thread to send current speed data to DEM via OIE, allowing sendSpeed() to return without waiting for completion of the potentially slow processing at DEM
    public boolean sendSpeed(T_Speed speed) {
        log.info(METHOD_DIR_TS_ITPT + "sendSpeed() Start. " + LogAdapter.obj2Str(speed,false) + " Number of T_RoadSegment detected=" + getActualRoadSegmentCount(speed));
        if (log.isDebugEnabled())
            log.debug("Content of speed data: " + LogAdapter.obj2Str(speed));
        /* check int & ext link status, throw OBJECT_NOT_EXIST exception if any link is down */
        ActionHelper.checkLinksStatus();

        boolean result = false;
        try {
            if (!_validator.validate(speed)) {
                log.error(METHOD_DIR_TS_ITPT + "sendSpeed() Error. Invalid speed data received. RET=" + false);
                return false;
            }

            // [20051121] TMY: Spawn a new thread to send current speed data to DEM via OIE, allowing sendSpeed() to return without waiting for completion of the potentially slow processing at DEM
            new Thread(new SendSpeedHandlingRunnable(speed)).start();
            /*
            result = BeanFactory.getCorbaClientOIE().push(speed); //push current speed to OIEngine
            if (!result) {
                log.error(METHOD_DIR_TS_ITPT + "sendSpeed() Error. Error in forwarding speed data beyond OIE. TSO_Traffic_Measure() returned FALSE. RET=" + false);
                return false;
            }
            */

            /* if the Current speed is first speed after link up, and no open No Traffic Measure Receiving alarm
               then send a closure No Data Receiving alarm to OIE
             */
            AbstractSystemAlarm systemAlarmNoTrafficMeasureData = BeanFactory.getSystemAlarmNoTrafficMeasureData();
            boolean receivingFirstSpeedData = !TimerHelper.isFirstCurSpeedDataReceived();

            if (receivingFirstSpeedData && systemAlarmNoTrafficMeasureData.isReleased()) {
                long current = System.currentTimeMillis();
                T_Alarm alarm = systemAlarmNoTrafficMeasureData.generate(current, current, Constant.RELEASED_ALARM);
                _processor.process(alarm);  // Processor is called instead of BAOSystemAlarm bcos BAOSystemAlarm will not send closed alarm if the alarm is currently in the released state
            }
            else {
                _bao.release(systemAlarmNoTrafficMeasureData);
            }
            if (receivingFirstSpeedData) {
                TimerHelper.setFirstCurSpeedDataRecvTime(System.currentTimeMillis());
            }

            log.info(METHOD_DIR_TS_ITPT + "sendSpeed() End. RET=" + true);
            return true;
        }
        catch (Exception ex) {
            if (ex instanceof OBJECT_NOT_EXIST) {
                /* exception when forwarding speed data to OIE */
                log.error(METHOD_DIR_TS_ITPT + "sendSpeed() Error.", ex);
                throw new OBJECT_NOT_EXIST();
            }
            else {
                log.error(METHOD_DIR_TS_ITPT + "sendSpeed() Error. RET=" + true, ex);
                return true;
            }
        }
    }

    /**
     * receive current alarm information from Traffic Scan 3 side <P>
     *
     * @param alarm T_Alarm
     * @return false only if TS-IT CORBA method invocation fails, return true otherwise (including failure to save alarm)
     */
    public boolean sendAlarm(T_Alarm alarm) {
        log.info(METHOD_DIR_TS_ITPT + "sendAlarm() Start. " + LogAdapter.obj2Str(alarm,false));
        /* check int & ext link status, throw OBJECT_NOT_EXIST exception if any link is down */
        ActionHelper.checkLinksStatus();

        try {
            /* [20050923] TMY: added data validity checking */
            if (!_validator.validate(alarm)) {
                log.error(METHOD_DIR_TS_ITPT + "sendAlarm() Error. Invalid alarm received. RET=" + false);
                return false;
            }

            /* get external link object, throw LinkManagerException if exception is encountered */
            Link extLink = _linkManager.getLink(Constant.IT_TS_LINK);

            /*if the interval time between the first filter status received time and current
             time is bigger than the timeout, then start the normal process and set initialized
             false
             */
            if (TimerHelper.isDelayTimerExpired()) {
                /* save alarm to cache & database, throw exception if saving encounters exception */
                _receiver.receive(alarm);
                extLink.setInitialEstab(false);
            }

            /* if ext link has just been established, add recv alarm to alarm status buffer where it will stay until first filter status setting is recv */
            if (extLink.isInitialEstab()) {
                BufferTSAlarmStatus.getInstance().add(alarm);
            }

            log.info(METHOD_DIR_TS_ITPT + "sendAlarm() End. RET=" + true);
            return true;
        }
        catch (Exception ex) {
            /* rollback cache if cannot save into cache/database */
            this.rollback(alarm);

            if (ex instanceof OBJECT_NOT_EXIST) {
                log.error(METHOD_DIR_TS_ITPT + "sendAlarm() Error.", ex);
                throw new OBJECT_NOT_EXIST();
            }
            else {
                log.error(METHOD_DIR_TS_ITPT + "sendAlarm() Error. RET=" + true, ex);
                return true;
            }
        }
    }

    /**
     * receive past speed information from Traffic Scan 3 side
     *
     * @param speed T_Speed
     * @return false only if past speed is invalid, return true otherwise
     */
    // [20051111] TMY: log actual number of T_RoadSegment structures detected in T_Speed
    // [20051121] TMY: Spawn a new thread to save past speed data to database, allowing sendPastSpeed() to return without waiting for completion of the potentially slow database write process
    public boolean sendPastSpeed(T_Speed speed) {
        log.info(METHOD_DIR_TS_ITPT + "sendPastSpeed() Start. " + LogAdapter.obj2Str(speed, false) + " Number of T_RoadSegment detected=" + getActualRoadSegmentCount(speed));  // suppress display of sub-structures
        if (log.isDebugEnabled())
            log.debug("Content of past speed data: " + LogAdapter.obj2Str(speed));
        /* check int & ext link status, throw exception if any link is down */
        ActionHelper.checkLinksStatus();

        try {
            if (!_validator.validate(speed)) {
                log.error(METHOD_DIR_TS_ITPT + "sendPastSpeed() Error. Invalid speed data received. RET=" + false);
                return false;
            }

            // [20051121] TMY: Spawn a new thread to save past speed data to database, allowing sendPastSpeed() to return without waiting for completion of the potentially slow database write process
            new Thread(new SendPastSpeedHandlingRunnable(speed)).start();
            //_processor.process(speed);
            _bao.release(BeanFactory.getSystemAlarmNoTrafficMeasureData());

            log.info(METHOD_DIR_TS_ITPT + "sendPastSpeed() End. RET=" + true);
            return true;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_TS_ITPT + "sendPastSpeed() Error. RET=" + true, ex);
            return true;
        }
    }

    /**
     * receive past alarm information from Traffic Scan 3 side
     *
     * @param alarm T_PastAlarm
     * @return false only if past alarm is invalid, return true otherwise
     */
    // [20051111] TMY: Log actual number of T_ListPastAlarm structures detected in T_PastAlarm for sendPastAlarm()
    // [20051121] TMY: Spawn a new thread to filter and save past alarm to database, allowing sendPastAlarm() to return without waiting for completion of any potentially slow processing
    public boolean sendPastAlarm(T_PastAlarm alarm) {
        log.info(METHOD_DIR_TS_ITPT + "sendPastAlarm() Start. " + LogAdapter.obj2Str(alarm) + " Number of T_ListPastAlarm detected=" + getActualListPastAlarmCount(alarm));
        /* check int & ext link status, throw exception if any link is down */
        ActionHelper.checkLinksStatus();

        try {
            if (!_validator.validate(alarm)) {
                log.error(METHOD_DIR_TS_ITPT + "sendPastAlarm() Error. Invalid past alarm received. RET=" + false);
                return false;
            }

            // [20051121] TMY: Spawn a new thread to filter and save past alarm to database, allowing sendPastAlarm() to return without waiting for completion of any potentially slow processing
            new Thread(new SendPastAlarmHandlingRunnable(alarm)).start();
            //_processor.process(alarm);

            log.info(METHOD_DIR_TS_ITPT + "sendPastAlarm() End. RET=" + true);
            return true;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_TS_ITPT + "sendPastAlarm() Error. RET=" + true, ex);
            return true;
        }
    }

    /**
     * receive filter status from Traffic Scan 3 side
     *
     * @param status T_FilterStatus
     * @return false only if filter status setting is invalid, return true otherwise
     */
    public boolean sendFilterStatus(T_FilterStatus status) {
        /* handle filter status from TS Intf GUI */
        boolean isSimFiltered = (status.filterValue == Constant.SIMULATE_FILTER);
        boolean isSimNonFiltered = (status.filterValue == Constant.SIMULATE_NONFILTER);
        if (isSimFiltered || isSimNonFiltered) {
            boolean result = true;
            log.info(METHOD_DIR_GUI_TSI + "sendFilterStatus() Start. " + LogAdapter.obj2Str(status, false));
            try {
                if (isSimFiltered) {
                    status.filterValue = Constant.FILTERED_ALARM;
                }
                if (isSimNonFiltered) {
                    status.filterValue = Constant.NONFILTERD_ALARM;
                }
                DBCacheTSIFilterConfig.getInstance().insert(status);
                log.info(METHOD_DIR_GUI_TSI + "sendFilterStatus() End. RET=" + result);
            }
            catch (Exception ex) {
                log.error("DBCacheTSIFilterConfig insertion Error.");
                log.error(METHOD_DIR_GUI_TSI + "sendFilterStatus() Error. RET=" + result);
            }
            return result;
        }
        /* end of handling*/

        /* handle filter status from TS */
        log.info(METHOD_DIR_TS_ITPT + "sendFilterStatus() Start. " + LogAdapter.obj2Str(status, false));
        /* check int & ext link status, throw exception if any link is down */
        ActionHelper.checkLinksStatus();

        try {
            _processor.process(status);

            /* if the filter status is the first one received since link connection/reconnection, then start delay timer.
             upon expiry of delay timer, the buffered alarm status will be handled */
            if (!TimerHelper.isFirstFilterStatusReceived()) {
                handleFirstFilterStatus();
            }

            log.info(METHOD_DIR_TS_ITPT + "sendFilterStatus() End. RET=" + true);
            return true;
        }
        catch (Exception ex) {
            if (ex instanceof InvalidValueException) {
                log.error(METHOD_DIR_TS_ITPT + "sendFilterStatus() Error. Invalid filter status setting received. RET=" + false);
                return false;
            }
            else {
                log.error(METHOD_DIR_TS_ITPT + "sendFilterStatus() Error. RET=" + true, ex);
                return true;
            }
        }
    }

    /**
     * recevie ping from Traffic Scan 3 side, if the link is still up, return true.
     *
     * @return true always
     */
    public boolean sendPing() {
        log.info(METHOD_DIR_TS_ITPT + "sendPing() Start.");

        /* [20050913] TMY: set flag for first TS-IT Ping */
        ActionHelper.setFirstTSITPingRecvFlag(true);

        Link link = null;
        try {
            link = _linkManager.getLink(Constant.IT_TS_LINK);

            TimerHelper.setLastPingTime(System.currentTimeMillis());

            if (link.isLinkUp()) {
                java.lang.Object lockPingTimeout = ITTSUtil.getLockPingTimeout();
                synchronized (lockPingTimeout) {
                    lockPingTimeout.notifyAll();
                }
            }
            else {
                // first TS->IT ping is received, notify all threads waiting on this lock
                java.lang.Object lockFirstPingTimeout = ITTSUtil.getLockFirstPingTimeout();
                synchronized (lockFirstPingTimeout) {
                    lockFirstPingTimeout.notifyAll();
                }
            }

            log.info(METHOD_DIR_TS_ITPT + "sendPing() End. RET=" + true);
        }
        catch (LinkManagerException ex) {
            log.error(METHOD_DIR_TS_ITPT + "sendPing() Error. Failed to get link object from LinkManager. RET=" + true, ex);
        }
        return true;
    }

    /**
     * rollback the current alarm
     *
     * @param alarm T_Alarm
     * */
    private void rollback(T_Alarm alarm) {
        DBCacheTSFault dbCacheTSFault = DBCacheTSFault.getInstance();
        BufferTSAlarm bufferTSAlarm = BufferTSAlarm.getInstance();
        try {
            dbCacheTSFault.remove(IDHelper.getAlarmCache_ID(alarm));
            bufferTSAlarm.remove(alarm);
        }
        catch (Exception ex) {
            log.error("Rollback DBCacheTSFault Error.", ex);
        }
    }


    /**
     * handles the first filter status setting received after link
     * connection/reconnection.
     * Starts the delay timer. Timeout for delay timer is checked periodically
     * instead of letting it sleep for the pre-defined timeout duration so that
     * changes can still be made on the fly for the timeout duration specified
     * in the trafficscan.properties file while the delay timer is running.
     */
    private void handleFirstFilterStatus() {
        final long DELAYTIMER_CHK_INTERVAL = 5000L; // delay timer timeout checking interval

        TimerHelper.setFirstFilterStatusRecvTime(System.currentTimeMillis());
        new Thread(new Runnable() {
            public void run() {
                log.info("Send alarm status delay timer Start.");
                while (true) {
                    if (TimerHelper.isDelayTimerExpired()) {
                        /* Delay timer has expired, send buffered alarm status (if any) to OIE */
                        log.info("Send alarm status delay timer End.");
                        try {
                            int bufSize = _bufferTSAlarmStatus.size();
                            if (bufSize > 0) {
                                log.info("Handle buffered alarm status Start. Buffer size=" + bufSize);
                                if (log.isDebugEnabled())
                                    log.debug("Content of alarm status buffer: " + _bufferTSAlarmStatus.toString());
                                _bufferTSAlarmStatus.manipulate();
                                log.info("Handle buffered alarm status End.");
                            }
                            else {
                                log.info("Alarm status buffer is empty.");
                            }
                        }
                        catch (Exception ex) {
                            log.error("Handle buffered alarm status Error.", ex);
                        }
                        // [20051012] TMY: break out of while loop after attempt is made to handle buffered alarms, regardless of whether exception is encountered
                        break;
                    }
                    else {
                        /* Delay timer has not expired yet, check again later */
                        try {
                            Thread.sleep(DELAYTIMER_CHK_INTERVAL);
                        }
                        catch (InterruptedException interrupted) {
                            log.warn("Delay timer sleep interrupted.");
                        }
                    }
                }
            }
        }).start();
    }

    /**
     * Get the actual number of T_RoadSegment structures detected in T_Speed
     * @param speed T_Speed structure containing the array of T_RoadSegment structures
     * @return actual number of T_RoadSegment structures detected in T_Speed
     */
    // [20051111] TMY: added method for getting actual no. of T_RoadSegment structures detected in T_Speed
    private static int getActualRoadSegmentCount(T_Speed speed) {
        if ((speed != null) && (speed.roadSegment != null))
            return speed.roadSegment.length;
        else
            return 0;
    }

    /**
     * Get the actual number of T_ListPastAlarm structures detected in T_PastAlarm
     * @param alarm T_PastAlarm structure containing the array of T_ListPastAlarm structures
     * @return actual number of T_ListPastAlarm structures detected in T_PastAlarm
     */
    // [20051111] TMY: added method for getting actual no. of T_ListPastAlarm structures detected in T_PastAlarm
    private static int getActualListPastAlarmCount(T_PastAlarm alarm) {
        if ((alarm != null) && (alarm.listPastAlarm != null))
            return alarm.listPastAlarm.length;
        else
            return 0;
    }

    /**
     * Runnable to handle sending of current speed data to DEM via OIE
     * <p>Title: SendSpeedHandlingRunnable</p>
     * <p>Description: Itransport and TrafficScan 3 Interface</p>
     * <p>Copyright: Copyright (c) 2005</p>
     * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
     * @author Tok Meng Yong
     * @version 1.0
     */
    private class SendSpeedHandlingRunnable implements Runnable {
        private static final String THDNAME = "[SendSpeedHandlingRunnable] ";
        private T_Speed _speed = null;

        public SendSpeedHandlingRunnable(T_Speed speed) {
            this._speed = speed;
        }

        public void run() {
            try {
                boolean ret = BeanFactory.getCorbaClientOIE().push(this._speed); //push current speed to OIEngine
                if (!ret)
                    log.error(THDNAME + "Error forwarding speed data beyond OIE. TSO_Traffic_Measure() returned FALSE.");
            }
            catch (Exception ex) {
                log.error(THDNAME + "Error forwarding speed data to OIE.", ex);
            }
        }
    }

    /**
     * Runnable to save past speed data into database
     * <p>Title: SendPastSpeedHandlingRunnable</p>
     * <p>Description: Itransport and TrafficScan 3 Interface</p>
     * <p>Copyright: Copyright (c) 2005</p>
     * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
     * @author Tok Meng Yong
     * @version 1.0
     */
    private class SendPastSpeedHandlingRunnable implements Runnable {
        private static final String THDNAME = "[SendPastSpeedHandlingRunnable] ";
        private T_Speed _pastSpeed = null;

        public SendPastSpeedHandlingRunnable(T_Speed pastSpeed) {
            this._pastSpeed = pastSpeed;
        }

        public void run() {
            try {
                _processor.process(this._pastSpeed);
            }
            catch (Exception ex) {
                log.error(THDNAME + "Process past speed Error.", ex);
            }
        }
    }

    /**
     * Runnable to handle filtering and saving of past alarms
     * <p>Title: SendPastAlarmHandlingRunnable</p>
     * <p>Description: Itransport and TrafficScan 3 Interface</p>
     * <p>Copyright: Copyright (c) 2005</p>
     * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
     * @author Tok Meng Yong
     * @version 1.0
     */
    private class SendPastAlarmHandlingRunnable implements Runnable {
        private static final String THDNAME = "[SendPastAlarmHandlingRunnable] ";
        private T_PastAlarm _pastAlarm = null;

        public SendPastAlarmHandlingRunnable(T_PastAlarm pastAlarm) {
            this._pastAlarm = pastAlarm;
        }

        public void run() {
            try {
                _processor.process(this._pastAlarm);
            }
            catch (Exception ex) {
                log.error(THDNAME + "Process past alarm Error.", ex);
            }
        }
    }
}