package itransport.oim.intf.umh;

import itransport.ITPT_UMH_GLAlarmClose_ListHolder;
import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.ITPT_UMH_ITSAlarmOpen_ListHolder;
import itransport.UMH_ITPT_WO;

import org.omg.CORBA.ORB;
import org.omg.CORBA.SystemException;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.NotFound;

/**
 * <p>Title: UMH Interface - UCorbaClientOIE</p>
 * <p>Description: Wrapper class for making CORBA method invocation on the CORBA server object provided by OIE </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050302  TMY     Modified UO_xxxx methods to throw OIENotConnectedException & CORBA SystemException to the calling methods
 * 3.0      20050327  TMY     Added timestamp to console log output
 * 5.2      20050421  TMY     Log exception stack trace to file
 * 5.5      20050511  TMY     Added details of initialisation failure to log
 * 5.5.1    20050610  TMY     Remove inheritance from UEventDrivenThread and its corresponding methods
 * 5.5.1    20050610  TMY     Ensure ORB is shutdown if it exists
 */

public class UCorbaClientOIE /*extends UEventDrivenThread*/ {
    private static ULocator _locator = null;
    private static ULogger _log = ULogger.getLogger(UCorbaClientOIE.class);
    private static org.omg.CORBA.ORB _orb = null;
    private static org.omg.CosNaming.NamingContextExt _rootNameContextExt = null;
    private static itransport.umh.corba.UMH_OI _corbaClient = null;
    private static org.omg.CORBA.Object _ns_Obj = null;
    private static org.omg.CORBA.Object _obj = null;
    public static boolean started = false;

    private static final String _nameServiceName = "NameService";
    private static String _fullContextName = ""; // "ITRANSPORT/OI/umh_oi";
    private static String _strContextNameProject = "";
    private static String _strContextNameContext = "";
    private static String _strContextNameInterface = "";

    // [20050610] TMY: removed threaded implementation of UCorbaClientOIE
    // Task codes for event-driven tasks only
    //private static final int TASKCODE_UMHLINK_STATUS = 1;
    //private static final int TASKCODE_SMSSERVER_STATUS = 2;
    //private static final int TASKCODE_STAGINGSERVER_STATUS = 3;
    //private static final int TASKCODE_POWER_STATUS = 4;

    // input/output parameters holders
    //private static boolean _inUMHLinkStatus = false;
    //private static boolean _inSMSServerStatus = false;
    //private static boolean _inStagingServerStatus = false;

    private static int _inPowerStatus = 0;

    public UCorbaClientOIE() {
    }

    public UCorbaClientOIE(ULocator locator) {
        //super();
        _strContextNameProject = UConfigs.getContextNameProject();
        _strContextNameContext = UConfigs.getContextNameContextOIE();
        _strContextNameInterface = UConfigs.getContextNameIntf_UMHIntf_OIE();
        _fullContextName = _strContextNameProject + "/" + _strContextNameContext + "/" + _strContextNameInterface;
        _locator = locator;
    }

/*
    void performTask() {
        for (int i = 0; i < super._taskQueue.size(); i++) {
            Task task = (Task) _taskQueue.get(i);
            if (!task.taskCompleted) {
                switch (task.taskCode) {
                    case TASKCODE_UMHLINK_STATUS:
                        try {
                            task.taskResultInt = _corbaClient.UO_UMH_Link_Status(_inUMHLinkStatus);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultInt = UConsts.RES_FAILURE;
                            task.taskCompleted = false;
                            task.taskException = true;
                            task.taskExceptionDesc = e.toString();
                            _taskQueue.setElementAt(task, i);

                            // [20050421] TMY: log exception stack trace
                            _log.exception(e);
                        }
                        break;
                    case TASKCODE_SMSSERVER_STATUS:
                        try {
                            task.taskResultInt = _corbaClient.UO_SMS_Server_Status(
                                _inSMSServerStatus);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultInt = UConsts.RES_FAILURE;
                            task.taskCompleted = false;
                            task.taskException = true;
                            task.taskExceptionDesc = e.toString();
                            _taskQueue.setElementAt(task, i);

                            // [20050421] TMY: log exception stack trace
                            _log.exception(e);
                        }
                        break;
                    case TASKCODE_STAGINGSERVER_STATUS:
                        try {
                            task.taskResultInt = _corbaClient.UO_Stagging_Server_Status(
                                _inStagingServerStatus);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultInt = UConsts.RES_FAILURE;
                            task.taskCompleted = false;
                            task.taskException = true;
                            task.taskExceptionDesc = e.toString();
                            _taskQueue.setElementAt(task, i);

                            // [20050421] TMY: log exception stack trace
                            _log.exception(e);
                        }
                        break;
                    case TASKCODE_POWER_STATUS:
                        try {
                            task.taskResultInt = _corbaClient.UO_Power_Status(_inPowerStatus);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultInt = UConsts.RES_FAILURE;
                            task.taskCompleted = false;
                            task.taskException = true;
                            task.taskExceptionDesc = e.toString();
                            _taskQueue.setElementAt(task, i);

                            // [20050421] TMY: log exception stack trace
                            _log.exception(e);
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }
*/

