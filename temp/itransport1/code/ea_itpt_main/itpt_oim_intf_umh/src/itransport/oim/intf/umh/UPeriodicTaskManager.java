package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface - UPeriodicTaskManager</p>
 * <p>Description: Control starting/stopping of periodic tasks, including those for dispatching data in the send buffers to UMH, dispatching SMS to TelAlert, and checking the SMS service status</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.5        20050511  TMY       Throw exception to caller when exception is encountered in startManager() & stopManager()
 * 5.5.1      20050609  TMY       Ensure no new instance of a thread is created when attempting to shutdown a non-existent thread
 * 6.3.1      20060129  TMY       Do not start CorbaClientOIE/CorbaClientUMH from within this class. Starting/stopping should be controlled by ULinkManager/UCorbaManager
 */

public class UPeriodicTaskManager extends UEventDrivenThread {
    private ULocator _locator = null;
    private UPeriodicThread_IUEqpStatus _iuEqpStatusThread = null;
    private UPeriodicThread_IUFTPDone _iuFTPDoneThread = null;
    private UPeriodicThread_IUPing _iuPingThread = null;
    private UPeriodicThread_IUSMS _iuSMSThread = null;

    private UPeriodicThread_UOEMAlarmOpen _uoEMAlarmOpenThread = null;
    private UPeriodicThread_UOGLAlarmOpen _uoGLAlarmOpenThread = null;
    private UPeriodicThread_UOGLAlarmClose _uoGLAlarmCloseThread = null;
    private UPeriodicThread_UOPing _uoPingThread = null;

    private UPeriodicThread_SelfPing _selfPingThread = null;
    private UPeriodicThread_SMSService _smsServiceThread = null;
    private UPeriodicThread_SMSDispatcher _smsDispatcherThread = null;

    private UPeriodicThread_UOAlarmOpen _uoAlarmOpenThread = null;
    private UPeriodicThread_UOAlarmClose _uoAlarmCloseThread = null;

    public UPeriodicThread_IUEqpStatus iuEqpStatusThread = getIUEqpStatusThread();
    public UPeriodicThread_IUFTPDone iuFTPDoneThread = getIUFTPDoneThread();
    public UPeriodicThread_IUPing iuPingThread = getIUPingThread();
    public UPeriodicThread_IUSMS iuSMSThread = getIUSMSThread();

    public UPeriodicThread_UOEMAlarmOpen uoEMAlarmOpenThread = getUOEMAlarmOpenThread();
    public UPeriodicThread_UOGLAlarmOpen uoGLAlarmOpenThread = getUOGLAlarmOpenThread();
    public UPeriodicThread_UOGLAlarmClose uoGLAlarmCloseThread = getUOGLAlarmCloseThread();
    public UPeriodicThread_UOPing uoPingThread = getUOPingThread();

    public UPeriodicThread_SelfPing selfPingThread = getSelfPingThread();
    public UPeriodicThread_SMSService smsServiceThread = getSMSServiceThread();
    public UPeriodicThread_SMSDispatcher smsDispatcherThread = getSMSDispatcherThread();

    public UPeriodicThread_UOAlarmOpen uoAlarmOpenThread = getUOAlarmOpenThread();
    public UPeriodicThread_UOAlarmClose uoAlarmCloseThread = getUOAlarmCloseThread();

    private static final int TASKCODE_START_IU_EQPSTATUS = 1;
    private static final int TASKCODE_STOP_IU_EQPSTATUS = 2;
    private static final int TASKCODE_START_IU_FTPDONE = 3;
    private static final int TASKCODE_STOP_IU_FTPDONE = 4;
    private static final int TASKCODE_START_IU_PING = 5;
    private static final int TASKCODE_STOP_IU_PING = 6;
    private static final int TASKCODE_START_IU_SMS = 7;
    private static final int TASKCODE_STOP_IU_SMS = 8;
    private static final int TASKCODE_START_SELFPING = 9;
    private static final int TASKCODE_STOP_SELFPING = 10;
    private static final int TASKCODE_START_SMSSERVICE = 11;
    private static final int TASKCODE_STOP_SMSSERVICE = 12;
    private static final int TASKCODE_START_SMSDISPATCHER = 13;
    private static final int TASKCODE_STOP_SMSDISPATCHER = 14;
    private static final int TASKCODE_START_UO_EMALARMOPEN = 15;
    private static final int TASKCODE_STOP_UO_EMALARMOPEN = 16;
    private static final int TASKCODE_START_UO_GLALARMOPEN = 17;
    private static final int TASKCODE_STOP_UO_GLALARMOPEN = 18;
    private static final int TASKCODE_START_UO_GLALARMCLOSE = 19;
    private static final int TASKCODE_STOP_UO_GLALARMCLOSE = 20;
    private static final int TASKCODE_START_UO_PING = 21;
    private static final int TASKCODE_STOP_UO_PING = 22;

