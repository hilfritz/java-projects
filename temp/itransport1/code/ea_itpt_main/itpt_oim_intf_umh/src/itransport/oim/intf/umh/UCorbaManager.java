package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;

/**
 * <p>Title: UMH Interface - UCorbaManager</p>
 * <p>Description: Manager class for starting/stopping CORBA server and client objects</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050302  TMY       Modified startClientUMHIntf() to throw exception to calling method
 * 5.2        20050422  TMY       Set _locator to static
 * 5.2        20050422  TMY       Added reference to Ulocator in argument list for constructor of ORBThread (to provide access to logging function for exception stack trace))
 * 5.2        20050422  TMY       Log exception stack trace to file
 * 5.5        20050511  TMY       Throw exception to caller when exception is encountered in startManager() & stopManager()
 * 5.5        20050513  TMY       Suppress logging of InterruptedException when thread is notified
 * 5.5        20050516  TMY       Override _clName & _pkgName in UPersistentThread
 * 5.5        20050516  TMY       Log resolving/binding process within bindContext() to file
 * 5.5.1      20050609  TMY       Use public instead of private attributes for storing instances of CorbaClientOIE, CorbaClientUMH, CorbaClientUMHIntf, CorbaServerOIE & CorbaServerUMH
 * 5.5.1      20050609  TMY       Ensure the existing instance of CorbaClientOIE, CorbaClientUMH, CorbaClientUMHIntf, CorbaServerOIE & CorbaServerUMH are used during object startup & shutdown
 * 5.5.1      20050610  TMY       Remove inheritance from UEventDrivenThread and the corresponding inherited methods
 * 5.5.1      20050610  TMY       Ensure shutdown of ORB when exiting from ORBThread
 */

public class UCorbaManager /*extends UEventDrivenThread*/ {

    private static ULocator _locator = null;

    private static ULogger _log = ULogger.getLogger(UCorbaManager.class);

    public UCorbaServerOIE corbaServerOIE = null;
    public UCorbaServerUMH corbaServerUMH = null;
    public UCorbaClientOIE corbaClientOIE = null;
    public UCorbaClientUMH corbaClientUMH = null;
    public UCorbaClientUMHIntf corbaClientUMHIntf = null;

    // [20050610] TMY: remove support for threaded implementation of UCorbaManager
    // Task codes
    //private static final int TASKCODE_START_SERVER_OIE = 1;
    //private static final int TASKCODE_START_SERVER_UMH = 2;
    //private static final int TASKCODE_STOP_SERVER_OIE = 3;
    //private static final int TASKCODE_STOP_SERVER_UMH = 4;
    //private static final int TASKCODE_START_CLIENT_OIE = 5;
    //private static final int TASKCODE_START_CLIENT_UMH = 6;
    //private static final int TASKCODE_START_CLIENT_UMHINTF = 7;
    //private static final int TASKCODE_STOP_CLIENT_OIE = 8;
    //private static final int TASKCODE_STOP_CLIENT_UMH = 9;
    //private static final int TASKCODE_STOP_CLIENT_UMHINTF = 10;

    // methods within CorbaClientOIE that should not be called directly from the main thread (e.g. via eventManager)
    //private static final int TASKCODE_UO_UMH_LINK_STATUS = 11;
    //private static final int TASKCODE_UO_SMS_SVR_STATUS = 12;
    //private static final int TASKCODE_UO_STG_SVR_STATUS = 13;
    //private static final int TASKCODE_UO_PWR_STATUS = 14;

    // methods within CorbaClientUMH that should not be called directly from the main thread
    //private static final int TASKCODE_IU_FTPDONE = 15;
    //private static final int TASKCODE_IU_EQPSTATUS = 16;

    private boolean _umhLinkStatus = false;
    //private boolean _smsSvrStatus = false;
    //private boolean _stgSvrStatus = false;
    private int _pwrStatus = 0;
    private long _pwrStatusTime = 0;

    private itransport.oim.intf.umh.corba.FTPDone[] _ftpDoneArray = null;
    private itransport.oim.intf.umh.corba.EqptStatus[] _eqpStatusArray = null;

    private boolean _waiting = false;

