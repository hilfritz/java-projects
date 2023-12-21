package itransport.oim.intf.ts.client;

import itransport.TSTrafficMeasure;
import itransport.TS_Alarm;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.common.ServiceLocator;
import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.LogAdapter;
import itransport.oim.ts.corba.TS_OIE_Interface;

import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;

import TS2IT.T_Alarm;
import TS2IT.T_RoadSegment;
import TS2IT.T_Speed;

/**
 * <p>Title: CorbaClientOIE</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * CorbaClientOIE: Corba client object for invoking methods provided by OIE</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.2
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050919  TMY       Renamed OIEITClient to CorbaClientOIE
 * 1.1        20050919  TMY       Added description to class
 * 1.2        20051122  TMY       Log content of speed data sent to OIE at debug level
 */

public class CorbaClientOIE {
    private static Logger log = Logger.getLogger(CorbaClientOIE.class);

    private ServiceLocator _locator = null;
    private final static String METHOD_DIR_TSI_OIE = "TSI->OIE: ";
    private Link _link = null;

    public CorbaClientOIE() {
        _locator = ServiceLocator.getInstance();
    }

    /**
     * push T_Speed[] data to OIE, invoke TS_OIE_Interface's method <p>
     * TSO_Traffic_Measure (itransport.TSTrafficMeasure[] TrafficMeasureSequence)
     *
     * @param speed T_Speed[]
     * @return boolean
     * @exception Exception
     */
    public boolean push(T_Speed speed) throws Exception {
        if (log.isDebugEnabled())
            log.debug("Convert T_Speed to TSTrafficMeasure[] Start. " + LogAdapter.obj2Str(speed));
        TS_OIE_Interface clientOIE = _locator.getTSOIEInterface();
        T_RoadSegment[] roads = speed.roadSegment;
        int len = roads.length;
        TSTrafficMeasure[] measures = new TSTrafficMeasure[len];
        T_RoadSegment segment = null;
        for (int i = 0; i < len; i++) {
            segment = roads[i];
            TSTrafficMeasure dto = new TSTrafficMeasure(segment.linkID,
                segment.computedDate, segment.averageSpeed,
                segment.straightThroughSpeed, segment.rightTurnSpeed,
                segment.leftTurnSpeed, segment.sampleSize,
                segment.standardDeviation, segment.confidenceLevel,
                segment.reconstitution);
            measures[i] = dto;
        }
        if (log.isDebugEnabled())
            log.debug("Convert T_Speed to TSTrafficMeasure[] End. " + LogAdapter.obj2Str(measures));

        try {
            log.info(METHOD_DIR_TSI_OIE + " TSO_Traffic_Measure() Start. " + LogAdapter.obj2Str(measures, false));
            if (log.isDebugEnabled())
                log.debug("Content of speed data sent to OIE: " + LogAdapter.obj2Str(measures));
            boolean result = clientOIE.TSO_Traffic_Measure(measures);
            log.info(METHOD_DIR_TSI_OIE + "TSO_Traffic_Measure() End. RET=" + result);
            return result;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_TSI_OIE + "TSO_Traffic_Measure() Error.", ex);
            this.errorHandler();
            throw new OBJECT_NOT_EXIST();
        }
    }

    /**
     * ping oie corba server, invoke TS_OIE_Interface's method <p>
     *
     * @return boolean
     * @exception Exception
     */
    public boolean ping() throws Exception {
        log.info(METHOD_DIR_TSI_OIE + "TSO_Ping() Start.");
        TS_OIE_Interface clientOIE = _locator.getTSOIEInterface();
        try {
            boolean result = clientOIE.TSO_Ping();
            log.info(METHOD_DIR_TSI_OIE + "TSO_Ping() End. RET=" + result);
            return result;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_TSI_OIE + "TSO_Ping() Error.", ex);
            this.errorHandler();
            throw new OBJECT_NOT_EXIST();
        }
    }

    /**
     * push current alarm to OIE, invoke TS_OIE_Interface's method <p>
     * boolean TSO_Current_Alarm (in itransport.TS_Alarm alarm)
     *
     * @param alarm T_Alarm
     * @return boolean
     * @exception Exception
     */
    public boolean push(T_Alarm alarm) throws Exception {
        log.debug("Convert T_Alarm to TS_Alarm Start. " + LogAdapter.obj2Str(alarm,false));
        TS_OIE_Interface clientOIE = _locator.getTSOIEInterface();
        TS_Alarm tsAlarm = new TS_Alarm(alarm.sendingDate, alarm.triggeringDate,
                                        alarm.classID,
                                        alarm.instanceID, alarm.attributeCode,
                                        alarm.attributeValue);
        log.debug("Convert T_Alarm to TS_Alarm End. " + LogAdapter.obj2Str(tsAlarm,false));

        try {
            log.info(METHOD_DIR_TSI_OIE + "TSO_Current_Alarm() Start. " + LogAdapter.obj2Str(tsAlarm, false));
            boolean result = clientOIE.TSO_Current_Alarm(tsAlarm);
            log.info(METHOD_DIR_TSI_OIE + "TSO_Current_Alarm() End. RET=" + result);
            return result;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_TSI_OIE + "TSO_Current_Alarm() Error.", ex);
            this.errorHandler();
            throw new OBJECT_NOT_EXIST();
        }
    }

    /**
     * push T_Alarm[] to OIE, invoke TS_OIE_Interface's method <p>
     * boolean TSO_Current_Alarm_Array (in itransport.TSAlarmSeq TSAlarmSequence)
     *
     * @param alarms T_Alarm[]
     * @return boolean
     * @exception Exception
     */
    public boolean push(T_Alarm[] alarms) throws Exception {
        if (log.isDebugEnabled())
            log.debug("Convert T_Alarm[] to TS_Alarm[] Start. " + LogAdapter.obj2Str(alarms));
        TS_OIE_Interface clientOIE = _locator.getTSOIEInterface();
        int length = alarms.length;
        TS_Alarm[] tsAlarms = new TS_Alarm[length];
        for (int i = 0; i < length; i++) {
            TS_Alarm tsAlarm = new TS_Alarm(alarms[i].sendingDate,
                                            alarms[i].triggeringDate,
                                            alarms[i].classID, alarms[i].instanceID,
                                            alarms[i].attributeCode,
                                            alarms[i].attributeValue);
            tsAlarms[i] = tsAlarm;
        }
        if (log.isDebugEnabled())
            log.debug("Convert T_Alarm[] to TS_Alarm[] End. " + LogAdapter.obj2Str(tsAlarms));

        try {
            log.info(METHOD_DIR_TSI_OIE + "TSO_Current_Alarm_Array() Start. " + LogAdapter.obj2Str(tsAlarms));
            boolean result = clientOIE.TSO_Current_Alarm_Array(tsAlarms);
            log.info(METHOD_DIR_TSI_OIE + "TSO_Current_Alarm_Array() End. RET=" + result);
            return result;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_TSI_OIE + "TSO_Current_Alarm_Array() Error.", ex);
            this.errorHandler();
            throw new OBJECT_NOT_EXIST();
        }
    }

    private void errorHandler() {
        try {
            _link = LinkManager.getInstance().getLink(Constant.OIE_IT_LINK);
            _link.setLinkStatus(false);
        }
        catch (LinkManagerException ex) {
            // exception already logged within LinkManager
        }
    }
}