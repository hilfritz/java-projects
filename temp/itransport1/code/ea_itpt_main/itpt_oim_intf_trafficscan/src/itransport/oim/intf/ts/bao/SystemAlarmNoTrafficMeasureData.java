package itransport.oim.intf.ts.bao;

import itransport.oim.intf.ts.util.PropertiesTSIntf;

/**
 * <p>Title: SystemAlarmNoTrafficMeasureData</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>SystemAlarmNoTrafficMeasureData: Implementation of AbstractSystemAlarm class for
 * no traffic measure data<p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed IdleAlarm to SystemAlarmNoTrafficMeasureData
 * 1.1        20050920  TMY       Added description for class
 */

public class SystemAlarmNoTrafficMeasureData
    extends AbstractSystemAlarm {
    private static final String CLASSNAME = "[SystemAlarmNoTrafficMeasureData] ";

    private final static String OPEN_SUCCESS_MESSAGE =
        CLASSNAME + "Generated Current Open Alarm(No Traffic Measure Data Alarm). ";
    private final static String OPEN_FAIL_MESSAGE =
        CLASSNAME + "Handle Current Open Alarm(No Traffic Measure Data Alarm) Error. ";
    private final static String CLOSE_SUCCESS_MESSAGE =
        CLASSNAME + "Generated Current Alarm Closure(No Traffic Measure Data Alarm). ";
    private final static String CLOSE_FAIL_MESSAGE =
        CLASSNAME + "Handle Current Alarm Closure(No Traffic Measure Data Alarm) Error. ";

    public SystemAlarmNoTrafficMeasureData() {
        super.classID = PropertiesTSIntf.getTrafficMeasureClassID();
        super.instanceID = PropertiesTSIntf.getTrafficMeasureInstanceID();
        super.attributeCode = PropertiesTSIntf.getTrafficMeasureAttributeCode();
        super.msgOpenSuccess = OPEN_SUCCESS_MESSAGE;
        super.msgOpenFailure = OPEN_FAIL_MESSAGE;
        super.msgCloseSuccess = CLOSE_SUCCESS_MESSAGE;
        super.msgCloseFailure = CLOSE_FAIL_MESSAGE;
    }

    /**
     * load properties file
     *
     * */
    public synchronized void loadConfig() {
        super.classID = PropertiesTSIntf.getTrafficMeasureClassID();
        super.instanceID = PropertiesTSIntf.getTrafficMeasureInstanceID();
        super.attributeCode = PropertiesTSIntf.getTrafficMeasureAttributeCode();
    }
}