    public UCorbaManager(ULocator locator) {
        // [20050610] TMY: remove inheritance from UEventDrivenThread
        //super();
        _locator = locator;
        corbaServerOIE = new UCorbaServerOIE(_locator);
        corbaServerUMH = new UCorbaServerUMH(_locator);
        corbaClientOIE = new UCorbaClientOIE(_locator);
        corbaClientUMH = new UCorbaClientUMH(_locator);
        corbaClientUMHIntf = new UCorbaClientUMHIntf(_locator);
    }

/*
    // [20050513] TMY: suppress logging of InterrutpedException when thread is notified
    public synchronized void startWaiting() {
        try {
            _waiting = true;
            while (_waiting) {
                wait();
            }
        }
        catch (InterruptedException ex) {
            // [20050422] TMY: log exception stack trace
            //_log.exception(ex);
        }
    }

    public synchronized void stopWaiting() {
        _waiting = false;
        notify();
    }
*/

    // [20050511] TMY: Throw exception to caller when exception is encountered in startManager()
    public synchronized void startManager(boolean startSuspended) throws Exception {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_START_START);
        try {
            // setITPTSysProperties();

            // [20050610] TMY: remove inheritance from UEventDrivenThread & corresponding inherited methods
            //super.startThread(startSuspended);
            _log.info( "", "", UConsts.ERRCODE_CORBAMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_START_FAIL);

            // [20050422] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    // [20050511] TMY: Throw exception to caller if exception is encountered in stopManager()
    public synchronized void stopManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_STOP_START);
        try {
            // [20050610] TMY: remove inheritance from UEventDrivenThread & corresponding inherited methods
            //super.stopThread();
            _log.info( "", "", UConsts.ERRCODE_CORBAMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    // [20050610] TMY: remove support for threade implementation of UCorbaManager
/*
// Customised handling of tasks
    void performTask() {
        for (int i = 0; i < super._taskQueue.size(); i++) {
            boolean resBool = false;
            int resInt = UConsts.RES_FAILURE;
            Task task = (Task) _taskQueue.get(i);
            if (!task.taskCompleted) {
                switch (task.taskCode) {
                    case TASKCODE_START_SERVER_OIE:
                        corbaServerOIE = null;
                        getCorbaServerOIE().startCorbaServer();
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_START_SERVER_UMH:
                        corbaServerUMH = null;
                        getCorbaServerUMH().startCorbaServer();
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_STOP_SERVER_OIE:
                        getCorbaServerOIE().stopCorbaServer();
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_STOP_SERVER_UMH:
                        getCorbaServerUMH().stopCorbaServer();
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_START_CLIENT_OIE:
                        getCorbaClientOIE().startCorbaClient(true);
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_START_CLIENT_UMH:
                        getCorbaClientUMH().startCorbaClient(true);
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_START_CLIENT_UMHINTF:
                        try {
                            getCorbaClientUMHIntf().startCorbaClient(true);
                            task.taskResultBoolean = true;
                        }
                        catch (Exception ex6) {
                            task.taskResultBoolean = false;
                        }
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_STOP_CLIENT_OIE:
                        getCorbaClientOIE().stopCorbaClient();
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_STOP_CLIENT_UMH:
                        getCorbaClientUMH().stopCorbaClient();
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_STOP_CLIENT_UMHINTF:
                        try {
                            getCorbaClientUMHIntf().stopCorbaClient();
                            task.taskResultBoolean = true;
                        }
                        catch (Exception ex7) {
                            task.taskResultBoolean = false;

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex7);
                        }
                        task.taskCompleted = true;
                        _taskQueue.setElementAt(task, i);
                        break;
                    case TASKCODE_UO_UMH_LINK_STATUS:
                        try {
                            resBool = getCorbaClientOIE().UO_UMH_Link_Status(_log.getFormattedIncidentID(),_umhLinkStatus);
                            if (resBool) {
                                resInt = UConsts.RES_SUCCESS;
                            }
                            else {
                                resInt = UConsts.RES_FAILURE;
                            }
                            task.taskResultBoolean = resBool;
                            task.taskResultInt = resInt;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception ex) {
                            String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_FALSE, ULogConverter.uoUMHLinkStatusToText(_umhLinkStatus));
                            _log.warn( ex.toString(), msg, UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_FAIL);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex);
                        }
                        break;
                    case TASKCODE_UO_SMS_SVR_STATUS:
                        try {
                            resBool = getCorbaClientOIE().UO_SMS_Server_Status(_log.getFormattedIncidentID(), _smsSvrStatus);
                            if (resBool) {
                                resInt = UConsts.RES_SUCCESS;
                            }
                            else {
                                resInt = UConsts.RES_FAILURE;
                            }
                            task.taskResultBoolean = resBool;
                            task.taskResultInt = resInt;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception ex1) {
                            String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_FALSE, ULogConverter.uoSMSServerStatusToText(_smsSvrStatus));
                            _log.warn( ex1.toString(), msg, UConsts.ERRCODE_CORBAMGR_UO_SMSSVRSTATUS_FAIL);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex1);
                        }
                        break;
                    case TASKCODE_UO_STG_SVR_STATUS:
                        try {
                            resBool = getCorbaClientOIE().UO_Stagging_Server_Status(_log.getFormattedIncidentID(), _stgSvrStatus);
                            if (resBool) {
                                resInt = UConsts.RES_SUCCESS;
                            }
                            else {
                                resInt = UConsts.RES_FAILURE;
                            }
                            task.taskResultBoolean = resBool;
                            task.taskResultInt = resInt;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception ex2) {
                            String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_FALSE, ULogConverter.uoStagingServerStatusToText(_stgSvrStatus));
                            _log.warn( ex2.toString(), msg, UConsts.ERRCODE_CORBAMGR_UO_STGSVRSTATUS_FAIL);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex2);
                        }
                        break;
                    case TASKCODE_UO_PWR_STATUS:
                        try {
                            resBool = getCorbaClientOIE().UO_Power_Status(_log.getFormattedIncidentID(), _pwrStatusTime, _pwrStatus);
                            if (resBool) {
                                resInt = UConsts.RES_SUCCESS;
                            }
                            else {
                                resInt = UConsts.RES_FAILURE;
                            }
                            task.taskResultBoolean = resBool;
                            task.taskResultInt = resInt;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception ex3) {
                            String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_FALSE, ULogConverter.uoPowerStatusToText(_pwrStatusTime, _pwrStatus));
                            _log.warn( ex3.toString(), msg, UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_FAIL);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex3);
                        }
                        break;
                    case TASKCODE_IU_FTPDONE:
                        try {
                            if (_ftpDoneArray == null) {
                                _ftpDoneArray = new umhinterface.UMH.FTPDone[0];
                            }
                            task.taskResultBoolean = getCorbaClientUMH().ITPT_UMH_FTPDONE(_log.getFormattedIncidentID(), _ftpDoneArray);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception ex4) {
                            String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_FALSE, ULogConverter.ftpDoneArrayToText(_ftpDoneArray));
                            _log.warn( ex4.toString(), msg, UConsts.ERRCODE_CORBAMGR_IU_FTPDONE_FAIL);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex4);
                        }
                        break;
                    case TASKCODE_IU_EQPSTATUS:
                        try {
                            if (_eqpStatusArray == null) {
                                _eqpStatusArray = new umhinterface.UMH.EqptStatus[0];
                            }
                            task.taskResultBoolean = getCorbaClientUMH().ITPT_UMH_EQPSTATUS(_log.getFormattedIncidentID(), _eqpStatusArray);
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception ex5) {
                            String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_FALSE, ULogConverter.eqpStatusArrayToText(_eqpStatusArray));
                            _log.warn( ex5.toString(), msg, UConsts.ERRCODE_CORBAMGR_IU_EQPSTATUS_FAIL);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex5);
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }
*/

// exposed manager methods for controlling sub-threads
    public synchronized boolean startServerOIE(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_START_START);
        try {
            //_locator.eventManager.startWaiting();
//            int index = super.addNewTask(new Task(TASKCODE_START_SERVER_OIE), callback);
//            Task task = super.startTask(index);

            setITPTSysProperties();
            //_corbaServerOIE = null;
            getCorbaServerOIE().startCorbaServer();

            // [20050609] TMY: use CorbaServerOIE instance that has already been created
            //boolean res = getCorbaServerOIE().started;
            boolean res = false;
            if (corbaServerOIE != null)
                res = corbaServerOIE.started;

            if (res)
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_START_DONE);
            else
                _log.error( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_START_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_SVROIE_START_FAIL);
//            _locator.eventManager.stopWaiting();

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startServerUMH(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_START_START);
        try {
//            int index = super.addNewTask(new Task(TASKCODE_START_SERVER_UMH), callback);
//            Task task = super.startTask(index);

            setUMHSysProperties();
            //_corbaServerUMH = null;
            getCorbaServerUMH().startCorbaServer();

            // [20050609] TMY: use CorbaServerUMH instance that has already been created
            //boolean res = getCorbaServerUMH().started;
            boolean res = false;
            if (corbaServerUMH != null)
                res = corbaServerUMH.started;

            if (res)
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_START_DONE);
            else
                _log.error( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_START_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_SVRUMH_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopServerOIE(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_STOP_START);
        try {
            // [20050609] TMY: use CorbaServerOIE instance that has already been created
            //getCorbaServerOIE().stopCorbaServer();
            //boolean res = !(getCorbaServerOIE().started);
            boolean res = false;
            if (corbaServerOIE != null) {
                corbaServerOIE.stopCorbaServer();
                res = !(corbaServerOIE.started);
            }
            else {
                // CorbaServerOIE instance has not been created yet, ensure CorbaServerOIE shutdown task succeeds
                res = true;
            }

            if (res) {
                //_corbaServerOIE = null;
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_STOP_DONE);
            }
            else
                _log.error( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_STOP_FAIL);
            return res;

//            int index = super.addNewTask(new Task(TASKCODE_STOP_SERVER_OIE), callback);
//            Task task = super.startTask(index);
//            _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVROIE_STOP_DONE);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_SVROIE_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopServerUMH(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_STOP_START);
        try {
            // [20050609] TMY: use CorbaServerUMH instance that has already been created
            //getCorbaServerUMH().stopCorbaServer();
            //boolean res = !(getCorbaServerUMH().started);
            boolean res = false;
            if (corbaServerUMH != null) {
                corbaServerUMH.stopCorbaServer();
                res = !(corbaServerUMH.started);
            }
            else {
                // CorbaServerUMH instance has not been created yet, ensure CorbaServerUMH shutdown task succeeds
                res = true;
            }

            if (res) {
                //_corbaServerUMH = null;
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_STOP_DONE);
            }
            else
                _log.error( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_STOP_FAIL);
            return res;

//            int index = super.addNewTask(new Task(TASKCODE_STOP_SERVER_UMH), callback);
//            Task task = super.startTask(index);
//            _log.info( "", "", UConsts.ERRCODE_CORBAMGR_SVRUMH_STOP_DONE);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_SVRUMH_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startClientOIE(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_START_START);
        try {
            //_locator.eventManager.startWaiting();
//            int index = super.addNewTask(new Task(TASKCODE_START_CLIENT_OIE), callback);
//            Task task = super.startTask(index);

            setITPTSysProperties();
            //_corbaClientOIE = null;
            getCorbaClientOIE().startCorbaClient(true);

            // [20050609] TMY: use CorbaClientOIE instance that has already been created
            //boolean res = getCorbaClientOIE().started;
            boolean res = false;
            if (corbaClientOIE != null)
                res = corbaClientOIE.started;

            if (res)
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_START_DONE);
            else
                _log.warn( "", "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_START_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_START_FAIL);
            //_locator.eventManager.stopWaiting();

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startClientUMH(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_START_START);
        try {
//            int index = super.addNewTask(new Task(TASKCODE_START_CLIENT_UMH), callback);
//            Task task = super.startTask(index);

            setUMHSysProperties();
            //_corbaClientUMH = null;
            getCorbaClientUMH().startCorbaClient(true);

            // [20050609] TMY: use CorbaClientUMH instance that has already been created
            //boolean res = getCorbaClientUMH().started;
            boolean res = false;
            if (corbaClientUMH != null)
                res = corbaClientUMH.started;

            if (res)
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_START_DONE);
            else
                _log.warn( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_START_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startClientUMHIntf(boolean callback) throws Exception {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_START_START);
        try {
//            int index = super.addNewTask(new Task(TASKCODE_START_CLIENT_UMHINTF), callback);
//            Task task = super.startTask(index);

            setUMHSysProperties();
            //_corbaClientUMHIntf = null;
            getCorbaClientUMHIntf().startCorbaClient(true);

            // [20050609] TMY: use CorbaClientUMHIntf instance that has already been created
            //boolean res = getCorbaClientUMHIntf().started;
            boolean res = false;
            if (corbaClientUMHIntf != null)
                res = corbaClientUMHIntf.started;

            if (res)
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_START_DONE);
            else
                _log.warn( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_START_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            throw ex;
        }
    }

    public synchronized boolean stopClientOIE(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_STOP_START);
        try {
//            int index = super.addNewTask(new Task(TASKCODE_STOP_CLIENT_OIE), callback);
//            Task task = super.startTask(index);

            // [20050609] TMY: use CorbaClientOIE instance that has already been created
            //getCorbaClientOIE().stopCorbaClient();
            //boolean res = !(getCorbaClientOIE().started);
            boolean res = false;
            if (corbaClientOIE != null) {
                corbaClientOIE.stopCorbaClient();
                res = !(corbaClientOIE.started);
            }
            else {
                // CorbaClientOIE instance has not been created yet, ensure CorbaClientOIE shutdown task succeeds
                res = true;
            }

            if (res) {
                //_corbaClientOIE = null;
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_STOP_DONE);
            }
            else
                _log.warn( "", "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_STOP_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_CLNTOIE_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopClientUMH(boolean callback) {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_STOP_START);
        try {
//            int index = super.addNewTask(new Task(TASKCODE_STOP_CLIENT_UMH), callback);
//            Task task = super.startTask(index);

            // [20050609] TMY: use CorbaClientUMH instance that has already been created
            //getCorbaClientUMH().stopCorbaClient();
            //boolean res = !(getCorbaClientUMH().started);
            boolean res = false;
            if (corbaClientUMH != null) {
                corbaClientUMH.stopCorbaClient();
                res = !(corbaClientUMH.started);
            }
            else {
                // CorbaClientUMH instance has not been created yet, ensure CorbaClientUMH shutdown task succeeds
                res = true;
            }

            if (res) {
                //_corbaClientUMH = null;
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_STOP_DONE);
            }
            else
                _log.warn( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_STOP_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_CLNTUMH_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopClientUMHIntf(boolean callback) throws Exception {
        _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_STOP_START);
        try {
//            int index = super.addNewTask(new Task(TASKCODE_STOP_CLIENT_UMHINTF), callback);
//            Task task = super.startTask(index);

            // [20050609] TMY: use CorbaClientUMHIntf instance that has already been created
            //getCorbaClientUMHIntf().stopCorbaClient();
            //boolean res = !(getCorbaClientUMHIntf().started);
            boolean res = false;
            if (corbaClientUMHIntf != null) {
                corbaClientUMHIntf.stopCorbaClient();
                res = !(corbaClientUMHIntf.started);
            }
            else {
                // CorbaClientUMHIntf instance has not been created yet, ensure CorbaClientUMHIntf shutdown task succeeds
                res = true;
            }

            if (res) {
                //_corbaClientUMHIntf = null;
                _log.info( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_STOP_DONE);
            }
            else
                _log.warn( "", "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_STOP_FAIL);
            return res;

//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_CORBAMGR_CLNTUMHINTF_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            throw ex;
        }
    }

    public synchronized boolean uoUMHLinkStatus(boolean status, boolean callback) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoUMHLinkStatusToText(status));
        String id = _log.getFormattedIncidentID();
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_START);
        try {
            _umhLinkStatus = status;

            boolean res = getCorbaClientOIE().UO_UMH_Link_Status(id, status);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg,false), UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_FAIL);
            return res;


        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_UMHLINKSTATUS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        return false;
    }

/*
    public synchronized boolean uoSMSSvrStatus(boolean status, boolean callback) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoSMSServerStatusToText(status));
        try {
            _log.info( "", msg, UConsts.ERRCODE_CORBAMGR_UO_SMSSVRSTATUS_START);
            _smsSvrStatus = status;
            int index = super.addNewTask(new Task(TASKCODE_UO_SMS_SVR_STATUS), callback);
            Task task = super.startTask(index);
            if (task != null) {
                _log.info( "", ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_UO_SMSSVRSTATUS_DONE);
                return task.taskResultBoolean;
            }
            else {
                _log.warn( "", ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_SMSSVRSTATUS_FAIL);
                return false;
            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_SMSSVRSTATUS_FAIL);
            return false;
        }
    }
*/
/*
    public synchronized boolean uoStgSvrStatus(boolean status, boolean callback) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoStagingServerStatusToText(status));
        try {
            _log.info( "", msg, UConsts.ERRCODE_CORBAMGR_UO_STGSVRSTATUS_START);
            _stgSvrStatus = status;
            int index = super.addNewTask(new Task(TASKCODE_UO_STG_SVR_STATUS), callback);
            Task task = super.startTask(index);
            if (task != null) {
                _log.info( "", ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_UO_STGSVRSTATUS_DONE);
                return task.taskResultBoolean;
            }
            else {
                _log.warn( "", ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_STGSVRSTATUS_FAIL);
                return false;
            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_STGSVRSTATUS_FAIL);
            return false;
        }
    }
*/
    public synchronized boolean uoPwrStatus(int status, boolean callback) {
        _pwrStatusTime = System.currentTimeMillis();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoPowerStatusToText(_pwrStatusTime, status));
        String id = _log.getFormattedIncidentID();
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_START);
        try {
            _pwrStatus = status;

            boolean res = getCorbaClientOIE().UO_Power_Status(id, _pwrStatusTime, status);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg,false), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_FAIL);
            return res;

//            int index = super.addNewTask(new Task(TASKCODE_UO_PWR_STATUS), callback);
//            Task task = super.startTask(index);
//            if (task != null) {
//                _log.info( "", ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.warn( "", ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_FAIL);
//                return false;
//            }
        }
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_UO_PWRSTATUS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        return false;
    }
