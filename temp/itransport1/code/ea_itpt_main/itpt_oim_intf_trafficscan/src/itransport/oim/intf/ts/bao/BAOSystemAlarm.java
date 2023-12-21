package itransport.oim.intf.ts.bao;

import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.TimerHelper;

/**
 * <p>Title: BAOSystemAlarm</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>BAOSystemAlarm: Implementation class for IBAOSystemAlarm.
 * Implement the business logic for system generated alarms (link status alarm &
 * no traffic measure data alarm)
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed SystemAlarmBAOImpl to BAOSystemAlarm
 * 1.1        20050920  TMY       Added description to class
 */

public class BAOSystemAlarm
    implements IBAOSystemAlarm {
    /**
     * release the alarm passed in
     *
     * @param alarm AbstractSystemAlarm
     * */
    public void release(AbstractSystemAlarm alarm) {
        long current = System.currentTimeMillis();
        /**
         * set lastAccessTime as current time
         * */
        if (alarm instanceof SystemAlarmNoTrafficMeasureData) {
            TimerHelper.setLastSpeedDataRecvTime(current);
        }
        if (!alarm.isReleased()) {
            /* raise a new thread to handle the releasing issue */
            Thread thread = new Thread(new ActionThread(Constant.RELEASE_ALARM_ACTION, alarm));
            thread.start();
        }
    }

    /**
     * Open alarm passed in, if any ping timeout is detected, this system <p>
     * will think the IT_TS_LINK is down already
     *
     * @param alarm AbstractSystemAlarm
     * */
    public void open(AbstractSystemAlarm alarm) {
        if (alarm.isReleased()) {
            Thread thread = new Thread(new ActionThread(Constant.OPEN_ALARM_ACTION, alarm));
            thread.start();
        }
    }
}