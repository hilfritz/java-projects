package itransport.oim.intf.umh;

import itransport.oim.intf.umh.corba.EqptStatus;
import itransport.oim.intf.umh.corba.FTPDone;
import itransport.oim.intf.umh.corba.GenericAlarmClose;
import itransport.oim.intf.umh.corba.GenericAlarmOpen;
import itransport.oim.intf.umh.corba.SMSRecv;
import itransport.oim.intf.umh.corba.ShutdownSignal;

import java.util.HashMap;

import org.omg.CORBA.ORB;
import org.omg.CORBA.SystemException;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.NotFound;

/**
 * <p>Title: UMH Interface - UCorbaClientUMH</p>
 * <p>Description: Wrapper class for making CORBA method invocation on the CORBA server object provided by UMH </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050228  TMY     Modified ITPT_UMH_xxx methods to call handleUMHLinkFailure() only when CORBA SystemException is encountered or when UMHIntf is not logged-in
 * 3.0      20050327  TMY     Added timestamp to console log
 * 5.2      20050422  TMY     Log exception stack trace to file
 * 5.5      20050511  TMY     Added details of initialisation failure to log
 * 5.5.1    20050610  TMY     Removed inheritance from UEventDrivenThread & corresponding inherited methods
 * 5.5.1    20050610  TMY     Ensure ORB is shutdown if it exists
 * 6.3.1    20060127  TMY     Keep track of the eqpt status that were sent to UMH, so that buffered initial status will not be negated
 * commented by ckc on 20 May 2010: this class is not in use anymore
 */

public class UCorbaClientUMH /*extends UEventDrivenThread*/ {

    private static ULogger _log = ULogger.getLogger(UCorbaClientUMH.class);
    private static ULocator _locator = null;
    private static org.omg.CORBA.ORB _orb = null;
    private static org.omg.CosNaming.NamingContextExt _rootNameContextExt = null;
    private static itransport.oim.intf.umh.corba.ITPT_UMH _corbaClient = null;
    private static org.omg.CORBA.Object _ns_Obj = null;
    private static org.omg.CORBA.Object _obj = null;
    public static boolean started = false;

    private static final String _nameServiceName = "NameService";
    private static String _fullContextName = ""; // "ITRANSPORT/UMH/itpt_umh";
    private static String _strContextNameProject = "";
    private static String _strContextNameContext = "";
    private static String _strContextNameInterface = "";

    // [20050610] TMY: removed threaded implementation of UCorbaClientUMH
    // task codes for non-periodic tasks
//    private static final int TASKCODE_ALARMOPEN_GL = 1;  // to be handled by periodic UO_Request_Message_AlarmOpen
//    private static final int TASKCODE_ALARMCLOSE_GL = 2;  // to be handled by periodic UO_Request_Message_AlarmClosed
//    private static final int TASKCODE_ALARMOPEN_EM = 3;  // to be handled by periodic UO_Request_Message_AlarmOpen
    //private static final int TASKCODE_FTPDONE = 4;
//    private static final int TASKCODE_SMS = 5;  // to be handled by periodic SMSService check
//    private static final int TASKCODE_SHUTDOWN = 6;  // to be handled by caller thread
    //private static final int TASKCODE_EQPSTATUS = 7;
//    private static final int TASKCODE_LOGIN = 8;   // to be handled by caller thread
//    private static final int TASKCODE_PING = 9;    // to be handled by caller thread

    private static FTPDone[] _inFTPDoneArray = null;
    private static EqptStatus[] _inEqpStatusArray = null;

    public UCorbaClientUMH() {
    }

    public UCorbaClientUMH(ULocator locator) {
        //super();

        _strContextNameProject = UConfigs.getContextNameProject();
        _strContextNameContext = UConfigs.getContextNameContextUMH();
        _strContextNameInterface = UConfigs.getContextNameIntf_UMHIntf_UMH();
        _fullContextName = _strContextNameProject + "/" + _strContextNameContext + "/" + _strContextNameInterface;
        _locator = locator;
    }

/*
    void performTask() {
        for (int i = 0; i < super._taskQueue.size(); i++) {
            Task task = (Task) _taskQueue.get(i);
            if (!task.taskCompleted) {
                switch (task.taskCode) {
                    case TASKCODE_FTPDONE:
                        try {
                            task.taskResultBoolean = _corbaClient.ITPT_UMH_FTPDONE(_inFTPDoneArray);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultBoolean = false;
                            _taskQueue.setElementAt(task, i);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(e);

                            _locator.eventManager.handleUMHLinkFailure();
                        }
                        break;
                    case TASKCODE_EQPSTATUS:
                        try {
                            task.taskResultBoolean = _corbaClient.ITPT_UMH_EQPSTATUS(
                                _inEqpStatusArray);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultBoolean = false;
                            _taskQueue.setElementAt(task, i);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(e);

                            _locator.eventManager.handleUMHLinkFailure();
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }
*/