/*
    public synchronized boolean iuFTPDone(umhinterface.UMH.FTPDone[] ftpDoneArray, boolean callback) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ftpDoneArrayToText(ftpDoneArray));
        try {
            _log.info( "", msg, UConsts.ERRCODE_CORBAMGR_IU_FTPDONE_START);
            if (ftpDoneArray != null) {
                _ftpDoneArray = new umhinterface.UMH.FTPDone[ftpDoneArray.length];
                _ftpDoneArray = ftpDoneArray;
            }
            else
                _ftpDoneArray = new umhinterface.UMH.FTPDone[0];
            int index = super.addNewTask(new Task(TASKCODE_IU_FTPDONE), callback);
            Task task = super.startTask(index);
            if (task != null) {
                _log.info( "", ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_IU_FTPDONE_DONE);
                return task.taskResultBoolean;
            }
            else {
                _log.warn( "", ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_IU_FTPDONE_FAIL);
                return false;
            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_IU_FTPDONE_FAIL);
            return false;
        }
    }
*/
/*
    public synchronized boolean iuEqpStatus(umhinterface.UMH.EqptStatus[] eqpStatusArray, boolean callback) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.eqpStatusArrayToText(eqpStatusArray));
        try {
            _log.info( "", msg, UConsts.ERRCODE_CORBAMGR_IU_EQPSTATUS_START);
            if (eqpStatusArray != null) {
                _eqpStatusArray = new umhinterface.UMH.EqptStatus[eqpStatusArray.length];
                _eqpStatusArray = eqpStatusArray;
            }
            else
                _eqpStatusArray = new umhinterface.UMH.EqptStatus[0];
            int index = super.addNewTask(new Task(TASKCODE_IU_EQPSTATUS), callback);
            Task task = super.startTask(index);
            if (task != null) {
                _log.info( "", ULogConverter.setMsgRetValue(msg,true), UConsts.ERRCODE_CORBAMGR_IU_EQPSTATUS_DONE);
                return task.taskResultBoolean;
            }
            else {
                _log.warn( "", ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_IU_EQPSTATUS_FAIL);
                return false;
            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBAMGR_IU_EQPSTATUS_FAIL);
            return false;
        }
    }
*/
////////////////////////////////////////////////////////////////////////////////
    private void setITPTSysProperties() {
        // Set system properties for ITPT nameserver to allow initialisation without using the vbj command
        java.util.Properties p = System.getProperties();
        p.put("ORBInitRef", UConfigs.getCORBA_ITPT_ORBInitRef());
        p.put("vbroker.se.iiop_tp.host", UConfigs.getCORBA_ITPT_IIOPTPHost());
        p.put("vbroker.agent.enableLocator", UConfigs.getCORBA_ITPT_AgentEnableLocator());
        p.put("borland.enterprise.licenseDir", UConfigs.getCORBA_ITPT_LicenseDir());
        p.put("vbroker.orb.enableBiDir", UConfigs.getCORBA_ITPT_EnableBiDir());
        System.setProperties(p);
    }

    private void setUMHSysProperties() {
        // Set system properties for UMH nameserver to allow initialisation without using the vbj command
        java.util.Properties p = System.getProperties();
        p.put("ORBInitRef", UConfigs.getCORBA_UMH_ORBInitRef());
        p.put("vbroker.se.iiop_tp.host", UConfigs.getCORBA_UMH_IIOPTPHost());
        p.put("vbroker.agent.enableLocator", UConfigs.getCORBA_UMH_AgentEnableLocator());
        p.put("borland.enterprise.licenseDir", UConfigs.getCORBA_UMH_LicenseDir());
        p.put("vbroker.orb.enableBiDir", UConfigs.getCORBA_UMH_EnableBiDir());
        System.setProperties(p);
    }

    private UCorbaServerOIE getCorbaServerOIE() {
/*
        if (_thread != null) {
            if (_corbaServerOIE == null)
                _corbaServerOIE = new UCorbaServerOIE(_locator);
            return _corbaServerOIE;
        }
        else {
            return null;
        }
*/

        // [20050610] TMY: remove threaded implementation of UCorbaManager
//        if (_thread != null) {
            if (corbaServerOIE == null)
                corbaServerOIE = new UCorbaServerOIE(_locator);
            return corbaServerOIE;
//        }
//        else {
//            return null;
//        }
    }

    private UCorbaServerUMH getCorbaServerUMH() {
/*
        if (_thread != null) {
            if (_corbaServerUMH == null)
                _corbaServerUMH = new UCorbaServerUMH(_locator);
            return _corbaServerUMH;
        }
        else {
            return null;
        }
*/

        // [20050610] TMY: remove threaded implementation of UCorbaManager
//        if (_thread != null) {
            if (corbaServerUMH == null)
                corbaServerUMH = new UCorbaServerUMH(_locator);
            return corbaServerUMH;
//        }
//        else {
//            return null;
//        }
    }

    private UCorbaClientOIE getCorbaClientOIE() {
/*
        if (_thread != null) {
            if (_corbaClientOIE == null)
                _corbaClientOIE = new UCorbaClientOIE(_locator);
            return _corbaClientOIE;
        }
        else {
            return null;
        }
*/

        // [20050610] TMY: remove threaded implementation of UCorbaManager
//        if (_thread != null) {
            if (corbaClientOIE == null)
                corbaClientOIE = new UCorbaClientOIE(_locator);
            return corbaClientOIE;
//        }
//        else {
//            return null;
//        }
    }

    private UCorbaClientUMH getCorbaClientUMH() {
/*
        if (_thread != null) {
            if (_corbaClientUMH == null)
                _corbaClientUMH = new UCorbaClientUMH(_locator);
            return _corbaClientUMH;
        }
        else {
            return null;
        }
*/

        // [20050610] TMY: remove threaded implementation of UCorbaManager
//        if (_thread != null) {
            if (corbaClientUMH == null)
                corbaClientUMH = new UCorbaClientUMH(_locator);
            return corbaClientUMH;
//        }
//        else {
//            return null;
//        }
    }

    private UCorbaClientUMHIntf getCorbaClientUMHIntf() {
/*
        if (_thread != null) {
            if (_corbaClientUMHIntf == null)
                _corbaClientUMHIntf = new UCorbaClientUMHIntf(_locator);
            return _corbaClientUMHIntf;
        }
        else {
            return null;
        }
*/

        // [20050610] TMY: remove threaded implementation of UCorbaManager
//        if (_thread != null) {
            if (corbaClientUMHIntf == null)
                corbaClientUMHIntf = new UCorbaClientUMHIntf(_locator);
            return corbaClientUMHIntf;
//        }
//        else {
//            return null;
//        }
    }

    public static void createContextPath(NamingContext nc, NameComponent[] name) throws
        org.omg.CORBA.UserException {
        NamingContext tmpCxt = nc;
        NameComponent[] tmpName = new NameComponent[1];
        for (int i = 0; i < name.length; i++) {
            try {
                tmpName[0] = name[i];
                tmpCxt = tmpCxt.bind_new_context(tmpName);
            }
            catch (NotFound ex) {
                // [20050422] TMY: log exception stack trace
                _log.exception(ex);

                continue;
            }
            catch (AlreadyBound ex) {
                // [20050422] TMY: log exception stack trace
                _log.exception(ex);

                tmpCxt = org.omg.CosNaming.NamingContextExtHelper.narrow(tmpCxt.resolve(
                    tmpName));
                continue;
            }
            catch (InvalidName e) {
                throw e;
            }
            catch (CannotProceed e) {
                throw e;
            }
        }
    }

    public static void bindObject(NamingContext nc, NameComponent[] name,
                                  org.omg.CORBA.Object obj) throws org.omg.CORBA.
        UserException {
        try {
            nc.rebind(name, obj);
        }
        catch (NotFound nf) {
            // [20050422] TMY: log exception stack trace
            _log.exception(nf);

            NameComponent[] tmpName = new NameComponent[name.length - 1];
            for (int i = 0; i < name.length - 1; i++) {
                tmpName[i] = name[i];
            }
            createContextPath(nc, tmpName);
            nc.rebind(name, obj);
        }
    }

