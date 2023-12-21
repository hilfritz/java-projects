package itransport.oim.intf.ts.bao;

import itransport.oim.intf.ts.util.PropertiesTSIntf;

/**
 * <p>Title: SystemAlarmLinkStatus</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>SystemAlarmLinkStatus: it is the concrete system alarm class <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed LinkStatusAlarm to SystemAlarmLinkStatus
 * 1.1        20050920  TMY       Added description for class
 */

public class SystemAlarmLinkStatus
    extends AbstractSystemAlarm {
    private static final String CLASSNAME = "[SystemAlarmLinkStatus] ";

    private final static String OPEN_SUCCESS_MESSAGE =
        CLASSNAME + "Generated Current Open Alarm(Link Status Alarm). ";
    private final static String OPEN_FAIL_MESSAGE =
        CLASSNAME + "Handle Current Open Alarm(Link Status Alarm) Error. ";
    private final static String CLOSE_SUCCESS_MESSAGE =
        CLASSNAME + "Generated Current Alarm Closure(Link Status Alarm). ";
    private final static String CLOSE_FAIL_MESSAGE =
        CLASSNAME + "Handle Current Alarm Closure(Link Status Alarm) Error. ";

    public SystemAlarmLinkStatus() {
        super.classID = PropertiesTSIntf.getLinkClassID();
        super.instanceID = PropertiesTSIntf.getLinkInstanceID();
        super.attributeCode = PropertiesTSIntf.getLinkAttributeCode();

        super.msgOpenSuccess = OPEN_SUCCESS_MESSAGE;
        super.msgOpenFailure = OPEN_FAIL_MESSAGE;
        super.msgCloseSuccess = CLOSE_SUCCESS_MESSAGE;
        super.msgCloseFailure = CLOSE_FAIL_MESSAGE;
    }

    /**
     * load properties file
     * */
    public synchronized void loadConfig() {
        super.classID = PropertiesTSIntf.getLinkClassID();
        super.instanceID = PropertiesTSIntf.getLinkInstanceID();
        super.attributeCode = PropertiesTSIntf.getLinkAttributeCode();
    }
}