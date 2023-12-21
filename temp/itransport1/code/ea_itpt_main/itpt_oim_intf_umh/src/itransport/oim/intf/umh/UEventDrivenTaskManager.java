package itransport.oim.intf.umh;

import java.util.HashMap;
import java.util.StringTokenizer;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UEventDrivenTaskManager</p>
 * <p>Description: Handle tasks that are not triggered periodically by UMH Interface</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050226  TMY     Set staging server status in EventManager to current status if it differs from current status
 * 1.1      20050226  TMY     Modified handleFTPDone() to invoke handleFTPDone() in FTPFileManager
 * 3.2      20050406  TMY     Include incident ID as an additional parameter for call to FTPFileManager.handleFTPDone() within handleFTPDone()
 * 3.3      20050411  TMY     Added handling of exception when parsing SMS receive timestamp
 * 5.2      20050422  TMY     Log exception stack trace to file
 * 5.2      20050426  TMY     Use dedicated waking method for staging server status within handleStgSvrStatus()
 * 5.5      20050511  TMY     Throw exception to caller when exception is encountered in startManager() & stopManager()
 * 5.5.1    20050610  TMY     Remove inheritance from UEventDrivenThread
 * 5.5.1    20050610  TMY     Use existing instance of member thread when attempting to stop the thread
 * 5.6.1    20050819  TMY     Handle Staging Server status update in a synchronized block to prevent race condition when accessing the eqpstatus send buffer
 * 6.1.1    20051202  TMY     Add record to buffer for storing SMS reply as a umhinterface.UMH.SMSRecv object
 * 6.1.1    20051202  TMY     Modify handleStgSvrStatus() to use new implementation of UDBBufferOutEqpStatus
 */

public class UEventDrivenTaskManager /*extends UEventDrivenThread*/ {
    private static ULogger _log = ULogger.getLogger(UEventDrivenTaskManager.class);

    private UEventThread_UIDupAlarmList _uiDupAlarmListThread = null;
    private UEventThread_UIFTPRetry _uiFTPRetryThread = null;
    private UEventThread_UISMS _uiSMSThread = null;
    private UEventThread_UIWO _uiWOThread = null;
    private ULocator _locator = null;

    public UEventThread_UIDupAlarmList uiDupAlarmListThread = getUIDupAlarmListThread();
    public UEventThread_UIFTPRetry uiFTPRetryThread = getUIFTPRetryThread();
    public UEventThread_UISMS uiSMSThread = getUISMSThread();
    public UEventThread_UIWO uiWOThread = getUIWOThread();

    public UEventDrivenTaskManager(ULocator locator) {
        // [20050610] TMY: remove inheritance from UEventDrivenThread
        //super();
        _locator = locator;
        uiDupAlarmListThread = new UEventThread_UIDupAlarmList(_locator);
        uiFTPRetryThread = new UEventThread_UIFTPRetry(_locator);
        uiSMSThread = new UEventThread_UISMS(_locator);
        uiWOThread = new UEventThread_UIWO(_locator);
    }