    public UPeriodicTaskManager(ULocator locator) {
        super();
        _locator = locator;
        _iuEqpStatusThread = new UPeriodicThread_IUEqpStatus(_locator);
        _iuFTPDoneThread = new UPeriodicThread_IUFTPDone(_locator);
        _iuPingThread = new UPeriodicThread_IUPing(_locator);
        _iuSMSThread = new UPeriodicThread_IUSMS(_locator);
        _selfPingThread = new UPeriodicThread_SelfPing(_locator);
        _smsServiceThread = new UPeriodicThread_SMSService(_locator);
        _smsDispatcherThread = new UPeriodicThread_SMSDispatcher(_locator);
        _uoEMAlarmOpenThread = new UPeriodicThread_UOEMAlarmOpen(_locator);
        _uoGLAlarmOpenThread = new UPeriodicThread_UOGLAlarmOpen(_locator);
        _uoGLAlarmCloseThread = new UPeriodicThread_UOGLAlarmClose(_locator);
        _uoPingThread = new UPeriodicThread_UOPing(_locator);
    }

    void performTask() {
        for (int i = 0; i < super._taskQueue.size(); i++) {
            Task task = (Task) _taskQueue.get(i);
            if (!task.taskCompleted) {
                switch (task.taskCode) {
                    case TASKCODE_START_IU_EQPSTATUS:
                        try {
                            if (!_locator.corbaManager.corbaClientUMH.started) {
                                _locator.corbaManager.startClientUMH(true);
                            }
                            _iuEqpStatusThread = null;
                            getIUEqpStatusThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_START_DONE);
                        }
                        catch (Exception ex) {
                            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex);
                        }
                        break;
                    case TASKCODE_STOP_IU_EQPSTATUS:
                        try {
                            getIUEqpStatusThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_STOP_DONE);
                        }
                        catch (Exception ex1) {
                            _log.error( ex1.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex1);
                        }
                        break;
                    case TASKCODE_START_IU_FTPDONE:
                        try {
                            if (!_locator.corbaManager.corbaClientUMH.started) {
                                _locator.corbaManager.startClientUMH(true);
                            }
                            _iuFTPDoneThread = null;
                            getIUFTPDoneThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_START_DONE);
                        }
                        catch (Exception ex2) {
                            _log.error( ex2.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex2);
                        }
                        break;
                    case TASKCODE_STOP_IU_FTPDONE:
                        try {
                            getIUFTPDoneThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_STOP_DONE);
                        }
                        catch (Exception ex3) {
                            _log.error( ex3.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex3);
                        }
                        break;
                    case TASKCODE_START_IU_PING:
                        try {
                            if (!_locator.corbaManager.corbaClientUMH.started) {
                                _locator.corbaManager.startClientUMH(true);
                            }
                            _iuPingThread = null;
                            getIUPingThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_START_DONE);
                        }
                        catch (Exception ex4) {
                            _log.error( ex4.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex4);
                        }
                        break;
                    case TASKCODE_STOP_IU_PING:
                        try {
                            getIUPingThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_STOP_DONE);
                        }
                        catch (Exception ex5) {
                            _log.error( ex5.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex5);
                        }
                        break;
                    case TASKCODE_START_IU_SMS:
                        try {
                            if (!_locator.corbaManager.corbaClientUMH.started) {
                                _locator.corbaManager.startClientUMH(true);
                            }
                            _iuSMSThread = null;
                            getIUSMSThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_START_DONE);
                        }
                        catch (Exception ex6) {
                            _log.error( ex6.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex6);
                        }
                        break;
                    case TASKCODE_STOP_IU_SMS:
                        try {
                            getIUSMSThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_STOP_DONE);
                        }
                        catch (Exception ex7) {
                            _log.error( ex7.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex7);
                        }
                        break;
                    case TASKCODE_START_SELFPING:
                        try {
                            //if (!_locator.corbaManager.corbaClientUMHIntf.started) {
                            //    _locator.corbaManager.startClientUMHIntf(true);
                            //}
                            _selfPingThread = null;
                            getSelfPingThread().startThread(false); // start self-ping immediately
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_START_DONE);
                        }
                        catch (Exception ex8) {
                            _log.error( ex8.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex8);
                        }
                        break;
                    case TASKCODE_STOP_SELFPING:
                        try {
                            getSelfPingThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_STOP_DONE);
                        }
                        catch (Exception ex9) {
                            _log.error( ex9.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex9);
                        }
                        break;
                    case TASKCODE_START_SMSSERVICE:
                        try {
                            _smsServiceThread = null;
                            getSMSServiceThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_START_DONE);
                        }
                        catch (Exception ex10) {
                            _log.error( ex10.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex10);
                        }
                        break;
                    case TASKCODE_STOP_SMSSERVICE:
                        try {
                            getSMSServiceThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_STOP_DONE);
                        }
                        catch (Exception ex11) {
                            _log.error( ex11.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex11);
                        }
                        break;
                    case TASKCODE_START_SMSDISPATCHER:
                        try {
                            getSMSDispatcherThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_START_DONE);
                        }
                        catch (Exception ex20) {
                            _log.error( ex20.toString(),  "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex20);
                        }
                        break;
                    case TASKCODE_STOP_SMSDISPATCHER:
                        try {
                            getSMSDispatcherThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_STOP_DONE);
                        }
                        catch (Exception ex21) {
                            _log.error( ex21.toString(),  "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex21);
                        }
                        break;
                    case TASKCODE_START_UO_EMALARMOPEN:
                        try {
                            if (!_locator.corbaManager.corbaClientOIE.started) {
                                _locator.corbaManager.startClientOIE(true);
                            }
                            _uoEMAlarmOpenThread = null;
                            getUOEMAlarmOpenThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_START_DONE);
                        }
                        catch (Exception ex12) {
                            _log.error( ex12.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex12);
                        }
                        break;
                    case TASKCODE_STOP_UO_EMALARMOPEN:
                        try {
                            getUOEMAlarmOpenThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_STOP_DONE);
                        }
                        catch (Exception ex13) {
                            _log.error( ex13.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex13);
                        }
                        break;
                    case TASKCODE_START_UO_GLALARMOPEN:
                        try {
                            if (!_locator.corbaManager.corbaClientOIE.started) {
                                _locator.corbaManager.startClientOIE(true);
                            }
                            _uoGLAlarmOpenThread = null;
                            getUOGLAlarmOpenThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_START_DONE);
                        }
                        catch (Exception ex14) {
                            _log.error( ex14.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex14);
                        }
                        break;
                    case TASKCODE_STOP_UO_GLALARMOPEN:
                        try {
                            getUOGLAlarmOpenThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_STOP_DONE);
                        }
                        catch (Exception ex15) {
                            _log.error( ex15.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex15);
                        }
                        break;
                    case TASKCODE_START_UO_GLALARMCLOSE:
                        try {
                            if (!_locator.corbaManager.corbaClientOIE.started) {
                                _locator.corbaManager.startClientOIE(true);
                            }
                            _uoGLAlarmCloseThread = null;
                            getUOGLAlarmCloseThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_START_DONE);
                        }
                        catch (Exception ex16) {
                            _log.error( ex16.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex16);
                        }
                        break;
                    case TASKCODE_STOP_UO_GLALARMCLOSE:
                        try {
                            getUOGLAlarmCloseThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_STOP_DONE);
                        }
                        catch (Exception ex17) {
                            _log.error( ex17.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex17);
                        }
                        break;
                    case TASKCODE_START_UO_PING:
                        try {
                            if (!_locator.corbaManager.corbaClientOIE.started) {
                                _locator.corbaManager.startClientOIE(true);
                            }
                            _uoPingThread = null;
                            getUOPingThread().startThread(true);
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_START_DONE);
                        }
                        catch (Exception ex18) {
                            _log.error( ex18.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_START_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex18);
                        }
                        break;
                    case TASKCODE_STOP_UO_PING:
                        try {
                            getUOPingThread().stopThread();
                            task.taskResultBoolean = true;
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_STOP_DONE);
                        }
                        catch (Exception ex19) {
                            _log.error( ex19.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_STOP_FAIL);

                            // [20050426] TMY: log exception stack trace
                            _log.exception(ex19);
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }


    // [20050511] TMY: throw exception to caller when exception is encountered
    public synchronized void startManager() throws Exception {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_START_START);
            super.startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_START_FAIL);

            // [20050426] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    public synchronized void stopManager() throws Exception {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_STOP_START);
            // stop all running threads
            _iuEqpStatusThread.stopThread();
            _iuFTPDoneThread.stopThread();
            _iuPingThread.stopThread();
            _iuSMSThread.stopThread();

            _selfPingThread.stopThread();
            _smsServiceThread.stopThread();

            _uoEMAlarmOpenThread.stopThread();
            _uoGLAlarmOpenThread.stopThread();
            _uoGLAlarmCloseThread.stopThread();
            _uoPingThread.stopThread();

            super.stopThread();
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    public synchronized boolean startIUEqpStatus() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_IU_EQPSTATUS), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null)
//                return task.taskResultBoolean;
//            else
//                return false;

            // [20060129] TMY: do not start CorbaClientUMH if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientUMH.started) {
                _locator.corbaManager.startClientUMH(true);
            }
            */
            getIUEqpStatusThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopIUEqpStatus() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_IU_EQPSTATUS), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null)