    // [20050511] TMY: added details of intialisation failure to log
    public boolean init() throws Exception {
        String errDesc = ""; // error description if initialisation cannot complete for any stage
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_INIT_START);
        try {
            // 1. initialise the orb
            errDesc = "ORB initialisation failure";
            String[] args = new String[0];
            _orb = ORB.init(args, null);
            log("1. CorbaClientOIE - initialised the orb");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_INIT_INITORB);

            // 2. get reference to root naming context
            errDesc = "Get root naming context failure";
            _ns_Obj = _orb.resolve_initial_references(_nameServiceName);
            _rootNameContextExt = NamingContextExtHelper.narrow(_ns_Obj);
            log("2. CorbaClientOIE - got reference to root naming context");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_INIT_ROOTNAMECXT);

            // 3. resolve object corresponding to context name
            errDesc = "Resolve context name failure";
            _obj = _rootNameContextExt.resolve_str(_fullContextName);
            log("3. CorbaClientOIE - resolved object corresponding to context name " + _fullContextName);
            _log.debug( "", _fullContextName, UConsts.ERRCODE_CORBACLNTOIE_INIT_RESOLVENAME);

            // 4. get reference to client interface
            errDesc = "Get reference to CORBA client interface failure";
            _corbaClient = itransport.umh.corba.UMH_OIHelper.narrow(_obj);
            log("4. CorbaClientOIE - got reference to client interface");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_INIT_CLNTINTFREF);

            // 5. ready for CORBA method invocation
            log("5. CorbaClientOIE - ready for CORBA method invocation");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_INIT_DONE);
            return true;
        }
        catch (org.omg.CosNaming.NamingContextPackage.InvalidName ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTOIE_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTOIE_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (CannotProceed ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTOIE_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (NotFound ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTOIE_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTOIE_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
    }

    private static void log(String msg) {
        _log.info(msg);
    }

    public synchronized boolean startCorbaClient(boolean startSuspended) {
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_START_START);
        try {
            started = false;
            if (init()) {
                //super.startThread(startSuspended);
                started = true;
                _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_START_DONE);
            }
            else
                _log.error( "", "", UConsts.ERRCODE_CORBACLNTOIE_START_FAIL);
//            _locator.corbaManager.stopWaiting();
            return started;
        }
        catch (Exception ex) {
            started = false;
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBACLNTOIE_START_FAIL);
//            _locator.corbaManager.stopWaiting();

            // [20050421] TMY: log exception stack trace
            _log.exception(ex);

            //super.stopThread();
            return false;
        }
    }

    public synchronized void stopCorbaClient() {
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_STOP_START);
        try {
            started = false;
            //super.stopThread();

            // [20050610] TMY: ensure ORB is shutdown only if it exists
            if (_orb != null)
                _orb.shutdown(true);
            _orb = null;

            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTOIE_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBACLNTOIE_STOP_FAIL);

            // [20050421] TMY: log exception stack trace
            _log.exception(ex);
        }
    }

    //inform OIE the link between UMH and UMH interface is up/down
    public synchronized boolean UO_UMH_Link_Status(String id, boolean status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoUMHLinkStatusToText(status));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_START);
        log("UO_UMH_Link_Status() start");
        //true--up, false--down

        boolean res = false;
        try {
            // test pre-conditions
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_UMH_Link_Status(status) == UConsts.RES_SUCCESS) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true),
                                     UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_FAIL);
                res = false;
            }

