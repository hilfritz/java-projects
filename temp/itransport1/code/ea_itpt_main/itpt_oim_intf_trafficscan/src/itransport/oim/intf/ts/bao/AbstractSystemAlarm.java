package itransport.oim.intf.ts.bao;

import itransport.oim.intf.ts.function.IReceiver;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.LogAdapter;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>Title: AbstractSystemAlarm</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * AbstractSystemAlarm: Abstract class for system generated alarms.
 * Currently, only link status alarm and no traffic measure data alarm fall into
 * this category.
 * Specify the attributes & functionalities common to these system alarms <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Added description for class
 */

public abstract class AbstractSystemAlarm {
    private static Logger log = Logger.getLogger(AbstractSystemAlarm.class);
    protected String classID;
    protected String instanceID;
    protected String attributeCode;
    protected String msgOpenSuccess;
    protected String msgOpenFailure;
    protected String msgCloseSuccess;
    protected String msgCloseFailure;
    private boolean _released = true;  // indicate whether alarm is open/released
    private IReceiver _receiver = BeanFactory.getReceiver();

  /**
   * generate a no data receving alarm
   * @param sendingDate long
   * @param triggeringDate long
   * @param attributeValue short
   * @return T_Alarm
   */
    public T_Alarm generate(long sendingDate, long triggeringDate, short attributeValue) {
        return new T_Alarm(sendingDate, triggeringDate, classID, instanceID,
                           attributeCode, attributeValue);
    }

    /**
     * handling open alarm issue. the following is steps: <p>
     * 1. generate a new open alarm<p>
     * 2. treat the generated alarm as current alarm and call bao to handle it
     *
     * @exception Exception
     * */
    public synchronized void open() throws Exception {
        if (!this.isReleased()) {
            return;
        }

        long triggeringDate = System.currentTimeMillis();
        long sendingDate = triggeringDate;
        T_Alarm alarm = this.generate(sendingDate, triggeringDate, Constant.OPEN_ALARM);
        String strAlarm = LogAdapter.obj2Str(alarm, false);
        try {
            log.info(msgOpenSuccess + strAlarm);
            _receiver.receive(alarm);
            _released = false;
        }
        catch (Exception ex) {
            _released = true;
            log.error(msgOpenFailure + strAlarm, ex);
            throw new Exception(ex.getMessage());
        }
    }

    /**
     * generate a new closed alarm and treat the generated alarm as current alarm <p>
     * call bao's sendAlarm method to handle it.
     *
     * @exception Exception
     * */
    public synchronized void release() throws Exception {
        if (this.isReleased()) {
            return;
        }

        long triggeringDate = System.currentTimeMillis();
        long sendingDate = triggeringDate;
        T_Alarm alarm = this.generate(sendingDate, triggeringDate, Constant.RELEASED_ALARM);
        String strAlarm = LogAdapter.obj2Str(alarm, false);
        try {
            log.info(msgCloseSuccess + strAlarm);
            _receiver.receive(alarm);
            _released = true;
        }
        catch (Exception ex) {
            _released = false;
            log.error(msgCloseFailure + strAlarm);
            throw new Exception(ex.getMessage());
        }
    }

    /**
     * check whether the generated no data receiving alarm has been released
     *
     * @return boolean
     * */
    public synchronized boolean isReleased() {
        return _released;
    }

    /**
     * load properties file
     * */
    public abstract void loadConfig();
}