//                return task.taskResultBoolean;
//            else
//                return false;

            // [20050609] TMY: use instance of IUEqpStatusThread that has already been created
            //getIUEqpStatusThread().stopThread();
            if (_iuEqpStatusThread != null)
                _iuEqpStatusThread.stopThread();
            _iuEqpStatusThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUEQPSTATUS_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startIUFTPDone() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_IU_FTPDONE), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientUMH if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientUMH.started) {
                _locator.corbaManager.startClientUMH(true);
            }
            */
            getIUFTPDoneThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopIUFTPDone() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_IU_FTPDONE), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of IUFTPDoneThread that has already been created
            //getIUFTPDoneThread().stopThread();
            if (_iuFTPDoneThread != null)
                _iuFTPDoneThread.stopThread();
            _iuFTPDoneThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUFTPDONE_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startIUPing() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_IU_PING), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientUMH if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientUMH.started) {
                _locator.corbaManager.startClientUMH(true);
            }
            */
            _iuPingThread = null;
            getIUPingThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopIUPing() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_IU_PING), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of IUPingThread that has already been created
            //getIUPingThread().stopThread();
            if (_iuPingThread != null)
                _iuPingThread.stopThread();
            _iuPingThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUPING_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startIUSMS() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_IU_SMS), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientUMH if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientUMH.started) {
                _locator.corbaManager.startClientUMH(true);
            }
            */
            _iuSMSThread = null;
            getIUSMSThread().startThread(true);