//            _inUMHLinkStatus = status;
//            int index = super.addNewTask(new Task(TASKCODE_UMHLINK_STATUS), true);
//            Task task = super.startTask(index);
//            if (task.taskResultInt == UConsts.RES_SUCCESS) {
//                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_DONE);
//                return true;
//            }
//            else {
//                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_FAIL);
//                if (task.taskException)
//                    throw new Exception(task.taskExceptionDesc);
//                return false;
//            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_FAIL);
            _log.exception(ex);
           throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_UMH_Link_Status() end");
        return res;

        // Run in caller thread version
//        if (_corbaClient.UO_UMH_Link_Status(status) == UConsts.RES_SUCCESS)
//            return true;
//        else
//            return false;
    }

    //inform OIE the status of SMS server (currently not used)
    public boolean UO_SMS_Server_Status(String id, boolean status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoSMSServerStatusToText(status));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_START);
        log("UO_SMS_Server_Status() start");
        //true--up, false--down

        boolean res = false;
        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_SMS_Server_Status(status) == UConsts.RES_SUCCESS) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_FAIL);
                res = false;
            }

//            _inSMSServerStatus = status;
//            int index = super.addNewTask(new Task(TASKCODE_SMSSERVER_STATUS), true);
//            Task task = super.startTask(index);
//            if (task.taskResultInt == UConsts.RES_SUCCESS) {
//                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_DONE);
//                return true;
//            }
//            else {
//                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_FAIL);
//                if (task.taskException)
//                    throw new Exception(task.taskExceptionDesc);
//                return false;
//            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_SMS_Server_Status() end");
        return res;

        // Run in caller thread version
//        boolean res = false;
//        if (_corbaClient.UO_SMS_Server_Status(status) == UConsts.RES_SUCCESS)
//            res = true;
//        return res;
    }

    public boolean UO_Stagging_Server_Status(String id, boolean status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoStagingServerStatusToText(status));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_START);
        log("UO_Stagging_Server_Status() start");
        //true--up, false--down

        boolean res= false;
        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_Stagging_Server_Status(status) == UConsts.RES_SUCCESS) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_FAIL);
                res = false;
            }

//            _inStagingServerStatus = status;
//            int index = super.addNewTask(new Task(TASKCODE_STAGINGSERVER_STATUS), true);
//            Task task = super.startTask(index);
//            if (task.taskResultInt == UConsts.RES_SUCCESS) {
//                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_DONE);
//                return true;
//            }
//            else {
//                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_FAIL);
//                if (task.taskException)
//                    throw new Exception(task.taskExceptionDesc);
//                return false;
//            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Stagging_Server_Status() end");
        return res;

        // Run in caller thread version
//        boolean res = false;
//        if (_corbaClient.UO_Stagging_Server_Status(status) == UConsts.RES_SUCCESS)
//            res = true;
//        return res;
    }

    public boolean UO_Power_Status(String id, long statusTime, int status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoPowerStatusToText(statusTime, status));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_START);
        log("UO_Power_Status() start: Status " + Integer.toString(status));
        //1--AC Mode, 2--UPS Mode, 3--Shutdown

        boolean res = false;
        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            _inPowerStatus = status;
            if (_corbaClient.UO_Power_Status(_inPowerStatus) == UConsts.RES_SUCCESS) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_FAIL);
                res = false;
            }

//            _inPowerStatus = status;
//            int index = super.addNewTask(new Task(TASKCODE_STAGINGSERVER_STATUS), true);
//            Task task = super.startTask(index);
//            if (task.taskResultInt == UConsts.RES_SUCCESS) {
//                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_DONE);
//                return true;
//            }
//            else {
//                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_FAIL);
//                if (task.taskException)
//                    throw new Exception(task.taskExceptionDesc);
//                return false;
//            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Power_Status() end");
        return res;

        // Run in caller thread version
