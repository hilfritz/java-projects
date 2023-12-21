package itransport.oim.intf.ts.function;

import itransport.library.common.exception.InvalidValueException;
import itransport.oim.intf.ts.cache.DBCacheTSFault;
import itransport.oim.intf.ts.cache.DBCacheTSIFilterConfig;
import itransport.oim.intf.ts.cache.ICache;
import itransport.oim.intf.ts.client.CorbaClientOIE;
import itransport.oim.intf.ts.sql.operation.IDAOTSFault;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.Filter;
import itransport.oim.intf.ts.util.IDHelper;
import itransport.oim.intf.ts.util.LogAdapter;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_Speed;

/**
 * <p>Title: Processor</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>Processor: Implementation class for IProcessor interface<p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class Processor
    implements IProcessor {
    private static Logger log = Logger.getLogger(Processor.class);

    private ISaver _saver = null;
    private IValidator _validator = null;
    private CorbaClientOIE _corbaClientOIE = null;
    private ICache _dbCacheTSIFilterConfig = null;
    private ICache _dbCacheTSFault = null;

    public Processor() {
        init();
    }

    private void init() {
        _saver = BeanFactory.getSaver();
        _corbaClientOIE = BeanFactory.getCorbaClientOIE();
        _validator = BeanFactory.getValidator();
        _dbCacheTSIFilterConfig = DBCacheTSIFilterConfig.getInstance();
        _dbCacheTSFault = DBCacheTSFault.getInstance();
    }

    /**
     * Process Current Alarm. The following is steps:<p>
     * 1. push alarm to OIEngine <p>
     * 2. if the alarm is a release alarm then remove the alarm from db and cache
     *
     * @param alarm T_Alarm
     * @exception Exception
     * */
    public void process(T_Alarm alarm) throws Exception {
        if (_corbaClientOIE.push(alarm)) {
            if (alarm.attributeValue == Constant.RELEASED_ALARM) {
                this.releaseAlarm(alarm);
            }
        }
    }

    /**
     * process current alarm array. the following is steps:<p>
     * 1. push alarms to OIEngine <p>
     * 2. check every alarm in the array, if the alarm is a release alarm then <p>
     * remove the alarm from db and cache
     *
     * @param alarms T_Alarm[]
     * @exception Exception
     * */
    public void process(T_Alarm[] alarms) throws Exception {
        int index = alarms.length;
        if (_corbaClientOIE.push(alarms)) {
            for (int i = 0; i < index; i++) {
                try {
                    if (alarms[i].attributeValue == Constant.RELEASED_ALARM) {
                        this.releaseAlarm(alarms[i]);
                    }
                }
                catch (Exception ex) {
                    log.error("Handle alarm array Error. (Index " + i + ") " + LogAdapter.obj2Str(alarms[i]), ex);
                }
            }
        }
    }

    /**
     * Process Past Alarm
     *
     * @param alarm T_PastAlarm
     * @exception Exception
     * */
    public void process(T_PastAlarm alarm) throws Exception {
        alarm = Filter.filter(alarm); // the invalid alarm should be filtered and create a new past alarm array
        _saver.save(alarm); // insert into dbo.HIST_TS_FAULT
    }

    /**
     * process single past alarm passed in
     *
     * @param pastAlarm T_ListPastAlarm
     * @exception Exception
     * */
    public void process(T_ListPastAlarm pastAlarm) throws Exception {
        /* validate the T_ListPastAlarm passed in*/
        if (!_validator.validate(pastAlarm)) {
            this.throwsInvalidValueException();
        }

        /* filter the T_ListPastAlarm passed in*/
        if (!Filter.isValidReleaseDate(pastAlarm)) {
            return;
        }

        _saver.save(pastAlarm); // save the pastAlarm into dbo.HIST_TS_FAULT
    }

    /**
     * process Past Speed
     *
     * @param speed T_Speed
     * @exception Exception
     * */
    public void process(T_Speed speed) throws Exception {
        _saver.save(speed);
    }

    /**
     * process filter status passed in, if filter status exists in database,<p>
     * update the record, otherwise insert it.
     *
     * @param filter T_FilterStatus
     * @exception Exception
     * */
    public void process(T_FilterStatus filter) throws Exception {
        if (!_validator.validate(filter)) {
            this.throwsInvalidValueException();
        }
        _saver.save(filter); // manipulate database
        _dbCacheTSIFilterConfig.insert(filter); // modify cache
    }

    /**
     * throws a new InvalidValueException
     *
     * @exception InvalidValueException
     * */
    private void throwsInvalidValueException() throws InvalidValueException {
        throw new InvalidValueException("Invalid Value");
    }

    /**
     * the following lists the steps for handling a closed alarm: <p>
     *
     * step 1: get open alarm corresponding to the closed alarm from the DBO.TS_Fault cache <p>
     * step 2: generate a past alarm based on the open/closed alarm <p>
     * step 3: call process(T_ListPastAlarm) to handle the generated past alarm <p>
     * step 4: remove the open and closed alarm from DBO.TS_Fault <p>
     * step 5: remove the open and closed alarm from the DBO.TS_Fault cache <p>
     *
     * @param alarm T_Alarm
     * @exception Exception
     * */
    private void releaseAlarm(T_Alarm alarm) throws Exception {
        /* step 1: get open alarm corresponding to the closed alarm from the DBO.TS_Fault cache */
        String alarmID = IDHelper.getAlarm_ID(alarm);
        String openAlarmID = alarmID + "_" + Constant.OPEN_ALARM;
        String closeAlarmID = alarmID + "_" + Constant.RELEASED_ALARM;
        T_Alarm open = (T_Alarm) _dbCacheTSFault.get(openAlarmID);

        if (open != null) {
            /* step 2: generate a past alarm based on the open/closed alarm */
            T_ListPastAlarm past = new T_ListPastAlarm(open.triggeringDate, alarm.triggeringDate,
                alarm.classID, alarm.instanceID,
                alarm.attributeCode);

            /* step 3: call process(T_ListPastAlarm) to handle the generated past alarm */
            this.process(past);

            /* step 4: remove the open and closed alarm from DBO.TS_Fault */
            IDAOTSFault dao = BeanFactory.getDAOTSFault();
            dao.delete(alarmID);

            /* step 5: remove the open and closed alarm from the DBO.TS_Fault cache */
            _dbCacheTSFault.remove(openAlarmID);
            _dbCacheTSFault.remove(closeAlarmID);
        }
        else {
            // open alarm corresponding to closed alarm is not found in DBO.TS_Fault cache
            log.info("Closed alarm discarded. Open alarm not found in DBO.TS_Fault cache. " + LogAdapter.obj2Str(alarm, false));
        }
    }
}