    // [20050511] TMY: throw exception to caller when exception is encountered
    public synchronized void startManager() throws Exception {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_START_START);
            // [20050610] TMY: remove threaded implementation of UEventDrivenTaskManager
            //super.startThread(true);
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_START_FAIL);

            // [20050422] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    // [20050511] TMY: throw exception to caller when exception is encountered
    public synchronized void stopManager() throws Exception {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_STOP_START);
            // stop all running threads
            stopUIDupAlarmList();
            stopUIFTPRetry();
            stopUISMS();
            stopUIWO();
            // [20050610] TMY: remove threaded implementation of UEventDrivenTaskManager
            //super.stopThread();
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    public synchronized boolean startUIDupAlarmList() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_START_START);

            if (! UCorbaClientOIE.started)
                _locator.corbaManager.startClientOIE(true);
            _uiDupAlarmListThread = null;
            getUIDupAlarmListThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_START_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_START_UI_DUPALARMLIST), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_START_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_START_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUIDupAlarmList() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_STOP_START);

            // [20050610] TMY: use existing instance of UIDupAlarmListThread when attempting to stop the thread
            //getUIDupAlarmListThread().stopThread();
            if (_uiDupAlarmListThread != null)
                _uiDupAlarmListThread.stopThread();
            _uiDupAlarmListThread = null;
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_STOP_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_STOP_UI_DUPALARMLIST), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_STOP_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_STOP_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_DUPALARM_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUIFTPRetry() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_START_START);

            _uiFTPRetryThread = null;
            getUIFTPRetryThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_START_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_START_UI_FTPRETRY), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_START_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_START_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUIFTPRetry() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_STOP_START);

            // [20050610] TMY: use existing instance of UIFTPRetryThread when attempting to stop thread
            //getUIFTPRetryThread().stopThread();
            if (_uiFTPRetryThread != null)
                _uiFTPRetryThread.stopThread();
            _uiFTPRetryThread = null;
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_STOP_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_STOP_UI_FTPRETRY), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_STOP_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_STOP_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_FTPRETRY_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUISMS() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_START_START);

            _uiSMSThread = null;
            getUISMSThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_START_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_START_UI_SMS), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_START_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_START_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_SMS_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUISMS() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_STOP_START);

            // [20050610] TMY: use existing instance of UISMSThread when attempting to stop thread
            //getUISMSThread().stopThread();
            if (_uiSMSThread != null)
                _uiSMSThread.stopThread();
            _uiSMSThread = null;
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_STOP_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_STOP_UI_SMS), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_STOP_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_SMS_STOP_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_SMS_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean startUIWO() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_START_START);

            if (! UCorbaClientOIE.started)
                _locator.corbaManager.startClientOIE(true);
            _uiWOThread = null;
            getUIWOThread().startThread(true);
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_START_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_START_UI_WO), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_START_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_START_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTTASKMGR_WO_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean stopUIWO() {
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_STOP_START);

            // [20050610] TMY: use existing instance of UIWOThread when attempting to stop thread
            //getUIWOThread().stopThread();
            if (_uiWOThread != null)
                _uiWOThread.stopThread();
            _uiWOThread = null;
            _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_STOP_DONE);
            return true;