//            task.taskResultBoolean = true;
//            task.taskCompleted = true;
//            _taskQueue.setElementAt(task, i);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopIUSMS() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_IU_SMS), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of IUSMSThread that has already been created
            //getIUSMSThread().stopThread();
            if (_iuSMSThread != null)
                _iuSMSThread.stopThread();
            _iuSMSThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_IUSMS_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized void resetSelfPingLastStatus() {
        getSelfPingThread().resetLastStatus();
    }

    public synchronized boolean startSelfPing() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_SELFPING), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
            //if (!_locator.corbaManager.corbaClientUMHIntf.started) {
            //    _locator.corbaManager.startClientUMHIntf(true);
            //}

            // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _selfPingThread = null;
            getSelfPingThread().startThread(false); // start self-ping immediately
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopSelfPing() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_SELFPING), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of SelfPingThread that has already been created
            //getSelfPingThread().stopThread();
            if (_selfPingThread != null) {
                _selfPingThread.stopThread();
            }

            _selfPingThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SELFPING_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startSMSService() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_SMSSERVICE), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _smsServiceThread = null;
            getSMSServiceThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopSMSService() {
        try {
//            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_SMSSERVICE), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of SMSServiceThread that has already been created
            //getSMSServiceThread().stopThread();
            if (_smsServiceThread != null)
                _smsServiceThread.stopThread();

            _smsServiceThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SMSSVC_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startSMSDispatcher() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_SMSDISPATCHER), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
            getSMSDispatcherThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopSMSDispatcher() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_SMSDISPATCHER), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of SMSDispatcherThread that has already been created
            //getSMSDispatcherThread().stopThread();
            if (_smsDispatcherThread != null)
                _smsDispatcherThread.stopThread();

            _smsDispatcherThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_SMSDISPATCHER_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUOAlarmOpen() {
        try {
            _log.info( "", "UO_AlarmOpen periodic thread startup process started", 0);
            // [20060129] TMY: do not start CorbaClientOIE if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientOIE.started) {
                _locator.corbaManager.startClientOIE(true);
            }
            */

           // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _uoAlarmOpenThread = null;
            getUOAlarmOpenThread().startThread(true);
            _log.info( "", "UO_AlarmOpen periodic thread startup process completed", 0);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "UO_AlarmOpen periodic thread startup process failed", 0);
            _log.exception(ex);
            return false;
        }
    }

    public synchronized boolean stopUOAlarmOpen() {
        try {
            _log.info( "", "Ensure UO_AlarmOpen periodic thread shutdown process started", 0);
            if (_uoAlarmOpenThread != null)
                _uoAlarmOpenThread.stopThread();
            _uoAlarmOpenThread = null;
            _log.info( "", "Ensure UO_AlarmOpen periodic thread shutdown process completed", 0);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "Ensure UO_AlarmOpen periodic thread shutdown process failed", 0);
            _log.exception(ex);
            return false;
        }
    }

    public synchronized boolean startUOAlarmClose() {
        try {
            _log.info( "", "UO_AlarmClose periodic thread startup process started", 0);
            // [20060129] TMY: do not start CorbaClientOIE if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientOIE.started) {
                _locator.corbaManager.startClientOIE(true);
            }
            */

           // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _uoAlarmCloseThread = null;
            getUOAlarmCloseThread().startThread(true);
            _log.info( "", "UO_AlarmClose periodic thread startup process completed", 0);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "UO_AlarmClose periodic thread startup process failed", 0);
            _log.exception(ex);
            return false;
        }
    }

    public synchronized boolean stopUOAlarmClose() {
        try {
            _log.info( "", "Ensure UO_AlarmClose periodic thread shutdown process started", 0);
            if (_uoAlarmCloseThread != null)
                _uoAlarmCloseThread.stopThread();
            _uoAlarmCloseThread = null;
            _log.info( "", "Ensure UO_AlarmClose periodic thread shutdown process completed", 0);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "Ensure UO_AlarmClose periodic thread shutdown process failed", 0);
            _log.exception(ex);
            return false;
        }
    }


    public synchronized boolean startUOEMAlarmOpen() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_UO_EMALARMOPEN), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientOIE if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientOIE.started) {
                _locator.corbaManager.startClientOIE(true);
            }
            */

           // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _uoEMAlarmOpenThread = null;
            getUOEMAlarmOpenThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUOEMAlarmOpen() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_UO_EMALARMOPEN), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
            //UPeriodicThread_UOEMAlarmOpen thd = getUOEMAlarmOpenThread();
            //thd.stopThread();
            //getUOEMAlarmOpenThread().stopThread();
            if (_uoEMAlarmOpenThread != null)
                _uoEMAlarmOpenThread.stopThread();
            //getUOEMAlarmOpenThread()._ready = false;
            //getUOEMAlarmOpenThread()._thread.interrupt();
            _uoEMAlarmOpenThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOEMALARMOPEN_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUOGLAlarmOpen() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_UO_GLALARMOPEN), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientOIE if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientOIE.started) {
                _locator.corbaManager.startClientOIE(true);
            }
            */

           // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _uoGLAlarmOpenThread = null;
            getUOGLAlarmOpenThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUOGLAlarmOpen() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_UO_GLALARMOPEN), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
            //getUOGLAlarmOpenThread().stopThread();

            //getUOGLAlarmOpenThread()._ready = false;
            //getUOGLAlarmOpenThread()._thread.interrupt();
            if (_uoGLAlarmOpenThread != null)
                _uoGLAlarmOpenThread.stopThread();
            _uoGLAlarmOpenThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMOPEN_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUOGLAlarmClose() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_UO_GLALARMCLOSE), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientOIE if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientOIE.started) {
                _locator.corbaManager.startClientOIE(true);
            }
            */

           // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _uoGLAlarmCloseThread = null;
            getUOGLAlarmCloseThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUOGLAlarmClose() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_UO_GLALARMCLOSE), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }
            //getUOGLAlarmCloseThread().stopThread();
            if (_uoGLAlarmCloseThread != null)
                _uoGLAlarmCloseThread.stopThread();
            //getUOGLAlarmCloseThread()._ready = false;
            //getUOGLAlarmCloseThread()._thread.interrupt();
            _uoGLAlarmCloseThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOGLALARMCLOSE_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUOPing() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_START_START);