    // [20050511] TMY: added details of initialisation failure to log
    public boolean init() throws Exception {
        String errDesc = "";
        try {
            // 1. initialise the orb
            errDesc = "ORB initialisation failure";
            String[] args = new String[0];
            _orb = ORB.init(args, null);
            log("1. CorbaClientUMH - initialised the orb");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_INIT_INITORB);

            // 2. get reference to root naming context
            errDesc = "Get root naming context failure";
            _ns_Obj = _orb.resolve_initial_references(_nameServiceName);
            _rootNameContextExt = NamingContextExtHelper.narrow(_ns_Obj);
            log("2. CorbaClientUMH - got reference to root naming context");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_INIT_ROOTNAMECXT);

            // 3. resolve object corresponding to context name
            errDesc = "Resolve context name failure";
            _obj = _rootNameContextExt.resolve_str(_fullContextName);
            log("3. CorbaClientUMH - resolved object corresponding to context name " + _fullContextName);
            _log.debug( "", _fullContextName, UConsts.ERRCODE_CORBACLNTUMH_INIT_RESOLVENAME);

            // 4. get reference to client interface
            errDesc = "Get reference to CORBA client interface failure";
            _corbaClient = itransport.oim.intf.umh.corba.ITPT_UMHHelper.narrow(_obj);
            log("4. CorbaClientUMH - got reference to client interface");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_INIT_CLNTINTFREF);

            // 5. ready for CORBA method invocation
            log("5. CorbaClientUMH - ready for CORBA method invocation");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_INIT_DONE);
            return true;
        }
        catch (org.omg.CosNaming.NamingContextPackage.InvalidName ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMH_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMH_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (CannotProceed ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMH_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (NotFound ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMH_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
    }

    private static void log(String msg) {
        _log.info(msg);
    }

    public synchronized boolean startCorbaClient(boolean startSuspended) {
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_START_START);
        try {
            started = false;
            if (init()) {
                //super.startThread(startSuspended);
                started = true;
                _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_START_DONE);
            }
            else
                _log.error( "", "", UConsts.ERRCODE_CORBACLNTUMH_START_FAIL);
            return started;
        }
        catch (Exception ex) {
            started = false;
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBACLNTUMH_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            //super.stopThread();
            return false;
        }
    }

    public synchronized void stopCorbaClient() {
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_STOP_START);
        try {
            started = false;
            //super.stopThread();
            // [20050610] TMY: ensure ORB is shutdown if it exists
            if (_orb != null)
                _orb.shutdown(true);
            _orb = null;

            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMH_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBACLNTUMH_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
    }


    public boolean ITPT_UMH_EMALARMOPEN(String id, GenericAlarmOpen[] emAlarmOpenArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.emAlarmOpenArrayToText(emAlarmOpenArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_START);
        log("ITPT_UMH_EMALARMOPEN() start");
        boolean res = false;
        try {
            if (! _locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

            res = _corbaClient.ITPT_UMH_EMALARMOPEN(emAlarmOpenArray);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_EMALARMOPEN() end");
        return res;
    }

    public boolean ITPT_UMH_GLALARMOPEN(String id, GenericAlarmOpen[] glAlarmOpenArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.glAlarmOpenArrayToText(glAlarmOpenArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_START);
        log("ITPT_UMH_GLALARMOPEN() start");
        boolean res = false;
        try {
            if (! _locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

            res = _corbaClient.ITPT_UMH_GLALARMOPEN(glAlarmOpenArray);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_GLALARMOPEN() end");
        return res;
    }

    public boolean ITPT_UMH_GLALARMCLOSE(String id, GenericAlarmClose[] glAlarmCloseArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.glAlarmCloseArrayToText(glAlarmCloseArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_START);
        log("ITPT_UMH_GLALARMCLOSE() start");
        boolean res = false;
        try {
            if (! _locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

            res = _corbaClient.ITPT_UMH_GLALARMCLOSE(glAlarmCloseArray);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_GLALARMCLOSE() end");
        return res;
    }

    public synchronized boolean ITPT_UMH_FTPDONE(String id, FTPDone[] ftpDoneArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ftpDoneArrayToText(ftpDoneArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_START);
        log("ITPT_UMH_FTPDONE() start");
        boolean res = false;
        try {
            if (!_locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

            _inFTPDoneArray = new FTPDone[ftpDoneArray.length];
            for (int i = 0; i < ftpDoneArray.length; i++) {
                _inFTPDoneArray[i] = new FTPDone();
                _inFTPDoneArray[i].MsgSentDateTime = ftpDoneArray[i].MsgSentDateTime;
                _inFTPDoneArray[i].Filenames = new String[ftpDoneArray[i].Filenames.length];
                for (int j = 0; j < ftpDoneArray[i].Filenames.length; j++) {
                    _inFTPDoneArray[i].Filenames[j] = ftpDoneArray[i].Filenames[j];
                }
            }

            res = _corbaClient.ITPT_UMH_FTPDONE(_inFTPDoneArray);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }

//            int index = super.addNewTask(new Task(TASKCODE_FTPDONE), true);
//            Task task = super.startTask(index);
//            if (task.taskResultBoolean) {
//                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_DONE);
//                return true;
//            }
//            else {
//                if (task.taskException) {
//                    Exception ex = new Exception(task.taskExceptionDesc);
//                    _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
//                    throw ex;
//                }
//                else
//                    _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
//                return false;
//            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_FTPDONE() end");
        return res;
        // Run in caller thread version
//        return _corbaClient.ITPT_UMH_FTPDONE(ftpDoneArray);
    }

    public boolean ITPT_UMH_SMS(String id, SMSRecv[] smsRecvArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.smsRecvArrayToText(smsRecvArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_SMS_START);
        log("ITPT_UMH_SMS() start");
        boolean res = false;
        try {
            if (! _locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

            res = _corbaClient.ITPT_UMH_SMS(smsRecvArray);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_SMS_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SMS_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SMS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SMS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SMS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_SMS() end");
        return res;
    }

    public boolean ITPT_UMH_SHUTDOWN(String id, ShutdownSignal[] shutdownSignalArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.shutdownArrayToText(shutdownSignalArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_START);
        log("ITPT_UMH_SHUTDOWN() start");
        boolean res = false;
        try {
            if (! _locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

            res = _corbaClient.ITPT_UMH_SHUTDOWN(shutdownSignalArray);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_SHUTDOWN() end");
        return res;
    }

    public boolean ITPT_UMH_PING(String id) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.iuPingToText());
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_PING_START);
        log("ITPT_UMH_PING() start");
        boolean res = false;
        try {
            res  =_corbaClient.ITPT_UMH_PING();
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_PING_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_PING_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_PING_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_PING_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_PING() end");
        return res;
    }

    public synchronized boolean ITPT_UMH_EQPSTATUS(String id, EqptStatus[] eqptStatusArray) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.eqpStatusArrayToText(eqptStatusArray));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_START);
        log("ITPT_UMH_EQPSTATUS() start");
        boolean res = false;
        try {
            if (!_locator.eventManager.getUMHIntfLoggedIn()) {
                UMHNotConnectedException ex1 = new UMHNotConnectedException();
                throw ex1;
            }

//            _inEqpStatusArray = new EqptStatus[eqptStatusArray.length];
//            for (int i = 0; i < eqptStatusArray.length; i++) {
//                _inEqpStatusArray[i] = new EqptStatus();
//                _inEqpStatusArray[i].DetDateTime = eqptStatusArray[i].DetDateTime;
//                _inEqpStatusArray[i].EqptCode = eqptStatusArray[i].EqptCode;
//                _inEqpStatusArray[i].Status = eqptStatusArray[i].Status;
//            }

            _inEqpStatusArray = eqptStatusArray;

            res = _corbaClient.ITPT_UMH_EQPSTATUS(_inEqpStatusArray);

            // [20060127] TMY: keep track of the eqpt status that were sent to UMH
            HashMap map = new HashMap();
            for (int i=0; i<eqptStatusArray.length; i++) {
                map.put(eqptStatusArray[i].EqptCode, Boolean.valueOf(eqptStatusArray[i].Status));
            }
            UStatusManager.getInstance().setLastSentStatus(map);

            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
                _locator.eventManager.handleUMHRetFalse();
            }

//            int index = super.addNewTask(new Task(TASKCODE_EQPSTATUS), true);
//            Task task = super.startTask(index);
//            if (task.taskResultBoolean) {
//                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_DONE);
//                return true;
//            }
//            else {
//                if (task.taskException) {
//                    Exception ex = new Exception(task.taskExceptionDesc);
//                    _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
//                    throw ex;
//                }
//                else
//                    _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
//                return false;
//            }
        }
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
            _log.exception(ex);
            throw ex;
        }
        log("ITPT_UMH_EQPSTATUS() end");
        return res;
        // Run in caller thread version
//        return _corbaClient.ITPT_UMH_EQPSTATUS(eqptStatusArray);
    }

    public boolean ITPT_UMH_LOGIN(String id, java.lang.String userID, java.lang.String encPwd) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.iuLoginToText(userID, encPwd));
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_LOGIN_START);
        log("ITPT_UMH_LOGIN() start");
        boolean res = false;
        try {
            res = _corbaClient.ITPT_UMH_LOGIN(userID, encPwd);
            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_FAIL);
        }
        catch (SystemException ex) {
            // NOTE: do not throw this exception, calling method connectToUMH() need to extend window of persistence
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            _log.exception(ex);
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            _log.exception(ex);
        }
        log("ITPT_UMH_LOGIN() end");
        return res;
    }
}