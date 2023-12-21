package itransport.oim.intf.ts.bao;

import itransport.oim.intf.ts.util.ActionHelper;
import itransport.oim.intf.ts.util.Constant;

import org.apache.log4j.Logger;

/**
 * <p>Title: ActionThread</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>ActionThread: Runnable interface for handling system generated alarm open/release <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Added description for class
 */

public class ActionThread
    implements Runnable {
    private static Logger log = Logger.getLogger(ActionThread.class);
    private int _action = -1; // indicate to open or release alarm, default value means doing nothing
    private AbstractSystemAlarm _alarm = null;
//    private final static String MSG_THD_START = "ActionThread Start.";
//    private final static String MSG_THD_END = "ActionThread End.";
//    private final static String MSG_THD_FAIL = "ActionThread Error.";

    public ActionThread(int action, AbstractSystemAlarm alarm) {
        this._action = action;
        this._alarm = alarm;
    }

    public void run() {
        String actionType = "";
        switch (_action) {
            case Constant.OPEN_ALARM_ACTION:
                actionType = "Open alarm ";
                break;
            case Constant.RELEASE_ALARM_ACTION:
                actionType = "Release alarm ";
                break;
            default:
                return;
        }

        String alarmInfo = _alarm.classID + "_" + _alarm.instanceID + "_" + _alarm.attributeCode;

        log.debug(actionType + "handling Start. " + alarmInfo);
        try {
            ActionHelper.handleSystemAlarm(_alarm, _action);
        }
        catch (Exception ex) {
            log.error(actionType + "handling Error. " + alarmInfo, ex);
        }
        log.debug(actionType + "handling End. " + alarmInfo);
    }
}