//            int index = super.addNewTask(new Task(TASKCODE_START_UO_PING), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20060129] TMY: do not start CorbaClientOIE if it is not started yet
            /*
            if (!_locator.corbaManager.corbaClientOIE.started) {
                _locator.corbaManager.startClientOIE(true);
            }
            */

           // [20060220] TMY: do not set thread to null before starting, otherwise may create an orphan thread
//            _uoPingThread = null;
            getUOPingThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_START_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUOPing() {
        try {
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_STOP_START);
//            int index = super.addNewTask(new Task(TASKCODE_STOP_UO_PING), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                return task.taskResultBoolean;
//            }
//            else {
//                return false;
//            }

            // [20050609] TMY: use instance of UOPingThread that has already been created
            //getUOPingThread().stopThread();
            if (_uoPingThread != null)
                _uoPingThread.stopThread();
            _uoPingThread = null;
            _log.info( "", "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_STOP_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.info( ex.toString(), "", UConsts.ERRCODE_PERIODICTASKMGR_UOPING_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    private UPeriodicThread_IUEqpStatus getIUEqpStatusThread() {
//        if (super._thread != null) {
            if (_iuEqpStatusThread == null)
                _iuEqpStatusThread = new UPeriodicThread_IUEqpStatus(_locator);
            return _iuEqpStatusThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_IUFTPDone getIUFTPDoneThread() {
//        if (super._thread != null) {
            if (_iuFTPDoneThread == null)
                _iuFTPDoneThread = new UPeriodicThread_IUFTPDone(_locator);
            return _iuFTPDoneThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_IUPing getIUPingThread() {
//        if (super._thread != null) {
            if (_iuPingThread == null)
                _iuPingThread = new UPeriodicThread_IUPing(_locator);
            return _iuPingThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_IUSMS getIUSMSThread() {
//        if (super._thread != null) {
            if (_iuSMSThread == null)
                _iuSMSThread = new UPeriodicThread_IUSMS(_locator);
            return _iuSMSThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_SelfPing getSelfPingThread() {
//        if (super._thread != null) {
            if (_selfPingThread == null)
                _selfPingThread = new UPeriodicThread_SelfPing(_locator);
            return _selfPingThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_SMSService getSMSServiceThread() {
//        if (super._thread != null) {
            if (_smsServiceThread == null)
                _smsServiceThread = new UPeriodicThread_SMSService(_locator);
            return _smsServiceThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_SMSDispatcher getSMSDispatcherThread() {
        if (_smsDispatcherThread == null)
            _smsDispatcherThread = new UPeriodicThread_SMSDispatcher(_locator);
        return _smsDispatcherThread;
    }

    private UPeriodicThread_UOAlarmOpen getUOAlarmOpenThread() {
        if (_uoAlarmOpenThread == null) {
            _uoAlarmOpenThread = new UPeriodicThread_UOAlarmOpen();
        }
        return _uoAlarmOpenThread;
    }

    private UPeriodicThread_UOAlarmClose getUOAlarmCloseThread() {
        if (_uoAlarmCloseThread == null) {
            _uoAlarmCloseThread = new UPeriodicThread_UOAlarmClose();
        }
        return _uoAlarmCloseThread;
    }

    private UPeriodicThread_UOEMAlarmOpen getUOEMAlarmOpenThread() {
//        if (super._thread != null) {
            if (_uoEMAlarmOpenThread == null) {
                _uoEMAlarmOpenThread = new UPeriodicThread_UOEMAlarmOpen(_locator);
            }
            return _uoEMAlarmOpenThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_UOGLAlarmOpen getUOGLAlarmOpenThread() {
//        if (super._thread != null) {
            if (_uoGLAlarmOpenThread == null)
                _uoGLAlarmOpenThread = new UPeriodicThread_UOGLAlarmOpen(_locator);
            return _uoGLAlarmOpenThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_UOGLAlarmClose getUOGLAlarmCloseThread() {
//        if (super._thread != null) {
            if (_uoGLAlarmCloseThread == null)
                _uoGLAlarmCloseThread = new UPeriodicThread_UOGLAlarmClose(_locator);
            return _uoGLAlarmCloseThread;
//        }
//        else {
//            return null;
//        }
    }

    private UPeriodicThread_UOPing getUOPingThread() {
//        if (super._thread != null) {
            if (_uoPingThread == null)
                _uoPingThread = new UPeriodicThread_UOPing(_locator);
            return _uoPingThread;
//        }
//        else {
//            return null;
//        }
    }
}