//////////////////////Stacking-bind///////////////////////////////////
    // [20050516] TMY: modified bindContext() to accept additional parameter for the parent context name
    // [20050516] TMY: log resolving/binding process to file
    public static org.omg.CosNaming.NamingContext bindContext(
        org.omg.CosNaming.NamingContext parentContext,
        String parentContextName,
        String contextName) {

        String contextInfo = "ContextName=" + parentContextName + contextName;
        NameComponent[] ns_name = {new NameComponent(contextName, "")};
        int count = 3; //we will try 3 time to bind or resolve a context
        while (count-- > 0) {
            _log.debug( "", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_EXISTCONTXT_START);
            try {
                org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
                log("Context resolved:" + contextName);
                _log.debug( "", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_EXISTCONTXT_DONE);
                return org.omg.CosNaming.NamingContextHelper.narrow(obj);
            }
            catch (Exception e) { //don't care
                _log.warn( e.toString(), contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_EXISTCONTXT_FAIL);
                // [20050422] TMY: log exception stack trace
                _log.exception(e);
            }

            //the context not exists, so we need to bind a new one
            log("Context not found, to bind a new one:" + contextName);
            _log.debug( "", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_START);
            NamingContext newContext = null;
            try {
                newContext = parentContext.bind_new_context(ns_name);
                log("Context bound success:" + contextName);
                _log.debug( "", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_DONE);
                return newContext;
            }
            catch (Exception e) {
                if (count > 0) {
                    _log.warn( e.toString(), contextInfo + " Retrying...", UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_FAIL);
                    log("Bind context error, try again:" + e.getMessage());
                }
                else {
                    _log.warn( e.toString(), contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_FAIL);
                    log("Bind context error. " + e.getMessage());
                }
                // [20050422] TMY: log exception stack trace
                _log.exception(e);
           }
        } //while
        log("bindContext() failed, program exit. " + contextInfo);
        System.exit(0);
        return null;
    }

    private static void log(String msg) {
        _log.info(msg);
    }
////////////////////////////////////////////////////////////////////////////
}


///////////////////////////////////////////////////////////////
class ORBThread extends Thread {
    private org.omg.CORBA.ORB _orb = null;

    private ULogger _log = ULogger.getLogger(this.getClass());

    public ORBThread(ULocator locator, org.omg.CORBA.ORB orb) {
 
        _orb = orb;
    }

    public void run() {
        try {
            if (_orb != null) {
                _orb.run();
            }
        }
        catch (Exception ex) {
            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        finally {
            try {
                if (_orb != null)
                    _orb.shutdown(true);
            }
            catch (Exception ex1) {
                _log.exception(ex1);
            }
            _orb = null;
        }
    }
}