//            int index = super.addNewTask(new Task(TASKCODE_STOP_UI_WO), true);
//            Task task = (Task)super.startTask(index);
//            if (task != null) {
//                _log.info( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_STOP_DONE);
//                return task.taskResultBoolean;
//            }
//            else {
//                _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_STOP_FAIL);
//                return false;
//            }
        }
        catch (Exception ex) {
            _log.error( "", "", UConsts.ERRCODE_EVENTTASKMGR_WO_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }


    public void handlePowerMode(String id, int powerMode) {
        long statusTime = System.currentTimeMillis();
        String msg = Long.toString(statusTime) + "," + Integer.toString(powerMode);
        _log.info( "", id + " " + msg, UConsts.ERRCODE_EVENTTASKMGR_PWRMODE_START);
        try {
            switch (powerMode) {
                case UConsts.POWERMODE_AC:
                case UConsts.POWERMODE_UPS:
                    // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
                    //_locator.corbaManager.uoPwrStatus(powerMode, true);
                    UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Power_Status(id, System.currentTimeMillis(), powerMode);
                    _log.info( "", id + " " + msg, UConsts.ERRCODE_EVENTTASKMGR_PWRMODE_DONE);
                    break;
                case UConsts.POWERMODE_SHUTDOWN:
                    final itransport.oim.intf.umh.corba.ShutdownSignal[] shutdownSignalArray = new itransport.oim.intf.umh.corba.ShutdownSignal[1];
                    shutdownSignalArray[0] = new itransport.oim.intf.umh.corba.ShutdownSignal();
                    shutdownSignalArray[0].ShutdownDateTime = statusTime;
                    shutdownSignalArray[0].Status = UConsts.POWERSIG_SHUTDOWN;

                    // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
                    //_locator.corbaManager.uoPwrStatus(powerMode, true);
                    UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Power_Status(id, System.currentTimeMillis(), powerMode);
                    _log.info( "", id + " " + msg, UConsts.ERRCODE_EVENTTASKMGR_PWRMODE_DONE);

                    final String eventID = id;
                    new Thread(new Runnable(){
                        @Override
						public void run() {
                            try {
                                UCorbaManager_New.getInstance().getCorbaClientUMH().
                                    ITPT_UMH_SHUTDOWN(eventID, shutdownSignalArray);
                            }
                            catch (Exception ex) {
                                _log.exception(ex);

                                if (ex instanceof SystemException) {
                                    new Thread(new Runnable() {
                                        @Override
										public void run() {
                                            ULinkManager.getInstance().handleExtLinkFailure();
                                        }
                                    }
                                    ).start();
                                    return;
                                }
                            }
                        }
                    }).start();
                    //_locator.corbaManager.corbaClientUMH.ITPT_UMH_SHUTDOWN(id, shutdownSignalArray);
                    break;
            }
        }
        /*
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_EVENTTASKMGR_PWRMODE_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_EVENTTASKMGR_PWRMODE_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_EVENTTASKMGR_PWRMODE_FAIL);
            _log.exception(ex);

            if (ex instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }
                ).start();
                return;
            }
        }
    }

    public void handleFTPDone(String id, String filenames) {
        _log.info( "", id + " " + filenames, UConsts.ERRCODE_EVENTTASKMGR_FTPDONE_START);
        StringTokenizer tokens = new StringTokenizer(filenames, USocketProtocol.MSGSUBSEG_DELIMITER);
        if (tokens.countTokens() > 0) {
            // tokenize filenames into individual filenames in FIFO sequence
            String[] filenameArray = new String[tokens.countTokens()];
            int i = 0;
            while (tokens.hasMoreTokens()) {
                filenameArray[i] = tokens.nextToken();
                i++;
            }

            // [20050406] TMY: include incident ID as an additional parameter for handleFTPDone()
            if (_locator.ftpFileManager.handleFTPDone(id, filenameArray))
                _log.info( "", id + " " + filenames, UConsts.ERRCODE_EVENTTASKMGR_FTPDONE_DONE);
            else
                _log.warn( "", id + " " + filenames, UConsts.ERRCODE_EVENTTASKMGR_FTPDONE_FAIL);
        }
        else {
            // incorrect token count
            _log.warn( "", id + " " + filenames, UConsts.ERRCODE_EVENTTASKMGR_FTPDONE_FAIL);
        }
    }

    // [20050422] TMY: log exception stack trace
    // [20051202] TMY: Modify method to use new implementation of UDBBufferOutEqpStatus
    public void handleStgSvrStatus(String id, boolean status) {
        String statusStr = (status ? USocketProtocol.STGSVR_STATUS_UP : USocketProtocol.STGSVR_STATUS_DOWN);
        _log.info( "", id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_START);

        HashMap map = new HashMap();
        map.put(UConfigs.getEqpStatusCodeStaging(), Boolean.valueOf(status));
        UStatusManager.getInstance().setEqptStatus(map);

        // notify OIE of Staging server status
        try {
            UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Stagging_Server_Status(id, status);
            _log.info( "", id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_DONE);
        }
        catch (Exception ex1) {
            _log.warn( ex1.toString(), id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_FAIL);
            _log.exception(ex1);
            if (ex1 instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }
                ).start();
                return;
            }
        }


        /*
        if (status != _locator.eventManager.getStgSvrStatus()) {
            try {
                // [20050819] TMY: Handle Staging Server status update in a synchronized block to prevent race condition when accessing the eqpstatus send buffer
                synchronized(_locator.bufferLockOutEqpStatus) {
                    // [20050226] TMY: Set staging server status in Event Manager
                    _locator.eventManager.setStgSvrStatus(status);

                    // send status to OIE
                    try {
                        _locator.corbaManager.corbaClientOIE.UO_Stagging_Server_Status(id, status);
                    }
                    catch (Exception ex1) {
                        throw ex1;
                    }

                    // status has changed, send new status to send buffer
                    umhinterface.UMH.EqptStatus eqpStatus = new umhinterface.UMH.EqptStatus();
                    eqpStatus.DetDateTime = System.currentTimeMillis();
                    eqpStatus.EqptCode = UConfigs.getEqpStatusCodeStaging();
                    eqpStatus.Status = status;

                    _locator.bufferManager.getDBBufferOutEqpStatus().conditionalPut(eqpStatus);
                    _log.info( "", id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_DONE);

                    // [20050426] TMY: use dedicated waking method for staging server status
                    // notify EventManager to stop waiting for the staging server status if it is currently waiting
                    //if (_locator.eventManager.isWaiting())
                    //    _locator.eventManager.stopWaiting();
                    if (_locator.eventManager.isStgSvrStatusWaiting())
                        _locator.eventManager.stopStgSvrStatusWaiting();
                }
            }
            catch (OIENotConnectedException ex) {
                _log.warn( ex.toString(), id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_FAIL);
                _log.exception(ex);

                if (!_locator.eventManager.handlingOIELinkFailure)
                    _locator.eventManager.handleOIELinkFailure();
            }
            catch (SystemException ex) {
                _log.warn( ex.toString(), id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_FAIL);
                _log.exception(ex);

                if (!_locator.eventManager.handlingOIELinkFailure)
                    _locator.eventManager.handleOIELinkFailure();
            }
            catch (SQLException ex) {
                _log.warn( ex.toString(), id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_FAIL);
                _log.exception(ex);
            }
            catch (Exception ex) {
                _log.warn( ex.toString(), id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_FAIL);
                _log.exception(ex);
            }
        }
        else {
            // status remains unchanged
            _log.info( "", id + " " + statusStr, UConsts.ERRCODE_EVENTTASKMGR_STGSVRSTATUS_DONE);
        }
        */
    }


    private UEventThread_UIDupAlarmList getUIDupAlarmListThread() {
        // [20050610] TMY: remove threaded implementation of UEventDrivenTaskManager
        //if (super._thread != null) {
            if (_uiDupAlarmListThread == null)
                _uiDupAlarmListThread = new UEventThread_UIDupAlarmList(_locator);
            return _uiDupAlarmListThread;
        //}
        //else {
        //    return null;
        //}
    }

    private UEventThread_UIFTPRetry getUIFTPRetryThread() {
        // [20050610] TMY: remove threaded implementation of UEventDrivenTaskManager
        //if (super._thread != null) {
            if (_uiFTPRetryThread == null)
                _uiFTPRetryThread = new UEventThread_UIFTPRetry(_locator);
            return _uiFTPRetryThread;
        //}
        //else {
        //    return null;
        //}
    }

    private UEventThread_UISMS getUISMSThread() {
        // [20050610] TMY: remove threaded implementation of UEventDrivenTaskManager
        //if (super._thread != null) {
            if (_uiSMSThread == null)
                _uiSMSThread = new UEventThread_UISMS(_locator);
            return _uiSMSThread;
        //}
        //else {
        //    return null;
        //}
    }

    private UEventThread_UIWO getUIWOThread() {
        // [20050610] TMY: remove threaded implementation of UEventDrivenTaskManager
        //if (super._thread != null) {
            if (_uiWOThread == null)
                _uiWOThread = new UEventThread_UIWO(_locator);
            return _uiWOThread;
        //}
        //else {
        //    return null;
        //}
    }
}