//        boolean res = false;
//        if (_corbaClient.UO_Power_Status(status) == UConsts.RES_SUCCESS)
//            res = true;
//        return res;
    }

    //request alarms from OIE, Buffer_Type-->0 for EMAS alarms, 1 for GLIDE alarms
    public ITPT_UMH_ITSAlarmOpen_ListHolder UO_Request_Message_AlarmOpen(String id, int bufferType, int bufferMaxBatchSize) throws Exception {
        ITPT_UMH_ITSAlarmOpen_ListHolder alarmList = new ITPT_UMH_ITSAlarmOpen_ListHolder();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmOpenToText(bufferType, bufferMaxBatchSize, alarmList));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_START);
        log("UO_Request_Message_AlarmOpen() start");

        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            alarmList.value = new ITPT_UMH_ITSAlarmOpen[bufferMaxBatchSize];
            if (_corbaClient.UO_Request_Message_AlarmOpen(bufferType, bufferMaxBatchSize, alarmList) ==
                UConsts.RES_SUCCESS) {
                msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmOpenToText(bufferType, bufferMaxBatchSize, alarmList));
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_DONE);
                log("UO_Request_Message_AlarmOpen() end");
                return alarmList;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_FAIL);
                return null;
            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
    }

    //request closed alarms from OIE, Buffer_Type-->always 1 for GLIDE alarms
    public ITPT_UMH_GLAlarmClose_ListHolder UO_Request_Message_AlarmClosed(String id, int bufferType, int bufferMaxBatchSize) throws Exception {
        ITPT_UMH_GLAlarmClose_ListHolder alarmList = new ITPT_UMH_GLAlarmClose_ListHolder();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmCloseToText(bufferType, bufferMaxBatchSize, alarmList));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_START);
        log("UO_Request_Message_AlarmClosed() start");

        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_Request_Message_AlarmClosed(bufferType, bufferMaxBatchSize,
                alarmList) == UConsts.RES_SUCCESS) {
                msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmCloseToText(bufferType, bufferMaxBatchSize, alarmList));
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_DONE);

                log("UO_Request_Message_AlarmClosed() end");
                return alarmList;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_FAIL);
                return null;
            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_FAIL);
            _log.exception(ex);
            throw ex;
        }
    }

    //inform OIE after Msg successfully sent to UMH. Buffer_Type-->0 for EMAS alarms, 1 for GLIDE alarm open, 2 for GLIDE alarm close
    public boolean UO_Message_Sent(String id, int bufferType, int[] msgIDList) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoMessageSentToText(bufferType, msgIDList));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_START);
        log("UO_Message_Sent() start");

        boolean res = false;
        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_Message_Sent(bufferType, msgIDList) == UConsts.RES_SUCCESS) {
                msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoMessageSentToText(bufferType, msgIDList));
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_FAIL);
                res = false;
            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Message_Sent() end");
        return res;
    }

    public boolean UO_Duplicate_Alarm(String id, ITPT_UMH_ITSAlarmOpen alarm, java.lang.String[] dupWOIDList) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoDupAlarmToText(alarm, dupWOIDList));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_START);
        log("UO_Duplicate_Alarm() start");

        boolean res = false;
        try {
            if (! _locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_Duplicate_Alarm(alarm, dupWOIDList) == UConsts.RES_SUCCESS) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_DONE);
                res = true;
            }
            else {
                res = false;
            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Duplicate_Alarm() end");
        return res;
    }

    public boolean UO_Work_Order(String id, UMH_ITPT_WO[] wos) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoWOToText(wos));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_WO_START);
        log("UO_Work_Order() start");

        boolean res = false;
        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_Work_Order(wos) == UConsts.RES_SUCCESS) {
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_WO_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_WO_FAIL);
                res = false;
            }
        }
        catch (OIENotConnectedException ex)  {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_WO_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_WO_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_WO_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Work_Order() end");
        return res;
    }

    public boolean UO_Ping(String id) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoPingToText());
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_PING_START);
        log("UO_Ping() start");
        boolean res = false;
        try {
            if (_corbaClient.UO_Ping()) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_PING_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PING_FAIL);
                res = false;
            }
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PING_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PING_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Ping() end");
        return res;
    }

    public boolean UO_Static_Data_Changed(String id) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoStaticDataChanged());
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_START);
        log("UO_Static_Data_Changed() start");
        boolean res = false;
        try {
            if (!_locator.eventManager.getOIEConnected()) {
                OIENotConnectedException ex1 = new OIENotConnectedException();
                throw ex1;
            }

            if (_corbaClient.UO_Static_Data_Changed() == UConsts.RES_SUCCESS) {
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_DONE);
                res = true;
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_FAIL);
                res = false;
            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("UO_Static_Data_Changed() end");
        return res;
    }
}