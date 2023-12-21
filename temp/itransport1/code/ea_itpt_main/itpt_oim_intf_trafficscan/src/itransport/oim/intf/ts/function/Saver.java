package itransport.oim.intf.ts.function;

import itransport.oim.intf.ts.sql.history.IDAOHistTSFault;
import itransport.oim.intf.ts.sql.history.IDAOHistTSTrafficMeasure;
import itransport.oim.intf.ts.sql.operation.IDAOTSFault;
import itransport.oim.intf.ts.sql.operation.IDAOTSIFilterConfig;
import itransport.oim.intf.ts.sql.operation.entity.FilterConfig;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.IDHelper;
import itransport.oim.intf.ts.util.LogAdapter;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_RoadSegment;
import TS2IT.T_Speed;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * concrete object to implement interface ISaver <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class Saver
    implements ISaver {
    private static Logger log = Logger.getLogger(Saver.class);
    /**
     * save current alarm passed in into database
     *
     * @param alarm T_Alarm
     * @exception SQLException
     * */
    public void save(T_Alarm alarm) throws SQLException {
        IDAOTSFault dao = BeanFactory.getDAOTSFault();
        dao.insert(alarm);
    }

    /**
     * save current alarm array passed in into database
     *
     * @param alarms T_Alarm[]
     * @exception SQLException
     * */
    public void save(T_Alarm[] alarms) throws SQLException {
        IDAOTSFault dao = BeanFactory.getDAOTSFault();
        dao.insert(alarms);
    }

    /**
     * save past alarm array passed in into database
     *
     * @param alarm T_PastAlarm
     * @exception SQLException
     * */

    public void save(T_PastAlarm alarm) throws SQLException {
        T_ListPastAlarm[] pastAlarms = alarm.listPastAlarm;
        IDAOHistTSFault dao = BeanFactory.getDAOHistTSFault();

        int length = 0;
        if (pastAlarms != null) {
            length = pastAlarms.length;
        }
        if (length == 0) {
            /* no past alarm to save to database */
            return;
        }

        List list = new ArrayList();
        for (int i = 0; i < length; i++) {
            if (!dao.isExist(pastAlarms[i])) {
                list.add(pastAlarms[i]);
            }
            else {
                log.info("Past alarm discarded. Past alarm already exist in DBO.HIST_TS_FAULT. " + LogAdapter.obj2Str(pastAlarms, false));
            }
        }

        int pastAlarmInsListSize = list.size();
        if (pastAlarmInsListSize <= 0) {
            return;
        }

        int index = 0;
        T_ListPastAlarm[] newPastAlarms = new T_ListPastAlarm[pastAlarmInsListSize];
        for (Iterator it = list.iterator(); it.hasNext(); ) {
            newPastAlarms[index] = (T_ListPastAlarm) it.next();
            index++;
        }

        dao.insert(newPastAlarms);
        /*if the past alarm doesn't exist in DB, insert it else discard the past alarm*/
        //dao.merge(past);
    }

    /**
     * save past alarm passed in into database
     *
     * @param pastAlarm T_ListPastAlarm
     * @exception SQLException
     * */
    public void save(T_ListPastAlarm pastAlarm) throws SQLException {
        IDAOHistTSFault dao = BeanFactory.getDAOHistTSFault();
        if (!dao.isExist(pastAlarm)) {
            dao.insert(pastAlarm);
        }
        else {
            log.info("Past alarm discarded. Past alarm already exist in DBO.HIST_TS_FAULT. " + LogAdapter.obj2Str(pastAlarm, false));
        }
    }

    /**
     * save past speed passed in into database
     *
     * @param speed T_Speed
     * @exception SQLException
     * */
    public void save(T_Speed speed) throws SQLException {
        T_RoadSegment[] roads = speed.roadSegment;
        IDAOHistTSTrafficMeasure dao = BeanFactory.getDAOHistTSTrafficMeasure();
        dao.insert(roads);
    }

    /**
     * save filter status passed in into database
     *
     * @param filter T_FilterStatus
     * @exception SQLException
     * */
    public void save(T_FilterStatus filter) throws SQLException {
        try {
            IDAOTSIFilterConfig dao = BeanFactory.getDAOTSIFilterConfig();
            String paramID = IDHelper.getFilterStatus_ID(filter);
            FilterConfig config = new FilterConfig();
            config.setFilterStatus(filter);

            if (dao.isExist(paramID)) {
                dao.update(config, paramID);
            }
            else {
                dao.insert(config);
            }
        }
        catch (Exception ex) {
            log.error("Error. " + LogAdapter.obj2Str(filter, false), ex);
            throw new SQLException(ex.getMessage());
        }
    }
}