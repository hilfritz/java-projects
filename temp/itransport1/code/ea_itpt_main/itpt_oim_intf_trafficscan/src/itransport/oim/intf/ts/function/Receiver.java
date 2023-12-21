package itransport.oim.intf.ts.function;

import itransport.library.common.exception.InvalidValueException;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.cache.BufferTSAlarm;
import itransport.oim.intf.ts.cache.DBCacheTSFault;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.Filter;
import TS2IT.T_Alarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_Speed;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * concrete object to implement interface IReceiver <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class Receiver
    implements IReceiver {
    private ISaver _saver = BeanFactory.getSaver();
    private IValidator _validator = BeanFactory.getValidator();
    private BufferTSAlarm _bufferTSAlarm = BufferTSAlarm.getInstance();
    private DBCacheTSFault _dbCacheTSFault = DBCacheTSFault.getInstance();

    /**
     * receive current Alarm information. save it into DBCacheTSFault and database <p>
     * the following is steps : <p>
     * 1. validate the data passed in <p>
     * 2. filter the data passed in <p>
     * 3. save data into BufferTSAlarm and DBCacheTSFault<p>
     * 4. save data into database <p>
     *
     * @param alarm T_Alarm
     * @exception Exception
     * */
    public void receive(T_Alarm alarm) throws Exception {
        /* step 1: validate alarm fields */
        if (!_validator.validate(alarm)) {
            this.throwsInvalidValueException();
        }

        /* step 2: filter or discard alarm */
        if (Filter.isFilteredAlarm(alarm) || Filter.isDiscardedAlarm(alarm)) {
            return;
        }

        /* step 3: put alarm into BufferTSAlarm and DBCacheTSFault */
        if (LinkManager.getInstance().getLink(Constant.OIE_IT_LINK).isLinkUp()) {
            _bufferTSAlarm.add(alarm);  //alarm is placed into buffer only if int link is up
        }
        _dbCacheTSFault.insert(alarm);

        /* step 4: write current alarm into database */
        _saver.save(alarm);
    }

    /**
     * rollback the insertion of a current alarm
     *
     * @param alarm T_Alarm
     * */
    private void rollback(T_Alarm alarm) {
        _bufferTSAlarm.remove(alarm);
        _dbCacheTSFault.remove(alarm);
    }

    /**
     * receive current alarm array
     *
     * @param alarms T_Alarm[]
     * @exception Exception
     * */
    public void receive(T_Alarm[] alarms) throws Exception {
        int length = alarms.length;
        for (int i = 0; i < length; i++) {
            this.receive(alarms[i]);
        }
    }

    /**
     * receive past alarm information
     *
     * @param pastAlarm T_PastAlarm
     * @exception Exception
     * */
    public void receive(T_PastAlarm pastAlarm) throws Exception {}

    /**
     * receive past speed information
     *
     * @param speed T_Speed
     * @exception Exception
     * */
    public void receive(T_Speed speed) throws Exception {}

    /**
     * throws a new InvalidValueException
     *
     * @exception InvalidValueException
     * */
    private void throwsInvalidValueException() throws InvalidValueException {
        throw new InvalidValueException("Invalid Value");
    }
}